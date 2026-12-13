package com.jingdong.common.utils;

import android.text.TextUtils;
import java.util.ArrayList;

/**
 * 逆向注释：`com/jingdong/common/utils/LangUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`EMPTY_STRING`、`SINGLE_SPACE`。
 *
 * <h3>成员方法（3 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getString</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>join</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>tryParseInteger</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class LangUtils {
    public static final String EMPTY_STRING = "";
    public static final String SINGLE_SPACE = " ";

    public static String getString(String text2, String text22) {
        return TextUtils.isEmpty(text2) ? text22 : text2;
    }

    public static String join(String text2, ArrayList<String> arrayList) {
        if (arrayList == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        int size = arrayList.size();
        int index = size - 1;
        for (int index12 = 0; index12 < size; index12++) {
            sb2.append(arrayList.get(index12));
            if (index12 != index) {
                sb2.append(text2);
            }
        }
        return sb2.toString();
    }

    public static int tryParseInteger(String text2, int index) {
        try {
            return Integer.parseInt(text2);
        } catch (Exception unused) {
            return index;
        }
    }
}
