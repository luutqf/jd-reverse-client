package com.jingdong.web.sdk.webkit;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Message;
import android.view.InputEvent;
import android.view.KeyEvent;
import androidx.annotation.Nullable;

/**
 * 逆向注释：`com/jingdong/web/sdk/webkit/WebViewClient.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`ERROR_AUTHENTICATION`、`ERROR_BAD_URL`、`ERROR_CONNECT`、`ERROR_FAILED_SSL_HANDSHAKE`、`ERROR_FILE`、`ERROR_FILE_NOT_FOUND`、`ERROR_HOST_LOOKUP`、`ERROR_IO`、`ERROR_PROXY_AUTHENTICATION`、`ERROR_REDIRECT_LOOP`、`ERROR_TIMEOUT`、`ERROR_TOO_MANY_REQUESTS`。
 *
 * <h3>成员方法（25 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>doUpdateVisitedHistory</code></td><td>3</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onContentSizeChanged</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onDetectedBlankScreen</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onFormResubmission</code></td><td>3</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onLoadResource</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>onPageCommitVisible</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>onPageFinished</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>onPageStarted</code></td><td>3</td></tr>
 * <tr><td>9</td><td>public</td><td><code>onReceivedClientCertRequest</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>onReceivedError</code></td><td>4</td></tr>
 * <tr><td>11</td><td>public</td><td><code>onReceivedHttpAuthRequest</code></td><td>4</td></tr>
 * <tr><td>12</td><td>public</td><td><code>onReceivedHttpError</code></td><td>3</td></tr>
 * <tr><td>13</td><td>public</td><td><code>onReceivedLoginRequest</code></td><td>4</td></tr>
 * <tr><td>14</td><td>public</td><td><code>onReceivedSslError</code></td><td>3</td></tr>
 * <tr><td>15</td><td>public</td><td><code>onRenderProcessGone</code></td><td>2</td></tr>
 * <tr><td>16</td><td>public</td><td><code>onScaleChanged</code></td><td>3</td></tr>
 * <tr><td>17</td><td>public</td><td><code>onTooManyRedirects</code></td><td>3</td></tr>
 * <tr><td>18</td><td>public</td><td><code>onUnhandledInputEvent</code></td><td>2</td></tr>
 * <tr><td>19</td><td>public</td><td><code>onUnhandledKeyEvent</code></td><td>2</td></tr>
 * <tr><td>20</td><td>public</td><td><code>shouldInterceptRequest</code></td><td>2</td></tr>
 * <tr><td>21</td><td>public</td><td><code>shouldOverrideKeyEvent</code></td><td>2</td></tr>
 * <tr><td>22</td><td>public</td><td><code>shouldOverrideUrlLoading</code></td><td>2</td></tr>
 * <tr><td>23</td><td>public</td><td><code>onReceivedError</code></td><td>3</td></tr>
 * <tr><td>24</td><td>public</td><td><code>shouldInterceptRequest</code></td><td>2</td></tr>
 * <tr><td>25</td><td>public</td><td><code>shouldOverrideUrlLoading</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class WebViewClient {
    public static final int ERROR_AUTHENTICATION = -4;
    public static final int ERROR_BAD_URL = -12;
    public static final int ERROR_CONNECT = -6;
    public static final int ERROR_FAILED_SSL_HANDSHAKE = -11;
    public static final int ERROR_FILE = -13;
    public static final int ERROR_FILE_NOT_FOUND = -14;
    public static final int ERROR_HOST_LOOKUP = -2;
    public static final int ERROR_IO = -7;
    public static final int ERROR_PROXY_AUTHENTICATION = -5;
    public static final int ERROR_REDIRECT_LOOP = -9;
    public static final int ERROR_TIMEOUT = -8;
    public static final int ERROR_TOO_MANY_REQUESTS = -15;
    public static final int ERROR_UNKNOWN = -1;
    public static final int ERROR_UNSUPPORTED_AUTH_SCHEME = -3;
    public static final int ERROR_UNSUPPORTED_SCHEME = -10;

    public void doUpdateVisitedHistory(WebView webView, String text, boolean flag) {
    }

    public void onContentSizeChanged(int index, int index12) {
    }

    public void onDetectedBlankScreen(String text, int index) {
    }

    public void onFormResubmission(WebView webView, Message message, Message message2) {
        message.sendToTarget();
    }

    public void onLoadResource(WebView webView, String text) {
    }

    public void onPageCommitVisible(WebView webView, String text) {
    }

    public void onPageFinished(WebView webView, String text) {
    }

    public void onPageStarted(WebView webView, String text, Bitmap bitmap) {
    }

    public void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        clientCertRequest.cancel();
    }

    @Deprecated
    public void onReceivedError(WebView webView, int index, String text, String text2) {
    }

    public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String text, String text2) {
        httpAuthHandler.cancel();
    }

    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
    }

    public void onReceivedLoginRequest(WebView webView, String text, @Nullable String text2, String text3) {
    }

    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        sslErrorHandler.cancel();
    }

    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        return false;
    }

    public void onScaleChanged(WebView webView, float floatValue11, float floatValue12) {
    }

    @Deprecated
    public void onTooManyRedirects(WebView webView, Message message, Message message2) {
        message.sendToTarget();
    }

    public void onUnhandledInputEvent(WebView webView, InputEvent inputEvent) {
        if (inputEvent instanceof KeyEvent) {
            onUnhandledKeyEvent(webView, (KeyEvent) inputEvent);
        }
    }

    public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
    }

    @Nullable
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
    }

    public boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        return false;
    }

    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return shouldOverrideUrlLoading(webView, webResourceRequest.getUrl().toString());
    }

    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        if (webResourceRequest.isForMainFrame()) {
            onReceivedError(webView, webResourceError.getErrorCode(), webResourceError.getDescription().toString(), webResourceRequest.getUrl().toString());
        }
    }

    @Nullable
    @Deprecated
    public WebResourceResponse shouldInterceptRequest(WebView webView, String text) {
        return null;
    }

    @Deprecated
    public boolean shouldOverrideUrlLoading(WebView webView, String text) {
        return false;
    }
}
