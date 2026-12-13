package com.jingdong.web.sdk.webkit;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Message;
import android.view.View;
import androidx.annotation.Nullable;
import com.jingdong.web.sdk.DongSdkManager;
import com.jingdong.web.sdk.e.JsNativeInvoker;

/**
 * 逆向注释：`com/jingdong/web/sdk/webkit/WebChromeClient.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`MODE_OPEN`、`MODE_OPEN_FOLDER`、`MODE_OPEN_MULTIPLE`、`MODE_SAVE`。
 *
 * <h3>成员方法（36 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>parseResult</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>createIntent</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getAcceptTypes</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getFilenameHint</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getMode</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getTitle</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>isCaptureEnabled</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getDefaultVideoPoster</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getErrorPageContent</code></td><td>3</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getVideoLoadingProgressView</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getVisitedHistory</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>onCloseWindow</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>onConsoleMessage</code></td><td>3</td></tr>
 * <tr><td>14</td><td>public</td><td><code>onCreateWindow</code></td><td>4</td></tr>
 * <tr><td>15</td><td>public</td><td><code>onExceededDatabaseQuota</code></td><td>6</td></tr>
 * <tr><td>16</td><td>public</td><td><code>onGeolocationPermissionsHidePrompt</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>onGeolocationPermissionsShowPrompt</code></td><td>2</td></tr>
 * <tr><td>18</td><td>public</td><td><code>onHideCustomView</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>onJsAlert</code></td><td>4</td></tr>
 * <tr><td>20</td><td>public</td><td><code>onJsBeforeUnload</code></td><td>4</td></tr>
 * <tr><td>21</td><td>public</td><td><code>onJsConfirm</code></td><td>4</td></tr>
 * <tr><td>22</td><td>public</td><td><code>onJsPrompt</code></td><td>5</td></tr>
 * <tr><td>23</td><td>public</td><td><code>onJsTimeout</code></td><td>0</td></tr>
 * <tr><td>24</td><td>public</td><td><code>onPermissionRequest</code></td><td>1</td></tr>
 * <tr><td>25</td><td>public</td><td><code>onPermissionRequestCanceled</code></td><td>1</td></tr>
 * <tr><td>26</td><td>public</td><td><code>onProgressChanged</code></td><td>2</td></tr>
 * <tr><td>27</td><td>public</td><td><code>onReachedMaxAppCacheSize</code></td><td>3</td></tr>
 * <tr><td>28</td><td>public</td><td><code>onReceivedIcon</code></td><td>2</td></tr>
 * <tr><td>29</td><td>public</td><td><code>onReceivedTitle</code></td><td>2</td></tr>
 * <tr><td>30</td><td>public</td><td><code>onReceivedTouchIconUrl</code></td><td>3</td></tr>
 * <tr><td>31</td><td>public</td><td><code>onRequestFocus</code></td><td>1</td></tr>
 * <tr><td>32</td><td>public</td><td><code>onShowCustomView</code></td><td>3</td></tr>
 * <tr><td>33</td><td>public</td><td><code>onShowFileChooser</code></td><td>3</td></tr>
 * <tr><td>34</td><td>public</td><td><code>openFileChooser</code></td><td>3</td></tr>
 * <tr><td>35</td><td>public</td><td><code>onConsoleMessage</code></td><td>1</td></tr>
 * <tr><td>36</td><td>public</td><td><code>onShowCustomView</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class WebChromeClient {

    public interface CustomViewCallback {
        void onCustomViewHidden();
    }

    public static abstract class FileChooserParams {
        public static final int MODE_OPEN = 0;
        public static final int MODE_OPEN_FOLDER = 2;
        public static final int MODE_OPEN_MULTIPLE = 1;
        public static final int MODE_SAVE = 3;

        @Nullable
        public static Uri[] parseResult(int index, Intent intent) {
            if (!DongSdkManager.isDongCore()) {
                return android.webkit.WebChromeClient.FileChooserParams.parseResult(index, intent);
            }
            m.a();
            return null;
        }

        public abstract Intent createIntent();

        public abstract String[] getAcceptTypes();

        @Nullable
        public abstract String getFilenameHint();

        public abstract int getMode();

        @Nullable
        public abstract CharSequence getTitle();

        public abstract boolean isCaptureEnabled();
    }

    @Nullable
    public Bitmap getDefaultVideoPoster() {
        return null;
    }

    public String getErrorPageContent(String text, int index, String text2) {
        return null;
    }

    @Nullable
    public View getVideoLoadingProgressView() {
        return null;
    }

    public void getVisitedHistory(ValueCallback<String[]> valueCallback) {
    }

    public void onCloseWindow(WebView webView) {
    }

    @Deprecated
    public void onConsoleMessage(String text, int index, String text2) {
    }

    public boolean onCreateWindow(WebView webView, boolean flag, boolean flag12, Message message) {
        return false;
    }

    @Deprecated
    public void onExceededDatabaseQuota(String text, String text2, long value, long value12, long value13, WebStorage.QuotaUpdater quotaUpdater) {
    }

    public void onGeolocationPermissionsHidePrompt() {
    }

    public void onGeolocationPermissionsShowPrompt(String text, GeolocationPermissions.Callback callback) {
    }

    public void onHideCustomView() {
    }

    public boolean onJsAlert(WebView webView, String text, String text2, JsResult jsResult) {
        return false;
    }

    public boolean onJsBeforeUnload(WebView webView, String text, String text2, JsResult jsResult) {
        return false;
    }

    public boolean onJsConfirm(WebView webView, String text, String text2, JsResult jsResult) {
        return false;
    }

    public boolean onJsPrompt(WebView webView, String text, String text2, String text3, JsPromptResult jsPromptResult) {
        return false;
    }

    @Deprecated
    public boolean onJsTimeout() {
        return false;
    }

    public void onPermissionRequest(PermissionRequest permissionRequest) {
    }

    public void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
    }

    public void onProgressChanged(WebView webView, int index) {
    }

    @Deprecated
    public void onReachedMaxAppCacheSize(long value, long value12, WebStorage.QuotaUpdater quotaUpdater) {
    }

    public void onReceivedIcon(WebView webView, Bitmap bitmap) {
    }

    public void onReceivedTitle(WebView webView, String text) {
    }

    public void onReceivedTouchIconUrl(WebView webView, String text, boolean flag) {
    }

    public void onRequestFocus(WebView webView) {
    }

    @Deprecated
    public void onShowCustomView(View view, int index, CustomViewCallback customViewCallback) {
    }

    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, FileChooserParams fileChooserParams) {
        return false;
    }

    @Deprecated
    public void openFileChooser(ValueCallback<Uri> valueCallback, String text, String text2) {
    }

    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        return false;
    }

    public void onShowCustomView(View view, CustomViewCallback customViewCallback) {
    }
}
