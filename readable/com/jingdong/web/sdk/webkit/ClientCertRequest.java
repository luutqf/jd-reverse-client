package com.jingdong.web.sdk.webkit;

import androidx.annotation.Nullable;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;

/**
 * 逆向注释：`com/jingdong/web/sdk/webkit/ClientCertRequest.java`
 *
 * <p>模块：WebView / H5 容器（sdk）。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public interface ClientCertRequest {
    void cancel();

    String getHost();

    @Nullable
    String[] getKeyTypes();

    int getPort();

    @Nullable
    Principal[] getPrincipals();

    void ignore();

    void proceed(PrivateKey privateKey, X509Certificate[] x509CertificateArr);
}
