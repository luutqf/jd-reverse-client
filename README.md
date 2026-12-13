# jd-reverse-client

**JD App 逆向还原成果管理客户端**（独立项目）。

配合 [`jd-reverse`](https://github.com/luutqf/jd-reverse) 仓库使用：把还原进度、包名映射、
语义化索引、文档与覆盖数据导出为 JSON，并在浏览器中提供仪表盘 / 包清单 / 映射 / 索引 / 文档视图。

- **在线版（GitHub Pages）**：https://luutqf.github.io/jd-reverse-client/
- **仓库**：https://github.com/luutqf/jd-reverse-client

## 功能

- **仪表盘**：混淆包总数、类总数、已还原包、readable Java 数、INDEX 条目、批次/轮次统计、还原进度条；
- **包清单**：1483 个混淆包全量列表，支持搜索 / 状态筛选 / 排序；行内展示语义包名、类数、已还原 java 数；
- **包名映射**：22 个 JDG 混淆包 → `com.jd.security.jdguard.*` 的语义映射与说明；
- **语义化索引**：readable/INDEX.md 浏览（编号 / 路径 / 原类 / 说明 / 轮次）；
- **文档导航**：docs / readable / reports 的 Markdown 文档清单，一键跳转 jd-reverse GitHub；
- **CLI 管理**：`manage.py` 提供包状态查询、搜索、进度统计。

## 快速开始

```bash
# 1) 导出数据（默认读取同级的 ../jd-reverse）
python3 export_data.py --repo ../jd-reverse

# 2) 启动本地客户端
python3 serve.py            # http://127.0.0.1:8877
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
├── export_data.py      # 导出 jd-reverse 数据 → docs/data/*.json
├── manage.py           # CLI 管理（进度/搜索/包状态）
├── serve.py            # 本地静态服务
├── docs/
│   ├── index.html      # 单页客户端
│   ├── app.js          # 视图渲染与数据加载
│   ├── style.css       # 深色主题样式
│   └── data/           # 导出的 JSON（随仓库提交，便于离线/Pages 部署）
└── README.md
```

## 部署

`docs/` 为纯静态站点，可直接部署到 GitHub Pages（把 `docs/` 作为发布目录）。
`docs/data/*.json` 已随仓库提交，无需后端即可浏览；数据更新后重新导出并提交即可。

## 与 jd-reverse 的关系

- jd-reverse：逆向分析与还原结果（Java readable/、NATIVE 逆向笔记、b5/b6 算法验证、质量门禁）；
- jd-reverse-client（本项目）：对上述成果的**管理界面**，不修改 jd-reverse；
- 二者通过 `export_data.py` 的数据导出解耦，可分别演进。

## License

MIT
