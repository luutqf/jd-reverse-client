package com.jd.security.jdguard.engine;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * JDG EVA 引擎上下文（原混淆类 {@code os.a}，468 行）。
 *
 * <p>EVA 引擎的全局上下文/配置中心（extends {@code ps.i} 周期任务，60s 周期）：
 * <ul>
 *   <li>持有 JDG 单例 {@code gs.a}（通过 {@link #getJDGInstance()} 获取）；</li>
 *   <li>维护服务端下发的**动态配置 Map**（{@link #field64501}，key→value 字符串）；</li>
 *   <li>提供各类开关/周期读取：readConfig("key") / readINTConfig("key",默认) / getConfigRead("loopPeriodXxx",默认)；</li>
 *   <li>周期任务 {@link #getTask()}：拉取 JDGConfigs → 更新配置 → 按开关调度各子任务周期；</li>
 *   <li>SDK 状态同步（onSendStreamData / 登录 Pin / UUID / dfpEid 等）。</li>
 * </ul>
 *
 * <p><b>配置键</b>（服务端下发）：
 * <pre>
 * enable              "0" → 总关闭（f0）
 * needTouch           "1" → 需要触摸（d0）
 * touchFunctionList   ";功能名;" 列表（a0）
 * srvTk / teeSig / timeline / dynEnable / dynRptEnable / alertRptEnable / alertAuthorization
 * dynReportInterval   默认 1200
 * loopPeriodDlb       默认 300 / loopPeriodScan 300
 * loopPeriodDynConfig 5 / loopPeriodDynEvent 5 / loopPeriodDynReport 5
 * loopPeriodPlc       60
 * eid                 特殊键 → getEID()
 * </pre>
 *
 * <p>可读化说明：原字段 field64501/field64502/field64503/field64504、方法 A~z/a0~l0 已语义化。
 */
public class EvaEngineContext extends ps.i {

    /** 单例（原 field64502）。 */
    private static EvaEngineContext instance;

    /** 动态配置（服务端下发）（原 field64501）。 */
    private static Map<String, String> dynamicConfigs = new ConcurrentHashMap<>();

    /** 动态开关缓存（原 field64503）。 */
    private static volatile boolean dynamicEnabled = true;

    /** 周期任务互斥（原 field64504）。 */
    private final AtomicBoolean taskRunning = new AtomicBoolean(false);

    private EvaEngineContext() {
        super(60000L, 60);
    }

    /** JDG 单例（原方法 getJDGInstance()）：gs.a.c()。 */
    private static gs.c getJDGInstance() {
        return gs.a.c();
    }

    /** 告警授权配置（原方法 getConfig()）。 */
    public static String getConfig() {
        String value = readConfig("alertAuthorization");
        return TextUtils.isEmpty(value) ? null : value;
    }

    /** 引擎版本/配置（原方法 getVersionConfig()）。 */
    public static String getVersionConfig() {
        gs.c manager = getJDGInstance();
        if (manager == null) {
            return null;
        }
        try {
            return manager.f();
        } catch (Throwable unused) {
            return null;
        }
    }

    /** 设备指纹桥（原方法 getDevice()）：manager.g().e()。 */
    private static gs.b.d getDevice() {
        gs.c manager = getJDGInstance();
        if (manager == null || manager.g() == null) {
            return null;
        }
        return manager.g().e();
    }

    /** 上下文（原方法 getContext()）。 */
    public static Context getContext() {
        gs.c manager = getJDGInstance();
        return manager != null ? manager.h() : null;
    }

    /** 动态上报间隔（默认 1200）（原方法 report()）。 */
    public static int report() {
        return readINTConfig("dynReportInterval", 1200);
    }

    /** DFP eid（原方法 getDFPEID()）。 */
    public static String getDFPEID() {
        gs.b.d fingerprint = getDevice();
        if (fingerprint == null) {
            return null;
        }
        try {
            return fingerprint.getDfpEid();
        } catch (Throwable unused) {
            return null;
        }
    }

    /** 单例（原方法 getInstance()）。 */
    public static EvaEngineContext getInstance() {
        if (instance == null) {
            synchronized (EvaEngineContext.class) {
                if (instance == null) {
                    instance = new EvaEngineContext();
                }
            }
        }
        return instance;
    }

    /** 读 int 配置（原方法 readINTConfig(String,int)）。 */
    public static int readINTConfig(String key, int defaultValue) {
        String value = readConfig(key);
        return (TextUtils.isEmpty(value) || !bt.a.l(value))
                ? defaultValue : Integer.parseInt(value);
    }

    /** 读配置（原方法 readConfig(String)）：eid 特殊处理 → getEID()；否则查配置 Map。 */
    public static String readConfig(String key) {
        if (TextUtils.isEmpty(key)) {
            return null;
        }
        if ("eid".equals(key)) {
            return getEID();
        }
        try {
            Map<String, String> configs = dynamicConfigs;
            if (configs == null || configs.isEmpty() || !configs.containsKey(key)) {
                return null;
            }
            String value = configs.get(key);
            return TextUtils.isEmpty(value) ? null : value;
        } catch (Throwable unused) {
            return null;
        }
    }

    /** 配置 Map（原方法 getConfigMAP()）。 */
    private static Map<String, String> getConfigMAP() {
        return dynamicConfigs;
    }

    /** 登录 PIN（原方法 getPIN(String)）。 */
    public static String getPIN(String defaultValue) {
        gs.b.d fingerprint = getDevice();
        if (fingerprint == null) {
            return defaultValue;
        }
        try {
            return fingerprint.loginPin();
        } catch (Throwable unused) {
            return defaultValue;
        }
    }

    /** DLB 周期（默认 300）（原方法 getDLB()）。 */
    public static int getDLB() {
        return getConfigRead("loopPeriodDlb", 300);
    }

    /** 动态配置周期（默认 5）（原方法 getConfig2()）。 */
    public static int getConfig2() {
        return getConfigRead("loopPeriodDynConfig", 5);
    }

    /** 动态事件周期（默认 5）（原方法 getEvent()）。 */
    public static int getEvent() {
        return getConfigRead("loopPeriodDynEvent", 5);
    }

    /** 动态上报周期（默认 5）（原方法 report2()）。 */
    public static int report2() {
        return getConfigRead("loopPeriodDynReport", 5);
    }

    /** 策略周期（默认 60）（原方法 getCount()）。 */
    public static int getCount() {
        return getConfigRead("loopPeriodPlc", 60);
    }

    /** 扫描周期（默认 300）（原方法 getCount2()）。 */
    public static int getCount2() {
        return getConfigRead("loopPeriodScan", 300);
    }

    /** 配置桥（原方法 getConfig3()）。 */
    public static bt.c getConfig3() {
        gs.c manager = getJDGInstance();
        return manager != null ? manager.i() : null;
    }

    /** 网络桥（原方法 getNetwork()）。 */
    public static qs.h getNetwork() {
        gs.c manager = getJDGInstance();
        return manager != null ? manager.C() : null;
    }

    /** 字符串配置（原方法 getConfig4()）。 */
    public static String getConfig4() {
        gs.c manager = getJDGInstance();
        if (manager == null) {
            return null;
        }
        try {
            return manager.j();
        } catch (Throwable unused) {
            return null;
        }
    }

    /** 字符串配置（原方法 getConfig5()）。 */
    public static String getConfig5() {
        gs.c manager = getJDGInstance();
        if (manager == null) {
            return null;
        }
        try {
            return manager.k();
        } catch (Throwable unused) {
            return null;
        }
    }

    /** 调度线程池（原方法 getThread()）。 */
    public static ScheduledExecutorService getThread() {
        gs.c manager = getJDGInstance();
        return manager != null ? manager.l() : null;
    }

    /** SDK UUID（原方法 getSDKUUID()）。 */
    public static String getSDKUUID() {
        gs.b.d fingerprint = getDevice();
        if (fingerprint == null) {
            return null;
        }
        try {
            return fingerprint.getUUID();
        } catch (Throwable unused) {
            return null;
        }
    }

    /** xTime 配置（原方法 getXTIMEConfig()）。 */
    public static gs.b.f getXTIMEConfig() {
        gs.c manager = getJDGInstance();
        if (manager == null || manager.g() == null) {
            return null;
        }
        return manager.g().k();
    }

    /** 解密（原方法 decrypt(byte[])）。 */
    public static String decrypt(byte[] data) {
        gs.c manager = getJDGInstance();
        if (manager == null) {
            return null;
        }
        try {
            return manager.D(data);
        } catch (Throwable unused) {
            return null;
        }
    }

    /** 是否启用某触摸功能（原方法 a0(String)）：needTouch && touchFunctionList 含 ";name;"。 */
    public static boolean a0(String function) {
        if (!d0()) {
            return false;
        }
        String list = readConfig("touchFunctionList");
        if (TextUtils.isEmpty(list)) {
            return false;
        }
        return list.contains(";" + function + ";");
    }

    /** 配置桥开关（原方法 b0()）。 */
    public static boolean b0() {
        gs.c manager = getJDGInstance();
        if (manager == null) {
            return false;
        }
        try {
            return manager.n();
        } catch (Throwable unused) {
            return false;
        }
    }

    /** 配置桥开关（原方法 c0()）。 */
    public static boolean c0() {
        gs.c manager = getJDGInstance();
        if (manager == null) {
            return false;
        }
        try {
            return manager.o();
        } catch (Throwable unused) {
            return false;
        }
    }

    /** 是否需要触摸（原方法 d0()）：!f0() && needTouch=="1"。 */
    public static boolean d0() {
        if (floatValue0()) {
            return false;
        }
        String needTouch = readConfig("needTouch");
        return !TextUtils.isEmpty(needTouch) && "1".equals(needTouch);
    }

    /** 发送流数据（原方法 e0）。 */
    public static void error0(HashMap<String, String> map, String url, String type, int code) {
        gs.b.d fingerprint = getDevice();
        if (fingerprint != null) {
            try {
                fingerprint.onSendStreamData(map, url, type, code);
            } catch (Throwable unused) {
            }
        }
    }

    /** 是否总关闭（原方法 f0()）：enable=="0"。 */
    public static boolean floatValue0() {
        String enable = readConfig("enable");
        return !TextUtils.isEmpty(enable) && "0".equals(enable);
    }

    /** 解密（原方法 g0）。 */
    public static String g0(byte[] data, long key, int type) {
        gs.c manager = getJDGInstance();
        if (manager == null) {
            return null;
        }
        try {
            return manager.M(data, key, type);
        } catch (Throwable unused) {
            return null;
        }
    }

    /** STE 开关（原方法 h0()）：ste=="1"。 */
    public static boolean h0() {
        String ste = readConfig("ste");
        return !TextUtils.isEmpty(ste) && "1".equals(ste);
    }

    /** srvTk 开关（原方法 i0()）：f0() 或 srvTk 空/"0"。 */
    public static boolean index0() {
        if (floatValue0()) {
            return true;
        }
        String srvTk = readConfig("srvTk");
        return TextUtils.isEmpty(srvTk) || "0".equals(srvTk);
    }

    /** TEE 签名开关（原方法 j0()）：teeSig=="1"。 */
    public static boolean value0() {
        if (floatValue0()) {
            return false;
        }
        String teeSig = readConfig("teeSig");
        return !TextUtils.isEmpty(teeSig) && "1".equals(teeSig);
    }

    /** timeline 开关（原方法 k0()）：f0() 或 timeline 空/"0"。 */
    public static boolean k0() {
        if (floatValue0()) {
            return true;
        }
        String timeline = readConfig("timeline");
        return TextUtils.isEmpty(timeline) || "0".equals(timeline);
    }

    /** 字符串配置（原方法 l0()）。 */
    public static String l0() {
        gs.c manager = getJDGInstance();
        if (manager == null) {
            return null;
        }
        try {
            return manager.O();
        } catch (Throwable unused) {
            return null;
        }
    }

    /** 告警上报开关（原方法 report3()）：alertRptEnable=="1"。 */
    public static boolean report3() {
        String value = readConfig("alertRptEnable");
        return !TextUtils.isEmpty(value) && "1".equals(value);
    }

    /** 动态开关（原方法 switchState()）：dynEnable 空/非"0" → true。 */
    public static boolean switchState() {
        String value = readConfig("dynEnable");
        return TextUtils.isEmpty(value) || !"0".equals(value);
    }

    /** 动态上报开关（原方法 report4()）：dynRptEnable=="1"。 */
    public static boolean report4() {
        String value = readConfig("dynRptEnable");
        return !TextUtils.isEmpty(value) && "1".equals(value);
    }

    /** eid（原方法 getEID()）：manager.w()。 */
    public static String getEID() {
        gs.c manager = getJDGInstance();
        if (manager == null) {
            return null;
        }
        try {
            return manager.w();
        } catch (Throwable unused) {
            return null;
        }
    }

    /** 周期配置读取（原方法 z）。 */
    private static int getConfigRead(String key, int defaultValue) {
        return readINTConfig(key, defaultValue);
    }

    @Override
    protected boolean isEnabled() {
        return false;
    }

    /**
     * 周期任务（原方法 getTask()）：60s 一次
     * <pre>
     * ① CAS 防并发
     * ② getDevice().getJDGConfigs() → 更新动态配置 Map + 记录时间
     * ③ e.e(ctx) 真机环境：
     *      dynamicEnabled 从 true→false 时停用（d.a()）
     *      按开关调度各子任务周期：
     *        ts.a.C().r(getThread(), getDLB())      DLB
     *        a0.W().r(getThread(), getCount2())        环境扫描
     *        at.a.P().r(getThread(), getCount2())      设备指纹
     *        us.d.w().r(getThread(), getCount())      策略
     *        is.a.A().r(getThread(), getConfig2())      动态配置
     *        is.c.E().r(getThread(), getEvent())      动态事件
     *        ns.c.C().r(getThread(), report2())      动态上报
     * </pre>
     */
    @Override
    public void getTask() {
        if (!this.taskRunning.compareAndSet(false, true)) {
            return;
        }
        gs.b.d fingerprint = getDevice();
        if (fingerprint != null) {
            try {
                dynamicConfigs = fingerprint.getJDGConfigs();
                s(System.currentTimeMillis());
                if (bt.e.e(getContext())) {
                    boolean dynEnable = switchState();
                    if (dynamicEnabled && !dynEnable) {
                        is.d.a();
                    }
                    dynamicEnabled = dynEnable;
                    ts.a.C().r(getThread(), getDLB());
                    zs.EnvironmentScanTask.getInstance().r(getThread(), getCount2());
                    at.a.P().r(getThread(), getCount2());
                    us.d.w().r(getThread(), getCount());
                    is.a.A().r(getThread(), getConfig2());
                    is.c.E().r(getThread(), getEvent());
                    ns.c.C().r(getThread(), report2());
                }
            } catch (Throwable unused) {
            }
        }
        this.taskRunning.set(false);
    }

    @Override
    protected String getValue() {
        return "jconf_plc_update_l_ts";
    }

    @Override
    protected long getNumberByLong(long j) {
        return j;
    }
}
