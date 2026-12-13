package com.jingdong.common.utils;

import com.jingdong.jdsdk.config.Configuration;
import com.jingdong.sdk.oklog.OKLog;
import java.util.Calendar;

/**
 * 逆向注释：`com/jingdong/common/utils/FunctionAccessUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>checkChannelReady</code></td><td>4</td></tr>
 * <tr><td>2</td><td>public</td><td><code>checkFunctionReady</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>checkNumReady</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>checkTimeReady</code></td><td>3</td></tr>
 * <tr><td>5</td><td>public</td><td><code>updateLastAccess</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class FunctionAccessUtil {
    private static final long MS_OF_DAY = 86400000;
    private static final long MS_OF_HOUR = 3600000;
    private static final String TAG = "JDGlobalInit";

    public static boolean checkChannelReady(long value, int index, String text, String text2) {
        long value12 = CommonBase.getJdSharedPreferences().getLong(text + text2, -1L);
        if (value12 == -1) {
            CommonBase.putLongToPreference(text + text2, value);
        }
        if (value12 == -1) {
            return false;
        }
        if (OKLog.D) {
            OKLog.d(TAG, "FunctionAccessUtil lastAccess-->> " + value12);
            OKLog.d(TAG, "FunctionAccessUtil now-->> " + value);
        }
        return value12 + (((long) index) * 3600000) <= value;
    }

    public static boolean checkFunctionReady(String text, String text2) {
        long value = CommonBase.getJdSharedPreferences().getLong(text, -1L);
        if (value == -1) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jLongValue = Configuration.getLongProperty(text2, -1L).longValue();
        if (86400000 == jLongValue) {
            return true ^ isOfToday(value);
        }
        return value + jLongValue < jCurrentTimeMillis;
    }

    public static boolean checkNumReady(String text, String text2, String text3) {
        int index = CommonBase.getJdSharedPreferences().getInt(text + text2, 0);
        int index12 = CommonBase.getJdSharedPreferences().getInt(text + text3, -1);
        return index12 == -1 || index < index12;
    }

    public static boolean checkTimeReady(String text, String text2, String text3) {
        long value = CommonBase.getJdSharedPreferences().getLong(text + text2, -1L);
        int index = CommonBase.getJdSharedPreferences().getInt(text + text3, -1);
        if (value == -1 || index == -1) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (OKLog.D) {
            OKLog.d(TAG, "FunctionAccessUtil lastAccess-->> " + value);
            OKLog.d(TAG, "FunctionAccessUtil interval-->> " + index);
            OKLog.d(TAG, "FunctionAccessUtil now-->> " + jCurrentTimeMillis);
        }
        return value + (((long) index) * 3600000) <= jCurrentTimeMillis;
    }

    static boolean isOfToday(long value) {
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(value);
        return calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }

    public static void updateLastAccess(String text) {
        try {
            CommonBase.getJdSharedPreferences().edit().putLong(text, System.currentTimeMillis()).commit();
        } catch (Error unused) {
        }
    }
}
