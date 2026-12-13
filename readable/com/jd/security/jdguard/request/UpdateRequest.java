package com.jd.security.jdguard.request;

import org.json.JSONObject;

/**
 * SSO 更新请求封装（原混淆类 {@code xs.j}，40 行，extends xs.e，implements vs.a.c）。
 *
 * <p>包装 {@link SsoUpdateRequest}（xs.k）：
 * <ul>
 *   <li>{@link #getAByJSONObject(JSONObject)}：请求体 = json.toString()；</li>
 *   <li>{@link #getCByString(String)}：不做服务端错误重试（false）；</li>
 *   <li>{@link #getD()}：null；</li>
 *   <li>{@link #getFByString(String)}：解析响应 code，code==1 → onSuccess，否则 onFailed（含 code+原文）。</li>
 * </ul>
 */
public class UpdateRequest extends ReportRequest implements vs.a.c {

    public UpdateRequest(JSONObject json, long delay, vs.a.d callback) {
        this.field73272 = new SsoUpdateRequest(json, delay, callback);
    }

    @Override
    public String getAByJSONObject(JSONObject json) throws Throwable {
        return json.toString();
    }

    @Override
    public boolean getCByString(String response) {
        return false;
    }

    @Override
    public String getD() throws Throwable {
        return null;
    }

    @Override
    public void getFByString(String response) {
        try {
            JSONObject json = new JSONObject(response);
            int code = json.optInt("code", -99);
            if (code != 1) {
                this.field73272.field73276.onFailed(String.format(
                        "[Netty] update resp code[%s] and message[%s]",
                        Integer.valueOf(code), response));
            } else {
                this.field73272.field73276.onSuccess(json);
            }
        } catch (Throwable error2) {
            this.field73272.field73276.onFailed(String.format(
                    "[Netty] update internal error %s", error2.getMessage()));
        }
    }
}
