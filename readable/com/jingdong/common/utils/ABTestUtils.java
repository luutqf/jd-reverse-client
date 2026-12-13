package com.jingdong.common.utils;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.jd.lib.un.utils.UnAndroidUtils;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.utils.base.LargeScreenOrientationUtils;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.config.Configuration;
import com.jingdong.jdsdk.config.HostConfig;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.sdk.oklog.OKLog;
import com.taro.core.react.uimanager.ViewProps;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * 逆向注释：`com/jingdong/common/utils/ABTestUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`KEY_BASE_ARCH_CONFIG_NAMESPACE`、`KEY_COMMON_ENABLE`、`KEY_CONFIG_ACTIVITY_CONTROL`、`KEY_CONFIG_CRASH_RECOVER_STACK_ENABLE`、`KEY_CONFIG_CRASH_SETTINGS`、`KEY_CONFIG_ENCRYPT_ENABLE`、`KEY_CONFIG_FUNCTIONID_LIST`、`KEY_CONFIG_GLOBAL_ENCRYPT_FLAG`、`KEY_CONFIG_LOTTIE_SWITCHER`、`KEY_CONFIG_LOTTIE_SWITCHER_ENABLE`、`KEY_CONFIG_PATRONS`、`KEY_CONFIG_PLAINTEXT_LIST`。
 *
 * <h3>成员方法（28 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>backForeWatcherSupportMultiProcess</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>canRegisterDevice</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getColoredHeader</code></td><td>0</td></tr>
 * <tr><td>4</td><td>private</td><td><code>getDefaultOptCDNFeatureFlag</code></td><td>0</td></tr>
 * <tr><td>5</td><td>private</td><td><code>getDefaultOptCombineSettingFlag</code></td><td>0</td></tr>
 * <tr><td>6</td><td>private</td><td><code>getDefaultProductDetailID</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getResourcesLockType</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>initABData</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>is800UIStyle</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>is900UIStyle</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>isCouponMergeB</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>isLottieEnable</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>isOptCDNFeatureEnabled</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>isOptCombineSettingEnabled</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>isProductAuraPlugin</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>isProductDetailAType</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>setBFSupportMultiProc</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>setColoredHeader</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>setUseMainTest</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>shouldUseDialogAware</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>useFoldableOrTabletCompat</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>useLargeScreenCompat</code></td><td>0</td></tr>
 * <tr><td>23</td><td>public</td><td><code>useLargeScreenCompatUnderScreenRotate</code></td><td>0</td></tr>
 * <tr><td>24</td><td>public</td><td><code>useMainTest</code></td><td>0</td></tr>
 * <tr><td>25</td><td>public</td><td><code>usePlatRouterJump</code></td><td>0</td></tr>
 * <tr><td>26</td><td>public</td><td><code>useStartUpAppCheck</code></td><td>0</td></tr>
 * <tr><td>27</td><td>public</td><td><code>useStatusBarTint</code></td><td>0</td></tr>
 * <tr><td>28</td><td>public</td><td><code>useUniActivityAnim</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ABTestUtils {
    private static final String A_HOSTORY_ID = "wareHistory";
    private static final String A_PRDUCT_DETAIL_ID = "productDetail";
    private static final String A_PRDUCT_DETAIL_ID_NEW = "1";
    private static final String B_PRDUCT_DETAIL_ID = "productDetailBTest";
    private static final String B_PRDUCT_DETAIL_ID_NEW = "0";
    private static final String KEY_AB_SHAKE_ID = "shakeAbTest";
    private static final String KEY_AURA_PRODUCT = "productAura";
    private static final String KEY_BACK_FOREGROUND_WATCHER = "backForegroundWatcher";
    public static final String KEY_BASE_ARCH_CONFIG_NAMESPACE = "abTest";
    private static final String KEY_B_F_SUPPORT_MULIT_PROCESAS = "supportMultiProcess";
    public static final String KEY_COMMON_ENABLE = "enable";
    public static final String KEY_CONFIG_ACTIVITY_CONTROL = "activityNumControl";
    public static final String KEY_CONFIG_CRASH_RECOVER_STACK_ENABLE = "crashRecoverStack";
    public static final String KEY_CONFIG_CRASH_SETTINGS = "crashSettings";
    public static final String KEY_CONFIG_ENCRYPT_ENABLE = "encrypt_enable";
    public static final String KEY_CONFIG_FUNCTIONID_LIST = "functionid_list";
    public static final String KEY_CONFIG_GLOBAL_ENCRYPT_FLAG = "global_encrypt_flag";
    public static final String KEY_CONFIG_LOTTIE_SWITCHER = "lottieSwitcher";
    public static final String KEY_CONFIG_LOTTIE_SWITCHER_ENABLE = "isLottieEnable";
    public static final String KEY_CONFIG_PATRONS = "patronsConfig";
    public static final String KEY_CONFIG_PLAINTEXT_LIST = "plaintext_list";
    public static final String KEY_CONFIG_PROFILE = "profile";
    public static final String KEY_CONFIG_UUID_DECODE = "uuidEncode";
    public static final String KEY_CONFIG_UUID_ENCRYPT = "uuidEncrypt";
    private static final String KEY_COUPON_MERGE = "couponMerge";
    private static final String KEY_FOLDABLE_COMPAT = "foldableCompat";
    private static final String KEY_JDSDK_UTILS = "jdsdkUtils";
    private static final String KEY_LARGE_COMPAT = "largeScreenCompatV2";
    private static final String KEY_OPT_CDN_FEATURE = "optCDNFeatureFlag";
    private static final String KEY_OPT_COMBINE_SETTING = "optCombineSetting";
    public static final String KEY_PARAM_CONTROL_LIST = "controlActivity";
    public static final String KEY_PARAM_ENABLE = "enable";
    public static final String KEY_PARAM_MAX_NUM = "maxStackNum";
    public static final String KEY_PARAM_NOT_CONTROL_LIST = "notStackActivity";
    public static final String KEY_PARAM_PATRONS_ENABLE = "enable";
    public static final String KEY_PARAM_THIRD_START_UP = "thirdStartup";
    private static final String KEY_PLATFORM_ROUTER = "platformRouter";
    private static final String KEY_PRDUCT_DETAIL_ID = "productDetail_3Tab";
    private static final String KEY_PRDUCT_DETAIL_ID_NEW = "skuDetail";
    private static final String KEY_TABLET_COMPAT = "tableCompat";
    private static final String KEY_UNI_ACTIVITY_NUM = "androidActivityAnim";
    private static final String KEY_UN_STATUS_BAR_TINT = "statusBarTint";
    public static final int RES_LOCK_EMPTY = 4;
    public static final int RES_LOCK_EMPTY_EXCLUDE_MULTI_WINDOW = 3;
    public static final int RES_LOCK_ENTIRE = 1;
    public static final int RES_LOCK_PARTITIAL = 2;
    private static final String TAG = "ABTestUtils";
    public static final String VALUE_COMMON_DISABLE = "0";
    public static final String VALUE_COMMON_ENABLE = "1";
    public static final String VALUE_INVALID = "UNKNOW";
    private static final String VAL_AURA_PRODUCT_NATIVE = "native";
    private static final String VAL_AURA_PRODUCT_PLUGIN = "plugin";
    private static final String VAL_OPT_CDN_FEATURE_DISABLE = "disable";
    private static final String VAL_OPT_CDN_FEATURE_ENABLE = "enable";
    private static final String VAL_OPT_COMBINE_SETTING_DISABLE = "disable";
    private static final String VAL_OPT_COMBINE_SETTING_ENABLE = "enable";
    public static volatile boolean abTest800Style = false;
    public static volatile boolean abTest900Style = false;
    private static volatile boolean backForeWatcherSupportMultiProcess = false;
    private static String couponMerge;
    private static String optCDNFeatureFlag;
    private static String optCombineSettingFlag;
    private static String optPluginFlag;
    private static String productType;
    private static String productType_new;
    private static AtomicBoolean bFMultiProcOpStatus = new AtomicBoolean(false);
    private static AtomicBoolean useFoldOrTableCompatOpStatus = new AtomicBoolean(false);
    private static boolean useFoldableOrTabletCompat = false;
    private static AtomicBoolean useLargeScreenCompatStatus = new AtomicBoolean(false);
    private static boolean useLargeScreenCompat = false;
    private static AtomicBoolean mainTestUpgradeStatus = new AtomicBoolean(true);
    private static String SP_KEY_MAIN_TEST_HEADER = "fairy_main_test_header";
    private static String currentColoredHeader = "";
    private static AtomicBoolean useMainTestStatus = new AtomicBoolean(true);
    private static String SP_KEY_MAIN_TEST_STATUS = "host_select_third_item_checkbox";
    private static boolean useMainTest = false;
    private static AtomicBoolean useResOptimizeStatus = new AtomicBoolean(false);
    private static int resLockType = 1;

    public static boolean backForeWatcherSupportMultiProcess() {
        return backForeWatcherSupportMultiProcess;
    }

    public static boolean canRegisterDevice() {
        return true;
    }

    public static String getColoredHeader() {
        if (mainTestUpgradeStatus.compareAndSet(true, false)) {
            currentColoredHeader = HostConfig.getInstance().getSp().getString(SP_KEY_MAIN_TEST_HEADER, "");
        }
        return currentColoredHeader;
    }

    private static final String getDefaultOptCDNFeatureFlag() {
        return CommonBase.getJdSharedPreferences().getString(KEY_OPT_CDN_FEATURE, ViewProps.DISABLE);
    }

    private static final String getDefaultOptCombineSettingFlag() {
        return CommonBase.getJdSharedPreferences().getString(KEY_OPT_COMBINE_SETTING, ViewProps.DISABLE);
    }

    private static final String getDefaultProductDetailID() {
        return CommonBase.getJdSharedPreferences().getString(KEY_PRDUCT_DETAIL_ID, B_PRDUCT_DETAIL_ID);
    }

    public static int getResourcesLockType() {
        if (useResOptimizeStatus.compareAndSet(false, true)) {
            try {
                int index = Integer.parseInt(JDMobileConfig.getInstance().getConfig(KEY_BASE_ARCH_CONFIG_NAMESPACE, "baseResLockOptimize", "lockType", "3"));
                resLockType = index;
                if (index < 1 || index > 4) {
                    resLockType = 1;
                }
            } catch (Throwable unused) {
            }
        }
        return resLockType;
    }

    public static void initABData(HttpGroup httpGroup) {
        if (!CommonBase.getJdSharedPreferences().contains(KEY_PRDUCT_DETAIL_ID)) {
            SharedPreferences.Editor editorEdit = CommonBase.getJdSharedPreferences().edit();
            productType = B_PRDUCT_DETAIL_ID;
            editorEdit.putString(KEY_PRDUCT_DETAIL_ID, B_PRDUCT_DETAIL_ID);
            editorEdit.putString("productCommentABTestType", "B");
            editorEdit.putString("productDetail_cutPrice", "B");
            editorEdit.putString("productDetail_productArrival", "B");
            optCDNFeatureFlag = ViewProps.DISABLE;
            editorEdit.putString(KEY_OPT_CDN_FEATURE, ViewProps.DISABLE);
            optPluginFlag = VAL_AURA_PRODUCT_PLUGIN;
            editorEdit.putString(KEY_AURA_PRODUCT, VAL_AURA_PRODUCT_PLUGIN);
            productType_new = "1";
            editorEdit.putString("skuDetail", "1");
            couponMerge = "B";
            editorEdit.putString(KEY_COUPON_MERGE, "B");
            editorEdit.commit();
        }
        FunctionAccessUtil.updateLastAccess(Configuration.KEY_LAST_ACCESS_ABTEST);
    }

    public static boolean is800UIStyle() {
        return abTest800Style;
    }

    public static boolean is900UIStyle() {
        return abTest900Style;
    }

    public static boolean isCouponMergeB() {
        if (TextUtils.isEmpty(couponMerge)) {
            couponMerge = CommonBase.getJdSharedPreferences().getString(KEY_COUPON_MERGE, "B");
        }
        return "B".equals(couponMerge);
    }

    public static boolean isLottieEnable() {
        return "1".equals(JDMobileConfig.getInstance().getConfig(KEY_BASE_ARCH_CONFIG_NAMESPACE, "lottieSwitcher", KEY_CONFIG_LOTTIE_SWITCHER_ENABLE, "1"));
    }

    public static boolean isOptCDNFeatureEnabled() {
        if (TextUtils.isEmpty(optCDNFeatureFlag)) {
            optCDNFeatureFlag = getDefaultOptCDNFeatureFlag();
        }
        return "enable".equals(optCDNFeatureFlag);
    }

    public static boolean isOptCombineSettingEnabled() {
        if (TextUtils.isEmpty(optCombineSettingFlag)) {
            optCombineSettingFlag = getDefaultOptCombineSettingFlag();
        }
        return "enable".equals(optCombineSettingFlag);
    }

    public static boolean isProductAuraPlugin() {
        if (TextUtils.isEmpty(optPluginFlag)) {
            optPluginFlag = CommonBase.getJdSharedPreferences().getString(KEY_AURA_PRODUCT, "native");
        }
        return VAL_AURA_PRODUCT_PLUGIN.equals(optPluginFlag);
    }

    public static boolean isProductDetailAType() {
        if (TextUtils.isEmpty(productType)) {
            productType = getDefaultProductDetailID();
        }
        return "productDetail".equals(productType);
    }

    public static void setBFSupportMultiProc() {
        boolean flag = false;
        if (bFMultiProcOpStatus.compareAndSet(false, true)) {
            backForeWatcherSupportMultiProcess = "1".equals(JDMobileConfig.getInstance().getConfig(KEY_BASE_ARCH_CONFIG_NAMESPACE, KEY_BACK_FOREGROUND_WATCHER, KEY_B_F_SUPPORT_MULIT_PROCESAS, "1"));
            if (backForeWatcherSupportMultiProcess) {
                if (!ProcessUtil.isSafeModeProcess() && !ProcessUtil.isCrashReportProcess()) {
                    flag = true;
                }
                backForeWatcherSupportMultiProcess = flag;
            }
        }
    }

    public static void setColoredHeader(String text2) {
        HostConfig.getInstance().getSp().edit().putString(SP_KEY_MAIN_TEST_HEADER, text2).commit();
        mainTestUpgradeStatus.set(true);
    }

    public static void setUseMainTest(boolean flag) {
        HostConfig.getInstance().getSp().edit().putBoolean(SP_KEY_MAIN_TEST_STATUS, flag).commit();
        useMainTestStatus.set(true);
    }

    public static boolean shouldUseDialogAware(String text2) {
        if (!TextUtils.equals("1", JDMobileConfig.getInstance().getConfig(CmsHotSkuHelper.JDMOBILECONFIG_NAMESPACE, "settlementLib", "foldCheck", "0"))) {
            return false;
        }
        if (OKLog.D) {
            OKLog.d(TAG, "settlementLib foldCheck::true");
        }
        return useFoldableOrTabletCompat();
    }

    public static boolean useFoldableOrTabletCompat() {
        if (useFoldOrTableCompatOpStatus.compareAndSet(false, true)) {
            boolean zIsFoldScreen = UnAndroidUtils.isFoldScreen();
            boolean zIsSupportLargeScreen = UnAndroidUtils.isSupportLargeScreen(JdSdk.getInstance().getApplicationContext());
            boolean zEquals = TextUtils.equals("1", JDMobileConfig.getInstance().getConfig(KEY_BASE_ARCH_CONFIG_NAMESPACE, KEY_JDSDK_UTILS, KEY_FOLDABLE_COMPAT, "1"));
            boolean zEquals2 = TextUtils.equals("1", JDMobileConfig.getInstance().getConfig(KEY_BASE_ARCH_CONFIG_NAMESPACE, KEY_JDSDK_UTILS, KEY_TABLET_COMPAT, "1"));
            if (zIsFoldScreen) {
                useFoldableOrTabletCompat = zEquals;
            } else if (zIsSupportLargeScreen) {
                useFoldableOrTabletCompat = zEquals2;
            }
        }
        if (OKLog.D) {
            OKLog.d(TAG, "useFoldableOrTabletCompat::" + useFoldableOrTabletCompat);
        }
        return useFoldableOrTabletCompat;
    }

    public static boolean useLargeScreenCompat() {
        if (useLargeScreenCompatStatus.compareAndSet(false, true)) {
            boolean flag = UnAndroidUtils.getDeviceType() == 1;
            boolean zEquals = TextUtils.equals("1", JDMobileConfig.getInstance().getConfig(KEY_BASE_ARCH_CONFIG_NAMESPACE, KEY_LARGE_COMPAT, "enable", flag ? "0" : "1"));
            useLargeScreenCompat = zEquals;
            if (zEquals && flag) {
                useLargeScreenCompat = TextUtils.equals("1", JDMobileConfig.getInstance().getConfig(KEY_BASE_ARCH_CONFIG_NAMESPACE, KEY_LARGE_COMPAT, "enablePhone", "0"));
            }
        }
        return useLargeScreenCompat;
    }

    public static boolean useLargeScreenCompatUnderScreenRotate() {
        return useLargeScreenCompat() && LargeScreenOrientationUtils.useLargeScreenRotate(JdSdk.getInstance().getApplicationContext());
    }

    public static boolean useMainTest() {
        if (useMainTestStatus.compareAndSet(true, false)) {
            useMainTest = HostConfig.getInstance().getSp().getBoolean(SP_KEY_MAIN_TEST_STATUS, false);
        }
        return useMainTest;
    }

    public static boolean usePlatRouterJump() {
        return true;
    }

    public static boolean useStartUpAppCheck() {
        return true;
    }

    public static boolean useStatusBarTint() {
        return "1".equals(JDMobileConfig.getInstance().getConfig(KEY_BASE_ARCH_CONFIG_NAMESPACE, "statusBarTint", "enable", "1"));
    }

    public static boolean useUniActivityAnim() {
        return "1".equals(JDMobileConfig.getInstance().getConfig(KEY_BASE_ARCH_CONFIG_NAMESPACE, "androidActivityAnim", "enable", "1"));
    }
}
