package com.jingdong.common.network;

import com.jingdong.app.mall.recommend.PerRecRouterImpl;
import com.jingdong.common.utils.JDPrivacyHelper;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.baseinfo.BaseInfo;
import java.net.URLEncoder;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/network/ExtParamUtils.java`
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
public class ExtParamUtils {
    private static String KEY_CFG_EXT = "cfgExt";
    private static String KEY_DEVICE_LEVEL = "deviceLevel";
    private static String KEY_PRIVACY_STATUS = "pvcStu";
    private static String KEY_PRSTATE = "prstate";

    public static String getExtParamsStr() {
        JSONObject json2 = new JSONObject();
        try {
            String text = "1";
            json2.put(KEY_PRSTATE, PerRecRouterImpl.getPerRecStatusValue() ? "0" : "1");
            String text2 = KEY_PRIVACY_STATUS;
            if (!JDPrivacyHelper.isAcceptPrivacy(JdSdk.getInstance().getApplicationContext())) {
                text = "0";
            }
            json2.put(text2, text);
            json2.put(KEY_CFG_EXT, CfgExtParamUtils.getExtParamsStr());
            if (BaseInfo.getAppType() == 2 || BaseInfo.getAppType() == 6) {
                json2.put(KEY_DEVICE_LEVEL, String.valueOf(BaseInfo.getDeviceLevel()));
            }
            return URLEncoder.encode(json2.toString(), "UTF-8");
        } catch (Throwable error2) {
            error2.printStackTrace();
            return "";
        }
    }
}
