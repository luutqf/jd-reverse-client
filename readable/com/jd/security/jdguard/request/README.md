<!-- AUTO:package-readme -->
# `xs` 包导航

> JDG 请求实现

| 指标 | 数量 |
|---|---|
| Java 文件 | 17 |
| 语义化 | 17 |
| 结构副本 | 0 |

## 类清单

| 文件 | 类型 | INDEX 登记 |
|---|---|---|
| `AlertRequest.java` | 语义化 | xs.a` + `xs.b 告警报文请求（dsap.jd.com/alert/report，Authoriz |
| `ConfigOptions.java` | 语义化 | xs.d 配置请求选项（waapdg/config，V1/V3 锚点） |
| `ConfigRequest.java` | 语义化 | xs.c 配置请求（解密 data、launchid/waiting/202/429 分支 |
| `JdgPayloadBuilder.java` | 语义化 | xs.g 上报 payload 字段 1–15 构建器 + 加密 |
| `NettyOptions.java` | 语义化 | xs.k Netty 选项（sso.jd.com/appJdst/update） |
| `NettyRequest.java` | 语义化 | xs.j 通用 Netty 请求（code==1 成功） |
| `ReportRequest.java` | 语义化 | xs.e 上报请求基类（POST 拼接/重试/响应处理） |
| `RequestOptions.java` | 语义化 | xs.f 上报请求选项（baseUrl/path/重试/延迟/回调/队列） |
| `SsoUpdateRequest.java` | 语义化 | JDG `xs.k SSO 更新请求（/appJdst/update，sso.jd.com，retr |
| `UmtOptions.java` | 语义化 | xs.i UMT 选项（waapdg/report，v5/l0 字段） |
| `UmtRequest.java` | 语义化 | xs.h UMT 请求（jrpts 签名头、418 重试） |
| `UmtV5Request.java` | 语义化 | JDG `xs.h UMT v5 上报请求（jrpts g0 签名/418 重试） |
| `UpdateRequest.java` | 语义化 | JDG `xs.j SSO 更新封装（code==1 成功） |
| `UpgradeOptions.java` | 语义化 | xs.m 升级选项（waapdg/upgrade，V3 锚点） |
| `UpgradeRequest.java` | 语义化 | JDG `xs.l 升级请求封装（data 解密/202/429/200） |
| `UpgradeRequestV3.java` | 语义化 | JDG `xs.m v3 升级请求体（field 12 v3、13=1） |
| `V5ReportRequest.java` | 语义化 | JDG `xs.i v5 上报请求体（field 12 v5/v1、16 l0） |

> 由 `tools/gen_package_readme.py` 自动生成；全量索引见 [INDEX.md](../../../../../INDEX.md)。
