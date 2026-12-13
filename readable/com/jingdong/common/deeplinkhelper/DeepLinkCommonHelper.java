package com.jingdong.common.deeplinkhelper;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.jd.framework.json.JDJSONObject;
import com.jd.lib.productdetail.core.floor.FloorBussinessName;
import com.jdpay.bury.SessionPack;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.AppProperties;
import com.jingdong.common.cart.CartCommonUtil;
import com.jingdong.common.combineOrders.CombineOrdersUtil;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.common.jump.JumpUtil;
import com.jingdong.common.login.LoginUserHelper;
import com.jingdong.common.promotelogin.PromoteEvent;
import com.jingdong.common.search.SearchConstants;
import com.jingdong.common.search.isv.ISVSearchListPageKeys;
import com.jingdong.common.web.CommonMHybridHelper;
import com.jingdong.common.web.WebHybridUtils;
import com.jingdong.common.web.WebJumpUtils;
import com.jingdong.common.web.WebOfflineLoaderManager;
import com.jingdong.common.web.WebPreLoadHelper;
import com.jingdong.common.web.ui.CommonMHelper;
import com.jingdong.common.web.util.WebUtils;
import com.jingdong.common.web.xrender.XRenderHelper;
import com.jingdong.jdsdk.constant.CartConstant;
import com.jingdong.pdj.libcore.utils.HourlyGoAddressHelper;
import com.jingdong.pdj.libcore.watcher.HourlyGoObserverManager;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;

/**
 * 通用 DeepLink 路由与 HOST 常量表（原混淆类
 * {@code com.jingdong.common.deeplinkhelper.DeepLinkCommonHelper}，455 行）。
 *
 * <p>京东 H5/原生跳转的**通用路由层**：
 * <ul>
 *   <li>集中定义 **171 个 HOST_** 常量（{@code jingdong://<host>} 路由名）；</li>
 *   <li>{@link #startActivity}（原方法 startActivity，多参数重载）：登录态判断 + 开关 +
 *       Intent 组装 + 启动；</li>
 *   <li>{@link #startActivityDirect} / {@link #startActivityForResult}：直接/带结果启动；</li>
 *   <li>loginAndstartActivity*：未登录先跳登录，登录成功后继续；</li>
 *   <li>各类 startXxxActivity 便捷入口（商品/店铺/购物车/钱包/订单/Web…）。</li>
 * </ul>
 *
 * <h3>通用跳转链路</h3>
 * <pre>
 * 调用方（运营位/H5/业务）→ startActivity(ctx, host, bundle, needLogin, reqCode, ...)
 *   → isSwitchOpen（CCF 开关）
 *   → 需要登录 → loginAndstartActivity → LoginUserHelper → 登录后回调
 *   → handleStartActivity（Intent + Bundle + 目标类解析）
 *   → DeepLinkDispatch.startActivityDirect / startActivityForResult
 * </pre>
 *
 * <h3>HOST 常量</h3>
 * <p>171 个常量见 `DEEPLINK_ROUTES.md`「四、HOST 常量表」；常用如：
 * {@code HOST_SHOPPINGCART}（购物车）、{@code HOST_PRODUCT_LIST}（商品列表）、
 * {@code HOST_MY_WALLET}（钱包）、{@code HOST_ORDER_LIST}（订单）、
 * {@code HOST_WEB_ACTIVITY}（WebView）。
 *
 * <h3>方法矩阵（25 个）</h3>
 * <table border="1">
 * <tr><th>分组</th><th>方法</th><th>语义</th></tr>
 * <tr><td>通用</td><td>startActivity / Direct / ForResult（+NeedLogin）</td><td>登录态 + 开关 + 启动</td></tr>
 * <tr><td>登录后</td><td>loginAndstartActivity / ForResult</td><td>未登录先跳登录</td></tr>
 * <tr><td>业务</td><td>startProductListActivity / startShopActivity / startShoppingCartActivity</td><td>商品/店铺/购物车</td></tr>
 * <tr><td>业务</td><td>startMyWalletActivity / startMyGiftCardActivity / startOrderListActivity</td><td>钱包/礼品卡/订单</td></tr>
 * <tr><td>业务</td><td>startWebActivity / startPaperBookActivity / startServiceTerrain</td><td>Web/纸质书/服务地形</td></tr>
 * <tr><td>辅助</td><td>handleStartActivity / isSwitchOpen / addWaiMaiParams</td><td>Intent 组装/开关/外卖参数</td></tr>
 * </table>
 *
 * <p>可读化说明：方法已加中文语义注释；HOST 常量保留原常量名（对外引用）。
 */
public class DeepLinkCommonHelper {
    public static final String BUNDLE_KEY_JD_READ_ACTIVITY_BOOKID = "bookId";
    public static final String HOST_ABOUT_ACTIVITY = "aboutkactivity";
    public static final String HOST_ADDRESSLISTFOLD_ACTIVITY = "addresslistfold";
    public static final String HOST_ADDRESSLIST_ACTIVITY = "addresslist";
    public static final String HOST_AIRTICKET_FLIGHT_LIST_ACTIVITY = "flightlistactivity";
    public static final String HOST_AIRTICKET_FLIGHT_ORDER_LIST_ACTIVITY = "flightorderlistactivity";
    public static final String HOST_AIRTICKET_FLIGHT_SEARCH_ACTIVITY = "flightsearchactivity";
    public static final String HOST_AIRTICKET_INT_FLIGHT_LIST_ACTIVITY = "intflightlistactivity";
    public static final String HOST_BABEL_VIDEO_ACTIVITY = "babelvideoactivity";
    public static final String HOST_BINDING_CARD_LIST_ACTIVITY = "binding_card_list";
    public static final String HOST_BUYASKLIST_ACTIVITY = "buyasklistactivity";
    public static final String HOST_CATEGORY_PRODUCT_LIST_ACTIVITY = "categorylistpageactivity";
    public static final String HOST_CHANNELPRODUCTLIST_ACTIVITY = "channelproductlistactivity";
    public static final String HOST_CHANNELSEARCH_ACTIVITY = "channelsearchactivity";
    public static final String HOST_CHARGE_CITY_ACTIVITY = "chargecityactivity";
    public static final String HOST_CHAT_BACKGROUND_SETTING_ACTIVITY = "chat_background_setting_activity";
    public static final String HOST_COMMERCIALRULE_ACTIVITY = "commercialruleactivity";
    public static final String HOST_COMPLETEORDER_ACTIVITY = "completeorderactivity";
    public static final String HOST_COMPLETE_ORDER_ACTIVITY = "completeorderactivity";
    public static final String HOST_COMPLETE_ORDER_LIST_ACTIVITY = "completeOrderListActivity";
    public static final String HOST_COMPLETE_ORDER_LIST_FOLD_ACTIVITY = "completeorderlistfoldactivity";
    public static final String HOST_CONVERGE_LIST = "productlistConverge";
    public static final String HOST_COOIMAGE = "cooimage";
    public static final String HOST_COUPONCENTER_ACTIVITY = "couponcenter";
    public static final String HOST_CROSSCATEGORY_LIST = "productlistCrossCategory";
    public static final String HOST_DOLPHIN_ACTIVITY = "dolphinactivity";
    public static final String HOST_EDITNEWEASYBUYADDRESS_ACTIVITY = "editneweasybuyaddress";
    public static final String HOST_EDITORDERADDRESSFOLD_ACTIVITY = "editorderaddressfold";
    public static final String HOST_EDITORDERADDRESSLISTACT_ACTIVITY = "editorderaddresslistAct";
    public static final String HOST_EDITORDERADDRESSLISTFLOOR_ACTIVITY = "editorderaddresslistfloor";
    public static final String HOST_EDITORDERADDRESSLIST_ACTIVITY = "editorderaddresslist";
    public static final String HOST_EDITORDERADDRESS_ACTIVITY = "editorderaddress";
    public static final String HOST_ENJOYBUY_ACTIVITY = "enjoybuymainactivity";
    public static final String HOST_ENJOYBUY_BRAND_ACTIVITY = "enjoybuybrandactivity";
    public static final String HOST_EVALUATE_ACTIVITY = "evaluateunite";
    public static final String HOST_EVALUATE_CENTER_MAIN = "evaluatecentermain";
    public static final String HOST_EVALUATE_COMMENT_FLOOR = "commentfloor";
    public static final String HOST_EVALUATE_COMMENT_INPUT = "commentinput";
    public static final String HOST_EVALUATE_DETAIL_ACTIVITY = "evaluatedetail";
    public static final String HOST_EVALUATE_RATE_CENTER = "rateCenter";
    public static final String HOST_EVALUATE_SECOND_REPLY = "commentsecondreply";
    public static final String HOST_EVALUATE_UGC_CONTENT = "shareOrderUgcContent";
    public static final String HOST_FEEDBACK_ACTIVITY = "feedbackactivity";
    public static final String HOST_FLIGHTSEARCH_ACTIVITY = "flightsearchactivity";
    public static final String HOST_FLOAT_VIEW_ACTIVITY = "floatviewactivity";
    public static final String HOST_FLOAT_VIEW_ACTIVITY_TASK = "taskfloatviewhomeactivity";
    public static final String HOST_GAMECHARGEDETAIL_ACTIVITY = "gamechargedetailAct";
    public static final String HOST_GAME_CHARGE_COUPON_ACTIVITY = "gamechargecouponactivity";
    public static final String HOST_GIFT_POOL_ACTIVITY = "giftpoolactivity";
    public static final String HOST_GIFT_SHOPPING_ACTIVITY = "giftshoppingactivity";
    public static final String HOST_H5_VIDEO_PLAY_ACTIVITY = "h5videoplayactivity";
    public static final String HOST_HOME_DEF_TAB_SELECT_ACTIVITY = "homedeftabselectactivity";
    public static final String HOST_HOME_OVERSEA_SELECT_ACTIVITY = "homeoverseaselectactivity";
    public static final String HOST_HOURREACHPRODUCTLIST_ACTIVITY = "hourreachproductlistactivity";
    public static final String HOST_HOURSEARCH_ACTIVITY = "hoursearchactivity";
    public static final String HOST_HYBIRD_ACTIVITY = "hybirdactivity";
    public static final String HOST_IDCARDUPLOAD_ACTIVITY = "idcarduploadactivity";
    public static final String HOST_IMAGE_ACTIVITY = "imageactivity";
    public static final String HOST_INTELLIGENT_ASSISTANT = "intelligent_assistant";
    public static final String HOST_INTELLIGENT_ASSISTANT_CHAT_TIMBRE = "intelligent_assistant_chat_timbre";
    public static final String HOST_INTELLIGENT_ASSISTANT_LOGIN_GUIDE_PAGE = "intelligent_assistant_login_guide_page";
    public static final String HOST_INTELLIGENT_ASSISTANT_MALL = "intelligent_assistant_mall";
    public static final String HOST_INTELLIGENT_ASSISTANT_NICKNAME_MODIFICATION = "intelligent_assistant_nickname_modification";
    public static final String HOST_INTELLIGENT_ASSISTANT_SETTING = "intelligent_assistant_setting";
    public static final String HOST_INTELLIGENT_ASSISTANT_SKILL_INTRODUCTION = "intelligent_assistant_skill_introduction";
    public static final String HOST_INTELLIGENT_ASSISTANT_VOICE_REPORT_CONTROL = "intelligent_assistant_voice_report_control";
    public static final String HOST_JDGAME_ACTIVITY = "jdgameactivity";
    public static final String HOST_JDMOBILE_CHANNEL_ACTIVITY = "jdmobilechannel";
    public static final String HOST_JD_COMMON_DYNAMIC_ACTIVITY = "dynamiccommonactivity";
    public static final String HOST_JD_READ_ACTIVITY = "jdread";
    public static final String HOST_JD_TASK_CLEAR_ACTIVITY = "jdtaskclearactivity";
    public static final String HOST_JD_TO_MOBIKE = "jdToMobike";
    public static final String HOST_JSHOP_ACTIVITY_ACTIVITY = "jshopActivity";
    public static final String HOST_JSHOP_COUPONS_LIST_ACTIVITY = "jshopcouponslist";
    public static final String HOST_JSHOP_DYNAMIC_ACTIVITY = "jshopdynamic";
    public static final String HOST_JSHOP_DYNAMIC_ACTIVITY_ORIGIN = "jshopdynamic_origin";
    public static final String HOST_JSHOP_DYNAMIC_DETAIL = "jshopdynamicdetail";
    public static final String HOST_JSHOP_DYNAMIC_MORE_PRODUCTS_ACTIVITY = "jshopdynamicmoreproducts";
    public static final String HOST_JSHOP_DYNAMIC_SET_ACTIVITY = "jshopdynamicsetactivity";
    public static final String HOST_JSHOP_DYNA_FRAGMENT_ACTIVITY = "jshopdynafragmentact";
    public static final String HOST_JSHOP_LABEL_ACTIVITY = "jshoplabelactivity";
    public static final String HOST_JSHOP_MEMBER_ACTIVITY = "jshopmemberactivity";
    public static final String HOST_JSHOP_MEMBER_ACTIVITY_ORIGIN = "jshopmemberactivity_origin";
    public static final String HOST_JSHOP_NEW_ACTIVITY = "jshopnew";
    public static final String HOST_JSHOP_NEW_ACTIVITY_ORIGIN = "jshopnew_origin";
    public static final String HOST_JSHOP_NOPAYPIN_ACTIVITY = "jshopnopaypinactivity";
    public static final String HOST_JSHOP_PRAISED_DYNAMIC_ACTIVITY = "jshoppraisedynamicactivity";
    public static final String HOST_JSHOP_PRODUCTLIST_ACTIVITY = "jshopproductlist";
    public static final String HOST_JSHOP_PRODUCTLIST_ACTIVITY_ORIGIN = "jshopproductlist_origin";
    public static final String HOST_JSHOP_PROMOTION_ACTIVITY = "jshoppromotion";
    public static final String HOST_JSHOP_PROMOTION_ACTIVITY_ORIGIN = "jshoppromotion_origin";
    public static final String HOST_JSHOP_RECOMMEND_PRODUCT_LIST = "jshoprecommendproductlist";
    public static final String HOST_JSHOP_SEARCH_ACTIVITY = "jshopsearchactivity";
    public static final String HOST_JSHOP_SEARCH_WORD_ACTIVITY = "jshopsearchword";
    public static final String HOST_JSHOP_SIGNUP_ACTIVITY = "jshopsignup";
    public static final String HOST_JSHOP_TAKE_COUPON_ACTIVITY = "jshoptakecoupon";
    public static final String HOST_JSHOP_TOPICWARE_ACTIVITY = "jshoptopicware";
    public static final String HOST_JSHOP_TOPICWARE_ACTIVITY_ORIGIN = "jshoptopicware_origin";
    public static final String HOST_LOGININ = "loginin";
    public static final String HOST_MAINSHOP = "mainshop";
    public static final String HOST_MAINSHOP_ORIGIN = "mainshop_origin";
    public static final String HOST_MARKET_HISTORY_ACTIVITY = "markethistory";
    public static final String HOST_MESSAGE_CENTER_ACTIVITY = "messagecenter_activity";
    public static final String HOST_MESSAGE_CENTER_SECOND_ACTIVITY = "messagecenteraccountactivity";
    public static final String HOST_MESSAGE_CENTER_SETTING_ACTIVITY = "messagecentersettingactivity";
    public static final String HOST_MESSAGE_CENTER_SHIELD_ACTIVITY = "messagecentershieldsubscriptionnumberactivity";
    public static final String HOST_MIAOSHA_ACTIVITY = "miaoshaactivity";
    public static final String HOST_MIAOSHA_BANNER_ACTIVITY = "miaoshabannerinner";
    public static final String HOST_MIAOSHA_BRANDINNER_ACTIVITY = "miaoshabrandinner";
    public static final String HOST_MIAOSHA_CATEGORY_ACTIVITY = "miaoshacategory";
    public static final String HOST_MIAOSHA_LIANGFAN_INNER_ACTIVITY = "liangfaninner";
    public static final String HOST_MIAOSHA_LIVE_PREDICT_ACTIVITY = "miaoshalivepredict";
    public static final String HOST_MIAOSHA_MYCONCERN_ACTIVITY = "miaoshamyconcern";
    public static final String HOST_MORESETTING_ACTIVITY = "moresettingactivity";
    public static final String HOST_MOVIE_ACTIVITY = "movieactivity";
    public static final String HOST_MULTISELLER_ACTIVITY = "multiselleractivity";
    public static final String HOST_MULTI_ADDRESS_ORDER_ACTIVITY = "multiaddressorder";
    public static final String HOST_MULTI_ADDRESS_ORDER_FOLD_ACTIVITY = "multiaddressorderfold";
    public static final String HOST_MYCOUPON_ACTIVITY = "my_coupon_activity";
    public static final String HOST_MY_COUPON_FETCH_LIST_ACTIVITY = "my_coupon_fetch_list_activity";
    public static final String HOST_MY_GIFT_CARD_ACTIVITY = "mygiftcardactivity";
    public static final String HOST_MY_MESSAGE_BOX_ACTIVITY = "mymessagebox";
    public static final String HOST_MY_WALLET_ACTIVITY = "mywalletactivity";
    public static final String HOST_MY_WALLET_ACTIVITY_PLATFORM = "myPlatformWallet";
    public static final String HOST_MY_WALLET_ACTIVITY_PLATFORM_NEW = "platformwalletnew";
    public static final String HOST_NETWORK_DIAGNOSE_ACTIVITY = "networkdiagnoseactivity";
    public static final String HOST_NEWEASYBUYADDRESSLIST_ACTIVITY = "neweasyaddresslist";
    public static final String HOST_NEWFILLORDER_ACTIVITY = "newfillorderactivity";
    public static final String HOST_NEWFILLORDER_FOLD_ACTIVITY = "newfillorderfoldactivity";
    public static final String HOST_NEW_CATEGORY_ACTIVITY = "newcategoryactivity";
    public static final String HOST_NEW_FEEDBACK_ACTIVITY = "newfeedbackactivity";
    public static final String HOST_ONEBOXLIST_ACTIVITY = "oneboxlistactivity";
    public static final String HOST_PHONECHARGEFLOWLIST_ACTIVITY = "phonechargeflowlistAct";
    public static final String HOST_PHONECHARGEFLOWORDERDETAIL_ACTIVITY = "phonechargefloworderdetailAct";
    public static final String HOST_PHONECHARGEORDERDETAIL_ACTIVITY = "phonechargeorderdetailAct";
    public static final String HOST_PHONECHARGEORDERLIST_ACTIVITY = "phonechargeorderlistAct";
    public static final String HOST_PHONECHARGE_ACTIVITY = "chargeactivity";
    public static final String HOST_PLATFORM_FEEDBACK_ACTIVITY = "platformfeedbackactivity";
    public static final String HOST_POPUPNEWFILLORDER_ACTIVITY = "popupnewfillorderactivity";
    public static final String HOST_POPUPNEWFILLORDER_FOLD_ACTIVITY = "popupnewfillorderfoldactivity";
    public static final String HOST_POPUP_ADDRESSLISTFOLD_ACTIVITY = "popupaddresslistfold";
    public static final String HOST_POPUP_ADDRESSLIST_ACTIVITY = "popupaddresslist";
    public static final String HOST_POPUP_EDITORDERADDRESS_ACTIVITY = "popupeditorderaddress";
    public static final String HOST_PRIVACY_POLICY_PAGE = "privacypolicypage";
    public static final String HOST_PRODUCT_LIST = "productlist";
    public static final String HOST_PURCHASE_LIST = "productlistPurchase";
    public static final String HOST_PURCHASE_V2_LIST = "productlistPurchaseV2";
    public static final String HOST_QBGAMEORDERLIST_ACTIVITY = "qbgameorderlistAct";
    public static final String HOST_QB_CHARGE_ACTIVITY = "qbchargeactivity";
    public static final String HOST_RANK_CATE_INTER = "rankCateIntermediateActivity";
    public static final String HOST_SCAN_CODE_LOGIN_ACTIVITY = "scancodeloginactivity";
    public static final String HOST_SEARCHSHOP_LIST_ORIGIN = "jshopsearchlistactivity_origin";
    public static final String HOST_SEARCH_ACTIVITY = "serachactivity";
    public static final String HOST_SEARCH_SCAN_RESULT_PAGE = "scanResultPage";
    public static final String HOST_SELFPICKMAP_ACTIVITY = "selfpickmapactivity";
    public static final String HOST_SERVICE_TERRAIN = "serviceTerrain";
    public static final String HOST_SET_TEXT_SCALE_MODE_PAGE = "settextscalemodeactivity";
    public static final String HOST_SET_TEXT_SCALE_MODE_TN_PAGE = "settextscalemodetnactivity";
    public static final String HOST_SHARE_ORDER_COMMENT_LIST = "commentlist";
    public static final String HOST_SHARE_ORDER_COMMENT_PHOTO = "commentphoto";
    public static final String HOST_SHARE_ORDER_COMMENT_SELECTION = "commentselection";
    public static final String HOST_SHARE_ORDER_REPORT_DETAIL = "CommentReportDetail";
    public static final String HOST_SHARE_ORDER_XJ_IMAGE_SLIDER = "ImageSlider";
    public static final String HOST_SHOPPINGCART = "shoppingcart";
    public static final String HOST_TOGETHERSEARCHACTIVITY = "togethersearchactivity";
    public static final String HOST_USER_MANAGER_ID_CARD_LIST_ACTIVITY = "cardlistactivity";
    public static final String HOST_VIDEOLIVEROOM_ACTIVITY = "videoliveroom";
    public static final String HOST_VOICESEARCH_ACTIVITY = "voicesearchactivity";
    public static final String HOST_WEBACTIVITY = "webactivity";
    public static final String HOST_WMSEARCHSCANFALLBACK_ACTIVITY = "wmsearchscanfallbackactivity";
    public static final String HOST_WORTHBUYAUTHOR_ACTIVITY = "worthbuyauthor";
    public static final String HOST_YCT_NFC_ACTIVITY = "nfcactivity";
    private static final String MAIN_APP = "main";
    public static final String PATH_MAIN_JD_READ_ACTIVITY = "tryread";
    public static final String VALUE_DES_INNOVATION_LAB = "innovationLab";

    /** 补充外卖参数（WaiMai Bundle 透传） */
    private static void addWaiMaiParams(Bundle bundle) {
        bundle.putString("caller", PromoteEvent.FAILED_CODE_REQUEST_EXCEPTION);
        bundle.putString(HourlyGoAddressHelper.SVC_TYPE_KEY, HourlyGoObserverManager.SVC_TYPE_LBS);
        JDJSONObject jDJSONObject = new JDJSONObject();
        jDJSONObject.put("hourlyGoChannelStyle", (Object) "1");
        jDJSONObject.put(SessionPack.KEY_APP_SOURCE, (Object) FloorBussinessName.FB_BUSINESS_HOURLY_SERVE);
        bundle.putString(ISVSearchListPageKeys.EXT_PARAMS, jDJSONObject.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void handleStartActivity(Context context, String text2, Bundle bundle, int index, boolean flag, String text22) {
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
            if (!flag) {
                DeepLinkDispatch.startActivityDirect(context, builderHost.toString(), bundle, index);
            } else {
                if (!(context instanceof IMyActivity)) {
                    throw new IllegalArgumentException("context must be a subclass of BaseActivity if need login");
                }
                loginAndstartActivity((IMyActivity) context, builderHost.toString(), bundle, index, text22);
            }
        }
    }

    /** CCF 开关判断 */
    private static boolean isSwitchOpen(String text2) {
        if ("main".equals(text2)) {
            return true;
        }
        return DeepLinkSwitch.getInstance().isSwitchOpen(text2);
    }

    /** 登录后启动 Activity（未登录先跳登录） */
    private static void loginAndstartActivity(final IMyActivity iMyActivity, final String text2, final Bundle bundle, final int index, String text22) {
        LoginUserHelper.getInstance().executeLoginRunnable(iMyActivity, new Runnable() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkCommonHelper.1
            @Override // java.lang.Runnable
            public void run() {
                DeepLinkDispatch.startActivityDirect(iMyActivity.getThisActivity(), text2, bundle, index);
            }
        }, text22);
    }

    /** 登录后带结果启动 Activity */
    private static void loginAndstartActivityForResult(final IMyActivity iMyActivity, final String text2, final Bundle bundle, final int index, final int index12, String text22) {
        LoginUserHelper.getInstance().executeLoginRunnable(iMyActivity, new Runnable() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkCommonHelper.2
            @Override // java.lang.Runnable
            public void run() {
                DeepLinkDispatch.startActivityForResult(iMyActivity.getThisActivity(), text2, bundle, index, index12);
            }
        }, text22);
    }

    /** 通用跳转入口（多参数重载） */
    public static void startActivity(Context context, String text2, Bundle bundle, boolean flag, int index, boolean flag12, String text22) {
        String text3;
        if (TextUtils.equals(JDMobileConfig.getInstance().getConfig("JDSearch", "switchJumpToOpenAppPage15180", "switchJumpToOpenAppPage15180"), "1")) {
            handleStartActivity(context, text2, bundle, index, flag12, text22);
            return;
        }
        if (AppProperties.isWaiMaiApp() && (TextUtils.equals(text2, HOST_SEARCH_ACTIVITY) || TextUtils.equals(text2, HOST_PRODUCT_LIST))) {
            if (bundle == null) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("des", JumpUtil.VALUE_DES_CHANNEL_SEARCH);
                addWaiMaiParams(bundle2);
                handleStartActivity(context, HOST_CHANNELSEARCH_ACTIVITY, bundle2, index, flag12, text22);
                return;
            }
            if (TextUtils.equals(text2, HOST_SEARCH_ACTIVITY)) {
                bundle.putString("des", JumpUtil.VALUE_DES_CHANNEL_SEARCH);
                addWaiMaiParams(bundle);
                text3 = HOST_CHANNELSEARCH_ACTIVITY;
            } else {
                if (TextUtils.equals(text2, HOST_PRODUCT_LIST)) {
                    String string = bundle.getString("keyWord");
                    bundle.putString("keyword", string);
                    if (TextUtils.isEmpty(string)) {
                        bundle.putString("des", JumpUtil.VALUE_DES_CHANNEL_SEARCH);
                        text2 = HOST_CHANNELSEARCH_ACTIVITY;
                    } else {
                        bundle.putString("des", "channelProductList");
                        text2 = HOST_CHANNELPRODUCTLIST_ACTIVITY;
                    }
                    addWaiMaiParams(bundle);
                }
                text3 = text2;
            }
        } else {
            if (AppProperties.isJoyAIApp() && (TextUtils.equals(text2, HOST_SEARCH_ACTIVITY) || TextUtils.equals(text2, HOST_PRODUCT_LIST))) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putString("realDes", "aibuy");
                bundle.putBoolean("isPullKeyboard", true);
                DeepLinkHomeHelper.startHomeActivity(context, bundle);
                return;
            }
            text3 = text2;
        }
        handleStartActivity(context, text3, bundle, index, flag12, text22);
    }

    /** 直接启动 Activity（host → 类路径） */
    public static void startActivityDirect(Context context, String text2, Bundle bundle) {
        if ((HOST_CONVERGE_LIST.equals(text2) || HOST_CROSSCATEGORY_LIST.equals(text2)) && CombineOrdersUtil.isCombineOrdersJumpToWebActivity(context, text2, bundle, false, 0)) {
            return;
        }
        startActivity(context, text2, bundle, true, 0, false, "");
    }

    /** 直接启动（需登录） */
    public static void startActivityDirectNeedLogin(IMyActivity iMyActivity, String text2, Bundle bundle, String text22) {
        startActivity(iMyActivity.getThisActivity(), text2, bundle, true, 0, true, text22);
    }

    /** 带结果启动 Activity */
    public static void startActivityForResult(Activity activity, String text2, Bundle bundle, int index) {
        startActivityForResult(activity, text2, bundle, index, 0, false, "");
    }

    /** 带结果启动（需登录） */
    public static void startActivityForResultNeedLogin(IMyActivity iMyActivity, String text2, Bundle bundle, int index, String text22) {
        startActivityForResult(iMyActivity.getThisActivity(), text2, bundle, index, 0, true, text22);
    }

    /** 启动绑卡列表页 */
    public static void startBindingCardListActivity(Context context, Bundle bundle) {
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_BINDING_CARD_LIST_ACTIVITY).toString(), bundle);
    }

    /** 启动 COO 图片页 */
    public static void startCooImageActivityForResult(Activity activity, Bundle bundle, int index) {
        DeepLinkDispatch.startActivityForResult(activity, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_COOIMAGE).toString(), bundle, index);
    }

    /** 启动登录页（结果回传） */
    public static void startLoginForResult(Activity activity, Bundle bundle, int index) {
        DeepLinkDispatch.startActivityForResult(activity, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_LOGININ).toString(), bundle, index);
    }

    /** 清空主页任务栈 */
    public static void startMainFrameClearAllTask(Activity activity) {
        DeepLinkDispatch.startActivityDirect(activity, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_JD_TASK_CLEAR_ACTIVITY).toString(), (Bundle) null, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
        activity.finish();
    }

    /** 启动礼品卡页 */
    public static void startMyGiftCardActivity(Context context, Bundle bundle) {
    }

    /** 启动我的钱包页 */
    public static void startMyWalletActivity(Context context, Bundle bundle, boolean flag) {
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_MY_WALLET_ACTIVITY).toString(), bundle);
    }

    /** 启动网络诊断页 */
    public static void startNetworkDiagnoseActivity(Context context, Bundle bundle) {
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_NETWORK_DIAGNOSE_ACTIVITY).toString(), bundle);
    }

    /** 启动订单列表页 */
    public static void startOrderListActivity(Context context, Bundle bundle, boolean flag) {
        DeepLinkOrderCenterHelper.startOrderList(context, bundle);
    }

    /** 启动纸质书页 */
    public static void startPaperBookActivity(Context context, Bundle bundle) {
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_JD_READ_ACTIVITY).addPathSegment(PATH_MAIN_JD_READ_ACTIVITY).toString(), bundle);
    }

    @Deprecated
    /** 启动商品列表页 */
    public static void startProductListActivity(Context context, Bundle bundle, boolean flag) {
        DeepLinkUri.Builder builderScheme;
        String text2;
        if (bundle == null || (TextUtils.isEmpty(bundle.getString(SearchConstants.STR_ACTIVITIES)) && TextUtils.isEmpty(bundle.getString("CouponbatchID")) && TextUtils.isEmpty(bundle.getString("activityId")) && TextUtils.isEmpty(bundle.getString("eCardID")))) {
            builderScheme = new DeepLinkUri.Builder().scheme("jingdong");
            text2 = HOST_PRODUCT_LIST;
        } else {
            text2 = HOST_CONVERGE_LIST;
            if (CombineOrdersUtil.isCombineOrdersJumpToWebActivity(context, HOST_CONVERGE_LIST, bundle, false, 0)) {
                return;
            } else {
                builderScheme = new DeepLinkUri.Builder().scheme("jingdong");
            }
        }
        DeepLinkDispatch.startActivityDirect(context, builderScheme.host(text2).toString(), bundle);
    }

    /** 启动服务地形页 */
    public static void startServiceTerrain(Context context, Bundle bundle) {
    }

    /** 启动店铺页 */
    public static void startShopActivity(Context context, Bundle bundle, boolean flag) {
        DeepLinkJShopHomeHelper.gotoJShopHome(context, bundle);
    }

    /** 启动购物车页 */
    public static void startShoppingCartActivity(Context context, Bundle bundle, boolean flag) {
        if (CartCommonUtil.isJumpToCartOpen()) {
            CartCommonUtil.jumpToCart(context);
            return;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        String strPrefetchCartData = CartCommonUtil.prefetchCartData(bundle, null);
        if (!TextUtils.isEmpty(strPrefetchCartData)) {
            bundle.putString(CartConstant.KEY_PREFETCH_ID, strPrefetchCartData);
        }
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_SHOPPINGCART).toString(), bundle);
    }

    /** 启动 WebView 页 */
    public static void startWebActivity(Context context, Bundle bundle, boolean flag) {
        String strAddCustomParams = WebUtils.addCustomParams(null, bundle);
        if (WebJumpUtils.is2Native(context, bundle)) {
            return;
        }
        boolean zSendClickEvent = XRenderHelper.sendClickEvent(strAddCustomParams);
        if (WebHybridUtils.hybridEnable && !zSendClickEvent) {
            bundle = WebPreLoadHelper.startPreLoadForBundle(WebOfflineLoaderManager.createOfflineLoaderForBundle(bundle, CommonMHybridHelper.sOfflineParamGetter));
        }
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_WEBACTIVITY).toString(), bundle);
        CommonMHelper.prepareXWebView(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void startActivityForResult(Activity activity, String text2, Bundle bundle, int index, int index12, boolean flag, String text22) {
        if (activity == 0) {
            throw new NullPointerException("activity parameter is null");
        }
        DeepLinkUri.Builder builderHost = new DeepLinkUri.Builder().scheme("jingdong").host(text2);
        com.jingdong.sdk.deeplink.a aVarD = com.jingdong.sdk.deeplink.b.a().d(builderHost.toString());
        if (aVarD == null) {
            return;
        }
        String strB = aVarD.b();
        if (!TextUtils.isEmpty(strB) && isSwitchOpen(strB)) {
            if (!flag) {
                DeepLinkDispatch.startActivityForResult(activity, builderHost.toString(), bundle, index, index12);
            } else {
                if (!(activity instanceof IMyActivity)) {
                    throw new IllegalArgumentException("activity must be a subclass of BaseActivity if need login");
                }
                loginAndstartActivityForResult((IMyActivity) activity, builderHost.toString(), bundle, index, index12, text22);
            }
        }
    }
}
