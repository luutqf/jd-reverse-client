package com.jingdong.common.utils.security;

import android.text.TextUtils;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.secure.Base64;
import com.jingdong.sdk.oklog.OKLog;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import y10.b;

/**
 * 逆向注释：`com/jingdong/common/utils/security/JDKeyStore.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`KEY_TYPE_3DES`、`KEY_TYPE_AES`、`PwdDesP3`、`TAG`。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>generateKey</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class JDKeyStore {
    public static final String KEY_TYPE_3DES = "TrippleDES";
    public static final String KEY_TYPE_AES = "AES";
    public static final String PwdDesP3 = "YWFhYWFhYTI=";
    public static final String TAG = "JDKeyStore";
    private static volatile JDKeyStore instance;
    private ConcurrentHashMap<String, String> keyMap = new ConcurrentHashMap<>();

    private JDKeyStore() {
    }

    public static synchronized JDKeyStore getInstance() {
        try {
            if (instance == null) {
                synchronized (JDKeyStore.class) {
                    try {
                        if (instance == null) {
                            instance = new JDKeyStore();
                        }
                    } catch (Throwable error2) {
                        throw error2;
                    }
                }
            }
        } catch (Throwable error3) {
            throw error3;
        }
        return instance;
    }

    public String generateKey(String text2) {
        String text22;
        StringBuffer stringBuffer = new StringBuffer();
        if (!TextUtils.equals(text2, KEY_TYPE_3DES)) {
            TextUtils.equals(text2, "AES");
            return stringBuffer.toString();
        }
        if (this.keyMap.containsKey(KEY_TYPE_3DES)) {
            return this.keyMap.get(KEY_TYPE_3DES);
        }
        String string = JdSdk.getInstance().getApplicationContext().getResources().getString(b.field73406);
        try {
            text22 = new String(Base64.decode(PwdDesP3));
        } catch (IOException unused) {
            text22 = null;
        }
        if (OKLog.D) {
            OKLog.d(TAG, "key type : " + text2 + ", key1 = " + string + ", key2 = n@adm!n1, key3 = " + text22);
        }
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty("n@adm!n1") || TextUtils.isEmpty(text22)) {
            return "";
        }
        stringBuffer.append(string);
        stringBuffer.append("n@adm!n1");
        stringBuffer.append(text22);
        String string2 = stringBuffer.toString();
        if (string2.length() != 24) {
            return "";
        }
        if (OKLog.D) {
            OKLog.d(TAG, "final key : " + string2);
        }
        this.keyMap.put(KEY_TYPE_3DES, string2);
        return string2;
    }
}
