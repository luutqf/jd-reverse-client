# com.jd.security 可读化副本

本目录是 `com.jd.security`（JDG 安全 SDK，32 个类）的可读化副本：

- 保留反编译后的类结构（类名大多已通过映射恢复）；
- 每个文件头部注明了来源与阅读指引；
- **变量名/方法名**的语义恢复重点类见 `readable/INDEX.md`
  （Bridge、JdGuardSigner、JdGuardSignPipeline、JdGuardSdk、JdGuardManager 等）。

## 阅读顺序建议

1. `core/Bridge` → JDG 唯一 Java 入口；
2. `gs/JdGuardSdk` → SDK 初始化；
3. `os/JdGuardSigner` → 101 入参组装；
4. `hs/JdGuardSignPipeline` → canonical 构建；
5. `readable/com/jd/security/jdguard/body/INTERFACES.md` → 接口契约。

> 101 签名算法（b4）的完整公式见仓库 README 与 `tools/b4_reference.py`。
