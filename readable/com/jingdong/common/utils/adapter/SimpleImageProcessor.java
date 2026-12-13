package com.jingdong.common.utils.adapter;

import android.graphics.Bitmap;
import android.widget.AdapterView;
import com.jingdong.common.BaseApplication;
import com.jingdong.common.utils.ImageUtil;
import com.jingdong.common.utils.MySimpleAdapter;
import com.jingdong.common.utils.SimpleBeanAdapter;
import com.jingdong.jdsdk.utils.cache.GlobalImageCache;
import com.jingdong.sdk.oklog.OKLog;
import java.util.LinkedList;
import java.util.NoSuchElementException;

/**
 * 逆向注释：`com/jingdong/common/utils/adapter/SimpleImageProcessor.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（13 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>clear</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onCompleted</code></td><td>0</td></tr>
 * <tr><td>3</td><td>private</td><td><code>findDuplcated</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getMaxCapicity</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>pop</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>push</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>setMaxCapibity</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>create</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>judgeVisibleItemCount</code></td><td>1</td></tr>
 * <tr><td>10</td><td>protected</td><td><code>loadImage</code></td><td>2</td></tr>
 * <tr><td>11</td><td>protected</td><td><code>provideUIRunnable</code></td><td>2</td></tr>
 * <tr><td>12</td><td>public</td><td><code>show</code></td><td>2</td></tr>
 * <tr><td>13</td><td>public</td><td><code>stop</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class SimpleImageProcessor implements MySimpleAdapter.ImageProcessor {
    private static final String TAG = "SimpleImageProcessor";
    private LIFOImageLoaderTaskController mController = new LIFOImageLoaderTaskController();

    public static class LIFOImageLoaderTaskController implements OnLoadCompleteListener {
        private static final int MAX_TASK_NUM = 6;
        private int runningCount = 0;
        private SizeLimitedStack<ImageLoader> lifoQueue = new SizeLimitedStack<>(6);

        LIFOImageLoaderTaskController() {
        }

        public void clear() {
            this.lifoQueue.clear();
        }

        void executeNext() {
            ImageLoader imageLoaderPop = this.lifoQueue.pop();
            if (imageLoaderPop != null) {
                this.runningCount++;
                if (OKLog.D) {
                    OKLog.d(SimpleImageProcessor.TAG, "executeNext() running count " + this.runningCount);
                }
                if (OKLog.D) {
                    OKLog.d(SimpleImageProcessor.TAG, "executeNext() run  " + imageLoaderPop);
                }
                imageLoaderPop.load();
            }
        }

        void offerTask(ImageLoader imageLoader) {
            this.lifoQueue.push(imageLoader);
            if (OKLog.D) {
                OKLog.d(SimpleImageProcessor.TAG, "offerTask() running count " + this.runningCount);
            }
            executeNext();
        }

        @Override // com.jingdong.common.utils.adapter.SimpleImageProcessor.OnLoadCompleteListener
        public void onCompleted() {
            this.runningCount--;
            if (OKLog.D) {
                OKLog.d(SimpleImageProcessor.TAG, "onCompleted() running count " + this.runningCount);
            }
            executeNext();
        }

        void setMaxTaskNum(int index) {
            if (index > this.lifoQueue.getMaxCapicity()) {
                this.lifoQueue.setMaxCapibity(index);
            }
        }
    }

    public interface OnLoadCompleteListener {
        void onCompleted();
    }

    public static class SizeLimitedStack<E> {
        private LinkedList<E> list = new LinkedList<>();
        private int maxCapicity;

        SizeLimitedStack(int index) {
            this.maxCapicity = index;
        }

        private E findDuplcated(E error11) {
            for (E error12 : this.list) {
                if (error12.equals(error11)) {
                    return error12;
                }
            }
            return null;
        }

        public synchronized void clear() {
            this.list.clear();
        }

        public int getMaxCapicity() {
            return this.maxCapicity;
        }

        public synchronized E pop() {
            E last;
            try {
                last = this.list.getLast();
                this.list.remove(last);
            } catch (NoSuchElementException unused) {
                return null;
            }
            return last;
        }

        public synchronized void push(E error11) {
            E eFindDuplcated = findDuplcated(error11);
            if (eFindDuplcated != null) {
                if (eFindDuplcated != this.list.getLast()) {
                    this.list.remove(eFindDuplcated);
                    this.list.add(error11);
                }
                return;
            }
            while (this.list.size() >= this.maxCapicity) {
                try {
                    E first = this.list.getFirst();
                    this.list.remove(first);
                    if (OKLog.D && first != null) {
                        OKLog.d(SimpleImageProcessor.TAG, "remove the oldest one,pos= " + first);
                    }
                } catch (NoSuchElementException unused) {
                }
            }
            if (OKLog.D) {
                OKLog.d(SimpleImageProcessor.TAG, "add the new one,pos= " + error11);
            }
            this.list.add(error11);
        }

        public void setMaxCapibity(int index) {
            this.maxCapicity = index;
        }
    }

    @Override // com.jingdong.common.utils.MySimpleAdapter.ImageProcessor
    public Bitmap create(ImageUtil.InputWay inputWay, GlobalImageCache.BitmapDigest bitmapDigest) {
        return ImageUtil.createBitmap(inputWay, bitmapDigest);
    }

    public void judgeVisibleItemCount(AdapterView adapterView) {
        String text;
        if (adapterView != null) {
            int childCount = adapterView.getChildCount();
            this.mController.setMaxTaskNum((int) (((double) childCount) * 1.5d));
            if (!OKLog.D) {
                return;
            }
            text = "SimpleImageProcessor.judgeVisibleItemCount() " + childCount;
        } else if (!OKLog.D) {
            return;
        } else {
            text = "SimpleImageProcessor.judgeVisibleItemCount() null adapterView!";
        }
        OKLog.d(TAG, text);
    }

    protected void loadImage(SimpleBeanAdapter.SubViewHolder subViewHolder, GlobalImageCache.ImageState imageState) {
        if (OKLog.D) {
            OKLog.d(TAG, "loadImage() load image for " + subViewHolder.getPosition());
        }
        try {
            judgeVisibleItemCount(subViewHolder.getAdapter().getAdapterHelper().getAdapterView());
        } catch (Exception unused) {
        }
        LIFOImageLoaderTaskController lIFOImageLoaderTaskController = this.mController;
        lIFOImageLoaderTaskController.offerTask(new ImageLoader(subViewHolder, imageState, this, lIFOImageLoaderTaskController));
    }

    protected UIRunnable provideUIRunnable(SimpleBeanAdapter.SubViewHolder subViewHolder, GlobalImageCache.ImageState imageState) {
        return new UIRunnable(subViewHolder, imageState);
    }

    @Override // com.jingdong.common.utils.MySimpleAdapter.ImageProcessor
    public void show(SimpleBeanAdapter.SubViewHolder subViewHolder, GlobalImageCache.ImageState imageState) {
        if (OKLog.D) {
            OKLog.d(SimpleImageProcessor.class.getName(), "show() position = " + subViewHolder.getPosition() + " -->> ");
        }
        if (subViewHolder.getSubView() == null && subViewHolder.getAdapter().getAdapterHelper().getAdapterView().getChildCount() < 1) {
            if (OKLog.D) {
                OKLog.d(SimpleImageProcessor.class.getName(), "show() sleep 200 -->> ");
            }
            try {
                Thread.sleep(200L);
            } catch (InterruptedException unused) {
            }
        }
        if (Thread.currentThread() == BaseApplication.getUiThread()) {
            if (OKLog.D) {
                OKLog.d(SimpleImageProcessor.class.getName(), "show() uiThread true -->> ");
            }
            provideUIRunnable(subViewHolder, imageState).run();
        } else {
            if (OKLog.D) {
                OKLog.d(SimpleImageProcessor.class.getName(), "show() uiThread false -->> ");
            }
            subViewHolder.getAdapter().UIWorkCentralized(provideUIRunnable(subViewHolder, imageState));
        }
        Object moreParameter = subViewHolder.getMoreParameter(SimpleBeanAdapter.SubViewHolder.MORE_PARAMETER_LOADED);
        boolean zBooleanValue = (moreParameter == null || !(moreParameter instanceof Boolean)) ? false : ((Boolean) moreParameter).booleanValue();
        if (zBooleanValue) {
            subViewHolder.putMoreParameter(SimpleBeanAdapter.SubViewHolder.MORE_PARAMETER_LOADED, Boolean.FALSE);
        }
        if (OKLog.D) {
            OKLog.d(SimpleImageProcessor.class.getName(), "show() is.getState() -->> " + imageState.getState());
            OKLog.d(SimpleImageProcessor.class.getName(), "show() loaded -->> " + zBooleanValue);
        }
        if ((imageState.getState() == 0 || 2 == imageState.getState()) && !zBooleanValue) {
            if (OKLog.D) {
                OKLog.d(SimpleImageProcessor.class.getName(), "STATE_NONE or STATE_FAILURE position = " + subViewHolder.getPosition() + " -->> ");
            }
            loadImage(subViewHolder, imageState);
        }
    }

    @Override // com.jingdong.common.utils.MySimpleAdapter.ImageProcessor
    public void stop() {
        if (OKLog.D) {
            OKLog.d(TAG, "ImageProcessor.stop()");
        }
        this.mController.clear();
    }
}
