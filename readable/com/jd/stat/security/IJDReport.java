package com.jd.stat.security;

import java.util.HashMap;

/**
 * JDReport 埋点桥（原混淆接口 {@code com.jd.stat.security.IJDReport}，8 行）。
 *
 * <p>宿主 App 实现后通过 `JMA.setJdReportImplementation(impl)` 注入，
 * JD Stat 通过 {@link #reportCustomData} 上报性能/自动化埋点。
 *
 * <p>参数：bizId、eventName、page、自定义字段 HashMap。
 */
public interface IJDReport {

    /** 上报自定义埋点。 */
    void reportCustomData(String bizId, String eventName, String page,
                          HashMap<String, String> extra);
}
