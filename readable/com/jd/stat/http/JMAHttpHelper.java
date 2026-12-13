package com.jd.stat.http;

/**
 * JD Stat HTTP 助手接口（原混淆接口 {@code com.jd.stat.http.JMAHttpHelper}，8 行）。
 *
 * <p>宿主 App 实现后通过 `JMAHttpManager.setHelper(helper)` 注入：
 * <ul>
 *   <li>{@link #isEnable()}：助手是否可用；</li>
 *   <li>{@link #request(JMAHttpRequest)}：执行请求（回调 JMAHttpRequest.ResponseListener）。</li>
 * </ul>
 *
 * <p>未注入或不可用时，JMAHttpManager 回退到内置 HttpURLConnection 实现（network.c）。
 */
public interface JMAHttpHelper {

    /** 是否可用。 */
    boolean isEnable();

    /** 执行请求。 */
    void request(JMAHttpRequest request);
}
