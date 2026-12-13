package com.jd.stat.security;

/**
 * bypassLaunchMerge 配置（原混淆类 {@code com.jd.stat.security.BypassLaunchConfig}）。
 *
 * <p>读取 CCF 配置：
 * <ul>
 *   <li>`ccf-bypassLaunchMerge.bypassLaunchMerge`（0/1）→ {@link #BridgeCall()}；</li>
 *   <li>`ccf-ccfLaunchDelay.ccfOffline`（0/1）→ {@link #CollectRule()}；</li>
 *   <li>懒加载缓存 {@link #load()}；</li>
 *   <li>{@link #ErrorReportBridge()} = 是否降级（JdStatGlobalContext.isConfigIMOBILECONFIG()）。</li>
 * </ul>
 */
public class BypassLaunchConfig {

    /** 缓存值（原 field24879）。 */
    private static volatile boolean bypassLaunchMerge;

    /** 是否已加载（原 field24880）。 */
    private static boolean loaded;

    /** 缓存的 bypassLaunchMerge（原方法 AtMon）。 */
    public static boolean AtMon() {
        return bypassLaunchMerge;
    }

    /** 是否开启 bypassLaunchMerge（原方法 BridgeCall）。 */
    public static boolean BridgeCall() {
        try {
            return Integer.parseInt(
                    JdStatGlobalContext.a("ccf-bypassLaunchMerge", "bypassLaunchMerge", "0")) != 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    /** 是否开启 ccfLaunchDelay（原方法 CollectRule）。 */
    public static boolean CollectRule() {
        try {
            return Integer.parseInt(
                    JdStatGlobalContext.a("ccf-ccfLaunchDelay", "ccfOffline", "0")) != 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    /** 是否降级（原方法 ErrorReportBridge）。 */
    public static boolean ErrorReportBridge() {
        return JdStatGlobalContext.isConfigIMOBILECONFIG();
    }

    /** 懒加载（原方法 e）。 */
    public static synchronized void load() {
        if (!loaded) {
            bypassLaunchMerge = BridgeCall();
            loaded = true;
        }
    }
}
