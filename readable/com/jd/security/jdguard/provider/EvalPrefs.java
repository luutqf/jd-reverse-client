package com.jd.security.jdguard.provider;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * EVA 配置存储（原混淆类 {@code ps.g}）。
 *
 * <p>封装 SharedPreferences（文件名 **"jdgeva"**，MODE_PRIVATE）的读写：
 * <table border="1">
 *   <tr><th>方法</th><th>能力</th></tr>
 *   <tr><td>readBOOLEAN(key, def)</td><td>getBoolean</td></tr>
 *   <tr><td>readLONG(key, def)</td><td>getLong</td></tr>
 *   <tr><td>readSTRING(key, def)</td><td>getString</td></tr>
 *   <tr><td>writeBOOLEAN(key, value)</td><td>putBoolean + apply</td></tr>
 *   <tr><td>writeLONG(key, value)</td><td>putLong + apply</td></tr>
 *   <tr><td>writeSTRING(key, value)</td><td>putString + apply</td></tr>
 * </table>
 *
 * <p>Context 来自 {@code os.a.E()}；不可用时所有读写返回默认值/静默忽略。
 */
public class EvalPrefs {

    /** SharedPreferences（原 field66354）。 */
    private SharedPreferences sp;

    /** Editor（原 field66355）。 */
    private SharedPreferences.Editor editor;

    public EvalPrefs() {
        Context context = os.a.E();
        if (context != null) {
            SharedPreferences prefs = context.getSharedPreferences("jdgeva", 0);
            this.sp = prefs;
            this.editor = prefs.edit();
        }
    }

    /** 读 boolean（原方法 a）。 */
    public boolean readBOOLEAN(String key, boolean defaultValue) {
        return this.sp != null ? this.sp.getBoolean(key, defaultValue) : defaultValue;
    }

    /** 读 long（原方法 b）。 */
    public long readLONG(String key, long defaultValue) {
        return this.sp != null ? this.sp.getLong(key, defaultValue) : defaultValue;
    }

    /** 读 String（原方法 c）。 */
    public String readSTRING(String key, String defaultValue) {
        return this.sp != null ? this.sp.getString(key, defaultValue) : defaultValue;
    }

    /** 写 boolean（原方法 d）。 */
    public void writeBOOLEAN(String key, boolean value) {
        if (this.editor != null) {
            this.editor.putBoolean(key, value);
            this.editor.apply();
        }
    }

    /** 写 long（原方法 e）。 */
    public void writeLONG(String key, long value) {
        if (this.editor != null) {
            this.editor.putLong(key, value);
            this.editor.apply();
        }
    }

    /** 写 String（原方法 f）。 */
    public void writeSTRING(String key, String value) {
        if (this.editor != null) {
            this.editor.putString(key, value);
            this.editor.apply();
        }
    }
}
