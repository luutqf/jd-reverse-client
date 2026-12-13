package com.jd.security.jdguard.scene;

import android.text.TextUtils;
import com.jingdong.common.XView2.common.XView2Constants;
import java.util.Iterator;
import org.json.JSONObject;
import com.jd.security.jdguard.provider.EvalPrefs;

/**
 * 设备信息采集开关配置（原混淆类 {@code us.e}，继承 {@link ScannerConfig}）。
 *
 * <p>配置 JSON 形如：
 * <pre>
 * {
 *   "ct": 1,            // 总开关（XView2Constants.KEY_CONFIG_XVIEW_CLOSE_TIME_SW == "ct"）
 *   "di": ...,          // 启动延迟
 *   "dt": ...,          // 间隔
 *   "plc": {            // 各类别配置
 *     "hwp": "{\"bd\":1,...}",
 *     "hws": "...",
 *     ...
 *   }
 * }
 * </pre>
 *
 * <p>供 {@link at.DeviceFingerprintCollector} 使用：
 * <ul>
 *   <li>{@link #switchState(String)}：类别总开关；</li>
 *   <li>{@link #switchState2(String, String)}：类别下字段开关。</li>
 * </ul>
 *
 * <p>可读化说明：原方法 b/f/k/l/m/n 已语义化。

 * <p><b>版本说明</b>：本文件为第 41 号早期语义化版本（原类 us.e），
 * 最新/完整版见 {@code readable/us/StatisSceneConfig.java}（#258）。
 */
public class DeviceInfoSwitch extends ScannerConfig {

    DeviceInfoSwitch(g store, String scenario) {
        super(store, scenario);
    }

    /** 扫描间隔（默认 10 分钟）（原方法 b）。 */
    @Override
    public long getInterval() {
        return this.store.b(this.intervalKey, 10L);
    }

    /** 解析配置 JSON（原方法 f）。 */
    @Override
    protected void parseConfigJSON(JSONObject json) {
        try {
            super.f(json);
            boolean switchOn = true;
            if (json.optInt(XView2Constants.KEY_CONFIG_XVIEW_CLOSE_TIME_SW) != 1) {
                switchOn = false;
            }
            g(switchOn);
            i(json.optLong("di"));
            h(json.optLong("dt"));
            JSONObject plc = json.optJSONObject("plc");
            Iterator<String> keys = plc.keys();
            while (keys.hasNext()) {
                String key = keys.next();
                JSONObject fieldConfig = plc.optJSONObject(key);
                if (fieldConfig != null && fieldConfig.length() != 0) {
                    j(key, fieldConfig.toString());
                }
            }
        } catch (Throwable unused) {
        }
    }

    /** 类别总开关（原方法 k）。 */
    public boolean switchState(String category) {
        return switchState3(category, false);
    }

    /** 类别下字段开关（原方法 l）。 */
    public boolean switchState2(String category, String field) {
        return isIs(category, field, false);
    }

    /**
     * 判断类别下字段是否开启（原方法 m）：
     * 读取类别 JSON，若无 "ct" 键视为开启；否则要求 ct==1 且 field==1。
     */
    public boolean isIs(String category, String field, boolean defaultValue) {
        if (os.a.floatValue0()) {
            bt.JdgLog.debugFormat("[3288] sdk degrade [%s]-isOn-3", getClass().getSimpleName());
            return false;
        }
        String json = error(category);
        if (json == null) {
            return defaultValue;
        }
        try {
            if (TextUtils.isEmpty(json)) {
                return false;
            }
            JSONObject node = new JSONObject(json);
            if (node.has(XView2Constants.KEY_CONFIG_XVIEW_CLOSE_TIME_SW)) {
                return (node.optInt(XView2Constants.KEY_CONFIG_XVIEW_CLOSE_TIME_SW) == 1)
                        && (node.optInt(field) == 1);
            }
            return true;
        } catch (Throwable unused) {
            return defaultValue;
        }
    }

    /** 类别总开关（原方法 n）：无 "ct" 键视为开启，否则要求 ct==1。 */
    public boolean switchState3(String category, boolean defaultValue) {
        if (os.a.floatValue0()) {
            return false;
        }
        String json = error(category);
        if (json == null) {
            return defaultValue;
        }
        try {
            if (TextUtils.isEmpty(json)) {
                return false;
            }
            JSONObject node = new JSONObject(json);
            return !node.has(XView2Constants.KEY_CONFIG_XVIEW_CLOSE_TIME_SW)
                    || node.optInt(XView2Constants.KEY_CONFIG_XVIEW_CLOSE_TIME_SW) == 1;
        } catch (Throwable unused) {
            return defaultValue;
        }
    }
}
