package com.jd.security.jdguard.request;

import org.json.JSONObject;

/**
 * 通用 Netty 请求（原混淆类 {@code xs.j}）。
 *
 * <p>body = json.toString()；响应 code==1 视为成功（onSuccess 整个 JSON），
 * 否则 onFailed。

 * <p><b>版本说明</b>：本文件为第 60 号早期语义化版本（原类 xs.j），
 * 最新/完整版见 {@code readable/xs/UpdateRequest.java}（#293）。
 */
public class NettyRequest extends ReportRequest implements vs.JdgReportNetty.RequestBodyBuilder {

    public NettyRequest(JSONObject data, long delay, vs.JdgReportNetty.ReportCallback callback) {
        this.options = new NettyOptions(data, delay, callback);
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
                this.options.callback.onFailed(String.format(
                        "[Netty] update resp code[%s] and message[%s]", Integer.valueOf(code), response));
            } else {
                this.options.callback.onSuccess(json);
            }
        } catch (Throwable error2) {
            this.options.callback.onFailed(String.format("[Netty] update internal error %s", error2.getMessage()));
        }
    }
}
