package com.jingdong.common.network.encrypt;

import android.os.Build;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import com.android.volley.utils.UrlUtil;
import com.huawei.hms.framework.common.ContainerUtils;
import com.jd.lib.un.utils.UnAndroidUtils;
import com.jd.sdk.language.MultiLanguageManager;
import com.jdjr.risk.biometric.core.BiometricManager;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.AppProperties;
import com.jingdong.common.lbs.LocManager;
import com.jingdong.common.login.DeviceFinger;
import com.jingdong.common.network.ExtParamUtils;
import com.jingdong.common.network.TaroNativeSupportUtil;
import com.jingdong.common.utils.AvifImageUtils;
import com.jingdong.common.utils.BssidFetcher;
import com.jingdong.common.utils.DeviceInfoHelper;
import com.jingdong.common.utils.PersonalInfoManager;
import com.jingdong.common.utils.StatisticsReportUtil;
import com.jingdong.common.utils.UserUtil;
import com.jingdong.jdma.JDMaInterface;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.config.Configuration;
import com.jingdong.jdsdk.cronet.NetworkQualityHelper;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.network.dependency.IStatInfoConfig;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.jdsdk.utils.PackageInfoUtil;
import com.jingdong.sdk.baseinfo.BaseInfoForThird;
import com.jingdong.sdk.bmode.util.JDBModeUtils;
import com.jingdong.sdk.eldermode.util.JDElderModeUtils;
import com.jingdong.sdk.language.LanguageUtil;
import com.jingdong.sdk.oklog.OKLog;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 逆向注释：`com/jingdong/common/network/encrypt/EncryptStatParamController.java`
 *
 * <p>模块：网络请求层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`REPORT_PARAM_AID`、`REPORT_PARAM_AVIF_CONVERT`、`REPORT_PARAM_AVIF_SUPPORT`、`REPORT_PARAM_CLIENT_LANGUAGE`、`REPORT_PARAM_DJ_PARAM`、`REPORT_PARAM_ENCRYPT_FLAG`、`REPORT_PARAM_ENCRYPT_PARAM`、`REPORT_PARAM_EXT`、`REPORT_PARAM_HARMONYOS`、`REPORT_PARAM_LBS_AREA`、`REPORT_PARAM_MA_SID`、`REPORT_PARAM_NEOTYPE`。
 *
 * <h3>成员方法（11 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>produce</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>getChangeableParamStr</code></td><td>3</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getColorQueryParams</code></td><td>6</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getDeviceType</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getQueryParamsStr</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getSensitiveParams</code></td><td>0</td></tr>
 * <tr><td>7</td><td>private</td><td><code>getStaticParamStr</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>safelyGet</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>urlEncodeUTF8</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getQueryParamsStr</code></td><td>5</td></tr>
 * <tr><td>11</td><td>private</td><td><code>urlEncodeUTF8</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class EncryptStatParamController {
    public static final String REPORT_PARAM_AID = "&aid=";
    public static final String REPORT_PARAM_AVIF_CONVERT = "&acs=";
    public static final String REPORT_PARAM_AVIF_SUPPORT = "&avifSupport=";
    public static final String REPORT_PARAM_CLIENT_LANGUAGE = "&xAPIClientLanguage=";
    public static final String REPORT_PARAM_DJ_PARAM = "&xAPIDJPTransmittedData=";
    public static final String REPORT_PARAM_ENCRYPT_FLAG = "&ef=";
    public static final String REPORT_PARAM_ENCRYPT_PARAM = "&ep=";
    public static final String REPORT_PARAM_EXT = "&ext=";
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
    private static final String TAG = "EncryptStatParamController";
    public static HashMap<String, IParamProducer> sParamProducerMap;
    private static String sUnchangeableParamStr;
    public static final String REPORT_PARAM_CLIENT_VERSION = "&clientVersion=";
    public static final String REPORT_PARAM_BUILD = "&build=";
    public static final String REPORT_PARAM_CLIENT = "&client=";
    public static final String REPORT_PARAM_D_BRAND = "&d_brand=";
    public static final String REPORT_PARAM_D_MODEL = "&d_model=";
    public static final String REPORT_PARAM_OS_VERSION = "&osVersion=";
    public static final String REPORT_PARAM_SCREEN = "&screen=";
    public static final String REPORT_PARAM_PARTNER = "&partner=";
    public static final String REPORT_PARAM_OAID = "&oaid=";
    public static final String REPORT_PARAM_SDK_VERSION = "&sdkVersion=";
    public static final String REPORT_PARAM_LANG = "&lang=";
    public static final String REPORT_PARAM_APP_KEY = "&x_app_key=";
    public static final String[] UNCHANGEABLE_PARAM_LIST = {REPORT_PARAM_CLIENT_VERSION, REPORT_PARAM_BUILD, REPORT_PARAM_CLIENT, REPORT_PARAM_D_BRAND, REPORT_PARAM_D_MODEL, REPORT_PARAM_OS_VERSION, REPORT_PARAM_SCREEN, REPORT_PARAM_PARTNER, REPORT_PARAM_OAID, REPORT_PARAM_SDK_VERSION, REPORT_PARAM_LANG, "&harmonyOs=", REPORT_PARAM_APP_KEY};
    public static final String REPORT_PARAM_EID = "&eid=";
    public static final String REPORT_PARAM_EID_TOKEN = "&x-api-eid-token=";
    public static final String REPORT_PARAM_CLIENT_REGION = "&xAPIRegion=";
    public static final String REPORT_PARAM_CLIENT_MODE = "&xAPIClientMode=";
    public static final String REPORT_PARAM_CLIENT_CURRENCY = "&xAPICurrency=";
    public static final String REPORT_PARAM_CLIENT_TIMEZONE = "&xAPITz=";
    public static final String[] CHANGEABLE_PARAM_LIST = {"&area=", "&uuid=", "&aid=", "&openudid=", "&networkType=", "&wifiBssid=", "&uts=", "&uemps=", "&ext=", "&vt=", "&avifSupport=", "&acs=", REPORT_PARAM_EID, REPORT_PARAM_EID_TOKEN, "&xAPINqe=", "&xAPISysNqe=", "&xAPIDJPTransmittedData=", "&xAPIClientLanguage=", "&xAPINeoType=", REPORT_PARAM_CLIENT_REGION, REPORT_PARAM_CLIENT_MODE, REPORT_PARAM_CLIENT_CURRENCY, REPORT_PARAM_CLIENT_TIMEZONE, "&pv_sid=", "&ma_sid="};
    public static final Set<String> SENSITIVE_PARAMS_DEFAULT = new HashSet(Arrays.asList("&uuid=", "&aid=", "&openudid=", "&wifiBssid=", REPORT_PARAM_D_BRAND, REPORT_PARAM_D_MODEL, REPORT_PARAM_OS_VERSION, REPORT_PARAM_SCREEN));
    private static Map<String, String> sUnchangeableSensitiveMap = new ConcurrentHashMap();

    public interface IParamProducer {
        String produce();
    }

    static {
        HashMap<String, IParamProducer> map = new HashMap<>();
        sParamProducerMap = map;
        map.put(REPORT_PARAM_CLIENT_VERSION, new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.1
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                return StatisticsReportUtil.splitSubString(PackageInfoUtil.getVersionName(), 12);
            }
        });
        sParamProducerMap.put(REPORT_PARAM_BUILD, new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.2
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                return String.valueOf(PackageInfoUtil.getVersionCode());
            }
        });
        sParamProducerMap.put(REPORT_PARAM_CLIENT, new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.3
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                return Configuration.getProperty("client", "");
            }
        });
        sParamProducerMap.put(REPORT_PARAM_D_BRAND, new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.4
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                return StatisticsReportUtil.splitSubString(BaseInfoForThird.getDeviceManufacture("com/jingdong/common/network/encrypt/EncryptStatParamController$4.produce"), 12).replaceAll(" ", "");
            }
        });
        sParamProducerMap.put(REPORT_PARAM_D_MODEL, new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.5
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                return StatisticsReportUtil.splitSubString(BaseInfoForThird.getDeviceModel("com/jingdong/common/network/encrypt/EncryptStatParamController$5.produce"), 25).replaceAll(" ", "");
            }
        });
        sParamProducerMap.put(REPORT_PARAM_OS_VERSION, new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.6
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                String strSplitSubString = StatisticsReportUtil.splitSubString(Build.VERSION.RELEASE, 12);
                return !TextUtils.isEmpty(strSplitSubString) ? strSplitSubString.replaceAll(" ", "") : strSplitSubString;
            }
        });
        sParamProducerMap.put(REPORT_PARAM_SCREEN, new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.7
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                Display defaultDisplay = ((WindowManager) JdSdk.getInstance().getApplicationContext().getSystemService("window")).getDefaultDisplay();
                return defaultDisplay.getHeight() + "*" + defaultDisplay.getWidth();
            }
        });
        sParamProducerMap.put(REPORT_PARAM_PARTNER, new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.8
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                return Configuration.getProperty("partner", "");
            }
        });
        sParamProducerMap.put(REPORT_PARAM_OAID, new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.9
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                return DeviceInfoHelper.getOAID();
            }
        });
        sParamProducerMap.put("&openudid=", new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.10
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                return DeviceInfoHelper.getOpenUDID();
            }
        });
        sParamProducerMap.put(REPORT_PARAM_EID, new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.11
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                try {
                    return URLEncoder.encode(DeviceFinger.getFinger(JdSdk.getInstance().getApplicationContext()), "UTF-8");
                } catch (UnsupportedEncodingException error11) {
                    error11.printStackTrace();
                    return "";
                }
            }
        });
        sParamProducerMap.put(REPORT_PARAM_EID_TOKEN, new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.12
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                try {
                    return URLEncoder.encode(BiometricManager.getInstance().getCacheTokenByBizId(JdSdk.getInstance().getApplicationContext(), "CCO-WAAP", UserUtil.getWJLoginHelper() != null ? UserUtil.getWJLoginHelper().getPin() : null), "UTF-8");
                } catch (Exception error11) {
                    error11.printStackTrace();
                    return "";
                }
            }
        });
        sParamProducerMap.put(REPORT_PARAM_SDK_VERSION, new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.13
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                return String.valueOf(Build.VERSION.SDK_INT);
            }
        });
        sParamProducerMap.put(REPORT_PARAM_LANG, new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.14
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                return LanguageUtil.getAppLanguageCode(JdSdk.getInstance().getApplicationContext());
            }
        });
        sParamProducerMap.put("&uuid=", new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.15
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                return StatisticsReportUtil.readDeviceUUID();
            }
        });
        sParamProducerMap.put("&aid=", new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.16
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                return DeviceInfoHelper.getAid();
            }
        });
        sParamProducerMap.put("&area=", new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.17
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                String commonLbsParameter = LocManager.getCommonLbsParameter();
                if (TextUtils.isEmpty(commonLbsParameter)) {
                    return null;
                }
                return commonLbsParameter.replace("-1", "0");
            }
        });
        sParamProducerMap.put("&networkType=", new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.18
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                return DeviceInfoHelper.getNetworkTypeAccordingPrivacy();
            }
        });
        sParamProducerMap.put("&wifiBssid=", new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.19
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                return BssidFetcher.getInstance().getBssid();
            }
        });
        sParamProducerMap.put("&uts=", new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.20
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                return PersonalInfoManager.getInstance().getUts();
            }
        });
        sParamProducerMap.put("&uemps=", new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.21
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                return JDElderModeUtils.getUemps();
            }
        });
        sParamProducerMap.put("&harmonyOs=", new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.22
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                JdSdk.getInstance();
                return JdSdk.isHarmonyOS() ? "1" : "0";
            }
        });
        sParamProducerMap.put("&ext=", new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.23
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                return ExtParamUtils.getExtParamsStr();
            }
        });
        sParamProducerMap.put("&vt=", new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.24
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                return JDHttpTookit.getEngine().getGuardVerifyPlugin().getVerifyToken();
            }
        });
        sParamProducerMap.put("&avifSupport=", new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.25
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                return AvifImageUtils.avifEnable() ? "1" : "";
            }
        });
        sParamProducerMap.put("&acs=", new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.26
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                return AvifImageUtils.avifBitmapConvertEnable() ? "1" : "";
            }
        });
        sParamProducerMap.put("&xAPINqe=", new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.27
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                return String.valueOf(NetworkQualityHelper.getNetworkQualityValue());
            }
        });
        sParamProducerMap.put("&xAPISysNqe=", new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.28
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                return NetworkQualityHelper.getSysNetworkQuality();
            }
        });
        sParamProducerMap.put("&pv_sid=", new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.29
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                return !StatisticsReportUtil.isSessionSidEnabled() ? "" : String.valueOf(JDMaInterface.getOpen_count());
            }
        });
        sParamProducerMap.put("&ma_sid=", new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.30
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                return !StatisticsReportUtil.isSessionSidEnabled() ? "" : String.valueOf(JDMaInterface.getMaSid());
            }
        });
        sParamProducerMap.put("&xAPIDJPTransmittedData=", new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.31
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                return TaroNativeSupportUtil.getTnConfigParam();
            }
        });
        sParamProducerMap.put("&xAPIClientLanguage=", new IParamProducer() { // from class: com.jingdong.common.network.encrypt.a
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public final String produce() {
                return EncryptStatParamController.lambda$static$0();
            }
        });
        sParamProducerMap.put("&xAPINeoType=", new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.32
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                return JDBModeUtils.getPopulationType();
            }
        });
        sParamProducerMap.put(REPORT_PARAM_CLIENT_REGION, new IParamProducer() { // from class: com.jingdong.common.network.encrypt.b
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public final String produce() {
                return EncryptStatParamController.lambda$static$1();
            }
        });
        sParamProducerMap.put(REPORT_PARAM_CLIENT_MODE, new IParamProducer() { // from class: com.jingdong.common.network.encrypt.c
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public final String produce() {
                return JDBModeUtils.getCurrentMode();
            }
        });
        sParamProducerMap.put(REPORT_PARAM_APP_KEY, new IParamProducer() { // from class: com.jingdong.common.network.encrypt.EncryptStatParamController.33
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public String produce() {
                return AppProperties.getAppKey();
            }
        });
        sParamProducerMap.put(REPORT_PARAM_CLIENT_CURRENCY, new IParamProducer() { // from class: com.jingdong.common.network.encrypt.d
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public final String produce() {
                return EncryptStatParamController.lambda$static$3();
            }
        });
        sParamProducerMap.put(REPORT_PARAM_CLIENT_TIMEZONE, new IParamProducer() { // from class: com.jingdong.common.network.encrypt.e
            @Override // com.jingdong.common.network.encrypt.EncryptStatParamController.IParamProducer
            public final String produce() {
                return EncryptStatParamController.lambda$static$4();
            }
        });
    }

    private static String getChangeableParamStr(Map<String, String> map, boolean flag) {
        StringBuffer stringBuffer = new StringBuffer();
        for (String text2 : CHANGEABLE_PARAM_LIST) {
            if (flag || !TextUtils.equals("&area=", text2)) {
                String strSafelyGet = safelyGet(text2);
                if (getSensitiveParams().contains(text2)) {
                    if (!TextUtils.isEmpty(strSafelyGet)) {
                        String strSubstring = text2.substring(1, text2.length() - 1);
                        if (map != null) {
                            map.put(strSubstring, strSafelyGet);
                        }
                    }
                } else if (!TextUtils.isEmpty(strSafelyGet)) {
                    stringBuffer.append(text2);
                    stringBuffer.append(strSafelyGet);
                }
            }
        }
        return stringBuffer.toString();
    }

    public static Map<String, String> getColorQueryParams(boolean flag, boolean flag12, boolean flag13, Map<String, String> map, String text2) {
        HashMap map2 = new HashMap();
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        HashMap map3 = new HashMap();
        String staticParamStr = getStaticParamStr();
        stringBuffer.append(staticParamStr);
        stringBuffer2.append(staticParamStr);
        map3.putAll(sUnchangeableSensitiveMap);
        String changeableParamStr = getChangeableParamStr(map3, flag12);
        stringBuffer.append(changeableParamStr);
        stringBuffer2.append(changeableParamStr);
        if (!TextUtils.isEmpty(text2)) {
            map3.put("uuid", text2);
            map3.put("openudid", text2);
        }
        if (flag13) {
            HashMap map4 = new HashMap();
            map4.putAll(map3);
            if (map != null && !map.isEmpty()) {
                map4.putAll(map);
            }
            stringBuffer.append(REPORT_PARAM_ENCRYPT_FLAG);
            stringBuffer.append("1");
            stringBuffer.append(REPORT_PARAM_ENCRYPT_PARAM);
            stringBuffer.append(EncryptTool.encryptAndEncode(map4));
            map2.put(IStatInfoConfig.KEY_ENCRYPT, stringBuffer.toString());
        }
        if (!map3.isEmpty()) {
            stringBuffer2.append(urlEncodeUTF8(map3));
        }
        map2.put(IStatInfoConfig.KEY_CLEARTEXT, stringBuffer2.toString());
        if (OKLog.D) {
            OKLog.d(TAG, "getColorQueryParams() -->> " + map2);
        }
        return map2;
    }

    public static String getDeviceType() {
        try {
            return String.valueOf(UnAndroidUtils.getDeviceType());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String getQueryParamsStr(HttpSetting httpSetting) {
        Map<String, String> mapForm2Map;
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        HashMap map = new HashMap();
        stringBuffer2.append(getStaticParamStr());
        map.putAll(sUnchangeableSensitiveMap);
        stringBuffer2.append(getChangeableParamStr(map, httpSetting.isNeedLoal()));
        Map<String, String> customEncryptMapParam = httpSetting.getCustomEncryptMapParam();
        if (customEncryptMapParam != null && !customEncryptMapParam.isEmpty()) {
            map.putAll(customEncryptMapParam);
        }
        if (map.containsKey("uuid")) {
            String text2 = (String) map.get("uuid");
            map.put("openudid", text2);
            httpSetting.setDeviceUUID(text2);
        }
        if (httpSetting.getCustomMapParam() == null || httpSetting.getCustomMapParam().isEmpty()) {
            mapForm2Map = null;
        } else {
            mapForm2Map = UrlUtil.form2Map(stringBuffer2.toString());
            Iterator<String> it = httpSetting.getCustomMapParam().keySet().iterator();
            while (it.hasNext()) {
                mapForm2Map.remove(it.next());
            }
        }
        if (httpSetting.getCustomEncryptMapParam() != null && !httpSetting.getCustomEncryptMapParam().isEmpty()) {
            if (mapForm2Map == null) {
                mapForm2Map = UrlUtil.form2Map(stringBuffer2.toString());
            }
            Iterator<String> it2 = httpSetting.getCustomEncryptMapParam().keySet().iterator();
            while (it2.hasNext()) {
                mapForm2Map.remove(it2.next());
            }
        }
        if (httpSetting.getQueryParam() != null && !httpSetting.getQueryParam().isEmpty()) {
            if (mapForm2Map == null) {
                mapForm2Map = UrlUtil.form2Map(stringBuffer2.toString());
            }
            mapForm2Map.putAll(httpSetting.getQueryParam());
        }
        if (mapForm2Map == null || mapForm2Map.isEmpty()) {
            stringBuffer.append(stringBuffer2);
        } else {
            stringBuffer.append(UrlUtil.map2Form(mapForm2Map));
        }
        stringBuffer.append(REPORT_PARAM_ENCRYPT_FLAG);
        stringBuffer.append("1");
        stringBuffer.append(REPORT_PARAM_ENCRYPT_PARAM);
        stringBuffer.append(EncryptTool.encryptAndEncode(map));
        String string = stringBuffer.toString();
        if (OKLog.D) {
            OKLog.d(TAG, "getQueryParamsStr() -->> " + string);
        }
        return string;
    }

    public static Set<String> getSensitiveParams() {
        String[] strArrSplit;
        HashSet hashSet = new HashSet();
        String config = JDMobileConfig.getInstance().getConfig("JDHttpToolKit", "network", "sensitiveParams");
        if (!TextUtils.isEmpty(config) && (strArrSplit = config.split(",")) != null && strArrSplit.length > 0) {
            for (String text2 : strArrSplit) {
                hashSet.add(ContainerUtils.FIELD_DELIMITER + text2 + ContainerUtils.KEY_VALUE_DELIMITER);
            }
        }
        hashSet.addAll(SENSITIVE_PARAMS_DEFAULT);
        return hashSet;
    }

    private static String getStaticParamStr() {
        if (!TextUtils.isEmpty(sUnchangeableParamStr)) {
            if (OKLog.D) {
                OKLog.d(TAG, "getStaticParamStr() -->> " + sUnchangeableParamStr);
            }
            return sUnchangeableParamStr;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (String text2 : UNCHANGEABLE_PARAM_LIST) {
            String strSafelyGet = safelyGet(text2);
            if (getSensitiveParams().contains(text2)) {
                if (!TextUtils.isEmpty(strSafelyGet)) {
                    sUnchangeableSensitiveMap.put(text2.substring(1, text2.length() - 1), strSafelyGet);
                }
            } else if (!TextUtils.isEmpty(strSafelyGet)) {
                stringBuffer.append(text2);
                stringBuffer.append(strSafelyGet);
            }
        }
        sUnchangeableParamStr = stringBuffer.toString();
        if (OKLog.D) {
            OKLog.d(TAG, "getStaticParamStr() create -->> " + sUnchangeableParamStr);
        }
        return sUnchangeableParamStr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$static$0() {
        return MultiLanguageManager.getInstance().getCurrentLanguage().getAlias();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$static$1() {
        return MultiLanguageManager.getInstance().getCurrentSite();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$static$3() {
        return MultiLanguageManager.getInstance().getCurrentCurrency();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$static$4() {
        return MultiLanguageManager.getInstance().getCurrentTimeZone();
    }

    public static String safelyGet(String text2) {
        try {
            if (sParamProducerMap.containsKey(text2)) {
                return sParamProducerMap.get(text2).produce();
            }
            return null;
        } catch (Throwable error2) {
            error2.printStackTrace();
            return null;
        }
    }

    public static String urlEncodeUTF8(String text2) {
        try {
            return URLEncoder.encode(text2, "UTF-8");
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String getQueryParamsStr(boolean flag, boolean flag12, Map<String, String> map, String text2) {
        StringBuffer stringBuffer = new StringBuffer();
        HashMap map2 = new HashMap();
        stringBuffer.append(getStaticParamStr());
        map2.putAll(sUnchangeableSensitiveMap);
        stringBuffer.append(getChangeableParamStr(map2, flag12));
        if (map != null && !map.isEmpty()) {
            map2.putAll(map);
        }
        if (!TextUtils.isEmpty(text2)) {
            map2.put("uuid", text2);
            map2.put("openudid", text2);
        }
        stringBuffer.append(REPORT_PARAM_ENCRYPT_FLAG);
        stringBuffer.append("1");
        stringBuffer.append(REPORT_PARAM_ENCRYPT_PARAM);
        stringBuffer.append(EncryptTool.encryptAndEncode(map2));
        String string = stringBuffer.toString();
        if (OKLog.D) {
            OKLog.d(TAG, "getQueryParamsStr() -->> " + string);
        }
        return string;
    }

    private static String urlEncodeUTF8(Map<String, String> map) {
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb2.append(ContainerUtils.FIELD_DELIMITER);
            sb2.append(String.format("%s=%s", entry.getKey(), urlEncodeUTF8(entry.getValue())));
        }
        return sb2.toString();
    }
}
