package com.jd.stat.common.process;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;

/**
 * 进程/应用枚举器（原混淆类 {@code com.jd.stat.common.process.ProcessAppEnumerator}，132 行）。
 *
 * <p>JD Stat 通过 `/proc` 枚举运行中的应用：
 * <ul>
 *   <li>{@link #appLabel(Context, String)}（原方法 MapsScanner(Context,String)）：包名 → 应用名
 *       （PackageManager + Hashtable 缓存；NameNotFound → 返回包名）；</li>
 *   <li>{@link #isThirdParty(String)}（原方法 b）：是否第三方应用；</li>
 *   <li>{@link #markRunning(LinkedList)}（原方法 MapsScanner(LinkedList)）：给定包名列表 →
 *       扫描 `/proc/<pid>/cmdline` 标记 "1"/"0"（";"/"," 拼接）；</li>
 *   <li>{@link #listTargetApps(Context)}（原方法 MapsScanner(Context)）：枚举运行中的目标 App
 *       （京东系四包：com.jingdong.app.mall / com.jd.jrapp / com.jingdong.pdj / com.thestore.main）。</li>
 * </ul>
 *
 * <h3>目标包白名单</h3>
 * <pre>
 * com.jingdong.app.mall, com.jd.jrapp, com.jingdong.pdj, com.thestore.main
 * </pre>
 *
 * <p>可读化说明：原字段 field24539、方法 MapsScanner/b 已语义化。
 */
public class ProcessAppEnumerator {

    /** 包名 → 应用名缓存（原 field24539）。 */
    static final Hashtable<String, String> LABEL_CACHE = new Hashtable<>();

    /** 京东系目标包（原内联字符串）。 */
    private static final String TARGET_PACKAGES =
            "com.jingdong.app.mall,com.jd.jrapp,com.jingdong.pdj,com.thestore.main";

    /**
     * 包名 → 应用名（原方法 MapsScanner(Context,String)）：
     * <pre>
     * 缓存命中 → 返回
     * 否则 PackageHelper.b(context,pkg,0) → loadLabel → 缓存
     * NameNotFound → 返回包名
     * </pre>
     */
    public static String appLabel(Context context, String packageName) {
        try {
            Hashtable<String, String> cache = LABEL_CACHE;
            if (cache.containsKey(packageName)) {
                return cache.get(packageName);
            }
            PackageManager manager = context.getPackageManager();
            android.content.pm.PackageInfo info =
                    com.jd.stat.common.utils.PackageHelper.b(context, packageName, 0);
            String label = info.applicationInfo.loadLabel(manager).toString();
            cache.put(info.packageName, label);
            return label;
        } catch (PackageManager.NameNotFoundException unused) {
            return packageName;
        }
    }

    /** 是否第三方应用（原方法 b）：非空且非系统应用。 */
    private static boolean isThirdParty(String packageName) {
        if (TextUtils.isEmpty(packageName)) {
            return false;
        }
        return !isSystemPackage(packageName);
    }

    /**
     * 标记运行中的包（原方法 MapsScanner(LinkedList)）：
     * <pre>
     * 初始 map：每个包 → "0"
     * 遍历 /proc/&lt;数字&gt;/cmdline：
     *   包含某包名 → 置 "1" 并从待查列表移除
     *   全部命中 → 返回
     * 结果：map.values() 拼接
     * </pre>
     */
    public static String markRunning(LinkedList<String> packageNames) {
        if (packageNames == null) {
            return "";
        }
        LinkedHashMap<String, String> flags = new LinkedHashMap<>();
        for (int i = 0; i < packageNames.size(); i++) {
            flags.put(packageNames.get(i), "0");
        }
        File[] procDirs = new File("/proc").listFiles();
        if (procDirs == null) {
            return "";
        }
        for (File dir : procDirs) {
            if (!dir.isDirectory() || !TextUtils.isDigitsOnly(dir.getName())) {
                continue;
            }
            try {
                BufferedReader reader = new BufferedReader(
                        new FileReader("/proc/" + Integer.parseInt(dir.getName()) + "/cmdline"));
                String cmdline = reader.readLine();
                reader.close();
                for (int i = 0; i < packageNames.size(); i++) {
                    if (cmdline.contains(packageNames.get(i))) {
                        flags.put(packageNames.get(i), "1");
                        packageNames.remove(i);
                        if (packageNames.isEmpty()) {
                            return joinFlags(flags);
                        }
                        break;
                    }
                }
            } catch (Exception unused) {
                // 进程可能已退出
            }
        }
        return joinFlags(flags);
    }

    /** 拼接标记值（原 o.a 调用，兼容两种分隔符）。 */
    private static String joinFlags(LinkedHashMap<String, String> flags) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (String value : flags.values()) {
            sb.append(value);
            if (i < flags.size() - 1) {
                sb.append(",");
            }
            i++;
        }
        return sb.toString();
    }

    /**
     * 枚举运行中的目标 App（原方法 MapsScanner(Context)）：
     * <pre>
     * 遍历 /proc/&lt;pid&gt;：
     *   LiveAppModel(pid) → 进程名 d()
     *   在京东系四包内 → 应用名 + isThirdParty 过滤 → 加入结果
     * </pre>
     */
    public static List<LiveAppModel> listTargetApps(Context context) {
        ArrayList<LiveAppModel> result = new ArrayList<>();
        try {
            File[] procDirs = new File("/proc").listFiles();
            if (procDirs == null) {
                return result;
            }
            for (File dir : procDirs) {
                if (!dir.isDirectory()) {
                    continue;
                }
                try {
                    LiveAppModel model = new LiveAppModel(Integer.parseInt(dir.getName()));
                    if (!TARGET_PACKAGES.contains(model.d())) {
                        continue;
                    }
                    model.field24532 = appLabel(context, model.d());
                    if (isThirdParty(model.field24531)) {
                        result.add(model);
                    }
                } catch (NumberFormatException unused) {
                    // 非 pid 目录
                }
            }
        } catch (Throwable unused2) {
        }
        return result;
    }

    /** 是否系统包（原方法 MapsScanner(String)）：com.android 前缀或含 "system"。 */
    private static boolean isSystemPackage(String packageName) {
        if (TextUtils.isEmpty(packageName)) {
            return false;
        }
        return packageName.startsWith("com.android") || packageName.contains("system");
    }
}
