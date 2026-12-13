package com.jingdong.web.sdk.webkit;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.graphics.Bitmap;
import android.graphics.Picture;
import android.graphics.Rect;
import android.net.http.SslCertificate;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.print.PrintDocumentAdapter;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.web.sdk.DongSdkManager;
import com.jingdong.web.sdk.DongSettings;
import com.jingdong.web.sdk.c.WebSdkEnvironment;
import com.jingdong.web.sdk.d.WebSdkMarkerImpl;
import com.jingdong.web.sdk.e.JdStatEndpoints;
import com.jingdong.web.sdk.e.JsNativeInvoker;
import com.jingdong.web.sdk.external.interfaces.IDongWebViewExtension;
import com.jingdong.web.sdk.external.interfaces.IWebViewCallbackClient;
import com.jingdong.web.sdk.f.IWebViewCallbackClientDelegate;
import com.jingdong.web.sdk.g.VisualStateCallbackDelegate;
import com.jingdong.web.sdk.g.WebChromeClientDelegate;
import com.jingdong.web.sdk.g.JdWebViewClient;
import com.jingdong.web.sdk.g.WebViewRenderProcessDelegate;
import com.jingdong.web.sdk.g.WebViewRenderProcessClientDelegate;
import com.jingdong.web.sdk.g.WebViewDelegate;
import com.jingdong.web.sdk.utils.XLog;
import java.io.File;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import tv.danmaku.ijk.media.pha.JDHPlayerJSEvent;

/**
 * 逆向注释：`com/jingdong/web/sdk/webkit/WebView.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`RENDERER_PRIORITY_BOUND`、`RENDERER_PRIORITY_IMPORTANT`、`RENDERER_PRIORITY_WAIVED`、`SCHEME_GEO`、`SCHEME_MAILTO`、`SCHEME_TEL`、`TAG`、`sSysWebViewCreated`、`tField`、`webSettingsField2`、`webChromeClientField2`、`webViewClientField2`。
 *
 * <h3>成员方法（138 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getExtra</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getType</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onComplete</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getWebView</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>setWebView</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>clearClientCertPreferences</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>disableWebView</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>findAddress</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getCurrentWebViewPackage</code></td><td>0</td></tr>
 * <tr><td>10</td><td>private</td><td><code>getDefaultWebViewCallbackClient</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getPluginList</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>setDataDirectorySuffix</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>setDataDirectorySuffixSafe</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>setWebContentsDebuggingEnabled</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>a</code></td><td>4</td></tr>
 * <tr><td>16</td><td>public</td><td><code>addJavascriptInterface</code></td><td>2</td></tr>
 * <tr><td>17</td><td>public</td><td><code>canGoBack</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>canGoBackOrForward</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>canGoForward</code></td><td>0</td></tr>
 * <tr><td>20</td><td>public</td><td><code>canZoomIn</code></td><td>0</td></tr>
 * <tr><td>21</td><td>public</td><td><code>canZoomOut</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>capturePicture</code></td><td>0</td></tr>
 * <tr><td>23</td><td>public</td><td><code>clearCache</code></td><td>1</td></tr>
 * <tr><td>24</td><td>public</td><td><code>clearFormData</code></td><td>0</td></tr>
 * <tr><td>25</td><td>public</td><td><code>clearHistory</code></td><td>0</td></tr>
 * <tr><td>26</td><td>public</td><td><code>clearMatches</code></td><td>0</td></tr>
 * <tr><td>27</td><td>public</td><td><code>clearSslPreferences</code></td><td>0</td></tr>
 * <tr><td>28</td><td>public</td><td><code>clearView</code></td><td>0</td></tr>
 * <tr><td>29</td><td>public</td><td><code>computeHorizontalScrollExtent</code></td><td>0</td></tr>
 * <tr><td>30</td><td>public</td><td><code>computeHorizontalScrollOffset</code></td><td>0</td></tr>
 * <tr><td>31</td><td>public</td><td><code>computeHorizontalScrollRange</code></td><td>0</td></tr>
 * <tr><td>32</td><td>public</td><td><code>computeScroll</code></td><td>0</td></tr>
 * <tr><td>33</td><td>public</td><td><code>computeVerticalScrollExtent</code></td><td>0</td></tr>
 * <tr><td>34</td><td>public</td><td><code>computeVerticalScrollOffset</code></td><td>0</td></tr>
 * <tr><td>35</td><td>public</td><td><code>computeVerticalScrollRange</code></td><td>0</td></tr>
 * <tr><td>36</td><td>public</td><td><code>copyBackForwardList</code></td><td>0</td></tr>
 * <tr><td>37</td><td>public</td><td><code>createPrintDocumentAdapter</code></td><td>1</td></tr>
 * <tr><td>38</td><td>public</td><td><code>destroy</code></td><td>0</td></tr>
 * <tr><td>39</td><td>public</td><td><code>dispatchKeyEvent</code></td><td>1</td></tr>
 * <tr><td>40</td><td>public</td><td><code>documentHasImages</code></td><td>1</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 98 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class WebView extends FrameLayout {
    public static final int RENDERER_PRIORITY_BOUND = 1;
    public static final int RENDERER_PRIORITY_IMPORTANT = 2;
    public static final int RENDERER_PRIORITY_WAIVED = 0;
    public static final String SCHEME_GEO = "geo:0,0?q=";
    public static final String SCHEME_MAILTO = "mailto:";
    public static final String SCHEME_TEL = "tel:";
    public static final String TAG = "DongWebView";
    public static boolean sSysWebViewCreated;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t tField;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WebSettings webSettingsField2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WebChromeClient webChromeClientField2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public WebViewClient webViewClientField2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d dField;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WebViewRenderProcessClient webViewRenderProcessClientField2;

    public interface FindListener {
        void onFindResultReceived(int index, int index12, boolean flag);
    }

    public static class HitTestResult {

        @Deprecated
        public static final int ANCHOR_TYPE = 1;
        public static final int EDIT_TEXT_TYPE = 9;
        public static final int EMAIL_TYPE = 4;
        public static final int GEO_TYPE = 3;

        @Deprecated
        public static final int IMAGE_ANCHOR_TYPE = 6;
        public static final int IMAGE_TYPE = 5;
        public static final int PHONE_TYPE = 2;
        public static final int SRC_ANCHOR_TYPE = 7;
        public static final int SRC_IMAGE_ANCHOR_TYPE = 8;
        public static final int UNKNOWN_TYPE = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int intField32;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String stringField27;

        public HitTestResult(int index, String text2) {
            this.intField32 = index;
            this.stringField27 = text2;
        }

        @Nullable
        public String getExtra() {
            return this.stringField27;
        }

        public int getType() {
            return this.intField32;
        }
    }

    @Deprecated
    public interface PictureListener {
        @Deprecated
        void onNewPicture(WebView webView, @Nullable Picture picture);
    }

    public static abstract class VisualStateCallback {
        public abstract void onComplete(long value);
    }

    public static class WebViewTransport {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WebView webViewField7;

        @Nullable
        public synchronized WebView getWebView() {
            return this.webViewField7;
        }

        public synchronized void setWebView(@Nullable WebView webView) {
            this.webViewField7 = webView;
        }
    }

    public WebView(@NonNull Context context) {
        this(context, (AttributeSet) null, 0);
    }

    public static void clearClientCertPreferences(@Nullable Runnable runnable) {
        m.a(android.webkit.WebView.class, (Object) null, "clearClientCertPreferences", new Class[]{Runnable.class}, runnable);
    }

    public static void disableWebView() {
        if (Build.VERSION.SDK_INT >= 28) {
            android.webkit.WebView.disableWebView();
        }
    }

    @Nullable
    @Deprecated
    public static String findAddress(String text2) {
        return (String) m.a(android.webkit.WebView.class, null, "findAddress", text2);
    }

    @Nullable
    @SuppressLint({"WebViewApiAvailability"})
    public static PackageInfo getCurrentWebViewPackage() {
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                return android.webkit.WebView.getCurrentWebViewPackage();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private IWebViewCallbackClient getDefaultWebViewCallbackClient() {
        if (this.dField == null) {
            this.dField = new d(this, this);
        }
        return this.dField;
    }

    @Deprecated
    public static synchronized Object getPluginList() {
        return m.a(android.webkit.WebView.class, null, "getPluginList", new Object[0]);
    }

    public static void setDataDirectorySuffix(@NonNull String text2) {
        XLog.getIByString2(TAG, "setDataDirectorySuffix: " + text2);
        if (Build.VERSION.SDK_INT >= 28) {
            android.webkit.WebView.setDataDirectorySuffix(text2);
        }
    }

    public static void setDataDirectorySuffixSafe(Context context) {
        setDataDirectorySuffixSafe(context, null);
    }

    public static void setWebContentsDebuggingEnabled(boolean flag) {
        m.a(android.webkit.WebView.class, null, "setWebContentsDebuggingEnabled", Boolean.valueOf(flag));
    }

    public final void getAByContext(Context context, AttributeSet attributeSet, int index, int index12) {
        try {
            t tVar = new t(context, attributeSet, getDefaultWebViewCallbackClient());
            this.tField = tVar;
            addView(tVar, new ViewGroup.LayoutParams(-1, -1));
            try {
                HashMap map = new HashMap();
                map.put("coreType", String.valueOf(5));
                error.a("coreStartup", map);
            } catch (Throwable error2) {
                error2.printStackTrace();
            }
            this.tField.setWebViewClient(new q(this, new WebViewClient()));
        } catch (Throwable error3) {
            error3.printStackTrace();
        }
    }

    @SuppressLint({"JavascriptInterface"})
    public void addJavascriptInterface(@NonNull Object obj, @NonNull String text2) {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.addJavascriptInterface(obj, text2);
        }
    }

    public boolean canGoBack() {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.canGoBack();
        }
        return false;
    }

    public boolean canGoBackOrForward(int index) {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.canGoBackOrForward(index);
        }
        return false;
    }

    public boolean canGoForward() {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.canGoForward();
        }
        return false;
    }

    @Deprecated
    public boolean canZoomIn() {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.canZoomIn();
        }
        return false;
    }

    @Deprecated
    public boolean canZoomOut() {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.canZoomOut();
        }
        return false;
    }

    @Deprecated
    public Picture capturePicture() {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.capturePicture();
        }
        return null;
    }

    public void clearCache(boolean flag) {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.clearCache(flag);
        }
    }

    public void clearFormData() {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.clearFormData();
        }
    }

    public void clearHistory() {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.clearHistory();
        }
    }

    public void clearMatches() {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.clearMatches();
        }
    }

    public void clearSslPreferences() {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.clearSslPreferences();
        }
    }

    @Deprecated
    public void clearView() {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.clearView();
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.computeHorizontalScrollExtent();
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.computeHorizontalScrollOffset();
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.computeHorizontalScrollRange();
        }
        return 0;
    }

    @Override // android.view.View
    public void computeScroll() {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.iWebViewCallbackClientField.computeScroll(tVar);
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.computeVerticalScrollExtent();
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.computeVerticalScrollOffset();
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.computeVerticalScrollRange();
        }
        return 0;
    }

    @NonNull
    public WebBackForwardList copyBackForwardList() {
        android.webkit.WebBackForwardList webBackForwardListCopyBackForwardList;
        t tVar = this.tField;
        if (tVar == null || (webBackForwardListCopyBackForwardList = tVar.copyBackForwardList()) == null) {
            return null;
        }
        return new WebBackForwardList(null, webBackForwardListCopyBackForwardList);
    }

    @NonNull
    public PrintDocumentAdapter createPrintDocumentAdapter(@NonNull String text2) {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.createPrintDocumentAdapter(text2);
        }
        return null;
    }

    public void destroy() {
        removeAllViews();
        this.webSettingsField2 = null;
        this.webViewClientField2 = null;
        this.webChromeClientField2 = null;
        this.webViewRenderProcessClientField2 = null;
        this.dField = null;
        if (this.tField != null) {
            XLog.getDByString2(TAG, "system webview destroyed");
            this.tField.destroy();
            this.tField = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.dispatchKeyEvent(keyEvent);
        }
        return false;
    }

    public void documentHasImages(@NonNull Message message) {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.documentHasImages(message);
        }
    }

    public void evaluateJavascript(String text2, ValueCallback<String> valueCallback) {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.evaluateJavascript(text2, valueCallback);
        }
    }

    @Deprecated
    public int findAll(String text2) {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.findAll(text2);
        }
        return 0;
    }

    public void findAllAsync(@NonNull String text2) {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.findAllAsync(text2);
        }
    }

    public void findNext(boolean flag) {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.findNext(flag);
        }
    }

    public void flingScroll(int index, int index12) {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.flingScroll(index, index12);
        }
    }

    @Deprecated
    public void freeMemory() {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.freeMemory();
        }
    }

    @Nullable
    public SslCertificate getCertificate() {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.getCertificate();
        }
        return null;
    }

    @ViewDebug.ExportedProperty(category = "webview")
    public int getContentHeight() {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.getContentHeight();
        }
        return 0;
    }

    @ViewDebug.ExportedProperty(category = "webview")
    public int getContentWidth() {
        t tVar = this.tField;
        if (tVar != null) {
            return ((Integer) m.a(android.webkit.WebView.class, tVar, "getContentWidth", new Object[0])).intValue();
        }
        return 0;
    }

    public IDongWebViewExtension getDongWebViewExtension() {
        return null;
    }

    @Nullable
    public Bitmap getFavicon() {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.getFavicon();
        }
        return null;
    }

    @NonNull
    public HitTestResult getHitTestResult() {
        t tVar = this.tField;
        if (tVar == null || tVar.getHitTestResult() == null) {
            return null;
        }
        return new HitTestResult(this.tField.getHitTestResult().getType(), this.tField.getHitTestResult().getExtra());
    }

    @Nullable
    @Deprecated
    public String[] getHttpAuthUsernamePassword(String text2, String text22) {
        t tVar = this.tField;
        return tVar != null ? tVar.getHttpAuthUsernamePassword(text2, text22) : new String[0];
    }

    @ViewDebug.ExportedProperty(category = "webview")
    @Nullable
    public String getOriginalUrl() {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.getOriginalUrl();
        }
        return null;
    }

    public int getProgress() {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.getProgress();
        }
        return 0;
    }

    public View getRealWebView() {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar;
        }
        return null;
    }

    public int getRendererRequestedPriority() {
        t tVar = this.tField;
        if (tVar == null || Build.VERSION.SDK_INT < 26) {
            return 0;
        }
        return tVar.getRendererRequestedPriority();
    }

    @ViewDebug.ExportedProperty(category = "webview")
    @Deprecated
    public float getScale() {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.getScale();
        }
        return 0.0f;
    }

    @NonNull
    public WebSettings getSettings() {
        WebSettings webSettings = this.webSettingsField2;
        if (webSettings != null) {
            return webSettings;
        }
        t tVar = this.tField;
        if (tVar != null) {
            this.webSettingsField2 = new WebSettings(null, tVar.getSettings());
        } else {
            this.webSettingsField2 = new WebSettings(null, null);
        }
        return this.webSettingsField2;
    }

    @ViewDebug.ExportedProperty(category = "webview")
    @Nullable
    public String getTitle() {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.getTitle();
        }
        return null;
    }

    @Nullable
    public String getUrl() {
        t tVar = this.tField;
        return tVar != null ? tVar.getUrl() : "";
    }

    @Deprecated
    public int getVisibleTitleHeight() {
        t tVar = this.tField;
        if (tVar != null) {
            return ((Integer) m.a(android.webkit.WebView.class, tVar, "getVisibleTitleHeight", new Object[0])).intValue();
        }
        return 0;
    }

    @Nullable
    public WebChromeClient getWebChromeClient() {
        return this.webChromeClientField2;
    }

    public int getWebScrollX() {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.getScrollX();
        }
        return 0;
    }

    public int getWebScrollY() {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.getScrollY();
        }
        return 0;
    }

    public WebViewClient getWebViewClient() {
        return this.webViewClientField2;
    }

    @Nullable
    public WebViewRenderProcess getWebViewRenderProcess() {
        android.webkit.WebViewRenderProcess webViewRenderProcess;
        t tVar = this.tField;
        if (tVar == null || Build.VERSION.SDK_INT < 29 || (webViewRenderProcess = tVar.getWebViewRenderProcess()) == null) {
            return null;
        }
        r rVar = r.rField;
        if (rVar == null || rVar.webViewRenderProcessField != webViewRenderProcess) {
            r.rField = new r(webViewRenderProcess);
        }
        return r.rField;
    }

    @Nullable
    public WebViewRenderProcessClient getWebViewRenderProcessClient() {
        return this.webViewRenderProcessClientField2;
    }

    @Deprecated
    public View getZoomControls() {
        t tVar = this.tField;
        if (tVar != null) {
            return (View) m.a(android.webkit.WebView.class, tVar, "getZoomControls", new Object[0]);
        }
        return null;
    }

    public void goBack() {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.goBack();
        }
    }

    public void goBackOrForward(int index) {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.goBackOrForward(index);
        }
    }

    public void goForward() {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.goForward();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.hasFocus();
        }
        return false;
    }

    public void invokeZoomPicker() {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.invokeZoomPicker();
        }
    }

    public boolean isDongCore() {
        return false;
    }

    public boolean isPaused() {
        t tVar = this.tField;
        if (tVar != null) {
            return ((Boolean) m.a(android.webkit.WebView.class, tVar, JDHPlayerJSEvent.IS_PAUSED, new Object[0])).booleanValue();
        }
        return false;
    }

    public boolean isPrivateBrowsingEnabled() {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.isPrivateBrowsingEnabled();
        }
        return false;
    }

    public void loadData(@NonNull String text2, @Nullable String text22, @Nullable String text3) {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.loadData(text2, text22, text3);
        }
    }

    public void loadDataWithBaseURL(@Nullable String text2, @NonNull String text22, @Nullable String text3, @Nullable String text4, @Nullable String text5) {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.loadDataWithBaseURL(text2, text22, text3, text4, text5);
        }
    }

    public void loadUrl(String text2) {
        if (this.tField != null) {
            XLog.getDByString2(TAG, "system webview loadUrl : " + text2);
            this.tField.loadUrl(text2);
        }
    }

    public void onPause() {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.onPause();
        }
    }

    public void onResume() {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.onResume();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int index, int index12, int index13, int index14) {
        super.onSizeChanged(index, index12, index13, index14);
        this.tField.onSizeChanged(index, index12, index13, index14);
    }

    @Deprecated
    public boolean overlayHorizontalScrollbar() {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.overlayHorizontalScrollbar();
        }
        return false;
    }

    @Deprecated
    public boolean overlayVerticalScrollbar() {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.overlayVerticalScrollbar();
        }
        return false;
    }

    public boolean pageDown(boolean flag) {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.pageDown(flag);
        }
        return false;
    }

    public boolean pageUp(boolean flag) {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.pageUp(flag);
        }
        return false;
    }

    public void pauseTimers() {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.pauseTimers();
        }
    }

    public void postUrl(@NonNull String text2, @NonNull byte[] bytes) {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.postUrl(text2, bytes);
        }
    }

    @SuppressLint({"WebViewApiAvailability"})
    public void postVisualStateCallback(long value, @NonNull VisualStateCallback visualStateCallback) {
        t tVar = this.tField;
        if (tVar == null || Build.VERSION.SDK_INT < 23) {
            return;
        }
        tVar.postVisualStateCallback(value, new getAByContext(visualStateCallback));
    }

    public void reload() {
        if (this.tField != null) {
            XLog.getIByString2(TAG, "system webview reload()");
            this.tField.reload();
        }
    }

    public void removeJavascriptInterface(@NonNull String text2) {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.removeJavascriptInterface(text2);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean flag) {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.requestChildRectangleOnScreen(view, rect, flag);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int index, Rect rect) {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.requestFocus(index, rect);
        }
        return false;
    }

    public void requestFocusNodeHref(@Nullable Message message) {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.requestFocusNodeHref(message);
        }
    }

    public void requestImageRef(@NonNull Message message) {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.requestImageRef(message);
        }
    }

    @Deprecated
    public boolean restorePicture(Bundle bundle, File file) {
        t tVar = this.tField;
        if (tVar != null) {
            return ((Boolean) m.a(Boolean.FALSE, tVar, "restorePicture", new Class[]{Bundle.class, File.class}, bundle, file)).booleanValue();
        }
        return false;
    }

    @Nullable
    public WebBackForwardList restoreState(@NonNull Bundle bundle) {
        android.webkit.WebBackForwardList webBackForwardListRestoreState;
        t tVar = this.tField;
        if (tVar == null || (webBackForwardListRestoreState = tVar.restoreState(bundle)) == null) {
            return null;
        }
        return new WebBackForwardList(null, webBackForwardListRestoreState);
    }

    public void resumeTimers() {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.resumeTimers();
        }
    }

    @Deprecated
    public void savePassword(String text2, String text22, String text3) {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.savePassword(text2, text22, text3);
        }
    }

    @Deprecated
    public boolean savePicture(Bundle bundle, File file) {
        t tVar = this.tField;
        if (tVar != null) {
            return ((Boolean) m.a(Boolean.FALSE, tVar, "savePicture", new Class[]{Bundle.class, File.class}, bundle, file)).booleanValue();
        }
        return false;
    }

    @Nullable
    public WebBackForwardList saveState(@NonNull Bundle bundle) {
        android.webkit.WebBackForwardList webBackForwardListSaveState;
        t tVar = this.tField;
        if (tVar == null || (webBackForwardListSaveState = tVar.saveState(bundle)) == null) {
            return null;
        }
        return new WebBackForwardList(null, webBackForwardListSaveState);
    }

    public void saveWebArchive(@NonNull String text2) {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.saveWebArchive(text2);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int index) {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.setBackgroundColor(index);
        }
        super.setBackgroundColor(index);
    }

    @Deprecated
    public void setCertificate(SslCertificate sslCertificate) {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.setCertificate(sslCertificate);
        }
    }

    public void setDownloadListener(@Nullable final DownloadListener downloadListener) {
        t tVar;
        if (downloadListener == null || (tVar = this.tField) == null) {
            return;
        }
        tVar.setDownloadListener(new android.webkit.DownloadListener() { // from class: rh0.w
            @Override // android.webkit.DownloadListener
            public final void onDownloadStart(String text2, String text22, String text3, String text4, long value) {
                downloadListener.onDownloadStart(text2, text22, text3, text4, value);
            }
        });
    }

    public void setFindListener(@Nullable final FindListener findListener) {
        t tVar;
        if (findListener == null || (tVar = this.tField) == null) {
            return;
        }
        tVar.setFindListener(new android.webkit.WebView.FindListener() { // from class: rh0.v
            @Override // android.webkit.WebView.FindListener
            public final void onFindResultReceived(int index, int index12, boolean flag) {
                findListener.onFindResultReceived(index, index12, flag);
            }
        });
    }

    @Deprecated
    public void setHorizontalScrollbarOverlay(boolean flag) {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.setHorizontalScrollbarOverlay(flag);
        }
    }

    @Deprecated
    public void setHttpAuthUsernamePassword(String text2, String text22, String text3, String text4) {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.setHttpAuthUsernamePassword(text2, text22, text3, text4);
        }
    }

    public void setInitialScale(int index) {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.setInitialScale(index);
        }
    }

    @Deprecated
    public void setMapTrackballToArrowKeys(boolean flag) {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.setMapTrackballToArrowKeys(flag);
        }
    }

    public void setNetworkAvailable(boolean flag) {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.setNetworkAvailable(flag);
        }
    }

    @Deprecated
    public void setPictureListener(final PictureListener pictureListener) {
        t tVar;
        if (pictureListener == null || (tVar = this.tField) == null) {
            return;
        }
        tVar.setPictureListener(new android.webkit.WebView.PictureListener() { // from class: rh0.x
            @Override // android.webkit.WebView.PictureListener
            public final void onNewPicture(WebView webView, Picture picture) {
                this.field67122.a(pictureListener, webView, picture);
            }
        });
    }

    public void setRendererPriorityPolicy(int index, boolean flag) {
        t tVar = this.tField;
        if (tVar == null || Build.VERSION.SDK_INT < 26) {
            return;
        }
        tVar.setRendererPriorityPolicy(index, flag);
    }

    @Override // android.view.View
    public void setScrollBarStyle(int index) {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.setScrollBarStyle(index);
        }
    }

    @Deprecated
    public void setVerticalScrollbarOverlay(boolean flag) {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.setVerticalScrollbarOverlay(flag);
        }
    }

    public void setWebChromeClient(WebChromeClient webChromeClient) {
        this.webChromeClientField2 = webChromeClient;
        t tVar = this.tField;
        if (tVar != null) {
            tVar.setWebChromeClient(webChromeClient != null ? new h(this, webChromeClient) : null);
        }
    }

    public void setWebViewCallbackClient(IWebViewCallbackClient iWebViewCallbackClient) {
        if (iWebViewCallbackClient == null) {
            iWebViewCallbackClient = getDefaultWebViewCallbackClient();
        }
        t tVar = this.tField;
        if (tVar != null) {
            tVar.setWebViewCallbackClient(iWebViewCallbackClient);
        }
    }

    public void setWebViewClient(@NonNull WebViewClient webViewClient) {
        this.webViewClientField2 = webViewClient;
        t tVar = this.tField;
        if (tVar != null) {
            tVar.setWebViewClient(webViewClient != null ? new q(this, webViewClient) : null);
        }
    }

    public void setWebViewRenderProcessClient(@NonNull WebViewRenderProcessClient webViewRenderProcessClient) {
        setWebViewRenderProcessClient(null, webViewRenderProcessClient);
    }

    public void stopLoading() {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.stopLoading();
        }
    }

    public void super_computeScroll() {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.a();
        }
    }

    public boolean super_dispatchTouchEvent(MotionEvent motionEvent) {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.a(motionEvent);
        }
        return false;
    }

    public boolean super_onInterceptTouchEvent(MotionEvent motionEvent) {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.b(motionEvent);
        }
        return false;
    }

    public void super_onOverScrolled(int index, int index12, boolean flag, boolean flag12) {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.a(index, index12, flag, flag12);
        }
    }

    public void super_onScrollChanged(int index, int index12, int index13, int index14) {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.a(index, index12, index13, index14);
        }
    }

    public boolean super_onTouchEvent(MotionEvent motionEvent) {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.c(motionEvent);
        }
        return false;
    }

    public boolean super_overScrollBy(int index, int index12, int index13, int index14, int index15, int index16, int index17, int index18, boolean flag) {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.a(index, index12, index13, index14, index15, index16, index17, index18, flag);
        }
        return false;
    }

    public void zoomBy(float floatValue11) {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.zoomBy(floatValue11);
        }
    }

    public boolean zoomIn() {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.zoomIn();
        }
        return false;
    }

    public boolean zoomOut() {
        t tVar = this.tField;
        if (tVar != null) {
            return tVar.zoomOut();
        }
        return false;
    }

    public WebView(@NonNull Context context, @Nullable Bundle bundle) {
        this(context, (AttributeSet) null, 0, bundle);
    }

    public static void setDataDirectorySuffixSafe(Context context, String text2) {
        if (TextUtils.isEmpty(text2)) {
            text2 = com.jingdong.web.sdk.e.EventSenderBase.isEventUID();
            String packageName = context.getPackageName();
            if (!TextUtils.isEmpty(text2)) {
                if (!TextUtils.isEmpty(packageName)) {
                    text2 = text2.length() > packageName.length() ? text2.replaceAll(packageName, "") : text2.replaceAll(packageName, "main");
                }
                if (text2.contains(TNConstants.COLON)) {
                    text2 = text2.replaceAll(TNConstants.COLON, "");
                }
                char c11 = File.separatorChar;
                if (text2.indexOf(c11) >= 0) {
                    text2 = text2.replaceAll(String.valueOf(c11), "");
                }
            }
        }
        try {
            if (!com.jingdong.web.sdk.e.EventSenderBase.isEventUID(context)) {
                setDataDirectorySuffix(text2);
                return;
            }
            int index = Build.VERSION.SDK_INT;
            if (index >= 28 && ((Boolean) DongSdkManager.getDongSettings().getKey(DongSettings.KEY_FIX_APP_CLONE_ISSUE, Boolean.TRUE)).booleanValue()) {
                int iA = i.a(context);
                if (iA <= 0) {
                    XLog.getIByString2(TAG, "skip set webview data for main process due to: no file lock issue found");
                    return;
                }
                setDataDirectorySuffix(text2 + "_" + iA);
                return;
            }
            XLog.getIByString2(TAG, String.format(Locale.ENGLISH, "skip set webview data for main process due to: %s", index < 28 ? "android sdk below P" : "fix_app_clone_issue switch off"));
        } catch (Throwable error2) {
            com.jingdong.web.sdk.d.WebViewEventQueue eVar = com.jingdong.web.sdk.d.UuidProvider.field48135;
            String string = error2.toString();
            b bVar = new b();
            bVar.webViewErrorTokenField = new com.jingdong.web.sdk.d.WebViewErrorToken("other error", string);
            if (eVar.copyOnWriteArrayListField == null) {
                eVar.copyOnWriteArrayListField = new CopyOnWriteArrayList();
            }
            eVar.copyOnWriteArrayListField.add(bVar);
            XLog.getIByString2("TaskManager", "pending operation add: " + bVar);
            error2.printStackTrace();
        }
    }

    public void loadUrl(String text2, Map<String, String> map) {
        if (this.tField != null) {
            XLog.getDByString2(TAG, "system webview loadUrl");
            this.tField.loadUrl(text2, map);
        }
    }

    public void saveWebArchive(@NonNull String text2, boolean flag, @Nullable ValueCallback<String> valueCallback) {
        t tVar = this.tField;
        if (tVar != null) {
            tVar.saveWebArchive(text2, flag, valueCallback);
        }
    }

    public void setWebViewRenderProcessClient(Executor executor, @NonNull WebViewRenderProcessClient webViewRenderProcessClient) {
        this.webViewRenderProcessClientField2 = webViewRenderProcessClient;
        t tVar = this.tField;
        if (tVar == null || webViewRenderProcessClient == null || Build.VERSION.SDK_INT < 29) {
            return;
        }
        tVar.setWebViewRenderProcessClient(executor, new s(this, webViewRenderProcessClient));
    }

    public WebView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public WebView(@NonNull Context context, @Nullable AttributeSet attributeSet, int index) {
        this(context, attributeSet, index, 0);
    }

    public final /* synthetic */ void getAByContext(PictureListener pictureListener, android.webkit.WebView webView, Picture picture) {
        pictureListener.onNewPicture(this, picture);
    }

    public WebView(@NonNull Context context, @Nullable AttributeSet attributeSet, int index, int index12) {
        this(context, attributeSet, index, index12, null);
    }

    public WebView(@NonNull Context context, @Nullable AttributeSet attributeSet, int index, int index12, @Nullable Bundle bundle) {
        super(context, attributeSet, index, index12);
        getAByContext(context, attributeSet, index, index12);
    }

    public WebView(@NonNull Context context, @Nullable AttributeSet attributeSet, int index, @Nullable Bundle bundle) {
        this(context, attributeSet, index, 0, bundle);
    }

    public WebView(@NonNull Context context, @Nullable AttributeSet attributeSet, @Nullable Bundle bundle) {
        this(context, attributeSet, 0, bundle);
    }
}
