package com.jd.stat.network;

import org.json.JSONObject;

/**
 * JD Stat 请求统计（原混淆类 {@code com.jd.stat.network.d}）。
 *
 * <p>统计字段：
 * <ul>
 *   <li>{@code req_gross_times}：累计请求数；</li>
 *   <li>{@code req_failed_times}：累计失败数；</li>
 *   <li>{@code req_last_failed_time}：最近失败时间。</li>
 * </ul>
 *
 * <p>{@link #getJSON()} 返回 JSON 字符串用于上报。
 */
public class RequestStatistics {

    /** 累计请求数（原 field24704）。 */
    public static int grossTimes;

    /** 累计失败数（原 field24705）。 */
    public static int failedTimes;

    /** 最近失败时间（原 field24706）。 */
    public static long lastFailedTime;

    /** 统计 JSON（原方法 a）。 */
    public static String getJSON() {
        JSONObject json = new JSONObject();
        try {
            json.put("req_gross_times", grossTimes);
            json.put("req_failed_times", failedTimes);
            json.put("req_last_failed_time", lastFailedTime);
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RequestStatisticsUtil", error.getMessage());
        }
        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.RequestStatisticsUtil",
                "req_gross_times=" + grossTimes + " req_failed_times=" + failedTimes
                        + " req_last_failed_time=" + lastFailedTime);
        return json.toString();
    }
}
