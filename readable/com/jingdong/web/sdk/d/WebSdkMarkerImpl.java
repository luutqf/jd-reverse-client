package com.jingdong.web.sdk.d;

import com.jingdong.web.sdk.utils.XLog;

/**
 * 逆向注释：`com/jingdong/web/sdk/UuidProvider/b.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`webViewErrorTokenField`。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>WebViewErrorToken</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>toString</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class WebSdkMarkerImpl implements WebSdkMarker {

    /* JADX INFO: renamed from: WebViewErrorToken, reason: collision with root package name */
    public WebViewErrorToken webViewErrorTokenField;

    public final void WebViewErrorToken() {
        XLog.getIByString2("ErrorPendingOperation", "pending operation run: " + this);
        WebViewErrorToken aVar = this.webViewErrorTokenField;
        if (aVar != null) {
            com.jingdong.web.sdk.c.WebSdkInitializer.webSdkCounterField.a(aVar.stringField19, aVar.stringField20, "", aVar.stringField21);
        }
    }

    public final String toString() {
        return "ErrorPendingOperation: " + this.webViewErrorTokenField;
    }
}
