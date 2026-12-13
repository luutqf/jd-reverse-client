package com.jingdong.common.login;

import android.text.TextUtils;
import com.jingdong.common.utils.UserUtil;
import com.jingdong.sdk.oklog.OKLog;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * 登录埋点上报工具（原混淆类 {@code com.jingdong.common.login.LoginReportUtil}，406 行，完整实现（124%，含额外注释））。
 *
 * <p>职责：
 * <ol>
 *   <li>{@link JdLoginAttempt}：一次登录尝试（jdSsoLogin / jdAuthLogin）的事件追踪，
 *       分 begin → step → risk → finish 阶段；</li>
 *   <li>错误对象转换（ErrorResult / FailResult → code/message）；</li>
 *   <li>埋点上报：
 *     <ul>
 *       <li>{@link #performBusReport}：统一业务埋点（bizId/eventName/page/extra）；</li>
 *       <li>{@link #performMainBroadReport}：登录主埋点（含微信登录页开关）；</li>
 *       <li>{@link #performJcapMainBroadReport}：JCAP 安全埋点（bizId 486）；</li>
 *       <li>{@link #reportLoginEvent}：登录事件（自动推导错误类型与 jdAuthLogin 阶段码）；</li>
 *       <li>{@link #reportPhoneLogin}：手机号登录性能上报；</li>
 *       <li>{@link #reportCode3} / {@link #perfReportLogin}：异常上报（errCode 709/999）。</li>
 *     </ul>
 *   </li>
 * </ol>
 *
 * <p>常量：CH_ID=2、TYPE_ID=8、LOGIN_EXP_ERRCODE=999、EXP_ERRCODE=709。
 *
 * <p>可读化说明：保留原方法名（已有语义），补充注释与字段语义。
 */
public class LoginReportUtil {

    /** 渠道 ID。 */
    public static final String CH_ID = "2";

    /** 异常上报错误码。 */
    private static final String EXP_ERRCODE = "709";

    /** 登录异常错误码。 */
    public static final String LOGIN_EXP_ERRCODE = "999";

    /** 首次启动标记（"1"/"0"）。 */
    public static String LOGIN_FIRSTLUNCH = "";

    /** 登录来源页面。 */
    public static String LOGIN_SOURCE = "";

    private static final String TAG = "WJLogin.LoginReportUtil";

    /** 类型 ID。 */
    public static final String TYPE_ID = "8";

    /** 当前进行中的登录尝试（风险检查用）。 */
    private static volatile JdLoginAttempt jdRiskAttempt;

    /**
     * 一次登录尝试（原内部类 JdLoginAttempt）。
     *
     * <p>事件名：sso ? "jdSsoLogin" : "jdAuthLogin"；
     * 子事件：`<eventName>-begin`、`-openBegin`、`-openSuccess`、`-openFailed`、
     * `-openError`、`-authCallback`、`-success`、`-failed`、`-error`、`-riskCheck`。
     */
    public static final class JdLoginAttempt {
        /** 事件名（jdSsoLogin / jdAuthLogin）。 */
        public final String eventName;

        /** 是否 sso fallback。 */
        private final boolean fallback;

        /** 是否进入风险检查。 */
        private volatile boolean inRisk;

        /** 是否 SSO 登录。 */
        public final boolean sso;

        /** 是否已结束（防重复上报）。 */
        private final AtomicBoolean ended = new AtomicBoolean(false);

        /** authCallback 是否已上报。 */
        private final AtomicBoolean authCallbackReported = new AtomicBoolean(false);

        public JdLoginAttempt(boolean sso, boolean fallback) {
            this.sso = sso;
            this.fallback = fallback;
            this.eventName = sso ? "jdSsoLogin" : "jdAuthLogin";
            jdRiskAttempt = null;
            LoginReportUtil.reportLoginEvent(this.eventName, this.eventName + "-begin",
                    subDes(false), "", "");
        }

        /** 结束（success/failed/error）。 */
        public void finish(String status, String subDes, String replayCode, String replayMessage) {
            if (this.ended.compareAndSet(false, true)) {
                String event = this.eventName;
                String name = this.eventName + "-" + status;
                if ("success".equals(status)) {
                    subDes = subDes(this.inRisk);
                }
                LoginReportUtil.reportLoginEvent(event, name, subDes, replayCode, replayMessage);
            }
        }

        /** 进入风险检查。 */
        public void risk(String subDes, String replayMessage) {
            if (this.ended.get()) {
                return;
            }
            this.inRisk = true;
            jdRiskAttempt = this;
            step("riskCheck", subDes, replayMessage);
        }

        /** 上报阶段事件。 */
        public void step(String step, String subDes, String replayMessage) {
            if (!"authCallback".equals(step)
                    || this.authCallbackReported.compareAndSet(false, true)) {
                LoginReportUtil.reportLoginEvent(this.eventName,
                        this.eventName + "-" + step, subDes(false), subDes, replayMessage);
            }
        }

        /** 子描述（fallback / risk 组合）。 */
        public String subDes(boolean inRisk) {
            if (inRisk) {
                return this.fallback ? "ssoFallbackRiskCheck" : "riskCheckDirect";
            }
            return this.fallback ? "ssoFallback" : "direct";
        }
    }

    /** 错误码转换。 */
    public static String convertErrorCode(ErrorResult error) {
        return error == null ? "-1" : String.valueOf(error.getErrorCode());
    }

    /** 错误信息转换。 */
    public static String convertErrorMsg(ErrorResult error) {
        return error == null ? ""
                : "responseCode:" + error.getResponseCode() + "; " + error.getErrorMsg();
    }

    /** 异常信息转换。 */
    public static String convertException(ErrorResult error) {
        return (error == null || error.getException() == null)
                ? "" : error.getException().getMessage();
    }

    /** replyCode 转换（低 8 位）。 */
    public static String convertReplyCode(FailResult failResult) {
        return failResult == null ? "-1000"
                : String.valueOf(failResult.getReplyCode() & 255);
    }

    /** replyMessage 转换。 */
    public static String convertReplyMsg(FailResult failResult) {
        return failResult != null ? failResult.getMessage() : "";
    }

    /** 当前风险登录尝试（仅 lastLoginWay=jddAuthLoginSendMsg 时有效）。 */
    public static JdLoginAttempt currentJdRiskAttempt() {
        JdLoginAttempt attempt = jdRiskAttempt;
        if (attempt == null
                || !LoginConstants.LOGIN_LAST_WAY_JDAUTH_SENDMSG.equals(
                SafetyManager.getString(LoginConstants.LOGIN_LAST_WAY_TEMP, ""))) {
            return null;
        }
        return attempt;
    }

    /** 毫秒 → 微秒字符串。 */
    private static String formatMillis(long millis) {
        return String.format("%.6f", Double.valueOf(millis / 1000.0d));
    }

    /** 当前微秒时间字符串。 */
    public static String getCurrentMicrosecond() {
        return formatMillis(System.currentTimeMillis());
    }

    /** 取 JDV（有效期内返回，否则 "kong"）。 */
    public static String getJDVDes() {
        try {
            String jdv = JDMtaUtils.getJdv();
            if (TextUtils.isEmpty(jdv)) {
                return "kong";
            }
            String[] parts = jdv.split("\\|");
            if (parts.length < 3) {
                return "kong";
            }
            double diff = (PerformanceReporter.getLaunchStart() / 1000.0d)
                    - Double.parseDouble(parts[parts.length - 1]);
            if (diff <= 1.0d && !TextUtils.isEmpty(parts[1])) {
                return parts[1];
            }
            return "kong";
        } catch (Exception unused) {
            return "kong";
        }
    }

    /** 当前页面名（参数优先，回退 Activity 类简名）。 */
    public static String getPage(String page) {
        if (!TextUtils.isEmpty(page)) {
            return page;
        }
        try {
            if (BaseFrameUtil.getInstance().getCurrentMyActivity().getThisActivity() != null) {
                return BaseFrameUtil.getInstance().getCurrentMyActivity()
                        .getThisActivity().getClass().getSimpleName();
            }
            if (ActivityManagerUtil.getScreenManager().currentActivity() != null) {
                return ActivityManagerUtil.getScreenManager().currentActivity()
                        .getClass().getSimpleName();
            }
            return "";
        } catch (Exception unused) {
            return "";
        }
    }

    /** 手机号登录上报数据。 */
    private static HashMap getReportData(String function, long costTime, String responseCode) {
        HashMap<String, String> map = new HashMap<>();
        map.put("typeId", TYPE_ID);
        map.put("chId", CH_ID);
        map.put("itype", "oneButtonLogin");
        map.put("function", function);
        map.put("costTime", String.valueOf(costTime));
        map.put("occurTime", getCurrentMicrosecond());
        map.put("responseCode", responseCode);
        map.put("localSdkVersion", UserUtil.getWJLoginHelper().getWJLoginSDKVersion());
        map.put("thirdSdkVersion", "9.0.6.1");
        return map;
    }

    /** 性能异常上报（原方法 perfReportLogin）。 */
    public static void perfReportLogin(String errCode, String errType, String httpResp,
                                       String function, String errMsg, String exception,
                                       String reserved) {
        try {
            HashMap<String, String> map = new HashMap<>();
            map.put("specialFlag", "1");
            map.put("errorType", errType);
            map.put("errCode", errCode);
            map.put("function", function);
            map.put("httpResp", httpResp);
            map.put("occurTime", ExceptionReporter.getCurrentMicrosecond());
            map.put("param", SafetyManager.getCookies());
            map.put("errMsg", errMsg);
            map.put("exception", exception);
            map.put("reserved1", reserved);
            ExceptionReporter.sendExceptionData(
                    com.jingdong.sdk.JdSdk.getInstance().getApplication(), map);
        } catch (Throwable error2) {
            if (OKLog.E) {
                OKLog.e(TAG, error2);
            }
        }
    }

    /** 统一业务埋点（原方法 performBusReport）。 */
    public static void performBusReport(String bizId, String eventName, String page,
                                        HashMap<String, String> extra) {
        try {
            if (extra == null) {
                extra = new HashMap<>();
            }
            extra.put("isAnti", "anti".equals(LoginConstants.LOGIN_ROUTER_SOURCE)
                    ? "anti2" : "normal2");
            extra.put("jdv", getJDVDes());
            extra.put("loginTrackVersion", "v2");
            if (TextUtils.isEmpty(LOGIN_FIRSTLUNCH)) {
                LOGIN_FIRSTLUNCH = (UserUtil.checkAppUpdateInstall()
                        || !UserUtil.isFirstOpen("firstLunchFlag")) ? "0" : "1";
            }
            extra.put("firstLaunch", LOGIN_FIRSTLUNCH);
            extra.put("loginPageSource", LOGIN_SOURCE);
            com.jingdong.common.utils.BizMonitorParam param =
                    new com.jingdong.common.utils.BizMonitorParam();
            param.bizId = bizId;
            param.eventName = eventName;
            param.page = page;
            JDReportInterface.reportCustomData(
                    com.jingdong.sdk.JdSdk.getInstance().getApplication(), param, extra);
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /** JCAP 安全埋点（bizId 486）（原方法 performJcapMainBroadReport）。 */
    public static void performJcapMainBroadReport(
            String eventName, String importanceType, String page, String eventDes,
            String code, String replayCode, String replayMessage, String exceptionMsg,
            String config, String result, String timeConsume, String ext) {
        try {
            HashMap<String, String> map = new HashMap<>();
            map.put("importanceType", importanceType);
            map.put("config", config);
            map.put("eventDes", eventDes);
            map.put("code", code);
            map.put("replayCode", replayCode);
            map.put("replayMessage", replayMessage);
            map.put("exceptionMsg", exceptionMsg);
            map.put("result", result);
            map.put("timeConsume", timeConsume);
            map.put("ext", ext);
            String resolvedPage = getPage(page);
            performBusReport(LoginConstants.JCAP_PERFORM_MAINBROAD_BIZID,
                    eventName, resolvedPage, map);
            if (OKLog.D) {
                OKLog.d(TAG, "performMainBroadReport bizid="
                        + LoginConstants.JCAP_PERFORM_MAINBROAD_BIZID
                        + ";eventName=" + eventName + ";importanceType=" + importanceType
                        + ";eventDes=" + eventDes + ";code=" + code
                        + ";page=" + resolvedPage + ";result=" + result);
            }
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /** 登录主埋点（bizId 410）（原方法 performMainBroadReport 12 参数版）。 */
    public static void performMainBroadReport(
            String eventName, String importanceType, String page, String eventDes,
            String code, String replayCode, String replayMessage, String exceptionMsg,
            String config, String result, String timeConsume, String ext) {
        try {
            HashMap<String, String> map = new HashMap<>();
            map.put("importanceType", importanceType);
            map.put("config", config);
            map.put("eventDes", eventDes);
            map.put("code", code);
            map.put("replayCode", replayCode);
            map.put("replayMessage", replayMessage);
            map.put("exceptionMsg", exceptionMsg);
            map.put("result", result);
            map.put("timeConsume", timeConsume);
            map.put("ext", ext);
            map.put("wxLoginPageSwitch", CCFLoginUtil.newWXLoginSwitch() ? "2" : "1");
            String resolvedPage = getPage(page);
            performBusReport(LoginConstants.LOGIN_PERFORM_MAINBROAD_BIZID,
                    eventName, resolvedPage, map);
            if (OKLog.D) {
                OKLog.d(TAG, "performMainBroadReport eventName=" + eventName
                        + ";importanceType=" + importanceType + ";eventDes=" + eventDes
                        + ";code=" + code + ";page=" + resolvedPage + ";result=" + result);
            }
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /** 清除 WebCookie 埋点（原方法 reportClearWebCookie）。 */
    public static void reportClearWebCookie(String action, String exception, String config,
                                            String value, String businessType,
                                            String costTime) {
        HashMap<String, String> map = new HashMap<>();
        map.put("action", action);
        map.put("config", config);
        map.put("value", value);
        map.put("message", Thread.currentThread().getName());
        map.put("bussinessType", businessType);
        map.put("costTime", costTime);
        map.put("exception", exception);
        performBusReport(LoginConstants.LOGIN_PERFORM_BIZID,
                "clearWebCookie", "clearWebCookie", map);
    }

    /** 简易代码 3 异常上报（原方法 reportCode3）。 */
    public static void reportCode3(String httpResp, String function, String errMsg) {
        reportCode3(httpResp, function, errMsg, "");
    }

    /** 登录事件上报（原方法 reportLoginEvent）：自动判定 info/fail/error 与 jdAuthLogin 阶段码。 */
    public static void reportLoginEvent(String event, String eventName, String subDes,
                                        String replayCode, String replayMessage) {
        try {
            HashMap<String, String> map = new HashMap<>();
            map.put("subDes", subDes);
            String importanceType;
            if (eventName.endsWith("Failed") || eventName.endsWith("-failed")) {
                importanceType = "fail";
            } else if (eventName.endsWith("Error") || eventName.endsWith("-error")) {
                importanceType = "error";
            } else {
                importanceType = "info";
            }
            String code = "";
            if ("jdAuthLogin".equals(event)) {
                if (eventName.endsWith("-begin")) {
                    code = "8000";
                } else if (eventName.endsWith("-openBegin")) {
                    code = "8001";
                } else if (eventName.endsWith("-openSuccess")) {
                    code = "8005";
                } else if (eventName.endsWith("-openFailed")) {
                    code = "8003";
                } else if (eventName.endsWith("-openError")) {
                    code = "8002";
                } else if (eventName.endsWith("-authCallback")) {
                    code = "8010";
                } else if (eventName.endsWith("-success")) {
                    code = "8009";
                } else if (eventName.endsWith("-failed")) {
                    code = "8006";
                } else if (eventName.endsWith("-error")) {
                    code = "7008";
                } else if (eventName.endsWith("-riskCheck")) {
                    code = "8007";
                }
            }
            performMainBroadReport(event, importanceType, "", eventName, code,
                    replayCode == null ? "" : replayCode,
                    replayMessage == null ? "" : replayMessage, "", map);
        } catch (Exception unused) {
        }
    }

    /** 手机号登录性能上报（原方法 reportPhoneLogin）。 */
    public static void reportPhoneLogin(String function, long costTime, String responseCode) {
        try {
            if (PerformanceReporter.getIsNeedReport(
                    com.jingdong.sdk.JdSdk.getInstance().getApplicationContext(), TYPE_ID, CH_ID)) {
                PerformanceReporter.reportData(getReportData(function, costTime, responseCode));
            } else if (OKLog.D) {
                OKLog.d(TAG, "not need report");
            }
        } catch (Throwable error2) {
            if (OKLog.E) {
                OKLog.e(TAG, error2);
            }
        }
    }

    /** SSO ticket 结果上报（原方法 reportSsoTicketResult）。 */
    public static void reportSsoTicketResult(SsoTicketManager.Result result) {
        if ("com.jingdong.app.mall".equals(
                com.jingdong.sdk.JdSdk.getInstance().getApplication().getPackageName())) {
            if (!"save".equals(result.action)
                    || !"success".equals(result.result)
                    || "login".equals(result.source)
                    || "switch".equals(result.source)) {
                reportLoginEvent("ssoTicket",
                        "ssoTicket-system" + result.action + result.result,
                        result.source, result.replayCode, result.replayMessage);
            }
        }
    }

    /** HashMap 版本主埋点（原方法 performMainBroadReport 9 参数版）。 */
    public static void performMainBroadReport(String eventName, String importanceType,
                                              String page, String eventDes, String code,
                                              String replayCode, String replayMessage,
                                              String exceptionMsg, HashMap<String, String> map) {
        if (map == null) {
            try {
                map = new HashMap<>();
            } catch (Exception error3) {
                error3.printStackTrace();
                return;
            }
        }
        map.put("importanceType", importanceType);
        map.put("eventDes", eventDes);
        map.put("code", code);
        map.put("replayCode", replayCode);
        map.put("replayMessage", replayMessage);
        map.put("exceptionMsg", exceptionMsg);
        map.put("wxLoginPageSwitch", CCFLoginUtil.newWXLoginSwitch() ? "2" : "1");
        String resolvedPage = getPage(page);
        performBusReport(LoginConstants.LOGIN_PERFORM_MAINBROAD_BIZID,
                eventName, resolvedPage, map);
        if (OKLog.D) {
            OKLog.d(TAG, "performMainBroadReport eventName=" + eventName
                    + ";importanceType=" + importanceType + ";eventDes=" + eventDes
                    + ";code=" + code + ";page=" + resolvedPage);
        }
    }

    /** 代码 3 异常上报（含 reserved）（原方法 reportCode3 4 参数版）。 */
    public static void reportCode3(String httpResp, String function, String errMsg,
                                   String reserved) {
        try {
            HashMap<String, String> map = new HashMap<>();
            map.put("specialFlag", "1");
            map.put("errorType", "2");
            map.put("errCode", EXP_ERRCODE);
            map.put("function", function);
            map.put("httpResp", httpResp);
            map.put("occurTime", ExceptionReporter.getCurrentMicrosecond());
            map.put("param", SafetyManager.getCookies());
            map.put("errMsg", errMsg);
            map.put("reserved1", reserved);
            ExceptionReporter.sendExceptionData(
                    com.jingdong.sdk.JdSdk.getInstance().getApplication(), map);
        } catch (Throwable error2) {
            if (OKLog.E) {
                OKLog.e(TAG, error2);
            }
        }
    }
}
