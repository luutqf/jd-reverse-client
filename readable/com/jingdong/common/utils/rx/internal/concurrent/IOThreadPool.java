package com.jingdong.common.utils.rx.internal.concurrent;

import com.jingdong.sdk.oklog.OKLog;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/rx/internal/concurrent/IOThreadPool.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`。
 *
 * <h3>成员方法（6 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getINSTANCE</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getHOLDER</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>build</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>executeTask</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getPool</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>build</code></td><td>6</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class IOThreadPool implements IThreadPool {
    private static final boolean DEFAULT_ALLOW_CORE_THREAD_TIMEOUT = true;
    private static final int DEFAULT_BLOCKING_QUEUE_SIZE = 5;
    private static final long DEFAULT_KEEP_ALIVE_TIME = 1;

    @NotNull
    private final TimeUnit defaultAliveTimeUnit;
    private final int defaultIOCoreSize;

    @Nullable
    private ThreadPoolExecutor pool;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final IOThreadPool INSTANCE = SingletonHolder.INSTANCE.getHOLDER();

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/jingdong/common/utils/rx/internal/concurrent/IOThreadPool$Companion;", "", "<init>", "()V", "INSTANCE", "Lcom/jingdong/common/utils/rx/internal/concurrent/IOThreadPool;", "getINSTANCE", "()Lcom/jingdong/common/utils/rx/internal/concurrent/IOThreadPool;", "DEFAULT_KEEP_ALIVE_TIME", "", "DEFAULT_BLOCKING_QUEUE_SIZE", "", "DEFAULT_ALLOW_CORE_THREAD_TIMEOUT", "", "personallib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final IOThreadPool getINSTANCE() {
            return IOThreadPool.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/jingdong/common/utils/rx/internal/concurrent/IOThreadPool$SingletonHolder;", "", "<init>", "()V", "HOLDER", "Lcom/jingdong/common/utils/rx/internal/concurrent/IOThreadPool;", "getHOLDER", "()Lcom/jingdong/common/utils/rx/internal/concurrent/IOThreadPool;", "personallib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class SingletonHolder {

        @NotNull
        public static final SingletonHolder INSTANCE = new SingletonHolder();

        @NotNull
        private static final IOThreadPool HOLDER = new IOThreadPool(null);

        private SingletonHolder() {
        }

        @NotNull
        public final IOThreadPool getHOLDER() {
            return HOLDER;
        }
    }

    private IOThreadPool() {
        this.defaultIOCoreSize = Runtime.getRuntime().availableProcessors();
        this.defaultAliveTimeUnit = TimeUnit.MINUTES;
    }

    @NotNull
    public final IOThreadPool build() {
        if (OKLog.D) {
            OKLog.d("IOThreadPool", "defaultIOCoreSize: " + this.defaultIOCoreSize);
        }
        int index = this.defaultIOCoreSize;
        return build(index, index * 2, 1L, this.defaultAliveTimeUnit, 5, true);
    }

    @Override // com.jingdong.common.utils.rx.internal.concurrent.IThreadPool
    public void executeTask(@Nullable Runnable runnable) {
        ThreadPoolExecutor threadPoolExecutor;
        if (runnable == null || (threadPoolExecutor = this.pool) == null) {
            return;
        }
        threadPoolExecutor.execute(runnable);
    }

    @Override // com.jingdong.common.utils.rx.internal.concurrent.IThreadPool
    @Nullable
    /* JADX INFO: renamed from: getIOThreadPoolExecutor, reason: from getter */
    public ThreadPoolExecutor getPool() {
        return this.pool;
    }

    public /* synthetic */ IOThreadPool(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public final IOThreadPool build(int corePoolSize, int maxPoolsSize, long keepAliveTime, @NotNull TimeUnit unit, int blockingQueueSize, boolean allowCoreThreadTimeOut) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        IOPriorityQueue iOPriorityQueue = new IOPriorityQueue(maxPoolsSize, blockingQueueSize);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(corePoolSize, maxPoolsSize, keepAliveTime, unit, iOPriorityQueue);
        this.pool = threadPoolExecutor;
        iOPriorityQueue.setThreadPoolExecutor(threadPoolExecutor);
        threadPoolExecutor.allowCoreThreadTimeOut(allowCoreThreadTimeOut);
        return this;
    }
}
