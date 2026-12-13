package com.jd.stat.security;

import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;

/**
 * 采集规则（原混淆类 {@code com.jd.stat.security.CollectRule}，169 行）。
 *
 * <p>解析 `dependent` 规则数组（CollectionFieldManager.parseRules 使用）：
 * <pre>
 * ["规则名", "fix|alter|fix&alter|alter&fix|none", "配置JSON", 间隔秒, 优先级, ["依赖键"...]]
 * </pre>
 *
 * <p>字段语义：
 * <ul>
 *   <li>{@link #name}：规则名（如 ReportLoginScene）；</li>
 *   <li>{@link #type}：上报类型（fix / alter / 两者 / none）；</li>
 *   <li>{@link #fixEnabled}：是否 FIX 上报；{@link #alterEnabled}：是否 ALTER 上报；</li>
 *   <li>{@link #config}：规则配置 JSON 字符串；</li>
 *   <li>{@link #interval}：采集间隔（秒）；</li>
 *   <li>{@link #priority}：优先级；</li>
 *   <li>{@link #dependencies}：依赖键集合（如 "alter:ssid"）。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 field24872…field24878、方法 AtMon~JdStatGlobalContext 已语义化。
 */
public class CollectRule {

    /** 规则名（原 field24872）。 */
    private String name;

    /** 配置 JSON（原 field24873）。 */
    private String config;

    /** 优先级（原 field24874）。 */
    private int priority;

    /** 是否 FIX 上报（原 field24875）。 */
    private boolean fixEnabled;

    /** 是否 ALTER 上报（原 field24876）。 */
    private boolean alterEnabled;

    /** 间隔秒（原 field24877）。 */
    private int interval;

    /** 依赖键集合（原 field24878）。 */
    private Set<String> dependencies = new HashSet<>();

    public CollectRule(JSONArray array) {
        try {
            this.name = array.optString(0, "");
            String type = array.optString(1, "none");
            if ("fix&alter".equals(type) || "alter&fix".equals(type)) {
                this.fixEnabled = true;
                this.alterEnabled = true;
            } else if ("fix".equals(type)) {
                this.fixEnabled = true;
            } else if ("alter".equals(type)) {
                this.alterEnabled = true;
            } else {
                this.fixEnabled = false;
                this.alterEnabled = false;
            }
            this.config = array.optString(2, "{}");
            this.interval = Integer.parseInt(array.optString(3, "0"));
            this.priority = Integer.parseInt(array.optString(4, "0"));
            JSONArray deps = array.optJSONArray(5);
            if (deps != null) {
                for (int i = 0; i < deps.length(); i++) {
                    this.dependencies.add(deps.optString(i));
                }
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.a("CollectConfigRule", error2);
        }
    }

    /** 规则名（原方法 AtMon()）。 */
    public String AtMon() {
        return this.name;
    }

    /** 依赖键集合（原方法 BridgeCall()）。 */
    public Set<String> BridgeCall() {
        return this.dependencies;
    }

    /** 优先级（原方法 getCount()）。 */
    public int getCount() {
        return this.priority;
    }

    /** 间隔秒（原方法 ErrorReportBridge()）。 */
    public int ErrorReportBridge() {
        return this.interval;
    }

    /** 配置 JSON（原方法 BypassLaunchConfig()）。 */
    public String BypassLaunchConfig() {
        return this.config;
    }

    /** 是否 ALTER 上报（原方法 JdStatConfigFacade()）。 */
    public boolean JdStatConfigFacade() {
        return this.alterEnabled;
    }

    /** 是否 FIX 上报（原方法 JdStatGlobalContext()）。 */
    public boolean JdStatGlobalContext() {
        return this.fixEnabled;
    }

    /** 是否包含依赖键（原方法 AtMon(String)）。 */
    public boolean AtMon(String key) {
        return this.dependencies != null && this.dependencies.contains(key);
    }
}
