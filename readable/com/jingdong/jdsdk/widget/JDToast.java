package com.jingdong.jdsdk.widget;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.jingdong.common.ui.JDAdaptiveTextView;
import com.jingdong.jdsdk.widget.context.ContextSafeWrapper;
import com.jingdong.sdk.jdtoast.R;
import ie0.b;

/**
 * 逆向注释：`com/jingdong/jdsdk/widget/JDToast.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`MODE_BOTTOM`、`MODE_BOTTOM_Y`、`MODE_CENTER`、`MODE_CENTER_NO_ICON`、`MODE_CUSTOM_CENTER`、`MODE_IMAGE_ERROR`、`MODE_IMAGE_EXCLAMATORY`、`MODE_IMAGE_TICK`、`MODE_IMAGE_WARNING`、`MODE_NO_ICON`、`MODE_NO_ICON_NO_TITLE`、`f40456iv`。
 *
 * <h3>成员方法（14 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>getLayoutInflater</code></td><td>1</td></tr>
 * <tr><td>2</td><td>private</td><td><code>initBottomView</code></td><td>1</td></tr>
 * <tr><td>3</td><td>private</td><td><code>initCenterMessageView</code></td><td>1</td></tr>
 * <tr><td>4</td><td>private</td><td><code>initCenterNoIconView</code></td><td>1</td></tr>
 * <tr><td>5</td><td>private</td><td><code>initCenterTitleMessageView</code></td><td>1</td></tr>
 * <tr><td>6</td><td>private</td><td><code>initCenterView</code></td><td>1</td></tr>
 * <tr><td>7</td><td>private</td><td><code>initCustomCenter</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>setCustomViewByCenter</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>setImage</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>setImageResource</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>setSubTitleText</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>setText</code></td><td>1</td></tr>
 * <tr><td>13</td><td>private</td><td><code>initBottomView</code></td><td>2</td></tr>
 * <tr><td>14</td><td>public</td><td><code>setText</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDToast extends Toast {
    public static final byte MODE_BOTTOM = 2;
    public static final byte MODE_BOTTOM_Y = 3;
    public static final byte MODE_CENTER = 1;
    public static final byte MODE_CENTER_NO_ICON = 4;
    public static final byte MODE_CUSTOM_CENTER = 5;
    public static final byte MODE_IMAGE_ERROR = 3;
    public static final byte MODE_IMAGE_EXCLAMATORY = 1;
    public static final byte MODE_IMAGE_TICK = 2;
    public static final byte MODE_IMAGE_WARNING = 5;
    public static final byte MODE_NO_ICON = 6;
    public static final byte MODE_NO_ICON_NO_TITLE = 7;
    private static final String TAG = "JDToast";
    private FrameLayout centerRootLayout;
    private int currentMode;
    private boolean isDarkMode;

    /* JADX INFO: renamed from: iv, reason: collision with root package name */
    public ImageView f40456iv;

    /* JADX INFO: renamed from: tv, reason: collision with root package name */
    public TextView f40457tv;
    public TextView tvSub;

    public JDToast(Context context, byte b11) {
        super(context);
        this.isDarkMode = false;
        com.jingdong.sdk.jdtoast.ToastUtils.ensureToastInitialized();
        this.currentMode = b11;
        this.isDarkMode = com.jingdong.sdk.jdtoast.ToastUtils.isDark();
        int index = this.currentMode;
        if (index == 1) {
            initCenterView(context);
        } else if (index == 2) {
            initBottomView(context);
        } else if (index == 4) {
            initCenterNoIconView(context);
        } else if (index == 5) {
            initCustomCenter(context);
        } else if (index == 6) {
            initCenterTitleMessageView(context);
        } else if (index == 7) {
            initCenterMessageView(context);
        }
        if (this.isDarkMode) {
            TextView textView = this.f40457tv;
            if (textView != null && (textView instanceof JDAdaptiveTextView)) {
                ((JDAdaptiveTextView) textView).setDarkMode(true);
            }
            TextView textView2 = this.tvSub;
            if (textView2 == null || !(textView2 instanceof JDAdaptiveTextView)) {
                return;
            }
            ((JDAdaptiveTextView) textView2).setDarkMode(true);
        }
    }

    private LayoutInflater getLayoutInflater(Context context) {
        return Build.VERSION.SDK_INT >= 24 ? LayoutInflater.from(context).cloneInContext(new ContextSafeWrapper(context)) : LayoutInflater.from(context);
    }

    private void initBottomView(Context context) {
        View viewInflate = getLayoutInflater(context).inflate(R.layout.jd_common_toast_style_bottom, (ViewGroup) null);
        viewInflate.setBackgroundResource(this.isDarkMode ? R.drawable.jd_toast_common_bg_dark : R.drawable.jd_toast_common_bg);
        setView(viewInflate);
        this.f40457tv = (TextView) viewInflate.findViewById(R.id.jd_toast_txt);
    }

    private void initCenterMessageView(Context context) {
        View viewInflate = getLayoutInflater(context).inflate(R.layout.jd_common_small_text_toast_style, (ViewGroup) null);
        viewInflate.setBackgroundResource(this.isDarkMode ? R.drawable.jd_toast_common_bg_dark : R.drawable.jd_toast_common_bg);
        this.f40457tv = (TextView) viewInflate.findViewById(R.id.jd_toast_txt);
        setView(viewInflate);
        setGravity(17, 0, 0);
    }

    private void initCenterNoIconView(Context context) {
        View viewInflate = getLayoutInflater(context).inflate(R.layout.jd_common_toast_style_bottom, (ViewGroup) null);
        viewInflate.setBackgroundResource(this.isDarkMode ? R.drawable.jd_toast_common_bg_dark : R.drawable.jd_toast_common_bg);
        setView(viewInflate);
        this.f40457tv = (TextView) viewInflate.findViewById(R.id.jd_toast_txt);
        setGravity(17, 0, 0);
    }

    private void initCenterTitleMessageView(Context context) {
        View viewInflate = getLayoutInflater(context).inflate(R.layout.jd_common_toast_style_center, (ViewGroup) null);
        viewInflate.setBackgroundResource(this.isDarkMode ? R.drawable.jd_toast_common_bg_dark : R.drawable.jd_toast_common_bg);
        ((ImageView) viewInflate.findViewById(R.id.jd_toast_image)).setVisibility(8);
        this.f40457tv = (TextView) viewInflate.findViewById(R.id.jd_toast_txt);
        this.tvSub = (TextView) viewInflate.findViewById(R.id.jd_toast_txt_sub);
        setView(viewInflate);
        setGravity(17, 0, 0);
    }

    private void initCenterView(Context context) {
        View viewInflate = getLayoutInflater(context).inflate(R.layout.jd_common_toast_style_center, (ViewGroup) null);
        viewInflate.setBackgroundResource(this.isDarkMode ? R.drawable.jd_toast_common_bg_dark : R.drawable.jd_toast_common_bg);
        setView(viewInflate);
        this.f40457tv = (TextView) viewInflate.findViewById(R.id.jd_toast_txt);
        this.tvSub = (TextView) viewInflate.findViewById(R.id.jd_toast_txt_sub);
        this.f40456iv = (ImageView) viewInflate.findViewById(R.id.jd_toast_image);
        setGravity(17, 0, 0);
    }

    private void initCustomCenter(Context context) {
        View viewInflate = getLayoutInflater(context).inflate(R.layout.jd_toast_center, (ViewGroup) null);
        viewInflate.setBackgroundResource(this.isDarkMode ? R.drawable.jd_toast_common_bg_dark : R.drawable.jd_toast_common_bg);
        setView(viewInflate);
        this.centerRootLayout = (FrameLayout) viewInflate.findViewById(R.id.rootView);
        setGravity(17, 0, 0);
    }

    public void setCustomViewByCenter(View view) {
        FrameLayout frameLayout = this.centerRootLayout;
        if (frameLayout != null) {
            frameLayout.addView(view);
        }
    }

    public void setImage(byte b11) {
        int index;
        ImageView imageView = this.f40456iv;
        if (imageView == null) {
            return;
        }
        if (b11 == 1) {
            index = this.isDarkMode ? R.drawable.jd_toast_exclamation_dark : R.drawable.jd_toast_exclamation;
        } else if (b11 == 2) {
            index = this.isDarkMode ? R.drawable.jd_toast_tick_dark : R.drawable.jd_toast_tick;
        } else if (b11 == 3) {
            index = this.isDarkMode ? R.drawable.jd_toast_error_dark : R.drawable.jd_toast_error;
        } else if (b11 != 5) {
            return;
        } else {
            index = this.isDarkMode ? R.drawable.jd_toast_warning_dark : R.drawable.jd_toast_warning;
        }
        imageView.setBackgroundResource(index);
    }

    public void setImageResource(int index) {
        try {
            this.f40456iv.setBackgroundResource(index);
        } catch (Exception unused) {
            this.f40456iv.setBackgroundResource(this.isDarkMode ? R.drawable.jd_toast_exclamation_dark : R.drawable.jd_toast_exclamation);
        }
    }

    public void setSubTitleText(String text2) {
        TextView textView = this.f40457tv;
        if (textView != null) {
            textView.setVisibility(8);
        }
        if (this.tvSub != null) {
            if (TextUtils.isEmpty(text2)) {
                this.tvSub.setVisibility(8);
                return;
            }
            this.tvSub.setVisibility(0);
            this.tvSub.setText(text2);
            ToastTextWidthFixer.getAByTextView(this.tvSub, text2);
        }
    }

    @Override // android.widget.Toast
    public void setText(CharSequence charSequence) {
        TextView textView = this.f40457tv;
        if (textView == null) {
            return;
        }
        textView.setText(charSequence);
        TextView textView2 = this.tvSub;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        ToastTextWidthFixer.getAByTextView(this.f40457tv, charSequence);
    }

    public JDToast(Context context, int index) {
        super(context);
        this.isDarkMode = false;
        com.jingdong.sdk.jdtoast.ToastUtils.ensureToastInitialized();
        initBottomView(context, index);
    }

    private void initBottomView(Context context, int index) {
        View viewInflate = getLayoutInflater(context).inflate(R.layout.jd_common_toast_style_bottom, (ViewGroup) null);
        viewInflate.setBackgroundResource(this.isDarkMode ? R.drawable.jd_toast_common_bg_dark : R.drawable.jd_toast_common_bg);
        setView(viewInflate);
        this.f40457tv = (TextView) viewInflate.findViewById(R.id.jd_toast_txt);
        setGravity(80, 0, index);
    }

    public void setText(String text2, String text22) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        setText(text2);
        if (this.tvSub != null) {
            if (TextUtils.isEmpty(text22)) {
                this.tvSub.setVisibility(8);
            } else {
                this.tvSub.setVisibility(0);
                this.tvSub.setText(text22);
                ToastTextWidthFixer.getAByTextView(this.tvSub, text22);
            }
        }
        b.c(this.f40457tv, this.tvSub, text2, text22);
    }
}
