package com.jd.stat.network;

import com.huawei.hms.framework.common.ContainerUtils;
import java.io.UnsupportedEncodingException;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * JD Stat HTTP 响应（原混淆类 {@code com.jd.stat.network.e}）。
 *
 * <p>字段：HTTP 状态码、响应字节、响应头 Map；
 * {@link #is2XX()} 判断 2xx；{@link #parseCONTENTTYPECHARSET()}/{@link #getBByMap()} 解析 JSON；
 * {@link #getResponse()} 按响应头 Content-Type 的 charset 解码。
 */
public class NetworkResponse {

    /** HTTP 状态码（原 field24707）。 */
    private int statusCode;

    /** 响应体字节（原 field24708）。 */
    private byte[] body;

    /** 响应头（原 field24709）。 */
    private Map<String, String> headers;

    /** 按默认 UTF-8 取 charset（原方法 parseCONTENTTYPECHARSET(Map)）。 */
    private String parseCONTENTTYPECHARSET(Map<String, String> headers) {
        return parseCONTENTTYPECHARSET(headers, "UTF-8");
    }

    /** 解析 JSON（可能抛 JSONException，原方法 b）。 */
    public JSONObject getBByMap() throws JSONException {
        if (this.body == null) {
            return null;
        }
        return new JSONObject(getResponse());
    }

    /** 响应体字符串（原方法 c）：按 Content-Type charset 解码。 */
    public String getResponse() {
        try {
            byte[] bytes = this.body;
            if (bytes == null) {
                return "";
            }
            try {
                return new String(bytes, parseCONTENTTYPECHARSET(this.headers));
            } catch (UnsupportedEncodingException unused) {
                return new String(this.body);
            }
        } catch (Throwable unused2) {
            return "";
        }
    }

    /** 响应头转 JSON（原方法 d）。 */
    public JSONObject getJSON() {
        JSONObject json = new JSONObject();
        try {
            Map<String, String> map = this.headers;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    json.put(entry.getKey(), entry.getValue());
                }
            }
        } catch (Throwable error2) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Network.Response", error2);
        }
        return json;
    }

    /** 状态码（原方法 e）。 */
    public int getState() {
        return this.statusCode;
    }

    /** 是否 2xx（原方法 f）。 */
    public boolean is2XX() {
        int code = this.statusCode;
        return code >= 200 && code < 300;
    }

    /** 解析 Content-Type 中的 charset（原私有方法 parseCONTENTTYPECHARSET(Map,String)）。 */
    private String parseCONTENTTYPECHARSET(Map<String, String> headers, String defaultCharset) {
        String contentType;
        if (headers != null && !headers.isEmpty()
                && (contentType = headers.get("Content-Type")) != null) {
            String[] parts = contentType.split(";");
            for (int i = 1; i < parts.length; i++) {
                String[] kv = parts[i].trim().split(ContainerUtils.KEY_VALUE_DELIMITER);
                if (kv.length == 2 && kv[0].equals("charset")) {
                    return kv[1];
                }
            }
        }
        return defaultCharset;
    }

    public void getBByMap(Map<String, String> headers) {
        this.headers = headers;
    }

    /** 解析 JSON（异常时返回 null，原方法 parseCONTENTTYPECHARSET()）。 */
    public JSONObject parseCONTENTTYPECHARSET() {
        if (this.body == null) {
            return null;
        }
        try {
            return new JSONObject(getResponse());
        } catch (Exception error) {
            com.jd.stat.common.utils.JdStatLogger.b("JDMob.Network.Response", error.getMessage());
            return null;
        }
    }

    public void parseCONTENTTYPECHARSET(int statusCode) {
        this.statusCode = statusCode;
    }

    public void parseCONTENTTYPECHARSET(byte[] body) {
        this.body = body;
    }
}
