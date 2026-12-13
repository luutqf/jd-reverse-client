package com.jingdong.jdsdk.network.config;

import com.jd.framework.json.JDJSON;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.network.dependency.IRuntimeConfig;
import com.jingdong.jdsdk.network.utils.NetLog;
import com.jingdong.jdsdk.utils.NetworkSharePreferenceUtil;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/config/NetworkDispatchConfig.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`PP_DEBUG_VIP`。
 *
 * <h3>成员方法（18 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>getBoolean</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getCallTimeoutMs</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getConnectTimeoutMs</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getHttpNoRetryCodes</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getInteractiveWhitelist</code></td><td>0</td></tr>
 * <tr><td>6</td><td>private</td><td><code>getPositiveInt</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getPrivateProtocolFailureThreshold</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getProtocolFailureExclusions</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getProtocolFallbackExclusions</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getReadTimeoutMs</code></td><td>0</td></tr>
 * <tr><td>11</td><td>private</td><td><code>getStringList</code></td><td>3</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getUnitHostBlacklist</code></td><td>0</td></tr>
 * <tr><td>13</td><td>private</td><td><code>getValue</code></td><td>2</td></tr>
 * <tr><td>14</td><td>public</td><td><code>isEnabled</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>isPpDebugMode</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>isProtocolFallbackEnabled</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>isUnitHostEnabled</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>setPpDebugMode</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class NetworkDispatchConfig {
    private static final List<String> DEFAULT_FAILURE_EXCLUSIONS = Arrays.asList("java.net.SocketTimeoutException", "server response code:", "Open connection failed", "engine bridge not initialized", "online switch closed", "conscrypt disable");
    private static final List<String> DEFAULT_UNIT_HOST_BLACKLIST = Arrays.asList("welcomeHome", "uniformRecommend9c", "uniformRecommend71c");
    private static final String GROUP = "networkDispatch";
    private static final String PP_DEBUG_MODE_KEY = "pp_debug_mode";
    public static final String PP_DEBUG_VIP = "172.28.54.72";
    private static final String SPACE = "JDHttpToolKit";
    private static final String TAG = "NetworkDispatchConfig";

    private NetworkDispatchConfig() {
    }

    private static boolean getBoolean(String text, boolean flag) {
        return "1".equals(getValue(text, flag ? "1" : "0"));
    }

    public static int getCallTimeoutMs() {
        return getPositiveInt("callTimeoutMs", 10000);
    }

    public static int getConnectTimeoutMs() {
        return getPositiveInt("connectTimeoutMs", 10000);
    }

    public static List<String> getHttpNoRetryCodes() {
        return getStringList("httpNoRetryCodes", RuntimeConfigHelper.DEFAULT_HTTP_CODE_NO_RETRY_LIST, Arrays.asList("403"));
    }

    public static List<String> getInteractiveWhitelist() {
        return getStringList("qosInteractiveWhitelist", TNConstants.EMPTY_JSON_ARRAY_STR, Collections.emptyList());
    }

    private static int getPositiveInt(String text, int index) {
        try {
            int index12 = Integer.parseInt(getValue(text, String.valueOf(index)));
            return index12 > 0 ? index12 : index;
        } catch (RuntimeException error11) {
            NetLog.getWByString(TAG, "Invalid " + text + ": " + error11);
        }
    }

    public static int getPrivateProtocolFailureThreshold() {
        return getPositiveInt("privateProtocolFailureThreshold", 3);
    }

    public static List<String> getProtocolFailureExclusions() {
        return getStringList("protocolFailureExclusions", TNConstants.EMPTY_JSON_ARRAY_STR, DEFAULT_FAILURE_EXCLUSIONS);
    }

    public static List<String> getProtocolFallbackExclusions() {
        return getStringList("protocolFallbackExclusions", TNConstants.EMPTY_JSON_ARRAY_STR, Collections.emptyList());
    }

    public static int getReadTimeoutMs() {
        return getPositiveInt("readTimeoutMs", 10000);
    }

    private static List<String> getStringList(String text, String text2, List<String> list) {
        try {
            List<String> array = JDJSON.parseArray(getValue(text, text2), String.class);
            return (array == null || array.isEmpty()) ? list : array;
        } catch (RuntimeException error11) {
            NetLog.getWByString(TAG, "Invalid " + text + ": " + error11);
        }
    }

    public static List<String> getUnitHostBlacklist() {
        return getStringList("unitHostBlacklist", "", DEFAULT_UNIT_HOST_BLACKLIST);
    }

    private static String getValue(String text, String text2) {
        IRuntimeConfig runtimeConfigImpl;
        String dataFromMobileConfig;
        try {
            JDHttpTookit.Engine engine = JDHttpTookit.getEngine();
            return (engine == null || (runtimeConfigImpl = engine.getRuntimeConfigImpl()) == null || (dataFromMobileConfig = runtimeConfigImpl.getDataFromMobileConfig("JDHttpToolKit", GROUP, text, text2)) == null) ? text2 : dataFromMobileConfig;
        } catch (Exception error11) {
            NetLog.getWByString(TAG, "Unavailable " + text + ": " + error11);
        }
    }

    public static boolean isEnabled() {
        return getBoolean("dispatchEnabled", false);
    }

    public static boolean isPpDebugMode() {
        return NetworkSharePreferenceUtil.getBoolean(PP_DEBUG_MODE_KEY, false);
    }

    public static boolean isProtocolFallbackEnabled() {
        return getBoolean("protocolFallbackEnabled", false);
    }

    public static boolean isUnitHostEnabled() {
        return getBoolean("unitHostEnabled", true);
    }

    public static void setPpDebugMode(boolean flag) {
        NetworkSharePreferenceUtil.putBoolean(PP_DEBUG_MODE_KEY, flag);
    }
}
