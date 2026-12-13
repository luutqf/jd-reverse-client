package com.jingdong.web.sdk.f;

import android.view.MotionEvent;
import android.view.View;
import com.jingdong.web.sdk.external.interfaces.IWebViewCallbackClient;
import com.jingdong.web.sdk.webkit.WebView;

/**
 * 逆向注释：`com/jingdong/web/sdk/f/d.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`webViewField2`。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>computeScroll</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>dispatchTouchEvent</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onInterceptTouchEvent</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onOverScrolled</code></td><td>5</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onScrollChanged</code></td><td>5</td></tr>
 * <tr><td>6</td><td>public</td><td><code>onTouchEvent</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>overScrollBy</code></td><td>10</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class IWebViewCallbackClientDelegate implements IWebViewCallbackClient {

    /* JADX INFO: renamed from: CookieManagerHolder, reason: collision with root package name */
    public final WebView webViewField2;

    /* JADX INFO: renamed from: FeatureGroupAdapter, reason: collision with root package name */
    public final /* synthetic */ WebView webViewField3;

    public IWebViewCallbackClientDelegate(WebView webView, WebView webView2) {
        this.webViewField3 = webView;
        this.webViewField2 = webView2;
    }

    @Override // com.jingdong.web.sdk.external.interfaces.IWebViewCallbackClient
    public final void computeScroll(View view) {
        this.webViewField2.super_computeScroll();
    }

    @Override // com.jingdong.web.sdk.external.interfaces.IWebViewCallbackClient
    public final boolean dispatchTouchEvent(MotionEvent motionEvent, View view) {
        return this.webViewField2.super_dispatchTouchEvent(motionEvent);
    }

    @Override // com.jingdong.web.sdk.external.interfaces.IWebViewCallbackClient
    public final /* bridge */ /* synthetic */ void invalidate() {
    }

    @Override // com.jingdong.web.sdk.external.interfaces.IWebViewCallbackClient
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent, View view) {
        return this.webViewField2.super_onInterceptTouchEvent(motionEvent);
    }

    @Override // com.jingdong.web.sdk.external.interfaces.IWebViewCallbackClient
    public final void onOverScrolled(int index, int index12, boolean flag, boolean flag12, View view) {
        this.webViewField2.super_onOverScrolled(index, index12, flag, flag12);
    }

    @Override // com.jingdong.web.sdk.external.interfaces.IWebViewCallbackClient
    public final void onScrollChanged(int index, int index12, int index13, int index14, View view) {
        this.webViewField2.super_onScrollChanged(index, index12, index13, index14);
        this.webViewField3.onScrollChanged(index, index12, index13, index14);
    }

    @Override // com.jingdong.web.sdk.external.interfaces.IWebViewCallbackClient
    public final boolean onTouchEvent(MotionEvent motionEvent, View view) {
        try {
            return this.webViewField2.super_onTouchEvent(motionEvent);
        } catch (Throwable error2) {
            error2.printStackTrace();
            return false;
        }
    }

    @Override // com.jingdong.web.sdk.external.interfaces.IWebViewCallbackClient
    public final boolean overScrollBy(int index, int index12, int index13, int index14, int index15, int index16, int index17, int index18, boolean flag, View view) {
        return this.webViewField2.super_overScrollBy(index, index12, index13, index14, index15, index16, index17, index18, flag);
    }
}
