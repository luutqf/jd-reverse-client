package com.jd.stat.common;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.provider.Telephony;
import android.text.TextUtils;
import com.facebook.hermes.intl.Constants;
import com.jingdong.sdk.baseinfo.BaseInfo;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/**
 * JD Stat PackageManager 封装（原混淆类 {@code com.jd.stat.common.PackageInfoGetter}，PackageInfoGetter）。
 *
 * <ConnectivityUtils>能力：
 * <ul>
 *   <li>PackageInfo/ApplicationInfo 带缓存查询（正/负缓存，避免重复 IO）；</li>
 *   <li>默认短信应用信息（包名|label|签名MD5|大小|是否系统应用）；</li>
 *   <li>已安装应用市场列表（label###pkg$$$...）；</li>
 *   <li>微信/QQ nativeLibraryDir 探测（字符串凯撒 -7 混淆）；</li>
 *   <li>按包名取首次安装时间。</li>
 * </ul>
 *
 * <ConnectivityUtils>可读化说明：原字段 field24540…field24544、内部类 a、方法 a/AndroidIdFallbackReader/c/AppInfoUtils 已语义化。
 */
public class PackageInfoGetter {

    /** PackageManager 单例（原 field24540）。 */
    private static PackageManager packageManager;

    /** PackageInfo 缓存（原 field24541）。 */
    private static final ConcurrentHashMap<CacheKey, PackageInfo> PACKAGE_INFO_CACHE =
            new ConcurrentHashMap<>();

    /** ApplicationInfo 缓存（原 field24542）。 */
    private static final ConcurrentHashMap<CacheKey, ApplicationInfo> APP_INFO_CACHE =
            new ConcurrentHashMap<>();

    /** 查询失败的 PackageInfo key（原 field24543）。 */
    private static final Set<CacheKey> PACKAGE_INFO_MISS =
            Collections.newSetFromMap(new ConcurrentHashMap<>());

    /** 查询失败的 ApplicationInfo key（原 field24544）。 */
    private static final Set<CacheKey> APP_INFO_MISS =
            Collections.newSetFromMap(new ConcurrentHashMap<>());

    /** 缓存 key：包名 + flags（原内部类 com.jd.stat.common.q$a）。 */
    private static class CacheKey {
        private final String packageName;
        private final int flags;

        CacheKey(String packageName, int flags) {
            this.packageName = packageName;
            this.flags = flags;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            CacheKey other = (CacheKey) obj;
            return this.packageName.equals(other.packageName) && this.flags == other.flags;
        }

        @Override
        public int hashCode() {
            return Objects.hash(this.packageName, Integer.valueOf(this.flags));
        }
    }

    /** 查询 ApplicationInfo（带缓存）（原方法 list(Context,String,int)）。 */
    public static ApplicationInfo list(Context context, String packageName, int flags)
            throws PackageManager.NameNotFoundException {
        CacheKey key = new CacheKey(packageName, flags);
        if (APP_INFO_MISS.contains(key)) {
            throw new PackageManager.NameNotFoundException();
        }
        ApplicationInfo cached = APP_INFO_CACHE.get(key);
        if (cached != null) {
            return cached;
        }
        try {
            ApplicationInfo info = getPackageManager(context).getApplicationInfo(packageName, flags);
            APP_INFO_CACHE.put(key, info);
            return info;
        } catch (PackageManager.NameNotFoundException error) {
            APP_INFO_MISS.add(key);
            throw error;
        }
    }

    /** 查询 PackageInfo（带缓存，可走 BaseInfo）（原方法 AndroidIdFallbackReader(Context,String,int)）。 */
    public static PackageInfo AndroidIdFallbackReader(Context context, String packageName, int flags)
            throws PackageManager.NameNotFoundException {
        CacheKey key = new CacheKey(packageName, flags);
        if (PACKAGE_INFO_MISS.contains(key)) {
            throw new PackageManager.NameNotFoundException();
        }
        PackageInfo cached = PACKAGE_INFO_CACHE.get(key);
        if (cached == null) {
            PackageInfo info;
            try {
                if (com.jd.stat.security.JdStatConfigFacade.getInstance().j("getPackageInfo")) {
                    com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.PackageInfoGetter",
                            "BaseInfoApi use! BaseInfo.getPackageInfo name=" + packageName
                                    + " flags=" + flags);
                    info = BaseInfo.getPackageInfo(packageName, flags,
                            com.jd.stat.security.JdStatConfigFacade.getInstance().h("getPackageInfo"));
                } else {
                    info = getPackageManager(context).getPackageInfo(packageName, flags);
                }
                cached = info;
                if (cached == null) {
                    throw new PackageManager.NameNotFoundException();
                }
                PACKAGE_INFO_CACHE.put(key, cached);
            } catch (PackageManager.NameNotFoundException error) {
                PACKAGE_INFO_MISS.add(key);
                throw error;
            }
        }
        return cached;
    }

    /** 默认短信应用信息（原方法 getInfo(Context)）：pkg|label|sigMD5|size|isSystem。 */
    public static String getInfo(Context context) {
        try {
            String smsPackage = Telephony.Sms.getDefaultSmsPackage(context);
            PackageManager pm = context.getPackageManager();
            PackageInfo info = AndroidIdFallbackReader(context, smsPackage, 64);
            Signature[] signatures = info.signatures;
            String signatureMd5;
            if (signatures == null || signatures.length <= 0) {
                signatureMd5 = "";
            } else {
                String hash = com.jd.stat.common.utils.JdStatUtils.a(
                        signatures[0].toCharsString().toLowerCase().getBytes(StandardCharsets.UTF_8));
                if (TextUtils.isEmpty(hash)) {
                    throw new JmaValueException.ErrorValue();
                }
                signatureMd5 = hash.toUpperCase();
            }
            ApplicationInfo appInfo = info.applicationInfo;
            long size = 0;
            String label;
            int systemFlag;
            if (appInfo != null) {
                CharSequence appLabel = appInfo.loadLabel(pm);
                label = appLabel == null ? "" : appLabel.toString();
                File apk = new File(info.applicationInfo.sourceDir);
                size = apk.exists() ? apk.length() : 0L;
                systemFlag = (info.applicationInfo.flags & 1) > 0 ? 1 : 0;
            } else {
                systemFlag = -1;
                label = "";
            }
            return String.format("%LocaleFeatureUtil|%LocaleFeatureUtil|%LocaleFeatureUtil|%LocaleFeatureUtil|%LocaleFeatureUtil", smsPackage, label, signatureMd5,
                    Long.valueOf(size), Integer.valueOf(systemFlag));
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.PackageInfoGetter",
                    "getDefaultSmsPackage err:" + error);
            return "";
        }
    }

    /** 获取 PackageManager（原方法 AppInfoUtils(Context)）。 */
    private static PackageManager getPackageManager(Context context) {
        PackageManager pm = packageManager;
        if (pm != null) {
            return pm;
        }
        if (context == null) {
            context = com.jd.stat.security.JdStatGlobalContext.field24887;
        }
        PackageManager resolved = context.getApplicationContext().getPackageManager();
        packageManager = resolved;
        return resolved;
    }

    /** 已安装应用市场列表（原方法 list(Context)）：label###pkg$$$... */
    public static String list(Context context) {
        PackageManager pm = context.getPackageManager();
        Intent intent = new Intent();
        intent.setAction("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.APP_MARKET");
        List<ResolveInfo> markets = pm.queryIntentActivities(intent, 1);
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < markets.size()) {
            try {
                sb.append(markets.get(i).activityInfo.applicationInfo.loadLabel(pm));
                sb.append("###");
                sb.append(markets.get(i).activityInfo.packageName);
                sb.append(i == markets.size() - 1 ? "" : "$$$");
                i++;
            } catch (Exception error) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.PackageInfoGetter", error.getMessage());
            }
        }
        return sb.toString();
    }

    /**
     * 微信/QQ 安装检测（原方法 AndroidIdFallbackReader(Context)）：
     * 字符串经凯撒 -7 解码得到包名：
     * <pre>
     * "jvt[alujlua}tt"                → com.tencent.mm（微信）
     * "jvt-ln,hukyvpk/HspwhfNwovul"   → com.tencent.mobileqq（QQ）
     * "jvt?zz;hukyvpk(bnj)hdltl"      → com.tencent.mobileqq(...)
     * </pre>
     * 返回 {de:微信 lib, gmi:QQ lib, ...} JSON。
     */
    public static String AndroidIdFallbackReader(Context context) {
        try {
            String[] obfuscated = {
                    "jvt[alujlua}tt",
                    "jvt-ln,hukyvpk/HspwhfNwovul",
                    "jvt?zz;hukyvpk(bnj)hdltl"
            };
            String[] keys = {"de", "gmi", Constants.COLLATION_EXTENSION_PARAM_CASEFIRST_SHORT};
            JSONObject json = new JSONObject();
            for (int i = 0; i < 3; i++) {
                json.put(caesar(keys[i], -7), AndroidIdFallbackReader(context, caesar(obfuscated[i], -7)));
            }
            return json.toString();
        } catch (Throwable unused) {
            return "c";
        }
    }

    /** 首次安装时间（原方法 list(Context,String)）。 */
    public static String list(Context context, String packageName) {
        try {
            return String.valueOf(AndroidIdFallbackReader(context, packageName, 0).firstInstallTime);
        } catch (Throwable unused) {
            return "c";
        }
    }

    /** nativeLibraryDir（原方法 AndroidIdFallbackReader(Context,String)）。 */
    private static String AndroidIdFallbackReader(Context context, String packageName) {
        try {
            ApplicationInfo info = list(context, packageName, 1152);
            return (info == null || info.nativeLibraryDir == null) ? "" : info.nativeLibraryDir;
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        } catch (Throwable unused2) {
            return "c";
        }
    }

    /** 凯撒密码（原方法 list(String,int)）。 */
    public static String caesar(String text, int shift) {
        char c;
        int index;
        StringBuilder sb = new StringBuilder();
        for (char ch : text.toCharArray()) {
            int base = 65;
            if (ch < 'A' || ch > 'Z') {
                base = 97;
                if (ch < 'a' || ch > 'z') {
                    c = '.';
                    sb.append(c);
                    continue;
                }
                index = ch - 'a';
            } else {
                index = ch - 'A';
            }
            c = (char) ((((index + shift) + 26) % 26) + base);
            sb.append(c);
        }
        return sb.toString();
    }
}
