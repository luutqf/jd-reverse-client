package com.jd.security.jdguard.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * JDG 初始化与门面（原混淆类 {@code gs.a}，207 行）。
 *
 * <p>JDG SDK 的静态入口：
 * <ul>
 *   <li>{@link #init(Context)}：初始化上下文（setContext）；</li>
 *   <li>{@link #initSDK(JdGuardConfig)}：初始化 SDK（加载 libjdg + 创建 {@link os.EvaCallbackBridge}）；</li>
 *   <li>{@link #getSDK()}：自检（libjdg 是否加载 + 是否已初始化）；</li>
 *   <li>{@link #get()}：取回调桥（禁用时返回 null）；</li>
 *   <li>{@link #getConfig()}：取配置；{@link #get2()}：取任务调度器（ts.a.C()）；</li>
 *   <li>{@link #getSignature(byte[])}：签名（Bridge command 104/0）；</li>
 *   <li>{@link #getPage(String,Activity)} / {@link #getPage2(String,Activity,Application)}：页面追踪；</li>
 *   <li>{@link #performByActivity(Activity,MotionEvent)}：触摸采样（交由 zs.f0）。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 field55967…field55973、方法 a~n 已语义化。
 */
public class JdGuardInitializer {

    /** 回调桥（原 field55968）。 */
    private static volatile os.EvaCallbackBridge callbackBridge;

    /** 回调接口（原 field55969）。 */
    private static qs.h callback;

    /** SDK 上下文/applicationId（原 field55971）。 */
    public static String appId;

    /** 是否禁用（原 field55970）。 */
    public static AtomicBoolean disabled = new AtomicBoolean(false);

    /** 是否已初始化（原 field55972）。 */
    public static volatile boolean initialized = false;

    /** 初始化锁（原 field55973）。 */
    private static final Object lock = new Object();

    /** libjdg 是否加载成功（原 field55967）。 */
    private static boolean libraryLoaded = loadLibrary();

    /** 初始化上下文（原方法 init(Context)）。 */
    public static void init(Context context) {
        if (initialized) {
            return;
        }
        synchronized (lock) {
            if (!initialized) {
                appId = ps.c.q(context);
                initialized = true;
            }
        }
    }

    /** 签名（原方法 getSignature(byte[])）：Bridge 104 / type 0 / key "0"。 */
    public static byte[] getSignature(byte[] data) throws Exception {
        if (getConfig() == null || getConfig().l()) {
            throw new Exception("JDGuard is disabled");
        }
        return callbackBridge.v(data, 0, "0");
    }

    /** 取回调桥（禁用时 null）（原方法 get()）。 */
    public static os.EvaCallbackBridge get() {
        if (disabled.get()) {
            return null;
        }
        return callbackBridge;
    }

    /** 取 appId（原方法 getAPPID(Context)）。 */
    public static String getAPPID(Context context) {
        init(context);
        return appId;
    }

    /** 取配置（原方法 getConfig()）。 */
    public static JdGuardConfig getConfig() {
        if (get() == null) {
            return null;
        }
        return get().g();
    }

    /** 取任务调度器（原方法 get2()）：os.a.c0() 开启 → ts.a.C()。 */
    public static qs.b get2() throws Exception {
        if (getConfig() == null) {
            throw new Exception("JDGuard not init, call JDGuard.init first.");
        }
        if (getConfig().l()) {
            throw new Exception("JDGuard is disabled");
        }
        if (os.EvaEngineContext.c0()) {
            return ts.a.C();
        }
        throw new Exception("JDGuard not init, call JDGuard.init first.");
    }

    /** 触摸采样（原方法 g）。 */
    public static void performByActivity(Activity activity, MotionEvent event) {
        zs.TouchEventSampler.getEvent(activity, event);
    }

    /** 初始化 SDK（原方法 initSDK(JdGuardConfig)）。 */
    public static void initSDK(JdGuardConfig config) {
        long start = System.currentTimeMillis();
        if (config == null || !getConfig2(config) || callbackBridge != null) {
            return;
        }
        synchronized (JdGuardInitializer.class) {
            if (callbackBridge == null) {
                performByJdGuardConfig(config, start);
                callbackBridge.m(start);
                if (callback != null) {
                    callback.b(-1103, System.currentTimeMillis() - start);
                }
            }
        }
    }

    /** 加载 libjdg（原方法 i）。 */
    private static boolean loadLibrary() {
        try {
            System.loadLibrary("jdg".toLowerCase(Locale.getDefault()));
            return true;
        } catch (Throwable error2) {
            bt.b.f(error2);
            return false;
        }
    }

    /** 配置校验（原方法 j）：禁用/隐私未同意 → false。 */
    private static boolean getConfig2(JdGuardConfig config) {
        if (!config.l()) {
            disabled.set(false);
            if (config.m()) {
                return bt.e.e(config.f());
            }
            return true;
        }
        disabled.set(true);
        if (config.e() != null) {
            HashMap<String, String> map = new HashMap<>();
            map.put("r", "-1");
            map.put("s", "0");
            map.put("t", "0");
            config.e().onSendStreamData(map, ss.a.init.name(),
                    com.jingdong.common.guard.JDGuardHelper.TAG, 2);
        }
        return false;
    }

    /** 创建回调桥（原方法 k）。 */
    private static void performByJdGuardConfig(JdGuardConfig config, long start) {
        callback = new ss.g();
        callbackBridge = os.EvaCallbackBridge.getInstance(config);
        callbackBridge.L(callback);
        callbackBridge.K(start);
    }

    /** 页面追踪（原方法 l）：无桥 → zs.r0.s / 有桥 → zs.r0.p。 */
    public static void getPage(String pageId, Activity activity) {
        if (disabled.get() || TextUtils.isEmpty(pageId)) {
            return;
        }
        if (getConfig() == null) {
            zs.r0.s(pageId);
        } else {
            zs.r0.p(pageId, activity);
        }
    }

    /** 页面追踪（带 Application）（原方法 m）。 */
    public static void getPage2(String pageId, Activity activity, Application application) {
        if (disabled.get() || TextUtils.isEmpty(pageId)) {
            return;
        }
        if (getConfig() == null) {
            zs.r0.s(pageId);
        } else {
            zs.r0.q(pageId, activity, application);
        }
    }

    /** SDK 自检（原方法 n）：lib 未加载或未初始化 → false + 上报异常。 */
    public static boolean getSDK() {
        RuntimeException error;
        if (!libraryLoaded) {
            libraryLoaded = loadLibrary();
            if (!libraryLoaded) {
                error = new RuntimeException("JDGuard not init, load library failed.");
                bt.b.f(error);
                return false;
            }
        }
        if (callbackBridge == null) {
            return true;
        }
        error = new RuntimeException("JDGuard not init, call JDGuard.init first.");
        bt.b.f(error);
        return false;
    }
}
