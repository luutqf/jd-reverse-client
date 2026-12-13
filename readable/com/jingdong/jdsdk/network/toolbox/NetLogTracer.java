package com.jingdong.jdsdk.network.toolbox;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.sdk.oklog.OKLog;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/NetLogTracer.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`COMMA`、`DEFAULT_VALUE`、`SECTION`、`TAG`、`mBizType`、`mCommonInfo`、`mExtraInfo`、`mRequestType`、`domain`、`executionTime`、`success`、`businessErrorCode`。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>toString</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>isAvailable</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>traceNetLog</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class NetLogTracer {
    public static final String COMMA = ",";
    public static final String DEFAULT_VALUE = "$";
    private static final String DIVIDER = "|";
    private static final String IS_NOT_TRUNCATED = "N";
    private static final String IS_TRUNCATED = "Y";
    public static final String SECTION = " - ";
    public static final String TAG = "NetLogTracer";
    public BizType mBizType;
    public CommonInfo mCommonInfo;
    public ExtraInfo mExtraInfo;
    public RequestType mRequestType;
    private String mTruncated = "N";

    public static class BizType {
        private static final String POSTFIX = ")";
        private static final String PREFIX = "BIZ_S(";
        public String domain = NetLogTracer.DEFAULT_VALUE;
        public long executionTime = 0;
        public boolean success = false;
        public String businessErrorCode = NetLogTracer.DEFAULT_VALUE;
        public String businessKey = NetLogTracer.DEFAULT_VALUE;
        public String errorDetails = NetLogTracer.DEFAULT_VALUE;

        @NonNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(PREFIX);
            sb2.append(this.domain);
            sb2.append(",");
            sb2.append(this.executionTime);
            sb2.append(",");
            sb2.append(this.success ? "Y" : "N");
            sb2.append(",");
            sb2.append(this.businessErrorCode);
            sb2.append(",");
            sb2.append(this.businessKey);
            sb2.append(",");
            sb2.append(this.errorDetails);
            sb2.append(POSTFIX);
            return sb2.toString();
        }
    }

    public static class CommonInfo {
        public static final String LOG_LEVEL_ERROR = "ERROR";
        public static final String LOG_LEVEL_INFO = "INFO";
        private static final String LOG_VERSION = "V1";
        private static final String MODULE_NAME = "network";
        public String placeholder1;
        public String placeholder2;
        public String placeholder3;
        public String placeholder4;
        public String placeholder5;
        public String placeholder6;
        public Long requestTimestamp = Long.valueOf(System.currentTimeMillis());
        public String logLevel = LOG_LEVEL_INFO;
        private final String logVersion = LOG_VERSION;
        public String traceId = NetLogTracer.DEFAULT_VALUE;
        public String requestId = NetLogTracer.DEFAULT_VALUE;
        private final String moduleName = "network";

        @NonNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.requestTimestamp);
            sb2.append("|");
            sb2.append(this.logLevel);
            sb2.append("|");
            sb2.append(LOG_VERSION);
            sb2.append("|");
            sb2.append(this.traceId);
            sb2.append("|");
            sb2.append(this.requestId);
            sb2.append("|");
            sb2.append("network");
            sb2.append("|");
            if (!TextUtils.isEmpty(this.placeholder1)) {
                sb2.append(this.placeholder1);
            }
            sb2.append("|");
            if (!TextUtils.isEmpty(this.placeholder2)) {
                sb2.append(this.placeholder1);
            }
            sb2.append("|");
            if (!TextUtils.isEmpty(this.placeholder3)) {
                sb2.append(this.placeholder1);
            }
            sb2.append("|");
            if (!TextUtils.isEmpty(this.placeholder4)) {
                sb2.append(this.placeholder1);
            }
            sb2.append("|");
            if (!TextUtils.isEmpty(this.placeholder5)) {
                sb2.append(this.placeholder1);
            }
            sb2.append("|");
            if (!TextUtils.isEmpty(this.placeholder6)) {
                sb2.append(this.placeholder1);
            }
            sb2.append("|");
            return sb2.toString();
        }
    }

    public static class ExtraInfo {
        private static final String POSTFIX = ")";
        private static final String PREFIX = "MODULE(";
        public Map<String, String> extraInfo;
        public Map<String, String> moduleCommonInfo;

        public boolean isAvailable() {
            Map<String, String> map;
            Map<String, String> map2 = this.moduleCommonInfo;
            return ((map2 == null || map2.isEmpty()) && ((map = this.extraInfo) == null || map.isEmpty())) ? false : true;
        }

        @NonNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            Map<String, String> map = this.moduleCommonInfo;
            if (map != null && !map.isEmpty()) {
                sb2.append(PREFIX);
                for (Map.Entry<String, String> entry : this.moduleCommonInfo.entrySet()) {
                    String.format("%s=%s", entry.getKey(), entry.getValue());
                }
                String string = sb2.toString();
                if (string.endsWith(",")) {
                    string = string.substring(0, string.length() - 1);
                }
                sb2.append(string);
                sb2.append(POSTFIX);
            }
            Map<String, String> map2 = this.extraInfo;
            if (map2 != null && !map2.isEmpty()) {
                for (Map.Entry<String, String> entry2 : this.extraInfo.entrySet()) {
                    String.format("%s=%s", entry2.getKey(), entry2.getValue());
                }
                String string2 = sb2.toString();
                if (string2.endsWith(",")) {
                    string2 = string2.substring(0, string2.length() - 1);
                }
                if (sb2.length() > 0) {
                    sb2.append(",");
                }
                sb2.append(string2);
            }
            return sb2.toString();
        }
    }

    public static class RequestType {
        public static final String GET = "GET";
        public static final String POST = "POST";
        private static final String POSTFIX = ")";
        private static final String PREFIX = "RPC(";
        public String url;
        public String method = "POST";
        public String errorCode = "-1";
        public String businessParams = NetLogTracer.DEFAULT_VALUE;

        @NonNull
        public String toString() {
            return PREFIX + this.method + "," + this.url + "," + this.errorCode + "," + this.businessParams + POSTFIX;
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fb A[Catch: all -> 0x002d, TryCatch #0 {all -> 0x002d, blocks: (B:3:0x0002, B:5:0x0008, B:8:0x0014, B:10:0x0022, B:12:0x0026, B:16:0x0031, B:19:0x003c, B:23:0x004f, B:25:0x0053, B:26:0x0061, B:28:0x0072, B:29:0x007a, B:31:0x008b, B:32:0x0093, B:35:0x00a1, B:37:0x00ab, B:39:0x00b1, B:41:0x00bb, B:43:0x00cd, B:44:0x00dd, B:48:0x00f7, B:50:0x00fb, B:51:0x0105, B:56:0x011f, B:58:0x013a, B:59:0x0143, B:61:0x0160, B:63:0x016a, B:65:0x016e, B:66:0x0183, B:53:0x010a, B:55:0x0110, B:34:0x0098), top: B:73:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0108  */
    /* JADX WARN: Code duplicated, block: B:58:0x013a A[Catch: all -> 0x002d, TryCatch #0 {all -> 0x002d, blocks: (B:3:0x0002, B:5:0x0008, B:8:0x0014, B:10:0x0022, B:12:0x0026, B:16:0x0031, B:19:0x003c, B:23:0x004f, B:25:0x0053, B:26:0x0061, B:28:0x0072, B:29:0x007a, B:31:0x008b, B:32:0x0093, B:35:0x00a1, B:37:0x00ab, B:39:0x00b1, B:41:0x00bb, B:43:0x00cd, B:44:0x00dd, B:48:0x00f7, B:50:0x00fb, B:51:0x0105, B:56:0x011f, B:58:0x013a, B:59:0x0143, B:61:0x0160, B:63:0x016a, B:65:0x016e, B:66:0x0183, B:53:0x010a, B:55:0x0110, B:34:0x0098), top: B:73:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0160 A[Catch: all -> 0x002d, TryCatch #0 {all -> 0x002d, blocks: (B:3:0x0002, B:5:0x0008, B:8:0x0014, B:10:0x0022, B:12:0x0026, B:16:0x0031, B:19:0x003c, B:23:0x004f, B:25:0x0053, B:26:0x0061, B:28:0x0072, B:29:0x007a, B:31:0x008b, B:32:0x0093, B:35:0x00a1, B:37:0x00ab, B:39:0x00b1, B:41:0x00bb, B:43:0x00cd, B:44:0x00dd, B:48:0x00f7, B:50:0x00fb, B:51:0x0105, B:56:0x011f, B:58:0x013a, B:59:0x0143, B:61:0x0160, B:63:0x016a, B:65:0x016e, B:66:0x0183, B:53:0x010a, B:55:0x0110, B:34:0x0098), top: B:73:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:76:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    public static void traceNetLog(boolean flag, HttpResponse httpResponse, HttpSetting httpSetting, HttpError httpError) {
        String strValueOf;
        String text2;
        RequestType requestType;
        String strValueOf2;
        String string;
        try {
            if (JDHttpTookit.getEngine() != null && JDHttpTookit.getEngine().getNetLogTracer() != null) {
                if (!JDHttpTookit.getEngine().getNetLogTracer().isEnable()) {
                    if (OKLog.D) {
                        OKLog.e(TAG, "功能开关未开启");
                        return;
                    }
                    return;
                }
                if (TextUtils.isEmpty(httpSetting.getFunctionId())) {
                    return;
                }
                NetLogTracer netLogTracer = new NetLogTracer();
                CommonInfo commonInfo = new CommonInfo();
                netLogTracer.mCommonInfo = commonInfo;
                commonInfo.logLevel = flag ? CommonInfo.LOG_LEVEL_INFO : CommonInfo.LOG_LEVEL_ERROR;
                if (httpResponse != null) {
                    commonInfo.traceId = httpResponse.getTraceId();
                    netLogTracer.mCommonInfo.requestId = httpResponse.getRequestId();
                }
                netLogTracer.mBizType = new BizType();
                if (!TextUtils.isEmpty(httpSetting.getHost())) {
                    netLogTracer.mBizType.domain = httpSetting.getHost();
                }
                netLogTracer.mBizType.executionTime = System.currentTimeMillis() - httpSetting.startProcessTime;
                BizType bizType = netLogTracer.mBizType;
                bizType.success = flag;
                if (httpResponse == null) {
                    if (httpError != null) {
                        strValueOf = String.valueOf(httpError.getJsonCode());
                    }
                    netLogTracer.mBizType.businessKey = httpSetting.getFunctionId();
                    if (httpError != null && httpError.getException() != null && httpError.getException().getCause() != null && !TextUtils.isEmpty(httpError.getException().getCause().getMessage())) {
                        netLogTracer.mBizType.errorDetails = httpError.getException().getCause().getMessage();
                    }
                    RequestType requestType2 = new RequestType();
                    netLogTracer.mRequestType = requestType2;
                    requestType2.url = httpSetting.getUrl();
                    RequestType requestType3 = netLogTracer.mRequestType;
                    if (httpSetting.isPost()) {
                        text2 = "POST";
                    } else {
                        text2 = "GET";
                    }
                    requestType3.method = text2;
                    if (httpResponse != null) {
                        if (httpError != null && httpError.getHttpResponse() != null) {
                            requestType = netLogTracer.mRequestType;
                            strValueOf2 = String.valueOf(httpError.getHttpResponse().getStatusCode());
                        }
                        netLogTracer.mRequestType.businessParams = httpSetting.getJsonParamsString();
                        netLogTracer.mExtraInfo = new ExtraInfo();
                        string = netLogTracer.toString();
                        if (string.length() > 4096) {
                            netLogTracer.mTruncated = "Y";
                            string = string.substring(0, 4096);
                        }
                        String text22 = netLogTracer.mTruncated + "|" + string;
                        if (JDHttpTookit.getEngine() != null || JDHttpTookit.getEngine().getNetLogTracer() == null) {
                        }
                        if (OKLog.D) {
                            OKLog.d(TAG, "traceLog:" + text22);
                        }
                        JDHttpTookit.getEngine().getNetLogTracer().write2LogX(text22);
                        return;
                    }
                    requestType = netLogTracer.mRequestType;
                    strValueOf2 = String.valueOf(httpResponse.getStatusCode());
                    requestType.errorCode = strValueOf2;
                    netLogTracer.mRequestType.businessParams = httpSetting.getJsonParamsString();
                    netLogTracer.mExtraInfo = new ExtraInfo();
                    string = netLogTracer.toString();
                    if (string.length() > 4096) {
                        netLogTracer.mTruncated = "Y";
                        string = string.substring(0, 4096);
                    }
                    String text3 = netLogTracer.mTruncated + "|" + string;
                    if (JDHttpTookit.getEngine() != null) {
                    }
                }
                strValueOf = String.valueOf(httpResponse.getCode());
                bizType.businessErrorCode = strValueOf;
                netLogTracer.mBizType.businessKey = httpSetting.getFunctionId();
                if (httpError != null) {
                    netLogTracer.mBizType.errorDetails = httpError.getException().getCause().getMessage();
                }
                RequestType requestType4 = new RequestType();
                netLogTracer.mRequestType = requestType4;
                requestType4.url = httpSetting.getUrl();
                RequestType requestType5 = netLogTracer.mRequestType;
                if (httpSetting.isPost()) {
                    text2 = "POST";
                } else {
                    text2 = "GET";
                }
                requestType5.method = text2;
                if (httpResponse != null) {
                    if (httpError != null) {
                        requestType = netLogTracer.mRequestType;
                        strValueOf2 = String.valueOf(httpError.getHttpResponse().getStatusCode());
                    }
                    netLogTracer.mRequestType.businessParams = httpSetting.getJsonParamsString();
                    netLogTracer.mExtraInfo = new ExtraInfo();
                    string = netLogTracer.toString();
                    if (string.length() > 4096) {
                        netLogTracer.mTruncated = "Y";
                        string = string.substring(0, 4096);
                    }
                    String text4 = netLogTracer.mTruncated + "|" + string;
                    if (JDHttpTookit.getEngine() != null) {
                    }
                }
                requestType = netLogTracer.mRequestType;
                strValueOf2 = String.valueOf(httpResponse.getStatusCode());
                requestType.errorCode = strValueOf2;
                netLogTracer.mRequestType.businessParams = httpSetting.getJsonParamsString();
                netLogTracer.mExtraInfo = new ExtraInfo();
                string = netLogTracer.toString();
                if (string.length() > 4096) {
                    netLogTracer.mTruncated = "Y";
                    string = string.substring(0, 4096);
                }
                String text5 = netLogTracer.mTruncated + "|" + string;
                if (JDHttpTookit.getEngine() != null) {
                }
            }
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.e(TAG, "traceLog error: " + error2);
                error2.printStackTrace();
            }
        }
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        CommonInfo commonInfo = this.mCommonInfo;
        if (commonInfo != null) {
            sb2.append(commonInfo);
        }
        if (sb2.length() > 0) {
            sb2.append(SECTION);
        }
        BizType bizType = this.mBizType;
        if (bizType != null) {
            sb2.append(bizType);
        }
        if (this.mRequestType != null) {
            if (sb2.length() > 0) {
                sb2.append(",");
            }
            sb2.append(this.mRequestType);
        }
        ExtraInfo extraInfo = this.mExtraInfo;
        if (extraInfo != null && extraInfo.isAvailable()) {
            if (sb2.length() > 0) {
                sb2.append(",");
            }
            sb2.append(this.mExtraInfo);
        }
        return sb2.toString();
    }
}
