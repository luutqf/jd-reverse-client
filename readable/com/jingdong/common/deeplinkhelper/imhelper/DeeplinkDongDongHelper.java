package com.jingdong.common.deeplinkhelper.imhelper;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.aura.provided.api.AuraInstallRequest;
import com.jingdong.common.deeplinkhelper.DeepLinkCommonHelper;
import com.jingdong.common.deeplinkhelper.DeepLinkSwitch;
import com.jingdong.common.icssdk.AiGuideKeys;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.jdsdk.mta.JDMtaUtils;
import com.jingdong.jdsdk.utils.SerializableContainer;
import com.jingdong.jdsdk.utils.SharedPreferencesUtil;
import com.jingdong.jdsdk.utils.URLParamMap;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;
import com.jingdong.sdk.oklog.OKLog;
import java.util.HashMap;
import performance.jd.jdreportperformance.JDReportInterface;
import performance.jd.jdreportperformance.bizmonitor.BizMonitorParam;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/DeeplinkDongDongHelper.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（13 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>onFailed</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onSuccess</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onFailure</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getDefaultH5ChatRetryCount</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>openH5Chat</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>startDongDongInner</code></td><td>3</td></tr>
 * <tr><td>8</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>9</td><td>private</td><td><code>startWebActivity</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>isCanUseDongDong</code></td><td>0</td></tr>
 * <tr><td>11</td><td>protected</td><td><code>mapData</code></td><td>10</td></tr>
 * <tr><td>12</td><td>protected</td><td><code>reportCustomData</code></td><td>4</td></tr>
 * <tr><td>13</td><td>public</td><td><code>startDongDong</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeeplinkDongDongHelper {
    private static final String HOST_DONDDONG_ACTIVITY = "icsactivityshadow";
    private static final String SERVER_CONFIG_USE_JIMI_IM = "useJimiIm";
    private static final String TAG = "DeeplinkDongDongHelper";
    private static int downLoadAuraCount;
    private static DeeplinkDongDongHelper mInstance;
    private Boolean isCanUseJimiIm = null;

    /* JADX INFO: renamed from: com.jingdong.common.deeplinkhelper.imhelper.DeeplinkDongDongHelper$1, reason: invalid class name */
    class AnonymousClass1 implements DDProvidedUtils.Callback {
        final /* synthetic */ Bundle val$bundle;
        final /* synthetic */ Context val$context;

        AnonymousClass1(Context context, Bundle bundle) {
            this.val$context = context;
            this.val$bundle = bundle;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFailed$0(Context context, Bundle bundle) {
            DeeplinkDongDongHelper.this.startDongDongInner(context, bundle, DeeplinkDongDongHelper.downLoadAuraCount + 1);
            int unused = DeeplinkDongDongHelper.downLoadAuraCount = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFailed$1(Bundle bundle, Context context, Exception exc) {
            String text2;
            try {
                DeeplinkDongDongHelper.access$108();
                String string = bundle.getString(AiGuideKeys.KEY_ENTRY);
                String string2 = bundle.getString("source");
                if (TextUtils.isEmpty(string)) {
                    text2 = !TextUtils.isEmpty(string2) ? string2 : "";
                } else {
                    text2 = string;
                }
                try {
                    DeeplinkDongDongHelper deeplinkDongDongHelper = DeeplinkDongDongHelper.this;
                    deeplinkDongDongHelper.reportCustomData(context, "load", "chat_session", deeplinkDongDongHelper.mapData("", "", "base", "", "function", text2, "startDongDong", 0L, "0", DeeplinkDongDongHelper.downLoadAuraCount));
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
            }
        }

        @Override // com.jingdong.common.deeplinkhelper.imhelper.DDProvidedUtils.Callback
        public void onFailed() {
            if ("1".equals(JDMobileConfig.getInstance().getConfig("ICSSDK", "disableDefaultH5Chat", "isDowngrade", "0")) || DeeplinkDongDongHelper.downLoadAuraCount <= DeeplinkDongDongHelper.this.getDefaultH5ChatRetryCount() || !DeeplinkDongDongHelper.this.openH5Chat(this.val$context, this.val$bundle)) {
                final Context context = this.val$context;
                final Bundle bundle = this.val$bundle;
                AuraInstallRequest.IOnSuccessListener iOnSuccessListener = new AuraInstallRequest.IOnSuccessListener() { // from class: com.jingdong.common.deeplinkhelper.imhelper.e
                    @Override // com.jingdong.aura.provided.api.AuraInstallRequest.IOnSuccessListener
                    public final void onSuccess() {
                        this.field36365.lambda$onFailed$0(context, bundle);
                    }
                };
                final Bundle bundle2 = this.val$bundle;
                final Context context2 = this.val$context;
                DDProvidedUtils.downLoadAura(context, iOnSuccessListener, new AuraInstallRequest.IOnFailerListener() { // from class: com.jingdong.common.deeplinkhelper.imhelper.f
                    @Override // com.jingdong.aura.provided.api.AuraInstallRequest.IOnFailerListener
                    public final void onFailure(Exception exc) {
                        this.field36368.lambda$onFailed$1(bundle2, context2, exc);
                    }
                });
            }
        }

        @Override // com.jingdong.common.deeplinkhelper.imhelper.DDProvidedUtils.Callback
        public void onSuccess() {
            DeeplinkDongDongHelper.this.startDongDongInner(this.val$context, this.val$bundle, 0);
        }
    }

    private DeeplinkDongDongHelper() {
    }

    static /* synthetic */ int access$108() {
        int index = downLoadAuraCount;
        downLoadAuraCount = index + 1;
        return index;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getDefaultH5ChatRetryCount() {
        try {
            return Integer.parseInt(JDMobileConfig.getInstance().getConfig("ICSSDK", "DefaultH5ChatRetryCount", "retryCount", "3"));
        } catch (Exception unused) {
            return 3;
        }
    }

    public static synchronized DeeplinkDongDongHelper getInstance() {
        try {
            if (mInstance == null) {
                mInstance = new DeeplinkDongDongHelper();
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return mInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$openH5Chat$1(Context context, Uri.Builder builder) {
        startWebActivity(context, builder.build().toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startDongDongInner$0(Context context, Bundle bundle) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(53))) {
            JDMtaUtils.sendCommonData(context, "start_dongdong", "aura", "DeeplinkDongDongHelper.startDongDong", (Object) null, bundle.toString(), "com.jd.lib.icssdk.ActivityShadow", "");
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_DONDDONG_ACTIVITY).toString(), bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00cd, code lost:
    
        if (android.text.TextUtils.isEmpty(r12.body.entry) != false) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean openH5Chat(final android.content.Context r11, android.os.Bundle r12) {
        /*
            Method dump skipped, instruction units count: 769
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jingdong.common.deeplinkhelper.imhelper.DeeplinkDongDongHelper.openH5Chat(android.content.Context, android.os.Bundle):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startDongDongInner(final Context context, final Bundle bundle, int index) {
        String text2;
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.jingdong.common.deeplinkhelper.imhelper.d
            @Override // java.lang.Runnable
            public final void run() {
                DeeplinkDongDongHelper.lambda$startDongDongInner$0(context, bundle);
            }
        });
        try {
            String string = bundle.getString(AiGuideKeys.KEY_ENTRY);
            String string2 = bundle.getString("source");
            if (TextUtils.isEmpty(string)) {
                text2 = !TextUtils.isEmpty(string2) ? string2 : "";
            } else {
                text2 = string;
            }
            try {
                reportCustomData(context, "load", "chat_session", mapData("", "", "base", "", "function", text2, "startDongDong", 0L, "1", index));
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
        }
    }

    private void startWebActivity(final Context context, String text2) {
        OKLog.d(TAG, "---startWebActivity:" + text2);
        try {
            final Bundle bundle = new Bundle();
            URLParamMap uRLParamMap = new URLParamMap();
            uRLParamMap.put("to", text2);
            SerializableContainer serializableContainer = new SerializableContainer();
            serializableContainer.setMap(uRLParamMap);
            bundle.putSerializable("urlParamMap", serializableContainer);
            if (context instanceof Activity) {
                ((Activity) context).runOnUiThread(new Runnable() { // from class: com.jingdong.common.deeplinkhelper.imhelper.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        DeepLinkCommonHelper.startWebActivity(context, bundle, true);
                    }
                });
            } else {
                DeepLinkCommonHelper.startWebActivity(context, bundle, true);
            }
        } catch (Exception unused) {
        }
    }

    public boolean isCanUseDongDong() {
        if (this.isCanUseJimiIm == null) {
            this.isCanUseJimiIm = Boolean.valueOf(TextUtils.equals(SharedPreferencesUtil.getSharedPreferences().getString(SERVER_CONFIG_USE_JIMI_IM, "1"), "1"));
        }
        return this.isCanUseJimiIm.booleanValue();
    }

    protected HashMap mapData(String text2, String text22, String text3, String text4, String text5, String text6, String text7, long value, String text8, int index) {
        HashMap map = new HashMap();
        try {
            map.put("code", text2);
            map.put("subCode", text22);
            map.put("biz", text3);
            map.put("subBiz", text4);
            map.put("operation", text5);
            map.put("result", text8);
            map.put("param", text6);
            map.put("desc", text7);
            map.put("elapsed", String.valueOf(value));
            map.put("downLoadAuraCount", String.valueOf(index));
        } catch (Exception unused) {
        }
        return map;
    }

    protected void reportCustomData(Context context, String text2, String text22, HashMap map) {
        try {
            if ("1".equals(JDMobileConfig.getInstance().getConfig("ICSSDK", "useTrackLog", "enable", "0"))) {
                BizMonitorParam bizMonitorParam = new BizMonitorParam();
                bizMonitorParam.bizId = "58";
                bizMonitorParam.eventName = text2;
                bizMonitorParam.page = text22;
                JDReportInterface.reportCustomData(context, bizMonitorParam, map);
            }
        } catch (Exception unused) {
        }
    }

    public void startDongDong(Context context, Bundle bundle) {
        if (context == null) {
            return;
        }
        DDProvidedUtils.isBundlePrepared(new AnonymousClass1(context, bundle));
    }
}
