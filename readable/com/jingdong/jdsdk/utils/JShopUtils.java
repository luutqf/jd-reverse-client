package com.jingdong.jdsdk.utils;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.jd.sdk.language.MultiLanguageManager;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.BaseActivity;
import com.jingdong.common.utils.CommonBase;
import com.jingdong.jdsdk.constant.JshopConst;
import com.jingdong.jdsdk.mta.JDMtaUtils;
import com.jingdong.sdk.oklog.OKLog;
import com.taro.core.react.uimanager.ViewProps;
import java.util.Locale;

/**
 * 逆向注释：`com/jingdong/jdsdk/utils/JShopUtils.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`mUnFollowShopId`、`mUnFollowVenderId`。
 *
 * <h3>成员方法（12 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getJShopGlobalListFragment</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getJShopListFragment</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getJShopUtilsInstance</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>isInEnglish</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onJShopFragmentStateChanged</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>sendJShopListPV</code></td><td>3</td></tr>
 * <tr><td>7</td><td>public</td><td><code>startJShopFragmentRequest</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getScrollListener</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>setScrollListener</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getJShopGlobalListFragment</code></td><td>2</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getJShopListFragment</code></td><td>2</td></tr>
 * <tr><td>12</td><td>public</td><td><code>sendJShopListPV</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JShopUtils {
    private static final String JSHOP_LANGUAGE_EN = "en";
    private static final String TAG = "JShopUtils";
    private static JShopUtils shopUtils;
    private CryptoUtils mScrollListener;
    public String mUnFollowShopId;
    public String mUnFollowVenderId;

    public interface AesCipher {
        void AesCipher(boolean flag);
    }

    public interface CryptoUtils {
    }

    public interface CollectionUtils {
        void AesCipher();
    }

    public static Fragment getJShopGlobalListFragment(BaseActivity baseActivity) {
        return getJShopGlobalListFragment(baseActivity, null);
    }

    @Nullable
    public static Fragment getJShopListFragment(BaseActivity baseActivity) {
        return getJShopListFragment(baseActivity, null);
    }

    public static JShopUtils getJShopUtilsInstance() {
        if (shopUtils == null) {
            shopUtils = new JShopUtils();
        }
        return shopUtils;
    }

    public static boolean isInEnglish(Context context) {
        String config = JDMobileConfig.getInstance().getConfig("JDShop", "jump-in-english", ViewProps.DISABLE, "false");
        Locale appLocale = MultiLanguageManager.getInstance().getAppLocale(context);
        return appLocale != null && appLocale.getLanguage().equals("en") && "false".equals(config);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void onJShopFragmentStateChanged(Fragment fragment, boolean flag) {
        if (fragment instanceof AesCipher) {
            ((AesCipher) fragment).a(flag);
        }
    }

    @Deprecated
    public static void sendJShopListPV(BaseActivity baseActivity, String text2, String text22) {
        sendJShopListPV(baseActivity, text2, text22, "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void startJShopFragmentRequest(Fragment fragment) {
        if (fragment instanceof CollectionUtils) {
            ((CollectionUtils) fragment).a();
        }
    }

    public CryptoUtils getScrollListener() {
        return null;
    }

    public void setScrollListener(CryptoUtils bVar) {
    }

    public static Fragment getJShopGlobalListFragment(BaseActivity baseActivity, Bundle bundle) {
        try {
            return Fragment.instantiate(baseActivity, JshopConst.JSHOP_GLOBAL_SEARCH_LIST_FRGAMENT, bundle);
        } catch (Fragment.InstantiationException error11) {
            OKLog.e(TAG, error11);
            return null;
        }
    }

    @Nullable
    public static Fragment getJShopListFragment(BaseActivity baseActivity, Bundle bundle) {
        return null;
    }

    public static void sendJShopListPV(BaseActivity baseActivity, String text2, String text22, String text3) {
        boolean zIsEmpty = TextUtils.isEmpty(text2);
        String text4 = TNConstants.NULL_VALUE;
        if (zIsEmpty) {
            text2 = TNConstants.NULL_VALUE;
        }
        String stringFromPreference = CommonBase.getStringFromPreference("searchDeviceId", "");
        if (!TextUtils.isEmpty(stringFromPreference)) {
            text4 = stringFromPreference;
        }
        JDMtaUtils.sendPagePv(baseActivity, JshopConst.JSHOP_SEARCH_LIST_FRGAMENT, text2 + "_1_" + text4 + "_" + text3, "SearchShop_ResultMain", "");
    }
}
