package com.jingdong.web.sdk.g;

import android.net.Uri;
import android.os.Build;
import com.jingdong.web.sdk.webkit.WebResourceRequest;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/web/sdk/PermissionRequestDelegate/n.java`
 *
 * <WebResourceResponseWrapper2>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <WebResourceResponseWrapper2>公开字段（前 12）：`webResourceRequestField`。
 *
 * <h3>成员方法（6 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getMethod</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getRequestHeaders</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getUrl</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>hasGesture</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>isForMainFrame</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>isRedirect</code></td><td>0</td></tr>
 * </table>
 *
 * <WebResourceResponseWrapper2>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class WebResourceRequestWrapper implements WebResourceRequest {

    /* JADX INFO: renamed from: VisualStateCallbackDelegate, reason: collision with root package name */
    public final android.webkit.WebResourceRequest webResourceRequestField;

    public WebResourceRequestWrapper(android.webkit.WebResourceRequest webResourceRequest) {
        this.webResourceRequestField = webResourceRequest;
    }

    @Override // com.jingdong.web.sdk.webkit.WebResourceRequest
    public final String getMethod() {
        return this.webResourceRequestField.getMethod();
    }

    @Override // com.jingdong.web.sdk.webkit.WebResourceRequest
    public final Map getRequestHeaders() {
        return this.webResourceRequestField.getRequestHeaders();
    }

    @Override // com.jingdong.web.sdk.webkit.WebResourceRequest
    public final Uri getUrl() {
        return this.webResourceRequestField.getUrl();
    }

    @Override // com.jingdong.web.sdk.webkit.WebResourceRequest
    public final boolean hasGesture() {
        return this.webResourceRequestField.hasGesture();
    }

    @Override // com.jingdong.web.sdk.webkit.WebResourceRequest
    public final boolean isForMainFrame() {
        return this.webResourceRequestField.isForMainFrame();
    }

    @Override // com.jingdong.web.sdk.webkit.WebResourceRequest
    public final boolean isRedirect() {
        if (Build.VERSION.SDK_INT >= 24) {
            return this.webResourceRequestField.isRedirect();
        }
        return false;
    }
}
