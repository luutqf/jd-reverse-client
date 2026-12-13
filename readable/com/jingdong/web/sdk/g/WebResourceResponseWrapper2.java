package com.jingdong.web.sdk.g;

import android.webkit.WebResourceResponse;
import java.io.InputStream;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/web/sdk/PermissionRequestDelegate/p.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`webResourceResponseField2`。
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
 * <tr><td>10</td><td>public</td><td><code>setResponseHeaders</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>setStatusCodeAndReasonPhrase</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class WebResourceResponseWrapper2 extends WebResourceResponse {

    /* JADX INFO: renamed from: VisualStateCallbackDelegate, reason: collision with root package name */
    public final com.jingdong.web.sdk.webkit.WebResourceResponse webResourceResponseField2;

    public WebResourceResponseWrapper2(com.jingdong.web.sdk.webkit.WebResourceResponse webResourceResponse) {
        super(webResourceResponse.getMimeType(), webResourceResponse.getEncoding(), webResourceResponse.getData());
        this.webResourceResponseField2 = webResourceResponse;
    }

    @Override // android.webkit.WebResourceResponse
    public final InputStream getData() {
        return this.webResourceResponseField2.getData();
    }

    @Override // android.webkit.WebResourceResponse
    public final String getEncoding() {
        return this.webResourceResponseField2.getEncoding();
    }

    @Override // android.webkit.WebResourceResponse
    public final String getMimeType() {
        return this.webResourceResponseField2.getMimeType();
    }

    @Override // android.webkit.WebResourceResponse
    public final String getReasonPhrase() {
        return this.webResourceResponseField2.getReasonPhrase();
    }

    @Override // android.webkit.WebResourceResponse
    public final Map getResponseHeaders() {
        return this.webResourceResponseField2.getResponseHeaders();
    }

    @Override // android.webkit.WebResourceResponse
    public final int getStatusCode() {
        return this.webResourceResponseField2.getStatusCode();
    }

    @Override // android.webkit.WebResourceResponse
    public final void setData(InputStream inputStream) {
        com.jingdong.web.sdk.webkit.WebResourceResponse webResourceResponse = this.webResourceResponseField2;
        if (webResourceResponse != null) {
            webResourceResponse.setData(inputStream);
        }
    }

    @Override // android.webkit.WebResourceResponse
    public final void setEncoding(String text) {
        this.webResourceResponseField2.setEncoding(text);
    }

    @Override // android.webkit.WebResourceResponse
    public final void setMimeType(String text) {
        this.webResourceResponseField2.setMimeType(text);
    }

    @Override // android.webkit.WebResourceResponse
    public final void setResponseHeaders(Map map) {
        this.webResourceResponseField2.setResponseHeaders(map);
    }

    @Override // android.webkit.WebResourceResponse
    public final void setStatusCodeAndReasonPhrase(int index, String text) {
        this.webResourceResponseField2.setStatusCodeAndReasonPhrase(index, text);
    }
}
