package com.jingdong.jdsdk.network.performance;

import com.jd.framework.json.JDJSONObject;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/performance/Metrics.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`bizProcessEnd`、`callEnd`、`callFailed`、`connectEnd`、`connectFailed`、`connectStart`、`connectionAcquired`、`contentEncoding`、`deliverResponseEnd`、`dnsEnd`、`dnsStart`、`downGradeType`。
 *
 * <h3>成员方法（9 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>dumpSelf</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getBusinessProcessTime</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getCompleteTime</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getConnectionTime</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getFirstPackageTime</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getQueueTime</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getRequestBodyTime</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getTotalTime</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>reset</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class Metrics {
    public long bizProcessEnd;
    public long callEnd;
    public long callFailed;
    public long connectEnd;
    public long connectFailed;
    public long connectStart;
    public long connectionAcquired;
    public String contentEncoding;
    public long deliverResponseEnd;
    public long dnsEnd;
    public long dnsStart;
    public DownGradeType downGradeType;
    public OkHttpEventListenerFactory.RequestEventListener eventListener;
    public boolean isRetry;
    public NetPerformanceReporter.Entity networkPerformEntity;
    public long parseResponseDataEnd;
    public long parseResponseDataStart;
    public int protocol;
    public long requestBodyEnd;
    public long requestBodyStart;
    public long requestHeadersEnd;
    public long requestHeadersStart;
    public long requestStart;
    public long responseBodyEnd;
    public long responseBodyStart;
    public long responseHeadersEnd;
    public long responseHeadersStart;
    public long secureConnectEnd;
    public long secureConnectStart;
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
    public int ssePackageCount;
    public long sseSecondBizProcessEnd;
    public long sseSecondCallbackEnd;
    public long sseSecondPackageEnd;
    public long sseThirdBizProcessEnd;
    public long sseThirdCallbackEnd;
    public long sseThirdPackageEnd;
    public long startDispatchTime;
    public long startQueueTime;
    public long startWrapRequestTime;

    public enum DownGradeType {
        TYPE_LOCAL_DNS,
        TYPE_HTTP_DNS,
        TYPE_EQUIVALENT_DOMAIN,
        TYPE_SOA
    }

    public String dumpSelf() {
        JDJSONObject jDJSONObject = new JDJSONObject();
        jDJSONObject.put("QueueTime", (Object) Long.valueOf(getQueueTime()));
        jDJSONObject.put("ConnectionTime", (Object) Long.valueOf(getConnectionTime()));
        jDJSONObject.put("FirstPackageTime", (Object) Long.valueOf(getFirstPackageTime()));
        jDJSONObject.put("RequestBodyTime", (Object) Long.valueOf(getRequestBodyTime()));
        jDJSONObject.put("TotalTime", (Object) Long.valueOf(getTotalTime()));
        jDJSONObject.put("BusinessProcessTime", (Object) Long.valueOf(getBusinessProcessTime()));
        jDJSONObject.put("CompleteTime", (Object) Long.valueOf(getCompleteTime()));
        return jDJSONObject.toJSONString();
    }

    public long getBusinessProcessTime() {
        long value = this.bizProcessEnd;
        if (value > 0) {
            long value12 = this.deliverResponseEnd;
            if (value12 > 0) {
                return value - value12;
            }
        }
        return 0L;
    }

    public long getCompleteTime() {
        long value = this.bizProcessEnd;
        return value > 0 ? value - this.startDispatchTime : getTotalTime();
    }

    public long getConnectionTime() {
        long value = this.connectionAcquired;
        if (value <= 0) {
            value = this.connectEnd;
        }
        return value - this.requestStart;
    }

    public long getFirstPackageTime() {
        long value = this.connectionAcquired;
        if (value <= 0) {
            value = this.connectEnd;
        }
        return this.responseHeadersStart - value;
    }

    public long getQueueTime() {
        return this.requestStart - this.startDispatchTime;
    }

    public long getRequestBodyTime() {
        return this.callEnd - this.responseHeadersStart;
    }

    public long getTotalTime() {
        return this.deliverResponseEnd - this.startDispatchTime;
    }

    public void reset() {
        this.startDispatchTime = 0L;
        this.startWrapRequestTime = 0L;
        this.startQueueTime = 0L;
        this.requestStart = 0L;
        this.dnsStart = 0L;
        this.dnsEnd = 0L;
        this.connectStart = 0L;
        this.connectEnd = 0L;
        this.connectFailed = 0L;
        this.connectionAcquired = 0L;
        this.secureConnectStart = 0L;
        this.secureConnectEnd = 0L;
        this.requestHeadersStart = 0L;
        this.requestHeadersEnd = 0L;
        this.requestBodyStart = 0L;
        this.requestBodyEnd = 0L;
        this.responseHeadersStart = 0L;
        this.responseHeadersEnd = 0L;
        this.responseBodyStart = 0L;
        this.responseBodyEnd = 0L;
        this.callEnd = 0L;
        this.callFailed = 0L;
        this.deliverResponseEnd = 0L;
        this.bizProcessEnd = 0L;
        this.parseResponseDataStart = 0L;
        this.parseResponseDataEnd = 0L;
        this.networkPerformEntity = null;
        this.sseFirstPackageEnd = 0L;
        this.sseFirstCallbackEnd = 0L;
        this.sseFirstBizProcessEnd = 0L;
        this.sseSecondPackageEnd = 0L;
        this.sseSecondCallbackEnd = 0L;
        this.sseSecondBizProcessEnd = 0L;
        this.sseThirdPackageEnd = 0L;
        this.sseThirdCallbackEnd = 0L;
        this.sseThirdBizProcessEnd = 0L;
        this.sseFourthPackageEnd = 0L;
        this.sseFourthCallbackEnd = 0L;
        this.sseFourthBizProcessEnd = 0L;
        this.sseFifthPackageEnd = 0L;
        this.sseFifthCallbackEnd = 0L;
        this.sseFifthBizProcessEnd = 0L;
        this.ssePackageCount = 0;
        this.sseEnd = 0L;
        this.contentEncoding = "";
    }
}
