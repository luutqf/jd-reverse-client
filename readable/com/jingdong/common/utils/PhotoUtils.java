package com.jingdong.common.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.hardware.Camera;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.text.TextUtils;
import android.webkit.WebView;
import android.widget.Toast;
import androidx.core.view.MotionEventCompat;
import com.jingdong.common.BaseActivity;
import com.jingdong.common.search.FilterConstant;
import com.jingdong.common.web.R;
import com.jingdong.jdsdk.config.Configuration;
import com.jingdong.jdsdk.config.HostConfig;
import com.jingdong.jdsdk.config.HostConstants;
import com.jingdong.jdsdk.network.toolbox.ExceptionReporter;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.jdsdk.secure.Base64;
import com.jingdong.jdsdk.utils.JSONArrayPoxy;
import com.jingdong.jdsdk.utils.JSONObjectProxy;
import com.jingdong.sdk.oklog.OKLog;
import java.io.ByteArrayOutputStream;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONException;

/**
 * 逆向注释：`com/jingdong/common/utils/PhotoUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（24 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>blur</code></td><td>5</td></tr>
 * <tr><td>2</td><td>public</td><td><code>blurFractional</code></td><td>5</td></tr>
 * <tr><td>3</td><td>public</td><td><code>boxBlurFilter</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>clamp</code></td><td>3</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getDataColumn</code></td><td>4</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getUri</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>isCameraCanUse</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>isDocumentUri</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>isDownloadsDocument</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>isExternalStorageDocument</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>isGooglePhotosUri</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>isLocal</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>isMediaDocument</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>isMediaUri</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>submitIdCardToH5</code></td><td>4</td></tr>
 * <tr><td>16</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>submitImageToH5</code></td><td>6</td></tr>
 * <tr><td>18</td><td>public</td><td><code>submitPhotoToServer</code></td><td>3</td></tr>
 * <tr><td>19</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>onProgress</code></td><td>2</td></tr>
 * <tr><td>22</td><td>public</td><td><code>onStart</code></td><td>0</td></tr>
 * <tr><td>23</td><td>private</td><td><code>toBitmapString</code></td><td>2</td></tr>
 * <tr><td>24</td><td>public</td><td><code>updateWebView</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class PhotoUtils {
    private static final String TAG = "PhotoUtils";
    private static float hRadius = 2.0f;
    private static int iterations = 2;
    private static float vRadius = 2.0f;

    public static void blur(int[] iArr, int[] iArr2, int index, int index12, float floatValue11) {
        int index13 = index - 1;
        int index14 = (int) floatValue11;
        int index15 = (index14 * 2) + 1;
        int index16 = index15 * 256;
        int[] iArr3 = new int[index16];
        int index17 = 0;
        for (int index18 = 0; index18 < index16; index18++) {
            iArr3[index18] = index18 / index15;
        }
        int index19 = 0;
        int index21 = 0;
        while (index19 < index12) {
            int index22 = 0;
            int index23 = 0;
            int index24 = 0;
            int index25 = 0;
            for (int index26 = -index14; index26 <= index14; index26++) {
                int index27 = iArr[clamp(index26, index17, index13) + index21];
                index22 += (index27 >> 24) & 255;
                index23 += (index27 >> 16) & 255;
                index24 += (index27 >> 8) & 255;
                index25 += index27 & 255;
            }
            int index28 = index19;
            int index29 = 0;
            while (index29 < index) {
                iArr2[index28] = (iArr3[index22] << 24) | (iArr3[index23] << 16) | (iArr3[index24] << 8) | iArr3[index25];
                int index31 = index29 + index14 + 1;
                if (index31 > index13) {
                    index31 = index13;
                }
                int index32 = index29 - index14;
                if (index32 < 0) {
                    index32 = 0;
                }
                int index33 = iArr[index31 + index21];
                int index34 = iArr[index32 + index21];
                index22 += ((index33 >> 24) & 255) - ((index34 >> 24) & 255);
                index23 += ((index33 & 16711680) - (16711680 & index34)) >> 16;
                index24 += ((index33 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) - (65280 & index34)) >> 8;
                index25 += (index33 & 255) - (index34 & 255);
                index28 += index12;
                index29++;
                index13 = index13;
            }
            index21 += index;
            index19++;
            index17 = 0;
        }
    }

    public static void blurFractional(int[] iArr, int[] iArr2, int index, int index12, float floatValue11) {
        int index13;
        float floatValue12 = floatValue11 - ((int) floatValue11);
        float floatValue13 = 1.0f / ((2.0f * floatValue12) + 1.0f);
        char c11 = 0;
        int index14 = 0;
        int index15 = 0;
        while (index14 < index12) {
            iArr2[index14] = iArr[c11];
            int index16 = index14 + index12;
            int index17 = 1;
            int index18 = 1;
            while (true) {
                index13 = index - 1;
                if (index18 < index13) {
                    int index19 = index15 + index18;
                    int index21 = iArr[index19 - 1];
                    int index22 = iArr[index19];
                    int index23 = iArr[index19 + index17];
                    int index24 = ((int) ((((index22 >> 16) & 255) + ((int) ((((index21 >> 16) & 255) + ((index23 >> 16) & 255)) * floatValue12))) * floatValue13)) << 16;
                    iArr2[index16] = index24 | (((int) ((((index22 >> 24) & 255) + ((int) ((((index21 >> 24) & 255) + ((index23 >> 24) & 255)) * floatValue12))) * floatValue13)) << 24) | (((int) ((((index22 >> 8) & 255) + ((int) ((((index21 >> 8) & 255) + ((index23 >> 8) & 255)) * floatValue12))) * floatValue13)) << 8) | ((int) (((index22 & 255) + ((int) (((index21 & 255) + (index23 & 255)) * floatValue12))) * floatValue13));
                    index16 += index12;
                    index18++;
                    index14 = index14;
                    index15 = index15;
                    index17 = 1;
                }
            }
            iArr2[index16] = iArr[index13];
            index15 += index;
            index14++;
            c11 = 0;
        }
    }

    public static Drawable boxBlurFilter(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int index = width * height;
        int[] iArr = new int[index];
        int[] iArr2 = new int[index];
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        for (int index12 = 0; index12 < iterations; index12++) {
            blur(iArr, iArr2, width, height, hRadius);
            blur(iArr2, iArr, height, width, vRadius);
        }
        blurFractional(iArr, iArr2, width, height, hRadius);
        blurFractional(iArr2, iArr, height, width, vRadius);
        bitmapCreateBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        return new BitmapDrawable(bitmapCreateBitmap);
    }

    public static int clamp(int index, int index12, int index13) {
        if (index < index12) {
            return index12;
        }
        return index > index13 ? index13 : index;
    }

    public static String getDataColumn(Context context, Uri uri, String text2, String[] strArr) throws Throwable {
        Cursor cursor = null;
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, text2, strArr, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        if (OKLog.D) {
                            DatabaseUtils.dumpCursor(cursorQuery);
                        }
                        String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                        cursorQuery.close();
                        return string;
                    }
                } catch (Throwable error2) {
                    error = error2;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw error;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return null;
        } catch (Throwable error3) {
            error = error3;
        }
    }

    public static Uri getUri(File file) {
        if (file != null) {
            return Uri.fromFile(file);
        }
        return null;
    }

    public static boolean isCameraCanUse() {
        Camera cameraOpen;
        boolean flag;
        try {
            cameraOpen = Camera.open();
            flag = true;
        } catch (Exception unused) {
            cameraOpen = null;
            flag = false;
        }
        boolean flag12 = cameraOpen != null ? flag : false;
        if (flag12) {
            cameraOpen.release();
        }
        return flag12;
    }

    @SuppressLint({"NewApi"})
    public static boolean isDocumentUri(Context context, Uri uri) {
        return DocumentsContract.isDocumentUri(context, uri);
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

    public static boolean isLocal(String text2) {
        return (text2 == null || text2.startsWith("http://") || text2.startsWith("https://")) ? false : true;
    }

    public static boolean isMediaDocument(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    public static boolean isMediaUri(Uri uri) {
        return FilterConstant.SELECT_KEY_MEDIA.equalsIgnoreCase(uri.getAuthority());
    }

    public static void submitIdCardToH5(final WebView webView, BaseActivity baseActivity, Bitmap bitmap, final String text2) {
        if (baseActivity == null || webView == null) {
            return;
        }
        final String bitmapString = toBitmapString(bitmap, true);
        if (TextUtils.isEmpty(bitmapString)) {
            return;
        }
        baseActivity.post(new Runnable() { // from class: com.jingdong.common.utils.PhotoUtils.1
            @Override // java.lang.Runnable
            public void run() {
                webView.loadUrl("javascript:imgSrc('" + text2 + "', '" + bitmapString + "');");
            }
        });
    }

    public static void submitImageToH5(final WebView webView, BaseActivity baseActivity, Bitmap bitmap, final int index, final int index12, boolean flag) {
        if (baseActivity == null || webView == null) {
            return;
        }
        final String bitmapString = toBitmapString(bitmap, flag);
        if (TextUtils.isEmpty(bitmapString)) {
            return;
        }
        baseActivity.post(new Runnable() { // from class: com.jingdong.common.utils.PhotoUtils.2
            @Override // java.lang.Runnable
            public void run() {
                webView.loadUrl("javascript:imageSrc( '" + bitmapString + "'," + index + "," + index12 + ");");
            }
        });
    }

    public static void submitPhotoToServer(final WebView webView, final BaseActivity baseActivity, Bitmap bitmap) {
        if (OKLog.D) {
            OKLog.d(TAG, "submitPhotoToServer -->> ");
        }
        ExceptionReporter.reportWebViewCommonError("oldPicUploadUsage", webView != null ? webView.getUrl() : "", baseActivity != null ? baseActivity.getClass().getSimpleName() : "", "");
        JSONArray jsonArray = new JSONArray();
        String bitmapString = toBitmapString(bitmap, true);
        if (TextUtils.isEmpty(bitmapString)) {
            return;
        }
        jsonArray.put(bitmapString);
        HttpSetting httpSetting = new HttpSetting();
        httpSetting.setHost(HostConfig.getInstance().getHost(HostConstants.PERSONAL_HOST));
        httpSetting.putJsonParam("pictureStreams", jsonArray);
        httpSetting.setFunctionId("uploadRuturnBackImage");
        final ExceptionReporter exceptionReporter = new ExceptionReporter(httpSetting);
        httpSetting.setListener(new HttpGroup.OnAllListener() { // from class: com.jingdong.common.utils.PhotoUtils.3
            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
            public void onEnd(HttpResponse httpResponse) {
                JSONObjectProxy json2 = httpResponse.getJSONObject();
                if (OKLog.D) {
                    OKLog.d(PhotoUtils.TAG, "jsonObject -->> " + json2);
                }
                String stringOrNull = json2.getStringOrNull("code");
                JSONArrayPoxy jsonArrayOrNull = json2.getJSONArrayOrNull("urls");
                String string = null;
                if (jsonArrayOrNull != null) {
                    try {
                        if (jsonArrayOrNull.length() != 0) {
                            string = jsonArrayOrNull.get(0).toString();
                            if (OKLog.D) {
                                OKLog.d(PhotoUtils.TAG, " imageUrl-->> " + string);
                            }
                        }
                    } catch (JSONException error11) {
                        exceptionReporter.reportHttpBusinessException(httpResponse);
                        OKLog.e(PhotoUtils.TAG, error11);
                    }
                }
                if (stringOrNull == null) {
                    exceptionReporter.reportHttpBusinessException(httpResponse);
                }
                if (stringOrNull == null || !"0".equals(stringOrNull) || TextUtils.isEmpty(string)) {
                    return;
                }
                PhotoUtils.updateWebView(baseActivity, webView, string);
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
            public void onError(HttpError httpError) {
                baseActivity.post(new Runnable() { // from class: com.jingdong.common.utils.PhotoUtils.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Toast.makeText(baseActivity, R.string.JoyHybrid_Upload_Image_Error, 1).show();
                    }
                });
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnProgressListener
            public void onProgress(int index, int index12) {
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnStartListener
            public void onStart() {
                baseActivity.post(new Runnable() { // from class: com.jingdong.common.utils.PhotoUtils.3.2
                    @Override // java.lang.Runnable
                    public void run() {
                    }
                });
            }
        });
        httpSetting.setNotifyUser(true);
        baseActivity.getHttpGroupaAsynPool().add(httpSetting);
    }

    private static String toBitmapString(Bitmap bitmap, boolean flag) {
        Bitmap bitmapCreateScaledBitmap;
        try {
            float floatValue11 = Float.parseFloat(Configuration.getProperty(Configuration.DISCUSSUPLOADIMAGE_WIDTH));
            float floatValue12 = Float.parseFloat(Configuration.getProperty(Configuration.DISCUSSUPLOADIMAGE_HEIGHT));
            if (!flag || 0.0f >= floatValue11 || 0.0f >= floatValue12) {
                bitmapCreateScaledBitmap = bitmap;
            } else {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                if (OKLog.D) {
                    OKLog.d(TAG, "sourceWidth -->> " + width);
                }
                if (OKLog.D) {
                    OKLog.d(TAG, "sourceHeight -->> " + height);
                }
                float floatValue13 = width > height ? floatValue11 / width : floatValue12 / height;
                int iRound = Math.round(width * floatValue13);
                int iRound2 = Math.round(floatValue13 * height);
                if (OKLog.D) {
                    OKLog.d(TAG, "width -->> " + iRound);
                }
                if (OKLog.D) {
                    OKLog.d(TAG, "height -->> " + iRound2);
                }
                bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, iRound, iRound2, false);
                bitmap.recycle();
            }
            int index = Integer.parseInt(Configuration.getProperty(Configuration.DISCUSSUPLOADIMAGE_QUALITY));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, index, byteArrayOutputStream);
            bitmapCreateScaledBitmap.recycle();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (OKLog.D) {
                OKLog.d(TAG, "3.length -->> " + byteArray.length);
            }
            return Base64.encodeBytes(byteArray);
        } catch (Throwable error2) {
            OKLog.e(TAG, error2);
            bitmap.recycle();
            return null;
        }
    }

    public static void updateWebView(BaseActivity baseActivity, final WebView webView, final String text2) {
        if (baseActivity == null || webView == null) {
            return;
        }
        baseActivity.post(new Runnable() { // from class: com.jingdong.common.utils.PhotoUtils.4
            @Override // java.lang.Runnable
            public void run() {
                webView.loadUrl("javascript:cameraCallBack('" + text2 + "', '<head>' + document.getElementsByTagName('html')[0].innerHTML+'</head>');");
            }
        });
    }
}
