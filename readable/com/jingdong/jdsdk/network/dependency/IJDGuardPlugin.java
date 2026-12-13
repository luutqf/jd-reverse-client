package com.jingdong.jdsdk.network.dependency;

import java.net.URI;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/dependency/IJDGuardPlugin.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface IJDGuardPlugin {
    Map<String, String> genSign(URI uri, byte[] bytes, String text, String text2, boolean flag);

    boolean isEnable();

    boolean isInWhiteList(String text);
}
