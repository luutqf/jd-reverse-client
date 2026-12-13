package com.jingdong.jdsdk.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.facebook.common.logging.FLog;
import com.facebook.drawee.R;
import com.jingdong.JdImageToolKit;

/**
 * 逆向注释：`com/jingdong/jdsdk/widget/ExceptionDrawable.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>dip2px</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>draw</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getOpacity</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>setAlpha</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>setColorFilter</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ExceptionDrawable extends Drawable {
    private static final String TAG = "ExceptionDrawable";
    private static Bitmap bitmap = null;
    private static int defaultTextSize = 12;
    private static int height = 0;
    private static float mDensity = 160.0f;
    private static int width;
    private int customTextSize;
    private int imageToTextGap;
    protected Paint paint;
    private final String text;

    public ExceptionDrawable(Context context, String text2) {
        this.imageToTextGap = -1;
        this.customTextSize = -1;
        Paint paint = new Paint();
        this.paint = paint;
        paint.setColor(-7829368);
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setTextAlign(Paint.Align.CENTER);
        this.paint.setAntiAlias(true);
        this.text = text2;
        if (bitmap == null) {
            try {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) JdImageToolKit.getContext().getResources().getDrawable(R.drawable.image_logo);
                if (bitmapDrawable == null) {
                    return;
                }
                Bitmap bitmap2 = bitmapDrawable.getBitmap();
                bitmap = bitmap2;
                if (bitmap2 == null) {
                    return;
                }
                width = bitmap2.getWidth();
                height = bitmap.getHeight();
            } catch (Throwable error2) {
                error2.printStackTrace();
            }
        }
    }

    public static int dip2px(float floatValue11) {
        return (int) ((floatValue11 * (mDensity / 53.0f)) + 0.5f);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        FLog.d(ExceptionDrawable.class.getName(), "draw() -->> mDensity =" + mDensity);
        if (this.customTextSize < 0) {
            this.customTextSize = defaultTextSize;
        }
        if (this.imageToTextGap < 0) {
            this.imageToTextGap = 10;
        }
        this.paint.setTextSize(dip2px(this.customTextSize));
        Rect bounds = getBounds();
        float fWidth = bounds.right - (bounds.width() / 2);
        float fHeight = bounds.bottom - (bounds.height() / 2);
        canvas.drawText(this.text, fWidth, fHeight, this.paint);
        Bitmap bitmap2 = bitmap;
        if (bitmap2 != null) {
            canvas.drawBitmap(bitmap2, fWidth - (width / 2), (fHeight - (height / 2)) + dip2px(this.imageToTextGap), this.paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int index) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public ExceptionDrawable(String text2) {
        this.imageToTextGap = -1;
        this.customTextSize = -1;
        Paint paint = new Paint();
        this.paint = paint;
        paint.setColor(-7829368);
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setTextAlign(Paint.Align.CENTER);
        this.paint.setAntiAlias(true);
        this.text = text2;
        if (bitmap == null) {
            try {
                Bitmap bitmap2 = ((BitmapDrawable) JdImageToolKit.getContext().getResources().getDrawable(R.drawable.image_logo)).getBitmap();
                bitmap = bitmap2;
                width = bitmap2.getWidth();
                height = bitmap.getHeight();
            } catch (Throwable error2) {
                error2.printStackTrace();
            }
        }
    }

    public ExceptionDrawable(String text2, int index, int index12) {
        this.imageToTextGap = -1;
        this.customTextSize = -1;
        Paint paint = new Paint();
        this.paint = paint;
        paint.setColor(-7829368);
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setTextAlign(Paint.Align.CENTER);
        this.paint.setAntiAlias(true);
        this.text = text2;
        this.customTextSize = index;
        this.imageToTextGap = index12;
        if (bitmap == null) {
            try {
                Bitmap bitmap2 = ((BitmapDrawable) JdImageToolKit.getContext().getResources().getDrawable(R.drawable.image_logo)).getBitmap();
                bitmap = bitmap2;
                width = bitmap2.getWidth();
                height = bitmap.getHeight();
            } catch (Throwable error2) {
                error2.printStackTrace();
            }
        }
    }
}
