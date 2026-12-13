package com.jd.stat.network;

/**
 * 网络异常码（原混淆接口 {@code com.jd.stat.network.ExceptionEnum}，12 行）。
 *
 * <table border="1">
 *   <tr><th>常量</th><th>值</th><th>含义</th></tr>
 *   <tr><td>SocketTimeout</td><td>-1001</td><td>Socket 超时</td></tr>
 *   <tr><td>GeneralException</td><td>-1002</td><td>通用异常（如后台禁止）</td></tr>
 *   <tr><td>HTTP_STATUS_ZERO</td><td>-1003</td><td>HTTP 状态为 0/业务错误</td></tr>
 *   <tr><td>NoNetwork</td><td>-1004</td><td>网络不可用</td></tr>
 *   <tr><td>CANCELLED</td><td>-1005</td><td>请求取消</td></tr>
 *   <tr><td>UNKNOWN_EXCEPTION</td><td>-1006</td><td>未知异常</td></tr>
 *   <tr><td>SSLEXCEPTION</td><td>-1200</td><td>SSL 异常</td></tr>
 * </table>
 *
 * <p>由 {@link NetworkException} 携带，{@link HttpRequest} 在异常映射时使用。
 */
public interface ExceptionCodes {

    /** Socket 超时。 */
    int SocketTimeout = -1001;

    /** 通用异常。 */
    int GeneralException = -1002;

    /** HTTP 状态 0。 */
    int HTTP_STATUS_ZERO = -1003;

    /** 无网络。 */
    int NoNetwork = -1004;

    /** 已取消。 */
    int CANCELLED = -1005;

    /** 未知异常。 */
    int UNKNOWN_EXCEPTION = -1006;

    /** SSL 异常。 */
    int SSLEXCEPTION = -1200;
}
