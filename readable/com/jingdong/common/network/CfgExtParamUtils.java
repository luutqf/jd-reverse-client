package com.jingdong.common.network;

import androidx.annotation.Nullable;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.oklog.OKLog;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/network/CfgExtParamUtils.java`
 *
 * <p>模块：网络请求层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getExtParamsStr</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class CfgExtParamUtils {
    private static final String KEY_PRIVACY_OFFLINE = "privacyOffline";

    @Nullable
    public static String getExtParamsStr() {
        JSONObject json2 = new JSONObject();
        try {
            json2.put(KEY_PRIVACY_OFFLINE, JdSdk.getInstance().getPrivacyOffLineStatus() ? "1" : "0");
            return json2.toString();
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.d("CfgExtParamUtils", "getExtParamsStr error.", error2);
            }
            return null;
        }
    }
}
