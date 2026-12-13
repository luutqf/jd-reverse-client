package com.jd.security.jdguard.fingerprint;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.core.content.PermissionChecker;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.sdk.baseinfo.BaseInfo;

/**
 * 蓝牙状态检测（原混淆类 {@code at.d}，18 行）。
 *
 * <p>{@link #is(Context)}：需 BLUETOOTH 权限：
 * <ul>
 *   <li>无权限 → "null"；</li>
 *   <li>有权限 → BaseInfo.isBluetoothEnabled() ? "1" : "0"。</li>
 * </ul>
 *
 * <p>被设备指纹（101 入参 [1]）与环境扫描使用。
 */
public class BluetoothChecker {

    /** 蓝牙是否开启（原方法 a）。 */
    @SuppressLint({"MissingPermission"})
    public static String is(Context context) {
        if (PermissionChecker.checkSelfPermission(context,
                "android.permission.BLUETOOTH") != 0) {
            return TNConstants.NULL_VALUE;
        }
        return BaseInfo.isBluetoothEnabled() ? "1" : "0";
    }
}
