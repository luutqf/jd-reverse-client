package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.jd.lib.ttt.page.TTTMultiPageActivity;
import com.jingdong.common.jump.JumpUtil;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkTTTMultiPageHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`HOST_TTT_MULTI_PAGE_ACTIVITY`。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>startTTTMultiPageActivity</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkTTTMultiPageHelper {
    public static final String HOST_TTT_MULTI_PAGE_ACTIVITY = "TTTMultiPageActivity";

    public static void startTTTMultiPageActivity(Context context, Bundle bundle) {
        if (!bundle.containsKey("url")) {
            bundle.putString("url", DeepLinkBabelHelper.getUrl(bundle));
        }
        Intent intent = new Intent(context, (Class<?>) TTTMultiPageActivity.class);
        intent.putExtras(bundle);
        context.startActivity(intent);
        JumpUtil.finishInterfaceActivity(context);
    }
}
