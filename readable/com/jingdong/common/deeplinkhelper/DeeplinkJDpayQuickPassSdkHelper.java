package com.jingdong.common.deeplinkhelper;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeeplinkJDpayQuickPassSdkHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>startJDPayActivity</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>startJDPayActivityForResult</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeeplinkJDpayQuickPassSdkHelper {
    private static String HOST_JDPAY_ACTIVITY = "jdpayquickpassactivity";

    public static void startJDPayActivity(Context context, Bundle bundle) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(49))) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_JDPAY_ACTIVITY).toString(), bundle);
        }
    }

    public static void startJDPayActivityForResult(Activity activity, Bundle bundle, int index) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(49))) {
            DeepLinkDispatch.startActivityForResult(activity, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_JDPAY_ACTIVITY).toString(), bundle, index);
        }
    }
}
