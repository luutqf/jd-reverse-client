package com.jingdong.common.utils.personal.platform.floorframe;

import android.R;
import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import b40.d;
import com.jingdong.common.utils.personal.extensions.ViewChildrenSequenceKt;
import com.jingdong.common.utils.personal.platform.floorframe.adapter.SimpleFloorPlatformAdapter;
import com.jingdong.common.utils.personal.platform.floorframe.base.BaseMarketFloorData;
import com.jingdong.common.utils.personal.platform.floorframe.impl.FloorPlatformFloorManagerProxy;
import com.jingdong.sdk.aac.model.BaseViewModel;
import com.jingdong.sdk.aac.navigator.BaseNavigator;
import com.jingdong.sdk.aac.ui.JDLifecycleBaseActivity;
import com.jingdong.sdk.platform.floor.entity.BaseFloorData;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/personal/platform/floorframe/BaseFloorPlatformActivity.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（14 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>initFloorPlatform</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>initFloorPlatformViewDefaultConfig</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>invoke</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onScrolled</code></td><td>3</td></tr>
 * <tr><td>5</td><td>protected</td><td><code>getFloorData</code></td><td>0</td></tr>
 * <tr><td>6</td><td>protected</td><td><code>getMFloorAdapter</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>onConfigurationChanged</code></td><td>1</td></tr>
 * <tr><td>8</td><td>protected</td><td><code>onCreate</code></td><td>1</td></tr>
 * <tr><td>9</td><td>protected</td><td><code>onDestroy</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>registerFloors</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>setDownloadDynamicTemplateEnable</code></td><td>0</td></tr>
 * <tr><td>12</td><td>protected</td><td><code>setMFloorAdapter</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>setStatusBarTransparentEnable</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>setUsedFloorPlatformDefaultConfig</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public abstract class BaseFloorPlatformActivity<VM extends BaseViewModel, N extends BaseNavigator> extends JDLifecycleBaseActivity<VM, N> {

    @NotNull
    private final BaseFloorData floorData;

    @Nullable
    private FloorPlatformFloorManagerProxy floorManagerProxy;
    private boolean mDownloadDynamicTemplateEnable;

    @Nullable
    private SimpleFloorPlatformAdapter mFloorAdapter;

    @Nullable
    private GridLayoutManager mLayoutManager;
    private boolean mStatusBarTransparentEnable;
    private boolean mUsedFloorPlatformDefaultConfig;

    @NotNull
    private final String moduleName;

    public BaseFloorPlatformActivity(@NotNull String moduleName, @NotNull BaseFloorData floorData) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(floorData, "floorData");
        this.moduleName = moduleName;
        this.floorData = floorData;
        this.mUsedFloorPlatformDefaultConfig = true;
        this.mStatusBarTransparentEnable = setStatusBarTransparentEnable();
        this.mDownloadDynamicTemplateEnable = setDownloadDynamicTemplateEnable();
    }

    private final void initFloorPlatform() {
        FloorPlatformFloorManagerProxy floorManager = new FloorPlatformFloorManagerProxy(this.moduleName).getFloorManager();
        this.floorManagerProxy = floorManager;
        registerFloors(floorManager);
        initFloorPlatformViewDefaultConfig();
    }

    private final void initFloorPlatformViewDefaultConfig() {
        if (this.mUsedFloorPlatformDefaultConfig) {
            ViewGroup viewGroup = (ViewGroup) findViewById(R.id.content);
            View childAt = viewGroup != null ? viewGroup.getChildAt(0) : null;
            ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            View viewFirstChildOrNull = viewGroup2 != null ? ViewChildrenSequenceKt.firstChildOrNull(viewGroup2, new Function1() { // from class: com.jingdong.common.utils.personal.platform.floorframe.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(BaseFloorPlatformActivity.initFloorPlatformViewDefaultConfig$lambda$0((View) obj));
                }
            }) : null;
            RecyclerView recyclerView = viewFirstChildOrNull instanceof RecyclerView ? (RecyclerView) viewFirstChildOrNull : null;
            if (recyclerView != null) {
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                GridLayoutManagerWrapper gridLayoutManagerWrapper = layoutManager instanceof GridLayoutManagerWrapper ? (GridLayoutManagerWrapper) layoutManager : null;
                if (gridLayoutManagerWrapper == null) {
                    gridLayoutManagerWrapper = new GridLayoutManagerWrapper(getThisActivity(), 2);
                }
                this.mLayoutManager = gridLayoutManagerWrapper;
                Activity thisActivity = getThisActivity();
                Intrinsics.checkNotNullExpressionValue(thisActivity, "getThisActivity(...)");
                SimpleFloorPlatformAdapter simpleFloorPlatformAdapter = new SimpleFloorPlatformAdapter(thisActivity, this.floorData, recyclerView);
                GridLayoutManager gridLayoutManager = this.mLayoutManager;
                simpleFloorPlatformAdapter.setSpanCount(gridLayoutManager != null ? gridLayoutManager.getSpanCount() : 2);
                this.mFloorAdapter = simpleFloorPlatformAdapter;
                GridLayoutManager gridLayoutManager2 = this.mLayoutManager;
                if (gridLayoutManager2 != null) {
                    gridLayoutManager2.setSpanSizeLookup(simpleFloorPlatformAdapter.getSpanSizeLookup());
                }
                recyclerView.setLayoutManager(this.mLayoutManager);
                recyclerView.setItemAnimator(null);
                recyclerView.setAdapter(this.mFloorAdapter);
                recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener(this) { // from class: com.jingdong.common.utils.personal.platform.floorframe.BaseFloorPlatformActivity$initFloorPlatformViewDefaultConfig$2$2
                    final /* synthetic */ BaseFloorPlatformActivity<VM, N> this$0;

                    {
                        this.this$0 = this;
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public void onScrolled(RecyclerView recyclerView2, int dx2, int dy2) {
                        Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                        super.onScrolled(recyclerView2, dx2, dy2);
                        BaseFloorData floorData = this.this$0.getFloorData();
                        BaseMarketFloorData baseMarketFloorData = floorData instanceof BaseMarketFloorData ? (BaseMarketFloorData) floorData : null;
                        if (baseMarketFloorData != null) {
                            baseMarketFloorData.notifyOnBaseScrollChanged(dy2);
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initFloorPlatformViewDefaultConfig$lambda$0(View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it instanceof RecyclerView;
    }

    @NotNull
    protected final BaseFloorData getFloorData() {
        return this.floorData;
    }

    @Nullable
    protected final SimpleFloorPlatformAdapter getMFloorAdapter() {
        return this.mFloorAdapter;
    }

    @Override // com.jingdong.common.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    @CallSuper
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        BaseFloorData baseFloorData = this.floorData;
        BaseMarketFloorData baseMarketFloorData = baseFloorData instanceof BaseMarketFloorData ? (BaseMarketFloorData) baseFloorData : null;
        if (baseMarketFloorData != null) {
            baseMarketFloorData.notifyOnBaseConfigurationChanged(newConfig);
        }
    }

    @Override // com.jingdong.sdk.aac.ui.JDLifecycleBaseActivity, com.jingdong.sdk.platform.lib.ui.CompactActivity, com.jingdong.common.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @CallSuper
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        this.statusBarTransparentEnable = this.mStatusBarTransparentEnable;
        super.onCreate(savedInstanceState);
        initFloorPlatform();
    }

    @Override // com.jingdong.sdk.aac.ui.JDLifecycleBaseActivity, com.jingdong.sdk.platform.lib.ui.CompactActivity, com.jingdong.common.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    @CallSuper
    protected void onDestroy() {
        super.onDestroy();
        SimpleFloorPlatformAdapter simpleFloorPlatformAdapter = this.mFloorAdapter;
        if (simpleFloorPlatformAdapter != null) {
            simpleFloorPlatformAdapter.onDestroy();
        }
    }

    public abstract void registerFloors(@Nullable FloorPlatformFloorManagerProxy floorManagerProxy);

    public abstract boolean setDownloadDynamicTemplateEnable();

    protected final void setMFloorAdapter(@Nullable SimpleFloorPlatformAdapter simpleFloorPlatformAdapter) {
        this.mFloorAdapter = simpleFloorPlatformAdapter;
    }

    public abstract boolean setStatusBarTransparentEnable();

    public void setUsedFloorPlatformDefaultConfig(boolean result) {
        this.mUsedFloorPlatformDefaultConfig = result;
    }
}
