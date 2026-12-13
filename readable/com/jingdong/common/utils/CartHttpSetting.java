package com.jingdong.common.utils;

import android.text.TextUtils;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONObject;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.cart.CartCommonUtil;
import com.jingdong.common.controller.ShoppingBaseController;
import com.jingdong.common.lbs.jdlocation.JDLocation;
import com.jingdong.common.lbs.jdlocation.JDLocationCache;
import com.jingdong.common.lbs.jdlocation.JDLocationCacheOption;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.sdk.oklog.OKLog;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/CartHttpSetting.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`KEY_ANDROID_CART`、`KEY_LOCATION_AREA`、`KEY_LOCATION_LAT`、`KEY_LOCATION_LNG`、`KEY_MODULE_VERSIONS`、`KEY_SCENE_ID`、`KEY_ZFXFQ_BUSINESS_ID`。
 *
 * <h3>成员方法（10 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getCacheLocation</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getCacheLocationLat</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getCacheLocationLng</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>isUseCacheLocation</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>isUsePublicParam</code></td><td>0</td></tr>
 * <tr><td>6</td><td>private</td><td><code>putCartPublicParam</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>setJsonParams</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>putCartPublicParam</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>setJsonParams</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>putCartPublicParam</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class CartHttpSetting extends HttpSetting {
    public static final String KEY_ANDROID_CART = "android_cart";
    public static final String KEY_LOCATION_AREA = "locationArea";
    public static final String KEY_LOCATION_LAT = "locationLatitude";
    public static final String KEY_LOCATION_LNG = "locationLongitude";
    public static final String KEY_MODULE_VERSIONS = "moduleVersions";
    public static final String KEY_SCENE_ID = "basicShoppingProcess";
    public static final String KEY_ZFXFQ_BUSINESS_ID = "382b3c07787582b4e481d1315b20d569";
    private static final String TAG = "CartHttpSetting";
    private static final JDLocationCacheOption locationCacheOption = new JDLocationCacheOption();
    private String cartBundleVersionCode;

    public CartHttpSetting() {
        try {
            if (isUsePublicParam()) {
                this.cartBundleVersionCode = String.valueOf(CartCommonUtil.getCartBundleVersionCode());
                putCartPublicParam();
            }
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.d(TAG, error2.toString());
            }
        }
    }

    public static String getCacheLocation() {
        JDLocationCacheOption jDLocationCacheOption = locationCacheOption;
        jDLocationCacheOption.setBusinessId(KEY_ZFXFQ_BUSINESS_ID);
        jDLocationCacheOption.setSceneId("basicShoppingProcess");
        JDLocation location = JDLocationCache.getInstance().getLocation(jDLocationCacheOption);
        if (location == null) {
            return "";
        }
        return location.getProvinceId() + "_" + location.getCityId() + "_" + location.getDistrictId() + "_" + location.getTownId();
    }

    public static String getCacheLocationLat() {
        JDLocationCacheOption jDLocationCacheOption = locationCacheOption;
        jDLocationCacheOption.setBusinessId(KEY_ZFXFQ_BUSINESS_ID);
        jDLocationCacheOption.setSceneId("basicShoppingProcess");
        return String.valueOf(JDLocationCache.getInstance().getLocation(jDLocationCacheOption).getLat());
    }

    public static String getCacheLocationLng() {
        JDLocationCacheOption jDLocationCacheOption = locationCacheOption;
        jDLocationCacheOption.setBusinessId(KEY_ZFXFQ_BUSINESS_ID);
        jDLocationCacheOption.setSceneId("basicShoppingProcess");
        return String.valueOf(JDLocationCache.getInstance().getLocation(jDLocationCacheOption).getLng());
    }

    public static boolean isUseCacheLocation() {
        return TextUtils.equals(JDMobileConfig.getInstance().getConfig("jdCart", "cartCommon", "useCacheLocation", "1"), "1");
    }

    public static boolean isUsePublicParam() {
        return TextUtils.equals(JDMobileConfig.getInstance().getConfig("jdCart", "cartCommon", "usePublicParam", "1"), "1");
    }

    private void putCartPublicParam() {
        if (!TextUtils.isEmpty(this.cartBundleVersionCode)) {
            JDJSONObject jDJSONObject = new JDJSONObject();
            jDJSONObject.put(KEY_ANDROID_CART, (Object) this.cartBundleVersionCode);
            putJsonParam(KEY_MODULE_VERSIONS, jDJSONObject);
        }
        if (isUseCacheLocation()) {
            String cacheLocation = getCacheLocation();
            if (!TextUtils.isEmpty(cacheLocation)) {
                putJsonParam(KEY_LOCATION_AREA, cacheLocation);
            }
            String cacheLocationLat = getCacheLocationLat();
            if (!TextUtils.isEmpty(cacheLocationLat)) {
                putJsonParam(KEY_LOCATION_LAT, cacheLocationLat);
            }
            String cacheLocationLng = getCacheLocationLng();
            if (!TextUtils.isEmpty(cacheLocationLng)) {
                putJsonParam(KEY_LOCATION_LNG, cacheLocationLng);
            }
        }
        try {
            putJsonParam("lbsShippingAddress", ShoppingBaseController.getLbsShippingAddress());
        } catch (Exception unused) {
        }
    }

    @Override // com.jingdong.jdsdk.network.toolbox.HttpSetting
    public void setJsonParams(JDJSONObject jDJSONObject) {
        super.setJsonParams(jDJSONObject);
        try {
            if (isUsePublicParam()) {
                putCartPublicParam();
            }
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.d(TAG, error2.toString());
            }
        }
    }

    public static void putCartPublicParam(JDJSONObject jDJSONObject) {
        try {
            if (isUsePublicParam() && jDJSONObject != null) {
                String strValueOf = String.valueOf(CartCommonUtil.getCartBundleVersionCode());
                if (!TextUtils.isEmpty(strValueOf)) {
                    JDJSONObject jDJSONObject2 = new JDJSONObject();
                    jDJSONObject2.put(KEY_ANDROID_CART, (Object) strValueOf);
                    jDJSONObject.put(KEY_MODULE_VERSIONS, (Object) jDJSONObject2);
                }
                if (isUseCacheLocation()) {
                    String cacheLocation = getCacheLocation();
                    if (!TextUtils.isEmpty(cacheLocation)) {
                        jDJSONObject.put(KEY_LOCATION_AREA, (Object) cacheLocation);
                    }
                    String cacheLocationLat = getCacheLocationLat();
                    if (!TextUtils.isEmpty(cacheLocationLat)) {
                        jDJSONObject.put(KEY_LOCATION_LAT, (Object) cacheLocationLat);
                    }
                    String cacheLocationLng = getCacheLocationLng();
                    if (!TextUtils.isEmpty(cacheLocationLng)) {
                        jDJSONObject.put(KEY_LOCATION_LNG, (Object) cacheLocationLng);
                    }
                }
                try {
                    if (ShoppingBaseController.getLbsShippingAddress() != null) {
                        jDJSONObject.put("lbsShippingAddress", JDJSON.parseObject(ShoppingBaseController.getLbsShippingAddress().toString()));
                    }
                } catch (Exception unused) {
                }
            }
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.d(TAG, error2.toString());
            }
        }
    }

    @Override // com.jingdong.jdsdk.network.toolbox.HttpSetting
    public void setJsonParams(JSONObject json2) {
        super.setJsonParams(json2);
        try {
            if (isUsePublicParam()) {
                putCartPublicParam();
            }
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.d(TAG, error2.toString());
            }
        }
    }

    public static void putCartPublicParam(JSONObject json2) {
        try {
            if (isUsePublicParam() && json2 != null) {
                String strValueOf = String.valueOf(CartCommonUtil.getCartBundleVersionCode());
                if (!TextUtils.isEmpty(strValueOf)) {
                    JSONObject json22 = new JSONObject();
                    json22.put(KEY_ANDROID_CART, strValueOf);
                    json2.put(KEY_MODULE_VERSIONS, json22);
                }
                if (isUseCacheLocation()) {
                    String cacheLocation = getCacheLocation();
                    if (!TextUtils.isEmpty(cacheLocation)) {
                        json2.put(KEY_LOCATION_AREA, cacheLocation);
                    }
                    String cacheLocationLat = getCacheLocationLat();
                    if (!TextUtils.isEmpty(cacheLocationLat)) {
                        json2.put(KEY_LOCATION_LAT, cacheLocationLat);
                    }
                    String cacheLocationLng = getCacheLocationLng();
                    if (!TextUtils.isEmpty(cacheLocationLng)) {
                        json2.put(KEY_LOCATION_LNG, cacheLocationLng);
                    }
                }
                try {
                    json2.put("lbsShippingAddress", ShoppingBaseController.getLbsShippingAddress());
                } catch (Exception unused) {
                }
            }
        } catch (Throwable error2) {
            if (OKLog.D) {
                OKLog.d(TAG, error2.toString());
            }
        }
    }
}
