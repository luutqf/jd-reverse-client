package com.jingdong.common.utils.personal;

import androidx.annotation.NonNull;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;

/**
 * 逆向注释：`com/jingdong/common/utils/personal/PersonInfoBusinessCallback.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface PersonInfoBusinessCallback {
    void onError(Exception exc);

    void onSuccess(@NonNull HttpResponse httpResponse);
}
