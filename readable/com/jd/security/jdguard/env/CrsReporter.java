package com.jd.security.jdguard.env;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/**
 * CRS（Client Risk Signal）采集上报器（原混淆类 {@code zs.e}，169 行，extends {@link ps.PeriodicTask}）。
 *
 * <p>JDG EVA 的 **CRS 维度批量采集**：
 * <ul>
 *   <li>{@link #getBatch(JSONObject,EnvironmentScanTask,Context,us.c,qs.a,ScheduledExecutorService)}：
 *       按维度列表 {@code a0.V()} 并发/串行采集并合并到 JSON；</li>
 *   <li>{@link #x}：单维度采集（a0.M(维度名, ctx, 配置, 设备信息) → 缓存）；</li>
 *   <li>{@link #w}：把缓存中的维度值合并进目标 JSON；</li>
 *   <li>{@link #B}：首次采集后按 CRS 间隔（场景配置 crs.lp，默认 30 分钟）启动周期任务；</li>
 *   <li>{@link #m}：周期执行（crs 开关开启时）→ 汇总 → a0.D() 序列化 → r0 上报。</li>
 * </ul>
 *
 * <p>单例：{@link #getInstance()}。
 *
 * <p>可读化说明：原字段 field75282…field75286、方法 A/B/l/m/o/t/w/x/y/z 已语义化。

 */
public class CrsReporter extends ps.PeriodicTask {

    /** 单例（原 field75282）。 */
    private static final CrsReporter INSTANCE = new CrsReporter();

    /** 维度值缓存（原 field75283）：维度名 → JSON。 */
    private final ConcurrentHashMap<String, JSONObject> cache;

    /** 周期启动标记（原 field75284）。 */
    private final AtomicBoolean periodicStarted;

    /** 环境扫描任务（原 field75285）。 */
    private volatile EnvironmentScanTask scanTask;

    /** 场景配置（原 field75286）。 */
    private volatile us.c sceneConfig;

    private CrsReporter() {
        super(0L);
        this.cache = new ConcurrentHashMap<>();
        this.periodicStarted = new AtomicBoolean(false);
    }

    /** 单例（原方法 y）。 */
    public static CrsReporter getInstance() {
        return INSTANCE;
    }

    /** 启动周期任务（原私有方法 B）：间隔取 crs.lp（默认 30 分钟）。 */
    private void start(ScheduledExecutorService executor) {
        if (!this.periodicStarted.compareAndSet(false, true)) {
            return;
        }
        if (isStop()) {
            this.periodicStarted.set(false);
            return;
        }
        int intervalMinutes = 30;
        us.c config = this.sceneConfig;
        if (config != null) {
            try {
                intervalMinutes = Integer.parseInt(
                        config.m("crs", "lp", String.valueOf(30)));
            } catch (NumberFormatException unused) {
            }
        }
        // 原实现：以 intervalMinutes 分钟为周期执行 perform()
        performByScheduledExecutorService(executor, intervalMinutes);
    }

    /** 调度周期（原方法 r 语义辅助）。 */
    private void performByScheduledExecutorService(ScheduledExecutorService executor, int intervalMinutes) {
        if (executor != null) {
            executor.scheduleWithFixedDelay(new Runnable() {
                @Override
                public void run() {
                    perform();
                }
            }, intervalMinutes, intervalMinutes, TimeUnit.MINUTES);
        }
    }

    /** 合并缓存维度（原私有方法 w）。 */
    private void put(JSONObject target, String[] dimensions) {
        for (String dimension : dimensions) {
            JSONObject value = this.cache.get(dimension);
            if (value != null && value.has(dimension)) {
                try {
                    target.put(dimension, value.get(dimension));
                } catch (Throwable unused) {
                }
            }
        }
    }

    /** 采集单维度（原私有方法 x → collectDimension）：a0.M(维度, ctx, 配置, 设备信息)。 */
    private void collectDimension(EnvironmentScanTask task, String dimension, Context context,
                   us.c config, qs.a deviceInfo) {
        try {
            JSONObject value = task.M(dimension, context, config, deviceInfo);
            if (value == null || !value.has(dimension)) {
                return;
            }
            this.cache.put(dimension, value);
        } catch (Throwable unused) {
        }
    }

    /** 异步采集包装（原私有方法 z → collectDimensionWithLatch）：finally 释放 latch。 */
    private void collectDimensionWithLatch(EnvironmentScanTask task, String dimension, Context context,
                   us.c config, qs.a deviceInfo, CountDownLatch latch) {
        try {
            collectDimension(task, dimension, context, config, deviceInfo);
        } finally {
            if (latch != null) {
                latch.countDown();
            }
        }
    }

    /**
     * 批量采集（原方法 A）：
     * <pre>
     * executor == null → 串行 collectDimension() 全部维度 → put() 合并
     * 否则：
     *   latch = cache 空 ? CountDownLatch(维度数) : null
     *   并发提交 collectDimensionWithLatch()（异常 → latch.countDown）
     *   latch.await()（全部完成）
     *   put() 合并 → start() 启动周期
     * </pre>
     */
    public void getBatch(JSONObject target, EnvironmentScanTask task, Context context,
                  us.c config, qs.a deviceInfo, ScheduledExecutorService executor) {
        this.scanTask = task;
        this.sceneConfig = config;
        String[] dimensions = task.V();
        if (executor == null) {
            for (String dimension : dimensions) {
                collectDimension(task, dimension, context, config, deviceInfo);
            }
            put(target, dimensions);
            return;
        }
        final CountDownLatch latch = this.cache.isEmpty()
                ? new CountDownLatch(dimensions.length) : null;
        for (String dimension : dimensions) {
            try {
                executor.submit(new Runnable() {
                    @Override
                    public void run() {
                        z(task, dimension, context, config, deviceInfo, latch);
                    }
                });
            } catch (Throwable unused) {
                if (latch != null) {
                    latch.countDown();
                }
            }
        }
        if (latch != null) {
            try {
                latch.await();
            } catch (InterruptedException unused) {
            }
        }
        put(target, dimensions);
        start(executor);
    }

    /** 是否停止（原方法 l）：场景配置为空或 crs 开关关闭。 */
    @Override
    protected boolean isStop() {
        us.c config = this.sceneConfig;
        return config != null && !config.s("crs", false);
    }

    /** 周期执行（原方法 m）：汇总维度 → a0.D 序列化 → r0 上报（code 0）。 */
    @Override
    protected void perform() {
        EnvironmentScanTask task = this.scanTask;
        us.c config = this.sceneConfig;
        if (task == null || config == null || !config.s("crs", false)) {
            return;
        }
        String[] dimensions = task.V();
        JSONObject json = new JSONObject();
        put(json, dimensions);
        if (json.length() <= 0) {
            return;
        }
        String payload = task.D(json);
        if (payload == null) {
            return;
        }
        task.r0(0, payload, false, null);
    }

    @Override
    protected String getO() {
        return null;
    }

    @Override
    protected long getTByLong(long defaultValue) {
        return 0L;
    }
}
