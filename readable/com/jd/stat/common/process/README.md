<!-- AUTO:package-readme -->
# `com/jd/stat/common/process` 包导航

> JD Stat 设备环境与工具

| 指标 | 数量 |
|---|---|
| Java 文件 | 18 |
| 语义化 | 18 |
| 结构副本 | 0 |

## 类清单

| 文件 | 类型 | INDEX 登记 |
|---|---|---|
| `Cgroup.java` | 语义化 | —  |
| `ControlGroup.java` | 语义化 | JD Stat `process.ControlGroup 单个 cgroup 控制器（id:subsystems:path） |
| `DevSocketLister.java` | 语义化 | com.jd.stat.common.process.c 语义化深化（第 4 期第三批） |
| `LiveAppModel.java` | 语义化 | JD Stat `process.LiveAppModel 运行 App 模型（前台判定/UID/包名/包名校验） |
| `LiveProcessModel.java` | 语义化 | JD Stat `process.LiveProcessModel 运行进程模型（pid/进程名/cgroup/stat/status） |
| `MapsScanner.java` | 语义化 | com.jd.stat.common.process.a（兼容别名） 语义化深化（第 4 期第三批） |
| `ProcFile.java` | 语义化 | JD Stat `process.ProcFile /proc 文件包装（Parcelable + 全文缓存） |
| `ProcessAppEnumerator.java` | 语义化 | com.jd.stat.common.process.b 语义化深化（第 4 期第四批） |
| `ProcessCgroup.java` | 语义化 | JD Stat `process.Cgroup /proc/pid/cgroup 解析（按子系统查找） |
| `ProcessMapsScanner.java` | 语义化 | com.jd.stat.common.process.a 语义化深化（第 4 期第三批） |
| `ProcessScanCallback.java` | 语义化 | JD Stat `process.a$a 进程/maps 扫描回调接口 |
| `ProcessStat.java` | 语义化 | JD Stat `process.Stat /proc/pid/stat 解析（进程名 + 运行 CPU 核） |
| `ProcessStatm.java` | 语义化 | JD Stat `process.Statm /proc/pid/statm 解析（内存页字段） |
| `ProcessStatus.java` | 语义化 | JD Stat `process.Status /proc/pid/status 解析（Key:Value，Uid） |
| `RunningAppCollector.java` | 语义化 | JD Stat `process.b **运行 App 采集**（/proc/*/cmdline 扫描、label 缓 |
| `Stat.java` | 语义化 | —  |
| `Statm.java` | 语义化 | —  |
| `Status.java` | 语义化 | —  |

> 由 `tools/gen_package_readme.py` 自动生成；全量索引见 [INDEX.md](../../../../../INDEX.md)。
