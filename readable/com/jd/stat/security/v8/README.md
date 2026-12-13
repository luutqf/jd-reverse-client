# v8 包（J2V8 引擎封装）

`com.jd.stat.security.v8` 是 JD Stat 对 J2V8 的反射式封装，供 `rules.g`（JsEngineBridge）执行 JS 规则：

| 文件 | 原类 | 说明 |
|---|---|---|
| `V8Engine.java` | `a` | Runtime 创建/执行/关闭、Java 回调注册（Proxy + JavaCallback） |
| `V8Callback.java` | `b` | Java 回调接口（对应 JS 的 zorbifyBridge/jmaInvoke） |
| `V8ArrayWrapper.java` | `c` | V8Array 反射包装（length/get/getKeys） |
| `V8ObjectWrapper.java` | `d` | V8Object 反射包装（get/getKeys/getType） |

## 执行链路

```text
rules.g（JsEngineBridge）
  → v8.a.c()            检查 V8 是否可用
  → v8.a.a()            创建 Runtime
  → v8.a.a(obj,cb,name) 注册 zorbifyBridge / jmaInvoke
  → v8.a.a(script,obj)  执行脚本
  → v8.a.a(obj)         关闭 Runtime
```

## 注意

- `createV8Runtime` / `executeStringScript` / `close` / `registerJavaMethod` 全部通过反射调用；
- `JavaCallback` 用 `Proxy` 实现，只处理 invoke/toString/equals/hashCode；
- 关闭受配置 `f.Q().e()` 控制。
