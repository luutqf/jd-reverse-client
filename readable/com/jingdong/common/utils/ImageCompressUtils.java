package com.jingdong.common.utils;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.RequiresApi;
import com.jingdong.jdsdk.config.Configuration;
import com.jingdong.sdk.oklog.OKLog;
import java.io.ByteArrayOutputStream;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/**
 * 逆向注释：`com/jingdong/common/utils/ImageCompressUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`data`、`targetHeight`、`targetWidth`、`valid`。
 *
 * <h3>成员方法（14 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>calculateInSampleSize</code></td><td>3</td></tr>
 * <tr><td>2</td><td>public</td><td><code>compressImage</code></td><td>2</td></tr>
 * <tr><td>3</td><td>private</td><td><code>decodeSampledBitmapFromFile</code></td><td>4</td></tr>
 * <tr><td>4</td><td>private</td><td><code>decodeSampledBitmapFromFileDescriptor</code></td><td>4</td></tr>
 * <tr><td>5</td><td>private</td><td><code>decodeSampledBitmapFromUri</code></td><td>4</td></tr>
 * <tr><td>6</td><td>private</td><td><code>getExifInterface</code></td><td>1</td></tr>
 * <tr><td>7</td><td>private</td><td><code>getExitDegree</code></td><td>1</td></tr>
 * <tr><td>8</td><td>private</td><td><code>readPictureDegree</code></td><td>2</td></tr>
 * <tr><td>9</td><td>private</td><td><code>calculateInSampleSize</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>compressImage</code></td><td>1</td></tr>
 * <tr><td>11</td><td>private</td><td><code>getExifInterface</code></td><td>1</td></tr>
 * <tr><td>12</td><td>private</td><td><code>readPictureDegree</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>compressImage</code></td><td>1</td></tr>
 * <tr><td>14</td><td>private</td><td><code>readPictureDegree</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ImageCompressUtils {
    static final int LONG_LIMIT = 1280;
    static final int SHORT_LIMIT = 128;
    private static final String TAG = "ImageCompressUtils";

    public static class TargetImageInfo {
        public byte[] data;
        public int targetHeight;
        public int targetWidth;
        public boolean valid;
    }

    private static int calculateInSampleSize(BitmapFactory.Options options, int index, int index12) {
        int index13 = options.outHeight;
        int index14 = options.outWidth;
        if (index13 <= index12 && index14 <= index) {
            return 1;
        }
        int iCeil = (int) Math.ceil(index13 / index12);
        int iCeil2 = (int) Math.ceil(index14 / index);
        if (iCeil >= iCeil2) {
            iCeil2 = iCeil;
        }
        while (((iCeil2 - 1) & iCeil2) != 0) {
            iCeil2++;
        }
        return iCeil2;
    }

    public static TargetImageInfo compressImage(Context context, Uri uri) {
        InputStream inputStreamOpenInputStream;
        Bitmap bitmapDecodeSampledBitmapFromUri;
        if (uri != null && context != null) {
            try {
                inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            } catch (FileNotFoundException error11) {
                error11.printStackTrace();
                inputStreamOpenInputStream = null;
            }
            if (inputStreamOpenInputStream == null) {
                return null;
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
            TargetImageInfo targetImageInfoCalculateInSampleSize = calculateInSampleSize(options);
            if (!targetImageInfoCalculateInSampleSize.valid || (bitmapDecodeSampledBitmapFromUri = decodeSampledBitmapFromUri(options, inputStreamOpenInputStream, targetImageInfoCalculateInSampleSize.targetWidth, targetImageInfoCalculateInSampleSize.targetHeight)) == null) {
                return null;
            }
            targetImageInfoCalculateInSampleSize.targetWidth = bitmapDecodeSampledBitmapFromUri.getWidth();
            int height = bitmapDecodeSampledBitmapFromUri.getHeight();
            targetImageInfoCalculateInSampleSize.targetHeight = height;
            int index = targetImageInfoCalculateInSampleSize.targetWidth;
            if (index <= height) {
                height = index;
            }
            if (height < 128) {
                return null;
            }
            int pictureDegree = readPictureDegree(context, uri);
            if (pictureDegree != 0) {
                Matrix matrix = new Matrix();
                matrix.setRotate(pictureDegree);
                bitmapDecodeSampledBitmapFromUri = Bitmap.createBitmap(bitmapDecodeSampledBitmapFromUri, 0, 0, bitmapDecodeSampledBitmapFromUri.getWidth(), bitmapDecodeSampledBitmapFromUri.getHeight(), matrix, true);
            }
            int index12 = Integer.parseInt(Configuration.getProperty(Configuration.DISCUSSUPLOADIMAGE_QUALITY));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapDecodeSampledBitmapFromUri.compress(Bitmap.CompressFormat.JPEG, index12, byteArrayOutputStream);
            targetImageInfoCalculateInSampleSize.data = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.flush();
                byteArrayOutputStream.close();
                if (!bitmapDecodeSampledBitmapFromUri.isRecycled()) {
                    bitmapDecodeSampledBitmapFromUri.recycle();
                }
            } catch (IOException error12) {
                OKLog.e(TAG, error12);
            }
            return targetImageInfoCalculateInSampleSize;
        }
        return null;
    }

    private static Bitmap decodeSampledBitmapFromFile(BitmapFactory.Options options, String text2, int index, int index12) {
        options.inSampleSize = calculateInSampleSize(options, index, index12);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(text2, options);
    }

    private static Bitmap decodeSampledBitmapFromFileDescriptor(BitmapFactory.Options options, FileDescriptor fileDescriptor, int index, int index12) {
        options.inSampleSize = calculateInSampleSize(options, index, index12);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
    }

    private static Bitmap decodeSampledBitmapFromUri(BitmapFactory.Options options, InputStream inputStream, int index, int index12) {
        options.inSampleSize = calculateInSampleSize(options, index, index12);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeStream(inputStream, null, options);
    }

    @RequiresApi(api = 24)
    private static ExifInterface getExifInterface(FileDescriptor fileDescriptor) {
        try {
            JdStatPrefs.a();
            return com.facebook.imagepipeline.producers.g.a(fileDescriptor);
        } catch (IOException error11) {
            OKLog.e(TAG, error11);
            return null;
        }
    }

    private static int getExitDegree(ExifInterface exifInterface) {
        if (exifInterface != null) {
            int attributeInt = exifInterface.getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 1);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt == 6) {
                return 90;
            }
            if (attributeInt == 8) {
                return 270;
            }
        }
        return 0;
    }

    private static int readPictureDegree(Context context, Uri uri) {
        Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"orientation"}, null, null, null);
        int index = 0;
        if (cursorQuery != null) {
            index = cursorQuery.moveToFirst() ? cursorQuery.getInt(0) : 0;
            cursorQuery.close();
        }
        return index;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    private static TargetImageInfo calculateInSampleSize(BitmapFactory.Options options) {
        int index;
        TargetImageInfo targetImageInfo = new TargetImageInfo();
        int index12 = options.outWidth;
        int index13 = options.outHeight;
        targetImageInfo.targetWidth = index12;
        targetImageInfo.targetHeight = index13;
        if (index12 > index13) {
            index = index12;
        } else {
            index = index13;
            index13 = index12;
        }
        if (index13 < 128) {
            targetImageInfo.valid = false;
        } else if (index > 1280) {
            float floatValue11 = index / 1280.0f;
            if (index == index12) {
                targetImageInfo.targetWidth = 1280;
                int index14 = (int) (index13 / floatValue11);
                targetImageInfo.targetHeight = index14;
                if (index14 < 128) {
                    targetImageInfo.valid = false;
                }
            } else {
                targetImageInfo.targetHeight = 1280;
                int index15 = (int) (index13 / floatValue11);
                targetImageInfo.targetWidth = index15;
                if (index15 < 128) {
                    targetImageInfo.valid = false;
                }
            }
        }
        targetImageInfo.valid = true;
        return targetImageInfo;
    }

    @RequiresApi(api = 24)
    public static TargetImageInfo compressImage(FileDescriptor fileDescriptor) {
        Bitmap bitmapDecodeSampledBitmapFromFileDescriptor;
        if (fileDescriptor == null) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
        TargetImageInfo targetImageInfoCalculateInSampleSize = calculateInSampleSize(options);
        if (!targetImageInfoCalculateInSampleSize.valid || (bitmapDecodeSampledBitmapFromFileDescriptor = decodeSampledBitmapFromFileDescriptor(options, fileDescriptor, targetImageInfoCalculateInSampleSize.targetWidth, targetImageInfoCalculateInSampleSize.targetHeight)) == null) {
            return null;
        }
        targetImageInfoCalculateInSampleSize.targetWidth = bitmapDecodeSampledBitmapFromFileDescriptor.getWidth();
        int height = bitmapDecodeSampledBitmapFromFileDescriptor.getHeight();
        targetImageInfoCalculateInSampleSize.targetHeight = height;
        int index = targetImageInfoCalculateInSampleSize.targetWidth;
        if (index <= height) {
            height = index;
        }
        if (height < 128) {
            return null;
        }
        int pictureDegree = readPictureDegree(fileDescriptor);
        if (pictureDegree != 0) {
            Matrix matrix = new Matrix();
            matrix.setRotate(pictureDegree);
            bitmapDecodeSampledBitmapFromFileDescriptor = Bitmap.createBitmap(bitmapDecodeSampledBitmapFromFileDescriptor, 0, 0, bitmapDecodeSampledBitmapFromFileDescriptor.getWidth(), bitmapDecodeSampledBitmapFromFileDescriptor.getHeight(), matrix, true);
        }
        int index12 = Integer.parseInt(Configuration.getProperty(Configuration.DISCUSSUPLOADIMAGE_QUALITY));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapDecodeSampledBitmapFromFileDescriptor.compress(Bitmap.CompressFormat.JPEG, index12, byteArrayOutputStream);
        targetImageInfoCalculateInSampleSize.data = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.flush();
            byteArrayOutputStream.close();
            if (!bitmapDecodeSampledBitmapFromFileDescriptor.isRecycled()) {
                bitmapDecodeSampledBitmapFromFileDescriptor.recycle();
            }
        } catch (IOException error11) {
            OKLog.e(TAG, error11);
        }
        return targetImageInfoCalculateInSampleSize;
    }

    private static ExifInterface getExifInterface(String text2) {
        try {
            return new ExifInterface(text2);
        } catch (IOException error11) {
            OKLog.e(TAG, error11);
            return null;
        }
    }

    @RequiresApi(api = 24)
    private static int readPictureDegree(FileDescriptor fileDescriptor) {
        return getExitDegree(getExifInterface(fileDescriptor));
    }

    public static TargetImageInfo compressImage(String text2) {
        Bitmap bitmapDecodeSampledBitmapFromFile;
        if (!TextUtils.isEmpty(text2)) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(text2, options);
            TargetImageInfo targetImageInfoCalculateInSampleSize = calculateInSampleSize(options);
            if (!targetImageInfoCalculateInSampleSize.valid || (bitmapDecodeSampledBitmapFromFile = decodeSampledBitmapFromFile(options, text2, targetImageInfoCalculateInSampleSize.targetWidth, targetImageInfoCalculateInSampleSize.targetHeight)) == null) {
                return null;
            }
            targetImageInfoCalculateInSampleSize.targetWidth = bitmapDecodeSampledBitmapFromFile.getWidth();
            int height = bitmapDecodeSampledBitmapFromFile.getHeight();
            targetImageInfoCalculateInSampleSize.targetHeight = height;
            int index = targetImageInfoCalculateInSampleSize.targetWidth;
            if (index <= height) {
                height = index;
            }
            if (height < 128) {
                return null;
            }
            int pictureDegree = readPictureDegree(text2);
            if (pictureDegree != 0) {
                Matrix matrix = new Matrix();
                matrix.setRotate(pictureDegree);
                bitmapDecodeSampledBitmapFromFile = Bitmap.createBitmap(bitmapDecodeSampledBitmapFromFile, 0, 0, bitmapDecodeSampledBitmapFromFile.getWidth(), bitmapDecodeSampledBitmapFromFile.getHeight(), matrix, true);
            }
            int index12 = Integer.parseInt(Configuration.getProperty(Configuration.DISCUSSUPLOADIMAGE_QUALITY));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapDecodeSampledBitmapFromFile.compress(Bitmap.CompressFormat.JPEG, index12, byteArrayOutputStream);
            targetImageInfoCalculateInSampleSize.data = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.flush();
                byteArrayOutputStream.close();
                if (!bitmapDecodeSampledBitmapFromFile.isRecycled()) {
                    bitmapDecodeSampledBitmapFromFile.recycle();
                }
            } catch (IOException error11) {
                OKLog.e(TAG, error11);
            }
            return targetImageInfoCalculateInSampleSize;
        }
        return null;
    }

    private static int readPictureDegree(String text2) {
        return getExitDegree(getExifInterface(text2));
    }
}
