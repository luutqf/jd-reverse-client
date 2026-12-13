package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.os.Bundle;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.common.login.LoginUserHelper;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkFollowHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`HOST_FOLLOW`、`HOST_FOLLOW_CHANNEL`、`HOST_FOLLOW_TOPIC`、`HOST_MY_FOLLOW`。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>startFollowActivity</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>startFollowChannelActivity</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>startFollowTopicActivity</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>startMyFollowActivity</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkFollowHelper {
    public static final String HOST_FOLLOW = "follow";
    public static final String HOST_FOLLOW_CHANNEL = "followchannel";
    public static final String HOST_FOLLOW_TOPIC = "followtopic";
    public static final String HOST_MY_FOLLOW = "myfollow";

    public static void startFollowActivity(Context context, Bundle bundle) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(47))) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host("follow").toString(), bundle);
        }
    }

    public static void startFollowChannelActivity(Context context, Bundle bundle) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(47))) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_FOLLOW_CHANNEL).toString(), bundle);
        }
    }

    public static void startFollowTopicActivity(Context context, Bundle bundle) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(47))) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_FOLLOW_TOPIC).toString(), bundle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void startMyFollowActivity(final Context context, final Bundle bundle) {
        LoginUserHelper.getInstance().executeLoginRunnable((IMyActivity) context, new Runnable() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkFollowHelper.1
            @Override // java.lang.Runnable
            public void run() {
                if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(47))) {
                    DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host("myfollow").toString(), bundle);
                }
            }
        });
    }
}
