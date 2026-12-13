# common.d（AppInfoUtils）方法对照表

> 原类 `com.jd.stat.common.d`（1189 行）→ readable `AppInfoUtils`（908 行）语义实现 / 兼容别名。

| # | 返回类型 | 原方法签名 | readable 语义实现 |
|---|---|---|---|
| 1 | `c` | `d.a()` | AppStats a(Context) 重载（App 统计） |
| 2 | `c` | `d.b(Context)` | AppStats b(Context) |
| 3 | `int` | `d.c(Context)` | App 统计字段 |
| 4 | `int` | `d.d(Context)` | buildStats(ctx) |
| 5 | `String` | `d.e()` | SIM 属性 JSON（兼容名 e） |
| 6 | `int` | `d.f()` | isEmulator() |
| 7 | `Pair<String, String>` | `d.g(Context)` | emulatorFingerprint(ctx) |
| 8 | `String` | `d.h(Context)` | androidId 读取 |
| 9 | `int` | `d.i(Context)` | versionCode（兼容名 i） |
| 10 | `String` | `d.j()` | deviceId |
| 11 | `String` | `d.k()` | installSource |
| 12 | `String` | `d.l()` | channel |
| 13 | `String` | `d.m(Context)` | appName(ctx) |
| 14 | `String` | `d.n(Context)` | jmaAppName(ctx) |
| 15 | `String` | `d.o(Context)` | appInfo JSON |
| 16 | `String` | `d.p()` | appVersion |
| 17 | `PackageInfo` | `d.q(Context)` | packageInfo(ctx) |
| 18 | `String` | `d.r()` | appId |
| 19 | `int` | `d.s()` | appType |
| 20 | `int` | `d.t(Context)` | WatchDog（兼容名 t） |
| 21 | `List<String>` | `d.u(Context)` | SCREEN_ON 列表（兼容名 u） |
| 22 | `String` | `d.v(Context)` | CREATOR ClassLoader（兼容名 v） |
| 23 | `c` | `d.a(Context)` | buildStats 重载 |
| 24 | `c` | `d.b(Context,c)` | AppInfo 合并 |
| 25 | `String` | `d.c()` | appId 字符串 |
| 26 | `JSONObject` | `d.d()` | 设备 JSON |
| 27 | `boolean` | `d.e(Context)` | isOwnApp(ctx) |
| 28 | `String` | `d.f(Context)` | versionName(ctx) |
| 29 | `String` | `d.g()` | channel 字符串 |
| 30 | `JSONObject` | `d.h()` | device JSON |
| 31 | `String` | `d.i()` | appVersion 名 |
| 32 | `String` | `d.j(Context)` | installTime(ctx) |
| 33 | `String` | `d.k(Context)` | updateTime(ctx) |
| 34 | `String` | `d.l(Context)` | signature(ctx) |
| 35 | `boolean` | `d.m()` | isSystemApp() |
| 36 | `boolean` | `d.n()` | isDebuggable() |
| 37 | `boolean` | `d.o()` | isHuawei() |
| 38 | `String` | `d.p(Context)` | appPath(ctx) |
| 39 | `boolean` | `d.q()` | isEmulator 判断 |
| 40 | `String` | `d.r(Context)` | packageName(ctx) |
| 41 | `int` | `d.s(Context)` | versionCode(ctx) |
| 42 | `c` | `d.a(Context,c)` | AppInfo 构建 |
| 43 | `String` | `d.b(byte[])` | byte→String |
| 44 | `Map<String, Pattern>` | `d.c(Map<String,String>)` | （语义实现见类） |
| 45 | `c` | `d.a(Context,String,c)` | 单包构建 |
| 46 | `JSONObject` | `d.b(Map<String,String>)` | （语义实现见类） |
| 47 | `void` | `d.c(Context,c)` | AppInfo 补充 |
| 48 | `String` | `d.a(int,int)` | SELinux 域表 |
| 49 | `Signature[]` | `d.b(Context,String)` | 签名信息 |
| 50 | `String` | `d.a(Context,String)` | 包名信息 |
| 51 | `String[]` | `d.b()` | build stats |
| 52 | `String` | `d.a(byte[])` | byte→String |
| 53 | `JSONObject` | `d.a(Map<String,String>)` | （语义实现见类） |
| 54 | `void` | `d.a(com.jd.stat.common.callback.a<Pair<String,String>>)` | （语义实现见类） |
| 55 | `boolean` | `d.a(String)` | isOwnApp(String) |

总计：**55** 个方法签名（含重载与内部类方法）。
