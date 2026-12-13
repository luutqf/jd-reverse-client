package com.jingdong.jdsdk.network.http;



/**
 * 逆向注释：`com/jingdong/jdsdk/network/http/HttpTypes.java`
 *
 * <p>模块：JD SDK 网络层。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public final class HttpTypes {

    public enum Error {
        NO_ERROR,
        INVALID_URL,
        INVALID_REQUEST,
        DNS_RESOLVE_FAILED,
        CONNECTION_FAILED,
        TLS_FAILED,
        REQUEST_FAILED,
        TIMEOUT,
        GATEWAY_ERROR,
        HTTP_ERROR,
        RESPONSE_MALFORMED,
        CANCELLED,
        INTERNAL_ERROR,
        UNKNOWN_ERROR
    }

    public enum Method {
        GET,
        POST,
        PUT,
        DELETE,
        PATCH,
        HEAD
    }

    public enum Priority {
        LOW,
        NORMAL,
        HIGH,
        CRITICAL
    }

    public enum RetryPolicy {
        NONE,
        EXPONENTIAL_BACKOFF
    }

    private HttpTypes() {
    }
}
