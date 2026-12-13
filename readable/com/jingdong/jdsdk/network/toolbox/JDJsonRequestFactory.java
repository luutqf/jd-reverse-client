package com.jingdong.jdsdk.network.toolbox;

import android.text.TextUtils;
import com.android.volley.LibType;
import com.android.volley.toolbox.ContentType;
import com.huawei.hms.framework.common.ContainerUtils;
import com.jd.framework.json.JDJSONObject;
import com.jd.framework.network.JDResponse;
import com.jd.framework.network.JDResponseListener;
import com.jd.framework.network.request.JDFastJsonObjectRequest;
import com.jd.framework.network.request.JDJsonObjectRequest;
import com.jd.framework.network.request.JDRequest;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.common.network.SignatureAlertController;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.network.config.InternalConfiguration;
import com.jingdong.jdsdk.network.config.RuntimeConfigHelper;
import com.jingdong.jdsdk.utils.JSONObjectProxy;
import com.jingdong.sdk.oklog.OKLog;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/**
 * JSON 请求工厂（原混淆类
 * {@code com.jingdong.jdsdk.network.toolbox.JDJsonRequestFactory}，447 行，
 * extends AbstractJDRequestFactory）。
 *
 * <p>京东网络层 JSON 请求核心工厂：HttpSetting → JDJsonRequest/JDFastJsonRequest：
 * <ul>
 *   <li>{@code encryptPostParam}：POST 参数加密；</li>
 *   <li>{@code getPostParam}：读取 POST 参数；</li>
 *   <li>{@code isUseHttps}：HTTPS 判断；</li>
 *   <li>{@code addApmHitUserAgentValue} / {@code appendWebCookieIfNeeded}：埋点 UA / Cookie；</li>
 *   <li>{@code createJDRequest} / {@code createResponseListener}：请求与监听器创建；</li>
 *   <li>{@code initJDRequest}：统一初始化；</li>
 *   <li>内部监听器：FastJsonResponseListener（JDJSONObject）/ JsonResponseListener（JSONObject）。</li>
 * </ul>
 *
 * <p>签名链：请求经 {@link ParamBuilderForJDMall} 装配后由本工厂创建发起；jdgs 头由 JDHttpTookit 注入。
 */
public class JDJsonRequestFactory extends AbstractJDRequestFactory {

/** FastJSON 响应监听（原内部类 FastJsonResponseListener）。 */
        public static class FastJsonResponseListener extends JDResponseBaseListener<JDJSONObject> {
        public FastJsonResponseListener(HttpGroup httpGroup, HttpSetting httpSetting, HttpRequest httpRequest, JDRequest<JDJSONObject> jDRequest) {
            super(httpGroup, httpSetting, httpRequest, jDRequest);
        }

        @Override // com.jingdong.jdsdk.network.toolbox.JDResponseBaseListener
        protected void handleResponse(HttpResponse httpResponse, JDResponse<JDJSONObject> jDResponse) throws Exception {
            JDJSONObject jDJSONObjectHandlerEncrypt = SignatureAlertController.handlerEncrypt(jDResponse.getData());
            httpResponse.setFastJsonObject(jDJSONObjectHandlerEncrypt);
            if (this.httpSetting.isShouldReturnStringResponse()) {
                httpResponse.setString(jDJSONObjectHandlerEncrypt != null ? jDJSONObjectHandlerEncrypt.toString() : "");
            }
            httpResponse.setHeader(jDResponse.getHeaders());
            if (this.httpSetting.isEnableBusinessLayerCheck()) {
                httpResponse.setCode(HttpResponseTool.checkSucceed(jDJSONObjectHandlerEncrypt, this.httpSetting, httpResponse));
            }
        }
    }

/** org.json 响应监听（原内部类 JsonResponseListener）。 */
        public static class JsonResponseListener extends JDResponseBaseListener<JSONObject> {
        public JsonResponseListener(HttpGroup httpGroup, HttpSetting httpSetting, HttpRequest httpRequest, JDRequest<JSONObject> jDRequest) {
            super(httpGroup, httpSetting, httpRequest, jDRequest);
        }

        @Override // com.jingdong.jdsdk.network.toolbox.JDResponseBaseListener
        protected void handleResponse(HttpResponse httpResponse, JDResponse<JSONObject> jDResponse) throws Exception {
            JSONObjectProxy jsonObjectProxyHandlerEncrypt = HttpResponseTool.handlerEncrypt(new JSONObjectProxy(jDResponse.getData()));
            httpResponse.setJsonObject(jsonObjectProxyHandlerEncrypt);
            if (this.httpSetting.isShouldReturnStringResponse()) {
                httpResponse.setString(jsonObjectProxyHandlerEncrypt != null ? jsonObjectProxyHandlerEncrypt.toString() : "");
            }
            httpResponse.setHeader(jDResponse.getHeaders());
            if (this.httpSetting.isEnableBusinessLayerCheck()) {
                httpResponse.setCode(HttpResponseTool.checkSucceed(jsonObjectProxyHandlerEncrypt, this.httpSetting, httpResponse));
            }
        }
    }

/** POST 参数加密（原方法 encryptPostParam）。 */
        public static Map<String, String> encryptPostParam(HttpSetting httpSetting) {
        Map<String, String> postMapParams = httpSetting.getPostMapParams();
        if (httpSetting.isPost() && postMapParams != null && postMapParams.containsKey("body")) {
            String text2 = postMapParams.get("body");
            if (httpSetting.isEnableEncryptTransmission() && httpSetting.isEncryptBody()) {
                String strEncryptBody = JDHttpTookit.getEngine().getStatInfoConfigImpl().encryptBody(text2);
                if (!TextUtils.isEmpty(strEncryptBody)) {
                    postMapParams.put("body", strEncryptBody);
                }
            }
        }
        return postMapParams;
    }

/** 读取 POST 参数（原方法 getPostParam）。 */
        public static Map<String, String> getPostParam(HttpSetting httpSetting) {
        Map<String, String> postMapParams = httpSetting.getPostMapParams();
        if (httpSetting.isPost() && postMapParams != null && postMapParams.containsKey("body") && TextUtils.equals(postMapParams.get("body"), TNConstants.EMPTY_JSON_STR)) {
            postMapParams.remove("body");
        }
        return postMapParams;
    }

/** 是否 HTTPS（原方法 isUseHttps）。 */
        public static boolean isUseHttps(String text2) {
        return (TextUtils.isEmpty(text2) || text2.endsWith(".care")) ? false : true;
    }

/** 添加 Apm 埋点 User-Agent（原方法 addApmHitUserAgentValue）。 */
        protected void addApmHitUserAgentValue(HttpSetting httpSetting, HashMap<String, String> map) {
        try {
            map.put("User-Agent", map.get("User-Agent") + "apmHit/" + JDHttpTookit.getEngine().getPerformanceReporter().getApmHitValue() + (httpSetting.isFirstMainRequest() ? "1" : "0") + ";");
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.e("apmHit", "复写失败:" + error2);
            }
        }
    }

/** 按需附加 Web Cookie（原方法 appendWebCookieIfNeeded）。 */
        protected void appendWebCookieIfNeeded(HttpSetting httpSetting, HashMap<String, String> map) {
        try {
            if (httpSetting.getFromBiz() == RequestBiz.H5 && httpSetting.isUseCookies()) {
                String webCookie = JDHttpTookit.getEngine().getWebCookieProvider().getWebCookie();
                if (TextUtils.isEmpty(webCookie)) {
                    return;
                }
                String text2 = map.get("Cookie");
                if (!TextUtils.isEmpty(text2)) {
                    webCookie = text2 + ";" + webCookie;
                }
                map.put("Cookie", webCookie);
            }
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.e("webCookie", "追加web cookie失败:" + error2);
            }
        }
    }

    @Override // com.jingdong.jdsdk.network.toolbox.AbstractJDRequestFactory
/** 创建 JSON 请求（原方法 createJDRequest）。 */
        public JDRequest createJDRequest(HttpGroup httpGroup, HttpRequest httpRequest, HttpSetting httpSetting, String text2) {
        JDRequest jDJsonObjectRequest = !httpSetting.isUseFastJsonParser() ? new JDJsonObjectRequest(httpSetting.isPost() ? 1 : 0, text2, null, null) : new JDFastJsonObjectRequest(httpSetting.isPost() ? 1 : 0, text2, null, null);
        initJDRequest(httpRequest, httpSetting, text2, jDJsonObjectRequest, createResponseListener(httpGroup, httpSetting, httpRequest, jDJsonObjectRequest));
        return jDJsonObjectRequest;
    }

    @Override // com.jingdong.jdsdk.network.toolbox.AbstractJDRequestFactory
/** 创建响应监听器（原方法 createResponseListener）。 */
        public JDResponseListener createResponseListener(HttpGroup httpGroup, HttpSetting httpSetting, HttpRequest httpRequest, JDRequest jDRequest) {
        return !httpSetting.isUseFastJsonParser() ? new JsonResponseListener(httpGroup, httpSetting, httpRequest, jDRequest) : new FastJsonResponseListener(httpGroup, httpSetting, httpRequest, jDRequest);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0308  */
    /* JADX WARN: Code duplicated, block: B:104:0x030e  */
    /* JADX WARN: Code duplicated, block: B:126:0x0396  */
    /* JADX WARN: Code duplicated, block: B:129:0x02c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:33:0x00df  */
    /* JADX WARN: Code duplicated, block: B:41:0x0146  */
    /* JADX WARN: Code duplicated, block: B:44:0x016a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0183  */
    /* JADX WARN: Code duplicated, block: B:48:0x018d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0194  */
    /* JADX WARN: Code duplicated, block: B:54:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:56:0x01de  */
    /* JADX WARN: Code duplicated, block: B:58:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:60:0x0202  */
    /* JADX WARN: Code duplicated, block: B:64:0x021a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0224  */
    /* JADX WARN: Code duplicated, block: B:69:0x023f  */
    /* JADX WARN: Code duplicated, block: B:86:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:87:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:93:0x02db  */
    /* JADX WARN: Code duplicated, block: B:96:0x02e5  */
    /* JADX WARN: Instruction removed from duplicated block: B:66:0x0224, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:69:0x023f, please report this as an issue */
/** 统一初始化请求（原方法 initJDRequest）。 */
        public <T> void initJDRequest(HttpRequest httpRequest, HttpSetting httpSetting, String text2, JDRequest<T> jDRequest, JDResponseListener jDResponseListener) {
        Map<String, String> postParam;
        boolean flag;
        HashMap<String, String> map;
        Map<String, String> uniformHeaderField;
        String text22;
        String text3;
        String host;
        LibType libType;
        String text4;
        String text5;
        String text6;
        jDRequest.setResponseListener(jDResponseListener);
        jDRequest.setUseCookies(httpSetting.isUseCookies());
        jDRequest.setRequestContentType(httpSetting.getRequestContentType());
        if (!TextUtils.isEmpty(httpSetting.getFunctionId())) {
            if (httpSetting.getRequestContentType() == ContentType.TYPE_FORM_URL_ENCODE) {
                postParam = encryptPostParam(httpSetting);
            } else if (httpSetting.getRequestContentType() == ContentType.TYPE_JSON) {
                jDRequest.setPostBody(httpSetting.getJsonParamsString());
                try {
                    HashMap map2 = new HashMap(httpSetting.getPostMapParams());
                    map2.remove("body");
                    StringBuilder sb2 = new StringBuilder(httpSetting.getUrl());
                    if (!map2.isEmpty()) {
                        for (String text7 : map2.keySet()) {
                            if (!TextUtils.isEmpty(text7) && !TextUtils.isEmpty((CharSequence) map2.get(text7))) {
                                sb2.append(ContainerUtils.FIELD_DELIMITER);
                                sb2.append(text7);
                                sb2.append(ContainerUtils.KEY_VALUE_DELIMITER);
                                sb2.append(URLEncoder.encode((String) map2.get(text7), "UTF-8"));
                            }
                        }
                    }
                    jDRequest.setUrl(sb2.toString());
                } catch (Throwable unused) {
                }
            }
            if (httpSetting.getPostRawBytes() != null) {
                jDRequest.setPostBody(new String(httpSetting.getPostRawBytes()));
            }
            if (httpSetting.getPostRawBodyBytes() != null) {
                jDRequest.setPostBodyBytes(httpSetting.getPostRawBodyBytes());
            }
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
                if (!httpSetting.isBridgeMode()) {
                    text5 = map.get("Cookie");
                    text6 = httpSetting.getHeaderMap().get("Cookie");
                    if (!TextUtils.isEmpty(text5) && !TextUtils.isEmpty(text6)) {
                        httpSetting.getHeaderMap().put("Cookie", text6 + ";" + text5);
                    }
                } else if (httpSetting.getHeaderMap().containsKey("Cookie")) {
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
            addApmHitUserAgentValue(httpSetting, map);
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
            map.putAll(httpSetting.getHeaderMap());
            appendWebCookieIfNeeded(httpSetting, map);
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
            if (httpSetting.isForceStandardProtocol()) {
                jDRequest.setNetLibType(LibType.type_okhttp);
            } else {
                be0.a.t(jDRequest, httpSetting.getUrl(), httpSetting.getFunctionId());
            }
            if (InternalConfiguration.isColorHost(httpSetting.getHost()) || TextUtils.isEmpty(httpSetting.getFunctionId()) ? be0.a.q(httpSetting.getUrl()) : be0.a.r(httpSetting.getHost(), httpSetting.getFunctionId())) {
                jDRequest.setEnablePerfMonitor(true);
            }
            if (JDHttpTookit.getEngine().getPerformanceReporter() != null && JDHttpTookit.getEngine().getPerformanceReporter().isEnableChainMonitor(httpSetting.getHost(), httpSetting.getFunctionId())) {
                jDRequest.setEnablePerfMonitor(true);
                map.put(HttpConstant.HEADER_KEY_XLAAS, "wl=1");
                jDRequest.setHeader(map);
            }
            if (JDHttpTookit.getEngine().getExternalDebugConfigImpl().isForceHttpDownGrade() || !httpSetting.isUseHttps() || !isUseHttps(httpSetting.getHost())) {
                jDRequest.setForce2HttpFlag(true);
            }
            jDRequest.setCacheResponseChecker(httpSetting.getCacheResponseChecker());
            jDRequest.setCallbackInMultiMode(httpSetting.isCallbackInMultiMode());
            jDRequest.setFirstMainRequest(httpSetting.isFirstMainRequest());
            jDRequest.setEnableJsonRequestNoQueue(httpSetting.isEnableJsonRequestNoQueue());
            jDRequest.setBridgeMode(httpSetting.isBridgeMode());
            jDRequest.setMetrics(httpSetting.getMetrics());
            httpRequest.setJDRequestTag(jDRequest.getTag());
        }
        postParam = getPostParam(httpSetting);
        jDRequest.setParams(postParam);
        if (httpSetting.getPostRawBytes() != null) {
            jDRequest.setPostBody(new String(httpSetting.getPostRawBytes()));
        }
        if (httpSetting.getPostRawBodyBytes() != null) {
            jDRequest.setPostBodyBytes(httpSetting.getPostRawBodyBytes());
        }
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
            if (!httpSetting.isBridgeMode()) {
                text5 = map.get("Cookie");
                text6 = httpSetting.getHeaderMap().get("Cookie");
                if (!TextUtils.isEmpty(text5)) {
                    httpSetting.getHeaderMap().put("Cookie", text6 + ";" + text5);
                }
            } else if (httpSetting.getHeaderMap().containsKey("Cookie")) {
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
        addApmHitUserAgentValue(httpSetting, map);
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
        map.putAll(httpSetting.getHeaderMap());
        appendWebCookieIfNeeded(httpSetting, map);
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
        if (httpSetting.isForceStandardProtocol()) {
            jDRequest.setNetLibType(LibType.type_okhttp);
        } else {
            be0.a.t(jDRequest, httpSetting.getUrl(), httpSetting.getFunctionId());
        }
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
        jDRequest.setBridgeMode(httpSetting.isBridgeMode());
        jDRequest.setMetrics(httpSetting.getMetrics());
        httpRequest.setJDRequestTag(jDRequest.getTag());
    }
}
