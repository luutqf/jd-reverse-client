package com.jd.security.jdguard.request;

import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 告警报文请求（原混淆类 {@code xs.a}）。
 *
 * <p>端点：由 {@code vs.a.reportAlert} 使用，body 经 `ps.j.a(json)` 处理；
 * 请求头固定：
 * <pre>
 * Authorization: os.a.B()（alertAuthorization，默认 "defaultToken"）
 * appkey:        "123456"
 * </pre>
 * 响应 code==200 → onSuccess(data)，否则 onFailed。
 */
public class AlertRequest extends ReportRequest implements vs.JdgReportNetty.RequestBodyBuilder {

    public AlertRequest(JSONArray data, boolean retry, long delay, vs.JdgReportNetty.ReportCallback callback) {
        AlertOptions options = new AlertOptions();
        options.data = data;
        options.retryOnFailure = retry;
        options.delaySeconds = delay;
        options.callback = callback;
        options.bodyBuilder = this;
        this.options = options;
    }

    /** 告警选项（原 xs.b）：端点 https://dsap.jd.com + api/v1/jdguard/alert/report。 */
    static class AlertOptions extends RequestOptions {
        JSONArray data;

        AlertOptions() {
            this.baseUrl = "https://dsap.jd.com";
            this.path = "api/v1/jdguard/alert/report";
        }

        @Override
        public String getAByJSONObject() throws Throwable {
            return JdgPayloadBuilder.encryptPAYLOAD(JdgPayloadBuilder.getPAYLOAD(this.data, this.pendingQueue));
        }
    }

    @Override
    public String getAByJSONObject(JSONObject json) throws Throwable {
        return ps.j.a(json.toString());
    }

    @Override
    public String getBByString(String body) throws Throwable {
        String base;
        if (this.options.baseUrl.endsWith("/")) {
            base = this.options.baseUrl;
        } else {
            base = this.options.baseUrl + "/";
        }
        String url = base + (this.options.path.startsWith("/")
                ? this.options.path.substring(1) : this.options.path);
        HashMap<String, String> headers = new HashMap<>();
        headers.put(HttpHeaders.AUTHORIZATION,
                !TextUtils.isEmpty(os.JdGuardManager.getValue()) ? os.JdGuardManager.getValue() : "defaultToken");
        headers.put("appkey", "123456");
        return ws.HttpHelper.getPOSTHEADER(url, body, headers);
    }

    @Override
    public boolean getCByString(String response) {
        return false;
    }

    @Override
    public String getD() throws Throwable {
        return "";
    }

    @Override
    public void getFByString(String response) {
        vs.JdgReportNetty.ReportCallback callback = this.options.callback;
        try {
            JSONObject json = new JSONObject(response);
            int code = json.optInt("code");
            JSONObject data = json.optJSONObject("data");
            if (200 == code) {
                callback.onSuccess(data);
            } else {
                callback.onFailed(String.format("[Netty] response failed: code(%s) msg(%s)",
                        Integer.valueOf(json.optInt("code")), json.optString("msg")));
            }
        } catch (Throwable error2) {
            callback.onFailed("[Netty] internal error: " + error2.getMessage());
        }
    }
}
