package com.jingdong.common.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import com.jd.framework.json.JDJSONObject;
import com.jd.libs.hybrid.HybridSDK;
import com.jingdong.app.mall.home.utils.HomeMobileConfig;
import com.jingdong.common.BaseFrameUtil;
import com.jingdong.common.XView2.common.XView2Constants;
import com.jingdong.common.frame.IMainActivity;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.common.lbs.jdlocation.JDLocation;
import com.jingdong.common.lbs.jdlocation.JDLocationCache;
import com.jingdong.common.lbs.jdlocation.JDLocationCacheOption;
import com.jingdong.common.network.HttpGroupUtils;
import com.jingdong.common.runTimeConfig.ConfigUtil;
import com.jingdong.common.web.WebConstants;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.config.Configuration;
import com.jingdong.jdsdk.constant.Constants;
import com.jingdong.jdsdk.network.toolbox.ExceptionReporter;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.jdsdk.network.toolbox.HttpGroupSetting;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.jdsdk.utils.NetUtils;
import com.jingdong.jdsdk.utils.SharedPreferencesUtil;
import com.jingdong.jdsdk.utils.URLParamMap;
import com.jingdong.pdj.libcore.utils.HourlyGoAddressHelper;
import com.jingdong.pdj.libcore.watcher.HourlyGoObserverManager;
import com.jingdong.sdk.oklog.OKLog;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/CommonBase.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`KEY_FAVO_PRICE_LOWER_NOTIFY_TIP`、`KEY_FAVO_PRODUCT_SORT_RECORD`、`KEY_GUIDE_COMMENT_EDIT`、`KEY_GUIDE_COMMENT_LIST`、`KEY_GUIDE_SEARCH_FILTER`、`miaoShaKey`。
 *
 * <h3>成员方法（51 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>CheckNetWork</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>activityIsGuided</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>checkSDcard</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>fixBackBroundRepeat</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getBooleanFromPreference</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getDate</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getExitType</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getHomeActivityStoppedPeriod</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getIntFromPreference</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getJdFaxianNewFlag</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getJdSharedPreferences</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getLongFromPreference</code></td><td>2</td></tr>
 * <tr><td>13</td><td>public</td><td><code>getMarketPriceFlag</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>getMiaoShaKey</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>getMiaoShaLeaveTime</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>getPackageInfo</code></td><td>2</td></tr>
 * <tr><td>17</td><td>public</td><td><code>getPayAppID</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>getPayAppKey</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>getReActivationIntervalDays</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>getStringFromPreference</code></td><td>2</td></tr>
 * <tr><td>21</td><td>public</td><td><code>getTriggerAtTime</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>handleHomeConnectReadTimeByNetType</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>isIntentAvailable</code></td><td>1</td></tr>
 * <tr><td>24</td><td>public</td><td><code>isMyStreetNew</code></td><td>0</td></tr>
 * <tr><td>25</td><td>public</td><td><code>newBrowserIntent</code></td><td>2</td></tr>
 * <tr><td>26</td><td>public</td><td><code>putBooleanToPreference</code></td><td>2</td></tr>
 * <tr><td>27</td><td>public</td><td><code>putIntToPreference</code></td><td>2</td></tr>
 * <tr><td>28</td><td>public</td><td><code>putLongToPreference</code></td><td>2</td></tr>
 * <tr><td>29</td><td>public</td><td><code>putStringToPreference</code></td><td>2</td></tr>
 * <tr><td>30</td><td>public</td><td><code>putTriggerAtTime</code></td><td>1</td></tr>
 * <tr><td>31</td><td>public</td><td><code>queryBrowserUrl</code></td><td>3</td></tr>
 * <tr><td>32</td><td>public</td><td><code>queryBrowserUrlSupportNoLbs</code></td><td>3</td></tr>
 * <tr><td>33</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>34</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>35</td><td>public</td><td><code>onReady</code></td><td>1</td></tr>
 * <tr><td>36</td><td>public</td><td><code>querySettlementPayMentChannelsData</code></td><td>4</td></tr>
 * <tr><td>37</td><td>public</td><td><code>removeTriggerAtTime</code></td><td>0</td></tr>
 * <tr><td>38</td><td>public</td><td><code>saveCommonParams</code></td><td>0</td></tr>
 * <tr><td>39</td><td>public</td><td><code>setHomeActivityStoppedPeriod</code></td><td>1</td></tr>
 * <tr><td>40</td><td>public</td><td><code>setIsGuided</code></td><td>1</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 11 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public abstract class CommonBase implements ICommon {
    public static final String KEY_FAVO_PRICE_LOWER_NOTIFY_TIP = "favo_price_notify_tip";
    public static final String KEY_FAVO_PRODUCT_SORT_RECORD = "favo_product_sort_record";
    private static final String KEY_GUIDE_ACTIVITY = "guide_activity";
    public static final String KEY_GUIDE_COMMENT_EDIT = "guide_coo_comment_edit";
    public static final String KEY_GUIDE_COMMENT_LIST = "guide_coo_comment_list";
    public static final String KEY_GUIDE_SEARCH_FILTER = "guide_search_filter";
    private static final String KEY_SHAKE_SKIN = "shake_switch_skin";
    private static final String TAG = "CommonBase";
    private static boolean marketPriceFlag = false;
    public static String miaoShaKey;
    private static String pay_appId;

    public interface BrowserAllUrlListener extends BrowserNewUrlListener {
        void onReady();
    }

    public interface BrowserAllUrlWebListener extends BrowserAllUrlListener {
        void onComplete(String text2, boolean flag);
    }

    public interface BrowserCashierNewUrlListener extends BrowserCashierUrlListener {
        void onError(HttpError httpError, Bundle bundle);
    }

    public interface BrowserCashierUrlListener extends BrowserNewUrlListener {
        void onComplete(String text2, Bundle bundle);
    }

    public interface BrowserNewUrlListener extends BrowserUrlListener {
        void onError(HttpError httpError);
    }

    public interface BrowserQueueListener extends BrowserAllUrlListener {
        void onCancelQueue();
    }

    public interface BrowserUrlListener {
        void onComplete(String text2);
    }

    public interface GenTokenStatusListener extends BrowserAllUrlListener {
        void gentokenStatus(String text2, String text22, String text3);
    }

    public interface ProgresslListener {
        void onEnd();

        void onError();

        void onStart();
    }

    public interface SettlementPayBrowserAllUrlListener extends BrowserQueueListener {
        void onPayIdComplete(String text2, String text22, String text3, String text4);
    }

    public static boolean CheckNetWork() {
        NetworkInfo[] allNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) JdSdk.getInstance().getApplication().getSystemService("connectivity");
        if (connectivityManager == null) {
            return false;
        }
        try {
            allNetworkInfo = connectivityManager.getAllNetworkInfo();
        } catch (Exception error11) {
            if (OKLog.E) {
                OKLog.e(TAG, error11);
            }
            allNetworkInfo = null;
        }
        if (allNetworkInfo == null) {
            return false;
        }
        for (NetworkInfo networkInfo : allNetworkInfo) {
            if (networkInfo.isConnected()) {
                return true;
            }
        }
        return false;
    }

    public static boolean activityIsGuided(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return false;
        }
        for (String text22 : getJdSharedPreferences().getString(KEY_GUIDE_ACTIVITY, "").split("\\|")) {
            if (OKLog.D) {
                OKLog.d(TAG, "activityIsGuided string -->> " + text22);
            }
            if (text2.equalsIgnoreCase(text22)) {
                return true;
            }
        }
        return false;
    }

    public static boolean checkSDcard() {
        return Environment.getExternalStorageState().equals("mounted");
    }

    public static void fixBackBroundRepeat(View view) {
        Drawable background = view.getBackground();
        if (background == null || !(background instanceof BitmapDrawable)) {
            return;
        }
        BitmapDrawable bitmapDrawable = (BitmapDrawable) background;
        bitmapDrawable.mutate();
        bitmapDrawable.setTileModeX(Shader.TileMode.REPEAT);
    }

    public static Boolean getBooleanFromPreference(String text2, Boolean bool) {
        return Boolean.valueOf(getJdSharedPreferences().getBoolean(text2, bool.booleanValue()));
    }

    public static String getDate(Date date) {
        return new SimpleDateFormat("yyyy-MM-dd").format(date);
    }

    public static String getExitType() {
        String configString = HomeMobileConfig.getConfigString(ConfigUtil.EXIT_TYPE, "2");
        return !TextUtils.isEmpty(configString) ? configString : "1";
    }

    public static long getHomeActivityStoppedPeriod() {
        return getJdSharedPreferences().getLong("homeActivityStoppedTime", 0L);
    }

    public static int getIntFromPreference(String text2, int index) {
        return getJdSharedPreferences().getInt(text2, index);
    }

    public static boolean getJdFaxianNewFlag() {
        return getJdSharedPreferences().getBoolean("jdFaxianNewFlag", true);
    }

    public static synchronized SharedPreferences getJdSharedPreferences() {
        return SharedPreferencesUtil.getSharedPreferences();
    }

    public static long getLongFromPreference(String text2, long value) {
        return getJdSharedPreferences().getLong(text2, value);
    }

    public static boolean getMarketPriceFlag() {
        boolean flag = ConfigUtil.get(11);
        marketPriceFlag = flag;
        return flag;
    }

    @Deprecated
    public static String getMiaoShaKey() {
        return "";
    }

    public static long getMiaoShaLeaveTime() {
        return getJdSharedPreferences().getLong("miaosha_leave_time", 0L);
    }

    public static PackageInfo getPackageInfo(Context context, String text2) {
        if (context == null) {
            return null;
        }
        try {
            return context.getPackageManager().getPackageInfo(text2, 0);
        } catch (Exception error11) {
            if (OKLog.E) {
                OKLog.e(TAG, error11);
            }
            return null;
        }
    }

    public static String getPayAppID() {
        String payUrl = Configuration.getPayUrl();
        return ("http://paybeta.m.jd.com/index.action".equalsIgnoreCase(payUrl) || Configuration.PAY_URL_ADDRESS_NEW_BETA.equalsIgnoreCase(payUrl) || Configuration.PAY_URL_ADDRESS_CARE.equalsIgnoreCase(payUrl)) ? "android_app_beta" : "jd_android_app4";
    }

    public static String getPayAppKey() {
        String payUrl = Configuration.getPayUrl();
        return ("http://paybeta.m.jd.com/index.action".equalsIgnoreCase(payUrl) || Configuration.PAY_URL_ADDRESS_NEW_BETA.equalsIgnoreCase(payUrl) || Configuration.PAY_URL_ADDRESS_CARE.equalsIgnoreCase(payUrl)) ? "6fg7weDfF6gh" : "e53jfgRgd7Hk";
    }

    public static long getReActivationIntervalDays(long value) {
        String stringFromPreference = ConfigUtil.getStringFromPreference(ConfigUtil.REMIMDER_TIME, null);
        if (TextUtils.isEmpty(stringFromPreference)) {
            return value;
        }
        try {
            return Long.parseLong(stringFromPreference);
        } catch (Exception error11) {
            if (!OKLog.D) {
                return value;
            }
            OKLog.d(TAG, " -->> getReActivationIntervalDays" + error11.getMessage());
            return value;
        }
    }

    public static String getStringFromPreference(String text2, String text22) {
        return getJdSharedPreferences().getString(text2, text22);
    }

    public static long getTriggerAtTime() {
        return getJdSharedPreferences().getLong(Constants.SHARED_PREFERENCES_REACTIVATION_ALARM_TRIGGER_AT_TIME, -1L);
    }

    public static void handleHomeConnectReadTimeByNetType(HttpSetting httpSetting) {
        int index = "wifi".equals(NetUtils.getNetworkType()) ? 7500 : 10000;
        httpSetting.setConnectTimeout(index);
        httpSetting.setReadTimeout(index);
    }

    public static boolean isIntentAvailable(Intent intent) {
        List<ResolveInfo> listQueryIntentActivities = JdSdk.getInstance().getApplication().getPackageManager().queryIntentActivities(intent, 65536);
        return listQueryIntentActivities != null && listQueryIntentActivities.size() > 0;
    }

    public static boolean isMyStreetNew() {
        return getJdSharedPreferences().getBoolean("MyJD_MyStreet_new", true);
    }

    public static Intent newBrowserIntent(Uri uri, boolean flag) {
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        if (flag) {
            intent.setClassName("com.android.browser", "com.android.browser.BrowserActivity");
        }
        intent.setFlags(268435456);
        return intent;
    }

    public static boolean putBooleanToPreference(String text2, Boolean bool) {
        SharedPreferencesUtil.putBoolean(text2, bool.booleanValue());
        return true;
    }

    public static boolean putIntToPreference(String text2, int index) {
        SharedPreferencesUtil.putInt(text2, index);
        return true;
    }

    public static boolean putLongToPreference(String text2, long value) {
        SharedPreferencesUtil.putLong(text2, value);
        return true;
    }

    public static boolean putStringToPreference(String text2, String text22) {
        try {
            SharedPreferencesUtil.putString(text2, text22);
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }

    public static void putTriggerAtTime(long value) {
        getJdSharedPreferences().edit().putLong(Constants.SHARED_PREFERENCES_REACTIVATION_ALARM_TRIGGER_AT_TIME, value).commit();
    }

    public static void queryBrowserUrl(String text2, URLParamMap uRLParamMap, BrowserUrlListener browserUrlListener) {
        queryBrowserUrl(text2, uRLParamMap, browserUrlListener, false);
    }

    public static void queryBrowserUrlSupportNoLbs(final String text2, final URLParamMap uRLParamMap, final BrowserUrlListener browserUrlListener) {
        if (OKLog.D) {
            OKLog.d(TAG, "queryBrowserUrl action-->> " + text2);
        }
        HttpGroupSetting httpGroupSettingCreateNewSettings = HttpGroupUtils.createNewSettings();
        httpGroupSettingCreateNewSettings.setType(1000);
        httpGroupSettingCreateNewSettings.setMyActivity((Activity) BaseFrameUtil.getInstance().getCurrentMyActivity());
        HttpGroup httpGroup = HttpGroup.getHttpGroup(httpGroupSettingCreateNewSettings);
        HttpSetting httpSetting = new HttpSetting();
        httpSetting.setEffect(0);
        httpSetting.setNotifyUser(false);
        httpSetting.setHost(Configuration.getPortalHost());
        httpSetting.setUseFastJsonParser(true);
        httpSetting.setFunctionId("genToken");
        httpSetting.setListener(new HttpGroup.OnCommonListener() { // from class: com.jingdong.common.utils.CommonBase.3
            /* JADX WARN: Code duplicated, block: B:34:0x00bb A[Catch: JSONException -> 0x00b4, TryCatch #0 {JSONException -> 0x00b4, blocks: (B:29:0x009f, B:34:0x00bb, B:35:0x00cf, B:37:0x00d5, B:38:0x00ed, B:40:0x00f3, B:41:0x010b, B:43:0x0111, B:44:0x0129, B:46:0x012f, B:47:0x0147, B:49:0x014d, B:50:0x0165, B:52:0x016b), top: B:68:0x009f }] */
            /* JADX WARN: Code duplicated, block: B:37:0x00d5 A[Catch: JSONException -> 0x00b4, TryCatch #0 {JSONException -> 0x00b4, blocks: (B:29:0x009f, B:34:0x00bb, B:35:0x00cf, B:37:0x00d5, B:38:0x00ed, B:40:0x00f3, B:41:0x010b, B:43:0x0111, B:44:0x0129, B:46:0x012f, B:47:0x0147, B:49:0x014d, B:50:0x0165, B:52:0x016b), top: B:68:0x009f }] */
            /* JADX WARN: Code duplicated, block: B:40:0x00f3 A[Catch: JSONException -> 0x00b4, TryCatch #0 {JSONException -> 0x00b4, blocks: (B:29:0x009f, B:34:0x00bb, B:35:0x00cf, B:37:0x00d5, B:38:0x00ed, B:40:0x00f3, B:41:0x010b, B:43:0x0111, B:44:0x0129, B:46:0x012f, B:47:0x0147, B:49:0x014d, B:50:0x0165, B:52:0x016b), top: B:68:0x009f }] */
            /* JADX WARN: Code duplicated, block: B:43:0x0111 A[Catch: JSONException -> 0x00b4, TryCatch #0 {JSONException -> 0x00b4, blocks: (B:29:0x009f, B:34:0x00bb, B:35:0x00cf, B:37:0x00d5, B:38:0x00ed, B:40:0x00f3, B:41:0x010b, B:43:0x0111, B:44:0x0129, B:46:0x012f, B:47:0x0147, B:49:0x014d, B:50:0x0165, B:52:0x016b), top: B:68:0x009f }] */
            /* JADX WARN: Code duplicated, block: B:46:0x012f A[Catch: JSONException -> 0x00b4, TryCatch #0 {JSONException -> 0x00b4, blocks: (B:29:0x009f, B:34:0x00bb, B:35:0x00cf, B:37:0x00d5, B:38:0x00ed, B:40:0x00f3, B:41:0x010b, B:43:0x0111, B:44:0x0129, B:46:0x012f, B:47:0x0147, B:49:0x014d, B:50:0x0165, B:52:0x016b), top: B:68:0x009f }] */
            /* JADX WARN: Code duplicated, block: B:49:0x014d A[Catch: JSONException -> 0x00b4, TryCatch #0 {JSONException -> 0x00b4, blocks: (B:29:0x009f, B:34:0x00bb, B:35:0x00cf, B:37:0x00d5, B:38:0x00ed, B:40:0x00f3, B:41:0x010b, B:43:0x0111, B:44:0x0129, B:46:0x012f, B:47:0x0147, B:49:0x014d, B:50:0x0165, B:52:0x016b), top: B:68:0x009f }] */
            /* JADX WARN: Code duplicated, block: B:52:0x016b A[Catch: JSONException -> 0x00b4, TRY_LEAVE, TryCatch #0 {JSONException -> 0x00b4, blocks: (B:29:0x009f, B:34:0x00bb, B:35:0x00cf, B:37:0x00d5, B:38:0x00ed, B:40:0x00f3, B:41:0x010b, B:43:0x0111, B:44:0x0129, B:46:0x012f, B:47:0x0147, B:49:0x014d, B:50:0x0165, B:52:0x016b), top: B:68:0x009f }] */
            /* JADX WARN: Instruction removed from duplicated block: B:34:0x00bb, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:37:0x00d5, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:40:0x00f3, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:43:0x0111, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:46:0x012f, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:49:0x014d, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:52:0x016b, please report this as an issue */
            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
            public void onEnd(HttpResponse httpResponse) {
                JDJSONObject fastJsonObject = httpResponse.getFastJsonObject();
                String string = fastJsonObject.getString("tokenKey");
                if (string == null) {
                    onError(null);
                    return;
                }
                String string2 = fastJsonObject.getString("url");
                if (string2 == null) {
                    onError(null);
                    return;
                }
                if (OKLog.D) {
                    OKLog.d(CommonBase.TAG, "fun:genToken onEnd() -->> token = " + string);
                    OKLog.d(CommonBase.TAG, "fun:genToken onEnd() -->> url = " + string2);
                }
                BrowserUrlListener browserUrlListener2 = browserUrlListener;
                if (browserUrlListener2 != null && (browserUrlListener2 instanceof GenTokenStatusListener)) {
                    ((GenTokenStatusListener) browserUrlListener).gentokenStatus(fastJsonObject.optString("status"), fastJsonObject.optString("error_msg"), string);
                }
                URLParamMap uRLParamMap2 = uRLParamMap;
                if (uRLParamMap2 != null) {
                    uRLParamMap2.put("tokenKey", string);
                }
                JDLocationCacheOption jDLocationCacheOption = new JDLocationCacheOption();
                jDLocationCacheOption.setBusinessId(WebConstants.LBS_ID);
                JDLocation location = JDLocationCache.getInstance().getLocation(jDLocationCacheOption);
                if (location != null) {
                    double lat = location.getLat();
                    double lng = location.getLng();
                    if (lat != HourlyGoAddressHelper.ADDRESS_INVALID || lng != HourlyGoAddressHelper.ADDRESS_INVALID) {
                        JSONObject json2 = new JSONObject();
                        if (lat != HourlyGoAddressHelper.ADDRESS_INVALID) {
                            try {
                                json2.put("lat", "" + lat);
                                if (lng != HourlyGoAddressHelper.ADDRESS_INVALID) {
                                    json2.put(HybridSDK.LNG, "" + lng);
                                }
                                if (location.getProvinceId() != 0) {
                                    json2.put("provinceId", "" + location.getProvinceId());
                                }
                                if (location.getCityId() != 0) {
                                    json2.put("cityId", "" + location.getCityId());
                                }
                                if (location.getDistrictId() != 0) {
                                    json2.put("districtId", "" + location.getDistrictId());
                                }
                                if (location.getProvinceName() != null) {
                                    json2.put("provinceName", "" + location.getProvinceName());
                                }
                                if (location.getCityName() != null) {
                                    json2.put("cityName", "" + location.getCityName());
                                }
                                if (location.getDistrictName() != null) {
                                    json2.put("districtName", "" + location.getDistrictName());
                                }
                            } catch (JSONException error11) {
                                error11.printStackTrace();
                            }
                        } else {
                            if (lng != HourlyGoAddressHelper.ADDRESS_INVALID) {
                                json2.put(HybridSDK.LNG, "" + lng);
                            }
                            if (location.getProvinceId() != 0) {
                                json2.put("provinceId", "" + location.getProvinceId());
                            }
                            if (location.getCityId() != 0) {
                                json2.put("cityId", "" + location.getCityId());
                            }
                            if (location.getDistrictId() != 0) {
                                json2.put("districtId", "" + location.getDistrictId());
                            }
                            if (location.getProvinceName() != null) {
                                json2.put("provinceName", "" + location.getProvinceName());
                            }
                            if (location.getCityName() != null) {
                                json2.put("cityName", "" + location.getCityName());
                            }
                            if (location.getDistrictName() != null) {
                                json2.put("districtName", "" + location.getDistrictName());
                            }
                        }
                        URLParamMap uRLParamMap3 = uRLParamMap;
                        if (uRLParamMap3 != null) {
                            uRLParamMap3.put(HourlyGoObserverManager.SVC_TYPE_LBS, json2.toString());
                        }
                    }
                }
                String strMergerUrlAndParams = HttpGroup.mergerUrlAndParams(string2, uRLParamMap);
                if (OKLog.D) {
                    OKLog.d("Temp", "queryBrowserUrl() mergerUrl -->> " + strMergerUrlAndParams);
                }
                BrowserUrlListener browserUrlListener3 = browserUrlListener;
                if (browserUrlListener3 != null) {
                    browserUrlListener3.onComplete(strMergerUrlAndParams);
                }
                if (browserUrlListener instanceof BrowserAllUrlWebListener) {
                    ((BrowserAllUrlWebListener) browserUrlListener).onComplete(strMergerUrlAndParams, "异常的跳转地址，请退出重试".equals(fastJsonObject.optString("error_msg")));
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
            public void onError(HttpError httpError) {
                BrowserUrlListener browserUrlListener2 = browserUrlListener;
                if (browserUrlListener2 instanceof BrowserNewUrlListener) {
                    ((BrowserNewUrlListener) browserUrlListener2).onError(httpError);
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnReadyListener
            public void onReady(HttpGroup.HttpSettingParams httpSettingParams) {
                BrowserUrlListener browserUrlListener2 = browserUrlListener;
                if (browserUrlListener2 != null && (browserUrlListener2 instanceof BrowserAllUrlListener)) {
                    ((BrowserAllUrlListener) browserUrlListener2).onReady();
                }
                httpSettingParams.putJsonParam("action", text2);
                URLParamMap uRLParamMap2 = uRLParamMap;
                if (uRLParamMap2 != null && uRLParamMap2.get((Object) "to") != null) {
                    httpSettingParams.putJsonParam("to", uRLParamMap.get((Object) "to"));
                }
                URLParamMap uRLParamMap3 = uRLParamMap;
                if (uRLParamMap3 == null || uRLParamMap3.get((Object) "sceneid") == null) {
                    return;
                }
                httpSettingParams.putJsonParam("sceneid", uRLParamMap.get((Object) "sceneid"));
                OKLog.d(XView2Constants.CACHE_FILE_ROOT, "sceneid = " + uRLParamMap.get((Object) "sceneid"));
            }
        });
        httpGroup.add(httpSetting);
    }

    public static void querySettlementPayMentChannelsData(String text2, String text22, String text3, HttpGroup.OnCommonListener onCommonListener) {
        HttpGroupSetting httpGroupSettingCreateNewSettings = HttpGroupUtils.createNewSettings();
        httpGroupSettingCreateNewSettings.setType(1000);
        httpGroupSettingCreateNewSettings.setMyActivity((Activity) BaseFrameUtil.getInstance().getCurrentMyActivity());
        HttpGroup httpGroup = HttpGroup.getHttpGroup(httpGroupSettingCreateNewSettings);
        HttpSetting httpSetting = new HttpSetting();
        httpSetting.setFunctionId(text2);
        httpSetting.setEffect(0);
        httpSetting.putJsonParam("payId", text22);
        httpSetting.putJsonParam("appId", text3);
        httpSetting.setUrl(Configuration.getSettlementPayUrl());
        httpSetting.setListener(onCommonListener);
        httpGroup.add(httpSetting);
    }

    public static void removeTriggerAtTime() {
        getJdSharedPreferences().edit().remove(Constants.SHARED_PREFERENCES_REACTIVATION_ALARM_TRIGGER_AT_TIME).commit();
    }

    public static void saveCommonParams() {
        if (OKLog.D) {
            OKLog.d(TAG, "getDeviceInfoStr==" + StatisticsReportUtil.getDeviceInfoStr());
        }
        putStringToPreference("commonParams", StatisticsReportUtil.getDeviceInfoStr());
    }

    public static void setHomeActivityStoppedPeriod(long value) {
        try {
            getJdSharedPreferences().edit().putLong("homeActivityStoppedTime", value).commit();
        } catch (Exception error11) {
            if (OKLog.D) {
                OKLog.e(TAG, error11);
            }
        }
    }

    public static void setIsGuided(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        getJdSharedPreferences().edit().putString(KEY_GUIDE_ACTIVITY, getJdSharedPreferences().getString(KEY_GUIDE_ACTIVITY, "") + "|" + text2).commit();
    }

    public static void setJdFaxianNewFlag(boolean flag) {
        try {
            getJdSharedPreferences().edit().putBoolean("jdFaxianNewFlag", flag).commit();
        } catch (Exception unused) {
        }
    }

    public static void setMiaoShaLeaveTime(long value) {
        try {
            getJdSharedPreferences().edit().putLong("miaosha_leave_time", value).commit();
        } catch (Exception error11) {
            if (OKLog.D) {
                OKLog.e(TAG, error11);
            }
        }
    }

    public static void setMyStreetNew(boolean flag) {
        try {
            getJdSharedPreferences().edit().putBoolean("MyJD_MyStreet_new", flag).commit();
        } catch (Exception error11) {
            if (OKLog.D) {
                OKLog.e(TAG, error11);
            }
        }
    }

    public static void toBrowser(Uri uri) {
        try {
            ExceptionReporter.reportWebViewCommonError("CommonBaseToBrowser", uri.toString(), "", "");
        } catch (Exception error11) {
            if (OKLog.E) {
                OKLog.e(TAG, "CommonBaseToBrowser--webview", error11);
            }
        }
        Intent intentNewBrowserIntent = newBrowserIntent(uri, true);
        try {
            IMyActivity currentMyActivity = BaseFrameUtil.getInstance().getCurrentMyActivity();
            if (currentMyActivity == null) {
                return;
            }
            if (isIntentAvailable(intentNewBrowserIntent)) {
                currentMyActivity.startActivityNoException(intentNewBrowserIntent);
            } else {
                currentMyActivity.startActivityNoException(newBrowserIntent(uri, false));
            }
        } catch (Throwable error2) {
            if (OKLog.E) {
                OKLog.e(TAG, error2);
            }
        }
    }

    public LayoutInflater getLayoutInflater() {
        return LayoutInflater.from(JdSdk.getInstance().getApplication());
    }

    public IMainActivity goToMainFrameActivity(Context context) {
        return MainFrameUtil.goToMainFrameActivity(context);
    }

    public boolean isCanClick() {
        return NetUtils.isNetworkAvailable();
    }

    public static void queryBrowserUrl(final String text2, final URLParamMap uRLParamMap, final BrowserUrlListener browserUrlListener, final boolean flag) {
        if (OKLog.D) {
            OKLog.d(TAG, "queryBrowserUrl action-->> " + text2);
        }
        HttpGroupSetting httpGroupSettingCreateNewSettings = HttpGroupUtils.createNewSettings();
        httpGroupSettingCreateNewSettings.setType(1000);
        httpGroupSettingCreateNewSettings.setMyActivity((Activity) BaseFrameUtil.getInstance().getCurrentMyActivity());
        HttpGroup httpGroup = HttpGroup.getHttpGroup(httpGroupSettingCreateNewSettings);
        HttpSetting httpSetting = new HttpSetting();
        httpSetting.setEffect(0);
        httpSetting.setNotifyUser(false);
        httpSetting.setHost(Configuration.getPortalHost());
        httpSetting.setUseFastJsonParser(true);
        httpSetting.setFunctionId("genToken");
        httpSetting.setListener(new HttpGroup.OnCommonListener() { // from class: com.jingdong.common.utils.CommonBase.2
            /* JADX WARN: Code duplicated, block: B:34:0x00bb A[Catch: JSONException -> 0x00b4, TryCatch #0 {JSONException -> 0x00b4, blocks: (B:29:0x009f, B:34:0x00bb, B:35:0x00cf, B:37:0x00d5, B:38:0x00ed, B:40:0x00f3, B:41:0x010b, B:43:0x0111, B:44:0x0129, B:46:0x012f, B:47:0x0147, B:49:0x014d, B:50:0x0165, B:52:0x016b), top: B:65:0x009f }] */
            /* JADX WARN: Code duplicated, block: B:37:0x00d5 A[Catch: JSONException -> 0x00b4, TryCatch #0 {JSONException -> 0x00b4, blocks: (B:29:0x009f, B:34:0x00bb, B:35:0x00cf, B:37:0x00d5, B:38:0x00ed, B:40:0x00f3, B:41:0x010b, B:43:0x0111, B:44:0x0129, B:46:0x012f, B:47:0x0147, B:49:0x014d, B:50:0x0165, B:52:0x016b), top: B:65:0x009f }] */
            /* JADX WARN: Code duplicated, block: B:40:0x00f3 A[Catch: JSONException -> 0x00b4, TryCatch #0 {JSONException -> 0x00b4, blocks: (B:29:0x009f, B:34:0x00bb, B:35:0x00cf, B:37:0x00d5, B:38:0x00ed, B:40:0x00f3, B:41:0x010b, B:43:0x0111, B:44:0x0129, B:46:0x012f, B:47:0x0147, B:49:0x014d, B:50:0x0165, B:52:0x016b), top: B:65:0x009f }] */
            /* JADX WARN: Code duplicated, block: B:43:0x0111 A[Catch: JSONException -> 0x00b4, TryCatch #0 {JSONException -> 0x00b4, blocks: (B:29:0x009f, B:34:0x00bb, B:35:0x00cf, B:37:0x00d5, B:38:0x00ed, B:40:0x00f3, B:41:0x010b, B:43:0x0111, B:44:0x0129, B:46:0x012f, B:47:0x0147, B:49:0x014d, B:50:0x0165, B:52:0x016b), top: B:65:0x009f }] */
            /* JADX WARN: Code duplicated, block: B:46:0x012f A[Catch: JSONException -> 0x00b4, TryCatch #0 {JSONException -> 0x00b4, blocks: (B:29:0x009f, B:34:0x00bb, B:35:0x00cf, B:37:0x00d5, B:38:0x00ed, B:40:0x00f3, B:41:0x010b, B:43:0x0111, B:44:0x0129, B:46:0x012f, B:47:0x0147, B:49:0x014d, B:50:0x0165, B:52:0x016b), top: B:65:0x009f }] */
            /* JADX WARN: Code duplicated, block: B:49:0x014d A[Catch: JSONException -> 0x00b4, TryCatch #0 {JSONException -> 0x00b4, blocks: (B:29:0x009f, B:34:0x00bb, B:35:0x00cf, B:37:0x00d5, B:38:0x00ed, B:40:0x00f3, B:41:0x010b, B:43:0x0111, B:44:0x0129, B:46:0x012f, B:47:0x0147, B:49:0x014d, B:50:0x0165, B:52:0x016b), top: B:65:0x009f }] */
            /* JADX WARN: Code duplicated, block: B:52:0x016b A[Catch: JSONException -> 0x00b4, TRY_LEAVE, TryCatch #0 {JSONException -> 0x00b4, blocks: (B:29:0x009f, B:34:0x00bb, B:35:0x00cf, B:37:0x00d5, B:38:0x00ed, B:40:0x00f3, B:41:0x010b, B:43:0x0111, B:44:0x0129, B:46:0x012f, B:47:0x0147, B:49:0x014d, B:50:0x0165, B:52:0x016b), top: B:65:0x009f }] */
            /* JADX WARN: Instruction removed from duplicated block: B:34:0x00bb, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:37:0x00d5, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:40:0x00f3, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:43:0x0111, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:46:0x012f, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:49:0x014d, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:52:0x016b, please report this as an issue */
            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
            public void onEnd(HttpResponse httpResponse) {
                JDJSONObject fastJsonObject = httpResponse.getFastJsonObject();
                String string = fastJsonObject.getString("tokenKey");
                if (string == null) {
                    onError(null);
                    return;
                }
                String string2 = fastJsonObject.getString("url");
                if (string2 == null) {
                    onError(null);
                    return;
                }
                if (OKLog.D) {
                    OKLog.d(CommonBase.TAG, "fun:genToken onEnd() -->> token = " + string);
                    OKLog.d(CommonBase.TAG, "fun:genToken onEnd() -->> url = " + string2);
                }
                BrowserUrlListener browserUrlListener2 = browserUrlListener;
                if (browserUrlListener2 != null && (browserUrlListener2 instanceof GenTokenStatusListener)) {
                    ((GenTokenStatusListener) browserUrlListener).gentokenStatus(fastJsonObject.optString("status"), fastJsonObject.optString("error_msg"), string);
                }
                URLParamMap uRLParamMap2 = uRLParamMap;
                if (uRLParamMap2 != null) {
                    uRLParamMap2.put("tokenKey", string);
                }
                JDLocationCacheOption jDLocationCacheOption = new JDLocationCacheOption();
                jDLocationCacheOption.setBusinessId(WebConstants.LBS_ID);
                JDLocation location = JDLocationCache.getInstance().getLocation(jDLocationCacheOption);
                if (location != null) {
                    double lat = location.getLat();
                    double lng = location.getLng();
                    if (lat != HourlyGoAddressHelper.ADDRESS_INVALID || lng != HourlyGoAddressHelper.ADDRESS_INVALID) {
                        JSONObject json2 = new JSONObject();
                        if (lat != HourlyGoAddressHelper.ADDRESS_INVALID) {
                            try {
                                json2.put("lat", "" + lat);
                                if (lng != HourlyGoAddressHelper.ADDRESS_INVALID) {
                                    json2.put(HybridSDK.LNG, "" + lng);
                                }
                                if (location.getProvinceId() != 0) {
                                    json2.put("provinceId", "" + location.getProvinceId());
                                }
                                if (location.getCityId() != 0) {
                                    json2.put("cityId", "" + location.getCityId());
                                }
                                if (location.getDistrictId() != 0) {
                                    json2.put("districtId", "" + location.getDistrictId());
                                }
                                if (location.getProvinceName() != null) {
                                    json2.put("provinceName", "" + location.getProvinceName());
                                }
                                if (location.getCityName() != null) {
                                    json2.put("cityName", "" + location.getCityName());
                                }
                                if (location.getDistrictName() != null) {
                                    json2.put("districtName", "" + location.getDistrictName());
                                }
                            } catch (JSONException error11) {
                                error11.printStackTrace();
                            }
                        } else {
                            if (lng != HourlyGoAddressHelper.ADDRESS_INVALID) {
                                json2.put(HybridSDK.LNG, "" + lng);
                            }
                            if (location.getProvinceId() != 0) {
                                json2.put("provinceId", "" + location.getProvinceId());
                            }
                            if (location.getCityId() != 0) {
                                json2.put("cityId", "" + location.getCityId());
                            }
                            if (location.getDistrictId() != 0) {
                                json2.put("districtId", "" + location.getDistrictId());
                            }
                            if (location.getProvinceName() != null) {
                                json2.put("provinceName", "" + location.getProvinceName());
                            }
                            if (location.getCityName() != null) {
                                json2.put("cityName", "" + location.getCityName());
                            }
                            if (location.getDistrictName() != null) {
                                json2.put("districtName", "" + location.getDistrictName());
                            }
                        }
                        URLParamMap uRLParamMap3 = uRLParamMap;
                        if (uRLParamMap3 != null) {
                            uRLParamMap3.put(HourlyGoObserverManager.SVC_TYPE_LBS, json2.toString());
                        }
                    }
                }
                String strMergerUrlAndParams = HttpGroup.mergerUrlAndParams(string2, uRLParamMap);
                if (OKLog.D) {
                    OKLog.d("Temp", "queryBrowserUrl() mergerUrl -->> " + strMergerUrlAndParams);
                }
                BrowserUrlListener browserUrlListener3 = browserUrlListener;
                if (browserUrlListener3 != null) {
                    browserUrlListener3.onComplete(strMergerUrlAndParams);
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
            public void onError(HttpError httpError) {
                BrowserUrlListener browserUrlListener2;
                if (flag && (browserUrlListener2 = browserUrlListener) != null && (browserUrlListener2 instanceof BrowserNewUrlListener)) {
                    ((BrowserNewUrlListener) browserUrlListener2).onError(httpError);
                }
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnReadyListener
            public void onReady(HttpGroup.HttpSettingParams httpSettingParams) {
                BrowserUrlListener browserUrlListener2 = browserUrlListener;
                if (browserUrlListener2 != null && (browserUrlListener2 instanceof BrowserAllUrlListener)) {
                    ((BrowserAllUrlListener) browserUrlListener2).onReady();
                }
                httpSettingParams.putJsonParam("action", text2);
                URLParamMap uRLParamMap2 = uRLParamMap;
                if (uRLParamMap2 == null || uRLParamMap2.get((Object) "to") == null) {
                    return;
                }
                httpSettingParams.putJsonParam("to", uRLParamMap.get((Object) "to"));
            }
        });
        httpGroup.add(httpSetting);
    }

    public static void queryBrowserUrlSupportNoLbs(String text2, URLParamMap uRLParamMap, BrowserUrlListener browserUrlListener, boolean flag) {
        queryBrowserUrlSupportNoLbs(text2, uRLParamMap, browserUrlListener);
    }

    public static void toBrowser(String text2, URLParamMap uRLParamMap) {
        queryBrowserUrl(text2, uRLParamMap, new BrowserUrlListener() { // from class: com.jingdong.common.utils.CommonBase.1
            @Override // com.jingdong.common.utils.CommonBase.BrowserUrlListener
            public void onComplete(String text22) {
                CommonBase.toBrowser(Uri.parse(text22));
            }
        });
    }
}
