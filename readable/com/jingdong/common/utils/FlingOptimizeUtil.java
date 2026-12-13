package com.jingdong.common.utils;

import com.jingdong.common.recommend.RecommendClientMonitoring;
import com.jingdong.common.recommend.util.RecommendMonitorLog;
import com.jingdong.sdk.baseinfo.BaseInfo;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/FlingOptimizeUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getOptimizedVelocityY</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>isScaleEnabled</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class FlingOptimizeUtil {
    public static int getOptimizedVelocityY(int index, int index12) {
        if (index12 <= 0) {
            index12 = Integer.MAX_VALUE;
        }
        double d11 = 1.0d;
        int iOptInt = 8888;
        try {
            JSONObject listLoadMoreOptimizeConfig = CoreLibRecMobileConfig.INSTANCE.getListLoadMoreOptimizeConfig();
            if (listLoadMoreOptimizeConfig != null) {
                iOptInt = listLoadMoreOptimizeConfig.optInt("miniVelocityY", 8888);
                int iOptInt2 = listLoadMoreOptimizeConfig.optInt("deviceLevel", 0);
                double dOptDouble = listLoadMoreOptimizeConfig.optDouble("fVelocityY", 1.0d);
                try {
                    int deviceLevel = BaseInfo.getDeviceLevel();
                    boolean zIsScaleEnabled = isScaleEnabled(iOptInt2, deviceLevel);
                    if (zIsScaleEnabled) {
                        if (dOptDouble < 0.1d) {
                            d11 = 0.1d;
                        } else if (dOptDouble <= 1.0d) {
                            d11 = dOptDouble;
                        }
                    }
                    RecommendMonitorLog.logI("FlingOptimizeUtil--->getOptimizedVelocityY:", "listLoadMoreOptimizeConfig:" + listLoadMoreOptimizeConfig.toString() + " scale:" + d11 + " isEnabled:" + zIsScaleEnabled + " currentLevel:" + deviceLevel);
                } catch (Exception error11) {
                    error = error11;
                    d11 = dOptDouble;
                    RecommendClientMonitoring.catchExceptionReport(error);
                }
            }
        } catch (Exception error12) {
            error = error12;
        }
        int iRound = (int) Math.round(((double) index) * d11);
        int iAbs = Math.abs(iRound);
        if (index12 <= iOptInt || iAbs <= index12) {
            return iRound;
        }
        return (iRound >= 0 ? 1 : -1) * index12;
    }

    public static boolean isScaleEnabled(int index, int index12) {
        if ((index & 8) != 0) {
            return true;
        }
        if (index12 == 1 && (index & 1) != 0) {
            return true;
        }
        if (index12 != 2 || (index & 2) == 0) {
            return index12 == 3 && (index & 4) != 0;
        }
        return true;
    }
}
