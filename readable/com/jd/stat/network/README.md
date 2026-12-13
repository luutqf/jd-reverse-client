<!-- AUTO:package-readme -->
# `com/jd/stat/network` 包导航

> JD Stat 模块

| 指标 | 数量 |
|---|---|
| Java 文件 | 12 |
| 语义化 | 12 |
| 结构副本 | 0 |

## 类清单

| 文件 | 类型 | INDEX 登记 |
|---|---|---|
| `ExceptionCodes.java` | 语义化 | JD Stat `network.ExceptionEnum 网络异常码表（-1001…-1006/-1200） |
| `HttpRequest.java` | 语义化 | JD Stat `network.c **HTTP 请求核心（完整版）**（重试循环/前后台校验/stagger/Co |
| `JmaThreadPool.java` | 语义化 | JD Stat `network.b JD Stat 线程池（core=4/max=∞/JmaThread） |
| `NetworkException.java` | 语义化 | JD Stat `network.NetworkException 网络异常（错误码/请求/响应/上报 JSON） |
| `NetworkResponse.java` | 语义化 | JD Stat `network.e HTTP 响应模型（状态码/字节/头/charset 解码） |
| `NetworkUtils.java` | 语义化 | JD Stat `network.a 网络可用性判断 |
| `RequestStatistics.java` | 语义化 | JD Stat `network.d 请求统计（总数/失败数/最近失败时间） |
| `RetryPolicy.java` | 语义化 | JD Stat `network.g 重试策略（异常白/黑名单 + 次数/取消检查） |
| `RetryQueue.java` | 语义化 | JD Stat `network.h **重试队列**（retryApi 白名单/retryMaxSize/双队列） |
| `RetryRequest.java` | 语义化 | JD Stat `network.i **重试请求模型**（url/method/body/headers/cooki |
| `SyntheticCastUtil.java` | 语义化 | JD Stat `network.l 合成类型转换（X509ExtendedTrustManager） |
| `TlsCertificateUtil.java` | 语义化 | JD Stat `network.j **TLS 证书监控**（证书链截获/变更检测/定期 alterReport 探 |

> 由 `tools/gen_package_readme.py` 自动生成；全量索引见 [INDEX.md](../../../../INDEX.md)。
