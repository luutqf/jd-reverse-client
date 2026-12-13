package com.jingdong.common.utils;

import android.app.Activity;
import android.content.Context;
import com.jingdong.amon.router.annotation.AnnoConst;
import com.jingdong.sdk.utils.DPIUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/**
 * 逆向注释：`com/jingdong/common/utils/QrImageSizeHelper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getScreenWidth</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getWidthByDesignValue750</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class QrImageSizeHelper {
    private final boolean adaptFoldQrCodeUseMaxScreen1080;

    @NotNull
    private final Context context;

    public QrImageSizeHelper(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.adaptFoldQrCodeUseMaxScreen1080 = !MobileConfigSwitchUtils.adaptFoldQrCodeNoUseMaxScreen1200();
    }

    public final int getScreenWidth() {
        Context context = this.context;
        int appWidth = context instanceof Activity ? DPIUtil.getAppWidth((Activity) context) : DPIUtil.getWidth(context);
        if (!this.adaptFoldQrCodeUseMaxScreen1080 || appWidth <= 1200) {
            return appWidth;
        }
        return 1200;
    }

    public final int getWidthByDesignValue750(int size) {
        return (int) (((getScreenWidth() * size) / 750.0f) + 0.5f);
    }
}
