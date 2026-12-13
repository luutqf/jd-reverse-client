package com.jingdong.common.deeplinkhelper;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.jingdong.common.BaseActivity;
import com.jingdong.common.runTimeConfig.ConfigUtil;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.sdk.deeplink.DeepLinkUri;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkCouponCenterHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`DISPLAY_TAB_MAIN_AND_MARKET`、`EXTRA_REFRESH_COUPON`、`TAB_MAIN`、`TAB_MARKET`。
 *
 * <h3>成员方法（14 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>checkDeepLinkHost</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getCouponActivityUrl</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getDisplayCouponTabConfig</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>isDisplayCouponMarket</code></td><td>0</td></tr>
 * <tr><td>5</td><td>private</td><td><code>isStartMarket</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>startCouponCenter</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>startCouponCenterByTab</code></td><td>3</td></tr>
 * <tr><td>8</td><td>public</td><td><code>startCouponCenterByTabForResult</code></td><td>4</td></tr>
 * <tr><td>9</td><td>private</td><td><code>startCouponCenterDynamic</code></td><td>4</td></tr>
 * <tr><td>10</td><td>public</td><td><code>startMarketHistory</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>startCouponCenter</code></td><td>2</td></tr>
 * <tr><td>12</td><td>private</td><td><code>startCouponCenter</code></td><td>3</td></tr>
 * <tr><td>13</td><td>public</td><td><code>startCouponCenter</code></td><td>2</td></tr>
 * <tr><td>14</td><td>public</td><td><code>startCouponCenter</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkCouponCenterHelper {
    public static final String DISPLAY_TAB_MAIN_AND_MARKET = "2";
    public static final String EXTRA_REFRESH_COUPON = "refresh_coupon";
    private static final String HOST_COUPONCENTER_MARKET_ACTIVITY = "couponcenter_market";
    private static final String TAB_ID_KEY = "tab";
    private static final String TAB_ID_VALUE_MARKET = "1";
    public static final int TAB_MAIN = 0;
    public static final int TAB_MARKET = 1;
    private static final String TAG = "DeepLinkCouponCenterHelper";

    private static boolean checkDeepLinkHost(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return false;
        }
        com.jingdong.sdk.deeplink.a aVarD = com.jingdong.sdk.deeplink.b.a().d(new DeepLinkUri.Builder().scheme("jingdong").host(text2).toString());
        return (aVarD == null || TextUtils.isEmpty(aVarD.b())) ? false : true;
    }

    public static String getCouponActivityUrl() {
        ConcurrentHashMap<String, String> concurrentHashMap = ConfigUtil.sServerConfigHashMap;
        return (concurrentHashMap == null || !concurrentHashMap.containsKey(ConfigUtil.KEY_COUPON_ACTIVITY_URL)) ? "" : concurrentHashMap.get(ConfigUtil.KEY_COUPON_ACTIVITY_URL);
    }

    public static String getDisplayCouponTabConfig() {
        ConcurrentHashMap<String, String> concurrentHashMap = ConfigUtil.sServerConfigHashMap;
        return (concurrentHashMap == null || !concurrentHashMap.containsKey(ConfigUtil.KEY_COUPON_TAB_VALUE)) ? "2" : concurrentHashMap.get(ConfigUtil.KEY_COUPON_TAB_VALUE);
    }

    public static boolean isDisplayCouponMarket() {
        ConcurrentHashMap<String, String> concurrentHashMap = ConfigUtil.sServerConfigHashMap;
        if (concurrentHashMap == null || !concurrentHashMap.containsKey(ConfigUtil.KEY_DISPLAY_COUPON_MARKET)) {
            return true;
        }
        return "true".equals(concurrentHashMap.get(ConfigUtil.KEY_DISPLAY_COUPON_MARKET));
    }

    private static boolean isStartMarket(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        String string = bundle.getString("tab");
        if (!TextUtils.isEmpty(string)) {
            return "1".equals(string);
        }
        int index = bundle.getInt("tab", -1);
        if (index != -1) {
            return "1".equals(String.valueOf(index));
        }
        return false;
    }

    public static void startCouponCenter(Context context) {
        startCouponCenter(context, null, null);
    }

    public static void startCouponCenterByTab(Context context, String text2, int index) {
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(text2)) {
            bundle.putString("from", text2);
        }
        bundle.putInt("tab", index);
        startCouponCenter(context, bundle, null);
    }

    public static void startCouponCenterByTabForResult(Context context, String text2, int index, int index12) {
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(text2)) {
            bundle.putString("from", text2);
        }
        if (index == 0 || index == 1) {
            bundle.putInt("tab", index);
        }
        startCouponCenterDynamic(context, bundle, true, index12);
    }

    private static void startCouponCenterDynamic(Context context, Bundle bundle, boolean flag, int index) {
        if (!checkDeepLinkHost("couponcenter") || !DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(11))) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("url", "https://coupon.m.jd.com/center/getCouponCenter.action");
            DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_WEBACTIVITY, bundle2);
        } else if (flag && (context instanceof Activity)) {
            DeepLinkCommonHelper.startActivityForResult((Activity) context, "couponcenter", bundle, index);
        } else {
            DeepLinkCommonHelper.startActivityDirect(context, "couponcenter", bundle);
        }
    }

    public static void startMarketHistory(BaseActivity baseActivity) {
        if (checkDeepLinkHost(DeepLinkCommonHelper.HOST_MARKET_HISTORY_ACTIVITY) && DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(11))) {
            DeepLinkCommonHelper.startActivity(baseActivity, DeepLinkCommonHelper.HOST_MARKET_HISTORY_ACTIVITY, null, true, 0, true, "");
        }
    }

    public static void startCouponCenter(Context context, Bundle bundle) {
        startCouponCenter(context, bundle, null);
    }

    private static void startCouponCenter(Context context, Bundle bundle, String text2) {
        if (bundle == null) {
            if (TextUtils.isEmpty(text2)) {
                bundle = null;
            } else {
                bundle = new Bundle();
                bundle.putString("from", text2);
            }
        }
        startCouponCenterDynamic(context, bundle, false, -1);
    }

    public static void startCouponCenter(Context context, String text2) {
        startCouponCenter(context, null, text2);
    }

    public static void startCouponCenter(BaseActivity baseActivity, int index) {
        startCouponCenterDynamic(baseActivity, null, true, index);
    }
}
