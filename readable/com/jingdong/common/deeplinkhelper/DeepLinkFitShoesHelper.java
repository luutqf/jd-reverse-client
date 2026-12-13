package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.os.Bundle;
import com.jingdong.corelib.utils.Log;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkFitShoesHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>startFitShoes</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkFitShoesHelper {
    public static void startFitShoes(Context context, Bundle bundle) {
        if (Log.D) {
            Log.d("DeepLinkFitShoesHelper", "start bundle-fitshoes");
        }
        DeepLinkCommonHelper.startActivityDirect(context, "fitshoesactivity", bundle);
    }
}
