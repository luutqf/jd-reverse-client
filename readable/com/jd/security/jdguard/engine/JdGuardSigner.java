package com.jd.security.jdguard.engine;

import android.text.TextUtils;
import com.jd.security.ccc.CcManager;
import com.jd.security.jdguard.core.Bridge;
import org.json.JSONObject;
import qs.h;

/**
 * JDG 签名核心（原混淆类 {@code os.c}）。
 *
 * <p>本类负责组装 101 签名入参并调用 {@link Bridge#entry(int, Object[])}。
 * 逆向确认（NATIVE.md §10.34 / docs/READABILITY.md）：
 *
 * <pre>
 * 101 入参（7 个）：
 *   [0] canonical          —— 请求原文：POST &lt;path&gt; &lt;body SHA-256 hex&gt;=&amp;&lt;query&gt;
 *   [1] deviceFingerprint() —— 设备指纹（~400 字符，含 ROM/屏幕/时区）
 *   [2] eid()              —— eidA…（JD 设备 ID）
 *   [3] protocolVersion()  —— 固定 "1.0"
 *   [4] sessionKey()       —— "@" + 前缀 + base64(32B 会话 key)
 *   [5] uuid()             —— 设备 UUID
 *   [6] 可选               —— 风控 CcManager 返回的附加数据（可能为 null）
 * </pre>
 *
 * <p>101 返回 {@code Object[]{String}}，其中字符串为 jdgs JSON；
 * 若返回 {@link Integer} 则表示错误码（负数，转为字符串返回）。
 *
 * <p>{@code D(byte[])} 的守卫（smali 实证）：canonical 为 null → null；
 * 未就绪（{@code ps/c.o()==false}）→ 直接返回缓存错误码 {@code ps/c.f}；
 * 入参 [6] 由 {@code u()/N()} 从 canonical 经 CcManager 计算（仅 CcManager 可用时写入）：
 * <ul>
 *   <li>{@code A(String)}：从 canonical 提取 {@code functionId=} 后的值；</li>
 *   <li>{@code u()}：functionId 非空且 {@code os.a.a0(functionId)}（CC 白名单）→ 需要 [6]；</li>
 *   <li>{@code N()}：{@code CcManager.invoke(0x20200, functionId)} 取 TEE 附加数据；</li>
 * </ul>
 * 签名完成后 {@code J()} 还会调用 {@code CcManager.invoke(0x20100, b5+b6+b7)}，
 * 返回 {@code 0x0|} 开头时向 jdgs JSON 追加可选字段 {@code b8}（NATIVE §10.84）。

 */
public class JdGuardSigner extends ps.c {

    private static volatile JdGuardSigner instance;

    /** 初始化耗时上报回调（原字段 field64507）。 */
    private h initReporter;

    /** 最近一次初始化起始时间（原字段 field64508）。 */
    private long initStartMs;

    /** 初始化结果缓存（原字段 field66343，错误码字符串）。 */
    private String initErrorCode;

    /**
     * 生成 101 签名字符串（原方法 {@code D(byte[])}）。
     *
     * @param canonical 被签名原文（POST 方法 + 路径 + body 摘要 + query）
     * @return jdgs JSON；失败返回 null 或错误码字符串
     */
    public String sign(byte[] canonical) {
        if (canonical == null) {
            return null;
        }
        if (!isReady()) {
            return this.initErrorCode;
        }
        Object[] args = new Object[7];
        args[0] = canonical;
        args[1] = deviceFingerprint();
        args[2] = eid();
        args[3] = protocolVersion();
        args[4] = sessionKey();
        args[5] = uuid();
        // 第 7 参：JD 风控 CcManager 可用时附加
        if (isRiskEnabled(canonical)) {
            String riskData = invokeCcRisk(canonical);
            if (!TextUtils.isEmpty(riskData)) {
                args[6] = riskData;
            }
        }
        Object[] result = Bridge.entry(101, args);
        if (result == null) {
            return null;
        }
        Object first = result[0];
        if (!(first instanceof Integer)) {
            return attachB8IfSupported((String) first);
        }
        return result[0] + "";
    }

    /**
     * 若 CcManager 可用，追加 b8 字段（原方法 {@code J(String)}）。
     *
     * <p>b8 = CcManager.invoke(131328, (b5+b6+b7).getBytes())，
     * 是「风险 SDK 对摘要值再做一次处理」的结果；不影响 b4。
     */
    private String attachB8IfSupported(String jdgsJson) {
        try {
            if (!isCcManagerReady()) {
                return jdgsJson;
            }
            JSONObject json = new JSONObject(jdgsJson);
            String b8 = CcManager.invoke(131328,
                    (json.optString("b5") + json.optString("b6") + json.optString("b7")).getBytes("UTF-8"));
            if (!b8.startsWith("0x0|")) {
                return jdgsJson;
            }
            json.put("b8", b8);
            return json.toString();
        } catch (Throwable unused) {
            return jdgsJson;
        }
    }

    /** 104 加密接口：byte[] → byte[]（原方法 {@code v(byte[], int, String)}）。 */
    public byte[] encrypt(byte[] data, int mode, String extra) throws Exception {
        if (data == null) {
            return null;
        }
        if (!isReady()) {
            throw new Exception("JDGuard not init, call JDGuard.init first.");
        }
        Object[] result = Bridge.entry(104, new Object[]{data, Integer.valueOf(mode), extra});
        if (result == null) {
            throw new Exception("JDGuard crypto internal error.");
        }
        Object first = result[0];
        return first instanceof byte[] ? (byte[]) first : null;
    }

    /**
     * 设备指纹（原方法 {@code x()}，来自 {@code ts.b.e().k()}）。
     *
     * <p>实测（NATIVE §10.77）：初始化完成前该值为占位串
     * {@code "-§§-§§-§§-§§-§§-§§-§§-§§"}（8 段 `-`）；为空时上报错误码 -6101
     * （{@code -0x17d5}）并返回占位串。
     */
    public String deviceFingerprint() {
        long start = System.currentTimeMillis();
        String fingerprint = ts.b.e().k();
        if (TextUtils.isEmpty(fingerprint)) {
            reportInitTiming(-6101, System.currentTimeMillis() - start);
        } else {
            reportInitTiming(-1104, System.currentTimeMillis() - start);
        }
        return fingerprint;
    }

    /**
     * eid（原方法 {@code w()}，来自 {@code os.a.G()}）。
     *
     * <p>空值归一化为空串 {@code ""}（不是 null）。
     */
    public String eid() {
        String value = os.a.G();
        return TextUtils.isEmpty(value) ? "" : value;
    }

    /** 协议版本，固定 "1.0"（原方法 {@code y()}）。 */
    public String protocolVersion() {
        return "1.0";
    }

    /**
     * 32B 会话 key 的 {@code "@…base64"} 形式（原方法 {@code O()}，来自 {@code ts.c.f().e()}）。
     *
     * <p>与 jdgs payload 的 e5 字段同源工艺（{@code "@"+前缀+base64(32B)}）。
     */
    public String sessionKey() {
        return ts.c.f().e();
    }

    /** 设备 UUID（原方法 {@code F()}，来自 ts.b.e().h()）。 */
    public String uuid() {
        return ts.b.e().h();
    }

    /** 103 初始化（原方法 {@code get103Init()}）。 */
    @Override
    protected void get103Init() {
        Bridge.entry(103, new Object[]{"0"});
        this.initStartMs = System.currentTimeMillis();
    }

    /** 103 带超时初始化（原方法 {@code get103Init2(long)}）。 */
    @Override
    protected boolean get103Init2(long timeoutMs) {
        Object[] result = Bridge.entry(103, new Object[]{"1", Long.valueOf(timeoutMs)});
        if (result == null) {
            return false;
        }
        int code = ((Integer) result[0]).intValue();
        if (code == 0) {
            return true;
        }
        reportInitTiming(code, System.currentTimeMillis() - this.initStartMs);
        this.initErrorCode = code + "";
        bt.b.f(new RuntimeException("JDGuard native init failed: errno " + code));
        return false;
    }

    // ---- 以下为风控/上报辅助方法，实现见原 os.c ----

    private boolean isReady() {
        return o();
    }

    private boolean isCcManagerReady() {
        return os.a.value0() && CcManager.isSupported(os.a.E()) && CcManager.isInitSuccess();
    }

    private boolean isRiskEnabled(byte[] canonical) {
        if (!os.a.d0()) {
            return false;
        }
        try {
            String text = A(new String(canonical));
            return !TextUtils.isEmpty(text) && os.a.a0(text);
        } catch (Throwable unused) {
            return false;
        }
    }

    private String invokeCcRisk(byte[] canonical) {
        try {
            if (os.a.d0() && CcManager.isSupported(os.a.E()) && CcManager.isInitSuccess()) {
                String text = A(new String(canonical));
                return CcManager.invoke(131584, !TextUtils.isEmpty(text) ? text.getBytes() : null);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private void reportInitTiming(int code, long elapsedMs) {
        try {
            h reporter = C();
            if (reporter != null) {
                reporter.b(code, elapsedMs);
            }
        } catch (Throwable unused) {
        }
    }

    h C() {
        return this.initReporter;
    }

    // ==================== 第 3 期补全（原文件 84–348 行剩余方法） ====================

    /** 从请求串提取 functionId（原私有方法 A）。 */
    private static String extractFunctionId(String request) {
        if (android.text.TextUtils.isEmpty(request) || !request.contains("functionId=")) {
            return null;
        }
        int start = request.indexOf("functionId=") + 11;
        int end = request.indexOf("&", start);
        return end == -1 ? request.substring(start) : request.substring(start, end);
    }

    /**
     * 初始化时序（原方法 E，内部 post 到调度线程）：
     * <pre>
     * ① onStart 回调
     * ② os.a.H() 上下文 → m() 初始化
     * ③ ys.c.d().e()（扫描器注册）
     * ④ os.a.p(线程池)
     * ⑤ ts.b.e() 设备信息任务链（b/d/j/c/i/f）
     * ⑥ !os.a.w() → d.a()（动态配置启动）
     * ⑦ onEnd 回调
     * </pre>
     */
    private void runInitSequence() {
        try {
            gs.b.c callback = g().j();
            if (callback != null) {
                callback.onStart();
            }
            os.EvaEngineContext ctx = os.EvaEngineContext.getInstance();
            ctx.m();
            ys.SvrtkManager.getInstance().init();
            ctx.p(os.EvaEngineContext.getThread());
            ts.JdGuardDeviceInfoManager.getE().b(this.field66338).d(g().e())
                    .j(l()).c(w()).i(this.field64509).f();
            if (!os.EvaEngineContext.switchState()) {
                is.DynamicConfigLauncher.startConfig();
            }
            if (callback != null) {
                callback.onEnd();
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JDGuardSigner", error2);
        }
    }

    /** 初始化成功回调（原私有方法 G）。 */
    private void reportInitSuccess(int code, long elapsedMs) {
        h reporter = getReporter();
        if (reporter != null) {
            reporter.a(code, elapsedMs);
        }
    }

    /** 初始化失败回调（原私有方法 H）。 */
    private void reportInitFailure(int code, long elapsedMs) {
        h reporter = getReporter();
        if (reporter != null) {
            reporter.b(code, elapsedMs);
        }
    }

    /** 签名耗时回调（原私有方法 I）。 */
    private void reportSignTiming(int code, long elapsedMs) {
        h reporter = getReporter();
        if (reporter != null) {
            reporter.d(code, elapsedMs);
        }
    }

    /** 取回调（原方法 C）。 */
    h getReporter() {
        return this.initReporter;
    }

    /**
     * TEE 签名 b8（原私有方法 J，CC 131328）：
     * <pre>
     * os.a.j0() && CcManager 支持/初始化 → invoke(131328, (b5+b6+b7) bytes)
     * 结果 "0x0|..." → json.put("b8", result)
     * </pre>
     */
    private String signB8WithTee(String jdgsJson) {
        try {
            if (!os.EvaEngineContext.value0()
                    || !com.jd.security.ccc.CcManager.isSupported(
                    os.EvaEngineContext.getContext())
                    || !com.jd.security.ccc.CcManager.isInitSuccess()) {
                return jdgsJson;
            }
            org.json.JSONObject json = new org.json.JSONObject(jdgsJson);
            String data = json.optString("b5") + json.optString("b6")
                    + json.optString("b7");
            String result = com.jd.security.ccc.CcManager.invoke(131328,
                    data.getBytes("UTF-8"));
            if (!result.startsWith("0x0|")) {
                return jdgsJson;
            }
            json.put("b8", result);
            return json.toString();
        } catch (Throwable unused) {
            return jdgsJson;
        }
    }

    /**
     * TEE 触摸特征（原私有方法 N，CC 131584）：
     * 从请求串提取 functionId → CcManager.invoke(131584, functionId bytes)
     */
    private String touchFeatureWithTee(byte[] canonical) {
        try {
            if (os.EvaEngineContext.d0()
                    && com.jd.security.ccc.CcManager.isSupported(
                    os.EvaEngineContext.getContext())
                    && com.jd.security.ccc.CcManager.isInitSuccess()) {
                String functionId = extractFunctionId(new String(canonical));
                return com.jd.security.ccc.CcManager.invoke(131584,
                        android.text.TextUtils.isEmpty(functionId)
                                ? null : functionId.getBytes());
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /** 风险函数校验（原私有方法 u）：os.a.a0(functionId)。 */
    private boolean isRiskFunction(byte[] canonical) {
        if (!os.EvaEngineContext.d0()) {
            return false;
        }
        try {
            String functionId = extractFunctionId(new String(canonical));
            return !android.text.TextUtils.isEmpty(functionId)
                    && os.EvaEngineContext.a0(functionId);
        } catch (Throwable unused) {
            return false;
        }
    }

    /** EVA 延迟（原私有方法 z）：evaDelay 配置秒数，默认 3。 */
    private static int evaDelay(int defaultValue) {
        String delay = os.EvaEngineContext.readConfig("evaDelay");
        return bt.a.l(delay) ? Integer.parseInt(delay) : defaultValue;
    }

    /** 初始化等待（原方法 b，extends ps.c）：延迟 z(3) 秒执行初始化。 */
    @Override
    protected void init() {
        if (com.jd.stat.security.BypassLaunchConfig.load(this.field66338)) {
            l().schedule(new Runnable() {
                @Override
                public void run() {
                    runInitSequence();
                }
            }, evaDelay(3), java.util.concurrent.TimeUnit.SECONDS);
        } else {
            os.EvaEngineContext ctx = os.EvaEngineContext.getInstance();
            ctx.m();
            ctx.p(os.EvaEngineContext.getThread());
        }
        reportInitFailure(0, System.currentTimeMillis() - this.initStartMs);
    }

    

    

    /** 设备信息串（原方法 F）：ts.b.e().h()。 */
    public String deviceInfo() {
        return ts.JdGuardDeviceInfoManager.getE().h();
    }

    /** 记录初始化耗时起点（原方法 K）。 */
    public void init2(long startMs) {
        if (this.field66349 == 0) {
            this.field66349 = startMs;
        }
    }

    /** 注入耗时回调（原方法 L）。 */
    public void performByH(h reporter) {
        this.initReporter = reporter;
    }

    /** Bridge 106 调用（原方法 M）：CC/TEE 命令。 */
    String callBridge106(byte[] data, long timestamp, int mode) {
        if (data == null || !isReady()) {
            return null;
        }
        Object[] result = com.jd.security.jdguard.core.Bridge.entry(106,
                new Object[]{mode + "", data, Long.valueOf(timestamp)});
        if (result == null) {
            return null;
        }
        Object first = result[0];
        if (!(first instanceof Integer)) {
            return (String) first;
        }
        return result[0] + "";
    }

    /** UUID（原方法 O）：ts.c.f().e()。 */
    public String uuidValue() {
        return ts.UmidManager.getF().e();
    }

    /** 签名请求参数（原方法 w）：os.a.G()。 */
    public String signParam() {
        String value = os.EvaEngineContext.getDFPEID();
        return android.text.TextUtils.isEmpty(value) ? "" : value;
    }

    /** 签名会话 key（原方法 x，含耗时上报）。 */
    public String sessionKeySign() {
        long start = System.currentTimeMillis();
        String key = ts.JdGuardDeviceInfoManager.getE().k();
        long elapsed = System.currentTimeMillis() - start;
        if (android.text.TextUtils.isEmpty(key)) {
            reportSignTiming(-6101, elapsed);
        } else {
            reportSignTiming(-1104, elapsed);
        }
        return key;
    }

    /** 协议版本（原方法 y）。 */
    public String protocolVersionY() {
        return "1.0";
    }
}
