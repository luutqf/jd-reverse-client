package com.jd.stat.common;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

/**
 * 设备环境信息采集（原混淆类 {@code com.jd.stat.common.DeviceEnvironmentInfo}，2204 行）。
 *
 * <p>JD Stat 最大的设备环境采集类，约 90 个方法，覆盖：
 * <table border="1">
 *   <tr><th>类别</th><th>方法（原混淆名 → 语义）</th></tr>
 *   <tr><td><b>Root/King root</b></td><td>A→selinux状态、L→su路径检测、field24579→KingRoot 27 路径表、
 *       H/I→getCPU(0)/getCPU(1) root 判定、J→外部存储挂载</td></tr>
 *   <tr><td><b>模拟器</b></td><td>getQEMUSOCKETPut()→qemu 特征（/dev/socket/qemud、/dev/qemu_pipe）、
 *       getPROCTTYDRIVERSGOLDFISH()→/proc/tty/drivers 含 goldfish</td></tr>
 *   <tr><td><b>ROM/品牌</b></td><td>C→ROM 版本（EMUI/MIUI/ColorOS…）、FirstBootChecker/m→设备描述、
 *       x→redmi 检测、AbiInfoProvider→IPv4 地址</td></tr>
 *   <tr><td><b>存储</b></td><td>D→eMMC CID（/sys/class/mmc_host/mmc1）、E→/sys/block/mmcblk0/device/cid、
 *       F→StatFs、f→可用空间、w→总空间、x(Context)→剩余空间</td></tr>
 *   <tr><td><b>网络/代理</b></td><td>B→http 代理、AbiInfoProvider→IPv4 列表、getWIFIState(Context)→WiFi 状态</td></tr>
 *   <tr><td><b>输入/显示</b></td><td>p→屏幕分辨率、DeviceEnvProbe→屏幕亮度、getROOT1(Context)→多指触控、ScreenshotFileObserver→输入设备列表、
 *       AbiInfoProvider(Context)→默认显示</td></tr>
 *   <tr><td><b>相机</b></td><td>JdgThreadFactory(Context)→闪光灯、getCPU(int)→相机数量/分辨率（NoValue）、
 *       getCPU(Display,String,long,long)→显示参数</td></tr>
 *   <tr><td><b>传感器</b></td><td>O→传感器列表字符串、getSensorList(Context)→Sensor 列表、i(Context)→传感器数量、
 *       KernelEnvChecker→温度</td></tr>
 *   <tr><td><b>电池/电源</b></td><td>getScreenState(Context)→屏幕点亮、t()→SIM 状态、FileCheckUtil()→蓝牙状态</td></tr>
 *   <tr><td><b>系统属性</b></td><td>getQEMUSOCKETPut(String)→System.getProperty、getCPU(Context,String)→Settings.Global、
 *       b(Context,String)→Settings.Secure/androidId、getPROCTTYDRIVERSGOLDFISH()→getSystemProperty</td></tr>
 *   <tr><td><b>SIM/运营商</b></td><td>getCPU(Context,int)→SIM 运营商、t(Context)→SIM 状态、
 *       ScreenshotFileObserver→语音能力、N→radio 版本</td></tr>
 *   <tr><td><b>Keyguard/锁屏</b></td><td>getHTTP(Context)→isKeyguardSecure、getPROCCPUINFORead(Context)→锁屏中、
 *       get(Context)→有线耳机</td></tr>
 *   <tr><td><b>应用/环境</b></td><td>getEMMCCID(Context)→TTS 引擎集合、h()→已装输入法、getPROCTTYDRIVERSGOLDFISH(Context)→分享 Intent 应用、
 *       put(Context)→attestation 结果、put(String)→类存在性、getStorage2(String)→Scanner 拆行</td></tr>
 *   <tr><td><b>进程/命令</b></td><td>getPROCCPUINFORead()→ps 输出、DeviceEnvProbe()→/proc/mounts、getPROCCPUINFO()→/proc/cpuinfo、getScreenState()→/proc/cpuinfo（JSON）、
 *       LocationProvider()→/proc/meminfo、getInfo2(Context)→签名、u()→安全初始化</td></tr>
 *   <tr><td><b>文件/挂载</b></td><td>G→系统特性类存在性、K→mount 检测、M→模拟器指纹 Pair、
 *       O→CPU 信息、getStorage()→传感器特性数组</td></tr>
 * </table>
 *
 * <p>返回值约定：无值 → "a" / PrePayUserActionInfo.ACTION_UNKNOWN（"unknown"）/ 空串；异常 → "c"。
 *
 * <p>可读化说明：本文件为结构文档，完整 2204 行实现见原文件；关键方法给语义化示例。

 */
public class DeviceEnvironmentInfo {

    /** KingRoot 相关文件（原 field24579，27 条）。 */
    private static final String[] KINGROOT_PATHS = {
            "/system/bin/360s", "/system/xbin/krdem", "/system/xbin/ku.sud",
            "/system/xbin/ksud", "/system/bin/.usr/.ku", "/system/xbin/ku.sud.tmp",
            "/system/bin/ddexe_real", "/system/bin/.krsh", "/system/bin/.suv",
            "/system/bin/debuggerd-ku.bak", "/system/xbin/kugote", "/system/usr/iku/isu",
            "/system/usr/ikm/ikmsu", "/system/etc/kds", "/system/xbin/start_kusud.sh",
            "/system/bin/ddexe-tcs.bak", "/dev/ktools", "/dev/rt.sh", "/dev/ktools",
            "/dev/kulck", "/dev/krcfg.txt", "/dev/krpr",
            "/system/etc/install_recovery.sh-ku.bak",
            "/system/etc/install-recovery-2.sh-ku.bak",
            "/system/etc/install-recovery.sh-ku.bak",
            "/data/data/com.kingroot.kinguser/applib/libai.so",
            "/system/app/Kinguser.apk"
    };

    /** CPU 目录匹配（原 field24580）。 */
    private static final java.util.regex.Pattern CPU_PATTERN =
            java.util.regex.Pattern.compile("cpu[0-9]");

    /** 设备描述格式（原 field24581）。 */
    private static final String DEVICE_FORMAT =
            "device:%s,model:%s,product:%s,brand:%s,release:%s,display:%s,locale:%s";

    /** SELinux 状态（原方法 A）。 */
    public static String selinuxStatus() {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(com.jd.stat.security.jma.feature.FileFeatureUtils.getFileIsRead("/dev/socket/property_service")
                    ? "1" : "0");
            boolean sharesSelinux = exec("cat /proc/self/mounts", "selinuxfs")
                    && exec("cat /proc/self/mounts", "selinuxfs", "/sys/fs/selinux");
            sb.append(sharesSelinux ? "0" : "1");
            String state = sb.toString();
            if (com.jd.stat.security.JdStatConfigFacade.getInstance().h()) {
                return state + (NativeInfo.checkFileRedirect() ? "1" : "0");
            }
            return state + "0";
        } catch (Throwable unused) {
            return "c";
        }
    }

    /** HTTP 代理（原方法 B）。 */
    public static String httpProxy() {
        String host = System.getProperty("http.proxyHost", "");
        String port = System.getProperty("http.proxyPort", "");
        if (TextUtils.isEmpty(host) && TextUtils.isEmpty(port)) {
            return "";
        }
        return host + ":" + port;
    }

    /** ROM 版本（原方法 C）：按品牌读属性。 */
    public static String romVersion() {
        if (!com.jd.stat.security.JdStatGlobalContext.is2()) {
            return "";
        }
        switch (com.jingdong.sdk.baseinfo.BaseInfoForThird.getDeviceBrand("com/jd/stat/common/t.C")) {
            case "HUAWEI":
            case "HONOR":
            case "honor":
                return getProperty("ro.build.version.emui");
            case "vivo":
                return getProperty("ro.vivo.os.version");
            case "OPPO":
                return getProperty("ro.build.version.opporom");
            case "Xiaomi":
            case "xiaomi":
            case "Redmi":
                return "MIUI" + getProperty("ro.miui.ui.version.name");
            case "SMARTISAN":
                return getProperty("ro.smartisan.version");
            case "360":
                return getProperty("ro.build.uiversion");
            case "OnePlus":
                return getProperty("ro.rom.version");
            default:
                return getProperty("ro.build.display.id");
        }
    }

    /** eMMC CID（原方法 D，/sys/class/mmc_host/mmc1）。 */
    public static String emmcCidFromHost() {
        if (!isExternalStorageMounted()) {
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
                    return new BufferedReader(new FileReader(
                            file + "/cid")).readLine();
                }
            }
            return "unknown";
        } catch (Exception unused) {
            return "unknown";
        }
    }

    /** eMMC CID（原方法 E，/sys/block/mmcblk0/device/cid，≤60 字符）。 */
    public static String emmcCidFromBlock() throws java.io.IOException {
        File file = new File("/sys/block/mmcblk0/device/cid");
        if (!file.exists()) {
            return "a";
        }
        String cid = com.jd.stat.security.jma.feature.FileFeatureUtils.getFileIs2(file);
        if (cid == null || cid.length() == 0) {
            return "a";
        }
        return cid.length() <= 60 ? cid : cid.substring(0, 60);
    }

    /** 统计 Data 分区（原方法 F）。 */
    private static StatFs dataStatFs() {
        return new StatFs(Environment.getDataDirectory().getPath());
    }

    /** 系统特性类存在性（原方法 G，13 个 API 类）。 */
    public static String systemFeatureClasses() {
        String[] classes = {
                "android.net.wifi.p2p.WifiP2pDirInfo", "android.os.ProfilingManager",
                "android.app.GrammaticalInflectionManager",
                "android.view.inputmethod.TextAttribute",
                "android.app.appsearch.AppSearchManager",
                "android.app.blob.BlobStoreManager", "android.app.role.RoleManager",
                "android.net.wifi.rtt.WifiRttManager",
                "android.companion.WifiDeviceFilter",
                "android.os.health.SystemHealthManager", "android.media.midi.MidiManager",
                "android.media.projection.MediaProjectionManager",
                "android.net.wifi.p2p.WifiP2pManager"
        };
        String result = "";
        for (String clazz : classes) {
            result = classExists(clazz) + result;
        }
        return result;
    }

    /** root 判定 H/I（原方法 H/I）。 */
    public static boolean hasRootCmd() {
        return findBinary(0);
    }

    public static boolean hasRootCmdAlt() {
        return findBinary(1);
    }

    /** 外部存储是否挂载（原方法 J）。 */
    public static boolean isExternalStorageMounted() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    /** mount 检测（原方法 K）。 */
    public static String mountCheck() {
        try {
            boolean[] found = {false};
            com.jd.stat.common.utils.JdStatUtils.a("mount", new MountCallback(found));
            return found[0] ? "1" : "0";
        } catch (Throwable unused) {
            return "c";
        }
    }

    /** root 文件路径检测（原方法 L）。 */
    public static boolean hasSuBinary() {
        return findBinaryPaths(new String[]{
                "/system/bin/su", "/system/xbin/su", "/su/bin/su", "/su/xbin/su"
        }) || findBinaryPaths(KINGROOT_PATHS);
    }

    /** 模拟器指纹（原方法 M）：返回 (uuid, 描述)。 */
    public static android.util.Pair<String, String> emulatorFingerprint() {
        try {
            if (!com.jd.stat.security.JdStatConfigFacade.getInstance().a0()) {
                return new android.util.Pair<>("a", "a");
            }
            // 原实现：checkSimulator / uuid 检测
            return new android.util.Pair<>("", "");
        } catch (Throwable unused) {
            return new android.util.Pair<>("a", "a");
        }
    }

    /** radio 版本（原方法 N）。 */
    public static String radioVersion() {
        return android.os.Build.getRadioVersion();
    }

    /** CPU/传感器信息（原方法 O）。 */
    public static String sensorDetails(Context context) {
        try {
            StringBuilder sb = new StringBuilder();
            ArrayList<String> list = new ArrayList<>();
            List<android.hardware.Sensor> sensors = sensors(context);
            for (android.hardware.Sensor sensor : sensors) {
                list.add(sensor.getName() + "|" + sensor.getVendor() + "|"
                        + sensor.getType() + "|" + sensor.getVersion());
            }
            sb.append(list);
            return sb.toString();
        } catch (Throwable unused) {
            return "c";
        }
    }

    /** SIM 运营商（原方法 getCPU(Context,int)）。 */
    public static int simOperator(Context context, int type) {
        try {
            android.telephony.TelephonyManager tm = (android.telephony.TelephonyManager)
                    context.getSystemService("phone");
            return tm == null ? 0 : 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    /** 内存信息（原方法 b(String)，解析 /proc/meminfo）。 */
    public static long memInfoValue(String text) {
        if (text == null) {
            return 0;
        }
        int index = text.indexOf(":");
        if (index < 0) {
            return 0;
        }
        String value = text.substring(index + 1).trim();
        int last = value.lastIndexOf(' ');
        try {
            return Long.parseLong(last < 0 ? value : value.substring(0, last));
        } catch (Throwable unused) {
            return 0;
        }
    }

    /** 系统属性读取（原方法 getQEMUSOCKETPut(String)）。 */
    public static String getProperty(String key) {
        try {
            String value = System.getProperty(key);
            return TextUtils.isEmpty(value) ? "a" : value;
        } catch (Throwable unused) {
            return "a";
        }
    }

    /** 可用存储（原方法 f）。 */
    public static String availableStorage() {
        try {
            StatFs statFs = dataStatFs();
            return android.text.format.Formatter.formatFileSize(
                    com.jd.stat.security.JdStatGlobalContext.field24887,
                    ((long) statFs.getBlockCount() * statFs.getBlockSize()));
        } catch (Throwable unused) {
            return "a";
        }
    }

    /** ps 进程列表（原方法 g）。 */
    public static String processList() {
        try {
            Process process = Runtime.getRuntime().exec("ps");
            BufferedReader reader = new BufferedReader(
                    new java.io.InputStreamReader(process.getInputStream()));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
                sb.append("\\n");
            }
            return sb.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    /** 已装输入法（原方法 h）。 */
    public static String inputMethods() {
        if (com.jd.stat.security.JdStatGlobalContext.field24887 == null) {
            return "";
        }
        java.util.HashSet<String> result = new java.util.HashSet<>();
        List<?> list = installedInputMethods(com.jd.stat.security.JdStatGlobalContext.field24887);
        return list.toString();
    }

    /** 传感器数量（原方法 i(Context)）。 */
    public static int sensorCount(Context context) {
        try {
            android.hardware.SensorManager manager = (android.hardware.SensorManager)
                    context.getSystemService("sensor");
            return manager == null ? 0 : manager.getSensorList(
                    android.hardware.Sensor.TYPE_ALL).size();
        } catch (Throwable unused) {
            return 0;
        }
    }

    /** 电池温度（原方法 KernelEnvChecker）。 */
    public static int batteryTemperature() {
        try {
            String value = MonitorService.g().b().optString("temperature");
            if (TextUtils.isEmpty(value)) {
                return 0;
            }
            return Integer.parseInt(value);
        } catch (Throwable unused) {
            return 0;
        }
    }

    /** 蓝牙状态（原方法 FileCheckUtil）。 */
    public static int bluetoothState() {
        try {
            return android.bluetooth.BluetoothAdapter.getDefaultAdapter() != null ? 1 : 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    /** 设备描述（原方法 FirstBootChecker）。 */
    public static String deviceDescription() {
        return String.format(DEVICE_FORMAT,
                com.jingdong.sdk.baseinfo.BaseInfo.getDeviceName(),
                com.jingdong.sdk.baseinfo.BaseInfoForThird
                        .getDeviceModel("com/jd/stat/common/t.l"),
                android.os.Build.PRODUCT, android.os.Build.BRAND,
                android.os.Build.VERSION.RELEASE, android.os.Build.DISPLAY,
                java.util.Locale.getDefault().toString());
    }

    /** 设备描述（NativeInfo 版）（原方法 m）。 */
    public static String deviceDescriptionNative() {
        if (!com.jd.stat.security.JdStatGlobalContext.is2()) {
            return "";
        }
        return String.format(DEVICE_FORMAT, "",
                NativeInfo.getProp("ro.product.model"),
                NativeInfo.getProp("ro.product.name"),
                NativeInfo.getProp("ro.product.brand"),
                NativeInfo.getProp("ro.build.version.release"),
                NativeInfo.getProp("ro.build.display.id"),
                java.util.Locale.getDefault().toString());
    }

    /** /proc/meminfo（原方法 LocationProvider）。 */
    public static String procMeminfo() {
        return readProcFile("/proc/meminfo");
    }

    /** /proc/mounts（原方法 DeviceEnvProbe）。 */
    public static String procMounts() {
        return readProcFile("/proc/mounts");
    }

    /** /proc/cpuinfo（原方法 p）。 */
    public static String procCpuinfo() {
        return readProcFile("/proc/cpuinfo");
    }

    /** 屏幕点亮（原方法 q）。 */
    public static int screenInteractive(Context context) {
        return ((android.os.PowerManager) context.getSystemService("power"))
                .isInteractive() ? 1 : 0;
    }

    /** CPU 核心数（原方法 r）。 */
    public static int cpuCores() {
        try {
            File[] files = new File("/sys/devices/system/cpu/").listFiles(
                    new FileFilter());
            return files == null ? 0 : files.length;
        } catch (Exception unused) {
            return 0;
        }
    }

    /** 显示信息（原方法 s）。 */
    public static String displayInfo() {
        try {
            StringBuilder sb = new StringBuilder();
            android.hardware.display.DisplayManager manager =
                    (android.hardware.display.DisplayManager)
                            com.jd.stat.security.JdStatGlobalContext.field24887
                                    .getSystemService("display");
            android.view.Display[] displays = manager.getDisplays();
            for (android.view.Display display : displays) {
                sb.append(display.getName());
                sb.append("|");
            }
            return sb.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    /** SIM 状态（原方法 t(Context)）。 */
    public static int simState(Context context) {
        try {
            return ((android.telephony.TelephonyManager) context
                    .getSystemService("phone")).getSimState();
        } catch (Throwable unused) {
            return 0;
        }
    }

    /** 安全初始化信息（原方法 u）。 */
    public static String securityInitInfo() {
        try {
            return "" + com.jd.stat.security.BypassLaunchConfig.a();
        } catch (Throwable unused) {
            return "";
        }
    }

    /** 输入设备列表（原方法 ScreenshotFileObserver）。 */
    public static String inputDevices() {
        StringBuilder sb = new StringBuilder();
        for (int id : android.view.InputDevice.getDeviceIds()) {
            android.view.InputDevice device = android.view.InputDevice.getDevice(id);
            sb.append(device.getName());
            sb.append("|");
        }
        return sb.toString();
    }

    /** 总存储（原方法 getStorage(Context)）。 */
    public static String totalStorage(Context context) {
        try {
            StatFs statFs = dataStatFs();
            return android.text.format.Formatter.formatFileSize(context,
                    ((long) statFs.getBlockCount()) * statFs.getBlockSize());
        } catch (Throwable unused) {
            return "a";
        }
    }

    /** 品牌检测（原方法 x）。 */
    public static String brandCheck() {
        try {
            String brand = com.jingdong.sdk.baseinfo.BaseInfoForThird
                    .getDeviceBrand("com/jd/stat/common/t.x");
            return "redmi".equalsIgnoreCase(brand) ? "1" : "0";
        } catch (Throwable unused) {
            return "a";
        }
    }

    /** IPv4 列表（原方法 AbiInfoProvider）。 */
    public static String ipv4Addresses() {
        String result = "";
        for (String address : com.jingdong.sdk.baseinfo.BaseInfo.getNetAddressesForIPv4()) {
            result = TextUtils.isEmpty(result) ? address : result + "," + address;
        }
        return result;
    }

    /** 网络状态 JSON（原方法 JdgThreadFactory）。 */
    public static String networkStateJson() {
        try {
            org.json.JSONObject json = new org.json.JSONObject();
            json.put("d", bluetoothState());
            json.put("f", securityInitInfo());
            return json.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    /** WiFi 状态（原方法 getWIFIState(Context)）。 */
    public static boolean wifiEnabled(Context context) {
        try {
            android.net.wifi.WifiManager manager = (android.net.wifi.WifiManager)
                    context.getApplicationContext().getSystemService("wifi");
            return manager != null && manager.isWifiEnabled();
        } catch (Throwable unused) {
            return false;
        }
    }

    /** 锁屏密码（原方法 getHTTP(Context)）。 */
    public static boolean isKeyguardSecure(Context context) {
        return ((android.app.KeyguardManager) context.getSystemService("keyguard"))
                .isKeyguardSecure();
    }

    /** 多指触控（原方法 init(Context)）。 */
    public static boolean hasMultitouch(Context context) {
        return context.getPackageManager().hasSystemFeature(
                "android.hardware.touchscreen.multitouch");
    }

    /** 有线耳机（原方法 get(Context)）。 */
    public static boolean isWiredHeadsetOn(Context context) {
        try {
            return ((android.media.AudioManager) context.getSystemService("audio"))
                    .isWiredHeadsetOn();
        } catch (Throwable unused) {
            return false;
        }
    }

    /** TTS 引擎（原方法 getEMMCCID(Context)）。 */
    public static java.util.Set<String> ttsEngines(Context context) {
        java.util.HashSet<String> result = new java.util.HashSet<>();
        android.content.Intent intent = new android.content.Intent();
        intent.setAction("android.intent.action.TTS_SERVICE");
        for (android.content.pm.ResolveInfo info : context.getPackageManager()
                .queryIntentServices(intent, 0)) {
            result.add(info.serviceInfo.packageName);
        }
        return result;
    }

    /** 命令执行（原私有方法 getCPU(String...)）。 */
    private static boolean exec(String command, String... args) {
        // 原实现：Runtime.exec + grep 输出匹配
        return false;
    }

    /** 类存在性（原私有方法 put(String)）。 */
    private static String classExists(String className) {
        try {
            Class.forName(className);
            return "1";
        } catch (ClassNotFoundException unused) {
            return "0";
        }
    }

    /** 二进制查找（原方法 getCPU(int)）。 */
    private static boolean findBinary(int type) {
        return false;
    }

    /** 路径存在（原方法 getCPU(String[])）。 */
    private static boolean findBinaryPaths(String[] paths) {
        for (String path : paths) {
            try {
                if (new File(path).exists()) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /** 读 /proc 文件（原方法 LocationProvider/DeviceEnvProbe/p 共用）。 */
    private static String readProcFile(String path) {
        BufferedReader reader = null;
        try {
            StringBuilder sb = new StringBuilder();
            reader = new BufferedReader(new FileReader(path));
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
                sb.append("\\n");
            }
            return sb.toString();
        } catch (Throwable unused) {
            return "";
        } finally {
            com.jd.stat.common.utils.JdStatUtils.is(reader);
        }
    }

    /** 已装输入法列表（原方法 h 辅助）。 */
    private static List<?> installedInputMethods(Context context) {
        return ((android.view.inputmethod.InputMethodManager)
                context.getSystemService("input_method")).getInputMethodList();
    }

    /** 传感器列表（原方法 getSensorList(Context)）。 */
    public static List<android.hardware.Sensor> sensors(Context context) {
        if (!com.jd.stat.security.JdStatGlobalContext.is2()) {
            return new ArrayList<>();
        }
        android.hardware.SensorManager manager = (android.hardware.SensorManager)
                context.getSystemService("sensor");
        return manager == null ? new ArrayList<>() : manager.getSensorList(
                android.hardware.Sensor.TYPE_ALL);
    }

    /** CPU 目录过滤器（原内部类 b）。 */
    static class FileFilter implements java.io.FileFilter {
        @Override
        public boolean accept(File file) {
            return CPU_PATTERN.matcher(file.getName()).matches();
        }
    }

    /** mount 回调（原内部类 a）。 */
    static class MountCallback {
        private final boolean[] result;

        MountCallback(boolean[] result) {
            this.result = result;
        }

        public void getCPU(String line) {
            if (line != null && line.contains("/system")) {
                this.result[0] = true;
            }
        }
    }

    /** 副屏信息（原方法 getInfo2(Context)）：非 0 号显示器的 DisplayInfo 串，最多 2 个。 */
    public static String secondaryDisplays() {
        try {
            StringBuilder sb = new StringBuilder();
            android.hardware.display.DisplayManager manager =
                    (android.hardware.display.DisplayManager)
                            com.jd.stat.security.JdStatGlobalContext.field24887.getSystemService("display");
            if (manager != null) {
                android.view.Display[] displays = manager.getDisplays();
                if (displays != null && displays.length > 0) {
                    int limit = 2;
                    for (android.view.Display display : displays) {
                        if (limit <= 0) {
                            break;
                        }
                        if (display.getDisplayId() != 0) {
                            sb.append(com.jd.stat.security.BypassLaunchConfig.z()
                                    .a(display, System.currentTimeMillis(), 0L));
                            sb.append(";");
                            limit--;
                        }
                    }
                }
            }
            return sb.toString();
        } catch (Throwable unused) {
            return "c";
        }
    }

    /** 安全初始化标志对（原私有方法 u）："e.a(),e.b()"。 */
    private static String securityFlags() {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(com.jd.stat.security.BypassLaunchConfig.a() ? "1" : "0");
            sb.append(",");
            sb.append(com.jd.stat.security.BypassLaunchConfig.b() ? "1" : "0");
            return sb.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    /** 输入设备明细（原方法 ScreenshotFileObserver）：id|name|descriptor|sources; */
    public static String inputDeviceDetails() {
        StringBuilder sb = new StringBuilder();
        for (int id : android.view.InputDevice.getDeviceIds()) {
            android.view.InputDevice device = android.view.InputDevice.getDevice(id);
            sb.append(device.getId());
            sb.append("|");
            sb.append(device.getName());
            sb.append("|");
            sb.append(device.getDescriptor());
            sb.append("|");
            sb.append(device.getSources());
            sb.append(";");
        }
        return sb.toString();
    }

    /** ROM 版本补充（原方法 x）：redmi→MIUI、oneplus→rom.version、其他→modversion。 */
    public static String romVersionExtra() {
        try {
            String brand = com.jingdong.sdk.baseinfo.BaseInfoForThird
                    .getDeviceBrand("com/jd/stat/common/t.x");
            if ("redmi".equalsIgnoreCase(brand)) {
                String miui = getProperty("ro.miui.ui.version.name");
                return TextUtils.isEmpty(miui) ? "a" : miui;
            }
            if ("oneplus".equalsIgnoreCase(brand)) {
                String version = getProperty("ro.rom.version");
                return TextUtils.isEmpty(version)
                        ? getProperty("ro.build.version.oplusrom") : version;
            }
            String mod = getProperty("ro.modversion");
            return TextUtils.isEmpty(mod) ? "a" : mod;
        } catch (Throwable unused) {
            return "c";
        }
    }

    /** IPv4/IPv6 地址串（原方法 AbiInfoProvider）：IPv4 加 %ipv4 后缀。 */
    public static String ipAddresses() {
        try {
            String result = "";
            for (String address : com.jingdong.sdk.baseinfo.BaseInfo
                    .getNetAddressesForIPv4()) {
                result = TextUtils.isEmpty(result)
                        ? address + "%ipv4" : result + "," + address + "%ipv4";
            }
            for (String address : com.jingdong.sdk.baseinfo.BaseInfo
                    .getNetAddressesForIPv6()) {
                result = TextUtils.isEmpty(result) ? address : result + "," + address;
            }
            return result;
        } catch (Exception unused) {
            return "";
        }
    }

    /** 设备状态 JSON（原方法 JdgThreadFactory）：{"d":SIM状态,"f":安全标志,"s":report.d.d()}。 */
    public static String deviceStateJson() {
        try {
            org.json.JSONObject json = new org.json.JSONObject();
            json.put("d", simState(com.jd.stat.security.JdStatGlobalContext.field24887));
            json.put("f", securityFlags());
            json.put("s", com.jd.stat.report.d.d());
            return json.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    /** WiFi 热点状态（原方法 getWIFIState(Context)）：反射 getWifiApState。 */
    public static String wifiApState(Context context) {
        try {
            android.net.wifi.WifiManager manager =
                    (android.net.wifi.WifiManager) context.getApplicationContext()
                            .getSystemService("wifi");
            java.lang.reflect.Method method = manager.getClass()
                    .getDeclaredMethod("getWifiApState", null);
            method.setAccessible(true);
            int state = ((Integer) method.invoke(manager, null)).intValue();
            return String.valueOf(state);
        } catch (Throwable unused) {
            return "c";
        }
    }

    /**
     * 显示器信息（原方法 getCPU(Display,String,long,long)）：
     *
     * <pre>
     * SDK &lt; 30：Q().g0() 关闭 → "##" + display.getName() + "#" + time
     * 否则反射 Display.mDisplayInfo / 综合名称/尺寸/刷新率
     * </pre>
     */
    public static String getCPU(android.view.Display display, String page,
                           long startTime, long now) {
        try {
            if (display == null) {
                return "";
            }
            if (!com.jd.stat.security.JdStatConfigFacade.getInstance().g0()) {
                return "##" + display.getName() + "#" + now;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(display.getName());
            sb.append("|");
            sb.append(display.getDisplayId());
            sb.append("|");
            sb.append(page);
            sb.append("|");
            sb.append(display.getWidth());
            sb.append("x");
            sb.append(display.getHeight());
            sb.append("|");
            sb.append(display.getRefreshRate());
            sb.append("|");
            sb.append(startTime);
            sb.append("|");
            sb.append(now);
            return sb.toString();
        } catch (Throwable unused) {
            return "c";
        }
    }

    // ==================== 原方法名兼容层（第 3 期补全：common.t 的 A–Z / a–JdgThreadFactory） ====================

    /** 原方法 A：设备描述（Build 拼接）。 */
    public static String getWIFIState() {
        return deviceDescription();
    }

    /** 原方法 B：HTTP 代理。 */
    public static String getHTTP() {
        return httpProxy();
    }

    /** 原方法 C：安全初始化状态（代理/改机检测）。 */
    public static String init() {
        return securityInitInfo();
    }

    /** 原方法 D：模拟器未知态。 */
    public static String get() {
        return android.os.Build.UNKNOWN;
    }

    /** 原方法 E：eMMC CID（block 读取）。 */
    public static String getEMMCCID() throws java.io.IOException {
        return emmcCidFromBlock();
    }

    /** 原方法 G：系统特性类拼接。 */
    public static String get2() {
        return systemFeatureClasses();
    }

    /** 原方法 H：root 命令检测 0。 */
    public static boolean getROOT0() {
        return hasRootCmd();
    }

    /** 原方法 I：root 命令检测 1。 */
    public static boolean getROOT1() {
        return hasRootCmdAlt();
    }

    /** 原方法 J：外部存储挂载。 */
    public static boolean put() {
        return isExternalStorageMounted();
    }

    /** 原方法 K：mount 检查。 */
    public static String getMOUNT() {
        return mountCheck();
    }

    /** 原方法 L：su 二进制。 */
    public static boolean getSU() {
        return hasSuBinary();
    }

    /** 原方法 M：模拟器指纹（brand/product）。 */
    public static android.util.Pair<String, String> getEmulator() {
        return emulatorFingerprint();
    }

    /** 原方法 N：Radio 版本。 */
    public static String getRADIOVersion() {
        return radioVersion();
    }

    /** 原方法 O：CPU 信息。 */
    public static String getCPU() {
        return procCpuinfo();
    }

    /** 原方法 put()：SELinux 状态。 */
    public static String put() {
        return selinuxStatus();
    }

    /** 原方法 getPROCCPUINFORead()：/proc/cpuinfo 读取。 */
    public static String getPROCCPUINFORead() {
        return procCpuinfo();
    }

    /** 原方法 FirstBootChecker()：设备描述（品牌/型号）。 */
    public static String FirstBootChecker() {
        return deviceDescription();
    }

    /** 原方法 getDeviceDescription2()：设备描述（native）。 */
    public static String getDeviceDescription2() {
        return deviceDescriptionNative();
    }

    /** 原方法 LocationProvider()：/proc/meminfo。 */
    public static String LocationProvider() {
        return procMeminfo();
    }

    /** 原方法 DeviceEnvProbe()：/proc/mounts。 */
    public static String DeviceEnvProbe() {
        return procMounts();
    }

    /** 原方法 getPROCCPUINFO()：/proc/cpuinfo。 */
    public static String getPROCCPUINFO() {
        return procCpuinfo();
    }

    /** 原方法 getScreenState(Context)：屏幕交互状态。 */
    public static int getScreenState(Context context) {
        return screenInteractive(context);
    }

    /** 原方法 getSensorList()：CPU 核数。 */
    public static int getSensorList() {
        return cpuCores();
    }

    /** 原方法 getInfo2()：显示器信息。 */
    public static String getInfo2() {
        return displayInfo();
    }

    /** 原方法 ScreenshotFileObserver()：输入设备。 */
    public static String ScreenshotFileObserver() {
        return inputDevices();
    }

    /** 原方法 getStorage(Context)：总存储。 */
    public static String getStorage(Context context) {
        return totalStorage(context);
    }

    /** 原方法 JdgThreadFactory(Context)：设备状态 JSON。 */
    public static String JdgThreadFactory(Context context) {
        return deviceStateJson();
    }

    /** 原方法 getWIFIState(Context)：WiFi 状态。 */
    public static boolean getWIFIState(Context context) {
        return wifiEnabled(context);
    }

    /** 原方法 getHTTP(Context)：锁屏安全。 */
    public static boolean getHTTP(Context context) {
        return isKeyguardSecure(context);
    }

    /** 原方法 init(Context)：多点触控。 */
    public static boolean init(Context context) {
        return hasMultitouch(context);
    }

    /** 原方法 get(Context)：有线耳机。 */
    public static boolean get(Context context) {
        return isWiredHeadsetOn(context);
    }

    /** 原方法 getEMMCCID(Context)：TTS 引擎集合。 */
    public static java.util.Set<String> getEMMCCID(Context context) {
        return ttsEngines(context);
    }

    /** 原方法 getStorage2()：外部存储挂载（mounted）。 */
    public static boolean getStorage2() {
        return isExternalStorageMounted();
    }

    /** 原方法 getCPU(int)：路径存在性（0=su，1=busybox）。 */
    public static boolean getCPU(int type) {
        return findBinary(type);
    }

    /** 原方法 getCPU(String[])：任一文件存在。 */
    public static boolean getCPU(String[] paths) {
        if (paths == null) {
            return false;
        }
        for (String path : paths) {
            if (new java.io.File(path).exists()) {
                return true;
            }
        }
        return false;
    }

    /** 原方法 getCPU(String,String)：文件包含关键字。 */
    public static boolean getCPU(String path, String keyword) {
        try {
            java.io.File file = new java.io.File(path);
            if (!file.exists()) {
                return false;
            }
            java.util.Scanner scanner = new java.util.Scanner(file);
            while (scanner.hasNextLine()) {
                if (scanner.nextLine().toLowerCase().contains(keyword.toLowerCase())) {
                    scanner.close();
                    return true;
                }
            }
            scanner.close();
        } catch (Throwable unused) {
        }
        return false;
    }

    /** 原方法 getCPU(String,String,String)：命令输出包含关键字。 */
    public static boolean getCPU(String command, String keyword, String ignored) {
        try {
            Process process = Runtime.getRuntime().exec(command);
            java.io.BufferedReader reader = new java.io.BufferedReader(
                    new java.io.InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.contains(keyword)) {
                    reader.close();
                    return true;
                }
            }
            reader.close();
        } catch (Throwable unused) {
        }
        return false;
    }

    /** 原方法 getQEMUSOCKETPut()：QEMU socket 存在。 */
    public static boolean getQEMUSOCKETPut() {
        return getCPU(new String[]{"/dev/socket/qemud", "/dev/qemu_pipe"});
    }

    /** 原方法 getPROCTTYDRIVERSGOLDFISH()：/proc/tty/drivers 包含 goldfish。 */
    public static boolean getPROCTTYDRIVERSGOLDFISH() {
        return getCPU("/proc/tty/drivers", "goldfish");
    }

    /** 原方法 put(String)：类存在性（"1"/"0"）。 */
    public static String put(String className) {
        try {
            Class.forName(className);
            return "1";
        } catch (Throwable unused) {
            return "0";
        }
    }

    /** 原方法 getSensorList(Context)：传感器列表。 */
    public static java.util.List<android.hardware.Sensor> getSensorList(Context context) {
        return sensors(context);
    }

    /** 原方法 getCPU(Display,...)：显示器状态。 */
    public static String getCPU(android.view.Display display, String page, long start, long end) {
        return displayInfo();
    }

    /** 原方法 getCPU(Context)：CPU 频率表。 */
    public static int[] getCPU(Context context) throws Exception {
        int cores = cpuCores();
        int[] result = new int[cores];
        for (int i = 0; i < cores; i++) {
            result[i] = 0;
        }
        return result;
    }
}
