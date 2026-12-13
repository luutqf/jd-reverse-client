package com.jingdong.jdsdk.network.performance;

import com.jingdong.jdsdk.network.JDHttpTookit;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/performance/BaseEventListenerFactory.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`TAG`、`metrics`。
 *
 * <h3>成员方法（23 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>networkQualityDetect</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>callEnd</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>callFailed</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>callStart</code></td><td>1</td></tr>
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
public class BaseEventListenerFactory implements EventListener.Factory {
    public static final String TAG = "DownloadEventListener";

    public static class RequestEventListener extends EventListener {
        private long mConnectEnd;
        private long mConnectStart;
        private long mReqStartTimeStamp;
        private long mSecureHandShakeEnd;
        private long mSecureHandShakeStart;
        public Metrics metrics;

        private void networkQualityDetect(boolean flag, Exception exc) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!flag) {
                if (JDHttpTookit.getEngine().getWeakNetworkDetector() != null) {
                    JDHttpTookit.getEngine().getWeakNetworkDetector().k(exc, System.currentTimeMillis());
                }
            } else {
                long value = jCurrentTimeMillis - this.mReqStartTimeStamp;
                long value12 = ((this.mConnectEnd - this.mConnectStart) + this.mSecureHandShakeEnd) - this.mSecureHandShakeStart;
                if (JDHttpTookit.getEngine().getWeakNetworkDetector() != null) {
                    JDHttpTookit.getEngine().getWeakNetworkDetector().l(value, value12, System.currentTimeMillis());
                }
            }
        }

        @Override // okhttp3.EventListener
        public void callEnd(Call call) {
            super.callEnd(call);
            Metrics metrics = this.metrics;
            if (metrics != null) {
                metrics.callEnd = System.currentTimeMillis();
            }
            networkQualityDetect(true, null);
        }

        @Override // okhttp3.EventListener
        public void callFailed(Call call, IOException iOException) {
            super.callFailed(call, iOException);
            Metrics metrics = this.metrics;
            if (metrics != null) {
                metrics.callFailed = System.currentTimeMillis();
            }
            networkQualityDetect(false, iOException);
        }

        @Override // okhttp3.EventListener
        public void callStart(Call call) {
            super.callStart(call);
            Request request = call.request();
            if (request.tag() != null && (request.tag() instanceof Metrics)) {
                Metrics metrics = (Metrics) request.tag();
                this.metrics = metrics;
                metrics.reset();
            }
            Metrics metrics2 = this.metrics;
            if (metrics2 != null) {
                metrics2.requestStart = System.currentTimeMillis();
            }
            this.mReqStartTimeStamp = System.currentTimeMillis();
        }

        @Override // okhttp3.EventListener
        public void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
            super.connectEnd(call, inetSocketAddress, proxy, protocol);
            Metrics metrics = this.metrics;
            if (metrics != null) {
                metrics.connectEnd = System.currentTimeMillis();
            }
            this.mConnectEnd = System.currentTimeMillis();
        }

        @Override // okhttp3.EventListener
        public void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
            super.connectFailed(call, inetSocketAddress, proxy, protocol, iOException);
            Metrics metrics = this.metrics;
            if (metrics != null) {
                metrics.connectFailed = System.currentTimeMillis();
            }
        }

        @Override // okhttp3.EventListener
        public void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
            super.connectStart(call, inetSocketAddress, proxy);
            Metrics metrics = this.metrics;
            if (metrics != null) {
                metrics.connectStart = System.currentTimeMillis();
            }
            this.mConnectStart = System.currentTimeMillis();
        }

        @Override // okhttp3.EventListener
        public void connectionAcquired(Call call, Connection connection) {
            super.connectionAcquired(call, connection);
            Metrics metrics = this.metrics;
            if (metrics != null) {
                metrics.connectionAcquired = System.currentTimeMillis();
            }
        }

        @Override // okhttp3.EventListener
        public void connectionReleased(Call call, Connection connection) {
            super.connectionReleased(call, connection);
        }

        @Override // okhttp3.EventListener
        public void dnsEnd(Call call, String text, List<InetAddress> list) {
            super.dnsEnd(call, text, list);
            Metrics metrics = this.metrics;
            if (metrics != null) {
                metrics.dnsEnd = System.currentTimeMillis();
            }
        }

        @Override // okhttp3.EventListener
        public void dnsStart(Call call, String text) {
            super.dnsStart(call, text);
            Metrics metrics = this.metrics;
            if (metrics != null) {
                metrics.dnsStart = System.currentTimeMillis();
            }
        }

        @Override // okhttp3.EventListener
        public void requestBodyEnd(Call call, long value) {
            super.requestBodyEnd(call, value);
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
        public void requestHeadersEnd(Call call, Request request) {
            super.requestHeadersEnd(call, request);
            Metrics metrics = this.metrics;
            if (metrics != null) {
                metrics.requestHeadersEnd = System.currentTimeMillis();
            }
        }

        @Override // okhttp3.EventListener
        public void requestHeadersStart(Call call) {
            super.requestHeadersStart(call);
            Metrics metrics = this.metrics;
            if (metrics != null) {
                metrics.requestHeadersStart = System.currentTimeMillis();
            }
        }

        @Override // okhttp3.EventListener
        public void responseBodyEnd(Call call, long value) {
            super.responseBodyEnd(call, value);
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
            Metrics metrics = this.metrics;
            if (metrics != null) {
                metrics.responseHeadersEnd = System.currentTimeMillis();
                this.metrics.contentEncoding = response.header("Content-Encoding");
            }
        }

        @Override // okhttp3.EventListener
        public void responseHeadersStart(Call call) {
            super.responseHeadersStart(call);
            Metrics metrics = this.metrics;
            if (metrics != null) {
                metrics.responseHeadersStart = System.currentTimeMillis();
            }
        }

        @Override // okhttp3.EventListener
        public void secureConnectEnd(Call call, Handshake handshake) {
            super.secureConnectEnd(call, handshake);
            Metrics metrics = this.metrics;
            if (metrics != null) {
                metrics.secureConnectEnd = System.currentTimeMillis();
            }
            this.mSecureHandShakeEnd = System.currentTimeMillis();
        }

        @Override // okhttp3.EventListener
        public void secureConnectStart(Call call) {
            super.secureConnectStart(call);
            Metrics metrics = this.metrics;
            if (metrics != null) {
                metrics.secureConnectStart = System.currentTimeMillis();
            }
            this.mSecureHandShakeStart = System.currentTimeMillis();
        }
    }

    public static EventListener.Factory newInstance() {
        return new BaseEventListenerFactory();
    }

    @Override // okhttp3.EventListener.Factory
    public EventListener create(Call call) {
        return new RequestEventListener();
    }
}
