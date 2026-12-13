# com.jd.stat 可读化副本（JD Stat SDK 风控层）

本目录包含 JD Stat SDK 的核心子包可读化副本：

| 子包 | 文件数 | 内容 |
|---|---|---|
| `common/` | 137 | EncryptUtil、NativeInfo 等 JNI 包装与设备探测 |
| `bot/` | 2 | BotDetector 风控事件 |
| `security/` | 155 | JMA / 设备指纹 / 安全配置（含 jma 加密链） |

## 阅读重点

1. `common/EncryptUtil`：加载 `libjdJmaEncryptUtil.so`，native 反调试/root 检测入口；
2. `common/NativeInfo`：checkInlinehook / detectTaskTracerPid 等 native 探测；
3. `bot/BotDetector`：风控事件组装（RJInit）与上报；
4. `security/jma/JMA`：JD Stat 主类（设备信息、软指纹、加密上报）。

> 这些是「结构可读化」副本（保留原混淆的变量名）；核心类的语义化版本见 `readable/` 根目录与 `INDEX.md`。

## 与 JDG 的关系

JD Stat 与 JDG 是两个并行组件：
- JDG（`libjdg.so`）负责 101 请求签名（b4，见 README）；
- JD Stat（`libjdJmaEncryptUtil.so`）负责设备风控/指纹/埋点；
- 二者通过 JNI 注册表（`reports/jni_registrations.tsv`）可区分。
