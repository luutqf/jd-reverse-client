package com.jingdong.common.utils.security;

import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/**
 * 逆向注释：`com/jingdong/common/utils/security/JDAesCrypto.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（8 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>appendHex</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>decrypt</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>encrypt</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getRawKey</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>toByte</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>toHex</code></td><td>1</td></tr>
 * <tr><td>7</td><td>private</td><td><code>decrypt</code></td><td>2</td></tr>
 * <tr><td>8</td><td>private</td><td><code>encrypt</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDAesCrypto {
    private static final String HEX = "0123456789ABCDEF";
    private static final int ITERATION_COUNT = 10;
    private static final int KEY_LENGTH = 128;
    private static byte[] rawKey;

    private static void appendHex(StringBuffer stringBuffer, byte b11) {
        stringBuffer.append(HEX.charAt((b11 >> 4) & 15));
        stringBuffer.append(HEX.charAt(b11 & 15));
    }

    public static String decrypt(String text, String text2) {
        try {
            return new String(decrypt(getRawKey(text), toByte(text2)));
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String encrypt(String text, String text2) {
        try {
            return toHex(encrypt(getRawKey(text), text2.getBytes()));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static byte[] getRawKey(String text) throws Exception {
        byte[] bytes = rawKey;
        if (bytes != null) {
            return bytes;
        }
        byte[] encoded = new SecretKeySpec(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(new PBEKeySpec(text.toCharArray(), SaltGenerator.newInstance().getSalt(), 10, 128)).getEncoded(), "AES").getEncoded();
        rawKey = encoded;
        return encoded;
    }

    public static byte[] toByte(String text) {
        int length = text.length() / 2;
        byte[] bytes = new byte[length];
        for (int index = 0; index < length; index++) {
            int index12 = index * 2;
            bytes[index] = Integer.valueOf(text.substring(index12, index12 + 2), 16).byteValue();
        }
        return bytes;
    }

    public static String toHex(byte[] bytes) {
        if (bytes == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(bytes.length * 2);
        for (byte b11 : bytes) {
            appendHex(stringBuffer, b11);
        }
        return stringBuffer.toString();
    }

    private static byte[] decrypt(byte[] bytes, byte[] bytes2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "AES");
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(2, secretKeySpec);
        return cipher.doFinal(bytes2);
    }

    private static byte[] encrypt(byte[] bytes, byte[] bytes2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "AES");
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(1, secretKeySpec);
        return cipher.doFinal(bytes2);
    }
}
