package com.jd.security.jdguard.store;

import com.jd.security.jdguard.config.InvokeConfig;
import org.json.JSONObject;

/**
 * 配置错误上报接口（原混淆接口 {@code ms.c}，13 行）。
 *
 * <p>由 ns.c（DynamicReportTask）实现：
 * <ul>
 *   <li>{@link #a(js.e,JSONObject)}：上报 event 执行结果；</li>
 *   <li>{@link #d(js.d)}：收集错误日志；</li>
 *   <li>{@link #g(js.f,vs.a.d)}：上报 meltdown。</li>
 * </ul>
 */
public interface ConfigErrorReporter {

    /** 上报事件结果（原方法 a）。 */
    void reportEventResult(js.e event, JSONObject result);

    /** 收集错误（原方法 d）。collectError*/
    boolean d(js.d error);

    /** 上报 mereportMELTDOWNtdown（原方法 g）。 */
    void g(js.f config, vs.a.d callback);
}
