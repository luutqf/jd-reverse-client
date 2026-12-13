# JD Stat 特征字段语义表（244 字段）

> 字段名（服务端下发）→ 类别（按 lambda 调用目标归类）→ lambda 类 → readable 语义实现。
> 数据源：feature.e 注册表 + LAMBDA_CLASSES.md + LAMBDA_SEMANTIC_MAP.md。

| # | 字段 | 类别 | lambda 类 | readable 语义实现 |
|---|---|---|---|---|
| 1 | `screen` | JDG 自定义/原文件 | `lg` | 原文件/直接返回 |
| 2 | `frontCameraAvailable` | JDG 自定义/原文件 | `ch` | 原文件/直接返回 |
| 3 | `rearCameraAvailable` | JDG 自定义/原文件 | `hh` | 原文件/直接返回 |
| 4 | `enqp` | JDG 自定义/原文件 | `qh` | 原文件/直接返回 |
| 5 | `hasSDcard` | JDG 自定义/原文件 | `w` | 原文件/直接返回 |
| 6 | `isQEmuDriverExist` | JDG 自定义/原文件 | `i0` | 原文件/直接返回 |
| 7 | `isPipeExist` | JDG 自定义/原文件 | `v0` | 原文件/直接返回 |
| 8 | `tags` | JDG 自定义/原文件 | `xe` | 原文件/直接返回 |
| 9 | `board` | JDG 自定义/原文件 | `pg` | 原文件/直接返回 |
| 10 | `bootloader` | JDG 自定义/原文件 | `ye` | 原文件/直接返回 |
| 11 | `display` | 系统属性 | `d3` | BaseInfo.getOSName |
| 12 | `fingerprint` | JDG 自定义/原文件 | `sf` | 原文件/直接返回 |
| 13 | `hardware` | JDG 自定义/原文件 | `xf` | 原文件/直接返回 |
| 14 | `sdkLevel` | JDG 自定义/原文件 | `fg` | 原文件/直接返回 |
| 15 | `sdCid` | 设备环境（common.t） | `k5` | DeviceEnvironmentInfo.emmcCidFromHost |
| 16 | `memSize` | JDG 自定义/原文件 | `mg` | 原文件/直接返回 |
| 17 | `wifiMac` | 系统属性 | `n5` | BaseInfo.getWifiMacAddress |
| 18 | `btMac` | JDG 自定义/原文件 | `ng` | 原文件/直接返回 |
| 19 | `imei` | JDG 自定义/原文件 | `og` | 原文件/直接返回 |
| 20 | `imsi` | JDG 自定义/原文件 | `qg` | 原文件/直接返回 |
| 21 | `maxCpuFrequency` | 设备环境（common.t） | `r5` | DeviceEnvironmentInfo.procMounts |
| 22 | `minCpuFrequency` | 设备环境（common.t） | `s5` | DeviceEnvironmentInfo.procCpuinfo |
| 23 | `cpuType` | 设备环境（common.t） | `t5` | DeviceEnvironmentInfo.screenInteractive |
| 24 | `carrierName` | JDG 自定义/原文件 | `rg` | 原文件/直接返回 |
| 25 | `phoneNumber` | JDG 自定义/原文件 | `sg` | 原文件/直接返回 |
| 26 | `sensors` | 设备环境（common.t） | `y5` | DeviceEnvironmentInfo.sensorDetails |
| 27 | `buildInfo` | 设备环境（common.t） | `z5` | DeviceEnvironmentInfo.deviceDescription |
| 28 | `macId` | JDG 自定义/原文件 | `ug` | 原文件/直接返回 |
| 29 | `ipAddress` | 设备环境（common.t） | `b6` | DeviceEnvironmentInfo.ipAddresses |
| 30 | `model` | JDG 自定义/原文件 | `vg` | 原文件/直接返回 |
| 31 | `mobileCountryCode` | JDG 自定义/原文件 | `wg` | 原文件/直接返回 |
| 32 | `mobileNetworkCode` | JDG 自定义/原文件 | `xg` | 原文件/直接返回 |
| 33 | `rearCameraFlashAvailable` | JDG 自定义/原文件 | `yg` | 原文件/直接返回 |
| 34 | `isoCountryCode` | JDG 自定义/原文件 | `zg` | 原文件/直接返回 |
| 35 | `canSendMail` | JDG 自定义/原文件 | `bh` | 原文件/直接返回 |
| 36 | `appBundleIdentifier` | JDG 自定义/原文件 | `dh` | 原文件/直接返回 |
| 37 | `platform` | JDG 自定义/原文件 | `dh` | 原文件/直接返回 |
| 38 | `deviceName` | 系统属性 | `r2` | BaseInfo.getDeviceName |
| 39 | `currentTime` | JDG 自定义/原文件 | `m6` | JdStatUtils.o.a(命令执行) |
| 40 | `multiTouch` | JDG 自定义/原文件 | `eh` | 原文件/直接返回 |
| 41 | `serial` | 系统属性 | `o6` | BaseInfo.getHardwareSerialNo |
| 42 | `simSerialNumber` | JDG 自定义/原文件 | `fh` | 原文件/直接返回 |
| 43 | `physicalCpu` | JDG 自定义/原文件 | `r6` | 原文件/直接返回 |
| 44 | `isRoot` | JDG 自定义/原文件 | `t6` | 原文件/直接返回 |
| 45 | `rootConfirm` | JDG 自定义/原文件 | `gh` | 原文件/直接返回 |
| 46 | `rootSuspicious` | JDG 自定义/原文件 | `ih` | 原文件/直接返回 |
| 47 | `technology` | JDG 自定义/原文件 | `jh` | 原文件/直接返回 |
| 48 | `javaModifierAbnormal` | JDG 自定义/原文件 | `mh` | 原文件/直接返回 |
| 49 | `virtualMemoryAbnormal` | JDG 自定义/原文件 | `mh` | 原文件/直接返回 |
| 50 | `hookmoduleDetect` | JDG 自定义/原文件 | `nh` | 原文件/直接返回 |
| 51 | `fileAbnormal` | Hook 检测 | `a7` | HookCheckUtils.n |
| 52 | `hxxa` | Hook 检测 | `c7` | HookCheckUtils.m |
| 53 | `wifiRouterMac` | JDG 自定义/原文件 | `oh` | 原文件/直接返回 |
| 54 | `proxyInfo` | 设备环境（common.t） | `f7` | DeviceEnvironmentInfo.isKeyguardSecure |
| 55 | `md5Infos` | JDG 自定义/原文件 | `ph` | 原文件/直接返回 |
| 56 | `ua` | JDG 自定义/原文件 | `rh` | 原文件/直接返回 |
| 57 | `Lock_awake_receiver` | JDG 自定义/原文件 | `sh` | 原文件/直接返回 |
| 58 | `nfcst` | JDG 自定义/原文件 | `th` | 原文件/直接返回 |
| 59 | `figst` | JDG 自定义/原文件 | `uh` | 原文件/直接返回 |
| 60 | `efig` | JDG 自定义/原文件 | `vh` | 原文件/直接返回 |
| 61 | `pct` | JDG 自定义/原文件 | `xh` | 原文件/直接返回 |
| 62 | `muct` | JDG 自定义/原文件 | `yh` | 原文件/直接返回 |
| 63 | `coct` | JDG 自定义/原文件 | `zh` | 原文件/直接返回 |
| 64 | `sici` | JDG 自定义/原文件 | `ai` | 原文件/直接返回 |
| 65 | `siopn` | JDG 自定义/原文件 | `bi` | 原文件/直接返回 |
| 66 | `simulator` | JDG 自定义/原文件 | `ci` | 原文件/直接返回 |
| 67 | `mnq` | JDG 自定义/原文件 | `ei` | 原文件/直接返回 |
| 68 | `eorq` | JDG 自定义/原文件 | `fi` | 原文件/直接返回 |
| 69 | `DNS` | JDG 自定义/原文件 | `gi` | 原文件/直接返回 |
| 70 | `rPList` | JDG 自定义/原文件 | `ii` | 原文件/直接返回 |
| 71 | `wf` | JDG 自定义/原文件 | `ji` | 原文件/直接返回 |
| 72 | `jz` | JDG 自定义/原文件 | `ki` | 原文件/直接返回 |
| 73 | `vapp` | JDG 自定义/原文件 | `z7` | ProcessScanCallback.a |
| 74 | `abi` | ABI | `a8` | AbiInfoProvider.a |
| 75 | `bhost` | JDG 自定义/原文件 | `li` | 原文件/直接返回 |
| 76 | `buser` | JDG 自定义/原文件 | `mi` | 原文件/直接返回 |
| 77 | `bid` | JDG 自定义/原文件 | `oi` | 原文件/直接返回 |
| 78 | `fcgj` | JDG 自定义/原文件 | `pi` | 原文件/直接返回 |
| 79 | `fcgn` | 设备指纹 | `h8` | DeviceFingerprint |
| 80 | `oaid` | 全局上下文 | `k8` | JdStatGlobalContext.o |
| 81 | `scheme` | JDG 自定义/原文件 | `ri` | 原文件/直接返回 |
| 82 | `xybns` | JDG 自定义/原文件 | `qe` | 原文件/直接返回 |
| 83 | `lach` | ABI | `l8` | AbiInfoProvider.b(64bit) |
| 84 | `opt` | ABI | `l8` | AbiInfoProvider.b(64bit) |
| 85 | `fet` | ABI | `m8` | AbiInfoProvider.a(32bit) |
| 86 | `uid` | JDG 自定义/原文件 | `te` | 原文件/直接返回 |
| 87 | `ctx` | JDG 自定义/原文件 | `ve` | 原文件/直接返回 |
| 88 | `ispt` | JDG 自定义/原文件 | `we` | 原文件/直接返回 |
| 89 | `sb` | 系统属性 | `y8` | BaseInfo.getDeviceManufacture |
| 90 | `sdkversion` | JDG 自定义/原文件 | `if` | 原文件/直接返回 |
| 91 | `slan` | 系统设置 | `u9` | SystemSettingsProbe.a(locale) |
| 92 | `ulan` | 系统设置 | `fa` | SystemSettingsProbe.b(adb/NFC) |
| 93 | `pex` | 进程采集（common.p） | `qa` | ProcessCollector.c |
| 94 | `ppac` | 进程采集（common.p） | `bb` | ProcessCollector.d |
| 95 | `tnt` | 进程采集（common.p） | `mb` | ProcessCollector.a |
| 96 | `networkInfo` | JDG 自定义/原文件 | `tf` | 原文件/直接返回 |
| 97 | `apmi` | JDG 自定义/原文件 | `eg` | 原文件/直接返回 |
| 98 | `ssp` | 黑产检测（common.c） | `n1` | CheatAppDetector.d |
| 99 | `mcmt` | 黑产检测（common.c） | `y1` | CheatAppDetector.c |
| 100 | `rm` | 设备环境（common.t） | `j2` | DeviceEnvironmentInfo.romVersion |
| 101 | `xtqm` | JDG 自定义/原文件 | `ah` | 原文件/直接返回 |
| 102 | `xtbb` | 设备环境（common.t） | `f3` | DeviceEnvironmentInfo.systemFeatureClasses |
| 103 | `sgt` | JDG 自定义/原文件 | `lh` | 原文件/直接返回 |
| 104 | `adbe` | JDG 自定义/原文件 | `wh` | 原文件/直接返回 |
| 105 | `gmsl` | 应用信息（common.d） | `n4` | AppInfoUtils.simProperties |
| 106 | `bbd` | JDG 自定义/原文件 | `hi` | 原文件/直接返回 |
| 107 | `ovsi` | JDG 自定义/原文件 | `si` | 原文件/直接返回 |
| 108 | `rmdv` | 设备环境（common.t） | `f6` | DeviceEnvironmentInfo.romVersionExtra |
| 109 | `atf` | JDG 自定义/原文件 | `ze` | 原文件/直接返回 |
| 110 | `ptt` | JDG 自定义/原文件 | `af` | 原文件/直接返回 |
| 111 | `hdid` | JDG 自定义/原文件 | `bf` | 原文件/直接返回 |
| 112 | `drmuuid` | 唯一标识（common.c0） | `x7` | UniqueInfoDetectUtil.b(Widevine) |
| 113 | `gikh` | JDG 自定义/原文件 | `cf` | 原文件/直接返回 |
| 114 | `wef` | 唯一标识（common.c0） | `o8` | UniqueInfoDetectUtil.h(uname) |
| 115 | `hrd` | JDG 自定义/原文件 | `ef` | 原文件/直接返回 |
| 116 | `rgf` | JDG 自定义/原文件 | `ff` | 原文件/直接返回 |
| 117 | `jerd` | JDG 自定义/原文件 | `gf` | 原文件/直接返回 |
| 118 | `fmd` | 唯一标识（common.c0） | `p8` | UniqueInfoDetectUtil.d(fonts) |
| 119 | `frmd` | 唯一标识（common.c0） | `q8` | UniqueInfoDetectUtil.e(framework) |
| 120 | `vlmd` | 唯一标识（common.c0） | `r8` | UniqueInfoDetectUtil.i(vendor lib) |
| 121 | `slf` | 唯一标识（common.c0） | `t8` | UniqueInfoDetectUtil.g(MAC) |
| 122 | `bzzi` | JDG 自定义/原文件 | `hf` | 原文件/直接返回 |
| 123 | `fuio` | 文件检测（common.k） | `v8` | FileCheckUtil.b(文件时间) |
| 124 | `bidk` | JDG 自定义/原文件 | `jf` | 原文件/直接返回 |
| 125 | `cuik` | JDG 自定义/原文件 | `kf` | 原文件/直接返回 |
| 126 | `cbmi` | 文件检测（common.k） | `z8` | FileCheckUtil.a(socket 检测) |
| 127 | `cwwi` | JDG 自定义/原文件 | `lf` | 原文件/直接返回 |
| 128 | `dsld` | JDG 自定义/原文件 | `mf` | 原文件/直接返回 |
| 129 | `dbum` | 配置构建（common.j） | `c9` | JsonBuilder.c |
| 130 | `dcvn` | JDG 自定义/原文件 | `nf` | 原文件/直接返回 |
| 131 | `ddwo` | JDG 自定义/原文件 | `of` | 原文件/直接返回 |
| 132 | `dwph` | 设备环境（common.t） | `g9` | DeviceEnvironmentInfo.emmcCidFromBlock |
| 133 | `dxqi` | 设备环境（common.t） | `h9` | DeviceEnvironmentInfo.inputDevices |
| 134 | `dyrj` | JDG 自定义/原文件 | `pf` | 原文件/直接返回 |
| 135 | `dzsk` | JDG 自定义/原文件 | `qf` | 原文件/直接返回 |
| 136 | `datl` | JDG 自定义/原文件 | `rf` | 原文件/直接返回 |
| 137 | `eknm` | 应用信息（common.d） | `m9` | AppInfoUtils.r |
| 138 | `empo` | 设备环境（common.t） | `n9` | DeviceEnvironmentInfo.mountCheck |
| 139 | `fhiw` | Bootloader | `o9` | BootloaderPropertyDetector.c |
| 140 | `ggif` | 配置构建（common.j） | `p9` | JsonBuilder(构建) |
| 141 | `ghjg` | 配置构建（common.j） | `r9` | JsonBuilder.e |
| 142 | `gjli` | JDG 自定义/原文件 | `uf` | 原文件/直接返回 |
| 143 | `gkmj` | JDG 自定义/原文件 | `vf` | 原文件/直接返回 |
| 144 | `glnk` | 唯一标识（common.c0） | `v9` | UniqueInfoDetectUtil.c(DRM JSON) |
| 145 | `gmol` | 应用信息（common.d） | `w9` | AppInfoUtils.j |
| 146 | `fghw` | JDG 自定义/原文件 | `wf` | 原文件/直接返回 |
| 147 | `feft` | Root 检测 | `y9` | RootCheckUtils.e(magisk) |
| 148 | `fbcq` | Hook 检测 | `z9` | HookCheckUtils.h |
| 149 | `fzao` | JDG 自定义/原文件 | `zf` | 原文件/直接返回 |
| 150 | `fyzn` | JDG 自定义/原文件 | `ag` | 原文件/直接返回 |
| 151 | `fxym` | 应用信息（common.d） | `aa` | AppInfoUtils.l |
| 152 | `ffgv` | 系统属性 | `ba` | NativeInfo.getProcSelfexe |
| 153 | `hqqt` | JDG 自定义/原文件 | `bg` | 原文件/直接返回 |
| 154 | `kssa` | JDG 自定义/原文件 | `cg` | 原文件/直接返回 |
| 155 | `kttb` | 设备环境（common.t） | `ga` | DeviceEnvironmentInfo.wifiEnabled |
| 156 | `lqjs` | JDG 自定义/原文件 | `dg` | 原文件/直接返回 |
| 157 | `jsqq` | JDG 自定义/原文件 | `gg` | 原文件/直接返回 |
| 158 | `lddd` | JDG 自定义/原文件 | `hg` | 原文件/直接返回 |
| 159 | `mdef` | JDG 自定义/原文件 | `ig` | 原文件/直接返回 |
| 160 | `nhyy` | JDG 自定义/原文件 | `jg` | 原文件/直接返回 |
| 161 | `qbht` | 应用信息（common.d） | `e2` | AppInfoUtils.k |
| 162 | `qnsd` | 全局上下文 | `p2` | JdStatGlobalContext.i |
| 163 | `cpuFrequency` | 设备环境（common.t） | `na` | DeviceEnvironmentInfo.procMeminfo |
| 164 | `headphoneAttached` | JDG 自定义/原文件 | `ed` | 原文件/直接返回 |
| 165 | `debug` | JDG 自定义/原文件 | `ra` | DebugDetect.c(组合位串) |
| 166 | `ssid` | JDG 自定义/原文件 | `vd` | 原文件/直接返回 |
| 167 | `multi_open` | JDG 自定义/原文件 | `le` | 原文件/直接返回 |
| 168 | `mnbml` | JDG 自定义/原文件 | `me` | 原文件/直接返回 |
| 169 | `mnbmz` | JDG 自定义/原文件 | `ne` | 原文件/直接返回 |
| 170 | `dasu` | JDG 自定义/原文件 | `ob` | 原文件/直接返回 |
| 171 | `dbtv` | JDG 自定义/原文件 | `pb` | 原文件/直接返回 |
| 172 | `dcuw` | JDG 自定义/原文件 | `qb` | 原文件/直接返回 |
| 173 | `trpid` | JDG 自定义/原文件 | `rb` | 原文件/直接返回 |
| 174 | `socket` | JDG 自定义/原文件 | `ua` | RunningAppCollector.a |
| 175 | `kc` | JDG 自定义/原文件 | `wb` | 原文件/直接返回 |
| 176 | `jw` | JDG 自定义/原文件 | `xb` | 原文件/直接返回 |
| 177 | `pif` | JDG 自定义/原文件 | `dc` | 原文件/直接返回 |
| 178 | `aea` | JDG 自定义/原文件 | `ec` | 原文件/直接返回 |
| 179 | `esa` | JDG 自定义/原文件 | `fc` | 原文件/直接返回 |
| 180 | `aead` | JDG 自定义/原文件 | `hc` | 原文件/直接返回 |
| 181 | `ctp` | JDG 自定义/原文件 | `kc` | 原文件/直接返回 |
| 182 | `nsl` | JDG 自定义/原文件 | `lc` | 原文件/直接返回 |
| 183 | `trit` | JDG 自定义/原文件 | `mc` | 原文件/直接返回 |
| 184 | `hkd` | JDG 自定义/原文件 | `nc` | 原文件/直接返回 |
| 185 | `jjk` | 唯一标识（common.c0） | `ib` | UniqueInfoDetectUtil.a(boot_id) |
| 186 | `nver` | JDG 自定义/原文件 | `oc` | 原文件/直接返回 |
| 187 | `weg` | JDG 自定义/原文件 | `qc` | 原文件/直接返回 |
| 188 | `jkdf` | JDG 自定义/原文件 | `rc` | 原文件/直接返回 |
| 189 | `jms` | 配置构建（common.j） | `kb` | JsonBuilder.b |
| 190 | `bwzi` | 设备状态（common.w） | `lb` | ScreenShotListenManager.n |
| 191 | `bazs` | 设备状态（common.w） | `x` | ScreenShotListenManager.m |
| 192 | `bomx` | JDG 自定义/原文件 | `sc` | 原文件/直接返回 |
| 193 | `bwwq` | JDG 自定义/原文件 | `tc` | 原文件/直接返回 |
| 194 | `awel` | 进程采集（common.p） | `a0` | ProcessCollector.b |
| 195 | `ahui` | JDG 自定义/原文件 | `vc` | 原文件/直接返回 |
| 196 | `bkki` | JDG 自定义/原文件 | `wc` | 原文件/直接返回 |
| 197 | `zz` | JDG 自定义/原文件 | `xc` | 原文件/直接返回 |
| 198 | `cssd` | JDG 自定义/原文件 | `zc` | 原文件/直接返回 |
| 199 | `aiow` | JDG 自定义/原文件 | `ad` | 原文件/直接返回 |
| 200 | `dtme` | JDG 自定义/原文件 | `bd` | 原文件/直接返回 |
| 201 | `dunf` | JDG 自定义/原文件 | `cd` | 原文件/直接返回 |
| 202 | `dvog` | JDG 自定义/原文件 | `dd` | 原文件/直接返回 |
| 203 | `ejml` | 应用信息（common.d） | `m0` | AppInfoUtils.p |
| 204 | `edgf` | JDG 自定义/原文件 | `gd` | 原文件/直接返回 |
| 205 | `fghv` | JDG 自定义/原文件 | `hd` | 原文件/直接返回 |
| 206 | `fwxl` | JDG 自定义/原文件 | `id` | 原文件/直接返回 |
| 207 | `fvwk` | JDG 自定义/原文件 | `jd` | 原文件/直接返回 |
| 208 | `fuvj` | JDG 自定义/原文件 | `kd` | 原文件/直接返回 |
| 209 | `cdko` | JDG 自定义/原文件 | `ld` | 原文件/直接返回 |
| 210 | `cdqr` | JDG 自定义/原文件 | `md` | 原文件/直接返回 |
| 211 | `cdds` | JDG 自定义/原文件 | `nd` | 原文件/直接返回 |
| 212 | `hrru` | JDG 自定义/原文件 | `od` | 原文件/直接返回 |
| 213 | `ixia` | JDG 自定义/原文件 | `pd` | 原文件/直接返回 |
| 214 | `juss` | JDG 自定义/原文件 | `rd` | 原文件/直接返回 |
| 215 | `kuuc` | 重打包检测 | `a1` | RepackageDetector.b |
| 216 | `kvvd` | JDG 自定义/原文件 | `sd` | 原文件/直接返回 |
| 217 | `jqoo` | 设备状态（common.w） | `d1` | ScreenShotListenManager.w |
| 218 | `jrpp` | 设备状态（common.w） | `e1` | ScreenShotListenManager.i |
| 219 | `lpir` | JDG 自定义/原文件 | `td` | 原文件/直接返回 |
| 220 | `mcde` | JDG 自定义/原文件 | `ud` | 原文件/直接返回 |
| 221 | `hdfg` | JDG 自定义/原文件 | `i1` | 原文件/直接返回 |
| 222 | `ovwy` | 系统属性 | `j1` | NativeInfo.getUnidbgDetect |
| 223 | `pbhi` | 设备环境（common.t） | `k1` | DeviceEnvironmentInfo.processList |
| 224 | `pcil` | 设备环境（common.t） | `l1` | DeviceEnvironmentInfo.inputMethods |
| 225 | `pdlm` | JDG 自定义/原文件 | `xd` | 原文件/直接返回 |
| 226 | `pemn` | JDG 自定义/原文件 | `o1` | 原文件/直接返回 |
| 227 | `sus_unix_socket` | 容器检测 | `p1` | ContainerDetector.b(LocalSocket) |
| 228 | `input_method_list` | JDG 自定义/原文件 | `yd` | 原文件/直接返回 |
| 229 | `usb_conn_device` | JDG 自定义/原文件 | `zd` | 原文件/直接返回 |
| 230 | `bt_conn_device` | JDG 自定义/原文件 | `ae` | 原文件/直接返回 |
| 231 | `mopath_other` | JDG 自定义/原文件 | `fe` | 原文件/直接返回 |
| 232 | `req_info` | 网络统计 | `v1` | RequestStatistics.a |
| 233 | `qzfp` | JDG 自定义/原文件 | `ge` | 原文件/直接返回 |
| 234 | `qyeo` | JDG 自定义/原文件 | `he` | 原文件/直接返回 |
| 235 | `qagq` | JDG 自定义/原文件 | `ie` | 原文件/直接返回 |
| 236 | `llop` | JDG 自定义/原文件 | `ke` | 原文件/直接返回 |
| 237 | `lmpq` | 设备状态（common.w） | `d2` | ScreenShotListenManager.o |
| 238 | `nbss` | JDG 自定义/原文件 | `yb` | 原文件/直接返回 |
| 239 | `qdlv` | 设备环境（common.t） | `g2` | DeviceEnvironmentInfo.secondaryDisplays |
| 240 | `qciu` | CDN 统计 | `h2` | CdnStats.a(统计) |
| 241 | `qemw` | JDG 自定义/原文件 | `jc` | 原文件/直接返回 |
| 242 | `qfnx` | JDG 自定义/原文件 | `uc` | 原文件/直接返回 |
| 243 | `qgly` | JDG 自定义/原文件 | `fd` | 原文件/直接返回 |
| 244 | `qhoz` | JDG 自定义/原文件 | `qd` | 原文件/直接返回 |
| 245 | `iorv` | JDG 自定义/原文件 | `be` | 原文件/直接返回 |
| 246 | `qipa` | 设备环境（common.t） | `o2` | DeviceEnvironmentInfo.sensorCount |
| 247 | `qlqb` | 容器检测 | `v2` | ContainerDetector.a(cgroup) |
| 248 | `qote` | 设备环境（common.t） | `w2` | DeviceEnvironmentInfo.deviceStateJson |
| 249 | `qmrc` | 设备环境（common.t） | `x2` | DeviceEnvironmentInfo.availableStorage |

## 类别分布（按 lambda 目标）

- JDG 自定义/原文件: 170
- 设备环境（common.t）: 22
- 唯一标识（common.c0）: 8
- 系统属性: 7
- 应用信息（common.d）: 6
- 设备状态（common.w）: 5
- ABI: 4
- 进程采集（common.p）: 4
- 配置构建（common.j）: 4
- Hook 检测: 3
- 全局上下文: 2
- 系统设置: 2
- 黑产检测（common.c）: 2
- 文件检测（common.k）: 2
- 容器检测: 2
- 设备指纹: 1
- Bootloader: 1
- Root 检测: 1
- 重打包检测: 1
- 网络统计: 1
- CDN 统计: 1
