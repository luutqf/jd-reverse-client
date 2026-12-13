package com.jingdong.common.utils;

import android.R;
import android.app.Activity;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.TypedArray;
import com.jingdong.sdk.threadpool.utils.LogUtil;

/**
 * 逆向注释：`com/jingdong/common/utils/CompatOThemeUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>isFixedOrientation</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>isFixedOrientationLandscape</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>isFixedOrientationPortrait</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>isTranslucentOrFloating</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>printThemeAttr</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>isFixedOrientation</code></td><td>1</td></tr>
 * <tr><td>7</td><td>private</td><td><code>isTranslucentOrFloating</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class CompatOThemeUtils {
    public static boolean isFixedOrientation(int index) {
        return isFixedOrientationLandscape(index) || isFixedOrientationPortrait(index) || index == 14;
    }

    public static boolean isFixedOrientationLandscape(int index) {
        return index == 0 || index == 6 || index == 8 || index == 11;
    }

    public static boolean isFixedOrientationPortrait(int index) {
        return index == 1 || index == 7 || index == 9 || index == 12;
    }

    public static boolean isTranslucentOrFloating(Activity activity) {
        TypedArray typedArrayObtainStyledAttributes = activity.getTheme().obtainStyledAttributes(new int[]{R.attr.windowIsTranslucent, R.attr.windowIsFloating, R.attr.windowSwipeToDismiss});
        boolean flag = typedArrayObtainStyledAttributes.getBoolean(0, false);
        boolean flag12 = typedArrayObtainStyledAttributes.getBoolean(1, false);
        boolean flag13 = !flag && typedArrayObtainStyledAttributes.getBoolean(2, false);
        LogUtil.i("isTranslucent::" + flag, "isFloating::" + flag12, "isSwipeToDismiss:" + flag13);
        typedArrayObtainStyledAttributes.recycle();
        return flag12 || flag || flag13;
    }

    public static boolean printThemeAttr(Activity activity) {
        try {
            int index = activity.getPackageManager().getActivityInfo(activity.getComponentName(), 1).screenOrientation;
            boolean zIsFixedOrientation = isFixedOrientation(index);
            ApplicationInfo applicationInfo = activity.getApplicationInfo();
            LogUtil.i("fixedOrientation::" + zIsFixedOrientation, "screenOrientation==" + index, "requestedOrientation==" + activity.getRequestedOrientation(), "target sdk::" + applicationInfo.targetSdkVersion);
            TypedArray typedArrayObtainStyledAttributes = activity.getTheme().obtainStyledAttributes(new int[]{R.attr.windowIsTranslucent, R.attr.windowIsFloating, R.attr.windowSwipeToDismiss, R.attr.windowFullscreen});
            boolean zIsTranslucentOrFloating = isTranslucentOrFloating(typedArrayObtainStyledAttributes);
            boolean flag = typedArrayObtainStyledAttributes.getBoolean(3, false);
            LogUtil.i("typedArray count::" + typedArrayObtainStyledAttributes.getIndexCount(), "typedArray lenght::" + typedArrayObtainStyledAttributes.length(), "fixedOrientation::" + zIsFixedOrientation, "isTranslucentOrFloating::" + zIsTranslucentOrFloating, "isFullScreen::" + flag);
            typedArrayObtainStyledAttributes.recycle();
            return zIsTranslucentOrFloating;
        } catch (PackageManager.NameNotFoundException error11) {
            error11.printStackTrace();
            LogUtil.e(error11.toString());
            return false;
        }
    }

    public static boolean isFixedOrientation(Activity activity) {
        ActivityInfo activityInfo;
        try {
            activityInfo = activity.getPackageManager().getActivityInfo(activity.getComponentName(), 1);
        } catch (PackageManager.NameNotFoundException error11) {
            error11.printStackTrace();
            activityInfo = null;
        }
        boolean zIsFixedOrientation = isFixedOrientation(activityInfo != null ? activityInfo.screenOrientation : -1);
        LogUtil.i("isFixedOrientation::" + zIsFixedOrientation);
        return zIsFixedOrientation;
    }

    private static boolean isTranslucentOrFloating(TypedArray typedArray) {
        boolean flag = typedArray.getBoolean(0, false);
        boolean flag12 = typedArray.getBoolean(1, false);
        boolean flag13 = !flag && typedArray.getBoolean(2, false);
        LogUtil.i("isTranslucent::" + flag, "isFloating::" + flag12, "isSwipeToDismiss:" + flag13);
        return flag12 || flag || flag13;
    }
}
