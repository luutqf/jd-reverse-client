package com.jingdong.jdsdk.network.dependency;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.jd.framework.json.JDJSONObject;
import com.jd.framework.network.toolbox.JDNetworkStatisticTool;
import com.jd.libs.xwin.interfaces.plugin.JDHybridContainerPlugin;
import com.jingdong.common.network.IpModel;
import com.jingdong.common.utils.JDGetWayQueueTools;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/dependency/DefaultDependencyFactory.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（86 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>defaultNetworkEventDataReporter</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>enable</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>generateRequestIdentity</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>report</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>reportException</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getBusinessJsonCodeEventListener</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>onJsonCodeReceive</code></td><td>3</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getDefaultAppProxy</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>clearCacheFiles</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>exitApp</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getCurrentMyActivity</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getDefaultCustomUIComponent</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>createJdDialogNewStyle</code></td><td>5</td></tr>
 * <tr><td>14</td><td>public</td><td><code>createJdDialogWithStyleTimer</code></td><td>6</td></tr>
 * <tr><td>15</td><td>public</td><td><code>createProgressBar</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>releaseResource</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>startTimeCountNew</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>updateCountDown</code></td><td>2</td></tr>
 * <tr><td>19</td><td>public</td><td><code>updateTick</code></td><td>2</td></tr>
 * <tr><td>20</td><td>public</td><td><code>createJdDialogWithStyleTimer</code></td><td>9</td></tr>
 * <tr><td>21</td><td>public</td><td><code>getDefaultDownloadDomainResolver</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>getConfig</code></td><td>0</td></tr>
 * <tr><td>23</td><td>public</td><td><code>getDefaultExceptionReporter</code></td><td>0</td></tr>
 * <tr><td>24</td><td>public</td><td><code>reportAEWEvent</code></td><td>2</td></tr>
 * <tr><td>25</td><td>public</td><td><code>reportDownloadDowngradeData</code></td><td>6</td></tr>
 * <tr><td>26</td><td>public</td><td><code>reportDuplicatePicException</code></td><td>1</td></tr>
 * <tr><td>27</td><td>public</td><td><code>reportHttp2PingTimeoutException</code></td><td>2</td></tr>
 * <tr><td>28</td><td>public</td><td><code>reportHttpBusinessException</code></td><td>2</td></tr>
 * <tr><td>29</td><td>public</td><td><code>reportHttpException</code></td><td>4</td></tr>
 * <tr><td>30</td><td>public</td><td><code>reportHttpsErrorToServer</code></td><td>3</td></tr>
 * <tr><td>31</td><td>public</td><td><code>reportNetException</code></td><td>2</td></tr>
 * <tr><td>32</td><td>public</td><td><code>reportSSEException</code></td><td>2</td></tr>
 * <tr><td>33</td><td>public</td><td><code>sendMtaCommonData</code></td><td>9</td></tr>
 * <tr><td>34</td><td>public</td><td><code>sendPropertyData</code></td><td>5</td></tr>
 * <tr><td>35</td><td>public</td><td><code>getDefaultExternalDebugConfig</code></td><td>0</td></tr>
 * <tr><td>36</td><td>public</td><td><code>addFeaturePlayback</code></td><td>1</td></tr>
 * <tr><td>37</td><td>public</td><td><code>addMockerIdName</code></td><td>1</td></tr>
 * <tr><td>38</td><td>public</td><td><code>isForceHttpDownGrade</code></td><td>0</td></tr>
 * <tr><td>39</td><td>public</td><td><code>getDefaultIDns</code></td><td>0</td></tr>
 * <tr><td>40</td><td>public</td><td><code>canUseHttpDns</code></td><td>1</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 46 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DefaultDependencyFactory {
    public static INetworkEventDataReporter defaultNetworkEventDataReporter() {
        return new INetworkEventDataReporter() { // from class: com.jingdong.jdsdk.network.dependency.DefaultDependencyFactory.13
            @Override // com.jingdong.jdsdk.network.dependency.INetworkEventDataReporter
            public boolean enable() {
                return false;
            }

            @Override // com.jingdong.jdsdk.network.dependency.INetworkEventDataReporter
            public String generateRequestIdentity(URL url, HashMap<String, String> map) {
                return "";
            }

            @Override // com.jingdong.jdsdk.network.dependency.INetworkEventDataReporter
            public void report(HashMap<String, String> map) {
            }

            @Override // com.jingdong.jdsdk.network.dependency.INetworkEventDataReporter
            public void reportException(HashMap<String, String> map) {
            }
        };
    }

    public static IBusinessJsonCodeEventListener getBusinessJsonCodeEventListener() {
        return new IBusinessJsonCodeEventListener() { // from class: com.jingdong.jdsdk.network.dependency.DefaultDependencyFactory.8
            @Override // com.jingdong.jdsdk.network.dependency.IBusinessJsonCodeEventListener
            public void onJsonCodeReceive(String text, HttpSetting httpSetting, HttpResponse httpResponse) {
            }
        };
    }

    public static IAppProxy getDefaultAppProxy() {
        return new IAppProxy() { // from class: com.jingdong.jdsdk.network.dependency.DefaultDependencyFactory.10
            @Override // com.jingdong.jdsdk.network.dependency.IAppProxy
            public void clearCacheFiles() {
            }

            @Override // com.jingdong.jdsdk.network.dependency.IAppProxy
            public void exitApp() {
            }

            @Override // com.jingdong.jdsdk.network.dependency.IAppProxy
            public Activity getCurrentMyActivity() {
                return null;
            }
        };
    }

    public static ICustomUIComponent getDefaultCustomUIComponent() {
        return new ICustomUIComponent() { // from class: com.jingdong.jdsdk.network.dependency.DefaultDependencyFactory.9
            @Override // com.jingdong.jdsdk.network.dependency.ICustomUIComponent
            public Dialog createJdDialogNewStyle(Context context, JDGetWayQueueTools.JdDialogParam jdDialogParam, View.OnClickListener onClickListener, View.OnClickListener onClickListener2, DialogInterface.OnCancelListener onCancelListener) {
                return null;
            }

            @Override // com.jingdong.jdsdk.network.dependency.ICustomUIComponent
            public Dialog createJdDialogWithStyleTimer(Context context, String text, String text2, int index, View.OnClickListener onClickListener, DialogInterface.OnCancelListener onCancelListener) {
                return null;
            }

            @Override // com.jingdong.jdsdk.network.dependency.ICustomUIComponent
            public View createProgressBar() {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams.addRule(13);
                ProgressBar progressBar = new ProgressBar(JDHttpTookit.getEngine().getApplicationContext());
                progressBar.setLayoutParams(layoutParams);
                return progressBar;
            }

            @Override // com.jingdong.jdsdk.network.dependency.ICustomUIComponent
            public void releaseResource(View view) {
            }

            @Override // com.jingdong.jdsdk.network.dependency.ICustomUIComponent
            public void startTimeCountNew(Dialog dialog) {
            }

            @Override // com.jingdong.jdsdk.network.dependency.ICustomUIComponent
            public void updateCountDown(Dialog dialog, int index) {
            }

            @Override // com.jingdong.jdsdk.network.dependency.ICustomUIComponent
            public void updateTick(Dialog dialog, long value) {
            }

            @Override // com.jingdong.jdsdk.network.dependency.ICustomUIComponent
            public Dialog createJdDialogWithStyleTimer(Context context, String text, String text2, String text3, int index, String text4, View.OnClickListener onClickListener, View.OnClickListener onClickListener2, DialogInterface.OnCancelListener onCancelListener) {
                return null;
            }
        };
    }

    public static IDownloadDomainsResolver getDefaultDownloadDomainResolver() {
        return new IDownloadDomainsResolver() { // from class: com.jingdong.jdsdk.network.dependency.DefaultDependencyFactory.14
            @Override // com.jingdong.jdsdk.network.dependency.IDownloadDomainsResolver
            public String getConfig() {
                return "";
            }
        };
    }

    public static IExceptionReportHandler getDefaultExceptionReporter() {
        return new IExceptionReportHandler() { // from class: com.jingdong.jdsdk.network.dependency.DefaultDependencyFactory.5
            @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
            public void reportAEWEvent(String text, String text2) {
            }

            @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
            public void reportDownloadDowngradeData(String text, String text2, String text3, boolean flag, int index, String text4) {
            }

            @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
            public void reportDuplicatePicException(String text) {
            }

            @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
            public void reportHttp2PingTimeoutException(String text, String text2) {
            }

            @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
            public void reportHttpBusinessException(HttpSetting httpSetting, HttpResponse httpResponse) {
            }

            @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
            public void reportHttpException(String text, HttpSetting httpSetting, HttpError httpError, String text2) {
            }

            @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
            public void reportHttpsErrorToServer(String text, HttpSetting httpSetting, Throwable error2) {
            }

            @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
            public void reportNetException(HashMap<String, String> map) {
            }

            @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
            public void reportSSEException(HashMap<String, String> map) {
            }

            @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
            public void sendMtaCommonData(Context context, String text, String text2, String text3, Object obj, String text4, String text5, String text6, String text7) {
            }

            @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
            public void sendPropertyData(Context context, String text, String text2, String text3, String text4) {
            }
        };
    }

    public static IExternalDebugConfig getDefaultExternalDebugConfig() {
        return new IExternalDebugConfig() { // from class: com.jingdong.jdsdk.network.dependency.DefaultDependencyFactory.7
            @Override // com.jingdong.jdsdk.network.dependency.IExternalDebugConfig
            public boolean addFeaturePlayback(HttpSetting httpSetting) {
                return false;
            }

            @Override // com.jingdong.jdsdk.network.dependency.IExternalDebugConfig
            public void addMockerIdName(HttpSetting httpSetting) {
            }

            @Override // com.jingdong.jdsdk.network.dependency.IExternalDebugConfig
            public boolean isForceHttpDownGrade() {
                return false;
            }
        };
    }

    public static IHttpDnsController getDefaultIDns() {
        return new IHttpDnsController() { // from class: com.jingdong.jdsdk.network.dependency.DefaultDependencyFactory.12
            @Override // com.jingdong.jdsdk.network.dependency.IHttpDnsController
            public boolean canUseHttpDns(String text) {
                return false;
            }

            @Override // com.jingdong.jdsdk.network.dependency.IHttpDnsController
            public IpModel getIpModelByHost(String text, boolean flag) {
                return null;
            }

            @Override // com.jingdong.jdsdk.network.dependency.IHttpDnsController
            public boolean isOpenDnsControl() {
                return false;
            }

            @Override // com.jingdong.jdsdk.network.dependency.IHttpDnsController
            public void onHttpDnsReceived(IpModel ipModel) {
            }
        };
    }

    public static ILoginUserController getDefaultLoginUserController() {
        return new ILoginUserController() { // from class: com.jingdong.jdsdk.network.dependency.DefaultDependencyFactory.3
            @Override // com.jingdong.jdsdk.network.dependency.ILoginUserController
            public String getCookie() {
                return "";
            }

            @Override // com.jingdong.jdsdk.network.dependency.ILoginUserController
            public String getLoginType() {
                return "";
            }

            @Override // com.jingdong.jdsdk.network.dependency.ILoginUserController
            public void loginCheck(String text) {
            }

            @Override // com.jingdong.jdsdk.network.dependency.ILoginUserController
            public void logoutOnlineInfo(String text, ILoginUserController.ILoginStateChecker iLoginStateChecker) {
                iLoginStateChecker.onFailure();
            }

            @Override // com.jingdong.jdsdk.network.dependency.ILoginUserController
            public void reportCode3(String text) {
            }
        };
    }

    public static INetworkController getDefaultNetworkController() {
        return new INetworkController() { // from class: com.jingdong.jdsdk.network.dependency.DefaultDependencyFactory.6
            @Override // com.jingdong.jdsdk.network.dependency.INetworkController
            public void autoNetDiagnose() {
            }

            @Override // com.jingdong.jdsdk.network.dependency.INetworkController
            public boolean isAllowNetworkConnection() {
                return true;
            }
        };
    }

    public static IPHCEncryptionPlugin getDefaultPHCEncryptionPlugin() {
        return new IPHCEncryptionPlugin() { // from class: com.jingdong.jdsdk.network.dependency.DefaultDependencyFactory.11
            @Override // com.jingdong.jdsdk.network.dependency.IPHCEncryptionPlugin
            public String getEncryptBodyParamStr(HttpSetting httpSetting, JDJSONObject jDJSONObject) {
                return jDJSONObject.toString();
            }

            @Override // com.jingdong.jdsdk.network.dependency.IPHCEncryptionPlugin
            public void reportDecryptError(Throwable error2) {
            }

            @Override // com.jingdong.jdsdk.network.dependency.IPHCEncryptionPlugin
            public void reportEncryptError(String text, Throwable error2) {
            }

            @Override // com.jingdong.jdsdk.network.dependency.IPHCEncryptionPlugin
            public void reportGateWayDecryptError(String text, String text2) {
            }

            @Override // com.jingdong.jdsdk.network.dependency.IPHCEncryptionPlugin
            public void reportInitError(String text, String text2) {
            }

            @Override // com.jingdong.jdsdk.network.dependency.IPHCEncryptionPlugin
            public void resendEncryptError(String text) {
            }

            @Override // com.jingdong.jdsdk.network.dependency.IPHCEncryptionPlugin
            public void resendServer731Error(String text, String text2) {
            }
        };
    }

    public static IRuntimeConfig getDefaultRuntimeConfig() {
        return new IRuntimeConfig() { // from class: com.jingdong.jdsdk.network.dependency.DefaultDependencyFactory.1
            @Override // com.jingdong.jdsdk.network.dependency.IRuntimeConfig
            public boolean getBoolean(String text, boolean flag) {
                return flag;
            }

            @Override // com.jingdong.jdsdk.network.dependency.IRuntimeConfig
            public String getDataFromMobileConfig(String text, String text2) {
                return text2;
            }

            @Override // com.jingdong.jdsdk.network.dependency.IRuntimeConfig
            public List<String> getFunctionIdViaCategory(List<String> list) {
                return null;
            }

            @Override // com.jingdong.jdsdk.network.dependency.IRuntimeConfig
            public String getStringFromPreference(String text) {
                return "";
            }

            @Override // com.jingdong.jdsdk.network.dependency.IRuntimeConfig
            public boolean isXTime() {
                return false;
            }

            @Override // com.jingdong.jdsdk.network.dependency.IRuntimeConfig
            public String getDataFromMobileConfig(String text, String text2, String text3, String text4) {
                return text4;
            }
        };
    }

    public static IStatInfoConfig getDefaultStatInfoConfig() {
        return new IStatInfoConfig() { // from class: com.jingdong.jdsdk.network.dependency.DefaultDependencyFactory.2
            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public boolean canUseReferer() {
                return false;
            }

            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public String encryptBody(String text) {
                return text;
            }

            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public Map<String, String> getColorStatParamStr(boolean flag, boolean flag12, boolean flag13, Map<String, String> map, String text) {
                return new HashMap();
            }

            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public Map<String, String> getCommonEncryptPostParams(HttpSetting httpSetting) {
                return Collections.emptyMap();
            }

            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public Map<String, String> getCommonPostParams(HttpSetting httpSetting) {
                return Collections.emptyMap();
            }

            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public String getDeviceUUID(String text, boolean flag) {
                return "unknown";
            }

            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public String getJdv() {
                return null;
            }

            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public String getSseStatistic(String text) {
                return "";
            }

            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public String getStatisticReportString(HttpSetting httpSetting) {
                return "";
            }

            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public Map<String, String> getUniformHeaderField(boolean flag, boolean flag12) {
                return new HashMap();
            }

            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public String getVersionName() {
                return JDHybridContainerPlugin.WEB_VERSION;
            }

            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public void reportTlsHandshakeStatData(JDNetworkStatisticTool.TlsStatEntry tlsStatEntry) {
            }

            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public void saveNetworkStatistic(HashMap<String, Integer> map) {
            }

            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public void saveSseStatistic(String text, String text2) {
            }

            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public String getDeviceUUID(boolean flag) {
                return "unknown";
            }

            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public String getStatisticReportString(String text, boolean flag, boolean flag12, boolean flag13, Map<String, String> map, String text2) {
                return "";
            }
        };
    }

    public static IWebCookieProvider getDefaultWebCookieProvider() {
        return new IWebCookieProvider() { // from class: com.jingdong.jdsdk.network.dependency.DefaultDependencyFactory.4
            @Override // com.jingdong.jdsdk.network.dependency.IWebCookieProvider
            public String getWebCookie() {
                return "";
            }
        };
    }
}
