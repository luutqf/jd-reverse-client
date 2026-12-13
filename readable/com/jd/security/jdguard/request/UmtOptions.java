package com.jd.security.jdguard.request;

import com.jingdong.app.mall.bundle.livelink.rtclm.report.LinkDataReportManager;
import org.json.JSONObject;

/**
 * UMT 请求选项（原混淆类 {@code xs.i}）。
 *
 * <p>端点：`https://waapdg.jd.com/` + `api/v1/jdguard/report`。
 *
 * <p>payload 在 {@link JdgPayloadBuilder} 基础上追加：
 * <pre>
 * "12": "v5"          锚点版本
 * "16": os.a.l0()     场景值
 * </pre>
 * 若 Umid 未启用（ts.c.d() == false）则 "12" 回退为 V1。

 * <p><b>版本说明</b>：本文件为第 59 号早期语义化版本（原类 xs.i），
 * 最新/完整版见 {@code readable/xs/V5ReportRequest.java}（#291）。
 */
class UmtOptions extends ConfigOptions {
    UmtOptions() {
        this.baseUrl = "https://waapdg.jd.com/";
        this.path = "api/v1/jdguard/report";
    }

    @Override
    public String getA() throws Throwable {
        JSONObject payload = JdgPayloadBuilder.getPAYLOAD(this.requestJson, this.pendingQueue);
        payload.put("12", "v5");
        payload.put("16", os.JdGuardManager.l0());
        if (!ts.UmidManager.isEnabled()) {
            payload.put("12", LinkDataReportManager.ANCHOR_VERSION_V1);
        }
        return JdgPayloadBuilder.encryptPAYLOAD(payload);
    }
}
