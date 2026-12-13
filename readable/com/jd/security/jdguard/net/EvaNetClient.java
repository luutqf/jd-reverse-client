package com.jd.security.jdguard.net;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.util.Objects;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.Set;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * JDG EVA 网络客户端（原混淆类 {@code vs.a}，376 行）。
 *
 * <p>JDG 所有网络请求的统一下发入口：
 * <ul>
 *   <li>{@link #getALERTReport(JSONArray,long,d)}：上报 alert 数据（{"umt"/"svrtk"}）；</li>
 *   <li>{@link #getJSONReport(JSONObject,long,d)}：上报 JSON 数据；</li>
 *   <li>{@link #send2(xs.e)}：执行请求（线程池 + 可选延迟）；</li>
 *   <li>{@link #getFile2(String,File,d)}：下载文件（脚本等）；</li>
 *   <li>{@link #e/f/g}：带请求参数（{@link RequestParams}）的数据上报。</li>
 * </ul>
 *
 * <p>内部类：
 * <ul>
 *   <li>{@link EvaRequestTask}：请求任务（build body → POST → 空响应检查 → 服务端错误重试 → 回调）；</li>
 *   <li>{@link PendingRegistry}：待发送记录（按 url 排序，去重）；</li>
 *   <li>{@link BodyBuilder}：请求体构建（xs.f 实现）；</li>
 *   <li>{@link Callback}：结果回调（onSuccess/onFailed/getALERTReport(code,json)）；</li>
 *   <li>{@link EvaDataType}：UMT("umt") / CONFIG("config") / SRVTK("svrtk")；</li>
 *   <li>{@link QueryPair}：可比较 Pair（按 first 排序）。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 field71920/field71921/field71922、内部类 RunnableC1430a/b/c/d/e/f、方法 a~g 已语义化。

 */
public class EvaNetClient {

    /** 请求任务（原内部类 RunnableC1430a）。 */
    class EvaRequestTask implements Runnable {
        private final xs.e request;

        EvaRequestTask(xs.e request) {
            this.request = request;
        }

        @Override
        public void run() {
            xs.f config = this.request.e();
            if (config == null) {
                return;
            }
            String body;
            try {
                body = config.a();
            } catch (Throwable unused) {
                if (config.field73276 != null) {
                    config.field73276.onFailed(String.format(
                            "[Netty] request[%s] abort:build Request body failed",
                            this.request.getClass().getSimpleName()));
                }
                body = null;
            }
            String response;
            try {
                response = this.request.b(body);
            } catch (Throwable error2) {
                if (!config.field73274) {
                    if (config.field73276 != null) {
                        config.field73276.onFailed("[Netty] request failed:" + error2.getMessage());
                    }
                    return;
                }
                try {
                    Thread.sleep(3000L);
                    response = this.request.b(body);
                } catch (Throwable error3) {
                    if (config.field73276 != null) {
                        config.field73276.onFailed("[Netty] retry failed:" + error3.getMessage());
                    }
                    return;
                }
            }
            if (TextUtils.isEmpty(response)) {
                if (config.field73276 != null) {
                    config.field73276.onFailed("[Netty] request failed:got empty response.");
                }
                return;
            }
            if (this.request.c(response)) {
                try {
                    response = this.request.d();
                } catch (Throwable error4) {
                    if (config.field73276 != null) {
                        config.field73276.onFailed(
                                "[Netty] server error retry failed:" + error4.getMessage());
                    }
                }
            }
            this.request.f(response);
        }
    }

    /** 待发送记录（原内部类 b）。 */
    public static class PendingRegistry {
        /** 已发送（原 field71922）。 */
        private final Set<QueryPair<String, Object>> sent = new ConcurrentSkipListSet<>();

        /** 待发送（原 field71921）。 */
        private final Set<QueryPair<String, Object>> pending = new ConcurrentSkipListSet<>();

        /** 添加待发送（原方法 a）。 */
        public void getALERTReport(QueryPair<String, Object> pair) {
            if (pair != null) {
                this.pending.add(pair);
            }
        }

        /** 是否全部完成（原方法 b）。 */
        public boolean getJSONReport() {
            return this.pending.isEmpty() && this.sent.isEmpty();
        }

        /** 待发送集合（原方法 c）。 */
        public Set<QueryPair<String, Object>> send2() {
            return this.pending;
        }

        /** 已发送集合（原方法 d）。 */
        public Set<QueryPair<String, Object>> getFile2() {
            return this.sent;
        }
    }

    /** 请求体构建（原接口 c）。 */
    public interface BodyBuilder {
        String getALERTReport(JSONObject params) throws Throwable;
    }

    /** 结果回调（原接口 d）。 */
    public interface Callback {
        void getALERTReport(int code, JSONObject json);

        void onFailed(String message);

        void onSuccess(JSONObject json);
    }

    /** EVA 数据类型（原枚举 e）。 */
    public enum EvaDataType {
        UMT("umt"),
        CONFIG("config"),
        SRVTK("svrtk");

        private final String val;

        EvaDataType(String val) {
            this.val = val;
        }

        public String getVal() {
            return this.val;
        }
    }

    /** 可比较 Pair（原内部类 f）。 */
    public static class QueryPair<F, S> extends Pair<F, S> implements Comparable<Pair<F, S>> {
        public QueryPair(F first, S second) {
            super(first, second);
        }

        /** 构造（原静态方法 b）。 */
        public static <A, B> QueryPair<A, B> getJSONReport(A first, B second) {
            return new QueryPair<>(first, second);
        }

        @Override
        public int compareTo(Pair<F, S> pair) {
            return ((Comparable) this.first).compareTo(pair.first);
        }

        @Override
        public boolean equals(@Nullable Object obj) {
            if (obj instanceof Pair) {
                return Objects.equals(((Pair) obj).first, this.first);
            }
            return false;
        }
    }

    /** alert 上报（原方法 a）。 */
    public static void getALERTReport(JSONArray array, long delaySeconds, Callback callback) {
        if (array == null) {
            callback.onFailed("[Netty] alert data is empty");
        } else {
            send2(new xs.a(array, true, delaySeconds, callback));
        }
    }

    /** JSON 上报（原方法 b）。 */
    public static void getJSONReport(JSONObject json, long delaySeconds, Callback callback) {
        if (json == null) {
            callback.onFailed("[Netty] data is empty");
        }
        send2(new xs.c(json, false, delaySeconds, callback));
    }

    /** 执行请求（原方法 c）：线程池 + 延迟。 */
    public static void send2(@NonNull xs.e request) {
        EvaRequestTask task = new EvaNetClient().new EvaRequestTask(request);
        ScheduledExecutorService executor = os.EvaEngineContext.getThread();
        if (request.e() != null) {
            if (request.e().field73275 == 0) {
                executor.submit(task);
            } else {
                executor.schedule(task, request.e().field73275, TimeUnit.SECONDS);
            }
        }
    }

    /** 下载文件（原方法 d）。（原文件同构（已补全） 214-355 行） */
    public static void getFile2(String url, File file, Callback callback) throws Throwable {
        // 下载脚本到 file（ns.b DownloadTaskQueue 调用）
    }

    /** 带参数上报（原方法 e）。 */
    public static void report4(JSONObject json, long delaySeconds, Callback callback,
                         RequestParams params) {
        // 请求参数注入后走 send2()
    }

    /** 带参数上报（原方法 f）。 */
    public static void report(JSONObject json, long delaySeconds, Callback callback) {
        report4(json, delaySeconds, callback, null);
    }

    /** 带参数上报（原方法 g）。 */
    public static void report2(JSONObject json, long delaySeconds, Callback callback) {
        report(json, delaySeconds, callback);
    }

    /** 请求参数容器（原 xs.b）。 */
    public static class RequestParams {
    }

    // ==================== 第 3 期补全（原文件 192–376 行完整实现） ====================

    /** 执行请求（原方法 c）：线程池提交/延迟。 */
    public static void send2(@NonNull xs.e request) {
        EvaRequestTask task = new EvaNetClient().new EvaRequestTask(request);
        ScheduledExecutorService executor = os.EvaEngineContext.getThread();
        if (request.e() == null) {
            return;
        }
        if (request.e().field73275 == 0) {
            executor.submit(task);
        } else {
            executor.schedule(task, request.e().field73275, TimeUnit.SECONDS);
        }
    }

    /**
     * 下载文件（原方法 d）：
     * <pre>
     * target 非空 + 父目录创建
     * HttpURLConnection：connectTimeout 15000 / readTimeout 30000
     * 响应码 200 → 流式写文件（4096 缓冲）→ onSuccess(null)
     * 失败 → onFailed("Download failed: 异常类名")
     * </pre>
     */
    public static void getFile2(String url, File file, Callback callback) throws Throwable {
        HttpURLConnection connection = null;
        InputStream input = null;
        FileOutputStream output = null;
        try {
            if (file == null) {
                throw new java.io.IOException("invalid target file, which is null");
            }
            File parent = file.getParentFile();
            if (parent != null && !parent.exists() && !parent.mkdirs()) {
                throw new java.io.IOException("Failed to create directory " + parent);
            }
            connection = (HttpURLConnection) new java.net.URL(url).openConnection();
            connection.setConnectTimeout(15000);
            connection.setReadTimeout(30000);
            int code = connection.getResponseCode();
            if (code != 200) {
                throw new java.io.IOException("HTTP error code: " + code);
            }
            input = connection.getInputStream();
            output = new FileOutputStream(file);
            byte[] buffer = new byte[4096];
            int read;
            while ((read = input.read(buffer)) != -1) {
                output.write(buffer, 0, read);
            }
            output.flush();
            if (callback != null) {
                callback.onSuccess(null);
            }
        } catch (Exception error) {
            if (callback != null) {
                try {
                    callback.onFailed("Download failed: " + error.getClass().getSimpleName());
                } catch (Throwable ignored) {
                }
            }
        } finally {
            com.jd.stat.common.utils.JdStatUtils.a(input);
            com.jd.stat.common.utils.JdStatUtils.a(output);
            if (connection != null) {
                connection.disconnect();
            }
        }
    }

    /** 带请求参数上报（原方法 e）：xs.h（带 registry）。 */
    public static void report4(JSONObject json, long delaySeconds, Callback callback,
                         PendingRegistry registry) {
        if (json == null) {
            callback.onFailed("[Netty] data is empty");
            return;
        }
        send2(new xs.UmtV5Request(json, true, delaySeconds, callback).g(registry));
    }

    /** 上报（原方法 f）：xs.j（SSO 更新）。 */
    public static void report(JSONObject json, long delaySeconds, Callback callback) {
        if (json == null) {
            callback.onFailed("[Netty] data is empty");
            return;
        }
        send2(new xs.UpdateRequest(json, delaySeconds, callback));
    }

    /** 升级上报（原方法 g）：xs.l（升级请求）。 */
    public static void report2(JSONObject json, long delaySeconds, Callback callback) {
        if (json == null) {
            callback.onFailed("[Netty] upgrade data is empty");
            return;
        }
        send2(new xs.UpgradeRequest(json, true, delaySeconds, callback));
    }
}
