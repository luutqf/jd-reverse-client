package com.jingdong.jdsdk.network.toolbox;

import android.text.TextUtils;
import com.android.volley.Cache;
import com.android.volley.VolleyLog;
import com.jd.framework.json.JDJSON;
import com.jd.framework.network.JDNetworkHelper;
import com.jd.framework.network.JDResponse;
import com.jd.framework.network.JDResponseListener;
import com.jd.framework.network.error.JDCacheMissError;
import com.jd.framework.network.error.JDError;
import com.jd.framework.network.error.JDFileDownloadError;
import com.jd.framework.network.error.JDHttpsError;
import com.jd.framework.network.error.JDIpError;
import com.jd.framework.network.error.JDJsonExceptionError;
import com.jd.framework.network.impl.BizInterceptor;
import com.jd.framework.network.request.JDRequest;
import com.jd.framework.network.toolbox.JDNetExceptionReporter;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.network.config.InternalConfiguration;
import com.jingdong.jdsdk.network.config.RuntimeConfigHelper;
import com.jingdong.jdsdk.network.performance.NetPerformanceReporter;
import com.jingdong.jdsdk.network.utils.JDNetworkConstant;
import com.jingdong.sdk.oklog.OKLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/JDResponseBaseListener.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`TAG`。
 *
 * <h3>成员方法（16 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>finalHandleError</code></td><td>1</td></tr>
 * <tr><td>2</td><td>private</td><td><code>removeCachedResponse</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>retry</code></td><td>0</td></tr>
 * <tr><td>4</td><td>private</td><td><code>shouldPopRespHeader</code></td><td>1</td></tr>
 * <tr><td>5</td><td>private</td><td><code>shouldRetry</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>configureDispatch</code></td><td>4</td></tr>
 * <tr><td>7</td><td>protected</td><td><code>handleResponse</code></td><td>2</td></tr>
 * <tr><td>8</td><td>protected</td><td><code>handlerError</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>reTry</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>sendError</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>onCancel</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>onStart</code></td><td>0</td></tr>
 * <tr><td>15</td><td>protected</td><td><code>reportBusinessLayerException</code></td><td>1</td></tr>
 * <tr><td>16</td><td>protected</td><td><code>reportNetworkLayerException</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public abstract class JDResponseBaseListener<T> implements JDResponseListener<T> {
    public static final String TAG = "JDResponseBaseListener";
    private volatile Cache dispatchCache;
    private volatile Runnable dispatchComplete;
    private volatile Runnable dispatchDialogRetry;
    private volatile Runnable dispatchRetry;
    protected HttpGroup httpGroup;
    protected HttpRequest httpRequest;
    protected HttpSetting httpSetting;
    protected JDRequest<T> jdRequest;
    protected boolean isReTry = false;
    private final AtomicBoolean dispatchCancelDelivered = new AtomicBoolean();

    public JDResponseBaseListener(HttpGroup httpGroup, HttpSetting httpSetting, HttpRequest httpRequest, JDRequest<T> jDRequest) {
        this.httpGroup = httpGroup;
        this.httpSetting = httpSetting;
        this.httpRequest = httpRequest;
        this.jdRequest = jDRequest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finalHandleError(HttpError httpError) {
        if (httpError != null && httpError.getMetrics() != null) {
            httpError.getMetrics().deliverResponseEnd = System.currentTimeMillis();
        }
        if (this.httpSetting.getType() == 500) {
            NetPerformanceReporter.reportDownloadPerfData(false, this.httpSetting.getUrl(), null, httpError);
        }
        HttpGroupAdapter.getRequestMerger().interceptAdjacentError(this.httpSetting, httpError);
        if (this.dispatchComplete != null) {
            this.dispatchComplete.run();
        }
        this.httpSetting.onError(httpError);
    }

    private void removeCachedResponse() {
        Cache cache = this.dispatchCache;
        if (cache == null) {
            cache = JDNetworkHelper.getGlobalJDRequestQueue().getCache();
        }
        cache.remove(this.httpSetting.getMd5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void retry() {
        this.isReTry = true;
        if (this.dispatchRetry != null) {
            this.dispatchRetry.run();
        } else {
            JDNetworkHelper.getGlobalJDRequestQueue().add(this.jdRequest);
        }
    }

    private boolean shouldPopRespHeader(HttpSetting httpSetting) {
        if (JDHttpTookit.getEngine().getGatewayRespHeaderListener() == null || TextUtils.isEmpty(httpSetting.getHost())) {
            return false;
        }
        if (VolleyLog.DEBUG) {
            return httpSetting.getHost().contains("api.m.jd.care") || httpSetting.getHost().contains(InternalConfiguration.UNIFORM_HOST);
        }
        return httpSetting.getHost().contains(InternalConfiguration.UNIFORM_HOST);
    }

    private boolean shouldRetry(HttpError httpError) {
        if (httpError != null && (httpError.getErrorCode() == 55 || httpError.getErrorCode() == 5)) {
            return false;
        }
        try {
            List<String> codeNoRetryList = RuntimeConfigHelper.getCodeNoRetryList(RuntimeConfigHelper.BUSINESS_CODE_NO_RETRY_LIST);
            if (!codeNoRetryList.isEmpty()) {
                String strValueOf = String.valueOf(httpError.getJsonCode());
                if (codeNoRetryList.contains(strValueOf)) {
                    if (VolleyLog.DEBUG) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("拦截到Json返回码 ");
                        sb2.append(strValueOf);
                        sb2.append(" 将不发起重试");
                    }
                    return false;
                }
            }
        } catch (Throwable unused) {
        }
        boolean zNeedRetryOnBusinessLayer = this.isReTry ? false : this.httpSetting.needRetryOnBusinessLayer();
        if (OKLog.D) {
            OKLog.d(TAG, "id:" + this.httpSetting.getId() + ", should retry for business layer : " + zNeedRetryOnBusinessLayer);
        }
        return zNeedRetryOnBusinessLayer;
    }

    public void configureDispatch(Runnable runnable, Runnable runnable2, Cache cache, Runnable runnable3) {
        if (runnable == null || runnable2 == null || cache == null || runnable3 == null) {
            throw new IllegalArgumentException("Dispatch callbacks and cache are required");
        }
        this.dispatchRetry = runnable;
        this.dispatchDialogRetry = runnable2;
        this.dispatchCache = cache;
        this.dispatchComplete = runnable3;
    }

    protected abstract void handleResponse(HttpResponse httpResponse, JDResponse<T> jDResponse) throws Exception;

    protected void handlerError(final HttpError httpError) {
        if (OKLog.D) {
            String text2 = TAG;
            OKLog.e(text2, "id:" + this.httpSetting.getId() + "- handlerError -->> " + httpError.toString());
            if (httpError.getException() instanceof JDError) {
                OKLog.e(text2, "id:" + this.httpSetting.getId() + "- URL:" + ((JDError) httpError.getException()).getUrl());
            }
            httpError.printStackTrace();
        }
        if (this.httpSetting.shouldShieldWindowPopEvents()) {
            finalHandleError(httpError);
        } else {
            HttpGroup.HttpErrorAlertControllerFactory httpErrorAlertControllerFactory = this.httpGroup.httpGroupSetting.getHttpErrorAlertControllerFactory();
            if (httpErrorAlertControllerFactory == null) {
                return;
            } else {
                httpErrorAlertControllerFactory.createController(this.httpGroup.httpGroupSetting, this.httpSetting, this.httpRequest).throwError(httpError, new HttpGroup.HttpErrorAlertListener() { // from class: com.jingdong.jdsdk.network.toolbox.JDResponseBaseListener.1
                    @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.HttpErrorAlertListener
                    public void reTry() {
                        if (JDResponseBaseListener.this.dispatchDialogRetry == null) {
                            JDResponseBaseListener.this.retry();
                            return;
                        }
                        JDResponseBaseListener jDResponseBaseListener = JDResponseBaseListener.this;
                        jDResponseBaseListener.isReTry = true;
                        jDResponseBaseListener.dispatchDialogRetry.run();
                    }

                    @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.HttpErrorAlertListener
                    public void sendError() {
                        JDResponseBaseListener.this.finalHandleError(httpError);
                    }
                });
            }
        }
        this.httpGroup.addCompletesCount();
    }

    @Override // com.jd.framework.network.JDResponseListener
    public void onCancel() {
        if (!this.httpRequest.hasDispatchCancelHandle() || this.dispatchCancelDelivered.compareAndSet(false, true)) {
            this.httpSetting.onCancel();
        }
    }

    @Override // com.jd.framework.network.JDResponseListener
    public void onEnd(JDResponse<T> jDResponse) {
        if (OKLog.D) {
            OKLog.d(TAG, "isCache:" + jDResponse.isCache());
        }
        HttpResponse httpResponse = new HttpResponse(this.httpSetting.getMoreParams());
        httpResponse.setProtocol(jDResponse.getProtocol());
        httpResponse.setJsonParamStr(this.httpSetting.getJsonParamsString());
        httpResponse.setCache(jDResponse.isCache());
        httpResponse.setStatusCode(jDResponse.getStatusCode());
        httpResponse.setMetrics(jDResponse.getMetrics() != null ? jDResponse.getMetrics() : this.httpSetting.getMetrics());
        try {
            handleResponse(httpResponse, jDResponse);
            if (shouldPopRespHeader(this.httpSetting)) {
                try {
                    HashMap map = new HashMap();
                    map.putAll(jDResponse.getHeaders());
                    String jsonParamStr = httpResponse.getJsonParamStr();
                    String string = httpResponse.getString();
                    ColorTimeUtil.updateTime(map);
                    JDHttpTookit.getEngine().getGatewayRespHeaderListener().onRespHeaderReceived(this.httpSetting.getFunctionId(), map, jsonParamStr, string);
                } catch (Throwable unused) {
                }
            }
            if (JDHttpTookit.getEngine().getTrafficRecordListener() != null) {
                httpResponse.setHeader(jDResponse.getHeaders());
                httpResponse.setHeaderFields(jDResponse.getHeaderFields());
                JDHttpTookit.getEngine().getTrafficRecordListener().onTrafficRecord(true, this.httpSetting, httpResponse);
            }
            SpecialCodeHandler.reportSpecialCodeException(httpResponse, this.httpSetting);
            if (SpecialCodeHandler.handleSpecialCodeEvent(httpResponse, this.httpSetting, SpecialCodeHandler.DEFAULT_HTTP_RETRY)) {
                return;
            }
            try {
                if (JDHttpTookit.getEngine() != null && !JDHttpTookit.getEngine().getBizInterceptors().isEmpty()) {
                    Iterator<BizInterceptor> it = JDHttpTookit.getEngine().getBizInterceptors().iterator();
                    while (it.hasNext()) {
                        it.next().onEnd(this.httpSetting, httpResponse);
                    }
                }
            } catch (Throwable unused2) {
            }
            if (httpResponse.getMetrics() != null) {
                httpResponse.getMetrics().deliverResponseEnd = System.currentTimeMillis();
            }
            HttpGroupAdapter.getRequestMerger().interceptAdjacentResponse(this.httpSetting, httpResponse);
            if (this.dispatchComplete != null && (!jDResponse.isCache() || this.jdRequest.getCacheModel() == 2)) {
                this.dispatchComplete.run();
            }
            this.httpSetting.onEnd(httpResponse);
            if (httpResponse.getMetrics() != null) {
                httpResponse.getMetrics().bizProcessEnd = System.currentTimeMillis();
            }
            try {
                if (this.httpSetting.getType() == 500) {
                    NetPerformanceReporter.reportDownloadPerfData(true, this.httpSetting.getUrl(), httpResponse, null);
                } else {
                    NetPerformanceReporter.reportPerformanceData(this.httpSetting.getMetrics());
                }
            } catch (Throwable error2) {
                if (OKLog.D) {
                    OKLog.e("上报性能数据异常, error: " + error2, new Object[0]);
                }
            }
            this.httpGroup.addCompletesCount();
        } catch (Exception error11) {
            HttpError httpError = error11 instanceof HttpError ? (HttpError) error11 : new HttpError(error11);
            httpError.setProtocol(httpResponse.getProtocol());
            httpError.setMetrics(httpResponse.getMetrics());
            httpError.setHttpResponse(httpResponse);
            httpError.setResponseCode(httpResponse.getStatusCode());
            reportBusinessLayerException(httpError);
            if (httpResponse.isCache()) {
                try {
                    removeCachedResponse();
                } catch (Throwable unused3) {
                    error11.printStackTrace();
                }
            }
            if (shouldRetry(httpError)) {
                retry();
            } else {
                handlerError(httpError);
            }
        }
    }

    @Override // com.jd.framework.network.JDResponseListener
    public void onError(JDError jDError) {
        if (jDError instanceof JDCacheMissError) {
            HttpError httpError = new HttpError(jDError);
            HttpResponse httpResponse = new HttpResponse(this.httpSetting.getMoreParams());
            httpResponse.setJsonParamStr(this.httpSetting.getJsonParamsString());
            httpError.setHttpResponse(httpResponse);
            httpError.setErrorCode(10);
            if (JDHttpTookit.getEngine().getTrafficRecordListener() != null) {
                JDHttpTookit.getEngine().getTrafficRecordListener().onTrafficRecord(false, this.httpSetting, httpResponse);
            }
            handlerError(httpError);
            return;
        }
        if ((jDError instanceof JDJsonExceptionError) && ((JDJsonExceptionError) jDError).isParseError()) {
            try {
                removeCachedResponse();
            } catch (Throwable error2) {
                error2.printStackTrace();
            }
            HttpError httpError2 = new HttpError(jDError);
            HttpResponse httpResponse2 = new HttpResponse(this.httpSetting.getMoreParams());
            httpResponse2.setJsonParamStr(this.httpSetting.getJsonParamsString());
            httpError2.setHttpResponse(httpResponse2);
            httpError2.setErrorCode(11);
            if (JDHttpTookit.getEngine().getTrafficRecordListener() != null) {
                JDHttpTookit.getEngine().getTrafficRecordListener().onTrafficRecord(false, this.httpSetting, httpResponse2);
            }
            handlerError(httpError2);
            return;
        }
        reportNetworkLayerException(jDError);
        if (jDError.isDowngradeError()) {
            HttpError httpError3 = new HttpError(jDError);
            httpError3.setMetrics(jDError.getMetrics());
            HttpResponse httpResponse3 = new HttpResponse(this.httpSetting.getMoreParams());
            httpResponse3.setJsonParamStr(this.httpSetting.getJsonParamsString());
            httpError3.setHttpResponse(httpResponse3);
            httpError3.setErrorCode(4);
            handlerError(httpError3);
            if (JDHttpTookit.getEngine().getTrafficRecordListener() != null) {
                JDHttpTookit.getEngine().getTrafficRecordListener().onTrafficRecord(false, this.httpSetting, httpResponse3);
            }
        }
    }

    @Override // com.jd.framework.network.JDResponseListener
    public void onStart() {
        if (OKLog.D) {
            OKLog.d(TAG, "id:" + this.httpSetting.getId() + " onStart()");
        }
        if (this.isReTry) {
            return;
        }
        this.httpSetting.onStart();
    }

    protected void reportBusinessLayerException(HttpError httpError) {
        HttpResponse httpResponse = httpError.getHttpResponse();
        if (RuntimeConfigHelper.onlyReportGatewayError() && httpResponse != null) {
            if (httpResponse.getFastJsonObject() != null) {
                if (TextUtils.isEmpty(httpResponse.getFastJsonObject().optString("echo"))) {
                    return;
                }
            } else if (httpResponse.getJSONObject() == null) {
                try {
                    if (!TextUtils.isEmpty(httpResponse.getString()) && TextUtils.isEmpty(JDJSON.parseObject(httpResponse.getString()).optString("echo"))) {
                        return;
                    }
                } catch (Throwable unused) {
                }
            } else if (TextUtils.isEmpty(httpResponse.getJSONObject().optString("echo"))) {
                return;
            }
        }
        JDHttpTookit.getEngine().getExceptionReportDelegate().reportHttpException(this.httpSetting.getUrl(), this.httpSetting, httpError, "901");
    }

    protected void reportNetworkLayerException(JDError jDError) {
        HttpError httpError;
        ExceptionReportDelegate exceptionReportDelegate;
        String url;
        HttpSetting httpSetting;
        String text2;
        if (jDError instanceof JDHttpsError.JDHttpsDomainError) {
            httpError = new HttpError(jDError);
            exceptionReportDelegate = JDHttpTookit.getEngine().getExceptionReportDelegate();
            url = jDError.getUrl();
            httpSetting = this.httpSetting;
            text2 = JDNetworkConstant.HTTPS_REQUEST_EXP_ERRCODE;
        } else if (jDError instanceof JDHttpsError.JDHttpsIPError) {
            httpError = new HttpError(jDError);
            exceptionReportDelegate = JDHttpTookit.getEngine().getExceptionReportDelegate();
            url = jDError.getUrl();
            httpSetting = this.httpSetting;
            text2 = JDNetworkConstant.HTTP2_REQUEST_EXP_ERRCODE;
        } else if (jDError instanceof JDIpError) {
            httpError = new HttpError(jDError);
            exceptionReportDelegate = JDHttpTookit.getEngine().getExceptionReportDelegate();
            url = jDError.getUrl();
            httpSetting = this.httpSetting;
            text2 = JDNetworkConstant.IP_REQUEST_EXP_ERRCODE;
        } else if (jDError instanceof JDJsonExceptionError) {
            httpError = new HttpError(jDError);
            exceptionReportDelegate = JDHttpTookit.getEngine().getExceptionReportDelegate();
            url = jDError.getUrl();
            httpSetting = this.httpSetting;
            text2 = JDNetworkConstant.IP_REQUEST_JSONEXP_ERRCODE;
        } else if (jDError instanceof JDFileDownloadError) {
            httpError = new HttpError(jDError);
            exceptionReportDelegate = JDHttpTookit.getEngine().getExceptionReportDelegate();
            url = jDError.getUrl();
            httpSetting = this.httpSetting;
            text2 = JDNetworkConstant.FILE_DOWNLOAD_ERROR;
        } else if (jDError instanceof JDHttpsError.JDPrivateProtocolError) {
            httpError = new HttpError(jDError);
            exceptionReportDelegate = JDHttpTookit.getEngine().getExceptionReportDelegate();
            url = jDError.getUrl();
            httpSetting = this.httpSetting;
            text2 = JDNetworkConstant.PRIVATE_PROTOCOL_ERROR;
        } else {
            httpError = new HttpError(jDError);
            exceptionReportDelegate = JDHttpTookit.getEngine().getExceptionReportDelegate();
            url = jDError.getUrl();
            httpSetting = this.httpSetting;
            text2 = JDNetworkConstant.DOMAIN_REQUEST_EXP_ERRCODE;
        }
        exceptionReportDelegate.reportHttpException(url, httpSetting, httpError, text2);
        JDNetExceptionReporter.report(text2, jDError.getUrl(), this.httpSetting, httpError);
    }
}
