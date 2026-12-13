package com.jd.security.jdguard.handler;

import org.json.JSONObject;

/**
 * 事件配置写入处理器（原混淆类 {@code ls.f}）。
 *
 * <p>升级响应中的 `events` 字段写入 `event_config_event_`；
 * {@link #writeEventConfig()} 返回事件版本。
 */
public class EventConfigHandler implements ConfigHandler {

    /** JEN 数据存储（原字段 field62328）。 */
    private final ns.d store = ns.d.i();

    /** 事件版本（原方法 a）。 */
    public int getEventVersion() {
        return this.store.f("event_config_event_", 0);
    }

    /** 写入事件配置（原方法 writeEventConfig(JSONObject, boolean)）。 */
    public void writeEventConfig(JSONObject json, boolean force) {
        JSONObject events;
        if (!json.has("events") || (events = json.optJSONObject("events")) == null) {
            return;
        }
        this.store.w("event_config_event_", events, force, new ms.d[0]);
    }

    /** 空实现（原方法 c）。 */
    public void perform() {
    }
}
