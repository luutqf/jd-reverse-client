package com.jd.security.jdguard.store;

/**
 * 带版本的事件处理器（原混淆接口 {@code ms.e}，6 行，extends {@link EventHandler}）。
 *
 * <p>增加 {@link #a(int)}：按版本号获取处理结果（如 FPS 版本校验）。
 */
public interface EventHandlerWithVersion extends EventHandler {

    /** 按版本获取（原方法 a）。 */
    int getByVersionGet(int version);
}
