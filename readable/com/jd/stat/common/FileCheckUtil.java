package com.jd.stat.common;

import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Paths;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.TimeZone;

/**
 * 文件/Unix socket 检测工具（原混淆类 {@code com.jd.stat.common.FileCheckUtil}，190 行）。
 *
 * <ConnectivityUtils>JD Stat 的**自动化框架与文件时间戳**检测：
 *
 * <h3>A. Unix socket 检测（getAByString()）</h3>
 * <ConnectivityUtils>扫描 `/proc/net/unix`，匹配已知自动化/调试 socket：
 * <pre>
 * 组 1（自动化框架）：@rwkport @stfservice @stfagent
 * 单点：/system/bin/topxz
 * 组 2（投屏/注入/调试）：
 *   @scrcpy @minitouchagent @minitouch @minicapagent @jdwp-control
 *   @chrome_devtools_remote @android:debuggerd re.frida.server /dev/socket/adbd
 * </pre>
 * 输出位串（每组按位 "1"/"0"）。
 *
 * <h3>B. 文件时间指纹（AndroidIdFallbackReader()）</h3>
 * <pre>
 * boot_id 修改时间 + /system 修改时间 + /data 访问时间 + /cache 访问时间
 * + uptimeMillis + elapsedRealtime + /system/build.prop 修改时间
 * </pre>
 * 用于检测系统分区被改动 / 设备重启 / 时间穿越。
 *
 * <h3>C. 文件时间 API</h3>
 * <table border="1">
 *   <tr><th>方法</th><th>语义</th></tr>
 *   <tr><td>CheatAppDetector(String)</td><td>访问时间（API26+ Files.readAttributes，否则 stat 命令）</td></tr>
 *   <tr><td>AppInfoUtils(String)</td><td>API26+ 访问时间</td></tr>
 *   <tr><td>ActivityLifecycleCallbacksDelegate(String)</td><td>stat 命令解析（Access: 行 → 时间）</td></tr>
 *   <tr><td>BatteryVoltageReader(String)</td><td>访问时间字符串</td></tr>
 *   <tr><td>ClipboardMonitor(String)</td><td>修改时间（File.lastModified）</td></tr>
 *   <tr><td>DebugDetect(String)</td><td>修改时间字符串</td></tr>
 *   <tr><td>getAByString(String)/AndroidIdFallbackReader(String)</td><td>文件是否存在（"1"/"0"/"CheatAppDetector" 与 boolean）</td></tr>
 * </table>
 *
 * <ConnectivityUtils>可读化说明：原内部类 a、方法 a~KernelEnvChecker 已语义化。
 */
public class FileCheckUtil {

    /** stat Access 行过滤（原内部类 a）。 */
    class AccessLineFilter implements com.jd.stat.common.utils.JdStatUtils.LineCallback {
        @Override
        public boolean getAByString(String line) {
            String trimmed = line.trim();
            return trimmed.startsWith("Access:") && !trimmed.startsWith("Access: (");
        }
    }

    /** 自动化 socket 检测（原方法 a）。 */
    public static String automationSocketCheck() {
        String[] automationSockets = {
                "@rwkport", "@stfservice", "@stfagent", "@scrcpy", "@minitouchagent",
                "@minitouch", "@minicapagent", "@jdwp-control",
                "@chrome_devtools_remote", "@android:debuggerd", "/dev/socket/adbd"
        };
        String fridaSocket = "re.frida.server";
        HashSet<String> found = new HashSet<>();
        try {
            Scanner scanner = new Scanner(new File("/proc/net/unix"));
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                for (String socket : automationSockets) {
                    if (!found.contains(socket) && line.endsWith(socket)) {
                        found.add(socket);
                    }
                }
                if (!found.contains(fridaSocket) && line.contains(fridaSocket)) {
                    found.add(fridaSocket);
                }
            }
            scanner.close();
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.FileCheckUtil", error2);
        }
        return bits(found, new String[]{"@rwkport", "@stfservice", "@stfagent"})
                + existsBit("/system/bin/topxz")
                + bits(found, new String[]{
                "@scrcpy", "@minitouchagent", "@minitouch", "@minicapagent",
                "@jdwp-control", "@chrome_devtools_remote", "@android:debuggerd",
                "re.frida.server", "/dev/socket/adbd"});
    }

    /** 文件时间指纹（原方法 AndroidIdFallbackReader）。 */
    public static String fileTimeFingerprint() {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(!AppInfoUtils.q() ? "AndroidIdFallbackReader"
                    : modifyTimeString(com.jd.stat.common.utils.JdStatUtils.f(
                    "2f70726f632f7379732f6b65726e656c2f72616e646f6d2f626f6f745f6964")));
            sb.append(";");
            sb.append(modifyTimeString("/system"));
            sb.append(";");
            sb.append(accessTimeString("/data"));
            sb.append(";");
            sb.append(accessTimeString("/cache"));
            sb.append(";");
            sb.append(SystemClock.uptimeMillis());
            sb.append(";");
            sb.append(SystemClock.elapsedRealtime());
            sb.append(";");
            sb.append(modifyTimeString("/system/build.prop"));
            return sb.toString();
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** 访问时间（原方法 CheatAppDetector）。 */
    public static long accessTime(String path) throws Exception {
        if (!new File(path).exists()) {
            throw new FileNotFoundException();
        }
        try {
            return accessTimeApi26(path);
        } catch (Exception unused) {
            return accessTimeByStat(path);
        }
    }

    /** API26+ 访问时间（原方法 AppInfoUtils）。 */
    public static long accessTimeApi26(String path) throws Exception {
        if (Build.VERSION.SDK_INT >= 26) {
            return Files.readAttributes(Paths.get(path, new String[0]), BasicFileAttributesClassBridge.basicFileAttributesClass(),
                    new LinkOption[0]).lastAccessTime().toMillis();
        }
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.FileCheckUtil",
                "getFileAccessTimeApi26 failed with path:" + path);
        throw new Exception();
    }

    /** stat 命令访问时间（原方法 ActivityLifecycleCallbacksDelegate）。 */
    public static long accessTimeByStat(String path) throws Exception {
        String output = com.jd.stat.common.utils.JdStatUtils.is("stat " + path,
                new AccessLineFilter());
        if (TextUtils.isEmpty(output)) {
            throw new Exception("cannot find timestamp");
        }
        return parseStatTime(output.replace("Access:", "").trim());
    }

    /** 访问时间字符串（原方法 BatteryVoltageReader）。 */
    public static String accessTimeString(String path) {
        try {
            return String.valueOf(accessTime(path));
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.FileCheckUtil",
                    "getFileAccessTimeStr:" + path, error2);
            return "";
        }
    }

    /** 修改时间（原方法 ClipboardMonitor）。 */
    public static long modifyTime(String path) throws FileNotFoundException {
        File file = new File(path);
        if (file.exists()) {
            return file.lastModified();
        }
        throw new FileNotFoundException();
    }

    /** 修改时间字符串（原方法 DebugDetect）。 */
    public static String modifyTimeString(String path) {
        try {
            return String.valueOf(modifyTime(path));
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.FileCheckUtil",
                    "getFileModifyTimeStr:" + path, error2);
            return "";
        }
    }

    /** 解析 stat 时间（原私有方法 DeviceInfoChecker）。 */
    private static long parseStatTime(String text) throws Exception {
        Scanner scanner = new Scanner(text);
        String datePart = scanner.next();
        String timePart = scanner.next();
        String zonePart = scanner.next();
        scanner.close();
        int year = Integer.parseInt(datePart.substring(0, 4));
        int month = Integer.parseInt(datePart.substring(5, 7));
        int day = Integer.parseInt(datePart.substring(8, 10));
        int hour = Integer.parseInt(timePart.substring(0, 2));
        int minute = Integer.parseInt(timePart.substring(3, 5));
        int second = Integer.parseInt(timePart.substring(6, 8));
        int millis = (int) (Double.parseDouble("0." + timePart.substring(9)) * 1000.0d);
        Calendar calendar = Calendar.getInstance(parseTimeZone(zonePart));
        calendar.set(year, month - 1, day, hour, minute, second);
        calendar.set(Calendar.MILLISECOND, millis);
        return calendar.getTime().getTime();
    }

    /** 解析时区（原私有方法 KernelEnvChecker，如 +0800 → GMT+08:00）。 */
    private static TimeZone parseTimeZone(String zone) {
        try {
            boolean plus = zone.startsWith("+");
            String digits = zone.substring(1);
            String formatted = digits.substring(0, 2) + ":" + digits.substring(2, 4);
            return TimeZone.getTimeZone("GMT" + (plus ? "+" : "-") + formatted);
        } catch (Throwable unused) {
            return TimeZone.getTimeZone("GMT+8");
        }
    }

    /** 文件存在（原方法 a）。 */
    public static String existsBit(String path) {
        try {
            return new File(path).exists() ? "1" : "0";
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.FileCheckUtil", error2);
            return "CheatAppDetector";
        }
    }

    /** 文件存在（原方法 AndroidIdFallbackReader）。 */
    public static boolean exists(String path) {
        return new File(path).exists();
    }

    /** 位串（原私有方法 getAByString(Set,String[])）。 */
    private static String bits(Set<String> found, String[] keys) {
        StringBuilder sb = new StringBuilder();
        for (String key : keys) {
            sb.append(found.contains(key) ? "1" : "0");
        }
        return sb.toString();
    }
}
