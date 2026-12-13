package com.jingdong.common.utils;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.jingdong.common.BaseFrameUtil;
import com.jingdong.common.frame.IMainActivity;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.utils.DPIUtil;
import com.jingdong.jdsdk.utils.cache.GlobalImageCache;
import com.jingdong.sdk.oklog.OKLog;
import com.novoda.imageloader.core.bitmap.BitmapUtil;
import java.io.File;
import java.io.InputStream;

/**
 * 逆向注释：`com/jingdong/common/utils/ImageUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（29 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>createInputWay</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getByteArray</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getFile</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getInputStream</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getResourceId</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>setByteArray</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>setFile</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>setInputStream</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>setResourceId</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>createBitmap</code></td><td>3</td></tr>
 * <tr><td>11</td><td>public</td><td><code>drawableToBitmap</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>drawableToDrawable16</code></td><td>1</td></tr>
 * <tr><td>13</td><td>private</td><td><code>getLayoutInflater</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>getRoundedCornerBitmap</code></td><td>2</td></tr>
 * <tr><td>15</td><td>public</td><td><code>getSelectFileIntent</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>inflate</code></td><td>2</td></tr>
 * <tr><td>17</td><td>public</td><td><code>isBitmapCanUse</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>loadImageWithCache</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>scaleDrawable</code></td><td>3</td></tr>
 * <tr><td>20</td><td>public</td><td><code>toRoundBitmap</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>toRoundCorner</code></td><td>2</td></tr>
 * <tr><td>22</td><td>public</td><td><code>zoomDrawable</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>createBitmap</code></td><td>2</td></tr>
 * <tr><td>24</td><td>private</td><td><code>getLayoutInflater</code></td><td>1</td></tr>
 * <tr><td>25</td><td>public</td><td><code>getRoundedCornerBitmap</code></td><td>2</td></tr>
 * <tr><td>26</td><td>public</td><td><code>inflate</code></td><td>3</td></tr>
 * <tr><td>27</td><td>public</td><td><code>toRoundBitmap</code></td><td>3</td></tr>
 * <tr><td>28</td><td>public</td><td><code>inflate</code></td><td>3</td></tr>
 * <tr><td>29</td><td>public</td><td><code>inflate</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ImageUtil {
    private static final String TAG = "ImageUtil";

    public interface ImageLoadListener {
        void onError(GlobalImageCache.BitmapDigest bitmapDigest);

        void onProgress(GlobalImageCache.BitmapDigest bitmapDigest, int index, int index12);

        void onStart(GlobalImageCache.BitmapDigest bitmapDigest);

        void onSuccess(GlobalImageCache.BitmapDigest bitmapDigest, Bitmap bitmap);
    }

    public static class InputWay {
        private byte[] byteArray;
        private File file;
        private InputStream inputStream;
        private int resourceId;

        public static InputWay createInputWay(HttpResponse httpResponse) {
            InputWay inputWay = new InputWay();
            if (httpResponse != null) {
                inputWay.setByteArray(httpResponse.getInputData());
                inputWay.setFile(httpResponse.getSaveFile());
            }
            return inputWay;
        }

        public byte[] getByteArray() {
            return this.byteArray;
        }

        public File getFile() {
            return this.file;
        }

        public InputStream getInputStream() {
            return this.inputStream;
        }

        public int getResourceId() {
            return this.resourceId;
        }

        public void setByteArray(byte[] bytes) {
            this.byteArray = bytes;
        }

        public void setFile(File file) {
            this.file = file;
        }

        public void setInputStream(InputStream inputStream) {
            this.inputStream = inputStream;
        }

        public void setResourceId(int index) {
            this.resourceId = index;
        }
    }

    public static Bitmap createBitmap(InputWay inputWay, int index, int index12) {
        Bitmap bitmapDecodeByteArray;
        if (OKLog.D) {
            OKLog.d(ImageUtil.class.getName(), "createBitmap() width=" + index + " height=" + index12 + " -->> ");
        }
        if (index > DPIUtil.dip2px(666.0f)) {
            index = DPIUtil.dip2px(666.0f);
        }
        if (index12 > DPIUtil.dip2px(666.0f)) {
            index12 = DPIUtil.dip2px(666.0f);
        }
        if (index == 0 && index12 == 0) {
            index = DPIUtil.dip2px(666.0f);
            index12 = DPIUtil.dip2px(666.0f);
        }
        BitmapUtil bitmapUtil = new BitmapUtil();
        Bitmap bitmapScaleBitmap = null;
        for (int index13 = 0; index13 < 2; index13++) {
            if (inputWay.getResourceId() != 0) {
                bitmapScaleBitmap = bitmapUtil.decodeResourceBitmapAndScale(JdSdk.getInstance().getApplication(), index, index12, inputWay.getResourceId(), false);
            } else if (inputWay.getFile() != null) {
                bitmapScaleBitmap = bitmapUtil.decodeFileAndScale(inputWay.getFile(), index, index12, false);
            } else if (inputWay.getInputStream() == null && inputWay.getByteArray() != null) {
                try {
                    bitmapDecodeByteArray = BitmapFactory.decodeByteArray(inputWay.getByteArray(), 0, inputWay.getByteArray().length);
                } catch (Throwable unused) {
                    bitmapDecodeByteArray = null;
                }
                bitmapScaleBitmap = bitmapDecodeByteArray == null ? null : bitmapUtil.scaleBitmap(bitmapDecodeByteArray, index, index12, false);
            }
            if (bitmapScaleBitmap != null) {
                break;
            }
            GlobalImageCache.getLruBitmapCache().clean();
        }
        if (OKLog.D && bitmapScaleBitmap != null) {
            OKLog.d(ImageUtil.class.getName(), "createBitmap() return width=" + bitmapScaleBitmap.getWidth() + " height=" + bitmapScaleBitmap.getHeight() + " -->> ");
        }
        return bitmapScaleBitmap;
    }

    public static Bitmap drawableToBitmap(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static Drawable drawableToDrawable16(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_4444);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        return new BitmapDrawable(bitmapCreateBitmap);
    }

    private static LayoutInflater getLayoutInflater() {
        Context thisActivity;
        IMyActivity currentMyActivity = BaseFrameUtil.getInstance().getCurrentMyActivity();
        IMainActivity mainFrameActivity = BaseFrameUtil.getInstance().getMainFrameActivity();
        if (currentMyActivity != null) {
            thisActivity = currentMyActivity.getThisActivity();
        } else {
            thisActivity = mainFrameActivity != null ? mainFrameActivity.getThisActivity() : JdSdk.getInstance().getApplication();
        }
        return getLayoutInflater(thisActivity);
    }

    public static Bitmap getRoundedCornerBitmap(Bitmap bitmap, float floatValue11) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawRoundRect(rectF, floatValue11, floatValue11, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return bitmapCreateBitmap;
    }

    public static Intent getSelectFileIntent() {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        return intent;
    }

    public static View inflate(int index, ViewGroup viewGroup) {
        try {
            return getLayoutInflater().inflate(index, viewGroup);
        } catch (Throwable unused) {
            GlobalImageCache.getLruBitmapCache().clean();
            return getLayoutInflater().inflate(index, viewGroup);
        }
    }

    public static boolean isBitmapCanUse(Bitmap bitmap) {
        return (bitmap == null || bitmap.isRecycled()) ? false : true;
    }

    public static Bitmap loadImageWithCache(GlobalImageCache.BitmapDigest bitmapDigest) {
        Bitmap bitmap = GlobalImageCache.getLruBitmapCache().get(bitmapDigest);
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        return bitmap;
    }

    public static Drawable scaleDrawable(Drawable drawable, float floatValue11, float floatValue12) {
        try {
            Bitmap bitmapDrawableToBitmap = drawableToBitmap(drawable);
            int width = bitmapDrawableToBitmap.getWidth();
            int height = bitmapDrawableToBitmap.getHeight();
            Matrix matrix = new Matrix();
            matrix.postScale(DPIUtil.getDefaultDisplay().getWidth() / floatValue11, DPIUtil.getDefaultDisplay().getHeight() / floatValue12);
            return new BitmapDrawable(Bitmap.createBitmap(bitmapDrawableToBitmap, 0, 0, width, height, matrix, true));
        } catch (Exception error11) {
            OKLog.e(TAG, error11);
            return drawable;
        }
    }

    public static Bitmap toRoundBitmap(Bitmap bitmap) {
        float floatValue11;
        float floatValue12;
        float floatValue13;
        float floatValue14;
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width <= height) {
                floatValue14 = width / 2;
                floatValue13 = width;
                floatValue12 = floatValue13;
                floatValue11 = 0.0f;
            } else {
                floatValue11 = (width - height) / 2;
                floatValue12 = height;
                floatValue13 = width - floatValue11;
                width = height;
                floatValue14 = height / 2;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, width, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Paint paint = new Paint();
            Rect rect = new Rect((int) floatValue11, (int) 0.0f, (int) floatValue13, (int) floatValue12);
            Rect rect2 = new Rect((int) 0.0f, (int) 0.0f, (int) floatValue12, (int) floatValue12);
            RectF rectF = new RectF(rect2);
            paint.setAntiAlias(true);
            canvas.drawARGB(0, 0, 0, 0);
            paint.setColor(-12434878);
            canvas.drawRoundRect(rectF, floatValue14, floatValue14, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            canvas.drawBitmap(bitmap, rect, rect2, paint);
            paint.setColor(-1140850689);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(DPIUtil.dip2px(4.0f));
            canvas.drawCircle((rectF.right - rectF.left) / 2.0f, (rectF.bottom - rectF.top) / 2.0f, floatValue14, paint);
            return bitmapCreateBitmap;
        } catch (Throwable error2) {
            OKLog.e(TAG, error2);
            return bitmap;
        }
    }

    public static Bitmap toRoundCorner(Bitmap bitmap, int index) {
        if (OKLog.D) {
            OKLog.d(ImageUtil.class.getName(), "toRoundCorner() dp -->> " + index);
        }
        float fDip2px = DPIUtil.dip2px(index);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawRoundRect(rectF, fDip2px, fDip2px, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        bitmap.recycle();
        if (OKLog.D) {
            OKLog.d(ImageUtil.class.getName(), "toRoundCorner() bitmap -->> " + bitmapCreateBitmap);
        }
        return bitmapCreateBitmap;
    }

    public static Drawable zoomDrawable(Drawable drawable) {
        Bitmap bitmapDrawableToBitmap = drawableToBitmap(drawable);
        return new BitmapDrawable(Bitmap.createBitmap(bitmapDrawableToBitmap, 0, 0, bitmapDrawableToBitmap.getWidth(), (int) (((double) bitmapDrawableToBitmap.getHeight()) * 0.65d)));
    }

    public static Bitmap createBitmap(InputWay inputWay, GlobalImageCache.BitmapDigest bitmapDigest) {
        if (bitmapDigest.isLarge()) {
            if (OKLog.D) {
                OKLog.d(ImageUtil.class.getName(), "createBitmap() bitmapDigest isLarge let cleanMost  -->> ");
            }
            GlobalImageCache.getLruBitmapCache().cleanMost();
        }
        Bitmap bitmapCreateBitmap = createBitmap(inputWay, bitmapDigest.getWidth(), bitmapDigest.getHeight());
        if (bitmapCreateBitmap == null) {
            return null;
        }
        return bitmapDigest.getRound() != 0 ? toRoundCorner(bitmapCreateBitmap, bitmapDigest.getRound()) : bitmapCreateBitmap;
    }

    private static LayoutInflater getLayoutInflater(Context context) {
        return (LayoutInflater) context.getSystemService("layout_inflater");
    }

    public static Bitmap getRoundedCornerBitmap(Drawable drawable, float floatValue11) {
        return getRoundedCornerBitmap(drawableToBitmap(drawable), floatValue11);
    }

    public static View inflate(int index, ViewGroup viewGroup, boolean flag) {
        try {
            return getLayoutInflater().inflate(index, viewGroup, flag);
        } catch (Throwable unused) {
            GlobalImageCache.getLruBitmapCache().clean();
            return getLayoutInflater().inflate(index, viewGroup, flag);
        }
    }

    public static Bitmap toRoundBitmap(Bitmap bitmap, int index, int index12) {
        float floatValue11;
        float floatValue12;
        float floatValue13;
        float floatValue14;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int index13 = width > height ? height : width;
        if (OKLog.D) {
            OKLog.d("ImageUile", "toRoundBitmap width-->> " + width);
            OKLog.d("ImageUile", "toRoundBitmap height-->> " + height);
            OKLog.d("ImageUile", "toRoundBitmap dw-->> " + index13);
            OKLog.d("ImageUile", "toRoundBitmap dh-->> " + index13);
        }
        if (index13 < width || index13 < height) {
            try {
                bitmap = Bitmap.createScaledBitmap(bitmap, index13, index13, true);
            } catch (Throwable unused) {
                GlobalImageCache.getLruBitmapCache().clean();
                try {
                    bitmap = Bitmap.createScaledBitmap(bitmap, index13, index13, true);
                } catch (Throwable error2) {
                    if (OKLog.E) {
                        OKLog.e(TAG, " -->> ", error2);
                    }
                }
            }
        }
        int index14 = width > index13 ? index13 : width;
        if (height <= index13) {
            index13 = height;
        }
        if (width <= height) {
            floatValue11 = index14 / 2;
            floatValue13 = index14;
            floatValue14 = floatValue13;
            floatValue12 = 0.0f;
        } else {
            floatValue11 = index13 / 2;
            floatValue12 = (index14 - index13) / 2;
            floatValue13 = index14 - floatValue12;
            floatValue14 = index13;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(index14, index13, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect((int) floatValue12, (int) 0.0f, (int) floatValue13, (int) floatValue14);
        Rect rect2 = new Rect((int) 0.0f, (int) 0.0f, (int) floatValue14, (int) floatValue14);
        RectF rectF = new RectF(rect2);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawRoundRect(rectF, floatValue11, floatValue11, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect2, paint);
        return bitmapCreateBitmap;
    }

    public static View inflate(Context context, int index, ViewGroup viewGroup) {
        try {
            return getLayoutInflater(context).inflate(index, viewGroup);
        } catch (Throwable unused) {
            GlobalImageCache.getLruBitmapCache().clean();
            return getLayoutInflater(context).inflate(index, viewGroup);
        }
    }

    public static View inflate(Context context, int index, ViewGroup viewGroup, boolean flag) {
        try {
            return getLayoutInflater(context).inflate(index, viewGroup, flag);
        } catch (Throwable unused) {
            GlobalImageCache.getLruBitmapCache().clean();
            return getLayoutInflater(context).inflate(index, viewGroup, flag);
        }
    }
}
