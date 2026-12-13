package com.jingdong.common.network;

import android.text.TextUtils;
import com.jd.lib.productdetail.core.engine.ProductDetailEngine;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;

/**
 * VIP 请求耗时监听工厂（原混淆类
 * {@code com.jingdong.common.network.VIPRequestEventListenerFactory}，189 行）。
 *
 * <p>为 OkHttp 挂载 EventListener，统计 VIP 接口的 RTT 与响应体大小：
 * <ul>
 *   <li>VIP 白名单：search / productDetail / cart / currentOrder；</li>
 *   <li>{@code callStart}：URL query 取 functionId，命中才计时；</li>
 *   <li>{@code callEnd}：rtt = now - startTime；</li>
 *   <li>{@code responseBodyEnd}：rawSize = 响应体字节数；</li>
 *   <li>其余 OkHttp 事件透传；newInstance() 返回工厂，create() 创建监听器。</li>
 * </ul>
 *
 * <p>用途：VIP 网络质量监控（RTT/流量异常检测）。
 */
public class VIPRequestEventListenerFactory implements EventListener.Factory {
    /** VIP 接口白名单（原 VIPFunctionIdList）。 */
    public static ArrayList<String> VIPFunctionIdList = new ArrayList<>(Arrays.asList("search", ProductDetailEngine.FUNCTION_ID, "cart", "currentOrder"));

    /* 单请求监听器：记录 functionId / rtt / rawSize。 */
    public class RequestEventListener extends EventListener {
        private String functionId;
        private long rawSize;
        private int rtt;
        private long startTime = 0;

        public RequestEventListener() {
        }

        @Override // okhttp3.EventListener
        public void callEnd(Call call) {
            super.callEnd(call);
            if (this.startTime > 0) {
                this.rtt = (int) (System.currentTimeMillis() - this.startTime);
            }
        }

        @Override // okhttp3.EventListener
        public void callFailed(Call call, IOException iOException) {
            super.callFailed(call, iOException);
        }

        @Override // okhttp3.EventListener
        public void callStart(Call call) {
            super.callStart(call);
            String strQueryParameter = call.request().url().queryParameter("functionId");
            this.functionId = strQueryParameter;
            if (TextUtils.isEmpty(strQueryParameter) || !VIPRequestEventListenerFactory.VIPFunctionIdList.contains(this.functionId)) {
                return;
            }
            this.startTime = System.currentTimeMillis();
        }

        @Override // okhttp3.EventListener
        public void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
            super.connectEnd(call, inetSocketAddress, proxy, protocol);
        }

        @Override // okhttp3.EventListener
        public void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
            super.connectFailed(call, inetSocketAddress, proxy, protocol, iOException);
        }

        @Override // okhttp3.EventListener
        public void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
            super.connectStart(call, inetSocketAddress, proxy);
        }

        @Override // okhttp3.EventListener
        public void connectionAcquired(Call call, Connection connection) {
            super.connectionAcquired(call, connection);
        }

        @Override // okhttp3.EventListener
        public void connectionReleased(Call call, Connection connection) {
            super.connectionReleased(call, connection);
        }

        @Override // okhttp3.EventListener
        public void dnsEnd(Call call, String text2, List<InetAddress> list) {
            super.dnsEnd(call, text2, list);
        }

        @Override // okhttp3.EventListener
        public void dnsStart(Call call, String text2) {
            super.dnsStart(call, text2);
        }

        @Override // okhttp3.EventListener
        public void requestBodyEnd(Call call, long value) {
            super.requestBodyEnd(call, value);
        }

        @Override // okhttp3.EventListener
        public void requestBodyStart(Call call) {
            super.requestBodyStart(call);
        }

        @Override // okhttp3.EventListener
        public void requestHeadersEnd(Call call, Request request) {
            super.requestHeadersEnd(call, request);
        }

        @Override // okhttp3.EventListener
        public void requestHeadersStart(Call call) {
            super.requestHeadersStart(call);
        }

        @Override // okhttp3.EventListener
        public void responseBodyEnd(Call call, long value) {
            super.responseBodyEnd(call, value);
            if (this.startTime > 0) {
                this.rawSize = value;
            }
        }

        @Override // okhttp3.EventListener
        public void responseBodyStart(Call call) {
            super.responseBodyStart(call);
        }

        @Override // okhttp3.EventListener
        public void responseHeadersEnd(Call call, Response response) {
            super.responseHeadersEnd(call, response);
        }

        @Override // okhttp3.EventListener
        public void responseHeadersStart(Call call) {
            super.responseHeadersStart(call);
        }

        @Override // okhttp3.EventListener
        public void secureConnectEnd(Call call, Handshake handshake) {
            super.secureConnectEnd(call, handshake);
        }

        @Override // okhttp3.EventListener
        public void secureConnectStart(Call call) {
            super.secureConnectStart(call);
        }
    }

    public static EventListener.Factory newInstance() {
        return new VIPRequestEventListenerFactory();
    }

    @Override // okhttp3.EventListener.Factory
    public EventListener create(Call call) {
        return new RequestEventListener();
    }
}
