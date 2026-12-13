# jd-reverse-client

**JD App 逆向还原成果管理客户端** —— 原生 Android 应用（Java），配合
[`jd-reverse`](https://github.com/luutqf/jd-reverse) 仓库使用。

把还原进度、包清单、包名映射与文档索引导出为 JSON，随 APK 打包；App 内以原生列表界面
浏览、搜索、筛选还原成果。

## 功能

- **仪表盘**：混淆包总数、混淆类总数、已还原包数（含百分比）、readable Java 数、INDEX 条目；
- **包清单**：1483 个混淆包的完整列表，原生列表展示「混淆包 → 语义包」、类数、已还原 java 数；
- **筛选**：全部 / 已还原 / 未还原；
- **搜索**：按混淆包名或语义包名实时过滤；
- **详情**：点击条目查看类数、已还原 java 数与 JDG 包说明（如「设备指纹采集」）；
- **数据驱动**：`export_data.py` 从 jd-reverse 导出 `assets/data/*.json`，App 启动时加载。

## 构建

要求：JDK 17、Android SDK（compileSdk 35）。

```bash
# Debug APK
./gradlew assembleDebug
# 产物：app/build/outputs/apk/debug/app-debug.apk

# 安装到已连接设备/模拟器
./gradlew installDebug
```

首次构建需在 `local.properties` 指定 SDK：

```
sdk.dir=/path/to/Android/sdk
```

## 数据管线

```bash
# 从同级的 ../jd-reverse 导出数据 → app/src/main/assets/data/
python3 export_data.py --repo ../jd-reverse
```

| 数据 | 来源 | 用途 |
|---|---|---|
| `stats.json` | jd-reverse 各文件统计 | 仪表盘数字 |
| `packages.json` | `reports/package_inventory.csv` | 包清单与还原状态 |
| `mapping.json` | `readable/PACKAGE_MAP.json` | 混淆包 → 语义包映射 |
| `index.json` | `readable/INDEX.md` | 语义化索引（当前 App 未展示，供后续扩展） |
| `docs.json` | docs/readable/reports 的 .md 清单 | 文档导航（供后续扩展） |

## 目录结构

```
jd-reverse-client/
├── app/
│   ├── build.gradle
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/jdreverse/client/    # 原生客户端（Java）
│       │   ├── MainActivity.java         # 列表界面 + 搜索/筛选
│       │   ├── DataRepository.java       # assets JSON 加载
│       │   └── Entry.java
│       └── assets/data/                  # 导出的 JSON
├── export_data.py                        # 数据导出（读取 jd-reverse）
├── manage.py                             # CLI 查询（stats/packages/mapping/search）
├── Makefile                              # data / build / install / check
├── gradle/ + gradlew                     # Gradle Wrapper 8.13
└── README.md
```

## CLI 查询

```bash
python3 manage.py stats
python3 manage.py packages --status restored
python3 manage.py mapping
python3 manage.py search jdguard
```

## 与 jd-reverse 的关系

- **jd-reverse**：逆向分析仓库（`readable/` 语义化 Java 源码、NATIVE 逆向笔记、b5/b6 算法验证、质量门禁）；
- **jd-reverse-client**（本项目）：原生 Android 管理客户端，只读展示导出的还原数据，不修改 jd-reverse；
- 两者通过 `export_data.py` 的 JSON 导出解耦。

> 还原后的 Java 源码（`readable/`，1,362 文件 / 142 包）仍位于 jd-reverse 仓库：它们依赖整个
> App 的类与原生库，脱离 APK 依赖图无法独立编译；客户端以数据形式管理其还原进度。
> 若后续要做「可编译还原源码库」，需要先还原完整 App 依赖图，属于独立的大工程。

## License

MIT
