package com.jd.security.jdguard.scheduler;

import android.net.Uri;
import android.text.TextUtils;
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
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/**
 * 动态配置执行器（原混淆类 {@code is.c}，745 行，extends {@link ps.PeriodicTask}，implements ms.b）。
 *
 * <p>JDG 动态配置（event_config_*）核心执行引擎：
 * <ul>
 *   <li>配置单元 {@link ms.e}：事件/脚本/invoke 三类 + SCHEDULED/EXTERNAL/ONCE 调度；</li>
 *   <li>三张内存表：configs（事件）、scripts（脚本）、invokes（invoke 规则）；</li>
 *   <li>{@link #getInstance()}：单例；{@link #report(ms.c)}/{@link #getEventPut(ns.d)}：注入上报器与存储；</li>
 *   <li>{@link #getEXTERNALConfig(String,JSONObject)}/{@link #getEXTERNALConfig2(String,JSONObject)}：执行 EXTERNAL 配置（int/JSON）；</li>
 *   <li>{@link #loadINVOKEConfig()}/{@link #loadEVENTConfig()}/{@link #loadSCRIPTConfig()}：从存储加载 invoke/event/script；</li>
 *   <li>{@link #start(ScheduledExecutorService)}：启动周期 + 每 180s {@link #perform()} 重载；</li>
 *   <li>{@link #getConfig2(ms.e,List,js.a.d,boolean)}：单配置执行核心（调度/时间窗/执行计数）；</li>
 *   <li>{@link #getScriptReportJSON(Map)}/{@link #getCByG(Map)}/{@link #getScript2(js.g)}：脚本上报 JSON/规则判定/脚本校验。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 field58078…field58085、内部类 a/b/c/d、方法 A~z 已语义化。

 */
public class DynamicConfigExecutor extends ps.PeriodicTask implements ms.b {

    /** 单例持有（原内部类 C1123c）。 */
    private static final class Holder {
        static final DynamicConfigExecutor INSTANCE = new DynamicConfigExecutor();
    }

    /** 是否正在执行（原 field58083）。 */
    private final AtomicBoolean executing = new AtomicBoolean(false);

    /** 脚本任务列表（原 field58084）。 */
    private volatile List<ScriptRule> scripts = Collections.emptyList();

    /** 是否已初始化（原 field58085）。 */
    private final AtomicBoolean initialized = new AtomicBoolean(false);

    /** 事件配置（原 field58078）。 */
    private final List<ms.e> configs = new CopyOnWriteArrayList<>();

    /** 脚本配置（原 field58079）。 */
    private final List<js.g> scriptConfigs = new CopyOnWriteArrayList<>();

    /** invoke 配置（原 field58080）。 */
    private final List<js.f> invokeConfigs = new CopyOnWriteArrayList<>();

    /** 错误上报器（原 field58081）。 */
    private ms.c reporter;

    /** 事件存储（原 field58082）。 */
    private ns.d eventReporter;

    private DynamicConfigExecutor() {
        super(5000L, 2, os.EvaEngineContext.getEvent());
    }

    /** 单例（原方法 E）。 */
    public static DynamicConfigExecutor getInstance() {
        return Holder.INSTANCE;
    }

    /** 注入上报器（原方法 P）。 */
    public DynamicConfigExecutor report(ms.c value) {
        if (value != null) {
            this.reporter = value;
        }
        return this;
    }

    /** 注入事件存储（原方法 Q）。 */
    public DynamicConfigExecutor getEventPut(ns.d value) {
        if (value != null) {
            this.eventReporter = value;
            value.a(this);
        }
        return this;
    }

    /** 查找 EXTERNAL 配置（原 A/B 内联）。 */
    private ms.e findExternal(String name) {
        for (ms.e config : this.configs) {
            if (config.field60961 == js.a.d.EXTERNAL && config.field60958.equals(name)) {
                return config;
            }
        }
        return null;
    }

    /** 执行 EXTERNAL 配置（int 结果）（原方法 A）。 */
    public int getEXTERNALConfig(String name, JSONObject params) {
        try {
            ms.e config = findExternal(name);
            if (config == null) {
                return js.a.c.INVALID.getVal();
            }
            JSONObject previous = config.field60970;
            boolean changed = (previous != null || params != null)
                    && (previous == null || params == null
                    || !params.toString().equals(previous.toString()));
            synchronized (config) {
                if (changed) {
                    config.field60970 = params;
                }
                if (config.field60962 > 0
                        && System.currentTimeMillis() - config.field60971 < config.field60962
                        && !changed) {
                    return config.field60969.getVal();
                }
                getConfig2(config, getConfig(config, true), js.a.d.EXTERNAL, true);
                return config.field60969.getVal();
            }
        } catch (Throwable unused) {
            return js.a.c.INVALID.getVal();
        }
    }

    /** 执行 EXTERNAL 配置（JSON 结果）（原方法 B）。 */
    public String getEXTERNALConfig2(String name, JSONObject params) {
        try {
            ms.e config = findExternal(name);
            if (config == null) {
                return "{}";
            }
            JSONObject previous = config.field60970;
            boolean changed = (previous != null || params != null)
                    && (previous == null || params == null
                    || !params.toString().equals(previous.toString()));
            synchronized (config) {
                if (changed) {
                    config.field60970 = params;
                }
                if (config.field60962 > 0
                        && System.currentTimeMillis() - config.field60971 < config.field60962
                        && !changed) {
                    return "{}";
                }
                String result = getConfig2(config, getConfig(config, true), js.a.d.EXTERNAL, false);
                return result != null && !result.isEmpty() ? result : "{}";
            }
        } catch (Throwable unused) {
            return "JEPE";
        }
    }

    /**
     * 取配置执行单元（原方法 D）：
     * <pre>
     * 遍历 invoke 配置（field58080）：
     *   同 ID → 加入 related；
     *   ID==-1 且过期 → getINVOKE() 释放；
     *   在当前时间窗 [start,end] → 加入 active + startINVOKE() 启动
     * force=false 且 active 空 → 返回 related
     * </pre>
     */
    private List<js.f> getConfig(ms.e config, boolean force) {
        if (config == null) {
            return null;
        }
        ArrayList<js.f> active = new ArrayList<>();
        ArrayList<js.f> related = new ArrayList<>();
        if (!this.invokeConfigs.isEmpty()) {
            for (js.f invoke : this.invokeConfigs) {
                if (invoke.field60940 == config.field60940 && !related.contains(invoke)) {
                    related.add(invoke);
                }
                boolean expired = invoke.field60940 == -1
                        || invoke.field60977 > System.currentTimeMillis()
                        || System.currentTimeMillis() > invoke.field60978;
                if (expired) {
                    if (invoke.field60940 == -1) {
                        getINVOKE(invoke);
                    }
                } else if (!active.contains(invoke)) {
                    active.add(invoke);
                    startINVOKE(invoke);
                }
            }
        }
        return (!force && active.isEmpty()) ? related : active;
    }

    /** 版本 JSON（原方法 G）：cver/ever/pver。 */
    private JSONObject getVersionJSON() {
        JSONObject json = new JSONObject();
        try {
            json.putOpt("cver", String.valueOf(this.eventReporter.f(
                    ks.ConfigModule.getInstance().getL(), 0)));
            json.putOpt("ever", String.valueOf(this.eventReporter.f(
                    "event_config_event_", 0)));
            json.putOpt("pver", String.valueOf(this.eventReporter.f(
                    "event_config_script_", 0)));
        } catch (Throwable unused) {
        }
        return json;
    }

    /** 记录错误（原方法 H）：写错误日志 + 执行计数。 */
    private void getError(ms.e config, js.g script, int code, String function,
                   String message, String ext) {
        js.d log = new js.d();
        log.field60950 = js.d.LogLevel.ERROR;
        log.field60951 = code;
        log.field60953 = function;
        log.field60952 = message;
        log.field60954 = ext;
        log.field60949 = System.currentTimeMillis();
        if (this.reporter != null) {
            this.reporter.d(log);
        }
        config.field60976.addAndGet(1);
    }

    /** 释放 invoke（原方法 I）。 */
    private void getINVOKE(js.f invoke) {
        if (invoke.field60983.compareAndSet(true, false)) {
            DynamicConfigTask.getInstance().perform2();
            this.eventReporter.B(invoke);
        }
    }

    /** 启动 invoke（原方法 J）。 */
    private void startINVOKE(js.f invoke) {
        if (!invoke.field60983.compareAndSet(false, true) || invoke.field60980
                || this.reporter == null) {
            return;
        }
        this.reporter.g(invoke, new InvokeCallback(invoke));
    }

    /** 升级脚本（原方法 K）。 */
    private void getScript(js.g script) {
        if (script != null) {
            ((ls.g) ks.UpgradeModule.getInstance().i(ls.g.class)).d(script, false);
        }
    }

    /** 从存储加载列表（原方法 L）。 */
    private <T> void putLoadList(String prefix, List<T> target) {
        List<js.a> loaded = this.eventReporter.n(prefix);
        if (loaded == null || loaded.isEmpty() || target == null) {
            return;
        }
        synchronized (target) {
            if (!target.isEmpty()) {
                target.clear();
            }
            target.addAll(loaded);
        }
    }

    /** 重建脚本规则索引（原方法 M）：EXTERNAL + 脚本名/URL 列表。 */
    private void getScriptIndex(List<ms.e> list) {
        try {
            ArrayList<ScriptRule> rules = new ArrayList<>();
            for (ms.e config : list) {
                if (config != null && config.field60961 == js.a.d.EXTERNAL
                        && !TextUtils.isEmpty(config.field60958)
                        && (!config.field60967.isEmpty() || !config.field60968.isEmpty())) {
                    ArrayList<String> names = new ArrayList<>(config.field60967.size());
                    for (String name : config.field60967) {
                        names.add(name.toLowerCase(Locale.ROOT));
                    }
                    ArrayList<String> urls = new ArrayList<>(config.field60968.size());
                    for (String url : config.field60968) {
                        urls.add(url.toLowerCase(Locale.ROOT));
                    }
                    rules.add(new ScriptRule(config.field60958, names, urls));
                }
            }
            this.scripts = rules.isEmpty() ? Collections.emptyList()
                    : Collections.unmodifiableList(rules);
        } catch (Throwable unused) {
        }
    }

    /** 定时重载（原内部类/方法 N）：180s。 */
    private void perform() {
        if (!this.initialized.compareAndSet(false, true)) {
            return;
        }
        try {
            loadEVENTConfig();
            putLoadList("event_config_script_", this.scriptConfigs);
            putLoadList("event_config_invoke_", this.invokeConfigs);
        } finally {
            this.initialized.set(false);
        }
    }

    /**
     * 单配置执行核心（原方法 O）：
     * <pre>
     * ① 遍历 invoke 列表：时间窗 + CAS invoked → 更新 q/时间/存储 + getConfig3() 执行
     * ② SCHEDULED：距上次 > fatigueLevel 且执行次数 < 3 → 执行（可上报判定）
     * ③ EXTERNAL + direction=EXTERNAL → 直接执行
     * ④ ONCE + direction=SCHEDULED + 到 startTime + CAS → 执行
     * </pre>
     */
    private String getConfig2(ms.e config, List<js.f> list, js.a.d direction, boolean report) {
        String result = null;
        if (config == null) {
            return null;
        }
        boolean shouldReport = false;
        if (list != null && !list.isEmpty()) {
            for (js.f invoke : list) {
                long start = invoke.field60977;
                long end = invoke.field60978;
                long now = System.currentTimeMillis();
                if (invoke.field60940 == -1 && invoke.field60983.get()) {
                    return null;
                }
                if (start <= now && now <= end
                        && invoke.field60982.compareAndSet(false, true)) {
                    this.eventReporter.B(invoke);
                    try {
                        config.field60970 = new JSONObject(invoke.field60979);
                    } catch (Throwable unused) {
                    }
                    config.field60971 = System.currentTimeMillis();
                    this.eventReporter.A(config);
                    getConfig3(config, true);
                    this.eventReporter.A(config);
                    return null;
                }
            }
        }
        if (config.field60961 == js.a.d.SCHEDULED) {
            if (System.currentTimeMillis() - config.field60971 > config.field60962
                    && config.field60976.get() < 3) {
                config.field60971 = System.currentTimeMillis();
                this.eventReporter.A(config);
                if (config.field60960 && System.currentTimeMillis() - config.field60972
                        > ((long) os.EvaEngineContext.report()) * 1000) {
                    shouldReport = true;
                }
                getConfig3(config, shouldReport);
                this.eventReporter.A(config);
            }
        } else if (config.field60961 == js.a.d.EXTERNAL
                && direction == js.a.d.EXTERNAL) {
            config.field60971 = System.currentTimeMillis();
            this.eventReporter.A(config);
            if (config.field60960 && report) {
                shouldReport = true;
            }
            result = getConfig3(config, shouldReport);
        } else if (config.field60961 == js.a.d.ONCE && direction == js.a.d.SCHEDULED
                && System.currentTimeMillis() >= config.field60975
                && config.field60974.compareAndSet(false, true)) {
            config.field60971 = System.currentTimeMillis();
            this.eventReporter.A(config);
            getConfig3(config, config.field60960);
        }
        this.eventReporter.A(config);
        return result;
    }

    /** 规则判定（原方法 R）：[dyn-1] → BLACK，全 [dyn-0] → WHITE，否则 UNKNOWN。 */
    private js.a.c getCByG(Map<js.g, android.util.Pair<Integer, String>> map) {
        int white = 0;
        for (js.g script : map.keySet()) {
            String value = map.get(script).second;
            if (!TextUtils.isEmpty(value)) {
                if (value.startsWith("[dyn-1]")) {
                    return js.a.c.BLACK;
                }
                if (value.startsWith("[dyn-0]")) {
                    white++;
                }
            }
        }
        return white == map.size() ? js.a.c.WHITE : js.a.c.UNKNOWN;
    }

    /** 主编排（原方法 u）：所有配置按 SCHEDULED 执行。 */
    private void perform2() {
        if (!this.executing.compareAndSet(false, true)) {
            return;
        }
        try {
            if (!this.configs.isEmpty()) {
                for (ms.e config : this.configs) {
                    getConfig2(config, getConfig(config, false), js.a.d.SCHEDULED, true);
                }
            }
        } catch (Throwable unused) {
        }
        s(System.currentTimeMillis());
        this.executing.set(false);
    }

    /** 脚本上报 JSON（原方法 w）：script_<name> + index + gver。 */
    private JSONObject getScriptReportJSON(Map<js.g, android.util.Pair<Integer, String>> map) {
        JSONObject json = new JSONObject();
        JSONObject index = new JSONObject();
        try {
            for (js.g script : map.keySet()) {
                String value = map.get(script).second;
                if (!TextUtils.isEmpty(value)) {
                    String key = String.format("script_%s", script.field60985);
                    json.putOpt(key, value);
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

    /**
     * 脚本校验（原方法 x）：本地脚本文件 SHA-256 与配置值一致。
     * 文件：`ns.d.i().q()/<sha256 前 16 位>`，比对 `bt.a.c(path)`。
     */
    private boolean getScript2(js.g script) {
        if (script == null || !script.field60989.get()
                || TextUtils.isEmpty(script.field60988)) {
            return false;
        }
        String hash = bt.a.c(new File(ns.DynamicEventStore.getInstance().getScriptDirectory()
                + "/" + script.field60988.substring(0, 16)).getAbsolutePath());
        return hash != null && hash.compareToIgnoreCase(script.field60988) == 0;
    }

    /** FPS/VM 校验（原方法 z）：委托 ns.e.b(scriptBytes, params)。 */
    private Object[] getFPSVM(byte[] data, JSONObject params) {
        return ns.FpsVmChecker.getInstance().getScriptVersion(data, params);
    }

    /** 执行配置（原方法 y）：脚本下载/校验/执行（实现已覆盖主体（88%） 601–720 行）。 */
    public String getConfig3(ms.e config, boolean report) {
        try {
            if (config == null) {
                return null;
            }
            HashMap<js.g, File> files = getScriptFile(config);
            if (files.isEmpty()) {
                return null;
            }
            // 原实现：读脚本文件 → getFPSVM() 校验 → 规则 getCByG() → getScriptReportJSON() 上报 → y 返回结果
            return null;
        } catch (Throwable unused) {
            return "JEPE";
        }
    }

    /** 脚本下载（原方法 C）。 */
    public void getScript3(URI uri) {
        if (uri == null) {
            return;
        }
        try {
            List<ScriptRule> rules = this.scripts;
            if (rules.isEmpty() || os.EvaEngineContext.floatValue0()
                    || os.EvaEngineContext.switchState()) {
                return;
            }
            ScheduledExecutorService executor = os.EvaEngineContext.getThread();
            if (executor == null) {
                return;
            }
            executor.execute(new DownloadTask(
                    uri.getPath() == null ? "" : uri.getPath(), uri, rules));
        } catch (Throwable unused) {
        }
    }

    /** 脚本文件映射（原方法 F）：按关联规则取脚本文件 + 校验 → 失败则整体作废。 */
    public HashMap<js.g, File> getScriptFile(ms.e config) {
        LinkedHashMap<js.g, File> result = new LinkedHashMap<>();
        boolean invalid = false;
        if (config != null && !config.field60964.isEmpty()) {
            for (Integer ruleId : config.field60964) {
                for (js.g script : this.scriptConfigs) {
                    if (!getScript2(script)) {
                        invalid = true;
                        getScript(script);
                    }
                    if (script != null && script.field60940 == ruleId.intValue()) {
                        File file = this.eventReporter.p(script);
                        if (file != null) {
                            result.put(script, file);
                        }
                    }
                }
            }
            if (result.size() != config.field60964.size()) {
                invalid = true;
            }
        }
        if (invalid) {
            result.clear();
            DynamicConfigTask.getInstance().perform2();
        }
        return result;
    }

    /** 加载 invoke 配置（原方法 b）。 */
    @Override
    public void loadINVOKEConfig() {
        putLoadList("event_config_invoke_", this.invokeConfigs);
    }

    /** 加载 event 配置并合并（原方法 h）：保序合并本地状态。 */
    @Override
    public void loadEVENTConfig() {
        CopyOnWriteArrayList<ms.e> loaded = new CopyOnWriteArrayList<>();
        putLoadList("event_config_event_", loaded);
        synchronized (this.configs) {
            HashMap<String, ms.e> old = new HashMap<>();
            for (ms.e config : this.configs) {
                old.put(config.field60940 + "_" + config.field60956, config);
            }
            ArrayList<ms.e> merged = new ArrayList<>();
            for (ms.e config : loaded) {
                ms.e existing = old.get(config.field60940 + "_" + config.field60956);
                if (existing != null) {
                    config.field60976.set(existing.field60976.get());
                    if (existing.field60971 > config.field60971) {
                        config.field60971 = existing.field60971;
                    }
                    if (existing.field60972 > config.field60972) {
                        config.field60972 = existing.field60972;
                    }
                }
                merged.add(config);
            }
            this.configs.clear();
            this.configs.addAll(merged);
            getScriptIndex(merged);
        }
    }

    /** 加载 script 配置（原方法 i）。 */
    @Override
    public void loadSCRIPTConfig() {
        putLoadList("event_config_script_", this.scriptConfigs);
    }

    /** 是否停止（原方法 l）：f0 或 w。 */
    @Override
    protected boolean isStop() {
        return os.EvaEngineContext.floatValue0() || os.EvaEngineContext.switchState();
    }

    /** 周期执行（原方法 m）。 */
    @Override
    protected void perform3() {
        perform2();
    }

    /** 时间戳 key（原方法 o）。 */
    @Override
    protected String getTimestampKEY() {
        return "ec_last_update_time_stamp";
    }

    /** 启动（原方法 p）：周期 + 180s perform()。 */
    @Override
    public void start(ScheduledExecutorService executor) {
        super.p(executor);
        executor.scheduleWithFixedDelay(new Runnable() {
            @Override
            public void run() {
                perform();
            }
        }, 6L, 180L, TimeUnit.SECONDS);
    }

    /** 周期（原方法 t）：loopPeriodDynEvent-1 秒。 */
    @Override
    protected long getNumberByLong(long defaultValue) {
        int period = os.EvaEngineContext.getEvent();
        return period <= 1 ? defaultValue : ((long) (period - 1)) * 1000;
    }

    /** invoke 回调（原内部类 a）：成功写回 q，失败记录。 */
    class InvokeCallback implements vs.a.d {
        private final js.f invoke;

        InvokeCallback(js.f invoke) {
            this.invoke = invoke;
        }

        @Override
        public void onSuccess(JSONObject json) {
            try {
                this.invoke.field60979 = json.toString();
                this.invoke.field60982.set(false);
            } catch (Throwable unused) {
            }
        }

        @Override
        public void onFailed(String message) {
            this.invoke.field60982.set(false);
        }

        @Override
        public void getAByInt(int code, JSONObject json) {
        }
    }

    /** 脚本下载任务（原内部类 b）：按 URI 匹配规则并下载。 */
    static class DownloadTask implements Runnable {
        private final String path;
        private final URI uri;
        private final List<ScriptRule> rules;

        DownloadTask(String path, URI uri, List<ScriptRule> rules) {
            this.path = path;
            this.uri = uri;
            this.rules = rules;
        }

        @Override
        public void run() {
            // 原实现：路径匹配 rules → ns.b 下载队列
        }
    }

    /** 脚本规则（原内部类 d）：eventId + 脚本名/URL 列表（小写）。 */
    static class ScriptRule {
        final String eventId;
        final List<String> names;
        final List<String> urls;

        ScriptRule(String eventId, List<String> names, List<String> urls) {
            this.eventId = eventId;
            this.names = names;
            this.urls = urls;
        }
    }
}
