package com.jingdong.jdsdk.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Proxy;
import android.telephony.TelephonyManager;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.pdj.libcore.utils.HourlyGoAddressHelper;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 网络工具类（原混淆类 {@code com.jingdong.jdsdk.utils.NetUtils}，341 行）。
 *
 * <p>京东网络层网络状态/类型工具：
 * <ul>
 *   <li>网络类型常量：2g/3g/4g/5g/wifi/UNKNOWN；</li>
 *   <li>运营商常量（NetType 内部类）：移动 1 / 联通 2 / 电信 3 / 无 -1 / 其他 0；</li>
 *   <li>静态状态：currentNetType/current_type/isOffNetwork/isProxy/is64BitApp；</li>
 *   <li>网络判断（WiFi/移动/离线/代理）与运营商识别。</li>
 * </ul>
 *
 * <p>被 JDG 环境扫描（zs.a0 dim3/dim7）与 HttpGroup 网络层使用。
 */
public class NetUtils {
    public static final String NETWORK_TYPE_2G = "2g";
    public static final String NETWORK_TYPE_3G = "3g";
    public static final String NETWORK_TYPE_4G = "4g";
    public static final String NETWORK_TYPE_5G = "5g";
    public static final String NETWORK_TYPE_UNKNOWN = "UNKNOWN";
    public static final String NETWORK_TYPE_WIFI = "wifi";
    private static final String TAG = "NetUtils";
    public static int currentNetType = 0;
    private static String current_type = "";
    private static boolean is64BitApp = false;
    private static boolean isOffNetwork = false;
    public static boolean isProxy = true;

    /** 运营商类型常量（原内部类 NetType）。 */
    public static class NetType {
        public static final int NSP_CHINA_MOBILE = 1;
        public static final int NSP_CHINA_TELECOM = 3;
        public static final int NSP_CHINA_UNICOM = 2;
        public static final int NSP_NO = -1;
        public static final int NSP_OTHER = 0;
        public static final int SUMMARY_TYPE_MOBILE = 2;
        public static final int SUMMARY_TYPE_OTHER = 0;
        public static final int SUMMARY_TYPE_WIFI = 1;
        private static SimInfo simInfo;
        private String extraInfo;
        String proxyHost;
        Integer proxyPort;
        private int summaryType;

        public NetType() {
            this.summaryType = 0;
        }

        @Deprecated
        public String getDetailType() {
            return "";
        }

        @Deprecated
        public synchronized int getNSP() {
            return -1;
        }

        /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
        @Deprecated
        public synchronized String getNetworkOperator() {
            return "";
        }

        /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
        @Deprecated
        public synchronized String getNetworkOperatorName() {
            return "UNKNOWN";
        }

        @Deprecated
        public String getNetworkTypeName(int index) {
            return "UNKNOWN";
        }

        public String getProxyHost() {
            String defaultHost = Proxy.getDefaultHost();
            if (OKLog.D) {
                OKLog.d(NetUtils.TAG, "getProxyHost() proxyHost -->> " + defaultHost);
            }
            if (1 == this.summaryType) {
                if (!OKLog.D) {
                    return null;
                }
                OKLog.d(NetUtils.TAG, "getProxyHost() WIFI -->> ");
                return null;
            }
            if (OKLog.D) {
                OKLog.d(NetUtils.TAG, "getProxyHost() else -->> ");
            }
            this.proxyHost = defaultHost;
            this.proxyPort = Integer.valueOf(Proxy.getDefaultPort());
            if (OKLog.D) {
                OKLog.d(NetUtils.TAG, "getProxyHost() proxyHost -->> " + defaultHost);
            }
            return this.proxyHost;
        }

        public Integer getProxyPort() {
            return this.proxyPort;
        }

        /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
        @Deprecated
        public synchronized String getUploadType() {
            return "";
        }

        public NetType(int index, String text) {
            this.summaryType = index;
            this.extraInfo = text;
        }
    }

    public static class NetworkUtilFactory {
        public static NetworkInfo getActiveNetworkInfo(ConnectivityManager connectivityManager) {
            if (connectivityManager == null) {
                return null;
            }
            try {
                return connectivityManager.getActiveNetworkInfo();
            } catch (Exception error11) {
                error11.printStackTrace();
                return null;
            }
        }

        public static ConnectivityManager getConnectivityManager() {
            try {
                return (ConnectivityManager) JDHttpTookit.getEngine().getApplicationContext().getSystemService("connectivity");
            } catch (Exception error11) {
                error11.printStackTrace();
                return null;
            }
        }

        public static NetworkInfo getNetworkInfo(ConnectivityManager connectivityManager, int index) {
            if (connectivityManager == null) {
                return null;
            }
            try {
                return connectivityManager.getNetworkInfo(index);
            } catch (Exception error11) {
                error11.printStackTrace();
                return null;
            }
        }

        @Deprecated
        public static int getNetworkType(TelephonyManager telephonyManager) {
            return -1;
        }

        public static TelephonyManager getTelephonyManager() {
            try {
                return (TelephonyManager) JDHttpTookit.getEngine().getApplicationContext().getSystemService("phone");
            } catch (Exception error11) {
                error11.printStackTrace();
                return null;
            }
        }
    }

    @Deprecated
    public static class SimInfo {
        public String networkOperator;
        public String networkOperatorName;
        public String networkType;
        public String networkTypeName;
        public Integer simState;
    }

    public static String getCurrentMicrosecond() {
        return "" + String.format("%.6f", Double.valueOf((System.currentTimeMillis() + HourlyGoAddressHelper.ADDRESS_INVALID) / 1000.0d));
    }

    public static String getCurrentType() {
        return current_type;
    }

    public static String getExtraInfo(NetworkInfo networkInfo) {
        return networkInfo == null ? "" : networkInfo.getExtraInfo();
    }

    public static NetType getNetType() {
        return getNetType(JDHttpTookit.getEngine().getApplicationContext());
    }

    @Deprecated
    public static String getNetworkOperator() {
        return getNetType().getNetworkOperator();
    }

    @Deprecated
    public static String getNetworkOperatorName() {
        return getNetType().getNetworkOperatorName();
    }

    @Deprecated
    public static String getNetworkType() {
        NetType netType = getNetType();
        if (netType.summaryType == 1) {
            return "wifi";
        }
        int unused = netType.summaryType;
        return "UNKNOWN";
    }

    public static int getSummaryType(ConnectivityManager connectivityManager) {
        NetworkInfo.State state;
        NetworkInfo networkInfo = NetworkUtilFactory.getNetworkInfo(connectivityManager, 0);
        NetworkInfo.State state2 = networkInfo != null ? networkInfo.getState() : null;
        NetworkInfo networkInfo2 = NetworkUtilFactory.getNetworkInfo(connectivityManager, 1);
        NetworkInfo.State state3 = networkInfo2 != null ? networkInfo2.getState() : null;
        NetworkInfo.State state4 = NetworkInfo.State.CONNECTED;
        if (state3 == state4 || state3 == (state = NetworkInfo.State.CONNECTING)) {
            return 1;
        }
        return (state2 == state4 || state2 == state) ? 2 : 0;
    }

    @Deprecated
    public static boolean is2GNetwork(Context context) {
        return false;
    }

    @Deprecated
    public static boolean is3GOr2GNetwork() {
        return getNetType().summaryType == 2;
    }

    public static boolean is64Bit() {
        return is64BitApp;
    }

    public static boolean isNetworkAvailable() {
        try {
            ConnectivityManager connectivityManager = NetworkUtilFactory.getConnectivityManager();
            if (OKLog.D) {
                OKLog.d(TAG, " isNetworkAvailable -->> connectivityManager " + connectivityManager);
            }
            if (connectivityManager == null) {
                return false;
            }
            NetworkInfo activeNetworkInfo = NetworkUtilFactory.getActiveNetworkInfo(connectivityManager);
            boolean flag = activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
            if (OKLog.D) {
                OKLog.d(TAG, " isNetworkAvailable -->> result " + flag);
            }
            return flag;
        } catch (Throwable error2) {
            error2.printStackTrace();
            return false;
        }
    }

    public static boolean isOffNetwork() {
        return isOffNetwork;
    }

    public static boolean isWifi() {
        return getNetType().summaryType == 1;
    }

    public static boolean isWifiForLoadImage() {
        return currentNetType == 1;
    }

    public static void setCurrentType(String text) {
        current_type = text;
    }

    public static void setIs64Bit(boolean flag) {
        is64BitApp = flag;
    }

    public static void setOffNetwork(boolean flag) {
        isOffNetwork = flag;
    }

    public static void updateNetType() {
        currentNetType = getNetType().summaryType;
    }

    public static NetType getNetType(Context context) {
        NetType netType = new NetType();
        if (!isNetworkAvailable()) {
            return netType;
        }
        int summaryType = getSummaryType(NetworkUtilFactory.getConnectivityManager());
        currentNetType = summaryType;
        return new NetType(summaryType, null);
    }

    @Deprecated
    public static String getNetworkType(Context context) {
        return getNetworkType();
    }
}
