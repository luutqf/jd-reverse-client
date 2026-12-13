package com.jd.security.jdguard.scene;

import android.text.TextUtils;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import com.jd.security.jdguard.provider.EvalPrefs;
import qs.i;

/**
 * JDG 设备信息扫描器配置（原混淆类 {@code us.a}，实现 {@code qs.i}）。
 *
 * <p>存储 key 前缀（由场景名 prefix 生成）：
 * <pre>
 * &lt;prefix&gt;            → 配置 JSON（plc 来源）
 * &lt;prefix&gt;_plc_&lt;key&gt;  → 单字段配置
 * &lt;prefix&gt;_l_ts        → 上次扫描时间戳
 * &lt;prefix&gt;_s_delay     → 启动延迟
 * &lt;prefix&gt;_s_interval  → 扫描间隔（分钟）
 * &lt;prefix&gt;_s_sw        → 开关
 * </pre>
 *
 * <p>语义化说明：原字段 field70956…field70964 已按语义重命名。

 * <p><b>版本说明</b>：本文件为第 40 号早期语义化版本（原类 us.a），
 * 最新/完整版见 {@code readable/us/SceneConfigBase.java}（#238）。
 */
public class ScannerConfig implements qs.i {

    /** 场景名（原 field70956）。 */
    protected String scenario;

    /** 单字段配置前缀（原 field70957）。 */
    protected String fieldPrefix;

    /** 上次扫描时间 key（原 field70958）。 */
    protected String lastScanKey;

    /** 启动延迟 key（原 field70959）。 */
    protected String startupDelayKey;

    /** 扫描间隔 key（原 field70960）。 */
    protected String intervalKey;

    /** 开关 key（原 field70961）。 */
    protected String switchKey;

    /** 持久化存储（原 field70962）。 */
    protected g store;

    /** 原始场景名（原 field70963）。 */
    private String rawScenario;

    /** 是否已从网络配置更新（原 field70964）。 */
    boolean updatedFromRemote = false;

    ScannerConfig(g store, String scenario) {
        this.store = store;
        this.rawScenario = scenario;
        this.scenario = scenario;
        this.fieldPrefix = this.scenario + "_plc_";
        this.lastScanKey = this.scenario + "_l_ts";
        this.startupDelayKey = this.scenario + "_s_delay";
        this.intervalKey = this.scenario + "_s_interval";
        this.switchKey = this.scenario + "_s_sw";
    }

    /** 从网络配置 Map 读取并解析自身 JSON（原方法 a）。 */
    @Override
    public void getConfigMAPReadParseJSON(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        try {
            String json = map.get(this.rawScenario);
            if (TextUtils.isEmpty(json)) {
                return;
            }
            getFByJSONObject(new JSONObject(json));
        } catch (JSONException unused) {
        }
    }

    /** 扫描间隔（分钟，默认 360）（原方法 b）。 */
    @Override
    public long getInterval() {
        return this.store.b(this.intervalKey, 360L);
    }

    /** 上次扫描时间（原方法 c）。 */
    @Override
    public long getTime() {
        return this.store.b(this.lastScanKey, 0L);
    }

    /** 保存上次扫描时间（原方法 d）。 */
    @Override
    public void save(long timestampMs) {
        this.store.e(this.lastScanKey, timestampMs);
    }

    /** 读取单字段配置（原方法 e）。 */
    protected String readConfig(String field) {
        return this.store.c(this.fieldPrefix + field, null);
    }

    /** 扫描开关（默认 true）（原方法 enable）。 */
    @Override
    public boolean enable() {
        return this.store.a(this.switchKey, true);
    }

    /** 保存开关（原方法 g）。 */
    public void save2(boolean enabled) {
        this.store.d(this.switchKey, enabled);
    }

    /** 保存启动延迟（原方法 h）。 */
    public void saveStart(long delayMs) {
        this.store.e(this.startupDelayKey, delayMs);
    }

    /** 保存扫描间隔（原方法 i）。 */
    public void save3(long intervalMs) {
        this.store.e(this.intervalKey, intervalMs);
    }

    /** 保存单字段配置（原方法 j）。 */
    protected void saveConfig(String field, String value) {
        this.store.f(this.fieldPrefix + field, value);
    }

    /** 解析自身 JSON（子类覆写，原方法 f）。 */
    protected void getFByJSONObject(JSONObject json) {
    }
}
