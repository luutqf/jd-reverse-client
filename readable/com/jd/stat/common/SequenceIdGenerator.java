package com.jd.stat.common;

import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.jingdong.jdsdk.constant.JshopConst;
import java.security.MessageDigest;
import java.util.Random;
import java.util.UUID;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/**
 * 逆向注释：`com/jd/stat/common/x.java`
 *
 * <ConnectivityUtils>模块：JD Stat 设备环境/工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>a</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>AndroidIdFallbackReader</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>CheatAppDetector</code></td><td>0</td></tr>
 * <tr><td>4</td><td>private</td><td><code>a</code></td><td>1</td></tr>
 * <tr><td>5</td><td>private</td><td><code>AndroidIdFallbackReader</code></td><td>1</td></tr>
 * </table>
 *
 * <ConnectivityUtils>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class SequenceIdGenerator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile String stringField8;

    private static String getAByString() {
        try {
            String text2 = AndroidIdFallbackReader(System.currentTimeMillis() + "" + Build.VERSION.SDK_INT + "" + Process.myPid() + "" + UUID.randomUUID()) + AndroidIdFallbackReader();
            String text22 = text2 + getAByString(text2);
            com.jd.stat.common.utils.JdStatPrefs.c("sequenceId", text22);
            return text22;
        } catch (Exception unused) {
            return "";
        }
    }

    private static String AndroidIdFallbackReader() {
        try {
            Random random = new Random();
            String text2 = "";
            for (int index = 0; index < 4; index++) {
                text2 = text2 + Integer.toHexString(random.nextInt(16)).toLowerCase();
            }
            return text2;
        } catch (Exception unused) {
            return "";
        }
    }

    public static String CheatAppDetector() {
        try {
            if (TextUtils.isEmpty(stringField8)) {
                stringField8 = com.jd.stat.common.utils.JdStatPrefs.a("sequenceId", "");
            }
            if (TextUtils.isEmpty(stringField8)) {
                stringField8 = getAByString();
            }
            return stringField8;
        } catch (Exception unused) {
            return "";
        }
    }

    private static String getAByString(String text2) {
        try {
            if (!TextUtils.isEmpty(text2) && text2.length() == 36) {
                char[] charArray = text2.toCharArray();
                int index = 0;
                int index12 = 0;
                for (int index13 = 0; index13 < charArray.length; index13++) {
                    if (index13 % 2 == 0) {
                        index += Integer.parseInt(String.valueOf(charArray[index13]), 16);
                    } else {
                        int index14 = Integer.parseInt(String.valueOf(charArray[index13]), 16) * 2;
                        index12 = index14 < 16 ? index12 + index14 : index12 + (index14 / 16) + (index14 % 16);
                    }
                }
                int index15 = (index + index12) % 16;
                return index15 == 0 ? "0" : Integer.toHexString(16 - index15);
            }
        } catch (Exception unused) {
        }
        return JshopConst.JSHOP_PROMOTIO_X;
    }

    private static String AndroidIdFallbackReader(String text2) {
        try {
            byte[] bytesDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5).digest(text2.getBytes());
            StringBuilder sb2 = new StringBuilder(bytesDigest.length * 2);
            for (byte b11 : bytesDigest) {
                sb2.append(String.format("%02X", new Integer(b11 & 255)));
            }
            return sb2.toString().toLowerCase();
        } catch (Exception unused) {
            return "";
        }
    }
}
