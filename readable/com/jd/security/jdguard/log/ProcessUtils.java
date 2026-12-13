package com.jd.security.jdguard.log;

import android.app.Application;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.jingdong.sdk.baseinfo.BaseInfo;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * JDG 进程工具（原混淆类 {@code bt.e}）。
 *
 * <p>用于判断当前进程是否为主进程（JDG 只在主进程初始化，见
 * {@code gs.b} 的 onlyInitInMainProcess）。
 *
 * <p>关键逻辑：
 * <ul>
 *   <li>SDK≥28 优先用 {@code Application.getProcessName()}；</li>
 *   <li>否则读 `/proc/&lt;pid&gt;/cmdline`；</li>
 *   <li>进程名缓存于静态字段。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 f1868a、方法 a~f 已语义化。
 */
public class ProcessUtils {

    /** 进程名缓存（原字段 f1868a）。 */
    private static String cachedProcessName;

    /** 包名（原方法 a）。 */
    private static String packageName(@NonNull Context context) {
        return context.getPackageName();
    }

    /** 读取指定 pid 的进程名（/proc/&lt;pid&gt;/cmdline，原方法 b）。 */
    public static String getBByInt(int pid) throws Throwable {
        FileInputStream in = null;
        BufferedReader reader = null;
        try {
            in = new FileInputStream("/proc/" + pid + "/cmdline");
            reader = new BufferedReader(new InputStreamReader(in));
            char[] buffer = new char[64];
            reader.read(buffer);
            int length = 0;
            for (int i = 0; i < 64 && buffer[i] != 0; i++) {
                length++;
            }
            return new String(buffer, 0, length);
        } catch (Throwable error2) {
            return "";
        } finally {
            CodecUtils.closeQuietly(reader);
            CodecUtils.closeQuietly(in);
        }
    }

    /** 当前进程名（带缓存，原方法 c）。 */
    public static String getCByContext(Context context) {
        String name = cachedProcessName;
        if (name != null) {
            return name;
        }
        String resolved = resolveProcessName(context);
        cachedProcessName = resolved;
        return resolved;
    }

    /** 解析进程名（原方法 d）：SDK≥28 用 Application.getProcessName，否则读 /proc/self/cmdline。 */
    private static String resolveProcessName(Context context) {
        String processName = BaseInfo.getAndroidSDKVersion() >= 28 ? Application.getProcessName() : "";
        if (!TextUtils.isEmpty(processName)) {
            return processName;
        }
        int pid = Process.myPid();
        if (context != null && pid > 0) {
            byte[] buffer = new byte[128];
            FileInputStream in = null;
            try {
                in = new FileInputStream("/proc/" + pid + "/cmdline");
                int length = in.read(buffer);
                if (length > 0) {
                    int end = 0;
                    while (end < length) {
                        byte b = buffer[end];
                        if (b > 0 && b <= 128) {
                            end++;
                            continue;
                        }
                        break;
                    }
                    return new String(buffer, 0, end);
                }
            } catch (Throwable unused) {
                return "";
            } finally {
                CodecUtils.closeQuietly(in);
            }
        }
        return "";
    }

    /** 当前是否主进程（原方法 e）。 */
    public static boolean getCurrentIs(Context context) {
        return isCurrent(packageName(context));
    }

    /** 进程名是否为当前进程（原方法 f）。 */
    public static boolean isCurrent(String processName) {
        if (TextUtils.isEmpty(processName)) {
            return false;
        }
        String current = null;
        try {
            current = getCByContext(os.a.E());
            if (current == null || current.length() == 0) {
                current = "";
            }
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(current)) {
            try {
                current = getBByInt(Process.myPid()).trim();
            } catch (Throwable unused2) {
                current = "";
            }
        }
        return processName.equals(current);
    }

    // ==================== 原方法名兼容层（第 3 期补全：a/d 别名） ====================

    /** 包名（原私有方法 a）。 */
    private static String getPackageName(@NonNull Context context) {
        return packageName(context);
    }

    /** 解析进程名（原私有方法 d）。 */
    private static String parse(Context context) {
        return resolveProcessName(context);
    }

    /**
     * 进程名是否对应指定进程（原方法 f 的完整逻辑）：
     * <pre>
     * ① getCByContext(os.a.E()) 取当前进程名（SDK≥28 getProcessName / 否则 /proc/self/cmdline）
     * ② 为空 → getBByInt(Process.myPid()).trim()（/proc/&lt;pid&gt;/cmdline 64 字符缓冲）
     * ③ 与入参比较
     * </pre>
     */
    public static boolean isSpecified(String processName) {
        if (TextUtils.isEmpty(processName)) {
            return false;
        }
        String current = "";
        try {
            current = getCByContext(os.EvaEngineContext.getContext());
            if (current == null) {
                current = "";
            }
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(current)) {
            try {
                current = getBByInt(Process.myPid()).trim();
            } catch (Throwable unused2) {
                current = "";
            }
        }
        return processName.equals(current);
    }

    /** 当前进程名（原方法 c 的别名，便于逆向对照）。 */
    public static String getCurrent(Context context) {
        return getCByContext(context);
    }
}
