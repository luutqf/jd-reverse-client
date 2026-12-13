package com.jingdong.common.utils;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.jd.libs.xwin.utils.CookieManager;
import com.jd.network.protocol.model.NetworkError;
import com.jd.sdk.language.Language;
import com.jd.sdk.language.MultiLanguageManager;
import com.jd.stat.security.jma.JMA;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.AppProperties;
import com.jingdong.common.cashiernative.CashierSdkGlobalConfig;
import com.jingdong.common.controller.ShoppingBaseController;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.common.lbs.jdlocation.JDLocation;
import com.jingdong.common.login.CCFLoginUtil;
import com.jingdong.common.login.CountryUtil;
import com.jingdong.common.login.LoginConstans;
import com.jingdong.common.login.LoginEvent;
import com.jingdong.common.login.LoginLocationUtil;
import com.jingdong.common.login.LoginReportUtil;
import com.jingdong.common.login.LoginUserBase;
import com.jingdong.common.login.ReadySwitchLoginUtil;
import com.jingdong.common.login.SafetyManager;
import com.jingdong.common.login.WebLoginUtil;
import com.jingdong.common.login.WebReqCookieUtil;
import com.jingdong.common.web.WebLoginHelper;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.config.Configuration;
import com.jingdong.jdsdk.config.HostConfig;
import com.jingdong.jdsdk.constant.Constants;
import com.jingdong.jdsdk.mta.JDMtaUtils;
import com.jingdong.sdk.baseinfo.BaseInfo;
import com.jingdong.sdk.eldermode.util.JDElderModeUtils;
import com.jingdong.sdk.jdhttpdns.JDHttpDnsToolkit;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.sdk.threadpool.ThreadManager;
import com.wjlogin.onekey.sdk.common.OneKeyLoginHelper;
import com.wjlogin.onekey.sdk.model.OneKeyInfo;
import de.greenrobot.event.EventBus;
import java.net.URI;
import java.util.Map;
import jd.wjlogin_sdk.common.WJDGuardProxy;
import jd.wjlogin_sdk.common.WJLoginClientInfoExtendProxy;
import jd.wjlogin_sdk.common.WJLoginConfigProxy;
import jd.wjlogin_sdk.common.WJLoginElderProxy;
import jd.wjlogin_sdk.common.WJLoginHelper;
import jd.wjlogin_sdk.common.WJLoginInternationalExtendProxy;
import jd.wjlogin_sdk.common.WJLoginJDSTProxy;
import jd.wjlogin_sdk.common.WJLoginPrivacyProxy;
import jd.wjlogin_sdk.common.WJLoginPrivateProtocolProxy;
import jd.wjlogin_sdk.common.WJLoginSendEventProxy;
import jd.wjlogin_sdk.common.WJLoginSwitchProxy;
import jd.wjlogin_sdk.common.WJLoginUserSwitchProxy;
import jd.wjlogin_sdk.common.WJLowerRankProxy;
import jd.wjlogin_sdk.common.WjLoginHttpDnsProxy;
import jd.wjlogin_sdk.common.listener.WJLoginPrivateProtocolCallBack;
import jd.wjlogin_sdk.common.sso.SsoTicketManager;
import jd.wjlogin_sdk.model.ClientInfo;
import jd.wjlogin_sdk.model.FLDeviceInfo;
import jd.wjlogin_sdk.model.IpModel;
import jd.wjlogin_sdk.model.JDLoginPrivateProtocolNetworkError;
import jd.wjlogin_sdk.model.JDLoginPrivateProtocolResponse;
import jd.wjlogin_sdk.model.JDLoginRequest;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/UserUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（47 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getNewEncryptExceptArray</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>newEncryptSwitch</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getArea</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getDeviceFinger</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getJMAFinger</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getLanguageCode</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getUuid</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getIpModel</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getElderUemps</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>isWJAgreePrivacy</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getExtendInfo</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getJDDeviceBrand</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>getJDDeviceModel</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>getJDDeviceName</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>getJDOsVer</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>getJDScreen</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>getJDGuardSign</code></td><td>5</td></tr>
 * <tr><td>18</td><td>public</td><td><code>readySwitchLogin</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>sendPrivateProtocolRequest</code></td><td>2</td></tr>
 * <tr><td>20</td><td>public</td><td><code>onCancel</code></td><td>0</td></tr>
 * <tr><td>21</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>22</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>onStart</code></td><td>0</td></tr>
 * <tr><td>24</td><td>public</td><td><code>usePrivateProtocol</code></td><td>0</td></tr>
 * <tr><td>25</td><td>public</td><td><code>enableJDST</code></td><td>0</td></tr>
 * <tr><td>26</td><td>public</td><td><code>sendLoginedEvent</code></td><td>4</td></tr>
 * <tr><td>27</td><td>public</td><td><code>getNewPinSwitch</code></td><td>0</td></tr>
 * <tr><td>28</td><td>public</td><td><code>getPinOptimizationSwitch</code></td><td>0</td></tr>
 * <tr><td>29</td><td>public</td><td><code>getConfig</code></td><td>4</td></tr>
 * <tr><td>30</td><td>public</td><td><code>checkAppUpdateInstall</code></td><td>0</td></tr>
 * <tr><td>31</td><td>public</td><td><code>cleanData</code></td><td>1</td></tr>
 * <tr><td>32</td><td>public</td><td><code>clearWebViewCookie</code></td><td>1</td></tr>
 * <tr><td>33</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>34</td><td>public</td><td><code>exitLogin</code></td><td>0</td></tr>
 * <tr><td>35</td><td>public</td><td><code>getClientInfo</code></td><td>0</td></tr>
 * <tr><td>36</td><td>public</td><td><code>getFLDeviceInfo</code></td><td>0</td></tr>
 * <tr><td>37</td><td>public</td><td><code>getJdLoginAppId</code></td><td>0</td></tr>
 * <tr><td>38</td><td>public</td><td><code>getJdLoginAppName</code></td><td>0</td></tr>
 * <tr><td>39</td><td>private</td><td><code>getOneKeyInfo</code></td><td>0</td></tr>
 * <tr><td>40</td><td>public</td><td><code>getOneKeyLoginHelper</code></td><td>0</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 7 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class UserUtil {
    private static final short JD_LOGIN_APP_ID = 100;
    private static final String TAG = "WJLogin.UserUtil";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int intField4 = 0;
    private static ClientInfo clientInfo;
    private static WJLoginHelper helper;
    private static OneKeyLoginHelper oneKeyLoginHelper;
    private static WJLowerRankProxy wjLowerRankProxy = new WJLowerRankProxy() { // from class: com.jingdong.common.utils.UserUtil.3
        @Override // jd.wjlogin_sdk.common.WJLowerRankProxy
        public String getNewEncryptExceptArray() {
            return JDMobileConfig.getInstance().getConfig("JDLogin", "loginSDK-newEncryptExcept", "newEncryptException", "");
        }

        @Override // jd.wjlogin_sdk.common.WJLowerRankProxy
        public String newEncryptSwitch() {
            return JDMobileConfig.getInstance().getConfig("JDLogin", "loginSDK-newEncrypt", "newEncryptSwitch", "");
        }
    };
    private static WJLoginInternationalExtendProxy mLoginParamProxy = new WJLoginInternationalExtendProxy() { // from class: com.jingdong.common.utils.UserUtil.4
        @Override // jd.wjlogin_sdk.common.WJLoginExtendProxy
        public String getArea() {
            try {
                JDLocation cacheLocation = LoginLocationUtil.getCacheLocation();
                return cacheLocation.getLng() + "_" + cacheLocation.getLat();
            } catch (Exception error11) {
                error11.printStackTrace();
                return "";
            }
        }

        @Override // jd.wjlogin_sdk.common.WJLoginExtendProxy
        public String getDeviceFinger() {
            return LoginUserBase.getDeviceJson();
        }

        @Override // jd.wjlogin_sdk.common.WJLoginExtendProxy
        public String getJMAFinger() {
            return JMA.getSoftFingerprint(JdSdk.getInstance().getApplication());
        }

        @Override // jd.wjlogin_sdk.common.WJLoginInternationalExtendProxy
        public String getLanguageCode() {
            int index = AnonymousClass16.$SwitchMap$com$jd$sdk$language$Language[MultiLanguageManager.getInstance().getCurrentLanguage().ordinal()];
            if (index == 1) {
                return "zh_CN";
            }
            if (index != 2) {
                return index != 3 ? "zh_CN" : "zh_HK";
            }
            return "en_US";
        }

        @Override // jd.wjlogin_sdk.common.WJLoginExtendProxy
        public String getUuid() {
            try {
                String deviceUUID = StatisticsReportUtil.readDeviceUUID();
                return TextUtils.isEmpty(deviceUUID) ? "" : deviceUUID;
            } catch (Throwable unused) {
                return "";
            }
        }
    };
    private static WjLoginHttpDnsProxy mWjLoginHttpDnsProxy = new WjLoginHttpDnsProxy() { // from class: com.jingdong.common.utils.UserUtil.5
        @Override // jd.wjlogin_sdk.common.WjLoginHttpDnsProxy
        public IpModel getIpModel(String text2) {
            if (text2 != null && !"".equals(text2)) {
                try {
                    com.jingdong.sdk.jdhttpdns.pojo.IpModel ipModelByHost = JDHttpDnsToolkit.getInstance().getIpModelByHost(text2);
                    if (ipModelByHost == null) {
                        return null;
                    }
                    IpModel ipModel = new IpModel();
                    ipModel.master = ipModelByHost.master;
                    ipModel.host = ipModelByHost.host;
                    ipModel.updateTime = ipModelByHost.updateTime;
                    ipModel.ttl = ipModelByHost.ttl;
                    ipModel.f58966v4 = ipModelByHost.f47440v4;
                    ipModel.f58967v6 = ipModelByHost.f47441v6;
                    return ipModel;
                } catch (Exception unused) {
                }
            }
            return null;
        }
    };
    private static WJLoginElderProxy elderProxy = new WJLoginElderProxy() { // from class: com.jingdong.common.utils.UserUtil.6
        @Override // jd.wjlogin_sdk.common.WJLoginElderProxy
        public String getElderUemps() {
            return !JDElderModeUtils.isElderMode() ? "0" : "1";
        }
    };
    private static WJLoginPrivacyProxy privacyProxy = new WJLoginPrivacyProxy() { // from class: com.jingdong.common.utils.UserUtil.7
        @Override // jd.wjlogin_sdk.common.WJLoginPrivacyProxy
        public boolean isWJAgreePrivacy() {
            return JDPrivacyHelper.isAcceptPrivacy(JdSdk.getInstance().getApplicationContext());
        }
    };
    private static WJLoginClientInfoExtendProxy clientInfoProxy = new WJLoginClientInfoExtendProxy() { // from class: com.jingdong.common.utils.UserUtil.8
        @Override // jd.wjlogin_sdk.common.WJLoginClientInfoExtendProxy
        public String getExtendInfo() {
            JSONObject json2 = new JSONObject();
            try {
                json2.put("deviceManufacture", BaseInfo.getDeviceManufacture());
                return json2.toString();
            } catch (JSONException error11) {
                error11.printStackTrace();
                return "";
            }
        }

        @Override // jd.wjlogin_sdk.common.WJLoginClientInfoProxy
        public String getJDDeviceBrand() {
            return BaseInfo.getDeviceBrand();
        }

        @Override // jd.wjlogin_sdk.common.WJLoginClientInfoProxy
        public String getJDDeviceModel() {
            return BaseInfo.getDeviceModel();
        }

        @Override // jd.wjlogin_sdk.common.WJLoginClientInfoProxy
        public String getJDDeviceName() {
            return BaseInfo.getDeviceName();
        }

        @Override // jd.wjlogin_sdk.common.WJLoginClientInfoProxy
        public String getJDOsVer() {
            return BaseInfo.getAndroidVersion();
        }

        @Override // jd.wjlogin_sdk.common.WJLoginClientInfoProxy
        public String getJDScreen() {
            return BaseInfo.getScreenHeight() + "*" + BaseInfo.getScreenWidth();
        }
    };
    private static WJDGuardProxy guardProxy = new WJDGuardProxy() { // from class: com.jingdong.common.utils.UserUtil.9
        @Override // jd.wjlogin_sdk.common.WJDGuardProxy
        public Map<String, String> getJDGuardSign(URI uri, byte[] bytes, String text2, String text22, boolean flag) {
            return hs.a.b(uri, bytes, text2, text22, flag);
        }
    };
    private static WJLoginUserSwitchProxy wjLoginUserSwitchProxy = new WJLoginUserSwitchProxy() { // from class: com.jingdong.common.utils.UserUtil.10
        @Override // jd.wjlogin_sdk.common.WJLoginUserSwitchProxy
        public void readySwitchLogin() {
            UserUtil.noticeReadySwitchLogin();
            new ReadySwitchLoginUtil().dealBusOnReadySwitchLogin();
        }
    };
    private static WJLoginPrivateProtocolProxy wjLoginPrivateProtocolProxy = new WJLoginPrivateProtocolProxy() { // from class: com.jingdong.common.utils.UserUtil.11
        @Override // jd.wjlogin_sdk.common.WJLoginPrivateProtocolProxy
        public void sendPrivateProtocolRequest(JDLoginRequest jDLoginRequest, final WJLoginPrivateProtocolCallBack wJLoginPrivateProtocolCallBack) {
            if (jDLoginRequest != null) {
                String url = jDLoginRequest.getUrl();
                Map<String, String> header = jDLoginRequest.getHeader();
                iq.a.b bVarH = new iq.a.b().j(url).f(jDLoginRequest.getMethod()).e(jDLoginRequest.isForcePrivateProtocol()).c(jDLoginRequest.isSetEnableHttpDns()).d(jDLoginRequest.isSetEnableJdGuard()).g(jDLoginRequest.getPostData()).h(iq.a.d.TYPE_BYTES);
                if (header != null) {
                    for (String text2 : header.keySet()) {
                        bVarH.a(text2, header.get(text2));
                    }
                }
                iq.a aVarB = bVarH.b();
                aVarB.o(new iq.a.e() { // from class: com.jingdong.common.utils.UserUtil.11.1
                    public void onCancel() {
                        OKLog.i(UserUtil.TAG, "JDLoginRequest onCancel");
                        WJLoginPrivateProtocolCallBack wJLoginPrivateProtocolCallBack2 = wJLoginPrivateProtocolCallBack;
                        if (wJLoginPrivateProtocolCallBack2 != null) {
                            wJLoginPrivateProtocolCallBack2.onCancel();
                        }
                    }

                    @Override // iq.a.e
                    public void onEnd(iq.b bVar) {
                        try {
                            OKLog.i(UserUtil.TAG, "JDLoginRequest onEnd");
                            JDLoginPrivateProtocolResponse jDLoginPrivateProtocolResponse = new JDLoginPrivateProtocolResponse();
                            if (bVar != null) {
                                jDLoginPrivateProtocolResponse.setHttpCode(bVar.field58051);
                                jDLoginPrivateProtocolResponse.setResponseBody(bVar.field58054);
                                jDLoginPrivateProtocolResponse.setHeader(bVar.field58053);
                                jDLoginPrivateProtocolResponse.setProtocol(bVar.field58052);
                            }
                            WJLoginPrivateProtocolCallBack wJLoginPrivateProtocolCallBack2 = wJLoginPrivateProtocolCallBack;
                            if (wJLoginPrivateProtocolCallBack2 != null) {
                                wJLoginPrivateProtocolCallBack2.onEnd(jDLoginPrivateProtocolResponse);
                            }
                        } catch (Exception error11) {
                            OKLog.e(UserUtil.TAG, "JDLoginRequest onEnd error" + error11.getMessage());
                            if (wJLoginPrivateProtocolCallBack != null) {
                                JDLoginPrivateProtocolNetworkError jDLoginPrivateProtocolNetworkError = new JDLoginPrivateProtocolNetworkError();
                                jDLoginPrivateProtocolNetworkError.setNetworkErrorStr("onEnd new JDLoginPrivacyProtocalResponse() Exception");
                                wJLoginPrivateProtocolCallBack.onError(jDLoginPrivateProtocolNetworkError);
                            }
                        }
                    }

                    @Override // iq.a.e
                    public void onError(NetworkError networkError) {
                        OKLog.i(UserUtil.TAG, "JDLoginRequest onError");
                        JDLoginPrivateProtocolNetworkError jDLoginPrivateProtocolNetworkError = new JDLoginPrivateProtocolNetworkError();
                        if (networkError != null) {
                            try {
                                jDLoginPrivateProtocolNetworkError.setErrorCode(networkError.errorCode);
                                jDLoginPrivateProtocolNetworkError.setHttpCode(networkError.httpCode);
                                jDLoginPrivateProtocolNetworkError.setNetworkErrorStr(networkError.toString());
                                jDLoginPrivateProtocolNetworkError.setProtocol(networkError.protocol);
                            } catch (Exception error11) {
                                OKLog.e(UserUtil.TAG, "JDLoginRequest error" + error11.getMessage());
                                if (wJLoginPrivateProtocolCallBack != null) {
                                    jDLoginPrivateProtocolNetworkError.setNetworkErrorStr("onError NetworkError Exception");
                                    wJLoginPrivateProtocolCallBack.onError(jDLoginPrivateProtocolNetworkError);
                                    return;
                                }
                                return;
                            }
                        }
                        WJLoginPrivateProtocolCallBack wJLoginPrivateProtocolCallBack2 = wJLoginPrivateProtocolCallBack;
                        if (wJLoginPrivateProtocolCallBack2 != null) {
                            wJLoginPrivateProtocolCallBack2.onError(jDLoginPrivateProtocolNetworkError);
                        }
                    }

                    @Override // iq.a.e
                    public void onStart() {
                        OKLog.i(UserUtil.TAG, "JDLoginRequest onStart");
                        WJLoginPrivateProtocolCallBack wJLoginPrivateProtocolCallBack2 = wJLoginPrivateProtocolCallBack;
                        if (wJLoginPrivateProtocolCallBack2 != null) {
                            wJLoginPrivateProtocolCallBack2.onStart();
                        }
                    }
                });
                ((hq.a) pi0.b.a().b(hq.a.class)).a(aVarB);
            }
        }

        @Override // jd.wjlogin_sdk.common.WJLoginPrivateProtocolProxy
        public boolean usePrivateProtocol() {
            return (pi0.b.a().b(hq.a.class) != null) && (CCFLoginUtil.netPrivateProtocalSwitch() && CCFLoginUtil.loginprivateProtocalswitch());
        }
    };
    private static WJLoginJDSTProxy wjLoginJDSTProxy = new WJLoginJDSTProxy() { // from class: com.jingdong.common.utils.UserUtil.12
        @Override // jd.wjlogin_sdk.common.WJLoginJDSTProxy
        public boolean enableJDST() {
            return CCFLoginUtil.jdstEnableSwitch();
        }
    };
    private static WJLoginSendEventProxy wjLoginSendEventProxy = new WJLoginSendEventProxy() { // from class: com.jingdong.common.utils.UserUtil.13
        @Override // jd.wjlogin_sdk.common.WJLoginSendEventProxy
        public void sendLoginedEvent(String text2, String text22, String text3, String text4) {
            Bundle bundle = new Bundle();
            LoginUserBase.BEGIN_SENGEVENT2ADDRESS_TIME = System.currentTimeMillis();
            bundle.putString(LoginConstans.SDK_SENDLOGINEVENT_TIME_KEY, LoginUserBase.BEGIN_SENGEVENT2ADDRESS_TIME + "");
            LoginEvent loginEvent = new LoginEvent(LoginEvent.SDK_HAS_LOGIN);
            loginEvent.setBundle(bundle);
            EventBus.getDefault().post(loginEvent);
        }
    };
    private static WJLoginSwitchProxy wjLoginSwitchProxy = new WJLoginSwitchProxy() { // from class: com.jingdong.common.utils.UserUtil.14
        @Override // jd.wjlogin_sdk.common.WJLoginSwitchProxy
        public boolean getNewPinSwitch() {
            return CCFLoginUtil.getNewPinSwitch();
        }

        @Override // jd.wjlogin_sdk.common.WJLoginSwitchProxy
        public boolean getPinOptimizationSwitch() {
            return CCFLoginUtil.getPinOptimizationSwitch();
        }
    };
    private static WJLoginConfigProxy wjLoginConfigProxy = new WJLoginConfigProxy() { // from class: com.jingdong.common.utils.UserUtil.15
        @Override // jd.wjlogin_sdk.common.WJLoginConfigProxy
        public String getConfig(String text2, String text22, String text3, String text4) {
            String config = JDMobileConfig.getInstance().getConfig(text2, text22, text3, text4);
            if (OKLog.D) {
                OKLog.d(UserUtil.TAG, "WJLoginConfigProxy config=" + config);
            }
            return config;
        }
    };

    /* JADX INFO: renamed from: com.jingdong.common.utils.UserUtil$16, reason: invalid class name */
    static /* synthetic */ class AnonymousClass16 {
        static final /* synthetic */ int[] $SwitchMap$com$jd$sdk$language$Language;

        static {
            int[] iArr = new int[Language.values().length];
            $SwitchMap$com$jd$sdk$language$Language = iArr;
            try {
                iArr[Language.zh_rCN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$jd$sdk$language$Language[Language.en_rUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$jd$sdk$language$Language[Language.zh_rHK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static boolean checkAppUpdateInstall() {
        if (0 == BaseInfo.getAppLastUpdateTime() || 0 == BaseInfo.getAppFirstInstallTime() || BaseInfo.getAppLastUpdateTime() == BaseInfo.getAppFirstInstallTime()) {
            return false;
        }
        if (!OKLog.D) {
            return true;
        }
        OKLog.d(TAG, "checkAppUpdateInstall = true");
        return true;
    }

    public static void cleanData(IMyActivity iMyActivity) {
        cleanData(iMyActivity, 1);
    }

    public static void clearWebViewCookie(final int index) {
        if (CCFLoginUtil.getConfigDefaultClose(CCFLoginUtil.KEY_USETHREADMANAGER, "enable")) {
            ThreadManager.light().post(new Runnable() { // from class: com.jingdong.common.utils.UserUtil.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (OKLog.D) {
                            OKLog.d(UserUtil.TAG, " clearWebCookie ThreadManager");
                        }
                        CookieManager.getInstance().removeAllCookie();
                        CookieManager.getInstance().flush();
                    } catch (Throwable error2) {
                        LoginReportUtil.performMainBroadReport("webViewClearAllCookie", "error", "", "threadManager", "8300", "", "sceneid:" + index, error2.getMessage(), "userThreadManager:true", "", "", "");
                    }
                }
            }, "clearAllWebCookie");
        } else {
            new Thread(new Runnable() { // from class: com.jingdong.common.utils.UserUtil.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (OKLog.D) {
                            OKLog.d(UserUtil.TAG, "clearWebViewCookie removeAllCookie ");
                        }
                        CookieManager.getInstance().removeAllCookie();
                        CookieManager.getInstance().flush();
                    } catch (Throwable error2) {
                        LoginReportUtil.performMainBroadReport("webViewClearAllCookie", "error", "", "newThread", "8300", "", "sceneid:" + index, error2.getMessage(), "userThreadManager:false", "", "", "");
                    }
                }
            }).start();
        }
    }

    public static void exitLogin() {
        getWJLoginHelper().exitLogin(1);
        CountryUtil.getCountryCodeByIPLocal(LoginConstans.GET_COUNTRY_BYIP_SCENID_LOGOUT);
    }

    public static synchronized ClientInfo getClientInfo() {
        try {
            if (clientInfo == null) {
                ClientInfo clientInfo2 = new ClientInfo();
                clientInfo = clientInfo2;
                clientInfo2.setDwAppID(getJdLoginAppId());
                clientInfo.setAppName(getJdLoginAppName());
                clientInfo.setPartner(Configuration.getProperty("partner"));
                clientInfo.setUnionId(Configuration.getProperty(Configuration.UNION_ID));
                clientInfo.setSubunionId(Configuration.getProperty(Configuration.SUB_UNION_ID));
                clientInfo.setWJAgreePrivacy(JDPrivacyHelper.isAcceptPrivacy(JdSdk.getInstance().getApplicationContext()));
                clientInfo.setDeviceBrand(BaseInfo.getDeviceBrand());
                clientInfo.setDeviceModel(BaseInfo.getDeviceModel());
                clientInfo.setDeviceName(BaseInfo.getDeviceName());
                clientInfo.setOsVer(BaseInfo.getAndroidVersion());
                clientInfo.setScreen(BaseInfo.getScreenHeight() + "*" + BaseInfo.getScreenWidth());
                clientInfo.setFristInstallTime(BaseInfo.getAppFirstInstallTime());
                clientInfo.setLastUpdateTime(BaseInfo.getAppLastUpdateTime());
                clientInfo.setDeviceManufacture(BaseInfo.getDeviceManufacture());
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return clientInfo;
    }

    public static FLDeviceInfo getFLDeviceInfo() {
        return new FLDeviceInfo();
    }

    public static short getJdLoginAppId() {
        try {
            return Short.parseShort(AppProperties.getMetaConfig(AppProperties.KEY_LOGIN_APP_ID));
        } catch (Exception unused) {
            return JD_LOGIN_APP_ID;
        }
    }

    public static String getJdLoginAppName() {
        try {
            return AppProperties.getMetaConfig(AppProperties.KEY_LOGIN_APP_NAME);
        } catch (Exception unused) {
            return CashierSdkGlobalConfig.CASHIER_SDK_SOURCE;
        }
    }

    private static OneKeyInfo getOneKeyInfo() {
        OneKeyInfo oneKeyInfo = new OneKeyInfo();
        String metaConfig = AppProperties.getMetaConfig(AppProperties.KEY_LOGIN_CMCC_APP_ID);
        String metaConfig2 = AppProperties.getMetaConfig(AppProperties.KEY_LOGIN_CMCC_APP_KEY);
        String metaConfig3 = AppProperties.getMetaConfig(AppProperties.KEY_LOGIN_CTCC_APP_ID);
        String metaConfig4 = AppProperties.getMetaConfig(AppProperties.KEY_LOGIN_CTCC_APP_KEY);
        String metaConfig5 = AppProperties.getMetaConfig(AppProperties.KEY_LOGIN_CUCC_APP_ID);
        String metaConfig6 = AppProperties.getMetaConfig(AppProperties.KEY_LOGIN_CUCC_APP_KEY);
        if (OKLog.D) {
            OKLog.d(TAG, "getOneKeyInfo. cmAppId=" + metaConfig + ",cmAppKey=" + metaConfig2 + " ;ctAppId=" + metaConfig3 + " ,ctAppSecret=" + metaConfig4 + " ;cuNewApiKey=" + metaConfig5 + ",cuNewPublicKey=" + metaConfig6);
        }
        oneKeyInfo.setCmAppId(metaConfig);
        oneKeyInfo.setCmAppKey(metaConfig2);
        oneKeyInfo.setCtAppId(metaConfig3);
        oneKeyInfo.setCtAppSecret(metaConfig4);
        oneKeyInfo.setCuNewApiKey(metaConfig5);
        oneKeyInfo.setCuNewPublicKey(metaConfig6);
        return oneKeyInfo;
    }

    public static synchronized OneKeyLoginHelper getOneKeyLoginHelper() {
        try {
            if (oneKeyLoginHelper == null) {
                OneKeyLoginHelper oneKeyLoginHelperCreateInstance = OneKeyLoginHelper.createInstance(JdSdk.getInstance().getApplication(), getOneKeyInfo(), false);
                oneKeyLoginHelper = oneKeyLoginHelperCreateInstance;
                oneKeyLoginHelperCreateInstance.setHarmonyUnicomSwitchOpen(CCFLoginUtil.isOpenHarmonySwitch());
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return oneKeyLoginHelper;
    }

    public static synchronized WJLoginHelper getWJLoginHelper() {
        HostConfig.HostModel hostModel;
        WJLoginHelper wJLoginHelper;
        try {
            if (helper == null) {
                int index = 0;
                WJLoginHelper wJLoginHelperCreateInstance = WJLoginHelper.createInstance(JdSdk.getInstance().getApplication(), getClientInfo(), false);
                helper = wJLoginHelperCreateInstance;
                wJLoginHelperCreateInstance.setWJLoginExtendProxy(mLoginParamProxy);
                helper.setWJLoginHttpDnsProxy(mWjLoginHttpDnsProxy);
                helper.setElderProxy(elderProxy);
                helper.setPrivacyProxy(privacyProxy);
                helper.setClientInfoProxy(clientInfoProxy);
                helper.setWJdGuardProxy(guardProxy);
                helper.setWjLowerRankProxy(wjLowerRankProxy);
                helper.setWJLoginUserSwitchProxy(wjLoginUserSwitchProxy);
                helper.setWjLoginPrivateProtocolProxy(wjLoginPrivateProtocolProxy);
                helper.setJdstProxy(wjLoginJDSTProxy);
                helper.setWjLoginSendEventProxy(wjLoginSendEventProxy);
                helper.setWjLoginSwitchProxy(wjLoginSwitchProxy);
                if ("com.jingdong.app.mall".equals(JdSdk.getInstance().getApplication().getPackageName())) {
                    helper.setSsoTicketResultProxy(new SsoTicketManager.ResultProxy() { // from class: com.jingdong.common.utils.s0
                        @Override // jd.wjlogin_sdk.common.sso.SsoTicketManager.ResultProxy
                        public final void onResult(SsoTicketManager.Result result) {
                            LoginReportUtil.reportSsoTicketResult(result);
                        }
                    });
                }
                helper.setConfigProxy(wjLoginConfigProxy);
                if (OKLog.I) {
                    OKLog.i(TAG, "create WJLoginHelper in UserUtil");
                }
                if (Configuration.isBeta() && (hostModel = HostConfig.getInstance().getHostModel(Configuration.UNION_LOGIN_HOST)) != null) {
                    int index12 = hostModel.selectIndex;
                    if (index12 == 0) {
                        helper.setDevelop(0);
                        HostConfig.getInstance().setDevelopType(0);
                        wJLoginHelper = helper;
                    } else {
                        index = 1;
                        if (index12 == 1) {
                            helper.setDevelop(2);
                            HostConfig.getInstance().setDevelopType(1);
                            wJLoginHelper = helper;
                        } else if (index12 == 2) {
                            helper.setDevelop(1);
                            HostConfig.getInstance().setDevelopType(2);
                            wJLoginHelper = helper;
                        }
                    }
                    wJLoginHelper.setConfigMode(index);
                }
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return helper;
    }

    public static boolean isFirstOpen(String text2) {
        String string = SafetyManager.getString(text2, "");
        if (OKLog.D) {
            OKLog.d(TAG, "first read= " + string);
        }
        if ("1".equals(string)) {
            return false;
        }
        SafetyManager.putString(text2, "1");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void noticeReadySwitchLogin() {
        if (OKLog.I) {
            OKLog.i(TAG, " readySwitchLogin 即将发LoginEvent.TYPE_READY_SWITCH_LOGIN currentTimeMillis1=" + System.currentTimeMillis());
        }
        EventBus.getDefault().post(new LoginEvent(LoginEvent.TYPE_READY_SWITCH_LOGIN));
    }

    public static void onLogout(IMyActivity iMyActivity) {
        onReadyLogout(iMyActivity);
        LoginUserBase.deletePinListCountRecord();
        LoginReportUtil.performMainBroadReport(LoginConstans.EVENTNAME_CLEARLOGINSTATE, "info", "", "logout", "8000", "", "", "", "", "", "", "");
        exitLogin();
        cleanData(iMyActivity);
    }

    public static void onReadyLogout(IMyActivity iMyActivity) {
        AddressUtil.updateAddressByAll(AddressUtil.getAddressGlobal());
        LoginUserBase.setUserStateOff(true);
        if (!CCFLoginUtil.isSkipClearLocalCart()) {
            ShoppingBaseController.clearLocalCart();
        }
        Constants.clearOrderInfo();
        JDMtaUtils.clearMtaContent();
        JMAUtils.getBlog(true);
        EventBus.getDefault().post(new LoginEvent(LoginEvent.TYPE_READY_LOGOUT));
    }

    public static void cleanData(IMyActivity iMyActivity, int index) {
        getWJLoginHelper().getLoginConfig();
        if (index == 0) {
            index = 1;
        }
        WebLoginUtil.removeClearWebCookieTime();
        WebReqCookieUtil.clearWebCookie(index);
        clearWebViewCookie(index);
        CommonBase.getJdSharedPreferences().edit().remove("redDotParams").commit();
        EventBus.getDefault().post(new LoginEvent("type_logout"));
        Intent intent = new Intent("com.jingdong.action.user.login.out");
        intent.setPackage(JdSdk.getInstance().getApplicationContext().getPackageName());
        JdSdk.getInstance().getApplication().sendBroadcast(intent);
        WebLoginHelper.onUserLoginChange(false, 1);
        JMA.setEndAIVersion("");
        JMAUtils.getCustomCtrl();
    }
}
