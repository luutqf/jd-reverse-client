package com.jingdong.common.utils;

import android.os.Handler;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.Gallery;
import android.widget.GridView;
import android.widget.ListView;
import android.widget.TextView;
import com.jingdong.common.entity.Product;
import com.jingdong.common.frame.IDestroyListener;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.jdsdk.network.toolbox.HttpRequest;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.sdk.oklog.OKLog;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/FastjsonNextPageLoader.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（63 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>onScroll</code></td><td>4</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onScrollStateChanged</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onItemSelected</code></td><td>4</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onNothingSelected</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>checkLast</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>onScrollFling</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>onScrollIdle</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>onScrollLast</code></td><td>0</td></tr>
 * <tr><td>9</td><td>private</td><td><code>applyLoadedShow</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>loadedShow</code></td><td>0</td></tr>
 * <tr><td>11</td><td>private</td><td><code>loadingLock</code></td><td>0</td></tr>
 * <tr><td>12</td><td>private</td><td><code>loadingUnLock</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>showNextPage</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>onTouch</code></td><td>2</td></tr>
 * <tr><td>15</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>tryShowNextPage</code></td><td>0</td></tr>
 * <tr><td>17</td><td>protected</td><td><code>createAdapter</code></td><td>3</td></tr>
 * <tr><td>18</td><td>public</td><td><code>forceNotifyDataSetChanged</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>getAllProductList</code></td><td>0</td></tr>
 * <tr><td>20</td><td>public</td><td><code>getHost</code></td><td>0</td></tr>
 * <tr><td>21</td><td>public</td><td><code>getNextItemList</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>getNoDataView</code></td><td>0</td></tr>
 * <tr><td>23</td><td>public</td><td><code>getPageNum</code></td><td>0</td></tr>
 * <tr><td>24</td><td>public</td><td><code>getPageSize</code></td><td>0</td></tr>
 * <tr><td>25</td><td>public</td><td><code>getParams</code></td><td>0</td></tr>
 * <tr><td>26</td><td>public</td><td><code>getProductItemAt</code></td><td>1</td></tr>
 * <tr><td>27</td><td>public</td><td><code>getTotalCount</code></td><td>0</td></tr>
 * <tr><td>28</td><td>protected</td><td><code>handleHttpSetttingBeforeLoading</code></td><td>1</td></tr>
 * <tr><td>29</td><td>protected</td><td><code>handleParamsBeforeLoading</code></td><td>0</td></tr>
 * <tr><td>30</td><td>public</td><td><code>isLoadedLastPage</code></td><td>0</td></tr>
 * <tr><td>31</td><td>public</td><td><code>isNeedFooterView</code></td><td>0</td></tr>
 * <tr><td>32</td><td>public</td><td><code>isPaging</code></td><td>0</td></tr>
 * <tr><td>33</td><td>protected</td><td><code>judgeIsLastPage</code></td><td>1</td></tr>
 * <tr><td>34</td><td>protected</td><td><code>loading</code></td><td>0</td></tr>
 * <tr><td>35</td><td>public</td><td><code>modifyData</code></td><td>1</td></tr>
 * <tr><td>36</td><td>public</td><td><code>notifyDataSetChanged</code></td><td>0</td></tr>
 * <tr><td>37</td><td>public</td><td><code>onDestroy</code></td><td>0</td></tr>
 * <tr><td>38</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>39</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>40</td><td>public</td><td><code>onProgress</code></td><td>2</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 23 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public abstract class FastjsonNextPageLoader implements HttpGroup.OnAllListener, IDestroyListener {
    private static final String TAG = "FastjsonNextPageLoader";
    private final Boolean TRUE;
    private MySimpleAdapter adapter;
    protected AdapterView adapterView;
    protected Integer colSize;
    private boolean firstLoad;
    protected String functionId;
    private Handler handler;
    private boolean hasNotify;
    private String host;
    protected HttpGroup httpGroup;
    protected boolean httpNotifyUser;
    private boolean isEffect;
    private boolean isFinishing;
    private boolean isFling;
    private boolean isHolding;
    private boolean isLoading;
    private boolean isNeedNoDateView;
    protected boolean isPaging;
    private boolean isPreloading;
    private JdOnTouchListener jdOnTouchListener;
    private boolean loadedLastPage;
    private HashMap<Integer, Boolean> loadedMap;
    private boolean loadedShow;
    private boolean loading;
    private View loadingView;
    private long localFileCacheTime;
    private AbsListView.OnScrollListener mCallbackScrollListener;
    private IMyActivity myActivity;
    private boolean needFooterView;
    private ArrayList<?> nextItemList;
    protected String noDataHint;
    private TextView noDataView;
    protected Integer pageNum;
    protected String pageNumParamKey;
    protected Integer pageSize;
    protected String pageSizeParamKey;
    protected JSONObject params;
    HttpRequest request;
    protected ArrayList<Object> showItemList;
    private Long totalCount;
    protected Integer totalPage;

    private class BaseListener implements AbsListView.OnScrollListener {
        private BaseListener() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int index, int index12, int index13) {
            if (FastjsonNextPageLoader.this.mCallbackScrollListener != null) {
                FastjsonNextPageLoader.this.mCallbackScrollListener.onScroll(absListView, index, index12, index13);
            }
            FastjsonNextPageLoader.this.onScroll(absListView, index, index12, index13);
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int index) {
            if (FastjsonNextPageLoader.this.mCallbackScrollListener != null) {
                FastjsonNextPageLoader.this.mCallbackScrollListener.onScrollStateChanged(absListView, index);
            }
            FastjsonNextPageLoader.this.onScrollStateChanged(absListView, index);
        }
    }

    class GalleryListener implements AdapterView.OnItemSelectedListener {
        GalleryListener() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int index, long value) {
            ArrayList<Object> arrayList = FastjsonNextPageLoader.this.showItemList;
            if (arrayList == null || arrayList.size() - 1 != index || FastjsonNextPageLoader.this.isFinishing || FastjsonNextPageLoader.this.isLoadedLastPage()) {
                return;
            }
            FastjsonNextPageLoader.this.tryShowNextPage();
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    public interface ModifyDataRunnable {
        void modifyData(ArrayList<Object> arrayList);
    }

    private abstract class OnScrollLastListener extends BaseListener {
        private int firstVisibleItem;
        private int totalItemCount;
        private int visibleItemCount;

        private OnScrollLastListener() {
            super();
        }

        public void checkLast() {
            if (this.firstVisibleItem + this.visibleItemCount == this.totalItemCount) {
                onScrollLast();
            }
        }

        @Override // com.jingdong.common.utils.FastjsonNextPageLoader.BaseListener, android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int index, int index12, int index13) {
            this.firstVisibleItem = index;
            this.visibleItemCount = index12;
            this.totalItemCount = index13;
            FastjsonNextPageLoader.this.setSelection(index);
            super.onScroll(absListView, index, index12, index13);
        }

        public abstract void onScrollFling();

        public abstract void onScrollIdle();

        public abstract void onScrollLast();

        @Override // com.jingdong.common.utils.FastjsonNextPageLoader.BaseListener, android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int index) {
            if (index == 0) {
                onScrollIdle();
            } else if (index == 2) {
                onScrollFling();
            }
            super.onScrollStateChanged(absListView, index);
        }
    }

    public FastjsonNextPageLoader(IMyActivity iMyActivity, AdapterView adapterView, View view, String text2) {
        this.showItemList = new ArrayList<>();
        this.loading = false;
        this.nextItemList = null;
        this.loadedShow = false;
        this.loadedLastPage = false;
        this.firstLoad = true;
        this.isEffect = true;
        this.isHolding = false;
        this.isFling = false;
        this.isPaging = true;
        this.pageNumParamKey = "page";
        this.pageSizeParamKey = "pagesize";
        this.pageNum = 1;
        this.pageSize = 10;
        this.colSize = 1;
        this.httpNotifyUser = true;
        this.needFooterView = false;
        this.totalCount = null;
        this.mCallbackScrollListener = null;
        this.isNeedNoDateView = true;
        this.loadedMap = new HashMap<>();
        this.TRUE = new Boolean(true);
        this.isLoading = false;
        this.myActivity = iMyActivity;
        this.handler = iMyActivity.getHandler();
        iMyActivity.addDestroyListener(this);
        this.httpGroup = this.myActivity.getHttpGroupaAsynPool();
        this.adapterView = adapterView;
        this.loadingView = view;
        this.functionId = text2;
        this.isPreloading = true;
    }

    private void applyLoadedShow() {
        this.loadedShow = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean loadedShow() {
        if (!this.loadedShow) {
            return false;
        }
        this.loadedShow = false;
        return true;
    }

    private synchronized boolean loadingLock() {
        if (this.loading) {
            return false;
        }
        this.loading = true;
        return true;
    }

    private synchronized void loadingUnLock() {
        this.loading = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x009f  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b0  */
    public void showNextPage(ArrayList<?> arrayList) {
        TextView textView;
        String text2;
        MySimpleAdapter mySimpleAdapter;
        View view;
        AbsListView absListView;
        View view2;
        this.nextItemList = null;
        this.showItemList.addAll(arrayList);
        if (OKLog.D) {
            System.out.println("showItemList size = " + this.showItemList.size());
        }
        boolean flag = this.isNeedNoDateView;
        String text22 = com.jingdong.jdsdk.res.StringUtil.no_data;
        if (!flag || this.showItemList.size() >= 1) {
            textView = (TextView) this.adapterView.findViewWithTag(new String("nodataview"));
            text2 = this.noDataHint;
            if (text2 != null) {
                text22 = text2;
            }
            if (textView != null && textView.getText().equals(text22)) {
                ((ListView) this.adapterView).removeHeaderView(textView);
            }
        } else {
            AdapterView adapterView = this.adapterView;
            if (adapterView instanceof ListView) {
                TextView textView2 = (TextView) adapterView.findViewWithTag(new String("nodataview"));
                this.noDataView = textView2;
                if (textView2 == null) {
                    TextView textView3 = new TextView(this.myActivity.getThisActivity());
                    this.noDataView = textView3;
                    textView3.setGravity(17);
                    String text3 = this.noDataHint;
                    if (text3 != null) {
                        this.noDataView.setText(text3);
                    } else {
                        this.noDataView.setText(com.jingdong.jdsdk.res.StringUtil.no_data);
                    }
                    this.noDataView.setTextSize(17.0f);
                    this.noDataView.setPadding(0, 20, 0, 20);
                    this.noDataView.setTag(new String("nodataview"));
                    try {
                        ((ListView) this.adapterView).addHeaderView(this.noDataView, com.jingdong.jdsdk.res.StringUtil.no_data, false);
                    } catch (Exception error11) {
                        if (OKLog.E) {
                            OKLog.e(TAG, error11);
                        }
                    }
                }
            } else {
                textView = (TextView) this.adapterView.findViewWithTag(new String("nodataview"));
                text2 = this.noDataHint;
                if (text2 != null) {
                    text22 = text2;
                }
                if (textView != null) {
                    ((ListView) this.adapterView).removeHeaderView(textView);
                }
            }
        }
        if (judgeIsLastPage(arrayList)) {
            this.loadedLastPage = true;
            AdapterView adapterView2 = this.adapterView;
            if (adapterView2 instanceof ListView) {
                ((ListView) adapterView2).setOnScrollListener(new BaseListener());
            }
        } else {
            if (OKLog.D) {
                System.err.println("showNextPage() isPreloading " + this.isPreloading);
            }
            this.pageNum = Integer.valueOf(this.pageNum.intValue() + 1);
            loading();
        }
        MySimpleAdapter mySimpleAdapter2 = this.adapter;
        if (mySimpleAdapter2 == null) {
            MySimpleAdapter mySimpleAdapterCreateAdapter = createAdapter(this.myActivity, this.adapterView, this.showItemList);
            this.adapter = mySimpleAdapterCreateAdapter;
            mySimpleAdapterCreateAdapter.setNextPageLoader(this);
            final OnScrollLastListener onScrollLastListener = new OnScrollLastListener() { // from class: com.jingdong.common.utils.FastjsonNextPageLoader.1
                @Override // com.jingdong.common.utils.FastjsonNextPageLoader.OnScrollLastListener
                public void onScrollFling() {
                    FastjsonNextPageLoader.this.isFling = true;
                }

                @Override // com.jingdong.common.utils.FastjsonNextPageLoader.OnScrollLastListener
                public void onScrollIdle() {
                    FastjsonNextPageLoader.this.isHolding = false;
                    FastjsonNextPageLoader.this.isFling = false;
                    if (FastjsonNextPageLoader.this.isFinishing) {
                        return;
                    }
                    if (FastjsonNextPageLoader.this.hasNotify) {
                        FastjsonNextPageLoader.this.hasNotify = false;
                        if (FastjsonNextPageLoader.this.adapter != null) {
                            FastjsonNextPageLoader.this.adapter.notifyDataSetChanged();
                        }
                    }
                    checkLast();
                }

                @Override // com.jingdong.common.utils.FastjsonNextPageLoader.OnScrollLastListener
                public void onScrollLast() {
                    if (FastjsonNextPageLoader.this.isFinishing || FastjsonNextPageLoader.this.isLoadedLastPage()) {
                        return;
                    }
                    FastjsonNextPageLoader.this.tryShowNextPage();
                }
            };
            this.adapterView.setOnTouchListener(new View.OnTouchListener() { // from class: com.jingdong.common.utils.FastjsonNextPageLoader.2
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view3, MotionEvent motionEvent) {
                    if (FastjsonNextPageLoader.this.jdOnTouchListener != null) {
                        FastjsonNextPageLoader.this.jdOnTouchListener.onTouch(view3, motionEvent);
                    }
                    int action = motionEvent.getAction();
                    if (action == 0) {
                        FastjsonNextPageLoader.this.isHolding = true;
                        return false;
                    }
                    if (action != 1 || FastjsonNextPageLoader.this.isFling) {
                        return false;
                    }
                    onScrollLastListener.onScrollIdle();
                    return false;
                }
            });
            if (OKLog.D && this.adapter != null) {
                OKLog.d(TAG, "setAdapter adpter size = " + this.adapter.getCount());
            }
            AdapterView adapterView3 = this.adapterView;
            if (adapterView3 instanceof ListView) {
                MySimpleAdapter mySimpleAdapter3 = this.adapter;
                if (mySimpleAdapter3 != null) {
                    adapterView3.setAdapter(mySimpleAdapter3.getHeaderViewListAdapter());
                    if (this.needFooterView && (view2 = this.loadingView) != null) {
                        this.adapter.addFooterView((ListView) this.adapterView, view2);
                        this.needFooterView = false;
                    }
                } else {
                    adapterView3.setAdapter(mySimpleAdapter3);
                }
                absListView = (ListView) this.adapterView;
            } else if (adapterView3 instanceof GridView) {
                adapterView3.setAdapter(this.adapter);
                absListView = (GridView) this.adapterView;
            } else if (adapterView3 instanceof Gallery) {
                adapterView3.setAdapter(this.adapter);
                ((Gallery) this.adapterView).setOnItemSelectedListener(new GalleryListener());
                this.adapterView.setOnTouchListener(new View.OnTouchListener() { // from class: com.jingdong.common.utils.FastjsonNextPageLoader.3
                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view3, MotionEvent motionEvent) {
                        return false;
                    }
                });
            } else {
                adapterView3.setAdapter(this.adapter);
            }
            absListView.setOnScrollListener(onScrollLastListener);
        } else {
            mySimpleAdapter2.notifyDataSetChanged();
        }
        loadingUnLock();
        this.handler.postDelayed(new Runnable() { // from class: com.jingdong.common.utils.FastjsonNextPageLoader.4
            @Override // java.lang.Runnable
            public void run() {
                ArrayList<Object> arrayList2;
                FastjsonNextPageLoader fastjsonNextPageLoader = FastjsonNextPageLoader.this;
                if (fastjsonNextPageLoader.adapterView == null || (arrayList2 = fastjsonNextPageLoader.showItemList) == null || arrayList2.size() > FastjsonNextPageLoader.this.adapterView.getChildCount()) {
                    return;
                }
                FastjsonNextPageLoader.this.tryShowNextPage();
            }
        }, 500L);
        if (!isLoadedLastPage() || (mySimpleAdapter = this.adapter) == null || (view = this.loadingView) == null || !(this.adapterView instanceof ListView)) {
            return;
        }
        mySimpleAdapter.removeFooterView(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void tryShowNextPage() {
        if (this.loadedLastPage) {
            if (OKLog.D) {
                OKLog.v(TAG, "loadedLast Page " + this.loadedLastPage);
            }
            return;
        }
        if (this.nextItemList == null) {
            if (OKLog.D) {
                OKLog.v(TAG, "nextItemList == null isPreloading " + this.isPreloading);
            }
            applyLoadedShow();
            if (!loadingLock()) {
                return;
            }
            if (OKLog.V) {
                OKLog.v(TAG, "isPreloading = " + this.isPreloading);
            }
            if (this.isPreloading) {
                loading();
            }
        } else {
            if (OKLog.D) {
                OKLog.d("Temp", "show do -->> ");
                System.err.println("showNextPage(nextItemList)");
            }
            showNextPage(this.nextItemList);
        }
    }

    public boolean checkLast() {
        AdapterView adapterView = this.adapterView;
        if (adapterView != null && adapterView.getLastVisiblePosition() == this.adapterView.getCount() - 1) {
            if (this.isFinishing) {
                return this.loadedLastPage;
            }
            if (!isLoadedLastPage()) {
                tryShowNextPage();
            }
        }
        return this.loadedLastPage;
    }

    protected abstract MySimpleAdapter createAdapter(IMyActivity iMyActivity, AdapterView adapterView, ArrayList<?> arrayList);

    public void forceNotifyDataSetChanged() {
        MySimpleAdapter mySimpleAdapter = this.adapter;
        if (mySimpleAdapter != null) {
            mySimpleAdapter.notifyDataSetChanged();
        }
    }

    public ArrayList<?> getAllProductList() {
        return this.showItemList;
    }

    public String getHost() {
        return this.host;
    }

    public ArrayList<?> getNextItemList() {
        return this.nextItemList;
    }

    public TextView getNoDataView() {
        return this.noDataView;
    }

    public Integer getPageNum() {
        return this.pageNum;
    }

    public Integer getPageSize() {
        return this.pageSize;
    }

    public JSONObject getParams() {
        JSONObject json2 = this.params;
        if (json2 != null) {
            return json2;
        }
        JSONObject json22 = new JSONObject();
        this.params = json22;
        return json22;
    }

    public Product getProductItemAt(int index) {
        return (Product) this.adapter.getItem(index);
    }

    public Long getTotalCount() {
        return this.totalCount;
    }

    protected void handleHttpSetttingBeforeLoading(HttpSetting httpSetting) {
    }

    protected void handleParamsBeforeLoading() {
        try {
            getParams().put(this.pageNumParamKey, "" + this.pageNum);
            getParams().put(this.pageSizeParamKey, "" + this.pageSize);
        } catch (JSONException error11) {
            if (OKLog.E) {
                OKLog.e(TAG, error11);
            }
        }
    }

    public boolean isLoadedLastPage() {
        return this.loadedLastPage;
    }

    public boolean isNeedFooterView() {
        return this.needFooterView;
    }

    public boolean isPaging() {
        return this.isPaging;
    }

    protected boolean judgeIsLastPage(ArrayList<?> arrayList) {
        if (arrayList.size() < this.pageSize.intValue() / this.colSize.intValue() || !this.isPaging) {
            return true;
        }
        Integer num = this.totalPage;
        return num != null && num == this.pageNum;
    }

    protected synchronized void loading() {
        try {
            if (this.isLoading) {
                return;
            }
            this.isLoading = true;
            handleParamsBeforeLoading();
            HashMap map = new HashMap();
            map.put(this.pageNumParamKey, this.pageNum);
            HttpSetting httpSetting = new HttpSetting();
            httpSetting.setFunctionId(this.functionId);
            httpSetting.setJsonParams(getParams());
            httpSetting.setListener(this);
            httpSetting.setMoreParams(map);
            httpSetting.setNotifyUser(this.httpNotifyUser);
            httpSetting.setUseFastJsonParser(true);
            handleHttpSetttingBeforeLoading(httpSetting);
            if (!TextUtils.isEmpty(getHost())) {
                httpSetting.setHost(getHost());
            }
            if (this.firstLoad && this.isEffect) {
                httpSetting.setEffect(1);
            } else {
                httpSetting.setEffect(0);
            }
            if (this.localFileCacheTime > 0) {
                httpSetting.setLocalFileCache(true);
                httpSetting.setLocalFileCacheTime(this.localFileCacheTime);
            }
            this.firstLoad = false;
            this.request = this.httpGroup.add(httpSetting);
        } catch (Throwable error2) {
            throw error2;
        }
    }

    public void modifyData(ModifyDataRunnable modifyDataRunnable) {
        if (this.isHolding || modifyDataRunnable == null) {
            return;
        }
        modifyDataRunnable.modifyData(this.showItemList);
        MySimpleAdapter mySimpleAdapter = this.adapter;
        if (mySimpleAdapter != null) {
            mySimpleAdapter.notifyDataSetChanged();
        }
    }

    public void notifyDataSetChanged() {
        if (this.isHolding) {
            this.hasNotify = true;
            return;
        }
        if (this.adapter != null) {
            try {
                if (getAllProductList() != null && getAllProductList().size() < 1) {
                    this.adapter.removeFooterView(this.loadingView);
                }
            } catch (Throwable error2) {
                if (OKLog.E) {
                    OKLog.e(TAG, error2);
                }
            }
            this.adapter.notifyDataSetChanged();
        }
    }

    @Override // com.jingdong.common.frame.IDestroyListener
    public void onDestroy() {
        this.isFinishing = true;
        this.myActivity = null;
        this.adapterView = null;
        this.adapter = null;
        this.loadingView = null;
        this.showItemList = null;
        this.nextItemList = null;
        this.httpGroup = null;
        this.params = null;
        HttpRequest httpRequest = this.request;
        if (httpRequest != null) {
            httpRequest.stop();
        }
    }

    @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
    public void onEnd(final HttpResponse httpResponse) {
        this.isLoading = false;
        if (getTotalCount() == null) {
            setTotalCount(Long.valueOf(httpResponse.getFastJsonObject().optLong("totalCount")));
            if (OKLog.D) {
                OKLog.d(TAG, "onEnd() -->> totalCount = " + getTotalCount());
            }
        }
        final ArrayList<?> list = toList(httpResponse);
        this.handler.post(new Runnable() { // from class: com.jingdong.common.utils.FastjsonNextPageLoader.5
            @Override // java.lang.Runnable
            public void run() {
                if (FastjsonNextPageLoader.this.isFinishing) {
                    return;
                }
                if (list == null) {
                    FastjsonNextPageLoader.this.showError(null);
                    return;
                }
                try {
                    Integer num = (Integer) httpResponse.getMoreParams().get(FastjsonNextPageLoader.this.pageNumParamKey);
                    synchronized (FastjsonNextPageLoader.this.loadedMap) {
                        try {
                            if (FastjsonNextPageLoader.this.TRUE == FastjsonNextPageLoader.this.loadedMap.get(num)) {
                                return;
                            }
                            FastjsonNextPageLoader.this.loadedMap.put(num, FastjsonNextPageLoader.this.TRUE);
                            FastjsonNextPageLoader.this.nextItemList = list;
                            if (FastjsonNextPageLoader.this.loadedShow()) {
                                if (OKLog.D) {
                                    OKLog.d("Temp", "show now -->> ");
                                    System.err.println("showNextPage(itemList)");
                                }
                                FastjsonNextPageLoader.this.showNextPage(list);
                            }
                        } catch (Throwable error2) {
                            throw error2;
                        }
                    }
                } catch (Exception error11) {
                    if (OKLog.E) {
                        OKLog.e(FastjsonNextPageLoader.TAG, error11);
                    }
                }
            }
        });
    }

    @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
    public void onError(HttpError httpError) {
        this.isLoading = false;
        loadingUnLock();
        if (this.showItemList == null) {
            return;
        }
        if (getTotalCount() == null || getTotalCount().longValue() != this.showItemList.size()) {
            IMyActivity iMyActivity = this.myActivity;
            if (iMyActivity != null) {
                iMyActivity.post(new Runnable() { // from class: com.jingdong.common.utils.FastjsonNextPageLoader.6
                    @Override // java.lang.Runnable
                    public void run() {
                        if (FastjsonNextPageLoader.this.adapter != null) {
                            FastjsonNextPageLoader.this.adapter.removeFooterView(FastjsonNextPageLoader.this.loadingView);
                        }
                        FastjsonNextPageLoader.this.needFooterView = true;
                    }
                });
            }
            showError(httpError);
        }
    }

    @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnProgressListener
    public void onProgress(int index, int index12) {
    }

    protected void onScroll(AbsListView absListView, int index, int index12, int index13) {
    }

    protected void onScrollStateChanged(AbsListView absListView, int index) {
    }

    @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnStartListener
    public void onStart() {
    }

    public void pause() {
        MySimpleAdapter mySimpleAdapter = this.adapter;
        if (mySimpleAdapter != null) {
            mySimpleAdapter.onPause();
        }
    }

    public void setAdapterView(AdapterView adapterView) {
        AdapterView adapterView2 = this.adapterView;
        if (adapterView2 == adapterView) {
            return;
        }
        adapterView2.setVisibility(8);
        this.adapter = null;
        this.adapterView = adapterView;
        if (adapterView != null) {
            adapterView.setVisibility(0);
            this.isPreloading = false;
            showPageOne();
        }
        if (OKLog.D) {
            System.out.println("adapterView is null " + this.adapterView);
        }
    }

    public void setColSize(int index) {
        this.colSize = Integer.valueOf(index);
    }

    public void setEffect(boolean flag) {
        this.isEffect = flag;
    }

    public void setHost(String text2) {
        this.host = text2;
    }

    public void setHttpNotifyUser(boolean flag) {
        this.httpNotifyUser = flag;
    }

    public void setJdOntouchListener(JdOnTouchListener jdOnTouchListener) {
        this.jdOnTouchListener = jdOnTouchListener;
    }

    public void setNeedFooterView(boolean flag) {
        this.needFooterView = flag;
    }

    public void setNeedNoDateView(boolean flag) {
        this.isNeedNoDateView = flag;
    }

    public void setPageNumParamKey(String text2) {
        this.pageNumParamKey = text2;
    }

    public void setPageSize(int index) {
        this.pageSize = Integer.valueOf(index);
    }

    public void setPageSizeParamKey(String text2) {
        this.pageSizeParamKey = text2;
    }

    public void setPaging(boolean flag) {
        this.isPaging = flag;
    }

    public void setScrollListenerCallback(AbsListView.OnScrollListener onScrollListener) {
        this.mCallbackScrollListener = onScrollListener;
    }

    public abstract void setSelection(int index);

    public void setTotalCount(Long l11) {
        this.totalCount = l11;
    }

    public void setTotalPage(int index) {
        this.totalPage = Integer.valueOf(index);
    }

    protected void showError() {
    }

    public void showPageOne() {
        showPageOne(false);
    }

    protected abstract ArrayList<?> toList(HttpResponse httpResponse);

    public FastjsonNextPageLoader(IMyActivity iMyActivity, AdapterView adapterView, View view, String text2, JSONObject json2) {
        this(iMyActivity, adapterView, view, text2);
        this.params = json2;
        this.isPreloading = true;
    }

    protected void showError(HttpError httpError) {
        showError();
    }

    public void showPageOne(boolean flag) {
        this.needFooterView = flag;
        this.loadedMap.clear();
        applyLoadedShow();
        tryShowNextPage();
    }

    public FastjsonNextPageLoader(IMyActivity iMyActivity, AdapterView adapterView, View view, String text2, JSONObject json2, String text22) {
        this(iMyActivity, adapterView, view, text2, json2);
        this.noDataHint = text22;
        this.isPreloading = true;
    }

    public FastjsonNextPageLoader(IMyActivity iMyActivity, AdapterView adapterView, View view, String text2, JSONObject json2, String text22, long value) {
        this(iMyActivity, adapterView, view, text2, json2, text22);
        this.localFileCacheTime = value;
    }
}
