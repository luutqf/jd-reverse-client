package com.jingdong.jdsdk.network.http;

import androidx.annotation.NonNull;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/http/HttpBodies.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（11 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getContentLength</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getContentType</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getType</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>isRepeatable</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getBytes</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><codegetFields</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getText</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>bytes</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>form</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>json</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>text</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class HttpBodies {
    private static final String CONTENT_TYPE_BYTES = "application/octet-stream";
    private static final String CONTENT_TYPE_FORM = "application/x-www-form-urlencoded";
    private static final String CONTENT_TYPE_JSON = "application/json; charset=utf-8";
    private static final String CONTENT_TYPE_TEXT = "text/plain; charset=utf-8";

    public static abstract class Body {
        private final long contentLength;
        private final String contentType;
        private final boolean repeatable;
        private final BodyType type;

        private Body(BodyType bodyType, String text2, long value, boolean flag) {
            if (bodyType == null) {
                throw new NullPointerException("type == null");
            }
            if (text2 == null || text2.trim().isEmpty()) {
                throw new IllegalArgumentException("contentType is empty");
            }
            if (value < -1) {
                throw new IllegalArgumentException("contentLength < -1");
            }
            this.type = bodyType;
            this.contentType = text2;
            this.contentLength = value;
            this.repeatable = flag;
        }

        public final long getContentLength() {
            return this.contentLength;
        }

        public final String getContentType() {
            return this.contentType;
        }

        public final BodyType getType() {
            return this.type;
        }

        public final boolean isRepeatable() {
            return this.repeatable;
        }
    }

    public enum BodyType {
        TEXT,
        JSON,
        BYTES,
        FORM_URL_ENCODED
    }

    public static final class BytesBody extends Body {
        private final byte[] bytes;

        private BytesBody(String text2, byte[] bytes2) {
            super(BodyType.BYTES, text2, bytes2.length, true);
            this.bytes = (byte[]) bytes2.clone();
        }

        public byte[] getBytes() {
            return (byte[]) this.bytes.clone();
        }
    }

    public static final class FormUrlEncodedBody extends Body {
        private final Map<String, String> fields;

        private FormUrlEncodedBody(Map<String, String> map) {
            super(BodyType.FORM_URL_ENCODED, HttpBodies.CONTENT_TYPE_FORM, -1L, true);
            this.fields = Collections.unmodifiableMap(new LinkedHashMap(map));
        }

        public Map<String, String> getFields() {
            return this.fields;
        }
    }

    public static final class TextBody extends Body {
        private final String text;

        private TextBody(BodyType bodyType, String text2, String text22) {
            super(bodyType, text2, text22.getBytes(StandardCharsets.UTF_8).length, true);
            this.text = text22;
        }

        public String getText() {
            return this.text;
        }
    }

    private HttpBodies() {
    }

    public static Body bytes(@NonNull byte[] bytes2) {
        return new BytesBody("application/octet-stream", bytes2);
    }

    public static Body form(@NonNull Map<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getKey() == null) {
                throw new NullPointerException("field name == null");
            }
            if (entry.getValue() == null) {
                throw new NullPointerException("field value == null");
            }
        }
        return new FormUrlEncodedBody(map);
    }

    public static Body json(@NonNull String text2) {
        return new TextBody(BodyType.JSON, "application/json; charset=utf-8", text2);
    }

    public static Body text(@NonNull String text2) {
        return new TextBody(BodyType.TEXT, CONTENT_TYPE_TEXT, text2);
    }
}
