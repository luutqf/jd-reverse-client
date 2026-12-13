package com.jd.security.jdguard.request;

import org.json.JSONObject;

/**
 * JDG 上报请求选项（原混淆类 {@code xs.f}，抽象基类）。
 *
 * <p>字段：
 * <ul>
 *   <li>{@link #requestJson}：上报数据 JSON；</li>
 *   <li>{@link #bodyBuilder}：请求体构建器（vs.a.c）；</li>
 *   <li>{@link #baseUrl} / {@link #path}：服务端地址与路径；</li>
 *   <li>{@link #retryOnFailure}：失败是否重试（重试前 sleep 3s）；</li>
 *   <li>{@link #delaySeconds}：调度延迟（0 = 立即 submit）；</li>
 *   <li>{@link #callback}：上报回调（vs.a.d）；</li>
 *   <li>{@link #pendingQueue}：去重/待处理队列（vs.a.b）。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 field73274…field73281 已语义化。
 */
public abstract class RequestOptions {

    /** 上报数据 JSON（原 field73277）。 */
    protected JSONObject requestJson;

    /** 请求体构建器（原 field73278）。 */
    protected vs.JdgReportNetty.RequestBodyBuilder bodyBuilder;

    /** 服务端 baseUrl（原 field73279）。 */
    protected String baseUrl;

    /** 请求路径（原 field73280）。 */
    protected String path;

    /** 失败是否重试（原 field73274）。 */
    public boolean retryOnFailure = false;

    /** 调度延迟秒数（原 field73275）。 */
    public long delaySeconds = 0;

    /** 回调（原 field73276）。 */
    public vs.JdgReportNetty.ReportCallback callback = null;

    /** 去重队列（原 field73281）。 */
    protected vs.JdgReportNetty.PendingQueue pendingQueue = null;

    /** 构建请求体（原方法 a）。 */
    public abstract String getRequest() throws Throwable;
}
