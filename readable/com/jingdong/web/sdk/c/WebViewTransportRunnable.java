package com.jingdong.web.sdk.c;

import android.text.TextUtils;
import com.jingdong.web.sdk.DongSdkManager;
import com.jingdong.web.sdk.adapter.DongCoreReportAdapter;
import com.jingdong.web.sdk.adapter.IDongAdapter;
import com.jingdong.web.sdk.utils.XLog;
import java.util.HashMap;

/**
 * 逆向注释：`com/jingdong/web/sdk/c/c.java`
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

    /* JADX INFO: renamed from: WebSdkInitializer, reason: collision with root package name */
    public final /* synthetic */ HashMap hashMapField;

    public WebViewTransportRunnable(HashMap map) {
        this.hashMapField = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DongCoreReportAdapter dongCoreReportAdapter;
        HashMap<String, String> map = new HashMap<>();
        map.putAll(this.hashMapField);
        WebSdkEnvironment.a(map);
        if (WebSdkEnvironment.iDongAdapterField == null) {
            WebSdkEnvironment.iDongAdapterField = DongSdkManager.getAdapter(DongCoreReportAdapter.NAME);
        }
        IDongAdapter iDongAdapter = WebSdkEnvironment.iDongAdapterField;
        if (iDongAdapter instanceof DongCoreReportAdapter) {
            dongCoreReportAdapter = (DongCoreReportAdapter) iDongAdapter;
        } else {
            XLog.getEByString2("DongCoreReportManager", "report adapter not register");
            dongCoreReportAdapter = null;
        }
        if (dongCoreReportAdapter != null) {
            XLog.getWByString2("DongCoreReportManager", "report dong core data:" + map);
            dongCoreReportAdapter.reportDongData(WebSdkEnvironment.contextField4, map);
            if (TextUtils.isEmpty(WebSdkEnvironment.stringField17)) {
                return;
            }
            DongCoreReportAdapter.DongMonitorParam dongMonitorParam = new DongCoreReportAdapter.DongMonitorParam();
            dongMonitorParam.eventName = (String) this.hashMapField.get("moduleType");
            dongMonitorParam.bizId = WebSdkEnvironment.stringField17;
            dongCoreReportAdapter.reportDongCustomData(WebSdkEnvironment.contextField4, dongMonitorParam, map);
        }
    }
}
