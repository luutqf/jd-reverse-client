package com.jd.security.jdguard.env;

import android.content.Context;
import android.content.res.Resources;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.os.ConfigurationCompat;
import java.util.Locale;

/**
 * 国家/地区码解析（原混淆类 {@code zs.b}，55 行）。
 *
 * <p>JDG EVA 的 **国家码（countryCode）维度**，三级回退：
 * <ol>
 *   <li>SIM 国家码（TelephonyManager.getSimCountryIso）；</li>
 *   <li>网络国家码（getNetworkCountryIso）；</li>
 *   <li>系统 Locale（ConfigurationCompat.getLocales().get(0)）。</li>
 * </ol>
 * 均转大写；空值逐级回退。
 *
 * <p>可读化说明：原方法 a~e 已语义化。
 */
public class CountryCodeResolver {

    /** 国家码（原方法 a）。 */
    public static String getValueByContext(@NonNull Context context) {
        String simCountry = simCountry(context);
        if (!TextUtils.isEmpty(simCountry)) {
            return simCountry.toUpperCase();
        }
        String networkCountry = networkCountry(context);
        return !TextUtils.isEmpty(networkCountry)
                ? networkCountry.toUpperCase() : localeCountry().toUpperCase();
    }

    /** SIM 国家码（原私有方法 c）。 */
    private static String simCountry(Context context) {
        try {
            TelephonyManager manager = (TelephonyManager) context
                    .getSystemService("phone");
            return manager != null ? manager.getSimCountryIso() : "";
        } catch (Exception unused) {
            return "";
        }
    }

    /** 网络国家码（原私有方法 b）。 */
    private static String networkCountry(Context context) {
        try {
            TelephonyManager manager = (TelephonyManager) context
                    .getSystemService("phone");
            return manager != null ? manager.getNetworkCountryIso() : "";
        } catch (Exception unused) {
            return "";
        }
    }

    /** Locale 国家（原私有方法 d）。 */
    private static String localeCountry() {
        try {
            return currentLocale().getCountry();
        } catch (Exception unused) {
            return "";
        }
    }

    /** 当前 Locale（原私有方法 e）。 */
    private static Locale currentLocale() {
        try {
            return ConfigurationCompat.getLocales(
                    Resources.getSystem().getConfiguration()).get(0);
        } catch (Exception unused) {
            return Locale.getDefault();
        }
    }
}
