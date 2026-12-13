package com.jingdong.web.sdk.g;

import android.os.Build;
import com.jingdong.web.sdk.webkit.WebResourceError;

/**
 * 逆向注释：`com/jingdong/web/sdk/PermissionRequestDelegate/m.java`
 *
 * <WebResourceResponseWrapper2>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <WebResourceResponseWrapper2>公开字段（前 12）：`webResourceErrorField`。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getDescription</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getErrorCode</code></td><td>0</td></tr>
 * </table>
 *
 * <WebResourceResponseWrapper2>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class WebResourceErrorWrapper implements WebResourceError {

    /* JADX INFO: renamed from: VisualStateCallbackDelegate, reason: collision with root package name */
    public final android.webkit.WebResourceError webResourceErrorField;

    public WebResourceErrorWrapper(android.webkit.WebResourceError webResourceError) {
        this.webResourceErrorField = webResourceError;
    }

    @Override // com.jingdong.web.sdk.webkit.WebResourceError
    public final CharSequence getDescription() {
        if (Build.VERSION.SDK_INT >= 23) {
            return this.webResourceErrorField.getDescription();
        }
        return null;
    }

    @Override // com.jingdong.web.sdk.webkit.WebResourceError
    public final int getErrorCode() {
        if (Build.VERSION.SDK_INT >= 23) {
            return this.webResourceErrorField.getErrorCode();
        }
        return -1;
    }
}
