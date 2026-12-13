package com.jingdong.common.utils.personal.fold;

import android.app.Activity;
import com.jd.hybrid.plugin.unification.ScreenPlugin;
import com.jd.lib.un.utils.UnAndroidUtils;
import com.jingdong.amon.router.annotation.AnnoConst;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.entity.personal.PersonalConstants;
import com.jingdong.common.utils.ABTestUtils;
import com.jingdong.common.utils.AutoSizeUtils;
import com.jingdong.common.utils.PersonalSwitchManager;
import com.jingdong.sdk.adapt.ScreenAdapter;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.sdk.utils.DPIUtil;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/personal/fold/PersonalFoldManager.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`SCREEN_LARGE`、`SCREEN_STANDARD`、`INSTANCE`。
 *
 * <h3>成员方法（18 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>invoke</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>foldDeviceLargeAdapterDegrade</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getDialogAwareContentPaddingWidth</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getDialogAwareContentWidth</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getDpByDesignValue</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getDpByDesignValueForFont</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getMyJdFoldAdapterSwitch</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getScaleFactor</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getScaleFactorForFont</code></td><td>1</td></tr>
 * <tr><td>10</td><td>private</td><td><code>getSupportFoldAdapterModeArray</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getWindowSizeByWidth</code></td><td>1</td></tr>
 * <tr><td>12</td><td>private</td><td><code>isElderModeFoldAdapterEnabled</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>isExpanded</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>isFoldScreen</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>supportFoldAdapter</code></td><td>2</td></tr>
 * <tr><td>16</td><td>public</td><td><code>useFoldableOrTabletCompat</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>useLargeScreenCompat</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>userModeSupportFoldAdapter</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class PersonalFoldManager {

    @NotNull
    public static final String SCREEN_LARGE = "1";

    @NotNull
    public static final String SCREEN_STANDARD = "0";

    @NotNull
    public static final PersonalFoldManager INSTANCE = new PersonalFoldManager();

    /* JADX INFO: renamed from: supportFoldAdapterModeArray$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy supportFoldAdapterModeArray = LazyKt.lazy(new Function0() { // from class: com.jingdong.common.utils.personal.fold.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PersonalFoldManager.supportFoldAdapterModeArray_delegate$lambda$0();
        }
    });

    private PersonalFoldManager() {
    }

    private final boolean foldDeviceLargeAdapterDegrade() {
        if (isFoldScreen()) {
            Map<String, String> configs = JDMobileConfig.getInstance().getConfigs(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "foldDeviceLargeAdapterDegrade");
            if (Intrinsics.areEqual(configs != null ? configs.get("switch") : null, "1")) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final int getDialogAwareContentPaddingWidth(@NotNull Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int appWidth = (DPIUtil.getAppWidth(context) - getDialogAwareContentWidth(context)) / 2;
        if (OKLog.I) {
            OKLog.i("PersonalFoldManager", "Call getDialogAwareContentPaddingWidth context reference:" + context + ", getDialogAwareContentWidth:" + getDialogAwareContentWidth(context) + ", getDialogAwareContentPaddingWidth:" + appWidth);
        }
        return appWidth;
    }

    @JvmStatic
    public static final int getDialogAwareContentWidth(@NotNull Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return DPIUtil.getDialogAwareContentWidth(context);
    }

    @JvmStatic
    public static final int getDpByDesignValue(@Nullable Activity activity, float designValue) {
        return activity == null ? (int) designValue : ScreenAdapter.getDpByDesignValue(activity, designValue);
    }

    @JvmStatic
    public static final int getDpByDesignValueForFont(@Nullable Activity activity, float designValue) {
        return activity == null ? (int) designValue : ScreenAdapter.getDpByDesignValueForFont(activity, designValue);
    }

    @JvmStatic
    public static final boolean getMyJdFoldAdapterSwitch() {
        return PersonalSwitchManager.getSupportFoldAdapter();
    }

    @JvmStatic
    public static final float getScaleFactor(@Nullable Activity activity) {
        if (activity == null) {
            return 1.0f;
        }
        return ScreenAdapter.getScaleFactor(activity);
    }

    @JvmStatic
    public static final float getScaleFactorForFont(@Nullable Activity activity) {
        if (activity == null) {
            return 1.0f;
        }
        return ScreenAdapter.getScaleFactorForFont(activity);
    }

    private final String[] getSupportFoldAdapterModeArray() {
        return (String[]) supportFoldAdapterModeArray.getValue();
    }

    @JvmStatic
    public static final int getWindowSizeByWidth(@NotNull Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int windowSizeByWidth = DPIUtil.getWindowSizeByWidth(context);
        if (OKLog.D) {
            OKLog.d("PersonalFoldManager", "Call DPIUtil.getWindowSizeByWidth context reference:" + context + ", return:" + windowSizeByWidth);
        }
        return windowSizeByWidth;
    }

    private final boolean isElderModeFoldAdapterEnabled() {
        return Intrinsics.areEqual(JDMobileConfig.getInstance().getConfig(PersonalConstants.PERSONAL_ORDER_ROUTER_FROM, "elderModeFoldAdapter", "switch", "1"), "1");
    }

    @JvmStatic
    public static final boolean isExpanded(@NotNull Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getWindowSizeByWidth(context) > 0;
    }

    @JvmStatic
    public static final boolean isFoldScreen() {
        return UnAndroidUtils.isFoldScreen();
    }

    @JvmStatic
    public static final boolean supportFoldAdapter(@NotNull Activity context, @NotNull String currentMode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentMode, "currentMode");
        PersonalFoldManager personalFoldManager = INSTANCE;
        PersonalFoldManager personalFoldManager2 = userModeSupportFoldAdapter(currentMode) ? personalFoldManager : null;
        boolean zIsExpanded = false;
        if (personalFoldManager2 != null) {
            if ((AutoSizeUtils.INSTANCE.canUse() ? personalFoldManager2 : null) != null) {
                zIsExpanded = isExpanded(context);
            } else if (!personalFoldManager2.foldDeviceLargeAdapterDegrade() && useLargeScreenCompat() && isExpanded(context)) {
                zIsExpanded = true;
            }
        }
        if (OKLog.I) {
            OKLog.i("PersonalFoldManager", "Call supportFoldAdapter context reference:" + context + ", currentMode:" + currentMode + ", userModeSupportFoldAdapter:" + userModeSupportFoldAdapter(currentMode) + ", foldDeviceLargeAdapterDegrade" + personalFoldManager.foldDeviceLargeAdapterDegrade() + ", useLargeScreenCompat:" + useLargeScreenCompat() + ", isExpanded:" + isExpanded(context) + ", return:" + zIsExpanded);
        }
        return zIsExpanded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String[] supportFoldAdapterModeArray_delegate$lambda$0() {
        return INSTANCE.isElderModeFoldAdapterEnabled() ? new String[]{"0", "2", "3", "1"} : new String[]{"0", "2", "3"};
    }

    @Deprecated(message = "当前大屏适配总开关废弃", replaceWith = @ReplaceWith(expression = "PersonalFoldManager.useLargeScreenCompat()", imports = {}))
    @JvmStatic
    public static final boolean useFoldableOrTabletCompat() {
        return ABTestUtils.useFoldableOrTabletCompat();
    }

    @JvmStatic
    public static final boolean useLargeScreenCompat() {
        return ABTestUtils.useLargeScreenCompat();
    }

    @JvmStatic
    public static final boolean userModeSupportFoldAdapter(@NotNull String currentMode) {
        Intrinsics.checkNotNullParameter(currentMode, "currentMode");
        return ArraysKt.contains(INSTANCE.getSupportFoldAdapterModeArray(), currentMode);
    }
}
