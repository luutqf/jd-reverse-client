package com.jingdong.common.utils;

import android.text.TextUtils;
import com.jingdong.common.web.IRouterParams;
import com.jingdong.jdsdk.config.Configuration;

/**
 * 逆向注释：`com/jingdong/common/utils/AppPartnerUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getOriginalPartner</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getOriginalPartnerFromJs</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>saveOriginalPartner</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class AppPartnerUtil {
    private static final String SP_KEY_ORIGINAL_PARTNER = "original_partner";

    public static String getOriginalPartner() {
        return CommonBase.getStringFromPreference(SP_KEY_ORIGINAL_PARTNER, "");
    }

    public static String getOriginalPartnerFromJs(IRouterParams iRouterParams) {
        return getOriginalPartner();
    }

    public static void saveOriginalPartner() {
        if (TextUtils.isEmpty(getOriginalPartner())) {
            CommonBase.putStringToPreference(SP_KEY_ORIGINAL_PARTNER, Configuration.getProperty("partner"));
        }
    }
}
