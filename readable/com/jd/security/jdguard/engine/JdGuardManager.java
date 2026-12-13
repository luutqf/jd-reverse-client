package com.jd.security.jdguard.engine;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import com.jd.security.jdguard.provider.PeriodicTask;
import qs.h;
import com.jd.security.jdguard.env.EnvironmentScanTask;

/**
 * JDG 全局管理器（原混淆类 {@code os.a}，完整语义化）。
 *
 * <p>职责：
 * <ul>
 *   <li>持有 JDG 全局配置 Map（native 功能码 108 拉取）；</li>
 *   <li>提供 eid / UUID / loginPin / 上报器 / 调度器等全局能力；</li>
 *   <li>周期同步配置并**更新各子任务的执行间隔**（DLB/扫描/EVA/指纹等）；</li>
 *   <li>101 签名入口 {@link #get101(byte[])}（→ os.c.D）。</li>
 * </ul>
 *
 * <p>配置 key（部分）：
 * <pre>
 * enable             JDG 总开关（"0" 表示禁用）
 * eid                eid 直取
 * needTouch / touchFunctionList   触摸上报开关与白名单
 * alertAuthorization / alertRptEnable   告警上报
 * dynEnable / dynRptEnable / dynReportInterval   动态采集
 * loopPeriodDlb / loopPeriodDynConfig / loopPeriodDynEvent /
 * loopPeriodDynReport / loopPeriodPlc / loopPeriodScan   各任务周期
 * srvTk / teeSig / timeline / ste   服务端 token/TEE 等开关
 * </pre>
 *
 * <p>可读化说明：原静态方法 B…l0、y、z 与实例方法 m/o/t 已语义化。

 * <p><b>版本说明</b>：本文件为第 17 号早期语义化版本（原类 os.a），
 * 最新/完整版见 {@code readable/os/EvaEngineContext.java}（#240）。
 */
public class JdGuardManager extends ps.i {

    /** 单例（原字段 field64502）。 */
    private static JdGuardManager instance;

    /** 配置同步中标记（原字段 field64504）。 */
    private AtomicBoolean syncing;

    /** 全局配置 Map（原字段 field64501）。 */
    private static Map<String, String> configs = new ConcurrentHashMap<>();

    /** 动态采集开关状态（原字段 field64503）。 */
    private static volatile boolean dynEnabled = true;

    private JdGuardManager() {
        super(60000L, 60);
        this.syncing = new AtomicBoolean(false);
    }

    /** JDG 适配器实例（原方法 A）。 */
    private static os.c adapter() {
        return gs.JdGuardSdk.signer();
    }

    /** 告警授权（原方法 B）。 */
    public static String getValue() {
        String value = readConfigKEYEIDGetEID("alertAuthorization");
        return TextUtils.isEmpty(value) ? null : value;
    }

    /** 适配器错误码（原方法 C）。 */
    public static String getError() {
        os.c signer = adapter();
        if (signer == null) {
            return null;
        }
        try {
            return signer.f();
        } catch (Throwable unused) {
            return null;
        }
    }

    /** 配置提供者（原方法 D）。 */
    private static gs.JdGuardSettings.ConfigProvider getConfig() {
        gs.JdGuardSettings settings;
        os.c signer = adapter();
        if (signer == null || (settings = signer.g()) == null) {
            return null;
        }
        return settings.configProvider();
    }

    /** App Context（原方法 E）。 */
    public static Context getAPPCONTEXT() {
        os.c signer = adapter();
        return signer != null ? signer.h() : null;
    }

    /** 动态上报间隔（原方法 F）。 */
    public static int report() {
        return readConfig("dynReportInterval", 1200);
    }

    /** 业务 eid（原方法 G）。 */
    public static String getEID() {
        gs.JdGuardSettings.ConfigProvider provider = getConfig();
        if (provider == null) {
            return null;
        }
        try {
            return provider.getDfpEid();
        } catch (Throwable unused) {
            return null;
        }
    }

    /** 单例（原方法 H）。 */
    public static JdGuardManager getInstance() {
        if (instance == null) {
            synchronized (JdGuardManager.class) {
                try {
                    if (instance == null) {
                        instance = new JdGuardManager();
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }
        return instance;
    }

    /** 读取整型配置（原方法 I）。 */
    public static int readConfig(String key, int defaultValue) {
        String value = readConfigKEYEIDGetEID(key);
        return (TextUtils.isEmpty(value) || !bt.CodecUtils.isDigits(value)) ? defaultValue : Integer.parseInt(value);
    }

    /** 读取配置项；key="eid" 直取 eid（原方法 J）。 */
    public static String readConfigKEYEIDGetEID(String key) {
        if (TextUtils.isEmpty(key)) {
            return null;
        }
        if ("eid".equals(key)) {
            return getEID2();
        }
        try {
            Map<String, String> map = getConfigMAP();
            if (map == null || map.isEmpty() || !map.containsKey(key)) {
                return null;
            }
            String value = map.get(key);
            return TextUtils.isEmpty(value) ? null : value;
        } catch (Throwable unused) {
            return null;
        }
    }

    /** 全局配置 Map（原方法 K）。 */
    private static Map<String, String> getConfigMAP() {
        return configs;
    }

    /** 登录 pin（原方法 L）。 */
    public static String getPIN(String fallback) {
        gs.JdGuardSettings.ConfigProvider provider = getConfig();
        if (provider == null) {
            return fallback;
        }
        try {
            return provider.loginPin();
        } catch (Throwable unused) {
            return fallback;
        }
    }

    /** DLB 同步周期（原方法 M）。 */
    public static int getDLB() {
        return getConfig4("loopPeriodDlb", 300);
    }

    /** 动态配置周期（原方法 N）。 */
    public static int getConfig2() {
        return getConfig4("loopPeriodDynConfig", 5);
    }

    /** 动态事件周期（原方法 O）。 */
    public static int getEvent() {
        return getConfig4("loopPeriodDynEvent", 5);
    }

    /** 动态上报周期（原方法 P）。 */
    public static int report2() {
        return getConfig4("loopPeriodDynReport", 5);
    }

    /** 配置同步周期（原方法 Q）。 */
    public static int getConfig3() {
        return getConfig4("loopPeriodPlc", 60);
    }

    /** 扫描周期（原方法 R）。 */
    public static int getCount() {
        return getConfig4("loopPeriodScan", 300);
    }

    /** 适配器 looper（原方法 S）。 */
    public static bt.c getLOOPER() {
        os.c signer = adapter();
        return signer != null ? signer.i() : null;
    }

    /** 上报器（原方法 T）。 */
    public static h report3() {
        os.c signer = adapter();
        return signer != null ? signer.C() : null;
    }

    /** 场景 ID（原方法 U）。 */
    public static String getID() {
        os.c signer = adapter();
        if (signer == null) {
            return null;
        }
        try {
            return signer.j();
        } catch (Throwable unused) {
            return null;
        }
    }

    /** 上报/加密流程状态（原方法 V）。 */
    public static String reportEncrypt() {
        os.c signer = adapter();
        if (signer == null) {
            return null;
        }
        try {
            return signer.k();
        } catch (Throwable unused) {
            return null;
        }
    }

    /** 调度器（原方法 W）。 */
    public static ScheduledExecutorService getScheduledExecutorService() {
        os.c signer = adapter();
        return signer != null ? signer.l() : null;
    }

    /** 设备 UUID（原方法 X）。 */
    public static String getUUID() {
        gs.JdGuardSettings.ConfigProvider provider = getConfig();
        if (provider == null) {
            return null;
        }
        try {
            return provider.getUUID();
        } catch (Throwable unused) {
            return null;
        }
    }

    /** isXTime 提供者（原方法 Y）。 */
    public static gs.JdGuardSettings.XTimeProvider getISXTIME() {
        gs.JdGuardSettings settings;
        os.c signer = adapter();
        if (signer == null || (settings = signer.g()) == null) {
            return null;
        }
        return settings.xTimeProvider();
    }

    /** 101 签名（原方法 Z）：canonical → jdgs。 */
    public static String get101(byte[] canonical) {
        os.c signer = adapter();
        if (signer == null) {
            return null;
        }
        try {
            return signer.D(canonical);
        } catch (Throwable unused) {
            return null;
        }
    }

    /** 触摸白名单（原方法 a0）。 */
    public static boolean a0(String functionId) {
        if (!d0()) {
            return false;
        }
        String list = readConfigKEYEIDGetEID("touchFunctionList");
        if (TextUtils.isEmpty(list)) {
            return false;
        }
        return list.contains(";" + functionId + ";");
    }

    /** 是否已初始化（原方法 b0）。 */
    public static boolean b0() {
        os.c signer = adapter();
        if (signer == null) {
            return false;
        }
        try {
            return signer.n();
        } catch (Throwable unused) {
            return false;
        }
    }

    /** 确保已初始化（原方法 c0）。 */
    public static boolean c0() {
        os.c signer = adapter();
        if (signer == null) {
            return false;
        }
        try {
            return signer.o();
        } catch (Throwable unused) {
            return false;
        }
    }

    /** 是否需要触摸上报（原方法 d0）。 */
    public static boolean d0() {
        if (floatValue0()) {
            return false;
        }
        String value = readConfigKEYEIDGetEID("needTouch");
        return !TextUtils.isEmpty(value) && "1".equals(value);
    }

    /** 推送数据到业务（原方法 e0）。 */
    public static void error0(HashMap<String, String> map, String type, String tag, int priority) {
        gs.JdGuardSettings.ConfigProvider provider = getConfig();
        if (provider != null) {
            try {
                provider.onSendStreamData(map, type, tag, priority);
            } catch (Throwable unused) {
            }
        }
    }

    /** 是否被配置禁用（enable=="0"）（原方法 f0）。 */
    public static boolean floatValue0() {
        String value = readConfigKEYEIDGetEID("enable");
        return !TextUtils.isEmpty(value) && "0".equals(value);
    }

    /** 106 签名/加密（原方法 g0）。 */
    public static String g0(byte[] data, long timestamp, int type) {
        os.c signer = adapter();
        if (signer == null) {
            return null;
        }
        try {
            return signer.M(data, timestamp, type);
        } catch (Throwable unused) {
            return null;
        }
    }

    /** "ste" 开关（原方法 h0）。 */
    public static boolean h0() {
        String value = readConfigKEYEIDGetEID("ste");
        return !TextUtils.isEmpty(value) && "1".equals(value);
    }

    /** srvTk 开关（原方法 i0）：空配置视为开启。 */
    public static boolean index0() {
        if (floatValue0()) {
            return true;
        }
        String value = readConfigKEYEIDGetEID("srvTk");
        return TextUtils.isEmpty(value) || "0".equals(value);
    }

    /** teeSig 开关（原方法 j0）。 */
    public static boolean value0() {
        if (floatValue0()) {
            return false;
        }
        String value = readConfigKEYEIDGetEID("teeSig");
        return !TextUtils.isEmpty(value) && "1".equals(value);
    }

    /** timeline 开关（原方法 k0）：空配置视为开启。 */
    public static boolean k0() {
        if (floatValue0()) {
            return true;
        }
        String value = readConfigKEYEIDGetEID("timeline");
        return TextUtils.isEmpty(value) || "0".equals(value);
    }

    /** 适配器 getEvent() 值（原方法 l0）。 */
    public static String l0() {
        os.c signer = adapter();
        if (signer == null) {
            return null;
        }
        try {
            return signer.O();
        } catch (Throwable unused) {
            return null;
        }
    }

    /** 告警上报开关（原方法 v）。 */
    public static boolean report4() {
        String value = readConfigKEYEIDGetEID("alertRptEnable");
        return !TextUtils.isEmpty(value) && "1".equals(value);
    }

    /** 动态采集开关（原方法 w）。 */
    public static boolean switchState() {
        String value = readConfigKEYEIDGetEID("dynEnable");
        return TextUtils.isEmpty(value) || "0".equals(value);
    }

    /** 动态上报开关（原方法 x）。 */
    public static boolean report5() {
        String value = readConfigKEYEIDGetEID("dynRptEnable");
        return !TextUtils.isEmpty(value) && "1".equals(value);
    }

    /** eid（原方法 y）。 */
    public static String getEID2() {
        os.c signer = adapter();
        if (signer == null) {
            return null;
        }
        try {
            return signer.w();
        } catch (Throwable unused) {
            return null;
        }
    }

    /** 整型配置包装（原方法 z）。 */
    private static int getConfig4(String key, int defaultValue) {
        return readConfig(key, defaultValue);
    }

    @Override
    protected boolean isEnabled() {
        return false;
    }

    /** 周期同步配置并更新各任务间隔（原方法 m）。 */
    @Override
    public void getConfigUpdate() {
        if (this.syncing.compareAndSet(false, true)) {
            gs.JdGuardSettings.ConfigProvider provider = getConfig();
            if (provider != null) {
                try {
                    configs = provider.getJDGConfigs();
                    s(System.currentTimeMillis());
                    if (bt.ProcessUtils.getCurrentIs(getAPPCONTEXT())) {
                        boolean nowEnabled = switchState();
                        if (dynEnabled && !nowEnabled) {
                            is.d.a();
                        }
                        dynEnabled = nowEnabled;
                        ts.DlbConfigManager.C().r(getScheduledExecutorService(), getDLB());
                        a0.W().r(getScheduledExecutorService(), getCount());
                        at.DeviceFingerprintCollector.getInstance().r(getScheduledExecutorService(), getCount());
                        us.EvaConfigSyncTask.getInstance().r(getScheduledExecutorService(), getConfig3());
                        is.a.A().r(getScheduledExecutorService(), getConfig2());
                        is.c.E().r(getScheduledExecutorService(), getEvent());
                        ns.c.C().r(getScheduledExecutorService(), report2());
                    }
                } catch (Throwable unused) {
                }
            }
            this.syncing.set(false);
        }
    }

    @Override
    protected String getValue2() {
        return "jconf_plc_update_l_ts";
    }

    @Override
    protected long getNumberByLong(long defaultValue) {
        return defaultValue;
    }
}
