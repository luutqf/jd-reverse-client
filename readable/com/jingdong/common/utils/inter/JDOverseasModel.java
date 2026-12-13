package com.jingdong.common.utils.inter;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.jd.aips.verify.tracker.VerifyTracker;
import com.jd.framework.json.JDJSONObject;
import com.jd.jdsdk.security.AesCbcCrypto;
import com.jd.libs.hybrid.HybridSDK;
import com.jd.mobile.image.ImageRequestListener;
import com.jd.mobile.image.JDImageLoader;
import com.jd.sdk.language.Language;
import com.jd.sdk.language.MultiLanguageManager;
import com.jingdong.app.mall.home.utils.HomeLibUtils;
import com.jingdong.app.mall.home.utils.HomeMobileConfig;
import com.jingdong.app.util.image.JDDisplayImageOptions;
import com.jingdong.common.entity.AddressGlobal;
import com.jingdong.common.lbs.jdlocation.JDLocation;
import com.jingdong.common.network.HttpGroupUtils;
import com.jingdong.common.utils.CommonBase;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.pdj.libcore.utils.HourlyGoAddressHelper;
import com.jingdong.pdj.libcore.watcher.HourlyGoObserverManager;
import java.net.URLEncoder;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/inter/JDOverseasModel.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`TYPE_DEF`、`TYPE_HOME_WEAK`、`mAreaPopBitmap`、`SP_KEY_ADDRESS_STN`、`SP_KEY_ADDRESS_WEAK`、`SP_KEY_START_ALL_PEOPLE`、`SP_KEY_START_STN`、`intervalDays`、`lastShowTime`。
 *
 * <h3>成员方法（56 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getTimeLog</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>hasTimes</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>updateLastShowTime</code></td><td>0</td></tr>
 * <tr><td>4</td><td>private</td><td><code>encrypt</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getColor</code></td><td>2</td></tr>
 * <tr><td>6</td><td>private</td><td><code>getConfigInterval</code></td><td>2</td></tr>
 * <tr><td>7</td><td>private</td><td><code>getEncryptJSONParam</code></td><td>1</td></tr>
 * <tr><td>8</td><td>private</td><td><code>getLastGeoInfo</code></td><td>0</td></tr>
 * <tr><td>9</td><td>private</td><td><code>getLbsEncryptStr</code></td><td>3</td></tr>
 * <tr><td>10</td><td>public</td><td><code>initParams</code></td><td>3</td></tr>
 * <tr><td>11</td><td>private</td><td><code>isValidGeo</code></td><td>1</td></tr>
 * <tr><td>12</td><td>private</td><td><code>isValidLocation</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>notifyLoadBitmap</code></td><td>2</td></tr>
 * <tr><td>14</td><td>private</td><td><code>postExpoInfo</code></td><td>1</td></tr>
 * <tr><td>15</td><td>private</td><td><code>updateSavedGeoInfo</code></td><td>2</td></tr>
 * <tr><td>16</td><td>public</td><td><code>buildGlobalAddress</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>changed</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>checkCanShowAddressChangeStnGuide</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>checkCanShowAddressChangeWeakGuide</code></td><td>0</td></tr>
 * <tr><td>20</td><td>public</td><td><code>checkCanShowStartAllPeopleGuide</code></td><td>0</td></tr>
 * <tr><td>21</td><td>public</td><td><code>checkCanShowStartStnGuide</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>getAddressChangeStnRecord</code></td><td>0</td></tr>
 * <tr><td>23</td><td>public</td><td><code>getAddressChangeWeakRecord</code></td><td>0</td></tr>
 * <tr><td>24</td><td>public</td><td><code>getAreaCode</code></td><td>0</td></tr>
 * <tr><td>25</td><td>public</td><td><code>getAreaCodeStr</code></td><td>0</td></tr>
 * <tr><td>26</td><td>public</td><td><code>getAreaColor</code></td><td>0</td></tr>
 * <tr><td>27</td><td>public</td><td><code>getAreaEngName</code></td><td>0</td></tr>
 * <tr><td>28</td><td>public</td><td><code>getAreaHkName</code></td><td>0</td></tr>
 * <tr><td>29</td><td>public</td><td><code>getAreaIconImg1</code></td><td>0</td></tr>
 * <tr><td>30</td><td>public</td><td><code>getAreaIconImg2</code></td><td>0</td></tr>
 * <tr><td>31</td><td>public</td><td><code>getAreaIconImg3</code></td><td>0</td></tr>
 * <tr><td>32</td><td>public</td><td><code>getAreaIconImg4</code></td><td>0</td></tr>
 * <tr><td>33</td><td>public</td><td><code>getAreaIconText1</code></td><td>0</td></tr>
 * <tr><td>34</td><td>public</td><td><code>getAreaIconText2</code></td><td>0</td></tr>
 * <tr><td>35</td><td>public</td><td><code>getAreaIconText3</code></td><td>0</td></tr>
 * <tr><td>36</td><td>public</td><td><code>getAreaIconText4</code></td><td>0</td></tr>
 * <tr><td>37</td><td>public</td><td><code>getAreaImg</code></td><td>0</td></tr>
 * <tr><td>38</td><td>public</td><td><code>getAreaMultiLanName</code></td><td>0</td></tr>
 * <tr><td>39</td><td>public</td><td><code>getAreaName</code></td><td>0</td></tr>
 * <tr><td>40</td><td>public</td><td><code>getAreaPopImage</code></td><td>0</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 16 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDOverseasModel {
    private static final String KEY_OVERSEAS_DIALOG_SHOW_TIME = "key_overseas_dialog_show_time_";
    private static final String KEY_OVERSEAS_LAST_GEO = "key_overseas_last_geo";
    private static final String KEY_OVERSEAS_LAST_SHOW_TIME = "key_overseas_last_show_time";
    private static final String SPLIT_SYMBOL = "##";
    private static final String S_KEY = "5yKhoqodQjuHGlKZ";
    private static final String S_PARAMETER = "7WwXmH2TKSCIEJQ3";
    public static final int TYPE_DEF = 0;
    public static final int TYPE_HOME_WEAK = 1;
    private static final JDDisplayImageOptions sBitMapOptions = new JDDisplayImageOptions().setReferer("Image_JDAppHome").setResizeOptions(new ResizeOptions(1125, 2436, 2500.0f)).resetViewBeforeLoading(true).isScale(false);
    private static final Handler sHandler = new Handler(Looper.getMainLooper());
    private GuideShowRecord addressChangeStnRecord;
    private GuideShowRecord addressChangeWeakRecord;
    private int area1Id;
    private String area1Name;
    private int area2Id;
    private String area2Name;
    private String areaCodeStr;
    private String clkLog;
    private String closeLog;
    private AddressGlobal desSiteAddress;
    private final AtomicBoolean isLoadEnd = new AtomicBoolean(false);
    private int mAreaCode;
    private int mAreaColor;
    private String mAreaEngName;
    private String mAreaHkName;
    private String mAreaIconImg1;
    private String mAreaIconImg2;
    private String mAreaIconImg3;
    private String mAreaIconImg4;
    private String mAreaIconText1;
    private String mAreaIconText2;
    private String mAreaIconText3;
    private String mAreaIconText4;
    private String mAreaImg;
    private String mAreaName;
    public Bitmap mAreaPopBitmap;
    private String mAreaPopImage;
    private String mAreaText;
    private String refreshType;
    private JDJSONObject srcJson;
    private GuideShowRecord startAllRecord;
    private GuideShowRecord startStnRecord;
    private String xviewLayId;

    public static class GuideShowRecord {
        public static final String SP_KEY_ADDRESS_STN = "key_overseas_add_change_stn_lastTime";
        public static final String SP_KEY_ADDRESS_WEAK = "key_overseas_add_change_weak_lastTime";
        public static final String SP_KEY_START_ALL_PEOPLE = "key_overseas_start_all_lastTime";
        public static final String SP_KEY_START_STN = "key_overseas_start_stn_lastTime";
        public long intervalDays;
        public long lastShowTime;
        private String spKey;

        public GuideShowRecord(String text2, long value) {
            this.spKey = text2;
            this.intervalDays = value;
            this.lastShowTime = CommonBase.getLongFromPreference(text2, 0L);
        }

        public String getTimeLog() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            return "上次展示时间:" + this.lastShowTime + ",当前时间: " + jCurrentTimeMillis + ",间隔: " + (((jCurrentTimeMillis - this.lastShowTime) * 1.0f) / TimeUnit.DAYS.toMillis(1L)) + "天";
        }

        public boolean hasTimes() {
            return System.currentTimeMillis() - this.lastShowTime >= this.intervalDays * TimeUnit.DAYS.toMillis(1L);
        }

        public long updateLastShowTime() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            CommonBase.putLongToPreference(this.spKey, jCurrentTimeMillis);
            return jCurrentTimeMillis;
        }
    }

    public JDOverseasModel(JDJSONObject jDJSONObject) {
        this.srcJson = jDJSONObject;
        this.mAreaCode = jDJSONObject.optInt("homeAreaCode", 0);
        this.areaCodeStr = jDJSONObject.optString("areaCodeStr");
        this.mAreaName = jDJSONObject.optString("areaName");
        this.mAreaHkName = jDJSONObject.optString("areaHkName");
        this.mAreaEngName = jDJSONObject.optString("engName");
        this.mAreaText = jDJSONObject.optString("text");
        this.mAreaImg = jDJSONObject.optString("img");
        this.mAreaColor = getColor(jDJSONObject.optString("areaColor"), -460552);
        this.mAreaIconImg1 = jDJSONObject.optString("areaIconImg1");
        this.mAreaIconText1 = jDJSONObject.optString("areaIconText1");
        this.mAreaIconImg2 = jDJSONObject.optString("areaIconImg2");
        this.mAreaIconText2 = jDJSONObject.optString("areaIconText2");
        this.mAreaIconImg3 = jDJSONObject.optString("areaIconImg3");
        this.mAreaIconText3 = jDJSONObject.optString("areaIconText3");
        this.mAreaIconImg4 = jDJSONObject.optString("areaIconImg4");
        this.mAreaIconText4 = jDJSONObject.optString("areaIconText4");
        this.mAreaPopImage = jDJSONObject.optString("popImage");
        this.clkLog = jDJSONObject.optString("clkLog");
        this.closeLog = jDJSONObject.optString("closeLog");
        this.area1Id = jDJSONObject.optInt("area1Id");
        this.area1Name = jDJSONObject.optString("area1Name");
        this.area2Id = jDJSONObject.optInt("area2Id");
        this.area2Name = jDJSONObject.optString("area2Name");
        this.refreshType = jDJSONObject.optString(HourlyGoObserverManager.KEY_REFRESH_TYPE);
        this.xviewLayId = jDJSONObject.optString("xviewLayId");
        buildGlobalAddress();
    }

    private static String encrypt(String text2) {
        String strEncrypt = AesCbcCrypto.encrypt(text2, S_KEY, S_PARAMETER.getBytes());
        return strEncrypt == null ? "" : strEncrypt;
    }

    public static int getColor(String text2, int index) {
        if (TextUtils.isEmpty(text2)) {
            return index;
        }
        try {
            return Color.parseColor(TextUtils.split(text2.trim(), ",")[0].trim());
        } catch (Exception error11) {
            error11.printStackTrace();
            return index;
        }
    }

    private long getConfigInterval(String text2, int index) {
        JDJSONObject jDJSONObject = this.srcJson;
        return jDJSONObject == null ? index : Math.max(jDJSONObject.optLong(text2, index), 0L);
    }

    private static String getEncryptJSONParam(JSONObject json2) {
        String strEncrypt = "";
        try {
            strEncrypt = encrypt(json2.toString());
            return URLEncoder.encode(strEncrypt, "utf-8");
        } catch (Exception error11) {
            error11.printStackTrace();
            return strEncrypt;
        }
    }

    private static String getLastGeoInfo() {
        try {
            String stringFromPreference = CommonBase.getStringFromPreference(KEY_OVERSEAS_LAST_GEO, "");
            if (TextUtils.isEmpty(stringFromPreference)) {
                return "";
            }
            String[] strArrSplit = TextUtils.split(stringFromPreference, ";");
            if (strArrSplit.length == 3) {
                return getLbsEncryptStr(Double.parseDouble(strArrSplit[0]), Double.parseDouble(strArrSplit[1]), Long.parseLong(strArrSplit[2]));
            }
        } catch (Exception error11) {
            error11.printStackTrace();
        }
        return "";
    }

    private static String getLbsEncryptStr(double d11, double d12, long value) {
        try {
            JSONObject json2 = new JSONObject();
            json2.put(HybridSDK.LNG, String.valueOf(d12));
            json2.put("lat", String.valueOf(d11));
            json2.put(VerifyTracker.KEY_TIMESTAMP, value);
            return getEncryptJSONParam(json2);
        } catch (Exception error11) {
            error11.printStackTrace();
            return "";
        }
    }

    public static void initParams(HttpSetting httpSetting, JDLocation jDLocation, String text2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String lastGeoInfo = getLastGeoInfo();
        boolean zIsValidGeo = isValidGeo(jDLocation);
        if (zIsValidGeo) {
            updateSavedGeoInfo(jDLocation, jCurrentTimeMillis);
        }
        httpSetting.setUseFastJsonParser(true);
        httpSetting.setFunctionId("homeAreaPop");
        httpSetting.setHost(HomeLibUtils.getHomeHost());
        httpSetting.setEffect(0);
        if (zIsValidGeo) {
            httpSetting.putJsonParam(HourlyGoAddressHelper.GEO_KEY, getLbsEncryptStr(jDLocation.getLat(), jDLocation.getLng(), jCurrentTimeMillis));
        }
        httpSetting.putJsonParam("geoLast", lastGeoInfo);
        if (TextUtils.isEmpty(text2)) {
            text2 = "0";
        }
        httpSetting.putJsonParam(HourlyGoObserverManager.KEY_REFRESH_TYPE, text2);
        httpSetting.putJsonParam("homeAreaCode", String.valueOf(Math.max(JDOverseasUtil.getCurrentOverseasArea(), 0)));
    }

    private static boolean isValidGeo(JDLocation jDLocation) {
        return (jDLocation == null || (HourlyGoAddressHelper.ADDRESS_INVALID == jDLocation.getLat() && HourlyGoAddressHelper.ADDRESS_INVALID == jDLocation.getLng())) ? false : true;
    }

    private static boolean isValidLocation(JDLocation jDLocation) {
        return (jDLocation == null || jDLocation.getProvinceId() <= 0 || TextUtils.isEmpty(jDLocation.getProvinceName()) || jDLocation.getCityId() <= 0 || TextUtils.isEmpty(jDLocation.getCityName())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadAreaPopBitmap$0(ImageRequestListener imageRequestListener) {
        notifyLoadBitmap(imageRequestListener, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyLoadBitmap(ImageRequestListener<Bitmap> imageRequestListener, Bitmap bitmap) {
        if (this.isLoadEnd.getAndSet(true)) {
            return;
        }
        this.mAreaPopBitmap = bitmap;
        if (bitmap == null || bitmap.isRecycled()) {
            imageRequestListener.onFailure(null);
        } else {
            imageRequestListener.onSuccess(this.mAreaPopBitmap);
        }
    }

    private static void postExpoInfo(JSONObject json2) {
        if (json2 == null) {
            return;
        }
        HttpSetting httpSetting = new HttpSetting();
        httpSetting.setUseFastJsonParser(true);
        httpSetting.setFunctionId("dataStreamExpo");
        httpSetting.setHost(HomeLibUtils.getHomeHost());
        httpSetting.setPost(true);
        httpSetting.setEffect(0);
        httpSetting.setJsonParams(json2);
        HttpGroupUtils.getHttpGroupaAsynPool().add(httpSetting);
    }

    private static void updateSavedGeoInfo(JDLocation jDLocation, long value) {
        CommonBase.putStringToPreference(KEY_OVERSEAS_LAST_GEO, jDLocation.getLat() + ";" + jDLocation.getLng() + ";" + value);
    }

    public void buildGlobalAddress() {
        if (this.area1Id <= 0 || TextUtils.isEmpty(this.area1Name) || this.area2Id <= 0 || TextUtils.isEmpty(this.area2Name)) {
            return;
        }
        AddressGlobal addressGlobal = new AddressGlobal();
        addressGlobal.setIdProvince(this.area1Id);
        addressGlobal.setProvinceName(this.area1Name);
        addressGlobal.setIdCity(this.area2Id);
        addressGlobal.setCityName(this.area2Name);
        this.desSiteAddress = addressGlobal;
    }

    public boolean changed(int index) {
        JDOverseasUtil.log("check: currentCode = " + index + " requestCode = " + this.mAreaCode);
        int index12 = this.mAreaCode;
        return index12 >= 0 && index12 != index;
    }

    public boolean checkCanShowAddressChangeStnGuide() {
        String text2;
        if (!TextUtils.equals(getJsonString("stnCrowd"), "1")) {
            JDOverseasUtil.log("未命中地址切换强海外");
            return false;
        }
        GuideShowRecord addressChangeStnRecord = getAddressChangeStnRecord();
        boolean zHasTimes = addressChangeStnRecord.hasTimes();
        if (zHasTimes) {
            text2 = "命中地址切换强海外, 满足频控";
        } else {
            text2 = "命中地址切换强海外, 不满足频控: " + addressChangeStnRecord.getTimeLog();
        }
        JDOverseasUtil.log(text2);
        return zHasTimes;
    }

    public boolean checkCanShowAddressChangeWeakGuide() {
        String text2;
        if (!TextUtils.equals(getJsonString("weakCrowd"), "1")) {
            JDOverseasUtil.log("未命中地址切换弱海外");
            return false;
        }
        GuideShowRecord addressChangeWeakRecord = getAddressChangeWeakRecord();
        boolean zHasTimes = addressChangeWeakRecord.hasTimes();
        if (zHasTimes) {
            text2 = "命中地址切换弱海外, 满足频控";
        } else {
            text2 = "命中地址切换弱海外, 不满足频控: " + addressChangeWeakRecord.getTimeLog();
        }
        JDOverseasUtil.log(text2);
        return zHasTimes;
    }

    public boolean checkCanShowStartAllPeopleGuide() {
        String text2;
        if (!TextUtils.equals(getJsonString("isAllCrowd"), "1")) {
            JDOverseasUtil.log("未命中冷启全部人群");
            return false;
        }
        GuideShowRecord startAllRecord = getStartAllRecord();
        boolean zHasTimes = startAllRecord.hasTimes();
        if (zHasTimes) {
            text2 = "命中冷启全部人群, 满足频控";
        } else {
            text2 = "命中冷启全部人群, 不满足频控: " + startAllRecord.getTimeLog();
        }
        JDOverseasUtil.log(text2);
        return zHasTimes;
    }

    public boolean checkCanShowStartStnGuide() {
        String text2;
        if (!TextUtils.equals(getJsonString("stnCrowd"), "1")) {
            JDOverseasUtil.log("未命中冷启强海外");
            return false;
        }
        GuideShowRecord startStnRecord = getStartStnRecord();
        boolean zHasTimes = startStnRecord.hasTimes();
        if (zHasTimes) {
            text2 = "命中冷启强海外, 满足频控";
        } else {
            text2 = "命中冷启强海外, 不满足频控: " + startStnRecord.getTimeLog();
        }
        JDOverseasUtil.log(text2);
        return zHasTimes;
    }

    public GuideShowRecord getAddressChangeStnRecord() {
        GuideShowRecord guideShowRecord = this.addressChangeStnRecord;
        if (guideShowRecord != null) {
            return guideShowRecord;
        }
        GuideShowRecord guideShowRecord2 = new GuideShowRecord(GuideShowRecord.SP_KEY_ADDRESS_STN, getConfigInterval("addrInterval", 7));
        this.addressChangeStnRecord = guideShowRecord2;
        return guideShowRecord2;
    }

    public GuideShowRecord getAddressChangeWeakRecord() {
        GuideShowRecord guideShowRecord = this.addressChangeWeakRecord;
        if (guideShowRecord != null) {
            return guideShowRecord;
        }
        GuideShowRecord guideShowRecord2 = new GuideShowRecord(GuideShowRecord.SP_KEY_ADDRESS_WEAK, getConfigInterval("addrInterval", 7));
        this.addressChangeWeakRecord = guideShowRecord2;
        return guideShowRecord2;
    }

    public int getAreaCode() {
        return this.mAreaCode;
    }

    public String getAreaCodeStr() {
        return this.areaCodeStr;
    }

    public int getAreaColor() {
        return this.mAreaColor;
    }

    public String getAreaEngName() {
        return this.mAreaEngName;
    }

    public String getAreaHkName() {
        return this.mAreaHkName;
    }

    public String getAreaIconImg1() {
        return this.mAreaIconImg1;
    }

    public String getAreaIconImg2() {
        return this.mAreaIconImg2;
    }

    public String getAreaIconImg3() {
        return this.mAreaIconImg3;
    }

    public String getAreaIconImg4() {
        return this.mAreaIconImg4;
    }

    public String getAreaIconText1() {
        return this.mAreaIconText1;
    }

    public String getAreaIconText2() {
        return this.mAreaIconText2;
    }

    public String getAreaIconText3() {
        return this.mAreaIconText3;
    }

    public String getAreaIconText4() {
        return this.mAreaIconText4;
    }

    public String getAreaImg() {
        return this.mAreaImg;
    }

    public String getAreaMultiLanName() {
        String text2;
        Language currentLanguage = MultiLanguageManager.getInstance().getCurrentLanguage();
        if (currentLanguage != Language.zh_rHK) {
            return (currentLanguage != Language.en_rUS || (text2 = this.mAreaEngName) == null) ? this.mAreaName : text2;
        }
        String text22 = this.mAreaHkName;
        return text22 == null ? this.mAreaName : text22;
    }

    public String getAreaName() {
        return this.mAreaName;
    }

    public String getAreaPopImage() {
        return this.mAreaPopImage;
    }

    public String getAreaText() {
        return this.mAreaText;
    }

    public AddressGlobal getDesSiteAddress() {
        return this.desSiteAddress;
    }

    public String getJsonString(String text2) {
        JDJSONObject jDJSONObject;
        return (TextUtils.isEmpty(text2) || (jDJSONObject = this.srcJson) == null) ? "" : jDJSONObject.optString(text2, "");
    }

    public String getRefreshType() {
        return this.refreshType;
    }

    public GuideShowRecord getStartAllRecord() {
        GuideShowRecord guideShowRecord = this.startAllRecord;
        if (guideShowRecord != null) {
            return guideShowRecord;
        }
        GuideShowRecord guideShowRecord2 = new GuideShowRecord(GuideShowRecord.SP_KEY_START_ALL_PEOPLE, getConfigInterval("intervalDay", 30));
        this.startAllRecord = guideShowRecord2;
        return guideShowRecord2;
    }

    public GuideShowRecord getStartStnRecord() {
        GuideShowRecord guideShowRecord = this.startStnRecord;
        if (guideShowRecord != null) {
            return guideShowRecord;
        }
        GuideShowRecord guideShowRecord2 = new GuideShowRecord(GuideShowRecord.SP_KEY_START_STN, getConfigInterval("coldIntervalDay", 10));
        this.startStnRecord = guideShowRecord2;
        return guideShowRecord2;
    }

    public String getWjGuideXViewId() {
        return this.xviewLayId;
    }

    public boolean isEnLanguage() {
        return Language.en_rUS == MultiLanguageManager.getInstance().getCurrentLanguage();
    }

    public boolean isValidModel() {
        return !TextUtils.isEmpty(this.mAreaName);
    }

    public boolean loadAreaPopBitmap(final ImageRequestListener<Bitmap> imageRequestListener) {
        if (TextUtils.isEmpty(this.mAreaPopImage)) {
            return false;
        }
        Handler handler = sHandler;
        handler.removeCallbacksAndMessages(null);
        handler.postDelayed(new Runnable() { // from class: com.jingdong.common.utils.inter.a
            @Override // java.lang.Runnable
            public final void run() {
                this.field37845.lambda$loadAreaPopBitmap$0(imageRequestListener);
            }
        }, HomeMobileConfig.getConfigInt("PopWaitTime", 1000));
        JDImageLoader.getBitmap(this.mAreaPopImage, sBitMapOptions, new ImageRequestListener<Bitmap>() { // from class: com.jingdong.common.utils.inter.JDOverseasModel.1
            @Override // com.jd.mobile.image.ImageRequestListener
            public void onCancel() {
                JDOverseasModel.this.notifyLoadBitmap(imageRequestListener, null);
            }

            @Override // com.jd.mobile.image.ImageRequestListener
            public void onFailure(Throwable error2) {
                JDOverseasModel.this.notifyLoadBitmap(imageRequestListener, null);
            }

            @Override // com.jd.mobile.image.ImageRequestListener
            public void onSuccess(Bitmap bitmap) {
                JDOverseasModel.this.notifyLoadBitmap(imageRequestListener, bitmap);
            }
        });
        return true;
    }

    public void postExpoLog(boolean flag) {
        String text2 = flag ? this.clkLog : this.closeLog;
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        JSONObject json2 = new JSONObject();
        try {
            json2.put("expoLog", text2);
            postExpoInfo(json2);
        } catch (Exception unused) {
        }
    }

    public void setGlobalAddress(JDLocation jDLocation) {
        if (isValidLocation(jDLocation)) {
            AddressGlobal addressGlobal = new AddressGlobal();
            addressGlobal.setIdProvince(jDLocation.getProvinceId());
            addressGlobal.setProvinceName(jDLocation.getProvinceName());
            addressGlobal.setIdCity(jDLocation.getCityId());
            addressGlobal.setCityName(jDLocation.getCityName());
            this.desSiteAddress = addressGlobal;
        }
    }
}
