package com.jingdong.jdsdk.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.drawee.view.SimpleDraweeView;
import com.jingdong.common.R;
import com.jingdong.jdsdk.utils.RemoteImageUtil;
import com.jingdong.wireless.iconfont.IconDrawable;
import com.jingdong.wireless.iconfont.widget.IconImpl;
import java.io.File;

/**
 * 逆向注释：`com/jingdong/jdsdk/widget/RemoteImageView.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>dealImage</code></td><td>0</td></tr>
 * <tr><td>3</td><td>private</td><td><code>initCustomAttrs</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>rotaView</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class RemoteImageView extends SimpleDraweeView {
    private String iconRes;
    private boolean isFromLocal;
    private int ivColor;
    private String ivId;
    private String moduleId;
    private float rotaAngle;
    private String ttfPath;

    class ToastTextWidthFixer implements Runnable {
        ToastTextWidthFixer() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RemoteImageView.this.dealImage();
        }
    }

    public RemoteImageView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dealImage() {
        try {
            if (!TextUtils.isEmpty(this.iconRes) && !TextUtils.isEmpty(this.ivId)) {
                if (TextUtils.isEmpty(this.ttfPath)) {
                    this.ttfPath = "common.ttf";
                }
                String strConcat = "fonts".concat(File.separator).concat(this.ttfPath);
                int iMin = Math.min(getWidth(), getHeight());
                IconDrawable iconDrawable = new IconDrawable(getContext(), new IconImpl("", this.iconRes), strConcat);
                if (iMin != 0) {
                    iconDrawable.sizePx(iMin);
                }
                if (TextUtils.isEmpty(this.moduleId)) {
                    this.moduleId = "21";
                }
                RemoteImageUtil.setImageUrlFromXjs(this, this.moduleId, this.ivId, iconDrawable, this.ivColor);
            } else if (!TextUtils.isEmpty(this.iconRes)) {
                if (TextUtils.isEmpty(this.ttfPath)) {
                    this.ttfPath = "common.ttf";
                }
                String strConcat2 = "fonts".concat(File.separator).concat(this.ttfPath);
                int iMin2 = Math.min(getWidth(), getHeight());
                IconDrawable iconDrawable2 = new IconDrawable(getContext(), new IconImpl("", this.iconRes), strConcat2);
                if (iMin2 != 0) {
                    iconDrawable2.sizePx(iMin2);
                }
                setImageDrawable(iconDrawable2);
                int index = this.ivColor;
                if (index != -1) {
                    setColorFilter(index);
                } else {
                    clearColorFilter();
                }
            } else if (!TextUtils.isEmpty(this.ivId)) {
                if (TextUtils.isEmpty(this.moduleId)) {
                    this.moduleId = "21";
                }
                RemoteImageUtil.setImageUrlFromXjs(this, this.moduleId, this.ivId, null, this.ivColor);
            }
            float floatValue11 = this.rotaAngle;
            if (0.0f != floatValue11) {
                rotaView(this, Float.valueOf(floatValue11));
            }
        } catch (Exception unused) {
        }
    }

    private void initCustomAttrs(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.lib_remote_view);
        if (typedArrayObtainStyledAttributes != null) {
            this.moduleId = typedArrayObtainStyledAttributes.getString(R.styleable.lib_remote_view_moduleId_id);
            this.ivId = typedArrayObtainStyledAttributes.getString(R.styleable.lib_remote_view_iv_id);
            this.iconRes = typedArrayObtainStyledAttributes.getString(R.styleable.lib_remote_view_icon_font_res);
            this.ivColor = typedArrayObtainStyledAttributes.getColor(R.styleable.lib_remote_view_color, -1);
            this.ttfPath = typedArrayObtainStyledAttributes.getString(R.styleable.lib_remote_view_ttf_path);
            this.isFromLocal = typedArrayObtainStyledAttributes.getBoolean(R.styleable.lib_remote_view_from_local, false);
            this.rotaAngle = typedArrayObtainStyledAttributes.getFloat(R.styleable.lib_remote_view_rota_angle, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
            post(new ToastTextWidthFixer());
        }
    }

    public static void rotaView(View view, Float floatValue11) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "rotation", 0.0f, floatValue11.floatValue());
        objectAnimatorOfFloat.setDuration(0L);
        objectAnimatorOfFloat.start();
    }

    public RemoteImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RemoteImageView(Context context, AttributeSet attributeSet, int index) {
        super(context, attributeSet, index);
        initCustomAttrs(context, attributeSet);
    }
}
