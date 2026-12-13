package com.jingdong.common.deeplinkhelper;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkShareOrderHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>startCommentPhotoActivity</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>startCommentSelectionActivity</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>startXJImageSliderActivity</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkShareOrderHelper {
    public static void startCommentPhotoActivity(Context context, Bundle bundle) {
        DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_SHARE_ORDER_COMMENT_PHOTO, bundle);
    }

    public static void startCommentSelectionActivity(Context context, Bundle bundle) {
        DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_SHARE_ORDER_COMMENT_SELECTION, bundle);
    }

    public static void startXJImageSliderActivity(Context context, Bundle bundle) {
        if (context instanceof Activity) {
            DeepLinkCommonHelper.startActivityForResult((Activity) context, DeepLinkCommonHelper.HOST_SHARE_ORDER_XJ_IMAGE_SLIDER, bundle, 105);
        } else {
            DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_SHARE_ORDER_XJ_IMAGE_SLIDER, bundle);
        }
    }
}
