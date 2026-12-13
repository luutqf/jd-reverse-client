package com.jingdong.jdsdk.network.toolbox;

import com.jingdong.jdsdk.utils.NetUtils;
import com.jingdong.jdsdk.utils.LazyFeatureProvider;
import com.jingdong.sdk.threadpool.ThreadManager;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * 全局线程池集合（原混淆类 {@code com.jingdong.jdsdk.network.toolbox.GlobalExecutorService}，
 * 177 行）。
 *
 * <p>京东网络层全部线程池的静态持有者（每个池懒加载 + allowCoreThreadTimeOut）：
 * <ul>
 *   <li>downloadDispatcherService：下载调度池（2 线程，PriorityBlockingQueue）；</li>
 *   <li>downloadThreadPool / downloadIOThreadPool：文件下载/落盘（64 位按 CPU 核数 min 20）；</li>
 *   <li>dynamicThreadPool：动态任务池；</li>
 *   <li>executorService：HttpGroupAdapter 请求池（PriorityBlockingQueue）；</li>
 *   <li>lightExecutorService：轻量任务池（32 位回退 ThreadManager）；</li>
 *   <li>newCachedThreadPool：极端场景缓存池（SynchronousQueue）；</li>
 *   <li>startService：启动阶段池（prestartAllCoreThreads）。</li>
 * </ul>
 *
 * <p>命名模式：`*Holder` 内部类持有 ThreadPoolExecutor，静态块初始化。
 */
public class GlobalExecutorService {

    private static class DownloadDispatcherExecutorServiceHolder {
        public static ThreadPoolExecutor executorService;

        static {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, Integer.MAX_VALUE, 5L, TimeUnit.SECONDS, new PriorityBlockingQueue(), error.b("DownloadDispatcher", 3, false));
            executorService = threadPoolExecutor;
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        }

        private DownloadDispatcherExecutorServiceHolder() {
        }
    }

    private static class DownloadExecutorServiceHolder {
        private static final int DEFAULT_DOWNLOAD_POOL_SIZE = 3;
        public static ThreadPoolExecutor downloadExecutorService;

        static {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(NetUtils.is64Bit() ? Math.min(Runtime.getRuntime().availableProcessors(), 20) : 3, Integer.MAX_VALUE, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), error.c("JDFileDownloader-Critical", false));
            downloadExecutorService = threadPoolExecutor;
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        }

        private DownloadExecutorServiceHolder() {
        }
    }

    private static class DownloadIOExecutorServiceHolder {
        private static final int DEFAULT_DOWNLOAD_POOL_SIZE = 3;
        public static ThreadPoolExecutor downloadIOExecutorService;

        static {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(NetUtils.is64Bit() ? Math.min(Runtime.getRuntime().availableProcessors(), 20) : 3, Integer.MAX_VALUE, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), error.c("JDFileDownloader-WriteDisk", false));
            downloadIOExecutorService = threadPoolExecutor;
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        }

        private DownloadIOExecutorServiceHolder() {
        }
    }

    private static class DynamicExecutorServiceHolder {
        private static final int DEFAULT_CORE_POOL_SIZE = 3;
        public static ThreadPoolExecutor dynamicExecutorService;

        static {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(NetUtils.is64Bit() ? Math.min(Runtime.getRuntime().availableProcessors(), 20) : 3, Integer.MAX_VALUE, 5L, TimeUnit.SECONDS, new LinkedBlockingDeque(), error.c("JDFileDownloader-Dynamic", false));
            dynamicExecutorService = threadPoolExecutor;
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        }

        private DynamicExecutorServiceHolder() {
        }
    }

    private static class ExecutorServiceHolder {
        private static final int DEFAULT_POOL_SIZE = 5;
        public static ThreadPoolExecutor executorService;

        static {
            executorService = new ThreadPoolExecutor(NetUtils.is64Bit() ? Math.min(Runtime.getRuntime().availableProcessors(), 20) : 5, Integer.MAX_VALUE, 5L, TimeUnit.SECONDS, new PriorityBlockingQueue(), error.c("HttpGroupAdapter", false));
        }

        private ExecutorServiceHolder() {
        }
    }

    private static class LightExecutorServiceHolder {
        private static final int LIGHT_DEFAULT_CORE_POOL_SIZE = 4;
        public static ThreadPoolExecutor lightThreadExecutorService;

        static {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(NetUtils.is64Bit() ? Math.min(Runtime.getRuntime().availableProcessors(), 20) : 4, Integer.MAX_VALUE, 3L, TimeUnit.SECONDS, new LinkedBlockingQueue(), error.c("NetLightExecThread", false));
            lightThreadExecutorService = threadPoolExecutor;
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        }

        private LightExecutorServiceHolder() {
        }
    }

    private static class NewCachedThreadPoolHolder {
        public static ThreadPoolExecutor newCachedThreadPool;

        static {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 5L, TimeUnit.SECONDS, new SynchronousQueue(), error.c("JDFileDownloader-Extreme", false));
            newCachedThreadPool = threadPoolExecutor;
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        }

        private NewCachedThreadPoolHolder() {
        }
    }

    private static class StartServiceHolder {
        public static ThreadPoolExecutor executorService;

        static {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, Integer.MAX_VALUE, 5L, TimeUnit.SECONDS, new PriorityBlockingQueue(), error.a("HttpGroupStart", false));
            executorService = threadPoolExecutor;
            threadPoolExecutor.prestartAllCoreThreads();
            executorService.allowCoreThreadTimeOut(true);
        }

        private StartServiceHolder() {
        }
    }

    public static ExecutorService downloadDispatcherService() {
        return DownloadDispatcherExecutorServiceHolder.executorService;
    }

    public static ExecutorService downloadIOThreadPool() {
        return DownloadIOExecutorServiceHolder.downloadIOExecutorService;
    }

    public static ExecutorService downloadThreadPool() {
        return DownloadExecutorServiceHolder.downloadExecutorService;
    }

    public static ExecutorService dynamicThreadPool() {
        return DynamicExecutorServiceHolder.dynamicExecutorService;
    }

    public static ExecutorService executorService() {
        return ExecutorServiceHolder.executorService;
    }

    public static ExecutorService lightExecutorService() {
        return !NetUtils.is64Bit() ? ThreadManager.getExecutor(1) : LightExecutorServiceHolder.lightThreadExecutorService;
    }

    public static ExecutorService newCachedThreadPool() {
        return NewCachedThreadPoolHolder.newCachedThreadPool;
    }

    public static ExecutorService startService() {
        return StartServiceHolder.executorService;
    }
}
