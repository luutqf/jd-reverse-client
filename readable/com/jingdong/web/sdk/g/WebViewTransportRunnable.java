package com.jingdong.web.sdk.g;

import android.os.Message;
import com.jingdong.web.sdk.webkit.WebView;

/**
 * 逆向注释：`com/jingdong/web/sdk/PermissionRequestDelegate/b.java`
 *
 * <WebResourceResponseWrapper2>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * </table>
 *
 * <WebResourceResponseWrapper2>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class WebViewTransportRunnable implements Runnable {

    /* JADX INFO: renamed from: VisualStateCallbackDelegate, reason: collision with root package name */
    public final /* synthetic */ WebView.WebViewTransport webViewTransportField;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Message messageField;

    public WebViewTransportRunnable(WebView.WebViewTransport webViewTransport, Message message) {
        this.webViewTransportField = webViewTransport;
        this.messageField = message;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebView webView = this.webViewTransportField.getWebView();
        if (webView != null) {
            ((android.webkit.WebView.WebViewTransport) this.messageField.obj).setWebView((android.webkit.WebView) webView.getRealWebView());
        }
        this.messageField.sendToTarget();
    }
}
