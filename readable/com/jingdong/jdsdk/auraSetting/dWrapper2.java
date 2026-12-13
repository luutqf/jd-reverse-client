package com.jingdong.jdsdk.auraSetting;

import com.jd.lib.frostfire.BuildConfig;
import com.jd.lib.productdetail.core.floor.FloorBussinessName;
import com.jd.taronative.utils.TNConstants;
import com.jdjr.risk.identity.verify.SdkEngineLauncher;
import com.jingdong.common.deeplinkhelper.DeepLinkBrowserHistoryHelper;
import com.jingdong.common.deeplinkhelper.DeepLinkFavouritesHelper;
import com.jingdong.common.deeplinkhelper.DeepLinkLiveHelper;
import com.jingdong.common.deeplinkhelper.imhelper.DDProvidedUtils;
import com.jingdong.common.icssdk.IcssdkAppProperties;
import com.jingdong.common.jump.JumpUtil;
import com.jingdong.common.ui.address.UnAddressConstants;
import com.jingdong.common.unification.UnConstants;
import com.jingdong.content.component.gallery.GoodStuffCheckHelper;
import java.util.List;
import java.util.Set;
import kotlin.time.DurationKt;
import t4.e;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/**
 * 逆向注释：`com/jingdong/jdsdk/auraSetting/c.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（15 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>j</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>k</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>dWrapper3</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>dWrapper</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>c</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>d</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>e</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>f</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>g</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getBundleDownloadOrder</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getBundleNameFromBundleId</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getBundleNameFromUpdateID</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>getUpdateIdFromBundleName</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>h</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>i</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
class dWrapper2 implements d {

    /* JADX INFO: renamed from: dWrapper, reason: collision with root package name */
    private static c cField;

    /* JADX INFO: renamed from: dWrapper3, reason: collision with root package name */
    private dWrapper dWrapperField2;

    private dWrapper2() {
    }

    public static synchronized c getJ() {
        try {
            if (cField == null) {
                c cVar = new dWrapper2();
                cField = cVar;
                cVar.k();
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return cField;
    }

    private void getK() {
        dWrapper bVar = new dWrapper();
        this.dWrapperField2 = bVar;
        bVar.l(dWrapper.field40314, DurationKt.MAX_MILLIS);
        this.dWrapperField2.l(dWrapper.field40315, DurationKt.MAX_MILLIS);
        this.dWrapperField2.l(dWrapper.field40316, Long.MAX_VALUE);
        this.dWrapperField2.l(dWrapper.field40317, Long.MAX_VALUE);
        this.dWrapperField2.l(dWrapper.field40318, 0L);
        this.dWrapperField2.k(0, "BUNDLENAME_TOTAL", 1L, "BUNDLE_UPDATE_ID_TOTAL");
        this.dWrapperField2.k(1, "com.jd.lib.jdsdk.external", 1L, "jdsdkExternal");
        this.dWrapperField2.k(2, "com.jd.lib.fairy", 1L, JumpUtil.VALUE_DES_FAIRY);
        this.dWrapperField2.k(6, "com.jd.lib.story", 16L, "aura_story");
        this.dWrapperField2.k(7, "com.jd.lib.mystreet", 32L, "mystreet");
        this.dWrapperField2.k(8, "com.jd.lib.favourites", 64L, DeepLinkFavouritesHelper.HOST_FAVOURITES);
        this.dWrapperField2.k(9, "com.jd.lib.productdetail", 128L, "productdetail");
        this.dWrapperField2.k(10, "com.jd.lib.jdpaysdk", 256L, "jdpaysdk");
        this.dWrapperField2.k(11, "com.jd.lib.coupon", 512L, "coupon");
        this.dWrapperField2.k(12, "com.jd.lib.search", 1024L, "search");
        this.dWrapperField2.k(13, "com.jd.lib.scan", 2048L, "scan");
        this.dWrapperField2.k(14, "com.jd.lib.bing", 4096L, "bing");
        this.dWrapperField2.k(15, "com.jd.lib.rank", IjkMediaMeta.AV_CH_TOP_FRONT_CENTER, "rank");
        this.dWrapperField2.k(16, "com.jd.lib.jshop", IjkMediaMeta.AV_CH_TOP_FRONT_RIGHT, "jshop");
        this.dWrapperField2.k(17, "com.jd.lib.mycoupon", IjkMediaMeta.AV_CH_TOP_BACK_LEFT, JumpUtil.VALUE_DES_COUPON);
        this.dWrapperField2.k(18, "com.jd.lib.ordercenter", IjkMediaMeta.AV_CH_TOP_BACK_CENTER, "ordercenter");
        this.dWrapperField2.k(19, "com.jd.lib.worthbuy", IjkMediaMeta.AV_CH_TOP_BACK_RIGHT, "worthbuy");
        this.dWrapperField2.k(20, "com.jd.lib.commune", 262144L, JumpUtil.VALUE_DES_COMMUNE);
        this.dWrapperField2.k(21, "com.jd.lib.evaluatecenter", 524288L, "evaluatecenter");
        this.dWrapperField2.k(33, "com.jd.lib.mylive", IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT, DeepLinkLiveHelper.HOST_LIVE);
        this.dWrapperField2.k(22, "com.jd.lib.mybankcard", error.MAX_METADATA_BYTES, "mybankcard");
        this.dWrapperField2.k(24, "com.jd.lib.browserhistory", 8388608L, DeepLinkBrowserHistoryHelper.HOST_BROWSERHISTORY);
        this.dWrapperField2.k(25, "com.jd.lib.charge", 16777216L, "charge");
        this.dWrapperField2.k(26, "com.jd.lib.category", 33554432L, "category");
        this.dWrapperField2.k(27, "com.jd.lib.jshopcustom", error.MAX_DEX_BYTES, "jshopcustom");
        this.dWrapperField2.k(28, "com.jd.lib.mycalendar", error.MAX_ARCHIVE_BYTES, "mycalendar");
        this.dWrapperField2.k(29, "com.jd.lib.address", error.MAX_TOTAL_EXTRACTED_BYTES, "address");
        this.dWrapperField2.k(30, "com.jd.lib.liveverification", IjkMediaMeta.AV_CH_STEREO_LEFT, "liveverification");
        this.dWrapperField2.k(31, "com.jd.lib.mywallet", 1073741824L, "mywallet");
        this.dWrapperField2.k(32, "com.jd.lib.voice", IjkMediaMeta.AV_CH_WIDE_LEFT, UnAddressConstants.ADDRESS_TYPE_VOICE);
        this.dWrapperField2.k(34, "com.jd.lib.usermanager", IjkMediaMeta.AV_CH_SURROUND_DIRECT_RIGHT, "usermanager");
        this.dWrapperField2.k(35, "com.jd.lib.jdmiaosha", 68719476736L, "jdmiaosha");
        this.dWrapperField2.k(36, "com.jd.lib.androidpay", 137438953472L, "androidpay");
        this.dWrapperField2.k(38, "com.jd.lib.facerecognition", 1099511627776L, "facerecognition");
        this.dWrapperField2.k(39, "com.jd.lib.setting", 2199023255552L, "setting");
        this.dWrapperField2.k(40, "com.jd.lib.opencv", 4398046511104L, "opencv");
        this.dWrapperField2.k(41, "com.jd.lib.login", 8796093022208L, "login");
        this.dWrapperField2.k(43, "com.jd.lib.link", 35184372088832L, "link");
        this.dWrapperField2.k(44, "com.jd.lib.jdlivelist", 70368744177664L, DeepLinkLiveHelper.HOST_LIVE_LIST);
        this.dWrapperField2.k(45, "com.jd.lib.cart", 140737488355328L, "cart");
        this.dWrapperField2.k(46, GoodStuffCheckHelper.GOOD_STUFF_BUNDLE_NAME, 281474976710656L, "goodstuff");
        this.dWrapperField2.k(47, "com.jd.lib.follow", 562949953421312L, "follow");
        this.dWrapperField2.k(48, "com.jd.lib.threedproduct", 1125899906842624L, JumpUtil.VALUE_DES_PRODUCT_THREED);
        this.dWrapperField2.k(49, "com.jd.lib.quickpass", 2251799813685248L, JumpUtil.VALUE_DES_QUICK_PASS);
        this.dWrapperField2.k(50, BuildConfig.LIBRARY_PACKAGE_NAME, 4503599627370496L, "frostfire");
        this.dWrapperField2.k(51, "com.jd.lib.jdpaycode", 9007199254740992L, "jdpaycode");
        this.dWrapperField2.k(52, "com.jd.lib.jdpaycommon", 18014398509481984L, "jdpaycommon");
        this.dWrapperField2.k(53, DDProvidedUtils.ICSSDK, 36028797018963968L, IcssdkAppProperties.NAMESPACE_ENV);
        this.dWrapperField2.k(54, "com.jd.lib.push", 72057594037927936L, "push");
        this.dWrapperField2.k(55, "com.jd.lib.settlement", 144115188075855872L, "settlement");
        this.dWrapperField2.k(56, "com.jd.lib.intelligentassistance", 288230376151711744L, "intelligentassistance");
        this.dWrapperField2.k(57, "com.jd.lib.intelligentsdkextend", 576460752303423488L, "intelligentsdkextend");
        this.dWrapperField2.k(58, "com.jd.lib.personal", 1152921504606846976L, "personal");
        this.dWrapperField2.k(60, "com.jd.lib.armakeup", 4611686018427387905L, JumpUtil.VALUE_DES_AR_MAKEUP);
        this.dWrapperField2.k(61, "com.jd.lib.developermode", 4611686018427387906L, "developermode");
        this.dWrapperField2.k(62, "com.jd.lib.tryclothes", 4611686018427387908L, "tryclothes");
        this.dWrapperField2.k(63, "com.jd.lib.incomingcall", 4611686018427387912L, "incomingcall");
        this.dWrapperField2.k(64, "com.jd.lib.meme", 4611686018427387920L, "meme");
        this.dWrapperField2.k(65, "com.jd.lib.community", 4611686018427387936L, FloorBussinessName.FB_BUSINESS_COMMUNITY);
        this.dWrapperField2.k(66, "com.jd.lib.headshoulders", 4611686018427387968L, "headshoulders");
        this.dWrapperField2.k(67, "com.jd.lib.jdpaygeneral", 4611686018427388032L, "jdpaygeneral");
        this.dWrapperField2.k(68, "com.jd.lib.unification", 4611686018427388160L, "unification");
        this.dWrapperField2.k(69, "com.jd.lib.threedtryclothes", 4611686018427388416L, "threedtryclothes");
        this.dWrapperField2.k(70, "com.jd.lib.vangoph", 4611686018427388928L, "vangoph");
        this.dWrapperField2.k(71, "com.jd.lib.sonicredpacket", 4611686018427389952L, "sonicredpacket");
        this.dWrapperField2.k(72, "com.jd.lib.matrixar", 4611686018427392000L, JumpUtil.VALUE_DES_MATRIXAR);
        this.dWrapperField2.k(73, "com.jd.lib.mycard", 4611686018427396096L, "mycard");
        this.dWrapperField2.k(74, "com.jd.lib.enjoybuy", 4611686018427404288L, JumpUtil.VALUE_DES_ENJOYBUY);
        this.dWrapperField2.k(75, "com.jd.lib.jdpayverify", 4611686018427420672L, "jdpayverify");
        this.dWrapperField2.k(76, "com.jd.lib.jdmade", 4611686018427453440L, "jdmade");
        this.dWrapperField2.k(78, "com.jd.lib.jdpaywithhold", 4611686018427650048L, "jdpaywithhold");
        this.dWrapperField2.k(79, "com.jd.lib.message", 4611686018427912192L, "message");
        this.dWrapperField2.k(80, "com.jd.lib.jdfan", 4611686018428436480L, "jdfan");
        this.dWrapperField2.k(81, "com.jd.lib.shopattention", 4611686018429485056L, "shopattention");
        this.dWrapperField2.k(82, "com.jd.lib.jdcustomchannel", 4611686018435776512L, "jdcustomchannel");
        this.dWrapperField2.k(83, "com.jd.lib.shareorder", 4611686018444165120L, "shareorder");
        this.dWrapperField2.k(84, "com.jd.lib.card", 4611686018460942336L, TNConstants.LOAD_TYPE_CARD);
        this.dWrapperField2.k(85, "com.jd.lib.avsdk", 4611686018494496768L, "avsdk");
        this.dWrapperField2.k(86, "com.jd.lib.jdflutter", 4611686018561605632L, "jdflutter");
        this.dWrapperField2.k(87, "com.jd.lib.insightar", 4611686018695823360L, "insightar");
        this.dWrapperField2.k(88, "com.jd.lib.arbook", 4611686019501129728L, JumpUtil.VALUE_DES_ARBOOK);
        this.dWrapperField2.k(89, "com.jd.lib.uphone", 4611686020574871552L, "uphone");
        this.dWrapperField2.k(90, "com.jd.lib.babel", 4611686022722355200L, "babel");
        this.dWrapperField2.k(91, "com.jd.lib.home", 4611686027017322496L, "home");
        this.dWrapperField2.k(92, "com.jd.lib.armart", 4611686035607257088L, JumpUtil.VALUE_DES_ARMART);
        this.dWrapperField2.k(93, "com.jd.lib.brandshangou", 4611686052787126272L, "brandshangou");
        this.dWrapperField2.k(94, "com.jd.lib.Discovery", 4611686087146864640L, JumpUtil.VAULE_DES_DISCOVERY);
        this.dWrapperField2.k(95, "com.jd.lib.DiscoverAttention", 4611686155866341376L, "DiscoverAttention");
        this.dWrapperField2.k(96, "com.jd.lib.cashier", 4611686293305294848L, JumpUtil.VAULE_DES_CASHIER);
        this.dWrapperField2.k(97, "com.jd.lib.dolphin", 4611686568183201792L, JumpUtil.VALUE_DES_DOLPHIN);
        this.dWrapperField2.k(98, "com.jd.lib.JDCashReward", 4611687117939015680L, "JDCashReward");
        this.dWrapperField2.k(99, "com.jd.lib.NewProduct", 4611688217450643456L, "NewProduct");
        this.dWrapperField2.k(100, "com.jd.lib.jdfriend", 4611690416473899008L, "jdfriend");
        this.dWrapperField2.k(101, "com.jd.lib.mocklocation", 4611694814520410112L, "mocklocation");
        this.dWrapperField2.k(102, "com.jd.lib.JDBusinessAddress", 4611703610613432320L, "JDBusinessAddress");
        this.dWrapperField2.k(103, "com.jd.lib.RankingList", 4611721202799476736L, "RankingList");
        this.dWrapperField2.k(104, "com.jd.lib.arclothes", 4611756387171565568L, "arclothes");
        this.dWrapperField2.k(105, "com.jd.lib.virtualhuman", 4611826755915743232L, "virtualhuman");
        this.dWrapperField2.k(106, "com.jd.lib.jdlivelistlib", 4611967493404098560L, "jdlivelistlib");
        this.dWrapperField2.k(107, "com.jd.lib.cronet", 4612248968380809216L, "cronet");
        this.dWrapperField2.k(108, "com.jd.lib.newarrivals", 4612811918334230528L, "newarrivals");
        this.dWrapperField2.k(109, "com.jd.lib.productdetailfeeds", 4613937818241073152L, "productdetailfeeds");
        this.dWrapperField2.k(110, "com.jd.lib.omnichannelsearch", 4616189618054758400L, "omnichannelsearch");
        this.dWrapperField2.k(111, "com.jd.lib.orderinfocard", 4620693217682128896L, "order_center_card");
        this.dWrapperField2.k(112, "com.jd.lib.netvirta", 4629700416936869888L, "netvirta");
        this.dWrapperField2.k(113, "com.jd.lib.dcepsdk", 4647714815446351872L, "jdt-dcep");
        this.dWrapperField2.k(114, "com.jd.lib.hourlygo", 4683743612465315840L, "hourlygo");
        this.dWrapperField2.k(115, "com.jd.lib.order_unit", 4755801206503243776L, "order_unit");
        this.dWrapperField2.k(116, "com.jd.lib.ISVPdHourShop", 4899916394579099648L, "ISVPdHourShop");
        this.dWrapperField2.k(117, "com.jd.lib.ISVHourRecommend", 5188146770730811392L, "ISVHourRecommend");
        this.dWrapperField2.k(118, "com.jd.lib.risk_bankcard_ocr", 5764607523034234881L, "risk_bankcard_ocr");
        this.dWrapperField2.k(119, "com.jd.lib.productdetailmini", 5764607523034234882L, "productdetailmini");
        this.dWrapperField2.k(120, "com.jd.lib.IsvSttlement", 5764607523034234884L, "IsvSttlement");
        this.dWrapperField2.k(121, "com.jd.lib.device_model_compute", 5764607523034234888L, "device_model_compute");
        this.dWrapperField2.k(122, "com.jd.lib.idcard_nfc_verify", 5764607523034234896L, "idcard_nfc_verify");
        this.dWrapperField2.k(123, "com.jd.lib.mMonitor", 5764607523034234912L, "mMonitor");
        this.dWrapperField2.k(124, SdkEngineLauncher.BUNDLE_NAME_IDCARD_OCR_VERIFY, 5764607523034234944L, "idcard_ocr_verify");
        this.dWrapperField2.k(125, "com.jd.lib.newcategory", 5764607523034235008L, "newcategory");
        this.dWrapperField2.k(126, "com.jd.lib.edge", 5764607523034235136L, "edge");
        this.dWrapperField2.k(127, "com.jd.lib.pgDetail", 5764607523034235392L, "pgDetail");
        this.dWrapperField2.k(128, "com.jd.lib.pub_provided_business", 5764607523034235904L, "pub_provided_business");
        this.dWrapperField2.k(129, "com.jd.lib.pub_artifact_business", 5764607523034236928L, "pub_artifact_business");
        this.dWrapperField2.k(130, "com.jd.lib.recommend", 5764607523034238976L, "recommend");
        this.dWrapperField2.k(131, "com.jd.lib.jingdongpromotion", 5764607523034243072L, "jingdongpromotion-microapp");
        this.dWrapperField2.k(132, "com.jd.lib.envlogreport", 5764607523034251264L, "envlogreport-microapp");
        this.dWrapperField2.k(133, SdkEngineLauncher.BUNDLE_NAME_FACE_VERIFY, 5764607523034267648L, "jdface-microapp");
        this.dWrapperField2.k(134, "com.jd.lib.service", 360287970189705216L, "service-microapp");
        this.dWrapperField2.k(135, "com.jd.lib.jddrtc", 360287970189770752L, "jddrtc-microapp");
        this.dWrapperField2.k(136, "com.jd.lib.cronetplayer", 360287970189901824L, "cronetplayer-microapp");
        this.dWrapperField2.k(AuraBundleInfos.BUNDLE_ID_JDMAFLOWMAP, "com.jd.lib.jdmaflowmap", 360287970190163968L, "jdmaflowmap-microapp");
        this.dWrapperField2.k(AuraBundleInfos.BUNDLE_ID_WECHATQR, "com.jd.lib.wechatqr", 360287970190688256L, "wechatqr-microapp");
        this.dWrapperField2.k(AuraBundleInfos.BUNDLE_ID_CASHIERAFTERINSTALL, "com.jd.lib.cashierafterinstall", 360287970191736832L, "cashierafterinstall-microapp");
        this.dWrapperField2.k(140, "com.jd.lib.voicebundle", 360287970193833984L, "voicebundle-microapp");
        this.dWrapperField2.k(142, "com.jd.lib.bizrisk", 360287970198028288L, "bizrisk-microapp");
        this.dWrapperField2.k(141, "com.jd.lib.mapbundle", 360287970206416896L, "mapbundle-microapp");
        this.dWrapperField2.k(AuraBundleInfos.BUNDLE_ID_JDOUTBOUNDPLUGIN, "com.jd.lib.jdoutboundplugin", 360287970223194112L, "jdoutboundplugin-microapp");
        this.dWrapperField2.k(144, "com.jd.lib.tarodynamic", 360287970256748544L, "tarodynamic-microapp");
        this.dWrapperField2.k(AuraBundleInfos.BUNDLE_ID_PUSHSERVICE, "com.jd.lib.pushservice", 360287970323857408L, "pushservice-microapp");
        this.dWrapperField2.k(AuraBundleInfos.BUNDLE_ID_LIVELAZYCOMPONENT, "com.jd.lib.livelazycomponent", 360287970458075136L, "livelazycomponent-microapp");
        this.dWrapperField2.j("home");
        this.dWrapperField2.j("babel");
        this.dWrapperField2.j("jshop");
        this.dWrapperField2.j("unification");
        this.dWrapperField2.j("follow");
        this.dWrapperField2.j("address");
        this.dWrapperField2.j("usermanager");
        this.dWrapperField2.j(JumpUtil.VALUE_DES_COUPON);
        this.dWrapperField2.j("scan");
        this.dWrapperField2.j("charge");
        this.dWrapperField2.j("setting");
        this.dWrapperField2.j("meme");
        this.dWrapperField2.j("rank");
        this.dWrapperField2.j("evaluatecenter");
        this.dWrapperField2.j("shareorder");
        this.dWrapperField2.j(JumpUtil.VALUE_DES_COMMUNE);
        this.dWrapperField2.j(DeepLinkFavouritesHelper.HOST_FAVOURITES);
        this.dWrapperField2.j(DeepLinkBrowserHistoryHelper.HOST_BROWSERHISTORY);
        this.dWrapperField2.j(JumpUtil.VALUE_DES_ENJOYBUY);
        this.dWrapperField2.j("intelligentassistance");
        this.dWrapperField2.j("mystreet");
        this.dWrapperField2.j("mywallet");
        this.dWrapperField2.j(DeepLinkLiveHelper.HOST_LIVE_LIST);
        this.dWrapperField2.j("jshopcustom");
        this.dWrapperField2.j("mycard");
        this.dWrapperField2.j("mycalendar");
        this.dWrapperField2.j("goodstuff");
        this.dWrapperField2.j(DeepLinkLiveHelper.HOST_LIVE);
        this.dWrapperField2.j(UnConstants.SOURCE_STORY);
        this.dWrapperField2.j("jdpaycode");
        this.dWrapperField2.j("jdmade");
        this.dWrapperField2.j("jdcustomchannel");
        this.dWrapperField2.j("shopattention");
        this.dWrapperField2.j("jdfan");
        this.dWrapperField2.j("threedtryclothes");
        this.dWrapperField2.j("tryclothes");
        this.dWrapperField2.j(JumpUtil.VALUE_DES_AR_MAKEUP);
        this.dWrapperField2.j("facerecognition");
        this.dWrapperField2.j("liveverification");
        this.dWrapperField2.j("bing");
        this.dWrapperField2.j(JumpUtil.VALUE_DES_MATRIXAR);
        this.dWrapperField2.j("jdflutter");
        this.dWrapperField2.j("insightar");
        this.dWrapperField2.j(JumpUtil.VALUE_DES_ARBOOK);
        this.dWrapperField2.j("uphone");
        this.dWrapperField2.j("developermode");
        this.dWrapperField2.j(JumpUtil.VALUE_DES_ARMART);
        this.dWrapperField2.j("brandshangou");
        this.dWrapperField2.j(JumpUtil.VAULE_DES_DISCOVERY);
        this.dWrapperField2.j("DiscoverAttention");
        this.dWrapperField2.j(JumpUtil.VAULE_DES_CASHIER);
        this.dWrapperField2.j(JumpUtil.VALUE_DES_DOLPHIN);
        this.dWrapperField2.j("JDCashReward");
        this.dWrapperField2.j("NewProduct");
        this.dWrapperField2.j("com.jd.lib.jdfriend");
        this.dWrapperField2.j("com.jd.lib.mocklocation");
        this.dWrapperField2.j("com.jd.lib.JDBusinessAddress");
        this.dWrapperField2.j("com.jd.lib.RankingList");
        this.dWrapperField2.j("arclothes");
        this.dWrapperField2.j("virtualhuman");
        this.dWrapperField2.j("jdlivelistlib");
        this.dWrapperField2.j("cronet");
        this.dWrapperField2.j("newarrivals");
        this.dWrapperField2.j("productdetailfeeds");
        this.dWrapperField2.j("omnichannelsearch");
        this.dWrapperField2.j("order_center_card");
        this.dWrapperField2.j("netvirta");
        this.dWrapperField2.j("jdt-dcep");
        this.dWrapperField2.j("hourlygo");
        this.dWrapperField2.j("order_unit");
        this.dWrapperField2.j("ISVPdHourShop");
        this.dWrapperField2.j("ISVHourRecommend");
        this.dWrapperField2.j("risk_bankcard_ocr");
        this.dWrapperField2.j("productdetailmini");
        this.dWrapperField2.j("IsvSttlement");
        this.dWrapperField2.j("device_model_compute");
        this.dWrapperField2.j("idcard_nfc_verify");
        this.dWrapperField2.j("mMonitor");
        this.dWrapperField2.j("idcard_ocr_verify");
        this.dWrapperField2.j("newcategory");
        this.dWrapperField2.j("edge");
        this.dWrapperField2.j("pgDetail");
        this.dWrapperField2.j("pub_provided_business");
        this.dWrapperField2.j("pub_artifact_business");
        this.dWrapperField2.j("recommend");
        this.dWrapperField2.j("jingdongpromotion-microapp");
        this.dWrapperField2.j("envlogreport-microapp");
        this.dWrapperField2.j("jdface-microapp");
        this.dWrapperField2.j("service-microapp");
        this.dWrapperField2.j("jddrtc-microapp");
        this.dWrapperField2.j("cronetplayer-microapp");
        this.dWrapperField2.j("jdmaflowmap-microapp");
        this.dWrapperField2.j("wechatqr-microapp");
        this.dWrapperField2.j("cashierafterinstall-microapp");
        this.dWrapperField2.j("voicebundle-microapp");
        this.dWrapperField2.j("mapbundle-microapp");
        this.dWrapperField2.j("bizrisk-microapp");
        this.dWrapperField2.j("jdoutboundplugin-microapp");
        this.dWrapperField2.j("tarodynamic-microapp");
        this.dWrapperField2.j("pushservice-microapp");
        this.dWrapperField2.j("livelazycomponent-microapp");
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public String[] dWrapper3() {
        return this.dWrapperField2.a();
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public long dWrapper(long value) {
        return this.dWrapperField2.b(value);
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public String getCByLong(long value) {
        return this.dWrapperField2.c(value);
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public long getDByLong(long value) {
        return this.dWrapperField2.d(value);
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public Set<String> getE() {
        return this.dWrapperField2.e();
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public long getF() {
        return this.dWrapperField2.f();
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public long getGByInt(int index) {
        return this.dWrapperField2.g(index);
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public List<String> getBundleDownloadOrder() {
        return this.dWrapperField2.getBundleDownloadOrder();
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public String getBundleNameFromBundleId(int index) {
        return this.dWrapperField2.getBundleNameFromBundleId(index);
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public String getBundleNameFromUpdateID(String text) {
        return this.dWrapperField2.getBundleNameFromUpdateID(text);
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public String getUpdateIdFromBundleName(String text) {
        return this.dWrapperField2.getUpdateIdFromBundleName(text);
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public long getHByString(String text) {
        return this.dWrapperField2.h(text);
    }

    @Override // com.jingdong.jdsdk.auraSetting.BundleSettingProvider
    public long getI() {
        return this.dWrapperField2.i();
    }
}
