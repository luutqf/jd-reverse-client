package com.jingdong.common.utils;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
import com.facebook.drawee.view.SimpleDraweeView;
import com.jingdong.app.util.image.JDDisplayImageOptions;
import com.jingdong.app.util.image.display.JDRoundedBitmapDisplayer;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.sdk.utils.DPIUtil;

/**
 * 逆向注释：`com/jingdong/common/utils/ProductDetailAddCartAnimUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（14 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>createAnimLayout</code></td><td>1</td></tr>
 * <tr><td>2</td><td>private</td><td><code>getInitAnimationSet</code></td><td>1</td></tr>
 * <tr><td>3</td><td>private</td><td><code>getPointF</code></td><td>1</td></tr>
 * <tr><td>4</td><td>private</td><td><code>getRunAnimatorSet</code></td><td>3</td></tr>
 * <tr><td>5</td><td>public</td><td><code>onAnimationUpdate</code></td><td>1</td></tr>
 * <tr><td>6</td><td>private</td><td><code>setAnimViewLayoutParams</code></td><td>3</td></tr>
 * <tr><td>7</td><td>public</td><td><code>shoppingCartAnim</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>onAnimationEnd</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>startAnim</code></td><td>4</td></tr>
 * <tr><td>10</td><td>public</td><td><code>onAnimationCancel</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>onAnimationRepeat</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>onAnimationStart</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>startShopCartAnim</code></td><td>5</td></tr>
 * <tr><td>14</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ProductDetailAddCartAnimUtils {

    public interface OnAnimFinishListener {
        void onFinish();
    }

    private static ViewGroup createAnimLayout(Activity activity) {
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        linearLayout.setId(Integer.MAX_VALUE);
        linearLayout.setBackgroundResource(R.color.transparent);
        viewGroup.addView(linearLayout);
        return linearLayout;
    }

    private static AnimatorSet getInitAnimationSet(View view) {
        if (view == null) {
            return null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(250L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.2f);
        objectAnimatorOfFloat2.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.2f);
        objectAnimatorOfFloat3.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "scaleX", 0.2f, 0.25f);
        objectAnimatorOfFloat4.setDuration(50L);
        objectAnimatorOfFloat4.setStartDelay(200L);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view, "scaleY", 0.2f, 0.25f);
        objectAnimatorOfFloat5.setDuration(50L);
        objectAnimatorOfFloat5.setStartDelay(200L);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view, "scaleX", 0.25f, 0.05f);
        objectAnimatorOfFloat6.setDuration(400L);
        objectAnimatorOfFloat6.setStartDelay(250L);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view, "scaleY", 0.25f, 0.05f);
        objectAnimatorOfFloat7.setDuration(400L);
        objectAnimatorOfFloat7.setStartDelay(250L);
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.1f);
        objectAnimatorOfFloat8.setDuration(250L);
        objectAnimatorOfFloat8.setStartDelay(400L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4).with(objectAnimatorOfFloat5).with(objectAnimatorOfFloat6).with(objectAnimatorOfFloat7).with(objectAnimatorOfFloat8);
        animatorSet.setTarget(view);
        return animatorSet;
    }

    private static PointF getPointF(int[] iArr) {
        PointF pointF = new PointF();
        pointF.x = iArr[0];
        pointF.y = iArr[1];
        return pointF;
    }

    private static AnimatorSet getRunAnimatorSet(final View view, View view2, int index) {
        if (view == null || view2 == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        int[] iArr = new int[2];
        view2.getLocationInWindow(iArr);
        int index12 = (index / 20) * 19;
        float floatValue11 = index;
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new BezierEvaluator(getPointF(new int[]{(int) (view.getX() - floatValue11), (int) (view.getY() + floatValue11)})), new PointF(view.getX(), view.getY()), new PointF((view2.getMeasuredWidth() / 2) + (iArr[0] - index12), iArr[1] - index12));
        valueAnimatorOfObject.setInterpolator(new AccelerateInterpolator());
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.jingdong.common.utils.ProductDetailAddCartAnimUtils.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                PointF pointF = (PointF) valueAnimator.getAnimatedValue();
                view.setX(pointF.x);
                view.setY(pointF.y);
            }
        });
        animatorSet.play(valueAnimatorOfObject);
        animatorSet.setDuration(400L);
        animatorSet.setTarget(view);
        return animatorSet;
    }

    private static View setAnimViewLayoutParams(View view, int[] iArr, int index) {
        if (view.getLayoutParams() instanceof LinearLayout.LayoutParams) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
            layoutParams.width = index;
            layoutParams.height = index;
            layoutParams.leftMargin = iArr[0];
            layoutParams.topMargin = iArr[1];
            view.setLayoutParams(layoutParams);
        }
        return view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void shoppingCartAnim(View view, final OnAnimFinishListener onAnimFinishListener) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "rotation", 0.0f, 30.0f, -30.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        view.setPivotX(view.getMeasuredWidth() / 2);
        view.setPivotY(view.getMeasuredHeight() / 2);
        objectAnimatorOfFloat.start();
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.jingdong.common.utils.ProductDetailAddCartAnimUtils.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                OnAnimFinishListener onAnimFinishListener2 = onAnimFinishListener;
                if (onAnimFinishListener2 != null) {
                    onAnimFinishListener2.onFinish();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void startAnim(final View view, int[] iArr, final View view2, final OnAnimFinishListener onAnimFinishListener) {
        AnimatorSet animatorSet = new AnimatorSet();
        int width = DPIUtil.getWidth(JdSdk.getInstance().getApplicationContext());
        if (view != null && (view.getContext() instanceof Activity)) {
            Activity activity = (Activity) view.getContext();
            width = Math.min(DPIUtil.getAppWidth(activity), DPIUtil.getAppHeight(activity));
        }
        int index = (width - (iArr[0] * 2)) / 2;
        AnimatorSet initAnimationSet = getInitAnimationSet(view);
        AnimatorSet runAnimatorSet = getRunAnimatorSet(view, view2, index);
        if (initAnimationSet == null || runAnimatorSet == null) {
            return;
        }
        animatorSet.play(initAnimationSet);
        animatorSet.play(runAnimatorSet).after(250L);
        animatorSet.setTarget(view);
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.jingdong.common.utils.ProductDetailAddCartAnimUtils.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                view.setVisibility(8);
                ProductDetailAddCartAnimUtils.shoppingCartAnim(view2, onAnimFinishListener);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                view.setVisibility(0);
            }
        });
        animatorSet.start();
    }

    public static void startShopCartAnim(Activity activity, final int[] iArr, final View view, String text, final OnAnimFinishListener onAnimFinishListener) {
        if (activity == null || iArr == null || view == null) {
            return;
        }
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(activity);
        JDDisplayImageOptions jDDisplayImageOptions = new JDDisplayImageOptions();
        jDDisplayImageOptions.displayer(new JDRoundedBitmapDisplayer(1080));
        JDImageUtils.displayImage(text, simpleDraweeView, jDDisplayImageOptions);
        createAnimLayout(activity).addView(simpleDraweeView);
        simpleDraweeView.setVisibility(4);
        final View animViewLayoutParams = setAnimViewLayoutParams(simpleDraweeView, iArr, Math.min(DPIUtil.getAppWidth(activity), DPIUtil.getAppHeight(activity)) - (iArr[0] * 2));
        animViewLayoutParams.post(new Runnable() { // from class: com.jingdong.common.utils.ProductDetailAddCartAnimUtils.1
            @Override // java.lang.Runnable
            public void run() {
                View view2;
                int[] iArr2;
                View view3 = animViewLayoutParams;
                if (view3 == null || (view2 = view) == null || (iArr2 = iArr) == null) {
                    return;
                }
                ProductDetailAddCartAnimUtils.startAnim(view3, iArr2, view2, onAnimFinishListener);
            }
        });
    }
}
