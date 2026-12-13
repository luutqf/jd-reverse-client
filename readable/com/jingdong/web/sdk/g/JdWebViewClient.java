package com.jingdong.web.sdk.g;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebViewClient;
import com.jingdong.web.sdk.DongSdkManager;
import com.jingdong.web.sdk.utils.XLog;
import com.jingdong.web.sdk.webkit.WebView;
import java.util.HashMap;

/**
 * 逆向注释：`com/jingdong/web/sdk/PermissionRequestDelegate/q.java`
 *
 * <WebResourceResponseWrapper2>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <WebResourceResponseWrapper2>公开字段（前 12）：`webViewField5`、`webViewClientField`、`stringField22`、`intField28`。
 *
 * <h3>成员方法（22 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>doUpdateVisitedHistory</code></td><td>3</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onFormResubmission</code></td><td>3</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onLoadResource</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onPageCommitVisible</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onPageFinished</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>onPageStarted</code></td><td>3</td></tr>
 * <tr><td>7</td><td>public</td><td><code>onReceivedClientCertRequest</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>onReceivedError</code></td><td>4</td></tr>
 * <tr><td>9</td><td>public</td><td><code>onReceivedHttpAuthRequest</code></td><td>4</td></tr>
 * <tr><td>10</td><td>public</td><td><code>onReceivedHttpError</code></td><td>3</td></tr>
 * <tr><td>11</td><td>public</td><td><code>onReceivedLoginRequest</code></td><td>4</td></tr>
 * <tr><td>12</td><td>public</td><td><code>onReceivedSslError</code></td><td>3</td></tr>
 * <tr><td>13</td><td>public</td><td><code>onRenderProcessGone</code></td><td>2</td></tr>
 * <tr><td>14</td><td>public</td><td><code>onScaleChanged</code></td><td>3</td></tr>
 * <tr><td>15</td><td>public</td><td><code>onTooManyRedirects</code></td><td>3</td></tr>
 * <tr><td>16</td><td>public</td><td><code>onUnhandledKeyEvent</code></td><td>2</td></tr>
 * <tr><td>17</td><td>public</td><td><code>shouldInterceptRequest</code></td><td>2</td></tr>
 * <tr><td>18</td><td>public</td><td><code>shouldOverrideKeyEvent</code></td><td>2</td></tr>
 * <tr><td>19</td><td>public</td><td><code>shouldOverrideUrlLoading</code></td><td>2</td></tr>
 * <tr><td>20</td><td>public</td><td><code>onReceivedError</code></td><td>3</td></tr>
 * <tr><td>21</td><td>public</td><td><code>shouldInterceptRequest</code></td><td>2</td></tr>
 * <tr><td>22</td><td>public</td><td><code>shouldOverrideUrlLoading</code></td><td>2</td></tr>
 * </table>
 *
 * <WebResourceResponseWrapper2>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class JdWebViewClient extends WebViewClient {

    /* JADX INFO: renamed from: VisualStateCallbackDelegate, reason: collision with root package name */
    public final WebView webViewField5;

    /* JADX INFO: renamed from: WebViewTransportRunnable, reason: collision with root package name */
    public final com.jingdong.web.sdk.webkit.WebViewClient webViewClientField;

    /* JADX INFO: renamed from: FileChooserParamsDelegate, reason: collision with root package name */
    public String stringField22;

    /* JADX INFO: renamed from: ConsoleMessageDelegate, reason: collision with root package name */
    public int intField28;

    public JdWebViewClient(WebView webView, com.jingdong.web.sdk.webkit.WebViewClient webViewClient) {
        this.webViewField5 = webView;
        this.webViewClientField = webViewClient;
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(android.webkit.WebView webView, String text2, boolean flag) {
        this.webViewClientField.doUpdateVisitedHistory(this.webViewField5, text2, flag);
    }

    @Override // android.webkit.WebViewClient
    public final void onFormResubmission(android.webkit.WebView webView, Message message, Message message2) {
        this.webViewClientField.onFormResubmission(this.webViewField5, message, message2);
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(android.webkit.WebView webView, String text2) {
        this.webViewClientField.onLoadResource(this.webViewField5, text2);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(android.webkit.WebView webView, String text2) {
        this.webViewClientField.onPageCommitVisible(this.webViewField5, text2);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(android.webkit.WebView webView, String text2) {
        this.webViewClientField.onPageFinished(this.webViewField5, text2);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(android.webkit.WebView webView, String text2, Bitmap bitmap) {
        this.webViewClientField.onPageStarted(this.webViewField5, text2, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedClientCertRequest(android.webkit.WebView webView, ClientCertRequest clientCertRequest) {
        this.webViewClientField.onReceivedClientCertRequest(this.webViewField5, clientCertRequest != null ? new ClientCertRequestDelegate(clientCertRequest) : null);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(android.webkit.WebView webView, int index, String text2, String text22) {
        this.webViewClientField.onReceivedError(this.webViewField5, index, text2, text22);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpAuthRequest(android.webkit.WebView webView, HttpAuthHandler httpAuthHandler, String text2, String text22) {
        this.webViewClientField.onReceivedHttpAuthRequest(this.webViewField5, httpAuthHandler != null ? new HttpAuthHandlerDelegate(httpAuthHandler) : null, text2, text22);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(android.webkit.WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        this.webViewClientField.onReceivedHttpError(this.webViewField5, webResourceRequest != null ? new WebResourceRequestWrapper(webResourceRequest) : null, webResourceResponse != null ? new WebResourceResponseWrapper(webResourceResponse) : null);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedLoginRequest(android.webkit.WebView webView, String text2, String text22, String text3) {
        this.webViewClientField.onReceivedLoginRequest(this.webViewField5, text2, text22, text3);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(android.webkit.WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        this.webViewClientField.onReceivedSslError(this.webViewField5, sslErrorHandler != null ? new SslErrorHandlerDelegate(sslErrorHandler) : null, sslError);
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(android.webkit.WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        String url = webView.getUrl();
        if (TextUtils.isEmpty(url)) {
            return true;
        }
        if (DongSdkManager.getDongSettings().checkFlag(16)) {
            if (!TextUtils.isEmpty(this.stringField22) && this.stringField22.equals(url)) {
                int index = this.intField28 + 1;
                this.intField28 = index;
                if (index > 1) {
                    XLog.getDByString2("SysWebViewClient", "RenderGone. Continuous crashes for " + url);
                    if (this.intField28 == 2) {
                        HashMap map = new HashMap();
                        map.put("function", "renderGoneError");
                        map.put("exception", String.valueOf(6));
                        map.put("url", url);
                        com.jingdong.web.sdk.c.WebSdkEnvironment.b(map);
                    }
                }
            }
            XLog.getDByString2("SysWebViewClient", "RenderGone. First crash for " + url);
            HashMap map2 = new HashMap();
            map2.put("function", "renderGoneError");
            map2.put("exception", String.valueOf(5));
            map2.put("url", url);
            com.jingdong.web.sdk.c.WebSdkEnvironment.b(map2);
            this.stringField22 = url;
            this.intField28 = 1;
            this.webViewField5.reload();
            return true;
        }
        XLog.getDByString2("SysWebViewClient", "RenderGone. Auto recovery is disabled!");
        this.webViewClientField.onRenderProcessGone(this.webViewField5, renderProcessGoneDetail != null ? new RenderProcessGoneDetailDelegate(renderProcessGoneDetail) : null);
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final void onScaleChanged(android.webkit.WebView webView, float floatValue11, float floatValue12) {
        this.webViewClientField.onScaleChanged(this.webViewField5, floatValue11, floatValue12);
    }

    @Override // android.webkit.WebViewClient
    public final void onTooManyRedirects(android.webkit.WebView webView, Message message, Message message2) {
        this.webViewClientField.onTooManyRedirects(this.webViewField5, message, message2);
    }

    @Override // android.webkit.WebViewClient
    public final void onUnhandledKeyEvent(android.webkit.WebView webView, KeyEvent keyEvent) {
        this.webViewClientField.onUnhandledKeyEvent(this.webViewField5, keyEvent);
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(android.webkit.WebView webView, WebResourceRequest webResourceRequest) {
        com.jingdong.web.sdk.webkit.WebResourceResponse webResourceResponseShouldInterceptRequest;
        if (webResourceRequest == null || (webResourceResponseShouldInterceptRequest = this.webViewClientField.shouldInterceptRequest(this.webViewField5, new WebResourceRequestWrapper(webResourceRequest))) == null) {
            return null;
        }
        return new WebResourceResponseWrapper2(webResourceResponseShouldInterceptRequest);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideKeyEvent(android.webkit.WebView webView, KeyEvent keyEvent) {
        return this.webViewClientField.shouldOverrideKeyEvent(this.webViewField5, keyEvent);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(android.webkit.WebView webView, WebResourceRequest webResourceRequest) {
        return this.webViewClientField.shouldOverrideUrlLoading(this.webViewField5, webResourceRequest != null ? new WebResourceRequestWrapper(webResourceRequest) : null);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(android.webkit.WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        this.webViewClientField.onReceivedError(this.webViewField5, webResourceRequest != null ? new WebResourceRequestWrapper(webResourceRequest) : null, webResourceError != null ? new WebResourceErrorWrapper(webResourceError) : null);
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(android.webkit.WebView webView, String text2) {
        com.jingdong.web.sdk.webkit.WebResourceResponse webResourceResponseShouldInterceptRequest = this.webViewClientField.shouldInterceptRequest(this.webViewField5, text2);
        if (webResourceResponseShouldInterceptRequest != null) {
            return new WebResourceResponseWrapper2(webResourceResponseShouldInterceptRequest);
        }
        return null;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(android.webkit.WebView webView, String text2) {
        return this.webViewClientField.shouldOverrideUrlLoading(this.webViewField5, text2);
    }
}
