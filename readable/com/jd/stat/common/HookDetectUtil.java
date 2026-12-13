package com.jd.stat.common;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;

/**
 * Hook/Frida 检测工具（原混淆类 {@code com.jd.stat.common.DeviceEnvProbe}，288 行）。
 *
 * <ConnectivityUtils>JD Stat 注入检测核心，由聚合器 {@link HookCheckAggregator}（原内部类 AndroidIdFallbackReader）统一求值：
 *
 * <h3>位串输出</h3>
 * <pre>
 * AppInfoUtils() = start(hookScan) + CheatAppDetector() + ActivityLifecycleCallbacksDelegate() + DeviceInfoChecker() + BatteryVoltageReader() + DebugDetect()   // 6 位
 * ClipboardMonitor() = start(houdiniScan) + start(nativeBridge) + start(fridaScan) + AndroidIdFallbackReader(envVersion)   // 4 位
 * </pre>
 *
 * <h3>检测项</h3>
 * <table border="1">
 *   <tr><th>方法</th><th>语义</th><th>实现</th></tr>
 *   <tr><td>ActivityLifecycleCallbacksDelegate()</td><td>Frida native 状态</td><td>EncryptUtil.checkFridaStatus()</td></tr>
 *   <tr><td>CheatAppDetector()</td><td>Frida 默认端口</td><td>connect 127.0.0.1:27042 → 成功=1</td></tr>
 *   <tr><td>start()</td><td>native bridge</td><td>ro.dalvik.vm.native.bridge 含 libhoudini.so/libnb.so</td></tr>
 *   <tr><td>AndroidIdFallbackReader()</td><td>env 版本地址</td><td>NativeInfo.getEnvVersionAddress() == ef00005f/d4000141</td></tr>
 *   <tr><td>BatteryVoltageReader()</td><td>got hook</td><td>ClipboardMonitor.x() && Q().j() && NativeInfo.checkGotHook()</td></tr>
 *   <tr><td>DebugDetect()</td><td>inline 函数 hook</td><td>NativeInfo.checkInlineFuncHook()</td></tr>
 *   <tr><td>DeviceInfoChecker()</td><td>inline hook</td><td>Q().E0() && SDK!=29 && NativeInfo.checkInlinehook()</td></tr>
 *   <tr><td>start(InterfaceC0391a)</td><td>进程扫描结果</td><td>process.a 扫描回调（frida/houdini）</td></tr>
 * </table>
 *
 * <ConnectivityUtils>进程扫描子类：
 * <ul>
 *   <li>{@link FridaProcessCheck}（原内部类 AppInfoUtils，extends BatteryVoltageReader）：cmdline 含 "frida"；</li>
 *   <li>{@link HoudiniProcessCheck}（原内部类 ActivityLifecycleCallbacksDelegate，extends ClipboardMonitor）：.so 含 "houdini"；</li>
 *   <li>{@link PackageProcessCheck}（原内部类 DebugDetect）：按包名匹配进程。</li>
 * </ul>
 *
 * <ConnectivityUtils>可读化说明：原内部类 AndroidIdFallbackReader/CheatAppDetector/AppInfoUtils/ActivityLifecycleCallbacksDelegate/BatteryVoltageReader/ClipboardMonitor/DebugDetect、方法 a/AndroidIdFallbackReader/CheatAppDetector/ActivityLifecycleCallbacksDelegate/BatteryVoltageReader/ClipboardMonitor/DebugDetect/ClipboardMonitor/DeviceInfoChecker 已语义化。
 */
public class HookDetectUtil {

    /** Hook 检测聚合器（原内部类 AndroidIdFallbackReader）。 */
    public static class HookCheckAggregator {

        /** houdini 扫描（原 field24517）。 */
        private final HoudiniProcessCheck houdiniCheck;

        /** frida 扫描（原 field24518）。 */
        private final FridaProcessCheck fridaCheck;

        /** 包名进程扫描（原 field24519）。 */
        private final PackageProcessCheck packageCheck;

        public HookCheckAggregator(Context context) {
            this.houdiniCheck = new HoudiniProcessCheck();
            this.fridaCheck = new FridaProcessCheck();
            this.packageCheck = new PackageProcessCheck(context.getPackageName());
        }

        /** Frida native 状态（原私有方法 ActivityLifecycleCallbacksDelegate）。 */
        private String fridaNativeStatus() {
            try {
                if (com.jd.stat.security.JdStatConfigFacade.getInstance().i()) {
                    return EncryptUtil.checkFridaStatus() ? "1" : "0";
                }
                return "a";
            } catch (Throwable unused) {
                return "CheatAppDetector";
            }
        }

        /** 主检测位串（原方法 AppInfoUtils）。 */
        public String AppInfoUtils() {
            return scan(this.fridaCheck) + fridaPort() + fridaNativeStatus()
                    + inlineHook() + gotHook() + inlineFuncHook();
        }

        /** got hook（原方法 BatteryVoltageReader）。 */
        public String BatteryVoltageReader() {
            return (com.jd.stat.security.JdStatGlobalContext.isClose() && com.jd.stat.security.JdStatConfigFacade.getInstance().j()
                    && NativeInfo.checkGotHook()) ? "1" : "0";
        }

        /** 完整位串（原方法 ClipboardMonitor）。 */
        public String ClipboardMonitor() {
            return scan(this.houdiniCheck) + nativeBridge() + scan(this.packageCheck)
                    + envVersionAddress();
        }

        /** inline 函数 hook（原方法 DebugDetect）。 */
        public String DebugDetect() {
            return (com.jd.stat.security.JdStatGlobalContext.isClose() && com.jd.stat.security.JdStatConfigFacade.getInstance().k()
                    && NativeInfo.checkInlineFuncHook()) ? "1" : "0";
        }

        /** inline hook（原方法 DeviceInfoChecker）。 */
        public String DeviceInfoChecker() {
            return (com.jd.stat.security.JdStatConfigFacade.getInstance().E0() && Build.VERSION.SDK_INT != 29
                    && NativeInfo.checkInlinehook()) ? "1" : "0";
        }

        /** native bridge（原私有方法 a）。 */
        private String nativeBridge() {
            try {
                String prop = NativeInfo.getProp("ro.dalvik.vm.native.bridge");
                if (TextUtils.isEmpty(prop)) {
                    return "CheatAppDetector";
                }
                if (!prop.contains("libhoudini.so") && !prop.contains("libnb.so")) {
                    return "0";
                }
                return "1";
            } catch (Throwable unused) {
                return "CheatAppDetector";
            }
        }

        /** env 版本地址（原私有方法 AndroidIdFallbackReader）。 */
        private String envVersionAddress() {
            try {
                String address = NativeInfo.getEnvVersionAddress();
                if (TextUtils.isEmpty(address)) {
                    return "CheatAppDetector";
                }
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.MapCheckUtil",
                        "checkEnvVersion:" + address);
                return ("ef00005f".equals(address) || "d4000141".equals(address))
                        ? "1" : "0";
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.MapCheckUtil",
                        error2.toString());
                return "CheatAppDetector";
            }
        }

        /** Frida 端口检测（原私有方法 CheatAppDetector）：27042。 */
        private String fridaPort() {
            try {
                if (!com.jd.stat.security.JdStatGlobalContext.is2()) {
                    return "a";
                }
                InetAddress.getByName("127.0.0.1");
                new Socket("127.0.0.1", Integer.parseInt("27042")).close();
                return "1";
            } catch (IOException unused) {
                return "0";
            } catch (Throwable unused2) {
                return "CheatAppDetector";
            }
        }

        /** 进程扫描（原私有方法 start(InterfaceC0391a)）。 */
        private String scan(com.jd.stat.common.process.ProcessScanCallback callback) {
            return callback == null ? "a" : callback.b();
        }
    }

    /** 扫描回调基类（原内部类 CheatAppDetector）。 */
    private static abstract class ScanCallbackBase
            implements com.jd.stat.common.process.ProcessScanCallback {
        protected String result = "a";

        @Override
        public void start() {
            if ("a".equals(this.result)) {
                this.result = "0";
            }
        }

        @Override
        public String AndroidIdFallbackReader() {
            return this.result;
        }

        @Override
        public void start(Throwable error2) {
            this.result = "CheatAppDetector";
        }
    }

    /** frida 进程检测（原内部类 AppInfoUtils，extends BatteryVoltageReader）。 */
    private static class FridaProcessCheck extends CommandLineScanCallback {
        @Override
        public String CheatAppDetector() {
            return "frida";
        }
    }

    /** houdini 进程检测（原内部类 ActivityLifecycleCallbacksDelegate，extends ClipboardMonitor）。 */
    private static class HoudiniProcessCheck extends SoFileScanCallback {
        @Override
        public String CheatAppDetector() {
            return "houdini";
        }
    }

    /** cmdline 关键字扫描（原内部类 BatteryVoltageReader）。 */
    public static abstract class CommandLineScanCallback extends ScanCallbackBase {
        /** 关键字（原抽象方法 CheatAppDetector）。 */
        public abstract String CheatAppDetector();

        @Override
        public boolean start(String[] argv) {
            if (!argv[argv.length - 1].contains(CheatAppDetector())) {
                return false;
            }
            this.result = "1";
            return true;
        }
    }

    /** .so 文件名扫描（原内部类 ClipboardMonitor）。 */
    public static abstract class SoFileScanCallback extends ScanCallbackBase {
        /** 关键字（原抽象方法 CheatAppDetector）。 */
        public abstract String CheatAppDetector();

        @Override
        public boolean start(String[] argv) {
            String last = argv[argv.length - 1];
            if (!last.endsWith(".so") || !last.contains(CheatAppDetector())) {
                return false;
            }
            this.result = "1";
            return true;
        }
    }

    /** 包名进程检测（原内部类 DebugDetect）。 */
    private static class PackageProcessCheck extends ScanCallbackBase {
        private final String packageName;
        private boolean matched = false;

        PackageProcessCheck(String packageName) {
            this.packageName = packageName;
        }

        @Override
        public boolean start(String... argv) {
            return false;
        }

        @Override
        public boolean start(String[] argv) {
            if (argv == null || argv.length == 0) {
                return false;
            }
            if (argv[argv.length - 1].contains(this.packageName)) {
                this.matched = true;
                this.result = "1";
                return true;
            }
            return false;
        }
    }

    /** 主入口（原方法 start(Context)）。 */
    public static String start(Context context) throws Throwable {
        return new HookCheckAggregator(context).d();
    }

    /** native 检测入口（原方法 AndroidIdFallbackReader(Context)）。 */
    public static String AndroidIdFallbackReader(Context context) throws Throwable {
        return new HookCheckAggregator(context).g();
    }

    /** 启动扫描（原方法 start(AndroidIdFallbackReader)）。 */
    public static void start(HookCheckAggregator aggregator) throws Throwable {
        if (aggregator != null) {
            aggregator.g();
        }
    }
}
