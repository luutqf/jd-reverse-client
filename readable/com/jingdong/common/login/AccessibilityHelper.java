package com.jingdong.common.login;

import android.content.Context;
import com.jingdong.common.accessibility.AccessibilityUtil;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/login/AccessibilityHelper.java`
 *
 * <p>模块：登录链路。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`BILITY`、`UNBILITY`。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getRunningAccessibilityServiceInfo</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>isAccessibilityEnabled</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class AccessibilityHelper {
    public static final String BILITY = "1";
    private static final String TAG = "AccessibilityHelper";
    private static final String TALKBACK_BAOYI_ACTIVITY_NAME = "com.bjbyhd.voiceback.activity.BoyhoodSettingActivity";
    private static final String TALKBACK_SETTING_ACTIVITY_NAME = "com.android.talkback.TalkBackPreferencesActivity";
    public static final String UNBILITY = "0";

    public static JSONObject getRunningAccessibilityServiceInfo(Context context) {
        return AccessibilityUtil.getRunningAccessibilityServiceInfo(context);
    }

    public static boolean isAccessibilityEnabled(Context context) {
        if (context == null) {
            return false;
        }
        return AccessibilityUtil.accessibilityEnable(context);
    }
}
