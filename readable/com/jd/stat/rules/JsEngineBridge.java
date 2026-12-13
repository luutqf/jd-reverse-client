package com.jd.stat.rules;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.jd.stat.IDataBase;
import com.jingdong.app.mall.bundle.jdattract.JdAttractCode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/**
 * JS 规则引擎桥（原混淆类 {@code com.jd.stat.rules.g}，JET = JMEngineTask）。
 *
 * <p>把 JS 脚本里的 `jsBridge({f_name: ...})` 调用映射到 native 实现：
 *
 * <table border="1">
 *   <tr><th>f_name</th><th>实现</th><th>说明</th></tr>
 *   <tr><td>zorbifySync</td><td>{@link #edgeInvoke}</td><td>边缘 AI 函数调用</td></tr>
 *   <tr><td>zorbifyJSDB</td><td>{@link #jsDbQuery}</td><td>JS 查询本地 DB</td></tr>
 *   <tr><td>md5Hash</td><td>{@link #md5Hash}</td><td>MD5 参数</td></tr>
 *   <tr><td>error</td><td>{@link #reportJsError}</td><td>JS 错误上报</td></tr>
 *   <tr><td>getPage</td><td>{@link #getPage}</td><td>最近页面</td></tr>
 *   <tr><td>getWebURLS</td><td>{@link #getWebURLs}</td><td>Web URL 列表</td></tr>
 *   <tr><td>findDigzstPath</td><td>dlc.a</td><td>查找 digzst 路径</td></tr>
 *   <tr><td>digzstExist</td><td>dlc.a</td><td>digzst 是否存在</td></tr>
 *   <tr><td>digzstUpTaskCompleted</td><td>dlc.a</td><td>上传任务完成</td></tr>
 *   <tr><td>digzstChunkUpTask</td><td>dlc.a</td><td>分块上传任务</td></tr>
 *   <tr><td>getPkgList</td><td>dlc.a</td><td>已安装包列表</td></tr>
 * </table>
 *
 * <p>执行流程：
 * <pre>
 * execute()
 *   → 拼接 JS：var jma={invoke:..., jsBridge:...}; var input = {vars};
 *   → 注册 zorbifyBridge / jmaInvoke 回调
 *   → 执行脚本（V8，超时 5s）
 *   → 捕获异常上报 jma_scene_crisk / jsException
 * </pre>
 *
 * <p>可读化说明：原字段 field24800…field24804、方法 a~m 已语义化。
 */
public class JsEngineBridge {

    /** JS 函数名 → 实现（原 field24800）。 */
    private static final HashMap<String, com.jd.stat.security.v8.V8Callback> JS_FUNCTIONS = new HashMap<>();

    /** 脚本变量（原 field24801）。 */
    private final Map<String, String> scriptVars;

    /** 脚本源码/执行器（原 field24802）。 */
    private final error scriptExecutor;

    /** 执行开始时间（原 field24803）。 */
    private long startTime = -1;

    /** 执行结束时间（原 field24804）。 */
    private long endTime = -1;

    static {
        JS_FUNCTIONS.put("zorbifySync", (env, args) -> edgeInvoke(env, args));
        JS_FUNCTIONS.put("zorbifyJSDB", (env, args) -> jsDbQuery(env, args));
        JS_FUNCTIONS.put("md5Hash", (env, args) -> md5Hash(env, args));
        JS_FUNCTIONS.put("error", (env, args) -> reportJsError(env, args));
        JS_FUNCTIONS.put("getPage", (env, args) -> getPage(env, args));
        JS_FUNCTIONS.put("getWebURLS", (env, args) -> getWebURLs(env, args));
        JS_FUNCTIONS.put("findDigzstPath", (env, args) -> digzstFindPath(args));
        JS_FUNCTIONS.put("digzstExist", (env, args) -> digzstExist(args));
        JS_FUNCTIONS.put("digzstUpTaskCompleted", (env, args) -> digzstUpTaskCompleted(args));
        JS_FUNCTIONS.put("digzstChunkUpTask", (env, args) -> digzstChunkUpTask(args));
        JS_FUNCTIONS.put("getPkgList", (env, args) -> getPkgList(args));
    }

    /** 分块上传任务（原方法 a）。 */
    private static Object digzstChunkUpTask(com.jd.stat.security.v8.V8ObjectWrapper env,
                                            com.jd.stat.security.v8.V8ArrayWrapper args) throws Exception {
        if (!com.jd.stat.security.JdStatConfigFacade.getInstance().p()) {
            return "";
        }
        com.jd.stat.security.v8.V8ObjectWrapper params = args.c(0);
        return com.jd.stat.dlc.a.a("js.digzstChunkUpTask", "",
                params.a("dataPath", ""), params.a("taskKey", ""),
                params.a("dividerCount", ""), params.a("chunkList", ""),
                params.a("dataUrl", ""));
    }

    /** 查找 digzst 路径（原方法 d）。 */
    private static Object digzstFindPath(com.jd.stat.security.v8.V8ArrayWrapper args) throws Exception {
        return !com.jd.stat.security.JdStatConfigFacade.getInstance().p() ? ""
                : com.jd.stat.dlc.a.a("js.findDigzstPath", "",
                        args.c(0).a("dataName", ""));
    }

    /** 获取已安装包列表（原方法 f）。 */
    private static Object getPkgList(com.jd.stat.security.v8.V8ArrayWrapper args) throws Exception {
        com.jd.stat.security.v8.V8ObjectWrapper params = args.c(0);
        String limit = params.a("limit", "");
        String collectSystemApp = params.a("collectSystemApp", "");
        String interval = params.a("interval", "");
        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JET",
                "getPkgList limit=" + limit + " collectSystemApp=" + collectSystemApp
                        + " interval=" + interval);
        String result = com.jd.stat.dlc.a.a("js.getPkgList", "", limit, collectSystemApp, interval);
        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JET", "getPkgList ret=" + result);
        return result;
    }

    /** 获取 Web URL 列表（原方法 g）。 */
    private static Object getWebURLs(com.jd.stat.security.v8.V8ArrayWrapper args) throws Exception {
        String result = "";
        String num = args.c(0).a("num", "0");
        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JET", "getWebURLS num=" + num);
        try {
            int count = Integer.parseInt(num);
            result = count > 0 ? RuleManager.getCurrent().b(count) : "";
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JET", "getWebURLS ret=" + result);
        } catch (Throwable unused) {
        }
        return result;
    }

    /** jmaInvoke 回调（原方法 h）：特征采集。 */
    private static Object featureInvoke(com.jd.stat.security.v8.V8ObjectWrapper env,
                                        com.jd.stat.security.v8.V8ArrayWrapper args) throws Throwable {
        try {
            return com.jd.stat.security.jma.feature.JsNativeInvoker.a(
                    new com.jd.stat.security.v8.V8ObjectWrapper(args.a(0)));
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JET", error2);
            return "c";
        }
    }

    /** MD5 哈希（原方法 i）：md5_param。 */
    private static Object md5Hash(com.jd.stat.security.v8.V8ObjectWrapper env,
                                  com.jd.stat.security.v8.V8ArrayWrapper args) throws Exception {
        String md5 = com.jd.stat.common.utils.JdStatUtils.e(args.c(0).a("md5_param", ""));
        return md5 == null ? "" : md5;
    }

    /** zorbifyBridge 分发（原方法 j）：按 f_name 找实现。 */
    @Nullable
    private static String zorbifyBridge(com.jd.stat.security.v8.V8ObjectWrapper env,
                                        com.jd.stat.security.v8.V8ArrayWrapper args) {
        try {
            if (args.b() <= 0) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JET",
                        "zorbifyBridge param not found.");
                return "c";
            }
            com.jd.stat.security.v8.V8ObjectWrapper params = args.c(0);
            if (com.jd.stat.common.utils.JdStatLogger.field24591) {
                ArrayList<String> keys = new ArrayList<>(
                        androidx.core.graphics.z.a(params.a()));
                JSONObject json = new JSONObject();
                for (String key : keys) {
                    json.put(key, params.a(key, ""));
                }
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JET",
                        "zorbifyBridge jsBridgeObj=", json.toString());
            }
            String functionName = params.d("f_name");
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JET",
                    "zorbifyBridge f_name=", functionName);
            com.jd.stat.security.v8.V8Callback function = JS_FUNCTIONS.get(functionName);
            if (function == null) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JET",
                        "zorbifyBridge callback not found.");
                return "c";
            }
            Object result = function.a(env, args);
            if (result instanceof String) {
                return (String) result;
            }
            if (result != null) {
                return String.valueOf(result);
            }
            return null;
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JET",
                    "zorbifyBridge error:" + error2.getMessage());
            return "c";
        }
    }

    /** JS 错误上报（原方法 k）：jma_scene_crisk / JS-error。 */
    private static String reportJsError(com.jd.stat.security.v8.V8ObjectWrapper env,
                                        com.jd.stat.security.v8.V8ArrayWrapper args) {
        try {
            com.jd.stat.security.v8.V8ObjectWrapper params = args.c(0);
            ArrayList<String> keys = new ArrayList<>(
                    androidx.core.graphics.z.a(params.a()));
            JSONObject json = new JSONObject();
            for (String key : keys) {
                json.put(key, params.a(key, ""));
            }
            com.jd.stat.security.ErrorReportBridge.b("jma_scene_crisk", "JS-error", "jsBridge", "100",
                    com.jd.stat.common.utils.JdStatUtils.k(json.toString()));
            return null;
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JET", error2);
            return null;
        }
    }

    /** JS 查询本地 DB（原方法 l）：table/columns/selection/...。 */
    private static Object jsDbQuery(com.jd.stat.security.v8.V8ObjectWrapper env,
                                    com.jd.stat.security.v8.V8ArrayWrapper args) throws Exception {
        if (!RuleManager.getCurrent().e()) {
            return "";
        }
        com.jd.stat.security.v8.V8ObjectWrapper params = args.c(0);
        boolean distinct = Boolean.parseBoolean(params.a("distinct", "false"));
        String table = params.a("table", "");
        String columns = params.a("columns", "");
        String selection = params.a("selection", "");
        String selectionArgs = params.a("selectionArgs", "");
        String groupBy = params.a("groupBy", "");
        String having = params.a("having", "");
        String operation = params.a("operation", "");
        String orderBy = params.a("orderBy", "");
        String limit = params.a("limit", "");
        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JET",
                "JSDB query: distinct:", Boolean.valueOf(distinct), " table:", table,
                " columns:", columns, " selection:", selection, " selectionArgs:", selectionArgs,
                " groupBy:", groupBy, " having:", having, " operation:", operation,
                " orderBy:", orderBy, " limit:", limit);
        IDataBase database = RuleManager.getCurrent().a();
        String result = database.readDB(
                TextUtils.isEmpty(operation) ? null : operation,
                distinct,
                TextUtils.isEmpty(table) ? null : table,
                TextUtils.isEmpty(columns) ? null : com.jd.stat.common.utils.CollectionUtils.a(columns, ","),
                TextUtils.isEmpty(selection) ? null : selection,
                TextUtils.isEmpty(selectionArgs) ? null : com.jd.stat.common.utils.CollectionUtils.a(selectionArgs, ","),
                TextUtils.isEmpty(groupBy) ? null : groupBy,
                TextUtils.isEmpty(having) ? null : having,
                TextUtils.isEmpty(orderBy) ? null : orderBy,
                TextUtils.isEmpty(limit) ? null : limit);
        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JET", "JSDB ret:", result);
        return result;
    }

    /** 边缘 AI 调用（原方法 m）：systemCode/businessCode + 参数。 */
    private static Object edgeInvoke(com.jd.stat.security.v8.V8ObjectWrapper env,
                                     com.jd.stat.security.v8.V8ArrayWrapper args) throws Exception {
        com.jd.stat.security.v8.V8ObjectWrapper params = args.c(0);
        ArrayList<String> keys = new ArrayList<>(
                androidx.core.graphics.z.a(params.a()));
        keys.remove("f_name");
        keys.remove("systemCode");
        keys.remove(JdAttractCode.BusinessCode.BUSINESS_CODE);
        JSONObject payload = new JSONObject();
        for (String key : keys) {
            payload.put(key, params.a(key, ""));
        }
        String result = com.jd.stat.security.jma.feature.EdgeAiInvoker.a(
                params.d("systemCode"), params.d(JdAttractCode.BusinessCode.BUSINESS_CODE),
                payload);
        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JET", "call edge:", result);
        return result;
    }

    /** 执行结束时间（原方法 b）。 */
    public long getTime() {
        return this.endTime;
    }

    /** 执行耗时（原方法 c）。 */
    public long getNumber() {
        long delta = getTime() - getTime2();
        return delta >= 0 ? delta : 0L;
    }

    /** 执行开始时间（原方法 e）。 */
    public long getTime2() {
        return this.startTime;
    }

    /** 是否 digzst 存在（原方法 getTime(env,args)）。 */
    private static Object digzstExist(com.jd.stat.security.v8.V8ArrayWrapper args) throws Exception {
        return !com.jd.stat.security.JdStatConfigFacade.getInstance().p() ? ""
                : com.jd.stat.dlc.a.a("js.digzstExist", "",
                        args.c(0).a("dataPath", ""));
    }

    /** 是否上传任务完成（原方法 getNumber(env,args)）。 */
    private static Object digzstUpTaskCompleted(com.jd.stat.security.v8.V8ArrayWrapper args) throws Exception {
        if (!com.jd.stat.security.JdStatConfigFacade.getInstance().p()) {
            return "";
        }
        com.jd.stat.security.v8.V8ObjectWrapper params = args.c(0);
        return com.jd.stat.dlc.a.a("js.digzstUpTaskCompleted", "",
                params.a("taskKey", ""), params.a("dividerCount", ""),
                params.a("chunkList", ""));
    }

    /** 构建 JS 包装（原私有方法 d()）。 */
    private String buildScriptWrapper() {
        JSONObject json = new JSONObject();
        try {
            for (Map.Entry<String, String> entry : this.scriptVars.entrySet()) {
                json.put(entry.getKey(), entry.getValue());
            }
            if (this.scriptVars.containsKey("jsID")) {
                json.put("jsID", this.scriptExecutor.a());
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JET", error2);
        }
        return String.format(Locale.getDefault(),
                "var jma={invoke:function(data){return jmaInvoke(data);},"
                        + "jsBridge:function(myObject){return zorbifyBridge(myObject);}};"
                        + "var input = %s;", json);
    }

    /** 获取最近页面（原方法 getTime2(env,args)）。 */
    private static Object getPage(com.jd.stat.security.v8.V8ArrayWrapper args) throws Exception {
        String result = "";
        String num = args.c(0).a("num", "0");
        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JET", "getPage num=" + num);
        try {
            int count = Integer.parseInt(num);
            result = count > 0 ? RuleManager.getCurrent().a(count) : "";
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JET", "getPage ret=" + result);
        } catch (Throwable unused) {
        }
        return result;
    }

    /** V8 支持检测（原私有方法 f()）：最多等 5s。 */
    private boolean isV8Supported() {
        try {
            if (com.jd.stat.security.v8.V8Engine.c()) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JET", "support check success.");
                return false;
            }
            final long start = System.currentTimeMillis();
            final AtomicBoolean supported = new AtomicBoolean(false);
            final CountDownLatch latch = new CountDownLatch(1);
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JET", "start count down latch.");
            ScheduledExecutorService executor = null;
            try {
                executor = Executors.newSingleThreadScheduledExecutor();
                ScheduledFuture<?> future = executor.scheduleWithFixedDelay(new Runnable() {
                    @Override
                    public void run() {
                        checkV8Support(supported, latch, start);
                    }
                }, 1000L, 1000L, TimeUnit.MILLISECONDS);
                latch.await();
                future.cancel(true);
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JET", "end");
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JET",
                        "Total wait time: " + (System.currentTimeMillis() - start) + "ms");
                boolean unsupported = !supported.get();
                executor.shutdownNow();
                return unsupported;
            } catch (InterruptedException error) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JET", error);
                if (executor != null) {
                    executor.shutdownNow();
                }
                return true;
            } finally {
                if (executor != null) {
                    executor.shutdownNow();
                }
            }
        } catch (Throwable error3) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JET", error3);
            return true;
        }
    }

    /** V8 检测轮询（原静态方法 getJSScript(AtomicBoolean,CountDownLatch,long)）。 */
    private static void checkV8Support(AtomicBoolean supported, CountDownLatch latch, long start) {
        try {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JET", "enter executor.");
            if (com.jd.stat.security.v8.V8Engine.c()) {
                supported.set(true);
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JET",
                        "support check success in executor.");
            } else if (System.currentTimeMillis() - start < 5000) {
                return;
            } else {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JET", "v8 timeout!");
            }
            latch.countDown();
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JET", error2);
            latch.countDown();
        }
    }

    /** 执行 JS 脚本（原方法 getJSScript()）。 */
    public String getJSScript() {
        this.startTime = RuleManager.getCurrent().c();
        String stage = "s0_execute";
        Object context = null;
        try {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JET", "execute isV8TimeOut=",
                    Boolean.valueOf(isV8Supported()));
            String script = buildScriptWrapper() + this.scriptExecutor.b();
            context = com.jd.stat.security.v8.V8Engine.registerJAVA();
            com.jd.stat.security.v8.V8Engine.registerJAVA(context, (env, args) -> zorbifyBridge(env, args),
                    "zorbifyBridge");
            com.jd.stat.security.v8.V8Engine.registerJAVA(context, (env, args) -> featureInvoke(env, args),
                    "jmaInvoke");
            stage = "s4_executeStringScript";
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JET", "realJSTime start");
            String result = com.jd.stat.security.v8.V8Engine.registerJAVA(script, context);
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JET",
                    "realJSTime end result=" + result);
            this.endTime = RuleManager.getCurrent().c();
            com.jd.stat.security.v8.V8Engine.registerJAVA(context);
            return result;
        } catch (Throwable error2) {
            try {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JET", "failed to execute. JS:\n",
                        this.scriptExecutor.b(), " exception:", error2);
                this.endTime = RuleManager.getCurrent().c();
                String code = TextUtils.isEmpty(error2.getMessage()) ? "201" : "200";
                if (!TextUtils.isEmpty(error2.getMessage())) {
                    stage = com.jd.stat.common.utils.JdStatUtils.k(error2.getMessage());
                }
                com.jd.stat.security.ErrorReportBridge.b("jma_scene_crisk", "JS-error", "jsException",
                        code, stage);
                return "c";
            } finally {
                this.endTime = RuleManager.getCurrent().c();
                com.jd.stat.security.v8.V8Engine.registerJAVA(context);
            }
        }
    }
}
