package com.jingdong.jdsdk.network.toolbox;

/**
 * 京东 App 请求参数构建器（原混淆类
 * {@code com.jingdong.jdsdk.network.toolbox.ParamBuilderForJDMall}，32 行）。
 *
 * <p>请求发出前的**统一参数装配链**（setupParams）：
 * <ol>
 *   <li>{@code setupBaseParams}：基础参数（functionId/appid/body 等）；</li>
 *   <li>取 uuid（{@code getUUIDFromSetting}）与 body 参数串；</li>
 *   <li>{@code addStatQueryParam}：统计参数（uuid + body）→ query；</li>
 *   <li>{@code addCustomQueryParam}：自定义 query 参数；</li>
 *   <li>{@code doSignUsingJdGuard}：**JDG 签名**（jdgs 头，canonical = 方法+路径+参数）；</li>
 *   <li>调试配置开启时附加 featurePlayback / MockerIdName（回放/抓包调试）。</li>
 * </ol>
 *
 * <p>继承 {@link HttpSettingTool}；是 JDG 签名头注入的调用点（见
 * {@link JdGuardHeaderInjector}）。
 */
public class ParamBuilderForJDMall extends HttpSettingTool {

    private static String TAG = "ParamBuilderForJDMall";

    /** 装配请求参数（原方法 setupParams）：6 步链路。 */
    public static void setupParams(HttpRequest httpRequest) {
        HttpSetting httpSetting = HttpSettingTool.setupBaseParams(httpRequest);
        String uuid = HttpSettingTool.getUUIDFromSetting(httpSetting);
        String bodyParam = HttpSettingTool.getBodyParam(httpSetting);
        HttpSettingTool.addStatQueryParam(httpSetting, bodyParam, uuid);
        HttpSettingTool.addCustomQueryParam(httpSetting);
        HttpSettingTool.doSignUsingJdGuard(httpSetting, bodyParam);
        if (JDHttpTookit.getEngine().getExternalDebugConfigImpl()
                .addFeaturePlayback(httpSetting)) {
            JDHttpTookit.getEngine().getExternalDebugConfigImpl()
                    .addMockerIdName(httpSetting);
        }
    }
}
