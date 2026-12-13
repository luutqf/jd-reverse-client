package com.jd.security.jdguard.config;

import org.json.JSONObject;

/**
 * 动态配置基类（原混淆抽象类 {@code js.a}，97 行）。
 *
 * <p>所有动态配置（event/script/invoke）继承此类，字段：
 * <ul>
 *   <li>{@link #id}：配置 ID（JSON "id"）；</li>
 *   <li>{@link #local}：本地状态 JSON（JSON "local"）；</li>
 * </ul>
 *
 * <h3>4 组枚举</h3>
 * <table border="1">
 *   <tr><th>枚举</th><th>值</th><th>含义</th></tr>
 *   <tr><td>UploadType</td><td>UPLOAD(1) / TERMINAL(2)</td><td>上传类型：上传 / 终端</td></tr>
 *   <tr><td>RunState</td><td>RUNNING(1) / FINISHED(2) / PENDING(3)</td><td>运行状态</td></tr>
 *   <tr><td>RuleState</td><td>INVALID(-1) / WHITE(0) / BLACK(1) / UNKNOWN(2)</td><td>规则黑白名单状态</td></tr>
 *   <tr><td>ScheduleType</td><td>SCHEDULED(1) / EXTERNAL(2) / ONCE(3)</td><td>调度类型：计划 / 外部 / 一次</td></tr>
 * </table>
 *
 * <p>子类：js.e（事件）、js.f（invoke）、js.g（脚本）。
 */
public abstract class DynamicConfigBase {

    /** 配置 ID（原 field60940）。 */
    public int id;

    /** 本地状态 JSON（原 field60941）。 */
    public JSONObject local;

    /** 上传类型（原枚举 EnumC1163a）。 */
    public enum UploadType {
        UPLOAD(1),
        TERMINAL(2);

        private int val;

        UploadType(int val) {
            this.val = val;
        }

        public int getVal() {
            return this.val;
        }

        public void setVal(int val) {
            this.val = val;
        }
    }

    /** 运行状态（原枚举 b）。 */
    public enum RunState {
        RUNNING(1),
        FINISHED(2),
        PENDING(3);

        private int val;

        RunState(int val) {
            this.val = val;
        }

        public int getVal() {
            return this.val;
        }
    }

    /** 规则状态（原枚举 c）。 */
    public enum RuleState {
        INVALID(-1),
        WHITE(0),
        BLACK(1),
        UNKNOWN(2);

        private int val;

        RuleState(int val) {
            this.val = val;
        }

        public int getVal() {
            return this.val;
        }
    }

    /** 调度类型（原枚举 d）。 */
    public enum ScheduleType {
        SCHEDULED(1),
        EXTERNAL(2),
        ONCE(3);

        private int val;

        ScheduleType(int val) {
            this.val = val;
        }

        public int getVal() {
            return this.val;
        }
    }

    /** 解析通用字段（原方法 parse(JSONObject)）。 */
    public DynamicConfigBase parse(JSONObject json) {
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

    /** 合并本地状态（子类实现）（原方法 b）。 */
    public abstract void getState(DynamicConfigBase other);
}
