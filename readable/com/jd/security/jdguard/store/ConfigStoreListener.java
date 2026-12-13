package com.jd.security.jdguard.store;

/**
 * 配置存储监听（原混淆接口 {@code ms.b}，10 行）。
 *
 * <p>DynamicEventStore（ns.d）注册的监听器，配置版本变化时回调：
 * <ul>
 *   <li>{@link #b()}：event_config_invoke_ 变更；</li>
 *   <li>{@link #h()}：event_config_event_ 变更；</li>
 *   <li>{@link #i()}：event_config_script_ 变更。</li>
 * </ul>
 *
 * <p>实现类：is.c（DynamicConfigExecutor）。
 */
public interface ConfigStoreListener {

    /** invoke 配置变更。 */
    void b();

    /** event 配置变更。 */
    void h();

    /** script 配置变更。 */
    void i();
}
