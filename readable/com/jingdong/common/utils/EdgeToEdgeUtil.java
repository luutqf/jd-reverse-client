package com.jingdong.common.utils;

import android.R;
import android.app.Activity;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.jingdong.common.unification.statusbar.UnStatusBarTintUtil;

/**
 * 逆向注释：`com/jingdong/common/utils/EdgeToEdgeUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（7 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>applyBottomMarginInset</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>onApplyWindowInsets</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>applyRootBottomPadding</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>onApplyWindowInsets</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>isForcedEdgeToEdge</code></td><td>1</td></tr>
 * <tr><td>6</td><td>private</td><td><code>setBottomMargin</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>systemBarBottom</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class EdgeToEdgeUtil {
    private EdgeToEdgeUtil() {
    }

    public static void applyBottomMarginInset(View view) {
        if (view != null && (view.getContext() instanceof Activity) && isForcedEdgeToEdge((Activity) view.getContext())) {
            final Activity activity = (Activity) view.getContext();
            setBottomMargin(view, systemBarBottom(activity.getWindow().getDecorView()));
            ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() { // from class: com.jingdong.common.utils.k
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                    return EdgeToEdgeUtil.lambda$applyBottomMarginInset$0(activity, view2, windowInsetsCompat);
                }
            });
            ViewCompat.requestApplyInsets(view);
        }
    }

    public static void applyRootBottomPadding(Activity activity) {
        View viewFindViewById;
        if (activity == null || !isForcedEdgeToEdge(activity) || (viewFindViewById = activity.findViewById(R.id.content)) == null) {
            return;
        }
        TypedValue typedValue = new TypedValue();
        if (activity.getTheme().resolveAttribute(R.attr.windowBackground, typedValue, true)) {
            int index = typedValue.resourceId;
            if (index != 0) {
                viewFindViewById.setBackgroundResource(index);
            } else {
                int index12 = typedValue.type;
                if (index12 >= 28 && index12 <= 31) {
                    viewFindViewById.setBackgroundColor(typedValue.data);
                }
            }
        }
        final int paddingBottom = viewFindViewById.getPaddingBottom();
        ViewCompat.setOnApplyWindowInsetsListener(viewFindViewById, new OnApplyWindowInsetsListener() { // from class: com.jingdong.common.utils.EdgeToEdgeUtil.1
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                int index13 = paddingBottom + windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars()).bottom;
                if (view.getPaddingBottom() != index13) {
                    view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), index13);
                }
                return windowInsetsCompat;
            }
        });
        ViewCompat.requestApplyInsets(viewFindViewById);
    }

    public static boolean isForcedEdgeToEdge(Activity activity) {
        return activity != null && Build.VERSION.SDK_INT >= 36 && activity.getApplicationInfo() != null && activity.getApplicationInfo().targetSdkVersion >= 36;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ WindowInsetsCompat lambda$applyBottomMarginInset$0(Activity activity, View view, WindowInsetsCompat windowInsetsCompat) {
        setBottomMargin(view, systemBarBottom(activity.getWindow().getDecorView()));
        return windowInsetsCompat;
    }

    private static void setBottomMargin(View view, int index) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams.bottomMargin != index) {
                marginLayoutParams.bottomMargin = index;
                view.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public static int systemBarBottom(View view) {
        if (view == null) {
            return 0;
        }
        WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(view);
        if (rootWindowInsets != null) {
            return rootWindowInsets.getInsets(WindowInsetsCompat.Type.systemBars()).bottom;
        }
        try {
            if (view.getContext() instanceof Activity) {
                return UnStatusBarTintUtil.getNavigationBarHeight((Activity) view.getContext());
            }
        } catch (Exception unused) {
        }
        return 0;
    }
}
