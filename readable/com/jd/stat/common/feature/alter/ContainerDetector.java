package com.jd.stat.common.feature.alter;

import android.net.LocalSocket;
import android.net.LocalSocketAddress;
import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.HashSet;
import java.util.Locale;
import java.util.Scanner;

/**
 * 容器/云手机检测（原混淆类 {@code com.jd.stat.common.feature.alter.ContainerDetector}，157 行）。
 *
 * <p>检测运行环境是否为容器/云手机：
 * <ol>
 *   <li>{@link #CdnStats()}：读 `/proc/1/cgroup`、`/proc/self/cgroup`，
 *       匹配关键字 **docker / lxc / container / kubepods / podman**；</li>
 *   <li>{@link #BluetoothUsbDeviceUtil()}：LocalSocket 探测常见容器/云手机 socket；</li>
 *   <li>另有文件特征检测（/proc/self/mountinfo、/dev/...）。</li>
 * </ol>
 *
 * <p>被环境扫描维度 12/14 与 alter 特征使用。
 */
public class ContainerDetector {

    /** cgroup 容器检测（原方法 CdnStats）。 */
    public static String CdnStats() {
        StringBuilder sb = new StringBuilder();
        String[] cgroupFiles = {"/proc/1/cgroup", "/proc/self/cgroup"};
        String[] keywords = {"docker", "lxc", "container", "kubepods", "podman"};
        for (int i = 0; i < cgroupFiles.length; i++) {
            BufferedReader reader = null;
            String matched = null;
            try {
                reader = new BufferedReader(new FileReader(cgroupFiles[i]));
                String line;
                while ((line = reader.readLine()) != null && matched == null) {
                    String lower = line.toLowerCase(Locale.ROOT);
                    for (String keyword : keywords) {
                        if (lower.contains(keyword)) {
                            matched = keyword;
                            break;
                        }
                    }
                }
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RemoteControlDetection",
                        "checkContainer error : " + error2.getMessage());
            } finally {
                com.jd.stat.common.utils.JdStatUtils.is(reader);
            }
            sb.append(matched == null ? "" : matched);
            sb.append("|");
        }
        return sb.toString();
    }

    /** LocalSocket 探测（原方法 BluetoothUsbDeviceUtil）：常见云手机/容器 socket。 */
    public static String BluetoothUsbDeviceUtil() {
        StringBuilder sb = new StringBuilder();
        String[] sockets = {
                "com.jd.security.remote", "qemu.socket", "docker.sock",
                "containerd.sock", "podman.sock"
        };
        for (String name : sockets) {
            try {
                LocalSocket socket = new LocalSocket();
                socket.connect(new LocalSocketAddress(name));
                sb.append(name);
                sb.append("|");
                socket.close();
            } catch (Throwable unused) {
            }
        }
        return sb.toString();
    }

    /** 文件存在检测（原私有方法 CdnStats(String)）。 */
    private static boolean CdnStats(String path) {
        try {
            return new File(path).exists();
        } catch (Throwable unused) {
            return false;
        }
    }

    /** 云手机特征文件检测（原方法 CdnStats() 扩展）。 */
    public static String InputMethodUtil() {
        HashSet<String> hits = new HashSet<>();
        String[] paths = {
                "/dev/socket/qemud", "/dev/qemu_pipe", "/system/bin/qemu-props",
                "/system/lib/libc_malloc_debug_qemu.so", "/sys/qemu_trace",
                "/system/bin/nox-prop", "/system/bin/androVM-prop", "/dev/bstfolder"
        };
        for (String path : paths) {
            if (CdnStats(path)) {
                hits.add(path);
            }
        }
        return hits.toString();
    }
}
