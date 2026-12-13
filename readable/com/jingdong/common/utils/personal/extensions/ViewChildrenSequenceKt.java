package com.jingdong.common.utils.personal.extensions;

import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/personal/extensions/ViewChildrenSequenceKt.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>firstChildOrNull</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class ViewChildrenSequenceKt {
    @Nullable
    public static final View firstChildOrNull(@NotNull ViewGroup viewGroup, @NotNull Function1<? super View, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int childCount = viewGroup.getChildCount();
        for (int index = 0; index < childCount; index++) {
            View childAt = viewGroup.getChildAt(index);
            Intrinsics.checkNotNull(childAt);
            if (predicate.invoke(childAt).booleanValue()) {
                return childAt;
            }
        }
        return null;
    }
}
