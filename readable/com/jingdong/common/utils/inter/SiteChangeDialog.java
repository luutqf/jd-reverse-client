package com.jingdong.common.utils.inter;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.jd.sdk.language.Language;
import com.jd.sdk.language.MultiLanguageManager;
import com.jingdong.app.mall.home.utils.HomeMobileConfig;
import com.jingdong.app.mall.home.widget.envswitchview.viewv2.EnvSwitcherAttr;
import com.jingdong.app.util.image.JDDisplayImageOptions;
import com.jingdong.common.DpiUtil;
import com.jingdong.common.R;
import com.jingdong.common.jump.OpenAppJumpController;
import com.jingdong.common.ui.JDDialog;
import com.jingdong.common.utils.JDImageUtils;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.tracker.EventCollector;
import com.jingdong.wireless.iconfont.IconDrawable;
import com.jingdong.wireless.iconfont.JDIconFontUtil;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 逆向注释：`com/jingdong/common/utils/inter/SiteChangeDialog.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（30 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>getTypefaceWithMta</code></td><td>1</td></tr>
 * <tr><td>2</td><td>private</td><td><code>init</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>color</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>draw</code></td><td>1</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getOpacity</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>setAlpha</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>setColorFilter</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>size</code></td><td>3</td></tr>
 * <tr><td>9</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>10</td><td>private</td><td><code>bindBottomClose</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>onClick</code></td><td>1</td></tr>
 * <tr><td>12</td><td>private</td><td><code>bindCountDownTimer</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>onFinish</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>onTick</code></td><td>1</td></tr>
 * <tr><td>15</td><td>private</td><td><code>bindDisagree</code></td><td>0</td></tr>
 * <tr><td>16</td><td>private</td><td><code>bindDisagreeClick</code></td><td>0</td></tr>
 * <tr><td>17</td><td>private</td><td><code>bindMainContent</code></td><td>1</td></tr>
 * <tr><td>18</td><td>private</td><td><code>bindMainContentOld</code></td><td>1</td></tr>
 * <tr><td>19</td><td>private</td><td><code>bindSwitchChineseView</code></td><td>0</td></tr>
 * <tr><td>20</td><td>private</td><td><code>dip</code></td><td>1</td></tr>
 * <tr><td>21</td><td>private</td><td><code>findMaxHeight</code></td><td>1</td></tr>
 * <tr><td>22</td><td>private</td><td><code>generateTipsTv</code></td><td>7</td></tr>
 * <tr><td>23</td><td>private</td><td><code>initView</code></td><td>0</td></tr>
 * <tr><td>24</td><td>public</td><td><code>setDisagreeTvText</code></td><td>1</td></tr>
 * <tr><td>25</td><td>private</td><td><code>setViewSize</code></td><td>4</td></tr>
 * <tr><td>26</td><td>public</td><td><code>bindView</code></td><td>2</td></tr>
 * <tr><td>27</td><td>public</td><td><code>dismiss</code></td><td>0</td></tr>
 * <tr><td>28</td><td>public</td><td><code>show</code></td><td>0</td></tr>
 * <tr><td>29</td><td>public</td><td><code>bindView</code></td><td>3</td></tr>
 * <tr><td>30</td><td>public</td><td><code>onDismiss</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class SiteChangeDialog extends JDDialog {
    private static final long AUTO_CLOSE_MS = 3000;
    private final Handler autoCloseHandler;
    private final Runnable autoCloseRunnable;
    private TextView confirmButton;
    private final int countDownSec;
    private TextView disagreeTv;
    private TextView jdDialogTitle;
    private IListener listener;
    private boolean mSwitchChinese;
    private LinearLayout mainContainer;
    private LinearLayout rootView;
    private LinearLayout titleContainer;
    private SimpleDraweeView titleImg;

    public interface IListener {
        void onConfirm();

        void onDialogDismiss();

        void onUserClose(boolean flag);
    }

    static class IconDrawableWithPadding extends Drawable {
        private int alpha;
        private TextPaint paint;
        private Rect rect;
        private String text;

        public IconDrawableWithPadding(Context context, int index) {
            init(context.getString(index), getTypefaceWithMta(JdSdk.getInstance().getApplicationContext()));
        }

        static String decode(String text2) {
            return (TextUtils.isEmpty(text2) || !text2.contains("&#")) ? text2 : Html.fromHtml(text2).toString();
        }

        private Typeface getTypefaceWithMta(Context context) {
            try {
                return Typeface.createFromAsset(context.getAssets(), JDIconFontUtil.COMMON_PATH);
            } catch (Exception unused) {
                return null;
            }
        }

        private void init(String text2, Typeface typeface) {
            this.text = text2;
            this.alpha = 255;
            TextPaint textPaint = new TextPaint();
            this.paint = textPaint;
            textPaint.setTypeface(typeface);
            this.paint.setStyle(Paint.Style.FILL);
            this.paint.setTextAlign(Paint.Align.CENTER);
            this.paint.setUnderlineText(false);
            this.paint.setColor(-16777216);
            this.paint.setAntiAlias(true);
        }

        public IconDrawableWithPadding color(int index) {
            this.paint.setColor(index);
            invalidateSelf();
            return this;
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.paint.getTypeface() == null) {
                this.paint.setAlpha(0);
            }
            Rect bounds = this.rect;
            if (bounds == null) {
                bounds = getBounds();
            }
            Paint.FontMetrics fontMetrics = this.paint.getFontMetrics();
            int index = this.rect != null ? bounds.top : 0;
            String text2 = this.text;
            if (text2 == null) {
                text2 = "";
            }
            this.text = text2;
            canvas.drawText(decode(text2), bounds.exactCenterX(), index - fontMetrics.ascent, this.paint);
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return this.alpha;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int index) {
            this.alpha = index;
            this.paint.setAlpha(index);
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(@Nullable ColorFilter colorFilter) {
            this.paint.setColorFilter(colorFilter);
        }

        public IconDrawableWithPadding size(int index, int index12, Rect rect) {
            this.paint.setTextSize((index12 - rect.top) - rect.bottom);
            this.rect = new Rect(rect.left, rect.top, index - rect.right, index12 - rect.bottom);
            return this;
        }
    }

    public SiteChangeDialog(Context context) {
        super(context);
        this.autoCloseHandler = new Handler(Looper.getMainLooper());
        this.autoCloseRunnable = new Runnable() { // from class: com.jingdong.common.utils.inter.c
            @Override // java.lang.Runnable
            public final void run() {
                this.field37847.lambda$new$0();
            }
        };
        int configInt = HomeMobileConfig.getConfigInt("siteChangeDialogCountDown1388", 3);
        this.countDownSec = configInt;
        this.isSupportBottomClose = configInt > 0;
        initView();
    }

    private void bindBottomClose() {
        if (this.isSupportBottomClose) {
            setBottomCloseListener(new View.OnClickListener() { // from class: com.jingdong.common.utils.inter.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.field37848.lambda$bindBottomClose$7(view);
                }
            });
        }
    }

    private void bindCountDownTimer() {
        if (this.countDownSec <= 0) {
            return;
        }
        this.disagreeTv.setTextColor(-11513255);
        setDisagreeTvText(this.countDownSec);
        final AtomicInteger atomicInteger = new AtomicInteger(this.countDownSec);
        this.downTimer = new CountDownTimer(1000 * ((long) this.countDownSec), 1000L) { // from class: com.jingdong.common.utils.inter.SiteChangeDialog.1
            @Override // android.os.CountDownTimer
            public void onFinish() {
                if (SiteChangeDialog.this.listener != null) {
                    SiteChangeDialog.this.listener.onUserClose(true);
                    SiteChangeDialog.this.dismiss();
                }
            }

            @Override // android.os.CountDownTimer
            public void onTick(long value) {
                SiteChangeDialog.this.setDisagreeTvText(atomicInteger.getAndDecrement());
            }
        };
    }

    private void bindDisagree() {
        if (this.isSupportBottomClose) {
            bindCountDownTimer();
        } else {
            bindDisagreeClick();
        }
    }

    private void bindDisagreeClick() {
        this.disagreeTv.setText("暂不切换");
        this.disagreeTv.setTextColor(-11513255);
        this.disagreeTv.setOnClickListener(new View.OnClickListener() { // from class: com.jingdong.common.utils.inter.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.field37849.lambda$bindDisagreeClick$6(view);
            }
        });
    }

    private void bindMainContent(JDOverseasModel jDOverseasModel) {
        try {
            Bitmap bitmap = jDOverseasModel.mAreaPopBitmap;
            if (bitmap != null && !bitmap.isRecycled()) {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                if (width != 0 && height != 0) {
                    SimpleDraweeView simpleDraweeView = new SimpleDraweeView(getContext());
                    int iDip2px = DpiUtil.dip2px(getContext(), 247.0f);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iDip2px, (height * iDip2px) / width);
                    simpleDraweeView.setImageBitmap(bitmap);
                    simpleDraweeView.setLayoutParams(layoutParams);
                    this.mainContainer.addView(simpleDraweeView);
                    return;
                }
                bindMainContentOld(jDOverseasModel);
                return;
            }
            bindMainContentOld(jDOverseasModel);
        } catch (Throwable error2) {
            bindMainContentOld(jDOverseasModel);
            error2.printStackTrace();
        }
    }

    private View bindMainContentOld(JDOverseasModel jDOverseasModel) {
        String text2;
        String text22;
        String text3;
        String text4;
        String text5;
        IconDrawableWithPadding iconDrawableWithPadding;
        String text6;
        String text7;
        LinearLayout linearLayout = new LinearLayout(getContext());
        setViewSize(linearLayout, -2, -2, null);
        linearLayout.setGravity(1);
        linearLayout.setOrientation(1);
        int iDip2px = DpiUtil.dip2px(getContext(), 26.0f);
        int iDip2px2 = DpiUtil.dip2px(getContext(), 7.0f);
        Rect rect = new Rect(iDip2px2, iDip2px2, iDip2px2, iDip2px2);
        IconDrawableWithPadding iconDrawableWithPaddingColor = new IconDrawableWithPadding(getContext(), R.string.jdif_common_youhuiquan_new).size(iDip2px, iDip2px, rect).color(-306878);
        Context context = getContext();
        int index = R.string.jdif_common_daishouhuo12;
        IconDrawableWithPadding iconDrawableWithPaddingColor2 = new IconDrawableWithPadding(context, index).size(iDip2px, iDip2px, rect).color(-306878);
        IconDrawableWithPadding iconDrawableWithPaddingColor3 = new IconDrawableWithPadding(getContext(), R.string.jdif_common_daifukuan).size(iDip2px, iDip2px, rect).color(-306878);
        IconDrawableWithPadding iconDrawableWithPaddingColor4 = new IconDrawableWithPadding(getContext(), R.string.jdif_common_dongdongkefu).size(iDip2px, iDip2px, rect).color(-306878);
        int areaCode = jDOverseasModel.getAreaCode();
        if (areaCode != 0) {
            if (areaCode == 5) {
                text2 = "港澳專屬\r\n活動優惠";
                text7 = "多重支付好禮";
            } else if (areaCode != 7) {
                text2 = "海外专属\r\n活动优惠";
                text22 = "直邮/集运\r\n多种物流选择";
                text3 = "多重支付好礼";
                text4 = "跨境专属客服";
            } else {
                text2 = "月月好康\r\n多重回饋";
                text7 = "官方店\r\n限時$0運費";
            }
            iconDrawableWithPadding = iconDrawableWithPaddingColor2;
            text6 = "跨境專屬客服";
            text5 = "直郵/集運\r\n多種物流選擇";
            text3 = text7;
            TextView textView = new TextView(getContext());
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            textView.setGravity(17);
            setViewSize(textView, OpenAppJumpController.MODULE_ID_JSHOP_SIGN_RANK, -2, new Rect(0, 4, 0, 0));
            textView.setTextColor(-15066598);
            textView.setTextSize(0, DpiUtil.dip2px(this.jdDialogTitle.getContext(), 14.0f));
            textView.setText(jDOverseasModel.getAreaText());
            ConstraintLayout constraintLayout = new ConstraintLayout(getContext());
            setViewSize(constraintLayout, OpenAppJumpController.MODULE_ID_JSHOP_SIGN_RANK, -2, new Rect(0, 12, 0, 12));
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(constraintLayout);
            RelativeLayout relativeLayoutGenerateTipsTv = generateTipsTv(constraintLayout, R.id.site_pop_lt_layout, iconDrawableWithPaddingColor, text2, jDOverseasModel.getAreaIconImg1(), jDOverseasModel.getAreaIconText1(), jDOverseasModel.getAreaColor());
            setViewSize(relativeLayoutGenerateTipsTv, 120, -2, null);
            RelativeLayout relativeLayoutGenerateTipsTv2 = generateTipsTv(constraintLayout, R.id.site_pop_rt_layout, iconDrawableWithPadding, text5, jDOverseasModel.getAreaIconImg2(), jDOverseasModel.getAreaIconText2(), jDOverseasModel.getAreaColor());
            setViewSize(relativeLayoutGenerateTipsTv2, 120, -2, null);
            RelativeLayout relativeLayoutGenerateTipsTv3 = generateTipsTv(constraintLayout, R.id.site_pop_lb_layout, iconDrawableWithPaddingColor3, text3, jDOverseasModel.getAreaIconImg3(), jDOverseasModel.getAreaIconText3(), jDOverseasModel.getAreaColor());
            setViewSize(relativeLayoutGenerateTipsTv3, 120, -2, null);
            RelativeLayout relativeLayoutGenerateTipsTv4 = generateTipsTv(constraintLayout, R.id.site_pop_rb_layout, iconDrawableWithPaddingColor4, text6, jDOverseasModel.getAreaIconImg4(), jDOverseasModel.getAreaIconText4(), jDOverseasModel.getAreaColor());
            setViewSize(relativeLayoutGenerateTipsTv4, 120, -2, null);
            constraintSet.connect(relativeLayoutGenerateTipsTv.getId(), 3, 0, 3, 0);
            constraintSet.connect(relativeLayoutGenerateTipsTv.getId(), 6, 0, 6, 0);
            constraintSet.connect(relativeLayoutGenerateTipsTv2.getId(), 3, 0, 3, 0);
            constraintSet.connect(relativeLayoutGenerateTipsTv2.getId(), 7, 0, 7, 0);
            constraintSet.connect(relativeLayoutGenerateTipsTv3.getId(), 4, 0, 4, 0);
            constraintSet.connect(relativeLayoutGenerateTipsTv3.getId(), 6, 0, 6, 0);
            constraintSet.connect(relativeLayoutGenerateTipsTv4.getId(), 4, 0, 4, 0);
            constraintSet.connect(relativeLayoutGenerateTipsTv4.getId(), 7, 0, 7, 0);
            int iFindMaxHeight = findMaxHeight(relativeLayoutGenerateTipsTv, relativeLayoutGenerateTipsTv2, relativeLayoutGenerateTipsTv3, relativeLayoutGenerateTipsTv4);
            constraintSet.constrainHeight(relativeLayoutGenerateTipsTv.getId(), iFindMaxHeight);
            constraintSet.constrainHeight(relativeLayoutGenerateTipsTv2.getId(), iFindMaxHeight);
            constraintSet.constrainHeight(relativeLayoutGenerateTipsTv3.getId(), iFindMaxHeight);
            constraintSet.constrainHeight(relativeLayoutGenerateTipsTv4.getId(), iFindMaxHeight);
            float floatValue11 = 120;
            constraintSet.constrainWidth(relativeLayoutGenerateTipsTv.getId(), DpiUtil.dip2px(getContext(), floatValue11));
            constraintSet.constrainWidth(relativeLayoutGenerateTipsTv2.getId(), DpiUtil.dip2px(getContext(), floatValue11));
            constraintSet.constrainWidth(relativeLayoutGenerateTipsTv3.getId(), DpiUtil.dip2px(getContext(), floatValue11));
            constraintSet.constrainWidth(relativeLayoutGenerateTipsTv4.getId(), DpiUtil.dip2px(getContext(), floatValue11));
            View view = new View(getContext());
            view.setId(R.id.site_pop_space);
            constraintLayout.addView(view);
            constraintSet.constrainHeight(view.getId(), DpiUtil.dip2px(getContext(), 8.0f));
            constraintSet.constrainWidth(view.getId(), 0);
            constraintSet.connect(view.getId(), 3, relativeLayoutGenerateTipsTv.getId(), 4);
            constraintSet.connect(view.getId(), 4, relativeLayoutGenerateTipsTv3.getId(), 3);
            constraintSet.connect(view.getId(), 6, 0, 6);
            constraintSet.connect(view.getId(), 7, 0, 7);
            constraintSet.createVerticalChain(0, 3, 0, 4, new int[]{relativeLayoutGenerateTipsTv.getId(), view.getId(), relativeLayoutGenerateTipsTv3.getId()}, null, 2);
            constraintSet.createVerticalChain(0, 3, 0, 4, new int[]{relativeLayoutGenerateTipsTv2.getId(), view.getId(), relativeLayoutGenerateTipsTv4.getId()}, null, 2);
            constraintSet.applyTo(constraintLayout);
            linearLayout.addView(textView);
            linearLayout.addView(constraintLayout);
            this.mainContainer.addView(linearLayout);
            return linearLayout;
        }
        iconDrawableWithPaddingColor2 = new IconDrawableWithPadding(getContext(), R.string.jdif_common_fenlei12).size(iDip2px, iDip2px, rect).color(-306878);
        iconDrawableWithPaddingColor4 = new IconDrawableWithPadding(getContext(), index).size(iDip2px, iDip2px, rect).color(-306878);
        text2 = "本地专属优惠";
        text22 = "更多商品种类";
        text3 = "本地支付方式";
        text4 = "配送上门\r\n或自提";
        iconDrawableWithPadding = iconDrawableWithPaddingColor2;
        text5 = text22;
        text6 = text4;
        TextView textView2 = new TextView(getContext());
        textView2.setMovementMethod(LinkMovementMethod.getInstance());
        textView2.setGravity(17);
        setViewSize(textView2, OpenAppJumpController.MODULE_ID_JSHOP_SIGN_RANK, -2, new Rect(0, 4, 0, 0));
        textView2.setTextColor(-15066598);
        textView2.setTextSize(0, DpiUtil.dip2px(this.jdDialogTitle.getContext(), 14.0f));
        textView2.setText(jDOverseasModel.getAreaText());
        ConstraintLayout constraintLayout2 = new ConstraintLayout(getContext());
        setViewSize(constraintLayout2, OpenAppJumpController.MODULE_ID_JSHOP_SIGN_RANK, -2, new Rect(0, 12, 0, 12));
        ConstraintSet constraintSet2 = new ConstraintSet();
        constraintSet2.clone(constraintLayout2);
        RelativeLayout relativeLayoutGenerateTipsTv5 = generateTipsTv(constraintLayout2, R.id.site_pop_lt_layout, iconDrawableWithPaddingColor, text2, jDOverseasModel.getAreaIconImg1(), jDOverseasModel.getAreaIconText1(), jDOverseasModel.getAreaColor());
        setViewSize(relativeLayoutGenerateTipsTv5, 120, -2, null);
        RelativeLayout relativeLayoutGenerateTipsTv6 = generateTipsTv(constraintLayout2, R.id.site_pop_rt_layout, iconDrawableWithPadding, text5, jDOverseasModel.getAreaIconImg2(), jDOverseasModel.getAreaIconText2(), jDOverseasModel.getAreaColor());
        setViewSize(relativeLayoutGenerateTipsTv6, 120, -2, null);
        RelativeLayout relativeLayoutGenerateTipsTv7 = generateTipsTv(constraintLayout2, R.id.site_pop_lb_layout, iconDrawableWithPaddingColor3, text3, jDOverseasModel.getAreaIconImg3(), jDOverseasModel.getAreaIconText3(), jDOverseasModel.getAreaColor());
        setViewSize(relativeLayoutGenerateTipsTv7, 120, -2, null);
        RelativeLayout relativeLayoutGenerateTipsTv8 = generateTipsTv(constraintLayout2, R.id.site_pop_rb_layout, iconDrawableWithPaddingColor4, text6, jDOverseasModel.getAreaIconImg4(), jDOverseasModel.getAreaIconText4(), jDOverseasModel.getAreaColor());
        setViewSize(relativeLayoutGenerateTipsTv8, 120, -2, null);
        constraintSet2.connect(relativeLayoutGenerateTipsTv5.getId(), 3, 0, 3, 0);
        constraintSet2.connect(relativeLayoutGenerateTipsTv5.getId(), 6, 0, 6, 0);
        constraintSet2.connect(relativeLayoutGenerateTipsTv6.getId(), 3, 0, 3, 0);
        constraintSet2.connect(relativeLayoutGenerateTipsTv6.getId(), 7, 0, 7, 0);
        constraintSet2.connect(relativeLayoutGenerateTipsTv7.getId(), 4, 0, 4, 0);
        constraintSet2.connect(relativeLayoutGenerateTipsTv7.getId(), 6, 0, 6, 0);
        constraintSet2.connect(relativeLayoutGenerateTipsTv8.getId(), 4, 0, 4, 0);
        constraintSet2.connect(relativeLayoutGenerateTipsTv8.getId(), 7, 0, 7, 0);
        int iFindMaxHeight2 = findMaxHeight(relativeLayoutGenerateTipsTv5, relativeLayoutGenerateTipsTv6, relativeLayoutGenerateTipsTv7, relativeLayoutGenerateTipsTv8);
        constraintSet2.constrainHeight(relativeLayoutGenerateTipsTv5.getId(), iFindMaxHeight2);
        constraintSet2.constrainHeight(relativeLayoutGenerateTipsTv6.getId(), iFindMaxHeight2);
        constraintSet2.constrainHeight(relativeLayoutGenerateTipsTv7.getId(), iFindMaxHeight2);
        constraintSet2.constrainHeight(relativeLayoutGenerateTipsTv8.getId(), iFindMaxHeight2);
        float floatValue12 = 120;
        constraintSet2.constrainWidth(relativeLayoutGenerateTipsTv5.getId(), DpiUtil.dip2px(getContext(), floatValue12));
        constraintSet2.constrainWidth(relativeLayoutGenerateTipsTv6.getId(), DpiUtil.dip2px(getContext(), floatValue12));
        constraintSet2.constrainWidth(relativeLayoutGenerateTipsTv7.getId(), DpiUtil.dip2px(getContext(), floatValue12));
        constraintSet2.constrainWidth(relativeLayoutGenerateTipsTv8.getId(), DpiUtil.dip2px(getContext(), floatValue12));
        View view2 = new View(getContext());
        view2.setId(R.id.site_pop_space);
        constraintLayout2.addView(view2);
        constraintSet2.constrainHeight(view2.getId(), DpiUtil.dip2px(getContext(), 8.0f));
        constraintSet2.constrainWidth(view2.getId(), 0);
        constraintSet2.connect(view2.getId(), 3, relativeLayoutGenerateTipsTv5.getId(), 4);
        constraintSet2.connect(view2.getId(), 4, relativeLayoutGenerateTipsTv7.getId(), 3);
        constraintSet2.connect(view2.getId(), 6, 0, 6);
        constraintSet2.connect(view2.getId(), 7, 0, 7);
        constraintSet2.createVerticalChain(0, 3, 0, 4, new int[]{relativeLayoutGenerateTipsTv5.getId(), view2.getId(), relativeLayoutGenerateTipsTv7.getId()}, null, 2);
        constraintSet2.createVerticalChain(0, 3, 0, 4, new int[]{relativeLayoutGenerateTipsTv6.getId(), view2.getId(), relativeLayoutGenerateTipsTv8.getId()}, null, 2);
        constraintSet2.applyTo(constraintLayout2);
        linearLayout.addView(textView2);
        linearLayout.addView(constraintLayout2);
        this.mainContainer.addView(linearLayout);
        return linearLayout;
    }

    private void bindSwitchChineseView() {
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.setLayoutParams(new FrameLayout.LayoutParams(dip(OpenAppJumpController.MODULE_ID_ARTICLE_DETAIL), -2));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setGravity(1);
        linearLayout.setOrientation(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(dip(12));
        linearLayout.setBackground(gradientDrawable);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dip(38);
        relativeLayout.addView(linearLayout, layoutParams);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageResource(R.drawable.home_icon_language_change);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(dip(90), dip(87));
        layoutParams2.addRule(14);
        relativeLayout.addView(imageView, layoutParams2);
        TextView textView = new TextView(getContext());
        textView.setGravity(17);
        textView.setText(HomeMobileConfig.getConfigString("CnDialogTitle", "Switch Language"));
        textView.setTextColor(-15066598);
        textView.setTypeface(Typeface.defaultFromStyle(1));
        textView.setTextSize(0, dip(16));
        textView.setPadding(0, dip(58), 0, 0);
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{1308501598, 1308622847});
        gradientDrawable2.setCornerRadius(dip(12));
        textView.setBackground(gradientDrawable2);
        linearLayout.addView(textView, new LinearLayout.LayoutParams(-1, dip(98)));
        TextView textView2 = new TextView(getContext());
        textView2.setGravity(17);
        textView2.setText(HomeMobileConfig.getConfigString("CnDialogSubTitle", "You can switch the JD APP to Chinese"));
        textView2.setTextColor(-13421773);
        textView2.setTextSize(0, dip(14));
        linearLayout.addView(textView2, new LinearLayout.LayoutParams(-1, -2));
        TextView textView3 = new TextView(getContext());
        this.confirmButton = textView3;
        textView3.setIncludeFontPadding(false);
        this.confirmButton.setGravity(17);
        this.confirmButton.setText(HomeMobileConfig.getConfigString("CnDialogTopBtn", "Switch Chinese"));
        this.confirmButton.setTextColor(-1);
        this.confirmButton.setBackgroundResource(R.drawable.dialog_red_button_new_14);
        this.confirmButton.setTextSize(0, dip(16));
        this.confirmButton.setOnClickListener(new View.OnClickListener() { // from class: com.jingdong.common.utils.inter.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.field37854.lambda$bindSwitchChineseView$4(view);
            }
        });
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(dip(OpenAppJumpController.MODULE_ID_ABOUT), dip(40));
        layoutParams3.topMargin = dip(16);
        linearLayout.addView(this.confirmButton, layoutParams3);
        TextView textView4 = new TextView(getContext());
        this.disagreeTv = textView4;
        textView4.setIncludeFontPadding(false);
        this.disagreeTv.setGravity(17);
        this.disagreeTv.setText(HomeMobileConfig.getConfigString("CnDialogBottomBtn", "Do not switch"));
        this.disagreeTv.setTextColor(-15066598);
        this.disagreeTv.setBackgroundResource(R.drawable.dialog_line_button_14);
        this.disagreeTv.setTextSize(0, dip(16));
        this.disagreeTv.setOnClickListener(new View.OnClickListener() { // from class: com.jingdong.common.utils.inter.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.field37855.lambda$bindSwitchChineseView$5(view);
            }
        });
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(dip(OpenAppJumpController.MODULE_ID_ABOUT), dip(40));
        layoutParams4.topMargin = dip(12);
        layoutParams4.bottomMargin = dip(24);
        linearLayout.addView(this.disagreeTv, layoutParams4);
        setContentView(relativeLayout);
        useBg(false);
    }

    private int dip(int index) {
        return DpiUtil.dip2px(getContext(), index);
    }

    private int findMaxHeight(View... viewArr) {
        int index = 0;
        for (View view : viewArr) {
            view.measure(0, 0);
            int measuredHeight = view.getMeasuredHeight();
            if (measuredHeight > index) {
                index = measuredHeight;
            }
        }
        return index;
    }

    private static RelativeLayout generateTipsTv(ViewGroup viewGroup, int index, Drawable drawable, String text2, String text22, String text3, int index12) {
        Context context = viewGroup.getContext();
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setId(index);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(DpiUtil.dip2px(context, 6.0f));
        gradientDrawable.setColor(index12);
        relativeLayout.setBackgroundDrawable(gradientDrawable);
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(context);
        simpleDraweeView.setScaleType(ImageView.ScaleType.FIT_XY);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(DpiUtil.dip2px(context, 26.0f), DpiUtil.dip2px(context, 26.0f));
        layoutParams.setMargins(DpiUtil.dip2px(context, 5.0f), 0, 0, 0);
        layoutParams.addRule(15);
        relativeLayout.addView(simpleDraweeView, layoutParams);
        JDImageUtils.displayImage(text22, simpleDraweeView, new JDDisplayImageOptions().showImageForEmptyUri(drawable).showImageOnFail(drawable).showImageOnLoading(drawable));
        TextView textView = new TextView(context);
        textView.setTextSize(0, DpiUtil.dip2px(context, 12.0f));
        textView.setPadding(0, -3, 0, -3);
        textView.setTextColor(-10921639);
        textView.setMaxLines(2);
        textView.setGravity(16);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.setMargins(DpiUtil.dip2px(context, 30.0f), 0, DpiUtil.dip2px(context, 8.0f), 0);
        layoutParams2.addRule(15);
        relativeLayout.addView(textView, layoutParams2);
        if (!TextUtils.isEmpty(text3)) {
            text2 = text3;
        }
        textView.setText(text2);
        relativeLayout.setPadding(0, DpiUtil.dip2px(context, 10.0f), 0, DpiUtil.dip2px(context, 10.0f));
        viewGroup.addView(relativeLayout);
        return relativeLayout;
    }

    private void initView() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.rootView = linearLayout;
        setViewSize(linearLayout, 295, -2, null);
        this.rootView.setGravity(1);
        this.rootView.setOrientation(1);
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.titleContainer = linearLayout2;
        setViewSize(linearLayout2, -2, -2, new Rect(0, 24, 0, 12));
        this.titleContainer.setGravity(16);
        this.titleContainer.setOrientation(0);
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(getContext());
        this.titleImg = simpleDraweeView;
        setViewSize(simpleDraweeView, 16, 16, new Rect(0, 0, 2, 0));
        this.titleImg.setScaleType(ImageView.ScaleType.FIT_XY);
        TextView textView = new TextView(getContext());
        this.jdDialogTitle = textView;
        setViewSize(textView, -2, -2, null);
        this.jdDialogTitle.setGravity(17);
        this.jdDialogTitle.setTextColor(-15066598);
        TextView textView2 = this.jdDialogTitle;
        textView2.setTextSize(0, DpiUtil.dip2px(textView2.getContext(), 16.0f));
        this.jdDialogTitle.setTypeface(Typeface.defaultFromStyle(1));
        this.titleContainer.addView(this.titleImg);
        this.titleContainer.addView(this.jdDialogTitle);
        LinearLayout linearLayout3 = new LinearLayout(getContext());
        this.mainContainer = linearLayout3;
        setViewSize(linearLayout3, -2, -2, null);
        this.mainContainer.setGravity(1);
        this.mainContainer.setOrientation(1);
        TextView textView3 = new TextView(getContext());
        this.confirmButton = textView3;
        setViewSize(textView3, OpenAppJumpController.MODULE_ID_JSHOP_SIGN_RANK, 40, new Rect(0, 16, 0, 0));
        TextView textView4 = this.confirmButton;
        textView4.setTextSize(0, DpiUtil.dip2px(textView4.getContext(), 16.0f));
        this.confirmButton.getPaint().setFakeBoldText(true);
        this.confirmButton.setGravity(17);
        this.confirmButton.setTextColor(-1);
        this.confirmButton.setBackgroundResource(R.drawable.dialog_red_button_new_14);
        TextView textView5 = new TextView(getContext());
        this.disagreeTv = textView5;
        setViewSize(textView5, OpenAppJumpController.MODULE_ID_JSHOP_SIGN_RANK, 26, new Rect(0, 6, 0, 10));
        TextView textView6 = this.disagreeTv;
        textView6.setTextSize(0, DpiUtil.dip2px(textView6.getContext(), 14.0f));
        this.disagreeTv.setGravity(17);
        this.disagreeTv.setTextColor(getContext().getResources().getColor(R.color.c_808080));
        this.rootView.addView(this.titleContainer);
        this.rootView.addView(this.mainContainer);
        this.rootView.addView(this.confirmButton);
        this.rootView.addView(this.disagreeTv);
        setContentView(this.rootView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$bindBottomClose$7(View view) {
        EventCollector.onViewPreClickedStatic(view);
        IListener iListener = this.listener;
        if (iListener != null) {
            iListener.onUserClose(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$bindDisagreeClick$6(View view) {
        EventCollector.onViewPreClickedStatic(view);
        IListener iListener = this.listener;
        if (iListener != null) {
            iListener.onUserClose(false);
            dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$bindSwitchChineseView$4(View view) {
        EventCollector.onViewPreClickedStatic(view);
        IListener iListener = this.listener;
        if (iListener != null) {
            iListener.onConfirm();
        }
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$bindSwitchChineseView$5(View view) {
        EventCollector.onViewPreClickedStatic(view);
        IListener iListener = this.listener;
        if (iListener != null) {
            iListener.onUserClose(false);
            dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$bindView$1(IListener iListener, DialogInterface dialogInterface) {
        if (iListener != null) {
            iListener.onDialogDismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$bindView$2(IListener iListener, View view) {
        EventCollector.onViewPreClickedStatic(view);
        if (iListener != null) {
            iListener.onConfirm();
        }
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$bindView$3(IListener iListener, DialogInterface dialogInterface) {
        if (iListener != null) {
            iListener.onDialogDismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        IListener iListener = this.listener;
        if (iListener != null) {
            iListener.onUserClose(true);
        }
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDisagreeTvText(int index) {
        StringBuilder sb2;
        String text2;
        if (index < 0) {
            index = 0;
        }
        String strValueOf = String.valueOf(index);
        String string = index + "秒后自动关闭";
        if (MultiLanguageManager.getInstance().getCurrentLanguage() != Language.zh_rHK) {
            if (MultiLanguageManager.getInstance().getCurrentLanguage() == Language.en_rUS) {
                sb2 = new StringBuilder();
                sb2.append("Auto close in ");
                sb2.append(index);
                text2 = " seconds";
            }
            SpannableString spannableString = new SpannableString(string);
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(-61661);
            int iIndexOf = string.indexOf(strValueOf);
            spannableString.setSpan(foregroundColorSpan, iIndexOf, strValueOf.length() + iIndexOf, 17);
            this.disagreeTv.setText(spannableString);
        }
        sb2 = new StringBuilder();
        sb2.append(index);
        text2 = "秒後自動關閉";
        sb2.append(text2);
        string = sb2.toString();
        SpannableString spannableString2 = new SpannableString(string);
        ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(-61661);
        int iIndexOf2 = string.indexOf(strValueOf);
        spannableString2.setSpan(foregroundColorSpan2, iIndexOf2, strValueOf.length() + iIndexOf2, 17);
        this.disagreeTv.setText(spannableString2);
    }

    private static void setViewSize(View view, int index, int index12, Rect rect) {
        Context context;
        if (view == null || (context = view.getContext()) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new LinearLayout.LayoutParams(-2, -2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (index > 0) {
            index = DpiUtil.dip2px(context, index);
        }
        marginLayoutParams.width = index;
        if (index12 > 0) {
            index12 = DpiUtil.dip2px(context, index12);
        }
        marginLayoutParams.height = index12;
        if (rect != null) {
            marginLayoutParams.setMargins(DpiUtil.dip2px(context, rect.left), DpiUtil.dip2px(context, rect.top), DpiUtil.dip2px(context, rect.right), DpiUtil.dip2px(context, rect.bottom));
        }
        view.setLayoutParams(marginLayoutParams);
    }

    public void bindView(JDOverseasModel jDOverseasModel, IListener iListener) {
        bindView(jDOverseasModel, iListener, false);
    }

    @Override // com.jingdong.common.ui.JDDialog, com.jingdong.common.unification.dialog.UnBaseDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        this.autoCloseHandler.removeCallbacks(this.autoCloseRunnable);
        CountDownTimer countDownTimer = this.downTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        try {
            super.dismiss();
        } catch (Throwable error2) {
            error2.printStackTrace();
        }
    }

    @Override // com.jingdong.common.ui.JDDialog, com.jingdong.common.unification.dialog.UnBaseDialog, android.app.Dialog
    public void show() {
        CountDownTimer countDownTimer;
        try {
            super.show();
            if (this.isSupportBottomClose && (countDownTimer = this.downTimer) != null) {
                countDownTimer.start();
            }
            if (this.mSwitchChinese) {
                this.autoCloseHandler.postDelayed(this.autoCloseRunnable, 3000L);
            }
        } catch (Throwable error2) {
            error2.printStackTrace();
        }
    }

    public void bindView(JDOverseasModel jDOverseasModel, final IListener iListener, boolean flag) {
        String text2;
        DialogInterface.OnDismissListener onDismissListener;
        this.listener = iListener;
        this.mSwitchChinese = flag;
        if (flag) {
            bindSwitchChineseView();
            bindBottomClose();
            onDismissListener = new DialogInterface.OnDismissListener() { // from class: com.jingdong.common.utils.inter.f
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    SiteChangeDialog.lambda$bindView$1(iListener, dialogInterface);
                }
            };
        } else {
            IconDrawable iconDrawable = new IconDrawable(getContext(), R.string.jdif_common_guojizhan12);
            iconDrawable.setColorFilter(EnvSwitcherAttr.TEXTVIEW_COLOR_NORMAL, PorterDuff.Mode.SRC_ATOP);
            JDImageUtils.displayImage(jDOverseasModel.getAreaImg(), this.titleImg, new JDDisplayImageOptions().showImageForEmptyUri(iconDrawable).showImageOnFail(iconDrawable).showImageOnLoading(iconDrawable));
            this.jdDialogTitle.setText(jDOverseasModel.isEnLanguage() ? "Switch Country/Region" : getContext().getString(R.string.home_switch_site));
            bindMainContent(jDOverseasModel);
            if (jDOverseasModel.isEnLanguage()) {
                text2 = "Switch";
            } else {
                text2 = getContext().getString(R.string.home_switch_to) + jDOverseasModel.getAreaMultiLanName() + getContext().getString(R.string.home_site);
            }
            this.confirmButton.setText(text2);
            this.confirmButton.setOnClickListener(new View.OnClickListener() { // from class: com.jingdong.common.utils.inter.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.field37851.lambda$bindView$2(iListener, view);
                }
            });
            bindDisagree();
            bindBottomClose();
            onDismissListener = new DialogInterface.OnDismissListener() { // from class: com.jingdong.common.utils.inter.h
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    SiteChangeDialog.lambda$bindView$3(iListener, dialogInterface);
                }
            };
        }
        setOnDismissListener(onDismissListener);
    }
}
