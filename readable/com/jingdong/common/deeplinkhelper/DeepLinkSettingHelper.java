package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.os.Bundle;
import com.jingdong.common.utils.ActivityClickReportUtils;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkSettingHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`HOST_ABOUT_ACTIVITY`、`HOST_FEEDBACK_ACTIVITY`、`HOST_MORESETTING_ACTIVITY`、`HOST_NEW_FEEDBACK_ACTIVITY`、`HOST_PLATFORM_FEEDBACK_ACTIVITY`、`HOST_PRIVACY_POLICY_PAGE`、`HOST_SET_TEXT_SCALE_MODE_PAGE`、`HOST_SET_TEXT_SCALE_MODE_TN_PAGE`。
 *
 * <h3>成员方法（8 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>startAboutActivity</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>startFeedbackActivity</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>startNewFeedBackActivity</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>startPlatformFeedBackActivity</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>startPrivacyPolicyPage</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>startSetTextScaleModePage</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>startSetTextScaleModeTNPage</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>startSettingActivity</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkSettingHelper {
    public static final String HOST_ABOUT_ACTIVITY = "aboutkactivity";
    public static final String HOST_FEEDBACK_ACTIVITY = "feedbackactivity";
    public static final String HOST_MORESETTING_ACTIVITY = "moresettingactivity";
    public static final String HOST_NEW_FEEDBACK_ACTIVITY = "newfeedbackactivity";
    public static final String HOST_PLATFORM_FEEDBACK_ACTIVITY = "platformfeedbackactivity";
    public static final String HOST_PRIVACY_POLICY_PAGE = "privacypolicypage";
    public static final String HOST_SET_TEXT_SCALE_MODE_PAGE = "settextscalemodeactivity";
    public static final String HOST_SET_TEXT_SCALE_MODE_TN_PAGE = "settextscalemodetnactivity";

    public static void startAboutActivity(Context context, Bundle bundle) {
        ActivityClickReportUtils.report(context, "aboutkactivity");
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(39))) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host("aboutkactivity").toString(), bundle);
        } else if (OKLog.D) {
            OKLog.d("DeepLinkSettingHelper startAboutActivity", "设置插件开关关闭了");
        }
    }

    public static void startFeedbackActivity(Context context, Bundle bundle) {
        ActivityClickReportUtils.report(context, "feedbackactivity");
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(39))) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host("feedbackactivity").toString(), bundle);
        } else if (OKLog.D) {
            OKLog.d("DeepLinkSettingHelper startAboutActivity", "设置插件开关关闭了");
        }
    }

    public static void startNewFeedBackActivity(Context context, Bundle bundle) {
        ActivityClickReportUtils.report(context, "newfeedbackactivity");
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(39))) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host("newfeedbackactivity").toString(), bundle);
        } else if (OKLog.D) {
            OKLog.d("DeepLinkSettingHelper startAboutActivity", "设置插件开关关闭了");
        }
    }

    public static void startPlatformFeedBackActivity(Context context, Bundle bundle) {
        ActivityClickReportUtils.report(context, "platformfeedbackactivity");
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(39))) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host("platformfeedbackactivity").toString(), bundle);
        } else if (OKLog.D) {
            OKLog.d("DeepLinkSettingHelper startAboutActivity", "设置插件开关关闭了");
        }
    }

    public static void startPrivacyPolicyPage(Context context, Bundle bundle) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(39))) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host("privacypolicypage").toString(), bundle);
        } else if (OKLog.D) {
            OKLog.d("DeepLinkSettingHelper secsettingactivity", "设置插件开关关闭了");
        }
    }

    public static void startSetTextScaleModePage(Context context, Bundle bundle) {
        ActivityClickReportUtils.report(context, "settextscalemodeactivity");
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(39))) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host("settextscalemodeactivity").toString(), bundle);
        } else if (OKLog.D) {
            OKLog.d("DeepLinkSettingHelper secsettingactivity", "设置插件开关关闭了");
        }
    }

    public static void startSetTextScaleModeTNPage(Context context, Bundle bundle) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(39))) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host("settextscalemodetnactivity").toString(), bundle);
        } else if (OKLog.D) {
            OKLog.d("DeepLinkSettingHelper secsettingactivity", "设置插件开关关闭了");
        }
    }

    public static void startSettingActivity(Context context, Bundle bundle) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(39))) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host("moresettingactivity").toString(), bundle);
        } else if (OKLog.D) {
            OKLog.d("DeepLinkSettingHelper startSettingActivity", "设置插件开关关闭了");
        }
    }
}
