package com.jingdong.jdsdk.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/**
 * MD5 工具（原混淆类 {@code com.jingdong.jdsdk.utils.Md5Encrypt}，160 行）。
 *
 * <p>京东 SDK 的 MD5 实现：
 * <ul>
 *   <li>{@code encodeHex}：bytes → hex 小写；</li>
 *   <li>{@code getMd5UseFile}：文件 MD5（1KB 缓冲流式）；</li>
 *   <li>{@code md5(String)}：字符串 MD5（UTF-8）；</li>
 *   <li>{@code md5_2(byte[])}：bytes MD5。</li>
 * </ul>
 */
public class Md5Encrypt {
    private static final char[] DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /** bytes → hex 小写（原方法 encodeHex）。 */
    public static char[] encodeHex(byte[] bytes) {
        char[] cArr = new char[bytes.length << 1];
        int index = 0;
        for (byte b11 : bytes) {
            int index12 = index + 1;
            char[] cArr2 = DIGITS;
            cArr[index] = cArr2[(b11 & 240) >>> 4];
            index += 2;
            cArr[index12] = cArr2[b11 & 15];
        }
        return cArr;
    }

    /** 文件 MD5（原方法 getMd5UseFile）。 */
    public static String getMd5UseFile(File file) throws Throwable {
        System.nanoTime();
        if (file == null || !file.exists() || file.isDirectory()) {
            return "";
        }
        FileInputStream fileInputStream = null;
        try {
            try {
                try {
                    FileInputStream fileInputStream2 = new FileInputStream(file);
                    try {
                        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
                        byte[] bytes = new byte[8192];
                        while (true) {
                            int index = fileInputStream2.read(bytes);
                            if (index == -1) {
                                break;
                            }
                            messageDigest.update(bytes, 0, index);
                        }
                        StringBuilder sb2 = new StringBuilder(new BigInteger(1, messageDigest.digest()).toString(16));
                        while (sb2.length() < 32) {
                            sb2.insert(0, 0);
                        }
                        String string = sb2.toString();
                        try {
                            fileInputStream2.close();
                        } catch (IOException error11) {
                            error11.printStackTrace();
                        }
                        return string;
                    } catch (FileNotFoundException error12) {
                        LazyFeatureProvider = error12;
                        fileInputStream = fileInputStream2;
                        LazyFeatureProvider.printStackTrace();
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return "";
                    } catch (IOException error13) {
                        LazyFeatureProvider = error13;
                        fileInputStream = fileInputStream2;
                        LazyFeatureProvider.printStackTrace();
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return "";
                    } catch (NoSuchAlgorithmException error14) {
                        LazyFeatureProvider = error14;
                        fileInputStream = fileInputStream2;
                        LazyFeatureProvider.printStackTrace();
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return "";
                    } catch (Throwable error2) {
                        error = error2;
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException error15) {
                                error15.printStackTrace();
                            }
                        }
                        throw error;
                    }
                } catch (IOException error16) {
                    error16.printStackTrace();
                    return "";
                }
            } catch (FileNotFoundException error17) {
                LazyFeatureProvider = error17;
            } catch (IOException error18) {
                LazyFeatureProvider = error18;
            } catch (NoSuchAlgorithmException error19) {
                LazyFeatureProvider = error19;
            }
        } catch (Throwable error3) {
            error = error3;
        }
    }

    /** 字符串 MD5（原方法 md5）。 */
    public static String md5(String text) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            try {
                messageDigest.update(text.getBytes("utf-8"));
                return new String(encodeHex(messageDigest.digest()));
            } catch (UnsupportedEncodingException unused) {
                throw new IllegalStateException("System doesn't support your  EncodingException.");
            }
        } catch (NoSuchAlgorithmException unused2) {
            throw new IllegalStateException("System doesn't support MD5 algorithm.");
        }
    }

    /** bytes MD5（原方法 md5_2）。 */
    public static String md5_2(byte[] bytes) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            messageDigest.update(bytes);
            byte[] bytesDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder();
            for (byte b11 : bytesDigest) {
                String hexString = Integer.toHexString(b11 & 255);
                if (hexString.length() == 1) {
                    sb2.append('0');
                }
                sb2.append(hexString);
            }
            return sb2.toString();
        } catch (NoSuchAlgorithmException error11) {
            throw new RuntimeException(error11);
        }
    }
}
