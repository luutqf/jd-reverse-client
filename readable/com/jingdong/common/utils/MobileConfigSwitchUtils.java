package com.jingdong.common.utils;

import android.text.TextUtils;
import com.jd.framework.json.JDJSON;
import com.jingdong.jdshare.sdk.ShareConfig;
import com.jingdong.pdj.libcore.utils.HourlyGoAddressHelper;
import com.jingdong.sdk.jdshare.utils.ToolUtil;
import com.jingdong.sdk.oklog.OKLog;
import java.util.List;

/**
 * 逆向注释：`com/jingdong/common/utils/MobileConfigSwitchUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`JD_ME_SOURCE_LIST`、`KEY_BLACK_LIST`、`KEY_CLOSE_CLEAR_CALLBACK_MEMORY`、`KEY_CLOSE_M_FOLD_FINISH`、`KEY_CLOSE_SHARE_ACTIVITY_LEAK_FIX`、`KEY_ENABLE_SOURCE_LIST`、`KEY_FACEBOOK_SHARE_BLACK_LIST`、`KEY_FACEBOOK_SHARE_Parma_BLACK_LIST`、`KEY_INSTAGRAM_SHARE_BLACK_LIST`、`KEY_INSTAGRAM_SHARE_Parma_BLACK_LIST`、`KEY_NEWWX_SHARE_JKL`、`KEY_NEWWX_SHARE_MP`。
 *
 * <h3>成员方法（50 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>adaptFoldQrCode</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>adaptFoldQrCodeNoUseMaxScreen1200</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>adaptFoldQrCodeUseMaxScreen1080</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>canShowTShare</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>closeBitmapNullJudge</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>closeShortUrlErrorRemoveTimeOut</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>closeToastDelay</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getConfigSwitch</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getJCommandInvalidCodeSwitch</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getKeyShareUnEnable</code></td><td>2</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getShareEnableShareWhatsAppTC</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getShareIconImage</code></td><td>2</td></tr>
 * <tr><td>13</td><td>public</td><td><code>getShareIconImageUrl</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>getShareIconMpImageUrl</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>getShareSourceConfigSwitch</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>getShareUnEnable</code></td><td>2</td></tr>
 * <tr><td>17</td><td>public</td><td><code>getShareUnEnableShareXhs</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>getShareunEnableShareGiftJump</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>getShotScreenDoubleClickTime</code></td><td>0</td></tr>
 * <tr><td>20</td><td>public</td><td><code>getShotScreenValidTime</code></td><td>0</td></tr>
 * <tr><td>21</td><td>public</td><td><code>getSwitchBooleanValue</code></td><td>3</td></tr>
 * <tr><td>22</td><td>public</td><td><code>getTransitionAnimationSwitch</code></td><td>0</td></tr>
 * <tr><td>23</td><td>public</td><td><code>getUnEnableMainShareGift</code></td><td>0</td></tr>
 * <tr><td>24</td><td>public</td><td><code>getUnenableFacebookUseShortUrlSwitch</code></td><td>0</td></tr>
 * <tr><td>25</td><td>public</td><td><code>getUnenableInstagramUseShortUrlSwitch</code></td><td>0</td></tr>
 * <tr><td>26</td><td>public</td><td><code>getUnenableUseShortUrlCopyUrlSwitch</code></td><td>0</td></tr>
 * <tr><td>27</td><td>public</td><td><code>getUnenableWhatsappUseShortUrlSwitch</code></td><td>0</td></tr>
 * <tr><td>28</td><td>public</td><td><code>getUtilBooleanConfigSwitch</code></td><td>1</td></tr>
 * <tr><td>29</td><td>public</td><td><code>getWaitTimeAfterShotScreen</code></td><td>0</td></tr>
 * <tr><td>30</td><td>public</td><td><code>isCloseShareScreenSimilarSkuEnable</code></td><td>0</td></tr>
 * <tr><td>31</td><td>public</td><td><code>isUrlParametersAppendCompatibilitySwitchEnable</code></td><td>0</td></tr>
 * <tr><td>32</td><td>public</td><td><code>screenShotEnable</code></td><td>0</td></tr>
 * <tr><td>33</td><td>public</td><td><code>screenShotMySwitch</code></td><td>0</td></tr>
 * <tr><td>34</td><td>public</td><td><code>unShowNewWxShareJKL</code></td><td>1</td></tr>
 * <tr><td>35</td><td>public</td><td><code>unShowNewWxShareMp</code></td><td>1</td></tr>
 * <tr><td>36</td><td>public</td><td><code>unShowNewWxShortUrl</code></td><td>1</td></tr>
 * <tr><td>37</td><td>public</td><td><code>unShowShareXHS</code></td><td>0</td></tr>
 * <tr><td>38</td><td>public</td><td><code>useAuraPreloadParallel</code></td><td>0</td></tr>
 * <tr><td>39</td><td>public</td><td><code>useCallbackMainThread</code></td><td>0</td></tr>
 * <tr><td>40</td><td>public</td><td><code>useFoldObviousIntent</code></td><td>0</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 10 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class MobileConfigSwitchUtils {
    private static final String COMPATIBILITY_CONFIG_CLOSE_SHARESCREEN_SIMILAER_SHKU = "isCloseShareScreenSimilarSku";
    private static final String COMPATIBILITY_CONFIG_URL_PARAMETERS_APPEND = "shareUrlParametersAppend";
    public static final String JD_ME_SOURCE_LIST = "ME";
    public static final String KEY_BLACK_LIST = "blackList";
    private static final String KEY_CLOSE_AURA_PRELOAD_PARALLEL = "jdShareCloseAuraPreloadParallel";
    public static final String KEY_CLOSE_CLEAR_CALLBACK_MEMORY = "closeClearCallbackMemory";
    private static final String KEY_CLOSE_FOLD_OBVIOUS_INTENT = "jdShareCloseObviousIntent";
    private static final String KEY_CLOSE_FOLD_OR_CODE_ADAPT = "jdShareCloseFoldQRCodeAdapt";
    private static final String KEY_CLOSE_FOLD_OR_CODE_ADAPT_USE_MAX = "jdShareCloseFoldQRCodeAdaptUseMax1080";
    static final String KEY_CLOSE_JD_SHARE_COMMAND_DIALOG_EDGE_TO_EDGE = "closeJDShareCommandDialogEdgeToEdge";
    public static final String KEY_CLOSE_M_FOLD_FINISH = "closeNFoldFinsh";
    static final String KEY_CLOSE_SHARE_ACTIVITY_BOTTOM_NO_BG = "closeShareActivityBottomNoBg";
    static final String KEY_CLOSE_SHARE_ACTIVITY_EDGE_TO_EDGE = "closeShareActivityEdgeToEdge";
    public static final String KEY_CLOSE_SHARE_ACTIVITY_LEAK_FIX = "closeShareActivityLeakFix";
    private static final String KEY_CLOSE_SHARE_CALLBACK_MAIN_THREAD = "jdShareCloseCallbackMainThread";
    private static final String KEY_CLOSE_TOAST_DELAY = "jdShareCloseToastDelay";
    public static final String KEY_ENABLE_SOURCE_LIST = "enableSourceList";
    public static final String KEY_FACEBOOK_SHARE_BLACK_LIST = "facebookShareSourceBlackList";
    public static final String KEY_FACEBOOK_SHARE_Parma_BLACK_LIST = "facebookShareKeyParmaSourceBlackList";
    public static final String KEY_INSTAGRAM_SHARE_BLACK_LIST = "instagramShareSourceBlackList";
    public static final String KEY_INSTAGRAM_SHARE_Parma_BLACK_LIST = "facebookShareKeyParmaSourceBlackList";
    public static final String KEY_NEWWX_SHARE_JKL = "newWxShareKeyParmaSourceBlackList";
    public static final String KEY_NEWWX_SHARE_MP = "newWxShareMPSourceBlackList";
    public static final String KEY_NEWWX_SHARE_SHORT_URL = "newWxShareUrlSourceBlackList";
    public static final String KEY_SCREEN_SHOT = "screenShot";
    public static final String KEY_SCREEN_SHOT_DOUBLE_CLICK_TIME = "doubleClickTime";
    public static final String KEY_SCREEN_SHOT_ENABLE = "enable";
    public static final String KEY_SCREEN_SHOT_VALID_TIME = "validTime";
    public static final String KEY_SCREEN_SHOT_WAIT_TIME = "waitTime";
    public static final String KEY_SHARE_ICON_IMAGE = "shareIconImage";
    public static final String KEY_SUPPORT_ME = "supportMeChannel";
    public static final String KEY_UNENABLE_JUMP = "unEnableJump";
    public static final String KEY_UNENABLE_MAIN_SHAREGIFT = "unEnableMainShareGift";
    public static final String KEY_UNENABLE_ShAREGFGT_JUMP = "unEnableShareGiftJump";
    public static final String KEY_USE_NEW_MP_PATH_SPLICING_RULE = "useNewMpPathSplicingRule";
    public static final String KEY_USE_NEW_SAVE_IMAGE_FUNCTION = "useNewSaveImageFunction";
    public static final String KEY_WHATSAPP_SHARE_BLACK_LIST = "whatsAppShareSourceBlackList";
    public static final String KEY_WHATSAPP_SHARE_Parma_BLACK_LIST = "whatsAppShareKeyParmaSourceBlackList";
    public static final String KEY_WHATSAPP_SHARE_TC_WHITE_LIST = "whatsAppUseTCWhiteList";
    public static final String KEY_WHITE_LIST = "whiteList";
    public static final String KEY_XHS_SHARE_BLACK_LIST = "xhsShareBlackList";
    private static final String MOBILE_CONFIG_JCommand_INVALID_CODE = "jCommandInvalidCode";
    public static final String MOBILE_CONFIG_JSON_DEFAULT_VALUE = "1";
    private static final String MOBILE_CONFIG_JSON_KEY = "switchType";
    public static final String MOBILE_CONFIG_JSON_VALUE_STATE_V2 = "2";
    private static final String MOBILE_CONFIG_NAME = "JDShare";
    private static final String MOBILE_CONFIG_TRANSITION_ANIMATION = "transitionAnimation";
    private static final String MOBILE_CONFIG_USESHORTURL_UNENABLE = "unenableUseShortUrlCopyUrl";
    private static final String MOBILE_CONFIG_USE_FACEBOOK_SHORTURL_UNENABLE = "unenableFacebookUseShortUrl";
    private static final String MOBILE_CONFIG_USE_INSTAGRAM_SHORTURL_UNENABLE = "unenableInstagramUseShortUrl";
    private static final String MOBILE_CONFIG_USE_WHATSAPP_SHORTURL_UNENABLE = "unenableWhatsAppUseShortUrl";
    private static final String MOBILE_CONFIG_XHS_USE_SYSTEM_SHARE = "xhsShareFallback";

    public static boolean adaptFoldQrCode() {
        return ShareConfig.getShareConfigImpl().useFoldableOrTabletCompat() && !getConfigSwitch(KEY_CLOSE_FOLD_OR_CODE_ADAPT);
    }

    public static boolean adaptFoldQrCodeNoUseMaxScreen1200() {
        return getConfigSwitch("adaptFoldQrCodeNoUseMaxScreen1200");
    }

    public static boolean adaptFoldQrCodeUseMaxScreen1080() {
        return !getConfigSwitch(KEY_CLOSE_FOLD_OR_CODE_ADAPT_USE_MAX);
    }

    public static boolean canShowTShare() {
        return "1".equals(ue0.a.b("JDShare", "canShowTShare", "switchType", "1"));
    }

    public static boolean closeBitmapNullJudge() {
        return getConfigSwitch("closeBitmapNullJudge");
    }

    public static boolean closeShortUrlErrorRemoveTimeOut() {
        return getConfigSwitch("closeShortUrlErrorRemoveTimeOut");
    }

    public static boolean closeToastDelay() {
        return getConfigSwitch(KEY_CLOSE_TOAST_DELAY);
    }

    @Deprecated
    static boolean getCompatibilityConfigSwitch(String text2) {
        return getConfigSwitch(text2);
    }

    public static boolean getConfigSwitch(String text2) {
        return "1".equals(ue0.a.a("JDShare", text2, "switchType"));
    }

    public static boolean getJCommandInvalidCodeSwitch() {
        return getConfigSwitch(MOBILE_CONFIG_JCommand_INVALID_CODE);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0037  */
    public static boolean getKeyShareUnEnable(String text2, String text22) {
        byte b11;
        List listOptParseArray;
        try {
            String strA = "";
            int iHashCode = text2.hashCode();
            if (iHashCode != 561774310) {
                if (iHashCode != 1999394194) {
                    if (iHashCode == 2032871314 && text2.equals(ShareUtil.S_INSTAGRAM)) {
                        b11 = 2;
                    } else {
                        b11 = -1;
                    }
                } else if (text2.equals(ShareUtil.S_WHATSAPP)) {
                    b11 = 0;
                } else {
                    b11 = -1;
                }
            } else if (text2.equals("Facebook")) {
                b11 = 1;
            } else {
                b11 = -1;
            }
            if (b11 == 0) {
                strA = ue0.a.a("JDShare", KEY_WHATSAPP_SHARE_Parma_BLACK_LIST, "blackList");
            } else if (b11 == 1 || b11 == 2) {
                strA = ue0.a.a("JDShare", "facebookShareKeyParmaSourceBlackList", "blackList");
            }
            return (TextUtils.isEmpty(strA) || (listOptParseArray = JDJSON.optParseArray(strA, String.class)) == null || !listOptParseArray.contains(text22)) ? false : true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean getShareEnableShareWhatsAppTC() {
        return getShareEnableShareWhatsAppTC(ToolUtil.getSource_scene());
    }

    public static String getShareIconImage(String text2, String text22) {
        return ue0.a.b("JDShare", KEY_SHARE_ICON_IMAGE, text2, text22);
    }

    public static String getShareIconImageUrl() {
        return getShareIconImage("imageUrl", "");
    }

    public static String getShareIconMpImageUrl() {
        return getShareIconImage("mpimageUrl", "");
    }

    public static String getShareSourceConfigSwitch(String text2) {
        return ue0.a.a("JDShare", KEY_ENABLE_SOURCE_LIST, text2);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0037  */
    public static boolean getShareUnEnable(String text2, String text22) {
        byte b11;
        String text3;
        try {
            String strA = "";
            int iHashCode = text2.hashCode();
            if (iHashCode != 561774310) {
                if (iHashCode != 1999394194) {
                    if (iHashCode == 2032871314 && text2.equals(ShareUtil.S_INSTAGRAM)) {
                        b11 = 2;
                    } else {
                        b11 = -1;
                    }
                } else if (text2.equals(ShareUtil.S_WHATSAPP)) {
                    b11 = 0;
                } else {
                    b11 = -1;
                }
            } else if (text2.equals("Facebook")) {
                b11 = 1;
            } else {
                b11 = -1;
            }
            if (b11 == 0) {
                text3 = KEY_WHATSAPP_SHARE_BLACK_LIST;
            } else {
                if (b11 != 1) {
                    if (b11 == 2) {
                        text3 = KEY_INSTAGRAM_SHARE_BLACK_LIST;
                    }
                    return TextUtils.isEmpty(strA) ? false : false;
                }
                text3 = KEY_FACEBOOK_SHARE_BLACK_LIST;
            }
            strA = ue0.a.a("JDShare", text3, "blackList");
            return TextUtils.isEmpty(strA) ? false : false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean getShareUnEnableShareXhs(String text2) {
        List listOptParseArray = JDJSON.optParseArray(ue0.a.a("JDShare", KEY_XHS_SHARE_BLACK_LIST, "blackList"), String.class);
        return listOptParseArray != null && listOptParseArray.contains(text2);
    }

    public static boolean getShareunEnableShareGiftJump(String text2) {
        List listOptParseArray = JDJSON.optParseArray(ue0.a.a("JDShare", KEY_UNENABLE_ShAREGFGT_JUMP, KEY_UNENABLE_JUMP), String.class);
        return listOptParseArray != null && listOptParseArray.contains(text2);
    }

    public static int getShotScreenDoubleClickTime() {
        try {
            return Integer.parseInt(ue0.a.b("JDShare", KEY_SCREEN_SHOT, KEY_SCREEN_SHOT_DOUBLE_CLICK_TIME, "1000"));
        } catch (NumberFormatException unused) {
            return 1000;
        }
    }

    public static int getShotScreenValidTime() {
        try {
            return Integer.parseInt(ue0.a.b("JDShare", KEY_SCREEN_SHOT, KEY_SCREEN_SHOT_VALID_TIME, "1000"));
        } catch (NumberFormatException unused) {
            return 1000;
        }
    }

    public static boolean getSwitchBooleanValue(String text2, String text22, boolean flag) {
        String strA = ue0.a.a("JDShare", text2, text22);
        return TextUtils.isEmpty(strA) ? flag : "1".equals(strA);
    }

    public static boolean getTransitionAnimationSwitch() {
        return getConfigSwitch(MOBILE_CONFIG_TRANSITION_ANIMATION);
    }

    public static boolean getUnEnableMainShareGift() {
        return getConfigSwitch(KEY_UNENABLE_MAIN_SHAREGIFT);
    }

    public static boolean getUnenableFacebookUseShortUrlSwitch() {
        return getConfigSwitch(MOBILE_CONFIG_USE_FACEBOOK_SHORTURL_UNENABLE, "1");
    }

    public static boolean getUnenableInstagramUseShortUrlSwitch() {
        return getConfigSwitch(MOBILE_CONFIG_USE_INSTAGRAM_SHORTURL_UNENABLE, "1");
    }

    public static boolean getUnenableUseShortUrlCopyUrlSwitch() {
        return getConfigSwitch(MOBILE_CONFIG_USESHORTURL_UNENABLE);
    }

    public static boolean getUnenableWhatsappUseShortUrlSwitch() {
        return getConfigSwitch(MOBILE_CONFIG_USE_WHATSAPP_SHORTURL_UNENABLE, "1");
    }

    public static boolean getUtilBooleanConfigSwitch(String text2) {
        return getConfigSwitch(text2);
    }

    public static int getWaitTimeAfterShotScreen() {
        try {
            return Integer.parseInt(ue0.a.b("JDShare", KEY_SCREEN_SHOT, "waitTime", HourlyGoAddressHelper.CODE_NO_STORE_CACHE));
        } catch (NumberFormatException unused) {
            return 500;
        }
    }

    public static boolean isCloseShareScreenSimilarSkuEnable() {
        return getConfigSwitch(COMPATIBILITY_CONFIG_CLOSE_SHARESCREEN_SIMILAER_SHKU);
    }

    static boolean isEdgeToEdgeEnabled(String text2) {
        return !"1".equals(text2);
    }

    public static boolean isUrlParametersAppendCompatibilitySwitchEnable() {
        return getCompatibilityConfigSwitch(COMPATIBILITY_CONFIG_URL_PARAMETERS_APPEND);
    }

    public static boolean screenShotEnable() {
        return TextUtils.equals(ue0.a.b("JDShare", KEY_SCREEN_SHOT, "enable", "1"), "1");
    }

    public static boolean screenShotMySwitch() {
        return TextUtils.equals(ue0.a.b("JDShare", KEY_SCREEN_SHOT, SwitchQueryFetcher.SCREEN_SHOT_SHARE, "1"), "1") && screenShotEnable();
    }

    public static boolean unShowNewWxShareJKL(String text2) {
        List listOptParseArray = JDJSON.optParseArray(ue0.a.a("JDShare", KEY_NEWWX_SHARE_JKL, "blackList"), String.class);
        return listOptParseArray == null || !listOptParseArray.contains(text2);
    }

    public static boolean unShowNewWxShareMp(String text2) {
        List listOptParseArray = JDJSON.optParseArray(ue0.a.a("JDShare", KEY_NEWWX_SHARE_MP, "blackList"), String.class);
        return listOptParseArray == null || !listOptParseArray.contains(text2);
    }

    public static boolean unShowNewWxShortUrl(String text2) {
        List listOptParseArray = JDJSON.optParseArray(ue0.a.a("JDShare", KEY_NEWWX_SHARE_SHORT_URL, "blackList"), String.class);
        return listOptParseArray == null || !listOptParseArray.contains(text2);
    }

    public static boolean unShowShareXHS() {
        return getSwitchBooleanValue("unShowXHSShareChanel", false);
    }

    public static boolean useAuraPreloadParallel() {
        return !getConfigSwitch(KEY_CLOSE_AURA_PRELOAD_PARALLEL);
    }

    public static boolean useCallbackMainThread() {
        return !getConfigSwitch(KEY_CLOSE_SHARE_CALLBACK_MAIN_THREAD);
    }

    public static boolean useFoldObviousIntent() {
        return !getConfigSwitch(KEY_CLOSE_FOLD_OBVIOUS_INTENT);
    }

    public static boolean useJDShareCommandDialogEdgeToEdge() {
        return isEdgeToEdgeEnabled(ue0.a.b("JDShare", KEY_CLOSE_JD_SHARE_COMMAND_DIALOG_EDGE_TO_EDGE, "switchType", "0"));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0038  */
    public static boolean useNewMpPathSplicingRule(String text2) {
        boolean flag = false;
        if (TextUtils.isEmpty(text2)) {
            return false;
        }
        String strB = ue0.a.b("JDShare", KEY_USE_NEW_MP_PATH_SPLICING_RULE, "mpMiddlePath", "pages/gold/item/pages/sharePage/index");
        if (!TextUtils.isEmpty(strB)) {
            if (text2.startsWith(strB)) {
                flag = true;
            } else {
                if (text2.startsWith("/" + strB)) {
                    flag = true;
                }
            }
        }
        OKLog.d("WeChatUtils", "is middlePath :" + flag + "  &--originMPath: " + text2);
        return flag;
    }

    public static String useNewSaveImageFunction() {
        return ue0.a.a("JDShare", KEY_USE_NEW_SAVE_IMAGE_FUNCTION, "switchType");
    }

    public static boolean useShareActivityBottomNoBg() {
        return !getConfigSwitch(KEY_CLOSE_SHARE_ACTIVITY_BOTTOM_NO_BG, "0");
    }

    public static boolean useShareActivityEdgeToEdge() {
        return isEdgeToEdgeEnabled(ue0.a.b("JDShare", KEY_CLOSE_SHARE_ACTIVITY_EDGE_TO_EDGE, "switchType", "0"));
    }

    public static boolean useShareActivityLeakFix() {
        return !getConfigSwitch(KEY_CLOSE_SHARE_ACTIVITY_LEAK_FIX, "0");
    }

    public static boolean useXhsSystemShare() {
        return getSwitchBooleanValue(MOBILE_CONFIG_XHS_USE_SYSTEM_SHARE, false);
    }

    public static boolean getConfigSwitch(String text2, String text22) {
        return "1".equals(ue0.a.b("JDShare", text2, "switchType", text22));
    }

    public static boolean getShareEnableShareWhatsAppTC(String text2) {
        List listOptParseArray = JDJSON.optParseArray(ue0.a.b("JDShare", KEY_WHATSAPP_SHARE_TC_WHITE_LIST, KEY_WHITE_LIST, "[\"GlobalSales_YaoQingYouLi\"]"), String.class);
        return listOptParseArray != null && listOptParseArray.contains(text2);
    }

    public static boolean getSwitchBooleanValue(String text2, boolean flag) {
        return getSwitchBooleanValue(text2, "switchType", flag);
    }
}
