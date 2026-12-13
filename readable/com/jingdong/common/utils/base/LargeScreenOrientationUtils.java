package com.jingdong.common.utils.base;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONObject;
import com.jd.lib.un.utils.UnAndroidUtils;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.unification.router.CallBackListener;
import com.jingdong.common.unification.router.CallBackWithReturnListener;
import com.jingdong.common.unification.router.builder.RouterEntry;
import com.jingdong.common.utils.ABTestUtils;
import com.jingdong.common.utils.CompatOThemeUtils;
import com.jingdong.common.utils.text.TextScaleModeHelper;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.baseinfo.BaseInfo;
import com.jingdong.sdk.eldermode.util.JDElderModeUtils;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.sdk.utils.DPIUtil;

/**
 * 逆向注释：`com/jingdong/common/utils/base/LargeScreenOrientationUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>isLargeScreenWH</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>setOrientationForLargeScreen</code></td><td>3</td></tr>
 * <tr><td>3</td><td>public</td><td><code>supportRotateScreen</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>useLargeScreenRotate</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getLargeScreenRotateConfig</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class LargeScreenOrientationUtils {
    private static final String TAG = "LargeScreenOrientationU";
    private static int largeScreenThreshold = DPIUtil.dip2px(600.0f);
    private static boolean obtainLargeDeviceSwitcherStatus = false;
    private static boolean needOptLargeDeviceOri = false;

    private static boolean isLargeScreenWH(Activity activity) {
        Rect deviceDisplayRect = UnAndroidUtils.getDeviceDisplayRect(activity);
        return deviceDisplayRect.width() >= largeScreenThreshold && deviceDisplayRect.height() >= largeScreenThreshold;
    }

    public static void setOrientationForLargeScreen(Activity activity, boolean flag, int index) {
        try {
            if (Build.VERSION.SDK_INT == 26 && CompatOThemeUtils.isTranslucentOrFloating(activity)) {
                return;
            }
            if (supportRotateScreen(activity)) {
                if (OKLog.D) {
                    OKLog.d(TAG, "setOrientationForLargeScreen set SCREEN_ORIENTATION_BEHIND");
                }
                index = 3;
                if (3 == activity.getRequestedOrientation()) {
                    return;
                }
            } else {
                if (!flag) {
                    return;
                }
                if (OKLog.D) {
                    OKLog.d(TAG, "setOrientationForLargeScreen set " + index);
                }
                if (index == activity.getRequestedOrientation()) {
                    return;
                }
            }
            activity.setRequestedOrientation(index);
        } catch (Throwable unused) {
        }
    }

    public static boolean supportRotateScreen(Activity activity) {
        return (activity == null || Build.VERSION.SDK_INT < 24 || activity.isInMultiWindowMode() || !useLargeScreenRotate(activity) || !isLargeScreenWH(activity) || JDElderModeUtils.isElderMode() || "large".equals(TextScaleModeHelper.INSTANCE.getInstance().getTextSizeScaleMode())) ? false : true;
    }

    public static boolean useLargeScreenRotate(Context context) {
        if (obtainLargeDeviceSwitcherStatus) {
            if (OKLog.D) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(needOptLargeDeviceOri ? "enable" : "not enable");
                sb2.append(" switch orientation");
                OKLog.d(TAG, sb2.toString());
            }
            return needOptLargeDeviceOri;
        }
        String config = JDMobileConfig.getInstance().getConfig("mPaaSABTest", "landscapeConfig", "enable", "1");
        if (TextUtils.equals(ABTestUtils.VALUE_INVALID, config)) {
            if (OKLog.D) {
                OKLog.d(TAG, "default enable switch orientation");
            }
            return false;
        }
        boolean zEquals = TextUtils.equals("1", config);
        if (zEquals) {
            String deviceBrand = BaseInfo.getDeviceBrand();
            String config2 = JDMobileConfig.getInstance().getConfig("mPaaSABTest", "landscapeConfig", "brandList");
            if (OKLog.D) {
                OKLog.d(TAG, "needHandleOrientationForLarge  deviceBrand:" + deviceBrand + "  brandList:" + config2);
            }
            if (!TextUtils.isEmpty(deviceBrand) && !TextUtils.isEmpty(config2)) {
                try {
                    zEquals = JDJSON.parseArray(config2).contains(deviceBrand.toLowerCase()) ? zEquals : false;
                } catch (Throwable unused) {
                }
            }
        }
        needOptLargeDeviceOri = zEquals;
        obtainLargeDeviceSwitcherStatus = true;
        if (OKLog.D) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(needOptLargeDeviceOri ? "enable" : "not enable");
            sb3.append(" switch orientation");
            OKLog.d(TAG, sb3.toString());
        }
        return zEquals;
    }

    public void getLargeScreenRotateConfig(Context context, JDJSONObject jDJSONObject, RouterEntry routerEntry) {
        CallBackListener callBackListener;
        if (context == null || routerEntry == null || (callBackListener = routerEntry.callBackListener) == null || !(callBackListener instanceof CallBackWithReturnListener)) {
            return;
        }
        ((CallBackWithReturnListener) routerEntry.callBackListener).onComplete(Integer.valueOf(useLargeScreenRotate(JdSdk.getInstance().getApplicationContext()) ? 1 : 0));
    }
}
