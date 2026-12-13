package com.jingdong.common.login;

import android.text.TextUtils;
import com.jd.sec.LogoManager;
import com.jd.stat.security.jma.JMA;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.oklog.OKLog;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 设备指纹工具（原混淆类 {@code com.jingdong.common.login.DeviceFingerUtil}，40 行）。
 *
 * <p>{@link #getUnionFingerPrint()} 返回合并指纹 JSON：
 * <pre>
 * {"devicefinger": LogoManager.getLogo(),   // JDSec 设备指纹 eid
 *  "jmafinger":    JMA.getSoftFingerprint()} // JD Stat 软指纹
 * </pre>
 * 两者都为空时返回 ""。
 *
 * <p>被 LoginUserBase.getDeviceJson()（eid/token/unionwsws）引用。
 * `fpInit`/`init` 已废弃空实现。
 */
public class DeviceFingerUtil {

    private static final String TAG = "DeviceFingerUtil";

    /** 已废弃（原方法 fpInit）。 */
    @Deprecated
    public static void fpInit(boolean init) {
    }

    /** 合并设备指纹（原方法 getUnionFingerPrint）。 */
    public static String getUnionFingerPrint() {
        JSONObject json = new JSONObject();
        try {
            String logo = LogoManager.getInstance(
                    JdSdk.getInstance().getApplication().getApplicationContext()).getLogo();
            String softFingerprint = JMA.getSoftFingerprint(
                    JdSdk.getInstance().getApplication().getApplicationContext());
            if (OKLog.D) {
                OKLog.d(TAG, "devicefinger = " + logo);
                OKLog.d(TAG, "jmafinger = " + softFingerprint);
            }
            if (TextUtils.isEmpty(logo) && TextUtils.isEmpty(softFingerprint)) {
                return "";
            }
            json.put("devicefinger", logo);
            json.put("jmafinger", softFingerprint);
            return json.toString();
        } catch (JSONException unused) {
            return "";
        }
    }

    /** 已废弃（原方法 init）。 */
    @Deprecated
    public static void init() {
    }
}
