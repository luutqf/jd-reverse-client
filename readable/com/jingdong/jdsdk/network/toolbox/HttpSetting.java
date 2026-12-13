package com.jingdong.jdsdk.network.toolbox;

import android.text.TextUtils;
import android.view.ViewGroup;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.android.volley.toolbox.ContentType;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONObject;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.common.network.DefaultEffectHttpListener;
import com.jingdong.common.utils.JDGetWayQueueTools;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.network.config.InternalConfiguration;
import com.jingdong.jdsdk.network.config.RuntimeConfigHelper;
import com.jingdong.jdsdk.network.dependency.IStatInfoConfig;
import com.jingdong.jdsdk.network.performance.Metrics;
import com.jingdong.jdsdk.network.utils.HttpUtils;
import com.jingdong.jdsdk.network.utils.URLParamMap;
import com.jingdong.jdsdk.utils.JsonEncryptUtil;
import com.jingdong.jdsdk.utils.Md5Encrypt;
import com.jingdong.manto.sdk.api.IMantoServerRequester;
import com.jingdong.sdk.oklog.OKLog;
import java.lang.ref.WeakReference;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/HttpSetting.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`CACHE_MODE_ASSETS`、`CACHE_MODE_AUTO`、`CACHE_MODE_BOTH`、`CACHE_MODE_ONLY_CACHE`、`CACHE_MODE_ONLY_NET`、`EFFECT_DEFAULT`、`EFFECT_NO`、`EFFECT_STATE_NO`、`EFFECT_STATE_YES`、`ERROR_DIALOG_TYPE_BACK_RETRY`、`ERROR_DIALOG_TYPE_DEFAULT`、`ERROR_DIALOG_TYPE_ONLY_CANCEL`。
 *
 * <h3>成员方法（262 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>dealHeaderToken</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>cancelRequest</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>enableDownloadUsingSoa</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getAdjacentKey</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getAlertErrorDialogType</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getAppId</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getAttempts</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getAttemptsTime</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getBussinessId</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getButtonText</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getCacheMode</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getCacheResponseChecker</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>getCallTimeout</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>getCdnDownloadTimeout</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>getConnectTimeout</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>getCurrentPageName</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>getCustomEncryptMapParam</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>getCustomMapParam</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>getDeviceUUID</code></td><td>0</td></tr>
 * <tr><td>20</td><td>public</td><td><code>getEffect</code></td><td>0</td></tr>
 * <tr><td>21</td><td>public</td><td><code>getEffectState</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>getFinalUrl</code></td><td>0</td></tr>
 * <tr><td>23</td><td>public</td><td><code>getFromBiz</code></td><td>0</td></tr>
 * <tr><td>24</td><td>public</td><td><code>getFunctionId</code></td><td>0</td></tr>
 * <tr><td>25</td><td>public</td><td><code>getHeaderMap</code></td><td>0</td></tr>
 * <tr><td>26</td><td>public</td><td><code>getHost</code></td><td>0</td></tr>
 * <tr><td>27</td><td>public</td><td><code>getHttpGroup</code></td><td>0</td></tr>
 * <tr><td>28</td><td>public</td><td><code>getId</code></td><td>0</td></tr>
 * <tr><td>29</td><td>public</td><td><code>getJsonParamsString</code></td><td>0</td></tr>
 * <tr><td>30</td><td>public</td><td><code>getLoadingDelayTime</code></td><td>0</td></tr>
 * <tr><td>31</td><td>public</td><td><code>getLocalFileCacheTime</code></td><td>0</td></tr>
 * <tr><td>32</td><td>public</td><td><code>getMapParams</code></td><td>0</td></tr>
 * <tr><td>33</td><td>public</td><td><code>getMd5</code></td><td>0</td></tr>
 * <tr><td>34</td><td>public</td><td><code>getMetrics</code></td><td>0</td></tr>
 * <tr><td>35</td><td>public</td><td><code>getMoreParams</code></td><td>0</td></tr>
 * <tr><td>36</td><td>public</td><td><code>getMtaFunctionId</code></td><td>0</td></tr>
 * <tr><td>37</td><td>public</td><td><code>getNeedAgainEncrypt</code></td><td>0</td></tr>
 * <tr><td>38</td><td>public</td><td><code>getOnCancelListener</code></td><td>0</td></tr>
 * <tr><td>39</td><td>public</td><td><code>getOnEndListener</code></td><td>0</td></tr>
 * <tr><td>40</td><td>public</td><td><code>getOnErrorListener</code></td><td>0</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 222 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class HttpSetting implements HttpGroup.HttpSettingParams, JDGetWayQueueTools.QueueMode {
    public static final int CACHE_MODE_ASSETS = 3;
    public static final int CACHE_MODE_AUTO = 0;
    public static final int CACHE_MODE_BOTH = 4;
    public static final int CACHE_MODE_ONLY_CACHE = 1;
    public static final int CACHE_MODE_ONLY_NET = 2;
    public static final int EFFECT_DEFAULT = 1;
    public static final int EFFECT_NO = 0;
    public static final int EFFECT_STATE_NO = 0;
    public static final int EFFECT_STATE_YES = 1;
    public static final int ERROR_DIALOG_TYPE_BACK_RETRY = 2;
    public static final int ERROR_DIALOG_TYPE_DEFAULT = 0;
    public static final int ERROR_DIALOG_TYPE_ONLY_CANCEL = 1;
    public static final int ERROR_DIALOG_TYPE_SETUP_CANCEL = 3;
    public static final String TAG = "HttpSetting";
    private static ConcurrentHashMap<String, String> TOKENS = new ConcurrentHashMap<>(4);
    public static String charset = "UTF-8";
    private boolean addUserPathData;
    private String adjacentKey;
    private String appId;
    private int attempts;
    private int attemptsTime;
    private String buttonText;
    private CacheResponseChecker cacheResponseChecker;
    private int callTimeout;
    private boolean callbackOnMainThread;
    private long cdnDownloadTimeout;
    private int connectTimeout;
    private String currentPageName;
    private Map<String, String> customEncryptMapParam;
    private Map<String, String> customMapParams;
    private String deviceUUID;
    private boolean downloadBundleFromProvidedPage;
    private boolean downloadOnlyUseSoa;
    private boolean enableDownloadUsingSoa;
    private boolean enableFetchMetrics;
    private boolean enableHttpDns;
    private boolean enableJdGuard;
    private boolean enableTempFileDownload;
    private boolean encryptBodyFlag;
    private Boolean encryptOnlineSwitch;
    private String finalUrl;
    private String functionId;
    private boolean highPriorityDownloadTask;
    private String host;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private int f40392id;
    private boolean ignoreCharset;
    private boolean ignoreRedirect;
    private boolean isBreakpointTransmission;
    private boolean isCallbackInMultiMode;
    public boolean isEncryptionDowngrade;
    private boolean isFalseStartRequest;
    private boolean isForeverCache;
    public boolean isGatewaySignFinalRetry;
    public boolean isSafetyModeDowngrade;
    private boolean isStartCoreRequest;
    private JDJSONObject jsonParams;
    private HttpGroup mHttpGroup;
    private String mModeId;
    private JDGetWayQueueTools.OnQueueCancelListener mOnQueueCancelListener;
    private String mPageId;
    private String mRequestUrl;
    private Map<String, String> mapParams;
    private String md5;
    private Metrics metrics;
    private Map<String, Object> moreParams;
    private boolean needShareImage;
    private HttpGroup.OnCancelListener onCancelListener;
    private HttpGroup.OnEndListener onEndListener;
    private HttpGroup.OnErrorListener onErrorListener;
    private HttpGroup.OnEventSourceListener onEventSourceListener;
    private HttpGroup.OnJsonResponseEndLisener onJsonResponseEndLisener;
    private HttpGroup.OnPauseListener onPauseListener;
    private HttpGroup.OnProgressListener onProgressListener;
    private HttpGroup.OnReadyListener onReadyListener;
    private HttpGroup.OnStartListener onStartListener;
    private boolean onTouchEvent;
    private byte[] postRawBodyBytes;
    private byte[] postRawBytes;
    private int priority;
    private WeakReference<ViewGroup> progressBarRootLayout;
    private int readTimeout;
    private String referer;
    private boolean retrieveInputStream;
    private FileGuider savePath;
    private String secretKey;
    private String signatureString;
    private boolean skipDefaultAcceptEncoding;
    private long soaDownloadTimeout;
    private int startPosBreakpointTransmission;
    private int type;
    private String url;
    private String urlPath;
    private boolean enableJsonRequestNoQueue = false;
    private boolean needLoal = true;
    private boolean post = IMantoServerRequester.POST.equals(InternalConfiguration.getProperty("requestMethod", IMantoServerRequester.POST));
    private boolean notifyUser = false;
    private boolean useLocalCookies = false;
    private boolean isUseCookies = true;
    private RequestBiz fromBiz = RequestBiz.UNKNOWN;
    private boolean isUseHttps = true;
    private boolean notifyUserWithExit = false;
    private boolean localMemoryCache = false;
    private boolean localFileCache = false;
    private long localFileCacheTime = -1;
    private boolean needGlobalInitialization = true;
    private int effect = 1;
    private int effectState = 0;
    private long loadingDelayTime = 0;
    private int cacheMode = 0;
    private boolean noAttempts = false;
    private boolean mNeedAgainEncrypt = false;
    private boolean isTopPriority = false;
    private boolean isExclusiveTask = false;
    private boolean isReady = true;
    private boolean isUseFastJsonParser = false;
    private boolean enableSensitiveParamEnc = false;
    private int alertErrorDialogType = 0;
    public long startProcessTime = 0;
    private int bussinessId = -1;
    private Map<String, String> mHeaderMap = Collections.EMPTY_MAP;
    private HashMap<String, String> mQueryParam = new HashMap<>();
    private boolean incompatibleWithOkHttp = false;
    private boolean needRetryOnBusinessLayer = true;
    private boolean needRetryOnNetworkLayer = true;
    private boolean needExtraStatisticParam = true;
    private boolean needSignature = true;
    private boolean enableGatewayQueue = true;
    private boolean enableBusinessLayerCheck = true;
    private ContentType requestContentType = ContentType.TYPE_FORM_URL_ENCODE;
    private boolean isSafeMode = true;
    private boolean isBridgeFromKMP = false;
    private boolean showDialogOnTopWindow = false;
    private boolean useCompatibleMode = false;
    private boolean shouldHandleCycleRisk = false;
    private boolean shouldHandoverRiskReplay = false;
    private boolean forcePrivateProtocol = false;
    private boolean useUniformHeader = true;
    private boolean enableEquivalentDomain = true;
    private boolean enableDownloadNoDispatcher = false;
    private boolean syncDownloadOnCurrentThread = false;
    private boolean forceStandardProtocol = false;
    private boolean shouldReturnStringResponse = true;
    private boolean enableDownloadUsingTurbo = false;
    private boolean shieldWindowPopEvents = false;
    private boolean isBridgeMode = false;
    private boolean isFirstMainRequest = false;
    private Cancelable cancelableHolder = null;
    private boolean enableAdjacentMode = false;

    public HttpSetting() {
        if (TextUtils.isEmpty(JDGetWayQueueTools.getQT())) {
            return;
        }
        putMapParams("qt", JDGetWayQueueTools.getQT());
    }

    private void dealHeaderToken(HttpResponse httpResponse) {
        if (httpResponse == null || TextUtils.isEmpty(this.mModeId)) {
            return;
        }
        String header = httpResponse.getHeader("JD-M-Scalp");
        if (TextUtils.isEmpty(header)) {
            return;
        }
        TOKENS.put(this.mModeId, header);
    }

    public void cancelRequest() {
        Cancelable cancelable = this.cancelableHolder;
        if (cancelable != null) {
            cancelable.cancel();
        }
    }

    public boolean enableDownloadUsingSoa() {
        return this.enableDownloadUsingSoa;
    }

    public String getAdjacentKey() {
        return this.adjacentKey;
    }

    public int getAlertErrorDialogType() {
        return this.alertErrorDialogType;
    }

    public String getAppId() {
        return this.appId;
    }

    public int getAttempts() {
        return this.attempts;
    }

    public int getAttemptsTime() {
        return this.attemptsTime;
    }

    public int getBussinessId() {
        return this.bussinessId;
    }

    public String getButtonText() {
        return this.buttonText;
    }

    public int getCacheMode() {
        return this.cacheMode;
    }

    public CacheResponseChecker getCacheResponseChecker() {
        return this.cacheResponseChecker;
    }

    public int getCallTimeout() {
        return this.callTimeout;
    }

    public long getCdnDownloadTimeout() {
        return this.cdnDownloadTimeout;
    }

    public int getConnectTimeout() {
        return this.connectTimeout;
    }

    public String getCurrentPageName() {
        return this.currentPageName;
    }

    public Map<String, String> getCustomEncryptMapParam() {
        return this.customEncryptMapParam;
    }

    public Map<String, String> getCustomMapParam() {
        return this.customMapParams;
    }

    public String getDeviceUUID() {
        return this.deviceUUID;
    }

    public int getEffect() {
        return this.effect;
    }

    public int getEffectState() {
        return this.effectState;
    }

    public String getFinalUrl() {
        String text2 = this.finalUrl;
        return text2 == null ? "" : text2;
    }

    public RequestBiz getFromBiz() {
        return this.fromBiz;
    }

    public String getFunctionId() {
        return this.functionId;
    }

    public Map<String, String> getHeaderMap() {
        if (!TextUtils.isEmpty(this.referer)) {
            Map<String, String> map = this.mHeaderMap;
            if (map == null || map.isEmpty()) {
                this.mHeaderMap = new HashMap();
            }
            this.mHeaderMap.put("Referer", this.referer);
        }
        return this.mHeaderMap;
    }

    public String getHost() {
        return this.host;
    }

    public HttpGroup getHttpGroup() {
        return this.mHttpGroup;
    }

    public int getId() {
        return this.f40392id;
    }

    public String getJsonParamsString() {
        if (isEnableSensitiveParamEnc() && JDHttpTookit.getEngine() != null) {
            String encryptBodyParamStr = JDHttpTookit.getEngine().getPhcEncryptionPlugin().getEncryptBodyParamStr(this, this.jsonParams);
            return !TextUtils.isEmpty(encryptBodyParamStr) ? encryptBodyParamStr : TNConstants.EMPTY_JSON_STR;
        }
        JDJSONObject jDJSONObject = this.jsonParams;
        if (jDJSONObject == null) {
            return TNConstants.EMPTY_JSON_STR;
        }
        String jsonString = JDJSON.toJSONString(jDJSONObject, SerializerFeature.WriteMapNullValue);
        return jsonString.contains(JsonEncryptUtil.ENC_PROFIX) ? jsonString.replaceAll(JsonEncryptUtil.ENC_PROFIX, "") : jsonString;
    }

    public long getLoadingDelayTime() {
        return this.loadingDelayTime;
    }

    public long getLocalFileCacheTime() {
        return this.localFileCacheTime;
    }

    public Map<String, String> getMapParams() {
        return this.mapParams;
    }

    public String getMd5() {
        if (this.md5 == null) {
            String url = getUrl();
            if (url == null) {
                return null;
            }
            try {
                URL url2 = new URL(url);
                String path = url2.getPath();
                List<String> listSplitQuery = HttpUtils.splitQuery(url2);
                if (listSplitQuery.size() > 0) {
                    Iterator<String> it = listSplitQuery.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        if (next.contains(IStatInfoConfig.REPORT_PARAM_NETWORK_TYPE) || next.contains(IStatInfoConfig.REPORT_PARAM_LBS_AREA) || next.contains(IStatInfoConfig.REPORT_PARAM_WIFI_BSSID) || next.contains(IStatInfoConfig.REPORT_PARAM_SIGN) || next.contains(IStatInfoConfig.REPORT_PARAM_ST) || next.contains(IStatInfoConfig.REPORT_PARAM_SV)) {
                            it.remove();
                        }
                    }
                    String queryStr = HttpUtils.toQueryStr(listSplitQuery);
                    if (!TextUtils.isEmpty(queryStr)) {
                        path = path + "?" + queryStr;
                    }
                }
                if (isPost()) {
                    path = path + getParamCacheKey();
                }
                this.md5 = Md5Encrypt.md5(path);
                if (OKLog.D) {
                    OKLog.d("HttpGroup", "id:" + getId() + " - cacheKey -->> " + path + " md5 -->> " + this.md5);
                }
            } catch (MalformedURLException error11) {
                error11.printStackTrace();
                return null;
            }
        }
        return this.md5;
    }

    public Metrics getMetrics() {
        return this.metrics;
    }

    public Map<String, Object> getMoreParams() {
        if (this.moreParams == null) {
            this.moreParams = new HashMap();
        }
        return this.moreParams;
    }

    public String getMtaFunctionId() {
        return TextUtils.isEmpty(this.functionId) ? "" : this.functionId;
    }

    public boolean getNeedAgainEncrypt() {
        return this.mNeedAgainEncrypt;
    }

    public HttpGroup.OnCancelListener getOnCancelListener() {
        return this.onCancelListener;
    }

    public HttpGroup.OnEndListener getOnEndListener() {
        return this.onEndListener;
    }

    public HttpGroup.OnErrorListener getOnErrorListener() {
        return this.onErrorListener;
    }

    public HttpGroup.OnEventSourceListener getOnEventSourceListener() {
        return this.onEventSourceListener;
    }

    public HttpGroup.OnPauseListener getOnPauseListener() {
        return this.onPauseListener;
    }

    public HttpGroup.OnProgressListener getOnProgressListener() {
        return this.onProgressListener;
    }

    public JDGetWayQueueTools.OnQueueCancelListener getOnQueueCancelListener() {
        return this.mOnQueueCancelListener;
    }

    public HttpGroup.OnReadyListener getOnReadyListener() {
        return this.onReadyListener;
    }

    public HttpGroup.OnStartListener getOnStartListener() {
        return this.onStartListener;
    }

    public String getPageId() {
        return this.mPageId;
    }

    public String getParamCacheKey() {
        JDJSONObject jDJSONObject = this.jsonParams;
        String jsonString = jDJSONObject != null ? JDJSON.toJSONString(jDJSONObject, SerializerFeature.WriteMapNullValue) : null;
        return TextUtils.isEmpty(jsonString) ? TNConstants.EMPTY_JSON_STR : jsonString;
    }

    public Map<String, String> getPostMapParams() {
        Map<String, String> map;
        Map<String, String> map2 = this.mapParams;
        if (map2 == null) {
            map2 = isPost() ? new HashMap<>() : new URLParamMap();
        }
        this.mapParams = map2;
        try {
            map2.remove("functionId");
            if (isPost() && (this.mapParams instanceof HashMap)) {
                Map<String, String> map3 = this.customMapParams;
                if (map3 != null && !map3.isEmpty()) {
                    this.mapParams.putAll(this.customMapParams);
                }
                if (!isEnableEncryptTransmission() && (map = this.customEncryptMapParam) != null && !map.isEmpty()) {
                    this.mapParams.putAll(this.customEncryptMapParam);
                }
            }
            this.mapParams.remove("uuid");
        } catch (Throwable error2) {
            error2.printStackTrace();
        }
        return this.mapParams;
    }

    public byte[] getPostRawBodyBytes() {
        return this.postRawBodyBytes;
    }

    public byte[] getPostRawBytes() {
        return this.postRawBytes;
    }

    public int getPriority() {
        return this.priority;
    }

    public ViewGroup getProgressBarRootLayout() {
        WeakReference<ViewGroup> weakReference = this.progressBarRootLayout;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public HashMap<String, String> getQueryParam() {
        return this.mQueryParam;
    }

    public int getReadTimeout() {
        return this.readTimeout;
    }

    public String getReferer() {
        return this.referer;
    }

    public ContentType getRequestContentType() {
        return this.requestContentType;
    }

    public String getRequestUrl() {
        return this.mRequestUrl;
    }

    public FileGuider getSavePath() {
        return this.savePath;
    }

    public String getSecretKey() {
        return this.secretKey;
    }

    public String getSignature() {
        String text2 = this.signatureString;
        return text2 == null ? "" : text2;
    }

    public long getSoaDownloadTimeout() {
        return this.soaDownloadTimeout;
    }

    public int getStartPosBreakpointTransmission() {
        return this.startPosBreakpointTransmission;
    }

    public int getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }

    public String getUrlPath() {
        return this.urlPath;
    }

    public boolean incompatibleWithOkHttp() {
        return this.incompatibleWithOkHttp;
    }

    public boolean isAddUserPathData() {
        return this.addUserPathData;
    }

    public boolean isBreakpointTransmission() {
        return this.isBreakpointTransmission;
    }

    public boolean isBridgeFromKMP() {
        return this.isBridgeFromKMP;
    }

    public boolean isBridgeMode() {
        return this.isBridgeMode;
    }

    public boolean isCallbackInMultiMode() {
        return this.isCallbackInMultiMode;
    }

    public boolean isCallbackOnMainThread() {
        return this.callbackOnMainThread;
    }

    public boolean isDownloadBundleFromProvidedPage() {
        return this.downloadBundleFromProvidedPage;
    }

    public boolean isDownloadOnlyUseSoa() {
        return this.downloadOnlyUseSoa;
    }

    public boolean isEnableAdjacentMode() {
        return this.enableAdjacentMode;
    }

    public boolean isEnableBusinessLayerCheck() {
        return this.enableBusinessLayerCheck;
    }

    public boolean isEnableDownloadNoDispatcher() {
        return this.enableDownloadNoDispatcher;
    }

    public boolean isEnableDownloadUsingTurbo() {
        return this.enableDownloadUsingTurbo;
    }

    public boolean isEnableEncryptTransmission() {
        if (TextUtils.isEmpty(this.host)) {
            return false;
        }
        if (this.encryptOnlineSwitch == null) {
            this.encryptOnlineSwitch = Boolean.valueOf(RuntimeConfigHelper.enableEncryptTransmission(this.host));
        }
        return this.isSafeMode && this.encryptOnlineSwitch.booleanValue();
    }

    public boolean isEnableEquivalentDomain() {
        return this.enableEquivalentDomain;
    }

    public boolean isEnableFetchMetrics() {
        return this.enableFetchMetrics;
    }

    public boolean isEnableGatewayQueue() {
        return this.enableGatewayQueue;
    }

    public boolean isEnableHttpDns() {
        return this.enableHttpDns;
    }

    public boolean isEnableJdGuard() {
        return this.enableJdGuard;
    }

    public boolean isEnableJsonRequestNoQueue() {
        return this.enableJsonRequestNoQueue;
    }

    public boolean isEnableSensitiveParamEnc() {
        return this.enableSensitiveParamEnc;
    }

    public boolean isEnableTempFileDownload() {
        return this.enableTempFileDownload;
    }

    public boolean isEncryptBody() {
        return this.encryptBodyFlag;
    }

    public boolean isEncryptionDowngrade() {
        return this.isEncryptionDowngrade;
    }

    public boolean isExclusiveTask() {
        return this.isExclusiveTask;
    }

    public boolean isFalseStartRequest() {
        return this.isFalseStartRequest;
    }

    public boolean isFirstMainRequest() {
        return this.isFirstMainRequest;
    }

    public boolean isForcePrivateProtocol() {
        return this.forcePrivateProtocol;
    }

    public boolean isForceStandardProtocol() {
        return this.forceStandardProtocol;
    }

    public boolean isForeverCache() {
        return this.isForeverCache;
    }

    public boolean isHighPriorityDownloadTask() {
        return this.highPriorityDownloadTask;
    }

    public boolean isIgnoreCharset() {
        return this.ignoreCharset;
    }

    public boolean isIgnoreRedirect() {
        return this.ignoreRedirect;
    }

    public boolean isLocalFileCache() {
        return this.localFileCache;
    }

    public boolean isNeedExtraStatisticParam() {
        return this.needExtraStatisticParam;
    }

    public boolean isNeedGlobalInitialization() {
        return this.needGlobalInitialization;
    }

    public boolean isNeedLoal() {
        return this.needLoal;
    }

    public boolean isNeedShareImage() {
        return this.needShareImage;
    }

    public boolean isNoAttempts() {
        return this.noAttempts;
    }

    public boolean isNotifyUser() {
        return this.notifyUser;
    }

    public boolean isNotifyUserWithExit() {
        return this.notifyUserWithExit;
    }

    public boolean isOnTouchEvent() {
        return this.onTouchEvent;
    }

    public boolean isPost() {
        return this.post;
    }

    public boolean isReady() {
        return this.isReady;
    }

    public boolean isRetrieveInputStream() {
        return this.retrieveInputStream;
    }

    public boolean isSafetyModeDowngrade() {
        return this.isSafetyModeDowngrade;
    }

    public boolean isShouldHandoverReplay() {
        return this.shouldHandoverRiskReplay;
    }

    public boolean isShouldReturnStringResponse() {
        return this.shouldReturnStringResponse;
    }

    public boolean isSkipDefaultAcceptEncoding() {
        return this.skipDefaultAcceptEncoding;
    }

    public boolean isStartCoreRequest() {
        return this.isStartCoreRequest && StartColdColorRequestMap.isStartColdRequest(this.functionId);
    }

    public boolean isSyncDownloadOnCurrentThread() {
        return this.syncDownloadOnCurrentThread;
    }

    public boolean isTopPriority() {
        return this.isTopPriority;
    }

    public boolean isUseCompatibleMode() {
        return this.useCompatibleMode;
    }

    public boolean isUseCookies() {
        return this.isUseCookies;
    }

    public boolean isUseFastJsonParser() {
        return this.isUseFastJsonParser;
    }

    public boolean isUseHttps() {
        return this.isUseHttps;
    }

    public boolean isUseLocalCookies() {
        return this.useLocalCookies;
    }

    public boolean isUseUniformHeader() {
        return this.useUniformHeader;
    }

    public boolean needRetryOnBusinessLayer() {
        return this.needRetryOnBusinessLayer;
    }

    public boolean needRetryOnNetworkLayer() {
        return this.needRetryOnNetworkLayer;
    }

    public boolean needSignature() {
        return this.needSignature;
    }

    public void onCancel() {
        HttpGroup.OnCancelListener onCancelListener = this.onCancelListener;
        if (onCancelListener != null) {
            onCancelListener.onCancel();
        }
        if (OKLog.D) {
            OKLog.d("HttpGroup", "id: " + getId() + " oncancel 。。。");
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0073  */
    public void onEnd(HttpResponse httpResponse) {
        int length;
        String string;
        if (httpResponse == null || (getType() == 1000 && httpResponse.getJSONObject() == null && httpResponse.getFastJsonObject() == null)) {
            JDHttpTookit.getEngine().getExceptionReportDelegate().reportHttpBusinessException(this, httpResponse);
        }
        Type type = null;
        NetLogTracer.traceNetLog(true, httpResponse, this, null);
        if (OKLog.D) {
            try {
                if (getType() == 1000 && httpResponse != null) {
                    if (this.isUseFastJsonParser) {
                        if (httpResponse.getFastJsonObject() != null) {
                            length = httpResponse.getFastJsonObject().toString().length();
                            string = httpResponse.getFastJsonObject().toString();
                        } else {
                            string = null;
                            length = 0;
                        }
                    } else if (httpResponse.getJSONObject() != null) {
                        length = httpResponse.getJSONObject().toString().length();
                        string = httpResponse.getJSONObject().toString();
                    } else {
                        string = null;
                        length = 0;
                    }
                    OKLog.d("HttpGroup", "id:" + getId() + "- response data length :" + length);
                    OKLog.d("HttpGroup", "id:" + getId() + "- response data:" + string);
                }
            } catch (Exception error11) {
                if (OKLog.E) {
                    error11.printStackTrace();
                }
            }
        }
        dealHeaderToken(httpResponse);
        HttpGroup.OnEndListener onEndListener = this.onEndListener;
        if (onEndListener != null) {
            onEndListener.onEnd(httpResponse);
        }
        HttpGroup.OnJsonResponseEndLisener onJsonResponseEndLisener = this.onJsonResponseEndLisener;
        if (onJsonResponseEndLisener != null) {
            for (Type type2 : onJsonResponseEndLisener.getClass().getGenericInterfaces()) {
                if (type2 instanceof ParameterizedType) {
                    Type[] actualTypeArguments = ((ParameterizedType) type2).getActualTypeArguments();
                    if (actualTypeArguments.length > 0) {
                        type = actualTypeArguments[0];
                    }
                }
            }
            if (type == null) {
                HttpGroup.OnErrorListener onErrorListener = this.onErrorListener;
                if (onErrorListener != null) {
                    onErrorListener.onError(new HttpError(new Exception("Can't get Json response Type.")));
                    return;
                }
                return;
            }
            try {
                this.onJsonResponseEndLisener.onEnd(httpResponse, JDJSON.parseObject(httpResponse.getString(), type, new Feature[0]));
            } catch (Exception error12) {
                error12.printStackTrace();
                if (OKLog.D) {
                    OKLog.e("HttpGroup", "Parse object " + type + "Error! \nHttpResponse Json Data : " + httpResponse.getString());
                }
                HttpGroup.OnErrorListener onErrorListener2 = this.onErrorListener;
                if (onErrorListener2 != null) {
                    onErrorListener2.onError(new HttpError(error12));
                }
            }
        }
    }

    public void onError(HttpError httpError) {
        if (OKLog.D) {
            OKLog.d("HttpGroup", "onError: request:" + getId() + TNConstants.COLON + getFunctionId());
        }
        NetLogTracer.traceNetLog(true, null, this, httpError);
        HttpGroup.OnErrorListener onErrorListener = this.onErrorListener;
        if (onErrorListener != null) {
            onErrorListener.onError(httpError);
        }
    }

    public void onPause() {
        HttpGroup.OnPauseListener onPauseListener = this.onPauseListener;
        if (onPauseListener != null) {
            onPauseListener.onPause();
        }
    }

    public void onProgress(int index, int index12) {
        HttpGroup.OnProgressListener onProgressListener = this.onProgressListener;
        if (onProgressListener != null) {
            onProgressListener.onProgress(index, index12);
        }
    }

    public void onStart() {
        HttpGroup.OnStartListener onStartListener = this.onStartListener;
        if (onStartListener != null) {
            onStartListener.onStart();
        }
        if (OKLog.D) {
            OKLog.d("HttpGroup", "id:" + getId() + "- onstart 。。。");
        }
    }

    public void putCustomEncryptMapParams(Map<String, String> map) {
        if (this.customEncryptMapParam == null) {
            this.customEncryptMapParam = new HashMap();
        }
        if (map == null || map.isEmpty()) {
            return;
        }
        this.customEncryptMapParam.putAll(map);
    }

    public void putCustomMapParams(Map<String, String> map) {
        if (this.customMapParams == null) {
            this.customMapParams = new HashMap();
        }
        if (map == null || map.isEmpty()) {
            return;
        }
        this.customMapParams.putAll(map);
    }

    public void putJsonParam(Object obj) {
        if (obj == null) {
            return;
        }
        try {
            if (this.jsonParams == null) {
                this.jsonParams = (JDJSONObject) JDJSON.toJSON(obj);
            }
        } catch (Throwable error2) {
            if (OKLog.D) {
                error2.printStackTrace();
                OKLog.d("HttpGroup", "JSONException -->> ", error2);
            }
        }
    }

    @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.HttpSettingParams
    public void putMapParams(String text2, String text22) {
        if (this.mapParams == null) {
            this.mapParams = isPost() ? new HashMap<>() : new URLParamMap(charset);
        }
        this.mapParams.put(text2, text22);
    }

    public void putQueryParam(String text2, String text22) {
        if (TextUtils.isEmpty(text2) || TextUtils.isEmpty(text22)) {
            return;
        }
        this.mQueryParam.put(text2, text22);
    }

    public void resetHttpSetting() {
        Map<String, String> map;
        setUrl(null);
        Map<String, String> map2 = this.mapParams;
        if (map2 != null) {
            map2.remove("body");
            this.mapParams.remove("functionId");
            if (isPost() && (this.mapParams instanceof HashMap)) {
                Map<String, String> map3 = this.customMapParams;
                if (map3 != null && !map3.isEmpty()) {
                    Iterator<String> it = this.customMapParams.keySet().iterator();
                    while (it.hasNext()) {
                        this.mapParams.remove(it.next());
                    }
                }
                if (!isEnableEncryptTransmission() && (map = this.customEncryptMapParam) != null && !map.isEmpty()) {
                    Iterator<String> it2 = this.customEncryptMapParam.keySet().iterator();
                    while (it2.hasNext()) {
                        this.mapParams.remove(it2.next());
                    }
                }
            }
            this.mapParams.remove("uuid");
        }
    }

    public void setAddUserPathData(boolean flag) {
        this.addUserPathData = flag;
    }

    public void setAdjacentKey(String text2) {
        this.adjacentKey = text2;
    }

    public void setAlertErrorDialogType(int index) {
        this.alertErrorDialogType = index;
    }

    public void setAppId(String text2) {
        this.appId = text2;
    }

    public void setAttempts(int index) {
        this.attempts = index;
    }

    public void setAttemptsTime(int index) {
        this.attemptsTime = index;
    }

    public void setBreakpointTransmission(boolean flag) {
        this.isBreakpointTransmission = flag;
    }

    public void setBridgeFromKMP(boolean flag) {
        this.isBridgeFromKMP = flag;
    }

    public void setBridgeMode(boolean flag) {
        this.isBridgeMode = flag;
    }

    public void setBusinessLayerCheckSwitch(boolean flag) {
        this.enableBusinessLayerCheck = flag;
    }

    public void setBussinessId(int index) {
        this.bussinessId = index;
    }

    public void setButtonText(String text2) {
        this.buttonText = text2;
    }

    public void setCacheMode(int index) {
        this.cacheMode = index;
    }

    public void setCacheResponseChecker(CacheResponseChecker cacheResponseChecker) {
        this.cacheResponseChecker = cacheResponseChecker;
    }

    public void setCallTimeout(int index) {
        this.callTimeout = index;
    }

    public void setCallbackInMultiMode(boolean flag) {
        this.isCallbackInMultiMode = flag;
    }

    public void setCallbackOnMainThread(boolean flag) {
        this.callbackOnMainThread = flag;
    }

    public void setCancelableHolder(Cancelable cancelable) {
        this.cancelableHolder = cancelable;
    }

    public void setCdnDownloadTimeout(long value) {
        this.cdnDownloadTimeout = value;
    }

    @Deprecated
    public void setConnectTimeout(int index) {
        this.connectTimeout = index;
    }

    public void setCurrentPageName(String text2) {
        this.currentPageName = text2;
    }

    public void setDeviceUUID(String text2) {
        this.deviceUUID = text2;
    }

    public void setDownloadBundleFromProvidedPage(boolean flag) {
        this.downloadBundleFromProvidedPage = flag;
    }

    public void setDownloadOnlyUseSoa(boolean flag) {
        this.downloadOnlyUseSoa = flag;
    }

    public void setEffect(int index) {
        this.effect = index;
    }

    public void setEffectState(int index) {
        this.effectState = index;
    }

    public void setEnableAdjacentMode(boolean flag) {
        this.enableAdjacentMode = flag;
    }

    public void setEnableDownloadNoDispatcher(boolean flag) {
        this.enableDownloadNoDispatcher = flag;
    }

    public void setEnableDownloadUsingSoa(boolean flag) {
        this.enableDownloadUsingSoa = flag;
    }

    public void setEnableDownloadUsingTurbo(boolean flag) {
        this.enableDownloadUsingTurbo = flag;
    }

    public void setEnableEquivalentDomain(boolean flag) {
        this.enableEquivalentDomain = flag;
    }

    public void setEnableFetchMetrics(boolean flag) {
        this.enableFetchMetrics = flag;
    }

    public void setEnableGatewayQueue(boolean flag) {
        this.enableGatewayQueue = flag;
    }

    public void setEnableHttpDns(boolean flag) {
        this.enableHttpDns = flag;
    }

    public void setEnableJdGuard(boolean flag) {
        this.enableJdGuard = flag;
    }

    public void setEnableJsonRequestNoQueue(boolean flag) {
        this.enableJsonRequestNoQueue = flag;
    }

    public void setEnableSensitiveParamEnc(boolean flag) {
        this.enableSensitiveParamEnc = flag;
    }

    public void setEnableTempFileDownload(boolean flag) {
        this.enableTempFileDownload = flag;
    }

    public void setEncryptBody(boolean flag) {
        this.encryptBodyFlag = flag;
    }

    public void setFalseStartRequest(boolean flag) {
        this.isFalseStartRequest = flag;
    }

    public void setFinalUrl(String text2) {
        this.finalUrl = text2;
    }

    public void setFirstMainRequest(boolean flag) {
        this.isFirstMainRequest = flag;
    }

    public void setForcePrivateProtocol(boolean flag) {
        this.forcePrivateProtocol = flag;
    }

    public void setForceStandardProtocol(boolean flag) {
        this.forceStandardProtocol = flag;
    }

    public void setForeverCache(boolean flag) {
        this.isForeverCache = flag;
    }

    public void setFromBiz(RequestBiz requestBiz) {
        if (requestBiz == null) {
            requestBiz = RequestBiz.UNKNOWN;
        }
        this.fromBiz = requestBiz;
    }

    public void setFunctionId(String text2) {
        if (JDHttpTookit.getEngine() != null && !TextUtils.isEmpty(JDHttpTookit.getEngine().getFunctionIdPrefix())) {
            text2 = String.format("%s_%s", JDHttpTookit.getEngine().getFunctionIdPrefix(), text2);
        }
        this.functionId = text2;
    }

    public void setHandleCycleRisk(boolean flag) {
        this.shouldHandleCycleRisk = flag;
    }

    public void setHandoverRiskReplay(boolean flag) {
        this.shouldHandoverRiskReplay = flag;
    }

    public void setHeaderMap(Map<String, String> map) {
        this.mHeaderMap = map;
    }

    public void setHighPriorityDownloadTask(boolean flag) {
        this.highPriorityDownloadTask = flag;
    }

    public void setHost(String text2) {
        this.host = text2;
    }

    public void setHttpGroup(HttpGroup httpGroup) {
        this.mHttpGroup = httpGroup;
    }

    public void setId(int index) {
        this.f40392id = index;
    }

    public void setIgnoreCharset(boolean flag) {
        this.ignoreCharset = flag;
    }

    public void setIgnoreRedirect(boolean flag) {
        this.ignoreRedirect = flag;
    }

    public void setIncompatibleWithOkHttp(boolean flag) {
        this.incompatibleWithOkHttp = flag;
    }

    public void setIsExclusiveTask(boolean flag) {
        this.isExclusiveTask = flag;
    }

    public void setIsSafeMode(boolean flag) {
        this.isSafeMode = flag;
    }

    @Deprecated
    public void setJsonParams(JDJSONObject jDJSONObject) {
        if (jDJSONObject == null) {
            return;
        }
        this.jsonParams = jDJSONObject;
    }

    public void setListener(HttpGroup.HttpTaskListener httpTaskListener) {
        if (httpTaskListener instanceof HttpGroup.CustomOnAllListener) {
            setEffect(0);
        }
        if (httpTaskListener instanceof DefaultEffectHttpListener) {
            setEffectState(1);
        }
        if (httpTaskListener instanceof HttpGroup.OnErrorListener) {
            this.onErrorListener = (HttpGroup.OnErrorListener) httpTaskListener;
        }
        if (httpTaskListener instanceof HttpGroup.OnStartListener) {
            this.onStartListener = (HttpGroup.OnStartListener) httpTaskListener;
        }
        if (httpTaskListener instanceof HttpGroup.OnCancelListener) {
            this.onCancelListener = (HttpGroup.OnCancelListener) httpTaskListener;
        }
        if (httpTaskListener instanceof HttpGroup.OnProgressListener) {
            this.onProgressListener = (HttpGroup.OnProgressListener) httpTaskListener;
        }
        if (httpTaskListener instanceof HttpGroup.OnEndListener) {
            this.onEndListener = (HttpGroup.OnEndListener) httpTaskListener;
        }
        if (httpTaskListener instanceof HttpGroup.OnReadyListener) {
            this.onReadyListener = (HttpGroup.OnReadyListener) httpTaskListener;
        }
        if (httpTaskListener instanceof HttpGroup.OnPauseListener) {
            this.onPauseListener = (HttpGroup.OnPauseListener) httpTaskListener;
        }
        if (httpTaskListener instanceof HttpGroup.OnJsonResponseEndLisener) {
            this.onJsonResponseEndLisener = (HttpGroup.OnJsonResponseEndLisener) httpTaskListener;
        }
        if (httpTaskListener instanceof HttpGroup.OnEventSourceListener) {
            this.onEventSourceListener = (HttpGroup.OnEventSourceListener) httpTaskListener;
        }
    }

    public void setLocalFileCache(boolean flag) {
        this.localFileCache = flag;
    }

    public void setLocalFileCacheTime(long value) {
        this.localFileCacheTime = value;
    }

    public void setLocalMemoryCache(boolean flag) {
        this.localMemoryCache = flag;
    }

    @Deprecated
    public void setMapParams(Map<String, String> map) {
        if (map == null) {
            return;
        }
        for (String text2 : map.keySet()) {
            putMapParams(text2, map.get(text2));
        }
    }

    public void setMd5(String text2) {
        this.md5 = text2;
    }

    public void setMetrics(Metrics metrics) {
        this.metrics = metrics;
    }

    public void setModeId(String text2) {
        this.mModeId = text2;
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        String text22 = TOKENS.get(this.mModeId);
        if (TextUtils.isEmpty(text22)) {
            return;
        }
        putMapParams("scalp", text22);
    }

    public void setMoreParams(Map<String, Object> map) {
        this.moreParams = map;
    }

    public void setNeedEncrypt(boolean flag) {
        this.mNeedAgainEncrypt = flag;
    }

    public void setNeedExtraStatisticParam(boolean flag) {
        this.needExtraStatisticParam = flag;
    }

    public void setNeedGlobalInitialization(boolean flag) {
        this.needGlobalInitialization = flag;
    }

    public void setNeedLoal(boolean flag) {
        this.needLoal = flag;
    }

    public void setNeedRetryOnBusinessLayer(boolean flag) {
        this.needRetryOnBusinessLayer = flag;
    }

    public void setNeedRetryOnNetworkLayer(boolean flag) {
        this.needRetryOnNetworkLayer = flag;
    }

    public void setNeedShareImage(boolean flag) {
        this.needShareImage = flag;
    }

    public void setNeedSignature(boolean flag) {
        this.needSignature = flag;
    }

    public void setNoAttempts(boolean flag) {
        this.noAttempts = flag;
    }

    public void setNotifyUser(boolean flag) {
        this.notifyUser = flag;
    }

    public void setNotifyUserWithExit(boolean flag) {
        this.notifyUserWithExit = flag;
    }

    public void setOnQueueCancelListener(JDGetWayQueueTools.OnQueueCancelListener onQueueCancelListener) {
        this.mOnQueueCancelListener = onQueueCancelListener;
    }

    public void setOnTouchEvent(boolean flag) {
        this.onTouchEvent = flag;
    }

    public void setPageId(String text2) {
        this.mPageId = text2;
    }

    public void setPost(boolean flag) {
        this.post = flag;
    }

    public void setPostRawBodyBytes(byte[] bytes) {
        this.postRawBodyBytes = bytes;
    }

    public void setPostRawBytes(byte[] bytes) {
        this.postRawBytes = bytes;
    }

    public void setPriority(int index) {
        this.priority = index;
    }

    public void setProgressBarRootLayout(ViewGroup viewGroup) {
        this.progressBarRootLayout = new WeakReference<>(viewGroup);
    }

    @Deprecated
    public void setReadTimeout(int index) {
        this.readTimeout = index;
    }

    @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.HttpSettingParams
    public void setReady(boolean flag) {
        this.isReady = flag;
    }

    public void setReferer(String text2) {
        this.referer = text2;
    }

    public void setRequestContentType(ContentType contentType) {
        this.requestContentType = contentType;
    }

    public void setRequestUrl(String text2) {
        this.mRequestUrl = text2;
        setUrl(text2);
    }

    public void setRetrieveInputStreamFlag(boolean flag) {
        this.retrieveInputStream = flag;
    }

    public void setSavePath(FileGuider fileGuider) {
        this.savePath = fileGuider;
    }

    public void setSecretKey(String text2) {
        this.secretKey = text2;
    }

    public void setShieldWindowPopEvents(boolean flag) {
        this.shieldWindowPopEvents = flag;
    }

    public void setShouldReturnStringResponse(boolean flag) {
        this.shouldReturnStringResponse = flag;
    }

    public void setShowDialogOnTopWindow(boolean flag) {
        this.showDialogOnTopWindow = flag;
    }

    public void setSignature(String text2) {
        this.signatureString = text2;
    }

    public void setSkipDefaultAcceptEncoding(boolean flag) {
        this.skipDefaultAcceptEncoding = flag;
    }

    public void setSoaDownloadTimeout(long value) {
        this.soaDownloadTimeout = value;
    }

    public void setStartCoreRequest(boolean flag) {
        this.isStartCoreRequest = flag;
    }

    public void setStartPosBreakpointTransmission(int index) {
        this.startPosBreakpointTransmission = index;
    }

    public void setSyncDownloadOnCurrentThread(boolean flag) {
        this.syncDownloadOnCurrentThread = flag;
    }

    public void setTopPriority(boolean flag) {
        this.isTopPriority = flag;
    }

    public void setType(int index) {
        this.type = index;
    }

    public void setUrl(String text2) {
        this.url = text2;
    }

    public void setUrlPath(String text2) {
        this.urlPath = text2;
    }

    public void setUseCompatibleMode(boolean flag) {
        this.useCompatibleMode = flag;
    }

    public void setUseCookies(boolean flag) {
        this.isUseCookies = flag;
    }

    public void setUseFastJsonParser(boolean flag) {
        this.isUseFastJsonParser = flag;
    }

    public void setUseHttps(boolean flag) {
        this.isUseHttps = flag;
    }

    public void setUseLocalCookies(boolean flag) {
        this.useLocalCookies = flag;
    }

    public void setUseUniformHeader(boolean flag) {
        this.useUniformHeader = flag;
    }

    public boolean shouldColorSign() {
        return (TextUtils.isEmpty(this.appId) || TextUtils.isEmpty(this.secretKey)) ? false : true;
    }

    public boolean shouldHandleCycleRisk() {
        return this.shouldHandleCycleRisk;
    }

    public boolean shouldShieldWindowPopEvents() {
        return this.shieldWindowPopEvents;
    }

    public boolean showDialogOnTopWindow() {
        return this.showDialogOnTopWindow;
    }

    @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.HttpSettingParams
    public void putJsonParam(String text2, Object obj) {
        if (this.jsonParams == null) {
            this.jsonParams = new JDJSONObject();
        }
        try {
            if (obj instanceof JSONObject) {
                obj = JDJSON.parseObject(obj.toString());
            } else if (obj instanceof JSONArray) {
                obj = JDJSON.parseArray(obj.toString());
            }
            this.jsonParams.put(text2, obj);
        } catch (JSONException error11) {
            if (OKLog.D) {
                OKLog.d("HttpGroup", "JSONException -->> ", error11);
            }
        }
    }

    public void setEffect(int index, long value) {
        this.effect = index;
        this.loadingDelayTime = value;
    }

    public void setJsonParams(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        try {
            this.jsonParams = JDJSON.parseObject(text2);
        } catch (Throwable unused) {
        }
    }

    @Deprecated
    public void setJsonParams(JSONObject json2) {
        if (json2 == null) {
            return;
        }
        try {
            this.jsonParams = JDJSON.parseObject(json2.toString());
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }
}
