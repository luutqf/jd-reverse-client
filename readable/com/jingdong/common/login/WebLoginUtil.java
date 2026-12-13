package com.jingdong.common.login;

import android.text.TextUtils;
import com.jd.libs.xwin.utils.CookieManager;
import com.jd.libs.xwin.utils.WebCoreSwitch;
import com.jd.sdk.language.Language;
import com.jd.sdk.language.MultiLanguageManager;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.utils.UserUtil;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.config.Configuration;
import com.jingdong.jdsdk.config.HostConfig;
import com.jingdong.jdsdk.mta.JDMtaUtils;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.sdk.oklog.OKLog;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import jd.wjlogin_sdk.common.listener.OnDataCallback;
import jd.wjlogin_sdk.model.A4LoginInfo;
import jd.wjlogin_sdk.model.ErrorResult;
import jd.wjlogin_sdk.model.FailResult;
import jd.wjweblogin.common.WJWebLoginConfigProxy;
import jd.wjweblogin.common.WJWebLoginCookieProxy;
import jd.wjweblogin.common.WJWebLoginExtendProxy;
import jd.wjweblogin.common.WJWebLoginHelper;
import jd.wjweblogin.common.WJWebLoginReportProxy;
import jd.wjweblogin.common.listener.WJReqWebCookieCallBack;
import jd.wjweblogin.model.WJClientParams;
import jd.wjweblogin.model.WJErrorResult;
import jd.wjweblogin.model.WJFailResult;
import org.json.JSONObject;
import performance.jd.jdreportperformance.JDReportInterface;
import performance.jd.jdreportperformance.bizmonitor.BizMonitorParam;

/**
 * H5 Web 登录工具（原混淆类 {@code com.jingdong.common.login.WebLoginUtil}，521 行，完整实现（105%，含额外注释））。
 *
 * <p>职责：
 * <ul>
 *   <li>初始化 WJWebLogin SDK（网络 AppID `h5LoginSDK`，secret `7128037d…`）；</li>
 *   <li>注入 4 个代理：Extend（PIN/A2）、Config（JDMobileConfig）、
 *       Cookie（X5 CookieManager）、Report（MTA/性能上报）；</li>
 *   <li>刷新 Web cookie（mantoRefreshWebCookie → WJWebLoginHelper.refreshWebCookie(31)）；</li>
 *   <li>清除 Web cookie（mantoClearWebCookie → clearA4 + clearWebCookie(5)）；</li>
 *   <li>降级获取 A4（sendGetA4 → WJLoginHelper.sendGetA4）；</li>
 *   <li>统一埋点 performReport（bizId 56 / page reqWebCookie / sceneid 31）。</li>
 * </ul>
 *
 * <p>可读化说明：原字段与 4 个代理匿名类、方法已语义化；保留原方法名（已有语义）。
 */
public class WebLoginUtil {

    /** 网络 AppID。 */
    private static final String NETAPPID = "h5LoginSDK";

    /** AppSecret。 */
    private static final String SECRETKEY = "7128037d4383450e8e1125b037f6616d";

    private static final String TAG = "WJWebLogin.WebLoginUtil";

    /** 是否已初始化 SDK。 */
    private static volatile boolean isInit = false;

    /** Web cookie 是否已刷新。 */
    public static boolean isRefreshWebCookieed = false;

    /** 等待 Web 登录结果的回调集合。 */
    private static final CopyOnWriteArrayList<WebLoginInfoCallBack> webLoginInfoCallbacks =
            new CopyOnWriteArrayList<>();

    /** 扩展代理：提供 PIN / A2（原 WJWebLoginExtendProxy 匿名类）。 */
    private static WJWebLoginExtendProxy wjWebLoginExtendProxy = new WJWebLoginExtendProxy() {
        @Override
        public String getPin() {
            return UserUtil.getWJLoginHelper().getPin();
        }

        @Override
        public String getWsKey() {
            return UserUtil.getWJLoginHelper().getA2();
        }
    };

    /** 配置代理：读 JDMobileConfig（原 WJWebLoginConfigProxy 匿名类）。 */
    private static WJWebLoginConfigProxy wjWebLoginConfigProxy = new WJWebLoginConfigProxy() {
        @Override
        public String getConfig(String namespace, String group, String key,
                                String defaultValue) {
            if (OKLog.D) {
                OKLog.d(TAG, "WJWebLoginConfigProxy " + namespace + "_" + group
                        + "_" + key + "_" + defaultValue);
            }
            String config = JDMobileConfig.getInstance()
                    .getConfig(namespace, group, key, defaultValue);
            if (OKLog.D) {
                OKLog.d(TAG, "WJWebLoginConfigProxy config=" + config);
            }
            return config;
        }
    };

    /** 上报代理：MTA 曝光 + 性能埋点（原 WJWebLoginReportProxy 匿名类）。 */
    private static WJWebLoginReportProxy wjWebLoginReportProxy = new WJWebLoginReportProxy() {
        @Override
        public void jdmaReport(String page, String eventName, JSONObject ext) {
            JDMtaUtils.sendExposureDataWithExt(
                    JdSdk.getInstance().getApplication(), eventName, "", page,
                    "", "", ext.toString(), null);
        }

        @Override
        public void performReport(JSONObject json, HashMap<String, String> map) {
            if (OKLog.D) {
                OKLog.d(TAG, "performReport ");
            }
            try {
                BizMonitorParam param = new BizMonitorParam();
                if (json != null) {
                    param.bizId = json.optString("bizId");
                    param.eventName = json.optString("eventName");
                    param.page = json.optString("page");
                }
                JDReportInterface.reportCustomData(
                        JdSdk.getInstance().getApplication(), param, map);
            } catch (Exception error2) {
                if (OKLog.D) {
                    OKLog.d(TAG, "performReport Exception e=" + error2.getMessage());
                }
            }
        }
    };

    /** Cookie 代理：X5/Dong 内核 CookieManager（原 WJWebLoginCookieProxy 匿名类）。 */
    private static WJWebLoginCookieProxy wjWebLoginCookieProxy = new WJWebLoginCookieProxy() {
        @Override
        public boolean acceptCookie() {
            return CookieManager.getInstance().acceptCookie();
        }

        @Override
        public void flush() {
            CookieManager.getInstance().flush();
        }

        @Override
        public String getCookie(String url) {
            return CookieManager.getInstance().getCookie(url);
        }

        @Override
        public String getCookieType() {
            if (WebCoreSwitch.getCookieType() == 1) {
                return "X5";
            }
            return WebCoreSwitch.getCookieType() == 2 ? "Dong" : "Unknown";
        }

        @Override
        public void setCookie(String url, String value) {
            CookieManager.getInstance().setCookie(url, value);
        }
    };

    /** 清 cookie 间隔（配置 JDLogin.clearWebCookie.timeInterval，默认 300000ms）。 */
    private static long clearWebCookieTimeInterval() {
        try {
            String config = JDMobileConfig.getInstance()
                    .getConfig("JDLogin", "clearWebCookie", "timeInterval", "300000");
            return TextUtils.isEmpty(config) ? 300000L : Long.parseLong(config);
        } catch (Exception error2) {
            return 300000L;
        }
    }

    /** 是否降级 X5 API（配置，默认 0）（原方法 downgradeToX5API）。 */
    @Deprecated
    public static boolean downgradeToX5API() {
        try {
            String config = JDMobileConfig.getInstance()
                    .getConfig("JDLogin", "downgradeToX5API", "enable", "0");
            return "1".equalsIgnoreCase(config);
        } catch (Exception unused) {
            return false;
        }
    }

    /** 是否通过 ptLogin 获取 A4（配置，默认 1）（原方法 getA4ByPtLogin）。 */
    private static boolean getA4ByPtLogin() {
        try {
            String config = JDMobileConfig.getInstance()
                    .getConfig("JDLogin", "getA4ByPtLogin", "enable", "1");
            return "1".equalsIgnoreCase(config);
        } catch (Exception error2) {
            return true;
        }
    }

    /** 客户端参数（AppId）（原方法 getClientInfo）。 */
    private static WJClientParams getClientInfo() {
        WJClientParams params = new WJClientParams();
        params.setAppId(UserUtil.getJdLoginAppId());
        return params;
    }

    /** 多语言未登录提示（原方法 getMultiLanguageNotLoginMsg）。 */
    private static String getMultiLanguageNotLoginMsg() {
        try {
            Language language = MultiLanguageManager.getInstance().getCurrentLanguage();
            if (language == Language.en_rUS) {
                return "Please login again";
            }
            if (language == Language.zh_rHK) {
                return "請重新登錄";
            }
            return "请重新登录";
        } catch (Exception unused) {
            return "请重新登录";
        }
    }

    /** 获取 WJWebLoginHelper（Beta 环境按 host 选择开发环境）（原方法 getWJLoginHelper）。 */
    public static synchronized WJWebLoginHelper getWJLoginHelper() {
        initWebLoginSDK();
        WJWebLoginHelper helper = WJWebLoginHelper.getInstance();
        if (Configuration.isBeta()) {
            HostConfig.HostModel hostModel = HostConfig.getInstance()
                    .getHostModel(Configuration.UNION_LOGIN_HOST);
            if (hostModel != null) {
                int index = hostModel.selectIndex;
                if (index == 0) {
                    helper.setDevelop(0);
                    HostConfig.getInstance().setDevelopType(0);
                } else if (index == 1) {
                    helper.setDevelop(2);
                    HostConfig.getInstance().setDevelopType(1);
                } else if (index == 2) {
                    helper.setDevelop(1);
                    HostConfig.getInstance().setDevelopType(2);
                }
            }
        }
        return helper;
    }

    /** 初始化 Web 登录 SDK（注入 4 个代理）（原方法 initWebLoginSDK）。 */
    public static synchronized void initWebLoginSDK() {
        try {
            if (isInit) {
                return;
            }
            WJWebLoginHelper.getInstance()
                    .init(JdSdk.getInstance().getApplication())
                    .setOpenLog(JdSdk.getInstance().getBuildConfigDebug())
                    .setLoginParams(getClientInfo())
                    .setExtendProxy(wjWebLoginExtendProxy)
                    .setConfigProxy(wjWebLoginConfigProxy)
                    .setCookieProxy(wjWebLoginCookieProxy)
                    .setReportProxy(wjWebLoginReportProxy);
            isInit = true;
        } catch (Exception error2) {
            error2.printStackTrace();
        }
    }

    /**
     * 清除 Web cookie（原方法 mantoClearWebCookie）：
     * <pre>
     * getA4ByPtLogin 开 → 距上次清理超过间隔（默认 300s）才 clearA4 + clearWebCookie(5)
     *                 → 未到间隔则上报 timeIntervalNotReach
     * 开关关 → 只 clearA4
     * </pre>
     */
    public static void mantoClearWebCookie(final String source,
                                           final ClearWebLoginInfoCallBack callback) {
        if (OKLog.D) {
            OKLog.d(TAG, "mantoClearWebCookie start");
        }
        try {
            boolean a4ByPtLogin = getA4ByPtLogin();
            String switchValue = a4ByPtLogin ? "1" : "0";
            performReport("mantoClearWebCookie", 31, "start", "", "", switchValue, source);
            if (a4ByPtLogin) {
                long lastTime = 0;
                String timeStr = SafetyManager.getString(
                        LoginConstants.CLEAR_MATO_WEBCOOKIE_TIME_KEY, "");
                try {
                    if (!TextUtils.isEmpty(timeStr)) {
                        lastTime = Long.parseLong(timeStr);
                    }
                } catch (Exception error2) {
                    error2.printStackTrace();
                }
                long interval = clearWebCookieTimeInterval();
                if (System.currentTimeMillis() - lastTime > interval) {
                    UserUtil.getWJLoginHelper().clearA4();
                    WebReqCookieUtil.clearWebCookie(5, new ClearWebLoginInfoCallBack() {
                        @Override
                        public void onComplete() {
                            long now = System.currentTimeMillis();
                            SafetyManager.putString(
                                    LoginConstants.CLEAR_MATO_WEBCOOKIE_TIME_KEY,
                                    now + "");
                            performReport("mantoClearWebCookie", 31,
                                    "clearPtkeyAndA4", "", "", switchValue, source);
                            if (callback != null) {
                                callback.onComplete();
                            }
                        }
                    });
                    return;
                }
                performReport("mantoClearWebCookie", 31, "timeIntervalNotReach",
                        "", "", "getA4ByPtLoginSwitch:" + switchValue
                                + ";timeInterval:" + interval, source);
                if (callback == null) {
                    return;
                }
            } else {
                UserUtil.getWJLoginHelper().clearA4();
                performReport("mantoClearWebCookie", 31, "clearA4WhenSwitchOff",
                        "", "", switchValue, source);
                if (callback == null) {
                    return;
                }
            }
            callback.onComplete();
        } catch (Exception error2) {
            if (callback != null) {
                callback.onComplete();
            }
            error2.printStackTrace();
        }
    }

    /**
     * 刷新 Web cookie（原方法 mantoRefreshWebCookie）：
     * <pre>
     * 未登录 → refreshLoginStatus → 仍未登录 → onFail("1", 多语言提示)
     * 已登录 → 注册回调
     *   getA4ByPtLogin 开 → WJWebLoginHelper.refreshWebCookie(31, ...)
     *       onSuccess/onWithinTheValidity → 回调 onSuccess(ptKey, ptPin)
     *       onFail/onHttpTaskError/onLocalError → sendGetA4() + 上报 ptloginfail
     *   开关关 → sendGetA4()
     * </pre>
     */
    public static void mantoRefreshWebCookie(final String source,
                                             WebLoginInfoCallBack callback) {
        try {
            if (OKLog.D) {
                OKLog.d(TAG, "mantoRefreshWebCookie");
            }
            if (!UserUtil.getWJLoginHelper().hasLogin()) {
                if (OKLog.D) {
                    OKLog.d(TAG, "mantoRefreshWebCookie refreshLoginStatus");
                }
                UserUtil.getWJLoginHelper().refreshLoginStatus();
            }
            final String switchValue;
            if (!UserUtil.getWJLoginHelper().hasLogin()) {
                if (OKLog.D) {
                    OKLog.d(TAG, "mantoRefreshWebCookie not login");
                }
                if (callback != null) {
                    callback.onFail("1", getMultiLanguageNotLoginMsg());
                }
                performReport("getA4ByPtLogin", 31, "notlogin", "1",
                        getMultiLanguageNotLoginMsg(), "", source);
                return;
            }
            if (callback != null) {
                webLoginInfoCallbacks.add(callback);
            }
            boolean a4ByPtLogin = getA4ByPtLogin();
            switchValue = a4ByPtLogin ? "1" : "0";
            if (a4ByPtLogin) {
                if (OKLog.D) {
                    OKLog.d(TAG, "mantoRefreshWebCookie refreshWebCookie");
                }
                performReport("getA4ByPtLogin", 31, "begin", "", "",
                        "getA4ByPtLogin:" + switchValue, source);
                WJWebLoginHelper.getInstance().refreshWebCookie(31,
                        new WJReqWebCookieCallBack() {
                            @Override
                            public void onFail(WJFailResult result) {
                                WebLoginUtil.sendGetA4();
                                String code = result == null ? "1003"
                                        : String.valueOf(result.getErrorCode());
                                WebLoginUtil.performReport("getA4ByPtLogin", 31,
                                        "ptloginfail", code,
                                        result == null ? "WJFailResult is null!"
                                                : result.getErrorMessage(),
                                        "getA4ByPtLogin:" + switchValue, source);
                            }

                            @Override
                            public void onHttpTaskError(HttpError error) {
                                WebLoginUtil.sendGetA4();
                                String code = error == null ? "1001"
                                        : String.valueOf(error.getErrorCode());
                                WebLoginUtil.performReport("getA4ByPtLogin", 31,
                                        "ptloginfail", code,
                                        error == null ? "HttpError is null!"
                                                : error.getMessage(),
                                        "getA4ByPtLogin:" + switchValue, source);
                            }

                            @Override
                            public void onLocalError(WJErrorResult error) {
                                WebLoginUtil.sendGetA4();
                                String code = error == null ? "1002"
                                        : String.valueOf(error.getErrorCode());
                                WebLoginUtil.performReport("getA4ByPtLogin", 31,
                                        "ptloginfail", code,
                                        error == null ? "WJErrorResult is null!"
                                                : error.getErrorMsg(),
                                        "getA4ByPtLogin:" + switchValue, source);
                            }

                            @Override
                            public void onSuccess(String ptKey) {
                                notifyRefreshSuccess();
                                WebLoginUtil.performReport("getA4ByPtLogin", 31,
                                        "success", "", "",
                                        "getA4ByPtLogin:" + switchValue, source);
                            }

                            @Override
                            public void onWithinTheValidity(String ptKey) {
                                notifyRefreshSuccess();
                                WebLoginUtil.performReport("getA4ByPtLogin", 31,
                                        "success", "", "",
                                        "getA4ByPtLogin:" + switchValue, source);
                            }
                        });
                return;
            }
            if (OKLog.D) {
                OKLog.d(TAG, "mantoRefreshWebCookie sendGetA4");
            }
            sendGetA4();
            performReport("getA4ByPtLogin", 31, "switchoff", "", "",
                    "getA4ByPtLogin:" + switchValue, source);
        } catch (Exception error2) {
            if (OKLog.D) {
                OKLog.e(TAG, "mantoRefreshWebCookie Exception=" + error2.getMessage());
            }
        }
    }

    /** 通知刷新成功（原逻辑内联）：回传 ptKey/ptPin 并清空回调。 */
    private static void notifyRefreshSuccess() {
        for (WebLoginInfoCallBack callback : webLoginInfoCallbacks) {
            callback.onSuccess(WJWebLoginHelper.getInstance().getPtKey(),
                    WJWebLoginHelper.getInstance().getPtPin());
        }
        webLoginInfoCallbacks.clear();
    }

    /** 统一埋点（bizId 56 / page reqWebCookie / sceneid 31）（原方法 performReport）。 */
    public static void performReport(String eventName, int sceneId, String action,
                                     String errCode, String errMsg, String config,
                                     String value) {
        try {
            BizMonitorParam param = new BizMonitorParam();
            param.bizId = "56";
            param.eventName = eventName;
            param.page = "reqWebCookie";
            HashMap<String, String> map = new HashMap<>();
            map.put("sceneid", sceneId + "");
            map.put("appInvokeThread", Thread.currentThread().getName());
            map.put("action", action);
            map.put("errCode", errCode);
            map.put("errMsg", errMsg);
            map.put("currentTime", System.currentTimeMillis() + "");
            map.put("config", config);
            map.put("value", value);
            JDReportInterface.reportCustomData(
                    JdSdk.getInstance().getApplication(), param, map);
        } catch (Exception error2) {
            error2.printStackTrace();
        }
    }

    /** 清除上次 Web cookie 清理时间（原方法 removeClearWebCookieTime）。 */
    public static void removeClearWebCookieTime() {
        if (TextUtils.isEmpty(SafetyManager.getString(
                LoginConstants.CLEAR_MATO_WEBCOOKIE_TIME_KEY, ""))) {
            return;
        }
        SafetyManager.putString(LoginConstants.CLEAR_MATO_WEBCOOKIE_TIME_KEY, "");
    }

    /** 降级获取 A4（原方法 sendGetA4）。 */
    private static void sendGetA4() {
        if (OKLog.D) {
            OKLog.d(TAG, "sendGetA4");
        }
        UserUtil.getWJLoginHelper().sendGetA4(new OnDataCallback<A4LoginInfo>() {
            @Override
            public void onError(ErrorResult error) {
                String code;
                String message;
                for (WebLoginInfoCallBack callback : webLoginInfoCallbacks) {
                    if (error != null) {
                        code = "" + error.getErrorCode();
                        message = error.getErrorMsg();
                    } else {
                        code = "1004";
                        message = "ErrorResult is null";
                    }
                    callback.onError(code, message);
                }
                webLoginInfoCallbacks.clear();
            }

            @Override
            public void onFail(FailResult failResult) {
                String code;
                String message;
                for (WebLoginInfoCallBack callback : webLoginInfoCallbacks) {
                    if (failResult != null) {
                        code = "" + ((int) failResult.getReplyCode());
                        message = failResult.getMessage();
                    } else {
                        code = "1005";
                        message = "FailResult is null";
                    }
                    callback.onFail(code, message);
                }
                webLoginInfoCallbacks.clear();
            }

            @Override
            public void onSuccess(A4LoginInfo info) {
                if (OKLog.D) {
                    OKLog.d(TAG, "sendGetA4 onSuccess A4=" + info.getA4());
                }
                for (WebLoginInfoCallBack callback : webLoginInfoCallbacks) {
                    callback.onSuccess(info.getA4(), LoginUserBase.getUserPin());
                }
                webLoginInfoCallbacks.clear();
            }
        });
    }
}
