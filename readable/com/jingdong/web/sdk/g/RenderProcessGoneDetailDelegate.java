package com.jingdong.web.sdk.g;

import android.os.Build;
import com.jingdong.web.sdk.webkit.RenderProcessGoneDetail;

/**
 * 逆向注释：`com/jingdong/web/sdk/PermissionRequestDelegate/k.java`
 *
 * <WebResourceResponseWrapper2>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>didCrash</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>rendererPriorityAtExit</code></td><td>0</td></tr>
 * </table>
 *
 * <WebResourceResponseWrapper2>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class RenderProcessGoneDetailDelegate implements RenderProcessGoneDetail {

    /* JADX INFO: renamed from: VisualStateCallbackDelegate, reason: collision with root package name */
    public final /* synthetic */ android.webkit.RenderProcessGoneDetail renderProcessGoneDetailField;

    public RenderProcessGoneDetailDelegate(android.webkit.RenderProcessGoneDetail renderProcessGoneDetail) {
        this.renderProcessGoneDetailField = renderProcessGoneDetail;
    }

    @Override // com.jingdong.web.sdk.webkit.RenderProcessGoneDetail
    public final boolean didCrash() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.renderProcessGoneDetailField.didCrash();
        }
        return false;
    }

    @Override // com.jingdong.web.sdk.webkit.RenderProcessGoneDetail
    public final int rendererPriorityAtExit() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.renderProcessGoneDetailField.rendererPriorityAtExit();
        }
        return 0;
    }
}
