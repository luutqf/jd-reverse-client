package com.jd.security.jdguard.module;

/**
 * UUID 提供者适配器（原混淆类 {@code ks.c}，16 行，implements {@link qs.g}）。
 *
 * <p>从 {@link ConfigModule}（ks.b）的 **ls.d** 处理器取 launchid / version：
 * <ul>
 *   <li>{@link #getLAUNCHID()}：launchid 字符串；</li>
 *   <li>{@link #getVersion()}：版本号。</li>
 * </ul>
 *
 * <p>被 ts.b（JdGuardDeviceInfoManager）用作 qs.g（101 入参 [5]）。
 */
public class UuidProviderAdapter implements qs.g {

    /** launchid（原方法 a）。 */
    @Override
    public String getLAUNCHID() {
        return ((ls.d) ConfigModule.getInstance().i(ls.d.class)).a();
    }

    /** 版本（原方法 b）。 */
    @Override
    public int getVersion() {
        return ((ls.d) ConfigModule.getInstance().i(ls.d.class)).b();
    }
}
