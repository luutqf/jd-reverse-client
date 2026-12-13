package com.jd.security.jdguard.log;

import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/**
 * JDG 编解码/哈希/IO 工具（原混淆类 {@code bt.a}）。
 *
 * <p>被 JDG 全链路高频使用：
 * <ul>
 *   <li>hex 编码：{@link #toHex(byte[])} / {@link #toHexLower(byte[])}；</li>
 *   <li>哈希：SHA-256（文件）、MD5（字符串/字节）；</li>
 *   <li>gzip 压缩/解压（b4 的 zlib 之外的另一套，用于上报体）；</li>
 *   <li>版本号比较、UUID/纯数字判断、文件读取、静默关闭。</li>
 * </ul>
 *
 * <p>可读化说明：原方法 a~n 已语义化。
 */
public class CodecUtils {

    /** hex 小写字符表（原字段 f1864a）。 */
    private static final char[] HEX_CHARS = {'0', '1', '2', '3', '4', '5', '6', '7',
            '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /** 字节数组 → 小写 hex（原方法 a）。 */
    public static String toHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder("");
        if (bytes == null || bytes.length <= 0) {
            return null;
        }
        for (byte b : bytes) {
            String hex = Integer.toHexString(b & 255);
            if (hex.length() < 2) {
                sb.append(0);
            }
            sb.append(hex);
        }
        return sb.toString();
    }

    /** 文件 SHA-256（原方法 b）。 */
    public static byte[] sha256File(String path) throws NoSuchAlgorithmException, IOException {
        MessageDigest digest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        FileInputStream in = new FileInputStream(path);
        try {
            FileChannel channel = in.getChannel();
            try {
                DigestInputStream digestIn = new DigestInputStream(in, digest);
                try {
                    ByteBuffer buffer = ByteBuffer.allocate(8192);
                    while (channel.read(buffer) != -1) {
                        buffer.flip();
                        digest.update(buffer);
                        buffer.clear();
                    }
                    return digest.digest();
                } finally {
                    digestIn.close();
                }
            } finally {
                channel.close();
            }
        } finally {
            in.close();
        }
    }

    /** 文件 SHA-256 的 hex（原方法 c）。 */
    public static String sha256FileHex(String path) {
        try {
            return toHex(sha256File(path));
        } catch (Throwable error2) {
            JdgLog.error(error2);
            return null;
        }
    }

    /** 静默关闭（原方法 d）。 */
    public static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /** 版本号比较（原方法 e）：1/ -1 / 0。 */
    public static int compareVersion(String v1, String v2) {
        String[] a = v1.split("\\.");
        String[] b = v2.split("\\.");
        int max = Math.max(a.length, b.length);
        for (int i = 0; i < max; i++) {
            int x = i < a.length ? Integer.parseInt(a[i]) : 0;
            int y = i < b.length ? Integer.parseInt(b[i]) : 0;
            if (x > y) {
                return 1;
            }
            if (x < y) {
                return -1;
            }
        }
        return 0;
    }

    /** gzip 压缩（原方法 f）。 */
    public static byte[] gzipCompress(byte[] data) throws IOException {
        GZIPOutputStream gzip = null;
        if (data == null || data.length == 0) {
            return null;
        }
        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            gzip = new GZIPOutputStream(out);
            gzip.write(data);
            gzip.finish();
            gzip.flush();
            closeQuietly(gzip);
            return out.toByteArray();
        } finally {
            closeQuietly(gzip);
        }
    }

    /** 字符串 MD5 hex（原方法 g）。 */
    public static String md5Hex(String text) {
        try {
            return md5Hex(text.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException error3) {
            JdgLog.error(error3);
            return null;
        }
    }

    /** 字符串 MD5 hex，空则返回默认值（原方法 h）。 */
    public static String md5HexOrDefault(String text, String defaultValue) {
        String md5 = !TextUtils.isEmpty(text) ? md5Hex(text) : defaultValue;
        return TextUtils.isEmpty(md5) ? defaultValue : md5;
    }

    /** 字节数组 MD5 hex（原方法 i）。 */
    public static String md5Hex(byte[] data) {
        try {
            MessageDigest digest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            digest.update(data);
            return toHexLower(digest.digest());
        } catch (NoSuchAlgorithmException error3) {
            JdgLog.error(error3);
            return null;
        }
    }

    /** gzip 解压（原方法 j）。 */
    public static byte[] gzipDecompress(byte[] data) throws IOException {
        if (data != null && data.length != 0) {
            byte[] buffer = new byte[1024];
            try {
                GZIPInputStream gzip = new GZIPInputStream(new ByteArrayInputStream(data));
                try {
                    ByteArrayOutputStream out = new ByteArrayOutputStream();
                    while (true) {
                        int n = gzip.read(buffer);
                        if (n <= 0) {
                            return out.toByteArray();
                        }
                        out.write(buffer, 0, n);
                    }
                } finally {
                    gzip.close();
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /** 字节数组 → 小写 hex（查表，原方法 k）。 */
    public static String toHexLower(byte[] bytes) {
        StringBuilder sb = new StringBuilder(bytes.length * 2);
        for (int i = 0; i < bytes.length; i++) {
            sb.append(HEX_CHARS[(bytes[i] & 240) >>> 4]);
            sb.append(HEX_CHARS[bytes[i] & 15]);
        }
        return sb.toString();
    }

    /** 是否纯数字字符串（原方法 l）。 */
    public static boolean isDigits(String text) {
        if (text == null || TextUtils.isEmpty(text)) {
            return false;
        }
        int i = text.length();
        do {
            i--;
            if (i < 0) {
                return true;
            }
        } while (Character.isDigit(text.charAt(i)));
        return false;
    }

    /** 是否合法 UUID（原方法 m）。 */
    public static boolean isUuid(String text) {
        try {
            UUID.fromString(text);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    /** 读取文件全部字节（原方法 n）。 */
    public static byte[] readFileBytes(File file) {
        if (file == null) {
            return null;
        }
        byte[] buffer = new byte[1024];
        try {
            FileInputStream in = new FileInputStream(file);
            try {
                ByteArrayOutputStream out = new ByteArrayOutputStream();
                while (true) {
                    int n = in.read(buffer);
                    if (n <= 0) {
                        return out.toByteArray();
                    }
                    out.write(buffer, 0, n);
                }
            } finally {
                in.close();
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    // ==================== 原方法名兼容层（第 3 期补全：bt.a 的 a–n） ====================

    /** 原方法 a：bytes → hex（大写）。 */
    public static String getBYTESHEX(byte[] bytes) {
        return toHex(bytes);
    }

    /** 原方法 b：文件 SHA-256（字节）。 */
    public static byte[] getFileSHA256(String path) throws java.security.NoSuchAlgorithmException, java.io.IOException {
        return sha256File(path);
    }

    /** 原方法 c：文件 SHA-256（hex）。 */
    public static String getFileSHA2562(String path) {
        return sha256FileHex(path);
    }

    /** 原方法 d：静默关闭。 */
    public static void close(java.io.Closeable closeable) {
        closeQuietly(closeable);
    }

    /** 原方法 e：版本比较。 */
    public static int getVersion(String v1, String v2) {
        return compareVersion(v1, v2);
    }

    /** 原方法 f：gzip 压缩。 */
    public static byte[] getGZIP(byte[] data) throws java.io.IOException {
        return gzipCompress(data);
    }

    /** 原方法 g：字符串 MD5（hex）。 */
    public static String getMD5(String text) {
        return md5Hex(text);
    }

    /** 原方法 h：字符串 MD5（空则默认值）。 */
    public static String getMD52(String text, String defaultValue) {
        return md5HexOrDefault(text, defaultValue);
    }

    /** 原方法 i：bytes MD5（hex）。 */
    public static String getBYTESMD5(byte[] data) {
        return md5Hex(data);
    }

    /** 原方法 j：gzip 解压。 */
    public static byte[] getGZIP2(byte[] data) throws java.io.IOException {
        return gzipDecompress(data);
    }

    /** 原方法 k：bytes → hex（小写）。 */
    public static String getBYTESHEX2(byte[] bytes) {
        return toHexLower(bytes);
    }

    /** 原方法 l：纯数字判断。 */
    public static boolean is(String text) {
        return isDigits(text);
    }

    /** 原方法 m：UUID 格式判断。 */
    public static boolean getUUIDIs(String text) {
        return isUuid(text);
    }

    /** 原方法 n：读文件字节。 */
    public static byte[] readFile(java.io.File file) {
        return readFileBytes(file);
    }
}
