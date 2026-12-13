package com.jingdong.jdsdk.network.dependency;

import java.util.List;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/dependency/IRuntimeConfig.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface IRuntimeConfig {
    boolean getBoolean(String text, boolean flag);

    String getDataFromMobileConfig(String text, String text2);

    String getDataFromMobileConfig(String text, String text2, String text3, String text4);

    List<String> getFunctionIdViaCategory(List<String> list);

    @Deprecated
    String getStringFromPreference(String text);

    boolean isXTime();
}
