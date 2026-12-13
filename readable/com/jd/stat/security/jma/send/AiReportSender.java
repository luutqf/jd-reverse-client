package com.jd.stat.security.jma.send;

import android.text.TextUtils;
import com.jd.stat.common.callback.DataCallback;
import com.jd.stat.http.JMAHttpManager;
import com.jingdong.app.mall.bundle.jdrhsdk.api.JDRiskHandleOption;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 端 AI（endAiReport）/ 配置合并（endMerge）发送器（原混淆类 {@code com.jd.stat.security.jma.send.AiReportSender}，ColorSender）。
 *
 * <p>功能：
 * <ul>
 *   <li>{@link #EventSenderBase(String, JSONObject, DataCallback)}：endAiReport 上报
 *       （有 JDRiskHandle 时走 `endAiReport`，否则 `dataReport`）；</li>
 *   <li>{@link #EventSenderBase(String[])}：endMerge 上报
 *       （有 JDRiskHandle 时走 `endMerge`，否则 `getConfigMerged`）；</li>
 *   <li>事件扩展字段：uuid/disposal/pageid/scene="endAi"。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 field25162/field25163、方法 EventSenderBase/DeviceDynamicInfoSender/DeviceFixInfoSender 已语义化。
 */
public class AiReportSender extends EventSenderBase {

    /** 上报类型（"endAiReport" 时扩展字段）（原 field25162）。 */
    private String reportType = "";

    /** pageid（原 field25163）。 */
    private String pageId = "";

    /** endAiReport 上报（原方法 EventSenderBase(String, JSONObject, DataCallback)）。 */
    public void EventSenderBase(String text2, JSONObject event, DataCallback<Integer, Throwable> callback) {
        try {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.ColorSender",
                    "report endAiReport event:", event);
            ArrayList<JSONObject> events = new ArrayList<>();
            events.add(event);
            JSONArray body = buildBody(events).optJSONArray("body");
            if (JdStatGlobalContext.j() != null) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.ColorSender",
                        "ColorSender endAiReport endAiReport");
                JMAHttpManager.getInstance().endAiReport(body, callback);
            } else {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.ColorSender",
                        "ColorSender endAiReport dataReport");
                JMAHttpManager.getInstance().dataReport(text2, event.toString());
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.ColorSender",
                    "endAiReport exception : " + error2.getMessage());
        }
    }

    /** 设置上报类型（原方法 DeviceDynamicInfoSender）。 */
    public void DeviceDynamicInfoSender(String type) {
        this.reportType = type;
    }

    /** 设置 pageId（原方法 DeviceFixInfoSender）。 */
    public void DeviceFixInfoSender(String pageId) {
        this.pageId = pageId;
    }

    /** 空实现（原接口 JdStatEventSender 的 EventSenderBase(JSONObject)）。 */
    @Override
    public void EventSenderBase(JSONObject event) {
    }

    /** 扩展公共字段（原方法 DeviceDynamicInfoSender(JSONObject)）：endAiReport 时附加 uuid/disposal/pageid/scene。 */
    @Override
    protected void DeviceDynamicInfoSender(JSONObject item) {
        String page = "";
        super.d(item);
        if ("endAiReport".equals(this.reportType)) {
            try {
                item.put("uuid", JdStatGlobalContext.h());
                item.put("disposal", "");
                if (!TextUtils.isEmpty(this.pageId)) {
                    page = this.pageId;
                }
                item.put("pageid", page);
                item.put("scene", JDRiskHandleOption.SOURCE_ENDAI);
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.ColorSender", error2);
            }
        }
    }

    /** endMerge 上报（原方法 EventSenderBase(String[])）。 */
    public void EventSenderBase(String[] events) {
        try {
            JSONArray array = new JSONArray();
            for (String event : events) {
                array.put(event);
            }
            if (JdStatGlobalContext.j() != null) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.ColorSender",
                        "ColorSender endMerge endMerge");
                JMAHttpManager.getInstance().endMerge(array);
            } else {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.ColorSender",
                        "ColorSender endMerge getConfigMerged");
                JMAHttpManager.getInstance().getConfigMerged(array);
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.ColorSender",
                    "endMerge exception : " + error2.getMessage());
        }
    }
}
