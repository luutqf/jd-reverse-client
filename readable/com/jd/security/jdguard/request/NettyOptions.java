package com.jd.security.jdguard.request;

import org.json.JSONObject;

/**
 * 通用 Netty 请求选项（原混淆类 {@code xs.k}）。
 *
 * <p>端点：`https://sso.jd.com` + `/appJdst/update`，POST body = json 原文。

 * <p><b>版本说明</b>：本文件为第 61 号早期语义化版本（原类 xs.k），
 * 最新/完整版见 {@code readable/xs/SsoUpdateRequest.java}（#292）。
 */
class NettyOptions extends RequestOptions {
    public NettyOptions(JSONObject data, long delay, vs.JdgReportNetty.ReportCallback callback) {
        this.requestJson = data;
        this.delaySeconds = delay;
        this.callback = callback;
        this.baseUrl = "https://sso.jd.com";
        this.path = "/appJdst/update";
        this.retryOnFailure = true;
    }

    @Override
    public String getA() throws Throwable {
        return this.requestJson.toString();
    }
}
