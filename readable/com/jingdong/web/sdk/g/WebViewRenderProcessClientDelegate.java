package com.jingdong.web.sdk.g;

import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import com.jingdong.web.sdk.webkit.WebView;

/**
 * 逆向注释：`com/jingdong/web/sdk/PermissionRequestDelegate/s.java`
 *
 * <WebResourceResponseWrapper2>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <WebResourceResponseWrapper2>公开字段（前 12）：`webViewField6`、`webViewRenderProcessClientField`。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>onRenderProcessResponsive</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onRenderProcessUnresponsive</code></td><td>2</td></tr>
 * </table>
 *
 * <WebResourceResponseWrapper2>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class WebViewRenderProcessClientDelegate extends WebViewRenderProcessClient {

    /* JADX INFO: renamed from: VisualStateCallbackDelegate, reason: collision with root package name */
    public final WebView webViewField6;

    /* JADX INFO: renamed from: WebViewTransportRunnable, reason: collision with root package name */
    public final com.jingdong.web.sdk.webkit.WebViewRenderProcessClient webViewRenderProcessClientField;

    public WebViewRenderProcessClientDelegate(WebView webView, com.jingdong.web.sdk.webkit.WebViewRenderProcessClient webViewRenderProcessClient) {
        this.webViewField6 = webView;
        this.webViewRenderProcessClientField = webViewRenderProcessClient;
    }

    @Override // android.webkit.WebViewRenderProcessClient
    public final void onRenderProcessResponsive(android.webkit.WebView webView, WebViewRenderProcess webViewRenderProcess) {
        WebViewRenderProcessDelegate rVar;
        com.jingdong.web.sdk.webkit.WebViewRenderProcessClient webViewRenderProcessClient = this.webViewRenderProcessClientField;
        WebView webView2 = this.webViewField6;
        if (webViewRenderProcess == null) {
            rVar = null;
        } else {
            WebViewRenderProcessDelegate rVar2 = WebViewRenderProcessDelegate.rField;
            if (rVar2 == null || rVar2.webViewRenderProcessField != webViewRenderProcess) {
                WebViewRenderProcessDelegate.rField = new WebViewRenderProcessDelegate(webViewRenderProcess);
            }
            rVar = WebViewRenderProcessDelegate.rField;
        }
        webViewRenderProcessClient.onRenderProcessResponsive(webView2, rVar);
    }

    @Override // android.webkit.WebViewRenderProcessClient
    public final void onRenderProcessUnresponsive(android.webkit.WebView webView, WebViewRenderProcess webViewRenderProcess) {
        WebViewRenderProcessDelegate rVar;
        com.jingdong.web.sdk.webkit.WebViewRenderProcessClient webViewRenderProcessClient = this.webViewRenderProcessClientField;
        WebView webView2 = this.webViewField6;
        if (webViewRenderProcess == null) {
            rVar = null;
        } else {
            WebViewRenderProcessDelegate rVar2 = WebViewRenderProcessDelegate.rField;
            if (rVar2 == null || rVar2.webViewRenderProcessField != webViewRenderProcess) {
                WebViewRenderProcessDelegate.rField = new WebViewRenderProcessDelegate(webViewRenderProcess);
            }
            rVar = WebViewRenderProcessDelegate.rField;
        }
        webViewRenderProcessClient.onRenderProcessUnresponsive(webView2, rVar);
    }
}
