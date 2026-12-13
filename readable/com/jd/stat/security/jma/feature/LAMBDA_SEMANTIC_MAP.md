# feature lambda 语义映射（97 类）

> 合成 lambda 类 → 调用目标 → readable/ 语义实现；与 LAMBDA_CLASSES.md（字段→类）、LAMBDA_IMPL.md（类→目标）互补。

| lambda 类 | 调用目标 | 关联字段 | 语义实现 |
|---|---|---|---|
| `a` | `?` | — | 原文件/直接返回 |
| `a0` | `com.jd.stat.common.p.b()` | `awel` | ProcessCollector.b |
| `a1` | `com.jd.stat.common.g.b()` | `kuuc` | RepackageDetector.b |
| `a7` | `com.jd.stat.security.jma.feature.hookdetect.b.n()` | `fileAbnormal`, `fileAbnormal` | HookCheckUtils.n |
| `a8` | `com.jd.stat.common.y.a()` | `abi` | AbiInfoProvider.a |
| `aa` | `com.jd.stat.common.d.l()` | `fxym`, `fxym` | AppInfoUtils.l |
| `b5` | `com.jd.stat.common.t.N()` | — | DeviceEnvironmentInfo.radioVersion |
| `b6` | `com.jd.stat.common.t.y()` | `ipAddress`, `ipAddress` | DeviceEnvironmentInfo.ipAddresses |
| `ba` | `NativeInfo.getProcSelfexe()` | `ffgv` | NativeInfo.getProcSelfexe |
| `bb` | `com.jd.stat.common.p.d()` | `ppac` | ProcessCollector.d |
| `c` | `?` | — | 原文件/直接返回 |
| `c7` | `com.jd.stat.security.jma.feature.hookdetect.b.m()` | `hxxa` | HookCheckUtils.m |
| `c9` | `com.jd.stat.common.j.c()` | `dbum` | JsonBuilder.c |
| `d` | `?` | — | 原文件/直接返回 |
| `d1` | `com.jd.stat.common.w.w()` | `jqoo` | ScreenShotListenManager.w |
| `d2` | `com.jd.stat.common.w.o()` | `lmpq` | ScreenShotListenManager.o |
| `d3` | `BaseInfo.getOSName()` | `display` | BaseInfo.getOSName |
| `e1` | `com.jd.stat.common.w.i()` | `jrpp` | ScreenShotListenManager.i |
| `e2` | `com.jd.stat.common.d.k()` | `qbht`, `qbht` | AppInfoUtils.k |
| `f3` | `com.jd.stat.common.t.G()` | `xtbb` | DeviceEnvironmentInfo.systemFeatureClasses |
| `f6` | `com.jd.stat.common.t.x()` | `rmdv` | DeviceEnvironmentInfo.romVersionExtra |
| `f7` | `com.jd.stat.common.t.B()` | `proxyInfo` | DeviceEnvironmentInfo.isKeyguardSecure |
| `fa` | `com.jd.stat.common.s.b()` | `ulan` | SystemSettingsProbe.b(adb/NFC) |
| `g2` | `com.jd.stat.common.t.s()` | `qdlv` | DeviceEnvironmentInfo.secondaryDisplays |
| `g9` | `com.jd.stat.common.t.E()` | `dwph` | DeviceEnvironmentInfo.emmcCidFromBlock |
| `ga` | `com.jd.stat.common.t.A()` | `kttb` | DeviceEnvironmentInfo.wifiEnabled |
| `h2` | `com.jd.stat.common.feature.alter.a.a()` | `qciu` | CdnStats.a(统计) |
| `h8` | `com.jd.stat.common.i.d()` | `fcgn` | DeviceFingerprint |
| `h9` | `com.jd.stat.common.t.v()` | `dxqi`, `dxqi` | DeviceEnvironmentInfo.inputDevices |
| `i0` | `Boolean.valueOf(com.jd.stat.common.t.d())` | `isQEmuDriverExist` | 原文件/直接返回 |
| `i1` | `DeviceFingerprint.d()` | `hdfg` | 原文件/直接返回 |
| `ib` | `com.jd.stat.common.c0.a()` | `jjk` | UniqueInfoDetectUtil.a(boot_id) |
| `j1` | `NativeInfo.getUnidbgDetect()` | `ovwy` | NativeInfo.getUnidbgDetect |
| `j2` | `com.jd.stat.common.t.C()` | `rm` | DeviceEnvironmentInfo.romVersion |
| `k` | `?` | — | 原文件/直接返回 |
| `k1` | `com.jd.stat.common.t.g()` | `pbhi` | DeviceEnvironmentInfo.processList |
| `k5` | `com.jd.stat.common.t.D()` | `sdCid` | DeviceEnvironmentInfo.emmcCidFromHost |
| `k6` | `this.f25068a.getPackageName()` | — | 原文件/直接返回 |
| `k8` | `com.jd.stat.security.g.o()` | `oaid`, `oaid` | JdStatGlobalContext.o |
| `kb` | `com.jd.stat.common.j.b()` | `jms` | JsonBuilder.b |
| `l1` | `com.jd.stat.common.t.h()` | `pcil` | DeviceEnvironmentInfo.inputMethods |
| `l8` | `com.jd.stat.common.a0.b()` | `lach`, `opt` | AbiInfoProvider.b(64bit) |
| `lb` | `com.jd.stat.common.w.n()` | `bwzi` | ScreenShotListenManager.n |
| `m0` | `com.jd.stat.common.d.p()` | `ejml` | AppInfoUtils.p |
| `m6` | `com.jd.stat.common.utils.o.a()` | `currentTime`, `currentTime` | JdStatUtils.o.a(命令执行) |
| `m8` | `com.jd.stat.common.a0.a()` | `fet` | AbiInfoProvider.a(32bit) |
| `m9` | `com.jd.stat.common.d.r()` | `eknm` | AppInfoUtils.r |
| `mb` | `com.jd.stat.common.p.a()` | `tnt`, `tnt` | ProcessCollector.a |
| `n1` | `com.jd.stat.common.c.d()` | `ssp` | CheatAppDetector.d |
| `n4` | `com.jd.stat.common.d.e()` | `gmsl` | AppInfoUtils.simProperties |
| `n5` | `BaseInfo.getWifiMacAddress()` | `wifiMac` | BaseInfo.getWifiMacAddress |
| `n9` | `com.jd.stat.common.t.K()` | `empo` | DeviceEnvironmentInfo.mountCheck |
| `na` | `com.jd.stat.common.t.n()` | `cpuFrequency` | DeviceEnvironmentInfo.procMeminfo |
| `o1` | `n.a()` | `pemn` | 原文件/直接返回 |
| `o2` | `com.jd.stat.common.t.i()` | `qipa` | DeviceEnvironmentInfo.sensorCount |
| `o6` | `BaseInfo.getHardwareSerialNo()` | `serial` | BaseInfo.getHardwareSerialNo |
| `o8` | `com.jd.stat.common.c0.h()` | `wef` | UniqueInfoDetectUtil.h(uname) |
| `o9` | `com.jd.stat.common.kit.devproperties.b.c()` | `fhiw` | BootloaderPropertyDetector.c |
| `p1` | `com.jd.stat.common.feature.alter.f.b()` | `sus_unix_socket` | ContainerDetector.b(LocalSocket) |
| `p2` | `com.jd.stat.security.g.i()` | `qnsd`, `qnsd` | JdStatGlobalContext.i |
| `p8` | `com.jd.stat.common.c0.d()` | `fmd` | UniqueInfoDetectUtil.d(fonts) |
| `p9` | `com.jd.stat.common.j.f()` | `ggif` | JsonBuilder(构建) |
| `q8` | `com.jd.stat.common.c0.e()` | `frmd` | UniqueInfoDetectUtil.e(framework) |
| `qa` | `com.jd.stat.common.p.c()` | `pex` | ProcessCollector.c |
| `r2` | `BaseInfo.getDeviceName()` | `deviceName` | BaseInfo.getDeviceName |
| `r5` | `com.jd.stat.common.t.o()` | `maxCpuFrequency` | DeviceEnvironmentInfo.procMounts |
| `r6` | `Integer.valueOf(com.jd.stat.common.t.r())` | `physicalCpu` | 原文件/直接返回 |
| `r8` | `com.jd.stat.common.c0.i()` | `vlmd` | UniqueInfoDetectUtil.i(vendor lib) |
| `r9` | `com.jd.stat.common.j.e()` | `ghjg` | JsonBuilder.e |
| `ra` | `com.jd.stat.common.h.c()` | `debug` | DebugDetect.c(组合位串) |
| `s5` | `com.jd.stat.common.t.p()` | `minCpuFrequency` | DeviceEnvironmentInfo.procCpuinfo |
| `t5` | `com.jd.stat.common.t.q()` | `cpuType` | DeviceEnvironmentInfo.screenInteractive |
| `t6` | `Boolean.valueOf(com.jd.stat.common.t.L())` | `isRoot` | 原文件/直接返回 |
| `t8` | `com.jd.stat.common.c0.g()` | `slf` | UniqueInfoDetectUtil.g(MAC) |
| `u9` | `com.jd.stat.common.s.a()` | `slan` | SystemSettingsProbe.a(locale) |
| `ua` | `com.jd.stat.common.process.c.a()` | `socket` | RunningAppCollector.a |
| `v0` | `Boolean.valueOf(com.jd.stat.common.t.c())` | `isPipeExist` | 原文件/直接返回 |
| `v1` | `com.jd.stat.network.d.a()` | `req_info` | RequestStatistics.a |
| `v2` | `com.jd.stat.common.feature.alter.f.a()` | `qlqb` | ContainerDetector.a(cgroup) |
| `v8` | `com.jd.stat.common.k.b()` | `fuio` | FileCheckUtil.b(文件时间) |
| `v9` | `com.jd.stat.common.c0.c()` | `glnk` | UniqueInfoDetectUtil.c(DRM JSON) |
| `w` | `Boolean.valueOf(com.jd.stat.common.t.J())` | `hasSDcard` | 原文件/直接返回 |
| `w2` | `com.jd.stat.common.t.z()` | `qote` | DeviceEnvironmentInfo.deviceStateJson |
| `w9` | `com.jd.stat.common.d.j()` | `gmol` | AppInfoUtils.j |
| `x` | `com.jd.stat.common.w.m()` | `bazs` | ScreenShotListenManager.m |
| `x2` | `com.jd.stat.common.t.e()` | `qmrc` | DeviceEnvironmentInfo.availableStorage |
| `x7` | `com.jd.stat.common.c0.b()` | `drmuuid` | UniqueInfoDetectUtil.b(Widevine) |
| `y1` | `com.jd.stat.common.c.c()` | `mcmt` | CheatAppDetector.c |
| `y5` | `com.jd.stat.common.t.O()` | `sensors` | DeviceEnvironmentInfo.sensorDetails |
| `y8` | `BaseInfo.getDeviceManufacture()` | `sb` | BaseInfo.getDeviceManufacture |
| `y9` | `com.jd.stat.security.jma.feature.hookdetect.d.e()` | `feft` | RootCheckUtils.e(magisk) |
| `z1` | `com.jd.stat.security.g.t()` | — | JdStatGlobalContext.t |
| `z5` | `com.jd.stat.common.t.l()` | `buildInfo` | DeviceEnvironmentInfo.deviceDescription |
| `z7` | `com.jd.stat.common.process.a.a()` | `vapp`, `vapp` | ProcessScanCallback.a |
| `z8` | `com.jd.stat.common.k.a()` | `cbmi` | FileCheckUtil.a(socket 检测) |
| `z9` | `com.jd.stat.security.jma.feature.hookdetect.b.h()` | `fbcq` | HookCheckUtils.h |
| `zb` | `com.jd.stat.common.e0.a()` | — | IfaaKeyReader |

> 已映射 **85/97** 个 lambda 到 readable 语义实现。
