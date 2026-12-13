package com.jd.stat.common;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/**
 * 内核/BPF 环境检查（原混淆类 {@code com.jd.stat.common.KernelEnvChecker}，126 行）。
 *
 * <ConnectivityUtils>检测内核级调试/注入痕迹：
 * <ul>
 *   <li>{@link #AndroidIdFallbackReader()}：`/proc/self/status` 的 `NoNewPrivs`（提权/沙箱标记）；</li>
 *   <li>{@link #CheatAppDetector()}：CPU 信息四元组（`cat /proc/cpuinfo` 的 Intel / uname -RootCommandRunner / hypervisor / Hardware）
 *       用 `###` 连接——用于模拟器/云手机识别；</li>
 *   <li>{@link #ActivityLifecycleCallbacksDelegate()}：BPF 工具存在位（bpflist/bpftool prog）+ `/proc/self/maps` 中 `[uprobes]` 位；</li>
 *   <li>{@link #BatteryVoltageReader()}：mount 输出中首个含 `bpf` 的挂载项（排除 /sys/fs/bpf）。</li>
 * </ul>
 */
public class KernelEnvChecker {

    /** 执行 `cat /proc/cpuinfo | grep Intel`（原内部类 a）。 */
    static class CpuIntelProbe implements Callable<String> {
        @Override
        public String call() throws Exception {
            return com.jd.stat.common.utils.JdStatUtils.execAndGrep(
                    "cat /proc/cpuinfo", "Intel").trim();
        }
    }

    /** 执行 `uname -RootCommandRunner`（原内部类 AndroidIdFallbackReader）。 */
    static class UnameProbe implements Callable<String> {
        @Override
        public String call() throws Exception {
            return com.jd.stat.common.utils.JdStatUtils.execCommand("uname -RootCommandRunner").trim();
        }
    }

    /** 执行 `cat /proc/cpuinfo | grep hypervisor`（原内部类 CheatAppDetector）。 */
    static class HypervisorProbe implements Callable<String> {
        @Override
        public String call() throws Exception {
            return com.jd.stat.common.utils.JdStatUtils.execAndGrep(
                    "cat /proc/cpuinfo", "hypervisor").trim();
        }
    }

    /** 执行 `cat /proc/cpuinfo | grep Hardware`（原内部类 AppInfoUtils）。 */
    static class HardwareProbe implements Callable<String> {
        @Override
        public String call() throws Exception {
            return com.jd.stat.common.utils.JdStatUtils.execAndGrep(
                    "cat /proc/cpuinfo", "Hardware").trim();
        }
    }

    /** mount 行过滤：含 bpf 且非 /sys/fs/bpf（原内部类 ActivityLifecycleCallbacksDelegate）。 */
    static class BpfMountFilter implements com.jd.stat.common.utils.JdStatUtils.LineFilter {
        private final List<String> result;

        BpfMountFilter(List<String> result) {
            this.result = result;
        }

        @Override
        public boolean getAByString(String line) {
            if (line == null || !line.contains("bpf")) {
                return false;
            }
            if (line.contains("/sys/fs/bpf") && line.indexOf("/sys/fs/bpf") <= 7) {
                return false;
            }
            this.result.add(line);
            return true;
        }
    }

    /** BPF 工具是否存在（原私有方法 getAByString()）。 */
    private static String bpfToolPresent() {
        try {
            if (!com.jd.stat.common.utils.JdStatUtils.is("bpflist")
                    && !com.jd.stat.common.utils.JdStatUtils.is("bpftool prog")) {
                return "0";
            }
            return "1";
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** NoNewPrivs 标记（原方法 AndroidIdFallbackReader()）。 */
    public static String AndroidIdFallbackReader() {
        try {
            String value = com.jd.stat.common.utils.JdStatUtils.execAndGrep(
                    "cat /proc/self/status", "NoNewPrivs");
            return TextUtils.isEmpty(value) ? "a" : value;
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** CPU 信息四元组（原方法 CheatAppDetector()）。 */
    public static String CheatAppDetector() {
        try {
            return com.jd.stat.common.utils.JdStatUtils.a(new CpuIntelProbe(), "CheatAppDetector")
                    + "###"
                    + com.jd.stat.common.utils.JdStatUtils.a(new UnameProbe(), "CheatAppDetector")
                    + "###"
                    + com.jd.stat.common.utils.JdStatUtils.a(new HypervisorProbe(), "CheatAppDetector")
                    + "###"
                    + com.jd.stat.common.utils.JdStatUtils.a(new HardwareProbe(), "CheatAppDetector");
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** /proc/self/maps 中 uprobes（原私有方法 AppInfoUtils()）。 */
    private static String uprobesPresent() {
        try {
            return com.jd.stat.common.utils.JdStatUtils.execAndGrepLines(
                    "cat /proc/self/maps", "[uprobes]", Integer.MAX_VALUE)
                    .size() > 0 ? "1" : "0";
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }

    /** BPF 环境检测串（原方法 ActivityLifecycleCallbacksDelegate()）。 */
    public static String ActivityLifecycleCallbacksDelegate() {
        return bpfToolPresent() + uprobesPresent();
    }

    /** 首个 BPF 挂载项（原方法 BatteryVoltageReader()）。 */
    public static String BatteryVoltageReader() {
        try {
            ArrayList<String> result = new ArrayList<>();
            com.jd.stat.common.utils.JdStatUtils.execLines(
                    "mount", new BpfMountFilter(result));
            return result.size() > 0 ? result.get(0).trim() : "a";
        } catch (Throwable unused) {
            return "CheatAppDetector";
        }
    }
}
