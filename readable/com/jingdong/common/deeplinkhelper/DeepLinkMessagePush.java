package com.jingdong.common.deeplinkhelper;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.messagecenter.BadgeUtil;
import com.jingdong.common.messagecenter.MessageActivityUtils;
import com.jingdong.common.messagecenter.MessageTabRedCtrl;
import com.jingdong.common.utils.MessageCodeModifyControl;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkMessagePush.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>startMessageLockScreenActivity</code></td><td>3</td></tr>
 * <tr><td>2</td><td>public</td><td><code>startPushService</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkMessagePush {
    private static final String TAG = "DeepLinkMessagePush";

    public static void startMessageLockScreenActivity(Context context, Bundle bundle, int index) {
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host("messagelockscreenactivity").toString(), bundle, index);
    }

    public static void startPushService(Context context, Bundle bundle) {
        try {
            if (context instanceof Activity) {
                MessageActivityUtils.getInstance().setActivity((Activity) context);
                if (OKLog.D) {
                    OKLog.d(TAG, "context instanceof Activity");
                }
            }
            if (MessageCodeModifyControl.isAllow_DefaultNotAllow("1590-710request") && "1".equals(JDMobileConfig.getInstance().getConfig("JDMessage", "redpoint", "push_fresh", "0"))) {
                MessageTabRedCtrl.getInstance().requestMessage(12);
            }
            BadgeUtil.resetBadgeCount(context);
        } catch (Exception error11) {
            OKLog.e(TAG, error11);
        }
    }
}
