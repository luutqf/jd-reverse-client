package com.jingdong.jdsdk.network.toolbox;

import android.net.Uri;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.app.mall.bundle.cashierprepay.entity.PrePayUserActionInfo;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.network.config.InternalConfiguration;
import com.jingdong.jdsdk.network.utils.HttpUtils;
import com.jingdong.jdsdk.network.utils.ParamEncodeUtil;
import com.jingdong.sdk.oklog.OKLog;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/HttpSettingTool.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`isNetPromptAgree`。
 *
 * <h3>成员方法（9 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>protected</td><td><code>addCustomQueryParam</code></td><td>1</td></tr>
 * <tr><td>2</td><td>protected</td><td><code>addStatQueryParam</code></td><td>2</td></tr>
 * <tr><td>3</td><td>private</td><td><code>addStateQueryParamInternal</code></td><td>3</td></tr>
 * <tr><td>4</td><td>protected</td><td><code>doSignUsingJdGuard</code></td><td>2</td></tr>
 * <tr><td>5</td><td>protected</td><td><code>getBodyParam</code></td><td>1</td></tr>
 * <tr><td>6</td><td>protected</td><td><code>getUUIDFromSetting</code></td><td>1</td></tr>
 * <tr><td>7</td><td>protected</td><td><code>setupBaseParams</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>setupParams</code></td><td>1</td></tr>
 * <tr><td>9</td><td>protected</td><td><code>addStatQueryParam</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class HttpSettingTool {
    private static String TAG = "HttpSettingTool";
    public static boolean isNetPromptAgree = false;
    private static int connectTimeout = Integer.parseInt(InternalConfiguration.getProperty("connectTimeout"));
    private static int connectTimeoutFor2G = Integer.parseInt(InternalConfiguration.getProperty("connectTimeoutFor2G"));
    private static int connectTimeoutForWIFI = Integer.parseInt(InternalConfiguration.getProperty("connectTimeoutForWIFI"));
    private static int readTimeout = Integer.parseInt(InternalConfiguration.getProperty("readTimeout"));
    private static int readTimeoutForWIFI = Integer.parseInt(InternalConfiguration.getProperty("readTimeoutForWIFI"));
    private static int attempts = Integer.parseInt(InternalConfiguration.getProperty("attempts"));
    private static int attemptsTime = Integer.parseInt(InternalConfiguration.getProperty("attemptsTime"));

    protected static void addCustomQueryParam(HttpSetting httpSetting) {
        if (httpSetting.getType() == 5000 || httpSetting.getType() == 500 || httpSetting.getQueryParam() == null || httpSetting.getQueryParam().size() <= 0) {
            return;
        }
        try {
            HashMap<String, String> queryParam = httpSetting.getQueryParam();
            String url = httpSetting.getUrl();
            Uri uri = Uri.parse(url);
            for (Map.Entry<String, String> entry : queryParam.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                String queryParameter = uri.getQueryParameter(key);
                url = TextUtils.isEmpty(queryParameter) ? url + String.format("&%s=%s", key, value) : url.replace(String.format("%s=%s", key, URLEncoder.encode(queryParameter, "UTF-8")), String.format("%s=%s", key, value));
            }
            httpSetting.setUrl(url);
        } catch (Throwable error2) {
            error2.printStackTrace();
        }
    }

    protected static void addStatQueryParam(HttpSetting httpSetting, String text2) {
        if (!httpSetting.isNeedExtraStatisticParam() || httpSetting.getType() == 6000 || httpSetting.getType() == 500) {
            return;
        }
        addStateQueryParamInternal(httpSetting, JDHttpTookit.getEngine().getStatInfoConfigImpl().getStatisticReportString(httpSetting), text2);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0115 A[Catch: all -> 0x011d, TryCatch #1 {all -> 0x011d, blocks: (B:37:0x010a, B:39:0x0115, B:41:0x011f, B:43:0x0125, B:45:0x012b, B:46:0x0132, B:48:0x0138, B:49:0x0140, B:51:0x0146, B:53:0x0152, B:55:0x015e), top: B:77:0x010a }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0138 A[Catch: all -> 0x011d, TryCatch #1 {all -> 0x011d, blocks: (B:37:0x010a, B:39:0x0115, B:41:0x011f, B:43:0x0125, B:45:0x012b, B:46:0x0132, B:48:0x0138, B:49:0x0140, B:51:0x0146, B:53:0x0152, B:55:0x015e), top: B:77:0x010a }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0146 A[Catch: all -> 0x011d, TryCatch #1 {all -> 0x011d, blocks: (B:37:0x010a, B:39:0x0115, B:41:0x011f, B:43:0x0125, B:45:0x012b, B:46:0x0132, B:48:0x0138, B:49:0x0140, B:51:0x0146, B:53:0x0152, B:55:0x015e), top: B:77:0x010a }] */
    private static void addStateQueryParamInternal(HttpSetting httpSetting, String text2, String text22) {
        String string;
        HashMap map;
        String strEncode;
        String strConvert2FromFormat;
        if (!httpSetting.isPost()) {
            String strMergerUrlAndParams = HttpGroup.mergerUrlAndParams(httpSetting.getUrl(), httpSetting.getMapParams());
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(strMergerUrlAndParams);
            stringBuffer.append(text2);
            try {
                try {
                    if (httpSetting.isEnableEncryptTransmission() && httpSetting.isEncryptBody()) {
                        String strEncryptBody = JDHttpTookit.getEngine().getStatInfoConfigImpl().encryptBody(text22);
                        if (TextUtils.isEmpty(strEncryptBody)) {
                            map = new HashMap();
                            if (httpSetting.getCustomMapParam() != null) {
                                map.putAll(httpSetting.getCustomMapParam());
                            }
                            if (!httpSetting.isEnableEncryptTransmission() && httpSetting.getCustomEncryptMapParam() != null) {
                                map.putAll(httpSetting.getCustomEncryptMapParam());
                            }
                            if (!map.isEmpty()) {
                                for (String text3 : map.keySet()) {
                                    if (TextUtils.isEmpty(text3) && !TextUtils.isEmpty((CharSequence) map.get(text3))) {
                                        stringBuffer.append(ContainerUtils.FIELD_DELIMITER);
                                        stringBuffer.append(text3);
                                        stringBuffer.append(ContainerUtils.KEY_VALUE_DELIMITER);
                                        stringBuffer.append(URLEncoder.encode((String) map.get(text3), "UTF-8"));
                                    }
                                }
                            }
                            string = stringBuffer.toString();
                            if (httpSetting.getType() != 1000 && httpSetting.getType() != 6000 && httpSetting.getType() != 6001 && TextUtils.isEmpty(httpSetting.getFunctionId())) {
                                if (!TextUtils.isEmpty(strMergerUrlAndParams) && strMergerUrlAndParams.endsWith("?")) {
                                    strMergerUrlAndParams = strMergerUrlAndParams.substring(0, strMergerUrlAndParams.length() - 1);
                                }
                                httpSetting.setUrl(strMergerUrlAndParams);
                                return;
                            }
                        } else {
                            strEncode = URLEncoder.encode(strEncryptBody, "UTF-8");
                            stringBuffer.append(HttpUtils.convert2FromFormat(HttpConstant.REQUEST_PARAM_BEF));
                            stringBuffer.append("1");
                            strConvert2FromFormat = HttpUtils.convert2FromFormat("body");
                        }
                    } else {
                        strEncode = URLEncoder.encode(text22, "UTF-8");
                        strConvert2FromFormat = HttpUtils.convert2FromFormat("body");
                    }
                    map = new HashMap();
                    if (httpSetting.getCustomMapParam() != null) {
                        map.putAll(httpSetting.getCustomMapParam());
                    }
                    if (!httpSetting.isEnableEncryptTransmission()) {
                        map.putAll(httpSetting.getCustomEncryptMapParam());
                    }
                    if (!map.isEmpty()) {
                        while (r11.hasNext()) {
                            if (TextUtils.isEmpty(text3)) {
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
                stringBuffer.append(strConvert2FromFormat);
                stringBuffer.append(strEncode);
            } catch (Throwable unused2) {
            }
            string = stringBuffer.toString();
            if (httpSetting.getType() != 1000) {
                if (!TextUtils.isEmpty(strMergerUrlAndParams)) {
                    strMergerUrlAndParams = strMergerUrlAndParams.substring(0, strMergerUrlAndParams.length() - 1);
                }
                httpSetting.setUrl(strMergerUrlAndParams);
                return;
            }
        } else {
            if (httpSetting.getMapParams() == null) {
                return;
            }
            StringBuffer stringBuffer2 = new StringBuffer();
            String url = httpSetting.getUrl();
            stringBuffer2.append(url);
            if (!httpSetting.getMapParams().isEmpty()) {
                if (!url.contains("?")) {
                    stringBuffer2.append("?");
                }
                for (String text4 : httpSetting.getMapParams().keySet()) {
                    String text5 = httpSetting.getMapParams().get(text4);
                    if (!"body".equalsIgnoreCase(text4)) {
                        stringBuffer2.append(text4 + ContainerUtils.KEY_VALUE_DELIMITER + text5 + ContainerUtils.FIELD_DELIMITER);
                    }
                }
            }
            if (stringBuffer2.charAt(stringBuffer2.length() - 1) == '&') {
                stringBuffer2.deleteCharAt(stringBuffer2.length() - 1);
            }
            stringBuffer2.append(text2);
            if (httpSetting.isEnableEncryptTransmission() && httpSetting.isEncryptBody()) {
                stringBuffer2.append(HttpUtils.convert2FromFormat(HttpConstant.REQUEST_PARAM_BEF));
                stringBuffer2.append("1");
            }
            string = stringBuffer2.toString();
        }
        httpSetting.setUrl(string);
    }

    protected static void doSignUsingJdGuard(HttpSetting httpSetting, String text2) {
        URI uri;
        URI uri2;
        if (JDHttpTookit.getEngine().getJdGuardPlugin() == null) {
            if (OKLog.D) {
                OKLog.e(TAG, "JDGuardPlugin is null");
                return;
            }
            return;
        }
        Map<String, String> mapGenSign = null;
        if (!TextUtils.isEmpty(httpSetting.getFunctionId())) {
            if (StartColdColorRequestMap.shouldIgnoreJDGuard(httpSetting.getFunctionId())) {
                return;
            }
            try {
                String text22 = httpSetting.isPost() ? "Post" : "Get";
                boolean zIsPost = httpSetting.isPost();
                String text3 = zIsPost ? ParamEncodeUtil.DEFAULT_CONTENT_TYPE : null;
                try {
                    uri2 = new URI(httpSetting.getUrl());
                } catch (URISyntaxException unused) {
                    uri2 = null;
                }
                try {
                    mapGenSign = JDHttpTookit.getEngine().getJdGuardPlugin().genSign(uri2, !TextUtils.isEmpty(text2) ? text2.getBytes() : null, text3, text22, zIsPost);
                } catch (Throwable error2) {
                    if (OKLog.D) {
                        OKLog.e(TAG, "jdguard sign error: " + error2);
                    }
                }
                if (mapGenSign == null || mapGenSign.isEmpty()) {
                    return;
                }
                Map<String, String> headerMap = httpSetting.getHeaderMap();
                if (headerMap == null || headerMap.isEmpty()) {
                    headerMap = new HashMap<>();
                }
                if (OKLog.D) {
                    OKLog.d(TAG, "id:" + httpSetting.getId() + ", jdgs: " + mapGenSign.get("jdgs"));
                }
                headerMap.putAll(mapGenSign);
                httpSetting.setHeaderMap(headerMap);
                return;
            } catch (Exception error11) {
                throw new RuntimeException(error11);
            }
        }
        if (!httpSetting.isEnableJdGuard()) {
            if (OKLog.D) {
                OKLog.d(TAG, "id:" + httpSetting.getId() + " not enable  jdguard");
                return;
            }
            return;
        }
        String text4 = httpSetting.isPost() ? "Post" : "Get";
        boolean zIsPost2 = httpSetting.isPost();
        byte[] postRawBytes = httpSetting.getPostRawBytes();
        String text5 = httpSetting.getHeaderMap().get("Content-Type");
        try {
            uri = new URI(httpSetting.getUrl());
        } catch (URISyntaxException unused2) {
            uri = null;
        }
        try {
            mapGenSign = JDHttpTookit.getEngine().getJdGuardPlugin().genSign(uri, postRawBytes, text5, text4, zIsPost2);
        } catch (Throwable error3) {
            if (OKLog.D) {
                OKLog.e(TAG, "jdguard sign error: " + error3);
            }
        }
        if (mapGenSign == null || mapGenSign.isEmpty()) {
            return;
        }
        Map<String, String> headerMap2 = httpSetting.getHeaderMap();
        if (headerMap2 == null || headerMap2.isEmpty()) {
            headerMap2 = new HashMap<>();
        }
        if (OKLog.D) {
            OKLog.d(TAG, "id:" + httpSetting.getId() + ", jdgs: " + mapGenSign.get("jdgs"));
        }
        headerMap2.putAll(mapGenSign);
        httpSetting.setHeaderMap(headerMap2);
    }

    protected static String getBodyParam(HttpSetting httpSetting) {
        String jsonParamsString;
        if (httpSetting.getMapParams() == null || httpSetting.getMapParams().isEmpty() || !httpSetting.getMapParams().containsKey("body")) {
            jsonParamsString = null;
        } else {
            jsonParamsString = httpSetting.getMapParams().get("body");
            if (!httpSetting.isPost()) {
                try {
                    jsonParamsString = URLDecoder.decode(jsonParamsString, HttpSetting.charset);
                } catch (Throwable unused) {
                }
            }
        }
        if (TextUtils.isEmpty(jsonParamsString)) {
            jsonParamsString = httpSetting.getJsonParamsString();
        }
        if (TextUtils.equals(TNConstants.EMPTY_JSON_STR, jsonParamsString) && httpSetting.getMapParams() != null && httpSetting.getMapParams().containsKey("body")) {
            String text2 = httpSetting.getMapParams().get("body");
            if (!TextUtils.equals(text2, "%7B%7D")) {
                jsonParamsString = text2;
            }
        }
        if (httpSetting.getMapParams() == null || !httpSetting.getMapParams().containsKey("body")) {
            httpSetting.putMapParams("body", jsonParamsString);
        }
        return jsonParamsString;
    }

    protected static String getUUIDFromSetting(HttpSetting httpSetting) {
        String deviceUUID = (httpSetting.getCustomMapParam() == null || !httpSetting.getCustomMapParam().containsKey("uuid")) ? "" : httpSetting.getCustomMapParam().get("uuid");
        if (TextUtils.isEmpty(deviceUUID) && httpSetting.getCustomEncryptMapParam() != null && httpSetting.getCustomEncryptMapParam().containsKey("uuid")) {
            deviceUUID = httpSetting.getCustomEncryptMapParam().get("uuid");
        }
        if (TextUtils.isEmpty(deviceUUID)) {
            deviceUUID = JDHttpTookit.getEngine().getStatInfoConfigImpl().getDeviceUUID(httpSetting.getFunctionId(), httpSetting.isEnableEncryptTransmission());
        }
        return TextUtils.isEmpty(deviceUUID) ? PrePayUserActionInfo.ACTION_UNKNOWN : deviceUUID;
    }

    protected static HttpSetting setupBaseParams(HttpRequest httpRequest) {
        StringBuilder sb2;
        String urlPath;
        HttpSetting httpSetting = httpRequest.getHttpSetting();
        if (OKLog.I && httpSetting.getFunctionId() != null) {
            OKLog.i(TAG, "id:" + httpSetting.getId() + "- functionId -->> " + httpSetting.getFunctionId());
        }
        if (OKLog.I && httpSetting.getUrl() != null) {
            OKLog.i(TAG, "id:" + httpSetting.getId() + "- url -->> " + httpSetting.getUrl());
        }
        if (httpSetting.getHost() == null) {
            int type = httpSetting.getType();
            httpSetting.setHost(InternalConfiguration.getProperty((type == 6002 || type == 6003 || type == 6004) ? InternalConfiguration.HOST_SSE : "host"));
        }
        if (httpSetting.getFunctionId() != null) {
            httpSetting.putMapParams("functionId", httpSetting.getFunctionId());
            String jsonParamsString = httpSetting.getJsonParamsString();
            if (httpSetting.getMapParams() == null || !httpSetting.getMapParams().containsKey("body")) {
                httpSetting.putMapParams("body", jsonParamsString);
            }
        }
        if (TextUtils.isEmpty(httpSetting.getUrl())) {
            if (!TextUtils.isEmpty(httpSetting.getUrlPath())) {
                sb2 = new StringBuilder();
                sb2.append("https://");
                sb2.append(httpSetting.getHost());
                sb2.append("/");
                urlPath = httpSetting.getUrlPath();
            } else if (JDHttpTookit.getEngine().isThirdApp()) {
                sb2 = new StringBuilder();
                sb2.append("https://");
                sb2.append(httpSetting.getHost());
                urlPath = HttpConstant.DEFAULT_HTTP_PATH_THIRD_PARTY;
            } else {
                sb2 = new StringBuilder();
                sb2.append("https://");
                sb2.append(httpSetting.getHost());
                urlPath = HttpConstant.DEFAULT_HTTP_PATH_MALL;
            }
            sb2.append(urlPath);
            httpSetting.setUrl(sb2.toString());
        } else {
            try {
                httpSetting.setHost(new URL(httpSetting.getUrl()).getHost());
            } catch (MalformedURLException unused) {
                if (OKLog.E) {
                    OKLog.e(TAG, "MalformedURLException:" + httpSetting.getUrl());
                }
            }
        }
        if (httpSetting.getAttempts() == 0) {
            httpSetting.setAttempts(attempts);
        }
        if (httpSetting.getAttemptsTime() == 0) {
            httpSetting.setAttemptsTime(attemptsTime);
        }
        if (httpSetting.getConnectTimeout() == 0) {
            httpSetting.setConnectTimeout(connectTimeout);
        }
        if (httpSetting.getType() == 5000 || httpSetting.getType() == 500) {
            httpSetting.setPost(false);
        }
        if (httpSetting.getType() == 5000) {
            httpSetting.setLocalFileCache(true);
            httpSetting.setLocalFileCacheTime(2592000000L);
        }
        if (httpSetting.isForeverCache()) {
            httpSetting.setLocalFileCacheTime(3153600000000L);
            httpSetting.setLocalFileCache(true);
        }
        Map<String, String> commonPostParams = JDHttpTookit.getEngine().getStatInfoConfigImpl().getCommonPostParams(httpSetting);
        if (commonPostParams != null && !commonPostParams.isEmpty()) {
            httpSetting.putCustomMapParams(commonPostParams);
        }
        Map<String, String> commonEncryptPostParams = JDHttpTookit.getEngine().getStatInfoConfigImpl().getCommonEncryptPostParams(httpSetting);
        if (commonEncryptPostParams != null && !commonEncryptPostParams.isEmpty()) {
            httpSetting.putCustomEncryptMapParams(commonEncryptPostParams);
        }
        return httpSetting;
    }

    public static void setupParams(HttpRequest httpRequest) {
        if (JDHttpTookit.getEngine().isThirdApp() || httpRequest.getHttpSetting().shouldColorSign()) {
            ParamBuilderForThirdApp.setupParams(httpRequest);
        } else if (httpRequest.getHttpSetting().isUseCompatibleMode()) {
            ParamBuilderForJDMallV2.setupParams(httpRequest);
        } else {
            ParamBuilderForJDMall.setupParams(httpRequest);
        }
    }

    protected static void addStatQueryParam(HttpSetting httpSetting, String text2, String text22) {
        if (!httpSetting.isNeedExtraStatisticParam() || httpSetting.getType() == 6000 || httpSetting.getType() == 500) {
            return;
        }
        addStateQueryParamInternal(httpSetting, JDHttpTookit.getEngine().getStatInfoConfigImpl().getStatisticReportString(httpSetting.getFunctionId(), httpSetting.isNeedGlobalInitialization(), httpSetting.isNeedLoal(), httpSetting.isEnableEncryptTransmission(), httpSetting.getCustomEncryptMapParam(), text22), text2);
    }
}
