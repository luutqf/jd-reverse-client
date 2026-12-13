package com.jingdong.web.sdk.internal.interfaces;

import com.jingdong.web.sdk.webkit.WebSettings;

/**
 * 逆向注释：`com/jingdong/web/sdk/internal/interfaces/IDongWebSettings.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface IDongWebSettings {
    boolean enableSmoothTransition();

    boolean getAllowContentAccess();

    boolean getAllowFileAccess();

    boolean getBlockNetworkImage();

    boolean getBlockNetworkLoads();

    boolean getBuiltInZoomControls();

    int getCacheMode();

    int getContainerType();

    String getCursiveFontFamily();

    boolean getDatabaseEnabled();

    String getDatabasePath();

    int getDefaultFixedFontSize();

    int getDefaultFontSize();

    String getDefaultTextEncodingName();

    WebSettings.ZoomDensity getDefaultZoom();

    boolean getDisplayZoomControls();

    boolean getDomStorageEnabled();

    String getFantasyFontFamily();

    String getFixedFontFamily();

    boolean getJavaScriptCanOpenWindowsAutomatically();

    boolean getJavaScriptEnabled();

    WebSettings.LayoutAlgorithm getLayoutAlgorithm();

    boolean getLightTouchEnabled();

    boolean getLoadWithOverviewMode();

    boolean getLoadsImagesAutomatically();

    boolean getMediaPlaybackRequiresUserGesture();

    int getMinimumFontSize();

    int getMinimumLogicalFontSize();

    int getMixedContentMode();

    boolean getNavDump();

    boolean getOffscreenPreRaster();

    String getPageId();

    WebSettings.PluginState getPluginState();

    boolean getPluginsEnabled();

    String getPluginsPath();

    boolean getSafeBrowsingEnabled();

    String getSansSerifFontFamily();

    boolean getSaveFormData();

    boolean getSavePassword();

    String getSerifFontFamily();

    String getStandardFontFamily();

    WebSettings.TextSize getTextSize();

    int getTextZoom();

    boolean getUseWebViewBackgroundForOverscrollBackground();

    boolean getUseWideViewPort();

    String getUserAgentString();

    boolean isAlgorithmicDarkeningAllowed();

    void setAlgorithmicDarkeningAllowed(boolean flag);

    void setAllowContentAccess(boolean flag);

    void setAllowFileAccess(boolean flag);

    void setAllowFileAccessFromFileURLs(boolean flag);

    void setAllowUniversalAccessFromFileURLs(boolean flag);

    void setAppCacheEnabled(boolean flag);

    void setAppCacheMaxSize(long value);

    void setAppCachePath(String text);

    void setBlockNetworkImage(boolean flag);

    void setBlockNetworkLoads(boolean flag);

    void setBuiltInZoomControls(boolean flag);

    void setCacheMode(int index);

    void setContainerType(int index);

    void setCursiveFontFamily(String text);

    void setDatabaseEnabled(boolean flag);

    void setDatabasePath(String text);

    void setDefaultFixedFontSize(int index);

    void setDefaultFontSize(int index);

    void setDefaultTextEncodingName(String text);

    void setDefaultZoom(WebSettings.ZoomDensity zoomDensity);

    void setDisplayZoomControls(boolean flag);

    void setDomStorageEnabled(boolean flag);

    void setEnableSmoothTransition(boolean flag);

    void setFantasyFontFamily(String text);

    void setFixedFontFamily(String text);

    void setForceDark(int index);

    void setForceEnableZoom(boolean flag);

    void setGeolocationDatabasePath(String text);

    void setGeolocationEnabled(boolean flag);

    void setJavaScriptCanOpenWindowsAutomatically(boolean flag);

    void setJavaScriptEnabled(boolean flag);

    void setLayoutAlgorithm(WebSettings.LayoutAlgorithm layoutAlgorithm);

    void setLightTouchEnabled(boolean flag);

    void setLoadWithOverviewMode(boolean flag);

    void setLoadsImagesAutomatically(boolean flag);

    void setMediaPlaybackRequiresUserGesture(boolean flag);

    void setMinimumFontSize(int index);

    void setMinimumLogicalFontSize(int index);

    void setMixedContentMode(int index);

    void setNavDump(boolean flag);

    void setNeedInitialFocus(boolean flag);

    void setOffscreenPreRaster(boolean flag);

    void setPageId(String text);

    void setPluginState(WebSettings.PluginState pluginState);

    void setPluginsEnabled(boolean flag);

    void setPluginsPath(String text);

    void setRenderPriority(WebSettings.RenderPriority renderPriority);

    void setSafeBrowsingEnabled(boolean flag);

    void setSansSerifFontFamily(String text);

    void setSaveFormData(boolean flag);

    void setSavePassword(boolean flag);

    void setSerifFontFamily(String text);

    void setStandardFontFamily(String text);

    void setSupportMultipleWindows(boolean flag);

    void setSupportZoom(boolean flag);

    void setTextSize(WebSettings.TextSize textSize);

    void setTextZoom(int index);

    void setUseWebViewBackgroundForOverscrollBackground(boolean flag);

    void setUseWideViewPort(boolean flag);

    void setUserAgentString(String text);

    boolean supportMultipleWindows();

    boolean supportZoom();

    void trackExtraFields(String text, String text2);
}
