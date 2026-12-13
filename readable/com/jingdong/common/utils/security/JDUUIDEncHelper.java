package com.jingdong.common.utils.security;

import android.text.TextUtils;
import com.jingdong.common.utils.HexUtils;

/**
 * 逆向注释：`com/jingdong/common/utils/security/JDUUIDEncHelper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`TAG`、`f37909eu`、`f37910fv`。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>decrypt</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>encrypt</code></td><td>1</td></tr>
 * <tr><td>3</td><td>private</td><td><code>swap</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class JDUUIDEncHelper {
    public static final String TAG = "JDUUIDEncryptUtil";

    public static class EncryptResult {

        /* JADX INFO: renamed from: eu, reason: collision with root package name */
        public String f37909eu;

        /* JADX INFO: renamed from: fv, reason: collision with root package name */
        public String f37910fv;

        public EncryptResult(String text2, String text22) {
            this.f37909eu = text2;
            this.f37910fv = text22;
        }
    }

    public static String decrypt(EncryptResult encryptResult) {
        if (encryptResult == null) {
            return null;
        }
        String text2 = encryptResult.f37909eu + encryptResult.f37910fv;
        if (TextUtils.isEmpty(text2)) {
            return null;
        }
        return HexUtils.hexUTF82String(swap(text2));
    }

    public static EncryptResult encrypt(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return null;
        }
        try {
            String strSwap = swap(HexUtils.string2HexUTF8(text2));
            return new EncryptResult(strSwap.substring(0, strSwap.length() / 2), strSwap.substring(strSwap.length() / 2));
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String swap(String text2) {
        char[] charArray = text2.toCharArray();
        int length = charArray.length / 2;
        for (int index = 0; index < length; index++) {
            int index12 = index * 2;
            char c11 = charArray[index12];
            int index13 = index12 + 1;
            charArray[index12] = charArray[index13];
            charArray[index13] = c11;
        }
        return new String(charArray);
    }
}
