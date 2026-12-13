# JD Stat 配置项全表（security.f / JdStatConfigFacade）

> 原混淆类 `com.jd.stat.security.f`（682 行）的 85 个配置访问方法。
> 数据源为服务端 CCF 下发的 JSON（`w()`），大部分为 `optInt(key, default)` 形式。
> `g(str)` = 按分隔符拆分字符串为 Set；`f(str)` = 拆分 "k=v" 为 Map。

## 读取机制

```java
JSONObject w()            // 服务端配置 JSON（CcfConfigManager 拉取后写入）
optInt(key, default)     // int 开关/阈值
optLong(key, default)    // long 阈值
optString(key, default)  // 字符串/列表（Set 用 g()，Map 用 f()）
```

## 全部配置项

### 安全检测

| 原方法 | 返回 | JSON 键 | 默认 |
|---|---|---|---|
| `A0()` | boolean | `openScreenShotEvent` | 0 |
| `B0()` | boolean | `openTee` | 0 |
| `D0()` | boolean | `ssfo` | 0 |
| `E0()` | boolean | `toCheckInlineHook` | 0 |
| `F0()` | boolean | `useDatabase` | 0 |
| `G0()` | boolean | `uidf` | 0 |
| `f0()` | boolean | `wifiAndStation` | 0 |
| `g0()` | boolean | `hiddenApiOpen` | 0 |
| `h()` | boolean | `checkFileRedirect` | 0 |
| `i()` | boolean | `checkFridaStatus` | 1 |
| `i0()` | boolean | `ipcSignCheck` | 0 |
| `j()` | boolean | `checkGotHook` | 0 |
| `k()` | boolean | `checkInlineFuncHook` | 0 |
| `k0()` | boolean | `envVersionEnabled` | 0 |
| `l()` | boolean | `checkSeccompArch` | 0 |
| `l0()` | boolean | `envVersionEnabledAndroid10` | 0 |
| `n0()` | boolean | `injectConn` | 0 |
| `o()` | boolean | `detectTaskTracerPid` | 0 |
| `o0()` | boolean | `lsposedCheck` | 0 |
| `p0()` | boolean | `shotDetOpen` | 1 |
| `q0()` | boolean | `slfOpen` | 0 |
| `r0()` | boolean | `triTouch` | 0 |
| `x0()` | boolean | `openCollectCache` | 0 |
| `z0()` | boolean | `openRecordDisplay` | 0 |

### 上报开关

| 原方法 | 返回 | JSON 键 | 默认 |
|---|---|---|---|
| `C0()` | String | `reportIntervalInfo` | "" |
| `L()` | String | `getInfoReportKeys` | "" |
| `P()` | boolean | `getInfoReportOpen` | 0 |
| `q()` | boolean | `disposalReportOpen` | 1 |
| `t()` | boolean | `endAIOpen` | 0 |
| `v()` | boolean | `openFixReport` | 1 |
| `w0()` | boolean | `openBizReport` | 0 |
| `c()` | boolean | `openAlterReport` | 1 |
| `f()` | boolean | `openBypassReport` | 1 |
| `a()` | boolean | `actEventOpen` | 0 |

### 采集规则

| 原方法 | 返回 | JSON 键 | 默认 |
|---|---|---|---|
| `A()` | Set<String> | `asKeyWords` | "" |
| `C()` | Map<String, String> | `getBuildPropertyList` | "" |
| `H()` | Set<String> | `filter` | "" |
| `I()` | Set<String> | `fixAppendKeys` | "" |
| `J()` | Set<String> | `fixLaunchKeys` | "" |
| `M()` | Set<String> | `hookkeys` | "" |
| `R()` | Map<String, String> | `getPropList` | "" |
| `S()` | Set<String> | `retryApi` | "" |
| `U()` | Set<String> | `cloak` | "" |
| `V()` | Set<String> | `manage` | "" |
| `W()` | Set<String> | `rpList` | "" |
| `X()` | Set<String> | `ssp` | "" |
| `b0()` | Set<String> | `sysKeyWords` | "" |
| `c0()` | Set<String> | `sysSevExtList` | "" |
| `d0()` | Set<String> | `teeFilterFields` | "tee" |
| `x()` | Set<String> | `alterAppendKeys` | "" |
| `z()` | Set<String> | `alterLaunchKeys` | "" |
| `d()` | boolean | `forceCloseList` | "ejml,fcgj,nbss,ovwy" |
| `b()` | boolean | `screenCecf` | "" |
| `c()` | boolean | `bizReportBlackList` | "" |
| `a()` | boolean | `ev` | "" |

### 性能/间隔

| 原方法 | 返回 | JSON 键 | 默认 |
|---|---|---|---|
| `D()` | long | `bypassMergeMaxNum` | 10L |
| `G()` | long | `disposalCheckMaxTime` | 30000L |
| `K()` | int | `fixedinfo` | 1440 |
| `N()` | int | `hooknum` | 60 |
| `e0()` | int | `tlsInterval` | 10 |
| `h0()` | long | `intervalSinceInit` | 60000L |
| `m()` | int | `collectKeyMinCost` | 100 |
| `s0()` | int | `mtaPVCount` | 5 |
| `t0()` | boolean | `mtaPVFlag` | 0 |
| `u0()` | int | `mtaURLSCount` | 5 |
| `v0()` | boolean | `mtaURLSFlag` | 0 |
| `y()` | int | `alterationinfo` | 1 |

### 功能开关

| 原方法 | 返回 | JSON 键 | 默认 |
|---|---|---|---|
| `B0()` | boolean | `openTee` | 0 |
| `H0()` | boolean | `useNewFeature` | 0 |
| `Y()` | boolean | `openall` | 1 |
| `Z()` | boolean | `sensorflag` | 1 |
| `a0()` | boolean | `simulatorSwitch` | 1 |
| `j0()` | boolean | `autoupdate` | 0 |
| `m0()` | boolean | `openInfo` | 1 |
| `p()` | boolean | `digzstOpen` | 0 |
| `u()` | boolean | `fcgjGetId` | 0 |
| `y0()` | boolean | `edgeAIflag` | 0 |
| `e()` | boolean | `autoCloseV8Engine` | 0 |
| `g()` | boolean | `cdnCall` | 0 |

### 其他

| 原方法 | 返回 | JSON 键 | 默认 |
|---|---|---|---|
| `B()` | String | `dfcg` | "" |
| `E()` | int | `closeSensitive` | 0 |
| `I0()` | boolean | `usstch` | 0 |
| `O()` | boolean | `houdiniCheck` | 0 |
| `T()` | int | `retryMaxSize` | 0 |
| `d()` | boolean | `ayfd` | 0 |
| `s()` | String | `drmuuidExp` | "" |
