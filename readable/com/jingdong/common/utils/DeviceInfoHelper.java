package com.jingdong.common.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.utils.NetUtils;
import com.jingdong.jdsdk.utils.SharedPreferencesUtil;
import com.jingdong.sdk.baseinfo.BaseInfo;
import com.jingdong.sdk.oklog.OKLog;
import java.util.UUID;

/**
 * 逆向注释：`com/jingdong/common/utils/DeviceInfoHelper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTALLTION_ID`、`STR_UNKNOWN`、`TAG`。
 *
 * <h3>成员方法（13 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>clearIds</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>genarateDeviceUUID</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>generateDeviceId</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getAid</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getAidOrInstallationId</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getInstallationId</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getNetworkTypeAccordingPrivacy</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getOAID</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getOpenUDID</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getStreamUuid</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getValidDeviceUUIDByInstant</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>isValidDeviceUUID</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>readDeviceUUID</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class DeviceInfoHelper {
    public static final String INSTALLTION_ID = "installtion_id";
    public static final String STR_UNKNOWN = "unknown";
    public static final String TAG = "DeviceInfoHelper";
    private static String sInstallationId;

    public static void clearIds(Context context) {
        OKLog.e("uuidTag", "Migration clear INSTALLTION_ID");
        SharedPreferencesUtil.putString(INSTALLTION_ID, "");
        sInstallationId = "";
        SharedPreferences jdSharedPreferences = CommonBase.getJdSharedPreferences();
        if (jdSharedPreferences.getString("uuid", null) != null) {
            OKLog.e("uuidTag", "Migration clear uuid");
            jdSharedPreferences.edit().putString("uuid", null).apply();
        }
    }

    @Deprecated
    public static String genarateDeviceUUID(Context context) {
        return "";
    }

    @Deprecated
    public static String generateDeviceId(Context context) {
        return "";
    }

    public static String getAid() {
        return BaseInfo.getAndroidId();
    }

    public static String getAidOrInstallationId() {
        String aid = getAid();
        return (TextUtils.isEmpty(aid) || aid.matches("0+")) ? StatisticsReportUtil.readInstallationId() : aid;
    }

    public static String getInstallationId(Context context) {
        if (!TextUtils.isEmpty(sInstallationId)) {
            return sInstallationId;
        }
        String string = SharedPreferencesUtil.getString(INSTALLTION_ID, "unknown");
        if (TextUtils.equals("unknown", string)) {
            try {
                string = UUID.randomUUID().toString().replaceAll("-", "");
                if (!TextUtils.isEmpty(string)) {
                    SharedPreferencesUtil.putString(INSTALLTION_ID, string);
                    sInstallationId = string;
                    OKLog.e("uuidTag", "generate INSTALLTION_ID: " + sInstallationId);
                    return string;
                }
            } catch (Exception unused) {
            }
        }
        sInstallationId = string;
        OKLog.d("uuidTag", "read INSTALLTION_ID: " + sInstallationId);
        return string;
    }

    public static String getNetworkTypeAccordingPrivacy() {
        return !JDPrivacyHelper.isAcceptPrivacy(JdSdk.getInstance().getApplicationContext()) ? "UNKNOWN" : NetUtils.getNetworkType();
    }

    public static String getOAID() {
        return BaseInfo.getOAID();
    }

    public static String getOpenUDID() {
        if (Build.VERSION.SDK_INT <= 28) {
            return null;
        }
        String aid = getAid();
        if (TextUtils.isEmpty(aid)) {
            aid = getOAID();
        }
        return TextUtils.isEmpty(aid) ? readDeviceUUID() : aid;
    }

    public static String getStreamUuid() {
        try {
            if ("1".equals(JDMobileConfig.getInstance().getConfig("StreamUuid", "switch", "apply", "1"))) {
                return BaseInfo.isMainProcess() ? wg0.a.b() : wg0.a.c(JDPrivacyHelper.isAcceptPrivacy(JdSdk.getInstance().getApplication()));
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String getValidDeviceUUIDByInstant() {
        String string = CommonBase.getJdSharedPreferences().getString("uuid", null);
        if (isValidDeviceUUID(string)) {
            return string;
        }
        return null;
    }

    public static boolean isValidDeviceUUID(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return false;
        }
        String[] strArrSplit = text2.split("-");
        return (strArrSplit.length <= 1 || TextUtils.isEmpty(strArrSplit[0]) || TextUtils.isEmpty(strArrSplit[1])) ? false : true;
    }

    public static String readDeviceUUID() {
        String streamUuid = getStreamUuid();
        if (TextUtils.isEmpty(streamUuid) || streamUuid.matches("0+")) {
            String validDeviceUUIDByInstant = getValidDeviceUUIDByInstant();
            if (!TextUtils.isEmpty(validDeviceUUIDByInstant)) {
                return validDeviceUUIDByInstant;
            }
            String aid = getAid();
            return (TextUtils.isEmpty(aid) || aid.matches("0+")) ? StatisticsReportUtil.readInstallationId() : aid;
        }
        if (OKLog.D) {
            OKLog.d("StreamUuid", "DeviceInfoHelper return streamUuid: " + streamUuid);
        }
        return streamUuid;
    }
}
