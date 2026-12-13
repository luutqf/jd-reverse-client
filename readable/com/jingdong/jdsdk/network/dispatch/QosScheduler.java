package com.jingdong.jdsdk.network.dispatch;

import android.text.TextUtils;
import com.jd.framework.network.error.JDError;
import com.jd.perf.boost.dispatch.BoostDispatch;
import com.jd.perf.boost.dispatch.task.QoS;
import com.jd.perf.boost.dispatch.task.Task;
import com.jd.perf.boost.dispatch.task.TaskCallable;
import com.jd.perf.boost.dispatch.task.TaskResult;
import com.jd.perf.boost.dispatch.task.TaskResultCallback;
import com.jd.perf.boost.dispatch.task.TaskScope;
import com.jd.perf.boost.dispatch.task.TaskType;
import com.jingdong.jdsdk.network.config.NetworkDispatchConfig;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.jdsdk.network.toolbox.RequestBiz;
import java.util.List;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/dispatch/QosScheduler.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（8 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>inInteractiveWhitelist</code></td><td>1</td></tr>
 * <tr><td>2</td><td>private</td><td><code>resolveQos</code></td><td>2</td></tr>
 * <tr><td>3</td><td>private</td><td><code>resolveTaskType</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>submit</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>6</td><td>private</td><td><code>submit</code></td><td>4</td></tr>
 * <tr><td>7</td><td>public</td><td><code>call</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>onResult</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class QosScheduler {

    /* JADX INFO: renamed from: com.jingdong.jdsdk.network.dispatch.QosScheduler$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$jingdong$jdsdk$network$toolbox$RequestBiz;

        static {
            int[] iArr = new int[RequestBiz.values().length];
            $SwitchMap$com$jingdong$jdsdk$network$toolbox$RequestBiz = iArr;
            try {
                iArr[RequestBiz.APM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$jingdong$jdsdk$network$toolbox$RequestBiz[RequestBiz.JDMA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private static boolean inInteractiveWhitelist(HttpSetting httpSetting) {
        List<String> interactiveWhitelist = NetworkDispatchConfig.getInteractiveWhitelist();
        if (interactiveWhitelist.isEmpty()) {
            return false;
        }
        String functionId = httpSetting.getFunctionId();
        if (!TextUtils.isEmpty(functionId) && interactiveWhitelist.contains(functionId)) {
            return true;
        }
        String host = httpSetting.getHost();
        return !TextUtils.isEmpty(host) && interactiveWhitelist.contains(host);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$submit$0(RequestContext requestContext, Runnable runnable) {
        if (requestContext.isCanceled()) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$submit$1(AtomicBoolean atomicBoolean, Runnable runnable, TaskScope taskScope) {
        if (taskScope.isCancelled() || !atomicBoolean.compareAndSet(false, true)) {
            return Boolean.FALSE;
        }
        runnable.run();
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$submit$2(AtomicBoolean atomicBoolean, RequestContext requestContext, TaskResult taskResult) {
        JDError jDError;
        if (atomicBoolean.compareAndSet(false, true)) {
            if (taskResult instanceof TaskResult.Failure) {
                jDError = new JDError(((TaskResult.Failure) taskResult).getError());
            } else {
                jDError = taskResult instanceof TaskResult.e ? new JDError(new TimeoutException("QoS task exceeded timeout")) : new JDError(new IllegalStateException("QoS task finished without execution"));
            }
            requestContext.fail(jDError);
        }
    }

    private static QoS resolveQos(RequestContext<?> requestContext, TaskType taskType) {
        HttpSetting setting = requestContext.getSetting();
        if (inInteractiveWhitelist(setting)) {
            return QoS.USER_INTERACTIVE;
        }
        if (setting.isStartCoreRequest() || setting.isTopPriority()) {
            return QoS.USER_INTERACTIVE;
        }
        if (taskType == TaskType.TRACKING) {
            return QoS.BACKGROUND;
        }
        int priority = setting.getPriority();
        if (priority <= 0) {
            return QoS.DEFAULT;
        }
        if (priority >= 10000) {
            return QoS.USER_INTERACTIVE;
        }
        if (priority >= 5000) {
            return QoS.DEFAULT;
        }
        return priority >= 1000 ? QoS.UTILITY : QoS.BACKGROUND;
    }

    private static TaskType resolveTaskType(RequestContext<?> requestContext) {
        HttpSetting setting = requestContext.getSetting();
        int index = AnonymousClass1.$SwitchMap$com$jingdong$jdsdk$network$toolbox$RequestBiz[setting.getFromBiz().ordinal()];
        if (index == 1 || index == 2) {
            return TaskType.TRACKING;
        }
        int type = setting.getType();
        return (type == 6000 || type == 6001) ? TaskType.RPC_ONEWAY : TaskType.RPC;
    }

    public void submit(final RequestContext<?> requestContext, final Runnable runnable) {
        if (requestContext == null || runnable == null) {
            throw new IllegalArgumentException("context and task are required");
        }
        TaskType taskTypeResolveTaskType = resolveTaskType(requestContext);
        submit(new Runnable() { // from class: com.jingdong.jdsdk.network.dispatch.c
            @Override // java.lang.Runnable
            public final void run() {
                QosScheduler.lambda$submit$0(requestContext, runnable);
            }
        }, taskTypeResolveTaskType, resolveQos(requestContext, taskTypeResolveTaskType), requestContext);
    }

    private void submit(final Runnable runnable, TaskType taskType, QoS qoS, final RequestContext<?> requestContext) {
        if (runnable == null || requestContext == null) {
            throw new IllegalArgumentException("task and context are required");
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean();
        try {
            HttpSetting setting = requestContext.getSetting();
            int callTimeoutMs = NetworkDispatchConfig.getCallTimeoutMs();
            if (setting.getCallTimeout() > 0) {
                callTimeoutMs = setting.getCallTimeout();
            }
            BoostDispatch.INSTANCE.post(new Task(new TaskCallable() { // from class: com.jingdong.jdsdk.network.dispatch.d
                @Override // com.jd.perf.boost.dispatch.task.TaskCallable
                public final Object call(TaskScope taskScope) {
                    return QosScheduler.lambda$submit$1(atomicBoolean, runnable, taskScope);
                }
            }, setting.getFunctionId(), qoS, taskType, null, Long.valueOf((((long) Math.max(1, setting.getAttempts())) * ((long) callTimeoutMs)) + 5000), null, null, null)).onResult(new TaskResultCallback() { // from class: com.jingdong.jdsdk.network.dispatch.e
                @Override // com.jd.perf.boost.dispatch.task.TaskResultCallback
                public final void onResult(TaskResult taskResult) {
                    QosScheduler.lambda$submit$2(atomicBoolean, requestContext, taskResult);
                }
            });
        } catch (RuntimeException error11) {
            if (atomicBoolean.compareAndSet(false, true)) {
                requestContext.fail(new JDError(error11));
            }
        }
    }
}
