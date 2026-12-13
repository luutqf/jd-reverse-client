package com.jd.security.ccc;

import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.SecureRandom;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/**
 * 逆向注释：`com/jd/security/ccc/f0.java`
 *
 * <LifecycleDispatcher>模块：逆向语义化模块。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <LifecycleDispatcher>公开字段（前 12）：`stringField`。
 *
 * <h3>成员方法（8 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>CcErrorCallback</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>b</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>c</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>d</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>e</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>f</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>g</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>h</code></td><td>1</td></tr>
 * </table>
 *
 * <LifecycleDispatcher>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class Sha1PrngGenerator {

    /* JADX INFO: renamed from: CcErrorCallback, reason: collision with root package name */
    private static final char[] charField = "0123456789ABCDEF".toCharArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String stringField = "success";

    public static int CcErrorCallback(boolean flag) {
        return flag ? 1 : 0;
    }

    public static String getValueByByte(byte[] bytes) {
        if (bytes == null || bytes.length == 0) {
            return "";
        }
        char[] cArr = new char[bytes.length * 2];
        for (int index = 0; index < bytes.length; index++) {
            byte b11 = bytes[index];
            int index12 = index * 2;
            char[] cArr2 = charField;
            cArr[index12] = cArr2[(b11 & 255) >>> 4];
            cArr[index12 + 1] = cArr2[b11 & 15];
        }
        return new String(cArr);
    }

    public static String getValueByFile(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_1);
                byte[] bytes = new byte[1024];
                while (true) {
                    int index = fileInputStream.read(bytes);
                    if (index == -1) {
                        break;
                    }
                    messageDigest.update(bytes, 0, index);
                    return error.getMessage();
                }
                byte[] bytesDigest = messageDigest.digest();
                StringBuilder sb2 = new StringBuilder();
                for (byte b11 : bytesDigest) {
                    sb2.append(String.format("%02x", Byte.valueOf(b11)));
                }
                String string = sb2.toString();
                fileInputStream.close();
                return string;
            } catch (Throwable error2) {
                try {
                    fileInputStream.close();
                } catch (Throwable error3) {
                    error2.addSuppressed(error3);
                }
                throw error2;
            }
        } catch (Exception error11) {
            return error11.getMessage();
        }
    }

    public static byte[] getByteByByte(byte[][] bytes) {
        if (bytes == null) {
            return new byte[0];
        }
        int length = 0;
        for (byte[] bytes2 : bytes) {
            if (bytes2 != null) {
                length += bytes2.length;
            }
        }
        byte[] bytes3 = new byte[length];
        int index = 0;
        for (byte[] bytes4 : bytes) {
            if (bytes4 != null) {
                int length2 = bytes4.length;
                int index12 = 0;
                while (index12 < length2) {
                    bytes3[index] = bytes4[index12];
                    index12++;
                    index++;
                }
            }
        }
        return bytes3;
    }

    public static String getValueByString(String text) {
        try {
            String path = new URL(text).getPath();
            return path.substring(path.lastIndexOf(47) + 1);
        } catch (MalformedURLException unused) {
            return getValueByInt(10);
        }
    }

    public static String getValueByInt(int index) {
        byte[] bytes = new byte[index];
        try {
            (Build.VERSION.SDK_INT >= 26 ? SecureRandom.getInstanceStrong() : SecureRandom.getInstance("SHA1PRNG")).nextBytes(bytes);
        } catch (Exception unused) {
        }
        return getValueByByte(bytes);
    }

    public static String getValueByString2(String text, File file) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(text).openConnection();
            try {
                InputStream inputStream = httpURLConnection.getInputStream();
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                byte[] bytes = new byte[4096];
                while (true) {
                    int index = inputStream.read(bytes);
                    if (index == -1) {
                        fileOutputStream.flush();
                        return stringField;
                    }
                    fileOutputStream.write(bytes, 0, index);
                }
            } catch (Exception error11) {
                return "failed to get: " + error11.getMessage();
            } finally {
                httpURLConnection.disconnect();
            }
        } catch (IOException error12) {
            return "failed to open connection: " + error12.getMessage();
        }
    }

    public static String getValueByInt2(int index) {
        return "0x" + Integer.toHexString(index);
    }
}
