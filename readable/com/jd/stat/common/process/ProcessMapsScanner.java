package com.jd.stat.common.process;

import android.os.Process;
import android.text.TextUtils;
import com.jd.stat.common.utils.JdStatUtils;
import com.jd.stat.security.JdStatGlobalContext;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/**
 * 进程 maps 扫描器（原混淆类 {@code com.jd.stat.common.process.MapsScanner}，216 行）。
 *
 * <p>JD Stat 通过读取 `/proc/&lt;pid&gt;/maps` 检测**可疑 .so 注入**：
 * <ul>
 *   <li>白名单正则：webview/chrome/tencent(MM/QQ/TBS)/qzone/lbe 等常见 SDK 路径；</li>
 *   <li>{@link #scanSuspiciousLibs()}（原方法 a()）：按 `g.c()` 判定走两种扫描（排除自身包名 vs 排除 "com.jingdong.app.mall"）；</li>
 *   <li>{@link #scanMaps(int, String)}（原方法 ProcessAppEnumerator(int)/a(int)）：遍历 maps 行，收集 /data 下 .so 中不在白名单且不含排除包的路径；</li>
 *   <li>{@link #scanMaps(int, Collection)}（原方法 a(int,Collection)）：回调式扫描（每行 → MapLineCallback.a(String[])）；</li>
 *   <li>{@link #scanWith(MapLineCallback)} / {@link #scanAll(Collection)}：单/多回调入口。</li>
 * </ul>
 *
 * <p>结果形态：`HashSet.toString()`（形如 `[/data/app/xxx/lib/yyy.so, ...]`）。
 *
 * <p>可读化说明：原字段 field24537/field24538、内部接口 a、方法 a/ProcessAppEnumerator 已语义化。
 */
public class ProcessMapsScanner {

    /** 常见 SDK .so 路径白名单（原 field24537）。 */
    public static String[] KNOWN_SDK_PATTERNS = {
            "^/data/app/com.google.android.webview.*",
            "^/data/app/com.android.webview.*'",
            "^/data/app/com.android.chrome.*",
            "^/data/app/com.google.ar.core.*",
            "^/data/data/com.lbe.security.*",
            "^/data/(data|app|app-lib)/com.tencent.mtt.*",
            "^/data/user/\\d{1,3}/com.tencent.mm.*",
            "^/data/(data|app|app-lib)/com.tencent.mm.*",
            "^/data/user/\\d{1,3}/com.tencent.mobileqq.*",
            "^/data/(data|app|app-lib)/com.tencent.mobileqq.*",
            "^/data/user/\\d{1,3}/com.tencent.tbs.*",
            "^/data/(data|app|app-lib)/com.tencent.tbs.*",
            "^/data/(data|app|app-lib)/com.qzone.*",
            "^/data/lbe/.*"
    };

    /** 白名单编译后的 Pattern（原 field24538）。 */
    public static List<Pattern> KNOWN_SDK_REGEXES = JdStatUtils.a(KNOWN_SDK_PATTERNS);

    /** maps 行回调（原内部接口 a）。 */
    public interface MapLineCallback {
        /** 全部回调完成（无剩余匹配项）。 */
        void onComplete();

        /** 扫描异常。 */
        void onError(Throwable error2);

        /** 处理一行 maps（返回 true = 已命中，可移除）。 */
        boolean onMapLine(String[] columns);

        /** 结果字符串。 */
        String result();
    }

    /** 扫描当前进程（原方法 a()）：按 `g.c()` 决定排除包。 */
    public static String scanSuspiciousLibs() {
        if (!TextUtils.equals(g.c(), "100")) {
            return scanMaps(Process.myPid(), g.c());
        }
        return scanMaps(Process.myPid(), "com.jingdong.app.mall");
    }

    /**
     * 扫描指定 pid 的 maps（原方法 ProcessAppEnumerator(int)/a(int)）：
     * <pre>
     * 排除条件：d.q() 或 d.c() 为空 → ""
     * 逐行 split(" ") 取最后一列：
     *   以 .so 结尾 && 以 /data 开头 && 不含排除包 && 不匹配白名单 → 加入结果集
     * </pre>
     *
     * @param pid         进程号
     * @param excludePkg  排除包名（当前 App）
     * @return 可疑 .so 路径集合字符串
     */
    public static String scanMaps(int pid, String excludePkg) throws Throwable {
        if (com.jd.stat.common.AppInfoUtils.q() || TextUtils.isEmpty(com.jd.stat.common.AppInfoUtils.c())) {
            return "";
        }
        HashSet<String> suspicious = new HashSet<>();
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(
                    String.format(Locale.ENGLISH, "/proc/%d/maps", pid)));
            while (true) {
                String line = reader.readLine();
                if (line == null) {
                    break;
                }
                String[] columns = line.split(" ");
                if (columns.length == 0) {
                    continue;
                }
                String path = columns[columns.length - 1];
                if (!path.endsWith(".so") || !path.startsWith("/data")
                        || path.contains(excludePkg)) {
                    continue;
                }
                boolean whitelisted = false;
                for (Pattern pattern : KNOWN_SDK_REGEXES) {
                    if (pattern.matcher(path).matches()) {
                        whitelisted = true;
                        break;
                    }
                }
                if (!whitelisted) {
                    suspicious.add(path);
                }
            }
        } catch (Exception unused) {
            // 读取失败返回已收集结果
        } finally {
            JdStatUtils.a((Closeable) reader);
        }
        return suspicious.toString();
    }

    /**
     * 回调式扫描（原方法 a(int,Collection)）：
     * <pre>
     * 逐行读取 maps → 每个未命中回调 onMapLine(columns)
     * 命中从待处理链表移除；全部结束 → onComplete()
     * 异常 → 对剩余回调 onError(e)
     * </pre>
     */
    public static void scanMaps(int pid, Collection<MapLineCallback> callbacks) throws Throwable {
        LinkedList<MapLineCallback> pending = new LinkedList<>(callbacks);
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(
                    String.format(Locale.ENGLISH, "/proc/%d/maps", pid)));
            while (true) {
                String line = reader.readLine();
                if (line == null) {
                    break;
                }
                String[] columns = line.split(" ");
                if (columns.length > 0) {
                    Iterator<MapLineCallback> it = pending.iterator();
                    while (it.hasNext()) {
                        if (it.next().onMapLine(columns)) {
                            it.remove();
                        }
                    }
                }
                if (pending.isEmpty()) {
                    break;
                }
            }
            for (MapLineCallback callback : callbacks) {
                callback.onComplete();
            }
        } catch (Exception error) {
            for (MapLineCallback callback : pending) {
                callback.onError(error);
            }
        } finally {
            JdStatUtils.a((Closeable) reader);
        }
    }

    /** 单回调扫描（原方法 a(InterfaceC0391a)）。 */
    public static void scanWith(MapLineCallback callback) throws Throwable {
        ArrayList<MapLineCallback> callbacks = new ArrayList<>();
        callbacks.add(callback);
        scanMaps(callbacks);
    }

    /** 多回调扫描（原方法 a(Collection)）：扫描当前进程。 */
    public static void scanAll(Collection<MapLineCallback> callbacks) throws Throwable {
        scanMaps(Process.myPid(), callbacks);
    }
}
