package com.jd.security.jdguard.net;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;
import com.jd.security.jdguard.request.UmtV5Request;
import com.jd.security.jdguard.request.UpdateRequest;
import com.jd.security.jdguard.request.UpgradeRequest;

/**
 * JDG 上报网络层（原混淆类 {@code vs.a}，"Netty" 请求封装）。
 *
 * <p>职责：
 * <ul>
 *   <li>把上行数据（UMT/CONFIG/SRVTK 等）提交到 JDG 调度线程池；</li>
 *   <li>{@link RequestTask} 内执行：构建 body → 请求（失败重试 3s）→ 校验/重试 → 回调；</li>
 *   <li>{@link PendingQueue} 维护待处理/去重集合；</li>
 *   <li>{@link #downloadFile} 用 HttpURLConnection 下载文件（连接 15s / 读取 30s）。</li>
 * </ul>
 *
 * <p>调用方示例：{@code ts.a}（DLB 同步）用 {@code vs.a.f(payload, 3L, callback)} 上报。
 *
 * <p>可读化说明：内部类 RunnableC1430a/b/c/d/e/f 与静态方法 a~g 已语义化。

 * <p><b>版本说明</b>：本文件为第 47 号早期语义化版本（原类 vs.a），
 * 最新/完整版见 {@code readable/vs/EvaNetClient.java}（#404）。
 */
public class JdgReportNetty {

    /** 单次请求任务（原内部类 vs.a$a）。 */
    class RequestTask implements Runnable {
        final xs.e request;

        RequestTask(xs.e request) {
            this.request = request;
        }

        @Override
        public void run() {
            String body;
            String response;
            xs.f options = this.request.e();
            if (options == null) {
                return;
            }
            try {
                body = options.a();
            } catch (Throwable unused) {
                if (options.field73276 != null) {
                    options.field73276.onFailed(String.format(
                            "[Netty] request[%s] abort:build Request body failed",
                            this.request.getClass().getSimpleName()));
                }
                body = null;
            }
            try {
                response = this.request.b(body);
            } catch (Throwable error2) {
                if (!options.field73274) {
                    ReportCallback callback = options.field73276;
                    if (callback != null) {
                        callback.onFailed("[Netty] request failed:" + error2.getMessage());
                    }
                    return;
                }
                try {
                    Thread.sleep(3000L);
                    response = this.request.b(body);
                } catch (Throwable error3) {
                    ReportCallback callback = options.field73276;
                    if (callback != null) {
                        callback.onFailed("[Netty] retry failed:" + error3.getMessage());
                    }
                    return;
                }
            }
            if (TextUtils.isEmpty(response)) {
                ReportCallback callback = options.field73276;
                if (callback != null) {
                    callback.onFailed("[Netty] request failed:got empty response.");
                }
                return;
            }
            if (this.request.c(response)) {
                try {
                    response = this.request.d();
                } catch (Throwable error4) {
                    ReportCallback callback = options.field73276;
                    if (callback != null) {
                        callback.onFailed("[Netty] server error retry failed:" + error4.getMessage());
                    }
                }
            }
            this.request.f(response);
        }
    }

    /** 待处理/去重集合（原内部类 vs.a$b）。 */
    public static class PendingQueue {
        /** 待处理集合（原字段 field71922）。 */
        private Set<DedupPair<String, Object>> pending = new ConcurrentSkipListSet<>();

        /** 已完成集合（原字段 field71921）。 */
        private Set<DedupPair<String, Object>> done = new ConcurrentSkipListSet<>();

        public void add(DedupPair<String, Object> key) {
            if (key != null) {
                this.done.add(key);
            }
        }

        public boolean isEmpty() {
            return this.done.isEmpty() && this.pending.isEmpty();
        }

        public Set<DedupPair<String, Object>> done() {
            return this.done;
        }

        public Set<DedupPair<String, Object>> pending() {
            return this.pending;
        }
    }

    /** 请求体构建器（原接口 vs.a$c）。 */
    public interface RequestBodyBuilder {
        String a(JSONObject json) throws Throwable;
    }

    /** 上报回调（原接口 vs.a$d）。 */
    public interface ReportCallback {
        void a(int code, JSONObject json);

        void onFailed(String message);

        void onSuccess(JSONObject json);
    }

    /** 上报端点（原枚举 vs.a$e）。 */
    public enum Endpoint {
        UMT("umt"),
        CONFIG("config"),
        SRVTK("svrtk");

        private final String value;

        Endpoint(String value) {
            this.value = value;
        }

        public String getVal() {
            return this.value;
        }
    }

    /** 可比较 Pair（原内部类 vs.a$f）。 */
    public static class DedupPair<F, S> extends Pair<F, S> implements Comparable<Pair<F, S>> {
        public DedupPair(F first, S second) {
            super(first, second);
        }

        public static <A, B> DedupPair<A, B> getBByA(A first, B second) {
            return new DedupPair<>(first, second);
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

    /** 上报告警数据（原方法 a）。 */
    public static void reportAlert(JSONArray data, long delay, ReportCallback callback) {
        if (data == null) {
            callback.onFailed("[Netty] alert data is empty");
        } else {
            enqueue(new xs.a(data, true, delay, callback));
        }
    }

    /** 上报普通数据（原方法 b）。 */
    public static void reportData(JSONObject data, long delay, ReportCallback callback) {
        if (data == null) {
            callback.onFailed("[Netty] data is empty");
        }
        enqueue(new xs.c(data, false, delay, callback));
    }

    /** 提交/延迟调度任务（原方法 c）。 */
    public static void enqueue(@NonNull xs.e request) {
        RequestTask task = new JdgReportNetty().new RequestTask(request);
        ScheduledExecutorService executor = os.a.W();
        if (request.e() != null) {
            if (request.e().field73275 == 0) {
                executor.submit(task);
            } else {
                executor.schedule(task, request.e().field73275, TimeUnit.SECONDS);
            }
        }
    }

    /**
     * 下载文件（原方法 d）：
     * HttpURLConnection，连接 15s / 读取 30s，4KB 缓冲；非 200 抛 IOException。
     */
    public static void downloadFile(String url, File target, ReportCallback callback) throws Throwable {
        HttpURLConnection connection = null;
        FileOutputStream output = null;
        InputStream input = null;
        try {
            if (target == null) {
                throw new IOException("invalid target file, which is null");
            }
            File parent = target.getParentFile();
            if (parent != null && !parent.exists() && !parent.mkdirs()) {
                throw new IOException("Failed to create directory " + parent);
            }
            connection = (HttpURLConnection) new URL(url).openConnection();
            connection.setConnectTimeout(15000);
            connection.setReadTimeout(30000);
            int code = connection.getResponseCode();
            if (code != 200) {
                throw new IOException("HTTP error code: " + code);
            }
            input = connection.getInputStream();
            output = new FileOutputStream(target);
            byte[] buffer = new byte[4096];
            while (true) {
                int n = input.read(buffer);
                if (n == -1) {
                    break;
                }
                output.write(buffer, 0, n);
            }
            output.flush();
            if (callback != null) {
                callback.onSuccess(null);
            }
            try {
                input.close();
                output.close();
            } catch (IOException unused) {
            }
            connection.disconnect();
        } catch (Exception error) {
            if (callback != null) {
                callback.onFailed("Download failed: " + error.getClass().getSimpleName());
            }
            if (input != null) {
                try {
                    input.close();
                } catch (IOException unused2) {
                }
            }
            if (output != null) {
                try {
                    output.close();
                } catch (IOException unused3) {
                }
            }
            if (connection != null) {
                connection.disconnect();
            }
        } finally {
            if (input != null) {
                try {
                    input.close();
                } catch (IOException unused4) {
                }
            }
            if (output != null) {
                try {
                    output.close();
                } catch (IOException unused5) {
                }
            }
            if (connection != null) {
                connection.disconnect();
            }
        }
    }

    /** 带队列上报（原方法 e）。 */
    public static void reportWithQueue(JSONObject data, long delay, ReportCallback callback, PendingQueue queue) {
        if (data == null) {
            callback.onFailed("[Netty] data is empty");
        }
        enqueue(new h(data, true, delay, callback).g(queue));
    }

    /** 上报到 Netty 端点（原方法 f）。 */
    public static void reportNetty(JSONObject data, long delay, ReportCallback callback) {
        if (data == null) {
            callback.onFailed("[Netty] data is empty");
        }
        enqueue(new j(data, delay, callback));
    }

    /** 上报升级数据（原方法 g）。 */
    public static void reportUpgrade(JSONObject data, long delay, ReportCallback callback) {
        if (data == null) {
            callback.onFailed("[Netty] upgrade data is empty");
        } else {
            enqueue(new l(data, true, delay, callback));
        }
    }
}
