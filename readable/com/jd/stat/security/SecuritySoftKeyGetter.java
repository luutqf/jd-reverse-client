package com.jd.stat.security;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.adapter.internal.CommonCode;
import com.jd.stat.common.NativeInfo;
import com.jd.stat.common.callback.DataCallback;
import com.jd.stat.common.DeviceEnvironmentInfo;
import com.jd.stat.http.JMAHttpManager;
import com.jd.stat.network.NetworkException;
import com.jd.taronative.utils.TNConstants;
import com.jdjr.mobilecert.MobileCertConstants;
import com.jingdong.sdk.baseinfo.BaseInfo;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * JD Stat 软指纹（whwswswws）获取器（原混淆类 {@code com.jd.stat.security.SecuritySoftKeyGetter}）。
 *
 * <p>职责：
 * <ul>
 *   <li>向 `/getinfo` 上报设备信息并换取 **whwswswws 软指纹**；</li>
 *   <li>本地缓存：SharedPreferences `jma_softfingerprint` + 每日请求标记 `lastsofttime`；</li>
 *   <li>配置（来自响应）：`interval` / `openall` / `openalltouch` / `processtype`；</li>
 *   <li>请求体：client/drmId/bootId + packageName/osversion/brand/model/resolution/
 *       romversion/installTime/coldBoot/uuid/architecture/randomId/wskey + feature.j；</li>
 *   <li>请求头：eid / wskey / whwswswws。</li>
 * </ul>
 *
 * <p>可读化说明：原字段 field24933…field24940、内部类 AtMon~TrackConfigManager、方法 AtMon~p 已语义化。
 */
public class SecuritySoftKeyGetter {

    /** 单例（原 field24933）。 */
    private static SecuritySoftKeyGetter instance;

    /** 上次 getInfo 成功时间（原 field24934）。 */
    private static long lastGetInfoSuccessTime = -1;

    /** 软指纹配置（原 field24935）。 */
    private static SoftKeyConfig infoConfig;

    /** 当前软指纹（原 field24936）。 */
    private String softKey;

    /** 是否已请求过（每日一次）（原 field24937）。 */
    private boolean dailyRequested;

    /** 是否请求中（原 field24938）。 */
    private boolean requesting = false;

    /** 首次请求是否结束（原 field24939）。 */
    private boolean firstRequestEnded = false;

    /** 初始化完成标记（原 field24940）。 */
    private volatile boolean initDone = false;

    /** 软指纹配置（原内部类 com.jd.stat.security.i$j）。 */
    private static class SoftKeyConfig {
        boolean openAll;        // 原 field24955
        boolean openAllTouch;   // 原 field24956
        int processType;        // 原 field24957
        long intervalMin;       // 原 field24958

        SoftKeyConfig(JSONObject json) {
            this.openAll = false;
            this.openAllTouch = false;
            this.processType = -1;
            this.intervalMin = -1L;
            try {
                this.intervalMin = Long.parseLong(json.optString("interval", "-1"));
                this.openAll = json.optInt("openall", 0) == 1;
                this.openAllTouch = json.optInt("openalltouch", 0) == 1;
                this.processType = json.optInt("processtype", -1);
            } catch (Throwable error2) {
                com.jd.stat.common.utils.JdStatLogger.a(error2);
            }
        }
    }

    /** 带回调的 getInfo（原内部类 AtMon）。 */
    class InfoCallback implements DataCallback<JSONObject, Integer> {
        final boolean force;
        final DataCallback callback;

        InfoCallback(boolean force, DataCallback callback) {
            this.force = force;
            this.callback = callback;
        }

        @Override
        public void onFailed(Integer code) {
            try {
                if (this.force) {
                    SecuritySoftKeyGetter.this.firstRequestEnded = true;
                }
                SecuritySoftKeyGetter.this.requesting = false;
                infoConfig = null;
                if (this.callback != null) {
                    this.callback.onFailed(code);
                }
            } catch (Throwable error2) {
                try {
                    com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.SecuritySoftKeyGetter", error2);
                } finally {
                    SecuritySoftKeyGetter.this.initDone = true;
                }
            }
        }

        @Override
        public void onSuccess(JSONObject json) {
            int code;
            try {
                if (this.force) {
                    SecuritySoftKeyGetter.this.firstRequestEnded = true;
                }
                SecuritySoftKeyGetter.this.requesting = false;
                if (json != null) {
                    SecuritySoftKeyGetter.this.handleInfoResponse(json);
                    int resultCode = json.optInt("code", -1);
                    int appidStatus = json.optInt("appidStatuscode", -1);
                    if (this.callback != null) {
                        if (resultCode != 0) {
                            if (resultCode == 3) {
                                code = 105;
                            } else {
                                code = 104;
                            }
                        } else if (appidStatus != 0) {
                            if (appidStatus == 1) {
                                this.callback.onSuccess(100);
                            } else if (appidStatus == -1) {
                                code = 104;
                                this.callback.onFailed(code);
                                return;
                            }
                            return;
                        } else {
                            code = 101;
                        }
                        this.callback.onFailed(code);
                        SecuritySoftKeyGetter.this.initDone = true;
                    } else {
                        SecuritySoftKeyGetter.this.initDone = true;
                    }
                }
            } catch (Throwable error2) {
                try {
                    com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.SecuritySoftKeyGetter", error2);
                } finally {
                    SecuritySoftKeyGetter.this.initDone = true;
                }
            }
        }
    }

    /** getInfo 请求（原内部类 BridgeCall）。 */
    class GetInfoRequest extends com.jd.stat.network.c {
        GetInfoRequest(String url, boolean force) {
            super(url);
        }

        @Override
        protected String AtMon() {
            try {
                return "content=" + URLEncoder.encode(buildInfoPayload(false).getString("content"), "UTF-8");
            } catch (Exception error) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.SecuritySoftKeyGetter", error.getMessage());
                return null;
            }
        }
    }

    /** getInfo 响应（原内部类 CollectRule）。 */
    class GetInfoResponse extends com.jd.stat.network.f {
        final boolean force;
        final DataCallback callback;

        GetInfoResponse(boolean force, DataCallback callback) {
            this.force = force;
            this.callback = callback;
        }

        @Override
        public void AtMon(NetworkException exception) {
            SecuritySoftKeyGetter.this.requesting = false;
            if (this.callback != null) {
                this.callback.onFailed(exception.getErrorCode());
            }
            com.jd.stat.security.ErrorReportBridge.a("getinfo", "network_anomaly", "",
                    "" + exception.getErrorCode(), exception.getReportExceptInfo());
        }

        @Override
        public void AtMon(com.jd.stat.network.e response) {
            try {
                JSONObject json = response.a();
                SecuritySoftKeyGetter.this.handleInfoResponse(json);
                if (this.callback != null) {
                    this.callback.onSuccess(json);
                }
            } catch (Throwable error2) {
                if (this.callback != null) {
                    this.callback.onFailed(-11002);
                }
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.SecuritySoftKeyGetter", error2);
            }
        }
    }

    private SecuritySoftKeyGetter(Context context) {
        this.softKey = com.jd.stat.common.utils.JdStatPrefs.a(context).getString("jma_softfingerprint", "");
    }

    /** 配置间隔（分钟，原方法 d）。 */
    public static long getD() {
        SoftKeyConfig config = infoConfig;
        return config == null ? -1L : config.intervalMin;
    }

    /** 是否每天只请求一次（原方法 i）。 */
    private static boolean shouldFreshDaily() {
        String last = com.jd.stat.common.utils.JdStatPrefs.a("lastsofttime", "");
        if (!TextUtils.isEmpty(last) && last.length() > 13) {
            last = last.substring(0, 8);
        }
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SecuritySoftKeyGetter",
                "genSoftKey.lasttime = " + last);
        if (TextUtils.isEmpty(last)) {
            return true;
        }
        String today = new SimpleDateFormat("yyyyMMdd").format(new Date());
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SecuritySoftKeyGetter", "genSoftKey.now = " + today);
        if (!TextUtils.equals(today, last)) {
            return true;
        }
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SecuritySoftKeyGetter",
                "everyday request only one time!");
        return false;
    }

    /** 发起软指纹请求（原方法 k）。 */
    private void requestSoftKey() {
        if (this.requesting) {
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SecuritySoftKeyGetter", "request is doing.");
            return;
        }
        this.requesting = true;
        if (JMAHttpManager.getInstance().isEnable()) {
            com.jd.stat.network.b.b().a(new Runnable() {
                @Override
                public void run() {
                    JMAHttpManager.getInstance().getInfo(buildInfoPayload(false), new InfoCallback(false, null));
                }
            });
            return;
        }
        GetInfoRequest request = new GetInfoRequest(
                com.jd.stat.security.jma.send.JdStatEndpoints.h(), false);
        attachHeaders(request);
        request.a(new GetInfoResponse(false, null));
        request.a("SecuritySoftKeyGetter." + System.currentTimeMillis());
        request.a(15000);
        request.a(staggerMs(JdStatGlobalContext.ctx));
        request.o();
    }

    /** 是否应该 getInfo（原方法 l）。 */
    public static boolean isGETINFO() {
        String reason;
        if (infoConfig == null) {
            reason = "shouldGetInfo: getInfo config==null";
        } else {
            if (is()) {
                com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SecuritySoftKeyGetter", "use old interval.");
                return shouldFreshDaily();
            }
            if (lastGetInfoSuccessTime > 0) {
                return lastGetInfoSuccessTime + (getD() * 60000) <= System.currentTimeMillis();
            }
            reason = "lastGetInfoSuccessTime <= 0";
        }
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SecuritySoftKeyGetter", reason);
        return true;
    }

    /** 是否使用旧间隔（原方法 m）。 */
    public static boolean is() {
        return !com.jd.stat.security.JdStatConfigFacade.getInstance().value0() || getD() <= 0;
    }

    /** 当前软指纹（原方法 e）。 */
    public String getCurrent() {
        if (TextUtils.isEmpty(this.softKey) && !BaseInfo.isMainProcess()) {
            this.softKey = com.jd.stat.common.utils.JdStatPrefs.a(JdStatGlobalContext.ctx)
                    .getString("jma_softfingerprint", "");
        }
        return this.softKey;
    }

    /** 首次请求是否结束（原方法 f）。 */
    public boolean is2() {
        return this.initDone;
    }

    /** 重置软指纹（原方法 TrackConfigManager）。 */
    public void TrackConfigManager() {
        if (JdStatGlobalContext.is2()) {
            this.dailyRequested = false;
            com.jd.stat.common.utils.JdStatPrefs.c("lastsofttime", "");
            AtMon();
        }
    }

    /** 请求 stagger（原方法 AtMon(Context)）。 */
    private static long staggerMs(Context context) {
        if (context == null || !JdStatGlobalContext.is()
                || TextUtils.isEmpty(BridgeCall(context).e())) {
            return 0L;
        }
        long stagger = ((long) (5001 * Math.random())) + 10000;
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SecuritySoftKeyGetter",
                "stagger for " + stagger + " millis");
        return stagger;
    }

    /** 单例（原方法 BridgeCall(Context)）。 */
    public static SecuritySoftKeyGetter BridgeCall(Context context) {
        if (instance == null) {
            synchronized (SecuritySoftKeyGetter.class) {
                try {
                    if (instance == null) {
                        instance = new SecuritySoftKeyGetter(context);
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }
        return instance;
    }

    /** 随机 ID（原方法 CollectRule）。 */
    private static String randomId() {
        String timeHex = String.format(Locale.ENGLISH, "%x", Long.valueOf(System.currentTimeMillis()));
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < 29; i++) {
            sb.append("0123456789abcdef".charAt(random.nextInt(16)));
        }
        return (timeHex + sb).toLowerCase();
    }

    /** 构建 body（原方法 BridgeCall(boolean)）。 */
    private JSONObject buildInfoPayload(boolean force) throws JSONException {
        boolean coldBoot = force || !SecurityInit.c();
        JSONObject body = new JSONObject();
        try {
            putCommonFields(body);
            body.put("packageName", com.jd.stat.common.AppInfoUtils.h(JdStatGlobalContext.ctx));
            body.put("osversion", com.jd.stat.common.AppInfoUtils.g());
            body.put(TNConstants.ENV_BRAND, BaseInfo.getDeviceBrand());
            body.put("model", BaseInfo.getDeviceModel());
            body.put(CommonCode.MapKey.HAS_RESOLUTION, t.p(JdStatGlobalContext.ctx));
            body.put("romversion", t.C());
            body.put("installTime", com.jd.stat.common.AppInfoUtils.g(JdStatGlobalContext.ctx).first);
            body.put("coldBoot", coldBoot ? "1" : "0");
            body.put("uuid", com.jd.stat.common.DeviceInfoChecker.getSECUREReadANDROIDID());
            body.put("architecture", NativeInfo.getProp("ro.product.cpu.abi"));
            body.put("randomId", randomId());
            body.put(MobileCertConstants.WSKEY, JdStatGlobalContext.getWSKEY());
            com.jd.stat.security.jma.feature.FeatureRegistry.a(body);
            return com.jd.stat.common.utils.EncryptHelper.a(JdStatGlobalContext.ctx, body);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.SecuritySoftKeyGetter", error2);
            return body;
        }
    }

    /** 生成软指纹（原方法 BridgeCall()）。 */
    public void BridgeCall() {
        try {
            if (com.jd.stat.security.JdStatConfigFacade.getInstance().m0() && isGETINFO()) {
                com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SecuritySoftKeyGetter",
                        "shouldGetInfo return true.");
                if (this.firstRequestEnded) {
                    com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SecuritySoftKeyGetter",
                            "start request softkey!");
                    if (is2()) {
                        requestSoftKey();
                    } else {
                        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.SecuritySoftKeyGetter",
                                "isFirstRequestEnded");
                    }
                }
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.SecuritySoftKeyGetter", error2);
        }
    }

    /** 构建完整请求 payload（原方法 AtMon(boolean)）。 */
    private JSONObject wrapInfoPayload(boolean force) throws JSONException {
        JSONObject json = new JSONObject();
        json.put("appname", com.jd.stat.common.AppInfoUtils.n(JdStatGlobalContext.ctx));
        json.put("whwswswws", this.softKey);
        json.put("jdkey", com.jd.stat.common.UniqueIdManager.getAByString());
        json.put("installtionid", JdStatGlobalContext.getINSTALLATIONID());
        json.put("appid", JdStatGlobalContext.c());
        JSONArray dataset = new JSONArray();
        dataset.put("alterationinfo");
        dataset.put("fixedinfo");
        json.put("dataset", dataset);
        json.put("sdkversion", "5.8.21");
        json.put("clientversion", com.jd.stat.common.AppInfoUtils.j(JdStatGlobalContext.ctx));
        json.put("client", "android");
        json.put("body", buildInfoPayload(force));
        return json;
    }

    /** 处理 getInfo 响应（原方法 BridgeCall(JSONObject)）：保存软指纹与配置。 */
    private void handleInfoResponse(JSONObject json) {
        if (json == null) {
            return;
        }
        if (com.jd.stat.common.utils.JdStatLogger.field24591) {
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SecuritySoftKeyGetter", "get soft key");
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SecuritySoftKeyGetter",
                    String.format("softkey json: \n%s",
                            com.jd.stat.common.utils.JsonStringUtils.getJSONARRAYSTRING(json.toString())));
        }
        String value = json.optString("whwswswws", "");
        if (TextUtils.isEmpty(value) || TNConstants.NULL_VALUE.equalsIgnoreCase(value)) {
            com.jd.stat.security.ErrorReportBridge.a("getinfo", "data_parsing_exception", "",
                    "-11006", "whwswswws返回空值");
        } else {
            this.softKey = value;
            com.jd.stat.common.utils.JdStatPrefs.a(JdStatGlobalContext.ctx).edit()
                    .putString("jma_softfingerprint", value)
                    .putString("lastsofttime", new SimpleDateFormat("yyyyMMdd").format(new Date()))
                    .apply();
        }
        infoConfig = new SoftKeyConfig(json);
        lastGetInfoSuccessTime = System.currentTimeMillis();
        com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.SecuritySoftKeyGetter",
                "getInfo code=" + json.optInt("code", -1));
    }

    /** 带回调的 getInfo（原方法 BridgeCall(boolean, DataCallback)）。 */
    private void requestInfoWithCallback(boolean force, DataCallback callback) {
        try {
            JMAHttpManager.getInstance().getInfo(buildInfoPayload(false), new InfoCallback(force, callback));
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.SecuritySoftKeyGetter",
                    "JMAHttpManager.getInfo Exception msg=" + error.getMessage());
        }
    }

    /** 生成软指纹（每日一次）（原方法 AtMon()）。 */
    public void AtMon() {
        if (com.jd.stat.security.JdStatConfigFacade.getInstance().m0() && !this.dailyRequested) {
            String last = com.jd.stat.common.utils.JdStatPrefs.a("lastsofttime", "");
            if (!TextUtils.isEmpty(last) && last.length() > 13) {
                last = last.substring(0, 8);
            }
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SecuritySoftKeyGetter",
                    "genSoftKey.lasttime = " + last);
            if (!TextUtils.isEmpty(last)) {
                String today = new SimpleDateFormat("yyyyMMdd").format(new Date());
                com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SecuritySoftKeyGetter",
                        "genSoftKey.now = " + today);
                if (TextUtils.equals(today, last)) {
                    com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SecuritySoftKeyGetter",
                            "everyday request only one time!");
                    return;
                }
            }
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SecuritySoftKeyGetter",
                    "start request softkey!");
            this.dailyRequested = true;
            if (JMAHttpManager.getInstance().isEnable()) {
                com.jd.stat.network.b.b().a(new Runnable() {
                    @Override
                    public void run() {
                        JMAHttpManager.getInstance().getInfo(buildInfoPayload(false), new InfoCallback(false, null));
                    }
                });
                return;
            }
            GetInfoRequest request = new GetInfoRequest(
                    com.jd.stat.security.jma.send.JdStatEndpoints.h(), false);
            attachHeaders(request);
            request.a(new GetInfoResponse(false, null));
            request.a(15000);
            request.a("SecuritySoftKeyGetter." + System.currentTimeMillis());
            request.o();
        }
    }

    /** 附加请求头（原方法 AtMon(com.jd.stat.network.c)）。 */
    private void attachHeaders(com.jd.stat.network.c request) {
        request.a("eid", JdStatGlobalContext.getEID());
        request.a(MobileCertConstants.WSKEY, JdStatGlobalContext.getWSKEY());
        request.a("whwswswws", BridgeCall(JdStatGlobalContext.ctx).e());
    }

    /** 设置软指纹并记录日期（原方法 AtMon(String)）。 */
    public void AtMon(String value) {
        try {
            this.softKey = value;
            com.jd.stat.common.utils.JdStatPrefs.a(JdStatGlobalContext.ctx).edit()
                    .putString("jma_softfingerprint", value)
                    .putString("lastsofttime", new SimpleDateFormat("yyyyMMdd").format(new Date()))
                    .apply();
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.SecuritySoftKeyGetter", error2);
        }
    }

    /** 公共字段（原方法 AtMon(JSONObject)，键名做混淆）。 */
    private static void putCommonFields(JSONObject json) throws JSONException {
        json.put(com.jd.stat.common.utils.JdStatUtils.f("636c69656e74"), "android");
        json.put(com.jd.stat.common.utils.JdStatUtils.f("64726d4964"), com.jd.stat.common.UniqueInfoDetectUtil.b());
        json.put(com.jd.stat.common.utils.JdStatUtils.f("626f6f744964"), com.jd.stat.common.UniqueInfoDetectUtil.getSETSET());
    }

    /** 请求软指纹并校验 appid（原方法 AtMon(boolean, DataCallback)）。 */
    public void AtMon(final boolean force, final DataCallback<Integer, Integer> callback) {
        if (!com.jd.stat.security.JdStatConfigFacade.getInstance().m0()) {
            if (callback != null) {
                callback.onFailed(-1);
            }
            return;
        }
        com.jd.stat.common.utils.JdStatLogger.c("JDMob.Security.SecuritySoftKeyGetter",
                "start request softkey and check appid!");
        this.requesting = true;
        if (JMAHttpManager.getInstance().isEnable()) {
            com.jd.stat.network.b.b().a(new Runnable() {
                @Override
                public void run() {
                    requestInfoWithCallback(force, callback);
                }
            });
            return;
        }
        GetInfoRequest request = new GetInfoRequest(
                com.jd.stat.security.jma.send.JdStatEndpoints.h(), force);
        request.a(staggerMs(JdStatGlobalContext.ctx));
        request.a(15000);
        attachHeaders(request);
        request.a(true);
        request.a(new GetInfoResponse(force, callback));
        request.a(staggerMs(JdStatGlobalContext.ctx));
        request.a("SecuritySoftKeyGetter." + System.currentTimeMillis());
        request.o();
    }

    // ==================== 第 3 期补全（原文件 52–770 行完整流程） ====================

    /**
     * 三组请求通道（原内部类 AtMon/BridgeCall/CollectRule、d/e/f、g/SdkRemoteConfig/i）：
     * <table border="1">
     *   <tr><th>组</th><th>DataCallback</th><th>Request(network.c)</th><th>Response(network.f)</th><th>用途</th></tr>
     *   <tr><td>1</td><td>AtMon</td><td>BridgeCall</td><td>CollectRule</td><td>软 key 请求（结果写 SP jma_softfingerprint）</td></tr>
     *   <tr><td>2</td><td>d</td><td>e</td><td>f</td><td>getInfo 通道（JMAHttpManager 禁用时直连）</td></tr>
     *   <tr><td>3</td><td>g</td><td>SdkRemoteConfig</td><td>i</td><td>appid 校验（带 DataCallback）</td></tr>
     * </table>
     *
     * <h3>请求体（原方法 AtMon(boolean)）</h3>
     * <pre>
     * {
     *   "appname":       d.n(ctx),                    // &lt;pkg&gt;_com.jma.track
     *   "whwswswws":     jma_softfingerprint,          // 本地软指纹
     *   "jdkey":         b0.a(),
     *   "installtionid": g.g(),
     *   "appid":         g.c(),
     *   "dataset":       ["alterationinfo","fixedinfo"],
     *   "sdkversion":    "5.8.21",
     *   "clientversion": d.j(ctx),
     *   "client":        "android",
     *   "body":          BridgeCall(boolean)                   // 设备环境包体（加密）
     * }
     * </pre>
     *
     * <h3>body（原方法 BridgeCall(boolean)）字段</h3>
     * <pre>
     * packageName / osversion / brand / model / hasResolution / romversion /
     * installTime(first) / coldBoot("1"/"0") / uuid / architecture(ro.product.cpu.abi) /
     * randomId（30 位 hex）/ wsKey
     * + feature.j.a(jSONObject)（TEE 指纹字段）
     * → utils.f.a(ctx, json)（加密后返回）
     * </pre>
     *
     * <h3>每日一次（原方法 i）</h3>
     * <pre>
     * SP "lastsofttime" 前 8 位（yyyyMMdd）== 今天 → 不请求
     * 否则允许请求（并写入今天）
     * </pre>
     */

    /** 每日一次判定（原私有方法 i）。 */
    private static boolean shouldRequestDaily() {
        String last = com.jd.stat.common.utils.JdStatPrefs.a("lastsofttime", "");
        if (!android.text.TextUtils.isEmpty(last) && last.length() > 13) {
            last = last.substring(0, 8);
        }
        com.jd.stat.common.utils.JdStatLogger.c(
                "JDMob.Security.SecuritySoftKeyGetter", "genSoftKey.lasttime = " + last);
        if (android.text.TextUtils.isEmpty(last)) {
            return true;
        }
        String today = new java.text.SimpleDateFormat("yyyyMMdd")
                .format(new java.util.Date());
        if (!today.equals(last)) {
            return true;
        }
        com.jd.stat.common.utils.JdStatLogger.c(
                "JDMob.Security.SecuritySoftKeyGetter",
                "everyday request only one time!");
        return false;
    }

    /** 是否应请求（原方法 l）：配置开启 + 间隔判断。 */
    public static boolean shouldGetInfo() {
        if (INSTANCE == null) {
            com.jd.stat.common.utils.JdStatLogger.c(
                    "JDMob.Security.SecuritySoftKeyGetter",
                    "shouldGetInfo: getInfo config==null");
            return true;
        }
        if (useOldInterval()) {
            com.jd.stat.common.utils.JdStatLogger.c(
                    "JDMob.Security.SecuritySoftKeyGetter", "use old interval.");
            return shouldRequestDaily();
        }
        if (LAST_SUCCESS_TIME > 0) {
            return LAST_SUCCESS_TIME + (successInterval() * 60000) <= System.currentTimeMillis();
        }
        com.jd.stat.common.utils.JdStatLogger.c(
                "JDMob.Security.SecuritySoftKeyGetter",
                "lastGetInfoSuccessTime <= 0");
        return true;
    }

    /** 是否用旧间隔（原方法 m）。 */
    public static boolean useOldInterval() {
        return !com.jd.stat.security.JdStatConfigFacade.getInstance().value0() || successInterval() <= 0;
    }

    /** 成功时间间隔（原方法 d，分钟）。 */
    public static long successInterval() {
        return INSTANCE == null ? -1L : INSTANCE.intervalMinutes;
    }

    /** 随机 ID（原私有方法 CollectRule）：30 位 hex。 */
    private static String randomId() {
        String timeHex = String.format(java.util.Locale.ENGLISH, "%x",
                Long.valueOf(System.currentTimeMillis()));
        StringBuilder sb = new StringBuilder();
        java.util.Random random = new java.util.Random();
        for (int i = 0; i < 29; i++) {
            sb.append("0123456789abcdef".charAt(random.nextInt(16)));
        }
        return (timeHex + sb).toLowerCase();
    }

    /** 构造 body（原方法 BridgeCall(boolean)）：设备环境 + 加密。 */
    private JSONObject buildBody(boolean force) throws org.json.JSONException {
        boolean coldBoot = force || !isInitDone();
        JSONObject body = new JSONObject();
        try {
            putCommonFields(body);
            body.put("packageName", com.jd.stat.common.AppInfoUtils.h(
                    com.jd.stat.security.JdStatGlobalContext.field24887));
            body.put("osversion", com.jd.stat.common.AppInfoUtils.g());
            body.put("brand", com.jingdong.sdk.baseinfo.BaseInfo.getDeviceBrand());
            body.put("model", com.jingdong.sdk.baseinfo.BaseInfo.getDeviceModel());
            body.put("hasResolution", com.jd.stat.common.DeviceEnvironmentInfo.getPROCCPUINFO(com.jd.stat.security.JdStatGlobalContext.field24887));
            body.put("romversion", com.jd.stat.common.DeviceEnvironmentInfo.romVersion());
            body.put("installTime", com.jd.stat.common.AppInfoUtils.g(
                    com.jd.stat.security.JdStatGlobalContext.field24887).first);
            body.put("coldBoot", coldBoot ? "1" : "0");
            body.put("uuid", com.jd.stat.common.UniqueIdProvider.encryptJDKEY());
            body.put("architecture", com.jd.stat.common.NativeInfo
                    .getProp("ro.product.cpu.abi"));
            body.put("randomId", randomId());
            body.put("wsKey", com.jd.stat.security.JdStatGlobalContext.getWSKEY());
            com.jd.stat.security.jma.feature.TeeFingerprintCollector.a(body);
            return com.jd.stat.common.EncryptHelper.a(
                    com.jd.stat.security.JdStatGlobalContext.field24887, body.toString());
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.a(
                    "JDMob.Security.SecuritySoftKeyGetter", error2);
            return body;
        }
    }

    /** 构造请求信封（原方法 AtMon(boolean)）。 */
    JSONObject buildRequestEnvelope(boolean force) throws org.json.JSONException {
        JSONObject json = new JSONObject();
        json.put("appname", com.jd.stat.common.AppInfoUtils.n(
                com.jd.stat.security.JdStatGlobalContext.field24887));
        json.put("whwswswws", this.softKey);
        json.put("jdkey", com.jd.stat.common.UniqueIdManager.getAByString());
        json.put("installtionid", com.jd.stat.security.JdStatGlobalContext.getINSTALLATIONID());
        json.put("appid", com.jd.stat.security.JdStatGlobalContext.c());
        org.json.JSONArray dataset = new org.json.JSONArray();
        dataset.put("alterationinfo");
        dataset.put("fixedinfo");
        json.put("dataset", dataset);
        json.put("sdkversion", "5.8.21");
        json.put("clientversion", com.jd.stat.common.AppInfoUtils.j(
                com.jd.stat.security.JdStatGlobalContext.field24887));
        json.put("client", "android");
        json.put("body", buildBody(force));
        return json;
    }

    /** 入口判定（原方法 BridgeCall()）：配置 + shouldGetInfo + 首次请求结束。 */
    public void BridgeCall() {
        try {
            if (!com.jd.stat.security.JdStatConfigFacade.getInstance().m0() || !shouldGetInfo()) {
                return;
            }
            com.jd.stat.common.utils.JdStatLogger.c(
                    "JDMob.Security.SecuritySoftKeyGetter", "shouldGetInfo return true.");
            if (!this.started) {
                return;
            }
            com.jd.stat.common.utils.JdStatLogger.c(
                    "JDMob.Security.SecuritySoftKeyGetter", "start request softkey!");
            if (isFirstRequestEnded()) {
                getRequest();
            } else {
                com.jd.stat.common.utils.JdStatLogger.a(
                        "JDMob.Security.SecuritySoftKeyGetter", "isFirstRequestEnded");
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.a(
                    "JDMob.Security.SecuritySoftKeyGetter", error2);
        }
    }

    /** 发起请求（原私有方法 k）：JMAHttpManager 可用走 getInfo，否则直连 15s。 */
    private void getRequest() {
        if (this.requesting) {
            com.jd.stat.common.utils.JdStatLogger.c(
                    "JDMob.Security.SecuritySoftKeyGetter", "request is doing.");
            return;
        }
        this.requesting = true;
        if (com.jd.stat.security.jma.send.SendManager.getInstance().isEnable()) {
            com.jd.stat.network.JmaThreadPool.getInstance().getTask(new Runnable() {
                @Override
                public void run() {
                    try {
                        com.jd.stat.security.jma.send.SendManager.getInstance()
                                .getInfo(buildRequestEnvelope(false),
                                        new GetInfoCallback());
                    } catch (Exception error) {
                        com.jd.stat.common.utils.JdStatLogger.a(
                                "JDMob.Security.SecuritySoftKeyGetter",
                                "JMAHttpManager.getInfo Exception msg=" + error.getMessage());
                    }
                }
            });
            return;
        }
        GetInfoRequest request = new GetInfoRequest(
                com.jd.stat.security.jma.send.JdStatEndpoints.h(), false);
        attachHeaders(request);
        request.a(new GetInfoResponse(false, null));
        request.a("SecuritySoftKeyGetter." + System.currentTimeMillis());
        request.a(15000);
        request.a(staggerMs(com.jd.stat.security.JdStatGlobalContext.field24887));
        request.o();
    }

    /** 首启完成（原方法 f 语义辅助）。 */
    private boolean isFirstRequestEnded() {
        return this.firstRequestEnded;
    }

    /** 初始化完成（原 SecurityInit.c 语义辅助）。 */
    private static boolean isInitDone() {
        return com.jd.stat.security.SecurityInit.c();
    }
}
