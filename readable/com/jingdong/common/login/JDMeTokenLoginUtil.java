package com.jingdong.common.login;

import android.text.TextUtils;
import com.jingdong.common.utils.UserUtil;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.oklog.OKLog;
import java.util.HashMap;
import jd.wjlogin_sdk.common.listener.OnDataCallback;
import jd.wjlogin_sdk.model.ErrorResult;
import jd.wjlogin_sdk.model.FailResult;
import jd.wjlogin_sdk.model.SuccessResult;
import jd.wjlogin_sdk.model.TokenLoginAction;
import jd.wjlogin_sdk.model.TokenLoginResult;
import org.json.JSONException;
import org.json.JSONObject;
import performance.jd.jdreportperformance.JDReportInterface;
import performance.jd.jdreportperformance.bizmonitor.BizMonitorParam;

/**
 * 逆向注释：`com/jingdong/common/login/JDMeTokenLoginUtil.java`
 *
 * <p>模块：登录链路。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>jdMeTokenLogin</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onFail</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onSuccess</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>performReport</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDMeTokenLoginUtil {
    private static final String TAG = "WJLogin.JDMeTokenLoginUtil";

    public static void jdMeTokenLogin(final String text2, final JDMeTokenLoginCallback jDMeTokenLoginCallback) {
        try {
            JSONObject json2 = new JSONObject(text2);
            UserUtil.getWJLoginHelper().jdMeTokenLogin(json2.optString("token", ""), json2.optString("codeType", ""), new OnDataCallback<SuccessResult>() { // from class: com.jingdong.common.login.JDMeTokenLoginUtil.1
                @Override // jd.wjlogin_sdk.common.listener.OnCommonCallback
                public void onError(ErrorResult errorResult) {
                    if (OKLog.D) {
                        OKLog.d(JDMeTokenLoginUtil.TAG, "jdMeTokenLogin onError");
                    }
                    String errorMsg = "矮油，程序出错了";
                    int errorCode = -102;
                    if (jDMeTokenLoginCallback == null) {
                        JDMeTokenLoginUtil.performReport("jdMeTokenLoginError", "-102", "矮油，程序出错了", text2);
                        return;
                    }
                    if (errorResult != null) {
                        errorMsg = errorResult.getErrorMsg();
                        errorCode = errorResult.getErrorCode();
                    }
                    JSONObject json22 = new JSONObject();
                    try {
                        json22.put("code", errorCode);
                        json22.put("msg", errorMsg);
                    } catch (JSONException error11) {
                        error11.printStackTrace();
                    }
                    JDMeTokenLoginUtil.performReport("jdMeTokenLoginError", errorCode + "", errorMsg, text2);
                    jDMeTokenLoginCallback.onFail(json22);
                }

                @Override // jd.wjlogin_sdk.common.listener.OnCommonCallback
                public void onFail(FailResult failResult) {
                    if (OKLog.D) {
                        OKLog.d(JDMeTokenLoginUtil.TAG, "jdMeTokenLogin onFail");
                    }
                    String message = "矮油，程序出错了";
                    byte replyCode = -102;
                    if (jDMeTokenLoginCallback == null) {
                        JDMeTokenLoginUtil.performReport("jdMeTokenLoginFail", "-102", "矮油，程序出错了", text2);
                        return;
                    }
                    if (failResult != null) {
                        message = failResult.getMessage();
                        replyCode = failResult.getReplyCode();
                    }
                    JSONObject json22 = new JSONObject();
                    try {
                        json22.put("code", (int) replyCode);
                        json22.put("msg", message);
                    } catch (JSONException error11) {
                        error11.printStackTrace();
                    }
                    JDMeTokenLoginUtil.performReport("jdMeTokenLoginFail", ((int) replyCode) + "", message, text2);
                    jDMeTokenLoginCallback.onFail(json22);
                }

                /* JADX WARN: Code duplicated, block: B:24:0x0054 A[Catch: Exception -> 0x000d, TryCatch #0 {Exception -> 0x000d, blocks: (B:2:0x0000, B:4:0x0004, B:7:0x0010, B:10:0x001b, B:12:0x0028, B:14:0x002f, B:16:0x0038, B:18:0x0041, B:21:0x004b, B:26:0x006d, B:28:0x007e, B:25:0x0058, B:24:0x0054), top: B:32:0x0000 }] */
                @Override // jd.wjlogin_sdk.common.listener.OnDataCallback
                public void onSuccess(SuccessResult successResult) {
                    String text22;
                    try {
                        if (OKLog.D) {
                            OKLog.d(JDMeTokenLoginUtil.TAG, "jdMeTokenLogin onSuccess");
                        }
                        TokenLoginResult tokenLoginResult = successResult.getTokenLoginResult();
                        String loginType = TokenLoginAction.JDMENEWLOGIN;
                        if (tokenLoginResult != null) {
                            String previousPin = tokenLoginResult.getPreviousPin();
                            loginType = tokenLoginResult.getLoginType();
                            text22 = previousPin;
                        } else {
                            text22 = "";
                        }
                        if (TextUtils.isEmpty(loginType)) {
                            LoginUserBase.saveInfoAfterLogin(0);
                        } else if (loginType.equals(TokenLoginAction.LOCAL_SWITCH) || loginType.equals("switch") || loginType.equals(TokenLoginAction.SERVICE_SWITCH)) {
                            SafetyManager.putString(LoginConstans.NEED_SEND_USER_SWITCH, LoginConstans.VALUE_JDMETOKENLOGIN);
                            SafetyManager.putString(LoginConstans.USER_SWITCH_LAST_PIN, text22);
                            LoginUserBase.saveInfoAfterLogin(0, 2);
                            SafetyManager.putString(LoginConstans.LOGIN_LAST_WAY, "");
                        } else if (!loginType.equals(TokenLoginAction.COVER)) {
                            LoginUserBase.saveInfoAfterLogin(0);
                        }
                        JDMeTokenLoginUtil.performReport("jdMeTokenLoginSuccess", "0", "登录成功", text2);
                        JDMeTokenLoginCallback jDMeTokenLoginCallback2 = jDMeTokenLoginCallback;
                        if (jDMeTokenLoginCallback2 != null) {
                            jDMeTokenLoginCallback2.onSuccess();
                        }
                    } catch (Exception error11) {
                        error11.printStackTrace();
                    }
                }
            });
        } catch (JSONException error11) {
            error11.printStackTrace();
        }
    }

    public static void performReport(String text2, String text22, String text3, String text4) {
        try {
            if (OKLog.D) {
                OKLog.d(TAG, "jdMeTokenLogin performReport");
            }
            BizMonitorParam bizMonitorParam = new BizMonitorParam();
            bizMonitorParam.bizId = "77";
            bizMonitorParam.eventName = text2;
            bizMonitorParam.page = "jdMeTokenLogin";
            HashMap map = new HashMap();
            map.put("currentTime", System.currentTimeMillis() + "");
            map.put("code", text22);
            map.put("msg", text3);
            map.put("jdMeToken", text4);
            JDReportInterface.reportCustomData(JdSdk.getInstance().getApplication(), bizMonitorParam, map);
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }
}
