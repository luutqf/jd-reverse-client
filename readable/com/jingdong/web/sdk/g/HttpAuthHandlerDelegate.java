package com.jingdong.web.sdk.g;

import com.jingdong.web.sdk.webkit.HttpAuthHandler;

/**
 * 逆向注释：`com/jingdong/web/sdk/PermissionRequestDelegate/j.java`
 *
 * <WebResourceResponseWrapper2>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>cancel</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>proceed</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>useHttpAuthUsernamePassword</code></td><td>0</td></tr>
 * </table>
 *
 * <WebResourceResponseWrapper2>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class HttpAuthHandlerDelegate implements HttpAuthHandler {

    /* JADX INFO: renamed from: VisualStateCallbackDelegate, reason: collision with root package name */
    public final /* synthetic */ android.webkit.HttpAuthHandler httpAuthHandlerField;

    public HttpAuthHandlerDelegate(android.webkit.HttpAuthHandler httpAuthHandler) {
        this.httpAuthHandlerField = httpAuthHandler;
    }

    @Override // com.jingdong.web.sdk.webkit.HttpAuthHandler
    public final void cancel() {
        this.httpAuthHandlerField.cancel();
    }

    @Override // com.jingdong.web.sdk.webkit.HttpAuthHandler
    public final void proceed(String text, String text2) {
        this.httpAuthHandlerField.proceed(text, text2);
    }

    @Override // com.jingdong.web.sdk.webkit.HttpAuthHandler
    public final boolean useHttpAuthUsernamePassword() {
        return this.httpAuthHandlerField.useHttpAuthUsernamePassword();
    }
}
