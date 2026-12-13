package com.jd.security.jdguard.request;

import android.text.TextUtils;
import com.jingdong.app.mall.bundle.livelink.rtclm.report.LinkDataReportManager;
import org.json.JSONObject;

/**
 * JDG 配置请求选项（原混淆类 {@code xs.d}，继承 {@link RequestOptions}）。
 *
 * <p>端点：`https://waapdg.jd.com/` + `api/v1/jdguard/config`；
 * body 由 {@link #c(JSONObject, vs.JdgReportNetty.PendingQueue)}（原 c）构建：
 * 在 {@code xs.g.a} 基础上补 12/13 字段（锚点版本 v1/v3），
 * 用于上报队列快照 {@code vs.a.b}。
 */
class ConfigOptions extends RequestOptions {

    /** 是否使用 v1 锚点（原字段 field73271）。 */
    private boolean useV1Anchor = true;

    ConfigOptions() {
        this.path = "api/v1/jdguard/config";
        this.baseUrl = "https://waapdg.jd.com/";
    }

    /** 构建 payload（原静态方法 c）。 */
    static JSONObject c(JSONObject json, vs.JdgReportNetty.PendingQueue queue) throws Throwable {
        JSONObject payload = JdgPayloadBuilder.getPAYLOAD(json, queue);
        if (os.JdGuardManager.switchState()) {
            payload.put("12", LinkDataReportManager.ANCHOR_VERSION_V1);
            payload.put("13", "");
        } else {
            payload.put("0", "");
            payload.put("12", LinkDataReportManager.ANCHOR_VERSION_V3);
            payload.put("13", "1");
        }
        return payload;
    }

    @Override
    public String getA() throws Throwable {
        JSONObject payload = c(this.requestJson, this.pendingQueue);
        try {
            this.useV1Anchor = TextUtils.equals(LinkDataReportManager.ANCHOR_VERSION_V3,
                    payload.optString("12", ""));
        } catch (Throwable unused) {
        }
        return this.bodyBuilder.a(payload);
    }

    /** 是否 v1 锚点（原方法 b）。 */
    public boolean isV1() {
        return this.useV1Anchor;
    }
}
