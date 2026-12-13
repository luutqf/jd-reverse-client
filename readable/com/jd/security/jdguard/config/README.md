<!-- AUTO:package-readme -->
# `js` 包导航

> JDG 配置模型

| 指标 | 数量 |
|---|---|
| Java 文件 | 12 |
| 语义化 | 12 |
| 结构副本 | 0 |

## 类清单

| 文件 | 类型 | INDEX 登记 |
|---|---|---|
| `ConfigFactory.java` | 语义化 | JDG `js.b 配置工厂（前缀 → e/g/f） |
| `ConfigLog.java` | 语义化 | JDG `js.d 配置日志（time/level/code/msg/function/ext） |
| `ConfigRequest.java` | 语义化 | JDG `js.c 配置请求（CONFIG/UPGRADE + body） |
| `DynamicConfigBase.java` | 语义化 | JDG `js.a 动态配置基类（id/local + 4 组枚举） |
| `EventConfig.java` | 语义化 | JDG `js.e **事件配置**（version/eventName/triggerType/f |
| `EventLog.java` | 语义化 | js.d 事件日志模型（time/level/code/msg/function/ext） |
| `InvokeConfig.java` | 语义化 | JDG `js.f invoke 配置（start/end/ext/upload/invoked/m |
| `InvokeRuleConfig.java` | 语义化 | js.f 调用规则配置（时间窗/随机延迟/触发/熔断状态） |
| `JdgModelBase.java` | 语义化 | js.a 事件模型基类 + 4 个枚举（上传策略/执行状态/匹配结果/触发类型） |
| `JdgModelFactory.java` | 语义化 | js.b 模型工厂（前缀 → 事件/脚本/规则模型） |
| `JdgRequest.java` | 语义化 | js.c 配置/升级请求模型（CONFIG/UPGRADE） |
| `ScriptConfig.java` | 语义化 | JDG `js.g 脚本配置（version/ruleName/encryptedBin*/loca |

> 由 `tools/gen_package_readme.py` 自动生成；全量索引见 [INDEX.md](../../../../../INDEX.md)。
