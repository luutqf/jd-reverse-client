package com.jingdong.jdsdk.network.dispatch;

import android.app.Activity;
import android.text.TextUtils;
import com.android.volley.LibType;
import com.jd.framework.network.error.JDError;
import com.jd.framework.network.request.JDRequest;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.network.toolbox.AbstractJDRequestFactory;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.jdsdk.network.toolbox.HttpGroupAdapter;
import com.jingdong.jdsdk.network.toolbox.HttpRequest;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.jdsdk.network.toolbox.HttpSettingTool;
import com.jingdong.jdsdk.network.toolbox.JDAdRequestFactory;
import com.jingdong.jdsdk.network.toolbox.JDByteArrayRequestFactory;
import com.jingdong.jdsdk.network.toolbox.JDFileRequestFactory;
import com.jingdong.jdsdk.network.toolbox.JDImageRequestFactory;
import com.jingdong.jdsdk.network.toolbox.JDJsonArrayRequestFactory;
import com.jingdong.jdsdk.network.toolbox.JDJsonRequestFactory;
import com.jingdong.jdsdk.network.toolbox.JDSSERequestFactory;
import com.jingdong.jdsdk.network.utils.HttpUiBaseHelper;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/dispatch/RequestFactory.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>create</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class RequestFactory {
    private final AbstractJDRequestFactory jsonFactory = new JDJsonRequestFactory();
    private final AbstractJDRequestFactory jsonArrayFactory = new JDJsonArrayRequestFactory();
    private final AbstractJDRequestFactory byteArrayFactory = new JDByteArrayRequestFactory();
    private final AbstractJDRequestFactory imageFactory = new JDImageRequestFactory();
    private final AbstractJDRequestFactory fileFactory = new JDFileRequestFactory();
    private final AbstractJDRequestFactory sseFactory = new JDSSERequestFactory();
    private final AbstractJDRequestFactory adFactory = new JDAdRequestFactory();

    /* JADX WARN: Code duplicated, block: B:20:0x004c  */
    public <T> JDRequest<T> create(RequestContext<T> requestContext) throws JDError {
        AbstractJDRequestFactory abstractJDRequestFactory;
        if (requestContext == null || requestContext.getHttpRequest() == null) {
            throw new IllegalArgumentException("An HttpRequest context is required");
        }
        HttpRequest httpRequest = requestContext.getHttpRequest();
        HttpSetting setting = requestContext.getSetting();
        HttpGroup httpGroup = setting.getHttpGroup();
        if (!(httpGroup instanceof HttpGroupAdapter)) {
            throw new IllegalStateException("HttpGroupAdapter is required for dispatched requests");
        }
        if (setting.getType() == 0) {
            setting.setType(httpGroup.getHttpGroupSetting().getType());
        }
        if (setting.getPriority() == 0) {
            int type = setting.getType();
            if (type == 500) {
                setting.setPriority(500);
            } else if (type == 2000) {
                setting.setPriority(1000);
            } else if (type == 5000) {
                setting.setPriority(5000);
            } else if (type == 1000 || type == 1001) {
                setting.setPriority(1000);
            }
        }
        if (setting.isTopPriority()) {
            setting.setPriority(10000);
        }
        if (setting.getMetrics() != null) {
            setting.getMetrics().startWrapRequestTime = System.currentTimeMillis();
        }
        if (httpRequest.isStop() || requestContext.isCanceled()) {
            requestContext.cancel();
            return null;
        }
        HttpGroup.OnReadyListener onReadyListener = setting.getOnReadyListener();
        if (onReadyListener != null) {
            onReadyListener.onReady(setting);
            if (!setting.isReady()) {
                throw new JDError(HttpError.EXCEPTION_MESSAGE_NO_READY);
            }
        }
        JDHttpTookit.Engine engine = JDHttpTookit.getEngine();
        if (engine == null || engine.getNetworkControllerImpl() == null || !engine.getNetworkControllerImpl().isAllowNetworkConnection()) {
            throw new JDError("Network is forbidden before user allow the network connection tips.");
        }
        if (httpRequest.isStop() || requestContext.isCanceled()) {
            requestContext.cancel();
            return null;
        }
        int type2 = setting.getType();
        if (type2 != 500 && type2 != 6000 && type2 != 6001) {
            if (TextUtils.isEmpty(setting.getCurrentPageName())) {
                try {
                    Activity currentMyActivity = engine.getAppProxy().getCurrentMyActivity();
                    if (currentMyActivity != null) {
                        setting.setCurrentPageName(currentMyActivity.toString());
                    }
                } catch (Throwable unused) {
                }
            }
            HttpSettingTool.setupParams(httpRequest);
            HttpUiBaseHelper httpUiHelper = httpGroup.getHttpGroupSetting().getHttpUiHelper();
            if (httpUiHelper != null) {
                httpUiHelper.tryEffect(httpGroup.getHttpGroupSetting(), setting);
            }
        }
        if (httpRequest.isStop() || requestContext.isCanceled()) {
            requestContext.cancel();
            return null;
        }
        String finalUrl = setting.getFinalUrl();
        if (TextUtils.isEmpty(finalUrl)) {
            finalUrl = setting.getUrl();
        }
        if (type2 == 500) {
            abstractJDRequestFactory = this.fileFactory;
        } else if (type2 == 2000) {
            abstractJDRequestFactory = this.byteArrayFactory;
        } else if (type2 == 5000) {
            abstractJDRequestFactory = this.imageFactory;
        } else if (type2 == 1000) {
            abstractJDRequestFactory = this.jsonFactory;
        } else if (type2 != 1001) {
            switch (type2) {
                case 6000:
                case 6001:
                    abstractJDRequestFactory = this.adFactory;
                    break;
                case 6002:
                case 6003:
                case 6004:
                    abstractJDRequestFactory = this.sseFactory;
                    break;
                default:
                    throw new JDError("Unsupported request type: " + type2);
            }
        } else {
            abstractJDRequestFactory = this.jsonArrayFactory;
        }
        ((HttpGroupAdapter) httpGroup).onRequestPrepared();
        boolean flag = type2 == 1000 || type2 == 1001 || type2 == 2000 || type2 == 5000;
        boolean zIsForceStandardProtocol = setting.isForceStandardProtocol();
        if (flag) {
            try {
                setting.setForceStandardProtocol(true);
            } catch (Throwable error2) {
                if (flag) {
                    setting.setForceStandardProtocol(zIsForceStandardProtocol);
                }
                throw error2;
            }
        }
        JDRequest<T> jDRequestCreateJDRequest = abstractJDRequestFactory.createJDRequest(httpGroup, httpRequest, setting, finalUrl);
        if (flag) {
            setting.setForceStandardProtocol(zIsForceStandardProtocol);
        }
        if (jDRequestCreateJDRequest == null) {
            throw new JDError("Request factory returned no request for type: " + type2);
        }
        if (flag) {
            jDRequestCreateJDRequest.setForcePP(false);
            jDRequestCreateJDRequest.setNetLibType(LibType.type_okhttp);
            if (!zIsForceStandardProtocol) {
                jDRequestCreateJDRequest.setNetLibType(LibType.type_cronet);
            }
        }
        if (httpRequest.isStop() || requestContext.isCanceled()) {
            requestContext.cancel();
            return null;
        }
        if (setting.getMetrics() != null) {
            setting.getMetrics().startQueueTime = System.currentTimeMillis();
        }
        return jDRequestCreateJDRequest;
    }
}
