package com.jd.stat.security.jma.feature;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jd/stat/security/jma/feature/a.java`
 *
 * <p>模块：JD Stat 特征采集（provider/lambda）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>a</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class FeatureGroupAdapterDelegate extends FeatureGroupAdapter {
    @Override // com.jd.stat.security.jma.feature.FeatureGroupBase
    public JSONObject getAByContext(Context context) {
        JSONObject json2 = new JSONObject();
        try {
            json2.put("uuid", com.jd.stat.common.UniqueIdManager.e(context));
            json2.put("androidId", com.jd.stat.common.DeviceInfoChecker.getSECUREReadANDROIDID());
            json2.put("ehkj", com.jd.stat.common.DeviceInfoChecker.c());
            json2.put("client", "android");
            json2.put("clientversion", com.jd.stat.common.AppInfoUtils.j(context));
            json2.put("build", com.jd.stat.common.AppInfoUtils.getVersionNumber(context) + "");
        } catch (JSONException error11) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.ACPFeature", error11.getMessage());
        }
        return json2;
    }
}
