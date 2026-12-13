package com.jingdong.jdsdk.network.toolbox;

import com.huawei.hms.kit.awareness.internal.communication.Constants;
import com.jd.framework.network.error.JDError;
import com.jingdong.jdsdk.network.performance.Metrics;
import com.jingdong.sdk.oklog.OKLog;

/**
 * 逆向注释：`com/jingdong/jdsdk/network/toolbox/HttpError.java`
 *
 * <p>模块：JD SDK 网络工具箱。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`ANTI_BRUSH`、`COLOR_KNOWN_CODE`、`DATE_CODE`、`EXCEPTION`、`EXCEPTION_MESSAGE_ATTESTATION_RSA`、`EXCEPTION_MESSAGE_ATTESTATION_WIFI`、`EXCEPTION_MESSAGE_NO_CACHE`、`EXCEPTION_MESSAGE_NO_READY`、`HTTP_STATUS_ERROR`、`JSON_CODE`、`JSON_PARSE_ERROR`、`NO_CACHE_ERROR`。
 *
 * <h3>成员方法（27 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>getErrorCode</code></td><td>0</td></tr>
 * <tr><td>2</td><td>public</td><td><code>getErrorCodeStr</code></td><td>0</td></tr>
 * <tr><td>3</td><td>public</td><td><code>getException</code></td><td>0</td></tr>
 * <tr><td>4</td><td>public</td><td><code>getHttpResponse</code></td><td>0</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getJsonCode</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getMessage</code></td><td>0</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getMetrics</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getProtocol</code></td><td>0</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getResponseCode</code></td><td>0</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getTimes</code></td><td>0</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getValidDataErrorCode</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>isAdjacentResponse</code></td><td>0</td></tr>
 * <tr><td>13</td><td>public</td><td><code>isFinalDowngradeError</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>isNoRetry</code></td><td>0</td></tr>
 * <tr><td>15</td><td>public</td><td><code>setErrorCode</code></td><td>1</td></tr>
 * <tr><td>16</td><td>public</td><td><code>setException</code></td><td>1</td></tr>
 * <tr><td>17</td><td>public</td><td><code>setHttpResponse</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>setIsAdjacentResponse</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>setJsonCode</code></td><td>1</td></tr>
 * <tr><td>20</td><td>public</td><td><code>setMessage</code></td><td>1</td></tr>
 * <tr><td>21</td><td>public</td><td><code>setMetrics</code></td><td>1</td></tr>
 * <tr><td>22</td><td>public</td><td><code>setNoRetry</code></td><td>1</td></tr>
 * <tr><td>23</td><td>public</td><td><code>setProtocol</code></td><td>1</td></tr>
 * <tr><td>24</td><td>public</td><td><code>setResponseCode</code></td><td>1</td></tr>
 * <tr><td>25</td><td>public</td><td><code>setTimes</code></td><td>1</td></tr>
 * <tr><td>26</td><td>public</td><td><code>setValidDataErrorCode</code></td><td>1</td></tr>
 * <tr><td>27</td><td>public</td><td><code>toString</code></td><td>0</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class HttpError extends Exception {
    public static final int ANTI_BRUSH = 55;
    public static final int COLOR_KNOWN_CODE = 5;
    public static final int DATE_CODE = 4;
    public static final int EXCEPTION = 0;
    public static final String EXCEPTION_MESSAGE_ATTESTATION_RSA = "attestation RSA";
    public static final String EXCEPTION_MESSAGE_ATTESTATION_WIFI = "attestation WIFI";
    public static final String EXCEPTION_MESSAGE_NO_CACHE = "no cache";
    public static final String EXCEPTION_MESSAGE_NO_READY = "no ready";
    public static final int HTTP_STATUS_ERROR = 4;
    public static final int JSON_CODE = 3;
    public static final int JSON_PARSE_ERROR = 11;
    public static final int NO_CACHE_ERROR = 10;
    public static final int NO_LOGIN_CODE = 33;
    public static final int RESPONSE_CODE = 2;
    public static final int TIME_OUT = 1;
    public static final String VERIFY_STATUS_OVERCOUNT = "[481]";
    public static final String VERIFY_STATUS_OVERTIME = "[480]";
    public static final String VERIFY_STATUS_SUCCESS = "[0]";
    public static final String VERIFY_STATUS_UNKNOW = "[482]";
    private static final long serialVersionUID = 7786747359680769965L;
    private int errorCode;
    private Throwable exception;
    private HttpResponse httpResponse;
    private boolean isAdjacentResp;
    private boolean isFinalDowngradeError;
    private int jsonCode;
    private String message;
    private Metrics metrics;
    private boolean noRetry;
    private int protocol;
    private int responseCode;
    private int times;
    private String validDataErrorCode;

    public HttpError() {
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorCodeStr() {
        int index = this.errorCode;
        if (index == 0) {
            return "EXCEPTION";
        }
        if (index == 1) {
            return "TIME_OUT";
        }
        if (index != 2) {
            return index != 3 ? "UNKNOWN" : "JSON_CODE";
        }
        return Constants.RESPONSE_CODE;
    }

    public Throwable getException() {
        return this.exception;
    }

    public HttpResponse getHttpResponse() {
        return this.httpResponse;
    }

    public int getJsonCode() {
        return this.jsonCode;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public Metrics getMetrics() {
        return this.metrics;
    }

    public int getProtocol() {
        return this.protocol;
    }

    public int getResponseCode() {
        return this.responseCode;
    }

    public int getTimes() {
        return this.times;
    }

    public String getValidDataErrorCode() {
        String text = this.validDataErrorCode;
        return text == null ? "" : text;
    }

    public boolean isAdjacentResponse() {
        return this.isAdjacentResp;
    }

    public boolean isFinalDowngradeError() {
        return this.isFinalDowngradeError;
    }

    public boolean isNoRetry() {
        return this.noRetry;
    }

    public void setErrorCode(int index) {
        this.errorCode = index;
    }

    public void setException(Throwable error2) {
        this.exception = error2;
    }

    public void setHttpResponse(HttpResponse httpResponse) {
        this.httpResponse = httpResponse;
    }

    public void setIsAdjacentResponse(boolean flag) {
        this.isAdjacentResp = flag;
    }

    public void setJsonCode(int index) {
        this.jsonCode = index;
    }

    public void setMessage(String text) {
        this.message = text;
    }

    public void setMetrics(Metrics metrics) {
        this.metrics = metrics;
    }

    public void setNoRetry(boolean flag) {
        this.noRetry = flag;
    }

    public void setProtocol(int index) {
        this.protocol = index;
    }

    public void setResponseCode(int index) {
        this.responseCode = index;
    }

    public void setTimes(int index) {
        this.times = index;
    }

    public void setValidDataErrorCode(String text) {
        this.validDataErrorCode = text;
    }

    @Override // java.lang.Throwable
    public String toString() {
        if (getException() != null && OKLog.D) {
            OKLog.d("HttpGroup", "HttpError Exception -->> ", getException());
        }
        return "HttpError [errorCode=" + getErrorCodeStr() + ", exception=" + this.exception + ", jsonCode=" + this.jsonCode + ", message=" + this.message + ", responseCode=" + this.responseCode + ", time=" + this.times + "]";
    }

    public HttpError(JDError jDError) {
        this.exception = jDError;
        this.isFinalDowngradeError = jDError.isDowngradeError();
        this.responseCode = jDError.getStatusCode();
        this.protocol = jDError.getProtocol();
    }

    public HttpError(Throwable error2) {
        this.errorCode = 0;
        this.exception = error2;
    }
}
