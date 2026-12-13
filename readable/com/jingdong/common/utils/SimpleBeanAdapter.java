package com.jingdong.common.utils;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.HeaderViewListAdapter;
import android.widget.ListView;
import com.jingdong.app.util.image.JDDisplayImageOptions;
import com.jingdong.common.BaseApplication;
import com.jingdong.common.utils.adapter.SimpleImageProcessor;
import com.jingdong.common.utils.adapter.UIRunnable;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.oklog.OKLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Vector;

/**
 * 逆向注释：`com/jingdong/common/utils/SimpleBeanAdapter.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`MORE_PARAMETER_LOADED`、`MORE_PARAMETER_LOCAL_LOAD_IMAGE`、`MORE_PARAMETER_MANUAL_GET_IMAGE`。
 *
 * <h3>成员方法（54 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>protected</td><td><code>performFiltering</code></td><td>1</td></tr>
 * <tr><td>2</td><td>protected</td><td><code>publishResults</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getAdapter</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getItemData</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getItemView</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getMoreParameter</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getPosition</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getSubData</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getSubView</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getSubViewId</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>putMoreParameter</code></td><td>2</td></tr>
 * <tr><td>12</td><td>public</td><td><code>setAdapter</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>setItemData</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>setItemView</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>setPosition</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>setSubData</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>setSubView</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>setSubViewId</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>toString</code></td><td>0</td></tr>
 * <tr><td>20</td><td>private</td><td><code>bindView</code></td><td>2</td></tr>
 * <tr><td>21</td><td>private</td><td><code>createViewFromResource</code></td><td>2</td></tr>
 * <tr><td>22</td><td>private</td><td><code>getViewFromResource</code></td><td>4</td></tr>
 * <tr><td>23</td><td>private</td><td><code>removeFixedViewInfo</code></td><td>2</td></tr>
 * <tr><td>24</td><td>public</td><td><code>UIWorkCentralized</code></td><td>1</td></tr>
 * <tr><td>25</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>26</td><td>public</td><td><code>addAllBean</code></td><td>1</td></tr>
 * <tr><td>27</td><td>public</td><td><code>addFooterView</code></td><td>2</td></tr>
 * <tr><td>28</td><td>public</td><td><code>addHeaderView</code></td><td>2</td></tr>
 * <tr><td>29</td><td>public</td><td><code>allowNoImageAndIsNoImage</code></td><td>0</td></tr>
 * <tr><td>30</td><td>public</td><td><code>gc</code></td><td>0</td></tr>
 * <tr><td>31</td><td>public</td><td><code>getAdapterHelper</code></td><td>0</td></tr>
 * <tr><td>32</td><td>public</td><td><code>getCount</code></td><td>0</td></tr>
 * <tr><td>33</td><td>public</td><td><code>getDropDownView</code></td><td>3</td></tr>
 * <tr><td>34</td><td>public</td><td><code>getFilter</code></td><td>0</td></tr>
 * <tr><td>35</td><td>public</td><td><code>getHeaderViewListAdapter</code></td><td>0</td></tr>
 * <tr><td>36</td><td>public</td><td><code>getView</code></td><td>3</td></tr>
 * <tr><td>37</td><td>public</td><td><code>getItem</code></td><td>1</td></tr>
 * <tr><td>38</td><td>public</td><td><code>getItemId</code></td><td>1</td></tr>
 * <tr><td>39</td><td>public</td><td><code>getViewBinder</code></td><td>0</td></tr>
 * <tr><td>40</td><td>protected</td><td><code>inflateView</code></td><td>2</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 14 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class SimpleBeanAdapter extends BaseAdapter implements Filterable {
    private static final String TAG = "SimpleBeanAdapter";
    private AdapterHelper adapterHelper;
    private boolean allowNoImage;
    private ArrayList<ListView.FixedViewInfo> footerViewInfos;
    private ArrayList<ListView.FixedViewInfo> headerViewInfos;
    private HeaderViewListAdapter headerViewListAdapter;
    private boolean isAssetsCache;
    private boolean isForeverCacheImage;
    private Context mContext;
    private List<?> mData;
    private JDDisplayImageOptions mDisplayImageOptions;
    private int mDropDownResource;
    private SimpleFilter mFilter;
    private String[] mFrom;
    private LayoutInflater mInflater;
    private int mResource;
    private int[] mTo;
    private List<?> mUnfilteredData;
    private SubViewBinder mViewBinder;
    private Vector uiRunnables;

    private class SimpleFilter extends Filter {
        private SimpleFilter() {
        }

        @Override // android.widget.Filter
        protected Filter.FilterResults performFiltering(CharSequence charSequence) {
            int size;
            Filter.FilterResults filterResults = new Filter.FilterResults();
            if (SimpleBeanAdapter.this.mUnfilteredData == null) {
                SimpleBeanAdapter simpleBeanAdapter = SimpleBeanAdapter.this;
                simpleBeanAdapter.mUnfilteredData = simpleBeanAdapter.mData;
            }
            if (charSequence == null || charSequence.length() == 0) {
                List list = SimpleBeanAdapter.this.mUnfilteredData;
                filterResults.values = list;
                size = list.size();
            } else {
                String lowerCase = charSequence.toString().toLowerCase();
                List list2 = SimpleBeanAdapter.this.mUnfilteredData;
                int size2 = list2.size();
                LinkedList linkedList = new LinkedList();
                for (int index = 0; index < size2; index++) {
                    Object obj = list2.get(index);
                    if (obj != null) {
                        int length = SimpleBeanAdapter.this.mTo.length;
                        for (int index12 = 0; index12 < length; index12++) {
                            for (String text : ((String) BeanUtil.getValue(obj, SimpleBeanAdapter.this.mFrom[index12])).split(" ")) {
                                if (text.toLowerCase().startsWith(lowerCase)) {
                                    linkedList.add(obj);
                                    break;
                                }
                            }
                        }
                    }
                }
                filterResults.values = linkedList;
                size = linkedList.size();
            }
            filterResults.count = size;
            return filterResults;
        }

        @Override // android.widget.Filter
        protected void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
            SimpleBeanAdapter.this.mData = (List) filterResults.values;
            if (filterResults.count > 0) {
                SimpleBeanAdapter.this.notifyDataSetChanged();
            } else {
                SimpleBeanAdapter.this.notifyDataSetInvalidated();
            }
        }
    }

    public static class SubViewHolder {
        public static final String MORE_PARAMETER_LOADED = "loaded";
        public static final String MORE_PARAMETER_LOCAL_LOAD_IMAGE = "localLoadImage";
        public static final String MORE_PARAMETER_MANUAL_GET_IMAGE = "manualGetImage";
        private SimpleBeanAdapter adapter;
        private Object itemData;
        private View itemView;
        private Map<String, Object> moreParameter;
        private Object subData;
        private View subView;
        private int position = 0;
        private int subViewId = 0;

        public SubViewHolder() {
        }

        public SimpleBeanAdapter getAdapter() {
            return this.adapter;
        }

        public Object getItemData() {
            return this.itemData;
        }

        public View getItemView() {
            return this.itemView;
        }

        public Object getMoreParameter(String text) {
            Map<String, Object> map = this.moreParameter;
            if (map == null) {
                return null;
            }
            return map.get(text);
        }

        public int getPosition() {
            return this.position;
        }

        public Object getSubData() {
            return this.subData;
        }

        public View getSubView() {
            return this.subView;
        }

        public int getSubViewId() {
            return this.subViewId;
        }

        public void putMoreParameter(String text, Object obj) {
            if (this.moreParameter == null) {
                this.moreParameter = new HashMap();
            }
            this.moreParameter.put(text, obj);
        }

        public void setAdapter(SimpleBeanAdapter simpleBeanAdapter) {
            this.adapter = simpleBeanAdapter;
        }

        public void setItemData(Object obj) {
            this.itemData = obj;
        }

        public void setItemView(View view) {
            this.itemView = view;
        }

        public void setPosition(int index) {
            this.position = index;
        }

        public void setSubData(Object obj) {
            this.subData = obj;
        }

        public void setSubView(View view) {
            this.subView = view;
        }

        public void setSubViewId(int index) {
            this.subViewId = index;
        }

        public String toString() {
            return "SubViewHolder [adapter=" + this.adapter + ", itemData=" + this.itemData + ", itemView=" + this.itemView + ", position=" + this.position + ", subData=" + this.subData + ", subView=" + this.subView + ", subViewId=" + this.subViewId + "]";
        }

        public SubViewHolder(SubViewHolder subViewHolder) {
            setAdapter(subViewHolder.getAdapter());
            setPosition(subViewHolder.getPosition());
            setSubViewId(subViewHolder.getSubViewId());
            setItemData(subViewHolder.getItemData());
            setSubData(subViewHolder.getSubData());
            setItemView(subViewHolder.getItemView());
            setSubView(subViewHolder.getSubView());
        }
    }

    public SimpleBeanAdapter(Context context, List<?> list, int index, String[] strArr, int[] iArr) {
        this.adapterHelper = new AdapterHelper();
        this.allowNoImage = true;
        this.isAssetsCache = false;
        this.isForeverCacheImage = false;
        this.uiRunnables = new Vector();
        this.mData = list;
        this.mDropDownResource = index;
        this.mResource = index;
        this.mFrom = strArr;
        this.mTo = iArr;
        this.mContext = context;
        this.mInflater = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    private void bindView(int index, View view) {
        Object item = getItem(index);
        if (item == null || view == null) {
            return;
        }
        SubViewBinder viewBinder = getViewBinder();
        String[] strArr = this.mFrom;
        int[] iArr = this.mTo;
        int length = iArr.length;
        for (int index12 = 0; index12 < length; index12++) {
            if (OKLog.D) {
                OKLog.d(SimpleBeanAdapter.class.getName(), "bindView() for from[i] -->> " + strArr[index12]);
            }
            View subView = this.adapterHelper.getSubView(view, iArr[index12]);
            if (subView != null) {
                Object value = BeanUtil.getValue(item, strArr[index12]);
                if (value != null) {
                    value.toString();
                }
                if (viewBinder != null) {
                    SubViewHolder subViewHolder = new SubViewHolder();
                    subViewHolder.setAdapter(this);
                    subViewHolder.setItemData(item);
                    subViewHolder.setSubData(value);
                    subViewHolder.setItemView(view);
                    subViewHolder.setSubView(subView);
                    subViewHolder.setPosition(index);
                    subViewHolder.setSubViewId(iArr[index12]);
                    viewBinder.bind(subViewHolder);
                }
            }
        }
    }

    private View createViewFromResource(ViewGroup viewGroup, int index) {
        View viewInflateView = inflateView(viewGroup, index);
        int[] iArr = this.mTo;
        int length = iArr.length;
        HashMap map = new HashMap();
        for (int index12 = 0; index12 < length; index12++) {
            map.put(Integer.valueOf(iArr[index12]), viewInflateView.findViewById(iArr[index12]));
        }
        this.adapterHelper.putSubViews(viewInflateView, map);
        return viewInflateView;
    }

    private View getViewFromResource(int index, View view, ViewGroup viewGroup, int index12) {
        if (view == null) {
            view = createViewFromResource(viewGroup, index12);
        }
        try {
            bindView(index, view);
        } catch (Exception error11) {
            if (OKLog.E) {
                OKLog.d(SimpleBeanAdapter.class.getName(), error11);
            }
        }
        return view;
    }

    private void removeFixedViewInfo(View view, ArrayList<ListView.FixedViewInfo> arrayList) {
        int size = arrayList.size();
        for (int index = 0; index < size; index++) {
            if (arrayList.get(index).view == view) {
                arrayList.remove(index);
                return;
            }
        }
    }

    public synchronized void UIWorkCentralized(UIRunnable uIRunnable) {
        try {
            if (this.uiRunnables.size() <= 0) {
                this.uiRunnables.add(uIRunnable);
                BaseApplication.getHandler().postDelayed(new Runnable() { // from class: com.jingdong.common.utils.SimpleBeanAdapter.2
                    @Override // java.lang.Runnable
                    public void run() {
                        synchronized (SimpleBeanAdapter.this) {
                            try {
                                Iterator it = SimpleBeanAdapter.this.uiRunnables.iterator();
                                while (it.hasNext()) {
                                    ((UIRunnable) it.next()).run();
                                }
                                SimpleBeanAdapter.this.uiRunnables.clear();
                            } catch (Throwable error2) {
                                throw error2;
                            }
                        }
                    }
                }, 600L);
            } else {
                this.uiRunnables.add(uIRunnable);
            }
        } catch (Throwable error2) {
            throw error2;
        }
    }

    public void addAllBean(Collection collection) {
        this.mData.addAll(collection);
    }

    public void addFooterView(ListView listView, View view) {
        if (OKLog.D) {
            OKLog.d(SimpleBeanAdapter.class.getName(), "addFooterView() view -->> " + view);
        }
        if (BaseApplication.getUiThread() != Thread.currentThread()) {
            throw new RuntimeException("must run in ui thread");
        }
        if (this.footerViewInfos == null) {
            return;
        }
        Objects.requireNonNull(listView);
        ListView.FixedViewInfo fixedViewInfo = new ListView.FixedViewInfo(listView);
        fixedViewInfo.view = view;
        fixedViewInfo.data = null;
        fixedViewInfo.isSelectable = true;
        this.footerViewInfos.add(fixedViewInfo);
        notifyDataSetChanged();
    }

    public void addHeaderView(ListView listView, View view) {
        if (OKLog.D) {
            OKLog.d(SimpleBeanAdapter.class.getName(), "addHeaderView() view -->> " + view);
        }
        if (BaseApplication.getUiThread() != Thread.currentThread()) {
            throw new RuntimeException("must run in ui thread");
        }
        Objects.requireNonNull(listView);
        ListView.FixedViewInfo fixedViewInfo = new ListView.FixedViewInfo(listView);
        fixedViewInfo.view = view;
        fixedViewInfo.data = null;
        fixedViewInfo.isSelectable = true;
        this.headerViewInfos.add(fixedViewInfo);
        notifyDataSetChanged();
    }

    public boolean allowNoImageAndIsNoImage() {
        return this.allowNoImage && NoImageUtils.needNoImage();
    }

    public void gc() {
        this.mViewBinder = null;
        this.mData = null;
        this.mUnfilteredData = null;
    }

    public AdapterHelper getAdapterHelper() {
        return this.adapterHelper;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<?> list = this.mData;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int index, View view, ViewGroup viewGroup) {
        return getViewFromResource(index, view, viewGroup, this.mDropDownResource);
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.mFilter == null) {
            this.mFilter = new SimpleFilter();
        }
        return this.mFilter;
    }

    public HeaderViewListAdapter getHeaderViewListAdapter() {
        if (this.headerViewListAdapter == null) {
            this.headerViewInfos = new ArrayList<>();
            this.footerViewInfos = new ArrayList<>();
            this.headerViewListAdapter = new HeaderViewListAdapter(this.headerViewInfos, this.footerViewInfos, this) { // from class: com.jingdong.common.utils.SimpleBeanAdapter.1
                @Override // android.widget.HeaderViewListAdapter, android.widget.Adapter
                public View getView(int index, View view, ViewGroup viewGroup) {
                    try {
                        return super.getView(index, view, viewGroup);
                    } catch (Throwable error2) {
                        if (OKLog.E) {
                            OKLog.e(SimpleBeanAdapter.TAG, error2);
                        }
                        return new View(JdSdk.getInstance().getApplication().getBaseContext());
                    }
                }
            };
        }
        return this.headerViewListAdapter;
    }

    @Override // android.widget.Adapter
    public Object getItem(int index) {
        List<?> list = this.mData;
        if (list == null || index < 0 || index >= list.size()) {
            return null;
        }
        return this.mData.get(index);
    }

    @Override // android.widget.Adapter
    public long getItemId(int index) {
        return index;
    }

    @Override // android.widget.Adapter
    public View getView(int index, View view, ViewGroup viewGroup) {
        if (viewGroup instanceof AdapterView) {
            this.adapterHelper.setAdapterView((AdapterView) viewGroup);
        }
        return getViewFromResource(index, view, viewGroup, this.mResource);
    }

    public SubViewBinder getViewBinder() {
        if (this.mViewBinder == null) {
            this.mViewBinder = this.mDisplayImageOptions == null ? new SimpleSubViewBinder(new SimpleImageProcessor()) : new SimpleSubViewBinder(new SimpleImageProcessor(), this.mDisplayImageOptions);
        }
        return this.mViewBinder;
    }

    protected View inflateView(ViewGroup viewGroup, int index) {
        return ImageUtil.inflate(this.mContext, index, viewGroup, false);
    }

    public boolean isAllowNoImage() {
        return this.allowNoImage;
    }

    public boolean isAssetsCache() {
        return this.isAssetsCache;
    }

    public boolean isForeverCacheImage() {
        return this.isForeverCacheImage;
    }

    public void removeAllFooterView() {
        ArrayList<ListView.FixedViewInfo> arrayList = this.footerViewInfos;
        if (arrayList != null) {
            arrayList.clear();
            notifyDataSetChanged();
        }
    }

    public void removeAllHeaderView() {
        ArrayList<ListView.FixedViewInfo> arrayList = this.headerViewInfos;
        if (arrayList != null) {
            arrayList.clear();
            notifyDataSetChanged();
        }
    }

    public boolean removeFooterView(View view) {
        if (BaseApplication.getUiThread() != Thread.currentThread()) {
            throw new RuntimeException("must run in ui thread");
        }
        boolean flag = false;
        if (this.headerViewListAdapter == null) {
            return false;
        }
        if (this.footerViewInfos.size() > 0) {
            if (this.headerViewListAdapter.removeFooter(view)) {
                notifyDataSetChanged();
                flag = true;
            }
            removeFixedViewInfo(view, this.footerViewInfos);
        }
        return flag;
    }

    public boolean removeHeaderView(View view) {
        if (BaseApplication.getUiThread() != Thread.currentThread()) {
            throw new RuntimeException("must run in ui thread");
        }
        boolean flag = false;
        if (this.headerViewListAdapter == null) {
            return false;
        }
        if (this.headerViewInfos.size() > 0) {
            if (this.headerViewListAdapter.removeHeader(view)) {
                notifyDataSetChanged();
                flag = true;
            }
            removeFixedViewInfo(view, this.headerViewInfos);
        }
        return flag;
    }

    public void replaceAllBean(Collection collection) {
        int size = this.mData.size();
        addAllBean(collection);
        for (int index = 0; index < size; index++) {
            this.mData.remove(0);
        }
    }

    public void setAllowNoImage(boolean flag) {
        this.allowNoImage = flag;
    }

    public void setAssetsCache(boolean flag) {
        this.isAssetsCache = flag;
    }

    public void setData(List<?> list) {
        this.mData = list;
    }

    public void setDropDownViewResource(int index) {
        this.mDropDownResource = index;
    }

    public void setForeverCacheImage(boolean flag) {
        this.isForeverCacheImage = flag;
    }

    public void setViewBinder(SubViewBinder subViewBinder) {
        this.mViewBinder = subViewBinder;
    }

    public SimpleBeanAdapter(Context context, List<?> list, int index, String[] strArr, int[] iArr, JDDisplayImageOptions jDDisplayImageOptions) {
        this(context, list, index, strArr, iArr);
        this.mDisplayImageOptions = jDDisplayImageOptions;
    }
}
