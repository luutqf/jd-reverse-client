package com.jingdong.jdsdk.network.toolbox;

import com.jingdong.sdk.oklog.OKLog;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.ForwardingSink;
import okio.Okio;
import okio.Sink;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/ProgressRequestBody.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>dispatch</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>write</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>contentLength</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>contentType</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>writeTo</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
class ProgressRequestBody extends RequestBody {
    private static final long PROGRESS_INTERVAL_MS = 200;
    private static final String TAG = "ProgressRequestBody";
    private final RequestBody delegate;
    private final HttpGroup.OnProgressListener listener;

    private static class CountingSink extends ForwardingSink {
        private long bytesWritten;
        private long lastDispatchMs;
        private long lastDispatchedBytes;
        private final HttpGroup.OnProgressListener listener;
        private final long total;

        CountingSink(Sink sink, long value, HttpGroup.OnProgressListener onProgressListener) {
            super(sink);
            this.lastDispatchedBytes = -1L;
            this.total = value;
            this.listener = onProgressListener;
        }

        private void dispatch() {
            long value = this.total;
            if (value <= 0) {
                value = this.bytesWritten;
            }
            int index = (int) value;
            int iMin = (int) Math.min(this.bytesWritten, 2147483647L);
            this.lastDispatchedBytes = this.bytesWritten;
            try {
                this.listener.onProgress(index, iMin);
            } catch (Throwable error2) {
                if (OKLog.D) {
                    OKLog.e(ProgressRequestBody.TAG, "onProgress callback error: " + error2.getMessage());
                }
            }
        }

        void dispatchFinal() {
            if (this.bytesWritten != this.lastDispatchedBytes) {
                dispatch();
            }
        }

        @Override // okio.ForwardingSink, okio.Sink
        public void write(Buffer buffer, long value) throws IOException {
            super.write(buffer, value);
            this.bytesWritten += value;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.lastDispatchMs >= 200) {
                this.lastDispatchMs = jCurrentTimeMillis;
                dispatch();
            }
        }
    }

    ProgressRequestBody(RequestBody requestBody, HttpGroup.OnProgressListener onProgressListener) {
        this.delegate = requestBody;
        this.listener = onProgressListener;
    }

    @Override // okhttp3.RequestBody
    public long contentLength() throws IOException {
        return this.delegate.contentLength();
    }

    @Override // okhttp3.RequestBody
    public MediaType contentType() {
        return this.delegate.contentType();
    }

    @Override // okhttp3.RequestBody
    public void writeTo(BufferedSink bufferedSink) throws IOException {
        CountingSink countingSink = new CountingSink(bufferedSink, contentLength(), this.listener);
        BufferedSink bufferedSinkBuffer = Okio.buffer(countingSink);
        try {
            this.delegate.writeTo(bufferedSinkBuffer);
            bufferedSinkBuffer.flush();
        } finally {
            countingSink.dispatchFinal();
        }
    }
}
