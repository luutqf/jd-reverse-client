# ms 包接口契约（5 个接口）

> `ms` 包是 JDG「模块/事件/上报」抽象层，被 `ks.*`（配置模块）、`is.c`（事件调度）、
> `ns.d`（JEN 存储）实现或调用。

| 接口 | 方法 | 语义 | 实现/调用方 |
|---|---|---|---|
| **`ms.a`** | `request()` `a()` `c()` `e()` `apply()` `b(JSON)` `d(JSON)` `onSuccess(JSON)` `onFailed(String)` `retry()` | **配置模块**契约：构造请求、时间戳、是否启用、应用结果、响应处理 | `ks.a`（ConfigModuleBase）→ `ks.b`/`ks.d` |
| **`ms.b`** | `b()` `h()` `i()` | **配置变更监听**：invoke 变更 / 事件变更 / 脚本变更 | `is.c`（JdgEventScheduler）实现 |
| **`ms.c`** | `a(js.e, JSON)` `d(js.d)` `g(js.f, vs.a.d)` | **JEN 上报**契约：事件上报 / 错误收集 / meltdown 上报 | `ns.c`（JenReportClient）实现 |
| **`ms.d`** | `b(js.a)` | 模型装饰器（输入输出均为 js.a） | `ls.c.a`（InvokeIdGenerator 等） |
| **`ms.e`** | `a(int)` （继承 `ms.d`） | 带 ID 处理的装饰器（如 id=0 时生成随机 ID） | `ls.c.InvokeIdGenerator` |

## 调用关系

```text
ks.b/ks.d（配置/升级模块，实现 ms.a）
  → 请求经 vs.a 上报
  → 响应处理调用 ls.* 处理器（ls.a/e/c/f/g）
  → 处理器写入 ns.d（JenStore）
  → ns.d 通知 ms.b 监听器（is.c）
  → is.c 重新加载事件/脚本/规则

ns.c（JenReportClient，实现 ms.c）
  → 上报事件/错误/meltdown → vs.a
```
