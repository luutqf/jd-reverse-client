package com.jingdong.web.sdk.internal.interfaces;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Message;
import android.view.InputEvent;
import android.view.KeyEvent;
import com.jingdong.web.sdk.webkit.ClientCertRequest;
import com.jingdong.web.sdk.webkit.HttpAuthHandler;
import com.jingdong.web.sdk.webkit.RenderProcessGoneDetail;
import com.jingdong.web.sdk.webkit.SslErrorHandler;
import com.jingdong.web.sdk.webkit.WebResourceError;
import com.jingdong.web.sdk.webkit.WebResourceRequest;
import com.jingdong.web.sdk.webkit.WebResourceResponse;

/**
 * 逆向注释：`com/jingdong/web/sdk/internal/interfaces/IDongWebViewClient.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface IDongWebViewClient {
    void doUpdateVisitedHistory(IDongWebViewBase iDongWebViewBase, String text, boolean flag);

    void onContentSizeChanged(IDongWebViewBase iDongWebViewBase, int index, int index12);

    void onDetectedBlankScreen(IDongWebViewBase iDongWebViewBase, String text, int index);

    void onFormResubmission(IDongWebViewBase iDongWebViewBase, Message message, Message message2);

    void onLoadResource(IDongWebViewBase iDongWebViewBase, String text);

    void onPageCommitVisible(IDongWebViewBase iDongWebViewBase, String text);

    void onPageFinished(IDongWebViewBase iDongWebViewBase, String text);

    void onPageStarted(IDongWebViewBase iDongWebViewBase, String text, Bitmap bitmap);

    void onReceivedClientCertRequest(IDongWebViewBase iDongWebViewBase, ClientCertRequest clientCertRequest);

    void onReceivedError(IDongWebViewBase iDongWebViewBase, int index, String text, String text2);

    void onReceivedError(IDongWebViewBase iDongWebViewBase, WebResourceRequest webResourceRequest, WebResourceError webResourceError);

    void onReceivedHttpAuthRequest(IDongWebViewBase iDongWebViewBase, HttpAuthHandler httpAuthHandler, String text, String text2);

    void onReceivedHttpError(IDongWebViewBase iDongWebViewBase, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse);

    void onReceivedLoginRequest(IDongWebViewBase iDongWebViewBase, String text, String text2, String text3);

    void onReceivedSslError(IDongWebViewBase iDongWebViewBase, SslErrorHandler sslErrorHandler, SslError sslError);

    boolean onRenderProcessGone(IDongWebViewBase iDongWebViewBase, RenderProcessGoneDetail renderProcessGoneDetail);

    void onScaleChanged(IDongWebViewBase iDongWebViewBase, float floatValue11, float floatValue12);

    void onTooManyRedirects(IDongWebViewBase iDongWebViewBase, Message message, Message message2);

    void onUnhandledInputEvent(IDongWebViewBase iDongWebViewBase, InputEvent inputEvent);

    void onUnhandledKeyEvent(IDongWebViewBase iDongWebViewBase, KeyEvent keyEvent);

    WebResourceResponse shouldInterceptRequest(IDongWebViewBase iDongWebViewBase, WebResourceRequest webResourceRequest);

    WebResourceResponse shouldInterceptRequest(IDongWebViewBase iDongWebViewBase, String text);

    boolean shouldOverrideKeyEvent(IDongWebViewBase iDongWebViewBase, KeyEvent keyEvent);

    boolean shouldOverrideUrlLoading(IDongWebViewBase iDongWebViewBase, WebResourceRequest webResourceRequest);

    boolean shouldOverrideUrlLoading(IDongWebViewBase iDongWebViewBase, String text);
}
