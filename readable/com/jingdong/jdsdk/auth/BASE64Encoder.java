package com.jingdong.jdsdk.auth;

import java.io.IOException;
import java.io.OutputStream;

/**
 * 逆向注释：`com/jingdong/jdsdk/auth/BASE64Encoder.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>protected</td><td><code>bytesPerAtom</code></td><td>0</td></tr>
 * <tr><td>2</td><td>protected</td><td><code>bytesPerLine</code></td><td>0</td></tr>
 * <tr><td>3</td><td>protected</td><td><code>encodeAtom</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class BASE64Encoder extends a {
    private static final char[] pem_array = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

    @Override // com.jingdong.jdsdk.auth.CharacterEncoder
    protected int bytesPerAtom() {
        return 3;
    }

    @Override // com.jingdong.jdsdk.auth.CharacterEncoder
    protected int bytesPerLine() {
        return 57;
    }

    @Override // com.jingdong.jdsdk.auth.CharacterEncoder
    protected void encodeAtom(OutputStream outputStream, byte[] bytes, int index, int index12) throws IOException {
        if (index12 == 1) {
            byte b11 = bytes[index];
            char[] cArr = pem_array;
            outputStream.write(cArr[(b11 >>> 2) & 63]);
            outputStream.write(cArr[(b11 << 4) & 48]);
            outputStream.write(61);
        } else {
            if (index12 != 2) {
                byte b12 = bytes[index];
                byte b13 = bytes[index + 1];
                byte b14 = bytes[index + 2];
                char[] cArr2 = pem_array;
                outputStream.write(cArr2[(b12 >>> 2) & 63]);
                outputStream.write(cArr2[((b12 << 4) & 48) + ((b13 >>> 4) & 15)]);
                outputStream.write(cArr2[((b13 << 2) & 60) + ((b14 >>> 6) & 3)]);
                outputStream.write(cArr2[b14 & 63]);
                return;
            }
            byte b15 = bytes[index];
            byte b16 = bytes[index + 1];
            char[] cArr3 = pem_array;
            outputStream.write(cArr3[(b15 >>> 2) & 63]);
            outputStream.write(cArr3[((b15 << 4) & 48) + ((b16 >>> 4) & 15)]);
            outputStream.write(cArr3[(b16 << 2) & 60]);
        }
        outputStream.write(61);
    }
}
