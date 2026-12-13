package com.jingdong.common.login;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.jd.stat.security.jma.JMA;
import com.jingdong.app.mall.bundle.jdrhsdk.api.JDRiskHandleManager;
import com.jingdong.common.utils.CommonBase;
import com.jingdong.common.utils.StatisticsReportUtil;
import com.jingdong.common.utils.UserUtil;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.constant.Constants;
import com.jingdong.jdsdk.utils.JDSharedPreferences;
import com.jingdong.jdsdk.utils.Md5Encrypt;
import com.jingdong.sdk.baseinfo.BaseInfo;
import com.jingdong.sdk.oklog.OKLog;
import java.net.URLEncoder;
import jd.wjlogin_sdk.common.WJLoginHelper;

/**
 * 登录安全存储与 Cookie 拼接（原混淆类 {@code com.jingdong.common.login.SafetyManager}，134 行）。
 *
 * <p>两大职责：
 * <ol>
 *   <li><b>加密 SharedPreferences</b>：文件名 = MD5(Android ID + "_applogin_encrypt")，
 *       提供 get/put String/Int/Long/Boolean 全套；</li>
 *   <li><b>登录 Cookie 拼接</b> {@link #getCookies()}：
 *     <pre>
 * pin=URLEncoded(pin); wskey=A2; whwswswws=JMA软指纹;
 * unionwsws=合并指纹; x-rp-evtoken=风控token; sdtoken=SD token;
 *     </pre>
 *   </li>
 * </ol>
 *
 * <p>另提供 {@link #initEncryptKey()}：初始化 `miaoShaKey`（首次生成 DeviceUUID 并持久化）。
 */
public class SafetyManager {

    private static final String TAG = "SafetyManager";

    /** SP 文件名缓存。 */
    private static String fileName;

    /** 加密 SP 实例。 */
    private static SharedPreferences mSharedPreferences;

    /** Android ID（原方法 getAndroidid）。 */
    private static String getAndroidid() {
        try {
            return BaseInfo.getAndroidId();
        } catch (Exception unused) {
            return "";
        }
    }

    /** 读 boolean（原方法 getBoolean）。 */
    public static boolean getBoolean(String key, boolean defaultValue) {
        return getSharedPreferences().getBoolean(key, defaultValue);
    }

    /**
     * 拼接登录 Cookie（原方法 getCookies）：
     * `pin`/`wskey`(A2)/`whwswswws`(JMA 软指纹)/`unionwsws`(合并指纹)/
     * `x-rp-evtoken`(风控)/`sdtoken`(安全 SDK)。
     */
    public static String getCookies() {
        String cookies = "";
        try {
            WJLoginHelper helper = UserUtil.getWJLoginHelper();
            String pin = "";
            String a2 = "";
            if (helper != null) {
                pin = helper.getPin();
                a2 = helper.getA2();
            }
            String unionFingerPrint = DeviceFingerUtil.getUnionFingerPrint();
            String softFingerprint = JMA.getSoftFingerprint(
                    JdSdk.getInstance().getApplication());
            String riskHandleToken = JDRiskHandleManager.getInstance().getRiskHandleToken();
            String sdToken = JDRiskHandleManager.getInstance().getSdToken();
            if (!TextUtils.isEmpty(pin)) {
                cookies = "pin=" + URLEncoder.encode(pin, "UTF-8") + ";";
            }
            if (!TextUtils.isEmpty(a2)) {
                cookies = cookies + "wskey=" + a2 + ";";
            }
            if (!TextUtils.isEmpty(softFingerprint)) {
                cookies = cookies + "whwswswws=" + softFingerprint + ";";
            }
            if (!TextUtils.isEmpty(unionFingerPrint)) {
                cookies = cookies + "unionwsws=" + unionFingerPrint + ";";
            }
            if (!TextUtils.isEmpty(riskHandleToken)) {
                cookies = cookies + "x-rp-evtoken=" + riskHandleToken + ";";
            }
            if (!TextUtils.isEmpty(sdToken)) {
                cookies = cookies + "sdtoken=" + sdToken + ";";
            }
            if (OKLog.I) {
                OKLog.i(TAG, "getCookiesNew==== " + cookies);
            }
        } catch (Throwable unused) {
        }
        return cookies;
    }

    /** 读 int（原方法 getIntValue）。 */
    public static int getIntValue(String key) {
        return getSharedPreferences().getInt(key, 0);
    }

    /** 读 long（原方法 getLongValue）。 */
    public static long getLongValue(String key) {
        return getSharedPreferences().getLong(key, 0L);
    }

    /** SP 文件名 = MD5(Android ID + "_applogin_encrypt")（原方法 getShName）。 */
    private static String getShName() {
        if (TextUtils.isEmpty(fileName)) {
            fileName = Md5Encrypt.md5(getAndroidid() + "_applogin_encrypt");
        }
        return fileName;
    }

    /** 加密 SP 实例（原方法 getSharedPreferences）。 */
    private static SharedPreferences getSharedPreferences() {
        if (mSharedPreferences == null) {
            mSharedPreferences = new JDSharedPreferences(
                    JdSdk.getInstance().getApplicationContext(), getShName(), 0);
        }
        return mSharedPreferences;
    }

    /** 读 String（原方法 getString）。 */
    public static String getString(String key, String defaultValue) {
        return getSharedPreferences().getString(key, defaultValue);
    }

    /** 初始化加密 key（原方法 initEncryptKey）：首次写 ENCRYPT_KEY，并设置 miaoShaKey。 */
    public static void initEncryptKey() {
        SharedPreferences sp = CommonBase.getJdSharedPreferences();
        String key = sp.getString(Constants.ENCRYPT_KEY, null);
        if (TextUtils.isEmpty(key)) {
            key = StatisticsReportUtil.genarateDeviceUUID(
                    JdSdk.getInstance().getApplicationContext());
            sp.edit().putString(Constants.ENCRYPT_KEY, key).commit();
        }
        CommonBase.miaoShaKey = key;
    }

    /** 写 boolean（原方法 putBoolean）。 */
    public static void putBoolean(String key, boolean value) {
        getSharedPreferences().edit().putBoolean(key, value).commit();
    }

    /** 写 int（原方法 putInt）。 */
    public static void putInt(String key, int value) {
        getSharedPreferences().edit().putInt(key, value).commit();
    }

    /** 写 long（原方法 putLong）。 */
    public static void putLong(String key, long value) {
        getSharedPreferences().edit().putLong(key, value).commit();
    }

    /** 写 String（原方法 putString）。 */
    public static void putString(String key, String value) {
        getSharedPreferences().edit().putString(key, value).commit();
    }

    /** 保存 Cookie（原方法 saveCookies，空实现）。 */
    public static void saveCookies(String cookies) {
    }
}
