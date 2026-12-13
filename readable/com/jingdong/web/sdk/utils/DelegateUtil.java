package com.jingdong.web.sdk.utils;

import android.content.Context;
import com.jingdong.web.sdk.e.JdStatEndpoints;

/**
 * 逆向注释：`com/jingdong/web/sdk/utils/DelegateUtil.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>resetFileLock</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>setPreloaderContext</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DelegateUtil {
    public static void resetFileLock() {
        i.field48148 = null;
    }

    public static void setPreloaderContext(Context context) {
        com.jingdong.web.sdk.b.DeviceInfoTaskHolder.deviceInfoTaskField.contextField2 = context.getApplicationContext();
    }
}
