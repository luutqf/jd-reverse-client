package com.jd.stat.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.ProxyInfo;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.jingdong.app.mall.bundle.cashierprepay.entity.PrePayUserActionInfo;
import com.taro.core.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/**
 * 逆向注释：`com/jd/stat/common/p.java`
 *
 * <p>模块：JD Stat 设备环境/工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（14 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>a</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>AndroidIdFallbackReader</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>CheatAppDetector</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>AppInfoUtils</code></td><td>0</td></tr>
 * <tr><td>5</td><td>private</td><td><code>ActivityLifecycleCallbacksDelegate</code></td><td>1</td></tr>
 * <tr><td>6</td><td>private</td><td><code>BatteryVoltageReader</code></td><td>1</td></tr>
 * <tr><td>7</td><td>private</td><td><code>ClipboardMonitor</code></td><td>1</td></tr>
 * <tr><td>8</td><td>private</td><td><code>DebugDetect</code></td><td>1</td></tr>
 * <tr><td>9</td><td>private</td><td><code>a</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>AndroidIdFallbackReader</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>CheatAppDetector</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>AppInfoUtils</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>a</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>a</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ConnectivityUtils {
    public static int getAByContext(Context context, int index) {
        NetworkInfo activeNetworkInfo;
        TelephonyManager telephonyManagerE;
        if (context == null || (activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo()) == null) {
            return index;
        }
        int type = activeNetworkInfo.getType();
        if (type == 1) {
            return 100;
        }
        if (type != 0 || (telephonyManagerE = ActivityLifecycleCallbacksDelegate(context)) == null) {
            return index;
        }
        switch (getAByContext(telephonyManagerE)) {
            case -1:
                return index;
            case 0:
            default:
                return index;
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return 2;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
                return 3;
            case 13:
            case 18:
                return 4;
        }
    }

    public static String AndroidIdFallbackReader() {
        try {
            List<String> listA = com.jd.stat.common.utils.JdStatUtils.a("ip neigh show", "REACHABLE", 3);
            StringBuilder sb2 = new StringBuilder();
            Iterator<String> it = listA.iterator();
            while (it.hasNext()) {
                sb2.append(it.next());
                sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            }
            if (sb2.length() > 0) {
                sb2.deleteCharAt(sb2.length() - 1);
            }
            return sb2.toString();
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    public static String CheatAppDetector() {
        ProxyInfo defaultProxy;
        if (Build.VERSION.SDK_INT < 23 || (defaultProxy = ((ConnectivityManager) com.jd.stat.security.JdStatGlobalContext.field24887.getSystemService("connectivity")).getDefaultProxy()) == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        sb3.append("proxy :");
        sb3.append(defaultProxy.getHost());
        sb3.append(" ");
        sb3.append(defaultProxy.getPort());
        sb3.append(" ");
        for (String text2 : defaultProxy.getExclusionList()) {
            sb2.append(text2);
            sb2.append(",");
        }
        return com.jd.stat.common.utils.JdStatUtils.j(sb2.toString());
    }

    public static String AppInfoUtils() {
        ProxyInfo defaultProxy;
        Uri pacFileUrl;
        return (Build.VERSION.SDK_INT < 23 || (defaultProxy = ((ConnectivityManager) com.jd.stat.security.JdStatGlobalContext.field24887.getSystemService("connectivity")).getDefaultProxy()) == null || (pacFileUrl = defaultProxy.getPacFileUrl()) == null) ? "" : pacFileUrl.toString();
    }

    private static TelephonyManager ActivityLifecycleCallbacksDelegate(Context context) {
        return null;
    }

    private static boolean BatteryVoltageReader(Context context) {
        try {
            Method declaredMethod = ConnectivityManager.class.getDeclaredMethod("getMobileDataEnabled", null);
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke((ConnectivityManager) context.getSystemService("connectivity"), null)).booleanValue();
        } catch (Exception error11) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.NetworkUtil", error11.getMessage());
            return true;
        }
    }

    private static boolean ClipboardMonitor(Context context) {
        WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
        return wifiManager != null && wifiManager.isWifiEnabled();
    }

    @SuppressLint({"MissingPermission"})
    private static String DebugDetect(Context context) {
        ConnectivityManager connectivityManager;
        LinkProperties linkProperties;
        StringBuffer stringBuffer = new StringBuffer();
        if (context != null) {
            try {
                if (PermissionChecker.is(context, "android.permission.ACCESS_NETWORK_STATE") && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null) {
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    for (Network network : connectivityManager.getAllNetworks()) {
                        NetworkInfo networkInfo = connectivityManager.getNetworkInfo(network);
                        if (networkInfo != null && activeNetworkInfo != null && networkInfo.getType() == activeNetworkInfo.getType() && (linkProperties = connectivityManager.getLinkProperties(network)) != null) {
                            Iterator<InetAddress> it = linkProperties.getDnsServers().iterator();
                            while (it.hasNext()) {
                                stringBuffer.append(it.next().getHostAddress());
                                stringBuffer.append(",");
                            }
                        }
                    }
                }
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.a("readDnsServersFromConnectionManager Exception:" + error2.getMessage());
            }
        }
        return TextUtils.isEmpty(stringBuffer) ? "" : stringBuffer.toString();
    }

    private static int getAByContext(TelephonyManager telephonyManager) {
        return -1;
    }

    public static String AndroidIdFallbackReader(Context context) {
        try {
            return DebugDetect(context);
        } catch (Exception error11) {
            com.jd.stat.common.utils.JdStatLogger.a("getDnsServers Exception:" + error11.getMessage());
            return "";
        }
    }

    public static String CheatAppDetector(Context context) {
        int iA = getAByContext(context, -1);
        if (iA == -1) {
            return PrePayUserActionInfo.ACTION_UNKNOWN;
        }
        if (iA == 100) {
            return "WIFI";
        }
        if (iA == 2) {
            return "2G";
        }
        if (iA != 3) {
            return iA != 4 ? "WIFI" : "4G";
        }
        return "3G";
    }

    public static String AppInfoUtils(Context context) {
        String text2;
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                text2 = null;
            } else {
                int type = activeNetworkInfo.getType();
                if (type == 1) {
                    text2 = "WIFI";
                } else if (type == 0) {
                    text2 = activeNetworkInfo.getSubtype() + "";
                } else {
                    text2 = PrePayUserActionInfo.ACTION_UNKNOWN;
                }
            }
            return text2 == null ? PrePayUserActionInfo.ACTION_UNKNOWN : text2;
        } catch (Exception unused) {
            return PrePayUserActionInfo.ACTION_UNKNOWN;
        }
    }

    @SuppressLint({"MissingPermission"})
    public static String getAByContext() {
        ConnectivityManager connectivityManager = (ConnectivityManager) com.jd.stat.security.JdStatGlobalContext.field24887.getSystemService("connectivity");
        if (Build.VERSION.SDK_INT >= 23) {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            return com.jd.stat.common.utils.JdStatUtils.j(networkCapabilities != null ? com.jd.stat.common.utils.JdStatUtils.a(networkCapabilities.hasTransport(0), com.jd.stat.common.utils.JdStatUtils.a(networkCapabilities.hasTransport(1), com.jd.stat.common.utils.JdStatUtils.a(networkCapabilities.hasTransport(3), com.jd.stat.common.utils.JdStatUtils.a(networkCapabilities.hasTransport(2), com.jd.stat.common.utils.JdStatUtils.a(networkCapabilities.hasTransport(4), "", "VPN,"), "蓝牙,"), "以太网,"), "WIFI,"), "蜂窝,") : "");
        }
        Network[] allNetworks = connectivityManager.getAllNetworks();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Network count: ");
        sb2.append(allNetworks.length);
        HashSet hashSet = new HashSet();
        for (Network network : allNetworks) {
            NetworkCapabilities networkCapabilities2 = connectivityManager.getNetworkCapabilities(network);
            if (networkCapabilities2.hasTransport(4)) {
                hashSet.add("VPN");
            }
            if (networkCapabilities2.hasTransport(2)) {
                hashSet.add("蓝牙");
            }
            if (networkCapabilities2.hasTransport(3)) {
                hashSet.add("以太网");
            }
            if (networkCapabilities2.hasTransport(1)) {
                hashSet.add("WIFI");
            }
            if (networkCapabilities2.hasTransport(0)) {
                hashSet.add("蜂窝");
            }
        }
        return com.jd.stat.common.utils.JdStatUtils.a(",", hashSet);
    }

    public static String getAByContext(Context context) {
        try {
            return (ClipboardMonitor(context) ? "1" : "0") + (BatteryVoltageReader(context) ? "1" : "0");
        } catch (Exception error11) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.NetworkUtil", error11.getMessage());
            return "CheatAppDetector";
        }
    }
}
