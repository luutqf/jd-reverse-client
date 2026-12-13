package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.os.Bundle;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkPersonalHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`HOST_PERSONAL_CHANNEl_ACTIVITY`、`HOST_PERSONAL_MORE_CHANNEl_ACTIVITY`、`HOST_PERSONAL_SEARCH_CHANNEl_ACTIVITY`、`HOST_PERSONAL_TOOLS_ACTIVITY`。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>startPersonalActivity</code></td><td>3</td></tr>
 * <tr><td>2</td><td>public</td><td><code>startPersonalChannelActivity</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>startPersonalMoreChannelActivity</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>startPersonalSearchChannelActivity</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>startPersonalToolsActivity</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkPersonalHelper {
    public static final String HOST_PERSONAL_CHANNEl_ACTIVITY = "personalchannelactivity";
    public static final String HOST_PERSONAL_MORE_CHANNEl_ACTIVITY = "personalmorechannelactivity";
    public static final String HOST_PERSONAL_SEARCH_CHANNEl_ACTIVITY = "personalchannelsearchactivity";
    public static final String HOST_PERSONAL_TOOLS_ACTIVITY = "personaltoolsactivity";

    private static void startPersonalActivity(Context context, Bundle bundle, String text) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(58))) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(text).toString(), bundle);
        } else if (OKLog.D) {
            OKLog.d("DeepLinkPersonalHelper", "插件开关关闭了");
        }
    }

    public static void startPersonalChannelActivity(Context context, Bundle bundle) {
        startPersonalActivity(context, bundle, HOST_PERSONAL_CHANNEl_ACTIVITY);
    }

    public static void startPersonalMoreChannelActivity(Context context, Bundle bundle) {
        startPersonalActivity(context, bundle, HOST_PERSONAL_MORE_CHANNEl_ACTIVITY);
    }

    public static void startPersonalSearchChannelActivity(Context context, Bundle bundle) {
        startPersonalActivity(context, bundle, HOST_PERSONAL_SEARCH_CHANNEl_ACTIVITY);
    }

    public static void startPersonalToolsActivity(Context context, Bundle bundle) {
        startPersonalActivity(context, bundle, HOST_PERSONAL_TOOLS_ACTIVITY);
    }
}
