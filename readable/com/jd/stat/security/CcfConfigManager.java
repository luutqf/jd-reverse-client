package com.jd.stat.security;

import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import java.net.URLEncoder;
import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/**
 * CCF 远程配置管理器（原混淆类 {@code com.jd.stat.security.SdkRemoteConfig}，478 行）。
 *
 * <p>JD Stat 的 **CCF（Client Config Framework）远程配置**：
 * <ul>
 *   <li>拉取地址：HTTPS `https://ccfjma.m.jd.com/config`（默认）/ HTTP `http://ccf.m.jd.care/config`（降级）；</li>
 *   <li>本地缓存键：`ccp`、`ccfoffline`（离线开关）、`___ccfLastUpdateTime`；</li>
 *   <li>请求体：udid/pin(Base64)/boundId/configVer/client/appVer/sdkVer/osVer/brand/model/rom；</li>
 *   <li>响应：解密（utils.CryptoUtils）→ 解析 nextsyncdt/configver/___ccfLastUpdateTime → f.Q().a(json)；</li>
 *   <li>并发：pending CAS + 回调队列（interface Callback：AtMon() 成功 / BridgeCall() 失败）；</li>
 *   <li>重试：随机延迟 10–15s（stagger）；失败/解析错误上报 GError（security.d.a）。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 field24913…field24928、内部类 AtMon/BridgeCall/CollectRule/d/e/f、方法 AtMon~g 已语义化。
 */
public class CcfConfigManager {

    /** 安全配置 URL（原 field24913）。 */
    private static String URL_SECURE = "https://ccfjma.m.jd.com/config";

    /** 降级配置 URL（原 field24914）。 */
    private static String URL_PLAIN = "http://ccf.m.jd.care/config";

    /** 最后更新时间键（原 field24915）。 */
    private static String KEY_LAST_UPDATE = "___ccfLastUpdateTime";

    /** 单例初始化标记（原 field24916）。 */
    private static boolean initializing = false;

    /** 是否已初始化（原 field24917）。 */
    private boolean initialized;

    /** 离线开关值（原 field24918）。 */
    private String offlineFlag;

    /** 上次拉取成功（原 field24919）。 */
    private volatile boolean lastFetchOk;

    /** 拉取中标记（原 field24920）。 */
    private final AtomicBoolean fetching;

    /** 等待回调队列（原 field24921）。 */
    private ConcurrentLinkedQueue<Callback> callbacks;

    /** 本地缓存存在（原 field24922）。 */
    private boolean hasCache;

    /** 配置持有者（原 field24923）。 */
    private ConfigHolder config;

    /** 回调排空（原内部类 AtMon）。 */
    class CallbackDrain implements Callback {
        @Override
        public void AtMon() {
            CcfConfigManager.this.fetching.set(false);
            while (true) {
                Callback callback = CcfConfigManager.this.callbacks.poll();
                if (callback == null) {
                    return;
                }
                callback.a();
            }
        }

        @Override
        public void BridgeCall() {
            CcfConfigManager.this.fetching.set(false);
            while (true) {
                Callback callback = CcfConfigManager.this.callbacks.poll();
                if (callback == null) {
                    return;
                }
                callback.b();
            }
        }
    }

    /** 请求构建（原内部类 BridgeCall，extends network.c）。 */
    class ConfigRequest extends com.jd.stat.network.c {
        ConfigRequest(String url) {
            super(url);
        }

        @Override
        protected String AtMon() {
            try {
                JSONObject json = CcfConfigManager.this.buildRequest();
                if (com.jd.stat.common.utils.JdStatLogger.field24591) {
                    com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SDKRemoteConfig",
                            String.format("sdk request json: \n%s",
                                    com.jd.stat.common.utils.JsonStringUtils.getJSONARRAYSTRING(json.toString())));
                }
                return URLEncoder.encode(CcfConfigManager.this.encryptBody(json.toString()),
                        "UTF-8");
            } catch (Exception error) {
                com.jd.stat.common.utils.JdStatLogger.b(
                        "JDMob.Security.SDKRemoteConfig", error.getMessage());
                return null;
            }
        }
    }

    /** 请求回调（原内部类 CollectRule，extends network.f）。 */
    class ConfigCallback extends com.jd.stat.network.f {
        private final Callback callback;

        ConfigCallback(Callback callback) {
            this.callback = callback;
        }

        @Override
        public void AtMon(com.jd.stat.network.NetworkException exception) {
            com.jd.stat.common.utils.JdStatLogger.a("[JMA CCF] 获取失败"
                    + exception.getErrorCode());
            if (this.callback != null) {
                this.callback.b();
            }
            CcfConfigManager.this.lastFetchOk = false;
            com.jd.stat.security.ErrorReportBridge.a("config", "network_anomaly", "",
                    "" + exception.getErrorCode(), exception.getReportExceptInfo());
        }

        @Override
        public void AtMon(com.jd.stat.network.e response) {
            CcfConfigManager.this.handleResponse(response);
            if (this.callback != null) {
                this.callback.a();
            }
            CcfConfigManager.this.lastFetchOk = true;
        }
    }

    /** 单例持有（原内部类 d）。 */
    private static class Holder {
        private static CcfConfigManager INSTANCE = new CcfConfigManager();
    }

    /** 拉取回调（原接口 e）。 */
    public interface Callback {
        void AtMon();

        void BridgeCall();
    }

    /** 配置持有者（原内部类 f）。 */
    class ConfigHolder {
        /** 下次同步时间（原 field24929）。 */
        long nextSyncTime;

        /** 配置版本（原 field24930，默认 1.22.30）。 */
        String configVersion = "1.22.30";

        /** 最后更新时间（原 field24931）。 */
        String lastUpdateTime = "";

        ConfigHolder() {
        }

        /** 刷新字段（原私有方法 d）。 */
        private void refresh(JSONObject json) {
            try {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.SDKRemoteConfig",
                        "refreshConfig");
                if (json == null) {
                    return;
                }
                this.nextSyncTime = json.optLong("nextsyncdt", 0L);
                this.configVersion = json.optString("configver", "1.22.30");
                this.lastUpdateTime = json.optString(KEY_LAST_UPDATE, "");
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.b(
                        "JDMob.Security.SDKRemoteConfig", error2);
            }
        }

        /** 解析并应用到全局配置（原方法 AtMon）。 */
        void AtMon(JSONObject json) {
            if (json != null) {
                try {
                    com.jd.stat.common.utils.JdStatLogger.a("[JMA CCF] 开始解析");
                    com.jd.stat.security.JdStatConfigFacade.getInstance().a(json);
                    refresh(com.jd.stat.security.JdStatConfigFacade.getInstance().getConfig());
                    com.jd.stat.common.utils.JdStatLogger.a("[JMA CCF] 解析完成");
                } catch (Throwable error2) {
                    com.jd.stat.common.utils.JdStatLogger.b(
                            "JDMob.Security.SDKRemoteConfig", error2);
                }
            }
        }

        /** 解析（原方法 BridgeCall）。 */
        void BridgeCall(JSONObject json) {
            AtMon(json);
        }

        /** 写入更新时间后解析（原方法 CollectRule）。 */
        void CollectRule(JSONObject json) {
            try {
                json.put(KEY_LAST_UPDATE, System.currentTimeMillis());
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.b(
                        "JDMob.Security.SDKRemoteConfig", error2);
            }
            AtMon(json);
        }
    }

    /** 构造（原方法 h()）：读本地缓存。 */
    private CcfConfigManager() {
        this.offlineFlag = "";
        this.lastFetchOk = false;
        this.fetching = new AtomicBoolean(false);
        this.callbacks = new ConcurrentLinkedQueue<>();
        this.hasCache = false;
        this.config = new ConfigHolder();
        JSONObject cached = readCachedConfig();
        if (com.jd.stat.common.utils.JdStatLogger.field24591) {
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SDKRemoteConfig",
                    String.format("sdk local cached config json: \n%s",
                            com.jd.stat.common.utils.JsonStringUtils.getJSONARRAYSTRING(cached.toString())));
        }
        this.config.b(cached);
        this.initialized = com.jd.stat.security.JdStatGlobalContext.field24887 != null;
    }

    /** 请求体加密（原私有方法 BridgeCall）：9 位随机前缀 + Base64。 */
    private String encryptBody(String body) {
        try {
            String prefix = "";
            char[] chars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRTUVWXYZ".toCharArray();
            Random random = new Random();
            for (int i = 0; i < 9; i++) {
                prefix = prefix + chars[random.nextInt(chars.length)];
            }
            return prefix + new String(Base64.encode(body.getBytes(), 2));
        } catch (Exception unused) {
            return body;
        }
    }

    /** 单例（原方法 CollectRule）：首次调用触发初始化。 */
    public static CcfConfigManager CollectRule() {
        if (!initializing && com.jd.stat.security.JdStatGlobalContext.field24887 != null
                && !Holder.INSTANCE.initialized) {
            initializing = true;
            try {
                Holder.INSTANCE.g();
            } catch (Throwable error2) {
                try {
                    com.jd.stat.common.utils.JdStatLogger.b(
                            "JDMob.Security.SDKRemoteConfig", error2);
                } finally {
                    initializing = false;
                }
            }
        }
        return Holder.INSTANCE;
    }

    /** 随机延迟（原私有方法 d）：10–15s，避免请求风暴。 */
    private long staggerDelay() {
        if (!com.jd.stat.security.JdStatGlobalContext.is() || !this.hasCache) {
            return 0L;
        }
        long delay = ((long) (5001 * Math.random())) + 10000;
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SDKRemoteConfig",
                "stagger for " + delay + " millis");
        return delay;
    }

    /** 刷新本地缓存（原私有方法 g）。 */
    private void refreshPut() {
        JSONObject cached = readCachedConfig();
        if (com.jd.stat.common.utils.JdStatLogger.field24591) {
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SDKRemoteConfig",
                    String.format("sdk local cached config json: \n%s",
                            com.jd.stat.common.utils.JsonStringUtils.getJSONARRAYSTRING(cached.toString())));
        }
        this.config.b(cached);
        this.initialized = true;
    }

    /** 是否离线模式（原方法 e）：ccfoffline == "1"。 */
    public boolean is() {
        if (TextUtils.isEmpty(this.offlineFlag)) {
            this.offlineFlag = com.jd.stat.common.utils.JdStatPrefs.a("ccfoffline", "");
        }
        return "1".equals(this.offlineFlag);
    }

    /** 读本地缓存 JSON（原方法 f）。 */
    public JSONObject readPutJSON() {
        String cached = com.jd.stat.common.utils.JdStatPrefs.a("ccp", "");
        if (TextUtils.isEmpty(cached)) {
            this.hasCache = false;
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SDKRemoteConfig",
                    "last cached config is Empty!!!");
            return new JSONObject();
        }
        try {
            this.hasCache = true;
            return new JSONObject(cached);
        } catch (Exception error) {
            this.hasCache = false;
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.SDKRemoteConfig",
                    error.getMessage());
            return new JSONObject();
        }
    }

    /** 读缓存（原方法 f 的别名）。 */
    private JSONObject readCachedConfig() {
        return readPutJSON();
    }

    /** 构建请求体（原私有方法 BridgeCall）。 */
    private JSONObject buildRequest() throws Exception {
        JSONObject json = new JSONObject();
        json.put("udid", "");
        String pin = com.jd.stat.security.JdStatGlobalContext.getPIN();
        if (!TextUtils.isEmpty(pin)) {
            pin = Base64.encodeToString(pin.getBytes(), 2);
        }
        json.put("pin", pin != null ? pin : "");
        json.put("boundId", com.jd.stat.common.AppInfoUtils.h(com.jd.stat.security.JdStatGlobalContext.field24887));
        json.put("configVer", this.config.configVersion);
        json.put("client", "android");
        json.put("appVer", com.jd.stat.common.AppInfoUtils.j(
                com.jd.stat.security.JdStatGlobalContext.field24887));
        json.put("sdkVer", com.jd.stat.common.AppInfoUtils.sdkVersion());
        json.put("osVer", com.jd.stat.common.AppInfoUtils.g());
        json.put("brand", com.jingdong.sdk.baseinfo.BaseInfoForThird
                .getDeviceBrand("com/jd/stat/security/h.b"));
        json.put("model", com.jingdong.sdk.baseinfo.BaseInfoForThird
                .getDeviceModel("com/jd/stat/security/h.b"));
        json.put("rom", com.jd.stat.common.DeviceEnvironmentInfo.romVersion());
        return json;
    }

    /** 设置离线开关（原方法 CollectRule(String)）。 */
    public void CollectRule(String value) {
        if (TextUtils.isEmpty(value)) {
            return;
        }
        this.offlineFlag = value;
        com.jd.stat.common.utils.JdStatPrefs.c("ccfoffline", value);
    }

    /** 解密响应（原私有方法 AtMon(String)）。 */
    private static JSONObject decrypt(String body) {
        try {
            JSONObject json = new JSONObject(com.jd.stat.common.utils.CryptoUtils.a(body));
            com.jd.stat.common.utils.JdStatLogger.a(
                    "JDMob.Security.SDKRemoteConfig.Decrypt", "dec success");
            return json;
        } catch (Throwable error2) {
            try {
                JSONObject plain = new JSONObject(body);
                int fred = plain.optInt("fred", -1);
                if (fred == 3) {
                    reportDecryptError(error2, "ccfdegradation", body);
                    return plain;
                }
                reportDecryptError(error2, "ccfplaintext", body);
                com.jd.stat.common.utils.JdStatLogger.b(
                        "JDMob.Security.SDKRemoteConfig.Decrypt",
                        "discard fred = " + fred);
                return null;
            } catch (Throwable unused) {
                reportDecryptError(error2, "ccfDecodeError", body);
                com.jd.stat.common.utils.JdStatLogger.c(
                        "JDMob.Security.SDKRemoteConfig.Decrypt",
                        "RemoteConfig parse error.");
                return null;
            }
        }
    }

    /** 处理响应（原私有方法 AtMon(network.e)）。 */
    private void handleResponse(com.jd.stat.network.e response) {
        JSONObject json = decrypt(response.c());
        try {
            if (json == null || json.length() == 0) {
                com.jd.stat.security.ErrorReportBridge.a("config", "data_parsing_exception", "",
                        "-11004", "response解析后格式异常");
                return;
            }
            if (com.jd.stat.common.utils.JdStatLogger.field24591) {
                com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SDKRemoteConfig",
                        String.format("get remote config json json: \n%s",
                                com.jd.stat.common.utils.JsonStringUtils.getJSONARRAYSTRING(json.toString())));
            }
            this.config.c(json);
            this.hasCache = true;
            com.jd.stat.common.utils.JdStatPrefs.c("ccp", json.toString());
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b(
                    "JDMob.Security.SDKRemoteConfig", error);
            com.jd.stat.security.ErrorReportBridge.a("config", "data_parsing_exception", "",
                    "-11002", "response解析报错:" + error.getMessage());
        }
    }

    /** 请求拉取（原方法 AtMon(e)）。 */
    public void AtMon(Callback callback) {
        if (this.lastFetchOk) {
            if (callback != null) {
                callback.a();
            }
            return;
        }
        if (callback != null) {
            this.callbacks.add(callback);
        }
        if (this.fetching.compareAndSet(false, true)) {
            AtMon(true, new CallbackDrain(), true);
        }
    }

    /** 解密失败上报（原私有方法 AtMon(Throwable,String,String)）。 */
    private static void reportDecryptError(Throwable error2, String scene, String source) {
        try {
            JSONObject json = new JSONObject();
            json.put("eventid", "GError");
            json.put("sceneid", scene);
            json.put("error_msg", "[" + error2.getClass().getCanonicalName() + "]"
                    + truncate(error2.getMessage()) + " sourceString:" + truncate(source));
            json.put("uid", com.jd.stat.security.JdStatGlobalContext.getPIN());
            json.put("appid", com.jd.stat.security.JdStatGlobalContext.c());
            json.put("client_time", String.valueOf(System.currentTimeMillis()));
            json.put("devicecode", com.jd.stat.security.JdStatGlobalContext.h());
            json.put("brand", com.jingdong.sdk.baseinfo.BaseInfoForThird
                    .getDeviceBrand("com/jd/stat/security/h.a"));
            json.put("os_version", Build.VERSION.RELEASE);
            json.put("osVersionCode", String.valueOf(
                    com.jd.stat.common.AppInfoUtils.sdkInt()));
            json.put("model", com.jingdong.sdk.baseinfo.BaseInfoForThird
                    .getDeviceModel("com/jd/stat/security/h.a"));
            com.jd.stat.security.jma.JMA.report(com.jd.stat.security.JdStatGlobalContext.field24887, json);
        } catch (Throwable error3) {
            com.jd.stat.common.utils.JdStatLogger.b(
                    "JDMob.Security.SDKRemoteConfig", error3);
        }
    }

    /** 截断字符串（原私有方法 d(String)）：>20 字符截断。 */
    private static String truncate(String text) {
        if (text == null) {
            return "";
        }
        return text.length() <= 20 ? text : text.substring(0, 20) + "…";
    }

    /** 应用配置（原方法 AtMon(JSONObject)）。 */
    public void AtMon(JSONObject json) {
        try {
            if (this.config == null || json == null || json.length() == 0) {
                return;
            }
            this.config.a(json);
            com.jd.stat.common.utils.JdStatPrefs.c("ccp", json.toString());
        } catch (Exception unused) {
        }
    }

    /** 触发拉取（原方法 AtMon(boolean)）。 */
    public void AtMon(boolean force) {
        AtMon(force, null, false);
    }

    /** 拉取配置（原方法 AtMon(boolean,Callback,boolean)）。 */
    public void AtMon(boolean force, Callback callback, boolean forceSync) {
        com.jd.stat.common.utils.JdStatLogger.a("[JMA CCF] 开始获取准备");
        if (!force) {
            return;
        }
        if (!forceSync && System.currentTimeMillis() < this.config.nextSyncTime * 1000) {
            return;
        }
        com.jd.stat.common.utils.JdStatLogger.a("[JMA CCF] 获取中");
        ConfigRequest request = new ConfigRequest(
                com.jd.stat.security.JdStatGlobalContext.getBETACCFIs() ? URL_PLAIN : URL_SECURE);
        request.a(new ConfigCallback(callback));
        request.a(true);
        request.a("SDKRemoteConfig." + System.currentTimeMillis());
        request.a(staggerDelay());
        request.o();
    }
}
