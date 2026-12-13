package com.jingdong.jdsdk.auth;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.nio.ByteBuffer;

/**
 * 逆向注释：`com/jingdong/jdsdk/auth/a.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（19 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>getBytes</code></td><td>1</td></tr>
 * <tr><td>2</td><td>protected</td><td><code>bytesPerAtom</code></td><td>0</td></tr>
 * <tr><td>3</td><td>protected</td><td><code>bytesPerLine</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>encode</code></td><td>1</td></tr>
 * <tr><td>5</td><td>protected</td><td><code>encodeAtom</code></td><td>4</td></tr>
 * <tr><td>6</td><td>public</td><td><code>encodeBuffer</code></td><td>1</td></tr>
 * <tr><td>7</td><td>protected</td><td><code>encodeBufferPrefix</code></td><td>1</td></tr>
 * <tr><td>8</td><td>protected</td><td><code>encodeBufferSuffix</code></td><td>1</td></tr>
 * <tr><td>9</td><td>protected</td><td><code>encodeLinePrefix</code></td><td>2</td></tr>
 * <tr><td>10</td><td>protected</td><td><code>encodeLineSuffix</code></td><td>1</td></tr>
 * <tr><td>11</td><td>protected</td><td><code>readFully</code></td><td>2</td></tr>
 * <tr><td>12</td><td>public</td><td><code>encode</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>encodeBuffer</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>encode</code></td><td>2</td></tr>
 * <tr><td>15</td><td>public</td><td><code>encodeBuffer</code></td><td>2</td></tr>
 * <tr><td>16</td><td>public</td><td><code>encode</code></td><td>2</td></tr>
 * <tr><td>17</td><td>public</td><td><code>encodeBuffer</code></td><td>2</td></tr>
 * <tr><td>18</td><td>public</td><td><code>encode</code></td><td>2</td></tr>
 * <tr><td>19</td><td>public</td><td><code>encodeBuffer</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public abstract class CharacterEncoder {
    protected PrintStream pStream;

    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    private byte[] getBytes(ByteBuffer byteBuffer) {
        byte[] bytesArray;
        if (byteBuffer.hasArray()) {
            bytesArray = byteBuffer.array();
            if (bytesArray.length == byteBuffer.capacity() && bytesArray.length == byteBuffer.remaining()) {
                byteBuffer.position(byteBuffer.limit());
            } else {
                bytesArray = null;
            }
        } else {
            bytesArray = null;
        }
        if (bytesArray != null) {
            return bytesArray;
        }
        byte[] bytes = new byte[byteBuffer.remaining()];
        byteBuffer.get(bytes);
        return bytes;
    }

    protected abstract int bytesPerAtom();

    protected abstract int bytesPerLine();

    public String encode(ByteBuffer byteBuffer) {
        return encode(getBytes(byteBuffer));
    }

    protected abstract void encodeAtom(OutputStream outputStream, byte[] bytes, int index, int index12) throws IOException;

    public String encodeBuffer(ByteBuffer byteBuffer) {
        return encodeBuffer(getBytes(byteBuffer));
    }

    protected void encodeBufferPrefix(OutputStream outputStream) throws IOException {
        this.pStream = new PrintStream(outputStream);
    }

    protected void encodeBufferSuffix(OutputStream outputStream) throws IOException {
    }

    protected void encodeLinePrefix(OutputStream outputStream, int index) throws IOException {
    }

    protected void encodeLineSuffix(OutputStream outputStream) throws IOException {
        this.pStream.println();
    }

    protected int readFully(InputStream inputStream, byte[] bytes) throws IOException {
        for (int index = 0; index < bytes.length; index++) {
            int index12 = inputStream.read();
            if (index12 == -1) {
                return index;
            }
            bytes[index] = (byte) index12;
        }
        return bytes.length;
    }

    public String encode(byte[] bytes) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            encode(new ByteArrayInputStream(bytes), byteArrayOutputStream);
            return byteArrayOutputStream.toString("8859_1");
        } catch (Exception unused) {
            throw new Error("CharacterEncoder.encode internal error");
        }
    }

    public String encodeBuffer(byte[] bytes) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            encodeBuffer(new ByteArrayInputStream(bytes), byteArrayOutputStream);
            return byteArrayOutputStream.toString();
        } catch (Exception unused) {
            throw new Error("CharacterEncoder.encodeBuffer internal error");
        }
    }

    public void encode(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bytes = new byte[bytesPerLine()];
        encodeBufferPrefix(outputStream);
        while (true) {
            int fully = readFully(inputStream, bytes);
            if (fully == 0) {
                break;
            }
            encodeLinePrefix(outputStream, fully);
            int iBytesPerAtom = 0;
            while (iBytesPerAtom < fully) {
                encodeAtom(outputStream, bytes, iBytesPerAtom, bytesPerAtom() + iBytesPerAtom <= fully ? bytesPerAtom() : fully - iBytesPerAtom);
                iBytesPerAtom += bytesPerAtom();
            }
            if (fully < bytesPerLine()) {
                break;
            } else {
                encodeLineSuffix(outputStream);
            }
        }
        encodeBufferSuffix(outputStream);
    }

    public void encodeBuffer(InputStream inputStream, OutputStream outputStream) throws IOException {
        int fully;
        byte[] bytes = new byte[bytesPerLine()];
        encodeBufferPrefix(outputStream);
        do {
            fully = readFully(inputStream, bytes);
            if (fully == 0) {
                break;
            }
            encodeLinePrefix(outputStream, fully);
            int iBytesPerAtom = 0;
            while (iBytesPerAtom < fully) {
                encodeAtom(outputStream, bytes, iBytesPerAtom, bytesPerAtom() + iBytesPerAtom <= fully ? bytesPerAtom() : fully - iBytesPerAtom);
                iBytesPerAtom += bytesPerAtom();
            }
            encodeLineSuffix(outputStream);
        } while (fully >= bytesPerLine());
        encodeBufferSuffix(outputStream);
    }

    public void encode(ByteBuffer byteBuffer, OutputStream outputStream) throws IOException {
        encode(getBytes(byteBuffer), outputStream);
    }

    public void encodeBuffer(ByteBuffer byteBuffer, OutputStream outputStream) throws IOException {
        encodeBuffer(getBytes(byteBuffer), outputStream);
    }

    public void encode(byte[] bytes, OutputStream outputStream) throws IOException {
        encode(new ByteArrayInputStream(bytes), outputStream);
    }

    public void encodeBuffer(byte[] bytes, OutputStream outputStream) throws IOException {
        encodeBuffer(new ByteArrayInputStream(bytes), outputStream);
    }
}
