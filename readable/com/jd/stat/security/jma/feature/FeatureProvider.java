package com.jd.stat.security.jma.feature;

/**
 * JD Stat 特征字段提供者（原混淆接口 {@code com.jd.stat.security.jma.feature.FeatureProvider}）。
 *
 * <p>每个实现类负责采集一个特征字段（如 isroot、fghw、abi、fingerprint…），
 * {@link #FeatureGroupAdapterDelegate()} 返回字段值；异常由调用方捕获并归为 "FeatureCollector"。
 */
public interface FeatureProvider {
    Object FeatureGroupAdapterDelegate() throws Exception;
}
