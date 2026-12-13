package com.jingdong.common.utils;

import android.text.TextUtils;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONObject;
import com.jd.lib.message.common.MsgLibUtils;
import com.jd.lib.message.messagecenter3.floors.tn.TNUtil;
import com.jd.lib.message.messagecenter3.utils.TestLog;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.login.LoginUserBase;
import com.jingdong.common.messagecenter.model.AbtestResult;
import com.jingdong.common.messagecenter.model.HeadTabConfig;
import com.jingdong.common.messagepop.TaroConfig;
import com.jingdong.common.model.datetime.JDDateTimePickerDialog;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.jdsdk.utils.Md5Encrypt;
import com.jingdong.jdsdk.utils.SharedPreferencesUtil;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.sdk.utils.PackageInfoUtil;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/common/utils/MSGWithDDUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`lastBarHeight`。
 *
 * <h3>成员方法（93 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>accountListEnable</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getAccountListEnable</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getCreateLsResourceAbtestResult</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getCreateMsgRedPointAbtestResult</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getCsFilterAbtestResult</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getDDStationWindowKey</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getFeedHeightTestAbtestResult</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getFeedStickyBottomAbtestResult</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getFirstLevelABTestFlag</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getFunctionExecutionCountToday</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getHeadTabAbtestResult</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getHeadTabConfig</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>getIsNewVersion</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>getIsPullStationCallback</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>getIsPullStationRecord</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>getMSGSOUND</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>getMcTnConfig</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>getMcTnConfigMap</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>getMcTnConfigMap2</code></td><td>0</td></tr>
 * <tr><td>20</td><td>public</td><td><code>getMergeReminderTabAbtestResult</code></td><td>0</td></tr>
 * <tr><td>21</td><td>public</td><td><code>getMsgShakeSwitch</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>getMsgVersion</code></td><td>0</td></tr>
 * <tr><td>23</td><td>public</td><td><code>getNotifyAbBuriedStr</code></td><td>0</td></tr>
 * <tr><td>24</td><td>public</td><td><code>getPinValue</code></td><td>0</td></tr>
 * <tr><td>25</td><td>public</td><td><code>getPopMainSwitch</code></td><td>0</td></tr>
 * <tr><td>26</td><td>public</td><td><code>getPopSwitchs</code></td><td>0</td></tr>
 * <tr><td>27</td><td>public</td><td><code>getPromotionWidgetClickBuriedStr</code></td><td>0</td></tr>
 * <tr><td>28</td><td>public</td><td><code>getPromotionWidgetClickTest</code></td><td>0</td></tr>
 * <tr><td>29</td><td>public</td><td><code>getPromotionWidgetPvBuriedStr</code></td><td>0</td></tr>
 * <tr><td>30</td><td>public</td><td><code>getPromotionWidgetPvTest</code></td><td>0</td></tr>
 * <tr><td>31</td><td>public</td><td><code>getPromotionWidgetUserFlag</code></td><td>0</td></tr>
 * <tr><td>32</td><td>public</td><td><code>getServiceNumAbtestResult</code></td><td>0</td></tr>
 * <tr><td>33</td><td>public</td><td><code>getSettingABTest</code></td><td>0</td></tr>
 * <tr><td>34</td><td>public</td><td><code>getShowCsFilterAbtestResult</code></td><td>0</td></tr>
 * <tr><td>35</td><td>public</td><td><code>getStationPullDelayTime</code></td><td>0</td></tr>
 * <tr><td>36</td><td>public</td><td><code>getStationPullPeriod</code></td><td>0</td></tr>
 * <tr><td>37</td><td>public</td><td><code>getTaroConfigFromJson</code></td><td>2</td></tr>
 * <tr><td>38</td><td>public</td><td><code>getTaroConfigFromStr</code></td><td>1</td></tr>
 * <tr><td>39</td><td>public</td><td><code>getThreeDaySplitAbtestResult</code></td><td>0</td></tr>
 * <tr><td>40</td><td>public</td><td><code>getTnConfig</code></td><td>1</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 53 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class MSGWithDDUtil {
    private static final String ACCOUNT_LIST_ENABLE = "AccountListEnable";
    private static final String DD_SERVICE_ENABLE = "dd_service_enable";
    private static final String DD_STATION_WINDOW = "dd_station_window";
    private static final String FIRST_LEVEL_ABT_TEST_FLAG = "v900FirstLevelABTestFlag";
    private static final String FUNCTION_EXECUTION_COUNT_PREFIX = "function_execution_count_";
    private static final String HOME_PUSH_GUIDE_DIALOG_REQUEST_TIME = "HOME_PUSH_GUIDE_DIALOG_REQUEST_TIME";
    private static final String HOME_PUSH_GUIDE_DIALOG_SHOW_VERSION = "home_push_guide_dialog_show_versionn";
    private static final String IS_MESSAGE_NEW_VER = "isNewPageV1222";
    private static final String IS_PULL_STATION_CALL_BACK = "isPullStationCallback";
    private static final String IS_PULL_STATION_RECORD = "isPullStationRecord";
    private static final String IS_SHOW_PUSH_DIALOG = "isShowPushDialog";
    private static final String MESSAGE_TN_CONFIG = "MESSAGE_TN_CONFIG";
    private static final String MESSAGE_TN_CONFIG2 = "MESSAGE_TN_CONFIG2";
    private static final String MSG_NOTICE_VERSION = "msgNoticeVersion";
    private static final String MSG_POP_MAIN_SWITCH = "popMainSwitch";
    private static final String MSG_POP_SWITCHES = "popSwitches";
    private static final String MSG_RING_ENABLE = "msg_ring_enable";
    private static final String MSG_SHAKE_SWITCH = "msg_shake_switch";
    private static final String MSG_SOUND_SWITCH = "msg_sound_switch";
    private static final String NOTIFY_AB_BURIED_STR = "NOTIFY_AB_BURIED_STR";
    private static final String SETTING_AB_TEST = "SETTING_AB_TEST";
    private static final String STATION_PULL_DELAY_TIME = "stationPullDelayTime";
    private static final String STATION_PULL_PERIOD = "stationPullPeriod";
    public static int lastBarHeight;

    private static boolean accountListEnable(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return false;
        }
        return "1".equals(text2);
    }

    public static boolean getAccountListEnable() {
        return SharedPreferencesUtil.getBoolean(ACCOUNT_LIST_ENABLE, false);
    }

    public static AbtestResult getCreateLsResourceAbtestResult() {
        return AbtestResult.parseObject(SharedPreferencesUtil.getString("createLsResource", ""));
    }

    public static AbtestResult getCreateMsgRedPointAbtestResult() {
        return AbtestResult.parseObject(SharedPreferencesUtil.getString("createMsgRedPoint", ""));
    }

    public static AbtestResult getCsFilterAbtestResult() {
        return AbtestResult.parseObject(SharedPreferencesUtil.getString("csFilter", ""));
    }

    public static boolean getDDStationWindowKey() {
        return SharedPreferencesUtil.getBoolean(DD_STATION_WINDOW + getPinValue(), true);
    }

    public static AbtestResult getFeedHeightTestAbtestResult() {
        return AbtestResult.parseObject(SharedPreferencesUtil.getString("feedHeightTest", ""));
    }

    public static AbtestResult getFeedStickyBottomAbtestResult() {
        return AbtestResult.parseObject(SharedPreferencesUtil.getString("feedStickyBottom", ""));
    }

    public static String getFirstLevelABTestFlag() {
        return SharedPreferencesUtil.getString(FIRST_LEVEL_ABT_TEST_FLAG, "");
    }

    public static int getFunctionExecutionCountToday(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return 0;
        }
        JDJSONObject object = JDJSON.parseObject(SharedPreferencesUtil.getString(FUNCTION_EXECUTION_COUNT_PREFIX + text2, TNConstants.EMPTY_JSON_STR));
        if (object == null || !new SimpleDateFormat("yyyy-MM-dd").format(new Date()).equals(object.optString(JDDateTimePickerDialog.SELECT_DATE_MODE))) {
            return 0;
        }
        return object.optInt("count", 0);
    }

    public static AbtestResult getHeadTabAbtestResult() {
        return AbtestResult.parseObject(SharedPreferencesUtil.getString("headTabStyle", ""));
    }

    public static HeadTabConfig getHeadTabConfig() {
        return (HeadTabConfig) MsgLibUtils.parseObject(SharedPreferencesUtil.getString("headTabConfig", ""), HeadTabConfig.class);
    }

    public static String getIsNewVersion() {
        return SharedPreferencesUtil.getString(IS_MESSAGE_NEW_VER, "1");
    }

    public static String getIsPullStationCallback() {
        return SharedPreferencesUtil.getString(IS_PULL_STATION_CALL_BACK, "");
    }

    public static String getIsPullStationRecord() {
        return SharedPreferencesUtil.getString(IS_PULL_STATION_RECORD, "");
    }

    public static boolean getMSGSOUND() {
        return SharedPreferencesUtil.getBoolean(MSG_SOUND_SWITCH + getPinValue(), true);
    }

    public static TaroConfig getMcTnConfig(String text2) {
        String text22;
        Map<String, JDJSONObject> mcTnConfigMap = getMcTnConfigMap();
        if (mcTnConfigMap != null && mcTnConfigMap.containsKey(text2)) {
            JDJSONObject jDJSONObject = mcTnConfigMap.get(text2);
            if (jDJSONObject != null) {
                TaroConfig taroConfig = (TaroConfig) MsgLibUtils.parseObject(jDJSONObject.toJSONString(), TaroConfig.class);
                if (taroConfig != null) {
                    if (taroConfig.isValid()) {
                        return taroConfig;
                    }
                    HashMap map = new HashMap();
                    map.put("moduleType", "message_center");
                    map.put("taroStyle", text2);
                    map.put("msgTpId", text2);
                    map.put("errMsg", "模版数据缺失");
                    MessagePerformReporter.reportTnMonitorFindFailMsg(map, taroConfig);
                }
            } else {
                HashMap map2 = new HashMap();
                map2.put("moduleType", "message_center");
                map2.put("taroStyle", text2);
                map2.put("msgTpId", text2);
                map2.put("errMsg", "未找到tn模版数据");
                MessagePerformReporter.reportTnMonitorFindFailMsg(map2, null);
            }
        }
        String text3 = "clear_title";
        if ("clear_title".equals(text2)) {
            text22 = "{\"md5\":\"d013768de8bcbf0df47256bc78004039\",\"module\":\"message\",\"templateId\":\"taroNative:message-system@tn-message-template@message_center_top_area@15.6.0\",\"url\":\"https://storage.jd.com/mpaas2-public/product/921968828/message_center_top_area/taroNative-message_center_top_area-20260915165505554.zip\"}";
        } else {
            text3 = "upper_right_pop_view";
            if (!"upper_right_pop_view".equals(text2)) {
                return null;
            }
            text22 = "{\"md5\":\"1d26c3d16594ce7dbdd5b23605d7e5b2\",\"module\":\"message\",\"templateId\":\"taroNative:message-system@tn-message-template@message_top_pop_view@15.2.0\",\"url\":\"https://storage.jd.com/mpaas2-public/product/197819097/message_top_pop_view/taroNative-message_top_pop_view-20251226212213530.zip\"}";
        }
        return (TaroConfig) MsgLibUtils.parseObject(JDMobileConfig.getInstance().getConfig("JDMessage", "settingConfig", text3, text22), TaroConfig.class);
    }

    public static Map<String, JDJSONObject> getMcTnConfigMap() {
        return (Map) MsgLibUtils.parseObject(SharedPreferencesUtil.getString(MESSAGE_TN_CONFIG2, ""), Map.class);
    }

    public static Map<String, TaroConfig> getMcTnConfigMap2() {
        try {
            return getTaroConfigFromStr(SharedPreferencesUtil.getString(MESSAGE_TN_CONFIG2, ""));
        } catch (Exception unused) {
            return null;
        }
    }

    public static AbtestResult getMergeReminderTabAbtestResult() {
        return AbtestResult.parseObject(SharedPreferencesUtil.getString("mergeReminderTab", ""));
    }

    public static boolean getMsgShakeSwitch() {
        return SharedPreferencesUtil.getBoolean(MSG_SHAKE_SWITCH + getPinValue(), true);
    }

    public static String getMsgVersion() {
        return SharedPreferencesUtil.getString(MSG_NOTICE_VERSION, "");
    }

    public static String getNotifyAbBuriedStr() {
        return SharedPreferencesUtil.getString(NOTIFY_AB_BURIED_STR, "");
    }

    public static String getPinValue() {
        String userPin = LoginUserBase.getUserPin();
        return TextUtils.isEmpty(userPin) ? "" : Md5Encrypt.md5(userPin);
    }

    public static boolean getPopMainSwitch() {
        return SharedPreferencesUtil.getBoolean(MSG_POP_MAIN_SWITCH, false);
    }

    public static String getPopSwitchs() {
        return SharedPreferencesUtil.getString(MSG_POP_SWITCHES, "");
    }

    public static String getPromotionWidgetClickBuriedStr() {
        return SharedPreferencesUtil.getString("promotionWidgetClickBuriedStr", "");
    }

    public static int getPromotionWidgetClickTest() {
        return SharedPreferencesUtil.getInt("promotionWidgetClickTest", 3);
    }

    public static String getPromotionWidgetPvBuriedStr() {
        return SharedPreferencesUtil.getString("promotionWidgetPvBuriedStr", "");
    }

    public static int getPromotionWidgetPvTest() {
        return SharedPreferencesUtil.getInt("promotionWidgetPvTest", 9);
    }

    public static int getPromotionWidgetUserFlag() {
        return SharedPreferencesUtil.getInt("promotionWidgetUserFlag", 0);
    }

    public static AbtestResult getServiceNumAbtestResult() {
        return AbtestResult.parseObject(SharedPreferencesUtil.getString("serviceNum", ""));
    }

    public static String getSettingABTest() {
        return SharedPreferencesUtil.getString(SETTING_AB_TEST, "0");
    }

    public static AbtestResult getShowCsFilterAbtestResult() {
        return AbtestResult.parseObject(SharedPreferencesUtil.getString("showCsFilter", ""));
    }

    public static String getStationPullDelayTime() {
        return SharedPreferencesUtil.getString(STATION_PULL_DELAY_TIME, "");
    }

    public static int getStationPullPeriod() {
        return SharedPreferencesUtil.getInt(STATION_PULL_PERIOD, 4);
    }

    public static Map<String, TaroConfig> getTaroConfigFromJson(Map<String, JDJSONObject> map) {
        if (map == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        for (Map.Entry<String, JDJSONObject> entry : map.entrySet()) {
            if (entry.getValue() != null) {
                map2.put(entry.getKey(), (TaroConfig) MsgLibUtils.parseObject(entry.getValue().toJSONString(), TaroConfig.class));
            }
        }
        return map2;
    }

    public static Map<String, TaroConfig> getTaroConfigFromStr(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return null;
        }
        return getTaroConfigFromJson((Map) JDJSON.parseObject(text2, Map.class));
    }

    public static AbtestResult getThreeDaySplitAbtestResult() {
        return AbtestResult.parseObject(SharedPreferencesUtil.getString("threeDaySplit", ""));
    }

    public static TaroConfig getTnConfig(int index) {
        String text2;
        Map<String, JDJSONObject> tnConfigMap = getTnConfigMap();
        String strValueOf = String.valueOf(index);
        if (tnConfigMap == null || !tnConfigMap.containsKey(strValueOf)) {
            HashMap map = new HashMap();
            map.put("moduleType", "message_center");
            map.put("taroStyle", String.valueOf(index));
            map.put("msgTpId", String.valueOf(index));
            if (tnConfigMap == null) {
                text2 = "tnConfigMap为null";
            } else {
                text2 = "tnConfigMap没有" + index;
            }
            map.put("errMsg", text2);
            MessagePerformReporter.reportTnMonitorFindFailMsg(map, null);
        } else {
            JDJSONObject jDJSONObject = tnConfigMap.get(strValueOf);
            if (jDJSONObject != null) {
                TaroConfig taroConfig = (TaroConfig) MsgLibUtils.parseObject(jDJSONObject.toJSONString(), TaroConfig.class);
                if (taroConfig != null) {
                    if (taroConfig.isValid()) {
                        HashMap map2 = new HashMap();
                        map2.put("moduleType", "message_center");
                        map2.put("taroStyle", String.valueOf(index));
                        map2.put("msgTpId", String.valueOf(index));
                        MessagePerformReporter.reportTnMonitorFindSuccessMsg(map2, taroConfig);
                        return taroConfig;
                    }
                    HashMap map3 = new HashMap();
                    map3.put("moduleType", "message_center");
                    map3.put("taroStyle", String.valueOf(index));
                    map3.put("msgTpId", String.valueOf(index));
                    map3.put("errMsg", "模版数据缺失");
                    MessagePerformReporter.reportTnMonitorFindFailMsg(map3, taroConfig);
                }
            } else {
                HashMap map4 = new HashMap();
                map4.put("moduleType", "message_center");
                map4.put("taroStyle", String.valueOf(index));
                map4.put("msgTpId", String.valueOf(index));
                map4.put("errMsg", "未找到tn模版数据");
                MessagePerformReporter.reportTnMonitorFindFailMsg(map4, null);
            }
        }
        return null;
    }

    public static Map<String, JDJSONObject> getTnConfigMap() {
        return (Map) MsgLibUtils.parseObject(SharedPreferencesUtil.getString(MESSAGE_TN_CONFIG, ""), Map.class);
    }

    public static Map<String, TaroConfig> getTnConfigMap2() {
        try {
            return getTaroConfigFromStr(SharedPreferencesUtil.getString(MESSAGE_TN_CONFIG, ""));
        } catch (Exception unused) {
            return null;
        }
    }

    public static AbtestResult getTriggerTimeXAbtestResult() {
        return AbtestResult.parseObject(SharedPreferencesUtil.getString("redpointTime", ""));
    }

    public static AbtestResult getViVoAuthAbtestResult() {
        return AbtestResult.parseObject(SharedPreferencesUtil.getString("vivoAuth", ""));
    }

    public static void homePushGuideDialogRequest() {
        JDJSONObject object = JDJSON.parseObject(SharedPreferencesUtil.getString(HOME_PUSH_GUIDE_DIALOG_REQUEST_TIME, TNConstants.EMPTY_JSON_STR));
        if (object == null) {
            object = new JDJSONObject();
        }
        String text2 = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        String strOptString = object.optString(JDDateTimePickerDialog.SELECT_DATE_MODE);
        int iOptInt = object.optInt("num");
        if (!text2.equals(strOptString)) {
            object.put(JDDateTimePickerDialog.SELECT_DATE_MODE, (Object) text2);
            iOptInt = 0;
        }
        object.put("num", (Object) Integer.valueOf(iOptInt + 1));
        SharedPreferencesUtil.putString(HOME_PUSH_GUIDE_DIALOG_REQUEST_TIME, object.toJSONString());
    }

    public static void homePushGuideDialogShow() {
        JDJSONObject object = JDJSON.parseObject(SharedPreferencesUtil.getString(HOME_PUSH_GUIDE_DIALOG_SHOW_VERSION, TNConstants.EMPTY_JSON_STR));
        if (object == null) {
            object = new JDJSONObject();
        }
        String versionName = PackageInfoUtil.getVersionName(JdSdk.getInstance().getApplication());
        String strOptString = object.optString("ver");
        int iOptInt = object.optInt("num");
        if (!versionName.equals(strOptString)) {
            object.put("ver", (Object) versionName);
            iOptInt = 0;
        }
        object.put("num", (Object) Integer.valueOf(iOptInt + 1));
        SharedPreferencesUtil.putString(HOME_PUSH_GUIDE_DIALOG_SHOW_VERSION, object.toJSONString());
    }

    public static void incrementFunctionExecutionCount(String text2) {
        incrementFunctionExecutionCount(text2, 1);
    }

    public static boolean isHomePushGuiDialogCanRequest() {
        JDJSONObject object = JDJSON.parseObject(SharedPreferencesUtil.getString(HOME_PUSH_GUIDE_DIALOG_REQUEST_TIME, TNConstants.EMPTY_JSON_STR));
        String config = JDMobileConfig.getInstance().getConfig("JDMessage", "pushdialog", "pushDialogHomeRequestTimeThreshold", "2");
        if ("0".equals(config)) {
            return false;
        }
        if (object != null) {
            return "-1".equals(config) || !new SimpleDateFormat("yyyy-MM-dd").format(new Date()).equals(object.optString(JDDateTimePickerDialog.SELECT_DATE_MODE)) || object.optInt("num") < Integer.parseInt(config);
        }
        return true;
    }

    public static boolean isHomePushGuiDialogCanShow() {
        JDJSONObject object = JDJSON.parseObject(SharedPreferencesUtil.getString(HOME_PUSH_GUIDE_DIALOG_SHOW_VERSION, TNConstants.EMPTY_JSON_STR));
        String config = JDMobileConfig.getInstance().getConfig("JDMessage", "pushdialog", "pushDialogHomeThreshold", "1");
        if ("0".equals(config)) {
            return false;
        }
        if (object != null) {
            return "-1".equals(config) || !PackageInfoUtil.getVersionName(JdSdk.getInstance().getApplication()).equals(object.optString("ver")) || object.optInt("num") < Integer.parseInt(config);
        }
        return true;
    }

    public static void putAccountListEnable(String text2) {
        SharedPreferencesUtil.putBoolean(ACCOUNT_LIST_ENABLE, accountListEnable(text2));
    }

    public static void putCreateLsResourceAbtestResult(String text2) {
        if (text2 != null) {
            try {
                SharedPreferencesUtil.putString("createLsResource", text2);
            } catch (Exception unused) {
            }
        }
    }

    public static void putCreateMsgRedPointAbtestResult(String text2) {
        if (text2 != null) {
            try {
                SharedPreferencesUtil.putString("createMsgRedPoint", text2);
            } catch (Exception unused) {
            }
        }
    }

    public static void putCsFilterAbtestResult(String text2) {
        if (text2 != null) {
            try {
                SharedPreferencesUtil.putString("csFilter", text2);
            } catch (Exception unused) {
            }
        }
    }

    public static void putDDServiceEnable(int index) {
        SharedPreferencesUtil.putInt(DD_SERVICE_ENABLE, index);
    }

    public static void putDDStationWindowKey(boolean flag) {
        SharedPreferencesUtil.putBoolean(DD_STATION_WINDOW + getPinValue(), flag);
    }

    public static void putFeedHeightTestAbtestResult(String text2) {
        if (text2 != null) {
            try {
                SharedPreferencesUtil.putString("feedHeightTest", text2);
            } catch (Exception unused) {
            }
        }
    }

    public static void putFeedStickyBottomAbtestResult(String text2) {
        if (text2 != null) {
            try {
                SharedPreferencesUtil.putString("feedStickyBottom", text2);
            } catch (Exception unused) {
            }
        }
    }

    public static void putFirstLevelABTestFlag(String text2) {
        SharedPreferencesUtil.putString(FIRST_LEVEL_ABT_TEST_FLAG, text2);
    }

    public static void putHeadTabAbtestResult(String text2) {
        if (text2 != null) {
            try {
                SharedPreferencesUtil.putString("headTabStyle", text2);
            } catch (Exception unused) {
            }
        }
    }

    public static void putHeadTabConfig(JDJSONObject jDJSONObject) {
        if (jDJSONObject != null) {
            try {
                SharedPreferencesUtil.putString("headTabConfig", jDJSONObject.toString());
            } catch (Exception unused) {
            }
        }
    }

    public static void putIsNewVersion(String text2) {
        SharedPreferencesUtil.putString(IS_MESSAGE_NEW_VER, text2);
    }

    public static void putIsPullStationCallback(String text2) {
        SharedPreferencesUtil.putString(IS_PULL_STATION_CALL_BACK, text2);
    }

    public static void putIsPullStationRecord(String text2) {
        SharedPreferencesUtil.putString(IS_PULL_STATION_RECORD, text2);
    }

    public static void putMSGRINGEnable(int index) {
        SharedPreferencesUtil.putBoolean(MSG_RING_ENABLE, index == 1);
    }

    public static void putMSGSOUND(boolean flag) {
        SharedPreferencesUtil.putBoolean(MSG_SOUND_SWITCH + getPinValue(), flag);
    }

    public static void putMcTnConfigMap(String text2) {
        if (text2 != null) {
            SharedPreferencesUtil.putString(MESSAGE_TN_CONFIG2, text2);
        }
    }

    public static void putMcTnConfigMapDiff(String text2) {
        if (text2 != null) {
            if (OKLog.D) {
                TestLog.log("putMcTnConfigMapDiff " + text2);
            }
            Map<String, TaroConfig> mcTnConfigMap2 = getMcTnConfigMap2();
            if (mcTnConfigMap2 == null || mcTnConfigMap2.isEmpty()) {
                TestLog.log("oldMap没数据，直接保存");
            } else {
                if (OKLog.D) {
                    TestLog.log("oldMap = " + JDJSON.toJSONString(mcTnConfigMap2));
                }
                Map<String, TaroConfig> taroConfigFromStr = getTaroConfigFromStr(text2);
                if (taroConfigFromStr == null || taroConfigFromStr.isEmpty()) {
                    return;
                }
                if (!TNUtil.mergeTaroConfig(taroConfigFromStr, mcTnConfigMap2)) {
                    TestLog.log("oldMap没有merge，不需要保存");
                    return;
                }
                if (OKLog.D) {
                    TestLog.log("oldMap merge完 = " + JDJSON.toJSONString(mcTnConfigMap2));
                }
                text2 = JDJSON.toJSONString(mcTnConfigMap2);
            }
            SharedPreferencesUtil.putString(MESSAGE_TN_CONFIG2, text2);
        }
    }

    public static void putMergeReminderTabAbtestResult(String text2) {
        if (text2 != null) {
            try {
                SharedPreferencesUtil.putString("mergeReminderTab", text2);
            } catch (Exception unused) {
            }
        }
    }

    public static void putMergeReminderTabIntoHttpSetting(HttpSetting httpSetting) {
        AbtestResult mergeReminderTabAbtestResult;
        HashMap<String, String> map;
        if (httpSetting == null || (mergeReminderTabAbtestResult = getMergeReminderTabAbtestResult()) == null || (map = mergeReminderTabAbtestResult.result) == null || !map.containsKey("isMergeReminder")) {
            return;
        }
        httpSetting.putJsonParam("isMergeReminder", mergeReminderTabAbtestResult.result.get("isMergeReminder"));
    }

    public static void putMsgShakeSwith(boolean flag) {
        SharedPreferencesUtil.putBoolean(MSG_SHAKE_SWITCH + getPinValue(), flag);
    }

    public static void putMsgVersion(String text2) {
        SharedPreferencesUtil.putString(MSG_NOTICE_VERSION, text2);
    }

    public static void putNotifyAbBuriedStr(String text2) {
        SharedPreferencesUtil.putString(NOTIFY_AB_BURIED_STR, text2);
    }

    public static void putPopMainSwitch(boolean flag) {
        SharedPreferencesUtil.putBoolean(MSG_POP_MAIN_SWITCH, flag);
    }

    public static void putPopSwitches(String text2) {
        SharedPreferencesUtil.putString(MSG_POP_SWITCHES, text2);
    }

    public static void putPromotionWidgetClickBuriedStr(String text2) {
        SharedPreferencesUtil.putString("promotionWidgetClickBuriedStr", text2);
    }

    public static void putPromotionWidgetClickTest(int index) {
        SharedPreferencesUtil.putInt("promotionWidgetClickTest", index);
    }

    public static void putPromotionWidgetPvBuriedStr(String text2) {
        SharedPreferencesUtil.putString("promotionWidgetPvBuriedStr", text2);
    }

    public static void putPromotionWidgetPvTest(int index) {
        SharedPreferencesUtil.putInt("promotionWidgetPvTest", index);
    }

    public static void putPromotionWidgetUserFlag(int index) {
        SharedPreferencesUtil.putInt("promotionWidgetUserFlag", index);
    }

    public static void putServiceNumAbtestResult(String text2) {
        if (text2 != null) {
            try {
                SharedPreferencesUtil.putString("serviceNum", text2);
            } catch (Exception unused) {
            }
        }
    }

    public static void putSettingABTest(String text2) {
        SharedPreferencesUtil.putString(SETTING_AB_TEST, text2);
    }

    public static void putShowCsFilterAbtestResult(String text2) {
        if (text2 != null) {
            try {
                SharedPreferencesUtil.putString("showCsFilter", text2);
            } catch (Exception unused) {
            }
        }
    }

    public static void putStationPullDelayTime(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        try {
            SharedPreferencesUtil.putString(STATION_PULL_DELAY_TIME, text2);
        } catch (NumberFormatException error11) {
            error11.printStackTrace();
        }
    }

    public static void putStationPullPeriod(String text2) {
        if (TextUtils.isEmpty(text2)) {
            SharedPreferencesUtil.putInt(STATION_PULL_PERIOD, 4);
            return;
        }
        try {
            SharedPreferencesUtil.putInt(STATION_PULL_PERIOD, Integer.parseInt(text2));
        } catch (NumberFormatException error11) {
            error11.printStackTrace();
        }
    }

    public static void putThreeDaySplitAbtestResult(String text2) {
        if (text2 != null) {
            try {
                SharedPreferencesUtil.putString("threeDaySplit", text2);
            } catch (Exception unused) {
            }
        }
    }

    public static void putTnConfigMap(String text2) {
        if (text2 != null) {
            SharedPreferencesUtil.putString(MESSAGE_TN_CONFIG, text2);
        }
    }

    public static void putTnConfigMapDiff(String text2) {
        if (text2 != null) {
            if (OKLog.D) {
                TestLog.log("putTnConfigMapDiff " + text2);
            }
            Map<String, TaroConfig> tnConfigMap2 = getTnConfigMap2();
            if (tnConfigMap2 == null || tnConfigMap2.isEmpty()) {
                TestLog.log("oldMap没数据，直接保存");
            } else {
                if (OKLog.D) {
                    TestLog.log("oldMap = " + JDJSON.toJSONString(tnConfigMap2));
                }
                Map<String, TaroConfig> taroConfigFromStr = getTaroConfigFromStr(text2);
                if (taroConfigFromStr == null || taroConfigFromStr.isEmpty()) {
                    return;
                }
                if (!TNUtil.mergeTaroConfig(taroConfigFromStr, tnConfigMap2)) {
                    TestLog.log("oldMap没有merge，不需要保存");
                    return;
                }
                if (OKLog.D) {
                    TestLog.log("oldMap merge完 = " + JDJSON.toJSONString(tnConfigMap2));
                }
                text2 = JDJSON.toJSONString(tnConfigMap2);
            }
            SharedPreferencesUtil.putString(MESSAGE_TN_CONFIG, text2);
        }
    }

    public static void putTriggerTimeXAbtestResult(String text2) {
        if (text2 != null) {
            try {
                SharedPreferencesUtil.putString("redpointTime", text2);
            } catch (Exception unused) {
            }
        }
    }

    public static void putVivoAuthAbtestResult(String text2) {
        SharedPreferencesUtil.putString("vivoAuth", String.valueOf(text2));
    }

    public static TaroConfig getTnConfig(String text2) {
        String text22;
        Map<String, JDJSONObject> tnConfigMap = getTnConfigMap();
        if (tnConfigMap == null || !tnConfigMap.containsKey(text2)) {
            HashMap map = new HashMap();
            map.put("moduleType", "message_center");
            map.put("taroStyle", text2);
            map.put("msgTpId", text2);
            if (tnConfigMap == null) {
                text22 = "tnConfigMap为null";
            } else {
                text22 = "tnConfigMap没有" + text2;
            }
            map.put("errMsg", text22);
            MessagePerformReporter.reportTnMonitorFindFailMsg(map, null);
        } else {
            JDJSONObject jDJSONObject = tnConfigMap.get(text2);
            if (jDJSONObject != null) {
                TaroConfig taroConfig = (TaroConfig) MsgLibUtils.parseObject(jDJSONObject.toJSONString(), TaroConfig.class);
                if (taroConfig != null) {
                    if (taroConfig.isValid()) {
                        return taroConfig;
                    }
                    HashMap map2 = new HashMap();
                    map2.put("moduleType", "message_center");
                    map2.put("taroStyle", text2);
                    map2.put("msgTpId", text2);
                    map2.put("errMsg", "模版数据缺失");
                    MessagePerformReporter.reportTnMonitorFindFailMsg(map2, taroConfig);
                }
            } else {
                HashMap map3 = new HashMap();
                map3.put("moduleType", "message_center");
                map3.put("taroStyle", text2);
                map3.put("msgTpId", text2);
                map3.put("errMsg", "未找到tn模版数据");
                MessagePerformReporter.reportTnMonitorFindFailMsg(map3, null);
            }
        }
        return null;
    }

    public static void incrementFunctionExecutionCount(String text2, int index) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        if (index <= 0) {
            index = 1;
        }
        String text22 = FUNCTION_EXECUTION_COUNT_PREFIX + text2;
        JDJSONObject object = JDJSON.parseObject(SharedPreferencesUtil.getString(text22, TNConstants.EMPTY_JSON_STR));
        if (object == null) {
            object = new JDJSONObject();
        }
        String text3 = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        String strOptString = object.optString(JDDateTimePickerDialog.SELECT_DATE_MODE);
        int index12 = 0;
        int iOptInt = object.optInt("count", 0);
        if (text3.equals(strOptString)) {
            index12 = iOptInt;
        } else {
            object.put(JDDateTimePickerDialog.SELECT_DATE_MODE, (Object) text3);
        }
        if (index12 < 100) {
            object.put("count", (Object) Integer.valueOf(index12 + index));
            SharedPreferencesUtil.putString(text22, object.toJSONString());
        }
    }

    public static void putHeadTabConfig(HeadTabConfig headTabConfig) {
        if (headTabConfig != null) {
            try {
                SharedPreferencesUtil.putString("headTabConfig", MsgLibUtils.toJSONString(headTabConfig));
            } catch (Exception unused) {
            }
        }
    }

    public static void putHeadTabConfig(String text2) {
        if (text2 != null) {
            try {
                SharedPreferencesUtil.putString("headTabConfig", text2);
            } catch (Exception unused) {
            }
        }
    }
}
