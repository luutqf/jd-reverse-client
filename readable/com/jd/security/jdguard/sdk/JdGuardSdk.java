package com.jd.security.jdguard.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import com.jingdong.common.guard.JDGuardHelper;
import com.jingdong.jdsdk.network.toolbox.HttpConstant;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import com.jd.security.jdguard.engine.EvaCallbackBridge;
import qs.h;
import com.jd.security.jdguard.stat.EvaCallbackReporter;
import zs.floatValue0;
import com.jd.security.jdguard.env.PageJumpReporter;

/**
 * JDG SDK 初始化与全局入口（原混淆类 {@code gs.a}）。
 *
 * <p>流程（逆向结论）：
 * <ol>
 *   <li>类加载时 {@link #loadLibrary()} 加载 `libjdg.so`（System.loadLibrary("jdg")）；</li>
 *   <li>{@link #initWithSettings(gs.b)} 校验开关后创建签名器 {@code os.c}
 *       （即 {@code JdGuardSigner}）并注册初始化上报器；</li>
 *   <li>{@link #signer()} 返回签名器；{@link #encrypt(byte[])} 走 104 加密；</li>
 *   <li>{@link #jsBridge()} 返回 qs.b（WebView/JS 桥）。</li>
 * </ol>
 *
 * <p>可读化说明：原字段 field55967…field55973 已按语义重命名。

 * <p><b>版本说明</b>：本文件为第 18 号早期语义化版本（原类 gs.a），
 * 最新/完整版见 {@code readable/gs/JdGuardInitializer.java}（#242）。
 */
public class JdGuardSdk {

    /** 签名器（原字段 field55968，类型 os.c）。 */
    private static volatile c signer;

    /** 初始化耗时上报器（原字段 field55969）。 */
    private static h initReporter;

    /** 场景 ID（原字段 field55971）。 */
    public static String sceneId;

    /** 是否被禁用（配置 enable=0 时置位，原字段 field55970）。 */
    public static AtomicBoolean disabled = new AtomicBoolean(false);

    /** Context 是否已初始化（原字段 field55972）。 */
    public static volatile boolean contextInited = false;

    /** 初始化锁（原字段 field55973）。 */
    private static final Object INIT_LOCK = new Object();

    /** native 库是否加载成功（原字段 field55967）。 */
    private static boolean libraryLoaded = loadLibrary();

    /** 初始化场景 ID（原方法 a(Context)）。 */
    public static void initContext(@NonNull Context context) {
        if (contextInited) {
            return;
        }
        synchronized (INIT_LOCK) {
            try {
                if (!contextInited) {
                    sceneId = ps.c.q(context);
                    contextInited = true;
                }
            } catch (Throwable error2) {
                throw error2;
            }
        }
    }

    /** 104 加密（原方法 b(byte[])）。 */
    public static byte[] encrypt(byte[] data) throws Exception {
        if (deviceInfo() == null || (deviceInfo() != null && deviceInfo().l())) {
            throw new Exception("JDGuard is disabled");
        }
        return signer.v(data, 0, "0");
    }

    /** 签名器实例；被禁用时返回 null（原方法 c()）。 */
    public static c signer() {
        if (disabled.get()) {
            return null;
        }
        return signer;
    }

    /** 取/初始化场景 ID（原方法 d(Context)）。 */
    public static String sceneIdOf(Context context) {
        initContext(context);
        return sceneId;
    }

    /** 设备信息（gs.b，原方法 e()）。 */
    public static gs.b deviceInfo() {
        if (signer() == null) {
            return null;
        }
        return signer().g();
    }

    /** JS/WebView 桥（qs.b，原方法 f()）。 */
    public static qs.b jsBridge() throws Exception {
        if (deviceInfo() == null) {
            throw new Exception("JDGuard not init, call JDGuard.init first.");
        }
        if (deviceInfo().l()) {
            throw new Exception("JDGuard is disabled");
        }
        if (os.a.c0()) {
            return ts.a.C();
        }
        throw new Exception("JDGuard not init, call JDGuard.init first.");
    }

    /** 触摸回传（原方法 g(Activity, MotionEvent)）。 */
    public static void onTouch(Activity activity, MotionEvent event) {
        floatValue0.c(activity, event);
    }

    /** 初始化为签名器（原方法 h(gs.b)）。 */
    public static void initWithSettings(gs.b settings) {
        long start = System.currentTimeMillis();
        if (settings != null && checkEnabled(settings) && signer == null) {
            synchronized (JdGuardSdk.class) {
                try {
                    if (signer == null) {
                        createSigner(settings, start);
                        signer.m(start);
                        h reporter = initReporter;
                        if (reporter != null) {
                            reporter.b(-1103, System.currentTimeMillis() - start);
                        }
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }
    }

    /** 加载 libjdg.so（原方法 i()）。 */
    private static boolean loadLibrary() {
        try {
            System.loadLibrary("jdg".toLowerCase(Locale.getDefault()));
            return true;
        } catch (Throwable error2) {
            bt.b.f(error2);
            return false;
        }
    }

    /** 开关校验（原方法 j(gs.b)）。 */
    private static boolean checkEnabled(@NonNull gs.b settings) {
        if (!settings.l()) {
            disabled.set(false);
            if (settings.m()) {
                return bt.e(settings.f());
            }
            return true;
        }
        disabled.set(true);
        if (settings.e() != null) {
            HashMap<String, String> map = new HashMap<>();
            map.put("r", "-1");
            map.put("s", "0");
            map.put(HttpConstant.REQUEST_PARAM_T, "0");
            settings.e().onSendStreamData(map, ss.a.init.name(), JDGuardHelper.TAG, 2);
        }
        return false;
    }

    /** 创建签名器（原方法 k(gs.b, long)）。 */
    private static void createSigner(gs.b settings, long startMs) {
        initReporter = new g();
        signer = c.B(settings);
        signer.L(initReporter);
        signer.K(startMs);
    }

    /** 打开登录（原方法 l(String, Activity)）。 */
    public static void openLogin(String source, Activity activity) {
        if (disabled.get() || TextUtils.isEmpty(source)) {
            return;
        }
        if (deviceInfo() == null) {
            r0.s(source);
        } else {
            r0.p(source, activity);
        }
    }

    /** 打开登录（带 Application）（原方法 m(String, Activity, Application)）。 */
    public static void openLogin(String source, Activity activity, Application application) {
        if (disabled.get() || TextUtils.isEmpty(source)) {
            return;
        }
        if (deviceInfo() == null) {
            r0.s(source);
        } else {
            r0.q(source, activity, application);
        }
    }

    /** 检查 SDK 是否就绪（原方法 n()）。 */
    public static boolean ensureReady() {
        RuntimeException error;
        if (!libraryLoaded) {
            boolean loaded = loadLibrary();
            libraryLoaded = loaded;
            if (!loaded) {
                error = new RuntimeException("JDGuard not init, load library failed.");
            } else {
                if (signer == null) {
                    return true;
                }
                error = new RuntimeException("JDGuard not init, call JDGuard.init first.");
            }
        } else {
            if (signer == null) {
                return true;
            }
            error = new RuntimeException("JDGuard not init, call JDGuard.init first.");
        }
        bt.b.f(error);
        return false;
    }
}
