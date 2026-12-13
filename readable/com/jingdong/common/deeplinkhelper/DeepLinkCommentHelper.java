package com.jingdong.common.deeplinkhelper;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;
import java.util.Arrays;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkCommentHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`EVALUATE_CENTER`、`HOST_COMMENT_EDITOR_XJ`、`SHARE_ORDER`、`HOST_COMMENT_REPORT`、`HOST_COMMENT_EDITOR`、`EvaluateHosts`、`HOST_COMMENT_LIST`、`ShareOrderHosts`。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>getBundleIdFromHost</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>handleCommentEditHost</code></td><td>2</td></tr>
 * <tr><td>3</td><td>private</td><td><code>isSwitchOpen</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>startCommentPage</code></td><td>3</td></tr>
 * <tr><td>5</td><td>public</td><td><code>startCommentPageForResult</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkCommentHelper {
    public static final int EVALUATE_CENTER = 21;
    public static final String HOST_COMMENT_EDITOR_XJ = "commentEditorXJ";
    public static final int SHARE_ORDER = 83;
    public static final String HOST_COMMENT_REPORT = "evaluateReport";
    public static final String HOST_COMMENT_EDITOR = "commentEditor";
    public static final String[] EvaluateHosts = {HOST_COMMENT_REPORT, HOST_COMMENT_EDITOR};
    public static final String HOST_COMMENT_LIST = "commentList";
    public static final String[] ShareOrderHosts = {HOST_COMMENT_LIST};

    private static int getBundleIdFromHost(String text) {
        if (Arrays.asList(EvaluateHosts).contains(text)) {
            return 21;
        }
        return Arrays.asList(ShareOrderHosts).contains(text) ? 83 : -1;
    }

    public static boolean handleCommentEditHost(Context context, Bundle bundle) {
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_COMMENT_EDITOR_XJ).toString(), bundle);
        return true;
    }

    private static boolean isSwitchOpen(int index) {
        return DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(index));
    }

    public static boolean startCommentPage(Context context, Bundle bundle, String text) {
        if (!isSwitchOpen(getBundleIdFromHost(text))) {
            return false;
        }
        if (text.equals(HOST_COMMENT_EDITOR)) {
            return handleCommentEditHost(context, bundle);
        }
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(text).toString(), bundle);
        return true;
    }

    public static boolean startCommentPageForResult(Activity activity, Bundle bundle, String text, int index) {
        if (!isSwitchOpen(getBundleIdFromHost(text))) {
            return false;
        }
        DeepLinkDispatch.startActivityForResult(activity, new DeepLinkUri.Builder().scheme("jingdong").host(text).toString(), bundle, index);
        return true;
    }
}
