package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.jingdong.app.mall.bundle.jdattract.JdAttractCode;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkVoiceHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>start</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>startVoiceInput</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>start</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkVoiceHelper {
    private static final String HOST_SPEECH_RECOGNIZER = "jdvoiceinputactivity";

    public static void start(Context context) {
        if (context == null) {
            if (OKLog.D) {
                OKLog.d("DeepLinkVoiceHelper", "context为null");
                return;
            }
            return;
        }
        String name = context.getClass().getName();
        Bundle bundle = new Bundle();
        bundle.putString("className", name);
        Intent intent = new Intent();
        intent.setClassName(context, "com.jingdong.app.mall.voice.JDVoiceInputActivity");
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    @Deprecated
    public static void startVoiceInput(Context context) {
        if (context == null) {
            if (OKLog.D) {
                OKLog.d("DeepLinkVoiceHelper", "context为null");
            }
        } else if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(32))) {
            String name = context.getClass().getName();
            Bundle bundle = new Bundle();
            bundle.putString("className", name);
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_SPEECH_RECOGNIZER).toString(), bundle);
        }
    }

    public static void start(Context context, String text2) {
        if (context == null) {
            if (OKLog.D) {
                OKLog.d("DeepLinkVoiceHelper", "context为null");
                return;
            }
            return;
        }
        String name = context.getClass().getName();
        Bundle bundle = new Bundle();
        bundle.putString("className", name);
        if (TextUtils.isEmpty(text2)) {
            text2 = "";
        }
        bundle.putString(JdAttractCode.FROM_TYPE, text2);
        Intent intent = new Intent();
        intent.setClassName(context, "com.jingdong.app.mall.voice.JDVoiceInputActivity");
        intent.putExtras(bundle);
        context.startActivity(intent);
    }
}
