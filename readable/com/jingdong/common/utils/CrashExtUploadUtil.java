package com.jingdong.common.utils;

import android.text.TextUtils;
import com.jingdong.common.ExtendTextViewUtils;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/utils/CrashExtUploadUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>addExtKV</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getExtInfo</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class CrashExtUploadUtil {
    private static final String TAG = "CrashExtUpload";
    private static volatile String extInfo = "";

    public static boolean addExtKV(String text2) {
        try {
            if (TextUtils.isEmpty(text2)) {
                return false;
            }
            int length = text2.length();
            if (length > 500) {
                text2 = ExtendTextViewUtils.DOT + text2.substring(length - 500);
            }
            extInfo = text2;
            return true;
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.e(TAG, error2.getMessage());
            }
            return false;
        }
    }

    public static String getExtInfo() {
        try {
            String text2 = extInfo;
            return TextUtils.isEmpty(text2) ? "" : text2;
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.e(TAG, error2.getMessage());
            }
            return "";
        }
    }
}
