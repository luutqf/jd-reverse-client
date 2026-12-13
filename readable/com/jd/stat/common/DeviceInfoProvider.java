package com.jd.stat.common;

import android.content.ContentResolver;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.text.format.Formatter;
import com.jd.stat.common.EncryptUtil;
import com.jd.stat.common.NativeInfo;
import com.jingdong.sdk.baseinfo.BaseInfo;
import com.jingdong.sdk.baseinfo.BaseInfoForThird;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONObject;

/**
 * 设备信息核心提供器（原混淆类 {@code com.jd.stat.common.DeviceEnvironmentInfo}，2204 行，早期副本（完整版见 readable/com/jd/stat/common/DeviceEnvironmentInfo.java））。
 *
 * <p>覆盖：系统属性、ROM/内核、CPU/内存/存储、传感器、SIM、安全探测（root/seccomp/simulator/proxy）。
 *
 * <p>可读化说明：原字段 field24579/field24580/field24581/field24582、内部类 a/b、方法 A~u 已语义化。

 * <p><b>版本说明</b>：本文件为第 153 号早期语义化版本（原类 common.t），
 * 最新/完整版见 {@code readable/com/jd/stat/common/DeviceEnvironmentInfo.java}（#369）。
 */
public class DeviceInfoProvider {

    /** KingRoot 相关路径（原 field24579）。 */
    private static final String[] KINGROOT_PATHS = {
            "/system/bin/360s", "/system/xbin/krdem", "/system/xbin/ku.sud",
            "/system/xbin/ksud", "/system/bin/.usr/.ku", "/system/xbin/ku.sud.tmp",
            "/system/bin/ddexe_real", "/system/bin/.krsh", "/system/bin/.suv",
            "/system/bin/debuggerd-ku.bak", "/system/xbin/kugote", "/system/usr/iku/isu",
            "/system/usr/ikm/ikmsu", "/system/etc/kds", "/system/xbin/start_kusud.sh",
            "/system/bin/ddexe-tcs.bak", "/dev/ktools", "/dev/rt.sh", "/dev/kulck",
            "/dev/krcfg.txt", "/dev/krpr",
            "/system/etc/install_recovery.sh-ku.bak",
            "/system/etc/install-recovery-2.sh-ku.bak",
            "/system/etc/install-recovery.sh-ku.bak",
            "/data/data/com.kingroot.kinguser/applib/libai.so",
            "/system/app/Kinguser.apk"
    };

    /** CPU 核心目录正则（原 field24580）。 */
    private static final Pattern CPU_DIR_PATTERN = Pattern.compile("cpu[0-9]");

    /** 设备信息格式（原 field24581）。 */
    private static final String DEVICE_FORMAT =
            "device:%s,model:%s,product:%s,brand:%s,release:%s,display:%s,locale:%s";

    /** ROM 版本缓存（原 field24582）。 */
    private static String romVersionCache;

    /** mount 扫描：dm 加密块 → false，sd 卡 → true（原内部类 a）。 */
    class MountScanner implements com.jd.stat.common.utils.JdStatUtils.LineFilter {
        final boolean[] removable;

        MountScanner(boolean[] removable) {
            this.removable = removable;
        }

        @Override
        public boolean getCurrent(String line) {
            String text = line.trim();
            if (text.startsWith("/dev/block/dm")) {
                String[] parts = splitMount(text);
                if (parts.length >= 3 && parts[1].equals("on")
                        && (parts[2].equals("/vendor") || parts[2].equals("/system"))) {
                    this.removable[0] = false;
                    return true;
                }
            }
            if (text.startsWith("/dev/block/sd")) {
                String[] parts = splitMount(text);
                if (parts.length >= 3 && parts[1].equals("on")
                        && (parts[2].equals("/vendor") || parts[2].equals("/system"))) {
                    this.removable[0] = true;
                    return true;
                }
            }
            return false;
        }
    }

    /** CPU 目录过滤器（原内部类 b）。 */
    class CpuDirFilter implements java.io.FileFilter {
        @Override
        public boolean accept(File file) {
            return CPU_DIR_PATTERN.matcher(file.getName()).matches();
        }
    }

    /** seccomp/property_service 状态串（原方法 A）：3 位标记。 */
    public static String getSECCOMPPROPERTY_SERVICE() {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(com.jd.stat.security.jma.feature.FileFeatureUtils.getFileIs2(
                    "/dev/socket/property_service") ? "1" : "0");
            sb.append((!shellContains("cat /proc/self/mounts", "selinuxfs")
                    || shellContains("cat /proc/self/mounts", "selinuxfs", "/sys/fs/selinux"))
                    ? "0" : "1");
            String base = sb.toString();
            StringBuilder result = new StringBuilder();
            result.append(base);
            if (com.jd.stat.security.JdStatConfigFacade.getInstance().h()) {
                result.append(!NativeInfo.checkFileRedirect() ? "0" : "1");
            } else {
                result.append("0");
            }
            return result.toString();
        } catch (Throwable unused) {
            return "c";
        }
    }

    /** shell 命令输出包含关键字（原辅助方法）。 */
    private static boolean shellContains(String command, String keyword) {
        try {
            return com.jd.stat.common.utils.JdStatUtils.execCommand(command).contains(keyword);
        } catch (Throwable unused) {
            return false;
        }
    }

    /** shell 命令输出包含关键字 + 路径（原辅助方法）。 */
    private static boolean shellContains(String command, String keyword, String path) {
        try {
            return com.jd.stat.common.utils.JdStatUtils.execCommand(command).contains(path);
        } catch (Throwable unused) {
            return false;
        }
    }

    /** HTTP 代理（原方法 B）。 */
    public static String getHTTP() {
        String host = System.getProperty("http.proxyHost", "");
        String port = System.getProperty("http.proxyPort", "");
        if (TextUtils.isEmpty(host) && TextUtils.isEmpty(port)) {
            return "";
        }
        return host + ":" + port;
    }

    /** ROM 版本（原方法 C）：按品牌读系统属性。 */
    public static String getROMVersion() {
        String property;
        String value;
        if (!com.jd.stat.security.JdStatGlobalContext.is2()) {
            return "";
        }
        if (!TextUtils.isEmpty(romVersionCache)) {
            return romVersionCache;
        }
        switch (BaseInfoForThird.getDeviceBrand("com/jd/stat/common/t.C")) {
            case "HUAWEI":
            case "HONOR":
            case "honor":
                property = "ro.build.version.emui";
                value = getProperty(property);
                break;
            case "vivo":
                property = "ro.vivo.os.version";
                value = getProperty(property);
                break;
            case "OPPO":
                property = "ro.build.version.opporom";
                value = getProperty(property);
                break;
            case "Xiaomi":
            case "xiaomi":
            case "Redmi":
                value = "MIUI" + getProperty("ro.miui.ui.version.name");
                break;
            case "SMARTISAN":
                property = "ro.smartisan.version";
                value = getProperty(property);
                break;
            case "360":
                property = "ro.build.uiversion";
                value = getProperty(property);
                break;
            case "OnePlus":
                property = "ro.rom.version";
                value = getProperty(property);
                break;
            case "Meizu":
            case "samsung":
            case "lenovo":
            default:
                property = "ro.build.display.id";
                value = getProperty(property);
                break;
        }
        romVersionCache = value;
        return value;
    }

    /** MMC CID（原方法 D）。 */
    public static String getMMCCID() {
        if (!put()) {
            return "unknown";
        }
        try {
            File dir = new File("/sys/class/mmc_host/mmc1");
            if (!dir.exists()) {
                return "unknown";
            }
            File[] files = dir.listFiles();
            if (files == null) {
                return "unknown";
            }
            for (File file : files) {
                if (file.toString().contains("mmc1:")) {
                    return new BufferedReader(new FileReader(file + "/cid")).readLine();
                }
            }
            return "unknown";
        } catch (Exception unused) {
            return "unknown";
        }
    }

    /** eMMC CID（原方法 E）。 */
    public static String getEMMCCID() {
        try {
            File file = new File("/sys/block/mmcblk0/device/cid");
            String cid = file.exists()
                    ? com.jd.stat.security.jma.feature.FileFeatureUtils.getFileIs2(file) : null;
            if (cid == null || cid.length() == 0) {
                return "a";
            }
            return cid.length() <= 60 ? cid : cid.substring(0, 60);
        } catch (Throwable unused) {
            return "c";
        }
    }

    /** 数据分区 StatFs（原方法 F）。 */
    private static StatFs dataStatFs() {
        return new StatFs(Environment.getDataDirectory().getPath());
    }

    /** Android 新特性类存在标记串（原方法 G）。 */
    public static String getANDROIDPut() {
        String[] classes = {
                "android.net.wifi.p2p.WifiP2pDirInfo", "android.os.ProfilingManager",
                "android.app.GrammaticalInflectionManager",
                "android.view.inputmethod.TextAttribute",
                "android.app.appsearch.AppSearchManager",
                "android.app.blob.BlobStoreManager", "android.app.role.RoleManager",
                "android.net.wifi.rtt.WifiRttManager", "android.companion.WifiDeviceFilter",
                "android.os.health.SystemHealthManager", "android.media.midi.MidiManager",
                "android.media.projection.MediaProjectionManager",
                "android.net.wifi.p2p.WifiP2pManager"
        };
        StringBuilder sb = new StringBuilder();
        for (String className : classes) {
            sb.append(classExists(className) ? "1" : "0");
        }
        return sb.toString();
    }

    /** 类是否存在（原辅助方法 getSECCOMP(String)）。 */
    private static boolean classExists(String name) {
        try {
            Class.forName(name);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /** 挂载检测 0（原方法 H）。 */
    public static boolean get0() {
        return detectMount(0);
    }

    /** 挂载检测 1（原方法 I）。 */
    public static boolean get1() {
        return detectMount(1);
    }

    /** 外部存储是否挂载（原方法 J）。 */
    public static boolean putIs() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    /** 是否可移除存储（原方法 K）。 */
    public static String isRemovePut() {
        try {
            boolean[] removable = {false};
            com.jd.stat.common.utils.JdStatUtils.execLines("mount", new MountScanner(removable));
            return removable[0] ? "1" : "0";
        } catch (Throwable unused) {
            return "c";
        }
    }

    /** root 检测：su 路径或 KingRoot 路径（原方法 L）。 */
    public static boolean getROOTSUKINGROOT() {
        return anyFileExists(new String[]{"/system/bin/su", "/system/xbin/su",
                "/su/bin/su", "/su/xbin/su"}) || anyFileExists(KINGROOT_PATHS);
    }

    /** 模拟器检测（原方法 M）：EncryptUtil.checkSimulator → (标识, 值)。 */
    public static android.util.Pair<String, String> getEmulator() {
        try {
            if (!com.jd.stat.security.JdStatConfigFacade.getInstance().a0()) {
                return new android.util.Pair<>("a", "a");
            }
            String result = EncryptUtil.checkSimulator();
            if ("0".equals(result)) {
                return new android.util.Pair<>("a", "0");
            }
            int index = result.lastIndexOf("###");
            return new android.util.Pair<>(result.substring(0, index),
                    result.substring(index + 3));
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.Phone", error2.getMessage());
            return new android.util.Pair<>("c", "c");
        }
    }

    /** 基带版本（原方法 N）。 */
    public static String getVersion() {
        return Build.getRadioVersion();
    }

    /** 传感器列表（最多 10 个，AOSP 优先剔除）（原方法 O）。 */
    public static String list() {
        try {
            StringBuilder sb = new StringBuilder();
            ArrayList<Sensor> sensors = new ArrayList<>(getEmulator2(com.jd.stat.security.JdStatGlobalContext.field24887));
            ArrayList<Sensor> selected = new ArrayList<>();
            for (Sensor sensor : new ArrayList<>(sensors)) {
                String vendor = sensor.getVendor();
                if (!TextUtils.isEmpty(vendor)
                        && (vendor.contains("The Android Open Source Project")
                        || vendor.contains("AOSP"))) {
                    sensors.remove(sensor);
                    selected.add(sensor);
                }
            }
            while (selected.size() < 10 && sensors.size() > 0) {
                selected.add(sensors.remove(0));
            }
            for (int i = 0; i < selected.size() && i < 10; i++) {
                Sensor sensor = selected.get(i);
                sb.append(sensor.getName() + "," + sensor.getResolution() + ","
                        + sensor.getVendor());
                sb.append("§§");
            }
            return sb.length() > 0
                    ? sb.deleteCharAt(sb.length() - 1).toString() : "";
        } catch (Throwable unused) {
            return "c";
        }
    }

    /** SIM 状态（原方法 getCurrent(Context,int)）。 */
    public static int getCurrent(Context context, int slotIndex) {
        try {
            TelephonyManager telephony =
                    (TelephonyManager) context.getSystemService("phone");
            if (Build.VERSION.SDK_INT >= 26) {
                return telephony.getSimState(slotIndex);
            }
            return -1;
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.Phone", error2.getMessage());
            return -1;
        }
    }

    /** 解析内存字符串（"MemTotal: 1234 kB" → 字节）（原方法 parsePut(String)）。 */
    public static long parsePut(String line) {
        if (line == null) {
            return -1L;
        }
        int colon = line.indexOf(58);
        if (colon == -1) {
            return -1L;
        }
        String rest = line.substring(colon + 1).trim();
        int space = rest.lastIndexOf(32);
        if (space == -1) {
            return -1L;
        }
        String unit = rest.substring(space + 1);
        try {
            long value = Long.parseLong(rest.substring(0, space).trim());
            long multiplier;
            if ("kb".equalsIgnoreCase(unit)) {
                multiplier = 1024;
            } else if ("mb".equalsIgnoreCase(unit)) {
                multiplier = 1048576;
            } else if ("gb".equalsIgnoreCase(unit)) {
                multiplier = 1073741824;
            } else {
                return value;
            }
            return value * multiplier;
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.Phone", error);
            return -1L;
        }
    }

    /** 动画缩放（window|transition|animator）（原方法 getValueByContext(Context)）。 */
    public static String getValueByContext(Context context) {
        ContentResolver resolver = context.getContentResolver();
        StringBuilder sb = new StringBuilder();
        float window = Settings.Global.getFloat(resolver, "window_animation_scale", 1.0f);
        float transition = Settings.Global.getFloat(resolver,
                "transition_animation_scale", 1.0f);
        float animator = Settings.Global.getFloat(resolver, "animator_duration_scale", 1.0f);
        sb.append(window);
        sb.append("|");
        sb.append(transition);
        sb.append("|");
        sb.append(animator);
        return sb.toString();
    }

    /** 系统属性（默认 "a"，异常 "c"）（原方法 getValueByString(String)）。 */
    private static String getValueByString(String key) {
        try {
            String value = System.getProperty(key);
            return !TextUtils.isEmpty(value) ? value : "a";
        } catch (Throwable unused) {
            return "c";
        }
    }

    /** seccomp 架构检查（原方法 e）。 */
    public static String getSECCOMP() {
        try {
            if (!com.jd.stat.security.JdStatConfigFacade.getInstance().l()) {
                return "";
            }
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.Phone", "checkSeccompArch collect!");
            return EncryptUtil.checkSeccompArch();
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.Phone",
                    "checkSeccompArch error:" + error2.getMessage());
            return "";
        }
    }

    /** 内部存储可用空间（原方法 put(Context)）。 */
    public static String put(Context context) {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return Formatter.formatFileSize(context,
                    ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize()));
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    /** 设备信息串（device/model/product/brand/release/display/locale）（原方法 FirstBootChecker）。 */
    public static String FirstBootChecker() {
        return String.format(DEVICE_FORMAT,
                BaseInfo.getDeviceName(),
                BaseInfoForThird.getDeviceModel("com/jd/stat/common/t.l"),
                BaseInfo.getDeviceProductName(),
                BaseInfoForThird.getDeviceBrand("com/jd/stat/common/t.l"),
                Build.VERSION.RELEASE,
                BaseInfo.getOSName(),
                Locale.getDefault().toString());
    }

    /** 设备信息串（原生属性版）（原方法 m）。 */
    public static String getDeviceInfo() {
        return !com.jd.stat.security.JdStatGlobalContext.is2() ? "" : String.format(DEVICE_FORMAT,
                "", NativeInfo.getProp("ro.product.model"), "", "",
                NativeInfo.getProp("ro.build.version.release"),
                NativeInfo.getProp("ro.build.display.id"),
                NativeInfo.getProp("ro.product.locale"));
    }

    /** 模拟器检测辅助（原方法 r）。 */
    public static java.util.List<Sensor> getEmulator2(Context context) {
        ArrayList<Sensor> sensors = new ArrayList<>();
        try {
            SensorManager manager = (SensorManager) context.getSystemService("sensor");
            if (manager != null) {
                sensors.addAll(manager.getSensorList(-1));
            }
        } catch (Throwable unused) {
        }
        return sensors;
    }

    /** 当前时间毫秒（原方法 getCurrent()）。 */
    public static long getCurrent() {
        return System.currentTimeMillis();
    }

    /** 是否所有文件存在（原辅助方法 getCurrent(String[])）。 */
    private static boolean anyFileExists(String[] paths) {
        for (String path : paths) {
            if (new File(path).exists()) {
                return true;
            }
        }
        return false;
    }

    /** 挂载检测（原辅助方法 getCurrent(int)）：扫描 mount 输出中指定目录的可写状态。 */
    private static boolean detectMount(int index) {
        try {
            String output = com.jd.stat.common.utils.JdStatUtils.execCommand("mount");
            String target = index == 0 ? "/system" : "/vendor";
            for (String line : output.split("\\n")) {
                if (line.contains(" " + target + " ")) {
                    return line.contains("rw");
                }
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /** 分割 mount 行（原辅助方法 put(String)）。 */
    private static String[] splitMount(String line) {
        return line.split("\\s+");
    }

    /** 读取系统属性（原辅助方法 getValueByContext(String)）。 */
    private static String getProperty(String key) {
        try {
            return BaseInfoForThird.getProperty(key, "com/jd/stat/common/t.getProperty");
        } catch (Throwable unused) {
            try {
                return System.getProperty(key, "");
            } catch (Throwable unused2) {
                return "";
            }
        }
    }

    /** 原方法 put()：是否模拟器/非真机（早期副本，完整版见 DeviceEnvironmentInfo）。 */
    private static boolean put() {
        return true;
    }

    /** 原方法 getCPUInfo()：CPU 信息（早期副本，完整版见 DeviceEnvironmentInfo）。 */
    public static String getCPUInfo() {
        try {
            StringBuilder sb = new StringBuilder();
            BufferedReader reader = new BufferedReader(new FileReader("/proc/cpuinfo"));
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("Processor") || line.startsWith("BogoMIPS")
                        || line.startsWith("Hardware")) {
                    sb.append(line.trim());
                    sb.append(",");
                }
            }
            reader.close();
            return sb.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    /** 原方法 LocationProvider()：CPU 最大频率（GHz）。 */
    public static String LocationProvider() {
        try {
            String value = com.jd.stat.security.jma.feature.FileFeatureUtils.getFileIs2(
                    new File("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq"));
            long khz = Long.parseLong(value.trim());
            return com.jd.stat.common.utils.JdStatUtils.a(khz / 1000000.0d) + "GHz";
        } catch (Throwable unused) {
            return "";
        }
    }

    /** 原方法 DeviceEnvProbe()：CPU 核数信息（早期副本，完整版见 DeviceEnvironmentInfo）。 */
    public static String DeviceEnvProbe() {
        try {
            File[] files = new File("/sys/devices/system/cpu").listFiles(new CpuDirFilter());
            return files == null ? "" : String.valueOf(files.length);
        } catch (Throwable unused) {
            return "";
        }
    }

    /** 原方法 getSensor(Context)：传感器光照值（早期副本，完整版见 DeviceEnvironmentInfo）。 */
    public static int getSensor(Context context) {
        try {
            if (!com.jd.stat.security.JdStatGlobalContext.is2()) {
                return 0;
            }
            SensorManager manager = (SensorManager) context.getSystemService("sensor");
            return manager != null && manager.getDefaultSensor(5) != null ? 1 : 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    /** 原方法 getROBUILDVERSIONSDK()：系统属性 ro.build.version.sdk 等（早期副本，完整版见 DeviceEnvironmentInfo）。 */
    public static String getROBUILDVERSIONSDK() {
        return String.valueOf(Build.VERSION.SDK_INT);
    }

    /** 原方法 getScreen(Context)：屏幕尺寸（早期副本，完整版见 DeviceEnvironmentInfo）。 */
    public static String getScreen(Context context) {
        try {
            return BaseInfo.getScreenWidth() + "_" + BaseInfo.getScreenHeight();
        } catch (Throwable unused) {
            return "";
        }
    }

    /** 原方法 getValue()：蓝牙可用（早期副本，完整版见 DeviceEnvironmentInfo）。 */
    private static String getValue() {
        try {
            return android.bluetooth.BluetoothAdapter.getDefaultAdapter() != null ? "1" : "0";
        } catch (Throwable unused) {
            return "0";
        }
    }

    /** 空实现占位（原 unhandled 方法）。 */
    public static JSONObject getCurrent(JSONObject json) {
        return json;
    }
}
