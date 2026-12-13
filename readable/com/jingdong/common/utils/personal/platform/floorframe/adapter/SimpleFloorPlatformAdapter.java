package com.jingdong.common.utils.personal.platform.floorframe.adapter;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.jingdong.amon.router.annotation.AnnoConst;
import com.jingdong.sdk.platform.floor.entity.BaseFloorData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/**
 * 逆向注释：`com/jingdong/common/utils/personal/platform/floorframe/adapter/SimpleFloorPlatformAdapter.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class SimpleFloorPlatformAdapter extends BaseFloorPlatformAdapter {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleFloorPlatformAdapter(@NotNull Context context, @NotNull BaseFloorData baseFloorData, @NotNull RecyclerView recyclerView) {
        super(context, baseFloorData, recyclerView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(baseFloorData, "baseFloorData");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
    }
}
