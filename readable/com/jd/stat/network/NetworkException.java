package com.jd.stat.network;

import android.text.TextUtils;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import org.json.JSONObject;

/**
 * JD Stat 网络异常（原混淆类 {@code com.jd.stat.network.NetworkException}）。
 *
 * <p>携带：错误码、错误信息、关联的请求（{@link HttpRequest}）与响应（{@link NetworkResponse}）。
 *
 * <p>错误码：
 * <ul>
 *   <li>{@link #ERROR_NULL} = -100：无错误/空；</li>
 *   <li>其余由各层调用方设置（如超时、HTTP 非 200、解析失败等）。</li>
 * </ul>
 *
 * <p>上报格式见 {@link #getReportExceptInfo()}：
 * <pre>
 * {"errorCode":-100,"exceptMessage":"...","responseHead":"..."}
 * </pre>
 */
public class NetworkException extends IOException {

    /** 空错误码（原 ERROR_NULL）。 */
    public static final int ERROR_NULL = -100;

    /** 错误码。 */
    private int errorCode;

    /** 错误信息。 */
    private String errorMessage;

    /** 关联请求。 */
    private HttpRequest request;

    /** 关联响应。 */
    private NetworkResponse response;

    public NetworkException(int errorCode) {
        this.errorCode = errorCode;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    /** 错误信息（无自定义时取 cause.message）。 */
    public String getErrorMessage() {
        if (!TextUtils.isEmpty(this.errorMessage)) {
            return this.errorMessage;
        }
        Throwable cause = getCause();
        return cause != null ? cause.getMessage() : "";
    }

    /** 上报用异常信息 JSON。 */
    public String getReportExceptInfo() {
        try {
            JSONObject json = new JSONObject();
            json.put("errorCode", this.errorCode);
            String message = getMessage();
            if (!TextUtils.isEmpty(message)) {
                json.put("exceptMessage", message);
            }
            if (this.response != null) {
                json.put("responseHead", this.response.d());
            }
            return json.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public HttpRequest getRequest() {
        return this.request;
    }

    public NetworkResponse getResponse() {
        return this.response;
    }

    @Override
    public void printStackTrace(PrintStream printStream) {
        if (com.jd.stat.common.utils.JdStatLogger.field24591) {
            printStream.println("ErrorCode = " + getErrorCode());
            super.printStackTrace(printStream);
        }
    }

    public void setErrorCode(int errorCode) {
        this.errorCode = errorCode;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public NetworkException setRequest(HttpRequest request) {
        this.request = request;
        return this;
    }

    public NetworkException setResponse(NetworkResponse response) {
        this.response = response;
        return this;
    }

    public NetworkException(String message, int errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    @Override
    public void printStackTrace(PrintWriter printWriter) {
        if (com.jd.stat.common.utils.JdStatLogger.field24591) {
            printWriter.println("ErrorCode = " + getErrorCode());
            super.printStackTrace(printWriter);
        }
    }

    public NetworkException(String message, Throwable cause, int errorCode) {
        super(message, cause);
        this.errorCode = errorCode;
    }

    public NetworkException(Throwable cause, int errorCode) {
        super(cause);
        this.errorCode = errorCode;
    }
}
