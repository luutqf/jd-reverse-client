package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.os.Bundle;
import com.jingdong.common.jump.JumpUtil;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkRankingListHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>startRankingListHomeActivity</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkRankingListHelper {
    private static final String h5RankListUrl = "https://pro.m.jd.com/mall/active/2AtWT3nUsYKt9uXycPVMG8XAM9fA/index.html?siteClient=wh5&siteClientVersion=2.0.0&tabId=1&subTabType=1&queryType=1&pageNum=1&tabType=1&transparent=1&fromName=productdetail_pay&babelChannel=ttt16";

    public static void startRankingListHomeActivity(Context context, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString("url", h5RankListUrl);
        JumpUtil.execJumpByDes("m", context, bundle);
    }
}
