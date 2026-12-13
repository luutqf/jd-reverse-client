# 京东 SDK 核心可读化副本（com.jingdong.jdsdk，234 类）

包含 JD SDK 核心功能：

- `JdSdk`：SDK 单例/上下文入口；
- `network/`：网络层（toolbox、dispatch、executor、http）；
- `utils/`：通用工具；
- `JdSdk` 的初始化与网络请求均可能触发 JDG 加签（见网络层 README）。

## 与 JDG 的关系

- 网络层 `HttpSettingTool.doSignUsingJdGuard` → `IJDGuardPlugin.genSign` → JDG 101；
- `com.jingdong.common.guard.JDGuardHelper` 提供插件实例（见 `readable/com/jingdong/common/guard/`）。
