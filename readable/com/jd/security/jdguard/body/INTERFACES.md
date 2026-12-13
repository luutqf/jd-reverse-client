# JDG 接口契约（qs 包，13 个接口）

> `qs` 包是 JDG SDK 的抽象接口层，`readable/` 中多个核心类通过它们解耦。
> 下表按「被谁实现/调用」标注语义（原始方法名保留）。

| 接口 | 方法 | 语义 | 典型实现/调用方 |
|---|---|---|---|
| **`qs.a`** | `A(int)` `B()` `C()` `D(String)` `E()` `F(int)` `G(int)` `H(String)` `I()` `J()` | JDG **任务执行器/设备信息提供者**（启动采集任务、取设备字段） | `ts.b`（jobExecutor）、`us.b.N()` |
| **`qs.b`** | `clear(String)` `get()` `j(str1,str2,str3,boolean,str4)` | 配置读写接口（账号级配置缓存） | `ts.a`（JS/WebView 桥实现） |
| **`qs.c`** | `a(ts.b.d, long)` `b(ts.b.d, long, boolean)` | 采集进度回调（类型、耗时、是否成功） | `ts.b` 的 `statsReporter` |
| **`qs.d`** | `getEvaConfigs()` | EVA 埋点配置获取 | `gs.a.checkEnabled` 相关配置 |
| **`qs.e`** | `a(int, String, long)` `onFailed(int, String)` | 单次采集结果回调（code/msg/耗时） | `ts.b` 的 STATIC/ENV 监听器 |
| **`qs.f`** | `getJDGConfigs()` | JDG 配置获取 | 初始化流程 |
| **`qs.g`** | `a()` : String, `b()` : int | 设备 UUID/标识提供者 | `ks.c`，被 `ts.b` 用于 101 入参 [5] |
| **`qs.h`** | `a/b/c/d(int, long)` | 初始化/采集**耗时上报**（上报器） | `gs.a` 的 initReporter |
| **`qs.i`** | `enable()` `a(Map)` `b()` `c()` `d(long)` | 配置管理器（开关、配置 Map、时间戳） | `os.a` / `gs.a` |
| **`qs.j`** | `c()` `e()` `f()` | 生命周期回调 | 初始化/销毁流程 |
| **`qs.k`** | `a(JSONObject)` → 语义化 {@code SvrtkConfigListener.applySvrtkConfig} | **SVRTK 服务端 token 配置回调**（读 JSON 内 `svrtk` 字段） | `ys.c`（语义化 `ys.SvrtkManager`，native Bridge 109） |
| **`qs.l`** | `a(JSONObject)` `b()` | **UMID 网络结果回调**（code=200/700、是否需要刷新） | `ts.c`（UmidManager） |
| **`qs.m`** | `a()` `b()` `c()` `getContentType()` `getPath()` | **签名请求体提供者**（方法/URI/body SHA-256 字节/Content-Type/Path） | `hs.a.C1102a`（签名链） |

## 关键链路中的接口角色

```text
gs.a（SDK 初始化）
  ├─ os.c（签名器，由 gs.b 配置创建）
  ├─ qs.h（初始化耗时上报）
  └─ qs.b（配置读写，ts.a 实现）

os.c（101 签名）
  ├─ qs.m（hs.a 的 body SHA-256 提供者）
  └─ os.a（配置/eid）

ts.b（设备信息采集，101 入参 [1][5]）
  ├─ qs.a（任务执行）
  ├─ qs.c / qs.e（采集回调）
  └─ qs.g（UUID 提供）

ts.c（UMID，101 入参 [4]）
  └─ qs.l（网络结果回调）
```

## 附：`qs.a` 方法与功能码 102 命令码对照

`qs.a` 由 `us.b`（`JdgDeviceInfoDispatcher`）实现，每个方法转发
`Bridge.entry(102, [cmd, ...])`：

| qs.a 方法 | cmd | 说明 | qs.a 方法 | cmd | 说明 |
|---|---|---|---|---|---|
| `E()` | "0" | 设备信息 0（int） | `t(str)` | "19" | 设备信息 19 |
| `k(str)` | "1" | 设备信息 1 | `e(str)` | "20" | 设备信息 20（int） |
| `I()` | "2" | 设备信息 2 | `i(String[])` | "21" | 设备信息 21 |
| `v()` | "3" | SDK 版本 | `j()` | "22" | 设备信息 22 |
| `y()` | "4" | 设备信息 4 | `B()` | "23" | 设备信息 23 |
| `J()` | "5" | 设备信息 5 | `q(int,String[])` | "24" | 设备信息 24 |
| `g(int)` | "6" | 设备信息 6 | `A(int)` | "25" | 设备信息 25（int） |
| `F(int)` | "7" | 设备信息 7 | `p()` | "27" | 设备信息 27 |
| `b()` | "8" | 设备信息 8 | `f(map)` | "28" | Map<String,Long> |
| `s(byte[],str)` | "9" | 设备信息 9 | `r(map)` | "29" | Map<String,String> |
| `m()` | "10" | 设备信息 10 | `z(str)` | "30" | 设备信息 30 |
| `C()` | "11" | 设备信息 11 | `G(int)` | "31" | 设备信息 31 |
| `D(str)` | "12" | 设备信息 12 | `c()` | "32" | 设备信息 32 |
| `o()` | "13" | 设备信息 13 | `u()` | "33" | 设备信息 33 |
| `n(str)` | "14" | 设备信息 14 | `l(str,int)` | "34" | 设备信息 34 |
| `H(str)` | "15" | 设备信息 15 | `x(str)` | "35" | 设备信息 35 |
| `d(str)` | "16" | 设备信息 16 | `K()` | "37" | 设备信息 37 |
| `h()` | "17" | 设备信息 17 | `a(str,str)` | "38" | 设备信息 38 |
| `L(str)` | "18" | 设备信息 18（int，"0" 时取传感器数） | `w()` | "39" | 设备信息 39 |
