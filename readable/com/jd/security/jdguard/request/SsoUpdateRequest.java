package com.jd.security.jdguard.request;

import org.json.JSONObject;

/**
 * SSO 更新请求（原混淆类 {@code xs.k}，20 行，extends xs.f）。
 *
 * <p>路径 `/appJdst/update`，网关 `https://sso.jd.com`，**重试开启**（field73274=true）：
 * <ul>
 *   <li>请求体 = 原 JSON 字符串（不加密）；</li>
 *   <li>用于 JD 主站 SSO token 更新。</li>
 * </ul>
 *
 * <p>封装类 {@link UpdateRequest}（xs.j）负责响应 code 解析（code==1 成功）。
 */
public class SsoUpdateRequest extends RequestOptions {

    public SsoUpdateRequest(JSONObject json, long delay, vs.a.d callback) {
        this.payload = json;
        this.delay = delay;
        this.callback = callback;
        this.baseUrl = "https://sso.jd.com";
        this.path = "/appJdst/update";
        this.retry = true;
    }

    @Override
    public String getA() throws Throwable {
        return this.payload.toString();
    }
}
