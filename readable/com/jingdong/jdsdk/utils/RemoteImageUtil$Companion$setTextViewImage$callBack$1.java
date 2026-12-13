package com.jingdong.jdsdk.utils;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/**
 * 逆向注释：`com/jingdong/jdsdk/utils/RemoteImageUtil$Companion$setTextViewImage$callBack$1.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>onCallDrawable</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class RemoteImageUtil$Companion$setTextViewImage$callBack$1 implements RemoteImageUtil.ImageRequestCallBack {
    final /* synthetic */ int $color;
    final /* synthetic */ int $height;
    final /* synthetic */ int $padding;
    final /* synthetic */ TextView $textView;
    final /* synthetic */ RemoteImageUtil.TextViewType $type;
    final /* synthetic */ int $width;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RemoteImageUtil.TextViewType.values().length];
            try {
                iArr[RemoteImageUtil.TextViewType.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RemoteImageUtil.TextViewType.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RemoteImageUtil.TextViewType.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RemoteImageUtil.TextViewType.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    RemoteImageUtil$Companion$setTextViewImage$callBack$1(int index, int index12, int index13, TextView textView, int index14, RemoteImageUtil.TextViewType textViewType) {
        this.$width = index;
        this.$height = index12;
        this.$color = index13;
        this.$textView = textView;
        this.$padding = index14;
        this.$type = textViewType;
    }

    @Override // com.jingdong.jdsdk.utils.RemoteImageUtil.ImageRequestCallBack
    public void onCallDrawable(Drawable drawable) {
        if (drawable != null) {
            drawable.setBounds(0, 0, this.$width, this.$height);
        }
        if (this.$color != -1) {
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(this.$color, PorterDuff.Mode.SRC_ATOP));
            }
        } else if (drawable != null) {
            drawable.clearColorFilter();
        }
        this.$textView.setCompoundDrawablePadding(this.$padding);
        int index = WhenMappings.$EnumSwitchMapping$0[this.$type.ordinal()];
        if (index == 1) {
            this.$textView.setCompoundDrawables(drawable, null, null, null);
        } else if (index == 2) {
            this.$textView.setCompoundDrawables(null, drawable, null, null);
        } else if (index == 3) {
            this.$textView.setCompoundDrawables(null, null, drawable, null);
        } else {
            if (index != 4) {
                throw new NoWhenBranchMatchedException();
            }
            this.$textView.setCompoundDrawables(null, null, null, drawable);
        }
        this.$textView.requestLayout();
    }
}
