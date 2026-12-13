package com.jd.security.jdguard.request;

import com.jingdong.app.mall.bundle.livelink.rtclm.report.LinkDataReportManager;
import org.json.JSONObject;

/**
 * v5 上报请求体（原混淆类 {@code xs.i}，28 行，extends xs.f）。
 *
 * <p>路径 `api/v1/jdguard/report`，网关 `https://waapdg.jd.com/`：
 * <ul>
 *   <li>{@link #b(JSONObject,vs.a.b)}：payload 构建后追加
 *       field 12="v5"、16=os.a.l0()；老版（!ts.c.d()）→ field 12="v1"；</li>
 *   <li>{@link #getA()}：用 xs.g 加密后作为请求体。</li>
 * </ul>
 */
class V5ReportRequest extends RequestOptions {

    V5ReportRequest() {
        this.path = "api/v1/jdguard/report";
        this.baseUrl = "https://waapdg.jd.com/";
    }

    /** 构建 v5 payload（原静态方法 b）。 */
    static JSONObject b(JSONObject json, vs.a.b registry) throws Throwable {
        JSONObject payload = JdgPayloadBuilder.getPAYLOAD(json, registry);
        payload.put("12", "v5");
        payload.put("16", os.EvaEngineContext.l0());
        if (!ts.c.d()) {
            payload.put("12", LinkDataReportManager.ANCHOR_VERSION_V1);
        }
        return payload;
    }

    @Override
    public String getA() throws Throwable {
        return this.encryptor.a(b(this.payload, this.registry));
    }
}
