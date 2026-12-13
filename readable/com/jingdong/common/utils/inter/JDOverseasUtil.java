package com.jingdong.common.utils.inter;

import android.os.SystemClock;
import android.text.TextUtils;
import com.jd.sdk.language.Language;
import com.jd.sdk.language.MultiLanguageManager;
import com.jingdong.app.mall.home.utils.HomeLibUtils;
import com.jingdong.app.mall.home.utils.HomeLogPrint;
import com.jingdong.app.mall.home.utils.HomeMobileConfig;
import com.jingdong.common.area.JdAreaInfo;
import com.jingdong.common.area.JdAreaUtils;
import com.jingdong.common.entity.AddressGlobal;
import com.jingdong.common.utils.AddressUtil;
import com.jingdong.sdk.eldermode.util.JDElderModeUtils;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * 逆向注释：`com/jingdong/common/utils/inter/JDOverseasUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`OVERSEAS_LBS_ID`、`OVERSEAS_SCENE_ID`、`SITE_CHANGE_BY_ADDRESS_CHANGE`、`SITE_CHANGE_BY_DEF`。
 *
 * <h3>成员方法（18 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>appendLbsInfo</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>checkOverseasNeedUpdate</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>clearPreSwitchState</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getChangeTimes</code></td><td>0</td></tr>
 * <tr><td>5</td><td>private</td><td><code>getConfigString</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getCurrentOverseasArea</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getLastNotifyAddressManagerUpdateTime</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>isPreviousOverseasZhCn</code></td><td>0</td></tr>
 * <tr><td>9</td><td>private</td><td><code>isValidLongitude</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>log</code></td><td>1</td></tr>
 * <tr><td>11</td><td>private</td><td><code>notifyAddressManagerUpdate</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>resetLastNotifyAddressManagerUpdateTime</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>savePreSwitchState</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>updateAreaInfo</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>updateCurrentOverseasArea</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>updateGlobalAddress</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>updateCurrentOverseasArea</code></td><td>2</td></tr>
 * <tr><td>18</td><td>public</td><td><code>updateGlobalAddress</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDOverseasUtil {
    public static final String OVERSEAS_LBS_ID = "e5f3f30ce925e0181d5f07d143df506c";
    public static final String OVERSEAS_SCENE_ID = "basicShoppingProcess";
    public static final int SITE_CHANGE_BY_ADDRESS_CHANGE = 1;
    public static final int SITE_CHANGE_BY_DEF = 0;
    private static final String TAG = "JDOverseasUtil";
    private static final AtomicBoolean sInitAddress = new AtomicBoolean(false);
    private static long sLastNotifyManagerUpdateTime = -1;
    private static int sPreviousAreaCode = -1;
    private static Language sPreviousLanguage = null;
    private static long sUpdateOverseasAreaTime = -1;

    private static void appendLbsInfo(AddressGlobal addressGlobal, String text2) {
        try {
            if (isValidLongitude(addressGlobal.longitudeString)) {
                return;
            }
            HomeLogPrint.addLog("JDOverseasUtil SaveLbs:" + text2);
            if (TextUtils.isEmpty(text2)) {
                return;
            }
            String[] strArrSplit = TextUtils.split(text2, ",");
            if (strArrSplit.length >= 2) {
                addressGlobal.setLongitude(strArrSplit[0]);
                addressGlobal.setLatitude(strArrSplit[1]);
            }
        } catch (Throwable error2) {
            error2.printStackTrace();
        }
    }

    public static boolean checkOverseasNeedUpdate(long value) {
        long value12 = sUpdateOverseasAreaTime;
        return value12 >= 0 && value12 > value;
    }

    public static void clearPreSwitchState() {
        sPreviousAreaCode = -1;
        sPreviousLanguage = null;
    }

    public static int getChangeTimes() {
        return JdAreaUtils.getChangeTimes();
    }

    private static String getConfigString(AddressGlobal addressGlobal) {
        if (addressGlobal == null) {
            return "";
        }
        String text2 = "AreaLbs_" + addressGlobal.getIdProvince() + "_" + addressGlobal.getIdCity();
        return HomeMobileConfig.getConfigString(text2, TextUtils.equals("AreaLbs_52993_52994", text2) ? "114.212531,22.397283" : "");
    }

    public static int getCurrentOverseasArea() {
        return JdAreaUtils.getInstance().getAreaId();
    }

    public static long getLastNotifyAddressManagerUpdateTime() {
        return sLastNotifyManagerUpdateTime;
    }

    public static boolean isPreviousOverseasZhCn() {
        return sPreviousAreaCode > 0 && sPreviousLanguage == Language.zh_rCN;
    }

    private static boolean isValidLongitude(String text2) {
        return (TextUtils.isEmpty(text2) || TextUtils.equals(text2, "0") || TextUtils.equals(text2, "-1")) ? false : true;
    }

    public static void log(String text2) {
        HomeLogPrint.d(TAG, text2);
    }

    private static void notifyAddressManagerUpdate(int index) {
        if (index == 0 && !HomeMobileConfig.isConfigOpen("unNotifyAddressUpdate1362", true, true)) {
            AddressUtil.requestDefUserAddr(5);
            sLastNotifyManagerUpdateTime = System.currentTimeMillis();
        }
    }

    public static void resetLastNotifyAddressManagerUpdateTime() {
        sLastNotifyManagerUpdateTime = -1L;
    }

    public static void savePreSwitchState() {
        sPreviousAreaCode = getCurrentOverseasArea();
        sPreviousLanguage = MultiLanguageManager.getInstance().getCurrentLanguage();
    }

    public static void updateAreaInfo(JdAreaInfo jdAreaInfo) {
        updateCurrentOverseasArea(jdAreaInfo, 0);
    }

    public static void updateCurrentOverseasArea(int index) {
        updateCurrentOverseasArea(new JdAreaInfo(index), 0);
    }

    public static void updateGlobalAddress() {
        AddressGlobal addressGlobal;
        try {
            int currentOverseasArea = getCurrentOverseasArea();
            if (!sInitAddress.getAndSet(true) && currentOverseasArea > 0 && !HomeMobileConfig.isConfigOpen("unUpdateAreaLbs") && (addressGlobal = AddressUtil.getAddressGlobal("basicShoppingProcess")) != null && !isValidLongitude(addressGlobal.getLongitude())) {
                String configString = getConfigString(addressGlobal);
                if (TextUtils.isEmpty(configString) || HomeLibUtils.getInt(configString, 0) > 0) {
                    return;
                }
                HomeLibUtils.putInt(configString, 1);
                updateGlobalAddress(currentOverseasArea, addressGlobal, "APPHome");
            }
        } catch (Throwable error2) {
            error2.printStackTrace();
        }
    }

    public static void updateCurrentOverseasArea(JdAreaInfo jdAreaInfo, int index) {
        savePreSwitchState();
        if (JdAreaUtils.getInstance().changeAreaInfo(jdAreaInfo)) {
            int areaCode = jdAreaInfo.getAreaCode();
            JdOverSeasCtrl.getInstance().tryRequestOverseasInfo(areaCode);
            if (index != 1) {
                notifyAddressManagerUpdate(areaCode);
            }
            sUpdateOverseasAreaTime = SystemClock.elapsedRealtime();
            log("更新站点id: " + areaCode);
            JdAreaUtils.addChangeTimes();
            JDElderModeUtils.onElderOverseasAreaChanged(areaCode);
        }
    }

    public static void updateGlobalAddress(int index, AddressGlobal addressGlobal, String text2) {
        if (addressGlobal == null || index <= 0) {
            return;
        }
        try {
            if (HomeMobileConfig.isConfigOpen("unUpdateGlobalAddress1362", true, true)) {
                return;
            }
            AddressGlobal addressGlobal2 = AddressUtil.getAddressGlobal("basicShoppingProcess");
            String configString = getConfigString(addressGlobal);
            if (addressGlobal2 == null || addressGlobal2.getIdProvince() != addressGlobal.getIdProvince() || addressGlobal2.getIdCity() != addressGlobal.getIdCity() || (!isValidLongitude(addressGlobal2.getLongitude()) && !TextUtils.isEmpty(configString))) {
                if (TextUtils.isEmpty(text2)) {
                    text2 = "APPHome";
                }
                addressGlobal.setSource(text2);
                addressGlobal.setSaveBusiness("JDOverseas");
                log("updateGlobalAddress: areaCode= " + index);
                log(addressGlobal.toString(System.currentTimeMillis()));
                appendLbsInfo(addressGlobal, configString);
                AddressUtil.updateAddressGlobal(addressGlobal);
                return;
            }
            log("二级地址相同, 且经纬度不为空，则不更新");
        } catch (Throwable error2) {
            error2.printStackTrace();
        }
    }
}
