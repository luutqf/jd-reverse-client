package com.jingdong.common.utils;

import android.text.TextUtils;
import com.jingdong.pdj.libcore.utils.HourlyGoAddressHelper;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/utils/ParseUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>parseBoolean</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>parseDouble</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>parseFloat</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>parseInt</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>parseDouble</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>parseFloat</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>parseInt</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ParseUtil {
    private static final String TAG = "ParseUtil";

    public static boolean parseBoolean(String text2) {
        return !TextUtils.isEmpty(text2) && Boolean.parseBoolean(text2);
    }

    public static double parseDouble(String text2) {
        return parseDouble(text2, HourlyGoAddressHelper.ADDRESS_INVALID);
    }

    public static float parseFloat(String text2) {
        return parseFloat(text2, 0.0f);
    }

    public static int parseInt(String text2) {
        return parseInt(text2, 0);
    }

    public static double parseDouble(String text2, double d11) {
        try {
            if (!TextUtils.isEmpty(text2)) {
                return Double.parseDouble(text2);
            }
        } catch (NumberFormatException error11) {
            OKLog.e(TAG, error11);
        }
        return d11;
    }

    public static float parseFloat(String text2, float floatValue11) {
        try {
            if (!TextUtils.isEmpty(text2)) {
                return Float.parseFloat(text2);
            }
        } catch (NumberFormatException error11) {
            OKLog.e(TAG, error11);
        }
        return floatValue11;
    }

    public static int parseInt(String text2, int index) {
        try {
            if (!TextUtils.isEmpty(text2)) {
                return Integer.parseInt(text2);
            }
        } catch (NumberFormatException error11) {
            OKLog.e(TAG, error11);
        }
        return index;
    }
}
