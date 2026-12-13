package com.jd.security.jdguard.uuid;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.jd.security.jdguard.core.Bridge;

/**
 * 原生 UUID 提供者 A（原混淆类 {@code rs.b}，37 行，implements rs.a&lt;String&gt;）。
 *
 * <p>通过 JDG native `Bridge.entry(108, ...)` 读写 UUID：
 * <ul>
 *   <li>{@link #get()}：cmd 3 取值，非空且格式合法（bt.a.m）才返回；</li>
 *   <li>{@link #set(String)}：cmd 2 写入，返回 0 表示成功。</li>
 * </ul>
 *
 * <p>被 DeviceUuidProvider（ps.f）作为 UUID 来源之一。
 */
public class NativeUuidProviderA implements ValueProvider<String> {

    /** 命令调用（cmd, args...）（原私有方法 a）。 */
    private <T> T getValueByArg(Object... args) {
        Object[] result = Bridge.entry(108, args);
        return result == null ? null : (T) result[0];
    }

    /** 取值（原私有方法 c）：cmd 3。 */
    private String get() {
        String value = (String) getValueByArg(3);
        if (TextUtils.isEmpty(value) || !bt.a.m(value)) {
            return null;
        }
        return value;
    }

    /** 写值（原私有方法 d）：cmd 2。 */
    private boolean write(@NonNull String value) {
        Object result = getValueByArg(2, value);
        return result != null && ((Integer) result).intValue() == 0;
    }

    @Override
    public String get() {
        return get();
    }

    @Override
    public boolean set(String value) {
        return write(value);
    }
}
