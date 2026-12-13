package com.jingdong.common.utils.personal.platform.floorframe.protocol;

import com.jingdong.sdk.platform.floor.entity.BaseTemplateEntity;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/personal/platform/floorframe/protocol/IBusinessRule.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface IBusinessRule {
    @NotNull
    List<BaseTemplateEntity> filterInvalidFloors(@Nullable Collection<BaseTemplateEntity> floors);

    void sortSourceDataList();
}
