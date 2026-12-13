package com.jingdong.common.utils.rx.internal.concurrent;

import com.jingdong.common.utils.rx.internal.IBaseWork;
import com.jingdong.sdk.oklog.OKLog;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/rx/internal/concurrent/IOPriorityQueue.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>isNotAllowOfferQueue</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>setThreadPoolExecutor</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>offer</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>offer</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class IOPriorityQueue extends PriorityBlockingQueue<Runnable> {
    private int queueSize;

    @Nullable
    private ThreadPoolExecutor threadPoolExecutor;

    public IOPriorityQueue(int index, int index12) {
        super(index);
        this.queueSize = index12;
    }

    private final boolean isNotAllowOfferQueue(Object o11) {
        if ((o11 instanceof IBaseWork) && this.threadPoolExecutor != null) {
            IBaseWork iBaseWork = (IBaseWork) o11;
            if (iBaseWork.isNeedCreateNewThread()) {
                return false;
            }
            ThreadPoolExecutor threadPoolExecutor = this.threadPoolExecutor;
            int poolSize = threadPoolExecutor != null ? threadPoolExecutor.getPoolSize() : 0;
            ThreadPoolExecutor threadPoolExecutor2 = this.threadPoolExecutor;
            if (poolSize < (threadPoolExecutor2 != null ? threadPoolExecutor2.getMaximumPoolSize() : 0)) {
                iBaseWork.setNeedCreateNewThread(true);
                return true;
            }
            if (iBaseWork.getPriority() >= -10) {
                return false;
            }
            int size = size();
            int index = this.queueSize;
            if (1 <= index && index < size) {
                if (OKLog.D) {
                    OKLog.d("IOPriorityQueue", "remove old task: " + iBaseWork);
                }
                return true;
            }
        }
        return false;
    }

    @Override // java.util.concurrent.PriorityBlockingQueue, java.util.AbstractCollection, java.util.Collection, java.util.concurrent.BlockingQueue
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof Runnable) {
            return contains((Runnable) obj);
        }
        return false;
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.concurrent.PriorityBlockingQueue, java.util.AbstractCollection, java.util.Collection, java.util.concurrent.BlockingQueue
    public final /* bridge */ boolean remove(Object obj) {
        if (obj == null ? true : obj instanceof Runnable) {
            return remove((Runnable) obj);
        }
        return false;
    }

    public final void setThreadPoolExecutor(@NotNull ThreadPoolExecutor threadPoolExecutor) {
        Intrinsics.checkNotNullParameter(threadPoolExecutor, "threadPoolExecutor");
        this.threadPoolExecutor = threadPoolExecutor;
    }

    @Override // java.util.concurrent.PriorityBlockingQueue, java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    public /* bridge */ boolean contains(Runnable runnable) {
        return super.contains((Object) runnable);
    }

    public /* bridge */ boolean remove(Runnable runnable) {
        return super.remove((Object) runnable);
    }

    @Override // java.util.concurrent.PriorityBlockingQueue, java.util.Queue, java.util.concurrent.BlockingQueue
    public boolean offer(@Nullable Runnable error11) {
        if (isNotAllowOfferQueue(error11)) {
            return false;
        }
        return super.offer(error11);
    }

    @Override // java.util.concurrent.PriorityBlockingQueue, java.util.concurrent.BlockingQueue
    public boolean offer(@Nullable Runnable error11, long timeout, @Nullable TimeUnit unit) {
        if (isNotAllowOfferQueue(error11)) {
            return false;
        }
        return super.offer(error11, timeout, unit);
    }
}
