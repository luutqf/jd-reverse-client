package com.jd.stat.security;

/**
 * 隐私协议状态（原混淆接口 {@code com.jd.stat.security.PrivacyHelper}，6 行）。
 *
 * <p>由宿主 App 实现并注入，JD Stat 通过该接口判断隐私协议是否已同意：
 * <pre>
 * 未同意 → 不采集设备信息/不上报
 * </pre>
 */
public interface PrivacyHelper {

    /** 隐私协议是否已同意。 */
    boolean isOpen();
}
