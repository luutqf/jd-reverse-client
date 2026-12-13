package com.jingdong.common.deeplinkhelper;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.jd.aips.verify.constants.RiskExitCause;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONObject;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.aura.provided.api.AuraInstallRequest;
import com.jingdong.aura.provided.api.IAuraInstallManager;
import com.jingdong.aura.serviceloder.AuraServiceLoader;
import com.jingdong.common.address.AddressConstant;
import com.jingdong.common.cart.taro.CartTaroUtils;
import com.jingdong.common.entity.BridgeToUserAddressH5;
import com.jingdong.common.entity.BridgeToUserInfoH5List;
import com.jingdong.common.entity.UserInfo;
import com.jingdong.common.ui.UnAddressSelectUtils;
import com.jingdong.common.ui.address.UnAddressConstants;
import com.jingdong.common.unification.router.CallBackListener;
import com.jingdong.common.unification.router.CallBackWithReturnListener;
import com.jingdong.common.unification.router.JDRouter;
import com.jingdong.common.unification.router.builder.RouterEntry;
import com.jingdong.common.utils.ABTestUtils;
import com.jingdong.common.utils.CartDraUtil;
import com.jingdong.common.web.IRouterParams;
import com.jingdong.corelib.utils.Log;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.auraSetting.AuraBundleConfig;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.jdsdk.constant.JshopConst;
import com.jingdong.jdsdk.network.toolbox.ExceptionReporter;
import com.jingdong.sdk.deeplink.DeepLinkUri;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkAddressHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`ACTIVITY_REQUEST_CODE`、`ACTIVITY_TITLE`、`BUNDLE_NAME`、`COME_FROM_EMPTY_ADDRESS`、`DEEP_LINK_ADDRESS_HELPER_METHOD`、`INTENT_EXTAS_ADDRESS_TAG_LIST`、`INTENT_EXTAS_PAGE_TYPE`、`INTENT_EXTAS_SELECTED_ADDRESS_TAG`、`INTENT_EXTAS_SHOW_LOCATION`、`PAGE_TYPE_NEW`、`PAGE_TYPE_SAVE`、`REPORT_JUMP_ADDRESS_BUNDLE`。
 *
 * <h3>成员方法（35 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>bridgeToH5AddressListSwitchOn</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>buildAddressListRouterEntry</code></td><td>3</td></tr>
 * <tr><td>3</td><td>private</td><td><code>checkBlackList</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>checkDeepLinkBridgeToH5Address</code></td><td>0</td></tr>
 * <tr><td>5</td><td>private</td><td><code>checkDeepLinkBridgeToH5AddressList</code></td><td>2</td></tr>
 * <tr><td>6</td><td>private</td><td><code>checkDeepLinkHost</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getAddressListRouterJSONObject</code></td><td>3</td></tr>
 * <tr><td>8</td><td>private</td><td><code>getBussinessType</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getConfigValue</code></td><td>2</td></tr>
 * <tr><td>10</td><td>private</td><td><code>getDeepLinkAddressHelperMethod</code></td><td>1</td></tr>
 * <tr><td>11</td><td>private</td><td><code>getNoNeedBridgeToH5AddressType</code></td><td>1</td></tr>
 * <tr><td>12</td><td>private</td><td><code>getPlatformType</code></td><td>1</td></tr>
 * <tr><td>13</td><td>private</td><td><code>getSourceMap</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>getSourceMapJsonString</code></td><td>2</td></tr>
 * <tr><td>15</td><td>private</td><td><code>jumpAddressListExtraParams</code></td><td>2</td></tr>
 * <tr><td>16</td><td>private</td><td><code>jumpAddressListReportToDra</code></td><td>3</td></tr>
 * <tr><td>17</td><td>private</td><td><code>jumpAddressListReportToDraSwitchOn</code></td><td>0</td></tr>
 * <tr><td>18</td><td>private</td><td><code>jumpAddressListRouterParams</code></td><td>2</td></tr>
 * <tr><td>19</td><td>private</td><td><code>prepareLoadBundle</code></td><td>2</td></tr>
 * <tr><td>20</td><td>public</td><td><code>prepareLoadBundleReportToDra</code></td><td>4</td></tr>
 * <tr><td>21</td><td>private</td><td><code>startActivityDirect</code></td><td>3</td></tr>
 * <tr><td>22</td><td>public</td><td><code>onSuccess</code></td><td>0</td></tr>
 * <tr><td>23</td><td>private</td><td><code>startActivityForResult</code></td><td>4</td></tr>
 * <tr><td>24</td><td>public</td><td><code>startAddressListDynamic</code></td><td>4</td></tr>
 * <tr><td>25</td><td>public</td><td><code>startAddressListFormApplets</code></td><td>3</td></tr>
 * <tr><td>26</td><td>public</td><td><code>onComplete</code></td><td>0</td></tr>
 * <tr><td>27</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>28</td><td>public</td><td><code>onComplete</code></td><td>1</td></tr>
 * <tr><td>29</td><td>public</td><td><code>startAddressListFormH5</code></td><td>1</td></tr>
 * <tr><td>30</td><td>public</td><td><code>startEditNewEasyBuyAddressDynamic</code></td><td>4</td></tr>
 * <tr><td>31</td><td>public</td><td><code>startEditOrderAddressDynamic</code></td><td>4</td></tr>
 * <tr><td>32</td><td>public</td><td><code>startEditOrderAddressListFloorDynamic</code></td><td>1</td></tr>
 * <tr><td>33</td><td>public</td><td><code>startNewEasyAddressListDynamic</code></td><td>2</td></tr>
 * <tr><td>34</td><td>public</td><td><code>startEditOrderAddressListFloorDynamic</code></td><td>4</td></tr>
 * <tr><td>35</td><td>public</td><td><code>startNewEasyAddressListDynamic</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkAddressHelper {
    public static final String ACTIVITY_REQUEST_CODE = "requestCode";
    public static final String ACTIVITY_TITLE = "title";
    private static final String BLACK_BUSINESS_TYPE_LIST = "blackBusinessTypeList";
    private static final String BLACK_SOURCE_TAG = "blackSourceTag";
    public static String BUNDLE_NAME = "com.jd.lib.address";
    public static final String COME_FROM_EMPTY_ADDRESS = "empty_address";
    private static final String CONFIGNAME_SWITCH_BRIDGE_TO_H5_ADDRESS_LIST = "bridgeToH5AddressList";
    private static final String CONFIGNAME_SWITCH_JUMP_ADDRESS_LIST_SCENE_TO_DRA = "jumpAddressListScene";
    public static final String DEEP_LINK_ADDRESS_HELPER_METHOD = "deepLinkAddressHelperMethod";
    private static final String DEEP_LINK_BRIDGE_TO_H5_ADDRESS = "deepLinkBridgeToH5Address";
    private static final String ENABLE_DEEP_LINK_BRIDGE = "enableDeepLinkBridge";
    private static final String H5_ADDRESS_BRIDGE_BLACK_BUS_TYPE = "H5AddressBridgeBlackBusinessType";
    private static final String H5_ADDRESS_BRIDGE_BLACK_SOURCE_TAG = "h5AddressBridgeBlackSourceTag";
    public static final String INTENT_EXTAS_ADDRESS_TAG_LIST = "addressTagList";
    public static final String INTENT_EXTAS_PAGE_TYPE = "PageType";
    public static final String INTENT_EXTAS_SELECTED_ADDRESS_TAG = "selectedAddressTag";
    public static final String INTENT_EXTAS_SHOW_LOCATION = "show_location";
    private static final String JDMOBILECONFIG_NAMESPACE = "JDSettlement";
    private static final String KEY_SWITCH_ENABLE_BRIDGE_TO_H5_ADDRESS_LIST = "enableBridgeToH5AddressList";
    private static final String KEY_SWITCH_ENABLE_REPORT_TO_DRA = "enableReport";
    public static final int PAGE_TYPE_NEW = 1;
    public static final int PAGE_TYPE_SAVE = 2;
    public static final String REPORT_JUMP_ADDRESS_BUNDLE = "18_3";
    public static final String REPORT_JUMP_ADDRESS_LIST_SCENE = "18_1";
    public static final String REPORT_JUMP_ADDRESS_PREPARE_LOAD_BUNDLE = "18_2";
    private static final String STATE_CLOSE_SWITCH = "0";
    private static final String STATE_OPEN_SWITCH = "1";
    public static RouterEntry routerEntry;
    public static IRouterParams routerParams;

    private static boolean bridgeToH5AddressListSwitchOn() {
        return TextUtils.equals("1", JDMobileConfig.getInstance().getConfig("JDSettlement", CONFIGNAME_SWITCH_BRIDGE_TO_H5_ADDRESS_LIST, KEY_SWITCH_ENABLE_BRIDGE_TO_H5_ADDRESS_LIST, "0"));
    }

    private static RouterEntry buildAddressListRouterEntry(String text2, String text22, String text3) {
        RouterEntry routerEntry2 = new RouterEntry();
        routerEntry2.extraData(getAddressListRouterJSONObject(text2, text22, text3).toString());
        return routerEntry2;
    }

    private static boolean checkBlackList(String text2, String text22, String text3) {
        List listOptParseArray;
        String config = JDMobileConfig.getInstance().getConfig("JDSettlement", text2, text22, "");
        if (TextUtils.isEmpty(config) || (listOptParseArray = JDJSON.optParseArray(config, String.class)) == null || listOptParseArray.isEmpty()) {
            return false;
        }
        return listOptParseArray.contains(text3);
    }

    public static boolean checkDeepLinkBridgeToH5Address() {
        return TextUtils.equals("1", getConfigValue(DEEP_LINK_BRIDGE_TO_H5_ADDRESS, ENABLE_DEEP_LINK_BRIDGE));
    }

    private static boolean checkDeepLinkBridgeToH5AddressList(String text2, String text22) {
        if (!TextUtils.isEmpty(text2) && checkBlackList(H5_ADDRESS_BRIDGE_BLACK_SOURCE_TAG, BLACK_SOURCE_TAG, text2)) {
            return false;
        }
        if (TextUtils.isEmpty(text22) || !checkBlackList(H5_ADDRESS_BRIDGE_BLACK_BUS_TYPE, BLACK_BUSINESS_TYPE_LIST, text22)) {
            return checkDeepLinkBridgeToH5Address();
        }
        return false;
    }

    private static boolean checkDeepLinkHost(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return false;
        }
        com.jingdong.sdk.deeplink.a aVarD = com.jingdong.sdk.deeplink.b.a().d(new DeepLinkUri.Builder().scheme("jingdong").host(text2).toString());
        return (aVarD == null || TextUtils.isEmpty(aVarD.b())) ? false : true;
    }

    public static JSONObject getAddressListRouterJSONObject(String text2, String text22, String text3) {
        JSONObject json2 = new JSONObject();
        try {
            json2.put("type", UnAddressConstants.ADDRESS_TYPE_LIST_2);
            JSONObject json22 = new JSONObject();
            json22.put("token", URLEncoder.encode("Ybi2c891CW9BsikJ52p+IwMGi3tkQWX3uZMJQ1M/cxo="));
            json22.put("sceneId", "receiveAddress");
            json22.put("channelsource", "3");
            json22.put("from", "receiveAddressOther");
            json22.put("selectable", !TextUtils.isEmpty(text2));
            json22.put("defaultSelection", "false");
            json22.put("bussinessType", text2);
            json22.put(JshopConst.JSKEY_COUPON_PLATFORM, text3);
            if (!TextUtils.isEmpty(text22)) {
                try {
                    json22.put("sourceMap", new JSONObject(text22));
                } catch (Exception error11) {
                    error11.printStackTrace();
                }
            }
            json2.put("params", json22);
        } catch (Exception error12) {
            if (Log.D) {
                Log.d("getAddressListRouterJSONObject", error12.getMessage());
            }
        }
        return json2;
    }

    private static String getBussinessType(Bundle bundle) {
        if (bundle == null) {
            return "";
        }
        String text2 = "bussinessType";
        if (!bundle.containsKey("bussinessType")) {
            text2 = AddressConstant.ADDRESS_LIST_BUSSINESS_TYPE_KEY;
            if (!bundle.containsKey(AddressConstant.ADDRESS_LIST_BUSSINESS_TYPE_KEY)) {
                return "";
            }
        }
        return bundle.getString(text2);
    }

    public static String getConfigValue(String text2, String text22) {
        return (TextUtils.isEmpty(text2) || TextUtils.isEmpty(text22)) ? "" : JDMobileConfig.getInstance().getConfig("JDSettlement", text2, text22, "0");
    }

    private static String getDeepLinkAddressHelperMethod(Bundle bundle) {
        return bundle == null ? "" : bundle.getString(DEEP_LINK_ADDRESS_HELPER_METHOD);
    }

    private static String getNoNeedBridgeToH5AddressType(Bundle bundle) {
        return bundle == null ? "" : bundle.getString("noNeedBridgeToH5Address");
    }

    private static String getPlatformType(Bundle bundle) {
        if (bundle == null) {
            return "";
        }
        String text2 = JshopConst.JSKEY_COUPON_PLATFORM;
        if (!bundle.containsKey(JshopConst.JSKEY_COUPON_PLATFORM)) {
            text2 = AddressConstant.ADDRESS_LIST_PLATFORM_TYPE_KEY;
            if (!bundle.containsKey(AddressConstant.ADDRESS_LIST_PLATFORM_TYPE_KEY)) {
                return "";
            }
        }
        return bundle.getString(text2);
    }

    private static String getSourceMap(Bundle bundle) {
        if (bundle == null) {
            return "";
        }
        String text2 = "sourceMap";
        if (!bundle.containsKey("sourceMap")) {
            text2 = AddressConstant.ADDRESS_LIST_SOURCE_MAP_KEY;
            if (!bundle.containsKey(AddressConstant.ADDRESS_LIST_SOURCE_MAP_KEY)) {
                return "";
            }
        }
        return bundle.getString(text2);
    }

    public static String getSourceMapJsonString(String text2, boolean flag) {
        JSONObject json2 = new JSONObject();
        try {
            json2.put(AddressConstant.ADDRESS_LIST_SOURCE_TAG_KEY, text2);
            json2.put(AddressConstant.ADDRESS_LIST_PLUS_KEY, flag);
        } catch (JSONException error11) {
            error11.printStackTrace();
        }
        return json2.toString();
    }

    private static String jumpAddressListExtraParams(Bundle bundle, String text2) {
        String string;
        String string2;
        String string3;
        String text22 = "";
        if (bundle == null) {
            return "";
        }
        try {
            JSONObject json2 = new JSONObject();
            if (bundle.containsKey("bussinessType")) {
                string = bundle.getString("bussinessType");
            } else {
                string = bundle.containsKey(AddressConstant.ADDRESS_LIST_BUSSINESS_TYPE_KEY) ? bundle.getString(AddressConstant.ADDRESS_LIST_BUSSINESS_TYPE_KEY) : "";
            }
            json2.put("business_type", string);
            if (bundle.containsKey("sourceMap")) {
                string2 = bundle.getString("sourceMap");
            } else {
                string2 = bundle.containsKey(AddressConstant.ADDRESS_LIST_SOURCE_MAP_KEY) ? bundle.getString(AddressConstant.ADDRESS_LIST_SOURCE_MAP_KEY) : "";
            }
            if (!TextUtils.isEmpty(string2)) {
                try {
                    json2.put("sourceMap", new JSONObject(string2));
                } catch (Exception error11) {
                    error11.printStackTrace();
                }
            }
            if (!bundle.containsKey(JshopConst.JSKEY_COUPON_PLATFORM)) {
                if (bundle.containsKey(AddressConstant.ADDRESS_LIST_PLATFORM_TYPE_KEY)) {
                    string3 = bundle.getString(AddressConstant.ADDRESS_LIST_PLATFORM_TYPE_KEY);
                }
                json2.put(JshopConst.JSKEY_COUPON_PLATFORM, text22);
                json2.put("position", text2);
                return json2.toString();
            }
            string3 = bundle.getString(JshopConst.JSKEY_COUPON_PLATFORM);
            text22 = string3;
            json2.put(JshopConst.JSKEY_COUPON_PLATFORM, text22);
            json2.put("position", text2);
            return json2.toString();
        } catch (Exception error12) {
            return error12.getMessage();
        }
    }

    private static void jumpAddressListReportToDra(String text2, String text22, String text3) {
        try {
            if (jumpAddressListReportToDraSwitchOn()) {
                HashMap map = new HashMap();
                map.put("function", "DeepLinkAddressHelper");
                map.put("errCode", "993");
                map.put("errMsg", text2);
                map.put("url", text22);
                map.put(CartDraUtil.DRA_KEY_PARAM, "");
                JSONObject json2 = new JSONObject();
                json2.put("scene", text2);
                json2.put("resultCode", "");
                json2.put("errorMsg", "");
                json2.put(CartDraUtil.DRA_KEY_EXTRA_PARAMS, text3);
                map.put("exception", json2.toString());
                map.put("occurTime", ExceptionReporter.getCurrentMicrosecond());
                ExceptionReporter.sendExceptionData(JdSdk.getInstance().getApplicationContext(), map);
            }
        } catch (Exception error11) {
            if (Log.D) {
                error11.printStackTrace();
            }
        }
    }

    private static boolean jumpAddressListReportToDraSwitchOn() {
        return TextUtils.equals("1", JDMobileConfig.getInstance().getConfig("JDSettlement", CONFIGNAME_SWITCH_JUMP_ADDRESS_LIST_SCENE_TO_DRA, KEY_SWITCH_ENABLE_REPORT_TO_DRA, "0"));
    }

    private static String jumpAddressListRouterParams(String text2, String text22) {
        try {
            if (!TextUtils.isEmpty(text2)) {
                JSONObject json2 = new JSONObject(text2);
                json2.put("position", text22);
                return json2.toString();
            }
        } catch (Exception error11) {
            if (Log.D) {
                Log.d("jumpAddressListRouterParams", RiskExitCause.Exception + error11.getMessage());
            }
        }
        return text2;
    }

    private static boolean prepareLoadBundle(Context context, AuraInstallRequest.IOnSuccessListener iOnSuccessListener) {
        if (AuraBundleConfig.getInstance().isBundlePreparedV2(BUNDLE_NAME)) {
            return true;
        }
        ((IAuraInstallManager) AuraServiceLoader.get(context, IAuraInstallManager.class)).startInstall(context, new AuraInstallRequest.Builder().setBundleName(BUNDLE_NAME).setAuraInstallStyle(AuraInstallRequest.AURA_INSTALL_STYLE1).addOnSuccessListener(iOnSuccessListener).build());
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void prepareLoadBundleReportToDra(Context context, String text2, Bundle bundle, String text22) {
        try {
            jumpAddressListReportToDra(text22, context.getClass().getSimpleName(), jumpAddressListExtraParams(bundle, text2));
        } catch (Exception error11) {
            if (Log.D) {
                error11.printStackTrace();
            }
        }
    }

    private static void startActivityDirect(final Context context, final String text2, final Bundle bundle) {
        if (context != null && prepareLoadBundle(context, new AuraInstallRequest.IOnSuccessListener() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkAddressHelper.1
            @Override // com.jingdong.aura.provided.api.AuraInstallRequest.IOnSuccessListener
            public void onSuccess() {
                if (context != null) {
                    DeepLinkAddressHelper.prepareLoadBundleReportToDra(context, text2 + " startActivityDirect", bundle, DeepLinkAddressHelper.REPORT_JUMP_ADDRESS_PREPARE_LOAD_BUNDLE);
                    DeepLinkCommonHelper.startActivityDirect(context, text2, bundle);
                }
            }
        })) {
            prepareLoadBundleReportToDra(context, text2 + " startActivityDirect", bundle, REPORT_JUMP_ADDRESS_BUNDLE);
            DeepLinkCommonHelper.startActivityDirect(context, text2, bundle);
        }
    }

    private static void startActivityForResult(final Activity activity, final String text2, final Bundle bundle, final int index) {
        if (activity != null && prepareLoadBundle(activity, new AuraInstallRequest.IOnSuccessListener() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkAddressHelper.2
            @Override // com.jingdong.aura.provided.api.AuraInstallRequest.IOnSuccessListener
            public void onSuccess() {
                if (activity != null) {
                    DeepLinkAddressHelper.prepareLoadBundleReportToDra(activity, text2 + " startActivityForResult", bundle, DeepLinkAddressHelper.REPORT_JUMP_ADDRESS_PREPARE_LOAD_BUNDLE);
                    DeepLinkCommonHelper.startActivityForResult(activity, text2, bundle, index);
                }
            }
        })) {
            prepareLoadBundleReportToDra(activity, text2 + " startActivityForResult", bundle, REPORT_JUMP_ADDRESS_BUNDLE);
            DeepLinkCommonHelper.startActivityForResult(activity, text2, bundle, index);
        }
    }

    public static void startAddressListDynamic(Context context, Bundle bundle, boolean flag, int index) {
        String text2;
        String deepLinkAddressHelperMethod = getDeepLinkAddressHelperMethod(bundle);
        String noNeedBridgeToH5AddressType = getNoNeedBridgeToH5AddressType(bundle);
        if (checkDeepLinkBridgeToH5Address() && TextUtils.isEmpty(deepLinkAddressHelperMethod) && !TextUtils.equals(noNeedBridgeToH5AddressType, "settlement")) {
            jumpAddressListReportToDra(REPORT_JUMP_ADDRESS_LIST_SCENE, context.getClass().getSimpleName(), jumpAddressListExtraParams(bundle, "checkDeepLinkBridgeToH5Address"));
            UnAddressSelectUtils.jumpToList2(context, getAddressListRouterJSONObject(getBussinessType(bundle), getSourceMap(bundle), getPlatformType(bundle)).toString(), index);
            return;
        }
        if (ABTestUtils.shouldUseDialogAware("settlement")) {
            text2 = (bundle == null || !bundle.getBoolean(AddressConstant.INTENT_EXTRAS_ADDRESS_LIST_LAYER_FLAG, false)) ? DeepLinkCommonHelper.HOST_ADDRESSLISTFOLD_ACTIVITY : DeepLinkCommonHelper.HOST_POPUP_ADDRESSLISTFOLD_ACTIVITY;
        } else {
            text2 = (bundle == null || !bundle.getBoolean(AddressConstant.INTENT_EXTRAS_ADDRESS_LIST_LAYER_FLAG, false)) ? DeepLinkCommonHelper.HOST_ADDRESSLIST_ACTIVITY : DeepLinkCommonHelper.HOST_POPUP_ADDRESSLIST_ACTIVITY;
        }
        if (checkDeepLinkHost(text2) && DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(29))) {
            jumpAddressListReportToDra(REPORT_JUMP_ADDRESS_LIST_SCENE, context.getClass().getSimpleName(), jumpAddressListExtraParams(bundle, "checkDeepLinkHost"));
            if (flag) {
                startActivityForResult((Activity) context, text2, bundle, index);
            } else {
                startActivityDirect(context, text2, bundle);
            }
        }
    }

    public static void startAddressListFormApplets(Context context, JDJSONObject jDJSONObject, RouterEntry routerEntry2) {
        if (Log.D) {
            StringBuilder sb2 = new StringBuilder("jsonParam=");
            sb2.append(jDJSONObject == null ? "jsonParam is null" : jDJSONObject.toString());
            Log.d("startAddressListFormApplets", sb2.toString());
        }
        if (Log.D) {
            Log.d("startAddressListFormApplets", "context=".concat(context == null ? "context is null" : "context is not null"));
        }
        if (Log.D) {
            Log.d("startAddressListFormApplets", "routerEntry=".concat(routerEntry == null ? "routerEntry is null" : "routerEntry is not null"));
        }
        if (context == null || jDJSONObject == null || routerEntry2 == null) {
            return;
        }
        routerEntry = routerEntry2;
        String strOptString = jDJSONObject.optString("bussinessType");
        JDJSONObject jDJSONObjectOptJSONObject = jDJSONObject.optJSONObject("sourceMap");
        final String strOptString2 = jDJSONObject.optString(JshopConst.JSKEY_COUPON_PLATFORM);
        Bundle bundle = new Bundle();
        bundle.putString(AddressConstant.ADDRESS_LIST_BUSSINESS_TYPE_KEY, strOptString);
        if (jDJSONObjectOptJSONObject != null) {
            bundle.putString(AddressConstant.ADDRESS_LIST_SOURCE_MAP_KEY, jDJSONObjectOptJSONObject.toString());
        }
        bundle.putString(AddressConstant.ADDRESS_LIST_PLATFORM_TYPE_KEY, strOptString2);
        bundle.putString(DEEP_LINK_ADDRESS_HELPER_METHOD, "startAddressListFormApplets");
        if (!bridgeToH5AddressListSwitchOn()) {
            startAddressListDynamic(context, bundle, false, 0);
            return;
        }
        jumpAddressListReportToDra(REPORT_JUMP_ADDRESS_LIST_SCENE, context.getClass().getSimpleName(), jumpAddressListExtraParams(bundle, "bridgeToH5FormApplets"));
        JDRouter.build(context, JDRouter.to("JDBWebAddressModule", "pushWebView").build()).setRouterEntry(buildAddressListRouterEntry(strOptString, jDJSONObjectOptJSONObject != null ? jDJSONObjectOptJSONObject.toString() : "", strOptString2)).callBackListener(new CallBackWithReturnListener() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkAddressHelper.4
            @Override // com.jingdong.common.unification.router.CallBackListener
            public void onComplete() {
            }

            @Override // com.jingdong.common.unification.router.CallBackListener
            public void onError(int index) {
                if (DeepLinkAddressHelper.routerEntry != null) {
                    DeepLinkAddressHelper.routerEntry = null;
                }
            }

            @Override // com.jingdong.common.unification.router.CallBackWithReturnListener
            public void onComplete(Object obj) {
                BridgeToUserInfoH5List bridgeToUserInfoH5List;
                UserInfo userInfo;
                if ((obj instanceof JSONObject) && DeepLinkAddressHelper.routerEntry != null && TextUtils.equals("applets", strOptString2) && (bridgeToUserInfoH5List = (BridgeToUserInfoH5List) JDJSON.parseObject(obj.toString(), BridgeToUserInfoH5List.class)) != null && (userInfo = BridgeToUserAddressH5.toUserInfo(bridgeToUserInfoH5List.selectAddress)) != null && userInfo.getUserAddress() != null) {
                    String jsonString = JDJSON.toJSONString(userInfo.getUserAddress());
                    CallBackListener callBackListener = DeepLinkAddressHelper.routerEntry.callBackListener;
                    if (callBackListener instanceof CallBackWithReturnListener) {
                        ((CallBackWithReturnListener) callBackListener).onComplete(jsonString);
                    }
                }
                if (DeepLinkAddressHelper.routerEntry != null) {
                    DeepLinkAddressHelper.routerEntry = null;
                }
            }
        }).open();
    }

    public static void startAddressListFormH5(IRouterParams iRouterParams) {
        if (iRouterParams == null) {
            return;
        }
        if (iRouterParams.get$context() == null || TextUtils.isEmpty(iRouterParams.get$routerParam())) {
            JSONObject json2 = new JSONObject();
            try {
                json2.put("status", -1);
                json2.put("msg", "error params");
            } catch (JSONException error11) {
                error11.printStackTrace();
            }
            iRouterParams.onCallBack(json2.toString());
            return;
        }
        routerParams = iRouterParams;
        try {
            JSONObject json22 = new JSONObject(iRouterParams.get$routerParam());
            String strOptString = json22.optString("bussinessType");
            JSONObject jsonObjectOptJSONObject = json22.optJSONObject("sourceMap");
            final String strOptString2 = json22.optString(JshopConst.JSKEY_COUPON_PLATFORM);
            if (bridgeToH5AddressListSwitchOn()) {
                jumpAddressListReportToDra(REPORT_JUMP_ADDRESS_LIST_SCENE, iRouterParams.get$context().getClass().getSimpleName(), jumpAddressListRouterParams(iRouterParams.get$routerParam(), "startAddressListFormH5"));
                JDRouter.build(iRouterParams.get$context(), JDRouter.to("JDBWebAddressModule", "pushWebView").build()).setRouterEntry(buildAddressListRouterEntry(strOptString, jsonObjectOptJSONObject != null ? jsonObjectOptJSONObject.toString() : "", strOptString2)).callBackListener(new CallBackWithReturnListener() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkAddressHelper.3
                    @Override // com.jingdong.common.unification.router.CallBackListener
                    public void onComplete() {
                    }

                    @Override // com.jingdong.common.unification.router.CallBackListener
                    public void onError(int index) {
                        IRouterParams iRouterParams2 = DeepLinkAddressHelper.routerParams;
                        if (iRouterParams2 != null) {
                            iRouterParams2.onCallBack(null);
                            DeepLinkAddressHelper.routerParams = null;
                        }
                    }

                    @Override // com.jingdong.common.unification.router.CallBackWithReturnListener
                    public void onComplete(Object obj) {
                        BridgeToUserInfoH5List bridgeToUserInfoH5List;
                        UserInfo userInfo;
                        if ((obj instanceof JSONObject) && DeepLinkAddressHelper.routerParams != null && TextUtils.equals(CartTaroUtils.KEY_H5, strOptString2) && (bridgeToUserInfoH5List = (BridgeToUserInfoH5List) JDJSON.parseObject(obj.toString(), BridgeToUserInfoH5List.class)) != null && (userInfo = BridgeToUserAddressH5.toUserInfo(bridgeToUserInfoH5List.selectAddress)) != null && userInfo.getUserAddress() != null) {
                            String jsonString = JDJSON.toJSONString(userInfo.getUserAddress());
                            try {
                                if (!TextUtils.isEmpty(jsonString)) {
                                    DeepLinkAddressHelper.routerParams.onCallBack(new JSONObject(jsonString));
                                }
                            } catch (Exception error12) {
                                if (Log.D) {
                                    error12.printStackTrace();
                                }
                            }
                        }
                        if (DeepLinkAddressHelper.routerParams != null) {
                            DeepLinkAddressHelper.routerParams = null;
                        }
                    }
                }).open();
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString(AddressConstant.ADDRESS_LIST_BUSSINESS_TYPE_KEY, strOptString);
            if (jsonObjectOptJSONObject != null) {
                bundle.putString(AddressConstant.ADDRESS_LIST_SOURCE_MAP_KEY, jsonObjectOptJSONObject.toString());
            }
            bundle.putString(AddressConstant.ADDRESS_LIST_PLATFORM_TYPE_KEY, strOptString2);
            if (Log.D) {
                Log.d("startAddressListFormH5", "bussinessType=" + strOptString + " sourceMap=" + jsonObjectOptJSONObject.toString() + " platformType=" + strOptString2);
            }
            bundle.putString(DEEP_LINK_ADDRESS_HELPER_METHOD, "startAddressListFormH5");
            startAddressListDynamic(iRouterParams.get$context(), bundle, false, 0);
        } catch (Exception error12) {
            if (Log.D) {
                error12.printStackTrace();
            }
        }
    }

    public static void startEditNewEasyBuyAddressDynamic(Context context, Bundle bundle, boolean flag, int index) {
        if (checkDeepLinkHost(DeepLinkCommonHelper.HOST_EDITNEWEASYBUYADDRESS_ACTIVITY) && DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(29))) {
            if (flag) {
                startActivityForResult((Activity) context, DeepLinkCommonHelper.HOST_EDITNEWEASYBUYADDRESS_ACTIVITY, bundle, index);
            } else {
                startActivityDirect(context, DeepLinkCommonHelper.HOST_EDITNEWEASYBUYADDRESS_ACTIVITY, bundle);
            }
        }
    }

    public static void startEditOrderAddressDynamic(Context context, Bundle bundle, boolean flag, int index) {
        String text2 = ABTestUtils.shouldUseDialogAware("settlement") ? DeepLinkCommonHelper.HOST_EDITORDERADDRESSFOLD_ACTIVITY : DeepLinkCommonHelper.HOST_EDITORDERADDRESS_ACTIVITY;
        if (bundle != null && bundle.getBoolean(AddressConstant.INTENT_EXTRAS_ADDRESS_LAYER_FLAG, false)) {
            text2 = DeepLinkCommonHelper.HOST_POPUP_EDITORDERADDRESS_ACTIVITY;
        }
        if (checkDeepLinkHost(text2) && DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(29))) {
            if (flag) {
                startActivityForResult((Activity) context, text2, bundle, index);
            } else {
                startActivityDirect(context, text2, bundle);
            }
        }
    }

    public static void startEditOrderAddressListFloorDynamic(Context context) {
        startEditOrderAddressListFloorDynamic(context, null, false, 0);
    }

    public static void startNewEasyAddressListDynamic(Context context, Bundle bundle) {
        startNewEasyAddressListDynamic(context, bundle, false, 0);
    }

    public static void startEditOrderAddressListFloorDynamic(Context context, Bundle bundle, boolean flag, int index) {
        startAddressListDynamic(context, bundle, flag, index);
    }

    public static void startNewEasyAddressListDynamic(Context context, Bundle bundle, boolean flag, int index) {
        startAddressListDynamic(context, bundle, flag, index);
    }
}
