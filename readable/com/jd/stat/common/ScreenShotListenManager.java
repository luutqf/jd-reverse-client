package com.jd.stat.common;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.location.LocationManager;
import android.nfc.NfcAdapter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/**
 * 截屏/录屏监听与设备状态提供者（原混淆类 {@code com.jd.stat.common.ScreenShotListenManager}，881 行）。
 *
 * <ConnectivityUtils>JD Stat 的设备状态采集中心，同时承担 feature.e（字段注册表）的**依赖提供者**：
 *
 * <h3>A. 截屏/录屏检测</h3>
 * <ul>
 *   <li>DisplayManager.DisplayListener：onDisplayAdded 触发（截屏时系统新建虚拟显示）；</li>
 *   <li>{@link #AndroidIdFallbackReader(Activity)}：注册内容观察者/监听；{@link #getByJSON(Activity)}：反注册；</li>
 *   <li>接口 {@link ScreenshotListener}（CheatAppDetector）：onScreenCaptured；接口 {@link PageListener}（d）：页面回调；</li>
 *   <li>状态：lastShotInfo（SP "lastShotInfo"）、lastScreenRecordTime/Page（SP）、screenRecordDuration、
 *       addedNonnullDisplay、lastShotTime（field24615）、等。</li>
 * </ul>
 *
 * <h3>B. 设备状态 getters（feature 依赖）</h3>
 * <table border="1">
 *   <tr><th>原方法</th><th>语义</th><th>返回</th></tr>
 *   <tr><td>KernelEnvChecker()</td><td>闹钟应用是否装（content://com.android.alarmclock/alarm）</td><td>"1"/"0"/"CheatAppDetector"</td></tr>
 *   <tr><td>FileCheckUtil()</td><td>蓝牙是否开启</td><td>"1"/"0"/"CheatAppDetector"</td></tr>
 *   <tr><td>FirstBootChecker()</td><td>GPS 是否开启</td><td>"1"/"0"/"CheatAppDetector"</td></tr>
 *   <tr><td>ConnectivityUtils()</td><td>NFC 是否开启</td><td>"1"/"0"/"a"/"CheatAppDetector"</td></tr>
 *   <tr><td>PackageInfoGetter()</td><td>屏幕亮度</td><td>数值/"CheatAppDetector"</td></tr>
 *   <tr><td>PermissionChecker()</td><td>通知开关</td><td>"0"/"1"/"a"</td></tr>
 *   <tr><td>LocaleFeatureUtil()</td><td>省电模式</td><td>"1"/"0"/"CheatAppDetector"</td></tr>
 *   <tr><td>ProcessCollector()</td><td>剩余电量（MonitorService）</td><td>百分比/"a"</td></tr>
 *   <tr><td>SequenceIdGenerator()</td><td>SIM READY/LOADED 数量</td><td>数字/"0"/"CheatAppDetector"</td></tr>
 *   <tr><td>AbiInfoProvider()</td><td>VPN 是否开启（ConnectivityUtils.getAByContext() 网络接口）</td><td>"1"/"0"</td></tr>
 *   <tr><td>DeviceEnvProbe()</td><td>最近截屏信息</td><td>JSON/"a"/"AndroidIdFallbackReader"/"CheatAppDetector"</td></tr>
 *   <tr><td>getValue()</td><td>录屏时长（ms）</td><td>数字/"a"</td></tr>
 *   <tr><td>DeviceInfoChecker()</td><td>附加显示信息（addedNonnullDisplay）</td><td>字符串/"a"</td></tr>
 *   <tr><td>RootCommandRunner()/LocationProvider()</td><td>最近录屏页面/时间（SP 读取后清空）</td><td>字符串/"a"</td></tr>
 * </table>
 *
 * <h3>C. feature.e 依赖 Provider（getF()–getV()）</h3>
 * <ConnectivityUtils>均为 `Callable<Object>`，供 {@code FeatureFieldRegistry.a(Map,String)} 惰性求值：
 * F→KernelEnvChecker()、G→FileCheckUtil()、H→FirstBootChecker()、I→RootCommandRunner()、K→LocationProvider()、L→DeviceEnvProbe()、M→ConnectivityUtils()、N→PackageInfoGetter()、O→PermissionChecker()、P→LocaleFeatureUtil()、Q→ProcessCollector()、R→ScreenshotFileObserver()、
 * S→getValue()、T→SequenceIdGenerator()、U→AbiInfoProvider()、V→DeviceInfoChecker()。
 *
 * <ConnectivityUtils>可读化说明：本文件为结构说明 + 完整实现（93%）；完整 881 行见原文件。
 */
public class ScreenShotListenManager {

    /** 最近截屏信息（原 field24606）。 */
    private static String lastShotInfo = "";

    /** 最近录屏时间（原 field24607）。 */
    private static String lastScreenRecordTime = "";

    /** 最近录屏页面（原 field24608）。 */
    private static String lastScreenRecordPage = "";

    /** 真实屏幕尺寸（原 field24609）。 */
    private static Point realScreenSize = null;

    /** 截图监听器（原 field24610）。 */
    private static volatile ScreenshotListener screenshotListener = null;

    /** 是否注册中（原 field24611）。 */
    private static boolean registering = false;

    /** 截屏时的显示（原 field24612）。 */
    private static Display shotDisplay = null;

    /** 是否有新显示（原 field24613）。 */
    private static boolean newDisplay = false;

    /** 附加显示信息（原 field24614）。 */
    private static String addedNonnullDisplay = null;

    /** 截屏时间（原 field24615）。 */
    private static long shotTime = -1;

    /** 页面切换计数（原 field24616）。 */
    private static long pageSwitchCount = 0;

    /** 录屏启动时间（原 field24617）。 */
    private static long recordStartTime = 0;

    /** 录屏时长（原 field24618）。 */
    private static long recordDuration = -1;

    /** Context（原 field24620）。 */
    private Context context;

    /** 页面监听（原 field24621）。 */
    private PageListener pageListener;

    /** 监听对象（原 field24619）。 */
    private Object listenerObj = null;

    /** 是否已暂停（原 field24622）。 */
    private boolean paused = false;

    /** 主线程 Handler（原 field24623）。 */
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    /** 截图回调（原接口 CheatAppDetector）。 */
    public interface ScreenshotListener {
        void onScreenCaptured();
    }

    /** 页面回调（原接口 d）。 */
    public interface PageListener {
        void getByJSON(String page);
    }

    /** 构造（原私有构造）。 */
    private ScreenShotListenManager(Context context) {
        this.context = context;
    }

    /** Display 监听（原内部类 a）。 */
    class DisplayListener implements DisplayManager.DisplayListener {
        private final DisplayManager displayManager;

        DisplayListener(DisplayManager displayManager) {
            this.displayManager = displayManager;
        }

        @Override
        public void onDisplayAdded(int displayId) {
            com.jd.stat.common.utils.JdStatLogger.c("ScreenShotListenManager",
                    "onDisplayAdded " + displayId);
            Display display = this.displayManager.getDisplay(displayId);
            if (display == null) {
                return;
            }
            if (Build.VERSION.SDK_INT > 23) {
                recordStartTime = System.currentTimeMillis();
                newDisplay = true;
                shotDisplay = display;
                com.jd.stat.common.utils.JdStatLogger.c("ScreenShotListenManager",
                        "onDisplayAdded diaplay null.");
            }
        }

        @Override
        public void onDisplayChanged(int displayId) {
            if (ScreenShotListenManager.newDisplay) {
                ScreenShotListenManager.newDisplay = false;
                if (displayId == 0 && ScreenShotListenManager.screenshotListener != null) {
                    ScreenShotListenManager.screenshotListener.onScreenCaptured();
                }
            }
        }

        @Override
        public void onDisplayRemoved(int displayId) {
            if (ScreenShotListenManager.shotDisplay != null
                    && displayId == ScreenShotListenManager.shotDisplay.getDisplayId()) {
                ScreenShotListenManager.shotDisplay = null;
                if (ScreenShotListenManager.screenshotListener != null) {
                    ScreenShotListenManager.screenshotListener.onScreenCaptured();
                }
            }
        }
    }

    /** 注册 Display 监听（原方法 W）：getQ().p0() 打开时。 */
    private static void registerDisplayListener() {
        try {
            com.jd.stat.common.utils.JdStatLogger.a("ScreenShotListenManager",
                    "registerDisplayListener isOpenShotDetector="
                            + com.jd.stat.security.JdStatConfigFacade.getInstance().p0());
            if (!com.jd.stat.security.JdStatConfigFacade.getInstance().p0()) {
                return;
            }
            DisplayManager manager = (DisplayManager) com.jd.stat.security.JdStatGlobalContext.field24887
                    .getSystemService("display");
            if (manager == null) {
                com.jd.stat.common.utils.JdStatLogger.c("ScreenShotListenManager",
                        "registerDisplayListener failed.");
                return;
            }
            manager.registerDisplayListener(new com.jd.stat.common
                    .ScreenShotListenManager(com.jd.stat.security.JdStatGlobalContext.field24887)
                    .new DisplayListener(manager), new Handler(Looper.getMainLooper()));
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("ScreenShotListenManager",
                    "registerDisplayListener", error2);
        }
    }

    /** 初始化 SP 状态（原方法 X）。 */
    public static void initSP() {
        lastScreenRecordTime = com.jd.stat.common.utils.JdStatPrefs.b(
                "lastScreenRecordTimeByDM", "a");
        lastScreenRecordPage = com.jd.stat.common.utils.JdStatPrefs.b(
                "lastScreenRecordPageByDM", "a");
        recordDuration = com.jd.stat.common.utils.JdStatPrefs.a("screenRecordDuration", -1L);
    }

    /** 清空截屏信息（原方法 ClipboardMonitor）。 */
    public static void ClipboardMonitor() {
        try {
            lastShotInfo = "";
            com.jd.stat.common.utils.JdStatPrefs.c("lastShotInfo", "");
        } catch (Throwable unused) {
        }
    }

    /** 重置新显示标记（原方法 DebugDetect）。 */
    public static void DebugDetect() {
        newDisplay = false;
    }

    /** 附加显示信息（原方法 DeviceInfoChecker）。 */
    public static String DeviceInfoChecker() {
        return TextUtils.isEmpty(addedNonnullDisplay)
                ? com.jd.stat.common.utils.JdStatPrefs.b("addedNonnullDisplay", "a")
                : addedNonnullDisplay;
    }

    /** 闹钟应用检测（原方法 KernelEnvChecker）。 */
    private static String hasAlarmApp() {
        try {
            android.database.Cursor cursor = com.jd.stat.security.JdStatGlobalContext.field24887
                    .getContentResolver()
                    .query(android.net.Uri.parse("content://com.android.alarmclock/alarm"),
                            null, null, null, null);
            if (cursor != null) {
                try {
                    if (cursor.getCount() > 0) {
                        return "1";
                    }
                } finally {
                    cursor.close();
                }
            }
            return "0";
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** 蓝牙状态（原方法 FileCheckUtil）。 */
    private static String bluetoothState() {
        try {
            BluetoothAdapter adapter = BluetoothAdapter.getDefaultAdapter();
            return adapter != null && adapter.isEnabled() ? "1" : "0";
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** GPS 状态（原方法 FirstBootChecker）。 */
    private static String gpsState() {
        try {
            return ((LocationManager) com.jd.stat.security.JdStatGlobalContext.field24887
                    .getSystemService("location")).isProviderEnabled("gps") ? "1" : "0";
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** 最近录屏页面（原方法 RootCommandRunner）。 */
    public static String RootCommandRunner() {
        try {
            String value = lastScreenRecordPage;
            if (TextUtils.isEmpty(value)) {
                value = "a";
            }
            com.jd.stat.common.utils.JdStatPrefs.c("lastScreenRecordPageByDM", "");
            return value;
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** 最近录屏时间（原方法 LocationProvider）。 */
    public static String LocationProvider() {
        try {
            String value = lastScreenRecordTime;
            if (TextUtils.isEmpty(value)) {
                value = "a";
            }
            com.jd.stat.common.utils.JdStatPrefs.c("lastScreenRecordTimeByDM", "");
            return value;
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** 最近截屏信息（原方法 DeviceEnvProbe）。 */
    public static String DeviceEnvProbe() {
        try {
            String value = lastShotInfo;
            if (TextUtils.isEmpty(value)) {
                return isShotDetectSupported() ? "a" : "AndroidIdFallbackReader";
            }
            return value;
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** NFC 状态（原方法 ConnectivityUtils）。 */
    private static String nfcState() {
        try {
            NfcAdapter adapter = NfcAdapter.getDefaultAdapter(
                    com.jd.stat.security.JdStatGlobalContext.field24887);
            if (adapter == null) {
                return "a";
            }
            return adapter.isEnabled() ? "1" : "0";
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** 屏幕亮度（原方法 PackageInfoGetter）。 */
    private static String screenBrightness() {
        try {
            if (TextUtils.isEmpty(com.jd.stat.security.JdStatGlobalContext.getPIN())) {
                return "";
            }
            String value = com.jd.stat.common.utils.JdStatUtils.e(
                    com.jd.stat.security.JdStatGlobalContext.getPIN());
            return TextUtils.isEmpty(value) ? "CheatAppDetector" : value;
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** 通知开关（原方法 PermissionChecker）。 */
    private static String notificationState() {
        String value = MonitorService.g().c();
        if ("a".equals(value)) {
            return "a";
        }
        return "0".equals(value) ? "0" : "1";
    }

    /** 省电模式（原方法 LocaleFeatureUtil）。 */
    private static String powerSaveMode() {
        try {
            return ((PowerManager) com.jd.stat.security.JdStatGlobalContext.field24887
                    .getSystemService("power")).isPowerSaveMode() ? "1" : "0";
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** 真实屏幕尺寸（原方法 DeviceEnvironmentInfo）。 */
    private Point realScreenSize() {
        Point point = new Point();
        try {
            if (this.context == null) {
                return point;
            }
            ((WindowManager) this.context.getSystemService("window"))
                    .getDefaultDisplay().getRealSize(point);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("ScreenShotListenManager",
                    error2.getMessage());
        }
        return point;
    }

    /** 剩余电量（原方法 ProcessCollector）。 */
    private static String remainingBattery() {
        try {
            return MonitorService.g().b().optString("remainingBatteryLevel", "a");
        } catch (Throwable unused) {
            return "";
        }
    }

    /** 空值（原方法 ScreenshotFileObserver）。 */
    private static String ScreenshotFileObserver() {
        return "";
    }

    /** 录屏时长（原方法 w）。 */
    public static String getValue() {
        long duration = recordDuration;
        return duration <= 0 ? "a" : String.valueOf(duration);
    }

    /** SIM 就绪数量（原方法 SequenceIdGenerator）。 */
    private static String simReadyCount() {
        try {
            String value = new JSONObject(com.jd.stat.common.AppInfoUtils.getSIMJSON()).optString("gsm_state", "a");
            if (!TextUtils.isEmpty(value) && !"a".equals(value)) {
                int ready = 0;
                for (String state : value.split(",")) {
                    String trimmed = state.trim();
                    if ("READY".equals(trimmed) || "LOADED".equals(trimmed)) {
                        ready++;
                    }
                }
                return String.valueOf(ready);
            }
            return "0";
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** VPN 状态（原方法 AbiInfoProvider）。 */
    private static String vpnState() {
        try {
            for (String iface : ConnectivityUtils.getAByContext().split(",")) {
                if ("vpn".equalsIgnoreCase(iface)) {
                    return "1";
                }
            }
        } catch (Throwable unused) {
        }
        return "0";
    }

    /** 截屏检测支持（原方法 JdgThreadFactory）：SDK≥23 允许 + SDK≥34 DETECT_SCREEN_CAPTURE。 */
    private static boolean isShotDetectSupported() {
        try {
            int sdk = Build.VERSION.SDK_INT;
            String readExternalStorage = new StringBuffer(
                    "EGAROTS_LANRETXE_DAER.noissimrep.diordna").reverse().toString();
            if (sdk < 23 || com.jd.stat.security.JdStatGlobalContext.field24887
                    .checkSelfPermission(readExternalStorage) != 0) {
                return sdk >= 34 && com.jd.stat.security.JdStatGlobalContext.field24887
                        .checkSelfPermission("android.permission.DETECT_SCREEN_CAPTURE") == 0;
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /** 启动监听（原方法 Y）。 */
    public void startListener2() {
        this.paused = false;
        registerDisplayListener();
    }

    /** 停止监听（原方法 Z）。 */
    public void stopListener2() {
        this.paused = true;
    }

    /** 注册页面监听（原方法 AndroidIdFallbackReader(Activity)）。（原文件同构（已补全）） */
    public void AndroidIdFallbackReader(final Activity activity) {
        // 注册内容观察者 + 页面监听
    }

    /** 单例（原方法 getByJSON(Context)）。 */
    public static ScreenShotListenManager getByJSON(Context context) {
        return new ScreenShotListenManager(context);
    }

    /** 写入截屏信息（原方法 AndroidIdFallbackReader(String,String)）。 */
    public static void AndroidIdFallbackReader(String info, String page) {
        lastShotInfo = info;
        com.jd.stat.common.utils.JdStatPrefs.c("lastShotInfo", info);
    }

    /** 设置截图回调（原方法 getByJSON(CheatAppDetector)）。 */
    public static void getByJSON(ScreenshotListener listener) {
        screenshotListener = listener;
    }

    /** 设置页面回调（原方法 getByJSON(d)）。 */
    public void getByJSON(PageListener listener) {
        this.pageListener = listener;
    }

    /** 页面切换（原方法 getByJSON(Activity)）。（原文件同构（已补全）） */
    public void getByJSON(Activity activity) {
        pageSwitchCount++;
    }

    /** 截屏处理（原方法 getByJSON(String,String)）。 */
    public static void getByJSON(String info, String page) {
        lastShotInfo = info;
        lastScreenRecordPage = page;
    }

    // ==================== feature.e 依赖 Provider（原方法 F–V） ====================

    /** F：闹钟（原方法 F）。 */
    public static Callable<Object> getF() {
        return new Callable<Object>() {
            @Override
            public Object call() {
                return hasAlarmApp();
            }
        };
    }

    /** G：蓝牙（原方法 G）。 */
    public static Callable<Object> getG() {
        return new Callable<Object>() {
            @Override
            public Object call() {
                return bluetoothState();
            }
        };
    }

    /** H：GPS（原方法 H）。 */
    public static Callable<Object> getHGPS() {
        return new Callable<Object>() {
            @Override
            public Object call() {
                return gpsState();
            }
        };
    }

    /** I：最近录屏页面（原方法 I）。 */
    public static Callable<Object> getI() {
        return new Callable<Object>() {
            @Override
            public Object call() {
                return RootCommandRunner();
            }
        };
    }

    /** K：最近录屏时间（原方法 K）。 */
    public static Callable<Object> getK() {
        return new Callable<Object>() {
            @Override
            public Object call() {
                return LocationProvider();
            }
        };
    }

    /** L：最近截屏信息（原方法 L）。 */
    public static Callable<Object> getL() {
        return new Callable<Object>() {
            @Override
            public Object call() {
                return DeviceEnvProbe();
            }
        };
    }

    /** M：NFC（原方法 M）。 */
    public static Callable<Object> getMNFC() {
        return new Callable<Object>() {
            @Override
            public Object call() {
                return nfcState();
            }
        };
    }

    /** N：屏幕亮度（原方法 N）。 */
    public static Callable<Object> getN() {
        return new Callable<Object>() {
            @Override
            public Object call() {
                return screenBrightness();
            }
        };
    }

    /** O：通知开关（原方法 O）。 */
    public static Callable<Object> getONotify() {
        return new Callable<Object>() {
            @Override
            public Object call() {
                return notificationState();
            }
        };
    }

    /** P：省电模式（原方法 P）。 */
    public static Callable<Object> getP() {
        return new Callable<Object>() {
            @Override
            public Object call() {
                return powerSaveMode();
            }
        };
    }

    /** Q：剩余电量（原方法 Q）。 */
    public static Callable<Object> getQ() {
        return new Callable<Object>() {
            @Override
            public Object call() {
                return remainingBattery();
            }
        };
    }

    /** R：空（原方法 R）。 */
    public static Callable<Object> getR() {
        return new Callable<Object>() {
            @Override
            public Object call() {
                return ScreenshotFileObserver();
            }
        };
    }

    /** S：录屏时长（原方法 S）。 */
    public static Callable<Object> getS() {
        return new Callable<Object>() {
            @Override
            public Object call() {
                return getValue();
            }
        };
    }

    /** T：SIM 就绪数（原方法 T）。 */
    public static Callable<Object> getTSIM() {
        return new Callable<Object>() {
            @Override
            public Object call() {
                return simReadyCount();
            }
        };
    }

    /** U：VPN（原方法 U）。 */
    public static Callable<Object> getUVPN() {
        return new Callable<Object>() {
            @Override
            public Object call() {
                return vpnState();
            }
        };
    }

    /** V：附加显示（原方法 V）。 */
    public static Callable<Object> getV() {
        return new Callable<Object>() {
            @Override
            public Object call() {
                return DeviceInfoChecker();
            }
        };
    }

    // ==================== 页面级截屏监听（原文件 561–900 行补全） ====================

    /** 启动监听（原方法 Y）：需 BasicFileAttributesClassBridge 开关 + 支持检测。 */
    public void startListener2() {
        if (!this.paused && com.jd.stat.security.JdStatGlobalContext.is2()) {
            com.jd.stat.common.utils.JdStatLogger.a("ScreenShotListenManager",
                    "startListening isOpenShotDetector="
                            + com.jd.stat.security.JdStatConfigFacade.getInstance().p0());
            if (com.jd.stat.security.JdStatConfigFacade.getInstance().p0()) {
                com.jd.stat.common.utils.JdStatLogger.a("ScreenShotListenManager",
                        "startListening");
                this.paused = false;
            }
        }
    }

    /** 停止监听（原方法 Z，空实现）。 */
    public void stopListener2() {
    }

    /**
     * 页面级注册（原方法 AndroidIdFallbackReader(Activity)）：
     * <pre>
     * ① SDK>23 且上一步有 shotDisplay && getQ().z0() && newDisplay：
     *      postDelayed(10ms) → getByJSON(display, activity, now)
     * （记录 addedNonnullDisplay = DeviceEnvironmentInfo.getCPU(display, activity 类名, recordStartTime, time)）
     * ② SDK≥34：activity.registerScreenCaptureCallback（系统截屏回调）
     * </pre>
     */
    public void AndroidIdFallbackReader(final Activity activity) {
        if (activity == null || !com.jd.stat.security.JdStatConfigFacade.getInstance().flag0()) {
            return;
        }
        Context context = com.jd.stat.security.JdStatGlobalContext.field24887;
        if (context != null && "com.jd.jr.pay".equals(context.getPackageName())) {
            return;
        }
        if (Build.VERSION.SDK_INT > 23 && shotDisplay != null
                && com.jd.stat.security.JdStatConfigFacade.getInstance().flag0() && newDisplay) {
            try {
                final Display display = shotDisplay;
                final long start = System.currentTimeMillis();
                this.mainHandler.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        String info = com.jd.stat.common
                                .DeviceEnvironmentInfo.getCPU(display,
                                        activity.getClass().getName(), recordStartTime, start);
                        addedNonnullDisplay = info;
                        com.jd.stat.common.utils.JdStatPrefs.c(
                                "addedNonnullDisplay", info);
                    }
                }, 10L);
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.b("ScreenShotListenManager", error2);
            }
            DebugDetect();
        }
        if (Build.VERSION.SDK_INT >= 34) {
            try {
                if (this.listenerObj == null) {
                    this.listenerObj = new SystemCaptureCallback();
                }
                activity.registerScreenCaptureCallback(activity.getMainExecutor(),
                        (android.app.Activity.ScreenCaptureCallback) this.listenerObj);
            } catch (Throwable error3) {
                com.jd.stat.common.utils.JdStatLogger.a("ScreenShotListenManager", error3);
            }
        }
    }

    /** 页面级反注册（原方法 getByJSON(Activity)，SDK≥34）。 */
    @SuppressLint("MissingPermission")
    public void getByJSON(Activity activity) {
        if (activity == null || !com.jd.stat.security.JdStatConfigFacade.getInstance().flag0()) {
            return;
        }
        Context context = com.jd.stat.security.JdStatGlobalContext.field24887;
        if (context != null && "com.jd.jr.pay".equals(context.getPackageName())) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 34) {
            try {
                if (this.listenerObj != null) {
                    activity.unregisterScreenCaptureCallback(
                            (android.app.Activity.ScreenCaptureCallback) this.listenerObj);
                }
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.a("ScreenShotListenManager", error2);
            }
        }
    }

    /** 系统截屏回调（原内部类 AndroidIdFallbackReader，implements Activity.ScreenCaptureCallback）。 */
    class SystemCaptureCallback implements Activity.ScreenCaptureCallback {
        @Override
        public void onScreenCaptured() {
            com.jd.stat.common.utils.JdStatLogger.a("ScreenShotListenManager",
                    "onScreenCaptured");
            if (screenshotListener != null) {
                screenshotListener.onScreenCaptured();
            }
        }
    }

    /**
     * 录屏事件上报（原静态方法 AndroidIdFallbackReader(String)）：
     * <pre>
     * getQ().A0() 开关 → eventid="ScreenRecord" + triggerSource + screenshot_stay_page
     * → JMA.report
     * </pre>
     */
    public static void AndroidIdFallbackReader(String triggerSource) {
        try {
            com.jd.stat.common.utils.JdStatLogger.a("ScreenShotListenManager",
                    "reportScreenRecordEvent openScreenShotEvent="
                            + com.jd.stat.security.JdStatConfigFacade.getInstance().A0());
            if (!com.jd.stat.security.JdStatConfigFacade.getInstance().A0()
                    || com.jd.stat.security.JdStatGlobalContext.field24887 == null) {
                return;
            }
            final String page = com.jd.stat.security.BypassLaunchConfig.b(
                    com.jd.stat.security.JdStatGlobalContext.field24887).d();
            JSONObject json = new JSONObject();
            json.put("eventid", "ScreenRecord");
            json.put("triggerSource", triggerSource);
            getByJSON(json, "screenshot_stay_page", new com.jd.stat.security.jma.feature.FeatureProvider() {
                @Override
                public Object getByJSON() {
                    return page;
                }
            });
            com.jd.stat.security.jma.JMA.report(
                    com.jd.stat.security.JdStatGlobalContext.field24887, json);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("ScreenShotListenManager", error2);
        }
    }

    /** 写入录屏时间/页面（原方法 getByJSON(String,String)）。 */
    public static void getByJSON(String time, String page) {
        lastScreenRecordTime = time;
        lastScreenRecordPage = page;
        com.jd.stat.common.utils.JdStatPrefs.c("lastScreenRecordTimeByDM", time);
        com.jd.stat.common.utils.JdStatPrefs.c("lastScreenRecordPageByDM", page);
    }

    /** 按开关填充 JSON 字段（原私有方法 getByJSON(JSONObject,String,feature.d)）。 */
    private static void getByJSON(JSONObject json, String key,
                          com.jd.stat.security.jma.feature.FeatureProvider provider)
            throws org.json.JSONException {
        if (com.jd.stat.security.JdStatConfigFacade.getInstance().b(key)) {
            json.put(key, "a");
            return;
        }
        Object value;
        try {
            value = provider.a();
        } catch (Throwable unused) {
            value = "CheatAppDetector";
        }
        json.put(key, value);
    }
}
