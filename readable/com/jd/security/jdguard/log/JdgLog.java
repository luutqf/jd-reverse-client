package com.jd.security.jdguard.log;

/**
 * JDG 日志工具（原混淆类 {@code bt.b}）。
 *
 * <p>仅当 JDG 处于 debug/测试环境（{@code gs.a.e().b()} 为 true 或 JDG 被禁用）时输出：
 * <ul>
 *   <li>{@link #debug(String)} / {@link #debugFormat(String, Object...)}；</li>
 *   <li>{@link #error(String)} / {@link #errorFormat(String, Object...)} / {@link #error(Throwable)}。</li>
 * </ul>
 * 标签固定 "JDG"。
 */
public class JdgLog {

    /** 输出 debug（原方法 a）。 */
    public static void debug(String message) {
        if (isDebugEnabled()) {
            LogImpl.info("JDG", prefix() + "[*] Debug : " + message);
        }
    }

    /** 格式化输出 debug（原方法 b）。 */
    public static void debugFormat(String format, Object... args) {
        debug(String.format(format, args));
    }

    /** 是否启用 debug（原方法 c）。 */
    private static boolean isDebugEnabled() {
        try {
            if (gs.JdGuardSdk.disabled.get()) {
                return true;
            }
            gs.JdGuardSettings settings = gs.JdGuardSdk.deviceInfo();
            return settings != null && settings.isBeta();
        } catch (Throwable unused) {
            return false;
        }
    }

    /** 输出 error（原方法 d）。 */
    public static void error(String message) {
        LogImpl.error("JDG", prefix() + "[-] Error : " + message);
    }

    /** 格式化输出 error（原方法 e）。 */
    public static void errorFormat(String format, Object... args) {
        error(String.format(format, args));
    }

    /** 输出异常（原方法 f）。 */
    public static void error(Throwable throwable) {
        if (throwable == null) {
            return;
        }
        LogImpl.error("JDG", throwable.getMessage());
        throwable.printStackTrace();
    }

    /** 日志前缀占位（原方法 g）。 */
    private static String prefix() {
        return "";
    }

    /** 实际日志输出（原代码委托给 bt.f）。 */
    static final class LogImpl {
        static void info(String tag, String message) {
            floatValue.a(tag, message);
        }

        static void error(String tag, String message) {
            floatValue.b(tag, message);
        }
    }
}
