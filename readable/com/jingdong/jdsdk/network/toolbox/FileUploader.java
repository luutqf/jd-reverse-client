package com.jingdong.jdsdk.network.toolbox;

import android.text.TextUtils;
import com.jd.framework.json.JDJSON;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.jdsdk.utils.JSONObjectProxy;
import com.jingdong.sdk.oklog.OKLog;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import okhttp3.CacheControl;
import okhttp3.Call;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSink;
import okio.Okio;
import okio.Source;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/FileUploader.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`METHOD_POST`、`METHOD_PUT`。
 *
 * <h3>成员方法（44 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getData</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getFilePath</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getContentLength</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getContentType</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getProvider</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getFileName</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getName</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>isFile</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>isStream</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><codeaddFormField</code></td><td>2</td></tr>
 * <tr><td>11</td><td>public</td><td><code>addPart</code></td><td>2</td></tr>
 * <tr><td>12</td><td>public</td><td><codegetFormFields</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>getParts</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>addPart</code></td><td>5</td></tr>
 * <tr><td>15</td><td>public</td><td><code>addPart</code></td><td>4</td></tr>
 * <tr><td>16</td><td>public</td><td><code>addPart</code></td><td>3</td></tr>
 * <tr><td>17</td><td>public</td><td><code>addHeader</code></td><td>2</td></tr>
 * <tr><td>18</td><td>public</td><td><code>build</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>from</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>listener</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>method</code></td><td>1</td></tr>
 * <tr><td>22</td><td>public</td><td><code>retryCount</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>timeoutMs</code></td><td>1</td></tr>
 * <tr><td>24</td><td>public</td><td><code>getBody</code></td><td>0</td></tr>
 * <tr><td>25</td><td>public</td><td><code>getFrom</code></td><td>0</td></tr>
 * <tr><td>26</td><td>public</td><td><code>getHeaders</code></td><td>0</td></tr>
 * <tr><td>27</td><td>public</td><td><code>getListener</code></td><td>0</td></tr>
 * <tr><td>28</td><td>public</td><td><code>getMethod</code></td><td>0</td></tr>
 * <tr><td>29</td><td>public</td><td><code>getRetryCount</code></td><td>0</td></tr>
 * <tr><td>30</td><td>public</td><td><code>getTimeoutMs</code></td><td>0</td></tr>
 * <tr><td>31</td><td>public</td><td><code>getUrl</code></td><td>0</td></tr>
 * <tr><td>32</td><td>private</td><td><code>createRequestBody</code></td><td>1</td></tr>
 * <tr><td>33</td><td>private</td><td><code>createStreamingRequestBody</code></td><td>3</td></tr>
 * <tr><td>34</td><td>public</td><td><code>contentLength</code></td><td>0</td></tr>
 * <tr><td>35</td><td>public</td><td><code>contentType</code></td><td>0</td></tr>
 * <tr><td>36</td><td>public</td><td><code>writeTo</code></td><td>1</td></tr>
 * <tr><td>37</td><td>public</td><td><code>cancel</code></td><td>0</td></tr>
 * <tr><td>38</td><td>public</td><td><code>isCancelled</code></td><td>0</td></tr>
 * <tr><td>39</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>40</td><td>public</td><td><code>buildHttpError</code></td><td>1</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 4 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class FileUploader {
    private static final int DEFAULT_HTTP_CONNECT_TIMEOUT = 15000;
    private static final int DEFAULT_HTTP_READ_TIMEOUT = 20000;
    private static final int DEFAULT_HTTP_WRITE_TIMEOUT = 25000;
    public static final int METHOD_POST = 1;
    public static final int METHOD_PUT = 2;
    private static final String TAG = "FileUploader";
    private static final int THREAD_NUM = 4;
    private static IExceptionReporter exceptionReporter;
    private static ExecutorService executorService;
    private static volatile FileUploader instance;
    private final OkHttpClient okHttpClient;

    public static class BinaryBody implements Body {
        private final byte[] data;

        public BinaryBody(byte[] bytes) {
            this.data = bytes;
        }

        public byte[] getData() {
            return this.data;
        }
    }

    public interface Body {
    }

    public static class FileStreamBody implements Body {
        private final String filePath;

        public FileStreamBody(String text2) {
            this.filePath = text2;
        }

        public String getFilePath() {
            return this.filePath;
        }
    }

    public interface IExceptionReporter {
        void reportUploadException(String text2, int index, Exception exc);

        void reportUploadSuccessRate(String text2, boolean flag);
    }

    public static class InputStreamBody implements Body {
        private final long contentLength;
        private final String contentType;
        private final StreamProvider provider;

        public InputStreamBody(StreamProvider streamProvider, long value) {
            this(streamProvider, value, "application/octet-stream");
        }

        public long getContentLength() {
            return this.contentLength;
        }

        public String getContentType() {
            return this.contentType;
        }

        public StreamProvider getProvider() {
            return this.provider;
        }

        public InputStreamBody(StreamProvider streamProvider, long value, String text2) {
            this.provider = streamProvider;
            this.contentLength = value;
            this.contentType = text2;
        }
    }

    public static class MultipartBody implements Body {
        private final List<Part> parts = new ArrayList();
        private final Map<String, String> formFields = new HashMap();

        public static class Part {
            private final long contentLength;
            private final String contentType;
            private final byte[] data;
            private final String fileName;
            private final String filePath;
            private final String name;
            private final StreamProvider provider;

            public Part(String text2, String text22) {
                this.name = text2;
                this.fileName = null;
                this.filePath = text22;
                this.data = null;
                this.provider = null;
                this.contentLength = -1L;
                this.contentType = "application/octet-stream";
            }

            public long getContentLength() {
                return this.contentLength;
            }

            public String getContentType() {
                return this.contentType;
            }

            public byte[] getData() {
                return this.data;
            }

            public String getFileName() {
                return this.fileName;
            }

            public String getFilePath() {
                return this.filePath;
            }

            public String getName() {
                return this.name;
            }

            public StreamProvider getProvider() {
                return this.provider;
            }

            public boolean isFile() {
                return this.filePath != null;
            }

            public boolean isStream() {
                return this.provider != null;
            }

            public Part(String text2, String text22, String text3, StreamProvider streamProvider, long value) {
                this.name = text2;
                this.fileName = text22;
                this.contentType = text3 == null ? "application/octet-stream" : text3;
                this.data = null;
                this.filePath = null;
                this.provider = streamProvider;
                this.contentLength = value;
            }

            public Part(String text2, String text22, String text3, byte[] bytes) {
                this.name = text2;
                this.fileName = text22;
                this.contentType = text3 == null ? "application/octet-stream" : text3;
                this.data = bytes;
                this.filePath = null;
                this.provider = null;
                this.contentLength = -1L;
            }

            public Part(String text2, String text22, byte[] bytes) {
                this(text2, null, text22, bytes);
            }
        }

        public MultipartBody addFormField(String text2, String text22) {
            if (text22 != null) {
                this.formFields.put(text2, text22);
            }
            return this;
        }

        public MultipartBody addPart(String text2, String text22) {
            this.parts.add(new Part(text2, text22));
            return this;
        }

        public Map<String, String> getFormFields() {
            return Collections.unmodifiableMap(this.formFields);
        }

        public List<Part> getParts() {
            return Collections.unmodifiableList(this.parts);
        }

        public MultipartBody addPart(String text2, String text22, String text3, StreamProvider streamProvider, long value) {
            this.parts.add(new Part(text2, text22, text3, streamProvider, value));
            return this;
        }

        public MultipartBody addPart(String text2, String text22, String text3, byte[] bytes) {
            this.parts.add(new Part(text2, text22, text3, bytes));
            return this;
        }

        public MultipartBody addPart(String text2, String text22, byte[] bytes) {
            this.parts.add(new Part(text2, text22, bytes));
            return this;
        }
    }

    public interface StreamProvider {
        InputStream open() throws IOException;
    }

    public static class UploadRequest {
        private final Body body;
        private final String from;
        private final Map<String, String> headers;
        private final HttpGroup.OnUploadListener listener;
        private final int method;
        private final int retryCount;
        private final long timeoutMs;
        private final String url;

        public static class Builder {
            private final Body body;
            private HttpGroup.OnUploadListener listener;
            private final String url;
            private final Map<String, String> headers = new HashMap();
            private String from = "default";
            private long timeoutMs = 30000;
            private int retryCount = 0;
            private int method = 1;

            public Builder(String text2, Body body) {
                if (text2 == null || body == null) {
                    throw new IllegalArgumentException("URL and Body cannot be null");
                }
                this.url = text2;
                this.body = body;
            }

            public Builder addHeader(String text2, String text22) {
                this.headers.put(text2, text22);
                return this;
            }

            public UploadRequest build() {
                return new UploadRequest(this);
            }

            public Builder from(String text2) {
                this.from = text2;
                return this;
            }

            public Builder listener(HttpGroup.OnUploadListener onUploadListener) {
                this.listener = onUploadListener;
                return this;
            }

            public Builder method(int index) {
                this.method = index;
                return this;
            }

            public Builder retryCount(int index) {
                this.retryCount = index;
                return this;
            }

            public Builder timeoutMs(long value) {
                this.timeoutMs = value;
                return this;
            }
        }

        private UploadRequest(Builder builder) {
            this.url = builder.url;
            this.from = builder.from;
            this.body = builder.body;
            this.timeoutMs = builder.timeoutMs;
            this.retryCount = builder.retryCount;
            this.headers = Collections.unmodifiableMap(builder.headers);
            this.listener = builder.listener;
            this.method = builder.method;
        }

        public Body getBody() {
            return this.body;
        }

        public String getFrom() {
            return this.from;
        }

        public Map<String, String> getHeaders() {
            return this.headers;
        }

        public HttpGroup.OnUploadListener getListener() {
            return this.listener;
        }

        public int getMethod() {
            return this.method;
        }

        public int getRetryCount() {
            return this.retryCount;
        }

        public long getTimeoutMs() {
            return this.timeoutMs;
        }

        public String getUrl() {
            return this.url;
        }
    }

    public interface UploadTask {
        void cancel();

        boolean isCancelled();
    }

    public static class UploadTaskImpl implements UploadTask, Runnable {
        private Call call;
        private volatile boolean cancelled = false;
        private final OkHttpClient client;
        private final IExceptionReporter exceptionReporter;
        private final UploadRequest request;

        public UploadTaskImpl(UploadRequest uploadRequest, OkHttpClient okHttpClient, IExceptionReporter iExceptionReporter) {
            this.request = uploadRequest;
            this.client = okHttpClient;
            this.exceptionReporter = iExceptionReporter;
        }

        private RequestBody createRequestBody(Body body) {
            StringBuilder sb2;
            String text2;
            RequestBody requestBodyCreateStreamingRequestBody;
            if (body == null) {
                return null;
            }
            if (body instanceof FileStreamBody) {
                String filePath = ((FileStreamBody) body).getFilePath();
                if (TextUtils.isEmpty(filePath)) {
                    return null;
                }
                File file = new File(filePath);
                if (file.exists()) {
                    return RequestBody.create(MediaType.parse("application/octet-stream"), file);
                }
                return null;
            }
            if (body instanceof BinaryBody) {
                byte[] data = ((BinaryBody) body).getData();
                if (data == null || data.length == 0) {
                    return null;
                }
                return RequestBody.create(MediaType.parse("application/octet-stream"), data);
            }
            if (body instanceof InputStreamBody) {
                InputStreamBody inputStreamBody = (InputStreamBody) body;
                if (inputStreamBody.getProvider() == null) {
                    return null;
                }
                return createStreamingRequestBody(MediaType.parse(inputStreamBody.getContentType()), inputStreamBody.getProvider(), inputStreamBody.getContentLength());
            }
            if (!(body instanceof MultipartBody)) {
                return null;
            }
            MultipartBody multipartBody = (MultipartBody) body;
            okhttp3.MultipartBody.Builder type = new okhttp3.MultipartBody.Builder().setType(okhttp3.MultipartBody.FORM);
            Map<String, String> formFields = multipartBody.getFormFields();
            int index = 0;
            if (formFields != null) {
                for (Map.Entry<String, String> entry : formFields.entrySet()) {
                    type.addFormDataPart(entry.getKey(), entry.getValue());
                    index++;
                }
            }
            List<MultipartBody.Part> parts = multipartBody.getParts();
            if (parts != null) {
                for (MultipartBody.Part part : parts) {
                    MediaType mediaType = MediaType.parse(part.getContentType());
                    if (part.isFile()) {
                        String filePath2 = part.getFilePath();
                        if (!TextUtils.isEmpty(filePath2)) {
                            File file2 = new File(filePath2);
                            if (file2.exists()) {
                                type.addFormDataPart(part.getName(), file2.getName(), RequestBody.create(mediaType, file2));
                                index++;
                            } else if (OKLog.D) {
                                sb2 = new StringBuilder();
                                sb2.append("skip part [");
                                sb2.append(part.getName());
                                sb2.append("]: file not found: ");
                                sb2.append(filePath2);
                                OKLog.e(FileUploader.TAG, sb2.toString());
                            }
                        } else if (OKLog.D) {
                            sb2 = new StringBuilder();
                            sb2.append("skip part [");
                            sb2.append(part.getName());
                            text2 = "]: filePath is empty";
                            sb2.append(text2);
                            OKLog.e(FileUploader.TAG, sb2.toString());
                        }
                    } else if (!part.isStream()) {
                        byte[] data2 = part.getData();
                        if (data2 != null && data2.length != 0) {
                            requestBodyCreateStreamingRequestBody = RequestBody.create(mediaType, data2);
                            type.addFormDataPart(part.getName(), part.getFileName(), requestBodyCreateStreamingRequestBody);
                            index++;
                        } else if (OKLog.D) {
                            sb2 = new StringBuilder();
                            sb2.append("skip part [");
                            sb2.append(part.getName());
                            text2 = "]: byte data is empty";
                            sb2.append(text2);
                            OKLog.e(FileUploader.TAG, sb2.toString());
                        }
                    } else if (part.getProvider() != null) {
                        requestBodyCreateStreamingRequestBody = createStreamingRequestBody(mediaType, part.getProvider(), part.getContentLength());
                        type.addFormDataPart(part.getName(), part.getFileName(), requestBodyCreateStreamingRequestBody);
                        index++;
                    } else if (OKLog.D) {
                        sb2 = new StringBuilder();
                        sb2.append("skip part [");
                        sb2.append(part.getName());
                        text2 = "]: stream provider is null";
                        sb2.append(text2);
                        OKLog.e(FileUploader.TAG, sb2.toString());
                    }
                }
            }
            if (index != 0) {
                return type.build();
            }
            if (OKLog.D) {
                OKLog.e(FileUploader.TAG, "MultipartBody has no valid part");
            }
            return null;
        }

        private static RequestBody createStreamingRequestBody(final MediaType mediaType, final StreamProvider streamProvider, final long value) {
            return new RequestBody() { // from class: com.jingdong.jdsdk.network.toolbox.FileUploader.UploadTaskImpl.1
                @Override // okhttp3.RequestBody
                public long contentLength() {
                    return value;
                }

                @Override // okhttp3.RequestBody
                public MediaType contentType() {
                    return mediaType;
                }

                @Override // okhttp3.RequestBody
                public void writeTo(BufferedSink bufferedSink) throws IOException {
                    InputStream inputStreamOpen = streamProvider.open();
                    if (inputStreamOpen == null) {
                        throw new IOException("StreamProvider returned null InputStream");
                    }
                    Source source = Okio.source(inputStreamOpen);
                    try {
                        bufferedSink.writeAll(source);
                    } finally {
                        FileUploader.closeQuietly(source);
                    }
                }
            };
        }

        @Override // com.jingdong.jdsdk.network.toolbox.FileUploader.UploadTask
        public void cancel() {
            this.cancelled = true;
            Call call = this.call;
            if (call == null || call.isCanceled()) {
                return;
            }
            this.call.cancel();
        }

        @Override // com.jingdong.jdsdk.network.toolbox.FileUploader.UploadTask
        public boolean isCancelled() {
            Call call;
            return this.cancelled || ((call = this.call) != null && call.isCanceled());
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0223 A[Catch: all -> 0x0213, TryCatch #2 {all -> 0x0213, blocks: (B:91:0x01f6, B:93:0x01fa, B:96:0x0217, B:98:0x021b, B:100:0x0223, B:102:0x0229, B:104:0x022e, B:106:0x0232, B:108:0x0236, B:111:0x023d, B:112:0x0245), top: B:145:0x01f6 }] */
        /* JADX WARN: Code duplicated, block: B:101:0x0228  */
        /* JADX WARN: Code duplicated, block: B:104:0x022e A[Catch: all -> 0x0213, TryCatch #2 {all -> 0x0213, blocks: (B:91:0x01f6, B:93:0x01fa, B:96:0x0217, B:98:0x021b, B:100:0x0223, B:102:0x0229, B:104:0x022e, B:106:0x0232, B:108:0x0236, B:111:0x023d, B:112:0x0245), top: B:145:0x01f6 }] */
        /* JADX WARN: Code duplicated, block: B:112:0x0245 A[Catch: all -> 0x0213, TRY_LEAVE, TryCatch #2 {all -> 0x0213, blocks: (B:91:0x01f6, B:93:0x01fa, B:96:0x0217, B:98:0x021b, B:100:0x0223, B:102:0x0229, B:104:0x022e, B:106:0x0232, B:108:0x0236, B:111:0x023d, B:112:0x0245), top: B:145:0x01f6 }] */
        /* JADX WARN: Code duplicated, block: B:120:0x0256  */
        /* JADX WARN: Code duplicated, block: B:124:0x025f  */
        /* JADX WARN: Code duplicated, block: B:134:0x027a  */
        /* JADX WARN: Code duplicated, block: B:135:0x027c  */
        /* JADX WARN: Code duplicated, block: B:138:0x0283  */
        /* JADX WARN: Code duplicated, block: B:141:0x011c A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:143:0x024a A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:146:0x01d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:149:0x0185 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:151:0x026e A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:158:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:159:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:161:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:162:? A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:17:0x0033 A[Catch: all -> 0x001d, Exception -> 0x0021, TRY_LEAVE, TryCatch #10 {Exception -> 0x0021, all -> 0x001d, blocks: (B:9:0x0019, B:14:0x0025, B:17:0x0033, B:23:0x0052, B:24:0x0058, B:26:0x0075, B:30:0x0085, B:32:0x008d, B:33:0x0095, B:35:0x009b, B:36:0x00b1, B:27:0x0079, B:29:0x0082), top: B:154:0x0019 }] */
        /* JADX WARN: Code duplicated, block: B:20:0x0046  */
        /* JADX WARN: Code duplicated, block: B:22:0x0050 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:23:0x0052 A[Catch: all -> 0x001d, Exception -> 0x0021, TRY_ENTER, TryCatch #10 {Exception -> 0x0021, all -> 0x001d, blocks: (B:9:0x0019, B:14:0x0025, B:17:0x0033, B:23:0x0052, B:24:0x0058, B:26:0x0075, B:30:0x0085, B:32:0x008d, B:33:0x0095, B:35:0x009b, B:36:0x00b1, B:27:0x0079, B:29:0x0082), top: B:154:0x0019 }] */
        /* JADX WARN: Code duplicated, block: B:26:0x0075 A[Catch: all -> 0x001d, Exception -> 0x0021, TryCatch #10 {Exception -> 0x0021, all -> 0x001d, blocks: (B:9:0x0019, B:14:0x0025, B:17:0x0033, B:23:0x0052, B:24:0x0058, B:26:0x0075, B:30:0x0085, B:32:0x008d, B:33:0x0095, B:35:0x009b, B:36:0x00b1, B:27:0x0079, B:29:0x0082), top: B:154:0x0019 }] */
        /* JADX WARN: Code duplicated, block: B:27:0x0079 A[Catch: all -> 0x001d, Exception -> 0x0021, TryCatch #10 {Exception -> 0x0021, all -> 0x001d, blocks: (B:9:0x0019, B:14:0x0025, B:17:0x0033, B:23:0x0052, B:24:0x0058, B:26:0x0075, B:30:0x0085, B:32:0x008d, B:33:0x0095, B:35:0x009b, B:36:0x00b1, B:27:0x0079, B:29:0x0082), top: B:154:0x0019 }] */
        /* JADX WARN: Code duplicated, block: B:29:0x0082 A[Catch: all -> 0x001d, Exception -> 0x0021, TryCatch #10 {Exception -> 0x0021, all -> 0x001d, blocks: (B:9:0x0019, B:14:0x0025, B:17:0x0033, B:23:0x0052, B:24:0x0058, B:26:0x0075, B:30:0x0085, B:32:0x008d, B:33:0x0095, B:35:0x009b, B:36:0x00b1, B:27:0x0079, B:29:0x0082), top: B:154:0x0019 }] */
        /* JADX WARN: Code duplicated, block: B:32:0x008d A[Catch: all -> 0x001d, Exception -> 0x0021, TryCatch #10 {Exception -> 0x0021, all -> 0x001d, blocks: (B:9:0x0019, B:14:0x0025, B:17:0x0033, B:23:0x0052, B:24:0x0058, B:26:0x0075, B:30:0x0085, B:32:0x008d, B:33:0x0095, B:35:0x009b, B:36:0x00b1, B:27:0x0079, B:29:0x0082), top: B:154:0x0019 }] */
        /* JADX WARN: Code duplicated, block: B:35:0x009b A[Catch: all -> 0x001d, Exception -> 0x0021, LOOP:0: B:33:0x0095->B:35:0x009b, LOOP_END, TryCatch #10 {Exception -> 0x0021, all -> 0x001d, blocks: (B:9:0x0019, B:14:0x0025, B:17:0x0033, B:23:0x0052, B:24:0x0058, B:26:0x0075, B:30:0x0085, B:32:0x008d, B:33:0x0095, B:35:0x009b, B:36:0x00b1, B:27:0x0079, B:29:0x0082), top: B:154:0x0019 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x00c7 A[Catch: all -> 0x00f4, Exception -> 0x00f7, TryCatch #11 {Exception -> 0x00f7, all -> 0x00f4, blocks: (B:37:0x00c1, B:39:0x00c7, B:41:0x00e6, B:47:0x0100, B:49:0x0108, B:50:0x010d, B:51:0x0116), top: B:153:0x00c1 }] */
        /* JADX WARN: Code duplicated, block: B:41:0x00e6 A[Catch: all -> 0x00f4, Exception -> 0x00f7, TryCatch #11 {Exception -> 0x00f7, all -> 0x00f4, blocks: (B:37:0x00c1, B:39:0x00c7, B:41:0x00e6, B:47:0x0100, B:49:0x0108, B:50:0x010d, B:51:0x0116), top: B:153:0x00c1 }] */
        /* JADX WARN: Code duplicated, block: B:47:0x0100 A[Catch: all -> 0x00f4, Exception -> 0x00f7, TryCatch #11 {Exception -> 0x00f7, all -> 0x00f4, blocks: (B:37:0x00c1, B:39:0x00c7, B:41:0x00e6, B:47:0x0100, B:49:0x0108, B:50:0x010d, B:51:0x0116), top: B:153:0x00c1 }] */
        /* JADX WARN: Code duplicated, block: B:49:0x0108 A[Catch: all -> 0x00f4, Exception -> 0x00f7, TryCatch #11 {Exception -> 0x00f7, all -> 0x00f4, blocks: (B:37:0x00c1, B:39:0x00c7, B:41:0x00e6, B:47:0x0100, B:49:0x0108, B:50:0x010d, B:51:0x0116), top: B:153:0x00c1 }] */
        /* JADX WARN: Code duplicated, block: B:50:0x010d A[Catch: all -> 0x00f4, Exception -> 0x00f7, TryCatch #11 {Exception -> 0x00f7, all -> 0x00f4, blocks: (B:37:0x00c1, B:39:0x00c7, B:41:0x00e6, B:47:0x0100, B:49:0x0108, B:50:0x010d, B:51:0x0116), top: B:153:0x00c1 }] */
        /* JADX WARN: Code duplicated, block: B:51:0x0116 A[Catch: all -> 0x00f4, Exception -> 0x00f7, TRY_LEAVE, TryCatch #11 {Exception -> 0x00f7, all -> 0x00f4, blocks: (B:37:0x00c1, B:39:0x00c7, B:41:0x00e6, B:47:0x0100, B:49:0x0108, B:50:0x010d, B:51:0x0116), top: B:153:0x00c1 }] */
        /* JADX WARN: Code duplicated, block: B:58:0x012b  */
        /* JADX WARN: Code duplicated, block: B:61:0x0131 A[Catch: all -> 0x0121, Exception -> 0x0125, TryCatch #0 {all -> 0x0121, blocks: (B:53:0x011c, B:59:0x012d, B:61:0x0131, B:63:0x0148, B:64:0x0168, B:66:0x016e, B:67:0x017c, B:69:0x0185, B:71:0x0191, B:74:0x019b, B:76:0x01a8, B:81:0x01d3, B:78:0x01b6, B:80:0x01ba), top: B:141:0x011c }] */
        /* JADX WARN: Code duplicated, block: B:63:0x0148 A[Catch: all -> 0x0121, Exception -> 0x0125, TryCatch #0 {all -> 0x0121, blocks: (B:53:0x011c, B:59:0x012d, B:61:0x0131, B:63:0x0148, B:64:0x0168, B:66:0x016e, B:67:0x017c, B:69:0x0185, B:71:0x0191, B:74:0x019b, B:76:0x01a8, B:81:0x01d3, B:78:0x01b6, B:80:0x01ba), top: B:141:0x011c }] */
        /* JADX WARN: Code duplicated, block: B:66:0x016e A[Catch: all -> 0x0121, Exception -> 0x0125, LOOP:1: B:64:0x0168->B:66:0x016e, LOOP_END, TryCatch #0 {all -> 0x0121, blocks: (B:53:0x011c, B:59:0x012d, B:61:0x0131, B:63:0x0148, B:64:0x0168, B:66:0x016e, B:67:0x017c, B:69:0x0185, B:71:0x0191, B:74:0x019b, B:76:0x01a8, B:81:0x01d3, B:78:0x01b6, B:80:0x01ba), top: B:141:0x011c }] */
        /* JADX WARN: Code duplicated, block: B:71:0x0191 A[Catch: all -> 0x0121, Exception -> 0x0199, TryCatch #0 {all -> 0x0121, blocks: (B:53:0x011c, B:59:0x012d, B:61:0x0131, B:63:0x0148, B:64:0x0168, B:66:0x016e, B:67:0x017c, B:69:0x0185, B:71:0x0191, B:74:0x019b, B:76:0x01a8, B:81:0x01d3, B:78:0x01b6, B:80:0x01ba), top: B:141:0x011c }] */
        /* JADX WARN: Code duplicated, block: B:74:0x019b A[Catch: all -> 0x0121, Exception -> 0x0199, TryCatch #0 {all -> 0x0121, blocks: (B:53:0x011c, B:59:0x012d, B:61:0x0131, B:63:0x0148, B:64:0x0168, B:66:0x016e, B:67:0x017c, B:69:0x0185, B:71:0x0191, B:74:0x019b, B:76:0x01a8, B:81:0x01d3, B:78:0x01b6, B:80:0x01ba), top: B:141:0x011c }] */
        /* JADX WARN: Code duplicated, block: B:76:0x01a8 A[Catch: all -> 0x0121, Exception -> 0x0199, TRY_LEAVE, TryCatch #0 {all -> 0x0121, blocks: (B:53:0x011c, B:59:0x012d, B:61:0x0131, B:63:0x0148, B:64:0x0168, B:66:0x016e, B:67:0x017c, B:69:0x0185, B:71:0x0191, B:74:0x019b, B:76:0x01a8, B:81:0x01d3, B:78:0x01b6, B:80:0x01ba), top: B:141:0x011c }] */
        /* JADX WARN: Code duplicated, block: B:90:0x01e5  */
        /* JADX WARN: Code duplicated, block: B:93:0x01fa A[Catch: all -> 0x0213, TryCatch #2 {all -> 0x0213, blocks: (B:91:0x01f6, B:93:0x01fa, B:96:0x0217, B:98:0x021b, B:100:0x0223, B:102:0x0229, B:104:0x022e, B:106:0x0232, B:108:0x0236, B:111:0x023d, B:112:0x0245), top: B:145:0x01f6 }] */
        /* JADX WARN: Code duplicated, block: B:98:0x021b A[Catch: all -> 0x0213, TryCatch #2 {all -> 0x0213, blocks: (B:91:0x01f6, B:93:0x01fa, B:96:0x0217, B:98:0x021b, B:100:0x0223, B:102:0x0229, B:104:0x022e, B:106:0x0232, B:108:0x0236, B:111:0x023d, B:112:0x0245), top: B:145:0x01f6 }] */
        /* JADX WARN: Instruction removed from duplicated block: B:39:0x00c7, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:61:0x0131, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:93:0x01fa, please report this as an issue */
        @Override // java.lang.Runnable
        public void run() throws Throwable {
            Response responseExecute;
            ResponseBody responseBodyBody;
            IExceptionReporter iExceptionReporter;
            Call call;
            int iCode;
            RequestBody requestBodyCreateRequestBody;
            Request.Builder builderCacheControl;
            Map<String, String> headers;
            String strString;
            HttpResponse httpResponse;
            HashMap map;
            IOException iOException;
            IExceptionReporter iExceptionReporter2;
            IExceptionReporter iExceptionReporter3;
            HttpGroup.OnUploadListener listener = this.request.getListener();
            if (this.cancelled) {
                if (listener != null) {
                    listener.onCancel();
                    return;
                }
                return;
            }
            ResponseBody responseBody = null;
            responseBody = null;
            responseBody = null;
            ResponseBody responseBody2 = null;
            responseBody = null;
            Response response = null;
            if (listener == null) {
                requestBodyCreateRequestBody = createRequestBody(this.request.getBody());
                if (requestBodyCreateRequestBody == null) {
                    if (listener != null) {
                        listener.onError(FileUploader.buildHttpError(new IllegalArgumentException("无法创建请求体")));
                    }
                    iExceptionReporter3 = this.exceptionReporter;
                    if (iExceptionReporter3 != null) {
                        iExceptionReporter3.reportUploadSuccessRate(this.request.getUrl(), false);
                        return;
                    }
                    return;
                }
                if (listener != null) {
                    requestBodyCreateRequestBody = new ProgressRequestBody(requestBodyCreateRequestBody, listener);
                }
                builderCacheControl = new Request.Builder().url(this.request.getUrl()).cacheControl(CacheControl.FORCE_NETWORK);
                if (this.request.getMethod() == 1) {
                    builderCacheControl.post(requestBodyCreateRequestBody);
                } else if (this.request.getMethod() == 2) {
                    builderCacheControl.put(requestBodyCreateRequestBody);
                }
                headers = this.request.getHeaders();
                if (headers != null) {
                    for (Map.Entry<String, String> entry : headers.entrySet()) {
                        builderCacheControl.addHeader(entry.getKey(), entry.getValue());
                    }
                }
                Call callNewCall = this.client.newCall(builderCacheControl.build());
                this.call = callNewCall;
                responseExecute = callNewCall.execute();
                if (responseExecute.isSuccessful()) {
                    responseBodyBody = responseExecute.body();
                    if (responseBodyBody != null) {
                        strString = responseBodyBody.string();
                    } else {
                        strString = "";
                    }
                    if (OKLog.D) {
                        OKLog.d(FileUploader.TAG, "upload succeed! response: " + strString);
                    }
                    if (listener != null) {
                        httpResponse = new HttpResponse(null);
                        httpResponse.setCode(responseExecute.code());
                        httpResponse.setString(strString);
                        map = new HashMap();
                        for (String text2 : responseExecute.headers().names()) {
                            map.put(text2, responseExecute.header(text2));
                        }
                        httpResponse.setHeader(map);
                        if (!TextUtils.isEmpty(strString)) {
                            if (strString.trim().startsWith(TNConstants.LEFT_SQUARE_BRACKET)) {
                                httpResponse.setFastJsonArray(JDJSON.parseArray(strString));
                            } else if (strString.trim().startsWith("{")) {
                                httpResponse.setJsonObject(new JSONObjectProxy(new JSONObject(strString)));
                            }
                        }
                        listener.onEnd(httpResponse);
                    }
                    responseBody2 = responseBodyBody;
                } else {
                    iOException = new IOException("上传失败，HTTP状态码: " + responseExecute.code());
                    iExceptionReporter2 = this.exceptionReporter;
                    if (iExceptionReporter2 != null) {
                        iExceptionReporter2.reportUploadException(this.request.getUrl(), responseExecute.code(), iOException);
                    }
                    if (listener != null) {
                        if (this.call.isCanceled()) {
                            listener.onCancel();
                        } else {
                            listener.onError(FileUploader.buildHttpError(iOException));
                        }
                    }
                }
                if (responseBody2 != null) {
                    responseBody2.close();
                }
                if (this.exceptionReporter != null) {
                    this.exceptionReporter.reportUploadSuccessRate(this.request.getUrl(), responseExecute.isSuccessful());
                    return;
                }
                return;
            }
            try {
                listener.onStart();
                requestBodyCreateRequestBody = createRequestBody(this.request.getBody());
                if (requestBodyCreateRequestBody == null) {
                    if (listener != null) {
                        listener.onError(FileUploader.buildHttpError(new IllegalArgumentException("无法创建请求体")));
                    }
                    iExceptionReporter3 = this.exceptionReporter;
                    if (iExceptionReporter3 != null) {
                        iExceptionReporter3.reportUploadSuccessRate(this.request.getUrl(), false);
                        return;
                    }
                    return;
                }
                if (listener != null) {
                    requestBodyCreateRequestBody = new ProgressRequestBody(requestBodyCreateRequestBody, listener);
                }
                builderCacheControl = new Request.Builder().url(this.request.getUrl()).cacheControl(CacheControl.FORCE_NETWORK);
                if (this.request.getMethod() == 1) {
                    builderCacheControl.post(requestBodyCreateRequestBody);
                } else if (this.request.getMethod() == 2) {
                    builderCacheControl.put(requestBodyCreateRequestBody);
                }
                headers = this.request.getHeaders();
                if (headers != null) {
                    while (r6.hasNext()) {
                        builderCacheControl.addHeader(entry.getKey(), entry.getValue());
                    }
                }
                Call callNewCall2 = this.client.newCall(builderCacheControl.build());
                this.call = callNewCall2;
                responseExecute = callNewCall2.execute();
                try {
                    if (responseExecute.isSuccessful()) {
                        iOException = new IOException("上传失败，HTTP状态码: " + responseExecute.code());
                        iExceptionReporter2 = this.exceptionReporter;
                        if (iExceptionReporter2 != null) {
                            iExceptionReporter2.reportUploadException(this.request.getUrl(), responseExecute.code(), iOException);
                        }
                        if (listener != null) {
                            if (this.call.isCanceled()) {
                                listener.onCancel();
                            } else {
                                listener.onError(FileUploader.buildHttpError(iOException));
                            }
                        }
                    } else {
                        responseBodyBody = responseExecute.body();
                        if (responseBodyBody != null) {
                            try {
                                try {
                                    strString = responseBodyBody.string();
                                } catch (Throwable error2) {
                                    error = error2;
                                    responseBody = responseBodyBody;
                                    if (responseBody != null) {
                                        try {
                                            responseBody.close();
                                        } catch (Exception error11) {
                                            OKLog.e(FileUploader.TAG, "Exception when closing response body", error11);
                                        }
                                    }
                                    if (this.exceptionReporter == null) {
                                        throw error;
                                    }
                                    this.exceptionReporter.reportUploadSuccessRate(this.request.getUrl(), responseExecute == null && responseExecute.isSuccessful());
                                    throw error;
                                }
                            } catch (Exception error12) {
                                error6 = error12;
                                response = responseExecute;
                                try {
                                    if (OKLog.D) {
                                        OKLog.e(FileUploader.TAG, "Exception during upload: " + error6.getMessage());
                                    }
                                    iExceptionReporter = this.exceptionReporter;
                                    if (iExceptionReporter != null) {
                                        String url = this.request.getUrl();
                                        if (response != null) {
                                            iCode = response.code();
                                        } else {
                                            iCode = 0;
                                        }
                                        iExceptionReporter.reportUploadException(url, iCode, error6);
                                    }
                                    if (listener != null) {
                                        if (!this.cancelled || ((call = this.call) != null && call.isCanceled())) {
                                            listener.onCancel();
                                        } else {
                                            listener.onError(FileUploader.buildHttpError(error6));
                                        }
                                    }
                                    if (responseBodyBody != null) {
                                        try {
                                            responseBodyBody.close();
                                        } catch (Exception error13) {
                                            OKLog.e(FileUploader.TAG, "Exception when closing response body", error13);
                                        }
                                    }
                                    if (this.exceptionReporter != null) {
                                        this.exceptionReporter.reportUploadSuccessRate(this.request.getUrl(), response == null && response.isSuccessful());
                                        return;
                                    }
                                    return;
                                } catch (Throwable error3) {
                                    error = error3;
                                    responseExecute = response;
                                    responseBody = responseBodyBody;
                                    if (responseBody != null) {
                                        responseBody.close();
                                    }
                                    if (this.exceptionReporter == null) {
                                        throw error;
                                    }
                                    this.exceptionReporter.reportUploadSuccessRate(this.request.getUrl(), responseExecute == null && responseExecute.isSuccessful());
                                    throw error;
                                }
                            }
                        } else {
                            strString = "";
                        }
                        if (OKLog.D) {
                            OKLog.d(FileUploader.TAG, "upload succeed! response: " + strString);
                        }
                        if (listener != null) {
                            httpResponse = new HttpResponse(null);
                            httpResponse.setCode(responseExecute.code());
                            httpResponse.setString(strString);
                            map = new HashMap();
                            while (r10.hasNext()) {
                                map.put(text2, responseExecute.header(text2));
                            }
                            httpResponse.setHeader(map);
                            if (!TextUtils.isEmpty(strString)) {
                                try {
                                    if (strString.trim().startsWith(TNConstants.LEFT_SQUARE_BRACKET)) {
                                        httpResponse.setFastJsonArray(JDJSON.parseArray(strString));
                                    } else if (strString.trim().startsWith("{")) {
                                        httpResponse.setJsonObject(new JSONObjectProxy(new JSONObject(strString)));
                                    }
                                } catch (Exception error14) {
                                    if (OKLog.D) {
                                        OKLog.e(FileUploader.TAG, "解析响应失败: " + error14.getMessage());
                                    }
                                }
                            }
                            listener.onEnd(httpResponse);
                        }
                        responseBody2 = responseBodyBody;
                    }
                    if (responseBody2 != null) {
                        try {
                            responseBody2.close();
                        } catch (Exception error15) {
                            OKLog.e(FileUploader.TAG, "Exception when closing response body", error15);
                        }
                    }
                    if (this.exceptionReporter != null) {
                        this.exceptionReporter.reportUploadSuccessRate(this.request.getUrl(), responseExecute.isSuccessful());
                        return;
                    }
                    return;
                } catch (Exception error16) {
                    responseBodyBody = null;
                    response = responseExecute;
                    error6 = error16;
                } catch (Throwable error4) {
                    error = error4;
                }
            } catch (Exception error17) {
                error6 = error17;
                responseBodyBody = null;
                if (OKLog.D) {
                    OKLog.e(FileUploader.TAG, "Exception during upload: " + error6.getMessage());
                }
                iExceptionReporter = this.exceptionReporter;
                if (iExceptionReporter != null) {
                    String url2 = this.request.getUrl();
                    if (response != null) {
                        iCode = response.code();
                    } else {
                        iCode = 0;
                    }
                    iExceptionReporter.reportUploadException(url2, iCode, error6);
                }
                if (listener != null) {
                    if (this.cancelled) {
                        listener.onCancel();
                    } else {
                        listener.onCancel();
                    }
                }
                if (responseBodyBody != null) {
                    responseBodyBody.close();
                }
                if (this.exceptionReporter != null) {
                    this.exceptionReporter.reportUploadSuccessRate(this.request.getUrl(), response == null && response.isSuccessful());
                    return;
                }
                return;
            } catch (Throwable error5) {
                error = error5;
                responseExecute = null;
            }
            if (responseBody != null) {
                responseBody.close();
            }
            if (this.exceptionReporter == null) {
                throw error;
            }
            this.exceptionReporter.reportUploadSuccessRate(this.request.getUrl(), responseExecute == null && responseExecute.isSuccessful());
            throw error;
        }
    }

    private FileUploader() {
        executorService = Executors.newFixedThreadPool(4);
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.okHttpClient = builder.connectTimeout(15000L, timeUnit).readTimeout(20000L, timeUnit).writeTimeout(25000L, timeUnit).followRedirects(false).followSslRedirects(false).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static HttpError buildHttpError(Throwable error2) {
        HttpError httpError = new HttpError(error2);
        if (error2 != null) {
            String message = error2.getMessage();
            if (TextUtils.isEmpty(message)) {
                message = error2.getClass().getSimpleName();
            }
            httpError.setMessage(message);
        }
        return httpError;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void closeQuietly(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException error11) {
            if (OKLog.D) {
                OKLog.e(TAG, "closeQuietly error: " + error11.getMessage());
            }
        }
    }

    public static FileUploader getInstance() {
        if (instance == null) {
            synchronized (FileUploader.class) {
                try {
                    if (instance == null) {
                        instance = new FileUploader();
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

    public UploadTask upload(UploadRequest uploadRequest) {
        String text2;
        if (uploadRequest != null && !TextUtils.isEmpty(uploadRequest.getUrl()) && uploadRequest.getBody() != null) {
            UploadTaskImpl uploadTaskImpl = new UploadTaskImpl(uploadRequest, this.okHttpClient, exceptionReporter);
            executorService.execute(uploadTaskImpl);
            return uploadTaskImpl;
        }
        if (!OKLog.D) {
            return null;
        }
        if (uploadRequest == null) {
            text2 = "UploadRequest is null";
        } else if (TextUtils.isEmpty(uploadRequest.getUrl())) {
            text2 = "UploadRequest url is empty";
        } else {
            if (uploadRequest.getBody() != null) {
                return null;
            }
            text2 = "UploadRequest body is null";
        }
        OKLog.e(TAG, text2);
        return null;
    }
}
