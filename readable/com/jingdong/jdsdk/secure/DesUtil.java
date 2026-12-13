package com.jingdong.jdsdk.secure;

import com.jingdong.sdk.oklog.OKLog;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;

/**
 * 逆向注释：`com/jingdong/jdsdk/secure/DesUtil.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>bytesTo16HexString</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>decrypt</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>encrypt</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>main</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>decrypt</code></td><td>3</td></tr>
 * <tr><td>6</td><td>public</td><td><code>encrypt</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>decrypt</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DesUtil {
    private static final String DES = "DES";
    private static final String PADDING = "DES/ECB/PKCS5Padding";
    private static final String TAG = "DesUtil";

    public static String bytesTo16HexString(byte[] bytes) {
        StringBuilder sb2 = new StringBuilder("");
        if (bytes == null || bytes.length <= 0) {
            return "";
        }
        for (byte b11 : bytes) {
            String hexString = Integer.toHexString(b11 & 255);
            if (hexString.length() < 2) {
                sb2.append(0);
            }
            sb2.append(hexString);
        }
        return sb2.toString();
    }

    public static final String decrypt(String text, String text2) {
        try {
            return new String(decrypt(Base64.decode(text.getBytes()), text2.getBytes()));
        } catch (Exception error11) {
            OKLog.e("Exception -->DesUtil ", "Exception -->DesUtil");
            OKLog.e(TAG, error11);
            return null;
        }
    }

    public static final String encrypt(String text, String text2) {
        try {
            return Base64.encodeBytes(encrypt(text.getBytes("utf-8"), text2.getBytes()));
        } catch (Exception error11) {
            OKLog.e("Exception -->DesUtil ", "Exception -->DesUtil");
            OKLog.e(TAG, error11);
            return null;
        }
    }

    public static void main(String[] strArr) {
    }

    public static final String decrypt(String text, String text2, String text3) {
        try {
            return new String(decrypt(Base64.decode(text.getBytes()), text2.getBytes()), text3);
        } catch (Exception error11) {
            OKLog.e("Exception -->DesUtil ", "Exception -->DesUtil");
            OKLog.e(TAG, error11);
            return null;
        }
    }

    public static byte[] encrypt(byte[] bytes, byte[] bytes2) throws Exception {
        SecureRandom secureRandom = new SecureRandom();
        SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance(DES).generateSecret(new DESKeySpec(bytes2));
        Cipher cipher = Cipher.getInstance(PADDING);
        cipher.init(1, secretKeyGenerateSecret, secureRandom);
        return cipher.doFinal(bytes);
    }

    public static byte[] decrypt(byte[] bytes, byte[] bytes2) throws Exception {
        SecureRandom secureRandom = new SecureRandom();
        SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance(DES).generateSecret(new DESKeySpec(bytes2));
        Cipher cipher = Cipher.getInstance(PADDING);
        cipher.init(2, secretKeyGenerateSecret, secureRandom);
        return cipher.doFinal(bytes);
    }
}
