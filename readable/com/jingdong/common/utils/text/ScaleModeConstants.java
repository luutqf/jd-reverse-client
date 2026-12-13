package com.jingdong.common.utils.text;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/**
 * 逆向注释：`com/jingdong/common/utils/text/ScaleModeConstants.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`、`TEXT_SCALE_MODE_KEY`、`TEXT_SCALE_MODE_LARGE`、`TEXT_SCALE_MODE_STANDARD`。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class ScaleModeConstants {

    @NotNull
    public static final ScaleModeConstants INSTANCE = new ScaleModeConstants();

    @NotNull
    public static final String TEXT_SCALE_MODE_KEY = "personal_text_scale_mode";

    @NotNull
    public static final String TEXT_SCALE_MODE_LARGE = "large";

    @NotNull
    public static final String TEXT_SCALE_MODE_STANDARD = "standard";

    private ScaleModeConstants() {
    }
}
