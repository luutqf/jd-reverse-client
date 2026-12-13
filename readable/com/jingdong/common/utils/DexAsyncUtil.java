package com.jingdong.common.utils;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.jingdong.app.mall.home.utils.HomeMobileConfig;
import com.jingdong.common.AppProperties;
import com.jingdong.common.BaseFrameUtil;
import com.jingdong.common.jump.JumpUtil;

/**
 * 逆向注释：`com/jingdong/common/utils/DexAsyncUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`ACTION_FINISH_SERVER_CONFIG`、`ACTION_INIT_MODULE`、`JDHomeFragmentSimpleName`、`TAG`、`needResetNavigationConfig`。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getMainFrameActivityIntent</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DexAsyncUtil {
    public static final String ACTION_FINISH_SERVER_CONFIG = "ACTION_FINISH_SERVER_CONFIG";
    public static final String ACTION_INIT_MODULE = "ACTION_INIT_MODULE";
    public static final String JDHomeFragmentSimpleName = "JDHomeFragment";
    public static final String TAG = "async_dex";
    public static boolean needResetNavigationConfig;

    public static Intent getMainFrameActivityIntent(Context context) {
        Intent intent = new Intent();
        if (!HomeMobileConfig.isConfigOpen("unClearDes")) {
            Bundle bundle = new Bundle();
            bundle.putString("des", JumpUtil.VALUE_DES_APPHOME);
            intent.putExtras(bundle);
        }
        if (AppProperties.isJoyAIApp()) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("realDes", "aibuy");
            intent.putExtras(bundle2);
        }
        intent.addFlags(268435456);
        intent.addFlags(AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
        intent.setClassName(context, BaseFrameUtil.getMainActivityClassName());
        return intent;
    }
}
