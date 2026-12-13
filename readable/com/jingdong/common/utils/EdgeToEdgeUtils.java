package com.jingdong.common.utils;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import com.jingdong.app.mall.bundle.mobileConfig.JDMobileConfig;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/common/utils/EdgeToEdgeUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`EDGE_ALL`、`EDGE_BOTTOM`、`EDGE_HORIZONTAL`、`EDGE_LEFT`、`EDGE_NONE`、`EDGE_RIGHT`、`EDGE_TOP`、`EDGE_VERTICAL`。
 *
 * <h3>成员方法（13 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>apply</code></td><td>1</td></tr>
 * <tr><td>2</td><td>private</td><td><code>applyInternal</code></td><td>3</td></tr>
 * <tr><td>3</td><td>public</td><td><code>onApplyWindowInsets</code></td><td>2</td></tr>
 * <tr><td>4</td><td>private</td><td><code>disableContrast</code></td><td>0</td></tr>
 * <tr><td>5</td><td>private</td><td><code>firstChildOrSelf</code></td><td>1</td></tr>
 * <tr><td>6</td><td>private</td><td><code>resolveActivityContentRoot</code></td><td>1</td></tr>
 * <tr><td>7</td><td>private</td><td><code>resolveWindowContentRoot</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>setNavigationBarContrastEnforced</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>apply</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>apply</code></td><td>3</td></tr>
 * <tr><td>11</td><td>public</td><td><code>apply</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>apply</code></td><td>2</td></tr>
 * <tr><td>13</td><td>public</td><td><code>apply</code></td><td>3</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class EdgeToEdgeUtils {

    @Keep
    public static final int EDGE_ALL = 15;

    @Keep
    public static final int EDGE_BOTTOM = 8;

    @Keep
    public static final int EDGE_HORIZONTAL = 5;

    @Keep
    public static final int EDGE_LEFT = 1;

    @Keep
    public static final int EDGE_NONE = 0;

    @Keep
    public static final int EDGE_RIGHT = 4;

    @Keep
    public static final int EDGE_TOP = 2;

    @Keep
    public static final int EDGE_VERTICAL = 10;
    private static final String TAG = "EdgeToEdgeUtils";
    private static Boolean disableContrast;

    private EdgeToEdgeUtils() {
    }

    @Keep
    public static void apply(@NonNull Activity activity) {
        apply(activity, 15, (View) null);
    }

    private static void applyInternal(@NonNull Window window, @Nullable View view, final int index) {
        try {
            WindowCompat.setDecorFitsSystemWindows(window, false);
            if (view != null) {
                ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() { // from class: com.jingdong.common.utils.l
                    @Override // androidx.core.view.OnApplyWindowInsetsListener
                    public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                        return EdgeToEdgeUtils.lambda$applyInternal$0(index, view2, windowInsetsCompat);
                    }
                });
                ViewCompat.requestApplyInsets(view);
            } else if (OKLog.E) {
                OKLog.e(TAG, "applyInternal: no valid target view, insets listener not installed");
            }
        } catch (Throwable error2) {
            if (OKLog.E) {
                OKLog.e(TAG, error2);
            }
        }
    }

    private static boolean disableContrast() {
        if (disableContrast == null) {
            disableContrast = Boolean.valueOf("1".equals(JDMobileConfig.getInstance().getConfig(ABTestUtils.KEY_BASE_ARCH_CONFIG_NAMESPACE, "baseActivity", "disableContrast", "1")));
        }
        return disableContrast.booleanValue();
    }

    @Nullable
    private static View firstChildOrSelf(@Nullable View view) {
        if (view == null) {
            return null;
        }
        if (!(view instanceof ViewGroup)) {
            return view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        return viewGroup.getChildCount() > 0 ? viewGroup.getChildAt(0) : view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ WindowInsetsCompat lambda$applyInternal$0(int index, View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        view.setPadding((index & 1) != 0 ? insets.left : 0, (index & 2) != 0 ? insets.top : 0, (index & 4) != 0 ? insets.right : 0, (index & 8) != 0 ? insets.bottom : 0);
        return WindowInsetsCompat.CONSUMED;
    }

    @Nullable
    private static View resolveActivityContentRoot(@NonNull Activity activity) {
        return firstChildOrSelf(activity.findViewById(R.id.content));
    }

    @Nullable
    private static View resolveWindowContentRoot(@NonNull Window window) {
        View viewFindViewById = window.findViewById(R.id.content);
        if (viewFindViewById == null) {
            viewFindViewById = window.getDecorView();
        }
        return firstChildOrSelf(viewFindViewById);
    }

    public static void setNavigationBarContrastEnforced(Window window) {
        if (window == null || Build.VERSION.SDK_INT < 29 || !disableContrast()) {
            return;
        }
        window.setNavigationBarContrastEnforced(false);
    }

    @Keep
    public static void apply(@NonNull Activity activity, int index) {
        apply(activity, index, (View) null);
    }

    @Keep
    public static void apply(@NonNull Activity activity, int index, @Nullable View view) {
        if (Build.VERSION.SDK_INT < 36) {
            return;
        }
        Window window = activity.getWindow();
        if (window == null) {
            if (OKLog.E) {
                OKLog.e(TAG, "apply(Activity): window == null, skip");
            }
        } else {
            if (view == null) {
                view = resolveActivityContentRoot(activity);
            }
            applyInternal(window, view, index);
        }
    }

    @Keep
    public static void apply(@NonNull Dialog dialog) {
        apply(dialog, 15, (View) null);
    }

    @Keep
    public static void apply(@NonNull Dialog dialog, int index) {
        apply(dialog, index, (View) null);
    }

    @Keep
    public static void apply(@NonNull Dialog dialog, int index, @Nullable View view) {
        if (Build.VERSION.SDK_INT < 36) {
            return;
        }
        Window window = dialog.getWindow();
        if (window == null) {
            if (OKLog.E) {
                OKLog.e(TAG, "apply(Dialog): window == null, call after setContentView()");
            }
        } else {
            if (view == null) {
                view = resolveWindowContentRoot(window);
            }
            applyInternal(window, view, index);
        }
    }
}
