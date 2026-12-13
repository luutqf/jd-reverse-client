package com.jd.stat.network;

import android.text.TextUtils;
import com.huawei.hms.api.ConnectionResult;
import com.huawei.hms.framework.common.ContainerUtils;
import com.jingdong.sdk.baseinfo.BaseInfo;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

/**
 * JD Stat 重试请求（原混淆类 {@code com.jd.stat.network.i}，实现 Runnable）。
 *
 * <p>由 {@link RetryQueue} 保存并在重试时重放：
 * <ul>
 *   <li>保存字段：url / method / body / headers / cookieParams / functionId / eventId / retryTime；</li>
 *   <li>{@link #getRetry()} 提交到 {@link JmaThreadPool}；</li>
 *   <li>{@link #run()} → {@link #performRequest()}：前台校验 → 建连 → header/Cookie → POST/GET → 读响应；</li>
 *   <li>失败仅记录日志（无回调）。</li>
 * </ul>
 */
public class RetryRequest implements Runnable {

    /** 请求 URL（原 field24715）。 */
    private String url;

    /** 请求方法（原 field24717）。 */
    private int method;

    /** 请求体（原 field24720）。 */
    private String body;

    /** 重试时间戳（原 field24721）。 */
    private long retryTime;

    /** functionId（原 field24722）。 */
    private String functionId;

    /** eventId（原 field24723）。 */
    private String eventId;

    /** 默认超时（原 field24716）。 */
    private final int timeout = ConnectionResult.NETWORK_ERROR;

    /** Cookie 参数（原 field24718）。 */
    private final HashMap<String, String> cookieParams = new HashMap<>();

    /** 请求头（原 field24719）。 */
    private final HashMap<String, String> headers = new HashMap<>();

    /** 执行请求（原方法 getCOOKIE(Map,String)）。 */
    private NetworkResponse getCOOKIE(Map<String, String> headerMap, String bodyText) {
        try {
            if (!BaseInfo.isAppForeground()) {
                return null;
            }
            HttpURLConnection connection = openConnection(new URL(getURL()));
            if (headerMap != null && !headerMap.isEmpty()) {
                for (String key : headerMap.keySet()) {
                    connection.addRequestProperty(key, headerMap.get(key));
                }
            }
            connection.setRequestProperty("Charset", "UTF-8");
            String cookie = buildCookie();
            if (!TextUtils.isEmpty(cookie)) {
                connection.setRequestProperty("Cookie", cookie);
            }
            configureMethod(connection, bodyText);
            int responseCode = connection.getResponseCode();
            if (responseCode == -1) {
                com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RetryRequest",
                        "sendRequest responseCode==-1");
            }
            NetworkResponse response = new NetworkResponse();
            HashMap<String, String> responseHeaders = new HashMap<>();
            for (Map.Entry<String, List<String>> entry : connection.getHeaderFields().entrySet()) {
                if (entry.getKey() != null) {
                    responseHeaders.put(entry.getKey(), entry.getValue().get(0));
                }
            }
            response.a(responseCode);
            response.b(responseHeaders);
            response.a(readBytes(connection));
            return response;
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RetryRequest",
                    "sendRequest Exception=" + error2.getMessage());
            return null;
        }
    }

    /** 执行重试（原方法 g）。 */
    private void performRequest() {
        try {
            NetworkResponse response = getCOOKIE(this.headers, this.body);
            String log;
            if (response == null || TextUtils.isEmpty(response.c())) {
                log = "performRequest " + getURL() + " fail";
            } else {
                log = "performRequest " + getURL() + " success, response=" + response.c();
            }
            com.jd.stat.common.utils.JdStatLogger.a("JDMob.Security.RetryRequest", log);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RetryRequest",
                    "performRequest Exception=" + error2.getMessage());
        }
    }

    /** eventId（原方法 getEVENTID2()）。 */
    public String getEVENTID2() {
        return this.eventId;
    }

    /** functionId（原方法 getFUNCTIONID2()）。 */
    public String getFUNCTIONID2() {
        return this.functionId;
    }

    /** 请求方法（原方法 getURL2()）。 */
    public int getURL2() {
        return this.method;
    }

    /** 超时（原方法 getTimeout()）。 */
    public int getTimeout() {
        return this.timeout;
    }

    /** 请求 URL（原方法 getURL()）。 */
    protected String getURL() {
        return this.url;
    }

    /** 提交重试（原方法 getRetry()）。 */
    public void getRetry() {
        try {
            JmaThreadPool.getInstance().getTask(this);
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RetryRequest",
                    "sendReq Exception=" + error2.getMessage());
        }
    }

    @Override
    public void run() {
        try {
            performRequest();
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Security.RetryRequest",
                    "run Exception=" + error2.getMessage());
        }
    }

    /** 构建 Cookie（原方法 getCOOKIE()）。 */
    private String buildCookie() {
        if (com.jd.stat.common.utils.JdStatLogger.field24591) {
            this.cookieParams.put("retry", "" + this.retryTime);
        }
        if (this.cookieParams.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : this.cookieParams.entrySet()) {
            sb.append(urlEncode(entry.getKey()));
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(urlEncode(entry.getValue()));
            sb.append("; ");
        }
        if (this.cookieParams.size() == 1) {
            sb.delete(sb.length() - 2, sb.length());
        }
        return sb.toString();
    }

    /** 打开连接（原方法 getEVENTID2(URL)）。 */
    private HttpURLConnection openConnection(URL url) throws IOException {
        HttpURLConnection connection = createConnection(url);
        int timeoutMs = getTimeout();
        connection.setConnectTimeout(timeoutMs);
        connection.setReadTimeout(timeoutMs);
        connection.setDoInput(true);
        connection.setDoOutput(true);
        return connection;
    }

    /** URL 编码（原方法 getTimeout(String)）。 */
    private String urlEncode(String value) {
        try {
            return URLEncoder.encode(value, "UTF-8");
        } catch (Throwable unused) {
            return "";
        }
    }

    /** 设置 functionId（原方法 getFUNCTIONID2(String)）。 */
    public void getFUNCTIONID2(String functionId) {
        this.functionId = functionId;
    }

    /** 设置 URL（原方法 getURL2(String)）。 */
    public void getURL2(String url) {
        this.url = url;
    }

    /** 建立连接（原方法 getCOOKIE(URL)）。 */
    protected HttpURLConnection createConnection(URL url) throws IOException {
        boolean https = "https".equals(url.getProtocol().toLowerCase());
        URLConnection connection = url.openConnection();
        return https ? (HttpsURLConnection) connection : (HttpURLConnection) connection;
    }

    /** 设置 eventId（原方法 getEVENTID2(String)）。 */
    public void getEVENTID2(String eventId) {
        this.eventId = eventId;
    }

    /** 配置请求方法（原方法 getEVENTID2(HttpURLConnection,String)）。 */
    private void configureMethod(HttpURLConnection connection, String bodyText) throws IOException {
        int m = getURL2();
        if (m == 0) {
            connection.setRequestMethod("POST");
            writeBody(connection, bodyText);
        } else if (m == 1) {
            connection.setRequestMethod("GET");
        }
    }

    /** 设置请求方法（原方法 getCOOKIE(int)）。 */
    public void getCOOKIE(int method) {
        this.method = method;
    }

    /** 设置重试时间（原方法 getCOOKIE(long)）。 */
    public void getCOOKIE(long retryTime) {
        this.retryTime = retryTime;
    }

    /** 设置请求头（原方法 getEVENTID2(Map)）。 */
    public void getEVENTID2(Map<String, String> headerMap) {
        if (headerMap != null) {
            this.headers.putAll(headerMap);
        }
    }

    /** 设置请求体（原方法 getCOOKIE(String)）。 */
    public void getCOOKIE(String body) {
        this.body = body;
    }

    /** 写入请求体（原方法 getCOOKIE(HttpURLConnection,String)）。 */
    private void writeBody(HttpURLConnection connection, String bodyText) throws IOException {
        if (connection != null) {
            DataOutputStream out = new DataOutputStream(connection.getOutputStream());
            if (bodyText != null) {
                out.write(bodyText.getBytes());
            }
            out.flush();
            out.close();
        }
    }

    /** 设置 Cookie 参数（原方法 getCOOKIE(Map)）。 */
    public void getCOOKIE(Map<String, String> cookieParams) {
        if (cookieParams != null) {
            this.cookieParams.putAll(cookieParams);
        }
    }

    /** 读取响应字节（原方法 getCOOKIE(HttpURLConnection)）。 */
    private byte[] readBytes(HttpURLConnection connection) throws Throwable {
        InputStream input = null;
        ByteArrayOutputStream out = null;
        try {
            input = connection.getInputStream();
            out = new ByteArrayOutputStream();
            byte[] buffer = new byte[1024];
            while (true) {
                int n = input.read(buffer);
                if (n == -1) {
                    out.flush();
                    return out.toByteArray();
                }
                out.write(buffer, 0, n);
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
}
