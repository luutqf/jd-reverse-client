package com.jd.stat.network;

import java.util.HashSet;

/**
 * JD Stat 重试策略（原混淆类 {@code com.jd.stat.network.g}）。
 *
 * <p>{@link #is(Exception, int, HttpRequest)} 判断异常是否应重试：
 * <pre>
 * 重试条件 = attempts < retryCount
 *          && !cancelled
 *          && (命中可重试异常集合 或 未命中不可重试异常集合)
 * </pre>
 *
 * <p>两个集合（原 field24710 / field24711）当前为空，便于后续按异常类型扩展白/黑名单。
 */
class RetryPolicy {

    /** 可重试异常类型（原 field24710）。 */
    private static final HashSet<Class<?>> RETRIABLE = new HashSet<>();

    /** 不可重试异常类型（原 field24711）。 */
    private static final HashSet<Class<?>> NON_RETRIABLE = new HashSet<>();

    /** 是否应重试（原方法 a）。 */
    public static boolean is(Exception exception, int attempts, HttpRequest request) {
        return attempts < request.h() && !request.l()
                && (matches(RETRIABLE, exception) || !matches(NON_RETRIABLE, exception));
    }

    /** 异常类型集合匹配（原方法 is(HashSet, Throwable)）。 */
    protected static boolean matches(HashSet<Class<?>> types, Throwable throwable) {
        for (Class<?> type : types) {
            if (type.isInstance(throwable)) {
                return true;
            }
        }
        return false;
    }
}
