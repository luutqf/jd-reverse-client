package com.jd.stat.common.utils;

/**
 * Hex XOR 解密器（原混淆类 {@code com.jd.stat.common.utils.HexXorDecryptor}，27 行）。
 *
 * <p>{@link #AesCipher(String,String)}：hex 串按 key 循环 XOR：
 * <pre>
 * bytes[i] = hexDecode(str)[i] XOR key.getBytes()[i % keyLength]
 * → new String(bytes)
 * </pre>
 * 输入 null/奇数长度/异常 → ""。
 *
 * <p>用于 JD Stat 内置加密字符串（如 alter.d 的类名常量，key "315"）。
 * 与 {@link CryptoUtils}（utils.b，更复杂的滚动 XOR）并列。
 */
public class HexXorDecryptor {

    /** 解密（原方法 AesCipher）。 */
    public static String AesCipher(String hex, String key) {
        if (hex == null) {
            return "";
        }
        try {
            if (hex.length() % 2 != 0) {
                return "";
            }
            int length = hex.length();
            int count = length / 2;
            byte[] bytes = new byte[count];
            for (int i = 0; i < length; i += 2) {
                bytes[i / 2] = (byte) ((Character.digit(hex.charAt(i), 16) << 4)
                        + Character.digit(hex.charAt(i + 1), 16));
            }
            byte[] keyBytes = key.getBytes();
            byte[] plain = new byte[count];
            for (int i = 0; i < count; i++) {
                plain[i] = (byte) (bytes[i] ^ keyBytes[i % keyBytes.length]);
            }
            return new String(plain);
        } catch (Throwable unused) {
            return "";
        }
    }
}
