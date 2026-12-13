package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.os.Bundle;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkDiscoveryHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`HOST_CONTENT_COMMENTS`、`HOST_CONTENT_DISCOVERY`、`HOST_XJ_VIDEO_PAGE`。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>startContentCommentsActivity</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>startContentDiscoveryActivity</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>startXJVideoPageActivity</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkDiscoveryHelper {
    public static final String HOST_CONTENT_COMMENTS = "content_comments";
    public static final String HOST_CONTENT_DISCOVERY = "contentDiscovery";
    public static final String HOST_XJ_VIDEO_PAGE = "xjVideoPage";

    public static void startContentCommentsActivity(Context context, Bundle bundle) {
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host("content_comments").toString(), bundle);
    }

    public static void startContentDiscoveryActivity(Context context, Bundle bundle) {
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host("contentDiscovery").toString(), bundle);
    }

    public static void startXJVideoPageActivity(Context context, Bundle bundle) {
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_XJ_VIDEO_PAGE).toString(), bundle);
    }
}
