package com.jd.stat.common;

import android.content.Context;
import android.content.pm.PackageManager;

/**
 * 权限检查（原混淆类 {@code com.jd.stat.common.PermissionChecker}，23 行）。
 *
 * <ConnectivityUtils>{@link #is(Context,String)}：checkPermission == 0 才算授予；
 * {@link #AndroidIdFallbackReader(Context,String)}：SDK<23 直接视为授予（`!DeviceEnvProbe.c()`）。
 */
public class PermissionChecker {

    /** 是否已授予权限（原方法 a）。 */
    public static boolean is(Context context, String permission) {
        if (context == null) {
            return false;
        }
        PackageManager pm = context.getPackageManager();
        String packageName = context.getPackageName();
        return pm != null && packageName != null
                && pm.checkPermission(permission, packageName) == 0;
    }

    /** 是否已授予权限（兼容低版本）（原方法 AndroidIdFallbackReader）。 */
    public static boolean AndroidIdFallbackReader(Context context, String permission) {
        if (context == null) {
            return false;
        }
        return !com.jd.stat.common.utils.JdStatUtils.c()
                || context.getPackageManager().checkPermission(
                permission, context.getPackageName()) == 0;
    }
}
