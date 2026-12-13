package com.jd.stat.security.jma.send;

import com.jd.stat.security.JdStatGlobalContext;

import android.text.TextUtils;
import com.jd.stat.http.JMAHttpManager;
import com.jd.stat.network.NetworkException;
import com.jd.stat.security.jma.JMA;
import com.jdjr.mobilecert.MobileCertConstants;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * JD Stat 业务事件发送器（原混淆类 {@code com.jd.stat.security.jma.send.BusinessEventSender}）。
 *
 * <p>上报路径：
 * <ol>
 *   <li>若 {@code JMAHttpManager.isEnable()} → 走 `bypass(functionId, events)`；</li>
 *   <li>否则走原始 HTTP 请求：`content=URLEncode(payload)`，
 *       请求头 `eid` / `wskey`；</li>
 *   <li>payload 由 {@link EventSenderBase} 构建（appname/appid/jdkey/body）；</li>
 *   <li>响应 code=="0" 视为成功，否则上报 data_parsing_exception；</li>
 *   <li>降级（{@code SendController.B()}）或 CCF 关闭（{@code JdStatEventSender.Q().f()}）时停止。</li>
 * </ol>
 *
 * <p>可读化说明：原字段 field25152、内部类 EventSenderBase/b/AiReportSender/DeviceDynamicInfoSender、方法 EventSenderBase/AiReportSender/e/JdStatEventSender 已语义化。
 */
public class BusinessEventSender extends EventSenderBase {

    /** 待上报事件缓存（原 field25152）。 */
    private static final ArrayList<JSONObject> PENDING_EVENTS = new ArrayList<>();

    /** bypass 请求体（原内部类 send.b$a）：content=URLEncode(payload)。 */
    class BypassRequest extends com.jd.stat.network.c {
        final ArrayList<JSONObject> events;

        BypassRequest(String url, ArrayList<JSONObject> events) {
            super(url);
            this.events = events;
        }

        @Override
        protected String EventSenderBase() {
            try {
                return "content=" + URLEncoder.encode(wrapContent(this.events).getString("content"), "UTF-8");
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.BusinessEventTrackSender", error2);
                return null;
            }
        }
    }

    /** bypass 响应回调（原内部类 send.b$b）。 */
    class BypassResponse extends com.jd.stat.network.f {
        final JSONObject event;
        final com.jd.stat.network.c request;

        BypassResponse(JSONObject event, com.jd.stat.network.c request) {
            this.event = event;
            this.request = request;
        }

        @Override
        public void EventSenderBase(NetworkException exception) {
            com.jd.stat.security.ErrorReportBridge.a("bypass", "network_anomaly", resolveFunctionId(this.event),
                    "" + exception.getErrorCode(), exception.getReportExceptInfo());
            com.jd.stat.network.h.a().a("bypass", this.request, resolveFunctionId(this.event));
        }

        @Override
        public void EventSenderBase(com.jd.stat.network.e response) {
            try {
                JSONObject json = response.a();
                if (json != null && TextUtils.equals("0", json.optString("code"))) {
                    return;
                }
                com.jd.stat.security.ErrorReportBridge.a("bypass", "data_parsing_exception",
                        resolveFunctionId(this.event), "-11004", "response解析后格式异常");
            } catch (Throwable error2) {
                com.jd.stat.security.ErrorReportBridge.a("bypass", "data_parsing_exception",
                        resolveFunctionId(this.event), "-11002", "response解析报错:" + error2.getMessage());
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.BusinessEventTrackSender", error2);
            }
        }
    }

    /** 批量响应回调（原内部类 send.b$d）。 */
    class BatchResponse extends com.jd.stat.network.f {
        final com.jd.stat.network.c request;

        BatchResponse(com.jd.stat.network.c request) {
            this.request = request;
        }

        @Override
        public void EventSenderBase(NetworkException exception) {
            com.jd.stat.security.ErrorReportBridge.a("bypass", "network_anomaly", "sendList",
                    "" + exception.getErrorCode(), exception.getReportExceptInfo());
            com.jd.stat.network.h.a().a("bypass", this.request, "sendList");
        }

        @Override
        public void EventSenderBase(com.jd.stat.network.e response) {
            try {
                JSONObject json = response.a();
                if (json != null && TextUtils.equals("0", json.optString("code"))) {
                    return;
                }
                com.jd.stat.security.ErrorReportBridge.a("bypass", "data_parsing_exception", "sendList",
                        "-11004", "response解析后格式异常");
            } catch (Throwable error2) {
                com.jd.stat.security.ErrorReportBridge.a("bypass", "data_parsing_exception", "sendList",
                        "-11002", "response解析报错:" + error2.getMessage());
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.BusinessEventTrackSender", error2);
            }
        }
    }

    /** 通过 JMAHttpManager 批量上报（原私有方法 AiReportSender(ArrayList)）。 */
    private void bypassBatch(ArrayList<JSONObject> events) {
        try {
            JSONArray array = new JSONArray();
            if (!events.isEmpty()) {
                Iterator<JSONObject> it = events.iterator();
                while (it.hasNext()) {
                    JSONObject event = it.next();
                    if (event != null) {
                        JSONObject item = com.jd.stat.common.utils.EncryptHelper.a(
                                JdStatGlobalContext.ctx, buildEventItem(event, event.optString("eventid")));
                        item.put("functionId", event.optString("eventid"));
                        item.put("sdkversion", "5.8.21");
                        array.put(item);
                    }
                }
            }
            JMAHttpManager.getInstance().bypass("sendList", array);
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.BusinessEventTrackSender",
                    "JMAHttpManager.bypass sendList Exception msg=" + error.getMessage());
        }
    }

    /** 通过 JMAHttpManager 上报单事件（原私有方法 EventSenderBase(ArrayList, JSONObject)）。 */
    private void bypassEvent(ArrayList<JSONObject> events, JSONObject event) {
        try {
            JSONArray array = new JSONArray();
            if (!events.isEmpty()) {
                Iterator<JSONObject> it = events.iterator();
                while (it.hasNext()) {
                    JSONObject item = it.next();
                    if (item != null) {
                        JSONObject payload = com.jd.stat.common.utils.EncryptHelper.a(
                                JdStatGlobalContext.ctx, buildEventItem(item, resolveFunctionId(event)));
                        payload.put("functionId", resolveFunctionId(event));
                        payload.put("sdkversion", "5.8.21");
                        array.put(payload);
                    }
                }
            }
            JMAHttpManager.getInstance().bypass(resolveFunctionId(event), array);
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.BusinessEventTrackSender",
                    "JMAHttpManager.bypass event Exception msg=" + error.getMessage());
        }
    }

    /** 解析 functionId（原私有方法 e(JSONObject)）。 */
    private String resolveFunctionId(JSONObject event) {
        if (TextUtils.isEmpty(EventSenderBase())) {
            return event == null ? "" : event.optString("eventid");
        }
        return EventSenderBase();
    }

    /** 通过 report.d 上报（原私有方法 JdStatEventSender(JSONObject)）。 */
    private void reportByLaunchMerge(JSONObject event) {
        try {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.BusinessEventTrackSender",
                    "bypass bypassLaunchMerge");
            com.jd.stat.report.d.a("bypass", resolveFunctionId(event), event, DeviceDynamicInfoSender(), b());
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.BusinessEventTrackSender",
                    "bypass bypassLaunchMerge error:" + error2.getMessage());
        }
    }

    /** 批量上报（原方法 EventSenderBase(List)）。 */
    public void EventSenderBase(List<JSONObject> list) {
        if (com.jd.stat.security.JdStatGlobalContext.is()) {
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.BusinessEventTrackSender", "is need downgrade.");
            return;
        }
        if (!com.jd.stat.security.JdStatConfigFacade.getInstance().f()) {
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.BusinessEventTrackSender",
                    "ccf stop bypass send.");
            return;
        }
        final ArrayList<JSONObject> events = new ArrayList<>();
        events.addAll(list);
        com.jd.stat.common.utils.JdStatLogger.a("bypass", "BusinessEventTrackSender send List");
        if (JMAHttpManager.getInstance().isEnable()) {
            com.jd.stat.network.b.b().a(new Runnable() {
                @Override
                public void run() {
                    bypassBatch(events);
                }
            });
            return;
        }
        com.jd.stat.network.c request = new BypassRequest(endpoint(), events);
        request.a("eid", JdStatGlobalContext.getEID());
        request.a(MobileCertConstants.WSKEY, JdStatGlobalContext.getWSKEY());
        request.a("BusinessEventTrackSender." + System.currentTimeMillis());
        request.a(new BatchResponse(request));
        request.o();
    }

    /** 单事件上报（原方法 EventSenderBase(JSONObject)）。 */
    @Override
    public void EventSenderBase(final JSONObject event) {
        if (com.jd.stat.security.JdStatGlobalContext.is()) {
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.BusinessEventTrackSender", "is need downgrade.");
            return;
        }
        if (!com.jd.stat.security.JdStatConfigFacade.getInstance().f()) {
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.BusinessEventTrackSender",
                    "ccf stop bypass send.");
            return;
        }
        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.BusinessEventTrackSender", "eventJson:", event);
        PENDING_EVENTS.add(event);
        if (PENDING_EVENTS.size() >= 1) {
            final ArrayList<JSONObject> events = new ArrayList<>();
            events.addAll(PENDING_EVENTS);
            PENDING_EVENTS.clear();
            com.jd.stat.common.utils.JdStatLogger.a("bypass",
                    "BusinessEventTrackSender send eventid=" + resolveFunctionId(event));
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.BusinessEventTrackSender",
                    "bypass before check isCanTrigger=" + JMA.isCanTrigger());
            com.jd.stat.report.d.a();
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.BusinessEventTrackSender",
                    "bypass isCanTrigger=" + JMA.isCanTrigger()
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
            if (JMAHttpManager.getInstance().isEnable()) {
                com.jd.stat.network.b.b().a(new Runnable() {
                    @Override
                    public void run() {
                        bypassEvent(events, event);
                    }
                });
                return;
            }
            com.jd.stat.network.c request = new BypassRequest(endpoint(), events);
            request.a("eid", JdStatGlobalContext.getEID());
            request.a(MobileCertConstants.WSKEY, JdStatGlobalContext.getWSKEY());
            request.a("BusinessEventTrackSender." + System.currentTimeMillis());
            request.a(new BypassResponse(event, request));
            request.o();
        }
    }

    /** 上报端点（原方法 JdStatEndpoints.b() 的等价逻辑）。 */
    private static String endpoint() {
        return JdStatEndpoints.b();
    }

    /** 上报队列（原接口 JdStatEventSender 的方法 EventSenderBase(JSONObject) 语义化别名）。 */
    public void send(JSONObject event) {
        EventSenderBase(event);
    }
}
