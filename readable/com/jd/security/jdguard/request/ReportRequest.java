package com.jd.security.jdguard.request;

import androidx.annotation.NonNull;

/**
 * JDG 上报请求（原混淆类 {@code xs.e}，抽象基类）。
 *
 * <p>执行流程（由 {@code vs.a.RequestTask} 驱动）：
 * <ol>
 *   <li>{@link #get2()} 取 {@link RequestOptions}；</li>
 *   <li>{@link RequestOptions#a()} 构建 body；</li>
 *   <li>{@link #sendPOST(String)} 拼接 `baseUrl + "/" + path` 并 POST（ws.b.b）；</li>
 *   <li>{@link #is(String)} 判断响应是否需要重试；需要则 {@link #get()} 重取；</li>
 *   <li>{@link #getResponse(String)} 处理最终响应。</li>
 * </ol>
 *
 * <p>可读化说明：原字段 field73272/field73273、方法 b/c/d/e/f 已语义化。
 */
public abstract class ReportRequest {

    /** 请求选项（原 field73272）。 */
    protected RequestOptions options;

    /** 请求体（原 field73273）。 */
    protected String requestBody;

    /** 发送 POST 请求（原方法 b）：baseUrl 与 path 之间补 "/"。 */
    public String sendPOST(String body) throws Throwable {
        String url;
        this.requestBody = body;
        if (this.options.baseUrl.endsWith("/")) {
            url = this.options.baseUrl;
        } else {
            url = this.options.baseUrl + "/";
        }
        return ws.b.b(url + (this.options.path.startsWith("/")
                ? this.options.path.substring(1) : this.options.path), body);
    }

    /** 响应是否需要重试（原方法 c）。 */
    public abstract boolean is(String response);

    /** 重取响应体（原方法 d）。 */
    public abstract String get() throws Throwable;

    /** 获取选项（原方法 e）。 */
    public RequestOptions get2() {
        return this.options;
    }

    /** 处理最终响应（原方法 f）。 */
    public abstract void getResponse(@NonNull String response);
}
