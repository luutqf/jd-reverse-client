package com.jingdong.web.sdk.g;

import android.webkit.WebView;

/**
 * 逆向注释：`com/jingdong/web/sdk/PermissionRequestDelegate/a.java`
 *
 * <WebResourceResponseWrapper2>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <WebResourceResponseWrapper2>公开字段（前 12）：`visualStateCallbackField`。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>onComplete</code></td><td>1</td></tr>
 * </table>
 *
 * <WebResourceResponseWrapper2>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class VisualStateCallbackDelegate extends WebView.VisualStateCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.jingdong.web.sdk.webkit.WebView.VisualStateCallback visualStateCallbackField;

    public VisualStateCallbackDelegate(com.jingdong.web.sdk.webkit.WebView.VisualStateCallback visualStateCallback) {
        this.visualStateCallbackField = visualStateCallback;
    }

    @Override // android.webkit.WebView.VisualStateCallback
    public final void onComplete(long value) {
        com.jingdong.web.sdk.webkit.WebView.VisualStateCallback visualStateCallback = this.visualStateCallbackField;
        if (visualStateCallback != null) {
            visualStateCallback.onComplete(value);
        }
    }
}
