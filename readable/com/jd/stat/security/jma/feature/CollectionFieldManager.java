package com.jd.stat.security.jma.feature;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.jd.taronative.utils.TNConstants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 采集字段管理器（原混淆类 {@code com.jd.stat.security.jma.feature.CollectionFieldManager}）。
 *
 * <p>管理「哪些字段可采集、按什么规则脱敏、依赖关系」：
 * <ul>
 *   <li>{@link ReportType}：FIX（固定信息）/ ALTER（变更信息）；</li>
 *   <li>{@link FieldType}：NORMAL / SENSITIVE / DEPENDENT；</li>
 *   <li>默认采集规则 JSON（ReportLoginScene / PrivacyOn / locationUpdate）；</li>
 *   <li>敏感字段集合、依赖字段集合、字段规则 Map（security.c）。</li>
 * </ul>
 *
 * <p>脱敏约定：空值 → "FeatureGroupAdapterDelegate"；敏感 → "FeatureProvider"；依赖不满足 → "FeatureFieldRegistry"。
 *
 * <p>可读化说明：原字段 field24985…field24990、内部类 FeatureGroupAdapterDelegate/FeatureGroupAdapter/FeatureCollector、方法 FeatureGroupAdapterDelegate~FeatureFieldRegistry 已语义化。
 */
public class CollectionFieldManager {

    /** 敏感字段集合（原 field24985）。 */
    private static final Set<String> SENSITIVE_FIELDS = new HashSet<>();

    /** 依赖关系集合（"fix:key" / "alter:key"）（原 field24986）。 */
    private static final Set<String> DEPENDENT_KEYS = new HashSet<>();

    /** 字段采集规则（原 field24987）。 */
    private static final HashMap<String, com.jd.stat.security.CollectRule> COLLECT_RULES = new HashMap<>();

    /** FIX 字段监听（原 field24988）。 */
    private static final CollectionFieldHandler.a FIX_LISTENER = new FixListener();

    /** ALTER 字段监听（原 field24989）。 */
    private static final CollectionFieldHandler.a ALTER_LISTENER = new AlterListener();

    /** 默认敏感字段集合（原 field24990）。 */
    private static final HashSet<String> DEFAULT_SENSITIVE_FIELDS;

    /** 字段类型（原枚举 FieldType）。 */
    public enum FieldType {
        NORMAL,
        SENSITIVE,
        DEPENDENT
    }

    /** 上报类型（原枚举 ReportType）。 */
    public enum ReportType {
        FIX,
        ALTER
    }

    /** FIX 监听（原内部类 FeatureGroupAdapterDelegate）。 */
    static class FixListener implements CollectionFieldHandler.a {
        @Override
        @SuppressLint({"ApplySharedPref"})
        public void FeatureGroupAdapterDelegate(String key) {
        }

        @Override
        @SuppressLint({"ApplySharedPref"})
        public void FeatureGroupAdapterDelegate(String key, Object value) {
            try {
                com.jd.stat.rules.h.b().b(key, value);
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.CollectionFieldManager", error2);
            }
        }
    }

    /** ALTER 监听（原内部类 FeatureGroupAdapter）。 */
    static class AlterListener implements CollectionFieldHandler.a {
        @Override
        @SuppressLint({"ApplySharedPref"})
        public void FeatureGroupAdapterDelegate(String key) {
        }

        @Override
        @SuppressLint({"ApplySharedPref"})
        public void FeatureGroupAdapterDelegate(String key, Object value) {
            try {
                com.jd.stat.rules.h.b().b(key, value);
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.CollectionFieldManager", error2);
            }
        }
    }

    static {
        HashSet<String> sensitive = new HashSet<>();
        DEFAULT_SENSITIVE_FIELDS = sensitive;
        sensitive.addAll(Arrays.asList(
                "sensors", "simulator", "slf", "accelerometer", "gyroscope", "orientation",
                "magneticField", "light", "multi_open", "dasu", "vapp", "gravity", "az", "ag",
                "ro", "lg", "jz", "jw", "aea", "esa", "aead", "awel", "rPList", "rootSuspicious",
                "appCount", "appList", "processCount", "processList", "btMac", "uid", "gid",
                "ctx", "awel", "jms", "bootId", "fmd", "frmd", "vlmd", "qmsl", "multi_open",
                "fileAbnormal", "virtualMemoryAbnormal", "rm", "fghv", "nhyy"));
    }

    /** 获取字段采集规则（原方法 FeatureGroupAdapterDelegate(String)）。 */
    public static com.jd.stat.security.CollectRule FeatureGroupAdapterDelegate(String key) {
        try {
            if (COLLECT_RULES.isEmpty()) {
                return null;
            }
            return COLLECT_RULES.get(key);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.CollectionFieldManager",
                    "getCollectRule error:" + error2.getMessage());
            return null;
        }
    }

    /** 构建 FIX 采集器（原方法 FeatureGroupAdapter(JSONObject,String,String)）。 */
    public static CollectionFieldHandler FeatureGroupAdapter(JSONObject target, final String eventId, final String extra) {
        CollectionFieldHandler handler = new CollectionFieldHandler(target);
        handler.a(FIX_LISTENER);
        handler.b((field, value) -> CollectionFieldManager.c(eventId, extra, field, value));
        handler.a((field, value) -> CollectionFieldManager.b(field, value));
        handler.a((field, value) -> CollectionFieldManager.d(eventId, extra, field, value));
        return handler;
    }

    /** 构建 ALTER 采集器（原方法 FeatureGroupAdapterDelegate(JSONObject,String,String)）。 */
    public static CollectionFieldHandler FeatureGroupAdapterDelegate(JSONObject target, final String eventId, final String extra) {
        CollectionFieldHandler handler = new CollectionFieldHandler(target);
        handler.a(ALTER_LISTENER);
        handler.b((field, value) -> CollectionFieldManager.a(eventId, extra, field, value));
        handler.a((field, value) -> CollectionFieldManager.a(field, value));
        handler.a((field, value) -> CollectionFieldManager.b(eventId, extra, field, value));
        return handler;
    }

    /** 字段类型判定（原方法 FeatureCollector(ReportType,String)）。 */
    public static FieldType FeatureCollector(ReportType reportType, String key) {
        if (!isSensitive(reportType, key)) {
            return isDependent(reportType, key) ? FieldType.DEPENDENT : FieldType.NORMAL;
        }
        int mode = com.jd.stat.security.JdStatConfigFacade.getInstance().E();
        if (mode == 1) {
            return FieldType.SENSITIVE;
        }
        if (mode != 2 && com.jd.stat.security.JdStatGlobalContext.field24907) {
            return FieldType.SENSITIVE;
        }
        return FieldType.NORMAL;
    }

    /** 设置采集规则（原方法 FeatureProvider(String)）。 */
    public static void FeatureProvider(String rulesJson) {
        JSONArray rules;
        try {
            if (TextUtils.isEmpty(rulesJson)) {
                SENSITIVE_FIELDS.clear();
                rules = new JSONArray(DEFAULT_RULES);
            } else {
                JSONObject json = new JSONObject(rulesJson);
                JSONArray sensitive = json.optJSONArray("sensitive");
                SENSITIVE_FIELDS.clear();
                if (sensitive != null) {
                    for (int i = 0; i < sensitive.length(); i++) {
                        String item = sensitive.optString(i);
                        if (!TextUtils.isEmpty(item)) {
                            SENSITIVE_FIELDS.add(item);
                        }
                    }
                }
                rules = json.optJSONArray("dependent");
                if (rules == null) {
                    rules = new JSONArray(DEFAULT_RULES);
                }
            }
            parseRules(rules);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.CollectionFieldManager",
                    "setCollectRule error:" + error2.getMessage());
        }
    }

    /** 默认采集规则（原硬编码 JSON）。 */
    private static final String DEFAULT_RULES =
            "[[\"ReportLoginScene\",\"fix&alter\",\"{\\\"sceneId\\\":\\\"basicShoppingProcess\\\","
                    + "\\\"businessId\\\":\\\"03b05847ea061aff507a5eedda9b5e29\\\"}\",\"2\",\"3600\","
                    + "[\"alter:ssid\",\"fix:wf\",\"fix:wifiRouterMac\",\"fix:wifiMac\"]],"
                    + "[\"PrivacyOn\",\"fix&alter\",\"JMA_normalScene\",\"1\",\"3600\",[]],"
                    + "[\"locationUpdate\",\"alter\",\"JMA_normalScene_LocationUpdate\",\"2\",\"3600\","
                    + "[\"alter:aiow\"]]]";

    /** 是否敏感字段（原方法 FeatureFieldRegistry(ReportType,String)）。 */
    public static boolean isSensitive(ReportType reportType, String key) {
        Set<String> fields = SENSITIVE_FIELDS;
        return !fields.isEmpty() ? fields.contains(key) : DEFAULT_SENSITIVE_FIELDS.contains(key);
    }

    /** 字段值脱敏（FIX/ALTER）（原方法 FeatureGroupAdapterDelegate/FeatureGroupAdapter(ReportType,...)）。 */
    private static Object maskValue(ReportType reportType, String key, Object value,
                                    String eventId, String extra) {
        FieldType fieldType = FeatureCollector(reportType, key);
        if (com.jd.stat.security.JdStatGlobalContext.a(key)) {
            return "FeatureGroupAdapterDelegate";
        }
        if (fieldType == FieldType.NORMAL) {
            if (!isSensitive(reportType, key) || com.jd.stat.security.JdStatGlobalContext.is2()) {
                return null;
            }
            return "FeatureGroupAdapterDelegate";
        }
        if (fieldType == FieldType.SENSITIVE) {
            return "FeatureProvider";
        }
        if (fieldType == FieldType.DEPENDENT && !isDependencySatisfied(reportType, key, eventId, extra)) {
            return "FeatureFieldRegistry";
        }
        return null;
    }

    /** 是否依赖字段（原方法 FeatureProvider(ReportType,String)）。 */
    public static boolean isDependent(ReportType reportType, String key) {
        return DEPENDENT_KEYS.contains(typeName(reportType) + TNConstants.COLON + key);
    }

    /** 类型名（原方法 FeatureGroupAdapterDelegate(ReportType)）：fix / alter。 */
    private static String typeName(ReportType reportType) {
        return reportType != ReportType.ALTER ? "fix" : "alter";
    }

    /** 依赖是否满足（原方法 FeatureGroupAdapterDelegate(ReportType,String,String,String)）。 */
    private static boolean isDependencySatisfied(ReportType reportType, String key,
                                                 String eventId, String extra) {
        com.jd.stat.security.CollectRule rule;
        if (TextUtils.isEmpty(extra) || TextUtils.isEmpty(eventId)
                || (rule = FeatureGroupAdapterDelegate(eventId)) == null
                || !TextUtils.equals(rule.e(), extra) || rule.d() != 2) {
            return false;
        }
        String dependencyKey = typeName(reportType) + TNConstants.COLON + key;
        if (rule.a(dependencyKey)) {
            return com.jd.stat.security.JdStatGlobalContext.a(dependencyKey, extra);
        }
        return false;
    }

    /** 是否允许采集（原方法 FeatureGroupAdapter(ReportType,String)）。 */
    public static boolean FeatureGroupAdapter(ReportType reportType, String key) {
        FieldType fieldType = FeatureCollector(reportType, key);
        if (fieldType == FieldType.NORMAL) {
            return true;
        }
        if (fieldType != FieldType.DEPENDENT) {
            return false;
        }
        return isDependencySatisfied(reportType, key, "", "");
    }

    /** 空实现（原方法 FeatureGroupAdapterDelegate(ReportType,String)）。 */
    private static void FeatureGroupAdapterDelegate(ReportType reportType, String key) {
    }

    /** 规则开关（原方法 FeatureGroupAdapter(String)）。 */
    public static boolean FeatureGroupAdapter(String key) {
        com.jd.stat.security.CollectRule rule = FeatureGroupAdapterDelegate(key);
        return rule == null || rule.f();
    }

    /** 规则开关（原方法 FeatureCollector(String)）。 */
    public static boolean FeatureCollector(String key) {
        com.jd.stat.security.CollectRule rule = FeatureGroupAdapterDelegate(key);
        return rule == null || rule.g();
    }

    /** 解析规则数组（原方法 FeatureGroupAdapterDelegate(JSONArray)）。 */
    private static void parseRules(JSONArray rules) {
        DEPENDENT_KEYS.clear();
        if (rules != null) {
            for (int i = 0; i < rules.length(); i++) {
                try {
                    com.jd.stat.security.CollectRule rule = new com.jd.stat.security.CollectRule(rules.optJSONArray(i));
                    if (!TextUtils.isEmpty(rule.a())) {
                        COLLECT_RULES.put(rule.a(), rule);
                    }
                    DEPENDENT_KEYS.addAll(rule.b());
                } catch (Throwable error2) {
                    com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.CollectionFieldManager",
                            "parseCollectRulesJson error:" + error2.getMessage());
                }
            }
        }
    }

    /** 值是否为空（null / "FeatureGroupAdapterDelegate" / 空串 / 空数组 / 空对象）（原方法 FeatureGroupAdapterDelegate(Object)）。 */
    private static boolean isEmptyValue(Object value) {
        if (value == null) {
            return true;
        }
        if (value instanceof String) {
            return value.equals("FeatureGroupAdapterDelegate") || ((String) value).length() == 0;
        }
        if (value instanceof JSONArray) {
            return ((JSONArray) value).length() == 0;
        }
        return (value instanceof JSONObject) && ((JSONObject) value).length() == 0;
    }

    // ---- 以下为 lambda 适配方法（原匿名类 p/q/r/s/t/u） ----

    private static Object FeatureCollector(String eventId, String extra, String field, Object value) {
        return maskValue(ReportType.FIX, field, value, eventId, extra);
    }

    private static Object FeatureProvider(String eventId, String extra, String field, Object value) {
        return maskValue(ReportType.FIX, field, value, eventId, extra);
    }

    private static Object FeatureGroupAdapterDelegate(String eventId, String extra, String field, Object value) {
        return maskValue(ReportType.ALTER, field, value, eventId, extra);
    }

    private static Object FeatureGroupAdapter(String eventId, String extra, String field, Object value) {
        return maskValue(ReportType.ALTER, field, value, eventId, extra);
    }

    private static void FeatureGroupAdapterDelegate(String field, Object value) {
        FeatureGroupAdapterDelegate(ReportType.ALTER, field);
    }

    private static void FeatureGroupAdapter(String field, Object value) {
        FeatureGroupAdapterDelegate(ReportType.FIX, field);
    }
}
