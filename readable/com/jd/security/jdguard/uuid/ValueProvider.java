package com.jd.security.jdguard.uuid;

/**
 * 取值提供者接口（原混淆接口 {@code rs.a}，8 行，泛型）。
 *
 * <p>{@link #get()}：取值；{@link #set(T)}：写值（返回是否成功）。
 * 被 ps.e（ChainedValueProvider）链式调用，实现 UUID 多来源兜底。
 */
public interface ValueProvider<T> {

    /** 取值。 */
    T get();

    /** 写值。 */
    boolean set(T value);
}
