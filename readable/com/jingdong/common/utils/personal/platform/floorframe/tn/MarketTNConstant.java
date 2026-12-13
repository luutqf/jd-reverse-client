package com.jingdong.common.utils.personal.platform.floorframe.tn;

import com.jingdong.common.utils.monitor.core.BaseCoreMonitor;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/**
 * 逆向注释：`com/jingdong/common/utils/personal/platform/floorframe/tn/MarketTNConstant.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`、`TN_MODULE_NAME`、`TARO_NATIVE_MARK`。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class MarketTNConstant {

    @NotNull
    public static final MarketTNConstant INSTANCE = new MarketTNConstant();

    @JvmField
    @NotNull
    public static final String TN_MODULE_NAME = BaseCoreMonitor.MODULE_NAME;

    @JvmField
    @NotNull
    public static final String TARO_NATIVE_MARK = "jdmine_taro";

    private MarketTNConstant() {
    }
}
