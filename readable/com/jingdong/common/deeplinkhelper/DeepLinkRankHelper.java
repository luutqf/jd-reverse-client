package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONArray;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.common.login.LoginUserBase;
import com.jingdong.common.navutils.NavCenter;
import com.jingdong.common.navutils.NavUri;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.jdsdk.config.Configuration;
import com.jingdong.jdsdk.constant.CartConstant;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.jdsdk.utils.JSONObjectProxy;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;
import com.jingdong.sdk.oklog.OKLog;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkRankHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`CATE2ID`、`CATE_ID`、`CATE_NAME`、`CLASSIFICATION`、`FLOOR_NUMBER`、`HOME`、`HOST_RANK_HOME_ACTIVITY`、`HOST_RANK_LIST_ACTIVITY`、`HOST_RANK_RECOMMEND_INNER_PAGE_ACTIVITY`、`PHOTO`、`PRODUCTDETAIL`、`RANK_AB_TEST`。
 *
 * <h3>成员方法（13 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>checkDeepLinkHost</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>initJsonUiStyle</code></td><td>2</td></tr>
 * <tr><td>3</td><td>private</td><td><code>sendHttpRequestAbTest</code></td><td>5</td></tr>
 * <tr><td>4</td><td>public</td><td><code>startRankHotListActivity</code></td><td>7</td></tr>
 * <tr><td>5</td><td>public</td><td><code>startRankRecommendInnerPageActivity</code></td><td>3</td></tr>
 * <tr><td>6</td><td>public</td><td><code>startRankTopicActivity</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>startToRankCateIntermediate</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>startToRankHome</code></td><td>3</td></tr>
 * <tr><td>9</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>onReady</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>startRankTopicActivity</code></td><td>7</td></tr>
 * <tr><td>13</td><td>public</td><td><code>startToRankHome</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkRankHelper {
    private static final String ABTEST_LIST = "rank_abtest_list";
    public static final String CATE2ID = "cate2Id";
    public static final String CATE_ID = "cateId";
    public static final String CATE_NAME = "rank_cate_name";
    public static final String CLASSIFICATION = "Classification";
    private static final String CONFIGID_RANKHOME = "10167";
    private static final String CONFIGID_RANKHOME_HOT_DATA = "10057";
    private static final String CONFIGID_RANKHOME_INSERT = "10186";
    public static final String FLOOR_NUMBER = "floor_number";
    public static final String HOME = "Home";
    public static final String HOST_RANK_HOME_ACTIVITY = "rankhomeactivity";
    public static final String HOST_RANK_LIST_ACTIVITY = "rankinglistactivity";
    public static final String HOST_RANK_RECOMMEND_INNER_PAGE_ACTIVITY = "rankrecommendinnerpageactivity";
    public static final String PHOTO = "Photo";
    public static final String PRODUCTDETAIL = "Productdetail";
    public static final String RANK_AB_TEST = "rank_ab_test";
    public static final String RANK_ENTRY = "rank_entry";
    public static final String RANK_ID = "rank_id";
    public static final String RANK_MAIN_FLOOR_TYPE_ACTIVITY = "rank4001";
    public static final String RANK_MAIN_FLOOR_TYPE_ADD_CART = "rank4005";
    public static final String RANK_MAIN_FLOOR_TYPE_ADD_CART_TOP = "rank4006";
    public static final String RANK_MAIN_FLOOR_TYPE_DES = "rank3003";
    public static final String RANK_MAIN_FLOOR_TYPE_DISCOUNT = "rank3002";
    public static final String RANK_MAIN_FLOOR_TYPE_GUIDE = "rank3007";
    public static final String RANK_MAIN_FLOOR_TYPE_HOT = "rank3001";
    public static final String RANK_MAIN_FLOOR_TYPE_HOT_SEARCH = "rank3005";
    public static final String RANK_MAIN_FLOOR_TYPE_LAST_DAY = "rank3004";
    public static final String RANK_MAIN_FLOOR_TYPE_RECOMMEND = "rank3015";
    public static final String RANK_MAIN_FLOOR_TYPE_SHOP = "rank3006";
    public static final String RANK_MAIN_ID_BOOK_HOT = "rank3008";
    public static final String RANK_MAIN_ID_BOOK_NEW = "rank3009";
    public static final String RANK_MAIN_ID_EDUCATION_HOT = "rank3012";
    public static final String RANK_MAIN_ID_GAME_HOT = "rank3013";
    public static final String RANK_MAIN_ID_MUSIC_HOT = "rank3010";
    public static final String RANK_MAIN_ID_VIDEO_HOT = "rank3011";
    public static final String RANK_SHOP_GUIDE_ID = "rank_shop_guide_id";
    public static final String RANK_SHOP_GUIDE_TITLE = "rank_shop_guide_title";
    public static final String RECOMMEND_ID = "recommend_id";
    public static final String SEPARATEPAGE = "Separatepage";
    public static final String SKU_ID = "skuId";
    private static final String TAG = "DeepLinkRankHelper";
    private static final String UI_ABTEST_JSON_OLD = "A";
    private static Bundle bundleHome;

    private static boolean checkDeepLinkHost(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return false;
        }
        com.jingdong.sdk.deeplink.a aVarD = com.jingdong.sdk.deeplink.b.a().d(new DeepLinkUri.Builder().scheme("jingdong").host(text2).toString());
        return (aVarD == null || TextUtils.isEmpty(aVarD.b())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean initJsonUiStyle(JDJSONArray jDJSONArray, String text2) {
        OKLog.d(TAG, "abTestJson:" + jDJSONArray + ",configId:" + text2);
        boolean flag = true;
        if (jDJSONArray != null) {
            for (int index = 0; index < jDJSONArray.size(); index++) {
                if (jDJSONArray.get(index) != null) {
                    String[] strArrSplit = jDJSONArray.get(index).toString().split("-");
                    if (strArrSplit.length >= 3 && strArrSplit[1].equals(text2) && strArrSplit[2].equals("A")) {
                        flag = false;
                        break;
                    }
                }
            }
        }
        OKLog.d(TAG, "styleNewJson:" + flag);
        return flag;
    }

    private static void sendHttpRequestAbTest(IMyActivity iMyActivity, String text2, JSONObject json2, boolean flag, HttpGroup.OnCommonListener onCommonListener) {
        String text22 = TAG;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("sendHttpRequestAbTest()...functionId = ");
        sb2.append(text2);
        sb2.append(", params = ");
        sb2.append(json2 == null ? TNConstants.NULL_VALUE : json2.toString());
        OKLog.d(text22, sb2.toString());
        if (iMyActivity == null) {
            return;
        }
        HttpSetting httpSetting = new HttpSetting();
        httpSetting.setHost(Configuration.getNgwHost());
        httpSetting.setFunctionId(text2);
        httpSetting.setJsonParams(json2);
        if (LoginUserBase.hasLogin()) {
            httpSetting.setUseCookies(true);
        } else {
            httpSetting.setUseCookies(false);
        }
        httpSetting.setNotifyUser(false);
        httpSetting.setIncompatibleWithOkHttp(true);
        httpSetting.setConnectTimeout(300);
        httpSetting.setReadTimeout(300);
        httpSetting.setAttempts(1);
        httpSetting.setEffect(flag ? 1 : 0);
        httpSetting.setUseCookies(true);
        httpSetting.setListener(onCommonListener);
        iMyActivity.getHttpGroupaAsynPool().add(httpSetting);
    }

    public static void startRankHotListActivity(Context context, String text2, String text22, String text3, String text4, String text5, String text6) {
        OKLog.d(TAG, "RankingListActivity入口参数---------->\nskuId: " + text2 + "\ncateId: " + text22 + "\ncateList: " + text3 + "\ncateName: " + text4 + "\nfrom: " + text5 + "\nrankId: " + text6);
        Bundle bundle = new Bundle();
        bundle.putString(RANK_ENTRY, text5);
        bundle.putString("skuId", text2);
        bundle.putString(CATE_ID, text22);
        bundle.putString(CATE_NAME, text4);
        bundle.putString(CATE2ID, text3);
        if (RANK_MAIN_FLOOR_TYPE_ADD_CART.equals(text6) || RANK_MAIN_FLOOR_TYPE_ADD_CART_TOP.equals(text6) || RANK_MAIN_FLOOR_TYPE_HOT.equals(text6) || RANK_MAIN_ID_BOOK_NEW.equals(text6) || RANK_MAIN_ID_BOOK_HOT.equals(text6) || RANK_MAIN_ID_MUSIC_HOT.equals(text6) || RANK_MAIN_ID_VIDEO_HOT.equals(text6) || RANK_MAIN_ID_EDUCATION_HOT.equals(text6) || RANK_MAIN_ID_GAME_HOT.equals(text6) || RANK_MAIN_FLOOR_TYPE_DISCOUNT.equals(text6) || RANK_MAIN_FLOOR_TYPE_DES.equals(text6) || RANK_MAIN_FLOOR_TYPE_SHOP.equals(text6) || RANK_MAIN_FLOOR_TYPE_HOT_SEARCH.equals(text6) || RANK_MAIN_FLOOR_TYPE_RECOMMEND.equals(text6) || RANK_MAIN_FLOOR_TYPE_LAST_DAY.equals(text6)) {
            bundle.putString(RANK_ID, text6);
        } else {
            bundle.putString(RANK_ID, RANK_MAIN_FLOOR_TYPE_HOT);
        }
        NavCenter.from(context).putBundle(bundle).navTo(new NavUri().scheme("https").host("coupon.m.jd.com").path("/ranklist/app_two/hotSaleRankList.action").build());
    }

    public static void startRankRecommendInnerPageActivity(Context context, String text2, String text22) {
        if (!DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(15))) {
            OKLog.d("DeepLinkRankHelper", "排行榜开关关闭了");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(RANK_ID, RANK_MAIN_FLOOR_TYPE_RECOMMEND);
        bundle.putString(RECOMMEND_ID, text2);
        bundle.putString(RANK_ENTRY, text22);
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_RANK_RECOMMEND_INNER_PAGE_ACTIVITY).toString(), bundle);
    }

    public static void startRankTopicActivity(Context context, Bundle bundle) {
        startRankTopicActivity(context, "", bundle.getString("topicId"), "", bundle.getString("fromName"), "", "");
    }

    public static void startToRankCateIntermediate(Context context, Bundle bundle) {
        if (checkDeepLinkHost(DeepLinkCommonHelper.HOST_RANK_CATE_INTER)) {
            DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_RANK_CATE_INTER, bundle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void startToRankHome(final Context context, Bundle bundle, String text2) {
        OKLog.d(TAG, "RankHomeActivity入口参数from: " + text2);
        bundleHome = bundle;
        if (bundle == null) {
            bundleHome = new Bundle();
        }
        bundleHome.putString(RANK_ENTRY, text2);
        JSONObject json2 = new JSONObject();
        JSONArray jsonArray = new JSONArray();
        jsonArray.put(CONFIGID_RANKHOME);
        jsonArray.put(CONFIGID_RANKHOME_INSERT);
        jsonArray.put(CONFIGID_RANKHOME_HOT_DATA);
        try {
            json2.put(CartConstant.KEY_CART_CONFIG_CONFIGIDS, jsonArray);
        } catch (Exception error11) {
            OKLog.e(TAG, error11);
        }
        sendHttpRequestAbTest((IMyActivity) context, "rankAbtest", json2, false, new HttpGroup.OnCommonListener() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkRankHelper.1
            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
            public void onEnd(HttpResponse httpResponse) {
                Uri uriBuild;
                NavCenter navCenterPutBundle;
                try {
                    JSONObjectProxy json22 = httpResponse.getJSONObject();
                    if ("0".equals(json22.optString("code"))) {
                        String strOptString = json22.optString("result");
                        if (DeepLinkRankHelper.initJsonUiStyle(JDJSON.parseArray(strOptString), DeepLinkRankHelper.CONFIGID_RANKHOME)) {
                            DeepLinkRankHelper.bundleHome.putString(DeepLinkRankHelper.ABTEST_LIST, strOptString);
                            uriBuild = new NavUri().scheme("https").host("coupon.m.jd.com").path("/ranklist/app_three/hotSaleRankList.action").build();
                            navCenterPutBundle = NavCenter.from(context).putBundle(DeepLinkRankHelper.bundleHome);
                        } else {
                            uriBuild = new NavUri().scheme("https").host("coupon.m.jd.com").path("/ranklist/app_one/hotSaleRankList.action").build();
                            navCenterPutBundle = NavCenter.from(context).putBundle(DeepLinkRankHelper.bundleHome);
                        }
                        navCenterPutBundle.navTo(uriBuild);
                    }
                } catch (Exception error12) {
                    OKLog.e(DeepLinkRankHelper.TAG, error12);
                    NavCenter.from(context).putBundle(DeepLinkRankHelper.bundleHome).navTo(new NavUri().scheme("https").host("coupon.m.jd.com").path("/ranklist/app_three/hotSaleRankList.action").build());
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
            public void onError(HttpError httpError) {
                OKLog.d("DeepLinkRankHelper", "rankAbtest请求出错");
                NavCenter.from(context).putBundle(DeepLinkRankHelper.bundleHome).navTo(new NavUri().scheme("https").host("coupon.m.jd.com").path("/ranklist/app_three/hotSaleRankList.action").build());
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnReadyListener
            public void onReady(HttpGroup.HttpSettingParams httpSettingParams) {
            }
        });
    }

    public static void startRankTopicActivity(Context context, String text2, String text22, String text3, String text4, String text5, String text6) {
        if (!DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(15))) {
            OKLog.d("DeepLinkRankHelper", "排行榜开关关闭了");
            Bundle bundle = new Bundle();
            bundle.putString("url", "https://coupon.m.jd.com/ranklist/hotSaleRankList.action");
            DeepLinkCommonHelper.startActivityDirect(context, DeepLinkCommonHelper.HOST_WEBACTIVITY, bundle);
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString(RANK_ENTRY, text4);
        bundle2.putString(RANK_ID, RANK_MAIN_FLOOR_TYPE_GUIDE);
        bundle2.putString(RANK_SHOP_GUIDE_TITLE, text2);
        bundle2.putString(RANK_SHOP_GUIDE_ID, text22);
        bundle2.putString(RANK_AB_TEST, text5);
        bundle2.putString(FLOOR_NUMBER, text6);
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_RANK_LIST_ACTIVITY).toString(), bundle2);
    }

    public static void startToRankHome(Context context, String text2) {
        startToRankHome(context, null, text2);
    }
}
