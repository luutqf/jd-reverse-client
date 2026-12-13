package com.jd.stat.security.jma.feature.hookdetect;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.jd.stat.common.EncryptUtil;
import com.jd.stat.common.NativeInfo;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.manto.sdk.api.IMantoServerRequester;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;
import java.util.Set;

/**
 * Root 检测工具（原混淆类 {@code com.jd.stat.security.jma.feature.hookdetect.RootCheckUtils}，RootCheckUtils）。
 *
 * <p>检测维度：
 * <ol>
 *   <li>root 管理 App 安装（SuperSU/KingRoot/360 等 + 配置扩展）；</li>
 *   <li>Hook 框架安装（Xposed/Substrate 等 + 配置扩展）；</li>
 *   <li>su 二进制存在（PATH / 常见目录 / native checkSu）；</li>
 *   <li>`which su` 可执行；</li>
 *   <li>mount 中 /system 等目录可写（rw）；</li>
 *   <li>Magisk：magisk 二进制/Riru/TWRP/SELinux 上下文/socket 等；</li>
 *   <li>ro.debuggable=1 / ro.secure=0 系统属性。</li>
 * </ol>
 *
 * <p>root 等级（{@link #getROOT()}）：1=su 存在，2=system 可写，3=which su，9=mount rw。
 * Magisk 检测码（{@link #e()}）：1=magisk 二进制，2=Riru，3=TWRP，4=SELinux prev，5=/dev/pts 上下文，6=socket。
 */
public class RootCheckUtils {

    /** 缓存 root 等级（原 field25055）。 */
    private static int rootLevel;

    /** 执行命令取输出行（原方法 RootDetectionConstants(String[])）。 */
    public static ArrayList<String> execLines(String[] command) {
        ArrayList<String> lines = new ArrayList<>();
        try {
            Process process = Runtime.getRuntime().exec(command);
            com.jd.stat.common.utils.JdStatUtils.a(process.getErrorStream());
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream()));
            try {
                try {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        lines.add(line);
                    }
                } catch (Exception error) {
                    com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RootCheckUtils", error);
                }
            } finally {
                com.jd.stat.common.utils.JdStatUtils.a((Closeable) reader);
                process.destroy();
            }
            return lines;
        } catch (Exception unused) {
            return null;
        }
    }

    /** 执行命令返回 Scanner（原私有方法 HookCheckUtils(String)）。 */
    private static Scanner scanner(String command) throws IOException {
        return new Scanner(new InputStreamReader(Runtime.getRuntime().exec(command).getInputStream()));
    }

    /** root 状态（原方法 DetectionResult(Context)）。 */
    public static int DetectionResult(Context context) {
        if (rootLevel != 0) {
            return 0;
        }
        if (HookCheckUtils(context)) {
            return 1;
        }
        if (RootDetectionConstants(context)) {
            return 2;
        }
        return DetectionResult() ? 3 : 0;
    }

    /** mount 是否可写（原私有方法 d()）。 */
    private static boolean isSystemMountWritable() {
        String path;
        Scanner scanner = null;
        try {
            Scanner mount = mountScanner();
            while (mount.hasNextLine()) {
                try {
                    String[] parts = mount.nextLine().split("\\s+");
                    int length = parts.length;
                    if (length >= 4) {
                        int i = 1;
                        while (true) {
                            if (i >= length) {
                                path = null;
                                break;
                            }
                            if (parts[i].startsWith("/")) {
                                path = parts[i];
                                break;
                            }
                            i++;
                        }
                        if (i < length && path != null) {
                            for (String systemPath : RootDetectionConstants.SYSTEM_PATHS) {
                                if (systemPath.equalsIgnoreCase(path)) {
                                    while (i < length) {
                                        if (parts[i].contains("rw")) {
                                            for (String flag : parts[i].split("[(,)]")) {
                                                if ("rw".equalsIgnoreCase(flag)) {
                                                    mount.close();
                                                    return true;
                                                }
                                            }
                                        }
                                        i++;
                                    }
                                    break;
                                }
                            }
                        }
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
            return false;
        } catch (Throwable error3) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RootCheckUtils", error3.getMessage());
            return false;
        } finally {
            if (scanner != null) {
                scanner.close();
            }
        }
    }

    /** Magisk 检测（原方法 e）：返回 0/1/2/3/4/5/6 或 "DetectionResult"。 */
    public static String magiskCheck() {
        try {
            if (suPathExists("magisk")) {
                return "1";
            }
            if (com.jd.stat.common.FileCheckUtil.b("/system/lib64/libriruloader.so")
                    || com.jd.stat.common.FileCheckUtil.b("/data/misc/riru")) {
                return "2";
            }
            if (com.jd.stat.common.FileCheckUtil.b("/twrp")
                    || com.jd.stat.common.FileCheckUtil.b("/storage/emulated/0/TWRP")) {
                return "3";
            }
            if (com.jd.stat.security.jma.feature.FileFeatureUtils.getFileIs2("/proc/self/attr/prev",
                    new String[]{"magisk", "zygote"})) {
                return "4";
            }
            if ("1".equals(selinuxMagiskContext())) {
                return "5";
            }
            return NativeInfo.checkMagiskViaSocket() ? "6" : "0";
        } catch (Throwable unused) {
            return "DetectionResult";
        }
    }

    /** PATH 中是否存在 su（原方法 f）。 */
    public static boolean suInPath() {
        try {
            String path = System.getenv("PATH");
            if (TextUtils.isEmpty(path)) {
                return false;
            }
            for (String dir : path.split(TNConstants.COLON)) {
                if (new File(dir + "/su").exists()) {
                    return true;
                }
            }
            return false;
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.RootCheckUtils", error2);
            return false;
        }
    }

    /** which su（原方法 g）。 */
    public static boolean whichSu() {
        try {
            ArrayList<String> lines = execLines(new String[]{"which", "su"});
            return lines != null && lines.size() > 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    /** SELinux 上下文中检测 magisk_file（原方法 h）。 */
    public static String selinuxMagiskContext() {
        Method getFileContext;
        String context;
        try {
            if (Build.VERSION.SDK_INT < 26) {
                try {
                    getFileContext = Class.forName("android.os.SELinux")
                            .getDeclaredMethod("getFileContext", String.class);
                    getFileContext.setAccessible(true);
                } catch (Throwable error2) {
                    com.jd.stat.common.utils.JdStatLogger.a(
                            "Failed to reflect getFileContext : " + error2.toString());
                    return "0";
                }
            } else {
                getFileContext = null;
            }
            File ptsDir = new File("/dev/pts");
            for (int i = 0; i < 1024; i++) {
                File pts = new File(ptsDir, Integer.toString(i));
                if (!pts.exists()) {
                    break;
                }
                if (getFileContext != null) {
                    try {
                        context = (String) getFileContext.invoke(null, pts.getAbsolutePath());
                    } catch (Throwable unused) {
                        com.jd.stat.common.utils.JdStatLogger.a(
                                "Failed to check file context of " + pts);
                        continue;
                    }
                } else {
                    byte[] value = android.system.Os.getxattr(
                            pts.getAbsolutePath(), "security.selinux");
                    int len = 0;
                    while (len < value.length && value[len] != 0) {
                        len++;
                    }
                    context = new String(value, 0, len, StandardCharsets.UTF_8);
                }
                if ("u:object_r:magisk_file:s0".equals(context)) {
                    return "1";
                }
            }
            return "0";
        } catch (Throwable unused2) {
            return "DetectionResult";
        }
    }

    /** mount Scanner（原私有方法 i()）。 */
    private static Scanner mountScanner() throws IOException {
        return scanner("mount");
    }

    /** root 等级（原方法 j）。 */
    public static int getROOT() {
        int level;
        if (suPathExists("su") || suInPath()) {
            level = 1;
        } else if (nativeCheckSu()) {
            level = 2;
        } else if (whichSu()) {
            level = 3;
        } else {
            level = isSystemMountWritable() ? 9 : 0;
        }
        rootLevel = level;
        return rootLevel;
    }

    /** native checkSu（原私有方法 k）。 */
    private static boolean nativeCheckSu() {
        int length = RootDetectionConstants.SU_PATHS.length;
        String[] paths = new String[length];
        for (int i = 0; i < length; i++) {
            paths[i] = RootDetectionConstants.SU_PATHS[i] + "su";
        }
        try {
            return EncryptUtil.isAvaiable() && EncryptUtil.checkSu(paths) > 0;
        } catch (UnsatisfiedLinkError error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RootCheckUtils", error.getMessage());
            return false;
        }
    }

    /** 配置中的 root 包集合（原方法 RootDetectionConstants()）。 */
    private static Set<String> configuredRootPackages() {
        return com.jd.stat.security.JdStatConfigFacade.getInstance().U();
    }

    /** 配置中的 hook 包集合（原方法 HookCheckUtils()）。 */
    private static Set<String> configuredHookPackages() {
        return com.jd.stat.security.JdStatConfigFacade.getInstance().V();
    }

    /** 系统属性调试检测（原私有方法 DetectionResult()）。 */
    private static boolean isDebuggableSystem() {
        HashMap<String, String> props = new HashMap<>();
        props.put("ro.debuggable", "1");
        props.put("ro.secure", "0");
        try {
            Class<?> systemProperties = Class.forName("android.os.SystemProperties");
            Method get = systemProperties.getDeclaredMethod(IMantoServerRequester.GET, String.class);
            for (String key : props.keySet()) {
                if (get.invoke(systemProperties, key).equals(props.get(key))) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /** Hook 框架安装检测（原私有方法 RootDetectionConstants(Context)）。 */
    private static boolean hasHookApps(Context context) {
        HashSet<String> packages = new HashSet<>();
        packages.addAll(Arrays.asList(RootDetectionConstants.HOOK_APPS));
        packages.addAll(configuredHookPackages());
        return isAnyPackageInstalled(packages, context);
    }

    /** root App 安装检测（原方法 HookCheckUtils(Context)）。 */
    public static boolean HookCheckUtils(Context context) {
        HashSet<String> packages = new HashSet<>();
        packages.addAll(Arrays.asList(RootDetectionConstants.ROOT_APPS));
        packages.addAll(configuredRootPackages());
        return isAnyPackageInstalled(packages, context);
    }

    /** su 路径存在（原私有方法 RootDetectionConstants(String)）。 */
    private static boolean suPathExists(String name) {
        for (String dir : RootDetectionConstants.SU_PATHS) {
            if (new File(dir + name).exists()) {
                return true;
            }
        }
        return false;
    }

    /** 任一包已安装（原私有方法 RootDetectionConstants(Set,Context)）。 */
    private static boolean isAnyPackageInstalled(Set<String> packages, Context context) {
        context.getPackageManager();
        Iterator<String> it = packages.iterator();
        while (it.hasNext()) {
            try {
                com.jd.stat.common.PackageInfoGetter.b(context, it.next(), 0);
                return true;
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return false;
    }
}
