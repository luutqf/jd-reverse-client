package com.jd.stat.security;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.jd.stat.IMobileConfig;
import com.jd.stat.http.JMAHttpHelper;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;

/**
 * JD Stat SDK 全局上下文（原混淆类 {@code com.jd.stat.security.JdStatGlobalContext}）。
 *
 * <p>JD Stat（JMA）通过本类持有所有全局依赖：
 * <ul>
 *   <li>Context / Application；</li>
 *   <li>WSKeyHelper（wsKey/pin/eid）、InfoCollectHelper、JMAHttpHelper、DataHelper、</li>
 *   <li>PrivacyHelper、DowngradeHelper；</li>
 *   <li>IMobileConfig（JDJMA 配置）、IJDRouter/IJDReport/ICcManager/IJDRiskHandle；</li>
 *   <li>TrackBaseData 中的设备标识：deviceCode/unionId/subunionId/installationId/oaid/aid/partner/pin 等。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 field24887…field24912、静态注入方法 AtMon~z 已语义化。
 */
public class JdStatGlobalContext {

    /** App Context（原 field24887）。 */
    public static Context ctx = null;

    /** Application（原 field24888）。 */
    public static Application app = null;

    /** 设备码（原 field24889）。 */
    private static String deviceCode = null;

    /** unionId（原 field24890）。 */
    private static String unionId = null;

    /** subunionId（原 field24891）。 */
    private static String subunionId = null;

    /** installationId（原 field24892）。 */
    private static String installationId = null;

    /** partner（原 field24893）。 */
    private static String partner = null;

    /** pin（原 field24894）。 */
    private static String pin = null;

    /** 是否初始化完成（原 field24895）。 */
    private static boolean initialized = false;

    /** useBetaCcf（原 field24896）。 */
    private static int useBetaCcf = 0;

    /** 包渠道（原 field24897）。 */
    private static int pkgFlavor = 0;

    /** OAID（原 field24898）。 */
    private static String oaid = "";

    /** 隐私助手（原 field24899）。 */
    private static PrivacyHelper privacyHelper = null;

    /** 信息采集助手（原 field24900）。 */
    private static InfoCollectHelper infoCollectHelper = null;

    /** HTTP 助手（原 field24901）。 */
    private static JMAHttpHelper httpHelper = null;

    /** aid（原 field24902）。 */
    private static String aid = null;

    /** 设备码（内部更新用，原 field24903）。 */
    private static String deviceCodeQ = null;

    /** WSKey 助手（原 field24904）。 */
    private static WSKeyHelper wsKeyHelper = null;

    /** 数据助手（原 field24905）。 */
    private static DataHelper dataHelper = null;

    /** 是否关闭敏感信息（原 field24906）。 */
    public static boolean closeSensitive = false;

    /** 是否测试环境（原 field24907）。 */
    public static boolean getInfoTest = false;

    /** 是否测试（原 field24908）。 */
    public static boolean testFlag = false;

    /** 缓存 eid（原 field24909）。 */
    private static String cachedEid = null;

    /** 降级助手（原 field24910）。 */
    private static DowngradeHelper downgradeHelper = null;

    /** TrackBaseData 字符串（原 field24911）。 */
    private static String trackBaseDataStr = "";

    /** 外部设备码获取器（原 field24912）。 */
    private static Callable<String> deviceCodeGetter;

    /** 禁止采集名单（原 A）。 */
    private static Set<String> forbidList = new HashSet<>();

    /** 是否使用 BaseInfo androidId（原 B）。 */
    public static boolean useBaseInfoAndroidId = false;

    private static IMobileConfig mobileConfig = null;
    private static IJDRouter router = null;
    private static IJDReport report = null;
    private static ICcManager ccManager = null;
    private static IJDRiskHandle riskHandle = null;

    private static Callable<Boolean> sensitiveClosedCallable = null;
    private static Callable<Boolean> xTimeCallable = null;
    private static Callable<Boolean> jCallable = null;

    /** 是否初始化完成（原方法 A）。 */
    public static boolean isInit() {
        return initialized;
    }

    /** 是否需要降级（原方法 B）。 */
    public static boolean is() {
        DowngradeHelper helper = downgradeHelper;
        if (helper == null) {
            return false;
        }
        boolean need = helper.isNeedDowngrade();
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SDKGlobalContext", "isNeedDowngrade return " + need);
        return need;
    }

    /** 隐私是否开启（原方法 C）。 */
    public static boolean is2() {
        try {
            return privacyHelper != null && privacyHelper.isOpen();
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.SDKGlobalContext", error.getMessage());
            return false;
        }
    }

    /** Beta CCF 是否启用（原方法 D）。 */
    public static boolean getBETACCFIs() {
        int value = useBetaCcf;
        if (value == 0) {
            return isInit();
        }
        return value >= 0;
    }

    /** 是否配置了 IMobileConfig（原方法 E）。 */
    public static boolean isConfigIMOBILECONFIG() {
        return mobileConfig != null;
    }

    /** aid（原方法 AtMon）。 */
    public static String AtMon() {
        String value = aid;
        return value == null ? "" : value;
    }

    /** XTime 开关（原方法 BridgeCall）："AtMon" 未设置 / "1" 开 / "0" 关。 */
    public static String BridgeCall() {
        if (xTimeCallable == null) {
            return "AtMon";
        }
        return getXTIMECALLABLE() ? "1" : "0";
    }

    /** 设备码（原方法 CollectRule，来自 field24903）。 */
    public static String CollectRule() {
        String value = deviceCodeQ;
        return value == null ? "" : value;
    }

    /** 风控管理器（原方法 ErrorReportBridge）。 */
    public static ICcManager ErrorReportBridge() {
        return ccManager;
    }

    /** App Context（原方法 e）。 */
    public static Context getAPPCONTEXT() {
        return ctx;
    }

    /** eid（原方法 f，来自 WSKeyHelper 并缓存）。 */
    public static String getEID() {
        if (!TextUtils.isEmpty(cachedEid)) {
            return cachedEid;
        }
        WSKeyHelper helper = wsKeyHelper;
        if (helper == null) {
            return "";
        }
        String eid = helper.getEid();
        cachedEid = eid;
        return eid;
    }

    /** installationId（原方法 g）。 */
    public static String getINSTALLATIONID() {
        String value = installationId;
        return value == null ? "" : value;
    }

    /** 外部设备码（原方法 SdkRemoteConfig）：优先 deviceCodeGetter，否则 deviceCode。 */
    public static String SdkRemoteConfig() {
        Callable<String> getter = deviceCodeGetter;
        if (getter != null) {
            try {
                String value = getter.call();
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.SDKGlobalContext",
                        "extUniqueIdCallable result ", value);
                return TextUtils.isEmpty(value) ? "" : value;
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.SDKGlobalContext", error2);
            }
        } else {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.SDKGlobalContext",
                    "extUniqueIdCallable is null. use extUniqueId:", deviceCode);
        }
        String value = deviceCode;
        return value == null ? "" : value;
    }

    /** extraInfo（原方法 SecuritySoftKeyGetter）。 */
    public static String SecuritySoftKeyGetter() {
        try {
            DataHelper helper = dataHelper;
            if (helper != null && helper.getExtraInfoObj() != null) {
                return dataHelper.getExtraInfoObj().toString();
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /** HTTP 助手（原方法 TrackConfigManager）。 */
    public static JMAHttpHelper TrackConfigManager() {
        return httpHelper;
    }

    /** 信息采集助手（原方法 k）。 */
    public static InfoCollectHelper getInfo() {
        return infoCollectHelper;
    }

    /** 上报接口（原方法 l）。 */
    public static IJDReport report() {
        return report;
    }

    /** 风控接口（原方法 m）。 */
    public static IJDRiskHandle getIJDRiskHandle() {
        return riskHandle;
    }

    /** 路由接口（原方法 n）。 */
    public static IJDRouter getIJDRouter() {
        return router;
    }

    /** OAID（原方法 o）。 */
    public static String getOAID() {
        return TextUtils.isEmpty(oaid) ? "" : oaid;
    }

    /** partner（原方法 p）。 */
    public static String getPARTNER() {
        String value = partner;
        return value == null ? "" : value;
    }

    /** pin（原方法 q）。 */
    public static String getPIN() {
        WSKeyHelper helper = wsKeyHelper;
        if (helper != null) {
            pin = helper.getPin();
        }
        return TextUtils.isEmpty(pin) ? "" : pin;
    }

    /** 包渠道（原方法 r）。 */
    public static int getCount() {
        return pkgFlavor;
    }

    /** 隐私助手（原方法 s）。 */
    public static PrivacyHelper getPrivacyHelper() {
        return privacyHelper;
    }

    /** trackBaseData 字符串（原方法 t）。 */
    public static String getTRACKBASEDATA() {
        String value = trackBaseDataStr;
        return value == null ? "" : value;
    }

    /** subunionId（原方法 u）。 */
    public static String getSUBUNIONID() {
        String value = subunionId;
        return value == null ? "" : value;
    }

    /** unionId（原方法 v）。 */
    public static String getUNIONID() {
        String value = unionId;
        return value == null ? "" : value;
    }

    /** wsKey（原方法 w）。 */
    public static String getWSKEY() {
        WSKeyHelper helper = wsKeyHelper;
        if (helper == null) {
            return "";
        }
        String wsKey = helper.getWsKey();
        return TextUtils.isEmpty(wsKey) ? "" : wsKey;
    }

    /** 敏感信息是否关闭（原方法 x）。 */
    public static boolean isClose() {
        if (com.jd.stat.security.JdStatConfigFacade.getInstance().I0()) {
            return com.jd.stat.common.AppInfoUtils.m();
        }
        Callable<Boolean> callable = sensitiveClosedCallable;
        if (callable == null) {
            return false;
        }
        try {
            return callable.call().booleanValue();
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.SDKGlobalContext", (Throwable) error);
            return false;
        }
    }

    /** XTime callable（原方法 y）。 */
    public static boolean getXTIMECALLABLE() {
        Callable<Boolean> callable = xTimeCallable;
        if (callable == null) {
            return false;
        }
        try {
            return callable.call().booleanValue();
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.SDKGlobalContext", error2);
            return false;
        }
    }

    /** 第三个 callable（原方法 z）。 */
    public static boolean getCALLABLE() {
        Callable<Boolean> callable = jCallable;
        if (callable == null) {
            return false;
        }
        try {
            return callable.call().booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    /** 读取 JDJMA 配置（原方法 AtMon(String,String,String)）。 */
    public static String AtMon(String key, String scene, String defaultValue) {
        if (mobileConfig == null) {
            return defaultValue;
        }
        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.SDKGlobalContext",
                "getMobileConfig " + key + " " + scene + " " + defaultValue);
        String config = mobileConfig.getConfig("JDJMA", key, scene, defaultValue);
        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.SDKGlobalContext", "getMobileConfig ret:" + config);
        return config;
    }

    /** 设置设备码（原方法 BridgeCall(String)）。 */
    public static void BridgeCall(String value) {
        deviceCodeQ = value;
    }

    /** 更新外部设备码（原方法 CollectRule(String)）。 */
    public static void CollectRule(String value) {
        com.jd.stat.common.utils.JdStatLogger.b("try update extUniqueId = " + value);
        if (TextUtils.isEmpty(value)) {
            return;
        }
        deviceCode = value;
    }

    /** 设置 trackBaseData 字符串（原方法 ErrorReportBridge(String)）。 */
    public static void ErrorReportBridge(String value) {
        trackBaseDataStr = value;
    }

    /** 设置 Context（原方法 AtMon(Context)）。 */
    public static void AtMon(Context context) {
        if (context == null) {
            return;
        }
        if (ctx == null) {
            if (context instanceof Application) {
                app = (Application) context;
                ctx = context;
            } else {
                Context applicationContext = context.getApplicationContext();
                ctx = applicationContext;
                if (applicationContext instanceof Application) {
                    app = (Application) applicationContext;
                }
            }
        }
        if (com.jd.stat.network.a.field24684 == null) {
            com.jd.stat.network.a.field24684 = context.getApplicationContext();
        }
    }

    /** 注入 callable（原方法 BridgeCall/CollectRule）。 */
    public static void BridgeCall(Callable<Boolean> callable) {
        jCallable = callable;
    }

    public static void CollectRule(Callable<Boolean> callable) {
        sensitiveClosedCallable = callable;
    }

    /** 注入 IMobileConfig（原方法 AtMon(IMobileConfig)）。 */
    public static void AtMon(IMobileConfig config) {
        mobileConfig = config;
    }

    /** 注入 ICcManager（原方法 AtMon(ICcManager)）。 */
    public static void AtMon(ICcManager manager) {
        ccManager = manager;
    }

    /** 注入 IJDReport（原方法 AtMon(IJDReport)）。 */
    public static void AtMon(IJDReport reporter) {
        report = reporter;
    }

    /** 注入 IJDRiskHandle（原方法 AtMon(IJDRiskHandle)）。 */
    public static void AtMon(IJDRiskHandle handle) {
        riskHandle = handle;
    }

    /** 注入 IJDRouter（原方法 AtMon(IJDRouter)）。 */
    public static void AtMon(IJDRouter router) {
        JdStatGlobalContext.router = router;
    }

    /** 注入 InfoCollectHelper（原方法 AtMon(InfoCollectHelper)）。 */
    public static void AtMon(InfoCollectHelper helper) {
        infoCollectHelper = helper;
    }

    /** 用 TrackBaseData 初始化全部字段（原方法 AtMon(TrackBaseData)）。 */
    public static void AtMon(TrackBaseData data) {
        if (data == null) {
            return;
        }
        deviceCode = data.getDeviceCode();
        unionId = data.getUnionId();
        subunionId = data.getSubunionId();
        partner = data.getPartner();
        pin = data.getPin();
        installationId = data.getInstalltionid();
        oaid = data.getOaid();
        privacyHelper = data.getPrivacyHelper();
        aid = data.getAid();
        testFlag = data.isGetInfoTest();
        downgradeHelper = data.getDowngradeHelper();
        dataHelper = data.getDataHelper();
        AtMon(data.getWsKeyHelper());
        AtMon(data.getInfoCollectHelper());
        httpHelper = data.getHttpHelper();
        deviceCodeGetter = data.getDeviceCodeGetter();
        forbidList = data.getForbidList();
        useBaseInfoAndroidId = data.isUseBaseInfoAndroidId();
        useBetaCcf = data.getUseBetaCcf();
        pkgFlavor = data.getPkgFlavor();
        getInfoTest = data.isCloseSensitive();
        closeSensitive = is2();
    }

    /** 注入 WSKeyHelper（原方法 AtMon(WSKeyHelper)）。 */
    public static void AtMon(WSKeyHelper helper) {
        wsKeyHelper = helper;
    }

    /** 注入 XTime callable（原方法 AtMon(Callable)）。 */
    public static void AtMon(Callable<Boolean> callable) {
        xTimeCallable = callable;
    }

    /** 设置初始化完成（原方法 AtMon(boolean)）。 */
    public static void AtMon(boolean value) {
        initialized = value;
    }

    /** 是否禁止采集（原方法 AtMon(String)）。 */
    public static boolean AtMon(String key) {
        if (com.jd.stat.security.JdStatConfigFacade.getInstance().d(key)) {
            return true;
        }
        Set<String> list = forbidList;
        if (list == null) {
            return false;
        }
        return list.contains(key);
    }

    /** 是否允许采集（原方法 AtMon(String,String)）。 */
    public static boolean AtMon(String key, String sceneParams) {
        try {
            boolean can = getInfo() != null && getInfo().canCollect(com.jd.stat.b.a(key), sceneParams);
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SDKGlobalContext",
                    "infoCanCollect = code:" + can + " sceneParams:" + sceneParams + " key:" + key);
            return can;
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.SDKGlobalContext", error.getMessage());
            return false;
        }
    }
}
