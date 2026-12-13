package com.jingdong.jdsdk.network.dependency;

import android.content.Context;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import java.util.HashMap;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/dependency/IExceptionReportHandler.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface IExceptionReportHandler {
    void reportAEWEvent(String text, String text2);

    void reportDownloadDowngradeData(String text, String text2, String text3, boolean flag, int index, String text4);

    void reportDuplicatePicException(String text);

    void reportHttp2PingTimeoutException(String text, String text2);

    void reportHttpBusinessException(HttpSetting httpSetting, HttpResponse httpResponse);

    void reportHttpException(String text, HttpSetting httpSetting, HttpError httpError, String text2);

    void reportHttpsErrorToServer(String text, HttpSetting httpSetting, Throwable error2);

    void reportNetException(HashMap<String, String> map);

    void reportSSEException(HashMap<String, String> map);

    void sendMtaCommonData(Context context, String text, String text2, String text3, Object obj, String text4, String text5, String text6, String text7);

    void sendPropertyData(Context context, String text, String text2, String text3, String text4);
}
