package com.jingdong.jdsdk.network.toolbox;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.android.volley.utils.UrlUtil;
import com.facebook.imagepipeline.backends.okhttp3.ImgNetStatisticTool;
import com.facebook.imagepipeline.producers.DecodeProducer;
import com.jd.aips.verify.tracker.VerifyTracker;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONArray;
import com.jd.framework.json.JDJSONObject;
import com.jd.framework.network.JDNetworkResponse;
import com.jd.framework.network.error.JDError;
import com.jd.framework.network.toolbox.JDNetworkStatisticTool;
import com.jd.mall.kmp.openapp.OpenAppMonitorKeys;
import com.jd.mobile.image.exception.JDImageNetworkException;
import com.jd.sdk.language.MultiLanguageManager;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.app.mall.performance.PerformanceReporter;
import com.jingdong.app.util.image.assist.JDFailReason;
import com.jingdong.common.address.protocal.AddressConstants;
import com.jingdong.common.network.ExceptionReporterImpl;
import com.jingdong.common.runTimeConfig.ConfigUtil;
import com.jingdong.common.utils.CartDraUtil;
import com.jingdong.common.web.WebDebug;
import com.jingdong.common.web.WebHybridUtils;
import com.jingdong.jdexreport.JDExReportInterface;
import com.jingdong.jdexreport.broadcast.UserChangedListener;
import com.jingdong.jdexreport.einterface.ILanguageEnvProxy;
import com.jingdong.jdexreport.einterface.InitCommonInfo;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.cronet.NetworkQualityHelper;
import com.jingdong.jdsdk.depend.DependUtil;
import com.jingdong.jdsdk.login.LoginUserHelper;
import com.jingdong.jdsdk.network.dependency.IStatInfoConfig;
import com.jingdong.jdsdk.network.utils.HttpUtils;
import com.jingdong.jdsdk.network.utils.JDNetworkConstant;
import com.jingdong.jdsdk.network.utils.StatSharePreferenceUtil;
import com.jingdong.jdsdk.utils.NetUtils;
import com.jingdong.jdsdk.utils.ResolveException;
import com.jingdong.jdsdk.utils.SharedPreferencesUtil;
import com.jingdong.sdk.baseinfo.BaseInfo;
import com.jingdong.sdk.bmode.util.JDBModeUtils;
import com.jingdong.sdk.jdcrashreport.JdCrashReport;
import com.jingdong.sdk.jdhttpdns.config.Constant;
import com.jingdong.sdk.jdhttpdns.utils.StatisticTool;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.sdk.threadpool.ThreadManager;
import com.novoda.imageloader.core.bitmap.BitmapUtil;
import gq.d;
import gq.e;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.net.InetAddress;
import java.net.URL;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONObject;
import performance.jd.jdreportperformance.JDReportInterface;
import performance.jd.jdreportperformance.bizmonitor.BizMonitorParam;
import tv.danmaku.ijk.media.ext.report.ReportConstant;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/ExceptionReporter.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`GATEWAY_DECRYPT_ERROR`、`MAX_HOST_KEET_TIME`、`MIAOSHA_REMIND`、`NORMAL_REMIND`、`PHC_ERROR_CODE`、`TLS_HANDSHAKE_DATA`、`initTime`、`reportedNum`。
 *
 * <h3>成员方法（72 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>acceptProtocol</code></td><td>1</td></tr>
 * <tr><td>2</td><td>private</td><td><code>checkCodeCanReport</code></td><td>3</td></tr>
 * <tr><td>3</td><td>public</td><td><code>checkPerformOriginList</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>formatMillis</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getCurrentMicrosecond</code></td><td>0</td></tr>
 * <tr><td>6</td><td>private</td><td><code>getCurrentSeconds</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getIpByHost</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getLimitCnt</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getLimitInt</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getStackStringFromException</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getinitCommonInfo</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>init</code></td><td>2</td></tr>
 * <tr><td>14</td><td>public</td><td><code>getLanguage</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>getSiteId</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>onUserChanged</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>reportAEWData</code></td><td>2</td></tr>
 * <tr><td>18</td><td>public</td><td><code>reportApplicationInstallEvent</code></td><td>2</td></tr>
 * <tr><td>19</td><td>public</td><td><code>reportApplicationUpgradeEvent</code></td><td>5</td></tr>
 * <tr><td>20</td><td>public</td><td><code>reportBitmapException</code></td><td>3</td></tr>
 * <tr><td>21</td><td>public</td><td><code>reportCDNDowngradeData</code></td><td>8</td></tr>
 * <tr><td>22</td><td>public</td><td><code>reportCronetInvokeException</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>reportCronetSoLoadData</code></td><td>1</td></tr>
 * <tr><td>24</td><td>public</td><td><code>reportDeviceUUIDParamMta</code></td><td>0</td></tr>
 * <tr><td>25</td><td>public</td><td><code>reportDpgPicMta</code></td><td>1</td></tr>
 * <tr><td>26</td><td>public</td><td><code>reportDraFail</code></td><td>2</td></tr>
 * <tr><td>27</td><td>public</td><td><code>reportDuplicatePicException</code></td><td>1</td></tr>
 * <tr><td>28</td><td>public</td><td><code>reportExceptionToBugly</code></td><td>1</td></tr>
 * <tr><td>29</td><td>public</td><td><code>reportFlowData</code></td><td>1</td></tr>
 * <tr><td>30</td><td>public</td><td><code>reportFrescoClearTextRequest</code></td><td>1</td></tr>
 * <tr><td>31</td><td>public</td><td><code>reportGateWayDecryptError</code></td><td>2</td></tr>
 * <tr><td>32</td><td>public</td><td><code>reportGetQueryParameterException</code></td><td>2</td></tr>
 * <tr><td>33</td><td>public</td><td><code>reportHttp2PingTimeoutException</code></td><td>2</td></tr>
 * <tr><td>34</td><td>public</td><td><code>reportHttpException</code></td><td>4</td></tr>
 * <tr><td>35</td><td>public</td><td><code>reportHttpsErrorToServer</code></td><td>3</td></tr>
 * <tr><td>36</td><td>public</td><td><code>reportImage</code></td><td>1</td></tr>
 * <tr><td>37</td><td>private</td><td><code>getScale</code></td><td>2</td></tr>
 * <tr><td>38</td><td>public</td><td><code>reportJDGuardExceptionData</code></td><td>4</td></tr>
 * <tr><td>39</td><td>public</td><td><code>reportJmaExceptionData</code></td><td>4</td></tr>
 * <tr><td>40</td><td>public</td><td><code>reportKeyShareException</code></td><td>4</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 32 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ExceptionReporter extends JDNetworkConstant {
    public static final String GATEWAY_DECRYPT_ERROR = "819";
    public static final long MAX_HOST_KEET_TIME = 60000;
    public static final String MIAOSHA_REMIND = "913";
    public static final String NORMAL_REMIND = "914";
    public static final String PHC_ERROR_CODE = "915";
    private static final String TAG = "ExceptionReporter";
    public static final String TLS_HANDSHAKE_DATA = "817";
    private static ExtraComponentInitializer extraComponentInitializer;
    private static InitCommonInfo initCommonInfo;
    private HttpSetting mHttpSetting;
    private static ExecutorService sExecutorService = Executors.newFixedThreadPool(2);
    private static ConcurrentHashMap<String, HostEntity> hostHashMap = new ConcurrentHashMap<>();
    private static JDJSONArray performOriginList = null;
    private static ExecutorService tlsReportService = Executors.newFixedThreadPool(1);
    private static ConcurrentHashMap<String, LimitEntity> limits = new ConcurrentHashMap<>();

    public interface ExtraComponentInitializer {
        InitCommonInfo init();
    }

    static class HostEntity {

        /* JADX INFO: renamed from: ip, reason: collision with root package name */
        String f40391ip;
        long time;

        HostEntity() {
        }
    }

    static class LimitEntity {
        public long initTime;
        public int reportedNum;

        LimitEntity() {
        }
    }

    public ExceptionReporter() {
    }

    public static void acceptProtocol(boolean flag) {
    }

    private static boolean checkCodeCanReport(Context context, HashMap<String, String> map) {
        if (getLimitCnt(context) <= 0 || !map.containsKey("errCode")) {
            return false;
        }
        String text2 = map.get("errCode");
        if (!limits.containsKey(text2)) {
            LimitEntity limitEntity = new LimitEntity();
            limitEntity.initTime = getCurrentSeconds();
            limitEntity.reportedNum = 1;
            limits.put(text2, limitEntity);
            return true;
        }
        LimitEntity limitEntity2 = limits.get(text2);
        if (getCurrentSeconds() - limitEntity2.initTime >= getLimitInt(context)) {
            limitEntity2.initTime = getCurrentSeconds();
            return true;
        }
        if (limitEntity2.reportedNum >= getLimitCnt(context)) {
            return false;
        }
        limitEntity2.reportedNum++;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean checkPerformOriginList(String text2) {
        if (TextUtils.equals("1", JDMobileConfig.getInstance().getConfig("JDImage", "perform", "originAll"))) {
            return true;
        }
        try {
            if (performOriginList == null) {
                String config = JDMobileConfig.getInstance().getConfig("JDImage", "perform", "performOriginList");
                performOriginList = !TextUtils.isEmpty(config) ? JDJSON.parseArray(config) : new JDJSONArray();
            }
            JDJSONArray jDJSONArray = performOriginList;
            if (jDJSONArray != null) {
                return jDJSONArray.contains(text2);
            }
            return false;
        } catch (Exception unused) {
            performOriginList = new JDJSONArray();
            return false;
        }
    }

    public static String formatMillis(long value) {
        return String.format("%.6f", Double.valueOf(value / 1000.0d));
    }

    public static String getCurrentMicrosecond() {
        return formatMillis(System.currentTimeMillis());
    }

    private static long getCurrentSeconds() {
        return System.currentTimeMillis() / 1000;
    }

    public static String getIpByHost(final String text2) {
        try {
            if (TextUtils.isEmpty(text2)) {
                return "";
            }
            HostEntity hostEntity = hostHashMap.get(text2);
            if (hostEntity != null && System.currentTimeMillis() - hostEntity.time < 60000) {
                return hostEntity.f40391ip;
            }
            sExecutorService.submit(new Runnable() { // from class: com.jingdong.jdsdk.network.toolbox.a
                @Override // java.lang.Runnable
                public final void run() {
                    ExceptionReporter.lambda$getIpByHost$0(text2);
                }
            });
            return "";
        } catch (Throwable unused) {
        }
    }

    public static long getLimitCnt(Context context) {
        return JDExReportInterface.getLimitCnt(context);
    }

    public static long getLimitInt(Context context) {
        return JDExReportInterface.getLimitInt(context);
    }

    public static String getStackStringFromException(Throwable error22) throws Throwable {
        PrintWriter printWriter;
        if (error22 == null) {
            return "null message";
        }
        StringWriter stringWriter = null;
        try {
            StringWriter stringWriter2 = new StringWriter();
            try {
                printWriter = new PrintWriter((Writer) stringWriter2, true);
                try {
                    error22.printStackTrace(printWriter);
                    String string = stringWriter2.getBuffer().toString();
                    try {
                        stringWriter2.close();
                    } catch (Exception unused) {
                    }
                    try {
                        printWriter.close();
                    } catch (Exception unused2) {
                    }
                    return string;
                } catch (Exception unused3) {
                    stringWriter = stringWriter2;
                    if (stringWriter != null) {
                        try {
                            stringWriter.close();
                        } catch (Exception unused4) {
                        }
                    }
                    if (printWriter == null) {
                        return "null message";
                    }
                    try {
                        printWriter.close();
                        return "null message";
                    } catch (Exception unused5) {
                        return "null message";
                    }
                } catch (Throwable error3) {
                    error2 = error3;
                    stringWriter = stringWriter2;
                    if (stringWriter != null) {
                        try {
                            stringWriter.close();
                        } catch (Exception unused6) {
                        }
                    }
                    if (printWriter == null) {
                        throw error2;
                    }
                    try {
                        printWriter.close();
                        throw error2;
                    } catch (Exception unused7) {
                        throw error2;
                    }
                }
            } catch (Exception unused8) {
                printWriter = null;
            } catch (Throwable error4) {
                error2 = error4;
                printWriter = null;
            }
        } catch (Exception unused9) {
            printWriter = null;
        } catch (Throwable error5) {
            error2 = error5;
            printWriter = null;
        }
    }

    public static synchronized InitCommonInfo getinitCommonInfo() {
        ExtraComponentInitializer extraComponentInitializer2;
        try {
            if (extraComponentInitializer == null && TextUtils.equals(JDMobileConfig.getInstance().getConfig("performanceReporter", "launchOptimize", "key", "0"), "1")) {
                acceptProtocol(true);
                init(JdSdk.getInstance().getApplicationContext(), new ExceptionReporterImpl());
            }
            if (initCommonInfo == null && (extraComponentInitializer2 = extraComponentInitializer) != null) {
                initCommonInfo = extraComponentInitializer2.init();
            }
        } catch (Throwable error22) {
            throw error22;
        }
        return initCommonInfo;
    }

    public static void init(Context context, ExtraComponentInitializer extraComponentInitializer2) {
        if (PerformanceReporter.isClose() || JDMobileConfig.getInstance().getConfig("performanceReporter", "x-ep", "key", "1").equals("0")) {
            return;
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        extraComponentInitializer = extraComponentInitializer2;
        JDExReportInterface.setShowLog(JdSdk.getInstance().getBuildConfigDebug());
        JDExReportInterface.setLanguage(new ILanguageEnvProxy() { // from class: com.jingdong.jdsdk.network.toolbox.ExceptionReporter.4
            @Override // com.jingdong.jdexreport.einterface.ILanguageEnvProxy
            public String getLanguage() {
                return MultiLanguageManager.getInstance().getCurrentLanguage().getAlias();
            }

            @Override // com.jingdong.jdexreport.einterface.ILanguageEnvProxy
            public String getSiteId() {
                return MultiLanguageManager.getInstance().getCurrentSite();
            }
        });
        JDExReportInterface.init(context, getinitCommonInfo());
        JDExReportInterface.setUseChangedListener(new UserChangedListener() { // from class: com.jingdong.jdsdk.network.toolbox.ExceptionReporter.5
            @Override // com.jingdong.jdexreport.broadcast.UserChangedListener
            public String onUserChanged() {
                return LoginUserHelper.getInstance().getLoginUser().getLoginUserName();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getIpByHost$0(String text2) {
        try {
            List listAsList = Arrays.asList(InetAddress.getAllByName(text2));
            if (listAsList.isEmpty()) {
                return;
            }
            HostEntity hostEntity = new HostEntity();
            hostEntity.f40391ip = new JSONArray((Collection) listAsList).toString();
            hostEntity.time = System.currentTimeMillis();
            hostHashMap.put(text2, hostEntity);
        } catch (Throwable error22) {
            if (OKLog.D) {
                OKLog.e("dnsLookup:" + error22.getMessage(), new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$reportOpenAppJumpException$1(String text2, String text22, String text3) {
        try {
            HashMap map = new HashMap();
            map.put("errCode", "960");
            map.put("function", text2);
            if (!TextUtils.isEmpty(text22)) {
                map.put("errMsg", "url: " + text22);
            }
            if (!TextUtils.isEmpty(text3)) {
                map.put("exception", text3);
            }
            map.put("occurTime", getCurrentMicrosecond());
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "3");
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Exception error11) {
            if (OKLog.E) {
                OKLog.e(TAG, error11);
            }
        }
        if (WebDebug.report) {
            WebDebug.log("openapp", "function:" + text2 + "--url:" + text22 + "--err:" + text3);
        }
    }

    public static void reportAEWData(String text2, String text22) {
        try {
            HashMap map = new HashMap();
            map.put("function", text2);
            map.put("errMsg", text22);
            map.put("occurTime", getCurrentMicrosecond());
            map.put("errCode", JDNetworkConstant.PRIVATE_PROTOCOL_AWE);
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "1");
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Exception error11) {
            if (OKLog.E) {
                OKLog.e(TAG, error11);
            }
        }
    }

    public static void reportApplicationInstallEvent(String text2, String text22) {
        try {
            HashMap map = new HashMap();
            map.put("function", "");
            map.put("url", text2);
            map.put("errCode", JDNetworkConstant.INSTALL_ERRCODE);
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "3");
            map.put("occurTime", getCurrentMicrosecond());
            map.put("errMsg", text22);
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable error22) {
            if (OKLog.E) {
                OKLog.e(TAG, error22);
            }
        }
    }

    public static void reportApplicationUpgradeEvent(String text2, String text22, String text3, String text4, String text5) {
        reportApplicationUpgradeEvent(text2, text22, text3, text4, text5, "", "");
    }

    public static final void reportBitmapException(String text2, JDFailReason jDFailReason, String text22) {
        reportBitmapException(text2, jDFailReason, text22, -1);
    }

    public static void reportCDNDowngradeData(String text2, String text22, String text3, boolean flag, int index, String text4, String text5, String text6) {
        try {
            JSONObject json2 = new JSONObject();
            json2.put("success", text22);
            json2.put(VerifyTracker.KEY_TIMES, index);
            json2.put("useDefault", flag);
            json2.put("hostname", text3);
            json2.put("origin", text4);
            HashMap map = new HashMap();
            map.put("url", text2);
            map.put("errCode", "828");
            map.put("exception", json2.toString());
            map.put("reserved1", text5);
            map.put("reserved2", text6);
            map.put("occurTime", getCurrentMicrosecond());
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "2");
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable unused) {
        }
    }

    public static void reportCronetInvokeException(long value) {
        try {
            HashMap map = new HashMap();
            map.put("errNum", String.valueOf(value));
            map.put("occurTime", getCurrentMicrosecond());
            map.put("errCode", JDNetworkConstant.PRIVATE_PROTOCOL_INVOKE_TIMEOUT);
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "1");
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }

    public static void reportCronetSoLoadData(long value) {
        try {
            if (PerformanceReporter.getIsNeedReport(JdSdk.getInstance().getApplicationContext(), "8", "7")) {
                HashMap map = new HashMap();
                map.put(ReportConstant.CommonInfo.TYPE_ID, "8");
                map.put(ReportConstant.CommonInfo.CH_ID, "7");
                map.put("occurTime", new DecimalFormat("0.000000").format(System.currentTimeMillis() / 1000));
                map.put("loadTime", String.valueOf(value));
                PerformanceReporter.reportData((HashMap<String, String>) map);
            }
        } catch (Throwable error22) {
            error22.printStackTrace();
        }
    }

    public static final void reportDeviceUUIDParamMta() {
        try {
            String oaid = BaseInfo.getOAID();
            String text2 = BaseInfo.getOAIDStatus() ? "sup" : "unsup";
            if (SharedPreferencesUtil.getBoolean("base-info-oaid-reported-stat", false)) {
                return;
            }
            HashMap map = new HashMap();
            map.put("errCode", BitmapUtil.DPG_REPORT_ERRCODE);
            map.put("function", "oaid-stat");
            map.put("occurTime", getCurrentMicrosecond());
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "3");
            map.put("reserved1", oaid);
            map.put("reserved2", text2);
            map.put("reserved3", BaseInfo.getDeviceManufacture());
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
            SharedPreferencesUtil.putBoolean("base-info-oaid-reported-stat", true);
        } catch (Throwable error22) {
            if (OKLog.E) {
                OKLog.e(TAG, error22);
            }
        }
    }

    public static final void reportDpgPicMta(String text2) {
    }

    public static void reportDraFail(String text2, String text22) {
        try {
            HashMap map = new HashMap();
            map.put("errCode", "836");
            map.put("errMsg", text2);
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "2");
            map.put("function", "dra_channel_exception");
            map.put("exception", text22);
            map.put("occurTime", getCurrentMicrosecond());
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable unused) {
        }
    }

    public static final void reportDuplicatePicException(String text2) {
        try {
            HashMap map = new HashMap();
            map.put("function", "duplicatePic");
            map.put("url", text2);
            map.put(CartDraUtil.DRA_KEY_PARAM, "");
            map.put("httpResp", "0");
            map.put("errCode", "801");
            map.put("verifyCode", "");
            map.put("exception", "");
            map.put("occurTime", getCurrentMicrosecond());
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "1");
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable error22) {
            if (OKLog.E) {
                OKLog.e(TAG, error22);
            }
        }
    }

    public static void reportExceptionToBugly(Throwable error22) {
        if (error22 != null) {
            JdCrashReport.postCaughtException(error22);
        }
    }

    public static void reportFlowData(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("specialFlag", "1");
            map.put("httpResp", "0");
            map.put("errCode", JDNetworkConstant.TRAFFIC_FLOW_ERRCODE);
            map.put("errMsg", text2);
            map.put("verifyCode", "");
            map.put("occurTime", getCurrentMicrosecond());
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "3");
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable error22) {
            if (OKLog.E) {
                OKLog.e(TAG, error22);
            }
        }
    }

    public static void reportFrescoClearTextRequest(String text2) {
        try {
            HashMap map = new HashMap();
            map.put("errCode", "816");
            map.put("url", text2);
            map.put("function", IStatInfoConfig.KEY_CLEARTEXT);
            map.put("occurTime", getCurrentMicrosecond());
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "3");
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable error22) {
            if (OKLog.E) {
                OKLog.e(TAG, error22);
            }
        }
    }

    public static void reportGateWayDecryptError(String text2, String text22) {
        try {
            HashMap map = new HashMap();
            map.put("errCode", GATEWAY_DECRYPT_ERROR);
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "2");
            if (!TextUtils.isEmpty(text2)) {
                map.put("function", text2);
            }
            if (!TextUtils.isEmpty(text22)) {
                map.put("url", text22);
            }
            map.put("occurTime", getCurrentMicrosecond());
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable error22) {
            if (OKLog.E) {
                OKLog.e(TAG, error22);
            }
        }
    }

    public static void reportGetQueryParameterException(Uri uri, String text2) {
        try {
            HashMap map = new HashMap();
            map.put("errCode", "960");
            map.put("function", "OpenappGetQueryParamsError");
            map.put("errMsg", text2);
            map.put("url", uri.toString());
            map.put("occurTime", getCurrentMicrosecond());
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "3");
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Exception unused) {
        }
    }

    public static void reportHttp2PingTimeoutException(String text2, String text22) {
        try {
            HashMap map = new HashMap();
            map.put("host", text2);
            map.put(OpenAppMonitorKeys.REPORT_PROTOCOL, text22);
            map.put("occurTime", getCurrentMicrosecond());
            map.put("errCode", JDNetworkConstant.HTTP2_PING_TIMEOUT_ERRCODE);
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "1");
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Exception error11) {
            if (OKLog.E) {
                OKLog.e(TAG, error11);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0317  */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    public static void reportHttpException(String text2, HttpSetting httpSetting, HttpError httpError, String text22) {
        String text3;
        String text4;
        JDError jDError;
        JDNetworkResponse jDNetworkResponse;
        String string;
        Map<String, String> header;
        if (OKLog.D) {
            OKLog.d(TAG, "reportHttpException:id：" + httpSetting.getId() + ",errorCode: " + text22 + ",exception:" + httpError.getException() + ",JsonCode:" + httpError.getJsonCode());
        }
        try {
            HashMap map = new HashMap();
            map.put("function", httpSetting.getMtaFunctionId());
            if (TextUtils.isEmpty(text2)) {
                text2 = httpSetting.getUrl() == null ? "" : httpSetting.getUrl();
            }
            map.put("url", text2);
            map.put(CartDraUtil.DRA_KEY_PARAM, httpSetting.getParamCacheKey());
            map.put("httpResp", String.valueOf(httpError.getResponseCode()));
            map.put("errCode", text22);
            map.put("verifyCode", "" + httpError.getValidDataErrorCode());
            if (httpError.getHttpResponse() != null) {
                HttpResponse httpResponse = httpError.getHttpResponse();
                if (!TextUtils.isEmpty(httpResponse.getString())) {
                    map.put("exception", httpResponse.getString());
                }
                map.put("errMsg", String.valueOf(httpError.getJsonCode()));
            } else if (httpError.getException() != null) {
                map.put("errMsg", httpError.getException().getCause() != null ? httpError.getException().getCause().getClass().getName() : "");
            }
            if (httpError.getException() != null && httpError.getException().getCause() != null && !TextUtils.isEmpty(httpError.getException().getCause().getMessage())) {
                map.put("exception", httpError.getException().getCause().getMessage());
            }
            if (httpError.getException() instanceof JDError) {
                JDError jDError2 = (JDError) httpError.getException();
                JDNetworkResponse jDNetworkResponse2 = jDError2.networkResponse;
                if (jDNetworkResponse2 != null && !TextUtils.isEmpty(jDNetworkResponse2.responseStr)) {
                    map.put("exception", jDError2.networkResponse.responseStr);
                }
                map.put("specialFlag", jDError2.isDowngradeError() ? "0" : "1");
            }
            map.put("reserved2", ResolveException.resolve(httpError.getException()));
            map.put("reserved3", ("requestId=" + httpSetting.getId()) + "&isInDebugMode=" + be0.a.o());
            map.put("occurTime", getCurrentMicrosecond());
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "1");
            try {
                map.put("reserved1", getIpByHost(new URL(text2).getHost()));
            } catch (Exception unused) {
            }
            if (TextUtils.equals(text22, "901")) {
                HttpResponse httpResponse2 = httpError.getHttpResponse();
                String text5 = null;
                if (httpResponse2 == null || (header = httpResponse2.getHeader()) == null || header.isEmpty()) {
                    text3 = null;
                    text4 = null;
                } else {
                    String headerFieldIgnoreCase = HttpUtils.getHeaderFieldIgnoreCase(header, HttpConstant.HEADER_KEY_REQUEST_ID);
                    if (!TextUtils.isEmpty(headerFieldIgnoreCase)) {
                        map.put("reserved4", headerFieldIgnoreCase);
                    }
                    String headerFieldIgnoreCase2 = HttpUtils.getHeaderFieldIgnoreCase(header, HttpConstant.HEADER_KEY_XLAAS);
                    if (!TextUtils.isEmpty(headerFieldIgnoreCase2)) {
                        Map<String, String> mapForm2Map = UrlUtil.form2Map(headerFieldIgnoreCase2);
                        if (!mapForm2Map.isEmpty() && mapForm2Map.containsKey("id")) {
                            text5 = mapForm2Map.get("id");
                            map.put("reserved5", text5);
                        }
                    }
                    String headerFieldIgnoreCase3 = HttpUtils.getHeaderFieldIgnoreCase(header, HttpConstant.HEADER_KEY_X_ARCH_VERSION);
                    if (!TextUtils.isEmpty(headerFieldIgnoreCase3)) {
                        map.put("reserved6", headerFieldIgnoreCase3);
                    }
                    text4 = headerFieldIgnoreCase3;
                    text3 = text5;
                    text5 = headerFieldIgnoreCase;
                }
                try {
                    HashMap map2 = new HashMap();
                    map2.put("functionId", httpSetting.getFunctionId());
                    map2.put("bizCode", String.valueOf(httpError.getJsonCode()));
                    if (!TextUtils.isEmpty(text5)) {
                        map2.put(AddressConstants.KEY_MAP_PARAM_REQ_ID, text5);
                    }
                    if (!TextUtils.isEmpty(text3)) {
                        map2.put("traceId", text3);
                    }
                    if (!TextUtils.isEmpty(text4)) {
                        map2.put(HttpConstant.HEADER_KEY_X_ARCH_VERSION, text4);
                    }
                    map2.put("url", httpSetting.getUrl());
                    map2.put(CartDraUtil.DRA_KEY_PARAM, httpSetting.getJsonParamsString());
                    HttpResponse httpResponse3 = httpError.getHttpResponse();
                    if (httpResponse3 == null || TextUtils.isEmpty(httpResponse3.getString())) {
                        if (httpError.getException() != null && httpError.getException().getCause() != null && !TextUtils.isEmpty(httpError.getException().getCause().getMessage())) {
                            map2.put("exceptionInfo", httpError.getException().getCause().getMessage());
                        }
                        if (!(httpError.getException() instanceof JDError) || (jDNetworkResponse = (jDError = (JDError) httpError.getException()).networkResponse) == null || TextUtils.isEmpty(jDNetworkResponse.responseStr)) {
                            BizMonitorParam bizMonitorParam = new BizMonitorParam();
                            bizMonitorParam.bizId = "432";
                            bizMonitorParam.eventName = "gateway_bizcode_error";
                            PerformanceReporter.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, (HashMap<String, String>) map2);
                        } else {
                            string = jDError.networkResponse.responseStr;
                        }
                        if (OKLog.E) {
                            OKLog.e(TAG, error2);
                        }
                    }
                    string = httpResponse3.getString();
                    map2.put("exceptionInfo", string);
                    BizMonitorParam bizMonitorParam2 = new BizMonitorParam();
                    bizMonitorParam2.bizId = "432";
                    bizMonitorParam2.eventName = "gateway_bizcode_error";
                    PerformanceReporter.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam2, (HashMap<String, String>) map2);
                } catch (Throwable error22) {
                    if (OKLog.D) {
                        OKLog.e("reportPerformanceData", "慢请求上报异常: " + error22);
                    }
                }
            }
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable error3) {
            if (OKLog.E) {
                OKLog.e(TAG, error3);
            }
        }
    }

    public static void reportHttpsErrorToServer(String text2, HttpSetting httpSetting, Throwable error22) {
        try {
            HashMap map = new HashMap();
            map.put("function", httpSetting.getFunctionId());
            if (TextUtils.isEmpty(text2)) {
                text2 = httpSetting.getUrl();
            }
            String name = "";
            if (TextUtils.isEmpty(text2)) {
                text2 = "";
            }
            map.put("url", text2);
            map.put(CartDraUtil.DRA_KEY_PARAM, httpSetting.getJsonParamsString());
            map.put("exception", ResolveException.resolve(error22));
            map.put("occurTime", getCurrentMicrosecond());
            map.put("errCode", JDNetworkConstant.HTTPS_REQUEST_EXP_ERRCODE);
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "1");
            if (error22 != null && error22.getCause() != null) {
                name = error22.getCause().getClass().getName();
            }
            map.put("errMsg", name);
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Exception unused) {
        }
    }

    public static final void reportImage(final error6 eVar) {
        sExecutorService.execute(new Runnable() { // from class: com.jingdong.jdsdk.network.toolbox.ExceptionReporter.3
            private String getScale(int index, int index12) {
                if (index12 <= 0) {
                    return "0";
                }
                try {
                    return String.format(Locale.getDefault(), "%.0f", Float.valueOf((index * 10.0f) / index12));
                } catch (Exception unused) {
                    return "0";
                }
            }

            /* JADX WARN: Code duplicated, block: B:18:0x00cb A[Catch: all -> 0x034c, TRY_LEAVE, TryCatch #1 {all -> 0x034c, blocks: (B:3:0x0008, B:6:0x000d, B:9:0x002b, B:11:0x0031, B:14:0x0076, B:16:0x007f, B:17:0x00c2, B:15:0x007c, B:18:0x00cb, B:21:0x00dc, B:23:0x00e2, B:26:0x0126, B:28:0x012c, B:30:0x0132, B:32:0x0141, B:33:0x0150, B:35:0x015e, B:37:0x016a, B:40:0x017b, B:42:0x0181, B:44:0x0190, B:48:0x0199, B:50:0x01a9, B:54:0x01b4, B:57:0x01cd, B:59:0x01d3, B:60:0x01e5, B:62:0x01f6, B:56:0x01c8, B:63:0x01ff, B:65:0x0208, B:67:0x020e, B:69:0x0262, B:70:0x0274, B:71:0x027a, B:73:0x0283, B:75:0x0289, B:76:0x0323, B:78:0x032c, B:80:0x0332), top: B:85:0x0008, inners: #0 }] */
            /* JADX WARN: Code duplicated, block: B:21:0x00dc A[Catch: all -> 0x034c, TRY_ENTER, TryCatch #1 {all -> 0x034c, blocks: (B:3:0x0008, B:6:0x000d, B:9:0x002b, B:11:0x0031, B:14:0x0076, B:16:0x007f, B:17:0x00c2, B:15:0x007c, B:18:0x00cb, B:21:0x00dc, B:23:0x00e2, B:26:0x0126, B:28:0x012c, B:30:0x0132, B:32:0x0141, B:33:0x0150, B:35:0x015e, B:37:0x016a, B:40:0x017b, B:42:0x0181, B:44:0x0190, B:48:0x0199, B:50:0x01a9, B:54:0x01b4, B:57:0x01cd, B:59:0x01d3, B:60:0x01e5, B:62:0x01f6, B:56:0x01c8, B:63:0x01ff, B:65:0x0208, B:67:0x020e, B:69:0x0262, B:70:0x0274, B:71:0x027a, B:73:0x0283, B:75:0x0289, B:76:0x0323, B:78:0x032c, B:80:0x0332), top: B:85:0x0008, inners: #0 }] */
            /* JADX WARN: Code duplicated, block: B:23:0x00e2 A[Catch: all -> 0x034c, TRY_LEAVE, TryCatch #1 {all -> 0x034c, blocks: (B:3:0x0008, B:6:0x000d, B:9:0x002b, B:11:0x0031, B:14:0x0076, B:16:0x007f, B:17:0x00c2, B:15:0x007c, B:18:0x00cb, B:21:0x00dc, B:23:0x00e2, B:26:0x0126, B:28:0x012c, B:30:0x0132, B:32:0x0141, B:33:0x0150, B:35:0x015e, B:37:0x016a, B:40:0x017b, B:42:0x0181, B:44:0x0190, B:48:0x0199, B:50:0x01a9, B:54:0x01b4, B:57:0x01cd, B:59:0x01d3, B:60:0x01e5, B:62:0x01f6, B:56:0x01c8, B:63:0x01ff, B:65:0x0208, B:67:0x020e, B:69:0x0262, B:70:0x0274, B:71:0x027a, B:73:0x0283, B:75:0x0289, B:76:0x0323, B:78:0x032c, B:80:0x0332), top: B:85:0x0008, inners: #0 }] */
            /* JADX WARN: Code duplicated, block: B:35:0x015e A[Catch: all -> 0x034c, TryCatch #1 {all -> 0x034c, blocks: (B:3:0x0008, B:6:0x000d, B:9:0x002b, B:11:0x0031, B:14:0x0076, B:16:0x007f, B:17:0x00c2, B:15:0x007c, B:18:0x00cb, B:21:0x00dc, B:23:0x00e2, B:26:0x0126, B:28:0x012c, B:30:0x0132, B:32:0x0141, B:33:0x0150, B:35:0x015e, B:37:0x016a, B:40:0x017b, B:42:0x0181, B:44:0x0190, B:48:0x0199, B:50:0x01a9, B:54:0x01b4, B:57:0x01cd, B:59:0x01d3, B:60:0x01e5, B:62:0x01f6, B:56:0x01c8, B:63:0x01ff, B:65:0x0208, B:67:0x020e, B:69:0x0262, B:70:0x0274, B:71:0x027a, B:73:0x0283, B:75:0x0289, B:76:0x0323, B:78:0x032c, B:80:0x0332), top: B:85:0x0008, inners: #0 }] */
            /* JADX WARN: Code duplicated, block: B:44:0x0190 A[Catch: Exception -> 0x0195, all -> 0x034c, TryCatch #0 {Exception -> 0x0195, blocks: (B:42:0x0181, B:44:0x0190, B:48:0x0199, B:50:0x01a9, B:54:0x01b4), top: B:83:0x0181, outer: #1 }] */
            /* JADX WARN: Code duplicated, block: B:47:0x0197  */
            /* JADX WARN: Code duplicated, block: B:50:0x01a9 A[Catch: Exception -> 0x0195, all -> 0x034c, TryCatch #0 {Exception -> 0x0195, blocks: (B:42:0x0181, B:44:0x0190, B:48:0x0199, B:50:0x01a9, B:54:0x01b4), top: B:83:0x0181, outer: #1 }] */
            /* JADX WARN: Code duplicated, block: B:51:0x01ae  */
            /* JADX WARN: Code duplicated, block: B:54:0x01b4 A[Catch: Exception -> 0x0195, all -> 0x034c, TRY_LEAVE, TryCatch #0 {Exception -> 0x0195, blocks: (B:42:0x0181, B:44:0x0190, B:48:0x0199, B:50:0x01a9, B:54:0x01b4), top: B:83:0x0181, outer: #1 }] */
            /* JADX WARN: Code duplicated, block: B:57:0x01cd A[Catch: all -> 0x034c, TryCatch #1 {all -> 0x034c, blocks: (B:3:0x0008, B:6:0x000d, B:9:0x002b, B:11:0x0031, B:14:0x0076, B:16:0x007f, B:17:0x00c2, B:15:0x007c, B:18:0x00cb, B:21:0x00dc, B:23:0x00e2, B:26:0x0126, B:28:0x012c, B:30:0x0132, B:32:0x0141, B:33:0x0150, B:35:0x015e, B:37:0x016a, B:40:0x017b, B:42:0x0181, B:44:0x0190, B:48:0x0199, B:50:0x01a9, B:54:0x01b4, B:57:0x01cd, B:59:0x01d3, B:60:0x01e5, B:62:0x01f6, B:56:0x01c8, B:63:0x01ff, B:65:0x0208, B:67:0x020e, B:69:0x0262, B:70:0x0274, B:71:0x027a, B:73:0x0283, B:75:0x0289, B:76:0x0323, B:78:0x032c, B:80:0x0332), top: B:85:0x0008, inners: #0 }] */
            /* JADX WARN: Code duplicated, block: B:59:0x01d3 A[Catch: all -> 0x034c, TryCatch #1 {all -> 0x034c, blocks: (B:3:0x0008, B:6:0x000d, B:9:0x002b, B:11:0x0031, B:14:0x0076, B:16:0x007f, B:17:0x00c2, B:15:0x007c, B:18:0x00cb, B:21:0x00dc, B:23:0x00e2, B:26:0x0126, B:28:0x012c, B:30:0x0132, B:32:0x0141, B:33:0x0150, B:35:0x015e, B:37:0x016a, B:40:0x017b, B:42:0x0181, B:44:0x0190, B:48:0x0199, B:50:0x01a9, B:54:0x01b4, B:57:0x01cd, B:59:0x01d3, B:60:0x01e5, B:62:0x01f6, B:56:0x01c8, B:63:0x01ff, B:65:0x0208, B:67:0x020e, B:69:0x0262, B:70:0x0274, B:71:0x027a, B:73:0x0283, B:75:0x0289, B:76:0x0323, B:78:0x032c, B:80:0x0332), top: B:85:0x0008, inners: #0 }] */
            /* JADX WARN: Code duplicated, block: B:62:0x01f6 A[Catch: all -> 0x034c, TryCatch #1 {all -> 0x034c, blocks: (B:3:0x0008, B:6:0x000d, B:9:0x002b, B:11:0x0031, B:14:0x0076, B:16:0x007f, B:17:0x00c2, B:15:0x007c, B:18:0x00cb, B:21:0x00dc, B:23:0x00e2, B:26:0x0126, B:28:0x012c, B:30:0x0132, B:32:0x0141, B:33:0x0150, B:35:0x015e, B:37:0x016a, B:40:0x017b, B:42:0x0181, B:44:0x0190, B:48:0x0199, B:50:0x01a9, B:54:0x01b4, B:57:0x01cd, B:59:0x01d3, B:60:0x01e5, B:62:0x01f6, B:56:0x01c8, B:63:0x01ff, B:65:0x0208, B:67:0x020e, B:69:0x0262, B:70:0x0274, B:71:0x027a, B:73:0x0283, B:75:0x0289, B:76:0x0323, B:78:0x032c, B:80:0x0332), top: B:85:0x0008, inners: #0 }] */
            /* JADX WARN: Code duplicated, block: B:65:0x0208 A[Catch: all -> 0x034c, TryCatch #1 {all -> 0x034c, blocks: (B:3:0x0008, B:6:0x000d, B:9:0x002b, B:11:0x0031, B:14:0x0076, B:16:0x007f, B:17:0x00c2, B:15:0x007c, B:18:0x00cb, B:21:0x00dc, B:23:0x00e2, B:26:0x0126, B:28:0x012c, B:30:0x0132, B:32:0x0141, B:33:0x0150, B:35:0x015e, B:37:0x016a, B:40:0x017b, B:42:0x0181, B:44:0x0190, B:48:0x0199, B:50:0x01a9, B:54:0x01b4, B:57:0x01cd, B:59:0x01d3, B:60:0x01e5, B:62:0x01f6, B:56:0x01c8, B:63:0x01ff, B:65:0x0208, B:67:0x020e, B:69:0x0262, B:70:0x0274, B:71:0x027a, B:73:0x0283, B:75:0x0289, B:76:0x0323, B:78:0x032c, B:80:0x0332), top: B:85:0x0008, inners: #0 }] */
            /* JADX WARN: Code duplicated, block: B:67:0x020e A[Catch: all -> 0x034c, TryCatch #1 {all -> 0x034c, blocks: (B:3:0x0008, B:6:0x000d, B:9:0x002b, B:11:0x0031, B:14:0x0076, B:16:0x007f, B:17:0x00c2, B:15:0x007c, B:18:0x00cb, B:21:0x00dc, B:23:0x00e2, B:26:0x0126, B:28:0x012c, B:30:0x0132, B:32:0x0141, B:33:0x0150, B:35:0x015e, B:37:0x016a, B:40:0x017b, B:42:0x0181, B:44:0x0190, B:48:0x0199, B:50:0x01a9, B:54:0x01b4, B:57:0x01cd, B:59:0x01d3, B:60:0x01e5, B:62:0x01f6, B:56:0x01c8, B:63:0x01ff, B:65:0x0208, B:67:0x020e, B:69:0x0262, B:70:0x0274, B:71:0x027a, B:73:0x0283, B:75:0x0289, B:76:0x0323, B:78:0x032c, B:80:0x0332), top: B:85:0x0008, inners: #0 }] */
            /* JADX WARN: Code duplicated, block: B:69:0x0262 A[Catch: all -> 0x034c, TryCatch #1 {all -> 0x034c, blocks: (B:3:0x0008, B:6:0x000d, B:9:0x002b, B:11:0x0031, B:14:0x0076, B:16:0x007f, B:17:0x00c2, B:15:0x007c, B:18:0x00cb, B:21:0x00dc, B:23:0x00e2, B:26:0x0126, B:28:0x012c, B:30:0x0132, B:32:0x0141, B:33:0x0150, B:35:0x015e, B:37:0x016a, B:40:0x017b, B:42:0x0181, B:44:0x0190, B:48:0x0199, B:50:0x01a9, B:54:0x01b4, B:57:0x01cd, B:59:0x01d3, B:60:0x01e5, B:62:0x01f6, B:56:0x01c8, B:63:0x01ff, B:65:0x0208, B:67:0x020e, B:69:0x0262, B:70:0x0274, B:71:0x027a, B:73:0x0283, B:75:0x0289, B:76:0x0323, B:78:0x032c, B:80:0x0332), top: B:85:0x0008, inners: #0 }] */
            /* JADX WARN: Code duplicated, block: B:73:0x0283 A[Catch: all -> 0x034c, TryCatch #1 {all -> 0x034c, blocks: (B:3:0x0008, B:6:0x000d, B:9:0x002b, B:11:0x0031, B:14:0x0076, B:16:0x007f, B:17:0x00c2, B:15:0x007c, B:18:0x00cb, B:21:0x00dc, B:23:0x00e2, B:26:0x0126, B:28:0x012c, B:30:0x0132, B:32:0x0141, B:33:0x0150, B:35:0x015e, B:37:0x016a, B:40:0x017b, B:42:0x0181, B:44:0x0190, B:48:0x0199, B:50:0x01a9, B:54:0x01b4, B:57:0x01cd, B:59:0x01d3, B:60:0x01e5, B:62:0x01f6, B:56:0x01c8, B:63:0x01ff, B:65:0x0208, B:67:0x020e, B:69:0x0262, B:70:0x0274, B:71:0x027a, B:73:0x0283, B:75:0x0289, B:76:0x0323, B:78:0x032c, B:80:0x0332), top: B:85:0x0008, inners: #0 }] */
            /* JADX WARN: Code duplicated, block: B:75:0x0289 A[Catch: all -> 0x034c, TryCatch #1 {all -> 0x034c, blocks: (B:3:0x0008, B:6:0x000d, B:9:0x002b, B:11:0x0031, B:14:0x0076, B:16:0x007f, B:17:0x00c2, B:15:0x007c, B:18:0x00cb, B:21:0x00dc, B:23:0x00e2, B:26:0x0126, B:28:0x012c, B:30:0x0132, B:32:0x0141, B:33:0x0150, B:35:0x015e, B:37:0x016a, B:40:0x017b, B:42:0x0181, B:44:0x0190, B:48:0x0199, B:50:0x01a9, B:54:0x01b4, B:57:0x01cd, B:59:0x01d3, B:60:0x01e5, B:62:0x01f6, B:56:0x01c8, B:63:0x01ff, B:65:0x0208, B:67:0x020e, B:69:0x0262, B:70:0x0274, B:71:0x027a, B:73:0x0283, B:75:0x0289, B:76:0x0323, B:78:0x032c, B:80:0x0332), top: B:85:0x0008, inners: #0 }] */
            /* JADX WARN: Code duplicated, block: B:78:0x032c A[Catch: all -> 0x034c, TryCatch #1 {all -> 0x034c, blocks: (B:3:0x0008, B:6:0x000d, B:9:0x002b, B:11:0x0031, B:14:0x0076, B:16:0x007f, B:17:0x00c2, B:15:0x007c, B:18:0x00cb, B:21:0x00dc, B:23:0x00e2, B:26:0x0126, B:28:0x012c, B:30:0x0132, B:32:0x0141, B:33:0x0150, B:35:0x015e, B:37:0x016a, B:40:0x017b, B:42:0x0181, B:44:0x0190, B:48:0x0199, B:50:0x01a9, B:54:0x01b4, B:57:0x01cd, B:59:0x01d3, B:60:0x01e5, B:62:0x01f6, B:56:0x01c8, B:63:0x01ff, B:65:0x0208, B:67:0x020e, B:69:0x0262, B:70:0x0274, B:71:0x027a, B:73:0x0283, B:75:0x0289, B:76:0x0323, B:78:0x032c, B:80:0x0332), top: B:85:0x0008, inners: #0 }] */
            /* JADX WARN: Code duplicated, block: B:80:0x0332 A[Catch: all -> 0x034c, TRY_LEAVE, TryCatch #1 {all -> 0x034c, blocks: (B:3:0x0008, B:6:0x000d, B:9:0x002b, B:11:0x0031, B:14:0x0076, B:16:0x007f, B:17:0x00c2, B:15:0x007c, B:18:0x00cb, B:21:0x00dc, B:23:0x00e2, B:26:0x0126, B:28:0x012c, B:30:0x0132, B:32:0x0141, B:33:0x0150, B:35:0x015e, B:37:0x016a, B:40:0x017b, B:42:0x0181, B:44:0x0190, B:48:0x0199, B:50:0x01a9, B:54:0x01b4, B:57:0x01cd, B:59:0x01d3, B:60:0x01e5, B:62:0x01f6, B:56:0x01c8, B:63:0x01ff, B:65:0x0208, B:67:0x020e, B:69:0x0262, B:70:0x0274, B:71:0x027a, B:73:0x0283, B:75:0x0289, B:76:0x0323, B:78:0x032c, B:80:0x0332), top: B:85:0x0008, inners: #0 }] */
            /* JADX WARN: Code duplicated, block: B:83:0x0181 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            public void run() {
                error6 eVar2;
                error6 eVar3;
                error6 eVar4;
                BizMonitorParam bizMonitorParam;
                HashMap map;
                Throwable thI;
                JdSdk jdSdk;
                error6 eVar5;
                gq.c cVar;
                BizMonitorParam bizMonitorParam2;
                HashMap map2;
                String strG;
                String text2;
                long value;
                String config;
                long value12;
                Throwable thF;
                try {
                    error6 eVar6 = eVar;
                    if (eVar6 == null) {
                        return;
                    }
                    if (eVar6.b() != 1) {
                        if (eVar.b() == 2) {
                            eVar5 = eVar;
                            if (eVar5 instanceof gq.c) {
                                cVar = (gq.c) eVar5;
                                bizMonitorParam2 = new BizMonitorParam();
                                map2 = new HashMap(cVar.e());
                                map2.put("flag", "1");
                                strG = cVar.g();
                                map2.put("isCellular", BaseInfo.getNetworkType());
                                map2.put("netQuality", String.valueOf(NetworkQualityHelper.getNetworkQualityValue()));
                                if (TextUtils.equals("1", JDMobileConfig.getInstance().getConfig("JDImage", "perform", "report"))) {
                                    bizMonitorParam2.bizId = "321";
                                    JDReportInterface.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam2, map2);
                                }
                                if (TextUtils.equals("1", JDMobileConfig.getInstance().getConfig("JDImage", "performError", "report"))) {
                                    bizMonitorParam2.bizId = "322";
                                    if ("cancel".equals(strG)) {
                                    }
                                    if ("true".equals(strG)) {
                                        thF = cVar.f();
                                        if (thF != null) {
                                            map2.put("errorType", thF.getClass().getName());
                                            map2.put("errorMessage", ResolveException.resolve(thF));
                                        }
                                        JDReportInterface.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam2, map2);
                                        if ("false".equals(strG)) {
                                            ActiveTestUtils.getInstance().triggerEvent();
                                            return;
                                        }
                                        return;
                                    }
                                    text2 = (String) map2.get("totalTime");
                                    if (TextUtils.isEmpty(text2)) {
                                        value = -1;
                                    } else {
                                        value = Long.parseLong(text2);
                                    }
                                    config = JDMobileConfig.getInstance().getConfig("JDImage", "performError", "maxRequestTime");
                                    if (TextUtils.isEmpty(config)) {
                                        value12 = 5000;
                                    } else {
                                        value12 = Long.parseLong(config);
                                    }
                                    if (value > value12) {
                                        JDReportInterface.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam2, map2);
                                        ActiveTestUtils.getInstance().triggerEvent();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                        if (eVar.b() == 3) {
                            eVar4 = eVar;
                            if (eVar4 instanceof gq.a) {
                                gq.a aVar = (gq.a) eVar4;
                                bizMonitorParam = new BizMonitorParam();
                                bizMonitorParam.bizId = "61";
                                map = new HashMap();
                                map.put("url", aVar.d());
                                map.put("referer", aVar.a());
                                map.put("httpCode", String.valueOf(aVar.f()));
                                map.put("isRetry", String.valueOf(aVar.h()));
                                map.put("isDomainRequest", String.valueOf(aVar.g()));
                                map.put("connectedIp", aVar.e());
                                thI = aVar.i();
                                if (thI != null) {
                                    map.put("errorType", thI.getClass().getName());
                                    map.put("errorMessage", ResolveException.resolve(thI));
                                }
                                jdSdk = JdSdk.getInstance();
                            }
                        }
                        if (eVar.b() == 4) {
                            eVar3 = eVar;
                            if (eVar3 instanceof d) {
                                d dVar = (d) eVar3;
                                int iF = dVar.f();
                                BizMonitorParam bizMonitorParam3 = new BizMonitorParam();
                                bizMonitorParam3.bizId = "10";
                                HashMap map3 = new HashMap();
                                map3.put("dataSize", String.valueOf(dVar.e()));
                                map3.put("imageWidth", String.valueOf(dVar.i()));
                                map3.put("imageHeight", String.valueOf(dVar.h()));
                                map3.put("imageFormat", dVar.g());
                                map3.put("url", dVar.d());
                                map3.put("referer", dVar.a());
                                map3.put(DecodeProducer.FRAME_COUNT, String.valueOf(iF));
                                map3.put("viewWidth", String.valueOf(dVar.k()));
                                map3.put("viewHeight", String.valueOf(dVar.j()));
                                map3.put("widthScale", getScale(dVar.i(), dVar.k()));
                                map3.put("heightScale", getScale(dVar.h(), dVar.j()));
                                JDReportInterface.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam3, map3);
                                return;
                            }
                        }
                        if (eVar.b() == 5) {
                            eVar2 = eVar;
                            if (eVar2 instanceof gq.b) {
                                BizMonitorParam bizMonitorParam4 = new BizMonitorParam();
                                bizMonitorParam4.bizId = "351";
                                JDReportInterface.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam4, ((gq.b) eVar2).e());
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    error6 eVar7 = eVar;
                    if (!(eVar7 instanceof d)) {
                        if (eVar.b() == 2) {
                            eVar5 = eVar;
                            if (eVar5 instanceof gq.c) {
                                cVar = (gq.c) eVar5;
                                bizMonitorParam2 = new BizMonitorParam();
                                map2 = new HashMap(cVar.e());
                                map2.put("flag", "1");
                                strG = cVar.g();
                                map2.put("isCellular", BaseInfo.getNetworkType());
                                map2.put("netQuality", String.valueOf(NetworkQualityHelper.getNetworkQualityValue()));
                                if (TextUtils.equals("1", JDMobileConfig.getInstance().getConfig("JDImage", "perform", "report")) && (("true".equals(strG) || "false".equals(strG)) && ExceptionReporter.checkPerformOriginList((String) map2.get("sourceType")))) {
                                    bizMonitorParam2.bizId = "321";
                                    JDReportInterface.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam2, map2);
                                }
                                if (TextUtils.equals("1", JDMobileConfig.getInstance().getConfig("JDImage", "performError", "report"))) {
                                    bizMonitorParam2.bizId = "322";
                                    if ("cancel".equals(strG) || TextUtils.equals("1", JDMobileConfig.getInstance().getConfig("JDImage", "performError", "cancelEnable"))) {
                                        if ("true".equals(strG)) {
                                            thF = cVar.f();
                                            if (thF != null) {
                                                map2.put("errorType", thF.getClass().getName());
                                                map2.put("errorMessage", ResolveException.resolve(thF));
                                            }
                                            JDReportInterface.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam2, map2);
                                            if ("false".equals(strG)) {
                                                ActiveTestUtils.getInstance().triggerEvent();
                                                return;
                                            }
                                            return;
                                        }
                                        try {
                                            text2 = (String) map2.get("totalTime");
                                            if (TextUtils.isEmpty(text2)) {
                                                value = Long.parseLong(text2);
                                            } else {
                                                value = -1;
                                            }
                                            config = JDMobileConfig.getInstance().getConfig("JDImage", "performError", "maxRequestTime");
                                            if (TextUtils.isEmpty(config)) {
                                                value12 = Long.parseLong(config);
                                            } else {
                                                value12 = 5000;
                                            }
                                            if (value > value12) {
                                                JDReportInterface.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam2, map2);
                                                ActiveTestUtils.getInstance().triggerEvent();
                                                return;
                                            }
                                            return;
                                        } catch (Exception error11) {
                                            error11.printStackTrace();
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                        if (eVar.b() == 3) {
                            eVar4 = eVar;
                            if (eVar4 instanceof gq.a) {
                                gq.a aVar2 = (gq.a) eVar4;
                                bizMonitorParam = new BizMonitorParam();
                                bizMonitorParam.bizId = "61";
                                map = new HashMap();
                                map.put("url", aVar2.d());
                                map.put("referer", aVar2.a());
                                map.put("httpCode", String.valueOf(aVar2.f()));
                                map.put("isRetry", String.valueOf(aVar2.h()));
                                map.put("isDomainRequest", String.valueOf(aVar2.g()));
                                map.put("connectedIp", aVar2.e());
                                thI = aVar2.i();
                                if (thI != null) {
                                    map.put("errorType", thI.getClass().getName());
                                    map.put("errorMessage", ResolveException.resolve(thI));
                                }
                                jdSdk = JdSdk.getInstance();
                            }
                        }
                        if (eVar.b() == 4) {
                            eVar3 = eVar;
                            if (eVar3 instanceof d) {
                                d dVar2 = (d) eVar3;
                                int iF2 = dVar2.f();
                                BizMonitorParam bizMonitorParam5 = new BizMonitorParam();
                                bizMonitorParam5.bizId = "10";
                                HashMap map4 = new HashMap();
                                map4.put("dataSize", String.valueOf(dVar2.e()));
                                map4.put("imageWidth", String.valueOf(dVar2.i()));
                                map4.put("imageHeight", String.valueOf(dVar2.h()));
                                map4.put("imageFormat", dVar2.g());
                                map4.put("url", dVar2.d());
                                map4.put("referer", dVar2.a());
                                map4.put(DecodeProducer.FRAME_COUNT, String.valueOf(iF2));
                                map4.put("viewWidth", String.valueOf(dVar2.k()));
                                map4.put("viewHeight", String.valueOf(dVar2.j()));
                                map4.put("widthScale", getScale(dVar2.i(), dVar2.k()));
                                map4.put("heightScale", getScale(dVar2.h(), dVar2.j()));
                                JDReportInterface.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam5, map4);
                                return;
                            }
                        }
                        if (eVar.b() == 5) {
                            eVar2 = eVar;
                            if (eVar2 instanceof gq.b) {
                                BizMonitorParam bizMonitorParam6 = new BizMonitorParam();
                                bizMonitorParam6.bizId = "351";
                                JDReportInterface.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam6, ((gq.b) eVar2).e());
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    d dVar3 = (d) eVar7;
                    int iF3 = dVar3.f();
                    bizMonitorParam = new BizMonitorParam();
                    bizMonitorParam.bizId = "9";
                    map = new HashMap();
                    map.put("dataSize", String.valueOf(dVar3.e()));
                    map.put("imageWidth", String.valueOf(dVar3.i()));
                    map.put("imageHeight", String.valueOf(dVar3.h()));
                    map.put("imageFormat", String.valueOf(dVar3.g()));
                    if (iF3 > 1) {
                        map.put("imageType", "2");
                    } else {
                        map.put("imageType", "1");
                    }
                    map.put("url", dVar3.d());
                    map.put("referer", dVar3.a());
                    map.put(DecodeProducer.FRAME_COUNT, String.valueOf(iF3));
                    map.put("isBeta", String.valueOf(true));
                    map.put("viewWidth", String.valueOf(dVar3.k()));
                    map.put("viewHeight", String.valueOf(dVar3.j()));
                    map.put("sku", dVar3.c());
                    jdSdk = JdSdk.getInstance();
                    JDReportInterface.reportCustomData(jdSdk.getApplicationContext(), bizMonitorParam, map);
                } catch (Throwable unused) {
                }
            }
        });
    }

    public static void reportJDGuardExceptionData(String text2, String text22, String text3, String text4) {
        try {
            HashMap map = new HashMap();
            map.put("errCode", "826");
            map.put("errMsg", text2);
            map.put("httpResp", text4);
            map.put("function", text22);
            map.put("reserved1", text3);
            map.put("occurTime", getCurrentMicrosecond());
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "2");
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable unused) {
        }
    }

    public static void reportJmaExceptionData(int index, String text2, String text22, String text3) {
        try {
            HashMap map = new HashMap();
            map.put("errCode", "834");
            map.put("errMsg", text2);
            map.put("function", text22);
            map.put("occurTime", getCurrentMicrosecond());
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, String.valueOf(index));
            map.put("exception", text3);
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable unused) {
        }
    }

    public static void reportKeyShareException(String text2, String text22, String text3, String text4) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("errCode", "962");
            map.put("occurTime", getCurrentMicrosecond());
            map.put("function", text2);
            map.put("exception", text22);
            map.put("errMsg", text3);
            map.put("httpResp", text4);
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable unused) {
        }
    }

    public static void reportLibraryException(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("errCode", "923");
            map.put("occurTime", getCurrentMicrosecond());
            map.put("function", text2);
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable unused) {
        }
    }

    public static final void reportLive(String text2, String text22, String text3) {
        try {
            HashMap map = new HashMap();
            map.put("errCode", text2);
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "2");
            map.put("errMsg", text22);
            map.put("occurTime", getCurrentMicrosecond());
            if (!TextUtils.isEmpty(text3)) {
                map.put("specialFlag", text3);
            }
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable error22) {
            if (OKLog.E) {
                OKLog.e(TAG, error22);
            }
        }
    }

    public static void reportLocationException(String text2, String text22, String text3, String text4) {
        try {
            HashMap map = new HashMap();
            map.put("errCode", "832");
            if (TextUtils.isEmpty(text2)) {
                text2 = "2";
            }
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, text2);
            map.put("errMsg", text22);
            map.put("function", text3);
            map.put("occurTime", getCurrentMicrosecond());
            map.put("exception", text4);
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable unused) {
        }
    }

    public static void reportMessageCenterExceptionData(String text2, String text22, String text3) {
        try {
            HashMap map = new HashMap();
            map.put("errCode", "950");
            map.put("errMsg", text2);
            map.put("httpResp", text3);
            map.put("function", text22);
            map.put("occurTime", getCurrentMicrosecond());
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "2");
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable unused) {
        }
    }

    public static void reportMiaoshaRemindErr(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("specialFlag", "1");
            map.put("httpResp", "0");
            map.put("errCode", "913");
            map.put("errMsg", text2);
            map.put("verifyCode", "");
            map.put("occurTime", getCurrentMicrosecond());
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "3");
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable unused) {
        }
    }

    public static void reportNetworkStatisticData() {
        String text2;
        SharedPreferences sharedPreferences = StatSharePreferenceUtil.getSharedPreferences();
        int index = sharedPreferences.getInt(JDNetworkStatisticTool.KEY_TOTAL_REQUEST_COUNT, 0);
        int index12 = sharedPreferences.getInt(JDNetworkStatisticTool.KEY_SUCCEED_REQUEST_COUNT, 0);
        int index13 = sharedPreferences.getInt(JDNetworkStatisticTool.KEY_DOMAIN2IP_DOWNGRADE_REQUEST_COUNT, 0);
        int index14 = sharedPreferences.getInt(JDNetworkStatisticTool.KEY_FINAL_DOWNGRADE_REQUEST_COUNT, 0);
        int index15 = sharedPreferences.getInt(JDNetworkStatisticTool.KEY_DOWNGRADE2BUILDIN_REQUEST_COUNT, 0);
        int index16 = sharedPreferences.getInt(JDNetworkStatisticTool.KEY_DOWNGRADE2HTTPDNS_REQUEST_COUNT, 0);
        int index17 = sharedPreferences.getInt(JDNetworkStatisticTool.KEY_DOWNGRADE2HTTPDNS_BACKUP_REQUEST_COUNT, 0);
        int index18 = sharedPreferences.getInt(JDNetworkStatisticTool.KEY_TOTAL_HTTPS_REQUEST_COUNT, 0);
        int index19 = sharedPreferences.getInt(Constant.KEY_TOTAL_HTTPDNS_REQUEST_COUNT, 0);
        int index21 = sharedPreferences.getInt(Constant.KEY_SUCCEED_HTTPDNS_REQUEST_COUNT, 0);
        int index22 = sharedPreferences.getInt(Constant.KEY_SUCCEED_HTTPDNS_DOMAIN_REQUEST_COUNT, 0);
        int index23 = sharedPreferences.getInt(ImgNetStatisticTool.KEY_TOTAL_IMG_REQUEST_COUNT, 0);
        int index24 = sharedPreferences.getInt(ImgNetStatisticTool.KEY_SUCCEED_IMG_REQUEST_COUNT, 0);
        int index25 = sharedPreferences.getInt(ImgNetStatisticTool.KEY_SUCCEED_IMG_DOMAIN_REQUEST_COUNT, 0);
        int index26 = sharedPreferences.getInt(ImgNetStatisticTool.KEY_SUCCEED_IMG_BAK_IP_REQUEST_COUNT, 0);
        int index27 = sharedPreferences.getInt(ImgNetStatisticTool.KEY_SUCCEED_IMG_BAK_DOMAIN_REQUEST_COUNT, 0);
        int index28 = sharedPreferences.getInt(JDNetworkStatisticTool.KEY_DOWNLOAD_TOTAL_REQUEST_COUNT, 0);
        int index29 = sharedPreferences.getInt(JDNetworkStatisticTool.KEY_DOWNLOAD_SUCCEED_REQUEST_COUNT, 0);
        int index31 = sharedPreferences.getInt(JDNetworkStatisticTool.KEY_DOWNLOAD_BACKUP_DOMAIN_COUNT, 0);
        int index32 = sharedPreferences.getInt("push_fgd", 0);
        int index33 = sharedPreferences.getInt("push_lvd", 0);
        int index34 = sharedPreferences.getInt("push_lctc", 0);
        int index35 = sharedPreferences.getInt("push_lcsc", 0);
        int index36 = sharedPreferences.getInt("push_cct", 0);
        boolean zContains = sharedPreferences.contains("push_fcit");
        long value = sharedPreferences.getLong("push_fcit", 0L);
        if (OKLog.D) {
            String text22 = "Network statistic data : Total Request : " + index + "\n Succeed : " + index12 + "\n Domain2Ip : " + index13 + "\n FinalDowngrade2Domain : " + index14 + "\n Down2BuildIn : " + index15 + "\n Down2HttpDns : " + index16 + "\n Down2Backup : " + index17 + "\n TotalHttpDnsCount : " + index19 + "\n SucceedHttpDnsCount : " + index21 + "\n totalHttpsRequestCount : " + index18 + "\n succeedHttpDNSDomainRequestCount : " + index22 + "\n totalImgRequestCount : " + index23 + "\n succImgRequestCount : " + index24 + "\n succImgDomainRequestCount : " + index25 + "\n succImgBakIpRequestCount : " + index26 + "\n succImgBakDomainReqCnt : " + index27 + "\n totalDownloadReqCnt : " + index28 + "\n downloadSuccessRequestCount : " + index29 + "\n downloadBackupDomainRequestCount : " + index31 + "\n foregroundDuration : " + index32 + "\n longConnValidDuration : " + index33 + "\n longConnTryCount : " + index34 + "\n longConnSuccessCount : " + index35 + "\n connectCostTime : " + index36 + "\n finishedConnectionInTime : " + value;
            text2 = TAG;
            OKLog.d(text2, text22);
        } else {
            text2 = TAG;
        }
        try {
            HashMap map = new HashMap();
            String text3 = text2;
            map.put("specialFlag", "1");
            JSONObject json2 = new JSONObject();
            json2.put("rc", index).put("rsc", index12).put("isrc", index13).put("fdsrc", index14).put("bsrc", index15).put("hsrc", index16).put("bksrc", index17).put("hdnsrc", index19).put("hdnsrsc", index21).put("hdnsdsrc", index22).put("src", index18).put("img_rc", index23).put("img_rsc", index24).put("img_dsrc", index25).put("img_bkirc", index26).put("img_bkdrc", index27).put("dwn_rc", index28).put("dwn_rsc", index29).put("dwn_bkrc", index31).put("push_fgd", index32).put("push_lvd", index33).put("push_lctc", index34).put("push_lcsc", index35).put("push_cct", index36);
            if (zContains) {
                json2.put("push_fcit", value);
            }
            if (OKLog.D) {
                OKLog.d(text3, "statistic data String : " + json2.toString());
            }
            map.put(CartDraUtil.DRA_KEY_PARAM, json2.toString());
            map.put("errCode", JDNetworkConstant.STATISTIC_ERRCODE);
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "3");
            map.put("occurTime", getCurrentMicrosecond());
            map.put("reserved1", NetUtils.getNetworkType());
            map.put("reserved2", LocalIPAddressResolver.getHostIPv6AddressJsonStr());
            map.put("reserved3", DnsServerResolver.getServers(JdSdk.getInstance().getApplicationContext()));
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable unused) {
        }
        sharedPreferences.edit().clear().apply();
        JDNetworkStatisticTool.getInstance().isSendLastResults = true;
        StatisticTool.setIsSendLastResult(true);
        ImgNetStatisticTool.setIsSendLastResult(true);
    }

    public static void reportNormalRemindErr(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("specialFlag", "1");
            map.put("httpResp", "0");
            map.put("errCode", NORMAL_REMIND);
            map.put("errMsg", text2);
            map.put("verifyCode", "");
            map.put("occurTime", getCurrentMicrosecond());
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "2");
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable unused) {
        }
    }

    public static void reportOpenAppJumpException(final String text2, final String text22, final String text3) {
        ThreadManager.light().post(new Runnable() { // from class: com.jingdong.jdsdk.network.toolbox.b
            @Override // java.lang.Runnable
            public final void run() {
                ExceptionReporter.lambda$reportOpenAppJumpException$1(text2, text22, text3);
            }
        });
    }

    public static void reportPHCException(String text2, String text22, String text3, Throwable error22, String text4) {
        try {
            HashMap map = new HashMap();
            map.put("errCode", PHC_ERROR_CODE);
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "2");
            if (!TextUtils.isEmpty(text2)) {
                map.put("function", text2);
            }
            if (!TextUtils.isEmpty(text22)) {
                map.put("url", text22);
            }
            if (error22 != null) {
                map.put("exception", ResolveException.resolve(error22));
            }
            if (!TextUtils.isEmpty(text4)) {
                map.put("exception", text4);
            }
            if (!TextUtils.isEmpty(text3)) {
                map.put("errMsg", text3);
            }
            map.put("occurTime", getCurrentMicrosecond());
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable error3) {
            if (OKLog.E) {
                OKLog.e(TAG, error3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void reportQPngImage(String text2, JDFailReason jDFailReason, String text22, int index) {
        Throwable cause;
        try {
            if (TextUtils.isEmpty(text2) || !text2.endsWith(".qpng")) {
                return;
            }
            BizMonitorParam bizMonitorParam = new BizMonitorParam();
            bizMonitorParam.bizId = "292";
            HashMap map = new HashMap();
            map.put("url", text2);
            map.put("referer", text22);
            if (jDFailReason != null && (cause = jDFailReason.getCause()) != null) {
                if (cause instanceof JDImageNetworkException) {
                    return;
                }
                String name = cause.getClass().getName();
                if (!name.startsWith("java.net") && !name.startsWith("javax.net")) {
                    String strResolve = ResolveException.resolve(cause);
                    if (!TextUtils.isEmpty(strResolve) && !strResolve.contains("Unexpected HTTP code") && !strResolve.contains("Unsupported uri scheme")) {
                        map.put("errorClass", name);
                        map.put("exception", strResolve);
                    }
                    return;
                }
                return;
            }
            JDReportInterface.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, map);
        } catch (Exception unused) {
        }
    }

    public static final void reportRichtextException(String text2, String text22, String text3, String text4, String text5, String text6) {
        if (OKLog.D) {
            OKLog.d(TAG, "reportRichtextException: functionId = " + text2 + ", errorCode = 920, authorId = " + text22 + ", articleId = " + text3 + ", channel = " + text4 + ", richtextUrl = " + text5);
        }
        try {
            HashMap map = new HashMap();
            map.put("function", text2);
            map.put("errCode", "920");
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "2");
            map.put("errMsg", String.format("{\"AuthorId\":\"%s\", \"ArticleId\":\"%s\", \"channel\":\"%s\", \"richtexturl\":\"%s\", \"H5ErrorCode\":\"%s\"}", text22, text3, text4, text5, text6));
            map.put("occurTime", getCurrentMicrosecond());
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable unused) {
        }
    }

    public static void reportRiskHandleException(String text2, String text22, String text3, String text4) {
        try {
            HashMap map = new HashMap();
            map.put("errCode", "835");
            if (TextUtils.isEmpty(text2)) {
                text2 = "2";
            }
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, text2);
            map.put("errMsg", text22);
            map.put("function", text3);
            map.put("occurTime", getCurrentMicrosecond());
            map.put("exception", text4);
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable unused) {
        }
    }

    public static void reportSettlementException(String text2, String text22) {
        if (TextUtils.isEmpty(text22) || TextUtils.isEmpty(text2)) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("errCode", "961");
            map.put("function", "calcFunc");
            map.put("occurTime", getCurrentMicrosecond());
            map.put("errMsg", text22);
            map.put("exception", text2);
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable unused) {
        }
    }

    public static void reportStartUpData(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("specialFlag", "1");
            map.put("httpResp", "0");
            map.put("errCode", "956");
            map.put("errMsg", text2);
            map.put("verifyCode", "");
            map.put("occurTime", getCurrentMicrosecond());
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "3");
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable error22) {
            if (OKLog.E) {
                OKLog.e(TAG, error22);
            }
        }
    }

    public static void reportTlsHandshakeData(final JDNetworkStatisticTool.TlsStatEntry tlsStatEntry) {
        tlsReportService.submit(new Runnable() { // from class: com.jingdong.jdsdk.network.toolbox.ExceptionReporter.1
            /* JADX WARN: Code duplicated, block: B:12:0x0056  */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    String stringFromPreference = ConfigUtil.getStringFromPreference("tlsReport");
                    if (TextUtils.isEmpty(stringFromPreference)) {
                        return;
                    }
                    JDJSONObject object = JDJSON.parseObject(stringFromPreference);
                    if (TextUtils.equals("1", object.getString("reportSwitch"))) {
                        int index = Integer.parseInt(object.getString("limit"));
                        int index12 = Integer.parseInt(object.getString("interval"));
                        long value = SharedPreferencesUtil.getLong("tlsReportTimeMillis", 0L);
                        boolean flag = false;
                        int index13 = SharedPreferencesUtil.getInt("tlsReportCount", 0);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (value > 0) {
                            long value12 = jCurrentTimeMillis - value;
                            if (value12 > 86400000) {
                                flag = true;
                                index13 = 0;
                            } else if (value12 >= index12 * 1000 && index13 < index) {
                                flag = true;
                            }
                        } else {
                            flag = true;
                            index13 = 0;
                        }
                        if (flag) {
                            try {
                                HashMap map = new HashMap();
                                map.put("errCode", ExceptionReporter.TLS_HANDSHAKE_DATA);
                                map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "2");
                                if (!TextUtils.isEmpty(tlsStatEntry.url)) {
                                    map.put("url", tlsStatEntry.url);
                                }
                                if (!TextUtils.isEmpty(tlsStatEntry.tlsVersion)) {
                                    map.put("exception", tlsStatEntry.tlsVersion);
                                }
                                map.put("errNum", String.valueOf(tlsStatEntry.timeCost));
                                try {
                                    map.put("reserved1", ExceptionReporter.getIpByHost(new URL(tlsStatEntry.url).getHost()));
                                } catch (Exception unused) {
                                }
                                map.put("occurTime", ExceptionReporter.getCurrentMicrosecond());
                                ExceptionReporter.sendExceptionData(JdSdk.getInstance().getApplication(), map);
                            } catch (Throwable error22) {
                                if (OKLog.E) {
                                    OKLog.e(ExceptionReporter.TAG, error22);
                                }
                            }
                            SharedPreferencesUtil.putLong("tlsReportTimeMillis", jCurrentTimeMillis);
                            SharedPreferencesUtil.putInt("tlsReportCount", index13 + 1);
                        }
                    }
                } catch (Throwable error3) {
                    if (OKLog.D) {
                        error3.printStackTrace();
                    }
                }
            }
        });
    }

    public static void reportUploadFileException(String text2, int index, String text22) {
        try {
            HashMap map = new HashMap();
            map.put("errCode", "840");
            map.put("url", text2);
            map.put("errMsg", text22);
            map.put("occurTime", getCurrentMicrosecond());
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, String.valueOf(index));
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable unused) {
        }
    }

    public static void reportUploadSuccessRate(String text2, int index, boolean flag) {
        try {
            HashMap map = new HashMap();
            map.put("errCode", "841");
            map.put("url", text2);
            map.put("httpResp", flag ? "200" : "0");
            map.put("occurTime", getCurrentMicrosecond());
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, String.valueOf(index));
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable unused) {
        }
    }

    public static final void reportWebPageError(String text2, String text22, String text3, String text4) {
        try {
            HashMap map = new HashMap();
            map.put("function", text2);
            map.put("errCode", "908");
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "2");
            map.put("exception", text22);
            map.put("url", text3);
            map.put("errMsg", text4);
            map.put("occurTime", getCurrentMicrosecond());
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable unused) {
        }
    }

    public static final void reportWebViewCommonError(String text2, String text22, String text3, String text4) {
        reportWebViewCommonError(text2, text22, text3, text4, true, null);
    }

    public static final void reportWebViewCommonErrorNoIp(String text2, String text22, String text3, String text4) {
        reportWebViewCommonError(text2, text22, text3, text4, false, null);
    }

    public static final void reportWebViewErrorUrl(String text2, String text22) {
        if (OKLog.D) {
            OKLog.d(TAG, "reportWebViewErrorUrl:" + text2);
        }
        try {
            HashMap map = new HashMap();
            map.put("function", "WebView_Error_Host");
            map.put("url", text2);
            map.put(CartDraUtil.DRA_KEY_PARAM, text22);
            map.put("httpResp", "0");
            map.put("errCode", JDNetworkConstant.WEBVIEW_ERROR_HOST_ERRCODE);
            map.put("verifyCode", "");
            map.put("occurTime", getCurrentMicrosecond());
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "2");
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable unused) {
        }
    }

    public static final void reportWebViewSslError(String text2, String text22, String text3) {
        if (OKLog.D) {
            OKLog.d(TAG, "reportWebViewSslError:" + text2);
        }
        try {
            HashMap map = new HashMap();
            map.put("errCode", JDNetworkConstant.HTTPS_CERTIFICATE_INVALID_ERRCODE);
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "1");
            map.put("url", text2);
            map.put("function", "WebView_SSL_Error");
            map.put("errMsg", text22);
            map.put("exception", text3);
            map.put("occurTime", getCurrentMicrosecond());
            map.put("reserved1", getIpByHost(new URL(text2).getHost()));
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable error22) {
            if (OKLog.E) {
                OKLog.e(TAG, error22);
            }
        }
    }

    public static void sendData(Context context, com.jingdong.jdexreport.JDError jDError, HashMap<String, String> map) {
        if (PerformanceReporter.isClose() || JDMobileConfig.getInstance().getConfig("performanceReporter", "x-ep", "key", "1").equals("0") || jDError == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(jDError.errCode)) {
                return;
            }
            if (map != null) {
                map.put("accountId", JDExReportInterface.getEncryptLoginUserName(LoginUserHelper.getInstance().getLoginUser().getLoginUserName()));
                map.put("userModel", JDBModeUtils.getCurrentMode());
            }
            JDExReportInterface.sendData(context, jDError, map);
        } catch (Exception unused) {
        }
    }

    public static void sendExceptionData(Context context, HashMap<String, String> map) {
        if (PerformanceReporter.isClose() || JDMobileConfig.getInstance().getConfig("performanceReporter", "x-ep", "key", "1").equals("0") || map == null) {
            return;
        }
        try {
            if (map.containsKey("errCode")) {
                map.put("accountId", JDExReportInterface.getEncryptLoginUserName(LoginUserHelper.getInstance().getLoginUser().getLoginUserName()));
                map.put("userModel", JDBModeUtils.getCurrentMode());
                JDExReportInterface.sendData(context, getinitCommonInfo(), map);
            }
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }

    public void attachHttpSetting(HttpSetting httpSetting) {
        this.mHttpSetting = httpSetting;
    }

    public void reportHttpBusinessException(HttpResponse httpResponse) {
        if (this.mHttpSetting == null) {
            return;
        }
        String string = httpResponse == null ? "" : httpResponse.getString();
        HttpSetting httpSetting = this.mHttpSetting;
        String url = httpSetting.getUrl();
        String jsonParamsString = httpSetting.getJsonParamsString();
        try {
            HashMap map = new HashMap();
            map.put("function", httpSetting.getMtaFunctionId());
            map.put("url", url);
            map.put(CartDraUtil.DRA_KEY_PARAM, jsonParamsString);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("");
            sb2.append(httpResponse == null ? "" : Integer.valueOf(httpResponse.getCode()));
            map.put("httpResp", sb2.toString());
            map.put("errCode", "901");
            map.put("errMsg", string);
            map.put("verifyCode", "");
            map.put("exception", "");
            map.put("occurTime", getCurrentMicrosecond());
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "2");
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable error22) {
            if (OKLog.E) {
                OKLog.e(TAG, error22);
            }
        }
    }

    public ExceptionReporter(HttpSetting httpSetting) {
        attachHttpSetting(httpSetting);
    }

    public static void reportApplicationUpgradeEvent(String text2, String text22, String text3, String text4, String text5, String text6, String text7) {
        try {
            HashMap map = new HashMap();
            map.put("function", "");
            map.put("url", text2);
            map.put("upClickTime", text22);
            map.put("upCancleTime", text3);
            map.put("upDownSize", text4);
            map.put("upInstallTime", text5);
            map.put("errCode", JDNetworkConstant.UPGRADE_ERRCODE);
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "3");
            map.put("occurTime", getCurrentMicrosecond());
            if (!TextUtils.isEmpty(text6)) {
                map.put("errMsg", text6);
            }
            if (!TextUtils.isEmpty(text7)) {
                map.put("exception", text7);
            }
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable error22) {
            if (OKLog.E) {
                OKLog.e(TAG, error22);
            }
        }
    }

    public static final void reportBitmapException(final String text2, final JDFailReason jDFailReason, final String text22, final int index) {
        sExecutorService.execute(new Runnable() { // from class: com.jingdong.jdsdk.network.toolbox.ExceptionReporter.2
            @Override // java.lang.Runnable
            public void run() {
                String text3;
                Object obj;
                String name;
                StringBuilder sb2;
                String text4;
                if (OKLog.D) {
                    OKLog.d(ExceptionReporter.TAG, "reportBitmapException：" + text2 + ",failReason:" + jDFailReason);
                }
                try {
                    HashMap map = new HashMap();
                    map.put("function", "picRes");
                    map.put("url", text2);
                    map.put(CartDraUtil.DRA_KEY_PARAM, text22);
                    map.put("httpResp", String.valueOf(index));
                    map.put("verifyCode", "");
                    try {
                        map.put("reserved1", ExceptionReporter.getIpByHost(new URL(text2).getHost()));
                    } catch (Exception unused) {
                    }
                    JDFailReason jDFailReason2 = jDFailReason;
                    try {
                        if (jDFailReason2 != null) {
                            Throwable cause = jDFailReason2.getCause();
                            if (cause != null) {
                                if (cause instanceof JDImageNetworkException) {
                                    JDImageNetworkException jDImageNetworkException = (JDImageNetworkException) cause;
                                    map.put("function", "imageDnsPicRes");
                                    JDMobileConfig jDMobileConfig = JDMobileConfig.getInstance();
                                    text3 = ExceptionReporter.TAG;
                                    obj = "exception";
                                    if ("1".equals(jDMobileConfig.getConfig("JDImage", "netException", "allReport", "0"))) {
                                        map.put("reserved2", "isDomainRequest:" + jDImageNetworkException.isDomainRequest);
                                        if (!TextUtils.isEmpty(jDImageNetworkException.requestUrl)) {
                                            map.put("reserved3", jDImageNetworkException.requestUrl);
                                        }
                                        if (!TextUtils.isEmpty(jDImageNetworkException.dnsIp)) {
                                            map.put("reserved4", jDImageNetworkException.dnsIp);
                                        }
                                    }
                                    map.put("errCode", "808");
                                    map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "1");
                                    name = cause.getCause().getClass().getName();
                                    if (DependUtil.getInstance().getDepend().isUseOkhttp()) {
                                        sb2 = new StringBuilder();
                                        sb2.append("OkHttp-");
                                        sb2.append(ResolveException.resolve(jDFailReason.getCause().getCause()));
                                    } else {
                                        sb2 = new StringBuilder();
                                        sb2.append("HttpUrlConnection-");
                                        sb2.append(ResolveException.resolve(jDFailReason.getCause().getCause()));
                                    }
                                } else {
                                    text3 = ExceptionReporter.TAG;
                                    obj = "exception";
                                    String localizedMessage = cause.getLocalizedMessage();
                                    String name2 = cause.getClass().getName();
                                    if (name2.equalsIgnoreCase("java.net.MalformedURLException") || (!TextUtils.isEmpty(localizedMessage) && localizedMessage.contains("Unsupported uri scheme"))) {
                                        map.put("errCode", "909");
                                        map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "2");
                                        name = "服务端下发的url不合法";
                                    } else {
                                        if (name2.contains(".net")) {
                                            map.put("function", "netError");
                                            map.put("errCode", "808");
                                        } else {
                                            map.put("function", "analysisError");
                                            if (TextUtils.isEmpty(text2) || !(text2.endsWith(".dpg") || text2.endsWith(".dpg.webp"))) {
                                                if (!TextUtils.isEmpty(text2) && text2.endsWith(".avif")) {
                                                    map.put("errCode", BitmapUtil.BITMAP_AVIF_ERRCODE);
                                                    map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "1");
                                                    text4 = "avifAnalysisError";
                                                } else if (TextUtils.isEmpty(text2) || !text2.endsWith(".gif.webp")) {
                                                    map.put("errCode", "910");
                                                    map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "2");
                                                } else {
                                                    map.put("errCode", BitmapUtil.BITMAP_AVIF_ERRCODE);
                                                    map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "1");
                                                    text4 = "webpAnalysisError";
                                                }
                                                map.put("function", text4);
                                            } else {
                                                map.put("errCode", "911");
                                            }
                                            name = name2;
                                        }
                                        map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "1");
                                        name = name2;
                                    }
                                    if (DependUtil.getInstance().getDepend().isUseOkhttp()) {
                                        sb2 = new StringBuilder();
                                        sb2.append("OkHttp-");
                                        sb2.append(ResolveException.resolve(jDFailReason.getCause()));
                                    } else {
                                        sb2 = new StringBuilder();
                                        sb2.append("HttpUrlConnection-");
                                        sb2.append(ResolveException.resolve(jDFailReason.getCause()));
                                    }
                                }
                                String string = sb2.toString();
                                map.put("errMsg", "" + name);
                                map.put(obj, string);
                            } else {
                                text3 = ExceptionReporter.TAG;
                                map.put("exception", "");
                            }
                        } else {
                            text3 = ExceptionReporter.TAG;
                        }
                        map.put("occurTime", ExceptionReporter.getCurrentMicrosecond());
                        ExceptionReporter.sendExceptionData(JdSdk.getInstance().getApplication(), map);
                    } catch (Throwable error22) {
                        error2 = error22;
                        if (OKLog.E) {
                            OKLog.e(text3, error2);
                        }
                    }
                } catch (Throwable error3) {
                    error2 = error3;
                    text3 = ExceptionReporter.TAG;
                }
                if ("1".equals(JDMobileConfig.getInstance().getConfig("JDImageQPng", "qPngConfig", "errorReport", "0"))) {
                    ExceptionReporter.reportQPngImage(text2, jDFailReason, text22, index);
                }
            }
        });
    }

    public static final void reportWebPageError(String text2, String text22, String text3, String text4, String text5) {
        try {
            HashMap map = new HashMap();
            map.put("function", text2);
            map.put("errCode", "908");
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "2");
            map.put("exception", text22);
            map.put("url", text3);
            map.put("errMsg", text4);
            map.put("occurTime", getCurrentMicrosecond());
            map.put("reserved1", text5);
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable unused) {
        }
    }

    public static final void reportWebViewCommonError(String text2, String text22, String text3, String text4, boolean flag, String text5) {
        try {
            HashMap map = new HashMap();
            map.put("errCode", "956");
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "3");
            map.put("function", text2);
            map.put("errMsg", text3);
            map.put("exception", text4);
            map.put("occurTime", getCurrentMicrosecond());
            map.put("url", text22 == null ? "" : text22);
            if (flag && !TextUtils.isEmpty(text22) && text22.startsWith("http")) {
                try {
                    map.put("reserved1", getIpByHost(new URL(text22).getHost()));
                } catch (Exception unused) {
                }
            }
            String text6 = WebHybridUtils.HDB_SESSION;
            if (!TextUtils.isEmpty(text6)) {
                map.put("reserved2", text6);
            }
            if (!TextUtils.isEmpty(text5)) {
                map.put("reserved3", text5);
            }
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable unused2) {
        }
    }

    public static final void reportWebViewCommonErrorNoIp(String text2, String text22, String text3, String text4, String text5) {
        reportWebViewCommonError(text2, text22, text3, text4, false, text5);
    }

    public static final void reportWebPageError(String text2, String text22, String text3, String text4, String text5, String text6, String text7) {
        try {
            HashMap map = new HashMap();
            map.put("function", text2);
            map.put("errCode", "908");
            map.put(CartDraUtil.DRA_KEY_ERROR_TYPE, "2");
            map.put("exception", text22);
            map.put("url", text3);
            map.put("errMsg", text4);
            map.put("occurTime", getCurrentMicrosecond());
            map.put("reserved1", text5);
            map.put("reserved2", text6);
            map.put("reserved3", text7);
            sendExceptionData(JdSdk.getInstance().getApplication(), map);
        } catch (Throwable unused) {
        }
    }
}
