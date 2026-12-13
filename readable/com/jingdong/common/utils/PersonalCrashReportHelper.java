package com.jingdong.common.utils;

import com.jingdong.sdk.jdcrashreport.JdCrashReport;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/PersonalCrashReportHelper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>postCaughtException</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>postCaughtException</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class PersonalCrashReportHelper {

    @NotNull
    public static final PersonalCrashReportHelper INSTANCE = new PersonalCrashReportHelper();

    private PersonalCrashReportHelper() {
    }

    @JvmStatic
    public static final void postCaughtException(@Nullable Throwable throwable) {
        if (throwable == null) {
            return;
        }
        postCaughtException(throwable, null);
    }

    @JvmStatic
    public static final void postCaughtException(@Nullable Throwable throwable, @Nullable String module) {
        if (throwable == null) {
            return;
        }
        try {
            JdCrashReport.postCaughtException(throwable, module);
        } catch (Throwable unused) {
        }
    }
}
