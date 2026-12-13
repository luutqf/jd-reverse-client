package com.jd.stat.dlc;

import com.jd.stat.common.utils.JdStatLogger;

/**
 * DLC 桥管理器（原混淆类 {@code com.jd.stat.dlc.a}）。
 *
 * <p>持有业务注入的 {@link JmadlcBridge}，并转发调用：
 * <ul>
 *   <li>{@link #performByJmadlcBridge(String, Object...)}：调用桥方法，异常返回 null；</li>
 *   <li>{@link #performByJmadlcBridge(String, String, Object...)}：调用并转字符串，失败返回默认值；</li>
 *   <li>{@link #performByJmadlcBridge(IJmadlcBridge)}：注入实现。</li>
 * </ul>
 */
public class DlcBridgeManager {

    /** 桥实现（原 field24629）。 */
    private static volatile JmadlcBridge bridge;

    /** 当前桥（原方法 performByJmadlcBridge()）。 */
    private static JmadlcBridge getBridge() {
        return bridge;
    }

    /** 调用桥方法（原方法 performByJmadlcBridge(String,Object...)）。 */
    public static Object performByJmadlcBridge(String method, Object... args) {
        try {
            if (getBridge() == null) {
                return null;
            }
            return getBridge().invoke(method, args);
        } catch (Throwable error2) {
            h.b("JMADlcBridgeManager", error2);
            return null;
        }
    }

    /** 调用并转字符串（原方法 performByJmadlcBridge(String,String,Object...)）。 */
    public static String performByJmadlcBridge(String method, String defaultValue, Object... args) {
        Object result = performByJmadlcBridge(method, args);
        return result instanceof String ? (String) result : defaultValue;
    }

    /** 注入桥实现（原方法 performByJmadlcBridge(IJmadlcBridge)）。 */
    public static void performByJmadlcBridge(JmadlcBridge impl) {
        if (impl == null) {
            return;
        }
        bridge = impl;
    }
}
