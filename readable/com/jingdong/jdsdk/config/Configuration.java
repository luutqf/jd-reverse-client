package com.jingdong.jdsdk.config;

import android.text.TextUtils;
import com.jd.lib.ttt.topnavi.head.mta.HeadNameButtonMtaUtils;
import com.jd.sdk.language.LanguageConfig;
import com.jingdong.app.mall.bundle.jdattract.utils.MobileConfigUtils;
import com.jingdong.app.mall.bundle.jdattract.widget.model.JdAttractPushTemplateModel;
import com.jingdong.common.AppProperties;
import com.jingdong.common.BaseApplication;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.utils.SharedPreferencesUtil;
import com.jingdong.manto.sdk.api.IMantoServerRequester;
import com.jingdong.pdj.libcore.utils.HourlyGoAddressHelper;
import com.jingdong.sdk.baseinfo.BaseInfo;
import com.jingdong.sdk.oklog.OKLog;
import com.meituan.android.walle.WalleChannelReader;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/**
 * 逆向注释：`com/jingdong/jdsdk/config/Configuration.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`ALARM_NEED_WAKE_UP`、`APPLICATION_SHORTCUT`、`APPLICATION_UPGRADE`、`APP_START_COUNT`、`ATTEMPTS`、`ATTEMPTS_TIME`、`BARCODE_SCAN`、`BEFORE_INIT_TIP`、`BROADCAST_FROM_CUTEVENT`、`BROADCAST_FROM_WXLOGIN`、`CASHIERDESK_BETA_HOST`、`CASHIERDESK_BETA_M_HOST`。
 *
 * <h3>成员方法（62 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>addCommonAutoChangeHost</code></td><td>2</td></tr>
 * <tr><td>2</td><td>private</td><td><code>addCommonAutoChangeNonHost</code></td><td>2</td></tr>
 * <tr><td>3</td><td>private</td><td><code>getAppPropertiesValue</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getBarcodeHost</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getBooleanProperty</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getCartHost</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getCashierNativeHost</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getCommentHost</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getCommonHost</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getCommonNewHost</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getExtraProperty</code></td><td>2</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getGlobalEnv</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>getGoodServiceHost</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>getHomeHost</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>getHybridHost</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>getIntegerProperty</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>getJDRNHost</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>getJDTravelHost</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>getJdpaySdkCertHost</code></td><td>0</td></tr>
 * <tr><td>20</td><td>public</td><td><code>getJdpaySdkHost</code></td><td>0</td></tr>
 * <tr><td>21</td><td>public</td><td><code>getJdpaySdkMgateHost</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>getJdpaySdkVerifyHost</code></td><td>0</td></tr>
 * <tr><td>23</td><td>public</td><td><code>getJoyAIHost</code></td><td>0</td></tr>
 * <tr><td>24</td><td>public</td><td><code>getJshopHost</code></td><td>0</td></tr>
 * <tr><td>25</td><td>public</td><td><code>getLiveHost</code></td><td>0</td></tr>
 * <tr><td>26</td><td>public</td><td><code>getLongProperty</code></td><td>1</td></tr>
 * <tr><td>27</td><td>public</td><td><code>getMultiLanHost</code></td><td>0</td></tr>
 * <tr><td>28</td><td>public</td><td><code>getNewMsgCenterHost</code></td><td>0</td></tr>
 * <tr><td>29</td><td>public</td><td><code>getNewShareHost</code></td><td>0</td></tr>
 * <tr><td>30</td><td>public</td><td><code>getNgwHost</code></td><td>0</td></tr>
 * <tr><td>31</td><td>public</td><td><code>getOrderCenterHost</code></td><td>0</td></tr>
 * <tr><td>32</td><td>public</td><td><code>getPayUrl</code></td><td>0</td></tr>
 * <tr><td>33</td><td>public</td><td><code>getPersonalHomeHost</code></td><td>0</td></tr>
 * <tr><td>34</td><td>public</td><td><code>getPersonalHost</code></td><td>0</td></tr>
 * <tr><td>35</td><td>public</td><td><code>getPortalHost</code></td><td>0</td></tr>
 * <tr><td>36</td><td>public</td><td><code>getProperties</code></td><td>0</td></tr>
 * <tr><td>37</td><td>public</td><td><code>getProperty</code></td><td>1</td></tr>
 * <tr><td>38</td><td>public</td><td><code>getSearchHost</code></td><td>0</td></tr>
 * <tr><td>39</td><td>public</td><td><code>getSelfBroadcastPermission</code></td><td>0</td></tr>
 * <tr><td>40</td><td>public</td><td><code>getSettlementGenAppPayIdPayUrl</code></td><td>0</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 22 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class Configuration {
    public static final String ALARM_NEED_WAKE_UP = "alarmNeedWakeUp";
    public static final String APPLICATION_SHORTCUT = "applicationShortcut";
    public static final String APPLICATION_UPGRADE = "applicationUpgrade";
    public static final String APP_START_COUNT = "appStartCount";
    public static final String ATTEMPTS = "attempts";
    public static final String ATTEMPTS_TIME = "attemptsTime";
    public static final String BARCODE_SCAN = "barCodeScan";
    public static final String BEFORE_INIT_TIP = "beforeInitTip";
    public static final String BROADCAST_FROM_CUTEVENT = "com.jingdong.app.mall.cutevent";
    public static final String BROADCAST_FROM_WXLOGIN = "com.jingdong.app.mall.wxloginreceiver";
    public static final String CASHIERDESK_BETA_HOST = "paybeta.m.jd.com";
    public static final String CASHIERDESK_BETA_M_HOST = "beta-mpay.m.jd.com";
    public static final String CASHIERDESK_FINISH_BETA_HOST = "beta-finish.m.jd.com";
    public static final String CASHIERDESK_FINISH_HOST = "payfinish.m.jd.com";
    public static final String CASHIERDESK_HOST = "pay.m.jd.com";
    public static final String CASHIERDESK_M_HOST = "mpay.m.jd.com";
    public static final String CASHIERDESK_NEW_BETA_HOST = "beta-cashier.m.jd.com";
    public static final String CASHIERDESK_NEW_HOST = "cashier.m.jd.com";
    public static final String CASHIER_FINISH_HOST = "JDCashierFinishModule";
    public static final String CASHIER_NATIVE_HOST = "cashier_native_host";
    private static final String CASHIER_PLAT_PAY_HOST = "cashier_host";
    public static final String CBTMODE = "CBTMode";
    public static final String CDN_HOST = "cndHost";
    public static final String CHECK_NEW_VERSION = "checkNewVersion";
    public static final String CLIENT = "client";
    public static final String COMMON_HOST_NAME_DEBUG = "beta";
    public static final String COMMON_HOST_NAME_RELEASE = "release";
    public static final String COMMON_HOST_NAME_TEST = "test";
    public static final String COMMUNITY_HOST = "go.m.jd.com";
    public static final String CONNECT_TIMEOUT = "connectTimeout";
    public static final String CONNECT_TIMEOUT_FOR_2G = "connectTimeoutFor2G";
    public static final String CONNECT_TIMEOUT_FOR_WIFI = "connectTimeoutForWIFI";
    public static final String COST_HINT = "costHint";
    public static final String COUPON_HOST = "coupon_host";
    public static final String CURRENT_APK_COMMENT = "currentApkComment";
    public static final String CURRENT_APK_MD5 = "currentApkMD5";
    public static final String CURRENT_APK_SIZE = "currentApkSize";
    public static final String DEFAULT_FIRST_GET_TOKEN_DELAY = "defaultFirstGetTokenDelay";
    public static final String DEFAULT_PUSH_MESSAGE_ALARM_DELAY = "defaultPushMessageAlarmDelay";
    public static final String DISCUSSUPLOADIMAGE_HEIGHT = "discussUploadImageHeight";
    public static final String DISCUSSUPLOADIMAGE_QUALITY = "discussUploadImageQuality";
    public static final String DISCUSSUPLOADIMAGE_WIDTH = "discussUploadImageWidth";
    public static final String DYNAMIC_SDK_FORCE_LOCAL = "兜底模板测试配置";
    public static final String DYNAMIC_SDK_HOST = "dynamic_sdk_host";
    public static final int D_MODEL_SPLIT_LEN = 25;
    public static final String GLOBAL_COMMON_HOST = "global_common";
    public static final String GLOBAL_COMMON_NON_HOST = "global_common_non_host";
    public static final int GLOBAL_ENV_DEBUG = 1;
    public static final int GLOBAL_ENV_RELEASE = 2;
    public static final int GLOBAL_ENV_TEST = 3;
    private static final String GOOD_SERVICE_HOST = "good_service";
    public static final String HAS_INIT_TIP = "hasInitTip";
    public static final String HOME_HOST = "homeHost";
    public static final String HOST = "host";
    public static final String HYBRID_HOST = "hybrid_host";
    public static final String INIT_FIRST_POOL_SIZE = "initFirstPoolSize";
    public static final String INIT_SECOND_POOL_SIZE = "initSecondPoolSize";
    public static final String INIT_THIRD_POOL_SIZE = "initThirdPoolSize";
    public static final String IS_COOLMART = "isCoolMart";
    public static final String JDLIVE_BETA_HOST = "beta-api2.m.jd.com";
    public static final String JDPAY_SDK_HOST = "jdpay_sdk_host";
    public static final String JDPAY_SDK_HOST_CERT = "jdpay_sdk_host_cert";
    public static final String JDPAY_SDK_HOST_CERT_PRE1 = "https://jdpaycert.jd.com/";
    public static final String JDPAY_SDK_HOST_CERT_RELEASE = "https://jdpaycert.jd.com/";
    public static final String JDPAY_SDK_HOST_CERT_TEST = "http://jdpaycert.jdtest.net/";
    public static final String JDPAY_SDK_HOST_MGATE = "jdpay_sdk_host_mgate";
    public static final String JDPAY_SDK_HOST_MGATE_PRE1 = "http://mgate-pre1.jd.com/";
    public static final String JDPAY_SDK_HOST_MGATE_RELEASE = "https://mgate.jd.com/";
    public static final String JDPAY_SDK_HOST_MGATE_TEST = "http://mgate.jdtest.net/";
    public static final String JDPAY_SDK_HOST_PRE1 = "http://sdk-pre1.jd.com/";
    public static final String JDPAY_SDK_HOST_PRE2 = "http://sdk-pre2.jd.com/";
    public static final String JDPAY_SDK_HOST_PRE3 = "http://sdk-pre3.jd.com/";
    public static final String JDPAY_SDK_HOST_RELEASE = "https://jdpaysdk.jd.com/";
    public static final String JDPAY_SDK_HOST_TEST = "http://jdpaysdk.jdtest.net/";
    public static final String JDPAY_SDK_HOST_VERIFY = "jdpay_sdk_host_verify";
    public static final String JDPAY_SDK_HOST_VERIFY_RELEASE = "https://verifycenter.jd.com";
    public static final String JDPAY_SDK_HOST_VERIFY_TEST = "http://verifycenter.jdtest.net";
    public static final String JDRN_HOST = "jdrn_host";
    public static final String JLOG_VERSION = "JLogVersion";
    public static final String KEY_ABTEST_THRESHOLD = "keyAbTestBackFunctionIdAccessThresholdMS";
    public static final String KEY_DEVICE_THRESHOLD = "keyDeviceAccessThresholdMS";
    public static final String KEY_LAST_ACCESS_ABTEST = "keyLastAccessAbTestBackFunctionId";
    public static final String KEY_LAST_ACCESS_DEVICE = "keyLastAccessDevice";
    public static final String KEY_LAST_ACCESS_SERVERCONFIG = "keyLastAccessServerConfig";
    public static final String KEY_LAST_ACCESS_START = "keyLastAccessStart";
    public static final String KEY_LAST_ACCESS_VERSION = "keyLastAccessVersion";
    public static final String KEY_LAST_UPDATE = "keyLastUpdate";
    public static final String KEY_SERVERCONFIG_THRESHOLD = "keyServerConfigAccessThresholdMS";
    public static final String KEY_START_THRESHOLD = "keyAbTestBackFunctionIdAccessThresholdMS";
    public static final String KEY_TIME_STAMP = "keyTimestamp";
    public static final String KEY_UPDATE_INSTALL_NUM = "keyLastInstallShowNum";
    public static final String KEY_UPDATE_INTERVAL = "keyUpdateInterval";
    public static final String KEY_UPDATE_LIMIT = "keyLastShowLimit";
    public static final String KEY_UPDATE_NUM = "keyLastShowNum";
    public static final String KEY_UPDATE_WEB = "keyUpdateWeb";
    public static final String KEY_VERSION_THRESHOLD = "keyVersionAccessThresholdMS";
    public static final String LEAVE_TIME_GAP = "leaveTimeGap";
    private static final String LIVE_HOST = "liveHost";
    public static final String LOCAL_FILE_CACHE = "localFileCache";
    public static final String LOCAL_MEMORY_CACHE = "localMemoryCache";
    public static final String LOCATION_TIP = "locationTip";
    public static final String MAX_FIRST_POOL_SIZE = "maxFirstPoolSize";
    public static final String MAX_SECOND_POOL_SIZE = "maxSecondPoolSize";
    public static final String MAX_THIRD_POOL_SIZE = "maxThirdPoolSize";
    public static final String MIAppId = "2882303761517506461";
    public static final String MIAppKey = "5601750626461";
    public static final String MOBILE_CONFIG_HOST = "mobile_config";
    public static final String MSG_BOOT_COMPLETED = "msgBootCompleted";
    public static final String MSG_CENTER_HOST = "jpns.m.jd.com";
    public static final String MSG_CENTER_HOST_BETA = "jpns.m.jd.care";
    public static final String MSG_CENTER_HTTPS_HOST_BETA = "beta-jpns.m.jd.com";
    public static final String MSG_HOST = "msgHost";
    public static final String MSG_SET_SWITCH = "msgSwitch";
    public static final String MULTI_LAN_HOST = "multiLan";
    public static final String MUST_USE_WIFI_MAC = "mustUseWifiMac";
    public static final String MZAppId = "110198";
    public static final String MZAppKey = "d9b0957b105346fd9c521e65b9af8d25";
    public static final String M_HOST = "mHost";
    public static final String OPTIMIZE_COMBINE_API = "optCombineAPI";
    public static final String ORDER_HOST = "orderHost";
    public static final String OTHER_APP = "otherApp";
    public static final String PAI_HOST = "paiHost";
    public static final String PARTNER = "partner";
    public static final String PAY_APP_ID = "jd_android_app4";
    public static final String PAY_APP_ID_BETA = "android_app_beta";
    public static final String PAY_APP_KEY = "e53jfgRgd7Hk";
    public static final String PAY_APP_KEY_BETA = "6fg7weDfF6gh";
    public static final String PAY_URL_ADDRESS = "http://pay.m.jd.com/index.action";
    public static final String PAY_URL_ADDRESS_BETA = "http://paybeta.m.jd.com/index.action";
    public static final String PAY_URL_ADDRESS_CARE = "http://pay.m.jd.care/index.action";
    public static final String PAY_URL_ADDRESS_NEW = "http://cashier.m.jd.com/index.action";
    public static final String PAY_URL_ADDRESS_NEW_BETA = "http://beta-cashier.m.jd.com/index.action";
    public static final String PAY_URL_ADDRESS_TEST = "http://paytest.m.jd.com/index.action";
    public static final String PERSONAL_CONFIG_HOST = "cc.m.jd.com";
    public static final String PHOTOBUY_BETA_HOST = "photobuy.jd.care";
    public static final String PHOTOBUY_HOST = "photobuy.jd.local";
    public static final String PHOTO_SHUT = "photoShut";
    public static final String PLUG_HOST = "plugHost";
    public static final String PRINT_JLOG = "useJLog";
    public static final String PUSH_MSG_MODE = "msgMode";
    public static final String READ_TIMEOUT = "readTimeout";
    public static final String READ_TIMEOUT_FOR_WIFI = "readTimeoutForWIFI";
    public static final String REQUEST_METHOD = "requestMethod";
    public static final String ROUTINE_CHECK_DELAY_TIME = "routineCheckDelayTime";
    public static final String SECKILL_HOST = "seckillsoatest.jd.local";
    public static final String SETTLEMENT_GENAPPPAYID_PAY_URL_ADDRESS_BETA = "http://paybeta.m.jd.com/index.action";
    public static final String SETTLEMENT_PAY_URL_ADDRESS = "http://pay.m.jd.com/pay/indexForPre.action";
    public static final String SETTLEMENT_PAY_URL_ADDRESS_BETA = "http://paybeta.m.jd.com/pay/indexForPre.action";
    public static final String SLEF_BROADCAST_PERMISSION = BaseInfo.getAppPackageName() + ".permission.self_broadcast";
    public static final String SPARSE_IMG_SWITCH = "sparseImgSwitch";
    public static final String SSE_HOST = "sseHost";
    public static final String SUB_UNION_ID = "subunionId";
    public static final String TARO_TEST_HOST = "taro_test_host";
    public static final String TEST_MODE = "testMode";
    public static final String TEST_RELEASE_HOST_MODE = "releaseHostMode";
    public static final String TN_TEST_CASE_HOST = "tn_test_case_host";
    public static final String TOKEN_HOST = "tokenHost";
    public static final String UNIFORM_GLOBAL_HOST_BETA = "beta-api.jd.co.th";
    public static final String UNIFORM_GLOBAL_HOST_INTRA_BETA = "beta-intra.jd.co.th";
    public static final String UNIFORM_HOST = "api.m.jd.com";
    public static final String UNIFORM_HOST_BETA = "api.m.jd.care";
    public static final String UNIFORM_HOST_GOLDEN_PROCESS_DEFAULT = "api.jdtest.net";
    public static final String UNIFORM_HOST_HTTPS_BETA = "beta-api.m.jd.com";
    public static final String UNIFORM_HOST_SSE = "api-ai.jd.com";
    public static final String UNIFORM_HOST_TEST = "android.m.jd.care/service";
    public static final String UNIFORM_HOST_TEST_ = "test-api.m.jd.com";
    public static final String UNIFORM_HOST_WM = "color.jddj.com";
    public static final String UNION_ADDRESS_HOST = "union_address_host";
    public static final String UNION_CASHIER_HOST = "cashier_host";
    public static final String UNION_ID = "unionId";
    public static final String UNION_LOGIN_HOST = "登录服务器选择";
    public static final String UNION_RVC_LOGIN_HOST = "RVC服务器选择";
    public static final String UPDATE_DELAY = "updateDelay";
    private static final String VIDEO_HOST = "videoHost";
    public static final String VOICE_SEARCH_SHUT = "voiseSearchShut";
    public static final boolean WX_CHECK_SIG = true;
    private static Map<String, String> localProperties;
    private static Properties properties;
    private static Map<String, String> v2Cache;

    @Retention(RetentionPolicy.SOURCE)
    public @interface GlobalEnv {
    }

    static {
        try {
            init();
        } catch (Throwable unused) {
        }
    }

    private static void addCommonAutoChangeHost(String text2, String text22) {
        HostConfig.getInstance().putHost(text2, new HostConfig.HostModel("beta-api.m.jd.com", getUniformHost(), "api.jdtest.net").setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(true, true, 2, false).setDisplayName(text22)));
    }

    private static void addCommonAutoChangeNonHost(String text2, String text22) {
        HostConfig.getInstance().putHost(text2, new HostConfig.HostModel(COMMON_HOST_NAME_DEBUG, "release", COMMON_HOST_NAME_TEST).setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(true, true, 2, false).setDisplayName(text22)));
    }

    private static String getAppPropertiesValue(String text2, String text22) {
        return TextUtils.isEmpty(AppProperties.getMetaConfig(text2)) ? text22 : AppProperties.getMetaConfig(text2);
    }

    public static String getBarcodeHost() {
        return HostConfig.getInstance().getHost(HostConstants.BARCODE_HOST);
    }

    public static Boolean getBooleanProperty(String text2) {
        return getBooleanProperty(text2, null);
    }

    public static String getCartHost() {
        return HostConfig.getInstance().getHost(HostConstants.CART_HOST);
    }

    public static String getCashierNativeHost() {
        return HostConfig.getInstance().getHost(CASHIER_NATIVE_HOST);
    }

    public static String getCommentHost() {
        return HostConfig.getInstance().getHost(HostConstants.COMMENT_HOST);
    }

    public static String getCommonHost(String text2, String text22) {
        String host = HostConfig.getInstance().getHost(text2);
        return !TextUtils.isEmpty(host) ? host : text22;
    }

    public static String getCommonNewHost() {
        return HostConfig.getInstance().getHost(HostConstants.COMMON_NEW_HOST);
    }

    public static String getExtraProperty(String text2, String text22) {
        String appPropertiesValue;
        String text3;
        if (v2Cache == null) {
            v2Cache = new HashMap();
        }
        if (v2Cache.containsKey(text2)) {
            return v2Cache.get(text2);
        }
        try {
            String text4 = "huaweiharmony";
            if (!TextUtils.equals(text2, "partner")) {
                if (JdSdk.getInstance().getPkgFlavor() == 1) {
                    if (TextUtils.equals(text2, UNION_ID)) {
                        text3 = AppProperties.KEY_FIRE_EYE_UNION_ID_HUAWEI;
                        text4 = "50966";
                    } else if (TextUtils.equals(text2, SUB_UNION_ID)) {
                        text3 = AppProperties.KEY_FIRE_EYE_SUB_UNION_ID_HUAWEI;
                    }
                    appPropertiesValue = getAppPropertiesValue(text3, text4);
                }
                appPropertiesValue = WalleChannelReader.get(BaseApplication.getInstance(), text2);
            } else if (JdSdk.getInstance().getPkgFlavor() == 1) {
                text3 = AppProperties.KEY_FIRE_EYE_PARTNER_HUAWEI;
                appPropertiesValue = getAppPropertiesValue(text3, text4);
            } else {
                appPropertiesValue = WalleChannelReader.getChannel(BaseApplication.getInstance(), text22);
            }
        } catch (Throwable unused) {
            appPropertiesValue = null;
        }
        if (appPropertiesValue != null) {
            text22 = appPropertiesValue;
        }
        v2Cache.put(text2, text22);
        if (OKLog.D) {
            OKLog.d("Configuration", "getExtraProperty, key=" + text2 + ",result=" + text22);
        }
        return text22;
    }

    public static int getGlobalEnv() {
        String host = HostConfig.getInstance().getHost(GLOBAL_COMMON_NON_HOST);
        if (!TextUtils.isEmpty(host)) {
            host.hashCode();
            if (host.equals(COMMON_HOST_NAME_DEBUG)) {
                return 1;
            }
            if (host.equals(COMMON_HOST_NAME_TEST)) {
                return 3;
            }
        }
        return 2;
    }

    public static String getGoodServiceHost() {
        return HostConfig.getInstance().getHost(GOOD_SERVICE_HOST);
    }

    public static String getHomeHost() {
        return HostConfig.getInstance().getHost(HOME_HOST);
    }

    public static String getHybridHost() {
        return HostConfig.getInstance().getHost(HYBRID_HOST);
    }

    public static Integer getIntegerProperty(String text2) {
        return getIntegerProperty(text2, null);
    }

    public static String getJDRNHost() {
        return HostConfig.getInstance().getHost(JDRN_HOST);
    }

    public static String getJDTravelHost() {
        return HostConfig.getInstance().getHost(HostConstants.JDTRAVEL_HOST);
    }

    public static String getJdpaySdkCertHost() {
        return HostConfig.getInstance().getHost(JDPAY_SDK_HOST_CERT);
    }

    public static String getJdpaySdkHost() {
        return HostConfig.getInstance().getHost(JDPAY_SDK_HOST);
    }

    public static String getJdpaySdkMgateHost() {
        return HostConfig.getInstance().getHost(JDPAY_SDK_HOST_MGATE);
    }

    public static String getJdpaySdkVerifyHost() {
        return HostConfig.getInstance().getHost(JDPAY_SDK_HOST_VERIFY);
    }

    public static String getJoyAIHost() {
        return HostConfig.getInstance().getHost("JOYAI_HOST");
    }

    public static String getJshopHost() {
        return HostConfig.getInstance().getHost(HostConstants.JSHOP_HOST);
    }

    public static String getLiveHost() {
        return HostConfig.getInstance().getHost(LIVE_HOST);
    }

    public static Long getLongProperty(String text2) {
        return getLongProperty(text2, null);
    }

    public static int getMultiLanHost() {
        String host = HostConfig.getInstance().getHost(MULTI_LAN_HOST);
        int index = LanguageConfig.ENV_RELEASE;
        if (TextUtils.isEmpty(host)) {
            return index;
        }
        host.hashCode();
        if (host.equals(COMMON_HOST_NAME_DEBUG)) {
            return 2;
        }
        if (host.equals(COMMON_HOST_NAME_TEST)) {
            return 3;
        }
        return index;
    }

    public static String getNewMsgCenterHost() {
        return HostConfig.getInstance().getHost(HostConstants.NEW_MSG_CENTER_HOST);
    }

    public static String getNewShareHost() {
        return HostConfig.getInstance().getHost(HostConstants.NEW_SHARE_HOST);
    }

    public static String getNgwHost() {
        return HostConfig.getInstance().getHost(HostConstants.NGW_HOST);
    }

    public static String getOrderCenterHost() {
        return HostConfig.getInstance().getHost(HostConstants.ORDER_CENTER_HOST);
    }

    public static String getPayUrl() {
        return HostConfig.getInstance().getHost("payUrl");
    }

    public static String getPersonalHomeHost() {
        return HostConfig.getInstance().getHost(HostConstants.PERSONAL_HOME_HOST);
    }

    public static String getPersonalHost() {
        return HostConfig.getInstance().getHost(HostConstants.PERSONAL_HOST);
    }

    public static String getPortalHost() {
        return HostConfig.getInstance().getHost(HostConstants.PORTAL_HOST);
    }

    public static Properties getProperties() {
        return properties;
    }

    public static String getProperty(String text2) {
        return getProperty(text2, null);
    }

    public static String getSearchHost() {
        return HostConfig.getInstance().getHost(HostConstants.SEARCH_HOST);
    }

    public static String getSelfBroadcastPermission() {
        return SLEF_BROADCAST_PERMISSION;
    }

    public static String getSettlementGenAppPayIdPayUrl() {
        return HostConfig.getInstance().getHost(HostConstants.SETTLEMENT_GENAPPPAYID_PAY_URL);
    }

    public static String getSettlementPayUrl() {
        return HostConfig.getInstance().getHost(HostConstants.SETTLEMENT_PAY_URL);
    }

    public static String getSseHost() {
        return HostConfig.getInstance().getHost(SSE_HOST);
    }

    public static String getStoryHost() {
        return HostConfig.getInstance().getHost(HostConstants.STORY_HOST);
    }

    public static String getTNTestCaseHost() {
        return HostConfig.getInstance().getHost(TN_TEST_CASE_HOST);
    }

    public static String getTaroHost() {
        return HostConfig.getInstance().getHost(TARO_TEST_HOST);
    }

    public static String getUniformHost() {
        return AppProperties.getUniformHost();
    }

    public static String getUnionAddressHost() {
        return HostConfig.getInstance().getHost(UNION_ADDRESS_HOST);
    }

    public static String getVideoHost() {
        return HostConfig.getInstance().getHost(VIDEO_HOST);
    }

    public static String getVirtualHost() {
        return HostConfig.getInstance().getHost(HostConstants.VIRTUAL_HOST);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005b A[Catch: all -> 0x0064, TRY_LEAVE, TryCatch #0 {all -> 0x0064, blocks: (B:9:0x001c, B:12:0x0027, B:15:0x0032, B:16:0x003b, B:18:0x0045, B:21:0x0051, B:24:0x005b), top: B:35:0x001c }] */
    public static String getWMExtraProperty(String text2, String text22) {
        String channel;
        if (v2Cache == null) {
            v2Cache = new HashMap();
        }
        if (v2Cache.containsKey(text2)) {
            return v2Cache.get(text2);
        }
        try {
            channel = "71740696";
            if (TextUtils.equals(text2, "partner")) {
                if (JdSdk.getInstance().getPkgFlavor() != 1) {
                    channel = WalleChannelReader.getChannel(BaseApplication.getInstance(), text22);
                }
            } else if (JdSdk.getInstance().getPkgFlavor() != 1) {
                channel = WalleChannelReader.get(BaseApplication.getInstance(), text2);
            } else if (TextUtils.equals(text2, UNION_ID)) {
                channel = "800004344";
            } else if (!TextUtils.equals(text2, SUB_UNION_ID)) {
                channel = WalleChannelReader.get(BaseApplication.getInstance(), text2);
            }
        } catch (Throwable unused) {
            channel = null;
        }
        if (channel != null) {
            text22 = channel;
        }
        v2Cache.put(text2, text22);
        if (OKLog.D) {
            OKLog.d("Configuration", "getExtraProperty, key=" + text2 + ",result=" + text22);
        }
        return text22;
    }

    public static String getWMProperty(String text2, String text22) {
        if (TextUtils.equals(text2, "partner")) {
            if (OKLog.D) {
                return getWMExtraProperty(text2, JdSdk.getInstance().isGoogleChannel() ? "google-test" : COMMON_HOST_NAME_TEST);
            }
            return getWMExtraProperty(text2, "71740696");
        }
        if (TextUtils.equals(text2, UNION_ID)) {
            text22 = getWMExtraProperty(text2, "800004344");
        } else if (TextUtils.equals(text2, SUB_UNION_ID)) {
            text22 = getWMExtraProperty(text2, "71740696");
        } else {
            Properties properties2 = properties;
            String property = properties2 != null ? properties2.getProperty(text2) : null;
            if (property == null) {
                property = localProperties.get(text2);
            }
            if (property != null) {
                text22 = property;
            }
        }
        if (OKLog.D) {
            OKLog.d("Configuration", "getProperty-->" + text22);
        }
        return text22;
    }

    public static String getWareHost() {
        return HostConfig.getInstance().getHost(HostConstants.WARE_HOST);
    }

    public static String getWmpHost() {
        return HostConfig.getInstance().getHost(HostConstants.WMP_HOST);
    }

    private static void init() {
        if (localProperties != null) {
            return;
        }
        HashMap map = new HashMap();
        localProperties = map;
        map.put(ORDER_HOST, getUniformHost());
        localProperties.put(PAI_HOST, "jdimg.m.jd.com");
        localProperties.put("host", getUniformHost());
        localProperties.put(M_HOST, null);
        localProperties.put(PLUG_HOST, "jdmps.m.jd.com");
        localProperties.put(TOKEN_HOST, getUniformHost());
        localProperties.put(MSG_HOST, MSG_CENTER_HOST);
        localProperties.put(CDN_HOST, "cdngw.m.jd.com");
        localProperties.put("connectTimeout", JdAttractPushTemplateModel.TEMPLATE_TYPE_DEFAULT);
        localProperties.put("connectTimeoutFor2G", "20000");
        localProperties.put("connectTimeoutForWIFI", JdAttractPushTemplateModel.TEMPLATE_TYPE_DEFAULT);
        localProperties.put("readTimeout", "15000");
        localProperties.put("readTimeoutForWIFI", JdAttractPushTemplateModel.TEMPLATE_TYPE_DEFAULT);
        localProperties.put("attempts", "3");
        localProperties.put("attemptsTime", "0");
        localProperties.put("requestMethod", IMantoServerRequester.POST);
        localProperties.put(LOCAL_MEMORY_CACHE, "false");
        localProperties.put(LOCAL_FILE_CACHE, "false");
        localProperties.put(BEFORE_INIT_TIP, "false");
        localProperties.put(MSG_BOOT_COMPLETED, "true");
        localProperties.put(MSG_SET_SWITCH, "true");
        localProperties.put(LOCATION_TIP, "false");
        localProperties.put(SPARSE_IMG_SWITCH, "true");
        localProperties.put(INIT_FIRST_POOL_SIZE, "3");
        localProperties.put(MAX_FIRST_POOL_SIZE, "3");
        localProperties.put(INIT_SECOND_POOL_SIZE, "0");
        localProperties.put(MAX_SECOND_POOL_SIZE, "0");
        localProperties.put(INIT_THIRD_POOL_SIZE, "1");
        localProperties.put(MAX_THIRD_POOL_SIZE, "1");
        localProperties.put(DISCUSSUPLOADIMAGE_WIDTH, HourlyGoAddressHelper.CODE_NO_STORE_CACHE);
        localProperties.put(DISCUSSUPLOADIMAGE_HEIGHT, HourlyGoAddressHelper.CODE_NO_STORE_CACHE);
        localProperties.put(DISCUSSUPLOADIMAGE_QUALITY, "80");
        localProperties.put(ROUTINE_CHECK_DELAY_TIME, "2000");
        localProperties.put(LEAVE_TIME_GAP, "86400000");
        localProperties.put(DEFAULT_FIRST_GET_TOKEN_DELAY, MobileConfigUtils.MINUTE_3);
        localProperties.put(DEFAULT_PUSH_MESSAGE_ALARM_DELAY, MobileConfigUtils.MINUTE_10);
        localProperties.put("testMode", "false");
        localProperties.put(PRINT_JLOG, "true");
        localProperties.put(JLOG_VERSION, "2");
        localProperties.put(CBTMODE, "false");
        localProperties.put(CHECK_NEW_VERSION, "true");
        localProperties.put(OTHER_APP, "true");
        localProperties.put(PUSH_MSG_MODE, "true");
        localProperties.put(UPDATE_DELAY, "0");
        localProperties.put("client", "android");
        localProperties.put(APPLICATION_UPGRADE, "true");
        localProperties.put(APPLICATION_SHORTCUT, "true");
        localProperties.put(COST_HINT, "false");
        localProperties.put(BARCODE_SCAN, "true");
        localProperties.put(PHOTO_SHUT, "false");
        localProperties.put(VOICE_SEARCH_SHUT, "false");
        localProperties.put(IS_COOLMART, "false");
        localProperties.put(KEY_DEVICE_THRESHOLD, Long.toString(86400000L));
        localProperties.put(KEY_SERVERCONFIG_THRESHOLD, Long.toString(86400000L));
        localProperties.put(KEY_VERSION_THRESHOLD, Long.toString(86400000L));
        localProperties.put("keyAbTestBackFunctionIdAccessThresholdMS", Long.toString(86400000L));
        localProperties.put("keyAbTestBackFunctionIdAccessThresholdMS", Long.toString(1800000L));
        localProperties.put(MUST_USE_WIFI_MAC, "false");
        try {
            properties = new Properties();
            InputStream inputStreamOpen = JdSdk.getInstance().getApplicationContext().getAssets().open("config.properties");
            if (inputStreamOpen != null) {
                properties.load(inputStreamOpen);
            }
        } catch (Exception unused) {
        }
        initHostConfig();
    }

    private static void initHostConfig() {
        HostConfig.getInstance().putHost(HostConstants.NGW_HOST, new HostConfig.HostModel("api.m.jd.care", getUniformHost(), "beta-api.m.jd.com", UNIFORM_HOST_TEST_, UNIFORM_HOST_TEST, "api.jdtest.net").setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(true, true, "统一资源、拍照购等")));
        HostConfig.getInstance().putHost(SSE_HOST, new HostConfig.HostModel("beta-api.m.jd.com", "api-ai.jd.com"));
        HostConfig.getInstance().putHost(HostConstants.PERSONAL_HOST, new HostConfig.HostModel("api.m.jd.care", getUniformHost(), "beta-api.m.jd.com", UNIFORM_HOST_TEST, "mp1.m.jd.care", "mp2.m.jd.care", "mp3.m.jd.care", "mp4.m.jd.care", "mp5.m.jd.care", "mp6.m.jd.care", "mp7.m.jd.care", "mp8.m.jd.care", "mp9.m.jd.care", "mp10.m.jd.care", "mp11.m.jd.care", "mp12.m.jd.care", JDLIVE_BETA_HOST).setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(true, true, "个性化推荐、我京")));
        HostConfig.getInstance().putHost("JOYAI_HOST", new HostConfig.HostModel("beta-api.m.jd.com", getUniformHost(), "api.m.jd.care", UNIFORM_HOST_TEST, "mp1.m.jd.care", "mp2.m.jd.care", "mp3.m.jd.care", "mp4.m.jd.care", "mp5.m.jd.care", "mp6.m.jd.care", JDLIVE_BETA_HOST).setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(true, true, "JOYAI")));
        HostConfig.getInstance().putHost(HostConstants.PERSONAL_HOME_HOST, new HostConfig.HostModel("beta-cc.m.jd.com", PERSONAL_CONFIG_HOST, "cc.m.jd.care", UNIFORM_HOST_TEST));
        HostConfig.getInstance().putHost(COUPON_HOST, new HostConfig.HostModel(JDLIVE_BETA_HOST, getUniformHost(), "beta-api.m.jd.com", "beta-api3.m.jd.com", "beta-api4.m.jd.com", "beta-api5.m.jd.com", "beta-api6.m.jd.com").setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance("我的优惠券")));
        HostConfig.getInstance().putHost(HostConstants.CART_HOST, new HostConfig.HostModel("api.m.jd.care", getUniformHost(), "beta-api.m.jd.com", UNIFORM_HOST_TEST, "mp.m.jd.care", "mp1.m.jd.care", "mp2.m.jd.care", "mp3.m.jd.care", "mp4.m.jd.care", "mp5.m.jd.care", "mp6.m.jd.care", "mp7.m.jd.care", "mp8.m.jd.care", "mp9.m.jd.care", "mp10.m.jd.care", "mp11.m.jd.care", "mp12.m.jd.care", "beta-sq-api.m.jd.com").setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(true, true, "购物车")));
        HostConfig.getInstance().putHost(HostConstants.SEARCH_HOST, new HostConfig.HostModel("api.m.jd.care", getUniformHost(), "beta-api.m.jd.com", UNIFORM_HOST_TEST, "mp.m.jd.care", "mp1.m.jd.care", "mp2.m.jd.care", "mp3.m.jd.care", "mp4.m.jd.care", "mp5.m.jd.care", "mp6.m.jd.care", "mp7.m.jd.care", "mp8.m.jd.care", "mp9.m.jd.care", "mp10.m.jd.care", "mp11.m.jd.care", "mp12.m.jd.care").setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(true, true, "搜索")));
        HostConfig.getInstance().putHost(HostConstants.WARE_HOST, new HostConfig.HostModel("api.m.jd.care", getUniformHost(), "beta-api.m.jd.com", UNIFORM_HOST_TEST, "mp.m.jd.care", "mp1.m.jd.care", "mp2.m.jd.care", "mp3.m.jd.care", "mp4.m.jd.care", "mp5.m.jd.care", "mp6.m.jd.care", "mp7.m.jd.care", "mp8.m.jd.care", "mp9.m.jd.care", "mp10.m.jd.care", "mp11.m.jd.care", "mp12.m.jd.care", "mp13.m.jd.care", "mp14.m.jd.care", "mp15.m.jd.care").setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(true).setDisplayName("商详")));
        HostConfig.getInstance().putHost(HOME_HOST, new HostConfig.HostModel("api.m.jd.care", getUniformHost(), "beta-api.m.jd.com", UNIFORM_HOST_TEST, "mp.m.jd.care", "mp1.m.jd.care", "mp2.m.jd.care", "mp3.m.jd.care", "mp4.m.jd.care", "mp5.m.jd.care"));
        HostConfig.getInstance().putHost(HostConstants.JSHOP_HOST, new HostConfig.HostModel("api.m.jd.care", getUniformHost(), "beta-api.m.jd.com", UNIFORM_HOST_TEST).setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(true, true, "店铺")));
        HostConfig.getInstance().putHost("payUrl", new HostConfig.HostModel("http://paybeta.m.jd.com/index.action", PAY_URL_ADDRESS, PAY_URL_ADDRESS_NEW_BETA, PAY_URL_ADDRESS_NEW).setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance("收银台（pay-H5）")));
        HostConfig.getInstance().putHost(HostConstants.PAY_URL_TEST, new HostConfig.HostModel(PAY_URL_ADDRESS_TEST, PAY_URL_ADDRESS, PAY_URL_ADDRESS_NEW_BETA, PAY_URL_ADDRESS_NEW));
        HostConfig.getInstance().putHost(HostConstants.SETTLEMENT_GENAPPPAYID_PAY_URL, new HostConfig.HostModel("http://paybeta.m.jd.com/index.action", PAY_URL_ADDRESS, PAY_URL_ADDRESS_NEW_BETA, PAY_URL_ADDRESS_NEW));
        HostConfig.getInstance().putHost(HostConstants.SETTLEMENT_PAY_URL, new HostConfig.HostModel(SETTLEMENT_PAY_URL_ADDRESS_BETA, SETTLEMENT_PAY_URL_ADDRESS, PAY_URL_ADDRESS_NEW_BETA, PAY_URL_ADDRESS_NEW));
        HostConfig.getInstance().putHost(HostConstants.JDTRAVEL_HOST, new HostConfig.HostModel("api.m.jd.care", getUniformHost(), "beta-api.m.jd.com").setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(true)));
        HostConfig.getInstance().putHost(HostConstants.VIRTUAL_HOST, new HostConfig.HostModel("api.m.jd.care", getUniformHost(), "beta-api.m.jd.com").setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(true)));
        HostConfig.getInstance().putHost(HostConstants.PORTAL_HOST, new HostConfig.HostModel("api.m.jd.care", getUniformHost(), "beta-api.m.jd.com", UNIFORM_HOST_TEST_, SECKILL_HOST).setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(true, true, HeadNameButtonMtaUtils.MTA_BTN_NAME_PHOTO_BUY)));
        HostConfig.getInstance().putHost(GOOD_SERVICE_HOST, new HostConfig.HostModel("api.m.jd.care", getUniformHost(), "beta-api.m.jd.com", UNIFORM_HOST_TEST, JDLIVE_BETA_HOST, "beta-api3.m.jd.com", "beta-api4.m.jd.com", "beta-api5.m.jd.com").setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(true, true, "好服务")));
        HostConfig.getInstance().putHost(HostConstants.BARCODE_HOST, new HostConfig.HostModel("api.m.jd.care", getUniformHost(), "beta-api.m.jd.com", UNIFORM_HOST_TEST).setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(true, true, "扫一扫")));
        HostConfig.getInstance().putHost(HostConstants.ORDER_HTTPSETTING_HOST, new HostConfig.HostModel("api.m.jd.care", getUniformHost(), "beta-api.m.jd.com", UNIFORM_HOST_TEST, "mp.m.jd.care", "mp1.m.jd.care", "mp2.m.jd.care", "mp3.m.jd.care", "mp4.m.jd.care", "mp5.m.jd.care", "mp6.m.jd.care", "mp7.m.jd.care", "mp8.m.jd.care", "mp9.m.jd.care", "mp10.m.jd.care", "mp11.m.jd.care", "mp12.m.jd.care", "mp13.m.jd.care", "mp14.m.jd.care", "mp15.m.jd.care").setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(true).setDisplayName("结算")));
        HostConfig.getInstance().putHost(HostConstants.MSG_CENTER_HOST, new HostConfig.HostModel(MSG_CENTER_HOST_BETA, MSG_CENTER_HOST, MSG_CENTER_HTTPS_HOST_BETA));
        HostConfig.getInstance().putHost(HostConstants.COMMENT_HOST, new HostConfig.HostModel("api.m.jd.care", getUniformHost(), "beta-api.m.jd.com", UNIFORM_HOST_TEST).setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(true, true, "评价")));
        HostConfig.getInstance().putHost(HostConstants.COMMENT_IMG_UPLOAD_HOST, new HostConfig.HostModel("go.m.jd.care", COMMUNITY_HOST, "beta-go.m.jd.com", UNIFORM_HOST_TEST));
        HostConfig.getInstance().putHost(HostConstants.PHOTO_BUY_HOST, new HostConfig.HostModel(PHOTOBUY_BETA_HOST, PHOTOBUY_HOST).setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(HeadNameButtonMtaUtils.MTA_BTN_NAME_PHOTO_BUY)));
        HostConfig.getInstance().putHost(HostConstants.COMMON_NEW_HOST, new HostConfig.HostModel("api.m.jd.care", getUniformHost(), "beta-api.m.jd.com", UNIFORM_HOST_TEST).setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(true, true, "网关整体")));
        HostConfig.getInstance().putHost(HostConstants.MP_SEARCH_HOST, new HostConfig.HostModel("mp.m.jd.care", "api.m.jd.com"));
        HostConfig.getInstance().putHost(CASHIER_NATIVE_HOST, new HostConfig.HostModel("api.m.jd.care", getUniformHost(), "beta-api.m.jd.com", UNIFORM_HOST_TEST, JDLIVE_BETA_HOST, "beta-api3.m.jd.com", "beta-api4.m.jd.com", "mp.m.jd.care", "mp1.m.jd.care", "mp2.m.jd.care", "mp3.m.jd.care", "mp4.m.jd.care", "mp5.m.jd.care", "mp6.m.jd.care", "mp7.m.jd.care", "mp8.m.jd.care", "mp9.m.jd.care", "mp10.m.jd.care").setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(true).setDisplayName("收银台（pay-native）")));
        HostConfig.getInstance().putHost("cashier_host", new HostConfig.HostModel("api.m.jd.care", getUniformHost(), "beta-api.m.jd.com", JDLIVE_BETA_HOST, "beta-api3.m.jd.com", "beta-api4.m.jd.com", "mp.m.jd.care", "mp1.m.jd.care", "mp2.m.jd.care", "mp3.m.jd.care", "mp4.m.jd.care", "mp5.m.jd.care", "mp6.m.jd.care", "mp7.m.jd.care", "mp8.m.jd.care", "mp9.m.jd.care", "mp10.m.jd.care").setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(true).setDisplayName("收银台（plat-pay）")));
        HostConfig.getInstance().putHost(CASHIER_FINISH_HOST, new HostConfig.HostModel("api.m.jd.care", getUniformHost(), "beta-api.m.jd.com", UNIFORM_HOST_TEST, JDLIVE_BETA_HOST, "beta-api3.m.jd.com", "beta-api4.m.jd.com", "mp.m.jd.care", "mp1.m.jd.care", "mp2.m.jd.care", "mp3.m.jd.care", "mp4.m.jd.care", "mp5.m.jd.care", "mp6.m.jd.care", "mp7.m.jd.care", "mp8.m.jd.care", "mp9.m.jd.care", "mp10.m.jd.care", JDLIVE_BETA_HOST, "beta-api3.m.jd.com", "beta-api4.m.jd.com", "beta-api5.m.jd.com").setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(true).setDisplayName("收银台（完成页)动2")));
        HostConfig.getInstance().putHost(HostConstants.ORDER_CENTER_HOST, new HostConfig.HostModel("api.m.jd.care", getUniformHost(), "beta-api.m.jd.com", UNIFORM_HOST_TEST, "mp.m.jd.care", "mp1.m.jd.care", "mp2.m.jd.care", "iordersoa.m.jd.care", "mp3.m.jd.care", "mp4.m.jd.care", "mp5.m.jd.care", "mp6.m.jd.care", "mp7.m.jd.care", "mp8.m.jd.care", "mp9.m.jd.care", "mp10.m.jd.care", "mp11.m.jd.care", "mp12.m.jd.care", "mp13.m.jd.care", "mp14.m.jd.care", "mp15.m.jd.care").setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(true).setDisplayName("订单")));
        HostConfig.getInstance().putHost(LIVE_HOST, new HostConfig.HostModel("api.m.jd.care", getUniformHost(), JDLIVE_BETA_HOST).setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(true)));
        HostConfig.getInstance().putHost(VIDEO_HOST, new HostConfig.HostModel("api.m.jd.care", getUniformHost(), "beta-api.m.jd.com", JDLIVE_BETA_HOST, "beta-api3.m.jd.com", "beta-api4.m.jd.com").setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(true)));
        HostConfig.getInstance().putHost(HostConstants.STORY_HOST, new HostConfig.HostModel("beta-go.m.jd.com", COMMUNITY_HOST).setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance("故事")));
        HostConfig.getInstance().putHost(HostConstants.WMP_HOST, new HostConfig.HostModel("beta-wmp-data.jd.com", "wmp-data.jd.com"));
        HostConfig.getInstance().putHost(HostConstants.NEW_SHARE_HOST, new HostConfig.HostModel("beta-newshare.m.jd.com", "newshare.m.jd.com").setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance("分享有礼")));
        HostConfig.getInstance().putHost(JDPAY_SDK_HOST, new HostConfig.HostModel(JDPAY_SDK_HOST_RELEASE, JDPAY_SDK_HOST_PRE1, JDPAY_SDK_HOST_PRE2, JDPAY_SDK_HOST_PRE3, JDPAY_SDK_HOST_TEST).setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(false, true, 4, false).setDisplayName("支付sdk").setNeedSpecialConfig(true)));
        HostConfig.getInstance().putHost(JDPAY_SDK_HOST_MGATE, new HostConfig.HostModel(JDPAY_SDK_HOST_MGATE_RELEASE, JDPAY_SDK_HOST_MGATE_PRE1, JDPAY_SDK_HOST_MGATE_TEST).setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(false, true, 2, false).setDisplayName("支付sdk-mgate")));
        HostConfig.getInstance().putHost(JDPAY_SDK_HOST_CERT, new HostConfig.HostModel("https://jdpaycert.jd.com/", "https://jdpaycert.jd.com/", JDPAY_SDK_HOST_CERT_TEST).setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(false, true, 2, false).setDisplayName("支付sdk-cert")));
        HostConfig.getInstance().putHost(JDPAY_SDK_HOST_VERIFY, new HostConfig.HostModel(JDPAY_SDK_HOST_VERIFY_TEST, JDPAY_SDK_HOST_VERIFY_RELEASE).setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(false, true, 0, false).setDisplayName("支付sdk-核验中心").setNeedSpecialConfig(true)));
        HostConfig.getInstance().putHost(DYNAMIC_SDK_HOST, new HostConfig.HostModel("beta-api.m.jd.com", getUniformHost()).setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(true, true, "动态化")));
        HostConfig.getInstance().putHost(DYNAMIC_SDK_FORCE_LOCAL, new HostConfig.HostModel("02正常模式", "01强制走兜底流程", "03不走兜底").setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance("动态化-兜底模板测试配置")));
        HostConfig.getInstance().putHost(HYBRID_HOST, new HostConfig.HostModel("beta-api.m.jd.com", getUniformHost()).setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(true, true, "JDHybrid")));
        HostConfig.getInstance().putHost(UNION_ADDRESS_HOST, new HostConfig.HostModel("api.m.jd.care", getUniformHost(), "beta-api.m.jd.com", UNIFORM_HOST_TEST).setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(true).setDisplayName("地址组件")));
        HostConfig.getInstance().putHost(UNION_LOGIN_HOST, new HostConfig.HostModel("线上", "预发布", "测试").setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(false, true, 2, false).setDisplayName("登录").setNeedSpecialConfig(true)));
        HostConfig.getInstance().putHost(UNION_RVC_LOGIN_HOST, new HostConfig.HostModel("线上", "预发布").setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(false, false, UNION_RVC_LOGIN_HOST).setNeedSpecialConfig(true)));
        HostConfig.getInstance().putHost(JDRN_HOST, new HostConfig.HostModel("beta-api.m.jd.com", getUniformHost(), "api.jdtest.net").setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(true, true, "JDRN")));
        HostConfig.getInstance().putHost(TN_TEST_CASE_HOST, new HostConfig.HostModel("api.m.jd.care", getUniformHost(), "api.jdtest.net").setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(true, true, "TNTestCase")));
        HostConfig.getInstance().putHost(TARO_TEST_HOST, new HostConfig.HostModel("api.m.jd.care", getUniformHost(), "beta-api.m.jd.com", UNIFORM_HOST_TEST, "mp.m.jd.care", "mp1.m.jd.care", "mp2.m.jd.care", "mp3.m.jd.care", "mp4.m.jd.care", "mp5.m.jd.care", "mp6.m.jd.care", "mp7.m.jd.care", "mp8.m.jd.care", "mp9.m.jd.care", "mp10.m.jd.care", "mp11.m.jd.care", "mp12.m.jd.care", "mp13.m.jd.care", "mp14.m.jd.care", "mp15.m.jd.care").setAutoChangeHostConfig(HostConfig.AutoChangeHostConfig.getInstance(true).setDisplayName("Taro")));
        addCommonAutoChangeNonHost(MULTI_LAN_HOST, "多语言sdk");
        addCommonAutoChangeHost("mobile_config", "移动配置");
        addCommonAutoChangeNonHost(GLOBAL_COMMON_NON_HOST, "全站通用环境NonHost");
        addCommonAutoChangeHost(GLOBAL_COMMON_HOST, "全站通用环境");
        HostConfig.getInstance().restoreConfigFromSp();
    }

    public static boolean isBeta() {
        return JdSdk.getInstance().getBuildConfigDebug();
    }

    public static boolean setHostProperty(String text2, String text22) {
        if (OKLog.D) {
            OKLog.d("Configuration", "setHostProperty()-->" + text2 + text22);
        }
        SharedPreferencesUtil.getSharedPreferences().edit().putString(text2, text22).commit();
        properties.setProperty(text2, text22);
        return true;
    }

    public static void setTestModeProperty(Boolean bool) {
        Properties properties2;
        String text2;
        if (bool.booleanValue()) {
            properties2 = properties;
            text2 = "true";
        } else {
            properties2 = properties;
            text2 = "false";
        }
        properties2.setProperty("testMode", text2);
        SharedPreferencesUtil.getSharedPreferences().edit().putBoolean("testMode", bool.booleanValue()).commit();
    }

    public static Boolean getBooleanProperty(String text2, Boolean bool) {
        String property = getProperty(text2);
        if (property == null) {
            return bool;
        }
        try {
            return Boolean.valueOf(property);
        } catch (Exception unused) {
            return bool;
        }
    }

    public static Integer getIntegerProperty(String text2, Integer num) {
        String property = getProperty(text2);
        if (property == null) {
            return num;
        }
        try {
            return Integer.valueOf(property);
        } catch (Exception unused) {
            return num;
        }
    }

    public static Long getLongProperty(String text2, Long l11) {
        String property = getProperty(text2);
        if (property == null) {
            return l11;
        }
        try {
            return Long.valueOf(property);
        } catch (Exception unused) {
            return l11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00b1  */
    /* JADX WARN: Instruction removed from duplicated block: B:47:0x00b1, please report this as an issue */
    public static String getProperty(String text2, String text22) {
        String appPropertiesValue;
        String text3;
        String text4;
        if (BaseInfo.getAppType() == 2) {
            return getWMProperty(text2, text22);
        }
        if (TextUtils.equals(text2, "partner")) {
            if (OKLog.D) {
                return getExtraProperty(text2, JdSdk.getInstance().isGoogleChannel() ? "google-test" : COMMON_HOST_NAME_TEST);
            }
            return getExtraProperty(text2, JdSdk.getInstance().isGoogleChannel() ? getAppPropertiesValue(AppProperties.KEY_FIRE_EYE_PARTNER_GOOGLE, "google") : getAppPropertiesValue(AppProperties.KEY_FIRE_EYE_PARTNER, "jingdong"));
        }
        if (!TextUtils.equals(text2, UNION_ID)) {
            if (TextUtils.equals(text2, SUB_UNION_ID)) {
                appPropertiesValue = JdSdk.getInstance().isGoogleChannel() ? getAppPropertiesValue(AppProperties.KEY_FIRE_EYE_SUB_UNION_ID_GOOGLE, "google") : getAppPropertiesValue(AppProperties.KEY_FIRE_EYE_SUB_UNION_ID, "jingdong");
            } else {
                Properties properties2 = properties;
                String property = properties2 != null ? properties2.getProperty(text2) : null;
                if (property == null) {
                    property = localProperties.get(text2);
                }
                if (property != null) {
                    text22 = property;
                }
            }
            if (OKLog.D) {
                OKLog.d("Configuration", "getProperty-->" + text22);
            }
            return text22;
        }
        if (JdSdk.getInstance().isGoogleChannel()) {
            text3 = AppProperties.KEY_FIRE_EYE_UNION_ID_GOOGLE;
            text4 = "50966";
        } else {
            text3 = AppProperties.KEY_FIRE_EYE_UNION_ID;
            text4 = "50965";
        }
        appPropertiesValue = getAppPropertiesValue(text3, text4);
        text22 = getExtraProperty(text2, appPropertiesValue);
        if (OKLog.D) {
            OKLog.d("Configuration", "getProperty-->" + text22);
        }
        return text22;
    }
}
