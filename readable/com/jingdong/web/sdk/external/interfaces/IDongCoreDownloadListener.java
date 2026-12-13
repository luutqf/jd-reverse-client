package com.jingdong.web.sdk.external.interfaces;



/**
 * 逆向注释：`com/jingdong/web/sdk/external/interfaces/IDongCoreDownloadListener.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface IDongCoreDownloadListener {
    void onError(int index, String text);

    void onProgress(int index);

    void onStart();

    void onSusses(int index, String text);
}
