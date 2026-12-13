package com.jingdong.common.utils;

import android.text.TextUtils;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.sdk.eldermode.util.JDElderModeUtils;

/**
 * 逆向注释：`com/jingdong/common/utils/UnViewUiUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>isButtonUi14</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>openButtonUi14</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>openButtonUi14</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class UnViewUiUtils {
    private static final String UN_BUTTON_VERSION_14 = "APP_UN_BUTTON_UI_14_KEY";
    private static boolean buttonUi14Launch = CommonBase.getJdSharedPreferences().getBoolean(UN_BUTTON_VERSION_14, false);

    public static boolean isButtonUi14() {
        return (TextUtils.equals(JDMobileConfig.getInstance().getConfig("unification", "buttonUiLaunch", "isOpen", "1"), "0") || !buttonUi14Launch || JDElderModeUtils.isElderMode()) ? false : true;
    }

    public static void openButtonUi14(boolean flag) {
        if (TextUtils.equals(JDMobileConfig.getInstance().getConfig("unification", "buttonUiLaunch", "isLanunchOpen", "1"), "1")) {
            buttonUi14Launch = flag;
        }
        CommonBase.getJdSharedPreferences().edit().putBoolean(UN_BUTTON_VERSION_14, flag).apply();
    }

    public static void openButtonUi14(boolean flag, boolean flag12) {
        if (flag) {
            buttonUi14Launch = flag12;
        }
        CommonBase.getJdSharedPreferences().edit().putBoolean(UN_BUTTON_VERSION_14, flag12).apply();
    }
}
