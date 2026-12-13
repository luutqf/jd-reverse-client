package com.jd.security.jdguard.dynamic;

import java.io.File;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.locks.ReentrantLock;

/**
 * 下载任务队列（原混淆类 {@code ns.b}，130 行）。
 *
 * <p>JDG 脚本/配置下载的**去重队列**：
 * <ul>
 *   <li>{@link #getTask2(String,File,ExecutorService,DownloadCallback)}：提交下载任务
 *       （相同 (url+filePath) 已在队列/执行中则拒绝并回调 onFailed）；</li>
 *   <li>{@link #getTask()}：取任务执行 `vs.a.d(url, file, callback)`，执行后移除去重标记；</li>
 *   <li>去重键：`(url + file.absolutePath).hashCode()`。</li>
 * </ul>
 *
 * <p>线程安全：ReentrantLock + ConcurrentLinkedQueue + HashSet。
 *
 * <p>可读化说明：原字段 field63622…field63624、内部类 C1230b/c、方法 b/c/d/e 已语义化。
 */
public class DownloadTaskQueue {

    /** 待执行队列（原 field63622）。 */
    private final ConcurrentLinkedQueue<DownloadTask> queue = new ConcurrentLinkedQueue<>();

    /** 去重键集合（原 field63623）。 */
    private final Set<String> pendingKeys = new HashSet<>();

    /** 锁（原 field63624）。 */
    private final ReentrantLock lock = new ReentrantLock();

    /** 下载回调（原接口 a）。 */
    public interface DownloadCallback extends vs.a.d {
    }

    /** 下载任务（原内部类 C1230b）。 */
    private static class DownloadTask {
        private final String url;
        private final File file;
        private final String key;
        private final DownloadCallback callback;

        DownloadTask(String url, File file, DownloadCallback callback) {
            this.url = url;
            this.file = file;
            this.callback = callback;
            this.key = String.valueOf((url + file.getAbsolutePath()).hashCode());
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DownloadTask)) {
                return false;
            }
            return this.key.equals(((DownloadTask) obj).key);
        }

        @Override
        public int hashCode() {
            return this.key.hashCode();
        }
    }

    /** 单例持有（原内部类 c）。 */
    private static final class Holder {
        static final DownloadTaskQueue INSTANCE = new DownloadTaskQueue();
    }

    /** 单例（原方法 c）。 */
    public static DownloadTaskQueue getInstance() {
        return Holder.INSTANCE;
    }

    /** 执行队首任务（原方法 d）。 */
    private void getTask() {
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
            vs.a.d(task.url, task.file, task.callback);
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

    /** 提交任务（原方法 b）：重复提交回调 onFailed。 */
    public void getTask2(String url, File file, ExecutorService executor,
                  DownloadCallback callback) {
        DownloadTask task = new DownloadTask(url, file, callback);
        this.lock.lock();
        try {
            if (!this.pendingKeys.contains(task.key)) {
                this.queue.offer(task);
                this.pendingKeys.add(task.key);
                if (executor != null) {
                    executor.submit(new Runnable() {
                        @Override
                        public void run() {
                            getTask();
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
