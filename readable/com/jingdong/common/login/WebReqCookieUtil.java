package com.jingdong.common.login;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.jingdong.common.utils.BackForegroundWatcher;
import com.jingdong.common.utils.JDPrivacyHelper;
import com.jingdong.common.utils.X5InitUtil;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.sdk.threadpool.ThreadManager;
import de.greenrobot.event.EventBus;
import java.util.HashMap;
import jd.wjweblogin.common.listener.WJReqWebCookieCallBack;
import jd.wjweblogin.model.WJErrorResult;
import jd.wjweblogin.model.WJFailResult;
import performance.jd.jdreportperformance.JDReportInterface;
import performance.jd.jdreportperformance.bizmonitor.BizMonitorParam;

/**
 * Web Cookie 请求/清理工具（原混淆类 {@code com.jingdong.common.login.WebReqCookieUtil}，415 行）。
 *
 * <p>职责：
 * <ul>
 *   <li>{@link #initWebCookie()}：X5 内核就绪后请求 Web cookie（或直接请求）；</li>
 *   <li>{@link #reWebCookieLogin()}：隐私协议通过后注册前后台监听并请求 cookie；</li>
 *   <li>{@link #reqWebCookie(int)} / {@link #requestWebCookie(int)}：请求 cookie（主线程时切到轻量线程池）；</li>
 *   <li>{@link #clearWebCookie(int, ClearWebLoginInfoCallBack)}：清理 Web cookie（场景 1=登出/3=code3/4=XApiWi/5=mato）；</li>
 *   <li>请求结果通过 EventBus 发 {@code LoginEvent(TYPE_INITCOOKIE)}（result=success/fail/withinTheValidity）。</li>
 * </ul>
 *
 * <p>上报：bizId 56 / page reqWebCookie，事件 appInvokeWebCookie / appInvokeClearWebCookieStart /
 * appInvokeClearWebCookieNewThread / appInvokeClearWebCookieOld。
 *
 * <p>可读化说明：原字段、BackWatcher 内部类、X5 监听、回调已语义化。
 */
public class WebReqCookieUtil {

    /** 初始化 cookie 失败。 */
    public static final String ININCOOKIE_FAIL = "fail";

    /** 初始化 cookie 成功。 */
    public static final String ININCOOKIE_SUCCESS = "success";

    /** cookie 仍在有效期内。 */
    public static final String ININCOOKIE_WITHINTHEVALIDITY = "withinTheValidity";

    private static final String TAG = "WJWebLogin.WebReqCookieUtil";

    /** 预取 cookie 监听（原 preGetWebCookieListener）。 */
    private static PreGetWebCookieListener preGetWebCookieListener;

    /** 主线程 Handler。 */
    private static Handler handler = new Handler(Looper.getMainLooper());

    /** 当前清理场景描述（"logOut:1" 等）。 */
    private static String typeStr = "";

    /** X5 内核加载监听（原匿名类）：加载完成后重登 cookie。 */
    static X5InitUtil.WebCoreLoadListener listener = new X5InitUtil.WebCoreLoadListener() {
        @Override
        public void onCoreLoaded(boolean loaded) {
            WebReqCookieUtil.reWebCookieLogin();
        }
    };

    /** 前后台切换监听（原内部类 BackWatcher）：回前台重新请求 cookie。 */
    private static class BackWatcher
            implements BackForegroundWatcher.BackForegroundListener {
        @Override
        public void onBackToForeground() {
            if (OKLog.D) {
                OKLog.d(TAG, "registerBackToForeground onBackToForeground begin reqWebCookie");
            }
            WebReqCookieUtil.reqWebCookie(2);
        }

        @Override
        public void onForeToBackground() {
        }
    }

    /** 预取 cookie 回调（原接口 PreGetWebCookieListener）。 */
    public interface PreGetWebCookieListener {
        void onFail();

        void onSuccess();

        void onWithinTheValidity();
    }

    /** 已废弃：无场景清理 web cookie（原方法 clearWebCookie()）。 */
    @Deprecated
    public static void clearWebCookie() {
        String name = Thread.currentThread().getName();
        if (OKLog.D) {
            OKLog.d(TAG, " begin clearWebCookie threadName = " + name);
        }
        boolean aloneThread = CCFLoginUtil.aloneThreadSwitch();
        performReport("appInvokeClearWebCookieStart_Deprecated", 0, "", "", "",
                "" + aloneThread, "type:0");
        if (aloneThread && !TextUtils.isEmpty(name) && name.equalsIgnoreCase("main")) {
            long start = System.currentTimeMillis();
            ThreadManager.light().post(new Runnable() {
                @Override
                public void run() {
                    WebLoginUtil.getWJLoginHelper().clearLocalWebLoginStatus();
                }
            });
            long elapsed = System.currentTimeMillis() - start;
            performReport("appInvokeClearWebCookieNewThread_Deprecated", 0, "",
                    start + "_" + elapsed, "", "" + aloneThread, "type:0");
        } else {
            long start = System.currentTimeMillis();
            WebLoginUtil.getWJLoginHelper().clearLocalWebLoginStatus();
            long elapsed = System.currentTimeMillis() - start;
            performReport("appInvokeClearWebCookieOld_Deprecated", 0, "", "",
                    start + "_" + elapsed, "" + aloneThread, "type:0");
        }
    }

    /** 发送 initCookie EventBus 事件（原方法 initCookieSendEventBus）。 */
    private static void initCookieSendEventBus(int sceneId, String result,
                                               boolean ptloginSdkOpen) {
        if (WebReqLoginTokenUtil.sendEventAfterInitCookie()) {
            if (OKLog.D) {
                OKLog.d(TAG, "开关开启，ptlogin方法 initCookieSendEventBus 开始发送");
            }
            Bundle bundle = new Bundle();
            bundle.putInt("sceneid", sceneId);
            bundle.putString("result", result);
            bundle.putBoolean("ptloginSdkOpen", ptloginSdkOpen);
            LoginEvent event = new LoginEvent(LoginEvent.TYPE_INITCOOKIE);
            event.setBundle(bundle);
            EventBus.getDefault().postSticky(event);
        }
    }

    /** 初始化 Web cookie（X5 就绪后请求）（原方法 initWebCookie）。 */
    public static void initWebCookie() {
        if (OKLog.D) {
            OKLog.d(TAG, "initWebCookie");
        }
        if (WebReqLoginTokenUtil.isOpenInitCookieAfterX5New()) {
            X5InitUtil.registerWebCoreLoadListener(true, listener);
        } else {
            reWebCookieLogin();
        }
    }

    /** 统一埋点（bizId 56 / page reqWebCookie）（原方法 performReport）。 */
    public static void performReport(String eventName, int sceneId, String url,
                                     String newInvokeTime, String oldInvokeTime,
                                     String aloneThreadSwitch, String type) {
        try {
            BizMonitorParam param = new BizMonitorParam();
            param.bizId = "56";
            param.eventName = eventName;
            param.page = "reqWebCookie";
            HashMap<String, String> map = new HashMap<>();
            map.put("sceneid", sceneId + "");
            map.put("appInvokeThread", Thread.currentThread().getName());
            map.put("url", url);
            map.put("newInvokeTime", newInvokeTime);
            map.put("oldInvokeTime", oldInvokeTime);
            map.put("currentTime", System.currentTimeMillis() + "");
            map.put("aloneThreadSwitch", aloneThreadSwitch);
            map.put("type", type);
            JDReportInterface.reportCustomData(
                    JdSdk.getInstance().getApplication(), param, map);
        } catch (Exception error2) {
            error2.printStackTrace();
        }
    }

    /** 隐私协议通过后请求 cookie（原方法 reWebCookieLogin()）。 */
    private static void reWebCookieLogin() {
        if (OKLog.D) {
            OKLog.d(TAG, "reWebCookieLogin");
        }
        if (JDPrivacyHelper.isAcceptPrivacy(JdSdk.getInstance().getApplication())) {
            registerBackToForeground();
            reWebCookieLogin(1);
        }
    }

    /** 注册前后台监听（原方法 registerBackToForeground）。 */
    public static void registerBackToForeground() {
        if (OKLog.D) {
            OKLog.d(TAG, "registerBackToForeground");
        }
        BackForegroundWatcher.getInstance().registerListener(new BackWatcher());
    }

    /** 请求 Web cookie（主线程且开单独线程开关 → 轻量线程池）（原方法 reqWebCookie）。 */
    private static void reqWebCookie(final int sceneId) {
        if (OKLog.D) {
            OKLog.d(TAG, " begin reqWebCookie sceneid=" + sceneId);
        }
        String name = Thread.currentThread().getName();
        boolean aloneThread = CCFLoginUtil.aloneThreadSwitch();
        performReport("appInvokeWebCookie", sceneId, "", "", "", "" + aloneThread, "");
        if (aloneThread && !TextUtils.isEmpty(name) && name.equalsIgnoreCase("main")) {
            long start = System.currentTimeMillis();
            ThreadManager.light().post(new Runnable() {
                @Override
                public void run() {
                    WebReqCookieUtil.requestWebCookie(sceneId);
                }
            });
            long elapsed = System.currentTimeMillis() - start;
            performReport("appInvokeWebCookie", sceneId, "", "",
                    start + "_" + elapsed, "" + aloneThread, "");
        } else {
            long start = System.currentTimeMillis();
            requestWebCookie(sceneId);
            long elapsed = System.currentTimeMillis() - start;
            performReport("appInvokeWebCookie", sceneId, "", "",
                    start + "_" + elapsed, "" + aloneThread, "");
        }
    }

    /** 实际请求 cookie（refreshWebCookie(sceneId, callback)）（原方法 requestWebCookie）。 */
    private static void requestWebCookie(final int sceneId) {
        int requested = WebLoginUtil.getWJLoginHelper().refreshWebCookie(sceneId,
                new WJReqWebCookieCallBack() {
                    @Override
                    public void onFail(WJFailResult result) {
                        if (OKLog.D) {
                            OKLog.d(TAG, "reqWebLogin onFail" + result.getErrorCode()
                                    + result.getErrorMessage() + result.getHttpCode());
                        }
                        initCookieSendEventBus(sceneId, ININCOOKIE_FAIL, true);
                        if (preGetWebCookieListener != null) {
                            preGetWebCookieListener.onFail();
                        }
                    }

                    @Override
                    public void onHttpTaskError(HttpError error) {
                        if (OKLog.D) {
                            OKLog.d(TAG, "reqWebLogin onHttpTaskError"
                                    + error.getErrorCode() + error.getMessage());
                        }
                        initCookieSendEventBus(sceneId, ININCOOKIE_FAIL, true);
                        if (preGetWebCookieListener != null) {
                            preGetWebCookieListener.onFail();
                        }
                    }

                    @Override
                    public void onLocalError(WJErrorResult error) {
                        if (OKLog.D) {
                            OKLog.d(TAG, "reqWebLogin onLocalError"
                                    + error.getErrorCode() + error.getErrorMsg());
                        }
                        boolean ptloginOpen = error == null || error.getErrorCode() != -106;
                        initCookieSendEventBus(sceneId, ININCOOKIE_FAIL, ptloginOpen);
                        if (preGetWebCookieListener != null) {
                            preGetWebCookieListener.onFail();
                        }
                    }

                    @Override
                    public void onSuccess(String url) {
                        if (OKLog.D) {
                            OKLog.d(TAG, "reqWebLogin onSuccess url=" + url);
                        }
                        initCookieSendEventBus(sceneId, ININCOOKIE_SUCCESS, true);
                        if (preGetWebCookieListener != null) {
                            preGetWebCookieListener.onSuccess();
                        }
                    }

                    @Override
                    public void onWithinTheValidity(String url) {
                        if (OKLog.D) {
                            OKLog.d(TAG, "reqWebLogin onWithinTheValidity url =" + url);
                        }
                        initCookieSendEventBus(sceneId, ININCOOKIE_WITHINTHEVALIDITY, true);
                        if (preGetWebCookieListener != null) {
                            preGetWebCookieListener.onWithinTheValidity();
                        }
                    }
                });
        if (requested == 1) {
            WebLoginUtil.isRefreshWebCookieed = true;
        }
        if (OKLog.D) {
            OKLog.d(TAG, "ptlogin方法 返回值 requested =" + requested
                    + "  isRefreshWebCookieed =" + WebLoginUtil.isRefreshWebCookieed);
        }
    }

    /** 设置预取监听（原方法 setPreGetWebCookieListener）。 */
    public static void setPreGetWebCookieListener(PreGetWebCookieListener listener2) {
        preGetWebCookieListener = listener2;
    }

    /** 清理 cookie（无回调）（原方法 clearWebCookie(int)）。 */
    public static void clearWebCookie(int type) {
        clearWebCookie(type, null);
    }

    /** 重新登录后请求 cookie（原方法 reWebCookieLogin(int)）。 */
    public static void reWebCookieLogin(int sceneId) {
        if (OKLog.D) {
            OKLog.d(TAG, "reWebCookieLogin sceneid=" + sceneId);
        }
        reqWebCookie(sceneId);
    }

    /**
     * 清理 Web cookie（原方法 clearWebCookie(int, callback)）。
     *
     * <p>场景映射：
     * <pre>
     * 1 → "logOut:1"（登出）
     * 3 → "code3:3"（登录失效）
     * 4 → "logoutOnXApiWiMessage:4"
     * 5 → "mato:3"（manto 清理）
     * </pre>
     * 主线程且开单独线程开关 → 切 ThreadManager.light() 执行 clearLocalWebLoginStatus(type)。
     */
    public static void clearWebCookie(final int type,
                                      final ClearWebLoginInfoCallBack callback) {
        String name = Thread.currentThread().getName();
        final boolean aloneThread = CCFLoginUtil.aloneThreadSwitch();
        try {
            if (OKLog.D) {
                OKLog.d(TAG, " begin clearWebCookie threadName = " + name
                        + "; type=" + type + " ; callback=" + callback);
            }
            if (type == 1) {
                typeStr = "logOut:1";
            } else if (type == 3) {
                typeStr = "code3:3";
            } else if (type == 5) {
                typeStr = "mato:3";
            } else if (type == 4) {
                typeStr = "logoutOnXApiWiMessage:4";
            }
            final long start = System.currentTimeMillis();
            LoginReportUtil.reportClearWebCookie("appInvokeClearWebCookieStart", "",
                    "" + aloneThread, "0", typeStr, "");
            performReport("appInvokeClearWebCookieStart", 0, "", "", "",
                    "" + aloneThread, typeStr);
            if (aloneThread && !TextUtils.isEmpty(name) && name.equalsIgnoreCase("main")) {
                ThreadManager.light().post(new Runnable() {
                    @Override
                    public void run() {
                        WebLoginUtil.getWJLoginHelper().clearLocalWebLoginStatus(type);
                        long elapsed = System.currentTimeMillis() - start;
                        LoginReportUtil.reportClearWebCookie(
                                "appInvokeClearWebCookieNewThread", "",
                                "" + aloneThread, "0", typeStr, "" + elapsed);
                        performReport("appInvokeClearWebCookieNewThread", 0, "",
                                start + "_" + elapsed, "", "" + aloneThread, typeStr);
                        if (callback != null) {
                            callback.onComplete();
                        }
                    }
                }, "clearWebCookieThread");
                return;
            }
            WebLoginUtil.getWJLoginHelper().clearLocalWebLoginStatus(type);
            if (callback != null) {
                callback.onComplete();
            }
            long elapsed = System.currentTimeMillis() - start;
            LoginReportUtil.reportClearWebCookie("appInvokeClearWebCookieOld", "",
                    "" + aloneThread, "0", typeStr, "" + elapsed);
            performReport("appInvokeClearWebCookieOld", 0, "", "",
                    start + "_" + elapsed, "" + aloneThread, typeStr);
        } catch (Exception error2) {
            LoginReportUtil.reportClearWebCookie("appInvokeClearWebCookie",
                    error2.getMessage(), "" + aloneThread, "0", typeStr, "");
            error2.printStackTrace();
        }
    }
}
