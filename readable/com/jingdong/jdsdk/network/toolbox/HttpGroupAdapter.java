package com.jingdong.jdsdk.network.toolbox;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import com.jd.framework.advertise.AdvChannelNetworkFetcher;
import com.jd.framework.network.JDNetworkHelper;
import com.jd.framework.network.filedown.JDFileDownloader;
import com.jd.framework.network.request.JDFileRequest;
import com.jd.framework.network.request.JDRequest;
import com.jd.sse.z;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.network.config.NetworkDispatchConfig;
import com.jingdong.jdsdk.network.config.RuntimeConfigHelper;
import com.jingdong.jdsdk.network.dispatch.NetworkDispatcher;
import com.jingdong.jdsdk.network.performance.Metrics;
import com.jingdong.sdk.oklog.OKLog;
import java.util.concurrent.ExecutorService;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/HttpGroupAdapter.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`DOWNLOAD_WITH_BLOCKING_QUEUE`、`DOWNLOAD_WITH_SYNC_CURRENT_THREAD`、`DOWNLOAD_WITH_SYNC_EXECUTE`、`DOWNLOAD_WITH_THREAD_POOL`。
 *
 * <h3>成员方法（20 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>proceedRequest</code></td><td>1</td></tr>
 * <tr><td>2</td><td>protected</td><td><code>setupParams</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>compareTo</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getHttpSetting</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>createJDRequest</code></td><td>3</td></tr>
 * <tr><td>7</td><td>private</td><td><code>dispatchRequest</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getRequestMerger</code></td><td>0</td></tr>
 * <tr><td>9</td><td>private</td><td><code>handleTaskWithStrategy</code></td><td>2</td></tr>
 * <tr><td>10</td><td>private</td><td><code>isApiRequest</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>shouldAbandonRequest</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>warmUpRequest</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>add</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>clearCache</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>execute</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>isCacheExpired</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>onRequestPrepared</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>runImmediate</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>syncExecute</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>warmUpRequest</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class HttpGroupAdapter extends HttpGroup {
    private static final String TAG = "HttpGroupAdapter";
    private static final JDJsonArrayRequestFactory sJDJsonArrayRequestFactory = new JDJsonArrayRequestFactory();
    private static final JDJsonRequestFactory sJDJsonRequestFactory = new JDJsonRequestFactory();
    private static final JDImageRequestFactory sJDImageRequestFactory = new JDImageRequestFactory();
    private static final JDFileRequestFactory sJDFileRequestFactory = new JDFileRequestFactory();
    private static final JDAdRequestFactory sJDAdRequestFactory = new JDAdRequestFactory();
    private static final JDSSERequestFactory sJDSSERequestFactory = new JDSSERequestFactory();
    private static final JDByteArrayRequestFactory sJDByteArrayRequestFactory = new JDByteArrayRequestFactory();
    private static final AdvChannelNetworkFetcher sJDAdvChannelNetworkFetcher = new AdvChannelNetworkFetcher();
    private static final RequestMerger sRequestMerger = new RequestMerger();

    public class AdRequestTask extends RequestTask {
        public AdRequestTask(HttpRequest httpRequest) {
            super(httpRequest);
        }

        @Override // com.jingdong.jdsdk.network.toolbox.HttpGroupAdapter.RequestTask
        public <T> void proceedRequest(JDRequest<T> jDRequest) {
            HttpGroupAdapter.sJDAdvChannelNetworkFetcher.fetch(jDRequest);
        }

        @Override // com.jingdong.jdsdk.network.toolbox.HttpGroupAdapter.RequestTask
        protected void setupParams(HttpRequest httpRequest) {
        }
    }

    public class AsyncRequestTask extends RequestTask {
        public AsyncRequestTask(HttpRequest httpRequest) {
            super(httpRequest);
        }

        @Override // com.jingdong.jdsdk.network.toolbox.HttpGroupAdapter.RequestTask
        public <T> void proceedRequest(JDRequest<T> jDRequest) {
            JDNetworkHelper.getGlobalJDRequestQueue().add(jDRequest);
        }
    }

    public class FileRequestTask extends RequestTask {
        public static final int DOWNLOAD_WITH_BLOCKING_QUEUE = 0;
        public static final int DOWNLOAD_WITH_SYNC_CURRENT_THREAD = 3;
        public static final int DOWNLOAD_WITH_SYNC_EXECUTE = 2;
        public static final int DOWNLOAD_WITH_THREAD_POOL = 1;
        final Context mContext;
        final int mDownloadMode;

        public FileRequestTask(int index, HttpRequest httpRequest) {
            super(httpRequest);
            this.mContext = JDHttpTookit.getEngine().getApplicationContext();
            this.mDownloadMode = index;
        }

        @Override // com.jingdong.jdsdk.network.toolbox.HttpGroupAdapter.RequestTask
        public <T> void proceedRequest(JDRequest<T> jDRequest) {
            JDFileDownloader jDFileDownloader = JDFileDownloader.getInstance(this.mContext);
            int index = this.mDownloadMode;
            if (index == 0) {
                jDFileDownloader.add((JDFileRequest) jDRequest);
                return;
            }
            if (index == 1) {
                jDFileDownloader.execute((JDFileRequest) jDRequest);
                return;
            }
            if (index == 2) {
                Process.setThreadPriority(19);
            } else if (index != 3) {
                return;
            }
            jDFileDownloader.syncExecute((JDFileRequest) jDRequest);
        }

        @Override // com.jingdong.jdsdk.network.toolbox.HttpGroupAdapter.RequestTask
        protected void setupParams(HttpRequest httpRequest) {
        }
    }

    public class ImmediateRequestTask extends RequestTask {
        public ImmediateRequestTask(HttpRequest httpRequest) {
            super(httpRequest);
        }

        @Override // com.jingdong.jdsdk.network.toolbox.HttpGroupAdapter.RequestTask
        public <T> void proceedRequest(JDRequest<T> jDRequest) {
            JDNetworkHelper.runImmediately(jDRequest);
        }
    }

    public abstract class RequestTask implements Comparable<RequestTask>, Runnable {
        protected final HttpRequest mHttpRequest;
        protected final HttpSetting mHttpSetting;

        /* JADX WARN: Code duplicated, block: B:17:0x0037 A[PHI: r0
          0x0037: PHI (r0v2 int) = (r0v1 int), (r0v4 int) binds: [B:8:0x0024, B:12:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:18:0x003b  */
        public RequestTask(HttpRequest httpRequest) {
            this.mHttpRequest = httpRequest;
            HttpSetting httpSetting = httpRequest.getHttpSetting();
            this.mHttpSetting = httpSetting;
            if (httpSetting.getType() == 0) {
                httpSetting.setType(HttpGroupAdapter.this.type);
            }
            if (httpSetting.getPriority() == 0) {
                int type = httpSetting.getType();
                int index = 500;
                if (type == 500) {
                    httpSetting.setPriority(index);
                } else if (type != 2000) {
                    index = 5000;
                    if (type == 5000) {
                        httpSetting.setPriority(index);
                    } else if (type == 1000 || type == 1001) {
                        httpSetting.setPriority(1000);
                    }
                } else {
                    httpSetting.setPriority(1000);
                }
            }
            if (httpSetting.isTopPriority()) {
                httpSetting.setPriority(10000);
            }
        }

        @Override // java.lang.Comparable
        public int compareTo(RequestTask requestTask) {
            return requestTask.getHttpSetting().getPriority() - this.mHttpSetting.getPriority();
        }

        public HttpSetting getHttpSetting() {
            return this.mHttpSetting;
        }

        public abstract <T> void proceedRequest(JDRequest<T> jDRequest);

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (OKLog.D) {
                    OKLog.d(HttpGroupAdapter.TAG, "RequestTask : " + this.mHttpSetting.getId() + ", with priority : " + this.mHttpSetting.getPriority() + ", url :" + this.mHttpSetting.getUrl() + " 进入执行网络分发线程池任务");
                }
                if (this.mHttpSetting.getMetrics() != null) {
                    this.mHttpSetting.getMetrics().startWrapRequestTime = System.currentTimeMillis();
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                HttpGroup.OnReadyListener onReadyListener = this.mHttpSetting.getOnReadyListener();
                if (onReadyListener != null) {
                    onReadyListener.onReady(this.mHttpSetting);
                    if (!this.mHttpSetting.isReady()) {
                        this.mHttpSetting.onError(new HttpError(new Exception(HttpError.EXCEPTION_MESSAGE_NO_READY)));
                        return;
                    }
                }
                if (HttpGroupAdapter.this.shouldAbandonRequest()) {
                    this.mHttpSetting.onError(new HttpError(new Exception("Network is forbidden before user allow the network connection tips.")));
                    return;
                }
                setupParams(this.mHttpRequest);
                String finalUrl = this.mHttpSetting.getFinalUrl();
                if (TextUtils.isEmpty(finalUrl)) {
                    finalUrl = this.mHttpSetting.getUrl();
                }
                if (OKLog.D) {
                    OKLog.d(HttpGroupAdapter.TAG, "id:" + this.mHttpSetting.getId() + "- ..url -->> " + finalUrl);
                    OKLog.d(HttpGroupAdapter.TAG, "id:" + this.mHttpSetting.getId() + "- ..isPost -->> " + this.mHttpSetting.isPost());
                    OKLog.d(HttpGroupAdapter.TAG, "id:" + this.mHttpSetting.getId() + "- ..cacheTime -->> " + this.mHttpSetting.getLocalFileCacheTime());
                }
                HttpGroupAdapter.this.onRequestPrepared();
                JDRequest jDRequestCreateJDRequest = HttpGroupAdapter.this.createJDRequest(this.mHttpRequest, this.mHttpSetting, finalUrl);
                if (OKLog.D && this.mHttpSetting.getType() == 500) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    OKLog.d(HttpGroupAdapter.TAG, "downloadExecute request startProceed: " + this.mHttpSetting.getUrl() + ",timeCost: " + jCurrentTimeMillis2);
                }
                if (this.mHttpSetting.getMetrics() != null) {
                    this.mHttpSetting.getMetrics().startQueueTime = System.currentTimeMillis();
                }
                proceedRequest(jDRequestCreateJDRequest);
            } catch (Throwable error2) {
                error2.printStackTrace();
            }
        }

        protected void setupParams(HttpRequest httpRequest) {
            Activity currentMyActivity;
            try {
                if (TextUtils.isEmpty(this.mHttpSetting.getCurrentPageName()) && (currentMyActivity = JDHttpTookit.getEngine().getAppProxy().getCurrentMyActivity()) != null) {
                    this.mHttpSetting.setCurrentPageName(currentMyActivity.toString());
                }
            } catch (Throwable unused) {
            }
            HttpSettingTool.setupParams(httpRequest);
            if (HttpGroupAdapter.this.getHttpGroupSetting().getHttpUiHelper() != null) {
                if (OKLog.D) {
                    OKLog.d("=======>", "tryEffect");
                }
                HttpGroupAdapter.this.getHttpGroupSetting().getHttpUiHelper().tryEffect(HttpGroupAdapter.this.httpGroupSetting, this.mHttpSetting);
            }
        }
    }

    public class SyncRequestTask extends RequestTask {
        public SyncRequestTask(HttpRequest httpRequest) {
            super(httpRequest);
        }

        @Override // com.jingdong.jdsdk.network.toolbox.HttpGroupAdapter.RequestTask
        public <T> void proceedRequest(JDRequest<T> jDRequest) {
            JDNetworkHelper.getGlobalJDRequestQueue().add(jDRequest);
        }
    }

    public HttpGroupAdapter(HttpGroupSetting httpGroupSetting) {
        super(httpGroupSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JDRequest createJDRequest(HttpRequest httpRequest, HttpSetting httpSetting, String text2) {
        if (httpSetting.getType() == 1000) {
            return sJDJsonRequestFactory.createJDRequest(this, httpRequest, httpSetting, text2);
        }
        if (httpSetting.getType() == 1001) {
            return sJDJsonArrayRequestFactory.createJDRequest(this, httpRequest, httpSetting, text2);
        }
        if (httpSetting.getType() == 2000) {
            return sJDByteArrayRequestFactory.createJDRequest(this, httpRequest, httpSetting, text2);
        }
        if (httpSetting.getType() == 5000) {
            return sJDImageRequestFactory.createJDRequest(this, httpRequest, httpSetting, text2);
        }
        if (httpSetting.getType() == 500) {
            return sJDFileRequestFactory.createJDRequest(this, httpRequest, httpSetting, text2);
        }
        if (httpSetting.getType() == 6002 || httpSetting.getType() == 6003 || httpSetting.getType() == 6004) {
            return sJDSSERequestFactory.createJDRequest(this, httpRequest, httpSetting, text2);
        }
        if (httpSetting.getType() == 6000 || httpSetting.getType() == 6001) {
            return sJDAdRequestFactory.createJDRequest(this, httpRequest, httpSetting, text2);
        }
        return null;
    }

    private HttpRequest dispatchRequest(HttpRequest httpRequest, HttpSetting httpSetting) {
        httpSetting.setHttpGroup(this);
        if (!httpSetting.isStartCoreRequest() && sRequestMerger.interceptAdjacentRequest(httpSetting)) {
            return httpRequest;
        }
        try {
            NetworkDispatcher.getInstance().dispatch(httpRequest);
        } catch (RuntimeException error11) {
            httpSetting.onError(new HttpError(error11));
        }
        return httpRequest;
    }

    public static RequestMerger getRequestMerger() {
        return sRequestMerger;
    }

    private HttpRequest handleTaskWithStrategy(HttpRequest httpRequest, HttpSetting httpSetting) {
        ExecutorService executorService;
        Runnable asyncRequestTask;
        try {
            if (JDHttpTookit.getEngine() != null) {
                if (httpSetting.getType() == 6000 || httpSetting.getType() == 6001) {
                    new AdRequestTask(httpRequest).run();
                } else {
                    if (httpSetting.getType() == 500) {
                        if (RuntimeConfigHelper.enableIsolateDownloadUnicon() && TextUtils.equals("Download_unitIcon", httpSetting.getReferer())) {
                            executorService = GlobalExecutorService.downloadDispatcherService();
                            asyncRequestTask = new FileRequestTask(2, httpRequest);
                        } else {
                            executorService = GlobalExecutorService.executorService();
                            asyncRequestTask = new FileRequestTask(0, httpRequest);
                        }
                    } else if (httpSetting.isStartCoreRequest()) {
                        executorService = GlobalExecutorService.startService();
                        asyncRequestTask = new AsyncRequestTask(httpRequest);
                    } else {
                        httpSetting.setHttpGroup(this);
                        if (sRequestMerger.interceptAdjacentRequest(httpSetting)) {
                            return httpRequest;
                        }
                        executorService = GlobalExecutorService.executorService();
                        asyncRequestTask = new AsyncRequestTask(httpRequest);
                    }
                    executorService.execute(asyncRequestTask);
                }
            }
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.e(TAG, "process request exception: " + error2);
            }
        }
        return httpRequest;
    }

    private boolean isApiRequest(HttpSetting httpSetting) {
        int type = httpSetting.getType();
        if (type == 0) {
            type = getHttpGroupSetting().getType();
        }
        return type == 1000 || type == 1001 || type == 2000 || type == 5000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean shouldAbandonRequest() {
        return JDHttpTookit.getEngine() == null || JDNetworkHelper.getGlobalJDRequestQueue() == null || !JDHttpTookit.getEngine().getNetworkControllerImpl().isAllowNetworkConnection();
    }

    public static void warmUpRequest() {
        sJDAdvChannelNetworkFetcher.preWarmRequest();
    }

    @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup
    public HttpRequest add(HttpSetting httpSetting) {
        httpSetting.setId(HttpGroup.httpIdCounter.incrementAndGet());
        httpSetting.startProcessTime = System.currentTimeMillis();
        HttpRequest httpRequest = new HttpRequest(httpSetting);
        if (JDHttpTookit.getEngine() == null) {
            if (OKLog.D) {
                OKLog.e(TAG, "网络库未初始化，丢弃该请求");
            }
            return httpRequest;
        }
        httpSetting.setMetrics(new Metrics());
        httpSetting.getMetrics().startDispatchTime = System.currentTimeMillis();
        if (isApiRequest(httpSetting) && NetworkDispatchConfig.isEnabled()) {
            return dispatchRequest(httpRequest, httpSetting);
        }
        RequestBiz fromBiz = httpSetting.getFromBiz();
        return (fromBiz == RequestBiz.APM || fromBiz == RequestBiz.JDMA) ? dispatchRequest(httpRequest, httpSetting) : handleTaskWithStrategy(httpRequest, httpSetting);
    }

    @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup
    public void clearCache(String text2) {
        if (JDNetworkHelper.getGlobalJDRequestQueue() == null || JDNetworkHelper.getGlobalJDRequestQueue().getCache() == null || JDNetworkHelper.getGlobalJDRequestQueue().getCache().get(text2) == null) {
            return;
        }
        JDNetworkHelper.getGlobalJDRequestQueue().getCache().remove(text2);
    }

    @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup
    public HttpRequest execute(HttpSetting httpSetting) {
        FileRequestTask fileRequestTask;
        httpSetting.setId(HttpGroup.httpIdCounter.incrementAndGet());
        httpSetting.startProcessTime = System.currentTimeMillis();
        HttpRequest httpRequest = new HttpRequest(httpSetting);
        if (JDHttpTookit.getEngine() == null) {
            if (OKLog.D) {
                OKLog.e(TAG, "网络库未初始化，丢弃该请求");
            }
            return httpRequest;
        }
        httpSetting.setMetrics(new Metrics());
        httpSetting.getMetrics().startDispatchTime = System.currentTimeMillis();
        if (JDHttpTookit.getEngine() != null) {
            if (httpSetting.isSyncDownloadOnCurrentThread() && Looper.myLooper() != Looper.getMainLooper()) {
                fileRequestTask = new FileRequestTask(3, httpRequest);
            } else if (httpSetting.isEnableDownloadNoDispatcher()) {
                fileRequestTask = new FileRequestTask(1, httpRequest);
            } else {
                GlobalExecutorService.executorService().execute(new FileRequestTask(1, httpRequest));
            }
            fileRequestTask.run();
        }
        return httpRequest;
    }

    @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup
    public boolean isCacheExpired(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return true;
        }
        return JDNetworkHelper.getGlobalJDRequestQueue().isCacheExpired(text2);
    }

    public void onRequestPrepared() {
        if (this.httpCount < 1) {
            onStart();
        }
        this.httpCount++;
    }

    @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup
    public HttpRequest runImmediate(HttpSetting httpSetting) {
        httpSetting.setId(HttpGroup.httpIdCounter.incrementAndGet());
        httpSetting.startProcessTime = System.currentTimeMillis();
        HttpRequest httpRequest = new HttpRequest(httpSetting);
        if (JDHttpTookit.getEngine() != null) {
            GlobalExecutorService.executorService().execute(new ImmediateRequestTask(httpRequest));
        }
        return httpRequest;
    }

    @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup
    public HttpResponse syncExecute(HttpSetting httpSetting) throws HttpError {
        if (OKLog.D) {
            OKLog.e(TAG, "开始发起同步请求, id:" + httpSetting.getId() + ",url:" + httpSetting.getUrl());
        }
        return NetworkSyncExecutor.newInstance().syncExecute(this, httpSetting);
    }

    @Deprecated
    public static void warmUpRequest(String text2, int index) {
        z.m();
    }
}
