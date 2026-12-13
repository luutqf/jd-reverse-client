package com.jingdong.common.utils.pre.utils;

import com.jd.taronative.utils.TNConstants;
import com.jingdong.common.cart.clean.CartCleanConstants;
import com.jingdong.common.utils.pre.PersonalPreLoader;
import com.jingdong.common.utils.pre.task.ITask;
import com.jingdong.common.utils.pre.task.PreTask;
import com.jingdong.common.widget.custom.livetab.weight.LiveTabWebView;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/pre/utils/PersonalPreUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>invoke</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>getTaskMap</code></td><td>0</td></tr>
 * <tr><td>3</td><td>private</td><td><code>handlePreLoad</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>addListener</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>destroy</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>preLoad</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>taskSuccess</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class PersonalPreUtils {

    /* JADX INFO: renamed from: taskMap$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy taskMap = LazyKt.lazy(new Function0() { // from class: com.jingdong.common.utils.pre.utils.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PersonalPreUtils.taskMap_delegate$lambda$0();
        }
    });

    private final ConcurrentHashMap<String, ITask> getTaskMap() {
        return (ConcurrentHashMap) this.taskMap.getValue();
    }

    private final void handlePreLoad(String functionId, ITask task) {
        if (getTaskMap().containsKey(functionId)) {
            return;
        }
        getTaskMap().put(functionId, task);
        if (task != null) {
            task.doTask();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConcurrentHashMap taskMap_delegate$lambda$0() {
        return new ConcurrentHashMap();
    }

    public final void addListener(@NotNull String functionId, @NotNull PersonalPreLoader.DataChangeListener listener) {
        ITask iTask;
        Intrinsics.checkNotNullParameter(functionId, "functionId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!getTaskMap().containsKey(functionId) || (iTask = getTaskMap().get(functionId)) == null) {
            return;
        }
        iTask.addTaskListener(listener);
    }

    public final void destroy(@NotNull String functionId) {
        Intrinsics.checkNotNullParameter(functionId, "functionId");
        ITask iTaskRemove = getTaskMap().remove(functionId);
        if (iTaskRemove != null) {
            iTaskRemove.destroy();
        }
    }

    public final <T> void preLoad(@Nullable String functionId, @NotNull PersonalPreLoader.LoadDataObservable<T> observable) {
        Intrinsics.checkNotNullParameter(observable, "observable");
        if (functionId == null || functionId.length() == 0) {
            return;
        }
        handlePreLoad(functionId, new PreTask(observable));
    }

    public final boolean taskSuccess(@NotNull String functionId) {
        ITask iTask;
        Intrinsics.checkNotNullParameter(functionId, "functionId");
        if (!getTaskMap().containsKey(functionId) || (iTask = getTaskMap().get(functionId)) == null) {
            return false;
        }
        return iTask.isSuccess();
    }
}
