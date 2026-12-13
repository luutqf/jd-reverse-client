package com.jd.stat.common;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.jingdong.jdsdk.constant.JshopConst;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.util.ArrayList;

/**
 * 设备环境探针（原混淆类 {@code com.jd.stat.common.DeviceEnvProbe}，MapCheckUtil）。
 *
 * <ConnectivityUtils>组合多个进程扫描探针，输出两位检测串（如 "0 0 1 0 1 0"）：
 *
 * <h3>Frida 组（{@link GroupResult#AppInfoUtils()}）</h3>
 * <table border="1">
 *   <tr><th>探针</th><th>判定</th></tr>
 *   <tr><td>FridaProcessProbe（AppInfoUtils）</td><td>进程名含 "frida"</td></tr>
 *   <tr><td>FridaPortProbe（AndroidIdFallbackReader.c）</td><td>连接 127.0.0.1:27042 成功</td></tr>
 *   <tr><td>FridaStatusProbe（AndroidIdFallbackReader.e）</td><td>EncryptUtil.checkFridaStatus()</td></tr>
 *   <tr><td>InlineHookProbe（AndroidIdFallbackReader.i）</td><td>NativeInfo.checkInlinehook()（SDK≠29）</td></tr>
 *   <tr><td>GotHookProbe（AndroidIdFallbackReader.f）</td><td>NativeInfo.checkGotHook()</td></tr>
 *   <tr><td>InlineFuncProbe（AndroidIdFallbackReader.h）</td><td>NativeInfo.checkInlineFuncHook()</td></tr>
 * </table>
 *
 * <h3>Houdini 组（{@link GroupResult#ClipboardMonitor()}）</h3>
 * <table border="1">
 *   <tr><th>探针</th><th>判定</th></tr>
 *   <tr><td>HoudiniLibProbe（ActivityLifecycleCallbacksDelegate）</td><td>进程名含 "houdini"</td></tr>
 *   <tr><td>native.bridge 属性</td><td>ro.dalvik.vm.native.bridge 含 libhoudini.so/libnb.so</td></tr>
 *   <tr><td>EnvVersionProbe</td><td>NativeInfo.getEnvVersionAddress() == ef00005f/d4000141</td></tr>
 *   <tr><td>FridaSoProbe（DebugDetect）</td><td>maps 含 frida 且栈含 libjdJmaEncryptUtil.so</td></tr>
 * </table>
 *
 * <ConnectivityUtils>可读化说明：原内部类 AndroidIdFallbackReader/CheatAppDetector/AppInfoUtils/ActivityLifecycleCallbacksDelegate/BatteryVoltageReader/ClipboardMonitor/DebugDetect、方法 a/AndroidIdFallbackReader 已语义化。

 * <ConnectivityUtils><AndroidIdFallbackReader>版本说明</AndroidIdFallbackReader>：本文件为第 155 号早期语义化版本（原类 common.o），
 * 最新/完整版见 {@code readable/com/jd/stat/common/HookDetectUtil.java}（#331）。
 */
public class DeviceEnvProbe {

    /** 进程扫描基础回调（原抽象类 CheatAppDetector）。 */
    private static abstract class ProcessProbe
            implements com.jd.stat.common.process.MapsScanner.InterfaceC0391a {
        protected String result = "a";

        @Override
        public void getFRIDA() {
            if ("a".equals(this.result)) {
                this.result = "0";
            }
        }

        @Override
        public String AndroidIdFallbackReader() {
            return this.result;
        }

        @Override
        public void getFRIDA(Throwable error2) {
            this.result = "CheatAppDetector";
        }
    }

    /** 进程名包含关键字（原抽象类 BatteryVoltageReader）。 */
    public static abstract class ProcessNameProbe extends ProcessProbe {
        /** 关键字（如 frida）。 */
        protected abstract String keyword();

        @Override
        public boolean getFRIDA(String[] args) {
            if (!args[args.length - 1].contains(keyword())) {
                return false;
            }
            this.result = "1";
            return true;
        }
    }

    /** 进程 maps 含关键字且以 .so 结尾（原抽象类 ClipboardMonitor）。 */
    public static abstract class SharedLibProbe extends ProcessProbe {
        /** 关键字（如 houdini）。 */
        protected abstract String keyword();

        @Override
        public boolean getFRIDA(String[] args) {
            String path = args[args.length - 1];
            if (!path.endsWith(".so") || !path.contains(keyword())) {
                return false;
            }
            this.result = "1";
            return true;
        }
    }

    /** Frida 进程名探针（原类 AppInfoUtils）。 */
    private static class FridaProcessProbe extends ProcessNameProbe {
        @Override
        protected String keyword() {
            return "frida";
        }
    }

    /** Houdini 进程名探针（原类 ActivityLifecycleCallbacksDelegate）。 */
    private static class HoudiniProcessProbe extends ProcessNameProbe {
        @Override
        protected String keyword() {
            return "houdini";
        }
    }

    /** Frida so + 加密库探针（原类 DebugDetect）。 */
    private static class FridaSoProbe extends ProcessProbe {
        private final String packageName;
        private boolean jmaLibFound = false;

        FridaSoProbe(String packageName) {
            this.packageName = packageName;
        }

        @Override
        public void getFRIDA() {
            if (this.jmaLibFound) {
                this.result = "0";
            }
        }

        @Override
        public boolean getFRIDA(String[] args) {
            String path = args[args.length - 1];
            if (!path.contains(packageName) || !path.contains("frida")) {
                return false;
            }
            return false;
        }

        @Override
        public String AndroidIdFallbackReader() {
            return this.result;
        }
    }

    /** 探针组合结果（原内部类 AndroidIdFallbackReader）。 */
    public static class GroupResult {
        /** Frida 进程探针（原 field24517）。 */
        private final ProcessProbe fridaProcess = new FridaProcessProbe();

        /** Frida 端口探针（原 field24518）。 */
        private final FridaPortProbe fridaPort = new FridaPortProbe();

        /** Frida so 探针（原 field24519）。 */
        private final FridaSoProbe fridaSo;

        public GroupResult(Context context) {
            this.fridaSo = new FridaSoProbe(context.getPackageName());
        }

        /** Frida 状态（原方法 ActivityLifecycleCallbacksDelegate）。 */
        private String fridaStatus() {
            try {
                if (com.jd.stat.security.JdStatConfigFacade.getInstance().i()) {
                    return EncryptUtil.checkFridaStatus() ? "1" : "0";
                }
                return "a";
            } catch (Throwable unused) {
                return "CheatAppDetector";
            }
        }

        /** Frida 检测串（原方法 AppInfoUtils）。 */
        public String AppInfoUtils() {
            return probeValue(this.fridaPort) + fridaPortStatus() + fridaStatus()
                    + inlineHook() + gotHook() + inlineFuncHook();
        }

        /** Houdini 检测串（原方法 ClipboardMonitor）。 */
        public String ClipboardMonitor() {
            return probeValue(this.fridaProcess) + nativeBridge() + probeValue(this.fridaSo)
                    + envVersion();
        }

        /** 内联 hook（原方法 DeviceInfoChecker）。 */
        public String inlineHook() {
            return (com.jd.stat.security.JdStatConfigFacade.getInstance().E0() && Build.VERSION.SDK_INT != 29
                    && NativeInfo.checkInlinehook()) ? "1" : "0";
        }

        /** GOT hook（原方法 BatteryVoltageReader）。 */
        public String gotHook() {
            return (com.jd.stat.security.JdStatGlobalContext.isClose() && com.jd.stat.security.JdStatConfigFacade.getInstance().j()
                    && NativeInfo.checkGotHook()) ? "1" : "0";
        }

        /** 内联函数 hook（原方法 DebugDetect）。 */
        public String inlineFuncHook() {
            return (com.jd.stat.security.JdStatGlobalContext.isClose() && com.jd.stat.security.JdStatConfigFacade.getInstance().k()
                    && NativeInfo.checkInlineFuncHook()) ? "1" : "0";
        }

        /** Frida 端口（原方法 CheatAppDetector）。 */
        private String fridaPortStatus() {
            try {
                if (!com.jd.stat.security.JdStatGlobalContext.is2()) {
                    return "a";
                }
                InetAddress.getByName("127.0.0.1");
                new Socket("127.0.0.1", Integer.parseInt("27042"));
                return "1";
            } catch (IOException unused) {
                return "0";
            } catch (Throwable unused2) {
                return "CheatAppDetector";
            }
        }

        /** native.bridge 属性（原方法 getFRIDA()）。 */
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

        /** 环境版本地址（原方法 AndroidIdFallbackReader()）。 */
        private String envVersion() {
            try {
                String address = NativeInfo.getEnvVersionAddress();
                if (TextUtils.isEmpty(address)) {
                    return "CheatAppDetector";
                }
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.MapCheckUtil",
                        "checkEnvVersion:" + address);
                return ("ef00005f".equals(address) || "d4000141".equals(address)) ? "1" : "0";
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.MapCheckUtil", error2.toString());
                return "CheatAppDetector";
            }
        }

        /** 探针取值（原方法 getFRIDA(InterfaceC0391a)）。 */
        private String probeValue(com.jd.stat.common.process.MapsScanner.InterfaceC0391a probe) {
            return probe == null ? "a" : probe.b();
        }
    }

    /** Frida 端口探针（原类 AndroidIdFallbackReader 中的 CheatAppDetector 方法所在实现）。 */
    private static class FridaPortProbe
            implements com.jd.stat.common.process.MapsScanner.InterfaceC0391a {
        private String result = "a";

        @Override
        public void getFRIDA() {
            if ("a".equals(this.result)) {
                this.result = "0";
            }
        }

        @Override
        public String AndroidIdFallbackReader() {
            return this.result;
        }

        @Override
        public void getFRIDA(Throwable error2) {
            this.result = "CheatAppDetector";
        }

        @Override
        public boolean getFRIDA(String[] args) {
            return false;
        }
    }

    /** Frida 检测入口（原方法 getFRIDA(Context)）。 */
    public static String getFRIDA(Context context) {
        try {
            GroupResult result = new GroupResult(context);
            getFRIDA(result);
            return result.d();
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** Houdini 检测入口（原方法 AndroidIdFallbackReader(Context)）。 */
    public static String AndroidIdFallbackReader(Context context) {
        try {
            GroupResult result = new GroupResult(context);
            getFRIDA(result);
            return result.g();
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** 执行探针扫描（原方法 getFRIDA(GroupResult)）。 */
    private static void getFRIDA(GroupResult result) {
        ArrayList<com.jd.stat.common.process.MapsScanner.InterfaceC0391a> probes = new ArrayList<>();
        probes.add(result.fridaPort);
        probes.add(result.fridaProcess);
        probes.add(result.fridaSo);
        com.jd.stat.common.process.MapsScanner.getCurrent(probes);
    }
}
