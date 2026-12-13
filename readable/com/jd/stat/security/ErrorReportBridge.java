package com.jd.stat.security;

import com.jingdong.jdsdk.config.Configuration;
import java.util.HashMap;

/**
 * JD Stat 错误/性能上报桥（原混淆类 {@code com.jd.stat.security.ErrorReportBridge}）。
 *
 * <p>把内部错误/性能事件转给业务方 {@link IJDReport}.reportCustomData：
 * <ul>
 *   <li>{@link #AtMon(String, String, String, String, String)}：请求错误（eventId="jma_request"）；</li>
 *   <li>{@link #BridgeCall(...)}：场景错误；</li>
 *   <li>{@link #AtMon(String, String, String, String, Object...)}：耗时；</li>
 *   <li>上报 content 码：423=耗时、424=场景、425=请求；</li>
 *   <li>-1002 跳过；开关 `f.Q().w0()`（openBizReport）与 `f.Q().c(str)` 黑名单。</li>
 * </ul>
 */
public class ErrorReportBridge {

    /** 请求错误上报（原方法 AtMon/5 参数）。 */
    public static void AtMon(String functionId, String status, String eventId, String code, String value) {
        try {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.ErrorReportBridge",
                    "reportRequest eventName=jma_request functionId=" + functionId
                            + " status=" + status + " eventId=" + eventId
                            + " code=" + code + " value=" + value);
            if ("-1002".equals(code)) {
                return;
            }
            AtMon("425", "jma_request", "functionId", functionId, "status", status,
                    "sdk_env", JdStatGlobalContext.isInit() ? Configuration.COMMON_HOST_NAME_DEBUG : "release",
                    "sdk_version", com.jd.stat.common.AppInfoUtils.getVersionNumber(), "eventId", eventId,
                    "code", code, "value", value);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.ErrorReportBridge", error2);
        }
    }

    /** 场景错误上报（原方法 BridgeCall）。 */
    public static void BridgeCall(String eventName, String eventId, String subScene, String code, String value) {
        try {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.ErrorReportBridge",
                    "reportScene eventName=" + eventName + " eventId=" + eventId
                            + " subScene=" + subScene + " code=" + code + " value=" + value);
            AtMon("424", eventName,
                    "sdk_env", JdStatGlobalContext.isInit() ? Configuration.COMMON_HOST_NAME_DEBUG : "release",
                    "sdk_version", com.jd.stat.common.AppInfoUtils.getVersionNumber(), "eventId", eventId,
                    "subScene", subScene, "code", code, "value", value);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.ErrorReportBridge", error2);
        }
    }

    /** 耗时上报（原方法 AtMon/varargs）。 */
    public static void AtMon(String eventName, String eventId, String subScene, String value, Object... extra) {
        try {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.ErrorReportBridge",
                    "reportCost eventName=" + eventName + " eventId=" + eventId
                            + " subScene=" + subScene + " value=" + value);
            AtMon("423", eventName, merge(new Object[]{
                    "sdk_env", JdStatGlobalContext.isInit() ? Configuration.COMMON_HOST_NAME_DEBUG : "release",
                    "sdk_version", com.jd.stat.common.AppInfoUtils.getVersionNumber(), "eventId", eventId,
                    "subScene", subScene, "value", value}, extra));
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.ErrorReportBridge", error2);
        }
    }

    /** 实际转发（原私有方法 BridgeCall(String, String, Object[])）。 */
    private static void BridgeCall(String content, String eventName, Object[] pairs) {
        IJDReport report = JdStatGlobalContext.report();
        if (isReportEnabled(eventName)) {
            try {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.ErrorReportBridge", "report ", pairs);
                HashMap<String, String> map = new HashMap<>();
                if (pairs != null) {
                    for (int i = 0; i < pairs.length; i += 2) {
                        int next = i + 1;
                        map.put(String.valueOf(pairs[i]),
                                pairs.length > next ? String.valueOf(pairs[next]) : "");
                    }
                }
                report.reportCustomData(content, eventName, "", map);
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.ErrorReportBridge", error2);
            }
        }
    }

    /** 公开转发（原方法 AtMon(String, String, Object...)）。 */
    public static void AtMon(String content, String eventName, Object... pairs) {
        BridgeCall(content, eventName, pairs);
    }

    /** 是否允许上报（原方法 AtMon(String)）：有上报器 + openBizReport + 非黑名单。 */
    private static boolean isReportEnabled(String eventName) {
        return !(JdStatGlobalContext.report() == null
                || !com.jd.stat.security.JdStatConfigFacade.getInstance().w0()
                || com.jd.stat.security.JdStatConfigFacade.getInstance().c(eventName));
    }

    /** 合并参数（原方法 AtMon(Object[], Object...)）。 */
    private static Object[] merge(Object[] base, Object... extra) {
        if (extra == null || extra.length == 0) {
            return base;
        }
        Object[] merged = new Object[base.length + extra.length];
        System.arraycopy(base, 0, merged, 0, base.length);
        System.arraycopy(extra, 0, merged, base.length, extra.length);
        return merged;
    }
}
