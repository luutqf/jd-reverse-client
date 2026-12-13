package com.jingdong.web.sdk.internal.interfaces;



/**
 * 逆向注释：`com/jingdong/web/sdk/internal/interfaces/IDongCoreService.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface IDongCoreService {
    String getCacheDirectory();

    int getCoreVersion();

    String getCoreVersionName();

    String getSysCookiesDirectory();

    boolean isMultiProcessEnabled();

    void refreshHttpDnsConfig();

    boolean tryToSwitchSingleProcessAtRuntime();
}
