package com.jingdong.common.network;

import android.text.TextUtils;
import com.jd.taronative.api.TaroNative;
import com.jingdong.common.network.encrypt.EncryptStatParamController;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/network/TaroNativeSupportUtil.java`
 *
 * <p>模块：网络请求层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`KEY_PAGE_ID`。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getTnConfigParam</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getXAPIPageId</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>updateXAPIPageId</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class TaroNativeSupportUtil {
    public static final String KEY_PAGE_ID = "djpPageId";
    private static String xAPIPageId;

    public static String getTnConfigParam() {
        try {
            JSONObject json2 = new JSONObject();
            String sdkVersion = TaroNative.INSTANCE.getSdkVersion();
            if (!TextUtils.isEmpty(sdkVersion)) {
                json2.put("tnSDKVersion", sdkVersion);
            }
            return EncryptStatParamController.urlEncodeUTF8(json2.toString());
        } catch (Exception unused) {
            return null;
        }
    }

    public static String getXAPIPageId() {
        return xAPIPageId;
    }

    public static void updateXAPIPageId(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        xAPIPageId = text2;
    }
}
