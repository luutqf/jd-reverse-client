package com.jd.stat.common.utils;

import android.util.Base64;
import java.nio.charset.Charset;
import java.util.Arrays;
import org.apache.commons.codec.CharEncoding;

/**
 * JD Stat 自定义加解密工具（原混淆类 {@code com.jd.stat.common.utils.CryptoUtils}）。
 *
 * <p>{@link #AesCipher(String)} 解密算法（逆向还原）：
 * <ol>
 *   <li>Base64 解码（flag=11，URL_SAFE|NO_WRAP）；</li>
 *   <li>取头部 4 字节为 int（小端）：内含 key 长度、数据长度偏移等参数；</li>
 *   <li>由头部推导 key 数组（滚动 XOR + 循环移位），校验尾部校验值；</li>
 *   <li>用 key 字节流循环 XOR 两段数据（ASCII 段 + UTF-8 段）；</li>
 *   <li>拼接结果返回 UTF-8 字符串。</li>
 * </ol>
 *
 * <p>用于 JD Stat 加密配置/响应解密（如 CCF 配置、trackConfig）。
 */
public class CryptoUtils {

    /** 4 字节 → int（小端）（原方法 AesCipher(byte,byte,byte,byte)）。 */
    public static int AesCipher(byte b0, byte b1, byte b2, byte b3) {
        return (b0 & 255) | ((b1 & 255) << 8) | ((b2 & 255) << 16) | ((b3 & 255) << 24);
    }

    /** 解密字符串（原方法 AesCipher(String)）。 */
    public static String AesCipher(String text) throws Exception {
        if (text == null || text.length() < 4) {
            return "";
        }
        byte[] decode = Base64.decode(text, 11);
        int header = AesCipher(decode[0], decode[1], decode[2], decode[3]);
        int keyCount = ((byte) ((((byte) ((((-16777216) & header) >> 24) & 255)) % 11) + 6)) & 255;
        int keyEnd = keyCount + 1;
        int keyRegionEnd = keyEnd * 4;
        int dataEnd = ((((header & 255) % 17) + 16) & 255) + keyRegionEnd;
        if (decode.length <= dataEnd) {
            return "";
        }
        int[] keys = new int[keyEnd];
        for (int i = 0; i < keyEnd; i++) {
            int offset = i * 4;
            keys[i] = AesCipher(decode[offset], decode[offset + 1], decode[offset + 2], decode[offset + 3]);
        }
        int[] state = {header, 0, 0, 0};
        int rolling = header;
        for (int i = 1; i < keyCount; i++) {
            int key = keys[i];
            int mixed = rolling ^ key;
            int shift = i - 1;
            rolling = (mixed << shift) | (mixed >>> (32 - shift));
            if (i <= 2) {
                state[i] = key;
            } else {
                int idx = i % 3;
                state[idx] = state[idx] ^ key;
            }
        }
        if (keys[keyCount] != rolling) {
            return "";
        }
        state[3] = rolling;
        byte keyByte = (byte) ((16711680 & header) >>> 16);
        byte[] keyStream = AesCipher(state, 0, 4);
        byte[] asciiData = new String(Arrays.copyOfRange(decode, keyRegionEnd, dataEnd),
                Charset.forName(CharEncoding.US_ASCII)).getBytes(Charset.forName(CharEncoding.US_ASCII));
        for (int i = 0; i < asciiData.length; i++) {
            asciiData[i] = (byte) (keyStream[((keyByte & 255) + i) % keyStream.length] ^ asciiData[i]);
        }
        int streamOffset = ((byte) ((65280 & header) >> 8)) & 255;
        byte[] body = Arrays.copyOfRange(decode, dataEnd, decode.length);
        if (body.length <= 0) {
            return "";
        }
        for (int i = 0; i < body.length; i++) {
            body[i] = (byte) (asciiData[(i + streamOffset) % asciiData.length] ^ body[i]);
        }
        return new String(body, Charset.forName("UTF-8"));
    }

    /** int 数组 → 字节数组（小端）（原方法 AesCipher(int[],int,int)）。 */
    public static byte[] AesCipher(int[] values, int offset, int count) {
        byte[] out = new byte[count * 4];
        for (int i = offset; i < offset + count; i++) {
            int value = values[i];
            int pos = (i - offset) * 4;
            out[pos + 3] = (byte) (((-16777216) & value) >> 24);
            out[pos + 2] = (byte) ((16711680 & value) >> 16);
            out[pos + 1] = (byte) ((65280 & value) >> 8);
            out[pos] = (byte) (value & 255);
        }
        return out;
    }
}
