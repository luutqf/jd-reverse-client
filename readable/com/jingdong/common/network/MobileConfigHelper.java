package com.jingdong.common.network;

import android.text.TextUtils;
import com.jd.framework.json.JDJSON;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import java.util.List;

/**
 * 逆向注释：`com/jingdong/common/network/MobileConfigHelper.java`
 *
 * <p>模块：网络请求层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`MC_KEY_ADVANCED_MODE_ENABLE`、`MC_KEY_CDN_DOMAIN_LIST`、`MC_NETWORK_DOMAIN_IMG`、`MC_NETWORK_KEY`。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>isCDNAdvancedModeEnable</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>isSupportCDNAdvancedMode</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class MobileConfigHelper {
    public static final String MC_KEY_ADVANCED_MODE_ENABLE = "cdnAdvancedMode";
    public static final String MC_KEY_CDN_DOMAIN_LIST = "cdnDomainList";
    public static final String MC_NETWORK_DOMAIN_IMG = "image";
    public static final String MC_NETWORK_KEY = "JDHttpToolKit";

    public static boolean isCDNAdvancedModeEnable() {
        return TextUtils.equals("1", JDMobileConfig.getInstance().getConfig("JDHttpToolKit", "image", MC_KEY_ADVANCED_MODE_ENABLE, "0"));
    }

    public static boolean isSupportCDNAdvancedMode(String text2) {
        String config = JDMobileConfig.getInstance().getConfig("JDHttpToolKit", "image", MC_KEY_CDN_DOMAIN_LIST, "");
        if (TextUtils.isEmpty(config)) {
            return false;
        }
        List array = JDJSON.parseArray(config, String.class);
        if (text2 == null || text2.isEmpty()) {
            return false;
        }
        return array.contains(text2);
    }
}
