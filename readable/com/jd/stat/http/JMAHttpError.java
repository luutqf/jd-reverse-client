package com.jd.stat.http;

/**
 * JD Stat HTTP 错误（原混淆类 {@code com.jd.stat.http.JMAHttpError}，15 行）。
 *
 * <p>错误码：
 * <table border="1">
 *   <tr><th>常量</th><th>值</th><th>含义</th></tr>
 *   <tr><td>CODE_EXCEPTION</td><td>-1001</td><td>请求异常</td></tr>
 *   <tr><td>CODE_HELPER_NULL</td><td>-1002</td><td>helper 为 null</td></tr>
 *   <tr><td>CODE_RESPONSE_NULL</td><td>-1003</td><td>响应为 null</td></tr>
 * </table>
 */
public class JMAHttpError {

    /** 请求异常。 */
    public static final int CODE_EXCEPTION = -1001;

    /** helper 为 null。 */
    public static final int CODE_HELPER_NULL = -1002;

    /** 响应为 null。 */
    public static final int CODE_RESPONSE_NULL = -1003;

    /** 错误码。 */
    public int code;

    /** 错误信息。 */
    public String message;

    public JMAHttpError(int code, String message) {
        this.code = code;
        this.message = message;
    }
}
