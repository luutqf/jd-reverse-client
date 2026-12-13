package com.jd.stat.common.feature.alter;

import android.content.Context;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import java.util.Iterator;

/**
 * 输入法采集（原混淆类 {@code com.jd.stat.common.feature.alter.InputMethodUtil}，27 行）。
 *
 * <p>{@link #CdnStats(Context)}：取前 5 个输入法 ID，`#` 分隔：
 * <pre>
 * id1#id2#id3#id4#id5#
 * </pre>
 * context 为空 → "CdnStats"；异常 → "c"。
 *
 * <p>被环境扫描维度 14（qk）与 alter 特征（input_method_list）使用。
 */
public class InputMethodUtil {

    /** 输入法 ID 列表（原方法 CdnStats）。 */
    public static String CdnStats(Context context) {
        if (context == null) {
            return "CdnStats";
        }
        try {
            StringBuilder sb = new StringBuilder();
            Iterator<InputMethodInfo> it = ((InputMethodManager)
                    context.getSystemService("input_method")).getInputMethodList().iterator();
            for (int i = 0; i < 5 && it.hasNext(); i++) {
                sb.append(it.next().getId());
                sb.append("#");
            }
            return sb.toString();
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.InputMethodUtil", error.getMessage());
            return "c";
        }
    }
}
