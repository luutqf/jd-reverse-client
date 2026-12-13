package com.jd.security.jdguard.http;

import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Map;

/**
 * JDG HTTP 请求辅助（原混淆类 {@code ws.b}）。
 *
 * <p>提供 POST 便捷方法（默认超时 10s、UTF-8）：
 * <ul>
 *   <li>{@link #getPOST(String, String)}：POST 字符串，自动拼接 query（`?` 或 `&`）；</li>
 *   <li>{@link #getPOST2(String, byte[], Options)}：POST 原始字节；</li>
 *   <li>{@link #getPOSTHEADER(String, String, Map)}：POST 字符串 + 自定义 header。</li>
 * </ul>
 *
 * <p>被 {@code xs.ReportRequest.sendPOST()}（JDG 上报）调用。
 */
public class HttpHelper {

    /** 请求选项（原内部类 ws.b$a）。 */
    public static class Options {
        /** 连接超时（默认 10000ms）（原 field72570）。 */
        public int connectTimeout = 10000;

        /** 读取超时（默认 10000ms）（原 field72571）。 */
        public int readTimeout = 10000;

        /** 字符集（原 field72572）。 */
        public String charset = "UTF-8";

        /** 附加 query（原 field72573）。 */
        public String extraQuery;

        /** 响应码（原 field72574）。 */
        public int lastResponseCode = -1;

        /** 自定义请求头（原 field72575）。 */
        public Map<String, String> headers;
    }

    /** 拼接 query（原方法 a）。 */
    private static String appendQuery(String url, String query) {
        if (TextUtils.isEmpty(query)) {
            return url;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(url);
        if (!url.contains("?")) {
            sb.append('?');
        } else if (!url.endsWith("?")) {
            sb.append(ContainerUtils.FIELD_DELIMITER);
        }
        sb.append(query);
        return sb.toString();
    }

    /** POST 字符串（默认选项）（原方法 b）。 */
    public static String getPOST(String url, String body) throws Throwable {
        return getPOST2(url, body.getBytes("UTF-8"), new Options());
    }

    /** POST 字节（原方法 c）。 */
    public static String getPOST2(String url, byte[] body, Options options) throws Throwable {
        return HttpClient.getInstance().getPOST(appendQuery(url, options.extraQuery), body, options);
    }

    /** POST 字符串 + header（原方法 d）。 */
    public static String getPOSTHEADER(String url, String body, Map<String, String> headers) throws Throwable {
        Options options = new Options();
        if (headers != null && !headers.isEmpty()) {
            options.headers = headers;
        }
        return getPOST2(url, body.getBytes("UTF-8"), options);
    }
}
