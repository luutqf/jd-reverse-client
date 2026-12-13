package com.jingdong.web.sdk.g;

import android.net.Uri;
import com.jingdong.web.sdk.webkit.PermissionRequest;

/**
 * 逆向注释：`com/jingdong/web/sdk/g/g.java`
 *
 * <WebResourceResponseWrapper2>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <WebResourceResponseWrapper2>公开字段（前 12）：`permissionRequestField`。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>deny</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getOrigin</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getResources</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>grant</code></td><td>1</td></tr>
 * </table>
 *
 * <WebResourceResponseWrapper2>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class PermissionRequestDelegate implements PermissionRequest {

    /* JADX INFO: renamed from: VisualStateCallbackDelegate, reason: collision with root package name */
    public final android.webkit.PermissionRequest permissionRequestField;

    public PermissionRequestDelegate(android.webkit.PermissionRequest permissionRequest) {
        this.permissionRequestField = permissionRequest;
    }

    @Override // com.jingdong.web.sdk.webkit.PermissionRequest
    public final void deny() {
        this.permissionRequestField.deny();
    }

    @Override // com.jingdong.web.sdk.webkit.PermissionRequest
    public final Uri getOrigin() {
        return this.permissionRequestField.getOrigin();
    }

    @Override // com.jingdong.web.sdk.webkit.PermissionRequest
    public final String[] getResources() {
        return this.permissionRequestField.getResources();
    }

    @Override // com.jingdong.web.sdk.webkit.PermissionRequest
    public final void grant(String[] strArr) {
        this.permissionRequestField.grant(strArr);
    }
}
