package com.jingdong.jdsdk.image;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.logging.FLog;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.R;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.image.CloseableAnimatedImage;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.jd.mobile.image.ConfigHelper;
import com.jd.mobile.image.ImageDisplayProcessor;
import com.jd.mobile.image.JDFrescoEngine;
import com.jd.mobile.image.utils.SDKUtil;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.JdImageToolKit;
import com.jingdong.app.util.image.JDDisplayImageOptions;
import com.jingdong.app.util.image.assist.JDFailReason;
import com.jingdong.app.util.image.assist.JDFailType;
import com.jingdong.app.util.image.listener.JDImageLoadingListener;
import com.jingdong.app.util.image.placeholder.JDPlaceholderDrawable;
import com.jingdong.common.utils.JDImageUtils;
import com.jingdong.jdsdk.widget.ExceptionDrawable;
import fq.RequestExtraContext;
import java.io.File;
import java.util.List;

/**
 * 逆向注释：`com/jingdong/jdsdk/image/JDFrescoUtils.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（35 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>onLongClick</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onLoadingCancelled</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onLoadingComplete</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onLoadingFailed</code></td><td>3</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onLoadingStarted</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>onCancelled</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>onFailure</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>onFinalImageSet</code></td><td>4</td></tr>
 * <tr><td>9</td><td>public</td><td><code>onIntermediateImageSet</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>onSubmit</code></td><td>2</td></tr>
 * <tr><td>11</td><td>private</td><td><code>a</code></td><td>1</td></tr>
 * <tr><td>12</td><td>protected</td><td><code>onCancelImpl</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>onFailureImpl</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>onNewResultImpl</code></td><td>1</td></tr>
 * <tr><td>15</td><td>protected</td><td><code>onCancelImpl</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>onFailureImpl</code></td><td>1</td></tr>
 * <tr><td>17</td><td>protected</td><td><code>onNewResultImpl</code></td><td>1</td></tr>
 * <tr><td>18</td><td>private</td><td><code>OptionToGenericDraweeHierarchy</code></td><td>4</td></tr>
 * <tr><td>19</td><td>public</td><td><code>cancelDisplayTask</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>clearDiskCache</code></td><td>0</td></tr>
 * <tr><td>21</td><td>public</td><td><code>clearMemoryCache</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>createRequestByOption</code></td><td>4</td></tr>
 * <tr><td>23</td><td>public</td><td><code>destory</code></td><td>0</td></tr>
 * <tr><td>24</td><td>public</td><td><code>disPlayImage</code></td><td>5</td></tr>
 * <tr><td>25</td><td>public</td><td><code>displayImageOnlyCache</code></td><td>4</td></tr>
 * <tr><td>26</td><td>public</td><td><code>getControllerListener</code></td><td>4</td></tr>
 * <tr><td>27</td><td>public</td><td><code>getDiskCacheDir</code></td><td>0</td></tr>
 * <tr><td>28</td><td>public</td><td><code>getDraweeController</code></td><td>3</td></tr>
 * <tr><td>29</td><td>public</td><td><code>getImageDirCacheFile</code></td><td>1</td></tr>
 * <tr><td>30</td><td>public</td><td><code>isLocalPicture</code></td><td>1</td></tr>
 * <tr><td>31</td><td>public</td><td><code>loadImage</code></td><td>4</td></tr>
 * <tr><td>32</td><td>public</td><td><code>loadImageToDiskCache</code></td><td>3</td></tr>
 * <tr><td>33</td><td>public</td><td><code>needNoImage</code></td><td>0</td></tr>
 * <tr><td>34</td><td>public</td><td><code>resetWidthOrHeight</code></td><td>2</td></tr>
 * <tr><td>35</td><td>public</td><td><code>clearMemoryCache</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDFrescoUtils {
    private static String TAG = "JDFrescoUtils";

    class JdImageLoadingListenerWrapper implements JDImageLoadingListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ JDImageLoadingListener field40335;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SimpleDraweeView field40336;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String field40337;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ JDDisplayImageOptions field40338;

        /* JADX INFO: renamed from: com.jingdong.jdsdk.image.JDFrescoUtils$a$a, reason: collision with other inner class name */
        class ViewOnLongClickListenerC0650a implements View.OnLongClickListener {
            ViewOnLongClickListenerC0650a() {
            }

            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                JdImageLoadingListenerWrapper aVar = JdImageLoadingListenerWrapper.this;
                ImageRequest imageRequestCreateRequestByOption = JDFrescoUtils.createRequestByOption(aVar.field40337, aVar.field40338, ImageRequest.RequestLevel.FULL_FETCH, aVar.field40336);
                JdImageLoadingListenerWrapper aVar2 = JdImageLoadingListenerWrapper.this;
                JdImageLoadingListenerWrapper.this.field40336.setController(JDFrescoUtils.getDraweeController(imageRequestCreateRequestByOption, JdImageLoadingListenerWrapper.this.field40336, JDFrescoUtils.getControllerListener(aVar2.field40337, aVar2.field40336, aVar2.field40335, imageRequestCreateRequestByOption)));
                return true;
            }
        }

        JdImageLoadingListenerWrapper(JDImageLoadingListener jDImageLoadingListener, SimpleDraweeView simpleDraweeView, String text2, JDDisplayImageOptions jDDisplayImageOptions) {
            this.field40335 = jDImageLoadingListener;
            this.field40336 = simpleDraweeView;
            this.field40337 = text2;
            this.field40338 = jDDisplayImageOptions;
        }

        @Override // com.jingdong.app.util.image.listener.JDImageLoadingListener
        public void onLoadingCancelled(String text2, View view) {
            JDImageLoadingListener jDImageLoadingListener = this.field40335;
            if (jDImageLoadingListener != null) {
                jDImageLoadingListener.onLoadingCancelled(text2, view);
            }
        }

        @Override // com.jingdong.app.util.image.listener.JDImageLoadingListener
        public void onLoadingComplete(String text2, View view, Bitmap bitmap) {
            JDImageLoadingListener jDImageLoadingListener = this.field40335;
            if (jDImageLoadingListener != null) {
                jDImageLoadingListener.onLoadingComplete(text2, view, bitmap);
            }
            this.field40336.setOnLongClickListener(null);
            this.field40336.setLongClickable(false);
        }

        @Override // com.jingdong.app.util.image.listener.JDImageLoadingListener
        public void onLoadingFailed(String text2, View view, JDFailReason jDFailReason) {
            this.field40336.setOnLongClickListener(new ViewOnLongClickListenerC0650a());
            JDImageLoadingListener jDImageLoadingListener = this.field40335;
            if (jDImageLoadingListener != null) {
                jDImageLoadingListener.onLoadingFailed(this.field40337, this.field40336, new JDFailReason(JDFailType.UNKNOWN, null));
            }
        }

        @Override // com.jingdong.app.util.image.listener.JDImageLoadingListener
        public void onLoadingStarted(String text2, View view) {
            JDImageLoadingListener jDImageLoadingListener = this.field40335;
            if (jDImageLoadingListener != null) {
                jDImageLoadingListener.onLoadingStarted(text2, view);
            }
        }
    }

    class JdImageLoadingListenerDelegate extends BaseControllerListener<ImageInfo> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ JDImageLoadingListener field40340;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String field40341;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ SimpleDraweeView field40342;

        JdImageLoadingListenerDelegate(JDImageLoadingListener jDImageLoadingListener, String text2, SimpleDraweeView simpleDraweeView) {
            this.field40340 = jDImageLoadingListener;
            this.field40341 = text2;
            this.field40342 = simpleDraweeView;
        }

        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
        public void onCancelled() {
            FLog.d(JDFrescoUtils.TAG, "load cancelled:" + this.field40341);
            JDImageLoadingListener jDImageLoadingListener = this.field40340;
            if (jDImageLoadingListener != null) {
                jDImageLoadingListener.onLoadingCancelled(this.field40341, this.field40342);
            }
        }

        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
        public void onFailure(String text2, Throwable error2) {
            JDImageLoadingListener jDImageLoadingListener = this.field40340;
            if (jDImageLoadingListener != null) {
                jDImageLoadingListener.onLoadingFailed(this.field40341, this.field40342, new JDFailReason(JDFailType.UNKNOWN, error2));
            }
            FLog.d(JDFrescoUtils.TAG, "load failure:" + this.field40341);
            error2.printStackTrace();
        }

        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
        public void onFinalImageSet(String text2, @Nullable ImageInfo imageInfo, @Nullable Animatable animatable, Drawable drawable) {
            JDImageLoadingListener jDImageLoadingListener = this.field40340;
            if (imageInfo == null) {
                if (jDImageLoadingListener != null) {
                    jDImageLoadingListener.onLoadingFailed(this.field40341, this.field40342, new JDFailReason(JDFailType.UNKNOWN, null));
                    return;
                }
                return;
            }
            if (jDImageLoadingListener != null) {
                jDImageLoadingListener.onLoadingComplete(this.field40341, this.field40342, jdimagetoolkit.p.c.b(drawable, imageInfo.getWidth(), imageInfo.getHeight()));
            }
            if ((this.field40342.getLayoutParams().width == -2 || this.field40342.getLayoutParams().height == -2) && this.field40342.getAspectRatio() == 0.0f) {
                JDFrescoUtils.resetWidthOrHeight(imageInfo, this.field40342);
            }
        }

        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
        public void onIntermediateImageSet(String text2, @Nullable ImageInfo imageInfo) {
        }

        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
        public void onSubmit(String text2, Object obj) {
            JDImageLoadingListener jDImageLoadingListener = this.field40340;
            if (jDImageLoadingListener != null) {
                jDImageLoadingListener.onLoadingStarted(this.field40341, this.field40342);
            }
        }
    }

    class c extends BaseControllerListener<ImageInfo> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ JDImageLoadingListener field40343;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String field40344;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ SimpleDraweeView field40345;

        c(JDImageLoadingListener jDImageLoadingListener, String text2, SimpleDraweeView simpleDraweeView) {
            this.field40343 = jDImageLoadingListener;
            this.field40344 = text2;
            this.field40345 = simpleDraweeView;
        }

        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
        public void onCancelled() {
            JDImageLoadingListener jDImageLoadingListener = this.field40343;
            if (jDImageLoadingListener != null) {
                jDImageLoadingListener.onLoadingCancelled(this.field40344, this.field40345);
            }
        }

        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
        public void onFailure(String text2, Throwable error2) {
            JDImageLoadingListener jDImageLoadingListener = this.field40343;
            if (jDImageLoadingListener != null) {
                jDImageLoadingListener.onLoadingFailed(this.field40344, this.field40345, new JDFailReason(JDFailType.UNKNOWN, error2));
            }
        }

        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
        public void onFinalImageSet(String text2, @Nullable ImageInfo imageInfo, @Nullable Animatable animatable, Drawable drawable) {
            JDImageLoadingListener jDImageLoadingListener = this.field40343;
            if (imageInfo == null) {
                if (jDImageLoadingListener != null) {
                    jDImageLoadingListener.onLoadingFailed(this.field40344, this.field40345, new JDFailReason(JDFailType.UNKNOWN, null));
                    return;
                }
                return;
            }
            if (jDImageLoadingListener != null) {
                jDImageLoadingListener.onLoadingComplete(this.field40344, this.field40345, jdimagetoolkit.p.c.b(drawable, imageInfo.getWidth(), imageInfo.getHeight()));
            }
            if ((this.field40345.getLayoutParams().width == -2 || this.field40345.getLayoutParams().height == -2) && this.field40345.getAspectRatio() == 0.0f) {
                JDFrescoUtils.resetWidthOrHeight(imageInfo, this.field40345);
            }
        }

        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
        public void onIntermediateImageSet(String text2, @Nullable ImageInfo imageInfo) {
        }

        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
        public void onSubmit(String text2, Object obj) {
            JDImageLoadingListener jDImageLoadingListener = this.field40343;
            if (jDImageLoadingListener != null) {
                jDImageLoadingListener.onLoadingStarted(this.field40344, this.field40345);
            }
        }
    }

    class d extends BaseDataSubscriber<CloseableReference<CloseableImage>> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ JDImageLoadingListener field40346;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String field40347;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ ImageView field40348;

        d(JDImageLoadingListener jDImageLoadingListener, String text2, ImageView imageView) {
            this.field40346 = jDImageLoadingListener;
            this.field40347 = text2;
            this.field40348 = imageView;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0049 A[Catch: all -> 0x0022, TRY_LEAVE, TryCatch #0 {all -> 0x0022, blocks: (B:4:0x0008, B:14:0x0045, B:16:0x0049, B:7:0x0013, B:9:0x0017, B:12:0x0024), top: B:21:0x0008 }] */
        private void getAByDataSource(DataSource<CloseableReference<CloseableImage>> dataSource) {
            Bitmap bitmapCreateBitmap;
            JDImageLoadingListener jDImageLoadingListener;
            CloseableReference<CloseableImage> result = dataSource.getResult();
            if (result != null) {
                try {
                    CloseableImage closeableImage = result.get();
                    if (!(closeableImage instanceof CloseableAnimatedImage)) {
                        if (closeableImage instanceof CloseableBitmap) {
                            bitmapCreateBitmap = Bitmap.createBitmap(((CloseableBitmap) closeableImage).getUnderlyingBitmap());
                        } else {
                            FLog.d(JDFrescoUtils.TAG, "Unsupported image type: " + closeableImage.getClass().getName());
                        }
                        jDImageLoadingListener = this.field40346;
                        if (jDImageLoadingListener != null) {
                            jDImageLoadingListener.onLoadingComplete(this.field40347, this.field40348, bitmapCreateBitmap);
                        }
                    }
                    bitmapCreateBitmap = null;
                    jDImageLoadingListener = this.field40346;
                    if (jDImageLoadingListener != null) {
                        jDImageLoadingListener.onLoadingComplete(this.field40347, this.field40348, bitmapCreateBitmap);
                    }
                } finally {
                    result.close();
                }
            }
        }

        @Override // com.facebook.datasource.BaseDataSubscriber
        protected void onCancelImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
            JDImageLoadingListener jDImageLoadingListener = this.field40346;
            if (jDImageLoadingListener != null) {
                jDImageLoadingListener.onLoadingCancelled(this.field40347, this.field40348);
            }
        }

        @Override // com.facebook.datasource.BaseDataSubscriber
        public void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
            Throwable failureCause = dataSource.getFailureCause();
            JDImageLoadingListener jDImageLoadingListener = this.field40346;
            if (jDImageLoadingListener != null) {
                jDImageLoadingListener.onLoadingFailed(this.field40347, this.field40348, new JDFailReason(JDFailType.UNKNOWN, failureCause));
            }
        }

        @Override // com.facebook.datasource.BaseDataSubscriber
        public void onNewResultImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
            try {
                getAByDataSource(dataSource);
            } catch (Throwable unused) {
                onFailureImpl(dataSource);
            }
        }
    }

    class error extends BaseDataSubscriber<Void> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ JDImageLoadingListener field40349;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String field40350;

        error(JDImageLoadingListener jDImageLoadingListener, String text2) {
            this.field40349 = jDImageLoadingListener;
            this.field40350 = text2;
        }

        @Override // com.facebook.datasource.BaseDataSubscriber
        protected void onCancelImpl(DataSource<Void> dataSource) {
            JDImageLoadingListener jDImageLoadingListener = this.field40349;
            if (jDImageLoadingListener != null) {
                jDImageLoadingListener.onLoadingCancelled(this.field40350, null);
            }
        }

        @Override // com.facebook.datasource.BaseDataSubscriber
        public void onFailureImpl(DataSource<Void> dataSource) {
            Throwable failureCause = dataSource.getFailureCause();
            JDImageLoadingListener jDImageLoadingListener = this.field40349;
            if (jDImageLoadingListener != null) {
                jDImageLoadingListener.onLoadingFailed(this.field40350, null, new JDFailReason(JDFailType.UNKNOWN, failureCause));
            }
        }

        @Override // com.facebook.datasource.BaseDataSubscriber
        protected void onNewResultImpl(DataSource<Void> dataSource) {
            JDImageLoadingListener jDImageLoadingListener = this.field40349;
            if (jDImageLoadingListener != null) {
                jDImageLoadingListener.onLoadingComplete(this.field40350, null, null);
            }
        }
    }

    private static GenericDraweeHierarchy OptionToGenericDraweeHierarchy(String text2, SimpleDraweeView simpleDraweeView, JDDisplayImageOptions jDDisplayImageOptions, boolean flag) {
        Drawable imageOnFail;
        Drawable imageOnLoading;
        Drawable jDPlaceholderDrawable;
        int noImageTextSize;
        int noImageTextGap;
        GenericDraweeHierarchyBuilder builder = simpleDraweeView.getHierarchy().getBuilder();
        if (jDDisplayImageOptions != null) {
            if (jDDisplayImageOptions.getColorFilter() != null) {
                builder.setActualImageColorFilter(jDDisplayImageOptions.getColorFilter());
            }
            builder.setFadeDuration(jDDisplayImageOptions.getFadeDurationMs());
            if (jDDisplayImageOptions.getRoundingParams() != null) {
                builder.setRoundingParams(jDDisplayImageOptions.getRoundingParams());
            }
            if (builder.getRoundingParams() != null) {
                builder.getRoundingParams().setPaintFilterBitmap(true);
            }
            Resources resources = Fresco.getContext().getResources();
            int placeholder = jDDisplayImageOptions.getPlaceholder();
            if (placeholder <= 0 || placeholder > 23) {
                jDPlaceholderDrawable = placeholder != 0 ? resources.getDrawable(placeholder) : null;
            } else {
                jDPlaceholderDrawable = new JDPlaceholderDrawable(placeholder, builder.getRoundingParams());
            }
            try {
                imageOnLoading = jDDisplayImageOptions.getImageOnLoading(resources);
                try {
                    imageOnLoading = jdimagetoolkit.p.c.c(imageOnLoading);
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                imageOnLoading = null;
            }
            try {
                imageOnFail = jDDisplayImageOptions.getImageOnFail(resources);
                try {
                    imageOnFail = jdimagetoolkit.p.c.c(imageOnFail);
                } catch (Throwable unused3) {
                }
            } catch (Throwable unused4) {
                imageOnFail = null;
            }
        } else {
            imageOnFail = null;
            imageOnLoading = null;
            jDPlaceholderDrawable = null;
        }
        if (jDPlaceholderDrawable == null) {
            jDPlaceholderDrawable = new JDPlaceholderDrawable(17, builder.getRoundingParams());
        }
        ScalingUtils.ScaleType scaleTypeA = simpleDraweeView.getScaleType() != null ? jdimagetoolkit.p.a.a(simpleDraweeView.getScaleType()) : null;
        if (scaleTypeA != null) {
            builder.setActualImageScaleType(scaleTypeA);
        }
        if (imageOnFail != null) {
            builder.setFailureImage(imageOnFail, scaleTypeA);
        } else if (flag) {
            builder.setFailureImage(jDPlaceholderDrawable, scaleTypeA);
        }
        if (JdImageToolKit.getEngine().getImageControllerImpl().needNoImage()) {
            String string = JdImageToolKit.getEngine().getApplicationContext().getString(R.string.image_need_long_click);
            if (jDDisplayImageOptions != null) {
                if (!TextUtils.isEmpty(jDDisplayImageOptions.getNoImageText())) {
                    string = jDDisplayImageOptions.getNoImageText();
                }
                noImageTextSize = jDDisplayImageOptions.getNoImageTextSize();
                noImageTextGap = jDDisplayImageOptions.getNoImageTextGap();
            } else {
                noImageTextSize = -1;
                noImageTextGap = -1;
            }
            builder.setFailureImage(new ExceptionDrawable(string, noImageTextSize, noImageTextGap), scaleTypeA);
        } else if (imageOnLoading != null) {
            builder.setPlaceholderImage(imageOnLoading, scaleTypeA);
        } else if (flag) {
            builder.setPlaceholderImage(jDPlaceholderDrawable, scaleTypeA);
        }
        GenericDraweeHierarchy genericDraweeHierarchyBuild = builder.build();
        genericDraweeHierarchyBuild.setChangeImageListener(simpleDraweeView.getChangeImageListener());
        return genericDraweeHierarchyBuild;
    }

    @Deprecated
    public static void cancelDisplayTask(ImageView imageView) {
        if (imageView instanceof SimpleDraweeView) {
            ((SimpleDraweeView) imageView).setController(null);
        }
    }

    @Deprecated
    public static void clearDiskCache() {
        Fresco.clearDiskCache();
    }

    @Deprecated
    public static void clearMemoryCache() {
        Fresco.clearMemoryCache();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ImageRequest createRequestByOption(String text2, JDDisplayImageOptions jDDisplayImageOptions, ImageRequest.RequestLevel requestLevel, ImageView imageView) {
        boolean zIsCacheOnDisk = jDDisplayImageOptions.isCacheOnDisk();
        boolean zIsCacheInMemory = jDDisplayImageOptions.isCacheInMemory();
        FLog.d(TAG, "cacheOnDisk:" + zIsCacheOnDisk + ",cacheInMemory:" + zIsCacheInMemory + ",uri:" + text2);
        if (TextUtils.isEmpty(text2)) {
            text2 = JDImageUtils.FAKE_URI_EMPTY;
        }
        ImageRequestBuilder requestPriority = ImageRequestBuilder.newBuilderWithSource(Uri.parse(text2)).setLowestPermittedRequestLevel(requestLevel).setAutoRotateEnabled(jDDisplayImageOptions.isConsiderExifParams()).setPostprocessor(jDDisplayImageOptions.getPostProcessor()).setIsUseThumbnail(jDDisplayImageOptions.isUseThumbnail()).setReferer(jDDisplayImageOptions.getReferer()).setRequestPriority(jDDisplayImageOptions.getRequestPriority());
        if (!jDDisplayImageOptions.isCacheOnDisk()) {
            requestPriority.disableDiskCache();
        }
        if (!jDDisplayImageOptions.isCacheInMemory()) {
            requestPriority.disableMemoryCache();
        }
        if (jDDisplayImageOptions.isScale()) {
            jDDisplayImageOptions.setResizeOptions(jdimagetoolkit.p.a.b(imageView));
        }
        requestPriority.setResizeOptions(jDDisplayImageOptions.getResizeOptions());
        ImageDecodeOptionsBuilder<? extends ImageDecodeOptionsBuilder<?>> imageDecodeOptionsBuilderB = SDKUtil.b();
        if (jDDisplayImageOptions.getBitmapConfig() != null) {
            imageDecodeOptionsBuilderB.setBitmapConfig(jDDisplayImageOptions.getBitmapConfig());
        }
        if (jDDisplayImageOptions.isUsingJavaGifDecoder()) {
            imageDecodeOptionsBuilderB.setCustomImageDecoder(new n1.a());
        }
        if (jDDisplayImageOptions.isForceStaticImage()) {
            imageDecodeOptionsBuilderB.setForceStaticImage(true);
        }
        requestPriority.setImageDecodeOptions(imageDecodeOptionsBuilderB.build());
        requestPriority.setAutoPlayAnimations(jDDisplayImageOptions.isAutoPlayAnimations());
        if (jDDisplayImageOptions.getNetworkImageRequestListener() != null) {
            requestPriority.setRequestListener(jDDisplayImageOptions.getNetworkImageRequestListener());
        }
        return requestPriority.build();
    }

    @Deprecated
    public static void destory() {
        Fresco.destory();
    }

    public static void disPlayImage(String text2, SimpleDraweeView simpleDraweeView, JDDisplayImageOptions jDDisplayImageOptions, boolean flag, JDImageLoadingListener jDImageLoadingListener) {
        if (simpleDraweeView == null) {
            return;
        }
        if (JdImageToolKit.getEngine().getImageControllerImpl().needNoImage()) {
            displayImageOnlyCache(text2, simpleDraweeView, jDDisplayImageOptions, new JdImageLoadingListenerWrapper(jDImageLoadingListener, simpleDraweeView, text2, jDDisplayImageOptions));
            return;
        }
        ImageRequest imageRequestCreateRequestByOption = createRequestByOption(text2, jDDisplayImageOptions, ImageRequest.RequestLevel.FULL_FETCH, simpleDraweeView);
        DraweeController draweeController = getDraweeController(imageRequestCreateRequestByOption, simpleDraweeView, getControllerListener(text2, simpleDraweeView, jDImageLoadingListener, imageRequestCreateRequestByOption));
        simpleDraweeView.setHierarchy(OptionToGenericDraweeHierarchy(text2, simpleDraweeView, jDDisplayImageOptions, flag));
        simpleDraweeView.setController(draweeController);
    }

    @Deprecated
    public static void displayImageOnlyCache(String text2, SimpleDraweeView simpleDraweeView, JDDisplayImageOptions jDDisplayImageOptions, JDImageLoadingListener jDImageLoadingListener) {
        DraweeController draweeController = getDraweeController(createRequestByOption(text2, jDDisplayImageOptions, isLocalPicture(text2) ? ImageRequest.RequestLevel.FULL_FETCH : ImageRequest.RequestLevel.DISK_CACHE, simpleDraweeView), simpleDraweeView, new c(jDImageLoadingListener, text2, simpleDraweeView));
        simpleDraweeView.setHierarchy(OptionToGenericDraweeHierarchy(text2, simpleDraweeView, jDDisplayImageOptions, true));
        simpleDraweeView.setController(draweeController);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public static ControllerListener getControllerListener(String text2, SimpleDraweeView simpleDraweeView, JDImageLoadingListener jDImageLoadingListener, ImageRequest imageRequest) {
        return new b(jDImageLoadingListener, text2, simpleDraweeView);
    }

    @Deprecated
    public static File getDiskCacheDir() {
        return Fresco.getDiskCacheDir();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static DraweeController getDraweeController(ImageRequest imageRequest, SimpleDraweeView simpleDraweeView, ControllerListener controllerListener) {
        return Fresco.newDraweeControllerBuilder().setImageRequest(imageRequest).setOldController(simpleDraweeView.getController()).setControllerListener(controllerListener).setAutoPlayAnimations(imageRequest.isAutoPlayAnimations()).build();
    }

    @Deprecated
    public static File getImageDirCacheFile(String text2) {
        return JDFrescoEngine.getImageDirCacheFile(text2);
    }

    @Deprecated
    public static boolean isLocalPicture(String text2) {
        if (text2 == null || TextUtils.isEmpty(text2) || text2.length() < 7) {
            return false;
        }
        return text2.substring(0, 7).equals(TNConstants.FILE_SCHEME);
    }

    @Deprecated
    public static void loadImage(String text2, ImageView imageView, JDDisplayImageOptions jDDisplayImageOptions, JDImageLoadingListener jDImageLoadingListener) {
        FLog.d(TAG, "loadImage:" + text2);
        Fresco.getImagePipeline().fetchDecodedImage(createRequestByOption(text2, jDDisplayImageOptions, ImageRequest.RequestLevel.FULL_FETCH, null), RequestExtraContext.createDefault()).subscribe(new d(jDImageLoadingListener, text2, imageView), UiThreadImmediateExecutorService.getInstance());
    }

    @Deprecated
    public static void loadImageToDiskCache(String text2, JDDisplayImageOptions jDDisplayImageOptions, JDImageLoadingListener jDImageLoadingListener) {
        RequestExtraContext aVarCreateDefault = RequestExtraContext.createDefault(3);
        if (ConfigHelper.enableDownloadTransformed()) {
            text2 = ImageDisplayProcessor.a(text2, jDDisplayImageOptions, aVarCreateDefault);
        }
        FLog.d(TAG, "loadImage:" + text2);
        Fresco.getImagePipeline().prefetchToDiskCache(createRequestByOption(text2, jDDisplayImageOptions, ImageRequest.RequestLevel.FULL_FETCH, null), aVarCreateDefault).subscribe(new error(jDImageLoadingListener, text2), UiThreadImmediateExecutorService.getInstance());
    }

    @Deprecated
    public static boolean needNoImage() {
        return JdImageToolKit.getEngine().getImageControllerImpl().needNoImage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    public static void resetWidthOrHeight(@Nullable ImageInfo imageInfo, SimpleDraweeView simpleDraweeView) {
        if (imageInfo == null) {
            return;
        }
        int height = imageInfo.getHeight();
        int width = imageInfo.getWidth();
        if (height <= 0 || width <= 0) {
            return;
        }
        int index = simpleDraweeView.getLayoutParams().width;
        int index12 = simpleDraweeView.getLayoutParams().height;
        if (index == -2 && index12 == -2) {
            simpleDraweeView.getLayoutParams().width = width;
            simpleDraweeView.getLayoutParams().height = height;
        } else if (index12 > 0) {
            simpleDraweeView.getLayoutParams().width = (index12 * width) / height;
        } else if (index > 0) {
            simpleDraweeView.getLayoutParams().height = (index * height) / width;
        } else {
            simpleDraweeView.getLayoutParams().width = width;
            simpleDraweeView.getLayoutParams().height = height;
        }
        simpleDraweeView.requestLayout();
    }

    @Deprecated
    public static void clearMemoryCache(List<String> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (int index = 0; index < list.size(); index++) {
            Fresco.removeMemoryCache(Uri.parse(list.get(index)));
        }
    }
}
