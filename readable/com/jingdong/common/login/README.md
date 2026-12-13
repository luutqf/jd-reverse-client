# 登录/账号包可读化副本

`com.jingdong.common.login` 共 46 个类，覆盖登录路由、常量、登录态、H5/一键登录、埋点与配置开关。

## 已语义化的登录链路核心类（8 个）

| 可读化文件 | 原类 | 说明 |
|---|---|---|
| `LoginConstants.java` | `LoginConstans` | 登录常量总表（运营商凭据/登录事件/上次登录方式/SPM/预取号码） |
| `JDLoginRouter.java` | `JDLoginRouter` | JDRouter 登录桥（hasLogin/getA2/needLoginCheckA2/登录广播/登录方式） |
| `LoginReportUtil.java` | `LoginReportUtil` | 登录埋点（JdLoginAttempt 状态机、bizId 410/486、异常 709/999、jdAuthLogin 阶段码 8000–8010） |
| `LoginUserBase.java` | `LoginUserBase` | 登录态核心（saveInfoAfterLogin/logoutOnCode3/logoutOnlineInfo/登录广播/Taro 广播） |
| `WebLoginUtil.java` | `WebLoginUtil` | H5 Web 登录（4 代理注入/refreshWebCookie/clearWebCookie/sendGetA4） |
| `WebReqCookieUtil.java` | `WebReqCookieUtil` | Web Cookie 请求/清理（场景 1/3/4/5、线程池切换、initCookie 事件） |
| `MobileLoginUtil.java` | `MobileLoginUtil` | 手机号一键登录（运营商判定/SIM 状态/数据网络/授权码） |
| `CCFLoginUtil.java` | `CCFLoginUtil` | 登录配置开关总表（30+ JDLogin 开关） |
| `LoginConfigration.java` | `LoginConfigration` | 编译期登录配置（forceLogin/launchCommonLogin） |
| `WebReqLoginTokenUtil.java` | `WebReqLoginTokenUtil` | Web 登录 token 开关（initCookie/ptLoginStartup） |
| `LoginCrytoUtil.java` | `LoginCrytoUtil` | 登录加密种子 / shName（Android ID） |
| `DeviceFingerUtil.java` | `DeviceFingerUtil` | 设备指纹合并（devicefinger + jmafinger） |
| `LoginEvent.java` | `LoginEvent` | 登录 EventBus 事件类型（11 种） |
| `LoginUserTemp.java` | `LoginUserTemp` | ILoginUserTemp 适配器 |
| `LoginLanguageUtil.java` | `LoginLanguageUtil` | 登录多语言（H5/验证码） |
| `LoginUserHelper.java` | `LoginUserHelper` | 登录执行器（executeLoginRunnable/afterSuccess） |
| `SafetyManager.java` | `SafetyManager` | 登录安全存储 + getCookies 拼接 |
| `SPUtil.java` | `SPUtil` | 首单追踪（deeplink firstorderFlag） |
| `LoginObserverManager.java` | `LoginObserverManager` | 登录回调队列 |
| `RegistObserverManager.java` | `RegistObserverManager` | 注册回调队列 |
| `ReadySwitchLoginUtil.java` | `ReadySwitchLoginUtil` | 切换账号前清理 |
| `DialogLoginUtil.java` | `DialogLoginUtil` | 弹窗登录（代理 + DeepLink 降级） |
| `BusinessRegistObserverManager.java` | `BusinessRegistObserverManager` | 业务注册观察者 |
| `FaceLoginHelper.java` | `FaceLoginHelper` | 人脸登录（已废弃） |
| `JDAuthLoginUtil.java` | `JDAuthLoginUtil` | 第三方 token 登录 |
| `LoginParamsManager.java` | `LoginParamsManager` | 登录参数载体 |
| `LoginLocationUtil.java` | `LoginLocationUtil` | 登录定位 |
| `LoginRouterSetting.java` | `LoginRouterSetting` | Router 注册任务 |

## 登录链路关键结论

### 1. 登录方式（lastLoginWay）

```text
AccountLogin / PhoneNumLogin / oneKeyLogin / FaceLogin /
GWLogin(+Bind/SendMsg) / jdAuthLogin(+SendMsg) /
QQLogin(+Bind/SendMsg) / WXLogin(+Bind/SendMsg)
```

### 2. 登录成功广播

```text
action = com.jingdong.action.user.login.in
extra: type / betweenSdkAndAppSendLoginEventTimeStamp / appSendLoginEventTime /
       refreshMode / paramData / previousPin / bigType
另发 Taro 广播（JDRouter JDHRMNMessageModule.broadcastMessage receiver=taro）
```

### 3. 登录事件时间窗

```text
CCFLoginUtil.loginEventStampSwitch()（JDLogin.loginEvent.timeStamp，默认 100ms，最大 300ms）
SDK→App 等待时长不足时延迟发送广播
```

### 4. 运营商一键登录

| 运营商 | SIM 号段 | 凭据 |
|---|---|---|
| 移动 CM | 46000/46002/46007 | appId 300011945212 |
| 联通 CU | 46001/46006/46009 | appId 99166000000000001050 |
| 电信 CT | 46003/46005/46011 | appId 8138112402 |

### 5. Web Cookie 场景码

| type | 场景 |
|---|---|
| 1 | logOut（登出） |
| 3 | code3（登录失效） |
| 4 | logoutOnXApiWiMessage |
| 5 | mato（manto 清理） |

## 与 JDG 的关系

- 登录页 `com.jd.lib.login.LoginActivity` 由 `LoginConstants.LOGINACTIVITY_PATH` 动态加载；
- 登录态（A2/pin）由 `UserUtil.getWJLoginHelper()` 提供；
- JDG 101 的 `sessionKey`（UMID）与 pin 无关，但 Cookie（safeCookie）会携带 `wskey`(A2) / `pin_hash`。
