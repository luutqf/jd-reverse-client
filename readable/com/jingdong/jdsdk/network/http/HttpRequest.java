package com.jingdong.jdsdk.network.http;

import androidx.annotation.Nullable;
import com.jingdong.jdsdk.network.toolbox.RequestBiz;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/http/HttpRequest.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`body`、`from`、`headers`、`retryCount`、`timeoutMs`、`url`、`method`、`retryPolicy`、`priority`。
 *
 * <h3>成员方法（11 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>addHeader</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>body</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>bodyBytes</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>build</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>from</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>headers</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>method</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>priority</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>retry</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>timeoutMs</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>url</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class HttpRequest {

    @Nullable
    public HttpBodies.Body body;
    public RequestBiz from;
    public Map<String, String> headers;
    public int retryCount;
    public long timeoutMs;
    public String url;
    public HttpTypes.Method method = HttpTypes.Method.GET;
    public HttpTypes.RetryPolicy retryPolicy = HttpTypes.RetryPolicy.EXPONENTIAL_BACKOFF;
    public HttpTypes.Priority priority = HttpTypes.Priority.NORMAL;

    public static final class Builder {
        private HttpBodies.Body body;
        private int retryCount;
        private long timeoutMs;
        private String url;
        private final Map<String, String> headers = new LinkedHashMap();
        private HttpTypes.Method method = HttpTypes.Method.GET;
        private RequestBiz from = RequestBiz.UNKNOWN;
        private HttpTypes.RetryPolicy retryPolicy = HttpTypes.RetryPolicy.EXPONENTIAL_BACKOFF;
        private HttpTypes.Priority priority = HttpTypes.Priority.NORMAL;

        public Builder addHeader(String text, String text2) {
            if (text == null || text.isEmpty()) {
                throw new IllegalArgumentException("header name is empty");
            }
            if (text2 == null) {
                throw new NullPointerException("header value == null");
            }
            this.headers.put(text, text2);
            return this;
        }

        public Builder body(@Nullable HttpBodies.Body body) {
            this.body = body;
            return this;
        }

        public Builder bodyBytes(@Nullable byte[] bytes2) {
            this.body = bytes2 == null ? null : HttpBodies.bytes(bytes2);
            return this;
        }

        public HttpRequest build() {
            String text = this.url;
            if (text == null || text.trim().isEmpty()) {
                throw new IllegalStateException("url is empty");
            }
            HttpRequest httpRequest = new HttpRequest();
            httpRequest.url = this.url;
            httpRequest.method = this.method;
            httpRequest.headers = Collections.emptyMap();
            if (!this.headers.isEmpty()) {
                httpRequest.headers = Collections.unmodifiableMap(new LinkedHashMap(this.headers));
            }
            httpRequest.body = this.body;
            httpRequest.from = this.from;
            httpRequest.timeoutMs = this.timeoutMs;
            httpRequest.retryCount = this.retryCount;
            httpRequest.retryPolicy = this.retryPolicy;
            httpRequest.priority = this.priority;
            return httpRequest;
        }

        public Builder from(RequestBiz requestBiz) {
            if (requestBiz == null) {
                throw new NullPointerException("from == null");
            }
            this.from = requestBiz;
            return this;
        }

        public Builder headers(Map<String, String> map) {
            this.headers.clear();
            if (map == null) {
                return this;
            }
            for (Map.Entry<String, String> entry : map.entrySet()) {
                addHeader(entry.getKey(), entry.getValue());
            }
            return this;
        }

        public Builder method(HttpTypes.Method method) {
            if (method == null) {
                throw new NullPointerException("method == null");
            }
            this.method = method;
            return this;
        }

        public Builder priority(HttpTypes.Priority priority) {
            if (priority == null) {
                throw new NullPointerException("priority == null");
            }
            this.priority = priority;
            return this;
        }

        public Builder retry(HttpTypes.RetryPolicy retryPolicy, int index) {
            if (retryPolicy == null) {
                throw new NullPointerException("retryPolicy == null");
            }
            if (index < 0) {
                throw new IllegalArgumentException("retryCount < 0");
            }
            this.retryPolicy = retryPolicy;
            this.retryCount = index;
            return this;
        }

        public Builder timeoutMs(long value) {
            if (value < 0) {
                throw new IllegalArgumentException("timeoutMs < 0");
            }
            this.timeoutMs = value;
            return this;
        }

        public Builder url(String text) {
            if (text == null || text.trim().isEmpty()) {
                throw new IllegalArgumentException("url is empty");
            }
            this.url = text;
            return this;
        }
    }
}
