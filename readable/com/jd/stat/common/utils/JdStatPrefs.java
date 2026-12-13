package com.jd.stat.common.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/**
 * JD Stat 本地存储（原混淆类 {@code com.jd.stat.common.utils.JdStatPrefs}）。
 *
 * <p>SharedPreferences 文件名：**"jma_sp_file"**；所有读写都依赖全局 Context
 * {@code security.g.field24887}，为空时返回默认值。
 */
public class JdStatPrefs {

    /** SharedPreferences 缓存（原 field24596）。 */
    private static SharedPreferences prefs;

    /** 读 int（原方法 AesCipher(String,int)）。 */
    public static int AesCipher(String key, int defaultValue) {
        Context context = com.jd.stat.security.JdStatGlobalContext.field24887;
        return context == null ? defaultValue : AesCipher(context).getInt(key, defaultValue);
    }

    /** 读 String（空则返回默认）（原方法 CryptoUtils(String,String)）。 */
    public static String CryptoUtils(String key, String defaultValue) {
        String value = AesCipher(key, defaultValue);
        return TextUtils.isEmpty(value) ? defaultValue : value;
    }

    /** 写 String（原方法 CollectionUtils(String,String)）。 */
    public static void CollectionUtils(String key, String value) {
        Context context = com.jd.stat.security.JdStatGlobalContext.field24887;
        if (context != null) {
            AesCipher(context).edit().putString(key, value).apply();
        }
    }

    /** 读 long（原方法 AesCipher(String,long)）。 */
    public static long AesCipher(String key, long defaultValue) {
        Context context = com.jd.stat.security.JdStatGlobalContext.field24887;
        return context == null ? defaultValue : AesCipher(context).getLong(key, defaultValue);
    }

    /** 写 int（原方法 CryptoUtils(String,int)）。 */
    public static void CryptoUtils(String key, int value) {
        Context context = com.jd.stat.security.JdStatGlobalContext.field24887;
        if (context != null) {
            AesCipher(context).edit().putInt(key, value).apply();
        }
    }

    /** 获取 SharedPreferences（原方法 AesCipher(Context)）。 */
    public static synchronized SharedPreferences AesCipher(Context context) {
        try {
            if (prefs == null) {
                prefs = context.getSharedPreferences("jma_sp_file", 0);
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return prefs;
    }

    /** 写 long（原方法 CryptoUtils(String,long)）。 */
    public static void CryptoUtils(String key, long value) {
        Context context = com.jd.stat.security.JdStatGlobalContext.field24887;
        if (context != null) {
            AesCipher(context).edit().putLong(key, value).apply();
        }
    }

    /** 读 String（原方法 AesCipher(String,String)）。 */
    public static String AesCipher(String key, String defaultValue) {
        Context context = com.jd.stat.security.JdStatGlobalContext.field24887;
        return context == null ? defaultValue : AesCipher(context).getString(key, defaultValue);
    }

    /** 写 boolean（原方法 CryptoUtils(String,boolean)）。 */
    public static void CryptoUtils(String key, boolean value) {
        Context context = com.jd.stat.security.JdStatGlobalContext.field24887;
        if (context != null) {
            AesCipher(context).edit().putBoolean(key, value).apply();
        }
    }

    /** 读 boolean（原方法 AesCipher(String,boolean)）。 */
    public static boolean AesCipher(String key, boolean defaultValue) {
        Context context = com.jd.stat.security.JdStatGlobalContext.field24887;
        return context == null ? defaultValue : AesCipher(context).getBoolean(key, defaultValue);
    }
}
