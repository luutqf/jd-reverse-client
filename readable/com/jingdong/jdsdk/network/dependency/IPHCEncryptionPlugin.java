package com.jingdong.jdsdk.network.dependency;

import com.jd.framework.json.JDJSONObject;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/dependency/IPHCEncryptionPlugin.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface IPHCEncryptionPlugin {
    String getEncryptBodyParamStr(HttpSetting httpSetting, JDJSONObject jDJSONObject);

    void reportDecryptError(Throwable error2);

    void reportEncryptError(String text, Throwable error2);

    void reportGateWayDecryptError(String text, String text2);

    void reportInitError(String text, String text2);

    void resendEncryptError(String text);

    void resendServer731Error(String text, String text2);
}
