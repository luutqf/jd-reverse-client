package com.jingdong.common.deeplinkhelper;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;
import java.util.Arrays;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkMemberCodeHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`HOST_MEMBER_CODE_HOME`、`MemberCodeHosts`。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>getBundleIdFromHost</code></td><td>1</td></tr>
 * <tr><td>2</td><td>private</td><td><code>isSwitchOpen</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>startActivity</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>startActivityForResult</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkMemberCodeHelper {
    public static final String HOST_MEMBER_CODE_HOME = "MemberCodeHome";
    public static final String[] MemberCodeHosts = {HOST_MEMBER_CODE_HOME};

    private static int getBundleIdFromHost(String text) {
        return Arrays.asList(MemberCodeHosts).contains(text) ? 13 : -1;
    }

    private static boolean isSwitchOpen(int index) {
        return DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(index));
    }

    public static boolean startActivity(Context context, Bundle bundle, String text) {
        if (!isSwitchOpen(getBundleIdFromHost(text))) {
            return false;
        }
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(text).toString(), bundle);
        return true;
    }

    public static boolean startActivityForResult(Activity activity, Bundle bundle, String text, int index) {
        if (!isSwitchOpen(getBundleIdFromHost(text))) {
            return false;
        }
        DeepLinkDispatch.startActivityForResult(activity, new DeepLinkUri.Builder().scheme("jingdong").host(text).toString(), bundle, index);
        return true;
    }
}
