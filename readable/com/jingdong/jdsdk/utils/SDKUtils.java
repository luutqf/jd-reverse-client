package com.jingdong.jdsdk.utils;

import android.os.Build;

/**
 * 逆向注释：`com/jingdong/jdsdk/utils/SDKUtils.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getSDKVersion</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>isSDKVersionMoreThan16</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>isSDKVersionMoreThan20</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>isSDKVersionMoreThan21</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>isSDKVersionMoreThan23</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class SDKUtils {
    public static int getSDKVersion() {
        return Build.VERSION.SDK_INT;
    }

    public static boolean isSDKVersionMoreThan16() {
        return getSDKVersion() > 4;
    }

    public static boolean isSDKVersionMoreThan20() {
        return getSDKVersion() > 6;
    }

    public static boolean isSDKVersionMoreThan21() {
        return getSDKVersion() > 7;
    }

    public static boolean isSDKVersionMoreThan23() {
        return getSDKVersion() > 10;
    }
}
