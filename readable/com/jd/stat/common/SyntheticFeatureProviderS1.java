package com.jd.stat.common;

/**
 * 合成特征提供者（原混淆类 {@code com.jd.stat.common.SyntheticFeatureProviderS1}，9 行）。
 *
 * <ConnectivityUtils>实现 {@code com.jd.stat.security.jma.feature.FeatureProvider} 的 lambda 类：
 * <pre>
 * getA() → c.b()
 * </pre>
 * 即采集 `com.jd.stat.common.CheatAppDetector.getSHA1()` 的值（c 为 JD Stat 某特征类）。
 * 被 FeatureRegistry（feature.j）的 "lach" 键使用。
 */
public final class SyntheticFeatureProviderS1
        implements com.jd.stat.security.jma.feature.FeatureProvider {

    @Override
    public Object getA() {
        return com.jd.stat.common.CheatAppDetector.getSHA1();
    }
}
