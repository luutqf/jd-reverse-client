package com.jingdong.web.sdk.g;

import android.webkit.JsResult;
import com.jingdong.web.sdk.webkit.JsPromptResult;

/**
 * 逆向注释：`com/jingdong/web/sdk/PermissionRequestDelegate/e.java`
 *
 * <WebResourceResponseWrapper2>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>confirm</code></td><td>1</td></tr>
 * </table>
 *
 * <WebResourceResponseWrapper2>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class JsPromptResultDelegate extends JsResultDelegate implements JsPromptResult {
    public JsPromptResultDelegate(JsResult jsResult) {
        super(jsResult);
    }

    @Override // com.jingdong.web.sdk.webkit.JsPromptResult
    public final void confirm(String text) {
        JsResult jsResult = this.jsResultField;
        if (jsResult instanceof android.webkit.JsPromptResult) {
            ((android.webkit.JsPromptResult) jsResult).confirm(text);
        }
    }
}
