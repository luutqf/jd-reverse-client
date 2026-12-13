package com.jingdong.common.utils;

import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/common/utils/ABTestConfigUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getABTestConfig</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>hasConfig</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ABTestConfigUtil {
    public static Map<String, String> getABTestConfig(String text) {
        return JDMobileConfig.getInstance().getConfigs("mPaaSABTest", text);
    }

    public static boolean hasConfig(String text) {
        return JDMobileConfig.getInstance().getConfigs("mPaaSABTest", text) != null;
    }
}
