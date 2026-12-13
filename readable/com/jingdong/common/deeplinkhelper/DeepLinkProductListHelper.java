package com.jingdong.common.deeplinkhelper;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.jingdong.common.combineOrders.CombineOrdersUtil;
import com.jingdong.common.entity.SourceEntity;
import com.jingdong.common.navutils.NavCenter;
import com.jingdong.common.navutils.NavUri;
import com.jingdong.common.search.ProductListConstant;
import com.jingdong.common.search.SearchConstants;
import com.jingdong.common.search.entity.SearchInfo;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.sdk.oklog.OKLog;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkProductListHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`EXTRA_NEED_RETURN`、`HASHIDDENAUDIOBUTTON`、`HINTWORDSAMEWITHMAIN`、`HOT_WORD`、`SHOP_LIST_NEED_RETURN`。
 *
 * <h3>成员方法（35 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>from</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>activityId</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>build</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>sourceEntity</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>tip</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>bebalToSearch</code></td><td>6</td></tr>
 * <tr><td>7</td><td>public</td><td><code>categoryToProductListActvity</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>categoryToSearchActvity</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>catelogyToSearch</code></td><td>3</td></tr>
 * <tr><td>10</td><td>private</td><td><code>checkBundle</code></td><td>1</td></tr>
 * <tr><td>11</td><td>private</td><td><code>checkTnParams</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>globelToSearch</code></td><td>4</td></tr>
 * <tr><td>13</td><td>public</td><td><code>homeToSearchActivity</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>isChannelToSearch</code></td><td>2</td></tr>
 * <tr><td>15</td><td>private</td><td><code>isSearchSwitchOpen</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>startCategoryProductList</code></td><td>2</td></tr>
 * <tr><td>17</td><td>public</td><td><code>startChannelProductListActivity</code></td><td>2</td></tr>
 * <tr><td>18</td><td>public</td><td><code>startChannelSearchActivity</code></td><td>2</td></tr>
 * <tr><td>19</td><td>public</td><td><code>startConvergeListActivityForResult</code></td><td>3</td></tr>
 * <tr><td>20</td><td>public</td><td><code>startHourSearchActivity</code></td><td>2</td></tr>
 * <tr><td>21</td><td>public</td><td><code>startMultiSellerActivity</code></td><td>2</td></tr>
 * <tr><td>22</td><td>public</td><td><code>startOneboxListActivity</code></td><td>2</td></tr>
 * <tr><td>23</td><td>public</td><td><code>startProductListActivity</code></td><td>2</td></tr>
 * <tr><td>24</td><td>public</td><td><code>startProductListActivityForResult</code></td><td>3</td></tr>
 * <tr><td>25</td><td>public</td><td><code>startProductListConvergeActivity</code></td><td>2</td></tr>
 * <tr><td>26</td><td>public</td><td><code>startPurchaseListActivity</code></td><td>2</td></tr>
 * <tr><td>27</td><td>public</td><td><code>startSearchActivity</code></td><td>2</td></tr>
 * <tr><td>28</td><td>public</td><td><code>startSearchActivityForResult</code></td><td>3</td></tr>
 * <tr><td>29</td><td>public</td><td><code>startSearchScanResultPageActivity</code></td><td>2</td></tr>
 * <tr><td>30</td><td>public</td><td><code>startTnPage</code></td><td>2</td></tr>
 * <tr><td>31</td><td>private</td><td><code>stringIsEmpty</code></td><td>1</td></tr>
 * <tr><td>32</td><td>private</td><td><code>startChannelSearchActivity</code></td><td>3</td></tr>
 * <tr><td>33</td><td>private</td><td><code>startHourSearchActivity</code></td><td>3</td></tr>
 * <tr><td>34</td><td>private</td><td><code>startProductListActivity</code></td><td>3</td></tr>
 * <tr><td>35</td><td>private</td><td><code>startSearchActivity</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkProductListHelper {
    public static final String EXTRA_NEED_RETURN = "IsNeedReturn";
    public static final String HASHIDDENAUDIOBUTTON = "hiddenAudioButton";
    public static final String HINTWORDSAMEWITHMAIN = "hintword_samewith_main";
    public static final String HOT_WORD = "hotword";
    public static final String SHOP_LIST_NEED_RETURN = "ShopListIsNeedReturn";
    private static final String TAG = "DeepLinkProductListHelper";

    public static class BundleBuilder {
        Bundle mBundle;

        private BundleBuilder(String text2) {
            Bundle bundle = new Bundle();
            this.mBundle = bundle;
            bundle.putString(ProductListConstant.INLET, text2);
        }

        public static BundleBuilder from(String text2) {
            return new BundleBuilder(text2);
        }

        public BundleBuilder activityId(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString("activityId", text2);
            }
            return this;
        }

        public Bundle build() {
            return this.mBundle;
        }

        public BundleBuilder sourceEntity(SourceEntity sourceEntity) {
            if (sourceEntity != null) {
                this.mBundle.putSerializable("source", sourceEntity);
            }
            return this;
        }

        public BundleBuilder tip(String text2, String text22) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString("tipFirst", text2);
            }
            if (!TextUtils.isEmpty(text22)) {
                this.mBundle.putString("tipSecond", text22);
            }
            return this;
        }
    }

    public static void bebalToSearch(Context context, boolean flag, String text2, String text22, SearchInfo searchInfo, boolean flag12) {
        boolean flag13;
        if (context == null) {
            return;
        }
        if (!isSearchSwitchOpen()) {
            if (OKLog.D) {
                OKLog.d(TAG, "bundle-search switch is close ");
                return;
            }
            return;
        }
        if (OKLog.D) {
            OKLog.d(TAG, "bundle-search switch is open ");
        }
        Bundle bundle = new Bundle();
        if (flag) {
            flag13 = true;
        } else {
            if (text2 == null) {
                text2 = "";
            }
            bundle.putString("hintword", text2);
            if (text22 == null) {
                text22 = "";
            }
            bundle.putString("realword", text22);
            flag13 = false;
        }
        bundle.putBoolean(HINTWORDSAMEWITHMAIN, flag13);
        if (searchInfo != null) {
            bundle.putSerializable("searchinfo", searchInfo);
        }
        bundle.putString(SearchConstants.PREPATH, SearchConstants.PATH_IS_FROM_CHANNEL);
        bundle.putBoolean(HASHIDDENAUDIOBUTTON, flag12);
        DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_SEARCH_ACTIVITY, bundle);
    }

    public static void categoryToProductListActvity(Context context, Bundle bundle) {
        startProductListActivity(context, bundle, SearchConstants.PATH_IS_FROM_CATEGORY);
    }

    public static void categoryToSearchActvity(Context context, Bundle bundle) {
        startSearchActivity(context, bundle, SearchConstants.PATH_IS_FROM_CATEGORY);
    }

    @Deprecated
    public static void catelogyToSearch(Context context, String text2, String text22) {
        if (context == null) {
            return;
        }
        if (!isSearchSwitchOpen()) {
            if (OKLog.D) {
                OKLog.d(TAG, "bundle-search switch is close ");
                return;
            }
            return;
        }
        if (OKLog.D) {
            OKLog.d(TAG, "bundle-search switch is open ");
        }
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(text2) && !TextUtils.isEmpty(text22)) {
            bundle.putString(text2, text22);
        }
        bundle.putString(SearchConstants.PREPATH, SearchConstants.PATH_IS_FROM_CATEGORY);
        bundle.putBoolean(SearchConstants.PATH_IS_FROM_HOME, true);
        bundle.putBoolean("isNoAnimation", true);
        DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_SEARCH_ACTIVITY, bundle);
    }

    private static Bundle checkBundle(Bundle bundle) {
        return bundle == null ? new Bundle() : bundle;
    }

    private static boolean checkTnParams(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        return !stringIsEmpty(bundle.getString("bundleId"));
    }

    public static void globelToSearch(Context context, String text2, String text22, SearchInfo searchInfo) {
        if (context == null) {
            return;
        }
        if (!isSearchSwitchOpen()) {
            if (OKLog.D) {
                OKLog.d(TAG, "bundle-search switch is close ");
                return;
            }
            return;
        }
        if (OKLog.D) {
            OKLog.d(TAG, "bundle-search switch is open ");
        }
        Bundle bundle = new Bundle();
        if (searchInfo != null) {
            bundle.putSerializable("searchinfo", searchInfo);
        }
        if (text2 == null) {
            text2 = "";
        }
        bundle.putString("hintword", text2);
        if (text22 == null) {
            text22 = "";
        }
        bundle.putString("realword", text22);
        bundle.putBoolean(HINTWORDSAMEWITHMAIN, false);
        bundle.putString(SearchConstants.PREPATH, SearchConstants.PATH_IS_FROM_CHANNEL);
        bundle.putBoolean(HASHIDDENAUDIOBUTTON, true);
        bundle.putBoolean("global_from_channel", true);
        DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_SEARCH_ACTIVITY, bundle);
    }

    public static void homeToSearchActivity(Context context) {
        startSearchActivity(context, null, SearchConstants.PATH_IS_FROM_HOME);
    }

    public static void isChannelToSearch(Context context, boolean flag) {
        if (context == null) {
            return;
        }
        if (!isSearchSwitchOpen()) {
            if (OKLog.D) {
                OKLog.d(TAG, "bundle-search switch is close ");
            }
        } else {
            if (OKLog.D) {
                OKLog.d(TAG, "bundle-search switch is open ");
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("global_from_channel", flag);
            DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_SEARCH_ACTIVITY, bundle);
        }
    }

    private static boolean isSearchSwitchOpen() {
        return DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(12));
    }

    public static void startCategoryProductList(Context context, Bundle bundle) {
        Bundle bundleCheckBundle = checkBundle(bundle);
        bundleCheckBundle.putString("bundleId", "taroNativeSpace@jdsearch@search_category_landing_page");
        startTnPage(context, bundleCheckBundle);
    }

    public static void startChannelProductListActivity(Context context, Bundle bundle) {
        if (context == null) {
            return;
        }
        if (!isSearchSwitchOpen()) {
            if (OKLog.D) {
                OKLog.d(TAG, "bundle-search switch is close —— startChannelProductListActivity");
                return;
            }
            return;
        }
        Bundle bundleCheckBundle = checkBundle(bundle);
        if (!bundleCheckBundle.containsKey("requestCode")) {
            if (OKLog.D) {
                OKLog.d(TAG, "bundle-search switch is open —— startChannelProductListActivity");
            }
            DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_CHANNELPRODUCTLIST_ACTIVITY, bundleCheckBundle);
            return;
        }
        int index = 404;
        try {
            index = bundleCheckBundle.getInt("requestCode", 404);
        } catch (Exception unused) {
            if (OKLog.D) {
                OKLog.e("requestCode", "requestCode不是整数");
            }
        }
        if (OKLog.D) {
            OKLog.d(TAG, "bundle-search switch is open —— startChannelProductListActivityForResult");
        }
        if (context instanceof Activity) {
            DeepLinkCommonHelper.startActivityForResult((Activity) context, DeepLinkCommonHelper.HOST_CHANNELPRODUCTLIST_ACTIVITY, bundleCheckBundle, index);
        }
    }

    public static void startChannelSearchActivity(Context context, Bundle bundle) {
        startChannelSearchActivity(context, bundle, null);
    }

    public static void startConvergeListActivityForResult(Activity activity, Bundle bundle, int index) {
        if (activity == null) {
            return;
        }
        if (!isSearchSwitchOpen()) {
            if (OKLog.D) {
                OKLog.d(TAG, "bundle-search switch is close —— startConvergeListActivityForResult");
            }
        } else {
            if (OKLog.D) {
                OKLog.d(TAG, "bundle-search switch is open —— startConvergeListActivityForResult");
            }
            if (CombineOrdersUtil.isCombineOrdersJumpToWebActivity((Context) activity, DeepLinkCommonHelper.HOST_CONVERGE_LIST, bundle, true, index)) {
                return;
            }
            DeepLinkCommonHelper.startActivityForResult(activity, DeepLinkCommonHelper.HOST_CONVERGE_LIST, bundle, index);
        }
    }

    public static void startHourSearchActivity(Context context, Bundle bundle) {
        startHourSearchActivity(context, bundle, null);
    }

    public static void startMultiSellerActivity(Context context, Bundle bundle) {
        if (context == null) {
            return;
        }
        DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_MULTISELLER_ACTIVITY, bundle);
    }

    public static void startOneboxListActivity(Context context, Bundle bundle) {
        Bundle bundleCheckBundle = checkBundle(bundle);
        bundleCheckBundle.putString("bundleId", "taroNativeSpace@jdsearch@search_page_onebox");
        startTnPage(context, bundleCheckBundle);
    }

    public static void startProductListActivity(Context context, Bundle bundle) {
        startProductListActivity(context, bundle, null);
    }

    public static void startProductListActivityForResult(Activity activity, Bundle bundle, int index) {
        if (activity == null) {
            return;
        }
        if (isSearchSwitchOpen()) {
            if (OKLog.D) {
                OKLog.d(TAG, "bundle-search switch is open —— startProductListActivityForResult");
            }
            DeepLinkCommonHelper.startActivityForResult(activity, DeepLinkCommonHelper.HOST_PRODUCT_LIST, bundle, index);
        } else if (OKLog.D) {
            OKLog.d(TAG, "bundle-search switch is close —— startProductListActivityForResult");
        }
    }

    public static void startProductListConvergeActivity(Context context, Bundle bundle) {
        if (isSearchSwitchOpen()) {
            if (OKLog.D) {
                OKLog.d(TAG, "bundle-search switch is open ");
            }
            DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_CONVERGE_LIST, checkBundle(bundle));
        }
    }

    public static void startPurchaseListActivity(Context context, Bundle bundle) {
        if (context == null) {
            return;
        }
        if (!isSearchSwitchOpen()) {
            if (OKLog.D) {
                OKLog.d(TAG, "bundle-search switch is close ");
                return;
            }
            return;
        }
        if (OKLog.D) {
            OKLog.d(TAG, "bundle-search switch is open ");
        }
        boolean zEquals = false;
        try {
            String string = bundle.getString(SearchConstants.KEY_MULTISKUINFO);
            if (!TextUtils.isEmpty(string)) {
                zEquals = TextUtils.equals(SearchConstants.STR_CARTSUPERPOSITIONEXCHANGE, new JSONObject(string).optString("businessType"));
            }
        } catch (Exception error11) {
            error11.printStackTrace();
        }
        if (zEquals) {
            DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_PURCHASE_V2_LIST, bundle);
        } else {
            DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_PURCHASE_LIST, bundle);
        }
    }

    public static void startSearchActivity(Context context, Bundle bundle) {
        startSearchActivity(context, bundle, null);
    }

    public static void startSearchActivityForResult(Activity activity, Bundle bundle, int index) {
        if (activity == null) {
            return;
        }
        if (isSearchSwitchOpen()) {
            if (OKLog.D) {
                OKLog.d(TAG, "bundle-search switch is open ");
            }
            DeepLinkCommonHelper.startActivityForResult(activity, DeepLinkCommonHelper.HOST_SEARCH_ACTIVITY, bundle, index);
        } else if (OKLog.D) {
            OKLog.d(TAG, "bundle-search switch is close ");
        }
    }

    public static void startSearchScanResultPageActivity(Context context, Bundle bundle) {
        if (isSearchSwitchOpen()) {
            if (OKLog.D) {
                OKLog.d(TAG, "bundle-search switch is open ");
            }
            DeepLinkCommonHelper.startActivityDirect(context, "scanResultPage", checkBundle(bundle));
        }
    }

    public static boolean startTnPage(Context context, Bundle bundle) {
        if (context == null) {
            return false;
        }
        Bundle bundleCheckBundle = checkBundle(bundle);
        if (!checkTnParams(bundleCheckBundle)) {
            return false;
        }
        DeepLinkCommonHelper.startActivityDirect(context, "searchTnPage", bundleCheckBundle);
        return true;
    }

    private static boolean stringIsEmpty(String... strArr) {
        for (String text2 : strArr) {
            if (TextUtils.isEmpty(text2)) {
                return true;
            }
        }
        return false;
    }

    private static void startChannelSearchActivity(Context context, Bundle bundle, String text2) {
        if (context == null) {
            return;
        }
        if (!isSearchSwitchOpen()) {
            if (OKLog.D) {
                OKLog.d(TAG, "bundle-search switch is close ");
            }
        } else {
            if (OKLog.D) {
                OKLog.d(TAG, "bundle-search switch is open ");
            }
            Bundle bundleCheckBundle = checkBundle(bundle);
            if (!TextUtils.isEmpty(text2)) {
                bundleCheckBundle.putString(SearchConstants.PREPATH, text2);
            }
            DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_CHANNELSEARCH_ACTIVITY, bundleCheckBundle);
        }
    }

    private static void startHourSearchActivity(Context context, Bundle bundle, String text2) {
        if (context == null) {
            return;
        }
        if (!isSearchSwitchOpen()) {
            if (OKLog.D) {
                OKLog.d(TAG, "bundle-search switch is close ");
            }
        } else {
            if (OKLog.D) {
                OKLog.d(TAG, "bundle-search switch is open ");
            }
            Bundle bundleCheckBundle = checkBundle(bundle);
            if (!TextUtils.isEmpty(text2)) {
                bundleCheckBundle.putString(SearchConstants.PREPATH, text2);
            }
            DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_HOURSEARCH_ACTIVITY, bundleCheckBundle);
        }
    }

    private static void startProductListActivity(Context context, Bundle bundle, String text2) {
        NavUri navUri;
        NavUri navUriPath;
        if (context == null) {
            return;
        }
        if (isSearchSwitchOpen()) {
            if (OKLog.D) {
                OKLog.d(TAG, "bundle-search switch is open ");
            }
            Bundle bundleCheckBundle = checkBundle(bundle);
            if (!TextUtils.isEmpty(text2)) {
                bundleCheckBundle.putString(SearchConstants.PREPATH, text2);
            }
            DeepLinkCommonHelper.startActivityDirect(context, (TextUtils.isEmpty(bundleCheckBundle.getString(SearchConstants.STR_ACTIVITIES)) && TextUtils.isEmpty(bundleCheckBundle.getString("activityId")) && TextUtils.isEmpty(bundleCheckBundle.getString("CouponbatchID")) && TextUtils.isEmpty(bundleCheckBundle.getString("eCardID"))) ? DeepLinkCommonHelper.HOST_PRODUCT_LIST : DeepLinkCommonHelper.HOST_CONVERGE_LIST, bundleCheckBundle);
            return;
        }
        if (OKLog.D) {
            OKLog.d(TAG, "bundle-search switch is close ");
        }
        String text22 = "/ware/search.action";
        if (bundle == null) {
            NavCenter.from(context).navTo(new NavUri().scheme("http").host("so.m.jd.com").path("/ware/search.action").build());
            return;
        }
        if (TextUtils.isEmpty(bundle.getString("keyWord"))) {
            if (TextUtils.isEmpty(bundle.getString("cid"))) {
                navUri = new NavUri();
            } else {
                text22 = "/products/" + (bundle.getString("levelFirst", "0") + "-" + bundle.getString("levelSecond", "0") + "-" + bundle.getString("cid", "0")) + ".html";
                navUri = new NavUri();
            }
            navUriPath = navUri.scheme("http").host("so.m.jd.com").path(text22);
        } else {
            navUriPath = new NavUri().scheme("http").host("so.m.jd.com").path("/ware/search.action").appendQueryParameter("keyword", bundle.getString("keyWord"));
        }
        NavCenter.from(context).putBundle(bundle).navTo(navUriPath.build());
    }

    private static void startSearchActivity(Context context, Bundle bundle, String text2) {
        if (context == null) {
            return;
        }
        if (!isSearchSwitchOpen()) {
            if (OKLog.D) {
                OKLog.d(TAG, "bundle-search switch is close ");
            }
        } else {
            if (OKLog.D) {
                OKLog.d(TAG, "bundle-search switch is open ");
            }
            Bundle bundleCheckBundle = checkBundle(bundle);
            if (!TextUtils.isEmpty(text2)) {
                bundleCheckBundle.putString(SearchConstants.PREPATH, text2);
            }
            DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_SEARCH_ACTIVITY, bundleCheckBundle);
        }
    }
}
