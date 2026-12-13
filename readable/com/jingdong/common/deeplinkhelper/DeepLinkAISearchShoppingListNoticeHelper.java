package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.os.Bundle;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkAISearchShoppingListNoticeHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`HOST_AI_SEARCH_SHOPPING_LIST_NOTICE`。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>startActivity</code></td><td>3</td></tr>
 * <tr><td>2</td><td>public</td><td><code>startAiSearchShoppingListNoticeActivity</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkAISearchShoppingListNoticeHelper {
    public static final String HOST_AI_SEARCH_SHOPPING_LIST_NOTICE = "aiSearchShoppingListNotice";

    private static void startActivity(Context context, Bundle bundle, String text) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(100))) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(text).toString(), bundle);
        } else if (OKLog.D) {
            OKLog.d("DeepLinkAISearchShoppingListNoticeHelper startActivity", "插件开关关闭了");
        }
    }

    public static void startAiSearchShoppingListNoticeActivity(Context context, Bundle bundle) {
        startActivity(context, bundle, "aiSearchShoppingListNotice");
    }
}
