package com.jingdong.common.utils;

import com.jingdong.common.utils.personal.fold.PersonalFoldManager;
import com.jingdong.sdk.bmode.util.JDBModeUtils;
import com.jingdong.sdk.utils.DPIUtil;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/**
 * 逆向注释：`com/jingdong/common/utils/AutoSizeUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>canTNUse</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>canUse</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class AutoSizeUtils {

    @NotNull
    public static final AutoSizeUtils INSTANCE = new AutoSizeUtils();

    private AutoSizeUtils() {
    }

    public final boolean canTNUse() {
        return !PersonalSwitchManager.autoWidthTNSwitch() && DPIUtil.useScaleCompat() && PersonalFoldManager.userModeSupportFoldAdapter(JDBModeUtils.getCurrentMode());
    }

    public final boolean canUse() {
        return !PersonalSwitchManager.autoWidthSwitch() && DPIUtil.useScaleCompat();
    }
}
