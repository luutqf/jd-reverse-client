package com.jingdong.jdsdk.network.toolbox;

import android.net.Uri;
import android.text.TextUtils;
import com.android.volley.toolbox.ContentType;
import com.huawei.hms.framework.common.ContainerUtils;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.network.dependency.IStatInfoConfig;
import com.jingdong.jdsdk.network.utils.HttpUtils;
import com.jingdong.sdk.oklog.OKLog;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/ParamBuilderForThirdApp.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（8 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>getCustomBodyParam</code></td><td>1</td></tr>
 * <tr><td>2</td><td>private</td><td><code>removeDuplicationParam</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>setServerTimeOffset</code></td><td>1</td></tr>
 * <tr><td>4</td><td>private</td><td><code>setupBaseUrl</code></td><td>1</td></tr>
 * <tr><td>5</td><td>private</td><td><code>setupClearTextUrl</code></td><td>3</td></tr>
 * <tr><td>6</td><td>private</td><td><code>setupEncryptUrl</code></td><td>5</td></tr>
 * <tr><td>7</td><td>public</td><td><code>setupParams</code></td><td>1</td></tr>
 * <tr><td>8</td><td>private</td><td><code>signatureFromJava</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ParamBuilderForThirdApp extends HttpSettingTool {
    private static String TAG = "ParamBuilderForThirdApp";
    private static AtomicLong sServerTimeOffset = new AtomicLong(0);

    private static Map<String, String> getCustomBodyParam(HttpSetting httpSetting) {
        HashMap map = new HashMap();
        if (httpSetting.getCustomMapParam() != null) {
            map.putAll(httpSetting.getCustomMapParam());
        }
        if (httpSetting.getCustomEncryptMapParam() != null) {
            map.putAll(httpSetting.getCustomEncryptMapParam());
        }
        return map;
    }

    private static void removeDuplicationParam(HttpSetting httpSetting) {
        if (httpSetting.getType() == 5000 || httpSetting.getType() == 500) {
            return;
        }
        if ((httpSetting.getCustomMapParam() == null || httpSetting.getCustomMapParam().isEmpty()) && (httpSetting.getCustomEncryptMapParam() == null || httpSetting.getCustomEncryptMapParam().isEmpty())) {
            if (OKLog.D) {
                OKLog.d(TAG, "id:" + httpSetting.getId() + "无用户自定义参数-->> ");
                return;
            }
            return;
        }
        try {
            Uri uri = Uri.parse(httpSetting.getUrl());
            Uri.Builder builderBuildUpon = uri.buildUpon();
            builderBuildUpon.clearQuery();
            HashMap map = new HashMap();
            for (String text2 : uri.getQueryParameterNames()) {
                map.put(text2, uri.getQueryParameter(text2));
            }
            if (httpSetting.getCustomMapParam() != null && !httpSetting.getCustomMapParam().isEmpty()) {
                Iterator<Map.Entry<String, String>> it = httpSetting.getCustomMapParam().entrySet().iterator();
                while (it.hasNext()) {
                    map.remove(it.next().getKey());
                }
            }
            if (httpSetting.getCustomEncryptMapParam() != null && !httpSetting.getCustomEncryptMapParam().isEmpty()) {
                Iterator<Map.Entry<String, String>> it2 = httpSetting.getCustomEncryptMapParam().entrySet().iterator();
                while (it2.hasNext()) {
                    map.remove(it2.next().getKey());
                }
            }
            for (String text22 : map.keySet()) {
                builderBuildUpon.appendQueryParameter(text22, (String) map.get(text22));
            }
            httpSetting.setUrl(builderBuildUpon.build().toString());
        } catch (Throwable error2) {
            error2.printStackTrace();
        }
    }

    public static void setServerTimeOffset(long value) {
        sServerTimeOffset.set(value);
    }

    private static void setupBaseUrl(HttpSetting httpSetting) {
        String strMergerUrlAndParams;
        if (!httpSetting.isPost()) {
            strMergerUrlAndParams = HttpGroup.mergerUrlAndParams(httpSetting.getUrl(), httpSetting.getMapParams());
        } else {
            if (httpSetting.getMapParams() == null) {
                return;
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(httpSetting.getUrl());
            if (!httpSetting.getMapParams().isEmpty()) {
                stringBuffer.append("?");
                for (String text2 : httpSetting.getMapParams().keySet()) {
                    String text22 = httpSetting.getMapParams().get(text2);
                    if (!"body".equalsIgnoreCase(text2)) {
                        stringBuffer.append(text2 + ContainerUtils.KEY_VALUE_DELIMITER + text22 + ContainerUtils.FIELD_DELIMITER);
                    }
                }
            }
            if (stringBuffer.charAt(stringBuffer.length() - 1) == '&') {
                stringBuffer.deleteCharAt(stringBuffer.length() - 1);
            }
            strMergerUrlAndParams = stringBuffer.toString();
        }
        httpSetting.setUrl(strMergerUrlAndParams);
    }

    private static void setupClearTextUrl(HttpSetting httpSetting, String text2, String text22) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(httpSetting.getUrl());
        if (!httpSetting.isPost()) {
            try {
                String strEncode = URLEncoder.encode(text2, "UTF-8");
                stringBuffer.append(HttpUtils.convert2FromFormat("body"));
                stringBuffer.append(strEncode);
            } catch (Throwable unused) {
            }
            try {
                Map<String, String> customBodyParam = getCustomBodyParam(httpSetting);
                if (!customBodyParam.isEmpty()) {
                    for (String text3 : customBodyParam.keySet()) {
                        if (!TextUtils.isEmpty(text3) && !TextUtils.isEmpty(customBodyParam.get(text3))) {
                            stringBuffer.append(ContainerUtils.FIELD_DELIMITER);
                            stringBuffer.append(text3);
                            stringBuffer.append(ContainerUtils.KEY_VALUE_DELIMITER);
                            stringBuffer.append(URLEncoder.encode(customBodyParam.get(text3), "UTF-8"));
                        }
                    }
                }
            } catch (Throwable unused2) {
            }
        }
        if (!TextUtils.isEmpty(text22)) {
            stringBuffer.append(text22);
        }
        httpSetting.setUrl(stringBuffer.toString());
    }

    /* JADX WARN: Code duplicated, block: B:19:0x008b A[Catch: all -> 0x00c6, TryCatch #0 {all -> 0x00c6, blocks: (B:12:0x0069, B:14:0x006f, B:16:0x0079, B:17:0x0085, B:19:0x008b, B:21:0x0097, B:23:0x00a7), top: B:35:0x0069 }] */
    private static void setupEncryptUrl(HttpSetting httpSetting, String text2, String text22, String text3, String text4) {
        String strEncode;
        String strConvert2FromFormat;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(text2);
        stringBuffer.append(text3);
        httpSetting.setUrl(stringBuffer.toString());
        HttpSettingTool.addCustomQueryParam(httpSetting);
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(httpSetting.getUrl());
        if (!httpSetting.isPost()) {
            try {
                try {
                    if (httpSetting.isEncryptBody()) {
                        String strEncryptBody = JDHttpTookit.getEngine().getStatInfoConfigImpl().encryptBody(text22);
                        if (!TextUtils.isEmpty(strEncryptBody)) {
                            strEncode = URLEncoder.encode(strEncryptBody, "UTF-8");
                            stringBuffer2.append(HttpUtils.convert2FromFormat(HttpConstant.REQUEST_PARAM_BEF));
                            stringBuffer2.append("1");
                            strConvert2FromFormat = HttpUtils.convert2FromFormat("body");
                        } else if (httpSetting.getCustomMapParam() != null && !httpSetting.getCustomMapParam().isEmpty()) {
                            for (String text5 : httpSetting.getCustomMapParam().keySet()) {
                                if (TextUtils.isEmpty(text5) && !TextUtils.isEmpty(httpSetting.getCustomMapParam().get(text5))) {
                                    stringBuffer2.append(ContainerUtils.FIELD_DELIMITER);
                                    stringBuffer2.append(text5);
                                    stringBuffer2.append(ContainerUtils.KEY_VALUE_DELIMITER);
                                    stringBuffer2.append(URLEncoder.encode(httpSetting.getCustomMapParam().get(text5), "UTF-8"));
                                }
                            }
                        }
                    } else {
                        strEncode = URLEncoder.encode(text22, "UTF-8");
                        strConvert2FromFormat = HttpUtils.convert2FromFormat("body");
                    }
                    stringBuffer2.append(strConvert2FromFormat);
                    stringBuffer2.append(strEncode);
                } catch (Throwable unused) {
                }
                if (httpSetting.getCustomMapParam() != null) {
                    while (r6.hasNext()) {
                        if (TextUtils.isEmpty(text5)) {
                        }
                    }
                }
            } catch (Throwable unused2) {
            }
        } else if (httpSetting.isEncryptBody()) {
            stringBuffer2.append(HttpUtils.convert2FromFormat(HttpConstant.REQUEST_PARAM_BEF));
            stringBuffer2.append("1");
        }
        if (!TextUtils.isEmpty(text4)) {
            stringBuffer2.append(text4);
        }
        httpSetting.setUrl(stringBuffer2.toString());
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0187 A[Catch: all -> 0x018f, TryCatch #1 {all -> 0x018f, blocks: (B:51:0x017c, B:53:0x0187, B:55:0x0191, B:57:0x0197, B:59:0x019d, B:60:0x01a4, B:62:0x01aa, B:63:0x01b2, B:65:0x01b8, B:67:0x01c4, B:69:0x01d0), top: B:85:0x017c }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01aa A[Catch: all -> 0x018f, TryCatch #1 {all -> 0x018f, blocks: (B:51:0x017c, B:53:0x0187, B:55:0x0191, B:57:0x0197, B:59:0x019d, B:60:0x01a4, B:62:0x01aa, B:63:0x01b2, B:65:0x01b8, B:67:0x01c4, B:69:0x01d0), top: B:85:0x017c }] */
    /* JADX WARN: Code duplicated, block: B:65:0x01b8 A[Catch: all -> 0x018f, TryCatch #1 {all -> 0x018f, blocks: (B:51:0x017c, B:53:0x0187, B:55:0x0191, B:57:0x0197, B:59:0x019d, B:60:0x01a4, B:62:0x01aa, B:63:0x01b2, B:65:0x01b8, B:67:0x01c4, B:69:0x01d0), top: B:85:0x017c }] */
    public static void setupParams(HttpRequest httpRequest) {
        HashMap map;
        String strEncode;
        String strConvert2FromFormat;
        HttpSetting httpSetting = HttpSettingTool.setupBaseParams(httpRequest);
        String appId = httpSetting.getAppId();
        if (TextUtils.isEmpty(appId)) {
            appId = JDHttpTookit.getEngine().getAppId();
        }
        httpSetting.putMapParams("appid", appId);
        httpSetting.putMapParams(HttpConstant.REQUEST_PARAM_T, String.valueOf(System.currentTimeMillis() + sServerTimeOffset.get()));
        String uUIDFromSetting = HttpSettingTool.getUUIDFromSetting(httpSetting);
        String bodyParam = HttpSettingTool.getBodyParam(httpSetting);
        if (httpSetting.isNeedExtraStatisticParam()) {
            Map<String, String> colorStatParamStr = JDHttpTookit.getEngine().getStatInfoConfigImpl().getColorStatParamStr(httpSetting.isNeedGlobalInitialization(), httpSetting.isNeedLoal(), httpSetting.isEnableEncryptTransmission(), httpSetting.getCustomEncryptMapParam(), uUIDFromSetting);
            String strSignatureFromJava = "";
            if (colorStatParamStr == null || colorStatParamStr.isEmpty()) {
                setupBaseUrl(httpSetting);
                HttpSettingTool.addCustomQueryParam(httpSetting);
                removeDuplicationParam(httpSetting);
                if (JDHttpTookit.getEngine().isNeedVerifySignature() && httpSetting.needSignature()) {
                    httpSetting.getMapParams().remove("appid");
                    httpSetting.getMapParams().remove(HttpConstant.REQUEST_PARAM_T);
                    strSignatureFromJava = (httpSetting.isPost() && httpSetting.getRequestContentType() == ContentType.TYPE_JSON) ? signatureFromJava(httpSetting, "") : signatureFromJava(httpSetting, bodyParam);
                }
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(httpSetting.getUrl());
                if (!httpSetting.isPost()) {
                    try {
                        try {
                            if (httpSetting.isEncryptBody() && httpSetting.isEnableEncryptTransmission()) {
                                String strEncryptBody = JDHttpTookit.getEngine().getStatInfoConfigImpl().encryptBody(bodyParam);
                                if (TextUtils.isEmpty(strEncryptBody)) {
                                    map = new HashMap();
                                    if (httpSetting.getCustomMapParam() != null) {
                                        map.putAll(httpSetting.getCustomMapParam());
                                    }
                                    if (!httpSetting.isEnableEncryptTransmission() && httpSetting.getCustomEncryptMapParam() != null) {
                                        map.putAll(httpSetting.getCustomEncryptMapParam());
                                    }
                                    if (!map.isEmpty()) {
                                        for (String text2 : map.keySet()) {
                                            if (TextUtils.isEmpty(text2) && !TextUtils.isEmpty((CharSequence) map.get(text2))) {
                                                stringBuffer.append(ContainerUtils.FIELD_DELIMITER);
                                                stringBuffer.append(text2);
                                                stringBuffer.append(ContainerUtils.KEY_VALUE_DELIMITER);
                                                stringBuffer.append(URLEncoder.encode((String) map.get(text2), "UTF-8"));
                                            }
                                        }
                                    }
                                } else {
                                    strEncode = URLEncoder.encode(strEncryptBody, "UTF-8");
                                    stringBuffer.append(HttpUtils.convert2FromFormat(HttpConstant.REQUEST_PARAM_BEF));
                                    stringBuffer.append("1");
                                    strConvert2FromFormat = HttpUtils.convert2FromFormat("body");
                                }
                            } else {
                                strEncode = URLEncoder.encode(bodyParam, "UTF-8");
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
                                while (r3.hasNext()) {
                                    if (TextUtils.isEmpty(text2)) {
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        stringBuffer.append(strConvert2FromFormat);
                        stringBuffer.append(strEncode);
                    } catch (Throwable unused2) {
                    }
                } else if (httpSetting.isEncryptBody()) {
                    stringBuffer.append(HttpUtils.convert2FromFormat(HttpConstant.REQUEST_PARAM_BEF));
                    stringBuffer.append("1");
                }
                if (!TextUtils.isEmpty(strSignatureFromJava)) {
                    stringBuffer.append(strSignatureFromJava);
                }
                httpSetting.setUrl(stringBuffer.toString());
            } else {
                String text22 = colorStatParamStr.get(IStatInfoConfig.KEY_CLEARTEXT);
                String text3 = colorStatParamStr.get(IStatInfoConfig.KEY_ENCRYPT);
                if (!TextUtils.isEmpty(text22)) {
                    setupBaseUrl(httpSetting);
                    String url = httpSetting.getUrl();
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append(url);
                    stringBuffer2.append(text22);
                    httpSetting.setUrl(stringBuffer2.toString());
                    HttpSettingTool.addCustomQueryParam(httpSetting);
                    removeDuplicationParam(httpSetting);
                    if (JDHttpTookit.getEngine().isNeedVerifySignature() && httpSetting.needSignature()) {
                        httpSetting.getMapParams().remove("appid");
                        httpSetting.getMapParams().remove(HttpConstant.REQUEST_PARAM_T);
                        strSignatureFromJava = (httpSetting.isPost() && httpSetting.getRequestContentType() == ContentType.TYPE_JSON) ? signatureFromJava(httpSetting, "") : signatureFromJava(httpSetting, bodyParam);
                    }
                    if (!httpSetting.isEnableEncryptTransmission() || TextUtils.isEmpty(text3)) {
                        setupClearTextUrl(httpSetting, bodyParam, strSignatureFromJava);
                    } else {
                        setupEncryptUrl(httpSetting, url, bodyParam, text3, strSignatureFromJava);
                    }
                }
            }
        }
        HttpSettingTool.doSignUsingJdGuard(httpSetting, bodyParam);
        if (JDHttpTookit.getEngine().getExternalDebugConfigImpl().addFeaturePlayback(httpSetting)) {
            JDHttpTookit.getEngine().getExternalDebugConfigImpl().addMockerIdName(httpSetting);
        }
    }

    private static String signatureFromJava(HttpSetting httpSetting, String text2) {
        String functionId = httpSetting.getFunctionId();
        String secretKey = httpSetting.getSecretKey();
        if (TextUtils.equals(httpSetting.getHost(), "api.jdtest.net")) {
            if (TextUtils.isEmpty(secretKey)) {
                secretKey = JDHttpTookit.getEngine().getTestSecretKey();
            }
        } else if (TextUtils.isEmpty(secretKey)) {
            secretKey = JDHttpTookit.getEngine().getSecretKey();
        }
        if (!TextUtils.isEmpty(functionId) && !TextUtils.isEmpty(secretKey)) {
            try {
                String url = httpSetting.getUrl();
                String strSignature2 = GatewaySignatureHelper.signature2(url, text2, secretKey, getCustomBodyParam(httpSetting));
                if (OKLog.D) {
                    OKLog.d(TAG, "id:" + httpSetting.getId() + "- ..url str -->> " + url);
                    OKLog.d(TAG, "id:" + httpSetting.getId() + "- ..sign str -->> " + strSignature2);
                }
                return strSignature2;
            } catch (Exception unused) {
            }
        }
        return "";
    }
}
