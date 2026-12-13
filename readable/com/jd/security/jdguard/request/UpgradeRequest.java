package com.jd.security.jdguard.request;

import android.text.TextUtils;
import android.util.Base64;
import org.json.JSONObject;

/**
 * 升级请求封装（原混淆类 {@code xs.l}，60 行，extends xs.e，implements vs.a.c）。
 *
 * <p>包装 {@link UpgradeRequestV3}（xs.m）：
 * <ul>
 *   <li>{@link #getAByJSONObject(JSONObject)}：payload 构建（xs.g.b）；</li>
 *   <li>{@link #decryptDATA(String)}：解密响应 data（Base64 → gs.a.b → bt.a.j → String）；</li>
 *   <li>{@link #getFByString(String)}：解析 code：
 *     <ul>
 *       <li>202/429 → callback.a(code, json)；</li>
 *       <li>200 → onSuccess(decrypted)；</li>
 *       <li>其他 → onFailed(code/msg)。</li>
 *     </ul>
 *   </li>
 * </ul>
 */
public class UpgradeRequest extends ReportRequest implements vs.a.c {

    public UpgradeRequest(JSONObject json, boolean retry, long delay, vs.a.d callback) {
        UpgradeRequestV3 request = new UpgradeRequestV3();
        request.payload = json;
        request.retry = retry;
        request.delay = delay;
        request.callback = callback;
        request.encryptor = this;
        this.field73272 = request;
    }

    /** 解密 data（原私有方法 g）。 */
    private String decryptDATA(String data) throws Throwable {
        if (TextUtils.isEmpty(data) || "{}".equals(data)) {
            return "{}";
        }
        return new String(bt.a.j(gs.JdGuardInitializer.getSignature(Base64.decode(data, 2))));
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
        vs.a.d callback = this.field73272.field73276;
        try {
            JSONObject json = new JSONObject(response);
            int code = json.optInt("code");
            JSONObject data = new JSONObject(decryptDATA(json.optString("data")));
            if (code != 202 && code != 429) {
                if (200 == json.optInt("code")) {
                    callback.onSuccess(data);
                } else {
                    callback.onFailed(String.format(
                            "[Netty] response failed: code(%s) msg(%s)",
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
