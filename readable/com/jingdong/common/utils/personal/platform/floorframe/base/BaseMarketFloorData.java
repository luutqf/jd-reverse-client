package com.jingdong.common.utils.personal.platform.floorframe.base;

import android.content.res.Configuration;
import com.jd.lib.jdlivelist.router.xuanji.JDBVPXJModule;
import com.jd.silk.api.ITNPageContainer;
import com.jd.taronative.api.interfaces.IBlurSourceProvider;
import com.jingdong.common.cart.clean.CartCleanConstants;
import com.jingdong.common.tnhelper.helper.TNContainerHelper;
import com.jingdong.common.unification.jdBlur.JdBlurTarget;
import com.jingdong.common.utils.personal.platform.floorframe.protocol.OnBaseConfigurationChangeListener;
import com.jingdong.common.utils.personal.platform.floorframe.protocol.OnBaseScrollChangeListener;
import com.jingdong.manto.utils.MantoConfigUtils;
import com.jingdong.sdk.platform.floor.entity.BaseFloorData;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/personal/platform/floorframe/base/BaseMarketFloorData.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（13 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>addOnBaseConfigurationChangeListener</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>addOnBaseScrollChangeListener</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>destroyTNContainerHelper</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getBlurProviderTarget</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getTnContainerHelper</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getPageContainer</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>initTNContainerHelper</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>notifyOnBaseConfigurationChanged</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>notifyOnBaseScrollChanged</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>removeOnBaseConfigurationChangeListener</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>removeOnBaseScrollChangeListener</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>setBlurProviderByJdBlurTarget</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>setTNPageContainer</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public abstract class BaseMarketFloorData extends BaseFloorData {

    @Nullable
    private IBlurSourceProvider<JdBlurTarget> blurProviderTarget;

    @Nullable
    private CopyOnWriteArrayList<OnBaseConfigurationChangeListener> onBaseConfigurationChangeListeners;

    @Nullable
    private CopyOnWriteArrayList<OnBaseScrollChangeListener> onBaseScrollChangeListeners;

    @Nullable
    private ITNPageContainer pageContainer;

    @Nullable
    private TNContainerHelper tnContainerHelper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMarketFloorData(@NotNull String key, @NotNull String moduleName) {
        super(key, moduleName);
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
    }

    public final void addOnBaseConfigurationChangeListener(@Nullable OnBaseConfigurationChangeListener listener) {
        if (listener == null) {
            return;
        }
        if (this.onBaseConfigurationChangeListeners == null) {
            this.onBaseConfigurationChangeListeners = new CopyOnWriteArrayList<>();
        }
        CopyOnWriteArrayList<OnBaseConfigurationChangeListener> copyOnWriteArrayList = this.onBaseConfigurationChangeListeners;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.add(listener);
        }
    }

    public void addOnBaseScrollChangeListener(@Nullable OnBaseScrollChangeListener listener) {
        if (listener == null) {
            return;
        }
        if (this.onBaseScrollChangeListeners == null) {
            this.onBaseScrollChangeListeners = new CopyOnWriteArrayList<>();
        }
        CopyOnWriteArrayList<OnBaseScrollChangeListener> copyOnWriteArrayList = this.onBaseScrollChangeListeners;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.add(listener);
        }
    }

    public final void destroyTNContainerHelper() {
        TNContainerHelper tNContainerHelper = this.tnContainerHelper;
        if (tNContainerHelper != null) {
            tNContainerHelper.onDestroy();
        }
    }

    @Nullable
    public final IBlurSourceProvider<JdBlurTarget> getBlurProviderTarget() {
        return this.blurProviderTarget;
    }

    @Nullable
    /* JADX INFO: renamed from: getTNContainerHelper, reason: from getter */
    public final TNContainerHelper getTnContainerHelper() {
        return this.tnContainerHelper;
    }

    @Nullable
    /* JADX INFO: renamed from: getTNPageContainer, reason: from getter */
    public final ITNPageContainer getPageContainer() {
        return this.pageContainer;
    }

    public final void initTNContainerHelper() {
        this.tnContainerHelper = new TNContainerHelper();
    }

    public void notifyOnBaseConfigurationChanged(@Nullable Configuration newConfig) {
        CopyOnWriteArrayList<OnBaseConfigurationChangeListener> copyOnWriteArrayList = this.onBaseConfigurationChangeListeners;
        if (copyOnWriteArrayList != null) {
            Iterator<OnBaseConfigurationChangeListener> it = copyOnWriteArrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                it.next().onBaseConfigurationChanged(newConfig);
            }
        }
    }

    public void notifyOnBaseScrollChanged(int offset) {
        CopyOnWriteArrayList<OnBaseScrollChangeListener> copyOnWriteArrayList = this.onBaseScrollChangeListeners;
        if (copyOnWriteArrayList != null) {
            Iterator<T> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((OnBaseScrollChangeListener) it.next()).onBaseScrollChanged(offset);
            }
        }
    }

    public final void removeOnBaseConfigurationChangeListener(@Nullable OnBaseConfigurationChangeListener listener) {
        CopyOnWriteArrayList<OnBaseConfigurationChangeListener> copyOnWriteArrayList;
        if (listener == null || (copyOnWriteArrayList = this.onBaseConfigurationChangeListeners) == null) {
            return;
        }
        copyOnWriteArrayList.remove(listener);
    }

    public void removeOnBaseScrollChangeListener(@Nullable OnBaseScrollChangeListener listener) {
        CopyOnWriteArrayList<OnBaseScrollChangeListener> copyOnWriteArrayList;
        if (listener == null || (copyOnWriteArrayList = this.onBaseScrollChangeListeners) == null) {
            return;
        }
        copyOnWriteArrayList.remove(listener);
    }

    public final void setBlurProviderByJdBlurTarget(@Nullable IBlurSourceProvider<JdBlurTarget> provider) {
        this.blurProviderTarget = provider;
    }

    public final void setTNPageContainer(@Nullable ITNPageContainer container) {
        this.pageContainer = container;
    }
}
