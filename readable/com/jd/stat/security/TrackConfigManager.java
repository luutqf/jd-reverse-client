package com.jd.stat.security;

import android.text.TextUtils;
import com.jd.stat.http.JMAHttpManager;
import org.json.JSONObject;

/**
 * 追迹配置管理器（原混淆类 {@code com.jd.stat.security.TrackConfigManager}，84 行）。
 *
 * <p>服务端下发的「追迹配置」（trackConfig）：
 * <ul>
 *   <li>{@link #BridgeCall()}：初始化——读本地缓存 → 应用 → 根据 mPaas/color 状态拉取远端；</li>
 *   <li>{@link #BridgeCall(JSONObject)}：写入新配置（持久化 "trackConfig" + 应用）；</li>
 *   <li>{@link #CollectRule()}：读本地缓存 JSON；</li>
 *   <li>{@link #ErrorReportBridge()}：拉取远端——mPaas 已桥接则跳过，否则 color 有值走 getTrackConfigByColor，
 *       否则 getTrackConfig。</li>
 * </ul>
 *
 * <p>应用：`f.Q().b(json)`（ConfigManager 更新）。单例 {@link #AtMon()}。
 */
public class TrackConfigManager {

    /** 单例持有。 */
    private static class Holder {
        static final TrackConfigManager INSTANCE = new TrackConfigManager();
    }

    private TrackConfigManager() {
    }

    /** 单例（原方法 AtMon()）。 */
    public static TrackConfigManager AtMon() {
        return Holder.INSTANCE;
    }

    /** 读本地缓存配置（原方法 CollectRule()）。 */
    private JSONObject CollectRule() {
        try {
            String cached = com.jd.stat.common.utils.JdStatPrefs.a("trackConfig", "");
            if (!TextUtils.isEmpty(cached)) {
                return new JSONObject(cached);
            }
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.TrackConfig",
                    "last cached track config is Empty!!!");
            return new JSONObject();
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.TrackConfig",
                    "LocalTrackConfig error" + error2.getMessage());
            return new JSONObject();
        }
    }

    /** 拉取远端配置（原方法 ErrorReportBridge()）。 */
    private static void ErrorReportBridge() {
        try {
            if (com.jd.stat.security.BypassLaunchConfig.d()) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.TrackConfig",
                        "checkAppConfig skip, mPaas bridged");
            } else if (com.jd.stat.security.JdStatGlobalContext.j() == null) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.TrackConfig",
                        "checkAppConfig");
                JMAHttpManager.getInstance().getTrackConfig();
            } else {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.TrackConfig",
                        "checkAppConfig from color");
                JMAHttpManager.getInstance().getTrackConfigByColor();
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.TrackConfig",
                    "checkAppConfig error:" + error2.getMessage());
        }
    }

    /** 初始化（原方法 BridgeCall()）。 */
    public void BridgeCall() {
        try {
            JSONObject cached = CollectRule();
            if (com.jd.stat.common.utils.JdStatLogger.field24591) {
                com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.TrackConfig",
                        String.format("sdk local cached track config json: \n%s",
                                com.jd.stat.common.utils.JsonStringUtils.getJSONARRAYSTRING(cached.toString())));
            }
            apply(cached);
            ErrorReportBridge();
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.TrackConfig",
                    "initTrackConfig error = " + error2.getMessage());
        }
    }

    /** 应用到配置管理器（原方法 AtMon(JSONObject)）。 */
    private void apply(JSONObject config) {
        if (config != null) {
            com.jd.stat.security.JdStatConfigFacade.getInstance().b(config);
        }
    }

    /** 写入配置（原方法 BridgeCall(JSONObject)）。 */
    public void BridgeCall(JSONObject config) {
        if (config != null) {
            try {
                if (config.length() != 0) {
                    com.jd.stat.common.utils.JdStatPrefs.c("trackConfig", config.toString());
                    apply(config);
                }
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.TrackConfig",
                        "setTrackConfig error = " + error2.getMessage());
            }
        }
    }
}
