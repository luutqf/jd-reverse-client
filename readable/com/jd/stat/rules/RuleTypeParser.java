package com.jd.stat.rules;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * 规则类型集合工具（原混淆类 {@code com.jd.stat.rules.j}，lambda 合成类）。
 *
 * <p>{@link #getSetByObject(Object[])} 把数组转为**不可变 Set**，重复元素抛 IllegalArgumentException。
 * 用于把规则 JSON 中的 `types` 数组（如 click/scroll/keyboard）转成集合。
 */
public final class RuleTypeParser {

    public static Set<String> getSetByObject(Object[] items) {
        HashSet<String> set = new HashSet<>(items.length);
        for (Object item : items) {
            Objects.requireNonNull(item);
            if (!set.add((String) item)) {
                throw new IllegalArgumentException("duplicate element: " + item);
            }
        }
        return Collections.unmodifiableSet(set);
    }
}
