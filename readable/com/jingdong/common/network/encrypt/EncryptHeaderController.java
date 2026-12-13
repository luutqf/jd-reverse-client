package com.jingdong.common.network.encrypt;

import android.text.TextUtils;
import com.jd.stat.security.jma.JMA;
import com.jingdong.app.mall.bundle.jdrhsdk.api.JDRiskHandleManager;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.common.ActivityManagerUtil;
import com.jingdong.common.login.DeviceFingerUtil;
import com.jingdong.common.network.BizParamsManager;
import com.jingdong.common.utils.ABTestUtils;
import com.jingdong.common.utils.ProcessUtil;
import com.jingdong.common.utils.StatisticsReportUtil;
import com.jingdong.common.utils.UserUtil;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.network.toolbox.HttpConstant;
import com.jingdong.sdk.oklog.OKLog;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import jd.wjlogin_sdk.common.WJLoginHelper;

/**
 * 逆向注释：`com/jingdong/common/network/encrypt/EncryptHeaderController.java`
 *
 * <p>模块：网络请求层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`TAG`。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><codegetEncryptHeaderField</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getJECValue</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getPinHashValue</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getSafeCookie</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class EncryptHeaderController {
    public static final String TAG = "EncryptHeaderController";

    public static Map<String, String> getEncryptHeaderField(boolean flag) {
        HashMap map = new HashMap();
        if (flag) {
            String safeCookie = getSafeCookie();
            if (!TextUtils.isEmpty(safeCookie)) {
                map.put("Cookie", safeCookie);
            }
            String jECValue = getJECValue();
            if (!TextUtils.isEmpty(jECValue)) {
                map.put(HttpConstant.HEADER_KEY_ENCRYPT_COOKIE, jECValue);
            }
        }
        if (TextUtils.equals(JDMobileConfig.getInstance().getConfig("JDRequestIdentifier", "switch", "netUASwitch", "1"), "1")) {
            String userAgent = StatisticsReportUtil.UserAgentResolver.getUserAgent();
            if (!TextUtils.isEmpty(userAgent)) {
                map.put("User-Agent", userAgent);
            }
        }
        try {
            map.put("X-Referer-Package", ProcessUtil.getCurrentPackageName());
            if (ActivityManagerUtil.getScreenManager().currentActivity() != null) {
                map.put("X-Referer-Page", ActivityManagerUtil.getScreenManager().currentActivity().getClass().getName());
            }
            if (!TextUtils.isEmpty(JDRiskHandleManager.getInstance().getRiskHandleVersion())) {
                map.put("X-Rp-Client", JDRiskHandleManager.getInstance().getRiskHandleVersion());
            }
        } catch (Throwable unused) {
        }
        map.put("jdgs", "-3107");
        if (JdSdk.getInstance().getBuildConfigDebug() && ABTestUtils.useMainTest()) {
            String coloredHeader = ABTestUtils.getColoredHeader();
            if (!TextUtils.isEmpty(coloredHeader)) {
                map.put("swimLane", coloredHeader);
            }
        }
        return map;
    }

    public static String getJECValue() {
        try {
            HashMap map = new HashMap();
            String pin = UserUtil.getWJLoginHelper() != null ? UserUtil.getWJLoginHelper().getPin() : null;
            if (!TextUtils.isEmpty(pin)) {
                try {
                    map.put("pin", URLEncoder.encode(pin, "UTF-8"));
                } catch (UnsupportedEncodingException error11) {
                    error11.printStackTrace();
                }
            }
            if (map.isEmpty()) {
                return null;
            }
            return EncryptTool.encryptAndEncode(map);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int getPinHashValue(String text2) {
        try {
            return text2.trim().toLowerCase().hashCode();
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String getSafeCookie() {
        String text2 = "";
        try {
            WJLoginHelper wJLoginHelper = UserUtil.getWJLoginHelper();
            String a11 = wJLoginHelper != null ? wJLoginHelper.getA2() : "";
            String unionFingerPrint = DeviceFingerUtil.getUnionFingerPrint();
            String softFingerprint = JMA.getSoftFingerprint(JdSdk.getInstance().getApplication());
            String riskHandleToken = JDRiskHandleManager.getInstance().getRiskHandleToken();
            if (!TextUtils.isEmpty(a11)) {
                text2 = "wskey=" + a11 + ";";
            }
            if (!TextUtils.isEmpty(softFingerprint)) {
                text2 = text2 + "whwswswws=" + softFingerprint + ";";
            }
            if (!TextUtils.isEmpty(unionFingerPrint)) {
                text2 = text2 + "unionwsws=" + unionFingerPrint + ";";
            }
            if (!TextUtils.isEmpty(riskHandleToken)) {
                text2 = text2 + "x-rp-evtoken=" + riskHandleToken + ";";
            }
            if (!BizParamsManager.isSdTokenParamEnabled()) {
                String sdToken = JDRiskHandleManager.getInstance().getSdToken();
                if (!TextUtils.isEmpty(sdToken)) {
                    text2 = text2 + "sdtoken=" + sdToken + ";";
                }
            }
            String pin = UserUtil.getWJLoginHelper() != null ? UserUtil.getWJLoginHelper().getPin() : null;
            if (!TextUtils.isEmpty(pin)) {
                text2 = text2 + "pin_hash=" + getPinHashValue(pin) + ";";
            }
            if (OKLog.I) {
                OKLog.i(TAG, "getSafeCookie==== " + text2);
            }
        } catch (Throwable unused) {
        }
        return text2;
    }
}
