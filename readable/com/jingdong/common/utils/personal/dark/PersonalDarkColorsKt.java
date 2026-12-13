package com.jingdong.common.utils.personal.dark;

import android.view.View;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/personal/dark/PersonalDarkColorsKt.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>darkB1</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>darkB2</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>darkB3</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>darkC1</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>darkC2</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class PersonalDarkColorsKt {
    @Nullable
    public static final Unit darkB1(@Nullable View view) {
        if (view == null) {
            return null;
        }
        view.setBackgroundColor(PersonalDarkColors.INSTANCE.darkB1(view.getContext()));
        return Unit.INSTANCE;
    }

    @Nullable
    public static final Unit darkB2(@Nullable View view) {
        if (view == null) {
            return null;
        }
        view.setBackgroundColor(PersonalDarkColors.INSTANCE.darkB2(view.getContext()));
        return Unit.INSTANCE;
    }

    @Nullable
    public static final Unit darkB3(@Nullable View view) {
        if (view == null) {
            return null;
        }
        view.setBackgroundColor(PersonalDarkColors.INSTANCE.darkB3(view.getContext()));
        return Unit.INSTANCE;
    }

    @Nullable
    public static final Unit darkC1(@Nullable TextView textView) {
        if (textView == null) {
            return null;
        }
        textView.setTextColor(PersonalDarkColors.INSTANCE.darkC1(textView.getContext()));
        return Unit.INSTANCE;
    }

    @Nullable
    public static final Unit darkC2(@Nullable TextView textView) {
        if (textView == null) {
            return null;
        }
        textView.setTextColor(PersonalDarkColors.INSTANCE.darkC2(textView.getContext()));
        return Unit.INSTANCE;
    }
}
