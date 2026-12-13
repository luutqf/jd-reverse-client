package com.jingdong.common.deeplinkhelper.imhelper.session;

import android.content.SharedPreferences;
import com.jingdong.app.mall.bundle.smile.utils.Const;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.utils.JDSharedPreferences;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/DDSharedPreferencesUtil.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`CHAT_USER_INFO`、`SESSION_FOLD`。
 *
 * <h3>成员方法（13 个）</h3>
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
 * <tr><td>11</td><td>public</td><td><code>putLong</code></td><td>2</td></tr>
 * <tr><td>12</td><td>public</td><td><code>putString</code></td><td>2</td></tr>
 * <tr><td>13</td><td>public</td><td><code>remove</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DDSharedPreferencesUtil {
    private static SharedPreferences mSharedPreferences;

    public interface Keys {
        public static final String CHAT_USER_INFO = "chat_user_info";
        public static final String SESSION_FOLD = "sessionFold";
    }

    private DDSharedPreferencesUtil() {
    }

    public static boolean contains(String text) {
        try {
            return getSharedPreferences().contains("" + text.hashCode());
        } catch (Exception error11) {
            error11.printStackTrace();
            return false;
        }
    }

    public static boolean getBoolean(String text, boolean flag) {
        try {
            return getSharedPreferences().getBoolean("" + text.hashCode(), flag);
        } catch (Exception error11) {
            error11.printStackTrace();
            return flag;
        }
    }

    public static float getFloat(String text, float floatValue11) {
        try {
            return getSharedPreferences().getFloat("" + text.hashCode(), floatValue11);
        } catch (Exception error11) {
            error11.printStackTrace();
            return floatValue11;
        }
    }

    public static int getInt(String text, int index) {
        try {
            return getSharedPreferences().getInt("" + text.hashCode(), index);
        } catch (Exception error11) {
            error11.printStackTrace();
            return index;
        }
    }

    public static long getLong(String text, long value) {
        try {
            return getSharedPreferences().getLong("" + text.hashCode(), value);
        } catch (Exception error11) {
            error11.printStackTrace();
            return value;
        }
    }

    public static synchronized SharedPreferences getSharedPreferences() {
        try {
            if (mSharedPreferences == null) {
                mSharedPreferences = new JDSharedPreferences(JdSdk.getInstance().getApplicationContext(), Const.SMILE_KV_PREFS_NAME, 0);
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return mSharedPreferences;
    }

    public static String getString(String text, String text2) {
        try {
            return getSharedPreferences().getString("" + text.hashCode(), text2);
        } catch (Exception error11) {
            error11.printStackTrace();
            return text2;
        }
    }

    public static void putBoolean(String text, boolean flag) {
        try {
            getSharedPreferences().edit().putBoolean("" + text.hashCode(), flag).apply();
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }

    public static void putFloat(String text, float floatValue11) {
        try {
            getSharedPreferences().edit().putFloat("" + text.hashCode(), floatValue11).apply();
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }

    public static void putInt(String text, int index) {
        try {
            getSharedPreferences().edit().putInt("" + text.hashCode(), index).apply();
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }

    public static void putLong(String text, long value) {
        try {
            getSharedPreferences().edit().putLong("" + text.hashCode(), value).apply();
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }

    public static void putString(String text, String text2) {
        try {
            getSharedPreferences().edit().putString("" + text.hashCode(), text2).apply();
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }

    public static void remove(String text) {
        try {
            getSharedPreferences().edit().remove("" + text.hashCode()).apply();
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }
}
