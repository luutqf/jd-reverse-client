package com.jingdong.common.utils;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.annotation.Keep;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONArray;
import com.jd.framework.json.JDJSONObject;
import com.jd.libs.hybrid.HybridSDK;
import com.jd.libs.xconsole.XLog;
import com.jd.libs.xwin.base.utils.ConfigAdapter;
import com.jd.libs.xwin.dong.DongManager;
import com.jd.libs.xwin.interfaces.IWebView;
import com.jd.libs.xwin.utils.CookieManager;
import com.jd.sdk.language.MultiLanguageManager;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.app.mall.performance.PerformanceReporter;
import com.jingdong.common.BaseActivity;
import com.jingdong.common.MBaseKeyNames;
import com.jingdong.common.cps.JDUnionWebviewDelegate;
import com.jingdong.common.deeplinkhelper.DeepLinkBabelHelper;
import com.jingdong.common.deeplinkhelper.DeepLinkCommuneHelper;
import com.jingdong.common.jump.JumpUtil;
import com.jingdong.common.jump.OpenAppJumpController;
import com.jingdong.common.unification.router.JDRouter;
import com.jingdong.common.unification.title.theme.ThemeTitleConstant;
import com.jingdong.common.utils.pay.JumpUtils;
import com.jingdong.common.utils.pay.PayUtils;
import com.jingdong.common.utils.security.JDUUIDEncHelper;
import com.jingdong.common.web.MKeyNames;
import com.jingdong.common.web.entity.JsBridgeEntity;
import com.jingdong.common.web.entity.WebEntity;
import com.jingdong.common.web.ui.CommonMFragment;
import com.jingdong.common.web.uibinder.IWebUiBinder;
import com.jingdong.common.web.util.ConfigUtil;
import com.jingdong.common.web.util.JDWebCookieHelper;
import com.jingdong.common.web.util.URLUtils;
import com.jingdong.common.web.util.WebUtils;
import com.jingdong.hybrid.ui.JDWebView;
import com.jingdong.hybrid.utils.HybridException;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.config.Configuration;
import com.jingdong.jdsdk.mta.JDMtaUtils;
import com.jingdong.jdsdk.network.toolbox.ExceptionReporter;
import com.jingdong.jdsdk.utils.NetUtils;
import com.jingdong.jdsdk.utils.SDKUtils;
import com.jingdong.sdk.baseinfo.BaseInfo;
import com.jingdong.sdk.bmode.util.JDBModeUtils;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.sdk.threadpool.ThreadManager;
import com.jingdong.web.sdk.webkit.WebSettings;
import com.un.lib.popup.JDTopPopupWindowHelper;
import java.io.File;
import java.lang.reflect.Method;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import performance.jd.jdreportperformance.JDReportInterface;
import performance.jd.jdreportperformance.bizmonitor.BizMonitorParam;
import tv.danmaku.ijk.media.ext.report.ReportConstant;

/**
 * 逆向注释：`com/jingdong/common/utils/WebViewHelper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`WEB_URL_FILTER_RULE`、`bableRules`、`commentDetailRules`、`cpsUnionRules`、`enjoyBuyRules`、`faxianArticleRules`、`faxianAuthorRules`、`inventoryDetailRules`、`jdCouponRules`、`jdPayRules`、`jshopRules`、`livePlayerRoomRules`。
 *
 * <h3>成员方法（69 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>canUseDongWebView</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>checkClearCookie</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>clearBugJs</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>clearWebViewCache</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>disableWebViewCache</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>enableWebViewCache</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>filterParam</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getBabelActivityId</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getBasicUserAgent</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getBundleFromUrl</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getCommentDetailInfo</code></td><td>1</td></tr>
 * <tr><td>13</td><td>private</td><td><code>getEP</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>getFaxianArticleInfo</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>getFaxianAuthorId</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>getInventoryId</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>getJdBusinessUserAgent</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>getJdUa</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>getJdUaInfo2</code></td><td>0</td></tr>
 * <tr><td>21</td><td>public</td><td><code>getJdUaInfoEncryptUuid</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>getJdUaInfoEncryptUuidWithoutMta</code></td><td>0</td></tr>
 * <tr><td>23</td><td>public</td><td><code>getJdUaInfoWithoutMta</code></td><td>0</td></tr>
 * <tr><td>24</td><td>public</td><td><code>getJdUaRealTime</code></td><td>1</td></tr>
 * <tr><td>25</td><td>public</td><td><code>getLanguageValue</code></td><td>2</td></tr>
 * <tr><td>26</td><td>public</td><td><code>getLivePlayerRoomInfo</code></td><td>1</td></tr>
 * <tr><td>27</td><td>private</td><td><code>getMatchGroup</code></td><td>2</td></tr>
 * <tr><td>28</td><td>public</td><td><code>getMtaStartPosition</code></td><td>3</td></tr>
 * <tr><td>29</td><td>public</td><td><code>getMultiLanguageSwitch</code></td><td>2</td></tr>
 * <tr><td>30</td><td>public</td><td><code>getOrgUserAgent</code></td><td>1</td></tr>
 * <tr><td>31</td><td>public</td><td><code>getPinGouId</code></td><td>1</td></tr>
 * <tr><td>32</td><td>public</td><td><code>getSearchResultInfo</code></td><td>1</td></tr>
 * <tr><td>33</td><td>public</td><td><code>getSessionInfoWithRegex</code></td><td>2</td></tr>
 * <tr><td>34</td><td>public</td><td><code>getShopId</code></td><td>1</td></tr>
 * <tr><td>35</td><td>public</td><td><code>getSkuId</code></td><td>1</td></tr>
 * <tr><td>36</td><td>public</td><td><code>getUrlFilterRule</code></td><td>0</td></tr>
 * <tr><td>37</td><td>public</td><td><code>getVideoBuyInfo</code></td><td>1</td></tr>
 * <tr><td>38</td><td>public</td><td><code>getWebViewJankInfo</code></td><td>0</td></tr>
 * <tr><td>39</td><td>public</td><td><code>initUA</code></td><td>1</td></tr>
 * <tr><td>40</td><td>public</td><td><code>initUserAgent</code></td><td>1</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 29 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class WebViewHelper {
    private static final String APP_CACAHE_DIRNAME = "/jdappwebcache";
    private static final String JSHOP_URL_ADAPTER_DEFAULT = "[{\"name\":\"toInventoryDetail\",\"rules\":[{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/h5\\\\.m\\\\.jd\\\\.com\\\\/active\\\\/faxian\\\\/inventory\\\\/index\\\\.html\\\\?(?:.+&)*id=(\\\\d+)\"}]},{\"name\":\"toCommentDetail\",\"rules\":[{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/share\\\\.m\\\\.jd\\\\.com\\\\/shareOrder\\\\/showSharePage\\\\.action\\\\?(?:.+&)*productId=(\\\\d+)\"}]},{\"name\":\"toFaxianAuthor\",\"rules\":[{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/h5\\\\.m\\\\.jd\\\\.com\\\\/active\\\\/faxian\\\\/html\\\\/public\\\\.html\\\\?(?:.+&)*authorId=(\\\\d+)\"},{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/eco\\\\.m\\\\.jd\\\\.com\\\\/content\\\\/dr_home\\\\/index\\\\.html\\\\?(?:.+&)*authorId=(\\\\d+)\"}]},{\"name\":\"toVideoBuy\",\"rules\":[{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/h5\\\\.m\\\\.jd\\\\.com\\\\/active\\\\/faxian\\\\/video\\\\/index\\\\.html\\\\?(?:.+&)*id=(\\\\d+)\"}]},{\"name\":\"toPinGou\",\"rules\":[{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/wqs\\\\.jd\\\\.com\\\\/pingou\\\\/item\\\\.shtml\\\\?sku=(\\\\d+)*\"}]},{\"name\":\"toCouponCenter\",\"rules\":[{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/coupon\\\\.m\\\\.jd\\\\.com\\\\/center\\\\/getCouponCenter\\\\.action.*\"}]},{\"name\":\"toHdxSpDetail\",\"rules\":[{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/h5\\\\.m\\\\.jd\\\\.com\\\\/active\\\\/haodongxi\\\\/nice-goods\\\\.html\\\\?(?:.+&)*id=(\\\\d+)\"}]},{\"name\":\"toLivePlayerRoom\",\"rules\":[{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/lives\\\\.jd\\\\.com\\\\/(\\\\d+)\"},{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/lives\\\\.jd\\\\.com\\\\/#\\\\/(\\\\d+)\"},{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/h5\\\\.m\\\\.jd\\\\.com\\\\/active\\\\/3Py5mBpfcJux1LmBJb2gCQB2XFb7\\\\/live\\\\.html\\\\?(?:.+&)*id=(\\\\d+)\"},{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/h5\\\\.m\\\\.jd\\\\.com\\\\/active\\\\/4PWVRtMJhmRHkFqHzfP94mJT4qmu\\\\/live\\\\.html\\\\?(?:.+&)*id=(\\\\d+)\"},{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/h5\\\\.m\\\\.jd\\\\.com\\\\/dev\\\\/3pbY8ZuCx4ML99uttZKLHC2QcAMn\\\\/live\\\\.html\\\\?(?:.+&)*id=(\\\\d+)\"}]},{\"name\":\"webp\",\"rules\":[{\"type\":\"webpSwitch\",\"useWebp\":1}]},{\"name\":\"toJdMiniProg\",\"rules\":[{\"type\":\"regexString\",\"regexString\":\"http(s?)://mini-app-static\\\\.jd\\\\.com\\\\/apps\\\\/mpshare\\\\/index\\\\.html\\\\b(?=.*(&|\\\\?)category=jump(&|\\\\b))(?=.*(&|\\\\?)des=jdmp(&|\\\\b))(?=.*(&|\\\\?)vapptype=[0-9](&|\\\\b))(?=.*(&|\\\\?)appId=[A-Za-z0-9]{6,40}(&|\\\\b)).*\"},{\"type\":\"regexString\",\"regexString\":\"http(s?)://miniapp-fe\\\\.jd\\\\.com\\\\/myshare\\\\b(?=.*(&|\\\\?)category=jump(&|\\\\b))(?=.*(&|\\\\?)des=jdmp(&|\\\\b))(?=.*(&|\\\\?)vapptype=[0-9]{1,3}(&|\\\\b))(?=.*(&|\\\\?)appId=[A-Za-z0-9]{6,40}(&|\\\\b)).*\"}]},{\"name\":\"toVideoBuyPortrait\",\"rules\":[{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/h5\\\\.m\\\\.jd\\\\.com\\\\/active\\\\/faxian\\\\/video\\\\/indexShu\\\\.html.*\"}]},{\"name\":\"URLException\",\"rules\":[{\"type\":\"exception\",\"contain\":[\"un.m.jd.com/cgi-bin/app/appjmp\"]}]},{\"name\":\"toHdxZtList\",\"rules\":[{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/h5\\\\.m\\\\.jd\\\\.com\\\\/active\\\\/haodongxi\\\\/subjects-list\\\\.html\\\\?(?:.+&)*id=(\\\\d+)\"}]},{\"name\":\"toProductList\",\"rules\":[{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/so\\\\.m\\\\.jd\\\\.com\\\\/ware\\\\/search\\\\.action\\\\?(?:.+&)*keyword=(.*)\"}]},{\"name\":\"toMyJD\",\"rules\":[{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/wqs\\\\.jd\\\\.com\\\\/my\\\\/indexv2\\\\.shtml\"}]},{\"name\":\"toCart\",\"rules\":[{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/wqdeal\\\\.jd\\\\.com\\\\/deal\\\\/mshopcart\\\\/mycart\"}]},{\"name\":\"toHomePage\",\"rules\":[{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/JdStatPrefs\\\\.jd\\\\.com(?:/)?\\\\?isopen=1.*\"}]},{\"name\":\"toCashier\",\"rules\":[{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/pay\\\\.m\\\\.jd\\\\.com\\\\/.*\"},{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/paybeta\\\\.m\\\\.jd\\\\.com\\\\/.*\"},{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/beta-cashier\\\\.m\\\\.jd\\\\.com.*\"},{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/cashier\\\\.m\\\\.jd\\\\.com.*\"},{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/beta-mpay\\\\.m\\\\.jd\\\\.com\\\\/.((?!(useM=1)).)*$\"},{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/mpay\\\\.m\\\\.jd\\\\.com\\\\/.((?!(useM=1)).)*$\"}]},{\"name\":\"toSkyTower\",\"rules\":[{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/pro(?:\\\\.m)?\\\\.jd\\\\.com\\\\/mall\\\\/active\\\\/([a-zA-Z0-9]+)\\\\/index\\\\.html\"},{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/h5(?:\\\\.m)?\\\\.jd\\\\.com\\\\/rn\\\\/([a-zA-Z0-9]+)\\\\/index\\\\.html\"},{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/(?:[a-z]+)-pro\\\\.m\\\\.jd\\\\.com\\\\/mall\\\\/active\\\\/([a-zA-Z0-9]+)\\\\/index\\\\.html\"},{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/probeta\\\\.m\\\\.jd\\\\.com\\\\/([a-zA-Z0-9]+)\\\\/index\\\\.html\"},{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/probeta\\\\.m\\\\.jd\\\\.com\\\\/mall\\\\/active\\\\/([a-zA-Z0-9]+)\\\\/index\\\\.html\"},{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/beta-babel\\\\.jd\\\\.com\\\\/rn\\\\/preview\\\\/([a-zA-Z0-9]+)\\\\/index\\\\.html\"},{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/prodev(?:\\\\.m)?\\\\.jd\\\\.com\\\\/mall\\\\/active\\\\/([a-zA-Z0-9]+)\\\\/index\\\\.html\"}]},{\"name\":\"toMall\",\"rules\":[{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/ok\\\\.jd\\\\.com\\\\/JdStatPrefs\\\\/index\\\\-(\\\\d+)\"},{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/mall\\\\.jd\\\\.com\\\\/index\\\\-(\\\\d+)\"},{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/shop\\\\.m\\\\.jd\\\\.com\\\\/\\\\?(?:.+&)*shopId=(\\\\d+)\"},{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/shop\\\\.m\\\\.jd\\\\.com\\\\?(?:.+&)*shopId=(\\\\d+)\"},{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/shop\\\\.m\\\\.jd\\\\.com\\\\/shop\\\\/home\\\\?(?:.+&)*shopId=(\\\\d+)\"}]},{\"name\":\"toCpsUnion\",\"rules\":[{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/union[-|.]click\\\\.jd\\\\.com\\\\/.*\"},{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/u\\\\.jd\\\\.com\\\\/.*\"}]},{\"name\":\"toWareDetail\",\"rules\":[{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/(?:item\\\\.m\\\\.jd\\\\.com\\\\/product|JdStatPrefs\\\\.jd\\\\.com\\\\/product|item\\\\.jd\\\\.com)\\\\/(\\\\d+)\"},{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/(?:item\\\\.)?JdStatPrefs\\\\.jd\\\\.com\\\\/ware\\\\/view\\\\.action\\\\?(?:.+&)*wareId=(\\\\d+)\"},{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/(?:mitem\\\\.jd\\\\.hk|JdStatPrefs\\\\.yiyaojd\\\\.com)\\\\/product\\\\/(\\\\d+)\\\\.html\"},{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/(?:mitem\\\\.jd\\\\.hk|JdStatPrefs\\\\.yiyaojd\\\\.com)\\\\/ware\\\\/view\\\\.action\\\\?(?:.+&)*wareId=(\\\\d+)\"},{\"type\":\"regexString\",\"regexString\":\"^http(?:s)?:\\\\/\\\\/(?:wqitem\\\\.jd\\\\.com|wqs\\\\.jd\\\\.com|wq\\\\.jd\\\\.com|wqitem\\\\.jd\\\\.hk)\\\\/item\\\\/view\\\\?(?:.+&)*sku=(\\\\d+)\"}]}]";
    public static final String WEB_URL_FILTER_RULE = "WEB_URL_FILTER_RULE";
    private static final AtomicBoolean fetchedRule = new AtomicBoolean(false);
    private static WebViewHelper instance;
    private static volatile Boolean urlFilterStartupGray;
    public ArrayList<UrlFilterRule> bableRules;
    public ArrayList<UrlFilterRule> commentDetailRules;
    public ArrayList<UrlFilterRule> cpsUnionRules;
    public ArrayList<UrlFilterRule> enjoyBuyRules;
    public ArrayList<UrlFilterRule> faxianArticleRules;
    public ArrayList<UrlFilterRule> faxianAuthorRules;
    public ArrayList<UrlFilterRule> inventoryDetailRules;
    public ArrayList<UrlFilterRule> jdCouponRules;
    public ArrayList<UrlFilterRule> jdPayRules;
    public ArrayList<UrlFilterRule> jshopRules;
    public ArrayList<UrlFilterRule> livePlayerRoomRules;
    public ArrayList<UrlFilterRule> miniProgUrlRule;
    public ArrayList<UrlFilterRule> myCartRules;
    public ArrayList<UrlFilterRule> myJDRules;
    public ArrayList<UrlFilterRule> openHomeRule;
    public ArrayList<UrlFilterRule> pingouUrlRule;
    public ArrayList<UrlFilterRule> productDetailRules;
    public ArrayList<UrlFilterRule> productListRules;
    public ArrayList<UrlFilterRule> singleProductDetailRules;
    public ArrayList<UrlFilterRule> singleTopicDetailRules;
    public ArrayList<UrlFilterRule> videoBuyPortraitRules;
    public ArrayList<UrlFilterRule> videoBuyRules;

    public static class UrlFilterRule {
        public String type = "";
        public String startsWith = "";
        public ArrayList<String> contain = new ArrayList<>();
        public String wareIdKey = "";
        public String regexString = "";
    }

    private WebViewHelper() {
    }

    public static boolean canUseDongWebView(String text2) {
        if (TextUtils.isEmpty(text2) || !zc0.c.h()) {
            return false;
        }
        String string = ConfigAdapter.getString("wvCorePageStrategy", "dongWhite", "");
        String string2 = ConfigAdapter.getString("wvCorePageStrategy", "x5White", "");
        String string3 = ConfigAdapter.getString("wvCorePageStrategy", "sysWhite", "");
        boolean zHostListWithKeyWord = TextUtils.isEmpty(string) ? true : WebUtils.hostListWithKeyWord(text2, string);
        if (WebUtils.hostListWithKeyWord(text2, string2) || WebUtils.hostListWithKeyWord(text2, string3)) {
            return false;
        }
        return zHostListWithKeyWord;
    }

    public static void checkClearCookie() {
        final int index = ConfigUtil.getInt("CookieMaxClear", 0);
        if (index <= 0) {
            XLog.getDByString2("MContainer", "onForeToBackground: cookieMax <= 0，不执行清理cookie");
        } else {
            ThreadManager.light().post(new Runnable() { // from class: com.jingdong.common.utils.WebViewHelper.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        WebUtils.clearJdComCookiesWhenTooLarge(index);
                    } catch (Throwable unused) {
                    }
                }
            }, "hybrid-clearCookie");
        }
    }

    @TargetApi(11)
    @Deprecated
    public static void clearBugJs(WebView webView) {
        if (SDKUtils.getSDKVersion() >= 11) {
            try {
                webView.removeJavascriptInterface("searchBoxJavaBridge_");
                webView.removeJavascriptInterface("accessibility");
                webView.removeJavascriptInterface("accessibilityTraversal");
                return;
            } catch (Throwable unused) {
            }
        }
        try {
            Method method = webView.getClass().getMethod("removeJavascriptInterface", String.class);
            if (method != null) {
                method.invoke(webView, "searchBoxJavaBridge_");
                method.invoke(webView, "accessibility");
                method.invoke(webView, "accessibilityTraversal");
            }
        } catch (Throwable unused2) {
        }
    }

    public static void clearWebViewCache(Context context) {
        try {
            context.deleteDatabase("webview.db");
            context.deleteDatabase("webviewCache.db");
        } catch (Exception error11) {
            error11.printStackTrace();
        }
        File file = new File(context.getFilesDir().getAbsolutePath() + APP_CACAHE_DIRNAME);
        if (context.getCacheDir() != null) {
            File file2 = new File(context.getCacheDir().getAbsolutePath() + "/webviewCache");
            try {
                if (file2.exists()) {
                    context.deleteFile(file2.getName());
                }
            } catch (Exception error12) {
                error12.printStackTrace();
            }
        }
        try {
            context.deleteDatabase("webview.db");
            context.deleteDatabase("webviewCache.db");
            if (file.exists()) {
                context.deleteFile(file.getName());
            }
        } catch (Exception error13) {
            error13.printStackTrace();
        }
    }

    @Deprecated
    public static void disableWebViewCache(WebView webView) {
    }

    @Deprecated
    public static void enableWebViewCache(WebView webView, Context context) {
    }

    public static String filterParam(String text2, String text22) {
        return !TextUtils.isEmpty(text2) ? text2 : text22;
    }

    public static String getBabelActivityId(String text2) {
        if (getInstance().bableRules == null) {
            parseRule(CommonBase.getJdSharedPreferences().getString("WEB_URL_FILTER_RULE", ""), DeepLinkBabelHelper.HOST_BABEL_ACTIVITY);
        }
        if (getInstance().bableRules == null) {
            return "";
        }
        for (int index = 0; index < getInstance().bableRules.size(); index++) {
            UrlFilterRule urlFilterRule = getInstance().bableRules.get(index);
            if ("regexString".equals(urlFilterRule.type) && !TextUtils.isEmpty(urlFilterRule.regexString)) {
                String matchGroup = getMatchGroup(urlFilterRule.regexString, text2);
                if (!TextUtils.isEmpty(matchGroup)) {
                    return matchGroup;
                }
            }
        }
        return "";
    }

    public static String getBasicUserAgent() {
        try {
            StringBuffer jdUaInfo2 = getJdUaInfo2();
            jdUaInfo2.append("jdSupportDarkMode/");
            int index = 1;
            if (DeepDarkChangeManager.getInstance().getUIMode() != 1) {
                index = 0;
            }
            jdUaInfo2.append(index);
            jdUaInfo2.append(";");
            if (MultiLanguageManager.getInstance().enableMultiLanguage() && getMultiLanguageSwitch("language", "1")) {
                jdUaInfo2.append("lang/");
                jdUaInfo2.append(MultiLanguageManager.getInstance().getCurrentLanguage().getAlias());
                jdUaInfo2.append(";");
            }
            if (MultiLanguageManager.getInstance().enableMultiSite() && getMultiLanguageSwitch("site", "1")) {
                jdUaInfo2.append("site/");
                jdUaInfo2.append(MultiLanguageManager.getInstance().getCurrentSite());
                jdUaInfo2.append(";");
            }
            if (getMultiLanguageSwitch(TNConstants.MODE_VIEW_ELDER, "1")) {
                jdUaInfo2.append("elder/");
                jdUaInfo2.append(JDBModeUtils.getCurrentMode());
                jdUaInfo2.append(";");
            }
            if (getMultiLanguageSwitch("ccy", "1")) {
                jdUaInfo2.append("ccy/");
                jdUaInfo2.append(MultiLanguageManager.getInstance().getCurrentCurrency());
                jdUaInfo2.append(";");
            }
            if (getMultiLanguageSwitch("tz", "1")) {
                jdUaInfo2.append("tz/");
                jdUaInfo2.append(MultiLanguageManager.getInstance().getCurrentTimeZone());
                jdUaInfo2.append(";");
            }
            return jdUaInfo2.toString();
        } catch (Throwable unused) {
            HybridException.reportException956NoReserved("2", "ERR_BASIC_USER_AGENT", "", "getBasicUserAgent, try-catch", "");
            return "";
        }
    }

    public static Bundle getBundleFromUrl(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return null;
        }
        try {
            Uri uri = Uri.parse(text2);
            if (uri == null) {
                return null;
            }
            try {
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                if (queryParameterNames != null && queryParameterNames.size() > 0) {
                    Bundle bundle = new Bundle();
                    for (String text22 : queryParameterNames) {
                        bundle.putString(text22, uri.getQueryParameter(text22));
                    }
                    bundle.putString("webUrl", text2);
                    return bundle;
                }
                return null;
            } catch (Exception error11) {
                error11.printStackTrace();
                ExceptionReporter.reportWebViewCommonError("WebViewHelper->getBundleFromUrlError", text2, error11.getMessage(), "webview帮助类解析url异常");
                return null;
            }
        } catch (Exception unused) {
        }
    }

    public static String[] getCommentDetailInfo(String text2) {
        if (getInstance().commentDetailRules == null) {
            parseRule(CommonBase.getJdSharedPreferences().getString("WEB_URL_FILTER_RULE", ""), JumpUtil.VALUE_DES_COMMENT_DETAIL);
        }
        if (getInstance().commentDetailRules == null) {
            return null;
        }
        for (int index = 0; index < getInstance().commentDetailRules.size(); index++) {
            UrlFilterRule urlFilterRule = getInstance().commentDetailRules.get(index);
            if ("regexString".equals(urlFilterRule.type) && !TextUtils.isEmpty(urlFilterRule.regexString) && !TextUtils.isEmpty(getMatchGroup(urlFilterRule.regexString, text2))) {
                Uri uri = Uri.parse(text2);
                String queryParameter = uri.getQueryParameter("productId");
                String queryParameter2 = uri.getQueryParameter(DeepLinkCommuneHelper.COMMENT_ID);
                if (!TextUtils.isEmpty(queryParameter) && !TextUtils.isEmpty(queryParameter2)) {
                    return new String[]{queryParameter, queryParameter2};
                }
            }
        }
        return null;
    }

    private static String getEP() {
        try {
            HashMap map = new HashMap();
            map.put("sv", BaseInfo.getAndroidVersion());
            map.put("ud", StatisticsReportUtil.readDeviceUUID());
            map.put("ad", BaseInfo.getAndroidId());
            map.put("ov", String.valueOf(Build.VERSION.SDK_INT));
            map.put("od", BaseInfo.getOAID());
            return Uri.encode(wq.e.c(JdSdk.getInstance().getApplication()).b(map, wq.e.b.MODIFIED_BASE64));
        } catch (Exception error11) {
            error11.printStackTrace();
            return "";
        }
    }

    public static String getFaxianArticleInfo(String text2) {
        if (getInstance().faxianArticleRules == null) {
            parseRule(CommonBase.getJdSharedPreferences().getString("WEB_URL_FILTER_RULE", ""), "faxianArticle");
        }
        if (getInstance().faxianArticleRules == null) {
            return null;
        }
        for (int index = 0; index < getInstance().faxianArticleRules.size(); index++) {
            UrlFilterRule urlFilterRule = getInstance().faxianArticleRules.get(index);
            if ("regexString".equals(urlFilterRule.type) && !TextUtils.isEmpty(urlFilterRule.regexString)) {
                String matchGroup = getMatchGroup(urlFilterRule.regexString, text2);
                if (!TextUtils.isEmpty(matchGroup)) {
                    return matchGroup;
                }
            }
        }
        return null;
    }

    public static String getFaxianAuthorId(String text2) {
        if (getInstance().faxianAuthorRules == null) {
            parseRule(CommonBase.getJdSharedPreferences().getString("WEB_URL_FILTER_RULE", ""), "faxianAuthor");
        }
        if (getInstance().faxianAuthorRules == null) {
            return "";
        }
        for (int index = 0; index < getInstance().faxianAuthorRules.size(); index++) {
            UrlFilterRule urlFilterRule = getInstance().faxianAuthorRules.get(index);
            if ("regexString".equals(urlFilterRule.type) && !TextUtils.isEmpty(urlFilterRule.regexString)) {
                String matchGroup = getMatchGroup(urlFilterRule.regexString, text2);
                if (!TextUtils.isEmpty(matchGroup)) {
                    return matchGroup;
                }
            }
        }
        return "";
    }

    public static WebViewHelper getInstance() {
        if (instance == null) {
            synchronized (WebViewHelper.class) {
                try {
                    if (instance == null) {
                        instance = new WebViewHelper();
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }
        return instance;
    }

    public static String getInventoryId(String text2) {
        if (getInstance().inventoryDetailRules == null) {
            parseRule(CommonBase.getJdSharedPreferences().getString("WEB_URL_FILTER_RULE", ""), "inventory");
        }
        if (getInstance().inventoryDetailRules == null) {
            return "";
        }
        for (int index = 0; index < getInstance().inventoryDetailRules.size(); index++) {
            UrlFilterRule urlFilterRule = getInstance().inventoryDetailRules.get(index);
            if ("regexString".equals(urlFilterRule.type) && !TextUtils.isEmpty(urlFilterRule.regexString)) {
                String matchGroup = getMatchGroup(urlFilterRule.regexString, text2);
                if (!TextUtils.isEmpty(matchGroup)) {
                    return matchGroup;
                }
            }
        }
        return "";
    }

    public static String getJdBusinessUserAgent() {
        String userAgent = BaseInfo.getUserAgent();
        if (userAgent != null && userAgent.startsWith("jdapp;")) {
            userAgent = getOrgUserAgent(userAgent);
        }
        if (userAgent == null) {
            userAgent = "";
        }
        return ((Object) getJdUaInfo2()) + userAgent;
    }

    public static StringBuffer getJdUa(boolean flag) {
        return !flag ? getJdUaInfo2() : getJdUaInfoEncryptUuidWithoutMta();
    }

    public static StringBuffer getJdUaInfo2() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("jdapp;android;");
        stringBuffer.append(BaseInfo.getAppVersionName());
        stringBuffer.append(";;;");
        stringBuffer.append("M/5.0;");
        if (BaseInfo.getAppVersionCode() == 0) {
            stringBuffer.append("appBuild/");
        } else {
            stringBuffer.append("appBuild/" + BaseInfo.getAppVersionCode());
        }
        stringBuffer.append(";");
        stringBuffer.append("ef/1;ep/");
        stringBuffer.append(getEP());
        stringBuffer.append(";");
        return stringBuffer;
    }

    @Deprecated
    public static StringBuffer getJdUaInfoEncryptUuid() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("jdapp;android;");
        stringBuffer.append(BaseInfo.getAppVersionName());
        stringBuffer.append(";");
        stringBuffer.append(BaseInfo.getAndroidVersion());
        stringBuffer.append(";");
        JDUUIDEncHelper.EncryptResult encryptResultEncrypt = JDUUIDEncHelper.encrypt(StatisticsReportUtil.readDeviceUUID());
        String text2 = "-";
        if (encryptResultEncrypt != null) {
            text2 = encryptResultEncrypt.f37909eu + "-" + encryptResultEncrypt.f37910fv;
        }
        stringBuffer.append(text2);
        stringBuffer.append(";");
        stringBuffer.append("network/" + NetUtils.getNetworkType());
        stringBuffer.append(";");
        stringBuffer.append("model/");
        stringBuffer.append(BaseInfo.getDeviceModel());
        stringBuffer.append(";");
        stringBuffer.append("addressid/");
        if (WebUtils.getAddressGlobalWithBaseSceneId() != null) {
            stringBuffer.append(WebUtils.getAddressGlobalWithBaseSceneId().getId());
        }
        stringBuffer.append(";");
        stringBuffer.append("aid/" + BaseInfo.getAndroidId());
        stringBuffer.append(";");
        stringBuffer.append("oaid/" + BaseInfo.getOAID());
        stringBuffer.append(";");
        stringBuffer.append("osVer/" + BaseInfo.getAndroidSDKVersion());
        stringBuffer.append(";");
        if (BaseInfo.getAppVersionCode() == 0) {
            stringBuffer.append("appBuild/");
        } else {
            stringBuffer.append("appBuild/" + BaseInfo.getAppVersionCode());
        }
        stringBuffer.append(";");
        stringBuffer.append(JDMtaUtils.getSessionInfo());
        stringBuffer.append("partner/" + Configuration.getProperty("partner"));
        stringBuffer.append(";");
        stringBuffer.append("apprpd/" + JDMtaUtils.oldClassName);
        stringBuffer.append(";");
        stringBuffer.append("eufv/1;");
        return stringBuffer;
    }

    @Deprecated
    public static StringBuffer getJdUaInfoEncryptUuidWithoutMta() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("jdapp;android;");
        stringBuffer.append(BaseInfo.getAppVersionName());
        stringBuffer.append(";");
        stringBuffer.append(BaseInfo.getAndroidVersion());
        stringBuffer.append(";");
        JDUUIDEncHelper.EncryptResult encryptResultEncrypt = JDUUIDEncHelper.encrypt(StatisticsReportUtil.readDeviceUUID());
        String text2 = "-";
        if (encryptResultEncrypt != null) {
            text2 = encryptResultEncrypt.f37909eu + "-" + encryptResultEncrypt.f37910fv;
        }
        stringBuffer.append(text2);
        stringBuffer.append(";");
        stringBuffer.append("M/5.0;");
        stringBuffer.append("model/");
        stringBuffer.append(BaseInfo.getDeviceModel());
        stringBuffer.append(";");
        stringBuffer.append("addressid/");
        if (WebUtils.getAddressGlobalWithBaseSceneId() != null) {
            stringBuffer.append(WebUtils.getAddressGlobalWithBaseSceneId().getId());
        }
        stringBuffer.append(";");
        stringBuffer.append("aid/" + BaseInfo.getAndroidId());
        stringBuffer.append(";");
        stringBuffer.append("oaid/" + BaseInfo.getOAID());
        stringBuffer.append(";");
        stringBuffer.append("osVer/" + Build.VERSION.SDK_INT);
        stringBuffer.append(";");
        if (BaseInfo.getAppVersionCode() == 0) {
            stringBuffer.append("appBuild/");
        } else {
            stringBuffer.append("appBuild/" + BaseInfo.getAppVersionCode());
        }
        stringBuffer.append(";");
        stringBuffer.append("partner/" + Configuration.getProperty("partner"));
        stringBuffer.append(";");
        stringBuffer.append("eufv/1;");
        return stringBuffer;
    }

    @Deprecated
    public static StringBuffer getJdUaInfoWithoutMta() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("jdapp;android;");
        stringBuffer.append(BaseInfo.getAppVersionName());
        stringBuffer.append(";");
        stringBuffer.append(BaseInfo.getAndroidVersion());
        stringBuffer.append(";");
        stringBuffer.append(StatisticsReportUtil.readDeviceUUID());
        stringBuffer.append(";");
        stringBuffer.append("network/" + NetUtils.getNetworkType());
        stringBuffer.append(";");
        stringBuffer.append("model/");
        stringBuffer.append(BaseInfo.getDeviceModel());
        stringBuffer.append(";");
        stringBuffer.append("addressid/");
        if (WebUtils.getAddressGlobalWithBaseSceneId() != null) {
            stringBuffer.append(WebUtils.getAddressGlobalWithBaseSceneId().getId());
        }
        stringBuffer.append(";");
        stringBuffer.append("aid/" + BaseInfo.getAndroidId());
        stringBuffer.append(";");
        stringBuffer.append("oaid/" + BaseInfo.getOAID());
        stringBuffer.append(";");
        stringBuffer.append("osVer/" + BaseInfo.getAndroidSDKVersion());
        stringBuffer.append(";");
        if (BaseInfo.getAppVersionCode() == 0) {
            stringBuffer.append("appBuild/");
        } else {
            stringBuffer.append("appBuild/" + BaseInfo.getAppVersionCode());
        }
        stringBuffer.append(";");
        stringBuffer.append("partner/" + Configuration.getProperty("partner"));
        stringBuffer.append(";");
        return stringBuffer;
    }

    public static String getJdUaRealTime(String text2) {
        String defaultUserAgent;
        if (ConfigUtil.getBoolean("ua-preload", true)) {
            String basicUserAgent = getBasicUserAgent();
            if (JDPrivacyHelper.isAcceptPrivacy(JdSdk.getInstance().getApplication()) && needChromeUA(text2)) {
                defaultUserAgent = (canUseDongWebView(text2) && zc0.m.field74711.booleanValue()) ? WebSettings.getDefaultUserAgent(JdSdk.getInstance().getApplicationContext()) : android.webkit.WebSettings.getDefaultUserAgent(JdSdk.getInstance().getApplicationContext());
            } else {
                defaultUserAgent = "";
            }
            return basicUserAgent + defaultUserAgent;
        }
        String setting = HybridSDK.getSetting("userAgent");
        int uIMode = WebUtils.canUseDarkMode(text2) ? DeepDarkChangeManager.getInstance().getUIMode() : 0;
        if (TextUtils.isEmpty(setting)) {
            return setting;
        }
        String text22 = ";jdSupportDarkMode/" + uIMode + ";";
        if (Pattern.compile(";jdSupportDarkMode/(.*);").matcher(setting).find()) {
            return setting.replaceFirst(";jdSupportDarkMode/(.*);", text22);
        }
        StringBuffer stringBuffer = new StringBuffer(setting);
        stringBuffer.append(text22);
        return stringBuffer.toString();
    }

    public static String getLanguageValue(String text2, String text22) {
        Matcher matcher = Pattern.compile(text22).matcher(text2);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    public static String getLivePlayerRoomInfo(String text2) {
        if (getInstance().livePlayerRoomRules == null) {
            parseRule(CommonBase.getJdSharedPreferences().getString("WEB_URL_FILTER_RULE", ""), "liveplayerroom");
        }
        if (getInstance().livePlayerRoomRules == null) {
            return null;
        }
        for (int index = 0; index < getInstance().livePlayerRoomRules.size(); index++) {
            UrlFilterRule urlFilterRule = getInstance().livePlayerRoomRules.get(index);
            if ("regexString".equals(urlFilterRule.type) && !TextUtils.isEmpty(urlFilterRule.regexString)) {
                String matchGroup = getMatchGroup(urlFilterRule.regexString, text2);
                if (!TextUtils.isEmpty(matchGroup)) {
                    return matchGroup;
                }
            }
        }
        return null;
    }

    private static String getMatchGroup(String text2, String text22) {
        try {
            Matcher matcher = Pattern.compile(text2).matcher(text22);
            return matcher.find() ? matcher.group(1) : "";
        } catch (Exception error11) {
            error11.printStackTrace();
            return "";
        }
    }

    public static int getMtaStartPosition(String text2, int index, String text22) {
        int index12 = 0;
        int iIndexOf = 0;
        String strSubstring = text2;
        while (strSubstring.indexOf(text22) != -1) {
            index12++;
            iIndexOf += strSubstring.indexOf(text22) + 1;
            strSubstring = strSubstring.substring(text2.indexOf(";") + 1);
            if (index12 == index) {
                break;
            }
        }
        return iIndexOf;
    }

    public static boolean getMultiLanguageSwitch(String text2, String text22) {
        return "1".equals(ConfigUtil.getJsonValue("wvExtraUAEnable", text2, text22));
    }

    public static String getOrgUserAgent(String text2) {
        int iIndexOf;
        return (TextUtils.isEmpty(text2) || (iIndexOf = text2.trim().indexOf("Mozilla/")) <= 0) ? text2 : text2.trim().substring(iIndexOf);
    }

    public static String getPinGouId(String text2) {
        if (getInstance().pingouUrlRule == null) {
            parseRule(CommonBase.getJdSharedPreferences().getString("WEB_URL_FILTER_RULE", ""), "sku");
        }
        if (getInstance().pingouUrlRule == null) {
            return "";
        }
        for (int index = 0; index < getInstance().pingouUrlRule.size(); index++) {
            UrlFilterRule urlFilterRule = getInstance().pingouUrlRule.get(index);
            if ("regexString".equals(urlFilterRule.type) && !TextUtils.isEmpty(urlFilterRule.regexString)) {
                String matchGroup = getMatchGroup(urlFilterRule.regexString, text2);
                if (!TextUtils.isEmpty(matchGroup)) {
                    return matchGroup;
                }
            }
        }
        return "";
    }

    public static String getSearchResultInfo(String text2) {
        if (getInstance().productListRules == null) {
            parseRule(CommonBase.getJdSharedPreferences().getString("WEB_URL_FILTER_RULE", ""), "searchresult");
        }
        if (getInstance().productListRules == null) {
            return null;
        }
        for (int index = 0; index < getInstance().productListRules.size(); index++) {
            UrlFilterRule urlFilterRule = getInstance().productListRules.get(index);
            if ("regexString".equals(urlFilterRule.type) && !TextUtils.isEmpty(urlFilterRule.regexString)) {
                String matchGroup = getMatchGroup(urlFilterRule.regexString, text2);
                if (!TextUtils.isEmpty(matchGroup)) {
                    return matchGroup;
                }
            }
        }
        return null;
    }

    public static String getSessionInfoWithRegex(String text2, String text22) {
        if (!text2.isEmpty() && !text22.isEmpty()) {
            Matcher matcher = Pattern.compile(";" + text22 + "/(.*?);").matcher(text2);
            if (matcher.find() && matcher.group(1) != null) {
                return matcher.group(1);
            }
        }
        return "";
    }

    public static String getShopId(String text2) {
        if (getInstance().jshopRules == null) {
            parseRule(CommonBase.getJdSharedPreferences().getString("WEB_URL_FILTER_RULE", ""), ThemeTitleConstant.TITLE_SHOP_DRAWABLE_ID);
        }
        if (getInstance().jshopRules == null) {
            return "";
        }
        for (int index = 0; index < getInstance().jshopRules.size(); index++) {
            UrlFilterRule urlFilterRule = getInstance().jshopRules.get(index);
            if ("regexString".equals(urlFilterRule.type) && !TextUtils.isEmpty(urlFilterRule.regexString)) {
                String matchGroup = getMatchGroup(urlFilterRule.regexString, text2);
                if (!TextUtils.isEmpty(matchGroup)) {
                    return matchGroup;
                }
            }
        }
        return "";
    }

    public static String getSkuId(String text2) {
        if (getInstance().productDetailRules == null) {
            parseRule(CommonBase.getJdSharedPreferences().getString("WEB_URL_FILTER_RULE", ""), "sku");
        }
        if (getInstance().productDetailRules == null) {
            return "";
        }
        for (int index = 0; index < getInstance().productDetailRules.size(); index++) {
            UrlFilterRule urlFilterRule = getInstance().productDetailRules.get(index);
            if ("regexString".equals(urlFilterRule.type) && !TextUtils.isEmpty(urlFilterRule.regexString)) {
                String matchGroup = getMatchGroup(urlFilterRule.regexString, text2);
                if (!TextUtils.isEmpty(matchGroup)) {
                    return matchGroup;
                }
            }
        }
        return "";
    }

    public static void getUrlFilterRule() {
        if (!fetchedRule.compareAndSet(false, true)) {
            if (OKLog.D) {
                OKLog.d("WebViewHelper", "JShopUrlAdapter rule fetched before, skip this time.");
            }
        } else {
            String string = ConfigUtil.getString("jshopAdapter", JSHOP_URL_ADAPTER_DEFAULT);
            if (TextUtils.isEmpty(string)) {
                return;
            }
            CommonBase.getJdSharedPreferences().edit().putString("WEB_URL_FILTER_RULE", string).commit();
            parseRule(string, "jshopUrlAdapter");
        }
    }

    public static String getVideoBuyInfo(String text2) {
        if (getInstance().videoBuyRules == null) {
            parseRule(CommonBase.getJdSharedPreferences().getString("WEB_URL_FILTER_RULE", ""), "videobuy");
        }
        if (getInstance().videoBuyRules == null) {
            return null;
        }
        for (int index = 0; index < getInstance().videoBuyRules.size(); index++) {
            UrlFilterRule urlFilterRule = getInstance().videoBuyRules.get(index);
            if ("regexString".equals(urlFilterRule.type) && !TextUtils.isEmpty(urlFilterRule.regexString)) {
                String matchGroup = getMatchGroup(urlFilterRule.regexString, text2);
                if (!TextUtils.isEmpty(matchGroup)) {
                    return matchGroup;
                }
            }
        }
        return null;
    }

    @Deprecated
    public static Map<String, String> getWebViewJankInfo() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("preGentokenType", String.valueOf(JDWebCookieHelper.preGentokenType));
        linkedHashMap.put("x5SdkInited", X5InitUtil.isInitFinished() ? "1" : "0");
        linkedHashMap.put("dongCoreVer", String.valueOf(DongManager.getWebCoreVersion()));
        return linkedHashMap;
    }

    @Deprecated
    public static void initUA(WebView webView) {
        initUA(webView, false);
    }

    @Deprecated
    public static void initUserAgent(WebView webView) {
    }

    public static boolean isBuyVideoProtrait(String text2) {
        if (getInstance().videoBuyPortraitRules == null) {
            parseRule(CommonBase.getJdSharedPreferences().getString("WEB_URL_FILTER_RULE", ""), "videobuyportrait");
        }
        if (getInstance().videoBuyPortraitRules == null) {
            return false;
        }
        for (UrlFilterRule urlFilterRule : getInstance().videoBuyPortraitRules) {
            if ("regexString".equals(urlFilterRule.type) && !TextUtils.isEmpty(urlFilterRule.regexString) && isUrlMtach(urlFilterRule.regexString, text2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isCpsUnionMatch(String text2) {
        if (getInstance().cpsUnionRules == null) {
            parseRule(CommonBase.getJdSharedPreferences().getString("WEB_URL_FILTER_RULE", ""), "cpsUnion");
        }
        if (getInstance().cpsUnionRules == null) {
            return false;
        }
        for (int index = 0; index < getInstance().cpsUnionRules.size(); index++) {
            UrlFilterRule urlFilterRule = getInstance().cpsUnionRules.get(index);
            if ("regexString".equals(urlFilterRule.type) && !TextUtils.isEmpty(urlFilterRule.regexString) && isUrlMtach(urlFilterRule.regexString, text2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isEnjoyBuyMatch(String text2) {
        if (getInstance().enjoyBuyRules == null) {
            parseRule(CommonBase.getJdSharedPreferences().getString("WEB_URL_FILTER_RULE", ""), "enjoyBuy");
        }
        if (getInstance().enjoyBuyRules == null) {
            return false;
        }
        for (UrlFilterRule urlFilterRule : getInstance().enjoyBuyRules) {
            if ("regexString".equals(urlFilterRule.type) && !TextUtils.isEmpty(urlFilterRule.regexString) && isUrlMtach(urlFilterRule.regexString, text2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isJDCouponMatch(String text2) {
        if (getInstance().jdCouponRules == null) {
            parseRule(CommonBase.getJdSharedPreferences().getString("WEB_URL_FILTER_RULE", ""), "jdCoupon");
        }
        if (getInstance().jdCouponRules == null) {
            return false;
        }
        for (int index = 0; index < getInstance().jdCouponRules.size(); index++) {
            UrlFilterRule urlFilterRule = getInstance().jdCouponRules.get(index);
            if ("regexString".equals(urlFilterRule.type) && !TextUtils.isEmpty(urlFilterRule.regexString) && isUrlMtach(urlFilterRule.regexString, text2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isJdPayMatch(Activity activity, String text2) {
        try {
            return isJdPayMatch(activity, text2, "4");
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean isMiniProgUrl(String text2) {
        if (getInstance().miniProgUrlRule == null) {
            parseRule(CommonBase.getJdSharedPreferences().getString("WEB_URL_FILTER_RULE", ""), "toJdMiniProg");
        }
        if (getInstance().miniProgUrlRule == null) {
            return false;
        }
        for (UrlFilterRule urlFilterRule : getInstance().miniProgUrlRule) {
            if ("regexString".equals(urlFilterRule.type) && !TextUtils.isEmpty(urlFilterRule.regexString) && isUrlMtach(urlFilterRule.regexString, text2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isMyCartMatch(String text2) {
        if (getInstance().myCartRules == null) {
            parseRule(CommonBase.getJdSharedPreferences().getString("WEB_URL_FILTER_RULE", ""), "mycart");
        }
        if (getInstance().myCartRules == null) {
            return false;
        }
        for (int index = 0; index < getInstance().myCartRules.size(); index++) {
            UrlFilterRule urlFilterRule = getInstance().myCartRules.get(index);
            if ("regexString".equals(urlFilterRule.type) && !TextUtils.isEmpty(urlFilterRule.regexString) && isUrlMtach(urlFilterRule.regexString, text2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isMyJDMatch(String text2) {
        if (getInstance().myJDRules == null) {
            parseRule(CommonBase.getJdSharedPreferences().getString("WEB_URL_FILTER_RULE", ""), DeepLinkCommuneHelper.MYJD);
        }
        if (getInstance().myJDRules == null) {
            return false;
        }
        for (int index = 0; index < getInstance().myJDRules.size(); index++) {
            UrlFilterRule urlFilterRule = getInstance().myJDRules.get(index);
            if ("regexString".equals(urlFilterRule.type) && !TextUtils.isEmpty(urlFilterRule.regexString) && isUrlMtach(urlFilterRule.regexString, text2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isNumber(String text2) {
        return Pattern.compile("[0-9]{1,}").matcher(text2).matches();
    }

    public static boolean isOpenHomeUrl(String text2) {
        if (getInstance().openHomeRule == null) {
            parseRule(CommonBase.getJdSharedPreferences().getString("WEB_URL_FILTER_RULE", ""), "toHomePage");
        }
        if (getInstance().openHomeRule == null) {
            return false;
        }
        for (UrlFilterRule urlFilterRule : getInstance().openHomeRule) {
            if ("regexString".equals(urlFilterRule.type) && !TextUtils.isEmpty(urlFilterRule.regexString) && isUrlMtach(urlFilterRule.regexString, text2)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isUrlMtach(String text2, String text22) {
        try {
            return Pattern.compile(text2).matcher(text22).find();
        } catch (Exception error11) {
            error11.printStackTrace();
            return false;
        }
    }

    public static boolean isXTime() {
        return false;
    }

    public static void jumpScheme(String text2, JDWebView jDWebView) {
        CommonMFragment commonMFragment;
        try {
            Uri uri = Uri.parse(text2);
            String scheme = uri.getScheme();
            BaseActivity baseActivity = (BaseActivity) jDWebView.getContext();
            if (!JumpUtil.isJdScheme(scheme)) {
                if (uri.toString().startsWith(JDTopPopupWindowHelper.CUSTOM_ROUTER_TYPE)) {
                    JDRouter.build(baseActivity, uri.toString()).open();
                    return;
                }
                Intent intent = new Intent("android.intent.action.VIEW", uri);
                intent.addCategory("android.intent.category.BROWSABLE");
                if (baseActivity == null) {
                    return;
                }
                baseActivity.startActivityForResult(intent, -1);
                return;
            }
            Intent intent2 = new Intent();
            intent2.setData(uri);
            String urlHistory = jDWebView.getUrlHistory(-2);
            if (TextUtils.isEmpty(urlHistory) && (commonMFragment = WebUtils.getCommonMFragment(baseActivity)) != null) {
                Bundle bundle = commonMFragment.getWebEntity().mBundle;
                urlHistory = bundle != null ? bundle.getString(MBaseKeyNames.KEY_REFERER) : null;
            }
            if (!TextUtils.isEmpty(urlHistory)) {
                intent2.putExtra(MBaseKeyNames.KEY_REFERER, urlHistory);
            }
            OpenAppJumpController.dispatchJumpRequest(baseActivity, intent2);
        } catch (Throwable unused) {
        }
    }

    private static boolean needChromeUA(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return false;
        }
        if ("1".equals(URLUtils.getQueryParameter(text2, MKeyNames.KEY_HTML_PRELOAD_TRIGGER))) {
            return "1".equals(URLUtils.getQueryParameter(text2, MKeyNames.KEY_NEED_CHROME_UA));
        }
        String string = ConfigUtil.getString("needChromeUA", "");
        if (TextUtils.isEmpty(string)) {
            return false;
        }
        return WebUtils.hostListWithKeyWord(text2, string);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0058  */
    public static boolean onBackControl(IWebUiBinder iWebUiBinder, int index) {
        int index12;
        String text2;
        if (iWebUiBinder == null) {
            return false;
        }
        JDWebView jdWebView = iWebUiBinder.getJdWebView();
        if (jdWebView == null) {
            WebEntity webEntity = iWebUiBinder.getWebEntity();
            JsBridgeEntity jsBridgeEntity = webEntity != null ? webEntity.jsBridgeEntity : null;
            if (jsBridgeEntity != null) {
                index12 = jsBridgeEntity.canControlBackByWeb;
            } else {
                index12 = 0;
            }
            if (index12 != 0) {
            }
            return false;
        }
        Bundle webViewInfoBundle = jdWebView.getWebViewInfoBundle();
        if (ConfigUtil.getBoolean("backIntercept", true) && webViewInfoBundle != null) {
            String string = webViewInfoBundle.getString("interceptType", "");
            if (!TextUtils.isEmpty(string)) {
                if (!string.contains(String.valueOf(index))) {
                    return false;
                }
                text2 = "javascript:jdWebviewClickBackCallBack && jdWebviewClickBackCallBack(" + index + ");";
            }
        }
        if (webViewInfoBundle != null) {
            index12 = webViewInfoBundle.getInt("controlbacktype");
        } else {
            index12 = 0;
        }
        if (index12 != 0 || (!(index == 1 || (index == 2 && index12 == 2)) || jdWebView == null)) {
            return false;
        }
        text2 = "javascript:jdWebviewClickBackCallBack && jdWebviewClickBackCallBack();";
        jdWebView.injectJs(text2);
        jdWebView.onWebIntercepted();
        return true;
    }

    public static boolean onKeyBackControl(IWebUiBinder iWebUiBinder) {
        return onBackControl(iWebUiBinder, 2);
    }

    public static boolean onTitleNaviBackControl(IWebUiBinder iWebUiBinder) {
        return onBackControl(iWebUiBinder, 1);
    }

    /* JADX WARN: Code duplicated, block: B:83:0x0160  */
    private static void parseRule(String text2, String text22) {
        try {
            boolean ruleDowngradeToggle = parseRuleDowngradeToggle();
            if (StringUtil.isEmpty(text2) && ruleDowngradeToggle) {
                text2 = ConfigUtil.getString("jshopAdapter", JSHOP_URL_ADAPTER_DEFAULT);
                CommonBase.getJdSharedPreferences().edit().putString("WEB_URL_FILTER_RULE", text2).commit();
            }
            JDJSONArray array = JDJSON.parseArray(text2);
            if (array == null) {
                if (OKLog.D) {
                    OKLog.e("WebViewHelper", "parseRule rule=null: " + text2);
                }
                ExceptionReporter.reportWebViewCommonError("webViewParseRuleError", "", "rule: " + text2 + "     source: " + text22, "WebViewHelper parseRule  null==resultJson");
                return;
            }
            for (int index = 0; index < array.size(); index++) {
                JDJSONObject json2 = array.getJSONObject(index);
                switch (json2.optString("name")) {
                    case "toMall":
                        getInstance().jshopRules = parseUrlFilterRule(json2.optJSONArray("rules"));
                        break;
                    case "toWareDetail":
                        getInstance().productDetailRules = parseUrlFilterRule(json2.optJSONArray("rules"));
                        break;
                    case "toSkyTower":
                        getInstance().bableRules = parseUrlFilterRule(json2.optJSONArray("rules"));
                        break;
                    case "toHdxZtList":
                        getInstance().singleTopicDetailRules = parseUrlFilterRule(json2.optJSONArray("rules"));
                        break;
                    case "toHdxSpDetail":
                        getInstance().singleProductDetailRules = parseUrlFilterRule(json2.optJSONArray("rules"));
                        break;
                    case "toFaxianAuthor":
                        getInstance().faxianAuthorRules = parseUrlFilterRule(json2.optJSONArray("rules"));
                        break;
                    case "toInventoryDetail":
                        getInstance().inventoryDetailRules = parseUrlFilterRule(json2.optJSONArray("rules"));
                        break;
                    case "toLivePlayerRoom":
                        getInstance().livePlayerRoomRules = parseUrlFilterRule(json2.optJSONArray("rules"));
                        break;
                    case "toCommentDetail":
                        getInstance().commentDetailRules = parseUrlFilterRule(json2.optJSONArray("rules"));
                        break;
                    case "toFaxianArticle":
                        getInstance().faxianArticleRules = parseUrlFilterRule(json2.optJSONArray("rules"));
                        break;
                    case "toVideoBuy":
                        getInstance().videoBuyRules = parseUrlFilterRule(json2.optJSONArray("rules"));
                        break;
                    case "toVideoBuyPortrait":
                        getInstance().videoBuyPortraitRules = parseUrlFilterRule(json2.optJSONArray("rules"));
                        break;
                    case "toMyJD":
                        getInstance().myJDRules = parseUrlFilterRule(json2.optJSONArray("rules"));
                        break;
                    case "toCart":
                        getInstance().myCartRules = parseUrlFilterRule(json2.optJSONArray("rules"));
                        break;
                    case "toProductList":
                        getInstance().productListRules = parseUrlFilterRule(json2.optJSONArray("rules"));
                        break;
                    case "toCpsUnion":
                        getInstance().cpsUnionRules = parseUrlFilterRule(json2.optJSONArray("rules"));
                        break;
                    case "toCashier":
                        getInstance().jdPayRules = parseUrlFilterRule(json2.optJSONArray("rules"));
                        break;
                    case "toCouponCenter":
                        getInstance().jdCouponRules = parseUrlFilterRule(json2.optJSONArray("rules"));
                        break;
                    case "toBean":
                        getInstance().enjoyBuyRules = parseUrlFilterRule(json2.optJSONArray("rules"));
                        break;
                    case "toHomePage":
                        getInstance().openHomeRule = parseUrlFilterRule(json2.optJSONArray("rules"));
                        break;
                    case "toPinGou":
                        getInstance().pingouUrlRule = parseUrlFilterRule(json2.optJSONArray("rules"));
                        break;
                    case "toJdMiniProg":
                        getInstance().miniProgUrlRule = parseUrlFilterRule(json2.optJSONArray("rules"));
                        break;
                }
            }
        } catch (Exception error11) {
            error11.printStackTrace();
            ExceptionReporter.reportWebViewCommonError("webViewParseRuleError", "", "rule: " + text2 + "     source: " + text22, error11.toString());
        }
    }

    private static boolean parseRuleDowngradeToggle() {
        return ConfigUtil.getBoolean("parseRuleDowngradeToggle", true);
    }

    private static ArrayList<UrlFilterRule> parseUrlFilterRule(JDJSONArray jDJSONArray) {
        if (jDJSONArray == null || jDJSONArray.size() == 0) {
            return new ArrayList<>();
        }
        ArrayList<UrlFilterRule> arrayList = new ArrayList<>();
        for (int index = 0; index < jDJSONArray.size(); index++) {
            try {
                JDJSONObject json2 = jDJSONArray.getJSONObject(index);
                UrlFilterRule urlFilterRule = new UrlFilterRule();
                String strOptString = json2.optString("type");
                urlFilterRule.type = strOptString;
                if ("startsWith".equals(strOptString)) {
                    urlFilterRule.startsWith = json2.optString("startsWith");
                    urlFilterRule.wareIdKey = json2.optString("wareIdKey");
                } else if ("startsWithAndContain".equals(urlFilterRule.type)) {
                    urlFilterRule.startsWith = json2.optString("startsWith");
                    urlFilterRule.wareIdKey = json2.optString("wareIdKey");
                    JDJSONArray jDJSONArrayOptJSONArray = json2.optJSONArray("contain");
                    for (int index12 = 0; index12 < jDJSONArrayOptJSONArray.size(); index12++) {
                        urlFilterRule.contain.add(jDJSONArrayOptJSONArray.optString(index12));
                    }
                } else if ("regexString".equals(urlFilterRule.type)) {
                    urlFilterRule.regexString = json2.optString("regexString");
                }
                arrayList.add(urlFilterRule);
            } catch (Exception error11) {
                error11.printStackTrace();
            }
        }
        return arrayList;
    }

    public static void reportCookie() {
        if (ConfigUtil.getBoolean("reportCookieDisable", true)) {
            try {
                if (PerformanceReporter.getIsNeedReport(JdSdk.getInstance().getApplication(), "24", "1056")) {
                    HashMap map = new HashMap();
                    String cookie = CookieManager.getInstance().getCookie(JDUnionWebviewDelegate.COOKIE_URL);
                    if (TextUtils.isEmpty(cookie)) {
                        return;
                    }
                    map.put("cookie", cookie);
                    map.put("size", String.valueOf(cookie.length()));
                    BizMonitorParam bizMonitorParam = new BizMonitorParam();
                    bizMonitorParam.bizId = "1056";
                    bizMonitorParam.eventName = "hybrid_cookie";
                    JDReportInterface.reportCustomData(JdSdk.getInstance().getApplication(), bizMonitorParam, map);
                }
            } catch (Exception unused) {
            }
        }
    }

    private static String updateJdUaKV(String text2, String text22, String text3) {
        if (text2 == null) {
            return text2;
        }
        return text2.replaceFirst(";" + text22 + "/(.*?);", ";" + text22 + "/" + text3 + ";");
    }

    private static String updateMtaKV(String text2, String text22, String text3) {
        return text2.replaceFirst(";" + text22 + "/(.*?);", ";" + text22 + "/" + text3 + ";");
    }

    @Deprecated
    public static void updateMtaSeq(WebView webView) {
    }

    @Deprecated
    public static void updateSeqInUA(WebView webView) {
        String sessionInfoWithRegex;
        String sessionInfoWithRegex2;
        String userAgentString;
        String sessionInfo = JDMtaUtils.getSessionInfo();
        String sessionInfoWithRegex3 = "";
        try {
            sessionInfoWithRegex = getSessionInfoWithRegex(sessionInfo, "pv");
            try {
                sessionInfoWithRegex2 = getSessionInfoWithRegex(sessionInfo, "psq");
                try {
                    sessionInfoWithRegex3 = getSessionInfoWithRegex(sessionInfo, "jdv");
                } catch (Exception error11) {
                    error = error11;
                    error.printStackTrace();
                }
            } catch (Exception error12) {
                error = error12;
                sessionInfoWithRegex2 = "";
            }
        } catch (Exception error13) {
            error = error13;
            sessionInfoWithRegex = "";
            sessionInfoWithRegex2 = sessionInfoWithRegex;
        }
        if (webView == null) {
            return;
        }
        android.webkit.WebSettings settings = webView.getSettings();
        try {
            userAgentString = URLDecoder.decode(settings.getUserAgentString(), "utf-8");
        } catch (Exception unused) {
            userAgentString = settings.getUserAgentString();
        }
        int mtaStartPosition = getMtaStartPosition(userAgentString, 6, ";");
        settings.setUserAgentString(userAgentString.substring(0, mtaStartPosition) + updateMtaKV(updateMtaKV(updateMtaKV(userAgentString.substring(mtaStartPosition), "pv", sessionInfoWithRegex), "psq", sessionInfoWithRegex2), "jdv", sessionInfoWithRegex3));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x006d  */
    public static void updateUserAgent(Context context, IWebView iWebView) {
        int index;
        XLog.getDByString2("MContainer", "[JDHybrid]收到语言切换通知");
        if (context == null || iWebView == null) {
            return;
        }
        try {
            String userAgent = iWebView.getUserAgent();
            if (MultiLanguageManager.getInstance().enableMultiLanguage() && getMultiLanguageSwitch("language", "0")) {
                String languageValue = getLanguageValue(userAgent, ";lang/(.*?);");
                String alias = MultiLanguageManager.getInstance().getCurrentLanguage().getAlias();
                if (Objects.equals(languageValue, alias)) {
                    index = 0;
                } else {
                    userAgent = userAgent.replace("lang/" + languageValue, "lang/" + alias);
                    index = 1;
                }
            } else {
                index = 0;
            }
            if (MultiLanguageManager.getInstance().enableMultiSite() && getMultiLanguageSwitch("site", "0")) {
                String languageValue2 = getLanguageValue(userAgent, ";site/(.*?);");
                String currentSite = MultiLanguageManager.getInstance().getCurrentSite();
                if (!Objects.equals(languageValue2, currentSite)) {
                    userAgent = userAgent.replace("site/" + languageValue2, "site/" + currentSite);
                    index++;
                }
            }
            if (getMultiLanguageSwitch(TNConstants.MODE_VIEW_ELDER, "0")) {
                String languageValue3 = getLanguageValue(userAgent, ";elder/(.*?);");
                String currentMode = JDBModeUtils.getCurrentMode();
                if (!Objects.equals(languageValue3, currentMode)) {
                    userAgent = userAgent.replace("elder/" + languageValue3, "elder/" + currentMode);
                    index++;
                }
            }
            if (getMultiLanguageSwitch("ccy", "0")) {
                String languageValue4 = getLanguageValue(userAgent, ";ccy/(.*?);");
                String currentCurrency = MultiLanguageManager.getInstance().getCurrentCurrency();
                if (!Objects.equals(languageValue4, currentCurrency)) {
                    userAgent = userAgent.replace("ccy/" + languageValue4, "ccy/" + currentCurrency);
                    index++;
                }
            }
            if (getMultiLanguageSwitch("tz", "0")) {
                String languageValue5 = getLanguageValue(userAgent, ";tz/(.*?);");
                String currentTimeZone = MultiLanguageManager.getInstance().getCurrentTimeZone();
                if (!Objects.equals(languageValue5, currentTimeZone)) {
                    userAgent = userAgent.replace("tz/" + languageValue5, "tz/" + currentTimeZone);
                    index++;
                }
            }
            if (index > 0) {
                XLog.getDByString2("MContainer", "UA发生变化，更新UA：" + userAgent);
                iWebView.setUserAgent(userAgent);
                iWebView.reload();
            }
        } catch (Exception unused) {
            HybridException.reportException956NoReserved("2", "ERR_BASIC_USER_AGENT", "", "updateUserAgent, try-catch", "");
        }
    }

    public static boolean urlFilterStartupGray() {
        if (urlFilterStartupGray == null) {
            urlFilterStartupGray = Boolean.valueOf("1".equals(ConfigUtil.getSpaceConfig(ConfigUtil.STARTUP_SPACE_NAME, ReportConstant.CommonInfo.HYBRID, "urlFilter", "")));
        }
        return urlFilterStartupGray.booleanValue();
    }

    @Deprecated
    public static void initUA(WebView webView, boolean flag) {
    }

    public static boolean isJdPayMatch(Activity activity, String text2, String text22) {
        try {
            if (!JumpUtils.checkPayHttpHost(text2)) {
                return false;
            }
            PayUtils.doPayWithWebURL(activity, text2, text22);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
