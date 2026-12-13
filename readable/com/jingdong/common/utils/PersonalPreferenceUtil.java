package com.jingdong.common.utils;

import android.content.SharedPreferences;
import com.jingdong.common.ExtendTextViewUtils;
import com.jingdong.common.entity.DesCommonUtils;
import com.jingdong.common.login.LoginUserBase;
import com.jingdong.corelib.utils.Log;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.network.toolbox.ExceptionReporter;
import com.jingdong.jdsdk.utils.SharedPreferencesUtil;

/**
 * 逆向注释：`com/jingdong/common/utils/PersonalPreferenceUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`JD_CHANGE_NOTITY_MODIFY_TIME`、`JD_CHECK_CHANGE_RED_DOT_MODIFY_TIME`、`JD_HOME_CACHE_VERSION`、`JD_MORE_CHANGE_NOTITY_MODIFY_TIME`、`JD_MORE_MODIFY_TIME`、`JD_STATIC_CONFIG_RED_DOT_MODIFY_TIME`。
 *
 * <h3>成员方法（44 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>getAmountFlagKey</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getAmountValueShowFlag</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getBooleanFromPreference</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getDnaTitle</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getJdChangeNotityModifyTime</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getJdCheckChangeRedHotModifyTime</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getJdHomeCacheVersion</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getJdHomeModifyTime</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getJdMoreChangeNotityModifyTime</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getJdMoreModifyTime</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getJdSharedPreferences</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getJdStaticConfigRedHotModifyTime</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>getMyJdSetBusinessFourceUpdateTime</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>getMyJdSetBusinessLocalFourceUpdateTime</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>getMyJdSetBusinessLocalUpdateTimestamp</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>getMyJdSetBusinessRequestInterval</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>getMyJdUserInfoFloorStyle</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>getNewMyJdSetBusinessLocalFourceUpdateTime</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>getNewMyJdSetBusinessLocalUpdateTimestamp</code></td><td>0</td></tr>
 * <tr><td>20</td><td>public</td><td><code>getNewNumber</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>getPersonalRedDotVersion</code></td><td>1</td></tr>
 * <tr><td>22</td><td>public</td><td><code>getRedDotLastVersion</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>getisFirstEnterMy618DNA</code></td><td>0</td></tr>
 * <tr><td>24</td><td>public</td><td><code>putBooleanToPreference</code></td><td>2</td></tr>
 * <tr><td>25</td><td>public</td><td><code>putDnaTitle</code></td><td>1</td></tr>
 * <tr><td>26</td><td>public</td><td><code>putIisFirstEnterMy618DNA</code></td><td>1</td></tr>
 * <tr><td>27</td><td>public</td><td><code>putJDMoreModifyTime</code></td><td>1</td></tr>
 * <tr><td>28</td><td>public</td><td><code>putJdChangeNotityModifyTime</code></td><td>1</td></tr>
 * <tr><td>29</td><td>public</td><td><code>putJdCheckChangeRedHotModifyTime</code></td><td>1</td></tr>
 * <tr><td>30</td><td>public</td><td><code>putJdHomeCacheVersion</code></td><td>1</td></tr>
 * <tr><td>31</td><td>public</td><td><code>putJdHomeModifyTime</code></td><td>1</td></tr>
 * <tr><td>32</td><td>public</td><td><code>putJdMoreChangeNotityModifyTime</code></td><td>1</td></tr>
 * <tr><td>33</td><td>public</td><td><code>putJdStaticConfigRedHotModifyTime</code></td><td>1</td></tr>
 * <tr><td>34</td><td>public</td><td><code>putMyJdSetBusinessFourceUpdateTime</code></td><td>1</td></tr>
 * <tr><td>35</td><td>public</td><td><code>putMyJdSetBusinessLocalFourceUpdateTime</code></td><td>1</td></tr>
 * <tr><td>36</td><td>public</td><td><code>putMyJdSetBusinessLocalUpdateTimestamp</code></td><td>1</td></tr>
 * <tr><td>37</td><td>public</td><td><code>putMyJdSetBusinessRequestInterval</code></td><td>1</td></tr>
 * <tr><td>38</td><td>public</td><td><code>putMyJdUserInfoFloorStyle</code></td><td>1</td></tr>
 * <tr><td>39</td><td>public</td><td><code>putNewMyJdSetBusinessLocalFourceUpdateTime</code></td><td>1</td></tr>
 * <tr><td>40</td><td>public</td><td><code>putNewMyJdSetBusinessLocalUpdateTimestamp</code></td><td>1</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 4 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class PersonalPreferenceUtil {
    private static final String JD_AMOUNT_VALUE_SHOW_FLAG = "personal_amount_value_show_flag_";
    public static final String JD_CHANGE_NOTITY_MODIFY_TIME = "JdChangeNotityModifyTime";
    public static final String JD_CHECK_CHANGE_RED_DOT_MODIFY_TIME = "JdCheckChangeRedDotNotifyTime";
    public static final String JD_HOME_CACHE_VERSION = "JdHomeCacheVersion";
    public static final String JD_MORE_CHANGE_NOTITY_MODIFY_TIME = "JdMoreChangeNotityModifyTime";
    public static final String JD_MORE_MODIFY_TIME = "myJdMoreModifyTime";
    public static final String JD_STATIC_CONFIG_RED_DOT_MODIFY_TIME = "JdStaticConfigRedDotNotifyTime";
    private static final String MY_JD_SET_BUSINESS_FORCE_UPDATE_TIME = "myJdSetBusinessForceUpdateTime";
    private static final String MY_JD_SET_BUSINESS_LOCAL_CACHE_UPDATE_TIME = "myJdSetBusinessLocalCacheUpdateTime";
    private static final String MY_JD_SET_BUSINESS_LOCAL_FORCE_UPDATE_TIME = "myJdSetBusinessLocalForceUpdateTime";
    private static final String MY_JD_SET_BUSINESS_REQUEST_INTERVAL = "myJdSetBusinessRequestInterval";
    private static final String MY_JD_USER_INFO_FLOOR_STYLE = "MyJdUserInfoFloorStyle";
    private static final String NEW_MY_JD_SET_BUSINESS_LOCAL_CACHE_UPDATE_TIME = "newMyJdSetBusinessLocalCacheUpdateTime";
    private static final String NEW_MY_JD_SET_BUSINESS_LOCAL_FORCE_UPDATE_TIME = "newMyJdSetBusinessLocalForceUpdateTime";

    private static String getAmountFlagKey(boolean flag) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(JD_AMOUNT_VALUE_SHOW_FLAG);
        try {
            sb2.append(PersonalDesCommonUtils.commonEncrypt(LoginUserBase.getUserPin(), flag ? 2 : 1, DesCommonUtils.KEY_CART_SHARE));
        } catch (Exception error11) {
            ExceptionReporter.reportExceptionToBugly(error11);
        }
        return sb2.toString();
    }

    public static boolean getAmountValueShowFlag() {
        try {
            updateAmountValueShowFlag();
            String amountFlagKey = getAmountFlagKey(true);
            if (Log.D) {
                Log.d("DYS", "get Flag" + amountFlagKey);
            }
            return CommonBase.getJdSharedPreferences().getBoolean(amountFlagKey, true);
        } catch (Exception error11) {
            ExceptionReporter.reportExceptionToBugly(error11);
            return true;
        }
    }

    public static Boolean getBooleanFromPreference(String text, Boolean bool) {
        return CommonBase.getBooleanFromPreference(text, bool);
    }

    public static String getDnaTitle() {
        return getJdSharedPreferences().getString("personal_dna_title", JdSdk.getInstance().getApplication().getResources().getString(vg0.d.field71570));
    }

    public static long getJdChangeNotityModifyTime() {
        return CommonBase.getJdSharedPreferences().getLong(JD_CHANGE_NOTITY_MODIFY_TIME, 0L);
    }

    public static long getJdCheckChangeRedHotModifyTime() {
        return CommonBase.getJdSharedPreferences().getLong(JD_CHECK_CHANGE_RED_DOT_MODIFY_TIME, 0L);
    }

    public static String getJdHomeCacheVersion() {
        String string = CommonBase.getJdSharedPreferences().getString(JD_HOME_CACHE_VERSION, "");
        if (Log.D) {
            Log.d("JDHomeVersion", " getHomeCacheVersion " + string);
        }
        return string;
    }

    public static long getJdHomeModifyTime() {
        return CommonBase.getJdSharedPreferences().getLong("myJdHomeModifyTime", 0L);
    }

    public static long getJdMoreChangeNotityModifyTime() {
        return CommonBase.getJdSharedPreferences().getLong(JD_MORE_CHANGE_NOTITY_MODIFY_TIME, 0L);
    }

    public static long getJdMoreModifyTime() {
        return CommonBase.getJdSharedPreferences().getLong(JD_MORE_MODIFY_TIME, 0L);
    }

    public static SharedPreferences getJdSharedPreferences() {
        return CommonBase.getJdSharedPreferences();
    }

    public static long getJdStaticConfigRedHotModifyTime() {
        return CommonBase.getJdSharedPreferences().getLong(JD_STATIC_CONFIG_RED_DOT_MODIFY_TIME, 0L);
    }

    public static long getMyJdSetBusinessFourceUpdateTime() {
        try {
            return CommonBase.getJdSharedPreferences().getLong(MY_JD_SET_BUSINESS_FORCE_UPDATE_TIME, 0L);
        } catch (Exception error11) {
            ExceptionReporter.reportExceptionToBugly(error11);
            return 0L;
        }
    }

    public static long getMyJdSetBusinessLocalFourceUpdateTime() {
        try {
            return CommonBase.getJdSharedPreferences().getLong(MY_JD_SET_BUSINESS_LOCAL_FORCE_UPDATE_TIME, 0L);
        } catch (Exception error11) {
            ExceptionReporter.reportExceptionToBugly(error11);
            return 0L;
        }
    }

    public static long getMyJdSetBusinessLocalUpdateTimestamp() {
        try {
            return CommonBase.getJdSharedPreferences().getLong(MY_JD_SET_BUSINESS_LOCAL_CACHE_UPDATE_TIME, 0L);
        } catch (Exception error11) {
            ExceptionReporter.reportExceptionToBugly(error11);
            return 0L;
        }
    }

    public static long getMyJdSetBusinessRequestInterval() {
        try {
            return CommonBase.getJdSharedPreferences().getLong(MY_JD_SET_BUSINESS_REQUEST_INTERVAL, 0L);
        } catch (Exception error11) {
            ExceptionReporter.reportExceptionToBugly(error11);
            return 0L;
        }
    }

    public static boolean getMyJdUserInfoFloorStyle() {
        try {
            return CommonBase.getJdSharedPreferences().getBoolean(MY_JD_USER_INFO_FLOOR_STYLE, false);
        } catch (Exception error11) {
            ExceptionReporter.reportExceptionToBugly(new IllegalArgumentException("getMyJdUserInfoFloorStyle: " + error11));
            return false;
        }
    }

    public static long getNewMyJdSetBusinessLocalFourceUpdateTime() {
        try {
            return CommonBase.getJdSharedPreferences().getLong(NEW_MY_JD_SET_BUSINESS_LOCAL_FORCE_UPDATE_TIME, 0L);
        } catch (Exception error11) {
            ExceptionReporter.reportExceptionToBugly(error11);
            return 0L;
        }
    }

    public static long getNewMyJdSetBusinessLocalUpdateTimestamp() {
        try {
            return CommonBase.getJdSharedPreferences().getLong(NEW_MY_JD_SET_BUSINESS_LOCAL_CACHE_UPDATE_TIME, 0L);
        } catch (Exception error11) {
            ExceptionReporter.reportExceptionToBugly(error11);
            return 0L;
        }
    }

    public static int getNewNumber(String text) {
        return CommonBase.getJdSharedPreferences().getInt("personal_number_" + text, 0);
    }

    public static long getPersonalRedDotVersion(String text) {
        return CommonBase.getJdSharedPreferences().getLong("personal_redot_" + text, 0L);
    }

    public static long getRedDotLastVersion(String text) {
        return CommonBase.getJdSharedPreferences().getLong("personal_redot_" + text, 0L);
    }

    public static boolean getisFirstEnterMy618DNA() {
        return CommonBase.getJdSharedPreferences().getBoolean(LoginUserBase.getLoginUserName() + "_isFirstEnterMy618DNA", true);
    }

    public static boolean putBooleanToPreference(String text, Boolean bool) {
        SharedPreferencesUtil.putBoolean(text, bool.booleanValue());
        return true;
    }

    public static void putDnaTitle(String text) {
        CommonBase.getJdSharedPreferences().edit().putString("personal_dna_title", text).apply();
    }

    public static void putIisFirstEnterMy618DNA(boolean flag) {
        CommonBase.getJdSharedPreferences().edit().putBoolean(LoginUserBase.getLoginUserName() + "_isFirstEnterMy618DNA", flag).apply();
    }

    public static void putJDMoreModifyTime(long value) {
        CommonBase.getJdSharedPreferences().edit().putLong(JD_MORE_MODIFY_TIME, value).apply();
    }

    public static void putJdChangeNotityModifyTime(long value) {
        CommonBase.getJdSharedPreferences().edit().putLong(JD_CHANGE_NOTITY_MODIFY_TIME, value).apply();
    }

    public static void putJdCheckChangeRedHotModifyTime(long value) {
        CommonBase.getJdSharedPreferences().edit().putLong(JD_CHECK_CHANGE_RED_DOT_MODIFY_TIME, value).apply();
    }

    public static void putJdHomeCacheVersion(String text) {
        if (Log.D) {
            Log.d("JDHomeVersion", "putHomeCacheVersion " + text);
        }
        CommonBase.getJdSharedPreferences().edit().putString(JD_HOME_CACHE_VERSION, text).apply();
    }

    public static void putJdHomeModifyTime(long value) {
        CommonBase.getJdSharedPreferences().edit().putLong("myJdHomeModifyTime", value).apply();
    }

    public static void putJdMoreChangeNotityModifyTime(long value) {
        CommonBase.getJdSharedPreferences().edit().putLong(JD_MORE_CHANGE_NOTITY_MODIFY_TIME, value).apply();
    }

    public static void putJdStaticConfigRedHotModifyTime(long value) {
        CommonBase.getJdSharedPreferences().edit().putLong(JD_STATIC_CONFIG_RED_DOT_MODIFY_TIME, value).apply();
    }

    public static void putMyJdSetBusinessFourceUpdateTime(long value) {
        try {
            CommonBase.getJdSharedPreferences().edit().putLong(MY_JD_SET_BUSINESS_FORCE_UPDATE_TIME, value).apply();
        } catch (Exception error11) {
            ExceptionReporter.reportExceptionToBugly(error11);
        }
    }

    public static void putMyJdSetBusinessLocalFourceUpdateTime(long value) {
        try {
            CommonBase.getJdSharedPreferences().edit().putLong(MY_JD_SET_BUSINESS_LOCAL_FORCE_UPDATE_TIME, value).apply();
        } catch (Exception error11) {
            ExceptionReporter.reportExceptionToBugly(error11);
        }
    }

    public static void putMyJdSetBusinessLocalUpdateTimestamp(long value) {
        try {
            CommonBase.getJdSharedPreferences().edit().putLong(MY_JD_SET_BUSINESS_LOCAL_CACHE_UPDATE_TIME, value).apply();
        } catch (Exception error11) {
            ExceptionReporter.reportExceptionToBugly(error11);
        }
    }

    public static void putMyJdSetBusinessRequestInterval(long value) {
        try {
            CommonBase.getJdSharedPreferences().edit().putLong(MY_JD_SET_BUSINESS_REQUEST_INTERVAL, value).apply();
        } catch (Exception error11) {
            ExceptionReporter.reportExceptionToBugly(error11);
        }
    }

    public static void putMyJdUserInfoFloorStyle(boolean flag) {
        try {
            CommonBase.getJdSharedPreferences().edit().putBoolean(MY_JD_USER_INFO_FLOOR_STYLE, flag).apply();
        } catch (Exception error11) {
            ExceptionReporter.reportExceptionToBugly(new IllegalArgumentException("putMyJdUserInfoFloorStyle: " + error11));
        }
    }

    public static void putNewMyJdSetBusinessLocalFourceUpdateTime(long value) {
        try {
            CommonBase.getJdSharedPreferences().edit().putLong(NEW_MY_JD_SET_BUSINESS_LOCAL_FORCE_UPDATE_TIME, value).apply();
        } catch (Exception error11) {
            ExceptionReporter.reportExceptionToBugly(error11);
        }
    }

    public static void putNewMyJdSetBusinessLocalUpdateTimestamp(long value) {
        try {
            CommonBase.getJdSharedPreferences().edit().putLong(NEW_MY_JD_SET_BUSINESS_LOCAL_CACHE_UPDATE_TIME, value).apply();
        } catch (Exception error11) {
            ExceptionReporter.reportExceptionToBugly(error11);
        }
    }

    public static void putNewNumber(String text, int index) {
        CommonBase.getJdSharedPreferences().edit().putInt("personal_number_" + text, index).apply();
    }

    public static void putRedDotLastVersion(String text, long value) {
        CommonBase.getJdSharedPreferences().edit().putLong("personal_redot_" + text, value).apply();
    }

    public static void setAmountValueShowFlag(boolean flag) {
        try {
            updateAmountValueShowFlag();
            String amountFlagKey = getAmountFlagKey(true);
            if (Log.D) {
                Log.d("DYS", "put Flag" + amountFlagKey + ExtendTextViewUtils.SPACE + flag);
            }
            CommonBase.getJdSharedPreferences().edit().putBoolean(amountFlagKey, flag).apply();
        } catch (Exception error11) {
            ExceptionReporter.reportExceptionToBugly(error11);
        }
    }

    private static void updateAmountValueShowFlag() {
        SharedPreferences.Editor editorPutBoolean;
        String amountFlagKey = getAmountFlagKey(true);
        String amountFlagKey2 = getAmountFlagKey(false);
        if (CommonBase.getJdSharedPreferences().contains(amountFlagKey)) {
            return;
        }
        if (CommonBase.getJdSharedPreferences().contains(amountFlagKey2)) {
            CommonBase.getJdSharedPreferences().edit().putBoolean(amountFlagKey, CommonBase.getJdSharedPreferences().getBoolean(amountFlagKey2, true)).apply();
            editorPutBoolean = CommonBase.getJdSharedPreferences().edit().remove(amountFlagKey2);
        } else {
            editorPutBoolean = CommonBase.getJdSharedPreferences().edit().putBoolean(amountFlagKey2, true);
        }
        editorPutBoolean.apply();
    }
}
