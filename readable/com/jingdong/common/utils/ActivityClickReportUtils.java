package com.jingdong.common.utils;

import android.content.Context;
import com.jingdong.amon.router.annotation.AnnoConst;
import com.jingdong.common.utils.monitor.core.CoreMonitorHelper;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/ActivityClickReportUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`EXTRA_INFO`、`INSTANCE`。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>report</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>report</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class ActivityClickReportUtils {

    @NotNull
    public static final String EXTRA_INFO = "degrade";

    @NotNull
    public static final ActivityClickReportUtils INSTANCE = new ActivityClickReportUtils();

    private ActivityClickReportUtils() {
    }

    @JvmStatic
    public static final void report(@Nullable Context context, @Nullable String pageName) {
        report(context, pageName, null);
    }

    @JvmStatic
    public static final void report(@Nullable Context context, @Nullable String pageName, @Nullable String extra) {
        try {
            if (PersonalSwitchManager.activityClickReportDegrade()) {
                return;
            }
            String name = context != null ? context.getClass().getName() : "unknown";
            if (pageName == null) {
                pageName = "unknown";
            }
            Pair pair = TuplesKt.to("pageName", pageName);
            Pair pair2 = TuplesKt.to("source", name);
            if (extra == null) {
                extra = "";
            }
            CoreMonitorHelper.handleTaroExceptionReport(MapsKt.mapOf(pair, pair2, TuplesKt.to("extra", extra)));
        } catch (Throwable error2) {
            error2.printStackTrace();
        }
    }
}
