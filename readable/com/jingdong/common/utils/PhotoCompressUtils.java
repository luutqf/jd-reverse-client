package com.jingdong.common.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.pdj.libcore.utils.HourlyGoAddressHelper;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;

/**
 * 逆向注释：`com/jingdong/common/utils/PhotoCompressUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（13 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>calculateInSampleSize</code></td><td>2</td></tr>
 * <tr><td>2</td><td>private</td><td><code>closeQuietly</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>compressPhotoToSize</code></td><td>3</td></tr>
 * <tr><td>4</td><td>private</td><td><code>decodeBitmap</code></td><td>1</td></tr>
 * <tr><td>5</td><td>private</td><td><code>deleteFile</code></td><td>1</td></tr>
 * <tr><td>6</td><td>private</td><td><code>getFileSize</code></td><td>1</td></tr>
 * <tr><td>7</td><td>private</td><td><code>getFileSizeMB</code></td><td>2</td></tr>
 * <tr><td>8</td><td>private</td><td><code>isUri</code></td><td>1</td></tr>
 * <tr><td>9</td><td>private</td><td><code>logException</code></td><td>1</td></tr>
 * <tr><td>10</td><td>private</td><td><code>scaleAndSaveImage</code></td><td>6</td></tr>
 * <tr><td>11</td><td>public</td><td><code>compressPhotoToSize</code></td><td>5</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getFileSize</code></td><td>1</td></tr>
 * <tr><td>13</td><td>private</td><td><code>getFileSizeMB</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class PhotoCompressUtils {
    static final String TAG = "PhotoCompressUtils";

    private static int calculateInSampleSize(int index, int index12) {
        int iMax;
        int index13 = 1;
        if (index > 0 && index12 > 0 && (iMax = Math.max(index, index12)) > 4096) {
            while ((iMax / 2) / index13 >= 4096) {
                index13 *= 2;
            }
        }
        return index13;
    }

    private static void closeQuietly(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean compressPhotoToSize(String text2, String text22, double d11) {
        return compressPhotoToSize(text2, text22, d11, Bitmap.CompressFormat.JPEG, 80);
    }

    private static Bitmap decodeBitmap(String text2) {
        InputStream inputStreamOpenInputStream;
        try {
            if (!isUri(text2)) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(text2, options);
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inSampleSize = calculateInSampleSize(options.outWidth, options.outHeight);
                options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(text2, options2);
                closeQuietly(null);
                return bitmapDecodeFile;
            }
            Context applicationContext = JdSdk.getInstance().getApplication().getApplicationContext();
            if (applicationContext == null) {
                closeQuietly(null);
                return null;
            }
            ContentResolver contentResolver = applicationContext.getContentResolver();
            BitmapFactory.Options options3 = new BitmapFactory.Options();
            options3.inJustDecodeBounds = true;
            inputStreamOpenInputStream = contentResolver.openInputStream(Uri.parse(text2));
            try {
                BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options3);
                closeQuietly(inputStreamOpenInputStream);
                BitmapFactory.Options options4 = new BitmapFactory.Options();
                options4.inSampleSize = calculateInSampleSize(options3.outWidth, options3.outHeight);
                options4.inPreferredConfig = Bitmap.Config.ARGB_8888;
                inputStreamOpenInputStream = contentResolver.openInputStream(Uri.parse(text2));
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options4);
                closeQuietly(inputStreamOpenInputStream);
                return bitmapDecodeStream;
            } catch (Throwable error2) {
                error = error2;
                try {
                    logException(error);
                    return null;
                } finally {
                    closeQuietly(inputStreamOpenInputStream);
                }
            }
        } catch (Throwable error3) {
            error = error3;
            inputStreamOpenInputStream = null;
        }
    }

    private static void deleteFile(String text2) {
        try {
            File file = new File(text2);
            if (file.exists()) {
                file.delete();
            }
        } catch (Throwable error2) {
            logException(error2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:91:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private static double getFileSize(File file) {
        double dAvailable;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        double d11;
        double size;
        if (file == null || !file.exists() || file.isDirectory()) {
            return HourlyGoAddressHelper.ADDRESS_INVALID;
        }
        try {
            dAvailable = file.length();
        } catch (Throwable error2) {
            logException(error2);
            dAvailable = 0.0d;
        }
        FileChannel channel = null;
        if (dAvailable <= HourlyGoAddressHelper.ADDRESS_INVALID) {
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    dAvailable = fileInputStream.available();
                } catch (Throwable error3) {
                    error = error3;
                    try {
                        logException(error);
                        if (fileInputStream != null) {
                        }
                        if (dAvailable <= HourlyGoAddressHelper.ADDRESS_INVALID) {
                            try {
                                fileInputStream2 = new FileInputStream(file);
                                try {
                                    channel = fileInputStream2.getChannel();
                                    size = channel.size();
                                    try {
                                        channel.close();
                                    } catch (Throwable error4) {
                                        logException(error4);
                                    }
                                    try {
                                        fileInputStream2.close();
                                        return size;
                                    } catch (Throwable error5) {
                                        error = error5;
                                        d11 = size;
                                        logException(error);
                                        return d11;
                                    }
                                } catch (Throwable error6) {
                                    error = error6;
                                    try {
                                        logException(error);
                                        if (channel != null) {
                                            try {
                                                channel.close();
                                            } catch (Throwable error7) {
                                                logException(error7);
                                            }
                                        }
                                        if (fileInputStream2 != null) {
                                            try {
                                                fileInputStream2.close();
                                            } catch (Throwable error8) {
                                                error = error8;
                                                d11 = dAvailable;
                                                logException(error);
                                                return d11;
                                            }
                                        }
                                        return dAvailable;
                                    } catch (Throwable error9) {
                                        if (channel != null) {
                                            try {
                                                channel.close();
                                            } catch (Throwable error10) {
                                                logException(error10);
                                            }
                                        }
                                        if (fileInputStream2 == null) {
                                            throw error9;
                                        }
                                        try {
                                            fileInputStream2.close();
                                            throw error9;
                                        } catch (Throwable error11) {
                                            logException(error11);
                                            throw error9;
                                        }
                                    }
                                }
                            } catch (Throwable error12) {
                                error = error12;
                                fileInputStream2 = null;
                            }
                        }
                        return dAvailable;
                    } catch (Throwable error13) {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException error112) {
                                logException(error112);
                            }
                        }
                        throw error13;
                    }
                }
            } catch (Throwable error14) {
                error = error14;
                fileInputStream = null;
            }
            try {
                fileInputStream.close();
            } catch (IOException error122) {
                logException(error122);
            }
        }
        if (dAvailable <= HourlyGoAddressHelper.ADDRESS_INVALID) {
            fileInputStream2 = new FileInputStream(file);
            channel = fileInputStream2.getChannel();
            size = channel.size();
            channel.close();
            fileInputStream2.close();
            return size;
        }
        return dAvailable;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0049 A[DONT_GENERATE, PHI: r0 r1
      0x0049: PHI (r0v4 android.database.Cursor) = (r0v3 android.database.Cursor), (r0v6 android.database.Cursor) binds: [B:22:0x0047, B:19:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0049: PHI (r1v2 long) = (r1v0 long), (r1v4 long) binds: [B:22:0x0047, B:19:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    private static double getFileSizeMB(Context context, String text2) {
        if (!isUri(text2)) {
            return getFileSizeMB(new File(text2));
        }
        if (context == null || TextUtils.isEmpty(text2)) {
            return -1.0d;
        }
        Cursor cursorQuery = null;
        long value = 0;
        try {
            cursorQuery = context.getContentResolver().query(Uri.parse(text2), null, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                value = cursorQuery.getLong(cursorQuery.getColumnIndex("_size"));
            }
            if (cursorQuery != null) {
            }
        } catch (Throwable error2) {
            try {
                logException(error2);
            } finally {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        }
        return value / 1048576.0d;
    }

    private static boolean isUri(String text2) {
        return !TextUtils.isEmpty(text2) && text2.startsWith("content://media/");
    }

    private static void logException(Throwable error2) {
        if (TextUtils.isEmpty(error2.toString())) {
            return;
        }
        error2.toString();
    }

    private static long scaleAndSaveImage(Bitmap bitmap, Bitmap.CompressFormat compressFormat, int index, int index12, int index13, String text2) {
        Bitmap bitmapCreateScaledBitmap;
        FileOutputStream fileOutputStream = null;
        try {
            bitmapCreateScaledBitmap = (index == bitmap.getWidth() && index12 == bitmap.getHeight()) ? bitmap : Bitmap.createScaledBitmap(bitmap, index, index12, true);
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(new File(text2));
                try {
                    bitmapCreateScaledBitmap.compress(compressFormat, index13, fileOutputStream2);
                    fileOutputStream2.flush();
                    long size = fileOutputStream2.getChannel().size();
                    try {
                        fileOutputStream2.close();
                    } catch (Throwable unused) {
                    }
                    if (bitmapCreateScaledBitmap != bitmap && !bitmapCreateScaledBitmap.isRecycled()) {
                        bitmapCreateScaledBitmap.recycle();
                    }
                    return size;
                } catch (Throwable error2) {
                    error = error2;
                    fileOutputStream = fileOutputStream2;
                    try {
                        logException(error);
                        if (bitmapCreateScaledBitmap == null || bitmapCreateScaledBitmap == bitmap) {
                            return -1L;
                        }
                    } finally {
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable unused2) {
                            }
                        }
                        if (bitmapCreateScaledBitmap != null && bitmapCreateScaledBitmap != bitmap && !bitmapCreateScaledBitmap.isRecycled()) {
                            bitmapCreateScaledBitmap.recycle();
                        }
                    }
                }
            } catch (Throwable error3) {
                error = error3;
            }
        } catch (Throwable error4) {
            error = error4;
            bitmapCreateScaledBitmap = null;
        }
    }

    public static boolean compressPhotoToSize(String text2, String text22, double d11, Bitmap.CompressFormat compressFormat, int index) {
        Bitmap bitmapDecodeBitmap;
        boolean flag = false;
        if (!TextUtils.isEmpty(text2) && !TextUtils.isEmpty(text22) && d11 > HourlyGoAddressHelper.ADDRESS_INVALID) {
            double fileSize = getFileSize(text2);
            if (fileSize > HourlyGoAddressHelper.ADDRESS_INVALID && fileSize > d11) {
                Bitmap.CompressFormat compressFormat2 = compressFormat == null ? Bitmap.CompressFormat.JPEG : compressFormat;
                try {
                    bitmapDecodeBitmap = decodeBitmap(text2);
                    if (bitmapDecodeBitmap == null) {
                        if (bitmapDecodeBitmap != null && !bitmapDecodeBitmap.isRecycled()) {
                            bitmapDecodeBitmap.recycle();
                        }
                        return false;
                    }
                    try {
                        File parentFile = new File(text22).getParentFile();
                        if (parentFile != null && !parentFile.exists()) {
                            parentFile.mkdirs();
                        }
                        int width = bitmapDecodeBitmap.getWidth();
                        int height = bitmapDecodeBitmap.getHeight();
                        if (width > 0 && height > 0) {
                            long jScaleAndSaveImage = scaleAndSaveImage(bitmapDecodeBitmap, compressFormat2, width, height, index, text22);
                            int index12 = 0;
                            while (true) {
                                double d12 = jScaleAndSaveImage;
                                if (d12 <= d11) {
                                    break;
                                }
                                deleteFile(text22);
                                int iFloor = (int) Math.floor(Math.sqrt((0.9d * d11) / d12) * ((double) width));
                                height = (int) ((iFloor / width) * height);
                                if (iFloor <= 0 || height <= 0) {
                                    break;
                                    break;
                                }
                                jScaleAndSaveImage = scaleAndSaveImage(bitmapDecodeBitmap, compressFormat2, iFloor, height, index, text22);
                                index12++;
                                if (index12 > 10) {
                                    break;
                                }
                                width = iFloor;
                            }
                            if (jScaleAndSaveImage > 0 && jScaleAndSaveImage <= d11) {
                                flag = true;
                            }
                            if (!bitmapDecodeBitmap.isRecycled()) {
                                bitmapDecodeBitmap.recycle();
                            }
                            return flag;
                        }
                        if (!bitmapDecodeBitmap.isRecycled()) {
                            bitmapDecodeBitmap.recycle();
                        }
                        return false;
                    } catch (Throwable error2) {
                        error = error2;
                        try {
                            logException(error);
                            return false;
                        } finally {
                            if (bitmapDecodeBitmap != null && !bitmapDecodeBitmap.isRecycled()) {
                                bitmapDecodeBitmap.recycle();
                            }
                        }
                    }
                } catch (Throwable error3) {
                    error = error3;
                    bitmapDecodeBitmap = null;
                }
            }
        }
        return false;
    }

    public static double getFileSize(String text2) {
        return isUri(text2) ? getFileSizeMB(JdSdk.getInstance().getApplication().getApplicationContext(), text2) * 1024.0d * 1024.0d : getFileSize(new File(text2));
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0054 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private static double getFileSizeMB(File file) {
        double dAvailable;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        double d11;
        double size;
        if (file == null || !file.exists() || file.isDirectory()) {
            return HourlyGoAddressHelper.ADDRESS_INVALID;
        }
        try {
            dAvailable = (file.length() / 1024.0d) / 1024.0d;
        } catch (Throwable error2) {
            logException(error2);
            dAvailable = 0.0d;
        }
        FileChannel channel = null;
        if (dAvailable <= HourlyGoAddressHelper.ADDRESS_INVALID) {
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    dAvailable = (((double) fileInputStream.available()) / 1024.0d) / 1024.0d;
                } catch (Throwable error3) {
                    error = error3;
                    try {
                        logException(error);
                        if (fileInputStream != null) {
                        }
                        if (dAvailable <= HourlyGoAddressHelper.ADDRESS_INVALID) {
                            try {
                                fileInputStream2 = new FileInputStream(file);
                                try {
                                    channel = fileInputStream2.getChannel();
                                    size = (channel.size() / 1024.0d) / 1024.0d;
                                    try {
                                        channel.close();
                                    } catch (Throwable error4) {
                                        logException(error4);
                                    }
                                    try {
                                        fileInputStream2.close();
                                        return size;
                                    } catch (Throwable error5) {
                                        error = error5;
                                        d11 = size;
                                        logException(error);
                                        return d11;
                                    }
                                } catch (Throwable error6) {
                                    error = error6;
                                    try {
                                        logException(error);
                                        if (channel != null) {
                                            try {
                                                channel.close();
                                            } catch (Throwable error7) {
                                                logException(error7);
                                            }
                                        }
                                        if (fileInputStream2 != null) {
                                            try {
                                                fileInputStream2.close();
                                            } catch (Throwable error8) {
                                                error = error8;
                                                d11 = dAvailable;
                                                logException(error);
                                                return d11;
                                            }
                                        }
                                        return dAvailable;
                                    } catch (Throwable error9) {
                                        if (channel != null) {
                                            try {
                                                channel.close();
                                            } catch (Throwable error10) {
                                                logException(error10);
                                            }
                                        }
                                        if (fileInputStream2 == null) {
                                            throw error9;
                                        }
                                        try {
                                            fileInputStream2.close();
                                            throw error9;
                                        } catch (Throwable error11) {
                                            logException(error11);
                                            throw error9;
                                        }
                                    }
                                }
                            } catch (Throwable error12) {
                                error = error12;
                                fileInputStream2 = null;
                            }
                        }
                        return dAvailable;
                    } catch (Throwable error13) {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException error112) {
                                logException(error112);
                            }
                        }
                        throw error13;
                    }
                }
            } catch (Throwable error14) {
                error = error14;
                fileInputStream = null;
            }
            try {
                fileInputStream.close();
            } catch (IOException error122) {
                logException(error122);
            }
        }
        if (dAvailable <= HourlyGoAddressHelper.ADDRESS_INVALID) {
            fileInputStream2 = new FileInputStream(file);
            channel = fileInputStream2.getChannel();
            size = (channel.size() / 1024.0d) / 1024.0d;
            channel.close();
            fileInputStream2.close();
            return size;
        }
        return dAvailable;
    }
}
