package com.jd.stat.security.jma.feature;

import android.os.Build;
import android.text.TextUtils;
import com.jd.stat.security.jma.JMA;
import com.jingdong.sdk.baseinfo.BaseInfoForThird;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/**
 * 特征注册表（原混淆类 {@code com.jd.stat.security.jma.feature.FeatureRegistry}，235 行）。
 *
 * <p>JD Stat **GiCF（Get Info Collect Field）特征注册表**：
 * <ul>
 *   <li>{@link #PROVIDERS}：40+ 键 → {@link FeatureProvider}（值提供器）；</li>
 *   <li>{@link #gicfKeys}（原方法 FeatureGroupAdapterDelegate）：从 `DeviceDynamicFeatureGroup.Q().L()` 逗号分隔配置读取要采集的 key 集合；</li>
 *   <li>{@link #collect}（原方法 FeatureGroupAdapterDelegate(JSONObject)）：按 key 集合逐项采集并写 JSON；
 *       缺失 provider → "FeatureCollector"，空值 → "FeatureGroupAdapterDelegate"；</li>
 *   <li>{@link #collectOne}（原私有方法 FeatureGroupAdapterDelegate(JSONObject,String)）：单项采集 + 耗时日志。</li>
 * </ul>
 *
 * <h3>关键键</h3>
 * <pre>
 * isroot / rootConfirm（hookdetect.d.j()）
 * ctx（common.m.a()[2]）
 * fghw（SELinux enforce 文件）/ fghv（common.d.o()）
 * feft / isPipeExist / abi / platform / sb / lach / hardware / fingerprint
 * bbd（baseband）/ gmsl / board / aea / refer / cbmi / sensors
 * ipAddress / eknm / fcgn / aiow（JMA 缓存定位）/ buildInfo / vapp
 * virtualMemoryAbnormal（hookdetect.b.b()）/ fileAbnormal（"0"）/ multi_open（common.d.a()）
 * </pre>
 *
 * <p>可读化说明：原静态字段 field25061、方法 FeatureGroupAdapterDelegate 系列已语义化；
 * 各 provider 的实现类（t6/y9/y8/a8/z1/…）为合成类，取值逻辑见
 * {@link FeatureFieldRegistry} 与 {@link FeatureFieldManager}。
 */
public class FeatureRegistry {

    /** 键 → 提供器（原静态字段 field25061）。 */
    public static final Map<String, FeatureProvider> PROVIDERS = new HashMap<>();

    static {
        PROVIDERS.put("isroot", new RootCheckProvider());
        PROVIDERS.put("rootConfirm", new FeatureProvider() {
            @Override
            public Object provide() {
                return hookdetect.RootCheckUtils.getROOT();
            }
        });
        PROVIDERS.put("ctx", new FeatureProvider() {
            @Override
            public Object provide() {
                return com.jd.stat.common.RootCommandRunner.getA()[2];
            }
        });
        PROVIDERS.put("fghw", new FeatureProvider() {
            @Override
            public Object provide() {
                return String.valueOf(com.jd.stat.common.FileCheckUtil.c("/sys/fs/selinux/enforce"));
            }
        });
        PROVIDERS.put("feft", new FeatureProvider() {
            @Override
            public Object provide() {
                return BaseInfoForThird.getOSName("com/jd/stat/security/jma/feature/j");
            }
        });
        PROVIDERS.put("isPipeExist", new FeatureProvider() {
            @Override
            public Object provide() {
                return DeviceInfoProvider.isPipeExist();
            }
        });
        PROVIDERS.put("abi", new FeatureProvider() {
            @Override
            public Object provide() {
                return Build.SUPPORTED_ABIS;
            }
        });
        PROVIDERS.put("platform", new FeatureProvider() {
            @Override
            public Object provide() {
                return BaseInfoForThird.getDeviceModel("com/jd/stat/security/jma/feature/j.i");
            }
        });
        PROVIDERS.put("sb", new FeatureProvider() {
            @Override
            public Object provide() {
                return EnableState.read("/proc/sys/kernel/random/boot_id");
            }
        });
        PROVIDERS.put("lach", new FeatureProvider() {
            @Override
            public Object provide() {
                return com.jd.stat.common.SyntheticFeatureProviderS1.getA();
            }
        });
        PROVIDERS.put("hardware", new FeatureProvider() {
            @Override
            public Object provide() {
                return Build.HARDWARE;
            }
        });
        PROVIDERS.put("fingerprint", new FeatureProvider() {
            @Override
            public Object provide() {
                return BaseInfoForThird.getOSFingerprint("com/jd/stat/security/jma/feature/j.k");
            }
        });
        PROVIDERS.put("bbd", new FeatureProvider() {
            @Override
            public Object provide() {
                return com.jd.stat.common.DeviceEnvironmentInfo.getQEMUSOCKETPut("gsm.version.baseband");
            }
        });
        PROVIDERS.put("gmsl", new FeatureProvider() {
            @Override
            public Object provide() {
                return EnableState.read("/proc/sys/kernel/random/uuid");
            }
        });
        PROVIDERS.put("board", new FeatureProvider() {
            @Override
            public Object provide() {
                return Build.BOARD;
            }
        });
        PROVIDERS.put("aea", new FeatureProvider() {
            @Override
            public Object provide() {
                return com.jd.stat.common.MapsScanner.getCurrent(com.jd.stat.security.JdStatGlobalContext.field24887);
            }
        });
        PROVIDERS.put("refer", new FeatureProvider() {
            @Override
            public Object provide() {
                return ReferInfo.read();
            }
        });
        PROVIDERS.put("cbmi", new FeatureProvider() {
            @Override
            public Object provide() {
                return AppMemoryInfo.read();
            }
        });
        PROVIDERS.put("sensors", new FeatureProvider() {
            @Override
            public Object provide() {
                return SensorInventory.read();
            }
        });
        PROVIDERS.put("ipAddress", new FeatureProvider() {
            @Override
            public Object provide() {
                return com.jd.stat.common.DeviceEnvironmentInfo.y();
            }
        });
        PROVIDERS.put("eknm", new FeatureProvider() {
            @Override
            public Object provide() {
                return EmulatorDetail.read();
            }
        });
        PROVIDERS.put("fcgn", new FeatureProvider() {
            @Override
            public Object provide() {
                return FridaDetect.isRunning();
            }
        });
        PROVIDERS.put("aiow", new FeatureProvider() {
            @Override
            public Object provide() {
                JMA cachedLocation = JMA.getCachedLocation();
                if (cachedLocation == null || cachedLocation.a() == null) {
                    return "FeatureGroupAdapterDelegate";
                }
                return String.valueOf(cachedLocation.a());
            }
        });
        PROVIDERS.put("buildInfo", new FeatureProvider() {
            @Override
            public Object provide() {
                return BuildInfoCollector.collect();
            }
        });
        PROVIDERS.put("vapp", new FeatureProvider() {
            @Override
            public Object provide() {
                return VirtualAppDetector.read();
            }
        });
        PROVIDERS.put("virtualMemoryAbnormal", new FeatureProvider() {
            @Override
            public Object provide() {
                return hookdetect.HookCheckUtils.getPROCPIDMAPSHOOK(com.jd.stat.security.JdStatGlobalContext.field24887).toString();
            }
        });
        PROVIDERS.put("fileAbnormal", new FeatureProvider() {
            @Override
            public Object provide() {
                return "0";
            }
        });
        PROVIDERS.put("fghv", new FeatureProvider() {
            @Override
            public Object provide() {
                return com.jd.stat.common.AppInfoUtils.o(com.jd.stat.security.JdStatGlobalContext.field24887);
            }
        });
        PROVIDERS.put("multi_open", new FeatureProvider() {
            @Override
            public Object provide() {
                return com.jd.stat.common.AppInfoUtils.getDATAAPP(com.jd.stat.security.JdStatGlobalContext.field24887).field24451;
            }
        });
    }

    /**
     * 待采集 key 集合（原方法 FeatureGroupAdapterDelegate）：
     * `DeviceDynamicFeatureGroup.Q().L()` 逗号分隔 → 集合（原实现还拼接空字符串配置，实际无额外项）。
     */
    public static Set<String> gicfKeys() {
        HashSet<String> keys = new HashSet<>();
        String configured = com.jd.stat.security.JdStatConfigFacade.getInstance().L();
        if (!TextUtils.isEmpty(configured)) {
            keys.addAll(Arrays.asList(configured.split(",")));
        }
        return keys;
    }

    /**
     * 采集全部 GiCF 字段（原方法 FeatureGroupAdapterDelegate(JSONObject)）：
     * 开关 `DeviceDynamicFeatureGroup.Q().P()` 开启时，遍历 {@link #gicfKeys()}，
     * 缺失的 key 逐项 {@link #collectOne}，异常仅记录日志。
     */
    public static void collect(JSONObject json) {
        if (!com.jd.stat.security.JdStatConfigFacade.getInstance().P()) {
            return;
        }
        for (String key : gicfKeys()) {
            if (json.has(key)) {
                continue;
            }
            try {
                collectOne(json, key);
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.GICF", error2);
            }
        }
    }

    /**
     * 采集单项（原私有方法 FeatureGroupAdapterDelegate(JSONObject,String)）：
     * <pre>
     * 无 provider → "FeatureCollector"
     * provider.provide() 计时日志（FeatureManager.field24591 调试开关）
     * 非空 → String.valueOf；null/空串 → "FeatureGroupAdapterDelegate"
     * 异常 → "FeatureCollector"
     * </pre>
     */
    private static void collectOne(JSONObject json, String key) {
        try {
            FeatureProvider provider = PROVIDERS.get(key);
            if (provider == null) {
                json.put(key, "FeatureCollector");
                return;
            }
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.GICF",
                    "key " + key + " start collect.");
            long start = System.currentTimeMillis();
            Object value = provider.provide();
            if (com.jd.stat.common.utils.JdStatLogger.field24591) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.GICF",
                        "key " + key + " collect cost time: "
                                + (System.currentTimeMillis() - start) + " ms");
            }
            if (value != null && (!(value instanceof String)
                    || !TextUtils.isEmpty((String) value))) {
                json.put(key, String.valueOf(value));
                return;
            }
            json.put(key, "FeatureGroupAdapterDelegate");
        } catch (Throwable unused) {
            try {
                json.put(key, "FeatureCollector");
            } catch (Exception ignored) {
            }
        }
    }

    /** 根检测 provider（原 t6）。 */
    static class RootCheckProvider implements FeatureProvider {
        @Override
        public Object provide() {
            return hookdetect.RootCheckUtils.getROOT();
        }
    }

    /** 简单状态读取（原 y9/y8 等合成 provider 的通用逻辑）。 */
    static final class EnableState {
        static Object read(String path) {
            try {
                return com.jd.stat.common.FileCheckUtil.c(path);
            } catch (Throwable unused) {
                return "FeatureGroupAdapterDelegate";
            }
        }
    }

    /** refer 信息（原 z1）。 */
    static final class ReferInfo {
        static Object read() {
            try {
                return com.jd.stat.common.DeviceEnvironmentInfo.get2();
            } catch (Throwable unused) {
                return "FeatureGroupAdapterDelegate";
            }
        }
    }

    /** App 内存信息（原 z8）。 */
    static final class AppMemoryInfo {
        static Object read() {
            try {
                return com.jd.stat.common.DeviceEnvironmentInfo.getCPU();
            } catch (Throwable unused) {
                return "FeatureGroupAdapterDelegate";
            }
        }
    }

    /** 传感器清单（原 y5）。 */
    static final class SensorInventory {
        static Object read() {
            try {
                return com.jd.stat.common.DeviceEnvironmentInfo.v();
            } catch (Throwable unused) {
                return "FeatureGroupAdapterDelegate";
            }
        }
    }

    /** 模拟器详情（原 m9）。 */
    static final class EmulatorDetail {
        static Object read() {
            try {
                return com.jd.stat.common.DeviceEnvironmentInfo.getEmulator().toString();
            } catch (Throwable unused) {
                return "FeatureGroupAdapterDelegate";
            }
        }
    }

    /** Frida 检测（原 h8）。 */
    static final class FridaDetect {
        static Object isRunning() {
            try {
                return com.jd.stat.common.DeviceEnvProbe.getFRIDA();
            } catch (Throwable unused) {
                return "FeatureGroupAdapterDelegate";
            }
        }
    }

    /** Build 信息（原 z5）。 */
    static final class BuildInfoCollector {
        static Object collect() {
            try {
                return com.jd.stat.common.AppInfoUtils.b();
            } catch (Throwable unused) {
                return "FeatureGroupAdapterDelegate";
            }
        }
    }

    /** 虚拟 App 检测（原 z7）。 */
    static final class VirtualAppDetector {
        static Object read() {
            try {
                return com.jd.stat.common.feature.alter.ContainerDetector.a();
            } catch (Throwable unused) {
                return "FeatureGroupAdapterDelegate";
            }
        }
    }
}
