package com.jd.security.jdguard.scheduler;

import android.text.TextUtils;
import android.util.Pair;
import com.jd.taronative.utils.TNConstants;
import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import com.jd.security.jdguard.config.EventConfig;
import com.jd.security.jdguard.config.InvokeConfig;
import com.jd.security.jdguard.config.ScriptConfig;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * JDG 事件/脚本调度核心（原混淆类 {@code is.c}，实现 {@code ms.b}）。
 *
 * <p>这是 JDG「动态事件（dyn）」的执行引擎：
 * <ul>
 *   <li>维护事件（js.e）、脚本（js.g）、调用规则（js.f）三类配置；</li>
 *   <li>周期匹配规则并执行事件（{@link #O}），规则来自配置下发；</li>
 *   <li>外部事件通过 {@link #getEvent3(String, JSONObject)} / {@link #getEvent4(String, JSONObject)} 触发；</li>
 *   <li>脚本文件下载/校验（{@link #F}）与本地存储（ns.d）；</li>
 *   <li>与 JEN 客户端（{@link ns.JenReportClient}）联动上报错误/meltdown。</li>
 * </ul>
 *
 * <p>关键配置存储 key：
 * <pre>
 * event_config_event_    事件配置
 * event_config_script_   脚本配置
 * event_config_invoke_   调用规则
 * </pre>
 *
 * <p>可读化说明：原字段 field58078…field58085、内部类 b/c/d、方法 A~R、u/w/x/z 已语义化。
 * 复杂规则分支保留原结构并加注释（复杂分支完整实现）。

 * <p><b>版本说明</b>：本文件为第 71 号早期语义化版本（原类 is.c），
 * 最新/完整版见 {@code readable/is/DynamicConfigExecutor.java}（#401）。
 */
public class JdgEventScheduler extends ps.i implements ms.b {

    /** 事件列表（原 field58078）。 */
    final List<js.e> events;

    /** 脚本列表（原 field58079）。 */
    final List<js.g> scripts;

    /** 调用规则列表（原 field58080）。 */
    final List<js.f> invokes;

    /** JEN 客户端（原 field58081，ms.c）。 */
    ms.c jenClient;

    /** 数据存储（原 field58082，ns.d）。 */
    ns.d store;

    /** 调度中标记（原 field58083）。 */
    private final AtomicBoolean scheduling;

    /** 外部规则匹配器（原 field58084）。 */
    private volatile List<RuleMatcher> ruleMatchers;

    /** 重载中标记（原 field58085）。 */
    private AtomicBoolean reloading;

    /** 单例持有者（原内部类 is.c$c）。 */
    private static final class Holder {
        static final JdgEventScheduler INSTANCE = new JdgEventScheduler();
    }

    /** 外部规则匹配器（原内部类 is.c$d）。 */
    private static final class RuleMatcher {
        final String type;
        final List<String> pathPrefixes;
        final List<String> urlFragments;

        RuleMatcher(String type, List<String> pathPrefixes, List<String> urlFragments) {
            this.type = type;
            this.pathPrefixes = pathPrefixes;
            this.urlFragments = urlFragments;
        }

        boolean matches(String path, String url) {
            for (String prefix : this.pathPrefixes) {
                if (path.startsWith(prefix)) {
                    return true;
                }
            }
            for (String fragment : this.urlFragments) {
                if (url.contains(fragment)) {
                    return true;
                }
            }
            return false;
        }
    }

    private JdgEventScheduler() {
        super(5000L, 2, os.JdGuardManager.getEvent());
        this.events = new CopyOnWriteArrayList<>();
        this.scripts = new CopyOnWriteArrayList<>();
        this.invokes = new CopyOnWriteArrayList<>();
        this.scheduling = new AtomicBoolean(false);
        this.ruleMatchers = Collections.emptyList();
        this.reloading = new AtomicBoolean(false);
    }

    /** 单例（原方法 E）。 */
    public static JdgEventScheduler getInstance() {
        return Holder.INSTANCE;
    }

    /** 版本信息 JSON（原方法 G）。 */
    private JSONObject getVersionJSON() {
        JSONObject json = new JSONObject();
        try {
            json.putOpt("cver", String.valueOf(this.store.f(ks.b.t().l(), 0)));
            json.putOpt("ever", String.valueOf(this.store.f("event_config_event_", 0)));
            json.putOpt("pver", String.valueOf(this.store.f("event_config_script_", 0)));
        } catch (Throwable unused) {
        }
        return json;
    }

    /** 记录错误事件（原方法 H）。 */
    private void getEvent(js.e event, js.g script, int code, String msg, String detail, String extra) {
        js.d error = new js.d();
        error.field60950 = js.d.a.ERROR;
        error.field60951 = code;
        error.field60953 = msg;
        error.field60952 = detail;
        error.field60954 = extra;
        error.field60949 = System.currentTimeMillis();
        ms.c client = this.jenClient;
        if (client != null) {
            client.d(error);
        }
        event.field60976.addAndGet(1);
    }

    /** 停止调用规则（原方法 I）。 */
    private void stop(js.f invoke) {
        if (invoke.field60983.compareAndSet(true, false)) {
            DynamicConfigScheduler.getInstance().perform3();
            this.store.B(invoke);
        }
    }

    /** 启动调用规则（原方法 J）。 */
    private void start(js.f invoke) {
        ms.c client;
        if (!invoke.field60983.compareAndSet(false, true) || invoke.field60980
                || (client = this.jenClient) == null) {
            return;
        }
        client.g(invoke, new InvokeCallback(invoke));
    }

    /** 调用规则回调（原内部类 is.c$a）。 */
    class InvokeCallback implements vs.JdgReportNetty.ReportCallback {
        final js.f invoke;

        InvokeCallback(js.f invoke) {
            this.invoke = invoke;
        }

        @Override
        public void onSuccess(JSONObject json) {
            if (this.invoke.field60983.compareAndSet(true, false)) {
                JdgEventScheduler.this.store.B(this.invoke);
            }
        }

        @Override
        public void onFailed(String message) {
        }

        @Override
        public void getAByInt(int code, JSONObject json) {
        }
    }

    /** 保存脚本（原方法 K）。 */
    private void saveScript(js.g script) {
        if (script != null) {
            ((ls.g) ks.d.s().i(ls.g.class)).d(script, false);
        }
    }

    /** 从存储加载列表（原方法 L）。 */
    private <T> void putLoadList(String key, List<T> target) {
        List<js.a> loaded = this.store.n(key);
        if (loaded == null || loaded.isEmpty() || target == null) {
            return;
        }
        synchronized (target) {
            try {
                if (!target.isEmpty()) {
                    target.clear();
                }
                target.addAll((List) loaded);
            } catch (Throwable error2) {
                throw error2;
            }
        }
    }

    /** 构建外部规则匹配器（原方法 M）。 */
    private void performByList(List<js.e> events) {
        try {
            ArrayList<RuleMatcher> matchers = new ArrayList<>();
            for (js.e event : events) {
                if (event != null && js.a.d.EXTERNAL == event.field60961
                        && !TextUtils.isEmpty(event.field60958)
                        && (!event.field60967.isEmpty() || !event.field60968.isEmpty())) {
                    ArrayList<String> prefixes = new ArrayList<>(event.field60967.size());
                    Iterator<String> it = event.field60967.iterator();
                    while (it.hasNext()) {
                        prefixes.add(it.next().toLowerCase(Locale.ROOT));
                    }
                    ArrayList<String> fragments = new ArrayList<>(event.field60968.size());
                    Iterator<String> it2 = event.field60968.iterator();
                    while (it2.hasNext()) {
                        fragments.add(it2.next().toLowerCase(Locale.ROOT));
                    }
                    matchers.add(new RuleMatcher(event.field60958, prefixes, fragments));
                }
            }
            this.ruleMatchers = matchers.isEmpty()
                    ? Collections.emptyList() : Collections.unmodifiableList(matchers);
        } catch (Throwable unused) {
        }
    }

    /** 重载全部配置（原方法 N）。 */
    public void getAllConfigs() {
        if (this.reloading.compareAndSet(false, true)) {
            try {
                getH();
                putLoadList("event_config_script_", this.scripts);
                putLoadList("event_config_invoke_", this.invokes);
            } finally {
                this.reloading.set(false);
            }
        }
    }

    /**
     * 调度单个事件（原方法 O）：
     * 先尝试匹配调用规则（js.f），命中则执行规则脚本；否则按事件类型
     * （SCHEDULED / EXTERNAL / ONCE）走不同分支，最终执行事件（y）。
     */
    private String getEvent2(js.e event, List<js.f> invokes, js.a.d triggerType, boolean force) {
        String result = null;
        if (event == null) {
            return null;
        }
        boolean runEvent = false;
        if (invokes != null && !invokes.isEmpty()) {
            for (js.f invoke : invokes) {
                if (invoke == null) {
                    continue;
                }
                long start = invoke.field60977;
                long end = invoke.field60978;
                long now = System.currentTimeMillis();
                if (invoke.field60940 == -1 && invoke.field60983.get()) {
                    return null;
                }
                if (start <= now && now <= end && invoke.field60982.compareAndSet(false, true)) {
                    this.store.B(invoke);
                    try {
                        event.field60970 = new JSONObject(invoke.field60979);
                    } catch (Throwable unused) {
                    }
                    event.field60971 = System.currentTimeMillis();
                    this.store.A(event);
                    getEvent5(event, true);
                    this.store.A(event);
                    return null;
                }
            }
        }
        js.a.d eventType = event.field60961;
        if (js.a.d.SCHEDULED != eventType) {
            if (js.a.d.EXTERNAL == eventType && triggerType == js.a.d.EXTERNAL) {
                event.field60971 = System.currentTimeMillis();
                this.store.A(event);
                if (event.field60960 && force) {
                    runEvent = true;
                }
                result = getEvent5(event, runEvent);
            } else if (js.a.d.ONCE == eventType && triggerType == js.a.d.SCHEDULED
                    && System.currentTimeMillis() >= event.field60975
                    && event.field60974.compareAndSet(false, true)) {
                event.field60971 = System.currentTimeMillis();
                this.store.A(event);
                getEvent5(event, event.field60960);
            }
            this.store.A(event);
        } else if (System.currentTimeMillis() - event.field60971 > event.field60962
                && event.field60976.get() < 3) {
            event.field60971 = System.currentTimeMillis();
            this.store.A(event);
            if (event.field60960 && System.currentTimeMillis() - event.field60972 > ((long) os.JdGuardManager.report()) * 1000) {
                runEvent = true;
            }
            getEvent5(event, runEvent);
            this.store.A(event);
        }
        return result;
    }

    /** 周期调度（原方法 u）。 */
    private void perform() {
        if (this.scheduling.compareAndSet(false, true)) {
            try {
                if (!this.events.isEmpty()) {
                    for (js.e event : this.events) {
                        getEvent2(event, getListByJs(event, false), js.a.d.SCHEDULED, true);
                    }
                }
            } catch (Throwable unused) {
            }
            s(System.currentTimeMillis());
            this.scheduling.set(false);
        }
    }

    /** 构建脚本 payload（原方法 w）。 */
    private JSONObject getScriptPAYLOAD(Map<js.g, Pair<Integer, String>> scripts) {
        JSONObject json = new JSONObject();
        JSONObject index = new JSONObject();
        try {
            for (js.g script : scripts.keySet()) {
                String content = scripts.get(script).second;
                if (!TextUtils.isEmpty(content)) {
                    String key = String.format("script_%s", script.field60985);
                    json.putOpt(key, content);
                    index.putOpt(key, script.field60940 + "§§" + script.field60984);
                }
            }
            if (index.length() > 0) {
                json.putOpt("index", index);
            }
            json.putOpt("gver", getVersionJSON());
        } catch (Throwable unused) {
        }
        return json;
    }

    /** 校验脚本文件 SHA-256（原方法 x）。 */
    private boolean getScriptFileSHA256(js.g script) {
        if (script == null || !script.field60989.get() || TextUtils.isEmpty(script.field60988)) {
            return false;
        }
        String sha = bt.CodecUtils.sha256FileHex(
                new File(ns.d.i().q() + "/" + script.field60988.substring(0, 16)).getAbsolutePath());
        return sha != null && sha.compareToIgnoreCase(script.field60988) == 0;
    }

    /** native 脚本求值（原方法 z）。 */
    private Object[] getNATIVEScript(byte[] data, JSONObject params) {
        return ns.e.d().b(data, params);
    }

    /**
     * 触发外部事件并返回结果码（原方法 A）：
     * 找到 type 匹配的 EXTERNAL 事件，参数变化或未在冷却期则调度。
     */
    public int getEvent3(String type, JSONObject params) {
        try {
            js.e target = null;
            for (js.e event : this.events) {
                if (event.field60961 == js.a.d.EXTERNAL && event.field60958.equals(type)) {
                    target = event;
                }
            }
            if (target == null) {
                return js.a.c.INVALID.getVal();
            }
            JSONObject oldParams = target.field60970;
            boolean changed = false;
            if ((oldParams != null || params != null)
                    && (oldParams == null || params == null
                    || !params.toString().equals(oldParams.toString()))) {
                changed = true;
            }
            synchronized (target) {
                if (changed) {
                    target.field60970 = params;
                }
                if (target.field60962 > 0
                        && System.currentTimeMillis() - target.field60971 < target.field60962 && !changed) {
                    return target.field60969.getVal();
                }
                getEvent2(target, getListByJs(target, true), js.a.d.EXTERNAL, true);
                return target.field60969.getVal();
            }
        } catch (Throwable unused) {
            return js.a.c.INVALID.getVal();
        }
    }

    /** 触发外部事件并返回结果字符串（原方法 B）。 */
    public String getEvent4(String type, JSONObject params) {
        try {
            js.e target = null;
            for (js.e event : this.events) {
                if (event.field60961 == js.a.d.EXTERNAL && event.field60958.equals(type)) {
                    target = event;
                }
            }
            if (target == null) {
                return TNConstants.EMPTY_JSON_STR;
            }
            JSONObject oldParams = target.field60970;
            boolean changed = !(oldParams == null && params == null)
                    && (oldParams == null || params == null
                    || !params.toString().equals(oldParams.toString()));
            synchronized (target) {
                if (changed) {
                    target.field60970 = params;
                }
                if (target.field60962 > 0
                        && System.currentTimeMillis() - target.field60971 < target.field60962 && !changed) {
                    return TNConstants.EMPTY_JSON_STR;
                }
                String result = getEvent2(target, getListByJs(target, true), js.a.d.EXTERNAL, false);
                return (result != null && !result.isEmpty()) ? result : TNConstants.EMPTY_JSON_STR;
            }
        } catch (Throwable unused) {
            return "JEPE";
        }
    }

    /** 按请求 URI 匹配外部规则（原方法 C）。 */
    public void getByURI(URI uri) {
        if (uri == null) {
            return;
        }
        try {
            List<RuleMatcher> matchers = this.ruleMatchers;
            if (matchers.isEmpty() || os.JdGuardManager.floatValue0() || os.JdGuardManager.switchState()) {
                return;
            }
            ScheduledExecutorService scheduler = os.JdGuardManager.getScheduledExecutorService();
            if (scheduler == null) {
                return;
            }
            scheduler.execute(new MatchTask(uri.getPath() == null ? "" : uri.getPath(), uri, matchers));
        } catch (Throwable unused) {
        }
    }

    /** URI 匹配任务（原内部类 is.c$b）。 */
    class MatchTask implements Runnable {
        final String path;
        final URI uri;
        final List<RuleMatcher> matchers;

        MatchTask(String path, URI uri, List<RuleMatcher> matchers) {
            this.path = path;
            this.uri = uri;
            this.matchers = matchers;
        }

        @Override
        public void run() {
            String lowerPath = this.path.toLowerCase(Locale.ROOT);
            String lowerUrl = this.uri.toString().toLowerCase(Locale.ROOT);
            for (RuleMatcher matcher : this.matchers) {
                try {
                    if (matcher.matches(lowerPath, lowerUrl)) {
                        JdgEventScheduler.this.A(matcher.type, null);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    /** 过滤调用规则（原方法 D）。 */
    private List<js.f> getListByJs(js.e event, boolean force) {
        if (event == null) {
            return null;
        }
        ArrayList<js.f> active = new ArrayList<>();
        ArrayList<js.f> otherType = new ArrayList<>();
        if (!this.invokes.isEmpty()) {
            for (js.f invoke : this.invokes) {
                if (invoke.field60940 == event.field60940 && !otherType.contains(invoke)) {
                    otherType.add(invoke);
                }
                if (invoke.field60940 != -1 || invoke.field60977 > System.currentTimeMillis()
                        || System.currentTimeMillis() > invoke.field60978) {
                    if (invoke.field60940 == -1) {
                        stop(invoke);
                    }
                } else if (!active.contains(invoke)) {
                    active.add(invoke);
                    start(invoke);
                }
            }
        }
        return (!force && active.isEmpty()) ? otherType : active;
    }

    /** 事件脚本文件（原方法 F）。 */
    public HashMap<js.g, File> getEventScriptFile(js.e event) {
        LinkedHashMap<js.g, File> files = new LinkedHashMap<>();
        boolean needRefresh = false;
        if (event != null && !event.field60964.isEmpty()) {
            for (Integer scriptId : event.field60964) {
                for (js.g script : this.scripts) {
                    if (!getScriptFileSHA256(script)) {
                        needRefresh = true;
                        saveScript(script);
                    }
                    if (script != null && script.field60940 == scriptId.intValue()) {
                        File file = this.store.p(script);
                        if (file != null) {
                            files.put(script, file);
                        }
                    }
                }
            }
            if (files.size() != event.field60964.size()) {
                needRefresh = true;
            }
        }
        if (needRefresh) {
            files.clear();
            DynamicConfigScheduler.getInstance().perform3();
        }
        return files;
    }

    /** 绑定 JEN 客户端（原方法 P）。 */
    public JdgEventScheduler getJEN(ms.c client) {
        if (client != null) {
            this.jenClient = client;
        }
        return this;
    }

    /** 绑定数据存储（原方法 Q）。 */
    public JdgEventScheduler getDataPut(ns.d store) {
        if (store != null) {
            this.store = store;
            store.a(this);
        }
        return this;
    }

    @Override
    public void getB() {
        putLoadList("event_config_invoke_", this.invokes);
    }

    @Override
    public void getH() {
        CopyOnWriteArrayList<js.e> loaded = new CopyOnWriteArrayList<>();
        putLoadList("event_config_event_", loaded);
        synchronized (this.events) {
            try {
                List<js.e> current = this.events;
                HashMap<String, js.e> old = new HashMap<>();
                for (js.e event : current) {
                    old.put(event.field60940 + "_" + event.field60956, event);
                }
                ArrayList<js.e> merged = new ArrayList<>();
                for (js.e event : loaded) {
                    js.e oldEvent = old.get(event.field60940 + "_" + event.field60956);
                    if (oldEvent != null) {
                        event.field60976.set(oldEvent.field60976.get());
                        if (oldEvent.field60971 > event.field60971) {
                            event.field60971 = oldEvent.field60971;
                        }
                        if (oldEvent.field60972 > event.field60972) {
                            event.field60972 = oldEvent.field60972;
                        }
                    }
                    merged.add(event);
                }
                current.clear();
                current.addAll(merged);
                performByList(merged);
            } catch (Throwable error2) {
                throw error2;
            }
        }
    }

    @Override
    protected boolean getL() {
        return os.JdGuardManager.floatValue0() || os.JdGuardManager.switchState();
    }

    @Override
    protected void getM() {
        perform();
    }

    @Override
    protected String getO() {
        return "ec_last_update_time_stamp";
    }

    @Override
    public void getPByScheduledExecutorService(java.util.concurrent.ScheduledExecutorService scheduler) {
        super.p(scheduler);
        scheduler.scheduleWithFixedDelay(new Runnable() {
            @Override
            public void run() {
                JdgEventScheduler.this.N();
            }
        }, 0L, 1000L, TimeUnit.MILLISECONDS);
    }

    @Override
    protected long getTByLong(long defaultValue) {
        int period = os.JdGuardManager.getEvent();
        return period <= 1 ? defaultValue : ((long) (period - 1)) * 1000;
    }

    /**
     * 执行事件（原方法 y）：
     * 1) getEventScriptFile(event) 取脚本文件；
     * 2) 逐个读取脚本字节 → native 求值 getNATIVEScript(bytes, params)；
     * 3) 结果码 0 记录脚本返回；[err]/版本不匹配/VM 错误 → getEvent() 上报；
     * 4) ONCE 事件执行后清理脚本文件与列表。
     */
    public String getEvent5(js.e event, boolean force) {
        HashMap<js.g, File> scriptFiles = getEventScriptFile(event);
        if (scriptFiles == null || scriptFiles.isEmpty()) {
            if (event.field60961 != js.a.d.ONCE) {
                return null;
            }
            event.field60974.set(false);
            this.store.A(event);
            return null;
        }
        ConcurrentHashMap<js.g, Pair<Integer, String>> results = new ConcurrentHashMap<>();
        Set<js.g> scriptSet = scriptFiles.keySet();
        for (js.g script : scriptSet) {
            File file = scriptFiles.get(script);
            int code;
            String detail;
            String errorKey;
            String detailMsg;
            if (file == null || !file.exists() || !file.canRead() || file.length() <= 0) {
                code = -1111;
                errorKey = "EventCenter.execute.file.exist";
                detail = "file not exist || cannot read || length <=0";
                detailMsg = null;
            } else {
                byte[] opcode = bt.CodecUtils.readFileBytes(file);
                if (opcode == null) {
                    code = -1113;
                    errorKey = "EventCenter.execute.opcode.null";
                    detail = "opcode is null";
                    detailMsg = null;
                } else {
                    Object[] evalResult = getNATIVEScript(opcode, event.field60970);
                    if (evalResult == null) {
                        code = -1112;
                        errorKey = "EventCenter.execute.null";
                        detail = "excute return nullptr";
                        detailMsg = null;
                    } else {
                        code = ((Integer) evalResult[0]).intValue();
                        if (code == 0) {
                            String scriptResult = (String) evalResult[1];
                            if (!TextUtils.isEmpty(scriptResult) && scriptResult.contains("[err]")) {
                                JSONObject extra = new JSONObject();
                                try {
                                    extra.put("eventName", event.field60958);
                                    extra.put("scriptName", script.field60985);
                                    extra.put("scriptId", script.field60940);
                                    extra.put("scriptVersion", script.field60984);
                                    extra.put("scriptResult", scriptResult);
                                    getEvent(event, script, -114, "EventCenter.execute.scprit.err",
                                            "script error", extra.toString());
                                } catch (JSONException error3) {
                                    throw new RuntimeException(error3);
                                }
                            }
                            results.put(script, new Pair((Integer) evalResult[0], scriptResult));
                            continue;
                        } else if (code == -1803) {
                            JSONObject extra = new JSONObject();
                            try {
                                extra.put("msg", evalResult[1]);
                                extra.put("eventName", event.field60958);
                                extra.put("scriptName", script.field60985);
                                extra.put("scriptId", script.field60940);
                                extra.put("scriptVersion", script.field60984);
                                errorKey = "EventCenter.execute version err";
                                detail = "opcode version not match";
                                detailMsg = extra.toString();
                            } catch (JSONException error3) {
                                throw new RuntimeException(error3);
                            }
                        } else {
                            JSONObject extra = new JSONObject();
                            try {
                                extra.put("eventName", event.field60958);
                                extra.put("scriptName", script.field60985);
                                extra.put("scriptId", script.field60940);
                                extra.put("scriptVersion", script.field60984);
                                errorKey = "EventCenter.execute.vmerr";
                                detail = "vm execute error";
                                detailMsg = extra.toString();
                            } catch (JSONException error3) {
                                throw new RuntimeException(error3);
                            }
                        }
                    }
                }
            }
            getEvent(event, script, code, errorKey, detail, detailMsg);
        }
        if (event.field60961 == js.a.d.ONCE) {
            for (js.g script : scriptSet) {
                this.store.s("event_config_script_", script.field60940);
                File floatValue = scriptFiles.get(script);
                if (floatValue != null) {
                    floatValue.delete();
                }
                for (js.g existing : this.scripts) {
                    if (existing.field60940 == script.field60940) {
                        this.scripts.remove(existing);
                        break;
                    }
                }
            }
        }
        return getScriptPAYLOAD(results).toString();
    }
}
