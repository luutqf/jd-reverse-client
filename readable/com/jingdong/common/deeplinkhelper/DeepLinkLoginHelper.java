package com.jingdong.common.deeplinkhelper;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.jingdong.common.ActivityManagerUtil;
import com.jingdong.common.AppProperties;
import com.jingdong.common.login.BusinessRegistObserverManager;
import com.jingdong.common.login.CCFLoginUtil;
import com.jingdong.common.login.CountryUtil;
import com.jingdong.common.login.DialogLoginUtil;
import com.jingdong.common.login.IBusinessRegist;
import com.jingdong.common.login.ILogin;
import com.jingdong.common.login.IRegist;
import com.jingdong.common.login.LoginConfigration;
import com.jingdong.common.login.LoginConstans;
import com.jingdong.common.login.LoginObserverManager;
import com.jingdong.common.login.LoginParamsManager;
import com.jingdong.common.login.LoginReportUtil;
import com.jingdong.common.login.LoginRouterParamObject;
import com.jingdong.common.login.LoginUserBase;
import com.jingdong.common.login.MobileLoginUtil;
import com.jingdong.common.login.RegistObserverManager;
import com.jingdong.common.unification.router.CallBackWithReturnListener;
import com.jingdong.common.unification.router.JDRouter;
import com.jingdong.common.unification.router.builder.RouterEntry;
import com.jingdong.common.utils.JMAUtils;
import com.jingdong.common.utils.UserUtil;
import com.jingdong.common.weixin.WeiXinConstant;
import com.jingdong.corelib.utils.Log;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.mta.JDMtaUtils;
import com.jingdong.pdj.libcore.utils.HourlyCrashUtils;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;
import com.jingdong.sdk.eldermode.util.JDElderModeUtils;
import com.jingdong.sdk.oklog.OKLog;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.wjlogin.onekey.sdk.util.MobileDeviceUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 登录 DeepLink 路由（原混淆类 {@code com.jingdong.common.deeplinkhelper.DeepLinkLoginHelper}，1328 行）。
 *
 * <p>京东登录链路的**路由总入口**：接收外部 URL/推送/运营位的 {@code jingdong://} 跳转，
 * 解析参数、校验登录态、按 host 分派到登录/注册/扫码/账号切换/微信授权等 Activity。
 *
 * <h3>关键 host</h3>
 * <pre>
 * HOST_LOGININ              登录页（LoginActivity）
 * HOST_SCAN_CODE_LOGIN_ACTIVITY 扫码登录
 * HOST_REGISTER_ACTIVITY    注册页
 * HOST_BUSINESS_REGISTER    商业注册
 * </pre>
 *
 * <h3>登录链路</h3>
 * <pre>
 * startLoginActivity(ctx, bundle)
 *   → checkActive / isLoging / isEnterLoginActivity（防重入）
 *   → getSecurityPhone + initAuthn（一键登录）
 *   → performRouterParams（参数 + 登录态）→ jump2Router（RouterEntry）
 *   → startActivityDirect(ctx, host, bundle, reqCode) → LoginActivity
 *   → toLogin / toLoginWebView（H5 分支）→ toNewLogin（新流程）
 * </pre>
 *
 * <h3>方法矩阵（42 个方法）</h3>
 * <table border="1">
 * <tr><th>分组</th><th>方法</th><th>语义</th></tr>
 * <tr><td>入口</td><td>startLoginActivity / ForResult</td><td>启动登录页</td></tr>
 * <tr><td>入口</td><td>startRegisterActivity / ForResult</td><td>启动注册页</td></tr>
 * <tr><td>入口</td><td>startScanLoginActivity / ForResult / ForPush</td><td>扫码登录</td></tr>
 * <tr><td>入口</td><td>startBusinessRegisterActivity</td><td>商业注册</td></tr>
 * <tr><td>入口</td><td>startUserSwitchActivity / startWXAuthCheckActivity</td><td>账号切换/微信授权</td></tr>
 * <tr><td>跳转</td><td>toLogin / toLoginWebView / toNewLogin</td><td>登录跳转核心（原生/H5/新流程）</td></tr>
 * <tr><td>路由</td><td>performRouterParams / jump2Router / getClassPath</td><td>参数解析 + RouterEntry 构建</td></tr>
 * <tr><td>状态</td><td>isLoging / isEnterLoginActivity / isTopActivity / checkActive</td><td>防重入与登录态</td></tr>
 * <tr><td>辅助</td><td>getSecurityPhone / initAuthn / checkWX / getLaunchLoginRouterSwitch</td><td>一键登录与开关</td></tr>
 * <tr><td>埋点</td><td>performBusReport / sendBaoguangAction / enterLoginRepeated</td><td>登录业务/曝光埋点</td></tr>
 * </table>
 *
 * <p>可读化说明：方法已加中文语义注释；方法名保留原样（路由入口 API 对外可见）。
 */
public class DeepLinkLoginHelper {
    private static final String TAG = "WJLoginDeepLinkLoginHelper";
    private static Handler handler = new Handler(Looper.getMainLooper());
    private static boolean isLogining = false;
    private static LoginParamsManager sLoginParamsManager;

    /** 登录完成后的 active 校验（onComplete 回调） */
    private static void checkActive(Bundle bundle) {
        if (bundle == null || TextUtils.isEmpty(bundle.getString(LoginConstans.RESOURCE_URL_KEY)) || !isEnterLoginActivity() || !OKLog.D) {
            return;
        }
        OKLog.d(TAG, "checkActive return");
    }

    /** 微信登录可用性检查 */
    private static boolean checkWX(Context context) {
        return WXAPIFactory.createWXAPI(context, WeiXinConstant.getWXappId()).getWXAppSupportAPI() > 0;
    }

    /** 关闭/清理路由临时资源 */
    private static void closeRes() {
        LoginParamsManager loginParamsManager = sLoginParamsManager;
        if (loginParamsManager != null) {
            loginParamsManager.closeRes();
            sLoginParamsManager = null;
        }
    }

    /** 重复进入登录页处理（埋点 + 跳转拦截） */
    private static void enterLoginRepeated(Context context, String text2) {
        if (CCFLoginUtil.getConfigDefaultOpen(CCFLoginUtil.CONFIGNAME_ENTERLOGIN_REPEATED, "enable")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (LoginConstans.enterTimestamps == null) {
                LoginConstans.enterTimestamps = new ArrayList();
            }
            LoginConstans.enterTimestamps.add(Long.valueOf(jCurrentTimeMillis));
            String stringConfig = CCFLoginUtil.getStringConfig(CCFLoginUtil.CONFIGNAME_ENTERLOGIN_FREQUENCY, "time", CCFLoginUtil.DEFAULT_ENTERLOGIN_TIME);
            long value = 60000;
            try {
                if (!TextUtils.isEmpty(stringConfig)) {
                    value = Long.parseLong(stringConfig);
                }
            } catch (Exception error11) {
                error11.printStackTrace();
            }
            long value12 = jCurrentTimeMillis - value;
            Iterator<Long> it = LoginConstans.enterTimestamps.iterator();
            while (it.hasNext()) {
                if (it.next().longValue() < value12) {
                    it.remove();
                }
            }
            int size = LoginConstans.enterTimestamps.size();
            if (OKLog.D) {
                OKLog.d(TAG, "enterLoginRepeated 进入次数: " + size);
            }
            String stringConfig2 = CCFLoginUtil.getStringConfig(CCFLoginUtil.CONFIGNAME_ENTERLOGIN_FREQUENCY, CCFLoginUtil.KEY_ENTERLOGIN_THRESHOLD, "5");
            int index = 5;
            try {
                if (!TextUtils.isEmpty(stringConfig2)) {
                    index = Integer.parseInt(stringConfig2);
                }
            } catch (Exception error12) {
                error12.printStackTrace();
            }
            if (OKLog.D) {
                OKLog.d(TAG, "enterLoginRepeated count= " + size + ", threshold=" + index);
            }
            if (size >= index) {
                String name = context.getClass().getName();
                LoginReportUtil.performMainBroadReport(LoginConstans.EVENTNAME_ABNORMAL, "info", name, "loginRapidRepeatedAttempts", "9000", "", "count:" + size, "", "time:" + value + ";threshold:" + index, "loginSource:" + text2, "", "");
                LoginConstans.enterTimestamps.clear();
            }
        }
    }

    /** 按 host 映射登录/注册 Activity 类路径 */
    private static String getClassPath(String text2) {
        if (TextUtils.equals(DeepLinkCommonHelper.HOST_LOGININ, text2)) {
            return LoginConstans.LOGINACTIVITY_PATH;
        }
        if (TextUtils.equals("elderloginin", text2)) {
            return "com.jd.lib.login.elder.LoginElderActivity";
        }
        if (TextUtils.equals("newloginin", text2)) {
            return "com.jd.lib.login.NewLoginActivity";
        }
        if (TextUtils.equals(DeepLinkCommonHelper.HOST_SCAN_CODE_LOGIN_ACTIVITY, text2)) {
            return "com.jd.lib.login.ScanCodeLoginActivity";
        }
        if (TextUtils.equals("registeractivity", text2)) {
            return "com.jd.lib.login.RegisterActivity";
        }
        if (TextUtils.equals("busregisteractivity", text2)) {
            return "com.jd.lib.login.businessRegist.BusRegistPhoneNumActivity";
        }
        if (TextUtils.equals("accountSwitch", text2)) {
            return "com.jd.lib.login.UserSwitchActivity";
        }
        if (TextUtils.equals("wxauthcheckactivity", text2)) {
            return "com.jd.lib.login.WXAuthCheckActivity";
        }
        return TextUtils.equals("loginwebactivity", text2) ? "com.jingdong.app.mall.login.LoginWebActivity" : LoginConstans.LOGINACTIVITY_PATH;
    }

    /** 按 host 映射 JoyAI 登录 Activity 类路径 */
    private static String getJoyClassPath(String text2) {
        return getClassPath(text2);
    }

    /** 启动登录路由开关（CCFLoginUtil） */
    private static boolean getLaunchLoginRouterSwitch() {
        return CCFLoginUtil.getConfigDefaultClose(CCFLoginUtil.CONFIGNAME_LAUNCHLOGIN_ROUTER, "enable");
    }

    /** 从 Bundle 读取安全手机号（一键登录） */
    private static void getSecurityPhone(Bundle bundle, Context context) {
        try {
            boolean zCanGoToTelecom = MobileLoginUtil.canGoToTelecom();
            boolean flag = CCFLoginUtil.isOpenChinaMobileLoginSwitch() && "CM".equals(MobileDeviceUtil.getOperateType(JdSdk.getInstance().getApplication()));
            boolean zCanGoToUnicom = MobileLoginUtil.canGoToUnicom();
            if (!TextUtils.isEmpty(CountryUtil.publicCountryJson)) {
                CountryUtil.pageloginGetcountrycodebyipSuccess = true;
            }
            if ((!CCFLoginUtil.newOnewKeyLoginSwitch() || ((!flag && !zCanGoToTelecom && !zCanGoToUnicom) || !MobileLoginUtil.checkPreGetMobile())) && (!CCFLoginUtil.newWXLoginSwitch() || !CCFLoginUtil.isOpenWX() || !checkWX(context) || JDElderModeUtils.isElderMode())) {
                toLogin(bundle, null, context);
                return;
            }
            toNewLogin(bundle, null, context);
        } catch (Exception unused) {
            if (Log.D) {
                Log.d(TAG, "getSecurityPhone Exception");
            }
        }
    }

    /** 初始化运营商 AuthnHelper（一键登录） */
    private static void initAuthn(Bundle bundle, Context context) {
        Bundle bundle2;
        try {
            LoginParamsManager loginParamsManager = sLoginParamsManager;
            if (loginParamsManager != null && (bundle2 = loginParamsManager.getBundle()) != null) {
                String string = bundle2.getString(LoginConstans.PARAM_DATA_KEY);
                if (TextUtils.isEmpty(string)) {
                    LoginConstans.PARAM_DATA_VALUE = null;
                } else {
                    LoginConstans.PARAM_DATA_VALUE = string;
                }
                String string2 = bundle2.getString(LoginConstans.JUMP_DES, "");
                String string3 = bundle2.getString(LoginConstans.KEY_BUS_FLAG);
                if (TextUtils.isEmpty(bundle2.getString("fromUserSwitch", ""))) {
                    UserUtil.getWJLoginHelper().setFromUserSwitch(false);
                }
                if (LoginConstans.BUS_FROMEGG.equals(string3)) {
                    toLogin(bundle, null, context);
                    return;
                } else if (!TextUtils.isEmpty(string2) && (LoginConstans.JUMP_MSGCODE_FRAGMENT.equals(string2) || LoginConstans.JUMP_NEW_LOGIN_FRAGMENT.equals(string2))) {
                    toLogin(bundle, null, context);
                    return;
                }
            }
            getSecurityPhone(bundle, context);
        } catch (Exception unused) {
        }
    }

    /** 是否正在进入登录 Activity（防重入） */
    private static boolean isEnterLoginActivity() {
        return UserUtil.getWJLoginHelper().isEnterLogined();
    }

    /** 是否登录中（isLogining 状态） */
    private static boolean isLoging() {
        try {
            if (CCFLoginUtil.loginLaunchSwitch()) {
                return isTopActivity("com.jd.lib.login.LoginActivity;com.jd.lib.login.NewLoginActivity;com.jd.lib.login.ChinaMobileLoginActivity;com.jd.lib.login.RegisterActivity;com.jd.lib.login.InputMessageCodeActivity;com.jd.lib.login.RegisterConfirmBindActivty;com.jd.lib.login.SetPasswordActivity;com.jd.lib.login.unit.sms.SMSCheckActivity;com.jd.lib.login.OneKeyRegisterActivity;com.jd.lib.login.RegisterVoiceCheckActivity;com.jd.lib.login.OneKeyBindActivity;com.jd.lib.login.UnionBindLoginActivity;com.jd.lib.login.elder.LoginElderActivity;com.jd.lib.login.country.CountryListActivity;com.jd.lib.login.businessRegist.BusRegistPhoneNumActivity;com.jd.lib.login.businessRegist.BusRegistBindedListActivity;com.jd.lib.login.businessRegist.BusRegistSetPwdActivity");
            }
            return false;
        } catch (Exception unused) {
            if (!OKLog.D) {
                return false;
            }
            OKLog.d(TAG, "isLogining Exception");
            return false;
        }
    }

    /** 指定 Activity 是否处于栈顶 */
    public static boolean isTopActivity(String text2) {
        Activity activityCurrentActivity = ActivityManagerUtil.getScreenManager().currentActivity();
        if (activityCurrentActivity == null) {
            return false;
        }
        String name = activityCurrentActivity.getClass().getName();
        if (OKLog.D) {
            OKLog.d(TAG, "isLogining currentActivity =" + name);
        }
        return text2.contains(name);
    }

    /** 跳转路由（RouterEntry 参数 + 登录/注册回调） */
    private static void jump2Router(Context context, String text2, Bundle bundle, ILogin iLogin, IRegist iRegist, IBusinessRegist iBusinessRegist, String text22, int index, int index12) {
        try {
            String strBuild = JDRouter.to("LaunchLoginRouter", text2).build();
            JDRouter.build(context, strBuild).setRouterEntry(performRouterParams(bundle, iLogin, iRegist, iBusinessRegist, text22, index, index12)).callBackListener(new CallBackWithReturnListener() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkLoginHelper.1
                @Override // com.jingdong.common.unification.router.CallBackListener
                public void onComplete() {
                    if (OKLog.D) {
                        OKLog.d(DeepLinkLoginHelper.TAG, "jump2Router  onComplete");
                    }
                }

                @Override // com.jingdong.common.unification.router.CallBackListener
                public void onError(int index13) {
                    if (OKLog.D) {
                        OKLog.d(DeepLinkLoginHelper.TAG, "jump2Router onError(int errorCode)=" + index13);
                    }
                }

                @Override // com.jingdong.common.unification.router.CallBackWithReturnListener
                public void onComplete(Object obj) {
                    if (OKLog.D) {
                        OKLog.d(DeepLinkLoginHelper.TAG, "jump2Router onComplete(Object value) ");
                    }
                }
            }).open();
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }

    /** 登录业务埋点上报 */
    private static void performBusReport(Context context, Bundle bundle, String text2, String text22, String text3) {
        String text4;
        try {
            String name = context.getClass().getName();
            boolean zHasLogin = LoginUserBase.hasLogin();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("bundleData[");
            if (bundle != null) {
                text4 = "";
                for (String text5 : bundle.keySet()) {
                    Object obj = bundle.get(text5);
                    if (OKLog.D) {
                        OKLog.d(TAG, "bundleData key=" + text5 + "; value=" + obj);
                    }
                    if ("loginSource".equalsIgnoreCase(text5)) {
                        text4 = (String) obj;
                    }
                    sb2.append("key:");
                    sb2.append(text5);
                    sb2.append(";value:");
                    sb2.append(obj);
                    sb2.append(" | ");
                }
            } else {
                text4 = "";
            }
            sb2.append("]");
            LoginReportUtil.LOGIN_SOURCE = text4;
            HashMap map = new HashMap();
            map.put("bundleData", sb2.toString());
            map.put("sourcePage", name);
            map.put("hasLogin", zHasLogin + "");
            map.put("action", text3);
            LoginReportUtil.performBusReport(LoginConstans.LOGIN_PERFORM_BIZID, text22, text2, map);
        } catch (Exception unused) {
        }
    }

    /** 构建 RouterEntry（参数解析 + 登录态校验） */
    private static RouterEntry performRouterParams(Bundle bundle, ILogin iLogin, IRegist iRegist, IBusinessRegist iBusinessRegist, String text2, int index, int index12) {
        RouterEntry routerEntry = new RouterEntry();
        LoginRouterParamObject loginRouterParamObject = new LoginRouterParamObject();
        if (bundle != null) {
            loginRouterParamObject.setBundle(bundle);
        }
        if (iLogin != null) {
            loginRouterParamObject.setLogin(iLogin);
        }
        if (iRegist != null) {
            loginRouterParamObject.setRegist(iRegist);
        }
        if (iBusinessRegist != null) {
            loginRouterParamObject.setBusRegist(iBusinessRegist);
        }
        if (!TextUtils.isEmpty(text2)) {
            loginRouterParamObject.setCalltag(text2);
        }
        loginRouterParamObject.setIntentFlag(index);
        loginRouterParamObject.setRequestCode(index12);
        routerEntry.extraData(loginRouterParamObject);
        return routerEntry;
    }

    /** 曝光埋点（baoguang） */
    private static void sendBaoguangAction(String text2, String text22, String text3) {
        String text4;
        JSONObject json2 = new JSONObject();
        String text5 = "NewLogin";
        try {
            json2.put("LoginPage", text22);
            json2.put("LoginSource", text3);
            if ("OneLogin".equals(text22)) {
                text5 = "PhoneLogin_Unite";
                if (LoginConstans.TELECOM_LOGIN_OPERATETYPE.equals("CM")) {
                    text4 = "0";
                } else if (LoginConstans.TELECOM_LOGIN_OPERATETYPE.equals("CU")) {
                    text4 = "1";
                } else if (LoginConstans.TELECOM_LOGIN_OPERATETYPE.equals("CT")) {
                    text4 = "2";
                }
                json2.put("Operator", text4);
            }
        } catch (JSONException error11) {
            error11.printStackTrace();
        }
        JDMtaUtils.sendExposureDataWithExt(JdSdk.getInstance().getApplication(), text2, "", text5, "", TAG, json2.toString(), null);
    }

    /** 直接启动 Activity（host → 类路径） */
    private static void startActivityDirect(Context context, String text2, Bundle bundle, int index) {
        try {
            String classPath = getClassPath(text2);
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(context, classPath));
            intent.setFlags(index);
            if (bundle != null) {
                intent.putExtras(bundle);
            }
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
        } catch (Exception error11) {
            HourlyCrashUtils.postException(error11);
        }
    }

    /** 带结果启动 Activity */
    private static void startActivityForResult(Activity activity, String text2, Bundle bundle, int index, int index12) {
        try {
            String classPath = getClassPath(text2);
            Intent intent = new Intent();
            intent.setFlags(index12);
            intent.setComponent(new ComponentName(activity, classPath));
            if (bundle != null) {
                intent.putExtras(bundle);
            }
            activity.startActivityForResult(intent, index);
        } catch (Exception error11) {
            HourlyCrashUtils.postException(error11);
        }
    }

    /** 启动商业注册页（IBusinessRegist 回调） */
    public static void startBusinessRegisterActivity(Context context, Bundle bundle, IBusinessRegist iBusinessRegist, String text2) {
        try {
            if (getLaunchLoginRouterSwitch()) {
                jump2Router(context, "startBusinessRegisterActivity", bundle, null, null, null, text2, 0, 0);
                return;
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            if (AppProperties.isWaiMaiApp() || AppProperties.isDaoJiaApp()) {
                startActivityDirect(context, "busregisteractivity", bundle, 0);
            } else if (LoginConfigration.launchCommonLogin()) {
                startJoyAIActivityDirect(context, "busregisteractivity", bundle, 0);
            } else {
                DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host("busregisteractivity").toString(), bundle);
            }
            BusinessRegistObserverManager.getInstance().registerRegistListener(iBusinessRegist, text2);
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }

    /** 直接启动 JoyAI 登录页 */
    private static void startJoyAIActivityDirect(Context context, String text2, Bundle bundle, int index) {
        try {
            if (OKLog.D) {
                OKLog.d(TAG, "startJoyAIActivityDirect");
            }
            String joyClassPath = getJoyClassPath(text2);
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(context, joyClassPath));
            intent.setFlags(index);
            if (bundle != null) {
                intent.putExtras(bundle);
            }
            if (!(context instanceof Activity)) {
                intent.addFlags(index);
            }
            context.startActivity(intent);
        } catch (Exception error11) {
            HourlyCrashUtils.postException(error11);
        }
    }

    /** 带结果启动 JoyAI 登录页 */
    private static void startJoyAIActivityForResult(Activity activity, String text2, Bundle bundle, int index, int index12) {
        try {
            String joyClassPath = getJoyClassPath(text2);
            Intent intent = new Intent();
            intent.setFlags(index12);
            intent.setComponent(new ComponentName(activity, joyClassPath));
            if (bundle != null) {
                intent.putExtras(bundle);
            }
            activity.startActivityForResult(intent, index);
        } catch (Exception error11) {
            HourlyCrashUtils.postException(error11);
        }
    }

    /** 启动登录页（核心入口） */
    public static void startLoginActivity(Context context, Bundle bundle) {
        String string;
        boolean zEquals;
        if (OKLog.D) {
            OKLog.d(TAG, "startLoginActivity1");
        }
        try {
            boolean zHasLogin = LoginUserBase.hasLogin();
            if (getLaunchLoginRouterSwitch()) {
                if (!zHasLogin) {
                    performBusReport(context, bundle, "", "startLoginActivityRouter", "startLoginActivity");
                }
                jump2Router(context, "startLoginActivity", bundle, null, null, null, "", 0, 0);
                return;
            }
            LoginConstans.LOGIN_SOURCE = null;
            String string2 = "0";
            if (bundle != null) {
                zEquals = TextUtils.equals("1", bundle.getString("forceShowLogin", "0"));
                string = bundle.getString("fromUserSwitch", "");
                string2 = bundle.getString("needPopLogin", "0");
            } else {
                string = "";
                zEquals = false;
            }
            if (OKLog.D) {
                OKLog.d(TAG, "startLoginActivity1 needPopLogin=" + string2);
                OKLog.d(TAG, "startLoginActivity1 jumpResource=" + string);
            }
            if (TextUtils.isEmpty(string) && zHasLogin) {
                return;
            }
            if (!zEquals && isLoging()) {
                performBusReport(context, bundle, "", "isLoginingOld", "startLoginActivity");
                return;
            }
            checkActive(bundle);
            if (CCFLoginUtil.isEnableH5OpenDialogLogin() && "1".equals(string2) && context != null && (context instanceof Activity)) {
                performBusReport(context, bundle, "", "dialogLoginOld", "startLoginActivity");
                DialogLoginUtil.getInstance().showDialog((Activity) context, bundle);
                return;
            }
            LoginConstans.FROM_BMODE = 0;
            LoginConstans.FROM_ROUTER_BMODE = 0;
            if (bundle != null) {
                LoginConstans.FROM_BMODE = bundle.getInt(LoginConstans.NEED_REFRESH_MODE, 0);
            }
            startLoginActivity(context, bundle, null, "");
        } catch (Exception error11) {
            performBusReport(context, bundle, "", "exception", "startLoginActivity");
            error11.printStackTrace();
        }
    }

    /** 带结果启动登录页 */
    public static void startLoginActivityForResult(Activity activity, Bundle bundle, int index) {
        String string;
        boolean zEquals;
        if (OKLog.D) {
            OKLog.d(TAG, "startLoginActivityForResult");
        }
        try {
            boolean zHasLogin = LoginUserBase.hasLogin();
            if (getLaunchLoginRouterSwitch()) {
                if (!zHasLogin) {
                    performBusReport(activity, bundle, "", "startLoginActivityRouter", "startLoginActivityForResult");
                }
                jump2Router(activity, "startLoginActivityForResult", bundle, null, null, null, "", 0, index);
                return;
            }
            LoginConstans.LOGIN_SOURCE = null;
            if (bundle != null) {
                zEquals = TextUtils.equals("1", bundle.getString("forceShowLogin", "0"));
                string = bundle.getString("fromUserSwitch", "");
            } else {
                string = "";
                zEquals = false;
            }
            if (OKLog.D) {
                OKLog.d(TAG, "startLoginActivity4 jumpResource=" + string);
            }
            if (TextUtils.isEmpty(string) && zHasLogin) {
                return;
            }
            if (zEquals || !isLoging()) {
                checkActive(bundle);
                LoginConstans.FROM_BMODE = 0;
                LoginConstans.FROM_ROUTER_BMODE = 0;
                if (bundle != null) {
                    LoginConstans.FROM_BMODE = bundle.getInt(LoginConstans.NEED_REFRESH_MODE, 0);
                    if (!TextUtils.isEmpty(bundle.getString("login_tag_familyNumber", ""))) {
                        String text2 = DeepLinkCommonHelper.HOST_LOGININ;
                        if (JDElderModeUtils.isElderMode()) {
                            text2 = "elderloginin";
                        }
                        if (!AppProperties.isWaiMaiApp() && !AppProperties.isDaoJiaApp()) {
                            if (LoginConfigration.launchCommonLogin()) {
                                startJoyAIActivityForResult(activity, text2, bundle, index, 0);
                                return;
                            } else {
                                DeepLinkDispatch.startActivityForResult(activity, new DeepLinkUri.Builder().scheme("jingdong").host(text2).toString(), bundle, index);
                                return;
                            }
                        }
                        startActivityForResult(activity, text2, bundle, index, 0);
                        return;
                    }
                }
                sLoginParamsManager = new LoginParamsManager(activity, bundle, index, 2);
                initAuthn(bundle, activity);
            }
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }

    /** 启动注册页 */
    public static void startRegisterActivity(Context context, Bundle bundle) {
        try {
            if (getLaunchLoginRouterSwitch()) {
                jump2Router(context, "startRegisterActivity", bundle, null, null, null, "", 0, 0);
                return;
            }
            LoginConstans.FROM_BMODE = 0;
            LoginConstans.FROM_ROUTER_BMODE = 0;
            if (bundle != null) {
                LoginConstans.FROM_BMODE = bundle.getInt(LoginConstans.NEED_REFRESH_MODE, 0);
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putInt("isDirectToRegister", 1);
            if (!AppProperties.isWaiMaiApp() && !AppProperties.isDaoJiaApp()) {
                if (LoginConfigration.launchCommonLogin()) {
                    startJoyAIActivityDirect(context, "registeractivity", bundle, 0);
                    return;
                } else {
                    DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host("registeractivity").toString(), bundle);
                    return;
                }
            }
            startActivityDirect(context, "registeractivity", bundle, 0);
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }

    /** 带结果启动注册页 */
    public static void startRegisterActivityForResult(Activity activity, Bundle bundle, int index) {
        try {
            if (getLaunchLoginRouterSwitch()) {
                jump2Router(activity, "startRegisterActivityForResult", bundle, null, null, null, "", 0, index);
                return;
            }
            LoginConstans.FROM_BMODE = 0;
            LoginConstans.FROM_ROUTER_BMODE = 0;
            if (bundle != null) {
                LoginConstans.FROM_BMODE = bundle.getInt(LoginConstans.NEED_REFRESH_MODE, 0);
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putInt("isDirectToRegister", 1);
            if (AppProperties.isWaiMaiApp() || AppProperties.isDaoJiaApp()) {
                startActivityForResult(activity, "registeractivity", bundle, index, 0);
            } else if (LoginConfigration.launchCommonLogin()) {
                startJoyAIActivityForResult(activity, "registeractivity", bundle, index, 0);
            } else {
                DeepLinkDispatch.startActivityForResult(activity, new DeepLinkUri.Builder().scheme("jingdong").host("registeractivity").toString(), bundle, index);
            }
            RegistObserverManager.getInstance().registerRegistListener(null, "");
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void startScanCodeLoginForPush(Context context, Bundle bundle, int index) {
        if (bundle != null) {
            try {
                JSONObject json2 = new JSONObject(bundle.getString("key"));
                String strOptString = json2.optString("qrCodeKey");
                if (TextUtils.equals("qrPhoneLogin", json2.optString("action")) && !TextUtils.isEmpty(strOptString)) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("key", strOptString);
                    bundle2.putBoolean("fromPush", true);
                    if (AppProperties.isWaiMaiApp() || AppProperties.isDaoJiaApp()) {
                        startActivityDirect(context, DeepLinkCommonHelper.HOST_SCAN_CODE_LOGIN_ACTIVITY, bundle2, index);
                    } else if (LoginConfigration.launchCommonLogin()) {
                        startJoyAIActivityDirect(context, DeepLinkCommonHelper.HOST_SCAN_CODE_LOGIN_ACTIVITY, bundle2, index);
                    } else {
                        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(DeepLinkCommonHelper.HOST_SCAN_CODE_LOGIN_ACTIVITY).toString(), bundle2, index);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /** 启动扫码登录页 */
    public static void startScanLoginActivity(Context context, Bundle bundle) {
        if (OKLog.D) {
            OKLog.d(TAG, "startScanLoginActivity");
        }
        try {
            performBusReport(context, bundle, "", "startScanLogin", "startScanLoginActivity");
            if (getLaunchLoginRouterSwitch()) {
                performBusReport(context, bundle, "", "startScanLoginActivityRouter", "startScanLoginActivity");
                jump2Router(context, "startScanLoginActivity", bundle, null, null, null, "", 0, 0);
                return;
            }
            if (AppProperties.isWaiMaiApp() || AppProperties.isDaoJiaApp()) {
                startActivityDirect(context, DeepLinkCommonHelper.HOST_SCAN_CODE_LOGIN_ACTIVITY, bundle, 0);
            } else if (LoginConfigration.launchCommonLogin()) {
                startJoyAIActivityDirect(context, DeepLinkCommonHelper.HOST_SCAN_CODE_LOGIN_ACTIVITY, bundle, 0);
            } else {
                DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(DeepLinkCommonHelper.HOST_SCAN_CODE_LOGIN_ACTIVITY).toString(), bundle);
            }
            performBusReport(context, bundle, "", "startScanLoginActivityOld", "startScanLoginActivity");
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }

    /** 带结果启动扫码登录页 */
    public static void startScanLoginActivityForResult(Activity activity, Bundle bundle, int index) {
        if (OKLog.D) {
            OKLog.d(TAG, "startScanLoginActivityForResult");
        }
        try {
            performBusReport(activity, bundle, "", "startScanLogin", "startScanLoginActivityWithReqCode");
            if (getLaunchLoginRouterSwitch()) {
                performBusReport(activity, bundle, "", "startScanLoginActivityRouter", "startScanLoginActivityWithReqCode");
                jump2Router(activity, "startScanLoginActivityForResult", bundle, null, null, null, "", 0, index);
                return;
            }
            if (AppProperties.isWaiMaiApp() || AppProperties.isDaoJiaApp()) {
                startActivityForResult(activity, DeepLinkCommonHelper.HOST_SCAN_CODE_LOGIN_ACTIVITY, bundle, index, 0);
            } else if (LoginConfigration.launchCommonLogin()) {
                startJoyAIActivityDirect(activity, DeepLinkCommonHelper.HOST_SCAN_CODE_LOGIN_ACTIVITY, bundle, 0);
            } else {
                DeepLinkDispatch.startActivityForResult(activity, new DeepLinkUri.Builder().scheme("jingdong").host(DeepLinkCommonHelper.HOST_SCAN_CODE_LOGIN_ACTIVITY).toString(), bundle, index);
            }
            performBusReport(activity, bundle, "", "startScanLoginActivityOld", "startScanLoginActivityWithReqCode");
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }

    /** 启动账号切换页 */
    public static void startUserSwitchActivity(Context context, Bundle bundle) {
        if (OKLog.D) {
            OKLog.d(TAG, " startUserSwitchActivity");
        }
        try {
            if (getLaunchLoginRouterSwitch()) {
                jump2Router(context, "startUserSwitchActivity", bundle, null, null, null, "", 0, 0);
                return;
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            if (!AppProperties.isWaiMaiApp() && !AppProperties.isDaoJiaApp()) {
                if (LoginConfigration.launchCommonLogin()) {
                    startJoyAIActivityDirect(context, "accountSwitch", bundle, 0);
                    return;
                } else {
                    DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host("accountSwitch").toString(), bundle);
                    return;
                }
            }
            startActivityDirect(context, "accountSwitch", bundle, 0);
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }

    /** 启动微信授权检查页 */
    public static void startWXAuthCheckActivity(Bundle bundle, Context context) {
        try {
            if (getLaunchLoginRouterSwitch()) {
                jump2Router(context, "startWXAuthCheckActivity", bundle, null, null, null, "", 0, 0);
            } else if (AppProperties.isWaiMaiApp() || AppProperties.isDaoJiaApp()) {
                startActivityDirect(context, "wxauthcheckactivity", bundle, 0);
            } else if (LoginConfigration.launchCommonLogin()) {
                startJoyAIActivityDirect(context, "wxauthcheckactivity", bundle, 0);
            } else {
                DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host("wxauthcheckactivity").toString(), bundle);
            }
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:66:0x01e7 A[Catch: Exception -> 0x002b, TryCatch #0 {Exception -> 0x002b, blocks: (B:4:0x000a, B:6:0x002e, B:9:0x0040, B:12:0x0052, B:13:0x0057, B:14:0x005f, B:17:0x006a, B:19:0x0072, B:20:0x0089, B:22:0x008d, B:24:0x0094, B:27:0x00a9, B:29:0x00af, B:32:0x00b6, B:34:0x00bc, B:37:0x00ec, B:38:0x0100, B:64:0x01e3, B:66:0x01e7, B:35:0x00c7, B:36:0x00e2, B:41:0x0108, B:43:0x010e, B:46:0x0115, B:48:0x011b, B:51:0x015b, B:49:0x012b, B:50:0x014c, B:54:0x0172, B:56:0x0190, B:59:0x0197, B:61:0x019d, B:62:0x01af, B:63:0x01d1, B:67:0x0201), top: B:74:0x000a }] */
    /* JADX WARN: Instruction removed from duplicated block: B:66:0x01e7, please report this as an issue */
    private static void toLogin(Bundle bundle, String text2, Context context) {
        String text22;
        String text3 = "";
        if (bundle != null) {
            try {
                String string = bundle.getString("loginSource", "");
                LoginConstans.RESOURCE_URL_VAULE = bundle.getString(LoginConstans.RESOURCE_URL_KEY, "");
                LoginConstans.LIGHTSKINBG_VAULE = bundle.getString(LoginConstans.LIGHTSKINBG_KEY, "");
                LoginConstans.DARKSKINBG_VAULE = bundle.getString(LoginConstans.DARKSKINBG_KEY, "");
                text3 = string;
            } catch (Exception unused) {
                if (OKLog.D) {
                    OKLog.d(TAG, "toLogin Exception");
                }
                isLogining = false;
                return;
            }
        }
        sendBaoguangAction("NewLogin_LoginAwake", "Msg", text3);
        LoginConstans.LOGIN_ROUTER_SOURCE = text3;
        LoginParamsManager loginParamsManager = sLoginParamsManager;
        if (loginParamsManager != null) {
            int loginType = loginParamsManager.getLoginType();
            Bundle bundle2 = sLoginParamsManager.getBundle();
            if (!TextUtils.isEmpty(text2)) {
                if (bundle2 == null) {
                    bundle2 = new Bundle();
                }
                bundle2.putString(LoginConstans.JUMP_DES, text2);
            }
            String text4 = DeepLinkCommonHelper.HOST_LOGININ;
            if (JDElderModeUtils.isElderMode()) {
                text4 = "elderloginin";
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (OKLog.D) {
                OKLog.d(TAG, "toLogin isLogining=" + isLogining);
            }
            if (isLogining) {
                performBusReport(context, bundle, LoginConstans.LOGINACTIVITY_PATH, "toLoginOldInSameTime", "toLogin");
                return;
            }
            isLogining = true;
            String text5 = text3;
            handler.postDelayed(new Runnable() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkLoginHelper.3
                @Override // java.lang.Runnable
                public void run() {
                    boolean unused2 = DeepLinkLoginHelper.isLogining = false;
                }
            }, 100L);
            if (loginType == 0) {
                if (AppProperties.isWaiMaiApp() || AppProperties.isDaoJiaApp()) {
                    startActivityDirect(sLoginParamsManager.getContext(), text4, bundle2, 0);
                } else if (LoginConfigration.launchCommonLogin()) {
                    startJoyAIActivityDirect(sLoginParamsManager.getContext(), text4, bundle2, 0);
                } else {
                    DeepLinkDispatch.startActivityDirect(sLoginParamsManager.getContext(), new DeepLinkUri.Builder().scheme("jingdong").host(text4).toString(), bundle2);
                }
                LoginObserverManager.getInstance().registerLoginListener(sLoginParamsManager.getLogin(), sLoginParamsManager.getCalltag());
                text22 = text5;
            } else {
                text22 = text5;
                if (loginType == 1) {
                    if (AppProperties.isWaiMaiApp() || AppProperties.isDaoJiaApp()) {
                        startActivityDirect(sLoginParamsManager.getContext(), text4, bundle2, sLoginParamsManager.getIntentFlag());
                    } else if (LoginConfigration.launchCommonLogin()) {
                        startJoyAIActivityDirect(sLoginParamsManager.getContext(), text4, bundle2, sLoginParamsManager.getIntentFlag());
                    } else {
                        DeepLinkDispatch.startActivityDirect(sLoginParamsManager.getContext(), new DeepLinkUri.Builder().scheme("jingdong").host(text4).toString(), bundle2, sLoginParamsManager.getIntentFlag());
                    }
                    LoginObserverManager.getInstance().registerLoginListener(sLoginParamsManager.getLogin(), sLoginParamsManager.getCalltag());
                } else if (loginType == 2) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(sLoginParamsManager.getRequestCode());
                    bundle2.putString(LoginConstans.JUMP_REQUEST, sb2.toString());
                    if (AppProperties.isWaiMaiApp() || AppProperties.isDaoJiaApp()) {
                        startActivityForResult(sLoginParamsManager.getActivity(), text4, bundle2, sLoginParamsManager.getRequestCode(), 0);
                    } else if (LoginConfigration.launchCommonLogin()) {
                        startJoyAIActivityForResult(sLoginParamsManager.getActivity(), text4, bundle2, sLoginParamsManager.getRequestCode(), 0);
                    } else {
                        DeepLinkDispatch.startActivityForResult(sLoginParamsManager.getActivity(), new DeepLinkUri.Builder().scheme("jingdong").host(text4).toString(), bundle2, sLoginParamsManager.getRequestCode());
                    }
                } else if (OKLog.D) {
                    OKLog.d(TAG, "toNewLogin end time=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                }
            }
            enterLoginRepeated(context, text22);
            if (OKLog.D) {
                OKLog.d(TAG, "toNewLogin end time=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
        }
        closeRes();
        JMAUtils.JMAReportForScene("basicShoppingProcess", "03b05847ea061aff507a5eedda9b5e29");
        performBusReport(context, bundle, LoginConstans.LOGINACTIVITY_PATH, "toLoginOld", "toLogin");
    }

    /** H5 登录页跳转 */
    public static void toLoginWebView(Bundle bundle, Context context) {
        try {
            if (getLaunchLoginRouterSwitch()) {
                jump2Router(context, "toLoginWebView", bundle, null, null, null, "", 0, 0);
                return;
            }
            if ((AppProperties.isWaiMaiApp() || AppProperties.isDaoJiaApp()) && bundle != null) {
                bundle.putBoolean("isShowMoreBtn", false);
            }
            if (!AppProperties.isWaiMaiApp() && !AppProperties.isDaoJiaApp()) {
                if (LoginConfigration.launchCommonLogin()) {
                    startJoyAIActivityDirect(context, "loginwebactivity", bundle, 0);
                    return;
                } else {
                    DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host("loginwebactivity").toString(), bundle);
                    return;
                }
            }
            startActivityDirect(context, "loginwebactivity", bundle, 0);
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }

    /** 带结果 H5 登录页跳转 */
    public static void toLoginWebViewForResult(Activity activity, Bundle bundle, int index) {
        try {
            if (getLaunchLoginRouterSwitch()) {
                jump2Router(activity, "toLoginWebViewForResult", bundle, null, null, null, "", 0, index);
                return;
            }
            if ((AppProperties.isWaiMaiApp() || AppProperties.isDaoJiaApp()) && bundle != null) {
                bundle.putBoolean("isShowMoreBtn", false);
            }
            if (!AppProperties.isWaiMaiApp() && !AppProperties.isDaoJiaApp()) {
                if (LoginConfigration.launchCommonLogin()) {
                    startJoyAIActivityForResult(activity, "loginwebactivity", bundle, index, 0);
                    return;
                } else {
                    DeepLinkDispatch.startActivityForResult(activity, new DeepLinkUri.Builder().scheme("jingdong").host("loginwebactivity").toString(), bundle, index);
                    return;
                }
            }
            startActivityForResult(activity, "loginwebactivity", bundle, index, 0);
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:72:0x0228 A[Catch: Exception -> 0x005a, TryCatch #0 {Exception -> 0x005a, blocks: (B:4:0x000a, B:6:0x002d, B:9:0x005e, B:12:0x0069, B:14:0x0075, B:15:0x007a, B:17:0x0080, B:18:0x0088, B:20:0x0090, B:22:0x0098, B:23:0x00a8, B:25:0x00b3, B:26:0x00ca, B:28:0x00ce, B:30:0x00d5, B:33:0x00ea, B:35:0x00f0, B:38:0x00f7, B:40:0x00fd, B:43:0x012d, B:44:0x0141, B:70:0x0224, B:72:0x0228, B:41:0x0108, B:42:0x0123, B:47:0x0149, B:49:0x014f, B:52:0x0156, B:54:0x015c, B:57:0x019c, B:55:0x016c, B:56:0x018d, B:60:0x01b3, B:62:0x01d1, B:65:0x01d8, B:67:0x01de, B:68:0x01f0, B:69:0x0212, B:73:0x0242), top: B:80:0x000a }] */
    /* JADX WARN: Instruction removed from duplicated block: B:72:0x0228, please report this as an issue */
    private static void toNewLogin(Bundle bundle, String text2, Context context) {
        String text22;
        String text3 = "";
        if (bundle != null) {
            try {
                String string = bundle.getString("loginSource", "");
                LoginConstans.RESOURCE_URL_VAULE = bundle.getString(LoginConstans.RESOURCE_URL_KEY, "");
                LoginConstans.LIGHTSKINBG_VAULE = bundle.getString(LoginConstans.LIGHTSKINBG_KEY, "");
                LoginConstans.DARKSKINBG_VAULE = bundle.getString(LoginConstans.DARKSKINBG_KEY, "");
                if (OKLog.D) {
                    OKLog.d(TAG, "LoginConstans.BGRESOURCE_VAULE=" + LoginConstans.LIGHTSKINBG_VAULE);
                    OKLog.d(TAG, "LoginConstans.BGRESDARKBGRESOURCE_KEYOURCE_VAULE=" + LoginConstans.DARKSKINBG_VAULE);
                }
                text3 = string;
            } catch (Exception unused) {
                if (OKLog.D) {
                    OKLog.d(TAG, "toNewLogin Exception");
                }
                isLogining = false;
                return;
            }
        }
        LoginConstans.LOGIN_ROUTER_SOURCE = text3;
        LoginParamsManager loginParamsManager = sLoginParamsManager;
        if (loginParamsManager != null) {
            int loginType = loginParamsManager.getLoginType();
            Bundle bundle2 = sLoginParamsManager.getBundle();
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            if (!TextUtils.isEmpty(text2)) {
                bundle2.putString(LoginConstans.JUMP_DES, text2);
            }
            if (!TextUtils.isEmpty(LoginConstans.ONEKEY_LOGIN_PHONENUMBER) && !TextUtils.isEmpty(LoginConstans.ONEKEY_LOGIN_OPERATETYPE)) {
                bundle2.putString("securityPhone", LoginConstans.ONEKEY_LOGIN_PHONENUMBER);
                bundle2.putString("operatorType", LoginConstans.ONEKEY_LOGIN_OPERATETYPE);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (OKLog.D) {
                OKLog.d(TAG, "toNewLogin isLogining=" + isLogining);
            }
            if (isLogining) {
                performBusReport(context, bundle, "com.jd.lib.login.NewLoginActivity", "toNewLoginOldInSameTime", "toNewLogin");
                return;
            }
            isLogining = true;
            String text4 = text3;
            handler.postDelayed(new Runnable() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkLoginHelper.4
                @Override // java.lang.Runnable
                public void run() {
                    boolean unused2 = DeepLinkLoginHelper.isLogining = false;
                }
            }, 100L);
            if (loginType == 0) {
                if (AppProperties.isWaiMaiApp() || AppProperties.isDaoJiaApp()) {
                    startActivityDirect(sLoginParamsManager.getContext(), "newloginin", bundle2, 0);
                } else if (LoginConfigration.launchCommonLogin()) {
                    startJoyAIActivityDirect(sLoginParamsManager.getContext(), "newloginin", bundle2, 0);
                } else {
                    DeepLinkDispatch.startActivityDirect(sLoginParamsManager.getContext(), new DeepLinkUri.Builder().scheme("jingdong").host("newloginin").toString(), bundle2);
                }
                LoginObserverManager.getInstance().registerLoginListener(sLoginParamsManager.getLogin(), sLoginParamsManager.getCalltag());
                text22 = text4;
            } else {
                text22 = text4;
                if (loginType == 1) {
                    if (AppProperties.isWaiMaiApp() || AppProperties.isDaoJiaApp()) {
                        startActivityDirect(sLoginParamsManager.getContext(), "newloginin", bundle2, sLoginParamsManager.getIntentFlag());
                    } else if (LoginConfigration.launchCommonLogin()) {
                        startJoyAIActivityDirect(sLoginParamsManager.getContext(), "newloginin", bundle2, sLoginParamsManager.getIntentFlag());
                    } else {
                        DeepLinkDispatch.startActivityDirect(sLoginParamsManager.getContext(), new DeepLinkUri.Builder().scheme("jingdong").host("newloginin").toString(), bundle2, sLoginParamsManager.getIntentFlag());
                    }
                    LoginObserverManager.getInstance().registerLoginListener(sLoginParamsManager.getLogin(), sLoginParamsManager.getCalltag());
                } else if (loginType == 2) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(sLoginParamsManager.getRequestCode());
                    bundle2.putString(LoginConstans.JUMP_REQUEST, sb2.toString());
                    if (AppProperties.isWaiMaiApp() || AppProperties.isDaoJiaApp()) {
                        startActivityForResult(sLoginParamsManager.getActivity(), "newloginin", bundle2, sLoginParamsManager.getRequestCode(), 0);
                    } else if (LoginConfigration.launchCommonLogin()) {
                        startJoyAIActivityForResult(sLoginParamsManager.getActivity(), "newloginin", bundle2, sLoginParamsManager.getRequestCode(), 0);
                    } else {
                        DeepLinkDispatch.startActivityForResult(sLoginParamsManager.getActivity(), new DeepLinkUri.Builder().scheme("jingdong").host("newloginin").toString(), bundle2, sLoginParamsManager.getRequestCode());
                    }
                } else if (OKLog.D) {
                    OKLog.d(TAG, "toNewLogin end time=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                }
            }
            enterLoginRepeated(context, text22);
            if (OKLog.D) {
                OKLog.d(TAG, "toNewLogin end time=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
        }
        closeRes();
        JMAUtils.JMAReportForScene("basicShoppingProcess", "03b05847ea061aff507a5eedda9b5e29");
        performBusReport(context, bundle, "com.jd.lib.login.NewLoginActivity", "toNewLoginOld", "toNewLogin");
    }

    /** 启动登录页（核心入口） */
    public static void startLoginActivity(Context context, Bundle bundle, ILogin iLogin, String text2) {
        String string;
        boolean zEquals;
        if (OKLog.D) {
            OKLog.d(TAG, "startLoginActivity2");
        }
        try {
            boolean zHasLogin = LoginUserBase.hasLogin();
            if (getLaunchLoginRouterSwitch()) {
                if (!zHasLogin) {
                    performBusReport(context, bundle, "", "startLoginActivityRouter", "startLoginActivityWithIlogin");
                }
                jump2Router(context, "startLoginActivity", bundle, iLogin, null, null, text2, 0, 0);
                return;
            }
            LoginConstans.LOGIN_SOURCE = null;
            String string2 = "0";
            if (bundle != null) {
                zEquals = TextUtils.equals("1", bundle.getString("forceShowLogin", "0"));
                string = bundle.getString("fromUserSwitch", "");
                string2 = bundle.getString("needPopLogin", "0");
            } else {
                string = "";
                zEquals = false;
            }
            if (OKLog.D) {
                OKLog.d(TAG, "startLoginActivity2 needPopLogin=" + string2);
                OKLog.d(TAG, "startLoginActivity2 jumpResource=" + string);
            }
            if (TextUtils.isEmpty(string) && zHasLogin) {
                if (iLogin != null) {
                    iLogin.onSuccess(text2);
                    return;
                }
                return;
            }
            if (zEquals || !isLoging()) {
                checkActive(bundle);
                if (CCFLoginUtil.isEnableH5OpenDialogLogin() && "1".equals(string2) && context != null && (context instanceof Activity)) {
                    performBusReport(context, bundle, "", "dialogLoginOld", "startLoginActivityWithIlogin");
                    DialogLoginUtil.getInstance().showDialog((Activity) context, bundle, iLogin, text2);
                    return;
                }
                LoginConstans.FROM_BMODE = 0;
                LoginConstans.FROM_ROUTER_BMODE = 0;
                if (bundle != null) {
                    LoginConstans.FROM_BMODE = bundle.getInt(LoginConstans.NEED_REFRESH_MODE, 0);
                    String string3 = bundle.getString("login_tag_familyNumber", "");
                    String string4 = bundle.getString(LoginConstans.DIALOGLOGIN_2_ACCOUNT, "");
                    if (!TextUtils.isEmpty(string3) || !TextUtils.isEmpty(string4)) {
                        String text22 = DeepLinkCommonHelper.HOST_LOGININ;
                        if (JDElderModeUtils.isElderMode()) {
                            text22 = "elderloginin";
                        }
                        if (AppProperties.isWaiMaiApp() || AppProperties.isDaoJiaApp()) {
                            startActivityDirect(context, text22, bundle, 0);
                        } else if (LoginConfigration.launchCommonLogin()) {
                            startJoyAIActivityDirect(context, text22, bundle, 0);
                        } else {
                            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(text22).toString(), bundle);
                        }
                        LoginObserverManager.getInstance().registerLoginListener(iLogin, text2);
                        return;
                    }
                }
                sLoginParamsManager = new LoginParamsManager(context, bundle, iLogin, text2, 0);
                initAuthn(bundle, context);
            }
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }

    /** 带结果启动登录页 */
    public static void startLoginActivityForResult(Activity activity, Bundle bundle, int index, int index12) {
        String string;
        boolean zEquals;
        if (OKLog.D) {
            OKLog.d(TAG, "startLoginActivityForResult2");
        }
        try {
            if (getLaunchLoginRouterSwitch()) {
                if (!LoginUserBase.hasLogin()) {
                    performBusReport(activity, bundle, "", "startLoginActivityRouter", "startLoginActivityForResultWithFlag");
                }
                jump2Router(activity, "startLoginActivityForResult", bundle, null, null, null, "", index, index12);
                return;
            }
            LoginConstans.LOGIN_SOURCE = null;
            if (bundle != null) {
                zEquals = TextUtils.equals("1", bundle.getString("forceShowLogin", "0"));
                string = bundle.getString("fromUserSwitch", "");
            } else {
                string = "";
                zEquals = false;
            }
            if (OKLog.D) {
                OKLog.d(TAG, "startLoginActivityForResult jumpResource=" + string);
            }
            if (TextUtils.isEmpty(string) && LoginUserBase.hasLogin()) {
                return;
            }
            if (zEquals || !isLoging()) {
                checkActive(bundle);
                LoginConstans.FROM_BMODE = 0;
                LoginConstans.FROM_ROUTER_BMODE = 0;
                if (bundle != null) {
                    LoginConstans.FROM_BMODE = bundle.getInt(LoginConstans.NEED_REFRESH_MODE, 0);
                    if (!TextUtils.isEmpty(bundle.getString("login_tag_familyNumber", ""))) {
                        String text2 = DeepLinkCommonHelper.HOST_LOGININ;
                        if (JDElderModeUtils.isElderMode()) {
                            text2 = "elderloginin";
                        }
                        if (!AppProperties.isWaiMaiApp() && !AppProperties.isDaoJiaApp()) {
                            if (LoginConfigration.launchCommonLogin()) {
                                startJoyAIActivityForResult(activity, text2, bundle, index12, index);
                                return;
                            } else {
                                DeepLinkDispatch.startActivityForResult(activity, new DeepLinkUri.Builder().scheme("jingdong").host(text2).toString(), bundle, index12, (Bundle) null, index);
                                return;
                            }
                        }
                        startActivityForResult(activity, text2, bundle, index12, index);
                        return;
                    }
                }
                sLoginParamsManager = new LoginParamsManager(activity, bundle, index12, 2);
                initAuthn(bundle, activity);
            }
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }

    /** 启动注册页 */
    public static void startRegisterActivity(Context context, Bundle bundle, int index) {
        try {
            if (getLaunchLoginRouterSwitch()) {
                jump2Router(context, "startRegisterActivity", bundle, null, null, null, "", index, 0);
                return;
            }
            LoginConstans.FROM_BMODE = 0;
            LoginConstans.FROM_ROUTER_BMODE = 0;
            if (bundle != null) {
                LoginConstans.FROM_BMODE = bundle.getInt(LoginConstans.NEED_REFRESH_MODE, 0);
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putInt("isDirectToRegister", 1);
            if (!AppProperties.isWaiMaiApp() && !AppProperties.isDaoJiaApp()) {
                if (LoginConfigration.launchCommonLogin()) {
                    startJoyAIActivityDirect(context, "registeractivity", bundle, index);
                    return;
                } else {
                    DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host("registeractivity").toString(), bundle, index);
                    return;
                }
            }
            startActivityDirect(context, "registeractivity", bundle, index);
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }

    /** 带结果启动注册页 */
    public static void startRegisterActivityForResult(Activity activity, Bundle bundle, IRegist iRegist, String text2, int index, int index12) {
        try {
            if (getLaunchLoginRouterSwitch()) {
                jump2Router(activity, "startRegisterActivityForResult", bundle, null, iRegist, null, text2, index, index12);
                return;
            }
            LoginConstans.FROM_BMODE = 0;
            LoginConstans.FROM_ROUTER_BMODE = 0;
            if (bundle != null) {
                LoginConstans.FROM_BMODE = bundle.getInt(LoginConstans.NEED_REFRESH_MODE, 0);
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = bundle;
            bundle2.putInt("isDirectToRegister", 1);
            if (AppProperties.isWaiMaiApp() || AppProperties.isDaoJiaApp()) {
                startActivityForResult(activity, "registeractivity", bundle2, index12, index);
            } else if (LoginConfigration.launchCommonLogin()) {
                startJoyAIActivityForResult(activity, "registeractivity", bundle2, index12, index);
            } else {
                DeepLinkDispatch.startActivityForResult(activity, new DeepLinkUri.Builder().scheme("jingdong").host("registeractivity").toString(), bundle2, index12, (Bundle) null, index);
            }
            RegistObserverManager.getInstance().registerRegistListener(iRegist, text2);
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }

    /** 启动扫码登录页 */
    public static void startScanLoginActivity(final Context context, final Bundle bundle, final int index) {
        if (OKLog.D) {
            OKLog.d(TAG, "startScanLoginActivity");
        }
        try {
            performBusReport(context, bundle, "", "startScanLogin", "startScanLoginActivityWithFlag");
            if (getLaunchLoginRouterSwitch()) {
                performBusReport(context, bundle, "", "startScanLoginActivityRouter", "startScanLoginActivityWithFlag");
                jump2Router(context, "startScanLoginActivityWithFlag", bundle, null, null, null, "", index, 0);
            } else {
                if (LoginUserBase.hasLogin()) {
                    startScanCodeLoginForPush(context, bundle, index);
                } else {
                    startLoginActivity(context, null, new ILogin() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkLoginHelper.2
                        @Override // com.jingdong.common.login.ILogin
                        public void onSuccess(String text2) {
                            if (TextUtils.equals("startScanLoginActivityForPush", text2)) {
                                DeepLinkLoginHelper.startScanCodeLoginForPush(context, bundle, index);
                            }
                        }
                    }, "startScanLoginActivityForPush");
                }
                performBusReport(context, bundle, "", "startScanLoginActivityOld", "startScanLoginActivityWithFlag");
            }
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }

    /** 启动登录页（核心入口） */
    public static void startLoginActivity(Context context, Bundle bundle, ILogin iLogin, String text2, int index) {
        String string;
        boolean zEquals;
        if (OKLog.D) {
            OKLog.d(TAG, "startLoginActivity3 ");
        }
        try {
            boolean zHasLogin = LoginUserBase.hasLogin();
            if (getLaunchLoginRouterSwitch()) {
                if (!zHasLogin) {
                    performBusReport(context, bundle, "", "startLoginActivityRouter", "startLoginActivityWithFlag");
                }
                jump2Router(context, "startLoginActivity", bundle, iLogin, null, null, text2, index, 0);
                return;
            }
            LoginConstans.LOGIN_SOURCE = null;
            String string2 = "0";
            if (bundle != null) {
                zEquals = TextUtils.equals("1", bundle.getString("forceShowLogin", "0"));
                string = bundle.getString("fromUserSwitch", "");
                string2 = bundle.getString("needPopLogin", "0");
            } else {
                string = "";
                zEquals = false;
            }
            if (OKLog.D) {
                OKLog.d(TAG, "startLoginActivity3 needPopLogin=" + string2);
                OKLog.d(TAG, "startLoginActivity3 jumpResource=" + string);
            }
            if (TextUtils.isEmpty(string) && zHasLogin) {
                if (iLogin != null) {
                    iLogin.onSuccess(text2);
                    return;
                }
                return;
            }
            if (zEquals || !isLoging()) {
                checkActive(bundle);
                if (CCFLoginUtil.isEnableH5OpenDialogLogin() && "1".equals(string2) && context != null && (context instanceof Activity)) {
                    performBusReport(context, bundle, "", "dialogLoginOld", "startLoginActivityWithFlag");
                    DialogLoginUtil.getInstance().showDialog((Activity) context, bundle, iLogin, text2);
                    return;
                }
                LoginConstans.FROM_BMODE = 0;
                LoginConstans.FROM_ROUTER_BMODE = 0;
                if (bundle != null) {
                    LoginConstans.FROM_BMODE = bundle.getInt(LoginConstans.NEED_REFRESH_MODE, 0);
                    if (!TextUtils.isEmpty(bundle.getString("login_tag_familyNumber", ""))) {
                        String text22 = DeepLinkCommonHelper.HOST_LOGININ;
                        if (JDElderModeUtils.isElderMode()) {
                            text22 = "elderloginin";
                        }
                        if (AppProperties.isWaiMaiApp() || AppProperties.isDaoJiaApp()) {
                            startActivityDirect(context, text22, bundle, 0);
                        } else if (LoginConfigration.launchCommonLogin()) {
                            startJoyAIActivityDirect(context, text22, bundle, 0);
                        } else {
                            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(text22).toString(), bundle);
                        }
                        LoginObserverManager.getInstance().registerLoginListener(iLogin, text2);
                        return;
                    }
                }
                sLoginParamsManager = new LoginParamsManager(context, bundle, iLogin, text2, index, 1);
                initAuthn(bundle, context);
            }
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }

    /** 启动注册页 */
    public static void startRegisterActivity(Context context, Bundle bundle, IRegist iRegist, String text2) {
        try {
            if (getLaunchLoginRouterSwitch()) {
                jump2Router(context, "startRegisterActivity", bundle, null, iRegist, null, text2, 0, 0);
                return;
            }
            LoginConstans.FROM_BMODE = 0;
            LoginConstans.FROM_ROUTER_BMODE = 0;
            if (bundle != null) {
                LoginConstans.FROM_BMODE = bundle.getInt(LoginConstans.NEED_REFRESH_MODE, 0);
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putInt("isDirectToRegister", 1);
            if (AppProperties.isWaiMaiApp() || AppProperties.isDaoJiaApp()) {
                startActivityDirect(context, "registeractivity", bundle, 0);
            } else if (LoginConfigration.launchCommonLogin()) {
                startJoyAIActivityDirect(context, "registeractivity", bundle, 0);
            } else {
                DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host("registeractivity").toString(), bundle);
            }
            RegistObserverManager.getInstance().registerRegistListener(iRegist, text2);
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }

    /** 启动注册页 */
    public static void startRegisterActivity(Context context, Bundle bundle, IRegist iRegist, String text2, int index) {
        try {
            if (getLaunchLoginRouterSwitch()) {
                jump2Router(context, "startRegisterActivity", bundle, null, iRegist, null, text2, index, 0);
                return;
            }
            LoginConstans.FROM_BMODE = 0;
            LoginConstans.FROM_ROUTER_BMODE = 0;
            if (bundle != null) {
                LoginConstans.FROM_BMODE = bundle.getInt(LoginConstans.NEED_REFRESH_MODE, 0);
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putInt("isDirectToRegister", 1);
            if (AppProperties.isWaiMaiApp() || AppProperties.isDaoJiaApp()) {
                startActivityDirect(context, "registeractivity", bundle, index);
            } else if (LoginConfigration.launchCommonLogin()) {
                startJoyAIActivityDirect(context, "registeractivity", bundle, index);
            } else {
                DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host("registeractivity").toString(), bundle, index);
            }
            RegistObserverManager.getInstance().registerRegistListener(iRegist, text2);
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }
}
