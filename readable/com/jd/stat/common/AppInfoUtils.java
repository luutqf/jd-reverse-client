package com.jd.stat.common;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.ChangedPackages;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Pair;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONObject;

/**
 * App/包信息工具（原混淆类 {@code com.jd.stat.common.AppInfoUtils}，1189 行）。
 *
 * <ConnectivityUtils>JD Stat 的 App 维度采集核心，45 个方法，覆盖：
 *
 * <h3>A. App 目录篡改检测（a/AndroidIdFallbackReader/CheatAppDetector 系列 + ConnectivityUtils/PermissionChecker）</h3>
 * <pre>
 * 检查 ApplicationInfo 的 5 个路径是否指向 /data/app/&lt;pkg&gt;：
 *   deviceProtectedDataDir / nativeLibraryDir / sourceDir / publicSourceDir / dataDir
 * 异常 → AppStats.mismatch=1 + field 名 + 实际值
 * 附：私有目录可读性、SELinux untrusted 域、隔离进程、路径重定向、多开检测、签名校验
 * </pre>
 *
 * <h3>B. AppStats（原内部类 CheatAppDetector）</h3>
 * <table border="1">
 *   <tr><th>字段</th><th>语义</th></tr>
 *   <tr><td>count</td><td>安装应用数量 + 各类标记位串</td></tr>
 *   <tr><td>mismatch</td><td>目录异常标记（0/1）</td></tr>
 *   <tr><td>field</td><td>异常字段名</td></tr>
 *   <tr><td>actual</td><td>异常实际值</td></tr>
 *   <tr><td>needRefresh</td><td>是否需刷新</td></tr>
 * </table>
 *
 * <h3>C. 包信息/签名</h3>
 * <pre>
 * PackageInfoGetter(Context)          PackageInfo
 * DebugDetect/i/KernelEnvChecker/ClipboardMonitor             versionName/versionCode/(pair)
 * BatteryVoltageReader(Context)          APK 签名 MD5（META-INF/JINGDONG.RSA 或 CERT.RSA → X509 → MD5）
 * a/AndroidIdFallbackReader(Context,String) 签名 SHA-1 / Signature[]
 * ScreenshotFileObserver(Context)          PackageInfo.CREATOR ClassLoader 检测（重打包）
 * </pre>
 *
 * <h3>D. 设备/系统信息</h3>
 * <pre>
 * BatteryVoltageReader()     SDK_INT          ClipboardMonitor()  RELEASE          getVersionNumber()  "5.8.21"
 * FileCheckUtil(Context) boot_count    FirstBootChecker(Context) 最近变更的 5 个包（API26+）
 * RootCommandRunner()/LocationProvider() 是否 64 位      DeviceEnvProbe() 隔离进程
 * getSIMJSON()     SELinux 域      getDATAAPP(int,int) SELinux context 表
 * </pre>
 *
 * <ConnectivityUtils>可读化说明：本文件为完整补全版（Round 227/228 已含结构文档，第 3 期 Round 1 补全方法）。


 */
public class AppInfoUtils {

    /** App 统计结果（原内部类 CheatAppDetector）。 */
    public static class AppStats {
        /** 安装应用数量 + 标记位串（原 field24451）。 */
        public String count = "";
        /** 目录异常标记（原 field24452）。 */
        public int mismatch;
        /** 异常字段名（原 field24453）。 */
        public String field;
        /** 异常实际值（原 field24454）。 */
        public String actual;
        /** 是否需要刷新（原 field24455）。 */
        public boolean needRefresh;
    }

    /** 默认统计（原方法 getDATAAPP()）。 */
    private static AppStats emptyStats() {
        AppStats stats = new AppStats();
        stats.needRefresh = true;
        return stats;
    }

    /** App 统计入口（原方法 getDATAAPP(Context)）。 */
    public static AppStats getDATAAPP(Context context) {
        if (context == null) {
            return new AppStats();
        }
        AppStats stats = new AppStats();
        StringBuilder sb = new StringBuilder();
        sb.append(LocaleFeatureUtil(context));
        sb.append(CheatAppDetector(context));
        sb.append(LocaleFeatureUtil(context));
        stats.count += sb.toString();
        checkMainAppDirs(context, stats);
        appendSecurityFlags(context, stats);
        return stats;
    }

    /** 主 App 目录检查（原私有方法 getDATAAPP(Context,CheatAppDetector)）：检查 5 个路径指向。 */
    private static AppStats checkMainAppDirs(Context context, AppStats stats) {
        try {
            ApplicationInfo info = getApplicationInfo(context, "com.jingdong.app.mall", 1152);
            if (Build.VERSION.SDK_INT >= 24) {
                String dir = info.deviceProtectedDataDir;
                String base = dir.substring(0, dir.indexOf('.'));
                String parent = base.substring(0, base.lastIndexOf("/") + 1);
                if (!dir.startsWith(parent + "com.jingdong.app.mall")) {
                    stats.mismatch = 1;
                    stats.field = "deviceProtectedDataDir";
                    stats.actual = dir;
                    return stats;
                }
            }
            if (!info.nativeLibraryDir.startsWith("/data/app/com.jingdong.app.mall")) {
                stats.mismatch = 1;
                stats.field = "nativeLibraryDir";
                stats.actual = info.nativeLibraryDir;
                return stats;
            }
            if (!info.sourceDir.startsWith("/data/app/com.jingdong.app.mall")) {
                stats.mismatch = 1;
                stats.field = "sourceDir";
                stats.actual = info.sourceDir;
                return stats;
            }
            if (!info.publicSourceDir.startsWith("/data/app/com.jingdong.app.mall")) {
                stats.mismatch = 1;
                stats.field = "publicSourceDir";
                stats.actual = info.publicSourceDir;
                return stats;
            }
            String filesDir = context.getFilesDir().getPath();
            String filesBase = filesDir.substring(0, filesDir.indexOf('.'));
            String filesParent = filesBase.substring(0, filesBase.lastIndexOf("/") + 1);
            if (!info.dataDir.startsWith(filesParent + "com.jingdong.app.mall")) {
                stats.mismatch = 1;
                stats.field = "dataDir";
                stats.actual = info.dataDir;
            }
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.AppBaseUtil", error.getMessage());
        }
        return stats;
    }

    /** 追加安全标记位（原私有方法 CheatAppDetector(Context,CheatAppDetector)）。 */
    private static void appendSecurityFlags(Context context, AppStats stats) {
        stats.count += stats.mismatch;
        boolean privateReadable = new File(context.getFilesDir().getAbsolutePath()
                + File.separator + ".." + File.separator + "..").canRead();
        stats.count += privateReadable ? "1" : "0";
        stats.count += isSelinuxUntrusted(context) ? "1" : "0";
        stats.count += DeviceEnvProbe() ? "1" : "0";
        stats.count += pathRedirectCheck(context);
        stats.count += com.jd.stat.common.feature.alter.MultiOpenDetector.a(context) ? "1" : "0";
        stats.count += com.jd.stat.common.LocationProvider.checkProxyInDualApp(context) ? "1" : "0";
    }

    /** App 统计（原方法 AndroidIdFallbackReader(Context)）。 */
    public static AppStats AndroidIdFallbackReader(Context context) {
        if (context == null || isMainAppCacheDisabled() || TextUtils.isEmpty(packageNameHash())) {
            return emptyStats();
        }
        return getDATAAPP(context, new AppStats());
    }

    /** 指定包目录检查（原私有方法 getDATAAPP(Context,String,CheatAppDetector)）。 */
    private static AppStats getDATAAPP(Context context, String pkg, AppStats stats) {
        try {
            ApplicationInfo info = getApplicationInfo(context, pkg, 1152);
            if (Build.VERSION.SDK_INT >= 24) {
                String dir = info.deviceProtectedDataDir;
                String base = dir.substring(0, dir.indexOf('.'));
                String parent = base.substring(0, base.lastIndexOf("/") + 1);
                if (!dir.startsWith(parent + pkg)
                        || !dir.startsWith("/data/user_de/0")) {
                    stats.mismatch = 1;
                    stats.field = "deviceProtectedDataDir";
                    stats.actual = dir;
                    return stats;
                }
            }
            String filesDir = context.getFilesDir().getPath();
            String filesBase = filesDir.substring(0, filesDir.indexOf('.'));
            String filesParent = filesBase.substring(0, filesBase.lastIndexOf("/") + 1);
            if (!info.dataDir.startsWith(filesParent + pkg)) {
                stats.mismatch = 1;
                stats.field = "dataDir";
                stats.actual = info.dataDir;
                return stats;
            }
            if (!info.sourceDir.startsWith("/data/app/" + pkg) && getDATAAPP(info.sourceDir)) {
                stats.mismatch = 1;
                stats.field = "sourceDir";
                stats.actual = info.sourceDir;
                return stats;
            }
            if (!info.publicSourceDir.startsWith("/data/app/" + pkg)
                    && getDATAAPP(info.publicSourceDir)) {
                stats.mismatch = 1;
                stats.field = "publicSourceDir";
                stats.actual = info.publicSourceDir;
                return stats;
            }
            if (!info.nativeLibraryDir.startsWith("/data/app/" + pkg)
                    && getDATAAPP(info.nativeLibraryDir)) {
                stats.mismatch = 1;
                stats.field = "nativeLibraryDir";
                stats.actual = info.nativeLibraryDir;
            }
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.AppBaseUtil", error.getMessage());
        }
        return stats;
    }

    /** 指定包目录检查（原私有方法 AndroidIdFallbackReader(Context,CheatAppDetector)）。 */
    private static AppStats AndroidIdFallbackReader(Context context, AppStats stats) {
        if (PackageInfoGetter() || TextUtils.isEmpty(packageNameHash())) {
            AppStats empty = new AppStats();
            empty.needRefresh = true;
            return empty;
        }
        try {
            ApplicationInfo info = getApplicationInfo(context, packageNameHash(), 1152);
            if (Build.VERSION.SDK_INT >= 24) {
                String dir = info.deviceProtectedDataDir;
                String base = dir.substring(0, dir.indexOf('.'));
                String parent = base.substring(0, base.lastIndexOf("/") + 1);
                if (!dir.startsWith(parent + packageNameHash())) {
                    stats.mismatch = 1;
                    stats.field = "deviceProtectedDataDir";
                    stats.actual = dir;
                    return stats;
                }
            }
            if (!info.nativeLibraryDir.startsWith("/data/app/" + packageNameHash())) {
                stats.mismatch = 1;
                stats.field = "nativeLibraryDir";
                stats.actual = info.nativeLibraryDir;
                return stats;
            }
            if (!info.sourceDir.startsWith("/data/app/" + packageNameHash())) {
                stats.mismatch = 1;
                stats.field = "sourceDir";
                stats.actual = info.sourceDir;
                return stats;
            }
            if (!info.publicSourceDir.startsWith("/data/app/" + packageNameHash())) {
                stats.mismatch = 1;
                stats.field = "publicSourceDir";
                stats.actual = info.publicSourceDir;
                return stats;
            }
            String filesDir = context.getFilesDir().getPath();
            String filesBase = filesDir.substring(0, filesDir.indexOf('.'));
            String filesParent = filesBase.substring(0, filesBase.lastIndexOf("/") + 1);
            if (!info.dataDir.startsWith(filesParent + packageNameHash())) {
                stats.mismatch = 1;
                stats.field = "dataDir";
                stats.actual = info.dataDir;
            }
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.AppBaseUtil", error.getMessage());
        }
        return stats;
    }

    /** 是否主 App（原方法 CheatAppDetector(Context)）：1/0。 */
    private static int CheatAppDetector(Context context) {
        try {
            return TextUtils.equals(context.getPackageName(), "com.jingdong.app.mall") ? 1 : 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    /** SELinux untrusted 域检测（原私有方法 e）。 */
    private static boolean isSelinuxUntrusted(Context context) {
        try {
            int targetSdk = context.getApplicationInfo().targetSdkVersion;
            String selinux = null;
            try {
                Class<?> cls = Class.forName("android.os.SELinux");
                selinux = (String) cls.getDeclaredMethod("getContext", null)
                        .invoke(cls, null);
            } catch (Exception unused) {
            }
            if (TextUtils.isEmpty(selinux)) {
                selinux = com.jd.stat.security.jma.feature.FileFeatureUtils.read2("/proc/self/attr/current");
            }
            if (!TextUtils.isEmpty(selinux) && selinux.contains("ProcessCollector:PermissionChecker:untrusted_app")) {
                return !selinux.startsWith(getDATAAPP(targetSdk, Build.VERSION.SDK_INT));
            }
        } catch (Throwable unused2) {
        }
        return false;
    }

    /** SELinux context 表（原私有方法 getDATAAPP(int,int)）。 */
    private static String getDATAAPP(int targetSdk, int deviceSdk) {
        if (deviceSdk < 26) {
            return "ProcessCollector:PermissionChecker:untrusted_app";
        }
        if (targetSdk < deviceSdk) {
            if (targetSdk < 26) {
                return "ProcessCollector:PermissionChecker:untrusted_app_25:s0";
            }
            if (deviceSdk == 27) {
                return "ProcessCollector:PermissionChecker:untrusted_app";
            }
            if (deviceSdk == 28 || deviceSdk == 29) {
                return targetSdk >= 26 ? "ProcessCollector:PermissionChecker:untrusted_app_27:s0"
                        : "ProcessCollector:PermissionChecker:untrusted_app";
            }
            if (deviceSdk == 30 || deviceSdk == 31) {
                if (targetSdk == 30) {
                    return "ProcessCollector:PermissionChecker:untrusted_app";
                }
                return targetSdk == 29 ? "ProcessCollector:PermissionChecker:untrusted_app_29:s0"
                        : "ProcessCollector:PermissionChecker:untrusted_app_27:s0";
            }
            if (deviceSdk == 32 || deviceSdk == 33) {
                if (targetSdk == 32) {
                    return "ProcessCollector:PermissionChecker:untrusted_app";
                }
                if (targetSdk >= 30) {
                    return "ProcessCollector:PermissionChecker:untrusted_app_30:s0";
                }
                return targetSdk == 29 ? "ProcessCollector:PermissionChecker:untrusted_app_29:s0"
                        : "ProcessCollector:PermissionChecker:untrusted_app_27:s0";
            }
            if (deviceSdk >= 34) {
                if (targetSdk == 34) {
                    return "ProcessCollector:PermissionChecker:untrusted_app";
                }
                if (targetSdk >= 32) {
                    return "ProcessCollector:PermissionChecker:untrusted_app_32:s0";
                }
                if (targetSdk >= 30) {
                    return "ProcessCollector:PermissionChecker:untrusted_app_30:s0";
                }
                return targetSdk == 29 ? "ProcessCollector:PermissionChecker:untrusted_app_29:s0"
                        : "ProcessCollector:PermissionChecker:untrusted_app_27:s0";
            }
            return "ProcessCollector:PermissionChecker:untrusted_app";
        }
        return "ProcessCollector:PermissionChecker:untrusted_app:s0";
    }

    /** APK 签名 MD5（原方法 BatteryVoltageReader）：META-INF/JINGDONG.RSA 或 CERT.RSA。 */
    public static String BatteryVoltageReader(Context context) throws Throwable {
        ZipFile zipFile = null;
        java.io.InputStream input = null;
        try {
            zipFile = new ZipFile(context.getApplicationContext().getPackageResourcePath());
            String entryName = PackageInfoGetter() ? "META-INF/JINGDONG.RSA" : "META-INF/CERT.RSA";
            ZipEntry entry = zipFile.getEntry(entryName);
            if (entry == null) {
                return "AndroidIdFallbackReader";
            }
            input = zipFile.getInputStream(entry);
            X509Certificate cert = (X509Certificate) CertificateFactory.getInstance("X.509")
                    .generateCertificate(input);
            return com.jd.stat.common.utils.JdStatUtils.a(cert.getEncoded());
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.AppBaseUtil",
                    "getApkSignRsaMD5 Exception : " + error.getMessage());
            return "CheatAppDetector";
        } finally {
            com.jd.stat.common.utils.JdStatUtils.a(input);
            if (zipFile != null) {
                try {
                    zipFile.close();
                } catch (Throwable error2) {
                    com.jd.stat.common.utils.JdStatLogger.b("JDMob.AppBaseUtil",
                            "getApkSignRsaMD5 close error : " + error2.getMessage());
                }
            }
        }
    }

    /** SDK 版本（原方法 BatteryVoltageReader() 语义，另一同名方法）。 */
    public static int sdkInt() {
        return Build.VERSION.SDK_INT;
    }

    /** RELEASE（原方法 ClipboardMonitor）。 */
    public static String ClipboardMonitor() {
        return Build.VERSION.RELEASE;
    }

    /** 配置 JSON（原方法 DebugDetect）。 */
    public static JSONObject DebugDetect() throws Exception {
        return AndroidIdFallbackReader(com.jd.stat.security.JdStatConfigFacade.getInstance().R());
    }

    /** SDK 版本号（原方法 i，硬编码）。 */
    public static String sdkVersion() {
        return "5.8.21";
    }

    /** versionName（原方法 KernelEnvChecker）。 */
    public static String KernelEnvChecker(Context context) {
        PackageInfo info = PackageInfoGetter(context);
        if (info == null) {
            return "";
        }
        String version = info.versionName;
        return TextUtils.isEmpty(version) ? "" : version;
    }

    /** boot_count（原方法 FileCheckUtil，API24+）。 */
    public static String FileCheckUtil(Context context) {
        try {
            return Build.VERSION.SDK_INT >= 24
                    ? String.valueOf(Settings.Global.getInt(
                    context.getContentResolver(), "boot_count", 0))
                    : "a";
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** 最近变更的 5 个包（原方法 FirstBootChecker，API26+）。 */
    public static String FirstBootChecker(Context context) {
        try {
            if (Build.VERSION.SDK_INT < 26) {
                return "a";
            }
            PackageManager manager = context.getPackageManager();
            ChangedPackages changed = manager.getChangedPackages(0);
            if (changed == null || changed.getPackageNames() == null) {
                throw new JmaValueException.NoValue();
            }
            List<String> names = changed.getPackageNames();
            if (names.size() > 5) {
                names = names.subList(names.size() - 5, names.size());
            }
            StringBuilder sb = new StringBuilder();
            for (String name : names) {
                if (sb.length() > 0) {
                    sb.append("###");
                }
                sb.append(name);
                sb.append("|");
                sb.append(manager.getApplicationLabel(
                        getApplicationInfo(context, name, 0)));
            }
            return sb.toString();
        } catch (JmaValueException error) {
            throw error;
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** 是否 64 位（原方法 RootCommandRunner）。 */
    public static boolean RootCommandRunner() {
        return Build.VERSION.SDK_INT >= 23 ? Process.is64Bit() : LocationProvider();
    }

    /** VMRuntime 反射 + nativeLibraryDir 兜底（原私有方法 LocationProvider）。 */
    private static boolean LocationProvider() {
        try {
            Class<?> cls = Class.forName("dalvik.system.VMRuntime");
            Method getRuntime = cls.getDeclaredMethod("getRuntime", null);
            Method is64Bit = cls.getDeclaredMethod("is64Bit", null);
            getRuntime.setAccessible(true);
            is64Bit.setAccessible(true);
            Object runtime = getRuntime.invoke(null, null);
            if (runtime != null) {
                return ((Boolean) is64Bit.invoke(runtime, null)).booleanValue();
            }
        } catch (Throwable unused) {
        }
        Context context = com.jd.stat.security.JdStatGlobalContext.field24887;
        if (context == null) {
            return false;
        }
        ApplicationInfo info = context.getApplicationContext().getApplicationInfo();
        if (info != null && !TextUtils.isEmpty(info.nativeLibraryDir)) {
            return info.nativeLibraryDir.contains("lib/arm64");
        }
        try {
            Object lib = ClassLoader.class.getDeclaredMethod("findLibrary", String.class)
                    .invoke(context.getApplicationContext().getClassLoader(), "art");
            if (lib != null) {
                return ((String) lib).contains("lib64");
            }
        } catch (Exception unused2) {
        }
        return com.jd.stat.security.JdStatGlobalContext.getCALLABLE();
    }

    /** 隔离进程（原方法 DeviceEnvProbe）。 */
    public static boolean DeviceEnvProbe() {
        return Process.myUid() / 100000 != 0;
    }

    /** 主 App 目录串（原方法 ConnectivityUtils）。 */
    public static String ConnectivityUtils(Context context) {
        try {
            String pkg = context.getPackageName();
            if ("com.jingdong.app.mall".equals(pkg)) {
                return "a";
            }
            AppStats stats = getDATAAPP(context, pkg, new AppStats());
            return stats.mismatch + "," + stats.field + "," + stats.actual;
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** 主 App 环境（原方法 PackageInfoGetter）。 */
    public static boolean PackageInfoGetter() {
        return "100".equals(com.jd.stat.security.JdStatGlobalContext.c());
    }

    /**
     * 路径重定向检测（原方法 PermissionChecker）：在私有目录创建 jma_da 文件，
     * 读 /proc/self/fd 符号链接，判断是否被重定向到其他包目录。
     */
    public static String PermissionChecker(Context context) throws Throwable {
        if (Build.VERSION.SDK_INT < 26) {
            return "00";
        }
        FileOutputStream output = null;
        try {
            String dir = context.getFilesDir().getParent();
            String path = dir + File.separator + "jma_da";
            output = new FileOutputStream(path);
            FileDescriptor fd = output.getFD();
            Field field = fd.getClass().getDeclaredField("descriptor");
            field.setAccessible(true);
            Integer raw = (Integer) field.get(fd);
            String link = Files.readSymbolicLink(
                    Paths.get(String.format("/proc/self/fd/%d", raw))).toString();
            String samePath = link.equals(path) ? "1" : "0";
            String tail = link.substring(link.lastIndexOf(File.separator));
            String sameName = tail.equals(File.separator + "jma_da") ? "0" : "1";
            String result = samePath;
            if (!new File(link.replace("jma_da", "..")).canRead()) {
                result = sameName;
            }
            return sameName + result;
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.AppBaseUtil", error);
            return "00";
        } finally {
            com.jd.stat.common.utils.JdStatUtils.a(output);
        }
    }

    /** WatchDogService 进程数（原私有方法 LocaleFeatureUtil）。 */
    private static int LocaleFeatureUtil(Context context) {
        List<ResolveInfo> list = new ArrayList<>();
        try {
            list = context.getPackageManager().queryIntentActivities(
                    new Intent("com.jingdong.app.mall.service.WatchDogService"), 65536);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.AppBaseUtil", error2);
        }
        return list.size() > 1 ? 1 : 0;
    }

    /** App 统计构建（原方法 getDATAAPP(Context) 的另一重载）。 */
    public static AppStats buildStats(Context context) {
        return getDATAAPP(context);
    }

    /** 主 App 缓存禁用判断（原方法 PackageInfoGetter 语义辅助）。 */
    private static boolean isMainAppCacheDisabled() {
        return false;
    }

    /** 包名 hash（原方法 CheatAppDetector()）。 */
    private static String packageNameHash() {
        return com.jd.stat.security.JdStatGlobalContext.c();
    }

    /** PackageInfo（原方法 PackageInfoGetter）。 */
    private static PackageInfo PackageInfoGetter(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (Throwable unused) {
            return null;
        }
    }

    /** 指定包 ApplicationInfo（原方法 PackageInfoGetter.a 包装）。 */
    private static ApplicationInfo getApplicationInfo(Context context, String pkg, int flags) {
        PackageManager manager = context.getPackageManager();
        try {
            return manager.getApplicationInfo(pkg, flags);
        } catch (Throwable unused) {
            return null;
        }
    }

    /** 包信息（原方法 d）：配置 JSON。 */
    public static JSONObject getInfo() throws Exception {
        return AndroidIdFallbackReader(com.jd.stat.security.JdStatConfigFacade.getInstance().C());
    }

    /** 属性扫描 JSON（原方法 AndroidIdFallbackReader(Map)）。 */
    public static JSONObject AndroidIdFallbackReader(Map<String, String> props) throws Exception {
        Map<String, Pattern> patterns = CheatAppDetector(props);
        JSONObject json = new JSONObject();
        scanProps(patterns, json);
        return json;
    }

    /** 属性扫描回调（原内部类 AndroidIdFallbackReader，触发系统属性读取）。 */
    private static void scanProps(Map<String, Pattern> patterns, JSONObject json) {
        for (Map.Entry<String, Pattern> entry : patterns.entrySet()) {
            try {
                String value = com.jd.stat.common.kit.devproperties.PropertyReader.getGETPROPZParse(entry.getKey());
                if (value != null && entry.getValue().matcher(value).matches()) {
                    json.put(entry.getKey(), value);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /** 签名 SHA-1（原方法 getDATAAPP(Context,String)）。 */
    public static String getDATAAPP(Context context, String pkg) {
        if (TextUtils.isEmpty(pkg) || context == null) {
            return "";
        }
        try {
            Signature[] signatures = AndroidIdFallbackReader(context, pkg);
            if (signatures != null && signatures.length != 0 && signatures[0] != null) {
                return AndroidIdFallbackReader(signatures[0].toByteArray());
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.AppBaseUtil", error2.getMessage());
        }
        return "";
    }

    /** 签名数组（原方法 AndroidIdFallbackReader(Context,String)）。 */
    public static Signature[] AndroidIdFallbackReader(Context context, String pkg) {
        if (TextUtils.isEmpty(pkg)) {
            return null;
        }
        try {
            PackageInfo info = context.getPackageManager()
                    .getPackageInfo(pkg, 64);
            return info == null ? null : info.signatures;
        } catch (PackageManager.NameNotFoundException unused) {
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.AppBaseUtil", pkg + " not installed!");
            return null;
        }
    }

    /** 包名前缀（原方法 AndroidIdFallbackReader()）。 */
    public static String[] AndroidIdFallbackReader() {
        String hash = com.jd.stat.security.JdStatGlobalContext.c();
        if (!TextUtils.isEmpty(hash)) {
            String[] configured = com.jd.stat.security.JdStatGlobalContext.d(hash);
            if (configured != null) {
                return configured;
            }
        }
        return new String[]{"jingdong", "jd.lib"};
    }

    /** SHA-1（原私有方法 AndroidIdFallbackReader(byte[])）。 */
    private static String AndroidIdFallbackReader(byte[] data) {
        try {
            return getDATAAPP(MessageDigest.getInstance("SHA1").digest(data));
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.AppBaseUtil", error2.getMessage());
            return "";
        }
    }

    /** hex 小写（原私有方法 getDATAAPP(byte[])）。 */
    private static String getDATAAPP(byte[] data) {
        StringBuilder sb = new StringBuilder(data.length * 2);
        for (byte value : data) {
            String hex = Integer.toHexString(value);
            int length = hex.length();
            if (length == 1) {
                hex = "0" + hex;
            }
            if (length > 2) {
                hex = hex.substring(length - 2, length);
            }
            sb.append(hex.toLowerCase());
        }
        return sb.toString();
    }

    /** 属性 Pattern 编译（原私有方法 CheatAppDetector(Map)）。 */
    private static Map<String, Pattern> CheatAppDetector(Map<String, String> map) {
        HashMap<String, Pattern> result = new HashMap<>();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            try {
                result.put(entry.getKey(), Pattern.compile(entry.getValue()));
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.AppBaseUtil",
                        "getPropList pattern compile failed.", error2);
            }
        }
        return result;
    }

    /** /data/app 路径判定（原私有方法 getDATAAPP(String)）。 */
    private static boolean getDATAAPP(String path) {
        if (path.startsWith("/data/app/")) {
            return path.substring(10).contains("/data/app/");
        }
        return new File(path).exists();
    }

    /** 安装应用列表（原方法 FirstBootChecker() 语义）。 */
    public static List<String> installedPackages(Context context) {
        HashSet<String> result = new HashSet<>();
        try {
            Intent intent = new Intent(Intent.ACTION_MAIN);
            intent.addCategory(Intent.CATEGORY_LAUNCHER);
            for (ResolveInfo info : context.getPackageManager()
                    .queryIntentActivities(intent, 0)) {
                result.add(info.activityInfo.packageName);
            }
        } catch (Throwable unused) {
        }
        return new ArrayList<>(result);
    }

    /** 缓存：track 后缀（原 field24446）。 */
    private static String trackSuffix;

    /** 缓存：前缀（原 field24447）。 */
    private static String trackPrefix;

    /**
     * JMA track 名（原方法 LocationProvider(Context)）：
     * <pre>
     * 默认：包名 + "_com.jma.track"
     * 若 ClipboardMonitor.A() 开启且 trackPrefix 非空：trackPrefix + "_com.jma.track"
     * </pre>
     *
     * <ConnectivityUtils>被 JMA 请求信封的 "appname" 字段使用（见 JMAHttpManager.buildEnvelope）。
     */
    public static String LocationProvider(Context context) {
        if (context == null) {
            context = com.jd.stat.security.JdStatGlobalContext.field24887;
        }
        if (context == null) {
            return "";
        }
        if (TextUtils.isEmpty(trackSuffix)) {
            if (TextUtils.isEmpty(trackPrefix) || !com.jd.stat.security.JdStatGlobalContext.isInit()) {
                trackSuffix = context.getPackageName() + "_com.jma.track";
            } else {
                trackSuffix = trackPrefix + "_com.jma.track";
            }
        }
        return trackSuffix;
    }

    /** 主 App 目录串（原方法 DeviceEnvProbe(Context)）：mismatch,field,actual。 */
    public static String DeviceEnvProbe(Context context) {
        try {
            AppStats stats = getDATAAPP(context, "com.jingdong.app.mall", new AppStats());
            return stats.mismatch + "," + stats.field + "," + stats.actual;
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** 是否 root（原方法 ConnectivityUtils()）：SecurityRoot.c() → 1/0/CheatAppDetector。 */
    public static String ConnectivityUtils() {
        try {
            return com.jd.stat.security.l.c() ? "1" : "0";
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** 容器检测（原方法 PermissionChecker()）：.dockerenv 或 /proc/mounts 含 docker → 1。 */
    public static String PermissionChecker() {
        try {
            String[] keywords = {"docker"};
            boolean docker = com.jd.stat.security.jma.feature.FileFeatureUtils.getFileIs2(".dockerenv")
                    || com.jd.stat.security.jma.feature.FileFeatureUtils.getFileIs2("/proc/mounts", keywords)
                    || com.jd.stat.security.jma.feature.FileFeatureUtils.getFileIs2("/proc/self/mountstats", keywords)
                    || com.jd.stat.security.jma.feature.FileFeatureUtils.getFileIs2("/proc/self/mountinfo", keywords);
            return docker ? "1" : "0";
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    // ==================== 原方法名兼容层（第 3 期补全：common.d 的 e/i/DeviceEnvironmentInfo/ProcessCollector/ScreenshotFileObserver） ====================

    /**
     * SIM 属性 JSON（原方法 e）：gsm.sim.state/operator.alpha/network.type/operator.numeric/
     * operator.iso-country → {gsm_state, gsm_operator, gsm_type, gsm_num, gsm_isocountry}。
     * 空 → "a"，异常 → "CheatAppDetector"。
     */
    public static String getSIMJSON() {
        String[] properties = {"gsm.sim.state", "gsm.operator.alpha", "gsm.network.type",
                "gsm.operator.numeric", "gsm.operator.iso-country"};
        String[] keys = {"gsm_state", "gsm_operator", "gsm_type", "gsm_num", "gsm_isocountry"};
        JSONObject json = new JSONObject();
        for (int i = 0; i < 5; i++) {
            try {
                String value = com.jd.stat.common.utils.SystemPropHelper.c(properties[i]);
                json.put(keys[i], TextUtils.isEmpty(value) ? "a" : value);
            } catch (Exception unused) {
                try {
                    json.put(keys[i], "CheatAppDetector");
                } catch (Exception ignored) {
                }
            }
        }
        return json.toString();
    }

    /** 版本号（原方法 i）：PackageInfo.versionCode，包不存在 → 0。 */
    public static int getVersionNumber(Context context) {
        PackageInfo info = PackageInfoGetter(context);
        return info == null ? 0 : info.versionCode;
    }

    /**
     * WatchDog 服务检测（原私有方法 DeviceEnvironmentInfo）：
     * <pre>
     * PackageInfoGetter() 或 CheatAppDetector() 为空 → 0
     * queryIntentActivities("&lt;包名&gt;.service.WatchDogService", 65536)
     * 结果 &gt; 1 → 1（多开/双进程特征）
     * </pre>
     */
    private static int DeviceEnvironmentInfo(Context context) {
        if (PackageInfoGetter() || TextUtils.isEmpty(CheatAppDetector())) {
            return 0;
        }
        List<ResolveInfo> activities = new ArrayList<>();
        try {
            activities = context.getPackageManager().queryIntentActivities(
                    new Intent(CheatAppDetector() + ".service.WatchDogService"), 65536);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.AppBaseUtil", error2);
        }
        return activities.size() > 1 ? 1 : 0;
    }

    /** SCREEN_ON 广播接收者包名列表（原方法 ProcessCollector）。 */
    public static List<String> ProcessCollector(Context context) {
        ArrayList<String> packages = new ArrayList<>();
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SCREEN_ON");
        for (ResolveInfo info : context.getPackageManager()
                .queryBroadcastReceivers(intent, 0)) {
            packages.add(info.activityInfo.packageName);
        }
        return packages;
    }

    /**
     * ClassLoader 一致性（原方法 ScreenshotFileObserver）：PackageInfo.CREATOR 的 ClassLoader
     * 与系统 ClassLoader 类名一致 → "1"，否则 "0"（Hook/篡改检测）。
     */
    public static String ScreenshotFileObserver(Context context) throws IllegalAccessException, NoSuchFieldException {
        Field field = PackageInfo.class.getField("CREATOR");
        field.setAccessible(true);
        Object creator = field.get(null);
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
}
