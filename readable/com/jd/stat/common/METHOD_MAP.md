# common 包大文件方法映射对照（原混淆方法 → 语义方法）

> 用于逐行追溯：原文件 obfuscated 方法名 ↔ readable/ 语义化方法名。
> 每张表按原文件行号顺序排列。

## 一、`common.t`（DeviceEnvironmentInfo，2204 行，原 60+ 方法）

| 原方法 | 语义方法 | 说明 |
|---|---|---|
| A() | selinuxStatus() | property_service + selinuxfs 挂载状态 |
| B() | httpProxy() | http.proxyHost:Port |
| C() | romVersion() | 按品牌读 ROM 版本属性 |
| D() | emmcCidFromHost() | /sys/class/mmc_host/mmc1 CID |
| E() | emmcCidFromBlock() | /sys/block/mmcblk0/device/cid（≤60） |
| F() | dataStatFs() | StatFs(Data) |
| G() | systemFeatureClasses() | 13 个系统 API 类存在性位串 |
| H()/I() | hasRootCmd()/hasRootCmdAlt() | a(0)/a(1) root 判定 |
| J() | isExternalStorageMounted() | mounted 判断 |
| K() | mountCheck() | mount 输出含 /system |
| L() | hasSuBinary() | su 路径 + KingRoot 27 路径 |
| M() | emulatorFingerprint() | 模拟器指纹 Pair |
| N() | radioVersion() | Build.getRadioVersion |
| O() | sensorDetails() | 传感器 name|vendor|type|version |
| a(Context,int) | simOperator() | SIM 运营商 |
| b(String) | memInfoValue() | /proc/meminfo 解析 |
| c(String) | getProperty() | System.getProperty |
| d(String) | getProperty()（System.getProperty 语义） | 同 c |
| e()/f(Context) | availableStorage() | StatFs 可用空间 |
| g() | processList() | ps 输出 |
| h() | inputMethods() | 已装输入法 |
| i(Context) | sensorCount() | 传感器数量 |
| j() | batteryTemperature() | MonitorService 温度 |
| k() | bluetoothState() | 蓝牙开关 |
| l() | deviceDescription() | device/model/product/brand/release/display/locale |
| m() | deviceDescriptionNative() | NativeInfo 属性版 |
| n()/o()/p() | procMeminfo()/procMounts()/procCpuinfo() | /proc 文件 |
| q(Context) | screenInteractive() | PowerManager.isInteractive |
| r() | cpuCores() | /sys/devices/system/cpu/cpu[0-9] |
| s() | secondaryDisplays() | 副屏 DisplayInfo ≤2 |
| t(Context) | simState() | TelephonyManager.getSimState |
| u() | securityFlags() | e.a(),e.b() |
| v() | inputDevices()/inputDeviceDetails() | 输入设备列表/明细 |
| w(Context) | totalStorage() | StatFs 总空间 |
| x() | romVersionExtra() | redmi/oneplus/modversion |
| y() | ipAddresses() | IPv4(%ipv4)/IPv6 列表 |
| z() | deviceStateJson() | {"d","f","s"} |
| A(Context) | wifiEnabled() | WiFi 开关 |
| B(Context) | isKeyguardSecure() | 锁屏加密 |
| C(Context) | hasMultitouch() | 多指触控 |
| D(Context) | isWiredHeadsetOn() | 有线耳机 |
| E(Context) | ttsEngines() | TTS 引擎集合 |
| a(Display,String,long,long) | a(...) | 显示器信息 |
| a(String[]) | findBinaryPaths() | 路径存在 |
| a(...)（内部 b） | FileFilter | cpu[0-9] 匹配 |

## 二、`common.w`（ScreenShotListenManager，881 行）

| 原方法 | 语义方法 | 说明 |
|---|---|---|
| A() | wifiEnabled(Context) | WiFi 开关 |
| B(Context) | isKeyguardSecure() | 锁屏密码 |
| C(Context) | hasMultitouch() | 多指触控 |
| D(Context) | isWiredHeadsetOn() | 有线耳机 |
| E(Context) | ttsEngines() | TTS 引擎 |
| F–V | F()–V() 共 16 个 Callable | feature.e 依赖 Provider（闹钟/蓝牙/GPS/录屏/截屏/NFC/亮度/通知/省电/电量/SIM/VPN/附加显示） |
| W() | registerDisplayListener() | 注册 DisplayListener |
| X() | X() | 初始化 SP 状态 |
| Y()/Z() | Y()/Z() | 启动/停止监听 |
| f() | 主线程检查 | Looper 断言 |
| g() | g() | 清空截屏信息 |
| h() | h() | 复位 newDisplay |
| i() | i() | addedNonnullDisplay |
| j() | hasAlarmApp() | 闹钟应用检测 |
| k() | bluetoothState() | 蓝牙 |
| l() | gpsState() | GPS |
| m()/n() | m()/n() | 录屏页面/时间 |
| o() | o() | 最近截屏信息 |
| p() | nfcState() | NFC |
| q() | screenBrightness() | 屏幕亮度 |
| r() | notificationState() | 通知开关 |
| s() | powerSaveMode() | 省电模式 |
| t() | realScreenSize() | 真实屏幕尺寸 |
| u() | remainingBattery() | 剩余电量 |
| v() | v() | 空 |
| w() | w() | 录屏时长 |
| x() | simReadyCount() | SIM READY/LOADED 数 |
| y() | vpnState() | VPN |
| z() | isShotDetectSupported() | 截屏检测支持 |
| b(Activity) | b(Activity) | 页面级注册（SDK34 回调） |
| a(Activity) | a(Activity) | 反注册 |
| a(Display,Activity,long) | a(...) | 写入 addedNonnullDisplay |
| b(String) | b(String) | 录屏事件上报 |
| a(String,String) | a(String,String) | 写 SP |

## 三、`common.d`（AppInfoUtils，1189 行，45 方法）

| 原方法 | 语义方法 | 说明 |
|---|---|---|
| a() | emptyStats() | 空统计（needRefresh） |
| b(Context) | b(Context) | 统计入口（缓存判断） |
| c(Context) | c(Context) | 主包名判定 1/0 |
| d(Context) | （主包环境） | 同 c + 缓存 |
| e() | simProperties() | gsm.* 属性拼接 |
| f() | sdkInt() | SDK_INT |
| g(Context) | g(Context) | (versionName,versionCode) |
| h(Context)/i(Context) | h()/i() | versionName/versionCode |
| j() | j() | sys.* 拼接 |
| k() | k() | root 等级 3 → "1" |
| l(Context) | l(Context) | 安装来源（API26+） |
| m(Context) | m(Context) | 正在安装的包 |
| n(Context) | n(Context) | JMA track 名 |
| o(Context) | o(Context) | 主 App 目录串 |
| p() | p() | root（l.c()） |
| q(Context) | q(Context) | PackageInfo |
| r() | r() | 容器检测 |
| s() | sdkVersion() | "5.8.21" |
| j(Context)（署名） | j(Context) | 签名 SHA-1 |
| m()/n() | m()/n() | 64 位 |
| o() | o() | 隔离进程 |
| p(Context) | p(Context) | 主 App 目录串（mismatch,field,actual） |
| q() | q() | "100".equals(g.c()) |
| r(Context) | r(Context) | 路径重定向 |
| s(Context) | s(Context) | WatchDogService 数 |
| a(Context) | a(Context) | AppStats 构建 |
| a(Context,c)/b(Context,c) | checkMainAppDirs/a(..,c)/b(..,c) | 目录检查 |
| a(int,int) | a(int,int) | SELinux context 表 |
| b(byte[]) | b(byte[]) | SHA-1 |
| a(byte[]) | a(byte[]) | hex |
| b(Map) | b(Map) | 属性扫描 JSON |
| b(Context,String)/a(Context,String) | b()/a() | 签名数组/SHA-1 |
| b() | b() | 包名前缀 |
| c() | c() | 环境 appid 名 |
| d()/h() | d()/h() | 配置 JSON |
| f(Context) | f(Context) | APK 签名 MD5 |
| v(Context) | v(Context) | CREATOR ClassLoader |

## 四、`http.JMAHttpManager`（1042 行，15 内部类）

| 原内部类/方法 | 语义 | 说明 |
|---|---|---|
| 内部类 a | DisposalReportCallback | disposalReport 回调 |
| 内部类 b | buildEnvelope | 请求信封 |
| 内部类 c | （network.f） | 错误回调 |
| 内部类 d/e/f | （NoColor 三件套） | 无 color 处置 |
| 内部类 g/h | EndAiReportCallback | 端 AI 上报 |
| 内部类 i/j | GetInfoCallback | getInfo |
| 内部类 k | TrackConfigCallback | 追迹配置 |
| 内部类 l/m,n/o | network.c/f | 请求/错误 |
| getInstance() | getInstance() | 单例 |
| setHelper/isEnable/sendRequest | 同 | 基础设施 |
| dataReport/endAiReport/endMerge/merge/getConfigMerged | 同 | 上报 |
| bypass/bypassinfo/disposalReport/NoColor | 同 | 风控处置 |
| getInfo/getTrackConfig/ByColor/refreshEndAI | 同 | 配置 |
