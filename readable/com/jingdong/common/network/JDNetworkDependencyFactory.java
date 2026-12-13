package com.jingdong.common.network;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import com.jd.aips.verify.tracker.VerifyTracker;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONArray;
import com.jd.framework.json.JDJSONObject;
import com.jd.framework.network.dialingv2.DialingManager;
import com.jd.framework.network.error.JDError;
import com.jd.framework.network.toolbox.JDNetworkStatisticTool;
import com.jd.mall.kmp.openapp.OpenAppMonitorKeys;
import com.jd.taronative.basic.processors.TNReplayTrackProcessor;
import com.jd.taronative.utils.TNConstants;
import com.jd.verify.VerifyPrivacyInfoProxy;
import com.jingdong.app.mall.bundle.jdrhsdk.api.JDRiskHandleData;
import com.jingdong.app.mall.bundle.jdrhsdk.api.JDRiskHandleError;
import com.jingdong.app.mall.bundle.jdrhsdk.api.JDRiskHandleListener;
import com.jingdong.app.mall.bundle.jdrhsdk.api.JDRiskHandleManager;
import com.jingdong.app.mall.bundle.jdrhsdk.api.JDRiskHandleOption;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.app.mall.bundle.mobileConfig.SwitchFetcher;
import com.jingdong.app.mall.mocker.MockerUtils;
import com.jingdong.app.mall.performance.PerformanceReporter;
import com.jingdong.common.ActivityManagerUtil;
import com.jingdong.common.BaseApplication;
import com.jingdong.common.BaseFrameUtil;
import com.jingdong.common.address.protocal.AddressConstants;
import com.jingdong.common.entity.personal.PersonalConstants;
import com.jingdong.common.handle.JDRiskHandleHelper;
import com.jingdong.common.login.DeviceFinger;
import com.jingdong.common.login.LoginLocationUtil;
import com.jingdong.common.login.LoginReportUtil;
import com.jingdong.common.login.LoginUserBase;
import com.jingdong.common.login.SafetyManager;
import com.jingdong.common.network.encrypt.EncryptBodyController;
import com.jingdong.common.network.encrypt.EncryptHeaderController;
import com.jingdong.common.network.encrypt.EncryptStatParamController;
import com.jingdong.common.runTimeConfig.ConfigUtil;
import com.jingdong.common.ui.JDDialog;
import com.jingdong.common.ui.JDDialogFactory;
import com.jingdong.common.ui.JdDialogParam;
import com.jingdong.common.ui.LottieLoadingView;
import com.jingdong.common.utils.DeviceInfoHelper;
import com.jingdong.common.utils.JDGetWayQueueTools;
import com.jingdong.common.utils.ScreenshotUtil;
import com.jingdong.common.utils.StatisticsReportUtil;
import com.jingdong.common.utils.UserUtil;
import com.jingdong.common.utils.XTimeUtils;
import com.jingdong.common.web.util.CookieUtil;
import com.jingdong.jdma.JDMaInterface;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.config.Configuration;
import com.jingdong.jdsdk.config.HostConfig;
import com.jingdong.jdsdk.mta.JDMtaUtils;
import com.jingdong.jdsdk.mta.FollowEventTracker;
import com.jingdong.jdsdk.network.config.InternalConfiguration;
import com.jingdong.jdsdk.network.config.PlaybackBean;
import com.jingdong.jdsdk.network.config.RuntimeConfigHelper;
import com.jingdong.jdsdk.network.db.entry.CacheFileTable;
import com.jingdong.jdsdk.network.dependency.IAppProxy;
import com.jingdong.jdsdk.network.dependency.IBusinessJsonCodeEventListener;
import com.jingdong.jdsdk.network.dependency.ICustomUIComponent;
import com.jingdong.jdsdk.network.dependency.IDownloadDomainsResolver;
import com.jingdong.jdsdk.network.dependency.IExceptionReportHandler;
import com.jingdong.jdsdk.network.dependency.IExternalDebugConfig;
import com.jingdong.jdsdk.network.dependency.IGatewayRespHeaderListener;
import com.jingdong.jdsdk.network.dependency.IGuardVerifyPlugin;
import com.jingdong.jdsdk.network.dependency.IHardGuardVerifyPlugin;
import com.jingdong.jdsdk.network.dependency.IHttpDnsController;
import com.jingdong.jdsdk.network.dependency.ILoginUserController;
import com.jingdong.jdsdk.network.dependency.INetLogTracer;
import com.jingdong.jdsdk.network.dependency.INetworkController;
import com.jingdong.jdsdk.network.dependency.IPHCEncryptionPlugin;
import com.jingdong.jdsdk.network.dependency.IPerformanceReporter;
import com.jingdong.jdsdk.network.dependency.IRuntimeConfig;
import com.jingdong.jdsdk.network.dependency.IStatInfoConfig;
import com.jingdong.jdsdk.network.dependency.ITrafficRecordListener;
import com.jingdong.jdsdk.network.dependency.IWebCookieProvider;
import com.jingdong.jdsdk.network.performance.NetPerformanceReporter;
import com.jingdong.jdsdk.network.toolbox.ExceptionReporter;
import com.jingdong.jdsdk.network.toolbox.HttpConstant;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.jdsdk.network.toolbox.SimpleFileUploader;
import com.jingdong.jdsdk.network.utils.HttpUtils;
import com.jingdong.jdsdk.network.utils.JDDnsUtil;
import com.jingdong.jdsdk.network.utils.JDNetworkConstant;
import com.jingdong.jdsdk.network.utils.NetworkXConfig;
import com.jingdong.jdsdk.network.utils.StatSharePreferenceUtil;
import com.jingdong.jdsdk.utils.JSONObjectProxy;
import com.jingdong.jdsdk.utils.JsonEncryptUtil;
import com.jingdong.jdsdk.utils.PackageInfoUtil;
import com.jingdong.jdsdk.utils.SharedPreferencesUtil;
import com.jingdong.lib.netdiagnosis.NetDiagnosisController;
import com.jingdong.sdk.baseinfo.BaseInfo;
import com.jingdong.sdk.dialingtest.JdDTSdk;
import com.jingdong.sdk.eldermode.util.JDElderModeDataHelper;
import com.jingdong.sdk.jdhttpdns.JDHttpDnsToolkit;
import com.jingdong.sdk.jdhttpdns.listener.IConfigProvider;
import com.jingdong.sdk.jdhttpdns.listener.IFailureController;
import com.jingdong.sdk.jdhttpdns.listener.IKeyParamProvider;
import com.jingdong.sdk.jdhttpdns.listener.IReporter;
import com.jingdong.sdk.jdhttpdns.listener.IRestrictController;
import com.jingdong.sdk.jdhttpdns.listener.IStatReporter;
import com.jingdong.sdk.jdhttpdns.pojo.FailEvent;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.sdk.talos.LogX;
import com.jingdong.sdk.threadpool.ThreadManager;
import com.jingdong.tracker.EventCollector;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import okhttp3.HttpUrl;
import performance.jd.jdreportperformance.bizmonitor.BizMonitorParam;
import performance.jd.jdreportperformance.entity.StategyEntity;
import tv.danmaku.ijk.media.ext.report.ReportConstant;

/**
 * 逆向注释：`com/jingdong/common/network/JDNetworkDependencyFactory.java`
 *
 * <p>模块：网络请求层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`allSwitch`、`apmHit`、`isChain`、`isEnable`、`whitePin`、`blackList`、`whiteList`、`probeCount`、`probePeriod`、`online_key_enable`、`online_key_expires`。
 *
 * <h3>成员方法（159 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>appendRecord</code></td><td>5</td></tr>
 * <tr><td>2</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>3</td><td>private</td><td><code>getIntConfig</code></td><td>2</td></tr>
 * <tr><td>4</td><td>private</td><td><code>getResponseBody</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onFail</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>onSuccess</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>reportNetworkRecord</code></td><td>5</td></tr>
 * <tr><td>8</td><td>public</td><td><code>onTrafficRecord</code></td><td>3</td></tr>
 * <tr><td>9</td><td>private</td><td><code>getChIdByHost</code></td><td>1</td></tr>
 * <tr><td>10</td><td>private</td><td><code>getChainMonitorConfig</code></td><td>0</td></tr>
 * <tr><td>11</td><td>private</td><td><code>getFirstScreenConfig</code></td><td>0</td></tr>
 * <tr><td>12</td><td>private</td><td><code>getHost2ChIdMap</code></td><td>0</td></tr>
 * <tr><td>13</td><td>private</td><td><code>getSlowRequestProbeConfig</code></td><td>0</td></tr>
 * <tr><td>14</td><td>private</td><td><code>initConfigByStrategy</code></td><td>0</td></tr>
 * <tr><td>15</td><td>private</td><td><code>initFirstScreenTimeConfigByStrategy</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>getApmHitValue</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>isEnableChainMonitor</code></td><td>2</td></tr>
 * <tr><td>18</td><td>public</td><td><code>reportCustomData</code></td><td>5</td></tr>
 * <tr><td>19</td><td>public</td><td><code>reportDownloadPerfData</code></td><td>2</td></tr>
 * <tr><td>20</td><td>public</td><td><code>reportPerformanceData</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>reportStatisticData</code></td><td>2</td></tr>
 * <tr><td>22</td><td>public</td><td><code>createExceptionReporter</code></td><td>0</td></tr>
 * <tr><td>23</td><td>public</td><td><code>reportUploadException</code></td><td>4</td></tr>
 * <tr><td>24</td><td>public</td><td><code>reportUploadSuccessRate</code></td><td>3</td></tr>
 * <tr><td>25</td><td>public</td><td><code>getAppProxy</code></td><td>0</td></tr>
 * <tr><td>26</td><td>public</td><td><code>clearCacheFiles</code></td><td>0</td></tr>
 * <tr><td>27</td><td>public</td><td><code>exitApp</code></td><td>0</td></tr>
 * <tr><td>28</td><td>public</td><td><code>getCurrentMyActivity</code></td><td>0</td></tr>
 * <tr><td>29</td><td>public</td><td><code>getBusinessJsonCodeEventListener</code></td><td>0</td></tr>
 * <tr><td>30</td><td>public</td><td><code>onJsonCodeReceive</code></td><td>3</td></tr>
 * <tr><td>31</td><td>public</td><td><code>getConfigProvider</code></td><td>0</td></tr>
 * <tr><td>32</td><td>public</td><td><code>isEncryptRequest</code></td><td>0</td></tr>
 * <tr><td>33</td><td>public</td><td><code>getCustomUIComponentDependency</code></td><td>0</td></tr>
 * <tr><td>34</td><td>public</td><td><code>createJdDialogNewStyle</code></td><td>5</td></tr>
 * <tr><td>35</td><td>public</td><td><code>createJdDialogWithStyleTimer</code></td><td>6</td></tr>
 * <tr><td>36</td><td>public</td><td><code>createProgressBar</code></td><td>0</td></tr>
 * <tr><td>37</td><td>public</td><td><code>releaseResource</code></td><td>1</td></tr>
 * <tr><td>38</td><td>public</td><td><code>startTimeCountNew</code></td><td>1</td></tr>
 * <tr><td>39</td><td>public</td><td><code>updateCountDown</code></td><td>2</td></tr>
 * <tr><td>40</td><td>public</td><td><code>updateTick</code></td><td>2</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 119 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class JDNetworkDependencyFactory {

    /* JADX INFO: renamed from: com.jingdong.common.network.JDNetworkDependencyFactory$17, reason: invalid class name */
    class AnonymousClass17 implements ITrafficRecordListener {
        private final AtomicLong lastCaptureTime = new AtomicLong(0);

        AnonymousClass17() {
        }

        private HashMap<String, String> appendRecord(boolean flag, HttpSetting httpSetting, HttpResponse httpResponse, String text2, long value) {
            String jsonParamStr;
            HashMap<String, String> map = new HashMap<>();
            HashMap map2 = new HashMap();
            if (httpResponse.getHeader() != null) {
                map2.putAll(httpResponse.getHeader());
            }
            String functionId = httpSetting.getFunctionId();
            if (functionId == null) {
                functionId = "";
            }
            map.put(TNReplayTrackProcessor.FIELD_BIZ_KEY, functionId);
            map.put("method", httpSetting.isPost() ? "POST" : "GET");
            map.put("imgUrl", text2);
            map.put(VerifyTracker.KEY_TIMESTAMP, String.valueOf(httpSetting.startProcessTime));
            map.put(AddressConstants.KEY_MAP_PARAM_REQ_ID, HttpUtils.getHeaderFieldIgnoreCase(map2, HttpConstant.HEADER_KEY_REQUEST_ID));
            String url = httpSetting.getUrl();
            if (url == null) {
                url = "";
            }
            map.put("requestUrl", url);
            map.put("pvSid", String.valueOf(JDMaInterface.getOpen_count()));
            String currentPageSpm = JDMtaUtils.getCurrentPageSpm();
            if (currentPageSpm == null) {
                currentPageSpm = "";
            }
            map.put("spm", currentPageSpm);
            if (httpSetting.getPostRawBytes() != null) {
                jsonParamStr = new String(httpSetting.getPostRawBytes());
            } else {
                jsonParamStr = !TextUtils.isEmpty(httpResponse.getJsonParamStr()) ? httpResponse.getJsonParamStr() : httpSetting.getJsonParamsString();
            }
            if (jsonParamStr == null) {
                jsonParamStr = "";
            }
            map.put("requestBody", jsonParamStr);
            String responseBody = getResponseBody(httpSetting, httpResponse);
            if (responseBody.length() <= 512000) {
                map.put("responseBody", responseBody);
                map.put("isLimit", "0");
            } else {
                map.put("responseBody", "");
                map.put("isLimit", "1");
            }
            int statusCode = httpResponse.getStatusCode();
            map.put("isSuccess", flag ? "1" : "0");
            map.put("captureTimestamp", String.valueOf(value));
            map.put("httpCode", String.valueOf(statusCode));
            return map;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: doTrafficRecord, reason: merged with bridge method [inline-methods] */
        public void lambda$onTrafficRecord$0(final boolean flag, final HttpSetting httpSetting, final HttpResponse httpResponse) {
            int intConfig = getIntConfig("captureInterval", 500);
            if (intConfig > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long value = this.lastCaptureTime.get();
                if (jCurrentTimeMillis - value < intConfig || !this.lastCaptureTime.compareAndSet(value, jCurrentTimeMillis)) {
                    reportNetworkRecord(flag, httpSetting, httpResponse, "", 0L);
                    return;
                }
            }
            final long jCurrentTimeMillis2 = System.currentTimeMillis();
            ThreadManager.light().postDelay(new Runnable() { // from class: com.jingdong.common.network.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.field36736.lambda$doTrafficRecord$1(flag, httpSetting, httpResponse, jCurrentTimeMillis2);
                }
            }, getIntConfig("delayMs", 500));
        }

        private int getIntConfig(String text2, int index) {
            try {
                return Integer.parseInt(JDMobileConfig.getInstance().getConfig("JDHttpToolKit", "playbackCaptureEnable", text2, String.valueOf(index)));
            } catch (NumberFormatException unused) {
                return index;
            }
        }

        private String getResponseBody(HttpSetting httpSetting, HttpResponse httpResponse) {
            if (httpSetting.isUseFastJsonParser()) {
                JDJSONObject fastJsonObject = httpResponse.getFastJsonObject();
                return fastJsonObject != null ? fastJsonObject.toJSONString() : "";
            }
            JSONObjectProxy json2 = httpResponse.getJSONObject();
            return json2 != null ? json2.toString() : "";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$doTrafficRecord$1(final boolean flag, final HttpSetting httpSetting, final HttpResponse httpResponse, final long value) {
            new ScreenshotUtil().takeScreenshotAndUpload(new ScreenshotUtil.UploadCallback() { // from class: com.jingdong.common.network.JDNetworkDependencyFactory.17.1
                @Override // com.jingdong.common.utils.ScreenshotUtil.UploadCallback
                public void onFail(Throwable error2) {
                    AnonymousClass17.this.reportNetworkRecord(flag, httpSetting, httpResponse, "", 0L);
                }

                @Override // com.jingdong.common.utils.ScreenshotUtil.UploadCallback
                public void onSuccess(String text2) {
                    AnonymousClass17.this.reportNetworkRecord(flag, httpSetting, httpResponse, text2, value);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void reportNetworkRecord(boolean flag, HttpSetting httpSetting, HttpResponse httpResponse, String text2, long value) {
            if (TextUtils.isEmpty(httpSetting.getFunctionId())) {
                return;
            }
            HashMap<String, String> mapAppendRecord = appendRecord(flag, httpSetting, httpResponse, text2, value);
            BizMonitorParam bizMonitorParam = new BizMonitorParam();
            bizMonitorParam.bizId = "1003";
            bizMonitorParam.eventName = "jd_net_recoder";
            PerformanceReporter.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, mapAppendRecord);
        }

        @Override // com.jingdong.jdsdk.network.dependency.ITrafficRecordListener
        public void onTrafficRecord(final boolean flag, final HttpSetting httpSetting, final HttpResponse httpResponse) {
            if (httpSetting == null || httpResponse == null || TextUtils.equals("0", JDMobileConfig.getInstance().getConfig("jdma", "playbackCaptureEnable", "enable", "0")) || TextUtils.equals("0", JDMobileConfig.getInstance().getConfig("JDHttpToolKit", "playbackCaptureEnable", "enable", "0"))) {
                return;
            }
            ThreadManager.light().post(new Runnable() { // from class: com.jingdong.common.network.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.field36741.lambda$onTrafficRecord$0(flag, httpSetting, httpResponse);
                }
            });
        }
    }

    public static class NetPerformanceReporterImpl implements IPerformanceReporter {
        private static final String chId_fs = "3";
        private static final String chId_pp = "1";
        private static final String typeId = "18";
        private ChainMonitorConfig chainMonitorConfig;
        private ChainMonitorConfig firstScreenConfig;
        private volatile SlowRequestProbeConfig slowRequestProbeConfig;
        private final Map<String, String> host2ChIdMap = new HashMap();
        private final Object chainMonitorLock = new Object();
        private final Object firstScreenMonitorLock = new Object();
        private final Object requestProbeLock = new Object();
        private final Queue<Long> slowReqTimestamps = new LinkedList();
        private long lastNetProbeTime = -1;

        public static class ChainMonitorConfig {
            public boolean allSwitch;
            public String apmHit;
            public boolean isChain;
            public boolean isEnable;
            public String whitePin;
            public Set<String> blackList = new HashSet();
            public Set<String> whiteList = new HashSet();
        }

        public static class SlowRequestProbeConfig {
            public boolean isEnable;
            public int probeCount;
            public int probePeriod;
        }

        private String getChIdByHost(NetPerformanceReporter.Entity entity) {
            return (entity == null || !(entity.isFirstScreen || TextUtils.equals(entity.host, "api-ai.jd.com"))) ? getHost2ChIdMap().get(entity.host) : "3";
        }

        private ChainMonitorConfig getChainMonitorConfig() {
            ChainMonitorConfig chainMonitorConfig;
            synchronized (this.chainMonitorLock) {
                try {
                    if (this.chainMonitorConfig == null) {
                        this.chainMonitorConfig = initConfigByStrategy();
                    }
                    chainMonitorConfig = this.chainMonitorConfig;
                } catch (Throwable error2) {
                    throw error2;
                }
            }
            return chainMonitorConfig;
        }

        private ChainMonitorConfig getFirstScreenConfig() {
            ChainMonitorConfig chainMonitorConfig;
            synchronized (this.firstScreenMonitorLock) {
                try {
                    if (this.firstScreenConfig == null) {
                        this.firstScreenConfig = initFirstScreenTimeConfigByStrategy();
                    }
                    chainMonitorConfig = this.firstScreenConfig;
                } catch (Throwable error2) {
                    throw error2;
                }
            }
            return chainMonitorConfig;
        }

        private Map<String, String> getHost2ChIdMap() {
            if (this.host2ChIdMap.isEmpty()) {
                synchronized (this.host2ChIdMap) {
                    try {
                        if (this.host2ChIdMap.isEmpty()) {
                            this.host2ChIdMap.put(InternalConfiguration.UNIFORM_HOST, "1");
                            Map<String, String> configs = JDMobileConfig.getInstance().getConfigs("JdCronet", "perfReportConfig");
                            if (configs != null) {
                                this.host2ChIdMap.putAll(configs);
                            }
                        }
                    } catch (Throwable error2) {
                        throw error2;
                    }
                }
            }
            return this.host2ChIdMap;
        }

        private SlowRequestProbeConfig getSlowRequestProbeConfig() {
            if (this.slowRequestProbeConfig == null) {
                synchronized (this.requestProbeLock) {
                    try {
                        if (this.slowRequestProbeConfig == null) {
                            boolean zEquals = TextUtils.equals(JDMobileConfig.getInstance().getConfig("JDHttpToolKit", "network", "enableSlowReqProbe", "0"), "1");
                            int index = Integer.parseInt(JDMobileConfig.getInstance().getConfig("JDHttpToolKit", "network", "slowReqProbeCnt", "5"));
                            int index12 = Integer.parseInt(JDMobileConfig.getInstance().getConfig("JDHttpToolKit", "network", "slowReqProbePeriod", "60000"));
                            SlowRequestProbeConfig slowRequestProbeConfig = new SlowRequestProbeConfig();
                            slowRequestProbeConfig.isEnable = zEquals;
                            slowRequestProbeConfig.probeCount = index;
                            slowRequestProbeConfig.probePeriod = index12;
                            this.slowRequestProbeConfig = slowRequestProbeConfig;
                        }
                    } catch (Throwable error2) {
                        throw error2;
                    }
                }
            }
            return this.slowRequestProbeConfig;
        }

        private ChainMonitorConfig initConfigByStrategy() {
            ChainMonitorConfig chainMonitorConfig = new ChainMonitorConfig();
            StategyEntity stategyEntitiy = PerformanceReporter.getStategyEntitiy(JdSdk.getInstance().getApplicationContext(), "18", "1");
            boolean flag = stategyEntitiy != null && TextUtils.equals("1", stategyEntitiy.ret);
            chainMonitorConfig.isEnable = flag;
            if (flag && !TextUtils.isEmpty(stategyEntitiy.param)) {
                JDJSONObject object = JDJSON.parseObject(stategyEntitiy.param);
                chainMonitorConfig.isChain = TextUtils.equals(object.optString("isChain"), "1");
                chainMonitorConfig.allSwitch = TextUtils.equals(object.optString("allSwitch"), "1");
                JDJSONArray jDJSONArrayOptJSONArray = object.optJSONArray("functionId_bl");
                if (jDJSONArrayOptJSONArray != null && !jDJSONArrayOptJSONArray.isEmpty()) {
                    for (int index = 0; index < jDJSONArrayOptJSONArray.size(); index++) {
                        chainMonitorConfig.blackList.add(jDJSONArrayOptJSONArray.getString(index));
                    }
                }
                JDJSONArray jDJSONArrayOptJSONArray2 = object.optJSONArray("functionId_wl");
                if (jDJSONArrayOptJSONArray2 != null && !jDJSONArrayOptJSONArray2.isEmpty()) {
                    for (int index12 = 0; index12 < jDJSONArrayOptJSONArray2.size(); index12++) {
                        chainMonitorConfig.whiteList.add(jDJSONArrayOptJSONArray2.getString(index12));
                    }
                }
                chainMonitorConfig.apmHit = object.optString("apmHit");
                chainMonitorConfig.whitePin = object.optString("whitePin");
            }
            return chainMonitorConfig;
        }

        private ChainMonitorConfig initFirstScreenTimeConfigByStrategy() {
            JDJSONObject jDJSONObjectOptJSONObject;
            ChainMonitorConfig chainMonitorConfig = new ChainMonitorConfig();
            StategyEntity stategyEntitiy = PerformanceReporter.getStategyEntitiy(JdSdk.getInstance().getApplicationContext(), "11", "1");
            boolean flag = stategyEntitiy != null && TextUtils.equals("1", stategyEntitiy.ret);
            chainMonitorConfig.isEnable = flag;
            if (flag && !TextUtils.isEmpty(stategyEntitiy.param) && (jDJSONObjectOptJSONObject = JDJSON.parseObject(stategyEntitiy.param).optJSONObject("firstScreenTime")) != null) {
                chainMonitorConfig.apmHit = jDJSONObjectOptJSONObject.optString("apmHit");
                chainMonitorConfig.whitePin = jDJSONObjectOptJSONObject.optString("whitePin");
            }
            return chainMonitorConfig;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$reportPerformanceData$0(NetPerformanceReporter.Entity entity) {
            try {
                SlowRequestProbeConfig slowRequestProbeConfig = getSlowRequestProbeConfig();
                if (slowRequestProbeConfig.isEnable) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (!TextUtils.isEmpty(entity.errMsg) || entity.isSlowRequest()) {
                        synchronized (this.slowReqTimestamps) {
                            while (!this.slowReqTimestamps.isEmpty() && jCurrentTimeMillis - this.slowReqTimestamps.peek().longValue() > slowRequestProbeConfig.probePeriod) {
                                try {
                                    this.slowReqTimestamps.poll();
                                } catch (Throwable error2) {
                                    throw error2;
                                }
                            }
                            this.slowReqTimestamps.offer(Long.valueOf(jCurrentTimeMillis));
                            if (this.slowReqTimestamps.size() >= slowRequestProbeConfig.probeCount && jCurrentTimeMillis - this.lastNetProbeTime >= slowRequestProbeConfig.probePeriod) {
                                this.lastNetProbeTime = jCurrentTimeMillis;
                                this.slowReqTimestamps.clear();
                                if (OKLog.D) {
                                    OKLog.d("reportPerformanceData", "弱网以及故障达到门限，开启网络探测");
                                }
                                JdDTSdk.doActiveTestImmediately();
                            }
                        }
                    }
                }
            } catch (Throwable error3) {
                if (OKLog.D) {
                    OKLog.e("reportPerformanceData", "触发网络诊断条件判断: " + error3);
                }
            }
            try {
                if (entity.timing != null && entity.isSlowRequest()) {
                    HashMap map = new HashMap();
                    String timingStr = entity.getTimingStr();
                    String text2 = entity.bizKey;
                    if (!TextUtils.isEmpty(timingStr)) {
                        map.put("timing", timingStr);
                    }
                    map.put("host", entity.host);
                    if (!TextUtils.isEmpty(text2)) {
                        map.put(TNReplayTrackProcessor.FIELD_BIZ_KEY, text2);
                    }
                    map.put(OpenAppMonitorKeys.REPORT_PROTOCOL, entity.protocol);
                    map.put("isSuccess", entity.isSuccess);
                    map.put("errCode", entity.errCode);
                    map.put("errMsg", entity.errMsg);
                    map.put(ReportConstant.FirstFrame.TOTAL, String.valueOf(entity.timing.total));
                    map.put("dnsLookTime", String.valueOf(entity.timing.dnsLookTime));
                    map.put("connectTime", String.valueOf(entity.timing.connectTime));
                    map.put("sslHandshake", String.valueOf(entity.timing.sslHandshake));
                    map.put("firstPackageTime", String.valueOf(entity.timing.firstPackageTime));
                    map.put("requestBodyTime", String.valueOf(entity.timing.requestBodyTime));
                    String text22 = entity.requestId;
                    if (!TextUtils.isEmpty(text22)) {
                        map.put(AddressConstants.KEY_MAP_PARAM_REQ_ID, text22);
                    }
                    String text3 = entity.traceHit;
                    if (text3 == null) {
                        text3 = "";
                    }
                    map.put("traceHit", text3);
                    String text4 = entity.traceId;
                    if (text4 == null) {
                        text4 = "";
                    }
                    map.put("traceId", text4);
                    map.put(HttpConstant.HEADER_KEY_X_ARCH_VERSION, TextUtils.isEmpty(entity.xArchVersion) ? "" : entity.xArchVersion);
                    map.put("nqe", String.valueOf(entity.nqe));
                    BizMonitorParam bizMonitorParam = new BizMonitorParam();
                    bizMonitorParam.bizId = "344";
                    bizMonitorParam.eventName = "JDNetworkSlowRequest";
                    PerformanceReporter.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, (HashMap<String, String>) map);
                }
            } catch (Throwable error4) {
                if (OKLog.D) {
                    OKLog.e("reportPerformanceData", "慢请求上报异常: " + error4);
                }
            }
            try {
                String chIdByHost = getChIdByHost(entity);
                if (!TextUtils.isEmpty(chIdByHost) && PerformanceReporter.getIsNeedReport(JdSdk.getInstance().getApplicationContext(), "18", chIdByHost)) {
                    String timingStr2 = entity.getTimingStr();
                    String text5 = entity.requestId;
                    String text6 = entity.bizKey;
                    HashMap map2 = new HashMap();
                    map2.put(ReportConstant.CommonInfo.TYPE_ID, "18");
                    map2.put(ReportConstant.CommonInfo.CH_ID, chIdByHost);
                    map2.put("occurTime", new DecimalFormat("0.000000").format(System.currentTimeMillis() / 1000));
                    if (!TextUtils.isEmpty(timingStr2)) {
                        map2.put("timing", timingStr2);
                    }
                    if (!TextUtils.isEmpty(text5)) {
                        map2.put(AddressConstants.KEY_MAP_PARAM_REQ_ID, text5);
                    }
                    map2.put("host", entity.host);
                    if (!TextUtils.isEmpty(text6)) {
                        map2.put(TNReplayTrackProcessor.FIELD_BIZ_KEY, text6);
                    }
                    map2.put(OpenAppMonitorKeys.REPORT_PROTOCOL, entity.protocol);
                    map2.put("isSuccess", entity.isSuccess);
                    map2.put("nqe", entity.nqe);
                    map2.put("errCode", entity.errCode);
                    map2.put("errMsg", entity.errMsg);
                    String text7 = entity.traceHit;
                    if (text7 == null) {
                        text7 = "";
                    }
                    map2.put("traceHit", text7);
                    String text8 = entity.traceId;
                    if (text8 == null) {
                        text8 = "";
                    }
                    map2.put("traceId", text8);
                    map2.put(HttpConstant.HEADER_KEY_X_ARCH_VERSION, TextUtils.isEmpty(entity.xArchVersion) ? "" : entity.xArchVersion);
                    if (entity.isFirstScreen && TextUtils.equals(getApmHitValue(), "0")) {
                        return;
                    }
                    PerformanceReporter.reportData((HashMap<String, String>) map2);
                }
            } catch (Throwable error5) {
                if (OKLog.D) {
                    OKLog.e("reportPerformanceData", "烛龙性能埋点上报异常: " + error5);
                }
            }
        }

        @Override // com.jingdong.jdsdk.network.dependency.IPerformanceReporter
        public String getApmHitValue() {
            ChainMonitorConfig firstScreenConfig = getFirstScreenConfig();
            if (TextUtils.equals(firstScreenConfig.whitePin, "1")) {
                return "2";
            }
            return TextUtils.equals(firstScreenConfig.apmHit, "1") ? "1" : "0";
        }

        @Override // com.jingdong.jdsdk.network.dependency.IPerformanceReporter
        public boolean isEnableChainMonitor(String text2, String text22) {
            try {
                if (TextUtils.equals(JDMobileConfig.getInstance().getConfig("JDHttpToolKit", "network", "enable_all_link_monitor", "0"), "0") || TextUtils.isEmpty(text22) || TextUtils.isEmpty(text2) || (!TextUtils.equals(text2, InternalConfiguration.UNIFORM_HOST) && !TextUtils.equals(text2, "api.m.jd.care") && !TextUtils.equals(text2, "beta-api.m.jd.com"))) {
                    return false;
                }
                ChainMonitorConfig chainMonitorConfig = getChainMonitorConfig();
                if (!chainMonitorConfig.isEnable || !chainMonitorConfig.isChain || chainMonitorConfig.blackList.contains(text22)) {
                    return false;
                }
                if (chainMonitorConfig.allSwitch || chainMonitorConfig.whiteList.contains(text22)) {
                    return true;
                }
            } catch (Throwable unused) {
            }
            return false;
        }

        @Override // com.jingdong.jdsdk.network.dependency.IPerformanceReporter
        public void reportCustomData(String text2, String text22, String text3, HashMap<String, String> map) {
            try {
                BizMonitorParam bizMonitorParam = new BizMonitorParam();
                bizMonitorParam.bizId = text2;
                bizMonitorParam.eventName = text22;
                bizMonitorParam.page = text3;
                if (OKLog.D) {
                    OKLog.d("reportPerformanceData", text2 + " " + text22 + " " + text3);
                    OKLog.d("reportPerformanceData", map);
                }
                PerformanceReporter.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, map);
            } catch (Throwable unused) {
            }
        }

        @Override // com.jingdong.jdsdk.network.dependency.IPerformanceReporter
        public void reportDownloadPerfData(Map<String, String> map) {
            try {
                BizMonitorParam bizMonitorParam = new BizMonitorParam();
                bizMonitorParam.bizId = JDElderModeDataHelper.SOURCE_CODE_LOGIN;
                bizMonitorParam.eventName = "JDownloaderPerf";
                PerformanceReporter.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, (HashMap<String, String>) map);
            } catch (Throwable unused) {
            }
        }

        @Override // com.jingdong.jdsdk.network.dependency.IPerformanceReporter
        public void reportPerformanceData(final NetPerformanceReporter.Entity entity) {
            if (entity == null || TextUtils.isEmpty(entity.host)) {
                return;
            }
            ThreadManager.light().post(new Runnable() { // from class: com.jingdong.common.network.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.field36745.lambda$reportPerformanceData$0(entity);
                }
            });
        }

        @Override // com.jingdong.jdsdk.network.dependency.IPerformanceReporter
        public void reportStatisticData(Map<String, String> map) {
            try {
                BizMonitorParam bizMonitorParam = new BizMonitorParam();
                bizMonitorParam.bizId = "345";
                bizMonitorParam.eventName = "networkStatistic";
                PerformanceReporter.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, (HashMap<String, String>) map);
            } catch (Throwable unused) {
            }
        }
    }

    public static SimpleFileUploader.IExceptionReporter createExceptionReporter() {
        return new SimpleFileUploader.IExceptionReporter() { // from class: com.jingdong.common.network.JDNetworkDependencyFactory.26
            @Override // com.jingdong.jdsdk.network.toolbox.SimpleFileUploader.IExceptionReporter
            public void reportUploadException(String text2, int index, int index12, Exception exc) {
                ExceptionReporter.reportUploadFileException(text2, index, exc != null ? exc.getMessage() : "unknown");
            }

            @Override // com.jingdong.jdsdk.network.toolbox.SimpleFileUploader.IExceptionReporter
            public void reportUploadSuccessRate(String text2, int index, boolean flag) {
                ExceptionReporter.reportUploadSuccessRate(text2, index, flag);
            }
        };
    }

    public static IAppProxy getAppProxy() {
        return new IAppProxy() { // from class: com.jingdong.common.network.JDNetworkDependencyFactory.11
            @Override // com.jingdong.jdsdk.network.dependency.IAppProxy
            public void clearCacheFiles() {
                CacheFileTable.clearCacheFiles();
            }

            @Override // com.jingdong.jdsdk.network.dependency.IAppProxy
            public void exitApp() {
                BaseFrameUtil.exitAll();
            }

            @Override // com.jingdong.jdsdk.network.dependency.IAppProxy
            public Activity getCurrentMyActivity() {
                return ActivityManagerUtil.getScreenManager().currentActivity();
            }
        };
    }

    public static IBusinessJsonCodeEventListener getBusinessJsonCodeEventListener() {
        return new IBusinessJsonCodeEventListener() { // from class: com.jingdong.common.network.JDNetworkDependencyFactory.23
            @Override // com.jingdong.jdsdk.network.dependency.IBusinessJsonCodeEventListener
            public void onJsonCodeReceive(String text2, HttpSetting httpSetting, HttpResponse httpResponse) {
                Map<String, String> header;
                if (httpSetting == null || httpResponse == null) {
                    return;
                }
                try {
                    String functionId = httpSetting.getFunctionId();
                    if (!TextUtils.isEmpty(functionId) && !TextUtils.isEmpty(text2)) {
                        String config = JDMobileConfig.getInstance().getConfig("JDHttpToolKit", "jsonCode", "functionId_wl", TNConstants.EMPTY_JSON_ARRAY_STR);
                        String config2 = JDMobileConfig.getInstance().getConfig("JDHttpToolKit", "jsonCode", "jsonCode_wl", TNConstants.EMPTY_JSON_ARRAY_STR);
                        List array = JDJSON.parseArray(config, String.class);
                        List array2 = JDJSON.parseArray(config2, String.class);
                        if (array == null || array.isEmpty() || array2 == null || array2.isEmpty() || (header = httpResponse.getHeader()) == null || header.isEmpty() || !array.contains(functionId) || !array2.contains(text2)) {
                            return;
                        }
                        String headerFieldIgnoreCase = HttpUtils.getHeaderFieldIgnoreCase(header, HttpConstant.HEADER_KEY_REQUEST_ID);
                        if (OKLog.D) {
                            OKLog.d("onJsonCodeReceive", "命中拦截 code: " + text2 + ", functionId: " + functionId + ", requestId: " + headerFieldIgnoreCase);
                        }
                        if (TextUtils.isEmpty(headerFieldIgnoreCase)) {
                            return;
                        }
                        String jsonParamsString = httpSetting.getJsonParamsString();
                        String string = httpResponse.getString();
                        if (OKLog.D) {
                            OKLog.d("onJsonCodeReceive", "触发埋点上报 bodyParam: " + jsonParamsString + "\n functionId:  " + functionId + "\n requestId:   " + headerFieldIgnoreCase + "\n responseStr:  " + string);
                        }
                        JDJSONObject jDJSONObject = new JDJSONObject();
                        jDJSONObject.put(AddressConstants.KEY_MAP_PARAM_REQ_ID, (Object) headerFieldIgnoreCase);
                        jDJSONObject.put("functionId", (Object) functionId);
                        jDJSONObject.put("responseStr", (Object) string);
                        if (TextUtils.isEmpty(jsonParamsString)) {
                            jsonParamsString = "";
                        }
                        jDJSONObject.put("bodyParam", (Object) jsonParamsString);
                        jDJSONObject.put("code", (Object) text2);
                        JDMtaUtils.sendExposureDataWithExt(JdSdk.getInstance().getApplicationContext(), "network_component_error_code_expo", "", "", "", "", jDJSONObject.toString(), null);
                    }
                } catch (Throwable error2) {
                    error2.printStackTrace();
                }
            }
        };
    }

    public static IConfigProvider getConfigProvider() {
        return new IConfigProvider() { // from class: com.jingdong.common.network.JDNetworkDependencyFactory.25
            @Override // com.jingdong.sdk.jdhttpdns.listener.IConfigProvider
            public boolean isEncryptRequest() {
                return TextUtils.equals(JDMobileConfig.getInstance().getConfig("JDHttpToolKit", "httpdns", RuntimeConfigHelper.ENCRYPT_TRANSMISSION, "1"), "1");
            }
        };
    }

    public static ICustomUIComponent getCustomUIComponentDependency() {
        return new ICustomUIComponent() { // from class: com.jingdong.common.network.JDNetworkDependencyFactory.10
            @Override // com.jingdong.jdsdk.network.dependency.ICustomUIComponent
            public Dialog createJdDialogNewStyle(Context context, JDGetWayQueueTools.JdDialogParam jdDialogParam, View.OnClickListener onClickListener, View.OnClickListener onClickListener2, DialogInterface.OnCancelListener onCancelListener) {
                JdDialogParam jdDialogParam2 = new JdDialogParam();
                jdDialogParam2.message = jdDialogParam.message;
                jdDialogParam2.countDownTime = jdDialogParam.countDownTime;
                JDGetWayQueueTools.JdDialogParam.ButtonParam buttonParam = jdDialogParam.left;
                jdDialogParam2.left = new JdDialogParam.ButtonParam(buttonParam.title, buttonParam.jumpUrl);
                JDGetWayQueueTools.JdDialogParam.ButtonParam buttonParam2 = jdDialogParam.right;
                jdDialogParam2.right = new JdDialogParam.ButtonParam(buttonParam2.title, buttonParam2.jumpUrl);
                JDDialog jDDialogCreateJdDialog601 = JDDialogFactory.getInstance().createJdDialog601(context, jdDialogParam2);
                jDDialogCreateJdDialog601.setCanceledOnTouchOutside(false);
                jDDialogCreateJdDialog601.setOnLeftButtonClickListener(onClickListener);
                jDDialogCreateJdDialog601.setOnRightButtonClickListener(onClickListener2);
                jDDialogCreateJdDialog601.setOnCancelListener(onCancelListener);
                return jDDialogCreateJdDialog601;
            }

            @Override // com.jingdong.jdsdk.network.dependency.ICustomUIComponent
            public Dialog createJdDialogWithStyleTimer(Context context, String text2, String text22, int index, View.OnClickListener onClickListener, DialogInterface.OnCancelListener onCancelListener) {
                JDDialog jDDialogCreateJdDialogWithStyleTimer = JDDialogFactory.getInstance().createJdDialogWithStyleTimer(context, text2, text22, index);
                jDDialogCreateJdDialogWithStyleTimer.setCanceledOnTouchOutside(false);
                jDDialogCreateJdDialogWithStyleTimer.setOnLeftButtonClickListener(onClickListener);
                jDDialogCreateJdDialogWithStyleTimer.setOnCancelListener(onCancelListener);
                return jDDialogCreateJdDialogWithStyleTimer;
            }

            @Override // com.jingdong.jdsdk.network.dependency.ICustomUIComponent
            public View createProgressBar() {
                return BaseApplication.getLottieLoadingView();
            }

            @Override // com.jingdong.jdsdk.network.dependency.ICustomUIComponent
            public void releaseResource(View view) {
                LottieLoadingView.freeLottieMemory(view);
            }

            @Override // com.jingdong.jdsdk.network.dependency.ICustomUIComponent
            public void startTimeCountNew(Dialog dialog) {
                if (dialog == null || !(dialog instanceof JDDialog)) {
                    return;
                }
                ((JDDialog) dialog).startTimeCountNew();
            }

            @Override // com.jingdong.jdsdk.network.dependency.ICustomUIComponent
            public void updateCountDown(Dialog dialog, int index) {
                if (dialog instanceof JDDialog) {
                    ((JDDialog) dialog).setCountdown(index);
                }
            }

            @Override // com.jingdong.jdsdk.network.dependency.ICustomUIComponent
            public void updateTick(Dialog dialog, long value) {
                if (dialog instanceof JDDialog) {
                    ((JDDialog) dialog).updateTick(value);
                }
            }

            @Override // com.jingdong.jdsdk.network.dependency.ICustomUIComponent
            public Dialog createJdDialogWithStyleTimer(Context context, String text2, String text22, String text3, int index, String text4, View.OnClickListener onClickListener, View.OnClickListener onClickListener2, DialogInterface.OnCancelListener onCancelListener) {
                JDDialog jDDialogCreateJdDialogWithStyleTimer = JDDialogFactory.getInstance().createJdDialogWithStyleTimer(context, text2, text22, text3, index, text4);
                jDDialogCreateJdDialogWithStyleTimer.setCanceledOnTouchOutside(false);
                jDDialogCreateJdDialogWithStyleTimer.setOnLeftButtonClickListener(onClickListener);
                jDDialogCreateJdDialogWithStyleTimer.setOnRightButtonClickListener(onClickListener2);
                jDDialogCreateJdDialogWithStyleTimer.setOnCancelListener(onCancelListener);
                return jDDialogCreateJdDialogWithStyleTimer;
            }
        };
    }

    public static IDownloadDomainsResolver getDownloadDomainResolver() {
        return new IDownloadDomainsResolver() { // from class: com.jingdong.common.network.JDNetworkDependencyFactory.22
            @Override // com.jingdong.jdsdk.network.dependency.IDownloadDomainsResolver
            public String getConfig() {
                return JDMobileConfig.getInstance().getConfig("JDHttpToolKit", "equivalentDomainConfig", "domains", "");
            }
        };
    }

    public static IExceptionReportHandler getExceptionReportDelegate() {
        return new IExceptionReportHandler() { // from class: com.jingdong.common.network.JDNetworkDependencyFactory.6
            @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
            public void reportAEWEvent(String text2, String text22) {
                ExceptionReporter.reportAEWData(text2, text22);
            }

            @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
            public void reportDownloadDowngradeData(String text2, String text22, String text3, boolean flag, int index, String text4) {
                ExceptionReporter.reportCDNDowngradeData(text2, text22, text3, flag, index, text4, "app_download", "原生下载");
            }

            @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
            public void reportDuplicatePicException(String text2) {
                ExceptionReporter.reportDuplicatePicException(text2);
            }

            @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
            public void reportHttp2PingTimeoutException(String text2, String text22) {
                ExceptionReporter.reportHttp2PingTimeoutException(text2, text22);
            }

            @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
            public void reportHttpBusinessException(HttpSetting httpSetting, HttpResponse httpResponse) {
                new ExceptionReporter(httpSetting).reportHttpBusinessException(httpResponse);
            }

            @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
            public void reportHttpException(String text2, HttpSetting httpSetting, HttpError httpError, String text22) {
                ExceptionReporter.reportHttpException(text2, httpSetting, httpError, text22);
            }

            @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
            public void reportHttpsErrorToServer(String text2, HttpSetting httpSetting, Throwable error2) {
                ExceptionReporter.reportHttpsErrorToServer(text2, httpSetting, error2);
            }

            @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
            public void reportNetException(HashMap<String, String> map) {
                if (map == null || map.isEmpty()) {
                    return;
                }
                try {
                    BizMonitorParam bizMonitorParam = new BizMonitorParam();
                    bizMonitorParam.bizId = "352";
                    bizMonitorParam.eventName = "network_exception_report";
                    PerformanceReporter.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, map);
                } catch (Throwable error2) {
                    if (OKLog.E) {
                        OKLog.e("reportNetException", error2);
                    }
                }
            }

            @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
            public void reportSSEException(HashMap<String, String> map) {
                if (map == null || map.isEmpty()) {
                    return;
                }
                try {
                    BizMonitorParam bizMonitorParam = new BizMonitorParam();
                    bizMonitorParam.bizId = "1019";
                    bizMonitorParam.eventName = "jd_net_sse_exception_code";
                    PerformanceReporter.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, map);
                } catch (Throwable error2) {
                    if (OKLog.E) {
                        OKLog.e("reportSSEException", error2);
                    }
                }
            }

            @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
            public void sendMtaCommonData(Context context, String text2, String text22, String text3, Object obj, String text4, String text5, String text6, String text7) {
                JDMtaUtils.sendCommonData(context, text2, text22, text3, obj, text4, text5, text6, text7);
            }

            @Override // com.jingdong.jdsdk.network.dependency.IExceptionReportHandler
            public void sendPropertyData(Context context, String text2, String text22, String text3, String text4) {
                JDMtaUtils.sendPropertyData(context, text2, text22, text3, text4);
            }
        };
    }

    public static IExternalDebugConfig getExternalDebugConfigImpl() {
        return new IExternalDebugConfig() { // from class: com.jingdong.common.network.JDNetworkDependencyFactory.9
            @Override // com.jingdong.jdsdk.network.dependency.IExternalDebugConfig
            public boolean addFeaturePlayback(HttpSetting httpSetting) {
                if (!TextUtils.equals(JDMobileConfig.getInstance().getConfig("JDHttpToolKit", "mockTool", "enablePlayback", "0"), "1")) {
                    if (OKLog.D) {
                        OKLog.d("Playback", "功能开关未开启");
                    }
                    return false;
                }
                try {
                    PlaybackBean globalInstance = PlaybackBean.getGlobalInstance();
                    if (globalInstance == null || !TextUtils.equals(globalInstance.getNeedMock(), "1") || globalInstance.getFunctionIds() == null || !globalInstance.getFunctionIds().contains(httpSetting.getFunctionId()) || TextUtils.isEmpty(globalInstance.getMockDomain())) {
                        return false;
                    }
                    if (globalInstance.getExtParam() != null && !globalInstance.getExtParam().isEmpty()) {
                        httpSetting.putCustomMapParams(globalInstance.getExtParam());
                    }
                    if (!TextUtils.isEmpty(globalInstance.getCyberSession())) {
                        if (httpSetting.getHeaderMap() == null || httpSetting.getHeaderMap().isEmpty()) {
                            HashMap map = new HashMap();
                            map.put("cyber_session", globalInstance.getCyberSession());
                            httpSetting.setHeaderMap(map);
                        } else {
                            httpSetting.getHeaderMap().put("cyber_session", globalInstance.getCyberSession());
                        }
                    }
                    if (globalInstance.getExtHeader() != null && !globalInstance.getExtHeader().isEmpty()) {
                        if (httpSetting.getHeaderMap() == null || httpSetting.getHeaderMap().isEmpty()) {
                            httpSetting.setHeaderMap(new HashMap<>(globalInstance.getExtHeader()));
                        } else {
                            httpSetting.getHeaderMap().putAll(globalInstance.getExtHeader());
                        }
                    }
                    HttpUrl httpUrl = HttpUrl.get(globalInstance.getMockDomain());
                    httpSetting.setUrl(HttpUrl.get(httpSetting.getUrl()).newBuilder().scheme(httpUrl.scheme()).host(httpUrl.host()).build().toString());
                    return true;
                } catch (Throwable error2) {
                    if (OKLog.D) {
                        OKLog.e("Playback", "mock环节出现故障: " + error2);
                    }
                }
                return false;
            }

            @Override // com.jingdong.jdsdk.network.dependency.IExternalDebugConfig
            public void addMockerIdName(HttpSetting httpSetting) {
                String strReplaceFirst;
                if (OKLog.D) {
                    try {
                        URL mockerUrl = MockerUtils.getInstance().getMockerUrl(new URL(httpSetting.getUrl()));
                        if (mockerUrl != null) {
                            strReplaceFirst = mockerUrl.toString();
                        } else {
                            if (!httpSetting.getHost().equals(Configuration.UNIFORM_HOST_TEST)) {
                                return;
                            }
                            URL url = new URL(httpSetting.getUrl());
                            if ("https".equals(url.getProtocol())) {
                                httpSetting.setUrl(url.toString().replaceFirst("(?i)https", "http"));
                            }
                            String url2 = httpSetting.getUrl();
                            String string = SharedPreferencesUtil.getSharedPreferences().getString("host_mocker_id_name", "");
                            List array = JDJSON.parseArray(SharedPreferencesUtil.getSharedPreferences().getString("host_mocker_functionId_name", ""), String.class);
                            if (array == null || array.size() <= 0 || httpSetting.getFunctionId() == null || !array.contains(httpSetting.getFunctionId())) {
                                strReplaceFirst = url2.replaceFirst("(?i)android.m.jd.care/service", HostConfig.getInstance().getServiceTestModel().getReleaseHost());
                            } else {
                                strReplaceFirst = url2 + "&mockerUserId=" + string;
                            }
                        }
                        httpSetting.setUrl(strReplaceFirst);
                    } catch (MalformedURLException unused) {
                    }
                }
            }

            @Override // com.jingdong.jdsdk.network.dependency.IExternalDebugConfig
            public boolean isForceHttpDownGrade() {
                SharedPreferences sharedPreferences;
                if (Configuration.isBeta() && (sharedPreferences = SharedPreferencesUtil.getSharedPreferences()) != null) {
                    return sharedPreferences.getBoolean(PersonalConstants.SP_NETWORK_SWITCH_DEVELOP, false);
                }
                return false;
            }
        };
    }

    public static IGatewayRespHeaderListener getGatewayRespHeaderListenerImpl() {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        return new IGatewayRespHeaderListener() { // from class: com.jingdong.common.network.JDNetworkDependencyFactory.18
            @Override // com.jingdong.jdsdk.network.dependency.IGatewayRespHeaderListener
            public void onRespHeaderReceived(String text2, Map<String, String> map, String text22, String text3) {
                if (map != null) {
                    if (System.currentTimeMillis() - jCurrentTimeMillis > 10000) {
                        SwitchFetcher.getFetcher().transDataFromGateWay(new HashMap(map));
                    }
                    XTimeUtils.updateLocalTimeDiff(map);
                    JDMtaUtils.putRequestId(text2, HttpUtils.getHeaderFieldIgnoreCase(map, HttpConstant.HEADER_KEY_REQUEST_ID));
                    if ("1".equals(JDMobileConfig.getInstance().getConfig("jdma", "netListenEnable", "enable")) && !TextUtils.isEmpty(text2) && floatValue.arrayListField2.contains(text2)) {
                        floatValue.a(text2, text22, text3);
                    }
                    LoginUserBase.logoutOnXApiWiMessage(map, text3);
                    JDGlobalHeadersMemCache.getInstance().handleApiLcsHeader(map);
                    if (map.isEmpty()) {
                        return;
                    }
                    JDRiskHandleManager.getInstance().setResponseHeaders(new HashMap(map));
                }
            }
        };
    }

    public static IGuardVerifyPlugin getGuardVerifyPlugin() {
        return new cy.a(new cy.a.b() { // from class: com.jingdong.common.network.JDNetworkDependencyFactory.21
            public static final String online_key_enable = "enable";
            public static final String online_key_expires = "expires_time";

            @Override // cy.a.b
            public String getEid() {
                return DeviceFinger.getFinger(JdSdk.getInstance().getApplicationContext());
            }

            @Override // cy.a.b
            public long getExpiresTime() {
                try {
                    return Long.parseLong(JDMobileConfig.getInstance().getConfig("JDHttpToolKit", "guardVerify", "expires_time", "0"));
                } catch (Throwable unused) {
                    return 0L;
                }
            }

            @Override // cy.a.b
            public String getUUID() {
                return StatisticsReportUtil.readDeviceUUID();
            }

            @Override // cy.a.b
            public String getUserName() {
                return UserUtil.getWJLoginHelper().getPin();
            }

            @Override // cy.a.b
            public VerifyPrivacyInfoProxy getVerifyPrivacyInfoProxy() {
                return new VerifyPrivacyInfoProxy() { // from class: com.jingdong.common.network.JDNetworkDependencyFactory.21.1
                    @Override // com.jd.verify.VerifyPrivacyInfoProxy
                    public String getPrivacyAndroidId() {
                        return BaseInfo.getAndroidId();
                    }

                    @Override // com.jd.verify.VerifyPrivacyInfoProxy
                    public String getPrivacyDeviceBrand() {
                        return BaseInfo.getDeviceBrand();
                    }

                    @Override // com.jd.verify.VerifyPrivacyInfoProxy
                    public String getPrivacyDeviceModel() {
                        return BaseInfo.getDeviceModel();
                    }

                    @Override // com.jd.verify.VerifyPrivacyInfoProxy
                    public String getPrivacyLatitude() {
                        try {
                            return LoginLocationUtil.getCacheLocation().getLat() + "";
                        } catch (Exception error11) {
                            error11.printStackTrace();
                            return "";
                        }
                    }

                    @Override // com.jd.verify.VerifyPrivacyInfoProxy
                    public String getPrivacyLongitude() {
                        try {
                            return LoginLocationUtil.getCacheLocation().getLng() + "";
                        } catch (Exception error11) {
                            error11.printStackTrace();
                            return "";
                        }
                    }

                    @Override // com.jd.verify.VerifyPrivacyInfoProxy
                    public String getPrivacyScreen() {
                        return BaseInfo.getScreenHeight() + "*" + BaseInfo.getScreenWidth();
                    }

                    @Override // com.jd.verify.VerifyPrivacyInfoProxy
                    public String getPrivateOSRelease() {
                        return BaseInfo.getAndroidVersion();
                    }
                };
            }

            @Override // cy.a.b
            public boolean isDebug() {
                return Configuration.isBeta();
            }

            @Override // cy.a.b
            public boolean isOnlineSwitchOpen() {
                return TextUtils.equals("1", JDMobileConfig.getInstance().getConfig("JDHttpToolKit", "guardVerify", "enable", "0"));
            }
        });
    }

    public static IHardGuardVerifyPlugin getHardGuardVerifyPlugin() {
        return new IHardGuardVerifyPlugin() { // from class: com.jingdong.common.network.JDNetworkDependencyFactory.24
            @Override // com.jingdong.jdsdk.network.dependency.IHardGuardVerifyPlugin
            public void removeSampleHandleView() {
                try {
                    JDRiskHandleManager.getInstance().remove606HandleView("");
                } catch (Throwable unused) {
                }
            }

            @Override // com.jingdong.jdsdk.network.dependency.IHardGuardVerifyPlugin
            public void triggerGuardVerifyCheck(String text2, final IHardGuardVerifyPlugin.ICheckListener iCheckListener) {
                try {
                    if (OKLog.D) {
                        OKLog.d("RiskHandle", "onHandle jumpToRiskHandle response=" + text2);
                    }
                    JDRiskHandleHelper.checkJDMobileConfig();
                    JDRiskHandleOption jDRiskHandleOption = new JDRiskHandleOption();
                    jDRiskHandleOption.setResponse(text2);
                    jDRiskHandleOption.setSource(JDRiskHandleOption.SOURCE_SHIELD);
                    JDRiskHandleManager.getInstance().jumpToRiskHandle(ActivityManagerUtil.getScreenManager().currentActivity(), jDRiskHandleOption, new JDRiskHandleListener() { // from class: com.jingdong.common.network.JDNetworkDependencyFactory.24.1
                        @Override // com.jingdong.app.mall.bundle.jdrhsdk.api.JDRiskHandleListener
                        public void onHandleFail(JDRiskHandleError jDRiskHandleError) {
                            if (OKLog.D) {
                                OKLog.d("RiskHandle", "onHandleFail");
                            }
                            IHardGuardVerifyPlugin.ICheckListener iCheckListener2 = iCheckListener;
                            if (iCheckListener2 == null || jDRiskHandleError == null) {
                                return;
                            }
                            iCheckListener2.onCheckFinished(jDRiskHandleError.getJsonStr());
                            if (OKLog.D) {
                                OKLog.d("RiskHandle", "onHandleFail onCheckFinished:" + jDRiskHandleError.getJsonStr());
                            }
                        }

                        @Override // com.jingdong.app.mall.bundle.jdrhsdk.api.JDRiskHandleListener
                        public void onHandleSuccess(JDRiskHandleData jDRiskHandleData) {
                            if (OKLog.D) {
                                OKLog.d("RiskHandle", "onHandleSuccess");
                            }
                            IHardGuardVerifyPlugin.ICheckListener iCheckListener2 = iCheckListener;
                            if (iCheckListener2 == null || jDRiskHandleData == null) {
                                return;
                            }
                            iCheckListener2.onCheckFinished(jDRiskHandleData.getJsonStr());
                            if (OKLog.D) {
                                OKLog.d("RiskHandle", "onHandleSuccess onCheckFinished:" + jDRiskHandleData.getJsonStr());
                            }
                        }
                    });
                } catch (Exception error11) {
                    OKLog.e("RiskHandle", "Exception:" + error11.getMessage());
                }
            }
        };
    }

    public static IHttpDnsController getHttpDnsControllerImpl() {
        return new IHttpDnsController() { // from class: com.jingdong.common.network.JDNetworkDependencyFactory.16
            @Override // com.jingdong.jdsdk.network.dependency.IHttpDnsController
            public boolean canUseHttpDns(String text2) {
                return JDDnsUtil.getInstance().isNeedUseIp(text2);
            }

            @Override // com.jingdong.jdsdk.network.dependency.IHttpDnsController
            public IpModel getIpModelByHost(String text2, boolean flag) {
                com.jingdong.sdk.jdhttpdns.pojo.IpModel ipFromMemoryCache = flag ? JDHttpDnsToolkit.getInstance().getIpFromMemoryCache(text2) : JDHttpDnsToolkit.getInstance().getIpModelByHost(text2);
                if (ipFromMemoryCache == null) {
                    return null;
                }
                return new IpModel(ipFromMemoryCache.host, ipFromMemoryCache.master, ipFromMemoryCache.masterV2, ipFromMemoryCache.f47440v4, ipFromMemoryCache.f47441v6, ipFromMemoryCache.updateTime, null);
            }

            @Override // com.jingdong.jdsdk.network.dependency.IHttpDnsController
            public boolean isOpenDnsControl() {
                return JDDnsUtil.getInstance().isNetworkDnsControlEnable();
            }

            @Override // com.jingdong.jdsdk.network.dependency.IHttpDnsController
            public void onHttpDnsReceived(IpModel ipModel) {
                DialingManager.getInstance().onHttpDnsReceived(ipModel);
            }
        };
    }

    public static IFailureController getHttpDnsFailureController() {
        return new IFailureController() { // from class: com.jingdong.common.network.JDNetworkDependencyFactory.13
            @Override // com.jingdong.sdk.jdhttpdns.listener.IFailureController
            public int getFailureCountLimit() {
                return 3;
            }

            @Override // com.jingdong.sdk.jdhttpdns.listener.IFailureController
            public void onHttpDnsFailure(Throwable error2) {
                if (OKLog.D) {
                    OKLog.d("httpDns", "httpDns接口请求失败-> " + error2);
                }
            }

            @Override // com.jingdong.sdk.jdhttpdns.listener.IFailureController
            public void reachFailureLimit() {
                JDDnsUtil.getInstance().setDnsControl(false);
            }
        };
    }

    public static IReporter getHttpDnsReporter() {
        return new IReporter() { // from class: com.jingdong.common.network.JDNetworkDependencyFactory.12
            @Override // com.jingdong.sdk.jdhttpdns.listener.IReporter
            public void httpDnsMta(FailEvent failEvent) {
                HttpSetting httpSetting = new HttpSetting();
                httpSetting.setFunctionId("");
                httpSetting.setUrl(failEvent.getUrl());
                HttpError httpError = new HttpError(new JDError(failEvent.getException()));
                if (OKLog.D) {
                    OKLog.d("HttpDns", "mta:" + failEvent.getUrl() + "," + httpError.getException().toString());
                }
                new ExceptionReporter();
                ExceptionReporter.reportHttpException(failEvent.getUrl(), httpSetting, httpError, JDNetworkConstant.HTTPDNS_EXP_ERRCODE);
            }
        };
    }

    public static IStatReporter getHttpDnsStatReporter() {
        return new IStatReporter() { // from class: com.jingdong.common.network.JDNetworkDependencyFactory.14
            @Override // com.jingdong.sdk.jdhttpdns.listener.IStatReporter
            public void saveNetworkStatistic(HashMap<String, Integer> map) {
                StatSharePreferenceUtil.putIntMap(map);
            }
        };
    }

    public static AbsDialogController.IDialog getHttpErrorAlertDialog() {
        return new AbsDialogController.IDialog() { // from class: com.jingdong.common.network.JDNetworkDependencyFactory.5
            JDDialog mDialog = null;

            @Override // com.jingdong.common.network.AbsDialogController.IDialog
            public void createDialog(Context context, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, CharSequence charSequence5) {
                try {
                    this.mDialog = JDDialogFactory.getInstance().createJdDialogWithStyle2(context, charSequence2, charSequence3 != null ? charSequence3.toString() : StringUtil.retry, charSequence5 != null ? charSequence5.toString() : StringUtil.cancel);
                } catch (Throwable unused) {
                }
            }

            @Override // com.jingdong.common.network.AbsDialogController.IDialog
            public void dismiss() {
                try {
                    JDDialog jDDialog = this.mDialog;
                    if (jDDialog == null || !jDDialog.isShowing()) {
                        return;
                    }
                    this.mDialog.dismiss();
                    this.mDialog = null;
                } catch (Throwable unused) {
                }
            }

            @Override // com.jingdong.common.network.AbsDialogController.IDialog
            public void setMessage(CharSequence charSequence) {
                try {
                    JDDialog jDDialog = this.mDialog;
                    if (jDDialog != null) {
                        jDDialog.setMessage(charSequence);
                    }
                } catch (Throwable unused) {
                }
            }

            @Override // com.jingdong.common.network.AbsDialogController.IDialog
            public void setNegativeButton(CharSequence charSequence) {
            }

            @Override // com.jingdong.common.network.AbsDialogController.IDialog
            public void setNeutralButton(CharSequence charSequence) {
            }

            @Override // com.jingdong.common.network.AbsDialogController.IDialog
            public void setOnNegativeClickListener(final DialogInterface.OnClickListener onClickListener) {
                JDDialog jDDialog = this.mDialog;
                if (jDDialog != null) {
                    jDDialog.setOnRightButtonClickListener(new View.OnClickListener() { // from class: com.jingdong.common.network.JDNetworkDependencyFactory.5.2
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            EventCollector.onViewPreClickedStatic(view);
                            DialogInterface.OnClickListener onClickListener2 = onClickListener;
                            if (onClickListener2 != null) {
                                onClickListener2.onClick(null, 0);
                            }
                        }
                    });
                }
            }

            @Override // com.jingdong.common.network.AbsDialogController.IDialog
            public void setOnPositiveClickListener(final DialogInterface.OnClickListener onClickListener) {
                JDDialog jDDialog = this.mDialog;
                if (jDDialog != null) {
                    jDDialog.setOnLeftButtonClickListener(new View.OnClickListener() { // from class: com.jingdong.common.network.JDNetworkDependencyFactory.5.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            EventCollector.onViewPreClickedStatic(view);
                            DialogInterface.OnClickListener onClickListener2 = onClickListener;
                            if (onClickListener2 != null) {
                                onClickListener2.onClick(null, 0);
                            }
                        }
                    });
                }
            }

            @Override // com.jingdong.common.network.AbsDialogController.IDialog
            public void setPositiveButton(CharSequence charSequence) {
            }

            @Override // com.jingdong.common.network.AbsDialogController.IDialog
            public void setTitle(CharSequence charSequence) {
                try {
                    JDDialog jDDialog = this.mDialog;
                    if (jDDialog != null) {
                        jDDialog.setTitle(charSequence);
                    }
                } catch (Throwable unused) {
                }
            }

            @Override // com.jingdong.common.network.AbsDialogController.IDialog
            public void setView(View view) {
            }

            @Override // com.jingdong.common.network.AbsDialogController.IDialog
            public void show() {
                try {
                    JDDialog jDDialog = this.mDialog;
                    if (jDDialog != null) {
                        jDDialog.show();
                    }
                } catch (Throwable unused) {
                }
            }
        };
    }

    public static IKeyParamProvider getKeyParamProvider() {
        return new IKeyParamProvider() { // from class: com.jingdong.common.network.JDNetworkDependencyFactory.19
            @Override // com.jingdong.sdk.jdhttpdns.listener.IKeyParamProvider
            public String readDeviceUUID() {
                return StatisticsReportUtil.readAndroidId();
            }
        };
    }

    public static ILoginUserController getLoginUserControllerImpl() {
        return new ILoginUserController() { // from class: com.jingdong.common.network.JDNetworkDependencyFactory.3
            @Override // com.jingdong.jdsdk.network.dependency.ILoginUserController
            public String getCookie() {
                return SafetyManager.getCookies();
            }

            @Override // com.jingdong.jdsdk.network.dependency.ILoginUserController
            public String getLoginType() {
                return "";
            }

            @Override // com.jingdong.jdsdk.network.dependency.ILoginUserController
            public void loginCheck(String text2) {
                LoginUserBase.needLoginCheckA2(text2);
            }

            @Override // com.jingdong.jdsdk.network.dependency.ILoginUserController
            public void logoutOnlineInfo(String text2, ILoginUserController.ILoginStateChecker iLoginStateChecker) {
                LoginUserBase.logoutOnCode3(text2, iLoginStateChecker);
            }

            @Override // com.jingdong.jdsdk.network.dependency.ILoginUserController
            public void reportCode3(String text2) {
                LoginReportUtil.reportCode3("3", text2, "respCode3");
            }
        };
    }

    public static INetLogTracer getNetLogTracer() {
        return new INetLogTracer() { // from class: com.jingdong.common.network.JDNetworkDependencyFactory.8
            @Override // com.jingdong.jdsdk.network.dependency.INetLogTracer
            public void getEByString(String text2, String text22) {
                LogX.e(text2, text22);
            }

            @Override // com.jingdong.jdsdk.network.dependency.INetLogTracer
            public boolean isEnable() {
                return TextUtils.equals("1", JDMobileConfig.getInstance().getConfig("JDHttpToolKit", "netLogTracer", "enable", "0"));
            }

            @Override // com.jingdong.jdsdk.network.dependency.INetLogTracer
            public void getWByString(String text2, String text22) {
                LogX.w(text2, text22);
            }

            @Override // com.jingdong.jdsdk.network.dependency.INetLogTracer
            public void write2LogX(String text2) {
                LogX.i("NetLogTrace", text2);
            }
        };
    }

    public static INetworkController getNetworkControllerImpl() {
        return new INetworkController() { // from class: com.jingdong.common.network.JDNetworkDependencyFactory.7
            @Override // com.jingdong.jdsdk.network.dependency.INetworkController
            public void autoNetDiagnose() {
                NetDiagnosisController.getController().autoNetDiagnose();
            }

            @Override // com.jingdong.jdsdk.network.dependency.INetworkController
            public boolean isAllowNetworkConnection() {
                return true;
            }
        };
    }

    public static IPerformanceReporter getPerformanceReporter() {
        return new NetPerformanceReporterImpl();
    }

    public static IPHCEncryptionPlugin getPhcEncryptionPlugin() {
        return new IPHCEncryptionPlugin() { // from class: com.jingdong.common.network.JDNetworkDependencyFactory.15
            @Override // com.jingdong.jdsdk.network.dependency.IPHCEncryptionPlugin
            public String getEncryptBodyParamStr(HttpSetting httpSetting, JDJSONObject jDJSONObject) {
                return JsonEncryptUtil.getEncryptBodyStr(httpSetting, jDJSONObject);
            }

            @Override // com.jingdong.jdsdk.network.dependency.IPHCEncryptionPlugin
            public void reportDecryptError(Throwable error2) {
                ExceptionReporter.reportPHCException("PCHDecryptError", "", null, error2, null);
            }

            @Override // com.jingdong.jdsdk.network.dependency.IPHCEncryptionPlugin
            public void reportEncryptError(String text2, Throwable error2) {
                ExceptionReporter.reportPHCException("PCHEncryptError", text2, null, error2, null);
            }

            @Override // com.jingdong.jdsdk.network.dependency.IPHCEncryptionPlugin
            public void reportGateWayDecryptError(String text2, String text22) {
                ExceptionReporter.reportGateWayDecryptError(text2, text22);
            }

            @Override // com.jingdong.jdsdk.network.dependency.IPHCEncryptionPlugin
            public void reportInitError(String text2, String text22) {
                ExceptionReporter.reportPHCException("initPCHError", "", text2, null, text22);
            }

            @Override // com.jingdong.jdsdk.network.dependency.IPHCEncryptionPlugin
            public void resendEncryptError(String text2) {
                ExceptionReporter.reportPHCException("resentEncryptError", text2, null, null, null);
            }

            @Override // com.jingdong.jdsdk.network.dependency.IPHCEncryptionPlugin
            public void resendServer731Error(String text2, String text22) {
                ExceptionReporter.reportPHCException("resentServer731Error", text2, null, null, text22);
            }
        };
    }

    public static IRestrictController getRestrictController() {
        return new IRestrictController() { // from class: com.jingdong.common.network.JDNetworkDependencyFactory.20
            @Override // com.jingdong.sdk.jdhttpdns.listener.IRestrictController
            public boolean isXTime() {
                return NetworkXConfig.isXTime();
            }
        };
    }

    public static IRuntimeConfig getRuntimeConfigImpl() {
        return new IRuntimeConfig() { // from class: com.jingdong.common.network.JDNetworkDependencyFactory.1
            @Override // com.jingdong.jdsdk.network.dependency.IRuntimeConfig
            public boolean getBoolean(String text2, boolean flag) {
                return SharedPreferencesUtil.getSharedPreferences().getBoolean(text2, flag);
            }

            @Override // com.jingdong.jdsdk.network.dependency.IRuntimeConfig
            public String getDataFromMobileConfig(String text2, String text22) {
                return JDMobileConfig.getInstance().getConfig("JDHttpToolKit", "network", text2, text22);
            }

            @Override // com.jingdong.jdsdk.network.dependency.IRuntimeConfig
            public List<String> getFunctionIdViaCategory(List<String> list) {
                return null;
            }

            @Override // com.jingdong.jdsdk.network.dependency.IRuntimeConfig
            public String getStringFromPreference(String text2) {
                return ConfigUtil.getStringFromPreference(text2);
            }

            @Override // com.jingdong.jdsdk.network.dependency.IRuntimeConfig
            public boolean isXTime() {
                return NetworkXConfig.isXTime();
            }

            @Override // com.jingdong.jdsdk.network.dependency.IRuntimeConfig
            public String getDataFromMobileConfig(String text2, String text22, String text3, String text4) {
                return JDMobileConfig.getInstance().getConfig(text2, text22, text3, text4);
            }
        };
    }

    public static IStatInfoConfig getStatInfoConfigImpl() {
        return new IStatInfoConfig() { // from class: com.jingdong.common.network.JDNetworkDependencyFactory.2
            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public boolean canUseReferer() {
                return TextUtils.equals(JDMobileConfig.getInstance().getConfig("JDRequestIdentifier", "switch", "netRefererSwitch"), "1");
            }

            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public String encryptBody(String text2) {
                return EncryptBodyController.encryptBody(text2);
            }

            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public Map<String, String> getColorStatParamStr(boolean flag, boolean flag12, boolean flag13, Map<String, String> map, String text2) {
                return EncryptStatParamController.getColorQueryParams(flag, flag12, flag13, map, text2);
            }

            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public Map<String, String> getCommonEncryptPostParams(HttpSetting httpSetting) {
                return BizParamsManager.getEncryptFormParams(httpSetting);
            }

            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public Map<String, String> getCommonPostParams(HttpSetting httpSetting) {
                return BizParamsManager.getFormParams(httpSetting);
            }

            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public String getDeviceUUID(String text2, boolean flag) {
                return getDeviceUUID(flag);
            }

            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public String getJdv() {
                String jdv = JDMtaUtils.getJdv();
                if (TextUtils.isEmpty(jdv)) {
                    return "";
                }
                return "__jdv=" + jdv + ";";
            }

            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public String getSseStatistic(String text2) {
                return StatSharePreferenceUtil.getString(text2, "");
            }

            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public String getStatisticReportString(HttpSetting httpSetting) {
                return httpSetting.isEnableEncryptTransmission() ? EncryptStatParamController.getQueryParamsStr(httpSetting) : StatisticsReportUtil.getReportStringWithEncryptUUID(httpSetting);
            }

            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public Map<String, String> getUniformHeaderField(boolean flag, boolean flag12) {
                return flag12 ? EncryptHeaderController.getEncryptHeaderField(flag) : StatisticsReportUtil.getUniformHeaderField(flag);
            }

            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public String getVersionName() {
                return PackageInfoUtil.getVersionName();
            }

            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public void reportTlsHandshakeStatData(JDNetworkStatisticTool.TlsStatEntry tlsStatEntry) {
                ExceptionReporter.reportTlsHandshakeData(tlsStatEntry);
            }

            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public void saveNetworkStatistic(HashMap<String, Integer> map) {
                StatSharePreferenceUtil.putIntMap(map);
            }

            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public void saveSseStatistic(String text2, String text22) {
                if (text22 == null) {
                    text22 = "";
                }
                StatSharePreferenceUtil.putString(text2, text22);
            }

            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public String getDeviceUUID(boolean flag) {
                String deviceUUID = flag ? StatisticsReportUtil.readDeviceUUID() : DeviceInfoHelper.getAid();
                return TextUtils.isEmpty(deviceUUID) ? StatisticsReportUtil.readInstallationId() : deviceUUID;
            }

            @Override // com.jingdong.jdsdk.network.dependency.IStatInfoConfig
            public String getStatisticReportString(String text2, boolean flag, boolean flag12, boolean flag13, Map<String, String> map, String text22) {
                return flag13 ? EncryptStatParamController.getQueryParamsStr(flag, flag12, map, text22) : StatisticsReportUtil.getReportStringWithEncryptUUID(text2, flag, flag12, text22);
            }
        };
    }

    public static ITrafficRecordListener getTrafficRecordListenerImpl() {
        return new AnonymousClass17();
    }

    public static IWebCookieProvider getWebCookieProvider() {
        return new IWebCookieProvider() { // from class: com.jingdong.common.network.JDNetworkDependencyFactory.4
            @Override // com.jingdong.jdsdk.network.dependency.IWebCookieProvider
            public String getWebCookie() {
                return CookieUtil.getWebCookie();
            }
        };
    }
}
