package com.jd.stat.common;

import android.content.Context;
import android.location.LocationManager;
import android.os.IBinder;

/**
 * 定位信息提供者（原混淆类 {@code com.jd.stat.common.LocationProvider}，52 行）。
 *
 * <ConnectivityUtils>通过 LocationManager Binder 读取定位状态：
 * <ul>
 *   <li>{@link #allowQuery()}：60s 节流（上次查询 < 60s 返回 false）；</li>
 *   <li>{@link #locationBinder()}：取 LocationManager Binder
 *       （ServiceManager.getService("location") 或 BaseInfo.getBinder）；</li>
 *   <li>{@link #isLocationEnabled(Context)}：GPS/network provider 是否开启。</li>
 * </ul>
 *
 * <ConnectivityUtils>命令/类名以 hex 字符串混淆（utils.n.a），对抗静态扫描。
 */
public class LocationProvider {

    /** 上次查询时间（原 field24515）。 */
    private static long lastQueryTime;

    /** 60s 节流（原方法 a）。 */
    public static boolean allowQuery() {
        if (System.currentTimeMillis() - lastQueryTime < 60000) {
            return false;
        }
        lastQueryTime = System.currentTimeMillis();
        return true;
    }

    /** 取 LocationManager Binder（原私有方法 AndroidIdFallbackReader）。 */
    private static IBinder locationBinder() {
        try {
            if (!com.jd.stat.security.JdStatConfigFacade.getInstance().j("getBinder")) {
                return (IBinder) Class.forName(com.jd.stat.common.utils.HexXorDecryptor.a(
                                "525f51415e5c571f5a401f665643435a52507e505b52565041", "315"))
                        .getDeclaredMethod("getService", String.class)
                        .invoke(null, "location");
            }
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.LocationUtil",
                    "BaseInfoApi use! BaseInfo.getBinder");
            return com.jingdong.sdk.baseinfo.BaseInfo.getBinder(
                    com.jd.stat.common.utils.HexXorDecryptor.a(
                            "525f51415e5c571f5a401f665643435a52507e505b52565041", "315"),
                    "getService", String.class, null, "location",
                    com.jd.stat.security.JdStatConfigFacade.getInstance().h("getBinder"));
        } catch (Throwable unused) {
            return null;
        }
    }

    /** 定位是否开启（原方法 CheatAppDetector，语义化）。 */
    public static boolean isLocationEnabled(Context context) {
        try {
            LocationManager manager = (LocationManager) context
                    .getSystemService("location");
            return manager != null && (manager.isProviderEnabled("gps")
                    || manager.isProviderEnabled("network"));
        } catch (Throwable unused) {
            return false;
        }
    }

    /**
     * 双开代理检测（原私有方法 a(Context)）：反射 LocationManager.mService，
     * 与 ServiceManager 取到的 Binder 做 queryLocalInterface 比较，
     * 不一致 → 处于双开/分身环境（LocationManager 被代理）。
     */
    public static boolean checkProxyInDualApp(Context context) {
        try {
            LocationManager manager = (LocationManager) context
                    .getSystemService("location");
            IBinder binder = locationBinder();
            if (binder == null) {
                return false;
            }
            java.lang.reflect.Field field = com.jd.stat.security.hiddenapi.HiddenApiBridge.get2(manager.getClass(), "mService");
            field.setAccessible(true);
            Object service = field.get(manager);
            return service != null && service == binder.queryLocalInterface(
                    com.jd.stat.common.utils.HexXorDecryptor.a(
                            "525f51415e5c571f595c525447585a5d1f7c7f5e5652455c5c5f78525f54545447",
                            "315"));
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.LocationUtil",
                    "checkProxyInDualApp IllegalAccessException : " + error2);
            return false;
        }
    }
}
