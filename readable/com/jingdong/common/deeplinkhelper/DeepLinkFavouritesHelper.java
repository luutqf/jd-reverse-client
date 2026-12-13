package com.jingdong.common.deeplinkhelper;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.common.login.LoginUserHelper;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkFavouritesHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`CURRENT_TAB`、`HOST_FAVOURITES`、`HOST_NOTIFY_PRICE`、`PRODUCT`、`SHOP`、`hasAddFavorite`、`hasCacelFavorite`、`isCartToFavorite`。
 *
 * <h3>成员方法（10 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>isOpenNewFavourite</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>launch</code></td><td>3</td></tr>
 * <tr><td>3</td><td>public</td><td><code>launchFavouritActivity</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>startFavouritesActivity</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>startFavouritesActivity2</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>startNotifyPriceActivity</code></td><td>2</td></tr>
 * <tr><td>8</td><td>private</td><td><code>startNotifyPriceActivity10086</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>startNotifyPriceActivity2</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>startNotifyPriceActivityForResult</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkFavouritesHelper {
    public static final String CURRENT_TAB = "currentTab";
    private static final String FAVOURITES_WEB_URL = "https://pro.m.jd.com/mall/active/3DNQ5L4CdX3wSLa8ZdzjNM11eapj/index.html?babelChannel=ttt14";
    public static final String HOST_FAVOURITES = "favourites";
    public static final String HOST_NOTIFY_PRICE = "notifyprice";
    public static final int PRODUCT = 0;
    public static final int SHOP = 1;
    public static boolean hasAddFavorite = false;
    public static boolean hasCacelFavorite = false;
    public static boolean isCartToFavorite = false;

    public static String isOpenNewFavourite() {
        return JDMobileConfig.getInstance().getConfig("JDScan", "newFavourite", "jumpUrl", "");
    }

    public static void launch(IMyActivity iMyActivity, String text, int index) {
        Bundle bundle = new Bundle();
        bundle.putString("title", text);
        bundle.putInt(CURRENT_TAB, index);
        startFavouritesActivity(iMyActivity, bundle);
    }

    public static void launchFavouritActivity(IMyActivity iMyActivity, String text, int index) {
        launch(iMyActivity, text, index);
    }

    public static void startFavouritesActivity(final IMyActivity iMyActivity, Bundle bundle) {
        LoginUserHelper.getInstance().executeLoginRunnable(iMyActivity, new Runnable() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkFavouritesHelper.1
            @Override // java.lang.Runnable
            public void run() {
                DeepLinkMHelper.startWebActivity(iMyActivity.getThisActivity(), DeepLinkFavouritesHelper.FAVOURITES_WEB_URL);
            }
        });
    }

    public static void startFavouritesActivity2(Activity activity, Bundle bundle) {
        DeepLinkMHelper.startWebActivity(activity, FAVOURITES_WEB_URL);
    }

    public static void startNotifyPriceActivity(final IMyActivity iMyActivity, final Bundle bundle) {
        LoginUserHelper.getInstance().executeLoginRunnable(iMyActivity, new Runnable() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkFavouritesHelper.2
            @Override // java.lang.Runnable
            public void run() {
                if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(8))) {
                    DeepLinkDispatch.startActivityDirect(iMyActivity.getThisActivity(), new DeepLinkUri.Builder().scheme("jingdong").host(DeepLinkFavouritesHelper.HOST_NOTIFY_PRICE).toString(), bundle);
                } else if (OKLog.D) {
                    OKLog.d("DeepLinkFavouritesHelper", "我的关注开关关闭了");
                }
            }
        });
    }

    private static void startNotifyPriceActivity10086(Context context, Bundle bundle) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(8))) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_NOTIFY_PRICE).toString(), bundle);
        } else if (OKLog.D) {
            OKLog.d("DeepLinkFavouritesHelper", "我的关注开关关闭了");
        }
    }

    public static void startNotifyPriceActivity2(Context context, Bundle bundle) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(8))) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_NOTIFY_PRICE).toString(), bundle);
        } else if (OKLog.D) {
            OKLog.d("DeepLinkFavouritesHelper", "我的关注开关关闭了");
        }
    }

    public static void startNotifyPriceActivityForResult(IMyActivity iMyActivity, Bundle bundle, int index) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(8))) {
            DeepLinkDispatch.startActivityForResult(iMyActivity.getThisActivity(), new DeepLinkUri.Builder().scheme("jingdong").host(HOST_NOTIFY_PRICE).toString(), bundle, index);
        } else if (OKLog.D) {
            OKLog.d("DeepLinkFavouritesHelper", "我的关注开关关闭了");
        }
    }
}
