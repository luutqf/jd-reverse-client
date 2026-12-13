package com.jd.stat.common.process;

import android.os.Process;
import android.text.TextUtils;
import com.jd.stat.common.utils.JdStatUtils;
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
 * /proc/pid/maps 扫描器（原混淆类 {@code com.jd.stat.common.process.MapsScanner}）。
 *
 * <p>两种用途：
 * <ol>
 *   <li>{@link #getCurrent(int)} / {@link #ProcessAppEnumerator(int)}：列出进程加载的**第三方 /data 下 .so**，
 *       排除常见 webview/浏览器/腾讯系路径（{@link #IGNORED_SO_PATTERNS}）；</li>
 *   <li>{@link #getCurrent(Collection)}：逐行喂给探针回调（{@link ProcessScanCallback}），
 *       命中即移除；全部处理完对剩余回调调用 {@link ProcessScanCallback#getCurrent()}。</li>
 * </ol>
 *
 * <p>可读化说明：原字段 field24537/field24538、接口 InterfaceC0391a、方法 a/ProcessAppEnumerator 已语义化。
 */
public class MapsScanner {

    /** 忽略的 .so 路径模式（原 field24537）。 */
    public static String[] IGNORED_SO_PATTERNS = {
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

    /** 忽略模式编译结果（原 field24538）。 */
    public static List<Pattern> IGNORED_SO_REGEX = o.a(IGNORED_SO_PATTERNS);

    /** 当前进程加载的第三方 .so 列表（原方法 getCurrent()）。 */
    public static String getCurrent() {
        return !TextUtils.equals(com.jd.stat.security.JdStatGlobalContext.c(), "100")
                ? ProcessAppEnumerator(Process.myPid()) : getCurrent(Process.myPid());
    }

    /** 第三方 .so（排除本 App 包名）（原方法 ProcessAppEnumerator(int)）。 */
    public static String ProcessAppEnumerator(int pid) throws Throwable {
        if (com.jd.stat.common.AppInfoUtils.q() || TextUtils.isEmpty(com.jd.stat.common.AppInfoUtils.c())) {
            return "";
        }
        HashSet<String> result = new HashSet<>();
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(
                    String.format(Locale.ENGLISH, "/proc/%d/maps", Integer.valueOf(pid))));
            while (true) {
                String line = reader.readLine();
                if (line == null) {
                    break;
                }
                String[] parts = line.split(" ");
                if (parts.length > 0) {
                    String path = parts[parts.length - 1];
                    if (isThirdPartySo(path, com.jd.stat.common.AppInfoUtils.c())) {
                        result.add(path);
                    }
                }
            }
        } catch (Exception unused) {
            if (reader != null) {
                o.a((Closeable) reader);
            }
        } catch (Throwable error2) {
            if (reader != null) {
                o.a((Closeable) reader);
            }
            throw error2;
        }
        if (reader != null) {
            o.a((Closeable) reader);
        }
        return result.toString();
    }

    /** 第三方 .so（排除京东主 App）（原方法 getCurrent(int)）。 */
    public static String getCurrent(int pid) throws Throwable {
        HashSet<String> result = new HashSet<>();
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(
                    String.format(Locale.ENGLISH, "/proc/%d/maps", Integer.valueOf(pid))));
            while (true) {
                String line = reader.readLine();
                if (line == null) {
                    break;
                }
                String[] parts = line.split(" ");
                if (parts.length > 0) {
                    String path = parts[parts.length - 1];
                    if (isThirdPartySo(path, "com.jingdong.app.mall")) {
                        result.add(path);
                    }
                }
            }
        } catch (Exception unused) {
            if (reader != null) {
                o.a((Closeable) reader);
            }
        } catch (Throwable error2) {
            if (reader != null) {
                o.a((Closeable) reader);
            }
            throw error2;
        }
        if (reader != null) {
            o.a((Closeable) reader);
        }
        return result.toString();
    }

    /** 是否为需要上报的第三方 .so（原内联逻辑）。 */
    private static boolean isThirdPartySo(String path, String ownPackage) {
        if (!path.endsWith(".so") || !path.startsWith("/data") || path.contains(ownPackage)) {
            return false;
        }
        for (Pattern pattern : IGNORED_SO_REGEX) {
            if (pattern.matcher(path).matches()) {
                return false;
            }
        }
        return true;
    }

    /** 扫描指定进程 maps 并喂给探针（原方法 getCurrent(int,Collection)）。 */
    public static void getCurrent(int pid, Collection<ProcessScanCallback> callbacks) throws Throwable {
        LinkedList<ProcessScanCallback> remaining = new LinkedList<>(callbacks);
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(
                    String.format(Locale.ENGLISH, "/proc/%d/maps", Integer.valueOf(pid))));
            do {
                String line = reader.readLine();
                if (line == null) {
                    break;
                }
                String[] parts = line.split(" ");
                if (parts.length > 0) {
                    Iterator<ProcessScanCallback> it = remaining.iterator();
                    while (it.hasNext()) {
                        if (it.next().a(parts)) {
                            it.remove();
                        }
                    }
                }
            } while (!remaining.isEmpty());
            for (ProcessScanCallback callback : callbacks) {
                callback.a();
            }
        } catch (Exception error) {
            for (ProcessScanCallback callback : remaining) {
                callback.a(error);
            }
        } finally {
            o.a((Closeable) reader);
        }
    }

    /** 扫描单个探针（原方法 getCurrent(InterfaceC0391a)）。 */
    public static void getCurrent(ProcessScanCallback callback) throws Throwable {
        ArrayList<ProcessScanCallback> callbacks = new ArrayList<>();
        callbacks.add(callback);
        getCurrent(callbacks);
    }

    /** 扫描当前进程（原方法 getCurrent(Collection)）。 */
    public static void getCurrent(Collection<ProcessScanCallback> callbacks) throws Throwable {
        getCurrent(Process.myPid(), callbacks);
    }
}
