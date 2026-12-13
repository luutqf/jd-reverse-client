# jd-reverse-client

**JD App 逆向还原成果管理客户端**（独立项目）。

配合 [`jd-reverse`](https://github.com/luutqf/jd-reverse) 仓库使用：把还原进度、包名映射、
语义化索引、文档与覆盖数据导出为 JSON，并在浏览器中提供仪表盘 / 包清单 / 映射 / 索引 / 文档视图。

- **在线版（GitHub Pages）**：https://luutqf.github.io/jd-reverse-client/
- **仓库**：https://github.com/luutqf/jd-reverse-client

## 功能

- **Java 还原源码**：仓库内置 `readable/`（**1,362 个 Java 文件 / 142 个包**，来自于 jd-reverse 的语义化还原：
  JDG SDK、JD Stat、登录/路由/网络栈等），可直接在 GitHub 浏览；
- **Java 源码视图**：客户端内按包浏览 Java 文件数、类名并跳转仓库；
- **仪表盘**：混淆包总数、类总数、已还原包、readable Java 数、INDEX 条目、批次/轮次统计、还原进度条；
- **包清单**：1483 个混淆包全量列表，支持搜索 / 状态筛选 / 排序；行内展示语义包名、类数、已还原 java 数；
- **包名映射**：22 个 JDG 混淆包 → `com.jd.security.jdguard.*` 的语义映射与说明；
- **语义化索引**：readable/INDEX.md 浏览（编号 / 路径 / 原类 / 说明 / 轮次）；
- **文档导航**：docs / readable / reports 的 Markdown 文档清单，一键跳转 jd-reverse GitHub；
- **CLI 管理**：`manage.py` 提供包状态查询、搜索、进度统计。

## 快速开始

```bash
# 1) 同步 Java 还原源码（从同级的 ../jd-reverse；仓库已内置一份）
make sync

# 2) 导出仪表盘数据（读取 ../jd-reverse + 本地 readable/）
make data

# 3) 启动本地客户端
make serve                 # http://127.0.0.1:8877

# 4) Java 语法检查
make check
```

也可以直接打开 `docs/index.html`（需通过 HTTP 访问以加载 JSON，可用 `serve.py`）。

## 数据来源与刷新

`export_data.py` 读取 jd-reverse 仓库以下文件并生成 `docs/data/*.json`：

| 数据 | 来源 | 用途 |
|---|---|---|
| `packages.json` | `reports/package_inventory.csv` | 全量混淆包清单与还原状态 |
| `mapping.json` | `readable/PACKAGE_MAP.json` | 混淆包 → 语义包映射 |
| `stats.json` | 各仓库文件实时统计 | 仪表盘数字与进度 |
| `index.json` | `readable/INDEX.md` | 语义化索引条目 |
| `docs.json` | docs/readable/reports 的 .md 清单 | 文档导航 |

刷新：`python3 export_data.py --repo ../jd-reverse`（建议 jd-reverse 更新后重跑）。

## 目录结构

```
jd-reverse-client/
├── readable/           # ★ 还原后的 Java 源码（1,362 文件 / 142 包 + INDEX/映射文档）
│   ├── com/jd/security/jdguard/…   # JDG 语义包（com.jd.security.jdguard.*）
│   ├── com/jd/stat/…               # JD Stat 语义包
│   ├── INDEX.md                    # 语义化索引（原类 → 路径 → 说明）
│   └── PACKAGE_MAP.md              # 混淆包 → 语义包映射
├── scripts/
│   ├── sync_readable.sh            # 从 jd-reverse 同步 readable/
│   └── check_java.sh               # Java 语法检查（javac -proc:none）
├── export_data.py      # 导出 jd-reverse 数据 → docs/data/*.json
├── manage.py           # CLI 管理（进度/搜索/包状态）
├── serve.py            # 本地静态服务
├── docs/               # 客户端（GitHub Pages 发布目录）
│   ├── index.html / app.js / style.css
│   └── data/           # 导出的 JSON（随仓库提交，便于离线/Pages 部署）
├── Makefile            # sync / data / serve / check / lint
└── README.md
```

## Java 源码说明

`readable/` 为 jd-reverse 的语义化还原源码副本，命名与目录结构保持与上游一致（便于对照）：

- 包名已语义化（如 `com.jd.security.jdguard.fingerprint`），原混淆标识记录在 INDEX「原类」列与文件注释；
- 源码依赖 Android SDK 与 JDG native 库（libjdg 等），属于**参考源码**，不要求在本仓库独立编译；
- 语法检查：`./scripts/check_java.sh`（或 `make check`）；
- 上游更新后同步：`./scripts/sync_readable.sh ../jd-reverse`（或 `make sync`）。

## 部署

`docs/` 为纯静态站点，可直接部署到 GitHub Pages（把 `docs/` 作为发布目录）。
`docs/data/*.json` 已随仓库提交，无需后端即可浏览；数据更新后重新导出并提交即可。

## 与 jd-reverse 的关系

- jd-reverse：逆向分析与还原结果（Java readable/、NATIVE 逆向笔记、b5/b6 算法验证、质量门禁）；
- jd-reverse-client（本项目）：对上述成果的**管理界面**，不修改 jd-reverse；
- 二者通过 `export_data.py` 的数据导出解耦，可分别演进。

## License

MIT
