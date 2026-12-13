package com.jingdong.web.sdk.webkit;

import android.content.Context;
import android.os.Build;
import androidx.annotation.Nullable;
import com.jingdong.web.sdk.DongSdkManager;
import com.jingdong.web.sdk.e.JsNativeInvoker;
import com.jingdong.web.sdk.internal.interfaces.IDongWebSettings;

/**
 * 逆向注释：`com/jingdong/web/sdk/webkit/WebSettings.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`CONTAINER_TYPE_HYBRID`、`CONTAINER_TYPE_MINI_APP`、`FORCE_DARK_AUTO`、`FORCE_DARK_OFF`、`FORCE_DARK_ON`、`LOAD_CACHE_ELSE_NETWORK`、`LOAD_CACHE_ONLY`、`LOAD_DEFAULT`、`LOAD_NORMAL`、`LOAD_NO_CACHE`、`MIXED_CONTENT_ALWAYS_ALLOW`、`MIXED_CONTENT_COMPATIBILITY_MODE`。
 *
 * <h3>成员方法（112 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getValue</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getDefaultUserAgent</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>enableSmoothTransition</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getAllowContentAccess</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getAllowFileAccess</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getBlockNetworkImage</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getBlockNetworkLoads</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getBuiltInZoomControls</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getCacheMode</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getContainerType</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getCursiveFontFamily</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getDatabaseEnabled</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>getDatabasePath</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>getDefaultFixedFontSize</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>getDefaultFontSize</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>getDefaultTextEncodingName</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>getDefaultZoom</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>getDisplayZoomControls</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>getDomStorageEnabled</code></td><td>0</td></tr>
 * <tr><td>20</td><td>public</td><td><code>getFantasyFontFamily</code></td><td>0</td></tr>
 * <tr><td>21</td><td>public</td><td><code>getFixedFontFamily</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>getJavaScriptCanOpenWindowsAutomatically</code></td><td>0</td></tr>
 * <tr><td>23</td><td>public</td><td><code>getJavaScriptEnabled</code></td><td>0</td></tr>
 * <tr><td>24</td><td>public</td><td><code>getLayoutAlgorithm</code></td><td>0</td></tr>
 * <tr><td>25</td><td>public</td><td><code>getLightTouchEnabled</code></td><td>0</td></tr>
 * <tr><td>26</td><td>public</td><td><code>getLoadWithOverviewMode</code></td><td>0</td></tr>
 * <tr><td>27</td><td>public</td><td><code>getLoadsImagesAutomatically</code></td><td>0</td></tr>
 * <tr><td>28</td><td>public</td><td><code>getMediaPlaybackRequiresUserGesture</code></td><td>0</td></tr>
 * <tr><td>29</td><td>public</td><td><code>getMinimumFontSize</code></td><td>0</td></tr>
 * <tr><td>30</td><td>public</td><td><code>getMinimumLogicalFontSize</code></td><td>0</td></tr>
 * <tr><td>31</td><td>public</td><td><code>getMixedContentMode</code></td><td>0</td></tr>
 * <tr><td>32</td><td>public</td><td><code>getNavDump</code></td><td>0</td></tr>
 * <tr><td>33</td><td>public</td><td><code>getOffscreenPreRaster</code></td><td>0</td></tr>
 * <tr><td>34</td><td>public</td><td><code>getPageId</code></td><td>0</td></tr>
 * <tr><td>35</td><td>public</td><td><code>getPluginState</code></td><td>0</td></tr>
 * <tr><td>36</td><td>public</td><td><code>getPluginsEnabled</code></td><td>0</td></tr>
 * <tr><td>37</td><td>public</td><td><code>getPluginsPath</code></td><td>0</td></tr>
 * <tr><td>38</td><td>public</td><td><code>getSafeBrowsingEnabled</code></td><td>0</td></tr>
 * <tr><td>39</td><td>public</td><td><code>getSansSerifFontFamily</code></td><td>0</td></tr>
 * <tr><td>40</td><td>public</td><td><code>getSaveFormData</code></td><td>0</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 72 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class WebSettings {
    public static final int CONTAINER_TYPE_HYBRID = 0;
    public static final int CONTAINER_TYPE_MINI_APP = 1;
    public static final int FORCE_DARK_AUTO = 1;
    public static final int FORCE_DARK_OFF = 0;
    public static final int FORCE_DARK_ON = 2;
    public static final int LOAD_CACHE_ELSE_NETWORK = 1;
    public static final int LOAD_CACHE_ONLY = 3;
    public static final int LOAD_DEFAULT = -1;

    @Deprecated
    public static final int LOAD_NORMAL = 0;
    public static final int LOAD_NO_CACHE = 2;
    public static final int MIXED_CONTENT_ALWAYS_ALLOW = 0;
    public static final int MIXED_CONTENT_COMPATIBILITY_MODE = 2;
    public static final int MIXED_CONTENT_NEVER_ALLOW = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IDongWebSettings iDongWebSettingsField;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.webkit.WebSettings webSettingsField;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int intField30 = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String stringField26;

    public enum LayoutAlgorithm {
        NORMAL,
        SINGLE_COLUMN,
        NARROW_COLUMNS,
        TEXT_AUTOSIZING;

        LayoutAlgorithm() {
        }
    }

    public enum PluginState {
        ON,
        ON_DEMAND,
        OFF;

        PluginState() {
        }
    }

    public enum RenderPriority {
        NORMAL,
        HIGH,
        LOW;

        RenderPriority() {
        }
    }

    @Deprecated
    public enum TextSize {
        SMALLEST,
        SMALLER,
        NORMAL,
        LARGER,
        LARGEST
    }

    public enum ZoomDensity {
        FAR(150),
        MEDIUM(100),
        CLOSE(75);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int intField31;

        ZoomDensity(int index) {
            this.intField31 = index;
        }

        public int getValue() {
            return this.intField31;
        }
    }

    public WebSettings(IDongWebSettings iDongWebSettings, android.webkit.WebSettings webSettings) {
        this.iDongWebSettingsField = iDongWebSettings;
        this.webSettingsField = webSettings;
    }

    public static String getDefaultUserAgent(Context context) {
        if (!DongSdkManager.isDongCore()) {
            return android.webkit.WebSettings.getDefaultUserAgent(context);
        }
        m.a();
        return null;
    }

    @Deprecated
    public boolean enableSmoothTransition() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.enableSmoothTransition();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.enableSmoothTransition();
        }
        return false;
    }

    public boolean getAllowContentAccess() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getAllowContentAccess();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getAllowContentAccess();
        }
        return false;
    }

    public boolean getAllowFileAccess() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getAllowFileAccess();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getAllowFileAccess();
        }
        return false;
    }

    public boolean getBlockNetworkImage() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getBlockNetworkImage();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getBlockNetworkImage();
        }
        return false;
    }

    public boolean getBlockNetworkLoads() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getBlockNetworkLoads();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getBlockNetworkLoads();
        }
        return false;
    }

    public boolean getBuiltInZoomControls() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getBuiltInZoomControls();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getBuiltInZoomControls();
        }
        return false;
    }

    public int getCacheMode() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getCacheMode();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getCacheMode();
        }
        return -1;
    }

    public int getContainerType() {
        return this.intField30;
    }

    public String getCursiveFontFamily() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getCursiveFontFamily();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getCursiveFontFamily();
        }
        return null;
    }

    public boolean getDatabaseEnabled() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getDatabaseEnabled();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getDatabaseEnabled();
        }
        return false;
    }

    @Deprecated
    public String getDatabasePath() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getDatabasePath();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getDatabasePath();
        }
        return null;
    }

    public int getDefaultFixedFontSize() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getDefaultFixedFontSize();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getDefaultFixedFontSize();
        }
        return 13;
    }

    public int getDefaultFontSize() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getDefaultFontSize();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getDefaultFontSize();
        }
        return 16;
    }

    public String getDefaultTextEncodingName() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getDefaultTextEncodingName();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getDefaultTextEncodingName();
        }
        return null;
    }

    @Deprecated
    public ZoomDensity getDefaultZoom() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getDefaultZoom();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings == null || webSettings.getDefaultZoom() == null) {
            return null;
        }
        return ZoomDensity.valueOf(this.webSettingsField.getDefaultZoom().name());
    }

    public boolean getDisplayZoomControls() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getDisplayZoomControls();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getDisplayZoomControls();
        }
        return false;
    }

    public boolean getDomStorageEnabled() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getDomStorageEnabled();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getDomStorageEnabled();
        }
        return false;
    }

    public String getFantasyFontFamily() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getFantasyFontFamily();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getFantasyFontFamily();
        }
        return null;
    }

    public String getFixedFontFamily() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getFixedFontFamily();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getFixedFontFamily();
        }
        return null;
    }

    public boolean getJavaScriptCanOpenWindowsAutomatically() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getJavaScriptCanOpenWindowsAutomatically();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getJavaScriptCanOpenWindowsAutomatically();
        }
        return false;
    }

    public boolean getJavaScriptEnabled() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getJavaScriptEnabled();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getJavaScriptEnabled();
        }
        return false;
    }

    public LayoutAlgorithm getLayoutAlgorithm() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getLayoutAlgorithm();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings == null || webSettings.getLayoutAlgorithm() == null) {
            return null;
        }
        return LayoutAlgorithm.valueOf(this.webSettingsField.getLayoutAlgorithm().name());
    }

    @Deprecated
    public boolean getLightTouchEnabled() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getLightTouchEnabled();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getLightTouchEnabled();
        }
        return false;
    }

    public boolean getLoadWithOverviewMode() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getLoadWithOverviewMode();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getLoadWithOverviewMode();
        }
        return false;
    }

    public boolean getLoadsImagesAutomatically() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getLoadsImagesAutomatically();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getLoadsImagesAutomatically();
        }
        return false;
    }

    public boolean getMediaPlaybackRequiresUserGesture() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getMediaPlaybackRequiresUserGesture();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getMediaPlaybackRequiresUserGesture();
        }
        return false;
    }

    public int getMinimumFontSize() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getMinimumFontSize();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getMinimumFontSize();
        }
        return 8;
    }

    public int getMinimumLogicalFontSize() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getMinimumLogicalFontSize();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getMinimumLogicalFontSize();
        }
        return 8;
    }

    public int getMixedContentMode() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getMixedContentMode();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getMixedContentMode();
        }
        return 1;
    }

    @Deprecated
    public boolean getNavDump() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getNavDump();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings == null) {
            return false;
        }
        Object obj = Boolean.FALSE;
        Object objA = m.a(android.webkit.WebSettings.class, webSettings, "getNavDump", new Object[0]);
        if (objA != null) {
            obj = objA;
        }
        return ((Boolean) obj).booleanValue();
    }

    public boolean getOffscreenPreRaster() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getOffscreenPreRaster();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings == null || Build.VERSION.SDK_INT < 23) {
            return false;
        }
        return webSettings.getOffscreenPreRaster();
    }

    public String getPageId() {
        return this.stringField26;
    }

    @Deprecated
    public PluginState getPluginState() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getPluginState();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings == null || webSettings.getPluginState() == null) {
            return null;
        }
        return PluginState.valueOf(this.webSettingsField.getPluginState().name());
    }

    @Deprecated
    public boolean getPluginsEnabled() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getPluginsEnabled();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings == null) {
            return false;
        }
        Object obj = Boolean.FALSE;
        Object objA = m.a(android.webkit.WebSettings.class, webSettings, "getPluginsEnabled", new Object[0]);
        if (objA != null) {
            obj = objA;
        }
        return ((Boolean) obj).booleanValue();
    }

    @Deprecated
    public String getPluginsPath() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getPluginsPath();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return (String) m.a(android.webkit.WebSettings.class, webSettings, "getPluginsPath", new Object[0]);
        }
        return null;
    }

    public boolean getSafeBrowsingEnabled() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getSafeBrowsingEnabled();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings == null || Build.VERSION.SDK_INT < 26) {
            return false;
        }
        return webSettings.getSafeBrowsingEnabled();
    }

    public String getSansSerifFontFamily() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getSansSerifFontFamily();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getSansSerifFontFamily();
        }
        return null;
    }

    @Deprecated
    public boolean getSaveFormData() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getSaveFormData();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getSaveFormData();
        }
        return false;
    }

    @Deprecated
    public boolean getSavePassword() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getSavePassword();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getSavePassword();
        }
        return false;
    }

    public String getSerifFontFamily() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getSerifFontFamily();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getSerifFontFamily();
        }
        return null;
    }

    public String getStandardFontFamily() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getStandardFontFamily();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getStandardFontFamily();
        }
        return null;
    }

    @Deprecated
    public synchronized TextSize getTextSize() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getTextSize();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getTextSize() != null ? TextSize.valueOf(this.webSettingsField.getTextSize().name()) : null;
        }
        return null;
    }

    public int getTextZoom() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getTextZoom();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getTextZoom();
        }
        return 0;
    }

    @Deprecated
    public boolean getUseWebViewBackgroundForOverscrollBackground() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getUseWebViewBackgroundForOverscrollBackground();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings == null) {
            return false;
        }
        Object obj = Boolean.FALSE;
        Object objA = m.a(android.webkit.WebSettings.class, webSettings, "getUseWebViewBackgroundForOverscrollBackground", new Object[0]);
        if (objA != null) {
            obj = objA;
        }
        return ((Boolean) obj).booleanValue();
    }

    public boolean getUseWideViewPort() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getUseWideViewPort();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getUseWideViewPort();
        }
        return false;
    }

    public String getUserAgentString() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.getUserAgentString();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.getUserAgentString();
        }
        return null;
    }

    public boolean isAlgorithmicDarkeningAllowed() {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.isAlgorithmicDarkeningAllowed();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.isAlgorithmicDarkeningAllowed();
        }
        return false;
    }

    public void setAlgorithmicDarkeningAllowed(boolean flag) {
        if (Build.VERSION.SDK_INT >= 33) {
            IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
            if (iDongWebSettings != null) {
                iDongWebSettings.setAlgorithmicDarkeningAllowed(flag);
                return;
            }
            android.webkit.WebSettings webSettings = this.webSettingsField;
            if (webSettings != null) {
                webSettings.setAlgorithmicDarkeningAllowed(flag);
            }
        }
    }

    public void setAllowContentAccess(boolean flag) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setAllowContentAccess(flag);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setAllowContentAccess(flag);
        }
    }

    public void setAllowFileAccess(boolean flag) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setAllowFileAccess(flag);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setAllowFileAccess(flag);
        }
    }

    @Deprecated
    public void setAllowFileAccessFromFileURLs(boolean flag) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setAllowFileAccessFromFileURLs(flag);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setAllowFileAccessFromFileURLs(flag);
        }
    }

    @Deprecated
    public void setAllowUniversalAccessFromFileURLs(boolean flag) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setAllowUniversalAccessFromFileURLs(flag);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setAllowUniversalAccessFromFileURLs(flag);
        }
    }

    @Deprecated
    public void setAppCacheEnabled(boolean flag) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setAppCacheEnabled(flag);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            m.a(android.webkit.WebSettings.class, webSettings, "setAppCacheEnabled", Boolean.valueOf(flag));
        }
    }

    @Deprecated
    public void setAppCacheMaxSize(long value) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setAppCacheMaxSize(value);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            m.a(android.webkit.WebSettings.class, webSettings, "setAppCacheMaxSize", Long.valueOf(value));
        }
    }

    @Deprecated
    public void setAppCachePath(String text) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setAppCachePath(text);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            m.a(android.webkit.WebSettings.class, webSettings, "setAppCachePath", text);
        }
    }

    public void setBlockNetworkImage(boolean flag) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setBlockNetworkImage(flag);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setBlockNetworkImage(flag);
        }
    }

    public void setBlockNetworkLoads(boolean flag) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setBlockNetworkLoads(flag);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setBlockNetworkLoads(flag);
        }
    }

    public void setBuiltInZoomControls(boolean flag) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setBuiltInZoomControls(flag);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setBuiltInZoomControls(flag);
        }
    }

    public void setCacheMode(int index) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setCacheMode(index);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setCacheMode(index);
        }
    }

    public void setContainerType(int index) {
        this.intField30 = index;
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setContainerType(index);
        }
    }

    public void setCursiveFontFamily(String text) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setCursiveFontFamily(text);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setCursiveFontFamily(text);
        }
    }

    public void setDatabaseEnabled(boolean flag) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setDatabaseEnabled(flag);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setDatabaseEnabled(flag);
        }
    }

    @Deprecated
    public void setDatabasePath(String text) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setDatabasePath(text);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setDatabasePath(text);
        }
    }

    public void setDefaultFixedFontSize(int index) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setDefaultFixedFontSize(index);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setDefaultFixedFontSize(index);
        }
    }

    public void setDefaultFontSize(int index) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setDefaultFontSize(index);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setDefaultFontSize(index);
        }
    }

    public void setDefaultTextEncodingName(String text) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setDefaultTextEncodingName(text);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setDefaultTextEncodingName(text);
        }
    }

    @Deprecated
    public void setDefaultZoom(ZoomDensity zoomDensity) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setDefaultZoom(zoomDensity);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setDefaultZoom(zoomDensity != null ? android.webkit.WebSettings.ZoomDensity.valueOf(zoomDensity.name()) : null);
        }
    }

    public void setDisplayZoomControls(boolean flag) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setDisplayZoomControls(flag);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setDisplayZoomControls(flag);
        }
    }

    public void setDomStorageEnabled(boolean flag) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setDomStorageEnabled(flag);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setDomStorageEnabled(flag);
        }
    }

    @Deprecated
    public void setEnableSmoothTransition(boolean flag) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setEnableSmoothTransition(flag);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setEnableSmoothTransition(flag);
        }
    }

    public void setFantasyFontFamily(String text) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setFantasyFontFamily(text);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setFantasyFontFamily(text);
        }
    }

    public void setFixedFontFamily(String text) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setFixedFontFamily(text);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setFixedFontFamily(text);
        }
    }

    public void setForceDark(int index) {
        if (Build.VERSION.SDK_INT >= 29) {
            IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
            if (iDongWebSettings != null) {
                iDongWebSettings.setAlgorithmicDarkeningAllowed(index == 2);
                return;
            }
            android.webkit.WebSettings webSettings = this.webSettingsField;
            if (webSettings != null) {
                webSettings.setForceDark(index);
            }
        }
    }

    public void setForceEnableZoom(boolean flag) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setForceEnableZoom(flag);
        }
    }

    @Deprecated
    public void setGeolocationDatabasePath(String text) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setGeolocationDatabasePath(text);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setGeolocationDatabasePath(text);
        }
    }

    public void setGeolocationEnabled(boolean flag) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setGeolocationEnabled(flag);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setGeolocationEnabled(flag);
        }
    }

    public void setJavaScriptCanOpenWindowsAutomatically(boolean flag) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setJavaScriptCanOpenWindowsAutomatically(flag);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setJavaScriptCanOpenWindowsAutomatically(flag);
        }
    }

    public void setJavaScriptEnabled(boolean flag) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setJavaScriptEnabled(flag);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setJavaScriptEnabled(flag);
        }
    }

    public void setLayoutAlgorithm(LayoutAlgorithm layoutAlgorithm) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setLayoutAlgorithm(layoutAlgorithm);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings == null || layoutAlgorithm == null) {
            return;
        }
        webSettings.setLayoutAlgorithm(android.webkit.WebSettings.LayoutAlgorithm.valueOf(layoutAlgorithm.name()));
    }

    @Deprecated
    public void setLightTouchEnabled(boolean flag) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setLightTouchEnabled(flag);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setLightTouchEnabled(flag);
        }
    }

    public void setLoadWithOverviewMode(boolean flag) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setLoadWithOverviewMode(flag);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setLoadWithOverviewMode(flag);
        }
    }

    public void setLoadsImagesAutomatically(boolean flag) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setLoadsImagesAutomatically(flag);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setLoadsImagesAutomatically(flag);
        }
    }

    public void setMediaPlaybackRequiresUserGesture(boolean flag) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setMediaPlaybackRequiresUserGesture(flag);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setMediaPlaybackRequiresUserGesture(flag);
        }
    }

    public void setMinimumFontSize(int index) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setMinimumFontSize(index);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setMinimumFontSize(index);
        }
    }

    public void setMinimumLogicalFontSize(int index) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setMinimumLogicalFontSize(index);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setMinimumLogicalFontSize(index);
        }
    }

    public void setMixedContentMode(int index) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setMixedContentMode(index);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setMixedContentMode(index);
        }
    }

    @Deprecated
    public void setNavDump(boolean flag) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setNavDump(flag);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            m.a(android.webkit.WebSettings.class, webSettings, "setNavDump", Boolean.valueOf(flag));
        }
    }

    public void setNeedInitialFocus(boolean flag) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setNeedInitialFocus(flag);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setNeedInitialFocus(flag);
        }
    }

    public void setOffscreenPreRaster(boolean flag) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setOffscreenPreRaster(flag);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings == null || Build.VERSION.SDK_INT < 23) {
            return;
        }
        webSettings.setOffscreenPreRaster(flag);
    }

    public void setPageId(String text) {
        this.stringField26 = text;
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setPageId(text);
        }
    }

    @Deprecated
    public void setPluginState(PluginState pluginState) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setPluginState(pluginState);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setPluginState(pluginState != null ? android.webkit.WebSettings.PluginState.valueOf(pluginState.name()) : null);
        }
    }

    @Deprecated
    public void setPluginsEnabled(boolean flag) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setPluginsEnabled(flag);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            m.a(android.webkit.WebSettings.class, webSettings, "setPluginsEnabled", Boolean.valueOf(flag));
        }
    }

    @Deprecated
    public void setPluginsPath(String text) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setPluginsPath(text);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            m.a(android.webkit.WebSettings.class, webSettings, "setPluginsPath", text);
        }
    }

    @Deprecated
    public void setRenderPriority(RenderPriority renderPriority) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setRenderPriority(renderPriority);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setRenderPriority(renderPriority != null ? android.webkit.WebSettings.RenderPriority.valueOf(renderPriority.name()) : null);
        }
    }

    public void setSafeBrowsingEnabled(boolean flag) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setSafeBrowsingEnabled(flag);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            m.a(android.webkit.WebSettings.class, webSettings, "setSafeBrowsingEnabled", Boolean.valueOf(flag));
        }
    }

    public void setSansSerifFontFamily(String text) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setSansSerifFontFamily(text);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setSansSerifFontFamily(text);
        }
    }

    @Deprecated
    public void setSaveFormData(boolean flag) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setSaveFormData(flag);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setSaveFormData(flag);
        }
    }

    @Deprecated
    public void setSavePassword(boolean flag) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setSavePassword(flag);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setSavePassword(flag);
        }
    }

    public void setSerifFontFamily(String text) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setSerifFontFamily(text);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setSerifFontFamily(text);
        }
    }

    public void setStandardFontFamily(String text) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setStandardFontFamily(text);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setStandardFontFamily(text);
        }
    }

    public void setSupportMultipleWindows(boolean flag) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setSupportMultipleWindows(flag);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setSupportMultipleWindows(flag);
        }
    }

    public void setSupportZoom(boolean flag) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setSupportZoom(flag);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setSupportZoom(flag);
        }
    }

    @Deprecated
    public synchronized void setTextSize(TextSize textSize) {
        try {
            IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
            if (iDongWebSettings != null) {
                iDongWebSettings.setTextSize(textSize);
            } else {
                android.webkit.WebSettings webSettings = this.webSettingsField;
                if (webSettings != null) {
                    webSettings.setTextSize(textSize != null ? android.webkit.WebSettings.TextSize.valueOf(textSize.name()) : null);
                }
            }
        } catch (Throwable error2) {
            throw error2;
        }
    }

    public void setTextZoom(int index) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setTextZoom(index);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setTextZoom(index);
        }
    }

    @Deprecated
    public void setUseWebViewBackgroundForOverscrollBackground(boolean flag) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setUseWebViewBackgroundForOverscrollBackground(flag);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            m.a(android.webkit.WebSettings.class, webSettings, "setUseWebViewBackgroundForOverscrollBackground", Boolean.valueOf(flag));
        }
    }

    public void setUseWideViewPort(boolean flag) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setUseWideViewPort(flag);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setUseWideViewPort(flag);
        }
    }

    public void setUserAgentString(@Nullable String text) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.setUserAgentString(text);
            return;
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            webSettings.setUserAgentString(text);
        }
    }

    public boolean supportMultipleWindows() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.supportMultipleWindows();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.supportMultipleWindows();
        }
        return false;
    }

    public boolean supportZoom() {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            return iDongWebSettings.supportZoom();
        }
        android.webkit.WebSettings webSettings = this.webSettingsField;
        if (webSettings != null) {
            return webSettings.supportZoom();
        }
        return false;
    }

    public void trackExtraFields(String text, String text2) {
        IDongWebSettings iDongWebSettings = this.iDongWebSettingsField;
        if (iDongWebSettings != null) {
            iDongWebSettings.trackExtraFields(text, text2);
        }
    }
}
