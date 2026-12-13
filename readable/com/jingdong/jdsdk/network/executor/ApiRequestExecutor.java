package com.jingdong.jdsdk.network.executor;

import com.android.volley.Cache;
import com.android.volley.toolbox.DiskBasedCache;
import com.jd.framework.network.pipeline.ApiPipeline;
import com.jd.framework.network.request.JDRequest;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.network.dispatch.NetworkDispatcher;
import com.jingdong.jdsdk.network.dispatch.RequestContext;
import com.jingdong.jdsdk.network.toolbox.Cancelable;
import com.jingdong.jdsdk.network.toolbox.JDResponseBaseListener;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/executor/ApiRequestExecutor.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>executePrepared</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>cancel</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>execute</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class ApiRequestExecutor implements RequestExecutor {
    private static final String NETWORK_CACHE_DIR = "network";
    private static final String RESPONSE_CACHE_DIR = "response";
    private final Cache cache;
    private final ApiPipeline pipeline;

    /* JADX INFO: Access modifiers changed from: private */
    final class Session<T> implements Runnable {
        private final RequestContext<T> context;
        private final AtomicBoolean running = new AtomicBoolean();
        private final AtomicBoolean retryRequested = new AtomicBoolean();
        private final AtomicBoolean queued = new AtomicBoolean();

        Session(RequestContext<T> requestContext) {
            this.context = requestContext;
        }

        void retry() {
            retryFromDialog();
        }

        void retryFromDialog() {
            if (this.context.isFinished()) {
                return;
            }
            if (this.running.get()) {
                this.retryRequested.set(true);
            } else if (this.queued.compareAndSet(false, true)) {
                NetworkDispatcher.getInstance().submitRetry(this.context, this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.queued.set(false);
            if (this.context.isFinished()) {
                return;
            }
            if (!this.running.compareAndSet(false, true)) {
                this.retryRequested.set(true);
                return;
            }
            while (!this.context.isFinished()) {
                try {
                    this.retryRequested.set(false);
                    ApiRequestExecutor.this.pipeline.execute(this.context.getRequest(), this.context);
                    if (!this.retryRequested.get()) {
                        break;
                    }
                } catch (Throwable error2) {
                    this.running.set(false);
                    throw error2;
                }
            }
            this.running.set(false);
            if (!this.retryRequested.get() || this.context.isFinished()) {
                return;
            }
            retryFromDialog();
        }
    }

    public ApiRequestExecutor() {
        DiskBasedCache diskBasedCache = new DiskBasedCache(new File(new File(JDHttpTookit.getEngine().getApplicationContext().getCacheDir(), "network"), RESPONSE_CACHE_DIR), 5242880);
        this.cache = diskBasedCache;
        this.pipeline = new ApiPipeline(diskBasedCache);
    }

    private <T> void executePrepared(final RequestContext<T> requestContext) {
        JDRequest<T> request = requestContext.getRequest();
        if (!(request.getResponseListener() instanceof JDResponseBaseListener)) {
            throw new IllegalStateException("API requires a business response listener");
        }
        JDResponseBaseListener jDResponseBaseListener = (JDResponseBaseListener) request.getResponseListener();
        request.innerCancelableObj = new Cancelable() { // from class: com.jingdong.jdsdk.network.executor.a
            @Override // com.jingdong.jdsdk.network.toolbox.Cancelable
            public final void cancel() {
                requestContext.cancel();
            }
        };
        final Session session = new Session(requestContext);
        jDResponseBaseListener.configureDispatch(new Runnable() { // from class: com.jingdong.jdsdk.network.executor.b
            @Override // java.lang.Runnable
            public final void run() {
                session.retry();
            }
        }, new Runnable() { // from class: com.jingdong.jdsdk.network.executor.c
            @Override // java.lang.Runnable
            public final void run() {
                session.retryFromDialog();
            }
        }, this.cache, new Runnable() { // from class: com.jingdong.jdsdk.network.executor.d
            @Override // java.lang.Runnable
            public final void run() {
                requestContext.finish();
            }
        });
        session.run();
    }

    @Override // com.jingdong.jdsdk.network.executor.RequestExecutor
    public void execute(RequestContext<?> requestContext) {
        if (requestContext == null || requestContext.getRequest() == null) {
            throw new IllegalArgumentException("Prepared request is required");
        }
        executePrepared(requestContext);
    }
}
