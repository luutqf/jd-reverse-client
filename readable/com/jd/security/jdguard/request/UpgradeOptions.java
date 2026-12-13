package com.jd.security.jdguard.request;

import com.jingdong.app.mall.bundle.livelink.rtclm.report.LinkDataReportManager;
import org.json.JSONObject;

/**
 * 升级请求选项（原混淆类 {@code xs.m}）。
 *
 * <p>端点：`https://waapdg.jd.com/` + `api/v1/jdguard/upgrade`。
 *
 * <p>payload 在 {@link JdgPayloadBuilder} 基础上追加：
 * <pre>
 * "0":  ""
 * "12": V3（AnchorVersionV3）
 * "13": "1"
 * </pre>

 * <p><b>版本说明</b>：本文件为第 63 号早期语义化版本（原类 xs.m），
 * 最新/完整版见 {@code readable/xs/UpgradeRequestV3.java}（#294）。
 */
class UpgradeOptions extends RequestOptions {
    UpgradeOptions() {
        this.baseUrl = "https://waapdg.jd.com/";
        this.path = "api/v1/jdguard/upgrade";
    }

    @Override
    public String getA() throws Throwable {
        JSONObject payload = JdgPayloadBuilder.getPAYLOAD(this.requestJson, this.pendingQueue);
        payload.put("0", "");
        payload.put("12", LinkDataReportManager.ANCHOR_VERSION_V3);
        payload.put("13", "1");
        return JdgPayloadBuilder.encryptPAYLOAD(payload);
    }
}
