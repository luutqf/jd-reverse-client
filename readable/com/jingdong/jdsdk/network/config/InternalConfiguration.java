package com.jingdong.jdsdk.network.config;

import android.text.TextUtils;
import com.jingdong.app.mall.bundle.jdattract.widget.model.JdAttractPushTemplateModel;
import com.jingdong.manto.sdk.api.IMantoServerRequester;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/config/InternalConfiguration.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`ATTEMPTS`、`ATTEMPTS_TIME`、`CLIENT`、`CONNECT_TIMEOUT`、`CONNECT_TIMEOUT_FOR_2G`、`CONNECT_TIMEOUT_FOR_WIFI`、`DEFAULT_ENCRYPT_FAILED_THRESHOLD`、`HOST`、`HOST_SSE`、`PRIVATE_PROTOCOL_HOST`、`READ_TIMEOUT`、`READ_TIMEOUT_FOR_WIFI`。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getProperty</code></td><td>1</td></tr>
 * <tr><td>2</td><td>private</td><td><code>init</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>isBetaHost</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>isColorHost</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getProperty</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class InternalConfiguration {
    public static final String ATTEMPTS = "attempts";
    public static final String ATTEMPTS_TIME = "attemptsTime";
    public static final String CLIENT = "client";
    public static final String CONNECT_TIMEOUT = "connectTimeout";
    public static final String CONNECT_TIMEOUT_FOR_2G = "connectTimeoutFor2G";
    public static final String CONNECT_TIMEOUT_FOR_WIFI = "connectTimeoutForWIFI";
    public static final int DEFAULT_ENCRYPT_FAILED_THRESHOLD = 3;
    public static final String HOST = "host";
    public static final String HOST_SSE = "hostSse";
    public static final String PRIVATE_PROTOCOL_HOST = "speedv4-bbr.m.jd.com";
    public static final String READ_TIMEOUT = "readTimeout";
    public static final String READ_TIMEOUT_FOR_WIFI = "readTimeoutForWIFI";
    public static final String REQUEST_METHOD = "requestMethod";
    public static final String TEST_MODE = "testMode";
    public static String UNIFORM_HOST = "api.m.jd.com";
    public static final String UNIFORM_HOST_BETA = "beta-api.m.jd.com";
    public static final String UNIFORM_HOST_CARE = "api.m.jd.care";
    public static String UNIFORM_HOST_H3 = "api-q.m.jd.com";
    public static final String UNIFORM_HOST_SSE = "api-ai.jd.com";
    public static final String UNIFORM_HOST_TEST = "api.jdtest.net";
    public static AtomicInteger encryptFailedNum = new AtomicInteger(0);
    private static Map<String, String> localProperties;

    public static String getProperty(String text2) {
        return getProperty(text2, null);
    }

    private static synchronized void init() {
        if (localProperties != null) {
            return;
        }
        HashMap map = new HashMap();
        localProperties = map;
        map.put("connectTimeout", JdAttractPushTemplateModel.TEMPLATE_TYPE_DEFAULT);
        localProperties.put("connectTimeoutFor2G", "20000");
        localProperties.put("connectTimeoutForWIFI", JdAttractPushTemplateModel.TEMPLATE_TYPE_DEFAULT);
        localProperties.put("readTimeout", "15000");
        localProperties.put("readTimeoutForWIFI", JdAttractPushTemplateModel.TEMPLATE_TYPE_DEFAULT);
        localProperties.put("attempts", "3");
        localProperties.put("attemptsTime", "0");
        localProperties.put("requestMethod", IMantoServerRequester.POST);
        localProperties.put("host", UNIFORM_HOST);
        localProperties.put(HOST_SSE, "api-ai.jd.com");
        localProperties.put("client", "android");
    }

    public static boolean isBetaHost(String text2) {
        return TextUtils.equals("api.m.jd.care", text2) || TextUtils.equals("beta-api.m.jd.com", text2);
    }

    public static boolean isColorHost(String text2) {
        return TextUtils.equals(text2, UNIFORM_HOST) || TextUtils.equals(text2, "api.m.jd.care") || TextUtils.equals(text2, "beta-api.m.jd.com");
    }

    public static String getProperty(String text2, String text22) {
        init();
        String text3 = localProperties.get(text2);
        return text3 == null ? text22 : text3;
    }
}
