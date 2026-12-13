package com.jd.security.jdguard.env;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/**
 * CRS 统一采集器（原混淆类 {@code zs.e}，169 行，extends ps.i）。
 *
 * <p>职责：
 * <ol>
 *   <li>{@link #getAllWriteJSON(JSONObject, a0, Context, us.c, qs.a, ScheduledExecutorService)}：
 *       对 `a0.V()` 返回的信号键逐个调用 {@code a0.M(key, ...)} 采集，
 *       结果缓存到 {@link #cache}，再写回目标 JSON；</li>
 *   <li>并行：传入线程池时每个键提交一个任务，用 CountDownLatch 等待；</li>
 *   <li>后续调度：采集后调 {@link #B} 按 `crs.lp`（默认 30s）再排一次；</li>
 *   <li>{@link #report()}：定时把缓存写回并 {@code a0.r0(0, json, false, null)} 上报。</li>
 * </ol>
 *
 * <p>开关：`crs`（cVar.s("crs")）。
 *
 * <p>可读化说明：原字段 field75282…field75286、方法 A/B/l/m/o/t/w/x/y/z 已语义化。

 * <p><b>版本说明</b>：本文件为第 218 号早期语义化版本（原类 zs.e），
 * 最新/完整版见 {@code readable/zs/CrsReporter.java}（#409）。
 */
public class CrsCollector extends ps.i {

    /** 单例（原 field75282）。 */
    private static final CrsCollector INSTANCE = new CrsCollector();

    /** 信号键 → 采集结果缓存（原 field75283）。 */
    private final ConcurrentHashMap<String, JSONObject> cache;

    /** 是否已排后续任务（原 field75284）。 */
    private final AtomicBoolean scheduled;

    /** 扫描任务（原 field75285）。 */
    private volatile EnvironmentScanTask scanTask;

    /** 配置（原 field75286）。 */
    private volatile us.c config;

    private CrsCollector() {
        super(0L);
        this.cache = new ConcurrentHashMap<>();
        this.scheduled = new AtomicBoolean(false);
    }

    /** 排后续采集（原方法 B）：间隔取 `crs.lp`（默认 30s）。 */
    private void performByScheduledExecutorService(ScheduledExecutorService executor) {
        if (!this.scheduled.compareAndSet(false, true)) {
            return;
        }
        if (isStop()) {
            this.scheduled.set(false);
            return;
        }
        int interval = 30;
        if (this.config != null) {
            try {
                interval = Integer.parseInt(
                        this.config.m("crs", "lp", String.valueOf(30)));
            } catch (NumberFormatException unused) {
            }
        }
        r(executor, interval);
    }

    /** 写回缓存（原方法 w）。 */
    private void writePut(JSONObject target, String[] keys) {
        for (String key : keys) {
            JSONObject value = this.cache.get(key);
            if (value != null && value.has(key)) {
                try {
                    target.put(key, value.get(key));
                } catch (Throwable unused) {
                }
            }
        }
    }

    /** 采集单键并缓存（原方法 x）。 */
    private void put(EnvironmentScanTask task, String key, Context context,
                   us.c config, qs.a aVar) {
        try {
            JSONObject result = task.M(key, context, config, aVar);
            if (result != null && result.has(key)) {
                this.cache.put(key, result);
            }
        } catch (Throwable unused) {
        }
    }

    /** 单例（原方法 getInstance()）。 */
    public static CrsCollector getInstance() {
        return INSTANCE;
    }

    /** 异步采集任务（原方法 z）。 */
    private void getTask(EnvironmentScanTask task, String key, Context context, us.c config,
                   qs.a aVar, CountDownLatch latch) {
        try {
            put(task, key, context, config, aVar);
        } finally {
            if (latch != null) {
                latch.countDown();
            }
        }
    }

    /** 采集全部信号并写回目标 JSON（原方法 A）。 */
    public void getAllWriteJSON(JSONObject target, final EnvironmentScanTask task,
                  final Context context, final us.c config, final qs.a aVar,
                  ScheduledExecutorService executor) {
        this.scanTask = task;
        this.config = config;
        String[] keys = task.V();
        if (executor == null) {
            for (String key : keys) {
                put(task, key, context, config, aVar);
            }
            writePut(target, keys);
            return;
        }
        final CountDownLatch latch = this.cache.isEmpty()
                ? new CountDownLatch(keys.length) : null;
        for (final String key : keys) {
            try {
                executor.submit(new Runnable() {
                    @Override
                    public void run() {
                        getTask(task, key, context, config, aVar, latch);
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
        writePut(target, keys);
        performByScheduledExecutorService(executor);
    }

    /** 是否停止（原方法 l）：crs 开关关闭。 */
    @Override
    protected boolean isStop() {
        if (this.config == null) {
            return false;
        }
        return !this.config.s("crs", false);
    }

    /** 定时上报（原方法 m）：写回缓存并 a0.r0(0, json)。 */
    @Override
    protected void report() {
        EnvironmentScanTask task = this.scanTask;
        us.c config = this.config;
        if (task == null || config == null || !config.s("crs", false)) {
            return;
        }
        String[] keys = task.V();
        JSONObject json = new JSONObject();
        writePut(json, keys);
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
    protected long getTByLong(long j) {
        return 0L;
    }
}
