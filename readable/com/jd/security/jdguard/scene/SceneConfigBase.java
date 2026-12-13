package com.jd.security.jdguard.scene;

import android.text.TextUtils;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 场景配置基类（原混淆类 {@code us.a}，108 行，implements qs.i）。
 *
 * <p>每个场景（如 crs、xTime、track）配置存于 SharedPreferences（ps.g），键前缀为场景名：
 * <pre>
 * &lt;scene&gt;_plc_&lt;name&gt;   策略配置 JSON（如 plc 下的子项）
 * &lt;scene&gt;_l_ts          上次执行时间戳
 * &lt;scene&gt;_s_delay       启动延迟
 * &lt;scene&gt;_s_interval    执行间隔（默认 360s）
 * &lt;scene&gt;_s_sw          场景开关（默认 true）
 * </pre>
 *
 * <p>接口 {@code qs.i}：getConfig(map) 接收服务端配置、getInterval() 间隔、getTimestamp() 上次时间、writeTimestamp(ts) 写时间、enable() 开关。
 *
 * <p>可读化说明：原字段 field70956…field70964、方法 a~j 已语义化。
 */
public class SceneConfigBase implements qs.i {

    /** 场景名（原 field70956）。 */
    protected String scene;

    /** 策略键前缀（原 field70957）。 */
    protected String policyPrefix;

    /** 上次时间戳键（原 field70958）。 */
    protected String lastTimeKey;

    /** 启动延迟键（原 field70959）。 */
    protected String startupDelayKey;

    /** 间隔键（原 field70960）。 */
    protected String intervalKey;

    /** 开关键（原 field70961）。 */
    protected String switchKey;

    /** 存储（原 field70962）。 */
    protected ps.g prefs;

    /** 配置 key（原 field70963）。 */
    private final String configKey;

    /** 是否已加载（原 field70964）。 */
    boolean loaded = false;

    SceneConfigBase(ps.g prefs, String scene) {
        this.prefs = prefs;
        this.configKey = scene;
        this.scene = scene;
        this.policyPrefix = scene + "_plc_";
        this.lastTimeKey = scene + "_l_ts";
        this.startupDelayKey = scene + "_s_delay";
        this.intervalKey = scene + "_s_interval";
        this.switchKey = scene + "_s_sw";
    }

    /** 接收服务端配置（原方法 getConfig(Map)）。 */
    @Override
    public void getConfig(Map<String, String> config) {
        if (config == null || config.isEmpty()) {
            return;
        }
        try {
            String json = config.get(this.configKey);
            if (TextUtils.isEmpty(json)) {
                return;
            }
            parseConfig(new JSONObject(json));
        } catch (JSONException unused) {
        }
    }

    /** 执行间隔秒（默认 360）（原方法 getInterval()）。 */
    @Override
    public long getInterval() {
        return this.prefs.b(this.intervalKey, 360L);
    }

    /** 上次执行时间戳（原方法 getTimestamp()）。 */
    @Override
    public long getTimestamp() {
        return this.prefs.b(this.lastTimeKey, 0L);
    }

    /** 写上次执行时间戳（原方法 writeTimestamp(long)）。 */
    @Override
    public void writeTimestamp(long timestamp) {
        this.prefs.e(this.lastTimeKey, timestamp);
    }

    /** 取策略配置字符串（原方法 getConfig2(String)）。 */
    protected String getConfig2(String name) {
        return this.prefs.c(this.policyPrefix + name, null);
    }

    /** 场景开关（默认 true）（原方法 enable()）。 */
    @Override
    public boolean enable() {
        return this.prefs.a(this.switchKey, true);
    }

    /** 写场景开关（原方法 write(boolean)）。 */
    public void write(boolean enabled) {
        this.prefs.d(this.switchKey, enabled);
    }

    /** 写启动延迟（原方法 writeStart(long)）。 */
    public void writeStart(long delay) {
        this.prefs.e(this.startupDelayKey, delay);
    }

    /** 写执行间隔（原方法 write2(long)）。 */
    public void write2(long interval) {
        this.prefs.e(this.intervalKey, interval);
    }

    /** 写策略配置（原方法 writeConfig(String,String)）。 */
    protected void writeConfig(String name, String json) {
        this.prefs.f(this.policyPrefix + name, json);
    }

    /** 解析配置（子类覆盖）（原方法 parseConfig(JSONObject)）。 */
    protected void parseConfig(JSONObject config) {
    }
}
