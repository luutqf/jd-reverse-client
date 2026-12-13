package com.jingdong.common.utils;

import android.view.View;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.HeaderViewListAdapter;
import com.jingdong.common.network.HttpGroupUtils;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.sdk.oklog.OKLog;
import java.util.Map;
import java.util.WeakHashMap;

/**
 * 逆向注释：`com/jingdong/common/utils/AdapterHelper.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（9 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getItemViewIndex</code></td><td>3</td></tr>
 * <tr><td>2</td><td>private</td><td><code>getSubViews</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>clean</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getAdapterView</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getImageHttpGroup</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getItemView</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getSubView</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>putSubViews</code></td><td>3</td></tr>
 * <tr><td>9</td><td>public</td><td><code>setAdapterView</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class AdapterHelper {
    private AdapterView<Adapter> adapterView;
    private HttpGroup httpGroup;
    private Map<View, Map<Integer, View>> itemView_subViews_map = new WeakHashMap();

    private static class ChildViewInfo {
        private Integer childCount;
        private Integer childCountWithOutHeaderViews;
        private Integer firstVisiblePosition;
        private Integer firstVisiblePositionWithOutHeaderViews;
        private Integer headerViewsCount;
        private Integer visibleHeaderViewsCount;

        public ChildViewInfo(AdapterView<Adapter> adapterView) {
            Integer numValueOf;
            this.firstVisiblePosition = null;
            this.childCount = null;
            this.headerViewsCount = null;
            this.firstVisiblePositionWithOutHeaderViews = null;
            this.childCountWithOutHeaderViews = null;
            this.visibleHeaderViewsCount = null;
            Adapter adapter = adapterView.getAdapter();
            this.firstVisiblePosition = Integer.valueOf(adapterView.getFirstVisiblePosition());
            this.childCount = Integer.valueOf(adapterView.getChildCount());
            if (adapter == null || !(adapter instanceof HeaderViewListAdapter)) {
                return;
            }
            this.headerViewsCount = Integer.valueOf(((HeaderViewListAdapter) adapter).getHeadersCount());
            Integer numValueOf2 = Integer.valueOf(this.firstVisiblePosition.intValue() - this.headerViewsCount.intValue());
            this.firstVisiblePositionWithOutHeaderViews = numValueOf2;
            if (numValueOf2.intValue() < 0) {
                this.firstVisiblePositionWithOutHeaderViews = 0;
            }
            Integer numValueOf3 = Integer.valueOf(this.headerViewsCount.intValue() - this.firstVisiblePosition.intValue());
            this.visibleHeaderViewsCount = numValueOf3;
            if (numValueOf3.intValue() > 0) {
                this.visibleHeaderViewsCount = Integer.valueOf(Math.min(this.childCount.intValue(), this.visibleHeaderViewsCount.intValue()));
                numValueOf = Integer.valueOf(this.childCount.intValue() - this.visibleHeaderViewsCount.intValue());
            } else {
                this.visibleHeaderViewsCount = 0;
                numValueOf = this.childCount;
            }
            this.childCountWithOutHeaderViews = numValueOf;
        }
    }

    public static Integer getItemViewIndex(int index, int index12, int index13) {
        int index14 = index13 - index;
        if (index14 < 0 || index14 >= index12) {
            return null;
        }
        return Integer.valueOf(index14);
    }

    private Map<Integer, View> getSubViews(View view) {
        return this.itemView_subViews_map.get(view);
    }

    public void clean() {
        this.itemView_subViews_map.clear();
    }

    public AdapterView<Adapter> getAdapterView() {
        return this.adapterView;
    }

    public HttpGroup getImageHttpGroup() {
        if (this.httpGroup == null) {
            this.httpGroup = HttpGroupUtils.getHttpGroupaAsynPool(5000);
        }
        return this.httpGroup;
    }

    public View getItemView(int index, boolean flag) {
        boolean flag12 = flag && (this.adapterView.getAdapter() instanceof HeaderViewListAdapter);
        ChildViewInfo childViewInfo = new ChildViewInfo(this.adapterView);
        if (OKLog.D) {
            OKLog.d(AdapterHelper.class.getName(), "getItemView() firstVisiblePosition -->> " + childViewInfo.firstVisiblePosition);
            OKLog.d(AdapterHelper.class.getName(), "getItemView() childCount -->> " + childViewInfo.childCount);
            OKLog.d(AdapterHelper.class.getName(), "getItemView() firstVisiblePositionWithOutHeaderViews -->> " + childViewInfo.firstVisiblePositionWithOutHeaderViews);
            OKLog.d(AdapterHelper.class.getName(), "getItemView() childCountWithOutHeaderViews -->> " + childViewInfo.childCountWithOutHeaderViews);
        }
        Integer itemViewIndex = getItemViewIndex((flag12 ? childViewInfo.firstVisiblePositionWithOutHeaderViews : childViewInfo.firstVisiblePosition).intValue(), (flag12 ? childViewInfo.childCountWithOutHeaderViews : childViewInfo.childCount).intValue(), index);
        if (itemViewIndex == null) {
            return null;
        }
        int iIntValue = itemViewIndex.intValue();
        if (flag12) {
            iIntValue += childViewInfo.visibleHeaderViewsCount.intValue();
        }
        return this.adapterView.getChildAt(iIntValue);
    }

    public View getSubView(View view, int index) {
        if (OKLog.D) {
            OKLog.d("Temp", "getSubViews itemView -->> " + view);
            OKLog.d("Temp", "getSubViews(itemView) -->> " + getSubViews(view));
        }
        return getSubViews(view).get(Integer.valueOf(index));
    }

    public void putSubViews(View view, Map<Integer, View> map) {
        this.itemView_subViews_map.put(view, map);
    }

    public void setAdapterView(AdapterView<Adapter> adapterView) {
        this.adapterView = adapterView;
    }
}
