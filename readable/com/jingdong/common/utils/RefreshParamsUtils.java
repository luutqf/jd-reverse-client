package com.jingdong.common.utils;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/RefreshParamsUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`NOT_REFRESH`、`REFRESH`、`INSTANCE`。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getCommonRefresh</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>setCommonRefresh</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class RefreshParamsUtils {

    @NotNull
    public static final String NOT_REFRESH = "0";

    @NotNull
    public static final String REFRESH = "1";

    @NotNull
    public static final RefreshParamsUtils INSTANCE = new RefreshParamsUtils();

    @Nullable
    private static String commonRefresh = "1";

    private RefreshParamsUtils() {
    }

    @Nullable
    public static final String getCommonRefresh() {
        if (!Intrinsics.areEqual(commonRefresh, "1")) {
            return commonRefresh;
        }
        commonRefresh = "0";
        return "1";
    }

    @JvmStatic
    public static /* synthetic */ void getCommonRefresh$annotations() {
    }

    public static final void setCommonRefresh(@Nullable String text) {
        commonRefresh = text;
    }
}
