package com.jd.security.ccc;

import android.content.Context;
import android.util.Base64;
import com.jd.sec.LogoManager;
import java.util.HashMap;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jd/security/ccc/b0.java`
 *
 * <LifecycleDispatcher>模块：逆向语义化模块。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>onError</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onFinished</code></td><td>1</td></tr>
 * <tr><td>3</td><td>private</td><td><code>b</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>c</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>d</code></td><td>2</td></tr>
 * </table>
 *
 * <LifecycleDispatcher>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
class JdgBackfillReporter {

    public class CcErrorCallback implements CcInvokeCallback {

        /* JADX INFO: renamed from: CcErrorCallback, reason: collision with root package name */
        final /* synthetic */ Context field23329;

        public CcErrorCallback(Context context) {
            this.field23329 = context;
        }

        @Override // com.jd.security.ccc.CcInvokeCallback
        public void onError(int index, String text) {
            StringBuilder sb2 = new StringBuilder("JDG backfill failed, error code: 0x");
            sb2.append(Integer.toHexString(index));
            sb2.append(", message: ");
            sb2.append(text);
            JSONObject json2 = new JSONObject();
            try {
                json2.put("errorCode", "0x" + Integer.toHexString(index));
                json2.put("message", text);
            } catch (Exception error11) {
                new StringBuilder("json exception: ").append(error11.getMessage());
            }
            b0.d(this.field23329, json2);
        }

        @Override // com.jd.security.ccc.CcInvokeCallback
        public void onFinished(byte[] bytes) {
            JSONObject json2 = new JSONObject();
            try {
                json2.put("result", Base64.encodeToString(bytes, 2));
            } catch (Exception error11) {
                new StringBuilder("json exception: ").append(error11.getMessage());
            }
            b0.d(this.field23329, json2);
        }
    }

    private static String getBByContext(Context context) {
        if (context == null) {
            return "";
        }
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            String logo = LogoManager.getInstance(context).getLogo();
            return logo == null ? "" : logo;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void getCByContext(Context context) {
        if (ConfigFlagChecker.getJ()) {
            CcManager.invokeAsync(new CcErrorCallback(context), 393216, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void getDByContext(Context context, JSONObject json2) {
        String strB = getBByContext(context);
        new StringBuilder("JDG backfill eid: ").append(strB);
        try {
            json2.put("event", 4);
            json2.put("version", CcManager.getVersion(context));
            json2.put("eid", strB);
        } catch (Exception error11) {
            new StringBuilder("json exception: ").append(error11.getMessage());
        }
        String string = json2.toString();
        JdgEventReporter.getCByString("ccc-backfill", json2);
        HashMap map = new HashMap(1);
        map.put("data", string);
        VarSendSysDataInvoker.a(map);
    }
}
