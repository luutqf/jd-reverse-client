package com.jingdong.common.deeplinkhelper;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.jingdong.app.mall.bundle.evaluatecore.utils.Jump;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.jump.OpenAppJumpBuilder;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkCommuneHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`ANSWER_ID`、`BIANSWERLIST`、`CALL_BACK`、`CLUSTER_ID`、`COMMENT`、`COMMENT_ID`、`COMMUNE_SOURCE_FROM`、`DETAILALT`、`DETAILLEV`、`DINGDANXQ`、`HOST_COMMUNE_BUYER_QUIZ`、`HOST_COMMUNE_DETAIL_DYNAMIC`。
 *
 * <h3>成员方法（23 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>communeAskXJEnable</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>convertBundleKey</code></td><td>1</td></tr>
 * <tr><td>3</td><td>private</td><td><code>isSwitchOpen</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>jumpToXuanJiFluxCommuneAsk</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>startBuyerQuizPage</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>startBuyerQuizPageForResult</code></td><td>3</td></tr>
 * <tr><td>7</td><td>public</td><td><code>startCommuneCommentList</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>startCommuneCommentListForResult</code></td><td>3</td></tr>
 * <tr><td>9</td><td>public</td><td><code>startCommuneDetail</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>startCommuneDetailForResult</code></td><td>3</td></tr>
 * <tr><td>11</td><td>public</td><td><code>startCommuneLabelDetail</code></td><td>2</td></tr>
 * <tr><td>12</td><td>public</td><td><code>startCommuneLabelDetailForResult</code></td><td>3</td></tr>
 * <tr><td>13</td><td>public</td><td><code>startCommuneList</code></td><td>2</td></tr>
 * <tr><td>14</td><td>public</td><td><code>startCommuneListForResult</code></td><td>3</td></tr>
 * <tr><td>15</td><td>public</td><td><code>startCommunePage</code></td><td>3</td></tr>
 * <tr><td>16</td><td>public</td><td><code>startCommunePageForResult</code></td><td>4</td></tr>
 * <tr><td>17</td><td>public</td><td><code>startCommunePublish</code></td><td>2</td></tr>
 * <tr><td>18</td><td>public</td><td><code>startCommunePublishForResult</code></td><td>3</td></tr>
 * <tr><td>19</td><td>public</td><td><code>startCommuneReplyList</code></td><td>2</td></tr>
 * <tr><td>20</td><td>public</td><td><code>startCommuneReplyListForResult</code></td><td>3</td></tr>
 * <tr><td>21</td><td>public</td><td><code>startCommuneUserCenter</code></td><td>2</td></tr>
 * <tr><td>22</td><td>public</td><td><code>startCommuneUserCenterForResult</code></td><td>3</td></tr>
 * <tr><td>23</td><td>private</td><td><code>startXJBuyerQuizPage</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkCommuneHelper {
    public static final String ANSWER_ID = "answerId";
    public static final String BIANSWERLIST = "biAnswerList";
    public static final String CALL_BACK = "callBack";
    public static final String CLUSTER_ID = "clusterId";
    public static final String COMMENT = "comment";
    public static final String COMMENT_ID = "commentId";
    public static final String COMMUNE_SOURCE_FROM = "commune_source_from";
    public static final String DETAILALT = "detailalt";
    public static final String DETAILLEV = "detaillev";
    public static final String DINGDANXQ = "dingdanxq";
    public static final String HOST_COMMUNE_BUYER_QUIZ = "buyerquiz";
    public static final String HOST_COMMUNE_DETAIL_DYNAMIC = "jddynamic";
    public static final String HOST_COMMUNE_LIST = "questionlist";
    private static final String ID = "id";
    public static final String MESSAGE = "message";
    public static final String MYJD = "myjd";
    public static final String MYQA = "myQA";
    public static final String POSITION_OF_LIST = "position";
    public static final String PRODUCTDETAIL = "detail";
    public static final String PRODUCT_DES = "productDes";
    public static final String PRODUCT_ID = "productSku";
    public static final String PRODUCT_IMAGE = "productImage";
    public static final String QAPUSH = "QApush";
    public static final String QUESTION_CONTENT = "questionContent";
    public static final String QUESTION_ID = "questionID";
    public static final String SEARCH = "search";
    public static final String SOURCE_TYPE = "sourceType";
    public static final String SUB_DES = "subDes";
    public static final String TAB_TYPE = "tabType";
    public static final String THIRD_CATEGORY_ID = "thirdCategoryId";
    private static final String TYPE = "type";
    public static final String USER_CENTER_LIST_TYPE = "USER_CENTER_LIST_TYPE";
    public static final String hintText = "hintText";
    public static final String productId = "productId";
    public static final String HOST_COMMUNE_DETAIL = "questiondetail";
    public static final String HOST_COMMUNE_PUBLISH = "communeproductpublish";
    public static final String HOST_COMMUNE_USER_CENTER = "usercenter";
    public static final String HOST_COMMUNE_COMMENT_LIST = "communecommentlist";
    public static final String HOST_COMMUNE_REPLY_LIST = "communereplylist";
    public static final String HOST_COMMUNE_LABEL_DETAIL = "labeldetail";
    public static final String HOST_COMMUNE_PUBLISH_ANSWER = "publishanswer";
    public static final String HOST_COMMUNE_MEDICINE_LIST = "medicineList";
    public static final String HOST_COMMUNE_QA_LIST = "communeQAList";
    public static final String HOST_COMMUNE_REPORT = "communeReport";
    public static final String HOST_COMMUNE_BUYER_SHOW_DETAIL = "buyerShowDetail";
    public static final String HOST_COMMUNE_MYCOMMUNE = "mycommune";
    public static final String[] HOSTs = {HOST_COMMUNE_DETAIL, HOST_COMMUNE_PUBLISH, HOST_COMMUNE_USER_CENTER, HOST_COMMUNE_COMMENT_LIST, HOST_COMMUNE_REPLY_LIST, HOST_COMMUNE_LABEL_DETAIL, HOST_COMMUNE_PUBLISH_ANSWER, HOST_COMMUNE_MEDICINE_LIST, HOST_COMMUNE_QA_LIST, HOST_COMMUNE_REPORT, HOST_COMMUNE_BUYER_SHOW_DETAIL, HOST_COMMUNE_MYCOMMUNE};

    public static boolean communeAskXJEnable() {
        return TextUtils.equals(JDMobileConfig.getInstance().getConfig("mPaaSABTest", "CommuneAskXJEntrance", "XJEntrance", "0"), "1");
    }

    private static Bundle convertBundleKey(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        if (!TextUtils.isEmpty(bundle.getString("id"))) {
            bundle.putString(PRODUCT_ID, bundle.getString("id"));
        }
        if (!TextUtils.isEmpty(bundle.getString("productId"))) {
            bundle.putString(PRODUCT_ID, bundle.getString("productId"));
        }
        if (!TextUtils.isEmpty(bundle.getString(hintText))) {
            bundle.putString("message", bundle.getString(hintText));
        }
        return bundle;
    }

    private static boolean isSwitchOpen() {
        return DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(20));
    }

    public static void jumpToXuanJiFluxCommuneAsk(Context context, String text2) {
        if (context == null || TextUtils.isEmpty(text2)) {
            return;
        }
        new OpenAppJumpBuilder.Builder(Uri.parse("openApp.jdMobile://virtual?params={\"category\":\"jump\",\"des\":\"JDFluxModule\",\"params\":{\"androidPlugin\":\"com.jd.lib.commune.xuanji.bridge.CommuneProductionXJPageBridge\",\"bizID\":\"Commune\",\"fluxType\":\"pop\",\"hideNavigateBar\":true,\"plugins\":\"ShareOrderCommunePublishBridge\",\"scene\":\"CommuneAsk\",\"templateID\":\"XJI-commune-community-ask\",\"needBindKeyboardListener\":true,\"data\":\"" + text2 + "\"}}")).build().jump(context);
    }

    public static void startBuyerQuizPage(Context context, Bundle bundle) {
        if (communeAskXJEnable() || !(bundle == null || TextUtils.isEmpty(bundle.getString(COMMENT_ID)))) {
            startXJBuyerQuizPage(context, bundle);
        } else {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_COMMUNE_BUYER_QUIZ).toString(), bundle);
        }
    }

    public static void startBuyerQuizPageForResult(Activity activity, Bundle bundle, int index) {
        if (communeAskXJEnable() || !(bundle == null || TextUtils.isEmpty(bundle.getString(COMMENT_ID)))) {
            startXJBuyerQuizPage(activity, bundle);
        } else {
            DeepLinkDispatch.startActivityForResult(activity, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_COMMUNE_BUYER_QUIZ).toString(), bundle, index);
        }
    }

    public static void startCommuneCommentList(Context context, Bundle bundle) {
        if (isSwitchOpen()) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_COMMUNE_COMMENT_LIST).toString(), bundle);
        }
    }

    public static void startCommuneCommentListForResult(Activity activity, Bundle bundle, int index) {
        if (isSwitchOpen()) {
            DeepLinkDispatch.startActivityForResult(activity, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_COMMUNE_COMMENT_LIST).toString(), bundle, index);
        }
    }

    public static void startCommuneDetail(Context context, Bundle bundle) {
        startCommuneList(context, bundle);
    }

    public static void startCommuneDetailForResult(Activity activity, Bundle bundle, int index) {
        startCommuneList(activity, bundle);
    }

    public static void startCommuneLabelDetail(Context context, Bundle bundle) {
        if (isSwitchOpen()) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_COMMUNE_LABEL_DETAIL).toString(), bundle);
        }
    }

    public static void startCommuneLabelDetailForResult(Activity activity, Bundle bundle, int index) {
        if (isSwitchOpen()) {
            DeepLinkDispatch.startActivityForResult(activity, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_COMMUNE_LABEL_DETAIL).toString(), bundle, index);
        }
    }

    public static void startCommuneList(Context context, Bundle bundle) {
        HashMap map = new HashMap();
        map.put("fullPage", Boolean.TRUE);
        if (bundle != null) {
            for (String text2 : bundle.keySet()) {
                if (TextUtils.equals(text2, "id") || TextUtils.equals(text2, PRODUCT_ID)) {
                    map.put("productId", bundle.get(text2));
                } else {
                    map.put(text2, bundle.get(text2));
                }
            }
        }
        Jump.jumpFluxPage(context, "Rate", "RateQAList", "XJI-qa-list", map);
    }

    public static void startCommuneListForResult(Activity activity, Bundle bundle, int index) {
        startCommuneList(activity, bundle);
    }

    public static boolean startCommunePage(Context context, Bundle bundle, String text2) {
        if (!isSwitchOpen()) {
            return false;
        }
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(text2).toString(), convertBundleKey(bundle));
        return true;
    }

    public static boolean startCommunePageForResult(Activity activity, Bundle bundle, String text2, int index) {
        if (!isSwitchOpen()) {
            return false;
        }
        DeepLinkDispatch.startActivityForResult(activity, new DeepLinkUri.Builder().scheme("jingdong").host(text2).toString(), convertBundleKey(bundle), index);
        return true;
    }

    public static void startCommunePublish(Context context, Bundle bundle) {
        if (isSwitchOpen()) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_COMMUNE_PUBLISH).toString(), bundle);
        }
    }

    public static void startCommunePublishForResult(Activity activity, Bundle bundle, int index) {
        if (isSwitchOpen()) {
            DeepLinkDispatch.startActivityForResult(activity, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_COMMUNE_PUBLISH).toString(), bundle, index);
        }
    }

    public static void startCommuneReplyList(Context context, Bundle bundle) {
        if (isSwitchOpen()) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_COMMUNE_REPLY_LIST).toString(), bundle);
        }
    }

    public static void startCommuneReplyListForResult(Activity activity, Bundle bundle, int index) {
        if (isSwitchOpen()) {
            DeepLinkDispatch.startActivityForResult(activity, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_COMMUNE_REPLY_LIST).toString(), bundle, index);
        }
    }

    public static void startCommuneUserCenter(Context context, Bundle bundle) {
        if (isSwitchOpen()) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_COMMUNE_USER_CENTER).toString(), bundle);
        }
    }

    public static void startCommuneUserCenterForResult(Activity activity, Bundle bundle, int index) {
        if (isSwitchOpen()) {
            DeepLinkDispatch.startActivityForResult(activity, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_COMMUNE_USER_CENTER).toString(), bundle, index);
        }
    }

    private static void startXJBuyerQuizPage(Context context, Bundle bundle) {
        String strEncode;
        JSONObject json2 = new JSONObject();
        if (bundle != null) {
            try {
                for (String text2 : bundle.keySet()) {
                    json2.put(text2, bundle.get(text2));
                }
            } catch (UnsupportedEncodingException error11) {
                error = error11;
                error.printStackTrace();
                strEncode = "";
            } catch (JSONException error12) {
                error = error12;
                error.printStackTrace();
                strEncode = "";
            }
        }
        strEncode = URLEncoder.encode(json2.toString(), "UTF-8");
        jumpToXuanJiFluxCommuneAsk(context, strEncode);
    }
}
