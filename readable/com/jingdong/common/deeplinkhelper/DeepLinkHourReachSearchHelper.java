package com.jingdong.common.deeplinkhelper;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.jingdong.common.AppProperties;
import com.jingdong.common.search.SearchConstants;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.pdj.libcore.preload.RoutePreRequestRegistry;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkHourReachSearchHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>checkBundle</code></td><td>1</td></tr>
 * <tr><td>2</td><td>private</td><td><code>isSearchSwitchOpen</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>startChannelProductListActivity</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>startChannelSearchActivity</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>startHourReachProductListActivity</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>startWMSearchScanFallbackActivity</code></td><td>2</td></tr>
 * <tr><td>7</td><td>private</td><td><code>startChannelSearchActivity</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkHourReachSearchHelper {
    private static Bundle checkBundle(Bundle bundle) {
        return bundle == null ? new Bundle() : bundle;
    }

    private static boolean isSearchSwitchOpen() {
        return DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(110));
    }

    public static void startChannelProductListActivity(Context context, Bundle bundle) {
        if (context != null && isSearchSwitchOpen()) {
            Bundle bundleCheckBundle = checkBundle(bundle);
            RoutePreRequestRegistry.startPreRequest("channelProductList", bundleCheckBundle);
            if (!bundleCheckBundle.containsKey("requestCode")) {
                DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_CHANNELPRODUCTLIST_ACTIVITY, bundleCheckBundle);
                return;
            }
            int index = 404;
            try {
                index = bundleCheckBundle.getInt("requestCode", 404);
            } catch (Exception unused) {
            }
            if (context instanceof Activity) {
                DeepLinkCommonHelper.startActivityForResult((Activity) context, DeepLinkCommonHelper.HOST_CHANNELPRODUCTLIST_ACTIVITY, bundleCheckBundle, index);
            }
        }
    }

    public static void startChannelSearchActivity(Context context, Bundle bundle) {
        startChannelSearchActivity(context, bundle, null);
    }

    public static void startHourReachProductListActivity(Context context, Bundle bundle) {
        if (context != null && isSearchSwitchOpen()) {
            Bundle bundleCheckBundle = checkBundle(bundle);
            if (!bundleCheckBundle.containsKey("requestCode")) {
                DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_HOURREACHPRODUCTLIST_ACTIVITY, bundleCheckBundle);
                return;
            }
            int index = 404;
            try {
                index = bundleCheckBundle.getInt("requestCode", 404);
            } catch (Exception unused) {
            }
            if (context instanceof Activity) {
                DeepLinkCommonHelper.startActivityForResult((Activity) context, DeepLinkCommonHelper.HOST_HOURREACHPRODUCTLIST_ACTIVITY, bundleCheckBundle, index);
            }
        }
    }

    public static void startWMSearchScanFallbackActivity(Context context, Bundle bundle) {
        if ((AppProperties.isWaiMaiApp() || AppProperties.isDaoJiaApp()) && context != null && isSearchSwitchOpen()) {
            Bundle bundleCheckBundle = checkBundle(bundle);
            if (!bundleCheckBundle.containsKey("requestCode")) {
                DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_WMSEARCHSCANFALLBACK_ACTIVITY, bundleCheckBundle);
                return;
            }
            int index = 404;
            try {
                index = bundleCheckBundle.getInt("requestCode", 404);
            } catch (Exception unused) {
            }
            if (context instanceof Activity) {
                DeepLinkCommonHelper.startActivityForResult((Activity) context, DeepLinkCommonHelper.HOST_WMSEARCHSCANFALLBACK_ACTIVITY, bundleCheckBundle, index);
            }
        }
    }

    private static void startChannelSearchActivity(Context context, Bundle bundle, String text2) {
        if (context != null && isSearchSwitchOpen()) {
            Bundle bundleCheckBundle = checkBundle(bundle);
            if (!TextUtils.isEmpty(text2)) {
                bundleCheckBundle.putString(SearchConstants.PREPATH, text2);
            }
            DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_CHANNELSEARCH_ACTIVITY, bundleCheckBundle);
        }
    }
}
