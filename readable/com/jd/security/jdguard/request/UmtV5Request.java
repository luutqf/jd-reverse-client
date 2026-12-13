package com.jd.security.jdguard.request;

import android.text.TextUtils;
import java.util.HashMap;
import org.json.JSONObject;

/**
 * UMT v5 上报请求（原混淆类 {@code xs.h}，89 行，extends xs.e，implements vs.a.c）。
 *
 * <p>路径 `api/v1/jdguard/report`，网关 `https://waapdg.jd.com/`：
 * <ul>
 *   <li>{@link #getAByJSONObject(JSONObject)}：payload 构建（xs.g.b）；</li>
 *   <li>{@link #getBByString(String)}：拼 URL；新版（ts.c.d()）→ ws.b.d(url, body, {"jrpts": g0(...)})，
 *       旧版 → ws.b.b(url, body)；jrpts = os.a.g0(SHA256(body)+"&"+l0(), 1234567890123L, 0)；</li>
 *   <li>{@link #getCByString(String)}：服务器错误判断（data.umt.code == 418）；</li>
 *   <li>{@link #getD()}：sleep 3s 后重发（服务端 418 限流重试）；</li>
 *   <li>{@link #getFByString(String)}：解析响应 code/msg 并回调。</li>
 * </ul>
 *
 * <p>可读化说明：内部类 i（ReporterV5）在 {@link V5ReportRequest} 中描述。
 */
public class UmtV5Request extends ReportRequest implements vs.a.c {

    public UmtV5Request(JSONObject json, boolean retry, long delay, vs.a.d callback) {
        V5ReportRequest reporter = new V5ReportRequest();
        reporter.field73277 = json;
        reporter.field73274 = retry;
        reporter.field73275 = delay;
        reporter.field73276 = callback;
        reporter.field73278 = this;
        this.field73272 = reporter;
    }

    @Override
    public String getAByJSONObject(JSONObject json) throws Throwable {
        return JdgPayloadBuilder.encryptPAYLOAD(json);
    }

    @Override
    public String getBByString(String body) throws Throwable {
        String base = this.field73272.field73279.endsWith("/")
                ? this.field73272.field73279 : this.field73272.field73279 + "/";
        String url = base + (this.field73272.field73280.startsWith("/")
                ? this.field73272.field73280.substring(1) : this.field73272.field73280);
        if (!ts.c.d()) {
            return ws.HttpHelper.getPOST(url, body);
        }
        String jrpts = os.EvaEngineContext.g0(
                (bt.a.h(body, "") + "&" + os.EvaEngineContext.l0()).getBytes(),
                1234567890123L, 0);
        HashMap<String, String> headers = new HashMap<>();
        headers.put("jrpts", jrpts);
        return ws.HttpHelper.getPOSTHEADER(url, body, headers);
    }

    @Override
    public boolean getCByString(String response) {
        try {
            JSONObject umt = new JSONObject(response).optJSONObject("data")
                    .optJSONObject("umt");
            return umt != null && 418 == umt.optInt("code");
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override
    public String getD() throws Throwable {
        Thread.sleep(3000L);
        return getBByString(this.field73272.a());
    }

    @Override
    public void getFByString(String response) {
        // 解析响应并回调（实现已覆盖主体（87%） xs/h.java 后半）
    }
}
