package com.jingdong.common.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import com.android.volley.utils.UrlUtil;
import com.jd.libs.hybrid.HybridSDK;
import com.jd.sdk.language.MultiLanguageManager;
import com.jd.taronative.utils.TNConstants;
import com.jdjr.risk.biometric.core.BiometricManager;
import com.jingdong.Manto;
import com.jingdong.app.mall.bundle.jdrhsdk.api.JDRiskHandleManager;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.ActivityManagerUtil;
import com.jingdong.common.AppProperties;
import com.jingdong.common.lbs.LocManager;
import com.jingdong.common.login.DeviceFinger;
import com.jingdong.common.login.SafetyManager;
import com.jingdong.common.network.ExtParamUtils;
import com.jingdong.common.network.TaroNativeSupportUtil;
import com.jingdong.common.network.encrypt.EncryptStatParamController;
import com.jingdong.common.utils.security.JDUUIDEncHelper;
import com.jingdong.jdma.JDMaInterface;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.config.Configuration;
import com.jingdong.jdsdk.cronet.NetworkQualityHelper;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.jdsdk.utils.PackageInfoUtil;
import com.jingdong.jdsdk.utils.SharedPreferencesUtil;
import com.jingdong.sdk.baseinfo.BaseInfo;
import com.jingdong.sdk.baseinfo.BaseInfoForThird;
import com.jingdong.sdk.bmode.util.JDBModeUtils;
import com.jingdong.sdk.eldermode.util.JDElderModeUtils;
import com.jingdong.sdk.language.LanguageUtil;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.sdk.threadpool.utils.LogUtil;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/StatisticsReportUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`DEVICE_INFO_UUID`、`HEADER_KEY_SWIM_LANE`、`REPORT_PARAM_AID`、`REPORT_PARAM_AVIF_CONVERT`、`REPORT_PARAM_AVIF_SUPPORT`、`REPORT_PARAM_CLIENT_LANGUAGE`、`REPORT_PARAM_DJ_PARAM`、`REPORT_PARAM_EU`、`REPORT_PARAM_EXT`、`REPORT_PARAM_FV`、`REPORT_PARAM_HARMONYOS`、`REPORT_PARAM_LBS_AREA`。
 *
 * <h3>成员方法（28 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>enableAddLang2UserAgent</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>getAppName</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getSafeUserAgent</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getUserAgent</code></td><td>0</td></tr>
 * <tr><td>5</td><td>private</td><td><code>buildPublicStateUri</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>genarateDeviceUUID</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getBrand</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getDeviceInfoStr</code></td><td>0</td></tr>
 * <tr><td>9</td><td>private</td><td><code>getFunIdList</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getModel</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getNetworkTypeName</code></td><td>1</td></tr>
 * <tr><td>12</td><td>private</td><td><code>getParamStr</code></td><td>0</td></tr>
 * <tr><td>13</td><td>private</td><td><code>getParamStrWithOutDeviceUUID</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>getQueryParamsStr</code></td><td>2</td></tr>
 * <tr><td>15</td><td>public</td><td><code>getReportStringWithEncryptUUID</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><codegetUniformHeaderField</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>isSessionSidEnabled</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>needEncrypt</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>readAndroidId</code></td><td>0</td></tr>
 * <tr><td>20</td><td>public</td><td><code>readCartUUID</code></td><td>0</td></tr>
 * <tr><td>21</td><td>public</td><td><code>readDeviceId</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>readDeviceUUID</code></td><td>0</td></tr>
 * <tr><td>23</td><td>public</td><td><code>readEncryptDeviceUUID</code></td><td>0</td></tr>
 * <tr><td>24</td><td>public</td><td><code>readInstallationId</code></td><td>0</td></tr>
 * <tr><td>25</td><td>public</td><td><code>splitSubString</code></td><td>2</td></tr>
 * <tr><td>26</td><td>private</td><td><code>urlEncodeUTF8</code></td><td>1</td></tr>
 * <tr><td>27</td><td>public</td><td><code>getQueryParamsStr</code></td><td>4</td></tr>
 * <tr><td>28</td><td>public</td><td><code>getReportStringWithEncryptUUID</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class StatisticsReportUtil {
    private static final String CONFIG_KEY_SESSION_SID_ENABLE = "enable";
    private static final String CONFIG_NAME_SESSION_SID = "sessionSid";
    private static final String CONFIG_SPACE_SESSION_SID = "JDHttpToolKit";
    public static final String DEVICE_INFO_UUID = "uuid";
    public static final String HEADER_KEY_SWIM_LANE = "swimLane";
    public static final String REPORT_PARAM_AID = "&aid=";
    public static final String REPORT_PARAM_AVIF_CONVERT = "&acs=";
    public static final String REPORT_PARAM_AVIF_SUPPORT = "&avifSupport=";
    public static final String REPORT_PARAM_CLIENT_LANGUAGE = "&xAPIClientLanguage=";
    public static final String REPORT_PARAM_DJ_PARAM = "&xAPIDJPTransmittedData=";
    public static final String REPORT_PARAM_EU = "&eu=";
    public static final String REPORT_PARAM_EXT = "&ext=";
    public static final String REPORT_PARAM_FV = "&fv=";
    public static final String REPORT_PARAM_HARMONYOS = "&harmonyOs=";
    public static final String REPORT_PARAM_LBS_AREA = "&area=";
    public static final String REPORT_PARAM_MA_SID = "&ma_sid=";
    public static final String REPORT_PARAM_NEOTYPE = "&xAPINeoType=";
    public static final String REPORT_PARAM_NETWORK_TYPE = "&networkType=";
    public static final String REPORT_PARAM_NQE = "&xAPINqe=";
    public static final String REPORT_PARAM_OPENUDID = "&openudid=";
    public static final String REPORT_PARAM_PV_SID = "&pv_sid=";
    public static final String REPORT_PARAM_SYS_NQE = "&xAPISysNqe=";
    public static final String REPORT_PARAM_UEMPS = "&uemps=";
    public static final String REPORT_PARAM_UTS = "&uts=";
    public static final String REPORT_PARAM_UUID = "&uuid=";
    public static final String REPORT_PARAM_VT = "&vt=";
    public static final String REPORT_PARAM_WIFIBSSID = "&wifiBssid=";
    private static final String SHOPPING_CART_UUID = "shoppingCartUUID";
    private static final String TAG = "StatisticsReportUtil";
    private static String paramStr;
    private static String paramStrWithOutDeviceUUID;

    public static class UserAgentResolver {
        private static final String USER_AGENT_APP_NAME_JDMALL = "jdmall";
        private static final String USER_AGENT_APP_NAME_JDWM = "JDLife";
        private static volatile String cachedUserAgent;
        private static final Object cachedUserAgentLock = new Object();

        private static boolean enableAddLang2UserAgent() {
            return TextUtils.equals(JDMobileConfig.getInstance().getConfig("JDHttpToolKit", "network", "enable_ua_lang", "1"), "1");
        }

        private static String getAppName() {
            return AppProperties.getUserAgentAppName();
        }

        public static String getSafeUserAgent() {
            return getUserAgent();
        }

        public static String getUserAgent() {
            try {
                if (TextUtils.isEmpty(cachedUserAgent)) {
                    synchronized (cachedUserAgentLock) {
                        try {
                            if (TextUtils.isEmpty(cachedUserAgent)) {
                                cachedUserAgent = getAppName() + ";android;version/" + BaseInfo.getAppVersionName() + ";build/" + String.valueOf(BaseInfo.getAppVersionCode()) + ";";
                            }
                        } catch (Throwable error2) {
                            throw error2;
                        }
                    }
                }
                String text2 = cachedUserAgent;
                if (!enableAddLang2UserAgent()) {
                    return text2;
                }
                String alias = MultiLanguageManager.getInstance().getCurrentLanguage().getAlias();
                if (TextUtils.isEmpty(alias)) {
                    return text2;
                }
                return text2 + "lang/" + alias + ";";
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    private static String buildPublicStateUri(boolean flag) {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            String strUrlEncodeUTF8 = urlEncodeUTF8(DeviceFinger.getFinger(JdSdk.getInstance().getApplicationContext()));
            if (!TextUtils.isEmpty(strUrlEncodeUTF8)) {
                stringBuffer.append(EncryptStatParamController.REPORT_PARAM_EID);
                stringBuffer.append(strUrlEncodeUTF8);
            }
        } catch (Throwable unused) {
        }
        try {
            String strUrlEncodeUTF9 = urlEncodeUTF8(BiometricManager.getInstance().getCacheTokenByBizId(JdSdk.getInstance().getApplicationContext(), "CCO-WAAP", UserUtil.getWJLoginHelper() != null ? UserUtil.getWJLoginHelper().getPin() : null));
            if (!TextUtils.isEmpty(strUrlEncodeUTF9)) {
                stringBuffer.append(EncryptStatParamController.REPORT_PARAM_EID_TOKEN);
                stringBuffer.append(strUrlEncodeUTF9);
            }
        } catch (Throwable unused2) {
        }
        if (flag) {
            String commonLbsParameter = LocManager.getCommonLbsParameter();
            if (!TextUtils.isEmpty(commonLbsParameter)) {
                String strReplace = commonLbsParameter.replace("-1", "0");
                stringBuffer.append("&area=");
                stringBuffer.append(strReplace);
            }
        }
        stringBuffer.append("&networkType=");
        stringBuffer.append(DeviceInfoHelper.getNetworkTypeAccordingPrivacy());
        stringBuffer.append("&wifiBssid=");
        stringBuffer.append(BssidFetcher.getInstance().getBssid());
        try {
            String uts = PersonalInfoManager.getInstance().getUts();
            if (!TextUtils.isEmpty(uts)) {
                stringBuffer.append("&uts=");
                stringBuffer.append(uts);
            }
        } catch (Throwable unused3) {
        }
        try {
            String uemps = JDElderModeUtils.getUemps();
            if (!TextUtils.isEmpty(uemps)) {
                stringBuffer.append("&uemps=");
                stringBuffer.append(uemps);
            }
        } catch (Throwable unused4) {
        }
        stringBuffer.append("&harmonyOs=");
        JdSdk.getInstance();
        stringBuffer.append(JdSdk.isHarmonyOS() ? "1" : "0");
        stringBuffer.append("&ext=");
        stringBuffer.append(ExtParamUtils.getExtParamsStr());
        if (isSessionSidEnabled()) {
            try {
                stringBuffer.append("&pv_sid=");
                stringBuffer.append(JDMaInterface.getOpen_count());
                stringBuffer.append("&ma_sid=");
                stringBuffer.append(JDMaInterface.getMaSid());
            } catch (Throwable unused5) {
            }
        }
        stringBuffer.append("&xAPINqe=");
        stringBuffer.append(NetworkQualityHelper.getNetworkQualityValue());
        stringBuffer.append("&xAPISysNqe=");
        stringBuffer.append(NetworkQualityHelper.getSysNetworkQuality());
        stringBuffer.append("&xAPIDJPTransmittedData=");
        stringBuffer.append(TaroNativeSupportUtil.getTnConfigParam());
        String verifyToken = JDHttpTookit.getEngine().getGuardVerifyPlugin().getVerifyToken();
        if (!TextUtils.isEmpty(verifyToken)) {
            stringBuffer.append("&vt=");
            stringBuffer.append(verifyToken);
        }
        if (AvifImageUtils.avifEnable()) {
            stringBuffer.append("&avifSupport=");
            stringBuffer.append("1");
        }
        if (AvifImageUtils.avifBitmapConvertEnable()) {
            stringBuffer.append("&acs=");
            stringBuffer.append("1");
        }
        stringBuffer.append("&xAPIClientLanguage=");
        stringBuffer.append(MultiLanguageManager.getInstance().getCurrentLanguage().getAlias());
        if (!TextUtils.isEmpty(JDBModeUtils.getPopulationType())) {
            stringBuffer.append("&xAPINeoType=");
            stringBuffer.append(JDBModeUtils.getPopulationType());
        }
        stringBuffer.append(EncryptStatParamController.REPORT_PARAM_CLIENT_REGION);
        stringBuffer.append(MultiLanguageManager.getInstance().getCurrentSite());
        stringBuffer.append(EncryptStatParamController.REPORT_PARAM_CLIENT_MODE);
        stringBuffer.append(JDBModeUtils.getCurrentMode());
        stringBuffer.append(EncryptStatParamController.REPORT_PARAM_CLIENT_CURRENCY);
        stringBuffer.append(MultiLanguageManager.getInstance().getCurrentCurrency());
        stringBuffer.append(EncryptStatParamController.REPORT_PARAM_CLIENT_TIMEZONE);
        stringBuffer.append(MultiLanguageManager.getInstance().getCurrentTimeZone());
        return stringBuffer.toString();
    }

    @Deprecated
    public static String genarateDeviceUUID(Context context) {
        return !JDPrivacyHelper.isAcceptPrivacy(JdSdk.getInstance().getApplicationContext()) ? readInstallationId() : DeviceInfoHelper.genarateDeviceUUID(context);
    }

    public static String getBrand() {
        try {
            String strSplitSubString = splitSubString(BaseInfo.getDeviceManufacture(), 12);
            return !TextUtils.isEmpty(strSplitSubString) ? strSplitSubString.replaceAll(" ", "") : "";
        } catch (Exception error11) {
            OKLog.e(TAG, error11);
            return "";
        }
    }

    public static String getDeviceInfoStr() {
        JSONObject json2 = new JSONObject();
        try {
            json2.put("uuid", readDeviceUUID());
            json2.put("platform", 100);
            json2.put(TNConstants.ENV_BRAND, splitSubString(BaseInfo.getDeviceManufacture(), 12));
            json2.put("model", splitSubString(BaseInfoForThird.getDeviceModel("com/jingdong/common/utils/StatisticsReportUtil.getDeviceInfoStr"), 25));
            Display defaultDisplay = ((WindowManager) JdSdk.getInstance().getApplicationContext().getSystemService("window")).getDefaultDisplay();
            json2.put("screen", defaultDisplay.getHeight() + "*" + defaultDisplay.getWidth());
            json2.put("clientVersion", PackageInfoUtil.getVersionName());
            json2.put(HybridSDK.OS_VERSION, Build.VERSION.RELEASE);
            json2.put("partner", Configuration.getProperty("partner", ""));
            json2.put("nettype", getNetworkTypeName(JdSdk.getInstance().getApplicationContext()));
            if (OKLog.D) {
                json2.put(Manto.Config.VERSION_CODE, PackageInfoUtil.getVersionCode());
                OKLog.d("Temp", "getDeviceInfoStr() return -->> " + json2.toString());
            }
        } catch (JSONException error11) {
            OKLog.e(TAG, error11);
        }
        return json2.toString();
    }

    private static Set<String> getFunIdList(String text2) {
        HashSet hashSet = new HashSet();
        if (!TextUtils.isEmpty(text2) && text2.length() > 4) {
            try {
                String strSubstring = text2.substring(1, text2.length() - 1);
                for (String text22 : strSubstring.split(",")) {
                    if (!TextUtils.isEmpty(strSubstring) && strSubstring.length() > 2) {
                        hashSet.add(text22.substring(1, text22.length() - 1));
                    }
                }
            } catch (Exception error11) {
                LogUtil.e("getConfigList::", LogUtil.extractThrowableInfo(error11));
            }
        }
        return hashSet;
    }

    public static String getModel() {
        try {
            String strSplitSubString = splitSubString(BaseInfoForThird.getDeviceModel("com/jingdong/common/utils/StatisticsReportUtil.getModel"), 25);
            return !TextUtils.isEmpty(strSplitSubString) ? strSplitSubString.replaceAll(" ", "") : "";
        } catch (Exception error11) {
            OKLog.e(TAG, error11);
            return "";
        }
    }

    @Deprecated
    public static String getNetworkTypeName(Context context) {
        return "UNKNOWN";
    }

    private static String getParamStr() {
        if (!TextUtils.isEmpty(paramStr)) {
            if (OKLog.D) {
                OKLog.d("Temp", "getParamStr() -->> " + paramStr);
            }
            return paramStr;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(getParamStrWithOutDeviceUUID());
        paramStr = stringBuffer.toString();
        if (OKLog.D) {
            OKLog.d("Temp", "getParamStr() create -->> " + paramStr);
        }
        return paramStr;
    }

    private static String getParamStrWithOutDeviceUUID() {
        if (!TextUtils.isEmpty(paramStrWithOutDeviceUUID)) {
            if (OKLog.D) {
                OKLog.d(TAG, "getParamStrWithOutDeviceUUID() -->> " + paramStrWithOutDeviceUUID);
            }
            return paramStrWithOutDeviceUUID;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(EncryptStatParamController.REPORT_PARAM_CLIENT_VERSION);
        stringBuffer.append(splitSubString(PackageInfoUtil.getVersionName(), 12));
        stringBuffer.append(EncryptStatParamController.REPORT_PARAM_BUILD);
        stringBuffer.append(String.valueOf(PackageInfoUtil.getVersionCode()));
        stringBuffer.append(EncryptStatParamController.REPORT_PARAM_CLIENT);
        stringBuffer.append(Configuration.getProperty("client", ""));
        try {
            String strReplaceAll = splitSubString(BaseInfo.getDeviceManufacture(), 12).replaceAll(" ", "");
            stringBuffer.append(EncryptStatParamController.REPORT_PARAM_D_BRAND);
            stringBuffer.append(strReplaceAll);
            String strReplaceAll2 = splitSubString(BaseInfoForThird.getDeviceModel("com/jingdong/common/utils/StatisticsReportUtil.getParamStrWithOutDeviceUUID"), 25).replaceAll(" ", "");
            stringBuffer.append(EncryptStatParamController.REPORT_PARAM_D_MODEL);
            stringBuffer.append(strReplaceAll2);
        } catch (Exception error11) {
            if (OKLog.E) {
                OKLog.e(TAG, error11);
            }
        }
        try {
            String strSplitSubString = splitSubString(Build.VERSION.RELEASE, 12);
            if (!TextUtils.isEmpty(strSplitSubString)) {
                stringBuffer.append(EncryptStatParamController.REPORT_PARAM_OS_VERSION);
                stringBuffer.append(strSplitSubString.replaceAll(" ", ""));
            }
        } catch (Exception error12) {
            OKLog.e(TAG, error12);
        }
        Display defaultDisplay = ((WindowManager) JdSdk.getInstance().getApplicationContext().getSystemService("window")).getDefaultDisplay();
        stringBuffer.append(EncryptStatParamController.REPORT_PARAM_SCREEN);
        stringBuffer.append(defaultDisplay.getHeight() + "*" + defaultDisplay.getWidth());
        stringBuffer.append(EncryptStatParamController.REPORT_PARAM_PARTNER);
        stringBuffer.append(Configuration.getProperty("partner", ""));
        stringBuffer.append(EncryptStatParamController.REPORT_PARAM_OAID);
        stringBuffer.append(DeviceInfoHelper.getOAID());
        stringBuffer.append(EncryptStatParamController.REPORT_PARAM_APP_KEY);
        stringBuffer.append(AppProperties.getAppKey());
        stringBuffer.append(EncryptStatParamController.REPORT_PARAM_SDK_VERSION);
        stringBuffer.append(String.valueOf(Build.VERSION.SDK_INT));
        if (!TextUtils.isEmpty(LanguageUtil.getAppLanguageCode(JdSdk.getInstance().getApplicationContext()))) {
            stringBuffer.append(EncryptStatParamController.REPORT_PARAM_LANG);
            stringBuffer.append(LanguageUtil.getAppLanguageCode(JdSdk.getInstance().getApplicationContext()));
        }
        paramStrWithOutDeviceUUID = stringBuffer.toString();
        if (OKLog.D) {
            OKLog.d(TAG, "getParamStrWithOutDeviceUUID() create -->> " + paramStrWithOutDeviceUUID);
        }
        return paramStrWithOutDeviceUUID;
    }

    public static String getQueryParamsStr(HttpSetting httpSetting, boolean flag) {
        Map<String, String> mapForm2Map;
        String paramStr2 = getParamStr();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(paramStr2);
        String aid = !TextUtils.isEmpty(DeviceInfoHelper.getAid()) ? DeviceInfoHelper.getAid() : readInstallationId();
        String text2 = (httpSetting.getCustomEncryptMapParam() == null || !httpSetting.getCustomEncryptMapParam().containsKey("uuid")) ? "" : httpSetting.getCustomEncryptMapParam().get("uuid");
        boolean zIsEmpty = TextUtils.isEmpty(text2);
        stringBuffer.append("&uuid=");
        if (zIsEmpty) {
            stringBuffer.append(aid);
            String openUDID = DeviceInfoHelper.getOpenUDID();
            if (!TextUtils.isEmpty(openUDID)) {
                stringBuffer.append("&openudid=");
                stringBuffer.append(openUDID);
            }
            httpSetting.setDeviceUUID(aid);
        } else {
            stringBuffer.append(text2);
            stringBuffer.append("&openudid=");
            stringBuffer.append(text2);
            httpSetting.setDeviceUUID(text2);
        }
        stringBuffer.append("&aid=");
        stringBuffer.append(aid);
        stringBuffer.append(buildPublicStateUri(httpSetting.isNeedLoal()));
        String string = stringBuffer.toString();
        if (httpSetting.getCustomMapParam() == null || httpSetting.getCustomMapParam().isEmpty()) {
            mapForm2Map = null;
        } else {
            mapForm2Map = UrlUtil.form2Map(string);
            Iterator<String> it = httpSetting.getCustomMapParam().keySet().iterator();
            while (it.hasNext()) {
                mapForm2Map.remove(it.next());
            }
        }
        if (httpSetting.getCustomEncryptMapParam() != null && !httpSetting.getCustomEncryptMapParam().isEmpty()) {
            if (mapForm2Map == null) {
                mapForm2Map = UrlUtil.form2Map(string);
            }
            Iterator<String> it2 = httpSetting.getCustomEncryptMapParam().keySet().iterator();
            while (it2.hasNext()) {
                mapForm2Map.remove(it2.next());
            }
        }
        if (httpSetting.getQueryParam() != null && !httpSetting.getQueryParam().isEmpty()) {
            if (mapForm2Map == null) {
                mapForm2Map = UrlUtil.form2Map(string);
            }
            mapForm2Map.putAll(httpSetting.getQueryParam());
        }
        if (mapForm2Map != null && !mapForm2Map.isEmpty()) {
            string = UrlUtil.map2Form(mapForm2Map);
        }
        if (OKLog.D) {
            OKLog.d(TAG, "getReportString() -->> " + string);
        }
        return string;
    }

    public static String getReportStringWithEncryptUUID(HttpSetting httpSetting) {
        return getQueryParamsStr(httpSetting, !TextUtils.isEmpty(httpSetting.getFunctionId()) && needEncrypt(httpSetting.getFunctionId()));
    }

    public static Map<String, String> getUniformHeaderField(boolean flag) {
        HashMap map = new HashMap();
        if (flag) {
            String cookies = SafetyManager.getCookies();
            if (!TextUtils.isEmpty(cookies)) {
                map.put("Cookie", cookies);
            }
        }
        if (TextUtils.equals(JDMobileConfig.getInstance().getConfig("JDRequestIdentifier", "switch", "netUASwitch"), "1")) {
            String userAgent = UserAgentResolver.getUserAgent();
            if (!TextUtils.isEmpty(userAgent)) {
                map.put("User-Agent", userAgent);
            }
        }
        try {
            map.put("X-Referer-Package", ProcessUtil.getCurrentPackageName());
            if (ActivityManagerUtil.getScreenManager().currentActivity() != null) {
                map.put("X-Referer-Page", ActivityManagerUtil.getScreenManager().currentActivity().getClass().getName());
            }
            if (!TextUtils.isEmpty(JDRiskHandleManager.getInstance().getRiskHandleVersion())) {
                map.put("X-Rp-Client", JDRiskHandleManager.getInstance().getRiskHandleVersion());
            }
        } catch (Throwable unused) {
        }
        map.put("jdgs", "-3107");
        if (JdSdk.getInstance().getBuildConfigDebug() && ABTestUtils.useMainTest()) {
            String coloredHeader = ABTestUtils.getColoredHeader();
            if (!TextUtils.isEmpty(coloredHeader)) {
                map.put("swimLane", coloredHeader);
            }
        }
        return map;
    }

    public static boolean isSessionSidEnabled() {
        return !TextUtils.equals(JDMobileConfig.getInstance().getConfig("JDHttpToolKit", CONFIG_NAME_SESSION_SID, "enable", "1"), "0");
    }

    public static boolean needEncrypt(String text2) {
        if (!JDMobileConfig.getInstance().getConfig(ABTestUtils.KEY_BASE_ARCH_CONFIG_NAMESPACE, ABTestUtils.KEY_CONFIG_UUID_DECODE, ABTestUtils.KEY_CONFIG_ENCRYPT_ENABLE, "1").equals("1")) {
            return false;
        }
        Set<String> funIdList = getFunIdList(JDMobileConfig.getInstance().getConfig(ABTestUtils.KEY_BASE_ARCH_CONFIG_NAMESPACE, ABTestUtils.KEY_CONFIG_UUID_DECODE, ABTestUtils.KEY_CONFIG_FUNCTIONID_LIST, ""));
        if (funIdList == null || funIdList.size() <= 0) {
            if (NetworkFuncIdUtils.getInstance().getLocalFuncIdSet().contains(text2)) {
                if (OKLog.D) {
                    OKLog.d(TAG, "needEncrypt() funcId=" + text2 + "，在本地白名单中,增加eu字段！！！");
                }
                return true;
            }
        } else if (funIdList.contains(text2)) {
            if (OKLog.D) {
                OKLog.d(TAG, "needEncrypt() funcId=" + text2 + "，在服务下发白名单中，增加eu字段！！！");
            }
            return true;
        }
        if (OKLog.D) {
            OKLog.d(TAG, "needEncrypt() funcId=" + text2 + "，不在白名单中，不增加eu字段！！！");
        }
        return false;
    }

    public static String readAndroidId() {
        return DeviceInfoHelper.getAid();
    }

    public static String readCartUUID() {
        SharedPreferences sharedPreferences = SharedPreferencesUtil.getSharedPreferences();
        String string = sharedPreferences.getString(SHOPPING_CART_UUID, null);
        if (TextUtils.isEmpty(string)) {
            string = "" + UUID.randomUUID();
            String config = JDMobileConfig.getInstance().getConfig("jdCart", "spSaveMode", "spSaveModeKey");
            if (TextUtils.isEmpty(config) || !config.equals("1")) {
                sharedPreferences.edit().putString(SHOPPING_CART_UUID, string).commit();
            } else {
                sharedPreferences.edit().putString(SHOPPING_CART_UUID, string).apply();
            }
        } else {
            String deviceUUID = readDeviceUUID();
            if (TextUtils.isEmpty(deviceUUID)) {
                string = "" + UUID.randomUUID();
            } else if (string.startsWith(deviceUUID)) {
                string = string.replaceFirst(deviceUUID, "");
            }
            sharedPreferences.edit().putString(SHOPPING_CART_UUID, string).apply();
        }
        return string;
    }

    @Deprecated
    public static synchronized String readDeviceId() {
        if (!JDPrivacyHelper.isAcceptPrivacy(JdSdk.getInstance().getApplicationContext())) {
            return "";
        }
        return DeviceInfoHelper.generateDeviceId(JdSdk.getInstance().getApplicationContext());
    }

    public static synchronized String readDeviceUUID() {
        if (JDPrivacyHelper.isAcceptPrivacy(JdSdk.getInstance().getApplicationContext())) {
            return DeviceInfoHelper.readDeviceUUID();
        }
        String streamUuid = DeviceInfoHelper.getStreamUuid();
        if (TextUtils.isEmpty(streamUuid)) {
            return readInstallationId();
        }
        if (OKLog.D) {
            OKLog.d("StreamUuid", "DeviceInfoHelper return streamUuid: " + streamUuid);
        }
        return streamUuid;
    }

    @Deprecated
    public static synchronized JDUUIDEncHelper.EncryptResult readEncryptDeviceUUID() {
        try {
            String deviceUUID = readDeviceUUID();
            if (!TextUtils.equals(DeviceInfoHelper.getAid(), deviceUUID)) {
                return JDUUIDEncHelper.encrypt(deviceUUID);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static String readInstallationId() {
        return DeviceInfoHelper.getInstallationId(JdSdk.getInstance().getApplicationContext());
    }

    public static String splitSubString(String text2, int index) {
        if (text2 == null) {
            return text2;
        }
        try {
            return text2.length() > index ? text2.substring(0, index) : text2;
        } catch (Exception error11) {
            if (!OKLog.E) {
                return text2;
            }
            OKLog.e(TAG, error11);
            return text2;
        }
    }

    private static String urlEncodeUTF8(String text2) {
        try {
            return URLEncoder.encode(text2, "UTF-8");
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005b  */
    /* JADX WARN: Instruction removed from duplicated block: B:15:0x005b, please report this as an issue */
    public static String getQueryParamsStr(boolean flag, boolean flag12, boolean flag13, String text2) {
        String string;
        String paramStr2 = getParamStr();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(paramStr2);
        String aid = !TextUtils.isEmpty(DeviceInfoHelper.getAid()) ? DeviceInfoHelper.getAid() : readInstallationId();
        boolean zIsEmpty = TextUtils.isEmpty(text2);
        stringBuffer.append("&uuid=");
        if (zIsEmpty) {
            stringBuffer.append(aid);
            text2 = DeviceInfoHelper.getOpenUDID();
            if (!TextUtils.isEmpty(text2)) {
            }
            stringBuffer.append("&aid=");
            stringBuffer.append(aid);
            stringBuffer.append(buildPublicStateUri(flag12));
            string = stringBuffer.toString();
            if (OKLog.D) {
                OKLog.d(TAG, "getReportString() -->> " + string);
            }
            return string;
        }
        stringBuffer.append(text2);
        stringBuffer.append("&openudid=");
        stringBuffer.append(text2);
        stringBuffer.append("&aid=");
        stringBuffer.append(aid);
        stringBuffer.append(buildPublicStateUri(flag12));
        string = stringBuffer.toString();
        if (OKLog.D) {
            OKLog.d(TAG, "getReportString() -->> " + string);
        }
        return string;
    }

    public static String getReportStringWithEncryptUUID(String text2, boolean flag, boolean flag12, String text22) {
        return getQueryParamsStr(flag, flag12, !TextUtils.isEmpty(text2) && needEncrypt(text2), text22);
    }
}
