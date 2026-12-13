package com.jingdong.common.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONArray;
import com.jd.lib.cashier.sdk.core.utils.JDDarkUtil;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.BaseFrameUtil;
import com.jingdong.common.album.livephoto.LivePhotoUtils;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.baseinfo.BaseInfoForThird;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/utils/GestureBarUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`MainFrameActivity`。
 *
 * <h3>成员方法（11 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getNaviBarColor</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>isAdapterGestureBar</code></td><td>0</td></tr>
 * <tr><td>3</td><td>private</td><td><code>isBlack</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>isFullScreenGestureOn</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>isGestureNavigationEnabled</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>isNavigationSwitchOpen</code></td><td>0</td></tr>
 * <tr><td>7</td><td>private</td><td><code>isSDKAdapter</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>isSwitchOpen</code></td><td>0</td></tr>
 * <tr><td>9</td><td>private</td><td><code>isXiaomi</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>setNavigationBarColor</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>setNavigationBarColorForPage</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class GestureBarUtils {
    private static String[] blackList;
    public static final String MainFrameActivity = BaseFrameUtil.getMainActivityClassName();
    private static boolean result = false;
    private static boolean lastResult = true;
    private static String[] blackListLocal = {"com.jd.lib.productdetail.mainimage.bigimage.PdBigImageActivity"};

    public static String getNaviBarColor() {
        return DeepDarkChangeManager.getInstance().getUIMode() == 1 ? JDDarkUtil.COLOR_0000000 : JDDarkUtil.COLOR_FFFFFFF;
    }

    public static boolean isAdapterGestureBar() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean flag = lastResult;
        if (!flag) {
            return flag;
        }
        boolean flag12 = isFullScreenGestureOn() && isXiaomi() && isGestureNavigationEnabled(JdSdk.getInstance().getApplicationContext()) && isSDKAdapter() && isSwitchOpen();
        result = flag12;
        lastResult = flag12;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        OKLog.d(GestureBarUtils.class.getName(), "-------timeCost-------" + jCurrentTimeMillis2);
        return result;
    }

    private static boolean isBlack(String text2) {
        if (TextUtils.isEmpty(text2) || TextUtils.equals("0", JDMobileConfig.getInstance().getConfig("unification", "navigationBg", "isBlackOpen", "0"))) {
            return true;
        }
        try {
            String[] strArr = blackList;
            if (strArr == null || strArr.length > 0) {
                String config = JDMobileConfig.getInstance().getConfig("unification", "navigationBg", "page");
                if (!TextUtils.isEmpty(config)) {
                    blackList = (String[]) ((JDJSONArray) JDJSON.parse(config)).toArray(new String[0]);
                }
            }
            for (int index = 0; index < blackListLocal.length; index++) {
                String text22 = blackList[0];
                if (OKLog.D) {
                    OKLog.d(GestureBarUtils.class.getName(), text22);
                }
                if (text2.contains(text22)) {
                    return true;
                }
            }
            String[] strArr2 = blackList;
            if (strArr2 != null && strArr2.length != 0) {
                int index12 = 0;
                while (true) {
                    String[] strArr3 = blackList;
                    if (index12 >= strArr3.length) {
                        break;
                    }
                    String text3 = strArr3[0];
                    if (OKLog.D) {
                        OKLog.d(GestureBarUtils.class.getName(), text3);
                    }
                    if (text2.contains(text3)) {
                        return true;
                    }
                    index12++;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static boolean isFullScreenGestureOn() {
        return Settings.Global.getInt(JdSdk.getInstance().getApplication().getContentResolver(), "force_fsg_nav_bar", 0) != 0;
    }

    public static boolean isGestureNavigationEnabled(Context context) {
        return Build.VERSION.SDK_INT >= 29 && Settings.Secure.getInt(context.getContentResolver(), "navigation_mode", 0) == 2;
    }

    public static boolean isNavigationSwitchOpen() {
        return TextUtils.equals("1", JDMobileConfig.getInstance().getConfig("unification", "navigationBg", "isOpen", "0"));
    }

    private static boolean isSDKAdapter() {
        return Build.VERSION.SDK_INT >= 30;
    }

    public static boolean isSwitchOpen() {
        return TextUtils.equals("1", JDMobileConfig.getInstance().getConfig("unification", "immXiaomiGesture", "isOpen", "0"));
    }

    private static boolean isXiaomi() {
        return BaseInfoForThird.getDeviceManufacture("com/jingdong/common/utils/GestureBarUtils.isXiaomi").equalsIgnoreCase(LivePhotoUtils.BRAND_XIAOMI);
    }

    public static void setNavigationBarColor(Activity activity) {
        if (activity == null || !isNavigationSwitchOpen()) {
            return;
        }
        try {
            activity.getWindow().setNavigationBarColor(Color.parseColor(getNaviBarColor()));
        } catch (Exception unused) {
        }
    }

    public static void setNavigationBarColorForPage(Activity activity) {
        if (activity == null || !isNavigationSwitchOpen() || isBlack(activity.getClass().getName())) {
            return;
        }
        try {
            activity.getWindow().setNavigationBarColor(Color.parseColor(getNaviBarColor()));
        } catch (Exception unused) {
        }
    }
}
