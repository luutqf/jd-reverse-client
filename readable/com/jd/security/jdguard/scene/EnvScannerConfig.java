package com.jd.security.jdguard.scene;

import com.jingdong.common.XView2.common.XView2Constants;
import java.util.Iterator;
import org.json.JSONObject;
import com.jd.security.jdguard.provider.EvalPrefs;

/**
 * ENV（动态环境）扫描器配置（原混淆类 {@code us.c}，继承 {@link ScannerConfig}）。
 *
 * <p>在基础配置键之外增加：
 * <pre>
 * &lt;prefix&gt;_u_delay      → ENV 更新启动延迟（默认 3）
 * &lt;prefix&gt;_u_interval   → ENV 更新间隔（默认 20）
 * &lt;prefix&gt;_u_b_l_ts     → ENV 批次上次时间戳
 * &lt;prefix&gt;_u_l_ts       → ENV 上次更新时间戳
 * &lt;prefix&gt;_w_s_l_ts     → watch 扫描上次时间戳
 * </pre>
 *
 * <p>配置 JSON 字段：ct（总开关）、di（延迟）、dt（间隔）、ut（更新延迟）、ui（更新间隔）、plc（类别配置）。
 *
 * <p>可读化说明：原方法 A/B/k/l/m/n/o/p/q/r/s/t/u/v/w/x/y/z 已语义化。

 * <p><b>版本说明</b>：本文件为第 45 号早期语义化版本（原类 us.c），
 * 最新/完整版见 {@code readable/us/SceneConfig.java}（#239）。
 */
public class EnvScannerConfig extends ScannerConfig {

    EnvScannerConfig(g store, String scenario) {
        super(store, scenario);
    }

    /** ENV 更新间隔（分钟，默认 20）（原方法 A）。 */
    public long envUpdateInterval() {
        long value = this.store.b(this.scenario + "_u_interval", 20L);
        return value == 0 ? 20L : value;
    }

    /** ENV 上次更新时间戳（原方法 B）。 */
    public long envUpdateLastTs() {
        return this.store.b(this.scenario + "_u_l_ts", 0L);
    }

    /** 扫描间隔（默认 15 分钟）（原方法 b）。 */
    @Override
    public long getInterval() {
        return this.store.b(this.intervalKey, 15L);
    }

    /** 解析配置 JSON（原方法 f）。 */
    @Override
    protected void parseConfigJSON(JSONObject json) {
        super.f(json);
        g(json.optInt(XView2Constants.KEY_CONFIG_XVIEW_CLOSE_TIME_SW) == 1);
        i(json.optLong("di"));
        h(json.optLong("dt"));
        saveENVUpdate(json.optLong("ut"));
        saveENVUpdate2(json.optLong("ui"));
        JSONObject plc = json.optJSONObject("plc");
        Iterator<String> keys = plc.keys();
        while (keys.hasNext()) {
            String key = keys.next();
            JSONObject fieldConfig = plc.optJSONObject(key);
            if (fieldConfig != null && fieldConfig.length() != 0) {
                j(key, fieldConfig.toString());
            }
        }
    }

    /** 读取整型配置（原方法 k）。 */
    public long readConfig(String key, long defaultValue) {
        return this.store.b(this.scenario + key, defaultValue);
    }

    /** 读取类别字段值（原方法 l）。 */
    public String read(String category, String defaultValue) {
        return readJSON(category, defaultValue, null);
    }

    /** 读取类别 JSON 中字段值（原方法 m）。 */
    public String readJSON(String category, String field, String defaultValue) {
        String json;
        if (!is(category) || (json = error(category)) == null) {
            return defaultValue;
        }
        try {
            return new JSONObject(json).optString(field, defaultValue);
        } catch (Throwable unused) {
            return defaultValue;
        }
    }

    /** watch 扫描上次时间戳（原方法 n）。 */
    public long getWATCHTimestamp(long defaultValue) {
        return readConfig("_w_s_l_ts", defaultValue);
    }

    /** 类别配置是否存在（原方法 o）。 */
    public boolean getConfigIsPut(String category) {
        return error(category) != null;
    }

    /** 类别是否开启（默认 true）（原方法 p）。 */
    public boolean is(String category) {
        return is4(category, true);
    }

    /** 类别字段是否开启（默认 true）（原方法 q）。 */
    public boolean is2(String category, String field) {
        return is3(category, field, true);
    }

    /** 类别字段开关判断（原方法 r）。 */
    public boolean is3(String category, String field, boolean defaultValue) {
        if (os.a.floatValue0()) {
            return false;
        }
        String json = error(category);
        if (json == null) {
            return defaultValue;
        }
        try {
            JSONObject node = new JSONObject(json);
            return (node.optInt(XView2Constants.KEY_CONFIG_XVIEW_CLOSE_TIME_SW) == 1)
                    && (node.optInt(field, defaultValue ? 1 : 0) == 1);
        } catch (Throwable unused) {
            return defaultValue;
        }
    }

    /** 类别总开关判断（原方法 s）。 */
    public boolean is4(String category, boolean defaultValue) {
        if (os.a.floatValue0()) {
            return false;
        }
        String json = error(category);
        if (json == null) {
            return defaultValue;
        }
        try {
            return new JSONObject(json).optInt(XView2Constants.KEY_CONFIG_XVIEW_CLOSE_TIME_SW) == 1;
        } catch (Throwable unused) {
            return defaultValue;
        }
    }

    /** 保存 long 配置（原方法 t）。 */
    public void saveLONGConfig(String key, long value) {
        this.store.e(this.scenario + key, value);
    }

    /** 保存 ENV 更新延迟（原方法 u）。 */
    public void saveENVUpdate(long value) {
        this.store.e(this.scenario + "_u_delay", value);
    }

    /** 保存 ENV 更新间隔（原方法 v）。 */
    public void saveENVUpdate2(long value) {
        this.store.e(this.scenario + "_u_interval", value);
    }

    /** 保存 ENV 批次上次时间戳（原方法 w）。 */
    public void saveENVTimestamp(long value) {
        this.store.e(this.scenario + "_u_b_l_ts", value);
    }

    /** 保存 ENV 上次更新时间戳（原方法 x）。 */
    public void saveENVUpdateTimestamp(long value) {
        this.store.e(this.scenario + "_u_l_ts", value);
    }

    /** 保存 watch 扫描时间戳（原方法 y）。 */
    public void saveWATCHTimestamp(long value) {
        saveLONGConfig("_w_s_l_ts", value);
    }

    /** ENV 更新启动延迟（默认 3）（原方法 z）。 */
    public long getENVUpdateStart() {
        long value = this.store.b(this.scenario + "_u_delay", 3L);
        return value == 0 ? 3L : value;
    }
}
