package com.jingdong.common.utils.personal.platform.floorframe;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jingdong.common.BaseActivity;
import com.jingdong.common.corepage.core.log.JDCLogUtils;
import com.jingdong.common.utils.PersonalSwitchManager;
import com.jingdong.common.utils.TraceCustomUtil;
import com.jingdong.common.utils.monitor.core.CoreMonitorHelper;
import com.jingdong.common.utils.personal.extensions.ViewChildrenSequenceKt;
import com.jingdong.common.utils.personal.platform.floorframe.adapter.SimpleFloorPlatformAdapter;
import com.jingdong.common.utils.personal.platform.floorframe.base.BaseMarketFloorData;
import com.jingdong.common.utils.personal.platform.floorframe.impl.FloorPlatformFloorManagerProxy;
import com.jingdong.jdsdk.utils.ResolveException;
import com.jingdong.sdk.aac.model.BaseViewModel;
import com.jingdong.sdk.aac.navigator.BaseNavigator;
import com.jingdong.sdk.aac.ui.JDLifecycleBaseFragment;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.sdk.platform.floor.entity.BaseFloorData;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/personal/platform/floorframe/BaseFloorPlatformFragment.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（14 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>initFloorPlatform</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>initFloorPlatformViewDefaultConfig</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>invoke</code></td><td>1</td></tr>
 * <tr><td>4</td><td>protected</td><td><code>getFloorData</code></td><td>0</td></tr>
 * <tr><td>5</td><td>protected</td><td><code>getMFloorAdapter</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>initView</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>onConfigurationChanged</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>onCreate</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>onCreateViews</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>registerFloors</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>setContentView</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>setDownloadDynamicTemplateEnable</code></td><td>0</td></tr>
 * <tr><td>13</td><td>protected</td><td><code>setMFloorAdapter</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>setUsedFloorPlatformDefaultConfig</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public abstract class BaseFloorPlatformFragment<VM extends BaseViewModel, N extends BaseNavigator> extends JDLifecycleBaseFragment<VM, N> {

    @NotNull
    private static final String CLOG_INIT_DEFAULT_CONFIG = "Personal.BaseFloorPlatformFragment.initFloorPlatformViewDefaultConfig";

    @NotNull
    private static final String CLOG_INIT_FLOOR = "Personal.BaseFloorPlatformFragment.initFloorPlatform";

    @NotNull
    private static final String CLOG_ON_CONFIG_CHANGED = "Personal.BaseFloorPlatformFragment.onConfigurationChanged";

    @NotNull
    private static final String CLOG_ON_CREATE = "Personal.BaseFloorPlatformFragment.onCreate";

    @NotNull
    private final BaseFloorData floorData;
    private boolean mDownloadDynamicTemplateEnable;

    @Nullable
    private SimpleFloorPlatformAdapter mFloorAdapter;

    @Nullable
    private GridLayoutManager mLayoutManager;
    private boolean mUsedFloorPlatformDefaultConfig;

    @NotNull
    private final String moduleName;

    public BaseFloorPlatformFragment(@NotNull String moduleName, @NotNull BaseFloorData floorData) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(floorData, "floorData");
        this.moduleName = moduleName;
        this.floorData = floorData;
        this.mUsedFloorPlatformDefaultConfig = true;
        this.mDownloadDynamicTemplateEnable = setDownloadDynamicTemplateEnable();
    }

    private final void initFloorPlatform() {
        if (!PersonalSwitchManager.printLogDegrade()) {
            boolean flag = OKLog.I;
            Boolean boolValueOf = Boolean.valueOf(flag);
            if (!flag) {
                boolValueOf = null;
            }
            if (boolValueOf != null) {
                OKLog.i(CLOG_INIT_FLOOR, "initFloorPlatform 0");
            }
            if (!PersonalSwitchManager.logXDegrade()) {
                try {
                    JDCLogUtils.log(2, CLOG_INIT_FLOOR, "initFloorPlatform 0");
                } catch (Throwable error2) {
                    CoreMonitorHelper.handleAPIRequestExceptionReport(MapsKt.mapOf(TuplesKt.to("errMsg", "JDCLogUtils get error"), TuplesKt.to("exception", ResolveException.resolve(error2))));
                }
            }
        }
        TraceCustomUtil.addExtraInfo("bundleOnCreate3-1-3", TraceCustomUtil.TIME_CONSUMING_TRACE_START);
        registerFloors(new FloorPlatformFloorManagerProxy(this.moduleName).getFloorManager());
        TraceCustomUtil.addExtraInfo("bundleOnCreate3-1-3", TraceCustomUtil.TIME_CONSUMING_TRACE_END);
        TraceCustomUtil.addExtraInfo("bundleOnCreate3-1-4", TraceCustomUtil.TIME_CONSUMING_TRACE_START);
        initFloorPlatformViewDefaultConfig();
        TraceCustomUtil.addExtraInfo("bundleOnCreate3-1-4", TraceCustomUtil.TIME_CONSUMING_TRACE_END);
        if (PersonalSwitchManager.printLogDegrade()) {
            return;
        }
        boolean flag12 = OKLog.I;
        if ((flag12 ? Boolean.valueOf(flag12) : null) != null) {
            OKLog.i(CLOG_INIT_FLOOR, "initFloorPlatform 1");
        }
        if (PersonalSwitchManager.logXDegrade()) {
            return;
        }
        try {
            JDCLogUtils.log(2, CLOG_INIT_FLOOR, "initFloorPlatform 1");
        } catch (Throwable error3) {
            CoreMonitorHelper.handleAPIRequestExceptionReport(MapsKt.mapOf(TuplesKt.to("errMsg", "JDCLogUtils get error"), TuplesKt.to("exception", ResolveException.resolve(error3))));
        }
    }

    private final void initFloorPlatformViewDefaultConfig() {
        if (!PersonalSwitchManager.printLogDegrade()) {
            boolean flag = OKLog.I;
            Boolean boolValueOf = Boolean.valueOf(flag);
            if (!flag) {
                boolValueOf = null;
            }
            if (boolValueOf != null) {
                OKLog.i(CLOG_INIT_DEFAULT_CONFIG, "initFloorPlatformViewDefaultConfig 0 mUsedFloorPlatformDefaultConfig:" + this.mUsedFloorPlatformDefaultConfig);
            }
            if (!PersonalSwitchManager.logXDegrade()) {
                try {
                    JDCLogUtils.log(2, CLOG_INIT_DEFAULT_CONFIG, "initFloorPlatformViewDefaultConfig 0 mUsedFloorPlatformDefaultConfig:" + this.mUsedFloorPlatformDefaultConfig);
                } catch (Throwable error2) {
                    CoreMonitorHelper.handleAPIRequestExceptionReport(MapsKt.mapOf(TuplesKt.to("errMsg", "JDCLogUtils get error"), TuplesKt.to("exception", ResolveException.resolve(error2))));
                }
            }
        }
        if (this.mUsedFloorPlatformDefaultConfig) {
            View view = this.rootView;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            View viewFirstChildOrNull = viewGroup != null ? ViewChildrenSequenceKt.firstChildOrNull(viewGroup, new Function1() { // from class: com.jingdong.common.utils.personal.platform.floorframe.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(BaseFloorPlatformFragment.initFloorPlatformViewDefaultConfig$lambda$1((View) obj));
                }
            }) : null;
            RecyclerView recyclerView = viewFirstChildOrNull instanceof RecyclerView ? (RecyclerView) viewFirstChildOrNull : null;
            if (recyclerView != null) {
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                GridLayoutManagerWrapper gridLayoutManagerWrapper = layoutManager instanceof GridLayoutManagerWrapper ? (GridLayoutManagerWrapper) layoutManager : null;
                if (gridLayoutManagerWrapper == null) {
                    gridLayoutManagerWrapper = new GridLayoutManagerWrapper(this.thisActivity, 2);
                }
                this.mLayoutManager = gridLayoutManagerWrapper;
                BaseActivity thisActivity = this.thisActivity;
                Intrinsics.checkNotNullExpressionValue(thisActivity, "thisActivity");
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
                if (PersonalSwitchManager.printLogDegrade()) {
                    return;
                }
                boolean flag12 = OKLog.I;
                if ((flag12 ? Boolean.valueOf(flag12) : null) != null) {
                    OKLog.i(CLOG_INIT_DEFAULT_CONFIG, "initFloorPlatformViewDefaultConfig 1");
                }
                if (PersonalSwitchManager.logXDegrade()) {
                    return;
                }
                try {
                    JDCLogUtils.log(2, CLOG_INIT_DEFAULT_CONFIG, "initFloorPlatformViewDefaultConfig 1");
                } catch (Throwable error3) {
                    CoreMonitorHelper.handleAPIRequestExceptionReport(MapsKt.mapOf(TuplesKt.to("errMsg", "JDCLogUtils get error"), TuplesKt.to("exception", ResolveException.resolve(error3))));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initFloorPlatformViewDefaultConfig$lambda$1(View it) {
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

    public void initView() {
    }

    @Override // com.jingdong.cleanmvp.ui.BaseFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        BaseFloorData baseFloorData = this.floorData;
        BaseMarketFloorData baseMarketFloorData = baseFloorData instanceof BaseMarketFloorData ? (BaseMarketFloorData) baseFloorData : null;
        if (baseMarketFloorData != null) {
            baseMarketFloorData.notifyOnBaseConfigurationChanged(newConfig);
        }
        if (PersonalSwitchManager.printLogDegrade()) {
            return;
        }
        boolean flag = OKLog.I;
        if ((flag ? Boolean.valueOf(flag) : null) != null) {
            OKLog.i(CLOG_ON_CONFIG_CHANGED, "onConfigurationChanged");
        }
        if (PersonalSwitchManager.logXDegrade()) {
            return;
        }
        try {
            JDCLogUtils.log(2, CLOG_ON_CONFIG_CHANGED, "onConfigurationChanged");
        } catch (Throwable error2) {
            CoreMonitorHelper.handleAPIRequestExceptionReport(MapsKt.mapOf(TuplesKt.to("errMsg", "JDCLogUtils get error"), TuplesKt.to("exception", ResolveException.resolve(error2))));
        }
    }

    @Override // com.jingdong.sdk.aac.ui.JDLifecycleBaseFragment, com.jingdong.sdk.platform.lib.ui.CompactFragment, com.jingdong.cleanmvp.ui.BaseFragment, androidx.fragment.app.Fragment
    @CallSuper
    public void onCreate(@Nullable Bundle savedInstanceState) {
        if (!PersonalSwitchManager.printLogDegrade()) {
            boolean flag = OKLog.I;
            Boolean boolValueOf = Boolean.valueOf(flag);
            if (!flag) {
                boolValueOf = null;
            }
            if (boolValueOf != null) {
                OKLog.i(CLOG_ON_CREATE, "onCreate 0");
            }
            if (!PersonalSwitchManager.logXDegrade()) {
                try {
                    JDCLogUtils.log(2, CLOG_ON_CREATE, "onCreate 0");
                } catch (Throwable error2) {
                    CoreMonitorHelper.handleAPIRequestExceptionReport(MapsKt.mapOf(TuplesKt.to("errMsg", "JDCLogUtils get error"), TuplesKt.to("exception", ResolveException.resolve(error2))));
                }
            }
        }
        TraceCustomUtil.addExtraInfo("bundleOnCreate3-1-1", TraceCustomUtil.TIME_CONSUMING_TRACE_START);
        super.onCreate(savedInstanceState);
        TraceCustomUtil.addExtraInfo("bundleOnCreate3-1-1", TraceCustomUtil.TIME_CONSUMING_TRACE_END);
        TraceCustomUtil.addExtraInfo("bundleOnCreate3-1-2", TraceCustomUtil.TIME_CONSUMING_TRACE_START);
        if (this.mDownloadDynamicTemplateEnable && !PersonalSwitchManager.printLogDegrade()) {
            boolean flag12 = OKLog.I;
            Boolean boolValueOf2 = Boolean.valueOf(flag12);
            if (!flag12) {
                boolValueOf2 = null;
            }
            if (boolValueOf2 != null) {
                OKLog.i(CLOG_ON_CREATE, "onCreate 1");
            }
            if (!PersonalSwitchManager.logXDegrade()) {
                try {
                    JDCLogUtils.log(2, CLOG_ON_CREATE, "onCreate 1");
                } catch (Throwable error3) {
                    CoreMonitorHelper.handleAPIRequestExceptionReport(MapsKt.mapOf(TuplesKt.to("errMsg", "JDCLogUtils get error"), TuplesKt.to("exception", ResolveException.resolve(error3))));
                }
            }
        }
        TraceCustomUtil.addExtraInfo("bundleOnCreate3-1-2", TraceCustomUtil.TIME_CONSUMING_TRACE_END);
        initFloorPlatform();
        if (PersonalSwitchManager.printLogDegrade()) {
            return;
        }
        boolean flag13 = OKLog.I;
        if ((flag13 ? Boolean.valueOf(flag13) : null) != null) {
            OKLog.i(CLOG_ON_CREATE, "onCreate 2");
        }
        if (PersonalSwitchManager.logXDegrade()) {
            return;
        }
        try {
            JDCLogUtils.log(2, CLOG_ON_CREATE, "onCreate 2");
        } catch (Throwable error4) {
            CoreMonitorHelper.handleAPIRequestExceptionReport(MapsKt.mapOf(TuplesKt.to("errMsg", "JDCLogUtils get error"), TuplesKt.to("exception", ResolveException.resolve(error4))));
        }
    }

    @Override // com.jingdong.cleanmvp.ui.BaseFragment
    @Nullable
    public View onCreateViews(@Nullable LayoutInflater inflater, @Nullable Bundle savedInstanceState) {
        this.rootView = setContentView();
        initView();
        return this.rootView;
    }

    public abstract void registerFloors(@Nullable FloorPlatformFloorManagerProxy floorManagerProxy);

    @Nullable
    public abstract View setContentView();

    public abstract boolean setDownloadDynamicTemplateEnable();

    protected final void setMFloorAdapter(@Nullable SimpleFloorPlatformAdapter simpleFloorPlatformAdapter) {
        this.mFloorAdapter = simpleFloorPlatformAdapter;
    }

    public void setUsedFloorPlatformDefaultConfig(boolean result) {
        this.mUsedFloorPlatformDefaultConfig = result;
    }
}
