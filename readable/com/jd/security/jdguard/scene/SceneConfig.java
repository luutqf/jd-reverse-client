package com.jd.security.jdguard.scene;

import java.util.Iterator;
import org.json.JSONObject;

/**
 * 场景配置（上传/定时策略）（原混淆类 {@code us.c}，148 行，extends us.a）。
 *
 * <p>在基类键基础上增加上传相关键：
 * <pre>
 * &lt;scene&gt;_u_delay      上传启动延迟（默认 3s）
 * &lt;scene&gt;_u_interval   上传间隔（默认 20s）
 * &lt;scene&gt;_u_l_ts       上次上传时间
 * &lt;scene&gt;_u_b_l_ts     上次上传批次时间
 * &lt;scene&gt;_w_s_l_ts     上次窗口策略时间
 * </pre>
 *
 * <p>服务端配置字段：
 * <table border="1">
 *   <tr><th>key</th><th>含义</th></tr>
 *   <tr><td>config_xview_close_time_sw</td><td>场景开关</td></tr>
 *   <tr><td>di</td><td>上传间隔</td></tr>
 *   <tr><td>dt</td><td>上传延迟</td></tr>
 *   <tr><td>ut / ui</td><td>上传时间戳/间隔</td></tr>
 *   <tr><td>plc</td><td>策略配置对象（逐子项存储 `<scene>_plc_<name>`）</td></tr>
 * </table>
 *
 * <p>可读化说明：原方法 A/B/f/k~z 已语义化。
 */
public class SceneConfig extends SceneConfigBase {

    SceneConfig(ps.g prefs, String scene) {
        super(prefs, scene);
    }

    /** 上传启动延迟（默认 3s，0 → 3）（原方法 start()）。 */
    public long start() {
        long delay = this.prefs.b(this.scene + "_u_delay", 3L);
        return delay == 0 ? 3L : delay;
    }

    /** 上传间隔（默认 20s，0 → 20）（原方法 getInterval()）。 */
    public long getInterval() {
        long interval = this.prefs.b(this.scene + "_u_interval", 20L);
        return interval == 0 ? 20L : interval;
    }

    /** 上次上传时间（原方法 getTime()）。 */
    public long getTime() {
        return this.prefs.b(this.scene + "_u_l_ts", 0L);
    }

    /** 执行间隔（默认 15s）（原方法 getInterval2()）。 */
    @Override
    public long getInterval2() {
        return this.prefs.b(this.intervalKey, 15L);
    }

    /** 解析服务端配置（原方法 parseConfig(JSONObject)）。 */
    @Override
    protected void parseConfig(JSONObject config) {
        super.f(config);
        g(config.optInt("config_xview_close_time_sw") == 1);
        i(config.optLong("di"));
        h(config.optLong("dt"));
        write(config.optLong("ut"));
        write2(config.optLong("ui"));
        JSONObject policy = config.optJSONObject("plc");
        if (policy != null) {
            Iterator<String> keys = policy.keys();
            while (keys.hasNext()) {
                String name = keys.next();
                JSONObject item = policy.optJSONObject(name);
                if (item != null && item.length() != 0) {
                    j(name, item.toString());
                }
            }
        }
    }

    /** 通用 long 取值（原方法 getLONGGet(String,long)）。 */
    public long getLONGGet(String key, long defaultValue) {
        return this.prefs.b(this.scene + key, defaultValue);
    }

    /** 策略字符串（原方法 getValueByString(String,String)）。 */
    public String getValueByString(String name, String defaultValue) {
        return getJSON(name, defaultValue, null);
    }

    /** 策略 JSON 字段（原方法 getJSON(String,String,String)）。 */
    public String getJSON(String name, String field, String defaultValue) {
        if (!switchState(name)) {
            return defaultValue;
        }
        String json = error(name);
        if (json == null) {
            return defaultValue;
        }
        try {
            return new JSONObject(json).optString(field, defaultValue);
        } catch (Throwable unused) {
            return defaultValue;
        }
    }

    /** 窗口策略时间（原方法 getTime2(long)）。 */
    public long getTime2(long defaultValue) {
        return getLONGGet("_w_s_l_ts", defaultValue);
    }

    /** 策略是否存在（原方法 isPut(String)）。 */
    public boolean isPut(String name) {
        return error(name) != null;
    }

    /** 策略开关（原方法 switchState(String)）。 */
    public boolean switchState(String name) {
        return switchState4(name, true);
    }

    /** 策略子开关（原方法 switchState2(String,String)）。 */
    public boolean switchState2(String name, String field) {
        return switchState3(name, field, true);
    }

    /** 策略子开关带默认（原方法 switchState3(String,String,boolean)）。 */
    public boolean switchState3(String name, String field, boolean defaultValue) {
        if (os.a.floatValue0()) {
            return false;
        }
        String json = error(name);
        if (json == null) {
            return defaultValue;
        }
        try {
            JSONObject object = new JSONObject(json);
            return object.optInt("config_xview_close_time_sw") == 1
                    && object.optInt(field, defaultValue ? 1 : 0) == 1;
        } catch (Throwable unused) {
            return defaultValue;
        }
    }

    /** 策略总开关（原方法 switchState4(String,boolean)）。 */
    public boolean switchState4(String name, boolean defaultValue) {
        if (os.a.floatValue0()) {
            return false;
        }
        String json = error(name);
        if (json == null) {
            return defaultValue;
        }
        try {
            return new JSONObject(json).optInt("config_xview_close_time_sw") == 1;
        } catch (Throwable unused) {
            return defaultValue;
        }
    }

    /** 写 long 配置（原方法 writeLONGConfig(String,long)）。 */
    public void writeLONGConfig(String key, long value) {
        this.prefs.e(this.scene + key, value);
    }

    /** 写上传延迟（原方法 write(long)）。 */
    public void write(long delay) {
        this.prefs.e(this.scene + "_u_delay", delay);
    }

    /** 写上传间隔（原方法 write2(long)）。 */
    public void write2(long interval) {
        this.prefs.e(this.scene + "_u_interval", interval);
    }

    /** 写上次批次时间（原方法 write3(long)）。 */
    public void write3(long timestamp) {
        this.prefs.e(this.scene + "_u_b_l_ts", timestamp);
    }

    /** 写上次上传时间（原方法 write4(long)）。 */
    public void write4(long timestamp) {
        this.prefs.e(this.scene + "_u_l_ts", timestamp);
    }

    /** 写窗口策略时间（原方法 write5(long)）。 */
    public void write5(long timestamp) {
        writeLONGConfig("_w_s_l_ts", timestamp);
    }
}
