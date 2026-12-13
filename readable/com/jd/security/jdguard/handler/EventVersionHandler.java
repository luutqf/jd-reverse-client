package com.jd.security.jdguard.handler;

import org.json.JSONObject;

/**
 * 事件配置版本处理器（原混淆类 {@code ls.a}）。
 *
 * <p>比较升级响应中的 `ever` 与本地 `event_config_event_` 版本：
 * <ul>
 *   <li>首次（本地为 0）或版本不同 → {@link #changed} = true；</li>
 *   <li>`rollBack.ever` 与本地一致 → 回滚：{@link #changed}=false 并清本地版本；</li>
 *   <li>否则标记变更。</li>
 * </ul>
 */
public class EventVersionHandler implements ConfigHandler {

    /** 是否有变更（原 field62318）。 */
    public boolean changed = false;

    /** 是否应用变更（原 field62319）。 */
    public boolean applied = false;

    /** 版本（原 field62320）。 */
    public int version = 0;

    /** 解析版本（原方法 parseVersion(JSONObject, boolean)）。 */
    public void parseVersion(JSONObject json, boolean force) {
        JSONObject rollBack;
        int localVersion = ns.d.i().f("event_config_event_", 0);
        if (json.has("ever")) {
            int ever = json.optInt("ever");
            this.version = ever;
            if (localVersion == 0 || localVersion != ever) {
                this.changed = true;
            }
        }
        if (this.version == localVersion || !json.has("rollBack")
                || (rollBack = json.optJSONObject("rollBack")) == null || !rollBack.has("ever")) {
            return;
        }
        if (rollBack.optInt("ever", 0) != localVersion) {
            this.changed = true;
        } else {
            this.changed = false;
            ns.d.i().E("event_config_event_", this.version);
        }
    }

    /** 应用变更（原方法 b）。 */
    public void perform() {
        if (!this.changed) {
            this.applied = false;
        } else {
            this.changed = false;
            this.applied = true;
        }
    }
}
