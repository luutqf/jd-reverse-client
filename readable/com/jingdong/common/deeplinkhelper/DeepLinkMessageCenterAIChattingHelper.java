package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkMessageCenterAIChattingHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`HOST_AI_CHATTING`。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>isFastClick</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>startActivity</code></td><td>3</td></tr>
 * <tr><td>3</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>startMessageCenterAiChattingActivity</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkMessageCenterAIChattingHelper {
    public static final String HOST_AI_CHATTING = "messagecenter_aichatting";
    private static long sPreClickTime;

    public static boolean isFastClick() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - sPreClickTime <= 2000) {
            return true;
        }
        sPreClickTime = jElapsedRealtime;
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void startActivity(final Context context, final Bundle bundle, String text) {
        if (isFastClick()) {
            return;
        }
        final String string = new DeepLinkUri.Builder().scheme("jingdong").host(text).toString();
        if (context instanceof IMyActivity) {
            ((IMyActivity) context).post(new Runnable() { // from class: com.jingdong.common.deeplinkhelper.l
                @Override // java.lang.Runnable
                public final void run() {
                    DeepLinkDispatch.startActivityDirect(context, string, bundle, 268435456);
                }
            }, 300);
        } else {
            DeepLinkDispatch.startActivityDirect(context, string, bundle, 268435456);
        }
    }

    public static void startMessageCenterAiChattingActivity(Context context, Bundle bundle) {
        startActivity(context, bundle, HOST_AI_CHATTING);
    }
}
