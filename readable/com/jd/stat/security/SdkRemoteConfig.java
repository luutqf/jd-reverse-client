package com.jd.stat.security;

import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.jd.lib.babel.model.state.BabelContainerLoadTrackInfo;
import com.jd.libs.hybrid.HybridSDK;
import com.jd.stat.common.DeviceEnvironmentInfo;
import com.jd.stat.network.NetworkException;
import com.jd.stat.security.jma.JMA;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.common.ExtendTextViewUtils;
import com.jingdong.sdk.baseinfo.BaseInfoForThird;
import java.net.URLEncoder;
import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * JD Stat 远程配置（CCF）加载器（原混淆类 {@code com.jd.stat.security.SdkRemoteConfig}）。
 *
 * <p>流程：
 * <ol>
 *   <li>本地缓存：SharedPreferences key `ccp`，解析为配置（{@link JdStatConfigFacade}）；</li>
 *   <li>启动拉取：{@code https://ccfjma.m.jd.com/config}（或降级域名 `http://ccf.m.jd.care/config`）；</li>
 *   <li>请求体：udid/pin(Base64)/boundId/configVer/client/appVer/sdkVer/osVer/brand/model/rom；</li>
 *   <li>请求编码：9 位随机字母 + Base64(json)，URLEncode 后提交；</li>
 *   <li>响应解密：`utils.b.a(str)` 解密；失败时若 `fred == 3` 视为降级明文；</li>
 *   <li>保存到 `ccp` 并合并进 {@link JdStatConfigFacade}；</li>
 *   <li>首次请求有 10–15s 随机 stagger；离线开关 `ccfoffline`。</li>
 * </ol>
 *
 * <p>可读化说明：原字段 field24913…field24923、内部类 AtMon/BridgeCall/CollectRule/d/e/JdStatConfigFacade、方法 AtMon~g 已语义化。

 * <p><BridgeCall>版本说明</BridgeCall>：本文件为第 95 号早期语义化版本（原类 security.h），
 * 最新/完整版见 {@code readable/com/jd/stat/security/CcfConfigManager.java}（#386）。
 */
public class SdkRemoteConfig {

    /** 正式配置地址（原 field24913）。 */
    private static final String URL_CONFIG = "https://ccfjma.m.jd.com/config";

    /** 降级配置地址（原 field24914）。 */
    private static final String URL_CONFIG_FALLBACK = "http://ccf.m.jd.care/config";

    /** 上次更新时间 key（原 field24915）。 */
    private static final String KEY_LAST_UPDATE = "___ccfLastUpdateTime";

    /** 是否正在初始化（原 field24916）。 */
    private static boolean initializing = false;

    /** 是否已本地初始化（原 field24917）。 */
    private boolean localInited;

    /** 离线标记（原 field24918）。 */
    private String offlineFlag;

    /** 是否已获取过（原 field24919）。 */
    private volatile boolean fetched;

    /** 拉取中标记（原 field24920）。 */
    private final AtomicBoolean fetching;

    /** 等待回调队列（原 field24921）。 */
    private final ConcurrentLinkedQueue<ConfigListener> waiting;

    /** 是否已有缓存（原 field24922）。 */
    private boolean hasCache;

    /** 配置解析器（原 field24923）。 */
    private final ConfigParser parser;

    /** 拉取回调（原接口 com.jd.stat.security.h$e）。 */
    public interface ConfigListener {
        void AtMon();

        void BridgeCall();
    }

    /** 拉取完成回调（原内部类 h$a）。 */
    class FetchDoneCallback implements ConfigListener {
        @Override
        public void AtMon() {
            SdkRemoteConfig.this.fetching.set(false);
            while (true) {
                ConfigListener listener = SdkRemoteConfig.this.waiting.poll();
                if (listener == null) {
                    return;
                }
                listener.a();
            }
        }

        @Override
        public void BridgeCall() {
            SdkRemoteConfig.this.fetching.set(false);
            while (true) {
                ConfigListener listener = SdkRemoteConfig.this.waiting.poll();
                if (listener == null) {
                    return;
                }
                listener.b();
            }
        }
    }

    /** 配置请求（原内部类 h$b）。 */
    class ConfigRequest extends com.jd.stat.network.c {
        ConfigRequest(String url) {
            super(url);
        }

        @Override
        protected String AtMon() {
            try {
                JSONObject request = buildRequest();
                if (com.jd.stat.common.utils.JdStatLogger.field24591) {
                    com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SDKRemoteConfig",
                            String.format("sdk request json: \n%s",
                                    com.jd.stat.common.utils.JsonStringUtils.getJSONARRAYSTRING(request.toString())));
                }
                return URLEncoder.encode(encodeRequest(request.toString()), "UTF-8");
            } catch (Exception error4) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.SDKRemoteConfig", error4.getMessage());
                return null;
            }
        }
    }

    /** 配置响应回调（原内部类 h$c）。 */
    class ConfigResponse extends com.jd.stat.network.f {
        final ConfigListener listener;

        ConfigResponse(ConfigListener listener) {
            this.listener = listener;
        }

        @Override
        public void AtMon(NetworkException exception) {
            com.jd.stat.common.utils.JdStatLogger.a("[JMA CCF] 获取失败" + exception.getErrorCode());
            ConfigListener cb = this.listener;
            if (cb != null) {
                cb.b();
            }
            SdkRemoteConfig.this.fetched = false;
            com.jd.stat.security.ErrorReportBridge.a("config", "network_anomaly", "",
                    "" + exception.getErrorCode(), exception.getReportExceptInfo());
        }

        @Override
        public void AtMon(com.jd.stat.network.e response) {
            SdkRemoteConfig.this.handleResponse(response);
            ConfigListener cb = this.listener;
            if (cb != null) {
                cb.a();
            }
            SdkRemoteConfig.this.fetched = true;
        }
    }

    /** 单例持有者（原内部类 h$d）。 */
    private static class Holder {
        static final SdkRemoteConfig INSTANCE = new SdkRemoteConfig();
    }

    /** 配置解析器（原内部类 h$f）。 */
    class ConfigParser {
        /** 下次同步时间（原 field24929）。 */
        long nextSyncTime;
        /** 配置版本（原 field24930，默认 "1.22.30"）。 */
        String configVersion = "1.22.30";
        /** 上次更新时间（原 field24931）。 */
        String lastUpdate = "";

        /** 刷新元数据（原方法 d）。 */
        private void refreshMeta(JSONObject json) {
            try {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.SDKRemoteConfig", "refreshConfig");
                if (json == null) {
                    return;
                }
                this.nextSyncTime = json.optLong("nextsyncdt", 0L);
                this.configVersion = json.optString("configver", "1.22.30");
                this.lastUpdate = json.optString(KEY_LAST_UPDATE, "");
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.SDKRemoteConfig", error2);
            }
        }

        /** 解析配置（原方法 AtMon/BridgeCall）。 */
        void parse(JSONObject json) {
            if (json != null) {
                try {
                    com.jd.stat.common.utils.JdStatLogger.a("[JMA CCF] 开始解析");
                    JdStatConfigFacade.getInstance().a(json);
                    refreshMeta(JdStatConfigFacade.getInstance().getConfig());
                    com.jd.stat.common.utils.JdStatLogger.a("[JMA CCF] 解析完成");
                } catch (Throwable error2) {
                    com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.SDKRemoteConfig", error2);
                }
            }
        }

        /** 解析并记录更新时间（原方法 CollectRule）。 */
        void parseWithTimestamp(JSONObject json) {
            try {
                json.put(KEY_LAST_UPDATE, System.currentTimeMillis());
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.SDKRemoteConfig", error2);
            }
            parse(json);
        }
    }

    private SdkRemoteConfig() {
        this.offlineFlag = "";
        this.fetched = false;
        this.fetching = new AtomicBoolean(false);
        this.waiting = new ConcurrentLinkedQueue<>();
        this.hasCache = false;
        this.parser = new ConfigParser();
        JSONObject cached = loadCachedConfig();
        this.parser.parse(cached);
        this.localInited = JdStatGlobalContext.ctx != null;
    }

    /** 混淆请求体（原方法 BridgeCall(String)）：9 位随机字母 + Base64。 */
    private String encodeRequest(String plain) {
        try {
            StringBuilder sb = new StringBuilder();
            char[] alphabet = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRTUVWXYZ".toCharArray();
            Random random = new Random();
            for (int i = 0; i < 9; i++) {
                sb.append(alphabet[random.nextInt(alphabet.length)]);
            }
            return sb + new String(Base64.encode(plain.getBytes(), 2));
        } catch (Exception unused) {
            return plain;
        }
    }

    /** 获取单例（原方法 CollectRule）：首次调用触发本地初始化。 */
    public static SdkRemoteConfig CollectRule() {
        if (!initializing && JdStatGlobalContext.ctx != null && !Holder.INSTANCE.localInited) {
            initializing = true;
            try {
                Holder.INSTANCE.initLocal();
            } catch (Throwable error2) {
                try {
                    com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.SDKRemoteConfig", error2);
                } finally {
                    initializing = false;
                }
            }
        }
        return Holder.INSTANCE;
    }

    /** 首次请求 stagger（10–15s）（原方法 d）。 */
    private long staggerMs() {
        if (!com.jd.stat.security.JdStatGlobalContext.is() || !this.hasCache) {
            return 0L;
        }
        long stagger = ((long) (5001 * Math.random())) + 10000;
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SDKRemoteConfig", "stagger for " + stagger + " millis");
        return stagger;
    }

    /** 本地初始化（原方法 g）。 */
    private void initLocal() {
        JSONObject cached = loadCachedConfig();
        this.parser.parse(cached);
        this.localInited = true;
    }

    /** 是否离线（原方法 e）：ccfoffline == "1"。 */
    public boolean is() {
        if (TextUtils.isEmpty(this.offlineFlag)) {
            this.offlineFlag = com.jd.stat.common.utils.JdStatPrefs.a("ccfoffline", "");
        }
        return "1".equals(this.offlineFlag);
    }

    /** 读取本地缓存 ccp（原方法 JdStatConfigFacade）。 */
    public JSONObject loadCachedConfig() {
        String cached = com.jd.stat.common.utils.JdStatPrefs.a(BabelContainerLoadTrackInfo.KEY_CCP, "");
        if (TextUtils.isEmpty(cached)) {
            this.hasCache = false;
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SDKRemoteConfig", "last cached config is Empty!!!");
            return new JSONObject();
        }
        try {
            JSONObject json = new JSONObject(cached);
            this.hasCache = true;
            return json;
        } catch (JSONException error4) {
            this.hasCache = false;
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.SDKRemoteConfig", error4.getMessage());
            return new JSONObject();
        }
    }

    /** 截断字符串用于错误上报（原方法 d(String)）。 */
    private static String truncate(String text2) {
        if (text2 == null) {
            return "";
        }
        if (text2.length() <= 20) {
            return text2;
        }
        return text2.substring(0, 20) + ExtendTextViewUtils.DOT;
    }

    /** 构造请求体（原方法 BridgeCall）。 */
    private JSONObject buildRequest() throws JSONException {
        JSONObject json = new JSONObject();
        json.put("udid", "");
        String pin = JdStatGlobalContext.getPIN();
        if (!TextUtils.isEmpty(pin)) {
            pin = Base64.encodeToString(pin.getBytes(), 2);
        }
        json.put("pin", pin != null ? pin : "");
        json.put("boundId", com.jd.stat.common.AppInfoUtils.h(JdStatGlobalContext.ctx));
        json.put("configVer", this.parser.configVersion);
        json.put("client", "android");
        json.put("appVer", com.jd.stat.common.AppInfoUtils.j(JdStatGlobalContext.ctx));
        json.put("sdkVer", com.jd.stat.common.AppInfoUtils.getVersionNumber());
        json.put("osVer", com.jd.stat.common.AppInfoUtils.g());
        json.put(TNConstants.ENV_BRAND, BaseInfoForThird.getDeviceBrand("com/jd/stat/security/h.b"));
        json.put("model", BaseInfoForThird.getDeviceModel("com/jd/stat/security/h.b"));
        json.put("rom", t.C());
        return json;
    }

    /** 设置离线标记（原方法 CollectRule(String)）。 */
    public void CollectRule(String value) {
        if (TextUtils.isEmpty(value)) {
            return;
        }
        this.offlineFlag = value;
        com.jd.stat.common.utils.JdStatPrefs.c("ccfoffline", value);
    }

    /** 解密响应（原静态方法 AtMon(String)）：decrypt → JSON；失败看 fred==3 降级明文。 */
    @Nullable
    private static JSONObject decodeResponse(String response) {
        JSONObject json = null;
        try {
            json = new JSONObject(com.jd.stat.common.utils.CryptoUtils.a(response));
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.SDKRemoteConfig.Decrypt", "dec success");
            return json;
        } catch (Throwable decryptError) {
            try {
                JSONObject plain = new JSONObject(response);
                int fred = plain.optInt("fred", -1);
                if (fred == 3) {
                    reportDecodeError(decryptError, "ccfdegradation", response);
                    return plain;
                }
                reportDecodeError(decryptError, "ccfplaintext", response);
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.SDKRemoteConfig.Decrypt",
                        "discard fred = " + fred);
                return null;
            } catch (Throwable unused) {
                reportDecodeError(decryptError, "ccfDecodeError", response);
                com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SDKRemoteConfig.Decrypt",
                        "RemoteConfig parse error.");
                return json;
            }
        }
    }

    /** 处理响应（原方法 AtMon(com.jd.stat.network.e)）。 */
    private void handleResponse(com.jd.stat.network.e response) {
        JSONObject json = decodeResponse(response.c());
        try {
            if (json == null) {
                com.jd.stat.security.ErrorReportBridge.a("config", "data_parsing_exception", "",
                        "-11004", "response解析后格式异常");
                return;
            }
            if (com.jd.stat.common.utils.JdStatLogger.field24591) {
                com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SDKRemoteConfig",
                        String.format("get remote config json json: \n%s",
                                com.jd.stat.common.utils.JsonStringUtils.getJSONARRAYSTRING(json.toString())));
            }
            if (json.length() == 0) {
                com.jd.stat.security.ErrorReportBridge.a("config", "data_parsing_exception", "",
                        "-11004", "response解析后格式异常");
                return;
            }
            this.parser.parseWithTimestamp(json);
            this.hasCache = true;
            com.jd.stat.common.utils.JdStatPrefs.c(BabelContainerLoadTrackInfo.KEY_CCP, json.toString());
        } catch (Exception error4) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.SDKRemoteConfig", error4);
            com.jd.stat.security.ErrorReportBridge.a("config", "data_parsing_exception", "",
                    "-11002", "response解析报错:" + error4.getMessage());
        }
    }

    /** 请求配置（原方法 AtMon(e)）：已获取则直接回调，否则排队并触发拉取。 */
    public void AtMon(ConfigListener listener) {
        if (this.fetched) {
            if (listener != null) {
                listener.a();
            }
            return;
        }
        if (listener != null) {
            this.waiting.add(listener);
        }
        if (this.fetching.compareAndSet(false, true)) {
            AtMon(true, new FetchDoneCallback(), true);
        }
    }

    /** 上报解密错误（原静态方法 AtMon(Throwable, String, String)）：GError 事件。 */
    private static void reportDecodeError(Throwable error, String scene, String source) {
        try {
            JSONObject event = new JSONObject();
            event.put("eventid", "GError");
            event.put("sceneid", scene);
            event.put("error_msg", TNConstants.LEFT_SQUARE_BRACKET
                    + error.getClass().getCanonicalName() + "]" + truncate(error.getMessage())
                    + " sourceString:" + truncate(source));
            event.put("uid", JdStatGlobalContext.getPIN());
            event.put("appid", JdStatGlobalContext.c());
            event.put("client_time", String.valueOf(System.currentTimeMillis()));
            event.put("devicecode", JdStatGlobalContext.h());
            event.put(TNConstants.ENV_BRAND, BaseInfoForThird.getDeviceBrand("com/jd/stat/security/h.a"));
            event.put(HybridSDK.OS_VERSION, Build.VERSION.RELEASE);
            event.put("osVersionCode", String.valueOf(com.jd.stat.common.AppInfoUtils.f()));
            event.put("model", BaseInfoForThird.getDeviceModel("com/jd/stat/security/h.a"));
            JMA.report(JdStatGlobalContext.ctx, event);
        } catch (Throwable error3) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.SDKRemoteConfig", error3);
        }
    }

    /** 直接写入配置（原方法 AtMon(JSONObject)）。 */
    public void AtMon(JSONObject json) {
        try {
            if (this.parser == null || json == null || json.length() == 0) {
                return;
            }
            this.parser.parse(json);
            com.jd.stat.common.utils.JdStatPrefs.c(BabelContainerLoadTrackInfo.KEY_CCP, json.toString());
        } catch (Exception unused) {
        }
    }

    /** 触发拉取（原方法 AtMon(boolean)）。 */
    public void AtMon(boolean sync) {
        AtMon(sync, null, false);
    }

    /**
     * 拉取配置（原方法 AtMon(boolean, e, boolean)）：
     * 需到达 nextSyncTime 或强制；URL 降级；stagger 延迟。
     */
    public void AtMon(boolean sync, ConfigListener listener, boolean force) {
        com.jd.stat.common.utils.JdStatLogger.a("[JMA CCF] 开始获取准备");
        if (sync) {
            if (force || System.currentTimeMillis() >= this.parser.nextSyncTime * 1000) {
                com.jd.stat.common.utils.JdStatLogger.a("[JMA CCF] 获取中");
                ConfigRequest request = new ConfigRequest(
                        com.jd.stat.security.JdStatGlobalContext.getBETACCFIs() ? URL_CONFIG_FALLBACK : URL_CONFIG);
                request.a(new ConfigResponse(listener));
                request.a(true);
                request.a("SDKRemoteConfig." + System.currentTimeMillis());
                request.a(staggerMs());
                request.o();
            }
        }
    }
}
