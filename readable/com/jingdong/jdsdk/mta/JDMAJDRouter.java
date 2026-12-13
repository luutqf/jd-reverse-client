package com.jingdong.jdsdk.mta;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.jd.framework.json.JDJSONObject;
import com.jd.lib.flux.monitor.constant.ConstKey;
import com.jingdong.common.unification.router.CallBackListener;
import com.jingdong.common.unification.router.CallBackWithReturnListener;
import com.jingdong.common.unification.router.builder.RouterEntry;
import com.jingdong.jdma.JDMaInterface;
import com.jingdong.sdk.threadpool.ThreadManager;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/jdsdk/mta/JDMAJDRouter.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>curPvSid</code></td><td>3</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getMaRefer</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getMbaSid</code></td><td>3</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getSiteId</code></td><td>3</td></tr>
 * <tr><td>6</td><td>public</td><td><code>registerCapture</code></td><td>3</td></tr>
 * <tr><td>7</td><td>public</td><td><code>setCaptureH5ViewList</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDMAJDRouter {

    class Base64Codec implements Runnable {

        /* JADX INFO: renamed from: Base64Codec, reason: collision with root package name */
        final /* synthetic */ String field40354;

        Base64Codec(String text2) {
            this.field40354 = text2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TextUtils.isEmpty(this.field40354)) {
                return;
            }
            try {
                JSONObject json2 = new JSONObject(this.field40354);
                JDMaInterface.setPlaybackMantoViewList(json2.optString(ConstKey.TRACE_ID), JDMtaUtils.parsePlaybackViewBeanList(json2));
            } catch (Throwable unused) {
            }
        }
    }

    public void curPvSid(Context context, JDJSONObject jDJSONObject, RouterEntry routerEntry) {
        CallBackListener callBackListener;
        if (context == null || jDJSONObject == null || (callBackListener = routerEntry.callBackListener) == null) {
            return;
        }
        ((CallBackWithReturnListener) callBackListener).onComplete(String.valueOf(JDMaInterface.getOpen_count()));
    }

    public void getMaRefer(Context context, JDJSONObject jDJSONObject, RouterEntry routerEntry) {
        CallBackListener callBackListener;
        if (context == null || jDJSONObject == null || (callBackListener = routerEntry.callBackListener) == null) {
            return;
        }
        ((CallBackWithReturnListener) callBackListener).onComplete(JDMtaUtils.getMaReferString());
    }

    public void getMbaSid(Context context, JDJSONObject jDJSONObject, RouterEntry routerEntry) {
        CallBackListener callBackListener;
        if (context == null || jDJSONObject == null || (callBackListener = routerEntry.callBackListener) == null) {
            return;
        }
        ((CallBackWithReturnListener) callBackListener).onComplete(JDMtaUtils.getMbaSid());
    }

    public void getSiteId(Context context, JDJSONObject jDJSONObject, RouterEntry routerEntry) {
        CallBackListener callBackListener;
        if (context == null || jDJSONObject == null || (callBackListener = routerEntry.callBackListener) == null) {
            return;
        }
        ((CallBackWithReturnListener) callBackListener).onComplete(JDMtaUtils.getSiteId());
    }

    public void registerCapture(Context context, JDJSONObject jDJSONObject, RouterEntry routerEntry) {
        if (context == null || jDJSONObject == null || routerEntry.callBackListener == null) {
            return;
        }
        JDMaInterface.registerCapture();
        ((CallBackWithReturnListener) routerEntry.callBackListener).onComplete();
    }

    public void setCaptureH5ViewList(Context context, JDJSONObject jDJSONObject, RouterEntry routerEntry) {
        if (context == null || jDJSONObject == null || routerEntry.callBackListener == null) {
            return;
        }
        Object obj = routerEntry.mExtraData;
        ThreadManager.light().post(new Base64Codec(obj instanceof String ? String.valueOf(obj) : ""));
        ((CallBackWithReturnListener) routerEntry.callBackListener).onComplete();
    }
}
