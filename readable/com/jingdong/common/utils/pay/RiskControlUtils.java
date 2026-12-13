package com.jingdong.common.utils.pay;

import android.app.Activity;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.common.BaseFrameUtil;
import com.jingdong.sdk.baseinfo.BaseInfo;
import com.jingdong.sdk.oklog.OKLog;
import java.util.List;

/**
 * 逆向注释：`com/jingdong/common/utils/pay/RiskControlUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getLocalIPAddress</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getLocalMacAddress</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>isAcceptPrivacy</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class RiskControlUtils {
    private static final String TAG = "RiskControlUtils";
    private static boolean sIsAcceptPrivacy;

    public static String getLocalIPAddress() {
        try {
            List<String> netAddressesForIPv4 = BaseInfo.getNetAddressesForIPv4();
            return (netAddressesForIPv4 == null || netAddressesForIPv4.isEmpty()) ? "" : netAddressesForIPv4.get(netAddressesForIPv4.size() - 1);
        } catch (Exception unused) {
            return "";
        }
    }

    public static String getLocalMacAddress() {
        if (!isAcceptPrivacy()) {
            return "";
        }
        try {
            String wifiMacAddress = BaseInfo.getWifiMacAddress();
            if (wifiMacAddress != null) {
                wifiMacAddress = wifiMacAddress.replace(TNConstants.COLON, "-");
            }
            return wifiMacAddress;
        } catch (Exception unused) {
            return "";
        }
    }

    public static boolean isAcceptPrivacy() {
        Activity activity = (Activity) BaseFrameUtil.getInstance().getCurrentMyActivity();
        if (activity == null) {
            return false;
        }
        if (!sIsAcceptPrivacy) {
            sIsAcceptPrivacy = activity.getSharedPreferences("privacy", 0).getBoolean("privacy_has_show", false);
        }
        if (OKLog.D) {
            OKLog.d(TAG, "user privacy result : " + sIsAcceptPrivacy);
        }
        return sIsAcceptPrivacy;
    }
}
