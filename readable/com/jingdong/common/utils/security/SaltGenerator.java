package com.jingdong.common.utils.security;

import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.secure.Base64;
import java.io.IOException;
import y10.b;

/**
 * 逆向注释：`com/jingdong/common/utils/security/SaltGenerator.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>newInstance</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getSalt</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class SaltGenerator {
    private static final String CHARSET_UTF8 = "UTF-8";
    private static final String privateKeyP3 = "JXReeQ==";

    private SaltGenerator() {
    }

    public static SaltGenerator newInstance() {
        return new SaltGenerator();
    }

    public byte[] getSalt() throws IOException {
        byte[] bytes3 = new byte[16];
        byte[] bytes = "!q@w".getBytes();
        byte[] bytes2 = JdSdk.getInstance().getApplicationContext().getResources().getString(b.field73407).getBytes();
        byte[] bytesDecode = Base64.decode(privateKeyP3);
        byte[] bytes22 = new byte[bytes.length];
        for (int index = 0; index < bytes.length; index++) {
            bytes22[index] = (byte) (((bytes[index] + bytes2[index]) + bytesDecode[index]) / 3);
        }
        System.arraycopy(bytes, 0, bytes3, 0, 4);
        System.arraycopy(bytes2, 0, bytes3, 4, 4);
        System.arraycopy(bytesDecode, 0, bytes3, 8, 4);
        System.arraycopy(bytes22, 0, bytes3, 12, 4);
        return bytes3;
    }
}
