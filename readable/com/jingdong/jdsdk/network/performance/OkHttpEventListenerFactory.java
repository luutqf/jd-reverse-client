package com.jingdong.jdsdk.network.performance;

import android.text.TextUtils;
import com.android.volley.Request;
import com.android.volley.utils.UrlUtil;
import com.jd.framework.network.request.JDRequest;
import com.jingdong.jdsdk.network.toolbox.HttpConstant;
import com.jingdong.sdk.oklog.OKLog;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import java.util.Map;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.Protocol;
import okhttp3.Response;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/performance/OkHttpEventListenerFactory.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`TAG`、`metrics`、`volleyRequest`。
 *
 * <h3>成员方法（23 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>callEnd</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>callFailed</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>callStart</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>collectDataAndReport</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>connectEnd</code></td><td>4</td></tr>
 * <tr><td>6</td><td>public</td><td><code>connectFailed</code></td><td>5</td></tr>
 * <tr><td>7</td><td>public</td><td><code>connectStart</code></td><td>3</td></tr>
 * <tr><td>8</td><td>public</td><td><code>connectionAcquired</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>connectionReleased</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>dnsEnd</code></td><td>3</td></tr>
 * <tr><td>11</td><td>public</td><td><code>dnsStart</code></td><td>2</td></tr>
 * <tr><td>12</td><td>public</td><td><code>requestBodyEnd</code></td><td>2</td></tr>
 * <tr><td>13</td><td>public</td><td><code>requestBodyStart</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>requestHeadersEnd</code></td><td>2</td></tr>
 * <tr><td>15</td><td>public</td><td><code>requestHeadersStart</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>responseBodyEnd</code></td><td>2</td></tr>
 * <tr><td>17</td><td>public</td><td><code>responseBodyStart</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>responseHeadersEnd</code></td><td>2</td></tr>
 * <tr><td>19</td><td>public</td><td><code>responseHeadersStart</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>secureConnectEnd</code></td><td>2</td></tr>
 * <tr><td>21</td><td>public</td><td><code>secureConnectStart</code></td><td>1</td></tr>
 * <tr><td>22</td><td>public</td><td><code>newInstance</code></td><td>0</td></tr>
 * <tr><td>23</td><td>public</td><td><code>create</code></td><td>1</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class OkHttpEventListenerFactory implements EventListener.Factory {
    public static final String TAG = "EventListenerFactory";
    private final boolean isFromConscrypt;
    private final boolean isSSERequest;

    public class RequestEventListener extends EventListener {
        private boolean hasReportData;
        private long mConnectEnd;
        private boolean mConnectReused;
        private long mConnectStart;
        private long mDNSEnd;
        private long mDNSStart;
        private JDRequest<?> mJdRequest;
        private long mReqStartTimeStamp;
        private long mRequestSendEnd;
        private long mRequestSendStart;
        private Response mResponse;
        private long mResponseEnd;
        private long mResponseStart;
        private long mSecureHandShakeEnd;
        private long mSecureHandShakeStart;
        public Metrics metrics;
        public Request volleyRequest;

        public RequestEventListener() {
        }

        @Override // okhttp3.EventListener
        public void callEnd(Call call) {
            super.callEnd(call);
            collectDataAndReport(call.request().url().toString(), null);
            Metrics metrics = this.metrics;
            if (metrics != null) {
                metrics.callEnd = System.currentTimeMillis();
            }
        }

        @Override // okhttp3.EventListener
        public void callFailed(Call call, IOException iOException) {
            super.callFailed(call, iOException);
            collectDataAndReport(call.request().url().toString(), iOException);
            Metrics metrics = this.metrics;
            if (metrics != null) {
                metrics.callFailed = System.currentTimeMillis();
            }
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0035 A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #0 {all -> 0x003d, blocks: (B:2:0x0000, B:4:0x0016, B:5:0x001a, B:12:0x0031, B:14:0x0035, B:6:0x001d, B:8:0x0021, B:9:0x002a, B:11:0x002e), top: B:18:0x0000 }] */
        @Override // okhttp3.EventListener
        public void callStart(Call call) {
            Metrics metrics;
            Metrics metrics2;
            try {
                okhttp3.Request request = call.request();
                this.mJdRequest = (JDRequest) request.tag(JDRequest.class);
                Object objTag = request.tag();
                JDRequest<?> jDRequest = this.mJdRequest;
                if (jDRequest != null) {
                    metrics = jDRequest.getMetrics();
                } else {
                    if (!(objTag instanceof Request)) {
                        if (objTag instanceof Metrics) {
                            metrics = (Metrics) objTag;
                        } else {
                            metrics2 = this.metrics;
                            if (metrics2 != null) {
                                metrics2.eventListener = this;
                                metrics2.requestStart = System.currentTimeMillis();
                            }
                        }
                        this.mReqStartTimeStamp = System.currentTimeMillis();
                    }
                    Request request2 = (Request) objTag;
                    this.volleyRequest = request2;
                    metrics = request2.getMetrics();
                }
                this.metrics = metrics;
                metrics2 = this.metrics;
                if (metrics2 != null) {
                    metrics2.eventListener = this;
                    metrics2.requestStart = System.currentTimeMillis();
                }
            } catch (Throwable unused) {
            }
            this.mReqStartTimeStamp = System.currentTimeMillis();
        }

        /* JADX WARN: Code duplicated, block: B:31:0x0130  */
        /* JADX WARN: Code duplicated, block: B:34:0x0144  */
        /* JADX WARN: Code duplicated, block: B:36:0x0150  */
        /* JADX WARN: Code duplicated, block: B:37:0x0157  */
        /* JADX WARN: Code duplicated, block: B:40:0x015e  */
        /* JADX WARN: Code duplicated, block: B:42:0x0168  */
        /* JADX WARN: Code duplicated, block: B:44:0x0170  */
        /* JADX WARN: Code duplicated, block: B:47:0x0180  */
        /* JADX WARN: Code duplicated, block: B:50:0x0196  */
        /* JADX WARN: Code duplicated, block: B:53:0x01a4  */
        /* JADX WARN: Code duplicated, block: B:55:0x01b6  */
        /* JADX WARN: Code duplicated, block: B:56:0x01b9  */
        /* JADX WARN: Code duplicated, block: B:59:0x01cb  */
        /* JADX WARN: Code duplicated, block: B:60:0x01cd  */
        /* JADX WARN: Code duplicated, block: B:63:0x01d4  */
        /* JADX WARN: Code duplicated, block: B:68:0x01e9  */
        /* JADX WARN: Code duplicated, block: B:70:0x01f9  */
        /* JADX WARN: Code duplicated, block: B:72:0x01ff  */
        /* JADX WARN: Code duplicated, block: B:73:0x0206  */
        /* JADX WARN: Code duplicated, block: B:76:0x020c  */
        /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
        public void collectDataAndReport(String text2, IOException iOException) {
            boolean zIsFirstMainRequest;
            Response response;
            Response response2;
            HttpUrl httpUrl;
            String text22;
            Response response3;
            String text3;
            String strQueryParameter;
            List<String> listHeaders;
            String text4;
            List<String> listHeaders2;
            Map<String, String> mapForm2Map;
            List<String> listHeaders3;
            JDRequest<?> jDRequest = this.mJdRequest;
            if (jDRequest == null || jDRequest.isEnablePerfMonitor()) {
                Request request = this.volleyRequest;
                if ((request == null || request.isEnablePerfMonitor()) && !this.hasReportData) {
                    this.hasReportData = true;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (OKLog.D) {
                        OKLog.d(OkHttpEventListenerFactory.TAG, "【请求URL】 : " + text2 + "\n【请求整体时间】 : " + (jCurrentTimeMillis - this.mReqStartTimeStamp) + " 毫秒\n【Socket ReUsed】 : " + this.mConnectReused + "\n【Request Start Time】: " + this.mReqStartTimeStamp + "\n【DNS Start Time】: " + this.mDNSStart + "\n【DNS End   Time】: " + this.mDNSEnd + "\n【Connect Start Time】 : " + this.mConnectStart + "\n【SSL Start Time】: " + this.mSecureHandShakeStart + "\n【SSL End Time】: " + this.mSecureHandShakeEnd + "\n【Connect End Time】 : " + this.mConnectEnd + "\n【Sending Start Time】 : " + this.mRequestSendStart + "\n【Sending End Time】 : " + this.mRequestSendEnd + "\n【Response Start Time】 : " + this.mResponseStart + "\n【Response End Time】 : " + this.mResponseEnd + "\n【request End Time】 : " + jCurrentTimeMillis);
                    }
                    NetPerformanceReporter.Entity entity = new NetPerformanceReporter.Entity();
                    Request request2 = this.volleyRequest;
                    if (request2 == null) {
                        JDRequest<?> jDRequest2 = this.mJdRequest;
                        if (jDRequest2 != null) {
                            zIsFirstMainRequest = jDRequest2.isFirstMainRequest();
                        }
                        NetPerformanceReporter.PerformanceTiming performanceTiming = new NetPerformanceReporter.PerformanceTiming();
                        entity.timing = performanceTiming;
                        performanceTiming.requestStart = this.mReqStartTimeStamp;
                        performanceTiming.dnsStart = this.mDNSStart;
                        performanceTiming.dnsEnd = this.mDNSEnd;
                        performanceTiming.connectStart = this.mConnectStart;
                        performanceTiming.sslStart = this.mSecureHandShakeStart;
                        performanceTiming.sslEnd = this.mSecureHandShakeEnd;
                        performanceTiming.connectEnd = this.mConnectEnd;
                        performanceTiming.requestSendStart = this.mRequestSendStart;
                        performanceTiming.requestSendEnd = this.mRequestSendEnd;
                        performanceTiming.responseStart = this.mResponseStart;
                        performanceTiming.requestEnd = jCurrentTimeMillis;
                        entity.requestId = "Unknown";
                        response = this.mResponse;
                        if (response != null && response.headers(HttpConstant.HEADER_KEY_REQUEST_ID) != null) {
                            listHeaders3 = this.mResponse.headers(HttpConstant.HEADER_KEY_REQUEST_ID);
                            if (!listHeaders3.isEmpty()) {
                                entity.requestId = listHeaders3.get(0);
                            }
                        }
                        entity.traceId = "";
                        entity.traceHit = "";
                        entity.xArchVersion = "";
                        response2 = this.mResponse;
                        if (response2 != null) {
                            listHeaders = response2.headers(HttpConstant.HEADER_KEY_XLAAS);
                            if (listHeaders.isEmpty()) {
                                text4 = null;
                            } else {
                                text4 = listHeaders.get(0);
                            }
                            if (!TextUtils.isEmpty(text4)) {
                                mapForm2Map = UrlUtil.form2Map(text4);
                                if (!mapForm2Map.isEmpty()) {
                                    if (mapForm2Map.containsKey("hit")) {
                                        entity.traceHit = mapForm2Map.get("hit");
                                    }
                                    if (mapForm2Map.containsKey("id")) {
                                        entity.traceId = mapForm2Map.get("id");
                                    }
                                }
                            }
                            listHeaders2 = this.mResponse.headers(HttpConstant.HEADER_KEY_X_ARCH_VERSION);
                            if (!listHeaders2.isEmpty()) {
                                entity.xArchVersion = listHeaders2.get(0);
                            }
                        }
                        httpUrl = HttpUrl.parse(text2);
                        if (httpUrl != null) {
                            entity.host = httpUrl.host();
                            strQueryParameter = httpUrl.queryParameter("functionId");
                            if (TextUtils.isEmpty(strQueryParameter)) {
                                entity.bizKey = httpUrl.encodedPath();
                            } else {
                                entity.bizKey = strQueryParameter;
                            }
                        }
                        if (OkHttpEventListenerFactory.this.isFromConscrypt) {
                            text22 = "2";
                        } else {
                            text22 = "0";
                        }
                        entity.protocol = text22;
                        response3 = this.mResponse;
                        if (response3 != null) {
                            if (response3.code() >= 200 || this.mResponse.code() > 299) {
                                text3 = "0";
                            } else {
                                text3 = "1";
                            }
                            entity.isSuccess = text3;
                            entity.errCode = String.valueOf(this.mResponse.code());
                        } else {
                            entity.isSuccess = "0";
                            entity.errCode = "0";
                        }
                        if (iOException != null) {
                            entity.errMsg = iOException.getMessage();
                        } else {
                            entity.errMsg = "";
                        }
                        if (this.metrics != null) {
                            if (TextUtils.equals("0", entity.isSuccess) && this.metrics.sseFirstPackageEnd > 0) {
                                entity.isSuccess = "2";
                            }
                            this.metrics.networkPerformEntity = entity;
                        }
                    }
                    zIsFirstMainRequest = request2.isFirstMainRequest();
                    entity.isFirstScreen = zIsFirstMainRequest;
                    NetPerformanceReporter.PerformanceTiming performanceTiming2 = new NetPerformanceReporter.PerformanceTiming();
                    entity.timing = performanceTiming2;
                    performanceTiming2.requestStart = this.mReqStartTimeStamp;
                    performanceTiming2.dnsStart = this.mDNSStart;
                    performanceTiming2.dnsEnd = this.mDNSEnd;
                    performanceTiming2.connectStart = this.mConnectStart;
                    performanceTiming2.sslStart = this.mSecureHandShakeStart;
                    performanceTiming2.sslEnd = this.mSecureHandShakeEnd;
                    performanceTiming2.connectEnd = this.mConnectEnd;
                    performanceTiming2.requestSendStart = this.mRequestSendStart;
                    performanceTiming2.requestSendEnd = this.mRequestSendEnd;
                    performanceTiming2.responseStart = this.mResponseStart;
                    performanceTiming2.requestEnd = jCurrentTimeMillis;
                    entity.requestId = "Unknown";
                    response = this.mResponse;
                    if (response != null) {
                        listHeaders3 = this.mResponse.headers(HttpConstant.HEADER_KEY_REQUEST_ID);
                        if (!listHeaders3.isEmpty()) {
                            entity.requestId = listHeaders3.get(0);
                        }
                    }
                    entity.traceId = "";
                    entity.traceHit = "";
                    entity.xArchVersion = "";
                    response2 = this.mResponse;
                    if (response2 != null) {
                        listHeaders = response2.headers(HttpConstant.HEADER_KEY_XLAAS);
                        if (listHeaders.isEmpty()) {
                            text4 = listHeaders.get(0);
                        } else {
                            text4 = null;
                        }
                        if (!TextUtils.isEmpty(text4)) {
                            mapForm2Map = UrlUtil.form2Map(text4);
                            if (!mapForm2Map.isEmpty()) {
                                if (mapForm2Map.containsKey("hit")) {
                                    entity.traceHit = mapForm2Map.get("hit");
                                }
                                if (mapForm2Map.containsKey("id")) {
                                    entity.traceId = mapForm2Map.get("id");
                                }
                            }
                        }
                        listHeaders2 = this.mResponse.headers(HttpConstant.HEADER_KEY_X_ARCH_VERSION);
                        if (!listHeaders2.isEmpty()) {
                            entity.xArchVersion = listHeaders2.get(0);
                        }
                    }
                    httpUrl = HttpUrl.parse(text2);
                    if (httpUrl != null) {
                        entity.host = httpUrl.host();
                        strQueryParameter = httpUrl.queryParameter("functionId");
                        if (TextUtils.isEmpty(strQueryParameter)) {
                            entity.bizKey = strQueryParameter;
                        } else {
                            entity.bizKey = httpUrl.encodedPath();
                        }
                    }
                    if (OkHttpEventListenerFactory.this.isFromConscrypt) {
                        text22 = "2";
                    } else {
                        text22 = "0";
                    }
                    entity.protocol = text22;
                    response3 = this.mResponse;
                    if (response3 != null) {
                        if (response3.code() >= 200) {
                            text3 = "0";
                        } else {
                            text3 = "0";
                        }
                        entity.isSuccess = text3;
                        entity.errCode = String.valueOf(this.mResponse.code());
                    } else {
                        entity.isSuccess = "0";
                        entity.errCode = "0";
                    }
                    if (iOException != null) {
                        entity.errMsg = iOException.getMessage();
                    } else {
                        entity.errMsg = "";
                    }
                    if (this.metrics != null) {
                        if (TextUtils.equals("0", entity.isSuccess)) {
                            entity.isSuccess = "2";
                        }
                        this.metrics.networkPerformEntity = entity;
                    }
                }
            }
        }

        @Override // okhttp3.EventListener
        public void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
            super.connectEnd(call, inetSocketAddress, proxy, protocol);
            this.mConnectEnd = System.currentTimeMillis();
            Metrics metrics = this.metrics;
            if (metrics != null) {
                metrics.connectEnd = System.currentTimeMillis();
            }
        }

        @Override // okhttp3.EventListener
        public void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
            super.connectFailed(call, inetSocketAddress, proxy, protocol, iOException);
        }

        @Override // okhttp3.EventListener
        public void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
            super.connectStart(call, inetSocketAddress, proxy);
            this.mConnectStart = System.currentTimeMillis();
            Metrics metrics = this.metrics;
            if (metrics != null) {
                metrics.connectStart = System.currentTimeMillis();
            }
        }

        @Override // okhttp3.EventListener
        public void connectionAcquired(Call call, Connection connection) {
            super.connectionAcquired(call, connection);
            this.mConnectReused = true;
        }

        @Override // okhttp3.EventListener
        public void connectionReleased(Call call, Connection connection) {
            super.connectionReleased(call, connection);
        }

        @Override // okhttp3.EventListener
        public void dnsEnd(Call call, String text2, List<InetAddress> list) {
            super.dnsEnd(call, text2, list);
            this.mDNSEnd = System.currentTimeMillis();
            Metrics metrics = this.metrics;
            if (metrics != null) {
                metrics.dnsEnd = System.currentTimeMillis();
            }
        }

        @Override // okhttp3.EventListener
        public void dnsStart(Call call, String text2) {
            super.dnsStart(call, text2);
            this.mDNSStart = System.currentTimeMillis();
            Metrics metrics = this.metrics;
            if (metrics != null) {
                metrics.dnsStart = System.currentTimeMillis();
            }
        }

        @Override // okhttp3.EventListener
        public void requestBodyEnd(Call call, long value) {
            super.requestBodyEnd(call, value);
            this.mRequestSendEnd = System.currentTimeMillis();
            Metrics metrics = this.metrics;
            if (metrics != null) {
                metrics.requestBodyEnd = System.currentTimeMillis();
            }
        }

        @Override // okhttp3.EventListener
        public void requestBodyStart(Call call) {
            super.requestBodyStart(call);
            Metrics metrics = this.metrics;
            if (metrics != null) {
                metrics.requestBodyStart = System.currentTimeMillis();
            }
        }

        @Override // okhttp3.EventListener
        public void requestHeadersEnd(Call call, okhttp3.Request request) {
            super.requestHeadersEnd(call, request);
            Metrics metrics = this.metrics;
            if (metrics != null) {
                metrics.requestHeadersEnd = System.currentTimeMillis();
            }
        }

        @Override // okhttp3.EventListener
        public void requestHeadersStart(Call call) {
            super.requestHeadersStart(call);
            this.mRequestSendStart = System.currentTimeMillis();
            Metrics metrics = this.metrics;
            if (metrics != null) {
                metrics.requestHeadersStart = System.currentTimeMillis();
            }
        }

        @Override // okhttp3.EventListener
        public void responseBodyEnd(Call call, long value) {
            super.responseBodyEnd(call, value);
            this.mResponseEnd = System.currentTimeMillis();
            Metrics metrics = this.metrics;
            if (metrics != null) {
                metrics.responseBodyEnd = System.currentTimeMillis();
            }
        }

        @Override // okhttp3.EventListener
        public void responseBodyStart(Call call) {
            super.responseBodyStart(call);
            Metrics metrics = this.metrics;
            if (metrics != null) {
                metrics.responseBodyStart = System.currentTimeMillis();
            }
        }

        @Override // okhttp3.EventListener
        public void responseHeadersEnd(Call call, Response response) {
            super.responseHeadersEnd(call, response);
            this.mResponse = response;
            Metrics metrics = this.metrics;
            if (metrics != null) {
                metrics.responseHeadersEnd = System.currentTimeMillis();
                this.metrics.contentEncoding = response.header("Content-Encoding");
            }
        }

        @Override // okhttp3.EventListener
        public void responseHeadersStart(Call call) {
            super.responseHeadersStart(call);
            this.mResponseStart = System.currentTimeMillis();
            Metrics metrics = this.metrics;
            if (metrics != null) {
                metrics.responseHeadersStart = System.currentTimeMillis();
            }
        }

        @Override // okhttp3.EventListener
        public void secureConnectEnd(Call call, Handshake handshake) {
            super.secureConnectEnd(call, handshake);
            this.mSecureHandShakeEnd = System.currentTimeMillis();
            Metrics metrics = this.metrics;
            if (metrics != null) {
                metrics.secureConnectEnd = System.currentTimeMillis();
            }
        }

        @Override // okhttp3.EventListener
        public void secureConnectStart(Call call) {
            super.secureConnectStart(call);
            this.mSecureHandShakeStart = System.currentTimeMillis();
            Metrics metrics = this.metrics;
            if (metrics != null) {
                metrics.secureConnectStart = System.currentTimeMillis();
            }
        }
    }

    public OkHttpEventListenerFactory() {
        this(false);
    }

    public static EventListener.Factory newInstance() {
        return new OkHttpEventListenerFactory(false);
    }

    @Override // okhttp3.EventListener.Factory
    public EventListener create(Call call) {
        return new RequestEventListener();
    }

    public OkHttpEventListenerFactory(boolean flag) {
        this(flag, false);
    }

    public OkHttpEventListenerFactory(boolean flag, boolean flag12) {
        this.isFromConscrypt = flag;
        this.isSSERequest = flag12;
    }
}
