package com.jingdong.common.deeplinkhelper;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.jingdong.common.cart.CartCommonUtil;
import com.jingdong.common.entity.cart.CartCombineOderExtParam;
import com.jingdong.common.entity.cart.CartShopFareInfo;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.common.utils.CartDraUtil;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.jdsdk.constant.CartConstant;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;
import org.json.JSONArray;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkCartHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（11 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>calculateReqType</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>forwardCombineOrderActivityFromOthers</code></td><td>6</td></tr>
 * <tr><td>3</td><td>public</td><td><code>forwardCombineOrderActivityFromOthersWithBundle</code></td><td>7</td></tr>
 * <tr><td>4</td><td>public</td><td><code>startCartCombineOrder</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>startCartCombineOrderForResult</code></td><td>3</td></tr>
 * <tr><td>6</td><td>public</td><td><code>startCartGiftPool</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>startCartMain</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>startCartMainForResult</code></td><td>3</td></tr>
 * <tr><td>9</td><td>public</td><td><code>startCartMainUseFlag</code></td><td>3</td></tr>
 * <tr><td>10</td><td>public</td><td><code>startCartTakeCoupon</code></td><td>2</td></tr>
 * <tr><td>11</td><td>public</td><td><code>startShoppingCartActivity</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkCartHelper {
    private static final String HOST_CART_COMBINE_ORDER = "combineorderactivity";
    private static final String HOST_CART_GIFTPOOL = "giftpoolactivity";
    private static final String HOST_CART_SHOPPINGCART_MAIN = "shoppingcart";
    private static final String HOST_CART_TAKE_COUPON = "carttakecouponactivity";

    /* JADX WARN: Code duplicated, block: B:18:0x0028 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:? A[RETURN, SYNTHETIC] */
    private static int calculateReqType(CartShopFareInfo cartShopFareInfo, CartShopFareInfo cartShopFareInfo2) {
        int index;
        int index12;
        if (cartShopFareInfo2 != null || cartShopFareInfo != null) {
            if (cartShopFareInfo2 == null && cartShopFareInfo != null) {
                index = cartShopFareInfo.fareType;
                index12 = 0;
            } else if (cartShopFareInfo2 == null || cartShopFareInfo != null) {
                int index13 = cartShopFareInfo2.fareType;
                index = cartShopFareInfo.fareType;
                index12 = index13;
            } else {
                index12 = cartShopFareInfo2.fareType;
            }
            if (index12 != 1 && index == 1) {
                return 2;
            }
            if (index == 1) {
                return 1;
            }
            return 0;
        }
        index12 = 1;
        index = 0;
        if (index12 != 1) {
        }
        if (index == 1) {
            return 1;
        }
        return 0;
    }

    public static void forwardCombineOrderActivityFromOthers(IMyActivity iMyActivity, JSONArray jsonArray, JSONArray jsonArray2, CartShopFareInfo cartShopFareInfo, CartShopFareInfo cartShopFareInfo2, CartCombineOderExtParam cartCombineOderExtParam) {
        if (iMyActivity == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt(CartConstant.BUNDLE_KEY_CART_COMBINEORDER_REQTYPE, calculateReqType(cartShopFareInfo, cartShopFareInfo2));
        bundle.putParcelable(CartConstant.BUNDLE_KEY_CART_COMBINEORDER_EXTPARAM, cartCombineOderExtParam);
        if (jsonArray2 == null) {
            jsonArray2 = new JSONArray();
        }
        bundle.putString("SKU_IDS", jsonArray2.toString());
        if (jsonArray == null) {
            jsonArray = new JSONArray();
        }
        bundle.putString(CartConstant.BUNDLE_KEY_CART_COMBINEORDER_FRESH_SKU_IDS, jsonArray.toString());
        if (cartShopFareInfo != null) {
            bundle.putParcelable("freshSku", cartShopFareInfo);
        }
        if (cartShopFareInfo2 != null) {
            bundle.putParcelable("normalSku", cartShopFareInfo2);
        }
        if (cartCombineOderExtParam == null || !"settlement".equals(cartCombineOderExtParam.user)) {
            startCartCombineOrder(iMyActivity.getThisActivity(), bundle);
        } else {
            startCartCombineOrderForResult(iMyActivity.getThisActivity(), bundle, 1001);
        }
    }

    public static void forwardCombineOrderActivityFromOthersWithBundle(IMyActivity iMyActivity, JSONArray jsonArray, JSONArray jsonArray2, CartShopFareInfo cartShopFareInfo, CartShopFareInfo cartShopFareInfo2, CartCombineOderExtParam cartCombineOderExtParam, Bundle bundle) {
        if (iMyActivity == null) {
            return;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putInt(CartConstant.BUNDLE_KEY_CART_COMBINEORDER_REQTYPE, calculateReqType(cartShopFareInfo, cartShopFareInfo2));
        bundle.putParcelable(CartConstant.BUNDLE_KEY_CART_COMBINEORDER_EXTPARAM, cartCombineOderExtParam);
        if (jsonArray2 == null) {
            jsonArray2 = new JSONArray();
        }
        bundle.putString("SKU_IDS", jsonArray2.toString());
        if (jsonArray == null) {
            jsonArray = new JSONArray();
        }
        bundle.putString(CartConstant.BUNDLE_KEY_CART_COMBINEORDER_FRESH_SKU_IDS, jsonArray.toString());
        if (cartShopFareInfo != null) {
            bundle.putParcelable("freshSku", cartShopFareInfo);
        }
        if (cartShopFareInfo2 != null) {
            bundle.putParcelable("normalSku", cartShopFareInfo2);
        }
        if (cartCombineOderExtParam == null || !"settlement".equals(cartCombineOderExtParam.user)) {
            startCartCombineOrder(iMyActivity.getThisActivity(), bundle);
        } else {
            startCartCombineOrderForResult(iMyActivity.getThisActivity(), bundle, 1001);
        }
    }

    public static void startCartCombineOrder(Context context, Bundle bundle) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(45))) {
            DeepLinkCommonHelper.startActivityDirect(context, HOST_CART_COMBINE_ORDER, bundle);
        }
    }

    public static void startCartCombineOrderForResult(Activity activity, Bundle bundle, int index) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(45))) {
            DeepLinkCommonHelper.startActivityForResult(activity, HOST_CART_COMBINE_ORDER, bundle, index);
        }
    }

    public static void startCartGiftPool(Context context, Bundle bundle) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(45))) {
            DeepLinkCommonHelper.startActivityDirect(context, "giftpoolactivity", bundle);
        }
    }

    public static void startCartMain(Context context, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString(CartDraUtil.EXTRA_STC, String.valueOf(System.currentTimeMillis()));
        if (CartCommonUtil.isJumpToCartOpen()) {
            CartCommonUtil.jumpToCart(context);
        } else if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(45))) {
            CartCommonUtil.prefetchCartData(bundle, null, true);
            DeepLinkCommonHelper.startActivityDirect(context, "shoppingcart", bundle);
        }
    }

    public static void startCartMainForResult(Activity activity, Bundle bundle, int index) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString(CartDraUtil.EXTRA_STC, String.valueOf(System.currentTimeMillis()));
        if (CartCommonUtil.isJumpToCartOpen()) {
            CartCommonUtil.jumpToCart(activity);
        } else if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(45))) {
            CartCommonUtil.prefetchCartData(bundle, null, true);
            DeepLinkCommonHelper.startActivityForResult(activity, "shoppingcart", bundle, index);
        }
    }

    public static void startCartMainUseFlag(Context context, Bundle bundle, int index) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        bundle2.putString(CartDraUtil.EXTRA_STC, String.valueOf(System.currentTimeMillis()));
        if (CartCommonUtil.isJumpToCartOpen()) {
            CartCommonUtil.jumpToCart(context);
        } else if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(45))) {
            DeepLinkCommonHelper.startActivity(context, "shoppingcart", bundle2, true, index, false, "");
        }
    }

    public static void startCartTakeCoupon(Context context, Bundle bundle) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(45))) {
            DeepLinkCommonHelper.startActivityDirect(context, HOST_CART_TAKE_COUPON, bundle);
        }
    }

    public static void startShoppingCartActivity(Context context, Bundle bundle, boolean flag) {
        if (CartCommonUtil.isJumpToCartOpen()) {
            CartCommonUtil.jumpToCart(context);
            return;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        String strPrefetchCartData = CartCommonUtil.prefetchCartData(bundle, null, true);
        if (!TextUtils.isEmpty(strPrefetchCartData)) {
            bundle.putString(CartConstant.KEY_PREFETCH_ID, strPrefetchCartData);
        }
        bundle.putString(CartDraUtil.EXTRA_STC, String.valueOf(System.currentTimeMillis()));
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host("shoppingcart").toString(), bundle);
    }
}
