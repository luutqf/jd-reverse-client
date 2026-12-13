package com.jingdong.common.utils;

import androidx.annotation.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/UpdateHelper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getListVersion</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>putListVersion</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class UpdateHelper {
    private static final String KEY_LAST_VERSION = "personal_last_update_version_";

    private UpdateHelper() {
    }

    @Nullable
    public static String getListVersion(String text) {
        return CommonBase.getJdSharedPreferences().getString(KEY_LAST_VERSION + text, null);
    }

    public static void putListVersion(String text, String text2) {
        CommonBase.getJdSharedPreferences().edit().putString(KEY_LAST_VERSION + text, text2).apply();
    }
}
