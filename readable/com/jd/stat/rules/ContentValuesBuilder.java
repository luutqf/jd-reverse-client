package com.jd.stat.rules;

import android.content.ContentValues;

/**
 * ContentValues 构建工具（原混淆类 {@code com.jd.stat.rules.b}）。
 *
 * <p>{@link #getAByArg(Object...)} 接受 k1,v1,k2,v2… 交替参数，按值类型写入：
 * null → putNull；Integer/Long → 对应类型；其他 → String.valueOf。
 * 用于行为监控事件入库（e1/p1/t1/x1/y1/t2/k1/extra）。
 */
public class ContentValuesBuilder {

    public static ContentValues getAByArg(Object... pairs) {
        if (pairs.length % 2 != 0) {
            Object[] padded = new Object[pairs.length + 1];
            System.arraycopy(pairs, 0, padded, 0, pairs.length);
            padded[pairs.length] = null;
            pairs = padded;
        }
        ContentValues values = new ContentValues();
        for (int i = 0; i < pairs.length; i += 2) {
            put(values, pairs[i], pairs[i + 1]);
        }
        return values;
    }

    private static void put(ContentValues values, Object key, Object value) {
        String name = key.toString();
        if (value == null) {
            values.putNull(name);
            return;
        }
        if (!(value instanceof CharSequence)) {
            if (value instanceof Integer) {
                values.put(name, (Integer) value);
                return;
            } else if (value instanceof Long) {
                values.put(name, (Long) value);
                return;
            }
        }
        values.put(name, value.toString());
    }
}
