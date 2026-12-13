package com.jd.stat.http;

/**
 * JD Stat HTTP 响应（原混淆类 {@code com.jd.stat.http.JMAHttpResponse}，14 行）。
 *
 * <p>仅含一个字段：{@link #responseStr}（响应体字符串）。
 * 由 {@link JMAHttpHelper} 实现填充，再经 {@link JMAHttpRequest.ResponseListener#onEnd} 回调。
 */
public class JMAHttpResponse {

    /** 响应体（原 responseStr）。 */
    public String responseStr;

    public String getResponseStr() {
        return this.responseStr;
    }

    public void setResponseStr(String value) {
        this.responseStr = value;
    }
}
