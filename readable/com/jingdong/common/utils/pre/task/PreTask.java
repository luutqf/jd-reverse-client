package com.jingdong.common.utils.pre.task;

import com.jd.taronative.utils.TNConstants;
import com.jingdong.common.cart.clean.CartCleanConstants;
import com.jingdong.common.utils.pre.PersonalPreLoader;
import com.jingdong.common.utils.pre.utils.PreReadWriteLockUtil;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/pre/task/PreTask.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`TAG`。
 *
 * <h3>成员方法（15 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>invoke</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>getListeners</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getReadWriteLockUtil</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>handleAddTaskListener</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>handleDataChange</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>addTaskListener</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>doWrite</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>onException</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>destroy</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>doTask</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>isSuccess</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>onError</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>doRead</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>onSuccess</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class PreTask<T> implements ITask, Runnable {

    @NotNull
    public static final String TAG = "PreTask";
    private boolean isNetFinish;

    /* JADX INFO: renamed from: listeners$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy listeners;

    @NotNull
    private final PersonalPreLoader.LoadDataObservable<T> observable;

    /* JADX INFO: renamed from: readWriteLockUtil$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy readWriteLockUtil;

    @Nullable
    private T response;

    public PreTask(@NotNull PersonalPreLoader.LoadDataObservable<T> observable) {
        Intrinsics.checkNotNullParameter(observable, "observable");
        this.observable = observable;
        this.listeners = LazyKt.lazy(new Function0() { // from class: com.jingdong.common.utils.pre.task.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PreTask.listeners_delegate$lambda$0();
            }
        });
        this.readWriteLockUtil = LazyKt.lazy(new Function0() { // from class: com.jingdong.common.utils.pre.task.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PreTask.readWriteLockUtil_delegate$lambda$0();
            }
        });
    }

    private final CopyOnWriteArrayList<PersonalPreLoader.DataChangeListener> getListeners() {
        return (CopyOnWriteArrayList) this.listeners.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PreReadWriteLockUtil getReadWriteLockUtil() {
        return (PreReadWriteLockUtil) this.readWriteLockUtil.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleAddTaskListener(PersonalPreLoader.DataChangeListener listener) {
        if (!getListeners().contains(listener)) {
            getListeners().add(listener);
        }
        if (this.isNetFinish) {
            listener.change(this.response);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleDataChange(T httpResponse) {
        this.response = httpResponse;
        this.isNetFinish = true;
        Iterator<T> it = getListeners().iterator();
        while (it.hasNext()) {
            ((PersonalPreLoader.DataChangeListener) it.next()).change(this.response);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CopyOnWriteArrayList listeners_delegate$lambda$0() {
        return new CopyOnWriteArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PreReadWriteLockUtil readWriteLockUtil_delegate$lambda$0() {
        return new PreReadWriteLockUtil();
    }

    @Override // com.jingdong.common.utils.pre.task.ITask
    public void addTaskListener(@Nullable final PersonalPreLoader.DataChangeListener listener) {
        if (listener != null) {
            getReadWriteLockUtil().doWrite(new PreReadWriteLockUtil.CallbackWriteLock(this) { // from class: com.jingdong.common.utils.pre.task.PreTask$addTaskListener$1$1
                final /* synthetic */ PreTask<T> this$0;

                {
                    this.this$0 = this;
                }

                @Override // com.jingdong.common.utils.pre.utils.PreReadWriteLockUtil.CallbackWriteLock
                public void doWrite() {
                    this.this$0.handleAddTaskListener(listener);
                }

                @Override // com.jingdong.common.utils.pre.utils.PreReadWriteLockUtil.CallbackWriteLock
                public void onException(Throwable error11) {
                    Intrinsics.checkNotNullParameter(error11, "e");
                    this.this$0.handleAddTaskListener(listener);
                }
            });
        }
    }

    @Override // com.jingdong.common.utils.pre.task.ITask
    public void destroy() {
        this.isNetFinish = false;
        this.response = null;
        getListeners().clear();
    }

    @Override // com.jingdong.common.utils.pre.task.ITask
    public void doTask() {
        run();
    }

    @Override // com.jingdong.common.utils.pre.task.ITask
    public boolean isSuccess() {
        return this.isNetFinish && this.response != null;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.observable.load(new PersonalPreLoader.DataCallBack<T>(this) { // from class: com.jingdong.common.utils.pre.task.PreTask.run.1
            final /* synthetic */ PreTask<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // com.jingdong.common.utils.pre.PersonalPreLoader.DataCallBack
            public void onError() {
                PreReadWriteLockUtil readWriteLockUtil = this.this$0.getReadWriteLockUtil();
                final PreTask<T> preTask = this.this$0;
                readWriteLockUtil.doRead(new PreReadWriteLockUtil.CallbackReadLock() { // from class: com.jingdong.common.utils.pre.task.PreTask$run$1$onError$1
                    @Override // com.jingdong.common.utils.pre.utils.PreReadWriteLockUtil.CallbackReadLock
                    public void doRead() {
                        preTask.handleDataChange(null);
                    }

                    @Override // com.jingdong.common.utils.pre.utils.PreReadWriteLockUtil.CallbackReadLock
                    public void onException(Throwable error11) {
                        Intrinsics.checkNotNullParameter(error11, "e");
                        preTask.handleDataChange(null);
                    }
                });
            }

            @Override // com.jingdong.common.utils.pre.PersonalPreLoader.DataCallBack
            public void onSuccess(final T httpResponse) {
                PreReadWriteLockUtil readWriteLockUtil = this.this$0.getReadWriteLockUtil();
                final PreTask<T> preTask = this.this$0;
                readWriteLockUtil.doRead(new PreReadWriteLockUtil.CallbackReadLock() { // from class: com.jingdong.common.utils.pre.task.PreTask$run$1$onSuccess$1
                    @Override // com.jingdong.common.utils.pre.utils.PreReadWriteLockUtil.CallbackReadLock
                    public void doRead() {
                        preTask.handleDataChange(httpResponse);
                    }

                    @Override // com.jingdong.common.utils.pre.utils.PreReadWriteLockUtil.CallbackReadLock
                    public void onException(Throwable error11) {
                        Intrinsics.checkNotNullParameter(error11, "e");
                        preTask.handleDataChange(httpResponse);
                    }
                });
            }
        });
    }
}
