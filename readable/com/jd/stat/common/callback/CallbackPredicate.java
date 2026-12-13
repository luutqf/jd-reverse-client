package com.jd.stat.common.callback;

/**
 * 回调谓词（原混淆接口 {@code com.jd.stat.common.callback.CallbackPredicate}，6 行，泛型）。
 *
 * <p>{@link #a(T)}：判断输入是否满足条件，返回 boolean。
 * 常用于扫描回调（如 ProcessScanCallback 的简化形式）或过滤链。
 */
public interface CallbackPredicate<T> {

    /** 判定。 */
    boolean a(T value);
}
