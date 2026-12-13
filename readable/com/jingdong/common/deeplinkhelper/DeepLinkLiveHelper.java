package com.jingdong.common.deeplinkhelper;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.jd.framework.json.JDJSONObject;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.common.harmony.HarmonyHelper;
import com.jingdong.common.widget.custom.livecommon.network.LivePreviewDataFetchUtils;
import com.jingdong.common.widget.custom.livecommon.util.LivePreprocessUtils;
import com.jingdong.common.widget.custom.liveplayer.util.HandlerManager;
import com.jingdong.common.widget.custom.livewidget.util.ProvidedBundleHelper;
import com.jingdong.common.widget.custom.livewidget.util.SwitchUtils;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;
import com.jingdong.sdk.oklog.OKLog;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import tv.danmaku.ijk.media.utils.MobileConfigUtil;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkLiveHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`HOST_LIVE`、`HOST_LIVE_ALL_FOLLOW`、`HOST_LIVE_LIST`、`HOST_LIVE_VIDEO_IMMERSION`。
 *
 * <h3>成员方法（32 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>onFailure</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onSuccess</code></td><td>1</td></tr>
 * <tr><td>4</td><td>private</td><td><code>closeLivePreviewOpt</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>completeLivePredictJump</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>continueToLivePredictPage</code></td><td>4</td></tr>
 * <tr><td>7</td><td>public</td><td><code>ensureLivePredictPluginAndJump</code></td><td>4</td></tr>
 * <tr><td>8</td><td>public</td><td><code>invoke</code></td><td>1</td></tr>
 * <tr><td>9</td><td>private</td><td><code>isLivePredictJumpCanceled</code></td><td>2</td></tr>
 * <tr><td>10</td><td>private</td><td><code>isLiveRoomNoUrlPrePullAheadExperiment</code></td><td>0</td></tr>
 * <tr><td>11</td><td>private</td><td><code>jump2AndroidLivePage</code></td><td>2</td></tr>
 * <tr><td>12</td><td>private</td><td><code>jump2HarmonyLivePage</code></td><td>2</td></tr>
 * <tr><td>13</td><td>public</td><td><code>jump2LivePredictPage</code></td><td>3</td></tr>
 * <tr><td>14</td><td>private</td><td><code>processPreviewThenJump</code></td><td>4</td></tr>
 * <tr><td>15</td><td>public</td><td><code>onComplete</code></td><td>1</td></tr>
 * <tr><td>16</td><td>private</td><td><code>skipLivePreviewRequest</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>startFxLiveListActivity</code></td><td>2</td></tr>
 * <tr><td>18</td><td>public</td><td><code>startLiveAllFollowListActivity</code></td><td>2</td></tr>
 * <tr><td>19</td><td>public</td><td><code>startLivePredictActivity</code></td><td>2</td></tr>
 * <tr><td>20</td><td>public</td><td><code>startLivePreviewListActivity</code></td><td>2</td></tr>
 * <tr><td>21</td><td>public</td><td><code>startLiveSearchMainActivityActivity</code></td><td>2</td></tr>
 * <tr><td>22</td><td>public</td><td><code>startPicPreviewActivity</code></td><td>2</td></tr>
 * <tr><td>23</td><td>public</td><td><code>startPicSeedActivity</code></td><td>2</td></tr>
 * <tr><td>24</td><td>public</td><td><code>startSmallVideoActivity</code></td><td>2</td></tr>
 * <tr><td>25</td><td>public</td><td><code>startVideoImmersionActivity</code></td><td>2</td></tr>
 * <tr><td>26</td><td>public</td><td><code>startVideoLiveRoomActivity</code></td><td>2</td></tr>
 * <tr><td>27</td><td>public</td><td><code>startVideoProductRecommendActivity</code></td><td>2</td></tr>
 * <tr><td>28</td><td>private</td><td><code>jump2AndroidLivePage</code></td><td>2</td></tr>
 * <tr><td>29</td><td>public</td><td><code>startLivePredictActivity</code></td><td>3</td></tr>
 * <tr><td>30</td><td>public</td><td><code>startVideoImmersionActivity</code></td><td>3</td></tr>
 * <tr><td>31</td><td>public</td><td><code>startVideoLiveRoomActivity</code></td><td>3</td></tr>
 * <tr><td>32</td><td>public</td><td><code>startVideoLiveRoomActivity</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkLiveHelper {
    public static final String HOST_LIVE = "mylive";
    public static final String HOST_LIVE_ALL_FOLLOW = "liveallfollow";
    public static final String HOST_LIVE_LIST = "jdlivelist";
    private static final String HOST_LIVE_NEW_PREDICT = "livenewpredict";
    private static final String HOST_LIVE_PREVIEW_LIST = "LivePredictList";
    private static final String HOST_LIVE_SMALLVIDEO = "LiveSmallVideo";
    public static final String HOST_LIVE_VIDEO_IMMERSION = "VideoImmersionStyleB";
    private static final String HOST_PIC_PREVIEW = "ArticlePicPreview";
    private static final String HOST_PIC_SEED = "ArticleContent";
    private static final String HOST_SEARCH = "liveSearchMain";
    private static final String HOST_VIDEO_PRODUCT_RECOMMEND = "productRecommendVideoList";
    private static final String HOST_VIDEO_RANK = "VideoRank";
    private static final String LIVE_LAZY_COMPONENT_BUNDLE = "com.jd.lib.livelazycomponent";

    /* JADX INFO: renamed from: com.jingdong.common.deeplinkhelper.DeepLinkLiveHelper$1, reason: invalid class name */
    class AnonymousClass1 implements LivePreviewDataFetchUtils.Callback {
        final /* synthetic */ Context val$context;
        final /* synthetic */ Bundle val$extras;
        final /* synthetic */ Runnable val$onComplete;

        AnonymousClass1(Context context, Bundle bundle, Runnable runnable) {
            this.val$context = context;
            this.val$extras = bundle;
            this.val$onComplete = runnable;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onSuccess$0(Context context, Bundle bundle, JDJSONObject jDJSONObject, Runnable runnable) {
            try {
                if (ProvidedBundleHelper.isPluginAvailable(context, DeepLinkLiveHelper.LIVE_LAZY_COMPONENT_BUNDLE)) {
                    DeepLinkLiveHelper.continueToLivePredictPage(context, bundle, jDJSONObject, runnable);
                } else if (jDJSONObject.optInt("status") != 0) {
                    DeepLinkLiveHelper.startVideoLiveRoomActivity(context, bundle, runnable);
                } else {
                    DeepLinkLiveHelper.ensureLivePredictPluginAndJump(context, bundle, jDJSONObject, runnable);
                }
            } catch (Exception error11) {
                OKLog.e("DeepLinkLiveHelper", "预告请求结果处理失败", error11);
                DeepLinkLiveHelper.completeLivePredictJump(runnable);
            }
        }

        @Override // com.jingdong.common.widget.custom.livecommon.network.LivePreviewDataFetchUtils.Callback
        public void onFailure(String text) {
            final Context context = this.val$context;
            final Bundle bundle = this.val$extras;
            final Runnable runnable = this.val$onComplete;
            HandlerManager.postOnMainAuto(new Runnable() { // from class: com.jingdong.common.deeplinkhelper.k
                @Override // java.lang.Runnable
                public final void run() {
                    DeepLinkLiveHelper.openLiveBridge(context, bundle, null, runnable);
                }
            });
        }

        @Override // com.jingdong.common.widget.custom.livecommon.network.LivePreviewDataFetchUtils.Callback
        public void onSuccess(@NonNull final JDJSONObject jDJSONObject) {
            final Context context = this.val$context;
            final Bundle bundle = this.val$extras;
            final Runnable runnable = this.val$onComplete;
            HandlerManager.postOnMainAuto(new Runnable() { // from class: com.jingdong.common.deeplinkhelper.j
                @Override // java.lang.Runnable
                public final void run() {
                    DeepLinkLiveHelper.AnonymousClass1.lambda$onSuccess$0(context, bundle, jDJSONObject, runnable);
                }
            });
        }
    }

    private static boolean closeLivePreviewOpt() {
        try {
            return "1".equals(JDMobileConfig.getInstance().getConfig(MobileConfigUtil.CONFIG_LIVE_ROOM, "closeLivePreviewOpt", "value", "0"));
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void completeLivePredictJump(@Nullable Runnable runnable) {
        if (runnable != null) {
            HandlerManager.postOnUIThread(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void continueToLivePredictPage(Context context, Bundle bundle, @NonNull JDJSONObject jDJSONObject, @Nullable Runnable runnable) {
        if (closeLivePreviewOpt()) {
            jump2LivePredictPage(context, bundle, runnable);
        } else {
            processPreviewThenJump(context, bundle, jDJSONObject, runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ensureLivePredictPluginAndJump(final Context context, final Bundle bundle, @Nullable final JDJSONObject jDJSONObject, @Nullable final Runnable runnable) {
        if (isLivePredictJumpCanceled(context, runnable)) {
            completeLivePredictJump(runnable);
            return;
        }
        try {
            ProvidedBundleHelper.ensurePluginAvailable(context, LIVE_LAZY_COMPONENT_BUNDLE, false, new Function1() { // from class: com.jingdong.common.deeplinkhelper.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DeepLinkLiveHelper.lambda$ensureLivePredictPluginAndJump$3(runnable, jDJSONObject, context, bundle, (Boolean) obj);
                }
            });
        } catch (Exception error11) {
            OKLog.e("DeepLinkLiveHelper", "预告插件准备失败", error11);
            completeLivePredictJump(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void openLiveBridge(Context context, Bundle bundle, JDJSONObject jDJSONObject, Runnable runnable) {
        ensureLivePredictPluginAndJump(context, bundle, jDJSONObject, runnable);
    }

    private static boolean isLivePredictJumpCanceled(Context context, @Nullable Runnable runnable) {
        if (runnable == null || !(context instanceof Activity)) {
            return false;
        }
        Activity activity = (Activity) context;
        return activity.isFinishing() || activity.isDestroyed();
    }

    private static boolean isLiveRoomNoUrlPrePullAheadExperiment() {
        return "1".equals(SwitchUtils.getLiveRoomNoUrlPrePullAheadAbTest());
    }

    private static void jump2AndroidLivePage(Context context, Bundle bundle) {
        DeepLinkUri.Builder builderHost = new DeepLinkUri.Builder().scheme("jingdong").host(HOST_LIVE);
        Bundle bundle2 = bundle != null ? bundle.getBundle("activityOptionsBundle") : null;
        String string = builderHost.toString();
        if (bundle2 != null) {
            DeepLinkDispatch.startActivityDirect(context, string, bundle, bundle2);
        } else {
            DeepLinkDispatch.startActivityDirect(context, string, bundle);
        }
    }

    private static void jump2HarmonyLivePage(Context context, Bundle bundle) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context.getPackageName(), "com.jd.jdlive.view.LiveRoomAbility"));
        intent.putExtras(bundle);
        HarmonyHelper.startHarmonyAbility(context, intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void jump2LivePredictPage(Context context, Bundle bundle, @Nullable Runnable runnable) {
        if (isLivePredictJumpCanceled(context, runnable)) {
            completeLivePredictJump(runnable);
            return;
        }
        try {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_LIVE_NEW_PREDICT).toString(), bundle);
        } catch (Exception error11) {
            OKLog.e("DeepLinkLiveHelper", "预告页面启动失败", error11);
        }
        completeLivePredictJump(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$ensureLivePredictPluginAndJump$3(Runnable runnable, JDJSONObject jDJSONObject, Context context, Bundle bundle, Boolean bool) {
        if (!bool.booleanValue()) {
            OKLog.w("DeepLinkLiveHelper", "live-lazy-component is unavailable after install");
            completeLivePredictJump(runnable);
            return null;
        }
        try {
            if (jDJSONObject == null) {
                jump2LivePredictPage(context, bundle, runnable);
            } else {
                continueToLivePredictPage(context, bundle, jDJSONObject, runnable);
            }
        } catch (Exception error11) {
            OKLog.e("DeepLinkLiveHelper", "预告插件就绪后跳转失败", error11);
            completeLivePredictJump(runnable);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startVideoLiveRoomActivity$0(WeakReference weakReference, boolean flag, Bundle bundle) {
        IMyActivity iMyActivity = (IMyActivity) weakReference.get();
        if (iMyActivity == null) {
            return;
        }
        if (flag) {
            jump2HarmonyLivePage(iMyActivity.getThisActivity(), bundle);
        } else {
            jump2AndroidLivePage(iMyActivity, bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startVideoLiveRoomActivity$1(WeakReference weakReference, Runnable runnable, boolean flag, Bundle bundle) {
        Context context = (Context) weakReference.get();
        if (context == null || isLivePredictJumpCanceled(context, runnable)) {
            completeLivePredictJump(runnable);
            return;
        }
        try {
            if (flag) {
                jump2HarmonyLivePage(context, bundle);
            } else {
                jump2AndroidLivePage(context, bundle);
            }
        } catch (Exception error11) {
            OKLog.e("DeepLinkLiveHelper", "直播页面启动失败", error11);
        }
        completeLivePredictJump(runnable);
    }

    private static void processPreviewThenJump(final Context context, Bundle bundle, @NonNull JDJSONObject jDJSONObject, @Nullable final Runnable runnable) {
        LivePreprocessUtils.processPreviewWithData(bundle, jDJSONObject, new LivePreprocessUtils.PreviewProcessCallback() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkLiveHelper.2
            @Override // com.jingdong.common.widget.custom.livecommon.util.LivePreprocessUtils.PreviewProcessCallback
            public void onComplete(Bundle bundle2) {
                DeepLinkLiveHelper.jump2LivePredictPage(context, bundle2, runnable);
            }
        });
    }

    private static boolean skipLivePreviewRequest() {
        try {
            return "1".equals(JDMobileConfig.getInstance().getConfig(MobileConfigUtil.CONFIG_LIVE_ROOM, "skipLivePreviewRequest", "value", "0"));
        } catch (Exception error11) {
            OKLog.e("DeepLinkLiveHelper", "读取预告请求降级配置失败，使用默认值", error11);
            return false;
        }
    }

    public static void startFxLiveListActivity(Context context, Bundle bundle) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(106))) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_LIVE_LIST).toString(), bundle);
        } else if (OKLog.D) {
            OKLog.d("HHH", "=> MASK_AURA_SWITCH_JDLIVELIST close");
        }
    }

    public static void startLiveAllFollowListActivity(Context context, Bundle bundle) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(106))) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_LIVE_ALL_FOLLOW).toString(), bundle);
        } else if (OKLog.D) {
            OKLog.d("HHH", "=> MASK_AURA_SWITCH_JDLIVELIST close");
        }
    }

    public static void startLivePredictActivity(Context context, Bundle bundle) {
        startLivePredictActivity(context, bundle, null);
    }

    public static void startLivePreviewListActivity(Context context, Bundle bundle) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(106))) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_LIVE_PREVIEW_LIST).toString(), bundle);
        }
    }

    public static void startLiveSearchMainActivityActivity(Context context, Bundle bundle) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(106))) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_SEARCH).toString(), bundle);
        } else if (OKLog.D) {
            OKLog.d("HHH", "=> MASK_AURA_SWITCH_JDLIVELIST close");
        }
    }

    public static void startPicPreviewActivity(Context context, Bundle bundle) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(94))) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host("ArticlePicPreview").toString(), bundle);
        }
    }

    public static void startPicSeedActivity(Context context, Bundle bundle) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(94))) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host("ArticleContent").toString(), bundle);
        }
    }

    public static void startSmallVideoActivity(Context context, Bundle bundle) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(44))) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host("LiveSmallVideo").toString(), bundle);
        }
    }

    public static void startVideoImmersionActivity(Context context, Bundle bundle) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(44))) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_LIVE_VIDEO_IMMERSION).toString(), bundle);
        }
    }

    public static void startVideoLiveRoomActivity(Context context, Bundle bundle) {
        startVideoLiveRoomActivity(context, bundle, null);
    }

    public static void startVideoProductRecommendActivity(Context context, Bundle bundle) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(44))) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host("productRecommendVideoList").toString(), bundle);
        }
    }

    private static void jump2AndroidLivePage(IMyActivity iMyActivity, Bundle bundle) {
        DeepLinkDispatch.startActivityDirect(iMyActivity.getThisActivity(), new DeepLinkUri.Builder().scheme("jingdong").host(HOST_LIVE).toString(), bundle);
    }

    public static boolean startLivePredictActivity(final Context context, final Bundle bundle, @Nullable final Runnable runnable) {
        String string;
        if (!DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(106))) {
            return false;
        }
        String string2 = null;
        if (skipLivePreviewRequest()) {
            ensureLivePredictPluginAndJump(context, bundle, null, null);
            return false;
        }
        if (bundle == null) {
            string = null;
        } else {
            try {
                string = bundle.getString("id");
            } catch (Exception error11) {
                OKLog.e("DeepLinkLiveHelper", "预告请求启动失败，使用预告页兜底", error11);
                HandlerManager.postOnMainAuto(new Runnable() { // from class: com.jingdong.common.deeplinkhelper.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        DeepLinkLiveHelper.ensureLivePredictPluginAndJump(context, bundle, null, runnable);
                    }
                });
                return true;
            }
        }
        String string3 = bundle == null ? null : bundle.getString("authorId");
        if (bundle != null) {
            string2 = bundle.getString("sku");
        }
        LivePreviewDataFetchUtils.request(string, string3, string2, new AnonymousClass1(context, bundle, runnable));
        return true;
    }

    public static void startVideoImmersionActivity(Context context, Bundle bundle, Bundle bundle2) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(44))) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_LIVE_VIDEO_IMMERSION).toString(), bundle, bundle2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void startVideoLiveRoomActivity(Context context, final Bundle bundle, @Nullable final Runnable runnable) {
        if (isLivePredictJumpCanceled(context, runnable)) {
            completeLivePredictJump(runnable);
            return;
        }
        if (!DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(33))) {
            if (OKLog.D) {
                OKLog.d("MMM", "=> MASK_AURA_SWITCH_LIVE close");
            }
            completeLivePredictJump(runnable);
        } else if (isLiveRoomNoUrlPrePullAheadExperiment()) {
            final WeakReference weakReference = new WeakReference(context);
            final boolean flag = false;
            LivePreprocessUtils.processBeforeLiveRoom(bundle, new Runnable() { // from class: com.jingdong.common.deeplinkhelper.i
                @Override // java.lang.Runnable
                public final void run() {
                    DeepLinkLiveHelper.lambda$startVideoLiveRoomActivity$1(weakReference, runnable, flag, bundle);
                }
            });
        } else {
            LivePreprocessUtils.process(bundle);
            try {
                jump2AndroidLivePage(context, bundle);
            } catch (Exception error11) {
                OKLog.e("DeepLinkLiveHelper", "直播页面启动失败", error11);
            }
            completeLivePredictJump(runnable);
        }
    }

    public static void startVideoLiveRoomActivity(IMyActivity iMyActivity, final Bundle bundle) {
        if (!DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(33))) {
            if (OKLog.D) {
                OKLog.d("MMM", "=> MASK_AURA_SWITCH_LIVE close");
            }
        } else if (!isLiveRoomNoUrlPrePullAheadExperiment()) {
            LivePreprocessUtils.process(bundle);
            jump2AndroidLivePage(iMyActivity, bundle);
        } else {
            final WeakReference weakReference = new WeakReference(iMyActivity);
            final boolean flag = false;
            LivePreprocessUtils.processBeforeLiveRoom(bundle, new Runnable() { // from class: com.jingdong.common.deeplinkhelper.f
                @Override // java.lang.Runnable
                public final void run() {
                    DeepLinkLiveHelper.lambda$startVideoLiveRoomActivity$0(weakReference, flag, bundle);
                }
            });
        }
    }
}
