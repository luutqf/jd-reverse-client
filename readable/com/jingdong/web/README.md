# WebView 包可读化副本（com.jingdong.web，127 类）

## 与 JDG 的关系

WebView（Dong SDK）中的请求通过适配器回调 JDG 加签：

```text
DongSigninHelper.getJDGS(url, body, contentType, method)
  → DongJdGuardAdapter.genSign(uri, body, contentType, method)
  → JDGuardHelper.getJDGuardPlugin().genSign(...)
  → hs.a/hs.e → canonical → os.a.Z → os.c.D → Bridge.entry(101)
  → {"jdgs": ...} 注入 WebView 请求
```

- 白名单：`DongSigninHelper.isInWhiteList` / `updateWhiteList`（通配符→正则）；
- 开关：`isJdGuardAvailable()` = 适配器存在 && isEnable() && DongSettings.checkFlag(8192)。

## 重点文件

- `sdk/adapter/DongJdGuardAdapter.java`：加签适配器抽象类；
- `sdk/utils/DongSigninHelper.java`：WebView 加签助手；
- `sdk/utils/DongSigninHelper` 的语义化版本见 `readable/com/jingdong/web/sdk/utils/`。
