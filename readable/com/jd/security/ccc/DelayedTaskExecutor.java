package com.jd.security.ccc;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/**
 * 逆向注释：`com/jd/security/ccc/t.java`
 *
 * <LifecycleDispatcher>模块：逆向语义化模块。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>d</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>e</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>b</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>f</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * </table>
 *
 * <LifecycleDispatcher>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
final class DelayedTaskExecutor {

    /* JADX INFO: renamed from: CcErrorCallback, reason: collision with root package name */
    private final ScheduledExecutorService scheduledExecutorServiceField;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ScheduledFuture<?> field23349;

    public DelayedTaskExecutor(ScheduledExecutorService scheduledExecutorService) {
        this.scheduledExecutorServiceField = scheduledExecutorService;
    }

    public static long getDByString(String text, long value) {
        if (text == null) {
            return value;
        }
        try {
            long value12 = Long.parseLong(text.trim());
            if (value12 <= 0) {
                return 0L;
            }
            if (value12 > 9223372036854775L) {
                return Long.MAX_VALUE;
            }
            return value12 * 1000;
        } catch (NumberFormatException unused) {
            return value;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void getEByRunnable(Runnable runnable) {
        try {
            runnable.run();
        } catch (Throwable error2) {
            new StringBuilder("delayed task failed: ").append(error2.getMessage());
        }
    }

    public synchronized void getB() {
        ScheduledFuture<?> scheduledFuture = this.field23349;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.field23349 = null;
        }
    }

    public synchronized boolean getFByLong(long value, final Runnable runnable) {
        if (value <= 0) {
            return false;
        }
        getB();
        try {
            this.field23349 = this.scheduledExecutorServiceField.schedule(new Runnable() { // from class: com.jd.security.ccc.s
                @Override // java.lang.Runnable
                public final void run() {
                    t.e(runnable);
                }
            }, value, TimeUnit.MILLISECONDS);
            return true;
        } catch (RejectedExecutionException error11) {
            new StringBuilder("delayed task rejected: ").append(error11.getMessage());
            return false;
        }
    }
}
