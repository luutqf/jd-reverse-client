package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.os.Bundle;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkTogetherSearchHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>isPromotionSwitchOpen</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>startTogetherSearchActivity</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkTogetherSearchHelper {
    private static boolean isPromotionSwitchOpen() {
        return DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(131));
    }

    public static void startTogetherSearchActivity(Context context, Bundle bundle) {
        if (context == null) {
            return;
        }
        if (isPromotionSwitchOpen()) {
            if (OKLog.D) {
                OKLog.d("DeepLinkTogetherSearchHelper", "jingdongpromotion-microapp switch is open ");
            }
            DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_TOGETHERSEARCHACTIVITY, bundle);
        } else if (OKLog.D) {
            OKLog.d("DeepLinkTogetherSearchHelper", "jingdongpromotion-microapp switch is close ");
        }
    }
}
