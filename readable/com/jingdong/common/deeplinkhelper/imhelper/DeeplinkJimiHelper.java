package com.jingdong.common.deeplinkhelper.imhelper;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.airbnb.deeplinkdispatch.DeepLink;
import com.jingdong.aura.provided.api.AuraInstallRequest;
import com.jingdong.common.deeplinkhelper.DeepLinkSwitch;
import com.jingdong.common.icssdk.AiGuideKeys;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.jdsdk.mta.JDMtaUtils;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;
import com.jingdong.sdk.oklog.OKLog;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/DeeplinkJimiHelper.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>onFailed</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onSuccess</code></td><td>0</td></tr>
 * <tr><td>3</td><td>private</td><td><code>convertJimiBundle2IcsBundle</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>startJimiActivityInner</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>startJimiActivity</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeeplinkJimiHelper {
    private static final String HOST_DONDDONG_ACTIVITY = "icsactivityshadow";
    private static final String TAG = "DeeplinkJimiHelper";
    private static DeeplinkJimiHelper mInstance;

    /* JADX INFO: renamed from: com.jingdong.common.deeplinkhelper.imhelper.DeeplinkJimiHelper$1, reason: invalid class name */
    class AnonymousClass1 implements DDProvidedUtils.Callback {
        final /* synthetic */ Bundle val$bundle;
        final /* synthetic */ Context val$context;

        AnonymousClass1(Context context, Bundle bundle) {
            this.val$context = context;
            this.val$bundle = bundle;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFailed$0(Context context, Bundle bundle) {
            DeeplinkJimiHelper.this.startJimiActivityInner(context, bundle);
        }

        @Override // com.jingdong.common.deeplinkhelper.imhelper.DDProvidedUtils.Callback
        public void onFailed() {
            final Context context = this.val$context;
            final Bundle bundle = this.val$bundle;
            DDProvidedUtils.downLoadAura(context, new AuraInstallRequest.IOnSuccessListener() { // from class: com.jingdong.common.deeplinkhelper.imhelper.h
                @Override // com.jingdong.aura.provided.api.AuraInstallRequest.IOnSuccessListener
                public final void onSuccess() {
                    this.field36374.lambda$onFailed$0(context, bundle);
                }
            });
        }

        @Override // com.jingdong.common.deeplinkhelper.imhelper.DDProvidedUtils.Callback
        public void onSuccess() {
            DeeplinkJimiHelper.this.startJimiActivityInner(this.val$context, this.val$bundle);
        }
    }

    private DeeplinkJimiHelper() {
    }

    private Bundle convertJimiBundle2IcsBundle(Bundle bundle) {
        String string = bundle.getString("pin");
        String string2 = bundle.getString("source");
        String string3 = bundle.getString("pid");
        if (TextUtils.isEmpty(string3)) {
            string3 = bundle.getString("sku");
        }
        String string4 = bundle.getString("venderID");
        String string5 = bundle.getString("skillID");
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        JSONObject json2 = new JSONObject();
        try {
            json2.put("source", string2);
            json2.put("from", DDParameterBuilder.ACTION_BROADCAST_START_IM_CUSTOMER_SERVICE_MANAGER);
            json2.put("pin", string);
            String text2 = "sdk_jd";
            if (!TextUtils.isEmpty(string2) && (string2.equals("m_sdk_product") || string2.equals(JimiParameterBuilder.SOURCE_MOBILE_PRODUCT) || string2.equals("mobile_product") || string2.equals(JimiParameterBuilder.SOURCE_MOBILE_KANJIA) || string2.equals("jdapp_m_product_kanjia"))) {
                text2 = "sdk_item";
            }
            JSONObject json22 = new JSONObject();
            json22.put(AiGuideKeys.KEY_ENTRY, text2);
            if (!TextUtils.isEmpty(string3)) {
                json22.put("pid", string3);
            }
            if (!TextUtils.isEmpty(string4)) {
                json22.put("venderId", string4);
            }
            if (!TextUtils.isEmpty(string5)) {
                json22.put("skillId", string5);
            }
            json2.put("body", json22);
            bundle2.putBoolean(DeepLink.IS_DEEP_LINK, true);
            bundle2.putString("action", json2.toString());
        } catch (Exception error11) {
            OKLog.e(TAG, error11);
        }
        return bundle2;
    }

    public static synchronized DeeplinkJimiHelper getInstance() {
        try {
            if (mInstance == null) {
                mInstance = new DeeplinkJimiHelper();
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return mInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startJimiActivityInner$0(Context context, Bundle bundle) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(53))) {
            JDMtaUtils.sendCommonData(context, "start_dongdong", "aura", "DeeplinkDongDongHelper.startDongDong", (Object) null, bundle.toString(), "com.jd.lib.icssdk.ActivityShadow", "");
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_DONDDONG_ACTIVITY).toString(), convertJimiBundle2IcsBundle(bundle), 268435456);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startJimiActivityInner(final Context context, final Bundle bundle) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.jingdong.common.deeplinkhelper.imhelper.g
            @Override // java.lang.Runnable
            public final void run() {
                this.field36371.lambda$startJimiActivityInner$0(context, bundle);
            }
        });
    }

    public void startJimiActivity(Context context, Bundle bundle) {
        DDProvidedUtils.isBundlePrepared(new AnonymousClass1(context, bundle));
    }
}
