package com.jd.security.jdguard.module;

import com.jingdong.sdk.baseinfo.BaseInfo;
import org.json.JSONObject;

/**
 * UPGRADE 动态升级模块（原混淆类 {@code ks.d}，120 行，extends ks.a）。
 *
 * <p>"event_config_upgrade_" 前缀配置（脚本/模块升级）：
 * <ul>
 *   <li>处理器：ls.g（脚本升级）/ ls.f（模块升级）；</li>
 *   <li>{@link #getInstance()}：单例；</li>
 *   <li>{@link #request()}：构造升级请求（sdk_v/app_v/app_build/app_n/eid/launchid/ever/pver/vmver/osver/brand/mode）；</li>
 *   <li>{@link #onSuccess(json)}：解析 busy → 分发 ls.g/ls.f；</li>
 *   <li>{@link #is()} 恒 false（升级模块不参与周期判断）；</li>
 *   <li>{@link #apply()} 恒 false。</li>
 * </ul>
 *
 * <p>键：`event_config_upgrade_update_l_ts`（时间）/`event_config_upgrade_`（版本）/
 * `event_config_event_config_interval_mills`（间隔，默认 60s）。
 *
 * <p>busy 语义：>=0 → 忙时长（ms）并置 retry；-2 → 忽略。
 *
 * <p>可读化说明：原字段 field61731/field61732、方法 s/onSuccess/request 已语义化。
 */
public class UpgradeModule extends ConfigModuleBase {

    /** 单例持有（原内部类 a）。 */
    private static final class Holder {
        static final UpgradeModule INSTANCE = new UpgradeModule();
    }

    public UpgradeModule() {
        floatValue(new ls.g());
        floatValue(new ls.f());
    }

    /** 单例（原方法 s）。 */
    public static UpgradeModule getInstance() {
        return Holder.INSTANCE;
    }

    @Override
    public boolean apply() {
        return false;
    }

    /** 间隔（原方法 c）：默认 60s。 */
    @Override
    public long getInterval() {
        return j(60000L);
    }

    /** 是否可执行（原方法 e，恒 false）。 */
    @Override
    public boolean is() {
        return false;
    }

    @Override
    public String getK() {
        return "event_config_upgrade_update_l_ts";
    }

    @Override
    public String getL() {
        return "event_config_upgrade_";
    }

    @Override
    public void onFailed(String message) {
        super.onFailed(message);
    }

    /** 成功（原方法 onSuccess）：busy 解析 + ls.g/ls.f 升级。 */
    @Override
    public void onSuccess(JSONObject json) {
        try {
            this.retry = false;
            this.busyDuration = 0L;
            if (json.has("busy")) {
                long busy = json.optLong("busy");
                if (busy >= 0) {
                    this.busyDuration = busy * 1000;
                    this.retry = true;
                    return;
                } else if (busy == -2) {
                    return;
                }
            }
            ls.g script = (ls.g) i(ls.g.class);
            script.f(json, false);
            script.g();
            ls.f module = (ls.f) i(ls.f.class);
            module.b(json, true);
            module.c();
            ConfigModule.getInstance().writeCVER();
        } catch (Throwable unused) {
        }
    }

    @Override
    public String getR() {
        return "event_config_event_config_interval_mills";
    }

    /** 构造升级请求（原方法 request）。 */
    @Override
    public js.c request() {
        JSONObject body = new JSONObject();
        try {
            body.putOpt("sdk_v", "3.6.6");
            body.putOpt("app_v", BaseInfo.getAppVersionName());
            body.putOpt("app_build", Integer.valueOf(BaseInfo.getAppVersionCode()));
            body.putOpt("app_n", BaseInfo.getAppPackageName());
            body.putOpt("eid", os.EvaEngineContext.getEID());
            body.putOpt("launchid", ((ls.d) ConfigModule.getInstance().i(ls.d.class)).a());
            body.putOpt("ever", Integer.valueOf(((ls.f) i(ls.f.class)).a()));
            body.putOpt("pver", Integer.valueOf(((ls.g) i(ls.g.class)).e()));
            body.putOpt("vmver", ns.FpsVmChecker.getInstance().getVMVERSION());
            body.putOpt("osver", BaseInfo.getAndroidVersion());
            body.putOpt("brand", BaseInfo.getDeviceBrand());
            body.putOpt("mode", BaseInfo.getDeviceModel());
        } catch (Throwable unused) {
        }
        js.c request = new js.c();
        request.body = body;
        request.type = js.ConfigRequest.RequestType.UPGRADE;
        return request;
    }

    @Override
    public void getBByJSONObject(JSONObject json) {
    }

    @Override
    public void getDByJSONObject(JSONObject json) {
    }
}
