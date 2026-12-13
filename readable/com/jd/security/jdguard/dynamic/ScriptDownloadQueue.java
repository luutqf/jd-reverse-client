package com.jd.security.jdguard.dynamic;

import java.io.File;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.locks.ReentrantLock;

/**
 * 脚本下载队列（原混淆类 {@code ns.b}）。
 *
 * <p>负责 JEN 脚本的异步下载：
 * <ul>
 *   <li>任务去重：key = `(url + 目标文件路径).hashCode()`；</li>
 *   <li>队列 + 锁保证串行取出；</li>
 *   <li>提交到 JDG 调度器执行 {@code vs.a.d(url, file, callback)}（downloadFile）；</li>
 *   <li>重复提交时回调 onFailed("下载任务已经在排队了，不必重复提交")。</li>
 * </ul>
 *
 * <p>调用方：{@code ls.g}（ScriptPolicyHandler）下载加密脚本。

 * <p><b>版本说明</b>：本文件为第 90 号早期语义化版本（原类 ns.b），
 * 最新/完整版见 {@code readable/ns/DownloadTaskQueue.java}（#271）。
 */
public class ScriptDownloadQueue {

    /** 待下载任务队列（原 field63622）。 */
    private final ConcurrentLinkedQueue<DownloadTask> queue = new ConcurrentLinkedQueue<>();

    /** 去重任务 key 集合（原 field63623）。 */
    private final Set<String> pendingKeys = new HashSet<>();

    /** 队列锁（原 field63624）。 */
    private final ReentrantLock lock = new ReentrantLock();

    /** 下载回调（原接口 ns.b$a）。 */
    public interface DownloadCallback extends vs.JdgReportNetty.ReportCallback {
    }

    /** 单下载任务（原内部类 ns.b$b）。 */
    private static class DownloadTask {
        private final String url;      // 原 field63625
        private final File target;     // 原 field63626
        private final String key;      // 原 field63627
        private final DownloadCallback callback; // 原 field63628

        DownloadTask(String url, File target, DownloadCallback callback) {
            this.url = url;
            this.target = target;
            this.callback = callback;
            this.key = makeKey(url, target.getAbsolutePath());
        }

        private static String makeKey(String url, String path) {
            return String.valueOf((url + path).hashCode());
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return this.key.equals(((DownloadTask) obj).key);
        }

        @Override
        public int hashCode() {
            return this.key.hashCode();
        }
    }

    /** 单例持有者（原内部类 ns.b$c）。 */
    private static final class Holder {
        static final ScriptDownloadQueue INSTANCE = new ScriptDownloadQueue();
    }

    /** 单例（原方法 c）。 */
    public static ScriptDownloadQueue getInstance() {
        return Holder.INSTANCE;
    }

    /** 取出并执行一个下载任务（原方法 d）。 */
    private void runNext() {
        this.lock.lock();
        DownloadTask task;
        try {
            task = this.queue.poll();
        } finally {
            this.lock.unlock();
        }
        if (task == null) {
            return;
        }
        try {
            vs.JdgReportNetty.downloadFile(task.url, task.target, task.callback);
            this.lock.lock();
            try {
                this.pendingKeys.remove(task.key);
            } finally {
                this.lock.unlock();
            }
        } catch (Throwable error2) {
            this.lock.lock();
            try {
                this.pendingKeys.remove(task.key);
                throw error2;
            } finally {
                this.lock.unlock();
            }
        }
    }

    /** 提交下载任务（原方法 b）。 */
    public void getTask(String url, File target, ExecutorService executor, DownloadCallback callback) {
        DownloadTask task = new DownloadTask(url, target, callback);
        this.lock.lock();
        try {
            if (!this.pendingKeys.contains(task.key)) {
                this.queue.offer(task);
                this.pendingKeys.add(task.key);
                if (executor != null) {
                    executor.submit(new Runnable() {
                        @Override
                        public void run() {
                            runNext();
                        }
                    });
                }
            } else if (callback != null) {
                callback.onFailed("下载任务已经在排队了，不必重复提交");
            }
        } finally {
            this.lock.unlock();
        }
    }
}
