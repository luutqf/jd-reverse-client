package com.jingdong.common.deeplinkhelper.imhelper;

import android.text.TextUtils;
import java.util.regex.Pattern;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/RichTextUtils.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`SMILE_REG`。
 *
 * <h3>成员方法（1 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>isRichText</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class RichTextUtils {
    private static final Pattern PATTERN_HTML = Pattern.compile("<(\\S+)\\b[^>]*(?:(/>)|(>(?=(?:(?!\\1\\b).)*</\\1>)))");
    private static final Pattern PATTERN_HTML_SIMPLE = Pattern.compile("<(\\S+)\\b[^>]*(?:(/>)|(>(.*?</\\1>)))");
    private static final Pattern PATTERN_SMILE = Pattern.compile("#E-[a-z]\\d\\d");
    public static final String SMILE_REG = "#E-[a-z]\\d\\d";

    private RichTextUtils() {
    }

    public static boolean isRichText(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return false;
        }
        if (PATTERN_HTML.matcher(text2).find() || PATTERN_HTML_SIMPLE.matcher(text2).find()) {
            return true;
        }
        return PATTERN_SMILE.matcher(text2).find();
    }
}
