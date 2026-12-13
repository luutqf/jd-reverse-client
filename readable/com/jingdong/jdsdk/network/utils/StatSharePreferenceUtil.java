package com.jingdong.jdsdk.network.utils;

import android.content.SharedPreferences;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.oklog.OKLog;
import java.util.HashMap;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/utils/StatSharePreferenceUtil.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（14 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>contains</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getBoolean</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getFloat</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getInt</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getLong</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getSharedPreferences</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getString</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>putBoolean</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>putFloat</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>putInt</code></td><td>2</td></tr>
 * <tr><td>11</td><td>public</td><td><code>putIntMap</code></td><td>2</td></tr>
 * <tr><td>12</td><td>public</td><td><code>putLong</code></td><td>2</td></tr>
 * <tr><td>13</td><td>public</td><td><code>putString</code></td><td>2</td></tr>
 * <tr><td>14</td><td>public</td><td><code>remove</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class StatSharePreferenceUtil {
    private static final String NETWORK_STAT_SHARE_PREFERENCE = "NetworkStatSharedPref";
    private static SharedPreferences mSharedPreferences;

    private StatSharePreferenceUtil() {
    }

    public static boolean contains(String text) {
        return getSharedPreferences().contains(text);
    }

    public static boolean getBoolean(String text, boolean flag) {
        return getSharedPreferences().getBoolean(text, flag);
    }

    public static float getFloat(String text, float floatValue11) {
        return getSharedPreferences().getFloat(text, floatValue11);
    }

    public static int getInt(String text, int index) {
        return getSharedPreferences().getInt(text, index);
    }

    public static long getLong(String text, long value) {
        return getSharedPreferences().getLong(text, value);
    }

    public static synchronized SharedPreferences getSharedPreferences() {
        try {
            if (mSharedPreferences == null) {
                mSharedPreferences = JdSdk.getInstance().getApplication().getApplicationContext().getSharedPreferences(NETWORK_STAT_SHARE_PREFERENCE, 0);
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return mSharedPreferences;
    }

    public static String getString(String text, String text2) {
        return getSharedPreferences().getString(text, text2);
    }

    public static void putBoolean(String text, boolean flag) {
        getSharedPreferences().edit().putBoolean(text, flag).apply();
    }

    public static void putFloat(String text, float floatValue11) {
        getSharedPreferences().edit().putFloat(text, floatValue11).apply();
    }

    public static void putInt(String text, int index) {
        getSharedPreferences().edit().putInt(text, index).apply();
    }

    public static void putIntMap(HashMap<String, Integer> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        SharedPreferences.Editor editorEdit = getSharedPreferences().edit();
        for (String text : map.keySet()) {
            editorEdit.putInt(text, map.get(text).intValue());
            if (OKLog.D) {
                OKLog.d("ExceptionReporter", "saveStatisticData ===> key : " + text + " and value : " + map.get(text));
            }
        }
        editorEdit.apply();
    }

    public static void putLong(String text, long value) {
        getSharedPreferences().edit().putLong(text, value).apply();
    }

    public static void putString(String text, String text2) {
        getSharedPreferences().edit().putString(text, text2).apply();
    }

    public static void remove(String text) {
        getSharedPreferences().edit().remove(text).apply();
    }
}
