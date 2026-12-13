package com.jd.stat.common;

import android.content.Context;
import java.util.HashMap;

/**
 * JD Stat 原生加密/检测工具（原混淆类 {@code com.jd.stat.common.MapsScanner}，JNI 桥）。
 *
 * <ConnectivityUtils>`libjdJmaEncryptUtil.so` 的 Java 声明层（全部方法为 `native`）：
 * <ul>
 *   <li>反调试/反注入：{@link #checkFridaStatus}、{@link #androidServerDetected}；</li>
 *   <li>Root/模拟器：{@link #checkSu}、{@link #checkSimulator}（已废弃）；</li>
 *   <li>架构/沙箱：{@link #checkSeccompArch}（seccomp 架构检查）；</li>
 *   <li>加密：{@link #encrypt}（context + 明文 + 密钥 + 标志 → HashMap）；</li>
 *   <li>{@link #detect}：综合检测结果串（native 侧实现）。</li>
 * </ul>
 *
 * <ConnectivityUtils>加载：{@link #tryLoadLibrary} 通过 ReLinker 加载 `jdJmaEncryptUtil`。
 *
 * <ConnectivityUtils>可读化说明：原字段 field24396 已语义化；native 方法保留声明（实现见 libjdJmaEncryptUtil.so）。
 */
public class EncryptUtil {

    /** 库是否加载成功（原 field24396）。 */
    private static boolean loaded = false;

    static {
        tryLoadLibrary();
    }

    /** native：检测 AndroidServer（模拟器/云真机特征）。 */
    public static native boolean androidServerDetected();

    /** native：检测 Frida（注入框架）。 */
    public static native boolean checkFridaStatus();

    /** native：检查 seccomp 架构（沙箱/容器特征）。 */
    public static native String checkSeccompArch();

    /** native：模拟器检测（已废弃，改用 {@link #detect()}）。 */
    @Deprecated
    public static native String checkSimulator();

    /** native：su 检测（传入待检查路径数组）。 */
    public static native int checkSu(Object[] paths);

    /** native：综合检测结果串（多检测项聚合）。 */
    public static native String detect();

    /** native：加密（context + 明文 + 密钥 + 标志）。 */
    public static native HashMap<String, String> encrypt(Context context, String plain,
                                                         String key, boolean flag);

    /** 库是否可用（原方法 isAvaiable）：确保已尝试加载后返回状态。 */
    public static boolean isAvaiable() {
        tryLoadLibrary();
        return loaded;
    }

    /**
     * 加载 native 库（原方法 tryLoadLibrary）：
     * 通过 ReLinker 加载 `jdJmaEncryptUtil`；成功置 true，异常置 false + 日志。
     */
    public static synchronized void tryLoadLibrary() {
        if (loaded) {
            return;
        }
        try {
            com.jd.stat.common.relinker.ReLinkerLibraryLoader.getAByContext(
                    com.jd.stat.security.JdStatGlobalContext.field24887, "jdJmaEncryptUtil");
            loaded = true;
        } catch (Throwable error2) {
            loaded = false;
            com.jd.stat.common.utils.JdStatLogger.b(
                    "JDMob.Security.EncryptUtil", error2.getMessage());
        }
    }
}
