package com.jingdong.common.utils.elder;

import com.jingdong.common.web.IRouterParams;
import com.jingdong.sdk.eldermode.util.JDElderModeUtils;

/**
 * 逆向注释：`com/jingdong/common/utils/elder/JDElderModeH5Utils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getElderModeAsync</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getElderModeSync</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDElderModeH5Utils {
    public static void getElderModeAsync(IRouterParams iRouterParams) {
        if (iRouterParams != null) {
            iRouterParams.onCallBack(Integer.valueOf(JDElderModeUtils.getElderMode()));
        }
    }

    public static int getElderModeSync(IRouterParams iRouterParams) {
        return JDElderModeUtils.getElderMode();
    }
}
