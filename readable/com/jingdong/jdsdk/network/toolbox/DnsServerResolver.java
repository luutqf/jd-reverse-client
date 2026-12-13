package com.jingdong.jdsdk.network.toolbox;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.RouteInfo;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/**
 * DNS 服务器解析器（原混淆类 {@code com.jingdong.jdsdk.network.toolbox.DnsServerResolver}，
 * 107 行）。
 *
 * <p>采集当前设备的 DNS 服务器地址（IPv6），供网络诊断/上报：
 * <ul>
 *   <li>{@link #getServers(Context)}（原方法 getServers）：返回 JSON 数组字符串（如
 *       `["2408:...","2408:..."]`）；</li>
 *   <li>{@link #getServersMethodConnectivityManager(Context)}：遍历
 *       `ConnectivityManager.getAllNetworks()` → 已连接网络的 LinkProperties →
 *       DNS 服务器（仅 IPv6），优先默认路由网络；</li>
 *   <li>{@link #linkPropertiesHasDefaultRoute(LinkProperties)}：判断是否默认路由。</li>
 * </ul>
 *
 * <p>可读化说明：原私有方法 arrayToJsonStr/getServersMethodConnectivityManager/
 * linkPropertiesHasDefaultRoute 已语义化。
 */
public class DnsServerResolver {

    /** 列表 → JSON 字符串（原私有方法 arrayToJsonStr）。 */
    private static String arrayToJsonStr(ArrayList<String> list) {
        if (list == null) {
            return "";
        }
        try {
            return new JSONArray((Collection) list).toString();
        } catch (Throwable error2) {
            error2.printStackTrace();
            return "";
        }
    }

    /** 获取 DNS 服务器 JSON（原方法 getServers）。 */
    public static String getServers(Context context) {
        ArrayList<String> servers = new ArrayList<>();
        String[] resolved = getServersMethodConnectivityManager(context);
        if (resolved == null || resolved.length <= 0) {
            return arrayToJsonStr(servers);
        }
        servers.addAll(Arrays.asList(resolved));
        return arrayToJsonStr(servers);
    }

    /**
     * ConnectivityManager 路径解析 DNS（原私有方法 getServersMethodConnectivityManager）：
     * <pre>
     * context 空 → null
     * 遍历 getAllNetworks()：
     *   已连接 → LinkProperties.getDnsServers()
     *   IPv6 地址 → 加入列表（默认路由网络优先，兼容旧分支）
     * 空则回退备用列表；无结果 → null
     * </pre>
     */
    private static String[] getServersMethodConnectivityManager(Context context) {
        if (context == null) {
            return null;
        }
        try {
            ArrayList<String> primary = new ArrayList<>();
            ArrayList<String> fallback = new ArrayList<>();
            ConnectivityManager manager =
                    (ConnectivityManager) context.getSystemService("connectivity");
            if (manager != null) {
                for (Network network : manager.getAllNetworks()) {
                    if (!manager.getNetworkInfo(network).isConnected()) {
                        continue;
                    }
                    LinkProperties linkProperties = manager.getLinkProperties(network);
                    List<InetAddress> dnsServers = linkProperties.getDnsServers();
                    if (linkPropertiesHasDefaultRoute(linkProperties)) {
                        for (InetAddress address : dnsServers) {
                            if (address instanceof Inet6Address) {
                                primary.add(address.getHostAddress());
                            }
                        }
                    } else {
                        for (InetAddress address : dnsServers) {
                            if (address instanceof Inet6Address) {
                                fallback.add(address.getHostAddress());
                            }
                        }
                    }
                }
            }
            if (primary.isEmpty()) {
                primary.addAll(fallback);
            }
            if (primary.size() > 0) {
                return primary.toArray(new String[0]);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /** 是否含默认路由（原私有方法 linkPropertiesHasDefaultRoute）。 */
    @TargetApi(21)
    private static boolean linkPropertiesHasDefaultRoute(LinkProperties linkProperties) {
        Iterator<RouteInfo> it = linkProperties.getRoutes().iterator();
        while (it.hasNext()) {
            if (it.next().isDefaultRoute()) {
                return true;
            }
        }
        return false;
    }
}
