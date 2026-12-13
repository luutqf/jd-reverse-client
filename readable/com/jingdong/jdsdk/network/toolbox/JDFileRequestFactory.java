package com.jingdong.jdsdk.network.toolbox;

import com.android.volley.LibType;
import com.jd.framework.network.JDResponse;
import com.jd.framework.network.JDResponseListener;
import com.jd.framework.network.file.JDFileGuider;
import com.jd.framework.network.file.JDFileResponseListener;
import com.jd.framework.network.request.JDFileRequest;
import com.jd.framework.network.request.JDRequest;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.network.config.RuntimeConfigHelper;
import com.jingdong.sdk.oklog.OKLog;
import java.io.File;
import java.io.InputStream;
import java.util.HashMap;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/JDFileRequestFactory.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`TAG`。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>protected</td><td><code>handleResponse</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onPause</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onProgress</code></td><td>2</td></tr>
 * <tr><td>4</td><td>private</td><td><code>convertFileGuiderToJDFileGuider</code></td><td>1</td></tr>
 * <tr><td>5</td><td>private</td><td><code>initFileRequest</code></td><td>4</td></tr>
 * <tr><td>6</td><td>public</td><td><code>createJDRequest</code></td><td>4</td></tr>
 * <tr><td>7</td><td>public</td><td><code>createResponseListener</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDFileRequestFactory extends AbstractJDRequestFactory {
    public static final String TAG = "JDFileRequestFactory";

    public static class JDFileResponseListenerImpl extends JDResponseBaseListener<File> implements JDFileResponseListener<File> {
        public JDFileResponseListenerImpl(HttpGroup httpGroup, HttpSetting httpSetting, HttpRequest httpRequest, JDRequest<File> jDRequest) {
            super(httpGroup, httpSetting, httpRequest, jDRequest);
        }

        @Override // com.jingdong.jdsdk.network.toolbox.JDResponseBaseListener
        protected void handleResponse(HttpResponse httpResponse, JDResponse<File> jDResponse) {
            httpResponse.setHeader(jDResponse.getHeaders());
            httpResponse.setHeaderFields(jDResponse.getHeaderFields());
            httpResponse.setStatusCode(jDResponse.getStatusCode());
            httpResponse.setDownloadViaSOA(jDResponse.isDownloadViaSOA());
            boolean zIsRetrieveInputStream = this.httpSetting.isRetrieveInputStream();
            Object data = jDResponse.getData();
            if (zIsRetrieveInputStream) {
                httpResponse.setInputStream((InputStream) data);
            } else {
                httpResponse.setSaveFile((File) data);
            }
        }

        @Override // com.jd.framework.network.file.JDFileResponseListener
        public void onPause() {
            this.httpSetting.onPause();
        }

        @Override // com.jd.framework.network.file.JDFileResponseListener
        public void onProgress(int index, int index12) {
            this.httpSetting.onProgress(index, index12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0044 A[PHI: r2
      0x0044: PHI (r2v1 int) = (r2v0 int), (r2v2 int), (r2v3 int) binds: [B:3:0x003b, B:5:0x003e, B:7:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    private JDFileGuider convertFileGuiderToJDFileGuider(FileGuider fileGuider) {
        JDFileGuider jDFileGuider = new JDFileGuider();
        jDFileGuider.setAvailableSize(fileGuider.getAvailableSize());
        jDFileGuider.setChildDirName(fileGuider.getChildDirName());
        jDFileGuider.setChildSndDirName(fileGuider.getChildSndDirName());
        jDFileGuider.setFileName(fileGuider.getFileName());
        jDFileGuider.setImmutable(fileGuider.isImmutable());
        jDFileGuider.setInternalType(fileGuider.getInternalType());
        jDFileGuider.setMode(fileGuider.getMode());
        int space = fileGuider.getSpace();
        int index = 1;
        if (space != 1) {
            index = 2;
            if (space != 2) {
                index = 3;
                if (space == 3) {
                    jDFileGuider.setSpace(index);
                }
            } else {
                jDFileGuider.setSpace(index);
            }
        } else {
            jDFileGuider.setSpace(index);
        }
        jDFileGuider.setTotalSize(fileGuider.getTotalSize());
        return jDFileGuider;
    }

    private void initFileRequest(HttpRequest httpRequest, HttpSetting httpSetting, JDFileRequest jDFileRequest, JDResponseListener jDResponseListener) {
        jDFileRequest.setResponseListener((JDFileResponseListener<File>) jDResponseListener);
        jDFileRequest.setSequence(httpSetting.getId());
        jDFileRequest.setMetrics(httpSetting.getMetrics());
        FileGuider savePath = httpSetting.getSavePath();
        jDFileRequest.setRetrieveInputStreamFlag(httpSetting.isRetrieveInputStream());
        if (!jDFileRequest.isRetrieveInputStream()) {
            jDFileRequest.setSavePath(convertFileGuiderToJDFileGuider(savePath));
        }
        jDFileRequest.setBreakpointTransmission(httpSetting.isBreakpointTransmission());
        jDFileRequest.setConnectTimeoutMs(httpSetting.getConnectTimeout());
        jDFileRequest.setReadTimeoutMs(httpSetting.getReadTimeout());
        jDFileRequest.setStartPosBreakpointTransmission(httpSetting.getStartPosBreakpointTransmission());
        httpRequest.setJDFileRequest(jDFileRequest);
        jDFileRequest.setMaxNumRetries(httpSetting.getAttempts() - 1);
        jDFileRequest.setAttemptsTime(httpSetting.getAttemptsTime());
        jDFileRequest.setNoAttempts(httpSetting.isNoAttempts());
        jDFileRequest.setTopPriority(httpSetting.isTopPriority());
        jDFileRequest.setQueryParam(httpSetting.getQueryParam());
        jDFileRequest.setPriority(convertPriorityToJDRequestPriority(httpSetting.getPriority()));
        jDFileRequest.setExclusiveTask(httpSetting.isExclusiveTask());
        jDFileRequest.setDownloadBundleFromProvidedPage(httpSetting.isDownloadBundleFromProvidedPage());
        jDFileRequest.setCdnDownloadTimeout(httpSetting.getCdnDownloadTimeout());
        jDFileRequest.setSoaDownloadTimeout(httpSetting.getSoaDownloadTimeout());
        jDFileRequest.setDownloadOnlyUseSoa(httpSetting.isDownloadOnlyUseSoa());
        HashMap map = new HashMap();
        map.putAll(JDHttpTookit.getEngine().getStatInfoConfigImpl().getUniformHeaderField(false, httpSetting.isEnableEncryptTransmission()));
        map.putAll(httpSetting.getHeaderMap());
        jDFileRequest.setHeader(map);
        jDFileRequest.setUseDomainName(!JDHttpTookit.getEngine().getHttpDnsControllerImpl().isOpenDnsControl());
        jDFileRequest.setIgnoreCharset(httpSetting.isIgnoreCharset());
        jDFileRequest.setIgnoreRedirect(httpSetting.isIgnoreRedirect());
        jDFileRequest.setEnableDownloadUsingSoa(httpSetting.enableDownloadUsingSoa());
        jDFileRequest.setEnableDownloadUsingTurbo(httpSetting.isEnableDownloadUsingTurbo());
        jDFileRequest.setUseHttpDns(httpSetting.isEnableHttpDns());
        jDFileRequest.setEnableEquivalentDomain(httpSetting.isEnableEquivalentDomain());
        jDFileRequest.setNetLibType(RuntimeConfigHelper.isUseOkhttp() ? LibType.type_okhttp : LibType.type_http_url_connection);
        jDFileRequest.setHighPriorityDownloadTask(httpSetting.isHighPriorityDownloadTask());
        jDFileRequest.setEnableTempFileDownload(httpSetting.isEnableTempFileDownload());
        jDFileRequest.setSkipDefaultAcceptEncoding(httpSetting.isSkipDefaultAcceptEncoding());
    }

    @Override // com.jingdong.jdsdk.network.toolbox.AbstractJDRequestFactory
    public JDRequest createJDRequest(HttpGroup httpGroup, HttpRequest httpRequest, HttpSetting httpSetting, String text) {
        if (OKLog.D) {
            OKLog.d(TAG, "downFile:id:" + httpSetting.getId() + ",url:" + text);
        }
        JDFileRequest jDFileRequest = new JDFileRequest(text);
        initFileRequest(httpRequest, httpSetting, jDFileRequest, createResponseListener(httpGroup, httpSetting, httpRequest, jDFileRequest));
        return jDFileRequest;
    }

    @Override // com.jingdong.jdsdk.network.toolbox.AbstractJDRequestFactory
    public JDResponseListener createResponseListener(HttpGroup httpGroup, HttpSetting httpSetting, HttpRequest httpRequest, JDRequest jDRequest) {
        return new JDFileResponseListenerImpl(httpGroup, httpSetting, httpRequest, jDRequest);
    }
}
