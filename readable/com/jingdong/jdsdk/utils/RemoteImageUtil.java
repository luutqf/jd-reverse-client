package com.jingdong.jdsdk.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.StringRes;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.EncodedImage;
import com.jd.mobile.image.ImageRequestListener;
import com.jd.mobile.image.JDImageLoader;
import com.jingdong.amon.router.annotation.AnnoConst;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.app.util.image.JDDisplayImageOptions;
import com.jingdong.common.deeplinkhelper.DeepLinkCommuneHelper;
import com.jingdong.common.utils.JDImageUtils;
import com.jingdong.pdj.libcore.watcher.HourlyGoObserverManager;
import com.jingdong.remoteimage.RemoteImageManager;
import com.jingdong.sdk.oklog.OKLog;
import com.jingdong.wireless.iconfont.IconDrawable;
import com.jingdong.wireless.iconfont.IconGradientDrawable;
import com.jingdong.wireless.iconfont.widget.IconImpl;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * 逆向注释：`com/jingdong/jdsdk/utils/RemoteImageUtil.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`INSTANCE`、`TAG`。
 *
 * <h3>成员方法（29 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>getUseDefaultSwitch</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>isUrl</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getDefaultDrawable</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getDefaultDrawableHasBg</code></td><td>7</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getRemoteImageUrl</code></td><td>3</td></tr>
 * <tr><td>6</td><td>public</td><td><code>setImageUrl</code></td><td>4</td></tr>
 * <tr><td>7</td><td>public</td><td><code>setImageUrlFromXjs</code></td><td>5</td></tr>
 * <tr><td>8</td><td>public</td><td><code>setImageWidthWrap</code></td><td>5</td></tr>
 * <tr><td>9</td><td>public</td><td><code>onCancel</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>onFailure</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>onSuccess</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>setTextViewImage</code></td><td>8</td></tr>
 * <tr><td>13</td><td>public</td><td><code>setViewBg</code></td><td>3</td></tr>
 * <tr><td>14</td><td>public</td><td><code>setViewNinePathDrawBg</code></td><td>3</td></tr>
 * <tr><td>15</td><td>public</td><td><code>getRemoteImageUrl</code></td><td>2</td></tr>
 * <tr><td>16</td><td>public</td><td><code>setViewNinePathDrawBg</code></td><td>4</td></tr>
 * <tr><td>17</td><td>public</td><td><code>onSuccess</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>getEntries</code></td><td>0</td></tr>
 * <tr><td>19</td><td>public</td><td><code>getDefaultDrawable</code></td><td>3</td></tr>
 * <tr><td>20</td><td>public</td><td><code>getDefaultDrawableHasBg</code></td><td>7</td></tr>
 * <tr><td>21</td><td>public</td><td><code>getRemoteImageUrl</code></td><td>3</td></tr>
 * <tr><td>22</td><td>public</td><td><code>setImageUrl</code></td><td>4</td></tr>
 * <tr><td>23</td><td>public</td><td><code>setImageUrlFromXjs</code></td><td>5</td></tr>
 * <tr><td>24</td><td>public</td><td><code>setImageWidthWrap</code></td><td>5</td></tr>
 * <tr><td>25</td><td>public</td><td><code>setTextViewImage</code></td><td>8</td></tr>
 * <tr><td>26</td><td>public</td><td><code>setViewBg</code></td><td>3</td></tr>
 * <tr><td>27</td><td>public</td><td><code>setViewNinePathDrawBg</code></td><td>3</td></tr>
 * <tr><td>28</td><td>public</td><td><code>getRemoteImageUrl</code></td><td>2</td></tr>
 * <tr><td>29</td><td>public</td><td><code>setViewNinePathDrawBg</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class RemoteImageUtil {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String TAG = "RemoteImageUtil";

    @Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0007J&\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0001\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0005H\u0007JH\u0010\\EncryptHelper\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\u00052\b\b\u0001\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\b\b\u0001\u0010\u0011\u001a\u00020\u000b2\b\b\u0001\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0007J$\u0010\u0014\u001a\u00020\u00152\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\u00052\b\b\u0001\u0010\u000f\u001a\u00020\u000bH\u0007J&\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0007J0\u0010\u001d\u001a\u00020\u00172\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00052\b\u0010 \u001a\u0004\u0018\u00010\u001c2\b\b\u0001\u0010!\u001a\u00020\u000bH\u0007J:\u0010\"\u001a\u00020\u00172\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010 \u001a\u0004\u0018\u00010\u001c2\b\b\u0001\u0010!\u001a\u00020\u000bH\u0007J&\u0010#\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0007J0\u0010#\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010$\u001a\u0004\u0018\u00010%H\u0007JP\u0010&\u001a\u00020\u00172\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u000b2\b\b\u0001\u0010!\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020-H\u0007J\u0012\u0010.\u001a\u00020/2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u0002J6\u00100\u001a\u00020\u00172\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00052\b\u0010 \u001a\u0004\u0018\u00010\u001c2\u0006\u00101\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u000bH\u0007J\b\u00103\u001a\u00020/H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/jingdong/jdsdk/utils/RemoteImageUtil$Companion;", "", "<init>", "()V", "TAG", "", "getRemoteImageUrl", "ivId", HourlyGoObserverManager.KEY_HOURLY_GO_MODULEID, AnnoConst.Constructor_Context, "Landroid/content/Context;", "", "getDefaultDrawableHasBg", "Lcom/jingdong/wireless/iconfont/IconGradientDrawable;", "ttfPath", "sourceId", "strokeWidth", "strokeColor", "solidColor", "dpSize", "getDefaultDrawable", "Lcom/jingdong/wireless/iconfont/IconDrawable;", "setViewBg", "", JsonEncryptUtil.ENC_REDUNDANCY_PARAM_VALUE, "Landroid/view/View;", "url", "defaultDrawable", "Landroid/graphics/drawable/Drawable;", "setImageUrl", "imageView", "Lcom/facebook/drawee/view/SimpleDraweeView;", "defaultImage", "color", "setImageUrlFromXjs", "setViewNinePathDrawBg", DeepLinkCommuneHelper.CALL_BACK, "Lcom/jingdong/jdsdk/utils/RemoteImageUtil$ImageRequestResultBack;", "setTextViewImage", "textView", "Landroid/widget/TextView;", "width", "height", "padding", "type", "Lcom/jingdong/jdsdk/utils/RemoteImageUtil$TextViewType;", "isUrl", "", "setImageWidthWrap", "defaultW", "defaultH", "getUseDefaultSwitch", "search_main_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        private final boolean getUseDefaultSwitch() {
            return TextUtils.equals(JDMobileConfig.getInstance().getConfig("JDSearch", "iconFontUseDefaultSwitch", "useDefault", "0"), "1");
        }

        private final boolean isUrl(String url) {
            return !TextUtils.isEmpty(url) && (url == null || StringsKt.contains$default((CharSequence) url, (CharSequence) "http", false, 2, (Object) null)) && !getUseDefaultSwitch();
        }

        @JvmStatic
        @NotNull
        public final IconDrawable getDefaultDrawable(@Nullable Context context, @NotNull String ttfPath, @StringRes int sourceId) {
            Intrinsics.checkNotNullParameter(ttfPath, "ttfPath");
            return new IconDrawable(context, new IconImpl("", context != null ? context.getString(sourceId) : null), ttfPath);
        }

        @JvmStatic
        @NotNull
        public final IconGradientDrawable getDefaultDrawableHasBg(@Nullable Context context, @NotNull String ttfPath, @StringRes int sourceId, int strokeWidth, @ColorInt int strokeColor, @ColorInt int solidColor, int dpSize) {
            Intrinsics.checkNotNullParameter(ttfPath, "ttfPath");
            IconGradientDrawable iconGradientDrawable = new IconGradientDrawable(context, new IconImpl("", context != null ? context.getString(sourceId) : null), ttfPath);
            if (strokeWidth > 0) {
                iconGradientDrawable.setStroke(strokeWidth, strokeColor);
            }
            iconGradientDrawable.setColor(solidColor);
            iconGradientDrawable.sizeDp(dpSize);
            return iconGradientDrawable;
        }

        @JvmStatic
        @Nullable
        public final String getRemoteImageUrl(@Nullable Context context, @StringRes int ivId, @NotNull String moduleId) {
            Intrinsics.checkNotNullParameter(moduleId, "moduleId");
            try {
                return RemoteImageManager.getImageUrlById(moduleId + '_' + (context != null ? context.getString(ivId) : null));
            } catch (Exception unused) {
                return "";
            }
        }

        @JvmStatic
        public final void setImageUrl(@Nullable SimpleDraweeView imageView, @Nullable String url, @Nullable Drawable defaultImage, @ColorInt int color) {
            if (imageView == null) {
                return;
            }
            if (color != -1) {
                imageView.setColorFilter(color);
            } else {
                imageView.clearColorFilter();
            }
            if (!isUrl(url)) {
                imageView.setImageDrawable(defaultImage);
                return;
            }
            JDDisplayImageOptions jDDisplayImageOptions = new JDDisplayImageOptions();
            jDDisplayImageOptions.showImageOnLoading(defaultImage);
            jDDisplayImageOptions.showImageOnFail(defaultImage);
            JDImageUtils.displayImage(url, imageView, jDDisplayImageOptions);
        }

        @JvmStatic
        public final void setImageUrlFromXjs(@Nullable SimpleDraweeView imageView, @Nullable String moduleId, @Nullable String ivId, @Nullable Drawable defaultImage, @ColorInt int color) {
            String imageUrlById = "";
            if (imageView == null) {
                return;
            }
            try {
                if (!TextUtils.isEmpty(moduleId) && !TextUtils.isEmpty(ivId)) {
                    imageUrlById = RemoteImageManager.getImageUrlById(moduleId + '_' + ivId);
                }
            } catch (Exception unused) {
            }
            if (color != -1) {
                imageView.setColorFilter(color);
            } else {
                imageView.clearColorFilter();
            }
            if (!isUrl(imageUrlById)) {
                imageView.setImageDrawable(defaultImage);
                return;
            }
            JDDisplayImageOptions jDDisplayImageOptions = new JDDisplayImageOptions();
            jDDisplayImageOptions.showImageOnLoading(defaultImage);
            jDDisplayImageOptions.showImageOnFail(defaultImage);
            JDImageUtils.displayImage(imageUrlById, imageView, jDDisplayImageOptions);
        }

        @JvmStatic
        public final void setImageWidthWrap(@Nullable final SimpleDraweeView imageView, @Nullable String url, @Nullable final Drawable defaultImage, final int defaultW, final int defaultH) {
            if (imageView == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = defaultW;
            }
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = defaultH;
            }
            if (isUrl(url)) {
                JDImageLoader.getBitmap(url, null, new ImageRequestListener<Bitmap>() { // from class: com.jingdong.jdsdk.utils.RemoteImageUtil$Companion$setImageWidthWrap$1
                    @Override // com.jd.mobile.image.ImageRequestListener
                    public void onCancel() {
                    }

                    @Override // com.jd.mobile.image.ImageRequestListener
                    public void onFailure(Throwable p11) {
                        SimpleDraweeView simpleDraweeView = imageView;
                        Intrinsics.checkNotNull(simpleDraweeView, "null cannot be cast to non-null type android.widget.ImageView");
                        simpleDraweeView.setImageDrawable(defaultImage);
                    }

                    @Override // com.jd.mobile.image.ImageRequestListener
                    public void onSuccess(Bitmap bitmap) {
                        if (bitmap == null) {
                            SimpleDraweeView simpleDraweeView = imageView;
                            Intrinsics.checkNotNull(simpleDraweeView, "null cannot be cast to non-null type android.widget.ImageView");
                            simpleDraweeView.setImageDrawable(defaultImage);
                            return;
                        }
                        int index = defaultH;
                        int width = defaultW;
                        SimpleDraweeView simpleDraweeView2 = imageView;
                        try {
                            width = (index * bitmap.getWidth()) / bitmap.getHeight();
                        } catch (Exception unused) {
                        }
                        ViewGroup.LayoutParams layoutParams3 = simpleDraweeView2.getLayoutParams();
                        if (layoutParams3 != null) {
                            layoutParams3.width = width;
                        }
                        Intrinsics.checkNotNull(simpleDraweeView2, "null cannot be cast to non-null type android.widget.ImageView");
                        Context context = simpleDraweeView2.getContext();
                        simpleDraweeView2.setImageDrawable(new BitmapDrawable(context != null ? context.getResources() : null, bitmap));
                    }
                }, UiThreadImmediateExecutorService.getInstance());
            } else {
                imageView.setImageDrawable(defaultImage);
            }
        }

        @JvmStatic
        public final void setTextViewImage(@Nullable final TextView textView, @Nullable String url, @Nullable final Drawable defaultDrawable, int width, int height, int padding, @ColorInt int color, @NotNull TextViewType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            if (textView == null) {
                return;
            }
            textView.setIncludeFontPadding(false);
            final RemoteImageUtil$Companion$setTextViewImage$callBack$1 remoteImageUtil$Companion$setTextViewImage$callBack$1 = new RemoteImageUtil$Companion$setTextViewImage$callBack$1(width, height, color, textView, padding, type);
            boolean zIsUrl = isUrl(url);
            remoteImageUtil$Companion$setTextViewImage$callBack$1.onCallDrawable(defaultDrawable);
            if (zIsUrl) {
                JDImageLoader.getBitmap(url, null, new ImageRequestListener<Bitmap>() { // from class: com.jingdong.jdsdk.utils.RemoteImageUtil$Companion$setTextViewImage$1
                    @Override // com.jd.mobile.image.ImageRequestListener
                    public void onCancel() {
                    }

                    @Override // com.jd.mobile.image.ImageRequestListener
                    public void onFailure(Throwable p11) {
                    }

                    @Override // com.jd.mobile.image.ImageRequestListener
                    public void onSuccess(Bitmap bitmap) {
                        Drawable bitmapDrawable;
                        if (bitmap == null) {
                            bitmapDrawable = defaultDrawable;
                        } else {
                            Context context = textView.getContext();
                            bitmapDrawable = new BitmapDrawable(context != null ? context.getResources() : null, bitmap);
                        }
                        remoteImageUtil$Companion$setTextViewImage$callBack$1.onCallDrawable(bitmapDrawable);
                    }
                }, UiThreadImmediateExecutorService.getInstance());
            }
        }

        @JvmStatic
        public final void setViewBg(@Nullable final View v11, @Nullable String url, @Nullable final Drawable defaultDrawable) {
            if (v11 == null) {
                return;
            }
            boolean zIsUrl = isUrl(url);
            v11.setBackground(defaultDrawable);
            if (zIsUrl) {
                JDImageLoader.getBitmap(url, new JDDisplayImageOptions(), new ImageRequestListener<Bitmap>() { // from class: com.jingdong.jdsdk.utils.RemoteImageUtil$Companion$setViewBg$1
                    @Override // com.jd.mobile.image.ImageRequestListener
                    public void onCancel() {
                    }

                    @Override // com.jd.mobile.image.ImageRequestListener
                    public void onFailure(Throwable p11) {
                    }

                    @Override // com.jd.mobile.image.ImageRequestListener
                    public void onSuccess(Bitmap bitmap) {
                        Drawable bitmapDrawable;
                        View view = v11;
                        if (bitmap == null) {
                            bitmapDrawable = defaultDrawable;
                        } else {
                            Context context = v11.getContext();
                            bitmapDrawable = new BitmapDrawable(context != null ? context.getResources() : null, bitmap);
                        }
                        view.setBackground(bitmapDrawable);
                    }
                }, UiThreadImmediateExecutorService.getInstance());
            }
        }

        @JvmStatic
        public final void setViewNinePathDrawBg(@Nullable View v11, @Nullable String url, @Nullable Drawable defaultDrawable) {
            setViewNinePathDrawBg(v11, url, defaultDrawable, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @Nullable
        public final String getRemoteImageUrl(@NotNull String ivId, @NotNull String moduleId) {
            Intrinsics.checkNotNullParameter(ivId, "ivId");
            Intrinsics.checkNotNullParameter(moduleId, "moduleId");
            return RemoteImageManager.getImageUrlById(moduleId + '_' + ivId);
        }

        @JvmStatic
        public final void setViewNinePathDrawBg(@Nullable final View v11, @Nullable final String url, @Nullable final Drawable defaultDrawable, @Nullable final ImageRequestResultBack callBack) {
            if (v11 == null) {
                return;
            }
            if (isUrl(url)) {
                JDImageLoader.getEncodedImage(url, null, new ImageRequestListener<EncodedImage>() { // from class: com.jingdong.jdsdk.utils.RemoteImageUtil$Companion$setViewNinePathDrawBg$1
                    @Override // com.jd.mobile.image.ImageRequestListener
                    public void onCancel() {
                    }

                    @Override // com.jd.mobile.image.ImageRequestListener
                    public void onFailure(Throwable p11) {
                        v11.setBackground(defaultDrawable);
                        if (OKLog.D) {
                            OKLog.e(RemoteImageUtil.TAG, url + " onLoadFailed");
                        }
                        RemoteImageUtil.ImageRequestResultBack imageRequestResultBack = callBack;
                        if (imageRequestResultBack != null) {
                            imageRequestResultBack.onFailure(p11);
                        }
                    }

                    @Override // com.jd.mobile.image.ImageRequestListener
                    public void onSuccess(EncodedImage encodedImage) {
                        if (encodedImage != null) {
                            View view = v11;
                            RemoteImageUtil.ImageRequestResultBack imageRequestResultBack = callBack;
                            String text2 = url;
                            Drawable drawable = defaultDrawable;
                            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(encodedImage.getInputStream());
                            if (bitmapDecodeStream != null && bitmapDecodeStream.getNinePatchChunk() != null && NinePatch.isNinePatchChunk(bitmapDecodeStream.getNinePatchChunk())) {
                                NinePatchDrawable ninePatchDrawable = new NinePatchDrawable(view.getResources(), bitmapDecodeStream, bitmapDecodeStream.getNinePatchChunk(), new Rect(), null);
                                view.setBackground(ninePatchDrawable);
                                if (imageRequestResultBack != null) {
                                    imageRequestResultBack.onCallBitmapSuccess(bitmapDecodeStream);
                                }
                                if (imageRequestResultBack != null) {
                                    imageRequestResultBack.onCallDrawableSuccess(ninePatchDrawable);
                                    return;
                                }
                                return;
                            }
                            if (OKLog.D) {
                                OKLog.e(RemoteImageUtil.TAG, text2 + " .9图特性丢失");
                            }
                            view.setBackground(drawable);
                            if (imageRequestResultBack != null) {
                                imageRequestResultBack.onFailure(new Throwable(text2 + " .9图特性丢失"));
                            }
                        }
                    }
                }, UiThreadImmediateExecutorService.getInstance());
                return;
            }
            v11.setBackground(defaultDrawable);
            if (callBack != null) {
                callBack.onFailure(new Throwable("图片链接异常为空、不是以HTTP开头，或者开启了本地兜底开关"));
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/jingdong/jdsdk/utils/RemoteImageUtil$ImageRequestCallBack;", "", "onCallDrawable", "", "drawable", "Landroid/graphics/drawable/Drawable;", "search_main_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ImageRequestCallBack {
        void onCallDrawable(@Nullable Drawable drawable);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/jingdong/jdsdk/utils/RemoteImageUtil$ImageRequestResultBack;", "", "onCallDrawableSuccess", "", "drawable", "Landroid/graphics/drawable/Drawable;", "onFailure", "throwable", "", "onCallBitmapSuccess", "bitmap", "Landroid/graphics/Bitmap;", "search_main_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ImageRequestResultBack {
        void onCallBitmapSuccess(@Nullable Bitmap bitmap);

        void onCallDrawableSuccess(@Nullable Drawable drawable);

        void onFailure(@Nullable Throwable throwable);
    }

    @Metadata(d1 = {"\u0000\\EncryptHelper\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/jingdong/jdsdk/utils/RemoteImageUtil$TextViewType;", "", "<init>", "(Ljava/lang/String;I)V", "LEFT", "TOP", "RIGHT", "BOTTOM", "search_main_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum TextViewType {
        LEFT,
        TOP,
        RIGHT,
        BOTTOM;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<TextViewType> getEntries() {
            return $ENTRIES;
        }
    }

    @JvmStatic
    @NotNull
    public static final IconDrawable getDefaultDrawable(@Nullable Context context, @NotNull String text2, @StringRes int index) {
        return INSTANCE.getDefaultDrawable(context, text2, index);
    }

    @JvmStatic
    @NotNull
    public static final IconGradientDrawable getDefaultDrawableHasBg(@Nullable Context context, @NotNull String text2, @StringRes int index, int index12, @ColorInt int index13, @ColorInt int index14, int index15) {
        return INSTANCE.getDefaultDrawableHasBg(context, text2, index, index12, index13, index14, index15);
    }

    @JvmStatic
    @Nullable
    public static final String getRemoteImageUrl(@Nullable Context context, @StringRes int index, @NotNull String text2) {
        return INSTANCE.getRemoteImageUrl(context, index, text2);
    }

    @JvmStatic
    public static final void setImageUrl(@Nullable SimpleDraweeView simpleDraweeView, @Nullable String text2, @Nullable Drawable drawable, @ColorInt int index) {
        INSTANCE.setImageUrl(simpleDraweeView, text2, drawable, index);
    }

    @JvmStatic
    public static final void setImageUrlFromXjs(@Nullable SimpleDraweeView simpleDraweeView, @Nullable String text2, @Nullable String text22, @Nullable Drawable drawable, @ColorInt int index) {
        INSTANCE.setImageUrlFromXjs(simpleDraweeView, text2, text22, drawable, index);
    }

    @JvmStatic
    public static final void setImageWidthWrap(@Nullable SimpleDraweeView simpleDraweeView, @Nullable String text2, @Nullable Drawable drawable, int index, int index12) {
        INSTANCE.setImageWidthWrap(simpleDraweeView, text2, drawable, index, index12);
    }

    @JvmStatic
    public static final void setTextViewImage(@Nullable TextView textView, @Nullable String text2, @Nullable Drawable drawable, int index, int index12, int index13, @ColorInt int index14, @NotNull TextViewType textViewType) {
        INSTANCE.setTextViewImage(textView, text2, drawable, index, index12, index13, index14, textViewType);
    }

    @JvmStatic
    public static final void setViewBg(@Nullable View view, @Nullable String text2, @Nullable Drawable drawable) {
        INSTANCE.setViewBg(view, text2, drawable);
    }

    @JvmStatic
    public static final void setViewNinePathDrawBg(@Nullable View view, @Nullable String text2, @Nullable Drawable drawable) {
        INSTANCE.setViewNinePathDrawBg(view, text2, drawable);
    }

    @JvmStatic
    @Nullable
    public static final String getRemoteImageUrl(@NotNull String text2, @NotNull String text22) {
        return INSTANCE.getRemoteImageUrl(text2, text22);
    }

    @JvmStatic
    public static final void setViewNinePathDrawBg(@Nullable View view, @Nullable String text2, @Nullable Drawable drawable, @Nullable ImageRequestResultBack imageRequestResultBack) {
        INSTANCE.setViewNinePathDrawBg(view, text2, drawable, imageRequestResultBack);
    }
}
