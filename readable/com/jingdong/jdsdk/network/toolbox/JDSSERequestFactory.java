package com.jingdong.jdsdk.network.toolbox;

import android.text.TextUtils;
import com.android.volley.LibType;
import com.android.volley.toolbox.ContentType;
import com.huawei.hms.framework.common.ContainerUtils;
import com.jd.framework.network.JDResponseListener;
import com.jd.framework.network.request.JDRequest;
import com.jd.framework.network.request.JDSSERequest;
import com.jd.sse.j;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.network.config.InternalConfiguration;
import com.jingdong.jdsdk.network.config.RuntimeConfigHelper;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/JDSSERequestFactory.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>createJDRequest</code></td><td>4</td></tr>
 * <tr><td>2</td><td>public</td><td><code>createResponseListener</code></td><td>4</td></tr>
 * <tr><td>3</td><td>public</td><td><code>initJDRequest</code></td><td>5</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDSSERequestFactory extends JDJsonRequestFactory {

    public static class SSEDataResponseListener extends j {
        public SSEDataResponseListener(HttpGroup httpGroup, HttpSetting httpSetting, HttpRequest httpRequest, JDRequest<String> jDRequest) {
            super(httpGroup, httpSetting, httpRequest, jDRequest);
        }
    }

    @Override // com.jingdong.jdsdk.network.toolbox.JDJsonRequestFactory, com.jingdong.jdsdk.network.toolbox.AbstractJDRequestFactory
    public JDRequest createJDRequest(HttpGroup httpGroup, HttpRequest httpRequest, HttpSetting httpSetting, String text2) {
        JDSSERequest jDSSERequest = new JDSSERequest(httpSetting.isPost() ? 1 : 0, text2, null, null);
        jDSSERequest.setHybridStream(httpSetting.getType() == 6003);
        jDSSERequest.setJdsp(httpSetting.getType() == 6004);
        initJDRequest(httpRequest, httpSetting, text2, jDSSERequest, createResponseListener(httpGroup, httpSetting, httpRequest, jDSSERequest));
        return jDSSERequest;
    }

    @Override // com.jingdong.jdsdk.network.toolbox.JDJsonRequestFactory, com.jingdong.jdsdk.network.toolbox.AbstractJDRequestFactory
    public JDResponseListener<String> createResponseListener(HttpGroup httpGroup, HttpSetting httpSetting, HttpRequest httpRequest, JDRequest jDRequest) {
        return new SSEDataResponseListener(httpGroup, httpSetting, httpRequest, jDRequest);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x035b  */
    /* JADX WARN: Code duplicated, block: B:117:0x0299 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:38:0x0152  */
    /* JADX WARN: Code duplicated, block: B:41:0x0176  */
    /* JADX WARN: Code duplicated, block: B:46:0x019f  */
    /* JADX WARN: Code duplicated, block: B:48:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:50:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:52:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:56:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:58:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:61:0x020f  */
    /* JADX WARN: Code duplicated, block: B:78:0x028a  */
    /* JADX WARN: Code duplicated, block: B:79:0x028f  */
    /* JADX WARN: Code duplicated, block: B:85:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:88:0x02b5  */
    /* JADX WARN: Instruction removed from duplicated block: B:58:0x01f4, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:61:0x020f, please report this as an issue */
    @Override // com.jingdong.jdsdk.network.toolbox.JDJsonRequestFactory
    public <T> void initJDRequest(HttpRequest httpRequest, HttpSetting httpSetting, String text2, JDRequest<T> jDRequest, JDResponseListener jDResponseListener) {
        Map<String, String> mapEncryptPostParam;
        boolean flag;
        HashMap<String, String> map;
        Map<String, String> uniformHeaderField;
        String text22;
        String text3;
        String host;
        LibType libType;
        String text4;
        jDRequest.setResponseListener(jDResponseListener);
        jDRequest.setUseCookies(httpSetting.isUseCookies());
        if (httpSetting.getRequestContentType() == ContentType.TYPE_JSON) {
            Map<String, String> postMapParams = httpSetting.getPostMapParams();
            if (httpSetting.isPost() && postMapParams != null && postMapParams.containsKey("body")) {
                String text5 = postMapParams.get("body");
                postMapParams.remove("body");
                if (!postMapParams.isEmpty()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(httpSetting.getUrl());
                    sb2.append(ContainerUtils.FIELD_DELIMITER);
                    for (String text6 : postMapParams.keySet()) {
                        String strEncode = URLEncoder.encode(postMapParams.get(text6));
                        sb2.append(text6);
                        sb2.append(ContainerUtils.KEY_VALUE_DELIMITER);
                        sb2.append(strEncode);
                        sb2.append(ContainerUtils.FIELD_DELIMITER);
                    }
                    if (sb2.charAt(sb2.length() - 1) == '&') {
                        sb2.deleteCharAt(sb2.length() - 1);
                    }
                    httpSetting.setUrl(sb2.toString());
                    jDRequest.setUrl(httpSetting.getUrl());
                }
                mapEncryptPostParam = new HashMap<>();
                mapEncryptPostParam.put("body", text5);
            }
            if (httpSetting.getPostRawBytes() != null) {
                jDRequest.setPostBody(new String(httpSetting.getPostRawBytes()));
            }
            jDRequest.setMetrics(httpSetting.getMetrics());
            httpSetting.setCancelableHolder(jDRequest.getCancelableHolder());
            jDRequest.setCacheModel(convertCacheToJDRequestCache(httpSetting.getCacheMode()));
            if (httpSetting.getLocalFileCacheTime() > 0) {
                jDRequest.setCacheTime(httpSetting.getLocalFileCacheTime());
            }
            jDRequest.setCacheKey(httpSetting.getMd5());
            jDRequest.setMaxNumRetries(httpSetting.getAttempts() - 1);
            jDRequest.setConnectTimeoutMs(httpSetting.getConnectTimeout());
            jDRequest.setReadTimeoutMs(httpSetting.getReadTimeout());
            jDRequest.setCallTimeoutMs(httpSetting.getCallTimeout());
            jDRequest.setPriority(convertPriorityToJDRequestPriority(httpSetting.getPriority()));
            jDRequest.setSequence(httpSetting.getId());
            if (JDHttpTookit.getEngine().getHttpDnsControllerImpl().isOpenDnsControl() || !(JDHttpTookit.getEngine().getHttpDnsControllerImpl().canUseHttpDns(httpSetting.getHost()) || httpSetting.isEnableHttpDns())) {
                flag = false;
            } else {
                flag = true;
            }
            jDRequest.setUseDomainName(!flag);
            jDRequest.setNeedRetryOnNetworkLayer(httpSetting.needRetryOnNetworkLayer());
            jDRequest.setBizKey(httpSetting.getFunctionId());
            map = new HashMap<>();
            if (httpSetting.isUseUniformHeader()) {
                map.putAll(JDHttpTookit.getEngine().getStatInfoConfigImpl().getUniformHeaderField(true, httpSetting.isEnableEncryptTransmission()));
                if (httpSetting.getHeaderMap().containsKey("Cookie") && map.containsKey(HttpConstant.HEADER_KEY_ENCRYPT_COOKIE)) {
                    map.remove(HttpConstant.HEADER_KEY_ENCRYPT_COOKIE);
                }
            } else {
                uniformHeaderField = JDHttpTookit.getEngine().getStatInfoConfigImpl().getUniformHeaderField(true, httpSetting.isEnableEncryptTransmission());
                if (uniformHeaderField != null) {
                    text22 = uniformHeaderField.get("User-Agent");
                    text3 = httpSetting.getHeaderMap().get("User-Agent");
                    if (!TextUtils.isEmpty(text22)) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(text22);
                        if (TextUtils.isEmpty(text3)) {
                            text3 = "";
                        }
                        sb3.append(text3);
                        httpSetting.getHeaderMap().put("User-Agent", sb3.toString());
                    }
                }
            }
            if (RuntimeConfigHelper.enableRiskOnf()) {
                text4 = httpSetting.getHeaderMap().containsKey("User-Agent") ? "User-Agent," : "";
                if (httpSetting.getHeaderMap().containsKey("Cookie")) {
                    text4 = text4 + "Cookie,";
                }
                if ((TextUtils.isEmpty(httpSetting.getUrl()) && httpSetting.getUrl().contains("appid")) || (jDRequest.getParams() != null && jDRequest.getParams().containsKey("appid"))) {
                }
                if (!TextUtils.isEmpty(text4) && text4.endsWith(",")) {
                    map.put(HttpConstant.HEADER_KEY_ONF, text4.substring(0, text4.length() - 1));
                }
            }
            addApmHitUserAgentValue(httpSetting, map);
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
            if (httpSetting.incompatibleWithOkHttp() && RuntimeConfigHelper.isUseOkhttp()) {
                libType = LibType.type_okhttp;
            } else {
                libType = LibType.type_http_url_connection;
            }
            jDRequest.setNetLibType(libType);
            jDRequest.setCallbackInMainThread(httpSetting.isCallbackOnMainThread());
            jDRequest.setStartCoreRequest(httpSetting.isStartCoreRequest());
            jDRequest.setNetLibType(LibType.type_okhttp);
            jDRequest.setForceStandardProtocol(httpSetting.isForceStandardProtocol());
            if (InternalConfiguration.isColorHost(httpSetting.getHost()) || TextUtils.isEmpty(httpSetting.getFunctionId()) ? be0.a.q(httpSetting.getUrl()) : be0.a.r(httpSetting.getHost(), httpSetting.getFunctionId())) {
                jDRequest.setEnablePerfMonitor(true);
            }
            if (JDHttpTookit.getEngine().getPerformanceReporter() != null && JDHttpTookit.getEngine().getPerformanceReporter().isEnableChainMonitor(httpSetting.getHost(), httpSetting.getFunctionId())) {
                jDRequest.setEnablePerfMonitor(true);
                map.put(HttpConstant.HEADER_KEY_XLAAS, "wl=1");
                jDRequest.setHeader(map);
            }
            if (JDHttpTookit.getEngine().getExternalDebugConfigImpl().isForceHttpDownGrade() || !httpSetting.isUseHttps() || !JDJsonRequestFactory.isUseHttps(httpSetting.getHost())) {
                jDRequest.setForce2HttpFlag(true);
            }
            jDRequest.setCacheResponseChecker(httpSetting.getCacheResponseChecker());
            jDRequest.setCallbackInMultiMode(httpSetting.isCallbackInMultiMode());
            jDRequest.setFirstMainRequest(httpSetting.isFirstMainRequest());
            jDRequest.setEnableJsonRequestNoQueue(httpSetting.isEnableJsonRequestNoQueue());
            jDRequest.setRequestContentType(httpSetting.getRequestContentType());
            httpRequest.setJDRequestTag(jDRequest.getTag());
        }
        mapEncryptPostParam = !TextUtils.isEmpty(httpSetting.getFunctionId()) ? JDJsonRequestFactory.encryptPostParam(httpSetting) : JDJsonRequestFactory.getPostParam(httpSetting);
        jDRequest.setParams(mapEncryptPostParam);
        if (httpSetting.getPostRawBytes() != null) {
            jDRequest.setPostBody(new String(httpSetting.getPostRawBytes()));
        }
        jDRequest.setMetrics(httpSetting.getMetrics());
        httpSetting.setCancelableHolder(jDRequest.getCancelableHolder());
        jDRequest.setCacheModel(convertCacheToJDRequestCache(httpSetting.getCacheMode()));
        if (httpSetting.getLocalFileCacheTime() > 0) {
            jDRequest.setCacheTime(httpSetting.getLocalFileCacheTime());
        }
        jDRequest.setCacheKey(httpSetting.getMd5());
        jDRequest.setMaxNumRetries(httpSetting.getAttempts() - 1);
        jDRequest.setConnectTimeoutMs(httpSetting.getConnectTimeout());
        jDRequest.setReadTimeoutMs(httpSetting.getReadTimeout());
        jDRequest.setCallTimeoutMs(httpSetting.getCallTimeout());
        jDRequest.setPriority(convertPriorityToJDRequestPriority(httpSetting.getPriority()));
        jDRequest.setSequence(httpSetting.getId());
        if (JDHttpTookit.getEngine().getHttpDnsControllerImpl().isOpenDnsControl()) {
            flag = false;
        } else {
            flag = false;
        }
        jDRequest.setUseDomainName(!flag);
        jDRequest.setNeedRetryOnNetworkLayer(httpSetting.needRetryOnNetworkLayer());
        jDRequest.setBizKey(httpSetting.getFunctionId());
        map = new HashMap<>();
        if (httpSetting.isUseUniformHeader()) {
            map.putAll(JDHttpTookit.getEngine().getStatInfoConfigImpl().getUniformHeaderField(true, httpSetting.isEnableEncryptTransmission()));
            if (httpSetting.getHeaderMap().containsKey("Cookie")) {
                map.remove(HttpConstant.HEADER_KEY_ENCRYPT_COOKIE);
            }
        } else {
            uniformHeaderField = JDHttpTookit.getEngine().getStatInfoConfigImpl().getUniformHeaderField(true, httpSetting.isEnableEncryptTransmission());
            if (uniformHeaderField != null) {
                text22 = uniformHeaderField.get("User-Agent");
                text3 = httpSetting.getHeaderMap().get("User-Agent");
                if (!TextUtils.isEmpty(text22)) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(text22);
                    if (TextUtils.isEmpty(text3)) {
                        text3 = "";
                    }
                    sb4.append(text3);
                    httpSetting.getHeaderMap().put("User-Agent", sb4.toString());
                }
            }
        }
        if (RuntimeConfigHelper.enableRiskOnf()) {
            if (httpSetting.getHeaderMap().containsKey("User-Agent")) {
            }
            if (httpSetting.getHeaderMap().containsKey("Cookie")) {
                text4 = text4 + "Cookie,";
            }
            text4 = TextUtils.isEmpty(httpSetting.getUrl()) ? text4 + "appid," : text4 + "appid,";
            if (!TextUtils.isEmpty(text4)) {
                map.put(HttpConstant.HEADER_KEY_ONF, text4.substring(0, text4.length() - 1));
            }
        }
        addApmHitUserAgentValue(httpSetting, map);
        map.putAll(httpSetting.getHeaderMap());
        jDRequest.setHeader(map);
        if (!TextUtils.isEmpty(httpSetting.getFunctionId())) {
            host = httpSetting.getFunctionId();
        } else if (TextUtils.isEmpty(httpSetting.getUrl())) {
            host = new URL(httpSetting.getUrl()).getHost();
        } else {
            host = null;
        }
        jDRequest.setServiceKey(host);
        if (httpSetting.incompatibleWithOkHttp()) {
            libType = LibType.type_http_url_connection;
        } else {
            libType = LibType.type_okhttp;
        }
        jDRequest.setNetLibType(libType);
        jDRequest.setCallbackInMainThread(httpSetting.isCallbackOnMainThread());
        jDRequest.setStartCoreRequest(httpSetting.isStartCoreRequest());
        jDRequest.setNetLibType(LibType.type_okhttp);
        jDRequest.setForceStandardProtocol(httpSetting.isForceStandardProtocol());
        if (InternalConfiguration.isColorHost(httpSetting.getHost())) {
            jDRequest.setEnablePerfMonitor(true);
        } else {
            jDRequest.setEnablePerfMonitor(true);
        }
        if (JDHttpTookit.getEngine().getPerformanceReporter() != null) {
            jDRequest.setEnablePerfMonitor(true);
            map.put(HttpConstant.HEADER_KEY_XLAAS, "wl=1");
            jDRequest.setHeader(map);
        }
        if (JDHttpTookit.getEngine().getExternalDebugConfigImpl().isForceHttpDownGrade()) {
            jDRequest.setForce2HttpFlag(true);
        } else {
            jDRequest.setForce2HttpFlag(true);
        }
        jDRequest.setCacheResponseChecker(httpSetting.getCacheResponseChecker());
        jDRequest.setCallbackInMultiMode(httpSetting.isCallbackInMultiMode());
        jDRequest.setFirstMainRequest(httpSetting.isFirstMainRequest());
        jDRequest.setEnableJsonRequestNoQueue(httpSetting.isEnableJsonRequestNoQueue());
        jDRequest.setRequestContentType(httpSetting.getRequestContentType());
        httpRequest.setJDRequestTag(jDRequest.getTag());
    }
}
