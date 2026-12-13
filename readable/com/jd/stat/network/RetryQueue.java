package com.jd.stat.network;

import android.text.TextUtils;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;

/**
 * JD Stat 重试队列（原混淆类 {@code com.jd.stat.network.h}）。
 *
 * <p>失败请求进入重试队列，后续由 {@link #getAll()} 统一重放：
 * <ul>
 *   <li>容量上限 = 配置 `retryMaxSize`（`f.Q().T()`）；</li>
 *   <li>只重试白名单 functionId（配置 `retryApi`，`f.Q().S()`）；</li>
 *   <li>分两条队列：普通队列 + keyQueue（"ScreenRecord" 事件专用）；</li>
 *   <li>记录内容：url/headers/functionId/eventId/时间戳（封装为 {@link RetryRequest}）。</li>
 * </ul>
 */
public class RetryQueue {

    /** 单例（原 field24712）。 */
    private static RetryQueue instance;

    /** 普通重试队列（原 field24713）。 */
    private final ConcurrentLinkedQueue<RetryRequest> queue = new ConcurrentLinkedQueue<>();

    /** keyQueue（ScreenRecord 专用）（原 field24714）。 */
    private final ConcurrentLinkedQueue<RetryRequest> keyQueue = new ConcurrentLinkedQueue<>();

    /** 单例（原方法 a）。 */
    public static RetryQueue getInstance() {
        if (instance == null) {
            synchronized (RetryQueue.class) {
                try {
                    if (instance == null) {
                        instance = new RetryQueue();
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }
        return instance;
    }

    /** 重试上限（原方法 b）。 */
    private int getRetry() {
        return com.jd.stat.security.JdStatConfigFacade.getInstance().T();
    }

    /** 重试全部（原方法 c）。 */
    public void getAll() {
        try {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.RetryQueue",
                    "retryAll " + ("" + System.currentTimeMillis()));
            getQueue();
            getKEYQUEUE();
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RetryQueue", error2.getMessage());
        }
    }

    /** 重放 keyQueue（原方法 d）。 */
    public void getKEYQUEUE() {
        try {
            if (this.keyQueue.isEmpty()) {
                return;
            }
            String now = "" + System.currentTimeMillis();
            String logPrefix = "retryKeyQueue " + now;
            while (true) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.RetryQueue", logPrefix);
                while (!this.keyQueue.isEmpty()) {
                    com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.RetryQueue",
                            "retryKeyQueue " + now + " keyQueueSize=" + this.keyQueue.size());
                    RetryRequest request = this.keyQueue.poll();
                    if (request == null || TextUtils.isEmpty(request.f())) {
                        logPrefix = "retryKeyQueue " + now + " request is null";
                    } else {
                        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.RetryQueue",
                                "retryKeyQueue " + now + " sendReq " + request.f()
                                        + " functionId=" + request.c()
                                        + " eventId=" + request.b());
                        request.h();
                    }
                }
                return;
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RetryQueue", error2.getMessage());
        }
    }

    /** 重放普通队列（原方法 e）。 */
    public void getQueue() {
        try {
            if (this.queue.isEmpty()) {
                return;
            }
            String now = "" + System.currentTimeMillis();
            String logPrefix = "retryQueue " + now;
            while (true) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.RetryQueue", logPrefix);
                while (!this.queue.isEmpty()) {
                    com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.RetryQueue",
                            "retryQueue " + now + " queueSize=" + this.queue.size());
                    RetryRequest request = this.queue.poll();
                    if (request == null || TextUtils.isEmpty(request.f())) {
                        logPrefix = "retryQueue " + now + " request is null";
                    } else {
                        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.RetryQueue",
                                "retryQueue " + now + " sendReq " + request.f()
                                        + " functionId=" + request.c()
                                        + " eventId=" + request.b());
                        request.h();
                    }
                }
                return;
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RetryQueue", error2.getMessage());
        }
    }

    /** 加入重试队列（原方法 getInstance(String, Request, String)）。 */
    public void getInstance(String functionId, Request request, String eventId) {
        String log;
        try {
            if (getRetry() <= 0 || request == null || !isRetryAllowed(functionId)) {
                return;
            }
            RetryRequest retry = new RetryRequest();
            retry.d(request.k());
            retry.a(request.i());
            retry.b(request.g());
            retry.a(request.d());
            retry.a(request.f());
            retry.a(System.currentTimeMillis());
            retry.c(functionId);
            retry.b(eventId);
            if ("ScreenRecord".equalsIgnoreCase(eventId)) {
                if (this.keyQueue.size() >= getRetry()) {
                    this.keyQueue.poll();
                }
                this.keyQueue.add(retry);
                log = "addRetryRequest to keyQueue " + this.keyQueue.size() + "/" + getRetry()
                        + " functionId=" + functionId + " eventId=" + eventId;
            } else {
                if (this.queue.size() >= getRetry()) {
                    this.queue.poll();
                }
                this.queue.add(retry);
                log = "addRetryRequest to queue " + this.queue.size() + "/" + getRetry()
                        + " functionId=" + functionId + " eventId=" + eventId;
            }
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.RetryQueue", log);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RetryQueue", error2.getMessage());
        }
    }

    /** 是否允许重试该 functionId（原方法 getInstance(String)）：配置 retryApi 白名单。 */
    private boolean isRetryAllowed(String functionId) {
        try {
            Set<String> retryApi = com.jd.stat.security.JdStatConfigFacade.getInstance().S();
            if (TextUtils.isEmpty(functionId)) {
                return false;
            }
            return retryApi.contains(functionId);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RetryQueue", error2.getMessage());
            return false;
        }
    }
}
