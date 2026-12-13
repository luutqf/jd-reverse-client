package com.jingdong.web.sdk.external.interfaces;

import com.jingdong.web.sdk.webkit.ValueCallback;

/**
 * 逆向注释：`com/jingdong/web/sdk/external/interfaces/IDongWebViewExtension.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`PERFORMANCE_TIMINGS_TYPE_PAGE_LOAD`、`PERFORMANCE_TIMINGS_TYPE_STARTUP`。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface IDongWebViewExtension {
    public static final int PERFORMANCE_TIMINGS_TYPE_PAGE_LOAD = 2;
    public static final int PERFORMANCE_TIMINGS_TYPE_STARTUP = 1;

    void getFullPerformanceTimingStatistics(int index, ValueCallback<String> valueCallback);

    boolean registerEmbeddedWidget(String[] strArr, IDongPluginCreator iDongPluginCreator);

    void setRouteStartTimestamp(long value);
}
