# 登录配置开关全表（CCFLoginUtil，45 项）

> 数据源：`JDMobileConfig.getInstance().getConfig("JDLogin", <configName>, <key>, <default>)`。
> 默认值 "1"=开，"0"=关；getConfigDefaultOpen/Close/StringConfig 为通用读写封装。

| # | 方法 | configName | key | 默认 | 语义 |
|---|---|---|---|---|---|
| 1 | `aloneThreadSwitch()` | `aloneThread` | `enable` | `1` | 独立线程池开关（登录线程隔离） |
| 2 | `getConfigDefaultClose()` | `—` | `—` | `—` | 配置开关 |
| 3 | `getConfigDefaultOpen()` | `—` | `—` | `—` | 配置开关 |
| 4 | `getCountryCodeByIPDuration()` | `getCountryCodeByIP` | `duration` | `` | IP 取国家码缓存时长（默认常量） |
| 5 | `getCountryCodeByIPSwitch()` | `getCountryCodeByIP` | `enable` | `0` | IP 取国家码开关 |
| 6 | `getFindPwdUrl()` | `—` | `—` | `—` | 配置开关 |
| 7 | `getNewPinSwitch()` | `getNewPin` | `enable` | `1` | 新 pin 获取开关 |
| 8 | `getPinOptimizationSwitch()` | `getPinOptimization` | `enable` | `0` | pin 优化开关 |
| 9 | `getStringConfig()` | `—` | `—` | `—` | 配置开关 |
| 10 | `isEnableH5OpenDialogLogin()` | `h5OpenDialogLogin` | `enable` | `1` | H5 弹窗登录 |
| 11 | `isEnableHuaweiLogin()` | `huaweiAutoLogin` | `enable` | `0` | 华为自动登录 |
| 12 | `isEnableLogoutOnXApiWiMessage()` | `logoutOnXApiWiMessage` | `enable` | `0` | XApi 消息触发送出登录 |
| 13 | `isEnableOppoLogin()` | `oppoAutoLogin` | `enable` | `0` | OPPO 自动登录 |
| 14 | `isEnableSaveHuaweiKeyring()` | `saveHuaweiKeyring` | `enable` | `1` | 华为钥匙串保存 |
| 15 | `isEnableSaveOppoKeychain()` | `saveOppoKeychain` | `enable` | `1` | OPPO 钥匙串保存 |
| 16 | `isOpenCMSwitch4Router()` | `—` | `—` | `—` | 配置开关 |
| 17 | `isOpenCTSwitch4Router()` | `—` | `—` | `—` | 配置开关 |
| 18 | `isOpenCUSwitch4Router()` | `—` | `—` | `—` | 配置开关 |
| 19 | `isOpenChinaMobileLoginSwitch()` | `—` | `—` | `—` | 配置开关 |
| 20 | `isOpenChinaTelecomLoginSwitch()` | `—` | `—` | `—` | 配置开关 |
| 21 | `isOpenEgg()` | `—` | `—` | `—` | 配置开关 |
| 22 | `isOpenFaceLogin()` | `—` | `—` | `—` | 配置开关 |
| 23 | `isOpenHarmonySwitch()` | `—` | `—` | `—` | 配置开关 |
| 24 | `isOpenNativeBModel()` | `—` | `—` | `—` | 配置开关 |
| 25 | `isOpenNativeBusinessRegist()` | `—` | `—` | `—` | 配置开关 |
| 26 | `isOpenPopUpLogin()` | `—` | `—` | `—` | 配置开关 |
| 27 | `isOpenPopUpOneClick()` | `—` | `—` | `—` | 配置开关 |
| 28 | `isOpenRouterBModel()` | `—` | `—` | `—` | 配置开关 |
| 29 | `isOpenTelecomLoginSwitch()` | `—` | `—` | `—` | 配置开关 |
| 30 | `isOpenUnicom()` | `—` | `—` | `—` | 配置开关 |
| 31 | `isOpenWX()` | `—` | `—` | `—` | 配置开关 |
| 32 | `isSkipClearLocalCart()` | `—` | `—` | `—` | 配置开关 |
| 33 | `jcapPerfReportSwitch()` | `jcapDragonReportSwitch` | `enable` | `1` | JCAP 性能上报 |
| 34 | `jcapXwinWebviewSwitch()` | `jcapXwinWebviewSwitch` | `enable` | `1` | JCAP XWin WebView |
| 35 | `jdstEnableSwitch()` | `jdst` | `enable` | `1` | JD Stat 开关 |
| 36 | `loginEventStampSwitch()` | `loginEvent` | `timeStamp` | `` | 登录事件时间戳 |
| 37 | `loginLaunchSwitch()` | `loginLaunchSwitch` | `enable` | `0` | 启动登录 |
| 38 | `loginprivateProtocalswitch()` | `loginPrivateProtocolSwitch` | `enable` | `1` | 登录隐私协议 |
| 39 | `logoutOnXApiWiMessage()` | `—` | `—` | `—` | 配置开关 |
| 40 | `netPrivateProtocalSwitch()` | `—` | `—` | `—` | 配置开关 |
| 41 | `newLoginSwitch()` | `newLoginSwitch` | `enable` | `1` | 新登录流程 |
| 42 | `newOnewKeyLoginSwitch()` | `newLoginDetailSwitch` | `oneclick` | `1` | 新一键登录 |
| 43 | `newWXLoginSwitch()` | `newLoginDetailSwitch` | `wx` | `0` | 新微信登录 |
| 44 | `routerRegisterSwitch()` | `routerRegister` | `enable` | `1` | 路由注册 |
| 45 | `showActiveLogo()` | `—` | `—` | `—` | 配置开关 |

## 通用方法

| 方法 | 语义 |
|---|---|
| `getConfigDefaultOpen(name,key)` | 默认开（默认 "1"） |
| `getConfigDefaultClose(name,key)` | 默认关（默认 "0"） |
| `getStringConfig(name,key,default)` | 字符串配置（空则默认） |
| `getFindPwdUrl()` | 找回密码 URL（getConfig().optString("newfindpwd")） |

## 命名空间

```
JDMobileConfig 命名空间："JDLogin"
一键登录路由：onekeyRouterSwitch {cmRouterSwitch/ctRouterSwitch/cuRouterSwitch}
运营商开关：implictLoginSwitch/chinaTelecomLoginSwitch/chinaUnicomSwitch/telecomSwitch
```
