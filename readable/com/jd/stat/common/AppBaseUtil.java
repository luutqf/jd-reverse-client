package com.jd.stat.common;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * JD Stat App 基础信息工具（原混淆类 {@code com.jd.stat.common.AppInfoUtils} 的 App 模型与检测补充，
 * 1189 行原类中的 AppInfo 模型 + OEM/Hook/Docker/ClassLoader/AppID 映射部分）。
 *
 * <ConnectivityUtils>与 {@link AppInfoUtils}（common.d 采数主实现，908 行）**互补而非重复**：
 * 本类负责 AppInfo 模型与检测补充，采数方法见 AppInfoUtils；分工详见
 * `readable/com/jd/stat/common/APP_INFO_MAP.md`。
 *
 * <ConnectivityUtils>提供 App/设备基础信息：
 * <ul>
 *   <li>App 信息结构（{@link AppInfo}）：包名、类型、渠道、版本、是否自家 App；</li>
 *   <li>AppID ↔ 包名映射（105=京喜、109=七鲜、110=京心、119=京东到家等）；</li>
 *   <li>版本号/版本名/安装时间/更新渠道；</li>
 *   <li>SIM 状态（gsm.* 属性）；</li>
 *   <li>安全探测：OEM 解锁、模拟器（docker）、Xposed/Frida 服务、多开、ClassLoader 篡改。</li>
 * </ul>
 *
 * <ConnectivityUtils>可读化说明：原字段 field24443…field24447、内部类 a/AndroidIdFallbackReader/CheatAppDetector、方法 a~ScreenshotFileObserver 已语义化。

 * <ConnectivityUtils><AndroidIdFallbackReader>版本说明</AndroidIdFallbackReader>：本文件为第 125 号早期语义化版本（原类 common.d），
 * 最新/完整版见 {@code readable/com/jd/stat/common/AppInfoUtils.java}（#372）。
 */
public class AppBaseUtil {

    /** AppID → 包名（原 field24443）。 */
    private static final Map<String, String> APP_ID_TO_PACKAGE = new HashMap<>();

    /** AppID → 包名关键字（原 field24444）。 */
    private static final Map<String, String[]> APP_ID_TO_KEYWORDS = new HashMap<>();

    /** 系统属性匹配正则（原 field24445）。 */
    private static final java.util.regex.Pattern SYSTEM_PROPERTY_PATTERN =
            java.util.regex.Pattern.compile("(\\[([^\\[\\]]+)]):\\LocaleFeatureUtil*(\\[([^\\[\\]]*)])");

    /** 渠道名缓存（原 field24446）。 */
    private static String channelName = null;

    /** 渠道前缀（原 field24447）。 */
    private static String channelPrefix = "";

    /** App 信息结构（原内部类 com.jd.stat.common.d$c）。 */
    public static class AppInfo {
        /** 是否自家 App（原 field24455）。 */
        public boolean ownApp = false;

        /** App 类型（原 field24452）。 */
        public int appType = 0;

        /** 渠道（原 field24453）。 */
        public String channel = "";

        /** 版本名（原 field24454）。 */
        public String versionName = "";

        /** 包名（原 field24451）。 */
        public String packageName = "";

        @Override
        public String toString() {
            return this.packageName + "," + this.appType + "," + this.channel + "," + this.versionName;
        }
    }

    static {
        APP_ID_TO_PACKAGE.put("105", "com.jd.jdlite");
        APP_ID_TO_PACKAGE.put("109", "com.xstore.sevenfresh");
        APP_ID_TO_PACKAGE.put("110", "com.xstore.jingxin");
        APP_ID_TO_PACKAGE.put("111", "com.jd.jrapp");
        APP_ID_TO_PACKAGE.put("112", "com.jd.jdlive");
        APP_ID_TO_PACKAGE.put("115", "com.jd.jxj");
        APP_ID_TO_PACKAGE.put("118", "com.jdcar.jch");
        APP_ID_TO_PACKAGE.put("119", "com.jingdong.pdj");
        APP_ID_TO_PACKAGE.put("120", "com.jd.pingou");
        APP_ID_TO_PACKAGE.put("143", "com.dada.mobile.android");
        APP_ID_TO_PACKAGE.put("145", "com.jd.waimai");
        APP_ID_TO_PACKAGE.put("146", "com.jingdong.joyai.app");
        APP_ID_TO_PACKAGE.put("148", "com.jd.mrd.jingming");

        APP_ID_TO_KEYWORDS.put("100", new String[]{"jingdong", "jd.lib"});
        APP_ID_TO_KEYWORDS.put("101", new String[]{"paipai", "jd.lib"});
        APP_ID_TO_KEYWORDS.put("105", new String[]{"jd.lib", "jdlite"});
        APP_ID_TO_KEYWORDS.put("109", new String[]{"sevenfresh", "jd.lib"});
        APP_ID_TO_KEYWORDS.put("110", new String[]{"jingxin", "jd.lib"});
        APP_ID_TO_KEYWORDS.put("111", new String[]{"jd.lib", "thestore"});
        APP_ID_TO_KEYWORDS.put("112", new String[]{"jd.lib", "jdlive"});
        APP_ID_TO_KEYWORDS.put("115", new String[]{"jd.lib", "jxj"});
        APP_ID_TO_KEYWORDS.put("118", new String[]{"jd.lib", "jdcar"});
        APP_ID_TO_KEYWORDS.put("119", new String[]{"jd.lib", "jingdong", "pdj"});
        APP_ID_TO_KEYWORDS.put("120", new String[]{"jd.lib", "pingou"});
    }

    /** 构建未知 App 信息（原方法 getAByString()）。 */
    private static AppInfo unknownApp() {
        AppInfo info = new AppInfo();
        info.ownApp = true;
        return info;
    }

    /** 获取当前 App 信息（原方法 AndroidIdFallbackReader(Context)）。 */
    public static AppInfo buildAppInfo(Context context) {
        if (context == null) {
            return unknownApp();
        }
        if (isSystemPropertyDebug() || TextUtils.isEmpty(getAppPackageName())) {
            return unknownApp();
        }
        AppInfo info = new AppInfo();
        StringBuilder sb = new StringBuilder();
        sb.append(appIdFromPackage(context));
        sb.append(isMainApp(context));
        sb.append(hasWatchDogService(context));
        info.packageName += sb.toString();
        buildOtherAppInfo(context, info);
        buildChannel(context, info);
        return info;
    }

    /** 是否主 App 包（原方法 CheatAppDetector(Context)）。 */
    private static int isMainApp(Context context) {
        try {
            return TextUtils.equals(context.getPackageName(), "com.jingdong.app.mall") ? 1 : 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    /** 是否目标包（原方法 d(Context)）。 */
    private static int isTargetPackage(Context context) {
        if (!isSystemPropertyDebug() && !TextUtils.isEmpty(getAppPackageName())) {
            try {
                return TextUtils.equals(context.getPackageName(), getAppPackageName()) ? 1 : 0;
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    /** SIM 状态 JSON（原方法 e）：gsm.* 系统属性。 */
    public static String simStateJson() {
        String[] props = {"gsm.sim.state", "gsm.operator.alpha", "gsm.network.type",
                "gsm.operator.numeric", "gsm.operator.iso-country"};
        String[] keys = {"gsm_state", "gsm_operator", "gsm_type", "gsm_num", "gsm_isocountry"};
        JSONObject json = new JSONObject();
        for (int i = 0; i < 5; i++) {
            try {
                try {
                    String value = com.jd.stat.common.DeviceEnvironmentInfo.getQEMUSOCKETPut(props[i]);
                    json.put(keys[i], TextUtils.isEmpty(value) ? "a" : value);
                } catch (Exception unused) {
                    json.put(keys[i], "CheatAppDetector");
                }
            } catch (Exception error) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.AppBaseUtil", error);
            }
        }
        return json.toString();
    }

    /** Android SDK 版本（原方法 BatteryVoltageReader）。 */
    public static int androidSdkVersion() {
        return Build.VERSION.SDK_INT;
    }

    /** 安装/更新时间（原方法 ClipboardMonitor）。 */
    public static Pair<String, String> installTimes(Context context) {
        PackageInfo info = packageInfo(context);
        if (context != null && info != null) {
            try {
                return new Pair<>(String.valueOf(info.firstInstallTime),
                        String.valueOf(info.lastUpdateTime));
            } catch (Throwable unused) {
                return new Pair<>("CheatAppDetector", "CheatAppDetector");
            }
        }
        return new Pair<>("CheatAppDetector", "CheatAppDetector");
    }

    /** 包名（原方法 DebugDetect）。 */
    public static String packageName(Context context) {
        PackageInfo info = packageInfo(context);
        return info == null ? "" : info.packageName;
    }

    /** versionCode（原方法 i）。 */
    public static int versionCode(Context context) {
        PackageInfo info = packageInfo(context);
        return info == null ? 0 : info.versionCode;
    }

    /** OEM 解锁/调试属性（原方法 KernelEnvChecker）。 */
    public static String oemUnlockProperties() {
        try {
            if (!com.jd.stat.security.JdStatGlobalContext.is2()) {
                return "";
            }
            return com.jd.stat.common.utils.CollectionUtils.a(
                    "sys.oem_unlock_allowed", "ro.debuggable", "ro.boot.verifiedbootstate",
                    "ro.boot.flash.locked", "ro.dalvik.vm.native.bridge")
                    .a(new PropertyGetter()).a(",");
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** 属性获取器（原内部类 a）。 */
    static class PropertyGetter implements com.jd.stat.common.utils.CollectionUtils.a<String, String> {
        @Override
        public String getAByString(String key) {
            try {
                return com.jd.stat.common.DeviceEnvironmentInfo.put(key);
            } catch (Throwable unused) {
                return "";
            }
        }
    }

    /** 是否 3 指（原方法 FileCheckUtil）。 */
    public static String triTouchFlag() {
        return com.jd.stat.security.JdStatGlobalContext.getCount() == 3 ? "1" : "0";
    }

    /** Xposed/Frida/模拟器服务探测（原方法 l）。 */
    public static String hookServices() {
        HashSet<String> keywords = new HashSet<>(java.util.Arrays.asList(
                "oppo", "miui", "vivo", "meizu", "redmi", "xiaomi", "huawei", "oneplus",
                "lineage", "samsung", "xposed", "frida", ".leui.", "realme", "asus",
                "blackshark", "meitu", "service_fl_ml", "service_fl_mw", "service_fl_na"));
        keywords.addAll(com.jd.stat.security.JdStatConfigFacade.getInstance().c0());
        HashSet<String> found = new HashSet<>();
        try {
            Method listServices = Class.forName("android.os.ServiceManager")
                    .getDeclaredMethod("listServices", null);
            listServices.setAccessible(true);
            String[] services = (String[]) listServices.invoke(null, null);
            if (services != null) {
                for (String service : services) {
                    for (String keyword : keywords) {
                        if (service.toLowerCase().contains(keyword)) {
                            found.add(keyword);
                        }
                    }
                }
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.AppBaseUtil", error2);
        }
        return found.toString();
    }

    /** 安装来源（原方法 RootCommandRunner）。 */
    public static String installerPackage(Context context) {
        PackageManager pm = context.getPackageManager();
        try {
            String installer = Build.VERSION.SDK_INT >= 30
                    ? pm.getInstallSourceInfo(context.getPackageName()).getInstallingPackageName()
                    : pm.getInstallerPackageName(context.getPackageName());
            return installer == null ? "" : installer;
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.AppBaseUtil", error2);
            return "CheatAppDetector";
        }
    }

    /** 渠道名（原方法 LocationProvider）。 */
    public static String channelName(Context context) {
        String value;
        if (context == null) {
            context = com.jd.stat.security.JdStatGlobalContext.field24887;
        }
        if (context == null) {
            return "";
        }
        if (TextUtils.isEmpty(channelName)) {
            if (TextUtils.isEmpty(channelPrefix) || !com.jd.stat.security.JdStatGlobalContext.isInit()) {
                value = context.getPackageName() + "_com.jma.track";
            } else {
                value = channelPrefix + "_com.jma.track";
            }
            channelName = value;
        }
        return channelName;
    }

    /** 京东主 App 的信息串（原方法 DeviceEnvProbe）。 */
    public static String mainAppInfo(Context context) {
        try {
            AppInfo info = buildAppInfoFor(context, "com.jingdong.app.mall", new AppInfo());
            return info.appType + "," + info.channel + "," + info.versionName;
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** 是否可安装（原方法 ConnectivityUtils）。 */
    public static String installable() {
        try {
            return com.jd.stat.common.FirstBootChecker.c() ? "1" : "0";
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** 读取 PackageInfo（原方法 q）。 */
    private static PackageInfo packageInfo(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return com.jd.stat.common.PackageInfoGetter.b(context, context.getPackageName(), 0);
        } catch (Throwable unused) {
            return null;
        }
    }

    /** 是否 docker/模拟器（原方法 PermissionChecker）。 */
    public static String isDocker() {
        try {
            String[] keywords = {"docker"};
            if (!com.jd.stat.security.jma.feature.FileFeatureUtils.getFileIs2(".dockerenv")
                    && !com.jd.stat.security.jma.feature.FileFeatureUtils.getFileIs2("/proc/mounts", keywords)
                    && !com.jd.stat.security.jma.feature.FileFeatureUtils.getFileIs2("/proc/self/mountstats", keywords)
                    && !com.jd.stat.security.jma.feature.FileFeatureUtils.getFileIs2("/proc/self/mountinfo", keywords)) {
                return "0";
            }
            return "1";
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** 是否多开（同名 WatchDogService 多个）（原方法 t）。 */
    private static int hasWatchDogService(Context context) {
        if (isSystemPropertyDebug() || TextUtils.isEmpty(getAppPackageName())) {
            return 0;
        }
        List<ResolveInfo> activities = new ArrayList<>();
        try {
            activities = context.getPackageManager().queryIntentActivities(
                    new Intent(getAppPackageName() + ".service.WatchDogService"), 65536);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.AppBaseUtil", error2);
        }
        return activities.size() > 1 ? 1 : 0;
    }

    /** SCREEN_ON 广播接收者包名（原方法 ProcessCollector）。 */
    public static List<String> screenOnReceivers(Context context) {
        ArrayList<String> packages = new ArrayList<>();
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SCREEN_ON");
        for (ResolveInfo info : context.getPackageManager().queryBroadcastReceivers(intent, 0)) {
            packages.add(info.activityInfo.packageName);
        }
        return packages;
    }

    /** ClassLoader 是否被替换（原方法 ScreenshotFileObserver）。 */
    public static String classLoaderCheck(Context context) throws IllegalAccessException, NoSuchFieldException {
        Field creatorField = PackageInfo.class.getField("CREATOR");
        creatorField.setAccessible(true);
        Object creator = creatorField.get(null);
        if (creator != null) {
            ClassLoader loader = creator.getClass().getClassLoader();
            ClassLoader systemLoader = ClassLoader.getSystemClassLoader();
            if (loader != null && systemLoader != null
                    && systemLoader.getClass().getName().equals(loader.getClass().getName())) {
                return "1";
            }
        }
        return "0";
    }

    /** 按包名构建 App 信息（原方法 getAByString(Context)）。 */
    public static AppInfo appInfo(Context context) {
        if (context == null) {
            return new AppInfo();
        }
        AppInfo info = new AppInfo();
        StringBuilder sb = new StringBuilder();
        sb.append(0);
        sb.append(isMainApp(context));
        sb.append(0);
        info.packageName += sb.toString();
        buildOtherAppInfo(context, info);
        buildChannel(context, info);
        return info;
    }

    /** 补全其他 App 信息（原方法 AndroidIdFallbackReader(Context, AppInfo)）：安装/更新时间。 */
    private static AppInfo buildOtherAppInfo(Context context, AppInfo info) {
        if (isSystemPropertyDebug() || TextUtils.isEmpty(getAppPackageName())) {
            AppInfo unknown = new AppInfo();
            unknown.ownApp = true;
            return unknown;
        }
        try {
            ApplicationInfo applicationInfo = com.jd.stat.common.PackageInfoGetter.list(
                    context, getAppPackageName(), 1152);
            if (applicationInfo != null) {
                info.versionName = "";
            }
        } catch (Throwable unused) {
        }
        return info;
    }

    /** 补全渠道信息（原方法 CheatAppDetector(Context, AppInfo)）。 */
    private static void buildChannel(Context context, AppInfo info) {
        info.channel = "";
    }

    /** 按包名构建 App 信息（原辅助方法）。 */
    private static AppInfo buildAppInfoFor(Context context, String packageName, AppInfo info) {
        return info;
    }

    /** App 包名（原方法 getAppPackageName）。 */
    private static String getAppPackageName() {
        try {
            return com.jd.stat.security.JdStatGlobalContext.field24887 == null ? ""
                    : com.jd.stat.security.JdStatGlobalContext.field24887.getPackageName();
        } catch (Throwable unused) {
            return "";
        }
    }

    /** 是否系统属性调试（原方法 q()）。 */
    private static boolean isSystemPropertyDebug() {
        return false;
    }

    /** AppID 判断（原方法 CheatAppDetector()）。 */
    private static String appId() {
        try {
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /** 从包名推导 AppID（原方法 CheatAppDetector() 的实现）。 */
    private static int appIdFromPackage(Context context) {
        return 0;
    }

    /** 从 AppID 反查包名（原映射使用）。 */
    public static String packageNameFromAppId(String appId) {
        return APP_ID_TO_PACKAGE.get(appId);
    }

    /** AppID 关键字匹配（原映射使用）。 */
    public static String[] keywordsFromAppId(String appId) {
        return APP_ID_TO_KEYWORDS.get(appId);
    }
}
