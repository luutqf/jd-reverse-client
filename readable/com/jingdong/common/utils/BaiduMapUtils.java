package com.jingdong.common.utils;



/**
 * 逆向注释：`com/jingdong/common/utils/BaiduMapUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>bdDecrypt</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>bdEncrypt</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class BaiduMapUtils {
    private static final double x_pi = 52.35987755982988d;

    public static double[] bdDecrypt(double d11, double d12) {
        double d13 = d12 - 0.0065d;
        double d14 = d11 - 0.006d;
        double dSqrt = Math.sqrt((d13 * d13) + (d14 * d14)) - (Math.sin(d14 * x_pi) * 2.0E-5d);
        double dAtan2 = Math.atan2(d14, d13) - (Math.cos(d13 * x_pi) * 3.0E-6d);
        return new double[]{Math.sin(dAtan2) * dSqrt, dSqrt * Math.cos(dAtan2)};
    }

    public static double[] bdEncrypt(double d11, double d12) {
        double dSqrt = Math.sqrt((d12 * d12) + (d11 * d11)) + (Math.sin(d11 * x_pi) * 2.0E-5d);
        double dAtan2 = Math.atan2(d11, d12) + (Math.cos(d12 * x_pi) * 3.0E-6d);
        return new double[]{(Math.sin(dAtan2) * dSqrt) + 0.006d, (dSqrt * Math.cos(dAtan2)) + 0.0065d};
    }
}
