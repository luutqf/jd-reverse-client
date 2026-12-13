package com.jd.security.jdguard.config;

import org.json.JSONObject;

/**
 * 配置请求（原混淆类 {@code js.c}，18 行）。
 *
 * <p>字段：
 * <ul>
 *   <li>{@link #type}：请求类型（枚举 {@link RequestType}：CONFIG 配置 / UPGRADE 升级）；</li>
 *   <li>{@link #body}：请求体 JSON。</li>
 * </ul>
 *
 * <p>被 is.a（DynamicConfigTask）用于区分 CONFIG/UPGRADE 处理路径。
 */
public class ConfigRequest {

    /** 请求类型（原 field60946）。 */
    public RequestType type;

    /** 请求体（原 field60947）。 */
    public JSONObject body;

    /** 请求类型枚举（原内部枚举 a）。 */
    public enum RequestType {
        CONFIG,
        UPGRADE
    }
}
