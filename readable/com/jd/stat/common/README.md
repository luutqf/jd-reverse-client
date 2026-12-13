<!-- AUTO:package-readme -->
# `com/jd/stat/common` 包导航

> JD Stat 设备环境与工具

| 指标 | 数量 |
|---|---|
| Java 文件 | 52 |
| 语义化 | 52 |
| 结构副本 | 0 |

## 类清单

| 文件 | 类型 | INDEX 登记 |
|---|---|---|
| `AbiInfoProvider.java` | 语义化 | JD Stat `common.y ABI 信息（32/64/abis） |
| `ActivityLifecycleCallbacksDelegate.java` | 语义化 | —  |
| `AndroidIdFallbackReader.java` | 语义化 | JD Stat `common.b **Android ID 兜底**（反射 sNameValueCache / C |
| `AppBaseUtil.java` | 语义化 | JD Stat `common.d`（节选） **App 基础信息**（AppID 映射/版本/安装来源/SIM/安全探测：X |
| `AppInfoUtils.java` | 语义化 | JD Stat `common.d`（1189 行节选） **App/包信息工具**（AppStats/签名/SELinux/安装来源/l |
| `AppLifeObserver.java` | 语义化 | JD Stat `common.e **应用生命周期与传感器观察者**（页面栈/传感器指纹/sid/运动统计） |
| `BasicFileAttributesClassBridge.java` | 语义化 | —  |
| `BatteryVoltageReader.java` | 语义化 | JD Stat `common.f 电池电压读取（μV→V） |
| `CheatAppDetector.java` | 语义化 | JD Stat `common.c **黑产/作弊应用检测**（176 包名黑名单 + JD 协议克隆 + 签名） |
| `ClipboardMonitor.java` | 语义化 | JD Stat `common.g 剪贴板监听（变化计数 clipCount） |
| `ConnectivityUtils.java` | 语义化 | —  |
| `DebugDetect.java` | 语义化 | JD Stat `common.h **调试/注入检测**（TracerPid/gdb/android_server |
| `DeviceEnvProbe.java` | 语义化 | JD Stat `common.o **环境探针**（Frida 端口/进程/so、Houdini、GOT/内联 h |
| `DeviceEnvironmentInfo.java` | 语义化 | JD Stat `common.t`（2204 行节选） **设备环境信息采集**（90+ 方法：Root/模拟器/ROM/存储/传感器/ |
| `DeviceFingerprint.java` | 语义化 | JD Stat `DeviceFingerprint **JD Stat 设备指纹（ATF）**：native Zwz32te + l |
| `DeviceInfoChecker.java` | 语义化 | JD Stat `common.i 设备信息校验（Android ID 来源标记/设备 JSON/鸿蒙判断） |
| `DeviceInfoProvider.java` | 语义化 | JD Stat `common.t`（节选） **设备信息核心**（KingRoot 路径/ROM/CID/CPU/传感器/S |
| `EncryptUtil.java` | 语义化 | EncryptUtil JD Stat JNI；Frida/root/模拟器探测 |
| `FeatureProviderDelegate.java` | 语义化 | —  |
| `FeatureProviderDelegate2.java` | 语义化 | —  |
| `FeatureProviderDelegate3.java` | 语义化 | —  |
| `FeatureProviderDelegate4.java` | 语义化 | —  |
| `FileCheckUtil.java` | 语义化 | JD Stat `common.k **文件/socket 检测**（自动化 socket 位串 + 文件时间指纹  |
| `FirstBootChecker.java` | 语义化 | JD Stat `common.l 首次启动检测（Binder IPackageManager.isFirstBoo |
| `HookDetectUtil.java` | 语义化 | JD Stat `common.o **Hook/Frida 检测**（frida 端口 27042/got/inl |
| `JdgThreadFactory.java` | 语义化 | JD Stat `common.z 线程工厂（name-N/daemon） |
| `JmaValueException.java` | 语义化 | com.jd.stat.common.JmaValueException 取值异常族（EmptyValue/ErrorValue/NoPermission |
| `KernelEnvChecker.java` | 语义化 | JD Stat `common.j 内核/BPF 检查（NoNewPrivs/cpuinfo/uprobes/bpf |
| `LiveAppCollector.java` | 语义化 | JD Stat `common.u 活跃应用采集（≤100 个 → liveApp/count JSON） |
| `LocaleFeatureUtil.java` | 语义化 | JD Stat `common.s 语言属性 + ADB/NFC 特性 |
| `LocationProvider.java` | 语义化 | JD Stat `common.n 定位信息提供者（60s 节流 + Binder + GPS/network 开关 |
| `NativeInfo.java` | 语义化 | NativeInfo 反调试/root/Magisk 探测接口 |
| `PackageInfoGetter.java` | 语义化 | JD Stat `common.q **PackageManager 封装**（正/负缓存、默认短信应用、市场列表、 |
| `PermissionChecker.java` | 语义化 | JD Stat `common.r 权限检查（checkPermission / 低版本兼容） |
| `ProcessCollector.java` | 语义化 | JD Stat `common.u 运行进程采集（processCount/processList，≤100 个） |
| `RootCommandRunner.java` | 语义化 | —  |
| `ScreenCaptureCallbackBridge.java` | 语义化 | —  |
| `ScreenCaptureCallbackTypeCheck.java` | 语义化 | —  |
| `ScreenShotListenManager.java` | 语义化 | JD Stat `common.w`（881 行节选） **截屏/录屏监听 + 设备状态 Provider**（DisplayListe |
| `ScreenshotFileObserver.java` | 语义化 | JD Stat `common.v 截屏文件监听（FileObserver Pictures/DCIM Screen |
| `SensorMotionMonitor.java` | 语义化 | JD Stat `common.e`（661 行节选） **传感器/运动监控**（az/ag/ro/lg 聚合 + Activity 生 |
| `SequenceIdGenerator.java` | 语义化 | —  |
| `SyntheticFeatureProviderS1.java` | 语义化 | JD Stat `common.s1 合成特征提供者（a() → c.b()，lach） |
| `SyntheticLambdaZ0.java` | 语义化 | JD Stat `common.z0 合成 lambda 占位类（无语义） |
| `SystemMonitorService.java` | 语义化 | JD Stat `MonitorService 系统状态监听（飞行模式/亮屏/电池 → AutoReport） |
| `TriTouchUtil.java` | 语义化 | com.jd.stat.common.TriTouchUtil 补登记（第 4 期账目核对）；TriTouchUtil 语义化实现 |
| `UniqueIdManager.java` | 语义化 | —  |
| `UniqueIdProvider.java` | 语义化 | JD Stat `b0 JD Stat UniqueId/JDKey（jidwhzqalpk + Bas |
| `UniqueInfoDetectUtil.java` | 语义化 | JD Stat `common.c0 **设备唯一信息检测**（boot_id/Widevine DRM/fonts/ |
| `UptimeReader.java` | 语义化 | —  |
| `WifiInfoCollector.java` | 语义化 | JD Stat `common.d0 WiFi 信息采集（BSSID→SSID 映射 + 当前连接） |
| `XposedHookHelper.java` | 语义化 | JD Stat `common.e0 **Xposed Hook 枚举**（sHookedMethodCallback |

> 由 `tools/gen_package_readme.py` 自动生成；全量索引见 [INDEX.md](../../../../INDEX.md)。
