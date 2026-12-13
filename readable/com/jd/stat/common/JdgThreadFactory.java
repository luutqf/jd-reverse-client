package com.jd.stat.common;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 线程工厂（原混淆类 {@code com.jd.stat.common.JdgThreadFactory}，33 行）。
 *
 * <ConnectivityUtils>创建带名称前缀的守护/普通线程：
 * <ul>
 *   <li>namePrefix：线程名前缀；</li>
 *   <li>daemon：是否守护线程；</li>
 *   <li>计数：AtomicInteger 自增 → "name-N"。</li>
 * </ul>
 *
 * <ConnectivityUtils>被 JD Stat 线程池（JmaThreadPool/MonitorService）使用，便于线上线程栈识别。
 */
public class JdgThreadFactory implements ThreadFactory {

    /** 线程名前缀（原 field24627）。 */
    private final String namePrefix;

    /** 是否守护线程（原 field24628）。 */
    private final boolean daemon;

    /** 序号。 */
    private final AtomicInteger counter = new AtomicInteger(0);

    public JdgThreadFactory(String namePrefix, boolean daemon) {
        this.namePrefix = namePrefix;
        this.daemon = daemon;
    }

    @Override
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable,
                this.namePrefix + "-" + this.counter.incrementAndGet());
        thread.setDaemon(this.daemon);
        return thread;
    }
}
