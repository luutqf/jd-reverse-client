package com.jingdong.web.sdk.g;

import com.jingdong.web.sdk.webkit.ConsoleMessage;

/**
 * 逆向注释：`com/jingdong/web/sdk/PermissionRequestDelegate/d.java`
 *
 * <WebResourceResponseWrapper2>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <WebResourceResponseWrapper2>公开字段（前 12）：`consoleMessageField`、`messageLevelField`。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>lineNumber</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>message</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>messageLevel</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>sourceId</code></td><td>0</td></tr>
 * </table>
 *
 * <WebResourceResponseWrapper2>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class ConsoleMessageDelegate implements ConsoleMessage {

    /* JADX INFO: renamed from: VisualStateCallbackDelegate, reason: collision with root package name */
    public final android.webkit.ConsoleMessage consoleMessageField;

    /* JADX INFO: renamed from: WebViewTransportRunnable, reason: collision with root package name */
    public final ConsoleMessage.MessageLevel messageLevelField;

    public ConsoleMessageDelegate(android.webkit.ConsoleMessage consoleMessage) {
        this.consoleMessageField = consoleMessage;
        if (consoleMessage.messageLevel() != null) {
            this.messageLevelField = ConsoleMessage.MessageLevel.valueOf(consoleMessage.messageLevel().name());
        }
    }

    @Override // com.jingdong.web.sdk.webkit.ConsoleMessage
    public final int lineNumber() {
        return this.consoleMessageField.lineNumber();
    }

    @Override // com.jingdong.web.sdk.webkit.ConsoleMessage
    public final String message() {
        return this.consoleMessageField.message();
    }

    @Override // com.jingdong.web.sdk.webkit.ConsoleMessage
    public final ConsoleMessage.MessageLevel messageLevel() {
        return this.messageLevelField;
    }

    @Override // com.jingdong.web.sdk.webkit.ConsoleMessage
    public final String sourceId() {
        return this.consoleMessageField.sourceId();
    }
}
