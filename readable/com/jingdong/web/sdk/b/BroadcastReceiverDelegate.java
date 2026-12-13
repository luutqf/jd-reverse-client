package com.jingdong.web.sdk.b;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.web.sdk.utils.XLog;
import java.util.HashMap;

/**
 * 逆向注释：`com/jingdong/web/sdk/JdGuardDeviceInfoManager/d.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>onReceive</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class BroadcastReceiverDelegate extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent.getIntExtra("extra_key_dong_host_process_pid", -1) != Process.myPid()) {
            XLog.getIByString2("DongChildProcessMonitor", "not current host");
            return;
        }
        if (intent.getBooleanExtra("extra_key_dong_child_process_status", false)) {
            long longExtra = intent.getLongExtra("extra_key_dong_child_process_create_cost_time", 0L);
            long longExtra2 = intent.getLongExtra("extra_key_dong_child_process_load_dex_cost_time", 0L);
            XLog.getIByString2("DongChildProcessMonitor", "child process load success, cost time:" + longExtra + ", retry count:" + ProcessUtils.field48109);
            com.jingdong.web.sdk.c.WebSdkCounter bVar = com.jingdong.web.sdk.c.WebSdkInitializer.webSdkCounterField;
            bVar.intField26 = TNConstants.IMAGE2_ERROR_CODE_BASE;
            bVar.longField9 = longExtra;
            bVar.longField10 = longExtra2;
            bVar.intField27 = ProcessUtils.field48109;
            ProcessUtils.field48109 = 0;
        } else {
            String stringExtra = intent.getStringExtra("extra_key_dong_init_child_process_err");
            XLog.getEByString2("DongChildProcessMonitor", "child process throw error: " + stringExtra);
            com.jingdong.web.sdk.c.WebSdkCounter bVar2 = com.jingdong.web.sdk.c.WebSdkInitializer.webSdkCounterField;
            bVar2.a("dongRenderProcessLoadEx", "加载渲染进程异常", String.valueOf(351), stringExtra);
            bVar2.intField26 = 351;
            com.jingdong.web.sdk.e.DeviceDynamicInfoSender.field48140.a(new WebViewTransportRunnable(intent));
        }
        com.jingdong.web.sdk.c.WebSdkCounter bVar3 = com.jingdong.web.sdk.c.WebSdkInitializer.webSdkCounterField;
        try {
            HashMap map = new HashMap();
            map.put("renderProcessLoadState", String.valueOf(bVar3.intField26));
            map.put("renderProcessTime", String.valueOf(bVar3.longField9));
            map.put("renderProcessLoadDexTime", String.valueOf(bVar3.longField10));
            map.put("renderProcessRetryCount", String.valueOf(bVar3.intField27));
            com.jingdong.web.sdk.c.WebSdkEnvironment.a("renderProcessLoad", map);
        } catch (Throwable error2) {
            error2.printStackTrace();
        }
    }
}
