package com.jingdong.jdsdk.network.http;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.android.volley.toolbox.ContentType;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.jdsdk.network.toolbox.HttpGroupAdapter;
import com.jingdong.jdsdk.network.toolbox.HttpGroupSetting;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.jdsdk.network.toolbox.RequestBiz;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.ssl.SSLException;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/http/HttpGroupClient.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（19 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>cancel</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>isCancelled</code></td><td>0</td></tr>
 * <tr><td>3</td><td>private</td><td><code>exceptionToError</code></td><td>2</td></tr>
 * <tr><td>4</td><td>private</td><td><code>mapErrorCode</code></td><td>1</td></tr>
 * <tr><td>5</td><td>private</td><td><code>statusToError</code></td><td>1</td></tr>
 * <tr><td>6</td><td>private</td><td><code>toStandardError</code></td><td>1</td></tr>
 * <tr><td>7</td><td>private</td><td><code>toStandardResponse</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>onCancel</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>onStart</code></td><td>0</td></tr>
 * <tr><td>12</td><td>private</td><td><code>applyBody</code></td><td>2</td></tr>
 * <tr><td>13</td><td>private</td><td><code>failImmediately</code></td><td>3</td></tr>
 * <tr><td>14</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>15</td><td>private</td><td><code>isBodyful</code></td><td>1</td></tr>
 * <tr><td>16</td><td>private</td><td><code>isMethodSupported</code></td><td>1</td></tr>
 * <tr><td>17</td><td>private</td><td><code>toHttpSetting</code></td><td>2</td></tr>
 * <tr><td>18</td><td>private</td><td><code>toPriority</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>send</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class HttpGroupClient implements HttpClient {
    private final HttpGroupAdapter group;

    /* JADX INFO: renamed from: com.jingdong.jdsdk.network.http.HttpGroupClient$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$jingdong$jdsdk$network$http$HttpBodies$BodyType;
        static final /* synthetic */ int[] $SwitchMap$com$jingdong$jdsdk$network$http$HttpTypes$Priority;

        static {
            int[] iArr = new int[HttpBodies.BodyType.values().length];
            $SwitchMap$com$jingdong$jdsdk$network$http$HttpBodies$BodyType = iArr;
            try {
                iArr[HttpBodies.BodyType.JSON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$jingdong$jdsdk$network$http$HttpBodies$BodyType[HttpBodies.BodyType.TEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$jingdong$jdsdk$network$http$HttpBodies$BodyType[HttpBodies.BodyType.FORM_URL_ENCODED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$jingdong$jdsdk$network$http$HttpBodies$BodyType[HttpBodies.BodyType.BYTES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[HttpTypes.Priority.values().length];
            $SwitchMap$com$jingdong$jdsdk$network$http$HttpTypes$Priority = iArr2;
            try {
                iArr2[HttpTypes.Priority.CRITICAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$jingdong$jdsdk$network$http$HttpTypes$Priority[HttpTypes.Priority.HIGH.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$jingdong$jdsdk$network$http$HttpTypes$Priority[HttpTypes.Priority.LOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$jingdong$jdsdk$network$http$HttpTypes$Priority[HttpTypes.Priority.NORMAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private static final class CompletedHandle implements HttpClient.Cancellable {
        private CompletedHandle() {
        }

        @Override // com.jingdong.jdsdk.network.http.HttpClient.Cancellable
        public void cancel() {
        }

        @Override // com.jingdong.jdsdk.network.http.HttpClient.Cancellable
        public boolean isCancelled() {
            return false;
        }

        /* synthetic */ CompletedHandle(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    private static final class Holder {
        private static final HttpGroupClient INSTANCE = new HttpGroupClient(null);

        private Holder() {
        }
    }

    private static final class StandardCallback implements HttpGroup.OnStartListener, HttpGroup.OnEndListener, HttpGroup.OnErrorListener, HttpGroup.OnCancelListener, HttpClient.Cancellable {
        private final HttpClient.Callback callback;
        private final AtomicBoolean done = new AtomicBoolean();
        private volatile com.jingdong.jdsdk.network.toolbox.HttpRequest handle;
        private volatile boolean pendingCancel;

        StandardCallback(HttpClient.Callback callback) {
            this.callback = callback;
        }

        private static HttpTypes.Error exceptionToError(Throwable error2, HttpTypes.Error error) {
            while (error2 != null) {
                if (error2 instanceof SocketTimeoutException) {
                    return HttpTypes.Error.TIMEOUT;
                }
                if (error2 instanceof SSLException) {
                    return HttpTypes.Error.TLS_FAILED;
                }
                if (error2 instanceof UnknownHostException) {
                    return HttpTypes.Error.DNS_RESOLVE_FAILED;
                }
                error2 = error2.getCause();
            }
            return error;
        }

        private static HttpTypes.Error mapErrorCode(com.jingdong.jdsdk.network.toolbox.HttpError httpError) {
            int errorCode = httpError.getErrorCode();
            if (errorCode == 1) {
                return HttpTypes.Error.TIMEOUT;
            }
            if (errorCode == 4) {
                return statusToError(httpError.getResponseCode());
            }
            if (errorCode != 10) {
                return errorCode != 11 ? exceptionToError(httpError.getException(), statusToError(httpError.getResponseCode())) : HttpTypes.Error.RESPONSE_MALFORMED;
            }
            return HttpTypes.Error.REQUEST_FAILED;
        }

        private static HttpTypes.Error statusToError(int index) {
            if (index < 500 || index > 599) {
                return (index < 400 || index > 499) ? HttpTypes.Error.CONNECTION_FAILED : HttpTypes.Error.HTTP_ERROR;
            }
            return HttpTypes.Error.GATEWAY_ERROR;
        }

        private static HttpError toStandardError(com.jingdong.jdsdk.network.toolbox.HttpError httpError) {
            HttpError httpError2 = new HttpError();
            httpError2.code = mapErrorCode(httpError);
            httpError2.message = httpError.getMessage() != null ? httpError.getMessage() : String.valueOf(httpError.getException());
            com.jingdong.jdsdk.network.toolbox.HttpResponse httpResponse = httpError.getHttpResponse();
            if (httpResponse != null) {
                httpError2.response = toStandardResponse(httpResponse);
            }
            return httpError2;
        }

        private static HttpResponse toStandardResponse(com.jingdong.jdsdk.network.toolbox.HttpResponse httpResponse) {
            byte[] inputData = httpResponse.getInputData();
            if (inputData == null) {
                String string = httpResponse.getString();
                inputData = string != null ? string.getBytes(StandardCharsets.UTF_8) : new byte[0];
            }
            return new HttpResponse(httpResponse.getStatusCode(), "", httpResponse.getHeader(), inputData, httpResponse.isCache());
        }

        void bind(com.jingdong.jdsdk.network.toolbox.HttpRequest httpRequest) {
            this.handle = httpRequest;
            if (this.pendingCancel) {
                httpRequest.stop();
            }
        }

        @Override // com.jingdong.jdsdk.network.http.HttpClient.Cancellable
        public void cancel() {
            this.pendingCancel = true;
            com.jingdong.jdsdk.network.toolbox.HttpRequest httpRequest = this.handle;
            if (httpRequest != null) {
                httpRequest.stop();
            }
        }

        @Override // com.jingdong.jdsdk.network.http.HttpClient.Cancellable
        public boolean isCancelled() {
            com.jingdong.jdsdk.network.toolbox.HttpRequest httpRequest = this.handle;
            if (this.pendingCancel) {
                return true;
            }
            return httpRequest != null && httpRequest.isStop();
        }

        @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnCancelListener
        public void onCancel() {
            if (this.done.compareAndSet(false, true)) {
                this.callback.onCancel();
            }
        }

        @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
        public void onEnd(com.jingdong.jdsdk.network.toolbox.HttpResponse httpResponse) {
            if (this.done.compareAndSet(false, true)) {
                this.callback.onSuccess(toStandardResponse(httpResponse));
            }
        }

        @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
        public void onError(com.jingdong.jdsdk.network.toolbox.HttpError httpError) {
            if (this.done.compareAndSet(false, true)) {
                this.callback.onFailure(toStandardError(httpError));
            }
        }

        @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnStartListener
        public void onStart() {
            this.callback.onStart(0, Collections.emptyMap());
        }
    }

    private HttpGroupClient() {
        HttpGroupSetting httpGroupSetting = new HttpGroupSetting(null);
        httpGroupSetting.setType(2000);
        this.group = new HttpGroupAdapter(httpGroupSetting);
    }

    private void applyBody(HttpSetting httpSetting, HttpRequest httpRequest) {
        ContentType contentType;
        HttpBodies.Body body = httpRequest.body;
        if (body == null) {
            return;
        }
        int index = AnonymousClass1.$SwitchMap$com$jingdong$jdsdk$network$http$HttpBodies$BodyType[body.getType().ordinal()];
        if (index == 1 || index == 2) {
            httpSetting.setPostRawBytes(((HttpBodies.TextBody) body).getText().getBytes(StandardCharsets.UTF_8));
            contentType = ContentType.TYPE_JSON;
        } else {
            if (index != 3) {
                if (index == 4) {
                    httpSetting.setPostRawBodyBytes(((HttpBodies.BytesBody) body).getBytes());
                    return;
                }
                throw new IllegalArgumentException("Unsupported body type: " + body.getType());
            }
            Map<String, String> fields = ((HttpBodies.FormUrlEncodedBody) body).getFields();
            if (fields != null) {
                httpSetting.setMapParams(fields);
            }
            contentType = ContentType.TYPE_FORM_URL_ENCODE;
        }
        httpSetting.setRequestContentType(contentType);
    }

    private static HttpClient.Cancellable failImmediately(HttpClient.Callback callback, HttpTypes.Error error, String text2) {
        CompletedHandle completedHandle = new CompletedHandle(null);
        HttpError httpError = new HttpError();
        httpError.code = error;
        httpError.message = text2;
        callback.onFailure(httpError);
        return completedHandle;
    }

    public static HttpClient getInstance() {
        return Holder.INSTANCE;
    }

    private static boolean isBodyful(HttpTypes.Method method) {
        return method == HttpTypes.Method.POST;
    }

    private static boolean isMethodSupported(HttpTypes.Method method) {
        return method == HttpTypes.Method.GET || method == HttpTypes.Method.POST;
    }

    private HttpSetting toHttpSetting(HttpRequest httpRequest, StandardCallback standardCallback) {
        HttpSetting httpSetting = new HttpSetting();
        httpSetting.setType(2000);
        httpSetting.setListener(standardCallback);
        RequestBiz requestBiz = httpRequest.from;
        if (requestBiz == null) {
            requestBiz = RequestBiz.UNKNOWN;
        }
        httpSetting.setFromBiz(requestBiz);
        boolean flag = false;
        httpSetting.setUseUniformHeader(false);
        httpSetting.setNeedExtraStatisticParam(false);
        httpSetting.setShieldWindowPopEvents(true);
        httpSetting.setNeedRetryOnBusinessLayer(false);
        httpSetting.setEnableJdGuard(false);
        httpSetting.setForceStandardProtocol(true);
        httpSetting.setUseHttps(true);
        httpSetting.setUrl(httpRequest.url);
        httpSetting.setPost(isBodyful(httpRequest.method));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> map = httpRequest.headers;
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        httpSetting.setHeaderMap(linkedHashMap);
        applyBody(httpSetting, httpRequest);
        long value = httpRequest.timeoutMs;
        if (value > 0) {
            httpSetting.setCallTimeout((int) value);
        }
        HttpTypes.RetryPolicy retryPolicy = httpRequest.retryPolicy;
        HttpTypes.RetryPolicy retryPolicy2 = HttpTypes.RetryPolicy.EXPONENTIAL_BACKOFF;
        httpSetting.setAttempts(retryPolicy == retryPolicy2 ? httpRequest.retryCount + 1 : 1);
        if (httpRequest.retryPolicy == retryPolicy2 && httpRequest.retryCount > 0) {
            flag = true;
        }
        httpSetting.setNeedRetryOnNetworkLayer(flag);
        httpSetting.setPriority(toPriority(httpRequest.priority));
        httpSetting.setCacheMode(2);
        return httpSetting;
    }

    private static int toPriority(HttpTypes.Priority priority) {
        if (priority == null) {
            return 1000;
        }
        int index = AnonymousClass1.$SwitchMap$com$jingdong$jdsdk$network$http$HttpTypes$Priority[priority.ordinal()];
        if (index == 1) {
            return 10000;
        }
        if (index != 2) {
            return index != 3 ? 1000 : 500;
        }
        return 5000;
    }

    @Override // com.jingdong.jdsdk.network.http.HttpClient
    @NonNull
    public HttpClient.Cancellable send(@NonNull HttpRequest httpRequest, @NonNull HttpClient.Callback callback) {
        if (TextUtils.isEmpty(httpRequest.url)) {
            return failImmediately(callback, HttpTypes.Error.INVALID_URL, "url is empty");
        }
        if (!isMethodSupported(httpRequest.method)) {
            return failImmediately(callback, HttpTypes.Error.INVALID_REQUEST, "method not supported by the dispatch chain: " + httpRequest.method);
        }
        if (httpRequest.body != null && !isBodyful(httpRequest.method)) {
            return failImmediately(callback, HttpTypes.Error.INVALID_REQUEST, httpRequest.method + " must not have a request body");
        }
        StandardCallback standardCallback = new StandardCallback(callback);
        HttpSetting httpSetting = toHttpSetting(httpRequest, standardCallback);
        if (JDHttpTookit.getEngine() == null) {
            return failImmediately(callback, HttpTypes.Error.INTERNAL_ERROR, "network toolkit is not initialized");
        }
        standardCallback.bind(this.group.add(httpSetting));
        return standardCallback;
    }

    /* synthetic */ HttpGroupClient(AnonymousClass1 anonymousClass1) {
        this();
    }
}
