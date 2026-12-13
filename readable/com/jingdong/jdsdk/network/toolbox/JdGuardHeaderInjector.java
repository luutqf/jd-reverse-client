package com.jingdong.jdsdk.network.toolbox;

import android.text.TextUtils;
import com.jingdong.common.network.encrypt.StartColdColorRequestMap;
import com.jingdong.jdsdk.network.utils.ParamEncodeUtil;
import com.jingdong.sdk.oklog.OKLog;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;

/**
 * 网络层 JDG 签名头注入器（摘自 {@code HttpSettingTool.doSignUsingJdGuard}）。
 *
 * <p>调用链（逆向确认）：
 * <pre>
 * HttpSettingTool.doSignUsingJdGuard(httpSetting, body)
 *   → IJDGuardPlugin.genSign(uri, body, contentType, method, isPost)
 *   → JDGuardHelper.getJDGuardPlugin().genSign(...)
 *   → hs.a/hs.e → canonical → os.a.Z → os.c.D → Bridge.entry(101)
 *   → 返回 {"jdgs": "..."} 合并进 HttpSetting.headerMap
 * </pre>
 *
 * <p>即每一个加签请求都会带一个 {@code jdgs} 头，头值就是 JDG 101 的签名串。
 */
public class JdGuardHeaderInjector {

    private static final String TAG = "HttpSettingTool";

    /**
     * 为请求注入 JDG 签名头（原方法 {@code doSignUsingJdGuard(HttpSetting, String)}）。
     *
     * @param httpSetting   请求配置（含 url/functionId/post/headerMap 等）
     * @param requestBody   请求体字符串（GET 时可为空）
     */
    protected static void injectJdGuardHeader(HttpSetting httpSetting, String requestBody) {
        if (JDHttpTookit.getEngine().getJdGuardPlugin() == null) {
            if (OKLog.D) {
                OKLog.e(TAG, "JDGuardPlugin is null");
            }
            return;
        }
        Map<String, String> signedHeaders = null;

        if (!TextUtils.isEmpty(httpSetting.getFunctionId())) {
            // functionId 维度：命中“冷启动颜色请求”忽略名单则跳过加签
            if (StartColdColorRequestMap.shouldIgnoreJDGuard(httpSetting.getFunctionId())) {
                return;
            }
            try {
                String method = httpSetting.isPost() ? "Post" : "Get";
                boolean isPost = httpSetting.isPost();
                String contentType = isPost ? ParamEncodeUtil.DEFAULT_CONTENT_TYPE : null;
                URI uri = buildUri(httpSetting.getUrl());
                signedHeaders = JDHttpTookit.getEngine().getJdGuardPlugin()
                        .genSign(uri, !TextUtils.isEmpty(requestBody) ? requestBody.getBytes() : null,
                                contentType, method, isPost);
            } catch (Throwable error2) {
                if (OKLog.D) {
                    OKLog.e(TAG, "jdguard sign error: " + error2);
                }
            }
            mergeSignedHeaders(httpSetting, signedHeaders);
            return;
        }

        // 无 functionId：按 HttpSetting 自身开关与 postRawBytes 加签
        if (!httpSetting.isEnableJdGuard()) {
            if (OKLog.D) {
                OKLog.d(TAG, "id:" + httpSetting.getId() + " not enable  jdguard");
            }
            return;
        }
        String method = httpSetting.isPost() ? "Post" : "Get";
        boolean isPost = httpSetting.isPost();
        byte[] postRawBytes = httpSetting.getPostRawBytes();
        String contentType = httpSetting.getHeaderMap().get("Content-Type");
        URI uri = buildUri(httpSetting.getUrl());
        try {
            signedHeaders = JDHttpTookit.getEngine().getJdGuardPlugin()
                    .genSign(uri, postRawBytes, contentType, method, isPost);
        } catch (Throwable error3) {
            if (OKLog.D) {
                OKLog.e(TAG, "jdguard sign error: " + error3);
            }
        }
        mergeSignedHeaders(httpSetting, signedHeaders);
    }

    /** 把 genSign 返回的 {"jdgs": ...} 合并进请求头。 */
    private static void mergeSignedHeaders(HttpSetting httpSetting, Map<String, String> signedHeaders) {
        if (signedHeaders == null || signedHeaders.isEmpty()) {
            return;
        }
        Map<String, String> headerMap = httpSetting.getHeaderMap();
        if (headerMap == null || headerMap.isEmpty()) {
            headerMap = new HashMap<>();
        }
        if (OKLog.D) {
            OKLog.d(TAG, "id:" + httpSetting.getId() + ", jdgs: " + signedHeaders.get("jdgs"));
        }
        headerMap.putAll(signedHeaders);
        httpSetting.setHeaderMap(headerMap);
    }

    /** 安全地构造 URI（原代码内联 try/catch）。 */
    private static URI buildUri(String url) {
        try {
            return new URI(url);
        } catch (URISyntaxException unused) {
            return null;
        }
    }
}
