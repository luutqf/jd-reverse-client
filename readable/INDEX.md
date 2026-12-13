# 可读化代码索引（Readable Code Index）

> 将 jadx 反编译的混淆代码（`a/b/c` 命名）语义化重写，供阅读与二次分析。

| # | 可读化类 | 原混淆类/方法 | 关键内容 | 依据 |
|---|---|---|---|---|
| 1 | `readable/com/jd/security/jdguard/core/Bridge.java` | `Bridge` | JDG 唯一 Java 入口；101/102/104 功能码；入参语义 | NATIVE.md §10.9–10.23 |
| 2 | `readable/com/jd/stat/common/EncryptUtil.java` | `EncryptUtil` | JD Stat JNI；Frida/root/模拟器探测 | §10.28 |
| 3 | `readable/com/jd/stat/common/NativeInfo.java` | `NativeInfo` | 反调试/root/Magisk 探测接口 | §10.28 |
| 4 | `readable/com/jd/stat/bot/BotDetector.java` | `BotDetector` | 风控事件组装/上报；时间修正 | §10.28 |
| 5 | `readable/com/jingdong/common/login/JDLoginRouter.java` | `JDLoginRouter` | 登录路由动作（A2/登录态/广播） | §登录路由 |
| 6 | `readable/com/jingdong/common/login/LoginConstans.java` | `LoginConstans` | 登录常量分组（登录页 Activity、事件名、运营商） | 同上 |
| 7 | `readable/com/jd/security/jdguard/engine/JdGuardSigner.java` | `os.c` | **101 七元入参组装**、104 加密、103 初始化 | §10.34 |
| 8 | `readable/com/jd/security/jdguard/sign/JdGuardSignPipeline.java` | `hs.a` + `hs.e` | **canonical 构建** + jdgs 头（完整版：排序/转义/body 摘要/CanonicalBuilder） | §10.34/§10.61 |
| 9 | `readable/com/jingdong/jdsdk/network/toolbox/JdGuardHeaderInjector.java` | `HttpSettingTool.doSignUsingJdGuard` | 网络层签名头注入 | §10.34 |
| 10 | `readable/com/jingdong/common/network/encrypt/EncryptHeaderController.java` | `EncryptHeaderController` | 加密/身份头、safe Cookie、jdgs 占位 | §10.34 |
| 11 | `readable/com/jingdong/web/sdk/adapter/DongJdGuardAdapter.java` | `DongJdGuardAdapter` | WebView JDG 加签适配器 | Round 68 |
| 12 | `readable/com/jingdong/web/sdk/utils/DongSigninHelper.java` | `DongSigninHelper` | WebView 加签助手/白名单 | Round 68 |
| 13 | `readable/com/jd/security/jdguard/body/JdgBodyProvider.java` | `qs.m` | 签名请求体提供者接口 | Round 70 |

## 重命名约定

- 类名保持去混淆后的真实名；
- 字段/方法按语义重命名，原混淆名以注释或 `reports/readable_renames.tsv` 保留；
- 注释标注逆向依据（NATIVE.md 章节 / 验证样本编号）。

## 已覆盖链路

```text
Bridge(JDG 入口)
  → os.c / JdGuardSigner(101 入参组装)
  → hs.a+hs.e / JdGuardSignPipeline(canonical 构建)
  → os.a.Z → Bridge.entry(101) (native)
  → HttpSettingTool / JdGuardHeaderInjector(jdgs 头注入)
  → EncryptHeaderController(加密/身份头)
  → DongJdGuardAdapter / DongSigninHelper(WebView 场景)
```

## 补充

| 14 | `readable/com/jingdong/common/network/encrypt/EncryptTool.java` | `EncryptTool` | 参数加密入口（委托 wq.e + MODIFIED_BASE64 + 缓存 + URL 编码） | Round 72 |
| 15 | `readable/com/jd/security/jdguard/device/JdGuardDeviceInfoManager.java` | `ts.b` | JDG 设备信息管理器（STATIC/ENV 采集、VM.Init、uuid/fingerprint） | Round 73 |
| 16 | `readable/com/jd/security/jdguard/device/UmidManager.java` | `ts.c` | UMID 管理器（entry(105) 读取/校验 UMID，即 101 的 sessionKey） | Round 74 |
| 17 | `readable/com/jd/security/jdguard/engine/JdGuardManager.java` | `os.a`（完整版） | JDG 全局管理器：配置同步、eid/UUID/pin/上报器、101/106 入口、各任务周期 | 早期版本→#240；Round 106 |
| 18 | `readable/com/jd/security/jdguard/sdk/JdGuardSdk.java` | `gs.a` | JDG SDK 初始化：加载 libjdg、创建签名器、104 加密、JS 桥 | 早期版本→#242；Round 76 |
| 19 | `readable/com/jd/security/jdguard/body/INTERFACES.md` | `qs.*`（13 个接口） | JDG 接口契约：配置/回调/UMID/签名请求体等 | Round 77 |
| 20 | `readable/com/jd/security/jdguard/handler/UuidProvider.java` | `ls.d` | 设备 UUID 提供者（101 入参 [5]；本地 UUID / 服务端 launchid） | Round 78 |
| 21 | `readable/com/jd/security/jdguard/module/DiUuidProvider.java` | `ks.c` | UUID 提供者的 DI 包装 | 早期版本→#287；Round 78 |
| 22 | `readable/com/jd/security/**`（32 个类） | `com.jd.security.*` | JDG SDK 全包可读化副本（含文件头注释与阅读指引） | Round 79 |
| 23 | `readable/com/jd/stat/**`（294 个类） | `com.jd.stat.{common,bot,security}.*` | JD Stat 风控 SDK 可读化副本（EncryptUtil/NativeInfo/BotDetector/JMA） | Round 80 |
| 24 | `readable/com/jingdong/{jdsdk,common}/network/**`（149 个类） | 网络栈 | 网络层可读化副本（IJDGuardPlugin、HttpSettingTool、加密头） | Round 81 |
| 25 | `readable/com/jingdong/common/login/**`（46 个类） | 登录/账号 | 登录路由、登录工具、回调接口副本 | Round 82 |
| 26 | `readable/com/jingdong/web/**`（127 个类） | WebView/Dong | WebView 包可读化副本（Dong JDG 适配器/加签助手） | Round 84 |
| 27 | `readable/com/jingdong/{jdsdk,common/guard}/**`（237 个类） | JD SDK 核心 + JDG 接入层 | JdSdk/网络/工具与 JDGuardHelper/Initializer 副本 | Round 85 |
| 28 | `readable/com/jingdong/common/deeplinkhelper/**`（128 个类） | DeepLink 路由 | 登录跳转与页面路由副本 | Round 89 |
| 29 | `readable/com/jingdong/common/utils/**`（342 个类） | 通用工具 | 设备/网络/用户/序列化工具副本 | Round 90 |
| 30 | `readable/com/jd/security/jdguard/device/DlbConfigManager.java` | `ts.a` | DLB 账号配置同步：entry(107) 持久化、每账号 jdgs 签名、上报回调 | Round 92 |
| 31 | `readable/com/jd/security/jdguard/sdk/JdGuardSettings.java` | `gs.b` | JDG 初始化配置 + Builder（appKey/picName/secName/beta/事件上报/隐私） | 早期版本→#243；Round 93 |
| 32 | `readable/com/jd/security/jdguard/provider/JdgAdapter.java` | `ps.c` | JDG 适配器基类（appKey/picName/secName 解析、looper/调度器、一次性初始化） | Round 94 |
| 33 | `readable/com/jd/security/jdguard/provider/PeriodicTask.java` | `ps.i` | 周期任务基类（到期判断/调度的初始延迟 2s、周期 5s/时间戳持久化） | Round 95 |
| 34 | `readable/com/jd/security/jdguard/log/CodecUtils.java` | `bt.a` | hex/SHA-256/MD5/gzip/版本比较/UUID 判断等工具 | Round 96 |
| 35 | `readable/com/jd/security/jdguard/log/JdgLog.java` | `bt.b` | JDG 日志（仅 debug/beta 输出） | Round 96 |
| 36 | `readable/com/jd/security/jdguard/log/JdgLooper.java` | `bt.c` + `bt.d` | JDG looper 线程与线程工厂（"jdg-N"） | Round 96 |
| 37 | `readable/com/jd/security/jdguard/scene/JdgDeviceInfoDispatcher.java` | `us.b` | **功能码 102 设备信息命令表**（cmd "0"–"39" 全映射） | Round 97 |
| 38 | `readable/com/jd/security/jdguard/fingerprint/DeviceFingerprintCollector.java` | `at.a` | **101 入参 [1] 设备指纹生成器**（8 类 hwp/hws/hwe/eei/usra/envi/plfm/lcti） | Round 98 |
| 39 | `readable/com/jd/security/jdguard/fingerprint/DeviceFingerprintUtils.java` | `at.c` | 设备指纹辅助取值（字体缩放/pin/语言/时区） | 早期版本→#255；Round 98 |
| 40 | `readable/com/jd/security/jdguard/scene/ScannerConfig.java` | `us.a` | 设备扫描器配置（prefix_plc_/l_ts/s_delay/s_interval/s_sw 键） | 早期版本→#238；Round 99 |
| 41 | `readable/com/jd/security/jdguard/scene/DeviceInfoSwitch.java` | `us.e` | 设备信息采集开关（类别/字段校验，plc JSON） | 早期版本→#258；Round 99 |
| 42 | `readable/com/jd/security/jdguard/scanner/DeviceScanner.java` | `ys.a` | 设备扫描器框架（绑定参数/扫描/缓存/监听器/调度） | 早期版本→#250；Round 99 |
| 43 | `readable/com/jd/security/jdguard/scanner/ScannerParams.java` | `ys.b` | 扫描器参数 + Builder（context/config/deviceInfo/scheduler/type） | 早期版本→#251；Round 100 |
| 44 | `readable/com/jd/security/jdguard/scene/EvaConfigSyncTask.java` | `us.d` | EVA 配置同步任务（plc JSON 分发到各类扫描器配置） | 早期版本→#257；Round 100 |
| 45 | `readable/com/jd/security/jdguard/scene/EnvScannerConfig.java` | `us.c` | ENV 扫描器配置（_u_delay/_u_interval/_u_l_ts 等键） | 早期版本→#239；Round 100 |
| 46 | `readable/com/jd/security/jdguard/provider/JdgStore.java` | `ps.g` | JDG 配置持久化（SharedPreferences "jdgeva"，读写 boolean/long/String） | 早期版本→#220；Round 101 |
| 47 | `readable/com/jd/security/jdguard/net/JdgReportNetty.java` | `vs.a` | JDG 上报网络层（请求任务/重试/下载/端点枚举） | 早期版本→#404；Round 102 |
| 48 | `readable/com/jd/security/jdguard/request/RequestOptions.java` | `xs.f` | 上报请求选项（baseUrl/path/重试/延迟/回调/队列） | Round 102 |
| 49 | `readable/com/jd/security/jdguard/request/ReportRequest.java` | `xs.e` | 上报请求基类（POST 拼接/重试/响应处理） | Round 102 |
| 50 | `readable/com/jd/security/jdguard/env/LoginJumpTracker.java` | `zs.r0` | **登录跳转来源追踪**（mReferrer/最近任务/launchedFromUid → JEN 上报） | 早期版本→#378；Round 103 |
| 51 | `readable/com/jd/security/jdguard/http/HttpClient.java` | `ws.a` | JDG HTTP 客户端（jdgver/appkey 头、POST、200 校验） | Round 104 |
| 52 | `readable/com/jd/security/jdguard/http/HttpHelper.java` | `ws.b` | HTTP 请求辅助（Options/query 拼接/POST 便捷方法） | Round 104 |
| 53 | `readable/com/jd/security/jdguard/log/ProcessUtils.java` | `bt.e` | 进程工具（/proc/pid/cmdline、进程名缓存、主进程判断） | Round 105 |
| 54 | `readable/com/jd/security/jdguard/request/AlertRequest.java` | `xs.a` + `xs.b` | 告警报文请求（dsap.jd.com/alert/report，Authorization） | Round 107 |
| 55 | `readable/com/jd/security/jdguard/request/ConfigRequest.java` | `xs.c` | 配置请求（解密 data、launchid/waiting/202/429 分支） | Round 107 |
| 56 | `readable/com/jd/security/jdguard/request/ConfigOptions.java` | `xs.d` | 配置请求选项（waapdg/config，V1/V3 锚点） | Round 107 |
| 57 | `readable/com/jd/security/jdguard/request/JdgPayloadBuilder.java` | `xs.g` | 上报 payload 字段 1–15 构建器 + 加密 | Round 107 |
| 58 | `readable/com/jd/security/jdguard/request/UmtRequest.java` | `xs.h` | UMT 请求（jrpts 签名头、418 重试） | 早期版本→#290；Round 107 |
| 59 | `readable/com/jd/security/jdguard/request/UmtOptions.java` | `xs.i` | UMT 选项（waapdg/report，v5/l0 字段） | 早期版本→#291；Round 107 |
| 60 | `readable/com/jd/security/jdguard/request/NettyRequest.java` | `xs.j` | 通用 Netty 请求（code==1 成功） | 早期版本→#293；Round 107 |
| 61 | `readable/com/jd/security/jdguard/request/NettyOptions.java` | `xs.k` | Netty 选项（sso.jd.com/appJdst/update） | 早期版本→#292；Round 107 |
| 62 | `readable/com/jd/security/jdguard/request/UpgradeRequest.java` | `xs.l` | 升级请求（202/429 重试、解密 data） | Round 107 |
| 63 | `readable/com/jd/security/jdguard/request/UpgradeOptions.java` | `xs.m` | 升级选项（waapdg/upgrade，V3 锚点） | 早期版本→#294；Round 107 |
| 64 | `readable/com/jd/stat/common/DeviceFingerprint.java` | JD Stat `DeviceFingerprint` | **JD Stat 设备指纹（ATF）**：native Zwz32te + legacy AES/DESede/CRC32 路径 | Round 108 |
| 65 | `readable/com/jd/stat/common/UniqueIdProvider.java` | JD Stat `b0` | JD Stat UniqueId/JDKey（jidwhzqalpk + Base64、双缓存 key、迁移校验） | Round 109 |
| 66 | `readable/com/jd/stat/common/SystemMonitorService.java` | JD Stat `MonitorService` | 系统状态监听（飞行模式/亮屏/电池 → AutoReport） | Round 110 |
| 67 | `readable/com/jd/stat/security/JdStatGlobalContext.java` | JD Stat `security.g` | JD Stat 全局上下文（依赖注入/TrackBaseData 设备标识/配置读取） | Round 111 |
| 68 | `readable/com/jd/security/jdguard/dynamic/JenReportClient.java` | `ns.c` | **JEN 事件上报客户端**（事件/批量错误/meltdown 上报，挂载在 JDG 调度） | 早期版本→#262；Round 112 |
| 69 | `readable/com/jd/security/jdguard/scheduler/DynamicConfigScheduler.java` | `is.a` | 动态配置/升级调度器（UPGRADE/CONFIG 模块、configInterval/configDelay） | 早期版本→#259；Round 113 |
| 70 | `readable/com/jd/security/jdguard/scheduler/SchedulerBootstrap.java` | `is.d` | 调度引导（启动配置调度/JEN/is.c 周期任务） | 早期版本→#260；Round 113 |
| 71 | `readable/com/jd/security/jdguard/scheduler/JdgEventScheduler.java` | `is.c` | **JDG 事件/脚本调度核心**（规则匹配、事件执行、脚本校验、native VM 求值） | 早期版本→#401；Round 114 |
| 72 | `readable/com/jd/security/jdguard/config/JdgModelBase.java` | `js.a` | 事件模型基类 + 4 个枚举（上传策略/执行状态/匹配结果/触发类型） | 早期版本→#264；Round 115 |
| 73 | `readable/com/jd/security/jdguard/config/JdgRequest.java` | `js.c` | 配置/升级请求模型（CONFIG/UPGRADE） | 早期版本→#266；Round 115 |
| 74 | `readable/com/jd/security/jdguard/config/EventLog.java` | `js.d` | 事件日志模型（time/level/code/msg/function/ext） | 早期版本→#267；Round 115 |
| 75 | `readable/com/jd/security/jdguard/config/EventConfig.java` | `js.e` | **事件配置**（名称/触发类型/疲劳度/脚本/签名规则/本地状态） | Round 115 |
| 76 | `readable/com/jd/security/jdguard/config/InvokeRuleConfig.java` | `js.f` | 调用规则配置（时间窗/随机延迟/触发/熔断状态） | 早期版本→#268；Round 115 |
| 77 | `readable/com/jd/security/jdguard/config/ScriptConfig.java` | `js.g` | 脚本配置（版本/OSS/SHA-256/本地落地/持久化） | Round 115 |
| 78 | `readable/com/jd/security/jdguard/module/ConfigModuleBase.java` | `ks.a` | 配置模块基类（子处理器/时间戳/版本/重试状态） | Round 116 |
| 79 | `readable/com/jd/security/jdguard/module/ConfigModule.java` | `ks.b` | **CONFIG 模块**（请求字段/响应处理/版本记录） | Round 116 |
| 80 | `readable/com/jd/security/jdguard/module/UpgradeModule.java` | `ks.d` | **UPGRADE 模块**（busy 重试/脚本与规则更新） | Round 116 |
| 81 | `readable/com/jd/security/jdguard/handler/ConfigHandler.java` | `ls.b` | 配置子处理器标记接口 + 实现清单 | Round 117 |
| 82 | `readable/com/jd/security/jdguard/handler/EventVersionHandler.java` | `ls.a` | 事件版本比较/回滚 | Round 117 |
| 83 | `readable/com/jd/security/jdguard/handler/ScriptVersionHandler.java` | `ls.e` | 脚本版本比较/回滚 | Round 117 |
| 84 | `readable/com/jd/security/jdguard/handler/InvokeConfigHandler.java` | `ls.c` | 调用规则写入 + ID 生成 | Round 117 |
| 85 | `readable/com/jd/security/jdguard/handler/EventConfigHandler.java` | `ls.f` | 事件配置写入 | Round 117 |
| 86 | `readable/com/jd/security/jdguard/handler/ScriptPolicyHandler.java` | `ls.g` | 脚本策略/下载/SHA-256 校验/ONCE 过滤 | Round 117 |
| 87 | `readable/com/jd/security/jdguard/dynamic/ScriptVm.java` | `ns.e` | **脚本 VM 封装**（104 解密 + 版本校验 + 102 "36" 执行） | 早期版本→#272；Round 117 |
| 88 | `readable/com/jd/security/jdguard/dynamic/JenStore.java` | `ns.d` | **JEN 数据存储**（版本化 SharedPreferences、脚本文件目录、回滚/清理/监听） | 早期版本→#402；Round 118 |
| 89 | `readable/com/jd/security/jdguard/config/JdgModelFactory.java` | `js.b` | 模型工厂（前缀 → 事件/脚本/规则模型） | 早期版本→#265；Round 118 |
| 90 | `readable/com/jd/security/jdguard/dynamic/ScriptDownloadQueue.java` | `ns.b` | 脚本下载队列（去重/串行/调度器执行） | 早期版本→#271；Round 119 |
| 91 | `readable/com/jd/security/jdguard/store/INTERFACES.md` | `ms.*`（5 接口） | 模块/事件/上报接口契约 + 调用关系图 | Round 119 |
| 92 | `readable/com/jd/stat/security/JdStatConfigFacade.java` | JD Stat `security.f` | **JD Stat 配置门面**（~80 个开关访问器 + 合并逻辑） | 早期版本→#387；Round 120 |
| 93 | `readable/com/jd/stat/security/CONFIG_KEYS.md` | JD Stat `security.f` | 配置键表（方法 → 键 → 语义，76 项） | 早期版本→#387；Round 120 |
| 94 | `readable/com/jd/stat/security/jma/JMA.java` | JD Stat `JMA` | **JD Stat 主 API（完整版）**（上报/指纹/页面/触摸/来源链/端AI/配置/依赖注入/定位） | Round 121/185 |
| 95 | `readable/com/jd/stat/security/SdkRemoteConfig.java` | JD Stat `security.h` | **远程配置（CCF）加载**（本地缓存/拉取/解密/降级/stagger） | 早期版本→#386；Round 122 |
| 96 | `readable/com/jd/stat/security/jma/send/EventSenderBase.java` | JD Stat `send.a` | **上报载荷基类**（appname/appid/jdkey/body 结构 + 单事件字段） | Round 123 |
| 97 | `readable/com/jd/stat/security/jma/send/SendManager.java` | JD Stat `send.h` | **上报调度门面**（业务/规则/endAi 分派 + 降级） | Round 123 |
| 98 | `readable/com/jd/stat/security/jma/send/SendController.java` | JD Stat `send.g` | **上报频率控制**（FixInfo/AlterInfo 场景级间隔 + 持久化） | Round 124 |
| 99 | `readable/com/jd/stat/security/jma/send/BusinessEventSender.java` | JD Stat `send.b` | **业务事件发送器**（bypass/HTTP 双路径 + 响应处理） | Round 124 |
| 100 | `readable/com/jd/stat/security/jma/send/DeviceDynamicInfoSender.java` | JD Stat `send.d` | **动态信息发送器**（alterationinfo：位置+采集字段+软指纹回写） | Round 125 |
| 101 | `readable/com/jd/stat/security/jma/send/DeviceFixInfoSender.java` | JD Stat `send.e` | **固定信息发送器**（fixedinfo：采集字段+软指纹回写） | Round 125 |
| 102 | `readable/com/jd/stat/security/jma/send/AiReportSender.java` | JD Stat `send.c` | **端 AI 发送器**（endAiReport/endMerge 双路径 + 扩展字段） | Round 126 |
| 103 | `readable/com/jd/stat/security/jma/send/JdStatEndpoints.java` | JD Stat `send.i` | **上报端点表**（blackhole/crisk 域名 + 8 个路径） | Round 126 |
| 104 | `readable/com/jd/stat/security/AtMon.java` | JD Stat `security.a` | **Activity 自动事件监控**（Intent 参数采集 + 规则过滤 + 自动上报） | Round 127 |
| 105 | `readable/com/jd/stat/security/ErrorReportBridge.java` | JD Stat `security.d` | **错误/性能上报桥**（423/424/425 上报到 IJDReport） | Round 127 |
| 106 | `readable/com/jd/stat/security/BypassLaunchConfig.java` | JD Stat `security.e` | bypassLaunchMerge/ccfLaunchDelay 配置（懒加载缓存） | Round 127 |
| 107 | `readable/com/jd/stat/security/SecuritySoftKeyGetter.java` | JD Stat `security.i` | **软指纹（whwswswws）获取器**（getInfo 请求/每日一次/配置/缓存） | Round 128 |
| 108 | `readable/com/jd/stat/security/SecurityInit.java` | JD Stat `SecurityInit` | **SDK 初始化入口**（normalInit/subThreadInit/CCF/appid 校验/初始化事件） | Round 129 |
| 109 | `readable/com/jd/stat/network/JmaThreadPool.java` | JD Stat `network.b` | JD Stat 线程池（core=4/max=∞/JmaThread） | Round 130 |
| 110 | `readable/com/jd/stat/network/NetworkResponse.java` | JD Stat `network.e` | HTTP 响应模型（状态码/字节/头/charset 解码） | Round 130 |
| 111 | `readable/com/jd/stat/network/RetryQueue.java` | JD Stat `network.h` | **重试队列**（retryApi 白名单/retryMaxSize/双队列） | Round 130 |
| 112 | `readable/com/jd/stat/network/HttpRequest.java` | JD Stat `network.c` | **HTTP 请求核心（完整版）**（重试循环/前后台校验/stagger/Cookie/POST-GET/超时9000/HTTPS降级/取消） | Round 131/181 |
| 113 | `readable/com/jd/stat/network/NetworkUtils.java` | JD Stat `network.a` | 网络可用性判断 | Round 132 |
| 114 | `readable/com/jd/stat/network/RequestStatistics.java` | JD Stat `network.d` | 请求统计（总数/失败数/最近失败时间） | Round 132 |
| 115 | `readable/com/jd/stat/network/RetryPolicy.java` | JD Stat `network.g` | 重试策略（异常白/黑名单 + 次数/取消检查） | Round 132 |
| 116 | `readable/com/jd/stat/network/RetryRequest.java` | JD Stat `network.i` | **重试请求模型**（url/method/body/headers/cookie/functionId） | Round 132 |
| 117 | `readable/com/jd/stat/http/JMAHttpManager.java` | JD Stat `JMAHttpManager`（节选） | **HTTP 门面**（9 个端点 API + 请求体结构 + 响应监听器） | Round 133 |
| 118 | `readable/com/jd/stat/common/utils/JdStatLogger.java` | JD Stat `utils.h` | JD Stat 日志（debug/enabled 双开关 + 格式化输出） | Round 134 |
| 119 | `readable/com/jd/stat/common/utils/JdStatPrefs.java` | JD Stat `utils.m` | JD Stat 本地存储（jma_sp_file 读写） | Round 134 |
| 120 | `readable/com/jd/stat/common/utils/CryptoUtils.java` | JD Stat `utils.b` | **自定义加解密算法**（Base64+滚动 XOR+循环移位 key 推导） | Round 134 |
| 121 | `readable/com/jd/stat/common/utils/RepackageDetector.java` | JD Stat `utils.l` | **重打包检测**（IPackageManager Binder 读签名 + 证书 MD5 对比） | Round 135 |
| 122 | `readable/com/jd/stat/common/utils/SimStateIpc.java` | JD Stat `utils.g` | SIM 状态 IPC 读取（ISub/ITelephony transaction） | Round 135 |
| 123 | `readable/com/jd/stat/common/AppLifeObserver.java` | JD Stat `common.e` | **应用生命周期与传感器观察者**（页面栈/传感器指纹/sid/运动统计） | 早期版本→#327；Round 136 |
| 124 | `readable/com/jd/stat/common/ScreenShotListenManager.java` | JD Stat `common.w`（节选） | **截屏/录屏监听**（DisplayListener/ScreenCaptureCallback + ScreenRecord 事件 30 字段） | Round 137 |
| 125 | `readable/com/jd/stat/common/AppBaseUtil.java` | JD Stat `common.d`（节选） | **App 基础信息**（AppID 映射/版本/安装来源/SIM/安全探测：Xposed/Frida/多开/docker） | 早期版本→#372；Round 138 |
| 126 | `readable/com/jd/stat/common/utils/JdStatUtils.java` | JD Stat `utils.o`（节选） | **通用工具集**（MD5/hex/URL编码/命令执行/时间格式化/栈追踪） | Round 139 |
| 127 | `readable/com/jd/stat/common/PackageInfoGetter.java` | JD Stat `common.q` | **PackageManager 封装**（正/负缓存、默认短信应用、市场列表、微信/QQ 检测凯撒-7） | Round 140 |
| 128 | `readable/com/jd/stat/security/hiddenapi/HiddenApiBridge.java` | JD Stat `hiddenapi.a` | 隐藏 API 反射桥（SDK≥29 走 native NativeByPassBridge） | Round 140 |
| 129 | `readable/com/jd/stat/security/jma/feature/FeatureProvider.java` | JD Stat `feature.d` | 特征提供者接口（Object a()） | Round 141 |
| 130 | `readable/com/jd/stat/security/jma/feature/FeatureManager.java` | JD Stat `feature.h` | 特征采集门面（4 组 f/g/o/a） | Round 141 |
| 131 | `readable/com/jd/stat/security/jma/feature/FileFeatureUtils.java` | JD Stat `feature.i` | 文件特征读取（第一行/全文/包含关键字） | Round 141 |
| 132 | `readable/com/jd/stat/security/jma/feature/FeatureRegistry.java` | JD Stat `feature.j` | 特征注册表（29+ 键 → Provider） | Round 141 |
| 133 | `readable/com/jd/stat/security/jma/feature/hookdetect/RootDetectionConstants.java` | JD Stat `hookdetect.a` | Root/Hook 检测常量（su 路径/root 包/Hook 包/系统目录） | 早期版本→#363；Round 142 |
| 134 | `readable/com/jd/stat/security/jma/feature/hookdetect/DetectionResult.java` | JD Stat `hookdetect.c` | 检测结果（结论 + 命中列表） | 早期版本→#364；Round 142 |
| 135 | `readable/com/jd/stat/security/jma/feature/hookdetect/VmClassLoaderFinder.java` | JD Stat `hookdetect.e` | VM 类加载查找器（SDK28–30 VMDebug.getInstancesOfClasses） | Round 142 |
| 136 | `readable/com/jd/stat/security/jma/feature/hookdetect/RootCheckUtils.java` | JD Stat `hookdetect.d` | **Root 检测工具**（su 路径/包/mount/Magisk/SELinux/root 等级） | Round 142 |
| 137 | `readable/com/jd/stat/security/jma/feature/hookdetect/HookCheckUtils.java` | JD Stat `hookdetect.b`（节选） | **Hook/Frida 检测**（maps 扫描/Xposed 包/调用栈/DexClassLoader/Seccomp/hook 等级 0–8） | Round 143 |
| 138 | `readable/com/jd/stat/security/jma/feature/CollectionFieldManager.java` | JD Stat `CollectionFieldManager` | **采集字段管理器**（FIX/ALTER、敏感/依赖字段、脱敏 a/d/e、默认规则） | Round 144 |
| 139 | `readable/com/jd/stat/security/jma/feature/CollectionFieldHandler.java` | JD Stat `CollectionFieldHandler` | **采集字段处理器**（缓存 jma_collect_cache、生产者/处理器链、ARRAY 适配） | Round 144 |
| 140 | `readable/com/jd/stat/rules/BehaviorMonitor.java` | JD Stat `rules.a` | **行为监控器**（触摸点/键盘可见性/事件记录/页面进入退出规则） | Round 145 |
| 141 | `readable/com/jd/stat/rules/RuleModel.java` | JD Stat `rules.d` | **风控规则模型**（eventId/scopeId/pageIds/cltGroups/userBehaviors/disposal） | Round 146 |
| 142 | `readable/com/jd/stat/rules/RuleTypeParser.java` | JD Stat `rules.j` | 规则类型集合工具（数组→不可变 Set） | Round 146 |
| 143 | `readable/com/jd/stat/rules/ContentValuesBuilder.java` | JD Stat `rules.b` | ContentValues 构建工具（k,v 交替参数） | Round 146 |
| 144 | `readable/com/jd/stat/rules/JsEngineBridge.java` | JD Stat `rules.g` | **JS 规则引擎桥**（11 个 JS 函数映射、脚本执行、V8 超时、错误上报） | Round 147 |
| 145 | `readable/com/jd/stat/rules/RuleManager.java` | JD Stat `rules.h`（节选） | **规则管理器**（规则索引/广播触发/事件上报/行为入库 t_eb/页面与WebURL队列） | Round 148 |
| 146 | `readable/com/jd/stat/security/v8/V8Engine.java` | JD Stat `v8.a` | V8 引擎封装（Runtime 创建/执行/关闭、Java 回调注册） | Round 149 |
| 147 | `readable/com/jd/stat/security/v8/V8Callback.java` | JD Stat `v8.b` | V8 Java 回调接口 | Round 149 |
| 148 | `readable/com/jd/stat/security/v8/V8ArrayWrapper.java` | JD Stat `v8.c` | V8Array 反射包装 | Round 149 |
| 149 | `readable/com/jd/stat/security/v8/V8ObjectWrapper.java` | JD Stat `v8.d` | V8Object 反射包装 | Round 149 |
| 150 | `readable/com/jd/stat/dlc/JmadlcBridge.java` | JD Stat `dlc.IJMADlcBridge` | DLC（digzst）桥接口 | Round 150 |
| 151 | `readable/com/jd/stat/dlc/DlcBridgeManager.java` | JD Stat `dlc.a` | DLC 桥管理器（注入/转发/默认值） | Round 150 |
| 152 | `readable/com/jd/stat/security/jma/feature/EdgeAiInvoker.java` | JD Stat `feature.l` | **边缘 AI 调用器**（JDEdgeAI/inputEventDataByScene，5s 超时） | Round 150 |
| 153 | `readable/com/jd/stat/common/DeviceInfoProvider.java` | JD Stat `common.t`（节选） | **设备信息核心**（KingRoot 路径/ROM/CID/CPU/传感器/SIM/模拟器/seccomp） | 早期版本→#369；Round 151 |
| 154 | `readable/com/jd/stat/common/XposedHookHelper.java` | JD Stat `common.e0` | **Xposed Hook 枚举**（sHookedMethodCallbacks/methodCache → 类#方法） | Round 152 |
| 155 | `readable/com/jd/stat/common/DeviceEnvProbe.java` | JD Stat `common.o` | **环境探针**（Frida 端口/进程/so、Houdini、GOT/内联 hook） | 早期版本→#331；Round 152 |
| 156 | `readable/com/jd/stat/common/process/ProcessScanCallback.java` | JD Stat `process.a$a` | 进程/maps 扫描回调接口 | Round 153 |
| 157 | `readable/com/jd/stat/common/process/MapsScanner.java` | JD Stat `process.a` | **maps 扫描器**（第三方 .so 枚举 + 探针逐行匹配） | Round 153 |
| 158 | `readable/com/jd/stat/common/process/RunningAppCollector.java` | JD Stat `process.b` | **运行 App 采集**（/proc/*/cmdline 扫描、label 缓存） | Round 153 |
| 159 | `readable/com/jd/stat/common/process/ProcFile.java` | JD Stat `process.ProcFile` | /proc 文件包装（Parcelable + 全文缓存） | Round 153 |
| 160 | `readable/com/jd/stat/common/process/ProcessStat.java` | JD Stat `process.Stat` | /proc/pid/stat 解析（进程名 + 运行 CPU 核） | Round 154 |
| 161 | `readable/com/jd/stat/common/process/ProcessStatm.java` | JD Stat `process.Statm` | /proc/pid/statm 解析（内存页字段） | Round 154 |
| 162 | `readable/com/jd/stat/common/process/ProcessStatus.java` | JD Stat `process.Status` | /proc/pid/status 解析（Key:Value，Uid） | Round 154 |
| 163 | `readable/com/jd/stat/common/process/ControlGroup.java` | JD Stat `process.ControlGroup` | 单个 cgroup 控制器（id:subsystems:path） | Round 154 |
| 164 | `readable/com/jd/stat/common/process/ProcessCgroup.java` | JD Stat `process.Cgroup` | /proc/pid/cgroup 解析（按子系统查找） | Round 154 |
| 165 | `readable/com/jd/stat/common/process/LiveProcessModel.java` | JD Stat `process.LiveProcessModel` | 运行进程模型（pid/进程名/cgroup/stat/status） | Round 155 |
| 166 | `readable/com/jd/stat/common/process/LiveAppModel.java` | JD Stat `process.LiveAppModel` | 运行 App 模型（前台判定/UID/包名/包名校验） | Round 155 |
| 167 | `readable/com/jd/stat/network/TlsCertificateUtil.java` | JD Stat `network.j` | **TLS 证书监控**（证书链截获/变更检测/定期 alterReport 探测） | Round 156 |
| 168 | `readable/com/jd/stat/network/NetworkException.java` | JD Stat `network.NetworkException` | 网络异常（错误码/请求/响应/上报 JSON） | Round 156 |
| 169 | `readable/com/jd/stat/security/jma/feature/JsNativeInvoker.java` | JD Stat `feature.m` | **JS→native 调用器**（6 个方法：文件/属性/命令探测） | Round 157 |
| 170 | `readable/com/jingdong/common/login/LoginConstants.java` | JD Login `LoginConstans` | **登录常量总表**（运营商凭据/登录事件/上次登录方式/路由/SPM） | Round 158 |
| 171 | `readable/com/jingdong/common/login/JDLoginRouter.java` | JD Login `JDLoginRouter` | **登录路由桥**（hasLogin/getA2/needLoginCheckA2/登录广播/登录方式） | Round 158 |
| 172 | `readable/com/jingdong/common/login/LoginReportUtil.java` | JD Login `LoginReportUtil` | **登录埋点上报**（JdLoginAttempt 状态机/bizId 410/486/异常上报 709/999） | Round 159 |
| 173 | `readable/com/jingdong/common/login/LoginUserBase.java` | JD Login `LoginUserBase`（1077 行节选） | **登录态核心**（saveInfoAfterLogin/logoutOnCode3/logoutOnlineInfo/登录广播） | Round 160 |
| 174 | `readable/com/jingdong/common/login/WebLoginUtil.java` | JD Login `WebLoginUtil`（521 行节选） | **H5 Web 登录**（4 代理注入/refreshWebCookie/clearWebCookie/sendGetA4） | Round 161 |
| 175 | `readable/com/jingdong/common/login/WebReqCookieUtil.java` | JD Login `WebReqCookieUtil`（415 行） | **Web Cookie 请求/清理**（场景 1/3/4/5、线程池切换、initCookie 事件） | Round 162 |
| 176 | `readable/com/jingdong/common/login/MobileLoginUtil.java` | JD Login `MobileLoginUtil`（699 行节选） | **手机号一键登录**（运营商判定/数据网络/SIM 状态/授权码获取） | 早期版本→#407；Round 163 |
| 177 | `readable/com/jingdong/common/login/CCFLoginUtil.java` | JD Login `CCFLoginUtil`（593 行节选） | **登录配置开关总表**（30+ JDLogin 开关/默认值/JSON vs MobileConfig） | 早期版本→#405；Round 164 |
| 178 | `readable/com/jingdong/common/login/LoginConfigration.java` | JD Login `LoginConfigration` | 编译期登录配置（forceLogin/launchCommonLogin meta-data） | Round 165 |
| 179 | `readable/com/jingdong/common/login/WebReqLoginTokenUtil.java` | JD Login `WebReqLoginTokenUtil` | Web 登录 Token 开关（initClearWebCookie/initCookie-newSwitch/wb-token/ptLoginStartup） | Round 165 |
| 180 | `readable/com/jingdong/common/login/LoginCrytoUtil.java` | JD Login `LoginCrytoUtil` | 登录加密工具（Android ID 种子 / MD5 shName） | Round 165 |
| 181 | `readable/com/jingdong/common/login/DeviceFingerUtil.java` | JD Login `DeviceFingerUtil` | 设备指纹（devicefinger + jmafinger 合并 JSON） | Round 165 |
| 182 | `readable/com/jingdong/common/login/LoginEvent.java` | JD Login `LoginEvent` | 登录 EventBus 事件类型表（11 种） | Round 165 |
| 183 | `readable/com/jingdong/common/login/LoginUserTemp.java` | JD Login `LoginUserTemp` | ILoginUserTemp 适配器（委托 LoginUserHelper/LoginUserBase） | Round 165 |
| 184 | `readable/com/jingdong/common/login/LoginLanguageUtil.java` | JD Login `LoginLanguageUtil` | 登录多语言（H5 eng/chs/cht、验证码 en/zh/zh-HK） | Round 165 |
| 185 | `readable/com/jingdong/common/login/LoginUserHelper.java` | JD Login `LoginUserHelper` | **登录执行器**（executeLoginRunnable/startLoginActivity/afterSuccess） | 早期版本→#224；Round 166 |
| 186 | `readable/com/jingdong/common/login/SafetyManager.java` | JD Login `SafetyManager` | **登录安全存储**（加密 SP + getCookies 拼接 pin/wskey/指纹/风控token） | Round 166 |
| 187 | `readable/com/jingdong/common/login/SPUtil.java` | JD Login `SPUtil` | 首单追踪（deeplink firstorderFlag → TrackOrder） | Round 166 |
| 188 | `readable/com/jingdong/common/login/LoginObserverManager.java` | JD Login `LoginObserverManager` | 登录观察者管理（register/notifyLoginSuccess/unRegister 取消） | Round 167 |
| 189 | `readable/com/jingdong/common/login/RegistObserverManager.java` | JD Login `RegistObserverManager` | 注册观察者管理（register/notifyRegistSuccess/unRegister 取消） | Round 167 |
| 190 | `readable/com/jingdong/common/login/ReadySwitchLoginUtil.java` | JD Login `ReadySwitchLoginUtil` | 切换账号前清理（web cookie/消息解绑/登录计数） | Round 167 |
| 191 | `readable/com/jingdong/common/login/DialogLoginUtil.java` | JD Login `DialogLoginUtil` | 弹窗登录（代理动态加载 + DeepLink 降级 + JMA 场景上报） | Round 167 |
| 192 | `readable/com/jingdong/common/login/BusinessRegistObserverManager.java` | JD Login `BusinessRegistObserverManager` | 业务注册观察者（success/fail/cancel/按 tag 移除） | Round 168 |
| 193 | `readable/com/jingdong/common/login/FaceLoginHelper.java` | JD Login `FaceLoginHelper` | 人脸登录辅助（16.2.0 全部废弃空实现） | Round 168 |
| 194 | `readable/com/jingdong/common/login/JDAuthLoginUtil.java` | JD Login `JDAuthLoginUtil` | 第三方 token 登录（deeplink + 广播 com.jd.jdloginreceiver） | Round 168 |
| 195 | `readable/com/jingdong/common/login/LoginParamsManager.java` | JD Login `LoginParamsManager` | 登录参数载体（4 构造 + closeRes 释放） | Round 168 |
| 196 | `readable/com/jingdong/common/login/LoginLocationUtil.java` | JD Login `LoginLocationUtil` | 登录定位（JDLocation 缓存 businessId 26ba26b5…） | Round 168 |
| 197 | `readable/com/jingdong/common/login/LoginRouterSetting.java` | JD Login `LoginRouterSetting` | 登录 Router 注册任务（JDRouterConfig.register） | Round 168 |
| 198 | `readable/com/jd/security/jdguard/env/EnvironmentScanTask.java` | JDG `zs.a0`（4592 行节选） | **EVA 环境扫描任务**（24 维度映射 + 维度 12/18 完整实现 + 分发/上报/ART 注入） | Round 169/173 |
| 199 | `readable/com/jd/stat/common/DeviceInfoChecker.java` | JD Stat `common.i` | 设备信息校验（Android ID 来源标记/设备 JSON/鸿蒙判断） | Round 170 |
| 200 | `readable/com/jd/stat/common/FirstBootChecker.java` | JD Stat `common.l` | 首次启动检测（Binder IPackageManager.isFirstBoot） | Round 170 |
| 201 | `readable/com/jd/stat/common/FileCheckUtil.java` | JD Stat `common.k` | 文件检查工具（socket 扫描/文件时间/系统指纹） | Round 170 |
| 202 | `readable/com/jd/stat/security/jma/feature/FeatureGroupO.java` | JD Stat `feature.o` | 特征组 O（appList/appCount 占位 + processList） | Round 170 |
| 203 | `readable/com/jd/stat/security/jma/feature/TeeFingerprintCollector.java` | JD Stat `feature.n` | **TEE 指纹采集**（CC invokeAsync 196608 / Tee_Invoke/Tee_Init 上报） | 早期版本→#396；Round 170 |
| 204 | `readable/com/jd/stat/common/ProcessCollector.java` | JD Stat `common.u` | 运行进程采集（processCount/processList，≤100 个） | 早期版本→#355；Round 171 |
| 205 | `readable/com/jd/stat/common/AndroidIdFallbackReader.java` | JD Stat `common.b` | **Android ID 兜底**（反射 sNameValueCache / ContentResolver.call / Binder 直调 CALL_TRANSACTION） | Round 171 |
| 206 | `readable/com/jd/stat/security/jma/feature/FeatureGroupBase.java` | JD Stat `feature.k` | 特征组接口（采集/合并） | Round 171 |
| 207 | `readable/com/jd/stat/security/jma/feature/FeatureGroupAdapter.java` | JD Stat `feature.b` | 特征组抽象适配器（组标识字段） | Round 171 |
| 208 | `readable/com/jd/stat/common/PermissionChecker.java` | JD Stat `common.r` | 权限检查（checkPermission / 低版本兼容） | Round 172 |
| 209 | `readable/com/jd/stat/common/LocaleFeatureUtil.java` | JD Stat `common.s` | 语言属性 + ADB/NFC 特性 | Round 172 |
| 210 | `readable/com/jd/stat/common/ClipboardMonitor.java` | JD Stat `common.g` | 剪贴板监听（变化计数 clipCount） | Round 172 |
| 211 | `readable/com/jd/stat/common/AbiInfoProvider.java` | JD Stat `common.y` | ABI 信息（32/64/abis） | Round 172 |
| 212 | `readable/com/jd/stat/common/KernelEnvChecker.java` | JD Stat `common.j` | 内核/BPF 检查（NoNewPrivs/cpuinfo/uprobes/bpf mount） | Round 172 |
| 213 | `readable/com/jd/stat/common/ScreenshotFileObserver.java` | JD Stat `common.v` | 截屏文件监听（FileObserver Pictures/DCIM Screenshots） | Round 172 |
| 214 | `readable/com/jd/stat/common/SyntheticLambdaZ0.java` | JD Stat `common.z0` | 合成 lambda 占位类（无语义） | Round 172 |
| 215 | `readable/com/jd/stat/common/SyntheticFeatureProviderS1.java` | JD Stat `common.s1` | 合成特征提供者（a() → c.b()，lach） | Round 172 |
| 216 | `readable/com/jd/security/jdguard/env/EnvScanUtils.java` | JDG `zs.k`（1690 行节选） | **JDG 环境扫描工具集**（40+ 方法：OAID/无障碍/KeyAttestation/代理/Xposed/WebSocket/电量） | Round 178 |
| 217 | `readable/com/jd/security/jdguard/env/TouchEventSampler.java` | JDG `zs.f0` | 触摸事件采样器 TRIT（概率采样/环形缓冲/15 字段） | Round 179 |
| 218 | `readable/com/jd/security/jdguard/env/CrsCollector.java` | JDG `zs.e` | CRS 统一采集器（信号键并发采集/缓存/定时上报） | 早期版本→#409；Round 179 |
| 219 | `readable/com/jd/security/jdguard/provider/PeriodicTask.java` | JDG `ps.i`（同 #33，Round 180 完整重写） | **周期任务基类**（scheduleAtFixedRate/间隔控制/时间戳持久化/跳过判定） | Round 95/180 |
| 220 | `readable/com/jd/security/jdguard/provider/EvalPrefs.java` | JDG `ps.g`（同 #46 JdgStore，Round 180 重写） | EVA 配置存储（SharedPreferences "jdgeva"） | Round 101/180 |
| 221 | `readable/com/jd/stat/security/jma/feature/DeviceFeatureGroup.java` | JD Stat `feature.g`（1084 行节选） | **设备特征总表**（162+ 字段：系统/硬件/网络/标识/安全/JDG 专项） | Round 182 |
| 222 | `readable/com/jd/stat/security/jma/feature/DeviceDynamicFeatureGroup.java` | JD Stat `feature.f`（780 行节选） | **设备动态特征组**（113 项注册：网络/电量/多开/缓存/Alter 通信） | Round 183 |
| 223 | `readable/com/jingdong/jdsdk/login/ILoginUserTemp.java` | JD SDK `ILoginUserTemp` | jdsdk 登录依赖接口（executeLoginRunnable/hasLogin/logoutOnCode3） | Round 184 |
| 224 | `readable/com/jingdong/jdsdk/login/LoginUserHelper.java` | JD SDK `LoginUserHelper` | jdsdk 登录助手（单例 + LoginUserTemp 实现） | Round 184 |
| 225 | `readable/com/jd/stat/network/ExceptionCodes.java` | JD Stat `network.ExceptionEnum` | 网络异常码表（-1001…-1006/-1200） | Round 184 |
| 226 | `readable/com/jd/stat/network/SyntheticCastUtil.java` | JD Stat `network.l` | 合成类型转换（X509ExtendedTrustManager） | Round 184 |
| 227 | `readable/com/jd/stat/security/CollectRule.java` | JD Stat `security.c` | **采集规则**（fix/alter/依赖键/间隔/优先级 JSON 解析） | Round 186 |
| 228 | `readable/com/jd/stat/security/TrackConfigManager.java` | JD Stat `security.j` | 追迹配置管理（本地缓存/远端拉取/应用） | Round 186 |
| 229 | `readable/com/jd/stat/security/BridgeCall.java` | JD Stat `security.b` | 桥调用工具（i.b(ctx).a(true,cb)） | Round 186 |
| 230 | `readable/com/jd/stat/security/PrivacyHelper.java` | JD Stat `PrivacyHelper` | 隐私协议状态接口 | Round 186 |
| 231 | `readable/com/jd/stat/security/InfoCollectConstants.java` | JD Stat `InfoCollectConstants` | 采集常量（DEFAULT/LOCATION） | Round 186 |
| 232 | `readable/com/jd/stat/security/DataHelper.java` | JD Stat `DataHelper` | 额外数据提供者接口 | Round 186 |
| 233 | `readable/com/jd/stat/security/IJDReport.java` | JD Stat `IJDReport` | JDReport 埋点桥接口 | Round 186 |
| 234 | `readable/com/jd/stat/security/IJDRiskHandle.java` | JD Stat `IJDRiskHandle` | 风控处置桥接口 | Round 186 |
| 235 | `readable/com/jd/stat/security/WSKeyHelper.java` | JD Stat `WSKeyHelper` | WSKey 提供者（eid/pin/wsKey） | Round 186 |
| 236 | `readable/com/jd/stat/security/ICcManager.java` | JD Stat `ICcManager` | CC 安全 SDK 管理器（TEE meta/命令/初始化） | Round 186 |
| 237 | `readable/com/jd/stat/security/IJDRouter.java` | JD Stat `IJDRouter` | JDRouter 跳转桥接口 | Round 186 |
| 238 | `readable/com/jd/security/jdguard/scene/SceneConfigBase.java` | JDG `us.a` | **场景配置基类**（scene_plc/_l_ts/_s_delay/_s_interval/_s_sw） | Round 187 |
| 239 | `readable/com/jd/security/jdguard/scene/SceneConfig.java` | JDG `us.c` | **场景上传配置**（u_delay/u_interval/plc 策略/开关组合判断） | Round 187 |
| 240 | `readable/com/jd/security/jdguard/engine/EvaEngineContext.java` | JDG `os.a` | **EVA 引擎上下文**（动态配置 Map/开关/周期调度/子任务 r() 联动） | Round 188 |
| 241 | `readable/com/jd/security/jdguard/engine/EvaCallbackBridge.java` | JDG `os.c` | **EVA 回调桥**（Bridge.entry 101/103/104/106 + CC 131328/131584 + 事件回调） | 早期版本→#403；Round 189 |
| 242 | `readable/com/jd/security/jdguard/sdk/JdGuardInitializer.java` | JDG `gs.a` | **JDG 初始化门面**（init/自检/签名/页面追踪/触摸采样） | Round 190 |
| 243 | `readable/com/jd/security/jdguard/sdk/JdGuardConfig.java` | JDG `gs.b` | **JDG 配置 Builder**（appKey/channel/secret/开关/4 接口） | Round 190 |
| 244 | `readable/com/jd/security/jdguard/stat/EvaStage.java` | JDG `ss.a` | EVA 阶段枚举（init/sign/eid/eva/env） | Round 191 |
| 245 | `readable/com/jd/security/jdguard/stat/EvaEventStat.java` | JDG `ss.b` | EVA 事件统计（code/duration/subCode） | Round 191 |
| 246 | `readable/com/jd/security/jdguard/stat/EvaCallbackReporter.java` | JDG `ss.g` | **EVA 回调上报器**（错误过滤/采样/-3111 限流/os.a.e0 上报） | Round 191 |
| 247 | `readable/com/jd/security/jdguard/provider/ChainedValueProvider.java` | JDG `ps.e` | **链式取值提供者**（provider 链 + 异步通知） | Round 192 |
| 248 | `readable/com/jd/security/jdguard/provider/DeviceUuidProvider.java` | JDG `ps.f` | 设备 UUID 链（4 来源 + 随机兜底） | Round 192 |
| 249 | `readable/com/jd/security/jdguard/provider/JdgEncryptor.java` | JDG `ps.j` | JDG 加密（Bridge 104 type1 key"2"） | Round 192 |
| 250 | `readable/com/jd/security/jdguard/scanner/ScannerTaskBase.java` | JDG `ys.a` | **扫描任务基类**（绑定上下文/防并发扫描/结果回调/跳过判定） | Round 193 |
| 251 | `readable/com/jd/security/jdguard/scanner/ScannerContext.java` | JDG `ys.b` | 扫描上下文 Builder（params/context/deviceInfo/uuid/executor/type/tag） | Round 193 |
| 252 | `readable/com/jd/security/jdguard/scanner/SvrtkManager.java` | JDG `ys.c` | **SVRTK 服务端 token 管理器**（单例；a(JSONObject) 读 svrtk→f/g 写清；b/h 查询；native Bridge 109）——原误标「扫描器注册表」 | Round 193；Round 364 修正 |
| 253 | `readable/com/jd/security/jdguard/scene/JdgDeviceInfoDispatcher.java` | JDG `us.b` | **设备信息分发器**（qs.a 全实现 → Bridge.entry 102 命令码表） | Round 194 |
| 254 | `readable/com/jd/security/jdguard/fingerprint/DeviceContextInfo.java` | JDG `at.b` | 设备上下文（fontScale/语言/时区） | Round 194 |
| 255 | `readable/com/jd/security/jdguard/fingerprint/DeviceInfoAccess.java` | JDG `at.c` | 设备信息兜底访问（fontScale/PIN/语言/时区） | Round 194 |
| 256 | `readable/com/jd/security/jdguard/fingerprint/BluetoothChecker.java` | JDG `at.d` | 蓝牙状态检测（权限 + BaseInfo.isBluetoothEnabled） | Round 194 |
| 257 | `readable/com/jd/security/jdguard/scene/SceneConfigManager.java` | JDG `us.d` | **场景配置管理器**（EVA plc 拉取/分发/周期/按类型创建配置） | Round 195 |
| 258 | `readable/com/jd/security/jdguard/scene/StatisSceneConfig.java` | JDG `us.e` | STATIC 场景配置（默认 10min / n/m/k/l 策略判断） | Round 195 |
| 259 | `readable/com/jd/security/jdguard/scheduler/DynamicConfigTask.java` | JDG `is.a` | **动态配置任务**（UPGRADE/CONFIG 模块拉取/MMKV/周期） | Round 196 |
| 260 | `readable/com/jd/security/jdguard/scheduler/DynamicConfigLauncher.java` | JDG `is.d` | 动态配置启动器（一次性启动任务链） | Round 196 |
| 261 | `readable/com/jd/security/jdguard/scheduler/DynamicConfigExecutor.java` | JDG `is.c`（745 行节选） | **动态配置执行器**（event_config_* 加载/EXTERNAL 执行/180s 清理） | Round 196 |
| 262 | `readable/com/jd/security/jdguard/dynamic/DynamicReportTask.java` | JDG `ns.c` | **动态上报任务**（错误批量上报/事件结果/meltdown） | Round 197 |
| 263 | `readable/com/jd/security/jdguard/dynamic/DynamicEventStore.java` | JDG `ns.d`（477 行节选） | **动态事件存储**（SP jdg_event_control_store_configs + 脚本目录 + 版本管理） | Round 197 |
| 264 | `readable/com/jd/security/jdguard/config/DynamicConfigBase.java` | JDG `js.a` | 动态配置基类（id/local + 4 组枚举） | Round 198 |
| 265 | `readable/com/jd/security/jdguard/config/ConfigFactory.java` | JDG `js.b` | 配置工厂（前缀 → e/g/f） | Round 198 |
| 266 | `readable/com/jd/security/jdguard/config/ConfigRequest.java` | JDG `js.c` | 配置请求（CONFIG/UPGRADE + body） | Round 198 |
| 267 | `readable/com/jd/security/jdguard/config/ConfigLog.java` | JDG `js.d` | 配置日志（time/level/code/msg/function/ext） | Round 198 |
| 268 | `readable/com/jd/security/jdguard/config/InvokeConfig.java` | JDG `js.f` | invoke 配置（start/end/ext/upload/invoked/melting/randomSeconds） | Round 198 |
| 269 | `readable/com/jd/security/jdguard/config/ScriptConfig.java` | JDG `js.g` | 脚本配置（version/ruleName/encryptedBin*/localBin/isSave） | Round 198 |
| 270 | `readable/com/jd/security/jdguard/config/EventConfig.java` | JDG `js.e` | **事件配置**（version/eventName/triggerType/fatigueLevel/timeout/randomDelay/local 状态） | Round 199 |
| 271 | `readable/com/jd/security/jdguard/dynamic/DownloadTaskQueue.java` | JDG `ns.b` | 下载任务队列（去重键 url+path，单例） | Round 199 |
| 272 | `readable/com/jd/security/jdguard/dynamic/FpsVmChecker.java` | JDG `ns.e` | FPS/VM 版本校验（Bridge 102 cmd 36，错误 -1803） | Round 199 |
| 273 | `readable/com/jd/security/jdguard/sign/SignRequestBase.java` | JDG `hs.b` | 签名请求基类（方法/URI/Path/签名字段） | Round 200 |
| 274 | `readable/com/jd/security/jdguard/log/JdgLogger.java` | JDG `bt.f` | JDG 日志器（debug/error + 4000 字符分片） | Round 200 |
| 275 | `readable/com/jd/security/jdguard/store/ConfigModule.java` | JDG `ms.a` | 动态配置模块接口 | Round 200 |
| 276 | `readable/com/jd/security/jdguard/store/ConfigStoreListener.java` | JDG `ms.b` | 配置存储监听接口 | Round 200 |
| 277 | `readable/com/jd/security/jdguard/store/ConfigErrorReporter.java` | JDG `ms.c` | 配置错误上报接口 | Round 200 |
| 278 | `readable/com/jd/security/jdguard/store/EventHandler.java` | JDG `ms.d` | 事件处理器接口 | Round 200 |
| 279 | `readable/com/jd/security/jdguard/store/EventHandlerWithVersion.java` | JDG `ms.e` | 带版本事件处理器接口 | Round 200 |
| 280 | `readable/com/jd/security/jdguard/uuid/ValueProvider.java` | JDG `rs.a` | 取值提供者接口（get/set） | Round 201 |
| 281 | `readable/com/jd/security/jdguard/uuid/NativeUuidProviderA.java` | JDG `rs.b` | 原生 UUID 提供者 A（Bridge 108 cmd 3/2） | Round 201 |
| 282 | `readable/com/jd/security/jdguard/uuid/JidPropertyProvider.java` | JDG `rs.c` | JID 系统属性提供者（System.getProperty("jid")） | Round 201 |
| 283 | `readable/com/jd/security/jdguard/uuid/NativeUuidProviderB.java` | JDG `rs.d` | 原生 UUID 提供者 B（Bridge 108 cmd 1/0） | Round 201 |
| 284 | `readable/com/jd/security/jdguard/uuid/FileUuidProvider.java` | JDG `rs.e` | 文件 UUID 提供者（外部存储 /.mmt/.ddd） | Round 201 |
| 285 | `readable/com/jd/security/jdguard/module/ConfigModuleBase.java` | JDG `ks.a` | **配置模块基类**（处理器列表/版本键/时间戳/间隔） | Round 202 |
| 286 | `readable/com/jd/security/jdguard/module/ConfigModule.java` | JDG `ks.b` | **CONFIG 模块**（请求体/4 处理器分发/apply/cver） | Round 202 |
| 287 | `readable/com/jd/security/jdguard/module/UuidProviderAdapter.java` | JDG `ks.c` | UUID 适配器（qs.g → ls.d launchid/版本） | Round 202 |
| 288 | `readable/com/jd/security/jdguard/module/UpgradeModule.java` | JDG `ks.d` | **UPGRADE 模块**（busy 重试/脚本+模块升级） | Round 202 |
| 289 | `readable/com/jd/security/jdguard/net/EvaNetClient.java` | JDG `vs.a`（376 行节选） | **EVA 网络客户端**（alert/JSON 上报/请求任务/重试/下载/EvaDataType） | Round 203 |
| 290 | `readable/com/jd/security/jdguard/request/UmtV5Request.java` | JDG `xs.h` | UMT v5 上报请求（jrpts g0 签名/418 重试） | Round 204 |
| 291 | `readable/com/jd/security/jdguard/request/V5ReportRequest.java` | JDG `xs.i` | v5 上报请求体（field 12 v5/v1、16 l0） | Round 204 |
| 292 | `readable/com/jd/security/jdguard/request/SsoUpdateRequest.java` | JDG `xs.k` | SSO 更新请求（/appJdst/update，sso.jd.com，retry） | Round 204 |
| 293 | `readable/com/jd/security/jdguard/request/UpdateRequest.java` | JDG `xs.j` | SSO 更新封装（code==1 成功） | Round 204 |
| 294 | `readable/com/jd/security/jdguard/request/UpgradeRequestV3.java` | JDG `xs.m` | v3 升级请求体（field 12 v3、13=1） | Round 204 |
| 295 | `readable/com/jd/security/jdguard/request/UpgradeRequest.java` | JDG `xs.l` | 升级请求封装（data 解密/202/429/200） | Round 204 |
| 296 | `readable/com/jd/stat/common/feature/alter/CdnStats.java` | JD Stat `alter.a` | CDN 统计（IC/IS/VC/VS） | Round 205 |
| 297 | `readable/com/jd/stat/common/feature/alter/BluetoothUsbDeviceUtil.java` | JD Stat `alter.b` | 蓝牙/USB 设备采集（≤5 个） | Round 205 |
| 298 | `readable/com/jd/stat/common/feature/alter/InputMethodUtil.java` | JD Stat `alter.c` | 输入法 ID 采集（≤5 个） | Round 205 |
| 299 | `readable/com/jd/stat/common/feature/alter/LSPatchDetector.java` | JD Stat `alter.d` | **LSPatch 重打包检测**（ClassLoader + /lspatch/ zip 扫描） | Round 205 |
| 300 | `readable/com/jd/stat/common/feature/alter/MultiOpenDetector.java` | JD Stat `alter.e` | **多开/分身检测**（mPM.mRemote 缺失 + Parcel 对比） | Round 205 |
| 301 | `readable/com/jd/stat/common/feature/alter/ContainerDetector.java` | JD Stat `alter.f` | **容器/云手机检测**（cgroup 关键字 + LocalSocket + qemu 文件） | Round 205 |
| 302 | `readable/com/jd/stat/http/JMAHttpHelper.java` | JD Stat `http.JMAHttpHelper` | HTTP 助手接口 | Round 206 |
| 303 | `readable/com/jd/stat/http/JMAHttpResponse.java` | JD Stat `http.JMAHttpResponse` | HTTP 响应（responseStr） | Round 206 |
| 304 | `readable/com/jd/stat/http/JMAHttpError.java` | JD Stat `http.JMAHttpError` | HTTP 错误（-1001/-1002/-1003） | Round 206 |
| 305 | `readable/com/jd/stat/http/JMAHttpRequest.java` | JD Stat `http.JMAHttpRequest` | HTTP 请求（functionId/param/回调） | Round 206 |
| 306 | `readable/com/jd/stat/common/feature/alter/SyntheticAlterG.java` | JD Stat `alter.g` | 合成 lambda 占位类（无语义） | Round 208 |
| 307 | `readable/com/jd/stat/common/feature/alter/SyntheticAlterH.java` | JD Stat `alter.h` | 合成 lambda 占位类（无语义） | Round 208 |
| 308 | `readable/com/jd/stat/common/callback/DataCallback.java` | JD Stat `callback.DataCallback` | 泛型数据回调（onSuccess/onFailed） | Round 210 |
| 309 | `readable/com/jd/stat/common/callback/JDRouterCallback.java` | JD Stat `callback.JDRouterCallback` | JDRouter 回调（onComplete/onError） | Round 210 |
| 310 | `readable/com/jd/stat/common/callback/JmaCallback.java` | JD Stat `callback.JmaCallback` | appid 校验回调 | Round 210 |
| 311 | `readable/com/jd/stat/common/callback/CallbackPredicate.java` | JD Stat `callback.a` | 回调谓词接口 | Round 210 |
| 312 | `readable/com/jd/stat/common/kit/devproperties/PropertyReader.java` | JD Stat `devproperties.a` | 系统属性读取器（/dev/__properties__） | Round 211 |
| 313 | `readable/com/jd/stat/common/kit/devproperties/BootloaderPropertyDetector.java` | JD Stat `devproperties.b` | **Bootloader/验证启动检测**（verifiedbootstate/vbmeta/Riru 标志位） | Round 211 |
| 314 | `readable/com/jd/stat/common/kit/devproperties/PropertyAreaReader.java` | JD Stat `devproperties.c` | **属性区二进制解析器**（头部/条目/字符串/整数） | Round 211 |
| 315 | `readable/com/jd/stat/security/jma/feature/FeatureFieldRegistry.java` | JD Stat `feature.e`（2525 行节选） | **特征字段总注册表**（5 张映射 + 244 个字段表） | 早期版本→#400；Round 212 |
| 316 | `readable/com/jd/stat/common/utils/AesCipher.java` | JD Stat `utils.a` | AES 加解密（固定密钥/零 IV） | Round 213 |
| 317 | `readable/com/jd/stat/common/utils/LazyLoader.java` | JD Stat `utils.d` | 惰性加载基类（异常缓存） | Round 213 |
| 318 | `readable/com/jd/stat/common/utils/LazyFeatureProvider.java` | JD Stat `utils.e` | 惰性特征提供者 | Round 213 |
| 319 | `readable/com/jd/stat/common/utils/EncryptHelper.java` | JD Stat `utils.f` | 上报加密辅助（appsign/head/info） | Round 213 |
| 320 | `readable/com/jd/stat/common/utils/JsonBuilder.java` | JD Stat `utils.j` | JSON 链式构建器 | Round 213 |
| 321 | `readable/com/jd/stat/common/utils/HexXorDecryptor.java` | JD Stat `utils.n` | Hex XOR 解密器 | Round 213 |
| 322 | `readable/com/jd/stat/common/utils/CollectionWrapper.java` | JD Stat `utils.k` | 集合包装器（链式 map） | Round 213 |
| 323 | `readable/com/jd/stat/common/utils/CollectionUtils.java` | JD Stat `utils.c` | 集合/字符串工具集（split/join/map） | Round 213 |
| 324 | `readable/com/jd/stat/common/utils/JsonStringUtils.java` | JD Stat `utils.i` | JSON 字符串工具（转义/合并/转换） | Round 213 |
| 325 | `readable/com/jd/stat/common/DeviceEnvironmentInfo.java` | JD Stat `common.t`（2204 行节选） | **设备环境信息采集**（90+ 方法：Root/模拟器/ROM/存储/传感器/相机/进程） | Round 214 |
| 326 | `readable/com/jd/stat/common/AppInfoUtils.java` | JD Stat `common.d`（1189 行节选） | **App/包信息工具**（AppStats/签名/SELinux/安装来源/launcher/64 位） | Round 215 |
| 327 | `readable/com/jd/stat/common/SensorMotionMonitor.java` | JD Stat `common.e`（661 行节选） | **传感器/运动监控**（az/ag/ro/lg 聚合 + Activity 生命周期 + 2000ms 定时） | Round 216 |
| 328 | `readable/com/jd/stat/common/ScreenShotListenManager.java` | JD Stat `common.w`（881 行节选） | **截屏/录屏监听 + 设备状态 Provider**（DisplayListener + 16 个 Callable 依赖） | Round 217 |
| 329 | `readable/com/jd/stat/common/DebugDetect.java` | JD Stat `common.h` | **调试/注入检测**（TracerPid/gdb/android_server/fd5/Monkey 组合位串） | Round 218 |
| 330 | `readable/com/jd/stat/common/CheatAppDetector.java` | JD Stat `common.c` | **黑产/作弊应用检测**（176 包名黑名单 + JD 协议克隆 + 签名） | Round 218 |
| 331 | `readable/com/jd/stat/common/HookDetectUtil.java` | JD Stat `common.o` | **Hook/Frida 检测**（frida 端口 27042/got/inline/env 版本/houdini 位串） | Round 219 |
| 332 | `readable/com/jd/stat/common/UniqueInfoDetectUtil.java` | JD Stat `common.c0` | **设备唯一信息检测**（boot_id/Widevine DRM/fonts/statvfs/MAC/uname/GSF id） | Round 219 |
| 333 | `readable/com/jd/stat/common/attestation/AttestationExtension.java` | JD Stat `attestation.a` | 密钥认证扩展（OID 解析/错误信息） | Round 220 |
| 334 | `readable/com/jd/stat/common/attestation/AttestationResult.java` | JD Stat `attestation.b` | 认证结果（证书链/版本/安全级别/verifiedBoot） | Round 220 |
| 335 | `readable/com/jd/stat/common/attestation/AttestationVerifier.java` | JD Stat `attestation.c` | **认证校验器**（4 个 Google 根证书 + 扩展校验） | Round 220 |
| 336 | `readable/com/jd/stat/common/attestation/DeflateUtil.java` | JD Stat `attestation.d` | Deflate 压缩工具 | Round 220 |
| 337 | `readable/com/jd/stat/common/attestation/AttestationKeyGenerator.java` | JD Stat `attestation.e` | **认证密钥生成器**（StrongBox/device id/app attest key） | Round 220 |
| 338 | `readable/com/jd/stat/common/attestation/RevocationList.java` | JD Stat `attestation.f` | 证书吊销列表（序列号查询） | Round 220 |
| 339 | `readable/com/jd/stat/common/relinker/ReLinker.java` | JD Stat `relinker.a` | **ReLinker 入口**（4 个 loadLibrary 重载） | Round 221 |
| 340 | `readable/com/jd/stat/common/relinker/ReLinkerInterfaces.java` | JD Stat `relinker.b` | ReLinker 接口（Loader/Logger） | Round 221 |
| 341 | `readable/com/jd/stat/common/relinker/SystemLibraryLoader.java` | JD Stat `relinker.d` | 系统库加载（System.load/ABI） | Round 221 |
| 342 | `readable/com/jd/stat/common/relinker/LibraryExtractor.java` | JD Stat `relinker.c` | **库解压加载**（UnsatisfiedLinkError → 解压重链） | 早期版本→#343；Round 221 |
| 343 | `readable/com/jd/stat/common/relinker/ReLinkerLibraryLoader.java` | JD Stat `relinker.c`（入口节选） | 库加载器实现（委托 LibraryExtractor） | Round 221 |
| 344 | `readable/com/jd/stat/common/relinker/MissingLibraryException.java` | JD Stat `relinker.MissingLibraryException` | 缺失库异常 | Round 221 |
| 345 | `readable/com/jd/stat/common/relinker/elf/ElfParser.java` | JD Stat `relinker.elf.i` | **ELF 解析器**（magic/class/PT_DYNAMIC/.dynstr） | Round 222 |
| 346 | `readable/com/jd/stat/common/relinker/elf/ElfHeader.java` | JD Stat `relinker.elf.d` | ELF 文件头基类（9 字段） | Round 222 |
| 347 | `readable/com/jd/stat/common/relinker/elf/Elf32Header.java` / `Elf64Header.java` | JD Stat `relinker.elf.g`/`h` | 32/64 位文件头（偏移表） | Round 222 |
| 348 | `readable/com/jd/stat/common/relinker/elf/ElfSectionHeader32.java` / `ElfSectionHeader64.java` | JD Stat `relinker.elf.a`/`b` | 32/64 位节头 | Round 222 |
| 349 | `readable/com/jd/stat/common/relinker/elf/ElfProgramHeader.java` 家族 | JD Stat `relinker.elf.e`/`j`/`k` | 程序头基类与 32/64 实现 | Round 222 |
| 350 | `readable/com/jd/stat/common/relinker/elf/ElfDynamic.java` 家族 | JD Stat `relinker.elf.f`/`l`/`m` | 动态段基类与 32/64 实现 | Round 222 |
| 351 | `readable/com/jd/stat/common/relinker/elf/ELF_PARSER.md` | — | ELF 解析器文档（类映射 + 偏移表 + dynstr） | Round 222 |
| 352 | `readable/com/jd/stat/common/FileCheckUtil.java` | JD Stat `common.k` | **文件/socket 检测**（自动化 socket 位串 + 文件时间指纹 + stat 解析） | Round 223 |
| 353 | `readable/com/jd/stat/common/WifiInfoCollector.java` | JD Stat `common.d0` | WiFi 信息采集（BSSID→SSID 映射 + 当前连接） | Round 224 |
| 354 | `readable/com/jd/stat/common/LocationProvider.java` | JD Stat `common.n` | 定位信息提供者（60s 节流 + Binder + GPS/network 开关） | Round 224 |
| 355 | `readable/com/jd/stat/common/LiveAppCollector.java` | JD Stat `common.u` | 活跃应用采集（≤100 个 → liveApp/count JSON） | Round 224 |
| 356 | `readable/com/jd/stat/common/JdgThreadFactory.java` | JD Stat `common.z` | 线程工厂（name-N/daemon） | Round 224 |
| 357 | `readable/com/jd/stat/common/BatteryVoltageReader.java` | JD Stat `common.f` | 电池电压读取（μV→V） | Round 224 |
| 358 | `readable/com/jd/stat/common/SYNTHETIC_CLASSES.md` | JD Stat `common.*`（30 合成类） | 合成桥接/lambda 类清单（API 桥接 + feature.d 转发） | Round 225 |
| 359 | `reports/COVERAGE.md` | — | **全仓覆盖报告**（1,525 文件/1,155 语义类/359 条目/156 批） | Round 225 |
| 360 | `readable/com/jd/stat/security/jma/feature/DeviceFeatureGroup.java`（完整化） | JD Stat `feature.g` | 特征组 G 162 字段 + 采集 API（a(Context)） | Round 226 |
| 361 | `readable/com/jd/stat/security/jma/feature/DeviceDynamicFeatureGroup.java`（完整化） | JD Stat `feature.f` | 特征组 F 113 项 + 采集 API | Round 226 |
| 362 | `NATIVE.md` §10.62 | — | **JD Stat 环境检测维度总结**（20 项安全对抗矩阵） | Round 226 |
| 363 | `readable/com/jd/stat/security/jma/feature/hookdetect/RootPaths.java` | JD Stat `hookdetect.a` | Root 路径/包名表（16+7+14+7） | Round 227 |
| 364 | `readable/com/jd/stat/security/jma/feature/hookdetect/DetectResult.java` | JD Stat `hookdetect.c` | 检测结果（name + 命中列表） | Round 227 |
| 365 | `readable/com/jd/stat/security/jma/feature/hookdetect/VmClassLoaderFinder.java` | JD Stat `hookdetect.e` | VMDebug.getInstancesOfClasses 反射（SDK 28-30） | Round 227 |
| 366 | `NATIVE.md` §10.63 | — | **JDG 与 JD Stat 关系与协作**（双 SDK 架构/职责/协作链路/交叉点） | Round 228 |
| 367 | `readable/com/jd/stat/common/AppInfoUtils.java`（第 3 期完整版） | JD Stat `common.d`（1189 行全量） | **App/包信息工具完整版**（目录篡改/SELinux 域表/APK 签名 MD5/路径重定向/AppStats） | Round 229 |
| 368 | `readable/com/jd/stat/common/LocationProvider.java`（补全） | JD Stat `common.n` | + checkProxyInDualApp（LocationManager.mService 代理检测） | Round 229 |
| 369 | `readable/com/jd/stat/common/DeviceEnvironmentInfo.java`（补全） | JD Stat `common.t` | +7 方法（副屏/输入设备明细/ROM 版本/IP 列表/状态 JSON/WiFi AP/显示器信息） | Round 230 |
| 370 | `readable/com/jd/stat/common/ScreenShotListenManager.java`（补全） | JD Stat `common.w` | +页面级截屏监听（Y/Z、b/a(Activity)、SystemCaptureCallback、录屏上报） | Round 230 |
| 371 | `readable/com/jd/stat/http/JMAHttpManager.java`（内部类补全） | JD Stat `http.JMAHttpManager`（1042 行） | +15 内部类职责表 + **JMA 请求信封** + 7 回调类实现 | Round 231 |
| 372 | `readable/com/jd/stat/common/AppInfoUtils.java`（补全 n/o/p/r） | JD Stat `common.d` | +JMA track 名/主 App 目录串/root/容器检测 | Round 231 |
| 373 | `readable/com/jd/stat/security/jma/feature/LAMBDA_IMPL.md` | JD Stat `feature.*`（97 lambda 类） | **lambda 提供者实现细节**（类→调用目标→关联字段） | Round 232 |
| 374 | `readable/com/jd/stat/common/METHOD_MAP.md` | JD Stat `common.t/w/d` + `http.JMAHttpManager` | **原方法 ↔ 语义方法对照表**（4 张表，逐行追溯） | 早期版本→#415；Round 233 |
| 375 | `readable/com/jd/security/jdguard/env/MediaStoreScreenshotObserver.java` | JDG `zs.k0` | **MediaStore 截屏监听**（ContentObserver + 关键词匹配 + 尺寸对比） | Round 234 |
| 376 | `readable/com/jd/security/jdguard/env/SensorFeatureCollector.java` | JDG `zs.m0` | **传感器特征采集器**（5 类传感器 + grs/gra/lt/mgn/prs 聚合） | Round 234 |
| 377 | `readable/com/jd/security/jdguard/env/ActivityPageTracker.java` | JDG `zs.a` | **Activity 页面轨迹**（ENTER/START/STOP/LEAVE + JSONArray） | Round 235 |
| 378 | `readable/com/jd/security/jdguard/env/PageJumpReporter.java` | JDG `zs.r0` | **页面跳转上报器**（launchedFrom/recentTasks/referrer → JEN 通道） | Round 235 |
| 379 | `readable/com/jd/security/jdguard/env/EglContextHelper.java` | JDG `zs.c` | EGL 上下文辅助（GLES 3/2 回退 + Pbuffer） | Round 236 |
| 380 | `readable/com/jd/security/jdguard/env/CrsReporter.java` | JDG `zs.e` | CRS 采集上报（ps.i 周期 + 场景配置 crs.lp） | Round 236 |
| 381 | `readable/com/jd/security/jdguard/env/IfaaKeyReader.java` | JDG `zs.e0` | **IFAA 密钥读取**（IfaaManagerService 事务 4 → key hex） | Round 236 |
| 382 | `readable/com/jd/security/jdguard/env/SkmsFingerprintReader.java` | JDG `zs.i0` | **SKMS 指纹读取**（操作码 103/104/106/107 → JSON） | Round 236 |
| 383 | `readable/com/jd/security/jdguard/env/SoterKeyReader.java` | JDG `zs.p0` | **SOTER 密钥读取**（ISoterService → Base64 JSON） | Round 236 |
| 384 | `readable/com/jd/security/jdguard/env/EnvScanUtils.java`（补全 +21 方法） | JDG `zs.k`（1690 行） | +APK CRC/栈/音量/容量/HMAC/Intent 探测/socket/tcp 解析/类存在/隐藏方法反射 | Round 237 |
| 385 | `readable/com/jd/security/jdguard/env/ENV_DIMENSIONS.md` | JDG `zs.a0`（24 维度） | **24 维度字段明细**（key/开关/子键/含义，259 行） | 早期版本→#411；Round 238 |
| 386 | `readable/com/jd/stat/security/CcfConfigManager.java` | JD Stat `security.h`（478 行） | **CCF 远程配置管理器**（ccfjma 拉取/解密/解析/GError 上报） | Round 239 |
| 387 | `readable/com/jd/stat/security/CONFIG_FLAGS.md` | JD Stat `security.f`（682 行） | **85 项配置全表**（安全检测/上报/采集规则/性能/功能 5 类） | Round 240 |
| 388 | `readable/com/jd/stat/security/SecuritySoftKeyGetter.java`（补全） | JD Stat `security.i`（770 行） | +3 组请求通道 + 每日一次 + body 全字段 + shouldGetInfo 判定（797 行） | Round 241 |
| 389 | `reports/ARCHITECTURE.md` | — | **全仓架构总览**（JDG/JD Stat/登录模块、数据流、文档索引） | Round 242 |
| 390 | `readable/com/jd/stat/security/jma/feature/LAMBDA_SEMANTIC_MAP.md` | JD Stat `feature.*`（97 lambda） | **lambda→语义实现映射**（85/97 映射到 readable 类） | Round 243 |
| 391 | `readable/com/jd/stat/common/TriTouchUtil.java`（完整化） | JD Stat `common.TriTouchUtil`（152 行） | 三指触摸采集（MotionEvent 14 字段串 → ≤3 条 → triTouch） | Round 244 |
| 392 | `readable/com/jd/stat/common/utils/entity/NewPackageInfo.java` | JD Stat `utils.entity.NewPackageInfo`（119 行） | 包信息 Parcelable 反序列化（readString8 隐藏 API） | Round 244 |
| 393 | `readable/com/jd/security/jdguard/env/EnvironmentResultReporter.java` | JDG `zs.b0` | 环境扫描结果上报器（qs.e → vs.a 上报 → a0 回调） | Round 245 |
| 394 | `readable/com/jd/security/jdguard/env/CountryCodeResolver.java` | JDG `zs.b` | 国家码三级回退（SIM/网络/Locale） | Round 245 |
| 395 | `tools/audit_readable.py` + `reports/AUDIT.md` | — | **一致性审计工具与报告**（INDEX/文件/docs/ROUNDS/NATIVE 交叉校验） | Round 247 |
| 396 | `readable/com/jd/stat/security/jma/feature/TeeResultCollector.java` | JD Stat `feature.n`（186 行） | **TEE 结果采集器**（CC invokeAsync 196608 → Tee_Invoke/Tee_Init 上报） | Round 248 |
| 397 | `reports/REVERSE_GUIDE.md` | — | **逆向复现指南**（工具链/b4 校验/动态样本/审计基线） | Round 249 |
| 398 | `readable/com/jd/security/jdguard/env/EnvironmentScanTask.java`（维度 20 补全） | JDG `zs.a0`（4592 行） | +维度 20 全 32 子键（lp/sc/me/mle/…/foep，putSwitch 框架） | Round 250 |
| 399 | `readable/com/jd/security/jdguard/env/ENV_DIMENSIONS.md`（实现状态） | JDG `zs.a0`（24 维度） | +实现状态列（24/24 ✅，24 个 checkXxx 方法，2,057 行） | 早期版本→#411；Round 251 |
| 400 | `readable/com/jd/stat/security/jma/feature/FIELD_SEMANTICS.md` | JD Stat `feature.e`（244 字段） | **字段语义表**（字段→类别→lambda→语义实现，249 行） | Round 252 |
| 401 | `readable/com/jd/security/jdguard/scheduler/DynamicConfigExecutor.java`（全量补全） | JDG `is.c`（745 行） | 289 → **654 行**（D/G/H/I/J/K/L/M/N/O/R 全实现） | Round 253 |
| 402 | `readable/com/jd/security/jdguard/dynamic/DynamicEventStore.java`（全量补全） | JDG `ns.d`（477 行） | 296 → **632 行**（版本切换/写入合并/批量更新 w/脚本文件 p） | Round 254 |
| 403 | `readable/com/jd/security/jdguard/engine/JdGuardSigner.java`（全量补全） | JDG `os.c`（348 行） | 223 → **454 行**（CC b8 131328/触摸 131584/初始化时序/桥 106） | Round 255 |
| 404 | `readable/com/jd/security/jdguard/net/EvaNetClient.java`（全量补全） | JDG `vs.a`（376 行） | 248 → **347 行**（下载 d 完整/上报 e/f/g 分发） | Round 256 |
| 405 | `readable/com/jingdong/common/login/LOGIN_CONFIG_SWITCHES.md` | 登录 `CCFLoginUtil`（593 行） | **45 项登录配置开关全表**（JDMobileConfig "JDLogin" 命名空间） | Round 257 |
| 406 | `readable/com/jingdong/common/login/LoginUserBase.java`（补全） | 登录 `LoginUserBase`（1077 行） | 670 → **876 行**（pin 计数/设备 JSON/登录态/init/跳转/A2 校验/耗时上报） | Round 258 |
| 407 | `readable/com/jingdong/common/login/MOBILE_LOGIN_GUIDE.md` | 登录 `MobileLoginUtil`（699 行） | **一键登录指南**（CM/CT/CU SIM 前缀/判定公式/取号链路/常量） | Round 259 |
| 408 | `reports/THIRD_PHASE_SUMMARY.md` | — | **第 3 期进展总结**（Round 229–259 成果/完成度/剩余工作） | Round 260 |
| 409 | `readable/com/jd/security/jdguard/env/CrsReporter.java`（全量补全） | JDG `zs.e`（169 行） | 70 → **214 行**（A 批量采集/w 合并/x 单维度/B 周期/m 上报） | Round 261 |
| 410 | `readable/com/jd/security/jdguard/env/EnvScanUtils.java`（兼容层） | JDG `zs.k`（1690 行） | 930 → **1,087 行**（原方法名兼容层 25 别名） | Round 262 |
| 411 | `readable/com/jd/security/jdguard/env/EnvironmentScanTask.java`（兼容层） | JDG `zs.a0`（4592 行） | 2,057 → **2,214 行**（24 维度原方法名别名 + runDimension 分派） | Round 263 |
| 412 | `NATIVE.md` §10.65 | — | **第 3 期方法论补充**（兼容层/完整度量化/维度分派/验收复核） | Round 264 |
| 413 | `reports/COVERAGE.md`（完整度章节） | — | **16 份 readable 文件标记校准**（「节选」措辞清零，按完整度标注） | Round 265 |
| 414 | `NATIVE.md` §10.66 | — | **JDG ↔ JD Stat 字段交叉映射**（标识/环境/安全/通道 4 组对照） | Round 266 |
| 415 | `readable/com/jd/stat/http/JMAHttpManager.java`（15 内部类补全） | JD Stat `http.JMAHttpManager`（1042 行） | 765 → **1,072 行**（a–o 内部类完整实现 + 信封复用） | Round 267 |
| 416 | `readable/com/jingdong/common/login/LoginConstans.java`（版本说明示例，共 49 份） | — | **重复类收敛**：早期版本文件头部注记「最新版见 #N」，52 条 INDEX 行标注 | Round 268 |
| 417 | `readable/com/jd/stat/security/jma/feature/FeatureFieldRegistry.java`（取值器） | JD Stat `feature.e`（2525 行） | 176 → **295 行**（字段取值器 a–z/resolveField/别名注册） | Round 269 |
| 418 | `readable/com/jd/stat/security/jma/feature/REGISTERED_FIELDS.md` | JD Stat `feature.e`（2525 行） | **253 项字段注册表**（字段→provider 类→取值表达式，251 去重） | Round 270 |
| 419 | `readable/com/jd/stat/security/jma/feature/PROVIDERS.md` | JD Stat `feature.e`（93 provider 类） | **93 项简单 provider 类全表**（类→a() 返回表达式→语义来源） | Round 271 |
| 420 | `readable/com/jd/stat/security/jma/feature/LAMBDA_TARGETS.md` | JD Stat `feature.e`（160 lambda 类） | **160 项 lambda 目标方法表**（lambda 类→目标表达式→分布） | Round 272 |
| 421 | `readable/com/jd/stat/common/AppInfoUtils.java`（compat 补全） | JD Stat `common.d`（1189 行） | 821 → **908 行**（e SIM 属性/i 版本号/t WatchDog/u SCREEN_ON/v ClassLoader 校验） | Round 273 |
| 422 | `reports/COVERAGE.md`（数据刷新） | — | **全量数字校准**（1,540 Java/421 INDEX/202 批/277 ROUNDS/66 §10.x/223 提交） | Round 274 |
| 423 | `readable/com/jd/stat/common/DeviceEnvironmentInfo.java`（兼容层） | JD Stat `common.t`（2204 行） | 797 → **1,101 行**（44 原方法名别名：A–Z/a–z） | Round 275 |
| 424 | `reports/THIRD_PHASE_VERIFICATION.md` | — | **第 3 期终验报告**（11 大文件/12 清单/7 文档/6 目标/自动化验收） | Round 276 |
| 425 | `readable/com/jd/stat/common/T_METHOD_MAP.md` | JD Stat `common.t`（2204 行） | **84 方法签名对照表**（原 t.xx → DeviceEnvironmentInfo 语义实现） | Round 277 |
| 426 | `readable/com/jd/stat/common/D_METHOD_MAP.md` | JD Stat `common.d`（1189 行） | **55 方法签名对照表**（原 d.xx → AppInfoUtils 语义实现） | Round 278 |
| 427 | `readable/com/jd/stat/common/W_METHOD_MAP.md` | JD Stat `common.w`（881 行） | **39 方法签名对照表**（原 w.xx → ScreenShotListenManager 语义实现） | Round 279 |
| 428 | `readable/com/jd/stat/common/APP_INFO_MAP.md` | JD Stat `common.d`（1189 行） | **AppInfoUtils ↔ AppBaseUtil 覆盖分工**（23 方法映射 + 20 补充检测） | Round 280 |
| 429 | `readable/com/jd/security/jdguard/log/ProcessUtils.java`（别名补全） | JDG `bt.e`（216 行） | 133 → **180 行**（a/d/g/h 别名 + 进程名比对完整逻辑） | Round 281 |
| 430 | `readable/com/jd/security/jdguard/env/SoterKeyReader.java`（全量补全） | JDG `zs.p0`（175 行） | 147 → **268 行**（i 绑定/e 小端长度/f 读 key/j 解析模型/k 异步启动） | Round 282 |
| 431 | `readable/com/jd/security/jdguard/log/CodecUtils.java`（兼容层） | JDG `bt.a`（297 行） | 251 → **323 行**（a–n 原方法名别名 14 个） | Round 283 |
| 432 | `readable/COMPAT_LAYERS.md` | — | **兼容层汇总（112+ 别名）**（5 类：zs.k/zs.a0/common.t/common.d/bt.a） | Round 284 |
| 433 | `readable/com/jd/security/jdguard/env/MediaStoreScreenshotObserver.java`（补全） | JDG `zs.k0`（277 行） | 237 → **349 行**（a/b/d/h/j/k/c/e/i/l/m/n 方法与注册/注销逻辑） | Round 285 |
| 434 | `readable/com/jd/security/jdguard/env/EnvironmentScanTask.java`（dim14 补全） | JDG `zs.a0`（4592 行） | 2,216 → **2,258 行**（维度 14 子键 8/9/10：qk.kb 密钥测试） | Round 286 |
| 435 | `reports/THIRD_PHASE_VERIFICATION.md`（最终版） | — | **终验最终复核**（434 INDEX/215 批/290 ROUNDS/58 提交/全项通过） | Round 287 |
| 436 | `tools/check_all.py` + `docs/DOCS_INDEX.md` + `CONTRIBUTING.md` + `ROADMAP.md` + `CHANGELOG.md` | — | **第 4 期工程基线**（质量门禁 + 文档体系 + 342 文件结构修复） | Round 288 |
| 437 | `tools/gen_coverage.py` + `reports/COVERAGE.md`（自动区块） | — | **COVERAGE 自动生成**（规模/完整度/包级覆盖三区块 + 标题轮次自动更新） | Round 289 |
| 438 | `readable/com/jd/stat/common/relinker/ReLinker.java`（另 attestation 3 文件同批全量） | JD Stat `relinker.a` / `attestation.c` / `attestation.b` / `attestation.e` | **4 文件全量补全 + 10 结构副本清理**（1,540→1,530 文件；≥90% 完整度 90%） | Round 290 |
| 439 | `readable/com/jd/stat/security/jma/feature/FeatureRegistry.java`（全量补全）+ `reports/QUALITY_REPORT.md` | JD Stat `feature.j`（235 行） | 117 → **390 行**（40+ GiCF 键注册/采集/计时）+ **质量分层报告**（语义化 351/结构副本 1,179） | Round 291 |
| 440 | `tools/gen_package_readme.py` + 31 个包级 `README.md` | — | **包级导航生成器**（每包：质量状态 + 类清单 + INDEX 登记） | Round 292 |
| 441 | `Makefile` + `tools/reproduce.sh` | — | **工程命令入口 + 一键复现校验链**（make check/reproduce/refresh） | Round 293 |
| 442 | `readable/com/jingdong/common/deeplinkhelper/DEEPLINK_ROUTES.md` + `tools/gen_deeplink_routes.py` | — | **DeepLink 路由总表**（73 个 Helper：host/入口方法/目标/参数 key） | Round 294 |
| 443 | `readable/com/jingdong/common/deeplinkhelper/DeepLinkLoginHelper.java`（语义注释版） | 登录 `DeepLinkLoginHelper`（1328 行） | 增加类级链路/方法矩阵 + 39 个方法中文注释（1,407 行） | Round 295 |
| 444 | `readable/com/jingdong/common/deeplinkhelper/DeepLinkCommonHelper.java`（语义注释版） | 通用 `DeepLinkCommonHelper`（455 行） | 171 HOST 常量 + 25 方法注释 + 通用跳转链路（512 行）；DEEPLINK_ROUTES 增加 HOST 常量表 | Round 296 |
| 445 | `tools/annotate_structural.py` + 126 个「结构注释版」文件 | — | **结构副本批量注释器**（类职责/成员清单/模块归属）+ 质量报告三档分层 | Round 297 |
| 446 | `readable/com/jingdong/common/deeplinkhelper/DeepLinkBabelHelper.java`（示例，共 1,166 个结构注释版） | — | **原始结构副本清零**：全部 1,530 文件带富头注释（语义化 364 + 注释版 1,166） | Round 298 |
| 447 | `tools/check_all.py`（语法结构检查）+ `readable/com/jd/security/jdguard/sign/JdGuardSignPipeline.java`（修复） | — | **门禁增强**：Java 括号平衡/声明/换行检查；修复 canonical 构建器嵌套闭合缺陷 | Round 299 |
| 448–474 | `tools/gen_coverage_accounting.py` + 27 个补登记语义文件 | — | **账目核对工具**（登记/可定位/注释版/未登记）+ 补登 27 行 INDEX | Round 300 |
| 475 | `tools/gen_coverage_accounting.py`（解析增强） | — | **原类可定位率提升**：299 → **330/373（88.5%）**（多类写法/全树同名/模块前缀回退） | Round 301 |
| 476 | `reports/MODULE_INVENTORY.md` + ROADMAP 更新 | — | **模块清单**（30 模块语义化/注释版分布）+ 第 4 期路线图勾选 | Round 302 |
| 477 | `readable/com/jd/stat/common/EncryptUtil.java` / `JmaValueException.java` + `security/DowngradeHelper.java` / `InfoCollectHelper.java`（深化） | JD Stat `common.a` / `JmaValueException` / `security.DowngradeHelper` / `InfoCollectHelper` | **语义化深化首批 4 类**（JNI 加密桥/取值异常族/降级判定/采集准入）；语义化 364→368 | Round 303 |
| 481 | `readable/com/jd/stat/common/NativeInfo.java`（深化） | JD Stat `common.NativeInfo`（146 行） | 24 个 native 方法语义注释（Hook/Magisk/反调试/unidbg/设备信息） | Round 304 |
| 482–485 | `readable/com/jd/stat/common/process/ProcessMapsScanner.java` / `DevSocketLister.java`（+ 兼容别名 a/c） | JD Stat `process.a` / `process.c` | **语义化深化第三批**：maps 可疑 .so 扫描器 + /dev/socket 枚举（216/33 行重构） | Round 305 |
| 486–487 | `readable/com/jd/stat/common/process/ProcessAppEnumerator.java`（兼容别名 b 已删除） | JD Stat `process.b`（132 行） | **语义化深化第四批**：运行应用枚举（appLabel/markRunning/listTargetApps 京东系四包） | Round 306 |
| 492 | `readable/com/jingdong/common/network/InternalAppLifecycleListener.java` | `com.jingdong.common.network.InternalAppLifecycleListener` | 应用前后台监听 → PrivacyController（采集时机） | Round 311 |
| 493 | `readable/com/jingdong/common/network/JDGlobalHeadersMemCache.java` | `com.jingdong.common.network.JDGlobalHeadersMemCache` | 全局 Token 缓存（X-API-Lcs / xApiLcs 开关） | Round 311 |
| 494 | `readable/com/jingdong/common/network/ConnectivityChangeObserver.java` | `com.jingdong.common.network.ConnectivityChangeObserver` | 网络连通性变化观察者（NetworkInfo 比较/回调） | Round 311 |
| 775 | `reports/B5_B6_FINAL_REPORT.md` §10 + `tools/verify_b5.py` | — | **b5/b6 完全还原**：b5=((h1+KX)&0xFF)^KB、b6=((h2+KX)&0xFF)^KB（KX=c3||c4, KB=c5||c6）；5 组真机样本+实时 LIVEVERIFY 全 PASS | Round 554 |
| 740 | `NATIVE.md` §10.90 补充 104 + `frida/probe_tramp_all.js` | — | **hex 调用者定位**：trampoline 46 目标全枚举；hex(0x98C10) 调用点=0x1067E8（函数 0x1062B0 = VM host 分发器，同时调 HMAC/MD5/hex）→ b5/b6 在 0x1062B0 内计算 | Round 519 |
| 739 | `NATIVE.md` §10.90 补充 103 + `frida/probe_hexfn.js` | — | **重大进展**：b5/b6 hex 由 **0x98C10**（sprintf("%02x") 循环，caller=0x108050）生成；**b5/b6 raw 32B 已捕获**；源缓冲 struct=hash+len → 下一步定位生成该 hash 的 native 函数 | Round 518 |
| 738 | `NATIVE.md` §10.90 补充 102 + `frida/probe_all_crypto.js` | — | **HMAC=2×SHA256 结构确认**（sha[1]=h1、sha[3]=h2）；单次签名全 crypto 数据捕获；全组合哈希测试（单/双/三元素 × sha256/md5/hmac）**无匹配** b5/b6 | Round 517 |
| 737 | `NATIVE.md` §10.90 补充 101 + `frida/probe_sha256_out.js` | — | **SHA256 实战捕获**：vtable 0x155528→0x8C4F4/0x8C57C/0x8C5CC/0x8C6E8；签名期 4 次 SHA256（digest 已捕获）；b5≠digest 但 SHA256 为活跃原语 | Round 516 |
| 736 | `NATIVE.md` §10.90 补充 100（b5 与 h1 置换测试） | — | **负结果**：4 组 (h1,b5) 样本字节多重集不相等 → b5 非 h1 置换/反转/固定异或；b5=密码学变换；下一步控制变量实验（canonical vs e 字段）+ b5 窗口全 native 调用 hook | Round 515 |
| 735 | `NATIVE.md` §10.90 补充 99 + `frida/probe_vm_final_state.js` | — | **b5/b6 归属判定**：4 次 VM 结束快照（regs+data）中均无 b5/b6（hex/raw/大小端）→ VM=安全校验，b5/b6 仍在 native 路径；下一步 native 写后扫描/硬件 watch | Round 514 |
| 734 | `NATIVE.md` §10.90 补充 98 + `tools/vm_emulator.py`（v3） | — | **CALL 近似实现**：模拟器 v3 执行 62 步 RETURN（vs 真机 25345 步）→ 分歧因 CALL/0x105300 精确语义缺失；需完整反汇编 0x105300 | Round 513 |
| 733 | `NATIVE.md` §10.90 补充 97（CALL 描述符解码与 VM 用途推断） | — | **CALL 描述符解码**：+0 校验/+0xA count/+0xC types，与 0x105300 接口吻合；CALL 构造函数指针元组 → 后续比较函数入口字节 = **Frida/Xposed hook 检测**；6366B=反注入 VM，b5/b6 或仍在 native | Round 512 |
| 732 | `NATIVE.md` §10.90 补充 96（CALL 协议分析） | — | **CALL=值构造语句**（描述符+值数组→寄存器槽；0x105300 无函数指针调用）；6366B=纯 VM 计算程序（闭包集+常量+meta 字符串+寄存器）；下一步实现值构造语义 | Round 511 |
| 731 | `NATIVE.md` §10.90 补充 95 + `tools/test_const_usage.py` | — | **常量用途测试（负结果）**：6×16B 常量非直接 AES key/IV、HMAC key、MD5 盐（AES-ECB/CBC/HMAC/MD5 组合全测）→ 需 CALL 语义后在 VM 内观察 | Round 510 |
| 730 | `NATIVE.md` §10.90 补充 94 + `captured/evidence/vm_strings_6366_2026-12-13.txt` | — | **重大修正**：meta 96B 区域 = **6×16B 常量块**（疑 AES key/IV），被 LEA 引用（0xD1/0xE1/0xF1/0x111）；14 条 LEA 引用全部解析（frida 检测串 + 字段名 + 常量） | Round 509 |
| 729 | `NATIVE.md` §10.90 补充 93（LEA 语义验证——meta 字符串引用） | — | **LEA 验证**：LEA imm = meta 字符串表偏移；0x85→"a5"、0x88→/proc/self/task、0xB4→gmain、0xC6→frida、0xCC→%s%s → 程序直接引用 meta 字符串做检测/拼接 | Round 508 |
| 728 | `NATIVE.md` §10.90 补充 92 + `captured/evidence/vm_snapshot/` | — | **解释器上下文结构**：+0x10 data(meta 表)、+0x20 prog、+0x28 regs(全零)、+0x50 疑似输入树指针；已存 PROG/REGS/DATA 快照 | Round 507 |
| 727 | `NATIVE.md` §10.90 补充 91 + `tools/vm_emulator.py` | — | **剩余 14 op 语义确认**（CMP64 EQ/CMP32 LT/MOD32 imm/XOR32/MOD64/MUL32 imm 等）；模拟器执行至 67 步 RETURN；待装载 6622B 输入树 + CALL 语义 | Round 506 |
| 726 | `tools/vm_emulator.py` + `NATIVE.md` §10.90 补充 90 | — | **VM 模拟器 v1**（运行 53 步）+ op 0x0A6=STORE64 imm；剩余 14 个冷路径 op 模式已定位（同 prologue + 算术/比较变体） | Round 505 |
| 725 | `NATIVE.md` §10.90 补充 89（复合指令语义补全） | — | **25/25 op 语义 100% 已知**：0x0A5=STORE64、0x1F2=LOAD IMM64、0x1F4=MADD(immA*b+a+immB)；ISA 完整还原 → 下一步 Python VM 模拟器 | Round 504 |
| 724 | `NATIVE.md` §10.90 补充 88（VM 完整 ISA 语义表） | — | **里程碑**：VM 完整 ISA（29 种 op：8/16/32/64 load/store、算术/移位/取余、整数/浮点/指针比较、JMP/JZ/CALL/LOOKUP/RETURN、LEA、MOV/SEXT）；剩余 0x0A5/0x1F2/0x1F4 细节 → Python 模拟器 | Round 503 |
| 723 | `tools/vm_disasm_bfs.py` + `captured/evidence/vm_disasm_6366_bfs_2026-12-13.txt` | — | **重大里程碑**：6366B 签名程序全量反汇编成功（772 指令/708 块；op 分布 0x1ED×96、0x0A1×70、0x23A×47…）；op 长度表自动提取 477 项 | Round 502 |
| 722 | `tools/vm_disasm.py` + `NATIVE.md` §10.90 补充 86 | — | **里程碑**：VM 线程码反汇编器 v1（21 种 op 长度表）；6366B 前 50 条成功解码（42×op0x231 变量初始化 → op0x0A5/0x1ED/0x1F2 → 条件分支 0x1E6） | Round 501 |
| 721 | `NATIVE.md` §10.90 补充 85 + `captured/evidence/vm_thread_prog*.bin` | — | **架构闭环**：运行时程序指针 = 静态脚本字节（4206/10266 已验证）；布局 magic+掩码 w23/w24+首 opcode+变长线程码；首 opcode 0x231 实测命中 | Round 500 |
| 720 | `NATIVE.md` §10.90 补充 84（VM 变长线程码解释器） | — | **关键修正**：VM=变长 threaded-code（指令长度 2/6/14B，下一 opcode 在指令尾部 XOR mask）；静态程序=变长指令字节流（非 10B 定长） | Round 499 |
| 719 | `NATIVE.md` §10.90 补充 83 + `frida/probe_handlers_broad.js` | — | **签名期 handler 频次**：25345 次执行、仅 25 种 opcode（top:0x1ED=3757/0x054=3162/0x23A=2453/0x1E6=2112/0x0A1=1871）→ 只需反汇编 25 个 handler | Round 498 |
| 718 | `NATIVE.md` §10.90 补充 82（更多 opcode handler 语义） | — | **ISA 确认**：op0xF=循环移位、0x18C=指针比较、0x93=存u16、0x4E=ASR64、0x138=float比较…；VM 是完整 C 语义 ISA，635 指令=C 代码等价物 | Round 497 |
| 717 | `NATIVE.md` §10.90 补充 81（VM opcode handler 语义初解） | — | **VM 模型破解**：字节寄存器算术机（x26=寄存器堆，操作数=XOR 掩码索引）；op0x0=RETURN、0xB4=EQ比较、0x8=有符号取余、0x4=RETURN | Round 496 |
| 716 | `NATIVE.md` §10.90 补充 80 + `captured/evidence/vm_opcode_table_2026-12-13.txt` | — | **最后一步开启**：真实 opcode=b^d；571 项跳转表 @0x64B90（基址 0xF9A1C）已提取；6366B 程序 192 种 opcode（top:0=89/0xB4=51/0x8=25…） | Round 495 |
| 715 | `reports/B5_B6_FINAL_REPORT.md` §9（架构闭环 + 数据索引 + 剩余未知） | — | **最终报告 §9**：FPS VM 架构全景（闭包集→绑定器→VM 程序→crypto→序列化）、离线数据索引、剩余唯一未知（635 指令 op 语义） | Round 494 |
| 714 | `NATIVE.md` §10.90 补充 79 + `frida/probe_closure_set.js` | — | **架构闭环**：VM 闭包集 = {0x975C0(执行器),0x12E808(string copy),0x94BB0(string data),0x8DAF0(string ctor)}；VM 调用=6366B 脚本+6622B 值树+4 闭包；仅剩 0x975C0 解释逻辑 | Round 493 |
| 713 | `NATIVE.md` §10.90 补充 78 + `frida/probe_interp_out.js` | — | **解释器返回值**：0xF999C 返回 4 个函数引用（闭包数组）→ 语义=构造/绑定 VM 函数闭包；b5/b6 在闭包执行时生成 | Round 492 |
| 712 | `NATIVE.md` §10.90 补充 77（6622B 输入逐段解析） | — | **逐段解析**：字符串片段 + u16 序列 + 6×16B 类型标签(0xEBAD8089–808E) + float 1.0f/小整数 + 堆指针 → VM 强类型值树输入 | Round 491 |
| 711 | `NATIVE.md` §10.90 补充 76 + `captured/evidence/b5_interp_input_6622_2026-12-13.bin` | — | **6622B 输入数据捕获**：JSON 片段 + u16 索引（289/307/277…=程序 op 值）+ 0xEBAD80XX 类型标签记录（16B/项）→ VM 程序运行时绑定表 | Round 490 |
| 710 | `NATIVE.md` §10.90 补充 75 + `frida/probe_interp_x3.js` | — | **解释器输入数据**：4 次调用（X0/X1 环境 u64 常量 0xEBAD80XX；**X2/X3 主计算输入 6622B，含 b1 token + u16 opcode 序列**）；0xEBAD80XX=opcode/类型标签族 | Round 489 |
| 709 | `NATIVE.md` §10.90 补充 74 + `frida/probe_f999c.js` | — | **关键里程碑**：VM 解释器入口=0xF999C（签名期 4 次调用；W1/W2 为 b5/b6 主计算，输入 732/672/6622 字节）；0x975C0→0xF999C 调用链 | Round 488 |
| 708 | `reports/B5_B6_FINAL_REPORT.md` §8（R122–R131 更新） | — | **最终报告 §8**：五个内嵌 VM 脚本表、脚本格式、签名事件流、剩余唯一缺口（6366B 635 指令 op 语义） | Round 487 |
| 707 | `NATIVE.md` §10.90 补充 73 + `frida/probe_fnseq.js` | — | **签名函数序列**：442 事件；MD5(canon)@K254、HMAC#1@K259、MD5(JSON 900B)@K422、HMAC#2@K427；b5 窗口 K260–K421、b6 窗口 K428–K441；函数组合分布 | Round 486 |
| 706 | `NATIVE.md` §10.90 补充 72（10B 指令字段分析） | — | **字段分析**：f0=op（101 种稀疏枚举）、0xFFxx 负偏移、0xFFFF=END；op 来自编译器注册表；下一步动态 trace 解释器建立 op→语义映射 | Round 485 |
| 705 | `NATIVE.md` §10.90 补充 71 + `captured/evidence/jdg_vm_scripts/vm_0x62250_6366.bin` | — | **重大突破**：VM 脚本格式破解（8B 头 + N×10B 指令 + 8B 尾）；6366B=签名主程序（635 指令）、476B=meta 字符串模块；格式 {op,a,b,c,d} | Round 484 |
| 704 | `NATIVE.md` §10.90 补充 70（96B 代码区编码分析） | — | **编码测试**：单字节 XOR/指针 XOR/AArch64 均排除 → 96B 为复杂编码（白盒/表驱动），解码在 VM 装载器；下一步动态 dump 24B 指令 | Round 483 |
| 703 | `NATIVE.md` §10.90 补充 69 + `vm_0x64380_476.bin` | — | **字符串表偏移表**：35 条字符串（b1=0x19…e1..e8/a11/a5/frida 检测串）；代码区 0xD1–0x131（96B=4×24B 编码指令流）+ 171B 零填充 | Round 482 |
| 702 | `NATIVE.md` §10.90 补充 68 + `captured/evidence/jdg_vm_scripts/` | — | **重大突破**：libjdg 内嵌 **5 个 VM 脚本**全枚举（476B 签名脚本/179B 字符串模块/4206B+10266B+6366B 编译脚本）；476B=0x64380 即内存 blob 来源；可完全离线分析 | Round 481 |
| 701 | `NATIVE.md` §10.90 补充 67（4206B 程序体编码分析） | — | **编码分析**：熵 3.53、100 种字节、47% 零、0 字符串 → 纯数值结构表（419×10B）；表+54B 字符串表 = VM 程序静态描述 | Round 480 |
| 700 | `NATIVE.md` §10.90 补充 66 + `captured/evidence/jdg_vm_meta_5eb80_2026-12-13.bin` | — | **重大确认**：0x975C0 构造 VM 值 = **4206B jdgs 主程序 + 54B 字符串表**（%s_%s/0/3.0/%lld/b1..b7）；0x105B80=base64 解码 | Round 479 |
| 699 | `NATIVE.md` §10.90 补充 65（4206B 记录表统计） | — | **记录表统计**：419×10B 记录、63 种 A 字段（0x0=75/0xB4=67/0x2E4=28/0x138=26…）、尾部 8B；A=段类型、B=偏移、size=宽度 | Round 478 |
| 698 | `reports/B5_B6_FINAL_REPORT.md` §7（R98–R121 更新） | — | **最终报告更新**：4206B VM 程序突破、事件流对齐、VM 模型、剩余路线；行为级 oracle 可用 | Round 477 |
| 697 | `NATIVE.md` §10.90 补充 64（4206B VM 程序结构） | — | **程序结构解析**：magic + header(213,164) + 419×10B 记录{op=740,offset,size1,size2,0} + 8B 尾；偏移指向数据区/字符串表 | Round 476 |
| 696 | `NATIVE.md` §10.90 补充 63 + `captured/evidence/jdg_vm_program_5d590_2026-12-13.bin` | — | **重大突破**：libjdg .rodata 0x5D590 内嵌 base64 VM 脚本（5608 字符→4206B，`====` 魔数）；0x975C0 构造 VM 值；可离线反汇编 b5/b6 程序 | Round 475 |
| 695 | `NATIVE.md` §10.90 补充 62 + `frida/probe_trace_final.js` | — | **统一事件流（402 事件）**：crypto 标记精确定位（MD5@254、HMAC#1@259、MD5(JSON)@400、HMAC#2@401）；b5 窗口 260–399；VM 值可引用 libc 函数 | Round 474 |
| 694 | `NATIVE.md` §10.90 补充 61 + `captured/evidence/b5_fptr_all_trace_2026-12-13.log` | — | **序列化分组结构**：A组(x0=16,10次)/B组(x0=50,100次)，类型组合 [11]/[11,11]/[11,5,6]/[11,11,11,6] 规律；四函数指针固定 | Round 473 |
| 693 | `NATIVE.md` §10.90 补充 60 + `frida/probe_fptr_all.js` | — | **签名期完整序列化调用序列**：124 事件、A 组(x0=16,10次)/B 组(x0=50)；类型 11/5/6 + 函数指针 0x975C0/0x12E808/0x94BB0/0x8DAF0 固定 | Round 472 |
| 692 | `NATIVE.md` §10.90 补充 59 + `frida/probe_fptr_collect.js` | — | **VM 引用函数语义**：0x975C0=VM执行器、0x12E808=std::string copy ctor、0x94BB0=string data()、0x8DAF0=string ctor/builder → VM=**C++ 语义层** | Round 471 |
| 691 | `NATIVE.md` §10.90 补充 58 + `frida/probe_ptr_resolve.js` | — | **关键模型**：FPS VM 值对象=libjdg 原生函数指针（0x975C0/0x12E808）→ VM=原生函数指针调用图；b5/b6=原生函数调用序列结果 | Round 470 |
| 690 | `NATIVE.md` §10.90 补充 57 + `frida/probe_ser_objs.js` | — | **VM 值对象=函数指针**：序列化器处理的是代码地址（AArch64 序言字节）；FPS VM=函数指针驱动模型；b5/b6=图执行结果 | Round 469 |
| 689 | `NATIVE.md` §10.90 补充 56 + `frida/probe_ser_inputs.js` | — | **描述符头布局破解**：+0=w23、+0xa=count、+0xc=类型数组（type-1∈[0,10]）；x0=16 实为最小阈值；b6 由 8 次调用输出拼接 | Round 468 |
| 688 | `NATIVE.md` §10.90 补充 55 + `frida/probe_vm_sites.js` | — | **VM 调用点实参**：0xF9B58 (bl 0x105300) 命中 41 次；b6 路径 (count=16, types@.data, values@0x7482795580)；下一步读类型/值数组复算 32B | Round 467 |
| 687 | `NATIVE.md` §10.90 补充 54 + `frida/probe_ser_caller.js` | — | **序列化器调用者=VM 解释器 0xF9B5C**；b6 路径：JNI 0xB4968→0x9707C→0x976EC→0xF9B5C→0x105300；下一步 hook 0xF9B5C 捕获输入/输出 | Round 466 |
| 686 | `NATIVE.md` §10.90 补充 53 + `frida/probe_ser_words.js` | — | **序列化器槽行为**：x1=指针数组槽（0/堆指针/小整数）、x4=值对象指针数组；最终 32B b6 在外层展开 → 下一步找外层函数 | Round 465 |
| 685 | `NATIVE.md` §10.90 补充 52 + `frida/probe_ser_out.js` | — | **序列化器输出目标**：写 x1（非 x2）；b6 窗口 8×w0=16 调用写堆 0x76326bf320 共 32B= b6；6×w0=65 写栈 | Round 464 |
| 684 | `NATIVE.md` §10.90 补充 51（序列化器两阶段分派表 + 0x106270） | — | **序列化器两阶段分派**：@0x64B75 描述符→指针数组、@0x64B80 值→输出字节流（u8/u16/u32/u64 按类型宽度）；b5/b6 字节级输出通路 | Round 463 |
| 683 | `NATIVE.md` §10.90 补充 50（类型描述符表 + 序列化器 0x105300） | — | **修正+突破**：7×24B 记录=全局类型描述符表（0x65F00–0x65FA8，GOT 0x155620+）；0x105300=强类型值→8B 槽序列化器（11 项跳表）→ b5/b6 的 word 数据通路 | Round 462 |
| 682 | `NATIVE.md` §10.90 补充 49 + `frida/probe_b6_callers.js` | — | **b6 窗口调用点语义**：0x105eac=值数组校验循环（返回地址统一）；两段子程序（0x97980/0x976ec）组成 b6 组装 | Round 461 |
| 681 | `NATIVE.md` §10.90 补充 48 + `frida/probe_b6_regs.js` | — | **b6 窗口寄存器限制**：0x107110 入口操作数不可读（内联值/寄存器传递）；值结构 [0]=8/[0xa]=tag；改用 onLeave 读返回值 | Round 460 |
| 680 | `NATIVE.md` §10.90 补充 47 + `frida/probe_b6_window.js` | — | **b6 窗口 22 事件精确捕获**：24B 值结构布局/负载走寄存器；b6 由 4×8B word 变换（≠h2，无固定 XOR） | Round 459 |
| 679 | `NATIVE.md` §10.90 补充 46 + `frida/probe_val_full.js` | — | **b5/b6 窗口事件内容**：b5 窗口 378–584、b6 窗口 601–624（22 事件）；b6 简单变换排除；tag14 负载需按 24B 偏移解析 | Round 458 |
| 678 | `NATIVE.md` §10.90 补充 45 + `frida/probe_val_content.js` | — | **b5/b6 事件窗口定位**：621 事件中 b5 窗口=376–582（206 事件）、b6 窗口=598–621（23 事件）→ b5/b6 可能是 HMAC 输出的轻量变换 | Round 457 |
| 677 | `NATIVE.md` §10.90 补充 44 + `frida/probe_aes_io2.js` | — | **0x88408 复核**：输入=16B 常量前缀+索引；输出 128B 三次相同 → 表/状态初始化，非逐请求加密；b5 不在 AES 缓冲区 | Round 456 |
| 676 | `NATIVE.md` §10.90 补充 43（VM 事件流 crypto 链精确数据） | — | **签名 crypto 链**：MD5(canon)=f88b0dc3…→HMAC#1(d408ff56→249672ad…)→AES→JSON→MD5(JSON)→HMAC#2→b6；b5 在 HMAC#1 后由 VM 计算 | Round 455 |
| 675 | `NATIVE.md` §10.90 补充 42 + `frida/probe_vm_trace_all.js` | — | **VM 综合追踪**：1246 事件（VAL 617/DISP 615/HMAC 2/MD5 2/JSON 3/AES 3）完整有序事件流 | Round 454 |
| 674 | `reports/B5_B6_FINAL_REPORT.md`（b5/b6 最终报告） | — | **综合报告**：已还原部分（b4/b1–b3/组装顺序/key/MD5/HMAC/AES/字符串）+ FPS VM 完整架构（脚本格式/476B程序/解释器/输入JSON/crypto序列）+ 未完成项与后续路线 | Round 453 |
| 673 | `NATIVE.md` §10.90 补充 41 + `frida/probe_vm_input_json.js` | — | **FPS VM 输入 JSON 捕获**：a1..a11/b1/b2 寄存器（含版本/证书摘要/timestamp≈b7/bssid）；签名 crypto 调用序列 | Round 452 |
| 672 | `NATIVE.md` §10.90 补充 40（VM 值类型 tag 语义） | — | **VM 类型 tag 语义**：5=u8/6=s8/7=u16/8=s16/9=u32/10=int32/11-12=int64/14=指针/13=abort；0x107110=按 tag 取原始值 | Round 451 |
| 671 | `NATIVE.md` §10.90 补充 39 + `frida/probe_vm_ctx2.js` | — | **VM 类型分发表解码**：0x107110 跳表 @0x65EC8，tag1/10→0x1071cc、11/12→0x1071e4、14→0x1071fc；推断为值→字符串序列化 | Round 450 |
| 670 | `NATIVE.md` §10.90 补充 38 + `frida/probe_vm_ctx.js` | — | **VM 字符串表执行实证**：dump 到 "%s_%s"/b1..b6/e1..e8 字符串表 → 476B blob 确为签名 VM 程序；24B 值结构+类型 10/12/14 | Round 449 |
| 669 | `NATIVE.md` §10.90 补充 37 + `frida/probe_vm_program.js` | — | **签名 VM 程序结构**：224B 区域 7×24B 记录 {0,size,(offset<<16)|tag}；type-dispatch 5826 次 {10/12/14}；VM=类型化值+数据驱动表 | Round 448 |
| 668 | `NATIVE.md` §10.90 补充 36 + `frida/probe_vm_sign_ops.js` | — | **签名期 VM 执行确认**：0x107110 ×615、0x105f0c ×617；VM 解释器在 0x105xxx–0x107xxx；24B 指令结构/opcode@+0xa；b5 由 VM 计算 | Round 447 |
| 667 | `NATIVE.md` §10.90 补充 35 + `captured/evidence/r0*_vmrange.log` | — | **FPS 脚本结构与校验**：4 函数×64/32、data=`====`+字节码/字符串表；自构造脚本 r0=9（真实性校验）；VM 解释器疑在 0xf0000–0x120000 | Round 446 |
| 666 | `NATIVE.md` §10.90 补充 34 + `captured/evidence/jdg_scripts_dec/` | — | **FPS 脚本链路打通**：12 个 `.jdg/scripts` 解密为 JSON（fps 2/vm 6.1.1，Base64 VM 字节码）；Bridge.entry(102/36) 执行 r0=0 并返回风控检测结果 | Round 445 |
| 665 | `NATIVE.md` §10.90 补充 33 + `captured/evidence/jdg_script_asset_2026-12-13.xbt` | — | **JDG 脚本资产**：`.jdg.xbt` 84,595B 加密脚本；104 mode0/1 解密出二进制；102/36 执行崩溃 → 需正确封装 | Round 444 |
| 664 | `NATIVE.md` §10.90 补充 32 + `frida/probe_cmd36_path.js` | — | **102/36 路径动态定位**：仅 11 函数命中（参数解析/校验），返回码 9 前未进 VM → 需合法脚本格式 | Round 443 |
| 663 | `NATIVE.md` §10.90 补充 31 + `frida/probe_vm_exec.js` | — | **FPS VM 执行尝试**：blob 直接执行返回码 9（格式不符，需 JSON 头）；正常 UI 0 次 102/36 调用；下一步反汇编 0xa3b18 → VM 解释器 | Round 442 |
| 662 | `NATIVE.md` §10.90 补充 30 + `captured/evidence/jdg_fps_vm_blob_2026-12-13.bin` | — | **FPS VM 脚本发现（jdgs「vm」实体）**：476B blob = 魔数+字符串表(b1..b7/e1..e8/frida 检测)+96B 字节码；b5/b6 逻辑在 VM 中 | Round 441 |
| 661 | `NATIVE.md` §10.90 补充 29 + `readable/com/jd/security/jdguard/env/EnvScanUtils.java` 类头 | — | **检测串回填**：6 类 JDG 风控检测字符串 ↔ readable/通道映射；Frida/代理检测提示 | Round 440 |
| 660 | `reports/JDG_STRINGS.md` + `captured/evidence/jdg_runtime_strings_2026-12-13.txt` | — | **libjdg 运行时明文串表（5553 条）**：root/Magisk/Xposed/Frida/模拟定位 App/签名校验/设备属性/JDG 内部路径 | Round 439 |
| 658 | `reports/JDG_STRINGS.md` + `tools/decrypt_jdg_strings.py` | — | **libjdg 字符串解密**：61 条高置信（do_gen_sig_v30 / Bridge 类 / 20+ root 检测路径 / JNI 类名）；.data delta=-0x8000 | Round 438 |
| 659 | `NATIVE.md` §10.90 补充 27 | — | **字符串解密方法**：818 调用点 + seed 暴力搜索 + 形态评分；seed 由运行时参数传入存在多解 | Round 438 |
| 657 | `NATIVE.md` §10.90 补充 26 + `frida/probe_string_decoder.js` | — | **JDG 字符串解密器 0x8e9dc**：`out[i]=key[i]^(seed+3i)`；解释静态字面量缺失；init 期解密缓存，签名期 0 调用 | Round 437 |
| 656 | `NATIVE.md` §10.90 补充 25 + `frida/probe_hmac_fp.js` | — | **HMAC 真实调用栈**：0x97980/0x976ec=签名逻辑函数；链 JNI→0xb4968→0x9707c→0x97980→0xf9b5c→0x10568c→0x1067ec→HMAC | Round 436 |
| 655 | `NATIVE.md` §10.90 补充 24 + `frida/probe_appenders.js` | — | **b5 写入路径排查**：11 个 appender 0 条 64-hex → b5 可能内联 hex 转换；需定位内联转换循环（hex 表 @0x661b0） | Round 435 |
| 654 | `NATIVE.md` §10.90 补充 23 + `frida/probe_full_crypto.js` + `captured/evidence/b5_json_draft_VERIFY6.json` | — | **重大突破**：0x8c1f8=MD5（实测一致）；组装顺序 MD5(canon)→HMAC→JSON(含b5)→MD5(JSON)→HMAC→b6；b5 仍缺最后变换 | Round 434 |
| 653 | `NATIVE.md` §10.90 补充 22 + `frida/probe_dispatch_strings.js` | — | **分发参数=栈结构**；AES(明文=HMAC输出) 与 HMAC/SHA256(key,canonical变体) 假设均排除；b5 候选空间收敛 | Round 433 |
| 652 | `NATIVE.md` §10.90 补充 21 + `frida/probe_hmac_verify.js` | — | **HMAC 精确采样**：2 路同 key 不同 msg，输出≠b5；穷举 XOR/SHA256/HMAC/字节序/b6 组合全不匹配 → b5 仍缺一环 | Round 432 |
| 651 | `NATIVE.md` §10.90 补充 20 + `frida/probe_json_builder.js` | — | **jdgs JSON 组装链发现**：0x8dxxx 为 JSON 构建器（逐字段/键名）；b5 以 hex 形式进入构建器 → b5=hex(HMAC 输出) 可能性极高 | Round 431 |
| 650 | `NATIVE.md` §10.90 补充 19 + `frida/probe_dispatch_targets.js` | — | **调度 trampoline 目标清单**：0x108000 分发 37 个函数（含 HMAC×2、0x8c840/0x8c1f8、0x8d13c/0x8daf0 等 crypto 区）；下一步逐函数分类 | Round 430 |
| 649 | `NATIVE.md` §10.90 补充 18 + `frida/probe_diff_calls.js` | — | **HMAC 调用链定位（突破）**：调用图差异分析找到 17 个 canonical 相关函数；0x8b408=HMAC(36B key,16B msg)→32B；调用者 0x1062b8=jdgs 计算核心 | Round 429 |
| 647 | `NATIVE.md` §10.90 补充 16 + `frida/probe_sha1_calls.js` | — | **SHA1 实现定位**：压缩 0x8a074（K 常量 mov/movk 内联）、init 0x89d90、final 0x89ee4、one-shot 0x89d08；签名期 0 调用 | Round 428 |
| 648 | `NATIVE.md` §10.90 补充 17 + `frida/probe_stalker_thread.js` | — | **Stalker 独立线程崩溃**：Stalker 与 Java 线程/ART 不共存；b5 路线收敛为 patch libjdg / unidbg | Round 428 |
| 646 | `NATIVE.md` §10.90 补充 15（外部研究对照） | — | **b5 与 SHA1/白盒查表**：公开研究表 dword_7FB88 首项=Te0[0] 与本仓库 0x59dc0 同族；b5 疑为 SHA1 白盒查表 20B+12B 拼接 | Round 427 |
| 645 | `NATIVE.md` §10.90 补充 14（标准 AES T 表定位） | — | **重大进展**：0x59da8=标准 AES Te0、0x599a8/0x595a8=Td0 变体；仅 0x88408 引用 → 该函数为 AES 实现；b5 或为标准 AES 输出 | Round 426 |
| 644 | `NATIVE.md` §10.90 补充 13 + `frida/probe_vtable_15ad70.js` | — | **0x15ad70 表排查**：为引用计数/句柄辅助 vtable（0x95394/0x953b4/0x953c4），非密码学原语 | Round 425 |
| 643 | `NATIVE.md` §10.90 补充 12 + `frida/probe_vm_calls.js` | — | **VM 假说排除**：签名期 Java 侧 102/36 调用 0 次 → b5 由原生加密路径产生（非 VM） | Round 424 |
| 641 | `reports/B5_B6_RE.md`（b5/b6 逆向专题 + 路线图） | — | **b5/b6 专题文档**：汇总全部事实/负结果/工具/5 步 RE 路线（白盒 AES/动态校验/patch/unidbg） | Round 423 |
| 642 | `NATIVE.md` §10.90 补充 11（JNI 索引表） | — | **JNI 表索引**：GetByteArrayElements=184(0x5C0)、GetArrayLength=171(0x558)、NewStringUTF=167(0x538) | Round 423 |
| 640 | `NATIVE.md` §10.90 补充 10 + `frida/probe_wide_functions.js` | — | **2437 函数广覆盖 hook**：398 子集 0 hits → canonical 指针不经寄存器传入；需 leaf/逐层/patch 路线；ensure_frida 加 su 0 回退 | Round 422 |
| 639 | `NATIVE.md` §10.90 补充 9 + `frida/probe_stalker_calls.js` | — | **Stalker/Env 方案失败**：Stalker 插桩崩溃、Env 数组 API 不可用、JSON 字面量加密无 xref；建议返回路径 dump / patch libjdg / unidbg | Round 421 |
| 638 | `NATIVE.md` §10.90 补充 8 + `frida/probe_canonical_readers5.js` | — | **Bridge.main 参数纠正**（code 在 w2、数组 x3）+ 预热策略使 MAM 命中签名线程；读取指令 PC 仍未取到 | Round 420 |
| 637 | `NATIVE.md` §10.90 补充 7 + `frida/probe_canonical_readers3.js` | — | **读取者定位进展**：Bridge.main 监控可靠但 MemoryAccessMonitor 只报首次访问、无 PC；JNI 走直指针不经 memcpy → 需 Stalker/JNI 表项方案 | Round 419 |
| 636 | `NATIVE.md` §10.90 补充 6 + `frida/probe_101_leave_check.js` | — | **Frida 坑**：101 handler 尾部跳转返回 → onLeave 不触发；监控须挂 Bridge.main/dispatch；env.getByteArrayElements 直调不可用 | Round 418 |
| 635 | `NATIVE.md` §10.90 补充 5 + `frida/probe_canonical_readers.js` | — | **canonical 内存监控实测**：Memory.scan+MemoryAccessMonitor 可用；101 内 2 处命中同页（native 直用 Java 指针）；读取者 backtrace 采集待修 | Round 417 |
| 634 | `NATIVE.md` §10.90 补充 4 + `tools/ensure_frida.sh` | — | **b5 定位路线规划**：JNI 入口未导出；改用 Memory.scan + MemoryAccessMonitor 捕捉 canonical 读取者；新增 frida 保活脚本 | Round 416 |
| 633 | `NATIVE.md` §10.90 补充 3 + `frida/probe_aes_state2.js` | — | **0x88408=白盒表初始化**：3 次调用输入前缀恒定、输出 128B 相同；逐请求加密走自定义 T 盒未定位 | Round 415 |
| 632 | `NATIVE.md` §10.90 补充 2 + `frida/probe_aes_state.js` | — | **标准 AES S 盒确认**：0x58980=S 盒复制表、0x58c80=逆 S 盒；AES+已知 key/明文穷举全不匹配 → b5 为白盒 AES | Round 414 |
| 631 | `NATIVE.md` §10.90 补充 + `tools/extract_whitebox_aes_tables.py` | — | **白盒 AES 表定位**：0x599a8=AES Td0 类表（99 word）、0x595a8 另一字节序、0x59dc0 白盒 T 盒；0x88408 为 AES 状态函数 | Round 413 |
| 630 | `NATIVE.md` §10.90（白盒 AES 对照） | — | **b5/b6 白盒 AES 结论**：本地 libjdg 0x59dc0 特征表与公开研究一致；b5=2×AES 块确定性、b6 含时间；破解需逆向 T 盒 | Round 412 |
| 629 | `reports/RESTORATION_STATUS.md` §六（全量验证矩阵） | — | **全量验证 10 项**：门禁 PASS、b4 9/0、实时 jdgs 11/11、Android 28 测试、分发表/JNI/密码学表、farm_verify PASS | Round 411 |
| 628 | `NATIVE.md` §10.89 + `frida/probe_101_calls.js` | — | **101 handler 调用结构**：49 次直接 bl 以 JNI 助手为主；0x9587c 主处理/0xcf0a0 JNI 调用；b5 在更深层 | Round 410 |
| 627 | `NATIVE.md` §10.86 补充 6（sprintf 排查） | — | **b5 格式化点排查**：hook sprintf@plt 0 条匹配 → jdgs JSON 非 libc sprintf 拼接；b5 不在已 hook 路径 | Round 409 |
| 626 | `NATIVE.md` §10.86 补充 5 + `frida/probe_md5.js` + `tools/b5_length_extend_range.py` | — | **MD5 排除 + 长度扩展到 1024**：签名不用 MD5；SHA256(secret‖canonical) secret≤1024 全不匹配 | Round 408 |
| 625 | `NATIVE.md` §10.87 修正 + §10.88（MD5 线索） | — | **密码学表修正**：0x15a558=SHA256 压缩内部跳转表（非第二哈希）；MD5 IV@0x5b350 待定位调用点 | Round 407 |
| 624 | `NATIVE.md` §10.87 + `tools/enumerate_crypto_tables.py` | — | **密码学函数表枚举**：SHA256 vtable@0x155530、第二哈希家族@0x15a558、分组处理@0x15a350；HMAC 用 SHA256 表 | Round 406 |
| 623 | `NATIVE.md` §10.86 补充 4 + `frida/probe_hmac_init.js` | — | **HMAC 36B 设备 key 实测**：vtable=SHA256 家族；每次签名 2 次 HMAC init；排除 sha256(key)/HMAC(key,canonical) 等 | Round 404 |
| 622 | `NATIVE.md` §10.86 补充 3 + `captured/evidence/b5_sha256_trace2_2026-12-13.log` | — | **签名 4 次 HMAC 实测**：共用 36B key；消息 16B 随机；b5 不在 4 个输出中 → 另一条哈希路径 | Round 403 |
| 621 | `NATIVE.md` §10.86 补充 2 + `captured/evidence/b5_sha256_trace_2026-12-13.log` | — | **b5 哈希链追踪**：HMAC key=36B 变换值、内层 16B；b5 不在已捕获 SHA256 final 中（存在 vtable 路径待 hook） | Round 402 |
| 620 | `NATIVE.md` §10.86 补充 + `tools/b5_length_extend.py` | — | **b5 长度扩展实验**：128 个 secret 长度候选全部不匹配 → 排除 SHA256(secret‖canonical)；b5 为内部密钥摘要 | Round 401 |
| 619 | `NATIVE.md` §10.86 + `frida/probe_b5_oracle.js` + `captured/b5_oracle_cases_2026-12-13.jsonl` | — | **b5/b6 受控实验**：os.a.A().D() 签名 oracle；b5 只依赖 canonical（跨时间一致）、b6 依赖时间；空输入 -4111 | Round 400 |
| 618 | `NATIVE.md` §10.85 补充 2 + `tools/parse_class_owners.py` | — | **105/107 运行时常量**：ts.c.f().e()→"@A0…" UMID；ts.a.C().get()→""；语义名≠运行时混淆名；v2 无重复类名 | Round 399 |
| 617 | `NATIVE.md` §10.85 补充（同名类冲突） | — | **运行时探针限制**：APK 跨 dex 同名混淆类（ts/c 等）导致 Java.use 解析冲突；105/107 需经 dispatch hook 观察 | Round 398 |
| 616 | `reports/RESTORATION_STATUS.md` | — | **还原完成度盘点**：已完成 5 大类（签名链路/native/APK/风控/工具链）+ 剩余缺口（b5/b6、Aura、readable 比例、TEE 真机） | Round 397 |
| 615 | `frida/hook_sha256_oneshot.js` + `captured/farm_signed_session_2026-12-13.jsonl` | — | **一次性 SHA-256 与 101 无关**：0x8c4f4 hook 0 命中；11 条请求 8 签名 + ignore 名单/非 API 默认；签名范围规则再验证 | Round 396 |
| 614 | `NATIVE.md` §10.82 补充 3 + `frida/hook_hmac_entry.js` | — | **HMAC 入口侦察**：0x8b1b8 参数 x2=36、x1=36B 变换后二进制（疑 UUID 加密哈希）；非 canonical 入口 | Round 395 |
| 612 | `NATIVE.md` §10.82 补充 2 + `frida/hook_sha256.js`/`hook_hmac_sha256.js` | — | **libjdg HMAC-SHA256 侦察**：pad 0x36/0x5c 特征、IV 0x15a434、init 0x8c59c；HMAC 输入 16B 随机/32B 零；与 canonical 无关 | Round 394 |
| 613 | `reports/AURA_BUNDLE_VERIFY_ERROR.md` | — | **Aura bundle VerifyError 调查**：jdlivelistlib 类不在重建 smali（来自 Aura bundle），疑为 bundle/ClassLoader 兼容问题 | Round 394 |
| 611 | `NATIVE.md` §10.82 补充（SHA-256 定位） | — | **libjdg SHA-256 定位**：IV vaddr 0x15a434，init 引用 0x8c59c；为 b5/b6 hook 提供目标 | Round 393 |
| 610 | `NATIVE.md` §10.85（通道契约总表） | — | **101–109 通道契约**：Java 入口/参数形状/返回实测/native handler 一览；Integer→错误码、统一 result[0] | Round 392 |
| 609 | `NATIVE.md` §10.84（b8 与 CcManager 通道） | — | **jdgs b8 还原**：CcManager.invoke(0x20100, b5+b6+b7)→0x0|…→追加 b8；[6]=0x20200(functionId)；模拟器无 b8 | Round 391 |
| 607 | `NATIVE.md` §10.82（b5/b6 排除分析） | — | **jdgs b5/b6 未解**：10+ 种 canonical/HMAC/b4 派生假设全部排除；疑似 native 内部哈希，待 101 handler 深挖 | Round 390 |
| 608 | `NATIVE.md` §10.83（cmd12 证据说明） | — | **cmd12 过滤日志不触发的解释**：maps 已在 open 层重定向净化；验证应看 `.maps_clean` grep frida=0 | Round 390 |
| 606 | `captured/farm_verify_2026-12-13.jsonl`（farm_verify 完整流程） | — | **farm_verify 全流程 PASS**：9 请求 = 7 API 全签名 + 1 api-ignored 未签名 + 1 资源默认；与签名范围规则一致 | Round 389 |
| 605 | `NATIVE.md` §10.77（D() 守卫与 [6] 派生） | — | **101 D() 守卫还原**：null→null、未就绪→缓存错误码 ps/c.f；[6]=u()/N() 经 CcManager 从 canonical 派生 | Round 388 |
| 603 | `tools/farm_verify.py` | — | **Farm 一键验证工具**：实例就绪→adb→frida-server→mask 启动→同意→抓包→签名范围校验；实测 PASS | Round 387 |
| 604 | `NATIVE.md` §10.74 补充 4 + `frida/risk_control_mask.js`（类型修复） | — | **mask 返回值类型安全修复**：原地替换 Object[0]；cmd38 用 boxed Integer；修复 frida-java-bridge 返回类型错误（0 错误） | Round 387 |
| 602 | `NATIVE.md` §10.77（101 错误码） | — | **101 耗时错误码**：指纹空→-6101（8 段占位）、非空→-1104（正常标记） | Round 386 |
| 600 | `NATIVE.md` §10.81（JNI 助手层） | — | **libjdg JNI 转换助手层**：0xc2224/0xc2598/0xc2898/0xc26c4 语义归纳；104/105/106/107 共用 | Round 385 |
| 601 | `readable/com/jd/security/jdguard/scene/JdgDeviceInfoDispatcher.java`（实测语义表） | — | **102 分发表实测语义**：cmd5/10/12/13/14/15/16/17/20/22/28/29/34/35/36/38/39 真实返回值与语义 | Round 385 |
| 599 | `reports/RISK_MASK_AB_TEST.md` §6（固定序列复测） | — | **风控页 A/B 复测**：固定序列下无 mask/mask 均未复现 JDRiskHandle；判据改为 JDG 扫描拦截日志 | Round 384 |
| 598 | `tools/verify_signature_scope.py` + `check_all` 第 16 项 | — | **签名范围回归门禁**：API 全签名/资源全默认 -3107；277 样本校验通过 | Round 383 |
| 597 | `readable/com/jd/security/jdguard/sign/JdGuardSignPipeline.java`（hs/e 方法级） | — | **签名构建器还原**：buildUriBuilder/normalizeUriPath/collectParams/isBodyHashIncluded/sortAndFilter/formatParams/encodeValue 全部实现；删除重复占位 | Round 382 |
| 596 | `NATIVE.md` §10.74 补充 3 + `frida/risk_control_mask.js` | — | **mounts 脱敏**：102 cmd34/35 返回空（防 /proc/mounts 泄露）；实测首页正常、cmd5 拦截 + maps 净化 2128 行 | Round 381 |
| 595 | `NATIVE.md` §10.80（104 加密实测） | — | **104 加密通道实测**：`ps.j.a` 确定性（同明文同输出）、Base64 输出（16/24 字符）、与 0x89640 Base64 helper 吻合 | Round 380 |
| 594 | `NATIVE.md` §10.78 补充（104 handler 调用分析） | — | **104 handler 内部调用**：60 次 bl，JNI 助手 0xc2224/0xc2598×14/0xc2898/0xc26c4 + 位运算 0x89640（疑似 Base64） | Round 379 |
| 593 | `NATIVE.md` §10.79（签名链触发与范围） | — | **签名链完整还原**：ParamBuilder→doSignUsingJdGuard→genSign→101；bodyParam 来源解释 canonical body 哈希；签名范围/ignore 名单/资源请求默认 -3107 | Round 378 |
| 592 | `captured/farm_postconsent_api_2026-12-13.jsonl` + `NATIVE.md` §10.76（最终修正） | — | **-3107 最终结论**：按类型拆解——client.action API 6/6 签名；mpaas 资源 247/247 默认；签名仅覆盖 functionId API（排除 ignoreJDGuardList） | Round 377 |
| 591 | `readable/com/jd/security/jdguard/engine/JdGuardSigner.java`（101 方法注释）+ `tools/verify_live_jdgs.py`（签名统计） | — | **101 方法级注释**：x()占位/-6101、w()空串归一、O()与 e5 同源；校验工具输出签名 functionId 统计（3/250） | Round 375 |
| 589 | `NATIVE.md` §10.76 补充（签名范围） | — | **-3107 再修正**：同意后 247/253 仍为默认；250 functionId 中仅 3 个 universal* 被签名 → 签名范围限定 | Round 374 |
| 590 | `captured/farm_postconsent_2026-12-12.jsonl` + `captured/live_canonical_postconsent_2026-12-12.jsonl` | — | **同意后 canonical 配对**：61 样本/253 请求 → 5 条字节级匹配（body JSON 规则） | Round 374 |
| 588 | `NATIVE.md` §10.76 补充（时间线） | — | **-3107 时间线实证**：隐私同意前请求全部 -3107（0-20s 13/16、244/248），同意后全部 JSON；采集应从同意后开始 | Round 373 |
| 586 | `NATIVE.md` §10.77（101 七元组） | — | **101 七元组构造对齐**：x()/w()/y()/O()/F() 来源 + 占位串/可选[6]；初始化前 [1]=8 段 `-` 占位 | Round 372 |
| 587 | `NATIVE.md` §10.78（104/107 handler） | — | **104/107 handler 运行时语义**：104=加密 byte[]→byte[]；107=DLB 配置读 `[0]→""`；helper 0xc2598/0xc2898/0xc2224 | Round 372 |
| 585 | `captured/evidence/jd30_dispatch_handlers_all.log` | — | **108/109 通道运行时验证**：9 个 handler 全部命中；109 写入 token 后 isTokenValid/verify 均 true；108 UUID 读取返回 null | Round 371 |
| 584 | `NATIVE.md` §10.75.6（扩展通道） | — | **扩展通道解析**：code>998 分支；999→0xa3b98、1997→0xa393c、1998→0xa3bc0、1999→0xa39ac；Java 侧无调用点 | Round 370 |
| 583 | `NATIVE.md` §10.76（-3107 语义） | — | **jdgs 默认占位值 -3107 追查**：EncryptHeaderController 无条件默认头；实测 257/266；不是错误码/缓存 | Round 369 |
| 582 | `frida/hook_dispatch_handlers.js` + `captured/evidence/jd30_dispatch_handlers.log` | — | **分发表运行时验证**：9 个 handler 入口 hook；101–107 实测命中（103/105/101/107/104/102/106），108/109 待触发；mask 同进程生效 | Round 368 |
| 581 | `NATIVE.md` §10.75 + `tools/parse_libjdg_dispatch.py` | — | **libjdg Bridge.main 通道分发表**：switch(code-101) 9 项跳转表；101→0xa37dc、102→0xa3b18、104→0xb874c、107→0xb9aec…；default 0xb3040 | Round 367 |
| 580 | `android/core-algorithms/src/main/java/com/jd/reverse/algorithms/CanonicalBuilder.java` | — | **canonical 完整规则落地**：`buildFromRawQuery`（URL 解码→URLEncoder→转义→排序）；`CanonicalRawQueryTest` 2 用例；Android 28 测试全绿 | Round 366 |
| 579 | `captured/live_canonical_jd30_2026-12-12.jsonl` + `captured/farm_run_pair_jd30_2026-12-12.jsonl` | — | **jd30 同轮 canonical**：60 条 canonical / 264 条请求 → 5 条字节级匹配；发现 jdgs 缓存复用现象 | Round 365 |
| 578 | `readable/com/jd/security/jdguard/body/SvrtkConfigListener.java` | `qs.k` 语义化 | **SVRTK 服务端 token 配置回调接口**（`applySvrtkConfig(JSONObject)`，实现方 `ys.SvrtkManager`，native Bridge 109） | Round 364 |
| 577 | `frida/hook_bridge_native.js` + `captured/evidence/jd30_mask_init_scan.log` | — | **观测与 mask 共存**：native 层 libjdg+0xa227c 观察通道；mask cmd20/cmd38 屏蔽；初始化扫描实测 cmd5 拦截 + maps 重定向 | Round 363 |
| 575 | `reports/RISK_MASK_AB_TEST.md` + `captured/evidence/jd30_*.png` | — | **风控屏蔽 A/B 实测**：错误顺序→JDRiskHandleActivity 验证页；仅 mask→首页无风控；cmd5/maps 净化是关键路径 | Round 362 |
| 576 | `captured/farm_jd30_2026-12-12.jsonl` + `frida/risk_control_mask.js`（maps 净化） | — | **jd30 新实例复现**：deobf v2 安装运行、风控屏蔽、jdgs 抓包 269 条（8 有效，b4 8/8 一致） | Round 362 |
| 574 | `NATIVE.md` §10.73/§10.74 + `frida/risk_control_mask.js`（增强） | — | **JDG 102 子命令表 + maps 净化**：cmd5 模拟器检测拦截、cmd12 maps 重定向净化（2152 行，frida 0 行） | Round 361 |
| 573 | `NATIVE.md` §10.72.4（109 通道） | — | **109 通道追查**：`ys/c` 实现 `qs.k`，桥方法调 `Bridge.entry(109,args)`，子命令 1/2/3（void/int/bool），运行时观测 args=[2] | Round 360 |
| 572 | `NATIVE.md` §10.72 + `captured/bridge_channels_2026-12-12.jsonl` | — | **Bridge.main 通道分发**：291 次调用实测（102×224/101×55/104×5/103×2/106×2/105/107/109），语义与 readable 对照确认 | Round 359 |
| 571 | `reports/JNI_TABLES.md` + `tools/gen_jni_tables.py` | — | **JNI 静态表总表**：扫描 105 个 64 位 .so，还原 **1,326 条**静态注册 native 方法（28 个库，含 TaroHost 371/conscrypt 334/yoga 93…） | Round 358 |
| 570 | `tools/parse_jni_table.py` + `NATIVE.md` §10.71 | — | **静态 JNINativeMethod 表还原**：libjdg（Bridge.main 1 项，fn 0x1a227c）/ libjdJmaEncryptUtil（4 项）/ libAntiCheat（10 项） | Round 357 |
| 569 | `frida/dump_canonical_full.js` + `captured/live_canonical_bytes_2026-12-12.jsonl` | — | **canonical 同轮字节级配对**：43 条 canonical 字节样本 + 9 条同轮请求 → 4 条完全匹配（消除跨会话漂移） | Round 356 |
| 568 | `tools/deobf_pipeline_v2.py` + `reports/DEOBF_REBUILD_V2.md` | — | **deobf 重建 v2（修复 VerifyError）**：全局描述符一致替换 + 碰撞检测；9 dex/105,628,062 B/sha256 916a9bb6…；模拟器首页验证通过 | Round 355 |
| 566 | `NATIVE.md` §10.70 + `captured/live_canonical_2026-12-12.jsonl` | — | **实时 canonical 规则确认**：Frida hook `os.a.Z` 抓 38 条原文；参数编码/排序/body 哈希规则实测；6 条逐字节配对一致 | Round 354 |
| 567 | `tools/verify_live_canonical.py` + `frida/dump_canonical.js` | — | **canonical 实时校验工具**：HTTP 请求 ↔ canonical 原文配对（body JSON/原始 body 哈希规则） | Round 354 |
| 565 | `NATIVE.md` §10.69 + `captured/farm_jdgs_live_2026-12-12.jsonl` | — | **jdgs 实测字段扩展**：e6=4×LE32 时间戳、e7 空、e5=`@A0`+base64(32B)、e2 12 段结构 | Round 353 |
| 563 | `frida/risk_control_mask.js` + `reports/FARM_LIVE_JDGS.md`（新） | — | **Android Farm 实例 + 风控屏蔽 + 实时 jdgs 验证**：jd29（API31/arm64）创建可用；Build/props/文件伪装；**11/11 实时 jdgs 解码+重编码逐字节一致**；发现 payload e6/e7 | Round 352 |
| 564 | `tools/verify_live_jdgs.py` + `captured/farm_jdgs_live_2026-12-12.jsonl` | — | **实时 jdgs 校验工具**：读取 Farm 抓包 → b4 解码/重编码比对 → 字段组合分布 | Round 352 |
| 561 | `android/app/src/main/java/com/jd/reverse/app/MainActivity.java`（jdgs 演示 + Release v1.1） | — | **Demo 增强**：新增「构建 jdgs 头」按钮（canonical→101→b1..b7 展示）；APK 42,538 B 发布 android-demo-v1.1 | Round 351 |
| 562 | `android/core-jdg/src/test/java/com/jd/reverse/jdg/JdgsRealCanonicalTest.java` | — | **真实 canonical 回归**：9 条样本 → jdgs 头（7 字段完整）；测试总数 25 → 26 | Round 351 |
| 558 | `android/core-jdstat/src/main/java/com/jd/reverse/jdstat/JdStatFieldSemantics.java`（新类） | — | **字段语义表**：249 字段 → 类别/来源（生成自 FIELD_SEMANTICS.md）+ 2 测试 | Round 350 |
| 559 | `android/core-jdg/src/main/java/com/jd/reverse/jdg/JdgsRequestBuilder.java` + `BridgeChannel.java`（新类） | — | **jdgs 头构建器**（canonical→101→b1..b7）+ Bridge 通道枚举 + 5 测试；测试总数 21 → 25 | Round 350 |
| 560 | `tools/check_ci_yaml.py`（门禁第 15 项） | — | **CI YAML 校验**：pyyaml 解析 + 必需 job/step 检查（python-gates / android） | Round 350 |
| 557 | `reports/ANDROID_PROJECT_VERIFICATION.md` | — | **合格 Android 项目终验**：命名全清零/21 测试/14 门禁/CI 落库 | Round 349 |
| 555 | `docs/NAMING_CONVENTION.md`（新文档） | — | **命名规范与自动化治理**：目标表/命名标准/9 个治理工具/5 条原则/排查表 | Round 348 |
| 556 | `android/core-jdg/`（BridgeChannel + JdgsHeaderParser） | — | **Android 模块扩展**：Bridge 通道枚举 + jdgs 头解析器 + 3 测试（总数 18 → 21） | Round 348 |
| 554 | `tools/check_semantic_consistency.py`（新门禁第 14 项） | — | **语义一致性收尾**：修复 14 处构造器名≠类名、2 处重复内部类（Base64/JDFrescoUtils）；构造器不匹配 0 | Round 347 |
| 553 | `tools/rename_fields.py` + `tools/fix_char_literals.py` + `tools/fix_inner_class_ctors.py` | — | **命名清零（最终）**：字段 1,226 → 语义/唯一名；修复 12 处非法转义、13 处内部类构造器、19 处字符串转义损坏；**短名文件 0 / 变量 0 / 单字符方法 0** | Round 346 |
| 551 | `tools/rename_interface_methods.py` + `tools/fix_constructor_names.py` | — | **接口传播/构造器修复/签名回退命名**：单字符方法 487 → 0；39 处构造器名修复；39 个接口方法传播 | Round 345 |
| 552 | `reports/NAMING_AUDIT.md`（最终基线） | — | **命名里程碑**：短名文件 0 / 单字符方法 0 / 变量 16,561（下一目标） | Round 345 |
| 550 | `tools/rename_methods.py`（第三批 60 文件/133 方法） | — | **单字符方法语义化第三批**：javadoc 解析扩展（原方法 X()：描述）+ 词表扩充（引擎/状态/环境/网络/位置等 60 词）；单字符方法 616 → 489 | Round 344 |
| 548 | `tools/rename_methods.py`（全仓 110 文件/310 方法） | — | **单字符方法语义化第二批**：全仓批量（com/jd/stat/security、common、jingdong/*、web/sdk 等）；单字符方法 1,012 → 616 | Round 343 |
| 549 | `readable/com/jd/security/jdguard/body/JdgDeviceInfoBridge.java`（新接口） | `qs.a`（38 命令） | **Bridge 102 接口重建**：38 个命令方法按 cmd 命名（deviceInfo0–37/getSdkVersion/collectSensorFrequencies）；dispatcher 方法同步重命名 + `substitute`/M→dispatchCommand | Round 343 |
| 547 | `tools/rename_methods.py`（50 文件/393 方法） | — | **单字符方法语义化**：中文 javadoc 短语 → 英文（读取/存入/收集/通知/注册等词表）；单字符方法 **1,331 → 1,012** | Round 342 |
| 546 | `tools/fix_java_escapes.py` + `tools/check_java_parse.py` | — | **Java 语法全量可解析**：修复 12 处非法转义 + 13 个 `??` 占位类型；1,360 文件 javalang 全通过（新门禁第 12 项） | Round 341 |
| 545 | `tools/rename_variables.py`（735 文件重命名） | — | **反编译变量批量语义化**：i11→index、str2→text2、bArr→bytes、jSONObject→json、th2→error2 等；变量违规 **48,310 → 16,561** | Round 340 |
| 543 | `readable/com/jd/stat/common/UniqueIdManager.java` 等（21 个工具类） | — | **工具类语义化**：common 5 + ccc 8 + jdmp 4 + mta 4（UptimeReader/UniqueIdManager/ConnectivityUtils/RootCommandRunner/SequenceIdGenerator/JdgEventReporter/XxTeaCipher/Base64Codec 等） | Round 339 |
| 544 | `readable/com/jingdong/jdsdk/widget/ToastTextWidthFixer.java` 等（8 个） | — | **短名文件清零**：最后 8 个短名类语义化（ToastTextWidthFixer/CharacterEncoder/CookieManagerHolder/BundleSettingProvider 等），**短名文件 362 → 0** | Round 339 |
| 541 | `readable/com/jd/stat/common` 等（22 空 synthetic 删除） | — | **空 synthetic 类清理**：22 个 `class X {}` 占位类（未引用类型）删除 | Round 338 |
| 542 | `readable/com/jd/security/jdguard/body/JdgBodyProvider.java`、`readable/com/jd/security/ccc/CcErrorCallback.java` 等（15 个改名） | — | **接口/微类语义化**：JDG 请求体接口、CCC 回调接口、Jdmp 消息类、设备信息任务、MTA 默认参数桥等 15 个 | Round 338 |
| 539 | `readable/com/jd/stat/common/DeviceEnvironmentInfo.java` 等（37 副本删除） | — | **INDEX 模糊映射去重**：t→DeviceEnvironmentInfo、d→AppInfoUtils、w→ScreenShotListenManager 等 37 个重复副本删除，改写 384 处引用 | Round 337 |
| 540 | `tools/name_synthetic_classes.py` + 7 个 synthetic 类改名 | — | **synthetic 微类命名**：ScreenCaptureCallbackTypeCheck、WebStorageFactory、VarSendSysDataInvoker 等 7 个，改写 9 处引用 | Round 337 |
| 536 | `readable/com/jd/stat/common/relinker/elf/ElfParser.java` 等（11 短名清除） | — | **elf 包短名清零**：a/b/c/e/f/g/h/j/k/l/m → ElfSectionHeader32/64/ElfStructureBase/ElfProgramHeader/ElfDynamic/Elf32·64Header/ProgramHeader/Dynamic（重复副本删除） | Round 336 |
| 537 | `readable/com/jd/stat/security/jma/feature/IsPipeExistProvider.java` 等（19 个改名） | — | **provider 重命名收尾**：feature 包短名 provider 清零 | Round 336 |
| 538 | `readable/com/jingdong/web/sdk/{c,d}/`（7 个改名） | — | **web sdk 短名语义化**：c→WebSdkMarker、cWrapper→WebSdkMarkerImpl、a→WebViewErrorToken、e→WebViewEventQueue 等 | Round 336 |
| 533 | `readable/com/jd/stat/common`（-18 副本） | — | **短名删除第六批（收尾）**：18 个重复结构副本（common/b→AndroidIdFallbackReader、common/c→CheatAppDetector 等），改写 361 处引用；**delete 计划清零** | Round 335 |
| 534 | `readable/com/jd/stat/security/jma/feature/IsPipeExistProvider.java` 等（20 个改名） | — | **provider 重命名第五批**：v0→IsPipeExistProvider 等，改写 16 处引用 | Round 335 |
| 535 | `readable/com/jd/security/ccc/BackForegroundListenerDelegate.java` 等（15 个） | — | **manual 重命名第二批**：web sdk c/d/e/f 与 ccc 包短名类 → 父类语义名，改写 43 处引用 | Round 335 |
| 530 | `readable/com/jd/stat`（-20 副本） | — | **短名删除第五批**：20 个重复结构副本（send/d→DeviceDynamicInfoSender、devproperties/a→PropertyReader 等），改写 183 处引用 | Round 334 |
| 531 | `readable/com/jd/stat/security/jma/feature/SerialProvider.java` 等（20 个改名） | — | **provider 重命名第四批**：o2→QipaProvider、o6→SerialProvider、o8→WefProvider 等，改写 14 处引用 | Round 334 |
| 532 | `readable/com/jingdong/web/sdk/g/WebResourceRequestWrapper.java` 等（20 个） | — | **manual 重命名首批**：web sdk g 包短名类 → 父类/接口语义名（WebViewClient→JdWebViewClient 等），改写 130 处引用 | Round 334 |
| 528 | `readable/com/jd/stat`（-18 副本） | — | **短名删除第四批**：18 个重复结构副本（feature/e→FeatureFieldRegistry、utils/h→JdStatLogger 等），改写 236 处引用 | Round 333 |
| 529 | `readable/com/jd/stat/security/jma/feature/ProxyInfoProvider.java` 等（15 个改名） | — | **provider 重命名第三批**：f7→ProxyInfoProvider、i0→IsQEmuDriverExistProvider、g2→QdlvProvider 等，改写 17 处引用 | Round 333 |
| 526 | `readable/com/jd/stat/{security,common}`（-15 副本） | — | **短名删除第三批**：15 个重复结构副本（feature/j,h、utils/f、send/i、hookdetect/d 等），改写 118 处引用 | Round 332 |
| 527 | `readable/com/jd/stat/security/jma/feature/RADIOProvider.java` 等（12 个改名） | — | **provider 重命名第二批**：b5→RADIOProvider、b6→IpAddressProvider、d3→DisplayProvider 等，改写 35 处引用 | Round 332 |
| 524 | `tools/rename_feature_providers.py` + `feature/AwelProvider.java` 等 | — | **provider 批量重命名**：5 个单字母 provider ↔ 字段名映射（a0→AwelProvider 等），改写 18 处引用 | Round 331 |
| 525 | `readable/com/jd/stat/common`（-12 副本） | — | **短名删除第二批**：12 个重复结构副本（z0/e0/d0/alter·h/f/g/d/callback·a/utils·l/m/g/s1），改写 56 处引用 | Round 331 |
| 523 | `tools/rename_java_classes.py` + `tools/check_dangling_refs.py` | — | **短名文件治理执行器**：删除 8 个重复结构副本、改写 139 处引用（FQN 残留 0）+ 悬空引用基线（57 项，新增 0） | Round 330 |
| 522 | `tools/check_android_style.py` + Release `android-demo-v1.0` | — | **风格门禁 + Demo APK 发布**：行宽/Tab/行尾/package 检查（0 违规）；APK sha256 6f46fc26… | Round 329 |
| 521 | `.github/workflows/ci.yml` + `tools/check_android_naming.py` | — | **CI 与命名门禁**：python-gates + android 两 Job；android/ 命名违规 0 并纳入 check_all（第 9 项） | Round 328 |
| 520 | `android/core-common/` + `android/app/`（新模块 + Demo APK） | — | **Android 工程完整化**：4 模块 14 测试全绿；app-debug.apk（27 KB）安装启动 Demo 成功 | Round 327 |
| 519 | `android/core-jdg/` + `android/core-jdstat/`（新模块） | — | **Android 核心模块**：101 签名组装（`JdgsSigner`）+ 251 特征字段 + 84 CCF 配置；12 测试全绿 | Round 326 |
| 518 | `android/`（Gradle 工程 + `core-algorithms` 模块 + 6 个 JUnit 用例） | — | **合格 Android 工程落地**：`gradle :core-algorithms:test` 全绿（b4 真实样本/canonical/hex） | Round 325 |
| 517 | `docs/ANDROID_PROJECT_PLAN.md` + `tools/naming_audit.py` + `tools/plan_renames.py` | — | **合格 Android 项目改造启动**（基线：短名 362/变量 48,310/单字符方法 3,344；256 轮路线） | Round 324 |
| 515 | `readable/com/jingdong/jdsdk/utils/NetUtils.java` | `com.jingdong.jdsdk.utils.NetUtils` | 网络类型/运营商工具（2g–5g/wifi/离线/代理） | Round 323 |
| 516 | `readable/com/jingdong/jdsdk/utils/Md5Encrypt.java` | `com.jingdong.jdsdk.utils.Md5Encrypt` | MD5 工具（文件/字符串/bytes/hex） | Round 323 |
| 513 | `readable/com/jingdong/jdsdk/utils/SerializableContainer.java` | `com.jingdong.jdsdk.utils.SerializableContainer` | URL 参数容器（Serializable，Bundle 传递） | Round 322 |
| 514 | `readable/com/jingdong/jdsdk/utils/URLParamMap.java` | `com.jingdong.jdsdk.utils.URLParamMap` | URL 参数 Map（Uri query 解析/putAll 禁用/Serializable） | Round 322 |
| 512 | `reports/FOURTH_PHASE_VERIFICATION.md` | — | **第 4 期终验报告**（八项门禁/七生成器/双 APK 重建/模拟器启动/digest 核对） | Round 321 |
| 510 | `readable/com/jingdong/jdsdk/network/toolbox/HttpRequest.java` | `com.jingdong.jdsdk.network.toolbox.HttpRequest` | 单次请求上下文（配置/响应/取消句柄/停止标记/MD5 缓存） | Round 320 |
| 511 | `docs/checksums.txt` + `rebuild/base-deobf-9dex-signed.apk`（重建） | — | **deobf APK 重建**（18 dex，58,844,081 B，sha256 f3bd8830…，模拟器安装启动 PrivacyActivity） | Round 320 |
| 509 | `reports/FOURTH_PHASE_SUMMARY.md` | — | **第 4 期阶段总结**（规模对比/工程化成果/8 项质量问题修复/深化批次/验收/剩余） | Round 319 |
| 507 | `readable/com/jingdong/jdsdk/network/toolbox/HttpGroupWithNPS.java` | `com.jingdong.jdsdk.network.toolbox.HttpGroupWithNPS` | 带 NPS 性能统计的 HttpGroup 包装 | Round 318 |
| 508 | `readable/com/jingdong/jdsdk/network/toolbox/HttpDownloader.java` | `com.jingdong.jdsdk.network.toolbox.HttpDownloader` | 轻量 HTTP 下载器（15s 超时/Cookie 缓存/回调） | Round 318 |
| 506 | `NATIVE.md` §10.68 | — | **Native 库存与 JNI 绑定总表**（166 .so / 44 JNI_OnLoad / 626 注册 / 动态注册结论） | Round 317 |
| 505 | `README.en.md` | — | **英文版项目总览**（状态/亮点/101 链路/b4 算法/门禁/文档地图） | Round 316 |
| 502 | `readable/com/jingdong/jdsdk/network/toolbox/AbstractJDRequestFactory.java` | `com.jingdong.jdsdk.network.toolbox.AbstractJDRequestFactory` | 请求工厂抽象基类（缓存/优先级映射） | Round 315 |
| 503 | `readable/com/jingdong/jdsdk/network/toolbox/JDByteArrayRequestFactory.java` | `com.jingdong.jdsdk.network.toolbox.JDByteArrayRequestFactory` | 字节数组请求工厂（byte[] 响应） | Round 315 |
| 504 | `readable/com/jingdong/jdsdk/network/toolbox/JDJsonRequestFactory.java` | `com.jingdong.jdsdk.network.toolbox.JDJsonRequestFactory` | JSON 请求工厂（POST 加密/HTTPS/Cookie/APM UA） | Round 315 |
| 500 | `readable/com/jingdong/jdsdk/network/toolbox/ParamBuilderForJDMall.java` | `com.jingdong.jdsdk.network.toolbox.ParamBuilderForJDMall` | 京东 App 参数装配链（base→stat→custom→JDG 签名，6 步） | Round 314 |
| 501 | `readable/com/jingdong/jdsdk/network/toolbox/RequestMerger.java` | `com.jingdong.jdsdk.network.toolbox.RequestMerger` | 请求合并器（falseStart 抢跑：10s TTL 回放 follower） | Round 314 |
| 498 | `readable/com/jingdong/jdsdk/network/toolbox/DnsServerResolver.java` | `com.jingdong.jdsdk.network.toolbox.DnsServerResolver` | DNS 服务器解析（IPv6/默认路由/JSON） | Round 313 |
| 499 | `readable/com/jingdong/jdsdk/network/toolbox/GlobalExecutorService.java` | `com.jingdong.jdsdk.network.toolbox.GlobalExecutorService` | 全局线程池集合（8 个池：下载/IO/动态/请求/轻量/缓存/启动） | Round 313 |
| 495 | `readable/com/jingdong/common/network/HttpUiHelper.java` | `com.jingdong.common.network.HttpUiHelper` | network 包语义化（第 4 期第七批） | Round 312 |
| 774 | `NATIVE.md` §10.90 补充 138 + `tools/vm_emulator.py` | — | **ISA 修正**：MADD 有第二个立即数 imm2@+0xE；语义 reg[dst]=reg[s1]+imm1*reg[s2]+imm2；L=0x18；已修正模拟器 | Round 553 |
| 773 | `NATIVE.md` §10.90 补充 137 + `frida/probe_dload.js` | — | **D 数组读取尝试**：0x1858 处 reg[0x20] 为索引值非指针（解引用失败）→ MADD 语义/寄存器顺序待修正；下一步 dump MADD 输入确认地址式 | Round 552 |
| 772 | `NATIVE.md` §10.90 补充 136 + `frida/probe_ks5.js` | — | **重大进展**：实证 ks[i]=(reg10+h1[i])&0xFF（前 32 轮全吻合，y序列=h1）；b5=D_init^h1（D_init 另一数组待定位）；64 pairs=两遍循环 | Round 551 |
| 771 | `NATIVE.md` §10.90 补充 135 + `frida/probe_kscalc.js` | — | **重大进展**：keystream 计算链完整解析（0x17C2–0x1872）；ks[i]=(reg18+reg10)&0xFF；b5[i]=[C+i]^h1[i]；下一步捕获每轮 reg10/reg18 更新值 → 递推式 | Round 550 |
| 770 | `NATIVE.md` §10.90 补充 134 + `frida/probe_scan8.js` | — | **扫描尝试**：hex 时缓冲内容=b5 ✓；页级 scanSync 可命中，但大范围扫描静默失败/findRangeByAddress 返回 null → 无法全堆定位 C；战略调整：还原树构建+完善 VM 解释器 | Round 549 |
| 769 | `NATIVE.md` §10.90 补充 133 + `frida/probe_cmp.js` | — | **CMP 实测**：真机 reg[0x18]=0x43 vs reg[0x10]=0x3 → flag=0；oracle 值 0x43 被误记 0 → LOAD oracle 条目错配；**结构确认**：keystream=f(h1)、b5=C 确定性值来自 VM 输入树，h1 仅掩码；下一步两阶段扫描定位 C | Round 548 |
| 768 | `NATIVE.md` §10.90 补充 132 + `frida/probe_loads.js`/`probe_callvals2.js` | — | **oracle 回放**：LOAD 值表 3612 条 + CALL 值表 173 条；修正 LOAD32 顺序与比较指令长度(L=8)；步数 62→331，对齐至 index 272；下一步 LOOKUP 支持 + 分歧点寄存器对齐 | Round 547 |
| 767 | `NATIVE.md` §10.90 补充 131 + `frida/probe_trace2.js` | — | **重大进展**：真机 (op,off) 轨迹捕获（6000 事件，4 次 VM 调用分段；call3=6366B）；模拟器对齐至 index 135 分歧（JZ@0x5BE flag 因堆数据不同）；下一步 oracle 数据回放 LOAD 值 | Round 546 |
| 766 | `NATIVE.md` §10.90 补充 130 + `tools/vm_emulator.py` | — | **模拟器迭代**：CALL 结果=0 + 新增 15 个指令（ROR64/ROL64/FADD/CMP 族/跳转表）→ 62→155 步；分歧：模拟器走 0x1E9 而真机从未执行 → 下一步真机 (pc,op) 轨迹对齐 | Round 545 |
| 765 | `NATIVE.md` §10.90 补充 129 + `tools/vm_emulator.py` | — | **剩余 handler 验证**（11 个，全符合 dst=pc+0）；模拟器补全后仍 62 步；trace 显示唯一 JZ(0x22A) 读 CALL 输出首字节 0xC0 → 分支错；下一步 hook CALL 确认 x4 值数组来源（树节点 vs 闭包） | Round 544 |
| 764 | `NATIVE.md` §10.90 补充 128 + `tools/vm_emulator.py` | — | **VM 操作数约定确立**：dst=pc+0、源=pc+2/4；模拟器修正 20 个指令（算术/移动/加载/比较）；仍 62 步 → 下一批验证剩余 handler | Round 543 |
| 763 | `NATIVE.md` §10.90 补充 127 + `frida/probe_jz.js` | — | **JZ 语义实测**：reg 偏移 0x10 单字节 flag（0/1）；真机第二 VM 调用出现 flag=1 → 长路径 25345 步；模拟器分歧=SIM 未写 flag → 下一步补全比较指令 flag 语义 | Round 542 |
| 762 | `NATIVE.md` §10.90 补充 126 + `frida/probe_treewalk.js` | — | **值树遍历**：ctx+0x50 = 828 节点指针数组（指针/字符串/数值混合）；b5 不在节点前 16B → b5=g(树) 由 VM 计算；下一步捕获 VM 初始寄存器文件 → 模拟器重建 | Round 541 |
| 761 | `NATIVE.md` §10.90 补充 125 + `frida/probe_dump_tree.js` | — | **VM 输入树 dump**：ctx+0x50=指针数组；8192B 内 b5/b6 raw/hex **均未找到** → 值树分散堆节点；下一步遍历指针数组/追踪 LOAD 来源 | Round 540 |
| 760 | `NATIVE.md` §10.90 补充 124（b5 确定性模型再修正） | — | **模型再修正**：keystream = h1⊕X → VM 仅做 XOR 掩码，b5/b6=X 由**更早阶段**计算（native 链 or W0/W1 环境脚本输出 or 6622B 值树）；下一步检查 VM 返回值/值树 | Round 539 |
| 759 | `NATIVE.md` §10.90 补充 123 + `frida/probe_ks_det.js` | — | **重要修正**：相同 canonical 两次签名 b5 完全一致、h1 每次不同 → **b5 = 确定性 g(canonical)**，keystream 抵消 nonce；修正 b5≠f(h1) 单值模型 | Round 538 |
| 758 | `NATIVE.md` §10.90 补充 122 + `frida/probe_ks2.js` | — | **b5 = h1 ⊕ keystream 验证**：双站点记录（0x17FE 写 keystream、0x1872 写 b5）；keystream 由 ADD32→MOD 65536→MADD 逐字节生成；下一步解析 A/B/imm 与 x 来源 | Round 537 |
| 757 | `NATIVE.md` §10.90 补充 121 + `frida/probe_store8pc2.js` | — | **重大进展**：b5/b6 由 VM 指令 **0x1872**（STORE8 [reg[0x20]]=reg[0x10]）逐字节写出；循环体 0x1858–0x188A = LOAD8/XOR32(reg[0x18])/STORE8 → **b5 = h1 ⊕ keystream** | Round 536 |
| 756 | `NATIVE.md` §10.90 补充 120 + `frida/probe_curwin2.js` | — | **调用点 0x1067E8（438 次）与 win 时序**：win 在 hex 入口已变 b5 → 写入=0x1062B0 循环体 native store；last=[free,memcpy,memcpy,hex] | Round 535 |
| 755 | `NATIVE.md` §10.90 补充 119（b5/b6 最后变换追踪现状） | — | **阶段性总结**：b5/b6 最后变换=0x1062B0 内 native 32B→32B 变换（HMAC 后、hex 前）；memcpy/memset/序列化器/530 handler 均非改写者；下一步 0x1062B0 call 点 hook 或 Stalker | Round 534 |
| 754 | `NATIVE.md` §10.90 补充 118 + `frida/probe_handler_win.js` | — | **两个负结果**：0x105300 序列化器不写 win；530 handler 不写 win → h1→b5 改写发生在 0x1062B0 自身 native 代码；下一步 hook 0x1062B0 内 call 点/Stalker | Round 533 |
| 753 | `NATIVE.md` §10.90 补充 117 + `frida/probe_winwatch2.js` | — | **帧解析**：win→b5 写入窗口的 memset 来自 VM 执行链（0x1067EC→0x97220→0x97980→0xF9B5C→0x105378→malloc→memset）；追加 hook op0xA9 STORE64[+off] 0 命中 → 下一步反汇编 0x105378 | Round 532 |
| 752 | `NATIVE.md` §10.90 补充 116 + `frida/probe_winwatch.js` | — | **突破**：win 内容在 libc memset 入口前已变为 b5（74dcbb0e…）；memset 调用链 fp 帧锁定 0x749053f378/0x74904d1980/0x74905d9510/0x74905407ec → 下一步换算模块偏移定位写入函数 | Round 531 |
| 751 | `NATIVE.md` §10.90 补充 115 + `frida/probe_winarg.js`/`probe_wincopy.js` | — | **win 写入者排查**：44 trampoline 目标中只有 hex/HMAC/memset/memcpy 接收 win；dst==win 的仅 HMAC 内部 memset+memcpy（非 b5）；b5≠sha256/hmac(h1) → 变换走间接指针/VM STORE，下一步 hook 0x1062B0 调用点 | Round 530 |
| 750 | `NATIVE.md` §10.90 补充 114 + `frida/probe_timeline2.js` | — | **决定性时间线**：同地址 0x7539893C40 在 HMAC_LEAVE（h1）→ HEX_ENTER（b5）间被原地改写；b6 同理；改写者未捕获（memcpy/memset/VM STORE 均未命中）→ 下一步反汇编 HMAC 外层函数 | Round 529 |
| 749 | `NATIVE.md` §10.90 补充 113 + `frida/probe_watch2.js` | — | **mprotect 尝试**：ptr 修正后仍因页共享/异常处理导致进程崩溃，未捕获 PF_FAULT；下一步改枚举 HMAC→hex trampoline 调用或写后差异比较 | Round 528 |
| 748 | `NATIVE.md` §10.90 补充 112 + `frida/probe_stores3.js` | — | **STORE hook 修正**（w24 从 context.x24 读）；17 次写入全在 win+0x20（循环计数 0–0x10）；b5/b6 覆盖写仍未捕获 → 下一步 mprotect/SIGSEGV 或全 trampoline hook | Round 527 |
| 747 | `NATIVE.md` §10.90 补充 111 + `frida/probe_memcpy_caller.js` | — | **修正**：memcpy(0x8B3F0) = HMAC 收尾复制 digest（非覆盖变换）；b5/b6 覆盖缓冲 = **直接 store** → 下一步 mprotect 页保护 + SIGSEGV 捕获写 PC | Round 526 |
| 746 | `NATIVE.md` §10.90 补充 110 + `frida/probe_memcpy.js` | — | **关键链路**：b5/b6 = memcpy(dst=HMAC 缓冲, src=栈缓冲, 32B) 原位覆盖；同时 memcpy(dst=out+0x30, 常量c2, 16B)；hash 先在栈上算好 → 下一步 hook 栈缓冲写入者 | Round 525 |
| 745 | `NATIVE.md` §10.90 补充 109 + `frida/probe_libc_syms.js` | — | **libc 符号解析**：free/memcpy/memset/malloc/sprintf/snprintf/readdir64/fopen/fgets/strcspn/rand/random/fclose；readdir/fopen 证实 VM 读 /proc/self/task（Frida 检测）；下一步修正 STORE hook 捕获 b5 缓冲写入 | Round 524 |
| 744 | `NATIVE.md` §10.90 补充 108 + `frida/probe_hex_src.js` | — | **决定性**：hex 输入缓冲 = HMAC 输出缓冲（同地址 0x74D167AC40），但内容不同 → b5=transform(HMAC#1)、b6=transform(HMAC#2) 原位变换；最后一步变换窗口锁定 | Round 523 |
| 743 | `NATIVE.md` §10.90 补充 107 + `frida/probe_9a698.js` | — | **hex 函数完整语义**：0x98C10(data,len,outlen) → malloc(2len+1) + sprintf("%02x") 循环 → 返回 hex 字符串；0x9A698=std::string::data（格式串 "%02x"）；b5/b6=32B hash 的 hex | Round 522 |
| 742 | `NATIVE.md` §10.90 补充 106 + `frida/probe_seq_crypto.js` | — | **0x1062B0 尾部序列**（438 条）：W419 MD5 → W423 HMAC(msg=fd7bbba9) → W427 hex(0x98C10)；hex 的 x0 为字符串结构 → 需 hook 0x9A698 取实际 hash 字节 | Round 521 |
| 741 | `NATIVE.md` §10.90 补充 105 + `frida/probe_1062b0_calls.js` | — | **0x1062B0 host 调用序列实测**：46+ 目标（libjdg+libc 字符串/数学/内存/crypto）；b5/b6 = 序列后段 crypto 输出的 32B hash 经 0x98C10 hex 化；下一步 hook crypto 后段定位 b5 输入 | Round 520 |
| 496 | `readable/com/jingdong/common/network/HttpGroupUtils.java` | `com.jingdong.common.network.HttpGroupUtils` | network 包语义化（第 4 期第七批） | Round 312 |
| 497 | `readable/com/jingdong/common/network/VIPRequestEventListenerFactory.java` | `com.jingdong.common.network.VIPRequestEventListenerFactory` | network 包语义化（第 4 期第七批） | Round 312 |
| 491 | `docs/QUALITY_GATES.md` + `NATIVE.md` §10.67 | — | **工程化质量体系**（八项门禁/七个生成器/三档口径/一键复现/可定位率/构建复现） | Round 310 |
| 490 | `readable/ALIAS_MAP.md` + `tools/gen_alias_map.py` | — | **字母原类副本 ↔ 语义类总映射**（89 组，自动生成） | Round 309 |
| 489 | `readable/com/jd/stat/common/utils/UTILS_MAP.md` | — | **utils 包映射表**（18 字母原类 → 语义类对照） | Round 308 |
| 488 | `docs/checksums.txt` + `rebuild/base-signed.apk`（重建） | — | **Release 资产更新**：base-signed 重建（sha256 31a45be…）并上传，checksums 同步 5 资产 | Round 307 |
| 482 | `readable/com/jd/stat/common/process/DevSocketLister.java` | `com.jd.stat.common.process.c`（兼容别名已删除） | 语义化深化（第 4 期第三批）；短名治理中删除别名文件 | Round 305 |
| 483 | `readable/com/jd/stat/common/process/ProcessMapsScanner.java` | `com.jd.stat.common.process.a` | 语义化深化（第 4 期第三批） | Round 305 |
| 484 | `readable/com/jd/stat/common/process/DevSocketLister.java` | `com.jd.stat.common.process.c` | 语义化深化（第 4 期第三批） | Round 305 |
| 485 | `readable/com/jd/stat/common/process/MapsScanner.java` | `com.jd.stat.common.process.a（兼容别名）` | 语义化深化（第 4 期第三批） | Round 305 |
| 486 | `readable/com/jd/stat/common/process/ProcessAppEnumerator.java` | `com.jd.stat.common.process.b`（兼容别名已删除） | 语义化深化（第 4 期第四批）；短名治理删除别名 | Round 306 |
| 487 | `readable/com/jd/stat/common/process/ProcessAppEnumerator.java` | `com.jd.stat.common.process.b` | 语义化深化（第 4 期第四批） | Round 306 |
| 478 | `readable/com/jd/stat/common/JmaValueException.java` | `com.jd.stat.common.JmaValueException` | 取值异常族（EmptyValue/ErrorValue/NoPermission/NoValue） | Round 304 |
| 479 | `readable/com/jd/stat/security/DowngradeHelper.java` | `com.jd.stat.security.DowngradeHelper` | 降级判定接口（安全能力降级策略） | Round 304 |
| 480 | `readable/com/jd/stat/security/InfoCollectHelper.java` | `com.jd.stat.security.InfoCollectHelper` | 采集准入接口（type+field） | Round 304 |
| 448 | `readable/com/jd/stat/common/TriTouchUtil.java` | `com.jd.stat.common.TriTouchUtil` | 补登记（第 4 期账目核对）；TriTouchUtil 语义化实现 | Round 300 |
| 449 | `readable/com/jd/stat/common/relinker/elf/Elf32Dynamic.java` | `—` | 补登记（第 4 期账目核对）；Elf32Dynamic 语义化实现 | Round 300 |
| 450 | `readable/com/jd/stat/common/relinker/elf/Elf32Header.java` | `—` | 补登记（第 4 期账目核对）；Elf32Header 语义化实现 | Round 300 |
| 451 | `readable/com/jd/stat/common/relinker/elf/Elf32ProgramHeader.java` | `—` | 补登记（第 4 期账目核对）；Elf32ProgramHeader 语义化实现 | Round 300 |
| 452 | `readable/com/jd/stat/common/relinker/elf/Elf64Dynamic.java` | `—` | 补登记（第 4 期账目核对）；Elf64Dynamic 语义化实现 | Round 300 |
| 453 | `readable/com/jd/stat/common/relinker/elf/Elf64Header.java` | `—` | 补登记（第 4 期账目核对）；Elf64Header 语义化实现 | Round 300 |
| 454 | `readable/com/jd/stat/common/relinker/elf/Elf64ProgramHeader.java` | `—` | 补登记（第 4 期账目核对）；Elf64ProgramHeader 语义化实现 | Round 300 |
| 455 | `readable/com/jd/stat/common/relinker/elf/ElfDynamic.java` | `—` | 补登记（第 4 期账目核对）；ElfDynamic 语义化实现 | Round 300 |
| 456 | `readable/com/jd/stat/common/relinker/elf/ElfProgramHeader.java` | `—` | 补登记（第 4 期账目核对）；ElfProgramHeader 语义化实现 | Round 300 |
| 457 | `readable/com/jd/stat/common/relinker/elf/ElfSectionHeader.java` | `—` | 补登记（第 4 期账目核对）；ElfSectionHeader 语义化实现 | Round 300 |
| 458 | `readable/com/jd/stat/common/relinker/elf/ElfSectionHeader32.java` | `—` | 补登记（第 4 期账目核对）；ElfSectionHeader32 语义化实现 | Round 300 |
| 459 | `readable/com/jd/stat/common/relinker/elf/ElfSectionHeader64.java` | `—` | 补登记（第 4 期账目核对）；ElfSectionHeader64 语义化实现 | Round 300 |
| 460 | `readable/com/jd/stat/common/relinker/elf/ElfStructureBase.java` | `—` | 补登记（第 4 期账目核对）；ElfStructureBase 语义化实现 | Round 300 |
| 461 | `readable/com/jd/stat/common/relinker/elf/MinElf.java` | `—` | 补登记（第 4 期账目核对）；MinElf 语义化实现 | Round 300 |
| 462 | `readable/com/jingdong/common/deeplinkhelper/DeepLinkCommonHelper.java` | `com.jingdong.common.deeplinkhelper.DeepLinkCommonHelper` | 补登记（第 4 期账目核对）；DeepLinkCommonHelper 语义化实现 | Round 300 |
| 463 | `readable/com/jingdong/common/deeplinkhelper/DeepLinkLoginHelper.java` | `com.jingdong.common.deeplinkhelper.DeepLinkLoginHelper` | 补登记（第 4 期账目核对）；DeepLinkLoginHelper 语义化实现 | Round 300 |
| 464 | `readable/com/jingdong/common/deeplinkhelper/DeepLinkOrderCenterHelper.java` | `com.jingdong.common.deeplinkhelper.DeepLinkOrderCenterHelper` | 补登记（第 4 期账目核对）；DeepLinkOrderCenterHelper 语义化实现 | Round 300 |
| 465 | `readable/com/jingdong/common/network/JDNetworkDependencyFactory.java` | `com.jingdong.common.network.JDNetworkDependencyFactory` | 补登记（第 4 期账目核对）；JDNetworkDependencyFactory 语义化实现 | Round 300 |
| 466 | `readable/com/jingdong/common/utils/CommonBase.java` | `com.jingdong.common.utils.CommonBase` | 补登记（第 4 期账目核对）；CommonBase 语义化实现 | Round 300 |
| 467 | `readable/com/jingdong/common/utils/JDSharedCommandUtils.java` | `com.jingdong.common.utils.JDSharedCommandUtils` | 补登记（第 4 期账目核对）；JDSharedCommandUtils 语义化实现 | Round 300 |
| 468 | `readable/com/jingdong/common/utils/MessageCenterLandPageUtils.java` | `com.jingdong.common.utils.MessageCenterLandPageUtils` | 补登记（第 4 期账目核对）；MessageCenterLandPageUtils 语义化实现 | Round 300 |
| 469 | `readable/com/jingdong/common/utils/ShareUtil.java` | `com.jingdong.common.utils.ShareUtil` | 补登记（第 4 期账目核对）；ShareUtil 语义化实现 | Round 300 |
| 470 | `readable/com/jingdong/common/utils/UserUtil.java` | `com.jingdong.common.utils.UserUtil` | 补登记（第 4 期账目核对）；UserUtil 语义化实现 | Round 300 |
| 471 | `readable/com/jingdong/common/utils/WebViewHelper.java` | `com.jingdong.common.utils.WebViewHelper` | 补登记（第 4 期账目核对）；WebViewHelper 语义化实现 | Round 300 |
| 472 | `readable/com/jingdong/jdsdk/mta/JDMtaUtils.java` | `com.jingdong.jdsdk.mta.JDMtaUtils` | 补登记（第 4 期账目核对）；JDMtaUtils 语义化实现 | Round 300 |
| 473 | `readable/com/jingdong/jdsdk/network/JDHttpTookit.java` | `com.jingdong.jdsdk.network.JDHttpTookit` | 补登记（第 4 期账目核对）；JDHttpTookit 语义化实现 | Round 300 |
| 474 | `readable/com/jingdong/jdsdk/network/toolbox/ExceptionReporter.java` | `com.jingdong.jdsdk.network.toolbox.ExceptionReporter` | 补登记（第 4 期账目核对）；ExceptionReporter 语义化实现 | Round 300 |
| 776 | `readable/PACKAGE_MAP.md` | — | **包名还原映射表**：22 个 JDG 混淆包（at/bt/gs/…/zs）→ 语义包 `com.jd.security.jdguard.*` | 第 7 期 R1 |
| 777 | `readable/PACKAGE_MAP.json` | — | 包名映射数据（供 `tools/restore_packages.py` 与客户端使用） | 第 7 期 R1 |
| 778 | `tools/restore_packages.py` | — | 包名还原工具（幂等：目录迁移 + package/import 改写 + INDEX/链接同步） | 第 7 期 R1 |
| 779 | `reports/PACKAGES.md` | — | **全量包清单**：1483 个混淆顶层包 / 36,855 类，22 个已语义化还原（含 Top 100 未还原） | 第 7 期 R1 |
| 780 | `reports/package_inventory.csv` | — | 全量包清单 CSV（obf_package/class_count/semantic_package/restored_java/status） | 第 7 期 R1 |
| 781 | `tools/gen_package_inventory.py` | — | 全量包清单生成工具（递归统计混淆包类数 + 还原状态） | 第 7 期 R1 |
