package com.jingdong.common.utils;

import com.jingdong.jdsdk.constant.Constants;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/utils/CommonNightModeUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>optionsDefaultMode</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class CommonNightModeUtils {
    private static final String TAG = "CommonNightModeUtils";

    public static void optionsDefaultMode() {
        try {
            Boolean bool = Boolean.FALSE;
            boolean zBooleanValue = CommonBase.getBooleanFromPreference(Constants.SHARED_PREFERENCES_NIGHT_MODE_SETTING_DEFAULT_FLAG, bool).booleanValue();
            if (OKLog.D) {
                OKLog.d(TAG, "nightFlagSettingFlag == " + zBooleanValue);
            }
            if (zBooleanValue) {
                return;
            }
            CommonBase.putBooleanToPreference(Constants.SHARED_PREFERENCES_NIGHT_MODE_SETTING_DEFAULT_FLAG, Boolean.TRUE);
            if (CommonBase.getBooleanFromPreference(Constants.SHARED_PREFERENCES_NIGHT_MODE_SWITCH, bool).booleanValue()) {
                CommonBase.putBooleanToPreference(Constants.SHARED_PREFERENCES_NIGHT_MODE_SWITCH, bool);
            }
        } catch (Exception error11) {
            OKLog.e(TAG, error11);
        }
    }
}
