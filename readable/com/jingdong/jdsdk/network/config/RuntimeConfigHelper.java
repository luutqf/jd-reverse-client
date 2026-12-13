package com.jingdong.jdsdk.network.config;

import android.text.TextUtils;
import com.jd.framework.json.JDJSON;
import com.jd.framework.network.filedown.PrivacyController;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.jdsdk.network.JDHttpTookit;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/config/RuntimeConfigHelper.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`ADVERTISE_STAT_DATA`、`ANTI_BLOCK_SWITCH`、`API_ADVANCED_MODE`、`BR_COMPRESS_SWITCH`、`BR_INTERCEPTOR`、`BUSINESS_CODE_NO_RETRY_LIST`、`DEFAULT_BUSINESS_CODE_NO_RETRY_LIST`、`DEFAULT_HTTP_CODE_NO_RETRY_LIST`、`DOWNLOAD_ADVANCED_MODE`、`DOWNLOAD_ADVANCED_MODE_V2`、`DOWNLOAD_DOMAIN_LIST`、`DOWNLOAD_DOWNLOAD_USING_BACKUP_V4`。
 *
 * <h3>成员方法（40 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>antiBlockSwitch</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>downloadUseHttpDns</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>enableApiAdvancedMode</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>enableAvailableIpNoWait</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>enableBrCompress</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>enableDownloadAdvancedMode</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>enableDownloadAdvancedModeV2</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>enableDownloadPerfReport</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>enableDownloadSuspend</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>enableDownloadUsingBackupV4</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>enableDownloadUsingEquivalentDomain</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>enableDownloadUsingHttpDns</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>enableDownloadWarm</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>enableEncryptTransmission</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>enableIsolateDownloadUnicon</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>enableJdv</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>enableJsonCodeEventListener</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>enablePreDownloadWarm</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>enableRiskOnf</code></td><td>0</td></tr>
 * <tr><td>20</td><td>public</td><td><code>enableStatisticByFunctionId</code></td><td>0</td></tr>
 * <tr><td>21</td><td>public</td><td><code>enableThreadNumAdapt</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>enableWeakNetworkDetect</code></td><td>0</td></tr>
 * <tr><td>23</td><td>public</td><td><code>forceDisableEncryptFeature</code></td><td>1</td></tr>
 * <tr><td>24</td><td>public</td><td><code>getCodeNoRetryList</code></td><td>1</td></tr>
 * <tr><td>25</td><td>public</td><td><code>getCoreRequestList</code></td><td>0</td></tr>
 * <tr><td>26</td><td>public</td><td><code>getDownloadSuspendWindow</code></td><td>0</td></tr>
 * <tr><td>27</td><td>private</td><td><code>getEncryptFailedThreshold</code></td><td>0</td></tr>
 * <tr><td>28</td><td>public</td><td><code>getIgnoreJDGuardRequestList</code></td><td>0</td></tr>
 * <tr><td>29</td><td>public</td><td><code>getOnlineConnectTimeout</code></td><td>0</td></tr>
 * <tr><td>30</td><td>public</td><td><code>getOnlineReadTimeout</code></td><td>0</td></tr>
 * <tr><td>31</td><td>public</td><td><code>getSlowRequestThreshold</code></td><td>0</td></tr>
 * <tr><td>32</td><td>public</td><td><code>getStatisticFunctionIdSet</code></td><td>0</td></tr>
 * <tr><td>33</td><td>public</td><td><code>getStatisticReportNum</code></td><td>0</td></tr>
 * <tr><td>34</td><td>public</td><td><code>getStatisticReportTimeSpan</code></td><td>0</td></tr>
 * <tr><td>35</td><td>public</td><td><code>isBrotliInterceptorJ</code></td><td>0</td></tr>
 * <tr><td>36</td><td>public</td><td><code>isUseHttps</code></td><td>0</td></tr>
 * <tr><td>37</td><td>public</td><td><code>isUseHttpsForUniformRequest</code></td><td>0</td></tr>
 * <tr><td>38</td><td>public</td><td><code>isUseOkhttp</code></td><td>0</td></tr>
 * <tr><td>39</td><td>public</td><td><code>multiCallbackEnable</code></td><td>0</td></tr>
 * <tr><td>40</td><td>public</td><td><code>onlyReportGatewayError</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class RuntimeConfigHelper {
    public static final String ADVERTISE_STAT_DATA = "advertiseStatData";
    public static final String ANTI_BLOCK_SWITCH = "antiBlockSwitch";
    public static final String API_ADVANCED_MODE = "apiAdvancedMode";
    public static final String BR_COMPRESS_SWITCH = "brCompressSwitch";
    public static final String BR_INTERCEPTOR = "isBrotliInterceptorJ";
    public static final String BUSINESS_CODE_NO_RETRY_LIST = "business_code_no_retry_list";
    public static final String DEFAULT_BUSINESS_CODE_NO_RETRY_LIST = "[\"-1\"]";
    public static final String DEFAULT_HTTP_CODE_NO_RETRY_LIST = "[\"403\"]";
    public static final String DOWNLOAD_ADVANCED_MODE = "downloadAdvancedMode";
    public static final String DOWNLOAD_ADVANCED_MODE_V2 = "downloadAdvancedModeV2";
    public static final String DOWNLOAD_DOMAIN_LIST = "downloadDomainList";
    public static final String DOWNLOAD_DOWNLOAD_USING_BACKUP_V4 = "downloadUsingBackupV4";
    private static final String DOWNLOAD_HTTPDNS_FLAG = "download_httpdns";
    private static final String DOWNLOAD_SUSPEND_WINDOW = "download_suspend_window";
    public static final String DOWNLOAD_USING_EQUIVALENT_DOMAIN = "downloadUsingEquivalentDomain";
    public static final String DOWNLOAD_USING_HTTPDNS = "downloadUsingHttpDns";
    public static final String DOWNLOAD_WARM = "downloadWarm";
    public static final String ENABLE_AVAILABLE_IP_NO_WAIT = "enableAvailableIpNoWait";
    public static final String ENABLE_DOWNLOAD_PERF_REPORT = "enableDownloadPerfReport";
    private static final String ENABLE_DOWNLOAD_SUSPEND = "enable_download_suspend";
    public static final String ENABLE_ISOLATE_DOWNLOAD_UNICON = "enable_isolate_download_unicon";
    private static final String ENABLE_JDV = "enable_jdv";
    public static final String ENABLE_ONLY_REPORT_GATEWAY_ERR = "enableOnlyReportGatewayError";
    private static final String ENABLE_RISK_ONF = "enable_risk_onf";
    private static final String ENABLE_THREAD_NUM_ADAPT = "enable_thread_num_adapt";
    public static final String ENABLE_WEAK_DETECT = "enableWeakNetworkDetect";
    public static final String ENCRYPT_DOMAIN_LIST = "encryptDomainList";
    public static final String ENCRYPT_FAILED_THRESHOLD = "encryptFailedThreshold";
    public static final String ENCRYPT_TRANSMISSION = "encryptTransmission";
    public static final String HTTPS_CONFIG = "httpsDomains";
    public static final String HTTPS_SWITCH = "ishttps";
    public static final String HTTPS_SWITCH_COLOR = "ishttps_gateway";
    public static final String HTTP_CODE_NO_RETRY_LIST = "http_code_no_retry_list";
    public static final String IGNORE_JD_GUARD_REQUEST_LIST = "ignoreJDGuardRequestList";
    public static final String JSON_CODE_EVENT_LISTENER = "jsonCodeEventListener";
    public static final String KEY_BUILD_IN_IP_DEGRADE = "buildInIpDegrade";
    public static final String KEY_HTTP2_PING_CONFIG = "http2pingConfig";
    public static final String KEY_HTTP2_PING_CONFIG_ENABLE = "enable";
    public static final String KEY_HTTP2_PING_CONFIG_INTERVAL = "interval";
    public static final String KEY_OKHTTP_FLAG = "okhttpFlag";
    public static final String KEY_STATISTIC_FUNCTION_ID = "functionIdList";
    public static final String MULTI_CALLBACK = "multiCallback";
    public static final String ONLINE_CONNECT_TIMEOUT = "connect_timeout";
    public static final String ONLINE_READ_TIMEOUT = "read_timeout";
    public static final String PRE_DOWNLOAD_WARM = "preDownloadWarm";
    public static final String SLOW_REQUEST_THRESHOLD = "slowRequestThreshold";
    public static final String START_COLD_REQUEST_LIST = "startColdRequestList";
    public static final String TARO_MAX_DISK_SIZE = "taroMaxDiskSize";
    public static final String TN_MAX_DISK_SIZE = "tnMaxDiskSize";
    public static final String XJ_MAX_DISK_SIZE = "xjMaxDiskSize";
    public static final HashSet<String> sEncryptDomainSet = new HashSet<>();
    private static boolean isForceDisableEncryptFeature = false;
    private static final Set<String> statisticHashSet = new HashSet(2);

    public static boolean antiBlockSwitch() {
        return "1".equals(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(ANTI_BLOCK_SWITCH, "1"));
    }

    public static boolean downloadUseHttpDns() {
        return TextUtils.equals(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(DOWNLOAD_HTTPDNS_FLAG, "0"), "1");
    }

    public static boolean enableApiAdvancedMode() {
        return TextUtils.equals(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(API_ADVANCED_MODE, "1"), "1");
    }

    public static boolean enableAvailableIpNoWait() {
        return TextUtils.equals(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(ENABLE_AVAILABLE_IP_NO_WAIT, "0"), "1");
    }

    public static boolean enableBrCompress() {
        return "1".equals(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(BR_COMPRESS_SWITCH, "0"));
    }

    public static boolean enableDownloadAdvancedMode() {
        return false;
    }

    public static boolean enableDownloadAdvancedModeV2() {
        return TextUtils.equals(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(DOWNLOAD_ADVANCED_MODE_V2, "1"), "1");
    }

    public static boolean enableDownloadPerfReport() {
        return "1".equals(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(ENABLE_DOWNLOAD_PERF_REPORT, "1"));
    }

    public static boolean enableDownloadSuspend() {
        return TextUtils.equals(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(ENABLE_DOWNLOAD_SUSPEND, "1"), "1");
    }

    public static boolean enableDownloadUsingBackupV4() {
        return TextUtils.equals(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(DOWNLOAD_DOWNLOAD_USING_BACKUP_V4, "1"), "1");
    }

    public static boolean enableDownloadUsingEquivalentDomain() {
        return TextUtils.equals(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(DOWNLOAD_USING_EQUIVALENT_DOMAIN, "1"), "1");
    }

    public static boolean enableDownloadUsingHttpDns() {
        return TextUtils.equals(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(DOWNLOAD_USING_HTTPDNS, "1"), "1");
    }

    public static boolean enableDownloadWarm() {
        return TextUtils.equals(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(DOWNLOAD_WARM, "0"), "1");
    }

    public static boolean enableEncryptTransmission(String text2) {
        if (isForceDisableEncryptFeature || InternalConfiguration.encryptFailedNum.get() > getEncryptFailedThreshold()) {
            return false;
        }
        if (!JDHttpTookit.getEngine().isEnableEncryptWhiteList()) {
            return TextUtils.equals(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(ENCRYPT_TRANSMISSION, "1"), "1");
        }
        String dataFromMobileConfig = JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(ENCRYPT_DOMAIN_LIST, InternalConfiguration.UNIFORM_HOST);
        try {
            if (!TextUtils.isEmpty(dataFromMobileConfig)) {
                String[] strArrSplit = dataFromMobileConfig.split(",");
                if (strArrSplit.length > 0) {
                    for (String text22 : strArrSplit) {
                        HashSet<String> hashSet = sEncryptDomainSet;
                        if (!hashSet.contains(text22)) {
                            hashSet.add(text22);
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return TextUtils.equals(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(ENCRYPT_TRANSMISSION, "1"), "1") && sEncryptDomainSet.contains(text2);
    }

    public static boolean enableIsolateDownloadUnicon() {
        return TextUtils.equals(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(ENABLE_ISOLATE_DOWNLOAD_UNICON, "1"), "1");
    }

    public static boolean enableJdv() {
        return TextUtils.equals(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(ENABLE_JDV, "0"), "1");
    }

    public static boolean enableJsonCodeEventListener() {
        return TextUtils.equals(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(JSON_CODE_EVENT_LISTENER, "0"), "1");
    }

    public static boolean enablePreDownloadWarm() {
        return TextUtils.equals(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig("XDownloader", "feature", PRE_DOWNLOAD_WARM, "1"), "1");
    }

    public static boolean enableRiskOnf() {
        return "1".equals(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(ENABLE_RISK_ONF, "1"));
    }

    public static boolean enableStatisticByFunctionId() {
        return TextUtils.equals(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig("JDHttpToolKit", "statistic", "enable", "0"), "1");
    }

    public static boolean enableThreadNumAdapt() {
        return TextUtils.equals(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(ENABLE_THREAD_NUM_ADAPT, "1"), "1");
    }

    public static boolean enableWeakNetworkDetect() {
        return "1".equals(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(ENABLE_WEAK_DETECT, "0"));
    }

    public static void forceDisableEncryptFeature(boolean flag) {
        isForceDisableEncryptFeature = flag;
    }

    public static List<String> getCodeNoRetryList(String text2) {
        try {
            return JDJSON.parseArray(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(text2, TextUtils.equals(text2, HTTP_CODE_NO_RETRY_LIST) ? DEFAULT_HTTP_CODE_NO_RETRY_LIST : DEFAULT_BUSINESS_CODE_NO_RETRY_LIST), String.class);
        } catch (Throwable unused) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(TextUtils.equals(text2, HTTP_CODE_NO_RETRY_LIST) ? "403" : "-1");
            return arrayList;
        }
    }

    public static List<String> getCoreRequestList() {
        try {
            String dataFromMobileConfig = JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(START_COLD_REQUEST_LIST, "");
            if (TextUtils.isEmpty(dataFromMobileConfig)) {
                return null;
            }
            return JDJSON.parseArray(dataFromMobileConfig, String.class);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static long getDownloadSuspendWindow() {
        long value;
        String dataFromMobileConfig = JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(DOWNLOAD_SUSPEND_WINDOW, "");
        if (TextUtils.isEmpty(dataFromMobileConfig)) {
            return PrivacyController.DEFAULT_DOWNLOAD_WINDOW;
        }
        try {
            value = (int) (Float.parseFloat(dataFromMobileConfig) * 60.0f * 1000.0f);
        } catch (Throwable unused) {
            value = 0;
        }
        return value > 0 ? value : PrivacyController.DEFAULT_DOWNLOAD_WINDOW;
    }

    private static int getEncryptFailedThreshold() {
        int index;
        String dataFromMobileConfig = JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(ENCRYPT_FAILED_THRESHOLD, "0");
        if (TextUtils.isEmpty(dataFromMobileConfig)) {
            index = 0;
        } else {
            try {
                index = Integer.parseInt(dataFromMobileConfig);
            } catch (Throwable unused) {
                index = 0;
            }
        }
        if (index > 0) {
            return index;
        }
        return 3;
    }

    public static List<String> getIgnoreJDGuardRequestList() {
        try {
            String dataFromMobileConfig = JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(IGNORE_JD_GUARD_REQUEST_LIST, "");
            if (TextUtils.isEmpty(dataFromMobileConfig)) {
                return null;
            }
            return JDJSON.parseArray(dataFromMobileConfig, String.class);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int getOnlineConnectTimeout() {
        return Integer.valueOf(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(ONLINE_CONNECT_TIMEOUT, "0")).intValue();
    }

    public static int getOnlineReadTimeout() {
        return Integer.valueOf(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(ONLINE_READ_TIMEOUT, "0")).intValue();
    }

    public static int getSlowRequestThreshold() {
        try {
            return Integer.parseInt(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(SLOW_REQUEST_THRESHOLD, "5"));
        } catch (Throwable unused) {
            return Integer.parseInt("5");
        }
    }

    public static Set<String> getStatisticFunctionIdSet() {
        List array;
        if (!enableStatisticByFunctionId()) {
            return statisticHashSet;
        }
        Set<String> set = statisticHashSet;
        if (!set.isEmpty()) {
            return set;
        }
        synchronized (set) {
            try {
                if (set.isEmpty()) {
                    try {
                        array = JDJSON.parseArray(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig("JDHttpToolKit", "statistic", KEY_STATISTIC_FUNCTION_ID, TNConstants.EMPTY_JSON_ARRAY_STR), String.class);
                    } catch (Throwable unused) {
                        array = null;
                    }
                    if (array != null && !array.isEmpty()) {
                        statisticHashSet.addAll(array);
                    }
                }
            } catch (Throwable error2) {
                throw error2;
            }
        }
        return statisticHashSet;
    }

    public static int getStatisticReportNum() {
        return Integer.parseInt(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig("JDHttpToolKit", "statistic", "dataNum", "5"));
    }

    public static int getStatisticReportTimeSpan() {
        return Integer.parseInt(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig("JDHttpToolKit", "statistic", "timeSpan", "60000"));
    }

    public static boolean isBrotliInterceptorJ() {
        return "1".equals(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(BR_INTERCEPTOR, "0"));
    }

    public static boolean isUseHttps() {
        String dataFromMobileConfig = JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(HTTPS_SWITCH, "1");
        return TextUtils.isEmpty(dataFromMobileConfig) || TextUtils.equals("1", dataFromMobileConfig);
    }

    public static boolean isUseHttpsForUniformRequest() {
        String dataFromMobileConfig = JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(HTTPS_SWITCH_COLOR, "1");
        return TextUtils.isEmpty(dataFromMobileConfig) || TextUtils.equals("1", dataFromMobileConfig);
    }

    public static boolean isUseOkhttp() {
        return true;
    }

    public static boolean multiCallbackEnable() {
        return TextUtils.equals(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(MULTI_CALLBACK, "0"), "1");
    }

    public static boolean onlyReportGatewayError() {
        return "1".equals(JDHttpTookit.getEngine().getRuntimeConfigImpl().getDataFromMobileConfig(ENABLE_ONLY_REPORT_GATEWAY_ERR, "1"));
    }
}
