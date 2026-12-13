package com.jingdong.common.deeplinkhelper;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.jingdong.app.mall.bundle.evaluatecore.utils.Jump;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.jdsdk.utils.SerializableContainer;
import com.jingdong.jdsdk.utils.URLParamMap;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkEvaluateCenterHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`ALL_EXCLUDE_AFTER_COMMENT`、`EXTRA_CHECK_STATUS`、`EXTRA_COMMENT_SHOW_TYPE`、`ONLY_AFTER_COMMENT`、`ONLY_CAR`、`ONLY_SERVICE`、`ONLY_SHARE_PIC`、`SHARE_ORDER_NEW_CENTER`。
 *
 * <h3>成员方法（19 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>jumpListDowngrade</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>jumpM</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>startCommentInputActivity</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>startCommentListActivity</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>startCommentPhotoActivity</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>startCommentReportDetail</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>startCommentSecondReplyActivity</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>startEvaluateAgain</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>startEvaluateCenter</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>startEvaluateCenterFromOpenApp</code></td><td>2</td></tr>
 * <tr><td>11</td><td>public</td><td><code>startEvaluateDetail</code></td><td>2</td></tr>
 * <tr><td>12</td><td>public</td><td><code>startEvaluateDetailForResult</code></td><td>3</td></tr>
 * <tr><td>13</td><td>public</td><td><code>startEvaluateEdit</code></td><td>2</td></tr>
 * <tr><td>14</td><td>public</td><td><code>startEvaluateEditForResult</code></td><td>3</td></tr>
 * <tr><td>15</td><td>public</td><td><code>startEvaluateUnite</code></td><td>2</td></tr>
 * <tr><td>16</td><td>public</td><td><code>startEvaluateUniteForResult</code></td><td>3</td></tr>
 * <tr><td>17</td><td>public</td><td><code>startEvaluationRegister</code></td><td>2</td></tr>
 * <tr><td>18</td><td>public</td><td><code>startUgcContentActivity</code></td><td>2</td></tr>
 * <tr><td>19</td><td>public</td><td><code>startEvaluateUnite</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkEvaluateCenterHelper {
    public static final int ALL_EXCLUDE_AFTER_COMMENT = 0;
    public static final String EXTRA_CHECK_STATUS = "checkSkuStatus";
    public static final String EXTRA_COMMENT_SHOW_TYPE = "EXTRA_COMMENT_SHOW_TYPE";
    public static final int ONLY_AFTER_COMMENT = 2;
    public static final int ONLY_CAR = 4;
    public static final int ONLY_SERVICE = 3;
    public static final int ONLY_SHARE_PIC = 1;
    public static final String SHARE_ORDER_NEW_CENTER = "shareOrderNewCenter";

    private static boolean jumpListDowngrade() {
        return TextUtils.equals("1", JDMobileConfig.getInstance().getConfig("JDCommune", "switcher", "jumpListDowngrade", "0"));
    }

    private static void jumpM(Context context, String text2) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        URLParamMap uRLParamMap = new URLParamMap();
        uRLParamMap.put("to", text2);
        Bundle bundle = new Bundle();
        SerializableContainer serializableContainer = new SerializableContainer();
        serializableContainer.setMap(uRLParamMap);
        bundle.putSerializable("urlParamMap", serializableContainer);
        bundle.putString("urlAction", "to");
        DeepLinkCommonHelper.startWebActivity(context, bundle, true);
    }

    public static void startCommentInputActivity(Context context, Bundle bundle) {
    }

    public static void startCommentListActivity(Context context, Bundle bundle) {
        DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_SHARE_ORDER_COMMENT_LIST, bundle);
    }

    public static void startCommentPhotoActivity(Context context, Bundle bundle) {
        DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_SHARE_ORDER_COMMENT_PHOTO, bundle);
    }

    public static void startCommentReportDetail(Context context, Bundle bundle) {
        DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_SHARE_ORDER_REPORT_DETAIL, bundle);
    }

    public static void startCommentSecondReplyActivity(Context context, Bundle bundle) {
        DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_EVALUATE_SECOND_REPLY, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void startEvaluateAgain(Context context, Bundle bundle) {
        if (!(context instanceof IMyActivity)) {
            if (OKLog.D) {
                OKLog.e("DeepLinkEvaluateCenterHelper", "跳转评价晒单页面失败，详细信息请查看DeepLinkEvaluateCenterHelper类");
            }
        } else {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putString(EXTRA_CHECK_STATUS, "1");
            bundle.putInt(EXTRA_COMMENT_SHOW_TYPE, 2);
            DeepLinkCommonHelper.startActivityDirectNeedLogin((IMyActivity) context, DeepLinkCommonHelper.HOST_EVALUATE_COMMENT_FLOOR, bundle, "");
        }
    }

    public static void startEvaluateCenter(Context context, Bundle bundle) {
        Jump.startEvaluateCenter(context, null);
    }

    public static void startEvaluateCenterFromOpenApp(Context context, Bundle bundle) {
        if (bundle == null) {
            startEvaluateCenter(context, null);
            return;
        }
        String string = bundle.getString("commentType");
        if ("1".equals(string) || "3".equals(string) || "4".equals(string)) {
            startEvaluateEdit(context, bundle);
        } else if ("2".equals(string)) {
            startEvaluateAgain(context, bundle);
        } else {
            startEvaluateCenter(context, bundle);
        }
    }

    public static void startEvaluateDetail(Context context, Bundle bundle) {
        if (bundle == null || !"1".equals(bundle.getString("jumpRateList")) || jumpListDowngrade()) {
            DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_EVALUATE_DETAIL_ACTIVITY, bundle);
        } else {
            DeepLinkCommentHelper.startCommentPage(context, bundle, DeepLinkCommentHelper.HOST_COMMENT_LIST);
        }
    }

    public static void startEvaluateDetailForResult(Context context, Bundle bundle, int index) {
        if (!(context instanceof Activity)) {
            if (OKLog.D) {
                OKLog.e("DeepLinkEvaluateCenterHelper", "跳转评价晒单页面失败，详细信息请查看DeepLinkEvaluateCenterHelper类");
            }
        } else if (bundle == null || !"1".equals(bundle.getString("jumpRateList")) || jumpListDowngrade()) {
            DeepLinkCommonHelper.startActivityForResult((Activity) context, DeepLinkCommonHelper.HOST_EVALUATE_DETAIL_ACTIVITY, bundle, index);
        } else {
            DeepLinkCommentHelper.startCommentPage(context, bundle, DeepLinkCommentHelper.HOST_COMMENT_LIST);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void startEvaluateEdit(Context context, Bundle bundle) {
        int index;
        if (!(context instanceof IMyActivity)) {
            if (OKLog.D) {
                OKLog.e("DeepLinkEvaluateCenterHelper", "跳转评价晒单页面失败，详细信息请查看DeepLinkEvaluateCenterHelper类");
                return;
            }
            return;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString(EXTRA_CHECK_STATUS, "1");
        String string = bundle.getString("commentType");
        if (TextUtils.equals(string, "3")) {
            index = 1;
        } else if (TextUtils.equals(string, "2")) {
            index = 2;
        } else {
            index = TextUtils.equals(string, "4") ? 3 : 0;
        }
        bundle.putInt(EXTRA_COMMENT_SHOW_TYPE, index);
        if (!bundle.containsKey("requestCode")) {
            DeepLinkCommonHelper.startActivityDirectNeedLogin((IMyActivity) context, DeepLinkCommonHelper.HOST_EVALUATE_COMMENT_FLOOR, bundle, "");
            return;
        }
        int index12 = 404;
        try {
            index12 = bundle.getInt("requestCode", 404);
        } catch (Exception unused) {
            if (OKLog.D) {
                OKLog.e("requestCode", "requestCode不是整数");
            }
        }
        DeepLinkCommonHelper.startActivityForResultNeedLogin((IMyActivity) context, DeepLinkCommonHelper.HOST_EVALUATE_COMMENT_FLOOR, bundle, index12, "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void startEvaluateEditForResult(Context context, Bundle bundle, int index) {
        int index12;
        if (!(context instanceof IMyActivity)) {
            if (OKLog.D) {
                OKLog.e("DeepLinkEvaluateCenterHelper", "跳转评价晒单页面失败，详细信息请查看DeepLinkEvaluateCenterHelper类");
                return;
            }
            return;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString(EXTRA_CHECK_STATUS, "1");
        String string = bundle.getString("commentType");
        if (TextUtils.equals(string, "3")) {
            index12 = 1;
        } else if (TextUtils.equals(string, "2")) {
            index12 = 2;
        } else {
            index12 = TextUtils.equals(string, "4") ? 3 : 0;
        }
        bundle.putInt(EXTRA_COMMENT_SHOW_TYPE, index12);
        DeepLinkCommonHelper.startActivityForResultNeedLogin((IMyActivity) context, DeepLinkCommonHelper.HOST_EVALUATE_COMMENT_FLOOR, bundle, index, "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void startEvaluateUnite(Context context, Bundle bundle) {
        if (context instanceof IMyActivity) {
            DeepLinkCommonHelper.startActivityDirectNeedLogin((IMyActivity) context, DeepLinkCommonHelper.HOST_EVALUATE_ACTIVITY, bundle, "");
        } else if (OKLog.D) {
            OKLog.e("DeepLinkEvaluateCenterHelper", "跳转评价晒单页面失败，详细信息请查看DeepLinkEvaluateCenterHelper类");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void startEvaluateUniteForResult(Context context, Bundle bundle, int index) {
        if (context instanceof IMyActivity) {
            DeepLinkCommonHelper.startActivityForResultNeedLogin((IMyActivity) context, DeepLinkCommonHelper.HOST_EVALUATE_ACTIVITY, bundle, index, "");
        } else if (OKLog.D) {
            OKLog.e("DeepLinkEvaluateCenterHelper", "跳转评价晒单页面失败，详细信息请查看DeepLinkEvaluateCenterHelper类");
        }
    }

    public static void startEvaluationRegister(Context context, Bundle bundle) {
        String string = bundle.getString("url");
        boolean flag = bundle.getBoolean("isTitleBarGone", true);
        URLParamMap uRLParamMap = new URLParamMap();
        if (!TextUtils.isEmpty(string)) {
            uRLParamMap.put("to", string);
        }
        Bundle bundle2 = new Bundle();
        SerializableContainer serializableContainer = new SerializableContainer();
        serializableContainer.setMap(uRLParamMap);
        bundle2.putSerializable("urlParamMap", serializableContainer);
        bundle2.putString("urlAction", "to");
        bundle2.putBoolean("isTopBarGone", flag);
        DeepLinkCommonHelper.startWebActivity(context, bundle2, true);
    }

    public static void startUgcContentActivity(Context context, Bundle bundle) {
        DeepLinkCommonHelper.startActivityDirect(context, "shareOrderUgcContent", bundle);
    }

    public static void startEvaluateUnite(Context context, Bundle bundle, int index, String text2) {
        DeepLinkCommonHelper.startActivity(context, DeepLinkCommonHelper.HOST_EVALUATE_ACTIVITY, bundle, true, index, true, text2);
    }
}
