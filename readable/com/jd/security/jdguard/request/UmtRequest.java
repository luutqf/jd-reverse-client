package com.jd.security.jdguard.request;

import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.HashMap;
import org.json.JSONObject;

/**
 * UMT/设备标识上报请求（原混淆类 {@code xs.h}）。
 *
 * <p>端点由 {@code vs.a.reportWithQueue} 使用；body = `g.b(json)`（加密 base64）。
 * 特殊处理：若 JDG 开关 `ts.c.d()` 开启，则额外带请求头：
 * <pre>
 * jrpts = os.a.g0( (bt.a.h(body,"") + "&" + os.a.l0()).getBytes(), 1234567890123L, 0 )
 * </pre>
 * 即对 body 的 SHA-256 与场景值做 106 签名。
 *
 * <p>响应：code=200 且 data.launchid 全 0/waiting → 回调 getAByJSONObject()；data.launchid 存在 → 回调 getAByJSONObject()；
 * code=200 → onSuccess(data)；否则 onFailed。
 * 重试：`getCByString()` 检测 data.umt.code==418 时，{@link #getD()} sleep 3s 后重发。

 * <p><b>版本说明</b>：本文件为第 58 号早期语义化版本（原类 xs.h），
 * 最新/完整版见 {@code readable/xs/UmtV5Request.java}（#290）。
 */
public class UmtRequest extends ReportRequest implements vs.JdgReportNetty.RequestBodyBuilder {

    public UmtRequest(JSONObject data, boolean retry, long delay, vs.JdgReportNetty.ReportCallback callback) {
        UmtOptions options = new UmtOptions();
        options.requestJson = data;
        options.retryOnFailure = retry;
        options.delaySeconds = delay;
        options.callback = callback;
        options.bodyBuilder = this;
        this.options = options;
    }

    @Override
    public String getAByJSONObject(JSONObject json) throws Throwable {
        return JdgPayloadBuilder.encryptPAYLOAD(json);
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
        if (!ts.UmidManager.isEnabled()) {
            return ws.HttpHelper.getPOST(url, body);
        }
        String jrpts = os.JdGuardManager.g0(
                (bt.CodecUtils.md5HexOrDefault(body, "") + ContainerUtils.FIELD_DELIMITER
                        + os.JdGuardManager.l0()).getBytes(), 1234567890123L, 0);
        HashMap<String, String> headers = new HashMap<>();
        headers.put("jrpts", jrpts);
        return ws.HttpHelper.getPOSTHEADER(url, body, headers);
    }

    @Override
    public boolean getCByString(String response) {
        try {
            JSONObject umt = new JSONObject(response).optJSONObject("data").optJSONObject("umt");
            return umt != null && 418 == umt.optInt("code");
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override
    public String getD() throws Throwable {
        Thread.sleep(3000L);
        return getBByString(this.options.a());
    }

    @Override
    public void getFByString(String response) {
        vs.JdgReportNetty.ReportCallback callback = this.options.callback;
        try {
            JSONObject json = new JSONObject(response);
            int code = json.optInt("code");
            if (code == 200 && (json.optJSONObject("data")) != null
                    && json.optJSONObject("data").has("launchid")
                    && TextUtils.equals("00000000-0000-0000-0000-000000000000",
                            json.optJSONObject("data").optString("launchid"))
                    && TextUtils.equals("waiting", json.optString("msg", ""))) {
                callback.a(code, null);
                return;
            }
            if (code == 200 && json.optJSONObject("data") != null && json.optJSONObject("data").has("launchid")) {
                callback.a(code, null);
            } else if (200 == json.optInt("code")) {
                callback.onSuccess(json.optJSONObject("data"));
            } else {
                callback.onFailed(String.format("[Netty] response failed: code(%s) msg(%s)",
                        Integer.valueOf(json.optInt("code")), json.optString("msg")));
            }
        } catch (Throwable error2) {
            callback.onFailed("[Netty] internal error: " + error2.getMessage());
        }
    }

    /** 绑定去重队列（原方法 g）。 */
    public UmtRequest getQueue(vs.JdgReportNetty.PendingQueue queue) {
        if (queue != null) {
            this.options.pendingQueue = queue;
        }
        return this;
    }
}
