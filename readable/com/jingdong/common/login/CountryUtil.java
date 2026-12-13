package com.jingdong.common.login;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import com.jd.sdk.language.Language;
import com.jd.sdk.language.LanguageConfig;
import com.jd.sdk.language.MultiLanguageManager;
import com.jingdong.common.ActivityManagerUtil;
import com.jingdong.common.ExtendTextViewUtils;
import com.jingdong.common.utils.UserUtil;
import com.jingdong.sdk.oklog.OKLog;
import com.wjlogin.onekey.sdk.c.c;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import jd.wjlogin_sdk.common.listener.OnDataCallback;
import jd.wjlogin_sdk.model.ErrorResult;
import jd.wjlogin_sdk.model.FailResult;
import jd.wjlogin_sdk.model.SuccessResult;

/**
 * 逆向注释：`com/jingdong/common/login/CountryUtil.java`
 *
 * <p>模块：登录链路。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`GET_COUNTRY_JSON_TIMESTAMP_DEFAULT`、`dailogloginGetcountrycodebyipSuccess`、`getCountryJsonTimestamp`、`pageloginGetcountrycodebyipSuccess`、`publicCountryJson`、`saveCountryJsonTime`。
 *
 * <h3>成员方法（13 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>checkCountryCodeByIP</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>checkLBS</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getCountryCodeByIP</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getCountryCodeByIPLocal</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>onFail</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>onSuccess</code></td><td>1</td></tr>
 * <tr><td>8</td><td>private</td><td><code>isAppSimplifiedChinese</code></td><td>0</td></tr>
 * <tr><td>9</td><td>private</td><td><code>isChinaTimeZone</code></td><td>0</td></tr>
 * <tr><td>10</td><td>private</td><td><code>isChinaTimeZoneId</code></td><td>0</td></tr>
 * <tr><td>11</td><td>private</td><td><code>isUTC8Offset</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>report</code></td><td>6</td></tr>
 * <tr><td>13</td><td>public</td><td><code>setDefaultCountryjson</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class CountryUtil {
    private static final String DEFAULT_COUNTRYJSON = "{\"country\":\"中国\",\"countryCode\":\"86\"}";
    private static final String DEFAULT_COUNTRYJSON_EN = "{\"enCountry\":\"China\",\"countryCode\":\"86\"}";
    private static final String DEFAULT_COUNTRYJSON_ZH_RHK = "{\"chtHKCountry\":\"中國\",\"countryCode\":\"86\"}";
    public static long GET_COUNTRY_JSON_TIMESTAMP_DEFAULT = 86400000;
    private static int chinaTimeZone = 0;
    private static String countryJsonKey = "countryJsonKey";
    public static boolean dailogloginGetcountrycodebyipSuccess = false;
    public static long getCountryJsonTimestamp = 86400000;
    public static boolean pageloginGetcountrycodebyipSuccess = false;
    private static int provinceId = 0;
    public static String publicCountryJson = null;
    private static int regionId = 0;
    public static long saveCountryJsonTime = 0;
    private static String saveCountryJsonTimeKey = "saveCountryJsonTimeKey";
    private static int simplifiedChineseLocale;

    /* JADX INFO: renamed from: com.jingdong.common.login.CountryUtil$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$jd$sdk$language$Language;

        static {
            int[] iArr = new int[Language.values().length];
            $SwitchMap$com$jd$sdk$language$Language = iArr;
            try {
                iArr[Language.en_rUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$jd$sdk$language$Language[Language.zh_rHK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static boolean checkCountryCodeByIP() {
        if (OKLog.D) {
            OKLog.d("WJLogin.CountryUtil", " checkCountryCodeByIP PAGELOGIN_GETCOUNTRYCODEBYIP_SUCCESS=" + pageloginGetcountrycodebyipSuccess + " DAILOGLOGIN_GETCOUNTRYCODEBYIP_SUCCESS=" + dailogloginGetcountrycodebyipSuccess);
            OKLog.d("WJLogin.CountryUtil", " checkCountryCodeByIP PUBLIC_COUNTRY_JSON=" + publicCountryJson + " GET_COUNTRY_JSON_TIMESTAMP=" + getCountryJsonTimestamp);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        report("1000", jCurrentTimeMillis, "checkCountryCodeByIP", "", "0", publicCountryJson);
        if (CCFLoginUtil.getCountryCodeByIPSwitch() && ((pageloginGetcountrycodebyipSuccess || dailogloginGetcountrycodebyipSuccess) && !TextUtils.isEmpty(publicCountryJson))) {
            if (OKLog.D) {
                OKLog.d("WJLogin.CountryUtil", "(currTime-SAVE_COUNTRY_JSON_TIME)=" + (jCurrentTimeMillis - saveCountryJsonTime));
            }
            if (jCurrentTimeMillis - saveCountryJsonTime <= getCountryJsonTimestamp) {
                return true;
            }
        }
        return false;
    }

    private static boolean checkLBS() {
        int index;
        regionId = LoginLocationUtil.getCacheLocation().getRegionId();
        provinceId = LoginLocationUtil.getCacheLocation().getProvinceId();
        if (OKLog.D) {
            OKLog.d("WJLogin.CountryUtil", " getCountryCodeByIP checkLBS（） regionId=" + regionId + " provinceId=" + provinceId);
        }
        return regionId != 0 || (index = provinceId) == 0 || 32 == index || 52993 == index;
    }

    public static void getCountryCodeByIP() {
        getCountryCodeByIPLocal(LoginConstans.GET_COUNTRY_BYIP_SCENID_MAININIT);
    }

    public static void getCountryCodeByIPLocal(int index) {
        OKLog.d("WJLogin.CountryUtil", " getCountryCodeByIPLocal");
        try {
            if (!CCFLoginUtil.getCountryCodeByIPSwitch()) {
                if (OKLog.D) {
                    OKLog.d("WJLogin.CountryUtil", " getCountryCodeByIP 总开关关闭了");
                    return;
                }
                return;
            }
            if (LoginUserBase.hasLogin()) {
                if (OKLog.D) {
                    OKLog.d("WJLogin.CountryUtil", " getCountryCodeByIP 已登录不调接口");
                    return;
                }
                return;
            }
            if (!checkLBS()) {
                if (OKLog.D) {
                    OKLog.d("WJLogin.CountryUtil", " getCountryCodeByIP 定位获取到是国内");
                    return;
                }
                return;
            }
            if (isAppSimplifiedChinese() && isChinaTimeZone()) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (OKLog.D) {
                OKLog.d("WJLogin.CountryUtil", " getCountryCodeByIP in currentTime =" + jCurrentTimeMillis);
            }
            getCountryJsonTimestamp = CCFLoginUtil.getCountryCodeByIPDuration();
            String string = SafetyManager.getString(saveCountryJsonTimeKey, "");
            if (!TextUtils.isEmpty(string)) {
                saveCountryJsonTime = Long.parseLong(string);
            }
            String string2 = SafetyManager.getString(countryJsonKey, "");
            publicCountryJson = string2;
            long value = saveCountryJsonTime;
            if (jCurrentTimeMillis - value <= 0 || jCurrentTimeMillis - value > getCountryJsonTimestamp || TextUtils.isEmpty(string2)) {
                publicCountryJson = "";
                final long jCurrentTimeMillis2 = System.currentTimeMillis();
                UserUtil.getWJLoginHelper().getCountryCodeByIP(new OnDataCallback<SuccessResult>() { // from class: com.jingdong.common.login.CountryUtil.1
                    @Override // jd.wjlogin_sdk.common.listener.OnCommonCallback
                    public void onError(ErrorResult errorResult) {
                        String text2;
                        String message;
                        String errorMsg;
                        if (OKLog.D) {
                            OKLog.d("WJLogin.CountryUtil", " getCountryCodeByIP onError " + errorResult.getErrorCode() + ExtendTextViewUtils.SPACE + errorResult.getErrorMsg() + "  time=" + System.currentTimeMillis());
                        }
                        if (errorResult != null) {
                            text2 = errorResult.getErrorCode() + "";
                            errorMsg = errorResult.getErrorMsg();
                            message = errorResult.getException() != null ? errorResult.getException().getMessage() : "";
                        } else {
                            text2 = c.field50748;
                            message = "";
                            errorMsg = message;
                        }
                        CountryUtil.report(text2, 0L, "getCountryCodeByIP_onError", "", "" + (System.currentTimeMillis() - jCurrentTimeMillis2), "code:" + text2 + "; msg:" + errorMsg + "; exception:" + message);
                    }

                    @Override // jd.wjlogin_sdk.common.listener.OnCommonCallback
                    public void onFail(FailResult failResult) {
                        String text2;
                        String message;
                        if (OKLog.D) {
                            OKLog.d("WJLogin.CountryUtil", " getCountryCodeByIP onFail " + ((int) failResult.getReplyCode()) + ExtendTextViewUtils.SPACE + failResult.getMessage() + "  time=" + System.currentTimeMillis());
                        }
                        if (failResult != null) {
                            text2 = ((int) failResult.getReplyCode()) + "";
                            message = failResult.getMessage();
                        } else {
                            text2 = c.field50748;
                            message = "";
                        }
                        CountryUtil.report(text2, 0L, "getCountryCodeByIP_onFail", "", "" + (System.currentTimeMillis() - jCurrentTimeMillis2), "code:" + text2 + "; msg:" + message);
                    }

                    @Override // jd.wjlogin_sdk.common.listener.OnDataCallback
                    public void onSuccess(SuccessResult successResult) {
                        if (OKLog.D) {
                            OKLog.d("WJLogin.CountryUtil", " getCountryCodeByIP onSuccess");
                        }
                        if (successResult == null) {
                            CountryUtil.publicCountryJson = CountryUtil.setDefaultCountryjson();
                        } else if (!TextUtils.isEmpty(successResult.getStrVal())) {
                            CountryUtil.publicCountryJson = successResult.getStrVal();
                            CountryUtil.saveCountryJsonTime = System.currentTimeMillis();
                            SafetyManager.putString(CountryUtil.saveCountryJsonTimeKey, CountryUtil.saveCountryJsonTime + "");
                            SafetyManager.putString(CountryUtil.countryJsonKey, CountryUtil.publicCountryJson);
                        }
                        if (OKLog.D) {
                            OKLog.d("WJLogin.CountryUtil", " getCountryCodeByIP onSuccess successResult=" + successResult.getStrVal() + " time=" + System.currentTimeMillis());
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(" getCountryCodeByIP onSuccess PUBLIC_COUNTRY_JSON=");
                            sb2.append(CountryUtil.publicCountryJson);
                            OKLog.d("WJLogin.CountryUtil", sb2.toString());
                        }
                        CountryUtil.report("0", 0L, "getCountryCodeByIP_onSuccess", "", "" + (System.currentTimeMillis() - jCurrentTimeMillis2), CountryUtil.publicCountryJson);
                    }
                });
            } else {
                if (OKLog.D) {
                    OKLog.d("WJLogin.CountryUtil", " getCountryCodeByIP 在缓存时间内");
                }
                report("0", 0L, "inDuration_noNeedRequest", "", "0", publicCountryJson);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    private static boolean isAppSimplifiedChinese() {
        try {
            Resources system = Resources.getSystem();
            if (system != null) {
                Configuration configuration = system.getConfiguration();
                Object r11 = 0;
                r11 = 0;
                Locale locale = Build.VERSION.SDK_INT >= 24 ? configuration.getLocales().get(0) : configuration.locale;
                String language = locale.getLanguage();
                String country = locale.getCountry();
                if ("zh".equals(language) && LanguageConfig.DEF_SITE.equals(country)) {
                    r11 = 1;
                }
                simplifiedChineseLocale = r11;
                if (OKLog.D) {
                    OKLog.d("WJLogin.CountryUtil", "language=" + language + ";country=" + country + ";simplifiedChineseLocale  =" + simplifiedChineseLocale);
                }
                return r11;
            }
        } catch (Exception error11) {
            error11.printStackTrace();
        }
        return true;
    }

    private static boolean isChinaTimeZone() {
        boolean zIsChinaTimeZoneId = isChinaTimeZoneId();
        boolean zIsUTC8Offset = isUTC8Offset();
        chinaTimeZone = (zIsChinaTimeZoneId || zIsUTC8Offset) ? 1 : 0;
        if (OKLog.D) {
            OKLog.d("WJLogin.CountryUtil", "chinaTimeZone  =" + chinaTimeZone);
            OKLog.d("WJLogin.CountryUtil", "isChinaTimeZoneId  =" + zIsChinaTimeZoneId + " ;isUTC8Offset=" + zIsUTC8Offset);
        }
        return zIsChinaTimeZoneId || zIsUTC8Offset;
    }

    private static boolean isChinaTimeZoneId() {
        String id2 = TimeZone.getDefault().getID();
        return "Asia/Shanghai".equals(id2) || "Asia/Chongqing".equals(id2);
    }

    private static boolean isUTC8Offset() {
        return TimeZone.getDefault().getOffset(System.currentTimeMillis()) == 28800000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void report(String text2, long value, String text22, String text3, String text4, String text5) {
        try {
            HashMap map = new HashMap();
            map.put("code", text2);
            map.put("costTime", text4);
            map.put("value", text5);
            map.put("config", CCFLoginUtil.getCountryCodeByIPSwitch() + "_" + getCountryJsonTimestamp + "");
            map.put("action", text22);
            if (TextUtils.isEmpty(text3)) {
                map.put("otherParams", "DAILOGLOGIN_GETCOUNTRYCODEBYIP_SUCCESS:" + dailogloginGetcountrycodebyipSuccess + ";PAGELOGIN_GETCOUNTRYCODEBYIP_SUCCESS:" + pageloginGetcountrycodebyipSuccess + ";regionId:" + regionId + ";provinceId:" + provinceId + ";saveTime:" + saveCountryJsonTime + "_" + (value - saveCountryJsonTime) + ";chinaTimeZone:" + chinaTimeZone + ";simplifiedChineseLocale:" + simplifiedChineseLocale);
            } else {
                map.put("otherParams", text3);
            }
            Activity activityCurrentActivity = ActivityManagerUtil.getScreenManager().currentActivity();
            LoginReportUtil.performBusReport(LoginConstans.LOGIN_PERFORM_BIZID, "getCountryCodeByIP", activityCurrentActivity != null ? activityCurrentActivity.getClass().getName() : "getCountryCodeByIP", map);
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String setDefaultCountryjson() {
        int index = AnonymousClass2.$SwitchMap$com$jd$sdk$language$Language[MultiLanguageManager.getInstance().getCurrentLanguage().ordinal()];
        if (index != 1) {
            return index != 2 ? "{\"country\":\"中国\",\"countryCode\":\"86\"}" : "{\"chtHKCountry\":\"中國\",\"countryCode\":\"86\"}";
        }
        return "{\"enCountry\":\"China\",\"countryCode\":\"86\"}";
    }
}
