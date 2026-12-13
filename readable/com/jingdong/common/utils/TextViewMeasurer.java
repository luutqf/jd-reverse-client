package com.jingdong.common.utils;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.jingdong.sdk.utils.DPIUtil;

/**
 * 逆向注释：`com/jingdong/common/utils/TextViewMeasurer.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>measureTextWidth</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class TextViewMeasurer {
    public static int measureTextWidth(Context context, SpannableStringBuilder spannableStringBuilder, int index, int index12) {
        TextView textView = new TextView(context);
        textView.setText(spannableStringBuilder);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, index);
        textView.setIncludeFontPadding(false);
        textView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(DPIUtil.dip2px(index12), Integer.MIN_VALUE));
        return DPIUtil.px2dip(textView.getMeasuredWidth());
    }
}
