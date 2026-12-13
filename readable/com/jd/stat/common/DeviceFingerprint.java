package com.jd.stat.common;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.jd.stat.trsxfas.Zwz32te;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/**
 * JD Stat 设备指纹（ATF）生成器（原混淆类 {@code com.jd.stat.common.DeviceFingerprint}）。
 *
 * <p>两种生成路径：
 * <ol>
 *   <li><b>native ATF</b>（默认）：`com.jd.stat.security.JdStatConfigFacade.getInstance().d()` 为 true 时，
 *       调用 `Zwz32te.rsdyxjh90msjzkdy(context, ci, jk, ai, out)` 生成；</li>
 *   <li><b>legacy</b>：native 不可用时用 Java 实现（AES/DESede + CRC32 + sha256）。</li>
 * </ol>
 *
 * <p>native 入参：
 * <pre>
 * ci = encrypt()     校验位组（"07"–"12"，来自 com.jd.stat.security.JdStatConfigFacade.getInstance().B()，非法回退 "09"）
 * jk = b0.e(context)  设备键
 * ai = com.jd.stat.security.JdStatGlobalContext.c()  安全密钥
 * </pre>
 *
 * <p>legacy 指纹格式：`JD01 21` + sha256 取 4 位 + 随机串 + 时间戳 + 校验位 + base64(加密串) + CRC32(7 位 base36)。
 *
 * <p>可读化说明：原字段 field24392–field24394、方法 a~h 已语义化。
 */
public class DeviceFingerprint {

    /** 最近一次生成的指纹缓存（原 field24392）。 */
    private static String cachedFingerprint = "";

    /** 合法校验位组（原 field24393）。 */
    private static final String[] CHECKSUM_GROUPS = {"07", "08", "09", "10", "11", "12"};

    /** 错误码/状态（原 field24394）。 */
    private static String errorCode = "";

    /** 指纹生成异常（原内部类 DeviceFingerException）。 */
    public static class DeviceFingerException extends Exception {
        private final int code;

        public DeviceFingerException(int code) {
            this.code = code;
        }

        public int get() {
            return this.code;
        }
    }

    /** 随机选择一个校验位组（原方法 a）。 */
    private static String randomChecksumGroup() {
        return String.format("%02x", Integer.valueOf(new SecureRandom().nextInt(6) + 1));
    }

    /** 从安全配置读取校验位组（原方法 b）。 */
    private static String checksumGroupFromNative() {
        String group = com.jd.stat.security.JdStatConfigFacade.getInstance().B();
        return TextUtils.isEmpty(group) ? "09" : normalizeChecksumGroup(group);
    }

    /** 读取缓存的指纹（原方法 c）。 */
    public static String readPut() {
        if (TextUtils.isEmpty(cachedFingerprint) && com.jd.stat.security.JdStatGlobalContext.field24887 != null) {
            cachedFingerprint = com.jd.stat.common.utils.JdStatPrefs.a("jmafing", "");
        }
        return cachedFingerprint;
    }

    /** 最近一次错误码（原方法 d）。 */
    public static String getError() {
        return errorCode;
    }

    /** 提取字符串中的数字并转 long（原方法 e）。 */
    private static Long digitsToLong(String text) {
        StringBuilder sb = new StringBuilder();
        String digits = Pattern.compile("[^0-9]").matcher(text).replaceAll("");
        int i = 0;
        while (i < digits.length()) {
            sb.append(digits.substring(i, i + 1));
            i = i + 1;
        }
        if (sb.toString().equals("")) {
            sb.append("0");
        }
        return Long.valueOf(sb.toString());
    }

    /** 取偶数位数字（原方法 f）。 */
    private static List<Integer> evenDigits(String text) {
        ArrayList<Integer> list = new ArrayList<>();
        int length = text.length();
        for (int i = 0; i < length; i += 2) {
            list.add(Character.isDigit(text.charAt(i))
                    ? Integer.valueOf(text.substring(i, i + 1))
                    : Integer.valueOf(text.charAt(i) % '\n'));
        }
        return list;
    }

    /** sha256 hex（原方法 g）。 */
    private static String sha256Hex(String text) {
        if (TextUtils.isEmpty(text)) {
            return "";
        }
        try {
            StringBuilder sb = new StringBuilder();
            for (byte b : MessageDigest.getInstance("sha-256").digest(text.getBytes())) {
                String hex = Integer.toHexString(b & 255);
                if (hex.length() == 1) {
                    hex = "0" + hex;
                }
                sb.append(hex);
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.DeviceFingerprint", error.getMessage());
            return "";
        }
    }

    /** 规范化校验位组：截取前 2 位并校验在合法集合（原方法 h）。 */
    private static String normalizeChecksumGroup(String group) {
        if (TextUtils.isEmpty(group)) {
            return "09";
        }
        if (group.length() > 2) {
            group = group.substring(0, 2);
        }
        HashSet<String> valid = new HashSet<>(Arrays.asList(CHECKSUM_GROUPS));
        if (valid.contains(group)) {
            return group;
        }
        if (group.length() == 1) {
            group = "0" + group;
        }
        return valid.contains(group) ? group : "09";
    }

    /**
     * 获取设备指纹（原方法 get(Context)）：
     * native 可用 → legacy 路径；否则 native ATF（失败返回 "c"）。
     */
    public static String get(Context context) {
        if (useNative()) {
            return generateLegacyFingerprint(context);
        }
        try {
            EncryptUtil.tryLoadLibrary();
            if (!EncryptUtil.isAvaiable()) {
                throw new Exception();
            }
            String result = encrypt(context);
            errorCode = "0";
            return result;
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.DeviceFingerprint", error2);
            if (error2 instanceof DeviceFingerException) {
                int code = ((DeviceFingerException) error2).a();
                errorCode = String.valueOf(code);
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.DeviceFingerprint", "dn:" + code);
            } else {
                errorCode = "c";
            }
            return "c";
        }
    }

    /**
     * native ATF 生成（原方法 encrypt(Context)）：
     * 调用 {@code Zwz32te.rsdyxjh90msjzkdy}(context, ci, jk, ai, out)，结果缓存到 "jmafing"。
     */
    public static String encrypt(Context context) throws DeviceFingerException {
        long start = System.currentTimeMillis();
        StringBuilder out = new StringBuilder();
        long debugStart = com.jd.stat.common.utils.JdStatLogger.field24591 ? System.currentTimeMillis() : 0L;
        String ci = checksumGroupFromNative();
        String jk = b0.e(context);
        String ai = com.jd.stat.security.JdStatGlobalContext.c();
        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.DeviceFingerprint",
                "dfn call param: ci:", ci, " jk:", jk, "ai:", ai);
        int code = Zwz32te.rsdyxjh90msjzkdy(context, ci, jk, ai, out);
        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.DeviceFingerprint", "code:", Integer.valueOf(code));
        if (com.jd.stat.common.utils.JdStatLogger.field24591) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.DeviceFingerprint",
                    "cst " + (System.currentTimeMillis() - debugStart));
        }
        if (code != 0) {
            throw new DeviceFingerException(code);
        }
        String result = out.toString();
        cachedFingerprint = result;
        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.DeviceFingerprint", "result:", result);
        com.jd.stat.common.utils.JdStatPrefs.c("jmafing", result);
        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.DeviceFingerprint",
                "atf generate time:", Long.valueOf(System.currentTimeMillis() - start));
        return result;
    }

    /** legacy 指纹生成（原方法 readPut(Context)）。 */
    @NonNull
    private static String generateLegacyFingerprint(Context context) {
        try {
            long start = System.currentTimeMillis();
            String random = random10Chars();
            String timestamp = String.valueOf(System.currentTimeMillis());
            if (timestamp.length() < 13) {
                timestamp = "1000000000000";
            } else if (timestamp.length() > 13) {
                timestamp = "9000000000000";
            }
            String group = randomChecksumGroup();
            String raw = "" + random + timestamp + group;
            byte[] encrypted = encryptByProtocol(group, b0.e(context), mixDigits(random, timestamp, group));
            String base64 = encrypted != null ? Base64.encodeToString(encrypted, 11) : "";
            String sha = sha256Hex(d.h(context) + com.jd.stat.security.JdStatGlobalContext.a());
            int offset = sha.charAt(0) % '\n';
            String head = "JD" + HiAnalyticsConstant.KeyAndValue.NUMBER_01 + "21"
                    + sha.substring(offset, offset + 4) + raw + base64;
            String result = head + crc32Base36(head);
            cachedFingerprint = result;
            com.jd.stat.common.utils.JdStatPrefs.c("jmafing", result);
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.DeviceFingerprint",
                    "old cost:", Long.valueOf(System.currentTimeMillis() - start));
            return result;
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("atf", "getDeviceFinger error:" + error.getMessage());
            return "";
        }
    }

    /** 数字混合（原方法 getError(String, String)）。 */
    private static String mixDigits(String text2, String text22) {
        List<Integer> even = evenDigits(text2);
        List<Integer> odd = oddDigits(text22);
        if (even.size() != 5 || odd.size() != 6) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int index = 0;
        int value = odd.get(0).intValue();
        while (true) {
            sb.append(Math.abs(value));
            if (index >= even.size()) {
                return sb.toString();
            }
            int next = even.get(index).intValue();
            index++;
            value = next - odd.get(index).intValue();
        }
    }

    /** 随机 10 位字母数字（原方法 e）。 */
    private static String random10Chars() {
        SecureRandom random = new SecureRandom();
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < 10; i++) {
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ"
                    .charAt(random.nextInt(62)));
        }
        return String.valueOf(sb);
    }

    /** 是否走 legacy 路径（原方法 f）。 */
    private static boolean useNative() {
        return com.jd.stat.security.JdStatConfigFacade.getInstance().d();
    }

    /** CRC32 → base36，补齐 7 位（原方法 get(String)）。 */
    private static String crc32Base36(String text) {
        try {
            CRC32 crc32 = new CRC32();
            crc32.update(text.getBytes());
            String base36 = Long.toString(crc32.getValue(), 36);
            if (base36.length() > 7) {
                return base36.substring(base36.length() - 7);
            }
            if (base36.length() >= 7) {
                return base36;
            }
            StringBuilder padding = new StringBuilder();
            for (int i = 0; i < 7 - base36.length(); i++) {
                padding.append("0");
            }
            return padding + base36;
        } catch (Exception unused) {
            return "";
        }
    }

    /** 加密调度（原方法 encrypt(String, String, String)）：01/04→AES 变体，02/05→减法变体，03/06→减法变体。 */
    public static String encrypt(String text2, String text22, String text3) {
        text3.hashCode();
        switch (text3) {
            case "01":
            case "04":
                return subtractFullDigits(text2, text22);
            case "02":
            case "05":
                return mixDigits(text2, text22);
            case "03":
            case "06":
                return subtractDigits(text2, text22);
            default:
                return "";
        }
    }

    /** 全位数减法（原方法 readPut(String,String)）。 */
    private static String subtractFullDigits(String text2, String text22) {
        Long left = digitsToLong(text2);
        Long right = 0L;
        List<Integer> odd = oddDigits(text22);
        StringBuilder sb = new StringBuilder();
        Iterator<Integer> it = odd.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            right = Long.valueOf(sb.toString());
        }
        return String.valueOf(Math.abs(left.longValue() - right.longValue()));
    }

    /** 取末 5 位数字（原方法 getError(String)）。 */
    private static List<Integer> last5Digits(String text) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = text.length() - 5; i < text.length(); i++) {
            list.add(Character.isDigit(text.charAt(i))
                    ? Integer.valueOf(text.substring(i, i + 1))
                    : Integer.valueOf(text.charAt(i) % '\n'));
        }
        return list;
    }

    /** 逐位减法（原方法 e(String,String)）。 */
    private static String subtractDigits(String text2, String text22) {
        List<Integer> first = first5Digits(text2);
        List<Integer> last = last5Digits(text22);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < first.size(); i++) {
            sb.append(Math.abs(first.get(i).intValue() - last.get(i).intValue()));
        }
        return sb.toString();
    }

    /** AES/CBC/PKCS5 加密，零 IV（原方法 get(String,String)）。 */
    private static byte[] aesEncrypt(String data, String key) {
        byte[] keyBytes = key.getBytes();
        if (keyBytes.length % 16 != 0) {
            byte[] padded = new byte[((keyBytes.length / 16) + 1) * 16];
            Arrays.fill(padded, (byte) 0);
            System.arraycopy(keyBytes, 0, padded, 0, keyBytes.length);
            keyBytes = padded;
        }
        try {
            SecretKeySpec secretKey = new SecretKeySpec(keyBytes, "AES");
            IvParameterSpec iv = new IvParameterSpec("0000000000000000".getBytes());
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, secretKey, iv);
            return cipher.doFinal(data.getBytes("UTF-8"));
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.DeviceFingerprint", error.getMessage());
            return null;
        }
    }

    /** 取奇数位数字（原方法 encrypt(String)）。 */
    private static List<Integer> oddDigits(String text) {
        ArrayList<Integer> list = new ArrayList<>();
        int length = text.length();
        for (int i = 1; i < length; i += 2) {
            list.add(Character.isDigit(text.charAt(i))
                    ? Integer.valueOf(text.substring(i, i + 1))
                    : Integer.valueOf(text.charAt(i) % '\n'));
        }
        return list;
    }

    /** 取前 5 位数字（原方法 readPut(String)）。 */
    private static List<Integer> first5Digits(String text) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            list.add(Character.isDigit(text.charAt(i))
                    ? Integer.valueOf(text.substring(i, i + 1))
                    : Integer.valueOf(text.charAt(i) % '\n'));
        }
        return list;
    }

    /** 按协议选择 AES/DESede（原方法 get(String,String,String)）。 */
    private static byte[] encryptByProtocol(String group, String jk, String mix) {
        int index;
        switch (group) {
            case "01":
                index = 0;
                break;
            case "02":
                index = 1;
                break;
            case "03":
                index = 2;
                break;
            case "04":
                index = 3;
                break;
            case "05":
                index = 4;
                break;
            case "06":
                index = 5;
                break;
            default:
                index = -1;
                break;
        }
        return (index == 0 || index == 1 || index == 2) ? encrypt(jk, mix) : aesEncrypt(jk, mix);
    }

    /** DESede/CBC/PKCS5 加密，零 IV（原方法 encrypt(String,String)）。 */
    private static byte[] desedeEncrypt(String data, String key) {
        byte[] keyBytes = key.getBytes();
        if (keyBytes.length % 24 != 0) {
            byte[] padded = new byte[((keyBytes.length / 24) + 1) * 24];
            Arrays.fill(padded, (byte) 0);
            System.arraycopy(keyBytes, 0, padded, 0, keyBytes.length);
            keyBytes = padded;
        }
        try {
            SecretKeySpec secretKey = new SecretKeySpec(keyBytes, "DESede");
            IvParameterSpec iv = new IvParameterSpec("00000000".getBytes());
            Cipher cipher = Cipher.getInstance("DESede/CBC/PKCS5Padding");
            cipher.init(1, secretKey, iv);
            return cipher.doFinal(data.getBytes("UTF-8"));
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.DeviceFingerprint", error.getMessage());
            return null;
        }
    }
}
