package com.jd.security.jdguard.scene;

import android.text.TextUtils;
import java.util.Iterator;
import org.json.JSONObject;

/**
 * STATIC 场景配置（原混淆类 {@code us.e}，93 行，extends {@link SceneConfigBase}）。
 *
 * <p>与 {@link SceneConfig} 同样的配置解析（config_xview_close_time_sw/di/dt/plc），
 * 但开关判断语义不同：
 * <ul>
 *   <li>默认间隔 **10 分钟**（父类 360s）；</li>
 *   <li>{@link #switchState4(String,boolean)}：策略开关（无 close_time_sw 字段视为开启）；</li>
 *   <li>{@link #switchState3(String,String,boolean)}：策略子开关（存在 close_time_sw 时必须 ==1 且字段==1）；</li>
 *   <li>{@link #switchState(String)} = switchState4(str, false)；{@link #switchState2(str,field)} = switchState3(str, field, false)。</li>
 * </ul>
 *
 * <p>`os.a.f0()` 总关闭 → 所有判断返回 false（并打日志 [3288]）。
 *
 * <p>可读化说明：原方法 b/f/k/l/m/n 已语义化。
 */
public class StatisSceneConfig extends SceneConfigBase {

    StatisSceneConfig(ps.g prefs, String scene) {
        super(prefs, scene);
    }

    /** 默认间隔 10 分钟（原方法 b）。 */
    @Override
    public long get10() {
        return this.prefs.b(this.intervalKey, 10L);
    }

    /** 解析配置（原方法 f）。 */
    @Override
    protected void parseConfig(JSONObject config) {
        try {
            super.f(config);
            g(config.optInt("config_xview_close_time_sw") == 1);
            i(config.optLong("di"));
            h(config.optLong("dt"));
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
        } catch (Throwable unused) {
        }
    }

    /** 策略开关（默认 false）（原方法 k）。 */
    public boolean switchState(String name) {
        return switchState4(name, false);
    }

    /** 策略子开关（默认 false）（原方法 l）。 */
    public boolean switchState2(String name, String field) {
        return switchState3(name, field, false);
    }

    /** 策略子开关（原方法 m）。 */
    public boolean switchState3(String name, String field, boolean defaultValue) {
        if (os.EvaEngineContext.floatValue0()) {
            bt.b.b("[3288] sdk degrade [%s]-isOn-3", getClass().getSimpleName());
            return false;
        }
        String json = error(name);
        if (json == null) {
            return defaultValue;
        }
        try {
            if (TextUtils.isEmpty(json)) {
                return false;
            }
            JSONObject object = new JSONObject(json);
            if (object.has("config_xview_close_time_sw")) {
                return object.optInt("config_xview_close_time_sw") == 1
                        && object.optInt(field) == 1;
            }
            return true;
        } catch (Throwable unused) {
            return defaultValue;
        }
    }

    /** 策略开关（原方法 n）。 */
    public boolean switchState4(String name, boolean defaultValue) {
        if (os.EvaEngineContext.floatValue0()) {
            return false;
        }
        String json = error(name);
        if (json == null) {
            return defaultValue;
        }
        try {
            if (TextUtils.isEmpty(json)) {
                return false;
            }
            JSONObject object = new JSONObject(json);
            return !object.has("config_xview_close_time_sw")
                    || object.optInt("config_xview_close_time_sw") == 1;
        } catch (Throwable unused) {
            return defaultValue;
        }
    }
}
