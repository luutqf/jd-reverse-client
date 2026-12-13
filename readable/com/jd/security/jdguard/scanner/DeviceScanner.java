package com.jd.security.jdguard.scanner;

import android.content.Context;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import com.jd.security.jdguard.provider.PeriodicTask;
import qs.e;
import com.jd.security.jdguard.env.EnvironmentResultReporter;

/**
 * 设备信息扫描器框架（原混淆类 {@code ys.a}，继承 {@code ps.i} 周期任务）。
 *
 * <p>扫描器生命周期（由 {@code ys.b} 参数驱动）：
 * <ol>
 *   <li>{@link #getParams(ys.b)} 绑定参数（context / config(qs.i) / deviceInfo(qs.a) / scheduler / 类型）；</li>
 *   <li>{@link #start()} 启动周期调度；</li>
 *   <li>{@link #perform()} 执行一次扫描：`getResult()` 创建容器 → `performByContext(...)` 采集 → `get()` 取字符串 → 缓存；</li>
 *   <li>{@link #read()} 读缓存结果，未初始化时返回子类默认值 {@link #get2()}；</li>
 *   <li>监听器（{@link #B(qs.e)}）收到进度/失败回调。</li>
 * </ol>
 *
 * <p>子类：{@code at.a}（DeviceFingerprintCollector，101 设备指纹）。
 *
 * <p>可读化说明：原字段 field74202…field74206、方法 A/B/C/D/E/F/G/l/m/n/o/q/s/t/v/w/x/y/z 已语义化。

 * <p><b>版本说明</b>：本文件为第 42 号早期语义化版本（原类 ys.a），
 * 最新/完整版见 {@code readable/ys/ScannerTaskBase.java}（#250）。
 */
public abstract class DeviceScanner extends ps.i {

    /** 扫描参数（原 field74202，类型 ys.b）。 */
    protected ys.b params;

    /** 是否已绑定参数（原 field74203）。 */
    private AtomicBoolean initialized;

    /** 是否正在扫描（原 field74204）。 */
    private AtomicBoolean scanning;

    /** 缓存结果（原 field74205）。 */
    private String cachedResult;

    /** 监听器列表（原 field74206）。 */
    private CopyOnWriteArrayList<qs.e> listeners;

    public DeviceScanner() {
        super(0L, os.a.R());
        this.initialized = new AtomicBoolean(false);
        this.scanning = new AtomicBoolean(false);
        this.listeners = new CopyOnWriteArrayList<>();
    }

    /** 通知进度（原方法 A）。 */
    protected void notifyProgress(int code, String message, long costMs) {
        CopyOnWriteArrayList<qs.e> list = this.listeners;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<qs.e> it = list.iterator();
        while (it.hasNext()) {
            it.next().a(code, message, costMs);
        }
    }

    /** 添加监听器（原方法 B）。 */
    public void addListener(qs.e listener) {
        CopyOnWriteArrayList<qs.e> list = this.listeners;
        if (list != null) {
            if (!list.contains(listener)) {
                list.add(listener);
                return;
            }
            for (qs.e existing : list) {
                if ((existing instanceof zs.b0) && (listener instanceof zs.b0)
                        && ((zs.b0) existing).b().equals(((zs.b0) listener).b())) {
                    list.remove(existing);
                    list.add(listener);
                }
            }
        }
    }

    /** 读取扫描结果（原方法 C）：未初始化返回默认值 get2()。 */
    public String read() {
        if (!this.initialized.get()) {
            String fallback = get2();
            notifyProgress(3, fallback, 0L);
            notifyFailed(-2, String.format("scanner not init, return default {%s}", fallback));
            return fallback;
        }
        long start = System.currentTimeMillis();
        String result = this.cachedResult;
        if (result != null) {
            notifyProgress(2, result, System.currentTimeMillis() - start);
            return this.cachedResult;
        }
        String fallback = get2();
        notifyProgress(4, fallback, System.currentTimeMillis() - start);
        return fallback;
    }

    /** 结果容器 → 字符串（原方法 D）。 */
    protected abstract String get(Object obj);

    /** 创建结果容器（原方法 E）。 */
    protected abstract Object getResult();

    /** 执行一次扫描（原方法 F）。 */
    public void perform() {
        long start = System.currentTimeMillis();
        try {
            if (!this.scanning.compareAndSet(false, true)) {
                notifyFailed(-5, String.format("[%s] another scan thread has started", this.params.field74212));
                return;
            }
            try {
                try {
                    Object container = getResult();
                    ys.b bVar = this.params;
                    performByContext(bVar.field74208, bVar.field74207, bVar.field74209, container);
                    this.cachedResult = get(container);
                    getTime2(System.currentTimeMillis());
                    notifyProgress(1, this.cachedResult, System.currentTimeMillis() - start);
                } catch (Throwable error2) {
                    getTime2(System.currentTimeMillis());
                    notifyProgress(1, this.cachedResult, System.currentTimeMillis() - start);
                    this.scanning.set(false);
                    throw error2;
                }
            } catch (Throwable unused) {
                notifyFailed(-1, String.format("[%s] scan exception", this.params.field74212));
                getTime2(System.currentTimeMillis());
                notifyProgress(1, this.cachedResult, System.currentTimeMillis() - start);
                this.scanning.set(false);
            }
            this.scanning.set(false);
        } catch (Throwable error3) {
            notifyFailed(-6, "scanner internal error:" + error3.getMessage());
            notifyProgress(3, get2(), System.currentTimeMillis() - start);
            this.scanning.set(false);
        }
    }

    /** 移除监听器（原方法 G）。 */
    public void removeListener(qs.e listener) {
        CopyOnWriteArrayList<qs.e> list = this.listeners;
        if (list != null) {
            list.remove(listener);
        }
    }

    /** 是否被配置禁用（原方法 l）。 */
    @Override
    protected boolean isConfig() {
        return os.a.floatValue0();
    }

    /** 周期任务体（原方法 m）。 */
    @Override
    protected void getTask() {
        perform();
    }

    /** 上次扫描时间（原方法 n）。 */
    @Override
    protected long getTime(long defaultValue) {
        return this.params.field74207.c();
    }

    /** 无时间戳 key（原方法 o）。 */
    @Override
    protected String getTimestampKEY() {
        return null;
    }

    /** 是否跳过本次扫描（原方法 q）：未初始化/开关关闭时跳过。 */
    @Override
    protected boolean is() {
        int code;
        String message;
        long start = System.currentTimeMillis();
        if (this.initialized.get()) {
            ys.b bVar = this.params;
            qs.i config = bVar.field74207;
            if (config == null || bVar.field74211 == null) {
                code = -3;
                message = "scanner internal error: params null";
            } else {
                if (config.enable()) {
                    return false;
                }
                code = -4;
                message = "scanner switch no enable, return default";
            }
        } else {
            code = -2;
            message = "scanner not init yet, return default";
        }
        notifyFailed(code, message);
        notifyProgress(3, get2(), System.currentTimeMillis() - start);
        return true;
    }

    /** 记录扫描时间（原方法 s）。 */
    @Override
    protected void getTime2(long timestampMs) {
        this.params.field74207.d(timestampMs);
    }

    /** 扫描间隔（原方法 t）：config.b() 分钟 → 毫秒。 */
    @Override
    protected long getInterval(long defaultValue) {
        return this.params.field74207.b() * 60000;
    }

    /** 默认/降级结果（原方法 v）。 */
    protected abstract String get2();

    /** 绑定扫描参数（原方法 w）。 */
    public void getParams(ys.b params) {
        if (params == null || !this.initialized.compareAndSet(false, true)) {
            return;
        }
        this.params = params;
    }

    /** 启动周期调度（原方法 x）。 */
    public void start() {
        super.p(this.params.field74211);
    }

    /** 采集实现（原方法 y）。 */
    protected abstract void performByContext(Context context, qs.i config, qs.a deviceInfo, Object container);

    /** 通知失败（原方法 z）。 */
    protected void notifyFailed(int code, String message) {
        CopyOnWriteArrayList<qs.e> list = this.listeners;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<qs.e> it = list.iterator();
        while (it.hasNext()) {
            it.next().onFailed(code, message);
        }
    }
}
