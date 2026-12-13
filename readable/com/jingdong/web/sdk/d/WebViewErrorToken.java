package com.jingdong.web.sdk.d;



/**
 * 逆向注释：`com/jingdong/web/sdk/UuidProvider/a.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`stringField19`、`stringField20`、`stringField21`。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>toString</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class WebViewErrorToken {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String stringField19 = "WebViewDataError";

    /* JADX INFO: renamed from: WebSdkMarkerImpl, reason: collision with root package name */
    public final String stringField20;

    /* JADX INFO: renamed from: WebSdkMarker, reason: collision with root package name */
    public final String stringField21;

    public WebViewErrorToken(String text, String text2) {
        this.stringField20 = text;
        this.stringField21 = text2;
    }

    public final String toString() {
        return "error report item: " + this.stringField19;
    }
}
