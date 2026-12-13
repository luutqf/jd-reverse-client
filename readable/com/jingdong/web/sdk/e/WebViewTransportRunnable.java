package com.jingdong.web.sdk.e;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * 逆向注释：`com/jingdong/web/sdk/DeviceInfoSwitch/n.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class WebViewTransportRunnable implements Runnable {

    /* JADX INFO: renamed from: EventSenderBase, reason: collision with root package name */
    public final /* synthetic */ Context contextField6;

    public WebViewTransportRunnable(Context context) {
        this.contextField6 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SharedPreferences.Editor editorEdit = FeatureGroupO.a(this.contextField6).edit();
        editorEdit.clear();
        editorEdit.commit();
    }
}
