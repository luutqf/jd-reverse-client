# 一键登录（运营商取号）指南（MobileLoginUtil，699 行）

> 中国移动（CM）/ 中国电信（CT）/ 中国联通（CU）一键登录能力判定与取号链路。

## 一、运营商 SIM 前缀表

| 运营商 | SIM Operator 前缀 | 判定方法 |
|---|---|---|
| 中国移动 CM | `46000` / `46002` / `46007` | `isCMOperateType` |
| 中国电信 CT | `46003` / `46005` / `46011` | `isTelecomOperateType` |
| 中国联通 CU | `46001` / `46006` / `46009` | `isUnicomOperateType` |

**来源**：`TelephonyManager.getSimOperator()`。

## 二、能力判定公式（canGoTo*）

```text
canGoToTelecom() = 开关(isOpenTelecomLogin) && SIM 就绪(getSimiState)
                   && 电信卡(isTelecomOperateType) && 数据网络(dataEnable)

canGoToUnicom()  = 开关(isOpenUnicom) && SIM 就绪
                   && 联通卡(isUnicomOperateType) && 数据网络(dataEnable)

canGoToUnicomWithoutData() = 同上但无需数据网络
```

### dataEnable（数据网络判定）

```text
activeNetworkInfo.isAvailable():
  TYPE_WIFI(1)：需 CHANGE_NETWORK_STATE 权限 && isMobileEnableReflex()（反射 getMobileDataEnabled）
                → "流量数据 WIFI 同开" → true
  TYPE_MOBILE(0)：NetworkInfo.State.CONNECTED → true
其他（无网络）→ false
```

### getSimiState（SIM 就绪）

```text
checkPreGetMobile()：ONEKEY_LOGIN_OPERATETYPE 和 ONEKEY_LOGIN_PHONENUMBER 均非空
```

## 三、路由开关（4Router）

```text
enableCM4Router() = isOpenCMSwitch4Router && SIM 就绪 && "CM".equals(getOperateType) && dataEnable
enableCT4Router() = isOpenCTSwitch4Router && SIM 就绪 && isTelecomOperateType && dataEnable
enableCU4Router() = isOpenCUSwitch4Router && SIM 就绪 && isUnicomOperateType && dataEnable
enablePreGetMobile4Router() = CM || CU || CT
```

**用途**：一键登录路由（免跳转直接取号）。

## 四、取号链路

```text
getAccessCode(callback):
  ① JDPrivacyHelper.isAcceptPrivacy(app) 未同意 → onFail(setResult(1))
  ② enablePreGetMobile4Router() → UserUtil.getOneKeyLoginHelper().getAccessToken(...)
  ③ 否则 → preGetMobile(...) / getAccessCodeForRouter(...)
```

**accessCode 缓存**：

```text
unicomAccessCode     联通 accessCode
unicomSecurityPhone  联通安全手机号
checkUnicomAccessCode() = 两者均非空
```

## 五、AuthnHelper 初始化

```text
initAuthn(context) / initAuthn(context, listener)
getAuthnHelperIfOpenMobileLogin()：开关开启时返回 AuthnHelper
getMobileTimeout() = 5000（timeout 静态字段）
```

## 六、关键常量

| 常量 | 值 |
|---|---|
| CHINA_UNICOM_APPID | `99166000000000001050` |
| CHINA_UNICOM_APPSECRET | `ed22001054d78268bc1367f5432e34bf` |
| timeout | 5000（ms） |
| TAG | "WJLogin.MobileLoginUtil" |

## 七、相关类

| 类 | 关系 |
|---|---|
| `CCFLoginUtil` | 开关来源（isOpenUnicom/isOpenTelecomLoginSwitch/4Router） |
| `MobileDeviceUtil` | `getOperateType(context)` 返回 "CM"/"CT"/"CU" |
| `UserUtil.getOneKeyLoginHelper()` | 取号 SDK（getAccessToken/preGetMobile） |
| `JdSdk.getInstance().getApplication()` | 全局 Context |
| `LoginConstans` | ONEKEY_LOGIN_OPERATETYPE / ONEKEY_LOGIN_PHONENUMBER |
