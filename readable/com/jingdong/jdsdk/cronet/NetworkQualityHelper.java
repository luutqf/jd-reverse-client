package com.jingdong.jdsdk.cronet;

import android.text.TextUtils;
import com.jd.lib.un.utils.config.UnDeviceInfo;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.jdsdk.network.JDHttpTookit;
import yd0.b;

/**
 * 逆向注释：`com/jingdong/jdsdk/cronet/NetworkQualityHelper.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getNetworkQuality</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getNetworkQualityValue</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getSysNetworkQuality</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>setAuraEngineStateListener</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class NetworkQualityHelper {
    private static final String CONFIG_KEY_ENABLE = "sysNetworkQuality";
    private static final String CONFIG_NAME = "network";
    private static final String CONFIG_SPACE = "JDHttpToolKit";
    private static a sAuraEngineStateListener;

    public interface a {
    }

    public static String getNetworkQuality() {
        return JDHttpTookit.getEngine().getWeakNetworkDetector() != null ? JDHttpTookit.getEngine().getWeakNetworkDetector().i() : "unknown";
    }

    public static int getNetworkQualityValue() {
        if (JDHttpTookit.getEngine().getWeakNetworkDetector() != null) {
            return JDHttpTookit.getEngine().getWeakNetworkDetector().h();
        }
        return 0;
    }

    public static String getSysNetworkQuality() {
        if (!TextUtils.equals(JDMobileConfig.getInstance().getConfig("JDHttpToolKit", "network", CONFIG_KEY_ENABLE, "0"), "1")) {
            return "UNKNOWN";
        }
        String manufacturer = UnDeviceInfo.getManufacturer();
        return (!TextUtils.isEmpty(manufacturer) && TextUtils.equals(manufacturer.toUpperCase(), "OPPO")) ? b.i() : "UNKNOWN";
    }

    public static void setAuraEngineStateListener(a aVar) {
        if (aVar != null) {
            sAuraEngineStateListener = aVar;
        }
    }
}
