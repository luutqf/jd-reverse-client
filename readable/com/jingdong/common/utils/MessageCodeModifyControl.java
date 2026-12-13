package com.jingdong.common.utils;

import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import java.util.HashMap;

/**
 * 逆向注释：`com/jingdong/common/utils/MessageCodeModifyControl.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>allowRun</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>allowRunOr</code></td><td>3</td></tr>
 * <tr><td>3</td><td>public</td><td><code>isAllow</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>isAllow_DefaultNotAllow</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class MessageCodeModifyControl {
    private static HashMap<String, String> verMap = new HashMap<>();

    public static void allowRun(String text, Runnable runnable) {
        if (!isAllow(text) || runnable == null) {
            return;
        }
        runnable.run();
    }

    public static void allowRunOr(String text, Runnable runnable, Runnable runnable2) {
        if (isAllow(text) && runnable != null) {
            runnable.run();
        } else if (runnable2 != null) {
            runnable2.run();
        }
    }

    public static boolean isAllow(String text) {
        String config;
        if (verMap.containsKey(text)) {
            config = verMap.get(text);
        } else {
            config = JDMobileConfig.getInstance().getConfig("JDMessage", text, "allow", "1");
            verMap.put(text, config);
        }
        return "1".equals(config);
    }

    public static boolean isAllow_DefaultNotAllow(String text) {
        String config;
        if (verMap.containsKey(text)) {
            config = verMap.get(text);
        } else {
            config = JDMobileConfig.getInstance().getConfig("JDMessage", text, "allow", "0");
            verMap.put(text, config);
        }
        return "1".equals(config);
    }
}
