package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.jd.cashier.app.jdlibcutter.protocol.pair.PairKey;
import com.jingdong.app.mall.bundle.jdmap.JDMapManager;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.app.mall.bundle.taromodule.TaroInitializer;
import com.jingdong.aura.provided.api.AuraInstallRequest;
import com.jingdong.common.BaseActivity;
import com.jingdong.common.accessibility.CheckAccessibilityService;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.common.jump.JumpUtil;
import com.jingdong.common.lbs.jdlocation.JDLocation;
import com.jingdong.common.lbs.jdlocation.JDLocationOption;
import com.jingdong.common.lbs.jdlocation.JDLocationSDK;
import com.jingdong.common.login.ILogin;
import com.jingdong.common.ordercenter.CircuitBreaker;
import com.jingdong.common.ordercenter.OrderCenterCommonWebViewPlugin;
import com.jingdong.common.ordercenter.OrderJumpToWebUtil;
import com.jingdong.common.ordercenter.OrderLibCommonJDWebViewDialog;
import com.jingdong.common.ordercenter.OrderPreLoadTaroUtil;
import com.jingdong.common.promotelogin.PromoteChannelInfo;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;
import com.wangyin.payment.jdpaysdk.tn.TNConstants;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkOrderCenterHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`COMMON_PAGE_CODE`、`ORDER_COMMON_ACTIVITY_TARO`、`ORDER_DETAIL_ACTIVITY_TARO`、`ORDER_LIST_ACTIVITY_TARO`、`TARO_ORDER_CANCEL_SUCCESS_PAGE_CODE`、`TARO_ORDER_CANCEL_VIEW_PAGE_CODE`、`TARO_ORDER_CONFIRM_SUCCESS_PAGE_CODE`、`TARO_ORDER_DETAIL_PAGE_CODE`、`TARO_ORDER_EDIT_PAGE_CODE`、`TARO_ORDER_LIST_PAGE_CODE`、`TARO_ORDER_MULTI_PACKAGE_PAGE_CODE`、`TARO_ORDER_OFTEN_BUY_PAGE_CODE`。
 *
 * <h3>成员方法（110 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>appendUrlParam</code></td><td>3</td></tr>
 * <tr><td>2</td><td>private</td><td><code>bundleToJson</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getActivityFullNameByPageCode</code></td><td>1</td></tr>
 * <tr><td>4</td><td>private</td><td><code>getBundle</code></td><td>1</td></tr>
 * <tr><td>5</td><td>private</td><td><code>getBundleParam</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getCircuitBreaker</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getDraSceneBizTypeByTaroPageCode</code></td><td>1</td></tr>
 * <tr><td>8</td><td>private</td><td><code>isCanJumpToCommonWeb</code></td><td>1</td></tr>
 * <tr><td>9</td><td>private</td><td><code>isCanJumpToTaroDetail</code></td><td>1</td></tr>
 * <tr><td>10</td><td>private</td><td><code>isCanJumpToTaroEdit</code></td><td>1</td></tr>
 * <tr><td>11</td><td>private</td><td><code>isCanJumpToTaroList</code></td><td>1</td></tr>
 * <tr><td>12</td><td>private</td><td><code>isCanJumpToTaroMultiPackage</code></td><td>1</td></tr>
 * <tr><td>13</td><td>private</td><td><code>isCanJumpToTaroRecycleOrCancelSuccessOrConfirmReceive</code></td><td>1</td></tr>
 * <tr><td>14</td><td>private</td><td><code>isCanJumpToTaroRefund</code></td><td>1</td></tr>
 * <tr><td>15</td><td>private</td><td><code>isCanJumpToTaroSearchOrOftenOrRefundProgress</code></td><td>1</td></tr>
 * <tr><td>16</td><td>private</td><td><code>isCanJumpToTaroTrace</code></td><td>1</td></tr>
 * <tr><td>17</td><td>private</td><td><code>isCanJumpToTaroTrackLayer</code></td><td>1</td></tr>
 * <tr><td>18</td><td>private</td><td><code>isCanJumpToTaroUrgeOrCancelOrVideo</code></td><td>1</td></tr>
 * <tr><td>19</td><td>private</td><td><code>isCanJumpToWebEdit</code></td><td>0</td></tr>
 * <tr><td>20</td><td>private</td><td><code>isCanJumpToWebRefund</code></td><td>0</td></tr>
 * <tr><td>21</td><td>public</td><td><code>isCircuitEnable</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>isNeedCheckMapPluginInstall</code></td><td>0</td></tr>
 * <tr><td>23</td><td>private</td><td><code>isSearchBundleList</code></td><td>1</td></tr>
 * <tr><td>24</td><td>private</td><td><code>isSwitchOpen</code></td><td>1</td></tr>
 * <tr><td>25</td><td>private</td><td><code>jumpToDetailNative</code></td><td>2</td></tr>
 * <tr><td>26</td><td>public</td><td><code>onSuccess</code></td><td>0</td></tr>
 * <tr><td>27</td><td>public</td><td><code>onFailure</code></td><td>1</td></tr>
 * <tr><td>28</td><td>private</td><td><code>jumpToDetailNativeFlags</code></td><td>3</td></tr>
 * <tr><td>29</td><td>public</td><td><code>jumpToDetailNativeRequest</code></td><td>3</td></tr>
 * <tr><td>30</td><td>private</td><td><code>jumpToListH5IfEnabled</code></td><td>2</td></tr>
 * <tr><td>31</td><td>private</td><td><code>jumpToLogisticsByTaroFlag</code></td><td>3</td></tr>
 * <tr><td>32</td><td>private</td><td><code>jumpToLogisticsByTaroRequest</code></td><td>3</td></tr>
 * <tr><td>33</td><td>private</td><td><code>jumpToLogisticsDrawableByTaro</code></td><td>2</td></tr>
 * <tr><td>34</td><td>private</td><td><code>jumpToLogisticsDrawableNative</code></td><td>2</td></tr>
 * <tr><td>35</td><td>private</td><td><code>jumpToLogisticsNativeFlag</code></td><td>3</td></tr>
 * <tr><td>36</td><td>public</td><td><code>jumpToLogisticsNativeRequest</code></td><td>3</td></tr>
 * <tr><td>37</td><td>public</td><td><code>jumpToOrderCommonTaro</code></td><td>3</td></tr>
 * <tr><td>38</td><td>public</td><td><code>jumpToOrderCommonTransparentTaro</code></td><td>3</td></tr>
 * <tr><td>39</td><td>public</td><td><code>jumpToOrderMiniDetail</code></td><td>3</td></tr>
 * <tr><td>40</td><td>public</td><td><code>dismissWebViewDialog</code></td><td>0</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 70 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkOrderCenterHelper {
    public static final String COMMON_PAGE_CODE = "commonPageCode";
    private static final String HOST_BARRAGE_HISTORY = "barragehistory";
    private static final String HOST_INSTALL_TRACE = "installtrace";
    private static final String HOST_LOGISTICS_DRAWABLE_TRACK = "logisticsdrawabletrack";
    private static final String HOST_LOGISTICS_TRACK_LAYER = "logisticstracklayer";
    private static final String HOST_OFTEN_BUY_LIST = "oftenbuylist";
    private static final String HOST_ORDERDETAIL_NEW = "neworderdetailactivity";
    private static final String HOST_ORDERLIST = "myorderlist";
    private static final String HOST_ORDERRECYCLE = "orderRecycle";
    private static final String HOST_ORDER_APPLY_FOR_REFUND = "orderApplyForRefund";
    private static final String HOST_ORDER_CANCEL_SUCCESS_DL = "orderCancelSuccessDeepAct";
    private static final String HOST_ORDER_CANCEL_VIEW = "OrderCancelView";
    private static final String HOST_ORDER_COMMON_TARO = "OrderCommonActivityTaro";
    private static final String HOST_ORDER_COMMON_TRANSPARENT_TARO = "OrderCommonTransparentActivityTaro";
    private static final String HOST_ORDER_CONFIRM_SUCCESS = "orderConfirmSuccessPage";
    private static final String HOST_ORDER_CONFIRM_SUCCESS_FLOORS = "orderConfirmSuccessFloorsPage";
    private static final String HOST_ORDER_DETAIL_TARO = "OrderDetailActivityTaro";
    private static final String HOST_ORDER_INFO_CARD_LAYER = "orderinfocard";
    private static final String HOST_ORDER_LIST_TARO = "OrderListActivityTaro";
    private static final String HOST_ORDER_MULTIPLE_PACKAGE_DL = "orderMulPackageDeepAct";
    private static final String HOST_ORDER_REFUND_PROGRESS = "OrderRefundProgress";
    private static final String HOST_ORDER_SEARCH_DL = "orderSearchDeepAct";
    private static final String HOST_ORDER_SHARE_DIALOG_PAGE = "orderShareDialogPage";
    private static final String HOST_ORDER_URGE_DL = "orderUrgeDeepAct";
    private static final String HOST_ORDER_VIDEO_PLAYER = "orderVideoPlayerDeepAct";
    private static final String MAIN_APP_ORDER = "main";
    public static final String ORDER_COMMON_ACTIVITY_TARO = "com.jd.lib.ordercenter.taro.OrderCommonActivityTaro";
    public static final String ORDER_DETAIL_ACTIVITY_TARO = "com.jd.lib.ordercenter.taro.OrderDetailActivityTaro";
    public static final String ORDER_LIST_ACTIVITY_TARO = "com.jd.lib.ordercenter.taro.OrderListActivityTaro";
    public static final String TARO_ORDER_CANCEL_SUCCESS_PAGE_CODE = "JDOrderTest_cancelSuccess";
    public static final String TARO_ORDER_CANCEL_VIEW_PAGE_CODE = "JDOrderTest_cancel";
    public static final String TARO_ORDER_CONFIRM_SUCCESS_PAGE_CODE = "JDOrderTest_orderConfirmSuccessPage";
    public static final String TARO_ORDER_DETAIL_PAGE_CODE = "JDOrderTest_detail";
    public static final String TARO_ORDER_EDIT_PAGE_CODE = "JDOrderTest_modify";
    public static final String TARO_ORDER_LIST_PAGE_CODE = "JDOrderTest_list";
    public static final String TARO_ORDER_MULTI_PACKAGE_PAGE_CODE = "JDOrderTest_multiplePackage";
    public static final String TARO_ORDER_OFTEN_BUY_PAGE_CODE = "JDOrderTest_oftenBuy";
    public static final String TARO_ORDER_RECYCLE_PAGE_CODE = "JDOrderTest_recycle";
    public static final String TARO_ORDER_REFUND_PAGE_CODE = "JDOrderTest_refund";
    public static final String TARO_ORDER_REFUND_PROGRESS_PAGE_CODE = "JDOrderTest_refundProgress";
    public static final String TARO_ORDER_SEARCH_PAGE_CODE = "JDOrderTest_searchOrder";
    public static final String TARO_ORDER_TRACE_PAGE_CODE = "JDOrderTest_track";
    public static final String TARO_ORDER_TRACK_LAYER = "JDOrderTest_trackLayer";
    public static final String TARO_ORDER_URGE_PAGE_CODE = "JDOrderTest_urgeOrder";
    public static final String TARO_ORDER_VIDEO_PAGE_CODE = "JDOrderTest_video";
    private static final Map<String, CircuitBreaker> circuitBreakerMap = new ConcurrentHashMap();

    private static void appendUrlParam(StringBuilder sb2, String text2, Object obj) {
        if (obj == null || TextUtils.isEmpty(String.valueOf(obj))) {
            return;
        }
        if (sb2.length() > 0) {
            sb2.append(ContainerUtils.FIELD_DELIMITER);
        }
        String strValueOf = String.valueOf(obj);
        try {
            sb2.append(text2);
            sb2.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb2.append(URLEncoder.encode(strValueOf, StandardCharsets.UTF_8.name()));
        } catch (Exception unused) {
        }
    }

    private static JSONObject bundleToJson(Bundle bundle) {
        JSONObject json2 = new JSONObject();
        if (bundle == null) {
            return json2;
        }
        try {
            for (String text2 : bundle.keySet()) {
                try {
                    json2.put(text2, bundle.get(text2));
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
        }
        return json2;
    }

    public static String getActivityFullNameByPageCode(String text2) {
        text2.hashCode();
        if (text2.equals(TARO_ORDER_LIST_PAGE_CODE)) {
            return ORDER_LIST_ACTIVITY_TARO;
        }
        return !text2.equals(TARO_ORDER_DETAIL_PAGE_CODE) ? ORDER_COMMON_ACTIVITY_TARO : ORDER_DETAIL_ACTIVITY_TARO;
    }

    @Deprecated
    private static Bundle getBundle(String text2) {
        return getBundle(text2, "", "", "");
    }

    private static String getBundleParam(Bundle bundle, String text2) {
        Object obj;
        return (bundle == null || TextUtils.isEmpty(text2) || (obj = bundle.get(text2)) == null) ? "" : String.valueOf(obj).trim();
    }

    public static CircuitBreaker getCircuitBreaker(String text2) {
        Map<String, CircuitBreaker> map = circuitBreakerMap;
        if (map.containsKey(text2)) {
            return map.get(text2);
        }
        CircuitBreaker circuitBreaker = new CircuitBreaker(text2);
        map.put(text2, circuitBreaker);
        return circuitBreaker;
    }

    public static String getDraSceneBizTypeByTaroPageCode(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return "";
        }
        text2.hashCode();
        switch (text2) {
            case "JDOrderTest_list":
                return "1";
            case "JDOrderTest_multiplePackage":
                return "14";
            case "JDOrderTest_searchOrder":
                return "17";
            case "JDOrderTest_cancel":
                return "3";
            case "JDOrderTest_detail":
                return "2";
            case "JDOrderTest_cancelSuccess":
                return "13";
            case "JDOrderTest_modify":
                return "5";
            case "JDOrderTest_refund":
                return "3";
            case "JDOrderTest_track":
                return "4";
            case "JDOrderTest_video":
                return "7";
            case "JDOrderTest_oftenBuy":
                return "12";
            case "JDOrderTest_refundProgress":
                return "6";
            case "JDOrderTest_recycle":
                return "15";
            case "JDOrderTest_urgeOrder":
                return "12";
            case "JDOrderTest_orderConfirmSuccessPage":
                return "8";
            default:
                return "";
        }
    }

    private static boolean isCanJumpToCommonWeb(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return false;
        }
        return JDMobileConfig.getInstance().getConfig(CircuitBreaker.MOBILE_CONFIG_SPACE_NAME, "OrderTaroSecondaryPageSwitch", text2, "0").equals("1");
    }

    private static boolean isCanJumpToTaroDetail(Context context) {
        boolean flag = JDMobileConfig.getInstance().getConfig("mPaaSABTest", "JDOrderDetailTaroAndroidiOS", "value", "1").equals("1") && JDMobileConfig.getInstance().getConfig(CircuitBreaker.MOBILE_CONFIG_SPACE_NAME, "JDOrderDetailTaroSwitch", "value", "1").equals("1") && TaroInitializer.isEnable() && passAccessibilityCheck(context);
        if (flag) {
            try {
                TaroInitializer.forceInit(context.getApplicationContext());
            } catch (Exception unused) {
            }
        }
        return flag;
    }

    private static boolean isCanJumpToTaroEdit(Context context) {
        boolean flag = JDMobileConfig.getInstance().getConfig("mPaaSABTest", "JDOrderEditTaroAndroidiOS", "value", "1").equals("1") && TaroInitializer.isEnable() && passAccessibilityCheck(context);
        if (flag) {
            try {
                TaroInitializer.forceInit(context.getApplicationContext());
            } catch (Exception unused) {
            }
        }
        return flag;
    }

    private static boolean isCanJumpToTaroList(Context context) {
        boolean flag = JDMobileConfig.getInstance().getConfig("mPaaSABTest", "JDOrderTaroAndroidiOS", "value", "1").equals("1") && JDMobileConfig.getInstance().getConfig(CircuitBreaker.MOBILE_CONFIG_SPACE_NAME, "JDOrderListTaroSwitch", "value", "1").equals("1") && TaroInitializer.isEnable() && passAccessibilityCheck(context);
        if (flag) {
            try {
                TaroInitializer.forceInit(context.getApplicationContext());
            } catch (Exception unused) {
            }
        }
        return flag;
    }

    private static boolean isCanJumpToTaroMultiPackage(Context context) {
        boolean flag = JDMobileConfig.getInstance().getConfig("mPaaSABTest", "JDOrderTraceTaroAndroidiOS", "value", "1").equals("1") && TaroInitializer.isEnable() && passAccessibilityCheck(context);
        if (flag) {
            try {
                TaroInitializer.forceInit(context.getApplicationContext());
            } catch (Exception unused) {
            }
        }
        return flag;
    }

    private static boolean isCanJumpToTaroRecycleOrCancelSuccessOrConfirmReceive(Context context) {
        boolean flag = JDMobileConfig.getInstance().getConfig("mPaaSABTest", "JDOrderRecycleTaro", "value", "0").equals("1") && TaroInitializer.isEnable() && passAccessibilityCheck(context);
        if (flag) {
            try {
                TaroInitializer.forceInit(context.getApplicationContext());
            } catch (Exception unused) {
            }
        }
        return flag;
    }

    private static boolean isCanJumpToTaroRefund(Context context) {
        boolean flag = JDMobileConfig.getInstance().getConfig("mPaaSABTest", "JDOrderRefundTaroAndroidiOS", "value", "1").equals("1") && TaroInitializer.isEnable() && passAccessibilityCheck(context);
        if (flag) {
            try {
                TaroInitializer.forceInit(context.getApplicationContext());
            } catch (Exception unused) {
            }
        }
        return flag;
    }

    private static boolean isCanJumpToTaroSearchOrOftenOrRefundProgress(Context context) {
        boolean flag = JDMobileConfig.getInstance().getConfig("mPaaSABTest", "JDOrderSearchTaro", "value", "1").equals("1") && TaroInitializer.isEnable() && passAccessibilityCheck(context);
        if (flag) {
            try {
                TaroInitializer.forceInit(context.getApplicationContext());
            } catch (Exception unused) {
            }
        }
        return flag;
    }

    private static boolean isCanJumpToTaroTrace(Context context) {
        boolean flag = JDMobileConfig.getInstance().getConfig(CircuitBreaker.MOBILE_CONFIG_SPACE_NAME, "JDOrderTraceMapTaroAndroidiOS", "value", "0").equals("1") && TaroInitializer.isEnable() && passAccessibilityCheck(context);
        if (flag) {
            try {
                TaroInitializer.forceInit(context.getApplicationContext());
            } catch (Exception unused) {
            }
        }
        return flag;
    }

    private static boolean isCanJumpToTaroTrackLayer(Context context) {
        boolean flag = JDMobileConfig.getInstance().getConfig(CircuitBreaker.MOBILE_CONFIG_SPACE_NAME, "JDOrderLogisticsToastTaroSwitch", "value", "0").equals("1") && TaroInitializer.isEnable() && passAccessibilityCheck(context);
        if (flag) {
            try {
                TaroInitializer.forceInit(context.getApplicationContext());
            } catch (Exception unused) {
            }
        }
        return flag;
    }

    private static boolean isCanJumpToTaroUrgeOrCancelOrVideo(Context context) {
        boolean flag = JDMobileConfig.getInstance().getConfig(CircuitBreaker.MOBILE_CONFIG_SPACE_NAME, "JDOrderVideoTaro", "value", "0").equals("1") && TaroInitializer.isEnable() && passAccessibilityCheck(context);
        if (flag) {
            try {
                TaroInitializer.forceInit(context.getApplicationContext());
            } catch (Exception unused) {
            }
        }
        return flag;
    }

    private static boolean isCanJumpToWebEdit() {
        return JDMobileConfig.getInstance().getConfig(CircuitBreaker.MOBILE_CONFIG_SPACE_NAME, "OrderTaroModifyRefundSwitch", "modify", "0").equals("1");
    }

    private static boolean isCanJumpToWebRefund() {
        return JDMobileConfig.getInstance().getConfig(CircuitBreaker.MOBILE_CONFIG_SPACE_NAME, "OrderTaroModifyRefundSwitch", "refund", "0").equals("1");
    }

    public static boolean isCircuitEnable() {
        return TextUtils.equals("1", JDMobileConfig.getInstance().getConfig(CircuitBreaker.MOBILE_CONFIG_SPACE_NAME, "TaroCircuitSwitch", "value", "1"));
    }

    public static boolean isNeedCheckMapPluginInstall() {
        return !JDMapManager.mapPluginPrepared() && TextUtils.equals("1", JDMobileConfig.getInstance().getConfig(CircuitBreaker.MOBILE_CONFIG_SPACE_NAME, "mapPluginInstallCheck", "value", "1"));
    }

    private static boolean isSearchBundleList(Bundle bundle) {
        return TextUtils.equals("list", getBundleParam(bundle, PromoteChannelInfo.RETURN_TYPE_BUNDLE));
    }

    private static boolean isSwitchOpen(String text2) {
        if ("main".equals(text2)) {
            return true;
        }
        return DeepLinkSwitch.getInstance().isSwitchOpen(text2);
    }

    private static void jumpToDetailNative(final Context context, final Bundle bundle) {
        if (isNeedCheckMapPluginInstall()) {
            JDMapManager.installMapPlugin(JdSdk.getInstance().getApplication(), new AuraInstallRequest.IOnSuccessListener() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkOrderCenterHelper.9
                @Override // com.jingdong.aura.provided.api.AuraInstallRequest.IOnSuccessListener
                public void onSuccess() {
                    DeepLinkOrderCenterHelper.startJump(context, DeepLinkOrderCenterHelper.HOST_ORDERDETAIL_NEW, bundle);
                }
            }, new AuraInstallRequest.IOnFailerListener() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkOrderCenterHelper.10
                @Override // com.jingdong.aura.provided.api.AuraInstallRequest.IOnFailerListener
                public void onFailure(Exception exc) {
                }
            });
        } else {
            startJump(context, HOST_ORDERDETAIL_NEW, bundle);
        }
    }

    private static void jumpToDetailNativeFlags(final Context context, final Bundle bundle, final int index) {
        if (isNeedCheckMapPluginInstall()) {
            JDMapManager.installMapPlugin(JdSdk.getInstance().getApplication(), new AuraInstallRequest.IOnSuccessListener() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkOrderCenterHelper.13
                @Override // com.jingdong.aura.provided.api.AuraInstallRequest.IOnSuccessListener
                public void onSuccess() {
                    DeepLinkOrderCenterHelper.startActivity(context, DeepLinkOrderCenterHelper.HOST_ORDERDETAIL_NEW, bundle, true, index, true, "");
                }
            }, new AuraInstallRequest.IOnFailerListener() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkOrderCenterHelper.14
                @Override // com.jingdong.aura.provided.api.AuraInstallRequest.IOnFailerListener
                public void onFailure(Exception exc) {
                }
            });
        } else {
            startActivity(context, HOST_ORDERDETAIL_NEW, bundle, true, index, true, "");
        }
    }

    public static void jumpToDetailNativeRequest(final BaseActivity baseActivity, final Bundle bundle, final int index) {
        if (isNeedCheckMapPluginInstall()) {
            JDMapManager.installMapPlugin(JdSdk.getInstance().getApplication(), new AuraInstallRequest.IOnSuccessListener() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkOrderCenterHelper.11
                @Override // com.jingdong.aura.provided.api.AuraInstallRequest.IOnSuccessListener
                public void onSuccess() {
                    DeepLinkOrderCenterHelper.startJumpForResult(baseActivity, DeepLinkOrderCenterHelper.HOST_ORDERDETAIL_NEW, bundle, index);
                }
            }, new AuraInstallRequest.IOnFailerListener() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkOrderCenterHelper.12
                @Override // com.jingdong.aura.provided.api.AuraInstallRequest.IOnFailerListener
                public void onFailure(Exception exc) {
                }
            });
        } else {
            startJumpForResult(baseActivity, HOST_ORDERDETAIL_NEW, bundle, index);
        }
    }

    private static boolean jumpToListH5IfEnabled(Context context, Bundle bundle) {
        return OrderJumpToWebUtil.getConfigForListH5() && OrderJumpToWebUtil.jumpToOrderListH5(context, bundle);
    }

    private static void jumpToLogisticsByTaroFlag(Context context, Bundle bundle, int index) {
        if (isCanJumpToCommonWeb(TNConstants.BridgeData.METHOD_TRACE) && OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_TRACE_PAGE_CODE)) {
            return;
        }
        if (isCanJumpToTaroTrace(context)) {
            if (jumpToOrderCommonTaro(context, bundle, TARO_ORDER_TRACE_PAGE_CODE) || OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_TRACE_PAGE_CODE)) {
                return;
            }
        } else if (OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_TRACE_PAGE_CODE)) {
            return;
        }
        jumpToLogisticsNativeFlag(context, bundle, index);
    }

    private static void jumpToLogisticsByTaroRequest(BaseActivity baseActivity, Bundle bundle, int index) {
        if (isCanJumpToCommonWeb(TNConstants.BridgeData.METHOD_TRACE) && OrderJumpToWebUtil.handleTaroLoadToH5(baseActivity, bundle, TARO_ORDER_TRACE_PAGE_CODE)) {
            return;
        }
        if (isCanJumpToTaroTrace(baseActivity)) {
            if (jumpToOrderCommonTaro(baseActivity, bundle, index, TARO_ORDER_TRACE_PAGE_CODE) || OrderJumpToWebUtil.handleTaroLoadToH5(baseActivity, bundle, TARO_ORDER_TRACE_PAGE_CODE)) {
                return;
            }
        } else if (OrderJumpToWebUtil.handleTaroLoadToH5(baseActivity, bundle, TARO_ORDER_TRACE_PAGE_CODE)) {
            return;
        }
        jumpToLogisticsNativeRequest(baseActivity, bundle, index);
    }

    private static void jumpToLogisticsDrawableByTaro(Context context, Bundle bundle) {
        if (isCanJumpToCommonWeb(TNConstants.BridgeData.METHOD_TRACE) && OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_TRACE_PAGE_CODE)) {
            return;
        }
        if (isCanJumpToTaroTrace(context)) {
            if (jumpToOrderCommonTaro(context, bundle, TARO_ORDER_TRACE_PAGE_CODE) || OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_TRACE_PAGE_CODE)) {
                return;
            }
        } else if (OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_TRACE_PAGE_CODE)) {
            return;
        }
        jumpToLogisticsDrawableNative(context, bundle);
    }

    private static void jumpToLogisticsDrawableNative(final Context context, final Bundle bundle) {
        if (isNeedCheckMapPluginInstall()) {
            JDMapManager.installMapPlugin(JdSdk.getInstance().getApplication(), new AuraInstallRequest.IOnSuccessListener() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkOrderCenterHelper.5
                @Override // com.jingdong.aura.provided.api.AuraInstallRequest.IOnSuccessListener
                public void onSuccess() {
                    DeepLinkOrderCenterHelper.startJump(context, DeepLinkOrderCenterHelper.HOST_LOGISTICS_DRAWABLE_TRACK, bundle);
                }
            }, new AuraInstallRequest.IOnFailerListener() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkOrderCenterHelper.6
                @Override // com.jingdong.aura.provided.api.AuraInstallRequest.IOnFailerListener
                public void onFailure(Exception exc) {
                }
            });
        } else {
            startJump(context, HOST_LOGISTICS_DRAWABLE_TRACK, bundle);
        }
    }

    private static void jumpToLogisticsNativeFlag(final Context context, final Bundle bundle, final int index) {
        if (isNeedCheckMapPluginInstall()) {
            JDMapManager.installMapPlugin(JdSdk.getInstance().getApplication(), new AuraInstallRequest.IOnSuccessListener() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkOrderCenterHelper.7
                @Override // com.jingdong.aura.provided.api.AuraInstallRequest.IOnSuccessListener
                public void onSuccess() {
                    DeepLinkCommonHelper.startActivity(context, DeepLinkOrderCenterHelper.HOST_LOGISTICS_DRAWABLE_TRACK, bundle, true, index, true, "");
                }
            }, new AuraInstallRequest.IOnFailerListener() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkOrderCenterHelper.8
                @Override // com.jingdong.aura.provided.api.AuraInstallRequest.IOnFailerListener
                public void onFailure(Exception exc) {
                }
            });
        } else {
            DeepLinkCommonHelper.startActivity(context, HOST_LOGISTICS_DRAWABLE_TRACK, bundle, true, index, true, "");
        }
    }

    public static void jumpToLogisticsNativeRequest(final BaseActivity baseActivity, final Bundle bundle, final int index) {
        if (isNeedCheckMapPluginInstall()) {
            JDMapManager.installMapPlugin(JdSdk.getInstance().getApplication(), new AuraInstallRequest.IOnSuccessListener() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkOrderCenterHelper.3
                @Override // com.jingdong.aura.provided.api.AuraInstallRequest.IOnSuccessListener
                public void onSuccess() {
                    DeepLinkOrderCenterHelper.startJumpForResult(baseActivity, DeepLinkOrderCenterHelper.HOST_LOGISTICS_DRAWABLE_TRACK, bundle, index);
                }
            }, new AuraInstallRequest.IOnFailerListener() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkOrderCenterHelper.4
                @Override // com.jingdong.aura.provided.api.AuraInstallRequest.IOnFailerListener
                public void onFailure(Exception exc) {
                }
            });
        } else {
            startJumpForResult(baseActivity, HOST_LOGISTICS_DRAWABLE_TRACK, bundle, index);
        }
    }

    public static boolean jumpToOrderCommonTaro(Context context, Bundle bundle, String text2) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            bundle.putString(COMMON_PAGE_CODE, text2);
            startJump(context, HOST_ORDER_COMMON_TARO, bundle);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean jumpToOrderCommonTransparentTaro(Context context, Bundle bundle, String text2) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            bundle.putString(COMMON_PAGE_CODE, text2);
            startJump(context, HOST_ORDER_COMMON_TRANSPARENT_TARO, bundle);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void jumpToOrderMiniDetail(String text2, String text22, Context context) {
        if (context == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(OrderJumpToWebUtil.getMiniDetailH5UrlHead());
        sb2.append("detailLite");
        sb2.append("?jwebprog=0&hideNavi=1");
        appendUrlParam(sb2, "orderId", text2);
        appendUrlParam(sb2, "source", text22);
        JDLocationOption jDLocationOption = new JDLocationOption();
        jDLocationOption.setBusinessId("7dc32d5e06ff03059059bac10447b410");
        jDLocationOption.setSceneId("locService");
        JDLocation lastLocation = JDLocationSDK.getInstance().getLastLocation(jDLocationOption);
        if (lastLocation != null) {
            appendUrlParam(sb2, "realLongitude", Double.valueOf(lastLocation.getLng()));
            appendUrlParam(sb2, "realLatitude", Double.valueOf(lastLocation.getLat()));
        }
        String string = sb2.toString();
        final OrderLibCommonJDWebViewDialog orderLibCommonJDWebViewDialog = new OrderLibCommonJDWebViewDialog(context, 0.6f, false);
        orderLibCommonJDWebViewDialog.showCommonWebViewDialog(string, "JDOrderBridgePlugin", new OrderCenterCommonWebViewPlugin(context) { // from class: com.jingdong.common.deeplinkhelper.DeepLinkOrderCenterHelper.15
            @Override // com.jingdong.common.ordercenter.OrderCenterCommonWebViewPlugin
            public void dismissWebViewDialog() {
                orderLibCommonJDWebViewDialog.dismiss();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void loginAndstartActivity(final IMyActivity iMyActivity, final String text2, final Bundle bundle, final int index, String text22) {
        DeepLinkLoginHelper.startLoginActivity((Context) iMyActivity, bundle, new ILogin() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkOrderCenterHelper.16
            @Override // com.jingdong.common.login.ILogin
            public void onSuccess(String text3) {
                if (text2.equals(text3)) {
                    DeepLinkDispatch.startActivityDirect(iMyActivity.getThisActivity(), text2, bundle, index);
                }
            }
        }, text2);
    }

    private static boolean passAccessibilityCheck(Context context) {
        return (CheckAccessibilityService.isEnableAccessibilityService(context) && JDMobileConfig.getInstance().getConfig(CircuitBreaker.MOBILE_CONFIG_SPACE_NAME, "OrderTaroAriaSwitch", "value", "0").equals("1")) ? false : true;
    }

    public static void removeCircuitBreaker(String text2) {
        circuitBreakerMap.remove(text2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void startActivity(Context context, String text2, Bundle bundle, boolean flag, int index, boolean flag12, String text22) {
        if (context == 0) {
            throw new NullPointerException("context parameter is null");
        }
        DeepLinkUri.Builder builderHost = new DeepLinkUri.Builder().scheme("jingdong").host(text2);
        com.jingdong.sdk.deeplink.a aVarD = com.jingdong.sdk.deeplink.b.a().d(builderHost.toString());
        if (aVarD == null) {
            return;
        }
        String strB = aVarD.b();
        if (!TextUtils.isEmpty(strB) && isSwitchOpen(strB)) {
            if (!flag12) {
                DeepLinkDispatch.startActivityDirect(context, builderHost.toString(), bundle, index);
            } else {
                if (!(context instanceof IMyActivity)) {
                    throw new IllegalArgumentException("context must be a subclass of BaseActivity if need login");
                }
                loginAndstartActivity((IMyActivity) context, builderHost.toString(), bundle, index, text22);
            }
        }
    }

    public static void startApplyForRefund(Context context, Bundle bundle) {
        if (isCanJumpToWebRefund() && OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_REFUND_PAGE_CODE)) {
            return;
        }
        if (isCanJumpToTaroRefund(context)) {
            if (jumpToOrderCommonTaro(context, bundle, TARO_ORDER_REFUND_PAGE_CODE) || OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_REFUND_PAGE_CODE)) {
                return;
            }
        } else if (OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_REFUND_PAGE_CODE)) {
            return;
        }
        startJump(context, HOST_ORDER_APPLY_FOR_REFUND, bundle);
    }

    public static void startApplyForRefundForResult(BaseActivity baseActivity, Bundle bundle, int index) {
        if (isCanJumpToWebRefund() && OrderJumpToWebUtil.handleTaroLoadToH5(baseActivity, bundle, TARO_ORDER_REFUND_PAGE_CODE)) {
            return;
        }
        if (isCanJumpToTaroRefund(baseActivity)) {
            if (jumpToOrderCommonTaro(baseActivity, bundle, index, TARO_ORDER_REFUND_PAGE_CODE) || OrderJumpToWebUtil.handleTaroLoadToH5(baseActivity, bundle, TARO_ORDER_REFUND_PAGE_CODE)) {
                return;
            }
        } else if (OrderJumpToWebUtil.handleTaroLoadToH5(baseActivity, bundle, TARO_ORDER_REFUND_PAGE_CODE)) {
            return;
        }
        startJumpForResult(baseActivity, HOST_ORDER_APPLY_FOR_REFUND, bundle, index);
    }

    public static void startBarrageHistory(Context context, Bundle bundle) {
        startJump(context, HOST_BARRAGE_HISTORY, bundle);
    }

    public static void startBarrageHistoryForResult(BaseActivity baseActivity, Bundle bundle, int index) {
        startJumpForResult(baseActivity, HOST_BARRAGE_HISTORY, bundle, index);
    }

    public static void startCancelProgress(Context context, Bundle bundle) {
        if (isCanJumpToCommonWeb("progress") && OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_REFUND_PROGRESS_PAGE_CODE)) {
            return;
        }
        if (isCanJumpToTaroSearchOrOftenOrRefundProgress(context) && jumpToOrderCommonTaro(context, bundle, TARO_ORDER_REFUND_PROGRESS_PAGE_CODE)) {
            return;
        }
        OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_REFUND_PROGRESS_PAGE_CODE);
    }

    public static void startCancelProgressForResult(BaseActivity baseActivity, Bundle bundle, int index) {
        if (isCanJumpToCommonWeb("progress") && OrderJumpToWebUtil.handleTaroLoadToH5(baseActivity, bundle, TARO_ORDER_REFUND_PROGRESS_PAGE_CODE)) {
            return;
        }
        if (isCanJumpToTaroSearchOrOftenOrRefundProgress(baseActivity) && jumpToOrderCommonTaro(baseActivity, bundle, index, TARO_ORDER_REFUND_PROGRESS_PAGE_CODE)) {
            return;
        }
        OrderJumpToWebUtil.handleTaroLoadToH5(baseActivity, bundle, TARO_ORDER_REFUND_PROGRESS_PAGE_CODE);
    }

    public static void startInstallTrace(Context context, Bundle bundle) {
        startJump(context, HOST_INSTALL_TRACE, bundle);
    }

    public static void startInstallTraceForResult(BaseActivity baseActivity, Bundle bundle, int index) {
        startJumpForResult(baseActivity, HOST_INSTALL_TRACE, bundle, index);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void startJump(final Context context, final String text2, final Bundle bundle) {
        DeepLinkLoginHelper.startLoginActivity(context, bundle, new ILogin() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkOrderCenterHelper.1
            @Override // com.jingdong.common.login.ILogin
            public void onSuccess(String text22) {
                if (text2.equals(text22)) {
                    DeepLinkCommonHelper.startActivityDirect(context, text2, bundle);
                }
            }
        }, text2);
    }

    public static void startJumpCancelSuccess(Context context, Bundle bundle) {
        if (isCanJumpToCommonWeb(JumpUtil.VALUE_DES_ORDER_CANCEL_SUCCESS) && OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_CANCEL_SUCCESS_PAGE_CODE)) {
            return;
        }
        if (isCanJumpToTaroRecycleOrCancelSuccessOrConfirmReceive(context)) {
            if (jumpToOrderCommonTaro(context, bundle, TARO_ORDER_CANCEL_SUCCESS_PAGE_CODE) || OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_CANCEL_SUCCESS_PAGE_CODE)) {
                return;
            }
        } else if (OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_CANCEL_SUCCESS_PAGE_CODE)) {
            return;
        }
        startJump(context, HOST_ORDER_CANCEL_SUCCESS_DL, bundle);
    }

    public static void startJumpCancelView(Context context, Bundle bundle) {
        if (OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_CANCEL_VIEW_PAGE_CODE)) {
            return;
        }
        startJump(context, HOST_ORDER_CANCEL_VIEW, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void startJumpForResult(final BaseActivity baseActivity, final String text2, final Bundle bundle, final int index) {
        DeepLinkLoginHelper.startLoginActivity(baseActivity, bundle, new ILogin() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkOrderCenterHelper.2
            @Override // com.jingdong.common.login.ILogin
            public void onSuccess(String text22) {
                if (text2.equals(text22)) {
                    DeepLinkCommonHelper.startActivityForResult(baseActivity, text2, bundle, index);
                }
            }
        }, text2);
    }

    public static void startJumpMultiplePackage(Context context, Bundle bundle) {
        if (isCanJumpToCommonWeb("multiple") && OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_MULTI_PACKAGE_PAGE_CODE)) {
            return;
        }
        if (isCanJumpToTaroMultiPackage(context) && jumpToOrderCommonTaro(context, bundle, TARO_ORDER_MULTI_PACKAGE_PAGE_CODE)) {
            return;
        }
        OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_MULTI_PACKAGE_PAGE_CODE);
    }

    public static void startJumpOrderSearch(Context context, Bundle bundle) {
        if (tryJumpSearchTaro(context, bundle, isSearchBundleList(bundle) ? TARO_ORDER_LIST_PAGE_CODE : TARO_ORDER_SEARCH_PAGE_CODE) || OrderJumpToWebUtil.jumpToOrderSearchH5(context, bundle)) {
            return;
        }
        startJump(context, HOST_ORDER_SEARCH_DL, bundle);
    }

    public static void startJumpOrderSearchForResult(BaseActivity baseActivity, Bundle bundle, int index) {
        if (tryJumpSearchTaroForResult(baseActivity, bundle, index, isSearchBundleList(bundle) ? TARO_ORDER_LIST_PAGE_CODE : TARO_ORDER_SEARCH_PAGE_CODE) || OrderJumpToWebUtil.jumpToOrderSearchH5(baseActivity, bundle)) {
            return;
        }
        startJumpForResult(baseActivity, HOST_ORDER_SEARCH_DL, bundle, index);
    }

    public static void startJumpOrderUrge(Context context, Bundle bundle) {
        OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_URGE_PAGE_CODE);
    }

    public static void startJumpVideoPlay(Context context, Bundle bundle) {
        OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_VIDEO_PAGE_CODE);
    }

    public static void startLogistics(Context context, Bundle bundle) {
        if (bundle.containsKey("orderid")) {
            bundle.putString("orderId", bundle.getString("orderid"));
        }
        jumpToLogisticsDrawableByTaro(context, bundle);
    }

    @Deprecated
    public static void startLogisticsForMessage(Context context, String text2, String text22, String text3, int index) {
        jumpToLogisticsByTaroFlag(context, getBundle(text2, text22, text3), index);
    }

    public static void startLogisticsForResult(BaseActivity baseActivity, Bundle bundle, int index) {
        jumpToLogisticsByTaroRequest(baseActivity, bundle, index);
    }

    public static void startLogisticsPath(Context context, Bundle bundle) {
        jumpToLogisticsDrawableByTaro(context, bundle);
    }

    public static void startLogisticsPathForResult(BaseActivity baseActivity, Bundle bundle, int index) {
        jumpToLogisticsByTaroRequest(baseActivity, bundle, index);
    }

    public static void startLogisticsTrackLayer(Context context, Bundle bundle) {
        if (isCanJumpToTaroTrackLayer(context) && jumpToOrderCommonTransparentTaro(context, bundle, TARO_ORDER_TRACK_LAYER)) {
            return;
        }
        startJump(context, HOST_LOGISTICS_TRACK_LAYER, bundle);
    }

    public static void startLogisticsTrackLayerForResult(BaseActivity baseActivity, Bundle bundle, int index) {
        if (isCanJumpToTaroTrackLayer(baseActivity) && jumpToOrderCommonTransparentTaro(baseActivity, bundle, TARO_ORDER_TRACK_LAYER)) {
            return;
        }
        startJumpForResult(baseActivity, HOST_LOGISTICS_TRACK_LAYER, bundle, index);
    }

    public static void startOftenBuyList(Context context, Bundle bundle) {
        if (isCanJumpToCommonWeb("often") && OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_OFTEN_BUY_PAGE_CODE)) {
            return;
        }
        if (isCanJumpToTaroSearchOrOftenOrRefundProgress(context) && jumpToOrderCommonTaro(context, bundle, TARO_ORDER_OFTEN_BUY_PAGE_CODE)) {
            return;
        }
        OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_OFTEN_BUY_PAGE_CODE);
    }

    public static void startOftenBuyListForResult(BaseActivity baseActivity, Bundle bundle, int index) {
        if (isCanJumpToCommonWeb("often") && OrderJumpToWebUtil.handleTaroLoadToH5(baseActivity, bundle, TARO_ORDER_OFTEN_BUY_PAGE_CODE)) {
            return;
        }
        if (isCanJumpToTaroSearchOrOftenOrRefundProgress(baseActivity) && jumpToOrderCommonTaro(baseActivity, bundle, index, TARO_ORDER_OFTEN_BUY_PAGE_CODE)) {
            return;
        }
        OrderJumpToWebUtil.handleTaroLoadToH5(baseActivity, bundle, TARO_ORDER_OFTEN_BUY_PAGE_CODE);
    }

    public static void startOrderConfirmSuccess(Context context, Bundle bundle) {
        if (isCanJumpToCommonWeb("success") && OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_CONFIRM_SUCCESS_PAGE_CODE)) {
            return;
        }
        if (isCanJumpToTaroRecycleOrCancelSuccessOrConfirmReceive(context)) {
            if (jumpToOrderCommonTaro(context, bundle, TARO_ORDER_CONFIRM_SUCCESS_PAGE_CODE) || OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_CONFIRM_SUCCESS_PAGE_CODE)) {
                return;
            }
        } else if (OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_CONFIRM_SUCCESS_PAGE_CODE)) {
            return;
        }
        startJump(context, "orderConfirmSuccessFloorsPage", bundle);
    }

    public static void startOrderConfirmSuccessFloors(Context context, Bundle bundle) {
        if (isCanJumpToCommonWeb("success") && OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_CONFIRM_SUCCESS_PAGE_CODE)) {
            return;
        }
        if (isCanJumpToTaroRecycleOrCancelSuccessOrConfirmReceive(context)) {
            if (jumpToOrderCommonTaro(context, bundle, TARO_ORDER_CONFIRM_SUCCESS_PAGE_CODE) || OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_CONFIRM_SUCCESS_PAGE_CODE)) {
                return;
            }
        } else if (OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_CONFIRM_SUCCESS_PAGE_CODE)) {
            return;
        }
        startJump(context, "orderConfirmSuccessFloorsPage", bundle);
    }

    public static void startOrderDetail(Context context, Bundle bundle) {
        if (isCanJumpToTaroDetail(context)) {
            startJump(context, HOST_ORDER_DETAIL_TARO, bundle);
        } else {
            OrderJumpToWebUtil.jumpToOrderDetailH5(context, bundle);
        }
    }

    public static void startOrderDetailCardLayer(Context context, Bundle bundle) {
        jumpToOrderMiniDetail(bundle != null ? bundle.getString("orderId") : null, bundle != null ? bundle.getString(PairKey.ORDER_SOURCE) : null, context);
    }

    public static void startOrderDetailForResult(BaseActivity baseActivity, Bundle bundle, int index) {
        if (isCanJumpToTaroDetail(baseActivity)) {
            startJumpForResult(baseActivity, HOST_ORDER_DETAIL_TARO, bundle, index);
        } else {
            OrderJumpToWebUtil.jumpToOrderDetailH5(baseActivity, bundle);
        }
    }

    @Deprecated
    public static void startOrderDetailWithFlags(Context context, String text2, String text22, String text3, int index) {
        Bundle bundle = getBundle(text2, text22, text3);
        if (isCanJumpToTaroDetail(context)) {
            startActivity(context, HOST_ORDER_DETAIL_TARO, bundle, true, index, true, "");
        } else {
            OrderJumpToWebUtil.jumpToOrderDetailH5(context, bundle);
        }
    }

    @Deprecated
    public static void startOrderList(Context context) {
        startOrderList(context, new Bundle());
    }

    public static void startOrderListForResult(BaseActivity baseActivity, Bundle bundle, int index) {
        if (!isCanJumpToTaroList(baseActivity)) {
            if (jumpToListH5IfEnabled(baseActivity, bundle)) {
                return;
            }
            startJumpForResult(baseActivity, HOST_ORDERLIST, bundle, index);
            return;
        }
        if (isCircuitEnable()) {
            try {
                CircuitBreaker circuitBreaker = getCircuitBreaker(TARO_ORDER_LIST_PAGE_CODE);
                if (circuitBreaker != null) {
                    circuitBreaker.deleteInvalidBreakData();
                    circuitBreaker.handleCrashInfo();
                    if (circuitBreaker.isOverBreakTimesThreshold()) {
                        circuitBreaker.reportCircuitMta();
                        if (circuitBreaker.isDowngradeH5()) {
                            circuitBreaker.jumpToOrderListDowngradeH5(baseActivity, bundle);
                            return;
                        } else {
                            circuitBreaker.reportBusinessErrorToDra("23_1_29", null);
                            startJumpForResult(baseActivity, HOST_ORDERLIST, bundle, index);
                            return;
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        startJumpForResult(baseActivity, HOST_ORDER_LIST_TARO, bundle, index);
    }

    public static void startOrderLogisticsDrawableTrack(Context context, Bundle bundle) {
        if (bundle.containsKey("orderid")) {
            bundle.putString("orderId", bundle.getString("orderid"));
        }
        jumpToLogisticsDrawableByTaro(context, bundle);
    }

    public static void startOrderModify(Context context, Bundle bundle) {
        if (isCanJumpToWebEdit() && OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_EDIT_PAGE_CODE)) {
            return;
        }
        if (isCanJumpToTaroEdit(context) && jumpToOrderCommonTaro(context, bundle, TARO_ORDER_EDIT_PAGE_CODE)) {
            return;
        }
        OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_EDIT_PAGE_CODE);
    }

    public static void startOrderModifyForResult(BaseActivity baseActivity, Bundle bundle, int index) {
        if (isCanJumpToWebEdit() && OrderJumpToWebUtil.handleTaroLoadToH5(baseActivity, bundle, TARO_ORDER_EDIT_PAGE_CODE)) {
            return;
        }
        if (isCanJumpToTaroEdit(baseActivity) && jumpToOrderCommonTaro(baseActivity, bundle, index, TARO_ORDER_EDIT_PAGE_CODE)) {
            return;
        }
        OrderJumpToWebUtil.handleTaroLoadToH5(baseActivity, bundle, TARO_ORDER_EDIT_PAGE_CODE);
    }

    public static void startOrderRecycle(Context context, Bundle bundle) {
        if (isCanJumpToCommonWeb("recycle") && OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_RECYCLE_PAGE_CODE)) {
            return;
        }
        if (isCanJumpToTaroRecycleOrCancelSuccessOrConfirmReceive(context) && jumpToOrderCommonTaro(context, bundle, TARO_ORDER_RECYCLE_PAGE_CODE)) {
            return;
        }
        OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_RECYCLE_PAGE_CODE);
    }

    public static void startOrderRecycleForResult(BaseActivity baseActivity, Bundle bundle, int index) {
        if (isCanJumpToCommonWeb("recycle") && OrderJumpToWebUtil.handleTaroLoadToH5(baseActivity, bundle, TARO_ORDER_RECYCLE_PAGE_CODE)) {
            return;
        }
        if (isCanJumpToTaroRecycleOrCancelSuccessOrConfirmReceive(baseActivity) && jumpToOrderCommonTaro(baseActivity, bundle, index, TARO_ORDER_RECYCLE_PAGE_CODE)) {
            return;
        }
        OrderJumpToWebUtil.handleTaroLoadToH5(baseActivity, bundle, TARO_ORDER_RECYCLE_PAGE_CODE);
    }

    public static void startOrderRefundProgress(Context context, Bundle bundle) {
        if (isCanJumpToCommonWeb("progress") && OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_REFUND_PROGRESS_PAGE_CODE)) {
            return;
        }
        if (isCanJumpToTaroSearchOrOftenOrRefundProgress(context) && jumpToOrderCommonTaro(context, bundle, TARO_ORDER_REFUND_PROGRESS_PAGE_CODE)) {
            return;
        }
        OrderJumpToWebUtil.handleTaroLoadToH5(context, bundle, TARO_ORDER_REFUND_PROGRESS_PAGE_CODE);
    }

    public static void startOrderShareDialog(Context context, Bundle bundle) {
        startJump(context, HOST_ORDER_SHARE_DIALOG_PAGE, bundle);
    }

    private static boolean tryJumpSearchTaro(Context context, Bundle bundle, String text2) {
        return isCanJumpToTaroSearchOrOftenOrRefundProgress(context) && jumpToOrderCommonTaro(context, bundle, text2);
    }

    private static boolean tryJumpSearchTaroForResult(BaseActivity baseActivity, Bundle bundle, int index, String text2) {
        return isCanJumpToTaroSearchOrOftenOrRefundProgress(baseActivity) && jumpToOrderCommonTaro(baseActivity, bundle, index, text2);
    }

    @Deprecated
    private static Bundle getBundle(String text2, String text22, String text3) {
        return getBundle(text2, text22, text3, "");
    }

    private static boolean jumpToOrderCommonTaro(BaseActivity baseActivity, Bundle bundle, int index, String text2) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            bundle.putString(COMMON_PAGE_CODE, text2);
            startJumpForResult(baseActivity, HOST_ORDER_COMMON_TARO, bundle, index);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private static boolean jumpToOrderCommonTransparentTaro(BaseActivity baseActivity, Bundle bundle, int index, String text2) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            bundle.putString(COMMON_PAGE_CODE, text2);
            startJumpForResult(baseActivity, HOST_ORDER_COMMON_TRANSPARENT_TARO, bundle, index);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Deprecated
    public static void startLogistics(Context context, String text2) {
        jumpToLogisticsDrawableByTaro(context, getBundle(text2));
    }

    public static void startLogisticsForMessage(Context context, String text2, String text22, String text3, String text4, int index) {
        jumpToLogisticsByTaroFlag(context, getBundle(text2, text22, text3, "", text4), index);
    }

    @Deprecated
    public static void startLogisticsForResult(BaseActivity baseActivity, String text2, int index) {
        jumpToLogisticsByTaroRequest(baseActivity, getBundle(text2), index);
    }

    public static void startOrderConfirmSuccess(BaseActivity baseActivity, Bundle bundle, int index) {
        if (isCanJumpToCommonWeb("success") && OrderJumpToWebUtil.handleTaroLoadToH5(baseActivity, bundle, TARO_ORDER_CONFIRM_SUCCESS_PAGE_CODE)) {
            return;
        }
        if (isCanJumpToTaroRecycleOrCancelSuccessOrConfirmReceive(baseActivity)) {
            if (jumpToOrderCommonTaro(baseActivity, bundle, index, TARO_ORDER_CONFIRM_SUCCESS_PAGE_CODE) || OrderJumpToWebUtil.handleTaroLoadToH5(baseActivity, bundle, TARO_ORDER_CONFIRM_SUCCESS_PAGE_CODE)) {
                return;
            }
        } else if (OrderJumpToWebUtil.handleTaroLoadToH5(baseActivity, bundle, TARO_ORDER_CONFIRM_SUCCESS_PAGE_CODE)) {
            return;
        }
        startJumpForResult(baseActivity, "orderConfirmSuccessFloorsPage", bundle, index);
    }

    public static void startOrderConfirmSuccessFloors(BaseActivity baseActivity, Bundle bundle, int index) {
        if (isCanJumpToCommonWeb("success") && OrderJumpToWebUtil.handleTaroLoadToH5(baseActivity, bundle, TARO_ORDER_CONFIRM_SUCCESS_PAGE_CODE)) {
            return;
        }
        if (isCanJumpToTaroRecycleOrCancelSuccessOrConfirmReceive(baseActivity)) {
            if (jumpToOrderCommonTaro(baseActivity, bundle, index, TARO_ORDER_CONFIRM_SUCCESS_PAGE_CODE) || OrderJumpToWebUtil.handleTaroLoadToH5(baseActivity, bundle, TARO_ORDER_CONFIRM_SUCCESS_PAGE_CODE)) {
                return;
            }
        } else if (OrderJumpToWebUtil.handleTaroLoadToH5(baseActivity, bundle, TARO_ORDER_CONFIRM_SUCCESS_PAGE_CODE)) {
            return;
        }
        startJumpForResult(baseActivity, "orderConfirmSuccessFloorsPage", bundle, index);
    }

    @Deprecated
    public static void startOrderDetail(Context context, String text2) {
        startOrderDetail(context, getBundle(text2));
    }

    public static void startOrderDetailWithFlags(Context context, String text2, String text22, String text3, String text4, int index) {
        Bundle bundle = getBundle(text2, text22, text3, "", text4);
        if (isCanJumpToTaroDetail(context)) {
            startActivity(context, HOST_ORDER_DETAIL_TARO, bundle, true, index, true, "");
        } else {
            OrderJumpToWebUtil.jumpToOrderDetailH5(context, bundle);
        }
    }

    public static void startOrderList(Context context, Bundle bundle) {
        if (!isCanJumpToTaroList(context)) {
            if (jumpToListH5IfEnabled(context, bundle)) {
                return;
            }
            startJump(context, HOST_ORDERLIST, bundle);
            return;
        }
        if (isCircuitEnable()) {
            try {
                CircuitBreaker circuitBreaker = getCircuitBreaker(TARO_ORDER_LIST_PAGE_CODE);
                if (circuitBreaker != null) {
                    circuitBreaker.deleteInvalidBreakData();
                    circuitBreaker.handleCrashInfo();
                    if (circuitBreaker.isOverBreakTimesThreshold()) {
                        circuitBreaker.reportCircuitMta();
                        if (circuitBreaker.isDowngradeH5()) {
                            circuitBreaker.jumpToOrderListDowngradeH5(context, bundle);
                            return;
                        } else {
                            circuitBreaker.reportBusinessErrorToDra("23_1_29", null);
                            startJump(context, HOST_ORDERLIST, bundle);
                            return;
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        OrderPreLoadTaroUtil.attachListPreloadId(bundle);
        startJump(context, HOST_ORDER_LIST_TARO, bundle);
    }

    public static void startOrderShareDialog(BaseActivity baseActivity, Bundle bundle, int index) {
        startJumpForResult(baseActivity, HOST_ORDER_SHARE_DIALOG_PAGE, bundle, index);
    }

    @Deprecated
    private static Bundle getBundle(String text2, String text22, String text3, String text4) {
        Bundle bundle = new Bundle();
        bundle.putString("orderId", text2);
        if (!TextUtils.isEmpty(text4)) {
            bundle.putString("function", text4);
        }
        if (!TextUtils.isEmpty(text22)) {
            bundle.putString("msgId", text22);
        }
        if (!TextUtils.isEmpty(text3) && text3.equals("0")) {
            bundle.putString("fromNotice", text3);
        }
        bundle.putInt("com.360buy:navigationDisplayFlag", -1);
        return bundle;
    }

    public static void startLogistics(Context context, String text2, String text22) {
        jumpToLogisticsDrawableByTaro(context, getBundle(text2, "", "", "", text22));
    }

    public static void startLogisticsForResult(BaseActivity baseActivity, String text2, String text22, int index) {
        jumpToLogisticsByTaroRequest(baseActivity, getBundle(text2, "", "", "", text22), index);
    }

    public static void startOrderDetail(Context context, String text2, String text22) {
        startOrderDetail(context, getBundle(text2, "", "", "", text22));
    }

    public static void startOrderList(Context context, Bundle bundle, int index) {
        boolean flag;
        String text2;
        String text22;
        if (isCanJumpToTaroList(context)) {
            if (isCircuitEnable()) {
                try {
                    CircuitBreaker circuitBreaker = getCircuitBreaker(TARO_ORDER_LIST_PAGE_CODE);
                    if (circuitBreaker != null) {
                        circuitBreaker.deleteInvalidBreakData();
                        circuitBreaker.handleCrashInfo();
                        if (circuitBreaker.isOverBreakTimesThreshold()) {
                            circuitBreaker.reportCircuitMta();
                            if (circuitBreaker.isDowngradeH5()) {
                                circuitBreaker.jumpToOrderListDowngradeH5(context, bundle);
                                return;
                            } else {
                                circuitBreaker.reportBusinessErrorToDra("23_1_29", null);
                                DeepLinkCommonHelper.startActivity(context, HOST_ORDERLIST, bundle, true, index, true, "");
                                return;
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
            flag = true;
            text2 = "";
            text22 = HOST_ORDER_LIST_TARO;
        } else {
            if (jumpToListH5IfEnabled(context, bundle)) {
                return;
            }
            flag = true;
            text2 = "";
            text22 = HOST_ORDERLIST;
        }
        DeepLinkCommonHelper.startActivity(context, text22, bundle, true, index, flag, text2);
    }

    private static Bundle getBundle(String text2, String text22, String text3, String text4, String text5) {
        Bundle bundle = new Bundle();
        bundle.putString("orderId", text2);
        if (!TextUtils.isEmpty(text4)) {
            bundle.putString("function", text4);
        }
        if (!TextUtils.isEmpty(text22)) {
            bundle.putString("msgId", text22);
        }
        if (!TextUtils.isEmpty(text3) && text3.equals("0")) {
            bundle.putString("fromNotice", text3);
        }
        if (!TextUtils.isEmpty(text5)) {
            bundle.putString("from", text5);
        }
        bundle.putInt("com.360buy:navigationDisplayFlag", -1);
        return bundle;
    }

    public static void startOrderList(Context context, String text2) {
        Bundle bundle = new Bundle();
        bundle.putString("from", text2);
        startOrderList(context, bundle);
    }

    @Deprecated
    public static void startOrderList(Context context, String text2, String text22) {
        Bundle bundle = new Bundle();
        bundle.putString("title", text2);
        bundle.putString("functionId", text22);
        if (!isCanJumpToTaroList(context)) {
            if (jumpToListH5IfEnabled(context, bundle)) {
                return;
            }
            startJump(context, HOST_ORDERLIST, bundle);
            return;
        }
        if (isCircuitEnable()) {
            try {
                CircuitBreaker circuitBreaker = getCircuitBreaker(TARO_ORDER_LIST_PAGE_CODE);
                if (circuitBreaker != null) {
                    circuitBreaker.deleteInvalidBreakData();
                    circuitBreaker.handleCrashInfo();
                    if (circuitBreaker.isOverBreakTimesThreshold()) {
                        circuitBreaker.reportCircuitMta();
                        if (circuitBreaker.isDowngradeH5()) {
                            circuitBreaker.jumpToOrderListDowngradeH5(context, bundle);
                            return;
                        } else {
                            circuitBreaker.reportBusinessErrorToDra("23_1_29", null);
                            startJump(context, HOST_ORDERLIST, bundle);
                            return;
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        startJump(context, HOST_ORDER_LIST_TARO, bundle);
    }

    public static void startOrderList(Context context, String text2, String text22, String text3) {
        Bundle bundle = new Bundle();
        bundle.putString("title", text2);
        bundle.putString("functionId", text22);
        bundle.putString("from", text3);
        if (!isCanJumpToTaroList(context)) {
            if (jumpToListH5IfEnabled(context, bundle)) {
                return;
            }
            startJump(context, HOST_ORDERLIST, bundle);
            return;
        }
        if (isCircuitEnable()) {
            try {
                CircuitBreaker circuitBreaker = getCircuitBreaker(TARO_ORDER_LIST_PAGE_CODE);
                if (circuitBreaker != null) {
                    circuitBreaker.deleteInvalidBreakData();
                    circuitBreaker.handleCrashInfo();
                    if (circuitBreaker.isOverBreakTimesThreshold()) {
                        circuitBreaker.reportCircuitMta();
                        if (circuitBreaker.isDowngradeH5()) {
                            circuitBreaker.jumpToOrderListDowngradeH5(context, bundle);
                            return;
                        } else {
                            circuitBreaker.reportBusinessErrorToDra("23_1_29", null);
                            startJump(context, HOST_ORDERLIST, bundle);
                            return;
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        startJump(context, HOST_ORDER_LIST_TARO, bundle);
    }
}
