package com.jingdong.common.utils;

import android.graphics.Color;
import android.view.View;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/**
 * 逆向注释：`com/jingdong/common/utils/ViewExtKt.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>isOnDarkMode</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>setBackgroundColor</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class ViewExtKt {
    public static final boolean isOnDarkMode(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return DeepDarkChangeManager.getInstance().getUIMode() == 1;
    }

    public static final void setBackgroundColor(@NotNull View view, @NotNull String lightColor, @NotNull String darkColor) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(lightColor, "lightColor");
        Intrinsics.checkNotNullParameter(darkColor, "darkColor");
        try {
            if (isOnDarkMode(view)) {
                int color = Color.parseColor(darkColor);
                Result.Companion companion = Result.INSTANCE;
                view.setBackgroundColor(color);
                Result.m258constructorimpl(Unit.INSTANCE);
            } else {
                int color2 = Color.parseColor(lightColor);
                Result.Companion companion2 = Result.INSTANCE;
                view.setBackgroundColor(color2);
                Result.m258constructorimpl(Unit.INSTANCE);
            }
        } catch (Throwable error2) {
            Result.Companion companion3 = Result.INSTANCE;
            Result.m258constructorimpl(ResultKt.createFailure(error2));
        }
    }
}
