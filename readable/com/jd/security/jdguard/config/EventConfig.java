package com.jd.security.jdguard.config;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 事件配置（原混淆类 {@code js.e}，278 行，extends {@link DynamicConfigBase}）。
 *
 * <p>"event_config_event_" 配置项（JDG 动态事件最小单元）：
 * <table border="1">
 *   <tr><th>字段</th><th>JSON</th><th>含义</th></tr>
 *   <tr><td>version</td><td>"version"</td><td>版本</td></tr>
 *   <tr><td>uploadType</td><td>"eventType"</td><td>UPLOAD(1)/TERMINAL(其他)</td></tr>
 *   <tr><td>eventName</td><td>"eventName"</td><td>事件名</td></tr>
 *   <tr><td>platform</td><td>"platform"</td><td>平台</td></tr>
 *   <tr><td>needReport</td><td>"needReport"</td><td>是否需要上报</td></tr>
 *   <tr><td>triggerType</td><td>"type"</td><td>SCHEDULED(1)/EXTERNAL(2)/ONCE(3)</td></tr>
 *   <tr><td>fatigueLevel</td><td>"fatigueLevel"</td><td>疲劳阈值（秒，×1000）</td></tr>
 *   <tr><td>timeout</td><td>"timeOut"</td><td>超时（默认 3000ms）</td></tr>
 *   <tr><td>associatedRules</td><td>"associatedRuleList"</td><td>关联规则 ID 列表</td></tr>
 *   <tr><td>randomDelay</td><td>"trigDelay"（a,b 逗号）</td><td>随机延迟区间 [a,b] 秒</td></tr>
 *   <tr><td>sid</td><td>"sid"</td><td>会话 ID</td></tr>
 *   <tr><td>scriptNames / scriptUrls</td><td>"scriptName"/"scriptUrl"</td><td>脚本名/URL 列表</td></tr>
 * </table>
 *
 * <p>本地状态（local）：
 * <pre>
 * taskResult(-1/0/1 → RuleState INVALID/WHITE/BLACK)
 * extParams / lastExecuteTime / lastReportTime / startTime
 * executeStatus(1/2 → RUNNING/FINISHED，其他 PENDING) / invoked
 * </pre>
 *
 * <p>equals 按 id+version；hashCode 用 "id+version" 字串。
 *
 * <p>可读化说明：原字段 field60956…field60976、方法 b/a/equals/hashCode/toString 已语义化。
 */
public class EventConfig extends DynamicConfigBase {

    /** 版本（原 field60956）。 */
    public int version;

    /** 上传类型（原 field60957）。 */
    public UploadType uploadType;

    /** 事件名（原 field60958）。 */
    public String eventName;

    /** 平台（原 field60959）。 */
    public int platform;

    /** 是否上报（原 field60960）。 */
    public boolean needReport;

    /** 触发类型（原 field60961）。 */
    public ScheduleType triggerType;

    /** 疲劳阈值（原 field60962，毫秒）。 */
    public long fatigueLevel = 0;

    /** 超时（原 field60963，默认 3000）。 */
    public long timeout = 3000;

    /** 关联规则（原 field60964）。 */
    public List<Integer> associatedRules = new ArrayList<>();

    /** 随机延迟区间（原 field60965）。 */
    public Pair<Integer, Integer> randomDelay = null;

    /** 会话 ID（原 field60966）。 */
    public long sid;

    /** 脚本名列表（原 field60967）。 */
    public List<String> scriptNames = new ArrayList<>();

    /** 脚本 URL 列表（原 field60968）。 */
    public List<String> scriptUrls = new ArrayList<>();

    /** 规则状态（原 field60969）。 */
    public RuleState ruleState = RuleState.UNKNOWN;

    /** 扩展参数（原 field60970）。 */
    public JSONObject extParams;

    /** 上次执行时间（原 field60971）。 */
    public long lastExecuteTime = 0;

    /** 上次上报时间（原 field60972）。 */
    public long lastReportTime = 0;

    /** 运行状态（原 field60973）。 */
    public RunState runState = RunState.PENDING;

    /** 是否已调用（原 field60974）。 */
    public AtomicBoolean invoked = new AtomicBoolean(false);

    /** 开始时间（原 field60975）。 */
    public long startTime = 0;

    /** 执行计数（原 field60976）。 */
    public AtomicInteger executeCount = new AtomicInteger(0);

    /** 合并本地状态（原方法 b）。 */
    @Override
    public void getState(DynamicConfigBase other) {
        if (!(other instanceof EventConfig) || other.local == null) {
            return;
        }
        int taskResult = other.local.optInt("taskResult");
        if (taskResult == -1) {
            this.ruleState = RuleState.INVALID;
        } else if (taskResult == 0) {
            this.ruleState = RuleState.WHITE;
        } else if (taskResult == 1) {
            this.ruleState = RuleState.BLACK;
        } else {
            this.ruleState = RuleState.UNKNOWN;
        }
        this.extParams = other.local.optJSONObject("extParams");
        if (other.local.has("lastExecuteTime")) {
            this.lastExecuteTime = other.local.optLong("lastExecuteTime");
        }
        if (other.local.has("lastReportTime")) {
            this.lastReportTime = other.local.optLong("lastReportTime");
        }
        if (other.local.has("startTime")) {
            this.startTime = other.local.optLong("startTime");
        }
        int executeStatus = other.local.optInt("executeStatus");
        this.runState = executeStatus == 1 ? RunState.RUNNING
                : (executeStatus == 2 ? RunState.FINISHED : RunState.PENDING);
        this.invoked.set(other.local.optBoolean("invoked", false));
        this.local = other.local;
    }

    /** 解析配置（原方法 c/parseConfig(JSONObject)）。 */
    public EventConfig parseConfig(JSONObject json) {
        super.a(json);
        this.version = json.optInt("version");
        this.uploadType = json.optInt("eventType") != 1
                ? UploadType.TERMINAL : UploadType.UPLOAD;
        this.eventName = json.optString("eventName");
        this.platform = json.optInt("platform");
        this.needReport = json.optBoolean("needReport");
        int trigger = json.optInt("type");
        if (trigger == 1) {
            this.triggerType = ScheduleType.SCHEDULED;
        } else if (trigger == 2) {
            this.triggerType = ScheduleType.EXTERNAL;
        } else if (trigger == 3) {
            this.triggerType = ScheduleType.ONCE;
        }
        String delay = json.optString("trigDelay");
        if (!TextUtils.isEmpty(delay)) {
            String[] parts = delay.split(",");
            if (parts.length == 2) {
                this.randomDelay = new Pair<>(Integer.valueOf(Integer.parseInt(parts[0])),
                        Integer.valueOf(Integer.parseInt(parts[1])));
            }
        }
        this.fatigueLevel = ((long) json.optInt("fatigueLevel")) * 1000;
        this.timeout = json.optLong("timeOut");
        JSONArray rules = json.optJSONArray("associatedRuleList");
        if (rules != null) {
            for (int i = 0; i < rules.length(); i++) {
                this.associatedRules.add(Integer.valueOf(rules.getInt(i)));
            }
        }
        this.sid = json.optLong("sid", 0L);
        JSONArray names = json.optJSONArray("scriptName");
        if (names != null) {
            for (int i = 0; i < names.length(); i++) {
                this.scriptNames.add(names.optString(i));
            }
        }
        JSONArray urls = json.optJSONArray("scriptUrl");
        if (urls != null) {
            for (int i = 0; i < urls.length(); i++) {
                this.scriptUrls.add(urls.optString(i));
            }
        }
        if (this.local != null) {
            getState(this);
            if (this.startTime == 0 && this.randomDelay != null) {
                int min = this.randomDelay.first.intValue();
                int max = this.randomDelay.second.intValue();
                this.startTime = System.currentTimeMillis()
                        + (((long) (min + new Random().nextInt(max - min + 1))) * 1000);
            }
        }
        return this;
    }

    @Override
    public boolean equals(@Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        EventConfig other = (EventConfig) obj;
        return this.id == other.id && this.version == other.version;
    }

    @Override
    public int hashCode() {
        return ("" + this.id + this.version).hashCode();
    }

    @NonNull
    @Override
    public String toString() {
        try {
            JSONObject json = new JSONObject();
            json.putOpt("version", Integer.valueOf(this.version));
            json.putOpt("eventType", Integer.valueOf(this.uploadType.getVal()));
            json.putOpt("eventName", this.eventName);
            json.putOpt("platform", Integer.valueOf(this.platform));
            json.putOpt("needReport", Boolean.valueOf(this.needReport));
            json.putOpt("type", Integer.valueOf(this.triggerType.getVal()));
            json.putOpt("fatigueLevel", Long.valueOf(this.fatigueLevel / 1000));
            json.putOpt("timeOut", Long.valueOf(this.timeout));
            json.putOpt("id", Integer.valueOf(this.id));
            json.putOpt("associatedRuleList", new JSONArray(this.associatedRules));
            if (this.randomDelay != null) {
                json.putOpt("trigDelay", this.randomDelay.first + "," + this.randomDelay.second);
            }
            json.putOpt("sid", Long.valueOf(this.sid));
            json.putOpt("scriptName", new JSONArray(this.scriptNames));
            json.putOpt("scriptUrl", new JSONArray(this.scriptUrls));
            JSONObject localState = new JSONObject();
            localState.putOpt("taskResult", Integer.valueOf(this.ruleState.getVal()));
            localState.putOpt("extParams", this.extParams);
            localState.putOpt("lastExecuteTime", Long.valueOf(this.lastExecuteTime));
            localState.putOpt("lastReportTime", Long.valueOf(this.lastReportTime));
            localState.putOpt("startTime", Long.valueOf(this.startTime));
            localState.putOpt("executeStatus", Integer.valueOf(this.runState.getVal()));
            localState.putOpt("invoked", Boolean.valueOf(this.invoked.get()));
            this.local = localState;
            json.putOpt("local", localState);
            return json.toString();
        } catch (Throwable unused) {
            return "";
        }
    }
}
