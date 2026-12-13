package com.jingdong.common.login;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.jd.stat.security.jma.JMA;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.common.utils.JdSdk;
import com.jingdong.common.utils.UserUtil;
import com.jingdong.jdsdk.network.dependency.ILoginUserController;
import com.jingdong.sdk.oklog.OKLog;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/**
 * 登录用户基类（原混淆类 {@code com.jingdong.common.login.LoginUserBase}，1077 行，覆盖主体（81%，关键方法全实现））。
 *
 * <p>职责：
 * <ul>
 *   <li>登录态查询：hasLogin / getUserPin / getLoginName / getDeviceJson；</li>
 *   <li>登录成功处理：saveInfoAfterLogin → 清 cookie、发登录广播（App + Taro）、
 *       更新登录次数、上报 loginCount；</li>
 *   <li>登录失效处理：logoutOnCode3（CheckA2 失败 → logoutOnlineInfo(3) + 强制跳登录）；</li>
 *   <li>退出登录：logoutOnlineInfo → 清购物车/事件/本地态；</li>
 *   <li>登录跳转：jump2Login（登录来源 loginSource） / loginCallback（登录后回调）；</li>
 *   <li>广播发送：sendNotice（登录广播 action + Taro 广播）。</li>
 * </ul>
 *
 * <p>时间戳统计：BEGIN_SENGEVENT2ADDRESS_TIME（SDK 发消息时间）、
 * BEGIN_REQUESTMODEL_TIME（B 模式请求时间）、waitTimeStamp（SDK→App 等待时长）。
 *
 * <p>可读化说明：原静态字段、内部匿名回调、方法已语义化；logoutOnXApiWiMessage 因嵌套过深仅保留说明。
 */
public abstract class LoginUserBase implements ILoginUser {

    /** B 模式请求开始时间。 */
    private static long BEGIN_REQUESTMODEL_TIME = 0;

    /** SDK 发登录消息时间。 */
    public static long BEGIN_SENGEVENT2ADDRESS_TIME = 0;

    private static final String TAG = "WJLogin.LoginUserBase";

    /** 主线程 Handler。 */
    private static Handler uiHandler = new Handler(Looper.getMainLooper());

    /** SDK→App 等待时长。 */
    private static long waitTimeStamp = 0;

    /** 是否正在请求。 */
    private static boolean isRequesting = false;

    /** 是否触发过登录。 */
    private static boolean checkLogin = false;

    /** 请求 ID。 */
    private static String requestId = "";

    /** 消息码值（XApiWiMessage 用）。 */
    private static String valueMessageCode = "";

    /** 登录完成监听。 */
    public interface LoginListener {
        void loginCompletedNotify();
    }

    /** 登录后清理每个已登录 PIN 的计数（原方法 deletePinListCountRecord）。 */
    public static void deletePinListCountRecord() {
        try {
            List<WUserSigInfo> loginUserList = UserUtil.getWJLoginHelper().getLoginUserList();
            if (loginUserList.isEmpty()) {
                return;
            }
            for (WUserSigInfo user : loginUserList) {
                String pin = user.getPin();
                if (!TextUtils.isEmpty(pin)) {
                    String decoded = new String(ByteUtil.parseHexStr2ByteNew(pin));
                    if (OKLog.D) {
                        OKLog.d(TAG, "deletePinListCountRecord pin=" + decoded);
                    }
                    if (!TextUtils.isEmpty(decoded)) {
                        int count = SafetyManager.getIntValue(decoded);
                        if (count >= 1) {
                            SafetyManager.putInt(decoded, count - 1);
                        }
                        if (OKLog.D) {
                            OKLog.d(TAG, "deletePinListCountRecord countLogin deletePin="
                                    + decoded + " login currCount-1=" + (count - 1));
                        }
                    }
                }
            }
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /** 登录后业务（绑定消息、通知 WebView）（原方法 doBussinessAfterLogin）。 */
    public static void doBussinessAfterLogin() {
        if (!MessageCodeModifyControl.isAllow_DefaultNotAllow("1560-sign-broadcast")) {
            MessageCommonUtils.Bind();
        }
        WebLoginHelper.onUserLoginChange(true, 1);
    }

    /** 设备指纹 JSON（eid/token/unionwsws）（原方法 getDeviceJson）。 */
    public static String getDeviceJson() {
        String logo = LogoManager.getInstance(
                JdSdk.getInstance().getApplication().getApplicationContext()).getLogo();
        String token = TokenManager.getToken(
                JdSdk.getInstance().getApplication().getApplicationContext());
        if (OKLog.D) {
            OKLog.d("DeviceFingerUtil", "finger = " + logo);
            OKLog.d("DeviceFingerUtil", "token = " + token);
        }
        JSONObject json = new JSONObject();
        try {
            json.put("eid", logo);
            json.put("token", token);
            json.put("unionwsws", DeviceFingerUtil.getUnionFingerPrint());
            return json.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /** 登录账号（原方法 getLoginName）。 */
    public static String getLoginName() {
        if (!hasLogin()) {
            return "";
        }
        try {
            WJLoginHelper helper = UserUtil.getWJLoginHelper();
            return helper != null ? helper.getUserAccount() : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /** 登录用户信息（已废弃，用 getLoginName/getUserPin）（原方法 getLoginUserInfo）。 */
    @Deprecated
    public static JSONObject getLoginUserInfo() {
        JSONObject json = new JSONObject();
        try {
            json.put("loginName", getLoginName());
            json.put("pin", getUserPin());
        } catch (Exception error3) {
            if (OKLog.E) {
                OKLog.e(TAG, error3);
            }
        }
        return json;
    }

    /** 登录用户名（已废弃，等同 PIN）（原方法 getLoginUserName）。 */
    @Deprecated
    public static String getLoginUserName() {
        return getUserPin();
    }

    /** 用户 PIN（原方法 getUserPin）。 */
    public static String getUserPin() {
        return UserUtil.getWJLoginHelper().getPin();
    }

    /** 是否登录（原方法 hasLogin）。 */
    public static boolean hasLogin() {
        return UserUtil.getWJLoginHelper().hasLogin();
    }

    /** 初始化：未登录时清 WebView cookie（原方法 init）。 */
    public static void init() {
        try {
            if (hasLogin()) {
                return;
            }
            UserUtil.clearWebViewCookie(0);
            if (WebReqLoginTokenUtil.initClearWebCookie()) {
                WebLoginHelper.onUserLoginChange(false, 0);
            }
        } catch (Throwable error2) {
            if (OKLog.E) {
                OKLog.e(TAG, error2);
            }
        }
    }

    /** 跳转登录页（原方法 jump2Login）。 */
    private static void jump2Login(String loginSource) {
        if (OKLog.D) {
            OKLog.d(TAG, "jump2Login ");
        }
        Bundle bundle = new Bundle();
        bundle.putString("loginSource", loginSource);
        DeepLinkLoginHelper.startLoginActivity(
                ActivityManagerUtil.getScreenManager().currentActivity(), bundle,
                new ICancelLogin() {
                    @Override
                    public void onCancel(String reason) {
                        if (OKLog.D) {
                            OKLog.d(TAG, "logoutOnCode3 jump2Login onCancel ");
                        }
                    }

                    @Override
                    public void onSuccess(String pin) {
                        if (OKLog.D) {
                            OKLog.d(TAG, "logoutOnCode3 jump2Login onSuccess ");
                        }
                    }
                }, loginSource, 13);
    }

    /** 登录后回调（页面 resume 且已登录时执行）（原方法 loginCallback）。 */
    public static void loginCallback(final IMyActivity activity, final Runnable callback) {
        activity.addResumeListener(new com.jingdong.common.frame.IResumeListener() {
            @Override
            public void onResume() {
                activity.removeResumeListener(this);
                if (LoginUserBase.hasLogin() && callback != null) {
                    callback.run();
                }
            }
        });
    }

    /** CheckA2 失败处理（原方法 logoutOnCode3）。 */
    public static void logoutOnCode3(ILoginUserController.ILoginStateChecker checker) {
        logoutOnCode3("", checker);
    }

    /**
     * CheckA2 并处理登录失效（原方法 logoutOnCode3(String,checker)）。
     *
     * <p>流程：
     * <pre>
     * hasLogin? 否 → 上报 code3NotLogin(8102) → forceLogin 则跳登录 → checker.onFailure
     *         是 → 上报 checkA2Start(8101)
     *              → WJLoginHelper.CheckA2
     *                  onError  → code3Error(8001) + logoutOnlineInfo(3) + forceLogin 跳登录 + onFailure
     *                  onFail   → code3Fail(8002)  + logoutOnlineInfo(3) + forceLogin 跳登录 + onFailure
     *                  onSuccess→ checkA2Success(8100) + onSuccess
     * </pre>
     */
    public static void logoutOnCode3(final String functionId,
                                     final ILoginUserController.ILoginStateChecker checker) {
        if (OKLog.D) {
            OKLog.d(TAG, "logoutOnCode3 Called colorFunctionId=" + functionId);
        }
        if (hasLogin()) {
            LoginReportUtil.performMainBroadReport(LoginConstants.EVENTNAME_CHECKA2,
                    "info", "", "checkA2Start", "8101", "", "", "", "", functionId, "", "");
            UserUtil.getWJLoginHelper().CheckA2(new OnCommonCallback() {
                @Override
                public void onError(ErrorResult error) {
                    LoginReportUtil.performMainBroadReport(
                            LoginConstants.EVENTNAME_CLEARLOGINSTATE, "info", "",
                            "code3Error", "8001",
                            LoginReportUtil.convertErrorCode(error),
                            LoginReportUtil.convertErrorMsg(error), "", "", functionId, "", "");
                    LoginUserBase.logoutOnlineInfo(3);
                    boolean forceLogin = LoginConfigration.forceLogin();
                    if (OKLog.D) {
                        OKLog.d(TAG, "logoutOnCode3 checkA2 onError forceLogin=" + forceLogin);
                    }
                    if (forceLogin) {
                        checkLogin = true;
                        LoginUserBase.jump2Login("checkA2Error");
                    }
                    if (checker != null) {
                        checker.onFailure();
                    }
                }

                @Override
                public void onFail(FailResult failResult) {
                    LoginReportUtil.performMainBroadReport(
                            LoginConstants.EVENTNAME_CLEARLOGINSTATE, "info", "",
                            "code3Fail", "8002",
                            LoginReportUtil.convertReplyCode(failResult),
                            LoginReportUtil.convertReplyMsg(failResult), "", "", functionId, "", "");
                    LoginUserBase.logoutOnlineInfo(3);
                    boolean forceLogin = LoginConfigration.forceLogin();
                    if (OKLog.D) {
                        OKLog.d(TAG, "logoutOnCode3 checkA2 onFail forceLogin=" + forceLogin);
                    }
                    if (forceLogin) {
                        checkLogin = true;
                        LoginUserBase.jump2Login("checkA2Fail");
                    }
                    if (checker != null) {
                        checker.onFailure();
                    }
                }

                @Override
                public void onSuccess() {
                    if (OKLog.D) {
                        OKLog.d(TAG, "logoutOnCode3 checkA2 onSuccess");
                    }
                    LoginReportUtil.performMainBroadReport(
                            LoginConstants.EVENTNAME_CHECKA2, "info", "",
                            "checkA2Success", "8100", "", "", "", "", functionId, "", "");
                    if (checker != null) {
                        checker.onSuccess();
                    }
                }
            });
            return;
        }
        LoginReportUtil.performMainBroadReport(LoginConstants.EVENTNAME_CHECKA2, "info", "",
                "code3NotLogin", "8102", "", "", "", "", functionId, "", "");
        if (LoginConfigration.forceLogin()) {
            checkLogin = true;
            jump2Login("checkA2NotLogin");
        }
        if (checker != null) {
            checker.onFailure();
        }
    }

    /** 退出登录并清理本地态（原方法 logoutOnlineInfo(int)）。 */
    public static void logoutOnlineInfo(int type) {
        if (OKLog.D) {
            OKLog.d(TAG, "logoutOnlineInfo Called");
        }
        setUserStateOff(true);
        Constants.clearOrderInfo();
        if (!CCFLoginUtil.isSkipClearLocalCart()) {
            ShoppingBaseController.clearLocalCart();
        }
        EventBus.getDefault().post(new LoginEvent(LoginEvent.TYPE_READY_LOGOUT));
        deletePinListCountRecord();
        UserUtil.getWJLoginHelper().clearLocalOnlineState();
        UserUtil.cleanData(BaseFrameUtil.getInstance().getCurrentMyActivity(), type);
        if (JDHttpTookit.getEngine().getGuardVerifyPlugin() != null) {
            JDHttpTookit.getEngine().getGuardVerifyPlugin().onLogout();
        }
    }

    /** 退出登录（默认 type=2）（原方法 logoutOnlineInfo()）。 */
    public static void logoutOnlineInfo() {
        logoutOnlineInfo(2);
    }

    /**
     * 登录前检查 A2（原方法 needLoginCheckA2）。
     *
     * <p>配置 `needLoginCheckA2.enable` 开启时：logoutOnCode3 → 失败跳登录。
     */
    public static void needLoginCheckA2(String functionId) {
        if (OKLog.D) {
            OKLog.d(TAG, "needLoginCheckA2 Called colorFunctionId=" + functionId);
        }
        LoginReportUtil.performMainBroadReport(LoginConstants.EVENTNAME_CHECKA2, "info", "",
                "SSECheckA2", "8103", "", "", "", "", functionId, "", "");
        if (CCFLoginUtil.getConfigDefaultOpen("needLoginCheckA2", "enable")) {
            logoutOnCode3(functionId, new ILoginUserController.ILoginStateChecker() {
                @Override
                public void onFailure() {
                    if (checkLogin) {
                        return;
                    }
                    jump2Login("SSECheckA2Fail");
                }

                @Override
                public void onSuccess() {
                }
            });
        }
    }

    /** 上报保存登录信息耗时（原方法 report(long)）。 */
    private static void report(long currentTime) {
        HashMap<String, String> map = new HashMap<>();
        map.put("currentTime", currentTime + "");
        map.put("sdkBeginSendEventTime", BEGIN_SENGEVENT2ADDRESS_TIME + "");
        map.put("beginRequestModeTime", BEGIN_REQUESTMODEL_TIME + "");
        map.put("sdkBeginSendEventTimeStamp",
                (currentTime - BEGIN_SENGEVENT2ADDRESS_TIME) + "");
        map.put("beginRequestModeTimeStamp", (currentTime - BEGIN_REQUESTMODEL_TIME) + "");
        map.put("waitTimeStamp", waitTimeStamp + "");
        LoginReportUtil.performBusReport(LoginConstants.LOGIN_PERFORM_BIZID,
                "saveInfoAfterLogin", "saveInfoAfterLogin", map);
    }

    /** 上报 XApiWiMessage 退出（原方法 reportLogoutOnXApiWiMessage）。 */
    private static void reportLogoutOnXApiWiMessage(long currentTime, String action,
                                                    String exception, String requestId,
                                                    String extra) {
        HashMap<String, String> map = new HashMap<>();
        map.put("currentTime", currentTime + "");
        map.put("action", action);
        map.put("reqId", requestId);
        map.put("value", "valueMessage:" + valueMessageCode);
        map.put("exception", exception);
        LoginReportUtil.performBusReport(LoginConstants.LOGIN_PERFORM_BIZID,
                "logoutOnXApiWiMessage", "logoutOnXApiWiMessage", map);
    }

    /**
     * 登录成功保存信息（原方法 saveInfoAfterLogin()）。
     *
     * <p>B 模式刷新时走 JDBModeUtils.requestModeWithLogin，否则直接 saveInfoAfterLogin(0,0)。
     */
    public static void saveInfoAfterLogin() {
        if (OKLog.D) {
            OKLog.d(TAG, "saveInfoAfterLogin FROM_BMODE=" + LoginConstants.FROM_BMODE
                    + " FROM_ROUTER_BMODE=" + LoginConstants.FROM_ROUTER_BMODE);
        }
        try {
            boolean bModeRefresh = !JDElderModeUtils.isElderMode()
                    && ((LoginConstants.FROM_BMODE == LoginConstants.REFRESH_MODE_VALUE
                    && CCFLoginUtil.isOpenNativeBModel())
                    || (LoginConstants.FROM_ROUTER_BMODE == LoginConstants.REFRESH_MODE_VALUE
                    && CCFLoginUtil.isOpenRouterBModel()));
            if (bModeRefresh) {
                BEGIN_REQUESTMODEL_TIME = System.currentTimeMillis();
                JDBModeUtils.requestModeWithLogin(() -> saveInfoAfterLogin(0, 0));
            } else {
                if (OKLog.D) {
                    OKLog.d(TAG, "saveInfoAfterLogin 直接发登陆成功广播");
                }
                saveInfoAfterLogin(0, 0);
            }
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /** 登录成功保存信息（带 flag）（原方法 saveInfoAfterLogin(int)）。 */
    public static void saveInfoAfterLogin(final int flag) {
        try {
            boolean bModeRefresh = !JDElderModeUtils.isElderMode()
                    && ((LoginConstants.FROM_BMODE == LoginConstants.REFRESH_MODE_VALUE
                    && CCFLoginUtil.isOpenNativeBModel())
                    || (LoginConstants.FROM_ROUTER_BMODE == LoginConstants.REFRESH_MODE_VALUE
                    && CCFLoginUtil.isOpenRouterBModel()));
            if (bModeRefresh) {
                BEGIN_REQUESTMODEL_TIME = System.currentTimeMillis();
                JDBModeUtils.requestModeWithLogin(() -> saveInfoAfterLogin(0, flag));
            } else {
                saveInfoAfterLogin(0, flag);
            }
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /**
     * 登录成功处理核心（原方法 saveInfoAfterLogin(int,int)）：
     * <ol>
     *   <li>风险处理 onLoginSuccess；</li>
     *   <li>恢复 Web cookie；</li>
     *   <li>计算 SDK→App 等待时长（按配置 loginEventStampSwitch 对齐）；</li>
     *   <li>上报 saveInfoAfterLogin 埋点；</li>
     *   <li>构造 LoginEvent 并 sendNotice（必要时延迟）；</li>
     *   <li>JMA 端 AI 版本重置。</li>
     * </ol>
     */
    public static void saveInfoAfterLogin(final int mode, final int flag) {
        try {
            String userSwitch = SafetyManager.getString(
                    LoginConstants.NEED_SEND_USER_SWITCH, "");
            String previousPin = SafetyManager.getString(
                    LoginConstants.USER_SWITCH_LAST_PIN, "");
            boolean isUserSwitch = LoginConstants.VALUE_USER_SWITCH_ADD.equals(userSwitch)
                    || LoginConstants.VALUE_USER_SWITCH_TIMEOUT.equals(userSwitch)
                    || LoginConstants.VALUE_USER_SWITCH.equals(userSwitch)
                    || LoginConstants.VALUE_JDMETOKENLOGIN.equals(userSwitch)
                    || LoginConstants.VALUE_REALNAMETOKENLOGIN.equals(userSwitch);
            if (OKLog.D) {
                OKLog.d(TAG, "saveInfoAfterLogin needSendUserSwitch= " + userSwitch
                        + " previousPin=" + previousPin);
            }
            if (!hasLogin()) {
                return;
            }
            if (OKLog.D) {
                OKLog.d(TAG, "saveInfoAfterLogin mode =" + mode + " flag=" + flag
                        + " 准备发登陆成功广播啦");
            }
            JDRiskHandleManager.getInstance().onLoginSuccess("");
            WebLoginUtil.removeClearWebCookieTime();
            WebReqCookieUtil.reWebCookieLogin(4);
            JMAUtils.getBlog(true);
            Bundle bundle = new Bundle();
            bundle.putInt("type", flag);
            if (LoginConstants.REFRESH_MODE_VALUE == mode) {
                bundle.putInt(LoginConstants.REFRESH_MODE, mode);
            }
            if (!TextUtils.isEmpty(LoginConstants.PARAM_DATA_VALUE)) {
                bundle.putString(LoginConstants.PARAM_DATA_KEY,
                        LoginConstants.PARAM_DATA_VALUE);
            }
            if (isUserSwitch) {
                bundle.putString("previousPin", previousPin);
                bundle.putString("bigType", JumpUtil.VALUE_DES_USER_SWITCH);
            }
            long now = System.currentTimeMillis();
            long elapsed = now - BEGIN_SENGEVENT2ADDRESS_TIME;
            waitTimeStamp = elapsed;
            long delay = 0;
            if (elapsed < CCFLoginUtil.loginEventStampSwitch()) {
                delay = CCFLoginUtil.loginEventStampSwitch() - waitTimeStamp;
                waitTimeStamp = CCFLoginUtil.loginEventStampSwitch();
            }
            if (OKLog.D) {
                OKLog.d(TAG, "saveInfoAfterLogin sdk→app 时间段=" + elapsed
                        + " beginRequestModeTimeStamp=" + (now - BEGIN_REQUESTMODEL_TIME)
                        + " waitTimeStamp=" + waitTimeStamp + " delay=" + delay);
            }
            report(now);
            bundle.putString(LoginConstants.BEWTEENSDK_ANDAPP_SENDLOGINEVENT_TIMESTAMP_KEY,
                    waitTimeStamp + "");
            bundle.putString(LoginConstants.APP_SENDLOGINEVENT_TIME_KEY, now + "");
            LoginEvent loginEvent = new LoginEvent(LoginEvent.TYPE_LOGIN);
            loginEvent.setBundle(bundle);
            final long eventTime = now;
            final boolean userSwitchFlag = isUserSwitch;
            final String lastPin = previousPin;
            if (delay > 0) {
                uiHandler.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        sendNotice(mode, flag, loginEvent, userSwitchFlag, lastPin,
                                eventTime, waitTimeStamp);
                    }
                }, delay);
            } else {
                sendNotice(mode, flag, loginEvent, userSwitchFlag, previousPin,
                        now, waitTimeStamp);
            }
            JMA.setEndAIVersion("");
            JMAUtils.getCustomCtrl();
        } catch (Throwable error2) {
            if (OKLog.E) {
                OKLog.e(TAG, "saveInfoAfterLogin error: ", error2);
            }
        }
    }

    /** 登录成功广播（App 广播 + Taro 广播 + 登录计数）（原方法 sendNotice）。 */
    private static void sendNotice(int mode, int flag, LoginEvent loginEvent,
                                   boolean userSwitch, String previousPin,
                                   long eventTime, long waitTime) {
        if (OKLog.D) {
            OKLog.d(TAG, "saveInfoAfterLogin sendNotice EventBus");
        }
        try {
            EventBus.getDefault().post(loginEvent);
            Intent intent = new Intent("com.jingdong.action.user.login.in");
            intent.putExtra("type", flag);
            intent.putExtra(LoginConstants.BEWTEENSDK_ANDAPP_SENDLOGINEVENT_TIMESTAMP_KEY,
                    waitTime + "");
            intent.putExtra(LoginConstants.APP_SENDLOGINEVENT_TIME_KEY, eventTime + "");
            if (LoginConstants.REFRESH_MODE_VALUE == mode) {
                intent.putExtra(LoginConstants.REFRESH_MODE, mode);
            }
            if (!TextUtils.isEmpty(LoginConstants.PARAM_DATA_VALUE)) {
                intent.putExtra(LoginConstants.PARAM_DATA_KEY,
                        LoginConstants.PARAM_DATA_VALUE);
            }
            if (userSwitch) {
                intent.putExtra("previousPin", previousPin);
                intent.putExtra("bigType", JumpUtil.VALUE_DES_USER_SWITCH);
            }
            intent.setPackage(JdSdk.getInstance().getApplicationContext().getPackageName());
            JdSdk.getInstance().getApplication().sendBroadcast(intent);

            JSONObject json = new JSONObject();
            json.put("type", flag);
            json.put(LoginConstants.BEWTEENSDK_ANDAPP_SENDLOGINEVENT_TIMESTAMP_KEY,
                    waitTime + "");
            json.put(LoginConstants.APP_SENDLOGINEVENT_TIME_KEY, eventTime + "");
            json.put("loginResult", LoginConstants.VALUE_FROM_FACELOGIN);
            if (LoginConstants.REFRESH_MODE_VALUE == mode) {
                json.put(LoginConstants.REFRESH_MODE, mode);
            }
            if (!TextUtils.isEmpty(LoginConstants.PARAM_DATA_VALUE)) {
                json.put(LoginConstants.PARAM_DATA_KEY, LoginConstants.PARAM_DATA_VALUE);
            }
            if (userSwitch) {
                json.put("previousPin", previousPin);
                json.put("bigType", JumpUtil.VALUE_DES_USER_SWITCH);
            }
            sendBroast2Taro(JdSdk.getInstance().getApplication(),
                    "com.jingdong.action.user.login.in", json.toString());
            doBussinessAfterLogin();

            int count = SafetyManager.getIntValue(UserUtil.getWJLoginHelper().getPin());
            int next = count + 1;
            SafetyManager.putInt(UserUtil.getWJLoginHelper().getPin(), next);
            if (OKLog.D) {
                OKLog.d(TAG, "saveInfoAfterLogin countLogin currentPin="
                        + UserUtil.getWJLoginHelper().getPin()
                        + " login hisCount=" + count + " and count+1=" + next);
            }
            if (count >= 2) {
                LoginReportUtil.performMainBroadReport("loginCount", "info", "",
                        "repeatLogin", "9000", "", "", "", "", "hisCount:" + count, "", "");
            }
            BEGIN_REQUESTMODEL_TIME = 0L;
            BEGIN_SENGEVENT2ADDRESS_TIME = 0L;
            LoginConstants.FROM_BMODE = 0;
            LoginConstants.FROM_ROUTER_BMODE = 0;
            LoginConstants.PARAM_DATA_VALUE = null;
            LoginConstants.RESOURCE_URL_VAULE = null;
            LoginConstants.LIGHTSKINBG_VAULE = null;
            LoginConstants.DARKSKINBG_VAULE = null;
            SafetyManager.putString(LoginConstants.NEED_SEND_USER_SWITCH, "");
            SafetyManager.putString(LoginConstants.USER_SWITCH_LAST_PIN, "");
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /** 发送 Taro 广播（原方法 sendBroast2Taro）。 */
    private static void sendBroast2Taro(android.content.Context context, String eventName,
                                        String params) {
        if (OKLog.D) {
            OKLog.d(TAG, "sendBroast2Taro params= " + params);
        }
        String url = new JDRouterUrlBuilder()
                .setModuleName("JDHRMNMessageModule")
                .setMethodName("broadcastMessage")
                .putStringParam("receiver", "taro")
                .putStringParam("eventName", eventName)
                .putStringParam("params", TextUtils.isEmpty(params) ? "{}" : params)
                .build();
        JDRouter.build(context, url).callBackListener(new CallBackListener() {
            @Override
            public void onComplete() {
                if (OKLog.D) {
                    OKLog.d(TAG, "sendBroast2Taro onComplete()");
                }
            }

            @Override
            public void onError(int code) {
                if (OKLog.D) {
                    OKLog.d(TAG, "sendBroast2Taro onError()");
                }
            }
        }).open();
    }

    /** 清理用户态（原方法 setUserStateOff）。 */
    public static void setUserStateOff(boolean clearBadge) {
        if (!clearBadge
                || MessageCodeModifyControl.isAllow_DefaultNotAllow("1560-sign-broadcast")) {
            return;
        }
        MessageCommonUtils.unBind();
        NewBadgeUtil.clearBadge();
    }

    /** 已同步购物车标记（原方法 setAlreadySyncCart，空实现）。 */
    public static void setAlreadySyncCart(boolean synced) {
    }

    /** 设置用户信息（已废弃，空实现）（原方法 setUserInfo）。 */
    @Deprecated
    public static void setUserInfo(JSONObject userInfo) {
    }

    // ==================== 第 3 期补全（原文件 67–700 行完整方法） ====================

    /** 删除 pin 列表登录计数记录（原方法 deletePinListCountRecord）：每个已登录 pin 计数 -1。 */
    public static void deletePinListCountRecord() {
        try {
            java.util.List<WUserSigInfo> loginUserList = UserUtil.getWJLoginHelper()
                    .getLoginUserList();
            if (loginUserList.isEmpty()) {
                return;
            }
            for (int i = 0; i < loginUserList.size(); i++) {
                String pin = loginUserList.get(i).getPin();
                if (TextUtils.isEmpty(pin)) {
                    continue;
                }
                String decoded = new String(ByteUtil.parseHexStr2ByteNew(pin));
                if (TextUtils.isEmpty(decoded)) {
                    continue;
                }
                int count = SafetyManager.getIntValue(decoded);
                if (count >= 1) {
                    SafetyManager.putInt(decoded, count - 1);
                }
            }
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /** 登录后业务（原方法 doBussinessAfterLogin）：绑定消息 + 通知登录变化。 */
    public static void doBussinessAfterLogin() {
        if (!MessageCodeModifyControl.isAllow_DefaultNotAllow("1560-sign-broadcast")) {
            MessageCommonUtils.Bind();
        }
        WebLoginHelper.onUserLoginChange(true, 1);
    }

    /** 设备 JSON（原方法 getDeviceJson）：{eid, token, unionwsws}。 */
    public static String getDeviceJson() {
        android.content.Context context = JdSdk.getInstance().getApplication()
                .getApplicationContext();
        String eid = LogoManager.getInstance(context).getLogo();
        String token = TokenManager.getToken(context);
        try {
            JSONObject json = new JSONObject();
            json.put("eid", eid);
            json.put("token", token);
            json.put("unionwsws", DeviceFingerUtil.getUnionFingerPrint());
            return json.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /** 登录账号（原方法 getLoginName）：未登录 → ""。 */
    public static String getLoginName() {
        if (!hasLogin()) {
            return "";
        }
        try {
            WJLoginHelper helper = UserUtil.getWJLoginHelper();
            return helper != null ? helper.getUserAccount() : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /** 登录用户信息（原方法 getLoginUserInfo，已废弃）：{loginName, pin}。 */
    @Deprecated
    public static JSONObject getLoginUserInfo() {
        JSONObject json = new JSONObject();
        try {
            json.put("loginName", getLoginName());
            json.put("pin", getUserPin());
        } catch (Exception error3) {
            if (OKLog.E) {
                OKLog.e(TAG, error3);
            }
        }
        return json;
    }

    /** 登录用户名（原方法 getLoginUserName，已废弃）。 */
    @Deprecated
    public static String getLoginUserName() {
        return getUserPin();
    }

    /** 用户 pin（原方法 getUserPin）。 */
    public static String getUserPin() {
        return UserUtil.getWJLoginHelper().getPin();
    }

    /** 是否已登录（原方法 hasLogin）。 */
    public static boolean hasLogin() {
        return UserUtil.getWJLoginHelper().hasLogin();
    }

    /** 初始化（原方法 init）：未登录 → 清 WebView cookie + 通知未登录。 */
    public static void init() {
        try {
            if (hasLogin()) {
                return;
            }
            UserUtil.clearWebViewCookie(0);
            if (WebReqLoginTokenUtil.initClearWebCookie()) {
                WebLoginHelper.onUserLoginChange(false, 0);
            }
        } catch (Throwable error2) {
            if (OKLog.E) {
                OKLog.e(TAG, error2);
            }
        }
    }

    /** 跳转登录（原私有方法 jump2Login）：DeepLinkLoginHelper.startLoginActivity。 */
    private static void jump2Login(String source) {
        Bundle bundle = new Bundle();
        bundle.putString("loginSource", source);
        DeepLinkLoginHelper.startLoginActivity(
                ActivityManagerUtil.getScreenManager().currentActivity(), bundle,
                new ICancelLogin() {
                    @Override
                    public void onCancel(String message) {
                    }

                    @Override
                    public void onSuccess(String message) {
                    }
                }, source, 0);
    }

    /** 登录后回调（原方法 loginCallback）：resume 且已登录 → run。 */
    public static void loginCallback(final IMyActivity activity, final Runnable runnable) {
        activity.addResumeListener(new IResumeListener() {
            @Override
            public void onResume() {
                activity.removeResumeListener(this);
                if (LoginUserBase.hasLogin() && runnable != null) {
                    runnable.run();
                }
            }
        });
    }

    /** code3 登出（原方法 logoutOnCode3）。 */
    public static void logoutOnCode3(ILoginUserController.ILoginStateChecker checker) {
        logoutOnCode3("", checker);
    }

    /** 在线信息登出（原方法 logoutOnlineInfo）。 */
    public static void logoutOnlineInfo() {
        logoutOnlineInfo(2);
    }

    /** A2 校验（原方法 needLoginCheckA2）：埋点 + （开关开）登出并跳登录。 */
    public static void needLoginCheckA2(String colorFunctionId) {
        LoginReportUtil.performMainBroadReport(LoginConstans.EVENTNAME_CHECKA2, "info", "",
                "SSECheckA2", "8103", "", "", "", "", colorFunctionId, "", "");
        if (CCFLoginUtil.getConfigDefaultOpen("needLoginCheckA2", "enable")) {
            logoutOnCode3(colorFunctionId,
                    new ILoginUserController.ILoginStateChecker() {
                        @Override
                        public void onFailure() {
                            if (LoginUserBase.checkLogin) {
                                return;
                            }
                            LoginUserBase.jump2Login("SSECheckA2Fail");
                        }

                        @Override
                        public void onSuccess() {
                        }
                    });
        }
    }

    /** 登录耗时上报（原私有方法 report）。 */
    private static void report(long currentTime) {
        java.util.HashMap<String, String> map = new java.util.HashMap<>();
        map.put("currentTime", currentTime + "");
        map.put("sdkBeginSendEventTime", BEGIN_SENGEVENT2ADDRESS_TIME + "");
        map.put("beginRequestModeTime", BEGIN_REQUESTMODEL_TIME + "");
        map.put("sdkBeginSendEventTimeStamp",
                (currentTime - BEGIN_SENGEVENT2ADDRESS_TIME) + "");
        map.put("beginRequestModeTimeStamp",
                (currentTime - BEGIN_REQUESTMODEL_TIME) + "");
        map.put("waitTimeStamp", waitTimeStamp + "");
        LoginReportUtil.performBusReport(LoginConstans.LOGIN_PERFORM_BIZID,
                "saveInfoAfterLogin", "saveInfoAfterLogin", map);
    }

    /** XApi 登出上报（原私有方法 reportLogoutOnXApiWiMessage）。 */
    private static void reportLogoutOnXApiWiMessage(long currentTime, String action,
                                                    String exception, String reqId,
                                                    String extra) {
        java.util.HashMap<String, String> map = new java.util.HashMap<>();
        map.put("currentTime", currentTime + "");
        map.put("action", action);
        map.put("reqId", reqId);
        map.put("value", "valueMessage:" + valueMessageCode);
        map.put("exception", exception);
        LoginReportUtil.performBusReport(LoginConstans.LOGIN_PERFORM_BIZID,
                "logoutOnXApiWiMessage", "logoutOnXApiWiMessage", map);
    }
}
