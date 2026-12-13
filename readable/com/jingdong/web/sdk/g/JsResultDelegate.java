package com.jingdong.web.sdk.g;

import com.jingdong.web.sdk.webkit.JsResult;

/**
 * 逆向注释：`com/jingdong/web/sdk/PermissionRequestDelegate/f.java`
 *
 * <WebResourceResponseWrapper2>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <WebResourceResponseWrapper2>公开字段（前 12）：`jsResultField`。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>cancel</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>confirm</code></td><td>0</td></tr>
 * </table>
 *
 * <WebResourceResponseWrapper2>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JsResultDelegate implements JsResult {

    /* JADX INFO: renamed from: VisualStateCallbackDelegate, reason: collision with root package name */
    public final android.webkit.JsResult jsResultField;

    public JsResultDelegate(android.webkit.JsResult jsResult) {
        this.jsResultField = jsResult;
    }

    @Override // com.jingdong.web.sdk.webkit.JsResult
    public final void cancel() {
        this.jsResultField.cancel();
    }

    @Override // com.jingdong.web.sdk.webkit.JsResult
    public final void confirm() {
        this.jsResultField.confirm();
    }
}
