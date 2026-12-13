package com.jd.stat.common.relinker;

import android.content.Context;

/**
 * 库加载器实现（原 {@code com.jd.stat.common.relinker.c} 公开加载入口语义化）。
 *
 * <p>职责：
 * <ul>
 *   <li>{@link #getAByContext(Context,String)}：加载库（默认版本 null）；</li>
 *   <li>{@link #getAByContext(Context,String,String)}：指定版本；</li>
 *   <li>{@link #getAByContext(Context,String,Logger)}：带日志；</li>
 *   <li>{@link #getAByContext(Context,String,String,Logger)}：全参数。</li>
 * </ul>
 *
 * <p>内部委托 {@link LibraryExtractor} 执行 ReLinker 逻辑：
 * System.loadLibrary → 失败 → 从 APK 解压 → System.load。
 */
public class ReLinkerLibraryLoader implements ReLinkerInterfaces.AndroidLibraryLoader {

    /** 解压器。 */
    private final LibraryExtractor extractor = new LibraryExtractor();

    /** 日志。 */
    private ReLinkerInterfaces.Logger logger;

    /** 加载（默认版本）。 */
    @Override
    public void getAByContext(Context context, String library) {
        getAByContext(context, library, (String) null);
    }

    /** 加载（带版本）。 */
    public void getAByContext(Context context, String library, String version) {
        getAByContext(context, library, version, this.logger);
    }

    /** 加载（带 logger）。 */
    public void getAByContext(Context context, String library, ReLinkerInterfaces.Logger logger) {
        getAByContext(context, library, null, logger);
    }

    /** 加载（全参数）。 */
    public void getAByContext(Context context, String library, String version,
                  ReLinkerInterfaces.Logger logger) {
        this.logger = logger;
        if (logger != null) {
            logger.a("Starting to load library " + library);
        }
        try {
            this.extractor.a(context, library, version, logger);
        } catch (Throwable error2) {
            if (logger != null) {
                logger.a("Failed to load library " + library, error2);
            }
            throw error2;
        }
    }
}
