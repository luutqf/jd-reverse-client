# common.d ↔ AppInfoUtils / AppBaseUtil 覆盖分工

> 同一原类 `com.jd.stat.common.d`（1189 行）在两个可读文件中的分工与映射。

## 一、AppInfoUtils（主实现，908 行）

| 原方法 | 语义实现 | 说明 |
|---|---|---|
| `d.a()` | `AppStats a(Context)` | App 统计（包名/类型/渠道/版本） |
| `d.b(Context)` | `AppStats b(Context)` | App 统计（其他 App） |
| `d.c/d.d(Context)` | 内部字段 | App 统计字段访问 |
| `d.e()` | `e()` | SIM 属性 JSON（gsm.*） |
| `d.f()` | `isEmulator()` | 模拟器判定 |
| `d.g(Context)` | `emulatorFingerprint(ctx)` | 模拟器指纹 |
| `d.h(Context)` | androidId 读取 | Settings.Secure |
| `d.i(Context)` | `i(Context)` | versionCode |
| `d.j()` | deviceId | 设备 ID |
| `d.k/l` | installSource/channel | 安装来源/渠道 |
| `d.m/n(Context)` | appName/jmaAppName | 应用名 |
| `d.o(Context)` | appInfo JSON | App 信息 JSON |
| `d.p/r/s` | appVersion/appId/appType | 版本/ID/类型 |
| `d.q(Context)` | `q(Context)` | PackageInfo |
| `d.t(Context)` | `t(Context)` | WatchDog 多开检测 |
| `d.u(Context)` | `u(Context)` | SCREEN_ON 接收者 |
| `d.v(Context)` | `v(Context)` | CREATOR ClassLoader 校验 |
| `d.b(byte[])` | byte→String | 工具 |
| `d.c(Map)` | 属性→Pattern | SELinux 域表 |
| `d.a(int,int)` | SELinux 域表 | 检测域 |
| `d.a(String)` | `isOwnApp(String)` | 自家 App 判定 |

## 二、AppBaseUtil（App 模型 + 补充检测，467 行）

| 方法 | 语义 |
|---|---|
| `AppInfo`（内部类） | App 信息模型（ownApp/appType/channel/versionName/packageName） |
| `buildAppInfo(Context)` | 构建 AppInfo（自家/其他 App 分支） |
| `appInfo(Context)` | AppInfo 获取（带缓存） |
| `mainAppInfo(Context)` | 主 App 信息字符串 |
| `simStateJson()` | SIM 状态 JSON（gsm.* 5 项） |
| `androidSdkVersion()` | SDK 版本 |
| `installTimes(Context)` | 安装/更新时间 Pair |
| `packageName/versionCode(Context)` | 包名/版本号 |
| `oemUnlockProperties()` | OEM 解锁属性（ro.oem_unlock*） |
| `triTouchFlag()` | 三指触摸标志 |
| `hookServices()` | Hook 服务枚举 |
| `installerPackage/channelName(Context)` | 安装器/渠道 |
| `installable()` | 可安装性 |
| `isDocker()` | Docker 容器检测 |
| `screenOnReceivers(Context)` | SCREEN_ON 接收者 |
| `classLoaderCheck(Context)` | ClassLoader 一致性 |
| `packageNameFromAppId/appIdFromPkg` | AppID ↔ 包名映射（105/109/110/119 等） |
| `keywordsFromAppId(String)` | AppID 关键词 |

## 三、分工结论

```text
AppInfoUtils  ：common.d 的 23 个方法全实现（含 5 个原方法名 e/i/t/u/v），主采集器；
AppBaseUtil  ：AppInfo 模型 + 检测补充（OEM/三指/Hook/Docker/ClassLoader/AppID 映射）；
两者互补，非重复实现；FIELD_SEMANTICS 中 AppInfo 类字段来自 AppBaseUtil.AppInfo。
```
