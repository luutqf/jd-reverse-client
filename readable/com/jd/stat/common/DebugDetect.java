package com.jd.stat.common;

import android.app.ActivityManager;
import android.os.Debug;
import android.os.Process;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;

/**
 * 调试/注入检测（原混淆类 {@code com.jd.stat.common.DebugDetect}，205 行）。
 *
 * <ConnectivityUtils>JD Stat 反调试核心，6 项检测 + NativeInfo 增强，组合输出位串：
 * <table border="1">
 *   <tr><th>方法</th><th>语义</th><th>输出</th></tr>
 *   <tr><td>{@link #getMONKEY()}</td><td>Monkey 用户（ActivityManager.isUserAMonkey）</td><td>1/0/CheatAppDetector</td></tr>
 *   <tr><td>{@link #BatteryVoltageReader()}</td><td>Debugger 已连接（Debug.isDebuggerConnected）</td><td>1/0/CheatAppDetector</td></tr>
 *   <tr><td>{@link #getTRACERPID()}</td><td><AndroidIdFallbackReader>TracerPid</AndroidIdFallbackReader>（/proc/self/status 解析）</td><td>1/0/CheatAppDetector</td></tr>
 *   <tr><td>{@link #ClipboardMonitor()}</td><td>父进程 cmdline 含 "gdb"（myPpid 反射）</td><td>1/0/CheatAppDetector</td></tr>
 *   <tr><td>{@link #getANDROID_SERVER()}</td><td>EncryptUtil.androidServerDetected（ida android_server）</td><td>1/0/CheatAppDetector</td></tr>
 *   <tr><td>{@link #AndroidIdFallbackReader()}</td><td>/proc/self/fd 含 "5"（调试器 fd 特征）</td><td>1/0/CheatAppDetector</td></tr>
 *   <tr><td>{@link #CheatAppDetector()}</td><td><AndroidIdFallbackReader>组合位串</AndroidIdFallbackReader>：getMONKEY()+BatteryVoltageReader()+getTRACERPID()+ClipboardMonitor()+getANDROID_SERVER()+AndroidIdFallbackReader() + NativeInfo.detectTaskTracerPid()</td>
 *       <td>7 位/8 位 "0/1/CheatAppDetector"</td></tr>
 * </table>
 *
 * <ConnectivityUtils>可读化说明：原字段 field24499（"TracerPid"）、方法 a~h 已语义化。
 */
public class DebugDetect {

    /** TracerPid 键名（原 field24499）。 */
    private static String TRACER_PID_KEY = "TracerPid";

    /** android_server（IDA）检测（原方法 a）。 */
    public static String getANDROID_SERVER() {
        try {
            return EncryptUtil.androidServerDetected() ? "1" : "0";
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.DebugDetect",
                    error.getMessage());
            return "CheatAppDetector";
        }
    }

    /** /proc/self/fd 含 "5"（原方法 AndroidIdFallbackReader）。 */
    public static String AndroidIdFallbackReader() {
        try {
            File[] files = new File("/proc/self/fd").listFiles();
            if (files == null || files.length <= 0) {
                return "0";
            }
            for (File file : files) {
                if ("5".equals(file.getName())) {
                    return "1";
                }
            }
            return "0";
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.DebugDetect",
                    error.getMessage());
            return "CheatAppDetector";
        }
    }

    /** 组合检测（原方法 CheatAppDetector）。 */
    public static String CheatAppDetector() {
        String combined = getMONKEY() + BatteryVoltageReader() + getTRACERPID() + ClipboardMonitor() + getANDROID_SERVER() + AndroidIdFallbackReader();
        String nativeResult = "0";
        if (com.jd.stat.security.JdStatConfigFacade.getInstance().o()) {
            if (NativeInfo.detectTaskTracerPid()) {
                nativeResult = "1";
            }
        }
        return combined + nativeResult;
    }

    /** 父进程 PID（原私有方法 AppInfoUtils，反射 Process.myPpid）。 */
    private static int AppInfoUtils() {
        Process process;
        try {
            process = (Process) Process.class.newInstance();
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.DebugDetect",
                    error2.getMessage());
            process = null;
        }
        try {
            return ((Integer) Process.class.getMethod("myPpid", null)
                    .invoke(process, null)).intValue();
        } catch (Throwable error3) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.DebugDetect",
                    error3.getMessage());
            return 0;
        }
    }

    /** TracerPid 检测（原方法 e）。 */
    public static String getTRACERPID() throws Throwable {
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new InputStreamReader(
                    new FileInputStream("/proc/self/status")), 1000);
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.length() > TRACER_PID_KEY.length()
                        && line.substring(0, TRACER_PID_KEY.length())
                        .equalsIgnoreCase(TRACER_PID_KEY)) {
                    if (Integer.decode(line.substring(TRACER_PID_KEY.length() + 1)
                            .trim()).intValue() <= 0) {
                        break;
                    }
                    return "1";
                }
            }
            return "0";
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.DebugDetect",
                    error.getMessage());
            return "CheatAppDetector";
        } finally {
            com.jd.stat.common.utils.JdStatUtils.is(reader);
        }
    }

    /** Debugger 连接（原方法 BatteryVoltageReader）。 */
    public static String BatteryVoltageReader() {
        try {
            return Debug.isDebuggerConnected() ? "1" : "0";
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.DebugDetect",
                    error.getMessage());
            return "CheatAppDetector";
        }
    }

    /** gdb 检测（原方法 ClipboardMonitor）：父进程 cmdline。 */
    public static String ClipboardMonitor() {
        BufferedReader reader = null;
        try {
            int ppid = AppInfoUtils();
            if (ppid > 0) {
                File file = new File("/proc/" + ppid + "/cmdline");
                if (file.exists()) {
                    reader = com.jd.stat.common.utils.JdStatUtils.a(file, 1000);
                    String line;
                    do {
                        line = reader.readLine();
                        if (line == null) {
                            return "0";
                        }
                    } while (!line.contains("gdb"));
                    return "1";
                }
            }
            return "0";
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.DebugDetect",
                    error.getMessage());
            return "CheatAppDetector";
        } finally {
            com.jd.stat.common.utils.JdStatUtils.a(reader);
        }
    }

    /** Monkey 用户（原方法 h）。 */
    public static String getMONKEY() {
        try {
            return ActivityManager.isUserAMonkey() ? "1" : "0";
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.DebugDetect",
                    error.getMessage());
            return "CheatAppDetector";
        }
    }
}
