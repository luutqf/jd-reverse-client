package com.jd.security.jdguard.scanner;

import android.content.Context;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * 扫描任务基类（原混淆类 {@code ys.a}，211 行，extends {@link ps.PeriodicTask}）。
 *
 * <p>JDG 各扫描任务（如 {@code zs.EnvironmentScanTask}）的公共生命周期：
 * <ul>
 *   <li>{@link #performByScannerContext(ScannerContext)}：绑定上下文（一次性）；</li>
 *   <li>{@link #start()}：启动周期任务（super.p(executor)）；</li>
 *   <li>{@link #perform()}：执行一次扫描（CAS 防并发 → getResult() 创建容器 → performByContext() 采集 → getValueByObject() 序列化 → 保存时间 → 回调）；</li>
 *   <li>{@link #get()}：读取上次扫描结果（未初始化 → getResult2() 默认值）；</li>
 *   <li>{@link #registerListener(qs.e)} / {@link #removeListener(qs.e)}：注册/移除结果监听；</li>
 *   <li>{@link #performByInt(int,String,long)} / {@link #performByInt2(int,String)}：回调成功/失败。</li>
 * </ul>
 *
 * <p>周期：{@link #getInterval(long)} = `params.c().b() * 60000`（分钟级）；停止：{@link #isStop()} = `os.a.f0()`（总关闭）。
 *
 * <p>错误码：-1 扫描异常、-2 未初始化、-3 参数空、-4 开关未启用、-5 并发扫描、-6 内部错误。
 *
 * <p>可读化说明：原字段 field74202…field74206、方法 A~z 已语义化。
 */
public abstract class ScannerTaskBase extends ps.PeriodicTask {

    /** 扫描上下文（原 field74202）。 */
    protected ScannerContext context;

    /** 是否已初始化（原 field74203）。 */
    private final AtomicBoolean initialized = new AtomicBoolean(false);

    /** 是否正在扫描（原 field74204）。 */
    private final AtomicBoolean scanning = new AtomicBoolean(false);

    /** 上次扫描结果（原 field74205）。 */
    private String lastResult;

    /** 结果监听（原 field74206）。 */
    private final CopyOnWriteArrayList<qs.e> listeners = new CopyOnWriteArrayList<>();

    public ScannerTaskBase() {
        super(0L, os.EvaEngineContext.getCount2());
    }

    /** 成功回调（原方法 A）。 */
    protected void performByInt(int code, String message, long duration) {
        if (this.listeners.isEmpty()) {
            return;
        }
        for (qs.e listener : this.listeners) {
            listener.a(code, message, duration);
        }
    }

    /** 注册监听（原方法 B）：同类型（b0.b()）替换。 */
    public void registerListener(qs.e listener) {
        if (this.listeners.contains(listener)) {
            for (qs.e existing : this.listeners) {
                if (existing instanceof zs.b0 && listener instanceof zs.b0
                        && ((zs.b0) existing).b().equals(((zs.b0) listener).b())) {
                    this.listeners.remove(existing);
                    this.listeners.add(listener);
                }
            }
            return;
        }
        this.listeners.add(listener);
    }

    /** 取上次结果（原方法 C）。 */
    public String get() {
        if (!this.initialized.get()) {
            String fallback = getResult2();
            performByInt(3, fallback, 0L);
            performByInt2(-2, String.format("scanner not init, return default {%s}", fallback));
            return fallback;
        }
        long start = System.currentTimeMillis();
        if (this.lastResult != null) {
            performByInt(2, this.lastResult, System.currentTimeMillis() - start);
            return this.lastResult;
        }
        String fallback = getResult2();
        performByInt(4, fallback, System.currentTimeMillis() - start);
        return fallback;
    }

    /** 序列化（子类实现）（原方法 D）。 */
    protected abstract String getValueByObject(Object obj);

    /** 创建结果容器（子类实现）（原方法 E）。 */
    protected abstract Object getResult();

    /**
     * 执行一次扫描（原方法 F）：
     * <pre>
     * CAS 防并发（失败 → -5）
     * → getResult() 容器
     * → performByContext(ctx, params, api, container)（子类采集）
     * → getValueByObject(container) 序列化到 lastResult
     * → save(now) 保存时间
     * → performByInt(1, result, 耗时)
     * 异常 → performByInt2(-1, "[类型] scan exception") + performByInt(1, lastResult, 耗时)
     * </pre>
     */
    public void perform() {
        long start = System.currentTimeMillis();
        try {
            if (!this.scanning.compareAndSet(false, true)) {
                performByInt2(-5, String.format("[%s] another scan thread has started",
                        this.context.scanType));
                return;
            }
            try {
                Object container = getResult();
                performByContext(this.context.context, this.context.params,
                        this.context.deviceInfo, container);
                this.lastResult = getValueByObject(container);
                save(System.currentTimeMillis());
                performByInt(1, this.lastResult, System.currentTimeMillis() - start);
                this.scanning.set(false);
            } catch (Throwable error2) {
                save(System.currentTimeMillis());
                performByInt(1, this.lastResult, System.currentTimeMillis() - start);
                this.scanning.set(false);
                throw error2;
            }
        } catch (Throwable unused) {
            performByInt2(-1, String.format("[%s] scan exception", this.context.scanType));
            save(System.currentTimeMillis());
            performByInt(1, this.lastResult, System.currentTimeMillis() - start);
            this.scanning.set(false);
        }
    }

    /** 移除监听（原方法 G）。 */
    public void removeListener(qs.e listener) {
        this.listeners.remove(listener);
    }

    /** 是否停止（原方法 l）：os.a.f0() 总关闭。 */
    @Override
    protected boolean isStop() {
        return os.EvaEngineContext.floatValue0();
    }

    /** 周期执行（原方法 m）。 */
    @Override
    protected void perform2() {
        perform();
    }

    /** 上次时间（原方法 n）。 */
    @Override
    protected long getTime(long defaultValue) {
        return this.context.params.c();
    }

    @Override
    protected String getO() {
        return null;
    }

    /** 是否跳过（原方法 q）。 */
    @Override
    protected boolean is() {
        long start = System.currentTimeMillis();
        int code;
        String message;
        if (this.initialized.get()) {
            ScannerContext ctx = this.context;
            if (ctx.params == null || ctx.executor == null) {
                code = -3;
                message = "scanner internal error: params null";
            } else if (ctx.params.enable()) {
                return false;
            } else {
                code = -4;
                message = "scanner switch no enable, return default";
            }
        } else {
            code = -2;
            message = "scanner not init yet, return default";
        }
        performByInt2(code, message);
        performByInt(3, getResult2(), System.currentTimeMillis() - start);
        return true;
    }

    /** 保存时间（原方法 s）。 */
    @Override
    protected void save(long timestamp) {
        this.context.params.d(timestamp);
    }

    /** 实际间隔（原方法 t）：分钟 → ms。 */
    @Override
    protected long getInterval(long defaultValue) {
        return this.context.params.b() * 60000;
    }

    /** 默认结果（子类实现）（原方法 v）。 */
    protected abstract String getResult2();

    /** 绑定上下文（原方法 w）。 */
    public void performByScannerContext(ScannerContext scannerContext) {
        if (scannerContext == null || !this.initialized.compareAndSet(false, true)) {
            return;
        }
        this.context = scannerContext;
    }

    /** 启动（原方法 x）。 */
    public void start() {
        super.p(this.context.executor);
    }

    /** 采集（子类实现）（原方法 y）。 */
    protected abstract void performByContext(Context context, qs.i params, qs.a deviceInfo, Object container);

    /** 失败回调（原方法 z）。 */
    protected void performByInt2(int code, String message) {
        if (this.listeners.isEmpty()) {
            return;
        }
        for (qs.e listener : this.listeners) {
            listener.onFailed(code, message);
        }
    }
}
