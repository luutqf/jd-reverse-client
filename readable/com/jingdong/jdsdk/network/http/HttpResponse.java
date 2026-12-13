package com.jingdong.jdsdk.network.http;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/http/HttpResponse.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（6 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getBody</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getHeaders</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getStatusCode</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getStatusMessage</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>isFromCache</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>isSuccessful</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class HttpResponse {
    private final byte[] body;
    private final boolean fromCache;
    private final Map<String, String> headers;
    private final int statusCode;
    private final String statusMessage;

    public HttpResponse(int index, String text, Map<String, String> map, byte[] bytes, boolean flag) {
        this.statusCode = index;
        this.statusMessage = text;
        Map<String, String> mapEmptyMap = Collections.emptyMap();
        if (map != null && !map.isEmpty()) {
            mapEmptyMap = Collections.unmodifiableMap(new LinkedHashMap(map));
        }
        this.headers = mapEmptyMap;
        this.body = bytes != null ? (byte[]) bytes.clone() : new byte[0];
        this.fromCache = flag;
    }

    public byte[] getBody() {
        return (byte[]) this.body.clone();
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public String getStatusMessage() {
        return this.statusMessage;
    }

    public boolean isFromCache() {
        return this.fromCache;
    }

    public boolean isSuccessful() {
        int index = this.statusCode;
        return index >= 200 && index < 300;
    }
}
