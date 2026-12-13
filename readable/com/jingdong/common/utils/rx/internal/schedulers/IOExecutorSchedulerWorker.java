package com.jingdong.common.utils.rx.internal.schedulers;

import com.jd.taronative.utils.TNConstants;
import com.jingdong.common.utils.rx.internal.IBaseWork;
import com.jingdong.sdk.oklog.OKLog;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rx.Scheduler;
import rx.Subscription;
import rx.functions.Action0;
import rx.internal.schedulers.GenericScheduledExecutorService;
import rx.internal.schedulers.ScheduledAction;
import rx.plugins.RxJavaPlugins;
import rx.subscriptions.CompositeSubscription;
import rx.subscriptions.MultipleAssignmentSubscription;
import rx.subscriptions.Subscriptions;

/**
 * 逆向注释：`com/jingdong/common/utils/rx/internal/schedulers/IOExecutorSchedulerWorker.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（15 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>invoke</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>getQueue</code></td><td>0</td></tr>
 * <tr><td>3</td><td>private</td><td><code>getService</code></td><td>0</td></tr>
 * <tr><td>4</td><td>private</td><td><code>getTasks</code></td><td>0</td></tr>
 * <tr><td>5</td><td>private</td><td><code>getWip</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>compareTo</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getPriority</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getNeedCreateNewThread</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>isUnsubscribed</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>schedule</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>setNeedCreateNewThread</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>unsubscribe</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>schedule</code></td><td>3</td></tr>
 * <tr><td>15</td><td>public</td><td><code>call</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class IOExecutorSchedulerWorker extends Scheduler.Worker implements Runnable, IBaseWork, Comparable<IBaseWork> {

    @Nullable
    private final Executor executor;
    private boolean needCreateNewThread;
    private final int priority;

    /* JADX INFO: renamed from: tasks$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy tasks = LazyKt.lazy(new Function0() { // from class: com.jingdong.common.utils.rx.internal.schedulers.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return IOExecutorSchedulerWorker.tasks_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: queue$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy queue = LazyKt.lazy(new Function0() { // from class: com.jingdong.common.utils.rx.internal.schedulers.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return IOExecutorSchedulerWorker.queue_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: wip$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy wip = LazyKt.lazy(new Function0() { // from class: com.jingdong.common.utils.rx.internal.schedulers.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return IOExecutorSchedulerWorker.wip_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: service$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy service = LazyKt.lazy(new Function0() { // from class: com.jingdong.common.utils.rx.internal.schedulers.d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return GenericScheduledExecutorService.getInstance();
        }
    });

    public IOExecutorSchedulerWorker(@Nullable Executor executor, int index) {
        this.executor = executor;
        this.priority = index;
    }

    private final ConcurrentLinkedQueue<ScheduledAction> getQueue() {
        return (ConcurrentLinkedQueue) this.queue.getValue();
    }

    private final ScheduledExecutorService getService() {
        Object value = this.service.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ScheduledExecutorService) value;
    }

    private final CompositeSubscription getTasks() {
        return (CompositeSubscription) this.tasks.getValue();
    }

    private final AtomicInteger getWip() {
        return (AtomicInteger) this.wip.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConcurrentLinkedQueue queue_delegate$lambda$0() {
        return new ConcurrentLinkedQueue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void schedule$lambda$0(IOExecutorSchedulerWorker iOExecutorSchedulerWorker, MultipleAssignmentSubscription multipleAssignmentSubscription) {
        iOExecutorSchedulerWorker.getTasks().remove(multipleAssignmentSubscription);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void schedule$lambda$1(MultipleAssignmentSubscription multipleAssignmentSubscription, IOExecutorSchedulerWorker iOExecutorSchedulerWorker, Action0 action0, Subscription subscription) {
        if (multipleAssignmentSubscription.isUnsubscribed()) {
            return;
        }
        Subscription subscriptionSchedule = iOExecutorSchedulerWorker.schedule(action0);
        multipleAssignmentSubscription.set(subscriptionSchedule);
        if (Intrinsics.areEqual(subscriptionSchedule.getClass(), ScheduledAction.class)) {
            Intrinsics.checkNotNull(subscriptionSchedule, "null cannot be cast to non-null type rx.internal.schedulers.ScheduledAction");
            ((ScheduledAction) subscriptionSchedule).add(subscription);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CompositeSubscription tasks_delegate$lambda$0() {
        return new CompositeSubscription();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AtomicInteger wip_delegate$lambda$0() {
        return new AtomicInteger();
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull IBaseWork other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.priority >= other.getPriority() ? -1 : 1;
    }

    @Override // com.jingdong.common.utils.rx.internal.IBaseWork
    public int getPriority() {
        return this.priority;
    }

    @Override // com.jingdong.common.utils.rx.internal.IBaseWork
    /* JADX INFO: renamed from: isNeedCreateNewThread, reason: from getter */
    public boolean getNeedCreateNewThread() {
        return this.needCreateNewThread;
    }

    @Override // rx.Subscription
    public boolean isUnsubscribed() {
        return getTasks().isUnsubscribed();
    }

    @Override // java.lang.Runnable
    public void run() {
        while (!getTasks().isUnsubscribed()) {
            ScheduledAction scheduledActionPoll = getQueue().poll();
            if (scheduledActionPoll == null) {
                return;
            }
            if (!scheduledActionPoll.isUnsubscribed()) {
                if (getTasks().isUnsubscribed()) {
                    break;
                } else {
                    scheduledActionPoll.run();
                }
            }
            if (getWip().decrementAndGet() == 0) {
                return;
            }
        }
        getQueue().clear();
    }

    @Override // rx.Scheduler.Worker
    @NotNull
    public Subscription schedule(@Nullable Action0 action) {
        if (getTasks().isUnsubscribed()) {
            Subscription subscriptionUnsubscribed = Subscriptions.unsubscribed();
            Intrinsics.checkNotNullExpressionValue(subscriptionUnsubscribed, "unsubscribed(...)");
            return subscriptionUnsubscribed;
        }
        ScheduledAction scheduledAction = new ScheduledAction(action, getTasks());
        getTasks().add(scheduledAction);
        getQueue().add(scheduledAction);
        if (getWip().getAndIncrement() == 0) {
            try {
                Executor executor = this.executor;
                if (executor != null) {
                    executor.execute(this);
                }
            } catch (Throwable error2) {
                if (this.needCreateNewThread || getPriority() >= -10) {
                    try {
                        Executor executor2 = this.executor;
                        if (executor2 != null) {
                            executor2.execute(this);
                        }
                    } catch (Throwable error3) {
                        if (OKLog.D) {
                            OKLog.d("IOExecutorSchedulerWorker", "schedule error1: " + error3);
                        }
                    }
                }
                getTasks().remove(scheduledAction);
                getWip().decrementAndGet();
                RxJavaPlugins.getInstance().getErrorHandler().handleError(error2);
                if (!OKLog.D) {
                    throw error2;
                }
                OKLog.d("IOExecutorSchedulerWorker", "schedule error: " + error2);
                throw error2;
            }
        }
        return scheduledAction;
    }

    @Override // com.jingdong.common.utils.rx.internal.IBaseWork
    public void setNeedCreateNewThread(boolean needCreateNewThread) {
        this.needCreateNewThread = needCreateNewThread;
    }

    @Override // rx.Subscription
    public void unsubscribe() {
        getTasks().unsubscribe();
        getQueue().clear();
    }

    @Override // rx.Scheduler.Worker
    @NotNull
    public Subscription schedule(@Nullable final Action0 action, long delayTime, @Nullable TimeUnit unit) {
        if (delayTime <= 0) {
            return schedule(action);
        }
        if (isUnsubscribed()) {
            Subscription subscriptionUnsubscribed = Subscriptions.unsubscribed();
            Intrinsics.checkNotNullExpressionValue(subscriptionUnsubscribed, "unsubscribed(...)");
            return subscriptionUnsubscribed;
        }
        MultipleAssignmentSubscription multipleAssignmentSubscription = new MultipleAssignmentSubscription();
        final MultipleAssignmentSubscription multipleAssignmentSubscription2 = new MultipleAssignmentSubscription();
        multipleAssignmentSubscription2.set(multipleAssignmentSubscription);
        getTasks().add(multipleAssignmentSubscription2);
        final Subscription subscriptionCreate = Subscriptions.create(new Action0() { // from class: com.jingdong.common.utils.rx.internal.schedulers.e
            @Override // rx.functions.Action0
            public final void call() {
                IOExecutorSchedulerWorker.schedule$lambda$0(this.field37903, multipleAssignmentSubscription2);
            }
        });
        ScheduledAction scheduledAction = new ScheduledAction(new Action0() { // from class: com.jingdong.common.utils.rx.internal.schedulers.f
            @Override // rx.functions.Action0
            public final void call() {
                IOExecutorSchedulerWorker.schedule$lambda$1(multipleAssignmentSubscription2, this, action, subscriptionCreate);
            }
        });
        multipleAssignmentSubscription.set(scheduledAction);
        try {
            ScheduledFuture<?> scheduledFutureSchedule = getService().schedule(scheduledAction, delayTime, unit);
            Intrinsics.checkNotNullExpressionValue(scheduledFutureSchedule, "schedule(...)");
            scheduledAction.add(scheduledFutureSchedule);
            Intrinsics.checkNotNull(subscriptionCreate);
            return subscriptionCreate;
        } catch (RejectedExecutionException error11) {
            RxJavaPlugins.getInstance().getErrorHandler().handleError(error11);
            throw error11;
        }
    }
}
