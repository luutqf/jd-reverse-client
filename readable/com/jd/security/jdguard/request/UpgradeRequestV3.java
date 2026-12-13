package com.jd.security.jdguard.request;

import com.jingdong.app.mall.bundle.livelink.rtclm.report.LinkDataReportManager;
import org.json.JSONObject;

/**
 * v3 升级请求体（原混淆类 {@code xs.m}，25 行，extends xs.f）。
 *
 * <p>路径 `api/v1/jdguard/upgrade`，网关 `https://waapdg.jd.com/`：
 * <ul>
 *   <li>{@link #b(JSONObject,vs.a.b)}：payload 构建后追加
 *       field 0=""、12="v3"(LinkDataReportManager.ANCHOR_VERSION_V3)、13="1"；</li>
 *   <li>{@link #getA()}：xs.g 加密后作为请求体。</li>
 * </ul>
 */
class UpgradeRequestV3 extends RequestOptions {

    UpgradeRequestV3() {
        this.path = "api/v1/jdguard/upgrade";
        this.baseUrl = "https://waapdg.jd.com/";
    }

    /** 构建 v3 payload（原静态方法 b）。 */
    static JSONObject b(JSONObject json, vs.a.b registry) throws Throwable {
        JSONObject payload = JdgPayloadBuilder.getPAYLOAD(json, registry);
        payload.put("0", "");
        payload.put("12", LinkDataReportManager.ANCHOR_VERSION_V3);
        payload.put("13", "1");
        return payload;
    }

    @Override
    public String getA() throws Throwable {
        return this.encryptor.a(b(this.payload, this.registry));
    }
}
