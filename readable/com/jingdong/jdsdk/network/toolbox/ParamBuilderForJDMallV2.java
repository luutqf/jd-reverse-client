package com.jingdong.jdsdk.network.toolbox;

import android.text.TextUtils;
import com.jingdong.jdsdk.network.JDHttpTookit;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/ParamBuilderForJDMallV2.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>setupParams</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ParamBuilderForJDMallV2 extends HttpSettingTool {
    private static String TAG = "ParamBuilderForJDMallV2";

    public static void setupParams(HttpRequest httpRequest) {
        HttpSetting httpSetting = HttpSettingTool.setupBaseParams(httpRequest);
        String bodyParam = HttpSettingTool.getBodyParam(httpSetting);
        if (httpSetting.getCustomMapParam() != null && !TextUtils.isEmpty(httpSetting.getCustomMapParam().get("body"))) {
            bodyParam = httpSetting.getCustomMapParam().get("body");
            httpSetting.putMapParams("body", bodyParam);
            httpSetting.getCustomMapParam().remove("body");
        }
        HttpSettingTool.addStatQueryParam(httpSetting, bodyParam);
        HttpSettingTool.doSignUsingJdGuard(httpSetting, bodyParam);
        JDHttpTookit.getEngine().getExternalDebugConfigImpl().addMockerIdName(httpSetting);
    }
}
