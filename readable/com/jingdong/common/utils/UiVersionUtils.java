package com.jingdong.common.utils;



/**
 * 逆向注释：`com/jingdong/common/utils/UiVersionUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>isOldNewLaunch</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>isUi14</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>isUi14Launch</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>isUi14Message</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>openOldNew</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>openUi14</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>openUi14</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class UiVersionUtils {
    public static boolean isOldNewLaunch() {
        return true;
    }

    public static boolean isUi14() {
        return true;
    }

    public static boolean isUi14Launch() {
        return true;
    }

    public static boolean isUi14Message() {
        return true;
    }

    public static void openOldNew(boolean flag) {
    }

    public static void openUi14(boolean flag) {
        openUi14(flag, true);
    }

    public static void openUi14(boolean flag, boolean flag12) {
    }
}
