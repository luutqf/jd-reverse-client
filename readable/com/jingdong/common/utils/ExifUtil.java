package com.jingdong.common.utils;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.jingdong.sdk.oklog.OKLog;
import java.io.IOException;
import java.io.InputStream;

/**
 * 逆向注释：`com/jingdong/common/utils/ExifUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>readPictureDegree</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>readPictureDegree</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ExifUtil {
    private static final String TAG = "ExifUtil";

    @TargetApi(5)
    public static int readPictureDegree(Context context, String text2) {
        InputStream inputStreamOpenInputStream;
        int index = Build.VERSION.SDK_INT;
        int index12 = 0;
        try {
            if (TextUtils.isEmpty(text2)) {
                return 0;
            }
            ExifInterface exifInterfaceA = null;
            if (text2.startsWith("content://media/")) {
                try {
                    inputStreamOpenInputStream = context.getContentResolver().openInputStream(Uri.parse(text2));
                    if (index >= 24) {
                        try {
                            JdStatPrefs.a();
                            exifInterfaceA = com.bumptech.glide.load.resource.bitmap.b.a(inputStreamOpenInputStream);
                        } catch (Exception error11) {
                            error = error11;
                            error.printStackTrace();
                        }
                    }
                } catch (Exception error12) {
                    error = error12;
                    inputStreamOpenInputStream = null;
                }
            } else {
                exifInterfaceA = new ExifInterface(text2);
                inputStreamOpenInputStream = null;
            }
            if (exifInterfaceA == null) {
                return 0;
            }
            int attributeInt = exifInterfaceA.getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 1);
            if (attributeInt == 3) {
                index12 = 180;
            } else if (attributeInt == 6) {
                index12 = 90;
            } else if (attributeInt == 8) {
                index12 = 270;
            }
            if (inputStreamOpenInputStream != null) {
                inputStreamOpenInputStream.close();
            }
        } catch (Throwable error2) {
            error2.printStackTrace();
        }
        return index12;
    }

    @TargetApi(5)
    public static int readPictureDegree(String text2) {
        try {
            int attributeInt = new ExifInterface(text2).getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 1);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt != 6) {
                return attributeInt != 8 ? 0 : 270;
            }
            return 90;
        } catch (IOException error11) {
            OKLog.e(TAG, error11);
            return 0;
        }
    }
}
