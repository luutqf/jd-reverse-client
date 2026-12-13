package com.jingdong.common.network.encrypt;

import android.text.TextUtils;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.oklog.OKLog;
import java.net.URLEncoder;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 逆向注释：`com/jingdong/common/network/encrypt/EncryptTool.java`
 *
 * <p>模块：网络请求层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`TAG`。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>encrypt</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>encryptAndEncode</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class EncryptTool {
    public static final String TAG = "EncryptTool";
    private static ConcurrentHashMap<String, String> encryptCache = new ConcurrentHashMap<>();

    public static String encrypt(Map<String, String> map) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strB = "";
        boolean flag = false;
        if (map != null) {
            String string = map.toString();
            if (encryptCache.containsKey(string)) {
                strB = encryptCache.get(string);
                flag = true;
            } else {
                try {
                    strB = wq.e.d(JdSdk.getInstance().getApplicationContext(), "", true).b(map, wq.e.b.MODIFIED_BASE64);
                } catch (Throwable unused) {
                }
                if (!TextUtils.isEmpty(strB)) {
                    encryptCache.put(string, strB);
                }
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (OKLog.D) {
            OKLog.d(TAG, "encrypt()执行加密，是否命中缓存 : " + flag + " ，耗时 : " + jCurrentTimeMillis2);
        }
        return strB;
    }

    public static String encryptAndEncode(Map<String, String> map) {
        try {
            return URLEncoder.encode(encrypt(map), "UTF-8");
        } catch (Throwable unused) {
            return "";
        }
    }
}
