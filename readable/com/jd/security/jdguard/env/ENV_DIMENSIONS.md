# JDG EVA 环境扫描 24 维度字段明细（zs.a0）

> `zs.EnvironmentScanTask`（原 `zs.a0`，4592 行）的 JSON key 0–23 维度。
> 每维度先查开关 `p("<name>")`：未开 → `"JNOP"`，异常 → `"JEPE"`，空 → `"JEN"`。
> 扫描顺序（`SCAN_ORDER`）：0,14,1,15,2,9,8,3,5,4,6,7,13,12,10,11,16,17,18,22,19,20,21,23。

## 总表

| key | 方法 | 开关 | 维度 | 子键数 | 实现状态 |
|---|---|---|---|---|---|
| 0 | K | — | 设备基线（Build/SDK/ROM/ABI） | 11 | ✅ checkBuild |
| 1 | n0 | sk | 安全键盘 | 2 | ✅ checkSecureKeyboard |
| 2 | Z | lc | 定位状态 | 3 | ✅ checkLocation |
| 3 | Y | ip | IP 地址与获取方法 | 2 | ✅ checkIp |
| 4 | O | dm | 设备型号/多开 | 5 | ✅ checkDm |
| 5 | t0 | usb | USB 调试/外设 | 3 | ✅ checkUsb |
| 6 | u0 | vpn | VPN 检测 | 2 | ✅ checkVpn |
| 7 | e0 | pxy | 代理检测 | 4 | ✅ checkProxy |
| 8 | J | api | API 调用检测 | 8 | ✅ checkApi |
| 9 | v0 | xp | Xposed 检测 | 5 | ✅ checkXp |
| 10 | k0 | rt | Root 检测 | 4 | ✅ checkRoot |
| 11 | N | db | 调试/DB 检测 | 3 | ✅ checkDebug |
| 12 | T | — | 综合环境（fd） | 3 | ✅ checkEnvironment |
| 13 | Q | eml | 模拟器检测 | 8 | ✅ checkEmulator |
| 14 | g0 | qk | 传感器/快启 | 6 | ✅ checkQk |
| 15 | m0 | shua | 刷机/改机 | 3 | ✅ checkShua |
| 16 | q0 | — | 多开/多进程 | 3 | ✅ checkMultiOpen |
| 17 | S | fil | 文件异常 | 22 | ✅ checkFile |
| 18 | P | — | 设备 ID/SOTER/TEE | 45 | ✅ checkDid |
| 19 | R | exe | 可执行/进程 | 5 | ✅ checkExe |
| 20 | U | — | 防作弊 SDK | 5 | ✅ checkAntiCheat |
| 21 | l0 | — | Root 路径 | 3 | ✅ checkRootPath |
| 22 | o0 | — | 其他环境（一） | 3 | ✅ checkOther22 |
| 23 | p0 | — | 其他环境（二） | 3 | ✅ checkOther23 |

## 维度 0：设备基线（K）

| 子键 | 含义 |
|---|---|
| 0 | SDK_INT | ✅ checkBuild |
| 1 | Build.MODEL | ✅ checkSecureKeyboard |
| 2 | Build.MANUFACTURER | ✅ checkLocation |
| 3 | Build.BRAND | ✅ checkIp |
| 4 | Build.PRODUCT | ✅ checkDm |
| 5 | Build.DEVICE | ✅ checkUsb |
| 6 | Build.DISPLAY | ✅ checkVpn |
| 7 | Build.VERSION.RELEASE / SDK | ✅ checkProxy |
| 8 | Build.FINGERPRINT | ✅ checkApi |
| 9 | Build.HARDWARE / BOARD | ✅ checkXp |
| 10 | ABI 列表（SUPPORTED_ABIS） | ✅ checkRoot |

## 维度 1：安全键盘（n0，开关 sk）

| 子键 | 含义 |
|---|---|
| 1 | 安全键盘包（com.samsung.android./…)是否安装 | ✅ checkSecureKeyboard |
| 2 | InputMethodManager 当前输入法名含关键词判定 | ✅ checkLocation |

## 维度 2：定位（Z，开关 lc）

| 子键 | 含义 |
|---|---|
| 1 | GPS provider 是否开启 | ✅ checkSecureKeyboard |
| 2 | network provider 是否开启 | ✅ checkLocation |
| 3 | LocationManager 是否被代理（双开检测） | ✅ checkIp |

## 维度 3：IP（Y，开关 ip）

| 子键 | 含义 |
|---|---|
| 1 | `ip.ipm`：IP 列表（IPv4/IPv6） | ✅ checkSecureKeyboard |
| 2 | `ip.mth`：IP 获取方法（wifi/移动网络） | ✅ checkLocation |

## 维度 4：设备型号/多开（O，开关 dm）

| 子键 | 含义 |
|---|---|
| 1 | Build.MODEL | ✅ checkSecureKeyboard |
| 2 | Build.DEVICE | ✅ checkLocation |
| 3 | Build.BRAND | ✅ checkIp |
| 4 | 多开判定（pn/imei 异常） | ✅ checkDm |
| 5 | 设备名 | ✅ checkUsb |

## 维度 5：USB（t0，开关 usb）

| 子键 | 含义 |
|---|---|
| 1 | USB 调试开关（Settings.Global adb_enabled） | ✅ checkSecureKeyboard |
| 2 | USB 设备列表（UsbManager） | ✅ checkLocation |
| 3 | 充电/连接状态 | ✅ checkIp |

## 维度 6：VPN（u0，开关 vpn）

| 子键 | 含义 |
|---|---|
| 1 | NetworkInterface 含 tun/ppp 判定 | ✅ checkSecureKeyboard |
| 2 | VPN 应用包列表 | ✅ checkLocation |

## 维度 7：代理（e0，开关 pxy）

| 子键 | 含义 |
|---|---|
| 1 | System.getProperty http.proxyHost | ✅ checkSecureKeyboard |
| 2 | http.proxyPort | ✅ checkLocation |
| 3 | ProxySelector/网络代理 | ✅ checkIp |
| 4 | 代理应用包 | ✅ checkDm |

## 维度 8：API 调用检测（J，开关 api）

| 子键 | 含义 |
|---|---|
| 1 | `api.ah`：ah 方法调用结果 | ✅ checkSecureKeyboard |
| 2 | `api.ahdef`：默认方法结果 | ✅ checkLocation |
| 3 | DeviceInfoChecker 结果 | ✅ checkIp |
| 4 | API 反射调用异常 | ✅ checkDm |
| 5 | 隐藏 API 调用 | ✅ checkUsb |
| 6 | 系统 API 签名 | ✅ checkVpn |
| 7 | 类加载器检测 | ✅ checkProxy |
| 8 | 综合 | ✅ checkApi |

## 维度 9：Xposed（v0，开关 xp）

| 子键 | 含义 |
|---|---|
| 1 | Xposed 类加载（de.robv.android.xposed） | ✅ checkSecureKeyboard |
| 2 | XposedBridge 方法反射 | ✅ checkLocation |
| 3 | 调用栈含 xposed | ✅ checkIp |
| 4 | 模块列表 | ✅ checkDm |
| 5 | 综合 | ✅ checkUsb |

## 维度 10：Root（k0，开关 rt）

| 子键 | 含义 |
|---|---|
| 1 | `rt.unm`：RootCheckUtils.j() 等级（0-9） | ✅ checkSecureKeyboard |
| 2 | `rt.pcz`：root 路径命中串 | ✅ checkLocation |
| 3 | Magisk 检测（supath/riru） | ✅ checkIp |
| 4 | su 二进制 | ✅ checkDm |

## 维度 11：调试/DB（N，开关 db）

| 子键 | 含义 |
|---|---|
| 1 | Debug.isDebuggerConnected | ✅ checkSecureKeyboard |
| 2 | TracerPid | ✅ checkLocation |
| 3 | gdb/android_server | ✅ checkIp |

## 维度 12：综合环境（T，fd）

| 子键 | 含义 |
|---|---|
| 1 | fd1/stdout 指向 | ✅ checkSecureKeyboard |
| 2 | `fd.ptsl` 端口列表（27042;27043 → Frida） | ✅ checkLocation |
| 3 | `fd.holland` 开启时 fd2/stderr | ✅ checkIp |

## 维度 13：模拟器（Q，开关 eml）

| 子键 | 含义 |
|---|---|
| 1 | 模拟器判定 | ✅ checkSecureKeyboard |
| 2 | `eml.mmp` 多开/模拟器属性 | ✅ checkLocation |
| 3 | 传感器缺失判定 | ✅ checkIp |
| 4/5 | 特定属性（>0 才写） |
| 6 | `eml.gsts` Google 服务/模拟器特征 | ✅ checkVpn |
| 7 | `eml.sim` SIM：state/operator/name/countryIso/carrierId/carrierName/simSerialNo | ✅ checkProxy |
| 8 | `eml.bld` Build：model/manufacturer/device/brand/deviceName/osName/fingerprint/product/hardware/display | ✅ checkApi |

## 维度 14：传感器/快启（g0，开关 qk）

| 子键 | 含义 |
|---|---|
| 1 | 传感器列表（name/vendor/type/version） | ✅ checkSecureKeyboard |
| 2 | `snsr` 传感器数量 | ✅ checkLocation |
| 3 | 指纹/心率等特定传感器 | ✅ checkIp |
| 4 | 传感器采样数据（zs.m0 的 grs/gra/lt/mgn/prs） | ✅ checkDm |
| 5 | 光线/气压 | ✅ checkUsb |
| 6 | 传感器异常 | ✅ checkVpn |

## 维度 15：刷机/改机（m0，开关 shua）

| 子键 | 含义 |
|---|---|
| 1 | Build 属性异常（FINGERPRINT 不匹配） | ✅ checkSecureKeyboard |
| 2 | ROM 版本对比 | ✅ checkLocation |
| 3 | 系统分区时间 | ✅ checkIp |

## 维度 16：多开/多进程（q0）

| 子键 | 含义 |
|---|---|
| 1 | 进程列表含同包名多进程 | ✅ checkSecureKeyboard |
| 2 | `rt`/`shua` 组合 | ✅ checkLocation |
| 3 | 隔离进程 | ✅ checkIp |

## 维度 17：文件异常（S，开关 fil）

| 子键 | 含义 |
|---|---|
| 1–3 | `aVar.n("0".."2")` 文件异常判定 |
| 4–12 | `aVar.d("0".."8")`（9 项） |
| 13 | nativeLibraryDir / packageCodePath / packageResourcePath | ✅ checkEmulator |
| 14/15 | /system/build.prop 与 sourceDir 的 lastModified |
| 16 | `fil.egl` EGL 上下文 | ✅ checkMultiOpen |
| 17 | `fil.jid` 路径重定向 | ✅ checkFile |
| 18 | `fil.uid` Process.myUid() | ✅ checkDid |
| 20 | `fil.bid` {1:n,2:d} | ✅ checkAntiCheat |
| 21 | `fil.upt` elapsedRealtime | ✅ checkRootPath |
| 22 | `fil.3ts` APK mtime vs lastUpdateTime | ✅ checkOther22 |

## 维度 18：设备 ID/SOTER/TEE（P）

| 子键 | 含义 |
|---|---|
| 0–38 | `did.sys` 39 个系统设备 ID |
| 39 | `did.tee`：CcManager.invokeAsync 131072 → Base64，或 TEE meta |
| 40 | `did.drm` DRM 属性 |
| 41 | `did.drm2` Widevine |
| 42 | `did.soter` SOTER 密钥 |
| 43 | `did.ifaa` IFAA 密钥 |
| 44 | `did.skms` SKMS 指纹 |

## 维度 19：可执行/进程（R，开关 exe）

| 子键 | 含义 |
|---|---|
| 1 | /proc 可执行文件扫描 | ✅ checkSecureKeyboard |
| 2 | 进程 cmdline 异常 | ✅ checkLocation |
| 3 | su/busybox 进程 | ✅ checkIp |
| 4 | 调试进程 | ✅ checkDm |
| 5 | 综合 | ✅ checkUsb |

## 维度 20：防作弊 SDK（U，fzb/lp/sc）

| 子键 | 含义 |
|---|---|
| 1 | `fzb` 防作弊 SDK 包 | ✅ checkSecureKeyboard |
| 2 | `lp` 录屏/直播插件 | ✅ checkLocation |
| 3 | `sc` 投屏/远程控制 | ✅ checkIp |
| 4 | 自动化框架包（stf/scrcpy/minitouch） | ✅ checkDm |
| 5 | 综合 | ✅ checkUsb |

## 维度 21：Root 路径（l0）

| 子键 | 含义 |
|---|---|
| 1 | `rp` Root 路径 | ✅ checkSecureKeyboard |
| 2 | `cl1` cl1 路径 | ✅ checkLocation |
| 3 | `cl2` cl2 路径 | ✅ checkIp |

## 维度 22/23：其他环境（o0/p0）

| 子键 | 含义 |
|---|---|
| 1 | 其他环境特征 1 | ✅ checkSecureKeyboard |
| 2 | 其他环境特征 2 | ✅ checkLocation |
| 3 | 其他环境特征 3 | ✅ checkIp |

> 说明：以上子键含义基于 `zs.a0` 方法结构与已语义化的 `EnvironmentScanTask` 注释整理；
> 部分子键（如维度 22/23）在原实现中为动态探测值，字段含义以原文件对应行注释为准。

## 实现状态汇总（Round 251）

- **24/24 维度全部实现**：`readable/com/jd/security/jdguard/env/EnvironmentScanTask.java`（2,057 行）；
- 每个维度独立 `checkXxx` 方法（24 个）；
- 子键覆盖：维度 0（11）、维度 12（3）、维度 13（8+SIM/Build）、维度 17（22）、
  维度 18（45：did.sys 39 + tee/drm/drm2/soter/ifaa/skms）、维度 20（32）、维度 22/23；
- 统一约定：开关未开 `JNOP`、空 `JEN`、异常 `JEPE`、不适用 `JNOR`；
- 维度 20 使用 `putSwitch` 框架（ValueSupplier + 三态处理）。
