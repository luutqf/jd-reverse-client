package com.jingdong.jdsdk.network.toolbox;

import android.text.TextUtils;
import com.android.volley.LibType;
import com.jd.framework.json.JDJSON;
import com.jd.framework.network.JDResponse;
import com.jd.framework.network.JDResponseListener;
import com.jd.framework.network.error.JDError;
import com.jd.framework.network.request.JDAdRequest;
import com.jd.framework.network.request.JDRequest;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.network.config.RuntimeConfigHelper;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/JDAdRequestFactory.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`TAG`。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>createJDRequest</code></td><td>4</td></tr>
 * <tr><td>2</td><td>public</td><td><code>createResponseListener</code></td><td>4</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onCancel</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>onStart</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>initJDRequest</code></td><td>5</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDAdRequestFactory extends AbstractJDRequestFactory {
    public static final String TAG = "JDAdRequestFactory";

    @Override // com.jingdong.jdsdk.network.toolbox.AbstractJDRequestFactory
    public JDRequest createJDRequest(HttpGroup httpGroup, HttpRequest httpRequest, HttpSetting httpSetting, String text2) {
        JDAdRequest jDAdRequest = new JDAdRequest(httpSetting.isPost() ? 1 : 0, text2, null);
        initJDRequest(httpRequest, httpSetting, text2, jDAdRequest, createResponseListener(httpGroup, httpSetting, httpRequest, jDAdRequest));
        return jDAdRequest;
    }

    @Override // com.jingdong.jdsdk.network.toolbox.AbstractJDRequestFactory
    public JDResponseListener createResponseListener(HttpGroup httpGroup, final HttpSetting httpSetting, HttpRequest httpRequest, JDRequest jDRequest) {
        return new JDResponseListener<String>() { // from class: com.jingdong.jdsdk.network.toolbox.JDAdRequestFactory.1
            @Override // com.jd.framework.network.JDResponseListener
            public void onCancel() {
                httpSetting.onCancel();
            }

            @Override // com.jd.framework.network.JDResponseListener
            public void onEnd(JDResponse<String> jDResponse) {
                try {
                    HttpResponse httpResponse = new HttpResponse(httpSetting.getMoreParams());
                    httpResponse.setJsonParamStr(httpSetting.getJsonParamsString());
                    httpResponse.setString(jDResponse.getData());
                    if (!TextUtils.isEmpty(jDResponse.getData())) {
                        httpResponse.setFastJsonObject(JDJSON.parseObject(jDResponse.getData()));
                    }
                    httpResponse.setHeader(jDResponse.getHeaders());
                    httpResponse.setMetrics(jDResponse.getMetrics());
                    httpResponse.setStatusCode(jDResponse.getStatusCode());
                    httpSetting.onEnd(httpResponse);
                } catch (Throwable error2) {
                    httpSetting.onError(new HttpError(error2));
                }
            }

            @Override // com.jd.framework.network.JDResponseListener
            public void onError(JDError jDError) {
                httpSetting.onError(new HttpError(jDError));
            }

            @Override // com.jd.framework.network.JDResponseListener
            public void onStart() {
                httpSetting.onStart();
            }
        };
    }

    public <T> void initJDRequest(HttpRequest httpRequest, HttpSetting httpSetting, String text2, JDRequest<T> jDRequest, JDResponseListener jDResponseListener) {
        String host;
        jDRequest.setResponseListener(jDResponseListener);
        jDRequest.setUseCookies(httpSetting.isUseCookies());
        jDRequest.setParams(httpSetting.getPostMapParams());
        if (httpSetting.getPostRawBytes() != null) {
            jDRequest.setPostBody(new String(httpSetting.getPostRawBytes()));
        }
        jDRequest.setCacheModel(convertCacheToJDRequestCache(httpSetting.getCacheMode()));
        if (httpSetting.getLocalFileCacheTime() > 0) {
            jDRequest.setCacheTime(httpSetting.getLocalFileCacheTime());
        }
        jDRequest.setCacheKey(httpSetting.getMd5());
        jDRequest.setMetrics(httpSetting.getMetrics());
        jDRequest.setMaxNumRetries(httpSetting.getAttempts() - 1);
        jDRequest.setConnectTimeoutMs(httpSetting.getConnectTimeout());
        jDRequest.setReadTimeoutMs(httpSetting.getReadTimeout());
        jDRequest.setPriority(convertPriorityToJDRequestPriority(httpSetting.getPriority()));
        jDRequest.setSequence(httpSetting.getId());
        jDRequest.setUseDomainName(!(JDHttpTookit.getEngine().getHttpDnsControllerImpl().isOpenDnsControl() && JDHttpTookit.getEngine().getHttpDnsControllerImpl().canUseHttpDns(httpSetting.getHost())));
        HashMap map = new HashMap();
        map.putAll(httpSetting.getHeaderMap());
        jDRequest.setHeader(map);
        if (!TextUtils.isEmpty(httpSetting.getFunctionId())) {
            host = httpSetting.getFunctionId();
        } else if (TextUtils.isEmpty(httpSetting.getUrl())) {
            host = null;
        } else {
            try {
                host = new URL(httpSetting.getUrl()).getHost();
            } catch (MalformedURLException error11) {
                error11.printStackTrace();
                host = null;
            }
        }
        jDRequest.setServiceKey(host);
        jDRequest.setNetLibType((!httpSetting.incompatibleWithOkHttp() && RuntimeConfigHelper.isUseOkhttp()) ? LibType.type_okhttp : LibType.type_http_url_connection);
        if (httpSetting.isUseHttps()) {
            jDRequest.setForce2HttpFlag(JDHttpTookit.getEngine().getExternalDebugConfigImpl().isForceHttpDownGrade());
        } else {
            jDRequest.setForce2HttpFlag(true);
        }
        jDRequest.setRequestContentType(httpSetting.getRequestContentType());
        httpRequest.setJDRequestTag(jDRequest.getTag());
    }
}
