# jma.feature 特征采集包（可读化说明）

`com.jd.stat.security.jma.feature` 是 JD Stat 的**特征字段采集层**，包含 100+ 个
`FeatureProvider` 实现类（原混淆类名 a~zb），每个类采集一个设备/环境特征。

## 语义化文件

| 文件 | 原类 | 说明 |
|---|---|---|
| `FeatureProvider.java` | `d` | 特征提供者接口（`Object a()`） |
| `FeatureManager.java` | `h` | 特征采集门面（4 组特征：f/g/o/a） |
| `FileFeatureUtils.java` | `i` | 文件特征读取（第一行/全文/包含关键字） |
| `FeatureRegistry.java` | `j` | 特征注册表（键 → Provider，29+ 键） |
| `CollectionFieldHandler.java` | `CollectionFieldHandler` | 采集字段处理器 |
| `CollectionFieldManager.java` | `CollectionFieldManager` | 采集字段管理器（ALTER/FIX 类型） |

## 特征键（FeatureRegistry）

```text
isroot / rootConfirm / ctx / fghw / feft / isPipeExist / abi / platform / sb /
lach / hardware / fingerprint / bbd / gmsl / board / aea / cbmi / sensors /
ipAddress / eknm / fcgn / aiow / buildInfo / vapp / virtualMemoryAbnormal /
fileAbnormal / fghv / multi_open
```

采集约定：null/空串 → `"a"`；异常 → `"c"`；开关 `f.Q().P()`（getInfoReportOpen）。

## 匿名 Provider 类

包内 `a0`、`a8`、`b6`、`t6`、`v0`、`y9` 等 18 行的小类均为
`FeatureProvider` 实现（由 jadx 拆出的 lambda 类），语义见各自 `a()` 方法。

## 与上报的关系

`j`（FeatureRegistry）采集结果由 `JMA.getClientInfo()` / `xs.g`（payload 构建）
合并进上报 body 的 `body` 字段。

## lambda 提供者类清单

`LAMBDA_CLASSES.md` 汇总了 feature.g（162 字段）与 feature.f（113 项）中
每个字段对应的内联 lambda 提供者类（pe/lg/ch/hh…），便于按字段追溯原始实现。
