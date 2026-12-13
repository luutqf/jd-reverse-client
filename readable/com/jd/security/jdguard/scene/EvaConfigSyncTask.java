package com.jd.security.jdguard.scene;

import android.text.TextUtils;
import java.util.Map;
import org.json.JSONObject;
import com.jd.security.jdguard.provider.PeriodicTask;

/**
 * EVA 配置同步任务（原混淆类 {@code us.d}，继承 {@link ps.PeriodicTask}）。
 *
 * <p>职责：周期性从 {@code qs.d.getEvaConfigs()} 拉取 EVA 配置，
 * 解析 "plc" JSON 后分发给每种信息类型（STATIC/ENV）对应的扫描器配置对象
 * （{@link ScannerConfig} 子类），并记录更新时间。
 *
 * <p>存储 key：
 * <ul>
 *   <li>`eva_plc_update_interval`：同步间隔（分钟，默认 1）；</li>
 *   <li>`eva_plc_update_l_ts`：上次同步时间戳。</li>
 * </ul>
 *
 * <p>可读化说明：原方法 A/B/C/v/w/x/y/z 已语义化。

 * <p><b>版本说明</b>：本文件为第 44 号早期语义化版本（原类 us.d），
 * 最新/完整版见 {@code readable/us/SceneConfigManager.java}（#257）。
 */
public class EvaConfigSyncTask extends ps.i {

    /** 单例（原字段 field70966）。 */
    private static EvaConfigSyncTask instance;

    /** 最近一次 EVA 配置（原字段 field70967）。 */
    private static Map<String, String> lastConfigs;

    /** EVA 配置提供者（原字段 field70968）。 */
    private qs.d configProvider;

    public EvaConfigSyncTask() {
        super(0L, os.a.Q());
    }

    /** 保存同步间隔（原方法 A）。 */
    private void saveInterval(long minutes) {
        this.field66357.e("eva_plc_update_interval", minutes);
    }

    /** 读取同步间隔（原方法 C，默认 1 分钟）。 */
    private long intervalMinutes() {
        return this.field66357.b("eva_plc_update_interval", 1L);
    }

    /** 获取单例（原方法 w）。 */
    public static EvaConfigSyncTask getInstance() {
        if (instance == null) {
            synchronized (EvaConfigSyncTask.class) {
                try {
                    if (instance == null) {
                        instance = new EvaConfigSyncTask();
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }
        return instance;
    }

    /** 解析并分发配置（原方法 z）。 */
    private void applyConfigs(Map<String, String> configs) {
        try {
            String plc = configs.get("plc");
            if (TextUtils.isEmpty(plc)) {
                return;
            }
            saveInterval(new JSONObject(plc).optInt("uv", 1));
            s(System.currentTimeMillis());
            for (ts.b.d type : ts.b.d.values()) {
                getByGetConfig(type).a(configs);
            }
        } catch (Throwable unused) {
        }
    }

    /** 拉取并应用 EVA 配置（原方法 B）。 */
    public void getEVAConfig() {
        try {
            lastConfigs = this.configProvider.getEvaConfigs();
        } catch (Throwable error2) {
            error2.printStackTrace();
            lastConfigs = null;
        }
        Map<String, String> configs = lastConfigs;
        if (configs == null || configs.isEmpty()) {
            return;
        }
        applyConfigs(lastConfigs);
    }

    @Override
    protected boolean getL() {
        return false;
    }

    @Override
    protected void getM() {
        getEVAConfig();
    }

    @Override
    protected String getO() {
        return "eva_plc_update_l_ts";
    }

    @Override
    protected boolean getQ() {
        return this.configProvider == null;
    }

    @Override
    protected long getTByLong(long defaultValue) {
        return intervalMinutes() * 60000;
    }

    /** 设置 EVA 配置提供者（原方法 v）。 */
    public EvaConfigSyncTask getEVAConfig2(qs.d provider) {
        this.configProvider = provider;
        return this;
    }

    /** 按信息类型获取扫描器配置（原方法 x）：ENV→c，STATIC→e，其余→a。 */
    public qs.i getByGetConfig(ts.b.d type) {
        if (type == ts.b.d.ENV) {
            return new us.c(this.field66357, type.key);
        }
        if (type == ts.b.d.STATIC) {
            return new DeviceInfoSwitch(this.field66357, type.key);
        }
        return new ScannerConfig(this.field66357, type.key);
    }

    /** 启动周期调度（原方法 y）。 */
    public void start() {
        if (this.configProvider != null) {
            p(os.a.W());
        }
    }
}
