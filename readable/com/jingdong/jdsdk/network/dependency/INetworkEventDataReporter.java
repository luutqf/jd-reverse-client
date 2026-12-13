package com.jingdong.jdsdk.network.dependency;

import java.net.URL;
import java.util.HashMap;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/dependency/INetworkEventDataReporter.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface INetworkEventDataReporter {
    boolean enable();

    String generateRequestIdentity(URL url, HashMap<String, String> map);

    void report(HashMap<String, String> map);

    void reportException(HashMap<String, String> map);
}
