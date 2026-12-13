package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.os.Bundle;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkRateHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`HOST_RATE_SUCCESS`。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>isSwitchOpen</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>startRateCenterPage</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkRateHelper {
    public static final String HOST_RATE_SUCCESS = "rateSuccess";

    private static boolean isSwitchOpen() {
        return DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(21));
    }

    public static boolean startRateCenterPage(Context context, Bundle bundle, String text) {
        if (!isSwitchOpen()) {
            return false;
        }
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(text).toString(), bundle);
        return true;
    }
}
