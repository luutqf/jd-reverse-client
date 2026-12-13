package com.jingdong.jdsdk.network;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.jd.framework.network.JDNetworkHelper;
import com.jd.framework.network.dialing.ConnectivityChangeObserver;
import com.jd.framework.network.dialing.DNSManager;
import com.jd.framework.network.dialing.LocalDNSDailer;
import com.jd.framework.network.dialingv2.DialingManager;
import com.jd.framework.network.filedown.internal.BaseDownloader;
import com.jd.framework.network.impl.BizInterceptor;
import com.jd.framework.network.impl.JDNetworkDefault;
import com.jd.sse.r;
import com.jingdong.common.network.AbsDialogController;
import com.jingdong.common.network.InternalActivityLifecycleCallbacks;
import com.jingdong.jdsdk.network.config.BuildInIPBackUpConfig;
import com.jingdong.jdsdk.network.config.RuntimeConfigHelper;
import com.jingdong.jdsdk.network.dependency.DefaultDependencyFactory;
import com.jingdong.jdsdk.network.dependency.IAppProxy;
import com.jingdong.jdsdk.network.dependency.IBusinessJsonCodeEventListener;
import com.jingdong.jdsdk.network.dependency.ICustomUIComponent;
import com.jingdong.jdsdk.network.dependency.IDictionaryProvider;
import com.jingdong.jdsdk.network.dependency.IDownloadDomainsResolver;
import com.jingdong.jdsdk.network.dependency.IExceptionReportHandler;
import com.jingdong.jdsdk.network.dependency.IExternalDebugConfig;
import com.jingdong.jdsdk.network.dependency.IGatewayRespHeaderListener;
import com.jingdong.jdsdk.network.dependency.IGuardVerifyPlugin;
import com.jingdong.jdsdk.network.dependency.IHardGuardVerifyPlugin;
import com.jingdong.jdsdk.network.dependency.IHttpDnsController;
import com.jingdong.jdsdk.network.dependency.IJDGuardPlugin;
import com.jingdong.jdsdk.network.dependency.ILoginUserController;
import com.jingdong.jdsdk.network.dependency.INetLogTracer;
import com.jingdong.jdsdk.network.dependency.INetworkController;
import com.jingdong.jdsdk.network.dependency.INetworkEventDataReporter;
import com.jingdong.jdsdk.network.dependency.IPHCEncryptionPlugin;
import com.jingdong.jdsdk.network.dependency.IPerformanceReporter;
import com.jingdong.jdsdk.network.dependency.IRuntimeConfig;
import com.jingdong.jdsdk.network.dependency.IStatInfoConfig;
import com.jingdong.jdsdk.network.dependency.ITrafficRecordListener;
import com.jingdong.jdsdk.network.dependency.IWebCookieProvider;
import com.jingdong.jdsdk.network.toolbox.AirEarlyWarning;
import com.jingdong.jdsdk.network.toolbox.ExceptionReportDelegate;
import com.jingdong.jdsdk.nqe.NetworkQualityDetector;
import com.jingdong.sdk.oklog.OKLog;
import ge0.a;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Interceptor;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/JDHttpTookit.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`TAG`。
 *
 * <h3>成员方法（86 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>addBizInterceptor</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>addNetworkIntercepter</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>build</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>enableEncryptWhiteList</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>functionIdPrefix</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>isPrintLog</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>needVerifySignature</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>setAppId</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>setAppProxy</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>setBusinessJsonCodeListener</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>setBusinessLayerCheckSwitch</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>setCustomUIComponentImpl</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>setDictionaryProvider</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>setDownloadDomainResolver</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>setExceptionReporter</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>setExternalDebugConfigImpl</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>setGateWayRespHeaderListener</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>setGuardVerifyPlugin</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>setHardGuardVerifyPlugin</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>setHttpDnsController</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>setHttpErrorDialogImpl</code></td><td>1</td></tr>
 * <tr><td>22</td><td>public</td><td><code>setJDGuardPlugin</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>setLoginUserControllerImpl</code></td><td>1</td></tr>
 * <tr><td>24</td><td>public</td><td><code>setNetTracer</code></td><td>1</td></tr>
 * <tr><td>25</td><td>public</td><td><code>setNetworkControllerImpl</code></td><td>1</td></tr>
 * <tr><td>26</td><td>public</td><td><code>setPerformanceReporter</code></td><td>1</td></tr>
 * <tr><td>27</td><td>public</td><td><code>setPhcEncryptionPlugin</code></td><td>1</td></tr>
 * <tr><td>28</td><td>public</td><td><code>setRuntimeConfigImpl</code></td><td>1</td></tr>
 * <tr><td>29</td><td>public</td><td><code>setSecretKey</code></td><td>1</td></tr>
 * <tr><td>30</td><td>public</td><td><code>setSecretKey4Test</code></td><td>1</td></tr>
 * <tr><td>31</td><td>public</td><td><code>setStatInfoConfigImpl</code></td><td>1</td></tr>
 * <tr><td>32</td><td>public</td><td><code>setTrafficRecordListener</code></td><td>1</td></tr>
 * <tr><td>33</td><td>public</td><td><code>setUserAgent</code></td><td>1</td></tr>
 * <tr><td>34</td><td>public</td><td><code>setWebCookieProvider</code></td><td>1</td></tr>
 * <tr><td>35</td><td>public</td><td><code>getAppId</code></td><td>0</td></tr>
 * <tr><td>36</td><td>public</td><td><code>getAppProxy</code></td><td>0</td></tr>
 * <tr><td>37</td><td>public</td><td><code>getApplicationContext</code></td><td>0</td></tr>
 * <tr><td>38</td><td>public</td><td><code>getBizInterceptors</code></td><td>0</td></tr>
 * <tr><td>39</td><td>public</td><td><code>getBusinessJsonCodeEventListener</code></td><td>0</td></tr>
 * <tr><td>40</td><td>public</td><td><code>getConnectivityChangeObserver</code></td><td>0</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 46 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class JDHttpTookit {
    public static final String TAG = "JDHttpTookit";
    private static Engine sEngine;

    public static class Engine {
        String appId;
        IAppProxy appProxy;
        final List<BizInterceptor> bizInterceptors;
        IBusinessJsonCodeEventListener businessJsonCodeEventListener;
        ConnectivityChangeObserver connectivityChangeObserver;
        Context context;
        ICustomUIComponent customUIComponentImpl;
        IDictionaryProvider dictionaryProvider;
        IDownloadDomainsResolver downloadDomainsResolver;
        boolean enableBusinessLayerCheck;
        boolean enableEncryptWhiteList;
        ExceptionReportDelegate exceptionReportDelegate;
        IExternalDebugConfig externalDebugConfigImpl;
        String functionIdPrefix;
        IGatewayRespHeaderListener gatewayRespHeaderListener;
        IGuardVerifyPlugin guardVerifyPlugin;
        IHardGuardVerifyPlugin hardGuardVerifyPlugin;
        IHttpDnsController httpDnsControllerImpl;
        AbsDialogController.IDialog httpErrorDialogImpl;
        InternalActivityLifecycleCallbacks internalActivityLifecycleCallbacks;
        boolean isPrintLog;
        IJDGuardPlugin jdGuardPlugin;
        ILoginUserController loginUserControllerImpl;
        boolean needVerifySignatureFlag;
        INetLogTracer netLogTracer;
        INetworkController networkControllerImpl;
        final List<Interceptor> networkInterceptors;
        NetworkQualityDetector networkQualityDetector;
        IPerformanceReporter performanceReporter;
        IPHCEncryptionPlugin phcEncryptionPlugin;
        INetworkEventDataReporter reporterImpl;
        IRuntimeConfig runtimeConfigImpl;
        String secretKey;
        IStatInfoConfig statInfoConfigImpl;
        String testSecretKey;
        ITrafficRecordListener trafficRecordListener;
        String userAgent;
        IWebCookieProvider webCookieProvider;

        public static final class Builder {
            String appId;
            IAppProxy appProxy;
            final List<BizInterceptor> bizInterceptors;
            IBusinessJsonCodeEventListener businessJsonCodeEventListener;
            Context context;
            ICustomUIComponent customUIComponentImpl;
            IDictionaryProvider dictionaryProvider;
            IDownloadDomainsResolver downloadDomainsResolver;
            boolean enableBusinessLayerCheck;
            boolean enableEncryptWhiteList;
            ExceptionReportDelegate exceptionReportDelegate;
            IExternalDebugConfig externalDebugConfigImpl;
            String functionIdPrefix;
            IGatewayRespHeaderListener gatewayRespHeaderListener;
            IGuardVerifyPlugin guardVerifyPlugin;
            IHardGuardVerifyPlugin hardGuardVerifyPlugin;
            IHttpDnsController httpDnsControllerImpl;
            AbsDialogController.IDialog httpErrorDialogImpl;
            boolean isPrintLog;
            IJDGuardPlugin jdGuardPlugin;
            ILoginUserController loginUserControllerImpl;
            boolean needVerifySignatureFlag;
            INetLogTracer netLogTracer;
            INetworkController networkControllerImpl;
            final List<Interceptor> networkInterceptors;
            IPerformanceReporter performanceReporter;
            IPHCEncryptionPlugin phcEncryptionPlugin;
            INetworkEventDataReporter reporterImpl;
            IRuntimeConfig runtimeConfigImpl;
            String secretKey;
            IStatInfoConfig statInfoConfigImpl;
            String testSecretKey;
            ITrafficRecordListener trafficRecordListener;
            String userAgent;
            IWebCookieProvider webCookieProvider;

            private Builder(Context context) {
                this.needVerifySignatureFlag = true;
                this.enableBusinessLayerCheck = true;
                this.enableEncryptWhiteList = false;
                this.networkInterceptors = new ArrayList();
                this.bizInterceptors = new ArrayList();
                this.context = context;
                this.exceptionReportDelegate = new ExceptionReportDelegate();
            }

            public Builder addBizInterceptor(BizInterceptor bizInterceptor) {
                if (bizInterceptor != null) {
                    this.bizInterceptors.add(bizInterceptor);
                }
                return this;
            }

            public Builder addNetworkIntercepter(Interceptor interceptor) {
                if (interceptor == null) {
                    throw new IllegalArgumentException("interceptor == null");
                }
                this.networkInterceptors.add(interceptor);
                return this;
            }

            public Engine build() {
                return new Engine(this);
            }

            public Builder enableEncryptWhiteList(boolean flag) {
                this.enableEncryptWhiteList = flag;
                return this;
            }

            public Builder functionIdPrefix(String text2) {
                this.functionIdPrefix = text2;
                return this;
            }

            public Builder isPrintLog(boolean flag) {
                this.isPrintLog = flag;
                return this;
            }

            public Builder needVerifySignature(boolean flag) {
                this.needVerifySignatureFlag = flag;
                return this;
            }

            public Builder setAppId(String text2) {
                this.appId = text2;
                return this;
            }

            public Builder setAppProxy(IAppProxy iAppProxy) {
                this.appProxy = iAppProxy;
                return this;
            }

            public Builder setBusinessJsonCodeListener(IBusinessJsonCodeEventListener iBusinessJsonCodeEventListener) {
                this.businessJsonCodeEventListener = iBusinessJsonCodeEventListener;
                return this;
            }

            public Builder setBusinessLayerCheckSwitch(boolean flag) {
                this.enableBusinessLayerCheck = flag;
                return this;
            }

            public Builder setCustomUIComponentImpl(ICustomUIComponent iCustomUIComponent) {
                this.customUIComponentImpl = iCustomUIComponent;
                return this;
            }

            public Builder setDictionaryProvider(IDictionaryProvider iDictionaryProvider) {
                this.dictionaryProvider = iDictionaryProvider;
                return this;
            }

            public Builder setDownloadDomainResolver(IDownloadDomainsResolver iDownloadDomainsResolver) {
                this.downloadDomainsResolver = iDownloadDomainsResolver;
                return this;
            }

            public Builder setExceptionReporter(IExceptionReportHandler iExceptionReportHandler) {
                this.exceptionReportDelegate.setReporter(iExceptionReportHandler);
                return this;
            }

            public Builder setExternalDebugConfigImpl(IExternalDebugConfig iExternalDebugConfig) {
                this.externalDebugConfigImpl = iExternalDebugConfig;
                return this;
            }

            public Builder setGateWayRespHeaderListener(IGatewayRespHeaderListener iGatewayRespHeaderListener) {
                this.gatewayRespHeaderListener = iGatewayRespHeaderListener;
                return this;
            }

            public Builder setGuardVerifyPlugin(IGuardVerifyPlugin iGuardVerifyPlugin) {
                this.guardVerifyPlugin = iGuardVerifyPlugin;
                return this;
            }

            public Builder setHardGuardVerifyPlugin(IHardGuardVerifyPlugin iHardGuardVerifyPlugin) {
                this.hardGuardVerifyPlugin = iHardGuardVerifyPlugin;
                return this;
            }

            public Builder setHttpDnsController(IHttpDnsController iHttpDnsController) {
                this.httpDnsControllerImpl = iHttpDnsController;
                return this;
            }

            public Builder setHttpErrorDialogImpl(AbsDialogController.IDialog iDialog) {
                this.httpErrorDialogImpl = iDialog;
                return this;
            }

            public Builder setJDGuardPlugin(IJDGuardPlugin iJDGuardPlugin) {
                this.jdGuardPlugin = iJDGuardPlugin;
                return this;
            }

            public Builder setLoginUserControllerImpl(ILoginUserController iLoginUserController) {
                this.loginUserControllerImpl = iLoginUserController;
                return this;
            }

            public Builder setNetTracer(INetLogTracer iNetLogTracer) {
                this.netLogTracer = iNetLogTracer;
                return this;
            }

            public Builder setNetworkControllerImpl(INetworkController iNetworkController) {
                this.networkControllerImpl = iNetworkController;
                return this;
            }

            public Builder setPerformanceReporter(IPerformanceReporter iPerformanceReporter) {
                this.performanceReporter = iPerformanceReporter;
                return this;
            }

            public Builder setPhcEncryptionPlugin(IPHCEncryptionPlugin iPHCEncryptionPlugin) {
                this.phcEncryptionPlugin = iPHCEncryptionPlugin;
                return this;
            }

            public Builder setRuntimeConfigImpl(IRuntimeConfig iRuntimeConfig) {
                this.runtimeConfigImpl = iRuntimeConfig;
                return this;
            }

            public Builder setSecretKey(String text2) {
                this.secretKey = text2;
                return this;
            }

            public Builder setSecretKey4Test(String text2) {
                this.testSecretKey = text2;
                return this;
            }

            public Builder setStatInfoConfigImpl(IStatInfoConfig iStatInfoConfig) {
                this.statInfoConfigImpl = iStatInfoConfig;
                return this;
            }

            public Builder setTrafficRecordListener(ITrafficRecordListener iTrafficRecordListener) {
                this.trafficRecordListener = iTrafficRecordListener;
                return this;
            }

            public Builder setUserAgent(String text2) {
                this.userAgent = text2;
                return this;
            }

            public Builder setWebCookieProvider(IWebCookieProvider iWebCookieProvider) {
                this.webCookieProvider = iWebCookieProvider;
                return this;
            }
        }

        private Engine(Builder builder) {
            this.enableEncryptWhiteList = false;
            ArrayList arrayList = new ArrayList();
            this.networkInterceptors = arrayList;
            ArrayList arrayList2 = new ArrayList();
            this.bizInterceptors = arrayList2;
            this.context = builder.context;
            this.isPrintLog = builder.isPrintLog;
            this.needVerifySignatureFlag = builder.needVerifySignatureFlag;
            this.secretKey = builder.secretKey;
            this.testSecretKey = builder.testSecretKey;
            this.appId = builder.appId;
            arrayList.addAll(builder.networkInterceptors);
            arrayList2.addAll(builder.bizInterceptors);
            this.runtimeConfigImpl = builder.runtimeConfigImpl;
            this.statInfoConfigImpl = builder.statInfoConfigImpl;
            this.loginUserControllerImpl = builder.loginUserControllerImpl;
            this.webCookieProvider = builder.webCookieProvider;
            this.exceptionReportDelegate = builder.exceptionReportDelegate;
            this.networkControllerImpl = builder.networkControllerImpl;
            this.externalDebugConfigImpl = builder.externalDebugConfigImpl;
            this.customUIComponentImpl = builder.customUIComponentImpl;
            this.phcEncryptionPlugin = builder.phcEncryptionPlugin;
            this.httpDnsControllerImpl = builder.httpDnsControllerImpl;
            this.reporterImpl = builder.reporterImpl;
            this.appProxy = builder.appProxy;
            this.enableBusinessLayerCheck = builder.enableBusinessLayerCheck;
            this.userAgent = builder.userAgent;
            this.functionIdPrefix = builder.functionIdPrefix;
            this.httpErrorDialogImpl = builder.httpErrorDialogImpl;
            this.enableEncryptWhiteList = builder.enableEncryptWhiteList;
            this.gatewayRespHeaderListener = builder.gatewayRespHeaderListener;
            this.trafficRecordListener = builder.trafficRecordListener;
            this.guardVerifyPlugin = builder.guardVerifyPlugin;
            this.hardGuardVerifyPlugin = builder.hardGuardVerifyPlugin;
            this.jdGuardPlugin = builder.jdGuardPlugin;
            this.downloadDomainsResolver = builder.downloadDomainsResolver;
            this.businessJsonCodeEventListener = builder.businessJsonCodeEventListener;
            this.performanceReporter = builder.performanceReporter;
            this.dictionaryProvider = builder.dictionaryProvider;
            this.netLogTracer = builder.netLogTracer;
        }

        public String getAppId() {
            return this.appId;
        }

        public IAppProxy getAppProxy() {
            if (this.appProxy == null) {
                this.appProxy = DefaultDependencyFactory.getDefaultAppProxy();
            }
            return this.appProxy;
        }

        public Context getApplicationContext() {
            return this.context;
        }

        public List<BizInterceptor> getBizInterceptors() {
            return this.bizInterceptors;
        }

        public IBusinessJsonCodeEventListener getBusinessJsonCodeEventListener() {
            if (this.businessJsonCodeEventListener == null) {
                this.businessJsonCodeEventListener = DefaultDependencyFactory.getBusinessJsonCodeEventListener();
            }
            return this.businessJsonCodeEventListener;
        }

        public ConnectivityChangeObserver getConnectivityChangeObserver() {
            return this.connectivityChangeObserver;
        }

        public ICustomUIComponent getCustomUIComponentImpl() {
            if (this.customUIComponentImpl == null) {
                this.customUIComponentImpl = DefaultDependencyFactory.getDefaultCustomUIComponent();
            }
            return this.customUIComponentImpl;
        }

        public IDictionaryProvider getDictionaryProvider() {
            return this.dictionaryProvider;
        }

        public IDownloadDomainsResolver getDownloadDomainsResolver() {
            if (this.downloadDomainsResolver == null) {
                this.downloadDomainsResolver = DefaultDependencyFactory.getDefaultDownloadDomainResolver();
            }
            return this.downloadDomainsResolver;
        }

        public ExceptionReportDelegate getExceptionReportDelegate() {
            ExceptionReportDelegate exceptionReportDelegate = this.exceptionReportDelegate;
            if (exceptionReportDelegate.reporter == null) {
                exceptionReportDelegate.setReporter(DefaultDependencyFactory.getDefaultExceptionReporter());
            }
            return this.exceptionReportDelegate;
        }

        public IExternalDebugConfig getExternalDebugConfigImpl() {
            if (this.externalDebugConfigImpl == null) {
                this.externalDebugConfigImpl = DefaultDependencyFactory.getDefaultExternalDebugConfig();
            }
            return this.externalDebugConfigImpl;
        }

        public String getFunctionIdPrefix() {
            return this.functionIdPrefix;
        }

        public IGatewayRespHeaderListener getGatewayRespHeaderListener() {
            return this.gatewayRespHeaderListener;
        }

        public IGuardVerifyPlugin getGuardVerifyPlugin() {
            if (this.guardVerifyPlugin == null) {
                this.guardVerifyPlugin = new IGuardVerifyPlugin() { // from class: com.jingdong.jdsdk.network.JDHttpTookit.Engine.1
                    @Override // com.jingdong.jdsdk.network.dependency.IGuardVerifyPlugin
                    public String getLmtValue() {
                        return null;
                    }

                    @Override // com.jingdong.jdsdk.network.dependency.IGuardVerifyPlugin
                    public String getVerifyToken() {
                        return "";
                    }

                    @Override // com.jingdong.jdsdk.network.dependency.IGuardVerifyPlugin
                    public boolean isVerifyWindowShowing() {
                        return false;
                    }

                    @Override // com.jingdong.jdsdk.network.dependency.IGuardVerifyPlugin
                    public void onActivityDestroyed(Activity activity) {
                    }

                    @Override // com.jingdong.jdsdk.network.dependency.IGuardVerifyPlugin
                    public boolean onLineSwitchOpen() {
                        return false;
                    }

                    @Override // com.jingdong.jdsdk.network.dependency.IGuardVerifyPlugin
                    public void onLogout() {
                    }

                    @Override // com.jingdong.jdsdk.network.dependency.IGuardVerifyPlugin
                    public void onTriggerVerifyCheck(String text2, String text22, String text3) {
                    }
                };
            }
            return this.guardVerifyPlugin;
        }

        public IHardGuardVerifyPlugin getHardGuardVerifyPlugin() {
            if (this.hardGuardVerifyPlugin == null) {
                this.hardGuardVerifyPlugin = new IHardGuardVerifyPlugin() { // from class: com.jingdong.jdsdk.network.JDHttpTookit.Engine.2
                    @Override // com.jingdong.jdsdk.network.dependency.IHardGuardVerifyPlugin
                    public void removeSampleHandleView() {
                    }

                    @Override // com.jingdong.jdsdk.network.dependency.IHardGuardVerifyPlugin
                    public void triggerGuardVerifyCheck(String text2, IHardGuardVerifyPlugin.ICheckListener iCheckListener) {
                    }
                };
            }
            return this.hardGuardVerifyPlugin;
        }

        public IHttpDnsController getHttpDnsControllerImpl() {
            if (this.httpDnsControllerImpl == null) {
                this.httpDnsControllerImpl = DefaultDependencyFactory.getDefaultIDns();
            }
            return this.httpDnsControllerImpl;
        }

        public AbsDialogController.IDialog getHttpErrorDialogImpl() {
            return this.httpErrorDialogImpl;
        }

        public InternalActivityLifecycleCallbacks getInternalActivityLifecycleCallbacks() {
            return this.internalActivityLifecycleCallbacks;
        }

        public IJDGuardPlugin getJdGuardPlugin() {
            return this.jdGuardPlugin;
        }

        public ILoginUserController getLoginUserControllerImpl() {
            if (this.loginUserControllerImpl == null) {
                this.loginUserControllerImpl = DefaultDependencyFactory.getDefaultLoginUserController();
            }
            return this.loginUserControllerImpl;
        }

        public INetLogTracer getNetLogTracer() {
            return this.netLogTracer;
        }

        public INetworkController getNetworkControllerImpl() {
            if (this.networkControllerImpl == null) {
                this.networkControllerImpl = DefaultDependencyFactory.getDefaultNetworkController();
            }
            return this.networkControllerImpl;
        }

        public INetworkEventDataReporter getNetworkEventDataReporter() {
            if (this.reporterImpl == null) {
                this.reporterImpl = DefaultDependencyFactory.defaultNetworkEventDataReporter();
            }
            return this.reporterImpl;
        }

        public List<Interceptor> getNetworkInterceptors() {
            return this.networkInterceptors;
        }

        public IPerformanceReporter getPerformanceReporter() {
            return this.performanceReporter;
        }

        public IPHCEncryptionPlugin getPhcEncryptionPlugin() {
            if (this.phcEncryptionPlugin == null) {
                this.phcEncryptionPlugin = DefaultDependencyFactory.getDefaultPHCEncryptionPlugin();
            }
            return this.phcEncryptionPlugin;
        }

        public IRuntimeConfig getRuntimeConfigImpl() {
            if (this.runtimeConfigImpl == null) {
                this.runtimeConfigImpl = DefaultDependencyFactory.getDefaultRuntimeConfig();
            }
            return this.runtimeConfigImpl;
        }

        public String getSecretKey() {
            return this.secretKey;
        }

        public IStatInfoConfig getStatInfoConfigImpl() {
            if (this.statInfoConfigImpl == null) {
                this.statInfoConfigImpl = DefaultDependencyFactory.getDefaultStatInfoConfig();
            }
            return this.statInfoConfigImpl;
        }

        public String getTestSecretKey() {
            return this.testSecretKey;
        }

        public ITrafficRecordListener getTrafficRecordListener() {
            return this.trafficRecordListener;
        }

        public String getUserAgent() {
            return this.userAgent;
        }

        public NetworkQualityDetector getWeakNetworkDetector() {
            return this.networkQualityDetector;
        }

        public IWebCookieProvider getWebCookieProvider() {
            if (this.webCookieProvider == null) {
                this.webCookieProvider = DefaultDependencyFactory.getDefaultWebCookieProvider();
            }
            return this.webCookieProvider;
        }

        public boolean isEnableBusinessLayerCheck() {
            return this.enableBusinessLayerCheck;
        }

        public boolean isEnableEncryptWhiteList() {
            return this.enableEncryptWhiteList;
        }

        public boolean isNeedVerifySignature() {
            return this.needVerifySignatureFlag;
        }

        public boolean isPrintLog() {
            return this.isPrintLog;
        }

        public boolean isThirdApp() {
            return (TextUtils.isEmpty(getAppId()) || TextUtils.isEmpty(getSecretKey())) ? false : true;
        }

        public void launch() {
            JDNetworkHelper.setup(JDNetworkDefault.Builder.newBuilder(this.context).isPrintLog(this.isPrintLog).buildInIPBackUpConfig(new BuildInIPBackUpConfig()).build());
            DialingManager.getInstance().initialize();
            InternalActivityLifecycleCallbacks internalActivityLifecycleCallbacks = new InternalActivityLifecycleCallbacks();
            this.internalActivityLifecycleCallbacks = internalActivityLifecycleCallbacks;
            Context context = this.context;
            if (context instanceof Application) {
                ((Application) context).registerActivityLifecycleCallbacks(internalActivityLifecycleCallbacks);
            }
            if (RuntimeConfigHelper.enableWeakNetworkDetect()) {
                this.networkQualityDetector = new NetworkQualityDetector();
            }
            ConnectivityChangeObserver connectivityChangeObserver = new ConnectivityChangeObserver(this.context);
            this.connectivityChangeObserver = connectivityChangeObserver;
            connectivityChangeObserver.addEventListener(DNSManager.getInstance());
            this.connectivityChangeObserver.addEventListener(LocalDNSDailer.getInstance());
            this.connectivityChangeObserver.addEventListener(DialingManager.getInstance());
            this.connectivityChangeObserver.addEventListener(BaseDownloader.getDownloadRouteSelector());
            this.connectivityChangeObserver.addEventListener(a.b());
            this.connectivityChangeObserver.addEventListener(r.q());
            AirEarlyWarning.getInstance().launch();
        }
    }

    public static Engine getEngine() {
        if (sEngine == null) {
            OKLog.e("JDHttpTookit", "JdHttpToolkit not initialized yet, please init first.");
        }
        return sEngine;
    }

    public static void initialize(Engine engine) {
        if (sEngine != null) {
            OKLog.e("JDHttpTookit", "duplicate initialize!");
        } else {
            sEngine = engine;
            engine.launch();
        }
    }

    public static Engine.Builder newBuilder(Context context) {
        return new Engine.Builder(context);
    }
}
