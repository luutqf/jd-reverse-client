package com.jingdong.common.deeplinkhelper.imhelper;

import android.content.SharedPreferences;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.utils.JDSharedPreferences;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/DDCacheUtils.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getCacheLis</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getSharedPreferences</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getUnReadCount</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>putCacheList</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>putUnReadCount</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DDCacheUtils {
    private static final String CACHE_LIST = "cacheList";
    private static final String CACHE_NAME = "dd_cache";
    private static final String UNREAD_COUNT = "getUnreadCount";
    private static SharedPreferences mSharedPreferences;

    public static String getCacheLis(String text) {
        return getSharedPreferences().getString(CACHE_LIST + text, "");
    }

    public static synchronized SharedPreferences getSharedPreferences() {
        try {
            if (mSharedPreferences == null) {
                mSharedPreferences = new JDSharedPreferences(JdSdk.getInstance().getApplicationContext(), CACHE_NAME, 0);
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return mSharedPreferences;
    }

    public static String getUnReadCount(String text) {
        return getSharedPreferences().getString(UNREAD_COUNT + text, "");
    }

    public static void putCacheList(String text, String text2) {
        getSharedPreferences().edit().putString(CACHE_LIST + text, text2).apply();
    }

    public static void putUnReadCount(String text, String text2) {
        getSharedPreferences().edit().putString(UNREAD_COUNT + text, text2).apply();
    }
}
