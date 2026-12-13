package com.jingdong.common.utils;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.network.HttpGroupUtils;
import com.jingdong.common.unification.router.CallBackWithReturnListener;
import com.jingdong.common.unification.router.JDRouter;
import com.jingdong.common.unification.router.JDRouterUrlBuilder;
import com.jingdong.common.unification.router.JDRouterUtil;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.config.Configuration;
import com.jingdong.jdsdk.login.LoginUserHelper;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.jdsdk.utils.JSONObjectProxy;
import com.jingdong.jdsdk.utils.Md5Encrypt;
import com.jingdong.sdk.oklog.OKLog;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/**
 * 逆向注释：`com/jingdong/common/utils/RtcSdkConfig.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（18 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>getUid</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>handleConfig</code></td><td>1</td></tr>
 * <tr><td>4</td><td>private</td><td><code>initSdk</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onComplete</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>onComplete</code></td><td>1</td></tr>
 * <tr><td>8</td><td>private</td><td><code>isConfigOpen</code></td><td>0</td></tr>
 * <tr><td>9</td><td>private</td><td><code>matchTime</code></td><td>2</td></tr>
 * <tr><td>10</td><td>private</td><td><code>request</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>onProgress</code></td><td>2</td></tr>
 * <tr><td>14</td><td>public</td><td><code>onStart</code></td><td>0</td></tr>
 * <tr><td>15</td><td>private</td><td><code>unInitSdk</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>init</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>unInit</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>update</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class RtcSdkConfig {
    private static final String JD_VIDEOGUIDE_APP_ID = "jd.videoguide";
    private static final String JD_VIDEOGUIDE_INSTANCE = "instance.jd.videoguide";
    private static final String KEY_CURDATE_PREFIX = "rtcsdk_config_curdate";
    private static final String KEY_SUBSCRIBED_PREFIX = "rtcsdk_config_subscribed";
    private static final String KEY_WORKTIME_PREFIX = "rtcsdk_config_worktime";
    private static final String TAG = "RtcSdkConfig";
    private static RtcSdkConfig mInstance;

    private RtcSdkConfig() {
    }

    public static RtcSdkConfig getInstance() {
        if (mInstance == null) {
            synchronized (RtcSdkConfig.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new RtcSdkConfig();
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }
        return mInstance;
    }

    private String getUid() {
        if (TextUtils.isEmpty(LoginUserHelper.getInstance().getLoginUser().getLoginUserName())) {
            return null;
        }
        try {
            return Md5Encrypt.md5(LoginUserHelper.getInstance().getLoginUser().getLoginUserName() + "rtcsdk_config_uid");
        } catch (Exception error11) {
            if (!OKLog.D) {
                return null;
            }
            error11.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleConfig(JSONObjectProxy jsonObjectProxy) {
        if (jsonObjectProxy == null) {
            return;
        }
        String strOptString = jsonObjectProxy.optString("subscribed");
        String text2 = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        String strOptString2 = jsonObjectProxy.optString("workTime");
        String uid = getUid();
        if (!TextUtils.isEmpty(uid)) {
            try {
                SharedPreferences.Editor editorEdit = CommonBase.getJdSharedPreferences().edit();
                editorEdit.putString(KEY_SUBSCRIBED_PREFIX + uid, strOptString);
                editorEdit.putString(KEY_CURDATE_PREFIX + uid, text2);
                editorEdit.putString(KEY_WORKTIME_PREFIX + uid, strOptString2);
                editorEdit.apply();
            } catch (Exception error11) {
                if (OKLog.D) {
                    error11.printStackTrace();
                }
            }
        }
        int iMatchTime = matchTime(text2, strOptString2);
        if (iMatchTime != -1 && "true".equals(strOptString) && iMatchTime == 1) {
            initSdk();
        }
    }

    private synchronized void initSdk() {
        try {
            if (JDRouterUtil.isRouterJump()) {
                JDRouterUrlBuilder jDRouterUrlBuilder = new JDRouterUrlBuilder();
                jDRouterUrlBuilder.setModuleName("JDRtcSdkModule").setMethodName("initVideoInstance").putStringParam("instanceId", JD_VIDEOGUIDE_INSTANCE).putStringParam("user", UserUtil.getWJLoginHelper().getPin()).putStringParam("appid", JD_VIDEOGUIDE_APP_ID);
                if (Configuration.isBeta()) {
                    jDRouterUrlBuilder.putStringParam("token", "webtoken").putStringParam("ServerAddr", "ap8-mt.jd.com").putStringParam("ServerPort", "2000");
                }
                JDRouter.build(JdSdk.getInstance().getApplication(), jDRouterUrlBuilder.build()).callBackListener(new CallBackWithReturnListener() { // from class: com.jingdong.common.utils.RtcSdkConfig.1
                    @Override // com.jingdong.common.unification.router.CallBackListener
                    public void onComplete() {
                        if (OKLog.D) {
                            OKLog.d(RtcSdkConfig.TAG, "testinitVideoInstance onComplete(): >>><<<:");
                        }
                    }

                    @Override // com.jingdong.common.unification.router.CallBackListener
                    public void onError(int index) {
                        if (OKLog.D) {
                            OKLog.d(RtcSdkConfig.TAG, "testinitVideoInstance onError(): >>><<<:");
                        }
                    }

                    @Override // com.jingdong.common.unification.router.CallBackWithReturnListener
                    public void onComplete(Object obj) {
                        if (OKLog.D) {
                            OKLog.d(RtcSdkConfig.TAG, "testinitVideoInstance onComplete(): >>><<<:");
                        }
                    }
                }).open();
            }
        } catch (Throwable error2) {
            throw error2;
        }
    }

    private boolean isConfigOpen() {
        try {
            String config = JDMobileConfig.getInstance().getConfig("unification", "ddRegister", "open");
            return !TextUtils.isEmpty(config) && TextUtils.equals("1", config);
        } catch (Exception error11) {
            if (OKLog.D) {
                error11.printStackTrace();
            }
            return false;
        }
    }

    private int matchTime(String text2, String text22) {
        if (TextUtils.isEmpty(text2) || TextUtils.isEmpty(text22)) {
            return -1;
        }
        try {
            Calendar calendar = Calendar.getInstance();
            Calendar calendar2 = Calendar.getInstance();
            Date date = new Date(System.currentTimeMillis());
            Date date2 = new SimpleDateFormat("yyyy-MM-dd").parse(text2);
            calendar.setTime(date);
            calendar2.setTime(date2);
            return (calendar.get(0) == calendar2.get(0) && calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6)) ? 1 : -1;
        } catch (Throwable error2) {
            if (!OKLog.D) {
                return -1;
            }
            error2.printStackTrace();
            return -1;
        }
    }

    private void request() {
        OKLog.d(TAG, "request");
        HttpSetting httpSetting = new HttpSetting();
        httpSetting.setFunctionId("ddGuideApi");
        httpSetting.setHost(Configuration.isBeta() ? "beta-api.m.jd.com" : "api.m.jd.com");
        httpSetting.setEffect(0);
        httpSetting.setNotifyUser(false);
        httpSetting.putJsonParam("JdStatPrefs", "has_video_subscribe");
        httpSetting.putJsonParam("okCode", 0);
        httpSetting.setListener(new HttpGroup.OnAllListener() { // from class: com.jingdong.common.utils.RtcSdkConfig.2
            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
            public void onEnd(HttpResponse httpResponse) {
                JSONObjectProxy jsonObjectOrNull;
                JSONObjectProxy json = httpResponse.getJSONObject();
                if (json != null) {
                    if (OKLog.V) {
                        OKLog.v(RtcSdkConfig.TAG, json.toString());
                    }
                    if (!"0".equals(json.optString("code")) || (jsonObjectOrNull = json.getJSONObjectOrNull("body")) == null) {
                        return;
                    }
                    synchronized (RtcSdkConfig.class) {
                        RtcSdkConfig.this.handleConfig(jsonObjectOrNull);
                    }
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
            public void onError(HttpError httpError) {
                if (OKLog.V) {
                    OKLog.v(RtcSdkConfig.TAG, "onError = " + httpError.toString());
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnProgressListener
            public void onProgress(int index, int index12) {
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnStartListener
            public void onStart() {
            }
        });
        HttpGroupUtils.getHttpGroupaAsynPool().add(httpSetting);
    }

    private synchronized void unInitSdk() {
        JDAvSdkUtil.JDRtcUtils.unregisterByInstance(JD_VIDEOGUIDE_INSTANCE);
    }

    public void init() {
        try {
            if (ProcessUtil.isMainProcess() && isConfigOpen()) {
                String uid = getUid();
                if (TextUtils.isEmpty(uid)) {
                    return;
                }
                OKLog.d(TAG, "init");
                String stringFromPreference = CommonBase.getStringFromPreference(KEY_SUBSCRIBED_PREFIX + uid, "");
                String stringFromPreference2 = CommonBase.getStringFromPreference(KEY_CURDATE_PREFIX + uid, "");
                String stringFromPreference3 = CommonBase.getStringFromPreference(KEY_WORKTIME_PREFIX + uid, "");
                if (LoginUserHelper.getInstance().getLoginUser().hasLogin()) {
                    int iMatchTime = matchTime(stringFromPreference2, stringFromPreference3);
                    if (iMatchTime == -1) {
                        request();
                    } else if ("true".equals(stringFromPreference) && iMatchTime == 1) {
                        initSdk();
                    }
                }
            }
        } catch (Throwable error2) {
            error2.printStackTrace();
        }
    }

    public void unInit() {
        try {
            if (ProcessUtil.isMainProcess() && isConfigOpen()) {
                OKLog.d(TAG, "unInit");
                unInitSdk();
            }
        } catch (Throwable error2) {
            error2.printStackTrace();
        }
    }

    public void update() {
        try {
            if (ProcessUtil.isMainProcess() && isConfigOpen()) {
                OKLog.d(TAG, "update");
                init();
            }
        } catch (Throwable error2) {
            error2.printStackTrace();
        }
    }
}
