package com.jingdong.common.utils.personal.platform.floorframe.tn;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.CallSuper;
import com.google.gson.JsonObject;
import com.jd.lib.personal.core.tn.PersonalTNPageManager;
import com.jd.silk.api.PreloadHelper;
import com.jd.taronative.api.TNContainerConfig;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.amon.router.annotation.AnnoConst;
import com.jingdong.common.entity.personal.tn.MarketTNDataEntity;
import com.jingdong.common.entity.personal.tn.MarketTNFloorEntity;
import com.jingdong.common.entity.personal.tn.TNConfigEntity;
import com.jingdong.common.tn.TNViewConstants;
import com.jingdong.common.utils.DeepDarkChangeManager;
import com.jingdong.common.utils.PersonalSwitchManager;
import com.jingdong.common.utils.monitor.core.CoreMonitorHelper;
import com.jingdong.common.utils.personal.dark.PersonalDarkHelper;
import com.jingdong.common.utils.personal.fold.PersonalFoldManager;
import com.jingdong.common.utils.personal.platform.floorframe.base.BaseMarketFloorData;
import com.jingdong.common.utils.personal.platform.floorframe.protocol.OnBaseConfigurationChangeListener;
import com.jingdong.common.utils.text.OnTextScaleModeChangeListener;
import com.jingdong.common.utils.text.TextScaleModeHelper;
import com.jingdong.common.weight.tnImpl.CommonTNInfo;
import com.jingdong.common.weight.tnImpl.CommonTNLoadCallBack;
import com.jingdong.common.weight.tnImpl.NewCommonTNView;
import com.jingdong.sdk.aac.model.BaseViewModel;
import com.jingdong.sdk.aac.navigator.BaseNavigator;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.sdk.platform.base.BaseViewHolder;
import com.jingdong.sdk.platform.floor.BaseFloor;
import com.jingdong.sdk.platform.floor.entity.BaseFloorData;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/personal/platform/floorframe/tn/NewMarketTNFloor.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`SUB_TAG`。
 *
 * <h3>成员方法（20 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>handleTNException</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>handleTNExceptionReportNew</code></td><td>4</td></tr>
 * <tr><td>3</td><td>private</td><td><code>reportFirstScreenCost</code></td><td>3</td></tr>
 * <tr><td>4</td><td>private</td><td><code>reportPreloadHitRate</code></td><td>4</td></tr>
 * <tr><td>5</td><td>private</td><td><code>setTnView</code></td><td>1</td></tr>
 * <tr><td>6</td><td>protected</td><td><code>canSetBg</code></td><td>0</td></tr>
 * <tr><td>7</td><td>protected</td><td><code>createNavigator</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getTnView</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getViewModelClass</code></td><td>0</td></tr>
 * <tr><td>10</td><td>protected</td><td><code>initView</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>onBaseConfigurationChanged</code></td><td>1</td></tr>
 * <tr><td>12</td><td>protected</td><td><code>onCreatedView</code></td><td>1</td></tr>
 * <tr><td>13</td><td>protected</td><td><code>onDestroyView</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>onTextScaleModeChanged</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>onUIModeChanged</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>showData</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>onLoadFail</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>onLoadSuccess</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>updateExtra</code></td><td>0</td></tr>
 * <tr><td>20</td><td>protected</td><td><code>onCreatedView</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public abstract class NewMarketTNFloor<K extends BaseFloorData, V extends MarketTNFloorEntity, VM extends BaseViewModel, N extends BaseNavigator> extends BaseFloor<K, V, VM, N> implements OnBaseConfigurationChangeListener, DeepDarkChangeManager.OnUIModeChangeListener, OnTextScaleModeChangeListener {

    @NotNull
    public static final String SUB_TAG = "CommonTNView";

    @Nullable
    private JSONObject cacheObject;

    @Nullable
    private Boolean needForceUpdate;

    @Nullable
    private NewCommonTNView tnView;

    public NewMarketTNFloor(@Nullable Context context, @Nullable K k11, @Nullable String text2, @Nullable ViewGroup viewGroup) {
        super(context, k11, text2, viewGroup);
        this.needForceUpdate = Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleTNException() {
        hideFloor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleTNExceptionReportNew(String type, String templateId, String floorId, Throwable throwable) {
        CoreMonitorHelper.handleTNExceptionReport(getContext(), type, templateId, floorId, throwable);
    }

    static /* synthetic */ void handleTNExceptionReportNew$default(NewMarketTNFloor newMarketTNFloor, String text2, String text22, String text3, Throwable error2, int index, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleTNExceptionReportNew");
        }
        if ((index & 8) != 0) {
            error2 = null;
        }
        newMarketTNFloor.handleTNExceptionReportNew(text2, text22, text3, error2);
    }

    private final void reportFirstScreenCost(String templateId, String refId, String isCache) {
        try {
            if (!PersonalSwitchManager.personalTNFirstScreenCostDegrade() && PersonalTNPageManager.INSTANCE.isPreloadTarget(templateId) && Intrinsics.areEqual(isCache, "1")) {
                NewCommonTNView newCommonTNView = this.tnView;
                long value = -1;
                long lastGetRootViewCost = newCommonTNView != null ? newCommonTNView.getLastGetRootViewCost() : -1L;
                long attachToCost = PersonalTNPageManager.getAttachToCost();
                String text2 = PersonalTNPageManager.isCardPreCreateHit() ? "page_and_card" : "page_only";
                if (attachToCost >= 0 && lastGetRootViewCost >= 0) {
                    value = attachToCost + lastGetRootViewCost;
                }
                boolean zPersonalTNCardPreloadLazy = PersonalSwitchManager.personalTNCardPreloadLazy();
                Pair pair = TuplesKt.to("eventName", "personal_tn_first_screen_cost");
                if (templateId == null) {
                    templateId = "";
                }
                if (refId == null) {
                    refId = "";
                }
                CoreMonitorHelper.handleCommonReport(getContext(), MapsKt.mapOf(pair, TuplesKt.to("errorMsg", "hitPreCreate=" + text2 + ";preloadLazy=" + zPersonalTNCardPreloadLazy + ";attachCost=" + attachToCost + ";rootViewCost=" + lastGetRootViewCost + ";sumCost=" + value + ";templateId=" + templateId + ";refId=" + refId)));
            }
        } catch (Throwable unused) {
        }
    }

    private final void reportPreloadHitRate(String stage, String templateId, String refId, String isCache) {
        try {
            Pair pair = TuplesKt.to("eventName", "personal_tn_preload_hit_rate");
            if (templateId == null) {
                templateId = "";
            }
            if (refId == null) {
                refId = "";
            }
            if (isCache == null) {
                isCache = "";
            }
            CoreMonitorHelper.handleCommonReport(getContext(), MapsKt.mapOf(pair, TuplesKt.to("errorMsg", "stage=" + stage + ";templateId=" + templateId + ";refId=" + refId + ";isCache=" + isCache)));
        } catch (Throwable unused) {
        }
    }

    private final void setTnView(NewCommonTNView newCommonTNView) {
        this.tnView = newCommonTNView;
    }

    @Override // com.jingdong.sdk.platform.base.BaseViewHolder
    protected boolean canSetBg() {
        return false;
    }

    @Override // com.jingdong.sdk.aac.ui.LifecycleBaseViewHolder
    @Nullable
    protected N createNavigator() {
        return null;
    }

    @Nullable
    public final NewCommonTNView getTnView() {
        return this.tnView;
    }

    @Override // com.jingdong.sdk.aac.ui.LifecycleBaseViewHolder
    @Nullable
    public Class<VM> getViewModelClass() {
        return null;
    }

    @Override // com.jingdong.sdk.platform.base.BaseViewHolder
    @CallSuper
    protected void initView() {
        K k11 = this.mFloorData;
        BaseMarketFloorData baseMarketFloorData = k11 instanceof BaseMarketFloorData ? (BaseMarketFloorData) k11 : null;
        if (baseMarketFloorData != null) {
            baseMarketFloorData.addOnBaseConfigurationChangeListener(this);
        }
        TextScaleModeHelper.INSTANCE.getInstance().addOnTextSizeChangeListener(this);
        PersonalDarkHelper.INSTANCE.register(this);
    }

    @Override // com.jingdong.common.utils.personal.platform.floorframe.protocol.OnBaseConfigurationChangeListener
    @CallSuper
    public void onBaseConfigurationChanged(@Nullable Configuration newConfig) {
        NewCommonTNView newCommonTNView = this.tnView;
        if (newCommonTNView != null) {
            newCommonTNView.refresh();
        }
    }

    @Override // com.jingdong.sdk.platform.base.BaseViewHolder
    @NotNull
    protected ViewGroup onCreatedView(@Nullable ViewGroup parent) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        NewCommonTNView newCommonTNView = new NewCommonTNView(context, null, 0, 6, null);
        newCommonTNView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        Context context2 = newCommonTNView.getContext();
        Activity activity = context2 instanceof Activity ? (Activity) context2 : null;
        K k11 = this.mFloorData;
        BaseMarketFloorData baseMarketFloorData = k11 instanceof BaseMarketFloorData ? (BaseMarketFloorData) k11 : null;
        newCommonTNView.attach(activity, baseMarketFloorData != null ? baseMarketFloorData.getPageContainer() : null);
        K k12 = this.mFloorData;
        newCommonTNView.bindFloorData(k12 instanceof BaseMarketFloorData ? (BaseMarketFloorData) k12 : null);
        setTnView(newCommonTNView);
        frameLayout.addView(this.tnView);
        return frameLayout;
    }

    @Override // com.jingdong.sdk.platform.base.BaseViewHolder
    @CallSuper
    protected void onDestroyView() {
        K k11 = this.mFloorData;
        BaseMarketFloorData baseMarketFloorData = k11 instanceof BaseMarketFloorData ? (BaseMarketFloorData) k11 : null;
        if (baseMarketFloorData != null) {
            baseMarketFloorData.removeOnBaseConfigurationChangeListener(this);
        }
        TextScaleModeHelper.INSTANCE.getInstance().removeOnTextSizeChangeListener(this);
        PersonalDarkHelper.INSTANCE.unregister(this);
        NewCommonTNView newCommonTNView = this.tnView;
        if (newCommonTNView != null) {
            newCommonTNView.destroyView();
        }
    }

    @Override // com.jingdong.common.utils.text.OnTextScaleModeChangeListener
    @CallSuper
    public void onTextScaleModeChanged() {
        NewCommonTNView newCommonTNView = this.tnView;
        if (newCommonTNView != null) {
            newCommonTNView.refresh();
        }
    }

    @Override // com.jingdong.common.utils.DeepDarkChangeManager.OnUIModeChangeListener
    @CallSuper
    public void onUIModeChanged(int uiMode) {
        NewCommonTNView newCommonTNView = this.tnView;
        if (newCommonTNView != null) {
            newCommonTNView.refresh();
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003b  */
    /* JADX WARN: Code duplicated, block: B:21:0x0041  */
    /* JADX WARN: Code duplicated, block: B:22:0x0046  */
    /* JADX WARN: Code duplicated, block: B:25:0x004d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    @Override // com.jingdong.sdk.platform.base.BaseViewHolder
    @CallSuper
    public void showData(@NotNull V marketTNFloorEntity) {
        JSONObject json2;
        boolean zIsExpanded;
        NewCommonTNView newCommonTNView;
        TNConfigEntity tnConfig;
        String templateId;
        MarketTNFloorEntity marketTNFloorEntity2;
        String text2;
        Intrinsics.checkNotNullParameter(marketTNFloorEntity, "marketTNFloorEntity");
        final MarketTNDataEntity data = marketTNFloorEntity.getData();
        if (data != null) {
            JsonObject tnData = data.getTnData();
            if (tnData != null) {
                try {
                    json2 = new JSONObject(tnData.toString());
                } catch (Throwable error2) {
                    TNConfigEntity tnConfig2 = data.getTnConfig();
                    String templateId2 = tnConfig2 != null ? tnConfig2.getTemplateId() : null;
                    MarketTNFloorEntity marketTNFloorEntity3 = (MarketTNFloorEntity) this.mFloorEntity;
                    handleTNExceptionReportNew("2", templateId2, marketTNFloorEntity3 != null ? marketTNFloorEntity3.refId : null, error2);
                    json2 = null;
                }
                if (json2 == null) {
                    tnConfig = data.getTnConfig();
                    if (tnConfig != null) {
                        templateId = tnConfig.getTemplateId();
                    } else {
                        templateId = null;
                    }
                    marketTNFloorEntity2 = (MarketTNFloorEntity) this.mFloorEntity;
                    if (marketTNFloorEntity2 != null) {
                        text2 = marketTNFloorEntity2.refId;
                    } else {
                        text2 = null;
                    }
                    handleTNExceptionReportNew("2", templateId, text2, new IllegalArgumentException("tnData is null."));
                    json2 = null;
                }
            } else {
                tnConfig = data.getTnConfig();
                if (tnConfig != null) {
                    templateId = tnConfig.getTemplateId();
                } else {
                    templateId = null;
                }
                marketTNFloorEntity2 = (MarketTNFloorEntity) this.mFloorEntity;
                if (marketTNFloorEntity2 != null) {
                    text2 = marketTNFloorEntity2.refId;
                } else {
                    text2 = null;
                }
                handleTNExceptionReportNew("2", templateId, text2, new IllegalArgumentException("tnData is null."));
                json2 = null;
            }
            this.cacheObject = json2;
            boolean flag = false;
            if (getContext() instanceof Activity) {
                Context context = getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                zIsExpanded = PersonalFoldManager.isExpanded((Activity) context);
            } else {
                zIsExpanded = false;
            }
            if (PersonalSwitchManager.personalTNCardPreloadSwitch()) {
                MarketTNFloorEntity marketTNFloorEntity4 = (MarketTNFloorEntity) this.mFloorEntity;
                final String text22 = marketTNFloorEntity4 != null ? marketTNFloorEntity4.refId : null;
                PreloadHelper preloadHelper = PersonalTNPageManager.getPreloadHelper();
                if (preloadHelper == null) {
                    TNConfigEntity tnConfig3 = data.getTnConfig();
                    reportPreloadHitRate("preload_not_started", tnConfig3 != null ? tnConfig3.getTemplateId() : null, text22, marketTNFloorEntity.isCache);
                }
                boolean flag12 = text22 != null && preloadHelper != null && PersonalTNPageManager.canReusePreloadedCard(text22) && PersonalTNPageManager.consumePreloaded(text22);
                if (preloadHelper != null && !flag12) {
                    TNConfigEntity tnConfig4 = data.getTnConfig();
                    reportPreloadHitRate("preload_not_ready", tnConfig4 != null ? tnConfig4.getTemplateId() : null, text22, marketTNFloorEntity.isCache);
                }
                if (flag12) {
                    NewCommonTNView newCommonTNView2 = this.tnView;
                    if (newCommonTNView2 != null) {
                        TNConfigEntity tnConfig5 = data.getTnConfig();
                        if (newCommonTNView2.bindPreloadedCard(preloadHelper, text22, tnConfig5 != null ? tnConfig5.getTemplateId() : null)) {
                            flag = true;
                        }
                    }
                    String text3 = flag ? "preload_hit" : "preload_bind_miss";
                    TNConfigEntity tnConfig6 = data.getTnConfig();
                    reportPreloadHitRate(text3, tnConfig6 != null ? tnConfig6.getTemplateId() : null, text22, marketTNFloorEntity.isCache);
                    if (flag) {
                        updateExtra();
                        if (!Intrinsics.areEqual(marketTNFloorEntity.isCache, "1") && (newCommonTNView = this.tnView) != null) {
                            newCommonTNView.bindData(json2, new CommonTNLoadCallBack() { // from class: com.jingdong.common.utils.personal.platform.floorframe.tn.NewMarketTNFloor$showData$1$1
                                @Override // com.jingdong.common.weight.tnImpl.CommonTNLoadCallBack
                                public void onLoadFail(String msg) {
                                    NewMarketTNFloor<K, V, VM, N> newMarketTNFloor = this;
                                    TNConfigEntity tnConfig7 = data.getTnConfig();
                                    String templateId3 = tnConfig7 != null ? tnConfig7.getTemplateId() : null;
                                    MarketTNFloorEntity marketTNFloorEntity5 = (MarketTNFloorEntity) ((BaseViewHolder) this).mFloorEntity;
                                    newMarketTNFloor.handleTNExceptionReportNew("4", templateId3, marketTNFloorEntity5 != null ? marketTNFloorEntity5.refId : null, new IllegalArgumentException("NewMarketTNFloor preload refresh onLoadFail: " + msg));
                                }

                                @Override // com.jingdong.common.weight.tnImpl.CommonTNLoadCallBack
                                public void onLoadSuccess() {
                                    if (OKLog.D) {
                                        OKLog.d(NewMarketTNFloor.SUB_TAG, "[PreloadDebug] preload refresh onLoadSuccess refId=" + text22);
                                    }
                                }
                            });
                        }
                        TNConfigEntity tnConfig7 = data.getTnConfig();
                        reportFirstScreenCost(tnConfig7 != null ? tnConfig7.getTemplateId() : null, text22, marketTNFloorEntity.isCache);
                        return;
                    }
                }
            }
            CommonTNInfo.Builder builder = new CommonTNInfo.Builder();
            TNConfigEntity tnConfig8 = data.getTnConfig();
            CommonTNInfo.Builder builderModuleName = builder.moduleName(tnConfig8 != null ? tnConfig8.getModuleName() : null);
            TNConfigEntity tnConfig9 = data.getTnConfig();
            CommonTNInfo.Builder builderTemplateId = builderModuleName.templateId(tnConfig9 != null ? tnConfig9.getTemplateId() : null);
            TNConfigEntity tnConfig10 = data.getTnConfig();
            CommonTNInfo.Builder builderUrl = builderTemplateId.url(tnConfig10 != null ? tnConfig10.getUrl() : null);
            TNConfigEntity tnConfig11 = data.getTnConfig();
            CommonTNInfo.Builder builderMd5 = builderUrl.md5(tnConfig11 != null ? tnConfig11.getMd5() : null);
            Boolean bool = Boolean.TRUE;
            CommonTNInfo commonTNInfoBuild = builderMd5.supportBackup(bool).supportLowerVersion(bool).supportRetry(bool).scene(TNContainerConfig.Scene.REUSE).usesBaseLibScaleFactor(bool).baseSize(Boolean.valueOf(zIsExpanded)).build();
            NewCommonTNView newCommonTNView3 = this.tnView;
            if (!Intrinsics.areEqual(newCommonTNView3 != null ? Boolean.valueOf(NewCommonTNView.initContainer$default(newCommonTNView3, commonTNInfoBuild, null, 2, null)) : null, bool)) {
                handleTNException();
                TNConfigEntity tnConfig12 = data.getTnConfig();
                String templateId3 = tnConfig12 != null ? tnConfig12.getTemplateId() : null;
                MarketTNFloorEntity marketTNFloorEntity5 = (MarketTNFloorEntity) this.mFloorEntity;
                handleTNExceptionReportNew("3", templateId3, marketTNFloorEntity5 != null ? marketTNFloorEntity5.refId : null, new IllegalArgumentException("NewMarketTNFloor initContainer fail"));
                return;
            }
            updateExtra();
            NewCommonTNView newCommonTNView4 = this.tnView;
            if (newCommonTNView4 != null) {
                newCommonTNView4.bindData(json2, new CommonTNLoadCallBack(this) { // from class: com.jingdong.common.utils.personal.platform.floorframe.tn.NewMarketTNFloor$showData$1$2
                    final /* synthetic */ NewMarketTNFloor<K, V, VM, N> this$0;

                    {
                        this.this$0 = this;
                    }

                    @Override // com.jingdong.common.weight.tnImpl.CommonTNLoadCallBack
                    public void onLoadFail(String msg) {
                        this.this$0.handleTNException();
                        NewMarketTNFloor<K, V, VM, N> newMarketTNFloor = this.this$0;
                        TNConfigEntity tnConfig13 = data.getTnConfig();
                        String templateId4 = tnConfig13 != null ? tnConfig13.getTemplateId() : null;
                        MarketTNFloorEntity marketTNFloorEntity6 = (MarketTNFloorEntity) ((BaseViewHolder) this.this$0).mFloorEntity;
                        newMarketTNFloor.handleTNExceptionReportNew("4", templateId4, marketTNFloorEntity6 != null ? marketTNFloorEntity6.refId : null, new IllegalArgumentException("NewMarketTNFloor onLoadFail: " + msg));
                    }

                    @Override // com.jingdong.common.weight.tnImpl.CommonTNLoadCallBack
                    public void onLoadSuccess() {
                        if (OKLog.D) {
                            OKLog.d(NewMarketTNFloor.SUB_TAG, "onLoadSuccess ");
                        }
                    }
                });
            }
            TNConfigEntity tnConfig13 = data.getTnConfig();
            String templateId4 = tnConfig13 != null ? tnConfig13.getTemplateId() : null;
            MarketTNFloorEntity marketTNFloorEntity6 = (MarketTNFloorEntity) this.mFloorEntity;
            reportFirstScreenCost(templateId4, marketTNFloorEntity6 != null ? marketTNFloorEntity6.refId : null, marketTNFloorEntity.isCache);
        }
    }

    public void updateExtra() {
    }

    @Override // com.jingdong.sdk.platform.base.BaseViewHolder
    protected void onCreatedView() {
    }
}
