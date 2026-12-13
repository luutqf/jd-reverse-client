package com.jd.security.jdguard.config;

import com.jingdong.jdsdk.network.toolbox.NetLogTracer;
import com.wangyin.payment.jdpaysdk.tn.TNConstants;
import org.json.JSONObject;

/**
 * JDG 事件日志（原混淆类 {@code js.d}）。
 *
 * <p>字段：time/level/code/msg/function/ext；可直接序列化为 JSON 上报。

 * <p><b>版本说明</b>：本文件为第 74 号早期语义化版本（原类 js.d），
 * 最新/完整版见 {@code readable/js/ConfigLog.java}（#267）。
 */
public class EventLog {

    /** 时间戳（原 field60949）。 */
    public long time;

    /** 日志级别（原 field60950）。 */
    public Level level;

    /** 错误码（原 field60951）。 */
    public int code;

    /** 消息（原 field60952）。 */
    public String msg;

    /** 功能名（原 field60953）。 */
    public String function;

    /** 扩展（原 field60954）。 */
    public String ext;

    /** 日志级别（原 js.d$a）。 */
    public enum Level {
        DEBUG("DEBUG"),
        INFO(NetLogTracer.CommonInfo.LOG_LEVEL_INFO),
        WARN("WARN"),
        ERROR(NetLogTracer.CommonInfo.LOG_LEVEL_ERROR);

        private final String name;

        Level(String name) {
            this.name = name;
        }

        public String getName() {
            return this.name;
        }
    }

    /** 转 JSON（原方法 a）。 */
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        try {
            json.putOpt("time", Long.toString(this.time));
            json.putOpt(TNConstants.BridgeData.KEY_LEVEL, this.level.getName());
            json.putOpt("code", Integer.toString(this.code));
            json.putOpt("msg", this.msg);
            json.putOpt("function", this.function);
            json.putOpt("ext", this.ext);
        } catch (Throwable unused) {
        }
        return json;
    }

    @Override
    public String toString() {
        return toJson().toString();
    }
}
