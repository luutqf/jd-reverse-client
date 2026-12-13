package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkFloatViewHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>startFloatViewActivity</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkFloatViewHelper {
    private static final String HOST_FLOAT_VIEW_ACTIVITY = "floatviewactivity";
    private static final String INTERFACE_ACTIVITY = "com.jingdong.app.mall.open.InterfaceActivity";
    private static final String JD_SCHEME = "jingdong";

    public static void startFloatViewActivity(Context context, Bundle bundle) {
        if (context == null) {
            return;
        }
        try {
            Intent intent = new Intent();
            intent.setClassName(context.getPackageName(), "com.jingdong.app.mall.personel.FloatViewActivity");
            intent.putExtras(bundle);
            context.startActivity(intent);
        } catch (Throwable error2) {
            if (OKLog.D) {
                error2.printStackTrace();
            }
        }
    }
}
