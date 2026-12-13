package com.jd.security.jdguard.fingerprint;

import android.content.Context;
import com.jd.taronative.utils.TNConstants;

/**
 * 设备指纹辅助取值（原混淆类 {@code at.c}）。
 *
 * <p>供 {@link DeviceFingerprintCollector} 使用：
 * <ul>
 *   <li>{@link #get(Context)}：字体缩放/密度（委托 {@code at.b.a}）；</li>
 *   <li>{@link #getCurrentPIN()}：登录 pin（委托 {@code os.a.L(null)}）；</li>
 *   <li>{@link #getValueByContext(Context)}：语言（委托 {@code at.b.b}）；</li>
 *   <li>{@link #getValue()}：时区（委托 {@code at.b.c}）。</li>
 * </ul>
 * 失败时返回 0 或 "unknown"。

 * <p><b>版本说明</b>：本文件为第 39 号早期语义化版本（原类 at.c），
 * 最新/完整版见 {@code readable/at/DeviceInfoAccess.java}（#255）。
 */
public class DeviceFingerprintUtils {

    /** 字体缩放/密度（原方法 a）。 */
    public static float get(Context context) {
        try {
            return at.b.a(context);
        } catch (Exception unused) {
            return 0.0f;
        }
    }

    /** 当前登录 pin（原方法 b）。 */
    public static String getCurrentPIN() {
        return os.a.L(null);
    }

    /** 语言（原方法 c）。 */
    public static String getValueByContext(Context context) {
        try {
            return at.b.b(context);
        } catch (Exception unused) {
            return TNConstants.NULL_VALUE;
        }
    }

    /** 时区（原方法 d）。 */
    public static String getValue() {
        try {
            return at.b.c();
        } catch (Exception unused) {
            return TNConstants.NULL_VALUE;
        }
    }
}
