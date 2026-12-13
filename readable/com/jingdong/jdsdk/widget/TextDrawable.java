package com.jingdong.jdsdk.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.core.content.ContextCompat;

/**
 * 逆向注释：`com/jingdong/jdsdk/widget/TextDrawable.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（18 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>init</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>dip2px</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>draw</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getIntrinsicHeight</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getIntrinsicWidth</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>setBgColor</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>setBgColorRes</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>setBgSizeDp</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>setDrawableAlpha</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>setRadiusDp</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>setStrokeColor</code></td><td>2</td></tr>
 * <tr><td>12</td><td>public</td><td><code>setStrokeColorRes</code></td><td>2</td></tr>
 * <tr><td>13</td><td>public</td><td><code>setTextColor</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>setTextColorRes</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>setTextSizeSp</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>setTextTypeface</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>sp2px</code></td><td>2</td></tr>
 * <tr><td>18</td><td>public</td><td><code>setRadiusDp</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class TextDrawable extends GradientDrawable {
    private String mContent;
    private Context mContext;
    private TextPaint mTextPaint;
    private int mTextSize;
    private int mTextStroke;
    private Rect rectF;

    public TextDrawable(Context context, String text2) {
        this.mContext = context;
        this.mContent = text2;
        init();
    }

    private void init() {
        TextPaint textPaint = new TextPaint();
        this.mTextPaint = textPaint;
        textPaint.setStyle(Paint.Style.FILL);
        this.mTextPaint.setTextAlign(Paint.Align.CENTER);
        this.mTextPaint.setAntiAlias(true);
    }

    public int dip2px(Context context, float floatValue11) {
        return (int) ((floatValue11 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (TextUtils.isEmpty(this.mContent)) {
            return;
        }
        if (this.rectF == null) {
            this.rectF = copyBounds();
        }
        int iHeight = this.rectF.height();
        if (this.mTextSize == 0) {
            TextPaint textPaint = this.mTextPaint;
            if (iHeight > 2) {
                iHeight--;
            }
            textPaint.setTextSize(iHeight);
        }
        Paint.FontMetrics fontMetrics = this.mTextPaint.getFontMetrics();
        float floatValue11 = fontMetrics.bottom;
        canvas.drawText(this.mContent, this.rectF.exactCenterX(), this.rectF.centerY() + (((floatValue11 - fontMetrics.top) / 2.0f) - floatValue11), this.mTextPaint);
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return getBounds().height();
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return getBounds().width();
    }

    public TextDrawable setBgColor(@ColorInt int index) {
        setColor(index);
        invalidateSelf();
        return this;
    }

    public TextDrawable setBgColorRes(@ColorRes int index) {
        setColor(ContextCompat.getColor(this.mContext, index));
        invalidateSelf();
        return this;
    }

    public TextDrawable setBgSizeDp(int index, int index12) {
        setBounds(0, 0, dip2px(this.mContext, index), dip2px(this.mContext, index12));
        invalidateSelf();
        return this;
    }

    public TextDrawable setDrawableAlpha(int index) {
        setAlpha(index);
        invalidateSelf();
        return this;
    }

    public TextDrawable setRadiusDp(int index) {
        float fDip2px = dip2px(this.mContext, index);
        setCornerRadii(new float[]{fDip2px, fDip2px, fDip2px, fDip2px, fDip2px, fDip2px, fDip2px, fDip2px});
        invalidateSelf();
        return this;
    }

    public TextDrawable setStrokeColor(int index, @ColorInt int index12) {
        setStroke(index, index12);
        invalidateSelf();
        return this;
    }

    public TextDrawable setStrokeColorRes(int index, @ColorRes int index12) {
        setStroke(index, ContextCompat.getColor(this.mContext, index12));
        invalidateSelf();
        return this;
    }

    public TextDrawable setTextColor(@ColorInt int index) {
        this.mTextPaint.setColor(index);
        invalidateSelf();
        return this;
    }

    public TextDrawable setTextColorRes(@ColorRes int index) {
        this.mTextPaint.setColor(ContextCompat.getColor(this.mContext, index));
        invalidateSelf();
        return this;
    }

    public TextDrawable setTextSizeSp(int index) {
        int iSp2px = sp2px(this.mContext, index);
        this.mTextSize = iSp2px;
        this.mTextPaint.setTextSize(iSp2px);
        invalidateSelf();
        return this;
    }

    public TextDrawable setTextTypeface(Typeface typeface) {
        this.mTextPaint.setTypeface(typeface);
        invalidateSelf();
        return this;
    }

    public int sp2px(Context context, float floatValue11) {
        return (int) ((floatValue11 * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    @Deprecated
    public TextDrawable(Context context, String text2, int index) {
        this.mContext = context;
        this.mContent = text2;
        this.mTextStroke = dip2px(context, index);
        init();
    }

    public TextDrawable setRadiusDp(int index, int index12, int index13, int index14) {
        int iDip2px = dip2px(this.mContext, index);
        int iDip2px2 = dip2px(this.mContext, index12);
        int iDip2px3 = dip2px(this.mContext, index13);
        float floatValue11 = iDip2px;
        float floatValue12 = iDip2px2;
        float fDip2px = dip2px(this.mContext, index14);
        float floatValue13 = iDip2px3;
        setCornerRadii(new float[]{floatValue11, floatValue11, floatValue12, floatValue12, fDip2px, fDip2px, floatValue13, floatValue13});
        invalidateSelf();
        return this;
    }
}
