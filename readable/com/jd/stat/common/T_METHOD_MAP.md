# common.t（DeviceEnvironmentInfo）方法对照表

> 原类 `com.jd.stat.common.t`（2204 行，76 个签名）→ readable `DeviceEnvironmentInfo` 语义实现 / 兼容别名。

| # | 返回类型 | 原方法签名 | readable 语义实现 |
|---|---|---|---|
| 1 | `String` | `t.A()` | deviceDescription() |
| 2 | `String` | `t.B()` | httpProxy() |
| 3 | `String` | `t.C()` | securityInitInfo() |
| 4 | `String` | `t.D()` | Build.UNKNOWN |
| 5 | `String` | `t.E()` | emmcCidFromBlock() |
| 6 | `StatFs` | `t.F()` | dataStatFs()（private） |
| 7 | `String` | `t.G()` | systemFeatureClasses() |
| 8 | `boolean` | `t.H()` | hasRootCmd() |
| 9 | `boolean` | `t.I()` | hasRootCmdAlt() |
| 10 | `boolean` | `t.J()` | isExternalStorageMounted() |
| 11 | `String` | `t.K()` | mountCheck() |
| 12 | `boolean` | `t.L()` | hasSuBinary() |
| 13 | `Pair<String, String>` | `t.M()` | emulatorFingerprint() |
| 14 | `String` | `t.N()` | radioVersion() |
| 15 | `String` | `t.O()` | procCpuinfo() |
| 16 | `int` | `t.a(Context context, int i11)` | （语义实现见类） |
| 17 | `long` | `t.b(String str)` | （语义实现见类） |
| 18 | `String` | `t.c(Context context)` | （语义实现见类） |
| 19 | `String` | `t.d(String str)` | （语义实现见类） |
| 20 | `String` | `t.e()` | selinuxStatus() |
| 21 | `String` | `t.f(Context context)` | （语义实现见类） |
| 22 | `String` | `t.g()` | procCpuinfo() |
| 23 | `String` | `t.h()` | processList() |
| 24 | `int` | `t.i(Context context)` | （语义实现见类） |
| 25 | `int` | `t.j()` | batteryTemperature()（private） |
| 26 | `int` | `t.k()` | bluetoothState()（private） |
| 27 | `String` | `t.l()` | deviceDescription() |
| 28 | `String` | `t.m()` | deviceDescriptionNative() |
| 29 | `String` | `t.n()` | procMeminfo() |
| 30 | `String` | `t.o()` | procMounts() |
| 31 | `String` | `t.p()` | procCpuinfo() |
| 32 | `int` | `t.q(Context context)` | （语义实现见类） |
| 33 | `int` | `t.r()` | cpuCores() |
| 34 | `String` | `t.s()` | displayInfo() |
| 35 | `int` | `t.t(Context context)` | （语义实现见类） |
| 36 | `String` | `t.u()` | inputMethods()（private） |
| 37 | `String` | `t.v()` | inputDevices() |
| 38 | `String` | `t.w(Context context)` | （语义实现见类） |
| 39 | `String` | `t.x()` | brandCheck() |
| 40 | `String` | `t.y()` | ipv4Addresses() |
| 41 | `String` | `t.z()` | networkStateJson() |
| 42 | `boolean` | `t.A(Context context)` | （语义实现见类） |
| 43 | `boolean` | `t.B(Context context)` | （语义实现见类） |
| 44 | `boolean` | `t.C(Context context)` | （语义实现见类） |
| 45 | `boolean` | `t.D(Context context)` | （语义实现见类） |
| 46 | `Set<String>` | `t.E(Context context)` | （语义实现见类） |
| 47 | `String` | `t.a(Context context, String str)` | （语义实现见类） |
| 48 | `String` | `t.b()` | deviceDescription() |
| 49 | `String` | `t.c(String str)` | （语义实现见类） |
| 50 | `List<ResolveInfo>` | `t.d(Context context)` | （语义实现见类） |
| 51 | `String` | `t.e(Context context)` | （语义实现见类） |
| 52 | `boolean` | `t.f()` | isExternalStorageMounted() |
| 53 | `String` | `t.g(Context context)` | （语义实现见类） |
| 54 | `String` | `t.h(Context context)` | （语义实现见类） |
| 55 | `String` | `t.i()` | securityInitInfo() |
| 56 | `long[]` | `t.j(Context context)` | （语义实现见类） |
| 57 | `String` | `t.k(Context context)` | （语义实现见类） |
| 58 | `String` | `t.l(Context context)` | （语义实现见类） |
| 59 | `String` | `t.m(Context context)` | （语义实现见类） |
| 60 | `String` | `t.n(Context context)` | （语义实现见类） |
| 61 | `String` | `t.o(Context context)` | （语义实现见类） |
| 62 | `String` | `t.p(Context context)` | （语义实现见类） |
| 63 | `String` | `t.q()` | proc 文件读取 |
| 64 | `List<Sensor>` | `t.r(Context context)` | （语义实现见类） |
| 65 | `String` | `t.s(Context context)` | （语义实现见类） |
| 66 | `String` | `t.t()` | deviceDescription+native |
| 67 | `String` | `t.u(Context context)` | （语义实现见类） |
| 68 | `String` | `t.v(Context context)` | （语义实现见类） |
| 69 | `String[]` | `t.w()` | strings 数组（private） |
| 70 | `String` | `t.x(Context context)` | （语义实现见类） |
| 71 | `String` | `t.y(Context context)` | （语义实现见类） |
| 72 | `boolean` | `t.z(Context context)` | （语义实现见类） |
| 73 | `String` | `t.a(Display display, String str, long j11, long j12)` | （语义实现见类） |
| 74 | `String` | `t.b(Context context)` | （语义实现见类） |
| 75 | `boolean` | `t.c()` | QEMU socket |
| 76 | `boolean` | `t.d()` | goldfish tty |
| 77 | `String` | `t.e(String str)` | （语义实现见类） |
| 78 | `String[]` | `t.f(String str)` | （语义实现见类） |
| 79 | `String` | `t.b(Context context, String str)` | （语义实现见类） |
| 80 | `boolean` | `t.a(int i11)` | （语义实现见类） |
| 81 | `boolean` | `t.a(String str, String str2)` | （语义实现见类） |
| 82 | `boolean` | `t.a(String str, String str2, String str3)` | （语义实现见类） |
| 83 | `boolean` | `t.a(String[] strArr)` | （语义实现见类） |
| 84 | `int[]` | `t.a(Context context)` | （语义实现见类） |

总计：**84** 个方法签名（含重载）。
