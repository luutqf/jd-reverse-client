package com.jd.security.jdguard.provider;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;

/**
 * 链式取值提供者（原混淆类 {@code ps.e}，70 行，泛型抽象类）。
 *
 * <p>按顺序尝试一组 {@code rs.a<T>} 提供者取值（第一个非 null 即采用）：
 * <ul>
 *   <li>{@link #register(rs.a)}：注册提供者（去重）；</li>
 *   <li>{@link #get()}：依次调用 provider.get()，首个非 null → 缓存 + {@link #notify()} 通知；</li>
 *   <li>{@link #notify()}：回调通知（异步）；</li>
 *   <li>{@link #b()}：线程池异步把缓存值 set 给所有 provider。</li>
 * </ul>
 *
 * <p>子类：{@link DeviceUuidProvider}（UUID 链）。用于 JDG 多来源取值（如 UUID 优先级链）。
 *
 * <p>可读化说明：原字段 field66351/field66352、方法 b~f 已语义化。
 */
public abstract class ChainedValueProvider<T> {

    /** 缓存值（原 field66351）。 */
    protected T value;

    /** 提供者链（原 field66352）。 */
    private final CopyOnWriteArrayList<rs.a<T>> providers = new CopyOnWriteArrayList<>();

    /** 异步通知（原方法 b）。 */
    private void notifyAsync() {
        try {
            ScheduledExecutorService executor = os.EvaEngineContext.getThread();
            if (executor != null) {
                executor.submit(new Runnable() {
                    @Override
                    public void run() {
                        notifyProviders();
                    }
                });
            }
        } catch (Throwable unused) {
        }
    }

    /** 通知所有 provider（原方法 d）。 */
    private void notifyProviders() {
        if (this.value == null || this.providers.isEmpty()) {
            return;
        }
        Iterator<rs.a<T>> it = this.providers.iterator();
        while (it.hasNext()) {
            it.next().set(this.value);
        }
    }

    /** 取值（原方法 c）。 */
    protected T get() {
        try {
            Iterator<rs.a<T>> it = this.providers.iterator();
            while (it.hasNext()) {
                T candidate = it.next().get();
                if (candidate != null) {
                    this.value = candidate;
                    notify();
                    return candidate;
                }
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /** 注册提供者（原方法 e）。 */
    protected void register(rs.a<T> provider) {
        if (provider == null || this.providers.contains(provider)) {
            return;
        }
        this.providers.add(provider);
    }

    /** 触发通知（原方法 f）。 */
    protected void notify() {
        notifyAsync();
    }
}
