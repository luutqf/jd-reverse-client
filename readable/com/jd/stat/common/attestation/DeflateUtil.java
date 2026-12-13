package com.jd.stat.common.attestation;

import java.util.zip.Deflater;

/**
 * Deflate 压缩工具（原混淆类 {@code com.jd.stat.common.attestation.d}，21 行）。
 *
 * <p>{@link #get(byte[])}：用 Deflater 默认级别压缩输入（缓冲区 1024 字节），
 * 返回压缩后字节；未完成压缩 / 异常 → 原缓冲区。
 *
 * <p>用于认证数据压缩后上报（减小 payload）。
 */
public class DeflateUtil {

    /** 压缩（原方法 a）。 */
    public static byte[] get(byte[] data) {
        Deflater deflater = new Deflater();
        deflater.setInput(data);
        deflater.finish();
        byte[] buffer = new byte[1024];
        return deflater.finished() ? get(buffer, 0, deflater.deflate(buffer)) : buffer;
    }

    /** 截取有效部分（原私有方法 get(byte[],int,int)）。 */
    private static byte[] get(byte[] buffer, int start, int end) {
        int length = end - start;
        byte[] result = new byte[length];
        System.arraycopy(buffer, start, result, 0, length);
        return result;
    }
}
