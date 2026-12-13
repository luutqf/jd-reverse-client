package com.jd.stat.network;

import com.jd.perf.boost.dispatch.threadunify.proxy.ThreadPoolExecutorProxy;
import com.jd.stat.common.JdgThreadFactory;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/**
 * JD Stat 线程池（原混淆类 {@code com.jd.stat.network.b}）。
 *
 * <p>配置：core=4、max=Integer.MAX_VALUE、keepAlive=5s、LinkedBlockingQueue、
 * 线程工厂 {@code z.a("JmaThread", false)}，允许核心线程超时。
 *
 * <p>用途：所有 JD Stat 异步任务（上报、初始化子线程、软指纹等）统一提交到该池。
 */
public class JmaThreadPool {

    /** 线程池（原 field24686）。 */
    private final ExecutorService executor;

    /** 单例持有者（原内部类 network.b$b）。 */
    private static class Holder {
        private static final JmaThreadPool INSTANCE = new JmaThreadPool();
    }

    private JmaThreadPool() {
        ThreadPoolExecutorProxy proxy = new ThreadPoolExecutorProxy(4, Integer.MAX_VALUE,
                5L, TimeUnit.SECONDS, new LinkedBlockingQueue(),
                z.a("JmaThread", false), 0, 2, "com.jd.stat.network.b");
        proxy.allowCoreThreadTimeOut(true);
        this.executor = proxy;
    }

    /** 单例（原方法 b）。 */
    public static JmaThreadPool getInstance() {
        return Holder.INSTANCE;
    }

    /** 线程池（原方法 getTask()）。 */
    public ExecutorService getTask() {
        return this.executor;
    }

    /** 提交任务（原方法 getTask(Runnable)）。 */
    public Future getTask(Runnable runnable) {
        return this.executor.submit(runnable);
    }
}
