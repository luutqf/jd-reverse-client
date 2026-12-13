package com.jd.stat.network;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/**
 * JD Stat 网络可用性判断（原混淆类 {@code com.jd.stat.network.a}）。
 *
 * <p>{@link #is()} 返回当前是否有可用网络；无 ConnectivityManager 或异常时默认 true（放行）。
 */
public class NetworkUtils {

    /** App Context（原 field24684）。 */
    public static Context appContext;

    /** ConnectivityManager 缓存（原 field24685）。 */
    private static ConnectivityManager connectivityManager;

    /** 是否有可用网络（原方法 a）。 */
    protected static boolean is() {
        if (connectivityManager == null) {
            Context context = appContext;
            if (context == null) {
                return true;
            }
            connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        }
        ConnectivityManager manager = connectivityManager;
        if (manager == null) {
            return true;
        }
        try {
            NetworkInfo active = manager.getActiveNetworkInfo();
            return active != null && active.isConnectedOrConnecting();
        } catch (Exception unused) {
            return true;
        }
    }
}
