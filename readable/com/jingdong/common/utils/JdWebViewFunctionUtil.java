package com.jingdong.common.utils;

import android.app.Activity;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.documentfile.provider.DocumentFile;
import com.jd.libs.xwin.utils.CookieManager;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.common.BaseActivity;
import com.jingdong.common.permission.PermissionHelper;
import com.jingdong.common.web.R;
import com.jingdong.jdsdk.utils.DPIUtil;
import com.jingdong.jdsdk.utils.cache.GlobalImageCache;
import com.jingdong.sdk.oklog.OKLog;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLDecoder;

/**
 * 逆向注释：`com/jingdong/common/utils/JdWebViewFunctionUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`isKitKat`。
 *
 * <h3>成员方法（15 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getBitmapFromPath</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getCaptureImageUri</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getDataColumn</code></td><td>4</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getExifOrientation</code></td><td>1</td></tr>
 * <tr><td>5</td><td>private</td><td><code>getFileSampleSize</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getPath</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getPathFromUri</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getUriFromFilePath</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>isDownloadsDocument</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>isExternalStorageDocument</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>isGooglePhotosUri</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>isMediaDocument</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>setWebViewCookie</code></td><td>3</td></tr>
 * <tr><td>14</td><td>public</td><td><code>startCamera</code></td><td>2</td></tr>
 * <tr><td>15</td><td>public</td><td><code>tryFixEncodedUrl</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JdWebViewFunctionUtil {
    static final long LIMIT_IMAGE_SIZE = 524288;
    private static final String TAG = "JdWebViewFunctionUtil";
    public static final boolean isKitKat = true;
    private static Uri mUri;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x00c5: IF  (r3 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:55:0x00d1, block:B:50:0x00c5 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    public static Bitmap getBitmapFromPath(String text2, boolean flag) {
        FileInputStream fileInputStream;
        InputStream inputStream;
        if (TextUtils.isEmpty(text2)) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = getFileSampleSize(text2);
        int pictureDegree = ExifUtil.readPictureDegree(text2);
        try {
            try {
                fileInputStream = new FileInputStream(text2);
                Bitmap bitmapCreateScaledBitmap = 0;
                try {
                    try {
                        bitmapCreateScaledBitmap = flag ? Bitmap.createScaledBitmap(BitmapFactory.decodeStream(fileInputStream, null, options), DPIUtil.dip2px(100.0f), DPIUtil.dip2px(100.0f), false) : BitmapFactory.decodeStream(fileInputStream, null, options);
                    } catch (Throwable unused) {
                        GlobalImageCache.getLruBitmapCache().cleanMost();
                        bitmapCreateScaledBitmap = flag ? Bitmap.createScaledBitmap(BitmapFactory.decodeStream(fileInputStream, null, options), DPIUtil.dip2px(100.0f), DPIUtil.dip2px(100.0f), bitmapCreateScaledBitmap) : BitmapFactory.decodeStream(fileInputStream, null, options);
                    }
                    if (pictureDegree != 0) {
                        Matrix matrix = new Matrix();
                        matrix.setRotate(pictureDegree);
                        try {
                            bitmapCreateScaledBitmap = Bitmap.createBitmap(bitmapCreateScaledBitmap, 0, 0, bitmapCreateScaledBitmap.getWidth(), bitmapCreateScaledBitmap.getHeight(), matrix, true);
                        } catch (Throwable unused2) {
                            GlobalImageCache.getLruBitmapCache().cleanMost();
                            bitmapCreateScaledBitmap = Bitmap.createBitmap(bitmapCreateScaledBitmap, 0, 0, bitmapCreateScaledBitmap.getWidth(), bitmapCreateScaledBitmap.getHeight(), matrix, true);
                        }
                    }
                    try {
                        fileInputStream.close();
                    } catch (IOException error11) {
                        OKLog.e(TAG, error11);
                    }
                    return bitmapCreateScaledBitmap;
                } catch (Exception error12) {
                    error5 = error12;
                    OKLog.e(TAG, error5);
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException error13) {
                            OKLog.e(TAG, error13);
                        }
                    }
                    return null;
                } catch (Throwable error2) {
                    error = error2;
                    OKLog.e(TAG, error);
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException error14) {
                            OKLog.e(TAG, error14);
                        }
                    }
                    return null;
                }
            } catch (Throwable error3) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException error15) {
                        OKLog.e(TAG, error15);
                    }
                }
                throw error3;
            }
        } catch (Exception error16) {
            error5 = error16;
            fileInputStream = null;
        } catch (Throwable error4) {
            error = error4;
            fileInputStream = null;
        }
    }

    public static Uri getCaptureImageUri() {
        return mUri;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x008d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v2 */
    public static String getDataColumn(Context context, Uri uri, String text2, String[] strArr) throws Throwable {
        Cursor cursorQuery;
        Object r11 = 0;
        try {
            try {
                cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, text2, strArr, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            if (cursorQuery.getColumnIndex("_data") != -1) {
                                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                                cursorQuery.close();
                                return string;
                            }
                            String[] strArrSplit = uri.getPath().split("/");
                            int index = 0;
                            while (true) {
                                if (index >= strArrSplit.length) {
                                    index = -1;
                                    break;
                                }
                                if (strArrSplit[index].equals("storage")) {
                                    break;
                                }
                                index++;
                            }
                            if (index == -1) {
                                String path = uri.getPath();
                                cursorQuery.close();
                                return path;
                            }
                            StringBuilder sb2 = new StringBuilder();
                            while (index < strArrSplit.length) {
                                sb2.append('/');
                                sb2.append(strArrSplit[index]);
                                index++;
                            }
                            String string2 = sb2.toString();
                            cursorQuery.close();
                            return string2;
                        }
                    } catch (Exception error11) {
                        error5 = error11;
                        OKLog.e(TAG, error5);
                        if (cursorQuery != null) {
                        }
                        return null;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable error2) {
                error = error2;
                r11 = context;
                if (r11 != 0) {
                    r11.close();
                }
                throw error;
            }
        } catch (Exception error12) {
            error5 = error12;
            cursorQuery = null;
        } catch (Throwable error3) {
            error = error3;
            if (r11 != 0) {
                r11.close();
            }
            throw error;
        }
        return null;
    }

    public static int getExifOrientation(String text2) {
        ExifInterface exifInterface;
        try {
            exifInterface = new ExifInterface(text2);
        } catch (IOException unused) {
            exifInterface = null;
        }
        if (exifInterface != null) {
            return exifInterface.getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, -1);
        }
        return 1;
    }

    private static int getFileSampleSize(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return 4;
        }
        File file = new File(text2);
        if (file.isFile() && file.exists()) {
            return (int) (file.length() / LIMIT_IMAGE_SIZE);
        }
        return 4;
    }

    @Deprecated
    public static String getPath(Context context, Uri uri) {
        Uri uri2 = null;
        if (isKitKat && DocumentsContract.isDocumentUri(context, uri)) {
            if (isExternalStorageDocument(uri)) {
                String[] strArrSplit = DocumentsContract.getDocumentId(uri).split(TNConstants.COLON);
                if ("primary".equalsIgnoreCase(strArrSplit[0])) {
                    return Environment.getExternalStorageDirectory() + "/" + strArrSplit[1];
                }
            } else {
                if (isDownloadsDocument(uri)) {
                    return getDataColumn(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(DocumentsContract.getDocumentId(uri)).longValue()), null, null);
                }
                if (isMediaDocument(uri)) {
                    String[] strArrSplit2 = DocumentsContract.getDocumentId(uri).split(TNConstants.COLON);
                    String text2 = strArrSplit2[0];
                    if ("image".equals(text2)) {
                        uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                    } else if ("video".equals(text2)) {
                        uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                    } else if ("audio".equals(text2)) {
                        uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                    }
                    return getDataColumn(context, uri2, "_id=?", new String[]{strArrSplit2[1]});
                }
            }
        } else {
            if ("content".equalsIgnoreCase(uri.getScheme())) {
                return isGooglePhotosUri(uri) ? uri.getLastPathSegment() : getDataColumn(context, uri, null, null);
            }
            if ("file".equalsIgnoreCase(uri.getScheme())) {
                return uri.getPath();
            }
        }
        return null;
    }

    @Deprecated
    public static String getPathFromUri(Context context, Uri uri) {
        String path = null;
        if (uri == null) {
            return null;
        }
        try {
            context.grantUriPermission(context.getPackageName(), uri, 1);
            path = getPath(context, uri);
            context.revokeUriPermission(uri, 1);
            return path;
        } catch (Exception error11) {
            OKLog.e(TAG, error11);
            return path;
        }
    }

    public static Uri getUriFromFilePath(File file) {
        return DocumentFile.fromFile(file).getUri();
    }

    public static boolean isDownloadsDocument(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    public static boolean isExternalStorageDocument(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    public static boolean isGooglePhotosUri(Uri uri) {
        return "com.google.android.apps.photos.content".equals(uri.getAuthority());
    }

    public static boolean isMediaDocument(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    public static void setWebViewCookie(BaseActivity baseActivity, String text2, String text22) {
        CookieManager.getInstance().setAcceptCookie(true);
        CookieManager.getInstance().setCookie(text2, text22);
        CookieManager.getInstance().flush();
    }

    public static boolean startCamera(Activity activity, int index) {
        if (OKLog.D) {
            OKLog.d(TAG, "getFromCamera -->> ");
        }
        if (!CommonBase.checkSDcard()) {
            Toast.makeText(activity, R.string.JoyHybrid_Camera_Hint_Message, 0).show();
            return false;
        }
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        Uri uriFromFile = Uri.fromFile(new File(PermissionHelper.getExternalCacheDir(), System.currentTimeMillis() + ".jpg"));
        mUri = uriFromFile;
        intent.putExtra("output", uriFromFile);
        if (OKLog.D) {
            OKLog.d(TAG, "getFromCamera uri-->> " + intent);
        }
        activity.startActivityForResult(intent, index);
        return true;
    }

    public static String tryFixEncodedUrl(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return null;
        }
        if (text2.toLowerCase().startsWith("http%3a%2f%2f") || text2.toLowerCase().startsWith("https%3a%2f%2f")) {
            try {
                return URLDecoder.decode(text2, "utf-8");
            } catch (Exception error11) {
                OKLog.e(TAG, error11);
            }
        }
        return text2;
    }
}
