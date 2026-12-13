package com.jingdong.common.utils;

import com.jingdong.jdsdk.utils.SharedPreferencesUtil;

/**
 * 逆向注释：`com/jingdong/common/utils/AddressStorageUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getCityIDFromSharedPreferences</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getDistrictIdFromSharedPreferences</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getProvinceIDFromSharedPreferences</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getRememberStateSharedPreferences</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getTownIdFromSharedPreferences</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class AddressStorageUtil {
    public static String getCityIDFromSharedPreferences() {
        return SharedPreferencesUtil.getSharedPreferences().getString("globalCityID", null);
    }

    public static String getDistrictIdFromSharedPreferences() {
        return SharedPreferencesUtil.getSharedPreferences().getString("globalDistrictID", null);
    }

    public static String getProvinceIDFromSharedPreferences() {
        return SharedPreferencesUtil.getSharedPreferences().getString("globalProvinceID", null);
    }

    public static Boolean getRememberStateSharedPreferences() {
        return Boolean.valueOf(CommonBase.getJdSharedPreferences().getBoolean("rememberRegion", false));
    }

    public static String getTownIdFromSharedPreferences() {
        return SharedPreferencesUtil.getSharedPreferences().getString("globalTownID", null);
    }
}
