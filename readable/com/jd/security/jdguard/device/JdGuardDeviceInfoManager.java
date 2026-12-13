package com.jd.security.jdguard.device;

import android.content.Context;
import com.jd.security.jdmp.JdmpViewManager;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import qs.g;
import com.jd.security.jdguard.env.EnvironmentScanTask;

/**
 * JDG 设备信息管理器（原混淆类 {@code ts.b}）。
 *
 * <p>职责（逆向结论，NATIVE.md §10.34）：
 * <ul>
 *   <li>初始化 JDG 设备环境：`VM.Init(context, "jdg-evn-scnr", null)`（JD 设备指纹引擎）；</li>
 *   <li>分别采集 **STATIC（sta）** 与 **ENV（dyn）** 两类信息，
 *       通过 {@code ys.b} 构建器 + {@code at.a.P()} / {@code zs.a0.W()} 执行；</li>
 *   <li>对外提供 {@link #uuid()} 与 {@link #fingerprint()}，供 101 入参使用：</li>
 * </ul>
 *
 * <pre>
 * 101 入参：
 *   [1] deviceFingerprint() = ts.b.e().k()
 *   [5] uuid()              = ts.b.e().h()
 * </pre>
 *
 * <p>可读化说明：原字段 field69573…field69582 已按语义重命名（见注释）。
 */
public class JdGuardDeviceInfoManager {

    /** 任务执行器（原字段 field69580）。 */
    private qs.a jobExecutor;

    /** App Context（原字段 field69573）。 */
    private Context context = null;

    /** 采集进度回调（原字段 field69574）。 */
    private qs.c statsReporter = null;

    /** 调度器（原字段 field69575）。 */
    private ScheduledExecutorService scheduler = null;

    /** 配置提供者（原字段 field69576）。 */
    private qs.d settings = null;

    /** 场景 ID（原字段 field69577）。 */
    private String sceneId = null;

    /** 是否初始化完成（原字段 field69578）。 */
    private AtomicBoolean initialized = new AtomicBoolean(false);

    /** STATIC 采集回调（原字段 field69581）。 */
    private qs.e staticListener = new StaticListener();

    /** ENV 采集回调（原字段 field69582）。 */
    private qs.e envListener = new EnvListener();

    /** 设备 UUID 提供者（原字段 field69579）。 */
    private qs.g uuidProvider = new ks.c();

    /** 采集类型：静态（sta）/ 动态环境（dyn）（原枚举 d）。 */
    public enum InfoType {
        STATIC("sta"),
        ENV("dyn");

        public final String key;

        InfoType(String key) {
            this.key = key;
        }
    }

    /** 单例持有者（原内部类 e）。 */
    private static final class Holder {
        static final JdGuardDeviceInfoManager INSTANCE = new JdGuardDeviceInfoManager();
    }

    public static JdGuardDeviceInfoManager getE() {
        return Holder.INSTANCE;
    }

    /** 采集指定类型信息（原方法 g(d)）。 */
    private void collect(InfoType type) {
        ys.a collector;
        qs.e listener;
        ys.b.C1473b builder = new ys.b.C1473b();
        builder.i(this.context)
                .n(this.scheduler)
                .m(this.jobExecutor)
                .o(type)
                .j(this.sceneId)
                .k(this.uuidProvider)
                .h();
        if (type == InfoType.STATIC) {
            builder.l(us.d.w().x(InfoType.STATIC));
            collector = at.a.P();
            listener = this.staticListener;
        } else {
            builder.l(us.d.w().x(InfoType.ENV));
            collector = a0.W();
            listener = this.envListener;
        }
        collector.B(listener);
        collector.w(builder.h());
        collector.x();
        collector.F();
    }

    public JdGuardDeviceInfoManager withContext(Context context) {
        this.context = context;
        return this;
    }

    public JdGuardDeviceInfoManager withSceneId(String sceneId) {
        this.sceneId = sceneId;
        return this;
    }

    public JdGuardDeviceInfoManager withSettings(qs.d settings) {
        this.settings = settings;
        return this;
    }

    /** 初始化：VM.Init + 依次采集 STATIC/ENV（原方法 f()）。 */
    public void init() {
        if (this.context == null || this.statsReporter == null
                || this.scheduler == null || this.settings == null) {
            return;
        }
        this.jobExecutor = us.b.N();
        us.d.w().v(this.settings).y();
        us.d.w().B();
        try {
            VM.Init(this.context.getApplicationContext(), "jdg-evn-scnr", null);
        } catch (Exception unused) {
            // ignore
        }
        for (InfoType type : InfoType.values()) {
            collect(type);
        }
        this.initialized.set(true);
    }

    /** 设备 UUID（原方法 h()，来自 uuidProvider.a()）。 */
    public String uuid() {
        qs.g provider = this.uuidProvider;
        return provider != null ? provider.a() : null;
    }

    public JdGuardDeviceInfoManager withReporter(qs.c reporter) {
        this.statsReporter = reporter;
        return this;
    }

    public JdGuardDeviceInfoManager withScheduler(ScheduledExecutorService scheduler) {
        this.scheduler = scheduler;
        return this;
    }

    /** 设备指纹（原方法 k()）：未初始化用 sta 值，初始化后用 dyn 值。 */
    public String fingerprint() {
        return !this.initialized.get() ? at.a.P().v() : at.a.P().C();
    }

    /** STATIC 采集回调（原内部类 ts.b$a）。 */
    class StaticListener implements qs.e {
        @Override
        public void getAByInt2(int code, String msg, long costMs) {
            if (JdGuardDeviceInfoManager.this.statsReporter != null) {
                if (code > 2) {
                    JdGuardDeviceInfoManager.this.statsReporter.a(InfoType.STATIC, costMs);
                }
                if (code == 1) {
                    JdGuardDeviceInfoManager.this.statsReporter.b(InfoType.STATIC, costMs, true);
                }
            }
        }

        @Override
        public void onFailed(int code, String msg) {
        }
    }

    /** ENV 采集回调（原内部类 ts.b$b）。 */
    class EnvListener implements qs.e {
        @Override
        public void getAByInt2(int code, String msg, long costMs) {
            if (JdGuardDeviceInfoManager.this.statsReporter != null) {
                if (code > 2) {
                    JdGuardDeviceInfoManager.this.statsReporter.a(InfoType.ENV, costMs);
                }
                if (code == 1) {
                    JdGuardDeviceInfoManager.this.statsReporter.b(InfoType.ENV, costMs, true);
                }
            }
        }

        @Override
        public void onFailed(int code, String msg) {
        }
    }
}
