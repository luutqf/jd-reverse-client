package com.jingdong.jdsdk.network.dispatch;

import com.jd.framework.network.error.JDError;
import com.jd.framework.network.request.JDAdRequest;
import com.jd.framework.network.request.JDFileRequest;
import com.jd.framework.network.request.JDRequest;
import com.jd.framework.network.request.JDSSERequest;
import com.jingdong.jdsdk.network.executor.ApiRequestExecutor;
import com.jingdong.jdsdk.network.executor.RequestExecutor;
import com.jingdong.jdsdk.network.toolbox.HttpRequest;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/dispatch/NetworkDispatcher.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（6 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>execute</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>initialize</code></td><td>4</td></tr>
 * <tr><td>4</td><td>public</td><td><code>dispatch</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>submitRetry</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class NetworkDispatcher {
    private static volatile NetworkDispatcher instance;
    private final RequestExecutor adExecutor;
    private final RequestExecutor apiExecutor;
    private final RequestExecutor downloadExecutor;
    private final RequestExecutor streamExecutor;
    private final QosScheduler scheduler = new QosScheduler();
    private final RequestFactory factory = new RequestFactory();

    private NetworkDispatcher(RequestExecutor requestExecutor) {
        this.apiExecutor = requestExecutor;
        RequestExecutor requestExecutor2 = new RequestExecutor() { // from class: com.jingdong.jdsdk.network.dispatch.b
            @Override // com.jingdong.jdsdk.network.executor.RequestExecutor
            public final void execute(RequestContext requestContext) {
                NetworkDispatcher.lambda$new$0(requestContext);
            }
        };
        this.adExecutor = requestExecutor2;
        this.streamExecutor = requestExecutor2;
        this.downloadExecutor = requestExecutor2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: execute, reason: merged with bridge method [inline-methods] */
    public <T> void lambda$dispatch$1(RequestContext<T> requestContext) {
        try {
            JDRequest<T> jDRequestCreate = this.factory.create(requestContext);
            if (requestContext.isCanceled()) {
                return;
            }
            if (jDRequestCreate == null) {
                throw new IllegalStateException("RequestFactory returned null");
            }
            requestContext.setRequest(jDRequestCreate);
            if (requestContext.isCanceled()) {
                return;
            }
            if (jDRequestCreate instanceof JDFileRequest) {
                this.downloadExecutor.execute(requestContext);
                return;
            }
            if (jDRequestCreate instanceof JDSSERequest) {
                this.streamExecutor.execute(requestContext);
            } else if (jDRequestCreate instanceof JDAdRequest) {
                this.adExecutor.execute(requestContext);
            } else {
                this.apiExecutor.execute(requestContext);
            }
        } catch (JDError error11) {
            requestContext.fail(error11);
        } catch (Throwable error2) {
            requestContext.fail(new JDError(error2));
        }
    }

    public static NetworkDispatcher getInstance() {
        NetworkDispatcher networkDispatcher = instance;
        if (networkDispatcher == null) {
            synchronized (NetworkDispatcher.class) {
                try {
                    networkDispatcher = instance;
                    if (networkDispatcher == null) {
                        networkDispatcher = new NetworkDispatcher(new ApiRequestExecutor());
                        instance = networkDispatcher;
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }
        return networkDispatcher;
    }

    public static synchronized void initialize(RequestExecutor requestExecutor, RequestExecutor requestExecutor2, RequestExecutor requestExecutor3, RequestExecutor requestExecutor4) {
        if (instance != null) {
            throw new IllegalStateException("NetworkDispatcher is already initialized");
        }
        if (requestExecutor == null || requestExecutor2 == null || requestExecutor3 == null || requestExecutor4 == null) {
            throw new IllegalArgumentException("Dispatcher dependencies are required");
        }
        instance = new NetworkDispatcher(requestExecutor, requestExecutor2, requestExecutor3, requestExecutor4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$0(RequestContext requestContext) {
        requestContext.fail(new JDError("Executor is not implemented for this request type"));
    }

    public <T> RequestContext<T> dispatch(HttpRequest httpRequest) {
        if (httpRequest == null) {
            throw new IllegalArgumentException("httpRequest == null");
        }
        final RequestContext<T> requestContext = new RequestContext<>(httpRequest);
        httpRequest.setDispatchCancelHandle(requestContext);
        if (httpRequest.isStop()) {
            requestContext.cancel();
            return requestContext;
        }
        this.scheduler.submit(requestContext, new Runnable() { // from class: com.jingdong.jdsdk.network.dispatch.a
            @Override // java.lang.Runnable
            public final void run() {
                this.field40379.lambda$dispatch$1(requestContext);
            }
        });
        return requestContext;
    }

    public void submitRetry(RequestContext<?> requestContext, Runnable runnable) {
        this.scheduler.submit(requestContext, runnable);
    }

    private NetworkDispatcher(RequestExecutor requestExecutor, RequestExecutor requestExecutor2, RequestExecutor requestExecutor3, RequestExecutor requestExecutor4) {
        this.apiExecutor = requestExecutor;
        this.adExecutor = requestExecutor2;
        this.streamExecutor = requestExecutor3;
        this.downloadExecutor = requestExecutor4;
    }
}
