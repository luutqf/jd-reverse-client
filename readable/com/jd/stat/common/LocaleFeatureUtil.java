package com.jd.stat.common;

import android.content.Context;
import android.provider.Settings;

/**
 * 语言与系统特性（原混淆类 {@code com.jd.stat.common.LocaleFeatureUtil}，26 行）。
 *
 * <table border="1">
 *   <tr><th>方法</th><th>读取</th></tr>
 *   <tr><td>{@link #getADBIs()}</td><td>NativeInfo.getProp("ro.product.locale")</td></tr>
 *   <tr><td>{@link #AndroidIdFallbackReader()}</td><td>NativeInfo.getProp("persist.sys.locale")</td></tr>
 *   <tr><td>{@link #getADBIs(Context)}</td><td>Settings.Secure "adb_enabled" > 0（ADB 调试）</td></tr>
 *   <tr><td>{@link #AndroidIdFallbackReader(Context)}</td><td>PackageManager.hasSystemFeature("android.hardware.nfc")</td></tr>
 * </table>
 */
public class LocaleFeatureUtil {

    /** 产品语言（原方法 getADBIs()）。 */
    public static String getADBIs() {
        return NativeInfo.getProp("ro.product.locale");
    }

    /** 持久化语言（原方法 AndroidIdFallbackReader()）。 */
    public static String AndroidIdFallbackReader() {
        return NativeInfo.getProp("persist.sys.locale");
    }

    /** ADB 是否开启（原方法 getADBIs(Context)）。 */
    public static boolean getADBIs(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", 0) > 0;
    }

    /** 是否支持 NFC（原方法 AndroidIdFallbackReader(Context)）。 */
    public static boolean AndroidIdFallbackReader(Context context) {
        if (context == null) {
            return false;
        }
        return context.getPackageManager().hasSystemFeature("android.hardware.nfc");
    }
}
