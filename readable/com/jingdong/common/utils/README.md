# 通用工具包可读化副本（342 类）

`com.jingdong.common.utils` 覆盖：

- 设备/网络辅助（UserAgent、网络状态、URL 编码）；
- 登录态/用户工具（`UserUtil` 等）；
- 数据/存储/序列化工具。

## 与 JDG 的关系

- `UserUtil.getWJLoginHelper()` 提供 A2/pin（JDG safeCookie 会使用）；
- `StatisticsReportUtil.UserAgentResolver` 提供 UA（网络加密头会使用）；
- 加密/编码类可能被网络层调用，但 JDG 101 签名本身走 `hs.a/hs.e → os.c.D`。
