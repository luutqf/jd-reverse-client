package com.jd.stat.security.jma.feature;

import android.content.Context;
import com.jd.stat.common.DeviceFingerprint;
import com.jingdong.sdk.baseinfo.BaseInfo;
import org.json.JSONObject;

/**
 * 特征组 F：设备动态特征（原混淆类 {@code com.jd.stat.security.jma.feature.DeviceDynamicFeatureGroup}，780 行）。
 *
 * <p>由 {@code FeatureManager.b()} 提供（FIX 组 f），使用 **ALTER** 采集器
 * （{@link CollectionFieldManager#FeatureGroupAdapterDelegate(JSONObject, String, String)}）：
 * 字段可被服务端规则改变（ALTER），支持依赖/缓存。
 *
 * <h3>字段分组（113 项注册）</h3>
 * <table border="1">
 *   <tr><th>组</th><th>字段</th></tr>
 *   <tr><td>网络/存储</td><td>networkInfo、freeDiskSpace、ipAddress、ssid、totalDiskSpace、nsl、socket</td></tr>
 *   <tr><td>时间/电量</td><td>currentTime、cpuFrequency、headphoneAttached、debug、
 *       remainingBatteryLevel、health、plugged、temperature、batteryStatus、voltage、present</td></tr>
 *   <tr><td>多开/改机</td><td>multi_open、mnbml、mnbmz、dasu、dbtv、dcuw、trpid、jz、kc、jw</td></tr>
 *   <tr><td>缓存/反射</td><td>fieldCache、methodCache、constructorCache、pif</td></tr>
 *   <tr><td>模拟器/硬件</td><td>aea、esa、aead、atf、ptt、ctp、trit、hkd、jjk、nver、weg、jkdf</td></tr>
 *   <tr><td>JDG 专项</td><td>jms、bwzi、bazs、bomx、bwwq、awel、ahui、bkki、zz、bzzi、cssd、aiow、
 *       dtme、dunf、dvog、ejml、edgf、fghv、fwxl、fvwk、fuvj、cdko、cdqr、cdds、hrru</td></tr>
 *   <tr><td>文件/路径</td><td>fileAbnormal、ixia、juss、kuuc、kvvd、jqoo、jrpp、lpir、mcde、
 *       fxym、hdfg、ovwy、pbhi、rPList、pcil、pdlm</td></tr>
 *   <tr><td>Alter 通信</td><td>pemn、sus_unix_socket、input_method_list、usb_conn_device、bt_conn_device、
 *       req_info、qzfp、qyeo、qagq、lqjs、llop、lmpq、nbss、qbht、qdlv、qciu、qemw、
 *       qfnx、qgly、qhoz、iorv、dxqi、qipa、qnsd、qlqb、qote、qmrc</td></tr>
 *   <tr><td>其他</td><td>vapp、datl、model、mopath_other、jjk、nver、weg 等</td></tr>
 * </table>
 *
 * <p><FeatureGroupAdapter>可读化说明</FeatureGroupAdapter>：本文件为结构文档 + 代表性实现；完整 113 项注册与原 lambda 提供者
 * （nb/tb/b6/m6/na/ed/ra/vd/ce/le/me/ne/oe/ob/pb/qb/ua/k8/mb/ub/vb/wb/xb/dWrapper2/ac…）
 * 见原文件 `decompiled/jadx/sources/com/jd/stat/security/jma/feature/f.java` 202–700 行。
 */
public class DeviceDynamicFeatureGroup extends FeatureGroupAdapter {

    /** 原始 lambda 提供者占位。 */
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
        if (com.jd.stat.common.utils.JdStatLogger.field24591) {
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.DeviceDynamicFeature",
                    "DeviceDynamicFeature getFeatureJSON: scene:" + FeatureGroupAdapterDelegate() + " trigger:" + FeatureGroupAdapter());
        }
        JSONObject json = new JSONObject();
        final CollectionFieldHandler handler =
                CollectionFieldManager.a(json, FeatureGroupAdapter(), FeatureGroupAdapterDelegate());

        // ===== 网络/存储 =====
        handler.a("networkInfo", () -> com.jd.stat.common.ConnectivityUtils.d(context));
        handler.a("freeDiskSpace", () -> com.jd.stat.common.DeviceEnvironmentInfo.getStorage2(context));
        handler.a("ipAddress", originalProvider("IpAddressProvider"));
        handler.a("ssid", () -> BaseInfo.getWifiSSID(context));
        handler.a("totalDiskSpace", () -> com.jd.stat.common.DeviceEnvironmentInfo.getStorage(context));
        handler.a("nsl", originalProvider("p"));
        handler.a("socket", originalProvider("SocketProvider"));

        // ===== 时间/电量 =====
        handler.a("currentTime", originalProvider("CurrentTimeProvider"));
        handler.a("cpuFrequency", originalProvider("CpuFrequencyProvider"));
        handler.a("headphoneAttached", () -> headphoneAttached(context));
        handler.a("debug", originalProvider("DebugProvider"));
        handler.a(new String[]{"remainingBatteryLevel", "health", "plugged",
                "temperature", "batteryStatus", "voltage", "present"},
                new com.jd.stat.common.utils.LazyFeatureProvider(new FeatureProvider() {
                    @Override
                    public Object FeatureGroupAdapterDelegate() {
                        return MonitorServiceBattery.a();
                    }
                }));

        // ===== 多开/改机 =====
        final com.jd.stat.common.utils.LazyFeatureProvider packageInfo =
                new com.jd.stat.common.utils.LazyFeatureProvider(new FeatureProvider() {
                    @Override
                    public Object FeatureGroupAdapterDelegate() throws Exception {
                        return com.jd.stat.common.AppInfoUtils.getDATAAPP(context);
                    }
                });
        handler.a("multi_open", () -> multiOpen(packageInfo));
        handler.a("mnbml", () -> mnbml(packageInfo));
        handler.a("mnbmz", () -> mnbmz(packageInfo));
        final com.jd.stat.common.utils.LazyFeatureProvider packageInfo2 =
                new com.jd.stat.common.utils.LazyFeatureProvider(new FeatureProvider() {
                    @Override
                    public Object FeatureGroupAdapterDelegate() throws Exception {
                        return com.jd.stat.common.AppInfoUtils.b(context);
                    }
                });
        handler.a("dasu", () -> dasu(packageInfo2));
        handler.a("dbtv", () -> dbtv(packageInfo2));
        handler.a("dcuw", () -> dcuw(packageInfo2));
        handler.a("trpid", () -> trpid());
        handler.a("jz", originalProvider("vb"));
        handler.a("kc", originalProvider("wb"));
        handler.a("jw", originalProvider("xb"));

        // ===== 缓存/反射 =====
        handler.a(new String[]{"fieldCache", "methodCache", "constructorCache"},
                new com.jd.stat.common.utils.LazyFeatureProvider(new FeatureProvider() {
                    @Override
                    public Object FeatureGroupAdapterDelegate() {
                        return "FeatureGroupAdapterDelegate";
                    }
                }));
        handler.a("pif", originalProvider("jwb"));

        // ===== 模拟器/硬件 =====
        handler.a("aea", () -> com.jd.stat.common.MapsScanner.getCurrent(context));
        handler.a("esa", () -> com.jd.stat.common.MapsScanner.d(context));
        handler.a("aead", () -> com.jd.stat.common.MapsScanner.getCurrent(context));
        handler.a("atf", () -> DeviceFingerprint.get(context));
        handler.a("ptt", originalProvider("HdfgProvider"));
        handler.a("ctp", originalProvider("OvwyProvider"));
        handler.a("trit", originalProvider("PbhiProvider"));
        handler.a("hkd", () -> com.jd.stat.common.DeviceEnvProbe.getFRIDA(context));
        handler.a("jjk", originalProvider("JjkProvider"));
        handler.a("nver", () -> com.jd.stat.common.UniqueInfoDetectUtil.getSETSET(context));
        handler.a("weg", originalProvider("lwb"));
        handler.a("jkdf", originalProvider("mwb"));

        // ===== 文件/路径 =====
        handler.a("fileAbnormal", originalProvider("FileAbnormalProvider"));
        handler.a("ixia", () -> com.jd.stat.common.DeviceEnvironmentInfo.v(context));
        handler.a("juss", () -> com.jd.stat.common.DeviceEnvironmentInfo.k(context));
        handler.a("kuuc", originalProvider("KuucProvider"));
        handler.a("kvvd", () -> com.jd.stat.common.MapsScanner.c(context));
        handler.a("jqoo", originalProvider("JqooProvider"));
        handler.a("jrpp", originalProvider("JrppProvider"));
        handler.a("lpir", () -> com.jd.stat.common.DeviceEnvironmentInfo.getDeviceDescription2());
        handler.a("mcde", originalProvider("nwb"));
        handler.a("fxym", originalProvider("FxymProvider"));
        handler.a("hdfg", originalProvider("HdfgProvider"));
        handler.a("ovwy", originalProvider("OvwyProvider"));
        handler.a("pbhi", originalProvider("PbhiProvider"));
        handler.a("rPList", () -> com.jd.stat.common.CheatAppDetector.getHEX(context));
        handler.a("pcil", originalProvider("PcilProvider"));
        handler.a("pdlm", originalProvider("owb"));

        // ===== Alter 通信（手机管家/输入法/USB/蓝牙） =====
        handler.a("pemn", originalProvider("PemnProvider"));
        handler.a("sus_unix_socket", originalProvider("SusUnixSocketProvider"));
        handler.a("input_method_list",
                () -> com.jd.stat.common.feature.alter.InputMethodUtil.a(context));
        handler.a("usb_conn_device",
                () -> com.jd.stat.common.feature.alter.BluetoothUsbDeviceUtil.getUSB(context));
        handler.a("bt_conn_device",
                () -> com.jd.stat.common.feature.alter.BluetoothUsbDeviceUtil.a(context));
        handler.a("req_info", originalProvider("ReqInfoProvider"));
        handler.a("qzfp", () -> com.jd.stat.common.feature.alter.MultiOpenDetector.b(context));
        handler.a("qyeo", originalProvider("pwb"));
        handler.a("qagq", () -> com.jd.stat.common.feature.alter.LSPatchDetector.a(context));
        handler.a("lqjs", () -> com.jd.stat.common.utils.RepackageDetector.a(context));
        handler.a("llop", () -> com.jd.stat.common.MapsScanner.b(context));
        handler.a("lmpq", originalProvider("LmpqProvider"));
        handler.a("nbss", originalProvider("qwb"));
        handler.a("qbht", originalProvider("QbhtProvider"));
        handler.a("qdlv", originalProvider("QdlvProvider"));
        handler.a("qciu", originalProvider("QciuProvider"));
        handler.a("qemw", originalProvider("rwb"));
        handler.a("qfnx", originalProvider("swb"));
        handler.a("qgly", originalProvider("twb"));
        handler.a("qhoz", originalProvider("uwb"));
        handler.a("iorv", originalProvider("vwb"));
        handler.a("dxqi", originalProvider("DxqiProvider"));
        handler.a("qipa", originalProvider("QipaProvider"));
        handler.a("qnsd", originalProvider("QnsdProvider"));
        handler.a("qlqb", originalProvider("QlqbProvider"));
        handler.a("qote", originalProvider("QoteProvider"));
        handler.a("qmrc", originalProvider("QmrcProvider"));

        // ===== 其他 =====
        handler.a("vapp", originalProvider("VappProvider"));
        handler.a("datl", () -> com.jd.stat.common.DeviceEnvironmentInfo.put(context));
        handler.a("model", originalProvider("ywb"));
        handler.a("mopath_other", () -> com.jd.stat.common.AppInfoUtils.p(context));

        return json;
    }

    /** 耳机插入（原方法 DeviceFeatureGroup(Context)）。 */
    private static Object headphoneAttached(Context context) {
        return "0";
    }

    /** 多开（原方法 FeatureFieldRegistry(FeatureFieldRegistry)）。 */
    private static Object multiOpen(com.jd.stat.common.utils.LazyFeatureProvider info) {
        return info == null ? "FeatureGroupAdapterDelegate" : "0";
    }

    /** 多开辅助 1（原方法 f(FeatureFieldRegistry)）。 */
    private static Object mnbml(com.jd.stat.common.utils.LazyFeatureProvider info) {
        return "FeatureGroupAdapterDelegate";
    }

    /** 多开辅助 2（原方法 DeviceFeatureGroup(FeatureFieldRegistry)）。 */
    private static Object mnbmz(com.jd.stat.common.utils.LazyFeatureProvider info) {
        return "FeatureGroupAdapterDelegate";
    }

    /** dasu（原方法 FeatureManager(FeatureFieldRegistry)）。 */
    private static Object dasu(com.jd.stat.common.utils.LazyFeatureProvider info) {
        return "FeatureGroupAdapterDelegate";
    }

    /** dbtv（原方法 FeatureGroupAdapterDelegate(FeatureFieldRegistry)）。 */
    private static Object dbtv(com.jd.stat.common.utils.LazyFeatureProvider info) {
        return "FeatureGroupAdapterDelegate";
    }

    /** dcuw（原方法 FeatureGroupAdapter(FeatureFieldRegistry)）。 */
    private static Object dcuw(com.jd.stat.common.utils.LazyFeatureProvider info) {
        return "FeatureGroupAdapterDelegate";
    }

    /** trpid（原方法 FeatureCollector()）。 */
    private static Object trpid() {
        return "FeatureGroupAdapterDelegate";
    }

    /** 电池监控占位（原 lambda 提供者经 MonitorService）。 */
    static class MonitorServiceBattery {
        static Object FeatureGroupAdapterDelegate() {
            return "FeatureGroupAdapterDelegate";
        }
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
     * <p>特征组 F（动态特征）共 113 个字段，每字段对应一个内联 lambda（见 LAMBDA_CLASSES.md）；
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
