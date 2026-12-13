package com.jingdong.common.deeplinkhelper;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONObject;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.common.login.LoginUserHelper;
import com.jingdong.jdsdk.auraSetting.AuraBundleInfos;
import com.jingdong.jdsdk.network.toolbox.ExceptionReporter;
import com.jingdong.sdk.deeplink.DeepLinkDispatch;
import com.jingdong.sdk.deeplink.DeepLinkUri;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkMyStreetHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`HOST_GENE_RECOM`、`HOST_LIKE_MORE`、`HOST_MYSTREET`、`HOST_RECOMMEND_DETAIL`、`HOST_RECOM_GOOD`、`HOST_SIMILAR_RECOM`。
 *
 * <h3>成员方法（17 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>isLayer</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>jumpToGeneRecom</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>jumpToLikeMore</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>jumpToMyStreet</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>jumpToSimilar</code></td><td>3</td></tr>
 * <tr><td>6</td><td>private</td><td><code>startLikeMore</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>startMyStreet</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>startMyStreetGeneRecom</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>startRecommendDetail</code></td><td>2</td></tr>
 * <tr><td>11</td><td>public</td><td><code>startRecommendGood</code></td><td>2</td></tr>
 * <tr><td>12</td><td>public</td><td><code>startSimilarRecom</code></td><td>2</td></tr>
 * <tr><td>13</td><td>public</td><td><code>jumpToGeneRecom</code></td><td>3</td></tr>
 * <tr><td>14</td><td>public</td><td><code>jumpToLikeMore</code></td><td>4</td></tr>
 * <tr><td>15</td><td>public</td><td><code>jumpToSimilar</code></td><td>6</td></tr>
 * <tr><td>16</td><td>public</td><td><code>startRecommendDetail</code></td><td>2</td></tr>
 * <tr><td>17</td><td>public</td><td><code>jumpToSimilar</code></td><td>7</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkMyStreetHelper {
    public static final String HOST_GENE_RECOM = "mystreetgenerecom";
    public static final String HOST_LIKE_MORE = "mystreetlikemore";
    public static final String HOST_MYSTREET = "mystreet";
    public static final String HOST_RECOMMEND_DETAIL = "recommenddetail";
    public static final String HOST_RECOM_GOOD = "recommend_good_products_activity";
    public static final String HOST_SIMILAR_RECOM = "mystreetsimilarrecom";

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    private static boolean isLayer(Bundle bundle) {
        JDJSONObject object;
        String strOptString;
        if (bundle != null) {
            try {
                String string = bundle.getString("params");
                if (string == null || (object = JDJSON.parseObject(string)) == null) {
                    strOptString = "0";
                } else {
                    strOptString = object.optString("isLayer");
                }
            } catch (Exception error11) {
                ExceptionReporter.reportExceptionToBugly(error11);
            }
        } else {
            strOptString = "0";
        }
        return TextUtils.equals(strOptString, "1");
    }

    public static void jumpToGeneRecom(IMyActivity iMyActivity, int index) {
        Bundle bundle = new Bundle();
        bundle.putInt("fromGeneId", index);
        startMyStreetGeneRecom(iMyActivity, bundle);
    }

    public static void jumpToLikeMore(Context context, String text2, String text22) {
        Bundle bundle = new Bundle();
        bundle.putString("sku", text2);
        bundle.putString("title", text22);
        startLikeMore(context, bundle);
    }

    public static void jumpToMyStreet(IMyActivity iMyActivity) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isGoToGene", false);
        startMyStreet(iMyActivity, bundle);
    }

    public static void jumpToSimilar(Context context, String text2, String text22) {
        Bundle bundle = new Bundle();
        bundle.putString("sku_id", text2);
        bundle.putString("form", text22);
        startSimilarRecom(context, bundle);
    }

    private static void startLikeMore(Context context, Bundle bundle) {
        if (DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(7))) {
            DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_LIKE_MORE).toString(), bundle);
        } else {
            OKLog.d("DeepLinkMyStreetHelper", "猜你喜欢更多开关关闭了");
        }
    }

    public static void startMyStreet(final IMyActivity iMyActivity, final Bundle bundle) {
        LoginUserHelper.getInstance().executeLoginRunnable(iMyActivity, new Runnable() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkMyStreetHelper.1
            @Override // java.lang.Runnable
            public void run() {
                if (!DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(7))) {
                    OKLog.d("DeepLinkMyStreetHelper", "我的街开关关闭了");
                } else {
                    DeepLinkDispatch.startActivityDirect(iMyActivity.getThisActivity(), new DeepLinkUri.Builder().scheme("jingdong").host("mystreet").toString(), bundle);
                }
            }
        });
    }

    public static void startMyStreetGeneRecom(final IMyActivity iMyActivity, final Bundle bundle) {
        LoginUserHelper.getInstance().executeLoginRunnable(iMyActivity, new Runnable() { // from class: com.jingdong.common.deeplinkhelper.DeepLinkMyStreetHelper.2
            @Override // java.lang.Runnable
            public void run() {
                if (!DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(7))) {
                    OKLog.d("DeepLinkMyStreetHelper", "基因落地页开关关闭了");
                } else {
                    DeepLinkDispatch.startActivityDirect(iMyActivity.getThisActivity(), new DeepLinkUri.Builder().scheme("jingdong").host(DeepLinkMyStreetHelper.HOST_GENE_RECOM).toString(), bundle);
                }
            }
        });
    }

    public static void startRecommendDetail(Context context, Bundle bundle) {
        DeepLinkCommonHelper.startActivityDirect(context, HOST_RECOMMEND_DETAIL, bundle);
    }

    public static void startRecommendGood(Context context, Bundle bundle) {
        DeepLinkDispatch.startActivityDirect(context, new DeepLinkUri.Builder().scheme("jingdong").host(HOST_RECOM_GOOD).toString(), bundle);
    }

    public static void startSimilarRecom(Context context, Bundle bundle) {
        if (!DeepLinkSwitch.getInstance().isSwitchOpen(AuraBundleInfos.getSwitchMaskFromBundleId(7))) {
            OKLog.d("DeepLinkMyStreetHelper", "看相似开关关闭了");
            return;
        }
        DeepLinkUri.Builder builderScheme = new DeepLinkUri.Builder().scheme("jingdong");
        builderScheme.host(isLayer(bundle) ? "lookSimilarLayer" : HOST_SIMILAR_RECOM);
        DeepLinkDispatch.startActivityDirect(context, builderScheme.toString(), bundle);
    }

    public static void jumpToGeneRecom(IMyActivity iMyActivity, int index, boolean flag) {
        Bundle bundle = new Bundle();
        bundle.putInt("fromGeneId", index);
        bundle.putBoolean("hideTab", flag);
        startMyStreetGeneRecom(iMyActivity, bundle);
    }

    public static void jumpToLikeMore(Context context, String text2, String text22, String text3) {
        Bundle bundle = new Bundle();
        bundle.putString("sku", text2);
        bundle.putString("title", text22);
        bundle.putString("specialRecommendType", text3);
        startLikeMore(context, bundle);
    }

    public static void jumpToSimilar(IMyActivity iMyActivity, String text2, String text22, String text3, String text4, int index) {
        jumpToSimilar(iMyActivity, text2, text22, text3, text4, index, "");
    }

    public static void startRecommendDetail(Context context, String text2) {
        Bundle bundle = new Bundle();
        bundle.putString("sku", text2);
        startRecommendDetail(context, bundle);
    }

    public static void jumpToSimilar(IMyActivity iMyActivity, String text2, String text22, String text3, String text4, int index, String text5) {
        Bundle bundle = new Bundle();
        bundle.putString("sku_id", text2);
        bundle.putString("sku_price", text22);
        bundle.putString("sku_name", text3);
        bundle.putString("sku_img_url", text4);
        bundle.putInt("sku_status", index);
        bundle.putString("form", text5);
        startSimilarRecom(iMyActivity.getThisActivity(), bundle);
    }
}
