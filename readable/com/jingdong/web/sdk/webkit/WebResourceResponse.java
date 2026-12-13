package com.jingdong.web.sdk.webkit;

import androidx.annotation.NonNull;
import java.io.InputStream;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/web/sdk/webkit/WebResourceResponse.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`stringField23`、`stringField24`、`intField29`、`stringField25`、`mapField`、`inputStreamField`。
 *
 * <h3>成员方法（11 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getData</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getEncoding</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getMimeType</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getReasonPhrase</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getResponseHeaders</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getStatusCode</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>setData</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>setEncoding</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>setMimeType</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>setResponseHeaders</code></td><td>2</td></tr>
 * <tr><td>11</td><td>public</td><td><code>setStatusCodeAndReasonPhrase</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class WebResourceResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String stringField23;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String stringField24;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int intField29;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String stringField25;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map mapField;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InputStream inputStreamField;

    public WebResourceResponse() {
    }

    public InputStream getData() {
        return this.inputStreamField;
    }

    public String getEncoding() {
        return this.stringField24;
    }

    public String getMimeType() {
        return this.stringField23;
    }

    public String getReasonPhrase() {
        return this.stringField25;
    }

    public Map<String, String> getResponseHeaders() {
        return this.mapField;
    }

    public int getStatusCode() {
        return this.intField29;
    }

    public void setData(InputStream inputStream) {
        this.inputStreamField = inputStream;
    }

    public void setEncoding(String text) {
        this.stringField24 = text;
    }

    public void setMimeType(String text) {
        this.stringField23 = text;
    }

    public void setResponseHeaders(Map<String, String> map) {
        this.mapField = map;
    }

    public void setStatusCodeAndReasonPhrase(int index, @NonNull String text) {
        this.intField29 = index;
        this.stringField25 = text;
    }

    public WebResourceResponse(String text, String text2, int index, @NonNull String text3, Map<String, String> map, InputStream inputStream) {
        this(text, text2, inputStream);
        setStatusCodeAndReasonPhrase(index, text3);
        setResponseHeaders(map);
    }

    public WebResourceResponse(String text, String text2, InputStream inputStream) {
        this.stringField23 = text;
        this.stringField24 = text2;
        setData(inputStream);
    }
}
