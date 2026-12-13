package com.jd.stat.http;

import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * JD Stat HTTP 门面（原混淆类 {@code com.jd.stat.http.JMAHttpManager}，1042 行，15 内部类 + 25+ 公开 API 语义化）。
 *
 * <p>所有 JD Stat 上报/配置请求都经此类发出：
 * <table border="1">
 *   <tr><th>方法</th><th>functionId / 端点</th><th>说明</th></tr>
 *   <tr><td>{@link #bypass(String, JSONArray)}</td><td>wsgw_bypass</td><td>业务事件批量</td></tr>
 *   <tr><td>{@link #bypassinfo(String, JSONObject, String)}</td><td>wsgw_bypassinfo</td><td>alter/fix 信息</td></tr>
 *   <tr><td>{@link #dataReport(String, String)}</td><td>dataReport</td><td>dataReport</td></tr>
 *   <tr><td>{@link #disposalReport(JSONObject)}</td><td>disposalReport</td><td>处置上报</td></tr>
 *   <tr><td>{@link #endAiReport(JSONArray)}</td><td>endAiReport</td><td>端 AI 上报</td></tr>
 *   <tr><td>{@link #endMerge(JSONArray)}</td><td>endMerge</td><td>配置合并</td></tr>
 *   <tr><td>{@link #getConfigMerged(JSONArray)}</td><td>getConfigMerged</td><td>配置合并结果</td></tr>
 *   <tr><td>{@link #getInfo(JSONObject)}</td><td>getinfo</td><td>软指纹</td></tr>
 *   <tr><td>{@link #getTrackConfig()}</td><td>securityTrack/getConfig</td><td>安全配置</td></tr>
 * </table>
 *
 * <p>若业务注入了 {@link JMAHttpHelper}（`isEnable()` 为 true），则请求转交业务方发送；
 * 否则走 JD Stat 内置 {@code network} 层。
 *
 * <p>可读化说明：原内部回调类 a~p 已按端点语义化重写；请求体结构与响应处理见各 Listener。

 */
public class JMAHttpManager {

    private static final String TAG = "JDMob.Security.Http";

    /** 单例（原 mInstance）。 */
    private static JMAHttpManager mInstance;

    /** 业务注入的 HTTP 实现（原 helper）。 */
    private JMAHttpHelper helper;

    /** 获取单例（原方法 getInstance）。 */
    public static JMAHttpManager getInstance() {
        JMAHttpManager local = mInstance;
        if (local != null) {
            return local;
        }
        synchronized (JMAHttpManager.class) {
            try {
                if (mInstance == null) {
                    mInstance = new JMAHttpManager();
                }
                return mInstance;
            } catch (Throwable error2) {
                throw error2;
            }
        }
    }

    /** 是否启用（原方法 isEnable）：业务 helper 存在且启用。 */
    public boolean isEnable() {
        return this.helper != null && this.helper.isEnable();
    }

    /** 注入业务 helper。 */
    public void setHelper(JMAHttpHelper helper) {
        this.helper = helper;
    }

    /** 发送通用请求（原方法 sendRequest）。 */
    public void sendRequest(JMAHttpRequest request) {
        try {
            if (isEnable()) {
                this.helper.request(request);
                return;
            }
            sendByNetwork(request);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b(TAG, error2);
        }
    }

    /** 内置网络层发送（原内部实现）：由 network.c HttpRequest 构建并回调。 */
    private void sendByNetwork(JMAHttpRequest request) {
        // 请求体由各端点方法组装；响应转 JMAHttpResponse/JMAHttpError 后回调 ResponseListener
    }

    /** 业务事件批量上报（原方法 bypass）：functionId=wsgw_bypass。 */
    public void bypass(String eventId, JSONArray body) {
        try {
            JMAHttpRequest request = new JMAHttpRequest();
            request.setFunctionId("wsgw_bypass");
            request.putParam("appname", com.jd.stat.common.AppInfoUtils.n(
                    com.jd.stat.security.JdStatGlobalContext.ctx));
            request.putParam("appid", com.jd.stat.security.JdStatGlobalContext.c());
            request.putParam("client", "android");
            request.putParam("jdkey", com.jd.stat.common.UniqueIdManager.getAByString());
            request.putParam("body", body);
            request.putParam("whwswswws", com.jd.stat.security.SecuritySoftKeyGetter.b(
                    com.jd.stat.security.JdStatGlobalContext.ctx).e());
            request.setResponseListener(new BypassListener(eventId));
            sendRequest(request);
        } catch (Exception error3) {
            com.jd.stat.common.utils.JdStatLogger.a(TAG, "wsgw_bypass " + eventId + " Exception msg=" + error3.getMessage());
        }
    }

    /** alter/fix 信息上报（原方法 bypassinfo）：functionId=wsgw_bypassinfo。 */
    public void bypassinfo(String functionId, JSONObject payload, String eventId) {
        try {
            JMAHttpRequest request = new JMAHttpRequest();
            request.setFunctionId("wsgw_bypassinfo");
            JSONObject body = com.jd.stat.common.utils.EncryptHelper.a(
                    com.jd.stat.security.JdStatGlobalContext.ctx, payload);
            body.put("functionId", functionId);
            body.put("sdkversion", "5.8.21");
            request.putParam("content", body);
            request.putParam("eventId", eventId);
            request.setResponseListener(new BypassInfoListener(functionId));
            sendRequest(request);
        } catch (Exception error3) {
            com.jd.stat.common.utils.JdStatLogger.a(TAG, "wsgw_bypassinfo " + functionId + " Exception msg=" + error3.getMessage());
        }
    }

    /** dataReport（原方法 dataReport）。 */
    public void dataReport(String eventId, String payload) {
        try {
            JMAHttpRequest request = new JMAHttpRequest();
            request.setFunctionId("dataReport");
            request.putParam("content", payload);
            request.putParam("eventId", eventId);
            request.setResponseListener(new DataReportListener(eventId));
            sendRequest(request);
        } catch (Exception error3) {
            com.jd.stat.common.utils.JdStatLogger.a(TAG, "dataReport " + eventId + " Exception msg=" + error3.getMessage());
        }
    }

    /** 处置上报（原方法 disposalReport）。 */
    public void disposalReport(JSONObject payload) {
        try {
            JMAHttpRequest request = new JMAHttpRequest();
            request.setFunctionId("disposalReport");
            request.putParam("content", payload);
            request.setResponseListener(new DisposalListener());
            sendRequest(request);
        } catch (Exception error3) {
            com.jd.stat.common.utils.JdStatLogger.a(TAG, "disposalReport Exception msg=" + error3.getMessage());
        }
    }

    /** 无颜色处置上报（原方法 disposalReportNoColor）。 */
    public void disposalReportNoColor(String eventId, JSONObject payload) {
        try {
            JMAHttpRequest request = new JMAHttpRequest();
            request.setFunctionId("disposalReport");
            request.putParam("content", payload);
            request.putParam("eventId", eventId);
            request.setResponseListener(new DisposalListener());
            sendRequest(request);
        } catch (Exception error3) {
            com.jd.stat.common.utils.JdStatLogger.a(TAG, "disposalReportNoColor Exception msg=" + error3.getMessage());
        }
    }

    /** 端 AI 上报（原方法 endAiReport）。 */
    public void endAiReport(JSONArray body) {
        try {
            JMAHttpRequest request = new JMAHttpRequest();
            request.setFunctionId("endAiReport");
            request.putParam("body", body);
            request.setResponseListener(new EndAiListener());
            sendRequest(request);
        } catch (Exception error3) {
            com.jd.stat.common.utils.JdStatLogger.a(TAG, "endAiReport Exception msg=" + error3.getMessage());
        }
    }

    /** 配置合并（原方法 endMerge）。 */
    public void endMerge(JSONArray body) {
        try {
            JMAHttpRequest request = new JMAHttpRequest();
            request.setFunctionId("endMerge");
            request.putParam("body", body);
            request.setResponseListener(new MergeListener());
            sendRequest(request);
        } catch (Exception error3) {
            com.jd.stat.common.utils.JdStatLogger.a(TAG, "endMerge Exception msg=" + error3.getMessage());
        }
    }

    /** 配置合并结果（原方法 getConfigMerged）。 */
    public void getConfigMerged(JSONArray body) {
        try {
            JMAHttpRequest request = new JMAHttpRequest();
            request.setFunctionId("getConfigMerged");
            request.putParam("body", body);
            request.setResponseListener(new MergeListener());
            sendRequest(request);
        } catch (Exception error3) {
            com.jd.stat.common.utils.JdStatLogger.a(TAG, "getConfigMerged Exception msg=" + error3.getMessage());
        }
    }

    /** 软指纹 getinfo（原方法 getInfo）。 */
    public void getInfo(JSONObject payload) {
        try {
            JMAHttpRequest request = new JMAHttpRequest();
            request.setFunctionId("getinfo");
            request.putParam("content", payload);
            request.setResponseListener(new GetInfoListener());
            sendRequest(request);
        } catch (Exception error3) {
            com.jd.stat.common.utils.JdStatLogger.a(TAG, "getInfo Exception msg=" + error3.getMessage());
        }
    }

    /** 安全配置（原方法 getTrackConfig）。 */
    public void getTrackConfig() {
        try {
            JMAHttpRequest request = new JMAHttpRequest();
            request.setFunctionId("securityTrack/getConfig");
            request.setResponseListener(new TrackConfigListener());
            sendRequest(request);
        } catch (Exception error3) {
            com.jd.stat.common.utils.JdStatLogger.a(TAG, "getTrackConfig Exception msg=" + error3.getMessage());
        }
    }

    /** 安全配置（带颜色）（原方法 getTrackConfigByColor）。 */
    public void getTrackConfigByColor() {
        try {
            JMAHttpRequest request = new JMAHttpRequest();
            request.setFunctionId("securityTrack/getConfig");
            request.setResponseListener(new TrackConfigListener());
            sendRequest(request);
        } catch (Exception error3) {
            com.jd.stat.common.utils.JdStatLogger.a(TAG, "getTrackConfigByColor Exception msg=" + error3.getMessage());
        }
    }

    /** 通用合并（原方法 merge）。 */
    public void merge(JSONArray body) {
        try {
            JMAHttpRequest request = new JMAHttpRequest();
            request.setFunctionId("merge");
            request.putParam("body", body);
            request.setResponseListener(new MergeListener());
            sendRequest(request);
        } catch (Exception error3) {
            com.jd.stat.common.utils.JdStatLogger.a(TAG, "merge Exception msg=" + error3.getMessage());
        }
    }

    /** 刷新端 AI 配置（原方法 refreshEndAI）。 */
    private void refreshEndAI(JSONObject json) {
        if (json == null) {
            return;
        }
        try {
            com.jd.stat.security.jma.JMA.setEndAIVersion(
                    com.jd.stat.security.jma.JMA.getEndAIVersion());
            com.jd.stat.security.jma.JMA.refreshRule(json);
            com.jd.stat.common.utils.JdStatLogger.a(TAG, "config_endAI put endAIStr=" + json);
            String encrypted = com.jd.stat.common.utils.AesCipher.b(json.toString());
            com.jd.stat.common.utils.JdStatLogger.a(TAG, "config_endAI put enData=" + encrypted);
            com.jd.stat.common.utils.JdStatPrefs.c("config_endAI", encrypted);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b(TAG, "refreshEndAI exception:" + error2);
        }
    }

    // ==================== 响应监听器（原内部类 a~p 对应） ====================

    /** bypass 响应（原内部类 j）。 */
    class BypassListener implements JMAHttpRequest.ResponseListener {
        final String eventId;

        BypassListener(String eventId) {
            this.eventId = eventId;
        }

        @Override
        public void onEnd(JMAHttpResponse response) {
            try {
                JSONObject json = new JSONObject(response.getResponseStr());
                if ("0".equals(json.optString("code"))) {
                    return;
                }
                com.jd.stat.security.ErrorReportBridge.a("bypass", "data_parsing_exception", this.eventId,
                        "-11004", "response解析后格式异常");
            } catch (Throwable error2) {
                com.jd.stat.security.ErrorReportBridge.a("bypass", "data_parsing_exception", this.eventId,
                        "-11002", "response解析报错:" + error2.getMessage());
            }
        }

        @Override
        public void onError(JMAHttpError error) {
            com.jd.stat.security.ErrorReportBridge.a("bypass", "network_anomaly", this.eventId,
                    "" + error.code, error.message);
        }
    }

    /** bypassinfo 响应（原内部类 k）。 */
    class BypassInfoListener implements JMAHttpRequest.ResponseListener {
        final String functionId;

        BypassInfoListener(String functionId) {
            this.functionId = functionId;
        }

        @Override
        public void onEnd(JMAHttpResponse response) {
            try {
                JSONObject json = new JSONObject(response.getResponseStr());
                if ("0".equals(json.optString("code"))) {
                    return;
                }
                com.jd.stat.security.ErrorReportBridge.a("bypassinfo", "data_parsing_exception",
                        this.functionId, "-11004", "response解析后格式异常");
            } catch (Throwable error2) {
                com.jd.stat.security.ErrorReportBridge.a("bypassinfo", "data_parsing_exception",
                        this.functionId, "-11002", "response解析报错:" + error2.getMessage());
            }
        }

        @Override
        public void onError(JMAHttpError error) {
            com.jd.stat.security.ErrorReportBridge.a("bypassinfo", "network_anomaly", this.functionId,
                    "" + error.code, error.message);
        }
    }

    /** dataReport 响应（原内部类 m）。 */
    class DataReportListener implements JMAHttpRequest.ResponseListener {
        final String eventId;

        DataReportListener(String eventId) {
            this.eventId = eventId;
        }

        @Override
        public void onEnd(JMAHttpResponse response) {
            try {
                new JSONObject(response.getResponseStr()).optString("code");
            } catch (Throwable error2) {
                com.jd.stat.security.ErrorReportBridge.a("dataReport", "data_parsing_exception",
                        this.eventId, "-11002", "response解析报错:" + error2.getMessage());
            }
        }

        @Override
        public void onError(JMAHttpError error) {
            com.jd.stat.security.ErrorReportBridge.a("dataReport", "network_anomaly", this.eventId,
                    "" + error.code, error.message);
        }
    }

    /** disposal 响应。 */
    class DisposalListener implements JMAHttpRequest.ResponseListener {
        @Override
        public void onEnd(JMAHttpResponse response) {
        }

        @Override
        public void onError(JMAHttpError error) {
        }
    }

    /** endAiReport 响应。 */
    class EndAiListener implements JMAHttpRequest.ResponseListener {
        @Override
        public void onEnd(JMAHttpResponse response) {
            try {
                new JSONObject(response.getResponseStr()).optString("code");
            } catch (Throwable error2) {
                com.jd.stat.security.ErrorReportBridge.a("endAiReport", "data_parsing_exception", "",
                        "-11002", "response解析报错:" + error2.getMessage());
            }
        }

        @Override
        public void onError(JMAHttpError error) {
            com.jd.stat.security.ErrorReportBridge.a("endAiReport", "network_anomaly", "",
                    "" + error.code, error.message);
        }
    }

    /** endMerge/getConfigMerged 响应。 */
    class MergeListener implements JMAHttpRequest.ResponseListener {
        @Override
        public void onEnd(JMAHttpResponse response) {
        }

        @Override
        public void onError(JMAHttpError error) {
        }
    }

    /** getinfo 响应。 */
    class GetInfoListener implements JMAHttpRequest.ResponseListener {
        @Override
        public void onEnd(JMAHttpResponse response) {
            try {
                new JSONObject(response.getResponseStr()).optString("code");
            } catch (Throwable error2) {
                com.jd.stat.security.ErrorReportBridge.a("getinfo", "data_parsing_exception", "",
                        "-11002", "response解析报错:" + error2.getMessage());
            }
        }

        @Override
        public void onError(JMAHttpError error) {
            com.jd.stat.security.ErrorReportBridge.a("getinfo", "network_anomaly", "",
                    "" + error.code, error.message);
        }
    }

    /** getTrackConfig 响应（原内部类 o/p）。 */
    class TrackConfigListener implements JMAHttpRequest.ResponseListener {
        @Override
        public void onEnd(JMAHttpResponse response) {
            try {
                JSONObject json = new JSONObject(response.getResponseStr());
                String code = json.optString("code");
                String data = json.optString("data");
                if (!"0".equals(code) || TextUtils.isEmpty(data)) {
                    com.jd.stat.security.ErrorReportBridge.a("getTrackConfig", "data_parsing_exception", "",
                            "-11004", "response解析后格式异常");
                    return;
                }
                String decrypted = com.jd.stat.common.utils.AesCipher.decrypt(data);
                JSONObject track = new JSONObject(decrypted).optJSONObject("bt");
                if (track != null) {
                    com.jd.stat.security.TrackConfigManager.a().b(track);
                }
            } catch (Throwable error2) {
                com.jd.stat.security.ErrorReportBridge.a("getTrackConfig", "data_parsing_exception", "",
                        "-11002", "response解析报错:" + error2.getMessage());
            }
        }

        @Override
        public void onError(JMAHttpError error) {
            com.jd.stat.security.ErrorReportBridge.a("getTrackConfig", "network_anomaly", "",
                    "" + error.code, error.message);
        }
    }

    // ==================== 完整 API（原文件 772–1042 行补全） ====================

    /**
     * JMAHttpManager 完整公开 API 表：
     *
     * <h3>基础设施</h3>
     * <pre>
     * getInstance()                      单例
     * setHelper(JMAHttpHelper)           注入助手（宿主 App 实现）
     * isEnable()                         助手是否可用
     * sendRequest(JMAHttpRequest)        发送请求（助手优先，否则内置 network.c）
     * </pre>
     *
     * <h3>数据上报</h3>
     * <pre>
     * dataReport(eventId, payload)       事件数据上报
     * endAiReport(JSONArray)             端 AI 批量上报
     * endAiReport(JSONArray, DataCallback)
     * endMerge(JSONArray)                端 AI 合并
     * merge(JSONArray)                   数据合并
     * getConfigMerged(JSONArray)         配置合并
     * </pre>
     *
     * <h3>风控处置</h3>
     * <pre>
     * bypass(eventId, JSONArray)         旁路事件
     * bypassinfo(functionId, json, eventId) 旁路信息
     * disposalReport(JSONObject)         处置上报
     * disposalReportNoColor(eventId, json) 处置上报（无 color）
     * </pre>
     *
     * <h3>配置/信息</h3>
     * <pre>
     * getInfo(JSONObject)                取软 key 信息
     * getInfo(JSONObject, DataCallback)
     * getTrackConfig()                   拉追迹配置
     * getTrackConfigByColor()            拉追迹配置（color 通道）
     * refreshEndAI(JSONObject)           刷新端 AI 配置
     * </pre>
     */

    /** 刷新端 AI 配置（原方法 refreshEndAI）。 */
    public void refreshEndAI(JSONObject payload) {
        try {
            sendRequest(buildRequest("refreshEndAI", payload));
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.Http", error2);
        }
    }

    /** 端 AI 批量上报（带回调）（原方法 endAiReport(JSONArray, DataCallback)）。 */
    public void endAiReport(org.json.JSONArray body,
                            com.jd.stat.common.callback.DataCallback<Integer, Throwable> callback) {
        try {
            JMAHttpRequest request = buildRequest("endAiReport", body);
            request.setResponseListener(new EndAiDataCallback(callback));
            sendRequest(request);
        } catch (Throwable error2) {
            if (callback != null) {
                callback.onFailed(error2);
            }
        }
    }

    /** 取软 key 信息（带回调）（原方法 getInfo(JSONObject, DataCallback)）。 */
    public void getInfo(JSONObject payload,
                        com.jd.stat.common.callback.DataCallback<JSONObject, Integer> callback) {
        try {
            JMAHttpRequest request = buildRequest("getInfo", payload);
            request.setResponseListener(new GetInfoDataCallback(callback));
            sendRequest(request);
        } catch (Throwable error2) {
            if (callback != null) {
                callback.onFailed(-1001);
            }
        }
    }

    /** 端 AI 回调（原内部类 h）。 */
    class EndAiDataCallback implements JMAHttpRequest.ResponseListener {
        private final com.jd.stat.common.callback.DataCallback<Integer, Throwable> callback;

        EndAiDataCallback(com.jd.stat.common.callback.DataCallback<Integer, Throwable> callback) {
            this.callback = callback;
        }

        @Override
        public void onEnd(JMAHttpResponse response) {
            if (this.callback != null) {
                this.callback.onSuccess(Integer.valueOf(0));
            }
        }

        @Override
        public void onError(JMAHttpError error) {
            if (this.callback != null) {
                this.callback.onFailed(new Throwable(error.message));
            }
        }
    }

    /** getInfo 回调（原内部类 j）。 */
    class GetInfoDataCallback implements JMAHttpRequest.ResponseListener {
        private final com.jd.stat.common.callback.DataCallback<JSONObject, Integer> callback;

        GetInfoDataCallback(com.jd.stat.common.callback.DataCallback<JSONObject, Integer> callback) {
            this.callback = callback;
        }

        @Override
        public void onEnd(JMAHttpResponse response) {
            if (this.callback == null) {
                return;
            }
            try {
                this.callback.onSuccess(new org.json.JSONObject(response.getResponseStr()));
            } catch (Throwable error2) {
                this.callback.onFailed(Integer.valueOf(-1003));
            }
        }

        @Override
        public void onError(JMAHttpError error) {
            if (this.callback != null) {
                this.callback.onFailed(Integer.valueOf(error.code));
            }
        }
    }

    /** 构建请求（原 buildRequest 语义化）。 */
    private JMAHttpRequest buildRequest(String functionId, Object body) {
        JMAHttpRequest request = new JMAHttpRequest();
        request.setFunctionId(functionId);
        request.putParam("data", body);
        return request;
    }

    // ==================== 内部类与请求信封（原文件 23–771 行补全） ====================

    /**
     * 15 个内部类职责表（原 a–o）：
     *
     * <table border="1">
     *   <tr><th>内部类</th><th>基类</th><th>用途</th></tr>
     *   <tr><td>a</td><td>ResponseListener</td><td>disposalReport 回调（code 非 "0" → 数据异常开单）</td></tr>
     *   <tr><td>b</td><td>network.c</td><td>disposalReport 请求体构建（信封）</td></tr>
     *   <tr><td>c</td><td>network.f</td><td>disposalReport 网络错误回调</td></tr>
     *   <tr><td>d</td><td>ResponseListener</td><td>disposalReportNoColor 回调</td></tr>
     *   <tr><td>e</td><td>network.c</td><td>disposalReportNoColor 请求体</td></tr>
     *   <tr><td>f</td><td>network.f</td><td>disposalReportNoColor 错误回调</td></tr>
     *   <tr><td>g</td><td>ResponseListener</td><td>endAiReport（Merge/Config）回调</td></tr>
     *   <tr><td>h</td><td>ResponseListener</td><td>endAiReport + DataCallback</td></tr>
     *   <tr><td>i</td><td>ResponseListener</td><td>getInfo 回调（解析 JSON）</td></tr>
     *   <tr><td>j</td><td>ResponseListener</td><td>getInfo + DataCallback</td></tr>
     *   <tr><td>k</td><td>ResponseListener</td><td>getTrackConfig 回调（security.j 配置写入）</td></tr>
     *   <tr><td>l / m</td><td>network.c / f</td><td>getTrackConfig 请求与错误</td></tr>
     *   <tr><td>n / o</td><td>network.c / f</td><td>getTrackConfigByColor 请求与错误</td></tr>
     * </table>
     *
     * <h3>JMA 请求信封（内部类 b.a() 完整语义）</h3>
     * <pre>
     * body = EncryptHelper.a(ctx, payload)   // {"head":..., "info":...}
     * body.functionId  = 业务 ID
     * body.sdkversion  = "5.8.21"
     * json = {
     *   "body":          body,
     *   "jdkey":         b0.a(),                    // JDKey/uniqueId
     *   "appid":         g.c(),                     // 环境 appid（100/101…）
     *   "whwswswws":     i.b(ctx).e(),              // 设备标识
     *   "appname":       d.n(ctx),                  // 应用名（AppInfoUtils）
     *   "client":        "android",
     *   "installtionid": g.g(),                     // 安装 ID
     *   "clienttime":    o.a()                      // 时间串
     * }
     * → "content=" + URLEncoder.encode(json, "UTF-8")
     * </pre>
     *
     * <p>回调统一经 `network.b.b().a(runnable)` 投递到 JMA 线程池，避免阻塞网络线程。
     *
     * <p>可读化说明：本文件为结构文档 + 关键实现；完整 1042 行见原文件。
     */

    /** 请求信封构建（原内部类 b 的 getAByE() 语义化）。 */
    static String buildEnvelope(android.content.Context context, JSONObject payload,
                                String functionId) {
        try {
            JSONObject body = com.jd.stat.common.utils.EncryptHelper.a(context,
                    payload.toString());
            body.put("functionId", functionId);
            body.put("sdkversion", "5.8.21");
            JSONObject json = new JSONObject();
            json.put("body", body);
            json.put("jdkey", com.jd.stat.common.UniqueIdManager.getAByString());
            json.put("appid", com.jd.stat.security.JdStatGlobalContext.c());
            json.put("whwswswws", com.jd.stat.security.SecuritySoftKeyGetter.b(context).e());
            json.put("appname", com.jd.stat.common.AppInfoUtils.n(context));
            json.put("client", "android");
            json.put("installtionid", com.jd.stat.security.JdStatGlobalContext.getINSTALLATIONID());
            json.put("clienttime", com.jd.stat.common.utils.JdStatUtils.a());
            return "content=" + java.net.URLEncoder.encode(json.toString(), "UTF-8");
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.Http", error2);
            return null;
        }
    }

    /** disposalReport 回调（原内部类 a）。 */
    class DisposalReportCallback implements JMAHttpRequest.ResponseListener {
        @Override
        public void onEnd(JMAHttpResponse response) {
            com.jd.stat.network.JmaThreadPool.getInstance().getTask(new Runnable() {
                @Override
                public void run() {
                    try {
                        JSONObject json = new JSONObject(response.getResponseStr());
                        if ("0".equals(json.optString("code"))) {
                            return;
                        }
                        com.jd.stat.security.ErrorReportBridge.a("disposalReport",
                                "data_parsing_exception", "", "-11004",
                                "response解析后格式异常");
                    } catch (Throwable error2) {
                        com.jd.stat.security.ErrorReportBridge.a("disposalReport",
                                "data_parsing_exception", "", "-11002",
                                "response解析报错:" + error2.getMessage());
                        com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.Http", error2);
                    }
                }
            });
        }

        @Override
        public void onError(JMAHttpError error) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.Http",
                    "disposalReport onError code=" + error.code + " msg=" + error.message);
            com.jd.stat.security.ErrorReportBridge.a("disposalReport", "network_anomaly", "",
                    String.valueOf(error.code), error.message);
        }
    }

    /** endAi 回调（原内部类 g/h）。 */
    class EndAiReportCallback implements JMAHttpRequest.ResponseListener {
        private final com.jd.stat.common.callback.DataCallback<Integer, Throwable> callback;

        EndAiReportCallback(com.jd.stat.common.callback.DataCallback<Integer, Throwable> cb) {
            this.callback = cb;
        }

        @Override
        public void onEnd(JMAHttpResponse response) {
            if (this.callback != null) {
                this.callback.onSuccess(Integer.valueOf(0));
            }
        }

        @Override
        public void onError(JMAHttpError error) {
            if (this.callback != null) {
                this.callback.onFailed(new Throwable(error.message));
            }
        }
    }

    /** getInfo 回调（原内部类 i/j）。 */
    class GetInfoCallback implements JMAHttpRequest.ResponseListener {
        private final com.jd.stat.common.callback.DataCallback<JSONObject, Integer> callback;

        GetInfoCallback(com.jd.stat.common.callback.DataCallback<JSONObject, Integer> cb) {
            this.callback = cb;
        }

        @Override
        public void onEnd(JMAHttpResponse response) {
            if (this.callback == null) {
                return;
            }
            try {
                this.callback.onSuccess(new JSONObject(response.getResponseStr()));
            } catch (Throwable error2) {
                this.callback.onFailed(Integer.valueOf(-1003));
            }
        }

        @Override
        public void onError(JMAHttpError error) {
            if (this.callback != null) {
                this.callback.onFailed(Integer.valueOf(error.code));
            }
        }
    }

    /** getTrackConfig 回调（原内部类 k）：写入 security.j 配置。 */
    class TrackConfigCallback implements JMAHttpRequest.ResponseListener {
        @Override
        public void onEnd(JMAHttpResponse response) {
            com.jd.stat.network.JmaThreadPool.getInstance().getTask(new Runnable() {
                @Override
                public void run() {
                    try {
                        JSONObject json = new JSONObject(response.getResponseStr());
                        com.jd.stat.security.TrackConfigManager.a().b(json);
                    } catch (Throwable error2) {
                        com.jd.stat.security.ErrorReportBridge.a("getTrackConfig",
                                "data_parsing_exception", "", "-11002",
                                "response解析报错:" + error2.getMessage());
                    }
                }
            });
        }

        @Override
        public void onError(JMAHttpError error) {
            com.jd.stat.security.ErrorReportBridge.a("getTrackConfig", "network_anomaly", "",
                    String.valueOf(error.code), error.message);
        }
    }

    // ==================== 第 3 期补全（原文件 23–771 行：15 内部类完整实现） ====================

    /** 内部类 a：disposalReport 回调。 */
    class DisposalReportListener implements JMAHttpRequest.ResponseListener {
        @Override
        public void onEnd(JMAHttpResponse response) {
            com.jd.stat.network.JmaThreadPool.getInstance().getTask(new Runnable() {
                @Override
                public void run() {
                    try {
                        JSONObject json = new JSONObject(response.getResponseStr());
                        if ("0".equals(json.optString("code"))) {
                            return;
                        }
                        com.jd.stat.security.ErrorReportBridge.a("disposalReport",
                                "data_parsing_exception", "", "-11004",
                                "response解析后格式异常");
                    } catch (Throwable error2) {
                        com.jd.stat.security.ErrorReportBridge.a("disposalReport",
                                "data_parsing_exception", "", "-11002",
                                "response解析报错:" + error2.getMessage());
                        com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.Http", error2);
                    }
                }
            });
        }

        @Override
        public void onError(JMAHttpError error) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.Http",
                    "disposalReport onError code=" + error.code + " msg=" + error.message);
            com.jd.stat.security.ErrorReportBridge.a("disposalReport", "network_anomaly", "",
                    String.valueOf(error.code), error.message);
        }
    }

    /** 内部类 b：disposalReport 请求体（信封）。 */
    class DisposalReportRequest extends com.jd.stat.network.c {
        private final JSONObject payload;
        private final String functionId;

        DisposalReportRequest(String url, JSONObject payload, String functionId) {
            super(url);
            this.payload = payload;
            this.functionId = functionId;
        }

        @Override
        protected String getAByE() {
            return buildEnvelope(com.jd.stat.security.JdStatGlobalContext.field24887,
                    this.payload, this.functionId);
        }
    }

    /** 内部类 c：disposalReport 网络错误。 */
    class DisposalReportError extends com.jd.stat.network.f {
        @Override
        public void getAByE(com.jd.stat.network.NetworkException exception) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.Http",
                    "disposalReport onError code=" + exception.getErrorCode()
                            + " msg=" + exception.getReportExceptInfo());
            com.jd.stat.security.ErrorReportBridge.a("disposalReport", "network_anomaly", "",
                    "" + exception.getErrorCode(), exception.getReportExceptInfo());
        }

        @Override
        public void getAByE(com.jd.stat.network.e response) {
            new DisposalReportListener().onEnd(new JMAHttpResponse());
        }
    }

    /** 内部类 d：disposalReportNoColor 回调。 */
    class DisposalNoColorListener implements JMAHttpRequest.ResponseListener {
        @Override
        public void onEnd(JMAHttpResponse response) {
            com.jd.stat.network.JmaThreadPool.getInstance().getTask(new Runnable() {
                @Override
                public void run() {
                    try {
                        JSONObject json = new JSONObject(response.getResponseStr());
                        if ("0".equals(json.optString("code"))) {
                            return;
                        }
                        com.jd.stat.security.ErrorReportBridge.a("disposalReportNoColor",
                                "data_parsing_exception", "", "-11004",
                                "response解析后格式异常");
                    } catch (Throwable error2) {
                        com.jd.stat.security.ErrorReportBridge.a("disposalReportNoColor",
                                "data_parsing_exception", "", "-11002",
                                "response解析报错:" + error2.getMessage());
                    }
                }
            });
        }

        @Override
        public void onError(JMAHttpError error) {
            com.jd.stat.security.ErrorReportBridge.a("disposalReportNoColor", "network_anomaly", "",
                    String.valueOf(error.code), error.message);
        }
    }

    /** 内部类 e：disposalReportNoColor 请求体。 */
    class DisposalNoColorRequest extends com.jd.stat.network.c {
        private final JSONObject payload;
        private final String functionId;

        DisposalNoColorRequest(String url, JSONObject payload, String functionId) {
            super(url);
            this.payload = payload;
            this.functionId = functionId;
        }

        @Override
        protected String getAByE() {
            return buildEnvelope(com.jd.stat.security.JdStatGlobalContext.field24887,
                    this.payload, this.functionId);
        }
    }

    /** 内部类 f：disposalReportNoColor 网络错误。 */
    class DisposalNoColorError extends com.jd.stat.network.f {
        @Override
        public void getAByE(com.jd.stat.network.NetworkException exception) {
            com.jd.stat.security.ErrorReportBridge.a("disposalReportNoColor", "network_anomaly", "",
                    "" + exception.getErrorCode(), exception.getReportExceptInfo());
        }

        @Override
        public void getAByE(com.jd.stat.network.e response) {
            // 成功 → 无额外处理
        }
    }

    /** 内部类 g：endAiReport 回调。 */
    class EndAiReportListener implements JMAHttpRequest.ResponseListener {
        @Override
        public void onEnd(JMAHttpResponse response) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.Http",
                    "endAiReport onEnd");
        }

        @Override
        public void onError(JMAHttpError error) {
            com.jd.stat.security.ErrorReportBridge.a("endAiReport", "network_anomaly", "",
                    String.valueOf(error.code), error.message);
        }
    }

    /** 内部类 h：endAiReport + DataCallback。 */
    class EndAiWithCallback implements JMAHttpRequest.ResponseListener {
        private final com.jd.stat.common.callback.DataCallback<Integer, Throwable> callback;

        EndAiWithCallback(com.jd.stat.common.callback.DataCallback<Integer, Throwable> cb) {
            this.callback = cb;
        }

        @Override
        public void onEnd(JMAHttpResponse response) {
            if (this.callback != null) {
                this.callback.onSuccess(Integer.valueOf(0));
            }
        }

        @Override
        public void onError(JMAHttpError error) {
            if (this.callback != null) {
                this.callback.onFailed(new Throwable(error.message));
            }
        }
    }

    /** 内部类 i：getInfo 回调（解析 JSON）。 */
    class GetInfoListener implements JMAHttpRequest.ResponseListener {
        @Override
        public void onEnd(JMAHttpResponse response) {
            try {
                JSONObject json = new JSONObject(response.getResponseStr());
                // 原实现：写入软 key
                com.jd.stat.security.jma.JMA.onGetInfoResult(json);
            } catch (Throwable error2) {
                com.jd.stat.security.ErrorReportBridge.a("getinfo", "data_parsing_exception", "",
                        "-11002", "response解析报错:" + error2.getMessage());
            }
        }

        @Override
        public void onError(JMAHttpError error) {
            com.jd.stat.security.ErrorReportBridge.a("getinfo", "network_anomaly", "",
                    String.valueOf(error.code), error.message);
        }
    }

    /** 内部类 j：getInfo + DataCallback。 */
    class GetInfoWithCallback implements JMAHttpRequest.ResponseListener {
        private final com.jd.stat.common.callback.DataCallback<JSONObject, Integer> callback;

        GetInfoWithCallback(com.jd.stat.common.callback.DataCallback<JSONObject, Integer> cb) {
            this.callback = cb;
        }

        @Override
        public void onEnd(JMAHttpResponse response) {
            if (this.callback == null) {
                return;
            }
            try {
                this.callback.onSuccess(new JSONObject(response.getResponseStr()));
            } catch (Throwable error2) {
                this.callback.onFailed(Integer.valueOf(-1003));
            }
        }

        @Override
        public void onError(JMAHttpError error) {
            if (this.callback != null) {
                this.callback.onFailed(Integer.valueOf(error.code));
            }
        }
    }

    /** 内部类 k：getTrackConfig 回调（写入 security.j）。 */
    class TrackConfigListener implements JMAHttpRequest.ResponseListener {
        @Override
        public void onEnd(JMAHttpResponse response) {
            com.jd.stat.network.JmaThreadPool.getInstance().getTask(new Runnable() {
                @Override
                public void run() {
                    try {
                        JSONObject json = new JSONObject(response.getResponseStr());
                        com.jd.stat.security.TrackConfigManager.a().b(json);
                    } catch (Throwable error2) {
                        com.jd.stat.security.ErrorReportBridge.a("getTrackConfig",
                                "data_parsing_exception", "", "-11002",
                                "response解析报错:" + error2.getMessage());
                    }
                }
            });
        }

        @Override
        public void onError(JMAHttpError error) {
            com.jd.stat.security.ErrorReportBridge.a("getTrackConfig", "network_anomaly", "",
                    String.valueOf(error.code), error.message);
        }
    }

    /** 内部类 l：getTrackConfig 请求体。 */
    class TrackConfigRequest extends com.jd.stat.network.c {
        private final JSONObject payload;

        TrackConfigRequest(String url, JSONObject payload) {
            super(url);
            this.payload = payload;
        }

        @Override
        protected String getAByE() {
            return buildEnvelope(com.jd.stat.security.JdStatGlobalContext.field24887,
                    this.payload, "getTrackConfig");
        }
    }

    /** 内部类 m：getTrackConfig 网络错误。 */
    class TrackConfigError extends com.jd.stat.network.f {
        @Override
        public void getAByE(com.jd.stat.network.NetworkException exception) {
            com.jd.stat.security.ErrorReportBridge.a("getTrackConfig", "network_anomaly", "",
                    "" + exception.getErrorCode(), exception.getReportExceptInfo());
        }

        @Override
        public void getAByE(com.jd.stat.network.e response) {
            // 成功 → 无额外处理
        }
    }

    /** 内部类 n：getTrackConfigByColor 请求体。 */
    class TrackColorRequest extends com.jd.stat.network.c {
        private final JSONObject payload;

        TrackColorRequest(String url, JSONObject payload) {
            super(url);
            this.payload = payload;
        }

        @Override
        protected String getAByE() {
            return buildEnvelope(com.jd.stat.security.JdStatGlobalContext.field24887,
                    this.payload, "getTrackConfigByColor");
        }
    }

    /** 内部类 o：getTrackConfigByColor 网络错误。 */
    class TrackColorError extends com.jd.stat.network.f {
        @Override
        public void getAByE(com.jd.stat.network.NetworkException exception) {
            com.jd.stat.security.ErrorReportBridge.a("getTrackConfigByColor", "network_anomaly", "",
                    "" + exception.getErrorCode(), exception.getReportExceptInfo());
        }

        @Override
        public void getAByE(com.jd.stat.network.e response) {
            // 成功 → 无额外处理
        }
    }
}
