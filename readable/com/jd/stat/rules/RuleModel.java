package com.jd.stat.rules;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.jingdong.common.deeplinkhelper.imhelper.session.DDMessageType;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 风控规则模型（原混淆类 {@code com.jd.stat.rules.d}，Event/Rule）。
 *
 * <p>规则 JSON 结构：
 * <pre>
 * {
 *   "eventid": "...",           // 事件 ID
 *   "m_scopeId": "...",         // 作用域 ID
 *   "ev_type": 2,               // 事件类型
 *   "spmid": "...",             // SPM 页面 ID
 *   "pageids": ["..."],         // 适用页面
 *   "clt_groups": [{id,report_itl,report_type}],   // 采集组
 *   "user_behaviors": {
 *     "in":  {record, types[], max_points, min_points},
 *     "out": {report, save, id}
 *   },
 *   "disposal": [{ruleId,id,scopeId,configVersion,result}]
 * }
 * </pre>
 *
 * <p>可读化说明：原字段 field24764…field24771、内部类 a/b/c/d/e、方法 a~h 已语义化。
 */
public class RuleModel {

    /** 事件 ID（原 field24764）。 */
    private String eventId;

    /** 作用域 ID（原 field24765）。 */
    private String scopeId;

    /** 事件类型（原 field24766）。 */
    private int eventType;

    /** SPM 页面 ID（原 field24767）。 */
    private String spmId;

    /** 适用页面 ID（原 field24768）。 */
    private String[] pageIds;

    /** 采集组（原 field24769）。 */
    private CltGroup[] cltGroups;

    /** 用户行为配置（原 field24770）。 */
    private UserBehaviors userBehaviors;

    /** 处置配置（原 field24771）。 */
    private Disposal[] disposals;

    /** 采集组（原内部类 com.jd.stat.rules.d$a）。 */
    public static class CltGroup {
        /** 组 ID（原 field24772）。 */
        public final String id;
        /** 上报间隔（原 field24773）。 */
        public final long reportInterval;
        /** 上报类型（原 field24774）。 */
        public final String reportType;

        public CltGroup(String id, long reportInterval, String reportType) {
            this.id = id;
            this.reportInterval = reportInterval;
            this.reportType = reportType;
        }

        @Override
        public String toString() {
            return "CltGroup{id='" + this.id + "', reportItl=" + this.reportInterval
                    + ", reportType='" + this.reportType + "'}";
        }
    }

    /** 处置配置（原内部类 com.jd.stat.rules.d$b）。 */
    public static class Disposal {
        /** 规则 ID（原 field24775）。 */
        public final String ruleId;
        /** 处置 ID（原 field24776）。 */
        public final String id;
        /** 作用域 ID（原 field24777）。 */
        public final String scopeId;
        /** 配置版本（原 field24778）。 */
        public final String configVersion;
        /** 处置结果（原 field24779）。 */
        public final JSONObject result;
        /** 结果字段 Map（原 field24780）。 */
        public final HashMap<String, String> resultMap = new HashMap<>();

        public Disposal(String ruleId, String id, String scopeId, String configVersion,
                        JSONObject result) {
            this.ruleId = ruleId;
            this.id = id;
            this.scopeId = scopeId;
            this.configVersion = configVersion;
            if (result == null) {
                this.result = new JSONObject();
                return;
            }
            this.result = result;
            Iterator<String> keys = result.keys();
            while (keys.hasNext()) {
                String key = keys.next();
                this.resultMap.put(key, result.optString(key, ""));
            }
        }

        @Override
        public String toString() {
            return "Disposal{ruleId='" + this.ruleId + "', id=" + this.id
                    + "', scopeId=" + this.scopeId + "', configVersion=" + this.configVersion
                    + "', result='" + this.result + "'}";
        }
    }

    /** 用户行为配置（原内部类 com.jd.stat.rules.d$c）。 */
    public static class UserBehaviors {
        /** 进入配置（原 field24781）。 */
        public final Entry in;
        /** 退出配置（原 field24782）。 */
        public final Exit out;

        public UserBehaviors(Entry in, Exit out) {
            this.in = in;
            this.out = out;
        }

        @Override
        public String toString() {
            return "UserBehaviors{in=" + this.in + ", out=" + this.out + '}';
        }
    }

    /** 页面进入配置（原内部类 com.jd.stat.rules.d$d）。 */
    public static class Entry {
        /** 是否记录（原 field24783）。 */
        public final boolean record;
        /** 记录类型（点击/滚动/键盘）（原 field24784）。 */
        public final String[] types;
        /** 最大点数（原 field24785）。 */
        public final int maxPoints;
        /** 最小点数（原 field24786）。 */
        public final int minPoints;

        public Entry(boolean record, String[] types, int maxPoints, int minPoints) {
            this.record = record;
            this.types = types;
            this.maxPoints = maxPoints;
            this.minPoints = minPoints;
        }

        @Override
        public String toString() {
            return "UserBehaviorsIn{record=" + this.record + ", types="
                    + Arrays.toString(this.types) + ", max_points=" + this.maxPoints
                    + ", min_points=" + this.minPoints + '}';
        }
    }

    /** 页面退出配置（原内部类 com.jd.stat.rules.d$e）。 */
    public static class Exit {
        /** 是否上报（原 field24787）。 */
        public final boolean report;
        /** 是否保存（原 field24788）。 */
        public final boolean save;
        /** 记录 ID（原 field24789）。 */
        public final String id;

        public Exit(boolean report, boolean save, String id) {
            this.report = report;
            this.save = save;
            this.id = id;
        }

        @Override
        public String toString() {
            return "UserBehaviorsOut{report=" + this.report + ", save=" + this.save
                    + ", id='" + this.id + "'}";
        }
    }

    public RuleModel(JSONObject json) throws JSONException {
        this.eventId = "";
        this.scopeId = "";
        this.eventType = 2;
        this.spmId = "";
        this.pageIds = new String[0];
        this.cltGroups = new CltGroup[0];
        this.eventId = json.optString("eventid");
        this.scopeId = json.optString("m_scopeId");
        this.eventType = json.optInt("ev_type");
        this.spmId = json.optString("spmid", "");
        this.pageIds = com.jd.stat.common.utils.JsonStringUtils.getJSONARRAYSTRING(json.optJSONArray("pageids"));
        this.cltGroups = parseCltGroups(json.optJSONArray("clt_groups"));
        this.userBehaviors = parseUserBehaviors(json.optJSONObject("user_behaviors"));
        this.disposals = parseDisposals(json.optJSONArray("disposal"));
    }

    /** 解析进入配置（原私有方法 getCltGroup(JSONObject)）。 */
    @Nullable
    private static Entry parseEntry(JSONObject json) throws JSONException {
        if (json != null) {
            return new Entry(json.optBoolean("record", false),
                    com.jd.stat.common.utils.JsonStringUtils.getJSONARRAYSTRING(json.optJSONArray("types")),
                    json.optInt("max_points", 0),
                    json.optInt("min_points", 0));
        }
        return null;
    }

    /** 解析退出配置（原私有方法 getConfig(JSONObject)）。 */
    @Nullable
    private static Exit parseExit(JSONObject json) {
        if (json != null) {
            return new Exit(json.optBoolean("report", false),
                    json.optBoolean("save", false), json.optString("id", ""));
        }
        return null;
    }

    /** 解析用户行为（原私有方法 getEventID(JSONObject)）。 */
    @Nullable
    private static UserBehaviors parseUserBehaviors(JSONObject json) throws JSONException {
        if (json == null) {
            return null;
        }
        return new UserBehaviors(parseEntry(json.optJSONObject("in")),
                parseExit(json.optJSONObject(DDMessageType.MESSAGE_UP_OFFINE)));
    }

    /** 事件类型（原方法 getEvent()）。 */
    public int getEvent() {
        return this.eventType;
    }

    /** 作用域 ID（原方法 getID()）。 */
    public String getID() {
        return TextUtils.isEmpty(this.scopeId) ? "" : this.scopeId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RuleModel other = (RuleModel) obj;
        return this.eventType == other.eventType && Objects.equals(this.eventId, other.eventId);
    }

    /** 适用页面（原方法 getPage()）。 */
    public String[] getPage() {
        return this.pageIds;
    }

    /** SPM ID（原方法 getSPMID()）。 */
    public String getSPMID() {
        return this.spmId;
    }

    /** 用户行为（原方法 getUserBehaviors()）。 */
    public UserBehaviors getUserBehaviors() {
        return this.userBehaviors;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.eventId, Integer.valueOf(this.eventType));
    }

    @Override
    public String toString() {
        return "Event{eventId='" + this.eventId + "', mScopeId=" + this.scopeId
                + ", eventType=" + this.eventType + ", spmId=" + this.spmId
                + ", pageIds=" + Arrays.toString(this.pageIds)
                + ", cltGroups=" + Arrays.toString(this.cltGroups)
                + ", disposal=" + Arrays.toString(this.disposals) + '}';
    }

    /** 采集组（原方法 getCltGroup()）。 */
    public CltGroup[] getCltGroup() {
        return this.cltGroups;
    }

    /** 处置配置（原方法 getConfig()）。 */
    public Disposal[] getConfig() {
        return this.disposals;
    }

    /** 事件 ID（原方法 getEventID()）。 */
    public String getEventID() {
        return this.eventId;
    }

    /** 解析采集组（原私有方法 getCltGroup(JSONArray)）。 */
    private static CltGroup[] parseCltGroups(JSONArray array) throws JSONException {
        if (array == null) {
            return new CltGroup[0];
        }
        CltGroup[] groups = new CltGroup[array.length()];
        for (int i = 0; i < array.length(); i++) {
            JSONObject json = array.getJSONObject(i);
            groups[i] = new CltGroup(json.optString("id", ""),
                    Long.parseLong(json.optString("report_itl", "0")),
                    json.optString("report_type", ""));
        }
        return groups;
    }

    /** 解析处置配置（原私有方法 getConfig(JSONArray)）。 */
    private static Disposal[] parseDisposals(JSONArray array) throws JSONException {
        if (array == null) {
            return new Disposal[0];
        }
        Disposal[] disposals = new Disposal[array.length()];
        for (int i = 0; i < array.length(); i++) {
            JSONObject json = array.getJSONObject(i);
            disposals[i] = new Disposal(json.optString("ruleId", ""),
                    json.optString("id", ""), json.optString("scopeId", ""),
                    json.optString("configVersion", ""), json.optJSONObject("result"));
        }
        return disposals;
    }
}
