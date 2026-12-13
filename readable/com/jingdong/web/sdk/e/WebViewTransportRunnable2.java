package com.jingdong.web.sdk.e;

import android.content.Context;
import android.text.TextUtils;
import com.jingdong.web.sdk.DongSdkManager;
import com.jingdong.web.sdk.utils.XLog;
import java.io.File;

/**
 * 逆向注释：`com/jingdong/web/sdk/DeviceInfoSwitch/j.java`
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
public final class WebViewTransportRunnable2 implements Runnable {

    /* JADX INFO: renamed from: EventSenderBase, reason: collision with root package name */
    public final /* synthetic */ Context contextField5;

    /* JADX INFO: renamed from: BusinessEventSender, reason: collision with root package name */
    public final /* synthetic */ boolean booleanField22;

    public WebViewTransportRunnable2(Context context, boolean flag) {
        this.contextField5 = context;
        this.booleanField22 = flag;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String absolutePath = this.contextField5.getDir("extracted_dongCore", 0).getAbsolutePath();
        if (!TextUtils.isEmpty(absolutePath)) {
            File file = new File(absolutePath);
            XLog.getIByString2("FileUtil", "clear all Dong core extraced files");
            if (file.exists()) {
                FeatureGroupBase.a(file);
            }
        }
        if (!this.booleanField22) {
            FeatureGroupBase.a(this.contextField5);
            return;
        }
        Context context = this.contextField5;
        if (context == null || context.getFilesDir() == null || TextUtils.isEmpty(context.getFilesDir().getAbsolutePath())) {
            XLog.getIByString2("FileUtil", "Dong core apks folder is null");
            return;
        }
        File file2 = new File(context.getFilesDir().getAbsolutePath());
        XLog.getIByString2("FileUtil", "clear all Dong core apks download by custom downloader");
        File[] fileArrListFiles = file2.listFiles();
        if (fileArrListFiles != null) {
            for (File file3 : fileArrListFiles) {
                String name = file3.getName();
                if (!TextUtils.isEmpty(name) && name.contains("DongCore") && !name.contains(String.valueOf(DongSdkManager.getDongSdkVersion()))) {
                    XLog.getIByString2("FileUtil", "clear all Dong core apks download name space name:".concat(name));
                    FeatureGroupBase.a(file3);
                }
            }
        }
    }
}
