package com.jingdong.web.sdk.b;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import cn.com.union.fido.common.MIMEType;
import com.jingdong.web.sdk.DongSdkManager;
import com.jingdong.web.sdk.utils.XLog;
import com.jingdong.web.sdk.webkit.WebView;
import java.util.Locale;

/**
 * 逆向注释：`com/jingdong/web/sdk/JdGuardDeviceInfoManager/j.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`webViewField`、`contextField2`。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>CodecUtils</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>CodecUtils</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>CodecUtils</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class DeviceInfoTask {

    /* JADX INFO: renamed from: CodecUtils, reason: collision with root package name */
    public WebView webViewField;

    /* JADX INFO: renamed from: JdGuardDeviceInfoManager, reason: collision with root package name */
    public Context contextField2;

    public final void CodecUtils() {
        if (this.webViewField == null) {
            if (this.contextField2 == null) {
                XLog.getEByString2("DongPreloader", "ensurePreloader failed due to context is null");
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            WebView webView = new WebView(this.contextField2);
            this.webViewField = webView;
            XLog.getIByString2("DongPreloader", String.format(Locale.US, "dong preloader created successfully, type: %s, time cost: %BroadcastReceiverDelegate ms", webView.isDongCore() ? "dong kernel" : "sys kernel", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
        }
    }

    public final void CodecUtils(final String text2, final String[] strArr) {
        if (!DongSdkManager.getDongSettings().checkFlag(256)) {
            XLog.getIByString2("DongPreloader", "skip preloading font face due to policy settings");
        } else {
            if (TextUtils.isEmpty(text2) || strArr == null || strArr.length == 0) {
                return;
            }
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            com.jingdong.web.sdk.e.DeviceDynamicInfoSender.field48140.b(new Runnable() { // from class: oh0.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.field64339.a(strArr, text2, jElapsedRealtime);
                }
            });
        }
    }

    public final void CodecUtils(String[] strArr, String text2, long value) {
        WebView webView = this.webViewField;
        if (webView == null) {
            CodecUtils();
        } else if (webView.isDongCore() != DongSdkManager.isDongCore()) {
            WebView webView2 = this.webViewField;
            if (webView2 != null) {
                webView2.destroy();
                this.webViewField = null;
            }
            CodecUtils();
        }
        if (this.webViewField == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("<html><head><style>");
        int index = 0;
        int index12 = 0;
        while (index12 < strArr.length) {
            sb2.append("@font-face {font-family: JD");
            int index13 = index12 + 1;
            sb2.append(index13);
            sb2.append(";src: url(");
            sb2.append(strArr[index12]);
            sb2.append(");}.s");
            sb2.append(index13);
            sb2.append(" {font-family: JD");
            sb2.append(index13);
            sb2.append(";}");
            index12 = index13;
        }
        String text22 = "</style></head><body>";
        while (true) {
            sb2.append(text22);
            if (index >= strArr.length) {
                sb2.append("</body></html>");
                this.webViewField.loadDataWithBaseURL(text2, sb2.toString(), MIMEType.MIME_TYPE_HTML, "UTF-8", null);
                XLog.getIByString2("DongPreloader", "font face preloaded successfully, cost: " + (SystemClock.elapsedRealtime() - value) + "ms");
                return;
            }
            sb2.append("<span class='s");
            index++;
            sb2.append(index);
            text22 = "'></span>";
        }
    }
}
