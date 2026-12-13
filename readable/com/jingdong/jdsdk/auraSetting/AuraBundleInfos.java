package com.jingdong.jdsdk.auraSetting;

import android.app.Application;
import java.util.List;
import java.util.Set;

/**
 * 逆向注释：`com/jingdong/jdsdk/auraSetting/AuraBundleInfos.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`AURA_MASK_SWITCH_TYPE_1`、`AURA_MASK_SWITCH_TYPE_1_EXTEND`、`AURA_MASK_SWITCH_TYPE_2`、`AURA_MASK_SWITCH_TYPE_3`、`BUNDLE_ID_ADDRESS`、`BUNDLE_ID_ANDROIDPAY`、`BUNDLE_ID_ARBOOK`、`BUNDLE_ID_ARCLOTHES`、`BUNDLE_ID_ARMAKEUP`、`BUNDLE_ID_ARMART`、`BUNDLE_ID_AVSDK`、`BUNDLE_ID_BABEL`。
 *
 * <h3>成员方法（14 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getAutoBundles</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getBundleDownloadOrder</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getBundleNameFromBundleId</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getBundleNameFromSwitchMask</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getBundleNameFromUpdateID</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getSwitchDefaultValue</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getSwitchMaskFromBundleId</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getSwitchMaskFromBundleName</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getSwitchMaxValue</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getSwitchMinValue</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getSwitchType</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getUpdateIDKeySet</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>getUpdateIdFromBundleName</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>init</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class AuraBundleInfos {
    public static final long AURA_MASK_SWITCH_TYPE_1 = 0;
    public static final long AURA_MASK_SWITCH_TYPE_1_EXTEND = 1152921504606846976L;
    public static final long AURA_MASK_SWITCH_TYPE_2 = 4611686018427387904L;
    public static final long AURA_MASK_SWITCH_TYPE_3 = 5764607523034234880L;
    public static final int BUNDLE_ID_ADDRESS = 29;
    public static final int BUNDLE_ID_ANDROIDPAY = 36;
    public static final int BUNDLE_ID_ARBOOK = 88;
    public static final int BUNDLE_ID_ARCLOTHES = 104;
    public static final int BUNDLE_ID_ARMAKEUP = 60;
    public static final int BUNDLE_ID_ARMART = 92;
    public static final int BUNDLE_ID_AVSDK = 85;
    public static final int BUNDLE_ID_BABEL = 90;
    public static final int BUNDLE_ID_BING = 14;
    public static final int BUNDLE_ID_BIZRISK = 142;
    public static final int BUNDLE_ID_BRANDSHANGOU = 93;
    public static final int BUNDLE_ID_BROWSERHISTORY = 24;
    public static final int BUNDLE_ID_CARD = 84;
    public static final int BUNDLE_ID_CART = 45;
    public static final int BUNDLE_ID_CASHIER = 96;
    public static final int BUNDLE_ID_CASHIERAFTERINSTALL = 139;
    public static final int BUNDLE_ID_CATEGORY = 26;
    public static final int BUNDLE_ID_CHARGE = 25;
    public static final int BUNDLE_ID_COMMUNE = 20;
    public static final int BUNDLE_ID_COMMUNITY = 65;
    public static final int BUNDLE_ID_COUPONCENTER = 11;
    public static final int BUNDLE_ID_CRONET = 107;
    public static final int BUNDLE_ID_CRONETPLAYER = 136;
    public static final int BUNDLE_ID_DCEP = 113;
    public static final int BUNDLE_ID_DEVELOPERMODE = 61;
    public static final int BUNDLE_ID_DEVICE_MODEL_COMPUTE = 121;
    public static final int BUNDLE_ID_DISCOVERATTENTION = 95;
    public static final int BUNDLE_ID_DISCOVERY = 94;
    public static final int BUNDLE_ID_DOLPHIN = 97;
    public static final int BUNDLE_ID_EDGE = 126;
    public static final int BUNDLE_ID_ENJOYBUY = 74;
    public static final int BUNDLE_ID_ENVLOGREPORT = 132;
    public static final int BUNDLE_ID_EVALUATECENTER = 21;
    public static final int BUNDLE_ID_FACERECOGNITION = 38;
    public static final int BUNDLE_ID_FAIRY = 2;
    public static final int BUNDLE_ID_FAVOURITIES = 8;
    public static final int BUNDLE_ID_FOLLOW = 47;
    public static final int BUNDLE_ID_FROSTFIRE = 50;
    public static final int BUNDLE_ID_GOODSTUFF = 46;
    public static final int BUNDLE_ID_HEADSHOULDERS = 66;
    public static final int BUNDLE_ID_HOME = 91;
    public static final int BUNDLE_ID_HOURLYGO = 114;
    public static final int BUNDLE_ID_ICSSDK = 53;
    public static final int BUNDLE_ID_IDCARD_NFC_VERIFY = 122;
    public static final int BUNDLE_ID_IDCARD_OCR_VERIFY = 124;
    public static final int BUNDLE_ID_INCOMINGCALL = 63;
    public static final int BUNDLE_ID_INSIGHTAR = 87;
    public static final int BUNDLE_ID_INTELLIGENTASSISTANCE = 56;
    public static final int BUNDLE_ID_INTELLIGENTSDKEXTEND = 57;
    public static final int BUNDLE_ID_ISVHOURRECOMMEND = 117;
    public static final int BUNDLE_ID_ISVPDHOURSHOP = 116;
    public static final int BUNDLE_ID_ISVSTTLEMENT = 120;
    public static final int BUNDLE_ID_JDBUSINESSADDRESS = 102;
    public static final int BUNDLE_ID_JDCASHREWARD = 98;
    public static final int BUNDLE_ID_JDCUSTOMCHANNEL = 82;
    public static final int BUNDLE_ID_JDDRTC = 135;
    public static final int BUNDLE_ID_JDFACE = 133;
    public static final int BUNDLE_ID_JDFAN = 80;
    public static final int BUNDLE_ID_JDFLUTTER = 86;
    public static final int BUNDLE_ID_JDFRIEND = 100;
    public static final int BUNDLE_ID_JDLIVELIST = 44;
    public static final int BUNDLE_ID_JDLIVELISTLIB = 106;
    public static final int BUNDLE_ID_JDMADE = 76;
    public static final int BUNDLE_ID_JDMAFLOWMAP = 137;
    public static final int BUNDLE_ID_JDMIAOSHA = 35;
    public static final int BUNDLE_ID_JDOUTBOUNDPLUGIN = 143;
    public static final int BUNDLE_ID_JDPAYCODE = 51;
    public static final int BUNDLE_ID_JDPAYCOMMON = 52;
    public static final int BUNDLE_ID_JDPAYGENERAL = 67;
    public static final int BUNDLE_ID_JDPAYSDK = 10;
    public static final int BUNDLE_ID_JDPAYVERIFY = 75;
    public static final int BUNDLE_ID_JDPAYWITHHOLD = 78;
    public static final int BUNDLE_ID_JDSDK_EXTERNAL = 1;
    public static final int BUNDLE_ID_JSHOP = 16;
    public static final int BUNDLE_ID_JSHOPCUSTOM = 27;
    public static final int BUNDLE_ID_LINK = 43;
    public static final int BUNDLE_ID_LIVELAZYCOMPONENT = 146;
    public static final int BUNDLE_ID_LIVEVERIFICATION = 30;
    public static final int BUNDLE_ID_LOGIN = 41;
    public static final int BUNDLE_ID_MAPBUNDLE = 141;
    public static final int BUNDLE_ID_MATRIXAR = 72;
    public static final int BUNDLE_ID_MEME = 64;
    public static final int BUNDLE_ID_MESSAGE = 79;
    public static final int BUNDLE_ID_MMONITOR = 123;
    public static final int BUNDLE_ID_MOCKLOCATION = 101;
    public static final int BUNDLE_ID_MYBANKCARD = 22;
    public static final int BUNDLE_ID_MYCALENDAR = 28;
    public static final int BUNDLE_ID_MYCARD = 73;
    public static final int BUNDLE_ID_MYCOUPON = 17;
    public static final int BUNDLE_ID_MYLIVE = 33;
    public static final int BUNDLE_ID_MYSTREET = 7;
    public static final int BUNDLE_ID_MYWALLET = 31;
    public static final int BUNDLE_ID_NETVIRTA = 112;
    public static final int BUNDLE_ID_NEWARRIVALS = 108;
    public static final int BUNDLE_ID_NEWCATEGORY = 125;
    public static final int BUNDLE_ID_NEWPRODUCT = 99;
    public static final int BUNDLE_ID_OMNICHANNELSEARCH = 110;
    public static final int BUNDLE_ID_OPENCV = 40;
    public static final int BUNDLE_ID_ORDERCENTER = 18;
    public static final int BUNDLE_ID_ORDERINFOCARD = 111;
    public static final int BUNDLE_ID_ORDER_UNIT = 115;
    public static final int BUNDLE_ID_PERSONAL = 58;
    public static final int BUNDLE_ID_PGDETAIL = 127;
    public static final int BUNDLE_ID_PRODUCTDETAIL = 9;
    public static final int BUNDLE_ID_PRODUCTDETAILFEEDS = 109;
    public static final int BUNDLE_ID_PRODUCTDETAILMINI = 119;
    public static final int BUNDLE_ID_PROMOTION = 131;
    public static final int BUNDLE_ID_PUB_ARTIFACT_BUSINESS = 129;
    public static final int BUNDLE_ID_PUB_PROVIDED_BUSINESS = 128;
    public static final int BUNDLE_ID_PUSH = 54;
    public static final int BUNDLE_ID_PUSHSERVICE = 145;
    public static final int BUNDLE_ID_QUICKPASS = 49;
    public static final int BUNDLE_ID_RANK = 15;
    public static final int BUNDLE_ID_RANKINGLIST = 103;
    public static final int BUNDLE_ID_RECOMMEND = 130;
    public static final int BUNDLE_ID_RISK_BANKCARD_OCR = 118;
    public static final int BUNDLE_ID_SCAN = 13;
    public static final int BUNDLE_ID_SEARCH = 12;
    public static final int BUNDLE_ID_SERVICE = 134;
    public static final int BUNDLE_ID_SETTING = 39;
    public static final int BUNDLE_ID_SETTLEMENT = 55;
    public static final int BUNDLE_ID_SHAREORDER = 83;
    public static final int BUNDLE_ID_SHOPATTENTION = 81;
    public static final int BUNDLE_ID_SONICREDPACKET = 71;
    public static final int BUNDLE_ID_STORY = 6;
    public static final int BUNDLE_ID_TARODYNAMIC = 144;
    public static final int BUNDLE_ID_THREEDPRODUCT = 48;
    public static final int BUNDLE_ID_THREEDTRYCLOTHES = 69;
    public static final int BUNDLE_ID_TOTAL = 0;
    public static final int BUNDLE_ID_TRYCLOTHES = 62;
    public static final int BUNDLE_ID_UNIFICATION = 68;
    public static final int BUNDLE_ID_UPHONE = 89;
    public static final int BUNDLE_ID_USERMANAGER = 34;
    public static final int BUNDLE_ID_VANGOPH = 70;
    public static final int BUNDLE_ID_VIRTUALHUMAN = 105;
    public static final int BUNDLE_ID_VOICE = 32;
    public static final int BUNDLE_ID_VOICEBUNDLE = 140;
    public static final int BUNDLE_ID_WECHATQR = 138;
    public static final int BUNDLE_ID_WORTHBUY = 19;
    private static BundleSettingProvider auraBundleInfos;

    public static String[] getAutoBundles() {
        return auraBundleInfos.a();
    }

    public static List<String> getBundleDownloadOrder() {
        return auraBundleInfos.getBundleDownloadOrder();
    }

    public static String getBundleNameFromBundleId(int index) {
        return auraBundleInfos.getBundleNameFromBundleId(index);
    }

    public static String getBundleNameFromSwitchMask(long value) {
        return auraBundleInfos.c(value);
    }

    public static String getBundleNameFromUpdateID(String text) {
        return auraBundleInfos.getBundleNameFromUpdateID(text);
    }

    public static long getSwitchDefaultValue(long value) {
        return auraBundleInfos.d(value);
    }

    public static long getSwitchMaskFromBundleId(int index) {
        return auraBundleInfos.g(index);
    }

    public static long getSwitchMaskFromBundleName(String text) {
        return auraBundleInfos.h(text);
    }

    public static long getSwitchMaxValue() {
        return auraBundleInfos.i();
    }

    public static long getSwitchMinValue() {
        return auraBundleInfos.f();
    }

    public static long getSwitchType(long value) {
        return auraBundleInfos.b(value);
    }

    public static Set<String> getUpdateIDKeySet() {
        return auraBundleInfos.e();
    }

    public static String getUpdateIdFromBundleName(String text) {
        return auraBundleInfos.getUpdateIdFromBundleName(text);
    }

    public static void init(String text, Application application) {
        BundleSettingProvider dVarJ;
        if (application == null) {
            throw new IllegalArgumentException("context is null !!");
        }
        if (auraBundleInfos != null) {
            return;
        }
        if ("jingdong".equals(text)) {
            dVarJ = dWrapper2.getJ();
        } else {
            if (!"global".equals(text)) {
                throw new IllegalArgumentException("not dWrapper3 valid clientId:" + text);
            }
            dVarJ = dWrapper3.getJ();
        }
        auraBundleInfos = dVarJ;
    }
}
