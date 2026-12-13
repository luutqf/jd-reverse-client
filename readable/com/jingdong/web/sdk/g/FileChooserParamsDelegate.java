package com.jingdong.web.sdk.g;

import android.content.Intent;
import com.jingdong.web.sdk.webkit.WebChromeClient;

/**
 * 逆向注释：`com/jingdong/web/sdk/PermissionRequestDelegate/c.java`
 *
 * <WebResourceResponseWrapper2>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（6 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>createIntent</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getAcceptTypes</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getFilenameHint</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getMode</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getTitle</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>isCaptureEnabled</code></td><td>0</td></tr>
 * </table>
 *
 * <WebResourceResponseWrapper2>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class FileChooserParamsDelegate extends WebChromeClient.FileChooserParams {

    /* JADX INFO: renamed from: VisualStateCallbackDelegate, reason: collision with root package name */
    public final /* synthetic */ android.webkit.WebChromeClient.FileChooserParams fileChooserParamsField;

    public FileChooserParamsDelegate(android.webkit.WebChromeClient.FileChooserParams fileChooserParams) {
        this.fileChooserParamsField = fileChooserParams;
    }

    @Override // com.jingdong.web.sdk.webkit.WebChromeClient.FileChooserParams
    public final Intent createIntent() {
        return this.fileChooserParamsField.createIntent();
    }

    @Override // com.jingdong.web.sdk.webkit.WebChromeClient.FileChooserParams
    public final String[] getAcceptTypes() {
        return this.fileChooserParamsField.getAcceptTypes();
    }

    @Override // com.jingdong.web.sdk.webkit.WebChromeClient.FileChooserParams
    public final String getFilenameHint() {
        return this.fileChooserParamsField.getFilenameHint();
    }

    @Override // com.jingdong.web.sdk.webkit.WebChromeClient.FileChooserParams
    public final int getMode() {
        return this.fileChooserParamsField.getMode();
    }

    @Override // com.jingdong.web.sdk.webkit.WebChromeClient.FileChooserParams
    public final CharSequence getTitle() {
        return this.fileChooserParamsField.getTitle();
    }

    @Override // com.jingdong.web.sdk.webkit.WebChromeClient.FileChooserParams
    public final boolean isCaptureEnabled() {
        return this.fileChooserParamsField.isCaptureEnabled();
    }
}
