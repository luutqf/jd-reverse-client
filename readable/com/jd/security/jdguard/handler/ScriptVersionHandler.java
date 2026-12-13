package com.jd.security.jdguard.handler;

import org.json.JSONObject;

/**
 * 脚本配置版本处理器（原混淆类 {@code ls.e}）。
 *
 * <p>与 {@link EventVersionHandler} 相同逻辑，但比较的是 `pver` 与
 * `event_config_script_` 版本；`rollBack.pver` 触发回滚。
 */
public class ScriptVersionHandler implements ConfigHandler {

    /** 是否有变更（原 field62325）。 */
    public boolean changed = false;

    /** 是否应用变更（原 field62326）。 */
    public boolean applied = false;

    /** 版本（原 field62327）。 */
    public int version = 0;

    /** 解析版本（原方法 parseVersion(JSONObject, boolean)）。 */
    public void parseVersion(JSONObject json, boolean force) {
        JSONObject rollBack;
        int localVersion = ns.d.i().f("event_config_script_", 0);
        if (json.has("pver")) {
            int pver = json.optInt("pver");
            this.version = pver;
            if (localVersion == 0 || localVersion != pver) {
                this.changed = true;
            }
        }
        if (this.version == localVersion || !json.has("rollBack")
                || (rollBack = json.optJSONObject("rollBack")) == null || !rollBack.has("pver")) {
            return;
        }
        if (rollBack.optInt("pver", 0) != localVersion) {
            this.changed = true;
        } else {
            this.changed = false;
            ns.d.i().E("event_config_script_", this.version);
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
