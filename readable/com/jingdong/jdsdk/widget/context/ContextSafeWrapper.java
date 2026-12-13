package com.jingdong.jdsdk.widget.context;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;

/**
 * 逆向注释：`com/jingdong/jdsdk/widget/context/ContextSafeWrapper.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（10 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getSystemService</code></td><td>1</td></tr>
 * <tr><td>2</td><td>private</td><td><code>isAddedException</code></td><td>1</td></tr>
 * <tr><td>3</td><td>private</td><td><code>tryDealAddedException</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>addView</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getDefaultDisplay</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>removeView</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>removeViewImmediate</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>updateViewLayout</code></td><td>2</td></tr>
 * <tr><td>9</td><td>private</td><td><code>addView</code></td><td>3</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getApplicationContext</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ContextSafeWrapper extends ContextWrapper {
    private static final String TAG = "JDToast";

    private static final class ApplicationContextSafeWrapper extends ContextWrapper {
        public ApplicationContextSafeWrapper(Context context) {
            super(context);
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public Object getSystemService(String text) {
            return "window".equals(text) ? new WindowManagerSafeWrapper((WindowManager) super.getSystemService(text)) : super.getSystemService(text);
        }
    }

    private static final class WindowManagerSafeWrapper implements WindowManager {
        private WindowManager base;

        public WindowManagerSafeWrapper(WindowManager windowManager) {
            this.base = windowManager;
        }

        private boolean isAddedException(Exception exc) {
            if (exc == null) {
                return false;
            }
            return (exc instanceof IllegalStateException) && exc.toString().contains("has already been added to the window manager");
        }

        private void tryDealAddedException(View view, ViewGroup.LayoutParams layoutParams) {
            removeViewImmediate(view);
            addView(view, layoutParams, false);
        }

        @Override // android.view.ViewManager
        public void addView(View view, ViewGroup.LayoutParams layoutParams) {
            addView(view, layoutParams, true);
        }

        @Override // android.view.WindowManager
        public Display getDefaultDisplay() {
            return this.base.getDefaultDisplay();
        }

        @Override // android.view.ViewManager
        public void removeView(View view) {
            try {
                this.base.removeView(view);
            } catch (Exception unused) {
            }
        }

        @Override // android.view.WindowManager
        public void removeViewImmediate(View view) {
            try {
                this.base.removeViewImmediate(view);
            } catch (Exception unused) {
            }
        }

        @Override // android.view.ViewManager
        public void updateViewLayout(View view, ViewGroup.LayoutParams layoutParams) {
            this.base.updateViewLayout(view, layoutParams);
        }

        private void addView(View view, ViewGroup.LayoutParams layoutParams, boolean flag) {
            try {
                this.base.addView(view, layoutParams);
            } catch (Exception error11) {
                if (flag && isAddedException(error11)) {
                    tryDealAddedException(view, layoutParams);
                }
            }
        }
    }

    public ContextSafeWrapper(Context context) {
        super(context);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Context getApplicationContext() {
        return new ApplicationContextSafeWrapper(super.getApplicationContext());
    }
}
