package com.jd.security.jdguard.log;

/**
 * JDG 日志器（原混淆类 {@code bt.f}，69 行）。
 *
 * <p>按级别输出日志（debug/error），单条超 **4000 字符**自动分片：
 * <ul>
 *   <li>{@link #a(String,String)}：debug 级；</li>
 *   <li>{@link #b(String,String)}：error 级；</li>
 *   <li>内部 {@link #c} 按 4000 字符切分后逐段 {@link #d} 输出。</li>
 * </ul>
 *
 * <p>级别枚举：info/debug/error/verbose/warning（原内部枚举 b）。
 */
class JdgLogger {

    /** 日志级别（原内部枚举 b）。 */
    private enum Level {
        info,
        debug,
        error,
        verbose,
        warning
    }

    /** debug 日志（原方法 a）。 */
    static void a(String tag, String message) {
        performByString(tag, message, Level.debug);
    }

    /** error 日志（原方法 b）。 */
    static void b(String tag, String message) {
        performByString(tag, message, Level.error);
    }

    /** 分片（原方法 c）：超 4000 字符分段。 */
    private static void performByString(String tag, String message, Level level) {
        if (message.length() <= 4000) {
            performByString2(tag, message, level);
            return;
        }
        int start = 0;
        while (start < message.length()) {
            int end = start + 4000;
            performByString2(tag, end < message.length() ? message.substring(start, end)
                    : message.substring(start), level);
            start = end;
        }
    }

    /** 输出单段（原方法 d）。 */
    private static void performByString2(String tag, String message, Level level) {
        switch (level) {
            case debug:
            case error:
            default:
        }
    }
}
