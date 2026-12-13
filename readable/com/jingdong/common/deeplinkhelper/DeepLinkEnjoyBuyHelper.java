package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.os.Bundle;
import com.jingdong.common.navutils.NavCenter;
import com.jingdong.common.navutils.NavUri;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkEnjoyBuyHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>startEnjoyBuyActivity</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>startEnjoyBuyBrandActivity</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkEnjoyBuyHelper {
    public static void startEnjoyBuyActivity(Context context, Bundle bundle) {
        NavCenter.from(context).putBundle(bundle).navTo(new NavUri().scheme("https").host("bean.m.jd.com").build());
    }

    public static void startEnjoyBuyBrandActivity(Context context, Bundle bundle) {
        DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_ENJOYBUY_BRAND_ACTIVITY, bundle);
    }
}
