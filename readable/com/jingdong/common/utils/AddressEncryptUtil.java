package com.jingdong.common.utils;

import android.text.TextUtils;
import android.util.Pair;
import com.jingdong.common.UnLog;
import com.jingdong.common.jdreactFramework.utils.RSAUtils;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/**
 * 逆向注释：`com/jingdong/common/utils/AddressEncryptUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`ADDR_REQ_TOKEN`、`RSA_PUB_KEY`。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>addrReqEncrypt</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>encryptDESCBC</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getAddrReqKeys</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getDESDecryptedValue</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class AddressEncryptUtil {
    public static final String ADDR_REQ_TOKEN = "1/hlQtCl1Ph3SmWNuZoC0z8tP+uEd4AU3AXmd4VCRwfBCX6hCx2Rv+U267QfxQlJbmptsWRA7hKAwtsni3Akoclb37zoTucJNIbMSFYruHA=";
    private static final byte[] IV_BYTES = {0, 0, 0, 0, 0, 0, 0, 0};
    public static String RSA_PUB_KEY = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDm4BrWcEEb6Hjx7YhffrMEwijwatH65yB7N6uoiAr5YvNp0q5vvMzbaE2xvOThWEptP2NrTBjpQMkSrBQXtIrvKTAr2lOcqL0VEacUtm2e+NSa+5Tu9SpJo+yWyBfORb7BbK7YNa0Km1oJZYncs7ihGi5d40wqy/4Adu622WJBfQIDAQAB";
    private static final String TAG = "AddressEncryptUtil";

    private static String addrReqEncrypt(String text2) {
        try {
            KeyFactory keyFactory = KeyFactory.getInstance(RSAUtils.KEY_ALGORITHM);
            PublicKey publicKeyGeneratePublic = keyFactory.generatePublic(new X509EncodedKeySpec(lh0.a.d(RSA_PUB_KEY)));
            UnLog.d(TAG, "requestDefUserAddr  keyFactory.getAlgorith::" + keyFactory.getAlgorithm());
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(1, publicKeyGeneratePublic);
            return new String(lh0.a.k(cipher.doFinal(text2.getBytes())));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String encryptDESCBC(String text2, String text22) {
        if (TextUtils.isEmpty(text2) || TextUtils.isEmpty(text22)) {
            return text2;
        }
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(IV_BYTES);
            SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(text22.getBytes()));
            Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
            cipher.init(1, secretKeyGenerateSecret, ivParameterSpec);
            return lh0.a.k(cipher.doFinal(text2.getBytes("UTF-8")));
        } catch (Throwable unused) {
            return text2;
        }
    }

    public static Pair<String, String> getAddrReqKeys() {
        String strSubstring = UUID.randomUUID().toString().replace("-", "").substring(0, 8);
        return new Pair<>(strSubstring, addrReqEncrypt(strSubstring));
    }

    public static String getDESDecryptedValue(String text2, String text22) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(text22.getBytes("UTF-8"), "DES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(IV_BYTES);
            Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            return new String(cipher.doFinal(lh0.a.d(text2)));
        } catch (Throwable unused) {
            return text2;
        }
    }
}
