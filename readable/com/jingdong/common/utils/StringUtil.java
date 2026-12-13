package com.jingdong.common.utils;

import android.content.Context;
import android.text.TextUtils;
import com.jingdong.common.ExtendTextViewUtils;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/utils/StringUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`EMPTY_STRING`。
 *
 * <h3>成员方法（6 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>cutAppointedLengthText</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getString</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>isEmpty</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>isIp</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>spilitSubString</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>cutAppointedLengthText</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class StringUtil {
    public static final String EMPTY_STRING = "";
    private static final String TAG = "StringUtil";

    public static String cutAppointedLengthText(int index, int index12) {
        return cutAppointedLengthText(index, JdSdk.getInstance().getApplication().getApplicationContext().getString(index12));
    }

    public static synchronized String getString(int index) {
        Context applicationContext = JdSdk.getInstance().getApplicationContext();
        if (applicationContext == null || applicationContext.getResources() == null) {
            return "";
        }
        return applicationContext.getString(index);
    }

    public static boolean isEmpty(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    public static boolean isIp(String text2) {
        String strTrim = text2.trim();
        if (!strTrim.matches("\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}")) {
            return false;
        }
        String[] strArrSplit = strTrim.split("\\.");
        return Integer.parseInt(strArrSplit[0]) < 255 && Integer.parseInt(strArrSplit[1]) < 255 && Integer.parseInt(strArrSplit[2]) < 255 && Integer.parseInt(strArrSplit[3]) < 255;
    }

    public static String spilitSubString(String text2, int index) {
        if (text2 != null) {
            try {
                if (text2.length() > index) {
                    text2 = text2.substring(0, index);
                }
            } catch (Exception error11) {
                if (OKLog.E) {
                    OKLog.e(TAG, error11);
                }
            }
        }
        return text2 == null ? "" : text2;
    }

    public static String cutAppointedLengthText(int index, String text2) {
        if (TextUtils.isEmpty(text2)) {
            return "";
        }
        if (text2.length() <= index || index <= 0) {
            return text2;
        }
        return text2.substring(0, index) + ExtendTextViewUtils.DOT;
    }
}
