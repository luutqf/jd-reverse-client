package com.jingdong.jdsdk.push;

import com.jingdong.common.web.IRouterParams;
import com.jingdong.sdk.oklog.OKLog;
import ee0.b;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/jdsdk/push/JDBPushServiceModule.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getSocketStatus</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDBPushServiceModule {
    public static void getSocketStatus(IRouterParams iRouterParams) {
        if (iRouterParams == null) {
            return;
        }
        JSONObject json2 = new JSONObject();
        try {
            json2.put("status", b.a().d() ? "1" : "0");
        } catch (Throwable error2) {
            OKLog.e("JDBPushServiceModule", error2.getLocalizedMessage());
        }
        iRouterParams.onCallBack(json2);
    }
}
