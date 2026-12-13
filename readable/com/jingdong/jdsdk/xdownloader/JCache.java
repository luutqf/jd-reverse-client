package com.jingdong.jdsdk.xdownloader;

import android.text.TextUtils;
import com.jd.framework.json.JDJSONObject;
import com.jingdong.jdsdk.xdownloader.protocol.IJCacheCore;
import com.jingdong.jdsdk.xdownloader.protocol.PreDownloadProtocol;
import com.jingdong.jdsdk.xdownloader.protocol.ResourceRequest;
import com.jingdong.jdsdk.xdownloader.protocol.ResourceResponse;
import com.jingdong.jdsdk.xdownloader.protocol.TaskEntry;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import je0.n;
import je0.o;

/**
 * 逆向注释：`com/jingdong/jdsdk/xdownloader/JCache.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`TAG`。
 *
 * <h3>成员方法（30 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>convertResourceConfig</code></td><td>2</td></tr>
 * <tr><td>2</td><td>private</td><td><code>fillNativeFileInfo</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getKmpEnable</code></td><td>0</td></tr>
 * <tr><td>5</td><td>private</td><td><code>invalidRequestResponse</code></td><td>0</td></tr>
 * <tr><td>6</td><td>private</td><td><code>logRoute</code></td><td>2</td></tr>
 * <tr><td>7</td><td>private</td><td><code>shouldUseKmp</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>clearResource</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>downloadBatchTask</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>downloadResourceForPriority</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>downloadResourceForScene</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getAppDependency</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>getDownloadProtocolMap</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>getPerfReporter</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>getResource</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>isValidResource</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>notifyAppLifecycleChange</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>notifyOnConfigFetched</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>notifyOnHotDownload</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>preLoadConfig</code></td><td>0</td></tr>
 * <tr><td>21</td><td>public</td><td><code>queryResourceInfo</code></td><td>1</td></tr>
 * <tr><td>22</td><td>public</td><td><code>refreshMobileConfig</code></td><td>0</td></tr>
 * <tr><td>23</td><td>public</td><td><code>registerProtocol</code></td><td>1</td></tr>
 * <tr><td>24</td><td>public</td><td><code>requestHotfix</code></td><td>1</td></tr>
 * <tr><td>25</td><td>public</td><td><code>requestPreDownload</code></td><td>0</td></tr>
 * <tr><td>26</td><td>public</td><td><code>requestSceneDownload</code></td><td>0</td></tr>
 * <tr><td>27</td><td>public</td><td><code>setAppDependency</code></td><td>1</td></tr>
 * <tr><td>28</td><td>public</td><td><code>setKmpLoggerForceEnabled</code></td><td>1</td></tr>
 * <tr><td>29</td><td>public</td><td><code>setPerfReporter</code></td><td>1</td></tr>
 * <tr><td>30</td><td>public</td><td><code>getResource</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JCache implements IJCacheCore {
    public static final String TAG = "JCache";
    private IAppDependency mAppDependency;
    private final Map<String, PreDownloadProtocol> mDownloadProtocolMap;
    private final n mDownloaderImpl;
    private o mPerfReporter;

    private static class Holder {
        private static final JCache INSTANCE = new JCache();

        private Holder() {
        }
    }

    public interface IAppDependency {
        void requestResourceDetail(String text2, String text22, String text3, JDJSONObject jDJSONObject, String text4, String text5, IRequestResult iRequestResult);

        String stage2Priority(int index);
    }

    public interface ICallback {
        void onFetch(ResourceResponse resourceResponse);
    }

    public interface IRequestResult {
        void onResult(boolean flag, TaskEntry taskEntry, String text2);
    }

    private JCache() {
        this.mDownloaderImpl = new n(this);
        this.mDownloadProtocolMap = new ConcurrentHashMap();
    }

    public static Map<String, String> convertResourceConfig(Map<Object, Object> map) {
        return le0.a.k(map);
    }

    private static TaskEntry fillNativeFileInfo(TaskEntry taskEntry) {
        if (taskEntry == null) {
            return null;
        }
        taskEntry.completeFileMetadata();
        return taskEntry;
    }

    public static JCache getInstance() {
        return Holder.INSTANCE;
    }

    public static boolean getKmpEnable() {
        return le0.c.h();
    }

    private static ResourceResponse invalidRequestResponse() {
        return new ResourceResponse(false, false, null, null, new IllegalArgumentException("request is null"));
    }

    private static void logRoute(ResourceRequest resourceRequest, boolean flag) {
        if (NativeUnifiedResourceLoader.booleanField17) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("[资源请求] 路由 route=");
            sb2.append(flag ? "kmp" : "native");
            sb2.append(" biz=");
            sb2.append(resourceRequest != null ? resourceRequest.getRequestType() : null);
            sb2.append(" mode=");
            sb2.append(resourceRequest != null ? resourceRequest.getCacheMode() : null);
            sb2.append(" microApp=");
            sb2.append(resourceRequest != null ? resourceRequest.getMicroApp() : null);
            sb2.append(" version=");
            sb2.append(resourceRequest != null ? resourceRequest.getVersion() : null);
            sb2.append(" hasUrl=");
            sb2.append((resourceRequest == null || TextUtils.isEmpty(resourceRequest.getUrl())) ? false : true);
            NativeUnifiedResourceLoader.getAByString(TAG, sb2.toString());
        }
    }

    private static boolean shouldUseKmp(ResourceRequest resourceRequest) {
        return (!getKmpEnable() || resourceRequest == null || le0.a.c(resourceRequest.getRequestType()) == null) ? false : true;
    }

    void clearNativeResource(ResourceRequest resourceRequest) {
        this.mDownloaderImpl.clearResource(resourceRequest);
    }

    @Override // com.jingdong.jdsdk.xdownloader.protocol.IJCacheCore
    public void clearResource(ResourceRequest resourceRequest) {
        if (resourceRequest == null) {
            return;
        }
        if (shouldUseKmp(resourceRequest)) {
            le0.c.b(resourceRequest);
        } else {
            this.mDownloaderImpl.clearResource(resourceRequest);
        }
    }

    @Override // com.jingdong.jdsdk.xdownloader.protocol.IJCacheCore
    public void downloadBatchTask(List<TaskEntry> list) {
        this.mDownloaderImpl.downloadBatchTask(list);
    }

    public void downloadResourceForPriority(int index) {
        if (getKmpEnable()) {
            le0.c.c(index);
        }
    }

    public void downloadResourceForScene(String text2) {
        if (getKmpEnable()) {
            le0.c.d(text2);
        }
    }

    public IAppDependency getAppDependency() {
        return this.mAppDependency;
    }

    public Map<String, PreDownloadProtocol> getDownloadProtocolMap() {
        return this.mDownloadProtocolMap;
    }

    ResourceResponse getNativeResource(ResourceRequest resourceRequest) {
        return this.mDownloaderImpl.getResource(resourceRequest);
    }

    public o getPerfReporter() {
        return this.mPerfReporter;
    }

    @Override // com.jingdong.jdsdk.xdownloader.protocol.IJCacheCore
    public ResourceResponse getResource(ResourceRequest resourceRequest) {
        if (resourceRequest == null) {
            return invalidRequestResponse();
        }
        logRoute(resourceRequest, getKmpEnable());
        return shouldUseKmp(resourceRequest) ? le0.c.f(resourceRequest) : this.mDownloaderImpl.getResource(resourceRequest);
    }

    boolean isNativeResourceValid(ResourceRequest resourceRequest) {
        return this.mDownloaderImpl.isValidResource(resourceRequest);
    }

    @Override // com.jingdong.jdsdk.xdownloader.protocol.IJCacheCore
    public boolean isValidResource(ResourceRequest resourceRequest) {
        if (resourceRequest == null) {
            return false;
        }
        return shouldUseKmp(resourceRequest) ? le0.c.i(resourceRequest) : this.mDownloaderImpl.isValidResource(resourceRequest);
    }

    public void notifyAppLifecycleChange(int index) {
        this.mDownloaderImpl.F(index);
    }

    public void notifyOnConfigFetched(String text2) {
        this.mDownloaderImpl.G(text2);
    }

    public void notifyOnHotDownload(String text2) {
        this.mDownloaderImpl.H(text2);
    }

    public void preLoadConfig() {
        this.mDownloaderImpl.l();
    }

    TaskEntry queryNativeResourceInfo(ResourceRequest resourceRequest) {
        return this.mDownloaderImpl.queryResourceInfo(resourceRequest);
    }

    @Override // com.jingdong.jdsdk.xdownloader.protocol.IJCacheCore
    public TaskEntry queryResourceInfo(ResourceRequest resourceRequest) {
        if (resourceRequest == null) {
            return null;
        }
        return shouldUseKmp(resourceRequest) ? le0.c.k(resourceRequest) : fillNativeFileInfo(this.mDownloaderImpl.queryResourceInfo(resourceRequest));
    }

    public void refreshMobileConfig() {
        if (getKmpEnable()) {
            le0.c.l();
        }
    }

    public void registerProtocol(PreDownloadProtocol preDownloadProtocol) {
        if (preDownloadProtocol == null) {
            return;
        }
        String bizCode = preDownloadProtocol.getBizCode();
        if (TextUtils.isEmpty(bizCode)) {
            return;
        }
        this.mDownloadProtocolMap.put(bizCode, preDownloadProtocol);
    }

    public void requestHotfix(String text2) {
        if (getKmpEnable()) {
            le0.c.m(text2);
        }
    }

    public void requestPreDownload() {
        if (getKmpEnable()) {
            le0.c.n();
        }
    }

    public void requestSceneDownload() {
        if (getKmpEnable()) {
            le0.c.o();
        }
    }

    public void setAppDependency(IAppDependency iAppDependency) {
        this.mAppDependency = iAppDependency;
    }

    public void setKmpLoggerForceEnabled(boolean flag) {
        if (getKmpEnable()) {
            le0.c.p(flag);
        }
    }

    public void setPerfReporter(o oVar) {
        this.mPerfReporter = oVar;
    }

    ResourceResponse getNativeResource(ResourceRequest resourceRequest, ICallback iCallback) {
        return this.mDownloaderImpl.getResource(resourceRequest, iCallback);
    }

    @Override // com.jingdong.jdsdk.xdownloader.protocol.IJCacheCore
    public ResourceResponse getResource(ResourceRequest resourceRequest, ICallback iCallback) {
        if (resourceRequest != null) {
            logRoute(resourceRequest, getKmpEnable());
            return shouldUseKmp(resourceRequest) ? le0.c.e(resourceRequest, iCallback) : this.mDownloaderImpl.getResource(resourceRequest, iCallback);
        }
        ResourceResponse resourceResponseInvalidRequestResponse = invalidRequestResponse();
        if (iCallback != null) {
            iCallback.onFetch(resourceResponseInvalidRequestResponse);
        }
        return resourceResponseInvalidRequestResponse;
    }
}
