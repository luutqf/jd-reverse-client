<!-- AUTO:package-readme -->
# `com/jd/stat/security` 包导航

> JD Stat 安全检测

| 指标 | 数量 |
|---|---|
| Java 文件 | 23 |
| 语义化 | 23 |
| 结构副本 | 0 |

## 类清单

| 文件 | 类型 | INDEX 登记 |
|---|---|---|
| `AtMon.java` | 语义化 | JD Stat `security.a **Activity 自动事件监控**（Intent 参数采集 + 规则过滤 + |
| `BridgeCall.java` | 语义化 | JD Stat `security.b 桥调用工具（i.b(ctx).a(true,cb)） |
| `BypassLaunchConfig.java` | 语义化 | JD Stat `security.e bypassLaunchMerge/ccfLaunchDelay 配置（懒加载缓 |
| `CcfConfigManager.java` | 语义化 | JD Stat `security.h`（478 行） **CCF 远程配置管理器**（ccfjma 拉取/解密/解析/GError 上 |
| `CollectRule.java` | 语义化 | JD Stat `security.c **采集规则**（fix/alter/依赖键/间隔/优先级 JSON 解析） |
| `DataHelper.java` | 语义化 | JD Stat `DataHelper 额外数据提供者接口 |
| `DowngradeHelper.java` | 语义化 | com.jd.stat.security.DowngradeHelper 降级判定接口（安全能力降级策略） |
| `ErrorReportBridge.java` | 语义化 | JD Stat `security.d **错误/性能上报桥**（423/424/425 上报到 IJDReport） |
| `ICcManager.java` | 语义化 | JD Stat `ICcManager CC 安全 SDK 管理器（TEE meta/命令/初始化） |
| `IJDReport.java` | 语义化 | JD Stat `IJDReport JDReport 埋点桥接口 |
| `IJDRiskHandle.java` | 语义化 | JD Stat `IJDRiskHandle 风控处置桥接口 |
| `IJDRouter.java` | 语义化 | JD Stat `IJDRouter JDRouter 跳转桥接口 |
| `InfoCollectConstants.java` | 语义化 | JD Stat `InfoCollectConstants 采集常量（DEFAULT/LOCATION） |
| `InfoCollectHelper.java` | 语义化 | com.jd.stat.security.InfoCollectHelper 采集准入接口（type+field） |
| `JdStatConfigFacade.java` | 语义化 | JD Stat `security.f **JD Stat 配置门面**（~80 个开关访问器 + 合并逻辑） |
| `JdStatGlobalContext.java` | 语义化 | JD Stat `security.g JD Stat 全局上下文（依赖注入/TrackBaseData 设备标识/配置 |
| `PrivacyHelper.java` | 语义化 | JD Stat `PrivacyHelper 隐私协议状态接口 |
| `SdkRemoteConfig.java` | 语义化 | JD Stat `security.h **远程配置（CCF）加载**（本地缓存/拉取/解密/降级/stagger） |
| `SecurityInit.java` | 语义化 | JD Stat `SecurityInit **SDK 初始化入口**（normalInit/subThreadInit/C |
| `SecuritySoftKeyGetter.java` | 语义化 | JD Stat `security.i **软指纹（whwswswws）获取器**（getInfo 请求/每日一次/配置 |
| `TrackBaseData.java` | 语义化 | —  |
| `TrackConfigManager.java` | 语义化 | JD Stat `security.j 追迹配置管理（本地缓存/远端拉取/应用） |
| `WSKeyHelper.java` | 语义化 | JD Stat `WSKeyHelper WSKey 提供者（eid/pin/wsKey） |

> 由 `tools/gen_package_readme.py` 自动生成；全量索引见 [INDEX.md](../../../../INDEX.md)。
