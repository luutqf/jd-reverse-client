# 原方法名兼容层汇总（第 3 期）

> 语义化后可读文件保留「原混淆方法名 → 语义实现」双通道。本表汇总所有兼容层。

## 一、总览

| # | 兼容层文件 | 原类 | 别名词 | 语义实现数 | 说明 |
|---|---|---|---|---|---|
| 1 | `zs/EnvScanUtils.java` | `zs.k`（1690 行） | **25** | 40+ | C/K/L/M/R/X/Y/Z/b0/e/e0/f/h/i/j/k/k0/l/m/n/o/o0/p0 |
| 2 | `zs/EnvironmentScanTask.java` | `zs.a0`（4592 行） | **24 + 分派** | 24 维度 | K/n0/Z/Y/O/t0/u0/e0/J/v0/k0/N/T/Q/g0/m0/q0/S/P/R/U/l0/o0/p0 + runDimension |
| 3 | `common/DeviceEnvironmentInfo.java` | `common.t`（2204 行） | **44** | 64 | A–O、e/g/l/m/n/o/p/q/r/s/v/w/z、A–E(Context)、f、a 重载 |
| 4 | `common/AppInfoUtils.java` | `common.d`（1189 行） | **5** | 37 | e（SIM）/i（versionCode）/t（WatchDog）/u（SCREEN_ON）/v（ClassLoader） |
| 5 | `bt/CodecUtils.java` | `bt.a`（297 行） | **14** | 14 | a–n 全部 |
| **合计** | — | — | **112+** | — | — |

## 二、EnvScanUtils（25 别名）

| 原名 | 语义实现 | 原名 | 语义实现 |
|---|---|---|---|
| `C` | apkEntryCrcs | `f` | pickContactAvailable |
| `K` | tcpInodes | `h` | audioViewAvailable |
| `L` | native 堆 | `i` | browserAvailable |
| `M` | 系统属性 JSON | `j` | webSearchAvailable |
| `R` | stackTraceString | `k` | smsViewAvailable |
| `X` | musicVolume | `k0` | startLocalServerSocket |
| `Y` | dirSize | `l` | geoIntentAvailable |
| `Z` | storageSizes | `m` | busyboxAvailable |
| `b0` | hmacSha256 | `n` | classesExist |
| `e` | dialIntentAvailable | `o` | readLinesIntoSet |
| `e0` | mockLocationEnabled | `o0` | readBytes |
| | | `p0` | callHiddenMethods |

## 三、EnvironmentScanTask（24 维度别名）

| 原名 | 维度 | 语义方法 |
|---|---|---|
| `K` | 0 | checkBuild |
| `n0` | 1 | checkSecureKeyboard |
| `Z` | 2 | checkLocation |
| `Y` | 3 | checkIp |
| `O` | 4 | checkDm |
| `t0` | 5 | checkUsb |
| `u0` | 6 | checkVpn |
| `e0` | 7 | checkProxy |
| `J` | 8 | checkApi |
| `v0` | 9 | checkXp |
| `k0` | 10 | checkRoot |
| `N` | 11 | checkDebug |
| `T` | 12 | checkEnvironment |
| `Q` | 13 | checkEmulator |
| `g0` | 14 | checkQk |
| `m0` | 15 | checkShua |
| `q0` | 16 | checkMultiOpen |
| `S` | 17 | checkFile |
| `P` | 18 | checkDid |
| `R` | 19 | checkExe |
| `U` | 20 | checkAntiCheat |
| `l0` | 21 | checkRootPath |
| `o0` | 22 | checkOther22 |
| `p0` | 23 | checkOther23 |

另：`runDimension(key, ...)` 按 SCAN_ORDER 分派至上述别名。

## 四、DeviceEnvironmentInfo（44 别名）

### 大写组（A–O）
| 原名 | 语义 | 原名 | 语义 |
|---|---|---|---|
| `A` | deviceDescription | `H` | hasRootCmd |
| `B` | httpProxy | `I` | hasRootCmdAlt |
| `C` | securityInitInfo | `J` | isExternalStorageMounted |
| `D` | Build.UNKNOWN | `K` | mountCheck |
| `E` | emmcCidFromBlock | `L` | hasSuBinary |
| `G` | systemFeatureClasses | `M` | emulatorFingerprint |
| | | `N` | radioVersion |
| | | `O` | procCpuinfo |

### 小写组
| 原名 | 语义 | 原名 | 语义 |
|---|---|---|---|
| `e` | selinuxStatus | `q(Context)` | screenInteractive |
| `g` | procCpuinfo | `r` | cpuCores |
| `l` | deviceDescription | `s` | displayInfo |
| `m` | deviceDescriptionNative | `v` | inputDevices |
| `n` | procMeminfo | `w(Context)` | totalStorage |
| `o` | procMounts | `z(Context)` | deviceStateJson |
| `p` | procCpuinfo | `f` | isExternalStorageMounted |

### 带 Context 组
| 原名 | 语义 |
|---|---|
| `A(Context)` | wifiEnabled |
| `B(Context)` | isKeyguardSecure |
| `C(Context)` | hasMultitouch |
| `D(Context)` | isWiredHeadsetOn |
| `E(Context)` | ttsEngines |

### 基元/重载组
| 原名 | 语义 |
|---|---|
| `a(int)` | findBinary |
| `a(String[])` | 任一文件存在 |
| `a(String,String)` | 文件关键字 |
| `a(String,String,String)` | 命令关键字 |
| `a(Context)` | CPU 频率表 |
| `a(Display,String,long,long)` | 显示器状态 |
| `c()` | QEMU socket |
| `d()` | goldfish tty |
| `e(String)` | classExists |
| `r(Context)` | sensors |

## 五、AppInfoUtils（5 别名）

| 原名 | 语义 |
|---|---|
| `e()` | SIM 属性 JSON（gsm.*） |
| `i(Context)` | versionCode |
| `t(Context)` | WatchDog 多开检测 |
| `u(Context)` | SCREEN_ON 接收者 |
| `v(Context)` | CREATOR ClassLoader 校验 |

## 六、CodecUtils（14 别名）

| 原名 | 语义 | 原名 | 语义 |
|---|---|---|---|
| `a` | toHex | `h` | md5HexOrDefault |
| `b` | sha256File | `i` | md5Hex(bytes) |
| `c` | sha256FileHex | `j` | gzipDecompress |
| `d` | closeQuietly | `k` | toHexLower |
| `e` | compareVersion | `l` | isDigits |
| `f` | gzipCompress | `m` | isUuid |
| `g` | md5Hex(text) | `n` | readFileBytes |

## 七、使用建议

```text
① 逆向对照：按原混淆名查本表 → 跳到语义实现；
② 代码阅读：优先读语义方法，需要原调用点语义时查兼容别名；
③ 新增语义化：若原方法名有被外部大量调用，建议保留别名（如 bt.a.c 文件 SHA-256）；
④ 别名实现一律委托（1 行），不复制逻辑，避免双份维护。
```
