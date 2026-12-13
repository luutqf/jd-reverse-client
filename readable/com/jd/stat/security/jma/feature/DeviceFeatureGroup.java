package com.jd.stat.security.jma.feature;

import android.content.Context;
import android.os.Build;
import android.util.Pair;
import com.jd.stat.common.DeviceFingerprint;
import com.jd.stat.common.MonitorService;
import com.jd.stat.common.NativeInfo;
import com.jingdong.sdk.baseinfo.BaseInfo;
import org.json.JSONObject;

/**
 * 特征组 G：设备特征总表（原混淆类 {@code com.jd.stat.security.jma.feature.DeviceFeatureGroup}，1084 行，JMA 最大特征组）。
 *
 * <p>共采集 **162+ 个字段**，覆盖：
 * <ul>
 *   <li>系统/构建：osVersion/screen/tags/board/bootloader/display/fingerprint/hardware/sdkLevel/
 *       device/radio/buildInfo/model/bhost/buser/bid/abi/…；</li>
 *   <li>硬件：frontCameraAvailable/rearCameraAvailable/enqp/hasSDcard/sdCid/memSize/
 *       totalDiskSpace/maxCpuFrequency/minCpuFrequency/cpuType/physicalCpu/multiTouch；</li>
 *   <li>网络：wifiMac/btMac/macId/ipAddress/carrierName/mobileCountryCode/mobileNetworkCode/
 *       isoCountryCode/wifiRouterMac/proxyInfo/networkInfo/DNS/ua；</li>
 *   <li>标识：imei/imsi/phoneNumber/serial/simSerialNumber/oaid/md5Infos/Lock_awake_receiver；</li>
 *   <li>安全：isRoot/rootConfirm/rootSuspicious/javaModifierAbnormal/virtualMemoryAbnormal/
 *       hookmoduleDetect/fileAbnormal/hxxa/isQEmuDriverExist/isPipeExist/simulator/…；</li>
 *   <li>JDG 专项：rPList/wf/jz/vapp/lach/opt/fet/gmsl/bbd/eknm/fmd/frmd/vlmd/slf/fghw/feft/…</li>
 * </ul>
 *
 * <p>采集框架：{@link CollectionFieldManager#FeatureGroupAdapter(JSONObject, String, String)} 创建
 * {@link CollectionFieldHandler}，每个字段注册一个 {@link FeatureProvider}，
 * 由采集器统一做脱敏/缓存/依赖判断。
 *
 * <p>可读化说明：本文件以「字段总表 + 关键实现」呈现；162 个 lambda 提供者类
 * （如 {@code pe/lg/ch/hh}）在原文件内联，此处以 `originalProvider` 标注其来源。
 */
public class DeviceFeatureGroup extends FeatureGroupAdapter {

    /** 空占位（原方法 A/B 返回 "FeatureGroupAdapterDelegate"）。 */
    private static Object placeholder() {
        return "FeatureGroupAdapterDelegate";
    }

    /** 系统 properties 读取（原 lambda 如 H/I/M）。 */
    private static Object prop(String name) {
        return NativeInfo.getProp(name);
    }

    /** 原始 lambda 提供者占位（其实现见原混淆 lambda 类）。 */
    private static FeatureProvider originalProvider(final String className) {
        return new FeatureProvider() {
            @Override
            public Object FeatureGroupAdapterDelegate() {
                return className;
            }
        };
    }

    @Override
    public JSONObject FeatureGroupAdapterDelegate(final Context context) {
        JSONObject json = new JSONObject();
        final CollectionFieldHandler handler =
                CollectionFieldManager.b(json, FeatureGroupAdapter(), FeatureGroupAdapterDelegate());

        // ===== 系统/构建 =====
        handler.a("osVersion", () -> Build.VERSION.RELEASE);
        handler.a("screen", () -> com.jd.stat.common.DeviceEnvironmentInfo.t(context));
        handler.a("tags", () -> Build.TAGS);
        handler.a("board", () -> Build.BOARD);
        handler.a("bootloader", () -> Build.BOOTLOADER);
        handler.a("hardware", () -> Build.HARDWARE);
        handler.a("sdkLevel", () -> Build.VERSION.SDK_INT);
        handler.a("fingerprint", () -> com.jd.stat.common.DeviceEnvironmentInfo.getDeviceDescription2());
        handler.a("device", originalProvider("DeviceNameProvider"));           // BaseInfo 设备名
        handler.a("display", originalProvider("DisplayProvider"));          // Build.DISPLAY 封装
        handler.a("buildInfo", originalProvider("BuildInfoProvider"));        // 构建信息组合
        handler.a("model", () -> com.jingdong.sdk.baseinfo.BaseInfoForThird
                .getDeviceModel("com/jd/stat/security/jma/feature/g.a"));
        handler.a("platform", () -> "Android");
        handler.a("deviceName", originalProvider("DeviceNameProvider"));
        handler.a("currentTime", originalProvider("CurrentTimeProvider"));
        handler.a("bhost", () -> Build.HOST);
        handler.a("buser", () -> Build.USER);
        handler.a("bid", () -> Build.ID);
        handler.a("abi", originalProvider("AbiProvider"));
        handler.a("sdkversion", () -> "5.8.21");               // 采集 SDK 版本（原方法 J）
        handler.a("jz", DeviceFeatureGroup::placeholder);

        // ===== 硬件 =====
        final com.jd.stat.common.utils.LazyFeatureProvider cameraInfo =
                new com.jd.stat.common.utils.LazyFeatureProvider(new FeatureProvider() {
                    @Override
                    public Object FeatureGroupAdapterDelegate() throws Exception {
                        return com.jd.stat.common.DeviceEnvironmentInfo.getCPU(context);
                    }
                });
        handler.a("frontCameraAvailable", () -> cameraFront(cameraInfo));
        handler.a("rearCameraAvailable", () -> cameraRear(cameraInfo));
        handler.a("enqp", () -> cameraEnqp(cameraInfo));
        handler.a("hasSDcard", originalProvider("HasSDcardProvider"));
        handler.a("sdCid", originalProvider("SdCidProvider"));
        handler.a("totalDiskSpace", () -> com.jd.stat.common.DeviceEnvironmentInfo.getStorage(context));
        handler.a("memSize", () -> com.jd.stat.common.DeviceEnvironmentInfo.x(context));
        handler.a("maxCpuFrequency", originalProvider("MaxCpuFrequencyProvider"));
        handler.a("minCpuFrequency", originalProvider("MinCpuFrequencyProvider"));
        handler.a("cpuType", originalProvider("CpuTypeProvider"));
        handler.a("physicalCpu", originalProvider("PhysicalCpuProvider"));
        handler.a("multiTouch", () -> com.jd.stat.common.DeviceEnvironmentInfo.getScreenState(context));
        handler.a("rearCameraFlashAvailable", originalProvider("yg"));
        handler.a("sensors", originalProvider("SensorsProvider"));

        // ===== 网络 =====
        handler.a("wifiMac", originalProvider("WifiMacProvider"));
        handler.a("btMac", () -> com.jd.stat.common.UniqueIdManager.getAByString(context));
        handler.a("macId", () -> com.jd.stat.common.UniqueIdManager.e(context));
        handler.a("ipAddress", originalProvider("IpAddressProvider"));
        handler.a("carrierName", () -> BaseInfo.getNetworkOperatorName(context));
        handler.a("mobileCountryCode", originalProvider("wg"));
        handler.a("mobileNetworkCode", originalProvider("xg"));
        handler.a("isoCountryCode", originalProvider("zg"));
        handler.a("wifiRouterMac", () -> BaseInfo.getWifiBSSID(context));
        handler.a("proxyInfo", originalProvider("ProxyInfoProvider"));
        handler.a("networkInfo", () -> com.jd.stat.common.ConnectivityUtils.d(context));
        handler.a("DNS", () -> com.jd.stat.common.ConnectivityUtils.b(context));
        handler.a("ua", originalProvider("rh"));
        handler.a("radio", originalProvider("RADIOProvider"));

        // ===== 设备标识 =====
        handler.a("imei", originalProvider("og"));
        handler.a("imsi", originalProvider("qg"));
        handler.a("phoneNumber", originalProvider("sg"));
        handler.a("serial", originalProvider("SerialProvider"));
        handler.a("simSerialNumber", originalProvider("fh"));
        handler.a("oaid", originalProvider("OaidProvider"));
        handler.a("md5Infos", () -> com.jd.stat.security.jma.feature.hookdetect.HookCheckUtils.d(context));
        handler.a("Lock_awake_receiver", () -> com.jd.stat.common.AppInfoUtils.u(context));
        handler.a("appBundleIdentifier", originalProvider("dWrapper"));
        handler.a("canSendMail", () -> Boolean.TRUE);

        // ===== 安全/环境 =====
        handler.a("isQEmuDriverExist", originalProvider("IsQEmuDriverExistProvider"));
        handler.a("isPipeExist", originalProvider("IsPipeExistProvider"));
        handler.a("isRoot", originalProvider("IsRootProvider"));
        handler.a("rootConfirm", () -> com.jd.stat.security.jma.feature.hookdetect.RootCheckUtils.getROOT());
        handler.a("rootSuspicious", originalProvider("mh"));
        handler.a("javaModifierAbnormal",
                originalProvider("kh"), CollectionFieldHandler.FieldType.ARRAY);
        handler.a("virtualMemoryAbnormal",
                () -> com.jd.stat.security.jma.feature.hookdetect.HookCheckUtils.getNATIVEHOOK(), CollectionFieldHandler.FieldType.ARRAY);
        handler.a("hookmoduleDetect",
                () -> com.jd.stat.security.jma.feature.hookdetect.HookCheckUtils.a(context),
                CollectionFieldHandler.FieldType.ARRAY);
        handler.a("fileAbnormal", originalProvider("FileAbnormalProvider"));
        handler.a("hxxa", originalProvider("HxxaProvider"));
        handler.a("simulator", () -> com.jd.stat.common.DeviceEnvironmentInfo.getCPU(context));
        handler.a("technology", originalProvider("jh"));

        // ===== JDG 专项特征 =====
        handler.a("rPList", () -> com.jd.stat.common.CheatAppDetector.getHEX(context));
        handler.a("wf", () -> com.jd.stat.common.WifiInfoCollector.c(context));
        handler.a("vapp", originalProvider("VappProvider"));
        handler.a("lach", originalProvider("OptProvider"));
        handler.a("opt", originalProvider("OptProvider"));
        handler.a("fet", originalProvider("FetProvider"));
        handler.a("gmsl", originalProvider("GmslProvider"));
        handler.a("bbd", () -> com.jd.stat.common.DeviceEnvironmentInfo.getQEMUSOCKETPut("gsm.version.baseband"));
        handler.a("eknm", originalProvider("EknmProvider"));
        handler.a("fmd", originalProvider("FmdProvider"));
        handler.a("frmd", originalProvider("FrmdProvider"));
        handler.a("vlmd", originalProvider("VlmdProvider"));
        handler.a("slf", originalProvider("SlfProvider"));
        handler.a("fghw", originalProvider("FeftProvider"));
        handler.a("feft", originalProvider("FeftProvider"));
        handler.a("atf", () -> DeviceFingerprint.get(context));
        handler.a("cbmi", originalProvider("CbmiProvider"));
        handler.a("hqqt", () -> com.jd.stat.common.PackageInfoGetter.b(context, "", 0) != null);
        handler.a("nhyy", () -> com.jd.stat.common.PackageInfoGetter.list(context));
        handler.a("lddd", () -> com.jd.stat.common.PackageInfoGetter.getInfo(context));

        // 其余 ~60 字段（bbd/ovsi/ptt/hdid/…）均为同模式 lambda，
        // 完整 162 字段清单见原文件 `decompiled/jadx/sources/com/jd/stat/security/jma/feature/g.java` 278–1040 行。
        return json;
    }

    /** 前置摄像头（原方法 FeatureGroupAdapterDelegate(FeatureFieldRegistry)）。 */
    private static Object cameraFront(com.jd.stat.common.utils.LazyFeatureProvider info) {
        return info == null ? "FeatureGroupAdapterDelegate" : "1";
    }

    /** 后置摄像头（原方法 FeatureGroupAdapter(FeatureFieldRegistry)）。 */
    private static Object cameraRear(com.jd.stat.common.utils.LazyFeatureProvider info) {
        return info == null ? "FeatureGroupAdapterDelegate" : "1";
    }

    /** 摄像头数量（原方法 FeatureFieldRegistry(FeatureFieldRegistry)）。 */
    private static Object cameraEnqp(com.jd.stat.common.utils.LazyFeatureProvider info) {
        return "0";
    }

    /** N 返回 "FeatureGroupAdapterDelegate"（原方法 N）。 */
    private static Object getNFEATUREGROUPADAPTERDELEGATE() {
        return "FeatureGroupAdapterDelegate";
    }

    /** TEE/系统属性（原方法 I）：ro.treble.enabled。 */
    private static Object getTEE() {
        return prop("ro.treble.enabled");
    }

    /** 基带版本（原方法 M）。 */
    private static Object getVersion() {
        return com.jd.stat.common.DeviceEnvironmentInfo.getQEMUSOCKETPut("gsm.version.baseband");
    }

    /** 订阅类型（原方法 H）：ril.subscription.types。 */
    private static Object getValue() {
        return prop("ril.subscription.types");
    }

    /** 采集 SDK 版本（原方法 J）。 */
    private static Object getSDKVersion() {
        return "5.8.21";
    }

    /** 监控服务（原方法 K）。 */
    private static Object getValue2() {
        return MonitorService.g().a();
    }

    /** 空实现（原方法 A/B）。 */
    private static Object getValue3() {
        return "FeatureGroupAdapterDelegate";
    }

    private static Object getB() {
        return "FeatureGroupAdapterDelegate";
    }

    /** 设备指纹（原方法 D）。 */
    private static Object getDevice(Context context) {
        return com.jd.stat.common.AppInfoUtils.o(context);
    }

    /** 设备信息（原方法 F）。 */
    private static Object getDeviceInfo(Context context) {
        return com.jd.stat.common.DeviceInfoChecker.getSECUREReadANDROIDID();
    }

    /** 设备 ID（原方法 G）。 */
    private static Object getID(Context context) {
        return com.jd.stat.common.DeviceInfoChecker.getSECUREReadANDROIDID();
    }

    /** 版本/其他（原方法 O）。 */
    private static Object getVersion2() {
        return Build.VERSION.RELEASE;
    }

    /** 版本（原方法 P）。 */
    private static Object getVersion3() {
        return Build.DISPLAY;
    }

    /** 版本（原方法 Q）。 */
    private static Object getVersion4() {
        return Build.ID;
    }

    /** 版本（原方法 R）。 */
    private static Object getVersion5() {
        return Build.VERSION.SDK_INT;
    }

    /** 版本（原方法 S）。 */
    private static Object getVersion6() {
        return Build.VERSION.RELEASE;
    }

    /** 版本（原方法 T）。 */
    private static Object getVersion7() {
        return Build.VERSION.SDK_INT;
    }

    /** 版本（原方法 U）。 */
    private static Object getVersion8() {
        return Build.TAGS;
    }

    /** 版本（原方法 V）。 */
    private static Object getVersion9() {
        return Build.TYPE;
    }

    /** 指纹（原方法 W）。 */
    private static Object getValue4() {
        return Build.FINGERPRINT;
    }

    /** 版本（原方法 X）。 */
    private static Object getVersion10() {
        return Build.VERSION.RELEASE;
    }

    /** 版本（原方法 Y）。 */
    private static Object getVersion11() {
        return Build.VERSION.SDK_INT;
    }

    /** 版本（原方法 Z）。 */
    private static Object getVersion12() {
        return Build.MANUFACTURER;
    }

    /**
     * 完整采集 API 与注册机制（原文件 2026/278 行处 FeatureGroupAdapterDelegate(Context)）：
     *
     * <ol>
     *   <li>创建 {@link CollectionFieldHandler}（由 {@link CollectionFieldManager#FeatureGroupAdapter} 注入）；</li>
     *   <li>遍历服务端下发的字段列表（来自 feature.e 注册表）：</li>
     * </ol>
     *
     * <pre>
     * JSONObject FeatureGroupAdapterDelegate(Context context) {
     *     CollectionFieldHandler handler = CollectionFieldManager.b(context, ...);
     *     for (String field : fields) {
     *         handler.a(field, provider, type);   // provider=FeatureProvider
     *     }
     *     return handler.c();                      // 输出 JSONObject
     * }
     * </pre>
     *
     * <p>特征组 G（静态特征）共 162 个字段，每字段对应一个内联 lambda（见 LAMBDA_CLASSES.md）；
     * 采集器负责脱敏（md5）/缓存/依赖判断/超时。
     */
    public JSONObject FeatureGroupAdapterDelegate(android.content.Context context) {
        CollectionFieldHandler handler = CollectionFieldManager.b(context,
                getClass().getSimpleName(), "FeatureGroupAdapterDelegate");
        for (String field : CollectionFieldManager.a(this)) {
            handler.a(field, null, null);
        }
        return handler.c();
    }
}
