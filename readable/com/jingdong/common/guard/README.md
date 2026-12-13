# JDG 接入层可读化副本（com.jingdong.common.guard，3 类）

| 类 | 说明 |
|---|---|
| `JDGuardHelper` | JDG 插件提供者：`getJDGuardPlugin().genSign(...)` → `hs.a` → 101；含配置开关/黑名单判断 |
| `JDGuardInitializer` | JDG 初始化封装（`ensureJdGuardInitialized`） |
| 其他 | 见目录 |

语义化版本：`readable/com/jingdong/jdsdk/network/toolbox/JdGuardHeaderInjector.java`（网络注入）。
