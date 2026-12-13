<!-- AUTO:package-readme -->
# `zs` 包导航

> JDG 环境扫描（24 维度 / CRS / 截屏 / 传感器）

| 指标 | 数量 |
|---|---|
| Java 文件 | 16 |
| 语义化 | 16 |
| 结构副本 | 0 |

## 类清单

| 文件 | 类型 | INDEX 登记 |
|---|---|---|
| `ActivityPageTracker.java` | 语义化 | JDG `zs.a **Activity 页面轨迹**（ENTER/START/STOP/LEAVE |
| `CountryCodeResolver.java` | 语义化 | JDG `zs.b 国家码三级回退（SIM/网络/Locale） |
| `CrsCollector.java` | 语义化 | JDG `zs.e CRS 统一采集器（信号键并发采集/缓存/定时上报） |
| `CrsReporter.java` | 语义化 | JDG `zs.e CRS 采集上报（ps.i 周期 + 场景配置 crs.lp） |
| `EglContextHelper.java` | 语义化 | JDG `zs.c EGL 上下文辅助（GLES 3/2 回退 + Pbuffer） |
| `EnvScanUtils.java` | 语义化 | JDG `zs.k`（1690 行节选） **JDG 环境扫描工具集**（40+ 方法：OAID/无障碍/KeyAttes |
| `EnvironmentResultReporter.java` | 语义化 | JDG `zs.b0 环境扫描结果上报器（qs.e → vs.a 上报 → a0 回调） |
| `EnvironmentScanTask.java` | 语义化 | JDG `zs.a0`（4592 行节选） **EVA 环境扫描任务**（24 维度映射 + 维度 12/18 完整实现 + |
| `IfaaKeyReader.java` | 语义化 | JDG `zs.e0 **IFAA 密钥读取**（IfaaManagerService 事务 4 →  |
| `LoginJumpTracker.java` | 语义化 | zs.r0 **登录跳转来源追踪**（mReferrer/最近任务/launchedFrom |
| `MediaStoreScreenshotObserver.java` | 语义化 | JDG `zs.k0 **MediaStore 截屏监听**（ContentObserver + 关键 |
| `PageJumpReporter.java` | 语义化 | JDG `zs.r0 **页面跳转上报器**（launchedFrom/recentTasks/ref |
| `SensorFeatureCollector.java` | 语义化 | JDG `zs.m0 **传感器特征采集器**（5 类传感器 + grs/gra/lt/mgn/prs |
| `SkmsFingerprintReader.java` | 语义化 | JDG `zs.i0 **SKMS 指纹读取**（操作码 103/104/106/107 → JSON |
| `SoterKeyReader.java` | 语义化 | JDG `zs.p0 **SOTER 密钥读取**（ISoterService → Base64 JS |
| `TouchEventSampler.java` | 语义化 | JDG `zs.f0 触摸事件采样器 TRIT（概率采样/环形缓冲/15 字段） |

> 由 `tools/gen_package_readme.py` 自动生成；全量索引见 [INDEX.md](../../../../../INDEX.md)。
