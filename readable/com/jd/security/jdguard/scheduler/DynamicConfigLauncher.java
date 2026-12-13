package com.jd.security.jdguard.scheduler;

import android.text.TextUtils;
import com.jd.taronative.utils.TNConstants;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/**
 * 动态配置启动器（原混淆类 {@code is.d}，33 行）。
 *
 * <p>{@link #startConfig()}：一次性启动动态配置相关任务（CAS 防重复）：
 * <pre>
 * gs.a.c().l()（调度线程池）
 *   → is.a.A().p(executor)      动态配置任务
 *   → ns.c.C().p(executor)      动态上报任务
 *   → is.c.E().P(ns.c.C()).Q(ns.d.i()).p(executor)  动态配置执行器（挂接上报）
 * </pre>
 *
 * <p>{@link #getConfig(String,JSONObject)}：动态配置执行（委托 is.c.E().B）。
 *
 * <p>被 {@code os.a.m()} 周期任务调用（is.d.a() 在引擎启动时执行一次）。
 */
public class DynamicConfigLauncher {

    /** 是否已启动（原 field58096）。 */
    private static final AtomicBoolean started = new AtomicBoolean(false);

    /** 启动动态配置任务（原方法 a）。 */
    public static void startConfig() {
        if (!started.compareAndSet(false, true)) {
            return;
        }
        os.EvaCallbackBridge bridge = gs.JdGuardInitializer.get();
        if (bridge == null) {
            started.set(false);
            return;
        }
        ScheduledExecutorService executor = bridge.l();
        DynamicConfigTask.getInstance().p(executor);
        ns.c.C().p(executor);
        DynamicConfigExecutor.getInstance().report(ns.c.C()).Q(ns.d.i()).p(executor);
    }

    /** 执行动态配置（原方法 b）。 */
    public static String getConfig(String json, JSONObject params) {
        return TextUtils.isEmpty(json) ? TNConstants.EMPTY_JSON_STR
                : DynamicConfigExecutor.getInstance().getEXTERNALConfig2(json, params);
    }
}
