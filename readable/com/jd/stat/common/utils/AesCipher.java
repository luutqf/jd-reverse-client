package com.jd.stat.common.utils;

import android.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/**
 * AES 加解密工具（原混淆类 {@code com.jd.stat.common.utils.AesCipher}，35 行）。
 *
 * <p>固定密钥 **"qy7YhmyCNcOAC3El9d3qGA=="**（16 字节 base64）：
 * <ul>
 *   <li>{@link #CryptoUtils(String)}：AES/CBC/PKCS5Padding 加密 → Base64(NO_WRAP)；</li>
 *   <li>{@link #decrypt(String)}：Base64 解码 → AES 解密 → UTF-8 字符串；</li>
 *   <li>IV = 16 字节全 0。</li>
 * </ul>
 *
 * <p>异常统一返回空串。用于本地敏感数据（如上报缓存）加解密。
 */
public class AesCipher {

    /** 固定 AES 密钥（原私有方法 a）。 */
    private static String key() {
        return "qy7YhmyCNcOAC3El9d3qGA==";
    }

    /** 加密（原方法 CryptoUtils）。 */
    public static String CryptoUtils(String plain) {
        try {
            SecretKeySpec keySpec = new SecretKeySpec(key().getBytes(), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(Cipher.ENCRYPT_MODE, keySpec, new IvParameterSpec(new byte[16]));
            return Base64.encodeToString(cipher.doFinal(plain.getBytes("UTF-8")), 11);
        } catch (Exception unused) {
            return "";
        }
    }

    /** 解密（原方法 a）。 */
    public static String decrypt(String encrypted) {
        try {
            SecretKeySpec keySpec = new SecretKeySpec(key().getBytes(), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(Cipher.DECRYPT_MODE, keySpec, new IvParameterSpec(new byte[16]));
            return new String(cipher.doFinal(Base64.decode(encrypted, 11)), "UTF-8");
        } catch (Exception unused) {
            return "";
        }
    }
}
