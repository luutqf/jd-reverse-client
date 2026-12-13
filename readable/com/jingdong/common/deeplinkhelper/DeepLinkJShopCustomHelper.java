package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.os.Bundle;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.jdsdk.utils.JShopUtils;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkJShopCustomHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（6 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>isJShopCustomSwicthOpen</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>startJShopCustomDetailPage</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>startJShopCustomLabelPage</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>startJShopCustomMainPage</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>startJShopCustomPraisedDynamicPage</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>startJShopDynamicSetPage</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkJShopCustomHelper {
    private static final String TAG = "DeepLinkJShopCustomHelper";

    private static boolean isJShopCustomSwicthOpen() {
        return DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(27));
    }

    public static void startJShopCustomDetailPage(Context context, Bundle bundle) {
        if (JShopUtils.isInEnglish(context)) {
            DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_MAINSHOP, bundle);
        } else {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(DeepLinkCommonHelper.HOST_JSHOP_DYNAMIC_DETAIL).toString(), bundle);
        }
    }

    public static void startJShopCustomLabelPage(Context context, Bundle bundle) {
        if (isJShopCustomSwicthOpen()) {
            if (OKLog.D) {
                OKLog.d(TAG, " === bundle-jshopcustom aura switch is open ");
            }
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(DeepLinkCommonHelper.HOST_JSHOP_LABEL_ACTIVITY).toString(), bundle);
        } else if (OKLog.D) {
            OKLog.d(TAG, " === bundle-jshopcustom aura switch is close ");
        }
    }

    public static void startJShopCustomMainPage(Context context, Bundle bundle) {
        if (isJShopCustomSwicthOpen()) {
            if (OKLog.D) {
                OKLog.d(TAG, " === bundle-jshopcustom aura switch is open ");
            }
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(DeepLinkCommonHelper.HOST_JSHOP_DYNA_FRAGMENT_ACTIVITY).toString(), bundle);
        } else if (OKLog.D) {
            OKLog.d(TAG, " === bundle-jshopcustom aura switch is close ");
        }
    }

    public static void startJShopCustomPraisedDynamicPage(Context context, Bundle bundle) {
        if (isJShopCustomSwicthOpen()) {
            if (OKLog.D) {
                OKLog.d(TAG, " === bundle-jshopcustom aura switch is open ");
            }
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(DeepLinkCommonHelper.HOST_JSHOP_PRAISED_DYNAMIC_ACTIVITY).toString(), bundle);
        } else if (OKLog.D) {
            OKLog.d(TAG, " === bundle-jshopcustom aura switch is close ");
        }
    }

    public static void startJShopDynamicSetPage(Context context, Bundle bundle) {
        if (isJShopCustomSwicthOpen()) {
            if (OKLog.D) {
                OKLog.d(TAG, " === bundle-jshopcustom aura switch is open ");
            }
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(DeepLinkCommonHelper.HOST_JSHOP_DYNAMIC_SET_ACTIVITY).toString(), bundle);
        } else if (OKLog.D) {
            OKLog.d(TAG, " === bundle-jshopcustom aura switch is close ");
        }
    }
}
