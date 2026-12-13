package com.jingdong.jdsdk.network.dispatch;

import com.jd.framework.network.JDResponseListener;
import com.jd.framework.network.client.CancelHandle;
import com.jd.framework.network.error.JDError;
import com.jd.framework.network.request.JDRequest;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpRequest;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/dispatch/RequestContext.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（10 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>bindCancel</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>cancel</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>fail</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>finish</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getHttpRequest</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getRequest</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getSetting</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>isCanceled</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>isFinished</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>setRequest</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class RequestContext<T> implements CancelHandle {
    private CancelHandle cancelHandle;
    private volatile boolean canceled;
    private final AtomicBoolean finished;
    private HttpRequest httpRequest;
    private volatile JDRequest<T> request;
    private final HttpSetting setting;

    public RequestContext(HttpRequest httpRequest) {
        this(httpRequest == null ? null : httpRequest.getHttpSetting());
        this.httpRequest = httpRequest;
    }

    public void bindCancel(CancelHandle cancelHandle) {
        boolean flag;
        if (cancelHandle == null) {
            throw new IllegalArgumentException("handle == null");
        }
        synchronized (this) {
            try {
                flag = this.canceled;
                if (!flag && !this.finished.get()) {
                    this.cancelHandle = cancelHandle;
                }
            } catch (Throwable error2) {
                throw error2;
            }
        }
        if (flag) {
            cancelHandle.cancel();
        }
    }

    @Override // com.jd.framework.network.client.CancelHandle
    public void cancel() {
        boolean zCompareAndSet;
        synchronized (this) {
            if (!this.canceled && !this.finished.get()) {
                this.canceled = true;
                CancelHandle cancelHandle = this.cancelHandle;
                this.cancelHandle = null;
                if (cancelHandle != null) {
                    try {
                        cancelHandle.cancel();
                    } finally {
                        if (this.finished.compareAndSet(false, true)) {
                            JDRequest<T> jDRequest = this.request;
                            if (jDRequest != null) {
                                JDResponseListener<T> responseListener = jDRequest.getResponseListener();
                                if (responseListener != null) {
                                    responseListener.onCancel();
                                }
                            } else {
                                this.setting.onCancel();
                            }
                        }
                    }
                }
                if (zCompareAndSet) {
                    if (this.request == null) {
                        return;
                    }
                }
            }
        }
    }

    public void fail(JDError jDError) {
        if (this.canceled || !this.finished.compareAndSet(false, true)) {
            return;
        }
        this.setting.onError(new HttpError(jDError));
    }

    public void finish() {
        this.finished.compareAndSet(false, true);
    }

    public HttpRequest getHttpRequest() {
        return this.httpRequest;
    }

    public JDRequest<T> getRequest() {
        return this.request;
    }

    public HttpSetting getSetting() {
        return this.setting;
    }

    public boolean isCanceled() {
        return this.canceled;
    }

    public boolean isFinished() {
        return this.finished.get();
    }

    public void setRequest(JDRequest<T> jDRequest) {
        if (jDRequest == null) {
            throw new IllegalArgumentException("request == null");
        }
        this.request = jDRequest;
    }

    public RequestContext(HttpSetting httpSetting) {
        this.finished = new AtomicBoolean();
        if (httpSetting == null) {
            throw new IllegalArgumentException("setting == null");
        }
        this.setting = httpSetting;
    }
}
