package com.jd.security.jdguard.config;

import org.json.JSONObject;

/**
 * JDG 动态事件模型基类（原混淆类 {@code js.a}）。
 *
 * <p>所有事件/规则/脚本配置都继承本类，持有：
 * <ul>
 *   <li>{@code id}：配置 ID；</li>
 *   <li>{@code local}：本地持久化状态 JSON。</li>
 * </ul>
 *
 * <p>内部枚举（原 js.a$EnumC1163a / b / c / d）：
 * <ul>
 *   <li>{@link UploadPolicy}：UPLOAD(1)/TERMINAL(2) —— 事件上传策略；</li>
 *   <li>{@link ExecStatus}：RUNNING(1)/FINISHED(2)/PENDING(3) —— 执行状态；</li>
 *   <li>{@link MatchResult}：INVALID(-1)/WHITE(0)/BLACK(1)/UNKNOWN(2) —— 匹配结果；</li>
 *   <li>{@link TriggerType}：SCHEDULED(1)/EXTERNAL(2)/ONCE(3) —— 触发类型。</li>
 * </ul>

 * <p><b>版本说明</b>：本文件为第 72 号早期语义化版本（原类 js.a），
 * 最新/完整版见 {@code readable/js/DynamicConfigBase.java}（#264）。
 */
public abstract class JdgModelBase {

    /** 配置 ID（原 field60940）。 */
    public int id;

    /** 本地状态 JSON（原 field60941）。 */
    public JSONObject local;

    /** 上传策略（原 js.a$EnumC1163a）。 */
    public enum UploadPolicy {
        UPLOAD(1),
        TERMINAL(2);

        private int val;

        UploadPolicy(int val) {
            this.val = val;
        }

        public int getVal() {
            return this.val;
        }

        public void setVal(int val) {
            this.val = val;
        }
    }

    /** 执行状态（原 js.a$b）。 */
    public enum ExecStatus {
        RUNNING(1),
        FINISHED(2),
        PENDING(3);

        private int val;

        ExecStatus(int val) {
            this.val = val;
        }

        public int getVal() {
            return this.val;
        }
    }

    /** 匹配结果（原 js.a$c）。 */
    public enum MatchResult {
        INVALID(-1),
        WHITE(0),
        BLACK(1),
        UNKNOWN(2);

        private int val;

        MatchResult(int val) {
            this.val = val;
        }

        public int getVal() {
            return this.val;
        }
    }

    /** 触发类型（原 js.a$d）。 */
    public enum TriggerType {
        SCHEDULED(1),
        EXTERNAL(2),
        ONCE(3);

        private int val;

        TriggerType(int val) {
            this.val = val;
        }

        public int getVal() {
            return this.val;
        }
    }

    /** 从 JSON 填充基础字段（原方法 a(JSONObject)）。 */
    public JdgModelBase fromJson(JSONObject json) {
        if (json == null) {
            return null;
        }
        if (json.has("id")) {
            this.id = json.optInt("id");
        }
        if (json.has("local")) {
            this.local = json.optJSONObject("local");
        }
        return this;
    }

    /** 合并本地状态（子类实现，原抽象方法 b(js.a)）。 */
    public abstract void mergeLocal(JdgModelBase other);
}
