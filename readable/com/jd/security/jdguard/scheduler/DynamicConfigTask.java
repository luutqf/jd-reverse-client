package com.jd.security.jdguard.scheduler;

import android.text.TextUtils;
import com.tencent.mmkv.MMKV;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/**
 * 动态配置任务（原混淆类 {@code is.a}，278 行，extends {@link ps.PeriodicTask}）。
 *
 * <p>JDG 动态配置拉取器：
 * <ul>
 *   <li>{@link #getInstance()}：单例；</li>
 *   <li>{@link #perform()}：周期执行 {@link #get2()} —— 遍历配置模块（{@code ms.a}）逐个拉取；</li>
 *   <li>{@link #perform2()}：手动触发（60s 节流）拉取 ks.b.t()；</li>
 *   <li>模块类型（js.c.a）：**UPGRADE**（升级包）与 **CONFIG**（配置）；</li>
 *   <li>拉取方式：vs.a.g（异步网络）或 vs.a.b（延迟请求）；</li>
 *   <li>结果缓存：MMKV；周期：`configInterval` 小时（默认 86400000ms=1 天）。</li>
 * </ul>
 *
 * <p>配置键（服务端）：`configEnable`（=0 关闭）、`configInterval`（小时）、`configDelay`（延迟秒）。
 *
 * <p>可读化说明：原字段 field58069/field58070、内部类 a/b/c/d、方法 A~E/u~z 已语义化。
 */
public class DynamicConfigTask extends ps.PeriodicTask {

    /** 配置模块列表（原 field58069）。 */
    private final List<ms.a> modules;

    /** 上次手动触发时间（原 field58070）。 */
    private volatile long lastTriggerTime;

    /** 下采样枚举（原内部类 c）。 */
    static final class Mode {
        static final int UPGRADE = 1;
        static final int CONFIG = 2;
    }

    /** 单例（原内部类 d）。 */
    private static final class Holder {
        static final DynamicConfigTask INSTANCE = new DynamicConfigTask();
    }

    private DynamicConfigTask() {
        super(86400000L, 3, os.EvaEngineContext.getConfig2());
        this.modules = new CopyOnWriteArrayList<>();
        this.lastTriggerTime = 0L;
        register(ks.b.t());
        if (isStop()) {
            return;
        }
        // 初始化时注册默认模块（原构造后续逻辑）
    }

    /** 单例（原方法 A）。 */
    public static DynamicConfigTask getInstance() {
        return Holder.INSTANCE;
    }

    /**
     * 处理单个模块（原方法 C）：
     * <pre>
     * UPGRADE 模块：retry() ? get(module, perform()/1000) : get(module, 0)
     * CONFIG 模块：force || now - getAByInt2() >= c() → getRequest(module)（延迟请求）
     * CAS 防并发（ks.a.field61733）
     * </pre>
     */
    private void performByA(ms.a module, boolean force) {
        if (module == null || module.request() == null) {
            performByA2(module, "[dyn] Request failed: config module null or it's request is null");
            return;
        }
        if (!((ks.a) module).field61733.compareAndSet(false, true)) {
            return;
        }
        try {
            switch (module.request().field60946.ordinal()) {
                case 0: // UPGRADE
                    ks.d upgrade = (ks.d) module;
                    if (upgrade.retry()) {
                        get(upgrade, upgrade.m() / 1000);
                    } else {
                        get(upgrade, 0L);
                    }
                    break;
                case 1: // CONFIG
                    long last = module.a();
                    if (force || System.currentTimeMillis() - last >= module.c()) {
                        getRequest(module);
                    } else {
                        ((ks.a) module).field61733.set(false);
                    }
                    break;
                default:
            }
        } catch (Throwable error2) {
            performByA2(module, error2.getMessage());
            module.onFailed(error2.getMessage());
        }
    }

    /** 强制刷新所有模块（原方法 D）。 */
    private void refresh() {
        if (this.modules == null || this.modules.isEmpty()) {
            return;
        }
        for (ms.a module : this.modules) {
            if (module != null && module.e()) {
                performByA(module, true);
            }
        }
    }

    /** 异步拉取（原方法 E）：vs.a.g(url, delaySeconds, callback)。 */
    private void get(ms.a module, long delaySeconds) {
        vs.a.g(module.request().field60947, delaySeconds, new UpgradeCallback(module));
    }

    /** 遍历模块拉取（原方法 u）。 */
    private void get2() {
        if (this.modules == null || this.modules.isEmpty()) {
            return;
        }
        for (ms.a module : this.modules) {
            if (module != null) {
                performByA(module, false);
            }
        }
    }

    /** 注册模块（去重）（原方法 x）。 */
    private boolean register(ms.a module) {
        if (this.modules == null || this.modules.contains(module)) {
            return false;
        }
        return this.modules.add(module);
    }

    /** 延迟请求（原方法 y）：configDelay 秒。 */
    private void getRequest(ms.a module) {
        String delay = os.EvaEngineContext.readConfig("configDelay");
        vs.a.b(module.request().field60947,
                bt.a.l(delay) ? Integer.parseInt(delay) : 0,
                new ConfigCallback(module));
    }

    /** 是否停止（原方法 l）：os.a.f0() 或 configEnable==0。 */
    @Override
    protected boolean isStop() {
        if (os.EvaEngineContext.floatValue0()) {
            return true;
        }
        String enable = os.EvaEngineContext.readConfig("configEnable");
        return !TextUtils.isEmpty(enable) && bt.a.l(enable) && Integer.parseInt(enable) == 0;
    }

    /** 周期执行（原方法 m）。 */
    @Override
    protected void perform() {
        get2();
    }

    /** 时间戳 key（原方法 o）。 */
    @Override
    protected String getTimestampKEY() {
        return "eva_conf_lid_update_l_ts";
    }

    /** xTime 时跳过（原方法 q）。 */
    @Override
    protected boolean getXTIME() {
        return os.EvaEngineContext.getXTIMEConfig() != null && os.EvaEngineContext.getXTIMEConfig().isXTime();
    }

    /** 周期（原方法 t）：configInterval 小时 → ms。 */
    @Override
    protected long getNumberByLong(long defaultValue) {
        String interval = os.EvaEngineContext.readConfig("configInterval");
        return (!TextUtils.isEmpty(interval) && bt.a.l(interval))
                ? ((long) (Integer.parseInt(interval) * MMKV.ExpireInHour)) * 1000
                : defaultValue;
    }

    /** 手动触发（原方法 z）：60s 节流后强制拉 ks.b.t()。 */
    public void perform2() {
        long now = System.currentTimeMillis();
        long delta = now - this.lastTriggerTime;
        if (delta < 0 || delta >= 60000) {
            this.lastTriggerTime = now;
            performByA(ks.b.t(), true);
        }
    }

    /** 失败处理（原方法 B，空实现）。 */
    private void performByA2(ms.a module, String message) {
    }

    /** UPGRADE 回调（原内部类 a）。 */
    class UpgradeCallback implements vs.a.d {
        private final ms.a module;

        UpgradeCallback(ms.a module) {
            this.module = module;
        }

        @Override
        public void getAByInt2(int code, JSONObject json) {
            try {
                if (code == 202) {
                    this.module.d(json);
                } else {
                    this.module.b(json);
                }
                if (!this.module.retry()) {
                    DynamicConfigTask.this.modules.remove(this.module);
                }
            } catch (Throwable unused) {
            }
            ((ks.d) this.module).field61733.set(false);
        }

        @Override
        public void onFailed(String message) {
            try {
                this.module.onFailed(message);
                if (!this.module.retry()) {
                    DynamicConfigTask.this.modules.remove(this.module);
                }
                DynamicConfigTask.this.B(this.module, message);
            } catch (Throwable unused) {
            }
            ((ks.d) this.module).field61733.set(false);
        }

        @Override
        public void onSuccess(JSONObject json) {
            try {
                this.module.onSuccess(json);
                if (!this.module.retry()) {
                    DynamicConfigTask.this.modules.remove(this.module);
                }
            } catch (Throwable unused) {
            }
            ((ks.d) this.module).field61733.set(false);
        }
    }

    /** CONFIG 回调（原内部类 b）。 */
    class ConfigCallback implements vs.a.d {
        private final ms.a module;

        ConfigCallback(ms.a module) {
            this.module = module;
        }

        @Override
        public void getAByInt2(int code, JSONObject json) {
            try {
                if (code == 202) {
                    this.module.d(json);
                } else {
                    this.module.b(json);
                }
            } catch (Throwable unused) {
            }
            ((ks.b) this.module).field61733.set(false);
        }

        @Override
        public void onFailed(String message) {
            try {
                this.module.onFailed(message);
                DynamicConfigTask.this.B(this.module, message);
            } catch (Throwable unused) {
            }
            ((ks.b) this.module).field61733.set(false);
        }

        @Override
        public void onSuccess(JSONObject json) {
            try {
                this.module.onSuccess(json);
                if (!this.module.apply()) {
                    ks.b.t().s();
                } else if (!DynamicConfigTask.this.modules.contains(ks.d.s())) {
                    DynamicConfigTask.this.modules.add(ks.d.s());
                }
            } catch (Throwable unused) {
            }
            ((ks.b) this.module).field61733.set(false);
        }
    }
}
