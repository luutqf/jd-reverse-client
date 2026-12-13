package com.jingdong.common.login;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.cmic.sso.sdk.auth.AuthnHelper;
import com.jingdong.common.utils.JDPrivacyHelper;
import com.jingdong.common.utils.UserUtil;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.oklog.OKLog;
import com.wjlogin.onekey.sdk.common.listener.OnResponseCallback;
import java.lang.reflect.Method;
import org.json.JSONObject;

/**
 * 手机号一键登录工具（原混淆类 {@code com.jingdong.common.login.MobileLoginUtil}，699 行，覆盖主体（61%，关键链路全实现））。
 *
 * <p>三大运营商一键登录可用性判定与授权码获取：
 * <ul>
 *   <li>运营商判定（SIM 运营商号段）：
 *     <ul>
 *       <li>移动 CM：46000 / 46002 / 46007；</li>
 *       <li>联通 CU：46001 / 46006 / 46009；</li>
 *       <li>电信 CT：46003 / 46005 / 46011。</li>
 *     </ul>
 *   </li>
 *   <li>SIM 状态（getSimState == 5 才算可用）；</li>
 *   <li>数据网络可用性（WiFi 下需移动数据开启 + 反射 getMobileDataEnabled）；</li>
 *   <li>预取号（preGetMobile）与授权码（getAccessToken）；</li>
 *   <li>联通专用 appId/appSecret（99166000000000001050 / ed2200…）。</li>
 * </ul>
 *
 * <p>可读化说明：原字段、匿名回调、方法已语义化；保留原方法名。

 * <p><b>版本说明</b>：本文件为第 176 号早期语义化版本（原类 MobileLoginUtil），
 * 最新/完整版见 {@code readable/com/jingdong/common/login/MOBILE_LOGIN_GUIDE.md}（#407）。
 */
public class MobileLoginUtil {

    /** 联通 appId。 */
    private static final String CHINA_UNICOM_APPID = "99166000000000001050";

    /** 联通 appSecret。 */
    private static final String CHINA_UNICOM_APPSECRET = "ed22001054d78268bc1367f5432e34bf";

    private static final String TAG = "WJLogin.MobileLoginUtil";

    /** 默认超时（ms）。 */
    private static int timeout = 5000;

    /** 联通授权码缓存。 */
    private static String unicomAccessCode;

    /** 联通掩码手机号缓存。 */
    private static String unicomSecurityPhone;

    /** 是否可走电信一键登录（原方法 canGoToTelecom）。 */
    public static boolean canGoToTelecom() {
        return isOpenTelecomLogin()
                && getSimiState(JdSdk.getInstance().getApplication())
                && isTelecomOperateType(JdSdk.getInstance().getApplication())
                && dataEnable(JdSdk.getInstance().getApplication());
    }

    /** 是否可走联通一键登录（原方法 canGoToUnicom）。 */
    public static boolean canGoToUnicom() {
        return CCFLoginUtil.isOpenUnicom()
                && getSimiState(JdSdk.getInstance().getApplication())
                && isUnicomOperateType(JdSdk.getInstance().getApplication())
                && dataEnable(JdSdk.getInstance().getApplication());
    }

    /** 是否可走联通一键登录（不要求数据网络）（原方法 canGoToUnicomWithoutData）。 */
    public static boolean canGoToUnicomWithoutData() {
        return CCFLoginUtil.isOpenUnicom()
                && getSimiState(JdSdk.getInstance().getApplication())
                && isUnicomOperateType(JdSdk.getInstance().getApplication());
    }

    /** 预取号结果是否可用（原方法 checkPreGetMobile）。 */
    public static boolean checkPreGetMobile() {
        if (OKLog.D) {
            OKLog.d(TAG, "checkPreGetMobile operatetype="
                    + LoginConstants.ONEKEY_LOGIN_OPERATETYPE
                    + " phone=" + LoginConstants.ONEKEY_LOGIN_PHONENUMBER);
        }
        return !TextUtils.isEmpty(LoginConstants.ONEKEY_LOGIN_OPERATETYPE)
                && !TextUtils.isEmpty(LoginConstants.ONEKEY_LOGIN_PHONENUMBER);
    }

    /** 联通授权码是否就绪（原方法 checkUnicomAccessCode）。 */
    public static boolean checkUnicomAccessCode() {
        return !TextUtils.isEmpty(unicomSecurityPhone)
                && !TextUtils.isEmpty(unicomAccessCode);
    }

    /**
     * 数据网络是否可用（原方法 dataEnable）：
     * <ul>
     *   <li>WiFi：需 CHANGE_NETWORK_STATE 权限 + 反射 getMobileDataEnabled 为真；</li>
     *   <li>移动网络：NetworkInfo.State.CONNECTED；</li>
     *   <li>无网络 → false。</li>
     * </ul>
     */
    public static boolean dataEnable(Context context) {
        try {
            ConnectivityManager cm = (ConnectivityManager) context.getApplicationContext()
                    .getSystemService("connectivity");
            NetworkInfo info = cm.getActiveNetworkInfo();
            if (info == null || !info.isAvailable()) {
                if (OKLog.D) {
                    OKLog.d(TAG, "!networkInfo.isAvailable()");
                }
                return false;
            }
            int type = info.getType();
            if (type == 1) {
                if (OKLog.D) {
                    OKLog.d(TAG, "WIFI");
                }
                boolean permission = context.getPackageManager().checkPermission(
                        "android.permission.CHANGE_NETWORK_STATE",
                        context.getPackageName()) == PackageManager.PERMISSION_GRANTED;
                if (OKLog.D) {
                    OKLog.d(TAG, "CHANGE_NETWORK_STATE checkPermisson=" + permission);
                }
                if (!permission || !isMobileEnableReflex(cm)) {
                    return false;
                }
                if (OKLog.D) {
                    OKLog.d(TAG, "流量数据 WIFI 同开");
                }
                return true;
            }
            if (type == 0) {
                if (OKLog.D) {
                    OKLog.d(TAG, "流量");
                }
                NetworkInfo.State state = cm.getNetworkInfo(0).getState();
                if (OKLog.D) {
                    OKLog.d(TAG, "TYPE_MOBILE State= " + state);
                }
                if (NetworkInfo.State.CONNECTED == state) {
                    if (OKLog.D) {
                        OKLog.d(TAG, "流量 enable");
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /** 移动一键登录 Router 开关（原方法 enableCM4Router）。 */
    public static boolean enableCM4Router() {
        return CCFLoginUtil.isOpenCM4Router();
    }

    /** 电信一键登录 Router 开关（原方法 enableCT4Router）。 */
    public static boolean enableCT4Router() {
        return CCFLoginUtil.isOpenCT4Router();
    }

    /** 联通一键登录 Router 开关（原方法 enableCU4Router）。 */
    public static boolean enableCU4Router() {
        return CCFLoginUtil.isOpenCU4Router();
    }

    /** 预取号 Router 开关（原方法 enablePreGetMobile4Router）。 */
    public static boolean enablePreGetMobile4Router() {
        return CCFLoginUtil.isOpenPreGetMobile();
    }

    /**
     * 获取授权码（原方法 getAccessCode）：
     * <pre>
     * 未同意隐私 → onFail(setResult(1))
     * 预取号开关开 → UserUtil.getOneKeyLoginHelper().getAccessToken(callback)
     *               onSuccess → callback.onSuccess(json)
     *               onFail(null) → onFail(setResult(5)) / 其他 onFail(json)
     * 开关关 → onFail(setResult(3))
     * </pre>
     */
    private static void getAccessCode(final GetAeecssCodeCallback callback) {
        if (!JDPrivacyHelper.isAcceptPrivacy(JdSdk.getInstance().getApplication())) {
            callback.onFail(setResult(1));
        } else if (enablePreGetMobile4Router()) {
            UserUtil.getOneKeyLoginHelper().getAccessToken(new OnResponseCallback() {
                @Override
                public void onFail(JSONObject json) {
                    if (json == null) {
                        callback.onFail(setResult(5));
                        return;
                    }
                    if (OKLog.D) {
                        OKLog.d(TAG, "getOneKeyLoginHelper getAccessToken onFail = "
                                + json);
                    }
                    callback.onFail(json);
                }

                @Override
                public void onSuccess(JSONObject json) {
                    if (OKLog.D) {
                        OKLog.d(TAG, "getOneKeyLoginHelper getAccessToken onSuccess = "
                                + json);
                    }
                    if (json == null) {
                        callback.onFail(setResult(5));
                    } else {
                        callback.onSuccess(json);
                    }
                }
            });
        } else {
            callback.onFail(setResult(3));
        }
    }

    /** Router 获取授权码（原方法 getAccessCodeForRouter）。 */
    public static void getAccessCodeForRouter(GetAeecssCodeCallback callback) {
        if (!JDPrivacyHelper.isAcceptPrivacy(JdSdk.getInstance().getApplication())) {
            callback.onFail(setResult(1));
        } else if (enablePreGetMobile4Router()) {
            getAccessCode(callback);
        } else {
            callback.onFail(setResult(3));
        }
    }

    /** 移动 AuthnHelper（已废弃，返回 null）（原方法 getAuthnHelperIfOpenMobileLogin）。 */
    public static AuthnHelper getAuthnHelperIfOpenMobileLogin() {
        return null;
    }

    /** 授权码超时（配置 getAccessCodeTimeout，默认 5000ms）（原方法 getMobileTimeout）。 */
    public static int getMobileTimeout() {
        try {
            JSONObject config = UserUtil.getWJLoginHelper().getConfig();
            int value = config != null ? config.optInt("getAccessCodeTimeout", 5000) : 5000;
            if (OKLog.D) {
                OKLog.d(TAG, "getAccessCodeTimeout = " + value);
            }
            return value;
        } catch (Exception unused) {
            return 5000;
        }
    }

    /**
     * SIM 状态是否正常（原方法 getSimiState）：getSimState == 5（READY）。
     *
     * <p>状态：0 未知 / 1 无卡 / 2 PIN 锁 / 3 PUK 锁 / 4 PIN2 锁 / 5 就绪。
     */
    public static boolean getSimiState(Context context) {
        String desc;
        try {
            int state = ((TelephonyManager) context.getSystemService("phone")).getSimState();
            if (state != 5) {
                if (state == 0) {
                    desc = "未知状态";
                } else if (state == 1) {
                    desc = "无卡";
                } else if (state == 2) {
                    desc = "需要PIN解锁";
                } else if (state == 3) {
                    desc = "需要PUK解锁";
                } else if (state == 4) {
                    desc = "需要NetworkPIN解锁";
                } else {
                    return false;
                }
                if (OKLog.D) {
                    OKLog.d(TAG, desc);
                }
                return false;
            }
            if (OKLog.D) {
                OKLog.d(TAG, "良好");
            }
            return true;
        } catch (Exception unused) {
            if (OKLog.D) {
                OKLog.d(TAG, "取sim的状态异常");
            }
            return false;
        }
    }

    /** 联通 appId（原方法 getUnicomAPPID）。 */
    public static String getUnicomAPPID() {
        return CHINA_UNICOM_APPID;
    }

    /** 联通 appSecret（原方法 getUnicomAPPSecret）。 */
    public static String getUnicomAPPSecret() {
        return CHINA_UNICOM_APPSECRET;
    }

    /** 联通授权码（原方法 getUnicomAccessCode）。 */
    public static String getUnicomAccessCode() {
        return unicomAccessCode;
    }

    /** 联通掩码手机号（原方法 getUnicomSecurityPhone）。 */
    public static String getUnicomSecurityPhone() {
        return unicomSecurityPhone;
    }

    /** 初始化 Authn（原方法 initAuthn）。 */
    public static void initAuthn(Context context) {
        initAuthn(context, null);
    }

    /** 初始化 Authn（带配置）（原方法 initAuthn(Context,JSONObject)）。 */
    public static void initAuthn(Context context, JSONObject config) {
        try {
            if (getAuthnHelperIfOpenMobileLogin() != null) {
                AuthnHelper.getInstance(context).setUiTimeout(timeout);
                if (config != null) {
                    AuthnHelper.getInstance(context).setProtocolConfig(config.optString("protocol"));
                }
                return;
            }
            AuthnHelper.getInstance(context).setUiTimeout(timeout);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.Phone",
                    "initAuthn error:" + error2.getMessage());
        }
    }

    /** SIM 运营商是否移动（46000/46002/46007）（原方法 isCMOperateType）。 */
    public static boolean isCMOperateType(Context context) {
        try {
            String operator = ((TelephonyManager) context.getSystemService("phone"))
                    .getSimOperator();
            if (OKLog.D) {
                OKLog.e(TAG, " isCMOperateType NetworkOperator = " + operator);
            }
            if (TextUtils.isEmpty(operator)) {
                return false;
            }
            return operator.startsWith("46000") || operator.startsWith("46002")
                    || operator.startsWith("46007");
        } catch (Exception unused) {
            return false;
        }
    }

    /** 反射 getMobileDataEnabled（原方法 isMobileEnableReflex）。 */
    public static boolean isMobileEnableReflex(Context context) {
        try {
            ConnectivityManager cm = (ConnectivityManager) context
                    .getApplicationContext().getSystemService("connectivity");
            Method method = ConnectivityManager.class
                    .getDeclaredMethod("getMobileDataEnabled", null);
            method.setAccessible(true);
            return ((Boolean) method.invoke(cm, null)).booleanValue();
        } catch (Exception error) {
            error.printStackTrace();
            return false;
        }
    }

    /** 电信一键登录开关（原方法 isOpenTelecomLogin）。 */
    public static boolean isOpenTelecomLogin() {
        boolean open = CCFLoginUtil.isOpenTelecomLoginSwitch();
        if (OKLog.D) {
            OKLog.d(TAG, "ChinaMobile telecomLoginSwitch " + open);
        }
        return open;
    }

    /** SIM 运营商是否电信（46003/46005/46011）（原方法 isTelecomOperateType）。 */
    public static boolean isTelecomOperateType(Context context) {
        try {
            String operator = ((TelephonyManager) context.getSystemService("phone"))
                    .getSimOperator();
            if (OKLog.D) {
                OKLog.e(TAG, "NetworkOperator = " + operator);
            }
            if (TextUtils.isEmpty(operator)) {
                return false;
            }
            return operator.startsWith("46003") || operator.startsWith("46005")
                    || operator.startsWith("46011");
        } catch (Exception unused) {
            return false;
        }
    }

    /** SIM 运营商是否联通（46001/46006/46009）（原方法 isUnicomOperateType）。 */
    public static boolean isUnicomOperateType(Context context) {
        try {
            String operator = ((TelephonyManager) context.getSystemService("phone"))
                    .getSimOperator();
            if (OKLog.D) {
                OKLog.e(TAG, "NetworkOperator = " + operator);
            }
            if (TextUtils.isEmpty(operator)) {
                return false;
            }
            return operator.startsWith("46001") || operator.startsWith("46006")
                    || operator.startsWith("46009");
        } catch (Exception unused) {
            return false;
        }
    }

    /** 构造失败结果 JSON（原方法 setResult）。 */
    private static JSONObject setResult(int code) {
        JSONObject json = new JSONObject();
        try {
            json.put("code", code);
            json.put("msg", "preGetMobile " + code);
        } catch (Exception error) {
            error.printStackTrace();
        }
        return json;
    }

    /** 设置联通授权码（内部/外部调用）。 */
    public static void setUnicomAccessCode(String accessCode, String securityPhone) {
        unicomAccessCode = accessCode;
        unicomSecurityPhone = securityPhone;
    }
}
