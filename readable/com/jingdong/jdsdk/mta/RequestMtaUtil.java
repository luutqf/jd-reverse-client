package com.jingdong.jdsdk.mta;

import android.content.Context;
import androidx.annotation.NonNull;

/**
 * 逆向注释：`com/jingdong/jdsdk/mta/RequestMtaUtil.java`
 *
 * <p>模块：JD SDK。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`STATE_CANCEL`、`STATE_ERROR`、`STATE_SUCCESS`。
 *
 * <h3>成员方法（2 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>finishRequest</code></td><td>6</td></tr>
 * <tr><td>2</td><td>public</td><td><code>startRequest</code></td><td>4</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class RequestMtaUtil {
    public static final int STATE_CANCEL = 1;
    public static final int STATE_ERROR = -1;
    public static final int STATE_SUCCESS = 0;

    public static void finishRequest(@NonNull Context context, @NonNull String text, @NonNull String text2, @NonNull int index, Exception exc, String text3) {
    }

    public static void startRequest(@NonNull Context context, @NonNull String text, @NonNull String text2, String text3) {
    }
}
