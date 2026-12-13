package com.jingdong.jdsdk.network.performance;

import android.text.TextUtils;
import com.jd.framework.json.JDJSONObject;
import com.jd.lib.ttt.topnavi.p004utils.TraceMonitorHelper;
import com.jingdong.jdsdk.network.JDHttpTookit;
import com.jingdong.jdsdk.network.config.RuntimeConfigHelper;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.sdk.oklog.OKLog;
import je0.r;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/performance/NetPerformanceReporter.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`bizKey`、`errCode`、`errMsg`、`host`、`isFirstScreen`、`isSuccess`、`nqe`、`protocol`、`requestId`、`timing`、`traceHit`、`traceId`。
 *
 * <h3>成员方法（4 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getTimingStr</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>isSlowRequest</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>reportDownloadPerfData</code></td><td>4</td></tr>
 * <tr><td>4</td><td>public</td><td><code>reportPerformanceData</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class NetPerformanceReporter {

    public static class Entity {
        public String bizKey;
        public String errCode;
        public String errMsg;
        public String host;
        public boolean isFirstScreen;
        public String isSuccess;
        public String nqe;
        public String protocol;
        public String requestId;
        public PerformanceTiming timing;
        public String traceHit;
        public String traceId;
        public String xArchVersion;

        public String getTimingStr() {
            if (this.timing == null) {
                return "";
            }
            JDJSONObject jDJSONObject = new JDJSONObject();
            jDJSONObject.put("requestStart", (Object) Long.valueOf(this.timing.requestStart));
            jDJSONObject.put("callStartTime", (Object) Long.valueOf(this.timing.startDispatchTime));
            jDJSONObject.put("startWrapRequestTime", (Object) Long.valueOf(this.timing.startWrapRequestTime));
            jDJSONObject.put("startQueueTime", (Object) Long.valueOf(this.timing.startQueueTime));
            jDJSONObject.put("callSendRequestTime", (Object) Long.valueOf(this.timing.requestStart));
            jDJSONObject.put("dnsStart", (Object) Long.valueOf(this.timing.dnsStart));
            jDJSONObject.put("dnsEnd", (Object) Long.valueOf(this.timing.dnsEnd));
            jDJSONObject.put("connectStart", (Object) Long.valueOf(this.timing.connectStart));
            jDJSONObject.put("sslStart", (Object) Long.valueOf(this.timing.sslStart));
            jDJSONObject.put("sslEnd", (Object) Long.valueOf(this.timing.sslEnd));
            jDJSONObject.put("connectEnd", (Object) Long.valueOf(this.timing.connectEnd));
            jDJSONObject.put("requestSendStart", (Object) Long.valueOf(this.timing.requestSendStart));
            jDJSONObject.put("requestSendEnd", (Object) Long.valueOf(this.timing.requestSendEnd));
            jDJSONObject.put("responseStart", (Object) Long.valueOf(this.timing.responseStart));
            jDJSONObject.put(TraceMonitorHelper.POINT_ON_REQUEST, (Object) Long.valueOf(this.timing.requestEnd));
            jDJSONObject.put("callbackEndTime", (Object) Long.valueOf(this.timing.deliverResponseEnd));
            jDJSONObject.put("bizProcessEnd", (Object) Long.valueOf(this.timing.bizProcessEnd));
            jDJSONObject.put("parseResponseDataStart", (Object) Long.valueOf(this.timing.parseResponseDataStart));
            jDJSONObject.put("parseResponseDataEnd", (Object) Long.valueOf(this.timing.parseResponseDataEnd));
            jDJSONObject.put("sseFirstPackageEnd", (Object) Long.valueOf(this.timing.sseFirstPackageEnd));
            jDJSONObject.put("sseFirstCallbackEnd", (Object) Long.valueOf(this.timing.sseFirstCallbackEnd));
            jDJSONObject.put("sseFirstBizProcessEnd", (Object) Long.valueOf(this.timing.sseFirstBizProcessEnd));
            jDJSONObject.put("sseSecondPackageEnd", (Object) Long.valueOf(this.timing.sseSecondPackageEnd));
            jDJSONObject.put("sseSecondCallbackEnd", (Object) Long.valueOf(this.timing.sseSecondCallbackEnd));
            jDJSONObject.put("sseSecondBizProcessEnd", (Object) Long.valueOf(this.timing.sseSecondBizProcessEnd));
            jDJSONObject.put("sseThirdPackageEnd", (Object) Long.valueOf(this.timing.sseThirdPackageEnd));
            jDJSONObject.put("sseThirdCallbackEnd", (Object) Long.valueOf(this.timing.sseThirdCallbackEnd));
            jDJSONObject.put("sseThirdBizProcessEnd", (Object) Long.valueOf(this.timing.sseThirdBizProcessEnd));
            jDJSONObject.put("sseFourthPackageEnd", (Object) Long.valueOf(this.timing.sseFourthPackageEnd));
            jDJSONObject.put("sseFourthCallbackEnd", (Object) Long.valueOf(this.timing.sseFourthCallbackEnd));
            jDJSONObject.put("sseFourthBizProcessEnd", (Object) Long.valueOf(this.timing.sseFourthBizProcessEnd));
            jDJSONObject.put("sseFifthPackageEnd", (Object) Long.valueOf(this.timing.sseFifthPackageEnd));
            jDJSONObject.put("sseFifthCallbackEnd", (Object) Long.valueOf(this.timing.sseFifthCallbackEnd));
            jDJSONObject.put("sseFifthBizProcessEnd", (Object) Long.valueOf(this.timing.sseFifthBizProcessEnd));
            jDJSONObject.put("sseEnd", (Object) Long.valueOf(this.timing.sseEnd));
            jDJSONObject.put("contentEncoding", (Object) this.timing.contentEncoding);
            return jDJSONObject.toString();
        }

        public boolean isSlowRequest() {
            PerformanceTiming performanceTiming;
            int slowRequestThreshold = RuntimeConfigHelper.getSlowRequestThreshold();
            return slowRequestThreshold > 0 && (performanceTiming = this.timing) != null && performanceTiming.total > ((long) slowRequestThreshold) * 1000;
        }
    }

    public static class PerformanceTiming {
        public long bizProcessEnd;
        public long connectEnd;
        public long connectStart;
        public long connectTime;
        public String contentEncoding;
        public long deliverResponseEnd;
        public long dnsEnd;
        public long dnsLookTime;
        public long dnsStart;
        public long firstPackageTime;
        public long parseResponseDataEnd;
        public long parseResponseDataStart;
        public long requestBodyTime;
        public long requestEnd;
        public long requestSendEnd;
        public long requestSendStart;
        public long requestStart;
        public long responseStart;
        public long sseEnd;
        public long sseFifthBizProcessEnd;
        public long sseFifthCallbackEnd;
        public long sseFifthPackageEnd;
        public long sseFirstBizProcessEnd;
        public long sseFirstCallbackEnd;
        public long sseFirstPackageEnd;
        public long sseFourthBizProcessEnd;
        public long sseFourthCallbackEnd;
        public long sseFourthPackageEnd;
        public long sseSecondBizProcessEnd;
        public long sseSecondCallbackEnd;
        public long sseSecondPackageEnd;
        public long sseThirdBizProcessEnd;
        public long sseThirdCallbackEnd;
        public long sseThirdPackageEnd;
        public long sslEnd;
        public long sslHandshake;
        public long sslStart;
        public long startDispatchTime;
        public long startQueueTime;
        public long startWrapRequestTime;
        public long total;
    }

    public static void reportDownloadPerfData(boolean flag, String text2, HttpResponse httpResponse, HttpError httpError) {
        try {
            JDHttpTookit.getEngine().getPerformanceReporter().reportDownloadPerfData(r.a(flag, text2, null, null, httpResponse, httpError));
        } catch (Throwable unused) {
        }
    }

    public static void reportPerformanceData(Metrics metrics) {
        Entity entity;
        if (JDHttpTookit.getEngine().getPerformanceReporter() == null || metrics == null) {
            return;
        }
        Entity entity2 = metrics.networkPerformEntity;
        if (entity2 == null) {
            if (OKLog.D) {
                OKLog.w("NetPerformanceReporter.Entity 性能数据缺失...", new Object[0]);
                return;
            }
            return;
        }
        if (TextUtils.equals(entity2.isSuccess, "1")) {
            PerformanceTiming performanceTiming = entity2.timing;
            if (performanceTiming != null) {
                performanceTiming.startDispatchTime = metrics.startDispatchTime;
                performanceTiming.startWrapRequestTime = metrics.startWrapRequestTime;
                performanceTiming.startQueueTime = metrics.startQueueTime;
                long value = metrics.deliverResponseEnd;
                performanceTiming.deliverResponseEnd = value;
                performanceTiming.bizProcessEnd = metrics.bizProcessEnd;
                performanceTiming.parseResponseDataStart = metrics.parseResponseDataStart;
                performanceTiming.parseResponseDataEnd = metrics.parseResponseDataEnd;
                performanceTiming.sseFirstPackageEnd = metrics.sseFirstPackageEnd;
                performanceTiming.sseFirstCallbackEnd = metrics.sseFirstCallbackEnd;
                performanceTiming.sseFirstBizProcessEnd = metrics.sseFirstBizProcessEnd;
                performanceTiming.sseSecondPackageEnd = metrics.sseSecondPackageEnd;
                performanceTiming.sseSecondCallbackEnd = metrics.sseSecondCallbackEnd;
                performanceTiming.sseSecondBizProcessEnd = metrics.sseSecondBizProcessEnd;
                performanceTiming.sseThirdPackageEnd = metrics.sseThirdPackageEnd;
                performanceTiming.sseThirdCallbackEnd = metrics.sseThirdCallbackEnd;
                performanceTiming.sseThirdBizProcessEnd = metrics.sseThirdBizProcessEnd;
                performanceTiming.sseFourthPackageEnd = metrics.sseFourthPackageEnd;
                performanceTiming.sseFourthCallbackEnd = metrics.sseFourthCallbackEnd;
                performanceTiming.sseFourthBizProcessEnd = metrics.sseFourthBizProcessEnd;
                performanceTiming.sseFifthPackageEnd = metrics.sseFifthPackageEnd;
                performanceTiming.sseFifthCallbackEnd = metrics.sseFifthCallbackEnd;
                performanceTiming.sseFifthBizProcessEnd = metrics.sseFifthBizProcessEnd;
                performanceTiming.sseEnd = metrics.sseEnd;
                performanceTiming.contentEncoding = metrics.contentEncoding;
                long value12 = value - performanceTiming.requestStart;
                long value13 = performanceTiming.connectEnd;
                long value14 = performanceTiming.connectStart;
                long value15 = performanceTiming.sslEnd;
                long value16 = performanceTiming.sslStart;
                long value17 = ((value13 - value14) + value15) - value16;
                performanceTiming.total = value12;
                entity = entity2;
                performanceTiming.dnsLookTime = performanceTiming.dnsEnd - performanceTiming.dnsStart;
                performanceTiming.connectTime = value13 - value14;
                performanceTiming.sslHandshake = value15 - value16;
                long value18 = performanceTiming.responseStart;
                performanceTiming.firstPackageTime = value18 - performanceTiming.requestSendEnd;
                performanceTiming.requestBodyTime = performanceTiming.requestEnd - value18;
                if (JDHttpTookit.getEngine().getWeakNetworkDetector() != null) {
                    JDHttpTookit.getEngine().getWeakNetworkDetector().l(value12, value17, System.currentTimeMillis());
                }
                entity2 = entity;
            }
        } else {
            entity = entity2;
            if (JDHttpTookit.getEngine().getWeakNetworkDetector() != null) {
                entity2 = entity;
                JDHttpTookit.getEngine().getWeakNetworkDetector().k(!TextUtils.isEmpty(entity2.errMsg) ? new Exception(entity2.errMsg) : new Exception("unknown exception occured"), System.currentTimeMillis());
            } else {
                entity2 = entity;
            }
        }
        entity2.nqe = JDHttpTookit.getEngine().getWeakNetworkDetector() != null ? JDHttpTookit.getEngine().getWeakNetworkDetector().i() : "Unknown";
        JDHttpTookit.getEngine().getPerformanceReporter().reportPerformanceData(entity2);
    }
}
