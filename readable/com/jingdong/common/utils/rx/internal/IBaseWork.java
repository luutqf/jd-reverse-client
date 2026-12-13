package com.jingdong.common.utils.rx.internal;

import kotlin.Metadata;

/**
 * 逆向注释：`com/jingdong/common/utils/rx/internal/IBaseWork.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface IBaseWork {
    int getPriority();

    boolean isNeedCreateNewThread();

    void setNeedCreateNewThread(boolean needCreateNewThread);
}
