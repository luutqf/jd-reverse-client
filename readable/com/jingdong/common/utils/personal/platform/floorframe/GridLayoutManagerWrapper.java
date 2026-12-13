package com.jingdong.common.utils.personal.platform.floorframe;

import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.amon.router.annotation.AnnoConst;
import com.jingdong.sdk.jdcrashreport.JdCrashReport;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/common/utils/personal/platform/floorframe/GridLayoutManagerWrapper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`SPAN_COUNT`。
 *
 * <h3>成员方法（9 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>calculateDtToFit</code></td><td>5</td></tr>
 * <tr><td>2</td><td>protected</td><td><code>calculateSpeedPerPixel</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>computeScrollVectorForPosition</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onFocusSearchFailed</code></td><td>4</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onLayoutChildren</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>scrollHorizontallyBy</code></td><td>3</td></tr>
 * <tr><td>7</td><td>public</td><td><code>scrollVerticallyBy</code></td><td>3</td></tr>
 * <tr><td>8</td><td>public</td><td><code>setSpanSizeLookup</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>smoothScrollToPosition</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class GridLayoutManagerWrapper extends GridLayoutManager {
    public static final int SPAN_COUNT = 2;

    @NotNull
    private static final String TAG = "GridLayoutManagerWrapper";

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J0\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0014¨\u0006\u0014"}, d2 = {"Lcom/jingdong/common/utils/personal/platform/floorframe/GridLayoutManagerWrapper$CenterSmoothScroller;", "Landroidx/recyclerview/widget/LinearSmoothScroller;", AnnoConst.Constructor_Context, "Landroid/content/Context;", "<init>", "(Lcom/jingdong/common/utils/personal/platform/floorframe/GridLayoutManagerWrapper;Landroid/content/Context;)V", "computeScrollVectorForPosition", "Landroid/graphics/PointF;", "targetPosition", "", "calculateDtToFit", "viewStart", "viewEnd", "boxStart", "boxEnd", "snapPreference", "calculateSpeedPerPixel", "", "displayMetrics", "Landroid/util/DisplayMetrics;", "personallib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class CenterSmoothScroller extends LinearSmoothScroller {
        public CenterSmoothScroller(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public int calculateDtToFit(int viewStart, int viewEnd, int boxStart, int boxEnd, int snapPreference) {
            return (boxStart + ((boxEnd - boxStart) / 2)) - (viewStart + ((viewEnd - viewStart) / 2));
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        protected float calculateSpeedPerPixel(@NotNull DisplayMetrics displayMetrics) {
            Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
            return 0.2f;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
        @Nullable
        public PointF computeScrollVectorForPosition(int targetPosition) {
            return GridLayoutManagerWrapper.this.computeScrollVectorForPosition(targetPosition);
        }
    }

    public GridLayoutManagerWrapper(@Nullable Context context, int index) {
        super(context, index);
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    @Nullable
    public View onFocusSearchFailed(@NotNull View focused, int focusDirection, @NotNull RecyclerView.Recycler recycler, @NotNull RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(focused, "focused");
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        try {
            return super.onFocusSearchFailed(focused, focusDirection, recycler, state);
        } catch (Throwable error2) {
            JdCrashReport.postCaughtException(new IllegalArgumentException("GridLayoutManagerWrapper onFocusSearchFailed error", error2));
            return null;
        }
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(@Nullable RecyclerView.Recycler recycler, @Nullable RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (Throwable error2) {
            JdCrashReport.postCaughtException(new IllegalArgumentException("GridLayoutManagerWrapper onLayoutChildren error", error2));
        }
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int dx2, @Nullable RecyclerView.Recycler recycler, @Nullable RecyclerView.State state) {
        try {
            return super.scrollHorizontallyBy(dx2, recycler, state);
        } catch (Throwable error2) {
            JdCrashReport.postCaughtException(new IllegalArgumentException("GridLayoutManagerWrapper scrollHorizontallyBy error", error2));
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int dy2, @Nullable RecyclerView.Recycler recycler, @Nullable RecyclerView.State state) {
        try {
            return super.scrollVerticallyBy(dy2, recycler, state);
        } catch (Throwable error2) {
            JdCrashReport.postCaughtException(new IllegalArgumentException("GridLayoutManagerWrapper scrollVerticallyBy error", error2));
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager
    public void setSpanSizeLookup(@Nullable GridLayoutManager.SpanSizeLookup spanSizeLookup) {
        super.setSpanSizeLookup(spanSizeLookup);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(@NotNull RecyclerView recyclerView, @Nullable RecyclerView.State state, int position) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        try {
            CenterSmoothScroller centerSmoothScroller = new CenterSmoothScroller(recyclerView.getContext());
            centerSmoothScroller.setTargetPosition(position);
            startSmoothScroll(centerSmoothScroller);
        } catch (Throwable error2) {
            JdCrashReport.postCaughtException(new IllegalArgumentException("GridLayoutManagerWrapper smoothScrollToPosition error", error2));
        }
    }

    public GridLayoutManagerWrapper(@Nullable Context context, int index, int index12, boolean flag) {
        super(context, index, index12, flag);
    }

    public GridLayoutManagerWrapper(@Nullable Context context, @Nullable AttributeSet attributeSet, int index, int index12) {
        super(context, attributeSet, index, index12);
    }
}
