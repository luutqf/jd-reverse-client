package com.jd.security.jdguard.uuid;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.jd.security.jdguard.core.Bridge;

/**
 * 原生 UUID 提供者 B（原混淆类 {@code rs.d}，40 行，implements rs.a&lt;String&gt;）。
 *
 * <p>与 {@link NativeUuidProviderA} 同类但命令码不同：
 * <ul>
 *   <li>{@link #get()}：cmd 1 取值（格式校验 bt.a.m）；</li>
 *   <li>{@link #set(String)}：cmd 0 写入（返回 0 成功）。</li>
 * </ul>
 *
 * <p>被 DeviceUuidProvider（ps.f）作为 UUID 来源之一。
 */
public class NativeUuidProviderB implements ValueProvider<String> {

    /** 命令调用（原私有方法 a）。 */
    private <T> T getValueByArg(Object... args) {
        Object[] result = Bridge.entry(108, args);
        return result == null ? null : (T) result[0];
    }

    /** 取值（原私有方法 c）：cmd 1。 */
    private String get() {
        String value = (String) getValueByArg(1);
        if (TextUtils.isEmpty(value)) {
            return null;
        }
        return value;
    }

    /** 写值（原私有方法 d）：cmd 0。 */
    private boolean write(@NonNull String value) {
        return ((Integer) getValueByArg(0, value)).intValue() == 0;
    }

    @Override
    public String get() {
        String value = get();
        if (TextUtils.isEmpty(value) || !bt.a.m(value)) {
            return null;
        }
        return value;
    }

    @Override
    public boolean set(String value) {
        return write(value);
    }
}
