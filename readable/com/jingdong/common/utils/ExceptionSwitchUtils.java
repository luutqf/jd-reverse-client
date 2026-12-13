package com.jingdong.common.utils;

import android.text.TextUtils;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;

/**
 * 逆向注释：`com/jingdong/common/utils/ExceptionSwitchUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`ENABLE`、`OUTLIER_REPORT`。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>isOutlierReportSwitch</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ExceptionSwitchUtils {
    private static final String AVATAR_CONFIG_ROOM = "StableGovernance";
    private static final String CLOSE = "0";
    public static final String ENABLE = "outlierReport";
    private static final String OPEN = "1";
    public static final String OUTLIER_REPORT = "outlierReport";

    public static boolean isOutlierReportSwitch() {
        return TextUtils.equals("1", JDMobileConfig.getInstance().getConfig(AVATAR_CONFIG_ROOM, "outlierReport", "outlierReport", null));
    }
}
