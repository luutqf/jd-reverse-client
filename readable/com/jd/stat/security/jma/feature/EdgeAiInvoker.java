package com.jd.stat.security.jma.feature;

import android.util.Pair;
import com.jd.stat.common.callback.JDRouterCallback;
import com.jd.stat.security.IJDRouter;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.app.mall.bundle.jdattract.JdAttractCode;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 边缘 AI 调用器（原混淆类 {@code com.jd.stat.security.jma.feature.EdgeAiInvoker}，JDEF）。
 *
 * <p>通过 {@code IJDRouter.to("JDEdgeAI", "inputEventDataByScene")} 调用端 AI：
 * <ul>
 *   <li>sceneId = `traffic_risk`，strategyId = `traffic_risk-mnbmz`；</li>
 *   <li>payload 追加 systemCode / businessCode；</li>
 *   <li>同步等待最多 5 秒（CountDownLatch），返回结果 JSON；</li>
 *   <li>开关：`DeviceDynamicFeatureGroup.Q().y0()`（edgeAIflag）。</li>
 * </ul>
 *
 * <p>返回格式：`{"code":N}` / `{"result":...}` / "FeatureCollector"。
 */
public class EdgeAiInvoker {

    /** 同步推理回调（原内部类 FeatureGroupAdapterDelegate）。 */
    static class InferenceCallback implements JDRouterCallback {
        final AtomicReference resultRef;
        final JSONObject requestPayload;
        final CountDownLatch latch;
        final JSONObject inputParams;

        InferenceCallback(AtomicReference resultRef, JSONObject requestPayload,
                          CountDownLatch latch, JSONObject inputParams) {
            this.resultRef = resultRef;
            this.requestPayload = requestPayload;
            this.latch = latch;
            this.inputParams = inputParams;
        }

        @Override
        public void onComplete() {
            this.latch.countDown();
        }

        @Override
        public void onError(int code) {
            this.resultRef.set(new Pair(null, Integer.valueOf(code)));
            com.jd.stat.security.ErrorReportBridge.a("jma_scene_jdedge", "inputEventDataByScene",
                    "syncInference_result", buildErrorPayload(this.inputParams, code));
            this.latch.countDown();
        }

        @Override
        public void onComplete(Object result) {
            this.resultRef.set(new Pair(result, null));
            com.jd.stat.security.ErrorReportBridge.a("jma_scene_jdedge", "inputEventDataByScene",
                    "syncInference_result", buildResultPayload(this.requestPayload, result));
            this.latch.countDown();
        }
    }

    /** 参数序列化（原方法 FeatureGroupAdapterDelegate(Object)）：Map 递归转 JSON。 */
    private static Object serialize(Object obj) throws JSONException {
        if (!(obj instanceof Map)) {
            return obj.toString();
        }
        JSONObject json = new JSONObject();
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            json.put(entry.getKey().toString(), serialize(entry.getValue()));
        }
        return json.toString();
    }

    /** 结果序列化（原方法 FeatureGroupAdapter(Object)）。 */
    private static Object serializeResult(Object obj) throws Exception {
        JSONObject json = new JSONObject();
        if (!(obj instanceof Map)) {
            return obj instanceof JSONObject ? obj : obj.toString();
        }
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            json.put(entry.getKey().toString(), entry.getValue());
        }
        return json;
    }

    /** 构建错误结果（原方法 FeatureGroupAdapter(Object,int)）。 */
    private static String buildErrorPayload(Object params, int code) {
        try {
            JSONObject json = new JSONObject();
            json.put("params", serialize(params));
            json.put("error", "" + code);
            return json.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    /** 构建成功结果（原方法 FeatureGroupAdapter(Object,Object)）。 */
    private static String buildResultPayload(Object params, Object result) {
        try {
            JSONObject json = new JSONObject();
            json.put("params", serialize(params));
            json.put("result", serializeResult(result));
            return json.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    /** 同步推理（原方法 FeatureGroupAdapterDelegate(String,String,JSONObject)）。 */
    public static String FeatureGroupAdapterDelegate(String systemCode, String businessCode, JSONObject params) {
        try {
            IJDRouter router = com.jd.stat.security.JdStatGlobalContext.getIJDRouter();
            if (router == null) {
                return "FeatureCollector";
            }
            CountDownLatch latch = new CountDownLatch(1);
            AtomicReference resultRef = new AtomicReference(null);
            if (com.jd.stat.security.JdStatConfigFacade.getInstance().y0()) {
                JSONObject payload = new JSONObject(params.toString());
                payload.put(JdAttractCode.BusinessCode.BUSINESS_CODE, businessCode);
                payload.put("systemCode", systemCode);
                router.to("JDEdgeAI", "inputEventDataByScene")
                        .putString("sceneId", "traffic_risk")
                        .putString("strategyId", "traffic_risk-mnbmz")
                        .extraObject(TNConstants.METHOD_LOG_TYPE_PAYLOAD, payload)
                        .callbackListener(new InferenceCallback(resultRef, payload, latch, params))
                        .jump(null);
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JDEF",
                        "run JDEdgeAI.callJdEdgeSync. inputEventDataByScene：", payload.toString());
            }
            if (!latch.await(5000L, TimeUnit.MILLISECONDS)) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JDEF", "timeout!");
                return "FeatureCollector";
            }
            Pair pair = (Pair) resultRef.get();
            if (pair == null) {
                com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.JDEF", "get null result");
                return "FeatureCollector";
            }
            if (pair.second == null) {
                Object result = pair.first;
                if (result != null) {
                    return String.valueOf(serializeResult(result));
                }
                return "FeatureCollector";
            }
            return "{\"code\":" + pair.second + "}";
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.JDEF", error2);
            return "FeatureCollector";
        }
    }
}
