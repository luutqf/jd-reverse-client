package com.jingdong.common.utils.rx;

import com.jingdong.common.utils.rx.internal.concurrent.IOThreadPool;
import com.jingdong.common.utils.rx.internal.schedulers.IOExecutorSchedulerWorker;
import com.jingdong.sdk.oklog.OKLog;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rx.Scheduler;

/**
 * 逆向注释：`com/jingdong/common/utils/rx/PersonalIOScheduler.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getINSTANCE</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getHOLDER</code></td><td>0</td></tr>
 * <tr><td>3</td><td>private</td><td><code>createIOExecutor</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>createWorker</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>setPriority</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class PersonalIOScheduler extends Scheduler {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final PersonalIOScheduler INSTANCE = SingletonHolder.INSTANCE.getHOLDER();

    @NotNull
    private static final String TAG = "IOScheduler";

    @Nullable
    private Executor executor;
    private int priority;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/jingdong/common/utils/rx/PersonalIOScheduler$Companion;", "", "<init>", "()V", "INSTANCE", "Lcom/jingdong/common/utils/rx/PersonalIOScheduler;", "getINSTANCE", "()Lcom/jingdong/common/utils/rx/PersonalIOScheduler;", "TAG", "", "personallib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final PersonalIOScheduler getINSTANCE() {
            return PersonalIOScheduler.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/jingdong/common/utils/rx/PersonalIOScheduler$SingletonHolder;", "", "<init>", "()V", "HOLDER", "Lcom/jingdong/common/utils/rx/PersonalIOScheduler;", "getHOLDER", "()Lcom/jingdong/common/utils/rx/PersonalIOScheduler;", "personallib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SingletonHolder {

        @NotNull
        public static final SingletonHolder INSTANCE = new SingletonHolder();

        @NotNull
        private static final PersonalIOScheduler HOLDER = new PersonalIOScheduler(null);

        private SingletonHolder() {
        }

        @NotNull
        public final PersonalIOScheduler getHOLDER() {
            return HOLDER;
        }
    }

    private PersonalIOScheduler() {
        this.executor = createIOExecutor();
        this.executor = createIOExecutor();
    }

    private final Executor createIOExecutor() {
        return IOThreadPool.INSTANCE.getINSTANCE().build().getPool();
    }

    @Override // rx.Scheduler
    @NotNull
    public Scheduler.Worker createWorker() {
        if (OKLog.D) {
            OKLog.d(TAG, "IOScheduler createNewWorker priority: " + this.priority);
        }
        return new IOExecutorSchedulerWorker(this.executor, this.priority);
    }

    @NotNull
    public final PersonalIOScheduler setPriority(int priority) {
        if (OKLog.D) {
            OKLog.d(TAG, "IOScheduler setPriority: " + priority);
        }
        this.priority = priority;
        return this;
    }

    public /* synthetic */ PersonalIOScheduler(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
