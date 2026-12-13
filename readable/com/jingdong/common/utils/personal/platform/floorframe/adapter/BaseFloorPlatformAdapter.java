package com.jingdong.common.utils.personal.platform.floorframe.adapter;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jingdong.amon.router.annotation.AnnoConst;
import com.jingdong.common.entity.personal.base.BaseFloorEntity;
import com.jingdong.common.utils.personal.extensions.ReflectExtensionsKt;
import com.jingdong.sdk.platform.floor.BaseFloor;
import com.jingdong.sdk.platform.floor.adapter.FloorRecyclerViewAdapter;
import com.jingdong.sdk.platform.floor.entity.BaseFloorData;
import com.jingdong.sdk.platform.floor.entity.BaseTemplateEntity;
import com.jingdong.sdk.platform.floor.floors.CommonFloor;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/**
 * 逆向注释：`com/jingdong/common/utils/personal/platform/floorframe/adapter/BaseFloorPlatformAdapter.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getSpanSize</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getSpanSizeLookup</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onBindViewHolder</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>setSpanCount</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public abstract class BaseFloorPlatformAdapter extends FloorRecyclerViewAdapter {
    private int spanCount;

    @NotNull
    private final GridLayoutManager.SpanSizeLookup spanSizeLookup;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFloorPlatformAdapter(@NotNull Context context, @NotNull BaseFloorData baseFloorData, @NotNull RecyclerView recyclerView) {
        super(context, baseFloorData, recyclerView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(baseFloorData, "baseFloorData");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.spanCount = -1;
        this.spanSizeLookup = new GridLayoutManager.SpanSizeLookup() { // from class: com.jingdong.common.utils.personal.platform.floorframe.adapter.BaseFloorPlatformAdapter$spanSizeLookup$1
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int position) {
                int spanSize;
                try {
                    List<BaseTemplateEntity> data = this.this$0.getData();
                    if (data == null || position >= data.size() || !(data.get(position) instanceof BaseFloorEntity)) {
                        spanSize = this.this$0.spanCount;
                    } else {
                        BaseTemplateEntity baseTemplateEntity = data.get(position);
                        Intrinsics.checkNotNull(baseTemplateEntity, "null cannot be cast to non-null type com.jingdong.common.entity.personal.base.BaseFloorEntity");
                        spanSize = ((BaseFloorEntity) baseTemplateEntity).getSpanSize(this.this$0.spanCount);
                    }
                    return spanSize;
                } catch (Throwable unused) {
                    return this.this$0.spanCount;
                }
            }
        };
    }

    @NotNull
    public final GridLayoutManager.SpanSizeLookup getSpanSizeLookup() {
        return this.spanSizeLookup;
    }

    @Override // com.jingdong.sdk.platform.floor.adapter.FloorRecyclerViewAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position) {
        BaseFloor baseFloor;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onBindViewHolder(holder, position);
        try {
            FloorRecyclerViewAdapter.FloorViewHolder floorViewHolder = holder instanceof FloorRecyclerViewAdapter.FloorViewHolder ? (FloorRecyclerViewAdapter.FloorViewHolder) holder : null;
            if (floorViewHolder == null || (baseFloor = (BaseFloor) ReflectExtensionsKt.getFieldValue(floorViewHolder, "baseFloor")) == null) {
                return;
            }
            if ((baseFloor instanceof CommonFloor ? baseFloor : null) != null) {
                holder.itemView.setBackgroundColor(0);
            }
        } catch (Throwable unused) {
        }
    }

    public final void setSpanCount(int spanCount) {
        this.spanCount = spanCount;
    }
}
