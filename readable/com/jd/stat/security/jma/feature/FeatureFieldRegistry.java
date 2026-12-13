package com.jd.stat.security.jma.feature;

import android.content.Context;
import java.util.HashMap;
import org.json.JSONObject;
import java.util.List;
import java.util.Map;

/**
 * JD Stat 特征字段总注册表（原混淆类 {@code com.jd.stat.security.jma.feature.FeatureFieldRegistry}，2525 行）。
 *
 * <p>这是 JD Stat **最核心的字段注册表**：把服务端/LDV 下发的字段名（如 uuid/androidId/screen/jdkey）
 * 映射到采集提供者（{@link FeatureProvider}），再由
 * {@link CollectionFieldHandler} 统一采集、脱敏、上报。
 *
 * <h3>5 张映射表</h3>
 * <table border="1">
 *   <tr><th>字段</th><th>类型</th><th>说明</th></tr>
 *   <tr><td>field25017</td><td>Map&lt;String, FeatureProvider&gt;</td><td>字段 → 直接提供者（244 个）</td></tr>
 *   <tr><td>field25018</td><td>Map&lt;String, Callable&gt;</td><td>字段 → 依赖延迟提供者（按需计算并缓存到 map）</td></tr>
 *   <tr><td>field25019</td><td>Map&lt;String, String&gt;</td><td>字段 → 别名（依赖字段名）</td></tr>
 *   <tr><td>field25020</td><td>Map&lt;String, FeatureGroupAdapterDelegate&gt;</td><td>字段 → 转换器（从依赖 map 取值后转换）</td></tr>
 *   <tr><td>field25021</td><td>Map&lt;String, FieldType&gt;</td><td>字段 → 字段类型（仅 4 个 ARRAY：javaModifierAbnormal/
 *       virtualMemoryAbnormal/hookmoduleDetect/md5Infos）</td></tr>
 * </table>
 *
 * <h3>244 个注册字段</h3>
 * <table border="1">
 *   <tr><th>字段</th><th>字段</th><th>字段</th><th>字段</th><th>字段</th><th>字段</th></tr>
| `uuid` | `androidId` | `ehkj` | `client` | `clientversion` | `build` |
| `whwswswws` | `sid` | `clienttime` | `jdkey` | `extkey` | `partner` |
| `installtionid` | `screen` | `hasSDcard` | `isQEmuDriverExist` | `isPipeExist` | `tags` |
| `board` | `bootloader` | `display` | `fingerprint` | `hardware` | `sdkLevel` |
| `sdCid` | `memSize` | `wifiMac` | `btMac` | `imei` | `imsi` |
| `maxCpuFrequency` | `minCpuFrequency` | `cpuType` | `carrierName` | `phoneNumber` | `sensors` |
| `buildInfo` | `macId` | `ipAddress` | `model` | `mobileCountryCode` | `mobileNetworkCode` |
| `rearCameraFlashAvailable` | `isoCountryCode` | `canSendMail` | `appBundleIdentifier` | `platform` | `deviceName` |
| `currentTime` | `multiTouch` | `serial` | `simSerialNumber` | `physicalCpu` | `isRoot` |
| `rootConfirm` | `rootSuspicious` | `technology` | `javaModifierAbnormal` | `virtualMemoryAbnormal` | `hookmoduleDetect` |
| `fileAbnormal` | `hxxa` | `wifiRouterMac` | `proxyInfo` | `md5Infos` | `ua` |
| `Lock_awake_receiver` | `nfcst` | `figst` | `efig` | `pct` | `muct` |
| `coct` | `sici` | `siopn` | `simulator` | `DNS` | `rPList` |
| `wf` | `jz` | `vapp` | `abi` | `bhost` | `buser` |
| `bid` | `fcgj` | `fcgn` | `oaid` | `lach` | `opt` |
| `fet` | `ispt` | `sb` | `sdkversion` | `slan` | `ulan` |
| `pex` | `ppac` | `tnt` | `networkInfo` | `apmi` | `ssp` |
| `mcmt` | `rm` | `xtqm` | `xtbb` | `sgt` | `adbe` |
| `gmsl` | `bbd` | `ovsi` | `rmdv` | `atf` | `ptt` |
| `hdid` | `drmuuid` | `gikh` | `wef` | `fmd` | `frmd` |
| `vlmd` | `slf` | `bzzi` | `fuio` | `bidk` | `cuik` |
| `cbmi` | `cwwi` | `dsld` | `dbum` | `dcvn` | `ddwo` |
| `dwph` | `dxqi` | `dyrj` | `dzsk` | `datl` | `eknm` |
| `empo` | `fhiw` | `ggif` | `ghjg` | `gjli` | `gkmj` |
| `glnk` | `gmol` | `fghw` | `feft` | `fbcq` | `fxym` |
| `ffgv` | `hqqt` | `kssa` | `kttb` | `lqjs` | `jsqq` |
| `lddd` | `mdef` | `nhyy` | `cpuFrequency` | `headphoneAttached` | `debug` |
| `ssid` | `trpid` | `socket` | `jz` | `kc` | `jw` |
| `pif` | `aea` | `esa` | `aead` | `ctp` | `nsl` |
| `trit` | `hkd` | `jjk` | `nver` | `jms` | `bwzi` |
| `bazs` | `bomx` | `bwwq` | `awel` | `ahui` | `bkki` |
| `zz` | `cssd` | `aiow` | `dtme` | `dunf` | `dvog` |
| `ejml` | `edgf` | `fghv` | `fwxl` | `fvwk` | `fuvj` |
| `cdko` | `cdqr` | `cdds` | `hrru` | `ixia` | `juss` |
| `kuuc` | `kvvd` | `jqoo` | `jrpp` | `lpir` | `mcde` |
| `hdfg` | `ovwy` | `pbhi` | `pcil` | `pdlm` | `pemn` |
| `sus_unix_socket` | `input_method_list` | `usb_conn_device` | `bt_conn_device` | `mopath_other` | `req_info` |
| `qzfp` | `qyeo` | `qagq` | `lqjs` | `llop` | `lmpq` |
| `qbht` | `qdlv` | `qciu` | `qemw` | `qfnx` | `qgly` |
| `qhoz` | `iorv` | `qipa` | `qnsd` | `appList` | `appCount` |
| `nbss` | `qlqb` | `qote` | `qmrc` |
 * </table>
 *
 * <p>采集入口：{@link #FeatureGroupAdapterDelegate(List, CollectionFieldHandler)} —— 遍历字段名列表，
 * 优先用 field25017 直接提供者；否则用 field25020 转换器（配合 field25019 别名 + field25018 依赖）；
 * 都没有则记日志 "cannot provided"（jsID 特殊写 "FeatureGroupAdapterDelegate"）。
 *
 * <p>依赖解析：{@link #FeatureGroupAdapterDelegate(Map, String)} —— map 缓存 + Callable 调用，异常/Throwable 也缓存并抛出。
 *
 * <p>可读化说明：本文件为结构文档 + 字段总表；244 个 lambda 提供者见原文件。

 * <p><FeatureGroupAdapter>版本说明</FeatureGroupAdapter>：本文件为第 315 号早期语义化版本（原类 feature.e），
 * 最新/完整版见 {@code readable/com/jd/stat/security/jma/feature/FIELD_SEMANTICS.md}（#400）。
 */
public class FeatureFieldRegistry {

    /** 字段 → 直接提供者（原 field25017）。 */
    private static final Map<String, FeatureProvider> PROVIDERS = new HashMap<>();

    /** 字段 → 依赖延迟提供者（原 field25018）。 */
    private static final Map<String, java.util.concurrent.Callable<Object>> DEPENDENCIES =
            new HashMap<>();

    /** 字段 → 别名（原 field25019）。 */
    private static final Map<String, String> ALIASES = new HashMap<>();

    /** 字段 → 转换器（原 field25020）。 */
    private static final Map<String, com.jd.stat.common.utils.CollectionUtils.a<Object, Object>> TRANSFORMERS =
            new HashMap<>();

    /** 字段 → 类型（原 field25021）。 */
    private static final Map<String, CollectionFieldHandler.FieldType> TYPES = new HashMap<>();

    static {
        // 4 个 ARRAY 类型字段（原 map2.put）
        TYPES.put("javaModifierAbnormal", CollectionFieldHandler.FieldType.ARRAY);
        TYPES.put("virtualMemoryAbnormal", CollectionFieldHandler.FieldType.ARRAY);
        TYPES.put("hookmoduleDetect", CollectionFieldHandler.FieldType.ARRAY);
        TYPES.put("md5Infos", CollectionFieldHandler.FieldType.ARRAY);
    }

    /** 采集字段列表（原方法 FeatureGroupAdapterDelegate(List,CollectionFieldHandler)）。 */
    public static void FeatureGroupAdapterDelegate(List<String> keys, CollectionFieldHandler handler) {
        final HashMap<String, Object> cache = new HashMap<>();
        for (final String key : keys) {
            FeatureProvider provider = PROVIDERS.get(key);
            if (provider != null) {
                handler.a(key, provider, TYPES.get(key));
                continue;
            }
            final com.jd.stat.common.utils.CollectionUtils.a<Object, Object> transformer =
                    TRANSFORMERS.get(key);
            if (transformer == null) {
                if ("jsID".equals(key)) {
                    handler.a(key, "FeatureGroupAdapterDelegate");
                }
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.CFP", "key ", key,
                        " cannot provided.");
                continue;
            }
            handler.a(key, new FeatureProvider() {
                @Override
                public Object FeatureGroupAdapterDelegate() {
                    try {
                        String alias = ALIASES.get(key);
                        if (alias == null || alias.isEmpty()) {
                            return "FeatureCollector";
                        }
                        return transformer.a(FeatureGroupAdapterDelegate(cache, alias));
                    } catch (Throwable unused) {
                        return "FeatureCollector";
                    }
                }
            }, TYPES.get(key));
        }
    }

    /** 依赖解析（原方法 FeatureGroupAdapterDelegate(Map,String)）。 */
    @SuppressWarnings("unchecked")
    public static <T> T FeatureGroupAdapterDelegate(Map<String, Object> cache, String key) throws Throwable {
        T value = (T) cache.get(key);
        if (value != null) {
            if (value instanceof Throwable) {
                throw (Throwable) value;
            }
            return value;
        }
        try {
            java.util.concurrent.Callable<Object> callable = DEPENDENCIES.get(key);
            if (callable != null) {
                T result = (T) callable.call();
                cache.put(key, result);
                return result;
            }
            throw new Exception("cannot find dependency provider for key:" + key);
        } catch (Throwable error2) {
            cache.put(key, error2);
            throw error2;
        }
    }

    /** 注册别名（原私有方法 FeatureGroupAdapterDelegate(String,String...)）。 */
    private static void FeatureGroupAdapterDelegate(String alias, String... keys) {
        for (String key : keys) {
            ALIASES.put(key, alias);
        }
    }

    // ==================== 第 3 期补全（原文件 2380–2520 行：字段取值器） ====================

    /**
     * 字段取值（原方法 FeatureGroupAdapterDelegate(String,HashMap,FeatureCollector.a)）：
     * <pre>
     * alias = field25019.get(field)；空 → "FeatureCollector"
     * value = dependency(cache, alias) → converter.a(value)
     * 异常 → "FeatureCollector"
     * </pre>
     */
    private static Object resolveField(String field, HashMap<String, Object> cache,
                                       com.jd.stat.common.utils.CollectionUtils.a<Object, Object> converter) {
        try {
            String dependencyKey = ALIASES.get(field);
            if (dependencyKey == null || dependencyKey.isEmpty()) {
                return "FeatureCollector";
            }
            Object value = FeatureGroupAdapterDelegate(cache, dependencyKey);
            return converter.a(value);
        } catch (Throwable unused) {
            return "FeatureCollector";
        }
    }

    /** 注册别名（原方法 FeatureGroupAdapterDelegate(String,String...)）。 */
    private static void registerAlias(String dependencyKey, String... fields) {
        for (String field : fields) {
            ALIASES.put(field, dependencyKey);
        }
    }

    /** JSON 字符串取值（原静态方法 FeatureGroupAdapterDelegate(String,Object)）。 */
    private static Object optString(String key, Object target) {
        return ((JSONObject) target).optString(key);
    }

    /** JSON 任意取值（原静态方法 FeatureGroupAdapter(String,Object)）。 */
    private static Object opt(String key, Object target) {
        return ((JSONObject) target).opt(key);
    }

    /** 电池状态（原静态方法 FeatureManager）。 */
    private static Object batteryStatus(Object target) {
        return ((JSONObject) target).optString("batteryStatus");
    }

    /** 电池电压（原静态方法 FileFeatureUtils）。 */
    private static Object voltage(Object target) {
        return ((JSONObject) target).optString("voltage");
    }

    /** 电池存在（原静态方法 FeatureRegistry）。 */
    private static Object batteryPresent(Object target) {
        return ((JSONObject) target).opt("present");
    }

    /** AppInfo 字段 1（原静态方法 FeatureGroupBase）。 */
    private static Object appInfoField1(Object target) {
        return ((com.jd.stat.common.AppInfo) target).field24451;
    }

    /** AppInfo 字段 3（原静态方法 EdgeAiInvoker）。 */
    private static Object appInfoField3(Object target) {
        return ((com.jd.stat.common.AppInfo) target).field24453;
    }

    /** AppInfo 字段 4（原静态方法 JsNativeInvoker）。 */
    private static Object appInfoField4(Object target) {
        return ((com.jd.stat.common.AppInfo) target).field24454;
    }

    /** 字段 1（空则 "FeatureGroupAdapterDelegate"）（原静态方法 TeeFingerprintCollector）。 */
    private static Object orEmpty1(Object target) {
        com.jd.stat.common.AppInfo info = (com.jd.stat.common.AppInfo) target;
        return info.field24455 ? "FeatureGroupAdapterDelegate" : info.field24451;
    }

    /** 字段 3（空则 "FeatureGroupAdapterDelegate"）（原静态方法 FeatureGroupO）。 */
    private static Object orEmpty3(Object target) {
        com.jd.stat.common.AppInfo info = (com.jd.stat.common.AppInfo) target;
        return info.field24455 ? "FeatureGroupAdapterDelegate" : info.field24453;
    }

    /** 字段 4（空则 "FeatureGroupAdapterDelegate"）（原静态方法 p）。 */
    private static Object orEmpty4(Object target) {
        com.jd.stat.common.AppInfo info = (com.jd.stat.common.AppInfo) target;
        return info.field24455 ? "FeatureGroupAdapterDelegate" : info.field24454;
    }

    /** 反射字段缓存（原静态方法 q）。 */
    private static Object fieldCache(Object target) {
        return ((JSONObject) FeatureGroupAdapterDelegate(target)).opt("fieldCache");
    }

    /** 反射方法缓存（原静态方法 r）。 */
    private static Object methodCache(Object target) {
        return ((JSONObject) FeatureGroupAdapterDelegate(target)).opt("methodCache");
    }

    /** 反射构造缓存（原静态方法 s）。 */
    private static Object constructorCache(Object target) {
        return ((JSONObject) FeatureGroupAdapterDelegate(target)).opt("constructorCache");
    }

    /** 数组/对象首元素（原静态方法 t）。 */
    private static Object firstString(Object target) {
        return ((String[]) FeatureGroupAdapterDelegate(target))[0];
    }

    /** 数组/对象次元素（原静态方法 u）。 */
    private static Object secondString(Object target) {
        return ((String[]) FeatureGroupAdapterDelegate(target))[1];
    }

    /** 数组/对象第三元素（原静态方法 v）。 */
    private static Object thirdString(Object target) {
        return ((String[]) FeatureGroupAdapterDelegate(target))[2];
    }
}
