package com.jingdong.common.utils.wm;

import com.jingdong.common.entity.personal.PersonalConstants;
import com.jingdong.sdk.baseinfo.BaseInfo;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/**
 * 逆向注释：`com/jingdong/common/utils/wm/PersonalWMUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getFunctionId</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>isDjAPP</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>isOtherApp</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>isTjAPP</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>isWmAPP</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class PersonalWMUtils {

    @NotNull
    public static final PersonalWMUtils INSTANCE = new PersonalWMUtils();

    private PersonalWMUtils() {
    }

    @JvmStatic
    @NotNull
    public static final String getFunctionId() {
        return isOtherApp() ? PersonalConstants.MYJD_SERVER_WMHOME : PersonalConstants.FUNCTION_ID_PLATFORM;
    }

    @JvmStatic
    public static final boolean isDjAPP() {
        return BaseInfo.getAppType() == 6;
    }

    @JvmStatic
    public static final boolean isOtherApp() {
        return isWmAPP() || isDjAPP() || isTjAPP();
    }

    @JvmStatic
    public static final boolean isTjAPP() {
        return BaseInfo.getAppType() == 8;
    }

    @JvmStatic
    public static final boolean isWmAPP() {
        return BaseInfo.getAppType() == 2;
    }
}
