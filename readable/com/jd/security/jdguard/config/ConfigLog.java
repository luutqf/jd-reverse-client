package com.jd.security.jdguard.config;

import org.json.JSONObject;

/**
 * 配置日志（原混淆类 {@code js.d}，72 行）。
 *
 * <p>动态配置执行日志，字段：
 * <table border="1">
 *   <tr><th>字段</th><th>JSON key</th><th>含义</th></tr>
 *   <tr><td>time</td><td>"time"</td><td>时间戳（字符串）</td></tr>
 *   <tr><td>level</td><td>"level"</td><td>日志级别 DEBUG/INFO/WARN/ERROR</td></tr>
 *   <tr><td>code</td><td>"code"</td><td>结果码（字符串）</td></tr>
 *   <tr><td>message</td><td>"msg"</td><td>消息</td></tr>
 *   <tr><td>function</td><td>"function"</td><td>函数/事件名</td></tr>
 *   <tr><td>ext</td><td>"ext"</td><td>扩展信息</td></tr>
 * </table>
 *
 * <p>被 DynamicReportTask（ns.c）收集后批量上报（code/msg/other）。
 */
public class ConfigLog {

    /** 时间戳（原 field60949）。 */
    public long time;

    /** 级别（原 field60950）。 */
    public LogLevel level;

    /** 结果码（原 field60951）。 */
    public int code;

    /** 消息（原 field60952）。 */
    public String message;

    /** 函数名（原 field60953）。 */
    public String function;

    /** 扩展信息（原 field60954）。 */
    public String ext;

    /** 日志级别（原内部枚举 a）。 */
    public enum LogLevel {
        DEBUG("DEBUG"),
        INFO("INFO"),
        WARN("WARN"),
        ERROR("ERROR");

        private final String name;

        LogLevel(String name) {
            this.name = name;
        }

        public String getName() {
            return this.name;
        }
    }

    /** 转 JSON（原方法 a）。 */
    public JSONObject getJSON() {
        JSONObject json = new JSONObject();
        try {
            json.putOpt("time", Long.toString(this.time));
            json.putOpt("level", this.level.getName());
            json.putOpt("code", Integer.toString(this.code));
            json.putOpt("msg", this.message);
            json.putOpt("function", this.function);
            json.putOpt("ext", this.ext);
        } catch (Throwable unused) {
        }
        return json;
    }

    @Override
    public String toString() {
        return getJSON().toString();
    }
}
