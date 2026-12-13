package com.jingdong.common.deeplinkhelper;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.jingdong.common.utils.ABTestUtils;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.sdk.deeplink.DeepLinkUri;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkMultiAddressHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INTENT_EXTRA_KEY`。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>checkDeepLinkHost</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>startMultiAddressOrderActivity</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>startMultiAddressOrderActivityForResult</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkMultiAddressHelper {
    public static final String INTENT_EXTRA_KEY = "extra";

    private static boolean checkDeepLinkHost(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return false;
        }
        com.jingdong.sdk.deeplink.a aVarD = com.jingdong.sdk.deeplink.b.a().d(new DeepLinkUri.Builder().scheme("jingdong").host(text2).toString());
        return (aVarD == null || TextUtils.isEmpty(aVarD.b())) ? false : true;
    }

    public static void startMultiAddressOrderActivity(Context context, Bundle bundle) {
        startMultiAddressOrderActivityForResult(context, bundle, false, 0);
    }

    public static void startMultiAddressOrderActivityForResult(Context context, Bundle bundle, boolean flag, int index) {
        String text2 = ABTestUtils.shouldUseDialogAware("settlement") ? DeepLinkCommonHelper.HOST_MULTI_ADDRESS_ORDER_FOLD_ACTIVITY : DeepLinkCommonHelper.HOST_MULTI_ADDRESS_ORDER_ACTIVITY;
        if (checkDeepLinkHost(text2) && DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(29))) {
            if (flag) {
                DeepLinkCommonHelper.startActivityForResult((Activity) context, text2, bundle, index);
            } else {
                DeepLinkCommonHelper.startActivityDirect(context, text2, bundle);
            }
        }
    }
}
