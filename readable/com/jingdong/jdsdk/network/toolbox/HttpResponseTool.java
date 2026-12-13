package com.jingdong.jdsdk.network.toolbox;

import android.text.TextUtils;
import com.jd.framework.json.JDJSONObject;
import com.jingdong.common.network.SignatureAlertController;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.network.config.RuntimeConfigHelper;
import com.jingdong.jdsdk.utils.JSONObjectProxy;
import com.jingdong.sdk.oklog.OKLog;
import java.io.UnsupportedEncodingException;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/HttpResponseTool.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`JSON_CODE_ANTI_BRUSH`、`JSON_CODE_ENCRYPT_FAIL`、`JSON_CODE_GATEWAY_QUEUE`、`JSON_CODE_GATEWAY_STALE`、`JSON_CODE_HARD_VERIFY`、`JSON_CODE_LOGIN_STATUS`、`JSON_CODE_OK`、`JSON_CODE_PARAM_ERROR`、`JSON_CODE_PAY_VERIFY`、`JSON_CODE_SAFETY_FAILED`、`JSON_CODE_SERVER_ERROR`、`JSON_CODE_SIGNATURE`。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>checkSucceed</code></td><td>3</td></tr>
 * <tr><td>2</td><td>public</td><td><code>handlerEncrypt</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class HttpResponseTool {
    public static final int JSON_CODE_ANTI_BRUSH = 602;
    public static final int JSON_CODE_ENCRYPT_FAIL = 731;
    public static final int JSON_CODE_GATEWAY_QUEUE = 601;
    public static final int JSON_CODE_GATEWAY_STALE = 603;
    public static final int JSON_CODE_HARD_VERIFY = 605;
    public static final int JSON_CODE_LOGIN_STATUS = 3;
    public static final int JSON_CODE_OK = 0;
    public static final int JSON_CODE_PARAM_ERROR = 2;
    public static final int JSON_CODE_PAY_VERIFY = 40;
    public static final int JSON_CODE_SAFETY_FAILED = 604;
    public static final int JSON_CODE_SERVER_ERROR = -1;
    public static final int JSON_CODE_SIGNATURE = 600;
    public static final int JSON_CODE_UNKNOWN = 1;
    public static final String TAG = "HttpResponseTool";
    public static final int X_RP_CODE = 606;

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> int checkSucceed(T t11, HttpSetting httpSetting, HttpResponse httpResponse) throws HttpError {
        String string;
        if (t11 == 0) {
            if (OKLog.D) {
                OKLog.d(TAG, "checkSucceed() ---> 接收到无返回内容的请求，按照成功对待");
            }
            return 0;
        }
        String functionId = httpSetting.getFunctionId();
        Map<String, String> header = httpResponse.getHeader();
        if (OKLog.D) {
            OKLog.d(TAG, functionId + " - checkSucceed jsonObject:" + t11);
        }
        try {
            Integer numValueOf = Integer.valueOf(t11 instanceof JSONObject ? ((JSONObject) t11).optString("code", "0") : ((JDJSONObject) t11).optString("code", "0"));
            try {
                string = t11 instanceof JSONObject ? ((JSONObject) t11).getString("msg") : ((JDJSONObject) t11).getString("msg");
            } catch (Exception unused) {
                string = null;
            }
            if (numValueOf != null && numValueOf.intValue() != 0) {
                if (RuntimeConfigHelper.enableJsonCodeEventListener()) {
                    try {
                        JDHttpTookit.getEngine().getBusinessJsonCodeEventListener().onJsonCodeReceive(numValueOf.toString(), httpSetting, httpResponse);
                    } catch (Throwable error2) {
                        error2.printStackTrace();
                    }
                }
                if (numValueOf.intValue() == 601 || numValueOf.intValue() == 731 || numValueOf.intValue() == 604 || numValueOf.intValue() == 605) {
                    return numValueOf.intValue();
                }
                if (header != null && header.containsKey(HttpConstant.REQUEST_PARAM_COLOR_SIGN_MESSAGE) && TextUtils.equals(header.get(HttpConstant.REQUEST_PARAM_COLOR_SIGN_MESSAGE), HttpConstant.REQUEST_PARAM_COLOR_SIGN_STALE)) {
                    return 603;
                }
                HttpError httpError = new HttpError();
                httpError.setErrorCode(3);
                if (numValueOf.intValue() == 3) {
                    JDHttpTookit.getEngine().getLoginUserControllerImpl().reportCode3(functionId);
                    httpError.setErrorCode(33);
                }
                if (numValueOf.intValue() == -1) {
                    httpError.setErrorCode(4);
                }
                if (numValueOf.intValue() == 1 || numValueOf.intValue() == 2 || numValueOf.intValue() == 600) {
                    httpError.setErrorCode(5);
                }
                if (numValueOf.intValue() == 602) {
                    httpError.setErrorCode(55);
                }
                if (numValueOf.intValue() != 40 && JDHttpTookit.getEngine().isEnableBusinessLayerCheck()) {
                    httpError.setJsonCode(numValueOf.intValue());
                    httpError.setMessage(string);
                    httpError.setHttpResponse(httpResponse);
                    httpError.setNoRetry(true);
                    throw httpError;
                }
            }
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
            return 0;
        } catch (NumberFormatException error11) {
            throw new HttpError(error11);
        }
    }

    public static JSONObjectProxy handlerEncrypt(JSONObjectProxy jsonObjectProxy) throws JSONException, UnsupportedEncodingException {
        return SignatureAlertController.handlerEncrypt(jsonObjectProxy);
    }
}
