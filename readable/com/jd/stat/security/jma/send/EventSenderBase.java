package com.jd.stat.security.jma.send;

import com.jd.stat.security.JdStatGlobalContext;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.jd.mall.kmp.openapp.OpenAppMonitorKeys;
import com.jd.stat.common.UniqueIdManager;
import com.jingdong.jdsdk.config.Configuration;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * JD Stat 上报载荷基类（原混淆类 {@code com.jd.stat.security.jma.send.EventSenderBase}）。
 *
 * <p>负责构建上报 payload：
 * <pre>
 * {
 *   "appname": ..., "appid": ..., "client": "android",
 *   "jdkey": b0.a(),            // 加密 JDKey
 *   "whwswswws": softKey,
 *   "body": [ {
 *       "sid", "seq", "extkey", "clienttime", "jdkey", "clientversion",
 *       "client": "android", "sdkversion": "5.8.21", "whwswswws",
 *       "build", "installtionid", "eventid", "uid",
 *       "eventparam": {原始事件}, "startup_launch_s"
 *   } ]
 * }
 * </pre>
 *
 * <p>可读化说明：原字段 field25148…field25151、方法 a~AiReportSender 已语义化。
 */
public abstract class EventSenderBase implements JdStatEventSender {

    /** 事件 ID 前缀（原 field25148）。 */
    private String eventIdPrefix;

    /** 附加参数（原 field25149）。 */
    private String extra;

    /** functionId（原 field25150）。 */
    private String functionId;

    /** 是否使用事件自带 uid（原 field25151，默认 true）。 */
    private boolean useEventUid = true;

    /** functionId（原方法 a）。 */
    public String isEventUID() {
        return this.functionId;
    }

    /** 事件 ID 前缀（原方法 BusinessEventSender）。 */
    public String BusinessEventSender() {
        return this.eventIdPrefix;
    }

    /** 软指纹 key（原方法 AiReportSender）。 */
    protected String AiReportSender() {
        return com.jd.stat.security.SecuritySoftKeyGetter.b(JdStatGlobalContext.ctx).e();
    }

    /** 附加参数（原方法 DeviceDynamicInfoSender）。 */
    public String DeviceDynamicInfoSender() {
        return this.extra;
    }

    /** 包装 content（原方法 isEventUID(ArrayList)）。 */
    protected JSONObject wrapContent(ArrayList<JSONObject> events) throws JSONException {
        JSONObject body = buildBody(events);
        JSONObject json = new JSONObject();
        json.put("content", body);
        return json;
    }

    /** 构建 body（原方法 BusinessEventSender(ArrayList)）。 */
    @NonNull
    protected JSONObject buildBody(ArrayList<JSONObject> events) throws JSONException {
        JSONObject json = new JSONObject();
        json.put("appname", com.jd.stat.common.AppInfoUtils.n(JdStatGlobalContext.ctx));
        json.put("appid", JdStatGlobalContext.c());
        json.put("client", "android");
        JSONArray body = new JSONArray();
        if (events != null && !events.isEmpty()) {
            for (JSONObject event : events) {
                if (event != null) {
                    body.put(buildEventItem(event, eventFunctionId(event)));
                }
            }
        }
        json.put("jdkey", b0.a());
        json.put("body", body);
        json.put("whwswswws", AiReportSender());
        return json;
    }

    /** 设置附加参数（原方法 AiReportSender(String)）。 */
    public void AiReportSender(String value) {
        this.extra = value;
    }

    /** 子类扩展点（原方法 DeviceDynamicInfoSender(JSONObject)）。 */
    protected void DeviceDynamicInfoSender(JSONObject json) {
    }

    /** 构建单事件条目（原方法 isEventUID(JSONObject, String)）。 */
    public JSONObject buildEventItem(JSONObject event, String eventId) throws JSONException {
        String uid;
        JSONObject item = new JSONObject();
        item.put("sid", com.jd.stat.common.ActivityLifecycleCallbacksDelegate.b(JdStatGlobalContext.ctx).l());
        item.put(OpenAppMonitorKeys.STAGE_SEQ, com.jd.stat.common.ActivityLifecycleCallbacksDelegate.b(JdStatGlobalContext.ctx).j());
        item.put("extkey", JdStatGlobalContext.h());
        item.put("clienttime", com.jd.stat.common.utils.JdStatUtils.a());
        item.put("jdkey", b0.e(JdStatGlobalContext.ctx));
        item.put("clientversion", com.jd.stat.common.AppInfoUtils.j(JdStatGlobalContext.ctx));
        item.put("client", "android");
        item.put("sdkversion", "5.8.21");
        item.put("whwswswws", AiReportSender());
        item.put("build", String.valueOf(com.jd.stat.common.AppInfoUtils.getVersionNumber(JdStatGlobalContext.ctx)));
        item.put("installtionid", JdStatGlobalContext.getINSTALLATIONID());
        if (TextUtils.isEmpty(eventId)) {
            eventId = event.optString("eventid");
        }
        item.put("eventid", eventId);
        if (this.useEventUid) {
            uid = event.optString("uid");
            if (TextUtils.isEmpty(uid)) {
                uid = JdStatGlobalContext.getPIN();
            }
        } else {
            uid = JdStatGlobalContext.getPIN();
        }
        item.put("uid", uid);
        DeviceDynamicInfoSender(item);
        item.put("eventparam", event);
        item.put("startup_launch_s", com.jd.stat.report.d.d());
        return item;
    }

    /** 用默认 functionId 构建（原方法 BusinessEventSender(JSONObject)）。 */
    public JSONObject BusinessEventSender(JSONObject event) throws JSONException {
        return buildEventItem(event, isEventUID());
    }

    /** 追加公共字段（原方法 AiReportSender(JSONObject)）。 */
    protected void appendCommonFields(JSONObject json) throws JSONException {
        json.put("whwswswws", AiReportSender());
        json.put("sid", com.jd.stat.common.ActivityLifecycleCallbacksDelegate.b(JdStatGlobalContext.ctx).l());
        json.put(OpenAppMonitorKeys.STAGE_SEQ, com.jd.stat.common.ActivityLifecycleCallbacksDelegate.b(JdStatGlobalContext.ctx).j());
        json.put("clienttime", com.jd.stat.common.utils.JdStatUtils.a());
        json.put("jdkey", b0.e(JdStatGlobalContext.ctx));
        json.put("extkey", JdStatGlobalContext.h());
        json.put(Configuration.UNION_ID, JdStatGlobalContext.getUNIONID());
        json.put(Configuration.SUB_UNION_ID, JdStatGlobalContext.getSUBUNIONID());
        json.put("partner", JdStatGlobalContext.getPARTNER());
        json.put("installtionid", JdStatGlobalContext.getINSTALLATIONID());
    }

    /** 附加 functionId/sdkversion（原私有方法 isEventUID(JSONObject, JSONObject)）。 */
    private JSONObject attachFunctionId(JSONObject event, JSONObject payload) throws JSONException {
        JSONObject item = com.jd.stat.common.utils.EncryptHelper.a(JdStatGlobalContext.ctx, payload);
        item.put("functionId", TextUtils.isEmpty(this.functionId)
                ? event.optString("eventid") : this.functionId);
        item.put("sdkversion", "5.8.21");
        return item;
    }

    /** 事件 functionId（原方法 DeviceFixInfoSender(JSONObject) 的等价逻辑）。 */
    protected String eventFunctionId(JSONObject event) {
        return TextUtils.isEmpty(this.functionId)
                ? (event == null ? "" : event.optString("eventid")) : this.functionId;
    }

    /** 设置事件 ID 前缀（原方法 BusinessEventSender(String)）。 */
    public void BusinessEventSender(String value) {
        this.eventIdPrefix = value;
    }

    /** 设置 functionId（原方法 isEventUID(String)）。 */
    public void isEventUID(String value) {
        this.functionId = value;
    }

    /** 设置是否使用事件 uid（原方法 isEventUID(boolean)）。 */
    public void isEventUID(boolean value) {
        this.useEventUid = value;
    }
}
