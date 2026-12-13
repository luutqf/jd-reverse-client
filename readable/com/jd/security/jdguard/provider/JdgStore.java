package com.jd.security.jdguard.provider;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * JDG 配置持久化存储（原混淆类 {@code ps.g}）。
 *
 * <p>底层为 SharedPreferences，文件名 **"jdgeva"**，用于保存：
 * <ul>
 *   <li>扫描器配置（`&lt;prefix&gt;_plc_*`、`_l_ts`、`_s_interval` 等，见 {@link us.ScannerConfig}）；</li>
 *   <li>EVA 配置同步时间戳（`eva_plc_update_l_ts`）；</li>
 *   <li>DLB 同步时间戳（`dlb_cf_update_l_ts`）；</li>
 *   <li>JDG 初始化计数（`jdg-init-count-3.6.6`）。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 field66354/field66355、方法 a~f 已语义化。

 * <p><b>版本说明</b>：本文件为第 46 号早期语义化版本（原类 ps.g），
 * 最新/完整版见 {@code readable/ps/EvalPrefs.java}（#220）。
 */
public class JdgStore {

    /** SharedPreferences（原 field66354）。 */
    private SharedPreferences preferences;

    /** SharedPreferences.Editor（原 field66355）。 */
    private SharedPreferences.Editor editor;

    public JdgStore() {
        Context context = os.a.E();
        if (context != null) {
            SharedPreferences sp = context.getSharedPreferences("jdgeva", 0);
            this.preferences = sp;
            this.editor = sp.edit();
        }
    }

    /** 读 boolean（原方法 a）。 */
    public boolean readBOOLEAN(String key, boolean defaultValue) {
        SharedPreferences sp = this.preferences;
        return sp != null ? sp.getBoolean(key, defaultValue) : defaultValue;
    }

    /** 读 long（原方法 b）。 */
    public long readLONG(String key, long defaultValue) {
        SharedPreferences sp = this.preferences;
        return sp != null ? sp.getLong(key, defaultValue) : defaultValue;
    }

    /** 读 String（原方法 c）。 */
    public String readSTRING(String key, String defaultValue) {
        SharedPreferences sp = this.preferences;
        return sp != null ? sp.getString(key, defaultValue) : defaultValue;
    }

    /** 写 boolean（原方法 d）。 */
    public void writeBOOLEAN(String key, boolean value) {
        SharedPreferences.Editor error = this.editor;
        if (error != null) {
            error.putBoolean(key, value);
            this.editor.apply();
        }
    }

    /** 写 long（原方法 e）。 */
    public void writeLONG(String key, long value) {
        SharedPreferences.Editor error = this.editor;
        if (error != null) {
            error.putLong(key, value);
            this.editor.apply();
        }
    }

    /** 写 String（原方法 f）。 */
    public void writeSTRING(String key, String value) {
        SharedPreferences.Editor error = this.editor;
        if (error != null) {
            error.putString(key, value);
            this.editor.apply();
        }
    }
}
