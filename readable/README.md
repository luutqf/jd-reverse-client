# 可读化代码（Readable Code）

本目录存放**变量名/方法名恢复 + 中文注释**后的关键类，用于替代 jadx 原始的 `a/b/c` 命名。

## 命名约定

- 类名：使用去混淆映射恢复后的真实类名（如 `Bridge`、`EncryptUtil`）；
- 字段/方法：按语义重命名，原始混淆名以注释或 `reports/readable_renames.tsv` 保留；
- 所有注释基于**动态验证 + native 反编译**结论，标注来源（NATIVE.md 章节）。

## 已完成

| 类 | 说明 | 来源 |
|---|---|---|
| `com.jd.security.jdguard.core.Bridge` | JDG 唯一 Java 入口（101/102/104 功能码、入参语义） | NATIVE.md §10.9–10.23 |
| `com.jd.stat.common.EncryptUtil` | JD Stat JNI 包装（libjdJmaEncryptUtil.so） | NATIVE.md §10.28 |
| `com.jd.stat.common.NativeInfo` | 反调试/root/模拟器探测 native 接口 | NATIVE.md §10.28 |
| `com.jd.stat.bot.BotDetector` | 风控事件组装与上报 | NATIVE.md §10.28 |

## 重命名对照

见 `reports/readable_renames.tsv`（原混淆标识符 → 语义化名称）。

## 后续计划

1. JDG 101 签名链相关类（jdgs 构造、b4/b5/b6）；
2. 登录/路由：`LoginConstans`、`DeepLinkLoginHelper`、`JDLoginRouter`；
3. 网络栈：OkHttp 拦截器链、`HttpSetting`、签名头注入；
4. 通用工具类的批量语义化重命名。

## 包名还原（PACKAGE MAP）

JDG SDK 的类原本位于 1–2 字母混淆包（`at`、`bt`、`gs` … `zs`）。本目录已把它们还原为
语义包 `com.jd.security.jdguard.*`：

| 原混淆包 | 语义包 | 说明 |
|---|---|---|
| `at` | `com.jd.security.jdguard.fingerprint` | 设备指纹采集 |
| `bt` | `com.jd.security.jdguard.log` | 日志/编解码/进程工具 |
| `gs` | `com.jd.security.jdguard.sdk` | SDK 初始化与设置 |
| `hs` | `com.jd.security.jdguard.sign` | 签名管线 |
| `is` | `com.jd.security.jdguard.scheduler` | 调度任务 |
| `js` | `com.jd.security.jdguard.config` | 配置模型 |
| `ks` | `com.jd.security.jdguard.module` | 配置/升级模块 |
| `ls` | `com.jd.security.jdguard.handler` | 版本/策略处理器 |
| `ms` | `com.jd.security.jdguard.store` | 配置存储 |
| `ns` | `com.jd.security.jdguard.dynamic` | 动态脚本/VM 校验 |
| `os` | `com.jd.security.jdguard.engine` | 引擎/管理器/签名器 |
| `ps` | `com.jd.security.jdguard.provider` | 值提供者/周期任务 |
| `qs` | `com.jd.security.jdguard.body` | 请求体/接口契约 |
| `rs` | `com.jd.security.jdguard.uuid` | UUID 提供者 |
| `ss` | `com.jd.security.jdguard.stat` | 事件统计 |
| `ts` | `com.jd.security.jdguard.device` | 设备信息管理 |
| `us` | `com.jd.security.jdguard.scene` | 场景配置 |
| `vs` | `com.jd.security.jdguard.net` | 网络客户端 |
| `ws` | `com.jd.security.jdguard.http` | HTTP 工具 |
| `xs` | `com.jd.security.jdguard.request` | 请求模型 |
| `ys` | `com.jd.security.jdguard.scanner` | 设备扫描器 |
| `zs` | `com.jd.security.jdguard.env` | 环境扫描 |

完整映射见 [`PACKAGE_MAP.md`](PACKAGE_MAP.md)（数据源 [`PACKAGE_MAP.json`](PACKAGE_MAP.json)）；
新增/调整映射后运行 `python3 tools/restore_packages.py`（幂等）。
未还原的混淆类引用（如 `qs.i` 接口集合）暂时保留原混淆名，类级还原时同步替换。
