package com.jingdong.common.deeplinkhelper;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.jd.framework.json.JDJSONArray;
import com.jd.framework.json.JDJSONObject;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.app.mall.miaosha.MiaoShaPublicConstants;
import com.jingdong.common.jump.JumpUtil;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/DeepLinkMiaoShaHelper.java`
 *
 * <p>模块：DeepLink 路由。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`HOST_MIAOSHA_ACTIVITY`、`HOST_MIAOSHA_BANNER_ACTIVITY`、`HOST_MIAOSHA_BRANDCATEGORY_INNER_ACTIVITY`、`HOST_MIAOSHA_BRANDINNER_ACTIVITY`、`HOST_MIAOSHA_CATEGORY_ACTIVITY`、`HOST_MIAOSHA_CATEGORY_ACTIVITY_NEW`、`HOST_MIAOSHA_GROUP_NEW_PRODUCT_ACTIVITY`、`HOST_MIAOSHA_JISHI_INNER_ACTIVITY`、`HOST_MIAOSHA_LIANGFAN`、`HOST_MIAOSHA_LIANGFAN_INNER_ACTIVITY`、`HOST_MIAOSHA_LIVE_LIST_ACTIVITY`、`HOST_MIAOSHA_MYCONCERN_ACTIVITY`。
 *
 * <h3>成员方法（23 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>from</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>build</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>from</code></td><td>1</td></tr>
 * <tr><td>4</td><td>private</td><td><code>jumpToH5SecKill</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>startMiaoShaBanner</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>startMiaoShaBrand</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>startMiaoShaBrandCategoryInner</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>startMiaoShaBrandInner</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>startMiaoShaCategoryActivity</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>startMiaoShaGroupNewProduct</code></td><td>2</td></tr>
 * <tr><td>11</td><td>public</td><td><code>startMiaoShaJiShiInnerActivity</code></td><td>2</td></tr>
 * <tr><td>12</td><td>public</td><td><code>startMiaoShaLiangfan</code></td><td>2</td></tr>
 * <tr><td>13</td><td>public</td><td><code>startMiaoShaLiangfanActivity</code></td><td>2</td></tr>
 * <tr><td>14</td><td>public</td><td><code>startMiaoShaLiangfanInner</code></td><td>2</td></tr>
 * <tr><td>15</td><td>public</td><td><code>startMiaoShaList</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>startMiaoShaListForResult</code></td><td>3</td></tr>
 * <tr><td>17</td><td>public</td><td><code>startMiaoShaLive</code></td><td>2</td></tr>
 * <tr><td>18</td><td>public</td><td><code>startMiaoShaNewProduct</code></td><td>2</td></tr>
 * <tr><td>19</td><td>public</td><td><code>startMiaoShaParityActivity</code></td><td>2</td></tr>
 * <tr><td>20</td><td>public</td><td><code>startMiaoShaSearchResult</code></td><td>2</td></tr>
 * <tr><td>21</td><td>public</td><td><code>startMiaoShaSellOutActivity</code></td><td>2</td></tr>
 * <tr><td>22</td><td>public</td><td><code>startParityNineNineActivity</code></td><td>2</td></tr>
 * <tr><td>23</td><td>public</td><td><code>startMiaoShaList</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DeepLinkMiaoShaHelper {
    public static final String HOST_MIAOSHA_ACTIVITY = "miaoshaactivity";
    public static final String HOST_MIAOSHA_BANNER_ACTIVITY = "miaoshabannerinner";
    public static final String HOST_MIAOSHA_BRANDCATEGORY_INNER_ACTIVITY = "miaoshabrandcategoryinner";
    public static final String HOST_MIAOSHA_BRANDINNER_ACTIVITY = "shangoubrandinner";
    public static final String HOST_MIAOSHA_CATEGORY_ACTIVITY = "miaoshacategory";
    public static final String HOST_MIAOSHA_CATEGORY_ACTIVITY_NEW = "miaoshacategoryactivity";
    public static final String HOST_MIAOSHA_GROUP_NEW_PRODUCT_ACTIVITY = "miaoshagroupnewproduct";
    public static final String HOST_MIAOSHA_JISHI_INNER_ACTIVITY = "miaoshajishiinner";
    public static final String HOST_MIAOSHA_LIANGFAN = "miaoshaliangfan";
    public static final String HOST_MIAOSHA_LIANGFAN_INNER_ACTIVITY = "liangfaninner";
    public static final String HOST_MIAOSHA_LIVE_LIST_ACTIVITY = "miaoshalivelist";
    public static final String HOST_MIAOSHA_MYCONCERN_ACTIVITY = "miaoshamyconcern";
    public static final String HOST_MIAOSHA_NEW_PRODUCT_ACTIVITY = "miaoshanewproduct";
    public static final String HOST_MIAOSHA_PARITYACTIVITY = "miaoshaparity";
    public static final String HOST_MIAOSHA_PARITY_NINENINE_ACTIVITY = "parityninenine";
    public static final String HOST_MIAOSHA_SEARCHRESULT = "seckillsearchresult";
    public static final String HOST_MIAOSHA_SELLOUT_ACTIVITY = "miaoshaselloutactivity";
    public static final String MIAOSHA_SWITCH_SPACE = "JDMiaoSha";
    public static final String MIAOSHA_SWITCH_VALUE_JDSECKILLOPTIMIZE = "switchType";
    private static String h5SecKillUrl = "https://pro.m.jd.com/mall/active/Md9FMi1pJXg2q7qc8CmE9FNYDS4/index.html?commontitle=no&transparent=1&has_native=0&copSource=miaosha&babelChannel=ttt31";

    public static class BundleBuilder {
        private Bundle mBundle;

        private BundleBuilder(int index) {
            Bundle bundle = new Bundle();
            this.mBundle = bundle;
            bundle.putInt(MiaoShaPublicConstants.KEY_GID, index);
        }

        public static BundleBuilder from(int index) {
            return new BundleBuilder(index);
        }

        public Bundle build() {
            return this.mBundle;
        }

        private BundleBuilder(String text2) {
            Bundle bundle = new Bundle();
            this.mBundle = bundle;
            bundle.putString("productId", text2);
        }

        public static BundleBuilder from(String text2) {
            return new BundleBuilder(text2);
        }
    }

    private static void jumpToH5SecKill(Context context, Bundle bundle) {
        String text2;
        boolean zEquals = "1".equals(JDMobileConfig.getInstance().getConfig("JDMiaoSha", "seckillredirecturl2023", "switchType", "1"));
        String config = JDMobileConfig.getInstance().getConfig("JDMiaoSha", "seckillredirecturl2023", "url");
        if (zEquals) {
            if (!TextUtils.isEmpty(config)) {
                h5SecKillUrl = config;
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            String string = bundle.getString(MiaoShaPublicConstants.MIAO_SHA_INNER_LINK, "");
            int index = bundle.getInt(MiaoShaPublicConstants.MIAO_SHA_INNER_INDEX, 0);
            boolean zEquals2 = "1".equals(JDMobileConfig.getInstance().getConfig("JDMiaoSha", "seckillredirecturl2023", "openProductId", "1"));
            if (TextUtils.isEmpty(string) && zEquals2) {
                long value = bundle.getLong("productId", -1L);
                String[] strArrSplit = (value == -1 ? bundle.getString("productId", "") : value + "").split(",");
                if (strArrSplit.length > 0) {
                    JDJSONArray jDJSONArray = new JDJSONArray();
                    for (String text22 : strArrSplit) {
                        JDJSONObject jDJSONObject = new JDJSONObject();
                        jDJSONObject.put("innerAnchor", (Object) text22);
                        jDJSONArray.add(jDJSONObject);
                    }
                    string = jDJSONArray.toString();
                }
            }
            text2 = h5SecKillUrl + "&innerLink=" + string + "&innerIndex=" + index;
            h5SecKillUrl = text2;
        } else {
            text2 = h5SecKillUrl;
        }
        bundle.putString("url", text2);
        JumpUtil.execJumpByDes("m", context, bundle);
    }

    public static void startMiaoShaBanner(Context context, Bundle bundle) {
        jumpToH5SecKill(context, bundle);
    }

    public static void startMiaoShaBrand(Context context, Bundle bundle) {
        jumpToH5SecKill(context, bundle);
    }

    public static void startMiaoShaBrandCategoryInner(Context context, Bundle bundle) {
        jumpToH5SecKill(context, bundle);
    }

    public static void startMiaoShaBrandInner(Context context, Bundle bundle) {
        jumpToH5SecKill(context, bundle);
    }

    public static void startMiaoShaCategoryActivity(Context context, Bundle bundle) {
        jumpToH5SecKill(context, bundle);
    }

    public static void startMiaoShaGroupNewProduct(Context context, Bundle bundle) {
        jumpToH5SecKill(context, bundle);
    }

    public static void startMiaoShaJiShiInnerActivity(Context context, Bundle bundle) {
        jumpToH5SecKill(context, bundle);
    }

    public static void startMiaoShaLiangfan(Context context, Bundle bundle) {
        jumpToH5SecKill(context, bundle);
    }

    public static void startMiaoShaLiangfanActivity(Context context, Bundle bundle) {
        jumpToH5SecKill(context, bundle);
    }

    public static void startMiaoShaLiangfanInner(Context context, Bundle bundle) {
        jumpToH5SecKill(context, bundle);
    }

    public static void startMiaoShaList(Context context) {
        jumpToH5SecKill(context, null);
    }

    public static void startMiaoShaListForResult(Activity activity, Bundle bundle, int index) {
        jumpToH5SecKill(activity, bundle);
    }

    public static void startMiaoShaLive(Context context, Bundle bundle) {
        jumpToH5SecKill(context, bundle);
    }

    public static void startMiaoShaNewProduct(Context context, Bundle bundle) {
        jumpToH5SecKill(context, bundle);
    }

    public static void startMiaoShaParityActivity(Context context, Bundle bundle) {
        jumpToH5SecKill(context, bundle);
    }

    public static void startMiaoShaSearchResult(Context context, Bundle bundle) {
        jumpToH5SecKill(context, bundle);
    }

    public static void startMiaoShaSellOutActivity(Context context, Bundle bundle) {
        jumpToH5SecKill(context, bundle);
    }

    public static void startParityNineNineActivity(Context context, Bundle bundle) {
        jumpToH5SecKill(context, bundle);
    }

    public static void startMiaoShaList(Context context, Bundle bundle) {
        jumpToH5SecKill(context, bundle);
    }
}
