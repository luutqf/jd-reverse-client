package com.jd.security.jdguard.fingerprint;

import android.content.Context;
import android.content.res.Configuration;
import com.jingdong.sdk.baseinfo.BaseInfo;
import java.util.TimeZone;

/**
 * 设备上下文信息（原混淆类 {@code at.b}，22 行）。
 *
 * <p>三个基础环境字段（101 设备指纹子项）：
 * <ul>
 *   <li>{@link #a(Context)}：系统字体缩放比（fontScale）；</li>
 *   <li>{@link #b(Context)}：语言（API≥24 取 Locales[0]，否则 locale）；</li>
 *   <li>{@link #c()}：时区 ID（TimeZone.getDefault().getID()）。</li>
 * </ul>
 */
public class DeviceContextInfo {

    /** 字体缩放（原方法 a）。 */
    static float a(Context context) {
        return context.getResources().getConfiguration().fontScale;
    }

    /** 语言（原方法 b）。 */
    static String b(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        return (BaseInfo.getAndroidSDKVersion() >= 24
                ? configuration.getLocales().get(0)
                : configuration.locale).getLanguage();
    }

    /** 时区（原方法 c）。 */
    static String c() {
        return TimeZone.getDefault().getID();
    }
}
