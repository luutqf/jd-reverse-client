# JD Stat utils 包类映射（字母原类 → 语义类）

> `com/jd/stat/common/utils` 下同时存在「字母原类结构副本」与「语义化类」。
> 语义类为权威实现，字母副本仅用于对照 smali/反编译。

| 原类（字母副本） | 语义类 | 职责 |
|---|---|---|
| `utils.a` | [`AesCipher.java`](AesCipher.java) | AES 加解密（固定密钥/零 IV） |
| `utils.b` | [`CryptoUtils.java`](CryptoUtils.java) | 自定义加解密（Base64+滚动 XOR+循环移位 key） |
| `utils.c` | [`CollectionUtils.java`](CollectionUtils.java) | 集合/字符串工具（split/join/map） |
| `utils.d` | [`LazyLoader.java`](LazyLoader.java) | 惰性加载基类（异常缓存） |
| `utils.e` | [`LazyFeatureProvider.java`](LazyFeatureProvider.java) | 惰性特征提供者 |
| `utils.f` | [`EncryptHelper.java`](EncryptHelper.java) | 上报加密辅助（appsign/head/info） |
| `utils.g` | [`SimStateIpc.java`](SimStateIpc.java) | SIM 状态 IPC（ISub/ITelephony transaction） |
| `utils.h` | [`JdStatLogger.java`](JdStatLogger.java) | JD Stat 日志（debug/enabled 双开关） |
| `utils.i` | [`JsonStringUtils.java`](JsonStringUtils.java) | JSON 字符串工具（转义/合并/转换） |
| `utils.j` | [`JsonBuilder.java`](JsonBuilder.java) | JSON 链式构建器 |
| `utils.k` | [`CollectionWrapper.java`](CollectionWrapper.java) | 集合包装器（链式 map） |
| `utils.l` | [`RepackageDetector.java`](RepackageDetector.java) | 重打包检测（Binder 签名 + 证书 MD5） |
| `utils.m` | [`JdStatPrefs.java`](JdStatPrefs.java) | 本地存储（jma_sp_file 读写） |
| `utils.n` | [`HexXorDecryptor.java`](HexXorDecryptor.java) | Hex XOR 解密器 |
| `utils.o` | [`JdStatUtils.java`](JdStatUtils.java) | 通用工具集（MD5/hex/URL 编码/命令/栈） |
| `utils.p` | [`JdStatLogger.java`](JdStatLogger.java)（日志扩展） | 日志扩展 |
| `utils.q` | [`JdStatUtils.java`](JdStatUtils.java)（工具扩展） | 工具扩展 |
| `utils.r` / `utils.s` | [`JdStatPrefs.java`](JdStatPrefs.java) / 工具类 | 存储/工具补充 |

## 说明

- 字母副本文件头标注「结构注释版」，含成员清单，便于逐方法对照；
- 语义类是**权威阅读入口**；
- 新增语义类时同步本表（`tools/gen_package_readme.py` 也会在包 README 中列出全部文件）。
