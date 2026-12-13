package com.jd.security.jdguard.module;

import com.jingdong.sdk.baseinfo.BaseInfo;
import org.json.JSONObject;

/**
 * CONFIG 动态配置模块（原混淆类 {@code ks.b}，204 行，extends ks.a）。
 *
 * <p>"event_config_event_config_" 前缀配置：
 * <ul>
 *   <li>处理器：ls.d（launchid）/ ls.a（event 配置）/ e（cver 校验）/ ls.c（脚本配置）；</li>
 *   <li>{@link #getInstance()}：单例；</li>
 *   <li>{@link #request()}：构造请求体（sdk_v/app_v/app_build/app_n/eid/lid/cver/ever/pver/vmver/osver/brand/mode）；</li>
 *   <li>{@link #onSuccess(json)}：分发给 4 个处理器，设置 apply 标记与 cver；</li>
 *   <li>{@link #apply()}：getAndSet(false) 返回是否需应用；</li>
 *   <li>{@link #writeCVER()}：cver 变化时写版本。</li>
 * </ul>
 *
 * <p>配置键：`event_config_event_config_update_l_ts`（时间）、
 * `event_config_event_config_`（版本）、`event_config_event_config_interval_mills`（间隔）。
 *
 * <p>可读化说明：原字段 field61734/field61735、方法 t~u/s 已语义化。
 */
public class ConfigModule extends ConfigModuleBase {

    /** 是否需应用配置（原 field61734）。 */
    private final java.util.concurrent.atomic.AtomicBoolean applyFlag =
            new java.util.concurrent.atomic.AtomicBoolean(false);

    /** cver（原 field61735）。 */
    private volatile int cver = 0;

    /** 单例持有（原内部类 a）。 */
    private static final class Holder {
        static final ConfigModule INSTANCE = new ConfigModule();
    }

    public ConfigModule() {
        floatValue(new ls.d());
        floatValue(new ls.a());
        floatValue(new ls.e());
        floatValue(new ls.c());
    }

    /** 单例（原方法 t）。 */
    public static ConfigModule getInstance() {
        return Holder.INSTANCE;
    }

    /** 解析更新间隔（原方法 u）。 */
    private void parseUpdate(JSONObject json) {
        if (json.has("updateInterval")) {
            q(json.optInt("updateInterval"));
        }
    }

    @Override
    public boolean apply() {
        return this.applyFlag.getAndSet(false);
    }

    /** 普通响应（原方法 b）。 */
    @Override
    public void getResponse(JSONObject json) {
        if (!os.EvaEngineContext.switchState()) {
            try {
                parseUpdate(json);
                p();
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        try {
            JSONObject payload = new JSONObject();
            payload.putOpt("launchid", "00000000-0000-0000-0000-000000000000");
            ls.d launch = (ls.d) i(ls.d.class);
            launch.c(payload, false);
            launch.d();
            p();
        } catch (Throwable unused2) {
        }
    }

    /** 间隔（原方法 c）：event_config_event_config_interval_mills，默认 1 天。 */
    @Override
    public long getInterval() {
        return j(86400000L);
    }

    /** 特殊响应（202）（原方法 d）。 */
    @Override
    public void getResponse2(JSONObject json) {
        if (!os.EvaEngineContext.switchState()) {
            try {
                ls.d launch = (ls.d) i(ls.d.class);
                launch.c(json, false);
                launch.d();
                parseUpdate(json);
                p();
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        try {
            JSONObject payload = new JSONObject();
            payload.putOpt("launchid", "00000000-0000-0000-0000-000000000000");
            ls.d launch = (ls.d) i(ls.d.class);
            launch.c(payload, false);
            launch.d();
            p();
        } catch (Throwable unused2) {
        }
    }

    @Override
    public String getK() {
        return "event_config_event_config_update_l_ts";
    }

    @Override
    public String getL() {
        return "event_config_event_config_";
    }

    /** 失败（原方法 onFailed）：记录时间。 */
    @Override
    public void onFailed(String message) {
        super.onFailed(message);
        p();
    }

    /**
     * 成功（原方法 onSuccess）：
     * ① launch.c(json)/getResponse2()；
     * ② 无 ever/pver → 间隔 1 分钟；
     * ③ 否则 parseUpdate(json) + ls.a/e 分发 + applyFlag = (a||e 有变化) + ls.c + cver。
     */
    @Override
    public void onSuccess(JSONObject json) {
        try {
            ls.d launch = (ls.d) i(ls.d.class);
            launch.c(json, false);
            launch.d();
            boolean changed = true;
            if (!json.has("ever") && !json.has("pver")) {
                q(1);
                p();
                return;
            }
            if (os.EvaEngineContext.switchState()) {
                p();
                return;
            }
            parseUpdate(json);
            ls.a eventConfig = (ls.a) i(ls.a.class);
            eventConfig.a(json, false);
            ls.e verifier = (ls.e) i(ls.e.class);
            verifier.a(json, false);
            if (!eventConfig.field62318 && !verifier.field62325) {
                changed = false;
            }
            eventConfig.b();
            verifier.b();
            this.applyFlag.set(changed);
            ls.c scriptConfig = (ls.c) i(ls.c.class);
            scriptConfig.a(json, false);
            scriptConfig.b();
            if (json.has("cver")) {
                this.cver = json.optInt("cver");
            }
            p();
        } catch (Throwable unused) {
        }
    }

    @Override
    public String getR() {
        return "event_config_event_config_interval_mills";
    }

    /** 构造请求（原方法 request）。 */
    @Override
    public js.c request() {
        String launchId = "";
        JSONObject body = new JSONObject();
        try {
            body.putOpt("sdk_v", "3.6.6");
            body.putOpt("app_v", BaseInfo.getAppVersionName());
            body.putOpt("app_build", Integer.valueOf(BaseInfo.getAppVersionCode()));
            body.putOpt("app_n", BaseInfo.getAppPackageName());
            body.putOpt("eid", os.EvaEngineContext.getEID());
            ls.d launch = (ls.d) i(ls.d.class);
            if (launch.field62324.get()) {
                body.putOpt("lid_n", "1");
                launchId = launch.field62323;
            } else {
                body.putOpt("lid_n", "0");
                launchId = launch.field62322;
            }
            body.putOpt("lid", launchId);
            if (!os.EvaEngineContext.switchState()) {
                body.putOpt("cver", Integer.valueOf(g()));
                body.putOpt("ever", Integer.valueOf(
                        ns.DynamicEventStore.getInstance().getCurrentVersion2("event_config_event_", 0)));
                body.putOpt("pver", Integer.valueOf(
                        ns.DynamicEventStore.getInstance().getCurrentVersion2("event_config_script_", 0)));
                body.putOpt("vmver", ns.FpsVmChecker.getInstance().getVMVERSION());
                body.putOpt("osver", BaseInfo.getAndroidVersion());
                body.putOpt("brand", BaseInfo.getDeviceBrand());
                body.putOpt("mode", BaseInfo.getDeviceModel());
            }
        } catch (Throwable unused) {
        }
        js.c request = new js.c();
        request.body = body;
        request.type = js.ConfigRequest.RequestType.CONFIG;
        return request;
    }

    /** 写 cver（原方法 s）。 */
    public void writeCVER() {
        int value = this.cver;
        if (value == 0) {
            return;
        }
        this.cver = 0;
        try {
            n(value);
        } catch (Throwable unused) {
        }
    }
}
