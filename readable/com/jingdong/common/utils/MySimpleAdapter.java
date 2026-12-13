package com.jingdong.common.utils;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.jingdong.app.util.image.JDDisplayImageOptions;
import com.jingdong.common.frame.IDestroyListener;
import com.jingdong.common.frame.IMyActivity;
import com.jingdong.common.frame.IPauseListener;
import com.jingdong.common.frame.IResumeListener;
import com.jingdong.common.lbs.gis.LocationAddressNextPageLoader;
import com.jingdong.jdsdk.utils.cache.GlobalImageCache;
import com.jingdong.sdk.oklog.OKLog;
import java.util.List;

/**
 * 逆向注释：`com/jingdong/common/utils/MySimpleAdapter.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`THUMB_TYPE_CENTER`、`THUMB_TYPE_NONE`。
 *
 * <h3>成员方法（10 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getView</code></td><td>3</td></tr>
 * <tr><td>2</td><td>public</td><td><code>isNoImage</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onDestroy</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onPause</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onResume</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>setImageProcessor</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>setNextPageLoader</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>setNoNotify</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>setNextPageLoader</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>setNextPageLoader</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class MySimpleAdapter extends SimpleBeanAdapter implements IDestroyListener, IPauseListener, IResumeListener {
    public static final int THUMB_TYPE_CENTER = 1;
    public static final int THUMB_TYPE_NONE = 0;
    private ImageProcessor mImageProcessor;
    private boolean noNotify;

    public interface ImageProcessor {
        Bitmap create(ImageUtil.InputWay inputWay, GlobalImageCache.BitmapDigest bitmapDigest);

        void show(SimpleBeanAdapter.SubViewHolder subViewHolder, GlobalImageCache.ImageState imageState);

        void stop();
    }

    public MySimpleAdapter(IMyActivity iMyActivity, List<?> list, int index, String[] strArr, int[] iArr) {
        this(iMyActivity, list, index, strArr, iArr, true);
    }

    @Override // com.jingdong.common.utils.SimpleBeanAdapter, android.widget.Adapter
    public View getView(int index, View view, ViewGroup viewGroup) {
        if (OKLog.D) {
            OKLog.d(MySimpleAdapter.class.getName(), "position = " + index + " convertView = " + view + " -->> ");
        }
        View view2 = super.getView(index, view, viewGroup);
        if (OKLog.D) {
            OKLog.d(MySimpleAdapter.class.getName(), "position = " + index + " view = " + view2 + " -->> ");
        }
        return view2;
    }

    public boolean isNoImage() {
        return isAllowNoImage() && NoImageUtils.needNoImage();
    }

    @Override // com.jingdong.common.frame.IDestroyListener
    public void onDestroy() {
        gc();
    }

    @Override // com.jingdong.common.frame.IPauseListener
    public void onPause() {
        ImageProcessor imageProcessor = this.mImageProcessor;
        if (imageProcessor != null) {
            imageProcessor.stop();
        }
    }

    @Override // com.jingdong.common.frame.IResumeListener
    public void onResume() {
        if (this.noNotify) {
            return;
        }
        notifyDataSetChanged();
    }

    public void setImageProcessor(ImageProcessor imageProcessor) {
        this.mImageProcessor = imageProcessor;
    }

    public void setNextPageLoader(LocationAddressNextPageLoader locationAddressNextPageLoader) {
    }

    public void setNoNotify(boolean flag) {
        this.noNotify = flag;
    }

    public MySimpleAdapter(IMyActivity iMyActivity, List<?> list, int index, String[] strArr, int[] iArr, int index12, float floatValue11, float floatValue12) {
        this(iMyActivity, list, index, strArr, iArr);
    }

    public void setNextPageLoader(FastjsonNextPageLoader fastjsonNextPageLoader) {
    }

    public MySimpleAdapter(IMyActivity iMyActivity, List<?> list, int index, String[] strArr, int[] iArr, boolean flag) {
        this(iMyActivity, list, index, strArr, iArr, flag, null);
    }

    public void setNextPageLoader(NextPageLoader nextPageLoader) {
    }

    public MySimpleAdapter(IMyActivity iMyActivity, List<?> list, int index, String[] strArr, int[] iArr, boolean flag, JDDisplayImageOptions jDDisplayImageOptions) {
        super(iMyActivity.getThisActivity(), list, index, strArr, iArr, jDDisplayImageOptions);
        this.noNotify = false;
        if (flag) {
            iMyActivity.addDestroyListener(this);
            iMyActivity.addPauseListener(this);
            iMyActivity.addResumeListener(this);
        }
    }
}
