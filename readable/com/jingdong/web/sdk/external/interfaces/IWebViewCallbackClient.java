package com.jingdong.web.sdk.external.interfaces;

import android.view.MotionEvent;
import android.view.View;

/**
 * 逆向注释：`com/jingdong/web/sdk/external/interfaces/IWebViewCallbackClient.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface IWebViewCallbackClient {
    void computeScroll(View view);

    boolean dispatchTouchEvent(MotionEvent motionEvent, View view);

    void invalidate();

    boolean onInterceptTouchEvent(MotionEvent motionEvent, View view);

    void onOverScrolled(int index, int index12, boolean flag, boolean flag12, View view);

    void onScrollChanged(int index, int index12, int index13, int index14, View view);

    boolean onTouchEvent(MotionEvent motionEvent, View view);

    boolean overScrollBy(int index, int index12, int index13, int index14, int index15, int index16, int index17, int index18, boolean flag, View view);
}
