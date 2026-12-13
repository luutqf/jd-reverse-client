package com.jd.stat.common.process;

import android.content.Context;
import android.content.pm.PackageInfo;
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
 * 运行中 App 采集器（原混淆类 {@code com.jd.stat.common.process.ProcessAppEnumerator}）。
 *
 * <p>能力：
 * <ul>
 *   <li>应用 label 缓存查询（{@link #MapsScanner(Context, String)}）；</li>
 *   <li>按包名列表扫描 `/proc/*\/cmdline`，判断哪些 App 正在运行（{@link #MapsScanner(LinkedList)}）；</li>
 *   <li>采集京东系 App 的运行实例（{@link LiveAppModel}）。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 field24539、方法 MapsScanner/b 已语义化。
 */
public class RunningAppCollector {

    /** 包名 → label 缓存（原 field24539）。 */
    static final Hashtable<String, String> LABEL_CACHE = new Hashtable<>();

    /** 取 App label（原方法 MapsScanner(Context,String)）。 */
    public static String MapsScanner(Context context, String packageName) {
        try {
            if (LABEL_CACHE.containsKey(packageName)) {
                return LABEL_CACHE.get(packageName);
            }
            PackageManager pm = context.getPackageManager();
            PackageInfo info = com.jd.stat.common.PackageInfoGetter.b(context, packageName, 0);
            String label = info.applicationInfo.loadLabel(pm).toString();
            LABEL_CACHE.put(info.packageName, label);
            return label;
        } catch (PackageManager.NameNotFoundException unused) {
            return packageName;
        }
    }

    /** 是否非系统进程（原方法 b(String)）。 */
    private static boolean isUserProcess(String name) {
        if (TextUtils.isEmpty(name)) {
            return false;
        }
        return !isSystemProcess(name);
    }

    /** 扫描 /proc 判断包名运行状态（原方法 MapsScanner(LinkedList)）。 */
    public static String MapsScanner(LinkedList<String> packageNames) {
        if (packageNames == null) {
            return "";
        }
        LinkedHashMap<String, String> status = new LinkedHashMap<>();
        for (int i = 0; i < packageNames.size(); i++) {
            status.put(packageNames.get(i), "0");
        }
        File[] processes = new File("/proc").listFiles();
        if (processes == null) {
            return "";
        }
        for (File dir : processes) {
            if (dir.isDirectory() && TextUtils.isDigitsOnly(dir.getName())) {
                try {
                    BufferedReader reader = new BufferedReader(new FileReader(
                            "/proc/" + Integer.parseInt(dir.getName()) + "/cmdline"));
                    String cmdline = reader.readLine();
                    reader.close();
                    for (int i = 0; i < packageNames.size(); i++) {
                        if (cmdline.contains(packageNames.get(i))) {
                            status.put(packageNames.get(i), "1");
                            packageNames.remove(i);
                            if (packageNames.isEmpty()) {
                                return com.jd.stat.common.utils.JdStatUtils.a(",", status.values());
                            }
                            break;
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        return com.jd.stat.common.utils.JdStatUtils.a("", status.values());
    }

    /** 采集京东系运行 App（原方法 MapsScanner(Context)）。 */
    public static List<LiveAppModel> MapsScanner(Context context) {
        ArrayList<LiveAppModel> apps = new ArrayList<>();
        try {
            File[] processes = new File("/proc").listFiles();
            if (processes == null) {
                return apps;
            }
            for (File dir : processes) {
                if (dir.isDirectory()) {
                    try {
                        LiveAppModel app = new LiveAppModel(Integer.parseInt(dir.getName()));
                        if ("com.jingdong.app.mall,com.jd.jrapp,com.jingdong.pdj,com.thestore.main"
                                .contains(app.d())) {
                            app.field24532 = MapsScanner(context, app.d());
                            if (isUserProcess(app.field24531)) {
                                apps.add(app);
                            }
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        return apps;
    }

    /** 是否系统进程（原方法 MapsScanner(String)）。 */
    private static boolean isSystemProcess(String name) {
        if (TextUtils.isEmpty(name)) {
            return false;
        }
        return name.startsWith("com.android") || name.contains("system");
    }
}
