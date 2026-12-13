package com.jd.stat.security.jma.feature.hookdetect;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import dalvik.system.BaseDexClassLoader;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * Hook 检测工具（原混淆类 {@code com.jd.stat.security.jma.feature.hookdetect.HookCheckUtils}，HookCheckUtil，780 行，核心覆盖主体（76%））。
 *
 * <p>检测维度（hook 等级 {@link #getHOOK()}）：
 * <ol>
 *   <li>1：`/system/bin/app_process.orig` 存在；</li>
 *   <li>2：`/system/bin/app_process` 含 Xposed；</li>
 *   <li>3：调用栈含 ZygoteInit×2 / Substrate / XposedBridge；</li>
 *   <li>4：XposedBridge.jar 进程回调；</li>
 *   <li>5：`/system/lib/libart.so` 含 xposed；</li>
 *   <li>6：Magisk mount 特征；</li>
 *   <li>7：XposedBridge 类可加载（系统/DexClassLoader）；</li>
 *   <li>8：DexPathList 异常或含 xposed 模块包。</li>
 * </ol>
 *
 * <p>辅助：
 * <ul>
 *   <li>`/proc/&lt;pid&gt;/maps` 扫描 HOOK_LIBS；</li>
 *   <li>Xposed/Cydia 模块包检测（metaData xposedminversion 等）；</li>
 *   <li>`/proc/self/status` Seccomp 状态；</li>
 *   <li>native 方法 hook 检测（TelephonyManager/ActivityManager/Settings/File）。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 field25050/field25051、内部类 RootDetectionConstants、方法 RootDetectionConstants~p 已语义化。
 */
public class HookCheckUtils {

    /** 注入库/框架关键字（原 field25050）。 */
    private static final List<String> HOOK_LIBS = Arrays.asList(
            "libsandhook", "libmemtrack", "frida", "arthook_native", "riru", "libva",
            "XposedBridge.jar", "libAndroidCydia.cy.so", "libvirtualcamera.so",
            "libAndroidBootstrap0.so", "libsubstrate.so", "libDalvikLoader.cy.so",
            "libAndroidLoader.so", "libsubstrate-dvm.so", "libriruloader.so");

    /** 命中的 xposed 包名（原 field25051）。 */
    private static String xposedPackage = "";

    /** 进程 maps 回调（原内部类 RootDetectionConstants）：检测 XposedBridge.jar。 */
    class MapsCallback implements com.jd.stat.common.process.MapsScanner.InterfaceC0391a {
        private String result;

        @Override
        public void RootDetectionConstants() {
            if (TextUtils.isEmpty(this.result)) {
                this.result = "0";
            }
        }

        @Override
        public String getPROCPIDMAPSHOOK() {
            return this.result;
        }

        @Override
        public void RootDetectionConstants(Throwable error2) {
            this.result = "0";
        }

        @Override
        public boolean RootDetectionConstants(String[] lines) {
            for (String line : lines) {
                if (line != null && line.contains("XposedBridge.jar")) {
                    this.result = "1";
                    return true;
                }
            }
            return false;
        }
    }

    /** Xposed/Cydia 模块包检测（原方法 RootDetectionConstants(Context)）。 */
    public static JSONArray RootDetectionConstants(Context context) {
        JSONArray result = new JSONArray();
        PackageManager pm = context.getPackageManager();
        ArrayList<ApplicationInfo> apps = new ArrayList<>();
        collectApps(apps, context, "de.robv.android.xposed.install", 128);
        collectApps(apps, context, "com.saurik.substrate", 128);
        for (int i = 0; i < apps.size(); i++) {
            JSONObject item = new JSONObject();
            ApplicationInfo info = apps.get(i);
            String pkg = info.packageName;
            try {
                item.put("pkgName", pkg);
                if (pkg.equals("de.robv.android.xposed.install")) {
                    item.put("framework", "xposed");
                } else if (pkg.equals("com.saurik.substrate")) {
                    item.put("framework", "cydia");
                } else {
                    Bundle metaData = info.metaData;
                    try {
                        if (metaData != null) {
                            if (metaData.containsKey("xposedmodule")
                                    || metaData.containsKey("xposedminversion")
                                    || metaData.containsKey("xposeddescription")) {
                                item.put("framework", "xposed");
                            } else if (metaData.containsKey("com.saurik.substrate.main")) {
                                item.put("framework", "cydia");
                            }
                        }
                        String[] permissions = pm.getPackageInfo(pkg, 4096).requestedPermissions;
                        if (permissions != null) {
                            for (String permission : permissions) {
                                if (permission.equals("cydia.permission.SUBSTRATE")) {
                                    item.put("framework", "cydia");
                                    result.put(item);
                                }
                            }
                        }
                    } catch (PackageManager.NameNotFoundException error) {
                        com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.HookCheckUtil", error.getMessage());
                    }
                }
                result.put(item);
            } catch (JSONException error22) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.HookCheckUtil", error22.getMessage());
            }
        }
        return result;
    }

    /** 扫描 /proc/pid/maps 中的 hook 库（原方法 getPROCPIDMAPSHOOK(Context)）。 */
    public static JSONArray getPROCPIDMAPSHOOK(Context context) throws Throwable {
        int pid = android.os.Process.myPid();
        String packageName = context.getPackageName();
        HashSet<String> hits = new HashSet<>();
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new InputStreamReader(
                    Runtime.getRuntime().exec("cat /proc/" + pid + "/maps").getInputStream()));
            List<java.util.regex.Pattern> patterns = compilePatterns(configuredHookKeys());
            while (true) {
                String line = reader.readLine();
                if (line == null) {
                    break;
                }
                if (matchesMapsLine(line, packageName, patterns)) {
                    String[] parts = line.split("\\s\\s+");
                    if (parts.length == 2) {
                        hits.add(parts[1]);
                    }
                }
            }
            return new JSONArray((Collection) hits);
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.HookCheckUtil", error);
            return new JSONArray((Collection) hits);
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (Exception error22) {
                    com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.HookCheckUtil", error22);
                }
            }
        }
    }

    /** XposedBridge 类加载检测（原方法 DetectionResult()）。 */
    private static boolean xposedBridgeLoaded() {
        try {
            return ClassLoader.getSystemClassLoader()
                    .loadClass("de.robv.android.xposed.XposedBridge") != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    /** 空实现（原方法 RootCheckUtils(Context)）。 */
    public static JSONArray RootCheckUtils(Context context) {
        return new JSONArray();
    }

    /** Magisk mount 特征（原方法 e()）。 */
    private static boolean magiskMounts() {
        try {
            return com.jd.stat.security.jma.feature.FileFeatureUtils.getFileIs2("/proc/mounts", new String[]{
                    "/sbin/.magisk/", "/sbin/.core/mirror", "/sbin/.core/img",
                    "/sbin/.core/db-0/magisk.db"})
                    || com.jd.stat.security.jma.feature.FileFeatureUtils.getFileIs2(
                    "/proc/self/mounts", new String[]{"magisk"})
                    || com.jd.stat.security.jma.feature.FileFeatureUtils.getFileIs2(
                    "/proc/self/mountinfo", new String[]{"magisk"});
        } catch (Throwable unused) {
            return false;
        }
    }

    /** native 方法 hook 检测（原方法 getNATIVEHOOK()）。 */
    public static JSONArray getNATIVEHOOK() {
        ArrayList<String> hookedMethods = new ArrayList<>();
        ArrayList<DetectionResult> targets = nativeTargets();
        if (targets != null) {
            for (DetectionResult target : targets) {
                try {
                    for (Method method : Class.forName(target.a()).getDeclaredMethods()) {
                        if (Modifier.isNative(method.getModifiers())
                                && target.b().contains(method.getName())) {
                            hookedMethods.add(method.getName());
                        }
                    }
                } catch (ClassNotFoundException error) {
                    com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.HookCheckUtil", error.getMessage());
                }
            }
        }
        return new JSONArray((Collection) hookedMethods);
    }

    /** DexClassLoader 异常检测（原方法 g()）。 */
    private static boolean abnormalDexClassLoader() {
        ArrayList<BaseDexClassLoader> loaders;
        if (com.jd.stat.security.JdStatConfigFacade.getInstance().o0() || !com.jd.stat.security.JdStatConfigFacade.getInstance().g0()
                || Build.VERSION.SDK_INT < 28 || Build.VERSION.SDK_INT > 30
                || (loaders = VmClassLoaderFinder.find(BaseDexClassLoader.class, true)) == null) {
            return false;
        }
        for (BaseDexClassLoader loader : loaders) {
            try {
                if (isLoaderAbnormal(loader)
                        && loader.loadClass("de.robv.android.xposed.XposedBridge") != null) {
                    return true;
                }
            } catch (ClassNotFoundException error) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.HookCheckUtil", error);
            }
        }
        return false;
    }

    /** mount workdir 信息（原方法 getMOUNTWORKDIR()）。 */
    public static String getMOUNTWORKDIR() {
        try {
            List<String> lines = com.jd.stat.common.utils.JdStatUtils.execLines("mount",
                    new com.jd.stat.common.utils.JdStatUtils.LineFilter() {
                        @Override
                        public boolean RootDetectionConstants(String line) {
                            return line.contains("workdir=");
                        }
                    });
            if (lines.size() == 0) {
                return "RootDetectionConstants";
            }
            String line = lines.get(0);
            String workdir = line.substring(line.lastIndexOf("workdir=") + 8);
            if (workdir.length() > 50) {
                workdir = workdir.substring(0, 50);
            }
            return workdir.length() != 0 ? workdir : "RootDetectionConstants";
        } catch (Throwable unused) {
            return "DetectionResult";
        }
    }

    /** DexPathList 是否含 XposedBridge（原方法 getDEXPATHLISTIsXPOSEDBRIDGE()）。 */
    public static boolean getDEXPATHLISTIsXPOSEDBRIDGE() {
        try {
            ClassLoader systemLoader = ClassLoader.getSystemClassLoader();
            if (systemLoader == null) {
                return false;
            }
            Class<?> dexPathList = Class.forName("dalvik.system.DexPathList");
            Method toString = Class.forName("dalvik.system.DexPathList$Element")
                    .getMethod("toString", null);
            Field dexElements = dexPathList.getDeclaredField("dexElements");
            dexElements.setAccessible(true);
            Field pathList = BaseDexClassLoader.class.getDeclaredField("pathList");
            pathList.setAccessible(true);
            Object[] elements = (Object[]) dexElements.get(pathList.get(systemLoader));
            for (Object element : elements) {
                try {
                    String text = (String) toString.invoke(element, null);
                    if (text != null && text.contains("XposedBridge")) {
                        return true;
                    }
                } catch (Exception error) {
                    com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.HookCheckUtil", error.getMessage());
                }
            }
            return false;
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.HookCheckUtil", error2);
            return false;
        }
    }

    /** Seccomp 状态（原方法 getSECCOMP()）：[Seccomp, Seccomp_filters]。 */
    public static String[] getSECCOMP() {
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new InputStreamReader(
                    new FileInputStream(new File("/proc/self/status"))));
            String filters = "";
            String seccomp = "";
            while (true) {
                String line = reader.readLine();
                if (line == null) {
                    return new String[]{seccomp, filters};
                }
                String text = line.trim();
                if (text.startsWith("Seccomp:")) {
                    seccomp = text.substring(8).trim();
                } else if (text.startsWith("Seccomp_filters:")) {
                    filters = text.substring(16).trim();
                }
            }
        } catch (Throwable unused) {
            return new String[]{"DetectionResult", "DetectionResult"};
        } finally {
            com.jd.stat.common.utils.JdStatUtils.is(reader);
        }
    }

    /** 配置的 hook 关键字（原方法 k()）。 */
    private static Set<String> configuredHookKeys() {
        return com.jd.stat.security.JdStatConfigFacade.getInstance().H();
    }

    /** native 检测目标（原方法 l()）：类 → native 方法名列表。 */
    private static ArrayList<DetectionResult> nativeTargets() {
        ArrayList<DetectionResult> targets = new ArrayList<>();
        DetectionResult telephony = new DetectionResult();
        telephony.b("android.telephony.TelephonyManager");
        telephony.a("getDeviceId");
        telephony.a("getLine1Number");
        targets.add(telephony);
        DetectionResult activityManager = new DetectionResult();
        activityManager.b("android.app.ActivityManager");
        activityManager.a("getRunningAppProcesses");
        activityManager.a("getRunningServices");
        targets.add(activityManager);
        DetectionResult settings = new DetectionResult();
        settings.b("android.provider.Settings");
        settings.a("getString");
        targets.add(settings);
        DetectionResult file = new DetectionResult();
        file.b("java.io.File");
        file.a("listFiles");
        file.a("getName");
        targets.add(file);
        return targets;
    }

    /** 命中的 xposed 包名（原方法 getXPOSED()）。 */
    public static String getXPOSED() {
        return xposedPackage;
    }

    /** hook 等级（原方法 getHOOK()）：0–8。 */
    public static String getHOOK() {
        if (appProcessOrigExists()) {
            return "1";
        }
        if (appProcessContainsXposed()) {
            return "2";
        }
        if (stackContainsHook()) {
            return "3";
        }
        if (xposedProcessCallback()) {
            return "4";
        }
        if (libArtContainsXposed()) {
            return "5";
        }
        if (magiskMounts()) {
            return "6";
        }
        if (xposedBridgeLoaded() || abnormalDexClassLoader()) {
            return "7";
        }
        return (getDEXPATHLISTIsXPOSEDBRIDGE() || hasXposedModulePackage(com.jd.stat.security.JdStatGlobalContext.field24887)) ? "8" : "0";
    }

    /** XposedBridge.jar 进程回调检测（原方法 o()）。 */
    private static boolean xposedProcessCallback() {
        try {
            MapsCallback callback = new MapsCallback();
            com.jd.stat.common.process.MapsScanner.getCurrent(callback);
            return "1".equals(callback.b());
        } catch (Throwable unused) {
            return false;
        }
    }

    /** libart.so 含 xposed（原方法 p()）。 */
    private static boolean libArtContainsXposed() {
        try {
            return com.jd.stat.security.jma.feature.FileFeatureUtils.getFileIs2(
                    "/system/lib/libart.so", "xposed");
        } catch (Throwable unused) {
            return false;
        }
    }

    /** app_process.orig 存在（原方法 RootDetectionConstants()）。 */
    private static boolean appProcessOrigExists() {
        return new File("/system/bin/app_process.orig").exists();
    }

    /** app_process 含 Xposed（原方法 getPROCPIDMAPSHOOK()）。 */
    public static boolean appProcessContainsXposed() throws Throwable {
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new InputStreamReader(
                    new FileInputStream("/system/bin/app_process")));
            String line;
            do {
                line = reader.readLine();
                if (line == null) {
                    return false;
                }
                if (line.contains("Xposed")) {
                    break;
                }
            } while (!line.contains("Assist"));
            return true;
        } catch (Throwable unused) {
            return false;
        } finally {
            com.jd.stat.common.utils.JdStatUtils.is(reader);
        }
    }

    /** 调用栈检测（原方法 RootCheckUtils()）。 */
    public static boolean stackContainsHook() {
        try {
            int zygoteCount = 0;
            for (StackTraceElement element : new Exception("stack-print").getStackTrace()) {
                if (element != null) {
                    if (TextUtils.equals("com.android.internal.os.ZygoteInit",
                            element.getClassName()) && (zygoteCount = zygoteCount + 1) == 2) {
                        return true;
                    }
                    if (TextUtils.equals("com.saurik.substrate.MS$2",
                            element.getClassName())
                            && TextUtils.equals("invoked", element.getMethodName())) {
                        return true;
                    }
                    if (TextUtils.equals("de.robv.android.xposed.XposedBridge",
                            element.getClassName())
                            && TextUtils.equals("main", element.getMethodName())) {
                        return true;
                    }
                    if (TextUtils.equals("de.robv.android.xposed.XposedBridge",
                            element.getClassName())
                            && TextUtils.equals("handleHookedMethod", element.getMethodName())) {
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /** DexClassLoader 异常（原方法 RootDetectionConstants(BaseDexClassLoader)）。 */
    public static boolean isLoaderAbnormal(BaseDexClassLoader loader) {
        if (loader == null || "dalvik.system.PathClassLoader".equals(loader.getClass().getName())) {
            return false;
        }
        try {
            Class<?> dexPathList = Class.forName("dalvik.system.DexPathList");
            Field pathList = BaseDexClassLoader.class.getDeclaredField("pathList");
            pathList.setAccessible(true);
            Field dexElements = dexPathList.getDeclaredField("dexElements");
            dexElements.setAccessible(true);
            Object[] elements = (Object[]) dexElements.get(pathList.get(loader));
            Field dexFile = Class.forName("dalvik.system.DexPathList$Element")
                    .getDeclaredField("dexFile");
            dexFile.setAccessible(true);
            Field cookie = Class.forName("dalvik.system.DexFile").getDeclaredField("mCookie");
            cookie.setAccessible(true);
            for (Object element : elements) {
                Object file = dexFile.get(element);
                if (file != null && cookie.get(file) == null) {
                    return false;
                }
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.HookCheckUtil", error2);
        }
        return true;
    }

    /** 是否 hook 库路径（原方法 getPROCPIDMAPSHOOK(String)）。 */
    private static boolean isHookLib(String path) {
        for (String keyword : HOOK_LIBS) {
            if (path.contains(keyword)) {
                return true;
            }
        }
        return false;
    }

    /** 文件存在（原方法 RootDetectionConstants(String)）。 */
    private static boolean fileExists(String path) {
        return new File(path).exists();
    }

    /** 收集已安装应用（原方法 RootDetectionConstants(Collection,Context,String,int)）。 */
    private static void collectApps(Collection<ApplicationInfo> out, Context context,
                                    String packageName, int flags) {
        try {
            ApplicationInfo info = com.jd.stat.common.PackageInfoGetter.list(context, packageName, flags);
            if (info != null) {
                out.add(info);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    /** 模块包检测（原方法 DetectionResult(Context)）：xposedminversion metaData。 */
    public static boolean hasXposedModulePackage(Context context) {
        if (context == null) {
            return false;
        }
        try {
            Intent intent = new Intent("android.intent.action.MAIN");
            PackageManager pm = context.getPackageManager();
            for (ResolveInfo resolveInfo : pm.queryIntentActivities(intent, 128)) {
                ApplicationInfo info = resolveInfo.activityInfo.applicationInfo;
                if (info != null && info.metaData != null
                        && info.metaData.get("xposedminversion") != null) {
                    pm.getApplicationLabel(info);
                    xposedPackage = info.packageName;
                    return true;
                }
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.HookCheckUtil", error2);
        }
        return false;
    }

    /** maps 行匹配（原方法 RootDetectionConstants(String,String,List)）。 */
    private static boolean matchesMapsLine(String line, String packageName,
                                           List<java.util.regex.Pattern> patterns) {
        return matchesLine(line, patterns) && line.contains(packageName);
    }

    /** 关键字匹配（原方法 RootDetectionConstants(String,List)）。 */
    private static boolean matchesLine(String line, List<java.util.regex.Pattern> patterns) {
        for (java.util.regex.Pattern pattern : patterns) {
            if (pattern.matcher(line).find()) {
                return true;
            }
        }
        return false;
    }

    /** 编译关键字（原方法 RootDetectionConstants(Collection)）。 */
    private static List<java.util.regex.Pattern> compilePatterns(Collection<String> keywords) {
        ArrayList<java.util.regex.Pattern> patterns = new ArrayList<>();
        if (keywords != null) {
            for (String keyword : keywords) {
                if (!TextUtils.isEmpty(keyword)) {
                    patterns.add(java.util.regex.Pattern.compile(keyword));
                }
            }
        }
        return patterns;
    }
}
