package com.jingdong.web.sdk.b;

import android.content.Intent;

/**
 * 逆向注释：`com/jingdong/web/sdk/JdGuardDeviceInfoManager/c.java`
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

    /* JADX INFO: renamed from: CodecUtils, reason: collision with root package name */
    public final /* synthetic */ Intent intentField;

    public WebViewTransportRunnable(Intent intent) {
        this.intentField = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ProcessUtils.getPackageName(this.intentField.getStringExtra("extra_key_dong_child_process_crash_data"));
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }
}
