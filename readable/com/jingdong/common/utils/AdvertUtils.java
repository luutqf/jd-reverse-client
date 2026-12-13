package com.jingdong.common.utils;

import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONObject;
import com.jd.libs.xwin.utils.CookieManager;
import com.jd.taronative.basic.processors.TNReplayTrackProcessor;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.cps.JDUnionMtaUtils;
import com.jingdong.common.cps.JDUnionWebviewDelegate;
import com.jingdong.common.openlinktime.OpenLinkTimeManager;
import com.jingdong.common.search.SearchConstants;
import com.jingdong.common.web.IRouterParams;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.constant.JshopConst;
import com.jingdong.jdsdk.constant.PDConstant;
import com.jingdong.jdsdk.mta.JDMtaUtils;
import com.jingdong.sdk.oklog.OKLog;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/AdvertUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`KEY_JDVTIME`、`KEY_M_PARAMTIME`、`ENCODE_TAG`。
 *
 * <h3>成员方法（36 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>autoUpdateUnplToCookie</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>changeJdvToMParam</code></td><td>1</td></tr>
 * <tr><td>3</td><td>private</td><td><code>checkADC_</code></td><td>1</td></tr>
 * <tr><td>4</td><td>private</td><td><code>checkMParamUnpl</code></td><td>1</td></tr>
 * <tr><td>5</td><td>private</td><td><code>checkSeUnpl</code></td><td>1</td></tr>
 * <tr><td>6</td><td>private</td><td><code>checkSiUnpl</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>cpsUnplSwitch</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>dealFltOnPageStart</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getBusinessId</code></td><td>0</td></tr>
 * <tr><td>10</td><td>private</td><td><code>getChannelSourceValidTime</code></td><td>0</td></tr>
 * <tr><td>11</td><td>private</td><td><code>getCookieUnplMaxage</code></td><td>0</td></tr>
 * <tr><td>12</td><td>private</td><td><code>getEncodeTag</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>getFlt</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>getJdvTime</code></td><td>0</td></tr>
 * <tr><td>15</td><td>private</td><td><code>getKeplerParamEnable</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>getKeplerParams</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>getMParam</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>getMParamTime</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>getSe</code></td><td>0</td></tr>
 * <tr><td>20</td><td>public</td><td><code>getSi</code></td><td>0</td></tr>
 * <tr><td>21</td><td>public</td><td><code>getSk</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>initData</code></td><td>2</td></tr>
 * <tr><td>23</td><td>public</td><td><code>initDataNew</code></td><td>3</td></tr>
 * <tr><td>24</td><td>public</td><td><code>initFlt</code></td><td>1</td></tr>
 * <tr><td>25</td><td>private</td><td><code>isDirtyPage</code></td><td>1</td></tr>
 * <tr><td>26</td><td>public</td><td><code>replaceEncodeTag</code></td><td>1</td></tr>
 * <tr><td>27</td><td>private</td><td><code>reportUnplError</code></td><td>6</td></tr>
 * <tr><td>28</td><td>public</td><td><code>saveMParam</code></td><td>1</td></tr>
 * <tr><td>29</td><td>public</td><td><code>setFlt</code></td><td>1</td></tr>
 * <tr><td>30</td><td>public</td><td><code>updataUnplWhenOver2048</code></td><td>0</td></tr>
 * <tr><td>31</td><td>private</td><td><code>updateUnplToCookie</code></td><td>0</td></tr>
 * <tr><td>32</td><td>public</td><td><code>initData</code></td><td>3</td></tr>
 * <tr><td>33</td><td>public</td><td><code>initDataNew</code></td><td>4</td></tr>
 * <tr><td>34</td><td>public</td><td><code>initData</code></td><td>4</td></tr>
 * <tr><td>35</td><td>public</td><td><code>initDataNew</code></td><td>5</td></tr>
 * <tr><td>36</td><td>public</td><td><code>initDataNew</code></td><td>6</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class AdvertUtils {
    private static final String KEY_BASETIME = "KEPLER_BASETIME";
    private static final String KEY_CHANNEL = "KEPLER_CHANNEL";
    private static final String KEY_CHANNEL_SOURCE_VALIDTIME = "channelsourceValidTime";
    public static final String KEY_JDVTIME = "AVERT_JDVTIME";
    private static final String KEY_KEPLERPARAM_ENABLE = "keplerparamEnable";
    private static final String KEY_MOPENBP5 = "KEPLER_MOPENBP5";
    private static final String KEY_M_PARAM = "AVERT_M_PARAM";
    public static final String KEY_M_PARAMTIME = "AVERT_M_PARAMTIME";
    private static final String KEY_SE = "AVERT_SE";
    private static final String KEY_SI = "AVERT_SI";
    private static final String KEY_SK = "KEPLER_SK";
    private static final String KEY_SOURCE = "KEPLER_SOURCE";
    private static final String KEY_TIMESTAMP = "KEPLER_TIMESTAMP";
    private static final String TAG = "AdvertUtils";
    private static final int UNPL_LENGTH_LIMIT = 2048;
    private static String flt = "";
    private static String m_param;
    private static String m_paramTime;

    /* JADX INFO: renamed from: se, reason: collision with root package name */
    private static String f37765se;

    /* JADX INFO: renamed from: si, reason: collision with root package name */
    private static String f37766si;

    /* JADX INFO: renamed from: sk, reason: collision with root package name */
    private static String f37767sk;
    public static final String[] ENCODE_TAG = {"%7C", "%257C", "%25257C"};
    private static boolean isNeedTooLongReport = false;
    private static boolean isNeedADCReport = false;
    private static String EVENT_ID_UNPL_TOO_LONG = "updateunpl__union1_ck";
    private static String EVENT_ID_UPDATEUNPL_TO_COOKIE = "updateunpltocookie__union1_ck";
    private static String EVENT_ID_UNPL_ADC = "jingdongunionsdk_1626424295026|17";
    private static String REPORT_URL = "https://knicks.jd.com/log/server";
    private static String REPORT_SITEID = "ja2021_7123928";
    private static final String[] NON_DIRTY_PAGE_NAME = {"WebActivity", "ProductDetailActivity", "LikeMoreActivity", "JshopMainShopActivity", SearchConstants.PAGE_PRODUCTLIST, CmsHotSkuHelper.NEW_FILL_ORDER_PAGE, "BabelActivity"};
    private static String cpsUnplSwitch = "";

    private static boolean autoUpdateUnplToCookie() {
        return "1".equals(JDMobileConfig.getInstance().getConfig("JingdongUnion", "unionCookie", "unplAutoUpdate", "1"));
    }

    public static synchronized void changeJdvToMParam(String text2) {
        try {
            if (OKLog.D) {
                OKLog.d(TAG, "changeJdvToMParam : " + text2);
            }
            if (text2 == null) {
                text2 = "";
            }
            try {
                String mParam = getMParam();
                if (TextUtils.isEmpty(mParam)) {
                    mParam = TNConstants.EMPTY_JSON_STR;
                }
                JSONObject json2 = new JSONObject(mParam);
                json2.put("jdv", text2);
                json2.put("m_source", "2");
                if (OKLog.D) {
                    OKLog.d(TAG, "changeJdvToMParam : " + json2.toString());
                }
                saveMParam(json2.toString());
            } catch (Exception error11) {
                if (OKLog.E) {
                    OKLog.e(TAG, error11);
                }
            }
        } catch (Throwable error2) {
            throw error2;
        }
    }

    private static void checkADC_(String text2) {
        if (TextUtils.isEmpty(text2) || !text2.startsWith("ADC_")) {
            return;
        }
        isNeedADCReport = true;
    }

    private static String checkMParamUnpl(String text2) {
        if (StringUtil.isEmpty(text2)) {
            return text2;
        }
        try {
            JSONObject json2 = new JSONObject(text2);
            String strOptString = json2.optString("unpl");
            if (StringUtil.isEmpty(strOptString)) {
                return text2;
            }
            checkADC_(strOptString);
            if (strOptString.length() <= 2048) {
                return text2;
            }
            String strReplaceEncodeTag = replaceEncodeTag(strOptString);
            if (strReplaceEncodeTag.contains("|")) {
                strReplaceEncodeTag = strReplaceEncodeTag.split("\\|")[0];
            }
            if (strReplaceEncodeTag.length() > 2048) {
                isNeedTooLongReport = true;
                if (!updataUnplWhenOver2048()) {
                    return "";
                }
            }
            json2.put("unpl", strReplaceEncodeTag);
            return json2.toString();
        } catch (JSONException unused) {
            return text2;
        }
    }

    private static String checkSeUnpl(String text2) {
        if (StringUtil.isEmpty(text2)) {
            return text2;
        }
        try {
            JSONObject json2 = new JSONObject(text2);
            String strOptString = json2.optString("unpl");
            if (!TextUtils.isEmpty(strOptString)) {
                checkADC_(strOptString);
                if (strOptString.length() <= 2048) {
                    return text2;
                }
                String strReplaceEncodeTag = replaceEncodeTag(strOptString);
                if (strReplaceEncodeTag.contains("|")) {
                    strReplaceEncodeTag = strReplaceEncodeTag.split("\\|")[0];
                }
                if (strReplaceEncodeTag.length() > 2048) {
                    isNeedTooLongReport = true;
                    if (!updataUnplWhenOver2048()) {
                        return "";
                    }
                }
                json2.put("unpl", strReplaceEncodeTag);
                text2 = json2.toString();
            }
        } catch (JSONException unused) {
            checkADC_(text2);
            if (text2.length() <= 2048) {
                return text2;
            }
            text2 = replaceEncodeTag(text2);
            if (text2.contains("|")) {
                text2 = text2.split("\\|")[0];
            }
            if (text2.length() > 2048) {
                isNeedTooLongReport = true;
                if (!updataUnplWhenOver2048()) {
                    return "";
                }
            }
        }
        return text2;
    }

    private static String checkSiUnpl(String text2) {
        if (StringUtil.isEmpty(text2)) {
            return text2;
        }
        checkADC_(text2);
        if (text2.length() <= 2048) {
            return text2;
        }
        String strReplaceEncodeTag = replaceEncodeTag(text2);
        if (strReplaceEncodeTag.contains("|")) {
            strReplaceEncodeTag = strReplaceEncodeTag.split("\\|")[0];
        }
        if (strReplaceEncodeTag.length() <= 2048) {
            return strReplaceEncodeTag;
        }
        isNeedTooLongReport = true;
        return !updataUnplWhenOver2048() ? "" : strReplaceEncodeTag;
    }

    public static boolean cpsUnplSwitch() {
        if (TextUtils.isEmpty(cpsUnplSwitch)) {
            cpsUnplSwitch = OpenLinkTimeManager.getInstance().getOpenLinkSwitch("cpsUnplSwitch", "0");
        }
        return TextUtils.equals("1", cpsUnplSwitch);
    }

    public static synchronized void dealFltOnPageStart(String text2) {
        if (isDirtyPage(text2)) {
            flt = "";
        }
    }

    public static synchronized String getBusinessId() {
        String strOptString;
        JSONObject jsonObjectOptJSONObject;
        strOptString = "";
        String sk2 = getSk();
        if (!TextUtils.isEmpty(sk2)) {
            try {
                jsonObjectOptJSONObject = new JSONObject(sk2).optJSONObject("otherData");
            } catch (Exception error11) {
                OKLog.e(TAG, error11);
                jsonObjectOptJSONObject = null;
            }
            if (jsonObjectOptJSONObject != null) {
                strOptString = jsonObjectOptJSONObject.optString("mopenbp8");
            }
        }
        return strOptString;
    }

    private static String getChannelSourceValidTime() {
        return JDMobileConfig.getInstance().getConfig("JingdongUnion", "keplerParams", KEY_CHANNEL_SOURCE_VALIDTIME, "3600");
    }

    private static long getCookieUnplMaxage() {
        String config = JDMobileConfig.getInstance().getConfig("JingdongUnion", "unionCookie", "unplMaxAge", "");
        if (!TextUtils.isEmpty(config)) {
            try {
                return Long.parseLong(config);
            } catch (Throwable unused) {
            }
        }
        return 630720000000L;
    }

    private static String[] getEncodeTag() {
        try {
            String config = JDMobileConfig.getInstance().getConfig("JingdongUnion", "unplEncode", "arr", "");
            return TextUtils.isEmpty(config) ? ENCODE_TAG : (String[]) JDJSON.parseArray(config).toArray(new String[0]);
        } catch (Throwable unused) {
            return ENCODE_TAG;
        }
    }

    public static synchronized String getFlt() {
        return flt;
    }

    public static synchronized String getJdvTime() {
        String text2;
        try {
            long value = CommonBase.getJdSharedPreferences().getLong(KEY_JDVTIME, -1L);
            if (OKLog.D) {
                OKLog.d(TAG, "getJdvTime : " + value);
            }
            if (value > 0) {
                text2 = value + "";
            } else {
                text2 = "";
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return text2;
    }

    private static boolean getKeplerParamEnable() {
        return "1".equals(JDMobileConfig.getInstance().getConfig("JingdongUnion", "keplerParams", KEY_KEPLERPARAM_ENABLE, "0"));
    }

    public static synchronized JSONObject getKeplerParams(IRouterParams iRouterParams) {
        try {
            if (OKLog.D) {
                OKLog.d(TAG, "getKeplerParams");
            }
            JSONObject json2 = new JSONObject();
            if (iRouterParams == null || iRouterParams.getContext() == null) {
                return json2;
            }
            try {
                return new JSONObject(getSk());
            } catch (Exception error11) {
                error11.printStackTrace();
                return json2;
            }
        } catch (Throwable error2) {
            throw error2;
        }
    }

    public static synchronized String getMParam() {
        try {
            if (TextUtils.isEmpty(m_param)) {
                m_param = CommonBase.getJdSharedPreferences().getString(KEY_M_PARAM, "");
            }
            if (OKLog.D) {
                OKLog.d(TAG, "getMParam : " + m_param);
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return m_param;
    }

    public static synchronized String getMParamTime() {
        try {
            if (TextUtils.isEmpty(m_paramTime)) {
                m_paramTime = CommonBase.getJdSharedPreferences().getString(KEY_M_PARAMTIME, "");
            }
            if (OKLog.D) {
                OKLog.d(TAG, "getMParamTime : " + m_paramTime);
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return m_paramTime;
    }

    public static synchronized String getSe() {
        try {
            if (TextUtils.isEmpty(f37765se)) {
                f37765se = CommonBase.getJdSharedPreferences().getString(KEY_SE, "");
            }
            if (OKLog.D) {
                OKLog.d(TAG, "getSe : " + f37765se);
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return f37765se;
    }

    public static synchronized String getSi() {
        try {
            if (TextUtils.isEmpty(f37766si)) {
                f37766si = CommonBase.getJdSharedPreferences().getString(KEY_SI, "");
            }
            if (OKLog.D) {
                OKLog.d(TAG, "getSi : " + f37766si);
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return f37766si;
    }

    public static synchronized String getSk() {
        long value;
        try {
            if (OKLog.D) {
                OKLog.d(TAG, "getSk : " + f37767sk);
            }
            boolean keplerParamEnable = getKeplerParamEnable();
            if (OKLog.D) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("getSk === keplerparamEnable : ");
                sb2.append(keplerParamEnable ? "true" : "false");
                OKLog.d(TAG, sb2.toString());
            }
            String string = CommonBase.getJdSharedPreferences().getString(KEY_TIMESTAMP, "");
            if (OKLog.D) {
                OKLog.d(TAG, "getSk === timestamp ：" + string);
            }
            if (!keplerParamEnable) {
                if (TextUtils.isEmpty(f37767sk)) {
                    f37767sk = "";
                    return "";
                }
                if (StringUtil.isEmpty(string)) {
                    return f37767sk;
                }
                try {
                    JSONObject json2 = new JSONObject(f37767sk);
                    if (!StringUtil.isEmpty(json2.optString("source"))) {
                        JSONObject jsonObjectOptJSONObject = json2.optJSONObject("otherData");
                        if (jsonObjectOptJSONObject == null) {
                            jsonObjectOptJSONObject = new JSONObject();
                            json2.put("otherData", jsonObjectOptJSONObject);
                        }
                        jsonObjectOptJSONObject.put("comeInTime", string);
                    }
                    f37767sk = json2.toString();
                } catch (Exception error11) {
                    OKLog.e(TAG, error11);
                }
                if (OKLog.D) {
                    OKLog.d(TAG, "添加时间戳后 getSk :" + f37767sk);
                }
                return f37767sk;
            }
            try {
                String channelSourceValidTime = getChannelSourceValidTime();
                if (OKLog.D) {
                    OKLog.d(TAG, "channelsourceValidTime :" + channelSourceValidTime);
                }
                value = Long.parseLong(channelSourceValidTime);
            } catch (NumberFormatException error12) {
                if (OKLog.D) {
                    OKLog.d(TAG, error12);
                }
                value = 3600;
            }
            String string2 = "";
            String string3 = "";
            String string4 = "";
            String strOptString = "";
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            if (OKLog.D) {
                OKLog.d(TAG, "currentTime ：" + jCurrentTimeMillis);
            }
            long value12 = CommonBase.getJdSharedPreferences().getLong(KEY_BASETIME, jCurrentTimeMillis);
            if (OKLog.D) {
                OKLog.d(TAG, "baseTime : " + value12);
            }
            if (jCurrentTimeMillis <= value12 + value) {
                string2 = CommonBase.getJdSharedPreferences().getString(KEY_SOURCE, "");
                string3 = CommonBase.getJdSharedPreferences().getString(KEY_CHANNEL, "");
                string4 = CommonBase.getJdSharedPreferences().getString(KEY_MOPENBP5, "");
                if (OKLog.D) {
                    OKLog.d(TAG, "数据库中存储的mopenbp5:" + string4);
                }
            }
            JSONObject json22 = new JSONObject();
            if (TextUtils.isEmpty(f37767sk)) {
                try {
                    json22.put("mopenbp5", string4);
                } catch (Exception error13) {
                    if (OKLog.D) {
                        error13.printStackTrace();
                    }
                }
            } else {
                try {
                    JSONObject json3 = new JSONObject(f37767sk);
                    json22 = json3.optJSONObject("otherData");
                    if (json22 != null) {
                        json22.put("mopenbp5", string4);
                    } else {
                        json22 = new JSONObject();
                    }
                    strOptString = json3.optString("_mkjdcn");
                } catch (Exception error14) {
                    if (OKLog.D) {
                        OKLog.e(TAG, error14);
                    }
                }
            }
            JSONObject json4 = new JSONObject();
            try {
                if (!TextUtils.isEmpty(string2)) {
                    json4.put("source", string2);
                    if (!TextUtils.isEmpty(string)) {
                        json22.put("comeInTime", string);
                    }
                }
                if (!TextUtils.isEmpty(string3)) {
                    json4.put("channel", string3);
                }
                if (json22 != null) {
                    json4.put("otherData", json22);
                }
                if (!TextUtils.isEmpty(strOptString)) {
                    json4.put("_mkjdcn", strOptString);
                }
            } catch (Exception error15) {
                if (OKLog.D) {
                    error15.printStackTrace();
                }
            }
            if (OKLog.D) {
                OKLog.d(TAG, "kpJsonObject : " + json4.toString());
            }
            return json4.toString();
        } catch (Throwable error2) {
            throw error2;
        }
        throw error2;
    }

    @Deprecated
    public static synchronized void initData(String text2, String text22) {
        initDataNew(text2, text22, "");
    }

    public static synchronized void initDataNew(String text2, String text22, String text3) {
        initDataNew(text2, text22, "", text3);
    }

    public static synchronized void initFlt(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        try {
            String queryParameter = Uri.parse(new JSONObject(text2).optString(TNReplayTrackProcessor.FIELD_REF, "")).getQueryParameter(PDConstant.EXTRA_FLT);
            if (!TextUtils.isEmpty(queryParameter)) {
                flt = queryParameter;
            }
        } catch (Exception error11) {
            OKLog.e(TAG, error11);
        }
    }

    private static synchronized boolean isDirtyPage(String text2) {
        for (String text22 : NON_DIRTY_PAGE_NAME) {
            if (text22.equals(text2)) {
                return false;
            }
        }
        return true;
    }

    public static String replaceEncodeTag(String text2) {
        if (StringUtil.isEmpty(text2)) {
            return text2;
        }
        for (String text22 : getEncodeTag()) {
            if (text2.contains(text22)) {
                text2 = text2.replaceAll(text22, "|");
            }
        }
        return text2;
    }

    private static void reportUnplError(String text2, String text22, String text3, String text4, String text5, String text6) {
        JDJSONObject jDJSONObject = new JDJSONObject();
        jDJSONObject.put("se", (Object) text22);
        jDJSONObject.put("si", (Object) text3);
        jDJSONObject.put("sk", (Object) text4);
        jDJSONObject.put(JshopConst.JSHOP_M_PARAM, (Object) text5);
        jDJSONObject.put("unplsource", (Object) text6);
        JDUnionMtaUtils.sendData(JdSdk.getInstance().getApplicationContext(), text2, "", "", "", jDJSONObject.toJSONString(), "", "");
    }

    public static synchronized void saveMParam(String text2) {
        try {
            if (OKLog.D) {
                OKLog.d(TAG, "saveMParam : " + text2);
            }
            if (!TextUtils.isEmpty(text2)) {
                m_param = text2;
                SharedPreferences.Editor editorEdit = CommonBase.getJdSharedPreferences().edit();
                editorEdit.putString(KEY_M_PARAM, text2);
                String text22 = (System.currentTimeMillis() / 1000) + "";
                m_paramTime = text22;
                editorEdit.putString(KEY_M_PARAMTIME, text22);
                editorEdit.apply();
                JDMtaUtils.updateUnpl(text2, null, null);
            }
        } catch (Throwable error2) {
            throw error2;
        }
    }

    public static synchronized void setFlt(String text2) {
        if (!TextUtils.isEmpty(text2) && !text2.equals(flt)) {
            flt = text2;
        }
    }

    public static boolean updataUnplWhenOver2048() {
        return "1".equals(JDMobileConfig.getInstance().getConfig("JingdongUnion", "unplSwitch", "updateWarningSwitch", "1"));
    }

    private static void updateUnplToCookie() {
        String text2;
        String message;
        boolean flag = true;
        JDJSONObject jDJSONObject = new JDJSONObject();
        jDJSONObject.put("autoUpdateUnplToCookie", (Object) Boolean.valueOf(autoUpdateUnplToCookie()));
        if (autoUpdateUnplToCookie()) {
            String unpl = JDMtaUtils.getUnpl();
            long cookieUnplMaxage = getCookieUnplMaxage();
            String text22 = "";
            if (TextUtils.isEmpty(unpl)) {
                message = "unpl is empty";
                text2 = "";
            } else {
                try {
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                    simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
                    String text3 = simpleDateFormat.format(new Date(System.currentTimeMillis() + cookieUnplMaxage));
                    try {
                        text2 = String.format("unpl=%s;path=/;domain=.jd.com;expires=%s", URLEncoder.encode(unpl, "UTF-8"), text3);
                        try {
                            OpenLinkTimeManager.getInstance().addExtraTiming("UnionSetCookieStart", System.currentTimeMillis());
                            CookieManager.getInstance().setCookie(".jd.com", text2);
                            CookieManager.getInstance().flush();
                            OpenLinkTimeManager.getInstance().addExtraTiming("UnionSetCookieEnd", System.currentTimeMillis());
                            message = "";
                            text22 = text3;
                        } catch (Exception error11) {
                            error = error11;
                            text22 = text3;
                            message = error.getMessage();
                            flag = false;
                        }
                    } catch (Exception error12) {
                        error = error12;
                        text2 = "";
                    }
                } catch (Exception error13) {
                    error = error13;
                    text2 = "";
                }
                jDJSONObject.put("result", (Object) Boolean.valueOf(flag));
                jDJSONObject.put("unpl", (Object) unpl);
                jDJSONObject.put("maxAge", (Object) Long.valueOf(cookieUnplMaxage));
                jDJSONObject.put("expires", (Object) text22);
                jDJSONObject.put("cookie", (Object) text2);
                jDJSONObject.put("info", (Object) message);
            }
            flag = false;
            jDJSONObject.put("result", (Object) Boolean.valueOf(flag));
            jDJSONObject.put("unpl", (Object) unpl);
            jDJSONObject.put("maxAge", (Object) Long.valueOf(cookieUnplMaxage));
            jDJSONObject.put("expires", (Object) text22);
            jDJSONObject.put("cookie", (Object) text2);
            jDJSONObject.put("info", (Object) message);
        }
        JDUnionMtaUtils.sendData(JdSdk.getInstance().getApplicationContext(), EVENT_ID_UPDATEUNPL_TO_COOKIE, "", "", "", jDJSONObject.toJSONString(), "", "");
    }

    @Deprecated
    public static synchronized void initData(String text2, String text22, String text3) {
        initDataNew(text2, text22, text3, "");
    }

    public static synchronized void initDataNew(String text2, String text22, String text3, String text4) {
        initDataNew(text2, text22, text3, "", text4);
    }

    @Deprecated
    public static synchronized void initData(String text2, String text22, String text3, String text4) {
        initDataNew(text2, text22, text3, text4, "");
    }

    public static synchronized void initDataNew(String text2, String text22, String text3, String text4, String text5) {
        initDataNew(text2, text22, text3, text4, text5, true);
    }

    /* JADX WARN: Code duplicated, block: B:88:0x0260 A[Catch: all -> 0x0080, TryCatch #1 {all -> 0x0080, blocks: (B:4:0x0005, B:6:0x0009, B:10:0x008b, B:17:0x00aa, B:19:0x00b0, B:22:0x00bf, B:25:0x00d0, B:27:0x00df, B:29:0x00e3, B:31:0x0101, B:33:0x0105, B:34:0x0116, B:35:0x011e, B:38:0x012a, B:46:0x0144, B:51:0x0152, B:53:0x0164, B:54:0x017a, B:56:0x0180, B:58:0x0184, B:59:0x019a, B:60:0x01b0, B:62:0x01b8, B:66:0x01cc, B:68:0x01d8, B:70:0x01ec, B:71:0x01f7, B:73:0x01fd, B:75:0x0203, B:76:0x0218, B:79:0x0230, B:89:0x0265, B:91:0x0269, B:92:0x0295, B:94:0x02a5, B:96:0x02ab, B:98:0x02c5, B:101:0x02cc, B:86:0x025c, B:88:0x0260), top: B:108:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0269 A[Catch: all -> 0x0080, TryCatch #1 {all -> 0x0080, blocks: (B:4:0x0005, B:6:0x0009, B:10:0x008b, B:17:0x00aa, B:19:0x00b0, B:22:0x00bf, B:25:0x00d0, B:27:0x00df, B:29:0x00e3, B:31:0x0101, B:33:0x0105, B:34:0x0116, B:35:0x011e, B:38:0x012a, B:46:0x0144, B:51:0x0152, B:53:0x0164, B:54:0x017a, B:56:0x0180, B:58:0x0184, B:59:0x019a, B:60:0x01b0, B:62:0x01b8, B:66:0x01cc, B:68:0x01d8, B:70:0x01ec, B:71:0x01f7, B:73:0x01fd, B:75:0x0203, B:76:0x0218, B:79:0x0230, B:89:0x0265, B:91:0x0269, B:92:0x0295, B:94:0x02a5, B:96:0x02ab, B:98:0x02c5, B:101:0x02cc, B:86:0x025c, B:88:0x0260), top: B:108:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x02a5 A[Catch: all -> 0x0080, TryCatch #1 {all -> 0x0080, blocks: (B:4:0x0005, B:6:0x0009, B:10:0x008b, B:17:0x00aa, B:19:0x00b0, B:22:0x00bf, B:25:0x00d0, B:27:0x00df, B:29:0x00e3, B:31:0x0101, B:33:0x0105, B:34:0x0116, B:35:0x011e, B:38:0x012a, B:46:0x0144, B:51:0x0152, B:53:0x0164, B:54:0x017a, B:56:0x0180, B:58:0x0184, B:59:0x019a, B:60:0x01b0, B:62:0x01b8, B:66:0x01cc, B:68:0x01d8, B:70:0x01ec, B:71:0x01f7, B:73:0x01fd, B:75:0x0203, B:76:0x0218, B:79:0x0230, B:89:0x0265, B:91:0x0269, B:92:0x0295, B:94:0x02a5, B:96:0x02ab, B:98:0x02c5, B:101:0x02cc, B:86:0x025c, B:88:0x0260), top: B:108:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x02ab A[Catch: all -> 0x0080, TryCatch #1 {all -> 0x0080, blocks: (B:4:0x0005, B:6:0x0009, B:10:0x008b, B:17:0x00aa, B:19:0x00b0, B:22:0x00bf, B:25:0x00d0, B:27:0x00df, B:29:0x00e3, B:31:0x0101, B:33:0x0105, B:34:0x0116, B:35:0x011e, B:38:0x012a, B:46:0x0144, B:51:0x0152, B:53:0x0164, B:54:0x017a, B:56:0x0180, B:58:0x0184, B:59:0x019a, B:60:0x01b0, B:62:0x01b8, B:66:0x01cc, B:68:0x01d8, B:70:0x01ec, B:71:0x01f7, B:73:0x01fd, B:75:0x0203, B:76:0x0218, B:79:0x0230, B:89:0x0265, B:91:0x0269, B:92:0x0295, B:94:0x02a5, B:96:0x02ab, B:98:0x02c5, B:101:0x02cc, B:86:0x025c, B:88:0x0260), top: B:108:0x0005 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:91:0x0269, please report this as an issue */
    public static synchronized void initDataNew(String text2, String text22, String text3, String text4, String text5, boolean flag) {
        String text6;
        String text7;
        String text8;
        boolean zIsEmpty;
        String text9;
        boolean zIsEmpty2;
        String text10;
        boolean zIsEmpty3;
        String text11;
        String text12;
        String text13;
        String text14;
        try {
            if (OKLog.D) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("init old data seSrc : ");
                text6 = text2;
                sb2.append(text6);
                OKLog.d(TAG, sb2.toString());
                StringBuilder sb3 = new StringBuilder();
                sb3.append("init old data siSrc : ");
                text7 = text22;
                sb3.append(text7);
                OKLog.d(TAG, sb3.toString());
                OKLog.d(TAG, "init old data skSrc : " + text3);
                StringBuilder sb4 = new StringBuilder();
                sb4.append("init old data m_paramSrc : ");
                text8 = text4;
                sb4.append(text8);
                OKLog.d(TAG, sb4.toString());
                OKLog.d(TAG, "init old data fromSrc : " + text5);
            } else {
                text6 = text2;
                text7 = text22;
                text8 = text4;
            }
            isNeedTooLongReport = false;
            isNeedADCReport = false;
            boolean zIsEmpty4 = TextUtils.isEmpty(text2);
            boolean zIsEmpty5 = TextUtils.isEmpty(text22);
            boolean zIsEmpty6 = TextUtils.isEmpty(text3);
            boolean zIsEmpty7 = TextUtils.isEmpty(text4);
            if (zIsEmpty4 && zIsEmpty5 && zIsEmpty6 && zIsEmpty7) {
                return;
            }
            String unpl = JDMtaUtils.getUnpl();
            if (zIsEmpty7) {
                zIsEmpty = zIsEmpty7;
                text9 = text8;
            } else {
                String strCheckMParamUnpl = checkMParamUnpl(text4);
                text9 = strCheckMParamUnpl;
                zIsEmpty = TextUtils.isEmpty(strCheckMParamUnpl);
            }
            if (zIsEmpty4) {
                zIsEmpty2 = zIsEmpty4;
                text10 = text6;
            } else {
                String strCheckSeUnpl = checkSeUnpl(text2);
                text10 = strCheckSeUnpl;
                zIsEmpty2 = TextUtils.isEmpty(strCheckSeUnpl);
            }
            if (zIsEmpty5) {
                zIsEmpty3 = zIsEmpty5;
                text11 = text7;
            } else {
                String strCheckSiUnpl = checkSiUnpl(text22);
                text11 = strCheckSiUnpl;
                zIsEmpty3 = TextUtils.isEmpty(strCheckSiUnpl);
            }
            if (isNeedTooLongReport) {
                reportUnplError(EVENT_ID_UNPL_TOO_LONG, text2, text22, text3, text4, text5);
                isNeedTooLongReport = false;
            }
            if (isNeedADCReport) {
                reportUnplError(EVENT_ID_UNPL_ADC, text2, text22, text3, text4, text5);
                isNeedADCReport = false;
            }
            SharedPreferences.Editor editorEdit = CommonBase.getJdSharedPreferences().edit();
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long value = jCurrentTimeMillis / 1000;
                if (zIsEmpty2) {
                    text13 = text10;
                } else {
                    text13 = text10;
                    try {
                        f37765se = text13;
                        editorEdit.putString(KEY_SE, text13);
                        editorEdit.putLong(KEY_JDVTIME, value);
                    } catch (Exception error11) {
                        error = error11;
                        text12 = text11;
                        text14 = text9;
                        if (OKLog.E) {
                            OKLog.e(TAG, error);
                        }
                        if (OKLog.D) {
                            OKLog.d(TAG, "init encode data se : " + text13);
                            OKLog.d(TAG, "init encode data si : " + text12);
                        }
                        editorEdit.apply();
                        JDMtaUtils.updateUnpl(text14, text13, text12);
                        if (!TextUtils.equals(JDMtaUtils.getUnpl(), unpl)) {
                            JDUnionWebviewDelegate.setUpdateUnplTag(true);
                            if (flag) {
                                updateUnplToCookie();
                            }
                        }
                    }
                }
                if (zIsEmpty3) {
                    text12 = text11;
                } else {
                    text12 = text11;
                    try {
                        f37766si = text12;
                        editorEdit.putString(KEY_SI, text12);
                    } catch (Exception error12) {
                        error = error12;
                        text14 = text9;
                        if (OKLog.E) {
                            OKLog.e(TAG, error);
                        }
                        if (OKLog.D) {
                            OKLog.d(TAG, "init encode data se : " + text13);
                            OKLog.d(TAG, "init encode data si : " + text12);
                        }
                        editorEdit.apply();
                        JDMtaUtils.updateUnpl(text14, text13, text12);
                        if (!TextUtils.equals(JDMtaUtils.getUnpl(), unpl)) {
                            JDUnionWebviewDelegate.setUpdateUnplTag(true);
                            if (flag) {
                                updateUnplToCookie();
                            }
                        }
                    }
                }
                if (!zIsEmpty6) {
                    f37767sk = text3;
                    JSONObject json2 = new JSONObject(text3);
                    String strOptString = json2.optString("source");
                    if (OKLog.D) {
                        OKLog.d(TAG, "initData === source : " + strOptString);
                    }
                    if (!TextUtils.isEmpty(strOptString)) {
                        if (OKLog.D) {
                            OKLog.d(TAG, "initData === currentTimestamp : " + jCurrentTimeMillis);
                        }
                        editorEdit.putString(KEY_TIMESTAMP, jCurrentTimeMillis + "");
                    }
                    boolean keplerParamEnable = getKeplerParamEnable();
                    if (OKLog.D) {
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append("initData === keplerparamEnable : ");
                        sb5.append(keplerParamEnable ? "true" : "false");
                        OKLog.d(TAG, sb5.toString());
                    }
                    if (keplerParamEnable) {
                        String strOptString2 = json2.optString("channel");
                        String strOptString3 = json2.optString("otherData");
                        String strOptString4 = TextUtils.isEmpty(strOptString3) ? "" : new JSONObject(strOptString3).optString("mopenbp5");
                        if (!TextUtils.isEmpty(strOptString) || !TextUtils.isEmpty(strOptString2)) {
                            editorEdit.putString(KEY_SOURCE, strOptString);
                            editorEdit.putString(KEY_CHANNEL, strOptString2);
                            editorEdit.putString(KEY_MOPENBP5, strOptString4);
                            editorEdit.putLong(KEY_BASETIME, value);
                        }
                    } else {
                        editorEdit.remove(KEY_SOURCE);
                        editorEdit.remove(KEY_CHANNEL);
                        editorEdit.remove(KEY_MOPENBP5);
                        editorEdit.remove(KEY_BASETIME);
                    }
                }
                if (zIsEmpty) {
                    text14 = text9;
                } else {
                    text14 = text9;
                    try {
                        m_param = text14;
                        editorEdit.putString(KEY_M_PARAM, text14);
                        String text15 = value + "";
                        m_paramTime = text15;
                        editorEdit.putString(KEY_M_PARAMTIME, text15);
                    } catch (Exception error13) {
                        error = error13;
                        if (OKLog.E) {
                            OKLog.e(TAG, error);
                        }
                    }
                }
            } catch (Exception error14) {
                error = error14;
                text12 = text11;
                text13 = text10;
            }
            if (OKLog.D) {
                OKLog.d(TAG, "init encode data se : " + text13);
                OKLog.d(TAG, "init encode data si : " + text12);
            }
            editorEdit.apply();
            JDMtaUtils.updateUnpl(text14, text13, text12);
            if (!TextUtils.equals(JDMtaUtils.getUnpl(), unpl)) {
                JDUnionWebviewDelegate.setUpdateUnplTag(true);
                if (flag && (!TextUtils.equals(JDMobileConfig.getInstance().getConfig("JingdongUnion", "unionSdkABTest", "useUnionSdk", "1"), "1") || !cpsUnplSwitch())) {
                    updateUnplToCookie();
                }
            }
        } catch (Throwable error2) {
            throw error2;
        }
    }
}
