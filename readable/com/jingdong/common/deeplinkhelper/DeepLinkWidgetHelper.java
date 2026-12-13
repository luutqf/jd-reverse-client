package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.os.Bundle;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkWidgetHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>WidgetEditSettingActivity</code></td><td>2</td></tr>
 * <tr><td>2</td><td>private</td><td><code>checkBundle</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkWidgetHelper {
    private static final String HOST_WIDGET_EDIT_SETTING = "WidgetEditSettingActivity";

    public static void WidgetEditSettingActivity(Context context, Bundle bundle) {
        if (context != null) {
            DeepLinkCommonHelper.startActivityDirect(context, HOST_WIDGET_EDIT_SETTING, checkBundle(bundle));
        }
    }

    private static Bundle checkBundle(Bundle bundle) {
        return bundle == null ? new Bundle() : bundle;
    }
}
