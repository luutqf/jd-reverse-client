# 包名还原映射（PACKAGE MAP）

> 由 `tools/restore_packages.py` 依据 `readable/PACKAGE_MAP.json` 生成，勿手改。
> 左列 = 原混淆包（1–2 字母），右列 = 语义包名（`readable/` 中的实际路径）。

| 原混淆包 | 语义包名 | 说明 | 已还原 java |
|---|---|---|---|
| `at` | `com.jd.security.jdguard.fingerprint` | 设备指纹采集（101 入参[1] 设备指纹生成） | 5 |
| `bt` | `com.jd.security.jdguard.log` | 日志器/编解码/进程工具 | 5 |
| `gs` | `com.jd.security.jdguard.sdk` | JDG SDK 初始化与全局设置 | 4 |
| `hs` | `com.jd.security.jdguard.sign` | 签名管线与签名请求基类 | 2 |
| `is` | `com.jd.security.jdguard.scheduler` | 动态配置调度任务 | 6 |
| `js` | `com.jd.security.jdguard.config` | 配置模型/请求/事件配置 | 12 |
| `ks` | `com.jd.security.jdguard.module` | 配置模块/UUID/升级模块 | 5 |
| `ls` | `com.jd.security.jdguard.handler` | 版本/策略/事件处理器 | 7 |
| `ms` | `com.jd.security.jdguard.store` | 配置存储与事件处理 | 5 |
| `ns` | `com.jd.security.jdguard.dynamic` | 动态脚本下载/FPS VM 校验/上报 | 8 |
| `os` | `com.jd.security.jdguard.engine` | JDG 引擎/管理器/签名器 | 4 |
| `ps` | `com.jd.security.jdguard.provider` | 值提供者/周期任务/存储偏好 | 7 |
| `qs` | `com.jd.security.jdguard.body` | 请求体/设备信息桥/接口契约 | 3 |
| `rs` | `com.jd.security.jdguard.uuid` | UUID 提供者（native/file/jid） | 5 |
| `ss` | `com.jd.security.jdguard.stat` | EVA 事件统计与回调上报 | 3 |
| `ts` | `com.jd.security.jdguard.device` | 设备信息/Umid/DLB 管理 | 3 |
| `us` | `com.jd.security.jdguard.scene` | 场景配置（ENV/STATIC/扫描器） | 9 |
| `vs` | `com.jd.security.jdguard.net` | 网络客户端（EVA/Netty 上报） | 2 |
| `ws` | `com.jd.security.jdguard.http` | HTTP 客户端工具 | 2 |
| `xs` | `com.jd.security.jdguard.request` | 请求模型（上报/升级/告警/UMT） | 17 |
| `ys` | `com.jd.security.jdguard.scanner` | 设备扫描器与参数 | 5 |
| `zs` | `com.jd.security.jdguard.env` | 环境扫描（传感器/截图/指纹/SKMS 等） | 16 |

## 说明

- 原混淆包名由 Android 混淆器生成（`at`、`bt`、`gs` …），本仓库将其还原为
  JDG 语义包名 `com.jd.security.jdguard.*`；
- 未还原的混淆类引用（如 `qs.i` 接口集合）保留原混淆名，待类级还原时同步替换；
- INDEX 的「原类」列保留原混淆标识（如 `at.a`），便于与 smali/反编译对照；
- 新增/调整映射：编辑 `readable/PACKAGE_MAP.json` 后重新运行本工具（幂等）。
