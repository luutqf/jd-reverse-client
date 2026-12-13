package com.jd.stat.security.jma.send;

import android.text.TextUtils;
import com.jd.stat.http.JMAHttpManager;
import com.jd.stat.network.NetworkException;
import com.jd.stat.security.jma.JMA;
import com.jd.taronative.utils.TNConstants;
import com.jdjr.mobilecert.MobileCertConstants;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * JD Stat 固定信息发送器（原混淆类 {@code com.jd.stat.security.jma.send.DeviceFixInfoSender}，functionId=fixedinfo）。
 *
 * <p>上报「固定信息」：
 * <ul>
 *   <li>payload：feature.h 采集字段（BusinessEventSender/AiReportSender/EventSenderBase 三组）+ 公共字段；</li>
 *   <li>路径：JMAHttpManager.bypassinfo 或 HTTP content=URLEncode；</li>
 *   <li>响应回写软指纹与 ccfoffline；</li>
 *   <li>bypassLaunchMerge 时走 report.b.a("bypassinfo","fixedinfo",...)。</li>
 * </ul>
 */
public class DeviceFixInfoSender extends EventSenderBase {

    /** HTTP 请求（原内部类 send.e$a）。 */
    class FixRequest extends com.jd.stat.network.c {
        FixRequest(String url) {
            super(url);
        }

        @Override
        protected String EventSenderBase() {
            try {
                return "content=" + URLEncoder.encode(buildFixPayload().getString("content"), "UTF-8");
            } catch (Exception error) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.DeviceFixInfoSender", error.getMessage());
                return null;
            }
        }

        @Override
        protected Map<String, String> BusinessEventSender() {
            return new HashMap<>();
        }
    }

    /** HTTP 响应（原内部类 send.e$b）。 */
    class FixResponse extends com.jd.stat.network.f {
        final com.jd.stat.network.c request;

        FixResponse(com.jd.stat.network.c request) {
            this.request = request;
        }

        @Override
        public void EventSenderBase(NetworkException exception) {
            com.jd.stat.security.ErrorReportBridge.a("bypassinfo", "network_anomaly", "fixedinfo",
                    "" + exception.getErrorCode(), exception.getReportExceptInfo());
            com.jd.stat.network.h.a().a("bypassinfo", this.request, "fixedinfo");
            SendController.a(BusinessEventSender());
        }

        @Override
        public void EventSenderBase(com.jd.stat.network.e response) {
            try {
                JSONObject json = response.a();
                Object softKey = json.get("whwswswws");
                if (!(softKey instanceof String) || TNConstants.NULL_VALUE.equals(softKey)
                        || "undefined".equals(softKey)) {
                    com.jd.stat.security.ErrorReportBridge.a("bypassinfo", "data_parsing_exception",
                            "fixedinfo", "-11004", "response解析后格式异常");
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
                        "fixedinfo", "-11002", "response解析报错:" + error2.getMessage());
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.DeviceFixInfoSender", error2);
            }
        }
    }

    /** 通过 JMAHttpManager 上报（原方法 SendController()）。 */
    private void bypassFix() {
        try {
            long start = System.currentTimeMillis();
            JSONObject fields = new JSONObject();
            if (com.jd.stat.security.JdStatConfigFacade.getInstance().H0()) {
                com.jd.stat.report.b.a(fields, DeviceDynamicInfoSender(), BusinessEventSender());
                com.jd.stat.report.b.a(fields);
            } else {
                com.jd.stat.common.utils.JsonStringUtils.getJSONARRAYSTRING(fields,
                        com.jd.stat.security.jma.feature.FeatureManager.b(BusinessEventSender(), DeviceDynamicInfoSender()),
                        com.jd.stat.security.jma.feature.FeatureManager.c(BusinessEventSender(), DeviceDynamicInfoSender()),
                        com.jd.stat.security.jma.feature.FeatureManager.a());
                AiReportSender(fields);
                com.jd.stat.security.jma.feature.FeatureManager.b(fields);
                long cost = System.currentTimeMillis() - start;
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.DeviceFixInfoSender",
                        "DeviceFixInfoSender collectCost=" + cost + "ms");
                com.jd.stat.security.ErrorReportBridge.a("jma_cost_collect_fields", "", "fix", "",
                        "total_cost", Long.valueOf(cost), "fix_collect_cost", Long.valueOf(cost));
            }
            JMAHttpManager.getInstance().bypassinfo("fixedinfo", fields, BusinessEventSender());
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.DeviceFixInfoSender",
                    "JMAHttpManager.fixedinfo Exception msg=" + error.getMessage());
        }
    }

    /** 构建完整 payload（原方法 e()）。 */
    private JSONObject buildFixPayload() throws JSONException {
        JSONObject fields = new JSONObject();
        if (com.jd.stat.security.JdStatConfigFacade.getInstance().H0()) {
            com.jd.stat.report.b.a(fields, DeviceDynamicInfoSender(), BusinessEventSender());
            com.jd.stat.report.b.a(fields);
        } else {
            com.jd.stat.common.utils.JsonStringUtils.getJSONARRAYSTRING(fields,
                    com.jd.stat.security.jma.feature.FeatureManager.b(BusinessEventSender(), DeviceDynamicInfoSender()),
                    com.jd.stat.security.jma.feature.FeatureManager.c(BusinessEventSender(), DeviceDynamicInfoSender()),
                    com.jd.stat.security.jma.feature.FeatureManager.a());
            AiReportSender(fields);
            com.jd.stat.security.jma.feature.FeatureManager.b(fields);
        }
        JSONObject body = com.jd.stat.common.utils.EncryptHelper.a(JdStatGlobalContext.ctx, fields);
        body.put("functionId", "fixedinfo");
        body.put("sdkversion", "5.8.21");
        JSONObject payload = new JSONObject();
        payload.put("appname", com.jd.stat.common.AppInfoUtils.n(JdStatGlobalContext.ctx));
        payload.put("jdkey", com.jd.stat.common.UniqueIdManager.getAByString());
        payload.put("whwswswws", AiReportSender());
        payload.put("body", body);
        payload.put("appid", JdStatGlobalContext.c());
        payload.put("client", "android");
        payload.put("sdkversion", "5.8.21");
        payload.put("clientversion", com.jd.stat.common.AppInfoUtils.j(JdStatGlobalContext.ctx));
        JSONObject wrapper = new JSONObject();
        wrapper.put("content", payload);
        return wrapper;
    }

    /** bypassLaunchMerge 上报（原方法 JdStatEventSender()）。 */
    private void reportByLaunchMerge() {
        try {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.DeviceFixInfoSender",
                    "fix bypassLaunchMerge");
            JSONObject fields = new JSONObject();
            if (!com.jd.stat.security.JdStatConfigFacade.getInstance().J().isEmpty()) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.DeviceFixInfoSender",
                        "fix getFixLaunchKeysList size=" + com.jd.stat.security.JdStatConfigFacade.getInstance().J().size());
                com.jd.stat.report.b.a(fields, com.jd.stat.security.JdStatConfigFacade.getInstance().J(), DeviceDynamicInfoSender(), BusinessEventSender());
            }
            com.jd.stat.report.d.a("bypassinfo", "fixedinfo", fields, DeviceDynamicInfoSender(), BusinessEventSender());
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.DeviceFixInfoSender",
                    "fix bypassLaunchMerge error:" + error2.getMessage());
        }
    }

    /** 上报（原方法 EventSenderBase(JSONObject)）。 */
    @Override
    public void EventSenderBase(JSONObject event) {
        if (!com.jd.stat.security.JdStatConfigFacade.getInstance().v()) {
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.DeviceFixInfoSender",
                    "ccf stop fix send.");
            return;
        }
        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.DeviceFixInfoSender",
                "fix before check isCanTrigger=" + JMA.isCanTrigger());
        com.jd.stat.report.d.a();
        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.DeviceFixInfoSender",
                "fix isCanTrigger=" + JMA.isCanTrigger()
                        + " bypassLaunchMerge=" + com.jd.stat.security.BypassLaunchConfig.b());
        if ("0".equals(com.jd.stat.report.d.d()) && !JMA.isCanTrigger()
                && com.jd.stat.security.BypassLaunchConfig.d() && com.jd.stat.security.BypassLaunchConfig.b()
                && JdStatGlobalContext.j() != null) {
            com.jd.stat.network.b.b().a(new Runnable() {
                @Override
                public void run() {
                    reportByLaunchMerge();
                }
            });
            return;
        }
        if (JMAHttpManager.getInstance().isEnable()) {
            com.jd.stat.network.b.b().a(new Runnable() {
                @Override
                public void run() {
                    bypassFix();
                }
            });
            return;
        }
        FixRequest request = new FixRequest(JdStatEndpoints.a());
        request.a(new FixResponse(request));
        request.a("eid", JdStatGlobalContext.getEID());
        request.a(MobileCertConstants.WSKEY, JdStatGlobalContext.getWSKEY());
        request.a("DeviceFixInfoSender." + System.currentTimeMillis());
        request.o();
    }
}
