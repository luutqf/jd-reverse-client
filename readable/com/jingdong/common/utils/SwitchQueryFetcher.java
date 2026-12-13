package com.jingdong.common.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONArray;
import com.jd.framework.json.JDJSONObject;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.openlinktime.OpenLinkTimeManager;
import com.jingdong.common.permission.scene.LBSReportBuilder;
import com.jingdong.common.unification.navigationbar.db.NavigationDbConstants;
import com.jingdong.common.web.util.ConfigUtil;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.config.Configuration;
import com.jingdong.jdsdk.network.toolbox.FileGuider;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.jdsdk.utils.JDSharedPreferences;
import com.jingdong.jdsdk.utils.Md5Encrypt;
import com.jingdong.jdsdk.utils.PackageInfoUtil;
import com.jingdong.jdsdk.utils.SharedPreferencesUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/SwitchQueryFetcher.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`ABTEST_SCAN_QUERY`、`ARSAO_3D_SWITCH`、`ARSAO_618_SWITCH`、`ARSAO_GONGLUE_URL_SWITCH`、`ARSAO_HAOYOUZHULI_SWITCH`、`ARSAO_SWITCH`、`ARSAO_ZHONGJIANGJILU_SWITCH`、`BABEL_TIME_OUT`、`BABEL_WEB_DEL_PROG`、`CASH_REWARD`、`CONTROLWEBREDIRECT`、`DEBUG_ENABLE`。
 *
 * <h3>成员方法（34 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>checkAppVersion</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>diffData</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getFetcher</code></td><td>0</td></tr>
 * <tr><td>5</td><td>private</td><td><code>getJdSharedPreferences</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getRealSwitchConfigKey</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getSwitchBooleanValue</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getSwitchIntValue</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getSwitchStringValue</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>isAsyncLoadLocalData</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>isXTime</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>loadJsonFromFile</code></td><td>1</td></tr>
 * <tr><td>13</td><td>private</td><td><code>notifyFetchResult</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>onResponse</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>parseData</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>syncData</code></td><td>1</td></tr>
 * <tr><td>17</td><td>private</td><td><code>updateXTime</code></td><td>0</td></tr>
 * <tr><td>18</td><td>private</td><td><code>useNewSp</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>addFetchListener</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>fetch</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>22</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>onProgress</code></td><td>2</td></tr>
 * <tr><td>24</td><td>public</td><td><code>onStart</code></td><td>0</td></tr>
 * <tr><td>25</td><td>public</td><td><code>getFetchStatus</code></td><td>0</td></tr>
 * <tr><td>26</td><td>public</td><td><code>isSwitchDiffQuery</code></td><td>0</td></tr>
 * <tr><td>27</td><td>public</td><td><code>loadCDNData</code></td><td>1</td></tr>
 * <tr><td>28</td><td>public</td><td><code>loadCDNDataByUrl</code></td><td>1</td></tr>
 * <tr><td>29</td><td>public</td><td><code>onReady</code></td><td>1</td></tr>
 * <tr><td>30</td><td>public</td><td><code>loadLocalData</code></td><td>0</td></tr>
 * <tr><td>31</td><td>public</td><td><code>removeFetchListener</code></td><td>1</td></tr>
 * <tr><td>32</td><td>public</td><td><code>saveXTimeStamp</code></td><td>1</td></tr>
 * <tr><td>33</td><td>public</td><td><code>sortSwitch</code></td><td>3</td></tr>
 * <tr><td>34</td><td>public</td><td><code>transDataFromGateWay</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class SwitchQueryFetcher {
    public static final String ABTEST_SCAN_QUERY = "abTestScanQuery";
    public static final String ARSAO_3D_SWITCH = "ar_3d_animation";
    public static final String ARSAO_618_SWITCH = "ar_618";
    public static final String ARSAO_GONGLUE_URL_SWITCH = "ar_618_gonglue_url";
    public static final String ARSAO_HAOYOUZHULI_SWITCH = "ar_haoyouzhuli";
    public static final String ARSAO_SWITCH = "ar_sao";
    public static final String ARSAO_ZHONGJIANGJILU_SWITCH = "ar_zhongjiangjilu";
    public static final String BABEL_TIME_OUT = "ttttimeout";
    public static final String BABEL_WEB_DEL_PROG = "ttt_webDelProg";
    public static final String CASH_REWARD = "cashReward";
    public static final String CONTROLWEBREDIRECT = "controlWebRedirect";
    public static final String DEBUG_ENABLE = "debugEnable";
    public static final String HOME_SHAKE_URL = "homeShakeUrl";
    public static final String HYBRID_COMMON_RESOURCE_INTERNAL = "x_lr";
    public static final String HYBRID_CONFIG = "x_hd";
    public static final String HYBRID_DOWNLOAD_FILE = "x_hdc";
    public static final String HYBRID_REFRESH_TIME = "x_h";
    public static final String JUMPTO_SECKILL_ACTIVITY = "jumpToSeckillActivity";
    public static final String KEY_APP_VERSION = "x_app_version";
    public static final String LINK_TRACK_ENABLE = "linkTrackEnable";
    public static final String METHOD_SWITCH = "methodSwitch";
    public static final String MIAOSHA_POPUPWINDOW = "miaoshaPopupWindow";

    @Deprecated
    public static final String OENPAPP_BUILDER_ENCODE = "opBuilderEncode";
    public static final String PAYCODE_SEED_SWITCH = "paycode_seed";
    public static final String PAYCODE_SWITCH = "pay_code_hide";
    public static final String PHOTOBUY_HISTORY = "photobuy_history_enable";
    public static final String PHOTOBUY_INDEPENDENT_SCANQUERY = "photoBuyIndependentScanQuery";
    public static final String PHOTOBUY_WASTE_SORTING_TIPS = "photobuyWasteSortingTips";
    public static final String PRELOAD_ADDRESS = "preloadAddress";
    public static final String PRELOAD_BABEL = "preloadBabel";
    public static final String PRELOAD_BROWER_HISTORY = "preloadBrowerHistory";
    public static final String PRELOAD_CART = "preloadCart";
    public static final String PRELOAD_COMMUNE = "preloadCommune";
    public static final String PRELOAD_EVALUATECENTER = "preloadEvaluateCenter";
    public static final String PRELOAD_ICSSDK = "preloadIcssdk";
    public static final String PRELOAD_JDLIVELIST = "preloadJdLiveList";
    public static final String PRELOAD_JDPAYSDK = "preloadJdPaySdk";
    public static final String PRELOAD_JSHOP = "preloadJShop";
    public static final String PRELOAD_LOGIN = "preloadLogin";
    public static final String PRELOAD_MESSAGE = "preloadMessage";
    public static final String PRELOAD_MIAOSHA = "preloadMiaosha";
    public static final String PRELOAD_MIAOSHA_TAB = "preloadMiaoshaTab";
    public static final String PRELOAD_MYLIVE = "preloadMyLive";
    public static final String PRELOAD_NEW_COUPON = "preloadNewCoupon";
    public static final String PRELOAD_ORDER_CENTER = "preloadOrderCenter";
    public static final String PRELOAD_PARITY_CATEGORY = "preloadParityCategory";
    public static final String PRELOAD_PARITY_GOODS = "preloadParityGoods";
    public static final String PRELOAD_PERSONAL = "preloadPersonal";
    public static final String PRELOAD_PLUGIN = "preloadPlugin";
    public static final String PRELOAD_PRODUCT_DETAIL = "preloadProductDetail";
    public static final String PRELOAD_SCAN = "preloadScan";
    public static final String PRELOAD_SEARCH = "preloadSearch";
    public static final String PRELOAD_SECKILL_AREALIST = "preloadSeckillAreaList";
    public static final String PRELOAD_SECKILL_GENERIC_FLOOR = "preloadSeckillGenericFloor";
    public static final String PRELOAD_SETTLEMENT = "preloadSettlement";
    public static final String PRELOAD_SHANGOU = "preloadShanGou";
    public static final String PRELOAD_SHARE_ORDER = "preloadShareOrder";
    public static final String PRELOAD_WORTHBUY = "preloadWorthBuy";
    public static final String REQUEST_CACHE_TIME = "requestCacheTime";
    public static final String SAOASAO_SWITCH = "saoasao";
    public static final String SCAN_WASTE_SORTING_TIPS = "scanWasteSortingTips";
    public static final String SCAN_ZOOM = "scanZoom";
    public static final String SCREEN_SHOT_CLOSE_TOAST = "screenShotCloseToast";
    public static final String SCREEN_SHOT_SHARE = "screenShotShare";
    public static final String SECKILL_HOME = "secKillHome";
    public static final String SECKILL_HOME_NAV_BACK = "seckillHomeNavBack";
    private static final String SFG_TIMEINTERVAL = "sfg_t";
    private static final String SPKEY = "switch_query";
    private static final String SWITCH_REFRESH_TIME = "x_s";
    public static final String SWITCH_SHARE_CM_CHANNEL_ID_WHITE = "shareCmChannelIds_str";
    public static final String SWITCH_SHARE_FRIENDS_ENABLE = "sharefriends_enable";
    public static final String SWITCH_SHARE_IMG_PANEL = "shareImgPanel_enable";
    public static final String SWITCH_SHARE_JCOMM_CREATE_SWITCH = "jcomm_create_switch";
    public static final String SWITCH_SHARE_JCOMM_EXCHANGE_SWITCH = "jcomm_exchange_switch";
    public static final String SWITCH_SHARE_JCOMM_PAGE_BLACK = "jcomm_page_black";
    public static final String SWITCH_SHARE_JCOMM_PAGE_WHITE = "jcomm_page_white";
    public static final String SWITCH_SHARE_JCOMM_SPOT_CH = "jcomm_spot_ch";
    public static final String SWITCH_SHARE_JDFAMILY = "share2JDFamily";
    public static final String SWITCH_SHARE_PANEL_IMG_URL = "shareImgPanelUrl_str";
    public static final String SWITCH_SHARE_PICTORIAL_CLOSED = "pictorialExchangeClosed";
    public static final String SWITCH_SHARE_URL_LENGTH = "shareUrlLength_int";
    public static final String SWITCH_TYPE_BOOLEAN = "booleanSwitch";
    public static final String SWITCH_TYPE_ENCODE = "encodedSwitch";
    public static final String SWITCH_TYPE_INT = "intSwitch";
    public static final String SWITCH_TYPE_STRING = "stringSwitch";
    public static final String SWITCH_WEBVIEW_FORCE_SYSTEM = "x_fs";
    public static final String SWITCH_X_X5 = "x_x5";
    public static final String TAG = "SwitchQueryFetcher";
    public static final long TEN_MINUTE = 600000;
    public static final String UAENCRYPT = "ua_encrypt";
    public static final String UAENCRYPTBLACKURL = "UAEncryptBlackUrl";
    public static final String UPDATE_ADDRESS_DISABLED = "disableUpdateAddress";
    public static final String VIDEO_IPV6_SWITCH = "ipv6_video_play";
    public static final String WB_DEL_FOR_64 = "wbDeleteFor64";
    public static final String WB_SYS_NOTIFY_RESIZE = "wbSysResize";
    public static final String WB_WEB_CONTROL_BACK = "wbWebControlBack";
    public static final String WEBURLNOLBS = "WebUrlNoLbs";
    public static final String WEB_ALBUM_SWITCH = "albumSwitch";
    public static final String WEB_BLACK_LIST_LOGIC = "WebViewBlackListLogic";
    public static final String WEB_COOKIE_EXPIRE = "ceTime";
    public static final String WEB_FUNCTION_REPORT = "functionReport";
    public static final String WEB_GENTOKEN_BLACK_LIST = "gentokenBlackList";
    public static final String WEB_GENTOKEN_GRAY = "gentokenGray";
    public static final String WEB_GETCOUPON_ARGS = "getCouponArgs";
    public static final String WEB_HOST_BLACK_LIST = "hostBlackList";
    public static final String WEB_HOST_ILLEGALURL_BLCK_LIST = "IllegalUrlBlackList";
    public static final String WEB_HYBRID_DISABLE = "webHybridClose";
    public static final String WEB_MEDIA_REPORT = "mediaReport";
    public static final String WEB_PASS_GENTOKEN_LIST = "passGentokenList";
    public static final String WEB_PASS_GENTOKEN_LIST1 = "passGentokenList1";
    public static final String WEB_PASS_GENTOKEN_LIST2 = "passGentokenList2";
    public static final String WEB_PRODUCTDETAIL_GRAY = "pingouUrlFilter";
    public static final String WEB_SCHEME_BLACKLIST = "schemeBlackList";
    public static final String XTIME_STAMP = "x_timestamp";
    public static final String XVIEW2_ENABLE = "xviewFirstGray";
    private static Handler handler;
    private static volatile SwitchQueryFetcher manager;
    public Runnable delayRunnable;
    SharedPreferences.Editor edit;
    private boolean isNewAppVersion;
    private List<FetchListener> listeners;
    public String mCdnHost;
    public String mColdOrNot;
    public String mDataVersion;
    public String mDegrade;
    public String mDiffOff;
    private Map<String, String> mGateWayMap;
    public String mGateWayVersion;
    private AtomicBoolean mIsFetching;
    private long mLastFetchTime;
    private JDJSONObject mLocalJsonObject;
    public String mLocalSwitchCount;
    public String mReserved;
    private int mStatus;
    public String mSwitch;
    public String mSwitchCount;
    private JDSharedPreferences newjdSharedPreferences;
    private Runnable runnable;
    private SharedPreferences sharedPreferences;
    public static final String TAG_LOG = SwitchQueryFetcher.class.getSimpleName() + "_LOG";
    private static volatile boolean isInited = false;
    private static File sPreFile = null;
    private long XStartTime = 0;
    private long XEndTime = 0;
    private volatile HashMap<String, String> entityMap = new HashMap<>();
    private String spName = SPKEY;

    public interface FetchListener {
        void onFetchEnd(boolean flag);
    }

    private SwitchQueryFetcher() {
        SharedPreferences sharedPreferences = SharedPreferencesUtil.getSharedPreferences();
        this.sharedPreferences = sharedPreferences;
        this.edit = sharedPreferences.edit();
        this.mReserved = "";
        this.mColdOrNot = "1";
        this.mDataVersion = "0";
        this.mCdnHost = "";
        this.mDegrade = "1";
        this.mGateWayVersion = "";
        this.mSwitch = "";
        this.mDiffOff = "3";
        this.isNewAppVersion = false;
        this.mGateWayMap = new ConcurrentHashMap();
        this.mIsFetching = new AtomicBoolean(false);
        this.runnable = new Runnable() { // from class: com.jingdong.common.utils.SwitchQueryFetcher.2
            @Override // java.lang.Runnable
            public void run() {
                String[] strArrSplit;
                try {
                    if (SwitchQueryFetcher.this.mGateWayMap != null) {
                        String realSwitchConfigKey = SwitchQueryFetcher.this.getRealSwitchConfigKey();
                        if (TextUtils.isEmpty(realSwitchConfigKey)) {
                            if (SwitchQueryFetcher.handler != null) {
                                SwitchQueryFetcher.handler.removeCallbacks(SwitchQueryFetcher.this.runnable);
                                return;
                            }
                            return;
                        }
                        String text2 = (String) SwitchQueryFetcher.this.mGateWayMap.get(realSwitchConfigKey);
                        if (TextUtils.isEmpty(text2)) {
                            if (SwitchQueryFetcher.handler != null) {
                                SwitchQueryFetcher.handler.removeCallbacks(SwitchQueryFetcher.this.runnable);
                                return;
                            }
                            return;
                        }
                        String strOptString = new JSONObject(text2).optString("switchQuery");
                        if (!TextUtils.isEmpty(strOptString) && (strArrSplit = strOptString.split("_", 4)) != null && strArrSplit.length >= 4) {
                            if (!TextUtils.isEmpty(strArrSplit[0]) && !"0".equals(strArrSplit[0])) {
                                SwitchQueryFetcher switchQueryFetcher = SwitchQueryFetcher.this;
                                switchQueryFetcher.mSwitch = strArrSplit[0];
                                switchQueryFetcher.mGateWayVersion = strArrSplit[1];
                                if (TextUtils.isEmpty(strArrSplit[2])) {
                                    return;
                                }
                                int index = Integer.parseInt(strArrSplit[2]);
                                int iNextInt = index > 0 ? new Random().nextInt(index) : 0;
                                if (!SwitchQueryFetcher.this.mIsFetching.get() && !TextUtils.isEmpty(SwitchQueryFetcher.this.mGateWayVersion) && !TextUtils.isEmpty(SwitchQueryFetcher.this.mDataVersion) && Long.parseLong(SwitchQueryFetcher.this.mGateWayVersion) > Long.parseLong(SwitchQueryFetcher.this.mDataVersion)) {
                                    SwitchQueryFetcher.handler.removeCallbacks(SwitchQueryFetcher.this.delayRunnable);
                                    SwitchQueryFetcher.handler.postDelayed(SwitchQueryFetcher.this.delayRunnable, iNextInt * 1000);
                                    return;
                                }
                                if (SwitchQueryFetcher.handler != null) {
                                    SwitchQueryFetcher.handler.removeCallbacks(SwitchQueryFetcher.this.runnable);
                                }
                            }
                        }
                    }
                } catch (Exception unused) {
                    if (SwitchQueryFetcher.handler != null) {
                        SwitchQueryFetcher.handler.removeCallbacks(SwitchQueryFetcher.this.runnable);
                    }
                }
            }
        };
        this.delayRunnable = new Runnable() { // from class: com.jingdong.common.utils.SwitchQueryFetcher.3
            @Override // java.lang.Runnable
            public void run() {
                SwitchQueryFetcher.this.fetch("2");
            }
        };
        this.mStatus = 0;
        this.listeners = Collections.synchronizedList(new LinkedList());
        if (!isAsyncLoadLocalData()) {
            loadLocalData();
        }
        checkAppVersion();
        if (handler == null) {
            HandlerThread handlerThread = new HandlerThread("gateWay_thread");
            handlerThread.start();
            handler = new Handler(handlerThread.getLooper());
        }
    }

    private void checkAppVersion() {
        String string = SharedPreferencesUtil.getSharedPreferences().getString(KEY_APP_VERSION, "");
        String versionName = PackageInfoUtil.getVersionName();
        if (!TextUtils.equals(string, versionName)) {
            this.isNewAppVersion = true;
        }
        this.edit.putString(KEY_APP_VERSION, versionName);
        this.edit.apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JDJSONObject diffData(JDJSONObject jDJSONObject) {
        SwitchEntity switchEntity;
        JDJSONArray jDJSONArray;
        SwitchEntity switchEntity2;
        SwitchEntity switchEntity3;
        ArrayList<Switch> arrayList;
        if (jDJSONObject != null && jDJSONObject.containsKey("diffOff")) {
            this.mDiffOff = jDJSONObject.optString("diffOff");
        }
        if (!isSwitchDiffQuery() || jDJSONObject == null || jDJSONObject.optJSONArray("data") == null) {
            return jDJSONObject;
        }
        JDJSONObject jDJSONObject2 = null;
        try {
            JDJSONObject jDJSONObject3 = this.mLocalJsonObject;
            if (jDJSONObject3 == null) {
                return null;
            }
            String strOptString = jDJSONObject3.optString(NavigationDbConstants.TB_COLUMN_FREQUENCY_RULE_DATAVERSION);
            String strOptString2 = jDJSONObject.optString(NavigationDbConstants.TB_COLUMN_FREQUENCY_RULE_DATAVERSION);
            if (TextUtils.equals(strOptString, strOptString2) || TextUtils.isEmpty(strOptString2)) {
                return null;
            }
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2) && Long.parseLong(strOptString2) > Long.parseLong(strOptString)) {
                this.mLocalJsonObject.put(NavigationDbConstants.TB_COLUMN_FREQUENCY_RULE_DATAVERSION, (Object) strOptString2);
            }
            if (!TextUtils.isEmpty(jDJSONObject.optString("coldOrNot"))) {
                this.mLocalJsonObject.put("coldOrNot", (Object) jDJSONObject.optString("coldOrNot"));
            }
            if (!TextUtils.isEmpty(jDJSONObject.optString("cdnHost"))) {
                this.mLocalJsonObject.put("cdnHost", (Object) jDJSONObject.optString("cdnHost"));
            }
            if (!TextUtils.isEmpty(jDJSONObject.optString(ActivityClickReportUtils.EXTRA_INFO))) {
                this.mLocalJsonObject.put(ActivityClickReportUtils.EXTRA_INFO, (Object) jDJSONObject.optString(ActivityClickReportUtils.EXTRA_INFO));
            }
            if (!TextUtils.isEmpty(jDJSONObject.optString("diffOff"))) {
                this.mLocalJsonObject.put("diffOff", (Object) jDJSONObject.optString("diffOff"));
            }
            String strOptString3 = jDJSONObject.optString("switchCount");
            this.mSwitchCount = strOptString3;
            if (!TextUtils.isEmpty(strOptString3)) {
                this.mLocalJsonObject.put("switchCount", (Object) this.mSwitchCount);
            }
            JDJSONArray jDJSONArrayOptJSONArray = this.mLocalJsonObject.optJSONArray("data");
            if (jDJSONArrayOptJSONArray == null) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            int index = 0;
            while (index < jDJSONArrayOptJSONArray.size()) {
                JDJSONObject jDJSONObjectOptJSONObject = jDJSONArrayOptJSONArray.optJSONObject(index);
                if (jDJSONObjectOptJSONObject == null || (switchEntity = (SwitchEntity) JDJSON.parseObject(jDJSONObjectOptJSONObject.toString(), SwitchEntity.class)) == null) {
                    jDJSONArray = jDJSONArrayOptJSONArray;
                } else {
                    ArrayList<Switch> arrayList3 = switchEntity.switches;
                    if (arrayList3 == null || arrayList3.size() <= 0) {
                        jDJSONArray = jDJSONArrayOptJSONArray;
                        if (TextUtils.equals(switchEntity.type, SWITCH_TYPE_ENCODE) && !TextUtils.isEmpty(switchEntity.data)) {
                            JDJSONArray jDJSONArrayOptJSONArray2 = jDJSONObject.optJSONArray("data");
                            if (jDJSONArrayOptJSONArray2 == null) {
                                return null;
                            }
                            for (int index12 = 0; index12 < jDJSONArrayOptJSONArray2.size(); index12++) {
                                JDJSONObject jDJSONObjectOptJSONObject2 = jDJSONArrayOptJSONArray2.optJSONObject(index12);
                                if (jDJSONObjectOptJSONObject2 != null && (switchEntity2 = (SwitchEntity) JDJSON.parseObject(jDJSONObjectOptJSONObject2.toString(), SwitchEntity.class)) != null && TextUtils.equals(switchEntity2.type, SWITCH_TYPE_ENCODE)) {
                                    switchEntity.data = switchEntity2.data;
                                }
                            }
                        }
                    } else {
                        JDJSONArray jDJSONArrayOptJSONArray3 = jDJSONObject.optJSONArray("data");
                        if (jDJSONArrayOptJSONArray3 == null) {
                            return jDJSONObject2;
                        }
                        int index13 = 0;
                        while (index13 < jDJSONArrayOptJSONArray3.size()) {
                            JDJSONObject jDJSONObjectOptJSONObject3 = jDJSONArrayOptJSONArray3.optJSONObject(index13);
                            if (jDJSONObjectOptJSONObject3 != null && (switchEntity3 = (SwitchEntity) JDJSON.parseObject(jDJSONObjectOptJSONObject3.toString(), SwitchEntity.class)) != null && TextUtils.equals(switchEntity.type, switchEntity3.type) && (arrayList = switchEntity3.switches) != null && arrayList.size() > 0) {
                                for (Switch r14 : switchEntity3.switches) {
                                    if (!TextUtils.isEmpty(r14.name)) {
                                        Iterator<Switch> it = switchEntity.switches.iterator();
                                        boolean flag = false;
                                        while (it.hasNext()) {
                                            Switch next = it.next();
                                            JDJSONArray jDJSONArray2 = jDJSONArrayOptJSONArray;
                                            if (TextUtils.equals(next.name, r14.name)) {
                                                int index14 = r14.status;
                                                if (index14 == -1 || index14 == 0) {
                                                    it.remove();
                                                } else if (index14 == 1) {
                                                    next.value = r14.value;
                                                }
                                                flag = true;
                                            }
                                            jDJSONArrayOptJSONArray = jDJSONArray2;
                                        }
                                        JDJSONArray jDJSONArray3 = jDJSONArrayOptJSONArray;
                                        if (r14.status == 1 && !flag) {
                                            switchEntity.switches.add(r14);
                                        }
                                        jDJSONArrayOptJSONArray = jDJSONArray3;
                                    }
                                }
                            }
                            index13++;
                            jDJSONArrayOptJSONArray = jDJSONArrayOptJSONArray;
                        }
                        jDJSONArray = jDJSONArrayOptJSONArray;
                    }
                    arrayList2.add(switchEntity);
                }
                index++;
                jDJSONArrayOptJSONArray = jDJSONArray;
                jDJSONObject2 = null;
            }
            String jsonString = JDJSON.toJSONString(arrayList2);
            if (!TextUtils.isEmpty(jsonString)) {
                this.mLocalJsonObject.put("data", (Object) JDJSON.parseArray(jsonString));
            }
            return this.mLocalJsonObject;
        } catch (Exception error11) {
            SwitchQueryFetcherUtil.reportSwitchQueryHttpExp(SwitchQueryFetcherUtil.SWITCH_QUERY_JSON_INVALID, error11.getMessage(), SwitchQueryFetcherUtil.SWITCH_QUERY_JSON_DIFF);
            return null;
        }
    }

    public static SwitchQueryFetcher getFetcher() {
        if (manager == null) {
            synchronized (SwitchQueryFetcher.class) {
                try {
                    if (manager == null) {
                        manager = new SwitchQueryFetcher();
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }
        return manager;
    }

    private JDSharedPreferences getJdSharedPreferences() {
        if (this.newjdSharedPreferences == null) {
            this.newjdSharedPreferences = new JDSharedPreferences(JdSdk.getInstance().getApplicationContext(), this.spName, 0);
        }
        return this.newjdSharedPreferences;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized String getRealSwitchConfigKey() {
        Map<String, String> map = this.mGateWayMap;
        if (map != null && map.keySet() != null && this.mGateWayMap.keySet().size() != 0) {
            for (String text2 : this.mGateWayMap.keySet()) {
                if (!TextUtils.isEmpty(text2) && "x-switch-config".equalsIgnoreCase(text2.toLowerCase())) {
                    return text2;
                }
            }
            return "";
        }
        return "";
    }

    public static boolean getSwitchBooleanValue(String text2, boolean flag) {
        if (TextUtils.equals(text2, "hybridGenToken")) {
            return true;
        }
        try {
            HashMap<String, String> map = getFetcher().entityMap;
            String text22 = (map == null || map.isEmpty()) ? null : map.get(text2);
            if (TextUtils.isEmpty(text22)) {
                text22 = flag ? LBSReportBuilder.CHOICE_YES : "no";
            }
            return LBSReportBuilder.CHOICE_YES.equalsIgnoreCase(text22);
        } catch (Exception unused) {
            return flag;
        }
    }

    public static int getSwitchIntValue(String text2, int index) {
        try {
            HashMap<String, String> map = getFetcher().entityMap;
            String strValueOf = (map == null || map.isEmpty()) ? null : map.get(text2);
            if (TextUtils.isEmpty(strValueOf)) {
                strValueOf = String.valueOf(index);
            }
            return strValueOf != null ? Integer.parseInt(strValueOf) : index;
        } catch (Exception unused) {
            return index;
        }
    }

    public static String getSwitchStringValue(String text2, String text22) {
        try {
            HashMap<String, String> map = getFetcher().entityMap;
            String text3 = (map == null || map.isEmpty()) ? null : map.get(text2);
            return TextUtils.isEmpty(text3) ? text22 : text3;
        } catch (Exception unused) {
            return text22;
        }
    }

    public static boolean isAsyncLoadLocalData() {
        return "1".equals(JDMobileConfig.getInstance().getConfig(ConfigUtil.STARTUP_SPACE_NAME, "switchQueryStartup", "asynLoad", "0"));
    }

    @Deprecated
    public static boolean isXTime() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean loadJsonFromFile(File file) throws Throwable {
        if (file == null) {
            return false;
        }
        try {
            JDJSONObject gZipFile = SwitchQueryFetcherUtil.readGZipFile(file.getAbsolutePath());
            if (gZipFile != null && gZipFile.optJSONArray("data") != null && !gZipFile.optJSONArray("data").isEmpty()) {
                sPreFile = file;
                parseData(gZipFile);
                syncData(gZipFile);
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    private synchronized void notifyFetchResult(boolean flag) {
        this.mStatus = flag ? 1 : -1;
        for (FetchListener fetchListener : this.listeners) {
            if (fetchListener != null) {
                fetchListener.onFetchEnd(flag);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onResponse(boolean flag) {
        notifyFetchResult(flag);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parseData(JDJSONObject jDJSONObject) {
        SwitchEntity switchEntity;
        Map<String, String> mapA;
        List<Switch> array;
        if (jDJSONObject == null) {
            return;
        }
        try {
            JDJSONArray jDJSONArrayOptJSONArray = jDJSONObject.optJSONArray("data");
            if (jDJSONArrayOptJSONArray != null && jDJSONArrayOptJSONArray.size() >= 1) {
                String strOptString = jDJSONObject.optString(NavigationDbConstants.TB_COLUMN_FREQUENCY_RULE_DATAVERSION);
                if (!TextUtils.isEmpty(strOptString)) {
                    if (!TextUtils.isEmpty(this.mDataVersion) && Long.parseLong(this.mDataVersion) > Long.parseLong(strOptString)) {
                        return;
                    } else {
                        this.mDataVersion = strOptString;
                    }
                }
                if (!TextUtils.isEmpty(jDJSONObject.optString("coldOrNot"))) {
                    this.mColdOrNot = jDJSONObject.optString("coldOrNot");
                }
                if (!TextUtils.isEmpty(jDJSONObject.optString("cdnHost"))) {
                    this.mCdnHost = jDJSONObject.optString("cdnHost");
                }
                if (!TextUtils.isEmpty(jDJSONObject.optString(ActivityClickReportUtils.EXTRA_INFO))) {
                    this.mDegrade = jDJSONObject.optString(ActivityClickReportUtils.EXTRA_INFO);
                }
                if (!TextUtils.isEmpty(jDJSONObject.optString("diffOff"))) {
                    this.mDiffOff = jDJSONObject.optString("diffOff");
                }
                if (!TextUtils.isEmpty(jDJSONObject.optString("switchCount"))) {
                    this.mSwitchCount = jDJSONObject.optString("switchCount");
                }
                HashMap<String, String> map = (this.entityMap == null || this.entityMap.size() <= 0) ? new HashMap<>() : new HashMap<>(this.entityMap.size());
                for (int index = 0; index < jDJSONArrayOptJSONArray.size(); index++) {
                    JDJSONObject jDJSONObjectOptJSONObject = jDJSONArrayOptJSONArray.optJSONObject(index);
                    if (jDJSONObjectOptJSONObject != null && (switchEntity = (SwitchEntity) JDJSON.toJavaObject(jDJSONObjectOptJSONObject, SwitchEntity.class)) != null) {
                        ArrayList<Switch> arrayList = switchEntity.switches;
                        if (arrayList != null && arrayList.size() > 0) {
                            array = switchEntity.switches;
                        } else if (TextUtils.equals(switchEntity.type, SWITCH_TYPE_ENCODE) && !TextUtils.isEmpty(switchEntity.data) && (mapA = wq.e.c(JdSdk.getInstance().getApplicationContext()).a(switchEntity.data)) != null && mapA.containsKey("data")) {
                            String text2 = mapA.get("data");
                            if (TextUtils.isEmpty(text2) || (array = JDJSON.parseArray(text2, Switch.class)) == null || array.isEmpty()) {
                            }
                        }
                        sortSwitch(array, map);
                    }
                }
                this.entityMap = map;
            }
        } catch (Exception error11) {
            SwitchQueryFetcherUtil.reportSwitchQueryHttpExp(SwitchQueryFetcherUtil.SWITCH_QUERY_JSON_INVALID, error11.getMessage(), SwitchQueryFetcherUtil.SWITCH_QUERY_JSON_PARSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncData(JDJSONObject jDJSONObject) {
        JDJSONArray jDJSONArrayOptJSONArray;
        if (jDJSONObject == null || (jDJSONArrayOptJSONArray = jDJSONObject.optJSONArray("data")) == null || jDJSONArrayOptJSONArray.size() < 1) {
            return;
        }
        this.mLocalJsonObject = jDJSONObject;
        if (!TextUtils.isEmpty(jDJSONObject.optString("switchCount"))) {
            this.mLocalSwitchCount = jDJSONObject.optString("switchCount");
        }
        if (!useNewSp()) {
            this.edit.putString(SPKEY, jDJSONObject.toJSONString());
            this.edit.apply();
            return;
        }
        try {
            getJdSharedPreferences().edit().putString(SPKEY, jDJSONObject.toJSONString()).apply();
            if (this.sharedPreferences.getString(SPKEY, null) != null) {
                this.sharedPreferences.edit().remove(SPKEY).apply();
            }
        } catch (Exception unused) {
        }
    }

    private static void updateXTime() {
    }

    private boolean useNewSp() {
        return "1".equals(JDMobileConfig.getInstance().getConfig("jdkv", "switch", "sq_newsp", "0"));
    }

    public synchronized void addFetchListener(FetchListener fetchListener) {
        if (fetchListener == null) {
            return;
        }
        this.listeners.add(fetchListener);
    }

    public void fetch(String text2) {
        if (!"3".equals(text2) || "1".equals(this.mDegrade)) {
            if (("1".equals(text2) || "3".equals(text2)) && isInited && this.mLastFetchTime > 0 && SystemClock.elapsedRealtime() - this.mLastFetchTime < ((long) getSwitchIntValue(SWITCH_REFRESH_TIME, 600)) * 1000) {
                return;
            }
            this.mIsFetching.set(true);
            this.mLastFetchTime = SystemClock.elapsedRealtime();
            loadLocalData();
            HttpGroup.CustomOnAllListener customOnAllListener = new HttpGroup.CustomOnAllListener() { // from class: com.jingdong.common.utils.SwitchQueryFetcher.1
                @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
                public void onEnd(HttpResponse httpResponse) throws Throwable {
                    OpenLinkTimeManager.getInstance().addExtraTiming("switchqueryServiceEnd", System.currentTimeMillis());
                    if (httpResponse != null && httpResponse.getFastJsonObject() != null) {
                        JDJSONObject fastJsonObject = httpResponse.getFastJsonObject();
                        SwitchQueryFetcher.this.loadCDNData(fastJsonObject);
                        JDJSONObject jDJSONObjectDiffData = SwitchQueryFetcher.this.diffData(fastJsonObject);
                        SwitchQueryFetcher.this.parseData(jDJSONObjectDiffData);
                        SwitchQueryFetcher.this.syncData(jDJSONObjectDiffData);
                        Context applicationContext = JdSdk.getInstance().getApplicationContext();
                        SwitchQueryFetcher switchQueryFetcher = SwitchQueryFetcher.this;
                        SwitchQueryFetcherUtil.sendExpMta(applicationContext, "1", switchQueryFetcher.mDataVersion, switchQueryFetcher.mLocalSwitchCount, switchQueryFetcher.mSwitchCount);
                    }
                    SwitchQueryFetcher.this.mIsFetching.set(false);
                    SwitchQueryFetcher.this.onResponse(true);
                }

                @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
                public void onError(HttpError httpError) {
                    SwitchQueryFetcher.this.mIsFetching.set(false);
                    SwitchQueryFetcher.this.edit.putString(SwitchQueryFetcher.PAYCODE_SWITCH, "no");
                    Context applicationContext = JdSdk.getInstance().getApplicationContext();
                    SwitchQueryFetcher switchQueryFetcher = SwitchQueryFetcher.this;
                    SwitchQueryFetcherUtil.sendExpMta(applicationContext, "2", switchQueryFetcher.mDataVersion, switchQueryFetcher.mLocalSwitchCount, switchQueryFetcher.mSwitchCount);
                    if (httpError != null && httpError.getException() != null) {
                        SwitchQueryFetcherUtil.reportSwitchQueryHttpExp(SwitchQueryFetcherUtil.SWITCH_QUERY_HTTP_ERROR, httpError.getException().getMessage(), "");
                    }
                    SwitchQueryFetcher.this.onResponse(false);
                }

                @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnProgressListener
                public void onProgress(int index, int index12) {
                }

                @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnStartListener
                public void onStart() {
                }
            };
            HttpSetting httpSetting = new HttpSetting();
            httpSetting.setFunctionId("switchQuery");
            httpSetting.putJsonParam("coldOrNot", TextUtils.equals(text2, "1") ? "1" : "2");
            httpSetting.putJsonParam(NavigationDbConstants.TB_COLUMN_FREQUENCY_RULE_DATAVERSION, this.isNewAppVersion ? "0" : this.mDataVersion);
            if (this.isNewAppVersion) {
                this.isNewAppVersion = false;
            }
            httpSetting.setUseFastJsonParser(true);
            httpSetting.setHost(Configuration.getPortalHost());
            httpSetting.setListener(customOnAllListener);
            OpenLinkTimeManager.getInstance().addExtraTiming("switchqueryServiceStart", System.currentTimeMillis());
            this.mIsFetching.set(false);
            notifyFetchResult(true);
        }
    }

    public int getFetchStatus() {
        return this.mStatus;
    }

    public boolean isSwitchDiffQuery() {
        JDJSONObject jDJSONObject;
        if (!isInited || (jDJSONObject = this.mLocalJsonObject) == null || jDJSONObject.optJSONArray("data") == null) {
            return false;
        }
        return (!TextUtils.equals(this.mColdOrNot, "1") && TextUtils.equals(this.mDiffOff, "1")) || TextUtils.equals(this.mDiffOff, "2");
    }

    public void loadCDNData(JDJSONObject jDJSONObject) throws Throwable {
        if ("1".equals(this.mDegrade)) {
            return;
        }
        if ((jDJSONObject == null || !jDJSONObject.containsKey("data")) && !TextUtils.isEmpty(this.mCdnHost) && !TextUtils.isEmpty(this.mGateWayVersion) && "1".equals(this.mSwitch)) {
            loadCDNDataByUrl(this.mCdnHost + this.mGateWayVersion + "_android.json");
        }
    }

    public void loadCDNDataByUrl(String text2) throws Throwable {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        File file = sPreFile;
        if (file != null && file.exists() && System.currentTimeMillis() - sPreFile.lastModified() < 600000) {
            loadJsonFromFile(sPreFile);
            return;
        }
        FileGuider fileGuider = new FileGuider();
        fileGuider.setSpace(1);
        fileGuider.setImmutable(false);
        fileGuider.setFileName(Md5Encrypt.md5(text2));
        fileGuider.setMode(1);
        HttpSetting httpSetting = new HttpSetting();
        httpSetting.setUrl(text2);
        httpSetting.setSavePath(fileGuider);
        httpSetting.setLocalFileCache(true);
        httpSetting.setOnTouchEvent(true);
        httpSetting.setEffect(0);
        httpSetting.setType(500);
        httpSetting.setListener(new HttpGroup.OnCommonListener() { // from class: com.jingdong.common.utils.SwitchQueryFetcher.4
            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
            public void onEnd(HttpResponse httpResponse) throws Throwable {
                File saveFile;
                if (httpResponse == null || (saveFile = httpResponse.getSaveFile()) == null) {
                    return;
                }
                SwitchQueryFetcher.this.loadJsonFromFile(saveFile);
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
            public void onError(HttpError httpError) {
                if (httpError == null || httpError.getException() == null) {
                    return;
                }
                SwitchQueryFetcherUtil.reportSwitchQueryHttpExp(SwitchQueryFetcherUtil.SWITCH_QUERY_HTTP_RESTRICT, httpError.getException().getMessage(), "");
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnReadyListener
            public void onReady(HttpGroup.HttpSettingParams httpSettingParams) {
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e A[Catch: Exception -> 0x003c, TryCatch #0 {Exception -> 0x003c, blocks: (B:2:0x0000, B:5:0x0005, B:8:0x0010, B:11:0x0026, B:13:0x002c, B:14:0x0039, B:10:0x001e), top: B:17:0x0000 }] */
    public void loadLocalData() {
        String string;
        try {
            if (isInited) {
                return;
            }
            if (useNewSp()) {
                string = getJdSharedPreferences().getString(SPKEY, "");
                if (TextUtils.isEmpty(string)) {
                    string = SharedPreferencesUtil.getSharedPreferences().getString(SPKEY, "");
                }
            } else {
                string = SharedPreferencesUtil.getSharedPreferences().getString(SPKEY, "");
            }
            if (!TextUtils.isEmpty(string)) {
                JDJSONObject object = JDJSON.parseObject(string);
                this.mLocalJsonObject = object;
                parseData(object);
                this.mDiffOff = "3";
            }
            isInited = true;
        } catch (Exception unused) {
        }
    }

    public synchronized void removeFetchListener(FetchListener fetchListener) {
        if (fetchListener == null) {
            return;
        }
        this.listeners.remove(fetchListener);
    }

    public void saveXTimeStamp(JDJSONObject jDJSONObject) {
    }

    public void sortSwitch(List<Switch> list, Map<String, String> map) {
        if (map == null) {
            return;
        }
        String versionName = PackageInfoUtil.getVersionName();
        for (Switch r11 : list) {
            if (!TextUtils.isEmpty(r11.name)) {
                String text2 = r11.appVersionUp;
                String text22 = r11.appVersionDown;
                if (TextUtils.isEmpty(text22) || !SwitchQueryFetcherUtil.leftLargerOrEqual(text22, versionName)) {
                    if (TextUtils.isEmpty(text2) || !SwitchQueryFetcherUtil.leftLargerOrEqual(versionName, text2)) {
                        map.put(r11.name, TextUtils.isEmpty(r11.value) ? "" : r11.value);
                    }
                }
            }
        }
    }

    public synchronized void transDataFromGateWay(Map<String, String> map) {
        if (map == null) {
            return;
        }
        if ("1".equals(this.mDegrade)) {
            return;
        }
        if (this.mIsFetching.get()) {
            return;
        }
        this.mGateWayMap = map;
        Handler handler2 = handler;
        if (handler2 != null) {
            handler2.post(this.runnable);
        }
    }
}
