package com.jingdong.web.sdk.g;

import android.os.Build;
import com.jingdong.web.sdk.webkit.WebViewRenderProcess;

/**
 * 逆向注释：`com/jingdong/web/sdk/PermissionRequestDelegate/r.java`
 *
 * <WebResourceResponseWrapper2>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <WebResourceResponseWrapper2>公开字段（前 12）：`rField`、`webViewRenderProcessField`。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>terminate</code></td><td>0</td></tr>
 * </table>
 *
 * <WebResourceResponseWrapper2>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class WebViewRenderProcessDelegate implements WebViewRenderProcess {

    /* JADX INFO: renamed from: WebViewTransportRunnable, reason: collision with root package name */
    public static r rField;

    /* JADX INFO: renamed from: VisualStateCallbackDelegate, reason: collision with root package name */
    public final android.webkit.WebViewRenderProcess webViewRenderProcessField;

    public WebViewRenderProcessDelegate(android.webkit.WebViewRenderProcess webViewRenderProcess) {
        this.webViewRenderProcessField = webViewRenderProcess;
    }

    @Override // com.jingdong.web.sdk.webkit.WebViewRenderProcess
    public final boolean terminate() {
        if (Build.VERSION.SDK_INT >= 29) {
            return this.webViewRenderProcessField.terminate();
        }
        return false;
    }
}
