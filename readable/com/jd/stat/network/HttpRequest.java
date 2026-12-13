package com.jd.stat.network;

import android.text.TextUtils;
import com.jingdong.sdk.baseinfo.BaseInfo;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLException;

/**
 * JD Stat 网络请求（原混淆类 {@code com.jd.stat.network.c}，495 行，完整版）。
 *
 * <p>基于 {@link HttpURLConnection} 的轻量请求器：
 * <ul>
 *   <li>支持 GET / POST（{@link #getRequest3()}：0=POST，1=GET）；</li>
 *   <li>Cookie（{@link #getID(String,String)} → Cookie 头）与自定义头（{@link #getRequest4()}）；</li>
 *   <li>超时默认 9000ms（HMS ConnectionResult.NETWORK_ERROR）；</li>
 *   <li>重试：{@link #getRetry()} 最大次数（默认 1），失败由 {@link RetryPolicy#a} 判断；</li>
 *   <li>HTTPS 失败可降级 HTTP（{@link #f} 允许且 URL 以 https:// 开头）；</li>
 *   <li>错峰：{@link #getID(long)} 毫秒 stagger（上限 30000）；</li>
 *   <li>取消：{@link #isGet()} 原子标记，请求中检查；</li>
 *   <li>回调：{@link #getID(ResponseListener)} → onResponse/onError；</li>
 *   <li>异步：{@link #getThread()} 提交线程池并登记到全局弱引用表 {@link #RUNNING}。</li>
 * </ul>
 *
 * <p>错误码：-1001 超时、-1002 后台禁止、-1003 业务错误、-1004 网络不可用、
 * -1006 未知异常、{@link ExceptionEnum#SSLEXCEPTION} SSL 异常、{@link ExceptionEnum#CANCELLED} 取消。
 *
 * <p>可读化说明：原字段 field24688…field24703、方法 a~o 已语义化。
 */
public class HttpRequest implements Runnable {

    /** 运行中请求（key → WeakReference）（原 field24688）。 */
    private static final Map<Object, WeakReference<HttpRequest>> RUNNING =
            Collections.synchronizedMap(new WeakHashMap<>());

    /** 线程池 Future（原 field24689）。 */
    private Future<?> future;

    /** 已尝试次数（原 field24690）。 */
    private int attemptCount;

    /** 最大重试次数（原 field24691，默认 1）。 */
    private int maxRetry = 1;

    /** 请求方法（0=POST，1=GET）（原 field24692）。 */
    private int method;

    /** URL（原 field24693）。 */
    private String url;

    /** 是否允许 HTTPS→HTTP 降级（原 field24694）。 */
    private boolean allowDowngrade;

    /** 取消标记（原 field24695）。 */
    private final AtomicBoolean cancelled = new AtomicBoolean();

    /** 超时（原 field24696，默认 9000ms）。 */
    private int timeout = 9000;

    /** 响应监听（原 field24697）。 */
    private ResponseListener listener;

    /** 请求 ID（原 field24698）。 */
    private Object requestId;

    /** 同步模式（失败抛异常）（原 field24699）。 */
    private boolean syncMode = false;

    /** 错峰毫秒（原 field24700）。 */
    private long staggerMs = 0;

    /** Cookie 键值（原 field24701）。 */
    private HashMap<String, String> cookies = new HashMap<>();

    /** 请求头（原 field24702）。 */
    private Map<String, String> headers;

    /** 请求体（原 field24703）。 */
    private String body;

    public HttpRequest(String url) {
        this.url = url;
    }

    /** 创建连接（原私有方法 getRequest4(URL)）。 */
    private HttpURLConnection open(URL url) throws IOException {
        HttpURLConnection connection = getID(url);
        int timeoutMs = getTimeout();
        connection.setConnectTimeout(timeoutMs);
        connection.setReadTimeout(timeoutMs);
        connection.setDoInput(true);
        connection.setDoOutput(true);
        return connection;
    }

    /** 执行并回调（原私有方法 c()）。 */
    private void execute() throws InterruptedException {
        try {
            if (isGet()) {
                cleanup();
                return;
            }
            try {
                perform();
            } catch (NetworkException error3) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Network.Request", error3.getMessage());
                if (!isGet()) {
                    getID(error3);
                }
            }
        } finally {
            cleanup();
        }
    }

    /** Cookie 头拼接（原私有方法 e()）。 */
    private String cookieHeader() {
        HashMap<String, String> map = this.cookies;
        if (map == null || map.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append(urlEncode(entry.getKey()));
            sb.append("=");
            sb.append(urlEncode(entry.getValue()));
            sb.append("; ");
        }
        if (map.size() == 1) {
            sb.delete(sb.length() - 2, sb.length());
        }
        return sb.toString();
    }

    /**
     * 实际请求（原私有方法 m()）：
     * <ol>
     *   <li>网络可用性检查（-1004）；</li>
     *   <li>前台检查（-1002）；</li>
     *   <li>收集 headers/body；</li>
     *   <li>stagger 错峰（上限 30s）+ 再次前台检查；</li>
     *   <li>循环重试：{@link #getID(Map,String)} 发请求 → {@link #getID(Response)} 回调；</li>
     *   <li>异常映射与降级重试。</li>
     * </ol>
     */
    private void perform() throws NetworkException {
        if (!NetworkUtils.is()) {
            if (this.syncMode) {
                throw new NetworkException(-1004).setRequest(this);
            }
            return;
        }
        if (!BaseInfo.isAppForeground()) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Network.Request",
                    "background request forbid!!!");
            if (this.syncMode) {
                throw new NetworkException(-1002).setRequest(this);
            }
            return;
        }
        HashMap<String, String> headerMap = new HashMap<>();
        this.headers = getRequest4();
        if (this.headers != null) {
            headerMap.putAll(this.headers);
        }
        this.body = getID();
        if (this.staggerMs > 0) {
            com.jd.stat.common.utils.JdStatLogger.c("JDMob.Network.Request",
                    "stagger for " + this.staggerMs + "ms");
            sleep(staggerMs);
            if (!BaseInfo.isAppForeground()) {
                if (this.syncMode) {
                    throw new NetworkException(-1002).setRequest(this);
                }
                return;
            }
        }
        NetworkException lastError = null;
        boolean retry = true;
        while (retry) {
            try {
                this.attemptCount++;
                NetworkResponse response = getID(this.headers, this.body);
                if (!response.f()) {
                    throw new NetworkException(response.e()).setRequest(this);
                }
                if (isGet()) {
                    com.jd.stat.common.utils.JdStatLogger.a("JDMob.Network.Request",
                            "request is cancelled.");
                    return;
                }
                getID(response);
                com.jd.stat.network.RequestStatistics.h().c();
                return;
            } catch (NetworkException error3) {
                retry = RetryPolicy.is(error3, this.attemptCount, this);
                int code = error3.getErrorCode();
                if (code == 0) {
                    code = -1003;
                }
                lastError = new NetworkException(error3, code).setRequest(this);
            } catch (SocketTimeoutException error3) {
                retry = RetryPolicy.is(error3, this.attemptCount, this);
                lastError = new NetworkException(error3, -1001).setRequest(this);
            } catch (SSLException error3) {
                retry = RetryPolicy.is(error3, this.attemptCount, this);
                lastError = new NetworkException(error3, ExceptionEnum.SSLEXCEPTION)
                        .setRequest(this);
            } catch (Exception error3) {
                if (isGet()) {
                    return;
                }
                boolean canRetry = RetryPolicy.is(error3, this.attemptCount, this);
                if (canRetry && this.allowDowngrade && !TextUtils.isEmpty(this.url)
                        && this.url.startsWith("https://")) {
                    this.url = this.url.replaceFirst("https://", "http://");
                }
                lastError = new NetworkException(error3, -1006).setRequest(this);
                retry = canRetry;
            } catch (Throwable error2) {
                lastError = new NetworkException(error2, -1006).setRequest(this);
            }
        }
        throw lastError;
    }

    /** 清理运行登记（原私有方法 n()）。 */
    private void cleanup() {
        if (this.requestId == null) {
            return;
        }
        try {
            RUNNING.remove(this.requestId);
        } catch (Exception unused) {
        }
    }

    /** 添加 Cookie（原方法 getID(String,String)）。 */
    public HttpRequest getID(String key, String value) {
        this.cookies.put(key, value);
        return this;
    }

    /** 请求体（原方法 getRequest()）。 */
    public String getRequest() {
        return this.body;
    }

    /** Cookie 集合（原方法 getCOOKIE2()）。 */
    public HashMap<String, String> getCOOKIE2() {
        return this.cookies;
    }

    /** 请求头（原方法 getRequest2()）。 */
    public Map<String, String> getRequest2() {
        return this.headers;
    }

    /** 最大重试次数（≥1）（原方法 getRetry()）。 */
    public int getRetry() {
        int value = this.maxRetry;
        return value < 1 ? 1 : value;
    }

    /** 请求方法（0=POST/1=GET）（原方法 getRequest3()）。 */
    public int getRequest3() {
        return this.method;
    }

    /** 超时毫秒（原方法 getTimeout()）。 */
    public int getTimeout() {
        return this.timeout;
    }

    /** URL（原方法 getURL()）。 */
    protected String getURL() {
        return this.url;
    }

    /** 是否已取消（原方法 isGet()）。 */
    public boolean isGet() {
        return this.cancelled.get();
    }

    /** 提交到线程池（原方法 getThread()）。 */
    public void getThread() {
        try {
            if (this.requestId == null) {
                this.requestId = Long.valueOf(System.currentTimeMillis());
            }
            RUNNING.put(this.requestId, new WeakReference<>(this));
            RequestStatistics.h().d();
            this.future = JmaThreadPool.getInstance().getTask(this);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Network.Request", error2);
        }
    }

    @Override
    public void run() {
        try {
            execute();
        } catch (InterruptedException error3) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Network.Request", error3.getMessage());
        }
    }

    /** 发起一次 HTTP 请求并构造响应（原方法 getID(Map,String)）。 */
    private NetworkResponse getID(Map<String, String> headers, String body) throws Exception {
        if (isGet()) {
            throw new NetworkException(ExceptionEnum.CANCELLED).setRequest(this);
        }
        HttpURLConnection connection = open(new URL(getURL()));
        if (headers != null && !headers.isEmpty()) {
            for (String key : headers.keySet()) {
                connection.addRequestProperty(key, headers.get(key));
            }
        }
        connection.setRequestProperty("Charset", "UTF-8");
        String cookie = cookieHeader();
        if (!TextUtils.isEmpty(cookie)) {
            connection.setRequestProperty("Cookie", cookie);
        }
        setMethod(connection, body);
        if (isGet()) {
            throw new NetworkException(ExceptionEnum.CANCELLED).setRequest(this);
        }
        int responseCode = connection.getResponseCode();
        if (responseCode == -1) {
            throw new NetworkException(responseCode).setRequest(this);
        }
        NetworkResponse response = new NetworkResponse();
        HashMap<String, String> responseHeaders = new HashMap<>();
        for (Map.Entry<String, List<String>> entry
                : connection.getHeaderFields().entrySet()) {
            if (entry.getKey() != null) {
                responseHeaders.put(entry.getKey(), entry.getValue().get(0));
            }
        }
        response.a(responseCode);
        response.b(responseHeaders);
        response.a(readBody(connection));
        if (isGet()) {
            throw new NetworkException(ExceptionEnum.CANCELLED).setRequest(this)
                    .setResponse(response);
        }
        return response;
    }

    /** 默认请求头（子类覆盖）（原方法 getRequest4()）。 */
    protected Map<String, String> getRequest4() {
        return null;
    }

    /** 睡眠辅助（原私有方法 getRequest4(long)）：上限 30s。 */
    private static void sleep(long millis) {
        if (millis <= 0) {
            return;
        }
        if (millis > 30000) {
            millis = 30000;
        }
        try {
            Thread.sleep(millis);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Network.Request", error2);
        }
    }

    /** 默认请求体（子类覆盖）（原方法 getID()）。 */
    protected String getID() {
        return null;
    }

    /** URL 编码（原方法 getID(String)）。 */
    private String urlEncode(String value) {
        try {
            return URLEncoder.encode(value, "UTF-8");
        } catch (Throwable unused) {
            return "";
        }
    }

    /** 设置请求方法（原私有方法 getRequest4(HttpURLConnection,String)）。 */
    private void setMethod(HttpURLConnection connection, String body) throws IOException {
        int type = getRequest3();
        if (type == 0) {
            connection.setRequestMethod("POST");
            writeBody(connection, body);
        } else if (type == 1) {
            connection.setRequestMethod("GET");
        }
    }

    /** 打开连接（原方法 getID(URL)）。 */
    protected HttpURLConnection getID(URL url) throws IOException {
        boolean https = "https".equals(url.getProtocol().toLowerCase());
        URLConnection connection = url.openConnection();
        return https ? (HttpsURLConnection) connection : (HttpURLConnection) connection;
    }

    /** 设置超时（原方法 getID(int)）。 */
    public void getID(int timeoutMs) {
        this.timeout = timeoutMs;
    }

    /** 设置错峰（原方法 getID(long)）。 */
    public void getID(long staggerMs) {
        this.staggerMs = staggerMs;
    }

    /** 错误回调（原方法 getID(NetworkException)）。 */
    protected void getID(NetworkException error) {
        try {
            RequestStatistics.h().e();
            RequestStatistics.h().f(System.currentTimeMillis());
            if (this.listener != null) {
                this.listener.a(error);
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Network.Request", error2);
        }
    }

    /** 响应回调（原方法 getID(NetworkResponse)）。 */
    protected void getID(NetworkResponse response) {
        try {
            if (this.listener != null) {
                this.listener.a(response);
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Network.Request", error2);
        }
    }

    /** 设置监听（原方法 getID(ResponseListener)）。 */
    public void getID(ResponseListener listener) {
        this.listener = listener;
    }

    /** 设置请求 ID（原方法 getID(Object)）。 */
    public void getID(Object requestId) {
        this.requestId = requestId;
    }

    /** 写请求体（原私有方法 getID(HttpURLConnection,String)）。 */
    private void writeBody(HttpURLConnection connection, String body) throws IOException {
        if (connection == null) {
            return;
        }
        DataOutputStream out = new DataOutputStream(connection.getOutputStream());
        if (body != null) {
            out.write(body.getBytes());
        }
        out.flush();
        out.close();
    }

    /** 设置同步模式（原方法 getID(boolean)）。 */
    public void getID(boolean syncMode) {
        this.syncMode = syncMode;
    }

    /** 读响应体（原私有方法 getID(HttpURLConnection)）。 */
    private byte[] readBody(HttpURLConnection connection) throws Throwable {
        InputStream input = null;
        ByteArrayOutputStream out = null;
        try {
            input = connection.getInputStream();
            out = new ByteArrayOutputStream();
            byte[] buffer = new byte[1024];
            while (true) {
                int read = input.read(buffer);
                if (read == -1) {
                    out.flush();
                    out.close();
                    input.close();
                    byte[] data = out.toByteArray();
                    input.close();
                    out.close();
                    return data;
                }
                out.write(buffer, 0, read);
            }
        } finally {
            if (input != null) {
                try {
                    input.close();
                } catch (IOException unused) {
                }
            }
            if (out != null) {
                try {
                    out.close();
                } catch (IOException unused2) {
                }
            }
        }
    }

    /** 取消请求（供外部调用）。 */
    public void cancel() {
        this.cancelled.set(true);
        if (this.future != null) {
            this.future.cancel(true);
        }
    }

    /** 响应监听接口（原接口 f）。 */
    public interface ResponseListener {
        void getID(NetworkException error);

        void getID(NetworkResponse response);
    }
}
