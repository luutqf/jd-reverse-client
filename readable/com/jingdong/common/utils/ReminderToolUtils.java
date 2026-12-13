package com.jingdong.common.utils;

import android.content.Intent;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.baseinfo.BaseInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/**
 * 逆向注释：`com/jingdong/common/utils/ReminderToolUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>closeSetClassNameForPending</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>useNewDefaultPackageName</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getDefaultPackageName</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>setClassNameForPendingIntent</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class ReminderToolUtils {

    @NotNull
    public static final ReminderToolUtils INSTANCE = new ReminderToolUtils();

    @NotNull
    private static final String MOBILE_SPACE_NAME = "JDReminder";

    private ReminderToolUtils() {
    }

    private final boolean closeSetClassNameForPending() {
        return Intrinsics.areEqual("1", JDMobileConfig.getInstance().getConfig("JDReminder", "useSetClassNameForPending", "switchType"));
    }

    private final boolean useNewDefaultPackageName() {
        return Intrinsics.areEqual("1", JDMobileConfig.getInstance().getConfig("JDReminder", "useNewDefaultPackageName", "switchType", "1"));
    }

    @NotNull
    public final String getDefaultPackageName() {
        if (!useNewDefaultPackageName()) {
            return "com.jingdong.app.mall";
        }
        String appPackageName = BaseInfo.getAppPackageName();
        Intrinsics.checkNotNullExpressionValue(appPackageName, "getAppPackageName(...)");
        return appPackageName;
    }

    public final void setClassNameForPendingIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (closeSetClassNameForPending()) {
            return;
        }
        intent.setClassName(JdSdk.getInstance().getApplication() == null ? getDefaultPackageName() : JdSdk.getInstance().getApplication().getPackageName(), "com.jingdong.app.mall.localreminder.JDReminderReceiver");
    }
}
