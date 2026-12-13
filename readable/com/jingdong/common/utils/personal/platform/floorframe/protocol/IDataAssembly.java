package com.jingdong.common.utils.personal.platform.floorframe.protocol;

import com.jingdong.sdk.platform.floor.entity.BaseTemplateEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/personal/platform/floorframe/protocol/IDataAssembly.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface IDataAssembly<T> {
    void handlePlatformResponse(@Nullable T response, @Nullable Function1<? super List<? extends BaseTemplateEntity>, Unit> callbackSuccess, @Nullable Function1<? super Throwable, Unit> callbackError);
}
