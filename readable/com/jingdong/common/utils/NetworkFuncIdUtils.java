package com.jingdong.common.utils;

import com.jd.lib.productdetail.core.engine.ProductDetailEngine;
import com.jingdong.common.entity.SourceEntity;
import com.jingdong.common.jdreactFramework.utils.NetConfig;
import com.jingdong.jdsdk.constant.CacheConstant;
import com.jingdong.jdsdk.constant.CartConstant;
import com.wangyin.payment.jdpaysdk.counter.ui.frontchannelv3.FrontChannelV3Adapter;
import com.wangyin.payment.jdpaysdk.util.Constants;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * 逆向注释：`com/jingdong/common/utils/NetworkFuncIdUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>getLocalFuncIdArray</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getLocalFuncIdSet</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>releaseLocalFuncIds</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class NetworkFuncIdUtils {
    private static NetworkFuncIdUtils sInstance;
    private Set<String> localFunIds;

    private NetworkFuncIdUtils() {
    }

    public static NetworkFuncIdUtils getInstance() {
        if (sInstance == null) {
            synchronized (NetworkFuncIdUtils.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new NetworkFuncIdUtils();
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }
        return sInstance;
    }

    private synchronized String[] getLocalFuncIdArray() {
        return new String[]{"recommend", "similarProdList", "uniformRecommend", "recomFeedback", "recomTimeline", "recomWaresByGenes", "moreRecomWares", "getRecWaresBySkus", "getGene", "paritySeckillCategory", "paritySeckillGoods", "seckillBrand", "seckillBrandGoodsSection", "seckillGenericFloors", "seckillNewBrand", "seckillNewBrandGoodsSection", SourceEntity.SOURCE_TYPE_HOME_MIAOSHA, CacheConstant.ID_MIAO_SHA, "homeFeedsList", "getBaitiaoInfo", "getBaitiaoCouponList", "queryRefreshFloor", "newsBrandInfo", "picUploadSubmit", "poolRankvcate", "getOnTrailActivityDetail", "getAdGroupInfo", "getCommonInfo", "ativityListReOrder", "batchGetRanks", "queryBabelSingleFloor", "updateSizeHelperInfo", "getSizeHelperInfo", "oneBoxSearch", "seckillAlmostSoldOut", "seckillNewBrandTabs", "removeGifts", "changePromotion", "addCart", "cart", "cartAdd", "cartChange", "cartChangeGift", "cartCheckAll", "cartCheckSingle", "cartRemove", "cartRemoveGift", CartConstant.FUNCTION_ID_CART_SWITCH, "cartUnCheckAll", "cartUnCheckSingle", "seckillMarketGoodsSection", "hourReachTip", "plusSaveMoney", "queryAllThemeInfo", "queryTabSortInfoAPI", "getSearchDdList", "liveSearchV932", "getLiveListWithGoodStoreV920", "getLiveListWithGoodPriceV920", "discoveryLiveListWithTabV916", "liveSearchV902", "liveSearchAssociationalWordV902", "discoveryLiveListWithTab", "discoveryLiveListWithTabV836", "shareLandPage", "shopNutrientsTask", "shopTaskList", "userDynamicList", "userNutrientsList", "plantBeanIndex", "plantParadiseInfo", "getNewHomeInfo", "getNewProductsList", "jzYouLikeGoods", "smt_index", NetConfig.GET_META_DATA_FUNCTION_ID, "feedsIndex", "photoBuyQueryInfo", "scanQueryInfo", ProductDetailEngine.FUNCTION_ID, "bubbleComponent", "start", "welcomeHome", "newAppCenterInfo", "searchBoxWord", "homeAreaPop", "moreCategory", "categoryFeeds", "categoryHome", "queryThemeInfo", "receiveNutrientsTask", "channelSubTabDetail", "channelTabInfo", "getRankLanding", "tip", "nearbyTab", "search", "searchCatelogy", FrontChannelV3Adapter.PAY_LOAD_SEARCH_STATUS, "hotRankings", "hotWords", "getCmsPromotionsListByCatelogyID", "adsPromotionLog", "articleTab", "catelogyFilter", "smt_sceneBuyDetail", "smt_sceneBuyTab", "smt_customPopup", "trailNewHomeFeeds", "trailNewHomeInfo", "queryMatProdsForGrps", "queryMaterialAdverts", "qryAppBabelFloors", "qryCompositeMaterials", "queryBabelFeeds", "getTrackBabelAdvert", "getBabelProductPaged", "ccartChange", "ccartCheckAll", "cchangePromotion", "ccartReplace", "ccartAdd", "ccartRemove", "ccartUnCheckAll", "ccart", "ccartUnCheckSingle", "ccartCheckSingle", "ccartYBHS", "lite_barcodeRankSku", "queryPanamaFloor", "rec_mixer", "recproxy", "jshopHandleExecute", "newsBrandExecute", "currentOrder", Constants.QUICK_PAY_PLACE_ORDER_METHOD_NAME};
    }

    public synchronized Set<String> getLocalFuncIdSet() {
        try {
            Set<String> set = this.localFunIds;
            if (set == null || set.size() == 0) {
                HashSet hashSet = new HashSet();
                this.localFunIds = hashSet;
                hashSet.addAll(Arrays.asList(getLocalFuncIdArray()));
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return this.localFunIds;
    }

    public synchronized void releaseLocalFuncIds() {
        this.localFunIds = null;
    }
}
