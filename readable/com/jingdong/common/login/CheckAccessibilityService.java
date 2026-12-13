package com.jingdong.common.login;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/common/login/CheckAccessibilityService.java`
 *
 * <p>模块：登录链路。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`ACCESSIBILITY_APP_NAME`、`ACCESSIBILITY_EVENT_TYPES`、`ACCESSIBILITY_FEEDBACK_TYPE`、`ACCESSIBILITY_FLAGS`、`ACCESSIBILITY_SERVICE_ID`、`CAN_REQUEST_TOUCH_EXPLORATION_MODE`、`CAN_RETRIEVE_WINDOW_CONTENT`、`NOTIFICATION_TIMEOUT`。
 *
 * <h3>成员方法（6 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>buildVersionHeightJellyBean</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>getAccessibilityServiceName</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getEnableAccessibilityServiceAppName</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getInstallAccessibilityServiceAppName</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getRunningAccessibilityServiceInfo</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>isEnableAccessibilityService</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class CheckAccessibilityService {
    public static final String ACCESSIBILITY_APP_NAME = "accessibilityAppName";
    public static final String ACCESSIBILITY_EVENT_TYPES = "accessibilityEventTypes";
    public static final String ACCESSIBILITY_FEEDBACK_TYPE = "accessibilityFeedbackType";
    public static final String ACCESSIBILITY_FLAGS = "accessibilityFlags";
    public static final String ACCESSIBILITY_SERVICE_ID = "accessibilityServiceId";
    public static final String CAN_REQUEST_TOUCH_EXPLORATION_MODE = "canRequestTouchExplorationMode";
    public static final String CAN_RETRIEVE_WINDOW_CONTENT = "canRetrieveWindowContent";
    public static final String NOTIFICATION_TIMEOUT = "notificationTimeout";

    public static boolean buildVersionHeightJellyBean() {
        return true;
    }

    private static String getAccessibilityServiceName(Context context, AccessibilityServiceInfo accessibilityServiceInfo) throws PackageManager.NameNotFoundException {
        if (context != null && accessibilityServiceInfo != null) {
            try {
                String id2 = accessibilityServiceInfo.getId();
                return TextUtils.isEmpty(id2) ? "" : context.getPackageManager().getPackageInfo(id2.substring(0, id2.lastIndexOf("/")), 0).applicationInfo.loadLabel(context.getPackageManager()).toString();
            } catch (Exception unused) {
            }
        }
        return "";
    }

    public static String getEnableAccessibilityServiceAppName(Context context) throws PackageManager.NameNotFoundException {
        AccessibilityManager accessibilityManager;
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        if (!buildVersionHeightJellyBean() || (accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility")) == null || !accessibilityManager.isEnabled() || (enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) == null || enabledAccessibilityServiceList.isEmpty()) {
            return null;
        }
        return getAccessibilityServiceName(context, enabledAccessibilityServiceList.get(0));
    }

    public static String[] getInstallAccessibilityServiceAppName(Context context) throws PackageManager.NameNotFoundException {
        AccessibilityManager accessibilityManager;
        List<AccessibilityServiceInfo> installedAccessibilityServiceList;
        if (!buildVersionHeightJellyBean() || (accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility")) == null || !accessibilityManager.isEnabled() || (installedAccessibilityServiceList = accessibilityManager.getInstalledAccessibilityServiceList()) == null || installedAccessibilityServiceList.isEmpty()) {
            return null;
        }
        String[] strArr = new String[installedAccessibilityServiceList.size()];
        for (AccessibilityServiceInfo accessibilityServiceInfo : installedAccessibilityServiceList) {
            strArr[installedAccessibilityServiceList.indexOf(accessibilityServiceInfo)] = getAccessibilityServiceName(context, accessibilityServiceInfo);
        }
        return strArr;
    }

    public static Map getRunningAccessibilityServiceInfo(Context context) throws PackageManager.NameNotFoundException {
        if (!buildVersionHeightJellyBean()) {
            return null;
        }
        HashMap map = new HashMap();
        AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            map.clear();
            return map;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        if (enabledAccessibilityServiceList == null || enabledAccessibilityServiceList.isEmpty()) {
            map.clear();
            return map;
        }
        AccessibilityServiceInfo accessibilityServiceInfo = enabledAccessibilityServiceList.get(0);
        map.put("accessibilityServiceId", accessibilityServiceInfo.getId());
        map.put("accessibilityAppName", getAccessibilityServiceName(context, accessibilityServiceInfo));
        map.put("accessibilityEventTypes", Integer.toString(accessibilityServiceInfo.eventTypes));
        map.put("accessibilityFeedbackType", Integer.toString(accessibilityServiceInfo.feedbackType));
        map.put("accessibilityFlags", Integer.toString(accessibilityServiceInfo.flags));
        map.put("canRetrieveWindowContent", Boolean.toString(accessibilityServiceInfo.getCanRetrieveWindowContent()));
        map.put("notificationTimeout", Long.toString(accessibilityServiceInfo.notificationTimeout));
        map.put("canRequestTouchExplorationMode", Boolean.toString(accessibilityManager.isTouchExplorationEnabled()));
        return map;
    }

    public static boolean isEnableAccessibilityService(Context context) {
        AccessibilityManager accessibilityManager;
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        return buildVersionHeightJellyBean() && (accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility")) != null && accessibilityManager.isEnabled() && (enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) != null && !enabledAccessibilityServiceList.isEmpty() && accessibilityManager.isTouchExplorationEnabled();
    }
}
