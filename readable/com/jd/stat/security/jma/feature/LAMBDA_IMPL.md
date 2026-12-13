# feature 包 lambda 提供者实现细节（97 类）

> 每个 JADX 合成 lambda 类的实际调用目标；配合 `feature.g`/`feature.f` 的字段注册表使用。

| 类 | 行数 | 调用目标 | 关联字段（组 G/F） |
|---|---|---|---|
| `a` | 25 | `?` | — |
| `a0` | 10 | `com.jd.stat.common.p.b()` | `awel` |
| `a1` | 10 | `com.jd.stat.common.g.b()` | `kuuc` |
| `a7` | 10 | `com.jd.stat.security.jma.feature.hookdetect.b.n()` | `fileAbnormal`, `fileAbnormal` |
| `a8` | 10 | `com.jd.stat.common.y.a()` | `abi` |
| `aa` | 10 | `com.jd.stat.common.d.l()` | `fxym`, `fxym` |
| `b5` | 10 | `com.jd.stat.common.t.N()` | — |
| `b6` | 10 | `com.jd.stat.common.t.y()` | `ipAddress`, `ipAddress` |
| `ba` | 12 | `NativeInfo.getProcSelfexe()` | `ffgv` |
| `bb` | 10 | `com.jd.stat.common.p.d()` | `ppac` |
| `c` | 7 | `?` | — |
| `c7` | 10 | `com.jd.stat.security.jma.feature.hookdetect.b.m()` | `hxxa` |
| `c9` | 10 | `com.jd.stat.common.j.c()` | `dbum` |
| `d` | 7 | `?` | — |
| `d1` | 10 | `com.jd.stat.common.w.w()` | `jqoo` |
| `d2` | 10 | `com.jd.stat.common.w.o()` | `lmpq` |
| `d3` | 12 | `BaseInfo.getOSName()` | `display` |
| `e1` | 10 | `com.jd.stat.common.w.i()` | `jrpp` |
| `e2` | 10 | `com.jd.stat.common.d.k()` | `qbht`, `qbht` |
| `f3` | 10 | `com.jd.stat.common.t.G()` | `xtbb` |
| `f6` | 10 | `com.jd.stat.common.t.x()` | `rmdv` |
| `f7` | 10 | `com.jd.stat.common.t.B()` | `proxyInfo` |
| `fa` | 10 | `com.jd.stat.common.s.b()` | `ulan` |
| `g2` | 10 | `com.jd.stat.common.t.s()` | `qdlv` |
| `g9` | 10 | `com.jd.stat.common.t.E()` | `dwph` |
| `ga` | 10 | `com.jd.stat.common.t.A()` | `kttb` |
| `h2` | 10 | `com.jd.stat.common.feature.alter.a.a()` | `qciu` |
| `h8` | 10 | `com.jd.stat.common.i.d()` | `fcgn` |
| `h9` | 10 | `com.jd.stat.common.t.v()` | `dxqi`, `dxqi` |
| `i0` | 10 | `Boolean.valueOf(com.jd.stat.common.t.d())` | `isQEmuDriverExist` |
| `i1` | 12 | `DeviceFingerprint.d()` | `hdfg` |
| `ib` | 10 | `com.jd.stat.common.c0.a()` | `jjk` |
| `j1` | 12 | `NativeInfo.getUnidbgDetect()` | `ovwy` |
| `j2` | 10 | `com.jd.stat.common.t.C()` | `rm` |
| `k` | 12 | `?` | — |
| `k1` | 10 | `com.jd.stat.common.t.g()` | `pbhi` |
| `k5` | 10 | `com.jd.stat.common.t.D()` | `sdCid` |
| `k6` | 16 | `this.f25068a.getPackageName()` | — |
| `k8` | 10 | `com.jd.stat.security.g.o()` | `oaid`, `oaid` |
| `kb` | 10 | `com.jd.stat.common.j.b()` | `jms` |
| `l1` | 10 | `com.jd.stat.common.t.h()` | `pcil` |
| `l8` | 10 | `com.jd.stat.common.a0.b()` | `lach`, `opt` |
| `lb` | 10 | `com.jd.stat.common.w.n()` | `bwzi` |
| `m0` | 10 | `com.jd.stat.common.d.p()` | `ejml` |
| `m6` | 10 | `com.jd.stat.common.utils.o.a()` | `currentTime`, `currentTime` |
| `m8` | 10 | `com.jd.stat.common.a0.a()` | `fet` |
| `m9` | 10 | `com.jd.stat.common.d.r()` | `eknm` |
| `mb` | 10 | `com.jd.stat.common.p.a()` | `tnt`, `tnt` |
| `n1` | 10 | `com.jd.stat.common.c.d()` | `ssp` |
| `n4` | 10 | `com.jd.stat.common.d.e()` | `gmsl` |
| `n5` | 12 | `BaseInfo.getWifiMacAddress()` | `wifiMac` |
| `n9` | 10 | `com.jd.stat.common.t.K()` | `empo` |
| `na` | 10 | `com.jd.stat.common.t.n()` | `cpuFrequency` |
| `o1` | 10 | `n.a()` | `pemn` |
| `o2` | 10 | `com.jd.stat.common.t.i()` | `qipa` |
| `o6` | 12 | `BaseInfo.getHardwareSerialNo()` | `serial` |
| `o8` | 10 | `com.jd.stat.common.c0.h()` | `wef` |
| `o9` | 10 | `com.jd.stat.common.kit.devproperties.b.c()` | `fhiw` |
| `p1` | 10 | `com.jd.stat.common.feature.alter.f.b()` | `sus_unix_socket` |
| `p2` | 10 | `com.jd.stat.security.g.i()` | `qnsd`, `qnsd` |
| `p8` | 10 | `com.jd.stat.common.c0.d()` | `fmd` |
| `p9` | 10 | `com.jd.stat.common.j.f()` | `ggif` |
| `q8` | 10 | `com.jd.stat.common.c0.e()` | `frmd` |
| `qa` | 10 | `com.jd.stat.common.p.c()` | `pex` |
| `r2` | 12 | `BaseInfo.getDeviceName()` | `deviceName` |
| `r5` | 10 | `com.jd.stat.common.t.o()` | `maxCpuFrequency` |
| `r6` | 10 | `Integer.valueOf(com.jd.stat.common.t.r())` | `physicalCpu` |
| `r8` | 10 | `com.jd.stat.common.c0.i()` | `vlmd` |
| `r9` | 10 | `com.jd.stat.common.j.e()` | `ghjg` |
| `ra` | 10 | `com.jd.stat.common.h.c()` | `debug` |
| `s5` | 10 | `com.jd.stat.common.t.p()` | `minCpuFrequency` |
| `t5` | 10 | `com.jd.stat.common.t.q()` | `cpuType` |
| `t6` | 10 | `Boolean.valueOf(com.jd.stat.common.t.L())` | `isRoot` |
| `t8` | 10 | `com.jd.stat.common.c0.g()` | `slf` |
| `u9` | 10 | `com.jd.stat.common.s.a()` | `slan` |
| `ua` | 10 | `com.jd.stat.common.process.c.a()` | `socket` |
| `v0` | 10 | `Boolean.valueOf(com.jd.stat.common.t.c())` | `isPipeExist` |
| `v1` | 10 | `com.jd.stat.network.d.a()` | `req_info` |
| `v2` | 10 | `com.jd.stat.common.feature.alter.f.a()` | `qlqb` |
| `v8` | 10 | `com.jd.stat.common.k.b()` | `fuio` |
| `v9` | 10 | `com.jd.stat.common.c0.c()` | `glnk` |
| `w` | 10 | `Boolean.valueOf(com.jd.stat.common.t.J())` | `hasSDcard` |
| `w2` | 10 | `com.jd.stat.common.t.z()` | `qote` |
| `w9` | 10 | `com.jd.stat.common.d.j()` | `gmol` |
| `x` | 10 | `com.jd.stat.common.w.m()` | `bazs` |
| `x2` | 10 | `com.jd.stat.common.t.e()` | `qmrc` |
| `x7` | 10 | `com.jd.stat.common.c0.b()` | `drmuuid` |
| `y1` | 10 | `com.jd.stat.common.c.c()` | `mcmt` |
| `y5` | 10 | `com.jd.stat.common.t.O()` | `sensors` |
| `y8` | 12 | `BaseInfo.getDeviceManufacture()` | `sb` |
| `y9` | 10 | `com.jd.stat.security.jma.feature.hookdetect.d.e()` | `feft` |
| `z1` | 10 | `com.jd.stat.security.g.t()` | — |
| `z5` | 10 | `com.jd.stat.common.t.l()` | `buildInfo` |
| `z7` | 10 | `com.jd.stat.common.process.a.a()` | `vapp`, `vapp` |
| `z8` | 10 | `com.jd.stat.common.k.a()` | `cbmi` |
| `z9` | 10 | `com.jd.stat.security.jma.feature.hookdetect.b.h()` | `fbcq` |
| `zb` | 10 | `com.jd.stat.common.e0.a()` | — |
