package com.jingdong.web.sdk.internal.interfaces;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Message;
import android.view.View;
import androidx.annotation.Nullable;
import com.jingdong.web.sdk.webkit.ConsoleMessage;
import com.jingdong.web.sdk.webkit.GeolocationPermissions;
import com.jingdong.web.sdk.webkit.JsPromptResult;
import com.jingdong.web.sdk.webkit.JsResult;
import com.jingdong.web.sdk.webkit.PermissionRequest;
import com.jingdong.web.sdk.webkit.ValueCallback;
import com.jingdong.web.sdk.webkit.WebChromeClient;
import com.jingdong.web.sdk.webkit.WebStorage;

/**
 * 逆向注释：`com/jingdong/web/sdk/internal/interfaces/IDongWebChromeClient.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface IDongWebChromeClient {
    @Nullable
    Bitmap getDefaultVideoPoster();

    String getErrorPageContent(String text, int index, String text2);

    @Nullable
    View getVideoLoadingProgressView();

    void getVisitedHistory(ValueCallback<String[]> valueCallback);

    void onCloseWindow(IDongWebViewBase iDongWebViewBase);

    @Deprecated
    void onConsoleMessage(String text, int index, String text2);

    boolean onConsoleMessage(ConsoleMessage consoleMessage);

    boolean onCreateWindow(IDongWebViewBase iDongWebViewBase, boolean flag, boolean flag12, Message message);

    @Deprecated
    void onExceededDatabaseQuota(String text, String text2, long value, long value12, long value13, WebStorage.QuotaUpdater quotaUpdater);

    void onGeolocationPermissionsHidePrompt();

    void onGeolocationPermissionsShowPrompt(String text, GeolocationPermissions.Callback callback);

    void onHideCustomView();

    boolean onJsAlert(IDongWebViewBase iDongWebViewBase, String text, String text2, JsResult jsResult);

    boolean onJsBeforeUnload(IDongWebViewBase iDongWebViewBase, String text, String text2, JsResult jsResult);

    boolean onJsConfirm(IDongWebViewBase iDongWebViewBase, String text, String text2, JsResult jsResult);

    boolean onJsPrompt(IDongWebViewBase iDongWebViewBase, String text, String text2, String text3, JsPromptResult jsPromptResult);

    @Deprecated
    boolean onJsTimeout();

    void onPermissionRequest(PermissionRequest permissionRequest);

    void onPermissionRequestCanceled(PermissionRequest permissionRequest);

    void onProgressChanged(IDongWebViewBase iDongWebViewBase, int index);

    @Deprecated
    void onReachedMaxAppCacheSize(long value, long value12, WebStorage.QuotaUpdater quotaUpdater);

    void onReceivedIcon(IDongWebViewBase iDongWebViewBase, Bitmap bitmap);

    void onReceivedTitle(IDongWebViewBase iDongWebViewBase, String text);

    void onReceivedTouchIconUrl(IDongWebViewBase iDongWebViewBase, String text, boolean flag);

    void onRequestFocus(IDongWebViewBase iDongWebViewBase);

    @Deprecated
    void onShowCustomView(View view, int index, WebChromeClient.CustomViewCallback customViewCallback);

    void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback);

    boolean onShowFileChooser(IDongWebViewBase iDongWebViewBase, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams);

    @Deprecated
    void openFileChooser(ValueCallback<Uri> valueCallback, String text, String text2);
}
