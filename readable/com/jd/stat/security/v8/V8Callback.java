package com.jd.stat.security.v8;

/**
 * V8 Java 回调接口（原混淆接口 {@code com.jd.stat.security.v8.V8Callback}）。
 *
 * <p>对应 JS 里 `zorbifyBridge` / `jmaInvoke` 等回调：
 * {@link #V8Engine(V8ObjectWrapper, V8ArrayWrapper)} 返回结果写回 JS。
 */
public interface V8Callback {
    Object V8Engine(V8ObjectWrapper env, V8ArrayWrapper args) throws Throwable;
}
