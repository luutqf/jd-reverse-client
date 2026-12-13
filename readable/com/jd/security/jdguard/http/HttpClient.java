package com.jd.security.jdguard.http;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.common.net.HttpHeaders;
import com.jd.security.jdguard.core.Bridge;
import com.jdpay.net.http.HTTP;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/**
 * JDG 内部 HTTP 客户端（原混淆类 {@code ws.a}）。
 *
 * <p>关键：所有 JDG 上报请求都带固定头：
 * <pre>
 * Accept: application/json
 * jdgver: Bridge.getJDGVN()   // "3.6.6"
 * appkey: Bridge.getAppKey()
 * Content-type: text/plain
 * Charset: UTF-8
 * </pre>
 * 超时默认 10s（连接/读取），POST body 为原始字节，仅 200 视为成功。
 *
 * <p>可读化说明：原方法 a/b/c/d 已语义化。
 */
public class HttpClient {

    private HttpClient() {
    }

    /** 单例工厂（原方法 b）。 */
    public static HttpClient getInstance() {
        return new HttpClient();
    }

    /** 构建连接（原方法 c）。 */
    @NonNull
    private HttpURLConnection openConnection(String url, boolean post, HttpHelper.Options options) throws IOException {
        HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
        connection.setConnectTimeout(options.connectTimeout);
        connection.setReadTimeout(options.readTimeout);
        connection.setDoInput(true);
        connection.setUseCaches(false);
        connection.setInstanceFollowRedirects(false);
        connection.setRequestProperty(HttpHeaders.ACCEPT, HTTP.CONTENT_TYPE_JSON);
        connection.setRequestProperty("jdgver", Bridge.getJDGVN());
        connection.setRequestProperty("appkey", Bridge.getAppKey());
        connection.setRequestProperty("Content-type", "text/plain");
        connection.setRequestProperty("Charset", options.charset);
        String method;
        if (post) {
            connection.setDoOutput(true);
            method = "POST";
        } else {
            method = "GET";
        }
        connection.setRequestMethod(method);
        Map<String, String> headers = options.headers;
        if (headers != null && !headers.isEmpty()) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                if (!TextUtils.isEmpty(entry.getKey())) {
                    String value = entry.getValue();
                    if (TextUtils.isEmpty(value)) {
                        value = "";
                    }
                    connection.setRequestProperty(entry.getKey(), value);
                }
            }
        }
        return connection;
    }

    /** 读取响应（原方法 d）。 */
    private String readResponse(HttpURLConnection connection) throws IOException {
        connection.getContentEncoding();
        InputStream input;
        try {
            input = connection.getInputStream();
        } catch (IllegalStateException unused) {
            input = null;
        }
        if (input == null) {
            throw new IOException("HttpURLConnection.getInputStream() returned null");
        }
        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream(1024);
            byte[] buffer = new byte[1024];
            while (true) {
                int n = input.read(buffer, 0, 1024);
                if (n == -1) {
                    return new String(out.toByteArray());
                }
                out.write(buffer, 0, n);
            }
        } finally {
            bt.CodecUtils.closeQuietly(input);
        }
    }

    /** 执行 POST（原方法 a）。 */
    public String getPOST(String url, byte[] body, HttpHelper.Options options) throws Throwable {
        HttpURLConnection connection = openConnection(url, true, options);
        DataOutputStream output = null;
        try {
            output = new DataOutputStream(connection.getOutputStream());
            output.write(body);
            output.flush();
            int code = connection.getResponseCode();
            options.lastResponseCode = code;
            if (code == 200) {
                String response = readResponse(connection);
                bt.CodecUtils.closeQuietly(output);
                connection.disconnect();
                return response;
            }
            throw new Exception(code + "-" + url);
        } catch (Throwable error2) {
            throw error2;
        } finally {
            bt.CodecUtils.closeQuietly(output);
            connection.disconnect();
        }
    }
}
