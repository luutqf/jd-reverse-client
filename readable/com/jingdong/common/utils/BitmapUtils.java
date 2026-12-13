package com.jingdong.common.utils;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;

/**
 * 逆向注释：`com/jingdong/common/utils/BitmapUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>cropBitmap</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getCircleBitmap</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class BitmapUtils {
    public static Bitmap cropBitmap(Bitmap bitmap) {
        int iMin = Math.min(bitmap.getWidth(), bitmap.getHeight());
        return Bitmap.createBitmap(bitmap, (bitmap.getWidth() - iMin) / 2, (bitmap.getHeight() - iMin) / 2, iMin, iMin);
    }

    public static Bitmap getCircleBitmap(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        Bitmap bitmapCropBitmap = cropBitmap(bitmap);
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCropBitmap.getWidth(), bitmapCropBitmap.getHeight(), Bitmap.Config.ARGB_4444);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Paint paint = new Paint();
            Rect rect = new Rect(0, 0, bitmapCropBitmap.getWidth(), bitmapCropBitmap.getHeight());
            RectF rectF = new RectF(new Rect(0, 0, bitmapCropBitmap.getWidth(), bitmapCropBitmap.getHeight()));
            float width = bitmapCropBitmap.getWidth();
            paint.setAntiAlias(true);
            canvas.drawARGB(0, 0, 0, 0);
            paint.setColor(-1);
            canvas.drawRoundRect(rectF, width, width, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            canvas.drawBitmap(bitmapCropBitmap, new Rect(0, 0, bitmapCropBitmap.getWidth(), bitmapCropBitmap.getHeight()), rect, paint);
            bitmapCropBitmap.recycle();
            return bitmapCreateBitmap;
        } catch (Exception unused) {
            return bitmapCropBitmap;
        }
    }
}
