package com.jingdong.common.utils;

import android.view.View;
import com.jingdong.jdshare.sdk.ShareConfig;

/**
 * 逆向注释：`com/jingdong/common/utils/ShareLocalUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>isCNLanguage</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>needShieldTranslator</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ShareLocalUtil {
    public static boolean isCNLanguage() {
        return ShareConfig.getShareConfigImpl().isCNLanguage();
    }

    public static void needShieldTranslator(View view) {
        if (isCNLanguage()) {
            return;
        }
        ShareConfig.getShareConfigImpl().needShieldTranslator(view);
    }
}
