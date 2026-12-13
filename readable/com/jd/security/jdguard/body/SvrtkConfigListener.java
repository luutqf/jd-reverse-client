package com.jd.security.jdguard.body;

import org.json.JSONObject;

/**
 * SVRTK 服务端 token 配置回调接口（原混淆接口 {@code qs.k}，单方法 {@code a(JSONObject)}）。
 *
 * <p>由 {@link zs.EnvironmentScanTask} 在环境扫描响应含 {@code "svrtk"} 时回调；
 * 实现方 {@link ys.SvrtkManager} 把 token 写入/清除，底层走 JDG native 109 通道。
 */
public interface SvrtkConfigListener {

    /** 接收 SVRTK 配置（原方法 a）。 */
    void applySvrtkConfig(JSONObject svrtkConfig);
}
