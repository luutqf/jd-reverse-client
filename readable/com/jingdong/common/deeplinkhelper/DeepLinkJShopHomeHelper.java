package com.jingdong.common.deeplinkhelper;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.jd.framework.json.JDJSON;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.entity.SourceEntity;
import com.jingdong.common.shop.DongShopOutsideJumpUtil;
import com.jingdong.common.shop.JShopHomeIntentBean;
import com.jingdong.common.shop.JshopFloorDataPreloadUtil;
import com.jingdong.common.utils.ABTestUtils;
import com.jingdong.corelib.utils.Log;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.jdsdk.constant.JshopConst;
import com.jingdong.jdsdk.utils.JShopUtils;
import com.jingdong.sdk.oklog.OKLog;
import com.taro.core.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkJShopHomeHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`JSHOP_FROM_FANS_PRODUCT_DETAIL`、`JSHOP_FROM_KA_PRODUCT_DETAIL`、`JSHOP_HOME_BIG_PRO`、`JSHOP_HOME_TAB_ACTIVITY`、`JSHOP_HOME_TAB_ALL_PRODUCT`、`JSHOP_HOME_TAB_DYNAMIC`、`JSHOP_HOME_TAB_FLASH_SALE`、`JSHOP_HOME_TAB_HOME`、`JSHOP_HOME_TAB_NEW`、`JSHOP_HOME_TAB_PROMOTION`、`TAG`、`keyword`。
 *
 * <h3>成员方法（78 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>addKeyword</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>addSearchType</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>endAllProductInfo</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>endAllProductInfo</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>from</code></td><td>3</td></tr>
 * <tr><td>6</td><td>public</td><td><code>addADUrl</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>addBigProExt</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>addCateInfo</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>addClickType</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>addComplexSource</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>addDesignerId</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>addHomeFloorExt</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>addIsFromCollectCard</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>addJumpTab</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>addKeyWord</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>addLogoUrl</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>addMParam</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>addMSourceFrom</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>addMessageId</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>addMsg</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>addMsgCode</code></td><td>1</td></tr>
 * <tr><td>22</td><td>public</td><td><code>addNotificationType</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>addOperation</code></td><td>1</td></tr>
 * <tr><td>24</td><td>public</td><td><code>addPDShopAction</code></td><td>1</td></tr>
 * <tr><td>25</td><td>public</td><td><code>addPageId</code></td><td>1</td></tr>
 * <tr><td>26</td><td>public</td><td><code>addProjectId</code></td><td>1</td></tr>
 * <tr><td>27</td><td>public</td><td><code>addQueryWord</code></td><td>1</td></tr>
 * <tr><td>28</td><td>public</td><td><code>addRecommendCateInfo</code></td><td>4</td></tr>
 * <tr><td>29</td><td>public</td><td><code>addSearchWareExt</code></td><td>1</td></tr>
 * <tr><td>30</td><td>public</td><td><code>addSendTime</code></td><td>1</td></tr>
 * <tr><td>31</td><td>public</td><td><code>addShareActivityId</code></td><td>1</td></tr>
 * <tr><td>32</td><td>public</td><td><code>addShareRuleType</code></td><td>1</td></tr>
 * <tr><td>33</td><td>public</td><td><code>addShareToken</code></td><td>1</td></tr>
 * <tr><td>34</td><td>public</td><td><code>addShowingUrl</code></td><td>1</td></tr>
 * <tr><td>35</td><td>public</td><td><code>addSignBoardUrl</code></td><td>1</td></tr>
 * <tr><td>36</td><td>public</td><td><code>addSkuId</code></td><td>1</td></tr>
 * <tr><td>37</td><td>public</td><td><code>addSkuList</code></td><td>2</td></tr>
 * <tr><td>38</td><td>public</td><td><code>addSkus</code></td><td>1</td></tr>
 * <tr><td>39</td><td>public</td><td><code>addSource</code></td><td>1</td></tr>
 * <tr><td>40</td><td>public</td><td><code>addTargetPage</code></td><td>1</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 38 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkJShopHomeHelper {
    private static final int ACTION_TO_SHOP_HOME_THRESHOLD = 700;
    public static final String JSHOP_FROM_FANS_PRODUCT_DETAIL = "fansPriceFloor";
    public static final String JSHOP_FROM_KA_PRODUCT_DETAIL = "app-productDetail";
    public static final String JSHOP_HOME_BIG_PRO = "bigPro";
    public static final String JSHOP_HOME_TAB_ACTIVITY = "activity";
    public static final String JSHOP_HOME_TAB_ALL_PRODUCT = "allProduct";
    public static final String JSHOP_HOME_TAB_DYNAMIC = "dynamic";
    public static final String JSHOP_HOME_TAB_FLASH_SALE = "flashPurchase";
    public static final String JSHOP_HOME_TAB_HOME = "home";
    public static final String JSHOP_HOME_TAB_NEW = "new";
    public static final String JSHOP_HOME_TAB_PROMOTION = "promotion";
    private static final String JSHOP_MAIN_PAGE_KEY = "com.jd.lib.jshop.jshop.JshopMainShopActivity";
    public static final String TAG = "DeepLinkJShopHomeHelper";
    private static long actionToShopTime = -1;

    public static class AllProductTabInfo {
        private JShopBundleBuilder jShopBundleBuilder;
        public String keyword;
        public String searchType;

        public AllProductTabInfo(JShopBundleBuilder jShopBundleBuilder) {
            this.jShopBundleBuilder = jShopBundleBuilder;
        }

        public AllProductTabInfo addKeyword(String text2) {
            this.keyword = text2;
            return this;
        }

        public AllProductTabInfo addSearchType(String text2) {
            this.searchType = text2;
            return this;
        }

        public JShopBundleBuilder endAllProductInfo() {
            this.jShopBundleBuilder.endAllProductInfo(this);
            return this.jShopBundleBuilder;
        }
    }

    public static class JShopBundleBuilder {
        private Bundle mBundle;

        public JShopBundleBuilder(String text2, String text22, String text3) {
            Bundle bundle = new Bundle();
            this.mBundle = bundle;
            bundle.putString("shopId", text2);
            this.mBundle.putString("venderId", text22);
            this.mBundle.putString("shopName", text3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void endAllProductInfo(AllProductTabInfo allProductTabInfo) {
            if (allProductTabInfo != null) {
                Bundle bundle = new Bundle();
                if (!TextUtils.isEmpty(allProductTabInfo.keyword)) {
                    bundle.putString("keyword", allProductTabInfo.keyword);
                }
                if (!TextUtils.isEmpty(allProductTabInfo.searchType)) {
                    bundle.putString("searchType", allProductTabInfo.searchType);
                }
                this.mBundle.putBundle("allProductTabInfo", bundle);
            }
        }

        public static JShopBundleBuilder from(String text2, String text22, String text3) {
            return new JShopBundleBuilder(text2, text22, text3);
        }

        public JShopBundleBuilder addADUrl(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString("ad.url", text2);
            }
            return this;
        }

        public JShopBundleBuilder addBigProExt(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString("bigProExt", text2);
            }
            return this;
        }

        public JShopBundleBuilder addCateInfo(String text2, String text22) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString("id", text2);
                if (!TextUtils.isEmpty(text22)) {
                    this.mBundle.putString("title", text22);
                }
            }
            return this;
        }

        public JShopBundleBuilder addClickType(int index) {
            this.mBundle.putInt("clickType", index);
            return this;
        }

        public JShopBundleBuilder addComplexSource(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString("complexSource", text2);
            }
            return this;
        }

        public JShopBundleBuilder addDesignerId(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString(JshopConst.JSHOP_DESIGNER_ID, text2);
            }
            return this;
        }

        public JShopBundleBuilder addHomeFloorExt(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString("homeFloorExt", text2);
            }
            return this;
        }

        public JShopBundleBuilder addIsFromCollectCard(boolean flag) {
            this.mBundle.putBoolean("isFromCollectCard", flag);
            return this;
        }

        public JShopBundleBuilder addJumpTab(String text2) {
            this.mBundle.putString("jumpTab", text2);
            return this;
        }

        public JShopBundleBuilder addKeyWord(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString("keyWord", text2);
            }
            return this;
        }

        public JShopBundleBuilder addLogoUrl(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString("logoUrl", text2);
            }
            return this;
        }

        public JShopBundleBuilder addMParam(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString(JshopConst.JSHOP_M_PARAM, text2);
            }
            return this;
        }

        public JShopBundleBuilder addMSourceFrom(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString(JshopConst.JSHOP_M_SOURCE_FROM, text2);
            }
            return this;
        }

        public JShopBundleBuilder addMessageId(String text2) {
            this.mBundle.putString("messageId", text2);
            return this;
        }

        public JShopBundleBuilder addMsg(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString("msg", text2);
            }
            return this;
        }

        public JShopBundleBuilder addMsgCode(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString(JshopConst.JSHOP_TIP_MESSAGE_CODE, text2);
            }
            return this;
        }

        public JShopBundleBuilder addNotificationType(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString("notificationType", text2);
            }
            return this;
        }

        public JShopBundleBuilder addOperation(String text2) {
            this.mBundle.putString("operation", text2);
            return this;
        }

        public JShopBundleBuilder addPDShopAction(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString(JshopConst.JSHOP_PD_SHOP_ACTION, text2);
            }
            return this;
        }

        public JShopBundleBuilder addPageId(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString(JshopConst.KEY_PAGE_ID, text2);
            }
            return this;
        }

        public JShopBundleBuilder addProjectId(String text2) {
            this.mBundle.putString("projectId", text2);
            return this;
        }

        public JShopBundleBuilder addQueryWord(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString("queryWord", text2);
            }
            return this;
        }

        public JShopBundleBuilder addRecommendCateInfo(String text2, String text22, String text3, String text4) {
            Bundle bundle = new Bundle();
            bundle.putString("categoryId", text2);
            bundle.putString("categoryName", text22);
            bundle.putString("sku", text3);
            bundle.putString(ABTestUtils.KEY_BASE_ARCH_CONFIG_NAMESPACE, text4);
            this.mBundle.putBundle("categoryInfo", bundle);
            return this;
        }

        public JShopBundleBuilder addSearchType(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString("searchType", text2);
            }
            return this;
        }

        public JShopBundleBuilder addSearchWareExt(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString("searchWareExt", text2);
            }
            return this;
        }

        public JShopBundleBuilder addSendTime(long value) {
            this.mBundle.putLong(RemoteMessageConst.SEND_TIME, value);
            return this;
        }

        public JShopBundleBuilder addShareActivityId(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString("shareActivityId", text2);
            }
            return this;
        }

        public JShopBundleBuilder addShareRuleType(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString("shareRuleType", text2);
            }
            return this;
        }

        public JShopBundleBuilder addShareToken(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString("shareToken", text2);
            }
            return this;
        }

        public JShopBundleBuilder addShowingUrl(String text2) {
            this.mBundle.putString("showingUrl", text2);
            return this;
        }

        public JShopBundleBuilder addSignBoardUrl(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString(JshopConst.JSHOP_YU_SIGN_BOARD_URL, text2);
            }
            return this;
        }

        public JShopBundleBuilder addSkuId(String text2) {
            return addSkuList(text2, new ArrayList());
        }

        public JShopBundleBuilder addSkuList(String text2, List<String> list) {
            String text22 = "";
            for (String text3 : list) {
                if (!TextUtils.isEmpty(text3)) {
                    text22 = text22 + "," + text3;
                }
            }
            this.mBundle.putString("clickSku", text2);
            this.mBundle.putString("skus", text22);
            return this;
        }

        public JShopBundleBuilder addSkus(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString("skus", text2);
            }
            return this;
        }

        public JShopBundleBuilder addSource(SourceEntity sourceEntity) {
            if (sourceEntity != null) {
                this.mBundle.putSerializable("source", sourceEntity);
            }
            return this;
        }

        public JShopBundleBuilder addTargetPage(String text2) {
            this.mBundle.putString(JshopConst.JSHOP_TARGET_PAGE, text2);
            return this;
        }

        public JShopBundleBuilder addTemplateId(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString("templateId", text2);
            }
            return this;
        }

        public JShopBundleBuilder addTestId(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString(JshopConst.KEY_TEST_ID, text2);
            }
            return this;
        }

        public Bundle build() {
            return this.mBundle;
        }

        public AllProductTabInfo startAllProductTabInfo() {
            return new AllProductTabInfo(this);
        }
    }

    public static String bundleFromat(Bundle bundle, int index) {
        String text2;
        StringBuilder sb2 = new StringBuilder();
        for (String text22 : bundle.keySet()) {
            Object obj = bundle.get(text22);
            int index12 = 0;
            if (obj instanceof Bundle) {
                for (int index13 = 0; index13 < index; index13++) {
                    sb2.append(' ');
                }
                sb2.append(text22 + " = [\n");
                for (int index14 = 0; index14 < index; index14++) {
                    sb2.append(' ');
                }
                sb2.append(bundleFromat(bundle.getBundle(text22), index + 2));
                while (index12 < index) {
                    sb2.append(' ');
                    index12++;
                }
                text2 = "\n]\n";
            } else {
                while (index12 < index) {
                    sb2.append(' ');
                    index12++;
                }
                sb2.append(text22 + " = " + obj);
                text2 = ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE;
            }
            sb2.append(text2);
        }
        return sb2.toString();
    }

    private static Bundle getBundle(Context context, SourceEntity sourceEntity, JShopHomeIntentBean jShopHomeIntentBean) {
        JSONObject json = getJSON(jShopHomeIntentBean);
        Bundle bundle = new Bundle();
        bundle.putSerializable("source", sourceEntity);
        bundle.putString(JshopConst.INTENT_BRAND_JSON, json.toString());
        return bundle;
    }

    private static JSONObject getJSON(JShopHomeIntentBean jShopHomeIntentBean) {
        JSONObject json2 = new JSONObject();
        if (jShopHomeIntentBean == null) {
            return json2;
        }
        try {
            return new JSONObject(JDJSON.toJSONString(jShopHomeIntentBean));
        } catch (Exception unused) {
            return json2;
        }
    }

    public static String getJshopMainName() {
        return JSHOP_MAIN_PAGE_KEY;
    }

    private static boolean getSwitchOpen() {
        return DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(16));
    }

    public static void gotoJShopActivity(Context context, Bundle bundle) {
        DeepLinkCommonHelper.startActivityDirect(context, JShopUtils.isInEnglish(context) ? DeepLinkCommonHelper.HOST_MAINSHOP : "jshopActivity", bundle);
    }

    public static void gotoJShopCouponList(Context context, Bundle bundle) {
        if (getSwitchOpen()) {
            DeepLinkCommonHelper.startActivityDirect(context, JShopUtils.isInEnglish(context) ? DeepLinkCommonHelper.HOST_MAINSHOP : DeepLinkCommonHelper.HOST_JSHOP_COUPONS_LIST_ACTIVITY, bundle);
        }
    }

    public static void gotoJShopDynamic(Context context, Bundle bundle) {
        if (getSwitchOpen()) {
            DeepLinkCommonHelper.startActivityDirect(context, JShopUtils.isInEnglish(context) ? DeepLinkCommonHelper.HOST_MAINSHOP : DeepLinkCommonHelper.HOST_JSHOP_DYNAMIC_ACTIVITY, bundle);
        }
    }

    public static void gotoJShopHome(Context context, Bundle bundle) {
        if (actionToShopTime == -1 || System.currentTimeMillis() <= actionToShopTime || System.currentTimeMillis() - actionToShopTime >= 700) {
            actionToShopTime = System.currentTimeMillis();
            if (DongShopOutsideJumpUtil.isConfigShopRouter(context, bundle)) {
                return;
            }
            long jElapsedRealtime = OKLog.D ? SystemClock.elapsedRealtime() : 0L;
            JshopFloorDataPreloadUtil.handlePreload(context, bundle);
            if (OKLog.D) {
                Log.i("shop-preload-duration", "duration=" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
            DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_MAINSHOP, bundle);
            if (OKLog.D) {
                Log.i(TAG, "enter shop param : \n" + bundleFromat(bundle, 0));
            }
        }
    }

    public static void gotoJShopHomeForResult(Activity activity, Bundle bundle, int index) {
        if (!getSwitchOpen()) {
            OKLog.d(TAG, "the aura switch is off !!!");
            return;
        }
        if (actionToShopTime == -1 || System.currentTimeMillis() <= actionToShopTime || System.currentTimeMillis() - actionToShopTime >= 700) {
            actionToShopTime = System.currentTimeMillis();
            if (DongShopOutsideJumpUtil.isConfigShopRouter(activity, bundle)) {
                return;
            }
            gotoJShopHomeForResultInternal(activity, bundle, index);
        }
    }

    public static void gotoJShopHomeForResultInternal(Activity activity, Bundle bundle, int index) {
        if (!getSwitchOpen()) {
            OKLog.d(TAG, "the aura switch is off !!!");
        } else {
            JshopFloorDataPreloadUtil.handlePreload(activity, bundle);
            DeepLinkCommonHelper.startActivityForResult(activity, DeepLinkCommonHelper.HOST_MAINSHOP, bundle, index);
        }
    }

    @Deprecated
    public static void gotoJShopHomeWithRecommendProduct(Context context, String text2, String text22, String text3, String text4, String text5, String text6, SourceEntity sourceEntity) {
        gotoJShopHomeWithRecommendProduct(context, text2, text22, text3, text4, text5, text6, "", sourceEntity);
    }

    public static void gotoJShopHomeWithSortSkus(Context context, String text2, String text22, String text3, String text4, List<String> list, SourceEntity sourceEntity) {
        JShopHomeIntentBean jShopHomeIntentBean = new JShopHomeIntentBean();
        jShopHomeIntentBean.shopId = text2;
        jShopHomeIntentBean.shopName = text3;
        jShopHomeIntentBean.venderId = text22;
        jShopHomeIntentBean.targetPage = "allProduct";
        JShopHomeIntentBean.AllProductSort allProductSort = new JShopHomeIntentBean.AllProductSort();
        allProductSort.sku = text4;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        if (arrayList.contains(text4)) {
            arrayList.remove(text4);
        }
        allProductSort.skuArray = arrayList;
        jShopHomeIntentBean.setAllProductSort(allProductSort);
        gotoJShopHome(context, getBundle(context, sourceEntity, jShopHomeIntentBean));
    }

    public static void gotoJShopMember(Context context, Bundle bundle) {
        boolean zIsInEnglish = JShopUtils.isInEnglish(context);
        String text2 = DeepLinkCommonHelper.HOST_MAINSHOP;
        String text22 = zIsInEnglish ? DeepLinkCommonHelper.HOST_MAINSHOP : DeepLinkCommonHelper.HOST_JSHOP_MEMBER_ACTIVITY_ORIGIN;
        if (isDisableJump("member")) {
            text2 = text22;
        } else {
            bundle.putString("jumpBottomTab", "brandMember");
        }
        DeepLinkCommonHelper.startActivityDirect(context, text2, bundle);
    }

    public static void gotoJShopNew(Context context, Bundle bundle) {
        if (getSwitchOpen()) {
            boolean zIsInEnglish = JShopUtils.isInEnglish(context);
            String text2 = DeepLinkCommonHelper.HOST_MAINSHOP;
            String text22 = zIsInEnglish ? DeepLinkCommonHelper.HOST_MAINSHOP : DeepLinkCommonHelper.HOST_JSHOP_NEW_ACTIVITY;
            if (isDisableJump("new")) {
                text2 = text22;
            } else {
                bundle.putString("jumpTab", "new");
            }
            DeepLinkCommonHelper.startActivityDirect(context, text2, bundle);
        }
    }

    public static void gotoJShopNoPayPin(Context context, Bundle bundle) {
        if (getSwitchOpen()) {
            DeepLinkCommonHelper.startActivityDirect(context, JShopUtils.isInEnglish(context) ? DeepLinkCommonHelper.HOST_MAINSHOP : DeepLinkCommonHelper.HOST_JSHOP_NOPAYPIN_ACTIVITY, bundle);
        }
    }

    public static void gotoJShopNoPayPinForResult(Activity activity, Bundle bundle, int index) {
        if (getSwitchOpen()) {
            DeepLinkCommonHelper.startActivityForResult(activity, JShopUtils.isInEnglish(activity) ? DeepLinkCommonHelper.HOST_MAINSHOP : DeepLinkCommonHelper.HOST_JSHOP_NOPAYPIN_ACTIVITY, bundle, index);
        }
    }

    public static void gotoJShopProductList(Context context, Bundle bundle) {
        if (getSwitchOpen()) {
            DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_JSHOP_PRODUCTLIST_ACTIVITY, bundle);
        }
    }

    public static void gotoJShopPromotion(Context context, Bundle bundle) {
        if (getSwitchOpen()) {
            boolean zIsInEnglish = JShopUtils.isInEnglish(context);
            String text2 = DeepLinkCommonHelper.HOST_MAINSHOP;
            String text22 = zIsInEnglish ? DeepLinkCommonHelper.HOST_MAINSHOP : DeepLinkCommonHelper.HOST_JSHOP_PROMOTION_ACTIVITY;
            if (isDisableJump("promotion")) {
                text2 = text22;
            }
            DeepLinkCommonHelper.startActivityDirect(context, text2, bundle);
        }
    }

    public static void gotoJShopRecommendProductList(Context context, Bundle bundle) {
        boolean zIsInEnglish = JShopUtils.isInEnglish(context);
        String text2 = DeepLinkCommonHelper.HOST_MAINSHOP;
        String text22 = zIsInEnglish ? DeepLinkCommonHelper.HOST_MAINSHOP : DeepLinkCommonHelper.HOST_JSHOP_RECOMMEND_PRODUCT_LIST;
        if (isDisableJump("recommend")) {
            text2 = text22;
        }
        DeepLinkCommonHelper.startActivityDirect(context, text2, bundle);
    }

    public static void gotoJShopSignUp(Context context, Bundle bundle) {
        if (getSwitchOpen()) {
            DeepLinkCommonHelper.startActivityDirect(context, JShopUtils.isInEnglish(context) ? DeepLinkCommonHelper.HOST_MAINSHOP : DeepLinkCommonHelper.HOST_JSHOP_SIGNUP_ACTIVITY, bundle);
        }
    }

    public static void gotoJShopTakeCoupon(Context context, Bundle bundle) {
        if (getSwitchOpen()) {
            DeepLinkCommonHelper.startActivityDirect(context, JShopUtils.isInEnglish(context) ? DeepLinkCommonHelper.HOST_MAINSHOP : DeepLinkCommonHelper.HOST_JSHOP_TAKE_COUPON_ACTIVITY, bundle);
        }
    }

    public static void gotoJShopTakeCouponForResult(Activity activity, Bundle bundle, int index) {
        if (getSwitchOpen()) {
            DeepLinkCommonHelper.startActivityForResult(activity, JShopUtils.isInEnglish(activity) ? DeepLinkCommonHelper.HOST_MAINSHOP : DeepLinkCommonHelper.HOST_JSHOP_TAKE_COUPON_ACTIVITY, bundle, index);
        }
    }

    public static void gotoJShopTopicWare(Context context, Bundle bundle) {
        if (getSwitchOpen()) {
            DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_MAINSHOP, bundle);
        }
    }

    public static void gotoJshopHomeInternal(Context context, Bundle bundle, boolean flag) {
        DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_MAINSHOP, bundle);
    }

    public static void gotoJshopSearchPage(Activity activity, Bundle bundle, int index) {
        if (getSwitchOpen()) {
            DeepLinkCommonHelper.startActivityForResult(activity, JShopUtils.isInEnglish(activity) ? DeepLinkCommonHelper.HOST_MAINSHOP : DeepLinkCommonHelper.HOST_JSHOP_SEARCH_ACTIVITY, bundle, index);
        }
    }

    public static void gotoJshopSearchShopList(Context context, Bundle bundle) {
        DeepLinkCommonHelper.startActivityDirect(context, JShopUtils.isInEnglish(context) ? DeepLinkCommonHelper.HOST_MAINSHOP : DeepLinkCommonHelper.HOST_SEARCHSHOP_LIST_ORIGIN, bundle);
    }

    public static void gotoJshopSearchWordActivity(Context context, Bundle bundle) {
        DeepLinkCommonHelper.startActivityDirect(context, JShopUtils.isInEnglish(context) ? DeepLinkCommonHelper.HOST_MAINSHOP : DeepLinkCommonHelper.HOST_JSHOP_SEARCH_WORD_ACTIVITY, bundle);
    }

    private static boolean isDisableJump(String text2) {
        return "true".equals(JDMobileConfig.getInstance().getConfig("JDShop", "re-jump", text2, "false"));
    }

    @Deprecated
    public static void gotoJShopHome(Context context, String text2, String text22, String text3, String text4, SourceEntity sourceEntity) {
        JShopHomeIntentBean jShopHomeIntentBean = new JShopHomeIntentBean();
        jShopHomeIntentBean.shopId = text2;
        jShopHomeIntentBean.shopName = text3;
        jShopHomeIntentBean.venderId = text22;
        jShopHomeIntentBean.targetPage = text4;
        gotoJShopHome(context, getBundle(context, sourceEntity, jShopHomeIntentBean));
    }

    public static void gotoJShopHomeWithRecommendProduct(Context context, String text2, String text22, String text3, String text4, String text5, String text6, String text7, SourceEntity sourceEntity) {
        JShopHomeIntentBean jShopHomeIntentBean = new JShopHomeIntentBean();
        jShopHomeIntentBean.shopId = text2;
        jShopHomeIntentBean.shopName = text3;
        jShopHomeIntentBean.venderId = text22;
        jShopHomeIntentBean.targetPage = "home";
        JShopHomeIntentBean.FloatProduct floatProduct = new JShopHomeIntentBean.FloatProduct();
        floatProduct.cateId = text5;
        floatProduct.cateName = text6;
        floatProduct.sku = text4;
        floatProduct.abTest = text7;
        jShopHomeIntentBean.setFloatProduct(floatProduct);
        gotoJShopHome(context, getBundle(context, sourceEntity, jShopHomeIntentBean));
    }

    public static void gotoJShopMember(Context context, String text2, String text22) {
        Bundle bundle = new Bundle();
        bundle.putString("shopId", text2);
        bundle.putString("venderId", text22);
        gotoJShopMember(context, bundle);
    }

    public static void gotoJShopSignUp(Context context, String text2, String text22, String text3, int index, String text4, boolean flag) {
        Bundle bundle = new Bundle();
        bundle.putString("shopName", text3);
        bundle.putString("shopId", text2 + "");
        bundle.putString("venderId", text22 + "");
        bundle.putString("cateJSON", text4);
        bundle.putInt(JshopConst.JSKEY_SHOP_SIGNTYPE, index);
        bundle.putBoolean(JshopConst.FOLLOWED_KEY, flag);
        gotoJShopSignUp(context, bundle);
    }

    public static void gotoJshopSearchPage(Context context, Bundle bundle) {
        if (getSwitchOpen()) {
            DeepLinkCommonHelper.startActivityDirect(context, JShopUtils.isInEnglish(context) ? DeepLinkCommonHelper.HOST_MAINSHOP : DeepLinkCommonHelper.HOST_JSHOP_SEARCH_ACTIVITY, bundle);
        }
    }
}
