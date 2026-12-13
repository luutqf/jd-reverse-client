package com.jingdong.web.sdk.g;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Message;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import com.jingdong.web.sdk.webkit.WebView;

/**
 * 逆向注释：`com/jingdong/web/sdk/PermissionRequestDelegate/h.java`
 *
 * <WebResourceResponseWrapper2>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <WebResourceResponseWrapper2>公开字段（前 12）：`webViewField4`、`webChromeClientField`。
 *
 * <h3>成员方法（30 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getDefaultVideoPoster</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getVideoLoadingProgressView</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getVisitedHistory</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onReceiveValue</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onCloseWindow</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>onConsoleMessage</code></td><td>3</td></tr>
 * <tr><td>7</td><td>public</td><td><code>onCreateWindow</code></td><td>4</td></tr>
 * <tr><td>8</td><td>public</td><td><code>onExceededDatabaseQuota</code></td><td>6</td></tr>
 * <tr><td>9</td><td>public</td><td><code>updateQuota</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>onGeolocationPermissionsHidePrompt</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>onGeolocationPermissionsShowPrompt</code></td><td>2</td></tr>
 * <tr><td>12</td><td>public</td><td><code>invoke</code></td><td>3</td></tr>
 * <tr><td>13</td><td>public</td><td><code>onHideCustomView</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>onJsAlert</code></td><td>4</td></tr>
 * <tr><td>15</td><td>public</td><td><code>onJsBeforeUnload</code></td><td>4</td></tr>
 * <tr><td>16</td><td>public</td><td><code>onJsConfirm</code></td><td>4</td></tr>
 * <tr><td>17</td><td>public</td><td><code>onJsPrompt</code></td><td>5</td></tr>
 * <tr><td>18</td><td>public</td><td><code>onJsTimeout</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>onPermissionRequest</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>onPermissionRequestCanceled</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>onProgressChanged</code></td><td>2</td></tr>
 * <tr><td>22</td><td>public</td><td><code>onReceivedIcon</code></td><td>2</td></tr>
 * <tr><td>23</td><td>public</td><td><code>onReceivedTitle</code></td><td>2</td></tr>
 * <tr><td>24</td><td>public</td><td><code>onReceivedTouchIconUrl</code></td><td>3</td></tr>
 * <tr><td>25</td><td>public</td><td><code>onRequestFocus</code></td><td>1</td></tr>
 * <tr><td>26</td><td>public</td><td><code>onShowCustomView</code></td><td>3</td></tr>
 * <tr><td>27</td><td>public</td><td><code>onCustomViewHidden</code></td><td>0</td></tr>
 * <tr><td>28</td><td>public</td><td><code>onShowFileChooser</code></td><td>3</td></tr>
 * <tr><td>29</td><td>public</td><td><code>onConsoleMessage</code></td><td>1</td></tr>
 * <tr><td>30</td><td>public</td><td><code>onShowCustomView</code></td><td>2</td></tr>
 * </table>
 *
 * <WebResourceResponseWrapper2>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class WebChromeClientDelegate extends WebChromeClient {

    /* JADX INFO: renamed from: VisualStateCallbackDelegate, reason: collision with root package name */
    public final WebView webViewField4;

    /* JADX INFO: renamed from: WebViewTransportRunnable, reason: collision with root package name */
    public final com.jingdong.web.sdk.webkit.WebChromeClient webChromeClientField;

    public WebChromeClientDelegate(WebView webView, com.jingdong.web.sdk.webkit.WebChromeClient webChromeClient) {
        this.webViewField4 = webView;
        this.webChromeClientField = webChromeClient;
    }

    @Override // android.webkit.WebChromeClient
    public final Bitmap getDefaultVideoPoster() {
        com.jingdong.web.sdk.webkit.WebChromeClient webChromeClient = this.webChromeClientField;
        return webChromeClient != null ? webChromeClient.getDefaultVideoPoster() : super.getDefaultVideoPoster();
    }

    @Override // android.webkit.WebChromeClient
    public final View getVideoLoadingProgressView() {
        com.jingdong.web.sdk.webkit.WebChromeClient webChromeClient = this.webChromeClientField;
        return webChromeClient != null ? webChromeClient.getVideoLoadingProgressView() : super.getVideoLoadingProgressView();
    }

    @Override // android.webkit.WebChromeClient
    public final void getVisitedHistory(final ValueCallback valueCallback) {
        com.jingdong.web.sdk.webkit.WebChromeClient webChromeClient = this.webChromeClientField;
        if (webChromeClient != null) {
            webChromeClient.getVisitedHistory(valueCallback != null ? new com.jingdong.web.sdk.webkit.ValueCallback() { // from class: qh0.d
                @Override // com.jingdong.web.sdk.webkit.ValueCallback, android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    valueCallback.onReceiveValue((String[]) obj);
                }
            } : null);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onCloseWindow(android.webkit.WebView webView) {
        com.jingdong.web.sdk.webkit.WebChromeClient webChromeClient = this.webChromeClientField;
        if (webChromeClient != null) {
            webChromeClient.onCloseWindow(this.webViewField4);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onConsoleMessage(String text, int index, String text2) {
        com.jingdong.web.sdk.webkit.WebChromeClient webChromeClient = this.webChromeClientField;
        if (webChromeClient != null) {
            webChromeClient.onConsoleMessage(text, index, text2);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(android.webkit.WebView webView, boolean flag, boolean flag12, Message message) {
        if (this.webChromeClientField == null) {
            return super.onCreateWindow(webView, flag, flag12, message);
        }
        WebView.WebViewTransport webViewTransport = new WebView.WebViewTransport();
        Message messageObtain = Message.obtain(message.getTarget(), new WebViewTransportRunnable(webViewTransport, message));
        messageObtain.obj = webViewTransport;
        return this.webChromeClientField.onCreateWindow(this.webViewField4, flag, flag12, messageObtain);
    }

    @Override // android.webkit.WebChromeClient
    public final void onExceededDatabaseQuota(String text, String text2, long value, long value12, long value13, final WebStorage.QuotaUpdater quotaUpdater) {
        com.jingdong.web.sdk.webkit.WebChromeClient webChromeClient = this.webChromeClientField;
        if (webChromeClient != null) {
            webChromeClient.onExceededDatabaseQuota(text, text2, value, value12, value13, quotaUpdater != null ? new com.jingdong.web.sdk.webkit.WebStorage.QuotaUpdater() { // from class: qh0.b
                @Override // com.jingdong.web.sdk.webkit.WebStorage.QuotaUpdater
                public final void updateQuota(long value14) {
                    quotaUpdater.updateQuota(value14);
                }
            } : null);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsHidePrompt() {
        com.jingdong.web.sdk.webkit.WebChromeClient webChromeClient = this.webChromeClientField;
        if (webChromeClient != null) {
            webChromeClient.onGeolocationPermissionsHidePrompt();
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String text, final GeolocationPermissions.Callback callback) {
        com.jingdong.web.sdk.webkit.WebChromeClient webChromeClient = this.webChromeClientField;
        if (webChromeClient != null) {
            webChromeClient.onGeolocationPermissionsShowPrompt(text, callback != null ? new com.jingdong.web.sdk.webkit.GeolocationPermissions.Callback() { // from class: qh0.e
                @Override // com.jingdong.web.sdk.webkit.GeolocationPermissions.Callback
                public final void invoke(String text2, boolean flag, boolean flag12) {
                    callback.invoke(text2, flag, flag12);
                }
            } : null);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        com.jingdong.web.sdk.webkit.WebChromeClient webChromeClient = this.webChromeClientField;
        if (webChromeClient != null) {
            webChromeClient.onHideCustomView();
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(android.webkit.WebView webView, String text, String text2, JsResult jsResult) {
        com.jingdong.web.sdk.webkit.WebChromeClient webChromeClient = this.webChromeClientField;
        if (webChromeClient != null) {
            return webChromeClient.onJsAlert(this.webViewField4, text, text2, jsResult != null ? new JsResultDelegate(jsResult) : null);
        }
        return super.onJsAlert(webView, text, text2, jsResult);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsBeforeUnload(android.webkit.WebView webView, String text, String text2, JsResult jsResult) {
        com.jingdong.web.sdk.webkit.WebChromeClient webChromeClient = this.webChromeClientField;
        if (webChromeClient != null) {
            return webChromeClient.onJsBeforeUnload(this.webViewField4, text, text2, jsResult != null ? new JsResultDelegate(jsResult) : null);
        }
        return super.onJsBeforeUnload(webView, text, text2, jsResult);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(android.webkit.WebView webView, String text, String text2, JsResult jsResult) {
        com.jingdong.web.sdk.webkit.WebChromeClient webChromeClient = this.webChromeClientField;
        if (webChromeClient != null) {
            return webChromeClient.onJsConfirm(this.webViewField4, text, text2, jsResult != null ? new JsResultDelegate(jsResult) : null);
        }
        return super.onJsConfirm(webView, text, text2, jsResult);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(android.webkit.WebView webView, String text, String text2, String text3, JsPromptResult jsPromptResult) {
        com.jingdong.web.sdk.webkit.WebChromeClient webChromeClient = this.webChromeClientField;
        if (webChromeClient != null) {
            return webChromeClient.onJsPrompt(this.webViewField4, text, text2, text3, jsPromptResult != null ? new JsPromptResultDelegate(jsPromptResult) : null);
        }
        return super.onJsPrompt(webView, text, text2, text3, jsPromptResult);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsTimeout() {
        com.jingdong.web.sdk.webkit.WebChromeClient webChromeClient = this.webChromeClientField;
        return webChromeClient != null ? webChromeClient.onJsTimeout() : super.onJsTimeout();
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        com.jingdong.web.sdk.webkit.WebChromeClient webChromeClient = this.webChromeClientField;
        if (webChromeClient != null) {
            webChromeClient.onPermissionRequest(permissionRequest != null ? new PermissionRequestDelegate(permissionRequest) : null);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        com.jingdong.web.sdk.webkit.WebChromeClient webChromeClient = this.webChromeClientField;
        if (webChromeClient != null) {
            webChromeClient.onPermissionRequestCanceled(permissionRequest != null ? new PermissionRequestDelegate(permissionRequest) : null);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(android.webkit.WebView webView, int index) {
        com.jingdong.web.sdk.webkit.WebChromeClient webChromeClient = this.webChromeClientField;
        if (webChromeClient != null) {
            webChromeClient.onProgressChanged(this.webViewField4, index);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedIcon(android.webkit.WebView webView, Bitmap bitmap) {
        com.jingdong.web.sdk.webkit.WebChromeClient webChromeClient = this.webChromeClientField;
        if (webChromeClient != null) {
            webChromeClient.onReceivedIcon(this.webViewField4, bitmap);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(android.webkit.WebView webView, String text) {
        com.jingdong.web.sdk.webkit.WebChromeClient webChromeClient = this.webChromeClientField;
        if (webChromeClient != null) {
            webChromeClient.onReceivedTitle(this.webViewField4, text);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTouchIconUrl(android.webkit.WebView webView, String text, boolean flag) {
        com.jingdong.web.sdk.webkit.WebChromeClient webChromeClient = this.webChromeClientField;
        if (webChromeClient != null) {
            webChromeClient.onReceivedTouchIconUrl(this.webViewField4, text, flag);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onRequestFocus(android.webkit.WebView webView) {
        com.jingdong.web.sdk.webkit.WebChromeClient webChromeClient = this.webChromeClientField;
        if (webChromeClient != null) {
            webChromeClient.onRequestFocus(this.webViewField4);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, int index, final WebChromeClient.CustomViewCallback customViewCallback) {
        com.jingdong.web.sdk.webkit.WebChromeClient webChromeClient = this.webChromeClientField;
        if (webChromeClient != null) {
            webChromeClient.onShowCustomView(this.webViewField4, index, customViewCallback != null ? new com.jingdong.web.sdk.webkit.WebChromeClient.CustomViewCallback() { // from class: qh0.c
                @Override // com.jingdong.web.sdk.webkit.WebChromeClient.CustomViewCallback
                public final void onCustomViewHidden() {
                    customViewCallback.onCustomViewHidden();
                }
            } : null);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onShowFileChooser(android.webkit.WebView webView, final ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        com.jingdong.web.sdk.webkit.WebChromeClient webChromeClient = this.webChromeClientField;
        if (webChromeClient != null) {
            return webChromeClient.onShowFileChooser(this.webViewField4, valueCallback != null ? new com.jingdong.web.sdk.webkit.ValueCallback() { // from class: qh0.f
                @Override // com.jingdong.web.sdk.webkit.ValueCallback, android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    valueCallback.onReceiveValue((Uri[]) obj);
                }
            } : null, fileChooserParams != null ? new FileChooserParamsDelegate(fileChooserParams) : null);
        }
        return super.onShowFileChooser(webView, valueCallback, fileChooserParams);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        com.jingdong.web.sdk.webkit.WebChromeClient webChromeClient = this.webChromeClientField;
        if (webChromeClient != null) {
            return webChromeClient.onConsoleMessage(consoleMessage != null ? new ConsoleMessageDelegate(consoleMessage) : null);
        }
        return super.onConsoleMessage(consoleMessage);
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, final WebChromeClient.CustomViewCallback customViewCallback) {
        com.jingdong.web.sdk.webkit.WebChromeClient webChromeClient = this.webChromeClientField;
        if (webChromeClient != null) {
            webChromeClient.onShowCustomView(view, customViewCallback != null ? new com.jingdong.web.sdk.webkit.WebChromeClient.CustomViewCallback() { // from class: qh0.a
                @Override // com.jingdong.web.sdk.webkit.WebChromeClient.CustomViewCallback
                public final void onCustomViewHidden() {
                    customViewCallback.onCustomViewHidden();
                }
            } : null);
        }
    }
}
