package com.jd.stat.common.utils;

/**
 * 惰性特征提供者（原混淆类 {@code com.jd.stat.common.utils.LazyFeatureProvider}，17 行，extends {@link LazyLoader}）。
 *
 * <p>把 `com.jd.stat.security.jma.feature.FeatureProvider`（FeatureProvider）包装为懒加载：
 * 只有在首次 CryptoUtils() 时才调用 provider.a() 采集，后续直接返回缓存。
 *
 * <p>用于 feature.e（FieldRegistry）中按需采集的依赖字段。
 */
public class LazyFeatureProvider<T> extends LazyLoader<T> {

    /** 特征提供者（原 field24587）。 */
    private final com.jd.stat.security.jma.feature.FeatureProvider provider;

    public LazyFeatureProvider(com.jd.stat.security.jma.feature.FeatureProvider provider) {
        this.provider = provider;
    }

    @Override
    public T AesCipher() throws Exception {
        return (T) this.provider.a();
    }
}
