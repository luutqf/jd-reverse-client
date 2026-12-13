package com.jingdong.common.utils;

import org.apache.commons.codec.CharEncoding;

/**
 * 逆向注释：`com/jingdong/common/utils/HexUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（11 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>bytes2HexString</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>hexGBK2String</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>hexString2Bytes</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>hexString2String</code></td><td>3</td></tr>
 * <tr><td>5</td><td>public</td><td><code>hexUTF82String</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>hexUnicode2String</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>string2HexGBK</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>string2HexString</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>string2HexUTF16LE</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>string2HexUTF8</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>string2HexUnicode</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class HexUtils {
    public static String bytes2HexString(byte[] bytes) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b11 : bytes) {
            stringBuffer.append(String.format("%02X", Byte.valueOf(b11)));
        }
        return stringBuffer.toString();
    }

    public static String hexGBK2String(String text) {
        return hexString2String(text, "GBK", "UTF-8");
    }

    public static byte[] hexString2Bytes(String text) {
        int length = text.length() / 2;
        byte[] bytes = new byte[length];
        for (int index = 0; index < length; index++) {
            int index12 = index * 2;
            bytes[index] = Integer.valueOf(text.substring(index12, index12 + 2), 16).byteValue();
        }
        return bytes;
    }

    public static String hexString2String(String text, String text2, String text3) {
        byte[] bytesHexString2Bytes = hexString2Bytes(text);
        try {
            return text2.equals(text3) ? new String(bytesHexString2Bytes, text2) : new String(new String(bytesHexString2Bytes, text2).getBytes(), text3);
        } catch (Exception unused) {
            return "";
        }
    }

    public static String hexUTF82String(String text) {
        return hexString2String(text, "UTF-8", "UTF-8");
    }

    public static String hexUnicode2String(String text) {
        return hexString2String(text, "Unicode", "UTF-8");
    }

    public static String string2HexGBK(String text) {
        return string2HexString(text, "GBK");
    }

    public static String string2HexString(String text, String text2) {
        try {
            return bytes2HexString(text.getBytes(text2));
        } catch (Exception unused) {
            return "";
        }
    }

    public static String string2HexUTF16LE(String text) {
        return string2HexString(text, CharEncoding.UTF_16LE);
    }

    public static String string2HexUTF8(String text) {
        return string2HexString(text, "UTF-8");
    }

    public static String string2HexUnicode(String text) {
        return string2HexString(text, "Unicode");
    }
}
