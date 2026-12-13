package com.jingdong.common.utils;

import android.text.TextUtils;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.app.mall.navigationbar.refactor.util.NavConfigUtil;
import com.jingdong.common.unification.jdBlur.JdBlurView;

/**
 * 逆向注释：`com/jingdong/common/utils/GlassUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>isGlassNavEnable</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class GlassUtils {
    private static Boolean sGlassNavEnabled;

    public static boolean isGlassNavEnable() {
        if (sGlassNavEnabled == null) {
            sGlassNavEnabled = Boolean.valueOf(TextUtils.equals(JDMobileConfig.getInstance().getConfig("GlassEffectAdapter", "Switch", "enable", "0"), "1") && NavConfigUtil.useAiNav() && JdBlurView.isBlurEffective());
        }
        return sGlassNavEnabled.booleanValue();
    }
}
