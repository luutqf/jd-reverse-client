package com.jd.security.jdguard.scheduler;

import android.text.TextUtils;
import com.tencent.mmkv.MMKV;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;
import com.jd.security.jdguard.provider.PeriodicTask;

/**
 * JDG 动态配置/升级任务调度器（原混淆类 {@code is.a}，继承 {@link ps.PeriodicTask}）。
 *
 * <p>管理两类模块（{@code ms.a} 实现）：
 * <ul>
 *   <li>`ks.d`：升级模块（UPGRADE）→ 经 {@code vs.a.g} 请求升级；</li>
 *   <li>`ks.b`：配置模块（CONFIG）→ 经 {@code vs.a.b} 请求配置。</li>
 * </ul>
 *
 * <p>调度规则：
 * <ul>
 *   <li>每 {@code configInterval} 小时触发一次（默认 86400000ms）；</li>
 *   <li>{@link #perform3()} 距上次 ≥60s 才允许立即触发；</li>
 *   <li>配置请求延迟由配置项 `configDelay`（秒）控制；</li>
 *   <li>{@code configEnable==0} 或 JDG 被禁用时停止；`os.a.Y().isXTime()` 为 true 时跳过本轮。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 field58069/field58070、内部回调类 a/b/c、方法 A~E、u~z 已语义化。

 * <p><b>版本说明</b>：本文件为第 69 号早期语义化版本（原类 is.a），
 * 最新/完整版见 {@code readable/is/DynamicConfigTask.java}（#259）。
 */
public class DynamicConfigScheduler extends ps.i {

    /** 待调度模块（原 field58069）。 */
    private List<ms.a> modules;

    /** 上次触发时间（原 field58070）。 */
    private volatile long lastTriggerMs;

    /** 升级请求回调（原内部类 is.a$a）。 */
    class UpgradeCallback implements vs.JdgReportNetty.ReportCallback {
        final ms.a module;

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
                    DynamicConfigScheduler.this.modules.remove(this.module);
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
                    DynamicConfigScheduler.this.modules.remove(this.module);
                }
                DynamicConfigScheduler.this.B(this.module, message);
            } catch (Throwable unused) {
            }
            ((ks.d) this.module).field61733.set(false);
        }

        @Override
        public void onSuccess(JSONObject json) {
            try {
                this.module.onSuccess(json);
                if (!this.module.retry()) {
                    DynamicConfigScheduler.this.modules.remove(this.module);
                }
            } catch (Throwable unused) {
            }
            ((ks.d) this.module).field61733.set(false);
        }
    }

    /** 配置请求回调（原内部类 is.a$b）。 */
    class ConfigCallback implements vs.JdgReportNetty.ReportCallback {
        final ms.a module;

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
                DynamicConfigScheduler.this.B(this.module, message);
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
                } else if (!DynamicConfigScheduler.this.modules.contains(ks.d.s())) {
                    DynamicConfigScheduler.this.modules.add(ks.d.s());
                }
            } catch (Throwable unused) {
            }
            ((ks.b) this.module).field61733.set(false);
        }
    }

    /** 单例持有者（原内部类 is.a$d）。 */
    private static final class Holder {
        static final DynamicConfigScheduler INSTANCE = new DynamicConfigScheduler();
    }

    private DynamicConfigScheduler() {
        super(86400000L, 3, os.JdGuardManager.getConfig2());
        this.modules = new CopyOnWriteArrayList<>();
        this.lastTriggerMs = 0L;
        add(ks.b.t());
        if (getL()) {
            return;
        }
        perform();
    }

    /** 单例（原方法 A）。 */
    public static DynamicConfigScheduler getInstance() {
        return Holder.INSTANCE;
    }

    /** 调度单模块（原方法 C）。 */
    private void performByA(ms.a module, boolean force) {
        if (module == null || module.request() == null) {
            performByA2(module, "[dyn] Request failed: config module null or it's request is null");
            return;
        }
        if (((ks.a) module).field61733.compareAndSet(false, true)) {
            try {
                if (module.request().field60946 == js.c.a.UPGRADE) {
                    ks.d upgrade = (ks.d) module;
                    if (upgrade.retry()) {
                        getRequest(upgrade, upgrade.m() / 1000);
                    } else {
                        getRequest(upgrade, 0L);
                    }
                } else if (module.request().field60946 == js.c.a.CONFIG) {
                    long last = module.a();
                    if (force || System.currentTimeMillis() - last >= module.c()) {
                        getConfig(module);
                    } else {
                        ((ks.a) module).field61733.set(false);
                    }
                }
            } catch (Throwable error2) {
                performByA2(module, error2.getMessage());
                module.onFailed(error2.getMessage());
            }
        }
    }

    /** 首次调度所有可用模块（原方法 D）。 */
    private void perform() {
        List<ms.a> list = this.modules;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (ms.a module : list) {
            if (module != null && module.e()) {
                performByA(module, true);
            }
        }
    }

    /** 触发升级请求（原方法 E）。 */
    private void getRequest(ms.a module, long delaySec) {
        vs.JdgReportNetty.reportUpgrade(module.request().field60947, delaySec, new UpgradeCallback(module));
    }

    /** 周期调度所有模块（原方法 u）。 */
    private void perform2() {
        List<ms.a> list = this.modules;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (ms.a module : list) {
            if (module != null) {
                performByA(module, false);
            }
        }
    }

    /** 注册模块（原方法 x）。 */
    private boolean register(ms.a module) {
        List<ms.a> list = this.modules;
        if (list == null || list.contains(module)) {
            return false;
        }
        return this.modules.add(module);
    }

    /** 触发配置请求（原方法 y）：延迟 = configDelay（秒）。 */
    private void getConfig(ms.a module) {
        String delay = os.JdGuardManager.readConfigKEYEIDGetEID("configDelay");
        vs.JdgReportNetty.reportData(module.request().field60947,
                bt.CodecUtils.isDigits(delay) ? Integer.parseInt(delay) : 0,
                new ConfigCallback(module));
    }

    @Override
    protected boolean getL() {
        if (os.JdGuardManager.floatValue0()) {
            return true;
        }
        String value = os.JdGuardManager.readConfigKEYEIDGetEID("configEnable");
        return !TextUtils.isEmpty(value) && bt.CodecUtils.isDigits(value) && Integer.parseInt(value) == 0;
    }

    @Override
    protected void getM() {
        perform2();
    }

    @Override
    protected String getO() {
        return "eva_conf_lid_update_l_ts";
    }

    @Override
    protected boolean getQ() {
        if (os.JdGuardManager.getISXTIME() != null) {
            return os.JdGuardManager.getISXTIME().isXTime();
        }
        return false;
    }

    @Override
    protected long getTByLong(long defaultValue) {
        String value = os.JdGuardManager.readConfigKEYEIDGetEID("configInterval");
        return (!TextUtils.isEmpty(value) && bt.CodecUtils.isDigits(value))
                ? ((long) (Integer.parseInt(value) * MMKV.ExpireInHour)) * 1000 : defaultValue;
    }

    /** 外部触发（原方法 z）：距上次 ≥60s 时立即请求配置。 */
    public void perform3() {
        long now = System.currentTimeMillis();
        long delta = now - this.lastTriggerMs;
        if (delta < 0 || delta >= 60000) {
            this.lastTriggerMs = now;
            performByA(ks.b.t(), true);
        }
    }

    /** 空实现（原方法 B）。 */
    private void performByA2(ms.a module, String message) {
    }
}
