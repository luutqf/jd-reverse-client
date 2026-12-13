package com.jd.stat.security;

/**
 * 降级判定接口（原混淆接口 {@code com.jd.stat.security.DowngradeHelper}）。
 *
 * <p>JD Stat 安全能力降级策略：当设备/环境不满足安全检测条件时（如 native 库加载失败、
 * 系统版本过低、隐私未授权），调用方通过 {@link #isNeedDowngrade()} 决定是否降级到
 * 简化采集路径（跳过 TEE/CC/强风控项）。
 *
 * <p>实现类由 JD Stat 初始化时注入（security.*），默认实现返回 false。
 */
public interface DowngradeHelper {
    /** 是否需要降级（true = 走简化路径）。 */
    boolean isNeedDowngrade();
}
