package com.jd.security.jdguard.fingerprint;

import android.content.Context;
import com.jd.taronative.utils.TNConstants;

/**
 * 设备信息安全访问（原混淆类 {@code at.c}，35 行）。
 *
 * <p>对 {@link DeviceContextInfo} 与 {@code os.a.L()} 的带异常兜底封装：
 * <table border="1">
 *   <tr><th>方法</th><th>返回</th><th>异常时</th></tr>
 *   <tr><td>getFloatByContext(Context)</td><td>fontScale</td><td>0.0f</td></tr>
 *   <tr><td>getPIN()</td><td>登录 PIN</td><td>null</td></tr>
 *   <tr><td>getValueByContext(Context)</td><td>语言</td><td>"null"</td></tr>
 *   <tr><td>getValue()</td><td>时区</td><td>"null"</td></tr>
 * </table>
 *
 * <p>被 at.DeviceFingerprintCollector（101 入参 [1]）使用。
 */
public class DeviceInfoAccess {

    /** 字体缩放（原方法 a）。 */
    public static float getFloatByContext(Context context) {
        try {
            return DeviceContextInfo.a(context);
        } catch (Exception unused) {
            return 0.0f;
        }
    }

    /** 登录 PIN（原方法 b）：os.a.L(null)。 */
    public static String getPIN() {
        return os.EvaEngineContext.getPIN(null);
    }

    /** 语言（原方法 c）。 */
    public static String getValueByContext(Context context) {
        try {
            return DeviceContextInfo.b(context);
        } catch (Exception unused) {
            return TNConstants.NULL_VALUE;
        }
    }

    /** 时区（原方法 d）。 */
    public static String getValue() {
        try {
            return DeviceContextInfo.c();
        } catch (Exception unused) {
            return TNConstants.NULL_VALUE;
        }
    }
}
