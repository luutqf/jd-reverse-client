package com.jingdong.web.sdk.c;

import android.content.Context;
import android.text.TextUtils;
import com.jingdong.pdj.libcore.utils.HourlyGoAddressHelper;
import com.jingdong.web.sdk.e.FeatureGroupO;
import com.jingdong.web.sdk.utils.XLog;
import java.util.HashMap;
import java.util.Locale;

/**
 * 逆向注释：`com/jingdong/web/sdk/WebViewTransportRunnable/b.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`longField7`、`longField8`、`intField26`、`longField9`、`longField10`、`intField27`、`contextField3`。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>WebSdkInitializer</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class WebSdkCounter {

    /* JADX INFO: renamed from: WebSdkInitializer, reason: collision with root package name */
    public long longField7;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long longField8;

    /* JADX INFO: renamed from: WebViewTransportRunnable, reason: collision with root package name */
    public int intField26 = -1;

    /* JADX INFO: renamed from: WebViewTransportRunnable2, reason: collision with root package name */
    public long longField9 = -1;

    /* JADX INFO: renamed from: WebSdkEnvironment, reason: collision with root package name */
    public long longField10 = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int intField27;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Context contextField3;

    public final void WebSdkInitializer(String text2, String text22, String text3, String text4) {
        if (!"initDongCheckEx".equals(text2) && !"dongConfigEx".equals(text2)) {
            Context context = this.contextField3;
            if (TextUtils.isEmpty(o.a(context) != null ? o.a(context).getString("dongCoreConfig", null) : null)) {
                XLog.getEByString2("DongCoreLoadReporter", "Do not report core error data when downgrading");
                return;
            }
        }
        try {
            HashMap map = new HashMap();
            map.put("function", text2);
            if (!TextUtils.isEmpty(text22)) {
                map.put("exception", text22);
            }
            if (!TextUtils.isEmpty(text4)) {
                map.put("errMsg", text4);
            }
            if (!TextUtils.isEmpty(text3)) {
                map.put("reserved1", text3);
            }
            if (!TextUtils.isEmpty("")) {
                map.put("pageId", "");
            }
            map.put("occurTime", "" + String.format(Locale.US, "%.6f", Double.valueOf((System.currentTimeMillis() + HourlyGoAddressHelper.ADDRESS_INVALID) / 1000.0d)));
            WebSdkEnvironment.b(map);
        } catch (Throwable error2) {
            error2.printStackTrace();
        }
    }
}
