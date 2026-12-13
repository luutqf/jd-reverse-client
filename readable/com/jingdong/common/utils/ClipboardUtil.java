package com.jingdong.common.utils;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.widget.ToastUtils;

/**
 * 逆向注释：`com/jingdong/common/utils/ClipboardUtil.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>clipContent</code></td><td>3</td></tr>
 * <tr><td>2</td><td>public</td><td><code>clipContentWithToast</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ClipboardUtil {
    public static void clipContent(Context context, String text, String text2) {
        if (context == null) {
            context = JdSdk.getInstance().getApplication();
        }
        ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(ClipData.newPlainText(text, text2));
        }
    }

    public static void clipContentWithToast(Context context, String text, String text2, String text3) {
        clipContent(context, text, text2);
        ToastUtils.shortToast(text3);
    }
}
