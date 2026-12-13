package com.jd.stat.security.jma.send;

import android.text.TextUtils;
import com.jd.stat.http.JMAHttpManager;
import com.jd.stat.network.NetworkException;
import com.jd.stat.security.jma.JMA;
import com.jd.taronative.utils.TNConstants;
import com.jdjr.mobilecert.MobileCertConstants;
import com.jingdong.jdsdk.mta.JDMtaUtils;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * JD Stat 动态信息发送器（原混淆类 {@code com.jd.stat.security.jma.send.DeviceDynamicInfoSender}，functionId=alterationinfo）。
 *
 * <p>上报「变更信息」：
 * <ul>
 *   <li>payload：经度/纬度 + 采集字段（feature.h）+ 公共字段；</li>
 *   <li>路径：JMAHttpManager.bypassinfo 或 HTTP `content=URLEncode`；</li>
 *   <li>响应会回写 `whwswswws` 软指纹与 `ccfoffline`；</li>
 *   <li>开启 `bypassLaunchMerge` 时走 `report.d.a("bypassinfo","alterationinfo",...)`。</li>
 * </ul>
 *
 * <p>可读化说明：原内部类 EventSenderBase/BusinessEventSender、方法 e/JdStatEventSender/SendController 已语义化。
 */
public class DeviceDynamicInfoSender extends EventSenderBase {

    /** HTTP 请求（原内部类 send.d$a）。 */
    class AlterRequest extends com.jd.stat.network.c {
        final JSONObject event;

        AlterRequest(String url, JSONObject event) {
            super(url);
            this.event = event;
        }

        @Override
        protected String EventSenderBase() {
            try {
                return "content=" + URLEncoder.encode(buildAlterPayload(this.event).getString("content"), "UTF-8");
            } catch (Exception error) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.DeviceDynamicInfoSender", error.getMessage());
                return null;
            }
        }

        @Override
        protected Map<String, String> BusinessEventSender() {
            return new HashMap<>();
        }
    }

    /** HTTP 响应（原内部类 send.d$b）。 */
    class AlterResponse extends com.jd.stat.network.f {
        final com.jd.stat.network.c request;

        AlterResponse(com.jd.stat.network.c request) {
            this.request = request;
        }

        @Override
        public void EventSenderBase(NetworkException exception) {
            try {
                com.jd.stat.security.ErrorReportBridge.a("bypassinfo", "network_anomaly", "alterationinfo",
                        "" + exception.getErrorCode(), exception.getReportExceptInfo());
                com.jd.stat.network.h.a().a("bypassinfo", this.request, "alterationinfo");
                if (com.jd.stat.common.utils.JdStatLogger.field24591) {
                    com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.DeviceDynamicInfoSender",
                            exception.getReportExceptInfo());
                }
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.DeviceDynamicInfoSender", error2);
            }
        }

        @Override
        public void EventSenderBase(com.jd.stat.network.e response) {
            try {
                JSONObject json = response.a();
                Object softKey = json.get("whwswswws");
                if (!(softKey instanceof String) || TNConstants.NULL_VALUE.equals(softKey)
                        || "undefined".equals(softKey)) {
                    com.jd.stat.security.ErrorReportBridge.a("bypassinfo", "data_parsing_exception",
                            "alterationinfo", "-11004", "response解析后格式异常");
                } else {
                    String value = (String) softKey;
                    if (!TextUtils.isEmpty(value)) {
                        com.jd.stat.security.SecuritySoftKeyGetter.b(JdStatGlobalContext.ctx).a(value);
                    }
                }
                if (com.jd.stat.security.BypassLaunchConfig.d()) {
                    return;
                }
                com.jd.stat.security.SdkRemoteConfig.c().c(json.optString("ccfoffline", "0"));
            } catch (Throwable error2) {
                com.jd.stat.security.ErrorReportBridge.a("bypassinfo", "data_parsing_exception",
                        "alterationinfo", "-11002", "response解析报错:" + error2.getMessage());
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.DeviceDynamicInfoSender", error2);
            }
        }
    }

    /** 通过 JMAHttpManager 上报（原方法 SendController(JSONObject)）。 */
    private void bypassAlter(JSONObject event) {
        try {
            long start = System.currentTimeMillis();
            JSONObject fields = new JSONObject();
            fields.put(JDMtaUtils.LON, event.optString(JDMtaUtils.LON, "0.0"));
            fields.put("lat", event.optString("lat", "0.0"));
            if (com.jd.stat.security.JdStatConfigFacade.getInstance().H0()) {
                com.jd.stat.report.a.a(fields, d(), BusinessEventSender());
                com.jd.stat.report.a.a(fields);
            } else {
                com.jd.stat.common.utils.JsonStringUtils.getJSONARRAYSTRING(fields,
                        com.jd.stat.security.jma.feature.FeatureManager.a(),
                        com.jd.stat.security.jma.feature.FeatureManager.a(BusinessEventSender(), d()));
                AiReportSender(fields);
                com.jd.stat.security.jma.feature.FeatureManager.a(fields);
                long cost = System.currentTimeMillis() - start;
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.DeviceDynamicInfoSender",
                        "DeviceDynamicInfoSender collectCost=" + cost + "ms");
                com.jd.stat.security.ErrorReportBridge.a("jma_cost_collect_fields", "", "alter", "",
                        "total_cost", Long.valueOf(cost), "alter_collect_cost", Long.valueOf(cost));
            }
            JMAHttpManager.getInstance().bypassinfo("alterationinfo", fields, BusinessEventSender());
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.DeviceDynamicInfoSender",
                    "JMAHttpManager.alterationinfo Exception msg=" + error.getMessage());
        }
    }

    /** 构建完整 payload（原方法 e(JSONObject)）。 */
    private JSONObject buildAlterPayload(JSONObject event) throws JSONException {
        JSONObject fields = new JSONObject();
        fields.put(JDMtaUtils.LON, event.optString(JDMtaUtils.LON, "0.0"));
        fields.put("lat", event.optString("lat", "0.0"));
        if (com.jd.stat.security.JdStatConfigFacade.getInstance().H0()) {
            com.jd.stat.report.a.a(fields, d(), BusinessEventSender());
            com.jd.stat.report.a.a(fields);
        } else {
            com.jd.stat.common.utils.JsonStringUtils.getJSONARRAYSTRING(fields,
                    com.jd.stat.security.jma.feature.FeatureManager.a(),
                    com.jd.stat.security.jma.feature.FeatureManager.a(BusinessEventSender(), d()));
            AiReportSender(fields);
            com.jd.stat.security.jma.feature.FeatureManager.a(fields);
        }
        JSONObject body = com.jd.stat.common.utils.EncryptHelper.a(JdStatGlobalContext.ctx, fields);
        body.put("functionId", "alterationinfo");
        body.put("sdkversion", "5.8.21");
        JSONObject payload = new JSONObject();
        payload.put("appname", com.jd.stat.common.AppInfoUtils.n(JdStatGlobalContext.ctx));
        payload.put("jdkey", com.jd.stat.common.UniqueIdManager.getAByString());
        payload.put("appid", JdStatGlobalContext.c());
        payload.put("client", "android");
        payload.put("whwswswws", AiReportSender());
        payload.put("body", body);
        payload.put("sdkversion", "5.8.21");
        payload.put("clientversion", com.jd.stat.common.AppInfoUtils.j(JdStatGlobalContext.ctx));
        JSONObject wrapper = new JSONObject();
        wrapper.put("content", payload);
        return wrapper;
    }

    /** bypassLaunchMerge 上报（原方法 JdStatEventSender(JSONObject)）。 */
    private void reportByLaunchMerge(JSONObject event) {
        try {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.DeviceDynamicInfoSender",
                    "alter bypassLaunchMerge");
            JSONObject fields = new JSONObject();
            fields.put(JDMtaUtils.LON, event.optString(JDMtaUtils.LON, "0.0"));
            fields.put("lat", event.optString("lat", "0.0"));
            if (!com.jd.stat.security.JdStatConfigFacade.getInstance().z().isEmpty()) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.DeviceDynamicInfoSender",
                        "alter getAlterLaunchKeysList size=" + com.jd.stat.security.JdStatConfigFacade.getInstance().z().size());
                com.jd.stat.report.a.a(fields, com.jd.stat.security.JdStatConfigFacade.getInstance().z(), d(), BusinessEventSender());
            }
            com.jd.stat.report.d.a("bypassinfo", "alterationinfo", fields, d(), BusinessEventSender());
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.DeviceDynamicInfoSender",
                    "alter bypassLaunchMerge error:" + error2.getMessage());
        }
    }

    /** 上报（原方法 EventSenderBase(JSONObject)）。 */
    @Override
    public void EventSenderBase(final JSONObject event) {
        if (com.jd.stat.security.JdStatGlobalContext.is()) {
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.DeviceDynamicInfoSender",
                    "alter need downgrade!");
            return;
        }
        if (!com.jd.stat.security.JdStatConfigFacade.getInstance().c()) {
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.DeviceDynamicInfoSender",
                    "ccf stop alter send.");
            return;
        }
        com.jd.stat.security.BypassLaunchConfig.load();
        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.DeviceDynamicInfoSender",
                "alter before check isCanTrigger=" + JMA.isCanTrigger());
        com.jd.stat.report.d.a();
        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.DeviceDynamicInfoSender",
                "alter isCanTrigger=" + JMA.isCanTrigger()
                        + "  bypassLaunchMerge=" + com.jd.stat.security.BypassLaunchConfig.b());
        if ("0".equals(com.jd.stat.report.d.d()) && !JMA.isCanTrigger()
                && com.jd.stat.security.BypassLaunchConfig.d() && com.jd.stat.security.BypassLaunchConfig.b()
                && JdStatGlobalContext.j() != null) {
            com.jd.stat.network.b.b().a(new Runnable() {
                @Override
                public void run() {
                    reportByLaunchMerge(event);
                }
            });
            return;
        }
        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.DeviceDynamicInfoSender",
                "start send alter request.");
        if (JMAHttpManager.getInstance().isEnable()) {
            com.jd.stat.network.b.b().a(new Runnable() {
                @Override
                public void run() {
                    bypassAlter(event);
                }
            });
            return;
        }
        AlterRequest request = new AlterRequest(JdStatEndpoints.a(), event);
        request.a(new AlterResponse(request));
        request.a("eid", JdStatGlobalContext.getEID());
        request.a(MobileCertConstants.WSKEY, JdStatGlobalContext.getWSKEY());
        request.a("DeviceDynamicInfoSender." + System.currentTimeMillis());
        request.o();
    }
}
