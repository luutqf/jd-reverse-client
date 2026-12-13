package com.jingdong.jdsdk.network.toolbox;

import android.text.TextUtils;
import com.jd.framework.json.JDJSON;
import com.jingdong.common.network.DefaultEffectHttpListener;
import com.jingdong.common.network.HttpGroupUtils;
import com.jingdong.common.network.WindowPopManager;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.network.config.InternalConfiguration;
import com.jingdong.jdsdk.network.config.RuntimeConfigHelper;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/SpecialCodeHandler.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`DEFAULT_HTTP_RETRY`。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>resend</code></td><td>1</td></tr>
 * <tr><td>2</td><td>private</td><td><code>clearLoadingIfDefaultEffect</code></td><td>1</td></tr>
 * <tr><td>3</td><td>private</td><td><code>handle603</code></td><td>3</td></tr>
 * <tr><td>4</td><td>private</td><td><code>handle604</code></td><td>2</td></tr>
 * <tr><td>5</td><td>private</td><td><code>handle731</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>handleSpecialCodeEvent</code></td><td>3</td></tr>
 * <tr><td>7</td><td>public</td><td><code>reportSpecialCodeException</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class SpecialCodeHandler {
    public static final RetryAction DEFAULT_HTTP_RETRY = new RetryAction() { // from class: com.jingdong.jdsdk.network.toolbox.c
        @Override // com.jingdong.jdsdk.network.toolbox.SpecialCodeHandler.RetryAction
        public final void resend(HttpSetting httpSetting) {
            SpecialCodeHandler.lambda$static$0(httpSetting);
        }
    };

    public interface RetryAction {
        void resend(HttpSetting httpSetting);
    }

    private SpecialCodeHandler() {
    }

    private static void clearLoadingIfDefaultEffect(HttpSetting httpSetting) {
        if (httpSetting.getOnEndListener() instanceof DefaultEffectHttpListener) {
            ((DefaultEffectHttpListener) httpSetting.getOnEndListener()).clearMission();
        }
    }

    private static boolean handle603(HttpResponse httpResponse, HttpSetting httpSetting, RetryAction retryAction) {
        if (httpSetting.isGatewaySignFinalRetry) {
            return false;
        }
        httpSetting.isGatewaySignFinalRetry = true;
        try {
            clearLoadingIfDefaultEffect(httpSetting);
            httpSetting.resetHttpSetting();
            try {
                String header = httpResponse.getHeader(HttpConstant.REQUEST_PARAM_COLOR_SIGN_MILLIS);
                if (!TextUtils.isEmpty(header)) {
                    ParamBuilderForThirdApp.setServerTimeOffset(Long.parseLong(header) - System.currentTimeMillis());
                }
            } catch (Throwable unused) {
            }
            retryAction.resend(httpSetting);
        } catch (Throwable error2) {
            if (OKLog.D) {
                error2.printStackTrace();
            }
        }
        return true;
    }

    private static boolean handle604(HttpSetting httpSetting, RetryAction retryAction) {
        InternalConfiguration.encryptFailedNum.incrementAndGet();
        if (httpSetting.isSafetyModeDowngrade) {
            return false;
        }
        httpSetting.isSafetyModeDowngrade = true;
        try {
            clearLoadingIfDefaultEffect(httpSetting);
            JDHttpTookit.getEngine().getPhcEncryptionPlugin().reportGateWayDecryptError(httpSetting.getFunctionId(), httpSetting.getUrl());
            httpSetting.setIsSafeMode(false);
            httpSetting.resetHttpSetting();
            retryAction.resend(httpSetting);
        } catch (Throwable error2) {
            if (OKLog.D) {
                error2.printStackTrace();
            }
        }
        return true;
    }

    private static boolean handle731(HttpSetting httpSetting, RetryAction retryAction) {
        if (httpSetting.isEncryptionDowngrade) {
            return false;
        }
        httpSetting.isEncryptionDowngrade = true;
        try {
            clearLoadingIfDefaultEffect(httpSetting);
            JDHttpTookit.getEngine().getPhcEncryptionPlugin().resendServer731Error(httpSetting.getUrl(), httpSetting.getMapParams() != null ? httpSetting.getMapParams().get("body") : null);
            httpSetting.resetHttpSetting();
            retryAction.resend(httpSetting);
        } catch (Throwable error2) {
            if (OKLog.D) {
                error2.printStackTrace();
            }
        }
        return true;
    }

    public static boolean handleSpecialCodeEvent(HttpResponse httpResponse, HttpSetting httpSetting, RetryAction retryAction) throws HttpError {
        if (httpResponse != null && !httpSetting.shouldShieldWindowPopEvents()) {
            if (WindowPopManager.getInstance().shouldInterceptResponse(httpResponse)) {
                httpSetting.setNeedRetryOnBusinessLayer(false);
                return WindowPopManager.getInstance().checkAndHandlePopWindow(httpResponse, httpSetting);
            }
            int code = httpResponse.getCode();
            if (code == 731) {
                return handle731(httpSetting, retryAction);
            }
            if (code == 604) {
                return handle604(httpSetting, retryAction);
            }
            if (code == 603) {
                return handle603(httpResponse, httpSetting, retryAction);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$0(HttpSetting httpSetting) {
        HttpGroupUtils.getHttpGroupaAsynPool().add(httpSetting);
    }

    public static void reportSpecialCodeException(HttpResponse httpResponse, HttpSetting httpSetting) {
        if (httpResponse == null || httpResponse.getCode() == 0) {
            return;
        }
        if (RuntimeConfigHelper.onlyReportGatewayError()) {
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
        try {
            HttpError httpError = new HttpError();
            httpError.setHttpResponse(httpResponse);
            httpError.setResponseCode(httpResponse.getStatusCode());
            httpError.setJsonCode(httpResponse.getCode());
            JDHttpTookit.getEngine().getExceptionReportDelegate().reportHttpException(httpSetting.getUrl(), httpSetting, httpError, "901");
        } catch (Throwable unused2) {
        }
    }
}
