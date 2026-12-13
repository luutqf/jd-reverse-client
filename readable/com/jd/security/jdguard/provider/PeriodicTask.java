package com.jd.security.jdguard.provider;

import android.text.TextUtils;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * JDG 周期任务基类（原混淆类 {@code ps.i}，137 行）。
 *
 * <p>所有 JDG EVA 定时采集任务（如 {@code zs.e} CrsCollector）的父类：
 * <ul>
 *   <li>{@link #start(ScheduledExecutorService)}：启动（初始延迟 2s，周期 5s）；</li>
 *   <li>{@link #performByScheduledExecutorService(ScheduledExecutorService,int)}：改周期（秒）并重建任务；</li>
 *   <li>执行体 {@link #u()}：跳过条件（{@link #isStop()} 停止 / {@link #isEnabled()} 跳过 /
 *       距上次 < {@link #getInterval(long)} 间隔）→ 调 {@link #perform()}；</li>
 *   <li>时间戳持久化：{@link #read(long)} 读、{@link #save(long)} 写（key 由 {@link #getTimestampKEY()} 提供）。</li>
 * </ul>
 *
 * <p>子类需实现：isStop()/perform()/getTimestampKEY()/getInterval(long)。
 *
 * <p>可读化说明：原字段 field66357…field66363、方法 l~u 已语义化。
 */
public abstract class PeriodicTask {

    /** 时间戳存储（原 field66357）。 */
    protected EvalPrefs prefs;

    /** 定时执行 Runnable（原 field66358）。 */
    private final Runnable tickRunnable;

    /** 是否已启动（原 field66359）。 */
    protected final AtomicBoolean started;

    /** 最小间隔（原 field66360）。 */
    private long minInterval;

    /** 初始延迟秒数（原 field66361，默认 2）。 */
    private int initialDelaySeconds;

    /** 定时任务句柄（原 field66362）。 */
    private ScheduledFuture<?> future;

    /** 周期秒数（原 field66363，默认 5）。 */
    private int periodSeconds;

    public PeriodicTask(long minInterval) {
        this.tickRunnable = new Runnable() {
            @Override
            public void run() {
                tick();
            }
        };
        this.started = new AtomicBoolean(false);
        this.minInterval = 0L;
        this.initialDelaySeconds = 2;
        this.future = null;
        this.periodSeconds = 5;
        this.prefs = new EvalPrefs();
        this.minInterval = minInterval;
    }

    public PeriodicTask(long minInterval, int periodSeconds) {
        this(minInterval);
        this.periodSeconds = periodSeconds;
    }

    public PeriodicTask(long minInterval, int initialDelaySeconds, int periodSeconds) {
        this(minInterval);
        this.initialDelaySeconds = initialDelaySeconds;
        this.periodSeconds = periodSeconds;
    }

    /** 单次 tick（原方法 u）。 */
    private void tick() {
        if (isStop() || isEnabled() || System.currentTimeMillis() - read(0L) <= getInterval(this.minInterval)) {
            return;
        }
        perform();
    }

    /** 是否停止（原方法 l）。 */
    protected abstract boolean isStop();

    /** 执行体（原方法 m）。 */
    protected abstract void perform();

    /** 读上次执行时间（原方法 n）。 */
    protected long read(long defaultValue) {
        return TextUtils.isEmpty(getTimestampKEY()) ? defaultValue : this.prefs.b(getTimestampKEY(), defaultValue);
    }

    /** 时间戳 key（原方法 o）。 */
    protected abstract String getTimestampKEY();

    /** 启动定时（原方法 p）。 */
    public void start(ScheduledExecutorService executor) {
        if (isStop() || executor == null) {
            return;
        }
        this.future = executor.scheduleAtFixedRate(this.tickRunnable,
                this.initialDelaySeconds, this.periodSeconds, TimeUnit.SECONDS);
    }

    /** 额外跳过条件（原方法 q）。 */
    protected boolean isEnabled() {
        return false;
    }

    /** 改周期（原方法 r）。 */
    public synchronized void performByScheduledExecutorService(ScheduledExecutorService executor, int seconds) {
        try {
            if (seconds == this.periodSeconds) {
                return;
            }
            if (this.future != null) {
                this.future.cancel(false);
            }
            this.future = executor.scheduleAtFixedRate(this.tickRunnable,
                    0L, seconds, TimeUnit.SECONDS);
            this.periodSeconds = seconds;
        } catch (Throwable error2) {
            throw error2;
        }
    }

    /** 保存执行时间（原方法 s）。 */
    protected void save(long timestamp) {
        if (TextUtils.isEmpty(getTimestampKEY())) {
            return;
        }
        this.prefs.e(getTimestampKEY(), timestamp);
    }

    /** 实际间隔（原方法 t）。 */
    protected abstract long getInterval(long minInterval);
}
