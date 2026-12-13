package com.jingdong.common.login;

import android.text.TextUtils;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.utils.UserUtil;
import com.jingdong.mpaas.mobile.config.JDMobileConfigProtocol;
import com.jingdong.sdk.oklog.OKLog;
import org.json.JSONObject;
import pi0.b;

/**
 * 登录配置开关工具（原混淆类 {@code com.jingdong.common.login.CCFLoginUtil}，593 行，开关方法全实现（71%，行数因压缩））。
 *
 * <p>所有开关均读 **JDMobileConfig 的 `JDLogin` 命名空间**，默认值多为 "1"（开）或 "0"（关）；
 * 少数从 `UserUtil.getWJLoginHelper().getConfig()` JSON 读取（运营商登录/微信/蛋/激活 Logo）。
 *
 * <p><b>关键开关表</b>（configName / key / 默认）：
 * <pre>
 * aloneThread            / enable               / 1   → 登录耗时操作切线程
 * clearWebCookie         / timeInterval         / 300000 → Web cookie 清理间隔
 * getA4ByPtLogin         / enable               / 1   → 通过 ptLogin 取 A4
 * getCountryCodeByIP     / enable,duration      / 0   → 按 IP 取国家码
 * getNewPin              / enable               / 1
 * getPinOptimization     / enable               / 0
 * h5OpenDialogLogin      / enable               / 1   → H5 拉起弹窗登录
 * huaweiAutoLogin        / enable               / 0   → 华为自动登录
 * oppoAutoLogin          / enable               / 0   → OPPO 自动登录
 * saveHuaweiKeyring      / enable               / 1   → 保存华为钥匙串
 * saveOppoKeychain       / enable               / 1   → 保存 OPPO 钥匙串
 * logoutOnXApiWiMessage  / enable,value         / 0   → XApiWi 消息退出
 * onekeyRouterSwitch     / cmRouterSwitch       / 1   → 移动一键登录 Router
 *                        / ctRouterSwitch       / 1   → 电信
 *                        / cuRouterSwitch       / 1   → 联通
 * jcapDragonReportSwitch / enable               / 1
 * jcapXwinWebviewSwitch  / enable               / 1
 * jdst                   / enable               / 1
 * loginEvent             / timeStamp            / 100 → SDK→App 登录事件时间窗（最大 300）
 * loginLaunchSwitch      / enable               / 0
 * loginPrivateProtocolSwitch / enable           / 1
 * newLoginSwitch         / enable               / 1
 * newLoginDetailSwitch   / oneclick             / 1   → 新一键登录页
 *                        / wx                   / 0   → 新微信登录页
 * routerRegister         / enable               / 1
 * skipClearLocalCart     / enable               / 0
 * nativeRefreshModeSwitch / enable              / ?   → 原生 B 模式刷新
 * routerRefreshModeSwitch / enable              / ?   → Router B 模式刷新
 * showActiveLogo         / enable               / 1（JSON）
 * popUpLogin             / enable               / ?   → 弹窗登录
 * popUpOneClick          / enable               / ?   → 弹窗一键登录
 * </pre>
 *
 * <p>另有 JSON 开关：implictLoginSwitch(移动)、chinaTelecomLoginSwitch(电信)、
 * chinaUnicomSwitch(联通)、harmonyUnicomSwitch(鸿蒙联通)、eggSwitch(蛋)、facelogin(人脸)、
 * wxFlag(微信)、newfindpwd(找回密码 URL)。
 *
 * <p>可读化说明：合并通用 getBoolean/isEnabled 辅助方法，保留原方法名。

 * <p><b>版本说明</b>：本文件为第 177 号早期语义化版本（原类 CCFLoginUtil），
 * 最新/完整版见 {@code readable/com/jingdong/common/login/LOGIN_CONFIG_SWITCHES.md}（#405）。
 */
public class CCFLoginUtil {

    private static final String NAMESPACE = "JDLogin";

    // ===== JSON 配置键 =====
    private static final String CHINAMOBILE_LOGINSWITCH_FLAG = "implictLoginSwitch";
    private static final String CHINATELECOM_LOGINSWITCH_FLAG = "chinaTelecomLoginSwitch";
    private static final String CHINATELECOM_UNICOM_FLAG = "chinaUnicomSwitch";
    private static final String HARMONY_UNICOM_SWITCH_FLAG = "harmonyUnicomSwitch";
    private static final String CM_ROUTER_SWITCH = "cmRouterSwitch";
    private static final String CT_ROUTER_SWITCH = "ctRouterSwitch";
    private static final String CU_ROUTER_SWITCH = "cuRouterSwitch";
    private static final String EGG_FLAG = "eggSwitch";
    private static final String FACELOFIN_FLAG = "facelogin";
    private static final String WX_FLAG = "wxFlag";
    private static final String SHOW_ACTIVE_LOGO = "showActiveLogo";
    private static final String FIND_PWD_URL = "newfindpwd";

    // ===== 配置名常量 =====
    public static final String CONFIGNAME_ENTERLOGIN_FREQUENCY = "login-abnormal-frequency";
    public static final String CONFIGNAME_ENTERLOGIN_REPEATED = "loginRepeatedSwitch";
    public static final String CONFIGNAME_LAUNCHLOGIN_ROUTER = "loginRouterSwitch";

    public static final String DEFAULT_ENTERLOGIN_THRESHOLD = "5";
    public static final String DEFAULT_ENTERLOGIN_TIME = "60*1000";

    public static final String KEY_ENABLE = "enable";
    public static final String KEY_ENTERLOGIN_THRESHOLD = "threshold";
    public static final String KEY_ENTERLOGIN_TIME = "time";
    public static final String KEY_USETHREADMANAGER = "userThreadManager";

    private static final String NATIVE_BMODE_FLAG = "nativeRefreshModeSwitch";
    private static final String NATIVE_BUSINESS_REGIST_FLAG = "nativeBusinessRegist";
    private static final String ROUTER_BMODE_FLAG = "routerRefreshModeSwitch";
    private static final String POPUPLOGIN_FLAG = "popUpLogin";
    private static final String POPUPLOGIN_ONEKEY_FLAG = "popUpOneClick";
    private static final String SKIP_CLEAR_LOCAL_CART = "skipClearLocalCart";
    private static final String TELECOM_LOGIN_SWITCH = "telecomSwitch";

    private static final String TAG = "WJLogin.ConfigUtilInLib";

    /** 通用布尔开关（默认值字符串版本）。 */
    private static boolean isEnabled(String configName, String key, String defaultValue) {
        try {
            String config = JDMobileConfig.getInstance()
                    .getConfig(NAMESPACE, configName, key, defaultValue);
            if (OKLog.D) {
                OKLog.d(TAG, "configName=" + configName + ";key=" + key
                        + ";default=" + defaultValue + ";config=" + config);
            }
            return "1".equals(config);
        } catch (Exception error) {
            error.printStackTrace();
            return "1".equals(defaultValue);
        }
    }

    /** 读取 WJLoginHelper 配置 JSON 的 int 开关。 */
    private static boolean jsonSwitch(String key, int defaultValue) {
        try {
            JSONObject config = UserUtil.getWJLoginHelper().getConfig();
            return config != null && config.optInt(key, defaultValue) == 1;
        } catch (Exception error) {
            error.printStackTrace();
            return false;
        }
    }

    /** 是否切轻量线程执行登录耗时操作（原方法 aloneThreadSwitch）。 */
    public static boolean aloneThreadSwitch() {
        return isEnabled("aloneThread", KEY_ENABLE, "1");
    }

    /** 默认关闭的配置（原方法 getConfigDefaultClose）。 */
    public static boolean getConfigDefaultClose(String configName, String key) {
        return isEnabled(configName, key, "0");
    }

    /** 默认开启的配置（原方法 getConfigDefaultOpen）。 */
    public static boolean getConfigDefaultOpen(String configName, String key) {
        return isEnabled(configName, key, "1");
    }

    /** 按 IP 取国家码的刷新间隔（原方法 getCountryCodeByIPDuration）。 */
    public static long getCountryCodeByIPDuration() {
        try {
            String config = JDMobileConfig.getInstance()
                    .getConfig(NAMESPACE, "getCountryCodeByIP", "duration", "");
            if (!TextUtils.isEmpty(config)) {
                return Long.valueOf(config).longValue();
            }
        } catch (Exception unused) {
        }
        return CountryUtil.GET_COUNTRY_JSON_TIMESTAMP_DEFAULT;
    }

    /** 按 IP 取国家码开关（原方法 getCountryCodeByIPSwitch）。 */
    public static boolean getCountryCodeByIPSwitch() {
        return isEnabled("getCountryCodeByIP", KEY_ENABLE, "0");
    }

    /** 找回密码 URL（原方法 getFindPwdUrl）。 */
    public static String getFindPwdUrl() {
        String url = "";
        try {
            JSONObject config = UserUtil.getWJLoginHelper().getConfig();
            url = config != null ? config.optString(FIND_PWD_URL) : "";
        } catch (Exception error) {
            error.printStackTrace();
        }
        return url;
    }

    /** getNewPin 开关（原方法 getNewPinSwitch）。 */
    public static boolean getNewPinSwitch() {
        return isEnabled("getNewPin", KEY_ENABLE, "1");
    }

    /** PIN 优化开关（原方法 getPinOptimizationSwitch）。 */
    public static boolean getPinOptimizationSwitch() {
        return isEnabled("getPinOptimization", KEY_ENABLE, "0");
    }

    /** 读字符串配置（原方法 getStringConfig）。 */
    public static String getStringConfig(String configName, String key, String defaultValue) {
        String config = JDMobileConfig.getInstance()
                .getConfig(NAMESPACE, configName, key, defaultValue);
        if (TextUtils.isEmpty(config)) {
            config = defaultValue;
        }
        return config;
    }

    /** H5 拉起弹窗登录（原方法 isEnableH5OpenDialogLogin）。 */
    public static boolean isEnableH5OpenDialogLogin() {
        return isEnabled("h5OpenDialogLogin", KEY_ENABLE, "1");
    }

    /** 华为自动登录（原方法 isEnableHuaweiLogin）。 */
    public static boolean isEnableHuaweiLogin() {
        return isEnabled("huaweiAutoLogin", KEY_ENABLE, "0");
    }

    /** XApiWi 消息退出（原方法 isEnableLogoutOnXApiWiMessage）。 */
    public static boolean isEnableLogoutOnXApiWiMessage() {
        return isEnabled("logoutOnXApiWiMessage", KEY_ENABLE, "0");
    }

    /** OPPO 自动登录（原方法 isEnableOppoLogin）。 */
    public static boolean isEnableOppoLogin() {
        return isEnabled("oppoAutoLogin", KEY_ENABLE, "0");
    }

    /** 保存华为钥匙串（原方法 isEnableSaveHuaweiKeyring）。 */
    public static boolean isEnableSaveHuaweiKeyring() {
        return isEnabled("saveHuaweiKeyring", KEY_ENABLE, "1");
    }

    /** 保存 OPPO 钥匙串（原方法 isEnableSaveOppoKeychain）。 */
    public static boolean isEnableSaveOppoKeychain() {
        return isEnabled("saveOppoKeychain", KEY_ENABLE, "1");
    }

    /** 移动一键登录 Router 开关（原方法 isOpenCMSwitch4Router）。 */
    public static boolean isOpenCMSwitch4Router() {
        try {
            String config = JDMobileConfig.getInstance()
                    .getConfig(NAMESPACE, "onekeyRouterSwitch", CM_ROUTER_SWITCH, "1");
            return "1".equals(config);
        } catch (Exception error) {
            return true;
        }
    }

    /** 电信一键登录 Router 开关（原方法 isOpenCTSwitch4Router）。 */
    public static boolean isOpenCTSwitch4Router() {
        try {
            String config = JDMobileConfig.getInstance()
                    .getConfig(NAMESPACE, "onekeyRouterSwitch", CT_ROUTER_SWITCH, "1");
            return "1".equals(config);
        } catch (Exception error) {
            return true;
        }
    }

    /** 联通一键登录 Router 开关（原方法 isOpenCUSwitch4Router）。 */
    public static boolean isOpenCUSwitch4Router() {
        try {
            String config = JDMobileConfig.getInstance()
                    .getConfig(NAMESPACE, "onekeyRouterSwitch", CU_ROUTER_SWITCH, "1");
            return "1".equals(config);
        } catch (Exception error) {
            return true;
        }
    }

    /** 移动一键登录开关（原方法 isOpenChinaMobileLoginSwitch）。 */
    public static boolean isOpenChinaMobileLoginSwitch() {
        return jsonSwitch(CHINAMOBILE_LOGINSWITCH_FLAG, 0);
    }

    /** 电信一键登录开关（原方法 isOpenChinaTelecomLoginSwitch）。 */
    public static boolean isOpenChinaTelecomLoginSwitch() {
        return jsonSwitch(CHINATELECOM_LOGINSWITCH_FLAG, 0);
    }

    /** 蛋（彩蛋登录）开关（原方法 isOpenEgg）。 */
    public static boolean isOpenEgg() {
        return jsonSwitch(EGG_FLAG, 0);
    }

    /** 人脸登录开关（原方法 isOpenFaceLogin）。 */
    public static boolean isOpenFaceLogin() {
        return jsonSwitch(FACELOFIN_FLAG, 0);
    }

    /** 鸿蒙联通开关（原方法 isOpenHarmonySwitch）。 */
    public static boolean isOpenHarmonySwitch() {
        return jsonSwitch(HARMONY_UNICOM_SWITCH_FLAG, 0);
    }

    /** 原生 B 模式刷新（原方法 isOpenNativeBModel）。 */
    public static boolean isOpenNativeBModel() {
        return isEnabled(NATIVE_BMODE_FLAG, KEY_ENABLE, "0");
    }

    /** 原生业务注册（原方法 isOpenNativeBusinessRegist）。 */
    public static boolean isOpenNativeBusinessRegist() {
        return isEnabled(NATIVE_BUSINESS_REGIST_FLAG, KEY_ENABLE, "0");
    }

    /** 弹窗登录（原方法 isOpenPopUpLogin）。 */
    public static boolean isOpenPopUpLogin() {
        return isEnabled(POPUPLOGIN_FLAG, KEY_ENABLE, "1");
    }

    /** 弹窗一键登录（原方法 isOpenPopUpOneClick）。 */
    public static boolean isOpenPopUpOneClick() {
        return isEnabled(POPUPLOGIN_ONEKEY_FLAG, KEY_ENABLE, "1");
    }

    /** Router B 模式刷新（原方法 isOpenRouterBModel）。 */
    public static boolean isOpenRouterBModel() {
        return isEnabled(ROUTER_BMODE_FLAG, KEY_ENABLE, "0");
    }

    /** 电信一键登录总开关（原方法 isOpenTelecomLoginSwitch）。 */
    public static boolean isOpenTelecomLoginSwitch() {
        return isEnabled(TELECOM_LOGIN_SWITCH, KEY_ENABLE, "0");
    }

    /** 联通一键登录总开关（原方法 isOpenUnicom）。 */
    public static boolean isOpenUnicom() {
        return jsonSwitch(CHINATELECOM_UNICOM_FLAG, 0);
    }

    /** 微信登录开关（原方法 isOpenWX）。 */
    public static boolean isOpenWX() {
        return jsonSwitch(WX_FLAG, 0);
    }

    /** 跳过清理本地购物车（原方法 isSkipClearLocalCart）。 */
    public static boolean isSkipClearLocalCart() {
        return getConfigDefaultClose(SKIP_CLEAR_LOCAL_CART, KEY_ENABLE);
    }

    /** JCAP 性能上报开关（原方法 jcapPerfReportSwitch）。 */
    public static boolean jcapPerfReportSwitch() {
        return isEnabled("jcapDragonReportSwitch", KEY_ENABLE, "1");
    }

    /** JCAP XWin WebView 开关（原方法 jcapXwinWebviewSwitch）。 */
    public static boolean jcapXwinWebviewSwitch() {
        return isEnabled("jcapXwinWebviewSwitch", KEY_ENABLE, "1");
    }

    /** jdst 开关（原方法 jdstEnableSwitch）。 */
    public static boolean jdstEnableSwitch() {
        return isEnabled("jdst", KEY_ENABLE, "1");
    }

    /** 登录事件时间窗（ms，默认 100，最大 300）（原方法 loginEventStampSwitch）。 */
    public static long loginEventStampSwitch() {
        try {
            String config = JDMobileConfig.getInstance()
                    .getConfig(NAMESPACE, "loginEvent", "timeStamp", "");
            if (TextUtils.isEmpty(config)) {
                return LoginConstants.SDK_BEGINSENDEVENT_TIMESTAMP;
            }
            long value = Long.parseLong(config);
            int max = LoginConstants.SDK_BEGINSENDEVENT_TIMESTAMP_MAX;
            return value < ((long) max) ? value : max;
        } catch (Exception error) {
            error.printStackTrace();
            return LoginConstants.SDK_BEGINSENDEVENT_TIMESTAMP;
        }
    }

    /** 启动即登录开关（原方法 loginLaunchSwitch）。 */
    public static boolean loginLaunchSwitch() {
        return isEnabled("loginLaunchSwitch", KEY_ENABLE, "0");
    }

    /** 登录隐私协议开关（原方法 loginprivateProtocalswitch）。 */
    public static boolean loginprivateProtocalswitch() {
        return isEnabled("loginPrivateProtocolSwitch", KEY_ENABLE, "1");
    }

    /** XApiWi 消息值（原方法 logoutOnXApiWiMessage）。 */
    public static String logoutOnXApiWiMessage() {
        try {
            return JDMobileConfig.getInstance()
                    .getConfig(NAMESPACE, "logoutOnXApiWiMessage", "value",
                            LoginConstants.X_API_WI_MESSAGE);
        } catch (Exception error) {
            error.printStackTrace();
            return LoginConstants.X_API_WI_MESSAGE;
        }
    }

    /** 网络私有协议开关（JdCronet.wloginConfig）（原方法 netPrivateProtocalSwitch）。 */
    public static boolean netPrivateProtocalSwitch() {
        JDMobileConfigProtocol protocol =
                (JDMobileConfigProtocol) b.a().b(JDMobileConfigProtocol.class);
        String config = protocol != null
                ? protocol.getConfig("JdCronet", "wloginConfig", KEY_ENABLE, "1") : "";
        if (TextUtils.isEmpty(config)) {
            return true;
        }
        return "1".equals(config);
    }

    /** 新登录页开关（原方法 newLoginSwitch）。 */
    public static boolean newLoginSwitch() {
        return isEnabled("newLoginSwitch", KEY_ENABLE, "1");
    }

    /** 新一键登录页开关（原方法 newOnewKeyLoginSwitch）。 */
    public static boolean newOnewKeyLoginSwitch() {
        return isEnabled("newLoginDetailSwitch", "oneclick", "1");
    }

    /** 新微信登录页开关（原方法 newWXLoginSwitch）。 */
    public static boolean newWXLoginSwitch() {
        return isEnabled("newLoginDetailSwitch", "wx", "0");
    }

    /** 注册流程 Router 开关（原方法 routerRegisterSwitch）。 */
    public static boolean routerRegisterSwitch() {
        return isEnabled("routerRegister", KEY_ENABLE, "1");
    }

    /** 展示激活 Logo（原方法 showActiveLogo）。 */
    public static boolean showActiveLogo() {
        try {
            JSONObject config = UserUtil.getWJLoginHelper().getConfig();
            return config == null || config.optInt(SHOW_ACTIVE_LOGO, 1) == 1;
        } catch (Exception error) {
            error.printStackTrace();
            return true;
        }
    }
}
