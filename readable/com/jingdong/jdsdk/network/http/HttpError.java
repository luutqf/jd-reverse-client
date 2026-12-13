package com.jingdong.jdsdk.network.http;

import androidx.annotation.Nullable;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/http/HttpError.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`code`、`message`、`response`。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class HttpError {
    public HttpTypes.Error code = HttpTypes.Error.NO_ERROR;
    public String message;

    @Nullable
    public HttpResponse response;
}
