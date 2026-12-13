package com.jingdong.common.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.facebook.drawee.R;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.decoder.DecodeException;
import com.jd.mobile.image.ConfigHelper;
import com.jd.mobile.image.ImageDisplayProcessor;
import com.jd.mobile.image.utils.AvifDecoderUtil;
import com.jd.mobile.image.utils.ImageFormatTransformer;
import com.jd.mobile.image.utils.SDKUtil;
import com.jingdong.JdImageToolKit;
import com.jingdong.app.util.image.JDDisplayImageOptions;
import com.jingdong.app.util.image.assist.JDFailReason;
import com.jingdong.app.util.image.assist.JDFailType;
import com.jingdong.app.util.image.listener.JDImageLoadingListener;
import com.jingdong.app.util.image.listener.JDImageLoadingProgressListener;
import com.jingdong.jdsdk.image.JDFrescoUtils;
import com.jingdong.jdsdk.utils.cache.GlobalImageCache;
import com.jingdong.jdsdk.widget.ExceptionDrawable;
import com.jingdong.sdk.perfmonitor.PerfMonitor;
import fq.RequestExtraContext;
import java.io.File;

/**
 * 逆向注释：`com/jingdong/common/utils/JDImageUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`FAKE_URI_EMPTY`、`STATUS_FAILED`、`STATUS_LOADING`、`STATUS_SUCCESS`、`STATUS_TAG`。
 *
 * <h3>成员方法（28 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>cancelDisplayTask</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>displayImage</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>displayImageOnlyCache</code></td><td>4</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getBitmap</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getBitmapWithJpg16</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getImageDiskCacheFile</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>imageCrop</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>imageToGray</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>loadImage</code></td><td>5</td></tr>
 * <tr><td>10</td><td>public</td><td><code>loadImageToDiskCache</code></td><td>2</td></tr>
 * <tr><td>11</td><td>public</td><td><code>onLoadingCancelled</code></td><td>2</td></tr>
 * <tr><td>12</td><td>public</td><td><code>onLoadingComplete</code></td><td>3</td></tr>
 * <tr><td>13</td><td>public</td><td><code>onLoadingFailed</code></td><td>3</td></tr>
 * <tr><td>14</td><td>public</td><td><code>onLoadingStarted</code></td><td>2</td></tr>
 * <tr><td>15</td><td>private</td><td><code>setImageForEmptyUri</code></td><td>3</td></tr>
 * <tr><td>16</td><td>public</td><td><code>displayImage</code></td><td>3</td></tr>
 * <tr><td>17</td><td>public</td><td><code>loadImage</code></td><td>6</td></tr>
 * <tr><td>18</td><td>public</td><td><code>displayImage</code></td><td>4</td></tr>
 * <tr><td>19</td><td>public</td><td><code>loadImage</code></td><td>4</td></tr>
 * <tr><td>20</td><td>public</td><td><code>displayImage</code></td><td>5</td></tr>
 * <tr><td>21</td><td>public</td><td><code>loadImage</code></td><td>7</td></tr>
 * <tr><td>22</td><td>public</td><td><code>displayImage</code></td><td>4</td></tr>
 * <tr><td>23</td><td>public</td><td><code>loadImage</code></td><td>3</td></tr>
 * <tr><td>24</td><td>public</td><td><code>displayImage</code></td><td>6</td></tr>
 * <tr><td>25</td><td>public</td><td><code>loadImage</code></td><td>3</td></tr>
 * <tr><td>26</td><td>public</td><td><code>displayImage</code></td><td>3</td></tr>
 * <tr><td>27</td><td>public</td><td><code>loadImage</code></td><td>4</td></tr>
 * <tr><td>28</td><td>public</td><td><code>loadImage</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDImageUtils {

    @Deprecated
    public static final String FAKE_URI_EMPTY = "This string represent the uri is empty";
    public static final int STATUS_FAILED = 3;
    public static final int STATUS_LOADING = 1;
    public static final int STATUS_SUCCESS = 2;
    public static final int STATUS_TAG = R.id.jdImageLoader_status_tag;
    private static final String TAG = "JDImageUtils";

    @Deprecated
    public static void cancelDisplayTask(ImageView imageView) {
        JDFrescoUtils.cancelDisplayTask(imageView);
    }

    public static void displayImage(String text2, ImageView imageView) {
        displayImage(text2, imageView, null, null, null);
    }

    public static void displayImageOnlyCache(String text2, ImageView imageView, JDDisplayImageOptions jDDisplayImageOptions, JDImageLoadingListener jDImageLoadingListener) {
        if (!TextUtils.isEmpty(text2) && (imageView instanceof SimpleDraweeView)) {
            JDFrescoUtils.displayImageOnlyCache(text2, (SimpleDraweeView) imageView, jDDisplayImageOptions, jDImageLoadingListener);
        }
    }

    @Deprecated
    public static Bitmap getBitmap(Context context, int index) {
        if (context == null || index < 1) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        try {
            return BitmapFactory.decodeResource(context.getResources(), index, options);
        } catch (Throwable unused) {
            GlobalImageCache.getLruBitmapCache().clean();
            return BitmapFactory.decodeResource(context.getResources(), index, options);
        }
    }

    @Deprecated
    public static Bitmap getBitmapWithJpg16(Context context, int index) {
        if (context == null || index < 1) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        return BitmapFactory.decodeResource(context.getResources(), index, options);
    }

    @Deprecated
    public static File getImageDiskCacheFile(String text2) {
        return JDFrescoUtils.getImageDirCacheFile(text2);
    }

    @Deprecated
    public static Bitmap imageCrop(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int index = width > height ? height : width;
        return Bitmap.createBitmap(bitmap, width > height ? (width - height) / 2 : 0, width > height ? 0 : (height - width) / 2, index, index, (Matrix) null, false);
    }

    public static void imageToGray(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.mutate();
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(0.0f);
            drawable.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            drawable.invalidateSelf();
        }
    }

    @Deprecated
    public static void loadImage(String text2, int index, int index12, JDDisplayImageOptions jDDisplayImageOptions, JDImageLoadingListener jDImageLoadingListener) {
        loadImage(text2, index, index12, jDDisplayImageOptions, jDImageLoadingListener, null);
    }

    public static void loadImageToDiskCache(String text2, final JDImageLoadingListener jDImageLoadingListener) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        final JDDisplayImageOptions jDDisplayImageOptions = new JDDisplayImageOptions();
        SDKUtil.a(jDDisplayImageOptions);
        JDFrescoUtils.loadImageToDiskCache(text2, jDDisplayImageOptions, new JDImageLoadingListener() { // from class: com.jingdong.common.utils.JDImageUtils.3
            @Override // com.jingdong.app.util.image.listener.JDImageLoadingListener
            public void onLoadingCancelled(String text22, View view) {
                JDImageLoadingListener jDImageLoadingListener2 = jDImageLoadingListener;
                if (jDImageLoadingListener2 != null) {
                    jDImageLoadingListener2.onLoadingCancelled(text22, view);
                }
            }

            @Override // com.jingdong.app.util.image.listener.JDImageLoadingListener
            public void onLoadingComplete(String text22, View view, Bitmap bitmap) {
                JDImageLoadingListener jDImageLoadingListener2 = jDImageLoadingListener;
                if (jDImageLoadingListener2 != null) {
                    jDImageLoadingListener2.onLoadingComplete(text22, view, bitmap);
                }
            }

            @Override // com.jingdong.app.util.image.listener.JDImageLoadingListener
            public void onLoadingFailed(String text22, View view, JDFailReason jDFailReason) {
                JDImageLoadingListener jDImageLoadingListener2 = jDImageLoadingListener;
                if (jDImageLoadingListener2 != null) {
                    jDImageLoadingListener2.onLoadingFailed(text22, view, jDFailReason);
                }
                JdImageToolKit.getEngine().getExceptionReportHandlerImpl().reportBitmapException(text22, jDFailReason, jDDisplayImageOptions.getReferer(), -1);
            }

            @Override // com.jingdong.app.util.image.listener.JDImageLoadingListener
            public void onLoadingStarted(String text22, View view) {
                JDImageLoadingListener jDImageLoadingListener2 = jDImageLoadingListener;
                if (jDImageLoadingListener2 != null) {
                    jDImageLoadingListener2.onLoadingStarted(text22, view);
                }
            }
        });
    }

    private static void setImageForEmptyUri(ImageView imageView, JDDisplayImageOptions jDDisplayImageOptions, boolean flag) {
        if (imageView != null) {
            Drawable imageForEmptyUri = jDDisplayImageOptions != null ? jDDisplayImageOptions.getImageForEmptyUri(JdImageToolKit.getEngine().getApplicationContext().getResources()) : null;
            if (imageForEmptyUri == null && flag) {
                imageForEmptyUri = new ExceptionDrawable(JdImageToolKit.getEngine().getApplicationContext(), JdImageToolKit.getEngine().getApplicationContext().getString(R.string.image_app_name));
            }
            if (imageForEmptyUri != null) {
                imageView.setImageDrawable(imageForEmptyUri);
            }
        }
    }

    public static void displayImage(String text2, ImageView imageView, JDDisplayImageOptions jDDisplayImageOptions) {
        displayImage(text2, imageView, jDDisplayImageOptions, null, null);
    }

    @Deprecated
    public static void loadImage(String text2, int index, int index12, JDDisplayImageOptions jDDisplayImageOptions, JDImageLoadingListener jDImageLoadingListener, JDImageLoadingProgressListener jDImageLoadingProgressListener) {
        loadImage(text2, null, index, index12, jDDisplayImageOptions, jDImageLoadingListener, jDImageLoadingProgressListener);
    }

    public static void displayImage(String text2, ImageView imageView, JDDisplayImageOptions jDDisplayImageOptions, JDImageLoadingListener jDImageLoadingListener) {
        displayImage(text2, imageView, jDDisplayImageOptions, jDImageLoadingListener, null);
    }

    @Deprecated
    public static void loadImage(String text2, int index, int index12, JDImageLoadingListener jDImageLoadingListener) {
        loadImage(text2, index, index12, null, jDImageLoadingListener, null);
    }

    public static void displayImage(String text2, ImageView imageView, JDDisplayImageOptions jDDisplayImageOptions, JDImageLoadingListener jDImageLoadingListener, JDImageLoadingProgressListener jDImageLoadingProgressListener) {
        displayImage(text2, imageView, jDDisplayImageOptions, true, jDImageLoadingListener, null);
    }

    @Deprecated
    public static void loadImage(String text2, ImageView imageView, int index, int index12, final JDDisplayImageOptions jDDisplayImageOptions, final JDImageLoadingListener jDImageLoadingListener, JDImageLoadingProgressListener jDImageLoadingProgressListener) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        if (jDDisplayImageOptions == null) {
            jDDisplayImageOptions = new JDDisplayImageOptions();
        }
        JDFrescoUtils.loadImage(text2, imageView, jDDisplayImageOptions, new JDImageLoadingListener() { // from class: com.jingdong.common.utils.JDImageUtils.2
            @Override // com.jingdong.app.util.image.listener.JDImageLoadingListener
            public void onLoadingCancelled(String text22, View view) {
                JDImageLoadingListener jDImageLoadingListener2 = jDImageLoadingListener;
                if (jDImageLoadingListener2 != null) {
                    jDImageLoadingListener2.onLoadingCancelled(text22, view);
                }
            }

            @Override // com.jingdong.app.util.image.listener.JDImageLoadingListener
            public void onLoadingComplete(String text22, View view, Bitmap bitmap) {
                JDImageLoadingListener jDImageLoadingListener2 = jDImageLoadingListener;
                if (jDImageLoadingListener2 != null) {
                    jDImageLoadingListener2.onLoadingComplete(text22, view, bitmap);
                }
            }

            @Override // com.jingdong.app.util.image.listener.JDImageLoadingListener
            public void onLoadingFailed(String text22, View view, JDFailReason jDFailReason) {
                JDImageLoadingListener jDImageLoadingListener2 = jDImageLoadingListener;
                if (jDImageLoadingListener2 != null) {
                    jDImageLoadingListener2.onLoadingFailed(text22, view, jDFailReason);
                }
                JdImageToolKit.getEngine().getExceptionReportHandlerImpl().reportBitmapException(text22, jDFailReason, jDDisplayImageOptions.getReferer(), -1);
            }

            @Override // com.jingdong.app.util.image.listener.JDImageLoadingListener
            public void onLoadingStarted(String text22, View view) {
                JDImageLoadingListener jDImageLoadingListener2 = jDImageLoadingListener;
                if (jDImageLoadingListener2 != null) {
                    jDImageLoadingListener2.onLoadingStarted(text22, view);
                }
            }
        });
    }

    public static void displayImage(String text2, ImageView imageView, JDDisplayImageOptions jDDisplayImageOptions, boolean flag) {
        displayImage(text2, imageView, jDDisplayImageOptions, flag, null, null);
    }

    @Deprecated
    public static void loadImage(String text2, ImageView imageView, JDImageLoadingListener jDImageLoadingListener) {
        loadImage(text2, imageView, 0, 0, null, jDImageLoadingListener, null);
    }

    public static void displayImage(String text2, final ImageView imageView, JDDisplayImageOptions jDDisplayImageOptions, final boolean flag, final JDImageLoadingListener jDImageLoadingListener, final JDImageLoadingProgressListener jDImageLoadingProgressListener) {
        Drawable imageForEmptyUri;
        if (imageView == null) {
            return;
        }
        if (jDDisplayImageOptions == null) {
            jDDisplayImageOptions = JDDisplayImageOptions.createSimple();
        }
        if (ConfigHelper.isCompatibleJDImageUtils(jDDisplayImageOptions)) {
            jdimagetoolkit.b.b.a(text2, imageView, jDDisplayImageOptions, flag, jDImageLoadingListener);
            return;
        }
        String strA = ImageDisplayProcessor.a(text2, jDDisplayImageOptions, (RequestExtraContext) null);
        if (TextUtils.isEmpty(strA) && (imageForEmptyUri = jDDisplayImageOptions.getImageForEmptyUri(JdImageToolKit.getEngine().getApplicationContext().getResources())) != null) {
            imageView.setImageDrawable(imageForEmptyUri);
            return;
        }
        imageView.setTag(STATUS_TAG, 1);
        final JDDisplayImageOptions jDDisplayImageOptions2 = jDDisplayImageOptions;
        JDImageLoadingListener jDImageLoadingListener2 = new JDImageLoadingListener() { // from class: com.jingdong.common.utils.JDImageUtils.1
            @Override // com.jingdong.app.util.image.listener.JDImageLoadingListener
            public void onLoadingCancelled(String text22, View view) {
                JDImageLoadingListener jDImageLoadingListener3 = jDImageLoadingListener;
                if (jDImageLoadingListener3 != null) {
                    jDImageLoadingListener3.onLoadingCancelled(text22, view);
                }
            }

            @Override // com.jingdong.app.util.image.listener.JDImageLoadingListener
            public void onLoadingComplete(String text22, View view, Bitmap bitmap) {
                JDImageLoadingListener jDImageLoadingListener3 = jDImageLoadingListener;
                if (jDImageLoadingListener3 != null) {
                    jDImageLoadingListener3.onLoadingComplete(text22, view, bitmap);
                }
                if (view != null && (view instanceof ImageView)) {
                    ImageView imageView2 = (ImageView) view;
                    imageView2.setTag(JDImageUtils.STATUS_TAG, 2);
                    if (JdImageToolKit.getEngine().getImageControllerImpl().needNoImage()) {
                        imageView2.setOnLongClickListener(null);
                        imageView2.setLongClickable(false);
                    }
                }
                if (!TextUtils.isEmpty(text22) && (text22.endsWith(".dpg") || text22.endsWith(".dpg.webp"))) {
                    JdImageToolKit.getEngine().getExceptionReportHandlerImpl().reportDpgPicMta(text22);
                }
                imageView.setTag(-1717986919, "apm_valid_view");
            }

            @Override // com.jingdong.app.util.image.listener.JDImageLoadingListener
            public void onLoadingFailed(String text22, View view, JDFailReason jDFailReason) {
                String text3;
                if (!TextUtils.isEmpty(text22) && ImageFormatTransformer.endsWithAvif(text22) && AvifDecoderUtil.isAVIFRetry() && jDFailReason != null && (jDFailReason.getCause() instanceof DecodeException)) {
                    JdImageToolKit.getEngine().getExceptionReportHandlerImpl().reportBitmapException(text22, new JDFailReason(JDFailType.DECODING_ERROR, jDFailReason.getCause()), jDDisplayImageOptions2.getReferer(), -1);
                    String strStripAvif = ImageFormatTransformer.stripAvif(text22);
                    jDDisplayImageOptions2.setInShowRetry(true);
                    JDImageUtils.displayImage(strStripAvif, imageView, jDDisplayImageOptions2, flag, jDImageLoadingListener, jDImageLoadingProgressListener);
                    return;
                }
                if (!TextUtils.isEmpty(text22) && text22.endsWith(".gif.webp") && text22.startsWith("http") && jdimagetoolkit.p.d.d() && jDFailReason != null && (jDFailReason.getCause() instanceof Exception)) {
                    JdImageToolKit.getEngine().getExceptionReportHandlerImpl().reportBitmapException(text22, jDFailReason, jDDisplayImageOptions2.getReferer(), -1);
                    text3 = ".webp";
                } else {
                    if (TextUtils.isEmpty(text22) || !text22.endsWith(".png.qpng") || !text22.startsWith("http") || !jdimagetoolkit.p.h.f() || jDFailReason == null || !(jDFailReason.getCause() instanceof Exception)) {
                        JDImageLoadingListener jDImageLoadingListener3 = jDImageLoadingListener;
                        if (jDImageLoadingListener3 != null) {
                            jDImageLoadingListener3.onLoadingFailed(text22, view, jDFailReason);
                        }
                        if (view != null && (view instanceof ImageView)) {
                            ((ImageView) view).setTag(JDImageUtils.STATUS_TAG, 3);
                        }
                        if (jDFailReason != null) {
                            JdImageToolKit.getEngine().getExceptionReportHandlerImpl().reportBitmapException(text22, new JDFailReason(JDFailType.UNKNOWN, jDFailReason.getCause()), jDDisplayImageOptions2.getReferer(), -1);
                            return;
                        }
                        return;
                    }
                    JdImageToolKit.getEngine().getExceptionReportHandlerImpl().reportBitmapException(text22, jDFailReason, jDDisplayImageOptions2.getReferer(), -1);
                    text3 = ".qpng";
                }
                String strSubstring = text22.substring(0, text22.lastIndexOf(text3));
                jDDisplayImageOptions2.setInShowRetry(true);
                JDImageUtils.displayImage(strSubstring, imageView, jDDisplayImageOptions2, flag, jDImageLoadingListener, jDImageLoadingProgressListener);
            }

            @Override // com.jingdong.app.util.image.listener.JDImageLoadingListener
            public void onLoadingStarted(String text22, View view) {
                JDImageLoadingListener jDImageLoadingListener3 = jDImageLoadingListener;
                if (jDImageLoadingListener3 != null) {
                    jDImageLoadingListener3.onLoadingStarted(text22, view);
                }
                imageView.setTag(-1717986919, PerfMonitor.LCP.APM_VIEW_IGNORE);
            }
        };
        JDDisplayImageOptions jDDisplayImageOptionsCloneFrom = JDDisplayImageOptions.createSimple().cloneFrom(jDDisplayImageOptions);
        if (imageView instanceof SimpleDraweeView) {
            SimpleDraweeView simpleDraweeView = (SimpleDraweeView) imageView;
            if (TextUtils.isEmpty(strA)) {
                strA = FAKE_URI_EMPTY;
            }
            JDFrescoUtils.disPlayImage(strA, simpleDraweeView, jDDisplayImageOptionsCloneFrom, flag, jDImageLoadingListener2);
        }
    }

    @Deprecated
    public static void loadImage(String text2, JDDisplayImageOptions jDDisplayImageOptions, JDImageLoadingListener jDImageLoadingListener) {
        loadImage(text2, 0, 0, jDDisplayImageOptions, jDImageLoadingListener, null);
    }

    public static void displayImage(String text2, ImageView imageView, JDImageLoadingListener jDImageLoadingListener) {
        displayImage(text2, imageView, null, jDImageLoadingListener, null);
    }

    @Deprecated
    public static void loadImage(String text2, JDDisplayImageOptions jDDisplayImageOptions, JDImageLoadingListener jDImageLoadingListener, JDImageLoadingProgressListener jDImageLoadingProgressListener) {
        loadImage(text2, 0, 0, jDDisplayImageOptions, jDImageLoadingListener, null);
    }

    @Deprecated
    public static void loadImage(String text2, JDImageLoadingListener jDImageLoadingListener) {
        loadImage(text2, 0, 0, null, jDImageLoadingListener, null);
    }
}
