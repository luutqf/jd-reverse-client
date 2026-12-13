package com.jd.stat.security.jma.send;

import com.jd.stat.security.JdStatGlobalContext;

import android.text.TextUtils;
import com.jd.stat.common.callback.DataCallback;
import java.util.List;
import org.json.JSONObject;

/**
 * JD Stat 上报调度门面（原混淆类 {@code com.jd.stat.security.jma.send.SendManager}）。
 *
 * <p>按事件类型分派到不同发送器：
 * <ul>
 *   <li>{@code SEND_BUSINESS}（js.b）：业务事件；</li>
 *   <li>{@code SEND_RULE_DEFAULT}（js.d）：规则事件（默认）；</li>
 *   <li>{@code SEND_RULE_OTHER}（js.e）：规则事件（带 str/str2）；</li>
 *   <li>{@code js.c}：单次 endAiReport。</li>
 * </ul>
 *
 * <p>降级（{@code SendController.B()}）时停止上报。
 */
public class SendManager {

    /** 业务事件发送器（原 field25175，类 BusinessEventSender）。 */
    static final BusinessEventSender SEND_BUSINESS = new BusinessEventSender();

    /** 规则事件发送器（默认）（原 field25176，类 DeviceDynamicInfoSender）。 */
    static final DeviceDynamicInfoSender SEND_RULE_DEFAULT = new DeviceDynamicInfoSender();

    /** 规则事件发送器（其他）（原 field25177，类 DeviceFixInfoSender）。 */
    static final DeviceFixInfoSender SEND_RULE_OTHER = new DeviceFixInfoSender();

    /** endAiReport 单次上报（原私有静态方法 EventSenderBase(String,String,JSONObject,DataCallback)）。 */
    private static void reportEndAi(String text2, String text22, JSONObject json,
                                    DataCallback<Integer, Throwable> callback) {
        AiReportSender reporter = new AiReportSender();
        reporter.a(text2);
        reporter.e(text22);
        reporter.d("endAiReport");
        reporter.a(false);
        reporter.a(text2, json, callback);
    }

    /** 单次上报（原方法 AiReportSender）。 */
    public static void AiReportSender(JSONObject json) {
        if (DeviceFixInfoSender.g()) {
            SEND_RULE_OTHER.a(json);
        }
    }

    /** 批量业务事件上报（原方法 EventSenderBase(List)）。 */
    public static void EventSenderBase(List<JSONObject> events) {
        if (com.jd.stat.security.JdStatGlobalContext.is()) {
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SendManager",
                    "downgrade logic stop reportBusinessTrackEvent(events)");
        } else {
            SEND_BUSINESS.a(events);
        }
    }

    /** 单业务事件上报（原方法 BusinessEventSender(JSONObject)）。 */
    public static void BusinessEventSender(JSONObject json) {
        if (DeviceDynamicInfoSender.f()) {
            SEND_RULE_DEFAULT.a(json);
        }
    }

    /** 业务事件上报（原方法 EventSenderBase(JSONObject)）。 */
    public static void EventSenderBase(JSONObject json) {
        if (com.jd.stat.security.JdStatGlobalContext.is()) {
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SendManager",
                    "downgrade logic stop reportBusinessTrackEvent");
        } else {
            SEND_BUSINESS.a(json);
        }
    }

    /** 规则事件上报（带 str/str2）（原方法 BusinessEventSender(JSONObject,String,String)）。 */
    public static void BusinessEventSender(JSONObject json, String text2, String text22) {
        if (TextUtils.isEmpty(text2) && TextUtils.isEmpty(text22)) {
            AiReportSender(json);
        } else if (DeviceFixInfoSender.b(text2, text22)) {
            DeviceFixInfoSender sender = new DeviceFixInfoSender();
            sender.b(text2);
            sender.c(text22);
            sender.a(json);
        }
    }

    /** 业务事件上报（带 eventId）（原方法 EventSenderBase(JSONObject,String)）。 */
    public static void EventSenderBase(JSONObject json, String eventId) {
        if (TextUtils.isEmpty(eventId)) {
            EventSenderBase(json);
        } else {
            if (com.jd.stat.security.JdStatGlobalContext.is()) {
                com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SendManager",
                        "downgrade logic stop reportBusinessTrackEvent");
                return;
            }
            BusinessEventSender sender = new BusinessEventSender();
            sender.a(eventId);
            sender.a(json);
        }
    }

    /** 规则事件上报（带 str/str2）（原方法 EventSenderBase(JSONObject,String,String)）。 */
    public static void EventSenderBase(JSONObject json, String text2, String text22) {
        if (TextUtils.isEmpty(text2) && TextUtils.isEmpty(text22)) {
            BusinessEventSender(json);
        } else if (DeviceDynamicInfoSender.a(text2, text22)) {
            DeviceDynamicInfoSender sender = new DeviceDynamicInfoSender();
            sender.b(text2);
            sender.c(text22);
            sender.a(json);
        }
    }

    /** 规则事件上报（带回调）（原方法 EventSenderBase(JSONObject,String,String,DataCallback)）。 */
    public static void EventSenderBase(final JSONObject json, final String text2, final String text22,
                         final DataCallback<Integer, Throwable> callback) {
        if (!com.jd.stat.security.JdStatGlobalContext.is()) {
            com.jd.stat.network.b.b().a(new Runnable() {
                @Override
                public void run() {
                    reportEndAi(text2, text22, json, callback);
                }
            });
            return;
        }
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SendManager",
                "downgrade logic stop reporRuletBusinessTrackEvent");
        if (callback != null) {
            callback.onFailed(new Exception("downgrade!"));
        }
    }
}
