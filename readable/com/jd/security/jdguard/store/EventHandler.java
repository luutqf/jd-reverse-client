package com.jd.security.jdguard.store;

/**
 * 事件处理器接口（原混淆接口 {@code ms.d}，6 行）。
 *
 * <p>{@link #b(js.a)}：处理一个动态配置（返回处理结果）。
 * 子接口 {@link EventHandlerWithVersion} 增加版本方法。
 */
public interface EventHandler {

    /** 处理配置（原方法 b）。 */
    js.a getConfig(js.a config);
}
