package com.jd.security.jdguard.provider;

import android.text.TextUtils;
import java.util.UUID;

/**
 * 设备 UUID 提供者（原混淆类 {@code ps.f}，41 行，extends {@link ChainedValueProvider}&lt;String&gt;）。
 *
 * <p>构造时注册 4 个来源（rs.c/rs.d/rs.b/rs.e，优先级顺序）：
 * <ol>
 *   <li>依次取第一个非 null UUID；</li>
 *   <li>都为空 → 随机 `UUID.randomUUID().toString()` 并通知。</li>
 * </ol>
 *
 * <p>单例：{@link #getInstance()}。被 JDG 用于设备唯一标识（entry 108/UUID）。
 */
public class DeviceUuidProvider extends ChainedValueProvider<String> {

    /** 单例持有。 */
    private static final class Holder {
        static final DeviceUuidProvider INSTANCE = new DeviceUuidProvider();
    }

    public DeviceUuidProvider() {
        error(new rs.c());
        error(new rs.d());
        error(new rs.b());
        error(new rs.e());
        String uuid = getUUID();
        this.value = uuid;
        if (TextUtils.isEmpty(uuid)) {
            this.value = getUUID2();
            floatValue();
        }
    }

    /** 单例（原方法 h）。 */
    public static DeviceUuidProvider getInstance() {
        return Holder.INSTANCE;
    }

    /** 取 UUID（原方法 g）。 */
    public String getUUID() {
        return super.c();
    }

    /** 生成随机 UUID（原方法 i）。 */
    protected String getUUID2() {
        return UUID.randomUUID().toString();
    }
}
