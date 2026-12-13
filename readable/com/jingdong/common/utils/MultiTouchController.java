package com.jingdong.common.utils;

import android.view.MotionEvent;
import com.jingdong.sdk.oklog.OKLog;
import java.lang.reflect.Method;

/**
 * 逆向注释：`com/jingdong/common/utils/MultiTouchController.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`DEBUG`、`MAX_TOUCH_POINTS`、`multiTouchSupported`。
 *
 * <h3>成员方法（35 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>julery_isqrt</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>set</code></td><td>8</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getAction</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getEventTime</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getMultiTouchAngle</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getMultiTouchDiameter</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getMultiTouchDiameterSq</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getMultiTouchHeight</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getMultiTouchWidth</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getNumTouchPoints</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getPointerIds</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>getPressure</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>getPressures</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>getX</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>getXs</code></td><td>0</td></tr>
 * <tr><td>16</td><td>public</td><td><code>getY</code></td><td>0</td></tr>
 * <tr><td>17</td><td>public</td><td><code>getYs</code></td><td>0</td></tr>
 * <tr><td>18</td><td>public</td><td><code>isDown</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>isMultiTouch</code></td><td>0</td></tr>
 * <tr><td>20</td><td>public</td><td><code>set</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>getScale</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>getScaleX</code></td><td>0</td></tr>
 * <tr><td>23</td><td>public</td><td><code>getScaleY</code></td><td>0</td></tr>
 * <tr><td>24</td><td>public</td><td><code>getXOff</code></td><td>0</td></tr>
 * <tr><td>25</td><td>public</td><td><code>getYOff</code></td><td>0</td></tr>
 * <tr><td>26</td><td>protected</td><td><code>set</code></td><td>5</td></tr>
 * <tr><td>27</td><td>public</td><td><code>set</code></td><td>8</td></tr>
 * <tr><td>28</td><td>private</td><td><code>anchorAtThisPositionAndScale</code></td><td>0</td></tr>
 * <tr><td>29</td><td>private</td><td><code>decodeTouchEvent</code></td><td>8</td></tr>
 * <tr><td>30</td><td>private</td><td><code>extractCurrPtInfo</code></td><td>0</td></tr>
 * <tr><td>31</td><td>private</td><td><code>multiTouchController</code></td><td>0</td></tr>
 * <tr><td>32</td><td>private</td><td><code>performDragOrPinch</code></td><td>0</td></tr>
 * <tr><td>33</td><td>protected</td><td><code>getHandleSingleTouchEvents</code></td><td>0</td></tr>
 * <tr><td>34</td><td>public</td><td><code>onTouchEvent</code></td><td>1</td></tr>
 * <tr><td>35</td><td>protected</td><td><code>setHandleSingleTouchEvents</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class MultiTouchController<T> {
    private static int ACTION_POINTER_INDEX_SHIFT = 8;
    private static int ACTION_POINTER_UP = 6;
    public static final boolean DEBUG = false;
    private static final long EVENT_SETTLE_TIME_INTERVAL = 20;
    private static final float MAX_MULTITOUCH_DIM_JUMP_SIZE = 40.0f;
    private static final float MAX_MULTITOUCH_POS_JUMP_SIZE = 30.0f;
    public static final int MAX_TOUCH_POINTS = 20;
    private static final float MIN_MULTITOUCH_SEPARATION = 30.0f;
    private static final int MODE_DRAG = 1;
    private static final int MODE_NOTHING = 0;
    private static final int MODE_PINCH = 2;
    private static Method m_getHistoricalPressure;
    private static Method m_getHistoricalX;
    private static Method m_getHistoricalY;
    private static Method m_getPointerCount;
    private static Method m_getPointerId;
    private static Method m_getPressure;
    private static Method m_getX;
    private static Method m_getY;
    public static final boolean multiTouchSupported;
    private static final int[] pointerIds;
    private static final float[] pressureVals;
    private static final float[] xVals;
    private static final float[] yVals;
    private boolean handleSingleTouchEvents;
    private PointInfo mCurrPt;
    private float mCurrPtAng;
    private float mCurrPtDiam;
    private float mCurrPtHeight;
    private float mCurrPtWidth;
    private float mCurrPtX;
    private float mCurrPtY;
    private PositionAndScale mCurrXform;
    private int mMode;
    private PointInfo mPrevPt;
    private long mSettleEndTime;
    private long mSettleStartTime;
    MultiTouchObjectCanvas<T> objectCanvas;
    private T selectedObject;
    private float startPosX;
    private float startPosY;
    private float startScaleOverPinchDiam;
    private float startScaleXOverPinchWidth;
    private float startScaleYOverPinchHeight;

    public interface MultiTouchObjectCanvas<T> {
        T getDraggableObjectAtPoint(PointInfo pointInfo);

        void getPositionAndScale(T t11, PositionAndScale positionAndScale);

        boolean onScale(float floatValue11, float floatValue12, float floatValue13);

        boolean onScaleBegin(float floatValue11, float floatValue12);

        void onScaleEnd();
    }

    public static class PointInfo {
        private int action;
        private float angle;
        private boolean angleIsCalculated;
        private float diameter;
        private boolean diameterIsCalculated;
        private float diameterSq;
        private boolean diameterSqIsCalculated;

        /* JADX INFO: renamed from: dx, reason: collision with root package name */
        private float f37786dx;

        /* JADX INFO: renamed from: dy, reason: collision with root package name */
        private float f37787dy;
        private long eventTime;
        private boolean isDown;
        private boolean isMultiTouch;
        private int numPoints;
        private float pressureMid;
        private float xMid;
        private float yMid;

        /* JADX INFO: renamed from: xs, reason: collision with root package name */
        private float[] f37788xs = new float[20];

        /* JADX INFO: renamed from: ys, reason: collision with root package name */
        private float[] f37789ys = new float[20];
        private float[] pressures = new float[20];
        private int[] pointerIds = new int[20];

        private int julery_isqrt(int index) {
            int index12 = 0;
            int index13 = 32768;
            int index14 = 15;
            while (true) {
                int index15 = index14 - 1;
                int index16 = ((index12 << 1) + index13) << index14;
                if (index >= index16) {
                    index12 += index13;
                    index -= index16;
                }
                index13 >>= 1;
                if (index13 <= 0) {
                    return index12;
                }
                index14 = index15;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void set(int index, float[] fArr, float[] fArr2, float[] fArr3, int[] iArr, int index12, boolean flag, long value) {
            this.eventTime = value;
            this.action = index12;
            this.numPoints = index;
            for (int index13 = 0; index13 < index; index13++) {
                this.f37788xs[index13] = fArr[index13];
                this.f37789ys[index13] = fArr2[index13];
                this.pressures[index13] = fArr3[index13];
                this.pointerIds[index13] = iArr[index13];
            }
            this.isDown = flag;
            boolean flag12 = index >= 2;
            this.isMultiTouch = flag12;
            if (flag12) {
                float floatValue11 = fArr[0];
                float floatValue12 = fArr[1];
                this.xMid = (floatValue11 + floatValue12) * 0.5f;
                this.yMid = (fArr2[0] + fArr2[1]) * 0.5f;
                this.pressureMid = (fArr3[0] + fArr3[1]) * 0.5f;
                this.f37786dx = Math.abs(floatValue12 - floatValue11);
                this.f37787dy = Math.abs(fArr2[1] - fArr2[0]);
            } else {
                this.xMid = fArr[0];
                this.yMid = fArr2[0];
                this.pressureMid = fArr3[0];
                this.f37787dy = 0.0f;
                this.f37786dx = 0.0f;
            }
            this.angleIsCalculated = false;
            this.diameterIsCalculated = false;
            this.diameterSqIsCalculated = false;
        }

        public int getAction() {
            return this.action;
        }

        public long getEventTime() {
            return this.eventTime;
        }

        public float getMultiTouchAngle() {
            float fAtan2;
            if (!this.angleIsCalculated) {
                if (this.isMultiTouch) {
                    float[] fArr = this.f37789ys;
                    double d11 = fArr[1] - fArr[0];
                    float[] fArr2 = this.f37788xs;
                    fAtan2 = (float) Math.atan2(d11, fArr2[1] - fArr2[0]);
                } else {
                    fAtan2 = 0.0f;
                }
                this.angle = fAtan2;
                this.angleIsCalculated = true;
            }
            return this.angle;
        }

        /* JADX WARN: Code duplicated, block: B:6:0x0009 A[PHI: r1
          0x0009: PHI (r1v7 float) = (r1v0 float), (r1v3 float) binds: [B:5:0x0007, B:15:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
        public float getMultiTouchDiameter() {
            if (!this.diameterIsCalculated) {
                float fJulery_isqrt = 0.0f;
                if (this.isMultiTouch) {
                    float multiTouchDiameterSq = getMultiTouchDiameterSq();
                    fJulery_isqrt = multiTouchDiameterSq != 0.0f ? julery_isqrt((int) (multiTouchDiameterSq * 256.0f)) / 16.0f : 0.0f;
                    this.diameter = fJulery_isqrt;
                    float floatValue11 = this.f37786dx;
                    if (fJulery_isqrt < floatValue11) {
                        this.diameter = floatValue11;
                    }
                    float floatValue12 = this.diameter;
                    fJulery_isqrt = this.f37787dy;
                    if (floatValue12 < fJulery_isqrt) {
                        this.diameter = fJulery_isqrt;
                    }
                } else {
                    this.diameter = fJulery_isqrt;
                }
                this.diameterIsCalculated = true;
            }
            return this.diameter;
        }

        public float getMultiTouchDiameterSq() {
            float floatValue11;
            if (!this.diameterSqIsCalculated) {
                if (this.isMultiTouch) {
                    float floatValue12 = this.f37786dx;
                    float floatValue13 = this.f37787dy;
                    floatValue11 = (floatValue12 * floatValue12) + (floatValue13 * floatValue13);
                } else {
                    floatValue11 = 0.0f;
                }
                this.diameterSq = floatValue11;
                this.diameterSqIsCalculated = true;
            }
            return this.diameterSq;
        }

        public float getMultiTouchHeight() {
            if (this.isMultiTouch) {
                return this.f37787dy;
            }
            return 0.0f;
        }

        public float getMultiTouchWidth() {
            if (this.isMultiTouch) {
                return this.f37786dx;
            }
            return 0.0f;
        }

        public int getNumTouchPoints() {
            return this.numPoints;
        }

        public int[] getPointerIds() {
            return this.pointerIds;
        }

        public float getPressure() {
            return this.pressureMid;
        }

        public float[] getPressures() {
            return this.pressures;
        }

        public float getX() {
            return this.xMid;
        }

        public float[] getXs() {
            return this.f37788xs;
        }

        public float getY() {
            return this.yMid;
        }

        public float[] getYs() {
            return this.f37789ys;
        }

        public boolean isDown() {
            return this.isDown;
        }

        public boolean isMultiTouch() {
            return this.isMultiTouch;
        }

        public void set(PointInfo pointInfo) {
            this.numPoints = pointInfo.numPoints;
            for (int index = 0; index < this.numPoints; index++) {
                this.f37788xs[index] = pointInfo.f37788xs[index];
                this.f37789ys[index] = pointInfo.f37789ys[index];
                this.pressures[index] = pointInfo.pressures[index];
                this.pointerIds[index] = pointInfo.pointerIds[index];
            }
            this.xMid = pointInfo.xMid;
            this.yMid = pointInfo.yMid;
            this.pressureMid = pointInfo.pressureMid;
            this.f37786dx = pointInfo.f37786dx;
            this.f37787dy = pointInfo.f37787dy;
            this.diameter = pointInfo.diameter;
            this.diameterSq = pointInfo.diameterSq;
            this.angle = pointInfo.angle;
            this.isDown = pointInfo.isDown;
            this.action = pointInfo.action;
            this.isMultiTouch = pointInfo.isMultiTouch;
            this.diameterIsCalculated = pointInfo.diameterIsCalculated;
            this.diameterSqIsCalculated = pointInfo.diameterSqIsCalculated;
            this.angleIsCalculated = pointInfo.angleIsCalculated;
            this.eventTime = pointInfo.eventTime;
        }
    }

    public static class PositionAndScale {
        private float scale;
        private float scaleX;
        private float scaleY;
        private boolean updateAngle;
        private boolean updateScale;
        private boolean updateScaleXY;
        private float xOff;
        private float yOff;

        public float getScale() {
            if (this.updateScale) {
                return this.scale;
            }
            return 1.0f;
        }

        public float getScaleX() {
            if (this.updateScaleXY) {
                return this.scaleX;
            }
            return 1.0f;
        }

        public float getScaleY() {
            if (this.updateScaleXY) {
                return this.scaleY;
            }
            return 1.0f;
        }

        public float getXOff() {
            return this.xOff;
        }

        public float getYOff() {
            return this.yOff;
        }

        protected void set(float floatValue11, float floatValue12, float floatValue13, float floatValue14, float floatValue15) {
            this.xOff = floatValue11;
            this.yOff = floatValue12;
            if (floatValue13 == 0.0f) {
                floatValue13 = 1.0f;
            }
            this.scale = floatValue13;
            if (floatValue14 == 0.0f) {
                floatValue14 = 1.0f;
            }
            this.scaleX = floatValue14;
            if (floatValue15 == 0.0f) {
                floatValue15 = 1.0f;
            }
            this.scaleY = floatValue15;
        }

        public void set(float floatValue11, float floatValue12, boolean flag, float floatValue13, boolean flag12, float floatValue14, float floatValue15, boolean flag13) {
            this.xOff = floatValue11;
            this.yOff = floatValue12;
            this.updateScale = flag;
            if (floatValue13 == 0.0f) {
                floatValue13 = 1.0f;
            }
            this.scale = floatValue13;
            this.updateScaleXY = flag12;
            if (floatValue14 == 0.0f) {
                floatValue14 = 1.0f;
            }
            this.scaleX = floatValue14;
            if (floatValue15 == 0.0f) {
                floatValue15 = 1.0f;
            }
            this.scaleY = floatValue15;
            this.updateAngle = flag13;
        }
    }

    static {
        boolean flag = false;
        try {
            m_getPointerCount = MotionEvent.class.getMethod("getPointerCount", null);
            Class cls = Integer.TYPE;
            m_getPointerId = MotionEvent.class.getMethod("getPointerId", cls);
            m_getPressure = MotionEvent.class.getMethod("getPressure", cls);
            m_getHistoricalX = MotionEvent.class.getMethod("getHistoricalX", cls, cls);
            m_getHistoricalY = MotionEvent.class.getMethod("getHistoricalY", cls, cls);
            m_getHistoricalPressure = MotionEvent.class.getMethod("getHistoricalPressure", cls, cls);
            m_getX = MotionEvent.class.getMethod("getX", cls);
            m_getY = MotionEvent.class.getMethod("getY", cls);
            flag = true;
        } catch (Exception error11) {
            OKLog.e("MultiTouchController", "static initializer failed", error11);
        }
        multiTouchSupported = flag;
        if (flag) {
            try {
                ACTION_POINTER_UP = MotionEvent.class.getField("ACTION_POINTER_UP").getInt(null);
                ACTION_POINTER_INDEX_SHIFT = MotionEvent.class.getField("ACTION_POINTER_INDEX_SHIFT").getInt(null);
            } catch (Exception unused) {
            }
        }
        xVals = new float[20];
        yVals = new float[20];
        pressureVals = new float[20];
        pointerIds = new int[20];
    }

    public MultiTouchController(MultiTouchObjectCanvas<T> multiTouchObjectCanvas) {
        this(multiTouchObjectCanvas, true);
    }

    private void anchorAtThisPositionAndScale() {
        T t11 = this.selectedObject;
        if (t11 == null) {
            return;
        }
        this.objectCanvas.getPositionAndScale(t11, this.mCurrXform);
        float floatValue11 = 1.0f / ((this.mCurrXform.updateScale && this.mCurrXform.scale != 0.0f) ? this.mCurrXform.scale : 1.0f);
        extractCurrPtInfo();
        this.startPosX = (this.mCurrPtX - this.mCurrXform.xOff) * floatValue11;
        this.startPosY = (this.mCurrPtY - this.mCurrXform.yOff) * floatValue11;
        this.startScaleOverPinchDiam = this.mCurrXform.scale / this.mCurrPtDiam;
        this.startScaleXOverPinchWidth = this.mCurrXform.scaleX / this.mCurrPtWidth;
        this.startScaleYOverPinchHeight = this.mCurrXform.scaleY / this.mCurrPtHeight;
    }

    private void decodeTouchEvent(int index, float[] fArr, float[] fArr2, float[] fArr3, int[] iArr, int index12, boolean flag, long value) {
        PointInfo pointInfo = this.mPrevPt;
        this.mPrevPt = this.mCurrPt;
        this.mCurrPt = pointInfo;
        pointInfo.set(index, fArr, fArr2, fArr3, iArr, index12, flag, value);
        multiTouchController();
    }

    private void extractCurrPtInfo() {
        this.mCurrPtX = this.mCurrPt.getX();
        this.mCurrPtY = this.mCurrPt.getY();
        this.mCurrPtDiam = Math.max(21.3f, !this.mCurrXform.updateScale ? 0.0f : this.mCurrPt.getMultiTouchDiameter());
        this.mCurrPtWidth = Math.max(30.0f, !this.mCurrXform.updateScaleXY ? 0.0f : this.mCurrPt.getMultiTouchWidth());
        this.mCurrPtHeight = Math.max(30.0f, !this.mCurrXform.updateScaleXY ? 0.0f : this.mCurrPt.getMultiTouchHeight());
        this.mCurrPtAng = this.mCurrXform.updateAngle ? this.mCurrPt.getMultiTouchAngle() : 0.0f;
    }

    private void multiTouchController() {
        int index = this.mMode;
        if (index == 0) {
            if (this.mCurrPt.isDown()) {
                T draggableObjectAtPoint = this.objectCanvas.getDraggableObjectAtPoint(this.mCurrPt);
                this.selectedObject = draggableObjectAtPoint;
                if (draggableObjectAtPoint != null) {
                    this.mMode = 1;
                    anchorAtThisPositionAndScale();
                    long eventTime = this.mCurrPt.getEventTime();
                    this.mSettleEndTime = eventTime;
                    this.mSettleStartTime = eventTime;
                    return;
                }
                return;
            }
            return;
        }
        if (index != 1) {
            if (index != 2) {
                return;
            }
            if (this.mCurrPt.isMultiTouch() && this.mCurrPt.isDown()) {
                if (Math.abs(this.mCurrPt.getX() - this.mPrevPt.getX()) <= 30.0f && Math.abs(this.mCurrPt.getY() - this.mPrevPt.getY()) <= 30.0f && Math.abs(this.mCurrPt.getMultiTouchWidth() - this.mPrevPt.getMultiTouchWidth()) * 0.5f <= 40.0f && Math.abs(this.mCurrPt.getMultiTouchHeight() - this.mPrevPt.getMultiTouchHeight()) * 0.5f <= 40.0f) {
                    if (this.mCurrPt.eventTime >= this.mSettleEndTime) {
                        performDragOrPinch();
                        if (this.selectedObject != null) {
                            float floatValue11 = 1.0f;
                            if (this.mCurrXform.updateScale && this.mCurrXform.scale != 0.0f) {
                                floatValue11 = this.mCurrXform.scale;
                            }
                            extractCurrPtInfo();
                            this.objectCanvas.onScale(this.mCurrPtX - (this.startPosX * floatValue11), this.mCurrPtY - (this.startPosY * floatValue11), this.startScaleOverPinchDiam * this.mCurrPtDiam);
                            return;
                        }
                        return;
                    }
                }
            } else {
                if (!this.mCurrPt.isDown()) {
                    this.mMode = 0;
                    this.objectCanvas.onScaleEnd();
                    return;
                }
                this.mMode = 1;
            }
            anchorAtThisPositionAndScale();
            long eventTime2 = this.mCurrPt.getEventTime();
            this.mSettleStartTime = eventTime2;
            this.mSettleEndTime = eventTime2 + 20;
            return;
        }
        if (!this.mCurrPt.isDown()) {
            this.mMode = 0;
            return;
        }
        if (this.mCurrPt.isMultiTouch()) {
            this.mMode = 2;
            anchorAtThisPositionAndScale();
            long eventTime3 = this.mCurrPt.getEventTime();
            this.mSettleStartTime = eventTime3;
            this.mSettleEndTime = eventTime3 + 20;
            this.objectCanvas.onScaleBegin(this.mCurrPt.getX(), this.mCurrPt.getY());
            return;
        }
        if (this.mCurrPt.getEventTime() >= this.mSettleEndTime) {
            performDragOrPinch();
            return;
        }
        anchorAtThisPositionAndScale();
    }

    private void performDragOrPinch() {
    }

    protected boolean getHandleSingleTouchEvents() {
        return this.handleSingleTouchEvents;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        int index = 1;
        try {
            int iIntValue = multiTouchSupported ? ((Integer) m_getPointerCount.invoke(motionEvent, null)).intValue() : 1;
            if (this.mMode == 0 && !this.handleSingleTouchEvents && iIntValue == 1) {
                return false;
            }
            int action = motionEvent.getAction();
            int historySize = motionEvent.getHistorySize() / iIntValue;
            int index12 = 0;
            while (index12 <= historySize) {
                boolean flag = index12 < historySize;
                if (!multiTouchSupported || iIntValue == index) {
                    xVals[0] = flag ? motionEvent.getHistoricalX(index12) : motionEvent.getX();
                    yVals[0] = flag ? motionEvent.getHistoricalY(index12) : motionEvent.getY();
                    pressureVals[0] = flag ? motionEvent.getHistoricalPressure(index12) : motionEvent.getPressure();
                } else {
                    int iMin = Math.min(iIntValue, 20);
                    int index13 = 0;
                    while (index13 < iMin) {
                        Method method = m_getPointerId;
                        Object[] objArr = new Object[index];
                        objArr[0] = Integer.valueOf(index13);
                        pointerIds[index13] = ((Integer) method.invoke(motionEvent, objArr)).intValue();
                        xVals[index13] = ((Float) (flag ? m_getHistoricalX.invoke(motionEvent, Integer.valueOf(index13), Integer.valueOf(index12)) : m_getX.invoke(motionEvent, Integer.valueOf(index13)))).floatValue();
                        yVals[index13] = ((Float) (flag ? m_getHistoricalY.invoke(motionEvent, Integer.valueOf(index13), Integer.valueOf(index12)) : m_getY.invoke(motionEvent, Integer.valueOf(index13)))).floatValue();
                        pressureVals[index13] = ((Float) (flag ? m_getHistoricalPressure.invoke(motionEvent, Integer.valueOf(index13), Integer.valueOf(index12)) : m_getPressure.invoke(motionEvent, Integer.valueOf(index13)))).floatValue();
                        index13++;
                        index = 1;
                    }
                }
                float[] fArr = xVals;
                float[] fArr2 = yVals;
                float[] fArr3 = pressureVals;
                int[] iArr = pointerIds;
                int index14 = flag ? 2 : action;
                boolean flag12 = flag || !(action == 1 || (action & ((1 << ACTION_POINTER_INDEX_SHIFT) - 1)) == ACTION_POINTER_UP || action == 3);
                long historicalEventTime = flag ? motionEvent.getHistoricalEventTime(index12) : motionEvent.getEventTime();
                int index15 = index12;
                boolean flag13 = flag12;
                int index16 = action;
                int index17 = historySize;
                decodeTouchEvent(iIntValue, fArr, fArr2, fArr3, iArr, index14, flag13, historicalEventTime);
                index12 = index15 + 1;
                action = index16;
                historySize = index17;
                index = 1;
            }
            return true;
        } catch (Exception error11) {
            OKLog.e("MultiTouchController", "onTouchEvent() failed", error11);
            return false;
        }
    }

    protected void setHandleSingleTouchEvents(boolean flag) {
        this.handleSingleTouchEvents = flag;
    }

    public MultiTouchController(MultiTouchObjectCanvas<T> multiTouchObjectCanvas, boolean flag) {
        this.selectedObject = null;
        this.mCurrXform = new PositionAndScale();
        this.mMode = 0;
        this.mCurrPt = new PointInfo();
        this.mPrevPt = new PointInfo();
        this.handleSingleTouchEvents = flag;
        this.objectCanvas = multiTouchObjectCanvas;
    }
}
