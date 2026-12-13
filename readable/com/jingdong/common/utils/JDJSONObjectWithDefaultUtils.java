package com.jingdong.common.utils;

import com.jd.framework.json.JDJSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/JDJSONObjectWithDefaultUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（5 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getJSONBooleanWithDefault</code></td><td>3</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getJSONIntWithDefault</code></td><td>3</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getJSONLongWithDefault</code></td><td>3</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getJSONStringWithDefault</code></td><td>3</td></tr>
 * <tr><td>5</td><td>public</td><td><code>isNull</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDJSONObjectWithDefaultUtils {
    public static boolean getJSONBooleanWithDefault(JDJSONObject jDJSONObject, String text, boolean flag) {
        Boolean bool = jDJSONObject.getBoolean(text);
        return bool == null ? flag : bool.booleanValue();
    }

    public static int getJSONIntWithDefault(JDJSONObject jDJSONObject, String text, int index) {
        Integer integer = jDJSONObject.getInteger(text);
        return integer == null ? index : integer.intValue();
    }

    public static long getJSONLongWithDefault(JDJSONObject jDJSONObject, String text, long value) {
        Long l11 = jDJSONObject.getLong(text);
        return l11 == null ? value : l11.longValue();
    }

    public static String getJSONStringWithDefault(JDJSONObject jDJSONObject, String text, String text2) {
        String string = jDJSONObject.getString(text);
        return string == null ? text2 : string;
    }

    public static boolean isNull(JDJSONObject jDJSONObject, String text) {
        return jDJSONObject.getString(text) == null;
    }
}
