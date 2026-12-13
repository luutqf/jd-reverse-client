package com.jingdong.jdsdk.network.http;

import androidx.annotation.NonNull;
import java.util.Map;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/http/HttpClient.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface HttpClient {

    public interface Callback {
        void onCancel();

        void onFailure(@NonNull HttpError httpError);

        void onStart(int index, @NonNull Map<String, String> map);

        void onSuccess(@NonNull HttpResponse httpResponse);
    }

    public interface Cancellable {
        void cancel();

        boolean isCancelled();
    }

    @NonNull
    Cancellable send(@NonNull HttpRequest httpRequest, @NonNull Callback callback);
}
