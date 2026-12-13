package com.jingdong.common.utils;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONObject;
import com.jd.lib.message.common.MsgConfig;
import com.jd.lib.message.common.MsgLibUtils;
import com.jd.taronative.api.interfaces.network.INetWorkRequest;
import com.jingdong.app.mall.miaosha.MiaoShaPublicConstants;
import com.jingdong.app.mall.mylib.entity.LandPageInfo;
import com.jingdong.aura.provided.api.AuraInstallRequest;
import com.jingdong.common.BaseActivity;
import com.jingdong.common.deeplinkhelper.DeepLinkBabelHelper;
import com.jingdong.common.deeplinkhelper.DeepLinkCartHelper;
import com.jingdong.common.deeplinkhelper.DeepLinkCommuneHelper;
import com.jingdong.common.deeplinkhelper.DeepLinkCouponCenterHelper;
import com.jingdong.common.deeplinkhelper.DeepLinkEvaluateCenterHelper;
import com.jingdong.common.deeplinkhelper.DeepLinkJShopHomeHelper;
import com.jingdong.common.deeplinkhelper.DeepLinkLoginHelper;
import com.jingdong.common.deeplinkhelper.DeepLinkMiaoShaHelper;
import com.jingdong.common.deeplinkhelper.DeepLinkMyCouponHelper;
import com.jingdong.common.deeplinkhelper.DeepLinkOrderCenterHelper;
import com.jingdong.common.deeplinkhelper.DeeplinkProductDetailHelper;
import com.jingdong.common.deeplinkhelper.imhelper.DDParameterBuilder;
import com.jingdong.common.deeplinkhelper.imhelper.DDProvidedUtils;
import com.jingdong.common.entity.SourceEntity;
import com.jingdong.common.jump.JumpUtil;
import com.jingdong.common.jump.OpenAppJumpBuilder;
import com.jingdong.common.login.LoginUserBase;
import com.jingdong.common.messagecenter.JDDDMessageRouterUtil;
import com.jingdong.common.messagecenter.MessageCenterNotificationUtils;
import com.jingdong.common.messagecenter.NotificationMessageSummary;
import com.jingdong.common.messagecenter.RomUtil;
import com.jingdong.corelib.utils.Log;
import com.jingdong.jdsdk.auraSetting.AuraConstants;
import com.jingdong.jdsdk.constant.JshopConst;
import com.jingdong.jdsdk.utils.URLParamMap;
import com.jingdong.sdk.jdtoast.ToastUtils;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/MessageCenterLandPageUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`bundle`、`summary`。
 *
 * <h3>成员方法（41 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onFailed</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onSuccess</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>clearJDNotification</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>commodityLandingPage</code></td><td>4</td></tr>
 * <tr><td>6</td><td>public</td><td><code>couponsLandingPage</code></td><td>4</td></tr>
 * <tr><td>7</td><td>public</td><td><code>evaluationLandingPage</code></td><td>4</td></tr>
 * <tr><td>8</td><td>public</td><td><code>firstBoxLandPage</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>forwardWebActivity</code></td><td>6</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getAndResetBundle</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getAndResetSummary</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getBundle</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>hasSummary</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>isDigital</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>isOpenMainFrameActivity</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>jumpCouponCenter</code></td><td>2</td></tr>
 * <tr><td>17</td><td>public</td><td><code>jumpCouponTrade</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>jumpDongDong</code></td><td>2</td></tr>
 * <tr><td>19</td><td>public</td><td><code>jumpScanLogin</code></td><td>2</td></tr>
 * <tr><td>20</td><td>public</td><td><code>jumpToBabelActivity</code></td><td>3</td></tr>
 * <tr><td>21</td><td>public</td><td><code>jumpToCalendarPage</code></td><td>1</td></tr>
 * <tr><td>22</td><td>public</td><td><code>jumpToCouponMainActivity</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>jumpToFaxianAuthorPage</code></td><td>2</td></tr>
 * <tr><td>24</td><td>public</td><td><code>jumpToOpenApp</code></td><td>6</td></tr>
 * <tr><td>25</td><td>public</td><td><code>jumpToPushPage</code></td><td>2</td></tr>
 * <tr><td>26</td><td>public</td><td><code>jumpToPushPageAndEnterMessageCenterFirst</code></td><td>2</td></tr>
 * <tr><td>27</td><td>public</td><td><code>jumpToQuestionAndAnswerPage</code></td><td>3</td></tr>
 * <tr><td>28</td><td>public</td><td><code>jumpToSearchActivity</code></td><td>2</td></tr>
 * <tr><td>29</td><td>public</td><td><code>logisticsTrackingLandingPage</code></td><td>4</td></tr>
 * <tr><td>30</td><td>public</td><td><code>orderDetailsLandingPage</code></td><td>4</td></tr>
 * <tr><td>31</td><td>public</td><td><code>orderListLandingPage</code></td><td>2</td></tr>
 * <tr><td>32</td><td>public</td><td><code>setIsOpenMainFrameActivity</code></td><td>1</td></tr>
 * <tr><td>33</td><td>public</td><td><code>setUpgradeLandPage</code></td><td>2</td></tr>
 * <tr><td>34</td><td>public</td><td><code>shopHomePage</code></td><td>4</td></tr>
 * <tr><td>35</td><td>public</td><td><code>shoppingCartLandingPage</code></td><td>3</td></tr>
 * <tr><td>36</td><td>public</td><td><code>spikeLandingPage</code></td><td>4</td></tr>
 * <tr><td>37</td><td>private</td><td><code>startProductDetailActivity</code></td><td>3</td></tr>
 * <tr><td>38</td><td>private</td><td><code>startProductDetailActivityWithFlag</code></td><td>3</td></tr>
 * <tr><td>39</td><td>public</td><td><code>urgentPush</code></td><td>2</td></tr>
 * <tr><td>40</td><td>public</td><td><code>url2openapp</code></td><td>1</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 1 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class MessageCenterLandPageUtils {
    public static Bundle bundle = null;
    private static boolean isOpenMainFrameActivity = false;
    public static NotificationMessageSummary summary;

    /* JADX INFO: renamed from: com.jingdong.common.utils.MessageCenterLandPageUtils$1, reason: invalid class name */
    class AnonymousClass1 implements DDProvidedUtils.Callback {
        final /* synthetic */ BaseActivity val$activity;
        final /* synthetic */ Intent val$intent;
        final /* synthetic */ JSONObject val$jsonObject;

        AnonymousClass1(JSONObject json2, Intent intent, BaseActivity baseActivity) {
            this.val$jsonObject = json2;
            this.val$intent = intent;
            this.val$activity = baseActivity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onFailed$1(JSONObject json2, Intent intent, BaseActivity baseActivity) {
            try {
                JSONObject json22 = new JSONObject();
                json22.put("from", DDParameterBuilder.ACTION_BROADCAST_ENTRY_ASK);
                json22.put("body", json2);
                json22.put("pin", LoginUserBase.getUserPin());
                intent.putExtra("action", json22.toString());
                baseActivity.startActivity(intent);
            } catch (Exception unused) {
                MessageCenterLandPageUtils.firstBoxLandPage(baseActivity);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onFailed$2(final JSONObject json2, final Intent intent, final BaseActivity baseActivity) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.jingdong.common.utils.u
                @Override // java.lang.Runnable
                public final void run() {
                    MessageCenterLandPageUtils.AnonymousClass1.lambda$onFailed$1(json2, intent, baseActivity);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onSuccess$0(JSONObject json2, Intent intent, BaseActivity baseActivity) {
            try {
                JSONObject json22 = new JSONObject();
                json22.put("from", DDParameterBuilder.ACTION_BROADCAST_ENTRY_ASK);
                json22.put("body", json2);
                json22.put("pin", LoginUserBase.getUserPin());
                intent.putExtra("action", json22.toString());
                baseActivity.startActivity(intent);
            } catch (Exception unused) {
                MessageCenterLandPageUtils.firstBoxLandPage(baseActivity);
            }
        }

        @Override // com.jingdong.common.deeplinkhelper.imhelper.DDProvidedUtils.Callback
        public void onFailed() {
            Context applicationContext = this.val$activity.getApplicationContext();
            final JSONObject json2 = this.val$jsonObject;
            final Intent intent = this.val$intent;
            final BaseActivity baseActivity = this.val$activity;
            DDProvidedUtils.downLoadAura(applicationContext, new AuraInstallRequest.IOnSuccessListener() { // from class: com.jingdong.common.utils.w
                @Override // com.jingdong.aura.provided.api.AuraInstallRequest.IOnSuccessListener
                public final void onSuccess() {
                    MessageCenterLandPageUtils.AnonymousClass1.lambda$onFailed$2(json2, intent, baseActivity);
                }
            });
        }

        @Override // com.jingdong.common.deeplinkhelper.imhelper.DDProvidedUtils.Callback
        public void onSuccess() {
            Handler handler = new Handler(Looper.getMainLooper());
            final JSONObject json2 = this.val$jsonObject;
            final Intent intent = this.val$intent;
            final BaseActivity baseActivity = this.val$activity;
            handler.post(new Runnable() { // from class: com.jingdong.common.utils.v
                @Override // java.lang.Runnable
                public final void run() {
                    MessageCenterLandPageUtils.AnonymousClass1.lambda$onSuccess$0(json2, intent, baseActivity);
                }
            });
        }
    }

    public static void clearJDNotification(BaseActivity baseActivity, NotificationMessageSummary notificationMessageSummary) {
        try {
            if (RomUtil.getDevice() != 0) {
                MessageCenterNotificationUtils.clearAllNotices(baseActivity);
            } else {
                if (TextUtils.isEmpty(notificationMessageSummary.venderId)) {
                    return;
                }
                MessageCenterNotificationUtils.clearDDNotices(baseActivity, notificationMessageSummary.venderId);
            }
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }

    public static void commodityLandingPage(BaseActivity baseActivity, String text2, String text22, String text3) {
        if (baseActivity == null || TextUtils.isEmpty(text2) || TextUtils.isEmpty(text22)) {
            ToastUtils.showToastInCenter((Context) baseActivity, (byte) 1, "页面已丢失:(", 0);
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("id", text2);
        bundle2.putString("msgId", text22);
        if (TextUtils.isEmpty(text3) || !"0".equals(text3)) {
            startProductDetailActivity(baseActivity, bundle2, null);
        } else {
            bundle2.putString("fromNotice", text3);
            startProductDetailActivityWithFlag(baseActivity, bundle2, 335544320);
        }
    }

    public static void couponsLandingPage(BaseActivity baseActivity, String text2, String text22, String text3) {
        Bundle bundle2;
        String text4;
        if (baseActivity == null || TextUtils.isEmpty(text2) || TextUtils.isEmpty(text22)) {
            ToastUtils.showToastInCenter((Context) baseActivity, (byte) 1, "页面已丢失:(", 0);
            return;
        }
        if ("1".equals(text22)) {
            bundle2 = new Bundle();
            bundle2.putString("msgId", text2);
            if (TextUtils.isEmpty(text3)) {
                text3 = "";
            }
            bundle2.putString(NotificationMessageSummary.COUPONS_ID, text3);
            text4 = "N";
        } else {
            bundle2 = new Bundle();
            bundle2.putString("msgId", text2);
            if (TextUtils.isEmpty(text3)) {
                text3 = "";
            }
            bundle2.putString(NotificationMessageSummary.COUPONS_ID, text3);
            text4 = "D";
        }
        bundle2.putString(AuraConstants.MESSAGE_COUPON_TYPE_FROM_NOTICE, text4);
        JumpUtil.execJumpByDes(JumpUtil.VALUE_DES_COUPON, baseActivity, bundle2);
    }

    public static void evaluationLandingPage(BaseActivity baseActivity, String text2, String text22, String text3) {
        if (baseActivity == null || TextUtils.isEmpty(text2) || TextUtils.isEmpty(text22)) {
            ToastUtils.showToastInCenter((Context) baseActivity, (byte) 1, "页面已丢失:(", 0);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("orderId", text2);
        intent.putExtra("msgId", text22);
        intent.putExtra("com.360buy:navigationDisplayFlag", -1);
        if (TextUtils.isEmpty(text3) || !"0".equals(text3)) {
            DeepLinkEvaluateCenterHelper.startEvaluateUnite(baseActivity, intent.getExtras());
        } else {
            intent.putExtra("fromNotice", text3);
            DeepLinkEvaluateCenterHelper.startEvaluateUnite(baseActivity, intent.getExtras(), 335544320, "");
        }
    }

    public static void firstBoxLandPage(BaseActivity baseActivity) {
        if (baseActivity == null) {
            return;
        }
        JumpMessageActivityUtil.jumpToMessageCenter(baseActivity);
    }

    public static void forwardWebActivity(BaseActivity baseActivity, String text2, boolean flag, boolean flag12, String text22, String text3) {
        if (baseActivity == null || TextUtils.isEmpty(text2)) {
            ToastUtils.showToastInCenter((Context) baseActivity, (byte) 1, "页面已丢失:(", 0);
        } else {
            jumpToOpenApp(baseActivity, url2openapp(text2), flag, flag12, text22, text3);
        }
    }

    public static Bundle getAndResetBundle() {
        Bundle bundle2 = bundle;
        bundle = null;
        return bundle2;
    }

    public static NotificationMessageSummary getAndResetSummary() {
        NotificationMessageSummary notificationMessageSummary = summary;
        summary = null;
        return notificationMessageSummary;
    }

    public static Bundle getBundle() {
        return bundle;
    }

    public static boolean hasSummary() {
        return summary != null;
    }

    public static boolean isDigital(String text2) {
        try {
            Integer.valueOf(text2);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean isOpenMainFrameActivity() {
        return isOpenMainFrameActivity;
    }

    public static void jumpCouponCenter(BaseActivity baseActivity, String text2) {
        if (baseActivity == null || TextUtils.isEmpty(text2) || !isDigital(text2)) {
            ToastUtils.showToastInCenter((Context) baseActivity, (byte) 1, "页面已丢失:(", 0);
        } else {
            DeepLinkCouponCenterHelper.startCouponCenterByTab(baseActivity, "", Integer.parseInt(text2));
        }
    }

    public static void jumpCouponTrade(BaseActivity baseActivity) {
        if (baseActivity == null) {
            return;
        }
        DeepLinkCouponCenterHelper.startMarketHistory(baseActivity);
    }

    public static void jumpDongDong(BaseActivity baseActivity, String text2) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(baseActivity, "mix.ActivityShadow"));
        try {
            JSONObject json2 = new JSONObject(text2);
            if (!TextUtils.isEmpty(json2.optString(INetWorkRequest.DownloadRequest.STRATEGY_MIX))) {
                JDDDMessageRouterUtil.openMixChat(baseActivity, text2);
            } else if (TextUtils.isEmpty(json2.optString("venderId"))) {
                firstBoxLandPage(baseActivity);
            } else {
                DDProvidedUtils.isBundlePrepared(new AnonymousClass1(json2, intent, baseActivity));
            }
        } catch (Exception unused) {
            firstBoxLandPage(baseActivity);
        }
    }

    public static void jumpScanLogin(Activity activity, String text2) {
        Bundle bundle2 = new Bundle();
        bundle2.putString("key", text2);
        DeepLinkLoginHelper.startScanLoginActivity(activity, bundle2, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
    }

    public static void jumpToBabelActivity(BaseActivity baseActivity, String text2, String text22) {
        int index = 0;
        if (baseActivity == null || TextUtils.isEmpty(text2)) {
            ToastUtils.showToastInCenter((Context) baseActivity, (byte) 1, "页面已丢失:(", 0);
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("activityId", text2);
        if (!TextUtils.isEmpty(text22) && "0".equals(text22)) {
            bundle2.putString("fromNotice", text22);
            index = 335544320;
        }
        DeepLinkBabelHelper.startBabelActivity(baseActivity, bundle2, index);
    }

    public static void jumpToCalendarPage(BaseActivity baseActivity) {
        if (baseActivity == null) {
            return;
        }
        JumpUtil.execJumpByDes("JDReminder", baseActivity, null);
    }

    public static void jumpToCouponMainActivity(BaseActivity baseActivity) {
        if (baseActivity == null) {
            return;
        }
        DeepLinkMyCouponHelper.startFetchListActivity(baseActivity);
    }

    public static void jumpToFaxianAuthorPage(BaseActivity baseActivity, String text2) {
        if (baseActivity == null || TextUtils.isEmpty(text2)) {
            ToastUtils.showToastInCenter((Context) baseActivity, (byte) 1, "页面已丢失:(", 0);
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("authorId", text2);
        JumpUtil.execJumpByDes(JumpUtil.VALUE_DES_FAXIAN_AUTHOR, baseActivity, bundle2);
    }

    public static void jumpToOpenApp(BaseActivity baseActivity, String text2, boolean flag, boolean flag12, String text22, String text3) {
        if (baseActivity == null || TextUtils.isEmpty(text2)) {
            ToastUtils.showToastInCenter((Context) baseActivity, (byte) 1, "页面已丢失:(", 0);
            return;
        }
        Uri uri = Uri.parse(text2);
        try {
            JSONObject json2 = new JSONObject();
            json2.put("msgId", text22);
            json2.put("businessType", text3);
            json2.put("url", text2);
            JSONObject jsonObjectString2JsonObject = JumpUtil.string2JsonObject(uri.getQueryParameter("params"), uri);
            String strOptString = jsonObjectString2JsonObject.optString("des");
            Log.d("MessageDes", strOptString);
            if (flag12) {
                if (!strOptString.equalsIgnoreCase("JdStatPrefs")) {
                    if (strOptString.equalsIgnoreCase(JumpUtil.VAULE_DES_GET_COUPON)) {
                    }
                }
                jsonObjectString2JsonObject.put("des", JumpUtil.VALUE_DES_MESSAGE_M);
                jsonObjectString2JsonObject.put("msg", json2.toString());
                String text4 = "openApp.jdMobile://virtual?params=" + jsonObjectString2JsonObject.toString();
                Log.d("MessagePage", text4);
                OpenAppJumpBuilder.Builder builder = new OpenAppJumpBuilder.Builder(Uri.parse(text4));
                if (flag) {
                    builder.sourceValue("fromNotice");
                }
                builder.build().jump(baseActivity);
                return;
            }
        } catch (Exception error11) {
            new MessageCommonMonitor("JumpToOpenApp").setLevel("L0").setMsg("JumpUrl:" + text2).setTask(error11).postMonitor();
        }
        OpenAppJumpBuilder.Builder builder2 = new OpenAppJumpBuilder.Builder(uri);
        if (flag) {
            builder2.sourceValue("fromNotice");
        }
        builder2.build().jump(baseActivity);
    }

    public static void jumpToPushPage(BaseActivity baseActivity, NotificationMessageSummary notificationMessageSummary) {
        String text2 = notificationMessageSummary == null ? "0" : notificationMessageSummary.landPageId;
        try {
            LandPageInfo.LandPageEnum landType = LandPageInfo.LandPageEnum.getLandType(MsgLibUtils.ofInt(text2, -1));
            if (MsgConfig.isConfigOpen("PushJumpPage", "UnJump" + text2)) {
                firstBoxLandPage(baseActivity);
            } else if (LandPageInfo.dispatchPushJump(baseActivity, text2, notificationMessageSummary, "0")) {
                new MessageCommonMonitor("JumpToPushPageOld").setLevel("L1").setType("PageId:" + text2).setMsg(notificationMessageSummary.toJSONString()).postMonitor();
            } else if (landType == null || !landType.dispatchJump(baseActivity, notificationMessageSummary, "0")) {
                new MessageCommonMonitor("JumpToPushPage").setLevel("L1").setType("PageId:" + text2).setMsg(notificationMessageSummary.toJSONString()).postMonitor();
                firstBoxLandPage(baseActivity);
            }
            if (MsgLibUtils.log()) {
                MsgLibUtils.logD("PushJumpPage", "JumpPageId: " + text2 + "\t" + JDJSON.toJSONString(notificationMessageSummary));
            }
        } catch (Throwable error2) {
            new MessageCommonMonitor("JumpToPushPage").setLevel("L0").setType("PageId:" + text2).setTask(error2).postMonitor();
            firstBoxLandPage(baseActivity);
        }
    }

    public static void jumpToPushPageAndEnterMessageCenterFirst(BaseActivity baseActivity, NotificationMessageSummary notificationMessageSummary) {
        jumpToPushPage(baseActivity, notificationMessageSummary);
    }

    public static void jumpToQuestionAndAnswerPage(BaseActivity baseActivity, String text2, String text22) {
        if (baseActivity == null || TextUtils.isEmpty(text2) || TextUtils.isEmpty(text22)) {
            ToastUtils.showToastInCenter((Context) baseActivity, (byte) 1, "页面已丢失:(", 0);
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString(DeepLinkCommuneHelper.PRODUCT_ID, text2);
        bundle2.putString(DeepLinkCommuneHelper.QUESTION_ID, text22);
        DeepLinkCommuneHelper.startCommuneDetail(baseActivity, bundle2);
    }

    public static void jumpToSearchActivity(BaseActivity baseActivity, String text2) {
        if (baseActivity == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        boolean zIsEmpty = TextUtils.isEmpty(text2);
        bundle2.putString("from", "search");
        if (zIsEmpty) {
            text2 = "特产";
        }
        bundle2.putString("keyWord", text2);
        JumpUtil.execJumpByDes(JumpUtil.VAULE_DES_PRODUCT_LIST, baseActivity, bundle2);
    }

    public static void logisticsTrackingLandingPage(BaseActivity baseActivity, String text2, String text22, String text3) {
        if (baseActivity == null || TextUtils.isEmpty(text2) || TextUtils.isEmpty(text22)) {
            ToastUtils.showToastInCenter((Context) baseActivity, (byte) 1, "页面已丢失:(", 0);
        } else {
            DeepLinkOrderCenterHelper.startLogisticsForMessage(baseActivity, text2, text22, text3, 335544320);
        }
    }

    public static void orderDetailsLandingPage(BaseActivity baseActivity, String text2, String text22, String text3) {
        if (baseActivity == null || TextUtils.isEmpty(text2) || TextUtils.isEmpty(text22)) {
            ToastUtils.showToastInCenter((Context) baseActivity, (byte) 1, "页面已丢失:(", 0);
        } else {
            DeepLinkOrderCenterHelper.startOrderDetailWithFlags(baseActivity, text2, text22, text3, 335544320);
        }
    }

    public static void orderListLandingPage(BaseActivity baseActivity, String text2) {
        if (baseActivity == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        if (TextUtils.isEmpty(text2) || !"0".equals(text2)) {
            DeepLinkOrderCenterHelper.startOrderList(baseActivity);
        } else {
            DeepLinkOrderCenterHelper.startOrderList(baseActivity, bundle2, 335544320);
        }
    }

    public static void setIsOpenMainFrameActivity(boolean flag) {
        isOpenMainFrameActivity = flag;
    }

    public static void setUpgradeLandPage(BaseActivity baseActivity, String text2) {
        if (baseActivity == null || TextUtils.isEmpty(text2)) {
            ToastUtils.showToastInCenter((Context) baseActivity, (byte) 1, "页面已丢失:(", 0);
            return;
        }
        URLParamMap uRLParamMap = new URLParamMap();
        uRLParamMap.put("to", text2);
        CommonBridge.forwardWebActivityJugeNF(baseActivity, "to", uRLParamMap, false);
    }

    public static void shopHomePage(BaseActivity baseActivity, String text2, String text22, String text3) {
        if (baseActivity == null || TextUtils.isEmpty(text2)) {
            ToastUtils.showToastInCenter((Context) baseActivity, (byte) 1, "页面已丢失:(", 0);
            return;
        }
        Intent intent = new Intent();
        JSONObject json2 = new JSONObject();
        try {
            json2.put("venderId", text22);
            json2.put("shopId", text2);
        } catch (JSONException error11) {
            error11.printStackTrace();
        }
        if (!TextUtils.isEmpty(text3) && "0".equals(text3)) {
            intent.putExtra("fromNotice", text3);
            intent.addFlags(335544320);
        }
        intent.putExtra(JshopConst.INTENT_BRAND_JSON, json2.toString());
        DeepLinkJShopHomeHelper.gotoJShopHome(baseActivity, intent.getExtras());
    }

    public static void shoppingCartLandingPage(BaseActivity baseActivity, String text2, String text22) {
        if (baseActivity == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("locationSkuId", text2);
        bundle2.putString("locationSkuPrice", text22);
        DeepLinkCartHelper.startCartMainUseFlag(baseActivity, bundle2, 335544320);
    }

    public static void spikeLandingPage(BaseActivity baseActivity, String text2, String text22, String text3) {
        if (baseActivity == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        if (MsgLibUtils.ofInt(text2, Integer.MIN_VALUE) != Integer.MIN_VALUE) {
            bundle2.putInt(MiaoShaPublicConstants.KEY_GID, Integer.parseInt(text2));
        }
        long jOfLong = MsgLibUtils.ofLong(text22, Integer.MIN_VALUE);
        if (jOfLong != -2147483648L) {
            bundle2.putLong("productId", jOfLong);
        }
        DeepLinkMiaoShaHelper.startMiaoShaList(baseActivity, bundle2);
    }

    private static void startProductDetailActivity(Context context, Bundle bundle2, SourceEntity sourceEntity) {
        if (context == null || bundle2 == null) {
            return;
        }
        if (sourceEntity != null) {
            bundle2.putSerializable("source", sourceEntity);
        }
        if (!TextUtils.isEmpty(bundle2.getString("clickUrl"))) {
            bundle2.putString("targetUrl", bundle2.getString("clickUrl"));
        }
        DeeplinkProductDetailHelper.startProductDetail(context, bundle2);
    }

    private static void startProductDetailActivityWithFlag(Context context, Bundle bundle2, int index) {
        if (context == null || bundle2 == null) {
            return;
        }
        DeeplinkProductDetailHelper.startProductDetailWithFlag(context, bundle2, index);
    }

    public static void urgentPush(BaseActivity baseActivity, String text2) {
        baseActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(text2)));
    }

    public static String url2openapp(String text2) {
        StringBuilder sb2 = new StringBuilder("openApp.jdMobile://virtual?params=");
        JDJSONObject jDJSONObject = new JDJSONObject();
        jDJSONObject.put("category", (Object) "jump");
        jDJSONObject.put("des", (Object) "JdStatPrefs");
        jDJSONObject.put("url", (Object) text2);
        sb2.append(jDJSONObject.toJSONString());
        return sb2.toString();
    }

    public static void virtualBusinessLandingPage(BaseActivity baseActivity, String text2, String text22) {
        if (baseActivity == null || TextUtils.isEmpty(text2) || TextUtils.isEmpty(text22)) {
            ToastUtils.showToastInCenter((Context) baseActivity, (byte) 1, "页面已丢失:(", 0);
            return;
        }
        int index = Integer.parseInt(text22);
        Bundle bundle2 = new Bundle();
        bundle2.putString("orderId", text2);
        bundle2.putInt("orderType", index);
        JumpUtil.execJumpByDes(JumpUtil.VALUE_DES_VIRTUAL_BUSINESS, baseActivity, bundle2);
    }
}
