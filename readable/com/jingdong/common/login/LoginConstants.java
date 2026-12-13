package com.jingdong.common.login;

import java.util.List;

/**
 * 登录常量总表（原混淆类 {@code com.jingdong.common.login.LoginConstans}，183 行）。
 *
 * <p>说明：本类为全局常量集合，可读化以「分组注释」为主，常量名保持不变（已有语义）。
 *
 * <p>分组：
 * <ol>
 *   <li><b>运营商一键登录凭据</b>：中国移动/联通/电信 appId/appKey/publicKey（含无密版 WM）；</li>
 *   <li><b>登录事件名</b>：accountLogin/phoneLogin/QQLogin/wechatLogin/CMCCAuthLogin…；</li>
 *   <li><b>上次登录方式</b>：AccountLogin/PhoneNumLogin/oneKeyLogin/FaceLogin/WXLogin/Bind…；</li>
 *   <li><b>页面/路由常量</b>：LoginActivity、跳转 fragment 标记；</li>
 *   <li><b>SPM/埋点</b>：LOGIN_PERFORM_BIZID=53、LOGIN_PERFORM_MAINBROAD_BIZID=410、JCAP=486；</li>
 *   <li><b>登录上报事件时间</b>：SDK/App 的 sendLoginEvent 时间戳 key。</li>
 * </ol>
 */
public class LoginConstants {

    // ==================== 运营商一键登录 ====================

    /** 中国移动 appId。 */
    public static final String CHINA_MOBILE_APP_ID = "300011945212";

    /** 中国移动 appId（无密/联通版）。 */
    public static final String CHINA_MOBILE_APP_ID_WM = "300013117616";

    /** 中国移动 appKey。 */
    public static final String CHINA_MOBILE_APP_KEY = "C7287DF674A481F0F0660582D5FC0076";

    /** 中国移动 appKey（WM）。 */
    public static final String CHINA_MOBILE_APP_KEY_WM = "8EDA995EC43166A0835ADC858BA942F2";

    /** 中国移动运营商类型。 */
    public static final String CHINA_MOBILE_LOGIN_OPERATORTYPE = "CM";

    /** 中国联通 apiKey。 */
    public static final String CHINA_UNICOM_APIKEY = "3b0e873392c0a1712304629582606364";

    /** 中国联通 apiKey（beta）。 */
    public static final String CHINA_UNICOM_APIKEY_BETA = "485f0a5eb5e0a1712304981333942355";

    /** 中国联通 apiKey（WM）。 */
    public static final String CHINA_UNICOM_APIKEY_WM = "7ccc3863dcc0a1971116791051845646";

    /** 中国联通 appId。 */
    public static final String CHINA_UNICOM_APPID = "99166000000000001050";

    /** 中国联通 appSecret。 */
    public static final String CHINA_UNICOM_APPSECRET = "ed22001054d78268bc1367f5432e34bf";

    /** 中国联通 RSA 公钥。 */
    public static final String CHINA_UNICOM_PUBLICKEY =
            "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDL6QIly2NuB7kZ0dsRoP560+KZ4UPcZDze2PYc2ZwxNZSrKmh4FNlARM3ZoG9Rd62W+W2eEa8TB0WwqnumcQsrkhZc7pT3l43QutJe4Fw9NRia/+uzPu0WFnPlUD6t4n2TTxL9WFh2jpABGKcSH9n6gXDXgX7GeghzYClqbt/wkwIDAQAB";

    /** 中国联通 RSA 公钥（beta）。 */
    public static final String CHINA_UNICOM_PUBLICKEY_BETA =
            "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCZX774Z88lZWAWmkxNgk3P3AtXELgjeiedYaIG5/qqnNuDUUvbjj3LI6vPqMAmgMIpnUFChBXQuHPWIPjPXFqL+fMNLrNPERhjYTR60rXUasJzAXJkrvfjfKqe8tMJAapFfm93IOs32F6jojePW7ErcYoYfUl6Dw8FG0x6veJRmQIDAQAB";

    /** 中国联通 RSA 公钥（WM）。 */
    public static final String CHINA_UNICOM_PUBLICKEY_WM =
            "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCwM7Aqq/87qwAei8i4reG9DwuFasZrTB30cbHPy68tWxIBJ4cFyfW9MsDEc3CoexFw0PanhYYpQtyJ+RcISPGjl9bPtM0mS7RqVCNReFp40O9sdKNt8EysY2mplcU6wBOwwRnRIJtsQxPS1/bxApZQD8wkREhyH3pH28Mlo8v1vwIDAQAB";

    /** 中国电信 appId。 */
    public static final String CT_APPID = "8138112402";

    /** 中国电信 appId（WM）。 */
    public static final String CT_APPID_WM = "9393407142";

    /** 中国电信 appSecret。 */
    public static final String CT_APPSECRET = "l8hXfxXOJQdzeSCAbRrTfFfCGRoE5oZr";

    /** 中国电信 appSecret（WM）。 */
    public static final String CT_APPSECRET_WM = "W5j0fFFiW0lSOCyUXnlzq8de5uytGveh";

    /** 电信运营商类型。 */
    public static final String TELECOM_LOGIN_OPERATORTYPE = "CT";

    /** 联通运营商类型。 */
    public static final String UNICOM_LOGIN_OPERATORTYPE = "CU";

    /** 执行类型：移动。 */
    public static String CM_LOGIN_OPERATETYPE_VALUE = "CM";

    /** 执行类型：联通。 */
    public static String CU_LOGIN_OPERATETYPE_VALUE = "CU";

    /** 执行类型：电信。 */
    public static String TELECOM_LOGIN_OPERATETYPE_VALUE = "CT";

    // ==================== 登录事件名 ====================

    public static String EVENTNAME_ABNORMAL = "abnormalEvent";
    public static String EVENTNAME_ACCOUNTLOGIN = "accountLogin";
    public static String EVENTNAME_CHECKA2 = "checkA2";
    public static String EVENTNAME_CLEARLOGINSTATE = "clearLoginState";
    public static String EVENTNAME_CMCCLOGIN = "CMCCAuthLogin";
    public static String EVENTNAME_CTCCLOGIN = "CTCCAuthLogin";
    public static String EVENTNAME_CUCCLOGIN = "CUCCAuthLogin";
    public static String EVENTNAME_FACELOGIN = "faceLogin";
    public static String EVENTNAME_GETACCESSTOKEN = "getAccessToken";
    public static String EVENTNAME_GWCCLOGIN = "GWLogin";
    public static String EVENTNAME_JDAUTHLOGIN = "jdAuthLogin";
    public static String EVENTNAME_ONEKEYREGIST = "onekeyRegister";
    public static String EVENTNAME_PHONELOGIN = "phoneLogin";
    public static String EVENTNAME_PREGETMOBILE = "preGetMobile";
    public static String EVENTNAME_QQCCLOGIN = "QQLogin";
    public static String EVENTNAME_REGIST = "registerAccount";
    public static String EVENTNAME_WXCCLOGIN = "wechatLogin";

    // ==================== 上次登录方式 ====================

    public static String LOGIN_LAST_WAY = "lastLoginWay";
    public static String LOGIN_LAST_WAY_ACCOUNT = "AccountLogin";
    public static String LOGIN_LAST_WAY_MOBILE = "login_mobile";
    public static final String LOGIN_LAST_WAY_PHONENUM = "PhoneNumLogin";
    public static String LOGIN_LAST_WAY_ONEKEY = "oneKeyLogin";
    public static String LOGIN_LAST_WAY_ONEKEY_DAILOG = "dialogOneKeyLogin";
    public static String LOGIN_LAST_WAY_SMS_DAILOG = "dialogSmsLogin";
    public static String LOGIN_LAST_WAY_FACE = "FaceLogin";
    public static String LOGIN_LAST_WAY_FACE_SENDMSG = "FaceLoginSendMsg";
    public static String LOGIN_LAST_WAY_GW = "GWLogin";
    public static String LOGIN_LAST_WAY_GW_BIND = "GWLoginBind";
    public static String LOGIN_LAST_WAY_GW_SENDMSG = "GWLoginSendMsg";
    public static String LOGIN_LAST_WAY_JDAUTH = "jdAuthLogin";
    public static String LOGIN_LAST_WAY_JDAUTH_SENDMSG = "jdAuthLoginSendMsg";
    public static String LOGIN_LAST_WAY_QQ = "QQLogin";
    public static String LOGIN_LAST_WAY_QQ_BIND = "QQLoginBind";
    public static String LOGIN_LAST_WAY_QQ_SENDMSG = "QQLoginSendMsg";
    public static String LOGIN_LAST_WAY_WX = "WXLogin";
    public static String LOGIN_LAST_WAY_WX_BIND = "WXLoginBind";
    public static String LOGIN_LAST_WAY_WX_SENDMSG = "WXLoginSendMsg";
    public static String LOGIN_LAST_WAY_WX_SENDMSG_PAGE = "WXLoginSendMsgPageId";
    public static String LOGIN_LAST_WAY_CHINAMOBILE_VOICE_VERIFICATION = "ChinaLoginVoiceVerification";
    public static String LOGIN_LAST_WAY_TELECOM_OPERATERTYPE = "telecomLogin_operaterType";
    public static String LOGIN_BIND_GW_LAST_WAY_ACCOUNT = "GWbindLoginAccountLogin";
    public static String LOGIN_BIND_QQ_LAST_WAY_ACCOUNT = "QQbindLoginAccountLogin";
    public static String LOGIN_BIND_QQ_LAST_WAY_ONEKEY = "QQbindLoginOneKeyLogin";
    public static String LOGIN_BIND_QQ_LAST_WAY_SMS = "QQbindLoginSmsLogin";
    public static String LOGIN_BIND_WX_LAST_WAY_ACCOUNT = "WXbindLoginAccountLogin";
    public static String LOGIN_BIND_WX_LAST_WAY_ONEKEY = "WXbindLoginOneKeyLogin";
    public static String LOGIN_BIND_WX_LAST_WAY_SMS = "WXbindLoginSmsLogin";

    // ==================== 页面 / 路由 ====================

    /** 登录页 Activity。 */
    public static final String LOGINACTIVITY_PATH = "com.jd.lib.login.LoginActivity";

    /** 国际版登录页。 */
    public static final String LOGINAGLOBAL_PATH = "com.jingdong.global.bundles.login.LoginActivity";

    public static final String JUMP_FACE_LOGIN = "jumpFaceLogin";
    public static final String JUMP_MSGCODE_FRAGMENT = "jumpMsgCodeLogin";
    public static final String JUMP_NEW_LOGIN_FRAGMENT = "jumpNewLogin";
    public static final String JUMP_ONEKEY_LOGIN_FRAGMENT = "jumpNewOnekeyLogin";
    public static final String JUMP_WX_LOGIN_FRAGMENT = "jumpNewWXLogin";
    public static final String JUMP_REQUEST = "jumpRequest";
    public static final String JUMP_DES = "jumpDes";

    // ==================== 埋点 / SPM ====================

    /** 登录页 SPM bizId。 */
    public static String LOGIN_PERFORM_BIZID = "53";

    /** 登录广播 bizId。 */
    public static String LOGIN_PERFORM_MAINBROAD_BIZID = "410";

    /** JCAP 广播 bizId。 */
    public static String JCAP_PERFORM_MAINBROAD_BIZID = "486";

    // ==================== 上报时间 ====================

    public static String APP_SENDLOGINEVENT_TIME_KEY = "appSendLoginEventTime";
    public static String BEWTEENSDK_ANDAPP_SENDLOGINEVENT_TIMESTAMP_KEY =
            "betweenSdkAndAppSendLoginEventTimeStamp";
    public static String SDK_SENDLOGINEVENT_TIME_KEY = "sdkSendLoginEventTime";

    /** 上报时间窗口（秒）。 */
    public static int SDK_BEGINSENDEVENT_TIMESTAMP = 100;
    public static int SDK_BEGINSENDEVENT_TIMESTAMP_MAX = 300;

    // ==================== 其他 ====================

    /** 微信授权检查广播。 */
    public static String WXAUTH_CHECK_ACTION = "com.jingdong.app.mall.wxauthcheckreceiver";
    public static String WXAUTH_CHECK_FLAG_KEY = "wxAuthCheckFlag";
    public static String WXAUTH_CHECK_FLAG_VALUE = "wxAuthCheck";

    /** 登录广播 action（JDLoginRouter.getLoginNotification）。 */
    public static String LOGIN_NOTIFICATION_ACTION = "com.jingdong.action.user.login.in";

    /** 登录来源。 */
    public static final String LOGIN_SOURCE_KEY = "loginSource";
    public static String LOGIN_SOURCE = "loginSource";

    /** 用户切换相关。 */
    public static String USER_SWITCH_LAST_PIN = "userSwitch_lastUser_pin";
    public static String VALUE_USER_SWITCH = "userSwitch_swtich";
    public static String VALUE_USER_SWITCH_ADD = "userSwitch_addUser";
    public static String VALUE_USER_SWITCH_TIMEOUT = "userSwitch_timeoutUser";

    /** 预取号结果码。 */
    public static String KEY_PREGETMOBILE_HASLOGIN = "111";
    public static String KEY_PREGETMOBILE_HASNOTACCENTPRIVACY = "110";
    public static String KEY_PREGETMOBILE_SWITCHCLOSED = "112";
    public static String KEY_PREGETMOBILE_RESULT_NULL = "113";

    /** 预取号提示文案。 */
    public static String VALUE_PREGETMOBILE_HASHLOGIN = "当前已登陆了哦";
    public static String VALUE_PREGETMOBILE_HASNOTACCENTPRIVACY = "未同意隐私";
    public static String VALUE_PREGETMOBILE_SWITCHCLOSED = "开关关闭了哦";
    public static String VALUE_PREGETMOBILE_RESULT_NULL = "预取号请求接口成功，但是返回的数据是空哦";

    public static List<Long> enterTimestamps;
}
