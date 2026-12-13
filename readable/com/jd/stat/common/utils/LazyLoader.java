package com.jd.stat.common.utils;

/**
 * 惰性加载基类（原混淆抽象类 {@code com.jd.stat.common.utils.LazyLoader}，44 行，泛型）。
 *
 * <p>线程安全的懒加载 + 失败缓存：
 * <ul>
 *   <li>{@link #AesCipher()}：子类实现实际加载；</li>
 *   <li>{@link #CryptoUtils()}：synchronized 获取结果：
 *     <ul>
 *       <li>已失败 → 抛出缓存的异常（或 "has error"）；</li>
 *       <li>未加载 → 调 AesCipher() 加载并缓存；</li>
 *       <li>加载异常 → 标记失败 + 缓存异常 + 抛出。</li>
 *     </ul>
 *   </li>
 * </ul>
 *
 * <p>子类：{@link LazyFeatureProvider}（包装 feature.d provider）。
 * 可读化说明：原字段 field24584/field24585/field24586、方法 AesCipher/CryptoUtils 已语义化。
 */
public abstract class LazyLoader<T> {

    /** 缓存值（原 field24584）。 */
    private T value = null;

    /** 是否已失败（原 field24585）。 */
    protected boolean failed = false;

    /** 失败异常（原 field24586）。 */
    protected Exception error;

    /** 实际加载（子类）（原方法 AesCipher）。 */
    public abstract T AesCipher() throws Exception;

    /** 获取（原方法 CryptoUtils）。 */
    public synchronized T CryptoUtils() throws Exception {
        if (this.failed) {
            if (this.error != null) {
                throw this.error;
            }
            throw new Exception("has error");
        }
        try {
            if (this.value == null) {
                this.value = AesCipher();
            }
            return this.value;
        } catch (Throwable error2) {
            this.failed = true;
            if (!(error2 instanceof Exception)) {
                throw new Exception(error2);
            }
            this.error = (Exception) error2;
            throw this.error;
        }
    }
}
