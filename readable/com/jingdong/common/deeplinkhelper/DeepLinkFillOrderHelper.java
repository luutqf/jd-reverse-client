package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.app.mall.bundle.settlementlib.taro.SettlementTaroHelper;
import com.jingdong.app.mall.bundle.styleinfoview.LibPdStyleInfoViewUtils;
import com.jingdong.app.mall.bundle.styleinfoview.callback.listener.LibPdStyleInfoCallBackListener;
import com.jingdong.app.mall.bundle.styleinfoview.callback.listener.LibPdStylePublicKey;
import com.jingdong.common.entity.cart.SubmitOrderProductInfo;
import com.jingdong.common.entity.settlement.FillOrder;
import com.jingdong.common.entity.settlement.NewFillOrderConstant;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.common.unification.router.CallBackListener;
import com.jingdong.common.unification.router.JDRouter;
import com.jingdong.common.utils.ABTestUtils;
import com.jingdong.common.utils.CartDraUtil;
import com.jingdong.common.utils.CmsHotSkuHelper;
import com.jingdong.jdsdk.constant.CartConstant;
import com.jingdong.sdk.jdtoast.ToastUtils;
import com.jingdong.sdk.oklog.OKLog;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkFillOrderHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`FROM_KEY`、`FROM_SHOPPINGCART`、`IDX_GOODS`、`LAYER_FLAG_COMPONENT`、`LAYER_FLAG_SUPPORT_COLOR_SIZE`、`LAYER_FLAG_SUPPORT_GIVEGIFTS`、`LIVE_SOURCE_PT_KEY`、`ORDERTYPE_KEY`、`SKU_SOURCE_GIVEGIFTS`、`SKU_SOURCE_KEY`、`SOURCETYPE_JD170`、`SOURCETYPE_KEY`。
 *
 * <h3>成员方法（35 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>create</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>put</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>toURL</code></td><td>0</td></tr>
 * <tr><td>4</td><td>private</td><td><code>addStartStcTime</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>creatFillOrderBundle</code></td><td>19</td></tr>
 * <tr><td>6</td><td>private</td><td><code>dealBundle</code></td><td>1</td></tr>
 * <tr><td>7</td><td>private</td><td><code>getCartStr</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getFillOrderURL</code></td><td>4</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getOrderType</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>openFillOrderFromCart</code></td><td>8</td></tr>
 * <tr><td>11</td><td>public</td><td><code>shouldUseDialogAware</code></td><td>2</td></tr>
 * <tr><td>12</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>startCompleteOrderListActivity</code></td><td>2</td></tr>
 * <tr><td>14</td><td>public</td><td><code>startCompleteorderactivity</code></td><td>2</td></tr>
 * <tr><td>15</td><td>public</td><td><code>startFillOrder</code></td><td>2</td></tr>
 * <tr><td>16</td><td>public</td><td><code>callBack</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>startPopupFillOrder</code></td><td>10</td></tr>
 * <tr><td>18</td><td>public</td><td><code>startFillOrder</code></td><td>3</td></tr>
 * <tr><td>19</td><td>public</td><td><code>startFillOrder</code></td><td>4</td></tr>
 * <tr><td>20</td><td>public</td><td><code>startFillOrder</code></td><td>11</td></tr>
 * <tr><td>21</td><td>public</td><td><code>startFillOrder</code></td><td>12</td></tr>
 * <tr><td>22</td><td>public</td><td><code>startFillOrder</code></td><td>5</td></tr>
 * <tr><td>23</td><td>public</td><td><code>startFillOrder</code></td><td>6</td></tr>
 * <tr><td>24</td><td>public</td><td><code>startFillOrder</code></td><td>19</td></tr>
 * <tr><td>25</td><td>public</td><td><code>startFillOrder</code></td><td>20</td></tr>
 * <tr><td>26</td><td>public</td><td><code>startFillOrder</code></td><td>11</td></tr>
 * <tr><td>27</td><td>public</td><td><code>startFillOrder</code></td><td>12</td></tr>
 * <tr><td>28</td><td>public</td><td><code>startFillOrder</code></td><td>12</td></tr>
 * <tr><td>29</td><td>public</td><td><code>startFillOrder</code></td><td>6</td></tr>
 * <tr><td>30</td><td>public</td><td><code>startFillOrder</code></td><td>7</td></tr>
 * <tr><td>31</td><td>public</td><td><code>startFillOrder</code></td><td>7</td></tr>
 * <tr><td>32</td><td>public</td><td><code>startFillOrder</code></td><td>8</td></tr>
 * <tr><td>33</td><td>public</td><td><code>startFillOrder</code></td><td>9</td></tr>
 * <tr><td>34</td><td>public</td><td><code>startFillOrder</code></td><td>10</td></tr>
 * <tr><td>35</td><td>public</td><td><code>startFillOrder</code></td><td>9</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkFillOrderHelper {
    public static final String FROM_KEY = "fromKey";
    public static final String FROM_SHOPPINGCART = "fromShoppingCart";
    public static final String IDX_GOODS = "idxGoods";
    public static final String LAYER_FLAG_COMPONENT = "layerFlagComponent";
    public static final String LAYER_FLAG_SUPPORT_COLOR_SIZE = "1";
    public static final String LAYER_FLAG_SUPPORT_GIVEGIFTS = "1";
    public static final String LIVE_SOURCE_PT_KEY = "liveSourcePt";
    public static final String ORDERTYPE_KEY = "orderType";
    public static final int SKU_SOURCE_GIVEGIFTS = 127;
    public static final String SKU_SOURCE_KEY = "skuSource";
    public static final int SOURCETYPE_JD170 = 101;
    public static final String SOURCETYPE_KEY = "sourceType";
    public static final int SOURCETYPE_OPENAPP = 100;
    public static final int SOURCETYPE_ORDERLIST = 3;
    public static final int SOURCETYPE_PRODUCTDETAIL = 2;
    public static final int SOURCETYPE_SHOPPINGCART = 1;
    public static final String SOURCE_KEY = "source";
    public static final String SOURCE_SHORT_CHECKOUT_GIVEGIFTS = "shortCheckoutGiveGifts";
    private static final String TAG = "DeepLinkFillOrderHelper";
    public static final String WAREID_KEY = "wareId";
    public static final String WARENUM_KEY = "wareNum";

    /* JADX INFO: renamed from: com.jingdong.common.deeplinkhelper.DeepLinkFillOrderHelper$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$jingdong$common$entity$settlement$FillOrder;

        static {
            int[] iArr = new int[FillOrder.values().length];
            $SwitchMap$com$jingdong$common$entity$settlement$FillOrder = iArr;
            try {
                iArr[FillOrder.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$jingdong$common$entity$settlement$FillOrder[FillOrder.JDWORLDWIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$jingdong$common$entity$settlement$FillOrder[FillOrder.GIFTCARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$jingdong$common$entity$settlement$FillOrder[FillOrder.GIFTBUY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$jingdong$common$entity$settlement$FillOrder[FillOrder.PRESALE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$jingdong$common$entity$settlement$FillOrder[FillOrder.LOUSBUY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$jingdong$common$entity$settlement$FillOrder[FillOrder.ISREGULARBUY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$jingdong$common$entity$settlement$FillOrder[FillOrder.JDWORLDWIDE_LOUSBUY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$jingdong$common$entity$settlement$FillOrder[FillOrder.JDWORLDWIDE_PRESALE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public static class Builder {
        final String SCHEME = "router://JDCheckoutModule/show?";
        final StringBuilder builder = new StringBuilder("router://JDCheckoutModule/show?");
        private boolean isFirst = true;

        public static Builder create() {
            return new Builder();
        }

        public Builder put(String text2, Object obj) {
            if (!this.isFirst) {
                this.builder.append(ContainerUtils.FIELD_DELIMITER);
            }
            this.isFirst = false;
            this.builder.append(text2 + ContainerUtils.KEY_VALUE_DELIMITER + obj);
            return this;
        }

        public String toURL() {
            if (OKLog.D) {
                OKLog.d(DeepLinkFillOrderHelper.TAG, "结算JDRouterURL：" + this.builder.toString());
            }
            return this.builder.toString();
        }
    }

    private static void addStartStcTime(Bundle bundle) {
        if (bundle != null) {
            bundle.putString(CartDraUtil.EXTRA_STC, String.valueOf(System.currentTimeMillis()));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x0093  */
    /* JADX WARN: Code duplicated, block: B:22:0x009c  */
    public static Bundle creatFillOrderBundle(String text2, int index, String text22, int index12, String text3, String text4, ArrayList<String> arrayList, ArrayList<String> arrayList2, int index13, int index14, int index15, String text5, int index16, long value, String text6, FillOrder fillOrder, int index17, int index18, Bundle bundle) {
        String string;
        Bundle bundle2 = new Bundle();
        bundle2.putInt("sourceType", index17);
        bundle2.putBoolean("fromDeepLink", true);
        bundle2.putString("wareId", text2);
        bundle2.putInt("wareNum", index);
        bundle2.putString("cartStr", text22);
        if (!TextUtils.isEmpty(text4)) {
            bundle2.putString(CartConstant.KEY_DELIVERYID, text4);
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            bundle2.putStringArrayList("3cGiftPoolsId", arrayList);
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            bundle2.putStringArrayList("ybList", arrayList2);
        }
        bundle2.putInt(SKU_SOURCE_KEY, index18);
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        switch (AnonymousClass2.$SwitchMap$com$jingdong$common$entity$settlement$FillOrder[fillOrder.ordinal()]) {
            case 2:
                bundle2.putBoolean("isSpecial", true);
                return bundle2;
            case 3:
                bundle2.putBoolean("solidCard", true);
                return bundle2;
            case 4:
                bundle2.putBoolean("giftBuy", true);
                bundle2.putInt(NewFillOrderConstant.GIFT_COUNT, index);
                return bundle2;
            case 5:
                bundle2.putBoolean(NewFillOrderConstant.INTENT_EXTRA_IS_PRESALE, true);
                if (TextUtils.isEmpty(text22)) {
                    string = getCartStr(text2, index).toString();
                } else {
                    string = text22;
                }
                bundle2.putString(NewFillOrderConstant.INTENT_EXTRA_PRESALE_PRODUCT_ID, string);
                return bundle2;
            case 6:
                bundle2.putBoolean("isIousBuy", true);
                bundle2.putInt("baiTiaoNum", index12);
                bundle2.putString(NewFillOrderConstant.RATE, text3);
                return bundle2;
            case 7:
                bundle2.putBoolean("isRegularBuy", true);
                bundle2.putInt("sendCycle", index13);
                bundle2.putInt("sectionNum", index14);
                bundle2.putInt("buyNum", index15);
                bundle2.putString("isTimeOrder", text5);
                bundle2.putInt("buyRate", index16);
                bundle2.putLong("startDate", value);
                bundle2.putString("promiseMsg", text6);
                return bundle2;
            case 8:
                bundle2.putBoolean("isSpecial", true);
                bundle2.putBoolean("isIousBuy", true);
                bundle2.putInt("baiTiaoNum", index12);
                bundle2.putString(NewFillOrderConstant.RATE, text3);
                bundle2.putBoolean("isSpecial", true);
                return bundle2;
            case 9:
                bundle2.putBoolean("isSpecialPresale", true);
                bundle2.putBoolean("isSpecial", true);
                bundle2.putBoolean(NewFillOrderConstant.INTENT_EXTRA_IS_PRESALE, true);
                if (TextUtils.isEmpty(text22)) {
                    string = getCartStr(text2, index).toString();
                } else {
                    string = text22;
                }
                bundle2.putString(NewFillOrderConstant.INTENT_EXTRA_PRESALE_PRODUCT_ID, string);
                return bundle2;
            default:
                return bundle2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0060  */
    /* JADX WARN: Code duplicated, block: B:27:0x0082  */
    /* JADX WARN: Switch 'out' block B:22:0x0060 for B:18:0x004f already processed. Defaulting to fallback option. */
    private static void dealBundle(Bundle bundle) {
        String string;
        if (FROM_SHOPPINGCART.equals(bundle.getString(FROM_KEY)) || bundle.getBoolean("isFromCart")) {
            bundle.putBoolean("fromDeepLink", false);
        } else {
            bundle.putBoolean("fromDeepLink", true);
        }
        String string2 = bundle.getString("wareId");
        int index = bundle.getInt("wareNum");
        int index12 = bundle.getInt("orderType");
        if (index12 != 8) {
            if (index12 != 1) {
                if (index12 == 2) {
                    bundle.putBoolean("solidCard", true);
                    return;
                }
                if (index12 == 3) {
                    bundle.putBoolean("giftBuy", true);
                    bundle.putInt(NewFillOrderConstant.GIFT_COUNT, index);
                    return;
                }
                if (index12 != 4) {
                    switch (index12) {
                        case 100:
                            break;
                        case 101:
                            break;
                        case 102:
                            bundle.putBoolean("isSpecialPresale", true);
                            bundle.putBoolean("isSpecial", true);
                            bundle.putBoolean(NewFillOrderConstant.INTENT_EXTRA_IS_PRESALE, true);
                            string = bundle.getString("cartStr");
                            if (TextUtils.isEmpty(string)) {
                                string = getCartStr(string2, index).toString();
                            }
                            break;
                        default:
                            return;
                    }
                }
                bundle.putBoolean(NewFillOrderConstant.INTENT_EXTRA_IS_PRESALE, true);
                string = bundle.getString("cartStr");
                if (TextUtils.isEmpty(string)) {
                    string = getCartStr(string2, index).toString();
                }
            }
            bundle.putBoolean("isSpecial", true);
            return;
        }
        bundle.putBoolean("isSpecialPresale", true);
        bundle.putBoolean("isSpecial", true);
        bundle.putBoolean(NewFillOrderConstant.INTENT_EXTRA_IS_PRESALE, true);
        string = bundle.getString("cartStr");
        if (TextUtils.isEmpty(string)) {
            string = getCartStr(string2, index).toString();
        }
        bundle.putString(NewFillOrderConstant.INTENT_EXTRA_PRESALE_PRODUCT_ID, string);
    }

    private static JSONObject getCartStr(String text2, int index) {
        JSONObject json2 = new JSONObject();
        JSONArray jsonArray = new JSONArray();
        try {
            JSONObject json22 = new JSONObject();
            json22.put("Id", text2);
            json22.put("num", index + "");
            jsonArray.put(json22);
            json2.put(CartConstant.KEY_THE_SKUS, jsonArray);
        } catch (JSONException error11) {
            OKLog.e(TAG, error11);
        }
        return json2;
    }

    public static String getFillOrderURL(String text2, int index, FillOrder fillOrder, int index12) {
        return Builder.create().put("wareId", text2).put("wareNum", Integer.valueOf(index)).put("orderType", Integer.valueOf(getOrderType(fillOrder))).put("sourceType", Integer.valueOf(index12)).toURL();
    }

    public static int getOrderType(FillOrder fillOrder) {
        switch (AnonymousClass2.$SwitchMap$com$jingdong$common$entity$settlement$FillOrder[fillOrder.ordinal()]) {
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            case 7:
                return 6;
            case 8:
                return 7;
            case 9:
                return 8;
            default:
                return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$shouldUseDialogAware$0(boolean flag, Context context, Bundle bundle) {
        String text2;
        if (ABTestUtils.shouldUseDialogAware("settlement")) {
            text2 = flag ? DeepLinkCommonHelper.HOST_POPUPNEWFILLORDER_FOLD_ACTIVITY : DeepLinkCommonHelper.HOST_NEWFILLORDER_FOLD_ACTIVITY;
        } else {
            text2 = flag ? DeepLinkCommonHelper.HOST_POPUPNEWFILLORDER_ACTIVITY : DeepLinkCommonHelper.HOST_NEWFILLORDER_ACTIVITY;
        }
        DeepLinkCommonHelper.startActivityDirect(context, text2, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startFillOrder$1(Context context, Bundle bundle, int index) {
        if (ABTestUtils.shouldUseDialogAware("settlement")) {
            DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_NEWFILLORDER_FOLD_ACTIVITY, bundle);
        } else {
            DeepLinkCommonHelper.startActivity(context, DeepLinkCommonHelper.HOST_NEWFILLORDER_ACTIVITY, bundle, true, index, false, "");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startFillOrder$2(Context context, Bundle bundle) {
        DeepLinkCommonHelper.startActivityDirect(context, ABTestUtils.shouldUseDialogAware("settlement") ? DeepLinkCommonHelper.HOST_NEWFILLORDER_FOLD_ACTIVITY : DeepLinkCommonHelper.HOST_NEWFILLORDER_ACTIVITY, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startFillOrder$3(boolean flag, Context context, Bundle bundle) {
        String text2;
        if (ABTestUtils.shouldUseDialogAware("settlement")) {
            text2 = flag ? DeepLinkCommonHelper.HOST_POPUPNEWFILLORDER_FOLD_ACTIVITY : DeepLinkCommonHelper.HOST_NEWFILLORDER_FOLD_ACTIVITY;
        } else {
            text2 = flag ? DeepLinkCommonHelper.HOST_POPUPNEWFILLORDER_ACTIVITY : DeepLinkCommonHelper.HOST_NEWFILLORDER_ACTIVITY;
        }
        DeepLinkCommonHelper.startActivityDirect(context, text2, bundle);
    }

    public static void openFillOrderFromCart(Context context, SubmitOrderProductInfo submitOrderProductInfo, String text2, String text22, int index, boolean flag, int index12, CallBackListener callBackListener) throws Exception {
        JDRouter.build(context, Builder.create().put("cartAllSelectedSkuids", text2).put("OTCSkuList", text22).put("otcSkuNum", Integer.valueOf(index)).put("orderType", Integer.valueOf(flag ? 1 : 0)).put("sourceType", Integer.valueOf(index12)).put(FROM_KEY, FROM_SHOPPINGCART).toURL()).extraObject(NewFillOrderConstant.INTENT_EXTRA_SELECTED_CART, submitOrderProductInfo).callBackListener(callBackListener).open();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void shouldUseDialogAware(final Context context, final Bundle bundle) {
        if (context == null) {
            return;
        }
        final boolean flag = false;
        if (bundle != null && bundle.getBoolean("isPopupOrder", false)) {
            flag = true;
        }
        addStartStcTime(bundle);
        SettlementTaroHelper.startFillOrderTaroPage(context, bundle, new Runnable() { // from class: com.jingdong.common.deeplinkhelper.e
            @Override // java.lang.Runnable
            public final void run() {
                DeepLinkFillOrderHelper.lambda$shouldUseDialogAware$0(flag, context, bundle);
            }
        });
    }

    public static void startCompleteOrderListActivity(Context context, Bundle bundle) {
        if (SettlementTaroHelper.startCompleteOrderTaroPage(context, bundle)) {
            return;
        }
        DeepLinkCommonHelper.startActivityDirect(context, ABTestUtils.shouldUseDialogAware("settlement") ? DeepLinkCommonHelper.HOST_COMPLETE_ORDER_LIST_FOLD_ACTIVITY : DeepLinkCommonHelper.HOST_COMPLETE_ORDER_LIST_ACTIVITY, bundle);
    }

    @Deprecated
    public static void startCompleteorderactivity(Context context, Bundle bundle) {
        DeepLinkOrderCenterHelper.startOrderList(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void startFillOrder(final Context context, final Bundle bundle) {
        String string;
        String string2;
        String text2;
        String text22;
        if (bundle != null) {
            dealBundle(bundle);
        }
        if (bundle != null && bundle.containsKey(LAYER_FLAG_COMPONENT) && "1".equals(bundle.getString(LAYER_FLAG_COMPONENT))) {
            String config = JDMobileConfig.getInstance().getConfig(CmsHotSkuHelper.JDMOBILECONFIG_NAMESPACE, "jdLibLayerFlagComponent", "openAShortLayer", "0");
            boolean flag = bundle.getBoolean("isPopupOrder", false);
            if (TextUtils.equals("1", config) && flag && (context instanceof IMyActivity)) {
                String string3 = bundle.getString("wareId");
                if (bundle.getInt(SKU_SOURCE_KEY, 0) == 127) {
                    bundle.putString("fromGivePresentFloor", "1");
                    text2 = "";
                    text22 = SOURCE_SHORT_CHECKOUT_GIVEGIFTS;
                } else {
                    if (bundle.containsKey("source")) {
                        string2 = bundle.getString("source");
                        string = bundle.getString("source");
                    } else {
                        string = IDX_GOODS;
                        string2 = string;
                    }
                    if (IDX_GOODS.equals(string2)) {
                        bundle.putString(IDX_GOODS, "1");
                    }
                    text2 = string;
                    text22 = string2;
                }
                new LibPdStyleInfoViewUtils((IMyActivity) context).openAShortLayer(string3, text22, text2, bundle, new LibPdStyleInfoCallBackListener() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkFillOrderHelper.1
                    @Override // com.jingdong.app.mall.bundle.styleinfoview.callback.listener.LibPdStyleInfoCallBackListener
                    public void callBack(Object obj) {
                        if (LibPdStylePublicKey.CALLBACK_NET_ERROR_FIRST.equals(obj)) {
                            if (!TextUtils.equals("0", JDMobileConfig.getInstance().getConfig(CmsHotSkuHelper.JDMOBILECONFIG_NAMESPACE, "jdLibLayerErrorTips", "openErrorTips", "0"))) {
                                DeepLinkFillOrderHelper.shouldUseDialogAware(context, bundle);
                            } else {
                                Context context2 = context;
                                ToastUtils.showToastInCenter(context2, context2.getString(r30.a.field66869));
                            }
                        }
                    }
                });
                return;
            }
        }
        shouldUseDialogAware(context, bundle);
    }

    public static void startPopupFillOrder(Context context, String text2, int index, String text22, ArrayList<String> arrayList, ArrayList<String> arrayList2, FillOrder fillOrder, int index12, int index13, Bundle bundle) {
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        bundle2.putBoolean("isPopupOrder", true);
        startFillOrder(context, text2, index, "", 0, "", text22, arrayList, arrayList2, 0, 0, 0, "", 0, 0L, "", fillOrder, index12, index13, bundle2);
    }

    public static void startFillOrder(final Context context, final Bundle bundle, final int index) {
        if (bundle != null) {
            dealBundle(bundle);
        }
        addStartStcTime(bundle);
        SettlementTaroHelper.startFillOrderTaroPage(context, bundle, new Runnable() { // from class: com.jingdong.common.deeplinkhelper.c
            @Override // java.lang.Runnable
            public final void run() {
                DeepLinkFillOrderHelper.lambda$startFillOrder$1(context, bundle, index);
            }
        });
    }

    public static void startFillOrder(Context context, String text2, int index, int index12) {
        startFillOrder(context, text2, index, FillOrder.NORMAL, index12);
    }

    public static void startFillOrder(Context context, String text2, int index, int index12, int index13, String text22, int index14, long value, String text3, FillOrder fillOrder, int index15) {
        startFillOrder(context, text2, 0, "", 0, "", "", null, null, index, index12, index13, text22, index14, value, text3, fillOrder, index15, 0);
    }

    public static void startFillOrder(Context context, String text2, int index, int index12, int index13, String text22, int index14, long value, String text3, FillOrder fillOrder, int index15, Bundle bundle) {
        startFillOrder(context, text2, 0, "", 0, "", "", null, null, index, index12, index13, text22, index14, value, text3, fillOrder, index15, 0, bundle);
    }

    public static void startFillOrder(Context context, String text2, int index, FillOrder fillOrder, int index12) {
        startFillOrder(context, text2, index, "", fillOrder, index12);
    }

    public static void startFillOrder(Context context, String text2, int index, FillOrder fillOrder, int index12, Bundle bundle) {
        startFillOrder(context, text2, index, "", fillOrder, index12, bundle);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:18:0x008f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0098  */
    public static void startFillOrder(final Context context, String text2, int index, String text22, int index12, String text3, String text4, ArrayList<String> arrayList, ArrayList<String> arrayList2, int index13, int index14, int index15, String text5, int index16, long value, String text6, FillOrder fillOrder, int index17, int index18) {
        String string;
        final Bundle bundle = new Bundle();
        bundle.putInt("sourceType", index17);
        bundle.putBoolean("fromDeepLink", true);
        bundle.putString("wareId", text2);
        bundle.putInt("wareNum", index);
        bundle.putString("cartStr", text22);
        if (!TextUtils.isEmpty(text4)) {
            bundle.putString(CartConstant.KEY_DELIVERYID, text4);
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            bundle.putStringArrayList("3cGiftPoolsId", arrayList);
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            bundle.putStringArrayList("ybList", arrayList2);
        }
        bundle.putInt(SKU_SOURCE_KEY, index18);
        switch (AnonymousClass2.$SwitchMap$com$jingdong$common$entity$settlement$FillOrder[fillOrder.ordinal()]) {
            case 2:
                bundle.putBoolean("isSpecial", true);
                break;
            case 3:
                bundle.putBoolean("solidCard", true);
                break;
            case 4:
                bundle.putBoolean("giftBuy", true);
                bundle.putInt(NewFillOrderConstant.GIFT_COUNT, index);
                break;
            case 5:
                bundle.putBoolean(NewFillOrderConstant.INTENT_EXTRA_IS_PRESALE, true);
                if (TextUtils.isEmpty(text22)) {
                    string = getCartStr(text2, index).toString();
                } else {
                    string = text22;
                }
                bundle.putString(NewFillOrderConstant.INTENT_EXTRA_PRESALE_PRODUCT_ID, string);
                break;
            case 6:
                bundle.putBoolean("isIousBuy", true);
                bundle.putInt("baiTiaoNum", index12);
                bundle.putString(NewFillOrderConstant.RATE, text3);
                break;
            case 7:
                bundle.putBoolean("isRegularBuy", true);
                bundle.putInt("sendCycle", index13);
                bundle.putInt("sectionNum", index14);
                bundle.putInt("buyNum", index15);
                bundle.putString("isTimeOrder", text5);
                bundle.putInt("buyRate", index16);
                bundle.putLong("startDate", value);
                bundle.putString("promiseMsg", text6);
                break;
            case 8:
                bundle.putBoolean("isSpecial", true);
                bundle.putBoolean("isIousBuy", true);
                bundle.putInt("baiTiaoNum", index12);
                bundle.putString(NewFillOrderConstant.RATE, text3);
                bundle.putBoolean("isSpecial", true);
                break;
            case 9:
                bundle.putBoolean("isSpecialPresale", true);
                bundle.putBoolean("isSpecial", true);
                bundle.putBoolean(NewFillOrderConstant.INTENT_EXTRA_IS_PRESALE, true);
                if (TextUtils.isEmpty(text22)) {
                    string = getCartStr(text2, index).toString();
                } else {
                    string = text22;
                }
                bundle.putString(NewFillOrderConstant.INTENT_EXTRA_PRESALE_PRODUCT_ID, string);
                break;
        }
        addStartStcTime(bundle);
        SettlementTaroHelper.startFillOrderTaroPage(context, bundle, new Runnable() { // from class: com.jingdong.common.deeplinkhelper.d
            @Override // java.lang.Runnable
            public final void run() {
                DeepLinkFillOrderHelper.lambda$startFillOrder$2(context, bundle);
            }
        });
    }

    public static void startFillOrder(final Context context, String text2, int index, String text22, int index12, String text3, String text4, ArrayList<String> arrayList, ArrayList<String> arrayList2, int index13, int index14, int index15, String text5, int index16, long value, String text6, FillOrder fillOrder, int index17, int index18, Bundle bundle) {
        final Bundle bundleCreatFillOrderBundle = creatFillOrderBundle(text2, index, text22, index12, text3, text4, arrayList, arrayList2, index13, index14, index15, text5, index16, value, text6, fillOrder, index17, index18, bundle);
        final boolean flag = false;
        if (bundle != null && bundle.getBoolean("isPopupOrder", false)) {
            flag = true;
        }
        addStartStcTime(bundleCreatFillOrderBundle);
        SettlementTaroHelper.startFillOrderTaroPage(context, bundleCreatFillOrderBundle, new Runnable() { // from class: com.jingdong.common.deeplinkhelper.b
            @Override // java.lang.Runnable
            public final void run() {
                DeepLinkFillOrderHelper.lambda$startFillOrder$3(flag, context, bundleCreatFillOrderBundle);
            }
        });
    }

    public static void startFillOrder(Context context, String text2, int index, String text22, int index12, String text3, String text4, ArrayList<String> arrayList, ArrayList<String> arrayList2, FillOrder fillOrder, int index13) {
        startFillOrder(context, text2, index, text22, index12, text3, text4, arrayList, arrayList2, 0, 0, 0, "", 0, 0L, "", fillOrder, index13, 0);
    }

    public static void startFillOrder(Context context, String text2, int index, String text22, int index12, String text3, String text4, ArrayList<String> arrayList, ArrayList<String> arrayList2, FillOrder fillOrder, int index13, Bundle bundle) {
        startFillOrder(context, text2, index, text22, index12, text3, text4, arrayList, arrayList2, 0, 0, 0, "", 0, 0L, "", fillOrder, index13, 0, bundle);
    }

    @Deprecated
    public static void startFillOrder(Context context, String text2, int index, String text22, int index12, String text3, String text4, ArrayList<String> arrayList, ArrayList<String> arrayList2, String text5, FillOrder fillOrder, int index13) {
        startFillOrder(context, text2, index, text22, index12, text3, text4, arrayList, arrayList2, fillOrder, index13);
    }

    public static void startFillOrder(Context context, String text2, int index, String text22, FillOrder fillOrder, int index12) {
        startFillOrder(context, text2, index, text22, 0, "", "", (ArrayList<String>) null, (ArrayList<String>) null, fillOrder, index12);
    }

    public static void startFillOrder(Context context, String text2, int index, String text22, FillOrder fillOrder, int index12, Bundle bundle) {
        startFillOrder(context, text2, index, text22, 0, "", "", (ArrayList<String>) null, (ArrayList<String>) null, fillOrder, index12, bundle);
    }

    @Deprecated
    public static void startFillOrder(Context context, String text2, int index, String text22, ArrayList<String> arrayList, FillOrder fillOrder, int index12) {
        startFillOrder(context, text2, index, "", 0, "", text22, arrayList, (ArrayList<String>) null, fillOrder, index12);
    }

    public static void startFillOrder(Context context, String text2, int index, String text22, ArrayList<String> arrayList, ArrayList<String> arrayList2, FillOrder fillOrder, int index12) {
        startFillOrder(context, text2, index, "", 0, "", text22, arrayList, arrayList2, fillOrder, index12);
    }

    public static void startFillOrder(Context context, String text2, int index, String text22, ArrayList<String> arrayList, ArrayList<String> arrayList2, FillOrder fillOrder, int index12, int index13) {
        startFillOrder(context, text2, index, "", 0, "", text22, arrayList, arrayList2, 0, 0, 0, "", 0, 0L, "", fillOrder, index12, index13);
    }

    public static void startFillOrder(Context context, String text2, int index, String text22, ArrayList<String> arrayList, ArrayList<String> arrayList2, FillOrder fillOrder, int index12, int index13, Bundle bundle) {
        startFillOrder(context, text2, index, "", 0, "", text22, arrayList, arrayList2, 0, 0, 0, "", 0, 0L, "", fillOrder, index12, index13, bundle);
    }

    public static void startFillOrder(Context context, String text2, int index, String text22, ArrayList<String> arrayList, ArrayList<String> arrayList2, FillOrder fillOrder, int index12, Bundle bundle) {
        startFillOrder(context, text2, index, "", 0, "", text22, arrayList, arrayList2, fillOrder, index12, bundle);
    }
}
