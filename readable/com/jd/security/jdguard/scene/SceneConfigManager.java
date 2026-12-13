package com.jd.security.jdguard.scene;

import android.text.TextUtils;
import java.util.Map;
import org.json.JSONObject;

/**
 * 场景配置管理器（原混淆类 {@code us.d}，138 行，extends {@link ps.PeriodicTask}）。
 *
 * <p>拉取 EVA 服务端配置（`qs.d.getEvaConfigs()`）并按 STATIC/ENV 分发到各场景配置：
 * <ul>
 *   <li>{@link #getInstance()}：单例；</li>
 *   <li>{@link #getConfig4(qs.d)}：注入配置源；</li>
 *   <li>{@link #start()}：启动周期任务（`os.a.W()` 线程池 & `os.a.Q()` 周期）；</li>
 *   <li>{@link #getConfig2()}：拉配置 → {@link #getConfig(Map)} 分发；</li>
 *   <li>{@link #getByConfig(ts.b.d)}：按类型创建场景配置（ENV→us.c / STATIC→us.e / 默认 us.a）。</li>
 * </ul>
 *
 * <p>配置键：`plc`（配置 JSON，optInt("uv",1) 更新间隔分钟）→ 保存 `eva_plc_update_interval`；
 * 上次时间戳 `eva_plc_update_l_ts`。
 *
 * <p>可读化说明：原字段 field70966/field70967/field70968、内部类 a、方法 A~z 已语义化。
 */
public class SceneConfigManager extends ps.PeriodicTask {

    /** 单例（原 field70966）。 */
    private static SceneConfigManager instance;

    /** 最近配置（原 field70967）。 */
    private static Map<String, String> configs;

    /** 配置源（原 field70968）。 */
    private qs.d configSource;

    public SceneConfigManager() {
        super(0L, os.EvaEngineContext.getCount());
    }

    /** 写更新间隔（原方法 A）。 */
    private void writeUpdate(long intervalMinutes) {
        this.prefs.e("eva_plc_update_interval", intervalMinutes);
    }

    /** 读更新间隔（原方法 C）：默认 1 分钟。 */
    private long readUpdate() {
        return this.prefs.b("eva_plc_update_interval", 1L);
    }

    /** 单例（原方法 w）。 */
    public static SceneConfigManager getInstance() {
        if (instance == null) {
            synchronized (SceneConfigManager.class) {
                if (instance == null) {
                    instance = new SceneConfigManager();
                }
            }
        }
        return instance;
    }

    /** 分发配置（原方法 z）。 */
    private void getConfig(Map<String, String> config) {
        try {
            String plc = config.get("plc");
            if (TextUtils.isEmpty(plc)) {
                return;
            }
            writeUpdate(new JSONObject(plc).optInt("uv", 1));
            s(System.currentTimeMillis());
            for (ts.b.d type : ts.b.d.values()) {
                getByConfig(type).a(config);
            }
        } catch (Throwable unused) {
        }
    }

    /** 拉取并分发配置（原方法 B）。 */
    public void getConfig2() {
        try {
            configs = this.configSource.getEvaConfigs();
        } catch (Throwable error2) {
            error2.printStackTrace();
            configs = null;
        }
        Map<String, String> config = configs;
        if (config == null || config.isEmpty()) {
            return;
        }
        getConfig(configs);
    }

    @Override
    protected boolean getL() {
        return false;
    }

    /** 周期执行（原方法 m）。 */
    @Override
    protected void perform() {
        getConfig2();
    }

    /** 时间戳 key（原方法 o）。 */
    @Override
    protected String getTimestampKEY() {
        return "eva_plc_update_l_ts";
    }

    /** 配置源为空时跳过（原方法 q）。 */
    @Override
    protected boolean getConfig3() {
        return this.configSource == null;
    }

    /** 周期（原方法 t）：分钟 → ms。 */
    @Override
    protected long getNumberByLong(long defaultValue) {
        return readUpdate() * 60000;
    }

    /** 注入配置源（原方法 v）。 */
    public SceneConfigManager getConfig4(qs.d source) {
        this.configSource = source;
        return this;
    }

    /** 按类型创建场景配置（原方法 x）。 */
    public qs.i getByConfig(ts.b.d type) {
        switch (type) {
            case ENV:
                return new us.SceneConfig(this.prefs, type.key);
            case STATIC:
                return new us.e(this.prefs, type.key);
            default:
                return new us.SceneConfigBase(this.prefs, type.key);
        }
    }

    /** 启动（原方法 y）。 */
    public void start() {
        if (this.configSource != null) {
            p(os.EvaEngineContext.getThread());
        }
    }
}
