package com.jd.security.jdguard.log;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ThreadFactory;

/**
 * JDG looper 线程封装（原混淆类 {@code bt.c}）。
 *
 * <p>构造时创建并启动 {@link HandlerThread}（线程名如 "jdg-looper"），
 * {@link #postDelayed(Runnable, long, TimeUnit)} 投递延迟任务。
 * 由 {@code ps.c}（JdgAdapter）持有。
 */
public class JdgLooper {

    /** HandlerThread（原字段 f1865a）。 */
    private HandlerThread handlerThread;

    /** Handler（原字段 f1866b）。 */
    private Handler handler;

    public JdgLooper(String threadName) {
        try {
            HandlerThread thread = new HandlerThread(threadName);
            this.handlerThread = thread;
            thread.start();
            this.handler = new Handler(this.handlerThread.getLooper());
        } catch (Throwable unused) {
        }
    }

    /** 延迟投递任务（原方法 a）。 */
    public void postDelayed(Runnable runnable, long delay, TimeUnit unit) {
        Handler h = this.handler;
        if (h != null) {
            h.postDelayed(runnable, unit.toMillis(delay));
        }
    }
}

/**
 * JDG 线程工厂（原混淆类 {@code bt.d}）：线程名 "jdg-0"、"jdg-1"…
 */
class JdgThreadFactory implements ThreadFactory {

    /** 线程序号（原字段 f1867a）。 */
    private volatile int index = 0;

    @Override
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, "jdg-" + this.index);
        thread.setDaemon(false);
        this.index = this.index + 1;
        return thread;
    }
}
