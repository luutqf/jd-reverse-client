package com.jingdong.common.utils;

import android.app.Activity;
import android.graphics.Bitmap;
import com.jingdong.jdshare.sdk.ShareConfig;
import com.jingdong.sdk.jdtoast.ToastUtils;

/**
 * 逆向注释：`com/jingdong/common/utils/PhotoSearchUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>jumpToPhotoSearch</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class PhotoSearchUtils {
    public static void jumpToPhotoSearch(Activity activity, Bitmap bitmap, String text) {
        if (bitmap == null || bitmap.isRecycled()) {
            ToastUtils.shortToast(activity, oe0.f.K0);
            return;
        }
        try {
            ShareConfig.getShareConfigImpl().jumpToPhotoSearch(activity, bitmap, text);
            bitmap.recycle();
        } catch (Exception unused) {
            ToastUtils.shortToast(activity, oe0.f.K0);
        }
    }
}
