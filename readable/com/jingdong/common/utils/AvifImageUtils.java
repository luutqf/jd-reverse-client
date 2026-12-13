package com.jingdong.common.utils;

import android.text.TextUtils;
import com.jd.mobile.image.utils.AvifDecoderUtil;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;

/**
 * 逆向注释：`com/jingdong/common/utils/AvifImageUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>avifBitmapConvertEnable</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>avifEnable</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>configAvifAddGatewayKey</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>configAvifEnable</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>frescoDecoderSupport</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class AvifImageUtils {
    public static boolean avifBitmapConvertEnable() {
        return TextUtils.equals(JDMobileConfig.getInstance().getConfig("JDImageAvif", "avifConfig", "avifBitmapConvertEnable", "0"), "1");
    }

    public static boolean avifEnable() {
        return configAvifEnable() && configAvifAddGatewayKey() && frescoDecoderSupport();
    }

    public static boolean configAvifAddGatewayKey() {
        return TextUtils.equals(JDMobileConfig.getInstance().getConfig("JDImageAvif", "avifConfig", "avifAddGatewayKey", "0"), "1");
    }

    public static boolean configAvifEnable() {
        return TextUtils.equals(JDMobileConfig.getInstance().getConfig("JDImageAvif", "avifConfig", "avifEnable", "0"), "1");
    }

    public static boolean frescoDecoderSupport() {
        return AvifDecoderUtil.isHasAddAVIFDecoder();
    }
}
