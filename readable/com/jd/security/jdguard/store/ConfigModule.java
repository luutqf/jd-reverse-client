package com.jd.security.jdguard.store;

import org.json.JSONObject;

/**
 * 动态配置模块接口（原混淆接口 {@code ms.a}，26 行）。
 *
 * <p>由 ks.b（CONFIG 模块）/ks.d（UPGRADE 模块）实现，is.a（DynamicConfigTask）调用：
 * <table border="1">
 *   <tr><th>方法</th><th>语义</th></tr>
 *   <tr><td>request()</td><td>取 js.c 请求（类型+body）</td></tr>
 *   <tr><td>e()</td><td>是否可执行（enabled）</td></tr>
 *   <tr><td>a() / c()</td><td>上次执行时间 / 执行间隔</td></tr>
 *   <tr><td>retry()</td><td>失败是否重试</td></tr>
 *   <tr><td>apply()</td><td>是否应用配置</td></tr>
 *   <tr><td>b(json) / d(json)</td><td>普通/特殊(202)响应处理</td></tr>
 *   <tr><td>onSuccess/onFailed</td><td>结果回调</td></tr>
 * </table>
 */
public interface ConfigModule {

    /** 请求（原方法 request）。 */
    js.c request();

    /** 是否可执行。 */
    boolean error();

    /** 上次执行时间。 */
    long a();

    /** 执行间隔（ms）。 */
    long c();

    /** 是否重试。 */
    boolean retry();

    /** 是否应用。 */
    boolean apply();

    /** 普通响应。 */
    void b(JSONObject json);

    /** 特殊响应（code 202）。 */
    void d(JSONObject json);

    /** 成功回调。 */
    void onSuccess(JSONObject json);

    /** 失败回调。 */
    void onFailed(String message);
}
