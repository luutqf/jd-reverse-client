package com.jingdong.jdsdk.network.dependency;

import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/dependency/IBusinessJsonCodeEventListener.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface IBusinessJsonCodeEventListener {
    void onJsonCodeReceive(String text, HttpSetting httpSetting, HttpResponse httpResponse);
}
