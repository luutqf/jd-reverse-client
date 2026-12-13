package com.jingdong.common.utils;

import android.app.Activity;
import android.text.TextUtils;
import com.jd.lib.un.utils.UnAndroidUtils;
import com.jd.sdk.language.Language;
import com.jd.sdk.language.MultiLanguageManager;
import com.jingdong.app.mall.bundle.jdattract.widget.model.JdAttractPushTemplateModel;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.app.mall.bundle.taromodule.TaroInitializer;
import com.jingdong.common.BaseFrameUtil;
import com.jingdong.common.accessibility.CheckAccessibilityService;
import com.jingdong.common.jdreactFramework.JDReactConstant;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.pdj.libcore.utils.HourlyGoAddressHelper;
import com.jingdong.sdk.baseinfo.BaseInfoForThird;
import com.jingdong.sdk.bmode.util.JDBModeUtils;
import com.jingdong.sdk.utils.DPIUtil;
import com.wangyin.payment.jdpaysdk.cardcenter.tn.CardCenterTNConstants;
import org.json.JSONArray;

/**
 * 逆向注释：`com/jingdong/common/utils/CartTaroSwitch.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`OPEN_FORCE_DEBUG_TAG`。
 *
 * <h3>成员方法（41 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>fetchBundleTimeout</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getCartBenefitQueryRequestLimit</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getCartTaroLoadTimeoutMillis</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getPreFetchPageCodes</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getTaroFatalRetryCount</code></td><td>0</td></tr>
 * <tr><td>6</td><td>private</td><td><code>initTaro</code></td><td>0</td></tr>
 * <tr><td>7</td><td>private</td><td><code>isAccessibilityOpen</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>isCartBenefitQueryRequestOpen</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>isCartClearOpen</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>isCartNativeFirstPrefetchOpen</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>isCartNativePrefetchOpen</code></td><td>0</td></tr>
 * <tr><td>12</td><td>private</td><td><code>isCartNativePrefetchSwitchOpen</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>isCartNativeSecondPrefetchOpen</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>isCartSplitOrderOpen</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>isCartTaroLoadTimeoutOpen</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>isCartTaroOpen</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>isCartWorkerBottomOpen</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>isCartWorkerLaunchOpen</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>isCartWorkerSecondOpen</code></td><td>0</td></tr>
 * <tr><td>20</td><td>public</td><td><code>isDeviceAccessibilityOpen</code></td><td>0</td></tr>
 * <tr><td>21</td><td>public</td><td><code>isElderMode</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>isForceDebugTaroCart</code></td><td>0</td></tr>
 * <tr><td>23</td><td>private</td><td><code>isLargeScreenDevice</code></td><td>1</td></tr>
 * <tr><td>24</td><td>public</td><td><code>isNativeTaroTopRoundOld</code></td><td>0</td></tr>
 * <tr><td>25</td><td>public</td><td><code>isNativeTaroTopRoundOpen</code></td><td>0</td></tr>
 * <tr><td>26</td><td>public</td><td><code>isPadDevice</code></td><td>0</td></tr>
 * <tr><td>27</td><td>public</td><td><code>isPreFetchBundleOpen</code></td><td>0</td></tr>
 * <tr><td>28</td><td>public</td><td><code>isPreHeatTaro</code></td><td>0</td></tr>
 * <tr><td>29</td><td>public</td><td><code>isPreHeatTaroNext</code></td><td>0</td></tr>
 * <tr><td>30</td><td>public</td><td><code>isPreloadLifecycleOpen</code></td><td>0</td></tr>
 * <tr><td>31</td><td>public</td><td><code>isPrepareTaroStartData</code></td><td>0</td></tr>
 * <tr><td>32</td><td>public</td><td><code>isTaroCartWebWidgetRoundOpen</code></td><td>0</td></tr>
 * <tr><td>33</td><td>private</td><td><code>isTaroOpen</code></td><td>0</td></tr>
 * <tr><td>34</td><td>public</td><td><code>isTaroRecreateEnable</code></td><td>0</td></tr>
 * <tr><td>35</td><td>public</td><td><code>isTaroWebViewDialogBottomRoundClipOpen</code></td><td>0</td></tr>
 * <tr><td>36</td><td>public</td><td><code>isTaroWebViewDialogTopRoundOpen</code></td><td>0</td></tr>
 * <tr><td>37</td><td>public</td><td><code>openInPad</code></td><td>1</td></tr>
 * <tr><td>38</td><td>private</td><td><code>passAccessibilityCheck</code></td><td>0</td></tr>
 * <tr><td>39</td><td>private</td><td><code>passElderModeCheck</code></td><td>0</td></tr>
 * <tr><td>40</td><td>private</td><td><code>passEnglishModeCheck</code></td><td>0</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 1 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class CartTaroSwitch {
    private static final String CART_BENEFIT_QUERY_CONFIG = "cartBenefitQuerySwitch";
    private static final String CART_BENEFIT_QUERY_REQUEST_LIMIT = "requestLimit";
    private static final String CART_NATIVE_FIRST_SWITCH = "firstSwitch";
    private static final String CART_NATIVE_PREFETCH_CONFIG = "cartNativePrefetch";
    private static final String CART_NATIVE_PREFETCH_ENABLE = "enable";
    private static final String CART_NATIVE_SECOND_SWITCH = "secondSwitch";
    private static final String CART_TARO_LOAD_TIMEOUT_CONFIG = "cartTaroLoadTimeout";
    private static final String CART_TARO_LOAD_TIMEOUT_MILLIS = "timeoutMillis";
    private static final String CART_TARO_LOAD_TIMEOUT_OPEN = "isOpen";
    private static final int DEFAULT_CART_BENEFIT_QUERY_REQUEST_LIMIT = 2;
    private static final long DEFAULT_CART_TARO_LOAD_TIMEOUT_MILLIS = 3000;
    public static String OPEN_FORCE_DEBUG_TAG = "ForceDebugTaroCart";
    private static Boolean globalCartBundleSwitch;

    public static int fetchBundleTimeout() {
        try {
            return Integer.parseInt(JDMobileConfig.getInstance().getConfig("jdCart", "fetchBundleTimeout", "value", HourlyGoAddressHelper.CODE_NO_STORE_CACHE));
        } catch (Throwable unused) {
            return 500;
        }
    }

    public static int getCartBenefitQueryRequestLimit() {
        try {
            return Math.max(0, Integer.parseInt(JDMobileConfig.getInstance().getConfig("jdCart", CART_BENEFIT_QUERY_CONFIG, CART_BENEFIT_QUERY_REQUEST_LIMIT, String.valueOf(2))));
        } catch (Throwable unused) {
            return 2;
        }
    }

    public static long getCartTaroLoadTimeoutMillis() {
        try {
            long value = Long.parseLong(JDMobileConfig.getInstance().getConfig("jdCart", CART_TARO_LOAD_TIMEOUT_CONFIG, CART_TARO_LOAD_TIMEOUT_MILLIS, String.valueOf(3000L)));
            if (value > 0) {
                return value;
            }
            return 3000L;
        } catch (Throwable unused) {
            return 3000L;
        }
    }

    public static String[] getPreFetchPageCodes() {
        return JDMobileConfig.getInstance().getConfig("jdCart", "preFetchPageCodes", "value", "JDHMCartHar_cart#JDHMCartHar_cartSecondModal#JDHMCartHar_cartSearch#JDHMCartHar_cartShare#JDHMCartHar_cartOrderSplit#JDHMCartHar_cartClear").split("#");
    }

    public static int getTaroFatalRetryCount() {
        try {
            return Math.max(0, Integer.parseInt(JDMobileConfig.getInstance().getConfig("jdCart", "cartTaro", "fatalRetryCount", "1")));
        } catch (Throwable unused) {
            return 1;
        }
    }

    private static void initTaro() {
        try {
            TaroInitializer.forceInit(JdSdk.getInstance().getApplication());
        } catch (Throwable unused) {
        }
    }

    private static boolean isAccessibilityOpen() {
        return TextUtils.equals(JDMobileConfig.getInstance().getConfig("jdCart", "accessibilitySwitch", "value", "0"), "1");
    }

    public static boolean isCartBenefitQueryRequestOpen() {
        return TextUtils.equals(JDMobileConfig.getInstance().getConfig("jdCart", CART_BENEFIT_QUERY_CONFIG, "value", "1"), "1");
    }

    public static boolean isCartClearOpen() {
        if (TextUtils.equals(JDMobileConfig.getInstance().getConfig("jdCart", "clearFilledCartDegrade", "value", "1"), "1")) {
            return false;
        }
        return (TextUtils.equals(JDMobileConfig.getInstance().getConfig("jdCart", "clearCartTaroSwitch", "value", "1"), "1") && isTaroOpen()) || openInPad(CardCenterTNConstants.Bridge.CLEAR_ELEMENT);
    }

    public static boolean isCartNativeFirstPrefetchOpen() {
        return isCartNativePrefetchOpen() && isCartNativePrefetchSwitchOpen(CART_NATIVE_FIRST_SWITCH);
    }

    public static boolean isCartNativePrefetchOpen() {
        return isCartTaroOpen() && isCartNativePrefetchSwitchOpen("enable");
    }

    private static boolean isCartNativePrefetchSwitchOpen(String text2) {
        return TextUtils.equals(JDMobileConfig.getInstance().getConfig("jdCart", CART_NATIVE_PREFETCH_CONFIG, text2, "0"), "1");
    }

    public static boolean isCartNativeSecondPrefetchOpen() {
        return isCartNativePrefetchOpen() && isCartNativePrefetchSwitchOpen(CART_NATIVE_SECOND_SWITCH);
    }

    public static boolean isCartSplitOrderOpen() {
        if (TextUtils.equals(JDMobileConfig.getInstance().getConfig("jdCart", "cartOrderSplitDegrade", "value", "0"), "1")) {
            return false;
        }
        return (TextUtils.equals(JDMobileConfig.getInstance().getConfig("jdCart", "orderSplitTaroSwitch", "value", "0"), "1") && isTaroOpen()) || openInPad(JDReactConstant.BUFF_DIR_SPLIT);
    }

    public static boolean isCartTaroLoadTimeoutOpen() {
        return TextUtils.equals(JDMobileConfig.getInstance().getConfig("jdCart", CART_TARO_LOAD_TIMEOUT_CONFIG, CART_TARO_LOAD_TIMEOUT_OPEN, "1"), "1");
    }

    public static boolean isCartTaroOpen() {
        Boolean boolValueOf;
        Boolean bool = globalCartBundleSwitch;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean flag = false;
        if (TextUtils.equals(JDMobileConfig.getInstance().getConfig("jdCart", "cartTaroDegrade", "value", "0"), "1")) {
            boolValueOf = Boolean.FALSE;
        } else {
            flag = (TextUtils.equals(JDMobileConfig.getInstance().getConfig("jdCart", "cartTaroSwitch", "value", "0"), "1") && isTaroOpen()) || openInPad("cart");
            boolValueOf = Boolean.valueOf(flag);
        }
        globalCartBundleSwitch = boolValueOf;
        return flag;
    }

    @Deprecated
    public static boolean isCartWorkerBottomOpen() {
        return isCartNativeFirstPrefetchOpen();
    }

    @Deprecated
    public static boolean isCartWorkerLaunchOpen() {
        return false;
    }

    @Deprecated
    public static boolean isCartWorkerSecondOpen() {
        return isCartNativeSecondPrefetchOpen();
    }

    public static boolean isDeviceAccessibilityOpen() {
        return CheckAccessibilityService.isEnableAccessibilityService(JdSdk.getInstance().getApplication());
    }

    public static boolean isElderMode() {
        return TextUtils.equals("1", JDBModeUtils.getCurrentMode());
    }

    public static boolean isForceDebugTaroCart() {
        return TextUtils.equals(JDMobileConfig.getInstance().getConfig("jdCart", "forceDebugTaroCart", CART_TARO_LOAD_TIMEOUT_OPEN, "0"), "1");
    }

    private static boolean isLargeScreenDevice(Activity activity) {
        return DPIUtil.getWindowSizeByWidth(activity) >= 1 && ABTestUtils.useLargeScreenCompat();
    }

    public static boolean isNativeTaroTopRoundOld() {
        return TextUtils.equals(JDMobileConfig.getInstance().getConfig("jdCart", "isNativeTaroTopRoundOld", "isOld", "1"), "1");
    }

    public static boolean isNativeTaroTopRoundOpen() {
        return TextUtils.equals(JDMobileConfig.getInstance().getConfig("jdCart", "isNativeTaroTopRoundOpen", CART_TARO_LOAD_TIMEOUT_OPEN, "0"), "1");
    }

    public static boolean isPadDevice() {
        try {
            Activity thisActivity = BaseFrameUtil.getInstance().getCurrentMyActivity().getThisActivity();
            if (thisActivity != null) {
                return isLargeScreenDevice(thisActivity) || UnAndroidUtils.isInSplitMode(thisActivity);
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean isPreFetchBundleOpen() {
        return TextUtils.equals(JDMobileConfig.getInstance().getConfig("jdCart", "bundleLoadDegrade", "value", "0"), "0");
    }

    public static boolean isPreHeatTaro() {
        return TextUtils.equals(JDMobileConfig.getInstance().getConfig("jdCart", "preHeatTaro", "value", ""), "1");
    }

    public static boolean isPreHeatTaroNext() {
        return TextUtils.equals(JDMobileConfig.getInstance().getConfig("jdCart", "preHeatTaroNext", "value", "1"), "1");
    }

    public static boolean isPreloadLifecycleOpen() {
        return "1".equals(JDMobileConfig.getInstance().getConfig("jdCart", "cartPreloadLifecycleSwitch", "value", "1"));
    }

    public static boolean isPrepareTaroStartData() {
        return TextUtils.equals(JDMobileConfig.getInstance().getConfig("jdCart", "prepareTaroStartData", "value", "1"), "1");
    }

    public static boolean isTaroCartWebWidgetRoundOpen() {
        try {
            if (!TextUtils.equals(JDMobileConfig.getInstance().getConfig("jdCart", "taroCartWebWidget", "enable", "1"), "1")) {
                return false;
            }
            String config = JDMobileConfig.getInstance().getConfig("jdCart", "taroCartWebWidget", "blackList", "");
            if (TextUtils.isEmpty(config)) {
                return true;
            }
            String deviceModel = BaseInfoForThird.getDeviceModel("com/jingdong/common/utils/CartTaroSwitch.isTaroCartWebWidgetRoundOpen");
            if (TextUtils.isEmpty(deviceModel)) {
                return true;
            }
            JSONArray jsonArray = new JSONArray(config);
            for (int index = 0; index < jsonArray.length(); index++) {
                if (TextUtils.equals(deviceModel, jsonArray.optString(index))) {
                    return false;
                }
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    private static boolean isTaroOpen() {
        boolean flag = TaroInitializer.isEnable() && passAccessibilityCheck() && passElderModeCheck() && passEnglishModeCheck();
        if (flag) {
            initTaro();
        }
        return flag;
    }

    public static boolean isTaroRecreateEnable() {
        return TextUtils.equals(JDMobileConfig.getInstance().getConfig("jdCart", "cartTaro", "reCreate", "1"), "1");
    }

    public static boolean isTaroWebViewDialogBottomRoundClipOpen() {
        return TextUtils.equals(JDMobileConfig.getInstance().getConfig("jdCart", "isTaroWebViewDialogBottomRoundClip", CART_TARO_LOAD_TIMEOUT_OPEN, "1"), "1");
    }

    public static boolean isTaroWebViewDialogTopRoundOpen() {
        return TextUtils.equals(JDMobileConfig.getInstance().getConfig("jdCart", "isTaroWebViewDialogTopRoundOpen", CART_TARO_LOAD_TIMEOUT_OPEN, "1"), "1");
    }

    public static boolean openInPad(String text2) {
        if (!TaroInitializer.isEnable()) {
            return false;
        }
        try {
            Activity thisActivity = BaseFrameUtil.getInstance().getCurrentMyActivity().getThisActivity();
            if (thisActivity != null && (isLargeScreenDevice(thisActivity) || UnAndroidUtils.isInSplitMode(thisActivity))) {
                if (TextUtils.equals(text2, JDReactConstant.BUFF_DIR_SPLIT)) {
                    if (TextUtils.equals(JDMobileConfig.getInstance().getConfig("jdCart", "orderSplitPadForceOpen", "value", "0"), "1")) {
                        initTaro();
                        return true;
                    }
                } else if (TextUtils.equals(text2, CardCenterTNConstants.Bridge.CLEAR_ELEMENT)) {
                    if (TextUtils.equals(JDMobileConfig.getInstance().getConfig("jdCart", "clearCartPadForceOpen", "value", "0"), "1")) {
                        initTaro();
                        return true;
                    }
                } else {
                    if (!TextUtils.equals(text2, "cart")) {
                        initTaro();
                        return true;
                    }
                    if (TextUtils.equals(JDMobileConfig.getInstance().getConfig("jdCart", "cartPadForceOpen", "value", "0"), "1")) {
                        initTaro();
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static boolean passAccessibilityCheck() {
        if (isDeviceAccessibilityOpen()) {
            return isAccessibilityOpen();
        }
        return true;
    }

    private static boolean passElderModeCheck() {
        if (isElderMode()) {
            return TextUtils.equals(JDMobileConfig.getInstance().getConfig("jdCart", "elderModeSwitch", "value", "0"), "1");
        }
        return true;
    }

    private static boolean passEnglishModeCheck() {
        if (Language.en_rUS == MultiLanguageManager.getInstance().getCurrentLanguage()) {
            return TextUtils.equals(JDMobileConfig.getInstance().getConfig("jdCart", "englishSwitch", "value", "0"), "1");
        }
        return true;
    }

    public static int preFetchDelayTime() {
        try {
            return Integer.parseInt(JDMobileConfig.getInstance().getConfig("jdCart", "prefetchDelayTime", "value", JdAttractPushTemplateModel.TEMPLATE_TYPE_DEFAULT));
        } catch (Throwable unused) {
            return 10000;
        }
    }
}
