package com.jd.stat.http;

import java.util.HashMap;
import java.util.Map;

/**
 * JD Stat HTTP 请求（原混淆类 {@code com.jd.stat.http.JMAHttpRequest}，45 行）。
 *
 * <p>字段：functionId（业务函数 ID）、param（参数 Map）、responseListener（回调）。
 *
 * <p>用法：
 * <pre>
 * JMAHttpRequest req = new JMAHttpRequest();
 * req.setFunctionId("getInfo");
 * req.putParam("key", value);
 * req.setResponseListener(new ResponseListener() { ... });
 * JMAHttpManager.getInstance().sendRequest(req);
 * </pre>
 *
 * <p>回调接口 {@link ResponseListener}：onEnd(JMAHttpResponse) / onError(JMAHttpError)。
 */
public class JMAHttpRequest {

    /** 函数 ID（原 functionId）。 */
    private String functionId = "";

    /** 参数（原 param，初始容量 2）。 */
    private final Map<String, Object> param = new HashMap<>(2);

    /** 回调（原 responseListener）。 */
    private ResponseListener responseListener;

    /** 响应回调（原接口 ResponseListener）。 */
    public interface ResponseListener {
        void onEnd(JMAHttpResponse response);

        void onError(JMAHttpError error);
    }

    public void clearParam() {
        this.param.clear();
    }

    public String getFunctionId() {
        return this.functionId;
    }

    public Map<String, Object> getParam() {
        return this.param;
    }

    public ResponseListener getResponseListener() {
        return this.responseListener;
    }

    public void putParam(String key, Object value) {
        this.param.put(key, value);
    }

    public void setFunctionId(String value) {
        this.functionId = value;
    }

    public void setResponseListener(ResponseListener listener) {
        this.responseListener = listener;
    }
}
