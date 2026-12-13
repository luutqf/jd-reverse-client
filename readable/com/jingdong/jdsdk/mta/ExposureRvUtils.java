package com.jingdong.jdsdk.mta;

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.jingdong.pdj.libcore.utils.HourlyGoAddressHelper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * 逆向注释：`com/jingdong/jdsdk/mta/ExposureRvUtils.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`EXPOSURE`、`HIDE`、`REPEAT_MODE`、`SINGLE_MODE`、`durationTime`、`endTime`、`pos`、`startTime`、`exposureDurationTime`、`exposureTime`、`hideTime`、`type`。
 *
 * <h3>成员方法（37 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>compare</code></td><td>2</td></tr>
 * <tr><td>3</td><td>private</td><td><code>clearData</code></td><td>0</td></tr>
 * <tr><td>4</td><td>private</td><td><code>getCompleteList</code></td><td>0</td></tr>
 * <tr><td>5</td><td>private</td><td><code>getFirstLastPosArray</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getHalfExposureHideList</code></td><td>0</td></tr>
 * <tr><td>7</td><td>private</td><td><code>getInitList</code></td><td>0</td></tr>
 * <tr><td>8</td><td>private</td><td><code>getMaxPercentList</code></td><td>0</td></tr>
 * <tr><td>9</td><td>private</td><td><code>getRepeatModeList</code></td><td>0</td></tr>
 * <tr><td>10</td><td>private</td><td><code>getScrollList</code></td><td>0</td></tr>
 * <tr><td>11</td><td>private</td><td><code>getScrollTimeDistanceSpeed</code></td><td>2</td></tr>
 * <tr><td>12</td><td>private</td><td><code>getSingleModeList</code></td><td>0</td></tr>
 * <tr><td>13</td><td>private</td><td><code>getVisiblePixel</code></td><td>1</td></tr>
 * <tr><td>14</td><td>private</td><td><code>insert</code></td><td>1</td></tr>
 * <tr><td>15</td><td>private</td><td><code>notifyInserted</code></td><td>0</td></tr>
 * <tr><td>16</td><td>private</td><td><code>notifyRemoved</code></td><td>0</td></tr>
 * <tr><td>17</td><td>private</td><td><code>remove</code></td><td>1</td></tr>
 * <tr><td>18</td><td>private</td><td><code>setScrollDistanceValue</code></td><td>2</td></tr>
 * <tr><td>19</td><td>public</td><td><code>end</code></td><td>0</td></tr>
 * <tr><td>20</td><td>protected</td><td><code>getPercent</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>getRvToScreenTopBottomDistance</code></td><td>1</td></tr>
 * <tr><td>22</td><td>public</td><td><code>getScrollItemDistance</code></td><td>1</td></tr>
 * <tr><td>23</td><td>protected</td><td><code>isCompleteVisible</code></td><td>1</td></tr>
 * <tr><td>24</td><td>protected</td><td><code>isHalfPercentVisible</code></td><td>1</td></tr>
 * <tr><td>25</td><td>protected</td><td><code>isPercentVisible</code></td><td>2</td></tr>
 * <tr><td>26</td><td>protected</td><td><code>isVisible</code></td><td>1</td></tr>
 * <tr><td>27</td><td>public</td><td><code>listen</code></td><td>0</td></tr>
 * <tr><td>28</td><td>public</td><td><code>listenScrollParam</code></td><td>2</td></tr>
 * <tr><td>29</td><td>public</td><td><code>reStart</code></td><td>0</td></tr>
 * <tr><td>30</td><td>public</td><td><code>setBorder</code></td><td>4</td></tr>
 * <tr><td>31</td><td>public</td><td><code>setCompleteVisibleListener</code></td><td>1</td></tr>
 * <tr><td>32</td><td>public</td><td><code>setExposureStateListener</code></td><td>4</td></tr>
 * <tr><td>33</td><td>public</td><td><code>setMaxPercentListener</code></td><td>1</td></tr>
 * <tr><td>34</td><td>public</td><td><code>setScrollParamListener</code></td><td>1</td></tr>
 * <tr><td>35</td><td>private</td><td><code>insert</code></td><td>1</td></tr>
 * <tr><td>36</td><td>private</td><td><code>remove</code></td><td>1</td></tr>
 * <tr><td>37</td><td>public</td><td><code>listenScrollParam</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ExposureRvUtils {
    private static final float BOTTOM = 1.0f;
    public static final String EXPOSURE = "exposure";
    public static final String HIDE = "hide";
    private static final float LEFT = 3.0f;
    public static final int REPEAT_MODE = 1;
    private static final float RIGHT = 4.0f;
    public static final int SINGLE_MODE = 0;
    private static final float TOP = 2.0f;
    private int mBorderBottom;
    private int mBorderLeft;
    private int mBorderRight;
    private int mBorderTop;
    private final Map<Integer, CompleteItemBean> mCompleteMap;
    private CompleteVisibleListener mCompleteVisibleListener;
    private long mEndScrollTime;
    private int mExposureMode;
    private ExposureStateListener mExposureStateListener;
    private final Map<Integer, ItemExposureStateBean> mExposureStateMap;
    private final CopyOnWriteArrayList<ItemExposureHideBean> mInstantList;
    private long mLastListenTime;
    protected int mLayoutDirection;
    private MaxPercentListener mMaxPercentListener;
    private final Map<Integer, Double> mPercentMap;
    protected RecyclerView mRecyclerView;
    private float mScrollDirection;
    private float mScrollDistance;
    private float mScrollDistanceX;
    private float mScrollDistanceY;
    private ScrollParamListener mScrollParamListener;
    private long mStartScrollTime;
    private final CopyOnWriteArrayList<Integer> mVisiblePosList;

    @Keep
    public static class CompleteItemBean {
        public long durationTime;
        public long endTime;
        public int pos;
        public long startTime;
    }

    @Keep
    public interface CompleteVisibleListener {
        void callBack(int index, long value, long value12, long value13);
    }

    @Keep
    public interface ExposureStateListener {
        void onExposure(int index, long value);

        void onHide(int index, long value, long value12, long value13);
    }

    @Keep
    public static class ItemExposureHideBean {
        public long exposureDurationTime;
        public long exposureTime;
        public long hideTime;
        public int pos;
        public String type;
    }

    @Keep
    public static class ItemExposureStateBean {
        long exposureTime = 0;
        long hideTime = 0;
        int pos;
    }

    @Keep
    public static class ItemScrollBean {
        int distance;
        int pos;
    }

    @Keep
    public interface MaxPercentListener {
        void callBack(int index, double d11);
    }

    @Keep
    public interface ScrollParamListener {
        void onFinish(long value, long value12, long value13, float floatValue11, float floatValue12, float floatValue13);
    }

    class Base64Codec implements Runnable {
        Base64Codec() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ExposureRvUtils.this.getHalfExposureHideList();
        }
    }

    class MtaSessionTracker implements Comparator<Integer> {
        MtaSessionTracker() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: Base64Codec, reason: merged with bridge method [inline-methods] */
        public int compare(Integer num, Integer num2) {
            return num2.intValue() - num.intValue();
        }
    }

    class MtaInfoProvider implements Runnable {
        MtaInfoProvider() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ExposureRvUtils.this.getHalfExposureHideList();
        }
    }

    public ExposureRvUtils() {
        this.mLastListenTime = 0L;
        this.mExposureStateMap = new ConcurrentHashMap();
        this.mCompleteMap = new ConcurrentHashMap();
        this.mPercentMap = new ConcurrentHashMap();
        this.mStartScrollTime = 0L;
        this.mEndScrollTime = 0L;
        this.mScrollDistance = 0.0f;
        this.mScrollDistanceX = 0.0f;
        this.mScrollDistanceY = 0.0f;
        this.mExposureMode = 1;
        this.mLayoutDirection = 1;
        this.mScrollDirection = 0.0f;
        this.mBorderTop = 0;
        this.mBorderBottom = 0;
        this.mBorderLeft = 0;
        this.mBorderRight = 0;
        this.mVisiblePosList = new CopyOnWriteArrayList<>();
        this.mInstantList = new CopyOnWriteArrayList<>();
    }

    private void clearData() {
        this.mExposureStateMap.clear();
        this.mInstantList.clear();
        this.mCompleteMap.clear();
        this.mPercentMap.clear();
    }

    private void getCompleteList() {
        if (this.mCompleteVisibleListener == null) {
            return;
        }
        for (Integer num : this.mVisiblePosList) {
            int iIntValue = num.intValue();
            try {
                if (!this.mCompleteMap.containsKey(num) && isCompleteVisible(iIntValue)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    CompleteItemBean completeItemBean = new CompleteItemBean();
                    completeItemBean.pos = iIntValue;
                    completeItemBean.startTime = jCurrentTimeMillis;
                    this.mCompleteMap.put(num, completeItemBean);
                }
            } catch (Throwable unused) {
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        HashMap map = new HashMap(this.mCompleteMap);
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Integer num2 = (Integer) ((Map.Entry) it.next()).getKey();
            int iIntValue2 = num2.intValue();
            try {
                if (!isCompleteVisible(iIntValue2)) {
                    this.mCompleteMap.remove(num2);
                    CompleteItemBean completeItemBean2 = (CompleteItemBean) map.get(num2);
                    if (completeItemBean2 != null) {
                        CompleteVisibleListener completeVisibleListener = this.mCompleteVisibleListener;
                        long value = completeItemBean2.startTime;
                        completeVisibleListener.callBack(iIntValue2, value, jCurrentTimeMillis2, jCurrentTimeMillis2 - value);
                    }
                }
            } catch (Throwable unused2) {
            }
        }
    }

    private int[] getFirstLastPosArray(RecyclerView.LayoutManager layoutManager) {
        int iMax;
        int iFindFirstVisibleItemPosition;
        if (this.mRecyclerView == null) {
            return null;
        }
        this.mVisiblePosList.clear();
        int[] iArr = new int[2];
        if (layoutManager == null) {
            return iArr;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            iMax = linearLayoutManager.findLastVisibleItemPosition();
            for (int index = iFindFirstVisibleItemPosition; index <= iMax; index++) {
                if (isVisible(index)) {
                    this.mVisiblePosList.add(Integer.valueOf(index));
                }
            }
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            int[] iArrFindFirstVisibleItemPositions = staggeredGridLayoutManager.findFirstVisibleItemPositions(null);
            int iMin = Math.min(iArrFindFirstVisibleItemPositions[0], iArrFindFirstVisibleItemPositions[iArrFindFirstVisibleItemPositions.length - 1]);
            int[] iArrFindLastVisibleItemPositions = staggeredGridLayoutManager.findLastVisibleItemPositions(null);
            iMax = Math.max(iArrFindLastVisibleItemPositions[0], iArrFindLastVisibleItemPositions[iArrFindLastVisibleItemPositions.length - 1]);
            for (int index12 = iMin; index12 <= iMax; index12++) {
                if (isVisible(index12)) {
                    this.mVisiblePosList.add(Integer.valueOf(index12));
                }
            }
            iFindFirstVisibleItemPosition = iMin;
        } else {
            iMax = 0;
            iFindFirstVisibleItemPosition = 0;
        }
        iArr[0] = iFindFirstVisibleItemPosition;
        iArr[1] = iMax;
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getHalfExposureHideList() {
        CopyOnWriteArrayList<ItemExposureHideBean> copyOnWriteArrayList;
        List<ItemExposureHideBean> scrollList;
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null || recyclerView.getLayoutManager() == null) {
            return;
        }
        getFirstLastPosArray(this.mRecyclerView.getLayoutManager());
        if (this.mExposureStateMap.size() == 0) {
            copyOnWriteArrayList = this.mInstantList;
            scrollList = getInitList();
        } else {
            copyOnWriteArrayList = this.mInstantList;
            scrollList = getScrollList();
        }
        copyOnWriteArrayList.addAll(scrollList);
        getCompleteList();
        getMaxPercentList();
        for (ItemExposureHideBean itemExposureHideBean : new ArrayList(this.mInstantList)) {
            try {
                if (!"exposure".equals(itemExposureHideBean.type)) {
                    this.mInstantList.remove(itemExposureHideBean);
                    ExposureStateListener exposureStateListener = this.mExposureStateListener;
                    if (exposureStateListener != null) {
                        exposureStateListener.onHide(itemExposureHideBean.pos, itemExposureHideBean.exposureTime, itemExposureHideBean.hideTime, itemExposureHideBean.exposureDurationTime);
                    }
                } else if (isHalfPercentVisible(this.mRecyclerView.getLayoutManager().findViewByPosition(itemExposureHideBean.pos))) {
                    this.mInstantList.remove(itemExposureHideBean);
                    ExposureStateListener exposureStateListener2 = this.mExposureStateListener;
                    if (exposureStateListener2 != null) {
                        exposureStateListener2.onExposure(itemExposureHideBean.pos, itemExposureHideBean.exposureTime);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    private List<ItemExposureHideBean> getInitList() {
        ArrayList arrayList = new ArrayList();
        for (Integer num : this.mVisiblePosList) {
            int iIntValue = num.intValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            ItemExposureStateBean itemExposureStateBean = new ItemExposureStateBean();
            itemExposureStateBean.pos = iIntValue;
            itemExposureStateBean.exposureTime = jCurrentTimeMillis;
            this.mExposureStateMap.put(num, itemExposureStateBean);
            ItemExposureHideBean itemExposureHideBean = new ItemExposureHideBean();
            itemExposureHideBean.type = "exposure";
            itemExposureHideBean.pos = iIntValue;
            itemExposureHideBean.exposureTime = jCurrentTimeMillis;
            arrayList.add(itemExposureHideBean);
        }
        return arrayList;
    }

    private void getMaxPercentList() {
        RecyclerView recyclerView;
        if (this.mMaxPercentListener == null || (recyclerView = this.mRecyclerView) == null || recyclerView.getLayoutManager() == null) {
            return;
        }
        for (Integer num : this.mVisiblePosList) {
            int iIntValue = num.intValue();
            try {
                if (this.mPercentMap.containsKey(num)) {
                    double percent = getPercent(iIntValue);
                    if (percent > this.mPercentMap.get(num).doubleValue()) {
                        this.mPercentMap.put(num, Double.valueOf(percent));
                    }
                } else {
                    this.mPercentMap.put(num, Double.valueOf(getPercent(iIntValue)));
                }
            } catch (Throwable unused) {
            }
        }
        for (Map.Entry entry : new HashMap(this.mPercentMap).entrySet()) {
            Integer num2 = (Integer) entry.getKey();
            int iIntValue2 = num2.intValue();
            try {
                if (!isVisible(iIntValue2)) {
                    this.mPercentMap.remove(num2);
                    this.mMaxPercentListener.callBack(iIntValue2, ((Double) entry.getValue()).doubleValue());
                }
            } catch (Throwable unused2) {
            }
        }
    }

    private List<ItemExposureHideBean> getRepeatModeList() {
        ArrayList arrayList = new ArrayList();
        for (Integer num : this.mVisiblePosList) {
            int iIntValue = num.intValue();
            try {
                if (!this.mExposureStateMap.containsKey(num) || this.mExposureStateMap.get(num).exposureTime == 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    ItemExposureStateBean itemExposureStateBean = new ItemExposureStateBean();
                    itemExposureStateBean.pos = iIntValue;
                    itemExposureStateBean.exposureTime = jCurrentTimeMillis;
                    this.mExposureStateMap.put(num, itemExposureStateBean);
                    ItemExposureHideBean itemExposureHideBean = new ItemExposureHideBean();
                    itemExposureHideBean.type = "exposure";
                    itemExposureHideBean.pos = iIntValue;
                    itemExposureHideBean.exposureTime = jCurrentTimeMillis;
                    arrayList.add(itemExposureHideBean);
                }
            } catch (Throwable unused) {
            }
        }
        for (Map.Entry<Integer, ItemExposureStateBean> entry : this.mExposureStateMap.entrySet()) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Integer key = entry.getKey();
            int iIntValue2 = key.intValue();
            long value = entry.getValue().exposureTime;
            if (!this.mVisiblePosList.contains(key)) {
                try {
                    if (this.mExposureStateMap.get(key) != null && this.mExposureStateMap.get(key).exposureTime != 0) {
                        this.mExposureStateMap.get(key).exposureTime = 0L;
                        this.mExposureStateMap.get(key).hideTime = jCurrentTimeMillis2;
                        ItemExposureHideBean itemExposureHideBean2 = new ItemExposureHideBean();
                        itemExposureHideBean2.type = "hide";
                        itemExposureHideBean2.pos = iIntValue2;
                        itemExposureHideBean2.exposureTime = value;
                        itemExposureHideBean2.hideTime = jCurrentTimeMillis2;
                        itemExposureHideBean2.exposureDurationTime = jCurrentTimeMillis2 - value;
                        arrayList.add(itemExposureHideBean2);
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        return arrayList;
    }

    private List<ItemExposureHideBean> getScrollList() {
        return this.mExposureMode == 0 ? getSingleModeList() : getRepeatModeList();
    }

    private void getScrollTimeDistanceSpeed(RecyclerView recyclerView, int index) {
        if (recyclerView == null) {
            return;
        }
        if (index == 1) {
            this.mStartScrollTime = System.currentTimeMillis();
        }
        if (index == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.mEndScrollTime = jCurrentTimeMillis;
            float floatValue11 = this.mScrollDistanceX;
            if (floatValue11 > 2.0f && this.mScrollDistanceY == 0.0f) {
                this.mScrollDirection = 4.0f;
            }
            if (floatValue11 == 0.0f && this.mScrollDistanceY > 2.0f) {
                this.mScrollDirection = 2.0f;
            }
            if (floatValue11 < -2.0f && this.mScrollDistanceY == 0.0f) {
                this.mScrollDirection = 3.0f;
            }
            if (floatValue11 == 0.0f && this.mScrollDistanceY < -2.0f) {
                this.mScrollDirection = 1.0f;
            }
            long value = jCurrentTimeMillis - this.mStartScrollTime;
            float fAbs = value != 0 ? Math.abs(this.mScrollDistance / value) : 0.0f;
            ScrollParamListener scrollParamListener = this.mScrollParamListener;
            if (scrollParamListener != null) {
                long value12 = this.mStartScrollTime;
                long value13 = this.mEndScrollTime;
                scrollParamListener.onFinish(value12, value13, value13 - value12, Math.abs(this.mScrollDistance), fAbs, this.mScrollDirection);
            }
            this.mScrollDistance = 0.0f;
            this.mScrollDistanceX = 0.0f;
            this.mScrollDistanceY = 0.0f;
            this.mStartScrollTime = 0L;
            this.mEndScrollTime = 0L;
        }
    }

    private List<ItemExposureHideBean> getSingleModeList() {
        ArrayList arrayList = new ArrayList();
        for (Integer num : this.mVisiblePosList) {
            int iIntValue = num.intValue();
            if (!this.mExposureStateMap.containsKey(num)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                ItemExposureStateBean itemExposureStateBean = new ItemExposureStateBean();
                itemExposureStateBean.pos = iIntValue;
                itemExposureStateBean.exposureTime = jCurrentTimeMillis;
                this.mExposureStateMap.put(num, itemExposureStateBean);
                ItemExposureHideBean itemExposureHideBean = new ItemExposureHideBean();
                itemExposureHideBean.type = "exposure";
                itemExposureHideBean.pos = iIntValue;
                itemExposureHideBean.exposureTime = jCurrentTimeMillis;
                arrayList.add(itemExposureHideBean);
            }
        }
        for (Map.Entry<Integer, ItemExposureStateBean> entry : this.mExposureStateMap.entrySet()) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Integer key = entry.getKey();
            int iIntValue2 = key.intValue();
            long value = entry.getValue().exposureTime;
            if (!this.mVisiblePosList.contains(key)) {
                try {
                    if (this.mExposureStateMap.get(key) != null && this.mExposureStateMap.get(key).hideTime == 0) {
                        this.mExposureStateMap.get(key).hideTime = jCurrentTimeMillis2;
                        ItemExposureHideBean itemExposureHideBean2 = new ItemExposureHideBean();
                        itemExposureHideBean2.type = "hide";
                        itemExposureHideBean2.pos = iIntValue2;
                        itemExposureHideBean2.exposureTime = value;
                        itemExposureHideBean2.hideTime = jCurrentTimeMillis2;
                        itemExposureHideBean2.exposureDurationTime = jCurrentTimeMillis2 - value;
                        arrayList.add(itemExposureHideBean2);
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return arrayList;
    }

    private double getVisiblePixel(View view) {
        int right;
        int left;
        if (this.mLayoutDirection == 1) {
            right = (this.mRecyclerView.getBottom() - this.mRecyclerView.getTop()) - this.mBorderBottom;
            if (right >= view.getBottom()) {
                right = view.getBottom();
            }
            left = this.mBorderTop >= view.getTop() ? this.mBorderTop : view.getTop();
        } else {
            right = (this.mRecyclerView.getRight() - this.mRecyclerView.getLeft()) - this.mBorderRight;
            if (right >= view.getRight()) {
                right = view.getRight();
            }
            left = this.mBorderLeft >= view.getLeft() ? this.mBorderLeft : view.getLeft();
        }
        return right - left;
    }

    @Deprecated
    private void insert(int index) {
        HashMap map = new HashMap(this.mExposureStateMap);
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Integer num = (Integer) ((Map.Entry) it.next()).getKey();
            int iIntValue = num.intValue();
            if (iIntValue >= index) {
                try {
                    ItemExposureStateBean itemExposureStateBean = (ItemExposureStateBean) map.get(num);
                    if (itemExposureStateBean != null) {
                        int index12 = iIntValue + 1;
                        itemExposureStateBean.pos = index12;
                        this.mExposureStateMap.put(Integer.valueOf(index12), itemExposureStateBean);
                    }
                } catch (Throwable unused) {
                }
            }
        }
        this.mExposureStateMap.remove(Integer.valueOf(index));
        this.mInstantList.clear();
    }

    @Deprecated
    private void notifyInserted() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null) {
            return;
        }
        recyclerView.postDelayed(new Base64Codec(), 500L);
    }

    @Deprecated
    private void notifyRemoved() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null) {
            return;
        }
        recyclerView.postDelayed(new MtaInfoProvider(), 500L);
    }

    @Deprecated
    private void remove(int index) {
        HashMap map = new HashMap(this.mExposureStateMap);
        Iterator it = map.entrySet().iterator();
        int index12 = 0;
        while (it.hasNext()) {
            Integer num = (Integer) ((Map.Entry) it.next()).getKey();
            int iIntValue = num.intValue();
            if (iIntValue > index12) {
                index12 = iIntValue;
            }
            if (iIntValue > index) {
                try {
                    ItemExposureStateBean itemExposureStateBean = (ItemExposureStateBean) map.get(num);
                    if (itemExposureStateBean != null) {
                        int index13 = iIntValue - 1;
                        itemExposureStateBean.pos = index13;
                        this.mExposureStateMap.put(Integer.valueOf(index13), itemExposureStateBean);
                    }
                } catch (Throwable unused) {
                }
            }
        }
        if (this.mInstantList.size() > 0) {
            ArrayList<ItemExposureHideBean> arrayList = new ArrayList(this.mInstantList);
            this.mInstantList.clear();
            for (ItemExposureHideBean itemExposureHideBean : arrayList) {
                itemExposureHideBean.pos--;
                this.mInstantList.add(itemExposureHideBean);
            }
        }
        this.mExposureStateMap.remove(Integer.valueOf(index12));
    }

    private void setScrollDistanceValue(int index, int index12) {
        if (index != 0) {
            float floatValue11 = this.mScrollDistance + index;
            this.mScrollDistance = floatValue11;
            this.mScrollDistanceX = floatValue11;
        }
        if (index12 != 0) {
            float floatValue12 = this.mScrollDistance + index12;
            this.mScrollDistance = floatValue12;
            this.mScrollDistanceY = floatValue12;
        }
    }

    public void end() {
        ExposureStateListener exposureStateListener;
        int index;
        long value;
        CompleteItemBean completeItemBean;
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null && recyclerView.getLayoutManager() != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            getFirstLastPosArray(this.mRecyclerView.getLayoutManager());
            for (Integer num : this.mVisiblePosList) {
                num.intValue();
                try {
                    ItemExposureStateBean itemExposureStateBean = this.mExposureStateMap.get(num);
                    if (itemExposureStateBean != null) {
                        MaxPercentListener maxPercentListener = this.mMaxPercentListener;
                        if (maxPercentListener != null) {
                            int index12 = itemExposureStateBean.pos;
                            maxPercentListener.callBack(index12, this.mPercentMap.get(Integer.valueOf(index12)).doubleValue());
                        }
                        if (this.mCompleteVisibleListener != null && isCompleteVisible(itemExposureStateBean.pos) && (completeItemBean = this.mCompleteMap.get(Integer.valueOf(itemExposureStateBean.pos))) != null) {
                            long value12 = completeItemBean.startTime;
                            this.mCompleteVisibleListener.callBack(itemExposureStateBean.pos, value12, jCurrentTimeMillis, jCurrentTimeMillis - value12);
                        }
                        if (this.mExposureMode == 1) {
                            exposureStateListener = this.mExposureStateListener;
                            if (exposureStateListener != null) {
                                index = itemExposureStateBean.pos;
                                value = itemExposureStateBean.exposureTime;
                                exposureStateListener.onHide(index, value, jCurrentTimeMillis, jCurrentTimeMillis - value);
                            }
                        } else if (itemExposureStateBean.hideTime == 0 && (exposureStateListener = this.mExposureStateListener) != null) {
                            index = itemExposureStateBean.pos;
                            value = itemExposureStateBean.exposureTime;
                            exposureStateListener.onHide(index, value, jCurrentTimeMillis, jCurrentTimeMillis - value);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
        clearData();
    }

    protected double getPercent(int index) {
        View viewFindViewByPosition;
        double visiblePixel;
        int measuredWidth;
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null || recyclerView.getLayoutManager() == null || (viewFindViewByPosition = this.mRecyclerView.getLayoutManager().findViewByPosition(index)) == null) {
            return HourlyGoAddressHelper.ADDRESS_INVALID;
        }
        Rect rect = new Rect();
        if (!viewFindViewByPosition.getGlobalVisibleRect(rect)) {
            return HourlyGoAddressHelper.ADDRESS_INVALID;
        }
        try {
            if (this.mBorderTop == 0 && this.mBorderBottom == 0 && this.mBorderLeft == 0 && this.mBorderRight == 0) {
                if (this.mLayoutDirection == 1) {
                    visiblePixel = ((double) rect.height()) * 1.0d;
                    measuredWidth = viewFindViewByPosition.getMeasuredHeight();
                } else {
                    visiblePixel = ((double) rect.width()) * 1.0d;
                    measuredWidth = viewFindViewByPosition.getMeasuredWidth();
                }
            } else if (this.mLayoutDirection == 1) {
                visiblePixel = getVisiblePixel(viewFindViewByPosition);
                measuredWidth = viewFindViewByPosition.getMeasuredHeight();
            } else {
                visiblePixel = getVisiblePixel(viewFindViewByPosition);
                measuredWidth = viewFindViewByPosition.getMeasuredWidth();
            }
            return visiblePixel / (((double) measuredWidth) * 1.0d);
        } catch (Throwable unused) {
            return HourlyGoAddressHelper.ADDRESS_INVALID;
        }
    }

    public int[] getRvToScreenTopBottomDistance(@NonNull RecyclerView recyclerView) {
        Rect rect = new Rect();
        recyclerView.getGlobalVisibleRect(rect);
        return new int[]{rect.top, rect.bottom};
    }

    public List<ItemScrollBean> getScrollItemDistance(@NonNull RecyclerView.LayoutManager layoutManager) {
        ArrayList arrayList = new ArrayList();
        int[] firstLastPosArray = getFirstLastPosArray(layoutManager);
        if (firstLastPosArray != null && firstLastPosArray.length >= 2) {
            int index = firstLastPosArray[1];
            for (int index12 = firstLastPosArray[0]; index12 <= index; index12++) {
                try {
                    View viewFindViewByPosition = layoutManager.findViewByPosition(index12);
                    if (viewFindViewByPosition != null) {
                        Rect rect = new Rect();
                        if (viewFindViewByPosition.getGlobalVisibleRect(rect)) {
                            ItemScrollBean itemScrollBean = new ItemScrollBean();
                            itemScrollBean.pos = index12;
                            itemScrollBean.distance = rect.top;
                            arrayList.add(itemScrollBean);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return arrayList;
    }

    protected boolean isCompleteVisible(int index) {
        View viewFindViewByPosition;
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null || recyclerView.getLayoutManager() == null || (viewFindViewByPosition = this.mRecyclerView.getLayoutManager().findViewByPosition(index)) == null) {
            return false;
        }
        Rect rect = new Rect();
        if (!viewFindViewByPosition.getGlobalVisibleRect(rect)) {
            return false;
        }
        if (this.mBorderTop != 0 || this.mBorderBottom != 0 || this.mBorderLeft != 0 || this.mBorderRight != 0) {
            return isPercentVisible(((double) (this.mLayoutDirection == 1 ? viewFindViewByPosition.getMeasuredHeight() : viewFindViewByPosition.getMeasuredWidth())) * 1.0d, viewFindViewByPosition);
        }
        if (this.mLayoutDirection == 1) {
            return ((double) rect.height()) >= ((double) viewFindViewByPosition.getMeasuredHeight()) * 1.0d;
        }
        return ((double) rect.width()) >= ((double) viewFindViewByPosition.getMeasuredWidth()) * 1.0d;
    }

    protected boolean isHalfPercentVisible(View view) {
        Rect rect = new Rect();
        if (view == null || this.mRecyclerView == null || !view.getGlobalVisibleRect(rect)) {
            return false;
        }
        int bottom = this.mRecyclerView.getBottom() - this.mRecyclerView.getTop();
        int right = this.mRecyclerView.getRight() - this.mRecyclerView.getLeft();
        if (this.mLayoutDirection == 1) {
            if (rect.height() >= bottom) {
                return true;
            }
        } else if (rect.width() >= right) {
            return true;
        }
        if (this.mBorderTop != 0 || this.mBorderBottom != 0 || this.mBorderLeft != 0 || this.mBorderRight != 0) {
            return isPercentVisible(((double) (this.mLayoutDirection == 1 ? view.getMeasuredHeight() : view.getMeasuredWidth())) * 0.5d, view);
        }
        if (this.mLayoutDirection == 1) {
            return ((double) rect.height()) >= ((double) view.getMeasuredHeight()) * 0.5d;
        }
        return ((double) rect.width()) >= ((double) view.getMeasuredWidth()) * 0.5d;
    }

    protected boolean isPercentVisible(double d11, View view) {
        if (this.mLayoutDirection == 1) {
            int bottom = (this.mRecyclerView.getBottom() - this.mRecyclerView.getTop()) - this.mBorderBottom;
            if (bottom >= view.getBottom()) {
                bottom = view.getBottom();
            }
            return ((double) (bottom - (this.mBorderTop >= view.getTop() ? this.mBorderTop : view.getTop()))) >= d11;
        }
        int right = (this.mRecyclerView.getRight() - this.mRecyclerView.getLeft()) - this.mBorderRight;
        if (right >= view.getRight()) {
            right = view.getRight();
        }
        return ((double) (right - (this.mBorderLeft >= view.getLeft() ? this.mBorderLeft : view.getLeft()))) >= d11;
    }

    protected boolean isVisible(int index) {
        View viewFindViewByPosition;
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null || recyclerView.getLayoutManager() == null || (viewFindViewByPosition = this.mRecyclerView.getLayoutManager().findViewByPosition(index)) == null) {
            return false;
        }
        return (this.mBorderTop == 0 && this.mBorderBottom == 0 && this.mBorderLeft == 0 && this.mBorderRight == 0) ? viewFindViewByPosition.getGlobalVisibleRect(new Rect()) : isPercentVisible(0.1d, viewFindViewByPosition);
    }

    public void listen() {
        if (System.currentTimeMillis() - this.mLastListenTime < 10) {
            return;
        }
        this.mLastListenTime = System.currentTimeMillis();
        getHalfExposureHideList();
    }

    public void listenScrollParam(int index, int index12) {
        setScrollDistanceValue(index, index12);
    }

    public void reStart() {
        clearData();
        if (this.mRecyclerView != null) {
            getHalfExposureHideList();
        }
    }

    @Deprecated
    public void setBorder(int index, int index12, int index13, int index14) {
        this.mBorderTop = index;
        this.mBorderBottom = index12;
        this.mBorderLeft = index13;
        this.mBorderRight = index14;
    }

    public void setCompleteVisibleListener(CompleteVisibleListener completeVisibleListener) {
        this.mCompleteVisibleListener = completeVisibleListener;
    }

    @Deprecated
    public void setExposureStateListener(int index, RecyclerView recyclerView, int index12, ExposureStateListener exposureStateListener) {
        this.mLayoutDirection = index;
        this.mExposureMode = index12;
        this.mRecyclerView = recyclerView;
        this.mExposureStateListener = exposureStateListener;
        getHalfExposureHideList();
    }

    public void setMaxPercentListener(MaxPercentListener maxPercentListener) {
        this.mMaxPercentListener = maxPercentListener;
    }

    public void setScrollParamListener(ScrollParamListener scrollParamListener) {
        this.mScrollParamListener = scrollParamListener;
    }

    public ExposureRvUtils(int index, @NonNull RecyclerView recyclerView, int index12, ExposureStateListener exposureStateListener) {
        this.mLastListenTime = 0L;
        this.mExposureStateMap = new ConcurrentHashMap();
        this.mCompleteMap = new ConcurrentHashMap();
        this.mPercentMap = new ConcurrentHashMap();
        this.mStartScrollTime = 0L;
        this.mEndScrollTime = 0L;
        this.mScrollDistance = 0.0f;
        this.mScrollDistanceX = 0.0f;
        this.mScrollDistanceY = 0.0f;
        this.mExposureMode = 1;
        this.mLayoutDirection = 1;
        this.mScrollDirection = 0.0f;
        this.mBorderTop = 0;
        this.mBorderBottom = 0;
        this.mBorderLeft = 0;
        this.mBorderRight = 0;
        this.mVisiblePosList = new CopyOnWriteArrayList<>();
        this.mInstantList = new CopyOnWriteArrayList<>();
        this.mLayoutDirection = index;
        this.mExposureMode = index12;
        this.mRecyclerView = recyclerView;
        this.mExposureStateListener = exposureStateListener;
    }

    @Deprecated
    private void insert(List<Integer> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator<Integer> it = list.iterator();
        int index = 0;
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (index < iIntValue) {
                index = iIntValue;
            }
        }
        HashMap map = new HashMap(this.mExposureStateMap);
        Iterator it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Integer num = (Integer) ((Map.Entry) it2.next()).getKey();
            int iIntValue2 = num.intValue();
            if (iIntValue2 >= index) {
                try {
                    ItemExposureStateBean itemExposureStateBean = (ItemExposureStateBean) map.get(num);
                    if (map.containsKey(num) && itemExposureStateBean != null) {
                        itemExposureStateBean.pos = list.size() + iIntValue2;
                        this.mExposureStateMap.put(Integer.valueOf(iIntValue2 + list.size()), itemExposureStateBean);
                    }
                } catch (Throwable unused) {
                }
            }
        }
        for (Integer num2 : list) {
            num2.intValue();
            this.mExposureStateMap.remove(num2);
        }
        this.mInstantList.clear();
    }

    @Deprecated
    private void remove(List<Integer> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        Collections.sort(list, new MtaSessionTracker());
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            remove(it.next().intValue());
        }
    }

    public void listenScrollParam(@NonNull RecyclerView recyclerView, int index) {
        getScrollTimeDistanceSpeed(recyclerView, index);
    }
}
