package com.jd.security.jdguard.engine;

import android.text.TextUtils;
import com.jd.security.ccc.CcManager;
import com.jd.security.jdguard.core.Bridge;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/**
 * JDG EVA 回调桥（原混淆类 {@code os.c}，348 行，extends {@code ps.c}）。
 *
 * <p>JDG 与 native（libjdg）之间的 Java 侧回调/加密桥：
 * <ul>
 *   <li>生命周期：{@link #getINIT4()}（init 调度）、{@link #getINIT5()}（init 开始）、{@link #getINIT6(long)}（init 完成回调）；</li>
 *   <li>JNI 调用：`Bridge.entry(code, args)`：
 *     <ul>
 *       <li>101：签名/请求加密（7 参数 + 可选 TEE 结果）；</li>
 *       <li>103：native 初始化（"0" 开始 / "1" 完成）；</li>
 *       <li>104：加解密（bytes + type + key）；</li>
 *       <li>106：第二类加密（type + bytes + timestamp）；</li>
 *     </ul>
 *   </li>
 *   <li>TEE 增强：CC 命令 **131328**（b8 签名）、**131584**（触摸特征）；</li>
 *   <li>事件回调：`ts.b.d.STATIC`/`ENV` → {@link #G}/{@link #I} → h 接口；</li>
 *   <li>延迟：`os.a.J("evaDelay")` 秒（默认 3）；</li>
 *   <li>请求体解密：{@link #decrypt(byte[])} 返回解密串，失败返回错误码。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 field64506…field64509、内部类 a/b、方法 A~z 已语义化。

 * <p><b>版本说明</b>：本文件为第 241 号早期语义化版本（原类 os.c），
 * 最新/完整版见 {@code readable/os/JdGuardSigner.java}（#403）。
 */
public class EvaCallbackBridge extends ps.c {

    /** 单例（原 field64506）。 */
    private static volatile EvaCallbackBridge instance;

    /** 回调接口（原 field64507）。 */
    private qs.h callback;

    /** init 开始时间（原 field64508）。 */
    private long initStartTime;

    /** 事件回调（原 field64509）。 */
    private qs.c eventCallback;

    /** 事件回调实现（原内部类 a）：STATIC/ENV 完成 → h 回调。 */
    class EventCallbackImpl implements qs.c {
        @Override
        public void getAByD(ts.b.d event, long duration) {
            if (event == ts.b.d.STATIC) {
                EvaCallbackBridge.this.I(-6102, duration);
            }
        }

        @Override
        public void getINIT4(ts.b.d event, long duration, boolean success) {
            if (event == ts.b.d.STATIC) {
                EvaCallbackBridge.this.I(success ? 0 : -6101, duration);
            } else if (event == ts.b.d.ENV) {
                EvaCallbackBridge.this.G(success ? 0 : -6101, duration);
            }
        }
    }

    private EvaCallbackBridge(gs.b bridge) {
        super(bridge);
        this.eventCallback = new EventCallbackImpl();
    }

    /** 提取 functionId（原方法 getFUNCTIONID(String)）。 */
    private String getFUNCTIONID(String url) {
        if (TextUtils.isEmpty(url) || !url.contains("functionId=")) {
            return null;
        }
        int start = url.indexOf("functionId=") + 11;
        int end = url.indexOf("&", start);
        return end == -1 ? url.substring(start) : url.substring(start, end);
    }

    /** 单例（原方法 getInstance(gs.b)）。 */
    public static EvaCallbackBridge getInstance(gs.b bridge) {
        if (instance == null) {
            synchronized (EvaCallbackBridge.class) {
                if (instance == null) {
                    instance = new EvaCallbackBridge(bridge);
                }
            }
        }
        return instance;
    }

    /** init 调度（原方法 E）：JDG 引擎启动 + 子任务周期 + 事件任务。 */
    private void getINIT() {
        if (g().j() != null) {
            g().j().onStart();
        }
        EvaEngineContext engine = EvaEngineContext.getInstance();
        engine.m();
        ys.c.d().e();
        engine.p(EvaEngineContext.getThread());
        ts.b.e().b(this.field66338).d(g().e()).j(l()).c(getDFPEID())
                .i(this.eventCallback).f();
        if (!EvaEngineContext.switchState()) {
            is.d.a();
        }
        if (g().j() != null) {
            g().j().onEnd();
        }
    }

    /** ENV 事件回调（原方法 G）。 */
    private void getENVEvent(int code, long duration) {
        qs.h handler = C();
        if (handler != null) {
            handler.a(code, duration);
        }
    }

    /** init 失败回调（原方法 H）。 */
    private void getINIT2(int code, long duration) {
        qs.h handler = C();
        if (handler != null) {
            handler.b(code, duration);
        }
    }

    /** STATIC 事件回调（原方法 I）。 */
    private void getSTATICEvent(int code, long duration) {
        qs.h handler = C();
        if (handler != null) {
            handler.d(code, duration);
        }
    }

    /** TEE 签名增强（原方法 J）：CC 命令 131328 → b8。 */
    private String getTEE(String body) {
        try {
            if (!EvaEngineContext.value0() || !CcManager.isSupported(EvaEngineContext.getContext())
                    || !CcManager.isInitSuccess()) {
                return body;
            }
            JSONObject json = new JSONObject(body);
            String result = CcManager.invoke(131328,
                    (json.optString("b5") + json.optString("b6")
                            + json.optString("b7")).getBytes("UTF-8"));
            if (!result.startsWith("0x0|")) {
                return body;
            }
            json.put("b8", result);
            return json.toString();
        } catch (Throwable unused) {
            return body;
        }
    }

    /** TEE 触摸特征（原方法 N）：CC 命令 131584。 */
    private String getTEE2(byte[] body) {
        try {
            if (EvaEngineContext.d0() && CcManager.isSupported(EvaEngineContext.getContext())
                    && CcManager.isInitSuccess()) {
                String functionId = getFUNCTIONID(new String(body));
                return CcManager.invoke(131584,
                        !TextUtils.isEmpty(functionId) ? functionId.getBytes() : null);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /** 是否需要触摸（原方法 u）。 */
    private boolean is(byte[] body) {
        if (!EvaEngineContext.d0()) {
            return false;
        }
        try {
            String functionId = getFUNCTIONID(new String(body));
            return !TextUtils.isEmpty(functionId) && EvaEngineContext.a0(functionId);
        } catch (Throwable unused) {
            return false;
        }
    }

    /** 延迟秒数（原方法 z）：evaDelay 配置，默认 3。 */
    private int getCountByInt(int defaultValue) {
        String delay = EvaEngineContext.readConfig("evaDelay");
        return bt.a.l(delay) ? Integer.parseInt(delay) : defaultValue;
    }

    /** 回调接口（原方法 C）。 */
    qs.h C() {
        return this.callback;
    }

    /**
     * 请求体解密（原方法 D）：Bridge.entry(101, [body, x, w, y, O, F, TEE结果])
     * <ul>
     *   <li>未初始化 → 返回错误码字符串；</li>
     *   <li>返回 Integer → 错误码；</li>
     *   <li>返回 String → 再看是否需 TEE 签名（J）。</li>
     * </ul>
     */
    public String decrypt(byte[] body) {
        if (body == null) {
            return null;
        }
        if (!o()) {
            return this.field66343;
        }
        Object[] args = new Object[7];
        args[0] = body;
        args[1] = getConfig2();
        args[2] = getDFPEID();
        args[3] = getSDKVersion();
        args[4] = getConfig();
        args[5] = getEventID();
        if (is(body)) {
            String tee = getTEE2(body);
            if (!TextUtils.isEmpty(tee)) {
                args[6] = tee;
            }
        }
        Object[] result = Bridge.entry(101, args);
        if (result == null) {
            return null;
        }
        Object first = result[0];
        if (!(first instanceof Integer)) {
            return getTEE((String) first);
        }
        return result[0] + "";
    }

    /** 事件 ID（原方法 F）：ts.b.e().h()。 */
    public String getEventID() {
        return ts.b.e().h();
    }

    /** 记录 init 开始（原方法 K）。 */
    public void getINIT3(long timestamp) {
        if (this.field66349 == 0) {
            this.field66349 = timestamp;
        }
    }

    /** 设置回调（原方法 L）。 */
    public void performByH(qs.h handler) {
        this.callback = handler;
    }

    /** 第二类加密（原方法 M）：Bridge.entry(106)。 */
    String M(byte[] data, long timestamp, int type) {
        if (data == null || !o()) {
            return null;
        }
        Object[] result = Bridge.entry(106,
                new Object[]{type + "", data, Long.valueOf(timestamp)});
        if (result == null) {
            return null;
        }
        Object first = result[0];
        if (!(first instanceof Integer)) {
            return (String) first;
        }
        return result[0] + "";
    }

    /** 配置签名（原方法 O）：ts.c.f().e()。 */
    public String getConfig() {
        return ts.c.f().e();
    }

    /** init 调度（原方法 b）：真机 → 延迟 evaDelay 秒执行 E；否则直接引擎周期。 */
    @Override
    protected void getINIT4() {
        if (bt.e.e(this.field66338)) {
            l().schedule(new Runnable() {
                @Override
                public void run() {
                    getINIT();
                }
            }, getCountByInt(3), TimeUnit.SECONDS);
        } else {
            EvaEngineContext engine = EvaEngineContext.getInstance();
            engine.m();
            engine.p(EvaEngineContext.getThread());
        }
        getINIT2(0, System.currentTimeMillis() - this.initStartTime);
    }

    /** init 开始（原方法 c）：Bridge.entry(103, ["0"])。 */
    @Override
    protected void getINIT5() {
        Bridge.entry(103, new Object[]{"0"});
        this.initStartTime = System.currentTimeMillis();
    }

    /** init 完成（原方法 d）：Bridge.entry(103, ["1", ts])，非 0 → 失败上报。 */
    @Override
    protected boolean getINIT6(long timestamp) {
        Object[] result = Bridge.entry(103, new Object[]{"1", Long.valueOf(timestamp)});
        if (result == null) {
            return false;
        }
        int code = ((Integer) result[0]).intValue();
        if (code == 0) {
            return true;
        }
        getINIT2(code, System.currentTimeMillis() - this.initStartTime);
        this.field66343 = code + "";
        bt.b.f(new RuntimeException("JDGuard native init failed: errno " + code));
        return false;
    }

    /** 加解密（原方法 v）：Bridge.entry(104, [bytes, type, key])。 */
    public byte[] decrypt2(byte[] data, int type, String key) throws Exception {
        if (data == null) {
            return null;
        }
        if (!o()) {
            throw new Exception("JDGuard not init, call JDGuard.init first.");
        }
        Object[] result = Bridge.entry(104,
                new Object[]{data, Integer.valueOf(type), key});
        if (result == null) {
            throw new Exception("JDGuard crypto internal error.");
        }
        Object first = result[0];
        return first instanceof byte[] ? (byte[]) first : null;
    }

    /** dfp eid（原方法 w）：os.a.G()。 */
    public String getDFPEID() {
        String eid = EvaEngineContext.getDFPEID();
        return TextUtils.isEmpty(eid) ? "" : eid;
    }

    /** 配置签名（原方法 x）：ts.b.e().k()，空 → -6101 事件。 */
    public String getConfig2() {
        long start = System.currentTimeMillis();
        String sign = ts.b.e().k();
        long cost = System.currentTimeMillis() - start;
        getSTATICEvent(TextUtils.isEmpty(sign) ? -6101 : -1104, cost);
        return sign;
    }

    /** SDK 版本（原方法 y）。 */
    public String getSDKVersion() {
        return "1.0";
    }
}
