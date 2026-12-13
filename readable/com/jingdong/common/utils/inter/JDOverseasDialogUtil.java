package com.jingdong.common.utils.inter;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;

/**
 * 逆向注释：`com/jingdong/common/utils/inter/JDOverseasDialogUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`sHandler`。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>checkOverseasDialog</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDOverseasDialogUtil {
    private static final String TAG = "JDOverseas_";
    public static final Handler sHandler = new Handler(Looper.getMainLooper());

    @Deprecated
    public static boolean checkOverseasDialog(String text, Activity activity, BaseOverseasListener baseOverseasListener) {
        return false;
    }
}
