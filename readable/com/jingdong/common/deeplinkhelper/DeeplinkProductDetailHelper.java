package com.jingdong.common.deeplinkhelper;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.jd.framework.json.JDJSONObject;
import com.jd.lib.productdetail.core.utils.PdScreenUtils;
import com.jd.taronative.basic.processors.TNReplayTrackProcessor;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.entity.SourceEntity;
import com.jingdong.common.helper.PDHelper;
import com.jingdong.common.unification.router.CallBackListener;
import com.jingdong.common.unification.router.JDRouterUtil;
import com.jingdong.jdsdk.constant.JshopConst;
import com.jingdong.jdsdk.constant.PDConstant;
import com.jingdong.jdsdk.utils.JSONObjectProxy;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;
import com.jingdong.sdk.oklog.OKLog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeeplinkProductDetailHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`EVENT_TYPE_GIFT_SHOP_FINISH`、`EXTRA_KEY_SHOWLAYER`、`HOST_PRODUCT_DETAIL_GO_BIG_IMAGE_FROM_ORDER`、`HOST_PRODUCT_DETAIL_LOOK_SAME`、`HOST_PRODUCT_DETAIL_NO_STOCK_ORDER`、`HOST_PRODUCT_DETAIL_REFRESH_FROM_ORDER`、`HOST_PRODUCT_DETAIL_SKU_NOTICE`、`LAYER_ADDTOCART`、`LAYER_STYLE`、`isUsePlugin`。
 *
 * <h3>成员方法（77 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>from</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>addCartTime</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>build</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>categroyId</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>clickUrl</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>entityId</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>extraObject</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>flt</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>fromCar</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>fromIsOpenApp</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>fromSource</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>imageTitlePrice</code></td><td>3</td></tr>
 * <tr><td>13</td><td>public</td><td><code>modelId</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>oneboxKeyword</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>oneboxSource</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>passThroughMap</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>personas</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>recommendExt</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>recommendParam</code></td><td>3</td></tr>
 * <tr><td>20</td><td>public</td><td><code>searchParam</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>searchWareflag</code></td><td>1</td></tr>
 * <tr><td>22</td><td>public</td><td><code>secKillParams</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>shadowSku</code></td><td>1</td></tr>
 * <tr><td>24</td><td>public</td><td><code>sop</code></td><td>0</td></tr>
 * <tr><td>25</td><td>public</td><td><code>sourceEntity</code></td><td>1</td></tr>
 * <tr><td>26</td><td>public</td><td><code>storeId</code></td><td>1</td></tr>
 * <tr><td>27</td><td>public</td><td><code>targetUrl</code></td><td>1</td></tr>
 * <tr><td>28</td><td>public</td><td><code>toExtFlag</code></td><td>1</td></tr>
 * <tr><td>29</td><td>public</td><td><code>toPdExtFlag</code></td><td>1</td></tr>
 * <tr><td>30</td><td>public</td><td><code>toPdExtFlagOnce</code></td><td>1</td></tr>
 * <tr><td>31</td><td>public</td><td><code>toPdExtFlagSpu</code></td><td>1</td></tr>
 * <tr><td>32</td><td>public</td><td><code>toSvcTypeFlag</code></td><td>1</td></tr>
 * <tr><td>33</td><td>public</td><td><code>toTab</code></td><td>1</td></tr>
 * <tr><td>34</td><td>public</td><td><code>toTabComment</code></td><td>0</td></tr>
 * <tr><td>35</td><td>public</td><td><code>toTabDetail</code></td><td>0</td></tr>
 * <tr><td>36</td><td>public</td><td><code>toTabMian</code></td><td>0</td></tr>
 * <tr><td>37</td><td>public</td><td><code>from</code></td><td>1</td></tr>
 * <tr><td>38</td><td>public</td><td><code>personas</code></td><td>1</td></tr>
 * <tr><td>39</td><td>public</td><td><code>recommendParam</code></td><td>4</td></tr>
 * <tr><td>40</td><td>public</td><td><code>fromCar</code></td><td>0</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 37 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeeplinkProductDetailHelper implements PDConstant {
    public static final String EVENT_TYPE_GIFT_SHOP_FINISH = "event_type_gift_shop_finish";
    public static final String EXTRA_KEY_SHOWLAYER = "showLayer";
    private static final String[] EXTRA_OBJECT_TOP_LEVEL_MIRROR_KEYS;
    private static final String EXTRA_PD_TO_EXTFLAG = "pdExtFlag";
    private static final String EXTRA_PD_TO_EXTFLAG_ONCE = "pdExtFlagOnce";
    private static final String EXTRA_PD_TO_EXTFLAG_SPU = "pdExtFlagSpu";
    private static final String EXTRA_TO_EXTFLAG = "extFlag";
    private static final String EXTRA_TO_SVCTYPE = "svcType";
    private static final String HOST_PRODUCTDETAIL = "productdetail";
    private static final String HOST_PRODUCTDETAIL_AUTH_HUAWEI = "productdetail_auth_huawei";
    private static final String HOST_PRODUCTDETAIL_BIGIMAGE = "productdetail_bigimage";
    private static final String HOST_PRODUCTDETAIL_BIGIMAGE_NEW = "productdetail_bigimagenew";
    private static final String HOST_PRODUCTDETAIL_DEGRADE = "productdetail_degrade";
    private static final String HOST_PRODUCTDETAIL_GIFTSHOPPING_GREETING = "giftShoppingGreetingActivity";
    private static final String HOST_PRODUCTDETAIL_POP = "productdetail_pop";
    public static final String HOST_PRODUCT_DETAIL_GO_BIG_IMAGE_FROM_ORDER = "host_productdetail_go_big_image_from_fillorder";
    public static final String HOST_PRODUCT_DETAIL_LOOK_SAME = "host_productdetail_look_same";
    public static final String HOST_PRODUCT_DETAIL_NO_STOCK_ORDER = "host_productdetail_no_stock_order";
    public static final String HOST_PRODUCT_DETAIL_REFRESH_FROM_ORDER = "host_productdetail_refresh_from_fillorder";
    public static final String HOST_PRODUCT_DETAIL_SKU_NOTICE = "host_productdetail_sku_notice";
    public static final String LAYER_ADDTOCART = "addToCart";
    public static final String LAYER_STYLE = "style";
    private static final String TAG = "DeeplinkProductDetailHe";
    private static volatile List<PDNavigationCallBack> intercept = new ArrayList();
    public static boolean isUsePlugin;

    public static class BundleBuilder {
        Bundle mBundle;

        private BundleBuilder(long value) {
            Bundle bundle = new Bundle();
            this.mBundle = bundle;
            bundle.putLong("id", value);
        }

        public static BundleBuilder from(long value) {
            return new BundleBuilder(value);
        }

        public BundleBuilder addCartTime(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString("addCartTime", text2);
            }
            return this;
        }

        public Bundle build() {
            return this.mBundle;
        }

        public BundleBuilder categroyId(String text2) {
            this.mBundle.putString(PDConstant.EXTRA_CATEGROY_ID, text2);
            return this;
        }

        public BundleBuilder clickUrl(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString("targetUrl", text2);
            }
            return this;
        }

        public BundleBuilder entityId(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString("entityId", text2);
            }
            return this;
        }

        public BundleBuilder extraObject(Bundle bundle) {
            this.mBundle.putBundle(PDConstant.EXTRA_OBJECT, bundle);
            return this;
        }

        public BundleBuilder flt(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString(PDConstant.EXTRA_FLT, text2);
            }
            return this;
        }

        public BundleBuilder fromCar(boolean flag) {
            this.mBundle.putBoolean(PDConstant.EXTRA_FROM_CAR, flag);
            return this;
        }

        public BundleBuilder fromIsOpenApp(boolean flag) {
            this.mBundle.putBoolean("pd_isOpenApp", flag);
            return this;
        }

        public BundleBuilder fromSource(String text2) {
            this.mBundle.putString("fromSource", text2);
            return this;
        }

        public BundleBuilder imageTitlePrice(String text2, String text22, String text3) {
            if (!TextUtils.isEmpty(text22)) {
                this.mBundle.putString("title", text22);
            }
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString("image", text2);
            }
            if (!TextUtils.isEmpty(text3)) {
                this.mBundle.putString("price", text3);
            }
            return this;
        }

        public BundleBuilder modelId(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString(PDConstant.EXTRA_MODEL_ID, text2);
            }
            return this;
        }

        public BundleBuilder oneboxKeyword(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString("oneboxKeyword", text2);
            }
            return this;
        }

        public BundleBuilder oneboxSource(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString("oneboxSource", text2);
            }
            return this;
        }

        public BundleBuilder passThroughMap(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString("passThroughMap", text2);
            }
            return this;
        }

        public BundleBuilder personas() {
            return personas(PDConstant.EXTRA_PERSONAS);
        }

        public BundleBuilder recommendExt(String text2) {
            Bundle bundle = this.mBundle;
            if (bundle != null) {
                bundle.putString("recommend_ext", text2);
            }
            return this;
        }

        public BundleBuilder recommendParam(String text2, String text22, String text3) {
            return recommendParam(text2, text22, text3, null);
        }

        public BundleBuilder searchParam(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString(PDConstant.EXTRA_SEARCH_PARAM, text2);
            }
            return this;
        }

        public BundleBuilder searchWareflag(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString("searchWareflag", text2);
            }
            return this;
        }

        public BundleBuilder secKillParams(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString("secKillParams", text2);
            }
            return this;
        }

        public BundleBuilder shadowSku(String text2) {
            this.mBundle.putString(PDConstant.EXTRA_SHADOWSKU, text2);
            return this;
        }

        public BundleBuilder sop() {
            this.mBundle.putBoolean(PDConstant.EXTRA_SOP, true);
            return this;
        }

        public BundleBuilder sourceEntity(SourceEntity sourceEntity) {
            if (sourceEntity != null) {
                this.mBundle.putSerializable("source", sourceEntity);
            }
            return this;
        }

        public BundleBuilder storeId(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString("storeId", text2);
            }
            return this;
        }

        public BundleBuilder targetUrl(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString("targetUrl", text2);
            }
            return this;
        }

        public BundleBuilder toExtFlag(String text2) {
            this.mBundle.putString("extFlag", text2);
            return this;
        }

        public BundleBuilder toPdExtFlag(String text2) {
            this.mBundle.putString("pdExtFlag", text2);
            return this;
        }

        public BundleBuilder toPdExtFlagOnce(String text2) {
            this.mBundle.putString(DeeplinkProductDetailHelper.EXTRA_PD_TO_EXTFLAG_ONCE, text2);
            return this;
        }

        public BundleBuilder toPdExtFlagSpu(String text2) {
            this.mBundle.putString(DeeplinkProductDetailHelper.EXTRA_PD_TO_EXTFLAG_SPU, text2);
            return this;
        }

        public BundleBuilder toSvcTypeFlag(String text2) {
            this.mBundle.putString("svcType", text2);
            return this;
        }

        public BundleBuilder toTab(String text2) {
            this.mBundle.putString(PDConstant.EXTRA_TO_TAB, text2);
            return this;
        }

        public BundleBuilder toTabComment() {
            return toTab(PDConstant.TAB_COMMENT);
        }

        public BundleBuilder toTabDetail() {
            return toTab(PDConstant.TAB_DETAIL);
        }

        public BundleBuilder toTabMian() {
            return toTab(PDConstant.TAB_MAIN);
        }

        private BundleBuilder(String text2) {
            Bundle bundle = new Bundle();
            this.mBundle = bundle;
            bundle.putString("id", text2);
        }

        public static BundleBuilder from(String text2) {
            return new BundleBuilder(text2);
        }

        public BundleBuilder personas(String text2) {
            this.mBundle.putString(PDConstant.EXTRA_PERSONAS, text2);
            return this;
        }

        public BundleBuilder recommendParam(String text2, String text22, String text3, String text4) {
            if (!TextUtils.isEmpty(text2)) {
                this.mBundle.putString("index", text2);
            }
            if (!TextUtils.isEmpty(text22)) {
                this.mBundle.putString(PDConstant.EXTRA_RID, text22);
            }
            if (!TextUtils.isEmpty(text3)) {
                this.mBundle.putString(PDConstant.EXTRA_EXPID, text3);
            }
            if (!TextUtils.isEmpty(text4)) {
                this.mBundle.putString(PDConstant.EXTRA_CSKU, text4);
            }
            return this;
        }
    }

    public interface PDNavigationCallBack {
        boolean onEndNavigate(Bundle bundle);

        boolean onStartNavigate(Bundle bundle);
    }

    public static final class UrlBuilder {
        static final String scheme = "router://JDProductDetailModule/show?";

        /* JADX INFO: renamed from: sb, reason: collision with root package name */
        StringBuilder f36328sb;

        private UrlBuilder(String text2) {
            StringBuilder sb2 = new StringBuilder(scheme);
            this.f36328sb = sb2;
            sb2.append("skuId=" + text2);
        }

        public static UrlBuilder from(String text2) {
            return new UrlBuilder(text2);
        }

        public String build() {
            return this.f36328sb.toString();
        }

        public UrlBuilder clickUrl(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.f36328sb.append(ContainerUtils.FIELD_DELIMITER);
                this.f36328sb.append("clickUrl=" + text2);
            }
            return this;
        }

        public UrlBuilder flt(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.f36328sb.append(ContainerUtils.FIELD_DELIMITER);
                this.f36328sb.append("flt=" + text2);
            }
            return this;
        }

        public UrlBuilder fromCar() {
            this.f36328sb.append(ContainerUtils.FIELD_DELIMITER);
            this.f36328sb.append("fromCar=true");
            return this;
        }

        public UrlBuilder fromSource(String text2) {
            this.f36328sb.append(ContainerUtils.FIELD_DELIMITER);
            this.f36328sb.append("fromSource=" + text2);
            return this;
        }

        public UrlBuilder imageTitlePrice(String text2, String text22, String text3) {
            if (!TextUtils.isEmpty(text2)) {
                this.f36328sb.append(ContainerUtils.FIELD_DELIMITER);
                this.f36328sb.append("image=" + text2);
            }
            if (!TextUtils.isEmpty(text22)) {
                this.f36328sb.append(ContainerUtils.FIELD_DELIMITER);
                this.f36328sb.append("title=" + text22);
            }
            if (!TextUtils.isEmpty(text3)) {
                this.f36328sb.append(ContainerUtils.FIELD_DELIMITER);
                this.f36328sb.append("title=" + text3);
            }
            return this;
        }

        public UrlBuilder personas() {
            return personas(PDConstant.EXTRA_PERSONAS);
        }

        public UrlBuilder searchParam(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.f36328sb.append(ContainerUtils.FIELD_DELIMITER);
                this.f36328sb.append("searchParam=" + text2);
            }
            return this;
        }

        public UrlBuilder sop() {
            this.f36328sb.append(ContainerUtils.FIELD_DELIMITER);
            this.f36328sb.append("sop=true");
            return this;
        }

        public UrlBuilder sourceEntity(SourceEntity sourceEntity) {
            if (sourceEntity != null) {
                this.f36328sb.append(ContainerUtils.FIELD_DELIMITER);
                this.f36328sb.append("sourceType=" + sourceEntity.getSourceType());
                this.f36328sb.append(ContainerUtils.FIELD_DELIMITER);
                this.f36328sb.append("sourceValue=" + sourceEntity.getSourceValue());
            }
            return this;
        }

        public UrlBuilder storeId(String text2) {
            if (!TextUtils.isEmpty(text2)) {
                this.f36328sb.append(ContainerUtils.FIELD_DELIMITER);
                this.f36328sb.append("storeId=" + text2);
            }
            return this;
        }

        public UrlBuilder targetUrl(String text2) {
            return clickUrl(text2);
        }

        public UrlBuilder toTabComment() {
            this.f36328sb.append(ContainerUtils.FIELD_DELIMITER);
            this.f36328sb.append("toTab=tab_comment");
            return this;
        }

        public UrlBuilder toTabDetail() {
            this.f36328sb.append(ContainerUtils.FIELD_DELIMITER);
            this.f36328sb.append("toTab=tab_detail");
            return this;
        }

        public UrlBuilder toTabMian() {
            this.f36328sb.append(ContainerUtils.FIELD_DELIMITER);
            this.f36328sb.append("toTab=tab_main");
            return this;
        }

        public UrlBuilder personas(String text2) {
            this.f36328sb.append(ContainerUtils.FIELD_DELIMITER);
            this.f36328sb.append("personas=" + text2);
            return this;
        }
    }

    static {
        isUsePlugin = false;
        if (OKLog.D) {
            isUsePlugin = true;
        }
        EXTRA_OBJECT_TOP_LEVEL_MIRROR_KEYS = new String[]{"isPDPop", "simpleSx", "jprice", "secondPrice", "ignoreDesc", "bottomButtonType"};
    }

    private static void dealBundleParam4OpenApp(Bundle bundle, Bundle bundle2) {
        Object obj;
        List listAsList = Arrays.asList("skuId", "id", "source", "clickUrl", JshopConst.JSHOP_M_PARAM, "params", PDConstant.EXTRA_FLT, "title", "price", "image", PDConstant.EXTRA_SOP, PDConstant.EXTRA_FROM_CAR, PDConstant.EXTRA_SEARCH_PARAM);
        Set<String> setKeySet = bundle.keySet();
        if (setKeySet == null || setKeySet.isEmpty()) {
            return;
        }
        for (String text2 : setKeySet) {
            if (!listAsList.contains(text2) && (obj = bundle.get(text2)) != null) {
                if (obj instanceof String) {
                    bundle2.putString(text2, (String) obj);
                } else if (obj instanceof Integer) {
                    bundle2.putInt(text2, ((Integer) obj).intValue());
                } else if (obj instanceof Boolean) {
                    bundle2.putBoolean(text2, ((Boolean) obj).booleanValue());
                } else if (obj instanceof Long) {
                    bundle2.putLong(text2, ((Long) obj).longValue());
                } else if (obj instanceof Double) {
                    bundle2.putDouble(text2, ((Double) obj).doubleValue());
                }
            }
        }
    }

    private static void dealFromSource(String text2, String text22) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        if (OKLog.D) {
            OKLog.d("DeeplinkProductDetailHelper", "dealFromSource from = " + text2);
        }
        if (TextUtils.equals("JdScan", text2)) {
            PDHelper.onClick("Productdetail_ExternalFlow", null, PDHelper.getPDClassName(), text22);
        }
    }

    private static void handleExtraObject(Bundle bundle) {
        Bundle bundle2;
        if (bundle == null || (bundle2 = bundle.getBundle(PDConstant.EXTRA_OBJECT)) == null) {
            return;
        }
        for (String text2 : EXTRA_OBJECT_TOP_LEVEL_MIRROR_KEYS) {
            putNestedStringIfNonEmpty(bundle, bundle2, text2);
        }
    }

    private static void handleShieldPopPd(Context context, Bundle bundle, String text2) {
        if (!TextUtils.equals("true", text2) && bundle != null && TextUtils.equals(bundle.getString("isPDPop"), "1")) {
            bundle.putString("isPDPop", "0");
            bundle.putString("popBusinessType", "");
            bundle.putString("isCanScrollTop", "0");
        }
        if (com.jd.lib.productdetail.buttons.handler.d.a("JDProductdetail", "isCanShowHalf", "isCanShowHalf", "0", "1") || !PdScreenUtils.isTabletDevice(context) || bundle == null || !TextUtils.equals(bundle.getString("isPDPop"), "1")) {
            return;
        }
        bundle.putString("isPDPop", "0");
    }

    public static boolean isUsePlugin() {
        return true;
    }

    private static void onEndNavigate(Bundle bundle) {
        try {
            if (intercept != null) {
                for (PDNavigationCallBack pDNavigationCallBack : intercept) {
                    if (pDNavigationCallBack != null) {
                        pDNavigationCallBack.onEndNavigate(bundle);
                    }
                }
            }
        } catch (Throwable error2) {
            error2.toString();
        }
    }

    private static void onStartNavigate(Bundle bundle) {
        try {
            if (intercept != null) {
                for (PDNavigationCallBack pDNavigationCallBack : intercept) {
                    if (pDNavigationCallBack != null) {
                        pDNavigationCallBack.onStartNavigate(bundle);
                    }
                }
            }
        } catch (Throwable error2) {
            error2.toString();
        }
    }

    private static void putNestedStringIfNonEmpty(Bundle bundle, Bundle bundle2, String text2) {
        if (bundle == null || bundle2 == null || TextUtils.isEmpty(text2)) {
            return;
        }
        String string = bundle2.getString(text2);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        bundle.putString(text2, string);
    }

    public static void registerIntercept(PDNavigationCallBack pDNavigationCallBack) {
        intercept.add(pDNavigationCallBack);
    }

    public static void startHmProductDetail(Context context, Bundle bundle) {
    }

    public static void startPDGiftShoppingGreetingActivityForResult(Activity activity, String text2, String text22, String text3, String text4, int index, int index12) {
        DeepLinkUri.Builder builderHost = new DeepLinkUri.Builder().scheme("jingdong").host(HOST_PRODUCTDETAIL_GIFTSHOPPING_GREETING);
        Bundle bundle = new Bundle();
        bundle.putString("id", text2);
        bundle.putString("content", text22);
        bundle.putString(PDConstant.EXTRA_GREETINGS_SENDNAME, text3);
        bundle.putString(PDConstant.EXTRA_GREETINGS_RECENAME, text4);
        bundle.putInt(PDConstant.EXTRA_GREETINGS_SOURCETYPE, index);
        DeepLinkDispatch.startActivityForResult(activity, builderHost.toString(), bundle, index12);
    }

    public static void startProductAuthHuaWei(Context context, Bundle bundle) {
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_PRODUCTDETAIL_AUTH_HUAWEI).toString(), bundle);
    }

    public static void startProductBigImage(Context context, Bundle bundle) {
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host((bundle == null || !bundle.getBoolean("isNewActivity", false)) ? HOST_PRODUCTDETAIL_BIGIMAGE : HOST_PRODUCTDETAIL_BIGIMAGE_NEW).toString(), bundle);
    }

    public static void startProductDetail(Activity activity, long value, SourceEntity sourceEntity) {
        startProductDetail(activity, BundleBuilder.from(value).sourceEntity(sourceEntity).build());
    }

    public static void startProductDetailActivityWithFlag(Context context, Bundle bundle, int index) {
        if (context == null || bundle == null) {
            return;
        }
        startProductDetailWithFlag(context, bundle, index);
    }

    public static void startProductDetailFeeds(Context context, Bundle bundle) {
        startProductDetailFeeds(context, bundle, null);
    }

    public static void startProductDetailForResult(Activity activity, long value, String text2, String text22, String text3, String text4, SourceEntity sourceEntity, int index) {
        startProductDetailForResult(activity, BundleBuilder.from(value).imageTitlePrice(text22, text2, text3).targetUrl(text4).sourceEntity(sourceEntity).build(), index);
    }

    public static boolean startProductDetailFromJDRouter(Context context, JDJSONObject jDJSONObject, Bundle bundle, CallBackListener callBackListener) {
        boolean flag = false;
        if (jDJSONObject != null) {
            if (OKLog.D) {
                OKLog.d("DeeplinkProductDetailHelper", "json = " + jDJSONObject);
            }
            String strOptString = jDJSONObject.optString("skuId");
            if (TextUtils.isEmpty(strOptString)) {
                long jOptLong = jDJSONObject.optLong("id", 0L);
                if (jOptLong != 0) {
                    strOptString = String.valueOf(jOptLong);
                }
            }
            if (TextUtils.isEmpty(strOptString)) {
                strOptString = jDJSONObject.optString("wareId", "");
            }
            if (TextUtils.isEmpty(strOptString)) {
                JDRouterUtil.callBackError(callBackListener, 703);
                return false;
            }
            BundleBuilder bundleBuilderFrom = BundleBuilder.from(strOptString);
            String strOptString2 = jDJSONObject.optString("sourceType");
            String strOptString3 = jDJSONObject.optString("sourceValue");
            if (!TextUtils.isEmpty(strOptString2) || !TextUtils.isEmpty(strOptString3)) {
                bundleBuilderFrom.sourceEntity(new SourceEntity(strOptString2, strOptString3));
            }
            String strOptString4 = jDJSONObject.optString("clickUrl");
            if (!TextUtils.isEmpty(strOptString4)) {
                bundleBuilderFrom.targetUrl(strOptString4);
            }
            String strOptString5 = jDJSONObject.optString("storeId");
            if (!TextUtils.isEmpty(strOptString5)) {
                bundleBuilderFrom.storeId(strOptString5);
            }
            String strOptString6 = jDJSONObject.optString(PDConstant.EXTRA_FLT);
            if (!TextUtils.isEmpty(strOptString6)) {
                bundleBuilderFrom.flt(strOptString6);
            }
            String strOptString7 = jDJSONObject.optString("title");
            String strOptString8 = jDJSONObject.optString("price");
            String strOptString9 = jDJSONObject.optString("image");
            if (!TextUtils.isEmpty(strOptString7) || !TextUtils.isEmpty(strOptString8) || !TextUtils.isEmpty(strOptString9)) {
                bundleBuilderFrom.imageTitlePrice(strOptString9, strOptString7, strOptString8);
            }
            if (bundle != null) {
                bundleBuilderFrom.extraObject(bundle);
            }
            String strOptString10 = jDJSONObject.optString("secKillParams");
            if (!TextUtils.isEmpty(strOptString10)) {
                bundleBuilderFrom.secKillParams(strOptString10);
            }
            String strOptString11 = jDJSONObject.optString("addCartTime");
            if (!TextUtils.isEmpty(strOptString11)) {
                bundleBuilderFrom.addCartTime(strOptString11);
            }
            if (jDJSONObject.optBoolean(PDConstant.EXTRA_SOP)) {
                bundleBuilderFrom.sop();
            }
            flag = true;
            if (jDJSONObject.optBoolean(PDConstant.EXTRA_FROM_CAR)) {
                bundleBuilderFrom.fromCar(true);
            }
            String strOptString12 = jDJSONObject.optString(PDConstant.EXTRA_SEARCH_PARAM);
            if (!TextUtils.isEmpty(strOptString12)) {
                bundleBuilderFrom.searchParam(strOptString12);
            }
            String strOptString13 = jDJSONObject.optString(PDConstant.EXTRA_PERSONAS);
            if (!TextUtils.isEmpty(strOptString13)) {
                bundleBuilderFrom.personas(strOptString13);
            }
            String strOptString14 = jDJSONObject.optString(PDConstant.EXTRA_TO_TAB);
            if (!TextUtils.isEmpty(strOptString14)) {
                bundleBuilderFrom.toTab(strOptString14);
            }
            String strOptString15 = jDJSONObject.optString("extFlag");
            if (!TextUtils.isEmpty(strOptString15)) {
                bundleBuilderFrom.toExtFlag(strOptString15);
            }
            String strOptString16 = jDJSONObject.optString("pdExtFlag");
            if (!TextUtils.isEmpty(strOptString16)) {
                bundleBuilderFrom.toPdExtFlag(strOptString16);
            }
            String strOptString17 = jDJSONObject.optString(EXTRA_PD_TO_EXTFLAG_SPU);
            if (!TextUtils.isEmpty(strOptString17)) {
                bundleBuilderFrom.toPdExtFlagSpu(strOptString17);
            }
            String strOptString18 = jDJSONObject.optString(EXTRA_PD_TO_EXTFLAG_ONCE);
            if (!TextUtils.isEmpty(strOptString18)) {
                bundleBuilderFrom.toPdExtFlagOnce(strOptString18);
            }
            String strOptString19 = jDJSONObject.optString("svcType");
            if (!TextUtils.isEmpty(strOptString19)) {
                bundleBuilderFrom.toSvcTypeFlag(strOptString19);
            }
            String strOptString20 = jDJSONObject.optString("fromSource");
            if (!TextUtils.isEmpty(strOptString20)) {
                bundleBuilderFrom.fromSource(strOptString20);
                dealFromSource(strOptString20, strOptString);
            }
            startProductDetail(context, bundleBuilderFrom.build());
        }
        return flag;
    }

    public static void startProductDetailFromOpenApp(Context context, Bundle bundle) {
        Uri uri;
        if (bundle != null) {
            if (OKLog.D) {
                OKLog.d("DeeplinkProductDetailHelper", "bundle = " + bundle);
            }
            String string = bundle.getString("skuId");
            if (TextUtils.isEmpty(string)) {
                long value = bundle.getLong("id", 0L);
                if (value != 0) {
                    string = String.valueOf(value);
                }
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            BundleBuilder bundleBuilderFrom = BundleBuilder.from(string);
            if (bundle.get("source") == null) {
                bundleBuilderFrom.sourceEntity(SourceEntity.getOpenAppSourceEntity(bundle));
            }
            String string2 = bundle.getString("clickUrl");
            if (!TextUtils.isEmpty(string2)) {
                bundleBuilderFrom.targetUrl(string2);
            }
            String string3 = bundle.getString(PDConstant.EXTRA_FLT);
            if (TextUtils.isEmpty(string3)) {
                String string4 = bundle.getString(JshopConst.JSHOP_M_PARAM);
                if (!TextUtils.isEmpty(string4)) {
                    try {
                        String strOptString = new JSONObjectProxy(new JSONObject(string4)).optString(TNReplayTrackProcessor.FIELD_REF);
                        if (!TextUtils.isEmpty(strOptString) && (uri = Uri.parse(strOptString)) != null) {
                            string3 = uri.getQueryParameter(PDConstant.EXTRA_FLT);
                        }
                    } catch (Exception error11) {
                        if (OKLog.E) {
                            OKLog.e(TAG, error11);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(string3)) {
                bundleBuilderFrom.flt(string3);
            }
            String string5 = bundle.getString("title");
            String string6 = bundle.getString("price");
            String string7 = bundle.getString("image");
            if (!TextUtils.isEmpty(string5) || !TextUtils.isEmpty(string6) || !TextUtils.isEmpty(string7)) {
                bundleBuilderFrom.imageTitlePrice(string7, string5, string6);
            }
            try {
                if (Boolean.parseBoolean(bundle.getString(PDConstant.EXTRA_SOP))) {
                    bundleBuilderFrom.sop();
                }
            } catch (Exception error12) {
                if (OKLog.E) {
                    OKLog.e(TAG, error12);
                }
            }
            try {
                if (Boolean.parseBoolean(bundle.getString(PDConstant.EXTRA_FROM_CAR))) {
                    bundleBuilderFrom.fromCar(true);
                }
            } catch (Exception error13) {
                if (OKLog.E) {
                    OKLog.e(TAG, error13);
                }
            }
            String string8 = bundle.getString(PDConstant.EXTRA_SEARCH_PARAM);
            if (!TextUtils.isEmpty(string8)) {
                bundleBuilderFrom.searchParam(string8);
            }
            String string9 = bundle.getString(PDConstant.EXTRA_PERSONAS);
            if (!TextUtils.isEmpty(string9)) {
                bundleBuilderFrom.personas(string9);
            }
            String string10 = bundle.getString(PDConstant.EXTRA_TO_TAB);
            if (!TextUtils.isEmpty(string10)) {
                bundleBuilderFrom.toTab(string10);
            }
            String string11 = bundle.getString("fromSource");
            if (!TextUtils.isEmpty(string11)) {
                bundleBuilderFrom.fromSource(string11);
                dealFromSource(string11, string);
            }
            bundleBuilderFrom.fromIsOpenApp(true);
            Bundle bundleBuild = bundleBuilderFrom.build();
            dealBundleParam4OpenApp(bundle, bundleBuild);
            startProductDetail(context, bundleBuild);
        }
    }

    public static void startProductDetailWithFlag(Context context, Bundle bundle, int index) {
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(isUsePlugin() ? "productdetail" : HOST_PRODUCTDETAIL_DEGRADE).toString(), bundle, index);
    }

    public static void startProductDetailWithTargetUrl(Activity activity, Long l11, String text2, String text22, String text3, String text4, SourceEntity sourceEntity) {
        startProductDetailWithTargetUrl(activity, String.valueOf(l11), text2, text22, text3, text4, sourceEntity);
    }

    public static void startHmProductDetail(String text2, String text22, Context context, Bundle bundle) {
    }

    public static void startProductDetail(Activity activity, Bundle bundle, int index) {
        if (activity == null || bundle == null) {
            return;
        }
        startProductDetailForResult(activity, bundle, index);
    }

    public static void startProductDetailFeeds(Context context, Bundle bundle, Bundle bundle2) {
        startProductDetail(context, bundle, bundle2);
    }

    public static void startProductDetailForResult(Activity activity, Bundle bundle, int index) {
        String text2 = isUsePlugin() ? "productdetail" : HOST_PRODUCTDETAIL_DEGRADE;
        String config = JDMobileConfig.getInstance().getConfig("JDProductdetail", "isCanOpenPopPD", "enable", "true");
        handleShieldPopPd(activity, bundle, config);
        if (bundle != null && TextUtils.equals(bundle.getString("isPDPop"), "1") && TextUtils.equals("true", config)) {
            text2 = HOST_PRODUCTDETAIL_POP;
        }
        onStartNavigate(bundle);
        DeepLinkDispatch.startActivityForResult(activity, new DeepLinkUri.Builder().scheme("jingdong").host(text2).toString(), bundle, index);
        onEndNavigate(bundle);
    }

    public static void startProductDetailWithTargetUrl(Activity activity, String text2, String text22, String text3, String text4, String text5, SourceEntity sourceEntity) {
        startProductDetailWithTargetUrl(activity, text2, text22, text3, text4, text5, null, sourceEntity);
    }

    public static void startProductDetail(Activity activity, Long l11, String text2, String text22, String text3, SourceEntity sourceEntity) {
        startProductDetail(activity, String.valueOf(l11), text2, text22, text3, sourceEntity);
    }

    public static void startProductDetailWithTargetUrl(Activity activity, String text2, String text22, String text3, String text4, String text5, String text6, SourceEntity sourceEntity) {
        if (activity == null || TextUtils.isEmpty(text2)) {
            return;
        }
        startProductDetail(activity, BundleBuilder.from(text2).imageTitlePrice(text3, text22, text4).targetUrl(text5).searchParam(text6).sourceEntity(sourceEntity).build());
    }

    public static void startProductDetail(Activity activity, String text2, SourceEntity sourceEntity) {
        startProductDetail(activity, BundleBuilder.from(text2).sourceEntity(sourceEntity).build());
    }

    public static void startProductDetail(Activity activity, String text2, String text22, String text3, String text4, SourceEntity sourceEntity) {
        startProductDetailWithTargetUrl(activity, text2, text22, text3, text4, null, null, sourceEntity);
    }

    public static void startProductDetail(Context context, long value, String text2, String text22, String text3, SourceEntity sourceEntity) {
        startProductDetail(context, value, text2, text22, text3, null, sourceEntity);
    }

    public static void startProductDetail(Context context, long value, String text2, String text22, String text3, String text4, SourceEntity sourceEntity) {
        startProductDetail(context, value, text2, text22, text3, text4, false, sourceEntity);
    }

    public static void startProductDetail(Context context, long value, String text2, String text22, String text3, String text4, String text5, SourceEntity sourceEntity) {
        startProductDetail(context, BundleBuilder.from(value).imageTitlePrice(text22, text2, text3).targetUrl(text4).searchParam(text5).sourceEntity(sourceEntity).build());
    }

    public static void startProductDetail(Context context, long value, String text2, String text22, String text3, String text4, boolean flag, SourceEntity sourceEntity) {
        startProductDetail(context, BundleBuilder.from(value).imageTitlePrice(text22, text2, text3).targetUrl(text4).sourceEntity(sourceEntity).fromCar(flag).build());
    }

    public static void startProductDetail(Context context, Bundle bundle) {
        String text2 = isUsePlugin() ? "productdetail" : HOST_PRODUCTDETAIL_DEGRADE;
        if (bundle != null) {
            bundle.putString("pdPageStartTime", "" + System.currentTimeMillis());
        }
        String config = JDMobileConfig.getInstance().getConfig("JDProductdetail", "isCanOpenPopPD", "enable", "true");
        handleShieldPopPd(context, bundle, config);
        handleExtraObject(bundle);
        if (bundle != null && TextUtils.equals(bundle.getString("isPDPop"), "1") && TextUtils.equals("true", config)) {
            text2 = HOST_PRODUCTDETAIL_POP;
        }
        onStartNavigate(bundle);
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(text2).toString(), bundle);
        onEndNavigate(bundle);
    }

    public static void startProductDetail(Context context, Bundle bundle, Bundle bundle2) {
        String text2 = isUsePlugin() ? "productdetail" : HOST_PRODUCTDETAIL_DEGRADE;
        String config = JDMobileConfig.getInstance().getConfig("JDProductdetail", "isCanOpenPopPD", "enable", "true");
        handleShieldPopPd(context, bundle, config);
        if (bundle != null && TextUtils.equals(bundle.getString("isPDPop"), "1") && TextUtils.equals("true", config)) {
            text2 = HOST_PRODUCTDETAIL_POP;
        }
        onStartNavigate(bundle);
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(text2).toString(), bundle, bundle2);
        onEndNavigate(bundle);
    }

    public static void startProductDetail(Context context, Long l11, String text2, SourceEntity sourceEntity) {
        if (context == null || l11 == null) {
            return;
        }
        startProductDetail(context, BundleBuilder.from(l11.longValue()).imageTitlePrice(null, text2, null).sourceEntity(sourceEntity).build());
    }
}
