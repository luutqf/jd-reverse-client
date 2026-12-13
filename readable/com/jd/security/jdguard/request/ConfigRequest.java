package com.jd.security.jdguard.request;

import android.text.TextUtils;
import android.util.Base64;
import com.jd.taronative.utils.TNConstants;
import org.json.JSONObject;

/**
 * JDG 配置请求（原混淆类 {@code xs.c}，端点见 {@link ConfigOptions}
 * "https://waapdg.jd.com/api/v1/jdguard/config"）。
 *
 * <p>请求 body：`g.b(json)` = base64(gzip(json))（再经 gs.a.b 加密）；
 * 响应 data 可能是加密 base64 串，用 {@link #decodeEncryptDATA(String)} 解码：
 * `gunzip(gs.a.b(base64decode(data)))`。
 *
 * <p>特殊响应：
 * <ul>
 *   <li>code=200 且 msg="waiting" 或 launchid 为全 0 → 回调 {@code getAByJSONObject()}（等待中）；</li>
 *   <li>code=202/429 → 回调 {@code getAByJSONObject()}（需重试）；</li>
 *   <li>code=200 → onSuccess(解出的 data)。</li>
 * </ul>
 */
public class ConfigRequest extends ReportRequest implements vs.JdgReportNetty.RequestBodyBuilder {

    public ConfigRequest(JSONObject data, boolean retry, long delay, vs.JdgReportNetty.ReportCallback callback) {
        ConfigOptions options = new ConfigOptions();
        options.requestJson = data;
        options.retryOnFailure = retry;
        options.delaySeconds = delay;
        options.callback = callback;
        options.bodyBuilder = this;
        this.options = options;
    }

    /** 解码加密响应 data（原方法 g）。 */
    private String decodeEncryptDATA(String data) throws Throwable {
        if (((ConfigOptions) this.options).b()) {
            return (TextUtils.isEmpty(data) || TNConstants.EMPTY_JSON_STR.equals(data))
                    ? TNConstants.EMPTY_JSON_STR
                    : new String(bt.CodecUtils.gzipDecompress(gs.JdGuardSdk.encrypt(Base64.decode(data, 2))));
        }
        return data;
    }

    @Override
    public String getAByJSONObject(JSONObject json) throws Throwable {
        return JdgPayloadBuilder.encryptPAYLOAD(json);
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
            JSONObject data = new JSONObject(decodeEncryptDATA(json.optString("data")));
            if (code == 200) {
                if (data.has("launchid")
                        && TextUtils.equals("00000000-0000-0000-0000-000000000000", data.optString("launchid"))
                        && TextUtils.equals("waiting", json.optString("msg", ""))) {
                    callback.a(code, data);
                    return;
                }
                if ("waiting".equals(json.optString("msg", null))) {
                    callback.a(code, data);
                    return;
                }
            }
            if (202 != code && 429 != code) {
                if (200 == json.optInt("code")) {
                    callback.onSuccess(data);
                } else {
                    callback.onFailed(String.format("[Netty] response failed: code(%s) msg(%s)",
                            Integer.valueOf(json.optInt("code")), json.optString("msg")));
                }
                return;
            }
            callback.a(code, data);
        } catch (Throwable error2) {
            callback.onFailed("[Netty] internal error: " + error2.getMessage());
        }
    }
}
