package com.jingdong.jdsdk.network.toolbox;

import com.jd.framework.network.error.JDError;
import com.jingdong.sdk.oklog.OKLog;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/NetworkSyncExecutor.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`onEndListener`。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>3</td><td>private</td><td><code>callSync</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>newInstance</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>updateError</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>updateResponse</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>syncExecute</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class NetworkSyncExecutor {
    private static final String TAG = "NetworkSyncExecutor";
    private HttpError httpError;
    private HttpResponse httpResponse;
    private final CountDownLatch latch = new CountDownLatch(1);
    private boolean isCompleted = false;
    private final int DEFAULT_SYNC_CALL_TIMEOUT = 10;

    private class OnEndListenerWrapper implements HttpGroup.OnEndListener {
        public final HttpGroup.OnEndListener onEndListener;

        public OnEndListenerWrapper(HttpGroup.OnEndListener onEndListener) {
            this.onEndListener = onEndListener;
        }

        @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
        public void onEnd(HttpResponse httpResponse) {
            NetworkSyncExecutor.this.updateResponse(httpResponse);
        }
    }

    private class OnErrorListenerWrapper implements HttpGroup.OnErrorListener {
        public final HttpGroup.OnErrorListener onEndListener;

        public OnErrorListenerWrapper(HttpGroup.OnErrorListener onErrorListener) {
            this.onEndListener = onErrorListener;
        }

        @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
        public void onError(HttpError httpError) {
            NetworkSyncExecutor.this.updateError(httpError);
        }
    }

    private HttpResponse callSync(long value, TimeUnit timeUnit) throws HttpError {
        try {
            if (this.latch.await(value, timeUnit)) {
                HttpError httpError = this.httpError;
                if (httpError == null) {
                    return this.httpResponse;
                }
                throw httpError;
            }
            throw new HttpError(new JDError("Network callSync timeout after " + value + " " + timeUnit));
        } catch (InterruptedException error11) {
            throw new HttpError(new RuntimeException(error11));
        }
    }

    public static NetworkSyncExecutor newInstance() {
        return new NetworkSyncExecutor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateError(HttpError httpError) {
        if (this.isCompleted) {
            return;
        }
        this.httpError = httpError;
        this.isCompleted = true;
        this.latch.countDown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateResponse(HttpResponse httpResponse) {
        if (this.isCompleted) {
            return;
        }
        this.httpResponse = httpResponse;
        this.isCompleted = true;
        this.latch.countDown();
    }

    public HttpResponse syncExecute(HttpGroup httpGroup, HttpSetting httpSetting) throws HttpError {
        long jCurrentTimeMillis = System.currentTimeMillis();
        httpSetting.setCallbackInMultiMode(true);
        httpSetting.setListener(new OnEndListenerWrapper(httpSetting.getOnEndListener()));
        httpSetting.setListener(new OnErrorListenerWrapper(httpSetting.getOnErrorListener()));
        httpGroup.add(httpSetting);
        HttpResponse httpResponseCallSync = callSync(10L, TimeUnit.SECONDS);
        if (OKLog.D) {
            OKLog.d(TAG, "id:" + httpSetting.getId() + " url:" + httpSetting.getUrl() + " cost:" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
        }
        return httpResponseCallSync;
    }
}
