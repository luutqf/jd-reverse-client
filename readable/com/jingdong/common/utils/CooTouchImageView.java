package com.jingdong.common.utils;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.OverScroller;
import android.widget.Scroller;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.SimpleDraweeView;
import com.jd.mobile.image.JDFrescoEngine;
import com.jingdong.corelib.utils.Log;

/**
 * 逆向注释：`com/jingdong/common/utils/CooTouchImageView.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`focusX`、`focusY`、`scale`、`scaleType`。
 *
 * <h3>成员方法（69 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>computeScrollOffset</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>fling</code></td><td>8</td></tr>
 * <tr><td>3</td><td>public</td><td><code>forceFinished</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getCurrX</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getCurrY</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>isFinished</code></td><td>0</td></tr>
 * <tr><td>7</td><td>private</td><td><code>calculateDeltaScale</code></td><td>1</td></tr>
 * <tr><td>8</td><td>private</td><td><code>interpolate</code></td><td>0</td></tr>
 * <tr><td>9</td><td>private</td><td><code>translateImageToCenterTouchPosition</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>cancelFling</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>onDoubleTap</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>onDoubleTapEvent</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>onFling</code></td><td>4</td></tr>
 * <tr><td>15</td><td>public</td><td><code>onLongPress</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>onSingleTapConfirmed</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>onTouch</code></td><td>2</td></tr>
 * <tr><td>18</td><td>public</td><td><code>onScale</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>onScaleBegin</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>onScaleEnd</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>compatPostOnAnimation</code></td><td>1</td></tr>
 * <tr><td>22</td><td>private</td><td><code>fitImageToView</code></td><td>0</td></tr>
 * <tr><td>23</td><td>public</td><td><code>fixScaleTrans</code></td><td>0</td></tr>
 * <tr><td>24</td><td>public</td><td><code>fixTrans</code></td><td>0</td></tr>
 * <tr><td>25</td><td>public</td><td><code>getFixDragTrans</code></td><td>3</td></tr>
 * <tr><td>26</td><td>private</td><td><code>getFixTrans</code></td><td>3</td></tr>
 * <tr><td>27</td><td>public</td><td><code>getImageHeight</code></td><td>0</td></tr>
 * <tr><td>28</td><td>public</td><td><code>getImageWidth</code></td><td>0</td></tr>
 * <tr><td>29</td><td>private</td><td><code>notifyStateChangeListener</code></td><td>1</td></tr>
 * <tr><td>30</td><td>private</td><td><code>savePreviousImageValues</code></td><td>0</td></tr>
 * <tr><td>31</td><td>public</td><td><code>scaleImage</code></td><td>4</td></tr>
 * <tr><td>32</td><td>public</td><td><code>setState</code></td><td>1</td></tr>
 * <tr><td>33</td><td>private</td><td><code>setViewSize</code></td><td>3</td></tr>
 * <tr><td>34</td><td>private</td><td><code>sharedConstructing</code></td><td>1</td></tr>
 * <tr><td>35</td><td>public</td><td><code>transformCoordBitmapToTouch</code></td><td>2</td></tr>
 * <tr><td>36</td><td>public</td><td><code>transformCoordTouchToBitmap</code></td><td>3</td></tr>
 * <tr><td>37</td><td>private</td><td><code>translateMatrixAfterRotate</code></td><td>7</td></tr>
 * <tr><td>38</td><td>public</td><td><code>canScrollHorizontally</code></td><td>1</td></tr>
 * <tr><td>39</td><td>public</td><td><code>canScrollHorizontallyFroyo</code></td><td>1</td></tr>
 * <tr><td>40</td><td>public</td><td><code>getCurrentZoom</code></td><td>0</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 29 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class CooTouchImageView extends SimpleDraweeView implements GenericDraweeHierarchy.ChangeImageListener {
    private static final float SUPER_MAX_MULTIPLIER = 1.25f;
    private static final float SUPER_MIN_MULTIPLIER = 0.75f;
    private static final String TAG = "TouchImageView";
    private Context context;
    private ZoomVariables delayedZoomVariables;
    private GestureDetector.OnDoubleTapListener doubleTapListener;
    private Fling fling;
    private boolean imageRenderedAtLeastOnce;

    /* JADX INFO: renamed from: JdStatPrefs, reason: collision with root package name */
    private float[] floatField9;
    private GestureDetector mGestureDetector;
    private ScaleGestureDetector mScaleDetector;
    private ImageView.ScaleType mScaleType;
    private float matchViewHeight;
    private float matchViewWidth;
    private Matrix matrix;
    private float maxScale;
    private float minScale;
    private float normalizedScale;
    private boolean onDrawReady;
    private float prevMatchViewHeight;
    private float prevMatchViewWidth;
    private Matrix prevMatrix;
    private int prevViewHeight;
    private int prevViewWidth;
    private State state;
    private float superMaxScale;
    private float superMinScale;
    private OnTouchImageViewListener touchImageViewListener;
    private OnTouchStateListener touchStateListener;
    private View.OnTouchListener userTouchListener;
    private int viewHeight;
    private int viewWidth;

    /* JADX INFO: renamed from: com.jingdong.common.utils.CooTouchImageView$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$android$widget$ImageView$ScaleType;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            $SwitchMap$android$widget$ImageView$ScaleType = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.FIT_XY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @TargetApi(9)
    private class CompatScroller {
        boolean isPreGingerbread = false;
        OverScroller overScroller;
        Scroller scroller;

        public CompatScroller(Context context) {
            this.overScroller = new OverScroller(context);
        }

        public boolean computeScrollOffset() {
            if (this.isPreGingerbread) {
                return this.scroller.computeScrollOffset();
            }
            this.overScroller.computeScrollOffset();
            return this.overScroller.computeScrollOffset();
        }

        public void fling(int index, int index12, int index13, int index14, int index15, int index16, int index17, int index18) {
            if (this.isPreGingerbread) {
                this.scroller.fling(index, index12, index13, index14, index15, index16, index17, index18);
            } else {
                this.overScroller.fling(index, index12, index13, index14, index15, index16, index17, index18);
            }
        }

        public void forceFinished(boolean flag) {
            if (this.isPreGingerbread) {
                this.scroller.forceFinished(flag);
            } else {
                this.overScroller.forceFinished(flag);
            }
        }

        public int getCurrX() {
            return this.isPreGingerbread ? this.scroller.getCurrX() : this.overScroller.getCurrX();
        }

        public int getCurrY() {
            return this.isPreGingerbread ? this.scroller.getCurrY() : this.overScroller.getCurrY();
        }

        public boolean isFinished() {
            return this.isPreGingerbread ? this.scroller.isFinished() : this.overScroller.isFinished();
        }
    }

    private class DoubleTapZoom implements Runnable {
        private static final float ZOOM_TIME = 500.0f;
        private float bitmapX;
        private float bitmapY;
        private PointF endTouch;
        private AccelerateDecelerateInterpolator interpolator = new AccelerateDecelerateInterpolator();
        private long startTime;
        private PointF startTouch;
        private float startZoom;
        private boolean stretchImageToSuper;
        private float targetZoom;

        DoubleTapZoom(float floatValue11, float floatValue12, float floatValue13, boolean flag) {
            CooTouchImageView.this.setState(State.ANIMATE_ZOOM);
            this.startTime = System.currentTimeMillis();
            this.startZoom = CooTouchImageView.this.normalizedScale;
            this.targetZoom = floatValue11;
            this.stretchImageToSuper = flag;
            PointF pointFTransformCoordTouchToBitmap = CooTouchImageView.this.transformCoordTouchToBitmap(floatValue12, floatValue13, false);
            float floatValue14 = pointFTransformCoordTouchToBitmap.x;
            this.bitmapX = floatValue14;
            float floatValue15 = pointFTransformCoordTouchToBitmap.y;
            this.bitmapY = floatValue15;
            this.startTouch = CooTouchImageView.this.transformCoordBitmapToTouch(floatValue14, floatValue15);
            this.endTouch = new PointF(CooTouchImageView.this.viewWidth / 2, CooTouchImageView.this.viewHeight / 2);
        }

        private double calculateDeltaScale(float floatValue11) {
            float floatValue12 = this.startZoom;
            return ((double) (floatValue12 + (floatValue11 * (this.targetZoom - floatValue12)))) / ((double) CooTouchImageView.this.normalizedScale);
        }

        private float interpolate() {
            return this.interpolator.getInterpolation(Math.min(1.0f, (System.currentTimeMillis() - this.startTime) / ZOOM_TIME));
        }

        private void translateImageToCenterTouchPosition(float floatValue11) {
            PointF pointF = this.startTouch;
            float floatValue12 = pointF.x;
            PointF pointF2 = this.endTouch;
            float floatValue13 = floatValue12 + ((pointF2.x - floatValue12) * floatValue11);
            float floatValue14 = pointF.y;
            float floatValue15 = floatValue14 + (floatValue11 * (pointF2.y - floatValue14));
            PointF pointFTransformCoordBitmapToTouch = CooTouchImageView.this.transformCoordBitmapToTouch(this.bitmapX, this.bitmapY);
            CooTouchImageView.this.matrix.postTranslate(floatValue13 - pointFTransformCoordBitmapToTouch.x, floatValue15 - pointFTransformCoordBitmapToTouch.y);
        }

        @Override // java.lang.Runnable
        public void run() {
            float fInterpolate = interpolate();
            CooTouchImageView.this.scaleImage(calculateDeltaScale(fInterpolate), this.bitmapX, this.bitmapY, this.stretchImageToSuper);
            translateImageToCenterTouchPosition(fInterpolate);
            CooTouchImageView.this.fixScaleTrans();
            CooTouchImageView cooTouchImageView = CooTouchImageView.this;
            cooTouchImageView.setImageMatrix(cooTouchImageView.matrix);
            if (CooTouchImageView.this.touchImageViewListener != null) {
                CooTouchImageView.this.touchImageViewListener.onMove();
            }
            if (fInterpolate < 1.0f) {
                CooTouchImageView.this.compatPostOnAnimation(this);
            } else {
                CooTouchImageView.this.setState(State.NONE);
            }
        }
    }

    private class Fling implements Runnable {
        int currX;
        int currY;
        CompatScroller scroller;

        Fling(int index, int index12) {
            int imageWidth;
            int index13;
            int imageHeight;
            int index14;
            CooTouchImageView.this.setState(State.FLING);
            this.scroller = CooTouchImageView.this.new CompatScroller(CooTouchImageView.this.context);
            CooTouchImageView.this.matrix.getValues(CooTouchImageView.this.floatField9);
            int index15 = (int) CooTouchImageView.this.floatField9[2];
            int index16 = (int) CooTouchImageView.this.floatField9[5];
            if (CooTouchImageView.this.getImageWidth() > CooTouchImageView.this.viewWidth) {
                imageWidth = CooTouchImageView.this.viewWidth - ((int) CooTouchImageView.this.getImageWidth());
                index13 = 0;
            } else {
                imageWidth = index15;
                index13 = imageWidth;
            }
            if (CooTouchImageView.this.getImageHeight() > CooTouchImageView.this.viewHeight) {
                imageHeight = CooTouchImageView.this.viewHeight - ((int) CooTouchImageView.this.getImageHeight());
                index14 = 0;
            } else {
                imageHeight = index16;
                index14 = imageHeight;
            }
            this.scroller.fling(index15, index16, index, index12, imageWidth, index13, imageHeight, index14);
            this.currX = index15;
            this.currY = index16;
        }

        public void cancelFling() {
            if (this.scroller != null) {
                CooTouchImageView.this.setState(State.NONE);
                this.scroller.forceFinished(true);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (CooTouchImageView.this.touchImageViewListener != null) {
                CooTouchImageView.this.touchImageViewListener.onMove();
            }
            if (this.scroller.isFinished()) {
                this.scroller = null;
                return;
            }
            if (this.scroller.computeScrollOffset()) {
                int currX = this.scroller.getCurrX();
                int currY = this.scroller.getCurrY();
                int index = currX - this.currX;
                int index12 = currY - this.currY;
                this.currX = currX;
                this.currY = currY;
                CooTouchImageView.this.matrix.postTranslate(index, index12);
                CooTouchImageView.this.fixTrans();
                CooTouchImageView cooTouchImageView = CooTouchImageView.this;
                cooTouchImageView.setImageMatrix(cooTouchImageView.matrix);
                CooTouchImageView.this.compatPostOnAnimation(this);
            }
        }
    }

    private class GestureListener extends GestureDetector.SimpleOnGestureListener {
        private GestureListener() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            boolean zOnDoubleTap = CooTouchImageView.this.doubleTapListener != null ? CooTouchImageView.this.doubleTapListener.onDoubleTap(motionEvent) : false;
            if (CooTouchImageView.this.state != State.NONE) {
                return zOnDoubleTap;
            }
            CooTouchImageView.this.compatPostOnAnimation(CooTouchImageView.this.new DoubleTapZoom(CooTouchImageView.this.normalizedScale == CooTouchImageView.this.minScale ? CooTouchImageView.this.maxScale : CooTouchImageView.this.minScale, motionEvent.getX(), motionEvent.getY(), false));
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            if (CooTouchImageView.this.doubleTapListener != null) {
                return CooTouchImageView.this.doubleTapListener.onDoubleTapEvent(motionEvent);
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float floatValue11, float floatValue12) {
            if (CooTouchImageView.this.fling != null) {
                CooTouchImageView.this.fling.cancelFling();
            }
            CooTouchImageView cooTouchImageView = CooTouchImageView.this;
            cooTouchImageView.fling = cooTouchImageView.new Fling((int) floatValue11, (int) floatValue12);
            CooTouchImageView cooTouchImageView2 = CooTouchImageView.this;
            cooTouchImageView2.compatPostOnAnimation(cooTouchImageView2.fling);
            return super.onFling(motionEvent, motionEvent2, floatValue11, floatValue12);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            CooTouchImageView.this.performLongClick();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            return CooTouchImageView.this.doubleTapListener != null ? CooTouchImageView.this.doubleTapListener.onSingleTapConfirmed(motionEvent) : CooTouchImageView.this.performClick();
        }

        /* synthetic */ GestureListener(CooTouchImageView cooTouchImageView, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public interface OnTouchImageViewListener {
        void onMove();
    }

    public interface OnTouchStateListener {
        void onUpdateTouchState(State state);
    }

    private class PrivateOnTouchListener implements View.OnTouchListener {
        private PointF last;

        private PrivateOnTouchListener() {
            this.last = new PointF();
        }

        /* JADX WARN: Code duplicated, block: B:19:0x009d  */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            CooTouchImageView.this.mScaleDetector.onTouchEvent(motionEvent);
            CooTouchImageView.this.mGestureDetector.onTouchEvent(motionEvent);
            PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
            State state = CooTouchImageView.this.state;
            State state2 = State.NONE;
            if (state == state2 || CooTouchImageView.this.state == State.DRAG || CooTouchImageView.this.state == State.FLING) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    this.last.set(pointF);
                    if (CooTouchImageView.this.fling != null) {
                        CooTouchImageView.this.fling.cancelFling();
                    }
                    CooTouchImageView.this.setState(State.DRAG);
                } else if (action == 1) {
                    CooTouchImageView.this.setState(state2);
                } else if (action != 2) {
                    if (action == 6) {
                        CooTouchImageView.this.setState(state2);
                    }
                } else if (CooTouchImageView.this.state == State.DRAG) {
                    float floatValue11 = pointF.x;
                    PointF pointF2 = this.last;
                    float floatValue12 = floatValue11 - pointF2.x;
                    float floatValue13 = pointF.y - pointF2.y;
                    CooTouchImageView cooTouchImageView = CooTouchImageView.this;
                    float fixDragTrans = cooTouchImageView.getFixDragTrans(floatValue12, cooTouchImageView.viewWidth, CooTouchImageView.this.getImageWidth());
                    CooTouchImageView cooTouchImageView2 = CooTouchImageView.this;
                    CooTouchImageView.this.matrix.postTranslate(fixDragTrans, cooTouchImageView2.getFixDragTrans(floatValue13, cooTouchImageView2.viewHeight, CooTouchImageView.this.getImageHeight()));
                    CooTouchImageView.this.fixTrans();
                    this.last.set(pointF.x, pointF.y);
                }
            }
            CooTouchImageView cooTouchImageView3 = CooTouchImageView.this;
            cooTouchImageView3.setImageMatrix(cooTouchImageView3.matrix);
            if (CooTouchImageView.this.userTouchListener != null) {
                CooTouchImageView.this.userTouchListener.onTouch(view, motionEvent);
            }
            if (CooTouchImageView.this.touchImageViewListener != null) {
                CooTouchImageView.this.touchImageViewListener.onMove();
            }
            return true;
        }

        /* synthetic */ PrivateOnTouchListener(CooTouchImageView cooTouchImageView, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    private class ScaleListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        private ScaleListener() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            CooTouchImageView.this.scaleImage(scaleGestureDetector.getScaleFactor(), scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY(), true);
            if (CooTouchImageView.this.touchImageViewListener == null) {
                return true;
            }
            CooTouchImageView.this.touchImageViewListener.onMove();
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            CooTouchImageView.this.setState(State.ZOOM);
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            super.onScaleEnd(scaleGestureDetector);
            CooTouchImageView.this.setState(State.NONE);
            float floatValue11 = CooTouchImageView.this.normalizedScale;
            boolean flag = true;
            if (CooTouchImageView.this.normalizedScale > CooTouchImageView.this.maxScale) {
                floatValue11 = CooTouchImageView.this.maxScale;
            } else if (CooTouchImageView.this.normalizedScale < CooTouchImageView.this.minScale) {
                floatValue11 = CooTouchImageView.this.minScale;
            } else {
                flag = false;
            }
            float floatValue12 = floatValue11;
            if (flag) {
                CooTouchImageView cooTouchImageView = CooTouchImageView.this;
                CooTouchImageView.this.compatPostOnAnimation(cooTouchImageView.new DoubleTapZoom(floatValue12, cooTouchImageView.viewWidth / 2, CooTouchImageView.this.viewHeight / 2, true));
            }
        }

        /* synthetic */ ScaleListener(CooTouchImageView cooTouchImageView, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public enum State {
        NONE,
        DRAG,
        ZOOM,
        FLING,
        ANIMATE_ZOOM
    }

    private class ZoomVariables {
        public float focusX;
        public float focusY;
        public float scale;
        public ImageView.ScaleType scaleType;

        public ZoomVariables(float floatValue11, float floatValue12, float floatValue13, ImageView.ScaleType scaleType) {
            this.scale = floatValue11;
            this.focusX = floatValue12;
            this.focusY = floatValue13;
            this.scaleType = scaleType;
        }
    }

    public CooTouchImageView(Context context) {
        super(context);
        this.doubleTapListener = null;
        this.userTouchListener = null;
        this.touchImageViewListener = null;
        setChangeImageListener(this);
        sharedConstructing(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(16)
    public void compatPostOnAnimation(Runnable runnable) {
        postOnAnimation(runnable);
    }

    private void fitImageToView() {
        Drawable drawable = getDrawable();
        if (drawable == null || drawable.getIntrinsicWidth() == 0 || drawable.getIntrinsicHeight() == 0 || this.matrix == null || this.prevMatrix == null) {
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        float floatValue11 = intrinsicWidth;
        float fMax = this.viewWidth / floatValue11;
        float floatValue12 = intrinsicHeight;
        float floatValue13 = this.viewHeight / floatValue12;
        int index = AnonymousClass1.$SwitchMap$android$widget$ImageView$ScaleType[this.mScaleType.ordinal()];
        if (index != 1) {
            if (index != 2) {
                if (index == 3) {
                    fMax = Math.min(1.0f, Math.min(fMax, floatValue13));
                    floatValue13 = fMax;
                } else if (index != 4) {
                    if (index != 5) {
                        throw new UnsupportedOperationException("TouchImageView does not support FIT_START or FIT_END");
                    }
                }
                fMax = Math.min(fMax, floatValue13);
            } else {
                fMax = Math.max(fMax, floatValue13);
            }
            floatValue13 = fMax;
        } else {
            fMax = 1.0f;
            floatValue13 = 1.0f;
        }
        int index12 = this.viewWidth;
        float floatValue14 = index12 - (fMax * floatValue11);
        int index13 = this.viewHeight;
        float floatValue15 = index13 - (floatValue13 * floatValue12);
        this.matchViewWidth = index12 - floatValue14;
        this.matchViewHeight = index13 - floatValue15;
        if (isZoomed() || this.imageRenderedAtLeastOnce) {
            if (this.prevMatchViewWidth == 0.0f || this.prevMatchViewHeight == 0.0f) {
                savePreviousImageValues();
            }
            this.prevMatrix.getValues(this.floatField9);
            float[] fArr = this.floatField9;
            float floatValue16 = this.matchViewWidth / floatValue11;
            float floatValue17 = this.normalizedScale;
            fArr[0] = floatValue16 * floatValue17;
            fArr[4] = (this.matchViewHeight / floatValue12) * floatValue17;
            float floatValue18 = fArr[2];
            float floatValue19 = fArr[5];
            translateMatrixAfterRotate(2, floatValue18, this.prevMatchViewWidth * floatValue17, getImageWidth(), this.prevViewWidth, this.viewWidth, intrinsicWidth);
            translateMatrixAfterRotate(5, floatValue19, this.prevMatchViewHeight * this.normalizedScale, getImageHeight(), this.prevViewHeight, this.viewHeight, intrinsicHeight);
            this.matrix.setValues(this.floatField9);
        } else {
            this.matrix.setScale(fMax, floatValue13);
            this.matrix.postTranslate(floatValue14 / 2.0f, floatValue15 / 2.0f);
            this.normalizedScale = 1.0f;
        }
        fixTrans();
        setImageMatrix(this.matrix);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fixScaleTrans() {
        fixTrans();
        this.matrix.getValues(this.floatField9);
        float imageWidth = getImageWidth();
        int index = this.viewWidth;
        if (imageWidth < index) {
            this.floatField9[2] = (index - getImageWidth()) / 2.0f;
        }
        float imageHeight = getImageHeight();
        int index12 = this.viewHeight;
        if (imageHeight < index12) {
            this.floatField9[5] = (index12 - getImageHeight()) / 2.0f;
        }
        this.matrix.setValues(this.floatField9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fixTrans() {
        this.matrix.getValues(this.floatField9);
        float[] fArr = this.floatField9;
        float floatValue11 = fArr[2];
        float floatValue12 = fArr[5];
        float fixTrans = getFixTrans(floatValue11, this.viewWidth, getImageWidth());
        float fixTrans2 = getFixTrans(floatValue12, this.viewHeight, getImageHeight());
        if (fixTrans == 0.0f && fixTrans2 == 0.0f) {
            return;
        }
        this.matrix.postTranslate(fixTrans, fixTrans2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFixDragTrans(float floatValue11, float floatValue12, float floatValue13) {
        if (floatValue13 <= floatValue12) {
            return 0.0f;
        }
        return floatValue11;
    }

    private float getFixTrans(float floatValue11, float floatValue12, float floatValue13) {
        float floatValue14;
        float floatValue15 = floatValue12 - floatValue13;
        if (floatValue13 <= floatValue12) {
            floatValue14 = floatValue15;
            floatValue15 = 0.0f;
        } else {
            floatValue14 = 0.0f;
        }
        if (floatValue11 < floatValue15) {
            return (-floatValue11) + floatValue15;
        }
        if (floatValue11 > floatValue14) {
            return (-floatValue11) + floatValue14;
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getImageHeight() {
        return this.matchViewHeight * this.normalizedScale;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getImageWidth() {
        return this.matchViewWidth * this.normalizedScale;
    }

    private void notifyStateChangeListener(State state) {
        OnTouchStateListener onTouchStateListener = this.touchStateListener;
        if (onTouchStateListener != null) {
            onTouchStateListener.onUpdateTouchState(state);
        }
    }

    private void savePreviousImageValues() {
        Matrix matrix = this.matrix;
        if (matrix == null || this.viewHeight == 0 || this.viewWidth == 0) {
            return;
        }
        matrix.getValues(this.floatField9);
        this.prevMatrix.setValues(this.floatField9);
        this.prevMatchViewHeight = this.matchViewHeight;
        this.prevMatchViewWidth = this.matchViewWidth;
        this.prevViewHeight = this.viewHeight;
        this.prevViewWidth = this.viewWidth;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scaleImage(double d11, float floatValue11, float floatValue12, boolean flag) {
        float floatValue13;
        float floatValue14;
        if (flag) {
            floatValue13 = this.superMinScale;
            floatValue14 = this.superMaxScale;
        } else {
            floatValue13 = this.minScale;
            floatValue14 = this.maxScale;
        }
        float floatValue15 = this.normalizedScale;
        float floatValue16 = (float) (((double) floatValue15) * d11);
        this.normalizedScale = floatValue16;
        if (floatValue16 > floatValue14) {
            this.normalizedScale = floatValue14;
            d11 = floatValue14 / floatValue15;
        } else if (floatValue16 < floatValue13) {
            this.normalizedScale = floatValue13;
            d11 = floatValue13 / floatValue15;
        }
        float floatValue17 = (float) d11;
        this.matrix.postScale(floatValue17, floatValue17, floatValue11, floatValue12);
        fixScaleTrans();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(State state) {
        this.state = state;
        notifyStateChangeListener(state);
    }

    private int setViewSize(int index, int index12, int index13) {
        if (index != Integer.MIN_VALUE) {
            return index != 0 ? index12 : index13;
        }
        return Math.min(index13, index12);
    }

    private void sharedConstructing(Context context) {
        super.setClickable(true);
        this.context = context;
        AnonymousClass1 anonymousClass1 = null;
        this.mScaleDetector = new ScaleGestureDetector(context, new ScaleListener(this, anonymousClass1));
        this.mGestureDetector = new GestureDetector(context, new GestureListener(this, anonymousClass1));
        this.matrix = new Matrix();
        this.prevMatrix = new Matrix();
        this.floatField9 = new float[9];
        this.normalizedScale = 1.0f;
        if (this.mScaleType == null) {
            this.mScaleType = ImageView.ScaleType.FIT_CENTER;
        }
        this.minScale = 1.0f;
        this.maxScale = 3.0f;
        this.superMinScale = 1.0f * 0.75f;
        this.superMaxScale = 3.0f * SUPER_MAX_MULTIPLIER;
        setImageMatrix(this.matrix);
        setScaleType(ImageView.ScaleType.MATRIX);
        setState(State.NONE);
        this.onDrawReady = false;
        super.setOnTouchListener(new PrivateOnTouchListener(this, anonymousClass1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PointF transformCoordBitmapToTouch(float floatValue11, float floatValue12) {
        float intrinsicWidth;
        float intrinsicHeight;
        this.matrix.getValues(this.floatField9);
        Drawable drawable = getDrawable();
        if (drawable != null) {
            intrinsicWidth = drawable.getIntrinsicWidth();
            intrinsicHeight = drawable.getIntrinsicHeight();
        } else {
            intrinsicWidth = 1.0f;
            intrinsicHeight = 1.0f;
        }
        return new PointF(this.floatField9[2] + (getImageWidth() * (floatValue11 / intrinsicWidth)), this.floatField9[5] + (getImageHeight() * (floatValue12 / intrinsicHeight)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PointF transformCoordTouchToBitmap(float floatValue11, float floatValue12, boolean flag) {
        float intrinsicHeight;
        float intrinsicWidth;
        this.matrix.getValues(this.floatField9);
        Drawable drawable = getDrawable();
        if (drawable != null) {
            intrinsicWidth = drawable.getIntrinsicWidth();
            intrinsicHeight = drawable.getIntrinsicHeight();
        } else {
            intrinsicHeight = 0.0f;
            intrinsicWidth = 0.0f;
        }
        float[] fArr = this.floatField9;
        float floatValue13 = fArr[2];
        float floatValue14 = fArr[5];
        float imageWidth = ((floatValue11 - floatValue13) * intrinsicWidth) / getImageWidth();
        float imageHeight = ((floatValue12 - floatValue14) * intrinsicHeight) / getImageHeight();
        if (flag) {
            imageWidth = Math.min(Math.max(imageWidth, 0.0f), intrinsicWidth);
            imageHeight = Math.min(Math.max(imageHeight, 0.0f), intrinsicHeight);
        }
        return new PointF(imageWidth, imageHeight);
    }

    private void translateMatrixAfterRotate(int index, float floatValue11, float floatValue12, float floatValue13, int index12, int index13, int index14) {
        float floatValue14 = index13;
        if (floatValue13 < floatValue14) {
            float[] fArr = this.floatField9;
            fArr[index] = (floatValue14 - (index14 * fArr[0])) * 0.5f;
        } else if (floatValue11 > 0.0f) {
            this.floatField9[index] = -((floatValue13 - floatValue14) * 0.5f);
        } else {
            this.floatField9[index] = -((((Math.abs(floatValue11) + (index12 * 0.5f)) / floatValue12) * floatValue13) - (floatValue14 * 0.5f));
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int index) {
        this.matrix.getValues(this.floatField9);
        float floatValue11 = this.floatField9[2];
        if (getImageWidth() < this.viewWidth) {
            return false;
        }
        if (floatValue11 < -1.0f || index >= 0) {
            return (Math.abs(floatValue11) + ((float) this.viewWidth)) + 1.0f < getImageWidth() || index <= 0;
        }
        return false;
    }

    public boolean canScrollHorizontallyFroyo(int index) {
        return canScrollHorizontally(index);
    }

    public float getCurrentZoom() {
        return this.normalizedScale;
    }

    @Override // android.widget.ImageView
    public Drawable getDrawable() {
        return JDFrescoEngine.getActualImageDrawable(this, super.getDrawable());
    }

    public float getMaxZoom() {
        return this.maxScale;
    }

    public float getMinZoom() {
        return this.minScale;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.mScaleType;
    }

    public PointF getScrollPosition() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        PointF pointFTransformCoordTouchToBitmap = transformCoordTouchToBitmap(this.viewWidth / 2, this.viewHeight / 2, true);
        pointFTransformCoordTouchToBitmap.x /= intrinsicWidth;
        pointFTransformCoordTouchToBitmap.y /= intrinsicHeight;
        return pointFTransformCoordTouchToBitmap;
    }

    public boolean isZoomed() {
        return this.normalizedScale != 1.0f;
    }

    @Override // com.facebook.drawee.generic.GenericDraweeHierarchy.ChangeImageListener
    public void onChangeImage() {
        fitImageToView();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        savePreviousImageValues();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        this.onDrawReady = true;
        this.imageRenderedAtLeastOnce = true;
        ZoomVariables zoomVariables = this.delayedZoomVariables;
        if (zoomVariables != null) {
            setZoom(zoomVariables.scale, zoomVariables.focusX, zoomVariables.focusY, zoomVariables.scaleType);
            this.delayedZoomVariables = null;
        }
        try {
            super.onDraw(canvas);
        } catch (Exception error11) {
            if (Log.E) {
                error11.printStackTrace();
            }
        }
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    protected void onMeasure(int index, int index12) {
        Drawable drawable = getDrawable();
        if (drawable == null || drawable.getIntrinsicWidth() == 0 || drawable.getIntrinsicHeight() == 0) {
            setMeasuredDimension(0, 0);
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        int size = View.MeasureSpec.getSize(index);
        int mode = View.MeasureSpec.getMode(index);
        int size2 = View.MeasureSpec.getSize(index12);
        int mode2 = View.MeasureSpec.getMode(index12);
        this.viewWidth = setViewSize(mode, size, intrinsicWidth);
        int viewSize = setViewSize(mode2, size2, intrinsicHeight);
        this.viewHeight = viewSize;
        setMeasuredDimension(this.viewWidth, viewSize);
        fitImageToView();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        this.normalizedScale = bundle.getFloat("saveScale");
        float[] floatArray = bundle.getFloatArray("matrix");
        this.floatField9 = floatArray;
        this.prevMatrix.setValues(floatArray);
        this.prevMatchViewHeight = bundle.getFloat("matchViewHeight");
        this.prevMatchViewWidth = bundle.getFloat("matchViewWidth");
        this.prevViewHeight = bundle.getInt("viewHeight");
        this.prevViewWidth = bundle.getInt("viewWidth");
        this.imageRenderedAtLeastOnce = bundle.getBoolean("imageRendered");
        super.onRestoreInstanceState(bundle.getParcelable("instanceState"));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putFloat("saveScale", this.normalizedScale);
        bundle.putFloat("matchViewHeight", this.matchViewHeight);
        bundle.putFloat("matchViewWidth", this.matchViewWidth);
        bundle.putInt("viewWidth", this.viewWidth);
        bundle.putInt("viewHeight", this.viewHeight);
        this.matrix.getValues(this.floatField9);
        bundle.putFloatArray("matrix", this.floatField9);
        bundle.putBoolean("imageRendered", this.imageRenderedAtLeastOnce);
        return bundle;
    }

    public void resetZoom() {
        this.normalizedScale = 1.0f;
        fitImageToView();
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        savePreviousImageValues();
        fitImageToView();
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        savePreviousImageValues();
        fitImageToView();
    }

    @Override // com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.DraweeView, android.widget.ImageView
    public void setImageResource(int index) {
        super.setImageResource(index);
        savePreviousImageValues();
        fitImageToView();
    }

    @Override // com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.DraweeView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        savePreviousImageValues();
        fitImageToView();
    }

    public void setMaxZoom(float floatValue11) {
        this.maxScale = floatValue11;
        this.superMaxScale = floatValue11 * SUPER_MAX_MULTIPLIER;
    }

    public void setMinZoom(float floatValue11) {
        this.minScale = floatValue11;
        this.superMinScale = floatValue11 * 0.75f;
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.doubleTapListener = onDoubleTapListener;
    }

    public void setOnTouchImageViewListener(OnTouchImageViewListener onTouchImageViewListener) {
        this.touchImageViewListener = onTouchImageViewListener;
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.userTouchListener = onTouchListener;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == ImageView.ScaleType.FIT_START || scaleType == ImageView.ScaleType.FIT_END) {
            throw new UnsupportedOperationException("TouchImageView does not support FIT_START or FIT_END");
        }
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.MATRIX;
        if (scaleType == scaleType2) {
            super.setScaleType(scaleType2);
            return;
        }
        this.mScaleType = scaleType;
        if (this.onDrawReady) {
            setZoom(this);
        }
    }

    public void setScrollPosition(float floatValue11, float floatValue12) {
        setZoom(this.normalizedScale, floatValue11, floatValue12);
    }

    public void setTouchStateListener(OnTouchStateListener onTouchStateListener) {
        this.touchStateListener = onTouchStateListener;
    }

    public void setZoom(float floatValue11) {
        setZoom(floatValue11, 0.5f, 0.5f);
    }

    public CooTouchImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.doubleTapListener = null;
        this.userTouchListener = null;
        this.touchImageViewListener = null;
        setChangeImageListener(this);
        sharedConstructing(context);
    }

    public void setZoom(float floatValue11, float floatValue12, float floatValue13) {
        setZoom(floatValue11, floatValue12, floatValue13, this.mScaleType);
    }

    public CooTouchImageView(Context context, AttributeSet attributeSet, int index) {
        super(context, attributeSet, index);
        this.doubleTapListener = null;
        this.userTouchListener = null;
        this.touchImageViewListener = null;
        setChangeImageListener(this);
        sharedConstructing(context);
    }

    public void setZoom(float floatValue11, float floatValue12, float floatValue13, ImageView.ScaleType scaleType) {
        if (!this.onDrawReady) {
            this.delayedZoomVariables = new ZoomVariables(floatValue11, floatValue12, floatValue13, scaleType);
            return;
        }
        if (scaleType != this.mScaleType) {
            setScaleType(scaleType);
        }
        resetZoom();
        scaleImage(floatValue11, this.viewWidth / 2, this.viewHeight / 2, true);
        this.matrix.getValues(this.floatField9);
        this.floatField9[2] = -((floatValue12 * getImageWidth()) - (this.viewWidth * 0.5f));
        this.floatField9[5] = -((floatValue13 * getImageHeight()) - (this.viewHeight * 0.5f));
        this.matrix.setValues(this.floatField9);
        fixTrans();
        setImageMatrix(this.matrix);
    }

    public void setZoom(CooTouchImageView cooTouchImageView) {
        PointF scrollPosition = cooTouchImageView.getScrollPosition();
        setZoom(cooTouchImageView.getCurrentZoom(), scrollPosition.x, scrollPosition.y, cooTouchImageView.getScaleType());
    }
}
