# JD Stat 配置键表（security.f / JdStatConfigFacade）

> 来源：`com.jd.stat.security.f`（QC 配置门面）。全部键来自 merged config
> （CCF + mPaaS + 默认配置，见 `JdStatConfigFacade` 合并逻辑）。

| 方法 | 配置键 | 类型 | 语义 |
|---|---|---|---|
| Q() | actStartEvts | String(JSON) | 启动事件配置（默认微信授权登录模板） |
| A() | asKeyWords | String→Set | 关键词集合（`g()` 解析） |
| A0() | openScreenShotEvent | int!=0 | 截屏事件开关 |
| B() | dfcg | String | dfcg 值 |
| B0() | openTee | int!=0 | TEE 开关 |
| C() | getBuildPropertyList | String→Map | 构建属性 |
| C0() | reportIntervalInfo | String | 上报间隔信息 |
| D() | bypassMergeMaxNum | int | 合并最大数 |
| D0() | ssfo | int!=0 | ssfo 开关 |
| E() | closeSensitive | int | 敏感信息关闭等级 |
| E0() | toCheckInlineHook | int!=0 | inline hook 检测 |
| F() | collectInterval | String | 采集间隔 |
| F0() | useDatabase | int!=0 | 使用数据库 |
| G() | disposalCheckMaxTime | int | 处置检查最大时间 |
| G0() | uidf | int!=0 | uidf 开关 |
| H() | filter | String→Set | 过滤集合 |
| H0() | useNewFeature | int!=0 | 新特性开关 |
| I() | fixAppendKeys | String | 修复追加 keys |
| I0() | usstch | int!=0 | usstch 开关 |
| J() | fixLaunchKeys | String | 修复启动 keys |
| K() | fixedinfo | int(1440) | 固定信息间隔 |
| L() | getInfoReportKeys | String | 信息上报 keys |
| M() | hookkeys | String→Set | hook keys |
| N() | hooknum | int(60) | hook 数量 |
| O() | houdiniCheck | boolean | houdini 检测 |
| P() | getInfoReportOpen | boolean | 信息上报开关 |
| R() | getPropList | String→Map | 属性列表 |
| S() | retryApi | String→Set | 重试 API |
| T() | retryMaxSize | int | 重试上限 |
| U() | cloak | String→Set | cloak 配置 |
| V() | manage | String→Set | manage 配置 |
| W() | rpList | String→Set | 风控列表 |
| X() | ssp | String→Set | ssp 配置 |
| Y() | openall | boolean | 全开开关 |
| Z() | sensorflag | boolean | 传感器开关 |
| a0() | simulatorSwitch | boolean | 模拟器检测 |
| b0() | sysKeyWords | String→Set | 系统关键词 |
| c0() | sysSevExtList | String→Set | 系统服务扩展 |
| d() | ayfd | boolean | ayfd 开关 |
| d0() | teeFilterFields | String→Set | TEE 过滤字段（默认 "tee"） |
| e0() | tlsInterval | int | TLS 间隔 |
| f0() | wifiAndStation | boolean | WiFi/基站采集 |
| g0() | hiddenApiOpen | boolean | hidden API 开关 |
| h() | checkFileRedirect | boolean | 文件重定向检测 |
| h0() | intervalSinceInit | long | 初始化后间隔 |
| i() | checkFridaStatus | boolean | Frida 检测 |
| i0() | ipcSignCheck | boolean | IPC 签名检测 |
| j() | checkGotHook | boolean | GOT hook 检测 |
| j0() | autoupdate | boolean | 自动更新 |
| k() | checkInlineFuncHook | boolean | inline 函数 hook 检测 |
| k0() | envVersionEnabled | boolean | 环境版本开关 |
| l() | checkSeccompArch | boolean | seccomp 架构检测 |
| l0() | envVersionEnabledAndroid10 | boolean | Android10 环境版本 |
| m() | collectKeyMinCost | int | 采集 key 最小耗时 |
| m0() | openInfo | boolean | 信息采集开关 |
| n0() | injectConn | boolean | 注入连接检测 |
| o() | detectTaskTracerPid | boolean | ptrace 检测 |
| o0() | lsposedCheck | boolean | LSPosed 检测 |
| p() | digzstOpen | boolean | digzst 开关 |
| p0() | shotDetOpen | boolean | 截图检测 |
| q() | disposalReportOpen | boolean | 处置上报开关 |
| q0() | slfOpen | boolean | slf 开关 |
| r0() | triTouch | boolean | 三指触摸上报 |
| s() | drmuuidExp | String | DRM uuid 表达式 |
| s0() | mtaPVCount | int | MTA PV 计数 |
| t() | endAIOpen | boolean | 端 AI 开关 |
| t0() | mtaPVFlag | int | MTA PV 标记 |
| u() | fcgjGetId | boolean | fcgj 取 id |
| u0() | mtaURLSCount | int | MTA URLS 计数 |
| v() | openFixReport | boolean | 修复上报开关 |
| v0() | mtaURLSFlag | int | MTA URLS 标记 |
| w0() | openBizReport | boolean | 业务上报开关 |
| x() | alterAppendKeys | String→Set | 变更追加 keys |
| x0() | openCollectCache | boolean | 采集缓存开关 |
| y() | alterationinfo | boolean | 变更信息 |
| y0() | edgeAIflag | boolean | 边缘 AI 标记 |
| z() | alterLaunchKeys | String→Set | 变更启动 keys |
| z0() | openRecordDisplay | boolean | 录制显示开关 |
| c() | openAlterReport | boolean | 变更上报开关 |
| e() | autoCloseV8Engine | boolean | 自动关闭 V8 |
| f() | openBypassReport | boolean | bypass 上报开关 |
| g() | cdnCall | boolean | CDN 调用开关 |
| a() | actEventOpen | boolean | 启动事件开关 |
| b() | screenCecf | boolean | 截屏 CECF |

## 取值归一化

- `g(String)`：把配置串按分隔符拆成 Set；
- `f(String)`：把 `k,v;k,v` 解析为 Map；
- `a(String, sep)`：按分隔符转 Set（如 `filter` 用 `#`）。

## 合并逻辑（mergeConfigData）

```text
mAllConfigObj（默认配置）
  ← merge mCcfConfigObj（CCF 下发的 ccf- 前缀键）
  ← merge mMpaasConfigObj（mPaaS 下发的 ccf- 键，JSON 字符串展开）
  → 写入 mAllConfigObj（类型保持：int/long/String/JSONObject）
```
