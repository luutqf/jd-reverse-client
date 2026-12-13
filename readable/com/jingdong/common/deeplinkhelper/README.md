# DeepLink 路由包可读化副本（128 类）

DeepLink 体系负责通过 `openapp.jdmobile://` URL 启动页面，登录相关包括：

- `DeepLinkLoginHelper`：登录跳转入口（可带 returnUrl/source）；
- 登录页真实 Activity：`com.jd.lib.login.LoginActivity`（由 `LoginConstans.LOGINACTIVITY_PATH` 提供）；
- 与 JDG 的关系：登录请求同样会被网络层加 `jdgs` 头（见网络栈 README）。
