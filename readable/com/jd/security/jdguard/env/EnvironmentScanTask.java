package com.jd.security.jdguard.env;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.jingdong.sdk.baseinfo.BaseInfo;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * JDG EVA 环境扫描任务（原混淆类 {@code zs.a0}，4592 行，结构说明 + 精简实现（24/24 维度，含原方法名兼容层））。
 *
 * <p>继承 {@code ys.a} 并实现 {@code qs.j}：由 JDG EVA 引擎调度，采集设备环境风险维度，
 * 结果写入 JSON 后上报（`d0()`）。每个维度开头检查开关 `cVar.p("xxx")`：
 * <ul>
 *   <li>未开启 → 写 `"JNOP"`（Not Open）；</li>
 *   <li>异常 → 写 `"JEPE"`（Exception）；</li>
 *   <li>空值 → 写 `"JEN"`（Empty）。</li>
 * </ul>
 *
 * <h3>扫描维度表（JSON key → 方法 → 开关名 → 维度）</h3>
 * <table border="1">
 *   <tr><th>key</th><th>方法</th><th>开关</th><th>维度</th></tr>
 *   <tr><td>0</td><td>K</td><td>—</td><td>引擎版本/Android/SDK/Build 基础信息</td></tr>
 *   <tr><td>1</td><td>n0</td><td>sk</td><td>安全键盘检测</td></tr>
 *   <tr><td>2</td><td>Z</td><td>lc</td><td>定位（位置服务）</td></tr>
 *   <tr><td>3</td><td>Y</td><td>ip</td><td>IP / IP 方法</td></tr>
 *   <tr><td>4</td><td>O</td><td>dm</td><td>设备型号/多开</td></tr>
 *   <tr><td>5</td><td>t0</td><td>usb</td><td>USB 调试/外设</td></tr>
 *   <tr><td>6</td><td>u0</td><td>vpn</td><td>VPN 检测</td></tr>
 *   <tr><td>7</td><td>e0</td><td>pxy</td><td>代理（proxy）检测</td></tr>
 *   <tr><td>8</td><td>J</td><td>api</td><td>API 调用检测（ah/ahdef）</td></tr>
 *   <tr><td>9</td><td>v0</td><td>xp</td><td>Xposed 检测</td></tr>
 *   <tr><td>10</td><td>k0</td><td>rt</td><td>root 检测（unm/pcz）</td></tr>
 *   <tr><td>11</td><td>N</td><td>db</td><td>调试/DB 检测</td></tr>
 *   <tr><td>12</td><td>T</td><td>—</td><td>综合环境</td></tr>
 *   <tr><td>13</td><td>Q</td><td>eml</td><td>模拟器检测（mmp/gsts）</td></tr>
 *   <tr><td>14</td><td>g0</td><td>qk</td><td>快启/传感器（snsr/ps）</td></tr>
 *   <tr><td>15</td><td>m0</td><td>shua</td><td>刷机/改机检测</td></tr>
 *   <tr><td>16</td><td>q0</td><td>—</td><td>多进程/多开（依赖 rt/shua）</td></tr>
 *   <tr><td>17</td><td>S</td><td>fil</td><td>文件异常（3ts/egl）</td></tr>
 *   <tr><td>18</td><td>P</td><td>—</td><td>设备 ID / SOTER / TEE（sys/tee）</td></tr>
 *   <tr><td>19</td><td>R</td><td>exe</td><td>可执行文件/进程</td></tr>
 *   <tr><td>20</td><td>U</td><td>—</td><td>防作弊 SDK（fzb/lp/sc）</td></tr>
 *   <tr><td>21</td><td>l0</td><td>—</td><td>root 路径（rp/cl1/cl2）</td></tr>
 *   <tr><td>22</td><td>o0</td><td>—</td><td>其他环境</td></tr>
 *   <tr><td>23</td><td>p0</td><td>—</td><td>其他环境</td></tr>
 * </table>
 *
 * <p><b>注意</b>：本文件是「结构说明 + 24 维度精简实现」（含原方法名兼容层），
 * 其余维度保留签名与语义说明（原实现见 `decompiled/jadx/sources/zs/a0.java` 对应行）。


 */
public class EnvironmentScanTask extends ys.a implements qs.j {

    /** 扫描顺序（24 个维度 key）（原 field75253）。 */
    private static final String[] SCAN_ORDER = {
            "0", "14", "1", "15", "2", "9", "8", "3", "5", "4", "6", "7",
            "13", "12", "10", "11", "16", "17", "18", "22", "19", "20", "21", "23"
    };

    /** 是否正在扫描（原 field75254）。 */
    private final AtomicBoolean scanning = new AtomicBoolean(false);

    /** ART method 缓存（Method → artMethod 地址）（原 field75255）。 */
    private final java.util.concurrent.ConcurrentHashMap<Method, String> artMethodCache =
            new java.util.concurrent.ConcurrentHashMap<>();

    /** UMT 上报器（原 field75256）。 */
    private qs.l umtReporter;

    /** SRVTK 上报器（原 field75257）。 */
    private qs.SvrtkConfigListener svrtkReporter;

    /** 上次失败信息（原 field75258）。 */
    private String lastError;

    /** 上报回调（原内部类 a）。 */
    class ReportCallback implements vs.a.d {
        @Override
        public void getAByInt(int code, JSONObject json) {
            try {
                resetState();
            } finally {
                scanning.set(false);
            }
        }

        @Override
        public void onFailed(String message) {
            try {
                markFailed(message);
            } finally {
                scanning.set(false);
            }
        }

        @Override
        public void onSuccess(JSONObject json) {
            try {
                reportDone(json);
            } finally {
                scanning.set(false);
            }
        }
    }

    /** CC 安全 SDK 调用回调（原内部类 b）。 */
    class CcCallback implements com.jd.security.ccc.CcInvokeCallback {
        private final byte[][] result;
        private final CountDownLatch latch;

        CcCallback(byte[][] result, CountDownLatch latch) {
            this.result = result;
            this.latch = latch;
        }

        @Override
        public void onError(int code, String message) {
            this.latch.countDown();
        }

        @Override
        public void onFinished(byte[] data) {
            this.result[0] = data;
            this.latch.countDown();
        }
    }

    /** 单例持有（原内部类 c）。 */
    private static final class Holder {
        static final EnvironmentScanTask INSTANCE = new EnvironmentScanTask();
    }

    public EnvironmentScanTask() {
        if (ts.c.d()) {
            this.umtReporter = ts.c.f();
            this.svrtkReporter = ys.SvrtkManager.getInstance();
        }
    }

    /** 单例（原方法 getInstance()）。 */
    public static EnvironmentScanTask getInstance() {
        return Holder.INSTANCE;
    }

    /** 引擎状态（原方法 getEngineState()）。 */
    public ys.b getEngineState() {
        return this.field74202;
    }

    /** 扫描失败（原方法 b0(String)）。 */
    public void markFailed(String message) {
        this.scanning.set(false);
    }

    /** 注册任务（原方法 register()）：以 "__REGISTER__" 触发一次扫描。 */
    @Override
    public void register() {
        vs.a.b request = new vs.a.b();
        request.a(vs.a.f.b("0", "__REGISTER__"));
        run(0, C(), true, request);
    }

    /** 扫描结束/重置（原方法 c0()）。 */
    public void resetState() {
        us.c config;
        if (this.field74202 != null && (config = (us.c) this.field74202.field74207) != null) {
            config.x(System.currentTimeMillis());
        }
        notifyState(3);
        this.scanning.set(false);
    }

    /** 上报完成（原方法 d0(JSONObject)）。 */
    public void reportDone(JSONObject json) {
        us.c config;
        if (this.field74202 != null && (config = (us.c) this.field74202.field74207) != null) {
            config.x(System.currentTimeMillis());
        }
        notifyState(3);
        zs.a.e().b();
        k0 k0Instance = k0.f();
        if (k0Instance != null) {
            k0Instance.c();
        }
        m0 m0Instance = m0.b();
        if (m0Instance != null) {
            m0Instance.d();
        }
        try {
            if (json.has("umt") && this.umtReporter != null) {
                this.umtReporter.a(json.optJSONObject("umt"));
            }
            if (json.has("svrtk") && this.svrtkReporter != null) {
                this.svrtkReporter.applySvrtkConfig(json.optJSONObject("svrtk"));
            }
        } catch (Throwable unused) {
        }
        this.scanning.set(false);
    }

    /** 执行扫描（原方法 r0）：配置开关 + 间隔控制 + 上报器。 */
    public void run(int scene, String input, boolean force, vs.a.b request) {
        ys.b state = this.field74202;
        if (state == null || state.field74207 == null || state.field74211 == null
                || !(state.field74207 instanceof us.c)) {
            return;
        }
        us.c config = (us.c) state.field74207;
        if (!config.enable()) {
            return;
        }
        if (!force && System.currentTimeMillis() - config.B() <= config.A() * 60000) {
            return;
        }
        gs.b.f xTime = os.a.Y();
        if (xTime != null && xTime.isXTime()) {
            return;
        }
        if (!this.scanning.compareAndSet(false, true)) {
            return;
        }
        try {
            ys.b state2 = this.field74202;
            if (state2 != null && state2.field74207 != null) {
                ((us.c) state2.field74207).w(System.currentTimeMillis());
                notifyState(2);
            }
            JSONArray types = new JSONArray();
            if (ts.c.d()) {
                types.put(vs.a.e.UMT.getVal());
            }
            if (!os.a.index0()) {
                types.put(vs.a.e.SRVTK.getVal());
            }
            if (request == null) {
                request = new vs.a.b();
            }
            request.a(vs.a.f.b("11", types));
            vs.a.e(new JSONObject(input), config.z(), new ReportCallback(), request);
        } catch (Throwable unused) {
            this.scanning.set(false);
        }
    }

    /** 上次扫描时间（原方法 s0()）。 */
    public long s0() {
        us.c config;
        ys.b state = this.field74202;
        if (state == null || (config = (us.c) state.field74207) == null) {
            return 0L;
        }
        return config.B();
    }

    @Override
    public String getV() {
        return null;
    }

    /**
     * 扫描调度（原方法 y）：按 SCAN_ORDER 依次执行 24 个维度，最后收尾 I()。
     *
     * <p>`cVar.s("crs", false)` 开启时走 `e.y().A(...)` 统一采集，否则逐项调用。
     */
    @Override
    protected void performByContext(Context context, qs.i iVar, qs.a aVar, Object obj) {
        us.c config = (us.c) iVar;
        preScan(context, config);
        if (config.s("crs", false)) {
            error3.y().A((JSONObject) obj, this, context, config, aVar, this.field74202.field74211);
        } else {
            JSONObject json = (JSONObject) obj;
            checkBuild(context, config, aVar, json);          // 0
            checkQk(context, config, aVar, json);             // 14
            checkSecureKeyboard(context, config, aVar, json); // 1
            checkShua(context, config, aVar, json);           // 15
            checkLocation(context, config, aVar, json);       // 2
            checkXp(context, config, aVar, json);             // 9
            checkApi(context, config, aVar, json);            // 8
            checkIp(context, config, aVar, json);             // 3
            checkUsb(context, config, aVar, json);            // 5
            checkDm(context, config, aVar, json);             // 4
            checkVpn(context, config, aVar, json);            // 6
            checkProxy(context, config, aVar, json);          // 7
            checkEmulator(context, config, aVar, json);       // 13
            checkEnvironment(context, config, aVar, json);    // 12
            checkRoot(context, config, aVar, json);           // 10
            checkDebug(context, config, aVar, json);          // 11
            checkMultiOpen(context, config, aVar, json);      // 16
            checkFile(context, config, aVar, json);           // 17
            checkDid(context, config, aVar, json);            // 18
            checkOther22(context, config, aVar, json);        // 22
            checkExe(context, config, aVar, json);            // 19
            checkAntiCheat(context, config, aVar, json);      // 20
            checkRootPath(context, config, aVar, json);       // 21
            checkOther23(context, config, aVar, json);        // 23
        }
        finish(context, config);
    }

    @Override
    protected void getZByInt(int code, String message) {
        super.z(code, message);
    }

    @Override
    public void getE() {
    }

    @Override
    public void getF() {
    }

    /** 扫描前置（原方法 L）：读取 qk/did 配置。 */
    private void preScan(Context context, us.c config) {
        config.r("qk", "snsr");
        config.r("did", "soter");
    }

    /** 扫描收尾（原方法 I）。 */
    private void finish(Context context, us.c config) {
    }

    /** 状态通知（原方法 a0(int)）。 */
    private void notifyState(int state) {
        qs.i iVar;
        qs.a aVar;
        ys.b bVar = this.field74202;
        if (bVar == null || (iVar = bVar.field74207) == null || !(iVar instanceof us.c)
                || (aVar = bVar.field74209) == null || os.a.k0()) {
            return;
        }
        aVar.A(state);
    }

    /**
     * 维度 0：Build / 设备基线信息（原方法 K，85 行）。
     *
     * <p>子项：
     * <pre>
     * 1  → 引擎版本 "3.6.6"
     * 2  → "Android"
     * 3  → field74202.field74210.a()（SDK/客户端标识）
     * 4  → field74202.field74210.b()
     * 5  → BaseInfo.getAndroidSDKVersion()（SDK_INT）
    6  → BaseInfo.getAndroidVersion()（系统版本）
     * 7  → OAID 组 {0:oaidStatus, 1:oaid, 2:lastOAID}
     * 8  → BaseInfo.getAndroidId()
     * 9  → k.a0()（OAID 辅助值）
     * 10 → ba.oe 开关：k.A(context)（OAID 证书/加固值）
     * </pre>
     */
    private void checkBuild(Context context, us.c config, qs.a aVar, JSONObject json) {
        String value = "JEN";
        try {
            JSONObject info = new JSONObject();
            info.put("1", "3.6.6");
            info.put("2", "Android");
            try {
                info.put("3", this.field74202.field74210.a());
            } catch (Throwable unused) {
                info.put("3", "JEPE");
            }
            try {
                info.put("4", this.field74202.field74210.b());
            } catch (Throwable unused2) {
                info.put("4", "JEPE");
            }
            try {
                info.put("5", BaseInfo.getAndroidSDKVersion());
            } catch (Throwable unused3) {
                info.put("5", "JEPE");
            }
            try {
                info.put("6", BaseInfo.getAndroidVersion());
            } catch (Throwable unused4) {
                info.put("6", "JEPE");
            }
            try {
                String oaid = BaseInfo.getOAID();
                String lastOaid = BaseInfo.getLastOAID();
                JSONObject oaidInfo = new JSONObject();
                oaidInfo.put("0", BaseInfo.getOAIDStatus());
                oaidInfo.put("1", TextUtils.isEmpty(oaid) ? "JEN" : oaid);
                oaidInfo.put("2", TextUtils.isEmpty(lastOaid) ? "JEN" : lastOaid);
                info.put("7", oaidInfo);
            } catch (Throwable unused5) {
                info.put("7", "JEPE");
            }
            try {
                String androidId = BaseInfo.getAndroidId();
                info.put("8", TextUtils.isEmpty(androidId) ? "JEN" : androidId);
            } catch (Throwable unused6) {
                info.put("8", "JEPE");
            }
            try {
                String a0 = k.a0();
                info.put("9", TextUtils.isEmpty(a0) ? "JEN" : a0);
            } catch (Throwable unused7) {
                info.put("9", "JEPE");
            }
            if (config.r("ba", "oe", false)) {
                try {
                    String oa = k.A(context);
                    info.put("10", TextUtils.isEmpty(oa) ? value : oa);
                } catch (Exception unused8) {
                    info.put("10", "JEPE");
                }
            } else {
                info.put("10", "JNOP");
            }
            json.put("0", info);
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /** 维度 3：IP（原方法 Y）：`ip.ipm` 取 IP 列表，`ip.mth` 取 IP 方法。 */
    private void checkIp(Context context, us.c config, qs.a aVar, JSONObject json) {
        try {
            if (!config.p("ip")) {
                json.put("3", "JNOP");
                return;
            }
            JSONObject info = new JSONObject();
            try {
                info.put("1", new JSONArray(k.F(config.r("ip", "ipm", false))));
            } catch (Throwable unused) {
                info.put("1", "JEPE");
            }
            try {
                if (config.r("ip", "mth", false)) {
                    Object method = k.G(context);
                    info.put("2", method == null ? "JEN" : method);
                } else {
                    info.put("2", "JNOP");
                }
            } catch (Throwable unused2) {
                info.put("2", "JEPE");
            }
            json.put("3", info);
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /** 维度 2：定位（原方法 Z）：`lc` 开关 + k.f0(context) 是否定位关闭。 */
    private void checkLocation(Context context, us.c config, qs.a aVar, JSONObject json) {
        try {
            if (!config.p("lc")) {
                json.put("2", "JNOP");
                return;
            }
            JSONObject info = new JSONObject();
            try {
                info.put("1", k.floatValue0(context) ? 1 : 0);
            } catch (Throwable unused) {
                info.put("1", "JEPE");
            }
            json.put("2", info);
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /** 维度 8：API 检测（原方法 J）：`api.ah`/`api.ahdef`。 */
    private void checkApi(Context context, us.c config, qs.a aVar, JSONObject json) {
        try {
            if (!config.p("api")) {
                json.put("8", "JNOP");
                return;
            }
            JSONObject info = new JSONObject();
            boolean ah = config.r("api", "ah", false);
            String ahdef = config.r("api", "ahdef", "");
            info.put("1", ah ? 1 : 0);
            info.put("2", ahdef);
            json.put("8", info);
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    // ---- 其余维度（24 维度实现，见上方 checkXxx / 兼容层） ----

    /**
     * 维度 14：系统特性探测（原方法 g0，146 行，qk）。
     *
     * <pre>
     * 1 → k.i0(context)（系统状态）
     * 2 → qk.arp → aVar.f(...)（ARP 表）
     * 3 → qk.adb → aVar.f(...)（adb 状态）
     * 4 → qk.cmdl → aVar.f(...)（命令行）
     * 5 → aVar.b()（Build 串）
     * 6 → qk.snsr → aVar.c()（传感器）
     * 7 → qk.ps → 进程状态
     * 8/9/10 → qk.kb → Base64（键盘/输入法信息）
     * </pre>
     */
    private void checkQk(Context context, us.c config, qs.a aVar, JSONObject json) {
        try {
            if (!config.p("qk")) {
                json.put("14", "JNOP");
                return;
            }
            JSONObject info = new JSONObject();
            try {
                info.put("1", k.index0(context));
            } catch (Throwable unused) {
                info.put("1", "JEPE");
            }
            if (config.q("qk", "arp")) {
                try {
                    info.put("2", aVar.f("arp"));
                } catch (Throwable unused) {
                    info.put("2", "JEPE");
                }
            }
            if (config.q("qk", "adb")) {
                try {
                    info.put("3", aVar.f("adb"));
                } catch (Throwable unused) {
                    info.put("3", "JEPE");
                }
            }
            if (config.q("qk", "cmdl")) {
                try {
                    info.put("4", aVar.f("cmdl"));
                } catch (Throwable unused) {
                    info.put("4", "JEPE");
                }
            }
            try {
                String value5 = aVar.b();
                info.put("5", TextUtils.isEmpty(value5) ? "JEN" : value5);
            } catch (Throwable unused) {
                info.put("5", "JEPE");
            }
            if (config.r("qk", "snsr", false)) {
                try {
                    info.put("6", aVar.c());
                } catch (Throwable unused) {
                    info.put("6", "JEPE");
                }
            } else {
                info.put("6", "JNOP");
            }
            if (config.r("qk", "ps", false)) {
                try {
                    info.put("7", new java.io.File("/dev/pts/0").exists() ? "1" : "0");
                } catch (Throwable unused) {
                    info.put("7", "JEPE");
                }
            } else {
                info.put("7", "JNOP");
            }
            // 8/9/10：qk.kb 密钥测试（challenge + 186 随机串 → EnvScanUtils.I → gzip → Base64）
            if (config.r("qk", "kb", false)) {
                try {
                    String challenge = String.format("%6s",
                            Long.toString(System.nanoTime() % 10000000L, 32)
                                    .toUpperCase(java.util.Locale.ROOT)).replace(' ', '0');
                    String payload = challenge + EnvScanUtils.getValueByInt(186, false);
                    byte[] sign;
                    String error = "";
                    try {
                        sign = EnvScanUtils.getKEYATTESTATION(payload);
                        error = "";
                    } catch (Exception error3) {
                        sign = null;
                        error = payload + "§" + error3.getMessage();
                        if (error3.getCause() != null) {
                            error = error + "§" + error3.getCause().getMessage();
                        }
                        payload = challenge + EnvScanUtils.getValueByInt(186, false);
                        try {
                            sign = EnvScanUtils.getKEYATTESTATION(payload);
                            error = EnvScanUtils.getValueByInt(64, false);
                        } catch (Exception error22) {
                            error = payload + "§" + error22.getMessage();
                        }
                    }
                    byte[] gzipped = bt.CodecUtils.gzipCompress(sign);
                    info.put("8", gzipped == null ? "JEN"
                            : android.util.Base64.encodeToString(gzipped, 2));
                    info.put("9", gzipped == null ? "JEN" : payload);
                    info.put("10", TextUtils.isEmpty(error) ? "JEN"
                            : android.util.Base64.encodeToString(error.getBytes(), 2));
                } catch (Throwable unused) {
                    info.put("8", "JEPE");
                    info.put("9", "JEPE");
                    info.put("10", "JEPE");
                }
            } else {
                info.put("8", "JNOP");
                info.put("9", "JNOP");
                info.put("10", "JNOP");
            }
            json.put("14", info);
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /**
     * 维度 1：安全键盘/输入法（原方法 n0，46 行，sk）。
     *
     * <pre>
     * 1 → aVar.E()
     * 2 → k.D(context)
     * 3/4 → k.d0(context, dataDir)：[0]=是否异常，[1]=说明
     * 5 → k.S(context)
     * 6 → aVar.h()
     * </pre>
     */
    private void checkSecureKeyboard(Context context, us.c config, qs.a aVar, JSONObject json) {
        Object value = "JEN";
        try {
            if (!config.p("sk")) {
                json.put("1", "JNOP");
                return;
            }
            JSONObject info = new JSONObject();
            info.put("1", aVar.E());
            try {
                info.put("2", k.D(context));
            } catch (Throwable unused) {
                info.put("2", "JEPE");
            }
            try {
                android.util.Pair<Boolean, String> pair =
                        k.d0(context, context.getApplicationInfo().dataDir);
                info.put("3", pair.first ? 1 : 0);
                info.put("4", pair.second);
            } catch (Throwable unused) {
                info.put("3", false);
                info.put("4", "JEPE");
            }
            try {
                String value5 = k.S(context);
                info.put("5", TextUtils.isEmpty(value5) ? "JEN" : value5);
            } catch (Throwable unused) {
                info.put("5", "JEPE");
            }
            try {
                String value6 = aVar.h();
                if (!TextUtils.isEmpty(value6)) {
                    value = value6;
                }
                info.put("6", value);
            } catch (Throwable unused) {
                info.put("6", "JEPE");
            }
            json.put("1", info);
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /**
     * 维度 15：刷机/改机（原方法 m0，57 行，shua）。
     *
     * <pre>
     * 1 → k.c0(context) 刷机判定
     * 2 → k.v(context)（改机特征串）
     * 3 → shua.check 配置（逗号分隔）→ 每项 aVar.e(name) 格式化 "name(value)"
     * 4 → k.H(context, 包名)：无障碍服务列表（hashCode → toString）
     * </pre>
     */
    private void checkShua(Context context, us.c config, qs.a aVar, JSONObject json) {
        try {
            if (!config.p("shua")) {
                json.put("15", "JNOP");
                return;
            }
            JSONObject info = new JSONObject();
            try {
                info.put("1", k.c0(context) ? 1 : 0);
            } catch (Throwable unused) {
                info.put("1", "JEPE");
            }
            try {
                String value = k.v(context);
                info.put("2", TextUtils.isEmpty(value) ? "JEN" : value);
            } catch (Throwable unused) {
                info.put("2", "JEPE");
            }
            try {
                String checks = config.l("shua", "check");
                StringBuilder sb = new StringBuilder();
                if (!TextUtils.isEmpty(checks)) {
                    for (String name : checks.split(",")) {
                        sb.append(String.format("%s(%s)", name, Integer.valueOf(aVar.e(name))));
                    }
                }
                info.put("3", sb.length() == 0 ? "JEN" : sb.toString());
            } catch (Throwable unused) {
                info.put("3", "JEPE");
            }
            try {
                java.util.List<android.accessibilityservice.AccessibilityServiceInfo> services =
                        k.H(context, BaseInfo.getAppPackageName());
                if (services.isEmpty()) {
                    info.put("4", "JEN");
                } else {
                    JSONObject items = new JSONObject();
                    for (android.accessibilityservice.AccessibilityServiceInfo service : services) {
                        items.put(String.valueOf(service.hashCode()), service.toString());
                    }
                    info.put("4", items);
                }
            } catch (Throwable unused) {
                info.put("4", "JEPE");
            }
            json.put("15", info);
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /**
     * 维度 9：Xposed（原方法 v0，28 行，xp）。
     *
     * <pre>
     * 1 → k.r(context) 是否 Xposed
     * 2 → xp.cd 开关时 aVar.k("0")（Xposed 类信息）
     * </pre>
     */
    private void checkXp(Context context, us.c config, qs.a aVar, JSONObject json) {
        try {
            if (!config.p("xp")) {
                json.put("9", "JNOP");
                return;
            }
            JSONObject info = new JSONObject();
            try {
                info.put("1", k.r(context) ? 1 : 0);
            } catch (Throwable unused) {
                info.put("1", "JEPE");
            }
            if (config.q("xp", "cd")) {
                try {
                    String value = aVar.k("0");
                    info.put("2", TextUtils.isEmpty(value) ? "JEN" : value);
                } catch (Throwable unused) {
                    info.put("2", "JEPE");
                }
            }
            json.put("9", info);
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /**
     * 维度 5：USB 调试（原方法 t0，27 行，usb）。
     *
     * <pre>1 → k.a(context)；2 → k.y(context)</pre>
     */
    private void checkUsb(Context context, us.c config, qs.a aVar, JSONObject json) {
        try {
            if (!config.p("usb")) {
                json.put("5", "JNOP");
                return;
            }
            JSONObject info = new JSONObject();
            try {
                String value = k.a(context);
                info.put("1", TextUtils.isEmpty(value) ? "JEN" : value);
            } catch (Throwable unused) {
                info.put("1", "JEPE");
            }
            try {
                info.put("2", k.y(context));
            } catch (Throwable unused) {
                info.put("2", "JEPE");
            }
            json.put("5", info);
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /**
     * 维度 4：设备/多开（原方法 O，35 行，dm）。
     *
     * <pre>1 → k.j0(context) 是否多开/分身</pre>
     */
    private void checkDm(Context context, us.c config, qs.a aVar, JSONObject json) {
        try {
            if (!config.p("dm")) {
                json.put("4", "JNOP");
                return;
            }
            JSONObject info = new JSONObject();
            try {
                info.put("1", k.value0(context) ? 1 : 0);
            } catch (Throwable unused) {
                info.put("1", "JEPE");
            }
            json.put("4", info);
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /**
     * 维度 6：VPN（原方法 u0，18 行，vpn）。
     *
     * <pre>1 → k.p() 是否使用 VPN</pre>
     */
    private void checkVpn(Context context, us.c config, qs.a aVar, JSONObject json) {
        try {
            if (!config.p("vpn")) {
                json.put("6", "JNOP");
                return;
            }
            JSONObject info = new JSONObject();
            try {
                info.put("1", k.p());
            } catch (Throwable unused) {
                info.put("1", "JEPE");
            }
            json.put("6", info);
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /**
     * 维度 7：代理（原方法 e0，175 行，pxy）。
     *
     * <pre>
     * 1 → k.n0()（代理状态）
     * 2 → pxy.wf：WiFi 代理名（空 → JNOP/JNOR）
     * 3 → pxy.wfb：WiFi 代理检测（JNOR 表示关闭/未检测）
     * 4 → pxy.lbs：aVar.c()（LBS 代理）
     * </pre>
     */
    private void checkProxy(Context context, us.c config, qs.a aVar, JSONObject json) {
        try {
            if (!config.p("pxy")) {
                json.put("7", "JNOP");
                return;
            }
            JSONObject info = new JSONObject();
            try {
                info.put("1", k.n0());
            } catch (Throwable unused) {
                info.put("1", "JEPE");
            }
            if (config.r("pxy", "wf", false)) {
                try {
                    String proxy = k.n0();
                    info.put("2", TextUtils.isEmpty(proxy) ? "JNOR" : proxy);
                } catch (Throwable unused) {
                    info.put("2", "JEPE");
                }
            } else {
                info.put("2", "JNOP");
            }
            if (config.r("pxy", "wfb", false)) {
                try {
                    String proxy = k.n0();
                    info.put("3", TextUtils.isEmpty(proxy) ? "JNOR" : proxy);
                } catch (Throwable unused) {
                    info.put("3", "JEPE");
                }
            } else {
                info.put("3", "JNOP");
            }
            if (config.r("pxy", "lbs", false)) {
                try {
                    String value = aVar.c();
                    info.put("4", TextUtils.isEmpty(value) ? "JNOR" : value);
                } catch (Throwable unused) {
                    info.put("4", "JEPE");
                }
            } else {
                info.put("4", "JNOP");
            }
            json.put("7", info);
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /**
     * 维度 13：模拟器检测（原方法 Q，244 行，eml）。
     *
     * <p>子项：
     * <pre>
     * 1 → aVar.j()（模拟器判定）
     * 2 → eml.mmp：aVar.d(...)（多开/模拟器属性）
     * 3 → aVar.o()
     * 4/5 → aVar.l(...)（int，>0 才写值）
     * 6 → eml.gsts（Google 服务/模拟器特征）
    7 → eml.sim：SIM 信息 JSON
     *       {1:simState, 2:simOperator, 3:simOperatorName, 4:simCountryIso,
     *        5:simCarrierId, 6:carrierName, 7:specificCarrierId,
     *        8:specificCarrierName, 9:sSimSerialNo(反射)}
     * 8 → eml.bld：Build 信息 JSON
     *       {1:model, 2:?, 3:?, 4:brand, 5:deviceName, 6:osName, 7:osFingerprint,
     *        8:?, 9:?, 10:?, 11:manufacture, 12:productName}
     * </pre>
     */
    private void checkEmulator(Context context, us.c config, qs.a aVar, JSONObject json) {
        try {
            if (!config.p("eml")) {
                json.put("13", "JNOP");
                return;
            }
            JSONObject info = new JSONObject();
            try {
                info.put("1", aVar.j());
            } catch (Throwable unused) {
                info.put("1", "JEPE");
            }
            if (config.r("eml", "mmp", false)) {
                try {
                    info.put("2", aVar.d("mmp"));
                } catch (Throwable unused) {
                    info.put("2", "JEPE");
                }
            } else {
                info.put("2", "JNOP");
            }
            try {
                info.put("3", aVar.o());
            } catch (Throwable unused) {
                info.put("3", "JEPE");
            }
            try {
                long count = aVar.l("eml", "mmp");
                info.put("4", count > 0 ? Long.valueOf(count) : "JEN");
            } catch (Throwable unused) {
                info.put("4", "JEPE");
            }
            try {
                long count = aVar.l("eml", "bld");
                info.put("5", count > 0 ? Long.valueOf(count) : "JEN");
            } catch (Throwable unused) {
                info.put("5", "JEPE");
            }
            if (config.r("eml", "gsts", false)) {
                try {
                    info.put("6", aVar.o());
                } catch (Throwable unused) {
                    info.put("6", "JEPE");
                }
            } else {
                info.put("6", "JNOP");
            }
            if (config.r("eml", "sim", false)) {
                try {
                    info.put("7", collectSimInfo(context));
                } catch (Throwable unused) {
                    info.put("7", "JEPE");
                }
            } else {
                info.put("7", "JNOP");
            }
            if (config.r("eml", "bld", false)) {
                try {
                    info.put("8", collectBuildInfo());
                } catch (Throwable unused) {
                    info.put("8", "JEPE");
                }
            } else {
                info.put("8", "JNOP");
            }
            json.put("13", info);
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /** SIM 信息（维度 13 子项 7）：simState/operator/name/iso/carrierId/serial。 */
    private JSONObject collectSimInfo(Context context) throws Exception {
        JSONObject sim = new JSONObject();
        android.telephony.TelephonyManager telephony =
                (android.telephony.TelephonyManager) context.getSystemService("phone");
        sim.put("1", telephony.getSimState());
        sim.put("2", telephony.getSimOperator());
        sim.put("3", telephony.getSimOperatorName());
        sim.put("4", telephony.getSimCountryIso());
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                sim.put("5", telephony.getSimCarrierId());
                CharSequence name = telephony.getSimCarrierIdName();
                sim.put("6", TextUtils.isEmpty(name) ? "JEN" : name.toString());
                sim.put("7", telephony.getSimSpecificCarrierId());
                CharSequence specific = telephony.getSimSpecificCarrierIdName();
                sim.put("8", TextUtils.isEmpty(specific) ? "JEN" : specific.toString());
            }
        } catch (Throwable error2) {
            sim.put("7", "JEPE");
        }
        try {
            java.lang.reflect.Field field = BaseInfo.class.getDeclaredField("sSimSerialNo");
            field.setAccessible(true);
            String serial = (String) field.get(null);
            sim.put("9", TextUtils.isEmpty(serial) ? "JEPE" : serial);
        } catch (Throwable unused) {
            sim.put("9", "JEPE");
        }
        return sim;
    }

    /** Build 信息（维度 13 子项 8）：model/brand/deviceName/osName/fingerprint 等。 */
    private JSONObject collectBuildInfo() throws Exception {
        JSONObject build = new JSONObject();
        String tag = "com/jd/stat/security/jma/feature/j.i";
        build.put("1", TextUtils.isEmpty(com.jingdong.sdk.baseinfo.BaseInfoForThird
                .getDeviceModel(tag)) ? "JEN" : com.jingdong.sdk.baseinfo.BaseInfoForThird
                .getDeviceModel(tag));
        build.put("2", Build.MANUFACTURER);
        build.put("3", Build.DEVICE);
        build.put("4", TextUtils.isEmpty(com.jingdong.sdk.baseinfo.BaseInfoForThird
                .getDeviceBrand(tag)) ? "JEN" : com.jingdong.sdk.baseinfo.BaseInfoForThird
                .getDeviceBrand(tag));
        build.put("5", TextUtils.isEmpty(BaseInfo.getDeviceName()) ? "JEN"
                : BaseInfo.getDeviceName());
        build.put("6", TextUtils.isEmpty(com.jingdong.sdk.baseinfo.BaseInfoForThird
                .getOSName(tag)) ? "JEN" : com.jingdong.sdk.baseinfo.BaseInfoForThird
                .getOSName(tag));
        build.put("7", TextUtils.isEmpty(com.jingdong.sdk.baseinfo.BaseInfoForThird
                .getOSFingerprint(tag)) ? "JEN" : com.jingdong.sdk.baseinfo.BaseInfoForThird
                .getOSFingerprint(tag));
        build.put("8", Build.PRODUCT);
        build.put("9", Build.HARDWARE);
        build.put("10", Build.DISPLAY);
        build.put("11", TextUtils.isEmpty(com.jingdong.sdk.baseinfo.BaseInfoForThird
                .getDeviceManufacture(tag)) ? "JEN" : com.jingdong.sdk.baseinfo.BaseInfoForThird
                .getDeviceManufacture(tag));
        build.put("12", TextUtils.isEmpty(com.jingdong.sdk.baseinfo.BaseInfoForThird
                .getDeviceProductName(tag)) ? "JEN" : com.jingdong.sdk.baseinfo.BaseInfoForThird
                .getDeviceProductName(tag));
        return build;
    }

    /**
     * 维度 12：文件描述符（fd）（原方法 T，171 行）。
     *
     * <p>子项：
     * <pre>
     * 1 → aVar.g(1)（fd1/stdout 指向）
     * 2 → fd.ptsl 配置端口列表（默认 "27042;27043"），逐端口检查 bt.a.l + k.u
     *     → 命中的端口串（Frida 默认 27042）
     * 3 → fd.holland 开启时：SDK≥30 取 aVar.g(2)（fd2/stderr）
     * </pre>
     */
    private void checkEnvironment(Context context, us.c config, qs.a aVar, JSONObject json) {
        String value = "JEN";
        try {
            if (!config.p("fd")) {
                json.put("12", "JNOP");
                return;
            }
            JSONObject info = new JSONObject();
            try {
                String fd1 = aVar.g(1);
                info.put("1", TextUtils.isEmpty(fd1) ? "JEN" : fd1);
            } catch (Throwable unused) {
                info.put("1", "JEPE");
            }
            if (config.r("fd", "pts", false)) {
                try {
                    String[] ports = config.m("fd", "ptsl", "27042;27043").split(";");
                    StringBuilder hits = new StringBuilder();
                    for (String port : ports) {
                        if (bt.a.l(port) && k.u(port)) {
                            if (hits.length() != 0) {
                                hits.append(";");
                            }
                            hits.append(port);
                        }
                    }
                    info.put("2", hits.length() == 0 ? "JEN" : hits);
                } catch (Throwable unused2) {
                    info.put("2", "JEPE");
                }
            } else {
                info.put("2", "JNOP");
            }
            if (config.r("fd", "holland", false)) {
                try {
                    String fd2 = Build.VERSION.SDK_INT >= 30 ? aVar.g(2) : "";
                    if (!TextUtils.isEmpty(fd2)) {
                        value = fd2;
                    }
                    info.put("3", value);
                } catch (Throwable unused3) {
                    info.put("3", "JEPE");
                }
            } else {
                info.put("3", "JNOP");
            }
            json.put("12", info);
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /**
     * 维度 10：root 检测（原方法 k0，122 行，rt）。
     *
     * <pre>
     * 1 → aVar.I()（root 状态）
     * 2 → aVar.v()（签名/属性串，split §§）
     * 3 → aVar.m()（root 路径检测）
     * 4 → aVar.i(rt.ppl 列表)（包检测）
     * 5 → rt.unm 开关 → aVar.j()（unmount/隐藏 root）
     * 6 → rt.pcz 开关 → aVar.p()（Magisk 相关）
     * 7 → rt.ppg（默认 -1）→ aVar.q(ppg, ppl)
     * </pre>
     */
    private void checkRoot(Context context, us.c config, qs.a aVar, JSONObject json) {
        String value = "JEN";
        try {
            if (!config.p("rt")) {
                json.put("10", "JNOP");
                return;
            }
            JSONObject info = new JSONObject();
            try {
                String root = aVar.I();
                info.put("1", TextUtils.isEmpty(root) ? "JEN" : root);
            } catch (Throwable unused) {
                info.put("1", "JEPE");
            }
            try {
                String props = aVar.v();
                String[] parts = props.split("§§");
                info.put("2", TextUtils.isEmpty(props) || parts.length == 0 ? "JEN" : props);
            } catch (Throwable unused) {
                info.put("2", "JEPE");
            }
            try {
                String path = aVar.m();
                info.put("3", TextUtils.isEmpty(path) ? "JEN" : path);
            } catch (Throwable unused) {
                info.put("3", "JEPE");
            }
            try {
                String ppl = config.m("rt", "ppl", "");
                if (!TextUtils.isEmpty(ppl)) {
                    String[] packages = ppl.split(",");
                    String result = aVar.i(packages);
                    info.put("4", TextUtils.isEmpty(result) ? "JEN" : result);
                    String ppg = config.m("rt", "ppg", "-1");
                    if (bt.a.l(ppg) && !TextUtils.equals(ppg, "-1")) {
                        String result7 = aVar.q(Integer.parseInt(ppg), packages);
                        info.put("7", TextUtils.isEmpty(result7) ? "JEN" : result7);
                    }
                } else {
                    info.put("4", "JEN");
                    info.put("7", "JEN");
                }
            } catch (Throwable unused) {
                info.put("4", "JNOP");
            }
            if (config.r("rt", "unm", false)) {
                try {
                    String value5 = aVar.j();
                    info.put("5", TextUtils.isEmpty(value5) ? value : value5);
                } catch (Throwable unused) {
                    info.put("5", "JEPE");
                }
            } else {
                info.put("5", "JNOP");
            }
            if (config.r("rt", "pcz", false)) {
                try {
                    String value6 = aVar.p();
                    info.put("6", TextUtils.isEmpty(value6) ? value : value6);
                } catch (Throwable unused) {
                    info.put("6", "JEPE");
                }
            } else {
                info.put("6", "JNOP");
            }
            json.put("10", info);
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /**
     * 维度 11：调试检测（原方法 N，20 行，db）。
     *
     * <pre>
     * 1 → Integer.parseInt(aVar.y())（调试器/TracerPid 相关）
     * 2 → Debug.isDebuggerConnected() ? 1 : 0
     * </pre>
     */
    private void checkDebug(Context context, us.c config, qs.a aVar, JSONObject json) {
        try {
            if (!config.p("db")) {
                json.put("11", "JNOP");
                return;
            }
            JSONObject info = new JSONObject();
            try {
                info.put("1", Integer.parseInt(aVar.y()));
                info.put("2", android.os.Debug.isDebuggerConnected() ? 1 : 0);
            } catch (Throwable unused) {
                info.put("1", "JEPE");
                info.put("2", "JEPE");
            }
            json.put("11", info);
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /**
     * 维度 16：多开/双开检测（原方法 q0，79 行）。
     *
     * <p>开关名使用 UniTaroCommonBridge.NAME（"uni"）：
     * <pre>
     * 1 → aVar.b()（包/进程信息）
     * 2 → aVar.C()
     * 3 → config.l(uni, "n")（默认 iconStyle）→ aVar.z(style)（图标/应用信息）
     * 4 → uni.trc → aVar.f("trc")
     * 5 → uni.scrs → aVar.f("scrs")
     * </pre>
     */
    private void checkMultiOpen(Context context, us.c config, qs.a aVar, JSONObject json) {
        try {
            if (!config.p("uni")) {
                json.put("16", "JNOP");
                return;
            }
            JSONObject info = new JSONObject();
            try {
                info.put("1", aVar.b());
            } catch (Throwable unused) {
                info.put("1", "JEPE");
            }
            try {
                info.put("2", aVar.C());
            } catch (Throwable unused) {
                info.put("2", "JEPE");
            }
            try {
                String style = config.l("uni", "n");
                String value = (TextUtils.isEmpty(style)
                        || !(TextUtils.isEmpty(style) || TextUtils.isDigitsOnly(style)))
                        ? aVar.z("1") : aVar.z(style);
                info.put("3", value);
            } catch (Throwable unused) {
                info.put("3", "JEPE");
            }
            if (config.r("uni", "trc", false)) {
                try {
                    info.put("4", aVar.f("trc"));
                } catch (Throwable unused) {
                    info.put("4", "JEPE");
                }
            }
            if (config.r("uni", "scrs", false)) {
                try {
                    info.put("5", aVar.f("scrs"));
                } catch (Throwable unused) {
                    info.put("5", "JEPE");
                }
            }
            json.put("16", info);
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /**
     * 维度 17：文件异常（原方法 S，307 行，fil）。
     *
     * <p>子项：
     * <pre>
     * 1–3   → aVar.n("0".."2")
     * 4–12  → aVar.d("0".."8")（9 项）
     * 13    → {1:nativeLibraryDir, 2:packageCodePath, 3:packageResourcePath}
     * 14    → /system/build.prop lastModified
     * 15    → sourceDir(apk) lastModified
     * 16    → fil.egl：aVar.e()（EGL 信息）
     * 17    → fil.jid：aVar.j()（模拟器/进程判定）
     * 18    → fil.uid：进程 uid
     * 20    → fil.bid：{1:aVar.n(?), 2:aVar.d(?)}
     * 21    → fil.upt：SystemClock.elapsedRealtime()
     * 22    → fil.3ts：sourceDir mtime + pkg.lastUpdateTime + aVar.x(codePath) 对比串
     * </pre>
     */
    private void checkFile(Context context, us.c config, qs.a aVar, JSONObject json) {
        try {
            if (!config.p("fil")) {
                json.put("17", "JNOP");
                return;
            }
            JSONObject info = new JSONObject();
            for (int i = 0; i < 3; i++) {
                try {
                    String value = aVar.n(String.valueOf(i));
                    info.put(String.valueOf(i + 1), TextUtils.isEmpty(value) ? "JEN" : value);
                } catch (Throwable unused) {
                    info.put(String.valueOf(i + 1), "JEPE");
                }
            }
            for (int i = 0; i < 9; i++) {
                try {
                    String value = aVar.d(String.valueOf(i));
                    info.put(String.valueOf(i + 4), TextUtils.isEmpty(value) ? "JEN" : value);
                } catch (Throwable unused) {
                    info.put(String.valueOf(i + 4), "JEPE");
                }
            }
            try {
                JSONObject paths = new JSONObject();
                String nativeDir = context.getApplicationInfo().nativeLibraryDir;
                paths.put("1", TextUtils.isEmpty(nativeDir) ? "JEN" : nativeDir);
                paths.put("2", TextUtils.isEmpty(context.getPackageCodePath())
                        ? "JEN" : context.getPackageCodePath());
                paths.put("3", TextUtils.isEmpty(context.getPackageResourcePath())
                        ? "JEN" : context.getPackageResourcePath());
                info.put("13", paths);
            } catch (Throwable unused) {
                info.put("13", "JEPE");
            }
            try {
                java.io.File buildProp = new java.io.File("/system/build.prop");
                info.put("14", !buildProp.exists() ? "JEN"
                        : String.valueOf(buildProp.lastModified()));
            } catch (Throwable unused) {
                info.put("14", "JEPE");
            }
            try {
                java.io.File apk = new java.io.File(context.getApplicationInfo().sourceDir);
                info.put("15", !apk.exists() ? "JEN" : String.valueOf(apk.lastModified()));
            } catch (Throwable unused) {
                info.put("15", "JEPE");
            }
            if (config.r("fil", "egl", false)) {
                try {
                    info.put("16", aVar.e());
                } catch (Throwable unused) {
                    info.put("16", "JEPE");
                }
            } else {
                info.put("16", "JNOP");
            }
            if (config.r("fil", "jid", false)) {
                try {
                    info.put("17", aVar.j());
                } catch (Throwable unused) {
                    info.put("17", "JEPE");
                }
            }
            if (config.r("fil", "uid", false)) {
                try {
                    info.put("18", String.valueOf(android.os.Process.myUid()));
                } catch (Throwable unused) {
                    info.put("18", "JEPE");
                }
            }
            if (config.r("fil", "bid", false)) {
                try {
                    JSONObject bid = new JSONObject();
                    bid.put("1", aVar.n("0"));
                    bid.put("2", aVar.d("0"));
                    info.put("20", bid);
                } catch (Throwable unused) {
                    info.put("20", "JEPE");
                }
            }
            if (config.r("fil", "upt", false)) {
                try {
                    info.put("21", android.os.SystemClock.elapsedRealtime());
                } catch (Throwable unused) {
                    info.put("21", "JEPE");
                }
            }
            if (config.r("fil", "3ts", false)) {
                try {
                    java.io.File apk = new java.io.File(context.getApplicationInfo().sourceDir);
                    String apkTime = !apk.exists() ? "JEN"
                            : String.valueOf(apk.lastModified());
                    String updateTime = String.valueOf(context.getPackageManager()
                            .getPackageInfo(context.getPackageName(), 0).lastUpdateTime);
                    info.put("22", apkTime + ", " + updateTime);
                } catch (Throwable unused) {
                    info.put("22", "JEPE");
                }
            }
            json.put("17", info);
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /**
     * 维度 18：设备 ID / SOTER / TEE（原方法 P，826 行）。
     *
     * <p>子项结构（`did` 开关 + 各子开关）：
     * <pre>
     * 0–38 → did.sys 开启时 aVar.G(i)（39 个系统设备 ID，空值 → "JEN"）
     * 39   → did.tee：CcManager.invokeAsync(callback, 131072, null) 3s 超时
     *         成功 → Base64(NO_WRAP)；未初始化 → getTEEMeta：
     *           不支持 → "JEN"；meta "0x0|" → "JNOR"；否则 "Cc-N-I|" + meta
     * 40   → did.drm：aVar.u()（DRM ID）
     * 41   → did.drm2：aVar.K()（DRM ID2）
     * 42   → did.soter：p0.g().h()（SOTER）
     * 43   → did.ifaa：e0.g().h()（IFAA）
     * 44   → did.skms：com.wjlogin.onekey.sdk.c.h.field50771（SKMS）
     * </pre>
     * 各子项异常 → "JEPE"；开关关 → "JNOP"；空 → "JEN"。
     */
    private void checkDid(Context context, us.c config, qs.a aVar, JSONObject json) {
        try {
            if (!config.s("did", false)) {
                json.put("18", "JNOP");
                return;
            }
            JSONObject info = new JSONObject();
            // 0–38：39 个系统设备 ID
            if (config.r("did", "sys", false)) {
                for (int i = 0; i < 39; i++) {
                    try {
                        String id = aVar.G(i);
                        info.put("" + i, TextUtils.isEmpty(id) ? "" : id);
                    } catch (Throwable unused) {
                        info.put("" + i, "JEPE");
                    }
                }
            } else {
                for (int i = 0; i < 39; i++) {
                    info.put("" + i, "JNOP");
                }
            }
            // 39：TEE（CC 命令 131072）
            if (config.r("did", "tee", false)) {
                try {
                    if (com.jd.security.ccc.CcManager.isInitSuccess()) {
                        synchronized (EnvironmentScanTask.class) {
                            CountDownLatch latch = new CountDownLatch(1);
                            byte[][] teeResult = new byte[1][];
                            com.jd.security.ccc.CcManager.invokeAsync(
                                    new CcCallback(teeResult, latch), 131072, null);
                            try {
                                latch.await(3L, java.util.concurrent.TimeUnit.SECONDS);
                                byte[] data = teeResult[0];
                                if (data != null) {
                                    info.put("39", android.util.Base64.encodeToString(data, 2));
                                } else {
                                    info.put("39", "JEPE");
                                }
                            } catch (Throwable unused) {
                                info.put("39", "JEPE");
                            }
                        }
                    } else {
                        String teeMeta = com.jd.security.ccc.CcManager.getTEEMeta(context);
                        if (!com.jd.security.ccc.CcManager.isSupported(context)) {
                            info.put("39", "JEN");
                        } else if (teeMeta.startsWith("0x0|")) {
                            info.put("39", "JNOR");
                        } else {
                            info.put("39", "Cc-N-I|" + teeMeta);
                        }
                    }
                } catch (Throwable unused) {
                    info.put("39", "JEPE");
                }
                // 40：DRM
                if (config.r("did", "drm", false)) {
                    try {
                        String drm;
                        synchronized (k.class) {
                            drm = aVar.u();
                        }
                        info.put("40", TextUtils.isEmpty(drm) ? "JEN" : drm);
                    } catch (Throwable unused) {
                        info.put("40", "JEPE");
                    }
                    // 41：DRM2
                    if (config.r("did", "drm2", false)) {
                        try {
                            String drm2;
                            synchronized (k.class) {
                                drm2 = aVar.K();
                            }
                            info.put("41", TextUtils.isEmpty(drm2) ? "JEN" : drm2);
                        } catch (Throwable unused) {
                            info.put("41", "JEPE");
                        }
                        // 42：SOTER
                        if (config.r("did", "soter", false)) {
                            try {
                                Object soter = p0.g().h();
                                info.put("42", soter == null ? "JEN" : soter);
                            } catch (Throwable unused) {
                                info.put("42", "JEPE");
                            }
                            // 43：IFAA
                            if (config.r("did", "ifaa", false)) {
                                try {
                                    String ifaa = error0.g().h();
                                    info.put("43", ifaa == null ? "JEN" : ifaa);
                                } catch (Throwable unused) {
                                    info.put("43", "JEPE");
                                }
                                // 44：SKMS
                                if (config.r("did", "skms", false)) {
                                    try {
                                        Object skms = aVar.G(2);
                                        info.put("44", skms == null ? "JEN" : skms);
                                    } catch (Throwable unused) {
                                        info.put("44", "JEPE");
                                    }
                                }
                            }
                        }
                    }
                }
            }
            json.put("18", info);
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /**
     * 维度 19：命令探测（原方法 R，37 行，exe）。
     *
     * <p>读取配置 `exe.cmds`（JSON：{name: {c: "command"}}），逐条执行 {@code k.q0(cmd)}：
     * <pre>
     * {"0": {name: 输出或 "JNOP", ...}}   // 无命中 → "JEN"，配置缺失 → "JNOP"
     * </pre>
     */
    private void checkExe(Context context, us.c config, qs.a aVar, JSONObject json) {
        try {
            if (!config.p("exe")) {
                json.put("19", "JNOP");
                return;
            }
            JSONObject info = new JSONObject();
            String cmds = config.m("exe", "cmds", null);
            if (cmds != null) {
                JSONObject results = new JSONObject();
                JSONObject cmdConfig = new JSONObject(cmds);
                java.util.Iterator<String> keys = cmdConfig.keys();
                while (keys.hasNext()) {
                    String name = keys.next();
                    String cmd = cmdConfig.getJSONObject(name).optString("c", null);
                    if (!TextUtils.isEmpty(cmd)) {
                        String result = k.q0(cmd);
                        results.put(name, result.isEmpty() ? "JNOP" : result);
                    }
                }
                info.put("0", results.length() == 0 ? "JEN" : results);
            } else {
                info.put("0", "JNOP");
            }
            json.put("19", info);
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /**
     * 维度 20：设备特征（原方法 U，885 行，fzb）。
     *
     * <p>31 个开关，各写一个子键；已知前几项：
     * <pre>
     * lp → 0: k.J(context)                  （位置/地区）
     * sc → 1: screenLayout + 物理英寸平方    （屏幕）
     * me → 2: StatFs(/data) 总容量           （内存/存储）
     * mle → 3、pp → 4、lss → 5、pn → 6、cf → 7、cp → 8、gps → 9、
     * znz → 11、usb → 12、cc → 13、ccs → 14、cr → 15、cs → 18、
     * csm → 20、css → 21、cb → 22、cda → 23、cll → 24、foc → 25、
     * foep → 26、hm → 27、hrc → 30、hwp → 32、lpt → 34、prop、
     * sfp、vib、ap、aif（键 10/17/19/28/29/31/33 为组合/占位）
     * </pre>
     * 详细实现见原文件 `decompiled/jadx/sources/zs/a0.java` 2454–3339 行。
     */
    private void checkAntiCheat(Context context, us.c config, qs.a aVar, JSONObject json) {
        try {
            if (!config.s("fzb", false)) {
                json.put("20", "JNOP");
                return;
            }
            JSONObject info = new JSONObject();
            // 0: lp → 位置/地区
            putSwitch(info, "0", config, "fzb", "lp", new ValueSupplier() {
                public String get() throws Throwable {
                    return EnvScanUtils.getHOME(context);
                }
            });
            // 1: sc → 屏幕布局 + 物理英寸平方
            putSwitch(info, "1", config, "fzb", "sc", new ValueSupplier() {
                public String get() throws Throwable {
                    int layout = context.getResources().getConfiguration().screenLayout & 15;
                    android.util.DisplayMetrics metrics = new android.util.DisplayMetrics();
                    android.view.Display display = ((android.view.WindowManager)
                            context.getSystemService("window")).getDefaultDisplay();
                    display.getMetrics(metrics);
                    return layout + "," + Math.pow(metrics.widthPixels / metrics.xdpi, 2.0d)
                            + "," + Math.pow(metrics.heightPixels / metrics.ydpi, 2.0d);
                }
            });
            // 2: me → /data 总容量
            putSwitch(info, "2", config, "fzb", "me", new ValueSupplier() {
                public String get() {
                    android.os.StatFs statFs = new android.os.StatFs(
                            android.os.Environment.getDataDirectory().getPath());
                    return Long.toString(((long) statFs.getBlockCount())
                            * ((long) statFs.getBlockSize()));
                }
            });
            // 3: mle → 模拟定位开关
            putSwitch(info, "3", config, "fzb", "mle", new ValueSupplier() {
                public String get() {
                    return EnvScanUtils.mockLocationEnabled(context);
                }
            });
            // 4: pp → 私有目录
            putSwitch(info, "4", config, "fzb", "pp", new ValueSupplier() {
                public String get() {
                    return context.getFilesDir().getAbsolutePath();
                }
            });
            // 5: lss → 本地 socket 占用（多开判定）
            putSwitch(info, "5", config, "fzb", "lss", new ValueSupplier() {
                public String get() {
                    return EnvScanUtils.startLocalServerSocket(context);
                }
            });
            // 6: pn → 包名
            putSwitch(info, "6", config, "fzb", "pn", new ValueSupplier() {
                public String get() {
                    return context.getPackageName();
                }
            });
            // 7: cf → 通话意图
            putSwitch(info, "7", config, "fzb", "cf", new ValueSupplier() {
                public String get() {
                    return EnvScanUtils.dialIntentAvailable(context);
                }
            });
            // 8: cp → 联系人选择意图
            putSwitch(info, "8", config, "fzb", "cp", new ValueSupplier() {
                public String get() {
                    return EnvScanUtils.pickContactAvailable(context);
                }
            });
            // 9: gps → GPS 开关
            putSwitch(info, "9", config, "fzb", "gps", new ValueSupplier() {
                public String get() {
                    return com.jingdong.sdk.baseinfo.BaseInfo.isGPSAvailable() ? "1" : "0";
                }
            });
            // 10: znz → 指南针传感器
            putSwitch(info, "10", config, "fzb", "znz", new ValueSupplier() {
                public String get() {
                    return context.getPackageManager()
                            .hasSystemFeature("android.hardware.sensor.compass") ? "1" : "0";
                }
            });
            // 11: usb → USB host
            putSwitch(info, "11", config, "fzb", "usb", new ValueSupplier() {
                public String get() {
                    return context.getPackageManager()
                            .hasSystemFeature("android.hardware.usb.host") ? "1" : "0";
                }
            });
            // 12: vib → 振动器
            putSwitch(info, "12", config, "fzb", "vib", new ValueSupplier() {
                public String get() {
                    android.os.Vibrator vibrator = (android.os.Vibrator)
                            context.getSystemService("vibrator");
                    return vibrator != null && vibrator.hasVibrator() ? "1" : "0";
                }
            });
            // 13: foc → 相机自动对焦
            putSwitch(info, "13", config, "fzb", "foc", new ValueSupplier() {
                public String get() {
                    return context.getPackageManager()
                            .hasSystemFeature("android.hardware.camera.autofocus") ? "1" : "0";
                }
            });
            // 14: prop → 系统属性
            putSwitch(info, "14", config, "fzb", "prop", new ValueSupplier() {
                public String get() {
                    java.util.Properties properties = System.getProperties();
                    JSONObject result = new JSONObject();
                    for (String name : properties.stringPropertyNames()) {
                        result.put(name, properties.getProperty(name));
                    }
                    return result.toString();
                }
            });
            // 15: cs → 网页搜索意图
            putSwitch(info, "15", config, "fzb", "cs", new ValueSupplier() {
                public String get() {
                    return EnvScanUtils.webSearchAvailable(context);
                }
            });
            // 16: cr → 浏览器意图
            putSwitch(info, "16", config, "fzb", "cr", new ValueSupplier() {
                public String get() {
                    return EnvScanUtils.browserAvailable(context);
                }
            });
            // 17: csm → 地图意图
            putSwitch(info, "17", config, "fzb", "csm", new ValueSupplier() {
                public String get() {
                    return EnvScanUtils.geoIntentAvailable(context);
                }
            });
            // 18: css → 短信意图
            putSwitch(info, "18", config, "fzb", "css", new ValueSupplier() {
                public String get() {
                    return EnvScanUtils.smsViewAvailable(context);
                }
            });
            // 19: cc → 音频查看意图
            putSwitch(info, "19", config, "fzb", "cc", new ValueSupplier() {
                public String get() {
                    return EnvScanUtils.audioViewAvailable(context);
                }
            });
            // 20: cda → busybox
            putSwitch(info, "20", config, "fzb", "cda", new ValueSupplier() {
                public String get() {
                    return EnvScanUtils.busyboxAvailable();
                }
            });
            // 21: ap → 系统属性（NativeInfo）
            putSwitch(info, "21", config, "fzb", "ap", new ValueSupplier() {
                public String get() {
                    return com.jd.stat.common.NativeInfo.getProp("ro.build.version.release");
                }
            });
            // 22: cb → 栈追踪
            putSwitch(info, "22", config, "fzb", "cb", new ValueSupplier() {
                public String get() {
                    return EnvScanUtils.stackTraceString();
                }
            });
            // 23: hm → native 堆内存
            putSwitch(info, "23", config, "fzb", "hm", new ValueSupplier() {
                public String get() {
                    return android.os.Debug.getNativeHeapSize() + ","
                            + android.os.Debug.getNativeHeapAllocatedSize() + ","
                            + android.os.Debug.getNativeHeapFreeSize();
                }
            });
            // 24: hrc → APK 条目 CRC（默认 classes*.dex）
            putSwitch(info, "24", config, "fzb", "hrc", new ValueSupplier() {
                public String get() {
                    return EnvScanUtils.apkEntryCrcs(context,
                            config.m("fzb", "hrcs",
                                    "classes.dex;classes2.dex;classes3.dex"));
                }
            });
            // 25: sfp → 屏幕指纹/代理检测
            putSwitch(info, "25", config, "fzb", "sfp", new ValueSupplier() {
                public String get() {
                    return EnvScanUtils.getVPN().toString();
                }
            });
            // 26: lpt → /proc/net/tcp inode 列表
            putSwitch(info, "26", config, "fzb", "lpt", new ValueSupplier() {
                public String get() {
                    return EnvScanUtils.getPROCNETTCPINODEList();
                }
            });
            // 27: aif → ApplicationInfo.flags
            putSwitch(info, "27", config, "fzb", "aif", new ValueSupplier() {
                public String get() {
                    return String.valueOf(context.getApplicationInfo().flags);
                }
            });
            // 28: ccs → 类存在性（默认 Xposed 类）
            putSwitch(info, "28", config, "fzb", "ccs", new ValueSupplier() {
                public String get() {
                    return EnvScanUtils.classesExist(config.m("fzb", "ccss",
                            "de.robv.android.xposed.XposedBridge;"
                                    + "de.robv.android.xposed.XC_MethodReplacement"));
                }
            });
            // 29: cll → ClassLoader 字符串
            putSwitch(info, "29", config, "fzb", "cll", new ValueSupplier() {
                public String get() {
                    return context.getClassLoader().toString();
                }
            });
            // 30: hwp → 设备产品名/硬件
            putSwitch(info, "30", config, "fzb", "hwp", new ValueSupplier() {
                public String get() {
                    return com.jingdong.sdk.baseinfo.BaseInfo.getDeviceProductName()
                            + "," + android.os.Build.HARDWARE;
                }
            });
            // 31: foep → OpenGL AEP
            putSwitch(info, "31", config, "fzb", "foep", new ValueSupplier() {
                public String get() {
                    return context.getPackageManager()
                            .hasSystemFeature("android.hardware.opengles.aep") ? "1" : "0";
                }
            });
            json.put("20", info);
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /** 子键取值器（维度 20 使用）。 */
    private interface ValueSupplier {
        String get() throws Throwable;
    }

    /** 按开关填充子键（维度 20 使用）：未开 → JNOP，异常 → JEPE。 */
    private void putSwitch(JSONObject info, String key, us.c config,
                           String group, String name, ValueSupplier supplier) {
        try {
            if (!config.r(group, name, false)) {
                info.put(key, "JNOP");
                return;
            }
            String value = supplier.get();
            info.put(key, TextUtils.isEmpty(value) ? "JEN" : value);
        } catch (Throwable unused) {
            try {
                info.put(key, "JEPE");
            } catch (Exception ignored) {
            }
        }
    }


    /**
     * 维度 21：ClassLoader 检测（原方法 l0，47 行，rp）。
     *
     * <pre>
     * 0 → rp.cl1（默认开）：SystemClassLoader 类名（被替换则暴露）
     * 1 → rp.cl2（默认开）：PackageInfo.CREATOR 的 ClassLoader 类名
     * </pre>
     */
    private void checkRootPath(Context context, us.c config, qs.a aVar, JSONObject json) {
        try {
            if (!config.s("rp", true)) {
                json.put("21", "JNOP");
                return;
            }
            JSONObject info = new JSONObject();
            String value = "JEN";
            if (config.r("rp", "cl1", true)) {
                try {
                    String name = ClassLoader.getSystemClassLoader().getClass().getName();
                    info.put("0", TextUtils.isEmpty(name) ? "JEN" : name);
                } catch (Throwable unused) {
                    info.put("0", "JEPE");
                }
            } else {
                info.put("0", "JNOP");
            }
            if (config.r("rp", "cl2", true)) {
                try {
                    String name = "";
                    java.lang.reflect.Field field =
                            android.content.pm.PackageInfo.class.getField("CREATOR");
                    field.setAccessible(true);
                    Object creator = field.get(null);
                    if (creator != null) {
                        ClassLoader loader = creator.getClass().getClassLoader();
                        if (loader != null) {
                            name = loader.getClass().getName();
                        }
                    }
                    if (!TextUtils.isEmpty(name)) {
                        value = name;
                    }
                    info.put("1", value);
                } catch (Throwable unused) {
                    info.put("1", "JEPE");
                }
            } else {
                info.put("1", "JNOP");
            }
            json.put("21", info);
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /**
     * 维度 22：TJD 完整性检测（原方法 o0，38 行，tjd）。
     *
     * <pre>
     * tjd.len 配置（默认 16）→ k.N(len, true) 生成随机串
     * tjd.j 开关 → aVar.s(bytes, "j") 返回 "c;r" → {j:{c,r}}
     * </pre>
     */
    private void checkOther22(Context context, us.c config, qs.a aVar, JSONObject json) {
        try {
            if (!config.s("tjd", false)) {
                json.put("22", "JNOP");
                return;
            }
            JSONObject info = new JSONObject();
            try {
                String len = config.l("tjd", "len");
                String random = k.N(TextUtils.isEmpty(len) ? 16 : Integer.parseInt(len), true);
                String key = "j";
                if (config.r("tjd", key, false)) {
                    String result = aVar.s(random.getBytes(), key);
                    if (TextUtils.isEmpty(result)) {
                        info.put(key, "JEN");
                    } else {
                        String[] parts = result.split(";");
                        if (parts.length != 2) {
                            info.put(key, "JEPE");
                        } else {
                            JSONObject pair = new JSONObject();
                            pair.put("c", parts[0]);
                            pair.put("r", parts[1]);
                            info.put(key, pair);
                        }
                    }
                } else {
                    info.put(key, "JNOP");
                }
            } catch (Throwable unused) {
                info.put("1", "JEPE");
            }
            json.put("22", info);
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /**
     * 维度 23：TRIT 检测（原方法 p0，27 行，trit）。
     *
     * <pre>
     * trit 开关 → f0.a().b() 取 List<List<String>> → JSONArray 二维数组
     * 空 → "JEN"；开关关 → "JNOP"；异常 → "JEPE"
     * </pre>
     */
    private void checkOther23(Context context, us.c config, qs.a aVar, JSONObject json) {
        try {
            if (config.s("trit", false)) {
                java.util.List<java.util.List<String>> list = floatValue0.a().b();
                if (list != null && !list.isEmpty()) {
                    JSONArray array = new JSONArray();
                    for (java.util.List<String> item : list) {
                        array.put(new JSONArray(item));
                    }
                    json.put("23", array);
                    return;
                }
                json.put("23", "JEN");
            } else {
                json.put("23", "JNOP");
            }
        } catch (Throwable unused) {
            try {
                json.put("23", "JEPE");
            } catch (Exception error3) {
                error3.printStackTrace();
            }
        }
    }

    /** 统一「开关关闭」写入（原各方法开头的 `cVar.p(xxx)` 判断）。 */
    private void writeNotOpen(JSONObject json, String key, us.c config, String switchName) {
        try {
            if (!TextUtils.isEmpty(switchName) && !config.p(switchName)) {
                json.put(key, "JNOP");
                return;
            }
            json.put(key, "JNOP");
        } catch (Exception error3) {
            error3.printStackTrace();
        }
    }

    /** ART method 注入记录（原方法 h0）：反射取 artMethod 地址并缓存。 */
    public boolean h0(String className, String methodName) {
        if (!TextUtils.isEmpty(className) && !TextUtils.isEmpty(methodName)
                && Build.VERSION.SDK_INT >= 26) {
            try {
                Class<?> cls = Class.forName(className);
                Field artMethod = s.a().getDeclaredField("artMethod");
                artMethod.setAccessible(true);
                for (Method method : cls.getDeclaredMethods()) {
                    if (method.getName().equals(methodName)) {
                        cacheArtMethod(method, (Long) artMethod.get(method));
                    }
                }
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /** 扫描类中所有 @Bridge.JDG 注解方法（原方法 i0）。 */
    public boolean index0(Class<?> cls) {
        if (cls != null && Build.VERSION.SDK_INT >= 26) {
            try {
                Field artMethod = s.a().getDeclaredField("artMethod");
                artMethod.setAccessible(true);
                for (Method method : cls.getDeclaredMethods()) {
                    for (java.lang.annotation.Annotation annotation : method.getAnnotations()) {
                        if (annotation instanceof com.jd.security.jdguard.core.Bridge.JDG) {
                            cacheArtMethod(method, (Long) artMethod.get(method));
                            break;
                        }
                    }
                }
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /** 按方法名注入记录（原方法 j0）。 */
    public boolean value0(Class<?> cls, String methodName, Class<?>... params) {
        if (cls != null && !TextUtils.isEmpty(methodName) && Build.VERSION.SDK_INT >= 26) {
            try {
                Field artMethod = s.a().getDeclaredField("artMethod");
                artMethod.setAccessible(true);
                for (Method method : cls.getDeclaredMethods()) {
                    if (method.getName().equals(methodName)) {
                        cacheArtMethod(method, (Long) artMethod.get(method));
                        return true;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /** 缓存 artMethod 地址（原方法 f0）。 */
    private void cacheArtMethod(Method method, Long address) {
        if (method != null && address != null) {
            this.artMethodCache.put(method, String.valueOf(address.longValue()));
        }
    }

    /** 引擎回调（原方法 A）：失败/成功后按需重算。 */
    @Override
    protected void getEngine(int code, String message, long timestamp) {
        super.A(code, message, timestamp);
        if (code == 1) {
            notifyState(1);
        }
        try {
            boolean crs = false;
            if (this.field74202 != null) {
                qs.i iVar = this.field74202.field74207;
                crs = (iVar instanceof us.c) && ((us.c) iVar).s("crs", false);
            }
            if (this.umtReporter != null) {
                if (this.umtReporter.b()) {
                    vs.a.b request = new vs.a.b();
                    request.a(vs.a.f.b("0", "__RECALC__"));
                    run(code, message, true, request);
                    return;
                } else if (crs) {
                    return;
                }
            } else if (crs) {
                return;
            }
            run(code, message, false, null);
        } catch (Throwable unused) {
        }
    }

    /** 序列化（原方法 D）。 */
    @Override
    protected String getValueByObject(Object obj) {
        return obj != null ? obj.toString() : null;
    }

    /** 初始对象（原方法 E）。 */
    @Override
    protected Object getValue() {
        return new JSONObject();
    }

    // ==================== 原方法名兼容层（第 3 期补全：24 维度方法别名） ====================

    /** 维度 0（原方法 K）。 */
    private void get0(Context context, us.c config, qs.a deviceInfo, JSONObject json) {
        checkBuild(context, config, deviceInfo, json);
    }

    /** 维度 1（原方法 n0）。 */
    private void n0(Context context, us.c config, qs.a deviceInfo, JSONObject json) {
        checkSecureKeyboard(context, config, deviceInfo, json);
    }

    /** 维度 2（原方法 Z）。 */
    private void get2(Context context, us.c config, qs.a deviceInfo, JSONObject json) {
        checkLocation(context, config, deviceInfo, json);
    }

    /** 维度 3（原方法 Y）。 */
    private void get3(Context context, us.c config, qs.a deviceInfo, JSONObject json) {
        checkIp(context, config, deviceInfo, json);
    }

    /** 维度 4（原方法 O）。 */
    private void get4(Context context, us.c config, qs.a deviceInfo, JSONObject json) {
        checkDm(context, config, deviceInfo, json);
    }

    /** 维度 5（原方法 t0）。 */
    private void t0(Context context, us.c config, qs.a deviceInfo, JSONObject json) {
        checkUsb(context, config, deviceInfo, json);
    }

    /** 维度 6（原方法 u0）。 */
    private void u0(Context context, us.c config, qs.a deviceInfo, JSONObject json) {
        checkVpn(context, config, deviceInfo, json);
    }

    /** 维度 7（原方法 e0）。 */
    private void error0(Context context, us.c config, qs.a deviceInfo, JSONObject json) {
        checkProxy(context, config, deviceInfo, json);
    }

    /** 维度 8（原方法 J）。 */
    private void get8(Context context, us.c config, qs.a deviceInfo, JSONObject json) {
        checkApi(context, config, deviceInfo, json);
    }

    /** 维度 9（原方法 v0）。 */
    private void v0(Context context, us.c config, qs.a deviceInfo, JSONObject json) {
        checkXp(context, config, deviceInfo, json);
    }

    /** 维度 10（原方法 k0）。 */
    private void k0(Context context, us.c config, qs.a deviceInfo, JSONObject json) {
        checkRoot(context, config, deviceInfo, json);
    }

    /** 维度 11（原方法 N）。 */
    private void get11(Context context, us.c config, qs.a deviceInfo, JSONObject json) {
        checkDebug(context, config, deviceInfo, json);
    }

    /** 维度 12（原方法 T）。 */
    private void get12(Context context, us.c config, qs.a deviceInfo, JSONObject json) {
        checkEnvironment(context, config, deviceInfo, json);
    }

    /** 维度 13（原方法 Q）。 */
    private void get13(Context context, us.c config, qs.a deviceInfo, JSONObject json) {
        checkEmulator(context, config, deviceInfo, json);
    }

    /** 维度 14（原方法 g0）。 */
    private void g0(Context context, us.c config, qs.a deviceInfo, JSONObject json) {
        checkQk(context, config, deviceInfo, json);
    }

    /** 维度 15（原方法 m0）。 */
    private void m0(Context context, us.c config, qs.a deviceInfo, JSONObject json) {
        checkShua(context, config, deviceInfo, json);
    }

    /** 维度 16（原方法 q0）。 */
    private void q0(Context context, us.c config, qs.a deviceInfo, JSONObject json) {
        checkMultiOpen(context, config, deviceInfo, json);
    }

    /** 维度 17（原方法 S）。 */
    private void get17(Context context, us.c config, qs.a deviceInfo, JSONObject json) {
        checkFile(context, config, deviceInfo, json);
    }

    /** 维度 18（原方法 P）。 */
    private void get18(Context context, us.c config, qs.a deviceInfo, JSONObject json) {
        checkDid(context, config, deviceInfo, json);
    }

    /** 维度 19（原方法 R）。 */
    private void get19(Context context, us.c config, qs.a deviceInfo, JSONObject json) {
        checkExe(context, config, deviceInfo, json);
    }

    /** 维度 20（原方法 U）。 */
    private void get20(Context context, us.c config, qs.a deviceInfo, JSONObject json) {
        checkAntiCheat(context, config, deviceInfo, json);
    }

    /** 维度 21（原方法 l0）。 */
    private void l0(Context context, us.c config, qs.a deviceInfo, JSONObject json) {
        checkRootPath(context, config, deviceInfo, json);
    }

    /** 维度 22（原方法 o0）。 */
    private void o0(Context context, us.c config, qs.a deviceInfo, JSONObject json) {
        checkOther22(context, config, deviceInfo, json);
    }

    /** 维度 23（原方法 p0）。 */
    private void p0(Context context, us.c config, qs.a deviceInfo, JSONObject json) {
        checkOther23(context, config, deviceInfo, json);
    }

    /**
     * 维度分派（原方法 y 的 24 维度执行核心）：
     * SCAN_ORDER = 0,14,1,15,2,9,8,3,5,4,6,7,13,12,10,11,16,17,18,22,19,20,21,23
     */
    private void runDimension(String key, Context context, us.c config,
                              qs.a deviceInfo, JSONObject json) {
        switch (key) {
            case "0": get0(context, config, deviceInfo, json); break;
            case "1": n0(context, config, deviceInfo, json); break;
            case "2": get2(context, config, deviceInfo, json); break;
            case "3": get3(context, config, deviceInfo, json); break;
            case "4": get4(context, config, deviceInfo, json); break;
            case "5": t0(context, config, deviceInfo, json); break;
            case "6": u0(context, config, deviceInfo, json); break;
            case "7": error0(context, config, deviceInfo, json); break;
            case "8": get8(context, config, deviceInfo, json); break;
            case "9": v0(context, config, deviceInfo, json); break;
            case "10": k0(context, config, deviceInfo, json); break;
            case "11": get11(context, config, deviceInfo, json); break;
            case "12": get12(context, config, deviceInfo, json); break;
            case "13": get13(context, config, deviceInfo, json); break;
            case "14": g0(context, config, deviceInfo, json); break;
            case "15": m0(context, config, deviceInfo, json); break;
            case "16": q0(context, config, deviceInfo, json); break;
            case "17": get17(context, config, deviceInfo, json); break;
            case "18": get18(context, config, deviceInfo, json); break;
            case "19": get19(context, config, deviceInfo, json); break;
            case "20": get20(context, config, deviceInfo, json); break;
            case "21": l0(context, config, deviceInfo, json); break;
            case "22": o0(context, config, deviceInfo, json); break;
            case "23": p0(context, config, deviceInfo, json); break;
            default:
        }
    }
}
