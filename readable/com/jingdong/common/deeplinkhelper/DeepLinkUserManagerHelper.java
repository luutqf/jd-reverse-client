package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.os.Bundle;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.common.utils.ActivityClickReportUtils;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkUserManagerHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`HOST_USER_MANAGER`、`HOST_USER_MANAGER_ID_CARD_LIST_ACTIVITY`、`VALUE_DES_INNOVATION_LAB`。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>startCardListActivity</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>startInnovationLabActivity</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>startUserSecondActivity</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkUserManagerHelper {
    public static final String HOST_USER_MANAGER = "usersecondactivity";
    public static final String HOST_USER_MANAGER_ID_CARD_LIST_ACTIVITY = "cardlistactivity";
    public static final String VALUE_DES_INNOVATION_LAB = "innovationLab";

    public static void startCardListActivity(Context context, Bundle bundle) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(34))) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host("cardlistactivity").toString(), bundle);
        } else if (OKLog.D) {
            OKLog.d("DeepLinkSettingHelper startAboutActivity", "设置插件开关关闭了");
        }
    }

    public static void startInnovationLabActivity(Context context, Bundle bundle) {
    }

    public static void startUserSecondActivity(IMyActivity iMyActivity, Bundle bundle) {
        if (iMyActivity == null) {
            return;
        }
        ActivityClickReportUtils.report(iMyActivity.getThisActivity(), "usersecondactivity");
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(34))) {
            DeepLinkDispatch.startActivityDirect(iMyActivity.getThisActivity(), new DeepLinkUri.Builder().scheme("jingdong").host("usersecondactivity").toString(), bundle);
        } else if (OKLog.D) {
            OKLog.d("DeepLinkUserManagerHelper", "账户管理二级页关闭了");
        }
    }
}
