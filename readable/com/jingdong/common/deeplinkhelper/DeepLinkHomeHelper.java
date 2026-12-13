package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.jingdong.common.jump.JumpUtil;
import com.jingdong.common.utils.DexAsyncUtil;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkHomeHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>StartHomeDefTabSelectActivity</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>startHomeActivity</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>startHomeOverSeaSelectActivity</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkHomeHelper {
    public static void StartHomeDefTabSelectActivity(Context context, Bundle bundle) {
        Intent intent = new Intent();
        intent.putExtras(bundle);
        intent.setClassName(context, "com.jingdong.app.mall.home.setting.HomeDefPageActivity");
        context.startActivity(intent);
    }

    public static void startHomeActivity(Context context, Bundle bundle) {
        if (context == null) {
            return;
        }
        Intent mainFrameActivityIntent = DexAsyncUtil.getMainFrameActivityIntent(context);
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString("des", JumpUtil.VALUE_DES_APPHOME);
        bundle.putInt("to", 0);
        mainFrameActivityIntent.putExtras(bundle);
        context.startActivity(mainFrameActivityIntent);
    }

    public static void startHomeOverSeaSelectActivity(Context context, Bundle bundle) {
        Intent intent = new Intent();
        intent.putExtras(bundle);
        intent.setClassName(context, "com.jingdong.app.mall.home.setting.OverseaSelectActivity");
        context.startActivity(intent);
    }
}
