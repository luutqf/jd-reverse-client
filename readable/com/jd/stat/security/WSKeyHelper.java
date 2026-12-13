package com.jd.stat.security;

/**
 * WSKey 提供者（原混淆接口 {@code com.jd.stat.security.WSKeyHelper}，10 行）。
 *
 * <p>宿主 App 实现后注入，JD Stat 通过它获取 Web 登录态：
 * <ul>
 *   <li>{@link #getEid()}：设备指纹 eid；</li>
 *   <li>{@link #getPin()}：用户 PIN；</li>
 *   <li>{@link #getWsKey()}：A2/wsKey。</li>
 * </ul>
 */
public interface WSKeyHelper {

    /** 设备指纹 eid。 */
    String getEid();

    /** 用户 PIN。 */
    String getPin();

    /** A2 / wsKey。 */
    String getWsKey();
}
