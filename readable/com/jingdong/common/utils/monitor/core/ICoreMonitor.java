package com.jingdong.common.utils.monitor.core;

import com.jingdong.app.mall.performance.TaroNativeExceptionReporter;
import java.util.HashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/monitor/core/ICoreMonitor.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface ICoreMonitor {
    boolean canReport();

    void doReport(@Nullable HashMap<String, String> dataEx);

    void doTNReport(@Nullable TaroNativeExceptionReporter.ExceptionInfo data);
}
