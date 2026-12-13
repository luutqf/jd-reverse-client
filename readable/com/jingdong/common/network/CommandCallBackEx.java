package com.jingdong.common.network;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/network/CommandCallBackEx.java`
 *
 * <p>模块：网络请求层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface CommandCallBackEx<T> extends CommandCallBack<T> {
    void executeErrorCommandEx(@Nullable Exception error11);
}
