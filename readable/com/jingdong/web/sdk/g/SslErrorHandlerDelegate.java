package com.jingdong.web.sdk.g;

import com.jingdong.web.sdk.webkit.SslErrorHandler;

/**
 * 逆向注释：`com/jingdong/web/sdk/PermissionRequestDelegate/l.java`
 *
 * <WebResourceResponseWrapper2>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <WebResourceResponseWrapper2>公开字段（前 12）：`sslErrorHandlerField`。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>cancel</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>proceed</code></td><td>0</td></tr>
 * </table>
 *
 * <WebResourceResponseWrapper2>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class SslErrorHandlerDelegate implements SslErrorHandler {

    /* JADX INFO: renamed from: VisualStateCallbackDelegate, reason: collision with root package name */
    public final android.webkit.SslErrorHandler sslErrorHandlerField;

    public SslErrorHandlerDelegate(android.webkit.SslErrorHandler sslErrorHandler) {
        this.sslErrorHandlerField = sslErrorHandler;
    }

    @Override // com.jingdong.web.sdk.webkit.SslErrorHandler
    public final void cancel() {
        this.sslErrorHandlerField.cancel();
    }

    @Override // com.jingdong.web.sdk.webkit.SslErrorHandler
    public final void proceed() {
        this.sslErrorHandlerField.proceed();
    }
}
