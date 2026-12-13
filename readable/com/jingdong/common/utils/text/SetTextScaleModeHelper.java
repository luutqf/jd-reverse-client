package com.jingdong.common.utils.text;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/**
 * 逆向注释：`com/jingdong/common/utils/text/SetTextScaleModeHelper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>setTextSizeScaleMode</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class SetTextScaleModeHelper {

    @NotNull
    public static final SetTextScaleModeHelper INSTANCE = new SetTextScaleModeHelper();

    private SetTextScaleModeHelper() {
    }

    @JvmStatic
    public static final void setTextSizeScaleMode(@NotNull String textScaleMode) {
        Intrinsics.checkNotNullParameter(textScaleMode, "textScaleMode");
        TextSizeSharedPreferences.getSharePreferences().edit().putString(ScaleModeConstants.TEXT_SCALE_MODE_KEY, textScaleMode).apply();
        TextScaleModeHelper.Companion companion = TextScaleModeHelper.INSTANCE;
        companion.getInstance().setLastTextScaleMode$personallib(textScaleMode);
        companion.getInstance().dispatchOnTextSizeChange$personallib();
    }
}
