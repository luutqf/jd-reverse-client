package com.jingdong.web.sdk.c;

import android.content.Context;
import android.text.TextUtils;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.web.sdk.DongSdkManager;
import com.jingdong.web.sdk.adapter.IDongAdapter;
import com.jingdong.web.sdk.utils.XLog;
import java.util.HashMap;
import tv.danmaku.ijk.media.ext.report.ReportConstant;

/**
 * 逆向注释：`com/jingdong/web/sdk/WebViewTransportRunnable/e.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`iDongAdapterField`、`contextField4`、`stringField17`、`stringField18`。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>WebSdkInitializer</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>WebSdkCounter</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>WebSdkInitializer</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public abstract class WebSdkEnvironment {

    /* JADX INFO: renamed from: WebSdkInitializer, reason: collision with root package name */
    public static IDongAdapter iDongAdapterField;

    /* JADX INFO: renamed from: WebSdkCounter, reason: collision with root package name */
    public static Context contextField4;

    /* JADX INFO: renamed from: WebViewTransportRunnable, reason: collision with root package name */
    public static String stringField17;

    /* JADX INFO: renamed from: WebViewTransportRunnable2, reason: collision with root package name */
    public static String stringField18;

    public static void WebSdkInitializer(String text2, HashMap map) {
        String text22;
        if (!com.jingdong.web.sdk.e.EventSenderBase.b()) {
            XLog.getWByString2("DongCoreReportManager", "Dong core version not in version internal,no need to report");
            return;
        }
        if (map.isEmpty()) {
            XLog.getEByString2("DongCoreReportManager", "report data is null");
            return;
        }
        text2.hashCode();
        switch (text2) {
            case "renderProcessLoad":
                text22 = "8";
                break;
            case "webmedia":
                text22 = "11";
                break;
            case "pageload":
                text22 = "10";
                break;
            case "webviewCreate":
                text22 = "12";
                break;
            case "dongStart":
                text22 = "7";
                break;
            case "coreStartup":
                text22 = "9";
                break;
            default:
                text22 = "";
                break;
        }
        if (TextUtils.isEmpty(text22)) {
            XLog.getWByString2("DongCoreReportManager", "unknown module: ".concat(text2));
            return;
        }
        map.put("moduleType", text2);
        map.put(ReportConstant.CommonInfo.CH_ID, text22);
        map.put("mobileConfigValue", String.valueOf(DongSdkManager.getDongSettings().getFlags()));
        com.jingdong.web.sdk.e.DeviceDynamicInfoSender.field48140.a(new WebViewTransportRunnable(map));
    }

    public static void WebSdkCounter(HashMap map) {
        String strSubstring;
        if (!com.jingdong.web.sdk.e.EventSenderBase.b()) {
            XLog.getWByString2("DongCoreReportManager", "Dong core version not in version internal,no need to report");
            return;
        }
        if (contextField4 == null) {
            XLog.getEByString2("DongCoreReportManager", "mContext is null");
            return;
        }
        if (map.isEmpty()) {
            XLog.getEByString2("DongCoreReportManager", "errorMap is invalid");
            return;
        }
        map.put("reserved3", String.valueOf(!com.jingdong.web.sdk.e.EventSenderBase.isEventUID(contextField4) ? 1 : 0));
        String strA = com.jingdong.web.sdk.e.EventSenderBase.isEventUID();
        if (TextUtils.isEmpty(strA)) {
            strSubstring = "";
        } else {
            int iIndexOf = strA.indexOf(TNConstants.COLON);
            strSubstring = iIndexOf != -1 ? strA.substring(iIndexOf + 1) : "main";
        }
        map.put("reserved4", strSubstring);
        try {
            com.jingdong.web.sdk.e.DeviceDynamicInfoSender.field48140.a(new WebViewTransportRunnable2(map));
        } catch (Throwable error2) {
            error2.printStackTrace();
        }
    }

    public static void WebSdkInitializer(HashMap map) {
        String strSubstring;
        HashMap map2 = new HashMap();
        map2.put(ReportConstant.CommonInfo.TYPE_ID, "7");
        map2.put("currentDongVersion", String.valueOf(DongSdkManager.getDongCoreVersion()));
        map2.put("dongSdkVersion", String.valueOf(DongSdkManager.getDongSdkVersion()));
        map2.put("process_mode", String.valueOf(DongSdkManager.getDongSettings().checkFlag(4)));
        map2.put("processType", String.valueOf(!com.jingdong.web.sdk.e.EventSenderBase.isEventUID(contextField4) ? 1 : 0));
        String strA = com.jingdong.web.sdk.e.EventSenderBase.isEventUID();
        if (TextUtils.isEmpty(strA)) {
            strSubstring = "";
        } else {
            int iIndexOf = strA.indexOf(TNConstants.COLON);
            strSubstring = iIndexOf != -1 ? strA.substring(iIndexOf + 1) : "main";
        }
        map2.put("processName", strSubstring);
        if (map != null) {
            map.putAll(map2);
        }
    }
}
