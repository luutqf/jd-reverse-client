package com.jingdong.common.utils;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.jingdong.common.R;
import com.jingdong.jdsdk.JdSdk;

/**
 * 逆向注释：`com/jingdong/common/utils/ToastUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（6 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>cancelToast</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>createToast2</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>showToast</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>toastBuild</code></td><td>4</td></tr>
 * <tr><td>5</td><td>public</td><td><code>showToast</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>toastBuild</code></td><td>6</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ToastUtil {
    private static boolean isShow;
    private static Toast mToastInstance;

    public static void cancelToast() {
        Toast toast;
        if (!isShow || (toast = mToastInstance) == null) {
            return;
        }
        isShow = false;
        toast.cancel();
    }

    private static synchronized Toast createToast2(Context context) {
        try {
            if (mToastInstance == null) {
                mToastInstance = new Toast(context);
            }
        } catch (Throwable error2) {
            throw error2;
        }
        return mToastInstance;
    }

    public static void showToast(Context context, String text2) {
        if (text2 == null || text2.length() <= 100) {
            toastBuild(context, text2, 16, 0);
        }
    }

    public static void toastBuild(Context context, String text2, int index, int index12) {
        toastBuild(context, text2, index, 0, index12, R.layout.view_err_toast);
    }

    public static void showToast(String text2) {
        if (text2 == null || text2.length() <= 100) {
            toastBuild(JdSdk.getInstance().getApplication(), text2, 16, 0);
        }
    }

    public static void toastBuild(Context context, String text2, int index, int index12, int index13, int index14) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        LayoutInflater layoutInflater = (LayoutInflater) context.getApplicationContext().getSystemService("layout_inflater");
        View viewInflate = layoutInflater.inflate(index14, (ViewGroup) null);
        int index15 = R.id.message;
        if (viewInflate.findViewById(index15) == null) {
            viewInflate = layoutInflater.inflate(R.layout.view_err_toast, (ViewGroup) null);
        }
        ((TextView) viewInflate.findViewById(index15)).setText(text2);
        createToast2(context.getApplicationContext());
        mToastInstance.setDuration(0);
        mToastInstance.setView(viewInflate);
        mToastInstance.setGravity(index, index12, index13);
        mToastInstance.show();
        isShow = true;
    }
}
