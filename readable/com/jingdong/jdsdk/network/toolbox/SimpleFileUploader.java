package com.jingdong.jdsdk.network.toolbox;

import android.text.TextUtils;
import com.jd.framework.json.JDJSON;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.utils.JSONObjectProxy;
import com.jingdong.sdk.oklog.OKLog;
import com.taro.core.react.animated.InterpolationAnimatedNode;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import okhttp3.CacheControl;
import okhttp3.Call;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/SimpleFileUploader.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`source`、`uploadPath`、`url`。
 *
 * <h3>成员方法（16 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getCall</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>newInstance</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>addHeader</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>build</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>byteSource</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>filePath</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>method</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>multipartRequest</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>url</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getExceptionReporter</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>setUploadExceptionReporter</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>cancel</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>upload</code></td><td>2</td></tr>
 * <tr><td>16</td><td>public</td><td><code>upload</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class SimpleFileUploader {
    private static final String BOUNDARY = "Boundary-b1ed-4060-99b9-fca7ff59c113";
    private static final int DEFAULT_HTTP_CONNECT_TIMEOUT = 15000;
    private static final int DEFAULT_HTTP_READ_TIMEOUT = 20000;
    private static final int DEFAULT_HTTP_WRITE_TIMEOUT = 25000;
    private static final String ENTER = "\r\n";
    private static final int READ_TIMEOUT = 5000;
    private static final String TAG = "SimpleFileUploader";
    private static final int THREAD_NUM = 4;
    protected static String cookies;
    private static IExceptionReporter exceptionReporter;
    private static ExecutorService executorService;
    private static SimpleFileUploader instance;
    private final OkHttpClient okHttpClient;

    public interface IExceptionReporter {
        void reportUploadException(String text2, int index, int index12, Exception exc);

        void reportUploadSuccessRate(String text2, int index, boolean flag);
    }

    public static class OkHttpUploadRunnable implements Runnable {
        private static final int TYPE_IMAGE = 0;
        private static final int TYPE_VEDIO = 1;
        private Call call;
        private final OkHttpClient client;
        private final byte[] dataSource;
        private final String filePath;
        private final HashMap<String, String> header;
        private final HttpGroup.OnAllListener listener;
        private final int method;
        private final String requestUrl;
        private int type;
        private final boolean useMultiPartRequest;

        public OkHttpUploadRunnable(UploadRequest uploadRequest, OkHttpClient okHttpClient, HttpGroup.OnAllListener onAllListener) {
            this.type = -1;
            this.requestUrl = uploadRequest.url;
            this.filePath = uploadRequest.uploadPath;
            HashMap<String, String> map = uploadRequest.header;
            this.header = map;
            this.dataSource = uploadRequest.source;
            this.listener = onAllListener;
            this.client = okHttpClient;
            this.type = TextUtils.equals(map.get("type"), "0") ? 0 : 1;
            this.useMultiPartRequest = uploadRequest.useMultiPartRequest;
            this.method = uploadRequest.method;
        }

        public Call getCall() {
            RequestBody requestBodyCreate;
            Request.Builder builderCacheControl;
            if (this.type == 0) {
                if (this.call == null) {
                    if (TextUtils.isEmpty(this.requestUrl) || (this.dataSource == null && TextUtils.isEmpty(this.filePath))) {
                        if (OKLog.D) {
                            OKLog.e(SimpleFileUploader.TAG, "[upload image error] input param mustn't be null, request url or byte source is null");
                        }
                        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("参数不合法，上传url或本地文件路径为空");
                        if (SimpleFileUploader.getExceptionReporter() != null) {
                            SimpleFileUploader.getExceptionReporter().reportUploadException(this.requestUrl, 0, 0, illegalArgumentException);
                        }
                        HttpGroup.OnAllListener onAllListener = this.listener;
                        if (onAllListener != null) {
                            onAllListener.onError(new HttpError(illegalArgumentException));
                        }
                        return null;
                    }
                    try {
                        new URL(this.requestUrl);
                        MediaType mediaType = MediaType.parse("image/jpg");
                        byte[] bytes = this.dataSource;
                        RequestBody requestBodyCreate2 = (bytes == null || bytes.length <= 0) ? RequestBody.create(mediaType, new File(this.filePath)) : RequestBody.create(mediaType, bytes);
                        builderCacheControl = new Request.Builder().url(this.requestUrl).cacheControl(CacheControl.FORCE_NETWORK);
                        int index = this.method;
                        if (index == 1) {
                            builderCacheControl.post(requestBodyCreate2);
                        } else if (index == 2) {
                            builderCacheControl.put(requestBodyCreate2);
                        }
                        if (TextUtils.isEmpty(SimpleFileUploader.cookies)) {
                            SimpleFileUploader.cookies = JDHttpTookit.getEngine().getLoginUserControllerImpl().getCookie();
                        }
                        if (!TextUtils.isEmpty(SimpleFileUploader.cookies)) {
                            builderCacheControl.addHeader("Cookie", SimpleFileUploader.cookies);
                        }
                        HashMap<String, String> map = this.header;
                        if (map != null && !map.isEmpty()) {
                            for (String text2 : this.header.keySet()) {
                                builderCacheControl.addHeader(text2, this.header.get(text2));
                                if (OKLog.D) {
                                    OKLog.d(SimpleFileUploader.TAG, text2 + " : " + this.header.get(text2));
                                }
                            }
                        }
                        this.call = this.client.newCall(builderCacheControl.build());
                    } catch (MalformedURLException unused) {
                        if (OKLog.D) {
                            OKLog.e(SimpleFileUploader.TAG, "[upload image error] requestUrl format error!");
                        }
                        IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("url格式非法");
                        if (SimpleFileUploader.getExceptionReporter() != null) {
                            SimpleFileUploader.getExceptionReporter().reportUploadException(this.requestUrl, 0, 0, illegalArgumentException2);
                        }
                        HttpGroup.OnAllListener onAllListener2 = this.listener;
                        if (onAllListener2 != null) {
                            onAllListener2.onError(new HttpError(illegalArgumentException2));
                        }
                        return null;
                    }
                }
            } else if (this.call == null) {
                if (TextUtils.isEmpty(this.requestUrl) || (TextUtils.isEmpty(this.filePath) && this.dataSource == null)) {
                    if (OKLog.D) {
                        OKLog.e(SimpleFileUploader.TAG, "input param mustn't be null!");
                    }
                    IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException("参数不合法，上传url或本地文件路径为空");
                    if (SimpleFileUploader.getExceptionReporter() != null) {
                        SimpleFileUploader.getExceptionReporter().reportUploadException(this.requestUrl, 1, 0, illegalArgumentException3);
                    }
                    HttpGroup.OnAllListener onAllListener3 = this.listener;
                    if (onAllListener3 != null) {
                        onAllListener3.onError(new HttpError(illegalArgumentException3));
                    }
                    return null;
                }
                try {
                    new URL(this.requestUrl);
                    MediaType mediaType2 = MediaType.parse("application/octet-stream");
                    if (TextUtils.isEmpty(this.filePath)) {
                        requestBodyCreate = RequestBody.create(mediaType2, this.dataSource);
                    } else {
                        File file = new File(this.filePath);
                        if (!file.exists()) {
                            return null;
                        }
                        requestBodyCreate = RequestBody.create(mediaType2, file);
                    }
                    if (this.useMultiPartRequest) {
                        requestBodyCreate = new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("video_file", "file", requestBodyCreate).addFormDataPart("parameter", "hifreud").build();
                    }
                    builderCacheControl = new Request.Builder().url(this.requestUrl).addHeader("Accept-Encoding", InterpolationAnimatedNode.EXTRAPOLATE_TYPE_IDENTITY).cacheControl(CacheControl.FORCE_NETWORK);
                    int index12 = this.method;
                    if (index12 == 1) {
                        builderCacheControl.post(requestBodyCreate);
                    } else if (index12 == 2) {
                        builderCacheControl.put(requestBodyCreate);
                    }
                    if (TextUtils.isEmpty(SimpleFileUploader.cookies)) {
                        SimpleFileUploader.cookies = JDHttpTookit.getEngine().getLoginUserControllerImpl().getCookie();
                    }
                    if (!TextUtils.isEmpty(SimpleFileUploader.cookies)) {
                        builderCacheControl.addHeader("Cookie", SimpleFileUploader.cookies);
                    }
                    HashMap<String, String> map2 = this.header;
                    if (map2 != null && !map2.isEmpty()) {
                        for (String text22 : this.header.keySet()) {
                            builderCacheControl.addHeader(text22, this.header.get(text22));
                            if (OKLog.D) {
                                OKLog.d(SimpleFileUploader.TAG, text22 + " : " + this.header.get(text22));
                            }
                        }
                    }
                    this.call = this.client.newCall(builderCacheControl.build());
                } catch (MalformedURLException unused2) {
                    if (OKLog.D) {
                        OKLog.e(SimpleFileUploader.TAG, "requestUrl format error!");
                    }
                    IllegalArgumentException illegalArgumentException4 = new IllegalArgumentException("url格式非法");
                    if (SimpleFileUploader.getExceptionReporter() != null) {
                        SimpleFileUploader.getExceptionReporter().reportUploadException(this.requestUrl, 1, 0, illegalArgumentException4);
                    }
                    HttpGroup.OnAllListener onAllListener4 = this.listener;
                    if (onAllListener4 != null) {
                        onAllListener4.onError(new HttpError(illegalArgumentException4));
                    }
                    return null;
                }
            }
            return this.call;
        }

        /* JADX WARN: Code duplicated, block: B:100:0x01c8  */
        /* JADX WARN: Code duplicated, block: B:107:0x01a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:119:? A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:95:0x01b7  */
        @Override // java.lang.Runnable
        public void run() throws Throwable {
            Throwable error2;
            Response responseExecute;
            ResponseBody responseBodyBody;
            String strString;
            ResponseBody responseBody = null;
            responseBody = null;
            ResponseBody responseBody2 = null;
            responseBody = null;
            Response response = null;
            try {
                if (this.call == null) {
                    this.call = getCall();
                }
                if (OKLog.D) {
                    OKLog.d(SimpleFileUploader.TAG, "start upload file...");
                }
                HttpGroup.OnAllListener onAllListener = this.listener;
                if (onAllListener != null) {
                    onAllListener.onStart();
                }
                responseExecute = this.call.execute();
                try {
                    if (responseExecute.isSuccessful()) {
                        responseBodyBody = responseExecute.body();
                        if (responseBodyBody != null) {
                            try {
                                strString = responseBodyBody.string();
                            } catch (Exception error11) {
                                error = error11;
                                response = responseExecute;
                                try {
                                    if (OKLog.D) {
                                        OKLog.e(SimpleFileUploader.TAG, "Exception : " + error.getMessage());
                                    }
                                    if (SimpleFileUploader.getExceptionReporter() != null) {
                                        SimpleFileUploader.getExceptionReporter().reportUploadException(this.requestUrl, this.type, response != null ? response.code() : 0, error);
                                    }
                                    HttpGroup.OnAllListener onAllListener2 = this.listener;
                                    if (onAllListener2 != null) {
                                        onAllListener2.onError(new HttpError(error));
                                    }
                                    if (responseBodyBody != null) {
                                        try {
                                            responseBodyBody.close();
                                        } catch (Exception error12) {
                                            OKLog.e(SimpleFileUploader.TAG, "Exception when closing response body", error12);
                                        }
                                    }
                                    if (SimpleFileUploader.getExceptionReporter() != null) {
                                        SimpleFileUploader.getExceptionReporter().reportUploadSuccessRate(this.requestUrl, this.type, response != null && response.isSuccessful());
                                        return;
                                    }
                                    return;
                                } catch (Throwable error3) {
                                    responseExecute = response;
                                    responseBody = responseBodyBody;
                                    error2 = error3;
                                    if (responseBody != null) {
                                        try {
                                            responseBody.close();
                                        } catch (Exception error13) {
                                            OKLog.e(SimpleFileUploader.TAG, "Exception when closing response body", error13);
                                        }
                                    }
                                    if (SimpleFileUploader.getExceptionReporter() != null) {
                                        throw error2;
                                    }
                                    SimpleFileUploader.getExceptionReporter().reportUploadSuccessRate(this.requestUrl, this.type, responseExecute == null && responseExecute.isSuccessful());
                                    throw error2;
                                }
                            } catch (Throwable error4) {
                                error2 = error4;
                                responseBody = responseBodyBody;
                                if (responseBody != null) {
                                    responseBody.close();
                                }
                                if (SimpleFileUploader.getExceptionReporter() != null) {
                                    throw error2;
                                }
                                SimpleFileUploader.getExceptionReporter().reportUploadSuccessRate(this.requestUrl, this.type, responseExecute == null && responseExecute.isSuccessful());
                                throw error2;
                            }
                        } else {
                            strString = null;
                        }
                        OKLog.d(SimpleFileUploader.TAG, "upload succeed! response message : " + strString);
                        if (this.listener != null) {
                            HttpResponse httpResponse = new HttpResponse(null);
                            httpResponse.setCode(responseExecute.code());
                            httpResponse.setString(strString);
                            if (!TextUtils.isEmpty(strString)) {
                                if (this.type == 0) {
                                    httpResponse.setFastJsonArray(JDJSON.parseArray(strString));
                                } else {
                                    httpResponse.setJsonObject(new JSONObjectProxy(new JSONObject(strString)));
                                }
                            }
                            this.listener.onEnd(httpResponse);
                        }
                        responseBody2 = responseBodyBody;
                    } else {
                        Exception exc = new Exception("upload error code " + responseExecute);
                        if (SimpleFileUploader.getExceptionReporter() != null) {
                            SimpleFileUploader.getExceptionReporter().reportUploadException(this.requestUrl, this.type, responseExecute.code(), exc);
                        }
                        HttpGroup.OnAllListener onAllListener3 = this.listener;
                        if (onAllListener3 != null) {
                            onAllListener3.onError(new HttpError(exc));
                        }
                        if (OKLog.D) {
                            OKLog.e(SimpleFileUploader.TAG, "Exception occured : " + responseExecute.message());
                        }
                    }
                    if (responseBody2 != null) {
                        try {
                            responseBody2.close();
                        } catch (Exception error14) {
                            OKLog.e(SimpleFileUploader.TAG, "Exception when closing response body", error14);
                        }
                    }
                    if (SimpleFileUploader.getExceptionReporter() != null) {
                        SimpleFileUploader.getExceptionReporter().reportUploadSuccessRate(this.requestUrl, this.type, responseExecute.isSuccessful());
                    }
                } catch (Exception error15) {
                    responseBodyBody = null;
                    response = responseExecute;
                    error = error15;
                } catch (Throwable error5) {
                    error2 = error5;
                }
            } catch (Exception error16) {
                error = error16;
                responseBodyBody = null;
            } catch (Throwable error6) {
                error2 = error6;
                responseExecute = null;
            }
        }
    }

    public static class UploadRequest {
        public HashMap<String, String> header;
        public int method;
        public byte[] source;
        public String uploadPath;
        public String url;
        public boolean useMultiPartRequest;

        public static class Builder {
            public byte[] source;
            private String uploadPath;
            private String url;
            public boolean useMultiPartRequest = true;
            public int method = 1;
            private final HashMap<String, String> header = new HashMap<>();

            private Builder() {
            }

            public static Builder newInstance() {
                return new Builder();
            }

            public Builder addHeader(String text2, String text22) {
                if (!TextUtils.isEmpty(text2) && !TextUtils.isEmpty(text22)) {
                    this.header.put(text2, text22);
                }
                return this;
            }

            public UploadRequest build() {
                return new UploadRequest(this);
            }

            public Builder byteSource(byte[] bytes) {
                this.source = bytes;
                return this;
            }

            public Builder filePath(String text2) {
                this.uploadPath = text2;
                return this;
            }

            public Builder method(int index) {
                this.method = index;
                return this;
            }

            public Builder multipartRequest(boolean flag) {
                this.useMultiPartRequest = flag;
                return this;
            }

            public Builder url(String text2) {
                this.url = text2;
                return this;
            }
        }

        private UploadRequest(Builder builder) {
            this.header = builder.header;
            this.url = builder.url;
            this.uploadPath = builder.uploadPath;
            this.source = builder.source;
            this.useMultiPartRequest = builder.useMultiPartRequest;
            this.method = builder.method;
        }
    }

    private SimpleFileUploader() {
        executorService = Executors.newFixedThreadPool(4);
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.okHttpClient = builder.connectTimeout(15000L, timeUnit).readTimeout(20000L, timeUnit).writeTimeout(25000L, timeUnit).followRedirects(false).followSslRedirects(false).build();
    }

    public static IExceptionReporter getExceptionReporter() {
        return exceptionReporter;
    }

    public static SimpleFileUploader getInstance() {
        if (instance == null) {
            synchronized (SimpleFileUploader.class) {
                try {
                    if (instance == null) {
                        instance = new SimpleFileUploader();
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }
        return instance;
    }

    public static void setUploadExceptionReporter(IExceptionReporter iExceptionReporter) {
        exceptionReporter = iExceptionReporter;
    }

    @Deprecated
    public void cancel(Call call) {
        if (call == null || call.isCanceled()) {
            return;
        }
        call.cancel();
    }

    public Call upload(UploadRequest uploadRequest, HttpGroup.OnAllListener onAllListener) {
        if (uploadRequest == null || TextUtils.isEmpty(uploadRequest.url) || (TextUtils.isEmpty(uploadRequest.uploadPath) && uploadRequest.source == null)) {
            if (!OKLog.D) {
                return null;
            }
            OKLog.e(TAG, "input parameter error, give up!");
            return null;
        }
        OkHttpUploadRunnable okHttpUploadRunnable = new OkHttpUploadRunnable(uploadRequest, this.okHttpClient, onAllListener);
        Call call = okHttpUploadRunnable.getCall();
        if (call != null) {
            executorService.execute(okHttpUploadRunnable);
        }
        return call;
    }

    public Call upload(String text2, String text22, HttpGroup.OnAllListener onAllListener) {
        OkHttpUploadRunnable okHttpUploadRunnable = new OkHttpUploadRunnable(UploadRequest.Builder.newInstance().url(text2).filePath(text22).build(), this.okHttpClient, onAllListener);
        Call call = okHttpUploadRunnable.getCall();
        if (call != null) {
            executorService.execute(okHttpUploadRunnable);
        }
        return call;
    }
}
