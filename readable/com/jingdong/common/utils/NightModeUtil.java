package com.jingdong.common.utils;

import android.app.Activity;
import android.view.WindowManager;
import com.jingdong.jdsdk.constant.Constants;

/**
 * 逆向注释：`com/jingdong/common/utils/NightModeUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`adjustVal`。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getScreenBrightness</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>setNightModeAlpha</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>setNightModeAlpha</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class NightModeUtil {
    private static final String TAG = "NightModeUtil";
    public static final float adjustVal = 0.005f;

    public static float getScreenBrightness(Activity activity) {
        Activity activity2;
        do {
            activity2 = activity;
            activity = activity.getParent();
        } while (activity != null);
        return activity2.getWindow().getAttributes().screenBrightness;
    }

    public static void setNightModeAlpha(Activity activity) {
        Activity activity2;
        float floatValue11 = CommonBase.getBooleanFromPreference(Constants.SHARED_PREFERENCES_NIGHT_MODE_SWITCH, Boolean.FALSE).booleanValue() ? CommonBase.getJdSharedPreferences().getFloat(Constants.SHARED_PREFERENCES_NIGHT_MODE_ALPHA, -1.0f) : -1.0f;
        do {
            activity2 = activity;
            activity = activity.getParent();
        } while (activity != null);
        WindowManager.LayoutParams attributes = activity2.getWindow().getAttributes();
        attributes.screenBrightness = floatValue11;
        activity2.getWindow().setAttributes(attributes);
    }

    public static void setNightModeAlpha(Activity activity, float floatValue11, boolean flag) {
        Activity activity2;
        if (CommonBase.getBooleanFromPreference(Constants.SHARED_PREFERENCES_NIGHT_MODE_SWITCH, Boolean.FALSE).booleanValue() || flag) {
            do {
                activity2 = activity;
                activity = activity.getParent();
            } while (activity != null);
            WindowManager.LayoutParams attributes = activity2.getWindow().getAttributes();
            attributes.screenBrightness = floatValue11;
            activity2.getWindow().setAttributes(attributes);
        }
    }
}
