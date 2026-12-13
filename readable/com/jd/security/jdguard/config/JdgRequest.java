package com.jd.security.jdguard.config;

import org.json.JSONObject;

/**
 * JDG 配置/升级请求模型（原混淆类 {@code js.c}）。
 *
 * <p>由 {@code ks.b}/{@code ks.d} 模块构建，交给 {@code vs.a} 上报：
 * <ul>
 *   <li>{@link #requestType}：CONFIG / UPGRADE；</li>
 *   <li>{@link #body}：请求体 JSON。</li>
 * </ul>

 * <p><b>版本说明</b>：本文件为第 73 号早期语义化版本（原类 js.c），
 * 最新/完整版见 {@code readable/js/ConfigRequest.java}（#266）。
 */
public class JdgRequest {

    /** 请求类型（原 field60946）。 */
    public RequestType requestType;

    /** 请求体（原 field60947）。 */
    public JSONObject body;

    /** 请求类型枚举（原 js.c$a）。 */
    public enum RequestType {
        CONFIG,
        UPGRADE
    }
}
