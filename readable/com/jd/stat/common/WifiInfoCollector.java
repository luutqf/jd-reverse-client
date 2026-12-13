package com.jd.stat.common;

import android.content.Context;
import org.json.JSONObject;
import java.util.Map;

/**
 * WiFi 信息采集（原混淆类 {@code com.jd.stat.common.WifiInfoCollector}，57 行）。
 *
 * <ConnectivityUtils>两类 WiFi 数据：
 * <ul>
 *   <li>{@link #getWIFIList(Context)}：周围 BSSID → SSID 映射（BaseInfo.getWifiBssidAndSsidMap）：
 *       <pre>{"mac": {"joinable": true, "mac": ..., "SSID": ...}}</pre></li>
 *   <li>{@link #AndroidIdFallbackReader(Context)}：当前连接 WiFi（SSID + BSSID，去除引号）。</li>
 * </ul>
 *
 * <ConnectivityUtils>被特征采集（wifiBssid/wifiSsid）与风控环境判断使用。
 */
public class WifiInfoCollector {

    /** 周围 WiFi 列表（原私有方法 a）。 */
    private static JSONObject getWIFIList(Context context) throws Exception {
        JSONObject result = new JSONObject();
        for (Map.Entry<String, String> entry :
                com.jingdong.sdk.baseinfo.BaseInfo
                        .getWifiBssidAndSsidMap(context).entrySet()) {
            JSONObject item = new JSONObject();
            item.put("joinable", true);
            item.put("mac", entry.getKey());
            item.put("SSID", entry.getValue());
            result.put(entry.getKey(), item);
        }
        return result;
    }

    /** 当前 WiFi（原私有方法 AndroidIdFallbackReader）。 */
    private static JSONObject AndroidIdFallbackReader(Context context) throws Exception {
        JSONObject result = new JSONObject();
        if (context == null) {
            return result;
        }
        String ssid = com.jingdong.sdk.baseinfo.BaseInfo.getWifiSSID(context);
        JSONObject item = new JSONObject();
        if (ssid != null && ssid.length() > 1
                && ssid.charAt(0) == '"' && ssid.charAt(ssid.length() - 1) == '"') {
            ssid = ssid.substring(1, ssid.length() - 1);
        }
        item.put("SSID", ssid);
        item.put("mac", com.jingdong.sdk.baseinfo.BaseInfo.getWifiBSSID(context));
        result.put("wifi", item);
        return result;
    }

    /** 采集入口（原方法 getWIFIList(Context) 语义）。 */
    public static JSONObject collect(Context context) {
        try {
            JSONObject result = getWIFIList(context);
            result.put("current", AndroidIdFallbackReader(context));
            return result;
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }
}
