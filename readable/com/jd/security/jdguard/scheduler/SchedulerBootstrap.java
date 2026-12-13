package com.jd.security.jdguard.scheduler;

import android.text.TextUtils;
import com.jd.taronative.utils.TNConstants;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/**
 * JDG 任务调度引导（原混淆类 {@code is.d}）。
 *
 * <p>{@link #start()} 一次性启动以下周期任务（绑定到 JDG 调度器 {@code os.a.W()}）：
 * <ul>
 *   <li>{@link DynamicConfigScheduler}（配置/升级调度）；</li>
 *   <li>{@link ns.JenReportClient}（JEN 事件上报）；</li>
 *   <li>{@code is.c}（初始化核心，绑定 JEN 客户端与 JEN 数据源）；</li>
 * </ul>
 *
 * <p>{@link #getJENEvent(String, JSONObject)} 委托 {@code is.c.B} 完成 JEN 事件封装。

 * <p><b>版本说明</b>：本文件为第 70 号早期语义化版本（原类 is.d），
 * 最新/完整版见 {@code readable/is/DynamicConfigLauncher.java}（#260）。
 */
public class SchedulerBootstrap {

    /** 是否已启动（原字段 field58096）。 */
    private static final AtomicBoolean STARTED = new AtomicBoolean(false);

    /** 启动周期任务（原方法 a）。 */
    public static void start() {
        if (STARTED.compareAndSet(false, true)) {
            os.c signer = gs.JdGuardSdk.signer();
            if (signer == null) {
                STARTED.set(false);
                return;
            }
            ScheduledExecutorService scheduler = signer.l();
            DynamicConfigScheduler.getInstance().p(scheduler);
            ns.JenReportClient.getInstance().p(scheduler);
            is.c.E().P(ns.JenReportClient.getInstance()).Q(ns.d.i()).p(scheduler);
        }
    }

    /** JEN 事件封装（原方法 b）。 */
    public static String getJENEvent(String key, JSONObject payload) {
        return TextUtils.isEmpty(key) ? TNConstants.EMPTY_JSON_STR : is.c.E().B(key, payload);
    }
}
