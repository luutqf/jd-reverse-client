<!-- AUTO:package-readme -->
# `com/jd/stat/security/jma/send` 包导航

> JD Stat JMA 主 API

| 指标 | 数量 |
|---|---|
| Java 文件 | 11 |
| 语义化 | 11 |
| 结构副本 | 0 |

## 类清单

| 文件 | 类型 | INDEX 登记 |
|---|---|---|
| `AiReportSender.java` | 语义化 | JD Stat `send.c **端 AI 发送器**（endAiReport/endMerge 双路径 +  |
| `BusinessEventSender.java` | 语义化 | JD Stat `send.b **业务事件发送器**（bypass/HTTP 双路径 + 响应处理） |
| `DeviceDynamicInfoSender.java` | 语义化 | JD Stat `send.d **动态信息发送器**（alterationinfo：位置+采集字段+软指纹回写 |
| `DeviceFixInfoSender.java` | 语义化 | JD Stat `send.e **固定信息发送器**（fixedinfo：采集字段+软指纹回写） |
| `EventSenderBase.java` | 语义化 | JD Stat `send.a **上报载荷基类**（appname/appid/jdkey/body 结构 + |
| `JdStatEndpoints.java` | 语义化 | JD Stat `send.i **上报端点表**（blackhole/crisk 域名 + 8 个路径） |
| `SendController.java` | 语义化 | JD Stat `send.g **上报频率控制**（FixInfo/AlterInfo 场景级间隔 + 持久化 |
| `SendManager.java` | 语义化 | JD Stat `send.h **上报调度门面**（业务/规则/endAi 分派 + 降级） |
| `a.java` | 语义化 | —  |
| `b.java` | 语义化 | —  |
| `f.java` | 语义化 | —  |

> 由 `tools/gen_package_readme.py` 自动生成；全量索引见 [INDEX.md](../../../../../../INDEX.md)。
