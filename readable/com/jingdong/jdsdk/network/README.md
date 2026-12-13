# 京东网络栈可读化副本

本目录包含：

| 路径 | 文件数 | 内容 |
|---|---|---|
| `jdsdk/network/**` | 114 | JD SDK 网络层（HTTP、分发、执行器、toolbox、dependency） |
| `common/network/**` | 35 | 业务网络层（加密头控制、参数加密、网络工具） |

## 与 JDG 签名的关系

请求加签链路：

```text
HttpSettingTool.doSignUsingJdGuard(httpSetting, body)
  → IJDGuardPlugin.genSign(uri, body, contentType, method, isPost)   // dependency/IJDGuardPlugin.java
  → JDGuardHelper.getJDGuardPlugin().genSign(...)
  → hs.a/hs.e → canonical → os.a.Z → os.c.D → Bridge.entry(101)
  → 返回 {"jdgs": ...} 合并进 headerMap
```

语义化重写版本：`readable/com/jingdong/jdsdk/network/toolbox/JdGuardHeaderInjector.java`。

## 重点文件

- `dependency/IJDGuardPlugin.java`：JDG 签名插件接口（genSign/isEnable/isInWhiteList）；
- `toolbox/HttpSettingTool.java`：请求加签注入点；
- `toolbox/HttpSetting.java`：请求配置（url/postRawBytes/headerMap/functionId）；
- `common/network/encrypt/EncryptHeaderController`：加密/身份头；
- `common/network/encrypt/EncryptTool`：参数加密入口。
