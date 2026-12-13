package com.jingdong.web.sdk;

import com.jingdong.web.sdk.b.CodecHolder;

/**
 * 逆向注释：`com/jingdong/web/sdk/MultiProcessHelper.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`PROCESS_TYPE_MULTI`、`PROCESS_TYPE_SINGLE`。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getMultiProcessAutoRecoveryEnabled</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getMultiProcessChoseTypeReason</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getMultiProcessSandBoxEnabled</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getMultiProcessType</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class MultiProcessHelper {
    public static final int PROCESS_TYPE_MULTI = 1;
    public static final int PROCESS_TYPE_SINGLE = 0;

    public static boolean getMultiProcessAutoRecoveryEnabled() {
        return DongSdkManager.getDongSettings().checkFlag(16);
    }

    public static String getMultiProcessChoseTypeReason() {
        return "";
    }

    public static boolean getMultiProcessSandBoxEnabled() {
        return DongSdkManager.getDongSettings().checkFlag(8);
    }

    public static int getMultiProcessType() {
        return g.dongSdkManagerIsDongCoreInvokerField.a().isMultiProcessEnabled() ? 1 : 0;
    }
}
