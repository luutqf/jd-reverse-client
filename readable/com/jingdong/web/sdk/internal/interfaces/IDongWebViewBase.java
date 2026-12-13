package com.jingdong.web.sdk.internal.interfaces;

import android.graphics.Bitmap;
import android.graphics.Picture;
import android.net.http.SslCertificate;
import android.os.Bundle;
import android.os.Message;
import android.print.PrintDocumentAdapter;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import com.jingdong.web.sdk.external.interfaces.IDongWebViewExtension;
import com.jingdong.web.sdk.external.interfaces.IWebViewCallbackClient;
import com.jingdong.web.sdk.webkit.DownloadListener;
import com.jingdong.web.sdk.webkit.ValueCallback;
import com.jingdong.web.sdk.webkit.WebView;
import com.jingdong.web.sdk.webkit.WebViewRenderProcess;
import java.io.File;
import java.util.Map;
import java.util.concurrent.Executor;

/**
 * 逆向注释：`com/jingdong/web/sdk/internal/interfaces/IDongWebViewBase.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface IDongWebViewBase {
    void addJavascriptInterface(Object obj, String text);

    boolean canGoBack();

    boolean canGoBackOrForward(int index);

    boolean canGoForward();

    boolean canZoomIn();

    boolean canZoomOut();

    Picture capturePicture();

    void clearCache(boolean flag);

    void clearFormData();

    void clearHistory();

    void clearMatches();

    void clearSslPreferences();

    void clearView();

    int computeHorizontalScrollExtent();

    int computeHorizontalScrollOffset();

    int computeHorizontalScrollRange();

    int computeVerticalScrollExtent();

    int computeVerticalScrollOffset();

    int computeVerticalScrollRange();

    IDongWebBackForwardList copyBackForwardList();

    PrintDocumentAdapter createPrintDocumentAdapter(String text);

    void destroy();

    void documentHasImages(Message message);

    void evaluateJavascript(String text, ValueCallback<String> valueCallback);

    int findAll(String text);

    void findAllAsync(String text);

    void findNext(boolean flag);

    void flingScroll(int index, int index12);

    void freeMemory();

    SslCertificate getCertificate();

    int getContentHeight();

    int getContentWidth();

    IDongWebViewExtension getDongWebViewExtension();

    Bitmap getFavicon();

    WebView.HitTestResult getHitTestResult();

    String[] getHttpAuthUsernamePassword(String text, String text2);

    String getOriginalUrl();

    int getProgress();

    View getRealWebView();

    int getRendererRequestedPriority();

    float getScale();

    IDongWebSettings getSettings();

    String getTitle();

    String getUrl();

    int getVisibleTitleHeight();

    WebViewRenderProcess getWebViewRenderProcess();

    View getZoomControls();

    void goBack();

    void goBackOrForward(int index);

    void goForward();

    void invokeZoomPicker();

    boolean isPaused();

    boolean isPrivateBrowsingEnabled();

    void loadData(String text, String text2, String text3);

    void loadDataWithBaseURL(String text, String text2, String text3, String text4, String text5);

    void loadUrl(String text);

    void loadUrl(String text, Map<String, String> map);

    void onPause();

    void onResume();

    void onSizeChanged(int index, int index12, int index13, int index14);

    boolean overlayHorizontalScrollbar();

    boolean overlayVerticalScrollbar();

    boolean pageDown(boolean flag);

    boolean pageUp(boolean flag);

    void pauseTimers();

    void postUrl(String text, byte[] bytes);

    void postVisualStateCallback(long value, WebView.VisualStateCallback visualStateCallback);

    void reload();

    void removeJavascriptInterface(String text);

    void requestFocusNodeHref(Message message);

    void requestImageRef(Message message);

    boolean restorePicture(Bundle bundle, File file);

    IDongWebBackForwardList restoreState(Bundle bundle);

    void resumeTimers();

    void savePassword(String text, String text2, String text3);

    boolean savePicture(Bundle bundle, File file);

    IDongWebBackForwardList saveState(Bundle bundle);

    void saveWebArchive(String text);

    void saveWebArchive(String text, boolean flag, ValueCallback<String> valueCallback);

    void setCertificate(SslCertificate sslCertificate);

    void setDownloadListener(DownloadListener downloadListener);

    void setFindListener(WebView.FindListener findListener);

    void setHorizontalScrollbarOverlay(boolean flag);

    void setHttpAuthUsernamePassword(String text, String text2, String text3, String text4);

    void setInitialScale(int index);

    void setMapTrackballToArrowKeys(boolean flag);

    void setNetworkAvailable(boolean flag);

    void setPictureListener(WebView.PictureListener pictureListener);

    void setRendererPriorityPolicy(int index, boolean flag);

    void setVerticalScrollbarOverlay(boolean flag);

    void setWebChromeClient(IDongWebChromeClient iDongWebChromeClient);

    void setWebViewCallbackClient(IWebViewCallbackClient iWebViewCallbackClient);

    void setWebViewClient(IDongWebViewClient iDongWebViewClient);

    void setWebViewRenderProcessClient(Executor executor, @NonNull IDongWebViewRenderProcessClient iDongWebViewRenderProcessClient);

    void stopLoading();

    void super_computeScroll();

    boolean super_dispatchTouchEvent(MotionEvent motionEvent);

    boolean super_onInterceptTouchEvent(MotionEvent motionEvent);

    void super_onOverScrolled(int index, int index12, boolean flag, boolean flag12);

    void super_onScrollChanged(int index, int index12, int index13, int index14);

    boolean super_onTouchEvent(MotionEvent motionEvent);

    boolean super_overScrollBy(int index, int index12, int index13, int index14, int index15, int index16, int index17, int index18, boolean flag);

    void zoomBy(float floatValue11);

    boolean zoomIn();

    boolean zoomOut();
}
