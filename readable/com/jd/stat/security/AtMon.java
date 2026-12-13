package com.jd.stat.security;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.jd.stat.security.jma.JMA;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * Activity 自动事件监控（原混淆类 {@code com.jd.stat.security.AtMon}，AtMon）。
 *
 * <p>根据配置规则（actStartEvts）在 Activity 启动时自动上报事件：
 * <ul>
 *   <li>规则字段：page（Activity 类名）、intent_params（要采集的 Intent 参数）、
 *       eventid、source、params（附加字段）、filter（匹配条件键值对）；</li>
 *   <li>触发：{@link #parseConfig(Activity)} 在宿主 Activity 启动时调用；</li>
 *   <li>采集：Intent extras（最多 20 个）+ jdjma_refer/jdjma_source/jdjma_ActivityStartTime；</li>
 *   <li>上报：{@code JMA.report(ctx, event, "", eventId)}。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 field24864/field24865、内部类 a$a、方法 a/BridgeCall 已语义化。
 */
public class AtMon {

    /** 单例（原 field24864）。 */
    private static final AtMon INSTANCE = new AtMon();

    /** page 类名 → 规则列表（原 field24865）。 */
    private volatile Map<String, List<AutoEventRule>> rulesByPage = new HashMap<>();

    /** 自动事件规则（原内部类 com.jd.stat.security.a$a）。 */
    public static class AutoEventRule {
        /** Activity 类名（原 field24866）。 */
        public String page;

        /** Intent 参数名列表（原 field24867）。 */
        public List<String> intentParams;

        /** 事件 ID（原 field24868）。 */
        public String eventId;

        /** 来源（原 field24869）。 */
        public String source;

        /** 需要附加的字段集合（原 field24870）。 */
        public Set<String> params;

        /** 过滤条件（key,value 交替）（原 field24871）。 */
        public String[] filter;

        public AutoEventRule(JSONObject json) {
            this.page = "";
            this.intentParams = new ArrayList<>();
            this.eventId = "";
            this.source = "";
            this.params = new HashSet<>();
            this.filter = new String[0];
            try {
                this.page = json.optString("page", "");
                if (json.has("intent_params")) {
                    this.intentParams = com.jd.stat.common.utils.CollectionUtils.b(
                            json.optString("intent_params", ""), ",");
                } else {
                    this.intentParams = null;
                }
                this.eventId = json.optString("eventid", "");
                this.source = json.optString("source", "");
                this.params = new HashSet<>(com.jd.stat.common.utils.CollectionUtils.b(
                        json.optString("params", ""), ","));
                JSONArray filters = json.optJSONArray("filter");
                if (filters != null) {
                    this.filter = com.jd.stat.common.utils.JsonStringUtils.getJSONARRAYSTRING(filters);
                }
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.AtMon", error2);
            }
        }

        /** 规则是否有效（原方法 a）。 */
        boolean isValid() {
            return !(TextUtils.isEmpty(this.page) || TextUtils.isEmpty(this.eventId));
        }
    }

    /** 采集 Intent 参数（原方法 BridgeCall(AutoEventRule, Activity)）。 */
    @NonNull
    private HashMap<String, String> extractIntentParams(AutoEventRule rule, Activity activity) {
        HashMap<String, String> params = new HashMap<>();
        Bundle extras = getExtras(activity.getIntent());
        if (extras != null && rule.intentParams != null) {
            if (rule.intentParams.isEmpty()) {
                int count = 0;
                for (String key : extras.keySet()) {
                    count++;
                    try {
                        params.put(key, String.valueOf(extras.get(key)));
                        if (count >= 20) {
                            break;
                        }
                    } catch (Throwable error2) {
                        com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.AtMon", error2);
                    }
                }
            } else {
                for (String key : rule.intentParams) {
                    try {
                        params.put(key, String.valueOf(extras.get(key)));
                    } catch (Throwable unused) {
                        params.put(key, "CollectRule");
                    }
                }
            }
        }
        return params;
    }

    /** 读取 Intent extras（原方法 parseConfig(Intent)）。 */
    private Bundle getExtras(Intent intent) {
        if (intent == null) {
            return null;
        }
        try {
            return intent.getExtras();
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.AtMon", error2);
            return null;
        }
    }

    /** 上报自动事件（原方法 parseConfig(AutoEventRule, Activity, HashMap, String, long)）。 */
    private void reportAutoEvent(AutoEventRule rule, Activity activity,
                                 HashMap<String, String> params, String referrer, long startTime) {
        try {
            JSONObject event = new JSONObject();
            for (Map.Entry<String, String> entry : params.entrySet()) {
                event.put(entry.getKey(), entry.getValue());
            }
            if (rule.params.contains("jdjma_refer")) {
                event.put("jdjma_refer", referrer);
            }
            if (rule.params.contains("jdjma_source")) {
                event.put("jdjma_source", rule.source);
            }
            if (rule.params.contains("jdjma_ActivityStartTime")) {
                event.put("jdjma_ActivityStartTime", String.valueOf(startTime));
            }
            JMA.report(JdStatGlobalContext.ctx, event, "", rule.eventId);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.AtMon", error2);
        }
    }

    /** 单例（原方法 parseConfig()）。 */
    public static AtMon parseConfig() {
        return INSTANCE;
    }

    /** Activity 启动时触发（原方法 parseConfig(Activity)）。 */
    public void parseConfig(@NonNull Activity activity) {
        try {
            if (com.jd.stat.security.JdStatConfigFacade.getInstance().a()) {
                List<AutoEventRule> rules = this.rulesByPage.get(activity.getClass().getCanonicalName());
                if (rules != null && !rules.isEmpty()) {
                    long now = System.currentTimeMillis();
                    Iterator<AutoEventRule> it = rules.iterator();
                    while (it.hasNext()) {
                        triggerRule(it.next(), activity, now);
                    }
                }
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.AtMon", error2);
        }
    }

    /** 触发单条规则（原方法 parseConfig(AutoEventRule, Activity, long)）。 */
    private void triggerRule(final AutoEventRule rule, final Activity activity, final long startTime) {
        try {
            if (matchesFilter(rule, activity)) {
                final HashMap<String, String> params = extractIntentParams(rule, activity);
                final String referrer = rule.params.contains("jdjma_refer")
                        ? JMA.getReferrers(activity) : "";
                com.jd.stat.network.b.b().a(new Runnable() {
                    @Override
                    public void run() {
                        reportAutoEvent(rule, activity, params, referrer, startTime);
                    }
                });
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.AtMon", error2);
        }
    }

    /** 解析规则配置（原方法 parseConfig(String)）。 */
    public void parseConfig(String config) {
        try {
            if (TextUtils.isEmpty(config)) {
                return;
            }
            JSONArray array = new JSONArray(config);
            HashMap<String, List<AutoEventRule>> map = new HashMap<>();
            for (int i = 0; i < array.length(); i++) {
                AutoEventRule rule = new AutoEventRule(array.optJSONObject(i));
                if (rule.isValid()) {
                    List<AutoEventRule> list = map.get(rule.page);
                    if (list == null) {
                        list = new ArrayList<>();
                        map.put(rule.page, list);
                    }
                    list.add(rule);
                }
            }
            this.rulesByPage = map;
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.AtMon", error2);
        }
    }

    /** 过滤条件匹配（原方法 parseConfig(AutoEventRule, Activity)）。 */
    private boolean matchesFilter(AutoEventRule rule, Activity activity) {
        try {
            String[] filter = rule.filter;
            if (filter != null && filter.length != 0) {
                Intent intent = activity.getIntent();
                Bundle extras;
                if (intent == null || (extras = intent.getExtras()) == null) {
                    return false;
                }
                for (int i = 0; i < filter.length; i += 2) {
                    int next = i + 1;
                    if (!String.valueOf(filter.length > next ? filter[next] : null)
                            .equals(String.valueOf(extras.get(filter[i])))) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.AtMon", error2);
            return false;
        }
    }
}
