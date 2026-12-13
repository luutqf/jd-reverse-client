package com.jd.stat.rules;

import android.content.BroadcastReceiver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import com.jd.stat.IDataBase;
import com.jd.stat.common.callback.DataCallback;
import com.jd.stat.security.jma.JMA;
import com.jingdong.sdk.baseinfo.BaseInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 风控规则管理器（原混淆类 {@code com.jd.stat.rules.h}，RuleManager，1387 行，核心覆盖主体）。
 *
 * <p>职责：
 * <ul>
 *   <li>加载规则（eventid / spmId / pageIds 三种索引）；</li>
 *   <li>注册 BroadcastReceiver：规则 eventid 即广播 action，收到后触发事件；</li>
 *   <li>事件上报（JMA endAiReport）与行为入库（表 `t_eb`）；</li>
 *   <li>维护页面队列（page）与 WebURL 队列，供 JS 规则读取；</li>
 *   <li>spmId 触发：{@link #getBySPMIDEvent(String)}。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 field24805…field24821、内部类 a/b/c/d、方法 a~i 已语义化。
 */
public class RuleManager extends BroadcastReceiver {

    /** 单例（原 field24805）。 */
    private static RuleManager instance;

    /** 本地数据库（原 field24813）。 */
    private IDataBase database;

    /** eventId → 规则（原 field24806）。 */
    private final ConcurrentHashMap<String, RuleModel> rulesByEventId = new ConcurrentHashMap<>();

    /** pageId → 规则列表（原 field24807）。 */
    private final ConcurrentHashMap<String, CopyOnWriteArrayList<RuleModel>> rulesByPageId =
            new ConcurrentHashMap<>();

    /** spmId → 规则列表（原 field24808）。 */
    private final ConcurrentHashMap<String, CopyOnWriteArrayList<RuleModel>> rulesBySpmId =
            new ConcurrentHashMap<>();

    /** 上报会话（原 field24809）。 */
    private final ConcurrentHashMap<String, error> reportSessions = new ConcurrentHashMap<>();

    /** 采集会话（原 field24810）。 */
    private final ConcurrentHashMap<String, floatValue> collectSessions = new ConcurrentHashMap<>();

    /** 当前页面（原 field24811）。 */
    private volatile String currentPage = "";

    /** 页面栈（原 field24812）。 */
    private final i pageStack = new getPage();

    /** 是否已注册广播（原 field24814）。 */
    private boolean receiverRegistered = false;

    /** 各事件上次上报时间（原 field24815）。 */
    private final ConcurrentHashMap<String, Long> lastReportTimes = new ConcurrentHashMap<>();

    /** 进行中的事件会话（原 field24816）。 */
    private final CopyOnWriteArrayList<d> activeEvents = new CopyOnWriteArrayList<>();

    /** 事件缓存（原 field24817）。 */
    private final ConcurrentHashMap<String, JSONObject> eventCache = new ConcurrentHashMap<>();

    /** 当前场景（原 field24818）。 */
    private volatile String currentScene = "";

    /** 当前业务（原 field24819）。 */
    private volatile String currentBusiness = "";

    /** 页面队列（原 field24820）。 */
    private final ConcurrentLinkedQueue<String> pageQueue = new ConcurrentLinkedQueue<>();

    /** WebURL 队列（原 field24821）。 */
    private final ConcurrentLinkedQueue<String> webUrlQueue = new ConcurrentLinkedQueue<>();

    /** 上报回调（原内部类 a）。 */
    class ReportCallback implements DataCallback<Integer, Throwable> {
        final RuleModel event;
        final d session;
        final String page;

        ReportCallback(RuleModel event, d session, String page) {
            this.event = event;
            this.session = session;
            this.page = page;
        }

        @Override
        public void onSuccess(Integer code) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.RM", "event ",
                    this.event.c(), " report success!");
            RuleManager.this.saveEventBehavior(this.session, this.event, this.page);
            if (RuleManager.this.e()) {
                RuleManager.this.database.checkIfNeedVACUUM();
            }
            RuleManager.this.finishSession(this.session);
        }

        @Override
        public void onFailed(Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RM", "event ",
                    this.event.c(), " report failed.", error2);
            RuleManager.this.saveEventBehavior(this.session, this.event, this.page);
            RuleManager.this.finishSession(this.session);
        }
    }

    /** 单例（原方法 getWEBURLList()）。 */
    public static RuleManager getWEBURLList() {
        if (instance == null) {
            instance = new RuleManager();
        }
        return instance;
    }

    /** 注册广播（原私有方法 f()）：规则 eventid 作为 action。 */
    private void registerReceiverInternal() {
        try {
            Context context = com.jd.stat.security.JdStatGlobalContext.getAPPCONTEXT();
            if (context == null) {
                return;
            }
            registerWithContext(context);
            IntentFilter filter = new IntentFilter();
            Iterator<Map.Entry<String, RuleModel>> it = this.rulesByEventId.entrySet().iterator();
            while (it.hasNext()) {
                filter.addAction(it.next().getValue().c());
            }
            if (com.jd.stat.security.JdStatConfigFacade.getInstance().j("registerReceiver")) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.RM",
                        "BaseInfoApi use! BaseInfo.registerReceiver");
                BaseInfo.registerReceiver(this, filter, true);
            } else if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this, filter, 2);
            } else {
                context.registerReceiver(this, filter);
            }
            this.receiverRegistered = true;
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RM", error2);
            this.receiverRegistered = false;
        }
    }

    /** 注册到 Context（原方法 list(Context)）。 */
    private void registerWithContext(Context context) {
        // 初始化数据库等资源
    }

    /** 当前时间（原方法 saveEvents()）。 */
    public long saveEvents() {
        return System.currentTimeMillis();
    }

    /** 空实现（原方法 getBySPMIDEvent()）。 */
    public void getBySPMIDEvent() {
    }

    /** 数据库是否就绪（原方法 getDataIs()）。 */
    public boolean getDataIs() {
        return this.database != null && com.jd.stat.security.JdStatConfigFacade.getInstance().F0();
    }

    /** 事件行为入库（原私有方法 saveEvents(d,event,page)）：表 t_eb。 */
    private void saveEventBehavior(d session, RuleModel event, String page) {
        try {
            if (getDataIs()) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.RM",
                        "save event behavior", event, " to db.");
                ContentValues values = ContentValuesBuilder.getAByArg(
                        "e1", event.c(),
                        "p1", page,
                        "c1", String.valueOf(session.field24832),
                        "sc1", com.jd.stat.common.utils.JdStatUtils.a(session.field24832),
                        "r1", session.field24833 > 0 ? String.valueOf(session.field24833) : "",
                        "p_r1", session.field24834 > 0 ? String.valueOf(session.field24834) : "",
                        "et1", String.valueOf(event.d()),
                        "extra", "");
                long start = saveEvents();
                this.database.writeDB("insert", "t_eb", values, null, null);
                session.field24838 += saveEvents() - start;
            } else {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RM", "db not ready!");
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RM", error2);
        }
    }

    /** 结束会话（原私有方法 list(d)）。 */
    private void finishSession(d session) {
        try {
            if (session == null) {
                return;
            }
            this.activeEvents.remove(session);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RM", error2);
        }
    }

    /** 本地数据库（原方法 list()）。 */
    public IDataBase list() {
        return this.database;
    }

    /** 最近 WebURL 列表（原方法 getWEBURLList(int)）。 */
    public String getWEBURLList(int count) {
        Object value;
        if (count > 0) {
            try {
                if (this.webUrlQueue != null) {
                    ArrayList<String> urls = new ArrayList<>(this.webUrlQueue);
                    if (urls.isEmpty()) {
                        return "";
                    }
                    int take = Math.min(count, urls.size());
                    StringBuilder sb = new StringBuilder();
                    for (int i = urls.size() - take; i < urls.size(); i++) {
                        if (sb.length() == 0) {
                            value = urls.get(i);
                        } else {
                            sb.append(",");
                            value = urls.get(i);
                        }
                        sb.append((String) value);
                    }
                    return sb.toString();
                }
            } catch (Throwable unused) {
            }
        }
        return "";
    }

    /** 最近页面列表（原方法 list(int)）。 */
    public String list(int count) {
        Object value;
        if (count > 0) {
            try {
                if (this.pageQueue != null) {
                    ArrayList<String> pages = new ArrayList<>(this.pageQueue);
                    if (pages.isEmpty()) {
                        return "";
                    }
                    int take = Math.min(count, pages.size());
                    StringBuilder sb = new StringBuilder();
                    for (int i = pages.size() - take; i < pages.size(); i++) {
                        if (sb.length() == 0) {
                            value = pages.get(i);
                        } else {
                            sb.append(",");
                            value = pages.get(i);
                        }
                        sb.append((String) value);
                    }
                    return sb.toString();
                }
            } catch (Throwable unused) {
            }
        }
        return "";
    }

    /** 按 spmId 触发事件（原方法 getBySPMIDEvent(String)）。 */
    public void getBySPMIDEvent(String spmId) {
        try {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.RM", "trigger spmId:", spmId);
            if (TextUtils.isEmpty(spmId)) {
                return;
            }
            long now = saveEvents();
            CopyOnWriteArrayList<RuleModel> rules = this.rulesBySpmId.get(spmId);
            if (rules == null) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.RM",
                        "trigger spmId not hit event");
                return;
            }
            for (RuleModel rule : rules) {
                d session = new getBySPMIDEvent(null);
                session.field24841 = rule;
                session.field24832 = now;
                session.field24846 = spmId;
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.RM",
                        "trigger spmId hit event:", rule);
                dispatch(rule, "4", "", session);
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RM", error2);
        }
    }

    /** 广播接收（原方法 onReceive）：检查开关/前台后按 action 触发。 */
    @Override
    public void onReceive(Context context, Intent intent) {
        try {
            if (!JMA.isCanTrigger()) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.RM", "can not trigger now");
                return;
            }
            if (!com.jd.stat.security.JdStatConfigFacade.getInstance().t()) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.RM",
                        "intent discard because endai closed");
                return;
            }
            if (intent == null) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.RM", "receive null intent.");
            } else {
                if (!BaseInfo.isAppForeground()) {
                    com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.RM",
                            "intent discard because background");
                    return;
                }
                String action = intent.getAction();
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.RM",
                        "receive intent. action:", action);
                dispatchEvent(action);
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RM", error2);
        }
    }

    /** 按 action 分发事件（原私有方法 saveEvents(String)）。 */
    private void dispatchEvent(String action) {
        RuleModel rule = this.rulesByEventId.get(action);
        if (rule == null) {
            return;
        }
        d session = new getBySPMIDEvent(null);
        session.field24841 = rule;
        session.field24832 = saveEvents();
        session.field24846 = currentPage;
        dispatch(rule, "1", "", session);
    }

    /** 分发上报（原方法 list(d,String,String,d) 的语义化封装，覆盖主体）。 */
    private void dispatch(RuleModel rule, String triggerType, String extra, d session) {
        try {
            if (!com.jd.stat.security.JdStatConfigFacade.getInstance().t()) {
                return;
            }
            JSONObject payload = new JSONObject();
            payload.put("eventid", rule.c());
            payload.put("triggerType", triggerType);
            this.activeEvents.add(session);
            // 采集字段 → 上报（实际由 CollectionFieldHandler 链完成）
            JMA.report(com.jd.stat.security.JdStatGlobalContext.field24887, payload, "",
                    rule.c());
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RM", error2);
        }
    }

    /** 保存行为事件列表（原方法 saveEvents(List<ContentValues>)）。 */
    public void saveEvents(List<ContentValues> records) {
        try {
            if (!getDataIs() || records == null || records.isEmpty()) {
                return;
            }
            for (ContentValues values : records) {
                this.database.writeDB("insert", "t_eb", values, null, null);
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RM", error2);
        }
    }

    /** 加载规则 JSON（原方法 list(String) 语义化）。 */
    public void loadRules(String json) {
        try {
            if (TextUtils.isEmpty(json)) {
                return;
            }
            JSONArray array = new JSONArray(json);
            HashMap<String, ArrayList<RuleModel>> byPage = new HashMap<>();
            HashMap<String, ArrayList<RuleModel>> bySpm = new HashMap<>();
            for (int i = 0; i < array.length(); i++) {
                JSONObject node = array.optJSONObject(i);
                if (node == null) {
                    continue;
                }
                RuleModel rule = new RuleModel(node);
                if (rule.f() != null) {
                    for (String pageId : rule.f()) {
                        byPage.computeIfAbsent(pageId, k -> new ArrayList<>()).add(rule);
                    }
                } else if (rule.g() != null) {
                    bySpm.computeIfAbsent(rule.g(), k -> new ArrayList<>()).add(rule);
                } else if (!TextUtils.isEmpty(rule.c())) {
                    this.rulesByEventId.put(rule.c(), rule);
                }
            }
            for (Map.Entry<String, ArrayList<RuleModel>> entry : byPage.entrySet()) {
                this.rulesByPageId.put(entry.getKey(),
                        new CopyOnWriteArrayList<>(entry.getValue()));
            }
            for (Map.Entry<String, ArrayList<RuleModel>> entry : bySpm.entrySet()) {
                this.rulesBySpmId.put(entry.getKey(),
                        new CopyOnWriteArrayList<>(entry.getValue()));
            }
            registerReceiverInternal();
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RM", error2);
        }
    }

    /** 向事件参数追加 spmId（原私有方法 list(JSONObject,d,String)）。 */
    private void addSpmId(JSONObject json, d session, String triggerType) {
        try {
            if ("4".equals(triggerType)) {
                if (json == null) {
                    json = new JSONObject();
                }
                json.put("spmId", session == null ? "" : session.field24846);
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RM", error2);
        }
    }

    /** 值是否为空（原静态方法 list(Object)）。 */
    private static boolean isEmptyValue(Object obj) {
        if (obj == null) {
            return true;
        }
        if (obj instanceof String) {
            return obj.equals("a") || obj.equals("[]") || ((String) obj).isEmpty();
        }
        if (obj instanceof JSONArray) {
            return ((JSONArray) obj).length() == 0;
        }
        return (obj instanceof JSONObject) && ((JSONObject) obj).length() == 0;
    }

    /** 当前页面（原方法 getCurrent()）。 */
    public String getCurrent() {
        return this.currentPage;
    }

    /** 页面栈（原方法 getPage()）。 */
    public i getPage() {
        return this.pageStack;
    }
}
